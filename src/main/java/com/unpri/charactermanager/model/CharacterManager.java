package com.unpri.charactermanager.model;

import java.util.ArrayList;

public class CharacterManager {

    private final ArrayList<Character> characters = new ArrayList<>();

    private static int totalCharacterCreated = 0;

    // Menambahkan karakter baru.
    // Mengembalikan false jika nama sudah digunakan.
    public boolean addCharacter(Character character) {
        if (character == null) {
            throw new IllegalArgumentException(
                "Karakter tidak boleh kosong."
            );
        }

        if (isNameTaken(character.getName())) {
            return false;
        }

        characters.add(character);
        totalCharacterCreated++;

        return true;
    }

    // Memeriksa apakah nama karakter sudah digunakan.
    public boolean isNameTaken(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }

        for (Character character : characters) {
            if (character.getName().equalsIgnoreCase(name.trim())) {
                return true;
            }
        }

        return false;
    }

    // Mencari karakter berdasarkan nama.
    public Character findByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return null;
        }

        for (Character character : characters) {
            if (character.getName().equalsIgnoreCase(name.trim())) {
                return character;
            }
        }

        return null;
    }

    // Menghapus karakter berdasarkan nama.
    public boolean removeCharacter(String name) {
        Character character = findByName(name);

        if (character == null) {
            return false;
        }

        characters.remove(character);
        return true;
    }

    // Menghitung jumlah karakter saat ini.
    public int getTotalCharacters() {
        return characters.size();
    }

    // Mengambil salinan seluruh daftar karakter.
    public ArrayList<Character> getAllCharacters() {
        return new ArrayList<>(characters);
    }

    // Mempertahankan method lama.
    public ArrayList<Character> getCharacters() {
        return new ArrayList<>(characters);
    }

    // Menghitung rata-rata level karakter.
    public double getAverageLevel() {
        if (characters.isEmpty()) {
            return 0.0;
        }

        int totalLevel = 0;

        for (Character character : characters) {
            totalLevel += character.getLevel();
        }

        return (double) totalLevel / characters.size();
    }

    // Mencari karakter berdasarkan tipe.
    public ArrayList<Character> findByType(CharacterType type) {
        ArrayList<Character> result = new ArrayList<>();

        for (Character character : characters) {
            if (character.getType() == type) {
                result.add(character);
            }
        }

        return result;
    }

    // Mencari karakter dengan attack tertinggi.
    public Character findStrongest() {
        if (characters.isEmpty()) {
            return null;
        }

        Character strongest = characters.get(0);

        for (Character character : characters) {
            if (character.getAttackPower() > strongest.getAttackPower()) {
                strongest = character;
            }
        }

        return strongest;
    }

    // Mengambil jumlah seluruh objek karakter yang berhasil dibuat
    // dan ditambahkan melalui manager.
    public static int getTotalCharacterCreated() {
        return totalCharacterCreated;
    }
}