package com.n.h.vcadjewels.dao;

import com.n.h.vcadjewels.entity.QuotationDetailsEntity;

public interface QuotationDetailsDAO {

	public boolean saveQuotationDetails(QuotationDetailsEntity quotationDetailsEntity);

	public boolean doesDataExistByID(int ID);

}
