package com.campus.helpboard;

import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/posts/{postId}/replies")
@CrossOrigin(origins = "*") // testing-kku mattum
public class ReplyController {
    private final ReplyRepository repo;
    public ReplyController(ReplyRepository repo) { this.repo = repo; }

    @GetMapping
    public List<Reply> all(@PathVariable Long postId) {
        return repo.findByPostId(postId);
    }

    @PostMapping
    public Reply add(@PathVariable Long postId, @RequestBody Reply reply) {
        reply.id = null;
        reply.postId = postId;
        return repo.save(reply);
    }
}