package com.perks.service

import com.perks.domain.Offer
import com.perks.dto.OfferDto
import com.perks.repository.OfferRepository
import org.springframework.stereotype.Service

@Service
class OfferService(private val offerRepository: OfferRepository) {

    fun all(): List<OfferDto> = offerRepository.findAll().map { it.toDto() }
}

internal fun Offer.toDto() = OfferDto(
    id = requireNotNull(id),
    title = title,
    merchant = merchant,
    description = description,
    imageUrl = imageUrl,
    discountPercent = discountPercent,
)
