package com.family.moments.controller;

import com.family.moments.dto.request.CommentRequest;
import com.family.moments.dto.response.CommentResponse; // Nhớ import DTO
import com.family.moments.service.CommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    // Sửa kiểu trả về ở đây
    @PostMapping
    public CommentResponse addComment(@RequestBody @Valid CommentRequest request) {
        return commentService.addComment(request);
    }

    @GetMapping("/{mediaId}")
    public List<CommentResponse> getComments(@PathVariable UUID mediaId) {
        return commentService.getCommentsByMedia(mediaId);
    }
}