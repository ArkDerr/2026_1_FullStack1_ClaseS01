package cl.duoc.MiPrimerProyecto.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class holaMundoController {
    
    @GetMapping("/hola")
    public String holaMundo(){
        return "Hola Mundo";
    }

    @GetMapping("/nombre")
    public String nombre() {
        return "<h1>Mi Nombre es Daniel</h1>";
    }
    
}
