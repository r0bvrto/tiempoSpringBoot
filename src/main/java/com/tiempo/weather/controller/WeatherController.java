package com.tiempo.weather.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.tiempo.weather.service.WeatherService;

@Controller
public class WeatherController {
	
	@Autowired
	private WeatherService ws;
	
	@Value("${weather.api.key}")
    private String apiKey;
	
	
	@GetMapping("/tiempo/obtenido")
	public String inicio() {
		return "tiempoObtenido";
	}
	
	@PostMapping("/tiempo/obtenido")
	public String obtenerTiempoReal(@RequestParam("lugar") String lugar, Model model) {
		String url = "https://api.openweathermap.org/data/2.5/weather?q=" + lugar +
				"&appid=" + apiKey;
		String tiempo = ws.obtenerTiempo(url);
		Double temp = ws.obtenerTemperatura(url);
		String temperatura = String.format("%.2f", temp) + "Cº";
		model.addAttribute("lugar", lugar);
		model.addAttribute("tiempo", tiempo);
		model.addAttribute("temperatura", temperatura);
		return "tiempoObtenido";
	}
}
