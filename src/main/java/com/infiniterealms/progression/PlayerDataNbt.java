package com.infiniterealms.progression;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Ponte entre PlayerData (Java puro) e NBT do Minecraft. Toda a logica mora em PlayerData; aqui so converte. */
public final class PlayerDataNbt {
    private PlayerDataNbt() {}

    public static CompoundTag write(PlayerData d) {
        Map<String, Object> m = d.toMap();
        CompoundTag t = new CompoundTag();
        t.putInt("level", (Integer) m.get("level"));
        t.putLong("xp", (Long) m.get("xp"));
        t.putInt("spins", (Integer) m.get("spins"));
        t.putString("equipped", (String) m.get("equipped"));
        ListTag u = new ListTag();
        for (Object id : (List<?>) m.get("unlocked")) u.add(StringTag.valueOf(String.valueOf(id)));
        t.put("unlocked", u);
        CompoundTag h = new CompoundTag();
        for (var e : ((Map<?, ?>) m.get("history")).entrySet()) h.putInt(String.valueOf(e.getKey()), ((Number) e.getValue()).intValue());
        t.put("history", h);
        return t;
    }

    public static PlayerData read(CompoundTag t) {
        if (t == null || t.isEmpty()) return new PlayerData();
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("level", t.contains("level") ? t.getInt("level") : 1);
        m.put("xp", t.getLong("xp"));
        m.put("spins", t.contains("spins") ? t.getInt("spins") : PlayerData.STARTING_SPINS);
        m.put("equipped", t.getString("equipped"));
        List<Object> u = new ArrayList<>();
        for (Tag e : t.getList("unlocked", Tag.TAG_STRING)) u.add(e.getAsString());
        m.put("unlocked", u);
        Map<String, Object> h = new LinkedHashMap<>();
        CompoundTag ht = t.getCompound("history");
        for (String k : ht.getAllKeys()) h.put(k, ht.getInt(k));
        m.put("history", h);
        return PlayerData.fromMap(m);
    }
}
