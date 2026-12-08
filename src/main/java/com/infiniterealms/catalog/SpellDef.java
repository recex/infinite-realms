package com.infiniterealms.catalog;

import com.infiniterealms.rarity.Rarity;

import java.util.List;

/**
 * Definicao de uma magia: nome, raridade, paleta, ataques (na ordem do documento), habilidade suprema e passiva.
 * Os "ataques" incluem os golpes finais (ex.: Time Dominion); "supreme" e a habilidade suprema nomeada (ex.: Omnipotent God).
 */
public record SpellDef(String id, String name, Rarity rarity, Palette palette, List<String> attacks, String supreme, String passive) {

    public SpellDef {
        attacks = List.copyOf(attacks);
    }

    public int attackCount() { return attacks.size(); }
}
