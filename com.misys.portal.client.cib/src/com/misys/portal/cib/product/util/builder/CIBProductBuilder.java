package com.misys.portal.cib.product.util.builder;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.cib.product.ic.common.TemplateImportCollectionFile;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.product.util.MasterProductFile;
import com.misys.portal.product.util.Template;
import com.misys.portal.product.util.TemplateFile;
import com.misys.portal.product.util.TransactionProductFile;
import com.misys.portal.product.util.builder.ProductBuilder;
import com.misys.portal.product.el.common.ExportLetterOfCreditFile;
import com.misys.portal.product.el.common.MasterExportLetterOfCreditFile;
import com.misys.portal.product.tf.common.TemplateFinancingRequestFile;

/**
 * A the global standard product factory.
 *
 */
public class CIBProductBuilder extends ProductBuilder {

	private static final Logger LOG = LoggerFactory
			.getLogger(CIBProductBuilder.class);

	/**
	 * @see com.misys.portal.product.util.IProductBuilder#getAvailableProducts()
	 */
	public String[] getAvailableProducts() {
		String[] products = { BusinessCodes.N001_IC};
		return products;
	}
	

	/**
	 * Returns a new template product from product code
	 *
	 * @param productCode
	 *            java.lang.String
	 * @return com.misys.portal.product.util.Template
	 */
	public Template newTemplate(String productCode) throws GTPException {
		return newTemplateFile(productCode).getTemplate();
	}

	/**
	 * Returns new template file from product code
	 *
	 * @param productCode
	 *            java.lang.String
	 * @return com.misys.portal.product.util.TemplateFile
	 */
	public TemplateFile newTemplateFile(String productCode) throws GTPException {

		/*
		 * ADD BY INFOTECH (QAMAR) For Customization of Create IC From Template
		 */
		if (BusinessCodes.N001_IC.equals(productCode)) {
			return new TemplateImportCollectionFile();
		}// END BY INFOTECH (QAMAR)

		

		throw new GTPException(null, "Product Factory, Unknown Product: "
				+ productCode);
	}
	
	public MasterProductFile newMasterFileForBeneficaryApproval(TransactionProductFile tnxFile) throws GTPException
	{
		String productCode = tnxFile.getProduct_code().getValue();
		if (BusinessCodes.N001_EL.equals(productCode))
		{
			return new MasterExportLetterOfCreditFile((ExportLetterOfCreditFile) tnxFile, productCode);
		}
		else {
			return null;
		}
	}
	
	/**
	 * Factory used to create File with the product code and the xmlString sent
	 * by WorkStation
	 *
	 * @param productCode
	 *            java.lang.String
	 * @return com.misys.portal.product.util.ProductFile
	 */
	public TemplateFile newTemplateFile(String productCode, String xmlString,
			String companyType, String language) throws GTPException {

		/*
		 * ADD BY INFOTECH (QAMAR) For Customization of Create IC From Template
		 */
		if (BusinessCodes.N001_IC.equals(productCode)) {
			return new TemplateImportCollectionFile(xmlString, companyType,
					language);
		}// END BY INFOTECH (QAMAR)

		throw new GTPException(null,
				"New Template File from xml stream,  Product Factory, Unknown Product: "
						+ productCode);
	}

}
