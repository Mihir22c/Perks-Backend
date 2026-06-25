package com.perks.bootstrap

import com.perks.domain.Offer
import com.perks.repository.OfferRepository
import org.springframework.boot.ApplicationArguments
import org.springframework.boot.ApplicationRunner
import org.springframework.stereotype.Component

/** Seeds a few demo offers on first start so GET /api/offers is never empty. */
@Component
class DataSeeder(private val offerRepository: OfferRepository) : ApplicationRunner {

    override fun run(args: ApplicationArguments?) {
        if (offerRepository.count() > 0L) return
        offerRepository.saveAll(
            listOf(
                Offer(
                    title = "20% off your next coffee",
                    merchant = "Bean & Brew",
                    description = "Show this offer at the counter for 20% off any drink.",
                    imageUrl = "https://picsum.photos/seed/coffee/400/300",
                    discountPercent = 20,
                ),
                Offer(
                    title = "Buy one get one free",
                    merchant = "Pasta Palace",
                    description = "Two mains for the price of one, Mon-Wed.",
                    imageUrl = "https://picsum.photos/seed/pasta/400/300",
                    discountPercent = 50,
                ),
                Offer(
                    title = "Free dessert with any meal",
                    merchant = "Sweet Corner",
                    description = "A complimentary dessert with every main course.",
                    imageUrl = "https://picsum.photos/seed/dessert/400/300",
                    discountPercent = null,
                ),
                Offer(
                    title = "15% off groceries",
                    merchant = "FreshMart",
                    description = "Loyalty members save 15% every Friday.",
                    imageUrl = "https://picsum.photos/seed/grocery/400/300",
                    discountPercent = 15,
                ),
            ),
        )
    }
}
