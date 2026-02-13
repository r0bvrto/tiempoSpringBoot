package com.tiempo.weather.service;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class WeatherService {
	
	@Autowired
	private LlamarApi lapi;
	
	public String obtenerTiempo(String url) {
		String llamapi = lapi.obtenerjson(url);
		JSONObject jsonobj = lapi.devolverTiempo(llamapi);
		if(jsonobj == null) {
			return "Desconocido";
		}
		JSONArray jsonarray = (JSONArray) jsonobj.get("weather");
		JSONObject weatherObj = (JSONObject) jsonarray.get(0);
		
		return weatherObj.get("main").toString();
	}
	
	public String obtenerLugar(String url) {
		String llamapi = lapi.obtenerjson(url);
		JSONObject jsonobj = lapi.devolverTiempo(llamapi);
		if(jsonobj == null) {
			return "Desconocido";
		}
		return jsonobj.get("name").toString();
	}
	
	public Double obtenerTemperatura(String url) {
		String llamapi = lapi.obtenerjson(url);
		JSONObject jsonobj = lapi.devolverTiempo(llamapi);
		if(jsonobj == null) {
			return 0.0;
		}
		JSONObject jsonmain = (JSONObject) jsonobj.get("main");
		Double temp = (Double) jsonmain.get("temp");
		Double temperatura = temp -273.15;
		return temperatura;
	}
}
