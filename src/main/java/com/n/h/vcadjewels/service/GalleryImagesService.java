package com.n.h.vcadjewels.service;

import java.util.List;

import com.n.h.vcadjewels.model.GalleryImages;

public interface GalleryImagesService {

	List<GalleryImages> photoRenderingImages();

	List<GalleryImages> threedModelImages();

	List<GalleryImages> threedPrintingImages();

	List<GalleryImages> digitalSculptingImages();

}
