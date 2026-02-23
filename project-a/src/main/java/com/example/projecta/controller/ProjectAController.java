package com.example.projecta.controller;


import com.example.projecta.model.MessageRequest;
import com.example.projecta.model.MessageResponse;
import com.example.projecta.service.RestTemplateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/a")
public class ProjectAController {

    @Autowired
    private RestTemplateService restTemplateService;

    @Value("${project-b.base-url}")
    private String projectBBaseurl;

    @GetMapping("/message")
    public MessageResponse getMessage(){
        String url = projectBBaseurl + "/api/b/message";
        return restTemplateService.get(url, MessageResponse.class);
    }

    @PostMapping("/process")
    public MessageResponse processMessage(@RequestBody MessageRequest request){
        String url = projectBBaseurl + "/api/b/process";
        return restTemplateService.post(url, request, MessageResponse.class);
    }
}
