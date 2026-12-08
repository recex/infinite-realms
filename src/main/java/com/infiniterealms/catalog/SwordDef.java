package com.infiniterealms.catalog;

import com.infiniterealms.rarity.Rarity;

/**
 * Definicao de uma espada. "spellId" liga a espada a magia cujo tema ela carrega (as habilidades da espada partem dos ataques
 * dessa magia). O documento cita "catalogo original do projeto" para habilidades proprias, que NAO foi fornecido: ate la,
 * as habilidades de cada espada derivam da magia vinculada e nenhuma habilidade "aprovada" e inventada aqui.
 * spellId pode ser null quando o tema nao corresponde a uma magia (Eternidade, Infinito, Realidade).
 */
public record SwordDef(String id, String name, Rarity rarity, String spellId) {}
