package com.n.h.vcadjewels;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

/*
 * @SpringBootApplication public class VcadjewelsApplication extends
 * SpringBootServletInitializer {
 * 
 * public static void main(String[] args) {
 * SpringApplication.run(VcadjewelsApplication.class, args); }
 * 
 * @Override protected SpringApplicationBuilder
 * configure(SpringApplicationBuilder builder) { return
 * builder.sources(VcadjewelsApplication.class); } }
 */

@SpringBootApplication
public class VcadjewelsApplication {

	public static void main(String[] args) {
		SpringApplication.run(VcadjewelsApplication.class, args);
	}

}
