package com.n.h.vcadjewels.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;

@Entity
@Table(name = "quotation_details_files_entity")
public class QuotationDetailsFilesEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int ID;

	@Column(name = "file_name")
	private String fileName;

	@Column(name = "file_type")
	private String fileType;

	@Lob // Used in JPA (Java Persistence API), is shorthand for "Large Object" and is
			// designed for storing large amounts of data in a database.
	@Column(name = "file_data", nullable = false, columnDefinition = "LONGBLOB")
	private String fileData;

	/*
	 * @ManyToOne(fetch = FetchType.LAZY)
	 * 
	 * @JoinColumn(name = "quotation_id") // foreign key in files table private
	 * QuotationDetailsEntity quotationDetails;
	 */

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

	/*
	 * public QuotationDetailsEntity getQuotationDetails() { return
	 * quotationDetails; }
	 * 
	 * public void setQuotationDetails(QuotationDetailsEntity quotationDetails) {
	 * this.quotationDetails = quotationDetails; }
	 */

	@Override
	public String toString() {
		return "QuotationDetailsFilesEntity [ID=" + ID + ", fileName=" + fileName + ", fileType=" + fileType
				+ ", fileData=" + fileData + "]";
	}

}
