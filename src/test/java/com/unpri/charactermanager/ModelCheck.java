package com.unpri.charactermanager;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;

public class ModelCheck {

    public static void main(String[] args) {
        checkAverageLevelWhenEmpty();
        checkAverageLevelSingleCharacter();
        checkAverageLevelMultipleCharacters();
        checkAverageLevelDecimal();
        checkMinimumLevelValidation();
        checkBlankNameValidation();
        checkSummaryFormat();

        System.out.println("Semua skenario ModelCheck berhasil dijalankan!");
    }

    private static void checkAverageLevelWhenEmpty() {
        CharacterManager manager = new CharacterManager();
        double avg = manager.getAverageLevel();
        if (avg != 0.0) {
            throw new AssertionError("Harusnya 0.0 saat kosong, tetapi dapat: " + avg);
        }
    }

    private static void checkAverageLevelSingleCharacter() {
        CharacterManager manager = new CharacterManager();
        manager.addCharacter(new Character("Aria", 15));
        double avg = manager.getAverageLevel();
        if (avg != 15.0) {
            throw new AssertionError("Harusnya 15.0, tetapi dapat: " + avg);
        }
    }

    private static void checkAverageLevelMultipleCharacters() {
        CharacterManager manager = new CharacterManager();
        manager.addCharacter(new Character("Aria", 10));
        manager.addCharacter(new Character("Kael", 20));
        manager.addCharacter(new Character("Lyra", 30));
        double avg = manager.getAverageLevel();
        if (avg != 20.0) {
            throw new AssertionError("Harusnya 20.0, tetapi dapat: " + avg);
        }
    }

    private static void checkAverageLevelDecimal() {
        CharacterManager manager = new CharacterManager();
        manager.addCharacter(new Character("A", 1));
        manager.addCharacter(new Character("B", 2));
        double avg = manager.getAverageLevel();
        if (Math.abs(avg - 1.5) > 0.0001) {
            throw new AssertionError("Harusnya 1.5, tetapi dapat: " + avg);
        }
    }

    private static void checkMinimumLevelValidation() {
        Character c = new Character("Zed", -5);
        if (c.getLevel() < 1) {
            throw new AssertionError("Level tidak boleh kurang dari 1, dapat: " + c.getLevel());
        }
    }

    private static void checkBlankNameValidation() {
        Character c = new Character("   ", 5);
        if (c.getName() == null || c.getName().isBlank()) {
            throw new AssertionError("Nama tidak boleh kosong");
        }
    }

    private static void checkSummaryFormat() {
        Character c = new Character("Nox", 12);
        String summary = c.toSummary();
        if (summary == null || !summary.contains("Nox") || !summary.contains("12")) {
            throw new AssertionError("Ringkasan tidak sesuai: " + summary);
        }
    }
}