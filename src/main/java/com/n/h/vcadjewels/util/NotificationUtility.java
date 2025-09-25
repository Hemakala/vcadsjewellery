package com.n.h.vcadjewels.util;

import java.io.File;
import java.util.List;

import javax.mail.internet.MimeMessage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import com.n.h.vcadjewels.config.AppInfo;

@Component
public class NotificationUtility {

	private static final String module = "[vcadjewels] [NotificationUtility] ";

	@Autowired
	private JavaMailSender mailSender;

	/**
	 * 
	 * @param mailToAddress
	 * @param mailSubject
	 * @param mailBody
	 * @param attachments
	 * @param s3BucketKeyname
	 * @return
	 *//*
		 * public boolean sendMail(String mailToAddress, String mailSubject, String
		 * mailBody, List<MultipartFile> attachments) {
		 * System.out.println("sendMail with attachment invoked"); try { MimeMessage
		 * mimeMessage = mailSender.createMimeMessage(); MimeMessageHelper
		 * mimeMessageHelper = new MimeMessageHelper(mimeMessage, true, "UTF-8");
		 * mimeMessageHelper.setTo(mailToAddress);
		 * mimeMessageHelper.setSubject(mailSubject);
		 * mimeMessageHelper.setText(mailBody);
		 * 
		 * 
		 * for (MultipartFile file : attachments) { String filePath = s3BucketKeyname +
		 * file.getOriginalFilename(); System.out.println("filePath: " + filePath); //
		 * Retrieve the file from S3 as an InputStream try (InputStream
		 * attachmentInputStream = s3.s3GetObject(filePath, AppInfo.s3BucketName)) {
		 * ByteArrayOutputStream buffer = new ByteArrayOutputStream(); byte[] temp = new
		 * byte[1024]; int bytesRead; while ((bytesRead =
		 * attachmentInputStream.read(temp)) != -1) { buffer.write(temp, 0, bytesRead);
		 * } byte[] fileContent = buffer.toByteArray(); ByteArrayResource fileResource =
		 * new ByteArrayResource(fileContent);
		 * mimeMessageHelper.addAttachment(file.getOriginalFilename(), fileResource); }
		 * catch (Exception e) { System.out.println("Error attaching file: " +
		 * file.getOriginalFilename() + " - " + e); e.printStackTrace(); } }
		 * 
		 * 
		 * if (attachments != null && attachments.size() > 0) { for (MultipartFile
		 * attachment : attachments) {
		 * mimeMessageHelper.addAttachment(attachment.getOriginalFilename(), new
		 * ByteArrayResource(attachment.getBytes())); } } mailSender.send(mimeMessage);
		 * System.out.println("Mail sent with attachment"); return true; } catch
		 * (Exception e) {
		 * System.out.println("Exception on sending a mail with attachment" + e);
		 * e.printStackTrace(); return false; } }
		 */

	public boolean sendMail(String mailToAddress, String mailSubject, String mailBody, List<MultipartFile> attachments,
			boolean isErrorMail) {
		System.out.println(module + "[sendMail] :: has invoked");
		try {
			MimeMessage mimeMessage = mailSender.createMimeMessage();
			MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage, true, "UTF-8");

			mimeMessageHelper.setFrom(AppInfo.organizationMailAddress, AppInfo.organizationName);
			mimeMessageHelper.setTo(mailToAddress);
			mimeMessageHelper.setSubject(mailSubject);
			mimeMessageHelper.setText(mailBody, true);

			if (!isErrorMail) {
				FileSystemResource fileSystemResource = new FileSystemResource(
						new File(AppInfo.organizationLogoClassPath));
				mimeMessageHelper.addInline("logoImage", fileSystemResource);
			}

			if (attachments != null && attachments.size() > 0) {
				System.out.println(module + "[sendMail] :: Mail request has an attachment");
				for (MultipartFile attachment : attachments) {
					mimeMessageHelper.addAttachment(attachment.getOriginalFilename(),
							new ByteArrayResource(attachment.getBytes()));
				}
			}
			// mimeMessage.setHeader("Content-Type", "text/html; charset=utf-8");

			mailSender.send(mimeMessage);
			System.out.println(module + "[sendMail] :: Mail has sent");
			return true;
		} catch (Exception e) {
			System.out.println(module + "[sendMail] :: Exception on sending a mail without attachment.");
			System.out.println(module + "[sendMail] :: Exception Details : " + e);
			// e.printStackTrace();
			return false;
		}
	}

	/*
	 * public boolean sendMail(String mailToAddress, String mailSubject, String
	 * mailBody, List<MultipartFile> attachments) { try { // Prepare the email
	 * MimeMessage mimeMessage = mailSender.createMimeMessage(); MimeMessageHelper
	 * messageHelper = new MimeMessageHelper(mimeMessage, true);
	 * 
	 * messageHelper.setFrom("your-email@gmail.com");
	 * messageHelper.setTo(mailToAddress); messageHelper.setSubject(mailSubject);
	 * messageHelper.setText(mailBody);
	 * 
	 * // Handle multiple file attachments // Ensure the directory exists File
	 * directory = new File("D:\\attachments\\"); if (!directory.exists()) {
	 * directory.mkdirs(); }
	 * 
	 * // Handle multiple file attachments with a custom path for (MultipartFile
	 * attachment : attachments) { String fileName =
	 * attachment.getOriginalFilename(); File customFile = new
	 * File("D:\\attachments\\" + fileName); attachment.transferTo(customFile);
	 * messageHelper.addAttachment(fileName, customFile); }
	 * 
	 * // Send the email mailSender.send(mimeMessage);
	 * deleteAttachmentFile(attachments); return true; } catch (Exception e) {
	 * System.out.println("Exception on sending a mail with attachment: " + e);
	 * e.printStackTrace(); }
	 * 
	 * return true; }
	 * 
	 * public void deleteAttachmentFile(List<MultipartFile> attachments) {
	 * System.out.println("Delete file has invoked"); for (MultipartFile attachment
	 * : attachments) { // String fileName = attachment.getOriginalFilename(); File
	 * tempAttachmentFile = new File("D:\\attachments\\" +
	 * attachment.getOriginalFilename()); if (tempAttachmentFile.exists() &&
	 * tempAttachmentFile.isFile()) { boolean deleted = tempAttachmentFile.delete();
	 * if (!deleted) { System.err.println("Failed to delete file: " +
	 * tempAttachmentFile.getAbsolutePath()); } } }
	 * 
	 * }
	 */
}
