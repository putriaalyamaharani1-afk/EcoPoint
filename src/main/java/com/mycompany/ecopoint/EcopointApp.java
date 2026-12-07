package com.mycompany.ecopoint;

import com.mycompany.ecopoint.controller.AppController;
import com.mycompany.ecopoint.model.BankSampah;
import javafx.application.Application;
import javafx.stage.Stage;

/** Aplikasi JavaFX: merakit Model dan Controller lalu membuka jendela. */
public class EcopointApp extends Application {

    @Override
    public void start(Stage stage) {
        BankSampah bank = new BankSampah();
        new AppController(stage, bank, getHostServices()).mulai();
    }
}