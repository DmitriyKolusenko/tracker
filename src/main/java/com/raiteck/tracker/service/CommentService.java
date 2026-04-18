package com.raiteck.tracker.service;

import com.raiteck.tracker.entity.Comment;

import java.util.List;

public interface CommentService {
    Comment addComment(Comment comment);
//    List<Comment> getCommentsForTask(Long taskId);
}