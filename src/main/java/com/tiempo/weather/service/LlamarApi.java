package com.tiempo.weather.service;

import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Scanner;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.springframework.stereotype.Service;

//Servidor → Texto JSON → Bytes → InputStream → Scanner → String → JSONObject
//Internet → Texto → String → Objeto Java

@Service
public class LlamarApi {
	
	public String obtenerjson(String url) {
		
		HttpURLConnection conn = null;
		try {
		URL llamada = new URL(url);
		
		//Abrimos la conexion con la url que le mandamos
		conn = (HttpURLConnection) llamada.openConnection();
		//Le especificamos el metodo HTTP que queremos
		conn.setRequestMethod("GET");
		int connRespuesta = conn.getResponseCode();
		if(connRespuesta != 200) {
			throw new RuntimeException("HTTPResponseCode " + connRespuesta);
		}else {
			System.out.println("Conexion completada");
		}
		StringBuilder respuesta = new StringBuilder();
		//Leemos el flujo de datos de la respuesta
		Scanner sc = new Scanner(conn.getInputStream());
		//Mientras que lo que viene tenga lineas scanner lo transforma en un string
		//InputStream (bytes) → Scanner → String
		while(sc.hasNextLine()) {
			respuesta.append(sc.nextLine());
		}
		sc.close();
		return respuesta.toString();
		}catch(Exception e) {
			return "";
		} finally{
			if(conn != null) {
				conn.disconnect();
			}
		}
	}
	
	public JSONObject devolverTiempo(String jsonLeido) {
		//Con este metodo transformamos strings a objetos Java
		JSONParser parser = new JSONParser();
		try {
			//Transformamos el string en objeto JSON
			JSONObject json = (JSONObject) parser.parse(jsonLeido);
			return json;
		} catch (ParseException e) {
			e.printStackTrace();
			return null;
		}
	}
}
