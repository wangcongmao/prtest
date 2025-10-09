package demo;

import okhttp3.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

public class DeepSeekClient {
    private static final String API_URL = "http://localhost:11434/v1/chat/completions";
    private static final MediaType JSON = MediaType.get("application/json; charset=utf-8");
    private final OkHttpClient client = new OkHttpClient();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public String chat(String prompt) throws IOException {
        // 构建请求体
        ChatRequestBody requestBodyObj = new ChatRequestBody(
                "deepseek-r1:1.5b", // 模型名称
                new Message[]{new Message("user", prompt)},
                0.0 // 设定温度
        );

        String requestBody = objectMapper.writeValueAsString(requestBodyObj);

        Request request = new Request.Builder()
                .url(API_URL)
                .post(okhttp3.RequestBody.create(requestBody, JSON))
                .addHeader("Authorization", "Bearer ollama") // 认证信息
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) throw new IOException("Unexpected code: " + response);

            // 解析响应
            String responseBody = response.body().string();
            ChatResponse chatResponse = objectMapper.readValue(responseBody, ChatResponse.class);
            return chatResponse.getChoices()[0].getMessage().getContent();
        }
    }

    // 请求体类
    static class ChatRequestBody {
        private String model;
        private Message[] messages;
        private double temperature;

        public ChatRequestBody(String model, Message[] messages, double temperature) {
            this.model = model;
            this.messages = messages;
            this.temperature = temperature;
        }

        public String getModel() { return model; }
        public Message[] getMessages() { return messages; }
        public double getTemperature() { return temperature; }
    }

    // 消息类
    static class Message {
        private String role;
        private String content;

        // 无参构造方法，Jackson 需要
        public Message() {}

        public Message(String role, String content) {
            this.role = role;
            this.content = content;
        }

        public String getRole() {
            return role;
        }

        public String getContent() {
            return content;
        }
    }


    // 响应类
    @JsonIgnoreProperties(ignoreUnknown = true)
    static class ChatResponse {
        private Choice[] choices;

        public Choice[] getChoices() {
            return choices;
        }
    }


    // 忽略 JSON 里未定义的字段
    @JsonIgnoreProperties(ignoreUnknown = true)
    static class Choice {
        private Message message;

        public Message getMessage() {
            return message;
        }
    }

    public static void main(String[] args) throws IOException {
        DeepSeekClient client = new DeepSeekClient();
        String response = client.chat("9.9 和 9.11 哪一个大");
        System.out.println("模型返回的内容：");
        System.out.println(response);
    }
}