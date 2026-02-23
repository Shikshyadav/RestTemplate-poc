package com.example.projectb.controller;


import com.example.projectb.model.MessageRequest;
import com.example.projectb.model.MessageResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/b")
public class ProjectBController {
    @GetMapping("/message")
    public MessageResponse getMessage(){
        return new MessageResponse("Hello from project B!");
    }

    @PostMapping("/process")
    public MessageResponse processMessage(@RequestBody MessageRequest request){
        return new MessageResponse("Project B processed your message: " + request.getMessage());
    }
}
