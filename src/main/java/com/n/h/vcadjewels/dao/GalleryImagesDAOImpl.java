package com.n.h.vcadjewels.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.n.h.vcadjewels.entity.DigitalSculptingEntity;
import com.n.h.vcadjewels.entity.PhotoRenderingEntity;
import com.n.h.vcadjewels.entity.ThreeDModelEntity;
import com.n.h.vcadjewels.entity.ThreeDPrintingEntity;
import com.n.h.vcadjewels.entity.repo.DigitalSculptingEntityRepository;
import com.n.h.vcadjewels.entity.repo.PhotoRenderingEntityRepository;
import com.n.h.vcadjewels.entity.repo.ThreeDModelEntityRepository;
import com.n.h.vcadjewels.entity.repo.ThreeDPrintingEntityRepository;

@Repository
public class GalleryImagesDAOImpl implements GalleryImagesDAO {

	private static final String module = "[vcadjewels] [GalleryImagesDAO] ";

	@Autowired
	private ThreeDModelEntityRepository threedModelEntityRepository;

	@Autowired
	private DigitalSculptingEntityRepository digitalSculptingEntityRepository;

	@Autowired
	private PhotoRenderingEntityRepository photoRenderingEntityRepository;

	@Autowired
	private ThreeDPrintingEntityRepository threedPrintingEntityRepository;

	@Override
	public List<ThreeDModelEntity> threedModelImgaes() {
		System.out.println(module + "[threedModelImgaes] has invoked");
		List<ThreeDModelEntity> threedModelEntityRepoResponse = null;
		try {
			threedModelEntityRepoResponse = threedModelEntityRepository.findAll();
			if (threedModelEntityRepoResponse.isEmpty()) {
				System.out.println(module + "[threedModelImgaes] Fetched 3D Model image are empty");
				return null;
			}
		} catch (Exception e) {
			System.out.println(module
					+ "[threedModelImgaes] Exception occured on while fetching 3D model images from the DataBase");
			System.out.println(module + "[threedModelImgaes] Exception Details: " + e);
			return null;
		}
		return threedModelEntityRepoResponse;
	}

	@Override
	public List<DigitalSculptingEntity> digitalSculptingImgaes() {
		System.out.println(module + "[digitalSculptingImgaes] has invoked");
		List<DigitalSculptingEntity> digitalSculptingEntityRepoResponse = null;
		try {
			digitalSculptingEntityRepoResponse = digitalSculptingEntityRepository.findAll();
			if (digitalSculptingEntityRepoResponse.isEmpty()) {
				System.out.println(module + "[digitalSculptingImgaes] Fetched Digital Sculpting image are empty");
				return null;
			}
		} catch (Exception e) {
			System.out.println(module
					+ "[digitalSculptingImgaes] Exception occured on while fetching Digital Sculpting images from the DataBase");
			System.out.println(module + "[digitalSculptingImgaes] Exception Details: " + e);
			return null;
		}
		return digitalSculptingEntityRepoResponse;
	}

	@Override
	public List<PhotoRenderingEntity> photoRenderingImgaes() {
		System.out.println(module + "[photoRenderingImgaes] has invoked");
		List<PhotoRenderingEntity> photoRenderingEntityRepoResponse = null;
		try {
			photoRenderingEntityRepoResponse = photoRenderingEntityRepository.findAll();
			if (photoRenderingEntityRepoResponse.isEmpty()) {
				System.out.println(module + "[photoRenderingImgaes] Fetched Photo Rendering image are empty");
				return null;
			}
		} catch (Exception e) {
			System.out.println(module
					+ "[photoRenderingImgaes] Exception occured on while fetching Photo Rendering images from the DataBase");
			System.out.println(module + "[photoRenderingImgaes] Exception Details: " + e);
			return null;
		}
		return photoRenderingEntityRepoResponse;
	}

	@Override
	public List<ThreeDPrintingEntity> threedPrintingImgaes() {
		System.out.println(module + "[photoRenderingImgaes] has invoked");
		List<ThreeDPrintingEntity> threedPrintingEntityRepoResponse = null;
		try {
			threedPrintingEntityRepoResponse = threedPrintingEntityRepository.findAll();
			if (threedPrintingEntityRepoResponse.isEmpty()) {
				System.out.println(module + "[photoRenderingImgaes] Fetched 3D Printing image are empty");
				return null;
			}
		} catch (Exception e) {
			System.out.println(module
					+ "[photoRenderingImgaes] Exception occured on while fetching 3D Printing images from the DataBase");
			System.out.println(module + "[photoRenderingImgaes] Exception Details: " + e);
			return null;
		}
		return threedPrintingEntityRepoResponse;
	}

}
