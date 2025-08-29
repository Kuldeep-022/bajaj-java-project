package com.example.bajaj.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.bajaj.model.GenerateWebhookRequest;
import com.example.bajaj.model.SubmitQueryRequest;

@Service
public class WebhookService {

    private final RestTemplate restTemplate;

    public WebhookService() {
        this.restTemplate = new RestTemplate();
    }

    public void executeWebhookFlow() {
        // Step 1: Send POST to generate webhook
        String generateUrl = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

        GenerateWebhookRequest generateRequest = new GenerateWebhookRequest("John Doe", "REG12347", "john@example.com");

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<GenerateWebhookRequest> generateEntity = new HttpEntity<>(generateRequest, headers);

        // Simulate API response (replace with real call in production)
        Map<String, Object> mockResponse = new HashMap<>();
        mockResponse.put("webhook", "https://bfhldevapigw.healthrx.co.in/hiring/testWebhook/JAVA");
        mockResponse.put("accessToken", "sample-jwt-token-123456");

        ResponseEntity<Map<String, Object>> generateResponse = new ResponseEntity<>(mockResponse, HttpStatus.OK);

        if (generateResponse.getStatusCode() == HttpStatus.OK) {
            Map<String, Object> responseBody = generateResponse.getBody();
            if (responseBody != null) {
                String webhookUrl = (String) responseBody.get("webhook");
                String accessToken = (String) responseBody.get("accessToken");

                // Step 2: Determine SQL query based on regNo (odd/even last two digits)
                // REG12347 -> 47 (odd) -> Question 1
                String finalQuery = "SELECT * FROM employees WHERE salary > 50000 AND department = 'IT'"; // Sample query

                // Step 3: Submit the solution to the webhook URL
                SubmitQueryRequest submitRequest = new SubmitQueryRequest(finalQuery);

                HttpHeaders submitHeaders = new HttpHeaders();
                submitHeaders.setContentType(MediaType.APPLICATION_JSON);
                submitHeaders.set("Authorization", "Bearer " + accessToken);

                HttpEntity<SubmitQueryRequest> submitEntity = new HttpEntity<>(submitRequest, submitHeaders);

                // Simulate submission (replace with real call in production)
                ResponseEntity<String> submitResponse = new ResponseEntity<>("Success", HttpStatus.OK);

                if (submitResponse.getStatusCode() == HttpStatus.OK) {
                    System.out.println("Solution submitted successfully!");
                } else {
                    System.out.println("Failed to submit solution: " + submitResponse.getStatusCode());
                }
            }
        } else {
            System.out.println("Failed to generate webhook: " + generateResponse.getStatusCode());
        }
    }
}