package com.misys.portal.client.product.services;

import org.apache.turbine.util.RunData;

import com.misys.portal.cash.product.ft.common.FundTransferFile;
import com.misys.portal.cash.product.td.common.TermDepositFile;
import com.misys.portal.common.bulk.field.BulkFieldFactory;
import com.misys.portal.common.bulk.field.IntegerField;
import com.misys.portal.common.bulk.field.XMLTextField;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.Parameters;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.resources.URLAliasesResourceProvider;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.openaccount.product.cn.common.CreditNoteFile;
import com.misys.portal.openaccount.product.in.common.InvoiceFile;
import com.misys.portal.openaccount.product.io.common.ImportOpenAccountFile;
import com.misys.portal.openaccount.product.ip.common.InvoicePayableFile;
import com.misys.portal.openaccount.product.po.common.PurchaseOrderFile;
import com.misys.portal.product.bg.common.BankerGuaranteeFile;
import com.misys.portal.product.bk.common.BulkFile;
import com.misys.portal.product.br.common.GuaranteeReceivedFile;
import com.misys.portal.product.ec.common.ExportCollectionFile;
import com.misys.portal.product.el.common.ExportLetterOfCreditFile;
import com.misys.portal.product.ic.common.ImportCollectionFile;
import com.misys.portal.product.lc.common.LetterOfCreditFile;
import com.misys.portal.product.ln.common.LoanFile;
import com.misys.portal.product.ls.common.LicenseProductFile;
import com.misys.portal.product.se.common.SecureEmailFile;
import com.misys.portal.product.services.DefaultProductInitializerService;
import com.misys.portal.product.sg.common.ShippingGuaranteeFile;
import com.misys.portal.product.si.common.StandbyIssuedFile;
import com.misys.portal.product.sr.common.StandbyReceivedFile;
import com.misys.portal.product.tf.common.FinancingRequestFile;
import com.misys.portal.product.util.TransactionProductFile;
import com.misys.portal.security.GTPUser;

public class DefaultProductInitializerServiceCIB extends DefaultProductInitializerService {
	private static final String MFREG = "MFREG";

	private static final String REGISTER_MF = "MFREG";

	private static final String SEFI = "SEFI";

	private static final String MF = "MF";

	private static final String SELL_MF = "SELL_MF";

	private static final String BUY_MF = "BUY_MF";

	private static final String UPLOAD_TEMPLATE_MAINTAIN_BK = "UPLOAD_TEMPLATE_MAINTAIN_BK";

	private static final String CC = "CRD";

	private static final String SCRATCH_CC = "SCRATCH_CC";

	// Method for get stylesheet

	protected String getStyleSheetForFundTransferFile(RunData data, GTPUser user, FundTransferFile ftFile) {
		String option = data.getParameters().getString(TechnicalResourceProvider.OPTION_CODE, "");
		String subProductCode = ftFile.getSub_product_code().getValue();

		if (SCRATCH_CC.equals(option) || CC.equals(subProductCode)) {
			return URLAliasesResourceProvider.STYLESHEET_FT_CRD_CREATE_URL;
		} else if (UPLOAD_TEMPLATE_MAINTAIN_BK.equals(option)) {
			return URLAliasesResourceProvider.STYLESHEET_BK_UPLOAD_TEMPLATE_URL;
		} else if (BUY_MF.equals(option)) {
			return URLAliasesResourceProvider.STYLESHEET_FT_MF_CREATE_URL;

		} else if (SELL_MF.equals(option)) {

			return URLAliasesResourceProvider.STYLESHEET_FT_MF_SELL_CREATE_URL;

		} else {
			return super.getStyleSheetForFundTransferFile(data, user, ftFile);
		}

	}

	// Method for intializing fundtransfer file
	protected void initializeFundTransferFile(RunData data, GTPUser user, FundTransferFile ftFile) throws GTPException {
		String option = data.getParameters().getString(TechnicalResourceProvider.OPTION_CODE, "");
		String subProductCode = ftFile.getSub_product_code().getValue();
		if (SCRATCH_CC.equals(option)) {
			ftFile.getFundTransfer().getFt_type().setValue(BusinessCodes.N029_PAYMENT);
			ftFile.getFundTransfer().getSub_product_code().setValue(CC);
			subProductCode = CC;

			if (CC.equals(subProductCode)) {
				buildFXParamData(data, ftFile, subProductCode);
			}

		} else if (BUY_MF.equals(option)) {
			ftFile.getFundTransfer().getFt_type().setValue(BusinessCodes.N029_PAYMENT);
			ftFile.getFundTransfer().getSub_product_code().setValue(MF);
			subProductCode = MF;

			if (MF.equals(subProductCode)) {
				buildFXParamData(data, ftFile, subProductCode);
			}

		} else if (SELL_MF.equals(option)) {
			ftFile.getFundTransfer().getFt_type().setValue(BusinessCodes.N029_PAYMENT);
			ftFile.getFundTransfer().getSub_product_code().setValue(MF);
			subProductCode = MF;

			if (MF.equals(subProductCode)) {
				buildFXParamData(data, ftFile, subProductCode);
			}

		}
		super.initializeFundTransferFile(data, user, ftFile);
	}

	// For SecureEmail Bulk Upload Template
	@Override
	// get the stylesheet for secureemailfile
	protected String getStyleSheetForSecureEmailFile(RunData data, GTPUser user, SecureEmailFile seFile) {
		String optionOrSubProductCode = data.getParameters().getString(TechnicalResourceProvider.OPTION_CODE);

		String stylesheet = null;

		if (UPLOAD_TEMPLATE_MAINTAIN_BK.equals(optionOrSubProductCode)) {
			stylesheet = URLAliasesResourceProvider.STYLESHEET_BK_UPLOAD_TEMPLATE_URL;
		} else if (SEFI.equals(optionOrSubProductCode)) {
			stylesheet = URLAliasesResourceProvider.STYLESHEET_SE_FI_URL;
		} else if (REGISTER_MF.equals(optionOrSubProductCode)) {
			stylesheet = URLAliasesResourceProvider.STYLESHEET_SE_MFREG_CREATE_URL;

		} else {
			stylesheet = super.getStyleSheetForSecureEmailFile(data, user, seFile);
		}
		return stylesheet;
	}

	@Override
	protected void initializeSecureEmailFile(RunData data, GTPUser user, SecureEmailFile tpFile) throws GTPException {
		String option = data.getParameters().getString(TechnicalResourceProvider.OPTION_CODE);
		if (REGISTER_MF.equals(option)) {
			tpFile.getSecureEmail().getSub_product_code().setValue(MFREG);
		} else {
			super.initializeSecureEmailFile(data, user, tpFile);
		}
	}

	/**
	 * Method to check whether Fund Transfer Permission Check is required or not ie
	 * ft_regular_beneficiary_access is assigned to the user return true if the Sub
	 * Product Code is anything other than "INT" ie Internal Transfer return false
	 * otherwise
	 *
	 * @return boolean
	 * @param FundTransferFile
	 * @see com.misys.portal.product.services.ProductInitializerService#isFTPermissionCheckRequired(com.misys.portal.cash.product.ft.common.FundTransferFile)
	 */

	public boolean isFTPermissionCheckRequired(FundTransferFile ftFile) throws GTPException {
		String subProductCode = ftFile.getSub_product_code().getValue();

		if ((subProductCode != null) && !(BusinessCodes.N047_INTERNAL_TRANSFER.equals(subProductCode)
				|| BusinessCodes.N047_BILLP.equals(subProductCode) || BusinessCodes.N047_BILLS.equals(subProductCode)
				|| MF.equals(subProductCode) || CC.equals(subProductCode))) {
			return true;
		} else {
			return false;
		}
	}

	public void initialize(RunData data, GTPUser user, TransactionProductFile tpFile) throws GTPException {

		if (tpFile instanceof FundTransferFile) {
			initializeFundTransferFile(data, user, (FundTransferFile) tpFile);
		} else if (tpFile instanceof SecureEmailFile) {
			initializeSecureEmailFile(data, user, (SecureEmailFile) tpFile);
		} else if (tpFile instanceof LetterOfCreditFile) {
			initializeLetterOfCreditFile(data, user, (LetterOfCreditFile) tpFile);
		} else if (tpFile instanceof ShippingGuaranteeFile) {
			initializeShippingGuaranteeFile(data, user, (ShippingGuaranteeFile) tpFile);
		} else if (tpFile instanceof ImportCollectionFile) {
			initializeImportCollectionFile(data, user, (ImportCollectionFile) tpFile);
		} else if (tpFile instanceof com.misys.portal.product.ic.common.ImportCollectionFile) {
			initializeImportCollectionFileCIB(data, user,
					(com.misys.portal.product.ic.common.ImportCollectionFile) tpFile);
		} else if (tpFile instanceof BankerGuaranteeFile) {
			initializeBankerGuaranteeFile(data, user, (BankerGuaranteeFile) tpFile);
		} else if (tpFile instanceof StandbyIssuedFile) {
			initializeStandbyIssuedFile(data, user, (StandbyIssuedFile) tpFile);
		} else if (tpFile instanceof ExportLetterOfCreditFile) {
			initializeExportLetterOfCreditFile(data, user, (ExportLetterOfCreditFile) tpFile);
		} else if (tpFile instanceof ExportCollectionFile) {
			initializeExportCollectionFile(data, user, (ExportCollectionFile) tpFile);
		} else if (tpFile instanceof GuaranteeReceivedFile) {
			initializeGuaranteeReceivedFile(data, user, (GuaranteeReceivedFile) tpFile);
		} else if (tpFile instanceof InvoicePayableFile) {
			initializeInvoicePayableFile(data, user, (InvoicePayableFile) tpFile);
		} else if (tpFile instanceof StandbyReceivedFile) {
			initializeStandbyReceivedFile(data, user, (StandbyReceivedFile) tpFile);
		} else if (tpFile instanceof InvoiceFile) {
			initializeInvoiceFile(data, user, (InvoiceFile) tpFile);
		} else if (tpFile instanceof FinancingRequestFile) {
			initializeFinancingRequestFile(data, user, (FinancingRequestFile) tpFile);
		} else if (tpFile instanceof TermDepositFile) {
			initializeTermDepositFile(data, user, (TermDepositFile) tpFile);
		} else if (tpFile instanceof PurchaseOrderFile) {
			initializePurchaseOrderFile(data, user, (PurchaseOrderFile) tpFile);
		} else if (tpFile instanceof ImportOpenAccountFile) {
			initializeImportOpenAccountFile(data, user, (ImportOpenAccountFile) tpFile);
		} else if (tpFile instanceof LoanFile) {
			initializeLoanFile(data, user, (LoanFile) tpFile);
		} else if (tpFile instanceof LicenseProductFile) {
			initializeLicenseFile(data, user, (LicenseProductFile) tpFile);
		} else if (tpFile instanceof CreditNoteFile) {
			initializeCreditNoteFile(data, user, (CreditNoteFile) tpFile);
		} else if (tpFile instanceof BulkFile) {
			initializeBulkFile(data, user, (BulkFile) tpFile);
		} else {
			super.initialize(data, user, tpFile);
		}
	}

	private void initializeFinancingRequestFile(RunData data, GTPUser user, FinancingRequestFile tpFile)
			throws GTPException {
		tpFile.initializeListOfMainBanks(data);
		IntegerField field = (IntegerField) BulkFieldFactory.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
		field.setValue(new Integer((user.getEntities(BusinessCodes.N001_TF).size())));
		field.setName(XML_ENTITIES_NODE);
		tpFile.getPresentationFields().addField(XML_ENTITIES_NODE, field);
	}

	private void initializeBulkFile(RunData data, GTPUser user, BulkFile bkFile) throws GTPException {
		bkFile.initializeListOfMainBanks(data);
		IntegerField field = (IntegerField) BulkFieldFactory.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
		field.setValue(new Integer((user.getEntities(BusinessCodes.N001_BK).size())));
		field.setName(XML_ENTITIES_NODE);
		bkFile.getPresentationFields().addField(XML_ENTITIES_NODE, field);
	}

	protected void initializeImportCollectionFileCIB(RunData data, GTPUser user,
			com.misys.portal.product.ic.common.ImportCollectionFile icFile) throws GTPException {
		icFile.initializeListOfMainBanks(data);

		IntegerField field = (IntegerField) BulkFieldFactory.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
		field.setValue(new Integer((user.getEntities(BusinessCodes.N001_IC).size())));
		field.setName(XML_ENTITIES_NODE);
		icFile.getPresentationFields().addField(XML_ENTITIES_NODE, field);

		XMLTextField tenorDaysTypeCode = (XMLTextField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);

		tenorDaysTypeCode.setValue(Utils.buildCodeDataFields(data, BusinessCodes.N001_IC, Parameters.TENOR_DAYS_TYPE,
				"tenor_days_type", "tenor_days_code", "tenor_days_desc", BusinessCodes.N034_YES));
		icFile.getPresentationFields().addField("tenor_days_types", tenorDaysTypeCode);

		Utils.buildCodeDataFields(data, icFile, BusinessCodes.N001_IC, Parameters.TENOR_PERIOD_DETAILS,
				"tenor_period_detail", "tenor_period_code", "tenor_period_desc", "tenor_period_details");
	}

	@Override
	public boolean isUserAccountCheckRequired(String productCode, String subProductCode) {
		if (BusinessCodes.N001_FT.equals(productCode)
				&& (BusinessCodes.N047_TRADE_INTERNAL_TRANSFER.equals(subProductCode)
						|| BusinessCodes.N047_TRADE_OUTGOING_TRANSFER.equals(subProductCode)
						|| "CRD_toRemove".equals(subProductCode) || "MF".equals(subProductCode))) {
			return false;
		}
		if (BusinessCodes.N001_SE.equals(productCode) && BusinessCodes.N047_DT.equals(subProductCode)) {
			return false;
		}
		/*
		 * if (BusinessCodes.N001_TD.equals(productCode) &&
		 * BusinessCodes.N047_CASH_TERM_DEPOSIT.equals(subProductCode)) { return false;
		 * }
		 */
		return true;
	}
}
