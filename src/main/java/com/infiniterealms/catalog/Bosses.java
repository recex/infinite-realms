package com.infiniterealms.catalog;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Os 8 chefes (secao 6). Vinculo com dimensao e titulos sao propostas por tema; os NOMES sao os do documento. */
public final class Bosses {
    private static final List<BossDef> ALL = new ArrayList<>();

    private static void add(String id, String name, String title, String dim, int phases, boolean supreme) {
        ALL.add(new BossDef(id, name, title, dim, phases, supreme));
    }

    static {
        add("flame_king", "Rei das Chamas", "Soberano do Reino Infernal", "infernal", 3, false);
        add("glacial_dragon", "Dragão Glacial", "Tempestade Eterna", "glacial", 3, false);
        add("shadow_guardian", "Guardião das Sombras", "Sentinela do Abismo", "abyss", 3, false);
        add("celestial_angel", "Anjo Celestial", "Juiz dos Céus", "celestial", 3, false);
        add("cosmic_dragon", "Dragão Cósmico", "Devorador de Estrelas", "galaxy", 4, false);
        add("chaos_god", "Deus do Caos", "A Realidade Quebrada", "chaos", 4, false);
        add("time_god", "Deus do Tempo", "Senhor de Todos os Instantes", "time", 5, true);
        add("nuclear_god", "Deus Nuclear", "O Fim Luminoso", "nuclear", 5, true);
    }

    private Bosses() {}

    public static List<BossDef> all() { return Collections.unmodifiableList(ALL); }
}
