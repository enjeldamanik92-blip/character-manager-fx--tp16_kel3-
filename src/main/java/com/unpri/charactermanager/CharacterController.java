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

    // fx:id sesuai CONTRACT.md bagian 3
    @FXML private Label countLabel;
    @FXML private TextField nameField;
    @FXML private ComboBox<CharacterType> typeCombo;
    @FXML private Spinner<Integer> levelSpinner;
    @FXML private Label messageLabel;
    @FXML private VBox cardsBox;
    @FXML private Label statusLabel;

    private final CharacterManager manager = new CharacterManager();

    @FXML
    public void initialize() {
        typeCombo.getItems().setAll(CharacterType.values());
        typeCombo.getSelectionModel().selectFirst();

        // ASUMSI: rentang level 1-100, sesuaikan dengan aturan Model
        levelSpinner.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 100, 1));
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

            // ASUMSI: Model memvalidasi dan melempar IllegalArgumentException
            manager.addCharacter(name, type, level);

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

    public void refreshList() {
        cardsBox.getChildren().clear();

        // ASUMSI: manager.getAll() mengembalikan List<Character>
        for (Character c : manager.getAll()) {
            String text = String.format(
                    "#%d  %s (%s)  Lv %d  HP %d  ATK %d  MP %d",
                    c.getId(), c.getName(), c.getType(), c.getLevel(),
                    c.getHitPoints(), c.getAttackPower(), c.getMana());
            cardsBox.getChildren().add(new Label(text));
        }

        countLabel.setText("Jumlah karakter: " + manager.getAll().size());
    }
}