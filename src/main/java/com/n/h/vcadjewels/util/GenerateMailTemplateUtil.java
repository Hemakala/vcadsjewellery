package com.n.h.vcadjewels.util;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.stream.Collectors;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

@Component
public class GenerateMailTemplateUtil {

	public static final String module = "[vcadjewels] [GenerateMailTemplateUtil] ";

	public String loadTemplete(String fileName) {
		System.out.println(module + "[loadTemplete] has invoked");

		try {
			ClassPathResource resource = new ClassPathResource("templates/" + fileName);
			BufferedReader bufferReader = new BufferedReader(
					new InputStreamReader(resource.getInputStream(), StandardCharsets.UTF_8));
			String template = bufferReader.lines().collect(Collectors.joining("\n"));

			if (template != null && !template.isEmpty()) {
				return template;
			} else {
				System.out.println(module + "[loadTemplete] loaded template is either null or empty");
				return null;
			}
		} catch (Exception e) {
			System.out.println(module + "[loadTemplete] Exception on reading email template from the classpath");
			System.out.println(module + "[loadTemplete] Exception Details : " + e);
			return null;
		}
	}

}
