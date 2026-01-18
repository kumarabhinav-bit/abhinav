package com.abhinav.portfolio.service;

import com.abhinav.portfolio.entity.Blog;
import com.abhinav.portfolio.repository.BlogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BlogService {

    private final BlogRepository blogRepository;

    public List<Blog> getPublishedBlogs() {
        return blogRepository.findByStatus("published");
    }

    public Blog getBlogBySlug(String slug) {
        return blogRepository.findBySlug(slug).orElseThrow(() -> new RuntimeException("Blog not found"));
    }

    public List<Blog> getAllBlogsForAdmin() {
        return blogRepository.findAll(Sort.by(Sort.Direction.DESC, "createdAt"));
    }

    public Blog createBlog(Blog blog) {
        return blogRepository.save(blog);
    }

    public Blog updateBlog(UUID id, Blog blog) {
        Blog existing = blogRepository.findById(id).orElseThrow(() -> new RuntimeException("Blog not found"));
        existing.setTitle(blog.getTitle());
        existing.setSlug(blog.getSlug());
        existing.setShortDesc(blog.getShortDesc());
        existing.setContentHtml(blog.getContentHtml());
        existing.setCoverImage(blog.getCoverImage());
        existing.setTags(blog.getTags());
        existing.setStatus(blog.getStatus());
        return blogRepository.save(existing);
    }

    public void deleteBlog(UUID id) {
        blogRepository.deleteById(id);
    }
}
