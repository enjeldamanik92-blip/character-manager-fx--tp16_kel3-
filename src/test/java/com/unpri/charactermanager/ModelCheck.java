
package com.unpri.charactermanager;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

public class ModelCheck {

    public static void main(String[] args) {
        checkAverageLevelWhenEmpty();
        checkAverageLevelSingleCharacter();
        checkAverageLevelMultipleCharacters();
        checkAverageLevelDecimal();
        checkMinimumLevelValidation();
        checkBlankNameValidation();
        checkCharacterData();

        System.out.println("Semua skenario ModelCheck berhasil dijalankan!");
    }

    private static void checkAverageLevelWhenEmpty() {
        CharacterManager manager = new CharacterManager();

        double avg = manager.getAverageLevel();

        if (avg != 0.0) {
            throw new AssertionError("Rata-rata saat kosong harus 0.0");
        }
    }

    private static void checkAverageLevelSingleCharacter() {
        CharacterManager manager = new CharacterManager();

        manager.addCharacter(
            new Character("Aria", CharacterType.MAGE, 15)
        );

        double avg = manager.getAverageLevel();

        if (avg != 15.0) {
            throw new AssertionError("Rata-rata harus 15.0");
        }
    }

    private static void checkAverageLevelMultipleCharacters() {
        CharacterManager manager = new CharacterManager();

        manager.addCharacter(
            new Character("Aria", CharacterType.MAGE, 10)
        );
        manager.addCharacter(
            new Character("Kael", CharacterType.WARRIOR, 20)
        );
        manager.addCharacter(
            new Character("Lyra", CharacterType.ARCHER, 30)
        );

        double avg = manager.getAverageLevel();

        if (avg != 20.0) {
            throw new AssertionError("Rata-rata harus 20.0");
        }
    }

    private static void checkAverageLevelDecimal() {
        CharacterManager manager = new CharacterManager();

        manager.addCharacter(
            new Character("A", CharacterType.WARRIOR, 1)
        );
        manager.addCharacter(
            new Character("B", CharacterType.MAGE, 2)
        );

        double avg = manager.getAverageLevel();

        if (Math.abs(avg - 1.5) > 0.0001) {
            throw new AssertionError("Rata-rata harus 1.5");
        }
    }

    private static void checkMinimumLevelValidation() {
        try {
            new Character("Zed", CharacterType.WARRIOR, -5);
            throw new AssertionError("Level negatif seharusnya ditolak");
        } catch (IllegalArgumentException e) {
            // Validasi berhasil.
        }
    }

    private static void checkBlankNameValidation() {
        try {
            new Character("   ", CharacterType.WARRIOR, 5);
            throw new AssertionError("Nama kosong seharusnya ditolak");
        } catch (IllegalArgumentException e) {
            // Validasi berhasil.
        }
    }

    private static void checkCharacterData() {
        Character c = new Character("Nox", CharacterType.MAGE, 12);

        if (!c.getName().equals("Nox")) {
            throw new AssertionError("Nama karakter tidak sesuai");
        }

        if (c.getLevel() != 12) {
            throw new AssertionError("Level karakter tidak sesuai");
        }

        if (c.getType() != CharacterType.MAGE) {
            throw new AssertionError("Tipe karakter tidak sesuai");
        }
    }
    
}
