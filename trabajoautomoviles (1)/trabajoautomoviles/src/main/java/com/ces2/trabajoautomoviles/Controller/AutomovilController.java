package com.ces2.trabajoautomoviles.Controller;


import com.ces2.trabajoautomoviles.Service.AutomovilService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.stream.Collectors;

@Controller
public class AutomovilController {

    @Autowired
    private AutomovilService service;

    @GetMapping("/")
    public String index(Model model) {

        var autos = service.generarAutomoviles();

        model.addAttribute("autosPorMarca",
                autos.stream().collect(Collectors.groupingBy(a -> a.getMarca()))
        );

        model.addAttribute("stack", service.getStackListIterator());
        model.addAttribute("deque", service.getDequeIterator());
        model.addAttribute("mazda", service.getAutosMazda());
        model.addAttribute("totales", service.getTotalKmPorAuto());
        model.addAttribute("totalPrimero", service.getTotalKmDePrimero());

        return "resultado";
    }
}

