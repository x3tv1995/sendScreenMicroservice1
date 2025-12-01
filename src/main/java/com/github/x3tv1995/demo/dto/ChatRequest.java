package com.github.x3tv1995.demo.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;

import java.util.List;



public class ChatRequest {
    private String model;
    private List<Message> messages;


    public ChatRequest(String model, List<Message> messages) {
        this.model = model;
        this.messages = messages;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public List<Message> getMessages() {
        return messages;
    }

    public void setMessages(List<Message> messages) {
        this.messages = messages;
    }

    @AllArgsConstructor
    public static class Message {
        private String role;
        private List<ContentItem> content;
    }


    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class ContentItem {
        private String type;
        private String text;
        private ImageUrl image_url;

        public static ContentItem text(String text) {
            ContentItem item = new ContentItem();
            item.type = "text";
            item.text = text;
            return item;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getText() {
            return text;
        }

        public void setText(String text) {
            this.text = text;
        }

        public ImageUrl getImage_url() {
            return image_url;
        }

        public void setImage_url(ImageUrl image_url) {
            this.image_url = image_url;
        }


        public static ContentItem image(String base64Image) {
            ContentItem item = new ContentItem();
            item.type = "image_url";
            item.image_url = new ImageUrl("data:image/png;base64," + base64Image);
            return item;
        }
    }


    public static class ImageUrl {
        private String url;

        public ImageUrl(String url) {
            this.url = url;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }
    }
}
