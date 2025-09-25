package com.n.h.vcadjewels.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.n.h.vcadjewels.config.AppInfo;
import com.n.h.vcadjewels.model.QuotationDetails;
import com.n.h.vcadjewels.util.GenerateMailTemplateUtil;
import com.n.h.vcadjewels.util.NotificationUtility;

@Service
public class NotificationsServiceImpl implements NotificationsService {

	private static final String module = "[vcadjewels] [NotificationsService] ";

	@Autowired
	NotificationUtility notificationUtility;

	@Autowired
	GenerateMailTemplateUtil generateMailTemplateUtil;

	@Override
	public void sendMailService(QuotationDetails quotationDetails) {
		System.out.println(module + "[sendMailService] :: has invoked");
		sendGreetingMailToClient(quotationDetails.getFullName(), quotationDetails.getEmailAddress());
		sendServiceRequestMailToOrganization(quotationDetails);
	}

	@Override
	public void sendExceptionMailService() {
		System.out.println(module + "[sendExceptionMailService] :: has invoked");
		boolean errorMailRes = notificationUtility.sendMail(AppInfo.errorMailToAddress, AppInfo.errorMailSubject,
				AppInfo.errorMailContentBody, null, true);

		if (!errorMailRes)
			System.out.println(module + "[sendExceptionMailService] :: Error on sending Exception mail.");
	}

	public void sendServiceRequestMailToOrganization(QuotationDetails quotationDetails) {
		System.out.println(module + "[sendServiceRequestMailToORganization] :: has invoked");

		String organizationmailTemplate = generateMailTemplateUtil.loadTemplete("organization_email_template.html");
		if (organizationmailTemplate != null) {
			System.out.println(module + "[sendServiceRequestMailToORganization] Organization mail template body : "
					+ organizationmailTemplate);
			organizationmailTemplate = fillOrganizationDetailsInTemplate(organizationmailTemplate, quotationDetails);
			notificationUtility.sendMail(AppInfo.organizationMailToAddress, AppInfo.organizationMailSubject, organizationmailTemplate,
					quotationDetails.getAttachments(), false);
		} else {
			System.out.println(module
					+ "[sendServiceRequestMailToOrganization] :: Organization mail template is null. So sending with normal text");
			StringBuilder mailContent = new StringBuilder();
			mailContent.append("Hello! ").append(AppInfo.organizationName).append(",\n\n")
					.append(AppInfo.organizationMailContent);
			notificationUtility.sendMail(AppInfo.organizationMailToAddress, AppInfo.organizationMailSubject,
					mailContent.toString(), quotationDetails.getAttachments(), false);
		}

	}

	private void sendGreetingMailToClient(String clientName, String emailAddress) {
		System.out.println(module + "[sendGreetingMailToClient] :: has invoked");

		String mailTemplate = generateMailTemplateUtil.loadTemplete("client_email_template.html");

		if (mailTemplate != null) {
			System.out.println(
					module + "[sendGreetingMailToClient] Client Greeting mail template body : " + mailTemplate);
			mailTemplate = fillClientMailDetailsInTemplate(mailTemplate, clientName);
			notificationUtility.sendMail(emailAddress, AppInfo.clientMailSubject, mailTemplate, null, false);
		} else {
			System.out.println(module
					+ "[sendGreetingMailToClient] Client Greeting mail template is null. So sending with normal text");
			StringBuilder clientGreetingContent = new StringBuilder();
			clientGreetingContent.append("Hello ").append(clientName).append(
					",\n\nThank you choosing VcadJewels. Our Representative will contact to you soon.\n\nThank & Regards,\nVcadjewels");
			notificationUtility.sendMail(emailAddress, AppInfo.clientMailSubject, clientGreetingContent.toString(),
					null, false);
		}
	}

	public String fillClientMailDetailsInTemplate(String template, String name) {
		System.out.println(module + "[fillClientMailDetailsInTemplate] :: has invoked");

		template = template.replace("${name}", (name != null && !name.isEmpty()) ? name : "");
		template = template.replace("${client_content}", AppInfo.clientMailContent);
		template = template.replace("${organization_mail_address}", AppInfo.organizationMailAddress);
		template = template.replace("${organization_contact}", AppInfo.organizationContact);
		template = template.replace("${organization_website}", AppInfo.organizationWebiste);
		template = template.replace("${organization_location}", AppInfo.organizationLocation);

		System.out.println(module + "[fillClientMailDetailsInTemplate] :: Updated Mail content : " + template);
		return template;
	}

	public String fillOrganizationDetailsInTemplate(String template, QuotationDetails quotationDetails) {
		System.out.println(module + "[fillOrganizationDetailsInTemplate] :: has invoked");

		template = template.replace("${organization_name}", AppInfo.organizationName);
		template = template.replace("${organization_content}", AppInfo.organizationMailContent);
		template = template.replace("${full_name}",
				(quotationDetails.getFullName() != null && !quotationDetails.getFullName().isEmpty())
						? quotationDetails.getFullName()
						: "");
		template = template.replace("${company_name}",
				(quotationDetails.getCompanyName() != null && !quotationDetails.getCompanyName().isEmpty())
						? quotationDetails.getCompanyName()
						: "");
		template = template.replace("${email_adddress}",
				(quotationDetails.getEmailAddress() != null && !quotationDetails.getEmailAddress().isEmpty())
						? quotationDetails.getEmailAddress()
						: "");
		template = template.replace("${digital_sculpting}", (quotationDetails.isDigitalSculpting() == true) ? "yes" : "No");
		template = template.replace("${threed_model}", (quotationDetails.isCADModelling() == true) ? "yes" : "No");
		template = template.replace("${rendering}", (quotationDetails.isPhotoOrVideoRendering() == true) ? "yes" : "No");
		template = template.replace("${jewellery_design}", (quotationDetails.isJewelleryDesign() == true) ? "yes" : "No");
		template = template.replace("${description}",
				(quotationDetails.getDetailedDiscription() != null
						&& !quotationDetails.getDetailedDiscription().isEmpty())
								? quotationDetails.getDetailedDiscription()
								: "");

		System.out.println(module + "[fillOrganizationDetailsInTemplate] :: Updated Mail content : " + template);
		return template;
	}
}
