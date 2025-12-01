package com.github.x3tv1995.demo.dto;

import java.util.List;

public class ChatResponse {
    private List<Choice> choices;

    public String getFirstChoiceMessageContent() {
        if (choices != null && !choices.isEmpty()) {
            ChatResponse.Message message = choices.get(0).getMessage();
            if (message != null) {
                return message.getContent();
            }
        }
        return "Пусто";
    }

    public List<Choice> getChoices() {
        return choices;
    }

    public static class Choice {
        private Message message;

        public Message getMessage() {
            return message;
        }
    }

    public static class Message {
        private String role;
        private String content;

        public String getContent() {
            return content;
        }

        public String getRole() {
            return role;
        }
    }
}
