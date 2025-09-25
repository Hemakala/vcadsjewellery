package com.n.h.vcadjewels.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.n.h.vcadjewels.dao.GalleryImagesDAO;
import com.n.h.vcadjewels.entity.DigitalSculptingEntity;
import com.n.h.vcadjewels.entity.PhotoRenderingEntity;
import com.n.h.vcadjewels.entity.ThreeDModelEntity;
import com.n.h.vcadjewels.entity.ThreeDPrintingEntity;
import com.n.h.vcadjewels.model.GalleryImages;

@Service
public class GalleryImagesServiceImpl implements GalleryImagesService {

	private final static String module = "[vcadjewels] [GalleryImagesService] ";

	@Autowired
	private GalleryImagesDAO galleryImagesDAO;

	@Override
	public List<GalleryImages> threedModelImages() {
		System.out.println(module + "[threedModelImages] has invoked");

		List<ThreeDModelEntity> threeDModelEntityRepoResponse = galleryImagesDAO.threedModelImgaes();
		if (threeDModelEntityRepoResponse == null) {
			System.out.println(module + "[threedModelImages] Fetched 3D Model Images are either null or empty");
			return null;
		}

		List<GalleryImages> galleryImagesList = new ArrayList<>();
		for (ThreeDModelEntity threedModelEntity : threeDModelEntityRepoResponse) {
			GalleryImages galleryImages = new GalleryImages();
			galleryImages.setFileData(threedModelEntity.getFileData());
			galleryImages.setID(threedModelEntity.getID());
			galleryImages.setFileName(threedModelEntity.getFileName());
			galleryImages.setFileType(threedModelEntity.getFileType());
			galleryImagesList.add(galleryImages);
		}

		return galleryImagesList;
	}

	@Override
	public List<GalleryImages> photoRenderingImages() {
		System.out.println(module + "[photoRenderingImages] has invoked");

		List<PhotoRenderingEntity> photoRenderingEntityRepoResponse = galleryImagesDAO.photoRenderingImgaes();
		if (photoRenderingEntityRepoResponse == null) {
			System.out
					.println(module + "[photoRenderingImages] Fetched Photo Rendering Images are either null or empty");
			return null;
		}

		List<GalleryImages> galleryImagesList = new ArrayList<>();
		for (PhotoRenderingEntity photoRenderingEntity : photoRenderingEntityRepoResponse) {
			GalleryImages galleryImages = new GalleryImages();
			galleryImages.setFileData(photoRenderingEntity.getFileData());
			galleryImages.setID(photoRenderingEntity.getID());
			galleryImages.setFileName(photoRenderingEntity.getFileName());
			galleryImages.setFileType(photoRenderingEntity.getFileType());
			galleryImagesList.add(galleryImages);
		}

		return galleryImagesList;
	}

	@Override
	public List<GalleryImages> threedPrintingImages() {
		System.out.println(module + "[threedPrintingImages] has invoked");

		List<ThreeDPrintingEntity> threedPrintingEntityRepoResponse = galleryImagesDAO.threedPrintingImgaes();
		if (threedPrintingEntityRepoResponse == null) {
			System.out.println(module + "[threedPrintingImages] Fetched 3D Printing Images are either null or empty");
			return null;
		}

		List<GalleryImages> galleryImagesList = new ArrayList<>();
		for (ThreeDPrintingEntity threedPrintingEntity : threedPrintingEntityRepoResponse) {
			GalleryImages galleryImages = new GalleryImages();
			galleryImages.setFileData(threedPrintingEntity.getFileData());
			galleryImages.setID(threedPrintingEntity.getID());
			galleryImages.setFileName(threedPrintingEntity.getFileName());
			galleryImages.setFileType(threedPrintingEntity.getFileType());
			galleryImagesList.add(galleryImages);
		}

		return galleryImagesList;
	}

	@Override
	public List<GalleryImages> digitalSculptingImages() {
		System.out.println(module + "[digitalSculptingImages] has invoked");

		List<DigitalSculptingEntity> digitalSculptingEntityRepoResponse = galleryImagesDAO.digitalSculptingImgaes();
		if (digitalSculptingEntityRepoResponse == null) {
			System.out.println(
					module + "[digitalSculptingImages] Fetched Digital Sculpting Images are either null or empty");
			return null;
		}

		List<GalleryImages> galleryImagesList = new ArrayList<>();
		for (DigitalSculptingEntity digitalSculptingEntity : digitalSculptingEntityRepoResponse) {
			GalleryImages galleryImages = new GalleryImages();
			galleryImages.setFileData(digitalSculptingEntity.getFileData());
			galleryImages.setID(digitalSculptingEntity.getID());
			galleryImages.setFileName(digitalSculptingEntity.getFileName());
			galleryImages.setFileType(digitalSculptingEntity.getFileType());
			galleryImagesList.add(galleryImages);
		}

		return galleryImagesList;
	}

}
