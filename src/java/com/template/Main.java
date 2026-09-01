package com.template;

import com.template.controller.MainController;
import com.template.validator.DesenhoValidator;
import com.template.validator.IDesenhoValidator;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application
{
    @Override
    public void start(Stage stage) throws Exception
    {
        IDesenhoValidator desenhoValidator = new DesenhoValidator();
        FXMLLoader loader = new FXMLLoader(Main.class.getResource("main.fxml"));

        loader.setControllerFactory(controllerClass -> {
            if(controllerClass == MainController.class){
                return new MainController(desenhoValidator);
            }
            try{
                return controllerClass.newInstance();
            } catch(Exception e) {
                throw new RuntimeException(e);
            }
        });

        Scene scene = new Scene(loader.load(),942,656);

        stage.setTitle("Java Balcanico");
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args)
    {
        launch();
    }
}