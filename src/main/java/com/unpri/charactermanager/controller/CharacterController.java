
package com.unpri.charactermanager.controller;

import java.util.ArrayList;
import java.util.List;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;

public class CharacterController {

    @FXML private TextField nameField;
    @FXML private ChoiceBox<CharacterType> typeChoiceBox;
    @FXML private TextField levelField;

    @FXML private VBox characterCardArea;

    @FXML private Label statusBar;
    @FXML private Label averageLevelLabel;
    @FXML private Label nameCounter;
    @FXML private Label headerCountLabel;

    @FXML private Button saveButton;
    @FXML private Button resetButton;
    @FXML private Button deleteButton;

    @FXML private ComboBox<String> filterCombo;

    private CharacterManager manager;
    private Character selectedCharacter;

    private static final String NORMAL_STYLE =
            "-fx-background-color: #263449;"
            + "-fx-background-radius: 10;"
            + "-fx-padding: 15;"
            + "-fx-border-color: #475569;"
            + "-fx-border-radius: 10;";

    private static final String HOVER_STYLE =
            "-fx-background-color: #334155;"
            + "-fx-background-radius: 10;"
            + "-fx-padding: 15;"
            + "-fx-border-color: #60a5fa;"
            + "-fx-border-radius: 10;";

    private static final String SELECTED_STYLE =
            "-fx-background-color: #1d4ed8;"
            + "-fx-background-radius: 10;"
            + "-fx-padding: 15;"
            + "-fx-border-color: #93c5fd;"
            + "-fx-border-width: 2;"
            + "-fx-border-radius: 10;";

    @FXML
    public void initialize() {

        typeChoiceBox.getItems().setAll(CharacterType.values());
        typeChoiceBox.setValue(CharacterType.WARRIOR);

        filterCombo.getItems().add("Semua");
        for (CharacterType type : CharacterType.values()) {
            filterCombo.getItems().add(type.name());
        }
        filterCombo.setValue("Semua");

        nameField.textProperty().addListener((observable, oldValue, newValue) -> {
            int length = newValue == null ? 0 : newValue.length();

            nameCounter.setText(length + "/20");
            saveButton.setDisable(length == 0 || newValue.trim().isEmpty());

            if (statusBar.getText().contains("Nama")
                    || statusBar.getText().contains("karakter sudah")) {
                statusBar.setText("Siap");
            }
        });

        filterCombo.setOnAction(event -> handleFilter());

        saveButton.setDisable(true);
        deleteButton.setDisable(true);
    }

    public void setManager(CharacterManager manager) {
        this.manager = manager;
        refreshList();
    }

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
    public void handleNameKey(KeyEvent event) {

        if (event.getCode() == KeyCode.ESCAPE) {
            resetForm();
            statusBar.setText("Form berhasil dikosongkan dengan tombol Esc.");
            event.consume();
        }
    }

    @FXML
    public void handleFilter() {

        if (manager == null || filterCombo.getValue() == null) {
            return;
        }

        selectedCharacter = null;
        deleteButton.setDisable(true);

        refreshList();
    }

    @FXML
    public void handleDelete() {

        if (manager == null || selectedCharacter == null) {
            statusBar.setText("Pilih karakter yang ingin dihapus.");
            return;
        }

        String deletedName = selectedCharacter.getName();

        boolean berhasil = manager.removeCharacter(deletedName);

        if (berhasil) {
            selectedCharacter = null;
            deleteButton.setDisable(true);

            statusBar.setText(
                    "Karakter " + deletedName + " berhasil dihapus."
            );

            refreshList();
        }
    }

    public void refreshList() {

        if (manager == null) {
            return;
        }

        characterCardArea.getChildren().clear();

        List<Character> displayedCharacters;

        String selectedFilter = filterCombo.getValue();

        if (selectedFilter == null || selectedFilter.equals("Semua")) {
            displayedCharacters = manager.getAllCharacters();
        } else {
            try {
                CharacterType type = CharacterType.valueOf(selectedFilter);
                displayedCharacters = manager.findByType(type);
            } catch (IllegalArgumentException e) {
                displayedCharacters = new ArrayList<>();
            }
        }

        if (displayedCharacters.isEmpty()) {

            Label emptyLabel = new Label(
                    "Belum ada karakter untuk ditampilkan."
            );

            emptyLabel.setStyle(
                    "-fx-text-fill: #aab7ca;"
                    + "-fx-font-size: 14px;"
                    + "-fx-padding: 20;"
            );

            characterCardArea.getChildren().add(emptyLabel);

        } else {

            for (Character character : displayedCharacters) {

                VBox card = new VBox(8);
                card.setStyle(NORMAL_STYLE);

                Label nameLabel = new Label(character.getName());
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

                // Event hover
                card.setOnMouseEntered(event -> {
                    if (selectedCharacter != character) {
                        card.setStyle(HOVER_STYLE);
                    }
                });

                card.setOnMouseExited(event -> {
                    if (selectedCharacter != character) {
                        card.setStyle(NORMAL_STYLE);
                    }
                });

                // Event klik dan klik ganda
                card.setOnMouseClicked(event -> handleCardClick(
                        event, character, card
                ));

                characterCardArea.getChildren().add(card);
            }
        }

        headerCountLabel.setText(
                displayedCharacters.size()
                + " dari "
                + manager.getTotalCharacters()
                + " karakter"
        );

        averageLevelLabel.setText(
                String.format(
                        "Total: %d | Rata-rata level: %.2f",
                        manager.getTotalCharacters(),
                        manager.getAverageLevel()
                )
        );
    }

    private void handleCardClick(
            MouseEvent event,
            Character character,
            VBox card
    ) {

        if (event.getClickCount() == 2) {
            nameField.setText(character.getName());
            nameField.requestFocus();

            statusBar.setText(
                    "Nama " + character.getName()
                    + " disalin ke form."
            );
            return;
        }

        if (selectedCharacter == character) {
            selectedCharacter = null;
            card.setStyle(NORMAL_STYLE);
            deleteButton.setDisable(true);

            statusBar.setText("Pilihan karakter dibatalkan.");

        } else {
            for (javafx.scene.Node node : characterCardArea.getChildren()) {
                if (node instanceof VBox) {
                    node.setStyle(NORMAL_STYLE);
                }
            }

            selectedCharacter = character;
            card.setStyle(SELECTED_STYLE);
            deleteButton.setDisable(false);

            statusBar.setText(
                    "Karakter dipilih: " + character.getName()
            );
        }
    }
}
