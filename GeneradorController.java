package generador;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import java.security.SecureRandom;

public class GeneradorController {

    @FXML private TextField txtLongitud;
    @FXML private CheckBox  chkMayusculas;
    @FXML private CheckBox  chkNumeros;
    @FXML private CheckBox  chkSimbolos;
    @FXML private Label     lblContrasena;
    @FXML private Label     lblMensaje;

    private static final String MINUSCULAS = "abcdefghijklmnopqrstuvwxyz";
    private static final String MAYUSCULAS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String NUMEROS    = "0123456789";
    private static final String SIMBOLOS   = "!@#$%&*?";

    private final SecureRandom random = new SecureRandom();

    
    @FXML
    private void onGenerar() {
        String longitudTexto = txtLongitud.getText().trim();

        if (longitudTexto.isEmpty()) {
            mostrarError("Ingrese la longitud deseada.");
            return;
        }

        int longitud;
        try {
            longitud = Integer.parseInt(longitudTexto);
        } catch (NumberFormatException e) {
            mostrarError("La longitud debe ser un número entero.");
            return;
        }

        if (longitud < 6) {
            mostrarError("La longitud mínima es 6 caracteres.");
            return;
        }

        
        StringBuilder pool = new StringBuilder(MINUSCULAS);
        if (chkMayusculas.isSelected()) pool.append(MAYUSCULAS);
        if (chkNumeros.isSelected())    pool.append(NUMEROS);
        if (chkSimbolos.isSelected())   pool.append(SIMBOLOS);

        String caracteres = pool.toString();
        StringBuilder contrasena = new StringBuilder();
        for (int i = 0; i < longitud; i++) {
            contrasena.append(caracteres.charAt(random.nextInt(caracteres.length())));
        }

        lblContrasena.setText(contrasena.toString());
        mostrarOk("Contraseña generada exitosamente.");
    }

    
    @FXML private void onMouseEntradaBtn() {
        lblMensaje.setText("Presione para generar una nueva contraseña.");
        lblMensaje.getStyleClass().removeAll("mensaje-error", "mensaje-ok");
    }

    @FXML private void onMouseSalidaBtn() {
        lblMensaje.setText("Esperando configuración...");
        lblMensaje.getStyleClass().removeAll("mensaje-error", "mensaje-ok");
    }

    
    @FXML
    private void onEnterLongitud(KeyEvent event) {
        if (event.getCode() == KeyCode.ENTER) onGenerar();
    }

    
    @FXML
    private void onLimpiar() {
        txtLongitud.clear();
        chkMayusculas.setSelected(false);
        chkNumeros.setSelected(false);
        chkSimbolos.setSelected(false);
        lblContrasena.setText("");
        lblMensaje.setText("Esperando configuración...");
        lblMensaje.getStyleClass().removeAll("mensaje-error", "mensaje-ok");
    }

    private void mostrarError(String msg) {
        lblMensaje.setText(msg);
        lblMensaje.getStyleClass().removeAll("mensaje-ok");
        if (!lblMensaje.getStyleClass().contains("mensaje-error"))
            lblMensaje.getStyleClass().add("mensaje-error");
    }

    private void mostrarOk(String msg) {
        lblMensaje.setText(msg);
        lblMensaje.getStyleClass().removeAll("mensaje-error");
        if (!lblMensaje.getStyleClass().contains("mensaje-ok"))
            lblMensaje.getStyleClass().add("mensaje-ok");
    }
}