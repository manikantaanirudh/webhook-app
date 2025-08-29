package com.anirudh.webhook_app;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class WebhookService {

    private final RestTemplate restTemplate = new RestTemplate();

    public void startProcess() {
        try {
            String url = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

            Map<String, String> request = new HashMap<>();
            request.put("name", "Garlapati Manikanta Anirudh");
            request.put("regNo", "22BCE7490");
            request.put("email", "anirudh.22bce7490@vitapstudent.ac.in");

            ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);

            if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
                String webhookUrl = (String) response.getBody().get("webhook");
                String accessToken = (String) response.getBody().get("accessToken");

                System.out.println("🌐 Webhook URL: " + webhookUrl);
                System.out.println("🔑 Access Token: " + accessToken);

                String finalQuery = "SELECT " +
                        "e1.EMP_ID, " +
                        "e1.FIRST_NAME, " +
                        "e1.LAST_NAME, " +
                        "d.DEPARTMENT_NAME, " +
                        "COUNT(e2.EMP_ID) AS YOUNGER_EMPLOYEES_COUNT " +
                        "FROM EMPLOYEE e1 " +
                        "JOIN DEPARTMENT d ON e1.DEPARTMENT = d.DEPARTMENT_ID " +
                        "LEFT JOIN EMPLOYEE e2 " +
                        "ON e1.DEPARTMENT = e2.DEPARTMENT " +
                        "AND e2.DOB > e1.DOB " +
                        "GROUP BY e1.EMP_ID, e1.FIRST_NAME, e1.LAST_NAME, d.DEPARTMENT_NAME " +
                        "ORDER BY e1.EMP_ID DESC;";

                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.set("Authorization", accessToken);

                Map<String, String> body = new HashMap<>();
                body.put("finalQuery", finalQuery);

                HttpEntity<Map<String, String>> entity = new HttpEntity<>(body, headers);

                ResponseEntity<String> submitResponse =
                        restTemplate.postForEntity(webhookUrl, entity, String.class);

                System.out.println("Submission Response: " + submitResponse.getBody());
            } else {
                System.out.println(" Failed to generate webhook. Status: " + response.getStatusCode());
            }

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println(" Error in process: " + e.getMessage());
        }
    }
}
