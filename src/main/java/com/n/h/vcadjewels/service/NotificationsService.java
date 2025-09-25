package com.n.h.vcadjewels.service;

import com.n.h.vcadjewels.model.QuotationDetails;

public interface NotificationsService {

	public void sendMailService(QuotationDetails customerDetails);

	public void sendExceptionMailService();

}
