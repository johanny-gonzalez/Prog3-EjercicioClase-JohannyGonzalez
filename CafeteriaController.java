package cafeteria;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.ResourceBundle;

public class CafeteriaController implements Initializable {

    @FXML private TextField txtCliente;
    @FXML private ComboBox<String> cmbBebida;
    @FXML private TextField txtCantidad;
    @FXML private CheckBox chkPostre;
    @FXML private Label lblResumen;
    @FXML private Label lblMensaje;

    private static final double PRECIO_POSTRE = 75.00;

    private final Map<String, Double> menu = new LinkedHashMap<>();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        menu.put("Café americano",     100.00);
        menu.put("Cappuccino",         150.00);
        menu.put("Chocolate caliente", 130.00);
        menu.put("Jugo natural",       120.00);

        cmbBebida.setItems(FXCollections.observableArrayList(menu.keySet()));
    }

    
    @FXML
    private void onCalcular() {
        String cliente  = txtCliente.getText().trim();
        String bebida   = cmbBebida.getValue();
        String cantText = txtCantidad.getText().trim();

        if (cliente.isEmpty()) { mostrarError("Ingrese el nombre del cliente."); return; }
        if (bebida == null)     { mostrarError("Seleccione una bebida.");        return; }
        if (cantText.isEmpty()) { mostrarError("Ingrese la cantidad.");          return; }

        int cantidad;
        try {
            cantidad = Integer.parseInt(cantText);
        } catch (NumberFormatException e) {
            mostrarError("La cantidad debe ser un número entero.");
            return;
        }

        if (cantidad <= 0) { mostrarError("La cantidad debe ser mayor a cero."); return; }

        double precioBebida = menu.get(bebida);
        double subtotal     = precioBebida * cantidad;
        double total        = subtotal + (chkPostre.isSelected() ? PRECIO_POSTRE : 0);

        lblResumen.setText(String.format(
            "Cliente: %s%nProducto: %s%nCantidad: %d%nSubtotal: RD$%.2f%nPostre: %s%nTotal: RD$%.2f",
            cliente, bebida, cantidad, subtotal,
            chkPostre.isSelected() ? "Sí" : "No", total
        ));
        mostrarOk("Compra calculada con éxito.");
    }

    
    @FXML private void onMouseEntradaBtn() {
        lblMensaje.setText("Presione para calcular el total de la compra.");
        lblMensaje.getStyleClass().removeAll("mensaje-error", "mensaje-ok");
    }

    @FXML private void onMouseSalidaBtn() {
        lblMensaje.setText("Esperando datos de la compra...");
        lblMensaje.getStyleClass().removeAll("mensaje-error", "mensaje-ok");
    }

    
    @FXML
    private void onEnterCantidad(KeyEvent event) {
        if (event.getCode() == KeyCode.ENTER) onCalcular();
    }

    
    @FXML
    private void onLimpiar() {
        txtCliente.clear();
        cmbBebida.setValue(null);
        txtCantidad.clear();
        chkPostre.setSelected(false);
        lblResumen.setText("");
        lblMensaje.setText("Esperando datos de la compra...");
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