package com.unpri.charactermanager.model;

import java.util.Objects;

public class Character {
    private final String name;
    private final CharacterType type;
    private final int level;

    public Character(String name, CharacterType type, int level) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama karakter tidak boleh kosong.");
        }
        if (type == null) {
            throw new IllegalArgumentException("Tipe karakter tidak boleh null.");
        }
        if (level < 1 || level > 99) {
            throw new IllegalArgumentException("Level karakter harus berada di antara 1 sampai 99.");
        }

        this.name = name.trim();
        this.type = type;
        this.level = level;
    }

    public String getName() {
        return name;
    }

    public CharacterType getType() {
        return type;
    }

    public int getLevel() {
        return level;
    }

    public int getHitPoints() {
        return switch (type) {
            case WARRIOR -> 120 + (level - 1) * 18;
            case ASSASSIN -> 95 + (level - 1) * 13;
            case ARCHER -> 90 + (level - 1) * 12;
            case MAGE -> 80 + (level - 1) * 10;
        };
    }

    public int getAttackPower() {
        return switch (type) {
            case MAGE -> 22 + (level - 1) * 5;
            case ARCHER -> 18 + (level - 1) * 4;
            case ASSASSIN -> 20 + (level - 1) * 4;
            case WARRIOR -> 15 + (level - 1) * 3;
        };
    }

    @Override
    public String toString() {
        return name + " (" + type + ", Lv. " + level + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Character other)) return false;
        return name.equalsIgnoreCase(other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name.toLowerCase());
    }
}