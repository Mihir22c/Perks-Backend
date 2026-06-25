package com.perks.web

import com.perks.dto.OfferDto
import com.perks.service.OfferService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/offers")
@Tag(name = "Offers")
class OfferController(private val offerService: OfferService) {

    @Operation(summary = "List all current offers (public)")
    @GetMapping
    fun offers(): List<OfferDto> = offerService.all()
}
