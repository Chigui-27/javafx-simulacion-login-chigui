package com.denischiguichon.controller;

import javafx.scene.image.Image;

public class ImageController {
    private final String RUTA_IMAGENES = "/com/denischiguichon/resources/";
    
    public Image
    Image crearImagen;
    
    switch (nombreImagen) {
        case "logo":
        crearImagen = new Image(RUTA_IMAGENES + "login-logo.png");
        break;
        default:
        crearImagen = new Image(RUTA_IMAGENES + "login-logo.png");
        }
            
            return crearImagen;
            
    }

}
