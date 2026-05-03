package com.chat.chatApp.controller;


import com.chat.chatApp.model.ChatMessage;
import lombok.Getter;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ChatController {
    @MessageMapping("/sendMessage")
    @SendTo("/topic/messages")
public ChatMessage sendMessage(ChatMessage message){
return  message;
}
@GetMapping("/")
    public String chat(){
        return "chat";
}


}
