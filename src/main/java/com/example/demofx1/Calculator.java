package com.example.demofx1;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import javafx.scene.control.Button;

public class Calculator extends Application {
    public static void main(String[] args) {
        launch();
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        TextField textField1 = new TextField();
        TextField textField2 = new TextField();
        Label resultlabel = new Label("Result");

        Button addbutton = new Button();
        Button subtractionbutton = new Button();
        Button divisionbutton = new Button();
        Button multiplicationbutton = new Button();


        addbutton.setOnAction(e -> calculate(textField1,textField2,resultlabel,"+"));
        addbutton.setOnAction(e -> calculate(textField1,textField2,resultlabel,"-"));
        addbutton.setOnAction(e -> calculate(textField1,textField2,resultlabel,"/"));
        addbutton.setOnAction(e -> calculate(textField1,textField2,resultlabel,"x"));

        HBox inputfield = new HBox(10,new Label("Num1"),textField1, new Label("Num2"),textField2);
        HBox button= new HBox(10, addbutton, subtractionbutton, divisionbutton, multiplicationbutton);

        VBox root = new VBox(105,inputfield,button);
        Scene scene = new Scene(root, 800,600);
        primaryStage.setScene(scene);
        primaryStage.show();



    }

    public void calculate(TextField textField1,TextField textField2, Label resultlabel, String operator) {
        try {
            double num1 = Double.parseDouble(textField1.getText());
            double num2 = Double.parseDouble(textField2.getText());
            double result = 0;
        } catch (NumberFormatException e) {
            throw new RuntimeException(e);
        }
    }


}
