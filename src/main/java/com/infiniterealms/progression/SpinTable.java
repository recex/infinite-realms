package com.infiniterealms.progression;

import com.infiniterealms.catalog.SpellDef;
import com.infiniterealms.catalog.Spells;

import java.util.List;
import java.util.Random;

/**
 * Sorteio de magia por peso de raridade. O peso vale POR MAGIA (nao e dividido pelo numero de magias da raridade): assim a chance
 * de cada magia cai sempre que a raridade sobe. Dividir pelo total fazia uma magia Celestial (2 na raridade) sair tao facil quanto
 * uma Mitica (6 na raridade), invertendo a progressao do documento; o teste quantoMaisRaraMenorAChanceDeCadaMagia pegou isso.
 */
public final class SpinTable {
    private SpinTable() {}

    public static double weightOf(SpellDef d) {
        return d.rarity().spinWeight();
    }

    public static double totalWeight() {
        double t = 0;
        for (SpellDef d : Spells.all()) t += weightOf(d);
        return t;
    }

    public static SpellDef roll(Random rng) {
        double x = rng.nextDouble() * totalWeight();
        List<SpellDef> all = Spells.all();
        for (SpellDef d : all) { x -= weightOf(d); if (x < 0) return d; }
        return all.get(all.size() - 1);
    }

    /** Probabilidade (0..1) de uma magia sair em um spin. */
    public static double probability(SpellDef d) { return weightOf(d) / totalWeight(); }
}
