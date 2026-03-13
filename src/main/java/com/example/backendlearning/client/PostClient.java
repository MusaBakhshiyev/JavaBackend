package com.example.backendlearning.client;

import com.example.backendlearning.client.dto.PostDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "post-client", url = "http://jsonplaceholder.typicode.com")
public interface PostClient {

    @GetMapping("/posts")
    List<PostDto> getAllPosts();

    @GetMapping("/posts/{id}")
    PostDto getPostById(@PathVariable Long id);
}
