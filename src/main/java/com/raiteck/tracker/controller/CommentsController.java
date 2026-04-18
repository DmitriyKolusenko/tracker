package com.raiteck.tracker.controller;

import com.raiteck.tracker.entity.Comment;
import com.raiteck.tracker.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
@RequiredArgsConstructor
public class CommentsController {
    private CommentService commentService;

    @PostMapping
    public ResponseEntity<Comment> addComment(@RequestBody Comment comment) {
        try {
            Comment savedComment = commentService.addComment(comment);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedComment);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
    }

//    @GetMapping("/task/{taskId}")
//    public ResponseEntity<List<Comment>> getCommentsForTask(@PathVariable Long taskId) {
//        List<Comment> comments = commentService.getCommentsForTask(taskId);
//        return ResponseEntity.ok(comments);
//    }
}