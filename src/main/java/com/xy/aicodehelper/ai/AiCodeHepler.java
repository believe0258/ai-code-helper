package com.xy.aicodehelper.ai;

import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.response.ChatResponse;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class AiCodeHepler {
    @Resource
    private ChatModel qwenChatModel;

    //使用模型进行简单对话
    public String chat(String messsage){
        UserMessage userMessage = UserMessage.from(messsage);
        ChatResponse chat = qwenChatModel.chat(userMessage);
        AiMessage aiMessage = chat.aiMessage();
        log.info(aiMessage.toString());
        return aiMessage.text();
    }

    //使用UserMessage可以传多个参数，根据模型的不同可以选择图片、文本等
    public String chatWithUserMessage(UserMessage userMessage){
        ChatResponse chat = qwenChatModel.chat(userMessage);
        AiMessage aiMessage = chat.aiMessage();
        log.info(aiMessage.toString());
        return aiMessage.text();
    }
}
