package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import com.example.demo.model.Post;
import com.example.demo.repository.PostRepository;
import com.example.demo.service.PostService;

@SpringBootTest
class DemoApplicationTests {

	@MockBean
	PostRepository postRepository;

	@Autowired
	PostService postService;

	@Test
	void testListPostPaginated() {
		Pageable pageable = PageRequest.of(0, 2);

		List<Post> posts = List.of(
				new Post(1L, "Alice", "Hello World"),
				new Post(2L, "Bob", "My first post"));

		Page<Post> page = new PageImpl<>(posts, pageable, posts.size());

		when(postRepository.findAll(pageable)).thenReturn(page);

		Page<Post> result = postService.listPosts(pageable);

		assertEquals(2, result.getContent().size());
		assertEquals(posts.get(0), result.getContent().get(0));
		assertEquals(posts.get(1), result.getContent().get(1));
	}
}
