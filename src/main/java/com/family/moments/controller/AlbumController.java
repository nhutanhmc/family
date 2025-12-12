package com.family.moments.controller;

import com.family.moments.dto.request.AlbumCreationRequest;
import com.family.moments.entity.Album;
import com.family.moments.service.AlbumService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/albums")
@RequiredArgsConstructor
public class AlbumController {

    private final AlbumService albumService;

    @PostMapping
    public Album createAlbum(@RequestBody @Valid AlbumCreationRequest request) {
        return albumService.createAlbum(request);
    }

    @PostMapping("/{albumId}/add/{mediaId}")
    public String addMediaToAlbum(@PathVariable UUID albumId, @PathVariable UUID mediaId) {
        albumService.addMediaToAlbum(albumId, mediaId);
        return "Đã thêm ảnh vào album thành công!";
    }

    @GetMapping("/{id}")
    public com.family.moments.dto.response.AlbumResponse getAlbumDetail(@PathVariable UUID id) {
        return albumService.getAlbumDetail(id);
    }
}