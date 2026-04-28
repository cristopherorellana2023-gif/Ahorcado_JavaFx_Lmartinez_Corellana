package com.example.ejemploahorcado;

import com.example.ejemploahorcado.iesquevedo.Modelo.Juego;
import com.example.ejemploahorcado.iesquevedo.Servicio.GestionDiccionarioService;
import com.example.ejemploahorcado.iesquevedo.dao.CrearAndLeerFichero;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;

public class FXMLDocumentController implements Initializable {

    @FXML private GridPane mainGrid;
    @FXML private Label palabra;
    @FXML private Label fallos;
    @FXML private ImageView imagen;

    private GestionDiccionarioService service;
    private Juego juego;

    private int estado = 0;

    public void setService(GestionDiccionarioService service) {
        this.service = service;
        personalizar(); // 🔥 IMPORTANTE: aquí empieza el juego
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        mostrarTablero();
    }

    private void personalizar() {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Ahorcado");
        alert.setHeaderText("Elige opción");

        ButtonType nueva = new ButtonType("Nueva Partida");
        ButtonType cargar = new ButtonType("Cargar Partida");

        alert.getButtonTypes().setAll(nueva, cargar);

        Optional<ButtonType> result = alert.showAndWait();

        if (result.isPresent() && result.get() == cargar) {

            juego = CrearAndLeerFichero.leerResultado();

            if (juego == null) {
                mostrarError("No hay partida guardada");
                nuevaPartida();
            }

        } else {
            nuevaPartida();
        }

        actualizarUI();
    }

    private void nuevaPartida() {

        ChoiceDialog<String> dialog = new ChoiceDialog<>("ANIMALES");
        dialog.getItems().addAll("ANIMALES", "SIMPSONS");

        dialog.setHeaderText("Elige categoría");

        Optional<String> res = dialog.showAndWait();

        if (res.isPresent()) {

            String categoria = res.get();

            String palabraRandom = service.getPalabraAdivinar(categoria);

            if (palabraRandom == null) {
                mostrarError("No hay palabras en esa categoría");
                return;
            }

            juego = new Juego(palabraRandom);
        }
    }

    private void mostrarTablero() {

        Pane pane;
        char letra = 'A';

        for (int i = 0; i <= 3; i++) {
            for (int j = 0; j <= 7; j++, letra++) {

                if (i * 8 + j >= 26) continue;

                pane = new Pane();

                pane.setStyle("-fx-background-color: #07244f;");

                Label l = new Label(String.valueOf(letra));
                l.setTextFill(Color.WHITE);

                pane.getChildren().add(l);

                int fila = i;
                int columna = j;

                pane.setOnMouseClicked(e -> accion(fila, columna));

                mainGrid.add(pane, j, i);
            }
        }
    }

    private void accion(int fila, int columna) {

        if (estado >= 7 || juego == null) return;

        char letra = (char) ('A' + fila * 8 + columna);

        boolean acierto = juego.probarLetra(letra);

        if (!acierto) {
            estado++;
            fallos.setText("Fallos: " + estado + "/7");

            imagen.setImage(new Image(
                    getClass().getResourceAsStream("/com/example/ejemploahorcado/images/" + estado + ".png")
            ));
        }

        actualizarUI();

        CrearAndLeerFichero.guardarResultado(juego);

        if (juego.isGanado()) {
            palabra.setText("HAS GANADO 🎉");
        }

        if (estado == 7) {
            palabra.setText("HAS PERDIDO 💀 - " + juego.getPalabra());
        }
    }

    private void actualizarUI() {
        palabra.setText(juego.getIncognita());
        fallos.setText("Fallos: " + estado + "/7");
    }

    private void mostrarError(String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setContentText(msg);
        a.showAndWait();
    }
}