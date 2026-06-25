package com.perks.repository

import com.perks.domain.Offer
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface OfferRepository : JpaRepository<Offer, UUID>
