package com.example.ejemploahorcado;

import com.example.ejemploahorcado.iesquevedo.Servicio.GestionDiccionarioService;
import com.example.ejemploahorcado.iesquevedo.dao.GeneradorDeElementos;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class AhorcadoVisual extends Application {

    @Override
    public void start(Stage stage) {
        try {
            FXMLLoader loader = new FXMLLoader(AhorcadoVisual.class.getResource("FXMLDocument.fxml"));

            Scene scene = new Scene(loader.load());

            FXMLDocumentController controller = loader.getController();

            GeneradorDeElementos generador = new GeneradorDeElementos();
            GestionDiccionarioService service = new GestionDiccionarioService(generador);

            controller.setService(service);

            stage.setTitle("Ahorcado");
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}