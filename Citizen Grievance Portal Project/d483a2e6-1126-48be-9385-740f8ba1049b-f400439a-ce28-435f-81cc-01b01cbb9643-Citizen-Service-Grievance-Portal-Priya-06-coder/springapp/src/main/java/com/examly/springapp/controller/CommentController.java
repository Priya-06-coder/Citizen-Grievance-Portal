package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Comment;
import com.examly.springapp.service.CommentService;

@RestController
@RequestMapping("/api/comments")
public class CommentController {

    @Autowired
    private CommentService commentService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Comment addComment(@RequestBody Comment comment){
        return commentService.saveComment(comment);
    }

    @GetMapping
    public List<Comment> getAllGrievances() {
        return commentService.getAllComments(); // 204
    }

    @GetMapping("/{id}")
    public Comment getGrievanceById(@PathVariable Long id) {
        return commentService.getCommentById(id); // 404
    }

    @PutMapping("/{id}")
    public Comment updaComment(@PathVariable Long id,@RequestBody Comment comment){
        return commentService.updateComment(id,comment);
    }

}
