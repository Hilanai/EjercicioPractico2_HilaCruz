package plataforma.academica.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AreaController {
    @GetMapping("/admin/home") public String adminHome() { return "admin/home"; }
    @GetMapping("/profesor/home") public String profesorHome() { return "profesor/home"; }
    @GetMapping("/estudiante/home") public String estudianteHome() { return "estudiante/home"; }
}
