package com.studytool.service;

import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import okhttp3.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class LLMService {

    private static final String API_KEY = System.getenv("OPENAI_API_KEY");    
    private static final String URL = "https://api.openai.com/v1/chat/completions";

    private final ObjectMapper mapper = new ObjectMapper();

    public String ask(String context, String question) throws Exception {

        String prompt = "You are a study assistant.\n\n" +
                "Answer the question ONLY using the content below.\n" +
                "If the question is not related to the content, reply exactly:\n" +
                "\"Please ask a question related to the provided PDF or video content.\"\n\n" +
                "Content:\n" + context + "\n\n" +
                "Question:\n" + question + "\n\n" +
                "Answer in 2–3 concise lines.";

        OkHttpClient client = new OkHttpClient();

        // Build JSON request body using ObjectMapper
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", "gpt-4o-mini");

        List<Map<String, String>> messages = new ArrayList<>();
        Map<String, String> message = new HashMap<>();
        message.put("role", "user");
        message.put("content", prompt);
        messages.add(message);
        requestBody.put("messages", messages);

        String body = mapper.writeValueAsString(requestBody);

        Request request = new Request.Builder()
                .url(URL)
                .addHeader("Authorization", "Bearer " + API_KEY)
                .addHeader("Content-Type", "application/json")
                .post(RequestBody.create(body, MediaType.parse("application/json")))
                .build();

        Response response = client.newCall(request).execute();

        if (!response.isSuccessful()) {
            throw new RuntimeException("OpenAI API error: " + response.body().string());
        }

        String json = response.body().string();

        // Proper JSON parsing with null checks
        JsonNode root = mapper.readTree(json);
        JsonNode choices = root.path("choices");
        if (choices.isArray() && choices.size() > 0) {
            JsonNode messageNode = choices.get(0).path("message");
            if (messageNode.has("content")) {
                return messageNode.path("content").asText();
            }
        }
        throw new RuntimeException("Invalid response structure from OpenAI API");
    }
}
