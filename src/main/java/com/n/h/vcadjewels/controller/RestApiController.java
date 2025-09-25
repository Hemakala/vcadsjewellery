package com.n.h.vcadjewels.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.n.h.vcadjewels.handler.GalleryImagesHandler;
import com.n.h.vcadjewels.handler.QuotationRequestHandler;
import com.n.h.vcadjewels.model.GalleryImages;
import com.n.h.vcadjewels.model.QuotationDetails;
import java.util.List;

@RestController
@RequestMapping("/api")
public class RestApiController {
	private static final String module = "[vcadjewels] [RestApiController]";

	@Autowired
	private GalleryImagesHandler galleryImagesHandler;

	@Autowired
	private QuotationRequestHandler quotationRequestHandler;

	/**
	 * 
	 * @return
	 */
	@PostMapping("images/digital_sculpting")
	public ResponseEntity<List<GalleryImages>> digitalSculptingImages() {
		System.out.println(module + "[digitalSculptingImages] has invoked");
		return galleryImagesHandler.digitalSculptingImages();
	}

	/**
	 * 
	 * @return
	 */
	@PostMapping("images/photo_rendering")
	public ResponseEntity<List<GalleryImages>> photoRenderingImages() {
		System.out.println(module + "[photoRenderingImages] has invoked");
		return galleryImagesHandler.photoRenderingImages();
	}

	/**
	 * 
	 * @return
	 */
	@PostMapping("images/threed_model")
	public ResponseEntity<List<GalleryImages>> threedModelImages() {
		System.out.println(module + "[threedModelImages] has invoked");
		return galleryImagesHandler.threedModelImages();
	}

	/**
	 * 
	 * @return
	 */
	@PostMapping("images/threed_printing")
	public ResponseEntity<List<GalleryImages>> threedPrintingImages() {
		System.out.println(module + "[threedPrintingImages] has invoked");
		return galleryImagesHandler.threedPrintingImages();
	}

	/**
	 * 
	 * @param quotationDetails
	 * @param attachments
	 * @return
	 */
	@PostMapping(value = "/quotationdetails")
	public ResponseEntity<String> sendNotificaiton(@ModelAttribute QuotationDetails quotationDetails) {
		System.out.println(module + "[sendNotificaiton] has invoked");
		System.out.println(quotationDetails.toString());
		return quotationRequestHandler.saveQuotationDetails(quotationDetails);
	}
}
