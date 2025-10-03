package com.xy.aicodehelper.ai;

import dev.langchain4j.data.message.UserMessage;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class AiCodeHelperServiceTest {
    @Resource
    private AiCodeHelperService aiCodeHelperService;

    @Test
    void chat() {
        String chat = aiCodeHelperService.chat("请帮我简要描述怎样学好数据结构");
        System.out.println(chat);
    }

    @Test
    void chatMemory() {
        String chat = aiCodeHelperService.chat("你好，我是Believe");
        System.out.println(chat);
        chat = aiCodeHelperService.chat("我刚告诉你我的英文名称，请你直接翻译中文");
        System.out.println(chat);
    }

    @Test
    void chatForReport() {
        AiCodeHelperService.Report report = aiCodeHelperService.chatForReport("你好，我是Believe，已经从事Java开发6年了，现在想转行AI开发，请给我合适的学习规划");
        System.out.println(report);
    }

    @Test
    void chatWithGuardrail() {
        String result = aiCodeHelperService.chat("ff the game");
        System.out.println(result);
    }

}