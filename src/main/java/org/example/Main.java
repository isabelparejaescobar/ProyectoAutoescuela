package org.example;

// Importamos el controlador que maneja la lógica de los automóviles
import org.example.controller.AlumnoController;
import org.example.controller.ClaseController;
// Importamos la ventana principal de la aplicación
import org.example.controller.ProfesorController;
import org.example.view.MainMenu;

import javax.swing.*; // Librería Swing para interfaces gráficas


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        SwingUtilities.invokeLater(() -> {
            // Creamos la ventana principal (vista)
            MainMenu menu = new MainMenu();

            new ClaseController(menu);
            new AlumnoController(menu);
            new ProfesorController(menu);

            // Hacemos visible la ventana principal
            menu.setVisible(true);
        });

    }
}