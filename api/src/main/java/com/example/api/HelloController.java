package com.example.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.example.api.entities.GreetingEntity;


@RestController
@RequestMapping("/api")
public class HelloController {

  @Autowired
  private GreetingRepository repository;

  @GetMapping("/hello")
  public String hello(@RequestParam String lang) {
    GreetingEntity entity = this.repository.findFirstByLang(lang);
    return entity.text;
  }
}

