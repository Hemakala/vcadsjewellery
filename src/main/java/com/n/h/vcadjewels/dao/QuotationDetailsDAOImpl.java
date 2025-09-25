package com.n.h.vcadjewels.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.n.h.vcadjewels.entity.QuotationDetailsEntity;
import com.n.h.vcadjewels.entity.repo.QuotationDetailsEntityRepository;

@Repository
public class QuotationDetailsDAOImpl implements QuotationDetailsDAO {

	public static final String module = "[vcadjewels] [QuotationDetailsDAO] ";

	@Autowired
	QuotationDetailsEntityRepository quotationDetailsEntityRepository;

	@Override
	public boolean saveQuotationDetails(QuotationDetailsEntity quotationDetailsEntity) {
		System.out.println(module + "[saveQuotationDetails] :: has invoked");
		try {
			quotationDetailsEntityRepository.save(quotationDetailsEntity);

			if (quotationDetailsEntity.getID() > 0) {
				return doesDataExistByID(quotationDetailsEntity.getID());
			} else {
				System.out.println(module + " [saveQuotationDetails] :: Entity Response doesn't contain ID  || ID value: "
						+ quotationDetailsEntity.getID());
				return false;
			}
		} catch (Exception e) {
			System.out.println(module
					+ "[saveQuotationDetails] :: Exception occured on while saving quotation details into Database");
			System.out.println(module + "[saveQuotationDetails] :: Exception details : " + e);
			return false;
		}
	}

	@Override
	public boolean doesDataExistByID(int ID) {
		System.out.println(module + "[doesDataExistByID] :: has invoked");
		boolean isExist = quotationDetailsEntityRepository.existsById(ID);
		if (isExist) {
			System.out.println(module + "[doesDataExistByID] :: Given ID is present in the DataBase.");
			return true;
		} else {
			System.out.println(module + "[doesDataExistByID] :: Given ID is not present in the DataBase.");
			return false;
		}
	}

}
