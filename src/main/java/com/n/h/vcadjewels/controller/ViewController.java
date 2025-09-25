package com.n.h.vcadjewels.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewController {

	@GetMapping("/home")
	public String home() {
		return "home";
	}

	@GetMapping("/getorder")
	public String getorder() {
		return "getorder";
	}

	@GetMapping("/digitalsculpting")
	public String digitalsculpting() {
		return "digitalsculpting";
	}

	@GetMapping("/gallery")
	public String gallery() {
		return "gallery";
	}

	@GetMapping("/prototype")
	public String prototype() {
		return "prototype";
	}

	@GetMapping("/render")
	public String render() {
		return "render";
	}

	@GetMapping("/threedmodel")
	public String threedmodel() {
		return "threedmodel";
	}

	@GetMapping("threed_model/images")
	public String threed_model_images() {
		return "../gallerypages/threed_model";
	}

	@GetMapping("prototype/images")
	public String threed_printing_images() {
		return "../gallerypages/threed_printing";
	}

	@GetMapping("digital_sculpting/images")
	public String digital_sculpting_images() {
		return "../gallerypages/digital_sculpting";
	}

	@GetMapping("photo_rendering/images")
	public String photo_rendering_images() {
		return "../gallerypages/photo_rendering";
	}

}
