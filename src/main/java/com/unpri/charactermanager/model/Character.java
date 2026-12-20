package com.unpri.charactermanager.model;

import java.util.Locale;
import java.util.Objects;

public class Character {

    private String name;
    private CharacterType type;
    private int level;
    private int hitPoints;
    private int attack;
    private int mana;

    // Constructor utama
    public Character(String name, CharacterType type, int level) {
        setName(name);
        setType(type);
        setLevel(level);
        this.mana = 0;
    }

    // Constructor tambahan
    public Character(String name, CharacterType type) {
        this(name, type, 1);
    }

    public Character(String name, CharacterType type, int level, int mana) {
        this(name, type, level);
        setMana(mana);
    }

    // Menghitung statistik karakter
    private void calculateStats() {
        hitPoints = 100 + (level * 20);
        attack = 10 + (level * 5);
    }

    // Getter dan setter nama
    public String getName() {
        return name;
    }

    public void setName(String name) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Nama tidak boleh kosong."
            );
        }

        String cleanName = name.trim();

        if (cleanName.length() > 20) {
            throw new IllegalArgumentException(
                "Nama maksimal 20 karakter."
            );
        }

        if (!cleanName.matches("^[\\p{L}][\\p{L} '\\-]*$")) {
            throw new IllegalArgumentException(
                "Nama hanya boleh berisi huruf, spasi, tanda petik, dan tanda hubung."
            );
        }

        this.name = cleanName;
    }

    // Getter dan setter tipe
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

    // Getter dan setter level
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

    // Getter statistik
    public int getHitPoints() {
        return hitPoints;
    }

    public int getAttack() {
        return attack;
    }

    public int getAttackPower() {
        return attack;
    }

    public int getMana() {
        return mana;
    }

    // Setter mana
    public void setMana(int mana) {

        if (mana < 0) {
            throw new IllegalArgumentException(
                "Mana tidak boleh negatif."
            );
        }

        this.mana = mana;
    }

    // Memeriksa apakah karakter masih hidup
    public boolean isAlive() {
        return hitPoints > 0;
    }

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

    // Karakter dianggap sama berdasarkan nama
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
        return Objects.hash(name.toLowerCase(Locale.ROOT));
    }
}