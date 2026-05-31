package com.cmbk.blog.spring.ai.controller;

import com.cmbk.blog.spring.ai.domain.OllamaChatMsgRequest;
import com.cmbk.blog.spring.ai.domain.OllamaChatMsgResponse;
import com.cmbk.blog.spring.ai.service.OllamaChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/api/v1/ollama")
@RequiredArgsConstructor
public class OllamaChatController {

  final OllamaChatService ollamaChatService;

  @PostMapping("/chat")
  public @ResponseBody OllamaChatMsgResponse chat(@RequestBody final OllamaChatMsgRequest request) {

    return ollamaChatService.chat(request.getInputMessage());
  }

  @PostMapping("/chat-with-image")
  public @ResponseBody OllamaChatMsgResponse chatWithImage(
      @RequestPart final String inputMessage, final @RequestPart MultipartFile imageFile) {

    return ollamaChatService.chatWithImage(inputMessage, imageFile);
  }

  @GetMapping("/chat-with-stream")
  public Flux<String> chatWithStream(@RequestParam("inputMessage") final String inputMessage) {

    return ollamaChatService.chatWithStream(inputMessage);
  }
}
