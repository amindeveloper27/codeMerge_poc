package com.misys.portal.product.services;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.commons.lang.StringUtils;
import org.apache.turbine.services.TurbineBaseService;
import org.apache.turbine.util.RunData;
import org.json.JSONException;
import com.misys.portal.cash.product.ft.common.FundTransferFile;
import com.misys.portal.cash.product.fx.common.ForeignExchangeFile;
import com.misys.portal.cash.product.td.common.TermDepositFile;
import com.misys.portal.common.bulk.BulkReference;
import com.misys.portal.common.bulk.BulkReferencesSet;
import com.misys.portal.common.bulk.field.AmountField;
import com.misys.portal.common.bulk.field.BulkFieldFactory;
import com.misys.portal.common.bulk.field.IntegerField;
import com.misys.portal.common.bulk.field.StringField;
import com.misys.portal.common.bulk.field.XMLTextField;
import com.misys.portal.common.license.LicenseFile;
import com.misys.portal.common.payee.CustomerPayeeUtil;
import com.misys.portal.common.resources.BindingCodesResourceProvider;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.Parameters;
import com.misys.portal.common.resources.PermissionsResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.resources.URLAliasesResourceProvider;
import com.misys.portal.common.security.GTPSecurityCheck;
import com.misys.portal.common.tools.CodeData;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.CompanyNotFoundException;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.openaccount.product.baseline.common.BaseLine;
import com.misys.portal.openaccount.product.cn.common.CreditNoteFile;
import com.misys.portal.openaccount.product.cr.common.CreditNoteCRFile;
import com.misys.portal.openaccount.product.ea.common.ExportOpenAccountFile;
import com.misys.portal.openaccount.product.in.common.InvoiceFile;
import com.misys.portal.openaccount.product.io.common.ImportOpenAccountFile;
import com.misys.portal.openaccount.product.ip.common.InvoicePayableFile;
import com.misys.portal.openaccount.product.po.common.PurchaseOrderFile;
import com.misys.portal.product.bg.common.BankerGuaranteeFile;
import com.misys.portal.product.bk.common.BulkFile;
import com.misys.portal.product.br.common.GuaranteeReceivedFile;
import com.misys.portal.product.common.Correspondent;
import com.misys.portal.product.ec.common.ExportCollectionFile;
import com.misys.portal.product.el.common.ExportLetterOfCreditFile;
import com.misys.portal.product.ft.util.FundTransferUtils;
import com.misys.portal.product.ic.common.ImportCollectionFile;
import com.misys.portal.product.lc.common.LetterOfCreditFile;
import com.misys.portal.product.li.common.LetterOfIndemnityFile;
import com.misys.portal.product.ln.common.LoanFile;
import com.misys.portal.product.ls.common.LicenseProductFile;
import com.misys.portal.product.se.common.SecureEmailFile;
import com.misys.portal.product.sg.common.ShippingGuaranteeFile;
import com.misys.portal.product.si.common.StandbyIssuedFile;
import com.misys.portal.product.sr.common.StandbyReceivedFile;
import com.misys.portal.product.tf.common.FinancingRequestFile;
import com.misys.portal.product.util.TransactionProductFile;
import com.misys.portal.security.GTPCompany;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.rundata.GTPRunData;
import com.misys.portal.systemfeatures.common.BeneficiaryAdvices;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DefaultProductInitializerService extends TurbineBaseService
		implements ProductInitializerService
{
	private static final String MFREG = "MFREG";
	
	private static final String REGISTER_MF = "MFREG";
	
	private static final String SEFI = "SEFI";
	
	private static final String MF = "MF";
	
	private static final String SELL_MF = "SELL_MF";
	
	private static final String BUY_MF = "BUY_MF";
	
	private static final String UPLOAD_TEMPLATE_MAINTAIN_BK = "UPLOAD_TEMPLATE_MAINTAIN_BK";
	
	private static final String CC = "CRD";
	
	private static final String SCRATCH_CC = "SCRATCH_CC";

	private static final Logger LOG = LoggerFactory.getLogger(DefaultProductInitializerService.class);

	protected static final String XML_ENTITIES_NODE = TechnicalResourceProvider.XML_ENTITIES_NODE;

	private static String PERIOD_DETAILS_TAG = "period_details";

	private static String PERIOD_DESC_TAG = "period_desc";

	private static String PERIOD_CODE_TAG = "period_code";

	private static String PERIOD_FIELD_NAME = "periods";

	private static String CHARGE_DETAILS_TAG = "charge_details";

	private static String CHARGE_DESC_TAG = "charge_desc";

	private static String CHARGE_CODE_TAG = "charge_code";

	private static String CHARGES_UPTO = "charges_upto";

	private static final String STATIC_BEN_INFO = "static_beneficiary_info";

	// Generic style sheet method
	public String getStyleSheet(RunData data, GTPUser user, TransactionProductFile tpFile)
			throws GTPException
	{
		String stylesheet = null;
		if (tpFile instanceof FundTransferFile)
		{
			stylesheet = getStyleSheetForFundTransferFile(data, user, (FundTransferFile) tpFile);
		}
		else if (tpFile instanceof SecureEmailFile)
		{
			stylesheet = getStyleSheetForSecureEmailFile(data, user, (SecureEmailFile) tpFile);
		}
		else if (tpFile instanceof LetterOfCreditFile)
		{
			stylesheet = getStyleSheetForLetterOfCreditFile(data, user, (LetterOfCreditFile) tpFile);
		}
		else if (tpFile instanceof ShippingGuaranteeFile)
		{
			stylesheet = getStyleSheetForShippingGuaranteeFile(
					data,
						user,
						(ShippingGuaranteeFile) tpFile);
		}
		else if (tpFile instanceof ImportCollectionFile)
		{
			stylesheet = getStyleSheetForImportCollectionFile(data, user, (ImportCollectionFile) tpFile);
		}
		else if (tpFile instanceof BankerGuaranteeFile)
		{
			stylesheet = getStyleSheetForBankerGuaranteeFile(data, user, (BankerGuaranteeFile) tpFile);
		}
		else if (tpFile instanceof StandbyIssuedFile)
		{
			stylesheet = getStyleSheetForStandbyIssuedFile(data, user, (StandbyIssuedFile) tpFile);
		}
		else if (tpFile instanceof ExportLetterOfCreditFile)
		{
			stylesheet = getStyleSheetForExportLetterOfCreditFile(
					data,
						user,
						(ExportLetterOfCreditFile) tpFile);
		}
		else if (tpFile instanceof ExportCollectionFile)
		{
			stylesheet = getStyleSheetForExportCollectionFile(data, user, (ExportCollectionFile) tpFile);
		}
		else if (tpFile instanceof GuaranteeReceivedFile)
		{
			stylesheet = getStyleSheetForGuaranteeReceivedFile(
					data,
						user,
						(GuaranteeReceivedFile) tpFile);
		}
		else if (tpFile instanceof InvoicePayableFile)
		{
			stylesheet = getStyleSheetForInvoicePayableFile(data, user, (InvoicePayableFile) tpFile);
		}
		else if (tpFile instanceof StandbyReceivedFile)
		{
			stylesheet = getStyleSheetForStandbyReceivedFile(data, user, (StandbyReceivedFile) tpFile);
		}
		else if (tpFile instanceof InvoiceFile)
		{
			stylesheet = getStyleSheetForInvoiceFile(data, user, (InvoiceFile) tpFile);
		}
		else if (tpFile instanceof FinancingRequestFile)
		{
			stylesheet = getStyleSheetForFinancingRequestFile(data, user, (FinancingRequestFile) tpFile);
		}
		else if (tpFile instanceof CreditNoteFile)
		{
			stylesheet = getStyleSheetForCreditNoteFile(data, user, (CreditNoteFile) tpFile);
		}
		else if (tpFile instanceof TermDepositFile)
		{
			stylesheet = getStyleSheetForTermDepositFile(data, user, (TermDepositFile) tpFile);
		}
		else if (tpFile instanceof LetterOfIndemnityFile)
		{
			stylesheet = getStyleSheetForLetterOfIndemnityFile(
					data,
						user,
						(LetterOfIndemnityFile) tpFile);
		}
		else if (tpFile instanceof CreditNoteCRFile)
		{
			stylesheet = getStyleSheetForCreditNoteCRFile(data, user, (CreditNoteCRFile) tpFile);
		}
		else if (tpFile instanceof PurchaseOrderFile)
		{
			stylesheet = getStyleSheetForPurchaseOrderFile(data, user, (PurchaseOrderFile) tpFile);
		}
		else if (tpFile instanceof ImportOpenAccountFile)
		{
			stylesheet = getStyleSheetForImportOpenAccountFile(
					data,
						user,
						(ImportOpenAccountFile) tpFile);
		}
		else if (tpFile instanceof ExportOpenAccountFile)
		{
			stylesheet = getStyleSheetForExportOpenAccountFile(
					data,
						user,
						(ExportOpenAccountFile) tpFile);
		}
		else if (tpFile instanceof LoanFile)
		{
			stylesheet = getStyleSheetForLoanFile(data, user, (LoanFile) tpFile);
		}
		else if (tpFile instanceof BulkFile)
		{
			stylesheet = getStyleSheetForBulkFile(data, user, (BulkFile) tpFile);
		}
		else if (tpFile instanceof LicenseProductFile)
		{
			stylesheet = getStyleSheetForLicenseFile(data, user, (LicenseProductFile) tpFile);
		}
		else if (tpFile instanceof ForeignExchangeFile)
		{
			stylesheet = getStyleSheetForForeignExchangeFile(data, user, (ForeignExchangeFile) tpFile);
		}
		return stylesheet;
	}

	public void initialize(RunData data, GTPUser user, TransactionProductFile tpFile) throws GTPException
	{
		if (tpFile instanceof FundTransferFile)
		{
			initializeFundTransferFile(data, user, (FundTransferFile) tpFile);
		}
		else if (tpFile instanceof SecureEmailFile)
		{
			initializeSecureEmailFile(data, user, (SecureEmailFile) tpFile);
		}
		else if (tpFile instanceof LetterOfCreditFile)
		{
			initializeLetterOfCreditFile(data, user, (LetterOfCreditFile) tpFile);
		}
		else if (tpFile instanceof ShippingGuaranteeFile)
		{
			initializeShippingGuaranteeFile(data, user, (ShippingGuaranteeFile) tpFile);
		}
		else if (tpFile instanceof ImportCollectionFile)
		{
			initializeImportCollectionFile(data, user, (ImportCollectionFile) tpFile);
		}else if (tpFile instanceof com.misys.portal.product.ic.common.ImportCollectionFile) {
			initializeImportCollectionFileCIB(data, user,
					(com.misys.portal.product.ic.common.ImportCollectionFile) tpFile);
		}else if (tpFile instanceof BankerGuaranteeFile)
		{
			initializeBankerGuaranteeFile(data, user, (BankerGuaranteeFile) tpFile);
		}
		else if (tpFile instanceof StandbyIssuedFile)
		{
			initializeStandbyIssuedFile(data, user, (StandbyIssuedFile) tpFile);
		}
		else if (tpFile instanceof ExportLetterOfCreditFile)
		{
			initializeExportLetterOfCreditFile(data, user, (ExportLetterOfCreditFile) tpFile);
		}
		else if (tpFile instanceof ExportCollectionFile)
		{
			initializeExportCollectionFile(data, user, (ExportCollectionFile) tpFile);
		}
		else if (tpFile instanceof GuaranteeReceivedFile)
		{
			initializeGuaranteeReceivedFile(data, user, (GuaranteeReceivedFile) tpFile);
		}
		else if (tpFile instanceof InvoicePayableFile)
		{
			initializeInvoicePayableFile(data, user, (InvoicePayableFile) tpFile);
		}
		else if (tpFile instanceof StandbyReceivedFile)
		{
			initializeStandbyReceivedFile(data, user, (StandbyReceivedFile) tpFile);
		}
		else if (tpFile instanceof InvoiceFile)
		{
			initializeInvoiceFile(data, user, (InvoiceFile) tpFile);
		}
		else if (tpFile instanceof FinancingRequestFile)
		{
			initializeFinancingRequestFile(data, user, (FinancingRequestFile) tpFile);
		}
		else if (tpFile instanceof TermDepositFile)
		{
			initializeTermDepositFile(data, user, (TermDepositFile) tpFile);
		}
		else if (tpFile instanceof PurchaseOrderFile)
		{
			initializePurchaseOrderFile(data, user, (PurchaseOrderFile) tpFile);
		}
		if (tpFile instanceof ImportOpenAccountFile)
		{
			initializeImportOpenAccountFile(data, user, (ImportOpenAccountFile) tpFile);
		}
		if (tpFile instanceof LoanFile)
		{
			initializeLoanFile(data, user, (LoanFile) tpFile);
		}
		if (tpFile instanceof LicenseProductFile)
		{
			initializeLicenseFile(data, user, (LicenseProductFile) tpFile);
		}
		if (tpFile instanceof CreditNoteFile)
		{
			initializeCreditNoteFile(data, user, (CreditNoteFile) tpFile);
		}
		if (tpFile instanceof BulkFile)
		{
			initializeBulkFile(data, user, (BulkFile) tpFile);
		}
	}

	/**
	 * Method to check whether Fund Transfer Permission Check is required or not ie
	 * ft_regular_beneficiary_access is assigned to the user return true if the Sub Product Code is
	 * anything other than "INT" ie Internal Transfer return false otherwise
	 *
	 * @return boolean
	 * @param FundTransferFile
	 * @see com.misys.portal.product.services.ProductInitializerService#isFTPermissionCheckRequired(com.misys.portal.cash.product.ft.common.FundTransferFile)
	 */
	public boolean isFTPermissionCheckRequired(FundTransferFile ftFile) throws GTPException
	{
		String subProductCode = ftFile.getSub_product_code().getValue();
		if ((subProductCode != null)
				&& !(BusinessCodes.N047_INTERNAL_TRANSFER.equals(subProductCode)
						|| BusinessCodes.N047_BILLP.equals(subProductCode)
							|| BusinessCodes.N047_BILLS.equals(subProductCode)
							|| MF.equals(subProductCode) || CC.equals(subProductCode)))
		{
			return true;
		}
		else
		{
			return false;
		}
	}

	public boolean isUserAccountCheckRequired(String productCode, String subProductCode)
	{
		if (BusinessCodes.N001_FT.equals(productCode)
				&& (BusinessCodes.N047_TRADE_INTERNAL_TRANSFER.equals(subProductCode)
						|| BusinessCodes.N047_TRADE_OUTGOING_TRANSFER.equals(subProductCode)
						|| "CRD".equals(subProductCode)
						|| "MF".equals(subProductCode)))
		{
			return false;
		}
		if (BusinessCodes.N001_SE.equals(productCode) && BusinessCodes.N047_DT.equals(subProductCode))
		{
			return false;
		}
		/*if (BusinessCodes.N001_TD.equals(productCode)
				&& BusinessCodes.N047_CASH_TERM_DEPOSIT.equals(subProductCode))
		{
			return false;
		}*/
		return true;
	}

	private String getStyleSheetForBulkFile(RunData data, GTPUser user, BulkFile tpFile)
	{
		String styleSheet = null;
		String subProductCode = tpFile.getBulk().getSub_product_code().getValue();
		if (BusinessCodes.N047_BK_LOAN_REPRICING.equals(subProductCode))
		{
			styleSheet = URLAliasesResourceProvider.STYLESHEET_LN_REPRICING_URL;
		}
		else if (BusinessCodes.N047_IP_BULK_REPAYMENT.equals(subProductCode))
		{
			styleSheet = URLAliasesResourceProvider.STYLESHEET_CREATE_IP_BK_REPAYMENT_URL;
		}
		else if (BusinessCodes.N047_IN_BULK_REPAYMENT.equals(tpFile.getSub_product_code().getValue()))
		{
			styleSheet = URLAliasesResourceProvider.STYLESHEET_CREATE_IN_BK_REPAYMENT_URL;
		}
		return styleSheet;
	}

	private String getStyleSheetForCreditNoteCRFile(RunData data, GTPUser user, CreditNoteCRFile tpFile)
	{
		String stylesheet = null;
		String option = data.getParameters().getString(TechnicalResourceProvider.OPTION_CODE);
		String tnxTypeCode = data.getParameters()
				.getString(TechnicalResourceProvider.TRANSACTION_TYPE_CODE);
		if (BusinessCodes.N002_NEW.equals(tnxTypeCode))
		{
			if (BindingCodesResourceProvider.OPTION_UPLOAD.equals(option))
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_CR_UPLOAD_URL;
			}
			else
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_CR_CREATE_URL;
			}
		}
		return stylesheet;
	}

	private String getStyleSheetForCreditNoteFile(RunData data, GTPUser user, CreditNoteFile tpFile)
	{
		String stylesheet = null;
		String option = data.getParameters().getString(TechnicalResourceProvider.OPTION_CODE);
		String tnxTypeCode = data.getParameters()
				.getString(TechnicalResourceProvider.TRANSACTION_TYPE_CODE);
		if (BusinessCodes.N002_NEW.equals(tnxTypeCode)
				&& BindingCodesResourceProvider.OPTION_UPLOAD.equals(option))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_CN_UPLOAD_URL;
		}
		else
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_CN_CREATE_URL;
		}
		return stylesheet;
	}

	// get the stylesheet for Foreign Exchange File
	private String getStyleSheetForExportOpenAccountFile(RunData data, GTPUser user,
			ExportOpenAccountFile tpFile)
	{
		String stylesheet = null;
		String tnxTypeCode = data.getParameters()
				.getString(TechnicalResourceProvider.TRANSACTION_TYPE_CODE);
		if (BusinessCodes.N002_AMEND.equals(tnxTypeCode)
				|| BusinessCodes.N002_BASELINE_AMENDMENT_REQUEST.equals(tnxTypeCode))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_EA_AMEND_URL;
		}
		else
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_EA_DETAILS_URL;
		}
		return stylesheet;
	}

	// get the stylesheet for Foreign Exchange File
	private String getStyleSheetForFinancingRequestFile(RunData data, GTPUser user,
			FinancingRequestFile tpFile)
	{
		String stylesheet = null;
		String tnxTypeCode = tpFile.getTnx_type_code().getValue();
		if (BusinessCodes.N002_NEW.equals(tnxTypeCode))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_TF_CREATE_URL;
		}
		else if (BusinessCodes.N002_AMEND.equals(tnxTypeCode))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_TF_AMEND_URL;
		}
		else if (BusinessCodes.N002_INQUIRE.equals(tnxTypeCode))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_TF_MESSAGE_URL;
		}
		return stylesheet;
	}

	private String getStyleSheetForForeignExchangeFile(RunData data, GTPUser user,
			ForeignExchangeFile fxFile)
	{
		String stylesheet = URLAliasesResourceProvider.STYLESHEET_FX_CREATE_URL;
		String tnxTypeCode = data.getParameters()
				.getString(TechnicalResourceProvider.TRANSACTION_TYPE_CODE);
		if (BusinessCodes.N002_NEW.equals(tnxTypeCode))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_FX_CREATE_URL;
		}
		else if (BusinessCodes.N002_INQUIRE.equals(tnxTypeCode))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_FX_SI_MESSAGE_URL;
		}
		return stylesheet;
	}

	// get the stylesheet for ImportCollection
	private String getStyleSheetForImportCollectionFile(RunData data, GTPUser user,
			ImportCollectionFile icFile)
	{
		String stylesheet = null;
		String tnxTypeCode = data.getParameters()
				.getString(TechnicalResourceProvider.TRANSACTION_TYPE_CODE);
		if (BusinessCodes.N002_NEW.equals(tnxTypeCode))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_IC_CREATE_URL;
		}
		else if (BusinessCodes.N002_INQUIRE.equals(tnxTypeCode))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_IC_MESSAGE_URL;
		}
		return stylesheet;
	}

	private String getStyleSheetForImportOpenAccountFile(RunData data, GTPUser user,
			ImportOpenAccountFile tpFile)
	{
		String stylesheet = null;
		data.getParameters().getString(TechnicalResourceProvider.OPTION_CODE);
		String tnxTypeCode = data.getParameters()
				.getString(TechnicalResourceProvider.TRANSACTION_TYPE_CODE);
		if (BusinessCodes.N002_NEW.equals(tnxTypeCode)
				|| BusinessCodes.N002_BASELINE_RESUBMISSION.equals(tnxTypeCode)
					|| BusinessCodes.N002_STATUS_CHANGE_REQUEST.equals(tnxTypeCode))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_IO_CREATE_URL;
		}
		else if (BusinessCodes.N002_AMEND.equals(tnxTypeCode)
				|| BusinessCodes.N002_BASELINE_AMENDMENT_REQUEST.equals(tnxTypeCode))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_IO_AMEND_URL;
		}
		return stylesheet;
	}

	// get the stylesheet for InvoicePayable
	private String getStyleSheetForInvoicePayableFile(RunData data, GTPUser user,
			InvoicePayableFile ipFile) throws GTPException
	{
		String stylesheet = null;
		String tnxTypeCode = data.getParameters()
				.getString(TechnicalResourceProvider.TRANSACTION_TYPE_CODE);
		String subTnxTypeCode = ipFile.getSub_tnx_type_code().getValue();
		String mode = data.getParameters().getString(TechnicalResourceProvider.MODE_CODE);
		String option = data.getParameters().getString(TechnicalResourceProvider.OPTION_CODE);
		String subProductCode = ipFile.getSub_product_code().getValue();
		if (BusinessCodes.N002_NEW.equals(tnxTypeCode))
		{
			if (BindingCodesResourceProvider.OPTION_UPLOAD.equals(option))
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_IP_UPLOAD_URL;
			}
			else if (BindingCodesResourceProvider.OPTION_UPLOAD_SIMPLE.equals(option))
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_IP_UPLOAD_SIMPLIFIED_URL;
			}
			else if (BindingCodesResourceProvider.OPTION_ISO_SCRATCH.equals(option)
					|| BusinessCodes.N047_ISO_INVOICE.equals(subProductCode) || BindingCodesResourceProvider.OPTION_IP_FROM_PO.equals(option))
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_IP_CREATE_URL;
			}
			else if (BindingCodesResourceProvider.OPTION_SIMPLE_SCRATCH.equals(option)
					|| BusinessCodes.N047_SIMPLIFIED_INVOICE.equals(subProductCode))
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_IP_CREATE_SIMPLIFIED_URL;
			}
		}
		else if (BusinessCodes.N002_INQUIRE.equals(tnxTypeCode))
		{
			if ((mode != null) && BindingCodesResourceProvider.MODE_DISCREPANT.equals(mode))
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_IP_MESSAGE_DISCREPANT_URL;
			}
			else if (BindingCodesResourceProvider.OPTION_CLOSE.equals(option))
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_IP_MESSAGE_CLOSE_URL;
			}
			else if ((mode != null)
					&& (BusinessCodes.N002_INQUIRE.equals(tnxTypeCode)
							&& (BindingCodesResourceProvider.MODE_ACCEPT.equals(mode)
									|| StringUtils.equals(
											mode,
												BindingCodesResourceProvider.MODE_ACCEPT_APF_SELLER_UPLOAD_INV))))
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_IP_MESSAGE_URL;
			}
			else if (BindingCodesResourceProvider.OPTION_IP_FINANCE_REPAYMENT_REQUEST.equals(option)
					&& (BusinessCodes.N005_ACCEPTED
							.equals(ipFile.getBaseLine().getProd_stat_code().getValue())
							|| BusinessCodes.N005_FINANCING_REPAY_ACCEPTED
								.equals(ipFile.getBaseLine().getProd_stat_code().getValue())
								|| BusinessCodes.N005_FINANCING_REPAY_REJECTED
									.equals(ipFile.getBaseLine().getProd_stat_code().getValue())
									|| BusinessCodes.N005_INVOICE_PART_SETTLED_CREDIT_NOTES
										.equals(ipFile.getBaseLine().getProd_stat_code().getValue())
										|| BusinessCodes.N005_INVOICE_SETTLED_CREDIT_NOTES
											.equals(ipFile.getBaseLine().getProd_stat_code().getValue())
											|| BusinessCodes.N005_UNLINK_FROM_CN
											.equals(ipFile.getBaseLine().getProd_stat_code().getValue())))
			{
				Utils.buildFinanceRepaymentOptions(
						data,
							ipFile,
							CodeData.WILDCARD,
							Parameters.FSCM_FIN_REP_OPTIONS);
				ipFile.getSub_tnx_type_code().setValue(BusinessCodes.N003_FINANCE_REPAY_REQ);
				ipFile.getProd_stat_code().setValue(BusinessCodes.N005_FINANCING_REPAY);
				stylesheet = URLAliasesResourceProvider.STYLESHEET_IP_FINANCE_REPAYMENT_URL;
			}
			else if (BusinessCodes.N003_FINANCE_REPAY_REQ.equals(subTnxTypeCode))
			{
				Utils.buildFinanceRepaymentOptions(
						data,
							ipFile,
							CodeData.WILDCARD,
							Parameters.FSCM_FIN_REP_OPTIONS);
				stylesheet = URLAliasesResourceProvider.STYLESHEET_IP_FINANCE_REPAYMENT_URL;
			}
			else if ((mode != null) && BindingCodesResourceProvider.MODE_DRAFT.equals(mode))
			{
				if (BusinessCodes.N003_INVOICE_PRESENT_ACK
						.equals(ipFile.getSub_tnx_type_code().getValue())
						|| BusinessCodes.N003_INVOICE_PRESENT_NACK
								.equals(ipFile.getSub_tnx_type_code().getValue()))
				{
					stylesheet = URLAliasesResourceProvider.STYLESHEET_IP_MESSAGE_URL;
				}
				else
				{
					XMLTextField field = (XMLTextField) BulkFieldFactory
							.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
					field.setValue(
							Utils.getCounterPartyTermsConditions(
									data,
										((BaseLine) ipFile.getProduct()).getSeller_abbv_name()
												.getStringValue(),
										BusinessCodes.N001_IP));
					field.setName(STATIC_BEN_INFO);
					ipFile.getPresentationFields().addField(STATIC_BEN_INFO, field);
					stylesheet = URLAliasesResourceProvider.STYLESHEET_IP_MESSAGE_URL;
				}
			}
			else
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_IP_MESSAGE_URL;
			}
		}
		else if (BusinessCodes.N002_FINANCE.equals(tnxTypeCode))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_REQUEST_FINANCING_IP_URL;
		}
		else if (BusinessCodes.N002_INVOICE_SETTLE.equals(tnxTypeCode) || BusinessCodes.N002_INVOICE_READJUST.equals(tnxTypeCode))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_COLLECTION_IP_URL;
		}
		return stylesheet;
	}

	// get the stylesheet for Letter of Indenmity
	private String getStyleSheetForLetterOfIndemnityFile(RunData data, GTPUser user,
			LetterOfIndemnityFile liFile)
	{
		String stylesheet = null;
		String tnxTypeCode = liFile.getTnx_type_code().getValue();
		if (BusinessCodes.N002_NEW.equals(tnxTypeCode))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_LI_CREATE_URL;
		}
		else if (BusinessCodes.N002_INQUIRE.equals(tnxTypeCode))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_LI_MESSAGE_URL;
		}
		return stylesheet;
	}

	private String getStyleSheetForLicenseFile(RunData data, GTPUser user, LicenseProductFile tpFile)
	{
		String stylesheet = URLAliasesResourceProvider.STYLESHEET_LC_LCSTD_CREATE_URL;
		String tnxTypeCode = data.getParameters()
				.getString(TechnicalResourceProvider.TRANSACTION_TYPE_CODE);
		if (BusinessCodes.N002_NEW.equals(tnxTypeCode))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_LS_CREATE_URL;
		}
		else if (BusinessCodes.N002_AMEND.equals(tnxTypeCode))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_LS_AMEND_URL;
		}
		else if (BusinessCodes.N002_INQUIRE.equals(tnxTypeCode))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_LS_MESSAGE_URL;
		}
		return stylesheet;
	}

	private String getStyleSheetForLoanFile(RunData data, GTPUser user, LoanFile tpFile)
	{
		String stylesheet = null;
		String tnxTypeCode = data.getParameters()
				.getString(TechnicalResourceProvider.TRANSACTION_TYPE_CODE);
		String subTnxTypeCode = tpFile.getSub_tnx_type_code().getValue();
		if (BusinessCodes.N002_NEW.equals(tnxTypeCode))
		{
			if (BusinessCodes.N003_REQUEST_FOR_REPRICING.equals(subTnxTypeCode))
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_LN_REPRICE_URL;
			}
			else if (BusinessCodes.N003_SWINGLINE.equals(subTnxTypeCode))
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_SWG_CREATE_URL;
			}
			else
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_LN_CREATE_URL;
			}
		}
		else if (BusinessCodes.N002_AMEND.equals(tnxTypeCode))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_LN_AMEND_URL;
		}
		else if (BusinessCodes.N002_INQUIRE.equals(tnxTypeCode))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_LN_PAYMENT_URL;
		}
		return stylesheet;
	}

	private String getStyleSheetForPurchaseOrderFile(RunData data, GTPUser user,
			PurchaseOrderFile tpFile)
	{
		String stylesheet = null;
		String option = data.getParameters().getString(TechnicalResourceProvider.OPTION_CODE);
		String tnxTypeCode = data.getParameters()
				.getString(TechnicalResourceProvider.TRANSACTION_TYPE_CODE);
		if (BusinessCodes.N002_NEW.equals(tnxTypeCode))
		{
			if (BindingCodesResourceProvider.OPTION_UPLOAD.equals(option))
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_PO_UPLOAD_URL;
			}
			else
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_PO_CREATE_URL;
			}
		}
		return stylesheet;
	}

	// * else if (BusinessCodes.N002_INQUIRE.equals(tnxTypeCode) && *
	// BindingCodesResourceProvider.MODE_PAYMENT.equals(mode)) { stylesheet = *
	// URLAliasesResourceProvider.STYLESHEET_LN_PAYMENT_URL; } inquire get the stylesheet for
	// ShippingGuarantee
	private String getStyleSheetForShippingGuaranteeFile(RunData data, GTPUser user,
			ShippingGuaranteeFile sgFile)
	{
		String stylesheet = null;
		String tnxTypeCode = data.getParameters()
				.getString(TechnicalResourceProvider.TRANSACTION_TYPE_CODE);
		if (BusinessCodes.N002_NEW.equals(tnxTypeCode))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_SG_CREATE_URL;
		}
		else if (BusinessCodes.N002_INQUIRE.equals(tnxTypeCode))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_SG_MESSAGE_URL;
		}
		return stylesheet;
	}

	// get the stylesheet for StandbyReceived
	private String getStyleSheetForStandbyReceivedFile(RunData data, GTPUser user,
			StandbyReceivedFile srFile)
	{
		String stylesheet = null;
		String tnxTypeCode = data.getParameters()
				.getString(TechnicalResourceProvider.TRANSACTION_TYPE_CODE);
		if (BusinessCodes.N002_NEW.equals(tnxTypeCode))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_SR_CREATE_URL;
		}
		else if (BusinessCodes.N002_INQUIRE.equals(tnxTypeCode))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_SR_MESSAGE_URL;
		}
		return stylesheet;
	}

	// get the stylesheet for Term Deposit
	private String getStyleSheetForTermDepositFile(RunData data, GTPUser user, TermDepositFile tdFile)
	{
		String stylesheet = null;
		String tnxTypeCode = data.getParameters()
				.getString(TechnicalResourceProvider.TRANSACTION_TYPE_CODE);
		if (BusinessCodes.N002_NEW.equals(tnxTypeCode))
		{
			if (BusinessCodes.N047_TREASURY_TERM_DEPOSIT.equals(tdFile.getSub_product_code().toString()))
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_TD_TRTD_CREATE_URL;
			}
			else
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_TD_CREATE_URL;
			}
		}
		// inquire
		if (BusinessCodes.N002_AMEND.equals(tnxTypeCode)
				|| BusinessCodes.N002_INQUIRE.equals(tnxTypeCode)||
				BusinessCodes.N002_CANCEL.equals(tnxTypeCode))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_TD_CREATE_URL;
		}
		return stylesheet;
	}

	private void initializeFinancingRequestFile(RunData data, GTPUser user, FinancingRequestFile tpFile)
			throws GTPException
	{
		tpFile.initializeListOfMainBanks(data);
		IntegerField field = (IntegerField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
		field.setValue(new Integer((user.getEntities(BusinessCodes.N001_TF).size())));
		field.setName(XML_ENTITIES_NODE);
		tpFile.getPresentationFields().addField(XML_ENTITIES_NODE, field);
	}

	/**
	 * FX Param Data Construction when the sub-product code is known
	 *
	 * @param data
	 * @param file
	 * @param subProductCode
	 * @throws GTPException
	 */
	protected void buildFXParamData(RunData data, TransactionProductFile file, String subProductCode)
			throws GTPException
	{
		List<String> subProducts = new ArrayList<String>();
		subProducts.add(subProductCode);
		buildSubProductFXParamData(data, file, subProducts);
	}

	/**
	 * FX Param Data Construction when sub-product code is not known
	 *
	 * @param data
	 * @param file
	 * @param subProductCode
	 * @throws GTPException
	 */
	protected void buildSubProductFXParamData(RunData data, TransactionProductFile file,
			List<String> subProductCodes) throws GTPException
	{
		StringBuilder fxBankParamXML = new StringBuilder();
		fxBankParamXML.append("<fx_bank_params>");
		for (String subProductCode : subProductCodes)
		{
			fxBankParamXML.append(
					Utils.getProductsFXBankParametersForMultiBank(
							data,
								file.getProduct_code().getValue(),
								subProductCode));
		}
		fxBankParamXML.append("</fx_bank_params>");
		XMLTextField bankFxfield = (XMLTextField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
		bankFxfield.setValue(Utils.cutXMLHeader(fxBankParamXML.toString()));
		bankFxfield.setName("banks_fx_rates");
		file.getPresentationFields().addField("banks_fx_rates", bankFxfield);
	}

	protected void defaultEntityForProduct(GTPUser user, FundTransferFile scratchFile,
			final String defaultedEntityValue) throws GTPException
	{
		// entity is defaulted .pickup the default entity
		Entity defaultedEntity = null;
		List<Entity> listOfEntities = user.getEntities(BusinessCodes.N001_FT);
		for (Iterator<Entity> iter = listOfEntities.iterator(); iter.hasNext();)
		{
			Entity tempentity = iter.next();
			if (defaultedEntityValue.equals(tempentity.getAbbv_name().getValue()))
			{
				defaultedEntity = tempentity;
				break;
			}
		}
		if (defaultedEntity != null)
		{
			// getEntity().setValue(defaultedEntity.getAbbv_name().getValue());
			GTPCompany gtpCompany = Utils.retrieveCompanyData(user.getCompanyId());
			Correspondent correspondent = new Correspondent(gtpCompany, defaultedEntity);
			scratchFile.setSender(correspondent);
		}
	}

	protected String getStyleSheetForBankerGuaranteeFile(RunData data, GTPUser user,
			BankerGuaranteeFile bgFile)
	{
		String stylesheet = null;
		String tnxTypeCode = data.getParameters()
				.getString(TechnicalResourceProvider.TRANSACTION_TYPE_CODE);
		String subTnxType = bgFile.getSub_tnx_type_code().getValue();
		// new
		if (BusinessCodes.N002_NEW.equals(tnxTypeCode))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_BG_CREATE_URL;
		}
		else if (BusinessCodes.N002_AMEND.equals(tnxTypeCode))
		{
			if (BusinessCodes.N003_AMEND_RELEASE.equals(subTnxType))
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_BG_RELEASE_URL;
			}
			else
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_BG_AMEND_URL;
			}
		}
		else if (BusinessCodes.N002_INQUIRE.equals(tnxTypeCode))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_BG_MESSAGE_URL;
		}
		return stylesheet;
	}

	// get the stylesheet for ExportCollectionFile
	protected String getStyleSheetForExportCollectionFile(RunData data, GTPUser user,
			ExportCollectionFile lcFile)
	{
		String stylesheet = null;
		String tnxTypeCode = data.getParameters()
				.getString(TechnicalResourceProvider.TRANSACTION_TYPE_CODE);
		if (BusinessCodes.N002_NEW.equals(tnxTypeCode))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_EC_CREATE_URL;
		}
		else if (BusinessCodes.N002_AMEND.equals(tnxTypeCode))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_EC_AMEND_URL;
		}
		else if (BusinessCodes.N002_INQUIRE.equals(tnxTypeCode))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_EC_MESSAGE_URL;
		}
		return stylesheet;
	}

	// get the stylesheet for ExportLetterOfCreditFile
	protected String getStyleSheetForExportLetterOfCreditFile(RunData data, GTPUser user,
			ExportLetterOfCreditFile elFile)
	{
		String stylesheet = null;
		String tnxTypeCode = data.getParameters()
				.getString(TechnicalResourceProvider.TRANSACTION_TYPE_CODE);
		// inquire
		if (BusinessCodes.N002_INQUIRE.equals(tnxTypeCode))
		{
			if (BusinessCodes.N003_TRANSFER
					.equals(elFile.getExportLetterOfCredit().getSub_tnx_type_code().getValue()))
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_EL_MESSAGE_TRANSFER_URL;
			}
			else if (BusinessCodes.N003_ASSIGNEE
					.equals(elFile.getExportLetterOfCredit().getSub_tnx_type_code().getValue()))
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_EL_MESSAGE_ASSIGNEE_URL;
			}
			else if (BusinessCodes.N003_REMITTANCE_LETTER_GENERATION
					.equals(elFile.getSub_tnx_type_code().getValue()))
			{
				elFile.getTnx_val_date().setValue(Utils.getUserDate(user.getTimeZone()));
				stylesheet = URLAliasesResourceProvider.STYLESHEET_EL_MESSAGE_REMITTANCE_URL;
			}
			else
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_EL_MESSAGE_URL;
			}
		}
		return stylesheet;
	}

	// get the stylesheet for fundTransferFile
	protected String getStyleSheetForFundTransferFile(RunData data, GTPUser user,
			FundTransferFile ftFile)
	{
		String option = data.getParameters().getString(TechnicalResourceProvider.OPTION_CODE, "");
		String subProductCode = ftFile.getSub_product_code().getValue();
		String mode = data.getParameters().getString(TechnicalResourceProvider.MODE_CODE, "");
		
		if (SCRATCH_CC.equals(option)
                || CC.equals(subProductCode))
        {
            return URLAliasesResourceProvider.STYLESHEET_FT_CRD_CREATE_URL;
        }
		if (BindingCodesResourceProvider.OPTION_TERMINATE.equals(mode)
				|| BindingCodesResourceProvider.OPTION_TERMINATE.equals(option))
		{
			return URLAliasesResourceProvider.STYLESHEET_TERMINATE_RECURRING_URL;
		}
		else if (BindingCodesResourceProvider.OPTION_SCRATCH_INT.equals(option)
				|| BusinessCodes.N047_INTERNAL_TRANSFER.equals(subProductCode))
		{
			return URLAliasesResourceProvider.STYLESHEET_FT_INT_CREATE_URL;
		}
		else if (BindingCodesResourceProvider.OPTION_SCRATCH_TPT.equals(option)
				|| BusinessCodes.N047_THIRD_PARTY_TRANSFER.equals(subProductCode))
		{
			return URLAliasesResourceProvider.STYLESHEET_FT_TPT_CREATE_URL;
		}
		else if (BindingCodesResourceProvider.OPTION_SCRATCH_DOM.equals(option)
				|| BusinessCodes.N047_DOMESTIC_TRANSFER.equals(subProductCode))
		{
			return URLAliasesResourceProvider.STYLESHEET_FT_DOM_CREATE_URL;
		}
		else if (BindingCodesResourceProvider.OPTION_SCRATCH_MUPS.equals(option)
				|| BusinessCodes.N047_INDIA_DOMESTIC_TRANSFER.equals(subProductCode))
		{
			return URLAliasesResourceProvider.STYLESHEET_FT_MUPS_CREATE_URL;
		}
		else if (BindingCodesResourceProvider.OPTION_SCRATCH_HVPS.equals(option) || BusinessCodes.N047_HVPS.equals(subProductCode))
		{
			return URLAliasesResourceProvider.STYLESHEET_FT_HVPS_CREATE_URL;
		} 
		else if (BindingCodesResourceProvider.OPTION_SCRATCH_HVXB.equals(option) || BusinessCodes.N047_HVXB.equals(subProductCode))
		{
				return URLAliasesResourceProvider.STYLESHEET_FT_HVXB_CREATE_URL;
		} 
		else if (BindingCodesResourceProvider.OPTION_SCRATCH_MEPS.equals(option)
				|| BusinessCodes.N047_SINGAPORE_DOMESTIC_TRANSFER.equals(subProductCode))
		{
			return URLAliasesResourceProvider.STYLESHEET_FT_MEPS_CREATE_URL;
		}
		else if (BindingCodesResourceProvider.OPTION_SCRATCH_RTGS.equals(option)
				|| BusinessCodes.N047_HK_RTGS.equals(subProductCode))
		{
			return URLAliasesResourceProvider.STYLESHEET_FT_RTGS_CREATE_URL;
		}else if (BusinessCodes.N047_MT101.equals(option)
				|| BusinessCodes.N047_MT101.equals(subProductCode)
					|| BusinessCodes.N047_FI202.equals(option)
					|| BusinessCodes.N047_FI202.equals(subProductCode)
					|| BusinessCodes.N047_FI103.equals(option)
					|| BusinessCodes.N047_FI103.equals(subProductCode)
					|| BusinessCodes.N047_MT103.equals(option)
					|| BusinessCodes.N047_MT103.equals(subProductCode))
		{
			return URLAliasesResourceProvider.STYLESHEET_RE_CREATE_URL;
		}
		else if (BindingCodesResourceProvider.OPTION_BILL_PAYMENT.equals(option)
				|| BindingCodesResourceProvider.OPTION_DDA.equals(option)
					|| BindingCodesResourceProvider.OPTION_BILL_SERVICE.equals(option)
					|| BusinessCodes.N047_BILLP.equals(subProductCode)
					|| BusinessCodes.N047_BILLS.equals(subProductCode))
		{
			if (BusinessCodes.N002_AMEND.equals(ftFile.getTnx_type_code().getValue()))
			{
				return URLAliasesResourceProvider.STYLESHEET_DDA_UPDATE_URL;
			}
			return URLAliasesResourceProvider.STYLESHEET_BP_DDA_CREATE_URL;
		}
		else if (BindingCodesResourceProvider.OPTION_PICO.equals(option)
				|| BindingCodesResourceProvider.OPTION_PIDD.equals(option)
					|| BusinessCodes.N047_PICO.equals(subProductCode)
					|| BusinessCodes.N047_PIDD.equals(subProductCode))
		{
			return URLAliasesResourceProvider.STYLESHEET_FT_PI_CREATE_URL;
		}
		else if (BindingCodesResourceProvider.OPTION_SCRATCH_TINT.equals(option)
				|| BusinessCodes.N047_TRADE_INTERNAL_TRANSFER.equals(subProductCode))
		{
			return URLAliasesResourceProvider.STYLESHEET_FT_TINT_CREATE_URL;
		}
		else if (BindingCodesResourceProvider.OPTION_SCRATCH_TTPT.equals(option)
				|| BusinessCodes.N047_TRADE_OUTGOING_TRANSFER.equals(subProductCode))
		{
			return URLAliasesResourceProvider.STYLESHEET_FT_TTPT_CREATE_URL;
		}
		else if (BusinessCodes.N089_COLLECTION.equals(subProductCode))
		{
			return URLAliasesResourceProvider.STYLESHEET_FT_COLLECTION_CREATE_URL;
		}
		else if (BindingCodesResourceProvider.OPTION_SCRATCH_TRINT.equals(option)
				|| BusinessCodes.N047_TREASURY_TRANSFER_INTERNAL.equals(subProductCode))
		{
			return URLAliasesResourceProvider.STYLESHEET_FT_TRINT_CREATE_URL;
		}
		else if (BindingCodesResourceProvider.OPTION_SCRATCH_TRTPT.equals(option)
				|| BusinessCodes.N047_TREASURY_PAYMENT_EXTERNAL.equals(subProductCode))
		{
			return URLAliasesResourceProvider.STYLESHEET_FT_TRTPT_CREATE_URL;
		}
		else if (BindingCodesResourceProvider.OPTION_SCRATCH_BANKB.equals(option)
				|| BusinessCodes.N047_BANKB.equals(subProductCode))
		{
			return URLAliasesResourceProvider.STYLESHEET_FT_BANKB_CREATE_URL;
		}
		else if (BUY_MF.equals(option))
		{
	        	return URLAliasesResourceProvider.STYLESHEET_FT_MF_CREATE_URL;
				
		}
        else if (SELL_MF.equals(option))
		{
				
					return URLAliasesResourceProvider.STYLESHEET_FT_MF_SELL_CREATE_URL;			
			
		} 
		StringBuilder styleSheet = new StringBuilder();
		if (subProductCode != null)
		{
			styleSheet = styleSheet.append("STYLESHEET_FT_")
					.append(subProductCode)
					.append("_CREATE_URL");
		}
		else
		{
			styleSheet = styleSheet.append("STYLESHEET_FT_CREATE_URL");
		}
		return URLAliasesResourceProvider.getURLFromCode(styleSheet.toString());
	}

	// get the stylesheet for GuaranteeReceivedFile
	protected String getStyleSheetForGuaranteeReceivedFile(RunData data, GTPUser user,
			GuaranteeReceivedFile brFile)
	{
		String stylesheet = null;
		String tnxTypeCode = data.getParameters()
				.getString(TechnicalResourceProvider.TRANSACTION_TYPE_CODE);
		if (BusinessCodes.N002_NEW.equals(tnxTypeCode))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_BR_CREATE_URL;
		}
		else if (BusinessCodes.N002_INQUIRE.equals(tnxTypeCode))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_BR_MESSAGE_CLAIM_URL;
		}
		return stylesheet;
	}

	// get the stylesheet for Invoice
	protected String getStyleSheetForInvoiceFile(RunData data, GTPUser user, InvoiceFile inFile)
			throws GTPException
	{
		String stylesheet = null;
		String tnxTypeCode = inFile.getTnx_type_code().getValue();
		String subTnxTypeCode = inFile.getSub_tnx_type_code().getValue();
		String option = data.getParameters().getString(TechnicalResourceProvider.OPTION_CODE);
		String mode = data.getParameters().getString(TechnicalResourceProvider.MODE_CODE);
		String subProductCode = inFile.getSub_product_code().getValue();
		if (BusinessCodes.N002_NEW.equals(tnxTypeCode))
		{
			if (BindingCodesResourceProvider.OPTION_UPLOAD.equals(option))
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_IN_UPLOAD_URL;
			}
			else if (BindingCodesResourceProvider.OPTION_UPLOAD_SIMPLE.equals(option))
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_IN_UPLOAD_SIMPLIFIED_URL;
			}
			else if (BindingCodesResourceProvider.OPTION_ISO_SCRATCH.equals(option)
					|| BusinessCodes.N047_ISO_INVOICE.equals(subProductCode))
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_IN_CREATE_URL;
			}
			else if (BindingCodesResourceProvider.OPTION_SIMPLE_SCRATCH.equals(option)
					|| BusinessCodes.N047_SIMPLIFIED_INVOICE.equals(subProductCode))
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_IN_CREATE_SIMPLIFIED_URL;
			}
		}
		else if (BusinessCodes.N002_AMEND.equals(tnxTypeCode))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_IN_AMEND_URL;
		}
		else if (BusinessCodes.N002_PRESENT.equals(tnxTypeCode))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_IN_PRESENT_URL;
		}
		else if (BusinessCodes.N002_INQUIRE.equals(tnxTypeCode))
		{
			if ((mode != null) && mode.equals(BindingCodesResourceProvider.MODE_DISCREPANT))
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_IN_MESSAGE_DISCREPANT_URL;
			}
			if (BindingCodesResourceProvider.OPTION_IN_FINANCE_REQUEST.equals(option))
			{
				inFile.getSub_tnx_type_code().setValue(BusinessCodes.N003_FINANCE_REQ);
				inFile.getProd_stat_code().setValue(BusinessCodes.N005_FINANCING_REQ);
			}
			else if (BindingCodesResourceProvider.OPTION_IN_FINANCE_REPAYMENT_REQUEST.equals(option)
					&& (BusinessCodes.N005_ACCEPTED
							.equals(inFile.getBaseLine().getProd_stat_code().getValue())
							|| BusinessCodes.N005_FINANCING_REPAY_ACCEPTED
									.equals(inFile.getBaseLine().getProd_stat_code().getValue())
								|| BusinessCodes.N005_FINANCING_REPAY_REJECTED
								.equals(inFile.getBaseLine().getProd_stat_code().getValue())
								|| BusinessCodes.N005_INVOICE_PART_SETTLED_CREDIT_NOTES
								.equals(inFile.getBaseLine().getProd_stat_code().getValue())
								|| BusinessCodes.N005_INVOICE_SETTLED_CREDIT_NOTES
									.equals(inFile.getBaseLine().getProd_stat_code().getValue())
									|| BusinessCodes.N005_UNLINK_FROM_CN
									.equals(inFile.getBaseLine().getProd_stat_code().getValue())))
			{
				Utils.buildFinanceRepaymentOptions(
						data,
							inFile,
							CodeData.WILDCARD,
							Parameters.FSCM_FIN_REP_OPTIONS);
				inFile.getSub_tnx_type_code().setValue(BusinessCodes.N003_FINANCE_REPAY_REQ);
				inFile.getProd_stat_code().setValue(BusinessCodes.N005_FINANCING_REPAY);
				stylesheet = URLAliasesResourceProvider.STYLESHEET_IN_FINANCE_REPAYMENT_URL;
			}
			else if (BusinessCodes.N003_FINANCE_REPAY_REQ.equals(subTnxTypeCode))
			{
				try
				{
					Utils.buildFinanceRepaymentOptions(
							data,
								inFile,
								CodeData.WILDCARD,
								Parameters.FSCM_FIN_REP_OPTIONS);
				}
				catch (GTPException e)
				{
					LOG.error("Unable to buildFinanceRepaymentOptions ", e);
				}
				stylesheet = URLAliasesResourceProvider.STYLESHEET_IN_FINANCE_REPAYMENT_URL;
			}
			else
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_IN_MESSAGE_URL;
			}
		}
		else if (BusinessCodes.N002_FINANCE.equals(tnxTypeCode))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_REQUEST_FINANCING_IN_URL;
		}
		return stylesheet;
	}

	// get the stylesheet for Invoice get the stylesheet for LetterOfCreditFile
	protected String getStyleSheetForLetterOfCreditFile(RunData data, GTPUser user,
			LetterOfCreditFile lcFile)
	{
		String option = data.getParameters().getString(TechnicalResourceProvider.OPTION_CODE);
		String mode = data.getParameters().getString(TechnicalResourceProvider.MODE_CODE);
		String stylesheet = URLAliasesResourceProvider.STYLESHEET_LC_LCSTD_CREATE_URL;
		String tnxTypeCode = data.getParameters()
				.getString(TechnicalResourceProvider.TRANSACTION_TYPE_CODE);
		Map dic = new HashMap();
		if (BusinessCodes.N002_NEW.equals(tnxTypeCode))
		{
			// Free format
			if (BusinessCodes.N003_NEW_FREE_FORMAT
					.equals(lcFile.getLetterOfCredit().getSub_tnx_type_code().getValue())
					|| BusinessCodes.N030_FREE_FORMAT
							.equals(lcFile.getLetterOfCredit().getLc_type().getValue())
						|| BindingCodesResourceProvider.OPTION_SCRATCH_FREEFORMAT.equals(option))
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_LC_LCSTD_FREEFORMAT_URL;
			}
			else if (BusinessCodes.N003_NEW_UPLOAD
					.equals(lcFile.getLetterOfCredit().getSub_tnx_type_code().getValue())
					|| BusinessCodes.N030_UPLOAD
							.equals(lcFile.getLetterOfCredit().getLc_type().getValue())
						|| BindingCodesResourceProvider.OPTION_SCRATCH_UPLOAD.equals(option))
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_LC_LCSTD_UPLOAD_URL;
			}
			else // standard
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_LC_LCSTD_CREATE_URL;
			}
		}
		else if (BusinessCodes.N002_AMEND.equals(tnxTypeCode))
		{
			// For SWIFT specific enhancements 2018 onwards use different stylesheet
			// STYLESHEET_LC_LCSTD_SWIFT_AMEND_URL
			if (DefaultResourceProvider.isSwift2018Enabled())
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_LC_LCSTD_SWIFT_AMEND_URL;
			}
			else
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_LC_LCSTD_AMEND_URL;
			}
		}
		else if (BusinessCodes.N002_INQUIRE.equals(tnxTypeCode))
		{
			try
			{
				// Checking if MT798 is Enable
				boolean isMT798Enable = false;
				String MT798 = null;
				String bankAbbvName = lcFile.getIssuing_bank().getAbbv_name().toString();
				String companyID = String.valueOf(user.getCompanyId());
				isMT798Enable = Utils.isMT798Enable(
						companyID,
							bankAbbvName,
							lcFile.getProduct_code().getValue(),
							lcFile.getSub_product_code().toString());
				if (isMT798Enable)
				{
					MT798 = BusinessCodes.N034_YES;
				}
				else
				{
					MT798 = BusinessCodes.N034_NO;
				}
				StringField field1 = (StringField) BulkFieldFactory
						.newAdditionalField(BulkFieldFactory.TYPE_STRING);
				field1.setValue(MT798);
				field1.setName("is_MT798");
				lcFile.getPresentationFields().addField("is_MT798", field1);
				// discrepant
				if (BindingCodesResourceProvider.MODE_DISCREPANT.equals(mode)
						|| ((BusinessCodes.N003_DISCREPANT_ACK.equals(
										lcFile.getLetterOfCredit().getSub_tnx_type_code().getValue())
										|| BusinessCodes.N003_DISCREPANT_NACK.equals(
												lcFile.getLetterOfCredit()
														.getSub_tnx_type_code()
														.getValue()))))
				{
					stylesheet = URLAliasesResourceProvider.STYLESHEET_LC_LCSTD_MESSAGE_DISCREPANT_URL;
				}
				else if (BindingCodesResourceProvider.MODE_CLEAN.equals(mode))
				{
					stylesheet = URLAliasesResourceProvider.STYLESHEET_LC_LCSTD_MESSAGE_CLEAN_URL;
					dic.put("product-code", BusinessCodes.N001_LC);
				}
				else // free message
				{
					stylesheet = URLAliasesResourceProvider.STYLESHEET_LC_LCSTD_MESSAGE_URL;
				}
			}
			catch (GTPException e)
			{
				LOG.error("Error while retrieving the Action Required Request", e);
			}
		}
		return stylesheet;
	}

	// get the stylesheet for secureemailfile
	protected String getStyleSheetForSecureEmailFile(RunData data, GTPUser user, SecureEmailFile seFile)
	{
		String optionOrSubProductCode = data.getParameters()
				.getString(TechnicalResourceProvider.OPTION_CODE);
		String subProductCode = seFile.getSub_product_code().getValue();
		String stylesheet = URLAliasesResourceProvider.STYLESHEET_SE_CREATE_URL;
		
		if (UPLOAD_TEMPLATE_MAINTAIN_BK.equals(optionOrSubProductCode)) {
			stylesheet = URLAliasesResourceProvider.STYLESHEET_BK_UPLOAD_TEMPLATE_URL;
		} else if (SEFI.equals(optionOrSubProductCode)) {
			stylesheet = URLAliasesResourceProvider.STYLESHEET_SE_FI_URL;
		} else if (REGISTER_MF.equals(optionOrSubProductCode)) {
			stylesheet = URLAliasesResourceProvider.STYLESHEET_SE_MFREG_CREATE_URL;

		}
		else if (BindingCodesResourceProvider.OPTION_SE_CHEQUE.equals(optionOrSubProductCode))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_SE_CREATE_URL;
		}
		else if (BindingCodesResourceProvider.OPTION_SE_DEPOSIT.equals(optionOrSubProductCode))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_SE_CREATE_URL;
		}
		else if (BindingCodesResourceProvider.OPTION_COCQS.equals(optionOrSubProductCode)
				|| BindingCodesResourceProvider.OPTION_CQBKR.equals(optionOrSubProductCode)
					|| BindingCodesResourceProvider.OPTION_CQBKR.equals(subProductCode)
					|| BindingCodesResourceProvider.OPTION_COCQS.equals(subProductCode))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_SE_CHEQUESERVICES_CREATE_URL;
		}
		else if (BusinessCodes.N047_ULOAD.equals(optionOrSubProductCode)
				|| BusinessCodes.N047_ULOAD.equals(subProductCode))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_SE_FILE_UPLOAD_URL;
		}
		else if (StringUtils.isNotBlank(subProductCode) && subProductCode.equals(BusinessCodes.N047_DT))
		{
			stylesheet = URLAliasesResourceProvider.STYLESHEET_SE_DT_DETAILS_URL;
		}
		return stylesheet;
	}

	// get the stylesheet for StandbyIssuedFile
	protected String getStyleSheetForStandbyIssuedFile(RunData data, GTPUser user,
			StandbyIssuedFile siFile)
	{
		String stylesheet = null;
		String tnxTypeCode = data.getParameters()
				.getString(TechnicalResourceProvider.TRANSACTION_TYPE_CODE);
		// New
		if (BusinessCodes.N002_NEW.equals(tnxTypeCode))
		{
			if (BusinessCodes.N003_NEW_FREE_FORMAT
					.equals(siFile.getLetterOfCredit().getSub_tnx_type_code().getValue())
					|| BusinessCodes.N030_FREE_FORMAT
							.equals(siFile.getLetterOfCredit().getLc_type().getValue()))
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_SI_FREEFORMAT_URL;
			}
			else // standard
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_SI_CREATE_URL;
			}
		}
		else if (BusinessCodes.N002_AMEND.equals(tnxTypeCode))
		{
			if (BusinessCodes.N003_AMEND_RELEASE.equals(siFile.getSub_tnx_type_code().getValue()))
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_SI_RELEASE_URL;
			}
			else
			{
				// For SWIFT specific enhancements 2018 onwards use different stylesheet
				// STYLESHEET_LC_LCSTD_SWIFT_AMEND_URL
				if (DefaultResourceProvider.isSwift2018Enabled())
				{
					stylesheet = URLAliasesResourceProvider.STYLESHEET_SI_SWIFT_AMEND_URL;
				}
				else
				{
					stylesheet = URLAliasesResourceProvider.STYLESHEET_SI_AMEND_URL;
				}
			}
		}
		else if (BusinessCodes.N002_INQUIRE.equals(tnxTypeCode))
		{
			try
			{
				if (siFile.getActionRequiredRequest(BusinessCodes.N042_DISCREPANCY_RESPONSE) != null)
				{
					stylesheet = URLAliasesResourceProvider.STYLESHEET_SI_MESSAGE_DISCREPANT_URL;
				}
				else // message (action required but discrepancy or simple free format message)
				{
					stylesheet = URLAliasesResourceProvider.STYLESHEET_SI_MESSAGE_URL;
				}
			}
			catch (GTPException e)
			{
				LOG.error("Error while retrieving the Action Required Request", e);
			}
		}
		return stylesheet;
	}

	// Method for intializing BankerGuaranteeFile
	protected void initializeBankerGuaranteeFile(RunData data, GTPUser user, BankerGuaranteeFile bgFile)
			throws GTPException
	{
		bgFile.initializeListOfMainBanks(data);
		IntegerField field = (IntegerField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
		field.setValue(new Integer((user.getEntities(BusinessCodes.N001_BG).size())));
		field.setName(XML_ENTITIES_NODE);
		bgFile.getPresentationFields().addField(XML_ENTITIES_NODE, field);
		if (BusinessCodes.N002_AMEND
				.equals(bgFile.getBankerGuarantee().getTnx_type_code().getStringValue()))
		{
			// retrieve previous accepted transaction to compare values
			BankerGuaranteeFile previousFile = new BankerGuaranteeFile();
			String previousTnxId = bgFile.previousAcceptedTnx();
			// retrieve values from previous file
			previousFile.retrieveFileFromTnx(bgFile.getRef_id().getStringValue(), previousTnxId);
			XMLTextField yfield = (XMLTextField) BulkFieldFactory
					.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
			yfield.setValue(
					Utils.cutXMLHeader(previousFile.toXML(((GTPUser) data.getUser()).getLanguage())));
			yfield.setName("org_previous_file");
			bgFile.getPresentationFields().addField("org_previous_file", yfield);
			// amend amount
			if ((BusinessCodes.N003_AMEND_INC).equals(bgFile.getSub_tnx_type_code().getValue()))
			{
				AmountField incAmount = new AmountField("bg_cur_code");
				incAmount
						.setValue(bgFile.getAmt().getValue().subtract(previousFile.getAmt().getValue()));
				// Declare the increase amount only when not equal to zero
				if (incAmount.getValue().compareTo(BigDecimal.ZERO) != 0)
				{
					bgFile.getPresentationFields().addField("inc_amt", incAmount);
				}
			}
			else if ((BusinessCodes.N003_AMEND_DEC).equals(bgFile.getSub_tnx_type_code().getValue()))
			{
				AmountField decAmount = new AmountField("bg_cur_code");
				decAmount
						.setValue(previousFile.getAmt().getValue().subtract(bgFile.getAmt().getValue()));
				// Declare the decrease amount only when not equal to zero
				if (decAmount.getValue().compareTo(BigDecimal.ZERO) != 0)
				{
					bgFile.getPresentationFields().addField("dec_amt", decAmount);
				}
			}
			// Add communication channel (MT798 or not)
			XMLTextField field1 = (XMLTextField) BulkFieldFactory
					.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
			field1.setValue(Utils.buildXMLforMainBankParameters(bgFile).toString());
			field1.setName("main_bank");
			bgFile.getPresentationFields().addField("main_bank", field1);
		}
	}

	/**
	 * Intialize beneficiary advice details
	 *
	 * @param data
	 * @param user
	 * @param ftFile
	 * @param subProductCode
	 * @param ft_type
	 * @throws CompanyNotFoundException
	 * @throws GTPException
	 * @throws JSONException
	 */
	protected void initializeBeneficiaryAdviceDetails(RunData data, GTPUser user,
			FundTransferFile ftFile) throws CompanyNotFoundException, GTPException
	{
		String mode = data.getParameters().getString(TechnicalResourceProvider.MODE_CODE);
		String subProductCode = ftFile.getSub_product_code().getValue();
		String ft_type = ftFile.getFundTransfer().getFt_type().getValue();
		String product = BusinessCodes.N001_FT;
		// Beneficiary Advice Section
		if (GTPSecurityCheck.hasPermission(
				((GTPRunData) data).getUserAcl(),
					PermissionsResourceProvider.FT_BENEFICIARY_ADVICE_ACCESS,
					user.getEntities())
				&& (BusinessCodes.N029_TRANSFER.equals(ft_type)
						|| BusinessCodes.N029_PAYMENT.equals(ft_type)
							|| BusinessCodes.N029_REMITTANCE.equals(ft_type)
							|| BusinessCodes.N029_PAPER_INSTRUMENTS.equals(ft_type)))
		{
			XMLTextField fieldBeneficiaryAdvice = (XMLTextField) BulkFieldFactory
					.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
			try
			{
				fieldBeneficiaryAdvice.setValue(
						BeneficiaryAdvices
								.getBeneficiaryAdviceXML(user.getCompany(), product, subProductCode));
			}
			catch (JSONException e)
			{
				throw new GTPException("Error while retrieving beneadvice template XML", e);
			}
			fieldBeneficiaryAdvice.setName("beneficiary_advice");
			ftFile.getPresentationFields().addField("beneficiary_advice", fieldBeneficiaryAdvice);
			StringField beneAdvTableFormat = (StringField) ftFile.getFundTransfer()
					.getObjectData()
					.getField("bene_adv_table_format");
			if (beneAdvTableFormat != null)
			{
				ftFile.getFundTransfer()
						.getObjectData()
						.addField(
								"bene_adv_table_format",
									new StringField(BeneficiaryAdvices
											.normalizeBackSlash(beneAdvTableFormat.getStringValue())));
				if (BindingCodesResourceProvider.MODE_UNSIGNED.equals(mode))
				{
					ftFile.getFundTransfer()
							.getObjectData()
							.addField(
									"bene_adv_table_format_view",
										new StringField(beneAdvTableFormat.getStringValue()));
				}
			}
		}
	}

	/**
	 * The method initializes the values required for credit note file.
	 *
	 * @param data
	 * @param user
	 * @param cnFile
	 * @throws GTPException
	 */
	protected void initializeCreditNoteFile(RunData data, GTPUser user, CreditNoteFile cnFile)
			throws GTPException
	{
		// Set list of issuing banks
		cnFile.initializeListOfMainBanks(data);
		// put entity parameters
		IntegerField field = (IntegerField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
		field.setValue(new Integer((user.getEntities(BusinessCodes.N001_CN).size())));
		field.setName(XML_ENTITIES_NODE);
		cnFile.getPresentationFields().addField(XML_ENTITIES_NODE, field);
	}

	// Method for intializing ExportCollectionFile
	protected void initializeExportCollectionFile(RunData data, GTPUser user,
			ExportCollectionFile ecFile) throws GTPException
	{
		ecFile.initializeListOfMainBanks(data);
		IntegerField field = (IntegerField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
		field.setValue(new Integer((user.getEntities(BusinessCodes.N001_EC).size())));
		field.setName(XML_ENTITIES_NODE);
		ecFile.getPresentationFields().addField(XML_ENTITIES_NODE, field);
		Utils.buildCodeDataFields(
				data,
					ecFile,
					BusinessCodes.N001_EC,
					Parameters.TENOR_DAYS_TYPE,
					"tenor_days_type",
					"tenor_days_code",
					"tenor_days_desc",
					"tenor_days_types");
		Utils.buildCodeDataFields(
				data,
					ecFile,
					BusinessCodes.N001_EC,
					Parameters.TENOR_DAYS_TYPE_SIGHT,
					"tenor_days_type_sight",
					"tenor_days_code",
					"tenor_days_desc",
					"tenor_days_types_sight");
		Utils.buildCodeDataFields(
				data,
					ecFile,
					BusinessCodes.N001_EC,
					Parameters.TENOR_PERIOD_DETAILS,
					"tenor_period_detail",
					"tenor_period_code",
					"tenor_period_desc",
					"tenor_period_details");
		if (BusinessCodes.N002_AMEND
				.equals(ecFile.getExportCollection().getTnx_type_code().getStringValue()))
		{
			// retrieve previous accepted transaction to compare values
			ExportCollectionFile previousFile = new ExportCollectionFile();
			String previousTnxId = ecFile.previousAcceptedTnx();
			// retrieve values from previous file
			previousFile.retrieveFileFromTnx(ecFile.getRef_id().getStringValue(), previousTnxId);
			XMLTextField yfield = (XMLTextField) BulkFieldFactory
					.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
			yfield.setValue(
					Utils.cutXMLHeader(previousFile.toXML(((GTPUser) data.getUser()).getLanguage())));
			yfield.setName("org_previous_file");
			ecFile.getPresentationFields().addField("org_previous_file", yfield);
			// amend amount
			if ((BusinessCodes.N003_AMEND_INC).equals(ecFile.getSub_tnx_type_code().getValue()))
			{
				AmountField incAmount = new AmountField("ec_cur_code");
				incAmount
						.setValue(ecFile.getAmt().getValue().subtract(previousFile.getAmt().getValue()));
				// Declare the increase amount only when not equal to zero
				if (incAmount.getValue().compareTo(BigDecimal.ZERO) != 0)
				{
					ecFile.getPresentationFields().addField("inc_amt", incAmount);
				}
			}
			else if ((BusinessCodes.N003_AMEND_DEC).equals(ecFile.getSub_tnx_type_code().getValue()))
			{
				AmountField decAmount = new AmountField("ec_cur_code");
				decAmount
						.setValue(previousFile.getAmt().getValue().subtract(ecFile.getAmt().getValue()));
				// Declare the decrease amount only when not equal to zero
				if (decAmount.getValue().compareTo(BigDecimal.ZERO) != 0)
				{
					ecFile.getPresentationFields().addField("dec_amt", decAmount);
				}
			}
			// Add communication channel (MT798 or not)
			XMLTextField field1 = (XMLTextField) BulkFieldFactory
					.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
			field1.setValue(Utils.buildXMLforMainBankParameters(ecFile).toString());
			field1.setName("main_bank");
			ecFile.getPresentationFields().addField("main_bank", field1);
		}
	}

	// Method for intializing ExportLetterOfCreditFile
	protected void initializeExportLetterOfCreditFile(RunData data, GTPUser user,
			ExportLetterOfCreditFile elFile) throws GTPException
	{
		elFile.initializeListOfMainBanks(data);
		IntegerField field = (IntegerField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
		field.setValue(new Integer((user.getEntities(BusinessCodes.N001_EL).size())));
		field.setName(XML_ENTITIES_NODE);
		elFile.getPresentationFields().addField(XML_ENTITIES_NODE, field);
		elFile.addMT798EnabledField();
	}

	// Method for intializing fundtransfer file
	protected void initializeFundTransferFile(RunData data, GTPUser user, FundTransferFile ftFile)
			throws GTPException
	{
		String option = data.getParameters().getString(TechnicalResourceProvider.OPTION_CODE, "");
		String subProductCode = ftFile.getSub_product_code().getValue();
		String applicantRef = "";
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
		else if (BusinessCodes.N047_BILLS.equals(subProductCode)
				|| BindingCodesResourceProvider.OPTION_BILL_SERVICE.equals(option))
		{
			if (StringUtils.isEmpty(ftFile.getFundTransfer().getSub_product_code().getValue()))
			{
				ftFile.getFundTransfer().getFt_type().setValue(BusinessCodes.N029_BILL_PAYMENT);
				ftFile.getFundTransfer().getSub_product_code().setValue(BusinessCodes.N047_BILLS);
			}
			String master_payee_id = data.getParameters()
					.getString(TechnicalResourceProvider.FEATURE_ID);
			if (StringUtils.isEmpty(master_payee_id))
			{
				master_payee_id = ftFile.getFundTransfer()
						.getObjectData()
						.getField("master_payee_id")
						.toString();
			}
			CustomerPayeeUtil.setPayeeDetails(ftFile, master_payee_id, user.getLanguage());
			final String defaultedEntityValue = ftFile.getEntity().getValue();
			if (!StringUtils.isEmpty(defaultedEntityValue))
			{
				applicantRef = ftFile.getFundTransfer().getApplicant_reference().getValue();
				defaultEntityForProduct(user, ftFile, defaultedEntityValue);
				if (null != applicantRef)
				{
					ftFile.getFundTransfer().getApplicant_reference().setValue(applicantRef);
				}
			}
		}
		else if (BusinessCodes.N047_BILLP.equals(subProductCode)
				|| BusinessCodes.N047_DDA.equals(subProductCode)
					|| BindingCodesResourceProvider.OPTION_BILL_PAYMENT.equals(option)
					|| BindingCodesResourceProvider.OPTION_DDA.equals(option))
		{
			if (StringUtils.isEmpty(ftFile.getFundTransfer().getSub_product_code().getValue()))
			{
				if (BindingCodesResourceProvider.OPTION_BILL_PAYMENT.equals(option))
				{
					ftFile.getFundTransfer().getFt_type().setValue(BusinessCodes.N029_BILL_PAYMENT);
					ftFile.getFundTransfer().getSub_product_code().setValue(BusinessCodes.N047_BILLP);
				}
				else if (BindingCodesResourceProvider.OPTION_DDA.equals(option))
				{
					ftFile.getFundTransfer()
							.getFt_type()
							.setValue(BusinessCodes.N029_DIRECT_DEBIT_AUTHORISATION);
					ftFile.getFundTransfer().getSub_product_code().setValue(BusinessCodes.N047_DDA);
					subProductCode = BusinessCodes.N047_DDA;
				}
			}
			String customer_payee_id = data.getParameters()
					.getString(TechnicalResourceProvider.FEATURE_ID);
			if (StringUtils.isEmpty(customer_payee_id))
			{
				customer_payee_id = ftFile.getFundTransfer()
						.getObjectData()
						.getField("customer_payee_id")
						.toString();
			}
			CustomerPayeeUtil.setPayeeRegistrationDetails(ftFile, customer_payee_id, user.getLanguage());
			final String defaultedEntityValue = ftFile.getEntity().getValue();
			if (!StringUtils.isEmpty(defaultedEntityValue))
			{
				applicantRef = ftFile.getFundTransfer().getApplicant_reference().getValue();
				defaultEntityForProduct(user, ftFile, defaultedEntityValue);
				if (null != applicantRef)
				{
					ftFile.getFundTransfer().getApplicant_reference().setValue(applicantRef);
				}
			}
		}
		else if (BindingCodesResourceProvider.OPTION_SCRATCH_TPT.equals(option))
		{
			ftFile.getFundTransfer().getFt_type().setValue(BusinessCodes.N029_TRANSFER);
			subProductCode = BusinessCodes.N047_THIRD_PARTY_TRANSFER;
			if (StringUtils.isEmpty(ftFile.getFundTransfer().getSub_product_code().getValue()))
			{
				ftFile.getFundTransfer()
						.getSub_product_code()
						.setValue(BusinessCodes.N047_THIRD_PARTY_TRANSFER);
			}
		}
		else if (BindingCodesResourceProvider.OPTION_SCRATCH_INT.equals(option))
		{
			ftFile.getFundTransfer().getFt_type().setValue(BusinessCodes.N029_TRANSFER);
			subProductCode = BusinessCodes.N047_INTERNAL_TRANSFER;
			if (StringUtils.isEmpty(ftFile.getFundTransfer().getSub_product_code().getValue()))
			{
				ftFile.getFundTransfer()
						.getSub_product_code()
						.setValue(BusinessCodes.N047_INTERNAL_TRANSFER);
			}
		}
		else if (BindingCodesResourceProvider.OPTION_SCRATCH_DOM.equals(option))
		{
			ftFile.getFundTransfer().getFt_type().setValue(BusinessCodes.N029_PAYMENT);
			subProductCode = BusinessCodes.N047_DOMESTIC_TRANSFER;
			if (StringUtils.isEmpty(ftFile.getFundTransfer().getSub_product_code().getValue()))
			{
				ftFile.getFundTransfer()
						.getSub_product_code()
						.setValue(BusinessCodes.N047_DOMESTIC_TRANSFER);
			}
		}
		else if (BindingCodesResourceProvider.OPTION_SCRATCH_MUPS.equals(option))
		{
			ftFile.getFundTransfer().getFt_type().setValue(BusinessCodes.N029_PAYMENT);
			subProductCode = BusinessCodes.N117_MUPS;
			if (StringUtils.isEmpty(ftFile.getFundTransfer().getSub_product_code().getValue()))
			{
				ftFile.getFundTransfer()
						.getSub_product_code()
						.setValue(BusinessCodes.N117_MUPS);
			}
		}else if (BindingCodesResourceProvider.OPTION_SCRATCH_MEPS.equals(option))
		{
			ftFile.getFundTransfer().getFt_type().setValue(BusinessCodes.N029_PAYMENT);
			subProductCode = BusinessCodes.N117_MEPS;
			if (StringUtils.isEmpty(ftFile.getFundTransfer().getSub_product_code().getValue()))
			{
				ftFile.getFundTransfer()
						.getSub_product_code()
						.setValue(BusinessCodes.N117_MEPS);
			}
		}
		else if (BindingCodesResourceProvider.OPTION_SCRATCH_RTGS.equals(option))
		{
			ftFile.getFundTransfer().getFt_type().setValue(BusinessCodes.N029_PAYMENT);
			subProductCode = BusinessCodes.N117_RTGS;
			if (StringUtils.isEmpty(ftFile.getFundTransfer().getSub_product_code().getValue()))
			{
				ftFile.getFundTransfer()
						.getSub_product_code()
						.setValue(BusinessCodes.N117_RTGS);
			}
		}
		else if (BindingCodesResourceProvider.OPTION_SCRATCH_HVPS.equals(option) 
					|| BusinessCodes.N047_HVPS.equals(subProductCode))
		{
			ftFile.getFundTransfer().getFt_type().setValue(BusinessCodes.N029_PAYMENT);
			ftFile.getFundTransfer().getSub_product_code().setValue(BusinessCodes.N047_HVPS);
			subProductCode = BusinessCodes.N117_HVPS;
			Utils.buildCnapsBusinessType(ftFile, subProductCode);
			Utils.buildCnapsBusinessDetailType(ftFile, subProductCode);
			Utils.setCnapsDefaultAccount(user, ftFile, "FT:HVPS");
		}
		else if (BindingCodesResourceProvider.OPTION_SCRATCH_HVXB.equals(option) || BusinessCodes.N047_HVXB.equals(subProductCode))
		{
			ftFile.getFundTransfer().getFt_type().setValue(BusinessCodes.N029_PAYMENT);
			ftFile.getFundTransfer().getSub_product_code().setValue(BusinessCodes.N047_HVXB);
			subProductCode = BusinessCodes.N117_HVXB;
			
			if (BindingCodesResourceProvider.OPTION_SCRATCH_HVXB.equals(option)) {
				Utils.setObjectValue(ftFile, "charge_option", "OUR");
			}
			Utils.buildCnapsBusinessType(ftFile, subProductCode);
			Utils.buildCnapsBusinessDetailType(ftFile, subProductCode);
			Utils.setCnapsDefaultAccount(user, ftFile, "FT:HVXB");
		}
		else if (BusinessCodes.N047_MT101.equals(option)
				|| BusinessCodes.N047_FI202.equals(option)
					|| BusinessCodes.N047_FI103.equals(option)
					|| BusinessCodes.N047_MT103.equals(option))
		{
			ftFile.getFundTransfer().getFt_type().setValue(BusinessCodes.N029_REMITTANCE);
			ftFile.getFundTransfer().getSub_product_code().setValue(option);
			subProductCode = option;
		}
		else if (BindingCodesResourceProvider.OPTION_PICO.equals(option)
				|| BusinessCodes.N047_PICO.equals(subProductCode))
		{
			ftFile.getFundTransfer().getFt_type().setValue(BusinessCodes.N029_PAPER_INSTRUMENTS);
			ftFile.getFundTransfer().getSub_product_code().setValue(BusinessCodes.N047_PICO);
			subProductCode = BusinessCodes.N047_PICO;
			// build the Delivery mode based on the param data
			FundTransferUtils.buildDeliveryModesForPI(ftFile);
			if (!GTPSecurity.isGroupCustomer(user))
			{
				ftFile.getFundTransfer()
						.getFt_cur_code()
						.setValue(
								GTPSecurity.getCompany(user.getOwnerBankAbbvname()).getBase_cur_code());
			}
			// FX Param Data XML Construction
			buildFXParamData(data, ftFile, subProductCode);
		}
		else if (BindingCodesResourceProvider.OPTION_PIDD.equals(option)
				|| BusinessCodes.N047_PIDD.equals(subProductCode))
		{
			ftFile.getFundTransfer().getFt_type().setValue(BusinessCodes.N029_PAPER_INSTRUMENTS);
			ftFile.getFundTransfer().getSub_product_code().setValue(BusinessCodes.N047_PIDD);
			subProductCode = BusinessCodes.N047_PIDD;
			// build the Delivery mode based on the param data
			FundTransferUtils.buildDeliveryModesForPI(ftFile);
			// FX Param Data XML Construction
			buildFXParamData(data, ftFile, subProductCode);
		}
		else if (BindingCodesResourceProvider.OPTION_SCRATCH_TINT.equals(option))
		{
			ftFile.getFundTransfer().getFt_type().setValue(BusinessCodes.N029_TRANSFER);
			subProductCode = BusinessCodes.N047_TRADE_INTERNAL_TRANSFER;
			if (StringUtils.isEmpty(ftFile.getFundTransfer().getSub_product_code().getValue()))
			{
				ftFile.getFundTransfer().getSub_product_code().setValue(subProductCode);
			}
		}
		else if (BindingCodesResourceProvider.OPTION_SCRATCH_TTPT.equals(option))
		{
			ftFile.getFundTransfer().getFt_type().setValue(BusinessCodes.N029_PAYMENT);
			subProductCode = BusinessCodes.N047_TRADE_OUTGOING_TRANSFER;
			if (StringUtils.isEmpty(ftFile.getFundTransfer().getSub_product_code().getValue()))
			{
				ftFile.getFundTransfer().getSub_product_code().setValue(subProductCode);
			}
		}
		else if (BindingCodesResourceProvider.OPTION_SCRATCH_TRINT.equals(option))
		{
			ftFile.getFundTransfer().getFt_type().setValue(BusinessCodes.N029_TRANSFER);
			subProductCode = BusinessCodes.N047_TREASURY_TRANSFER_INTERNAL;
			if (StringUtils.isEmpty(ftFile.getFundTransfer().getSub_product_code().getValue()))
			{
				ftFile.getFundTransfer().getSub_product_code().setValue(subProductCode);
			}
		}
		else if (BindingCodesResourceProvider.OPTION_SCRATCH_TRTPT.equals(option))
		{
			ftFile.getFundTransfer().getFt_type().setValue(BusinessCodes.N029_PAYMENT);
			subProductCode = BusinessCodes.N047_TREASURY_PAYMENT_EXTERNAL;
			if (StringUtils.isEmpty(ftFile.getFundTransfer().getSub_product_code().getValue()))
			{
				ftFile.getFundTransfer().getSub_product_code().setValue(subProductCode);
			}
		}
		else if (BindingCodesResourceProvider.OPTION_SCRATCH_BANKB.equals(option))
		{
			ftFile.getFundTransfer().getFt_type().setValue(BusinessCodes.N029_PAYMENT);
			subProductCode = BusinessCodes.N047_BANKB;
			if (StringUtils.isEmpty(ftFile.getFundTransfer().getSub_product_code().getValue()))
			{
				ftFile.getFundTransfer().getSub_product_code().setValue(subProductCode);
			}
		}
		if (BusinessCodes.N047_MT101.equals(subProductCode)
				|| BusinessCodes.N047_FI202.equals(subProductCode)
					|| BusinessCodes.N047_FI103.equals(subProductCode)
					|| BusinessCodes.N047_MT103.equals(subProductCode))
		{
			FundTransferUtils.setClearingCodesAndIbanCodes(ftFile);
			// FX Param Data XML Construction
			buildFXParamData(data, ftFile, subProductCode);
		}
		if (BusinessCodes.N047_THIRD_PARTY_TRANSFER.equals(subProductCode)
				|| BusinessCodes.N047_INTERNAL_TRANSFER.equals(subProductCode)
					|| BusinessCodes.N047_DOMESTIC_TRANSFER.equals(subProductCode)
					|| BusinessCodes.N047_INDIA_DOMESTIC_TRANSFER.equals(subProductCode)
					|| BusinessCodes.N047_SINGAPORE_DOMESTIC_TRANSFER.equals(subProductCode)
					|| BusinessCodes.N047_HK_RTGS.equals(subProductCode)
					|| BusinessCodes.N047_BANKB.equals(subProductCode))
		{
			// FX Param Data XML Construction
			buildFXParamData(data, ftFile, subProductCode);
		}
		FundTransferUtils.updateRecurringPaymentDetails(ftFile, data);
		populateBeneficiaryAdvice(data, user, ftFile);
		initializeBeneficiaryAdviceDetails(data, user, ftFile);
	}

	// Method for intializing GuaranteeReceivedFile
	protected void initializeGuaranteeReceivedFile(RunData data, GTPUser user,
			GuaranteeReceivedFile brFile) throws GTPException
	{
		brFile.initializeListOfMainBanks(data);
		IntegerField field = (IntegerField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
		field.setValue(new Integer((user.getEntities(BusinessCodes.N001_BR).size())));
		field.setName(XML_ENTITIES_NODE);
		brFile.getPresentationFields().addField(XML_ENTITIES_NODE, field);
	}

	// Method for initializing Import collection
	protected void initializeImportCollectionFile(RunData data, GTPUser user,
			ImportCollectionFile icFile) throws GTPException
	{
		icFile.initializeListOfMainBanks(data);
		IntegerField field = (IntegerField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
		field.setValue(new Integer((user.getEntities(BusinessCodes.N001_IC).size())));
		field.setName(XML_ENTITIES_NODE);
		icFile.getPresentationFields().addField(XML_ENTITIES_NODE, field);
		XMLTextField tenorDaysTypeCode = (XMLTextField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
		tenorDaysTypeCode.setValue(
				Utils.buildCodeDataFields(
						data,
							BusinessCodes.N001_IC,
							Parameters.TENOR_DAYS_TYPE,
							"tenor_days_type",
							"tenor_days_code",
							"tenor_days_desc",
							BusinessCodes.N034_YES));
		icFile.getPresentationFields().addField("tenor_days_types", tenorDaysTypeCode);
		XMLTextField tenorDaysTypeSightCode = (XMLTextField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
		tenorDaysTypeSightCode.setValue(
				Utils.buildCodeDataFields(
						data,
							BusinessCodes.N001_IC,
							Parameters.TENOR_DAYS_TYPE_SIGHT,
							"tenor_days_type_sight",
							"tenor_days_code",
							"tenor_days_desc",
							BusinessCodes.N034_YES));
		icFile.getPresentationFields().addField("tenor_days_types_sight", tenorDaysTypeSightCode);
		Utils.buildCodeDataFields(
				data,
					icFile,
					BusinessCodes.N001_IC,
					Parameters.TENOR_PERIOD_DETAILS,
					"tenor_period_detail",
					"tenor_period_code",
					"tenor_period_desc",
					"tenor_period_details");
	}

	// Method for initializing Import Open Account
	protected void initializeImportOpenAccountFile(RunData data, GTPUser user,
			ImportOpenAccountFile ioFile) throws GTPException
	{
		ioFile.initializeListOfMainBanks(data);
		IntegerField field = (IntegerField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
		field.setValue(new Integer((user.getEntities(BusinessCodes.N001_IO).size())));
		field.setName(XML_ENTITIES_NODE);
		ioFile.getPresentationFields().addField(XML_ENTITIES_NODE, field);
	}

	// Method for initializing Invoice
	protected void initializeInvoiceFile(RunData data, GTPUser user, InvoiceFile inFile)
			throws GTPException
	{
		// Load the banks
		inFile.initializeListOfMainBanks(data);
		// put entity parameters
		IntegerField field = (IntegerField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
		field.setValue(new Integer((user.getEntities(BusinessCodes.N001_IN).size())));
		field.setName(XML_ENTITIES_NODE);
		inFile.getPresentationFields().addField(XML_ENTITIES_NODE, field);
		String option = data.getParameters().getString(TechnicalResourceProvider.OPTION_CODE, "");
		String subTnxTypeCode = data.getParameters()
				.getString(TechnicalResourceProvider.SUB_TRANSACTION_TYPE_CODE);
		if ((BindingCodesResourceProvider.OPTION_ISO_SCRATCH.equals(option)
				|| BindingCodesResourceProvider.OPTION_UPLOAD.equals(option))
				&& StringUtils.isEmpty(inFile.getInvoice().getSub_product_code().getValue()))
		{
			inFile.getInvoice().getSub_product_code().setValue(BusinessCodes.N047_ISO_INVOICE);
		}
		else if ((BindingCodesResourceProvider.OPTION_SIMPLE_SCRATCH.equals(option)
				|| BindingCodesResourceProvider.OPTION_UPLOAD_SIMPLE.equals(option))
				&& StringUtils.isEmpty(inFile.getInvoice().getSub_product_code().getValue()))
		{
			inFile.getInvoice().getSub_product_code().setValue(BusinessCodes.N047_SIMPLIFIED_INVOICE);
		}
		if (BindingCodesResourceProvider.OPTION_IN_FINANCE_REPAYMENT_REQUEST.equals(option)
				|| BusinessCodes.N003_FINANCE_REPAY_REQ.equals(subTnxTypeCode))
		{
			Utils.buildFXParamData(
					data,
						inFile,
						BusinessCodes.N001_IN,
						inFile.getProduct_code().getValue());
		}
	}

	// Method for initializing Invoice Payable
	protected void initializeInvoicePayableFile(RunData data, GTPUser user, InvoicePayableFile ipFile)
			throws GTPException
	{
		ipFile.initializeListOfMainBanks(data);
		IntegerField field = (IntegerField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
		field.setValue(new Integer((user.getEntities(BusinessCodes.N001_IP).size())));
		field.setName(XML_ENTITIES_NODE);
		ipFile.getPresentationFields().addField(XML_ENTITIES_NODE, field);
		String option = data.getParameters().getString(TechnicalResourceProvider.OPTION_CODE, "");
		String subTnxTypeCode = data.getParameters()
				.getString(TechnicalResourceProvider.SUB_TRANSACTION_TYPE_CODE);
		String tnxTypeCode = data.getParameters()
				.getString(TechnicalResourceProvider.TRANSACTION_TYPE_CODE);
		if (BindingCodesResourceProvider.OPTION_ISO_SCRATCH.equals(option)
				|| (BindingCodesResourceProvider.OPTION_UPLOAD.equals(option)
						&& StringUtils
								.isEmpty(ipFile.getInvoicePayable().getSub_product_code().getValue())))
		{
			ipFile.getInvoicePayable().getSub_product_code().setValue(BusinessCodes.N047_ISO_INVOICE);
		}
		else if ((BindingCodesResourceProvider.OPTION_SIMPLE_SCRATCH.equals(option)
				|| BindingCodesResourceProvider.OPTION_UPLOAD_SIMPLE.equals(option))
				&& StringUtils.isEmpty(ipFile.getInvoicePayable().getSub_product_code().getValue()))
		{
			ipFile.getInvoicePayable()
					.getSub_product_code()
					.setValue(BusinessCodes.N047_SIMPLIFIED_INVOICE);
		}
		if (BindingCodesResourceProvider.OPTION_IP_FINANCE_REPAYMENT_REQUEST.equals(option)
				|| BusinessCodes.N003_FINANCE_REPAY_REQ.equals(subTnxTypeCode))
		{
			Utils.buildFXParamData(
					data,
						ipFile,
						BusinessCodes.N001_IP,
						ipFile.getProduct_code().getValue());
		}
		if (BindingCodesResourceProvider.IP_COLLECTIONS.equals(option)
				|| BusinessCodes.N002_INVOICE_SETTLE.equals(tnxTypeCode))
		{
			Utils.buildFXParamData(
					data,
						ipFile,
						BusinessCodes.N001_IP,
						ipFile.getProduct_code().getValue());
			if (ipFile.getBaseLine().getCollection_req_flag().getValue() == null
					|| BusinessCodes.N428_NO
							.equals(ipFile.getBaseLine().getCollection_req_flag().getValue()))
			{
				initializeSettlementFieldValues(ipFile);
			}
		}
	}

	/**
	 * The Method initializes values for Invoice Settlement fields- Settlement amount, settlement cur
	 * code and settlement percentage in case of Collection
	 *
	 * @param ref id
	 * @param isAuthorised
	 * @param operation
	 */
	private void initializeSettlementFieldValues(InvoicePayableFile ipFile)
	{
		LOG.info("initializeSettlementFieldValues Started");
		if (ipFile.getBaseLine().getSettlement_date().getValue() == null)
		{
			ipFile.getBaseLine()
					.getSettlement_date()
					.setValue(ipFile.getBaseLine().getDue_date().getValue());
		}
		LOG.info("initializeSettlementFieldValues Completed");
	}

	// Method for intializing LetterOfCredit file
	protected void initializeLetterOfCreditFile(RunData data, GTPUser user, LetterOfCreditFile lcFile)
			throws GTPException
	{
		data.getParameters().getString(TechnicalResourceProvider.TRANSACTION_TYPE_CODE);
		lcFile.initializeListOfMainBanks(data);
		String option = data.getParameters().getString(TechnicalResourceProvider.OPTION_CODE);
		String subProductCode = null;
		if (BindingCodesResourceProvider.OPTION_SCRATCH_FREEFORMAT.equals(option)
				|| BindingCodesResourceProvider.OPTION_SCRATCH_LCSTD.equals(option)
					|| BindingCodesResourceProvider.OPTION_SCRATCH_UPLOAD.equals(option)
					|| BindingCodesResourceProvider.OPTION_TEMPLATE.equals(option))
		{
			subProductCode = BusinessCodes.N047_STANDARD_LC;
			if (!StringUtils.isEmpty(subProductCode))
			{
				lcFile.getLetterOfCredit().getSub_product_code().setValue(subProductCode);
			}
		}
		IntegerField field = (IntegerField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
		field.setValue(new Integer((user.getEntities(BusinessCodes.N001_LC).size())));
		field.setName(XML_ENTITIES_NODE);
		lcFile.getPresentationFields().addField(XML_ENTITIES_NODE, field);
		Utils.buildCodeDataFields(
				data,
					lcFile,
					TechnicalResourceProvider.WILDCARD,
					Parameters.REVOLVING_TIME_PERIOD,
					PERIOD_DETAILS_TAG,
					PERIOD_CODE_TAG,
					PERIOD_DESC_TAG,
					PERIOD_FIELD_NAME);
		Utils.buildCodeDataFields(
				data,
					lcFile,
					TechnicalResourceProvider.WILDCARD,
					Parameters.REVOLVING_CHARGE_UPTO,
					CHARGE_DETAILS_TAG,
					CHARGE_CODE_TAG,
					CHARGE_DESC_TAG,
					CHARGES_UPTO);
		if (BusinessCodes.N002_AMEND
				.equals(lcFile.getLetterOfCredit().getTnx_type_code().getStringValue()))
		{
			// retrieve previous accepted transaction to compare values
			LetterOfCreditFile previousFile = new LetterOfCreditFile();
			String previousTnxId = lcFile.previousAcceptedTnx();
			// retrieve values from previous file
			previousFile.retrieveFileFromTnx(lcFile.getRef_id().getStringValue(), previousTnxId);
			XMLTextField yfield = (XMLTextField) BulkFieldFactory
					.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
			yfield.setValue(
					Utils.cutXMLHeader(previousFile.toXML(((GTPUser) data.getUser()).getLanguage())));
			yfield.setName("org_previous_file");
			lcFile.getPresentationFields().addField("org_previous_file", yfield);
			// amend amount
			if (!DefaultResourceProvider.isSwift2018Enabled())
			{
				if ((BusinessCodes.N003_AMEND_INC).equals(lcFile.getSub_tnx_type_code().getValue()))
				{
					AmountField incAmount = new AmountField("lc_cur_code");
					incAmount.setValue(
							lcFile.getAmt().getValue().subtract(previousFile.getAmt().getValue()));
					// Declare the increase amount only when not equal to zero
					if (incAmount.getValue().compareTo(BigDecimal.ZERO) != 0)
					{
						lcFile.getPresentationFields().addField("inc_amt", incAmount);
					}
				}
				else if ((BusinessCodes.N003_AMEND_DEC).equals(lcFile.getSub_tnx_type_code().getValue()))
				{
					AmountField decAmount = new AmountField("lc_cur_code");
					decAmount.setValue(
							previousFile.getAmt().getValue().subtract(lcFile.getAmt().getValue()));
					// Declare the decrease amount only when not equal to zero
					if (decAmount.getValue().compareTo(BigDecimal.ZERO) != 0)
					{
						lcFile.getPresentationFields().addField("dec_amt", decAmount);
					}
				}
			}
			// Add communication channel (MT798 or not)
			XMLTextField field1 = (XMLTextField) BulkFieldFactory
					.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
			field1.setValue(Utils.buildXMLforMainBankParameters(lcFile).toString());
			field1.setName("main_bank");
			lcFile.getPresentationFields().addField("main_bank", field1);
		}
		lcFile.addMT798EnabledField();
	}

	protected void initializeLicenseFile(RunData data, GTPUser user, LicenseProductFile tpFile)
			throws GTPException
	{
		tpFile.initializeListOfMainBanks(data);
		IntegerField field = (IntegerField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
		field.setValue(new Integer((user.getEntities(BusinessCodes.N001_LS).size())));
		field.setName(XML_ENTITIES_NODE);
		tpFile.getPresentationFields().addField(XML_ENTITIES_NODE, field);
		if (StringUtils.isNotEmpty(tpFile.getLicense().getLs_def_id().getStringValue()))
		{
			BulkReferencesSet referenceSet = new BulkReferencesSet();
			referenceSet.add(
					new BulkReference("ls_def_id", tpFile.getLicense().getLs_def_id().getStringValue()));
			LicenseFile lsFile = new LicenseFile();
			lsFile.retrieveFileFromDB(referenceSet);
			// put the License Definition
			XMLTextField lsDefXml = (XMLTextField) BulkFieldFactory
					.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
			lsDefXml.setValue(Utils.cutXMLHeader(lsFile.toXML(user.getLanguage())).toString());
			lsDefXml.setName(TechnicalResourceProvider.LICENSE);
			tpFile.getPresentationFields().addField(TechnicalResourceProvider.LICENSE, lsDefXml);
		}
		if (BusinessCodes.N002_AMEND.equals(tpFile.getLicense().getTnx_type_code().getStringValue()))
		{
			// retrieve previous accepted transaction to compare values
			LicenseProductFile previousFile = new LicenseProductFile();
			String previousTnxId = tpFile.previousAcceptedTnx();
			// retrieve values from previous file
			previousFile.retrieveFileFromTnx(tpFile.getRef_id().getValue(), previousTnxId);
			XMLTextField yfield = (XMLTextField) BulkFieldFactory
					.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
			yfield.setValue(
					Utils.cutXMLHeader(previousFile.toXML(((GTPUser) data.getUser()).getLanguage())));
			yfield.setName("org_previous_file");
			tpFile.getPresentationFields().addField("org_previous_file", yfield);
			BigDecimal previousAddAmt = previousFile.getLicense().getAdditional_amt().getValue() == null
					? BigDecimal.ZERO
					: previousFile.getLicense().getAdditional_amt().getValue();
			BigDecimal currentAddAmt = tpFile.getLicense().getAdditional_amt().getValue() == null
					? BigDecimal.ZERO
					: tpFile.getLicense().getAdditional_amt().getValue();
			// amend amount
			if ((BusinessCodes.N003_AMEND_INC).equals(tpFile.getSub_tnx_type_code().getValue()))
			{
				AmountField incAmount = new AmountField("ls_cur_code");
				incAmount.setValue(
						tpFile.getLicense()
								.getLs_amt()
								.getValue()
								.subtract(previousFile.getLicense().getLs_amt().getValue()));
				if (incAmount.getValue().compareTo(BigDecimal.ZERO) < 0)
				{
					incAmount.setValue(incAmount.getValue().negate());
					tpFile.getPresentationFields().addField("dec_amt", incAmount);
				}
				else if (incAmount.getValue().compareTo(BigDecimal.ZERO) > 0)
				{
					tpFile.getPresentationFields().addField("inc_amt", incAmount);
				}
				AmountField additionalIncAmount = new AmountField("ls_cur_code");
				additionalIncAmount.setValue(currentAddAmt.subtract(previousAddAmt));
				if (additionalIncAmount.getValue().compareTo(BigDecimal.ZERO) < 0)
				{
					additionalIncAmount.setValue(additionalIncAmount.getValue().negate());
					tpFile.getPresentationFields().addField("additional_dec_amt", additionalIncAmount);
				}
				else if (additionalIncAmount.getValue().compareTo(BigDecimal.ZERO) > 0)
				{
					tpFile.getPresentationFields().addField("additional_inc_amt", additionalIncAmount);
				}
			}
			else if ((BusinessCodes.N003_AMEND_DEC).equals(tpFile.getSub_tnx_type_code().getValue()))
			{
				AmountField decAmount = new AmountField("ls_cur_code");
				decAmount.setValue(
						previousFile.getLicense()
								.getLs_amt()
								.getValue()
								.subtract(tpFile.getLicense().getLs_amt().getValue()));
				if (decAmount.getValue().compareTo(BigDecimal.ZERO) < 0)
				{
					decAmount.setValue(decAmount.getValue().negate());
					tpFile.getPresentationFields().addField("inc_amt", decAmount);
				}
				else if (decAmount.getValue().compareTo(BigDecimal.ZERO) > 0)
				{
					tpFile.getPresentationFields().addField("dec_amt", decAmount);
				}
				AmountField additionalDecAmount = new AmountField("ls_cur_code");
				additionalDecAmount.setValue(previousAddAmt.subtract(currentAddAmt));
				if (additionalDecAmount.getValue().compareTo(BigDecimal.ZERO) < 0)
				{
					additionalDecAmount.setValue(additionalDecAmount.getValue().negate());
					tpFile.getPresentationFields().addField("additional_inc_amt", additionalDecAmount);
				}
				else if (additionalDecAmount.getValue().compareTo(BigDecimal.ZERO) > 0)
				{
					tpFile.getPresentationFields().addField("additional_dec_amt", additionalDecAmount);
				}
			}
			else if ((BusinessCodes.N003_AMEND_TERMS).equals(tpFile.getSub_tnx_type_code().getValue()))
			{
				AmountField lsAmtChange = new AmountField("ls_cur_code");
				lsAmtChange.setValue(
						previousFile.getLicense()
								.getLs_amt()
								.getValue()
								.subtract(tpFile.getLicense().getLs_amt().getValue()));
				AmountField additionalAmtChange = new AmountField("ls_cur_code");
				additionalAmtChange.setValue(previousAddAmt.subtract(currentAddAmt));
				if (lsAmtChange.getValue().intValue() < 0)
				{
					lsAmtChange.setValue(lsAmtChange.getValue().negate());
					tpFile.getPresentationFields().addField("inc_amt", lsAmtChange);
				}
				else if (lsAmtChange.getValue().intValue() > 0)
				{
					tpFile.getPresentationFields().addField("dec_amt", lsAmtChange);
				}
				if (additionalAmtChange.getValue().intValue() < 0)
				{
					additionalAmtChange.setValue(additionalAmtChange.getValue().negate());
					tpFile.getPresentationFields().addField("additional_inc_amt", additionalAmtChange);
				}
				else if (additionalAmtChange.getValue().intValue() > 0)
				{
					tpFile.getPresentationFields().addField("additional_dec_amt", additionalAmtChange);
				}
			}
		}
		// Add Valid for Period(i.e Days, Months, Weeks, Years) in presentation fields.
		Utils.buildCodeDataFields(
				data,
					tpFile,
					TechnicalResourceProvider.WILDCARD,
					Parameters.TIME_PERIOD,
					PERIOD_DETAILS_TAG,
					PERIOD_CODE_TAG,
					PERIOD_DESC_TAG,
					PERIOD_FIELD_NAME);
	}

	protected void initializeLoanFile(RunData data, GTPUser user, LoanFile tpFile) throws GTPException
	{
		tpFile.initializeListOfMainBanks(data);
		IntegerField field = (IntegerField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
		field.setValue(new Integer((user.getEntities(BusinessCodes.N001_LN).size())));
		field.setName(XML_ENTITIES_NODE);
		tpFile.getPresentationFields().addField(XML_ENTITIES_NODE, field);
		// Add common presentation fields
		tpFile.preparePresentationFields(data);
	}

	// Method for initializing Purchase Order
	protected void initializePurchaseOrderFile(RunData data, GTPUser user, PurchaseOrderFile poFile)
			throws GTPException
	{
		poFile.initializeListOfMainBanks(data);
		IntegerField field = (IntegerField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
		field.setValue(new Integer((user.getEntities(BusinessCodes.N001_PO).size())));
		field.setName(XML_ENTITIES_NODE);
		poFile.getPresentationFields().addField(XML_ENTITIES_NODE, field);
	}

	// Method for intializing SecureEmail file
	protected void initializeSecureEmailFile(RunData data, GTPUser user, SecureEmailFile tpFile)
			throws GTPException
	{
		String option = data.getParameters().getString(TechnicalResourceProvider.OPTION_CODE);
		if (REGISTER_MF.equals(option)) {
			tpFile.getSecureEmail().getSub_product_code().setValue(MFREG);
		}
		else if (BindingCodesResourceProvider.OPTION_COCQS.equals(option)
				|| BusinessCodes.N047_COCQS.equals(tpFile.getSub_product_code().getValue()))
		{
			tpFile.getSecureEmail().getSub_product_code().setValue(BusinessCodes.N047_COCQS);
			// build cheque type
			FundTransferUtils.buildChequeTypes(tpFile);
			// cheque_number_range
			FundTransferUtils.buildChequeNumRange(tpFile);
		}
		else if (BindingCodesResourceProvider.OPTION_CQBKR.equals(option)
				|| BusinessCodes.N047_CQBKR.equals(tpFile.getSub_product_code().getValue()))
		{
			tpFile.getSecureEmail().getSub_product_code().setValue(BusinessCodes.N047_CQBKR);
			FundTransferUtils.buildDeliveryModesForPI(tpFile);
			FundTransferUtils.buildPresentationFieldsChequeBookRequest(tpFile);
		}
		else if ("SE_GENERIC_FILE_UPLOAD".equals(option))
		{
			tpFile.getSecureEmail().getSub_product_code().setValue(BusinessCodes.N047_ULOAD);
			FundTransferUtils.buildFileType(data, tpFile);
		}
	}

	// Method for intializing ShippingGuaranteeFile
	protected void initializeShippingGuaranteeFile(RunData data, GTPUser user,
			ShippingGuaranteeFile sgFile) throws GTPException
	{
		sgFile.initializeListOfMainBanks(data);
		IntegerField field = (IntegerField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
		field.setValue(new Integer((user.getEntities(BusinessCodes.N001_SG).size())));
		field.setName(XML_ENTITIES_NODE);
		sgFile.getPresentationFields().addField(XML_ENTITIES_NODE, field);
	}

	// Method for intializing StandbyIssuedFile
	protected void initializeStandbyIssuedFile(RunData data, GTPUser user, StandbyIssuedFile siFile)
			throws GTPException
	{
		siFile.initializeListOfMainBanks(data);
		IntegerField field = (IntegerField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
		field.setValue(new Integer((user.getEntities(BusinessCodes.N001_SI).size())));
		field.setName(XML_ENTITIES_NODE);
		siFile.getPresentationFields().addField(XML_ENTITIES_NODE, field);
		if (BusinessCodes.N002_AMEND
				.equals(siFile.getLetterOfCredit().getTnx_type_code().getStringValue()))
		{
			// retrieve previous accepted transaction to compare values
			StandbyIssuedFile previousFile = new StandbyIssuedFile();
			String previousTnxId = siFile.previousAcceptedTnx();
			// retrieve values from previous file
			previousFile.retrieveFileFromTnx(siFile.getRef_id().getStringValue(), previousTnxId);
			XMLTextField yfield = (XMLTextField) BulkFieldFactory
					.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
			yfield.setValue(
					Utils.cutXMLHeader(previousFile.toXML(((GTPUser) data.getUser()).getLanguage())));
			yfield.setName("org_previous_file");
			siFile.getPresentationFields().addField("org_previous_file", yfield);
			// amend amount
			if ((BusinessCodes.N003_AMEND_INC).equals(siFile.getSub_tnx_type_code().getValue()))
			{
				AmountField incAmount = new AmountField("lc_cur_code");
				incAmount
						.setValue(siFile.getAmt().getValue().subtract(previousFile.getAmt().getValue()));
				// Declare the increase amount only when not equal to zero
				if (incAmount.getValue().compareTo(BigDecimal.ZERO) != 0)
				{
					siFile.getPresentationFields().addField("inc_amt", incAmount);
				}
			}
			else if ((BusinessCodes.N003_AMEND_DEC).equals(siFile.getSub_tnx_type_code().getValue()))
			{
				AmountField decAmount = new AmountField("lc_cur_code");
				decAmount
						.setValue(previousFile.getAmt().getValue().subtract(siFile.getAmt().getValue()));
				// Declare the decrease amount only when not equal to zero
				if (decAmount.getValue().compareTo(BigDecimal.ZERO) != 0)
				{
					siFile.getPresentationFields().addField("dec_amt", decAmount);
				}
			}
			// Add communication channel (MT798 or not)
			XMLTextField field1 = (XMLTextField) BulkFieldFactory
					.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
			field1.setValue(Utils.buildXMLforMainBankParameters(siFile).toString());
			field1.setName("main_bank");
			siFile.getPresentationFields().addField("main_bank", field1);
		}
		siFile.addMT798EnabledField();
	}

	// Method for initializing standbyreceived
	protected void initializeStandbyReceivedFile(RunData data, GTPUser user, StandbyReceivedFile srFile)
			throws GTPException
	{
		srFile.initializeListOfMainBanks(data);
		IntegerField field = (IntegerField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
		field.setValue(new Integer((user.getEntities(BusinessCodes.N001_SR).size())));
		field.setName(XML_ENTITIES_NODE);
		srFile.getPresentationFields().addField(XML_ENTITIES_NODE, field);
		srFile.addMT798EnabledField();
	}

	/**
	 * The method initializes the values required for bulk file.
	 *
	 * @param data
	 * @param user
	 * @param bkFile
	 * @throws GTPException
	 */
	private void initializeBulkFile(RunData data, GTPUser user, BulkFile bkFile) throws GTPException
	{
		bkFile.initializeListOfMainBanks(data);
		IntegerField field = (IntegerField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
		field.setValue(new Integer((user.getEntities(BusinessCodes.N001_BK).size())));
		field.setName(XML_ENTITIES_NODE);
		bkFile.getPresentationFields().addField(XML_ENTITIES_NODE, field);
	}

	// Method for initializing Term Deposit
	protected void initializeTermDepositFile(RunData data, GTPUser user, TermDepositFile tdFile)
			throws GTPException
	{
		String subProductCode = tdFile.getSub_product_code().getValue();
		tdFile.initializeListOfMainBanks(data);
		IntegerField field = (IntegerField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
		field.setValue(new Integer((user.getEntities(BusinessCodes.N001_TD).size())));
		field.setName(XML_ENTITIES_NODE);
		tdFile.getPresentationFields().addField(XML_ENTITIES_NODE, field);
		// FX Param Data XML Construction
		buildFXParamData(data, tdFile, subProductCode);
	}

	protected void populateBeneficiaryAdvice(RunData data, GTPUser user, FundTransferFile ftFile)
			throws GTPException
	{
		String option = data.getParameters().getString(TechnicalResourceProvider.OPTION_CODE, "");
		// Beneficiary Advice Section
		if (GTPSecurityCheck.hasPermission(
				((GTPRunData) data).getUserAcl(),
					PermissionsResourceProvider.FT_BENEFICIARY_ADVICE_ACCESS,
					user.getEntities())
				&& (BindingCodesResourceProvider.OPTION_MT101.equals(option)
						|| BindingCodesResourceProvider.OPTION_MT103.equals(option)
							|| BindingCodesResourceProvider.OPTION_FI103.equals(option)
							|| BindingCodesResourceProvider.OPTION_FI202.equals(option)
							|| BindingCodesResourceProvider.OPTION_PICO.equals(option)
							|| BindingCodesResourceProvider.OPTION_PIDD.equals(option)))
		{
			try
			{
				XMLTextField fieldBeneficiaryAdvice = (XMLTextField) BulkFieldFactory
						.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
				fieldBeneficiaryAdvice.setValue(
						BeneficiaryAdvices.getBeneficiaryAdviceXML(
								user.getCompany(),
									ftFile.getProduct_code().getValue(),
									ftFile.getSub_product_code().getValue()));
				fieldBeneficiaryAdvice.setName("beneficiary_advice");
				ftFile.getPresentationFields().addField("beneficiary_advice", fieldBeneficiaryAdvice);
			}
			catch (JSONException e)
			{
				// do not throw an error, just log and won't populate..
				if (LOG.isDebugEnabled())
				{
					LOG.error("Error while retrieving beneficiary advice template XML", e);
				}
			}
		}
	}
	
	/**
	 * Method to check whether Fund Transfer Sub product needs Non-PAB Check is required or not ie
	 * if the Sub Product Code is anything other than "INT" ie Internal Transfer return true otherwise False
	 *
	 * @return boolean
	 * @param FundTransferFile
	 */
	public boolean isFTSubProductRequiredNonPABCheck(TransactionProductFile ftFile) throws GTPException
	{
		String subProductCode = ftFile.getSub_product_code().getValue();
		if ((subProductCode != null)
				&& !(BusinessCodes.N047_INTERNAL_TRANSFER.equals(subProductCode)
						|| BusinessCodes.N047_TRADE_INTERNAL_TRANSFER.equals(subProductCode)
						|| BusinessCodes.N047_TREASURY_TRANSFER_INTERNAL.equals(subProductCode)
						|| BusinessCodes.N047_BK_MANUAL_PAYMENT_INT.equals(subProductCode)
						|| BusinessCodes.N047_BK_UPLOAD_PAYMENT_INT.equals(subProductCode)
						|| BusinessCodes.N047_BK_UPLOAD_PAYROLL_INT_EMPLOYEE.equals(subProductCode)
						|| BusinessCodes.N047_BK_UPLOAD_PAYROLL_INT_EXECUTIVE.equals(subProductCode)))
		{
			return true;
		}
		else
		{
			return false;
		}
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
}
