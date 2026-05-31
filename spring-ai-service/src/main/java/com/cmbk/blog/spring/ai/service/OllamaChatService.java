package com.cmbk.blog.spring.ai.service;

import com.cmbk.blog.spring.ai.domain.OllamaChatMsgResponse;
import org.springframework.web.multipart.MultipartFile;
import reactor.core.publisher.Flux;

public interface OllamaChatService {
  OllamaChatMsgResponse chat(String inputMessage);

  OllamaChatMsgResponse chatWithImage(String inputMessage, MultipartFile imageFile);

  Flux<String> chatWithStream(String inputMessage);
}
