package com.interview.yral.backend.controller

import com.interview.yral.backend.dto.ResponseDTO
import com.interview.yral.backend.dto.VideoInteraction
import com.interview.yral.backend.dto.VideoResponseDTO
import com.interview.yral.backend.service.LinkService
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import java.util.concurrent.ConcurrentHashMap


@RestController
@RequestMapping("/yral/reels")
class ReelsController(
    private val linkService: LinkService,
) {

    private val logger: Logger = LoggerFactory.getLogger(javaClass)

    private val interactions = ConcurrentHashMap<Int, VideoInteraction>()
    @GetMapping("/links")
    fun getLinks(
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "10") size: Int
    ): ResponseDTO<List<VideoResponseDTO>> {

        val links = linkService.getLinks(page, size)
        val total = linkService.total()

        return ResponseDTO(
            success = true,
            message = "Links fetched successfully",
            data = links,
            page = page,
            size = size,
            total = total
        )
    }

    @PostMapping("/like")
    fun likeVideo(@RequestParam videoId: Int): VideoInteraction {
        val video = interactions.computeIfAbsent(videoId) { VideoInteraction() }
        video.likes += 1
        return video
    }

    @PostMapping("/comment")
    fun commentVideo(@RequestParam videoId: Int, @RequestParam comment: String): VideoInteraction {
        val video = interactions.computeIfAbsent(videoId) { VideoInteraction() }
        video.comments.add(comment)
        return video
    }

    @GetMapping("/interactions")
    fun getInteractions(@RequestParam videoId: Int): VideoInteraction {
        return interactions.getOrDefault(videoId, VideoInteraction())
    }

}