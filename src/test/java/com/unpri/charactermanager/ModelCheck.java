package com.unpri.charactermanager;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

public class ModelCheck {

    public static void main(String[] args) {

        System.out.println("=== MODEL CHECK ===");

        // 1. Tes pembuatan karakter
        Character warrior = new Character("Arthas", CharacterType.WARRIOR, 5);

        if (warrior.getName().equals("Arthas")) {
            System.out.println("[PASS] Character berhasil dibuat");
        }

        // 2. Tes level tidak valid (0)
        try {
            new Character("Test", CharacterType.WARRIOR, 0);
            System.out.println("[FAIL] Level 0 seharusnya ditolak");
        } catch (IllegalArgumentException e) {
            System.out.println("[PASS] Level 0 berhasil ditolak");
        }

        // 3. Tes level tidak valid (100)
        try {
            new Character("Test2", CharacterType.WARRIOR, 100);
            System.out.println("[FAIL] Level 100 seharusnya ditolak");
        } catch (IllegalArgumentException e) {
            System.out.println("[PASS] Level 100 berhasil ditolak");
        }

        // 4. Tes penambahan karakter
        CharacterManager manager = new CharacterManager();

        if (manager.addCharacter(warrior)) {
            System.out.println("[PASS] Karakter berhasil ditambahkan");
        }

        // 5. Tes nama duplikat
        Character duplicate = new Character("Arthas", CharacterType.MAGE, 3);

        if (!manager.addCharacter(duplicate)) {
            System.out.println("[PASS] Nama karakter duplikat ditolak");
        }

        // 6. Tes rata-rata level
        Character mage = new Character("Merlin", CharacterType.MAGE, 7);
        manager.addCharacter(mage);

        double average = manager.getAverageLevel();

        if (average == 6.0) {
            System.out.println("[PASS] Rata-rata level benar: " + average);
        }

        System.out.println("=== SELESAI ===");
    }
}