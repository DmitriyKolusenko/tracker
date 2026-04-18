package com.raiteck.tracker.service.impl;

import com.raiteck.tracker.entity.Comment;
import com.raiteck.tracker.repository.CommentRepository;
import com.raiteck.tracker.repository.ProcessTaskRepository;
import com.raiteck.tracker.repository.TaskRepository;
import com.raiteck.tracker.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {
    private final CommentRepository commentRepository;
    private final TaskRepository taskRepository;
    private final ProcessTaskRepository processTaskRepository;

    @Override
    public Comment addComment(Comment comment) {
        if (comment.getTask() != null) {
            taskRepository.findById(comment.getTask().getId())
                    .orElseThrow(() -> new RuntimeException("Task not found"));
        }
        if (comment.getProcessTask() != null) {
            processTaskRepository.findById(comment.getProcessTask().getIdProcessTask())
                    .orElseThrow(() -> new RuntimeException("Process Task not found"));
        }

        comment.setTime(LocalDateTime.now());
        return commentRepository.save(comment);
    }

//    @Override
//    public List<Comment> getCommentsForTask(Long taskId) {
//        return commentRepository.findByTaskId(taskId);
//    }
}