package com.xy.aicodehelper.ai;

import dev.langchain4j.data.message.ImageContent;
import dev.langchain4j.data.message.TextContent;
import dev.langchain4j.data.message.UserMessage;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class AiCodeHeplerTest {

    @Resource
    private AiCodeHepler aiCodeHepler;

    @Test
    void chat() {
        String result = aiCodeHepler.chat("你好，请你告诉我怎样更好的学习Java和AI的结合，简要回答");
        System.out.println(result);
    }

    @Test
    void chatWithUserMessage() throws IOException {
        Path imagePath = Path.of("C:\\Users\\xuyan\\Desktop\\1.png");
        byte[] imageBytes = Files.readAllBytes(imagePath);

        // 转换为 Base64
        String base64Image = Base64.getEncoder().encodeToString(imageBytes);
        UserMessage userMessage = UserMessage.from(
                TextContent.from("你好，请你帮我分析图片内容"),
                ImageContent.from(base64Image)
        );
        String result = aiCodeHepler.chatWithUserMessage(userMessage);
        System.out.println(result);
    }
}