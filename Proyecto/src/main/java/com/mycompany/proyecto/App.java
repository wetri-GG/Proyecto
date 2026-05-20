package com.mycompany.proyecto;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import Clases.*;
import java.io.IOException;
import static javafx.application.Application.launch;
import javafx.stage.Window;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;

    @Override
    public void start(Stage escenario) throws IOException {
        BaseDeDatos.cargarDatosDesdeFicheros();
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("login" + ".fxml"));
        Scene escena = new Scene(fxmlLoader.load());

        escenario.setResizable(false);
        escenario.setScene(escena);
        escenario.show();

        //Evitamos que esta ventana se cierre pulsando X 
        escenario.setOnCloseRequest(ev -> {
            ev.consume();
            System.out.println("No");

        });
    }

    public static void main(String[] args) {
        launch();
    }

    public static void cargarVentana(String v) throws IOException {
        Stage stageActual = null;
        for (Window window : Window.getWindows()) {
            if (window instanceof Stage && window.isShowing()) {
                stageActual = (Stage) window;
                break; // Ya encontramos la ventana que el usuario está viendo
            }
        }
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(v + ".fxml"));
        Scene escena = new Scene(fxmlLoader.load());

        Stage escenario = new Stage();
        escenario.setTitle(v);
        escenario.setResizable(false);
        escenario.setScene(escena);
        if (stageActual != null) {
            stageActual.close();
        }
        escenario.close();
        escenario.show();

        //Evitamos que esta ventana se cierre pulsando X 
        escenario.setOnCloseRequest(ev -> {
            ev.consume();
        });

    }
}
