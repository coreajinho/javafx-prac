package org.example.javafxprac;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class HelloController {
    @FXML
    protected void startButtonClicked() {
        System.out.println("start clicked!");
    }

    @FXML
    protected void endButtonClicked() {
        Platform.exit();
    }

    @FXML
    protected void settingButtonClicked() {
        System.out.println("setting clicked!");
    }
}