package com.n.h.vcadjewels.model;

public class GalleryImages {

	private int ID;

	private String fileName;

	private String fileType;

	private String fileData;

	public int getID() {
		return ID;
	}

	public void setID(int iD) {
		ID = iD;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getFileType() {
		return fileType;
	}

	public void setFileType(String fileType) {
		this.fileType = fileType;
	}

	public String getFileData() {
		return fileData;
	}

	public void setFileData(String fileData) {
		this.fileData = fileData;
	}

	@Override
	public String toString() {
		return "GalleryImages [ID=" + ID + ", fileName=" + fileName + ", fileType=" + fileType + ", fileData="
				+ fileData + "]";
	}

}
