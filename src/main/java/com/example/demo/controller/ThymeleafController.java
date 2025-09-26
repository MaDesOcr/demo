package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ThymeleafController {

	@GetMapping("/th")
	public String getThTemplate(Model model) {
		return "helloth";
	}
	
	@PostMapping("/postform")
	public String postThTemplate(Model model, @RequestParam String name) {
		model.addAttribute("trucaafficher", "bonjour " + name);
		return "hellothpost";
	}

	//ajouter un formulaire avec un champ et un bonton au template helloth
	//ajouter un postMapping au controller qui va prendre la string donnée
	//la méthode du postMapping appel une autre template qui va afficher le txt
	//le Model sert à passer des infos à la template
}
