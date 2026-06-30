package conversor;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import java.net.URL;
import java.util.ResourceBundle;

public class ConversorController implements Initializable {

    @FXML private TextField txtMonto;
    @FXML private ComboBox<String> cmbMoneda;
    @FXML private Label lblResultado;
    @FXML private Label lblMensaje;

    
    private static final double TASA_USD = 59.00;
    private static final double TASA_EUR = 64.00;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cmbMoneda.setItems(FXCollections.observableArrayList(
            "Dólar estadounidense (USD)",
            "Euro (EUR)"
        ));
    }

    
    @FXML
    private void onConvertir() {
        String montoTexto = txtMonto.getText().trim();
        String monedaSeleccionada = cmbMoneda.getValue();

        if (montoTexto.isEmpty()) {
            mostrarError("Por favor ingrese un monto.");
            return;
        }

        double monto;
        try {
            monto = Double.parseDouble(montoTexto);
        } catch (NumberFormatException e) {
            mostrarError("El monto debe ser un número válido.");
            return;
        }

        if (monto <= 0) {
            mostrarError("El monto debe ser mayor a cero.");
            return;
        }

        if (monedaSeleccionada == null) {
            mostrarError("Seleccione una moneda destino.");
            return;
        }

        double resultado;
        String simbolo;

        if (monedaSeleccionada.contains("USD")) {
            resultado = monto / TASA_USD;
            simbolo = "USD";
        } else {
            resultado = monto / TASA_EUR;
            simbolo = "EUR";
        }

        lblResultado.setText(String.format("RD$ %,.2f  →  %.2f %s", monto, resultado, simbolo));
        lblMensaje.setText("Conversión realizada con éxito.");
        lblMensaje.getStyleClass().removeAll("mensaje-error");
        lblMensaje.getStyleClass().add("mensaje-ok");
    }

    
    @FXML
    private void onMouseEntradaBtn() {
        lblMensaje.setText("Presione para realizar la conversión.");
        lblMensaje.getStyleClass().removeAll("mensaje-error", "mensaje-ok");
    }

    @FXML
    private void onMouseSalidaBtn() {
        lblMensaje.setText("Esperando información...");
        lblMensaje.getStyleClass().removeAll("mensaje-error", "mensaje-ok");
    }

    
    @FXML
    private void onEnterMonto(KeyEvent event) {
        if (event.getCode() == KeyCode.ENTER) {
            onConvertir();
        }
    }

    
    @FXML
    private void onLimpiar() {
        txtMonto.clear();
        cmbMoneda.setValue(null);
        lblResultado.setText("");
        lblMensaje.setText("Esperando información...");
        lblMensaje.getStyleClass().removeAll("mensaje-error", "mensaje-ok");
    }

    private void mostrarError(String mensaje) {
        lblMensaje.setText(mensaje);
        lblMensaje.getStyleClass().removeAll("mensaje-ok");
        if (!lblMensaje.getStyleClass().contains("mensaje-error")) {
            lblMensaje.getStyleClass().add("mensaje-error");
        }
    }
}