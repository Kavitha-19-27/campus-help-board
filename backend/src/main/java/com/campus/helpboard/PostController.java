package com.campus.helpboard;

import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/posts")
@CrossOrigin(origins = "*") // testing-kku mattum
public class PostController {
    private final PostRepository repo;
    private final ReplyRepository replies;
    public PostController(PostRepository repo, ReplyRepository replies) {
        this.repo = repo;
        this.replies = replies;
    }

    @GetMapping
    public List<Post> all() { return repo.findAll(); }

    @PostMapping
    public Post add(@RequestBody Post post) { return repo.save(post); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        replies.deleteAll(replies.findByPostId(id));
        repo.deleteById(id);
    }
        @PutMapping("/{id}/solved")
    public Post solve(@PathVariable Long id) {
        Post post = repo.findById(id).orElseThrow();
        post.solved = true;
        return repo.save(post);
    }
}