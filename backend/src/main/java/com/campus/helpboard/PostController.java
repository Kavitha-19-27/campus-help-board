package com.campus.helpboard;

import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/posts")
@CrossOrigin(origins = "*") // testing-kku mattum
public class PostController {
    private final PostRepository repo;
    public PostController(PostRepository repo) { this.repo = repo; }

    @GetMapping
    public List<Post> all() { return repo.findAll(); }

    @PostMapping
    public Post add(@RequestBody Post post) { return repo.save(post); }
}