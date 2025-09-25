package com.n.h.vcadjewels.handler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import com.n.h.vcadjewels.model.QuotationDetails;
import com.n.h.vcadjewels.service.NotificationsService;
import com.n.h.vcadjewels.service.QuotationRequestService;
import com.n.h.vcadjewels.util.DateUtil;
import com.n.h.vcadjewels.util.NotificationUtility;

@Component
public class QuotationRequestHandler {

	private static final String module = "[vcadjewels] [QuotationRequestHandler] ";

	@Autowired
	QuotationRequestService quotationRequestService;

	@Autowired
	NotificationsService notificationService;

	@Autowired
	DateUtil dateUtil;

	@Autowired
	NotificationUtility notificationUtil;

	public ResponseEntity<String> saveQuotationDetails(QuotationDetails quotationDetails) {
		System.out.println(module + "[saveQuotationDetails] :: has invoked");
		boolean saveQuotationDetailsRes = quotationRequestService.saveQuotationDetails(quotationDetails);
		notificationService.sendMailService(quotationDetails);

		if (!saveQuotationDetailsRes) {
			notificationService.sendExceptionMailService();
			System.out.println(module
					+ "[saveQuotationDetails] :: Some problem occured on saving quotation details. So sending null as a callback response");
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
		return ResponseEntity.status(HttpStatus.OK)
				.body("Thank you for choosing VcadJewels. Our team will reach out to you soon.");
	}

}
