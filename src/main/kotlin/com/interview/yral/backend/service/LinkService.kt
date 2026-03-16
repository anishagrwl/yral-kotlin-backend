package com.interview.yral.backend.service

import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import com.fasterxml.jackson.module.kotlin.readValue
import com.interview.yral.backend.dto.LinksDTO
import com.interview.yral.backend.dto.VideoResponseDTO
import org.springframework.core.io.ClassPathResource
import org.springframework.stereotype.Service

@Service
class LinkService {

    private val links: List<VideoResponseDTO>

    init {
        val mapper = jacksonObjectMapper()
        val resource = ClassPathResource("links.json")
        val dto: LinksDTO = mapper.readValue(resource.inputStream)
        links = dto.links
    }

    fun getLinks(page: Int, size: Int): List<VideoResponseDTO> {

        val start = page * size
        val end = minOf(start + size, links.size)

        if (start >= links.size) return emptyList()

        return links.subList(start, end)
    }

    fun total(): Int = links.size
}