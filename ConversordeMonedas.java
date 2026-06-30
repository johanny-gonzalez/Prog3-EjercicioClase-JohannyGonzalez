<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.scene.control.*?>
<?import javafx.scene.layout.*?>

<VBox xmlns="http://javafx.com/javafx"
      xmlns:fx="http://javafx.com/fxml"
      fx:controller="conversor.ConversorController"
      styleClass="root-container"
      stylesheets="@conversor.css"
      spacing="14" alignment="CENTER">

    <Label text="Conversor de Monedas" styleClass="titulo"/>

    <VBox styleClass="campo-grupo" spacing="4">
        <Label text="Monto en pesos dominicanos" styleClass="etiqueta"/>
        <TextField fx:id="txtMonto" promptText="Ej: 5900"
                   onKeyPressed="#onEnterMonto" styleClass="campo"/>
    </VBox>

    <VBox styleClass="campo-grupo" spacing="4">
        <Label text="Moneda destino" styleClass="etiqueta"/>
        <ComboBox fx:id="cmbMoneda" promptText="Seleccione una moneda"
                  styleClass="combo" maxWidth="Infinity"/>
    </VBox>

    <HBox spacing="12" alignment="CENTER">
        <Button text="Convertir"
                onAction="#onConvertir"
                onMouseEntered="#onMouseEntradaBtn"
                onMouseExited="#onMouseSalidaBtn"
                styleClass="btn-primario"/>
        <Button text="Limpiar"
                onAction="#onLimpiar"
                styleClass="btn-secundario"/>
    </HBox>

    <VBox styleClass="resultado-box" spacing="4">
        <Label text="Resultado:" styleClass="etiqueta"/>
        <Label fx:id="lblResultado" text="" styleClass="resultado-valor"/>
        <Label fx:id="lblMensaje" text="Esperando información..."
               styleClass="mensaje-ayuda"/>
    </VBox>

</VBox>