package com.unpri.charactermanager.model;

import java.util.Objects;

public class Character {

    private String name;
    private CharacterType type;
    private int level;
    private int hitPoints;
    private int attack;
    private int mana;

    // Constructor dasar.
    public Character(String name, CharacterType type) {
        this.level = 1;
        setName(name);
        setType(type);
        calculateStats();
    }

    // Constructor dengan level.
    public Character(String name, CharacterType type, int level) {
        this.level = 1;
        setName(name);
        setType(type);
        setLevel(level);
    }

    // Constructor dengan level dan mana.
    public Character(String name, CharacterType type, int level, int mana) {
        this.level = 1;
        setName(name);
        setType(type);
        setLevel(level);
        setMana(mana);
    }

    // Menghitung statistik karakter berdasarkan level.
    private void calculateStats() {
        hitPoints = 100 + (level * 20);
        attack = 10 + (level * 5);
    }

    // Getter dan setter nama.
    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Nama tidak boleh kosong."
            );
        }

        if (name.trim().length() > 20) {
            throw new IllegalArgumentException(
                "Nama maksimal 20 karakter."
            );
        }

        this.name = name.trim();
    }

    // Getter dan setter tipe karakter.
    public CharacterType getType() {
        return type;
    }

    public void setType(CharacterType type) {
        if (type == null) {
            throw new IllegalArgumentException(
                "Tipe karakter tidak boleh kosong."
            );
        }

        if (type == CharacterType.MAGE && level > 60) {
            throw new IllegalArgumentException(
                "Level MAGE maksimal 60."
            );
        }

        this.type = type;
    }

    // Getter dan setter level.
    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        if (level < 1 || level > 99) {
            throw new IllegalArgumentException(
                "Level harus antara 1 sampai 99."
            );
        }

        if (type == CharacterType.MAGE && level > 60) {
            throw new IllegalArgumentException(
                "Level MAGE maksimal 60."
            );
        }

        this.level = level;
        calculateStats();
    }

    // Getter HP.
    public int getHitPoints() {
        return hitPoints;
    }

    // Getter attack lama.
    public int getAttack() {
        return attack;
    }

    // Getter attack sesuai kontrak TP16.
    public int getAttackPower() {
        return attack;
    }

    // Getter dan setter mana.
    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        if (mana < 0) {
            throw new IllegalArgumentException(
                "Mana tidak boleh negatif."
            );
        }

        this.mana = mana;
    }

    // Memeriksa apakah karakter masih hidup.
    public boolean isAlive() {
        return hitPoints > 0;
    }

    // Menampilkan informasi karakter.
    @Override
    public String toString() {
        return "Character{" +
                "name='" + name + '\'' +
                ", type=" + type +
                ", level=" + level +
                ", hitPoints=" + hitPoints +
                ", attack=" + attack +
                ", mana=" + mana +
                '}';
    }

    // Membandingkan karakter berdasarkan nama.
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Character)) {
            return false;
        }

        Character other = (Character) obj;

        return name.equalsIgnoreCase(other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name.toLowerCase());
    }
}