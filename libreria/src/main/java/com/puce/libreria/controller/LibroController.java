package com.puce.libreria.controller;

import com.puce.libreria.entity.Libro;
import com.puce.libreria.servicio.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.List;
import java.util.Optional;
@Controller
@RequestMapping("/libros")
public class LibroController {

    //Inyeccion de dependencias  ppor campo
    @Autowired
    private LibroService libroService;

    // Mostrar la lista libros
    @GetMapping
    public String mostrarLibros(@RequestParam(name = "inputLibro", required = false, defaultValue = "")String inputLibro, Model model){
        List<Libro> libros = libroService.BuscarLibroTitulo(inputLibro);
        model.addAttribute("inputLibro", inputLibro);
        model.addAttribute("libros", libros);
        return "pages/libroLista";

    }
    // GUARDAR
    //1. Mostrar el formulario

    @GetMapping("/formulario")
    public String mostrarformulario(Model model){
        Libro libro = new Libro();
        model.addAttribute("libro", libro);

        return "pages/libroform";
    }
    //2. Enviar los datos a la bd
    @PostMapping("/registrarLibro")
    public String guardarLibro(@Valid @ModelAttribute Libro libro, BindingResult bindingResult, Model model) {
        
        // 1. Verificamos si el formulario tiene errores de validación (Regex fallidas)
        if (bindingResult.hasErrors()) {
            // Si hay errores, devolvemos la misma página del formulario.
            // Thymeleaf leerá el objeto "bindingResult" y mostrará los mensajes en rojo.
            return "pages/libroform";
        }
        
        // 2. Si todo está correcto, guardamos en la base de datos
        libroService.guardarLibro(libro);
        return "redirect:/libros";
    }
    // ACTUALIZAR
    @GetMapping("/actualizarLibro/{id}")
    public String actualizarLibro(@PathVariable long id, Model model){
        Optional<Libro> libro = libroService.buscarLibroById(id);
        model.addAttribute("libro", libro);
        return "pages/libroform";
    }

    //Eliminar
    @GetMapping("/eliminarLibro/{id}")
    public String eliminarLibro(@PathVariable Long id){
        libroService.eliminarLibro(id);
        return "redirect:/libros";
    }


}
