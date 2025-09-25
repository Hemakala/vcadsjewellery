package com.n.h.vcadjewels.handler;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import com.n.h.vcadjewels.model.GalleryImages;
import com.n.h.vcadjewels.service.GalleryImagesService;

@Component
public class GalleryImagesHandler {

	private static final String module = " [vcadjewels] [GalleryImagesHandler] ";

	@Autowired
	GalleryImagesService galleryImagesService;

	/**
	 * 
	 * @return
	 */
	public ResponseEntity<List<GalleryImages>> digitalSculptingImages() {
		System.out.println(module + " [digitalSculptingImages] has invoked");
		List<GalleryImages> digitalSculptingImagesRes = galleryImagesService.digitalSculptingImages();

		if (digitalSculptingImagesRes == null || digitalSculptingImagesRes.isEmpty()) {
			System.out.println(module
					+ "[digitalSculptingImages] Fetched Digital Sculpting images are either null or empty. So sending null as a callback response");
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}

		System.out.println(module + "[digitalSculptingImages] Fetched Digital Sculpting images callback response : "
				+ digitalSculptingImagesRes.toString());
		return ResponseEntity.status(HttpStatus.OK).body(digitalSculptingImagesRes);
	}

	/**
	 * 
	 * @return
	 */
	public ResponseEntity<List<GalleryImages>> photoRenderingImages() {
		System.out.println(module + " [photoRenderingImages] has invoked");
		List<GalleryImages> photoRenderingImagesRes = galleryImagesService.photoRenderingImages();

		if (photoRenderingImagesRes == null || photoRenderingImagesRes.isEmpty()) {
			System.out.println(module
					+ "[photoRenderingImages] Fetched Photo Rendering images are either null or empty. So sending null as a callback response");
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}

		System.out.println(module + "[photoRenderingImages] Fetched Photo Rendering images callback response : "
				+ photoRenderingImagesRes.toString());
		return ResponseEntity.status(HttpStatus.OK).body(photoRenderingImagesRes);
	}

	/**
	 * 
	 * @return
	 */
	public ResponseEntity<List<GalleryImages>> threedPrintingImages() {
		System.out.println(module + " [threedPrintingImages] has invoked");
		List<GalleryImages> threedPrintingImagesRes = galleryImagesService.threedPrintingImages();

		if (threedPrintingImagesRes == null || threedPrintingImagesRes.isEmpty()) {
			System.out.println(module
					+ "[threedPrintingImages] Fetched 3D Printing images are either null or empty. So sending null as a callback response");
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}

		System.out.println(module + "[threedPrintingImages] Fetched 3D Printing images callback response : "
				+ threedPrintingImagesRes.toString());
		return ResponseEntity.status(HttpStatus.OK).body(threedPrintingImagesRes);
	}

	/**
	 * 
	 * @return
	 */
	public ResponseEntity<List<GalleryImages>> threedModelImages() {
		System.out.println(module + " [threedModelImages] has invoked");
		List<GalleryImages> threedModelImagesRes = galleryImagesService.threedModelImages();

		if (threedModelImagesRes == null || threedModelImagesRes.isEmpty()) {
			System.out.println(module
					+ "[threedModelImages] Fetched 3D Model images are either null or empty. So sending null as a callback response");
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}

		System.out.println(module + "[threedModelImages] Fetched 3D Model images callback response : "
				+ threedModelImagesRes.toString());
		return ResponseEntity.status(HttpStatus.OK).body(threedModelImagesRes);
	}

}
