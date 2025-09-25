package com.n.h.vcadjewels.util;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

@Component
public class DateUtil {

	/**
	 * 
	 * @return
	 */
	public String getCurrentData() {
		System.out.println(LocalDate.now().toString());
		return LocalDate.now().toString();
	}

}
