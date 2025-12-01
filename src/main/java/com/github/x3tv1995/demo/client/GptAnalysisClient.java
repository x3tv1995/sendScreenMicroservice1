package com.github.x3tv1995.demo.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

@Service
public class GptAnalysisClient {

    private final   RestTemplate restTemplate;



    @Value("${gptServiceUrl}")
    private String gptServiceUrl;

    public GptAnalysisClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;

    }

    public String sendForAnalysis(BufferedImage image) {
        try {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ImageIO.write(image, "png", baos);
            byte[] imageBytes = baos.toByteArray();


            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.IMAGE_PNG);

            String url = gptServiceUrl + "/api/gpt/analyze";
            HttpEntity<byte[]> request = new HttpEntity<>(imageBytes, headers);

            ResponseEntity<String> response = restTemplate.postForEntity(url, request, String.class);

            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                return response.getBody();
            } else {
                throw new RuntimeException("GPT-сервис ответил: " + response.getStatusCode());
            }

        } catch (IOException e) {
            throw new RuntimeException("Ошибка кодирования изображения", e);
        }
    }
}
