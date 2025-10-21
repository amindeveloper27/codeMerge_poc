package com.misys.portal.report.candidate;

import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.report.candidate.paymenttenor.PaymentTenor;
import com.misys.portal.product.util.builder.ProductFactory;
import com.misys.portal.report.candidate.allowance.Allowance;
import com.misys.portal.report.candidate.allowance.AllowanceMaster;
import com.misys.portal.report.candidate.allowance.AllowanceTax;
import com.misys.portal.report.candidate.allowance.AllowanceTaxMaster;
import com.misys.portal.report.candidate.charge.ChargeApplicant;
import com.misys.portal.report.candidate.charge.ChargeApplicantMaster;
import com.misys.portal.report.candidate.charge.ChargeBeneficiary;
import com.misys.portal.report.candidate.charge.ChargeBeneficiaryMaster;
import com.misys.portal.report.candidate.charge.ChargeDrawee;
import com.misys.portal.report.candidate.charge.ChargeDraweeMaster;
import com.misys.portal.report.candidate.charge.ChargeDrawer;
import com.misys.portal.report.candidate.charge.ChargeDrawerMaster;
import com.misys.portal.report.candidate.narrative.NarrativeAdditionalAmount;
import com.misys.portal.report.candidate.narrative.NarrativeAdditionalAmountCU;
import com.misys.portal.report.candidate.narrative.NarrativeAdditionalInstructions;
import com.misys.portal.report.candidate.narrative.NarrativeAmdDetails;
import com.misys.portal.report.candidate.narrative.NarrativeAmendCharges;
import com.misys.portal.report.candidate.narrative.NarrativeBankPaymentObligation;
import com.misys.portal.report.candidate.narrative.NarrativeBoComment;
import com.misys.portal.report.candidate.narrative.NarrativeCertificateDataset;
import com.misys.portal.report.candidate.narrative.NarrativeChargesDetails;
import com.misys.portal.report.candidate.narrative.NarrativeCommercialDataset;
import com.misys.portal.report.candidate.narrative.NarrativeDeliveryTo;
import com.misys.portal.report.candidate.narrative.NarrativeDescriptionGoods;
import com.misys.portal.report.candidate.narrative.NarrativeDocumentsRequired;
import com.misys.portal.report.candidate.narrative.NarrativeFreeFormatText;
import com.misys.portal.report.candidate.narrative.NarrativeFullDetails;
import com.misys.portal.report.candidate.narrative.NarrativeGoodsDesc;
import com.misys.portal.report.candidate.narrative.NarrativeInsuranceDataset;
import com.misys.portal.report.candidate.narrative.NarrativeIntermediaryBank;
import com.misys.portal.report.candidate.narrative.NarrativeLegacyMaxCreditAmount;
import com.misys.portal.report.candidate.narrative.NarrativeLegacyPartialShipment;
import com.misys.portal.report.candidate.narrative.NarrativeLegacyPeriodOfPresentation;
import com.misys.portal.report.candidate.narrative.NarrativeLegacyTranshipment;
import com.misys.portal.report.candidate.narrative.NarrativeMasterAdditionalAmount;
import com.misys.portal.report.candidate.narrative.NarrativeMasterAdditionalAmountCU;
import com.misys.portal.report.candidate.narrative.NarrativeMasterAdditionalInstructions;
import com.misys.portal.report.candidate.narrative.NarrativeMasterAmendCharges;
import com.misys.portal.report.candidate.narrative.NarrativeMasterChargesDetails;
import com.misys.portal.report.candidate.narrative.NarrativeMasterDeliveryTo;
import com.misys.portal.report.candidate.narrative.NarrativeMasterDescriptionGoods;
import com.misys.portal.report.candidate.narrative.NarrativeMasterDocumentsRequired;
import com.misys.portal.report.candidate.narrative.NarrativeMasterFreeFormatText;
import com.misys.portal.report.candidate.narrative.NarrativeMasterFullDetails;
import com.misys.portal.report.candidate.narrative.NarrativeMasterGoodsDesc;
import com.misys.portal.report.candidate.narrative.NarrativeMasterLegacyMaxCreditAmount;
import com.misys.portal.report.candidate.narrative.NarrativeMasterLegacyPartialShipment;
import com.misys.portal.report.candidate.narrative.NarrativeMasterLegacyPeriodOfPresentation;
import com.misys.portal.report.candidate.narrative.NarrativeMasterLegacyTranshipment;
import com.misys.portal.report.candidate.narrative.NarrativeMasterPaymentInstructions;
import com.misys.portal.report.candidate.narrative.NarrativeMasterPeriodPresentation;
import com.misys.portal.report.candidate.narrative.NarrativeMasterPresentationInstructionCU;
import com.misys.portal.report.candidate.narrative.NarrativeMasterPresentationInstructions;
import com.misys.portal.report.candidate.narrative.NarrativeMasterSenderToReceiver;
import com.misys.portal.report.candidate.narrative.NarrativeMasterShipmentPeriod;
import com.misys.portal.report.candidate.narrative.NarrativeMasterSplPaymentBeneficiary;
import com.misys.portal.report.candidate.narrative.NarrativeMasterSplPaymentReceiving;
import com.misys.portal.report.candidate.narrative.NarrativeMasterTextOfUndertaking;
import com.misys.portal.report.candidate.narrative.NarrativeMasterTransferDetails;
import com.misys.portal.report.candidate.narrative.NarrativeMasterUnderlyingTnxDetailsCU;
import com.misys.portal.report.candidate.narrative.NarrativeMasterUnderlyingTransactionDetails;
import com.misys.portal.report.candidate.narrative.NarrativeMasterUndertakingTermsConditionCU;
import com.misys.portal.report.candidate.narrative.NarrativeOtherCertificateDataset;
import com.misys.portal.report.candidate.narrative.NarrativePaymentInstructions;
import com.misys.portal.report.candidate.narrative.NarrativePeriodPresentation;
import com.misys.portal.report.candidate.narrative.NarrativePresentationInstructionCU;
import com.misys.portal.report.candidate.narrative.NarrativePresentationInstructions;
import com.misys.portal.report.candidate.narrative.NarrativeSenderToReceiver;
import com.misys.portal.report.candidate.narrative.NarrativeShipmentPeriod;
import com.misys.portal.report.candidate.narrative.NarrativeSplPaymentBeneficiary;
import com.misys.portal.report.candidate.narrative.NarrativeSplPaymentReceiving;
import com.misys.portal.report.candidate.narrative.NarrativeTMA;
import com.misys.portal.report.candidate.narrative.NarrativeTemplateAdditionalAmount;
import com.misys.portal.report.candidate.narrative.NarrativeTemplateAdditionalInstructions;
import com.misys.portal.report.candidate.narrative.NarrativeTemplateChargesDetails;
import com.misys.portal.report.candidate.narrative.NarrativeTemplateDescriptionGoods;
import com.misys.portal.report.candidate.narrative.NarrativeTemplateDocumentsRequired;
import com.misys.portal.report.candidate.narrative.NarrativeTemplateFullDetails;
import com.misys.portal.report.candidate.narrative.NarrativeTemplatePaymentInstructions;
import com.misys.portal.report.candidate.narrative.NarrativeTemplatePeriodPresentation;
import com.misys.portal.report.candidate.narrative.NarrativeTemplateSenderToReceiver;
import com.misys.portal.report.candidate.narrative.NarrativeTemplateShipmentPeriod;
import com.misys.portal.report.candidate.narrative.NarrativeTemplateSplPaymentBeneficiary;
import com.misys.portal.report.candidate.narrative.NarrativeTemplateSplPaymentReceiving;
import com.misys.portal.report.candidate.narrative.NarrativeTemplateTextOfUndertaking;
import com.misys.portal.report.candidate.narrative.NarrativeTemplateUnderlyingTransactionDetails;
import com.misys.portal.report.candidate.narrative.NarrativeTextOfUndertaking;
import com.misys.portal.report.candidate.narrative.NarrativeTransferDetails;
import com.misys.portal.report.candidate.narrative.NarrativeTransferringBank;
import com.misys.portal.report.candidate.narrative.NarrativeTransportDataset;
import com.misys.portal.report.candidate.narrative.NarrativeUnderlyingTnxDetailsCU;
import com.misys.portal.report.candidate.narrative.NarrativeUnderlyingTransactionDetails;
import com.misys.portal.report.candidate.narrative.NarrativeUndertakingTermsConditionCU;
import com.misys.portal.report.candidate.objectdata.MasterObjectDataClob;
import com.misys.portal.report.candidate.objectdata.MasterObjectDataString;
import com.misys.portal.report.candidate.objectdata.ObjectDataAmount;
import com.misys.portal.report.candidate.objectdata.ObjectDataAmountMaster;
import com.misys.portal.report.candidate.objectdata.ObjectDataBigDecimal;
import com.misys.portal.report.candidate.objectdata.ObjectDataBigDecimalMaster;
import com.misys.portal.report.candidate.objectdata.ObjectDataClob;
import com.misys.portal.report.candidate.objectdata.ObjectDataClobMaster;
import com.misys.portal.report.candidate.objectdata.ObjectDataDate;
import com.misys.portal.report.candidate.objectdata.ObjectDataDateMaster;
import com.misys.portal.report.candidate.objectdata.ObjectDataNumber;
import com.misys.portal.report.candidate.objectdata.ObjectDataNumberMaster;
import com.misys.portal.report.candidate.objectdata.ObjectDataString;
import com.misys.portal.report.candidate.objectdata.ObjectDataStringMaster;
import com.misys.portal.report.candidate.objectdata.ObjectDataTime;
import com.misys.portal.report.candidate.objectdata.ObjectDataTimeMaster;
import com.misys.portal.report.candidate.objectdata.TemplateObjectDataNumber;
import com.misys.portal.report.candidate.objectdata.TemplateObjectDataString;
import com.misys.portal.report.candidate.systemfeatures.BankData;
import com.misys.portal.report.candidate.systemfeatures.CustomerAccount;
import com.misys.portal.report.candidate.systemfeatures.Entity;
import com.misys.portal.report.candidate.systemfeatures.EntityAccount;
import com.misys.portal.report.candidate.systemfeatures.FSCMProgram;
import com.misys.portal.report.candidate.systemfeatures.ParamData;
import com.misys.portal.report.candidate.systemfeatures.ProgramCounterparty;
import com.misys.portal.report.candidate.systemfeatures.StaticAccount;
import com.misys.portal.report.candidate.systemfeatures.StaticAccountMaster;
import com.misys.portal.report.candidate.systemfeatures.StaticBank;
import com.misys.portal.report.candidate.systemfeatures.StaticPhrase;
import com.misys.portal.report.candidate.systemfeatures.UserAccount;
import com.misys.portal.report.candidate.systemfeatures.UserEntity;
import com.misys.portal.report.processor.sql.CandidateSQL;
import com.misys.portal.services.resources.PortalResources;

/**
 * Factory of Candidate.
 */
public class CandidateFactory
{

	private static final Logger LOG = LoggerFactory.getLogger(CandidateFactory.class);

	private static HashMap types = new HashMap();

	static
	{
		put(new Bank());
		put(new SBLCTemplate());
		put(new UndertakingTemplate());
		put(new BankMaster());
		put(new BankTemplate());
		put(new Company());
		put(new CompanyProfile());
		put(new CustomerBank());
		put(new CustomerReference());
		put(new NewsChannel());
		put(new UploadTemplate());
		put(new MasterUploadTemplate());
		put(new BalancingGroup());
		put(new BalancingSubGroup());
		put(new AccountSubGroup());
		put(new StructuredAddress());
		put(new MasterStructuredAddress());
		put(new TemplateStructuredAddress());
		final Enumeration keyEnum = ProductFactory.getAvailableProducts();
		while (keyEnum.hasMoreElements())
		{
			final Object productCodes = keyEnum.nextElement();
			// BG
			if (DefaultResourceProvider.isSwift2019Enabled() && productCodes.equals(BusinessCodes.N001_BG))
			{
				put(new IssuedUndertaking());
				put(new IssuedUndertakingMaster());
				put(new OutputKeys());
				put(new OutputContent());
				put(new TemplateIssuedUndertaking());
			} else if(productCodes.equals(BusinessCodes.N001_BG)) {
				put(new BankerGuarantee());
				put(new BankerGuaranteeMaster());
				put(new OutputKeys());
				put(new OutputContent());
				put(new TemplateBankerGuarantee());
			}
			// BK
			if (productCodes.equals(BusinessCodes.N001_BK))
			{
				put(new Bulk());
				put(new BulkMaster());
				put(new TemplateBulk());
				// for bulk file upload
				put(new BulkFileUpload());
				put(new BulkLoan());
				put(new BulkFeePayment());
				put(new BulkFeePaymentMaster());
			}
			// SE
			if (productCodes.equals(BusinessCodes.N001_SE))
			{
				put(new SecureEmail());
				put(new SecureEmailLoan());
				put(new SecureEmailMaster());
				put(new DocumentTracking());
			}
			// BR
			if (DefaultResourceProvider.isSwift2019Enabled() && productCodes.equals(BusinessCodes.N001_BR))
			{
				put(new ReceivedUndertaking());
				put(new ReceivedUndertakingMaster());
				put(new OutputKeys());
				put(new OutputContent());
			}
			else if (productCodes.equals(BusinessCodes.N001_BR))
			{
				put(new GuaranteeReceived());
				put(new GuaranteeReceivedMaster());
			}
			// EC
			if (productCodes.equals(BusinessCodes.N001_EC))
			{
				put(new ExportCollection());
				put(new ExportCollectionMaster());
				put(new TemplateExportCollection());
			}
			// EL
			if (productCodes.equals(BusinessCodes.N001_EL))
			{
				put(new ExportLetterOfCredit());
				put(new ExportLetterOfCreditMaster());
			}
			// TF
			if (productCodes.equals(BusinessCodes.N001_TF))
			{
				put(new FinancingRequest());
				put(new FinancingRequestMaster());
				put(new TemplateFinancingRequest());
			}
			// FT
			if (productCodes.equals(BusinessCodes.N001_FT))
			{
				put(new FundTransfer());
				put(new FundTransferMaster());
				put(new TemplateFundTransfer());
			}
			// IC
			if (productCodes.equals(BusinessCodes.N001_IC))
			{
				put(new ImportCollection());
				put(new ImportCollectionMaster());
				put(new TemplateImportCollection());
			}
			// LC
			if (productCodes.equals(BusinessCodes.N001_LC))
			{
				put(new LetterOfCredit());
				put(new LetterOfCreditMaster());
				put(new TemplateLetterOfCredit());
			}
			// SG
			if (productCodes.equals(BusinessCodes.N001_SG))
			{
				put(new ShippingGuarantee());
				put(new ShippingGuaranteeMaster());
			}
			// SI
			if (productCodes.equals(BusinessCodes.N001_SI))
			{
				put(new StandbyIssued());
				put(new StandbyIssuedMaster());
				put(new TemplateStandbyIssued());
			}
			// SR
			if (productCodes.equals(BusinessCodes.N001_SR))
			{
				put(new StandbyReceived());
				put(new StandbyReceivedMaster());
			}
			// LI
			if (productCodes.equals(BusinessCodes.N001_LI))
			{
				put(new LetterOfIndemnity());
				put(new LetterOfIndemnityMaster());
			}
			// RI
			if (productCodes.equals(BusinessCodes.N001_RI))
			{
				put(new ReceivedLetterOfIndemnity());
				put(new ReceivedLetterOfIndemnityMaster());
			}
			// DM
			if (productCodes.equals(BusinessCodes.N001_DM))
			{
				put(new DocumentManagement());
				put(new DocumentManagementMaster());
			}
			// IR
			if (productCodes.equals(BusinessCodes.N001_IR))
			{
				put(new InwardRemittance());
				put(new InwardRemittanceMaster());
			}
			// PO
			if (productCodes.equals(BusinessCodes.N001_PO))
			{
				put(new PurchaseOrder());
				put(new PurchaseOrderMaster());
				put(new TemplatePurchaseOrder());
				put(new BaselineUploadTemplate());
			}
			// LT
			if (productCodes.equals(BusinessCodes.N001_LT))
			{
				put(new LineItem());
				put(new LineItemMaster());
				put(new TemplateLineItem());
			}
			// SO
			if (productCodes.equals(BusinessCodes.N001_SO))
			{
				put(new SellOrder());
				put(new SellOrderMaster());
			}
			// FO
			if (productCodes.equals(BusinessCodes.N001_FO))
			{
				put(new OpenAccount());
				put(new OpenAccountMaster());
			}
			// LN
			if (productCodes.equals(BusinessCodes.N001_LN))
			{
				put(new Loan());
				put(new LoanMaster());
			}
			// IN
			if (productCodes.equals(BusinessCodes.N001_IN))
			{
				put(new Invoice());
				put(new InvoiceMaster());
				put(new TemplateInvoice());
			}
			// CN
			if (productCodes.equals(BusinessCodes.N001_CN))
			{
				put(new TemplateCreditNote());
				put(new CreditNote());
				put(new CreditNoteMaster());
			}
			// CR
			if (productCodes.equals(BusinessCodes.N001_CR))
			{
				put(new CreditNoteCR());
				put(new CreditNoteCRMaster());
				put(new TemplateCreditNoteCR());
			}
			// IP
			if (productCodes.equals(BusinessCodes.N001_IP))
			{
				// Invoice Payables
				put(new InvoicePayable());
				put(new InvoicePayableMaster());
			}
			// TU
			if (productCodes.equals(BusinessCodes.N001_TM))
			{
				put(new TSUMessage());
				put(new TSUMessageMaster());
			}
			// BN
			if (productCodes.equals(BusinessCodes.N001_BN))
			{
				put(new BaselineMaster());
			}
			// FX
			if (productCodes.equals(BusinessCodes.N001_FX))
			{
				// FX
				put(new ForeignExchange());
				put(new ForeignExchangeMaster());
			}
			// TD
			if (productCodes.equals(BusinessCodes.N001_TD))
			{
				// TD
				put(new TermDeposit());
				put(new TermDepositMaster());
			}
			// LN
			if (productCodes.equals(BusinessCodes.N001_LN))
			{
				// LN
				put(new Facility());
				put(new LoanBill());
			}
			// FA
			if (productCodes.equals(BusinessCodes.N001_FA))
			{
				put(new Factoring());
				put(new FactoringMaster());
			}
			// IO
			if (productCodes.equals(BusinessCodes.N001_IO))
			{
				put(new ImportOpenAccount());
				put(new ImportOpenAccountMaster());
			}
			// LS
			if (productCodes.equals(BusinessCodes.N001_LS))
			{
				put(new License());
				put(new LicenseMaster());
				put(new TemplateLicense());
				put(new LicenseDefinition());
				put(new LicenseProduct());
			}
			// EA
			if (productCodes.equals(BusinessCodes.N001_EA))
			{
				put(new ExportOpenAccount());
				put(new ExportOpenAccountMaster());
			}
			// FB
			if (productCodes.equals(BusinessCodes.N001_FB))
			{
				put(new FeesAndBilling());
				put(new FeesAndBillingMaster());
			}
		}
		// User
		put(new User());
		put(new UserProfile());
		if (DefaultResourceProvider.isSwift2019Enabled())
		{
			// For SWIFT 2021, Saving Bene and contact details in party details table
			put(new ProductPartyDetails());
			put(new TemplatePartyDetails());
		}
		// Narratives
		put(new NarrativeDescriptionGoods());
		put(new NarrativeDocumentsRequired());
		put(new NarrativeAdditionalInstructions());
		if (DefaultResourceProvider.isSwift2018Enabled())
		{
			// SWIFT 2018
			put(new NarrativeSplPaymentBeneficiary());
			put(new NarrativeSplPaymentReceiving());
			put(new NarrativeLegacyPartialShipment());
			put(new NarrativeLegacyTranshipment());
			put(new NarrativeLegacyPeriodOfPresentation());
			put(new NarrativeLegacyMaxCreditAmount());
		}
		if (DefaultResourceProvider.isSwift2019Enabled())
		{
			// SWIFT 2021
			put(new NarrativeTransferDetails());
			put(new NarrativeDeliveryTo());
			put(new NarrativeUnderlyingTransactionDetails());
			put(new NarrativeTextOfUndertaking());
			
		}
		put(new NarrativeChargesDetails());
		put(new NarrativeAdditionalAmount());
		put(new NarrativePaymentInstructions());
		put(new NarrativePeriodPresentation());
		put(new NarrativeShipmentPeriod());
		put(new NarrativeSenderToReceiver());
		put(new NarrativeFullDetails());
		put(new NarrativeBoComment());
		put(new NarrativeFreeFormatText());
		put(new NarrativeAmdDetails());
		put(new NarrativePresentationInstructions());
		put(new NarrativeAdditionalAmountCU());
		put(new NarrativeUndertakingTermsConditionCU());
		put(new NarrativeUnderlyingTnxDetailsCU());
		put(new NarrativePresentationInstructionCU());
		if (DefaultResourceProvider.isSwift2018Enabled())
		{
			put(new NarrativeAmendCharges());
		}
		put(new NarrativeGoodsDesc());
		put(new NarrativeCommercialDataset());
		put(new NarrativeTransportDataset());
		put(new NarrativeCertificateDataset());
		put(new NarrativeInsuranceDataset());
		put(new NarrativeOtherCertificateDataset());
		put(new NarrativeBankPaymentObligation());
		put(new NarrativeMasterDescriptionGoods());
		put(new NarrativeMasterDocumentsRequired());
		put(new NarrativeMasterAdditionalInstructions());
		if (DefaultResourceProvider.isSwift2018Enabled())
		{
			// SWIFT 2018
			put(new NarrativeMasterSplPaymentBeneficiary());
			put(new NarrativeMasterSplPaymentReceiving());
			put(new NarrativeMasterLegacyPartialShipment());
			put(new NarrativeMasterLegacyTranshipment());
			put(new NarrativeMasterLegacyPeriodOfPresentation());
			put(new NarrativeMasterLegacyMaxCreditAmount());
		}
		if (DefaultResourceProvider.isSwift2019Enabled())
		{
			// SWIFT 2021
			put(new NarrativeMasterTransferDetails());
			put(new NarrativeMasterDeliveryTo());
			put(new NarrativeMasterUnderlyingTransactionDetails());
			put(new NarrativeMasterTextOfUndertaking());
		}
		put(new NarrativeMasterChargesDetails());
		put(new NarrativeMasterAdditionalAmount());
		put(new NarrativeMasterPaymentInstructions());
		put(new NarrativeMasterPeriodPresentation());
		put(new NarrativeMasterShipmentPeriod());
		put(new NarrativeMasterSenderToReceiver());
		put(new NarrativeMasterFullDetails());
		put(new NarrativeMasterGoodsDesc());
		put(new NarrativeMasterFreeFormatText());
		put(new NarrativeMasterPresentationInstructions());
		put(new NarrativeMasterAdditionalAmountCU());
		put(new NarrativeMasterUndertakingTermsConditionCU());
		put(new NarrativeMasterUnderlyingTnxDetailsCU());
		put(new NarrativeMasterPresentationInstructionCU());
		if (DefaultResourceProvider.isSwift2018Enabled())
		{
			put(new NarrativeMasterAmendCharges());
		}
		put(new NarrativeTemplateDescriptionGoods());
		put(new NarrativeTemplateDocumentsRequired());
		put(new NarrativeTemplateAdditionalInstructions());
		if (DefaultResourceProvider.isSwift2018Enabled())
		{
			// SWIFT 2018
			put(new NarrativeTemplateSplPaymentBeneficiary());
			put(new NarrativeTemplateSplPaymentReceiving());
		}
		if (DefaultResourceProvider.isSwift2019Enabled())
		{
			// SWIFT 2021
			put(new NarrativeTemplateUnderlyingTransactionDetails());
			put(new NarrativeTemplateTextOfUndertaking());	
		}
		if (DefaultResourceProvider.isSwift2023Enabled())
		{
			put(new NarrativeIntermediaryBank());
			put(new NarrativeTransferringBank());
		}
		put(new NarrativeTemplateChargesDetails());
		put(new NarrativeTemplateAdditionalAmount());
		put(new NarrativeTemplatePaymentInstructions());
		put(new NarrativeTemplatePeriodPresentation());
		put(new NarrativeTemplateShipmentPeriod());
		put(new NarrativeTemplateSenderToReceiver());
		put(new NarrativeTemplateFullDetails());
		put(new NarrativeTMA());
		// Object Data
		put(new ObjectDataBigDecimal());
		put(new ObjectDataBigDecimalMaster());
		put(new ObjectDataClob());
		put(new ObjectDataClobMaster());
		put(new ObjectDataDate());
		put(new ObjectDataDateMaster());
		put(new ObjectDataString());
		put(new ObjectDataStringMaster());
		put(new ObjectDataNumber());
		put(new ObjectDataNumberMaster());
		put(new ObjectDataAmount());
		put(new ObjectDataAmountMaster());
		put(new ObjectDataTime());
		put(new ObjectDataTimeMaster());
		put(new TemplateObjectDataNumber());
		put(new TemplateObjectDataString());
		put(new MasterObjectDataString());
		put(new MasterObjectDataClob());
		// Charge
		put(new ChargeApplicant());
		put(new ChargeBeneficiary());
		put(new ChargeDrawee());
		put(new ChargeDrawer());
		put(new ChargeApplicantMaster());
		put(new ChargeBeneficiaryMaster());
		put(new ChargeDraweeMaster());
		put(new ChargeDrawerMaster());
		//Allowance
		put(new Allowance());
		put(new AllowanceMaster());
		put(new AllowanceTax());
		put(new AllowanceTaxMaster());
		// Document
		put(new Document());
		put(new DocumentMaster());
		// Cross References
		put(new CrossReference());
		put(new CrossReferenceMaster());
		put(new DualCrossReference());
		put(new DualCrossReferenceMaster());
		put(new MixCrossReference());
		put(new MixDualCrossReference());
		// Audit
		put(new Audit());
		put(new AuditItem());
		// Role Permission
		put(new CompanyRolePermission());
		put(new EntityRolePermission());
		put(new UserRolePermission());
		put(new LinkedBank());
		put(new UserGroupRole());
		put(new Role());
		// Accounts & Balances
		put(new Account());
		put(new StaticAccountTrade());
		put(new AccountBalance());
		put(new AccountBalanceMaster());
		put(new AccountStatement());
		put(new AccountStatementMaster());
		put(new AccountStatementLine());
		put(new GroupAccounts());
		// Fees & Billing
		put(new FeeInquiryDetails());
		// System Features
		put(new UserAccount());
		put(new Entity());
		put(new EntityAccount());
		put(new UserEntity());
		// Sweep Account
		put(new SweepAccount());
		put(new SweepAccountMaster());
		// Alerts
		put(new Alert());
		put(new AlertTemplate());
		put(new AlertTemplateDetails());
		put(new CompanyAlertTemplate());
		put(new CompanyAlert());
		put(new CompanyAlertKeyValue());
		// Payments
		put(new Payment());
		put(new PaymentMaster());
		// Counterparty
		put(new Counterparty());
		put(new CounterpartyMaster());
		// Myparty
		put(new MyParty());
		put(new MyPartyMaster());
		// StaticBeneficiary
		put(new StaticBeneficiary());
		// Swift Banks
		put(new BankData());
		// Next Authoriser
		put(new NextAuthoriser());
		put(new ProductAuthoriser());
		// Entity Reference
		put(new EntityReference());
		put(new Account());
		put(new CustomerAccount());
		put(new ValidationStep());
		put(new LastController());
		put(new LastControllerUser());
		put(new CustomerPayee());
		// credit note invoices
		put(new CreditNoteInvoice());
		put(new CreditNoteInvoiceMaster());
		// Custom Candidates defined into master_registry or client_registry
		for (Iterator<String> ite = PortalResources.resources("report_candidate"); ite.hasNext();)
		{
			String candidate = ite.next();
			try
			{
				put((Candidate) Class.forName(candidate).newInstance());
			}
			catch (Exception e)
			{
				LOG.error("The class: " + candidate + " is not a List Candidate", e);
			}
		}
		// attachments
		put(new Attachment());
		if (DefaultResourceProvider.isSwift2019Enabled()) {
			put(new Variation());
			put(new VariationMaster());
			put(new RuVariation());
			put(new RuVariationMaster());
		}
		// fundtransfer in bulk
		put(new FundTransferInBulk());
		put(new Batch());
		put(new BatchObjectDataString());
		// Bulk file upload Error
		put(new ProductError());
		// Facility Limit Candidate
		put(new FacilityLimitMaintenance());
		put(new LimitMaster());
		put(new LimitEntity());
		put(new FacilityEntity());
		// License Linked Products
		put(new ProductLicenseLink());
		put(new ProductLicenseLinkMaster());
		put(new FSCMProgram());
		put(new ProgramCounterparty());
		put(new BulkInvoice());
		put(new BulkInvoicePayable());
		put(new StaticAccountMaster());
		put(new StaticAccount());
		put(new StaticBank());
		put(new UserFeedBack());
		put(new StaticPhrase());
		put(new ParamData());
		put(new Report());
		put(new BeneficiaryFileUpload());
		put(new PaymentTenor());
		put(new BeneficiaryFileUploadTnx());
	}

	/**
	 * Creates a Candidate
	 *
	 * @param alias
	 * @return Candidate
	 */
	public static Class getCandidateClass(String alias)
	{
		Class aClass = (Class) types.get(alias);
		if (aClass == null)
		{
			LOG.debug("Candidate Factory: Unknown Candidate ID: " + alias);
		}
		return aClass;
	}

	/**
	 * Creates a Candidate
	 *
	 * @param alias
	 * @return Candidate
	 */
	public static Candidate newCandidate(String alias)
	{
		Class aClass = (Class) types.get(alias);
		Candidate cand = null;
		try
		{
			cand = (Candidate) aClass.newInstance();
		}
		catch (Exception e)
		{
			LOG.debug("Candidate Factory: Unknown Candidate ID: " + alias);
		}
		return cand;
	}

	/**
	 * Create the SQL version of a Candidate For internal use.
	 *
	 * @param alias
	 * @return CandidateSQL
	 */
	public static CandidateSQL newCandidateSQL(Candidate alias)
	{
		return new CandidateSQL(alias);
	}

	/**
	 * Create the SQL version of a Candidate For internal use.
	 *
	 * @param alias
	 * @return CandidateSQL
	 */
	public static CandidateSQL newCandidateSQL(String alias)
	{
		return new CandidateSQL(newCandidate(alias));
	}

	private static void put(Candidate candidate)
	{
		// manage invalid candidates, i.e. the underlying class was not found in the classpath.
		if (candidate.type == null)
		{
			return;
		}
		String[] aliases = candidate.getAliases();
		for (int i = 0; i < aliases.length; ++i)
		{
			if (types.containsKey(aliases[i]))
			{
				LOG.debug("Two Candidates share the same alias: " + aliases[i]);
			}
			else
			{
				types.put(aliases[i], candidate.getClass());
			}
		}
	}
}
