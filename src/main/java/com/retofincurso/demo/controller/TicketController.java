package com.retofincurso.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/atencionCliente")
public class TicketController {
	
	@PostMapping("/importar-csv")
	public String importarCSV(@RequestParam("archivo") MultipartFile archivo) {
	    // aquí procesas el CSV
	    System.out.println("Archivo recibido: " + archivo.getOriginalFilename());
	    return "redirect:/"; // vuelve a la página principal o muestra mensaje
	}


}
