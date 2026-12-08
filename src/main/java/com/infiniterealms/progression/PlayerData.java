package com.infiniterealms.progression;

import com.infiniterealms.catalog.SpellDef;
import com.infiniterealms.catalog.Spells;
import com.infiniterealms.rarity.Rarity;

import java.util.*;

/**
 * Estado de progressao de um jogador (Java puro, sem Minecraft): nivel, XP, spins, magias desbloqueadas, magia equipada.
 * A serializacao e feita por mapa simples (toMap/fromMap) para ser testavel; a ponte com NBT fica em PlayerDataNbt.
 */
public final class PlayerData {
    public static final int SPINS_PER_LEVEL = 1;
    public static final int STARTING_SPINS = 3;

    private int level = 1;
    private long xpIntoLevel = 0;
    private int spins = STARTING_SPINS;
    private final LinkedHashSet<String> unlocked = new LinkedHashSet<>();
    private String equipped = null;
    private final Map<String, Integer> spinHistory = new LinkedHashMap<>();

    public int level() { return level; }
    public long xpIntoLevel() { return xpIntoLevel; }
    public long xpToNext() { return XpCurve.xpToNext(level); }
    public int spins() { return spins; }
    public String equipped() { return equipped; }
    public Set<String> unlocked() { return Collections.unmodifiableSet(unlocked); }
    public boolean has(String spellId) { return unlocked.contains(spellId); }
    public long totalXp() { return XpCurve.totalXpForLevel(level) + xpIntoLevel; }

    /** Ganha XP; sobe de nivel quantas vezes couber. Cada nivel concede spins. Retorna quantos niveis subiu. */
    public int addXp(long amount) {
        if (amount <= 0 || level >= XpCurve.MAX_LEVEL) return 0;
        xpIntoLevel += amount;
        int gained = 0;
        while (level < XpCurve.MAX_LEVEL && xpIntoLevel >= XpCurve.xpToNext(level)) {
            xpIntoLevel -= XpCurve.xpToNext(level);
            level++;
            spins += SPINS_PER_LEVEL + (level % 10 == 0 ? 2 : 0);   // bonus a cada 10 niveis
            gained++;
        }
        if (level >= XpCurve.MAX_LEVEL) xpIntoLevel = 0;
        return gained;
    }

    public void addSpins(int n) { if (n > 0) spins += n; }

    /** Magia so pode ser usada se o nivel do jogador alcanca o minimo da raridade dela. */
    public boolean meetsLevelFor(Rarity r) { return level >= r.requiredLevel; }

    /**
     * Gira uma vez: gasta 1 spin e sorteia uma magia por peso de raridade. Se ja a possui, nao duplica (devolve o resultado
     * mesmo assim, com isNew=false, e converte em XP). Retorna null sem spins.
     */
    public SpinResult spin(Random rng) {
        if (spins <= 0) return null;
        spins--;
        SpellDef got = SpinTable.roll(rng);
        boolean isNew = unlocked.add(got.id());
        spinHistory.merge(got.id(), 1, Integer::sum);
        if (equipped == null) equipped = got.id();
        long refund = 0;
        if (!isNew) { refund = 20L * got.rarity().tier; addXp(refund); }
        return new SpinResult(got, isNew, refund);
    }

    public record SpinResult(SpellDef spell, boolean isNew, long xpRefund) {}

    /** Equipa uma magia desbloqueada que o nivel permite. */
    public boolean equip(String spellId) {
        SpellDef d = Spells.byId(spellId);
        if (d == null || !unlocked.contains(spellId) || !meetsLevelFor(d.rarity())) return false;
        equipped = spellId;
        return true;
    }

    /** Desbloqueio direto (recompensa de chefe, missao). Nao consome spin. */
    public boolean unlock(String spellId) {
        if (Spells.byId(spellId) == null) return false;
        boolean isNew = unlocked.add(spellId);
        if (equipped == null) equipped = spellId;
        return isNew;
    }

    // ------------------------------------------------------------------ serializacao
    public Map<String, Object> toMap() {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("level", level); m.put("xp", xpIntoLevel); m.put("spins", spins);
        m.put("unlocked", new ArrayList<>(unlocked));
        m.put("equipped", equipped == null ? "" : equipped);
        m.put("history", new LinkedHashMap<>(spinHistory));
        return m;
    }

    @SuppressWarnings("unchecked")
    public static PlayerData fromMap(Map<String, Object> m) {
        PlayerData d = new PlayerData();
        if (m == null || m.isEmpty()) return d;
        d.level = Math.max(1, Math.min(XpCurve.MAX_LEVEL, ((Number) m.getOrDefault("level", 1)).intValue()));
        d.xpIntoLevel = Math.max(0L, ((Number) m.getOrDefault("xp", 0L)).longValue());
        d.spins = Math.max(0, ((Number) m.getOrDefault("spins", STARTING_SPINS)).intValue());
        for (Object o : (List<Object>) m.getOrDefault("unlocked", List.of()))
            if (Spells.byId(String.valueOf(o)) != null) d.unlocked.add(String.valueOf(o));   // ignora ids que nao existem mais
        String eq = String.valueOf(m.getOrDefault("equipped", ""));
        d.equipped = d.unlocked.contains(eq) ? eq : (d.unlocked.isEmpty() ? null : d.unlocked.iterator().next());
        Map<String, Object> h = (Map<String, Object>) m.getOrDefault("history", Map.of());
        for (var e : h.entrySet()) d.spinHistory.put(e.getKey(), ((Number) e.getValue()).intValue());
        if (d.xpIntoLevel >= XpCurve.xpToNext(d.level)) d.xpIntoLevel = 0;   // dado corrompido: nao deixa XP acima do teto
        return d;
    }
}
