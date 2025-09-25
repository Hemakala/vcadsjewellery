package com.n.h.vcadjewels.model;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

public class QuotationDetails {

	private String fullName;
	private String companyName;
	private String emailAddress;
	private boolean jewelleryDesign;
	private boolean CADModelling;
	private boolean digitalSculpting;
	private boolean photoOrVideoRendering;
	private String detailedDiscription;
	private List<MultipartFile> attachments;

	public List<MultipartFile> getAttachments() {
		return attachments;
	}

	public void setAttachments(List<MultipartFile> attachments) {
		this.attachments = attachments;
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

	public String getDetailedDiscription() {
		return detailedDiscription;
	}

	public void setDetailedDiscription(String detailedDiscription) {
		this.detailedDiscription = detailedDiscription;
	}

	public boolean isJewelleryDesign() {
		return jewelleryDesign;
	}

	public void setJewelleryDesign(boolean jewelleryDesign) {
		this.jewelleryDesign = jewelleryDesign;
	}

	public boolean isCADModelling() {
		return CADModelling;
	}

	public void setCADModelling(boolean cADModelling) {
		CADModelling = cADModelling;
	}

	public boolean isDigitalSculpting() {
		return digitalSculpting;
	}

	public void setDigitalSculpting(boolean digitalSculpting) {
		this.digitalSculpting = digitalSculpting;
	}

	public boolean isPhotoOrVideoRendering() {
		return photoOrVideoRendering;
	}

	public void setPhotoOrVideoRendering(boolean photoOrVideoRendering) {
		this.photoOrVideoRendering = photoOrVideoRendering;
	}

	@Override
	public String toString() {
		return "QuotationDetails [fullName=" + fullName + ", companyName=" + companyName + ", emailAddress="
				+ emailAddress + ", jewelleryDesign=" + jewelleryDesign + ", CADModelling=" + CADModelling
				+ ", digitalSculpting=" + digitalSculpting + ", photoOrVideoRendering=" + photoOrVideoRendering
				+ ", detailedDiscription=" + detailedDiscription + ", attachments=" + attachments + "]";
	}
}
