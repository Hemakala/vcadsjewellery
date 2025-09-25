package com.n.h.vcadjewels.dao;

import java.util.List;

import com.n.h.vcadjewels.entity.DigitalSculptingEntity;
import com.n.h.vcadjewels.entity.PhotoRenderingEntity;
import com.n.h.vcadjewels.entity.ThreeDModelEntity;
import com.n.h.vcadjewels.entity.ThreeDPrintingEntity;

public interface GalleryImagesDAO {
	
	List<ThreeDModelEntity> threedModelImgaes();
	
	List<DigitalSculptingEntity> digitalSculptingImgaes();
	
	List<PhotoRenderingEntity> photoRenderingImgaes();
	
	List<ThreeDPrintingEntity> threedPrintingImgaes();
	
	

}
