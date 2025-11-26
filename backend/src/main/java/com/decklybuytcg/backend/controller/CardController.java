package com.decklybuytcg.backend.controller;

import com.decklybuytcg.backend.service.CardService;
import net.tcgdex.sdk.models.Card;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cards")
public class CardController {

    private final CardService cardService;

    public CardController(CardService cardService) {
        this.cardService = cardService;
    }

    /**
     * GET /api/cards/{id} -> Obtiene carta por ID
     */
    @GetMapping("/{id}")
    public Card getCardById(@PathVariable String id) {
        return cardService.getCardById(id);
    }

    /**
     * GET /api/cards/search?name=nombre -> Busca cartas por nombre
     */
    @GetMapping("/search")
    public List<Card> getCardByName(@RequestParam String name) {
        return cardService.getCardsByName(name);
    }
}
