package com.example.spring_boot_demo1.service.impl;

import com.example.spring_boot_demo1.common.ResultCode;
import com.example.spring_boot_demo1.exception.BizException;
import com.example.spring_boot_demo1.service.AiService;
import com.fasterxml.jackson.databind.JsonNode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestClientResponseException;

import java.util.List;
import java.util.Map;

@Service
public class AiServiceImpl implements AiService {

    private static final Logger log = LoggerFactory.getLogger(AiServiceImpl.class);

    @Value("${ai.base-url}")
    private String baseUrl;

    @Value("${ai.api-key}")
    private String apiKey;

    @Value("${ai.model}")
    private String model;

    private final RestClient restClient = RestClient.create();

    @Override
    public String chat(String message) {
        Map<String, Object> body = Map.of(
                "model", model,
                "messages", List.of(Map.of("role", "user", "content", message))
        );

        try {
            JsonNode response = restClient.post()
                    .uri(baseUrl + "/chat/completions")
                    .header("Authorization", "Bearer " + apiKey)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(body)
                    .retrieve()
                    .body(JsonNode.class);

            return response.path("choices").path(0)
                    .path("message").path("content").asText();
        } catch (RestClientResponseException e) {
            log.error("AI 接口返回错误, status={}, body={}",
                    e.getStatusCode(), e.getResponseBodyAsString());
            throw new BizException(ResultCode.AI_SERVICE_ERROR);
        } catch (RestClientException e) {
            log.error("调用 AI 接口失败", e);
            throw new BizException(ResultCode.AI_SERVICE_ERROR);
        }
    }
}