package com.unpri.charactermanager.model;

import java.util.ArrayList;

public class CharacterManager {

    private final ArrayList<Character> characters =
            new ArrayList<>();

    private static int totalCharacterCreated = 0;

    // Menambahkan karakter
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

    // Memeriksa nama duplikat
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

    // Mengambil semua karakter sesuai kontrak dosen
    public ArrayList<Character> getCharacters() {
        return new ArrayList<>(characters);
    }

    // Alias untuk kompatibilitas
    public ArrayList<Character> getAllCharacters() {
        return getCharacters();
    }

    // Mencari karakter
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

    // Menghapus karakter
    public boolean removeCharacter(String name) {

        Character character = findByName(name);

        if (character == null) {
            return false;
        }

        characters.remove(character);
        return true;
    }

    // Menghitung jumlah karakter
    public int getTotalCharacters() {
        return characters.size();
    }

    // Menghitung rata-rata level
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

    // Mencari karakter berdasarkan tipe
    public ArrayList<Character> findByType(CharacterType type) {

        ArrayList<Character> result = new ArrayList<>();

        for (Character character : characters) {
            if (character.getType() == type) {
                result.add(character);
            }
        }

        return result;
    }

    // Mencari karakter dengan attack tertinggi
    public Character findStrongest() {

        if (characters.isEmpty()) {
            return null;
        }

        Character strongest = characters.get(0);

        for (Character character : characters) {
            if (character.getAttackPower() >
                    strongest.getAttackPower()) {
                strongest = character;
            }
        }

        return strongest;
    }

    // Menghitung total karakter yang berhasil ditambahkan
    public static int getTotalCharacterCreated() {
        return totalCharacterCreated;
    }
}