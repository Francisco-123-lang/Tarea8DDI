package com.vv.tarea8ddi;

import javafx.application.Application;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class HelloApplication extends Application {
    private Scene scene;

    @Override
    public void start(Stage stage) {

        //FlowPane
        FlowPane root = new FlowPane();

        //TextField
        TextField calculadora = new TextField();

        calculadora.setAlignment(Pos.CENTER_RIGHT);

        calculadora.setText("2");

        calculadora.setPromptText("Pulsa un número :)");

        //Crear Botones y colocarlos

        String[] textos = {
                "7","8","9","+",
                "4","5","6","-",
                "1","2","3","x",
                "C","0","=","/"
        };

        Button[] botonArray = new Button[textos.length];

        String numero;

        for(int i = 0; i < botonArray.length ; i++) {
            botonArray[i] = new Button("   " + textos[i] + "   ");
            botonArray[i].setMaxWidth(Double.MAX_VALUE);
            botonArray[i].setMaxHeight(Double.MAX_VALUE);
        }

        GridPane gridPane = new GridPane();

        gridPane.add(botonArray[0], 0, 0);

        gridPane.add(botonArray[1], 1, 0);

        gridPane.add(botonArray[2], 2, 0);

        gridPane.add(botonArray[3], 3, 0);

        gridPane.add(botonArray[4], 0, 1);

        gridPane.add(botonArray[5], 1, 1);

        gridPane.add(botonArray[6], 2, 1);

        gridPane.add(botonArray[7], 3, 1);

        gridPane.add(botonArray[8], 0, 2);

        gridPane.add(botonArray[9], 1, 2);

        gridPane.add(botonArray[10], 2, 2);

        gridPane.add(botonArray[11], 3, 2);

        gridPane.add(botonArray[12], 0, 3);

        gridPane.add(botonArray[13], 1, 3);

        gridPane.add(botonArray[14], 2, 3);

        gridPane.add(botonArray[15], 3, 3);

        gridPane.setHgap(10);
        gridPane.setVgap(10);

        // juntar materiales

        root.getChildren().addAll(calculadora, gridPane);

        root.setOrientation(Orientation.VERTICAL);

        root.setAlignment(Pos.CENTER);

        root.setVgap(10);

        scene = new Scene(root, 300, 250);

        stage.setScene(scene);

        stage.setTitle("JavaFX Calculator");

        stage.show();
    }
}
