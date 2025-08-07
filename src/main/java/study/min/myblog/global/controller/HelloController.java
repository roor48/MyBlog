package study.min.myblog.global.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public ResponseEntity<String> getHello() {
        return ResponseEntity.ok("get hello world!");
    }

    @PostMapping("/hello")
    public ResponseEntity<String> postHello() {
        return ResponseEntity.ok("post hello world!");
    }
}
