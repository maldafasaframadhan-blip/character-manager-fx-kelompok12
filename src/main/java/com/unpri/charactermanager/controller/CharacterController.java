package com.unpri.charactermanager.controller;

import java.util.List;
import java.util.stream.Collectors;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class CharacterController {

    @FXML
    private TextField nameField;

    @FXML
    private ChoiceBox<CharacterType> typeChoiceBox;

    @FXML
    private TextField levelField;

    @FXML
    private VBox characterCardArea;

    @FXML
    private Label statusBar;

    @FXML
    private Label averageLevelLabel;

    @FXML
    private Button saveButton;

    @FXML
    private Button resetButton;

    @FXML
    private CheckBox mageOnlyCheckBox;

    private CharacterManager manager;

    // Inisialisasi pilihan tipe karakter
    @FXML
    public void initialize() {

        typeChoiceBox.getItems().setAll(CharacterType.values());
        typeChoiceBox.setValue(CharacterType.WARRIOR);

        // Listener untuk fitur filter MAGE
        mageOnlyCheckBox.selectedProperty().addListener(
                (observable, oldValue, newValue) -> refreshList()
        );
    }

    // Menghubungkan Controller dengan Model
    public void setManager(CharacterManager manager) {
        this.manager = manager;
        refreshList();
    }

    // Validasi nama karakter
    private String validateName(String name) {

        if (name == null || name.trim().isEmpty()) {
            return "Nama karakter wajib diisi.";
        }

        name = name.trim();

        if (name.length() > 20) {
            return "Nama maksimal 20 karakter.";
        }

        if (!name.matches("^[\\p{L}][\\p{L} '\\-]*$")) {
            return "Nama hanya boleh berisi huruf, spasi, tanda petik, dan tanda hubung.";
        }

        if (manager.isNameTaken(name)) {
            return "Nama karakter sudah digunakan.";
        }

        return null;
    }

    // Tombol Simpan
    @FXML
    public void handleSave() {

        if (manager == null) {
            statusBar.setText("Model belum terhubung.");
            return;
        }

        String name = nameField.getText();
        String validationMessage = validateName(name);

        if (validationMessage != null) {
            statusBar.setText(validationMessage);
            return;
        }

        String levelText = levelField.getText();

        if (levelText == null || levelText.trim().isEmpty()) {
            statusBar.setText("Level karakter wajib diisi.");
            return;
        }

        CharacterType selectedType = typeChoiceBox.getValue();

        if (selectedType == null) {
            statusBar.setText("Silakan pilih tipe karakter.");
            return;
        }

        try {

            int level = Integer.parseInt(levelText.trim());

            if (level < 1 || level > 99) {
                statusBar.setText("Level harus antara 1 sampai 99.");
                return;
            }

            Character character = new Character(
                    name.trim(),
                    selectedType,
                    level
            );

            boolean berhasil = manager.addCharacter(character);

            if (berhasil) {

                statusBar.setText(
                        "Karakter " + character.getName()
                        + " berhasil ditambahkan."
                );

                resetForm();
                refreshList();

            } else {

                statusBar.setText("Nama karakter sudah digunakan.");
            }

        } catch (NumberFormatException e) {

            statusBar.setText("Level harus berupa angka.");

        } catch (IllegalArgumentException e) {

            statusBar.setText(e.getMessage());
        }
    }

    // Tombol Reset
    @FXML
    public void handleReset() {

        resetForm();
        statusBar.setText("Form berhasil direset.");
    }

    // Mengosongkan form
    private void resetForm() {

        nameField.clear();
        levelField.clear();
        typeChoiceBox.setValue(CharacterType.WARRIOR);
    }

    // Memperbarui daftar karakter
    public void refreshList() {

        if (manager == null) {
            return;
        }

        characterCardArea.getChildren().clear();

        // Mengambil seluruh karakter dari Model
        List<Character> allCharacters = manager.getAllCharacters();

        // Memeriksa apakah filter MAGE sedang aktif
        boolean filterMage = mageOnlyCheckBox.isSelected();

        // Menyaring karakter berdasarkan tipe
        List<Character> displayedCharacters;

        if (filterMage) {

            displayedCharacters = allCharacters.stream()
                    .filter(character ->
                            character.getType() == CharacterType.MAGE)
                    .collect(Collectors.toList());

        } else {

            displayedCharacters = allCharacters;
        }

        // Menampilkan pesan jika daftar kosong
        if (displayedCharacters.isEmpty()) {

            Label emptyLabel;

            if (filterMage && !allCharacters.isEmpty()) {

                emptyLabel = new Label(
                        "Tidak ada karakter dengan tipe MAGE."
                );

            } else {

                emptyLabel = new Label(
                        "Belum ada karakter. Silakan tambahkan karakter baru."
                );
            }

            emptyLabel.setStyle(
                    "-fx-text-fill: #aab7ca;"
                    + "-fx-font-size: 14px;"
                    + "-fx-padding: 20;"
            );

            characterCardArea.getChildren().add(emptyLabel);

        } else {

            // Menampilkan kartu karakter
            for (Character character : displayedCharacters) {

                VBox card = new VBox(8);

                card.setStyle(
                        "-fx-background-color: #263449;"
                        + "-fx-background-radius: 10;"
                        + "-fx-padding: 15;"
                        + "-fx-border-color: #475569;"
                        + "-fx-border-radius: 10;"
                );

                Label nameLabel = new Label(
                        character.getName()
                );

                nameLabel.setStyle(
                        "-fx-font-size: 18px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-text-fill: white;"
                );

                Label typeLabel = new Label(
                        "Tipe: " + character.getType()
                );

                Label levelLabel = new Label(
                        "Level: " + character.getLevel()
                );

                Label hpLabel = new Label(
                        "HP: " + character.getHitPoints()
                );

                Label attackLabel = new Label(
                        "Attack: " + character.getAttack()
                );

                Label manaLabel = new Label(
                        "Mana: " + character.getMana()
                );

                typeLabel.setStyle("-fx-text-fill: #cbd5e1;");
                levelLabel.setStyle("-fx-text-fill: #cbd5e1;");
                hpLabel.setStyle("-fx-text-fill: #cbd5e1;");
                attackLabel.setStyle("-fx-text-fill: #cbd5e1;");
                manaLabel.setStyle("-fx-text-fill: #cbd5e1;");

                card.getChildren().addAll(
                        nameLabel,
                        typeLabel,
                        levelLabel,
                        hpLabel,
                        attackLabel,
                        manaLabel
                );

                characterCardArea.getChildren().add(card);
            }
        }

        // Statistik tetap menghitung seluruh karakter
        averageLevelLabel.setText(
                String.format(
                        "Total: %d | Rata-rata level: %.2f",
                        manager.getTotalCharacters(),
                        manager.getAverageLevel()
                )
        );
    }
}