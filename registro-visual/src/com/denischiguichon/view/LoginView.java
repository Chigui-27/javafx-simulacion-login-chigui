
package com.denischiguichon.view;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.BorderWidths;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.control.PasswordField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import com.denischiguichon.controller.

public class LoginView extends BorderPane {
    private static LoginView instanciaLoginView;
    private Button btnCerrarVentana;
    private Label lblTituloVentana;
    private HBox barraDeOpciones;
    private Paint paint;
    private Button btnIniciarSesion;
    private GridPane formulario;
    private VBox cajaVertical;
    private Label lblNombreUsuario;
    private TextField txtNombreUsuario;
    private Label lblClave;
    private PasswordField pwdClave;
    private ImageView imgLogoLogin;
    private LoginView(){
        this.setPadding(new Insets(15));
        
        this.setBorder(new Border(
                new BorderStroke(paint.valueOf("#292C8C"),
                        BorderStrokeStyle.SOLID,
                        new CornerRadii(25),
                        new BorderWidths(5))
        ));
        
        this.setBackground(new Background(
                new BackgroundFill(Color.WHITESMOKE,
                        new CornerRadii(30),
                        Insets.EMPTY)
      
        ));
        
        barraDeOpciones = new HBox(25);
        
        btnCerrarVentana = new Button("X");
        lblTituloVentana = new Label("JAVAFX - SIMULACION LOGIN");
        
        barraDeOpciones.getChildren().addAll(btnCerrarVentana, lblTituloVentana);
        
        this.setTop(barraDeOpciones);
        
        cajaVertical = new VBox();
        
        formulario = new GridPane();
        
        lblNombreUsuario = new Label("Ingrese su Nombre de Usuario");
        txtNombreUsuario = new TextField();
        
        lblClave = new Label("Ingrese su Contraseña");
        pwdClave = new PasswordField();
        
        formulario.add(lblNombreUsuario, 0, 0);
        formulario.add(txtNombreUsuario, 1, 0);
        formulario.add(lblClave, 0, 1);
        formulario.add(pwdClave, 1, 1);
       
        imgLogoLogin = new ImageView(new ImageController().getImageLogin("logo"));
        
        btnIniciarSesion = new Button("Iniciar Sesion");
        
        cajaVertical.getChildren().addAll(imgLogoLogin, formulario, btnIniciarSesion);
        
        this.setCenter(cajaVertical);
    }
    
    public static LoginView getInstanciaLoginView() {
        if(instanciaLoginView == null)
            instanciaLoginView = new LoginView();
        return instanciaLoginView;
    }

    public static void setInstanciaLoginView(LoginView instanciaLoginView) {
        LoginView.instanciaLoginView = instanciaLoginView;
    }

    public Button getBtnCerrarVentana() {
        return btnCerrarVentana;
    }

    public void setBtnCerrarVentana(Button btnCerrarVentana) {
        this.btnCerrarVentana = btnCerrarVentana;
    }


    }
