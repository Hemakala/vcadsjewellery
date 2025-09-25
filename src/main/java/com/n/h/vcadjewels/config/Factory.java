package com.n.h.vcadjewels.config;

import java.util.Properties;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.DependsOn;
import org.springframework.core.env.Environment;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.web.multipart.MultipartResolver;
import org.springframework.web.multipart.support.StandardServletMultipartResolver;

import com.n.h.vcadjewels.util.EncryptionUtil;

@Configuration
public class Factory {
	private static final String module = "[vcadjewels] [Factory] ";

	@Autowired
	Environment env;

	/*
	 * @Bean public void ApplicationDetails() { System.out.println(module +
	 * "[ApplicationDetails] :: has invoked");
	 * 
	 * AppInfo.smtpHost = env.getProperty("spring.mail.host");
	 * System.out.println(module +
	 * "[ApplicationDetails] :: env :: spring.mail.host: " + AppInfo.smtpHost);
	 * AppInfo.smtpIsAuth =
	 * env.getProperty("spring.mail.properties.mail.smtp.auth"); System.out.println(
	 * module +
	 * "[ApplicationDetails] :: env :: spring.mail.properties.mail.smtp.auth: " +
	 * AppInfo.smtpIsAuth); AppInfo.smtpIsEnableStartTLS =
	 * env.getProperty("spring.mail.properties.mail.smtp.starttls.enable");
	 * System.out.println(module +
	 * "[ApplicationDetails] :: env :: spring.mail.properties.mail.smtp.starttls.enable: "
	 * + AppInfo.smtpIsEnableStartTLS); AppInfo.smtpPassword =
	 * env.getProperty("spring.mail.password"); System.out.println(module +
	 * "[ApplicationDetails] :: env :: spring.mail.password: " +
	 * AppInfo.smtpPassword); AppInfo.smtpPort =
	 * env.getProperty("spring.mail.port"); System.out.println(module +
	 * "[ApplicationDetails] :: env :: spring.mail.port: " + AppInfo.smtpPort);
	 * AppInfo.smtpUserName = env.getProperty("spring.mail.username");
	 * System.out.println(module +
	 * "[ApplicationDetails] :: env :: spring.mail.username: " +
	 * AppInfo.smtpUserName); }
	 */

	@Bean
	public void mailDetails() {
		System.out.println(module + "[mailDetails] :: has invoked");

		AppInfo.clientMailSubject = env.getProperty("client.mail.subject");
		System.out.println(module + "[mailDetails] :: env :: client.mail.subject : " + AppInfo.clientMailSubject);
		AppInfo.clientMailContent = env.getProperty("client.mail.content");
		System.out.println(module + "[mailDetails] :: env :: client.mail.content : " + AppInfo.clientMailContent);

		AppInfo.organizationMailSubject = env.getProperty("orginization.mail.subject");
		System.out.println(
				module + "[mailDetails] :: env :: orginization.mail.subject : " + AppInfo.organizationMailSubject);
		AppInfo.organizationMailToAddress = env.getProperty("orginization.mail.to.address");
		System.out.println(
				module + "[mailDetails] :: env :: orginization.mail.to.address : " + AppInfo.organizationMailToAddress);
		AppInfo.organizationMailContent = env.getProperty("orginization.mail.content");
		System.out.println(
				module + "[mailDetails] :: env :: orginization.mail.content : " + AppInfo.organizationMailContent);

		AppInfo.errorMailContentBody = env.getProperty("error.mail.content.body");
		System.out
				.println(module + "[mailDetails] :: env :: error.mail.content.body : " + AppInfo.errorMailContentBody);
		AppInfo.errorMailSubject = env.getProperty("error.mail.subject");
		System.out.println(module + "[mailDetails] :: env :: error.mail.subject : " + AppInfo.errorMailSubject);
		AppInfo.errorMailToAddress = env.getProperty("error.mail.to.address");
		System.out.println(module + "[mailDetails] :: env :: error.mail.to.address : " + AppInfo.errorMailToAddress);

		AppInfo.mailHost = env.getProperty("mail.host");
		System.out.println(module + "[mailDetails] :: env :: mail.host : " + AppInfo.mailHost);
		AppInfo.mailPort = Integer.valueOf(env.getProperty("mail.port"));
		System.out.println(module + "[mailDetails] :: env :: mail.port : " + AppInfo.mailPort);
		AppInfo.mailUserName = env.getProperty("mail.username");
		System.out.println(module + "[mailDetails] :: env :: mail.username : " + AppInfo.mailUserName);
		AppInfo.mailSMTPAuth = env.getProperty("mail.properties.mail.smtp.auth");
		System.out.println(module + "[mailDetails] :: env :: mail.properties.mail.smtp.auth : " + AppInfo.mailSMTPAuth);
		AppInfo.mailSMTPStarttlsEnabled = env.getProperty("mail.properties.mail.smtp.starttls.enable");
		System.out.println(module + "[mailDetails] :: env :: mail.properties.mail.smtp.starttls.enable : "
				+ AppInfo.mailSMTPStarttlsEnabled);

		AppInfo.mailPassword = EncryptionUtil.decrypteString(env.getProperty("mail.password"));
		System.out.println(module + "[mailDetails] :: env :: mail.password : Not Printed");

	}

	@Bean
	public void organizationDetails() {
		System.out.println(module + "[organizationDetails] :: has invoked");

		AppInfo.organizationLogoClassPath = env.getProperty("organization.logo.classpath");
		System.out.println(module + "[organizationDetails] :: env :: organization.logo.classpath : "
				+ AppInfo.organizationLogoClassPath);
		AppInfo.organizationName = env.getProperty("organization.name");
		System.out.println(module + "[organizationDetails] :: env :: organization.name : " + AppInfo.organizationName);
		AppInfo.organizationMailAddress = env.getProperty("organization.mail.address");
		System.out.println(module + "[organizationDetails] :: env :: organization.mail.address : "
				+ AppInfo.organizationMailAddress);
		AppInfo.organizationLocation = env.getProperty("organization.location");
		System.out.println(
				module + "[organizationDetails] :: env :: organization.location : " + AppInfo.organizationLocation);
		AppInfo.organizationWebiste = env.getProperty("organization.website");
		System.out.println(
				module + "[organizationDetails] :: env :: organization.website : " + AppInfo.organizationWebiste);
		AppInfo.organizationContact = env.getProperty("organization.contact");
		System.out.println(
				module + "[organizationDetails] :: env :: organization.contact : " + AppInfo.organizationContact);

	}

	@Bean
	@DependsOn("mailDetails")
	public JavaMailSender javaMailSender() {
		System.out.println(module + "[javaMailSender] has invoked");

		try {
			JavaMailSenderImpl mailSender = new JavaMailSenderImpl();
			mailSender.setHost(AppInfo.mailHost);
			mailSender.setPort(AppInfo.mailPort);

			mailSender.setUsername(AppInfo.mailUserName); // from env
			mailSender.setPassword(AppInfo.mailPassword); // from env

			Properties props = mailSender.getJavaMailProperties();
			props.put("mail.transport.protocol", "smtp");
			props.put("mail.smtp.auth", AppInfo.mailSMTPAuth);
			props.put("mail.smtp.starttls.enable", AppInfo.mailSMTPStarttlsEnabled);
			// props.put("mail.debug", "true");

			System.out.println(module + "[javaMailSender] Bean has been created for Java Mail Sender");
			return mailSender;
		} catch (Exception e) {
			System.out
					.println(module + "[javaMailSender] Exception occured on while creating bean for java mail sender");
			System.out.println(module + "[javaMailSender] Exception Details : " + e);
			return null;
		}
	}

	@Bean
	public MultipartResolver multipartResolver() {
		return new StandardServletMultipartResolver();
	}

}
