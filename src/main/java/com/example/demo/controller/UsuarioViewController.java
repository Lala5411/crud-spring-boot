package com.example.demo.controller;

import com.example.demo.entity.Usuario;
import com.example.demo.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UsuarioViewController {

    private final UsuarioService service;

    // 🔥 Inyección por constructor (forma correcta)
    public UsuarioViewController(UsuarioService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String listar(Model model) {
        model.addAttribute("usuarios", service.listar());
        return "usuarios";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Usuario usuario) {
        service.guardar(usuario);
        return "redirect:/";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("usuario", service.obtenerPorId(id));
        return "formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return "redirect:/";
    }

    @GetMapping("/ver/{id}")
    public String ver(@PathVariable Long id, Model model) {
        model.addAttribute("usuario", service.obtenerPorId(id));
        return "ver";
    }

    @GetMapping("/toggle/{id}")
    public String cambiarEstado(@PathVariable Long id) {
        Usuario usuario = service.obtenerPorId(id);
        usuario.setActivo(!usuario.isActivo());
        service.guardar(usuario);
        return "redirect:/";
    }

}
