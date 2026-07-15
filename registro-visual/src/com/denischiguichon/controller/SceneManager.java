package com.denischiguichon.controller;

import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javax.swing.JOptionPane;
import com.denischiguichon.view.LoginView;
import javafx.scene.paint.Color;
import javafx.stage.StageStyle;

public class SceneManager {

    private Stage escenarioPrincipal;
    private Stage escenarioSecundario;
    private Scene escenaPrincipal;
    private static SceneManager instanciaSceneManager;


    private SceneManager() {
    }

    public void ventanaLogin(){
            try {
                this.escenarioPrincipal.initStyle(StageStyle.TRANSPARENT);
                    LoginView login = LoginView.getInstanciaLoginView();
                    cambiarEscena(login, 450, 500);
                    this.escenaPrincipal.setFill(Color.TRANSPARENT);
                    new LoginController(login);
                    
        } catch (NullPointerException objetoNulo) {
            JOptionPane.showMessageDialog(null, "Error de objeto nulo: Ventana Login");
            objetoNulo.printStackTrace(); // Camino del error 
        } catch (Exception errorPadre) {
            JOptionPane.showMessageDialog(null, "Error Padre. Cambiar Escena");
            errorPadre.printStackTrace();
        }
    }
    
    public void cambiarEscena(Pane panel, int ancho, int alto) {
        try {
            escenaPrincipal = new Scene(panel, ancho, alto);
            this.escenarioPrincipal.setScene(escenaPrincipal);
            this.escenarioPrincipal.sizeToScene();
            this.escenarioPrincipal.show();
        } catch (NullPointerException objetoNulo) {
            JOptionPane.showMessageDialog(null, "Error de objeto nulo: Cambiar Escena");
            objetoNulo.printStackTrace(); // Camino del error 
        } catch (Exception errorPadre) {
            JOptionPane.showMessageDialog(null, "Error Padre. Cambiar Escena");
            errorPadre.printStackTrace();
        }
    }

    public static SceneManager getInstanciaSceneManager() {
        if (instanciaSceneManager == null)
            instanciaSceneManager = new SceneManager();
        return instanciaSceneManager;
    }

    public static void setInstanciaSceneManager(SceneManager instanciaSceneManager) {
        SceneManager.instanciaSceneManager = instanciaSceneManager;
    }

    public Stage getEscenarioPrincipal() {
        return escenarioPrincipal;
    }

    public Stage getEscenarioSecundario() {
        return escenarioSecundario;
    }

    public Scene getEscenaPrincipal() {
        return escenaPrincipal;
    }

    public void setEscenarioPrincipal(Stage escenarioPrincipal) {
        this.escenarioPrincipal = escenarioPrincipal;
    }

    public void setEscenarioSecundario(Stage escenarioSecundario) {
        this.escenarioSecundario = escenarioSecundario;
    }

    public void setEscenaPrincipal(Scene escenaPrincipal) {
        this.escenaPrincipal = escenaPrincipal;
    }

}
