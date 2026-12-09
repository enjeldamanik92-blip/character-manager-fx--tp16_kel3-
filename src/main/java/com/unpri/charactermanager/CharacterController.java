package com.unpri.charactermanager;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class CharacterController {

    @FXML private Label countLabel;
    @FXML private TextField nameField;
    @FXML private ComboBox<CharacterType> typeCombo;
    @FXML private Spinner<Integer> levelSpinner;
    @FXML private Label messageLabel;
    @FXML private VBox cardsBox;
    @FXML private Label statusLabel;
    @FXML private Label avgLevelLabel; // UBAH: sesuai fx:id di CharacterView.fxml

    private final CharacterManager manager = new CharacterManager();

    @FXML
    public void initialize() {
        typeCombo.getItems().setAll(CharacterType.values());
        typeCombo.getSelectionModel().selectFirst();
        levelSpinner.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 99, 1));
        levelSpinner.setEditable(true);
        messageLabel.setText("");
        statusLabel.setText("Siap");
        refreshList();
    }

    @FXML
    public void handleSave() {
        try {
            String name = nameField.getText().trim();
            CharacterType type = typeCombo.getValue();
            int level = Integer.parseInt(levelSpinner.getEditor().getText().trim());

            if (manager.isNameTaken(name)) {
                messageLabel.setText("Nama \"" + name + "\" sudah dipakai.");
                return;
            }

            if (manager.isFull()) {
                messageLabel.setText("Kapasitas penuh (maksimal "
                        + CharacterManager.MAX_CHARACTERS + " karakter).");
                return;
            }

            Character c = new Character(name, type, level); // Model memvalidasi
            manager.addCharacter(c); // melempar IllegalArgumentException bila gagal

            nameField.clear();
            messageLabel.setText("");
            statusLabel.setText("Karakter " + name + " disimpan");
            refreshList();
        } catch (NumberFormatException e) {
            messageLabel.setText("Level harus berupa angka bulat.");
        } catch (IllegalArgumentException e) {
            messageLabel.setText(e.getMessage());
        }
    }

    @FXML
    public void handleReset() {
        nameField.clear();
        typeCombo.getSelectionModel().selectFirst();
        levelSpinner.getValueFactory().setValue(1);
        messageLabel.setText("");
        statusLabel.setText("Input direset");
    }

    public void refreshList() {
        cardsBox.getChildren().clear();
        for (Character c : manager.getAllCharacters()) {
            String text = String.format("%s (%s)  Lv %d  HP %d  ATK %d",
                    c.getName(), c.getType(), c.getLevel(),
                    c.getHitPoints(), c.getAttackPower());
            cardsBox.getChildren().add(new Label(text));
        }
        // UBAH: label judul sudah ada di FXML, jadi di sini hanya angka
        countLabel.setText(String.valueOf(manager.getTotalCharacters()));
        avgLevelLabel.setText(String.format("%.1f", manager.getAverageLevel()));
    }
}