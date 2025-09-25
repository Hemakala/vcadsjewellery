package com.n.h.vcadjewels.service;

import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.n.h.vcadjewels.dao.QuotationDetailsDAO;
import com.n.h.vcadjewels.entity.QuotationDetailsEntity;
import com.n.h.vcadjewels.entity.QuotationDetailsFilesEntity;
import com.n.h.vcadjewels.model.QuotationDetails;
import com.n.h.vcadjewels.util.DateUtil;

@Service
public class QuotationRequestServiceImpl implements QuotationRequestService {

	private static final String module = " [vcadjewels] [QuotationRequestService] ";

	@Autowired
	DateUtil dateUtil;

	@Autowired
	QuotationDetailsDAO quotationDetailsDAO;

	@Override
	public boolean saveQuotationDetails(QuotationDetails quotationDetails) {
		System.out.println(module + " [saveQuotationDetails] :: has invoked");

		try {
			QuotationDetailsEntity quotationDetailsEntity = new QuotationDetailsEntity();

			quotationDetailsEntity.setCompanyName(quotationDetails.getCompanyName());
			quotationDetailsEntity.setFullName(quotationDetails.getFullName());
			quotationDetailsEntity.setEmailAddress(quotationDetails.getEmailAddress());
			quotationDetailsEntity.setDetailedDescription(quotationDetails.getDetailedDiscription());
			quotationDetailsEntity.setDigitalSculptring(quotationDetails.isDigitalSculpting());
			quotationDetailsEntity.setPhotoRendering(quotationDetails.isPhotoOrVideoRendering());
			quotationDetailsEntity.setThreeDModel(quotationDetails.isCADModelling());
			quotationDetailsEntity.setJewelleryDesign(quotationDetails.isJewelleryDesign());

			if (quotationDetails.getAttachments() != null && quotationDetails.getAttachments().size() > 0) {

				List<QuotationDetailsFilesEntity> quotationDetailsFilesEntity = new ArrayList<>();

				for (MultipartFile attachment : quotationDetails.getAttachments()) {
					QuotationDetailsFilesEntity quotationFilesEntity = new QuotationDetailsFilesEntity();
					quotationFilesEntity.setFileName(attachment.getOriginalFilename());
					quotationFilesEntity.setFileType(attachment.getContentType());
					quotationFilesEntity.setFileData(Base64.getEncoder().encodeToString(attachment.getBytes()));
					quotationDetailsFilesEntity.add(quotationFilesEntity);
				}
				quotationDetailsEntity.setQuotationDetailsFilesList(quotationDetailsFilesEntity);
			}

			System.out.println(
					module + "[saveQuotationDetails] :: Quotation Details are : " + quotationDetailsEntity.toString());

			boolean saveQuotationDetailsDAORes = quotationDetailsDAO.saveQuotationDetails(quotationDetailsEntity);
			if (saveQuotationDetailsDAORes) {
				System.out.println(
						module + "[saveQuotationDetails] :: Quotation details are saved succesfully in the Database");
				return true;
			}
		} catch (Exception e) {
			System.out.println(module
					+ "[saveQuotationDetails] :: Exception occured while converting model class object into entity class object");
			System.out.println(module + "[saveQuotationDetails] :: Exception Details : " + e);
			e.printStackTrace();
			return false;
		}
		return false;
	}

}
