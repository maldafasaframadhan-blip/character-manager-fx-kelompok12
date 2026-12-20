package com.unpri.charactermanager.controller;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Tooltip;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.VBox;

import java.util.ArrayList;

public class CharacterController {

    @FXML private TextField nameField;
    @FXML private ChoiceBox<CharacterType> typeChoiceBox;
    @FXML private TextField levelField;

    @FXML private VBox characterCardArea;

    @FXML private Label statusBar;
    @FXML private Label averageLevelLabel;
    @FXML private Label nameCounter;

    @FXML private Button saveButton;
    @FXML private Button resetButton;
    @FXML private Button deleteButton;

    @FXML private ComboBox<CharacterType> filterCombo;

    private CharacterManager manager;
    private Character selectedCharacter;

    @FXML
    public void initialize() {

        typeChoiceBox.getItems().setAll(CharacterType.values());
        typeChoiceBox.setValue(CharacterType.WARRIOR);

        filterCombo.getItems().setAll(CharacterType.values());
        filterCombo.setPromptText("All Types");

        nameField.textProperty().addListener(
            (observable, oldValue, newValue) -> {

                int length = newValue.length();

                nameCounter.setText(length + "/20");

                if (length > 20) {
                    nameCounter.setStyle(
                        "-fx-text-fill: #ef4444; -fx-font-size: 11;"
                    );
                } else {
                    nameCounter.setStyle(
                        "-fx-text-fill: #93c5fd; -fx-font-size: 11;"
                    );
                }

                statusBar.setText("");
            }
        );

        saveButton.disableProperty().bind(
            Bindings.createBooleanBinding(
                () -> nameField.getText() == null
                    || nameField.getText().trim().isEmpty(),
                nameField.textProperty()
            )
        );

        deleteButton.setDisable(true);
    }

    public void setManager(CharacterManager manager) {
        this.manager = manager;
        refreshList();
    }

    @FXML
    private void handleFilter() {
        refreshList();
    }

    @FXML
    private void handleNameKey(KeyEvent event) {

        if (event.getCode() == KeyCode.ESCAPE) {
            resetForm();
            statusBar.setText("Form berhasil direset.");
            event.consume();
        }
    }

    @FXML
    public void handleSave() {

        if (manager == null) {
            statusBar.setText("Model belum terhubung.");
            return;
        }

        String name = nameField.getText();

        if (name == null || name.trim().isEmpty()) {
            statusBar.setText("Nama karakter wajib diisi.");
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

            Character character = new Character(
                name.trim(),
                selectedType,
                level
            );

            boolean berhasil = manager.addCharacter(character);

            if (berhasil) {

                selectedCharacter = null;
                deleteButton.setDisable(true);

                resetForm();
                refreshList();

                statusBar.setText(
                    "Karakter " + character.getName()
                    + " berhasil ditambahkan."
                );

            } else {
                statusBar.setText("Nama karakter sudah digunakan.");
            }

        } catch (NumberFormatException e) {
            statusBar.setText("Level harus berupa angka.");

        } catch (IllegalArgumentException e) {
            statusBar.setText(e.getMessage());
        }
    }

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

    @FXML
    private void handleDelete() {

        if (manager == null || selectedCharacter == null) {
            statusBar.setText("Pilih karakter yang ingin dihapus.");
            return;
        }

        String characterName = selectedCharacter.getName();

        boolean berhasil = manager.removeCharacter(characterName);

        if (berhasil) {

            selectedCharacter = null;
            deleteButton.setDisable(true);

            refreshList();

            statusBar.setText(
                "Karakter " + characterName + " berhasil dihapus."
            );

        } else {
            statusBar.setText("Karakter gagal dihapus.");
        }
    }

    private void selectCharacter(Character character) {

        if (selectedCharacter == character) {
            selectedCharacter = null;
            deleteButton.setDisable(true);
            statusBar.setText("Pilihan karakter dibatalkan.");

        } else {
            selectedCharacter = character;
            deleteButton.setDisable(false);

            statusBar.setText(
                "Karakter dipilih: " + character.getName()
                + " | Tipe: " + character.getType()
                + " | Level: " + character.getLevel()
            );
        }

        updateCardSelectionStyles();
    }

    public void refreshList() {

        if (manager == null || characterCardArea == null) {
            return;
        }

        characterCardArea.getChildren().clear();

        ArrayList<Character> characters;

        CharacterType filterType =
            filterCombo == null ? null : filterCombo.getValue();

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
                + " -fx-font-size: 14px;"
                + " -fx-padding: 20;"
            );

            characterCardArea.getChildren().add(emptyLabel);

        } else {

            for (Character character : characters) {

                VBox card = new VBox(8);

                card.setUserData(character);

                updateCardStyle(
                    card,
                    character == selectedCharacter
                );

                Label nameLabel = new Label(character.getName());
                nameLabel.setStyle(
                    "-fx-font-size: 18px;"
                    + " -fx-font-weight: bold;"
                    + " -fx-text-fill: white;"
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

                Tooltip.install(
                    card,
                    new Tooltip(
                        "Klik untuk memilih atau membatalkan pilihan."
                        + "\nDouble-click untuk menyalin nama."
                    )
                );

                card.setOnMouseEntered(event -> {
                    if (character != selectedCharacter) {
                        card.setStyle(
                            "-fx-background-color: #334155;"
                            + " -fx-background-radius: 10;"
                            + " -fx-padding: 15;"
                            + " -fx-border-color: #60a5fa;"
                            + " -fx-border-radius: 10;"
                        );
                    }
                });

                card.setOnMouseExited(event -> {
                    updateCardStyle(
                        card,
                        character == selectedCharacter
                    );
                });

                card.setOnMouseClicked(event -> {

                    if (event.getClickCount() == 2) {

                        selectedCharacter = character;
                        deleteButton.setDisable(false);

                        nameField.setText(character.getName());
                        nameField.requestFocus();

                        nameField.positionCaret(
                            nameField.getText().length()
                        );

                        statusBar.setText(
                            "Nama " + character.getName()
                            + " disalin ke form."
                        );

                        updateCardSelectionStyles();

                    } else if (event.getClickCount() == 1) {

                        selectCharacter(character);
                    }
                });

                characterCardArea.getChildren().add(card);
            }
        }

        averageLevelLabel.setText(
            characters.size() + " dari "
            + manager.getTotalCharacters()
            + " | Rata-rata level: "
            + String.format("%.2f", manager.getAverageLevel())
        );
    }

    private void updateCardSelectionStyles() {

        for (Node node : characterCardArea.getChildren()) {

            if (node instanceof VBox card
                    && card.getUserData() instanceof Character character) {

                updateCardStyle(
                    card,
                    character == selectedCharacter
                );
            }
        }
    }

    private void updateCardStyle(VBox card, boolean selected) {

        if (selected) {

            card.setStyle(
                "-fx-background-color: #1d4ed8;"
                + " -fx-background-radius: 10;"
                + " -fx-padding: 15;"
                + " -fx-border-color: #60a5fa;"
                + " -fx-border-width: 2;"
                + " -fx-border-radius: 10;"
            );

        } else {

            card.setStyle(
                "-fx-background-color: #263449;"
                + " -fx-background-radius: 10;"
                + " -fx-padding: 15;"
                + " -fx-border-color: #475569;"
                + " -fx-border-radius: 10;"
            );
        }
    }
}