package com.example.demo.repository;

import org.springframework.data.repository.PagingAndSortingRepository;

import com.example.demo.model.Post;

public interface PostRepository extends PagingAndSortingRepository<Post, Long> {
}
