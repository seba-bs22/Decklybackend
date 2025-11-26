package com.decklybuytcg.backend.service;

import net.tcgdex.sdk.TCGdexClient;
import net.tcgdex.sdk.models.Card;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CardService {

    private final TCGdexClient client;

    public CardService() {
        this.client = new TCGdexClient(); // Inicializa el SDK
    }

    /**
     * Obtiene una carta por su ID
     */
    public Card getCardById(String id) {
        return client.cards().getById(id);
    }

    /**
     * Busca cartas por nombre
     */
    public List<Card> getCardsByName(String name) {
        return client.cards().search(name);
    }
}
