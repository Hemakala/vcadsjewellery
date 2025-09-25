package com.n.h.vcadjewels.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name = "quotation_details")
public class QuotationDetailsEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int ID;

	@Column(name = "full_name")
	private String fullName;

	@Column(name = "company_name")
	private String companyName;

	@Column(name = "email_address")
	private String emailAddress;

	@Column(name = "is_jewellery_design")
	private boolean isJewelleryDesign;

	@Column(name = "is_three_model")
	private boolean isThreeDModel;

	@Column(name = "is_digital_sculpting")
	private boolean isDigitalSculptring;

	@Column(name = "is_photo_rendering")
	private boolean isPhotoRendering;

	@Column(name = "detailed_description")
	private String detailedDescription;

	@OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
	@JoinColumn(name = "quotation_id") // foreign key in the child table
	private List<QuotationDetailsFilesEntity> quotationDetailsFilesList = new ArrayList<>();

	public int getID() {
		return ID;
	}

	public void setID(int iD) {
		ID = iD;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getEmailAddress() {
		return emailAddress;
	}

	public void setEmailAddress(String emailAddress) {
		this.emailAddress = emailAddress;
	}

	public boolean isJewelleryDesign() {
		return isJewelleryDesign;
	}

	public void setJewelleryDesign(boolean isJewelleryDesign) {
		this.isJewelleryDesign = isJewelleryDesign;
	}

	public boolean isThreeDModel() {
		return isThreeDModel;
	}

	public void setThreeDModel(boolean isThreeDModel) {
		this.isThreeDModel = isThreeDModel;
	}

	public boolean isDigitalSculptring() {
		return isDigitalSculptring;
	}

	public void setDigitalSculptring(boolean isDigitalSculptring) {
		this.isDigitalSculptring = isDigitalSculptring;
	}

	public boolean isPhotoRendering() {
		return isPhotoRendering;
	}

	public void setPhotoRendering(boolean isPhotoRendering) {
		this.isPhotoRendering = isPhotoRendering;
	}

	public String getDetailedDescription() {
		return detailedDescription;
	}

	public void setDetailedDescription(String detailedDescription) {
		this.detailedDescription = detailedDescription;
	}

	public List<QuotationDetailsFilesEntity> getQuotationDetailsFilesList() {
		return quotationDetailsFilesList;
	}

	public void setQuotationDetailsFilesList(List<QuotationDetailsFilesEntity> quotationDetailsFilesList) {
		this.quotationDetailsFilesList = quotationDetailsFilesList;
	}

	@Override
	public String toString() {
		return "QuotationDetailsEntity [ID=" + ID + ", fullName=" + fullName + ", companyName=" + companyName
				+ ", emailAddress=" + emailAddress + ", isJewelleryDesign=" + isJewelleryDesign + ", isThreeDModel="
				+ isThreeDModel + ", isDigitalSculptring=" + isDigitalSculptring + ", isPhotoRendering="
				+ isPhotoRendering + ", detailedDescription=" + detailedDescription + "]";
	}

}
