package com.unpri.charactermanager.controller;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Tooltip;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.VBox;

import java.util.ArrayList;

public class CharacterController {

    @FXML private TextField nameField;
    @FXML private ChoiceBox<CharacterType> typeChoiceBox;
    @FXML private TextField levelField;

    @FXML private VBox characterCardArea;

    @FXML private Label statusBar;
    @FXML private Label averageLevelLabel;
    @FXML private Label nameCounterLabel;

    @FXML private Button saveButton;
    @FXML private Button resetButton;
    @FXML private Button deleteButton;

    @FXML private ComboBox<CharacterType> filterTypeComboBox;

    private CharacterManager manager;
    private Character selectedCharacter;

    // Inisialisasi komponen
    @FXML
    public void initialize() {

        typeChoiceBox.getItems().setAll(CharacterType.values());
        typeChoiceBox.setValue(CharacterType.WARRIOR);

        filterTypeComboBox.getItems().setAll(CharacterType.values());
        filterTypeComboBox.setPromptText("All Types");

        // Penghitung karakter
        nameField.textProperty().addListener(
            (observable, oldValue, newValue) -> {

                int length = newValue.length();

                nameCounterLabel.setText(length + "/20");

                if (length > 20) {
                    nameCounterLabel.setStyle(
                        "-fx-text-fill: #ef4444; -fx-font-size: 11;"
                    );
                } else {
                    nameCounterLabel.setStyle(
                        "-fx-text-fill: #93c5fd; -fx-font-size: 11;"
                    );
                }
            }
        );

        // Tombol Save nonaktif jika nama kosong
        saveButton.disableProperty().bind(
            nameField.textProperty().isEmpty()
        );

        // Filter karakter
        filterTypeComboBox.setOnAction(
            event -> refreshList()
        );

        // Tombol Delete
        deleteButton.setOnAction(
            event -> handleDelete()
        );

        deleteButton.setDisable(true);

        // Tombol Escape untuk reset form
        nameField.setOnKeyPressed(event -> {

            if (event.getCode() == KeyCode.ESCAPE) {
                handleReset();
            }
        });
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

    // Menyimpan karakter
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
                statusBar.setText(
                    "Level harus antara 1 sampai 99."
                );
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

                selectedCharacter = null;
                deleteButton.setDisable(true);

                resetForm();
                refreshList();

            } else {

                statusBar.setText(
                    "Nama karakter sudah digunakan."
                );
            }

        } catch (NumberFormatException e) {

            statusBar.setText("Level harus berupa angka.");

        } catch (IllegalArgumentException e) {

            statusBar.setText(e.getMessage());
        }
    }

    // Reset form
    @FXML
    public void handleReset() {

        resetForm();
        statusBar.setText("Form berhasil direset.");
    }

    private void resetForm() {

        nameField.clear();
        levelField.clear();

        typeChoiceBox.setValue(CharacterType.WARRIOR);
    }

    // Menghapus karakter terpilih
    private void handleDelete() {

        if (manager == null || selectedCharacter == null) {

            statusBar.setText(
                "Pilih karakter yang ingin dihapus."
            );

            return;
        }

        String characterName = selectedCharacter.getName();

        boolean berhasil = manager.removeCharacter(
            characterName
        );

        if (berhasil) {

            statusBar.setText(
                "Karakter " + characterName
                + " berhasil dihapus."
            );

            selectedCharacter = null;
            deleteButton.setDisable(true);

            refreshList();

        } else {

            statusBar.setText("Karakter gagal dihapus.");
        }
    }

    // Memilih kartu karakter
    private void selectCharacter(Character character) {

        selectedCharacter = character;

        deleteButton.setDisable(false);

        statusBar.setText(
            "Karakter dipilih: " + character.getName()
            + " | Tipe: " + character.getType()
            + " | Level: " + character.getLevel()
        );

        refreshList();
    }

    // Menampilkan daftar karakter
    public void refreshList() {

        if (manager == null) {
            return;
        }

        characterCardArea.getChildren().clear();

        ArrayList<Character> characters;

        CharacterType filterType =
            filterTypeComboBox.getValue();

        if (filterType == null) {

            characters = manager.getAllCharacters();

        } else {

            characters = manager.findByType(filterType);
        }

        if (characters.isEmpty()) {

            Label emptyLabel = new Label(
                "Belum ada karakter. Silakan tambahkan karakter baru."
            );

            emptyLabel.setStyle(
                "-fx-text-fill: #aab7ca;"
                + "-fx-font-size: 14px;"
                + "-fx-padding: 20;"
            );

            characterCardArea.getChildren().add(emptyLabel);

        } else {

            for (Character character : characters) {

                VBox card = new VBox(8);

                updateCardStyle(
                    card,
                    character == selectedCharacter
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

                // Tooltip
                Tooltip.install(
                    card,
                    new Tooltip(
                        "Klik untuk memilih karakter\n"
                        + "Double-click untuk menyalin nama"
                    )
                );

                // Hover
                card.setOnMouseEntered(event -> {

                    if (character != selectedCharacter) {

                        card.setStyle(
                            "-fx-background-color: #334155;"
                            + "-fx-background-radius: 10;"
                            + "-fx-padding: 15;"
                            + "-fx-border-color: #60a5fa;"
                            + "-fx-border-radius: 10;"
                        );
                    }
                });

                card.setOnMouseExited(event -> {

                    updateCardStyle(
                        card,
                        character == selectedCharacter
                    );
                });

                // Klik dan double-click
                card.setOnMouseClicked(event -> {

                    if (event.getClickCount() == 2) {

                        selectedCharacter = character;

                        deleteButton.setDisable(false);

                        nameField.setText(
                            character.getName()
                        );

                        nameField.requestFocus();

                        nameField.positionCaret(
                            nameField.getText().length()
                        );

                        statusBar.setText(
                            "Nama " + character.getName()
                            + " disalin ke form."
                        );

                        refreshList();

                    } else {

                        selectCharacter(character);
                    }
                });

                characterCardArea.getChildren().add(card);
            }
        }

        // Memperbarui informasi total dan rata-rata
        averageLevelLabel.setText(
            String.format(
                "Total: %d | Rata-rata level: %.2f",
                manager.getTotalCharacters(),
                manager.getAverageLevel()
            )
        );
    }

    // Mengatur tampilan kartu
    private void updateCardStyle(
        VBox card,
        boolean selected
    ) {

        if (selected) {

            card.setStyle(
                "-fx-background-color: #1d4ed8;"
                + "-fx-background-radius: 10;"
                + "-fx-padding: 15;"
                + "-fx-border-color: #60a5fa;"
                + "-fx-border-width: 2;"
                + "-fx-border-radius: 10;"
            );

        } else {

            card.setStyle(
                "-fx-background-color: #263449;"
                + "-fx-background-radius: 10;"
                + "-fx-padding: 15;"
                + "-fx-border-color: #475569;"
                + "-fx-border-radius: 10;"
            );
        }
    }
}
