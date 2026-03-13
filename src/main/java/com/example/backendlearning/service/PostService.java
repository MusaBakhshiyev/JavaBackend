package com.example.backendlearning.service;

import com.example.backendlearning.client.PostClient;
import com.example.backendlearning.client.dto.PostDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {
    private final PostClient postClient;

    public List<PostDto>  getAllPosts(){
        return postClient.getAllPosts();
    }

    public PostDto getPostById(Long id) {
        return postClient.getPostById(id);
    }

}
