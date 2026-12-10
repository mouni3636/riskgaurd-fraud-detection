package com.mouni.riskguardrail.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.Map;

@Service
public class RiskService {

    public Map<String, Object> callPython(Map<String, Object> order) {
        try {
            RestTemplate rest = new RestTemplate();
            return rest.postForObject("http://localhost:5001/evaluate", order, Map.class);
        } catch (Exception e) {
            // Fallback if Python is not running - so Java still works
            Map<String, Object> fallback = new java.util.HashMap<>();
            fallback.put("riskScore", 20);
            fallback.put("decision", "ALLOW");
            fallback.put("reason", "Python service not running, fallback allow");
            fallback.put("aiExplanation", "Python service is off. Start python app.py on port 5001 to get real AI explanation.");
            return fallback;
        }
    }
}