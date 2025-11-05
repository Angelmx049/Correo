package com.example.springcorreo;
import org.springframework.web.bind.annotation.*;

@RestController
public class SpringController {

    @PostMapping("/sesion")
    public String sesion(@RequestParam String correo, @RequestParam String password) {

        if (correo.equals("admin@correo.com") && password.equals("123456")) {
            return "<h1>Inicio de sesión correcto</h1>"
                    + "<p>Bienvenido, " + correo + "</p>";
        } else {
            return "<h1> Correo o contraseña incorrectos</h1>";
        }
    }
}
