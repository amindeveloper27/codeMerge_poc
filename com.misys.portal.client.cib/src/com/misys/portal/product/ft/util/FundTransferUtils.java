package com.misys.portal.product.ft.util;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.time.DateUtils;
import org.apache.turbine.services.TurbineServices;
import org.apache.turbine.util.RunData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.cash.common.services.Obfuscation;
import com.misys.portal.cash.product.ab.common.Account;
import com.misys.portal.cash.product.ab.common.UserAccountSet;
import com.misys.portal.cash.product.ft.common.FundTransfer;
import com.misys.portal.cash.product.ft.common.FundTransferFile;
import com.misys.portal.cash.product.ft.common.TemplateFundTransferFile;
import com.misys.portal.common.bulk.field.AmountField;
import com.misys.portal.common.bulk.field.BulkField;
import com.misys.portal.common.bulk.field.BulkFieldFactory;
import com.misys.portal.common.bulk.field.CurrencyField;
import com.misys.portal.common.bulk.field.DateField;
import com.misys.portal.common.bulk.field.DecimalField;
import com.misys.portal.common.bulk.field.ObjectData;
import com.misys.portal.common.bulk.field.StringField;
import com.misys.portal.common.bulk.field.XMLTextField;
import com.misys.portal.common.currency.CurrencyData;
import com.misys.portal.common.currency.Rate;
import com.misys.portal.common.currency.RateNotFoundException;
import com.misys.portal.common.currency.UnknownCurrencyException;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.ErrorCodes;
import com.misys.portal.common.resources.Parameters;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.security.GTPSecurityCheck;
import com.misys.portal.common.services.Audit;
import com.misys.portal.common.tools.CodeData;
import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.common.tools.LargeParameterKey;
import com.misys.portal.common.tools.ListComparator;
import com.misys.portal.common.tools.ListElement;
import com.misys.portal.common.tools.ListElementSet;
import com.misys.portal.common.tools.ParameterData;
import com.misys.portal.common.tools.ParameterKey;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.AuditItem;
import com.misys.portal.common.tracer.Auditable;
import com.misys.portal.common.tracer.AutoForwardAuditItem;
import com.misys.portal.common.tracer.CompanyNotFoundException;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.validation.GTPBusinessValidationException;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.product.common.Charge;
import com.misys.portal.product.common.Counterparty;
import com.misys.portal.product.common.TemplateCounterparty;
import com.misys.portal.product.se.common.SecureEmailFile;
import com.misys.portal.product.util.TransactionProductFile;
import com.misys.portal.product.util.generator.ChargeIdGenerator;
import com.misys.portal.security.GTPCompany;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.security.util.CompanySet;
import com.misys.portal.services.db.PoolBrokerService;
import com.misys.portal.services.holidayscutoff.BusinessCalendar;
import com.misys.portal.services.holidayscutoff.CutOffTime;
import com.misys.portal.services.holidayscutoff.HolidaysAndCutOff;
import com.misys.portal.services.holidayscutoff.HolidaysAndCutOffService;
import com.misys.portal.services.rundata.GTPRunData;
import com.misys.portal.systemfeatures.account.AccountSet;
import com.misys.portal.systemfeatures.common.StaticAccount;
import com.misys.portal.systemfeatures.common.SubscriptionPackage;
import com.misys.portal.systemfeatures.common.SubscriptionPackageFile;


/**
 * Utility Class for common Fund Transfer validations and operations
 */
public class FundTransferUtils
{

	private static final Logger LOG = LoggerFactory.getLogger(FundTransferUtils.class);

	private static final String CLOSE_DELIVERY_MODE_OPTION_TAG = "</delivery_mode_option>";

	private static final String OPEN_DELIVERY_MODE_OPTION_TAG = "<delivery_mode_option>";

	private static final String NOTIFY_BENEFICIARY_EMAIL = "notify_beneficiary_email";

	private static final String DEFAULT_EMAIL = "default_email";

	private static final String NOTIFY_BENEFICIARY_CHOICE = "notify_beneficiary_choice";

	private static final String NOTIFY_BENEFICIARY = "notify_beneficiary";

	/**
	 * Charge Date format
	 */
	private static final String CHARGE_DATE_FORMAT = "dd/MM/yyyy";

	public static final String CHEQUE_BOOK_REQUEST_MIN = "CHEQUE_BOOK_REQUEST_MIN";

	public static final String CHEQUE_BOOK_REQUEST_MAX = "CHEQUE_BOOK_REQUEST_MAX";

	public static final String CHEQUE_BOOK_NUMBER_RANGE = "CHEQUE_BOOK_NUMBER_RANGE";

	public static int RATE_SCALE = DefaultResourceProvider.ROUNDING_SCALE;

	// Rounding mode used for Rounding off digits after the decimal point Default is
	// BigDecimal.ROUND_DOWN
	public static int ROUNDING_MODE = DefaultResourceProvider.ROUNDING_MODE;

	public static final int RATE_SCALE_SEVEN = 7;

	public static final int RATE_SCALE_TWO = 2;

	// Indicates as the buy direction of the given currency pair
	public static final int BUY_RATE_TYPE = 1;

	// Indicates as the sell direction of the given currency pair
	public static final int SELL_RATE_TYPE = 2;

	// Indicates as the corss currency direction of the given currency pair
	public static final int CROSS_RATE_TYPE = 3;

	public static final String FX_RATE_TYPE_BOARD_RATE = "01";

	public static final String FX_RATE_TYPE_CONTRACT = "02";

	private static final String messageString = "message";

	private static final String modifiedBeneficiary = "modifiedBeneficiary";

	private static final String intermediary_bank_address_line_1 = "intermediary_bank_address_line_1";

	private static final String intermediary_bank_address_line_2 = "intermediary_bank_address_line_2";

	private static final String intermediary_bank_swift_bic_code = "intermediary_bank_swift_bic_code";

	private static final String intermediary_bank_name = "intermediary_bank_name";

	private static final String intermediary_bank_dom = "intermediary_bank_dom";

	private static final String intermediary_bank_country = "intermediary_bank_country";

	private static final String intermediary_bank_clearing_code = "intermediary_bank_clearing_code";

	private static final String intermediary_bank_clearing_code_desc = "intermediary_bank_clearing_code_desc";

	private static final String SQL_IFSC_CODES = "SELECT data_1, data_2, data_3 FROM "
			+ TechnicalResourceProvider.TABLE_GTP_PARAM_DATA
			+ " where parm_id = ? and key_1 = ?";
	
	private static final String PAB_THRESHOLD_AMOUNT_EXCEEDED = "PAB_THRESHOLD_AMOUNT_EXCEEDED";
		private static final String FU_MFSUB_PRODUCT = "MF";
	
	private static final String TECHNICAL_ERROR = "Technical Error encountered :: ";
	
	private static final String PRE_APPROVED_STATUS = "pre_approved_status";


	/**
	 * Adds base currency code into {@link FundTransferFile} file.
	 *
	 * @param scratchFile
	 * @param data
	 * @throws CompanyNotFoundException
	 * @throws GTPException
	 */
	public static void addBaseCurCode(FundTransferFile scratchFile, RunData data)
			throws CompanyNotFoundException, GTPException
	{
		GTPUser user = (GTPUser) data.getUser();
		XMLTextField baseCurCode = (XMLTextField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
		baseCurCode.setName("base_cur_code");
		baseCurCode.setValue(GTPSecurity.getCompany(user.getCompany()).getBase_cur_code());
		scratchFile.getPresentationFields().addField("base_cur_code", baseCurCode);
	}

	/**
	 * Add Charges to the Transaction configured into Parameters (P117)
	 */
	public static void addCharges(GTPUser user, TransactionProductFile aFile) throws GTPException
	{
		LOG.debug("Add Charge for the transaction: " + aFile.getRef_id() + '/' + aFile.getTnx_id());
		String subscriptionPackageCode = LargeParameterKey.KEY_NOT_SET;
		for (Iterator<Entity> ite = user.getEntities().iterator(); ite.hasNext();)
		{
			Entity entity = ite.next();
			if (entity.getAbbv_name().getValue().equals(aFile.getEntity().getValue())
					&& (entity.getPackage_id().getValue() != null))
			{
				SubscriptionPackage subscriptionPackage = new SubscriptionPackage();
				subscriptionPackage.retreiveFromId(entity.getPackage_id().getValue());
				if (subscriptionPackage.isValid())
				{
					subscriptionPackageCode = subscriptionPackage.getSubscription_code().getValue();
				}
			}
		}
		LOG.debug("Subscription package is: " + subscriptionPackageCode);
		ParameterKey pkey = new ParameterKey();
		pkey.setParm_id(Parameters.TRANSACTION_CHARGES);
		pkey.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
		pkey.setCompany_id(aFile.getMain_bank_abbv_name().getValue());
		pkey.addKey(
				ParameterKey.PARAMETER_KEY_1,
					subscriptionPackageCode == null ? ParameterKey.KEY_NOT_SET
							: subscriptionPackageCode );
		pkey.addKey(ParameterKey.PARAMETER_KEY_2, aFile.getProduct_code().getValue());
		pkey.addKey(ParameterKey.PARAMETER_KEY_3, aFile.getSub_product_code().getValue());
		List<ParameterData> pDatas = ParameterData.retrieveAllParameterSet(pkey);
		if (!pDatas.isEmpty())
		{
			// Now
			Date now = new Date();
			// Last element has higher priority because we load records using the wild card indicator
			// that loads records with * first
			ParameterData pData = pDatas.get(pDatas.size() - 1);
			boolean isWaived = BusinessCodes.N034_YES
					.equals(pData.getData(ParameterData.PARAMETER_DATA_6));
			String waiverExpiryStr = pData.getData(ParameterData.PARAMETER_DATA_7);
			// Charge is waived with no expiry date, no charge is added
			if (isWaived && ParameterData.DATA_NOT_SET.equals(waiverExpiryStr))
			{
				LOG.debug("Charge is waived and no expiry date is defined, no charge");
				return;
			}
			// Charge is waived until expiry date, no charge is added
			if (isWaived && !ParameterData.DATA_NOT_SET.equals(waiverExpiryStr))
			{
				try
				{
					Date waiverExpiry = new SimpleDateFormat(CHARGE_DATE_FORMAT).parse(waiverExpiryStr);
					if (now.before(waiverExpiry))
					{
						LOG.debug(
								"Charge is waived because current date is less than expiry date: "
										+ waiverExpiry);
						return;
					}
				}
				catch (ParseException e)
				{
					LOG.error("Unable to parse date: " + waiverExpiryStr, e);
					throw new GTPException(e);
				}
			}
			// Charge is not waived, add a Special charge if defined and not expired
			String specialChargeCcyStr = pData.getData(ParameterData.PARAMETER_DATA_3);
			String specialChargeAmtStr = pData.getData(ParameterData.PARAMETER_DATA_4);
			String specialChargeExpiryStr = pData.getData(ParameterData.PARAMETER_DATA_5);
			if (!specialChargeCcyStr.equals(ParameterData.DATA_NOT_SET)
					&& !specialChargeAmtStr.equals(ParameterData.DATA_NOT_SET)
						&& !specialChargeExpiryStr.equals(ParameterData.DATA_NOT_SET))
			{
				try
				{
					Date specialChargeExpiry = new SimpleDateFormat(CHARGE_DATE_FORMAT)
							.parse(specialChargeExpiryStr);
					BigDecimal specialChargeAmt = new BigDecimal(specialChargeAmtStr);
					// Special charge is defined and not expired, add a special charge to the transaction
					// and no other
					if (now.before(specialChargeExpiry))
					{
						LOG.debug(
								"Add special charge to the transaction: "
										+ specialChargeCcyStr
											+ ' '
											+ specialChargeAmtStr);
						Charge charge = new Charge();
						charge.getChrg_id().setValue(ChargeIdGenerator.generate());
						charge.getBrch_code().setValue(aFile.getBrch_code().getValue());
						charge.getRef_id().setValue(aFile.getRef_id().getValue());
						charge.getTnx_id().setValue(aFile.getTnx_id().getValue());
						charge.getCompany_id().setValue(aFile.getCompany_id().getValue());
						charge.getStatus().setValue(BusinessCodes.N057_SETTLED);
						charge.getBearer_role_code().setValue(BusinessCodes.N017_APPLICANT);
						charge.getChrg_code().setValue(BusinessCodes.N006_OTHER);
						charge.getCur_code().setValue(specialChargeCcyStr);
						charge.getAmt().setValue(specialChargeAmt);
						charge.getInception_date().setValue(new Timestamp(System.currentTimeMillis()));
						charge.getCreated_in_session().setValue(BusinessCodes.N034_YES);
						aFile.getListOfCharges().add(charge);
						return;
					}
				}
				catch (Exception e)
				{
					LOG.error(
							"Unable to parse: " + specialChargeAmtStr + ", " + specialChargeExpiryStr,
								e);
					throw new GTPException(e);
				}
			}
			// Charge is not waived, add a standard charge
			String standardChargeCcyStr = pData.getData(ParameterData.PARAMETER_DATA_1);
			String standardChargeAmtStr = pData.getData(ParameterData.PARAMETER_DATA_2);
			if (!standardChargeCcyStr.equals(ParameterData.DATA_NOT_SET)
					&& !standardChargeAmtStr.equals(ParameterData.DATA_NOT_SET))
			{
				try
				{
					BigDecimal standardChargeAmt = new BigDecimal(standardChargeAmtStr);
					// Standard charge is defined, add it to the transaction and no other
					LOG.debug(
							"Add standard charge to the transaction: "
									+ standardChargeCcyStr
										+ ' '
										+ standardChargeAmtStr);
					Charge charge = new Charge();
					charge.getChrg_id().setValue(ChargeIdGenerator.generate());
					charge.getBrch_code().setValue(aFile.getBrch_code().getValue());
					charge.getRef_id().setValue(aFile.getRef_id().getValue());
					charge.getTnx_id().setValue(aFile.getTnx_id().getValue());
					charge.getCompany_id().setValue(aFile.getCompany_id().getValue());
					charge.getStatus().setValue(BusinessCodes.N057_SETTLED);
					charge.getBearer_role_code().setValue(BusinessCodes.N017_APPLICANT);
					charge.getChrg_code().setValue(BusinessCodes.N006_OTHER);
					charge.getCur_code().setValue(standardChargeCcyStr);
					charge.getAmt().setValue(standardChargeAmt);
					charge.getInception_date().setValue(new Timestamp(System.currentTimeMillis()));
					charge.getCreated_in_session().setValue(BusinessCodes.N034_YES);
					aFile.getListOfCharges().add(charge);
				}
				catch (Exception e)
				{
					LOG.error(
							"Unable to parse: " + standardChargeCcyStr + ", " + standardChargeAmtStr,
								e);
					throw new GTPException(e);
				}
			}
		}
		else
		{
			LOG.debug("No Charge defined");
		}
	}

	/**
	 * Auto Forward Date or Dates based on Holiday and CutOff Time <br/>
	 * After auto forwarding, make the Transaction Post Dated based on the guard condition
	 * 'doPostDatedEnabled'
	 */
	public static boolean autoForwardTheDatesAndSetPostDatedFlag(FundTransferFile theFile, RunData data,
			boolean doPostDatedEnabled) throws UnknownCurrencyException, Exception
	{
		boolean isForwarded = false;
		String subProductCode = theFile.getSub_product_code().toString();
		FundTransfer ft = (FundTransfer) theFile.getTransactionProduct();
		GTPUser user = (GTPUser) data.getUser();
		user.getLanguage();
		GTPCompany company = GTPSecurity.getCompany(user.getCompany_abbv_name());
		String bankAbbvName = "";
		CutOffTime cutOffTime;
		bankAbbvName = Utils.getBankAbbvnameFromTransaction(theFile, company);
		String recurringEnabled = ft.getObjectData().getField("recurring_payment_enabled") == null
				? BusinessCodes.N034_NO
				: ((StringField) ft.getObjectData().getField("recurring_payment_enabled"))
						.getStringValue();
		
		String clearingCode = theFile.getFundTransfer().getObjectData().contains(TechnicalResourceProvider.CLEARING_IFSC_CODE) ? ft.getObjectData().getField(TechnicalResourceProvider.CLEARING_IFSC_CODE).getStringValue() : "";
		String subscriptionCode = LargeParameterKey.KEY_NOT_SET;
		if (!(user.getEntities().isEmpty()))
		{
			// Get Entity from Entity Abbv Name
			Entity entity = new Entity();
			entity.retrieve(company.getIdAsString(), theFile.getEntity().getStringValue());
			// Get the subscription code from subscription package
			if (entity.getPackage_id().getValue() != null)
			{
				SubscriptionPackageFile spackage = new SubscriptionPackageFile();
				spackage.retriveByPackgeId(entity.getPackage_id().getValue());
				subscriptionCode = spackage.getSubscriptionPackage()
						.getSubscription_code()
						.getStringValue();
			}
		}
		String subProductCodeBC = subProductCode;
		String userBankTimeZone = null;
		if ((bankAbbvName != null) && StringUtils.isNotBlank(bankAbbvName))
		{
			GTPCompany bank = GTPSecurity.getCompany(bankAbbvName);
			userBankTimeZone = bank.getTimeZone();
		}
		else
		{
			userBankTimeZone = String.valueOf(
					data.getSession()
							.getAttribute(TechnicalResourceProvider.SESSION_USER_BANK_TIME_ZONE));
		}
		// call the service to get the businessCalendar
		BusinessCalendar businessCalendar = HolidaysAndCutOff.getBusinessCalendar(
				bankAbbvName,
					null, // passing currency for validating
					theFile.getCur_code().getStringValue(),
					BusinessCodes.N001_FT,
					subProductCodeBC);
		
		if(StringUtils.isEmpty(clearingCode))
		{
			cutOffTime = HolidaysAndCutOff.getCutOffTime(
					bankAbbvName,
						null,
						theFile.getCur_code().getStringValue(),
						BusinessCodes.N001_FT,
						subProductCodeBC,
						subscriptionCode,
						theFile.getAmt().getValue());
		}
		else
		{
			if(TechnicalResourceProvider.NEFT_TYPE.equals(clearingCode))
			{
				clearingCode = BusinessCodes.N503_NEFT;
			}
			else
			{
				clearingCode = BusinessCodes.N503_RTGS;
			}

			cutOffTime = ((HolidaysAndCutOffService) TurbineServices.getInstance()
					.getService(HolidaysAndCutOffService.SERVICE_NAME)).getCutOffTime(
					bankAbbvName,
						null,
						theFile.getCur_code().getStringValue(),
						BusinessCodes.N001_FT,
						subProductCodeBC,
						subscriptionCode,
						theFile.getAmt().getValue(),
						clearingCode);
			 
			 if (cutOffTime != null)
				 LOG.info("GetBusinessDateAndCutOffTimeStatus : Cut Off Time : " + cutOffTime.getHour() + ":" + cutOffTime.getMinute() + " offset " + cutOffTime.getOffset());
		}
		
		TimeZone bankTz = TimeZone.getTimeZone(userBankTimeZone);
		Calendar currentCalendar = Calendar.getInstance(bankTz);
		currentCalendar = DateUtils.truncate(currentCalendar, Calendar.DATE);
		// removed the code for holiday cut off check as it is not yet implemented for multi bank
		// scenario
		if (BusinessCodes.N047_INTERNAL_TRANSFER.equals(subProductCode)
				|| BusinessCodes.N047_THIRD_PARTY_TRANSFER.equals(subProductCode)
					|| BusinessCodes.N047_DOMESTIC_TRANSFER.equals(subProductCode)
					||BusinessCodes.N047_INDIA_DOMESTIC_TRANSFER.equals(subProductCode)
					||BusinessCodes.N047_SINGAPORE_DOMESTIC_TRANSFER.equals(subProductCode)
					||BusinessCodes.N047_HK_RTGS.equals(subProductCode)
					|| BusinessCodes.N047_MT101.equals(subProductCode)
					|| BusinessCodes.N047_MT103.equals(subProductCode)
					|| BusinessCodes.N047_FI103.equals(subProductCode)
					|| BusinessCodes.N047_FI202.equals(subProductCode)
					|| BusinessCodes.N047_PICO.equals(subProductCode)
					|| BusinessCodes.N047_PIDD.equals(subProductCode)
					|| BusinessCodes.N047_BILLP.equals(subProductCode)
					|| BusinessCodes.N047_BILLS.equals(subProductCode)
					|| BusinessCodes.N047_BANKB.equals(subProductCode)
					|| isCodeExist(theFile, company))
		{
			// Get the Auto Forward date for the Transfer Date and set it
			Calendar inputCalendar = Calendar.getInstance(bankTz);
			Calendar updatedCalendar = null;
			if (!BusinessCodes.N034_YES.equals(recurringEnabled))
			{
				inputCalendar.setTime(new Date(ft.getIss_date().getValue().getTime()));
				updatedCalendar = HolidaysAndCutOff.getAutoForwardDateForHolidayAndCutOff(
						businessCalendar,
							cutOffTime,
							inputCalendar,
							userBankTimeZone);
				if (updatedCalendar != null)
				{
					ft.getIss_date().setValue(new Timestamp(updatedCalendar.getTimeInMillis()));
					if (doPostDatedEnabled && updatedCalendar.after(currentCalendar))
					{
						ft.getObjectData().addField("post_dated", new StringField("Y"));
					}
					else
					{
						ft.getObjectData().addField("post_dated", new StringField("N"));
					}
				}
				else
				{
					throw new GTPException("Unable to Auto forward date");
				}
				// Only for MT101 there is request date
				if (BusinessCodes.N047_MT101.equals(subProductCode))
				{
					// Get the Auto Forward date for the Request Date and set it
					Calendar requestCalendar = Calendar.getInstance();
					DateField dateField = (DateField) ft.getObjectData().getField("request_date");
					requestCalendar.setTime(new Date(dateField.getValue().getTime()));
					Calendar updatedRequestCalendar = HolidaysAndCutOff
							.getAutoForwardDateForHolidayAndCutOff(
									businessCalendar,
										cutOffTime,
										requestCalendar,
										userBankTimeZone);
					if (updatedRequestCalendar != null)
					{
						dateField.setValue(new Timestamp(updatedRequestCalendar.getTimeInMillis()));
						if (updatedRequestCalendar.after(currentCalendar))
						{
							ft.getObjectData().addField("post_dated", new StringField("Y"));
						}
						else
						{
							ft.getObjectData().addField("post_dated", new StringField("N"));
						}
					}
					else
					{
						throw new GTPException("Unable to Auto forward date");
					}
				}
			}
			else
			{
				DateField dateField = (DateField) ft.getObjectData().getField("recurring_start_date");
				inputCalendar.setTime(new Date(dateField.getValue().getTime()));
				updatedCalendar = HolidaysAndCutOff.getAutoForwardDateForHolidayAndCutOff(
						businessCalendar,
							cutOffTime,
							inputCalendar,
							userBankTimeZone);
				if (updatedCalendar != null)
				{
					dateField.setValue(new Timestamp(updatedCalendar.getTimeInMillis()));
					if (doPostDatedEnabled && updatedCalendar.after(currentCalendar))
					{
						ft.getObjectData().addField("post_dated", new StringField("Y"));
					}
					else
					{
						ft.getObjectData().addField("post_dated", new StringField("N"));
					}
					theFile.getFundTransfer().getIss_date().setValue(dateField.getStringValue(), user.getLanguage());
				}
				else
				{
					throw new GTPException("Unable to Auto forward date");
				}
			}
			// Audit the dates
			Audit.updateContext(
					data,
						getAutoForwardAuditItem(inputCalendar, updatedCalendar, TimeZone.getTimeZone(userBankTimeZone)),
						BusinessCodes.N019_ACKNOWLEGMENT);
			inputCalendar = DateUtils.truncate(inputCalendar, Calendar.DATE);
			updatedCalendar = DateUtils.truncate(updatedCalendar, Calendar.DATE);
			
			if (!inputCalendar.equals(updatedCalendar))
			{
				isForwarded = true;
			}
		}
		else if (BusinessCodes.N047_DDA.equals(subProductCode))
		{
			// Get the Auto Forward date for the Request Date and set it
			Calendar startCalendar = Calendar.getInstance();
			DateField dateField = (DateField) ft.getObjectData().getField("start_date");
			startCalendar.setTime(new Date(dateField.getValue().getTime()));
			Calendar updatedStartCalendar = HolidaysAndCutOff.getAutoForwardDateForHolidayAndCutOff(
					businessCalendar,
						cutOffTime,
						startCalendar,
						userBankTimeZone);
			if (updatedStartCalendar != null)
			{
				dateField.setValue(new Timestamp(updatedStartCalendar.getTimeInMillis()));
			}
			else
			{
				throw new GTPException("Unable to Auto forward date");
			}
			Calendar endCalendar = Calendar.getInstance();
			dateField = (DateField) ft.getObjectData().getField("end_date");
			endCalendar.setTime(new Date(dateField.getValue().getTime()));
			Calendar updatedEndCalendar = HolidaysAndCutOff.getAutoForwardDateForHolidayAndCutOff(
					businessCalendar,
						cutOffTime,
						endCalendar,
						userBankTimeZone);
			if (updatedEndCalendar != null)
			{
				dateField.setValue(new Timestamp(updatedEndCalendar.getTimeInMillis()));
			}
			else
			{
				throw new GTPException("Unable to Auto forward date");
			}
			if (doPostDatedEnabled && updatedStartCalendar.after(currentCalendar))
			{
				ft.getObjectData().addField("post_dated", new StringField("Y"));
			}
			else
			{
				ft.getObjectData().addField("post_dated", new StringField("N"));
			}
			// Audit the dates As of now we are not doing this as DDA is out of scope. The reason we are
			// not doing is : wanted to have a common method to audit, but here the dates are confusing
			// and not sure what dates to audit
			startCalendar = DateUtils.truncate(startCalendar, Calendar.DATE);
			updatedStartCalendar = DateUtils.truncate(updatedStartCalendar, Calendar.DATE);
			endCalendar = DateUtils.truncate(endCalendar, Calendar.DATE);
			updatedEndCalendar = DateUtils.truncate(updatedEndCalendar, Calendar.DATE);
			if (!startCalendar.equals(updatedStartCalendar) || !endCalendar.equals(updatedEndCalendar))
			{
				isForwarded = true;
			}
		}
		return isForwarded;
	}

	public static void buildChequeNumRange(TransactionProductFile scratchFile) throws GTPException
	{
		String productCode = scratchFile.getProduct_code().getStringValue();
		int companyId = scratchFile.getCompany_id().getValue();
		GTPCompany company = GTPSecurity.getCompany(companyId);
		GTPCompany ownerCompany = GTPSecurity.getCompany(company.getOwner_id());
		Map<String, String> chequeBookNumberRangeConfigMap = null;
		if (BusinessCodes.N010_BANK_GROUP.equals(ownerCompany.getType()))
		{
			chequeBookNumberRangeConfigMap = getChequeBookNumberConfigurationMultibank(
					productCode,
						companyId,
						company);
		}
		else
		{
			chequeBookNumberRangeConfigMap = FundTransferUtils.getChequeBookNumberRangeConfiguration();
		}
		// Fetch Cheque Book Number Range Configuration from DB
		if ((chequeBookNumberRangeConfigMap != null) && !chequeBookNumberRangeConfigMap.isEmpty())
		{
			if (BusinessCodes.N010_BANK_GROUP.equals(ownerCompany.getType()))
			{
				XMLTextField chequeNumberRangeField = null;
				StringBuilder xml = new StringBuilder();
				for (Map.Entry<String, String> entry : chequeBookNumberRangeConfigMap.entrySet())
				{
					xml.append("<per_bank>");
					xml.append("<bank>").append(entry.getKey()).append("</bank>");
					xml.append("<range>").append(entry.getValue()).append("</range>");
					xml.append("</per_bank>");
				}
				chequeNumberRangeField = (XMLTextField) BulkFieldFactory
						.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
				chequeNumberRangeField.setValue(xml.toString());
				chequeNumberRangeField.setName("cheque_number_range_per_bank");
				scratchFile.getPresentationFields()
						.addField("cheque_number_range_per_bank", chequeNumberRangeField);
			}
			else
			{
				XMLTextField chequeNumberRangeField = (XMLTextField) BulkFieldFactory
						.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
				chequeNumberRangeField.setValue(
						chequeBookNumberRangeConfigMap.get(FundTransferUtils.CHEQUE_BOOK_NUMBER_RANGE));
				chequeNumberRangeField.setName("cheque_number_range");
				scratchFile.getPresentationFields()
						.addField("cheque_number_range", chequeNumberRangeField);
			}
		}
		else
		{
			LOG.error("Cheque Book Request Minum, Maximum Configuration Missing");
		}
	}

	public static void buildChequeTypes(TransactionProductFile scratchFile)
	{
		StringBuilder xmlString = new StringBuilder();
		xmlString.append("<cheque_type>")
				.append(BusinessCodes.N115_CASHIER_ORDER)
				.append("</cheque_type>");
		xmlString.append("<cheque_type>").append(BusinessCodes.N115_CHEQUE).append("</cheque_type>");
		XMLTextField field = (XMLTextField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
		field.setValue(xmlString.toString());
		field.setName("cheque_types");
		scratchFile.getPresentationFields().addField("cheque_types", field);
	}

	/**
	 * @param file
	 * @throws GTPException
	 */
	public static void buildDeliveryModesForPI(TransactionProductFile file) throws GTPException
	{
		StringBuilder availableDeliveryModes = new StringBuilder();
		ParameterKey keys = new ParameterKey();
		keys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
		keys.setParm_id(Parameters.FT_PI_DELIVERY_MODE);
		keys.setCompany_id(ParameterKey.KEY_NOT_SET);
		int companyId = file.getCompany_id().getValue();
		GTPCompany company = GTPSecurity.getCompany(companyId);
		GTPCompany ownerCompany = GTPSecurity.getCompany(company.getOwner_id());
		CompanySet relations = GTPSecurity.getRelations(company);
		String bank_abbv_name = file.getMain_bank_abbv_name().getValue();
		if (BusinessCodes.N010_BANK_GROUP.equals(ownerCompany.getType())
				&& BusinessCodes.N047_CQBKR.equals(file.getSub_product_code().getStringValue()))
		{
			Iterator iter = relations.elements();
			while (iter.hasNext())
			{
				GTPCompany tmpCompany = (GTPCompany) iter.next();
				bank_abbv_name = tmpCompany.getAbbv_name();
				keys.addKey(ParameterKey.PARAMETER_KEY_1, bank_abbv_name);
				keys.addKey(ParameterKey.PARAMETER_KEY_2, file.getSub_product_code().getStringValue());
				// For facilitating to configure different Delivery Modes for FT/BK
				if ((file.getProduct().getBulk_ref_id() != null)
						&& (file.getProduct().getBulk_ref_id().getValue() != null)
							&& (file.getProduct().getBulk_ref_id().getValue().length() > 0))
				{
					keys.addKey(ParameterKey.PARAMETER_KEY_3, BusinessCodes.N001_BK);
				}
				else
				{
					keys.addKey(ParameterKey.PARAMETER_KEY_3, BusinessCodes.N001_FT);
				}
				for (Iterator itr = ParameterData.retrieveBestMatchParameterSet(keys).iterator(); itr
						.hasNext();)
				{
					ParameterData paramData = (ParameterData) itr.next();
					availableDeliveryModes.append("<delivery_mode_per_bank>");
					if (BusinessCodes.N047_CQBKR.equals(file.getSub_product_code().getStringValue()))
					{
						availableDeliveryModes.append("<bank_name>")
								.append(bank_abbv_name)
								.append("</bank_name>");
						if (BusinessCodes.N034_YES
								.equals(paramData.getData(ParameterData.PARAMETER_DATA_1)))
						{
							availableDeliveryModes.append(OPEN_DELIVERY_MODE_OPTION_TAG)
									.append(BusinessCodes.N018_COURIER)
									.append(CLOSE_DELIVERY_MODE_OPTION_TAG);
						}
						if (BusinessCodes.N034_YES
								.equalsIgnoreCase(paramData.getData(ParameterData.PARAMETER_DATA_2)))
						{
							availableDeliveryModes.append(OPEN_DELIVERY_MODE_OPTION_TAG)
									.append(BusinessCodes.N018_REGISTERED_POST)
									.append(CLOSE_DELIVERY_MODE_OPTION_TAG);
						}
						if (BusinessCodes.N034_YES
								.equalsIgnoreCase(paramData.getData(ParameterData.PARAMETER_DATA_3)))
						{
							availableDeliveryModes.append(OPEN_DELIVERY_MODE_OPTION_TAG)
									.append(BusinessCodes.N018_COLLECT_FROM_BRANCH)
									.append(CLOSE_DELIVERY_MODE_OPTION_TAG);
						}
					}
					availableDeliveryModes.append("</delivery_mode_per_bank>");
				}
			}
		}
		else
		{
			if (null == bank_abbv_name)
			{
				bank_abbv_name = ParameterKey.KEY_WILDCARD;
				// throw new
				// GTPException("Unable to Retreiv the DeliveryModes - bank_abbv_name cant be null");
				// if bank_abbv_name is null. make sure TransactionProductFile has the set up of
				// initializeListOfMainBanks
			}
			keys.addKey(ParameterKey.PARAMETER_KEY_1, bank_abbv_name);
			keys.addKey(ParameterKey.PARAMETER_KEY_2, file.getSub_product_code().getStringValue());
			// For facilitating to configure different Delivery Modes for FT/BK
			if ((file.getProduct().getBulk_ref_id() != null)
					&& (file.getProduct().getBulk_ref_id().getValue() != null)
						&& (file.getProduct().getBulk_ref_id().getValue().length() > 0))
			{
				keys.addKey(ParameterKey.PARAMETER_KEY_3, BusinessCodes.N001_BK);
			}
			else
			{
				keys.addKey(ParameterKey.PARAMETER_KEY_3, BusinessCodes.N001_FT);
			}
			for (Iterator itr = ParameterData.retrieveAllParameterSet(keys).iterator(); itr.hasNext();)
			{
				ParameterData paramData = (ParameterData) itr.next();
				if (BusinessCodes.N047_PICO.equals(file.getSub_product_code().getStringValue())
						|| BusinessCodes.N047_PIDD.equals(file.getSub_product_code().getStringValue()))
				{
					if (BusinessCodes.N034_YES.equals(paramData.getData(ParameterData.PARAMETER_DATA_1)))
					{
						availableDeliveryModes.append(OPEN_DELIVERY_MODE_OPTION_TAG)
								.append(BusinessCodes.N018_MAIL_TO_APPLICANT)
								.append(CLOSE_DELIVERY_MODE_OPTION_TAG);
					}
					if (BusinessCodes.N034_YES
							.equalsIgnoreCase(paramData.getData(ParameterData.PARAMETER_DATA_2)))
					{
						availableDeliveryModes.append(OPEN_DELIVERY_MODE_OPTION_TAG)
								.append(BusinessCodes.N018_MAIL_TO_BENEFICIARY)
								.append(CLOSE_DELIVERY_MODE_OPTION_TAG);
					}
					if (BusinessCodes.N034_YES
							.equalsIgnoreCase(paramData.getData(ParameterData.PARAMETER_DATA_3)))
					{
						availableDeliveryModes.append(OPEN_DELIVERY_MODE_OPTION_TAG)
								.append(BusinessCodes.N018_COLLECT_FROM_BRANCH)
								.append(CLOSE_DELIVERY_MODE_OPTION_TAG);
					}
					if (BusinessCodes.N034_YES
							.equalsIgnoreCase(paramData.getData(ParameterData.PARAMETER_DATA_4)))
					{
						availableDeliveryModes.append(OPEN_DELIVERY_MODE_OPTION_TAG)
								.append(BusinessCodes.N018_MAIL_TO_OTHERS)
								.append(CLOSE_DELIVERY_MODE_OPTION_TAG);
					}
				}
				else if (BusinessCodes.N047_CQBKR.equals(file.getSub_product_code().getStringValue()))
				{
					if (BusinessCodes.N034_YES.equals(paramData.getData(ParameterData.PARAMETER_DATA_1)))
					{
						availableDeliveryModes.append(OPEN_DELIVERY_MODE_OPTION_TAG)
								.append(BusinessCodes.N018_COURIER)
								.append(CLOSE_DELIVERY_MODE_OPTION_TAG);
					}
					if (BusinessCodes.N034_YES
							.equalsIgnoreCase(paramData.getData(ParameterData.PARAMETER_DATA_2)))
					{
						availableDeliveryModes.append(OPEN_DELIVERY_MODE_OPTION_TAG)
								.append(BusinessCodes.N018_REGISTERED_POST)
								.append(CLOSE_DELIVERY_MODE_OPTION_TAG);
					}
					if (BusinessCodes.N034_YES
							.equalsIgnoreCase(paramData.getData(ParameterData.PARAMETER_DATA_3)))
					{
						availableDeliveryModes.append(OPEN_DELIVERY_MODE_OPTION_TAG)
								.append(BusinessCodes.N018_COLLECT_FROM_BRANCH)
								.append(CLOSE_DELIVERY_MODE_OPTION_TAG);
					}
				}
			}
		}
		XMLTextField fieldAvailableDelivaryModes = (XMLTextField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
		fieldAvailableDelivaryModes.setValue(availableDeliveryModes.toString());
		fieldAvailableDelivaryModes.setName("delivery_mode_options");
		file.getPresentationFields().addField("delivery_mode_options", fieldAvailableDelivaryModes);
	}

	public static void buildFileType(RunData data, TransactionProductFile scratchFile)
			throws GTPException
	{
		StringBuilder xmlString = new StringBuilder();
		String fileTypeName = null;
		String accountFlag = null;
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		String fileTypeDescription = null;
		String decryptionFlag = null;
		String fileSystemName = null;
		ParameterKey pKeyReport = new ParameterKey();
		pKeyReport.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
		pKeyReport.setParm_id(Parameters.GENERIC_FILE_UPLOAD);
		pKeyReport.setCompany_id(ParameterKey.KEY_NOT_SET);
		pKeyReport.addKey(ParameterKey.PARAMETER_KEY_1, scratchFile.getMain_bank_abbv_name().getValue());
		for (Iterator iteReports = ParameterData.retrieveAllParameterSet(pKeyReport)
				.iterator(); iteReports.hasNext();)
		{
			ParameterData reportParamData = (ParameterData) iteReports.next();
			fileTypeName = reportParamData.getKeys().getKey(ParameterKey.PARAMETER_KEY_2);
			fileTypeDescription = reportParamData.getData(ParameterData.PARAMETER_DATA_1);
			String langFileTypeDesc = Localization
					.getDecode(language, Parameters.GENERIC_FILE_UPLOAD, fileTypeName);
			if (!langFileTypeDesc.equals(fileTypeName) && !langFileTypeDesc.isEmpty())
			{
				fileTypeDescription = langFileTypeDesc;
			}
			accountFlag = reportParamData.getData(ParameterData.PARAMETER_DATA_4);
			decryptionFlag = reportParamData.getData(ParameterData.PARAMETER_DATA_5);
			fileSystemName = reportParamData.getData(ParameterData.PARAMETER_DATA_3);
			boolean hasReportTypePermission = GTPSecurityCheck.hasPermission(
					((GTPRunData) data).getUserAcl(),
						reportParamData.getData(ParameterData.PARAMETER_DATA_2),
						((GTPUser) data.getUser()).getEntities());
			if (hasReportTypePermission)
			{
				xmlString.append("<file_type>");
				xmlString.append("<file_type_name>").append(fileTypeName).append("</file_type_name>");
				xmlString.append("<description>").append(fileTypeDescription).append("</description>");
				xmlString.append("<account_flag>").append(accountFlag).append("</account_flag>");
				xmlString.append("<descryption_flag>")
						.append(decryptionFlag)
						.append("</descryption_flag>");
				xmlString.append("<file_system_name>")
						.append(fileSystemName)
						.append("</file_system_name>");
				xmlString.append("</file_type>");
			}
		}
		XMLTextField field = (XMLTextField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
		field.setValue(xmlString.toString());
		field.setName("upload_file_type");
		scratchFile.getPresentationFields().addField("upload_file_type", field);
	}

	/**
	 * Adds additional presentation fields to the product file
	 *
	 * @param file
	 * @throws GTPException
	 */
	public static void buildPresentationFieldsChequeBookRequest(TransactionProductFile file)
			throws GTPException
	{
		// 1. Add Number of Cheque Book Configuration
		if (file instanceof SecureEmailFile)
		{
			StringBuilder xmlBuffer = new StringBuilder();
			String productCode = file.getProduct_code().getStringValue();
			int companyId = file.getCompany_id().getValue();
			GTPCompany company = GTPSecurity.getCompany(companyId);
			GTPCompany ownerCompany = GTPSecurity.getCompany(company.getOwner_id());
			if (BusinessCodes.N010_BANK_GROUP.equals(ownerCompany.getType()))
			{
				getChequeBookMinMaxConfigurationMultibank(productCode, companyId, xmlBuffer, company);
			}
			else
			{
				Map<String, String> chequeBookConfigMap = getChequeBookMinMaxConfiguration();
				if (!chequeBookConfigMap.isEmpty())
				{
					xmlBuffer.append("<min_request>")
							.append(chequeBookConfigMap.get(CHEQUE_BOOK_REQUEST_MIN))
							.append("</min_request>");
					xmlBuffer.append("<max_request>")
							.append(chequeBookConfigMap.get(CHEQUE_BOOK_REQUEST_MAX))
							.append("</max_request>");
				}
				else
				{
					xmlBuffer.append("<min_max_missing />");
					LOG.error("Cheque Book Request Minum, Maximum Configuration Missing");
				}
			}
			XMLTextField chequeBookMinMaxConfigXML = (XMLTextField) BulkFieldFactory
					.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
			chequeBookMinMaxConfigXML.setValue(xmlBuffer.toString());
			chequeBookMinMaxConfigXML.setName("cheque_book_request_config");
			file.getPresentationFields()
					.addField("cheque_book_request_config", chequeBookMinMaxConfigXML);
		}
	}

	/**
	 * compare PAB threshold amount with FT Transaction amount
	 *
	 * @param PABThreshold amount, Transaction amount
	 * @return false if ft_amt amount exceeds PAB threshold amount
	 */
	public static boolean checkTransactionAmtExceedsPABThresholdAmt(AmountField pabThresholdAmt,
			AmountField ftAmount, String bank_abbv_name)
	{
		try
		{
			if (CurrencyData
					.convertAmount(
							pabThresholdAmt.getValue(),
								pabThresholdAmt.getCurrencyName(),
								CurrencyData.getPivotCurrency(bank_abbv_name).getIso_code().getValue(),
								bank_abbv_name)
					.compareTo(
							CurrencyData.convertAmount(
									ftAmount.getValue(),
										ftAmount.getCurrencyName(),
										CurrencyData.getPivotCurrency(bank_abbv_name)
												.getIso_code()
												.getValue(),
										bank_abbv_name)) < 0)
			{
				return true;
			}
		}
		catch (Exception e)
		{
			// unknown currency
			LOG.error("FundTransferPortlet : Error while processing checkTransactionAmtExceedsPABThresholdAmt, currency unknown"
					+e.getMessage());
			return true;
		}
		return false;
	}

	/**
	 * Checks if the user has permission to the product in context of his transaction account.
	 *
	 * @param theFile
	 * @param user
	 * @return true, if has permission
	 */
	public static boolean checkUserAccountHasProductPermission(FundTransferFile theFile, GTPUser user)
	{
		try
		{
			UserAccountSet userAccounts = user.getAccounts();
			AccountSet account = new AccountSet();
			account.retrieveAccountFromAccountNo(
					theFile.getEntity().getValue(),
						theFile.getCompany_id().getStringValue(),
						theFile.getFundTransfer().getAccount().getValue());
			Entity entity = user.getEntity(theFile.getEntity().getValue());
			List<String> accountProducts = userAccounts.getAccountProperties(
					account.getAccount().getAccount_id().getValue(),
						entity == null ? null : entity.getEntity_id().getValue(),
						UserAccountSet.PRODUCT);
			if (!accountProducts.contains(
					BusinessCodes.N001_FT
							+ ":"
								+ theFile.getFundTransfer().getSub_product_code().getValue()))
			{
				return false;
			}
			else
			{
				return true;
			}
		}
		catch (Exception e)
		{
			LOG.error("FundTransferPortlet : Error while checking user account permission for product"
														+e.getMessage());
			return false;
		}
	}

	/**
	 * Checks if the user has permission to the product in context of his transaction account.
	 *
	 * @param theFile The {@link TemplateFundTransferFile}.
	 * @param user
	 * @return true, if has permission
	 */
	public static boolean checkUserAccountHasProductPermission(TemplateFundTransferFile theFile,
			GTPUser user)
	{
		try
		{
			UserAccountSet userAccounts = user.getAccounts();
			AccountSet account = new AccountSet();
			account.retrieveAccountFromAccountNo(
					theFile.getEntity().getValue(),
						theFile.getCompany_id().getStringValue(),
						theFile.getFundTransfer().getApplicant_act_no().getValue());
			Entity entity = user.getEntity(theFile.getEntity().getValue());
			List<String> accountProducts = userAccounts.getAccountProperties(
					account.getAccount().getAccount_id().getValue(),
						entity == null ? null : entity.getEntity_id().getValue(),
						UserAccountSet.PRODUCT);
			if (!accountProducts.contains(
					theFile.getFundTransfer().getProduct_code()
							+ ":"
								+ theFile.getFundTransfer().getSub_product_code().getValue()))
			{
				return false;
			}
			else
			{
				return true;
			}
		}
		catch (Exception e)
		{
			LOG.error("FundTransferPortlet : Error while checking user account permission for product"
									+e.getMessage());
			return false;
		}
	}

	/**
	 * This method compare to datefield by considering only date +hhmmss This was introduced to
	 * workaround the problem in objectdata persisting date with sql values directly rather than using
	 * bind variable. This cause the date to be stored only upto seconds.
	 *
	 * @param pre_approved_dttm
	 * @param beneficiaryLastModifiedDate
	 * @return Whether the two dates are equal upto hhmmss
	 */
	public static boolean dateEqual(DateField pre_approved_dttm, DateField beneficiaryLastModifiedDate)
	{
		boolean bEqual = true;
		if ((pre_approved_dttm != null && pre_approved_dttm.getValue() != null)
				&& (beneficiaryLastModifiedDate != null
						&& beneficiaryLastModifiedDate.getValue() != null))
		{
			Calendar pre_approvedDateCalendar = Calendar.getInstance();
			Calendar beneficiaryLastModifiedDateCalendar = Calendar.getInstance();
			pre_approvedDateCalendar.setTime(pre_approved_dttm.getValue());
			beneficiaryLastModifiedDateCalendar.setTime(beneficiaryLastModifiedDate.getValue());
			long diff = 0;
			diff = dateDifferenceTillSecond(
					pre_approvedDateCalendar,
						beneficiaryLastModifiedDateCalendar);
			if (diff != 0)
			{
				bEqual = false;
			}
		}
		return bEqual;
	}

	/**
	 * @param masterBeneficiary
	 * @param beneficiary
	 */
	public static void fillBeneficiaryWithMasterBeneficiaryDetails(ObjectData theObjData,
			StaticAccount masterBeneficiary, Counterparty beneficiary)
	{
		String subProductCode = masterBeneficiary.getProduct_type().getValue();
		beneficiary.getCounterparty_act_no().setValue(masterBeneficiary.getAccount_no().getValue());
		beneficiary.getCounterparty_actiso_code().setValue(masterBeneficiary.getIso_code().getValue());
		beneficiary.getCounterparty_name().setValue(masterBeneficiary.getCounterparty_name().getValue());
		beneficiary.getCounterparty_address_line_1()
				.setValue(masterBeneficiary.getAddress_line_1().getValue());
		beneficiary.getCounterparty_address_line_2()
				.setValue(masterBeneficiary.getAddress_line_2().getValue());
		beneficiary.getCounterparty_dom().setValue(masterBeneficiary.getDom().getValue());
		beneficiary.getCpty_bank_name().setValue(masterBeneficiary.getBank_name().getValue());
		beneficiary.getCpty_bank_address_line_1()
				.setValue(masterBeneficiary.getBank_address_line_1().getValue());
		beneficiary.getCpty_bank_address_line_2()
				.setValue(masterBeneficiary.getBank_address_line_2().getValue());
		beneficiary.getCpty_bank_dom().setValue(masterBeneficiary.getBank_dom().getValue());
		beneficiary.getCpty_bank_code().setValue(masterBeneficiary.getBank_code().getValue());
		beneficiary.getCpty_bank_country().setValue(masterBeneficiary.getBank_country().getValue());
		beneficiary.getCpty_branch_name().setValue(masterBeneficiary.getBranch_name().getValue());
		beneficiary.getCpty_branch_address_line_1()
				.setValue(masterBeneficiary.getBranch_address_line_1().getValue());
		beneficiary.getCpty_branch_address_line_2()
				.setValue(masterBeneficiary.getBranch_address_line_2().getValue());
		beneficiary.getCpty_branch_dom().setValue(masterBeneficiary.getBranch_dom().getValue());
		beneficiary.getCpty_branch_code().setValue(masterBeneficiary.getBrch_code().getValue());
		beneficiary.getCpty_bank_swift_bic_code()
				.setValue(masterBeneficiary.getBank_iso_code().getValue());
				// counterparty_cur_code is a mandatory field in CIB web service for Demand Draft,
		//Their expectation is this should be sent to their back office in all the cases but as on beneficiary creation form 
		//we don't have this field this was being sent as empty for PIDD
		if("DD".equals(subProductCode) && StringUtils.isNotEmpty(masterBeneficiary.getCur_code().getValue()))
		{
		beneficiary.getCounterparty_cur_code().setValue(masterBeneficiary.getCur_code().getValue());
		}
		else if(!"DD".equals(subProductCode))
		{
			beneficiary.getCounterparty_cur_code().setValue(masterBeneficiary.getCur_code().getValue());
		}
		theObjData.addField("pre_approved_dttm", masterBeneficiary.getModified_dttm());
		theObjData.addField("pre_approved_status", masterBeneficiary.getPre_approved());
		theObjData.addField(
				"beneficiary_bank_branch_address_line_1",
					masterBeneficiary.getBranch_address_line_1());
		theObjData.addField(
				"beneficiary_bank_branch_address_line_2",
					masterBeneficiary.getBranch_address_line_2());
		theObjData.addField("beneficiary_bank_branch_dom", masterBeneficiary.getBranch_dom());
		if (masterBeneficiary.getBranch_address_line_1().toString().isEmpty())
		{
			theObjData.addField("branch_address_flag", new StringField("N"));
		}
		if (!masterBeneficiary.getEmail_1().isNull())
		{
			if (!(BusinessCodes.N117_MT101.equals(masterBeneficiary.getProduct_type().getStringValue())
					|| BusinessCodes.N117_MT103
							.equals(masterBeneficiary.getProduct_type().getStringValue())))
			{
				theObjData.addField("bene_email_1", masterBeneficiary.getEmail_1());
			}
			else
			{
				theObjData.addField("bene_adv_email_no_send", masterBeneficiary.getEmail_1());
			}
		}
		if (!masterBeneficiary.getEmail_2().isNull())
		{
			if (!(BusinessCodes.N117_MT101.equals(masterBeneficiary.getProduct_type().getStringValue())
					|| BusinessCodes.N117_MT103
							.equals(masterBeneficiary.getProduct_type().getStringValue())))
			{
				theObjData.addField("bene_email_2", masterBeneficiary.getEmail_2());
			}
			else
			{
				theObjData.addField("bene_adv_email_no_send1", masterBeneficiary.getEmail_2());
			}
		}
		
		if(beneficiary.getCpty_bank_country().getValue()==null)
		{
			beneficiary.getCpty_bank_country().setValue(masterBeneficiary.getCountry().getValue());
		}
		//updating values for cnaps transactions
		if(BusinessCodes.N117_HVPS.equals(masterBeneficiary.getProduct_type().getStringValue())	
				|| BusinessCodes.N117_HVXB.equals(masterBeneficiary.getProduct_type().getStringValue())) {
			if (masterBeneficiary.getObjectData().contains("cnaps_bank_code"))
			{
				theObjData.addField(
						"cnaps_bank_code",
							masterBeneficiary.getObjectData().getField("cnaps_bank_code"));
			}
			if (masterBeneficiary.getObjectData().contains("cnaps_bank_name"))
			{
				theObjData.addField(
						"cnaps_bank_name",
							masterBeneficiary.getObjectData().getField("cnaps_bank_name"));
			}
			if (masterBeneficiary.getObjectData().contains("bo_account_currency"))
			{
				theObjData.addField(
						"bo_account_currency",
							masterBeneficiary.getObjectData().getField("bo_account_currency"));
			}
			if (masterBeneficiary.getObjectData().contains("mailing_address"))
			{
				theObjData.addField(
						"mailing_address",
							masterBeneficiary.getObjectData().getField("mailing_address"));
			}
			if (masterBeneficiary.getObjectData().contains("bene_nra_flag"))
			{
				theObjData.addField(
						"bene_nra_flag",
							masterBeneficiary.getObjectData().getField("bene_nra_flag"));
			}
		}
			if(beneficiary.getCpty_bank_country().getValue()==null)
		{
			beneficiary.getCpty_bank_country().setValue(masterBeneficiary.getCountry().getValue());
		}	
		updateIntermediaryBankDeatils(theObjData, masterBeneficiary);
	}

	/**
	 * This method update the intermediary Bank Details from the Beneficiary master.
	 *
	 * @param theObjData
	 * @param masterBeneficiary
	 */
	private static void updateIntermediaryBankDeatils(ObjectData theObjData,
			StaticAccount masterBeneficiary)
	{
		if (masterBeneficiary.getObjectData().contains(intermediary_bank_swift_bic_code))
		{
			theObjData.addField(
					intermediary_bank_swift_bic_code,
						masterBeneficiary.getObjectData().getField(intermediary_bank_swift_bic_code));
		}
		if (masterBeneficiary.getObjectData().contains(intermediary_bank_country))
		{
			theObjData.addField(
					intermediary_bank_country,
						masterBeneficiary.getObjectData().getField(intermediary_bank_country));
		}
		if (masterBeneficiary.getObjectData().contains(intermediary_bank_dom))
		{
			theObjData.addField(
					intermediary_bank_dom,
						masterBeneficiary.getObjectData().getField(intermediary_bank_dom));
		}
		if (masterBeneficiary.getObjectData().contains(intermediary_bank_name))
		{
			theObjData.addField(
					intermediary_bank_name,
						masterBeneficiary.getObjectData().getField(intermediary_bank_name));
		}
		if (masterBeneficiary.getObjectData().contains(intermediary_bank_address_line_1))
		{
			theObjData.addField(
					intermediary_bank_address_line_1,
						masterBeneficiary.getObjectData().getField(intermediary_bank_address_line_1));
		}
		if (masterBeneficiary.getObjectData().contains(intermediary_bank_address_line_2))
		{
			theObjData.addField(
					intermediary_bank_address_line_2,
						masterBeneficiary.getObjectData().getField(intermediary_bank_address_line_2));
		}
		if (masterBeneficiary.getObjectData().contains(intermediary_bank_clearing_code))
		{
			theObjData.addField(
					intermediary_bank_clearing_code,
						masterBeneficiary.getObjectData().getField(intermediary_bank_clearing_code));
		}
		if (masterBeneficiary.getObjectData().contains(intermediary_bank_clearing_code_desc))
		{
			theObjData.addField(
					intermediary_bank_clearing_code_desc,
						masterBeneficiary.getObjectData()
								.getField(intermediary_bank_clearing_code_desc));
		}
	}

	/**
	 * Method to return the cheque book request minimum and maximum configuration
	 *
	 * @return Map<String,String>
	 * @throws GTPException
	 */
	public static Map<String, String> getChequeBookMinMaxConfiguration() throws GTPException
	{
		Map<String, String> chequeConfigMap = new HashMap<String, String>();
		ParameterKey keys = new ParameterKey();
		keys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
		keys.setParm_id(Parameters.CHEQUE_BOOK_REQUEST_LIMIT);
		keys.setCompany_id(ParameterKey.KEY_NOT_SET);
		for (Iterator itr = ParameterData.retrieveBestMatchParameterSet(keys).iterator(); itr.hasNext();)
		{
			ParameterData paramData = (ParameterData) itr.next();
			chequeConfigMap
					.put(CHEQUE_BOOK_REQUEST_MIN, paramData.getData(ParameterData.PARAMETER_DATA_1));
			chequeConfigMap
					.put(CHEQUE_BOOK_REQUEST_MAX, paramData.getData(ParameterData.PARAMETER_DATA_2));
		}
		return chequeConfigMap;
	}

	/**
	 * Method to return the cheque book number range configuration
	 *
	 * @return Map<String,String>
	 * @throws GTPException
	 */
	public static Map<String, String> getChequeBookNumberRangeConfiguration() throws GTPException
	{
		Map<String, String> chequeConfigMap = new HashMap<String, String>();
		ParameterKey keys = new ParameterKey();
		keys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
		keys.setParm_id(Parameters.CHEQUE_NUMBER_RANGE);
		keys.setCompany_id(ParameterKey.KEY_NOT_SET);
		for (Iterator itr = ParameterData.retrieveBestMatchParameterSet(keys).iterator(); itr.hasNext();)
		{
			ParameterData paramData = (ParameterData) itr.next();
			chequeConfigMap
					.put(CHEQUE_BOOK_NUMBER_RANGE, paramData.getData(ParameterData.PARAMETER_DATA_1));
		}
		return chequeConfigMap;
	}

	/**
	 * Method to return the Minimum and maximum Offset information for
	 *
	 * @param bankAbbvName
	 * @return List<ParameterData>
	 * @throws GTPException
	 */
	public static List<ParameterData> getRecurringOffsetDetails(String bankAbbvName) throws GTPException
	{
		ParameterKey keys = new ParameterKey();
		keys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
		keys.setParm_id(Parameters.SO_START_DATE);
		keys.setCompany_id(ParameterKey.KEY_NOT_SET);
		keys.addKey(ParameterKey.PARAMETER_KEY_1, bankAbbvName);
		return ParameterData.retrieveAllParameterSet(keys);
	}

	/**
	 * Method to move the transaction date to current date if the transaction date is back dated
	 *
	 * @param theFile
	 * @param data
	 * @throws GTPException
	 */
	public static void moveTransactionDateToCurrentDate(FundTransferFile theFile, RunData data)
			throws GTPException
	{
		String subProductCode = theFile.getSub_product_code().toString();
		FundTransfer ft = (FundTransfer) theFile.getTransactionProduct();
		String recurringEnabled = ft.getObjectData().getField("recurring_payment_enabled") == null
				? BusinessCodes.N034_NO
				: ((StringField) ft.getObjectData().getField("recurring_payment_enabled"))
						.getStringValue();
		Calendar calenderCurrentDate = Calendar.getInstance();
		calenderCurrentDate.setTime(new Date());
		Utils.resetTimeToZero(calenderCurrentDate);
		if (BusinessCodes.N047_INTERNAL_TRANSFER.equals(subProductCode)
				|| BusinessCodes.N047_THIRD_PARTY_TRANSFER.equals(subProductCode)
					|| BusinessCodes.N047_DOMESTIC_TRANSFER.equals(subProductCode)
					||BusinessCodes.N047_INDIA_DOMESTIC_TRANSFER.equals(subProductCode)					
					|| BusinessCodes.N047_MT101.equals(subProductCode)
					|| BusinessCodes.N047_MT103.equals(subProductCode)
					|| BusinessCodes.N047_FI103.equals(subProductCode)
					|| BusinessCodes.N047_FI202.equals(subProductCode)
					|| BusinessCodes.N047_PICO.equals(subProductCode)
					|| BusinessCodes.N047_PIDD.equals(subProductCode))
		{
			if (!BusinessCodes.N034_YES.equals(recurringEnabled))
			{
				// Set the issue date to current date
				Timestamp issueDate = ft.getIss_date().getValue();
				issueDate.setTime(System.currentTimeMillis());
				// Only for MT101 there is request date
				if (BusinessCodes.N047_MT101.equals(subProductCode))
				{
					DateField requestDate = (DateField) ft.getObjectData().getField("request_date");
					Calendar calenderRequestDate = Calendar.getInstance();
					calenderRequestDate.setTime(requestDate.getValue());
					Utils.resetTimeToZero(calenderRequestDate);
					// set the request date to current date
					if (calenderRequestDate.before(calenderCurrentDate))
					{
						requestDate.setValue(new Timestamp(Calendar.getInstance().getTimeInMillis()));
					}
				}
			}
			else
			{
				DateField recurringStartDate = (DateField) ft.getObjectData()
						.getField("recurring_start_date");
				Calendar calenderRequestDate = Calendar.getInstance();
				calenderRequestDate.setTime(recurringStartDate.getValue());
				Utils.resetTimeToZero(calenderRequestDate);
				// Set the recurring start date to current date
				if (calenderRequestDate.before(calenderCurrentDate))
				{
					recurringStartDate.setValue(new Timestamp(Calendar.getInstance().getTimeInMillis()));
				}
			}
		}
		else if (BusinessCodes.N047_BILLP.equals(subProductCode)
				|| BusinessCodes.N047_BILLS.equals(subProductCode))
		{
			if (!BusinessCodes.N034_YES.equals(recurringEnabled))
			{
				// Set the issue date to current date
				Timestamp issueDate = ft.getIss_date().getValue();
				issueDate.setTime(System.currentTimeMillis());
			}
			else
			{
				DateField recurringStartDate = (DateField) ft.getObjectData()
						.getField("recurring_start_date");
				Calendar calenderRequestDate = Calendar.getInstance();
				calenderRequestDate.setTime(recurringStartDate.getValue());
				Utils.resetTimeToZero(calenderRequestDate);
				// Set the recurring start date to current date
				if (calenderRequestDate.before(calenderCurrentDate))
				{
					recurringStartDate.setValue(new Timestamp(Calendar.getInstance().getTimeInMillis()));
				}
			}
		}
		else if (BusinessCodes.N047_DDA.equals(subProductCode))
		{
			DateField recurringStartDate = (DateField) ft.getObjectData()
					.getField("recurring_start_date");
			Calendar calenderRequestDate = Calendar.getInstance();
			calenderRequestDate.setTime(recurringStartDate.getValue());
			Utils.resetTimeToZero(calenderRequestDate);
			// Set the recurring start date to current date
			if (calenderRequestDate.before(calenderCurrentDate))
			{
				recurringStartDate.setValue(new Timestamp(Calendar.getInstance().getTimeInMillis()));
			}
			DateField recurringEndDate = (DateField) ft.getObjectData().getField("end_date");
			Calendar calenderEndDate = Calendar.getInstance();
			calenderEndDate.setTime(recurringEndDate.getValue());
			Utils.resetTimeToZero(calenderEndDate);
			// Set the end date to current date
			if (calenderEndDate.before(calenderCurrentDate))
			{
				recurringEndDate.setValue(new Timestamp(Calendar.getInstance().getTimeInMillis()));
			}
		}
	}

	/**
	 * This method is for creating per bank enabled map.It is applicable only for Multibank. This method
	 * will create an xml which later will be used to create the Map in XSl.It uses parameter call to get
	 * the recurring enabled per bank
	 *
	 * @param productCode
	 * @param subProductCode
	 * @param compAbbvName
	 * @return
	 * @throws GTPException
	 */
	public static StringBuilder recurringEnabledPerBank(String productCode, String subProductCode,
			int companyId, StringBuilder xmlBuilder) throws GTPException
	{
			GTPCompany company = GTPSecurity.getCompany(companyId);
			GTPCompany ownerCompany = GTPSecurity.getCompany(company.getOwner_id());
			if (BusinessCodes.N010_BANK_GROUP.equals(ownerCompany.getType()))
			{
				CompanySet relatedBanks = GTPSecurity.getRelations(company);
				Iterator itr = relatedBanks.elements();
				xmlBuilder.append("<per_bank_recurrings>");
				while (itr.hasNext())
				{
					GTPCompany tmpCompany = (GTPCompany) itr.next();
					ParameterKey keys = new ParameterKey();
					keys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
					keys.setParm_id(Parameters.SO_RECURRING_PAYMENT);
					keys.setCompany_id(ParameterKey.KEY_NOT_SET);
					keys.addKey(ParameterKey.PARAMETER_KEY_1, tmpCompany.getAbbv_name());
					keys.addKey(ParameterKey.PARAMETER_KEY_2, productCode);
					keys.addKey(ParameterKey.PARAMETER_KEY_3, subProductCode);
					for (Iterator iterator = ParameterData.retrieveBestMatchParameterSet(keys)
							.iterator(); iterator.hasNext();)
					{
						ParameterData paramData = (ParameterData) iterator.next();
						xmlBuilder.append("<per_bank_recurring>");
						String recurringFlag = paramData.getData(ParameterData.PARAMETER_DATA_1);
						xmlBuilder.append("<bank>");
						xmlBuilder.append(tmpCompany.getAbbv_name());
						xmlBuilder.append("</bank>");
						xmlBuilder.append("<flag>").append(recurringFlag).append("</flag>");
						xmlBuilder.append("</per_bank_recurring>");
					}
				}
				xmlBuilder.append("</per_bank_recurrings>");
			}
		return xmlBuilder;
	}

	public static String remittancDetails(TransactionProductFile theFile, RunData data)
			throws GTPException
	{
		boolean retreivePerBank = DefaultResourceProvider.FT_FR_PER_BANK;
		int companyId = ((GTPUser) data.getUser()).getCompanyId();
		if(retreivePerBank)
		{
			String bankAbbvName = Utils.getBankAbbvName(data);
			String companyIdStr = Utils.getBankIdFromBankAbbvName(bankAbbvName);
			companyId = StringUtils.isNotEmpty(companyIdStr) ? Integer.parseInt(companyIdStr) : companyId;
		}
		StringBuilder xmlBuffer = new StringBuilder();
		ListComparator tmpComparator = null;
		tmpComparator = new ListComparator("code_val", "long_desc", true);
		ListElementSet tmpSet = CodeData.retrieveCodeData(
				data,
					DefaultResourceProvider.BRANCH_CODE,
					String.valueOf(companyId),
					"*",
					"*",
					Parameters.FI_REMITTANCE_DESCRIPTION,
					((GTPUser) data.getUser()).getLanguage(),
					tmpComparator,null);
		String codeValue = null;
		String codeDescription = null;
		for (Iterator itr = tmpSet.elements(); itr.hasNext();)
		{
			ListElement element = (ListElement) itr.next();
			codeValue = (String) element.getData("code_val", "");
			codeDescription = (String) element.getData("long_desc", "");
			xmlBuffer.append("<remittance_reason>");
			xmlBuffer.append("<remittance_description>")
					.append(codeDescription)
					.append("</remittance_description>");
			xmlBuffer.append("<remittance_code>").append(codeValue).append("</remittance_code>");
			xmlBuffer.append("</remittance_reason>");
		}
		return xmlBuffer.toString();
	}

	/**
	 * Populates the Clearing code and Iban codes while loading the page
	 *
	 * @param theFile
	 * @throws GTPException
	 */
	public static void setClearingCodesAndIbanCodes(FundTransferFile theFile) throws GTPException
	{
		String subProductCode = theFile.getSub_product_code().toString();
		if (BusinessCodes.N047_MT101.equals(subProductCode)
				|| BusinessCodes.N047_MT103.equals(subProductCode)
					|| BusinessCodes.N047_FI103.equals(subProductCode)
					|| BusinessCodes.N047_FI202.equals(subProductCode))
		{
			XMLTextField clearingCodes = (XMLTextField) BulkFieldFactory
					.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
			clearingCodes.setValue(Utils.getClearingCodes());
			clearingCodes.setName(TechnicalResourceProvider.CLEARING_CODE);
			theFile.getPresentationFields()
					.addField(TechnicalResourceProvider.CLEARING_CODE, clearingCodes);
			XMLTextField ibanCodes = (XMLTextField) BulkFieldFactory
					.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
			ibanCodes.setValue(Utils.getIbanCodes());
			ibanCodes.setName(TechnicalResourceProvider.IBAN_CODE);
			theFile.getPresentationFields().addField(TechnicalResourceProvider.IBAN_CODE, ibanCodes);
		}
	}

	public static String transferProposalDetails(TransactionProductFile theFile, RunData data)
			throws GTPException
	{
		StringBuilder xmlBuffer = new StringBuilder();
		ListComparator tmpComparator = null;
		tmpComparator = new ListComparator("code_val", "long_desc", true);
		String productCode = theFile.getProduct_code().getStringValue();
		String subProductCode = theFile.getSub_product_code().getStringValue();
		ListElementSet tmpSet = CodeData.retrieveCodeData(
				data,
					DefaultResourceProvider.BRANCH_CODE,
					String.valueOf(((GTPUser) data.getUser()).getCompanyId()),
					productCode,
					subProductCode,
					Parameters.TRANSFER_PURPOSE,
					((GTPUser) data.getUser()).getLanguage(),
					tmpComparator,null);
		String codeValue = null;
		String codeDescription = null;
		for (Iterator itr = tmpSet.elements(); itr.hasNext();)
		{
			ListElement element = (ListElement) itr.next();
			codeValue = (String) element.getData("code_val", "");
			codeDescription = (String) element.getData("long_desc", "");
			xmlBuffer.append("<transfer_purpose_details>");
			xmlBuffer.append("<transfer_purpose_description>")
					.append(codeDescription)
					.append("</transfer_purpose_description>");
			xmlBuffer.append("<transfer_purpose_code>")
					.append(codeValue)
					.append("</transfer_purpose_code>");
			xmlBuffer.append("</transfer_purpose_details>");
		}
		return xmlBuffer.toString();
	}

	/**
	 * Updates the recurring payment details into the TransactionProductFile file instance
	 *
	 * @throws GTPException
	 */
	public static void updateRecurringPaymentDetails(TransactionProductFile theFile, RunData data)
			throws GTPException
	{
		StringBuilder xmlBuffer = new StringBuilder();
		ParameterKey keys = new ParameterKey();
		keys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
		keys.setParm_id(Parameters.SO_RECURRING_PAYMENT);
		keys.setCompany_id(ParameterKey.KEY_NOT_SET);
		keys.addKey(ParameterKey.PARAMETER_KEY_1, theFile.getMain_bank_abbv_name().getValue());
		for (Iterator itr = ParameterData.retrieveAllParameterSet(keys).iterator(); itr.hasNext();)
		{
			ParameterData paramData = (ParameterData) itr.next();
			String subProdType = paramData.getKeys().getKey(ParameterKey.PARAMETER_KEY_3);
			String recurringFlag = paramData.getData(ParameterData.PARAMETER_DATA_1);
			xmlBuffer.append("<recurring_product>");
			xmlBuffer.append("<sub_prod_type>").append(subProdType).append("</sub_prod_type>");
			xmlBuffer.append("<flag>").append(recurringFlag).append("</flag>");
			xmlBuffer.append("</recurring_product>");
		}
		XMLTextField recurringField = (XMLTextField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
		recurringField.setValue(xmlBuffer.toString());
		recurringField.setName("recurring_payment");
		theFile.getPresentationFields().addField("recurring_payment", recurringField);
		StringBuilder xmlFrequencyBuffer = new StringBuilder();
		keys = new ParameterKey();
		keys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
		keys.setParm_id(Parameters.SO_FREQUENCY);
		xmlBuffer.setLength(0);
		if (GTPSecurity.isGroupCustomer(data))
		{
			GTPCompany corporate = GTPSecurity.getCompany(theFile.getCompany_id().getValue());
			CompanySet banks = GTPSecurity.getRelations(corporate);
			Iterator iter = banks.elements();
			while (iter.hasNext())
			{
				GTPCompany bank = (GTPCompany) iter.next();
				keys.addKey(ParameterKey.PARAMETER_KEY_1, bank.getAbbv_name());
				xmlFrequencyBuffer.append("<frequency_per_bank>");
				xmlFrequencyBuffer.append("<bank>").append(bank.getAbbv_name()).append("</bank>");
				for (Iterator itr = ParameterData.retrieveAllParameterSet(keys).iterator(); itr
						.hasNext();)
				{
					ParameterData paramData = (ParameterData) itr.next();
					String frequency = paramData.getKeys().getKey(ParameterKey.PARAMETER_KEY_2);
					String extDateFlag = paramData.getData(ParameterData.PARAMETER_DATA_1);
					String lastDayFlag = paramData.getData(ParameterData.PARAMETER_DATA_2);
					String transferLimit = paramData.getData(ParameterData.PARAMETER_DATA_3);
					xmlFrequencyBuffer.append("<frequency_mode>");
					xmlFrequencyBuffer.append("<frequency_type>")
							.append(frequency)
							.append("</frequency_type>");
					xmlFrequencyBuffer.append("<bank_abbv_name>")
							.append(bank.getAbbv_name())
							.append("</bank_abbv_name>");
					xmlFrequencyBuffer.append("<exact_flag>")
							.append(extDateFlag)
							.append("</exact_flag>");
					xmlFrequencyBuffer.append("<last_flag>").append(lastDayFlag).append("</last_flag>");
					xmlFrequencyBuffer.append("<transfer_limit>")
							.append(transferLimit)
							.append("</transfer_limit>");
					xmlFrequencyBuffer.append("</frequency_mode>");
				}
				xmlFrequencyBuffer.append("</frequency_per_bank>");
				for (Iterator itr = getRecurringOffsetDetails(bank.getAbbv_name()).iterator(); itr
						.hasNext();)
				{
					ParameterData paramData = (ParameterData) itr.next();
					String subProdTypeOffset = paramData.getKeys().getKey(ParameterKey.PARAMETER_KEY_3);
					String minimumOffset = paramData.getData(ParameterData.PARAMETER_DATA_1);
					String maximumOffset = paramData.getData(ParameterData.PARAMETER_DATA_2);
					xmlBuffer.append("<offset>");
					xmlBuffer.append("<bank>");
					xmlBuffer.append(bank.getAbbv_name());
					xmlBuffer.append("</bank>");
					xmlBuffer.append("<sub_prod_type_offset>")
							.append(subProdTypeOffset)
							.append("</sub_prod_type_offset>");
					xmlBuffer.append("<minimum_offset>")
							.append(minimumOffset)
							.append("</minimum_offset>");
					xmlBuffer.append("<maximum_offset>")
							.append(maximumOffset)
							.append("</maximum_offset>");
					xmlBuffer.append("</offset>");
				}
			}
		}
		else
		{
			for (Iterator itr = getRecurringOffsetDetails(theFile.getMain_bank_abbv_name().getValue())
					.iterator(); itr.hasNext();)
			{
				ParameterData paramData = (ParameterData) itr.next();
				String subProdTypeOffset = paramData.getKeys().getKey(ParameterKey.PARAMETER_KEY_3);
				String minimumOffset = paramData.getData(ParameterData.PARAMETER_DATA_1);
				String maximumOffset = paramData.getData(ParameterData.PARAMETER_DATA_2);
				xmlBuffer.append("<offset>");
				xmlBuffer.append("<sub_prod_type_offset>")
						.append(subProdTypeOffset)
						.append("</sub_prod_type_offset>");
				xmlBuffer.append("<minimum_offset>").append(minimumOffset).append("</minimum_offset>");
				xmlBuffer.append("<maximum_offset>").append(maximumOffset).append("</maximum_offset>");
				xmlBuffer.append("</offset>");
			}
			keys.addKey(ParameterKey.PARAMETER_KEY_1, theFile.getMain_bank_abbv_name().getValue());
			for (Iterator itr = ParameterData.retrieveAllParameterSet(keys).iterator(); itr.hasNext();)
			{
				ParameterData paramData = (ParameterData) itr.next();
				String frequency = paramData.getKeys().getKey(ParameterKey.PARAMETER_KEY_2);
				String extDateFlag = paramData.getData(ParameterData.PARAMETER_DATA_1);
				String lastDayFlag = paramData.getData(ParameterData.PARAMETER_DATA_2);
				String transferLimit = paramData.getData(ParameterData.PARAMETER_DATA_3);
				xmlFrequencyBuffer.append("<frequency_mode>");
				xmlFrequencyBuffer.append("<frequency_type>")
						.append(frequency)
						.append("</frequency_type>");
				xmlFrequencyBuffer.append("<exact_flag>").append(extDateFlag).append("</exact_flag>");
				xmlFrequencyBuffer.append("<last_flag>").append(lastDayFlag).append("</last_flag>");
				xmlFrequencyBuffer.append("<transfer_limit>")
						.append(transferLimit)
						.append("</transfer_limit>");
				xmlFrequencyBuffer.append("</frequency_mode>");
			}
		}
		XMLTextField frequencyField = (XMLTextField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
		frequencyField.setValue(xmlFrequencyBuffer.toString());
		frequencyField.setName("frequency");
		theFile.getPresentationFields().addField("frequency", frequencyField);
		XMLTextField offsetField = (XMLTextField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
		offsetField.setValue(xmlBuffer.toString());
		offsetField.setName("start_dt_offset");
		theFile.getPresentationFields().addField("start_dt_offset", offsetField);
	}

	/**
	 * Validates Holiday and CutOff Time <br/>
	 * It validates the transaction date is valid against Holiday, Cutoff dates After validation, make
	 * the Transaction Post Dated based on the guard condition ('doPostDatedEnabled') and importantly if
	 * it is of future date.
	 *
	 * @param theFile
	 * @param data
	 * @param doPostDatedEnabled
	 * @return the true if the date is valid against the Holiday, Cutoff otherwise false.
	 * @throws GTPException
	 * @throws NumberFormatException
	 * @throws ParseException
	 * @throws UnknownCurrencyException
	 * @throws RateNotFoundException
	 */
	public static boolean validateHolidayCutOffAndSetPostDatedFlag(FundTransferFile theFile,
			RunData data, boolean doPostDatedEnabled) throws GTPException, NumberFormatException,
			ParseException, UnknownCurrencyException, RateNotFoundException
	{
		boolean isValid = true;
		String subProductCode = theFile.getSub_product_code().toString();
		FundTransfer ft = (FundTransfer) theFile.getTransactionProduct();
		GTPUser user = (GTPUser) data.getUser();
		GTPCompany company = GTPSecurity.getCompany(user.getCompany_abbv_name());
		String recurringEnabled = ft.getObjectData().getField("recurring_payment_enabled") == null
				? BusinessCodes.N034_NO
				: ((StringField) ft.getObjectData().getField("recurring_payment_enabled"))
						.getStringValue();
		String clearingCode = ft.getObjectData().contains(TechnicalResourceProvider.CLEARING_IFSC_CODE) ? ft.getObjectData().getField(TechnicalResourceProvider.CLEARING_IFSC_CODE).getStringValue() : "";
		CutOffTime cutOffTime;
		String bankAbbvName = "";
		bankAbbvName = Utils.getBankAbbvnameFromTransaction(theFile, company);
		String subscriptionCode = LargeParameterKey.KEY_NOT_SET;
		if (!(user.getEntities().isEmpty()))
		{
			// Get Entity from Entity Abbv Name
			Entity entity = new Entity();
			entity.retrieve(company.getIdAsString(), theFile.getEntity().getStringValue());
			// Get the subscription code from subscription package
			if (entity.getPackage_id().getValue() != null)
			{
				SubscriptionPackageFile spackage = new SubscriptionPackageFile();
				spackage.retriveByPackgeId(entity.getPackage_id().getValue());
				subscriptionCode = spackage.getSubscriptionPackage()
						.getSubscription_code()
						.getStringValue();
			}
		}
		String userBankTimeZone = null;
		if ((bankAbbvName != null) && StringUtils.isNotBlank(bankAbbvName))
		{
			GTPCompany bank = GTPSecurity.getCompany(bankAbbvName);
			userBankTimeZone = (!StringUtils.isEmpty(bank.getTimeZone())) ? bank.getTimeZone()
					: userBankTimeZone;
		}
		else
		{
			userBankTimeZone = String.valueOf(data.getSession().getAttribute(
					TechnicalResourceProvider.SESSION_USER_BANK_TIME_ZONE));
		}
		String subProductCodeBC = subProductCode;
		// call the service to get the businessCalendar
		BusinessCalendar businessCalendar = HolidaysAndCutOff.getBusinessCalendar(
				bankAbbvName,
					null,
					theFile.getCur_code().getStringValue(),
					BusinessCodes.N001_FT,
					subProductCodeBC);
		if(StringUtils.isEmpty(clearingCode))
		{
			cutOffTime = HolidaysAndCutOff.getCutOffTime(
					bankAbbvName,
						null,
						theFile.getCur_code().getStringValue(),
						BusinessCodes.N001_FT,
						subProductCodeBC,
						subscriptionCode,
						theFile.getAmt().getValue());
		}
		else
		{
			if(TechnicalResourceProvider.NEFT_TYPE.equals(clearingCode))
			{
				clearingCode = BusinessCodes.N503_NEFT;
			}
			else
			{
				clearingCode = BusinessCodes.N503_RTGS;
			}
			
			cutOffTime = ((HolidaysAndCutOffService) TurbineServices.getInstance()
					.getService(HolidaysAndCutOffService.SERVICE_NAME)).getCutOffTime(
							bankAbbvName,
								null,
								theFile.getCur_code().getStringValue(),
								BusinessCodes.N001_FT,
								subProductCodeBC,
								subscriptionCode,
								theFile.getAmt().getValue(),
								clearingCode);
		}
		Calendar currentCalendar = Calendar.getInstance();
		currentCalendar = DateUtils.truncate(currentCalendar, Calendar.DATE);
		// removed the code for holiday cut off check as it is not yet implemented for multi bank
		// scenario
		if ((BusinessCodes.N047_INTERNAL_TRANSFER.equals(subProductCode)
				|| BusinessCodes.N047_THIRD_PARTY_TRANSFER.equals(subProductCode)
					|| BusinessCodes.N047_DOMESTIC_TRANSFER.equals(subProductCode)
					||BusinessCodes.N047_INDIA_DOMESTIC_TRANSFER.equals(subProductCode)
					||BusinessCodes.N047_SINGAPORE_DOMESTIC_TRANSFER.equals(subProductCode)
					||BusinessCodes.N047_HK_RTGS.equals(subProductCode)
					|| BusinessCodes.N047_MT101.equals(subProductCode)
					|| BusinessCodes.N047_MT103.equals(subProductCode)
					|| BusinessCodes.N047_FI103.equals(subProductCode)
					|| BusinessCodes.N047_FI202.equals(subProductCode)
					|| BusinessCodes.N047_PICO.equals(subProductCode)
					|| BusinessCodes.N047_PIDD.equals(subProductCode)
					|| BusinessCodes.N047_BILLP.equals(subProductCode)
					|| BusinessCodes.N047_BILLS.equals(subProductCode)
					|| BusinessCodes.N047_BANKB.equals(subProductCode)
					|| isCodeExist(theFile, company)))
		{
			// Get the Auto Forward date for the Transfer Date and set it
			Calendar inputCalendar = Calendar.getInstance();
			if (!BusinessCodes.N034_YES.equals(recurringEnabled))
			{
					if (FU_MFSUB_PRODUCT.equals(subProductCodeBC)) {
					inputCalendar.setTime(new Date(ft.getAppl_date().getValue().getTime()));
				} else {
				inputCalendar.setTime(new Date(ft.getIss_date().getValue().getTime()));
				}
				isValid = HolidaysAndCutOff.getHolidayAndCutOffTimeStatus(
						businessCalendar,
							cutOffTime,
							inputCalendar,
							userBankTimeZone);
				if (doPostDatedEnabled && isValid && inputCalendar.after(currentCalendar))
				{
					ft.getObjectData().addField("post_dated", new StringField("Y"));
				}
				else
				{
					ft.getObjectData().addField("post_dated", new StringField("N"));
				}
				// Only for MT101 there is request date
				if (BusinessCodes.N047_MT101.equals(subProductCode))
				{
					// Get the Auto Forward date for the Request Date and set it
					Calendar requestCalendar = Calendar.getInstance();
					DateField dateField = (DateField) ft.getObjectData().getField("request_date");
					requestCalendar.setTime(new Date(dateField.getValue().getTime()));
					isValid = HolidaysAndCutOff.getHolidayAndCutOffTimeStatus(
							businessCalendar,
								cutOffTime,
								requestCalendar,
								userBankTimeZone);
					if (doPostDatedEnabled && isValid && inputCalendar.after(currentCalendar))
					{
						ft.getObjectData().addField("post_dated", new StringField("Y"));
					}
					else
					{
						ft.getObjectData().addField("post_dated", new StringField("N"));
					}
				}
			}
			else
			{
				DateField dateField = (DateField) ft.getObjectData().getField("recurring_start_date");
				inputCalendar.setTime(new Date(dateField.getValue().getTime()));
				isValid = HolidaysAndCutOff.getHolidayAndCutOffTimeStatus(
						businessCalendar,
							cutOffTime,
							inputCalendar,
							userBankTimeZone);
				if (doPostDatedEnabled && isValid && inputCalendar.after(currentCalendar))
				{
					ft.getObjectData().addField("post_dated", new StringField("Y"));
				}
				else
				{
					ft.getObjectData().addField("post_dated", new StringField("N"));
				}
			}
		}
		else if (BusinessCodes.N047_DDA.equals(subProductCode))
		{
			// Get the Auto Forward date for the Request Date and set it
			Calendar startCalendar = Calendar.getInstance();
			DateField dateField = (DateField) ft.getObjectData().getField("start_date");
			startCalendar.setTime(new Date(dateField.getValue().getTime()));
			isValid = HolidaysAndCutOff.getHolidayAndCutOffTimeStatus(
					businessCalendar,
						cutOffTime,
						startCalendar,
						userBankTimeZone);
			if (isValid)
			{
				Calendar endCalendar = Calendar.getInstance();
				dateField = (DateField) ft.getObjectData().getField("end_date");
				endCalendar.setTime(new Date(dateField.getValue().getTime()));
				isValid = HolidaysAndCutOff.getHolidayAndCutOffTimeStatus(
						businessCalendar,
							cutOffTime,
							endCalendar,
							userBankTimeZone);
			}
			if (doPostDatedEnabled && isValid && startCalendar.after(currentCalendar))
			{
				ft.getObjectData().addField("post_dated", new StringField("Y"));
			}
			else
			{
				ft.getObjectData().addField("post_dated", new StringField("N"));
			}
		}
		return isValid;
	}

	/**
	 * Validates request date and processing date <br/>
	 * The request date should always be greater than or equal to the processing date.
	 */
	public static boolean validateRequestDateAndProcessingDate(FundTransferFile theFile, RunData data)
			throws NumberFormatException
	{
		boolean isValid = true;
		String subProductCode = theFile.getSub_product_code().toString();
		FundTransfer ft = (FundTransfer) theFile.getTransactionProduct();
		String recurringEnabled = ft.getObjectData().getField("recurring_payment_enabled") == null
				? BusinessCodes.N034_NO
				: ((StringField) ft.getObjectData().getField("recurring_payment_enabled"))
						.getStringValue();
		// Only when recurring payment option is not selected and the product is MT101 there is a request
		// date and processing date.
		if (!BusinessCodes.N034_YES.equals(recurringEnabled)
				&& BusinessCodes.N047_MT101.equals(subProductCode))
		{
			Timestamp request_date = ((DateField) ft.getObjectData().getField("request_date"))
					.getValue();
			Timestamp proccessing_date = ft.getIss_date().getValue();
			Timestamp application_date = ft.getAppl_date().getValue();
			int compareProcAndAppDate = proccessing_date.compareTo(application_date);
			int compareReqAndAppDate = request_date.compareTo(application_date);
			int compareReqAndProcDate = request_date.compareTo(proccessing_date);
			if ((compareProcAndAppDate < 0) || (compareReqAndAppDate < 0) || (compareReqAndProcDate < 0))
			{
				isValid = false;
			}
		}
		return isValid;
	}

	/*
	 * comparing only the date with hhmmss
	 */
	private static long dateDifferenceTillSecond(Calendar endDate, Calendar beginDate)
	{
		Calendar truncatedBegin = (Calendar) beginDate.clone();
		Calendar truncatedEnd = (Calendar) endDate.clone();
		truncatedBegin.set(Calendar.MILLISECOND, 0);
		truncatedEnd.set(Calendar.MILLISECOND, 0);
		long differenceInMillis = truncatedEnd.getTime().getTime() - truncatedBegin.getTime().getTime();
		return differenceInMillis;
	}

	/**
	 * This method builds the auto-forwad information (original issuedateand time and forwarded
	 * dateandtime) to be audited.
	 *
	 * @param inputCalendar
	 * @param updatedCalendar
	 * @return Auditable Item of Autoforward Information
	 */
	private static Auditable getAutoForwardAuditItem(Calendar inputCalendar, Calendar updatedCalendar, TimeZone bankTz)
	{
		AuditItem item = new AutoForwardAuditItem();
		item.getItem_id1().setValue("AUTOFORWARD INFORMATION");
		item.getItem_id2().setValue("AUTOFORWARD INFORMATION");
		item.getType().setValue(BusinessCodes.N087_AUTOFORWARD);
		StringBuilder buffer = new StringBuilder();
		String inputCalendarTimeStr = "";
		String updatedCalendarTimeStr = "";
		if (null != inputCalendar)
		{
			inputCalendarTimeStr = Utils.transformNiceDateWithTimeZone(new Timestamp(inputCalendar.getTime().getTime()), bankTz);
		}
		if (null != updatedCalendar)
		{
			updatedCalendarTimeStr = Utils.transformNiceDateWithTimeZone(new Timestamp(updatedCalendar.getTime().getTime()), bankTz);
		}
		buffer.append("Original Vale Date/Processing Date".toUpperCase())
				.append(": ")
				.append(inputCalendarTimeStr)
				.append("\n");
		buffer.append("Forwarded Vale Date/Processing Date".toUpperCase())
				.append(": ")
				.append(updatedCalendarTimeStr)
				.append("\n");
		item.getContext().setValue(buffer.toString());
		return item;
	}

	private static void getChequeBookMinMaxConfigurationMultibank(String productCode, int companyId,
			StringBuilder xmlBuffer, GTPCompany company) throws GTPException
	{
		CompanySet relatedBanks = GTPSecurity.getRelations(company);
		Iterator itr = relatedBanks.elements();
		xmlBuffer.append("<per_bank_cheques_min_max>");
		while (itr.hasNext())
		{
			GTPCompany tmpCompany = (GTPCompany) itr.next();
			ParameterKey keys = new ParameterKey();
			keys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
			keys.setParm_id(Parameters.CHEQUE_BOOK_REQUEST_LIMIT);
			keys.setCompany_id(ParameterKey.KEY_NOT_SET);
			keys.addKey(ParameterKey.PARAMETER_KEY_1, tmpCompany.getAbbv_name());
			for (Iterator iterator = ParameterData.retrieveBestMatchParameterSet(keys)
					.iterator(); iterator.hasNext();)
			{
				ParameterData paramData = (ParameterData) iterator.next();
				xmlBuffer.append("<per_bank>");
				xmlBuffer.append("<bank>").append(tmpCompany.getAbbv_name()).append("</bank>");
				xmlBuffer.append("<min_request>")
						.append(paramData.getData(ParameterData.PARAMETER_DATA_1))
						.append("</min_request>");
				xmlBuffer.append("<max_request>")
						.append(paramData.getData(ParameterData.PARAMETER_DATA_2))
						.append("</max_request>");
				xmlBuffer.append("</per_bank>");
			}
		}
		xmlBuffer.append("</per_bank_cheques_min_max>");
	}

	private static Map<String, String> getChequeBookNumberConfigurationMultibank(String productCode,
			int companyId, GTPCompany company) throws GTPException
	{
		CompanySet relatedBanks = GTPSecurity.getRelations(company);
		Iterator itr = relatedBanks.elements();
		Map<String, String> chequeConfigMap = new HashMap<String, String>();
		while (itr.hasNext())
		{
			GTPCompany tmpCompany = (GTPCompany) itr.next();
			ParameterKey keys = new ParameterKey();
			keys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
			keys.setParm_id(Parameters.CHEQUE_NUMBER_RANGE);
			keys.setCompany_id(ParameterKey.KEY_NOT_SET);
			keys.addKey(ParameterKey.PARAMETER_KEY_1, tmpCompany.getAbbv_name());
			for (Iterator iterator = ParameterData.retrieveBestMatchParameterSet(keys)
					.iterator(); iterator.hasNext();)
			{
				ParameterData paramData = (ParameterData) iterator.next();
				String bankName = tmpCompany.getAbbv_name();
				/*
				 * String bankName = tmpCompany.getAbbv_name(); String chequeNum =
				 * paramData.getData(ParameterData.PARAMETER_DATA_1); if
				 * (!chequeConfigMap.containsKey(bankName)) { chequeConfigMap.put(bankName, new
				 * ArrayList<String>()); } chequeConfigMap.get(bankName).add(chequeNum);
				 */
				chequeConfigMap.put(bankName, paramData.getData(ParameterData.PARAMETER_DATA_1));
			}
		}
		return chequeConfigMap;
	}

	/**
	 * Get Recurring payment setup for the product and subproduct
	 *
	 * @param productCode
	 * @param subProductCode
	 * @param bankAbbvName
	 * @return
	 * @throws GTPException
	 */
	public static List<ParameterData> getRecurringPayment(String productCode, String subProductCode,
			String bankAbbvName) throws GTPException
	{
		ParameterKey keys = new ParameterKey();
		keys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
		keys.setParm_id(Parameters.SO_RECURRING_PAYMENT);
		keys.setCompany_id(ParameterKey.KEY_NOT_SET);
		keys.addKey(ParameterKey.PARAMETER_KEY_1, bankAbbvName);
		keys.addKey(ParameterKey.PARAMETER_KEY_2, productCode);
		keys.addKey(ParameterKey.PARAMETER_KEY_3, subProductCode);
		return ParameterData.retrieveBestMatchParameterSet(keys);
	}

	/**
	 * This method checks product code and sub product code exist in code date or not.
	 *
	 * @param theFile
	 * @param company
	 * @throws GTPBusinessValidationException
	 */
	public static boolean isCodeExist(FundTransferFile theFile, GTPCompany company)
			throws GTPBusinessValidationException
	{
		boolean isCodeExist = false;
		ListComparator tmpComparator = null;
		String subProductCode = theFile.getSub_product_code().toString();
		tmpComparator = new ListComparator("code_val", "long_desc", true);
		ListElementSet tmpSet;
		try
		{
			tmpSet = CodeData.retrieveCodeData(
					DefaultResourceProvider.BRANCH_CODE,
						company.getIdAsString(),
						theFile.getProduct_code().getValue(),
						subProductCode,
						"N047",
						company.getLanguage(),
						tmpComparator,
						true,
						null);
			if (tmpSet.size() > 0)
			{
				isCodeExist = true;
			}
			else
			{
				isCodeExist = false;
			}
		}
		catch (GTPException e)
		{
			throw new GTPBusinessValidationException(
					"Invalid Code data for Product and sub product code (N047)",
					ErrorCodes.FT_ERROR_036,e);
		}
		return isCodeExist;
	}

	/**
	 * @param theObjData
	 * @param masterBeneficiary
	 * @param beneficiary
	 */
	public static void fillBeneficiaryWithMasterBeneficiaryDetails(ObjectData theObjData,
			StaticAccount masterBeneficiary, TemplateCounterparty beneficiary)
	{
		beneficiary.getCounterparty_act_no().setValue(masterBeneficiary.getAccount_no().getValue());
		beneficiary.getCounterparty_act_iso_code().setValue(masterBeneficiary.getIso_code().getValue());
		beneficiary.getCounterparty_name().setValue(masterBeneficiary.getCounterparty_name().getValue());
		beneficiary.getCounterparty_address_line_1()
				.setValue(masterBeneficiary.getAddress_line_1().getValue());
		beneficiary.getCounterparty_address_line_2()
				.setValue(masterBeneficiary.getAddress_line_2().getValue());
		beneficiary.getCounterparty_dom().setValue(masterBeneficiary.getDom().getValue());
		beneficiary.getCpty_bank_name().setValue(masterBeneficiary.getBank_name().getValue());
		beneficiary.getCpty_bank_address_line_1()
				.setValue(masterBeneficiary.getBank_address_line_1().getValue());
		beneficiary.getCpty_bank_address_line_2()
				.setValue(masterBeneficiary.getBank_address_line_2().getValue());
		beneficiary.getCpty_bank_dom().setValue(masterBeneficiary.getBank_dom().getValue());
		beneficiary.getCpty_bank_code().setValue(masterBeneficiary.getBank_code().getValue());
		beneficiary.getCpty_bank_country().setValue(masterBeneficiary.getBank_country().getValue());
		beneficiary.getCpty_branch_name().setValue(masterBeneficiary.getBranch_name().getValue());
		beneficiary.getCpty_branch_address_line_1()
				.setValue(masterBeneficiary.getBranch_address_line_1().getValue());
		beneficiary.getCpty_branch_address_line_2()
				.setValue(masterBeneficiary.getBranch_address_line_2().getValue());
		beneficiary.getCpty_branch_dom().setValue(masterBeneficiary.getBranch_dom().getValue());
		beneficiary.getCpty_branch_code().setValue(masterBeneficiary.getBrch_code().getValue());
		beneficiary.getCpty_bank_swift_bic_code()
				.setValue(masterBeneficiary.getBank_iso_code().getValue());
		beneficiary.getCounterparty_cur_code().setValue(masterBeneficiary.getCur_code().getValue());
		theObjData.addField("pre_approved_dttm", masterBeneficiary.getModified_dttm());
		theObjData.addField("pre_approved_status", masterBeneficiary.getPre_approved());
		theObjData.addField(
				"beneficiary_bank_branch_address_line_1",
					masterBeneficiary.getBranch_address_line_1());
		theObjData.addField(
				"beneficiary_bank_branch_address_line_2",
					masterBeneficiary.getBranch_address_line_2());
		theObjData.addField("beneficiary_bank_branch_dom", masterBeneficiary.getBranch_dom());
		if (masterBeneficiary.getBranch_address_line_1().toString().isEmpty())
		{
			theObjData.addField("branch_address_flag", new StringField("N"));
		}
		if (!masterBeneficiary.getEmail_1().isNull())
		{
			if (!(BusinessCodes.N117_MT101.equals(masterBeneficiary.getProduct_type().getStringValue())
					|| BusinessCodes.N117_MT103
							.equals(masterBeneficiary.getProduct_type().getStringValue())))
			{
				theObjData.addField("bene_email_1", masterBeneficiary.getEmail_1());
			}
			else
			{
				theObjData.addField("bene_adv_email_no_send", masterBeneficiary.getEmail_1());
			}
		}
		if (!masterBeneficiary.getEmail_2().isNull())
		{
			if (!(BusinessCodes.N117_MT101.equals(masterBeneficiary.getProduct_type().getStringValue())
					|| BusinessCodes.N117_MT103
							.equals(masterBeneficiary.getProduct_type().getStringValue())))
			{
				theObjData.addField("bene_email_2", masterBeneficiary.getEmail_2());
			}
			else
			{
				theObjData.addField("bene_adv_email_no_send1", masterBeneficiary.getEmail_2());
			}
		}
		
	
			if(beneficiary.getCpty_bank_country().getValue()==null)
			{
				beneficiary.getCpty_bank_country().setValue(masterBeneficiary.getCountry().getValue());
			}
		
		updateIntermediaryBankDeatils(theObjData, masterBeneficiary);
	}

	public static void fetchTemplateID(FundTransferFile theFile) throws GTPException
	{
		final String SQL_FETCH_TEMPLATE_BENE_MODIFIED_DTTM = "SELECT TIME_VALUE FROM GTP_TEMPLATE_OBJECTDATA WHERE TEMPLATE_ID = ? and name = 'pre_approved_dttm'";
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		try
		{
			// Get a connection to the db
			con = PoolBrokerService.getConnection();
			// Execute the query
			stmt = con.prepareStatement(SQL_FETCH_TEMPLATE_BENE_MODIFIED_DTTM);
			stmt.setString(1, theFile.getFundTransfer().getTemplate_id().getStringValue());
			rset = stmt.executeQuery();
			while (rset.next())
			{
				theFile.getFundTransfer()
						.getObjectData()
						.addField("pre_approved_dttm", (BulkField) rset.getTimestamp(1));
			}
			stmt.close();
			stmt = null;
		}
		catch (Exception e)
		{
			throw new GTPException(null, "Error while fetching from template objectdata.", e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
	}

	public static void validateCreditAccountAccess(FundTransferFile file, GTPUser user)
			throws GTPBusinessValidationException
	{
		// Validating the Credit Account in the case of Internal transfer
		UserAccountSet userAccounts = user.getAccounts();
		Account creditAccount = null;
		Counterparty counterParty = (file.getListOfCounterparties().get(0));
		if ((counterParty != null) && (counterParty.getCounterparty_act_no() != null))
		{
			for (Iterator<Account> ite = userAccounts.getAccounts().values().iterator(); ite.hasNext()
					&& (creditAccount == null);)
			{
				Account account = ite.next();
				if (counterParty.getCounterparty_act_no()
						.getValue()
						.equals(account.getAccount_no().getValue())
						&& counterParty.getCounterparty_cur_code()
								.getValue()
								.equals(account.getCur_code().getValue()))
				{
					creditAccount = account;
				}
			}
			if (creditAccount == null)
			{
				StringBuilder logMsg = new StringBuilder("Product Validator, bill, credit account: ")
						.append(Obfuscation.obfuscate(counterParty.getCounterparty_act_no().getValue()))
						.append(" does not exist: ")
						.append(Obfuscation.obfuscate(counterParty.getCounterparty_act_no().getValue()))
						.append(" in the context of product: ")
						.append(file.getRef_id().getValue())
						.append(" (")
						.append(file.getCompany_id().getValue())
						.append(").");
				throw new GTPBusinessValidationException(logMsg.toString(), ErrorCodes.FT_ERROR_003,
						new Object[]
						{ Obfuscation.obfuscate(counterParty.getCounterparty_act_no().getValue()),
								file.getRef_id().getValue() });
			}
		}
	}

	/**
	 * Resets the FX rate related data from Portal DB
	 *
	 * @param file FundTransferFile
	 * @param data
	 */
	public static void resetFXRates(RunData data, FundTransferFile file, String language)
			throws GTPBusinessValidationException
	{
		FundTransfer ft = file.getFundTransfer();
		String fromCurrency = ft.getFt_cur_code().getValue();
		BigDecimal amt = ft.getFt_amt().getValue();
		String toCurrency = ft.getApplicant_act_cur_code().getValue();
		String bankAbbvName = file.getMain_bank_abbv_name().getValue();
		String exchangeRate = "";
		int rateType = -1;
		String subProdCode = ft.getSub_product_code().getStringValue();
		List<String> excludedSubProdCodes = new ArrayList<String>();
		excludedSubProdCodes.add(BusinessCodes.N047_PIDD);
		excludedSubProdCodes.add(BusinessCodes.N047_PICO);
		BigDecimal convertedAmt = amt;
		BigDecimal toleranceRate = null;
		BigDecimal toleranceEquiAmount = null;
		/*
		 * Modification for CIB Exchange Rate Validation in this From Currency is
		 * Applicant Account Currency And To Currency is FT Cur Code
		 */
		if (!toCurrency.equals("EGP")) {
			resetFXRatesCIB(data, file, language);
			return;
		}
		try
		{
			if (StringUtils.isNotEmpty(fromCurrency)
					&& StringUtils.isNotEmpty(toCurrency)
						&& fromCurrency.equals(toCurrency))
			{
				return;
			}
			String fxRateType = null;
			if (ft.getObjectData().getField("fx_rates_type") != null)
			{
				fxRateType = ft.getObjectData().getField("fx_rates_type").getStringValue();
			}
			if (FX_RATE_TYPE_CONTRACT.equals(fxRateType)
					&& StringUtils.isNotBlank(subProdCode)
						&& !(excludedSubProdCodes.contains(subProdCode)))
			{
				validateFXContractDetails(file,data);
			}
			// Getting Rate object based on from/to currencies
			Rate rate = CurrencyData.getRate(fromCurrency, toCurrency, bankAbbvName);
			if (rate != null)
			{
				if (rate.getMid_tt_rate().getValue() != null)
				{
					rate.getMid_tt_rate()
							.setValue(
									rate.getMid_tt_rate()
											.getValue()
											.setScale(RATE_SCALE_SEVEN, ROUNDING_MODE));
					exchangeRate = rate.getMid_tt_rate().getValue().toString();
				}
				rateType = rate.getRateType();
			}
			BigDecimal exchangeRateValue = new BigDecimal(exchangeRate);
			if (rate != null
					&& (rateType == BUY_RATE_TYPE || rateType == CROSS_RATE_TYPE)
						&& exchangeRate.length() > 0
						&& Double.parseDouble(exchangeRate) != 0.0)
			{
				convertedAmt = amt.multiply(new BigDecimal(exchangeRate))
						.setScale(RATE_SCALE_TWO, ROUNDING_MODE);
			}
			else if (rate != null
					&& (rateType == SELL_RATE_TYPE)
						&& exchangeRate.length() > 0
						&& Double.parseDouble(exchangeRate) != 0.0)
			{
				convertedAmt = amt
						.divide(
								new BigDecimal(exchangeRate),
									RATE_SCALE_TWO,
									DefaultResourceProvider.ROUNDING_MODE)
						.setScale(RATE_SCALE_TWO, ROUNDING_MODE);
		
				exchangeRate = String.valueOf(new BigDecimal(1).divide(exchangeRateValue, RATE_SCALE_SEVEN, ROUNDING_MODE));
			}
			if (ft.getObjectData().getField("fx_exchange_rate") != null)
			{
				ft.getObjectData().getField("fx_exchange_rate").setValue(exchangeRate, language);
			}
			else if (exchangeRate != null)
			{
				DecimalField field = new DecimalField(new BigDecimal(exchangeRate));
				field.setName("fx_exchange_rate");
				field.setOwner(ft);
				ft.getObjectData().addField("fx_exchange_rate", field);
			}
			if (ft.getObjectData().getField("fx_exchange_rate_cur_code") != null)
			{
				ft.getObjectData().getField("fx_exchange_rate_cur_code").setValue(toCurrency, language);
			}
			else if (StringUtils.isNotEmpty(toCurrency) && exchangeRate != null)
			{
				StringField field = new StringField(3);
				field.setValue(toCurrency);
				field.setName("fx_exchange_rate_cur_code");
				field.setOwner(ft);
				ft.getObjectData().addField("fx_exchange_rate_cur_code", field);
			}
			if (ft.getObjectData().getField("fx_exchange_rate_amt") != null)
			{
				((AmountField) ft.getObjectData().getField("fx_exchange_rate_amt"))
						.setValue(convertedAmt.toString(), language);
			}
			else if (exchangeRate != null)
			{
				AmountField field = new AmountField("fx_exchange_rate_cur_code");
				field.setValue(convertedAmt);
				field.setName("fx_exchange_rate_amt");
				field.setOwner(ft);
				ft.getObjectData().addField("fx_exchange_rate_amt", field);
			}
			// Retrieve the tolerance related data
			StringBuilder fxRateXML = Utils.getProductsFXBankParametersForMultiBank(
					data,
						BusinessCodes.N001_FT,
						ft.getSub_product_code().getValue());
			String indicator = Utils.getValueFromXml(fxRateXML.toString(), "tolerance_disp_ind");
			if ("Y".equals(indicator))
			{
				toleranceRate = calculateToleranceRate(fxRateXML.toString(), exchangeRate, rateType);
				if (file.getFundTransfer().getObjectData().contains("fx_tolerance_rate")
						&& !"".equals(file.getFundTransfer().getObjectData().getField("fx_tolerance_rate").getStringValue()))
				{
					BigDecimal fx_tolerance_rate = (BigDecimal) file.getFundTransfer()
							.getObjectData()
							.getField("fx_tolerance_rate")
							.getValue();
					BigDecimal fx_exchange_rate = (BigDecimal) ft.getObjectData()
							.getField("fx_exchange_rate")
							.getValue();
					if ((fx_tolerance_rate.compareTo(toleranceRate) > 0
							&& fx_tolerance_rate.compareTo(fx_exchange_rate) < 0)
							|| (fx_tolerance_rate.compareTo(toleranceRate) < 0
									&& fx_tolerance_rate.compareTo(fx_exchange_rate) > 0))
					{
						toleranceRate = fx_tolerance_rate;
					}
				}
				if (toleranceRate != null)
				{
					if (rateType == BUY_RATE_TYPE || rateType == CROSS_RATE_TYPE)
					{
						toleranceEquiAmount = amt.multiply(toleranceRate)
								.setScale(RATE_SCALE_TWO, ROUNDING_MODE);
					}
					else if (rateType == SELL_RATE_TYPE)
					{
						toleranceEquiAmount = amt.divide(toleranceRate, RATE_SCALE_TWO, ROUNDING_MODE)
								.setScale(RATE_SCALE_TWO, ROUNDING_MODE);
					}
					if (ft.getObjectData().getField("fx_tolerance_rate") != null)
					{
						ft.getObjectData()
								.getField("fx_tolerance_rate")
								.setValue(toleranceRate.toString(), language);
					}
					else
					{
						DecimalField field = new DecimalField(toleranceRate);
						field.setName("fx_tolerance_rate");
						field.setOwner(ft);
						ft.getObjectData().addField("fx_tolerance_rate", field);
					}
					if (ft.getObjectData().getField("fx_tolerance_rate_cur_code") != null)
					{
						ft.getObjectData()
								.getField("fx_tolerance_rate_cur_code")
								.setValue(toCurrency, language);
					}
					else
					{
						StringField field = new StringField(3);
						field.setValue(toCurrency);
						field.setName("fx_tolerance_rate_cur_code");
						field.setOwner(ft);
						ft.getObjectData().addField("fx_tolerance_rate_cur_code", field);
					}
					if (ft.getObjectData().getField("fx_tolerance_rate_amt") != null
							&& toleranceEquiAmount != null)
					{
						((AmountField) ft.getObjectData().getField("fx_tolerance_rate_amt"))
								.setValue(toleranceEquiAmount.toString(), language);
					}
					else
					{
						AmountField field = new AmountField("fx_tolerance_rate_cur_code");
						field.setValue(toleranceEquiAmount);
						field.setName("fx_tolerance_rate_amt");
						field.setOwner(ft);
						ft.getObjectData().addField("fx_tolerance_rate_amt", field);
					}
				}
			}
		}
		catch (GTPBusinessValidationException e)
		{
			throw e;
		}
		catch (Exception e)
		{
			LOG.warn("Resetting FX rates failed due to: " + e.getMessage(), e);
		}
	}

	public static void setBeneChangedFieldsForDraftMode(String language, FundTransferFile pendingFile,
			StaticAccount masterBeneficiary, ObjectData theObj)
	{
		Counterparty beneficiary = pendingFile.getListOfCounterparties().get(0);
		if (BusinessCodes.N034_NO.equals(masterBeneficiary.getActive_flag().getStringValue()))
		{
			setBeneChangedAndNoLongerValidFields(
					pendingFile,
						Localization.getGTPString(language, "ON_SUBMIT_PAB_INACTIVE_MESSAGE"));
		}
		else if (BusinessCodes.N034_YES.equals(
				pendingFile.getFundTransfer()
						.getObjectData()
						.getField("applicant_act_pab")
						.getStringValue())
				&& BusinessCodes.N034_NO.equals(masterBeneficiary.getPre_approved().getStringValue()))
		{
			setBeneChangedAndNoLongerValidFields(
					pendingFile,
						Localization.getGTPString(language, "ON_SUBMIT_NON_PAB_MESSAGE"));
		}
		else
		{
			setBeneChangedFields(
					pendingFile,
						Localization
								.getGTPString(language, "ON_SUBMIT_PAB_CHANGED_MESSAGE_EDIT_SCREEN"));
			fillBeneficiaryWithMasterBeneficiaryDetails(theObj, masterBeneficiary, beneficiary);
		}
	}

	public static void setBeneChangedFieldsForViewMode(ObjectData theObj,
			StaticAccount masterBeneficiary, Counterparty beneficiary)
	{
		if(masterBeneficiary.getAccount_id().getValue() != null) {
		 fillBeneficiaryWithMasterBeneficiaryDetails(theObj, masterBeneficiary, beneficiary);
		}
		// Handle notify email here
		if (theObj.contains(NOTIFY_BENEFICIARY)
				&& BusinessCodes.N034_YES.equals(theObj.getField(NOTIFY_BENEFICIARY).getStringValue())
					&& theObj.contains(NOTIFY_BENEFICIARY_CHOICE)
					&& DEFAULT_EMAIL.equals(theObj.getField(NOTIFY_BENEFICIARY_CHOICE).getStringValue()))
		{
			StringField email = (StringField) BulkFieldFactory
					.newAdditionalField(BulkFieldFactory.TYPE_STRING);
			if (!masterBeneficiary.getEmail_1().isNull()
					&& StringUtils.isNotBlank(masterBeneficiary.getEmail_1().getValue()))
			{
				email = masterBeneficiary.getEmail_1();
			}
			else if (!masterBeneficiary.getEmail_2().isNull()
					&& StringUtils.isNotBlank(masterBeneficiary.getEmail_2().getValue()))
			{
				email = masterBeneficiary.getEmail_2();
			}
			theObj.addField(NOTIFY_BENEFICIARY_EMAIL, email);
		}
	}

	public static void setBeneChangedFields(FundTransferFile pendingFile, String message)
	{
		StringField messageField = (StringField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_STRING);
		messageField.setValue(message);
		StringField modifiedBeneMessage = (StringField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_STRING);
		modifiedBeneMessage.setValue(BusinessCodes.N034_YES);
		pendingFile.getPresentationFields().addField(modifiedBeneficiary, modifiedBeneMessage);
		pendingFile.getPresentationFields().addField(messageString, messageField);
	}

	public static void setBeneChangedAndNoLongerValidFields(FundTransferFile pendingFile, String message)
	{
		setBeneChangedFields(pendingFile, message);
		// removing bene details , as its not valid.
		pendingFile.getListOfCounterparties().clear();
		pendingFile.getProduct().getCur_code().reset();
		pendingFile.getProduct().getAmt().reset();
		StringField emptyAdditionalField = (StringField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_STRING);
		if (BusinessCodes.N034_NO.equals(
				pendingFile.getFundTransfer()
						.getObjectData()
						.getField("applicant_act_pab")
						.getStringValue()))
		{
			pendingFile.getProduct().getObjectData().addField("pre_approved", emptyAdditionalField);
		}
		pendingFile.getProduct().getObjectData().addField("pre_approved_dttm", emptyAdditionalField);
		pendingFile.getProduct().getObjectData().addField("pre_approved_status", emptyAdditionalField);
		pendingFile.getProduct().getObjectData().addField("cnaps_bank_code", emptyAdditionalField);
		pendingFile.getProduct().getObjectData().addField("cnaps_bank_name", emptyAdditionalField);
		pendingFile.getProduct().getObjectData().addField("bene_email_1", emptyAdditionalField);
		pendingFile.getProduct()
				.getObjectData()
				.addField("bene_adv_email_no_send", emptyAdditionalField);
		pendingFile.getProduct().getObjectData().addField("bene_email_2", emptyAdditionalField);
		pendingFile.getProduct()
				.getObjectData()
				.addField("bene_adv_email_no_send1", emptyAdditionalField);
		pendingFile.getProduct().getObjectData().addField(NOTIFY_BENEFICIARY, emptyAdditionalField);
		pendingFile.getProduct()
				.getObjectData()
				.addField(NOTIFY_BENEFICIARY_EMAIL, emptyAdditionalField);
		pendingFile.getProduct()
				.getObjectData()
				.addField(NOTIFY_BENEFICIARY_CHOICE, emptyAdditionalField);
		pendingFile.getProduct().getObjectData().addField("beneficiary_mode", emptyAdditionalField);
		deleteIntermediaryBankDetails(pendingFile);
	}

	public static boolean hasBeneChanged(DateField beneficiaryLastModifiedDate, String pre_approved,
			DateField pre_approved_dttm)
	{
		return StringUtils.isNotEmpty(pre_approved)
				&& !FundTransferUtils.dateEqual(pre_approved_dttm, beneficiaryLastModifiedDate);
	}

	/**
	 * Calculate the FX tolerance rate
	 *
	 * @param fxRateXML fx rate xml
	 * @param exchangeRate FX rate
	 * @param rateType rate type (BUY/SELL/CROSS)
	 * @return final tolerance rate
	 * @throws Exception any exception while performing the calculation
	 */
	public static BigDecimal calculateToleranceRate(String fxRateXML, String exchangeRate, int rateType)
			throws Exception
	{
		BigDecimal toleranceRate = null;
		String tolerancePercent = Utils.getValueFromXml(fxRateXML, "tolerance_percentage");
		if ((tolerancePercent != null) && (tolerancePercent.length() > 0))
		{
			BigDecimal subCalc = new BigDecimal(exchangeRate)
					.multiply(BigDecimal.valueOf(Double.parseDouble(tolerancePercent) / 100));
			if ((rateType == BUY_RATE_TYPE) || (rateType == CROSS_RATE_TYPE))
			{
				toleranceRate = new BigDecimal(exchangeRate).subtract(subCalc)
						.setScale(RATE_SCALE_SEVEN, ROUNDING_MODE);
			}
			else if (rateType == SELL_RATE_TYPE)
			{
				toleranceRate = new BigDecimal(exchangeRate).add(subCalc)
						.setScale(RATE_SCALE_SEVEN, ROUNDING_MODE);
			}
		}
		return toleranceRate;
	}

	/**
	 * Validates the FX Contract details based on the user input.
	 *
	 * @param file FundTransferFile
	 * @throws GTPBusinessValidationException if any one of the validation fails like contract currency
	 *             code doesn't match with beneficiary currency code or total utilize amount exceeds the
	 *             allowed amount, etc.
	 */
	public static void validateFXContractDetails(FundTransferFile file,RunData data) throws GTPBusinessValidationException
	{
		FundTransfer ft = file.getFundTransfer();

		String fxRateType = ft.getObjectData().getField("fx_rates_type").getStringValue();
		if (!FX_RATE_TYPE_CONTRACT.equals(fxRateType))
		{
			LOG.info("Can't validate FX contract details since fx rate is not of contract type.");
			return;
		}
		
		int noOfContracts =  Utils.getNoOfContracts((TransactionProductFile)file,data);
		
		String tnxCurrCode = ft.getFt_cur_code().getValue();
		String fxTotalUtiliseCurCode = ft.getObjectData()
				.getField("fx_total_utilise_cur_code")
				.getStringValue();
		AmountField totalContractAmt = (AmountField) ft.getObjectData().getField("fx_total_utilise_amt");
		String contractCurCode1 = ft.getObjectData()
				.getField("fx_contract_nbr_cur_code_1")
				.getStringValue();
		
		BigDecimal tnxAmt = ft.getFt_amt().getValue();

		AmountField temp = new AmountField(contractCurCode1);
        temp.setValue(BigDecimal.ZERO);
        
		
		for(int i=1;i<=noOfContracts;i++)
		{
			
		String fx_contract_cur_field = "fx_contract_nbr_cur_code_"+i;
		String contractCurCode = ft.getObjectData()
				.getField(fx_contract_cur_field)
				.getStringValue();
		
		if(StringUtils.isBlank(contractCurCode)||!contractCurCode.equals(tnxCurrCode)
				|| StringUtils.isBlank(fxTotalUtiliseCurCode) || !fxTotalUtiliseCurCode.equals(tnxCurrCode))
		{
			throw new GTPBusinessValidationException(
					"FT Validator, FX Contract currency code invalid", ErrorCodes.FT_ERROR_099);
		}
		
		String fx_contract_amt_field = "fx_contract_nbr_amt_"+i;
		AmountField contractAmt = (AmountField)ft.getObjectData().getField(fx_contract_amt_field);
		temp = temp.addAmount(contractAmt);
	
		}
		
		if (totalContractAmt.getValue() != null)
		{
			temp = temp.substractAmount(totalContractAmt);
		}
		// subtract from total , which should become zero
		BigDecimal tempZero = new BigDecimal(temp.getValue().intValue());

		
		for (int i=1;i<=noOfContracts;i++)
		{
			String fx_contract_amt_field = "fx_contract_nbr_amt_"+i;
			AmountField contractAmt = (AmountField)ft.getObjectData().getField(fx_contract_amt_field);

			
			if ((null != contractAmt.getValue() && tnxAmt.compareTo(contractAmt.getValue()) < 0)
				|| tnxAmt.compareTo(totalContractAmt.getValue()) < 0
						|| !BigDecimal.ZERO.equals(tempZero))
			{
				throw new GTPBusinessValidationException(
						"FT Validator, FX Contract amounts were manipulated", ErrorCodes.FT_ERROR_101);
			}
		}


	}
	

/**
	 * Validates Holiday and CutOff Time <br/>
	 * It validates the transaction date is valid against Holiday, Cutoff dates After validation, make
	 * the Transaction Post Dated based on the guard condition ('doPostDatedEnabled') and importantly if
	 * it is of future date.
	 *
	 * @param theFile
	 * @param data
	 * @param doPostDatedEnabled
	 * @return the true if the date is valid against the Holiday, Cutoff otherwise false.
	 * @throws GTPException
	 * @throws NumberFormatException
	 * @throws ParseException
	 * @throws UnknownCurrencyException
	 * @throws RateNotFoundException 
	 */
	public static boolean validateHolidayCutOffAndSetPostDatedFalg(FundTransferFile theFile,
			RunData data, boolean doPostDatedEnabled) throws GTPException, NumberFormatException,
			ParseException, UnknownCurrencyException, RateNotFoundException
	{
		boolean isValid = true;
		String subProductCode = theFile.getSub_product_code().toString();
		FundTransfer ft = (FundTransfer) theFile.getTransactionProduct();
		GTPUser user = (GTPUser) data.getUser();
		GTPCompany company = GTPSecurity.getCompany(user.getCompany_abbv_name());
		String bankAbbvName = "";
		CutOffTime	 cutOffTime;
		String clearingCode= ft.getObjectData().contains(TechnicalResourceProvider.CLEARING_IFSC_CODE) ? ft.getObjectData().getField(TechnicalResourceProvider.CLEARING_IFSC_CODE).getStringValue() : "";
		String recurringEnabled = ft.getObjectData().getField("recurring_payment_enabled") == null ? BusinessCodes.N034_NO
				: ((StringField) ft.getObjectData().getField("recurring_payment_enabled")).getStringValue();
		GTPCompany bank = GTPSecurity
				.getCompany(theFile.getIssuing_Bank().getAbbv_name().getStringValue());
		String userBankTimeZone = String.valueOf(
				data.getSession().getAttribute(TechnicalResourceProvider.SESSION_USER_BANK_TIME_ZONE));
		if (bank != null)
		{
			userBankTimeZone = (StringUtils.isNotBlank(bank.getTimeZone())) ? bank.getTimeZone()
					: userBankTimeZone;
		}
		// If bank user then bank is his company else get the bank for the user's company
		
		bankAbbvName = bank.getAbbv_name();
		
		String subscriptionCode = LargeParameterKey.KEY_NOT_SET;
		if (user.getEntities().size() > 0)
		{
			// Get Entity from Entity Abbv Name
			Entity entity = new Entity();
			entity.retrieve(company.getIdAsString(), theFile.getEntity().getStringValue());

			// Get the subscription code from subscription package
			if (entity.getPackage_id().getValue() != null)
			{
				SubscriptionPackageFile spackage = new SubscriptionPackageFile();
				spackage.retriveByPackgeId(entity.getPackage_id().getValue());
				subscriptionCode = spackage.getSubscriptionPackage()
						.getSubscription_code()
						.getStringValue();
			}
		}
		/*// Convert the amount to Base Currency
		BigDecimal convertedAmount = CurrencyData.convertAmount(
				theFile.getAmt().getValue(),
					theFile.getCur_code().getStringValue(),
					CurrencyData.getPivotCurrency().getIso_code().getStringValue(),
					bankAbbvName);*/
		String subProductCodeBC = subProductCode;
		// call the service to get the businessCalendar
		BusinessCalendar businessCalendar = HolidaysAndCutOff.getBusinessCalendar(
				bankAbbvName,
					null,
					theFile.getCur_code().getStringValue(),
					BusinessCodes.N001_FT,
					subProductCodeBC);
		if(StringUtils.isEmpty(clearingCode))
		{
		 cutOffTime = HolidaysAndCutOff.getCutOffTime(
				bankAbbvName,
					null,
					theFile.getCur_code().getStringValue(),
					BusinessCodes.N001_FT,
					subProductCodeBC,
					subscriptionCode,
					theFile.getAmt().getValue());
		}
		else
		{
			if(TechnicalResourceProvider.NEFT_TYPE.equals(clearingCode))
			{
				clearingCode = BusinessCodes.N503_NEFT;
			}
			else
			{
				clearingCode = BusinessCodes.N503_RTGS;
			}
			
			cutOffTime = ((HolidaysAndCutOffService) TurbineServices.getInstance()
					.getService(HolidaysAndCutOffService.SERVICE_NAME)).getCutOffTime(
							bankAbbvName,
								null,
								theFile.getCur_code().getStringValue(),
								BusinessCodes.N001_FT,
								subProductCodeBC,
								subscriptionCode,
								theFile.getAmt().getValue(),
								clearingCode);
		}
      
		Calendar currentCalendar = Calendar.getInstance();
		currentCalendar = DateUtils.truncate(currentCalendar, Calendar.DATE);

		// removed the code for holiday cut off check as it is not yet implemented for multi bank
		// scenario
		if (BusinessCodes.N047_INTERNAL_TRANSFER.equals(subProductCode)
				|| BusinessCodes.N047_THIRD_PARTY_TRANSFER.equals(subProductCode)
					|| BusinessCodes.N047_DOMESTIC_TRANSFER.equals(subProductCode)
					||BusinessCodes.N047_INDIA_DOMESTIC_TRANSFER.equals(subProductCode)
					||BusinessCodes.N047_SINGAPORE_DOMESTIC_TRANSFER.equals(subProductCode)
					||BusinessCodes.N047_HK_RTGS.equals(subProductCode)
					|| BusinessCodes.N047_MT101.equals(subProductCode)
					|| BusinessCodes.N047_MT103.equals(subProductCode)
					|| BusinessCodes.N047_FI103.equals(subProductCode)
					|| BusinessCodes.N047_FI202.equals(subProductCode)
					|| BusinessCodes.N047_PICO.equals(subProductCode)
					|| BusinessCodes.N047_PIDD.equals(subProductCode)
					|| BusinessCodes.N047_BILLP.equals(subProductCode)
					|| BusinessCodes.N047_BILLS.equals(subProductCode)
					/*|| BusinessCodes.N047_TRADE_OUTGOING_TRANSFER.equals(subProductCode)
					|| BusinessCodes.N047_TRADE_INTERNAL_TRANSFER.equals(subProductCode)*/
					|| isCodeExist(theFile, company))
		{
			// Get the Auto Forward date for the Transfer Date and set it
			Calendar inputCalendar = Calendar.getInstance();
			if (!BusinessCodes.N034_YES.equals(recurringEnabled))
			{
				inputCalendar.setTime(new Date(ft.getIss_date().getValue().getTime()));

				isValid = HolidaysAndCutOff.getHolidayAndCutOffTimeStatus(
						businessCalendar,
							cutOffTime,
							inputCalendar, userBankTimeZone);
				if (doPostDatedEnabled && isValid && inputCalendar.after(currentCalendar))
				{
					ft.getObjectData().addField("post_dated", new StringField("Y"));
				}
				else
				{
					ft.getObjectData().addField("post_dated", new StringField("N"));
				}
				// Only for MT101 there is request date
				if (BusinessCodes.N047_MT101.equals(subProductCode))
				{
					// Get the Auto Forward date for the Request Date and set it
					Calendar requestCalendar = Calendar.getInstance();
					DateField dateField = (DateField) ft.getObjectData().getField("request_date");
					requestCalendar.setTime(new Date(dateField.getValue().getTime()));
					isValid = HolidaysAndCutOff.getHolidayAndCutOffTimeStatus(
							businessCalendar,
								cutOffTime,
								requestCalendar, userBankTimeZone);
					if (doPostDatedEnabled && isValid && inputCalendar.after(currentCalendar))
					{
						ft.getObjectData().addField("post_dated", new StringField("Y"));
					}
					else
					{
						ft.getObjectData().addField("post_dated", new StringField("N"));
					}
				}
			}
			else
			{
				DateField dateField = (DateField) ft.getObjectData().getField("recurring_start_date");
				inputCalendar.setTime(new Date(dateField.getValue().getTime()));
				isValid = HolidaysAndCutOff.getHolidayAndCutOffTimeStatus(
						businessCalendar,
							cutOffTime,
							inputCalendar, bankAbbvName);
				if (doPostDatedEnabled && isValid && inputCalendar.after(currentCalendar))
				{
					ft.getObjectData().addField("post_dated", new StringField("Y"));
				}
				else
				{
					ft.getObjectData().addField("post_dated", new StringField("N"));
				}
			}

		}
		else if (BusinessCodes.N047_DDA.equals(subProductCode))
		{
			// Get the Auto Forward date for the Request Date and set it
			Calendar startCalendar = Calendar.getInstance();
			DateField dateField = (DateField) ft.getObjectData().getField("start_date");
			startCalendar.setTime(new Date(dateField.getValue().getTime()));
			isValid = HolidaysAndCutOff.getHolidayAndCutOffTimeStatus(
					businessCalendar,
						cutOffTime,
						startCalendar, bankAbbvName);
			if (isValid)
			{
				Calendar endCalendar = Calendar.getInstance();
				dateField = (DateField) ft.getObjectData().getField("end_date");
				endCalendar.setTime(new Date(dateField.getValue().getTime()));
				isValid = HolidaysAndCutOff.getHolidayAndCutOffTimeStatus(
						businessCalendar,
							cutOffTime,
							endCalendar, bankAbbvName);
			}

			if (doPostDatedEnabled && isValid && startCalendar.after(currentCalendar))
			{
				ft.getObjectData().addField("post_dated", new StringField("Y"));
			}
			else
			{
				ft.getObjectData().addField("post_dated", new StringField("N"));
			}
		}
		return isValid;
	}

	public static String validateMUPSMandatoryFields(FundTransferFile theFile, String language)
	{
		String errorMessage = null;
		ObjectData objectData = theFile.getFundTransfer().getObjectData();
		String clearingCode = objectData.getField("clearing_code").toString();
		String descrAddressLine1 = objectData.getField("mups_description_address_line_1") != null ? objectData.getField("mups_description_address_line_1").toString():"";
		String descrAddressLine2 = objectData.getField("mups_description_address_line_2") != null ?objectData.getField("mups_description_address_line_2").toString():"";
		String descrAddressLine3 = objectData.getField("mups_description_address_line_3") != null ?objectData.getField("mups_description_address_line_3").toString():"";
		String descrAddressLine4 = objectData.getField("mups_description_address_line_4") != null ?objectData.getField("mups_description_address_line_4").toString():"";
		String ifscCode = theFile.getListOfCounterparties().get(0).getCpty_bank_swift_bic_code().getValue();
		String codeValue = null;
		boolean isValid = true;
		
		long ftamtfield = DefaultResourceProvider.MUPS_RTGS_MINIMUM_ALLOWED_AMOUNT;	
		Long.toString(ftamtfield);
		
		if((!clearingCode.isEmpty()) && clearingCode.equals("NEFT")) {
			codeValue = BusinessCodes.N503_NEFT;
		}
		else {
			codeValue = BusinessCodes.N503_RTGS;
		}
		
		if(!getIfscDetails(ifscCode, codeValue)) {
			
			if(codeValue.equals(BusinessCodes.N503_NEFT)) {
				errorMessage = Localization
						.getFormattedString(language, "INVALID_IFSC_CODE_FOR_NEFT", null);
			}
			else {
				errorMessage = Localization
						.getFormattedString(language, "INVALID_CODE_FOR_RTGS", null);
			}
		}

		if(errorMessage == null) {
			if (!descrAddressLine1.isEmpty())
			{
					isValid = Utils.performRegexValidation(descrAddressLine1,
								DefaultResourceProvider.getResource("MUPS_DESCRIPTION_VALIDATION_REGEX"));
					if(!isValid) {
						return errorMessage = Localization
							.getFormattedString(language, "INVALID_MUPS_DESCRITPION_REGEX_LINE_1", null);
					}
			}
			if(!descrAddressLine2.isEmpty()) {
					isValid = Utils.performRegexValidation(descrAddressLine2,
							DefaultResourceProvider.getResource("MUPS_DESCRIPTION_VALIDATION_REGEX"));
					if(!isValid) {
						return errorMessage = Localization
								.getFormattedString(language, "INVALID_MUPS_DESCRITPION_REGEX_LINE_2", null);
					}
			}
			if(!descrAddressLine3.isEmpty()) {
				isValid = Utils.performRegexValidation(descrAddressLine3,
						DefaultResourceProvider.getResource("MUPS_DESCRIPTION_VALIDATION_REGEX"));
				if(!isValid) {
					return errorMessage = Localization
						.getFormattedString(language, "INVALID_MUPS_DESCRITPION_REGEX_LINE_3", null);
					}
				}
			if(!descrAddressLine4.isEmpty()) {
				isValid = Utils.performRegexValidation(descrAddressLine4,
						DefaultResourceProvider.getResource("MUPS_DESCRIPTION_VALIDATION_REGEX"));
				if(!isValid) {
					return errorMessage = Localization
							.getFormattedString(language, "INVALID_MUPS_DESCRITPION_REGEX_LINE_4", null);
					}
				}
			}
		
		return errorMessage;
	}						
	
	/*
	 * Method to check the IFSC code in param table 
	 * */
	public static boolean getIfscDetails(String ifscCode, String clearingCode)
	{
		PreparedStatement pstmt = null;
		Connection con = null;
		ResultSet rset = null;
		StringBuilder query = new StringBuilder();
		List<Object> bindVarList = new ArrayList<Object>();
 
		try
		{
			con = PoolBrokerService.getConnection();
			query.append(SQL_IFSC_CODES);
			if(BusinessCodes.N503_NEFT.equals(clearingCode)) {
				query.append(" and key_2 = ? ");
			}else
			{
				query.append(" and key_3 = ? ");
			}
			bindVarList.add(Parameters.IFSC_CODE_MUPS);
			if(ifscCode != null) {
					bindVarList.add(ifscCode.toUpperCase());
			}
			else {
					bindVarList.add(ifscCode);
			}
			bindVarList.add(clearingCode);
			
			pstmt = con.prepareStatement(query.toString());
			Utils.bindValueToPreparedStatement(pstmt, bindVarList);
			
			rset = pstmt.executeQuery();
			
			if(!rset.next()) {
				return false;
			}
			
		}
		catch (Exception e)
		{
			LOG.error("Couldnt retrieve paramdata for param id: P701");
			return false;
		}
		finally
		{
			Utils.closeResources(con, pstmt, rset);
		}
		return true;
	}
	
	/*
	 * Method to check the IFSC code in param table 
	 * This is method is required to differentiate between MT103 and MUPS since in bulk upload we have
	 * same field for bic code and ifsc code
	 * */
	public static boolean ifscExists(String ifscCode)
	{
		ParameterKey pkey = new ParameterKey();
		pkey.setParm_id(Parameters.IFSC_CODE_MUPS);
		pkey.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
		pkey.setCompany_id("*");
		pkey.addKey(ParameterKey.PARAMETER_KEY_1, ifscCode);
		
		try
		{
			List<ParameterData> pDatas = ParameterData.retrieveAllParameterSet(pkey);
			if (!pDatas.isEmpty())
			{			
				return true;
			}
		}
		catch (GTPException e)
		{
			LOG.error("Couldnt retrieve paramdata for param id: P701");
		}
		return false;
	}
	
	public static void populateBankDetailsByIFSCCode(Counterparty cpty)
	{
	
		PreparedStatement pstmt = null;
		Connection con = null;
		ResultSet rset = null;
		StringBuilder query = new StringBuilder();
		List<Object> bindVarList = new ArrayList<Object>();
 
		try
		{
			con = PoolBrokerService.getConnection();
			query.append(SQL_IFSC_CODES);
			
			bindVarList.add(Parameters.IFSC_CODE_MUPS);
			bindVarList.add(cpty.getCpty_bank_swift_bic_code().getStringValue());
			
			pstmt = con.prepareStatement(query.toString());
			Utils.bindValueToPreparedStatement(pstmt, bindVarList);
			
			rset = pstmt.executeQuery();
			
			while(rset.next()) {
				
				String bankName  = rset.getString(1);
				String bankAddress = rset.getString(2);
				String bankCity = rset.getString(3);
				
				cpty.getCpty_bank_name().setValue(bankName);
				if(bankAddress.length() > 35) {
					cpty.getCpty_bank_address_line_1().setValue(bankAddress.substring(0, 35));
					cpty.getCpty_bank_address_line_2().setValue(bankAddress.substring(35));
				}
				else {
					cpty.getCpty_bank_address_line_1().setValue(bankAddress);
				}
				cpty.getCpty_bank_dom().setValue(bankCity);
			}

		}	
		catch (Exception e)
		{
			LOG.error("Couldnt retrieve paramdata for param id: P701");
		}
		finally
		{
			Utils.closeResources(con, pstmt, rset);
		}	
	}	
	
	/**
	 * This method deletes the intermediary Bank Details from the FT file.
	 *
	 * @param pendingFile
	 * @param emptyField
	 */
	private static void deleteIntermediaryBankDetails(FundTransferFile pendingFile)
	{
		if (pendingFile.getProduct().getObjectData().contains(intermediary_bank_swift_bic_code))
		{
			pendingFile.getProduct().getObjectData().getField(intermediary_bank_swift_bic_code).reset();
		}
		
		if (pendingFile.getProduct().getObjectData().contains(intermediary_bank_country))
		{
			pendingFile.getProduct().getObjectData().getField(intermediary_bank_country).reset();
		}
		if (pendingFile.getProduct().getObjectData().contains(intermediary_bank_address_line_1))
		{
			pendingFile.getProduct().getObjectData().getField(intermediary_bank_address_line_1).reset();
		}
		
		if (pendingFile.getProduct().getObjectData().contains(intermediary_bank_address_line_2))
		{
			pendingFile.getProduct().getObjectData().getField(intermediary_bank_address_line_2).reset();
		}
		if (pendingFile.getProduct().getObjectData().contains(intermediary_bank_name))
		{
			pendingFile.getProduct().getObjectData().getField(intermediary_bank_name).reset();
		}
		
		if (pendingFile.getProduct().getObjectData().contains(intermediary_bank_dom))
		{
			pendingFile.getProduct().getObjectData().getField(intermediary_bank_dom).reset();
		}
		if (pendingFile.getProduct().getObjectData().contains(intermediary_bank_clearing_code))
		{
			pendingFile.getProduct().getObjectData().getField(intermediary_bank_clearing_code).reset();
		}
		
		if (pendingFile.getProduct().getObjectData().contains(intermediary_bank_clearing_code))
		{
			pendingFile.getProduct().getObjectData().getField(intermediary_bank_clearing_code).reset();
		}

	}
	
	/**
	 * compare PAB threshold amount with FT Transaction amount
	 *
	 * @param PABThreshold amount, Transaction amount
	 * @return false if ft_amt amount exceeds PAB threshold amount
	 */
	public static FundTransferFile validateThresholdAmount(StaticAccount masterBeneficiary,FundTransferFile ftFile, 
			String issuingBank, String language)
	{	
		CurrencyField thresholdCurCode = null;
		AmountField thresholdAmt = null;
		
		//message fields
		StringField message = (StringField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_STRING);
		
		//initialising amount
		FundTransfer theProduct = ftFile.getFundTransfer();
		AmountField ftAmount = new AmountField(theProduct.getCur_code().getValue());
		ftAmount.setValue(theProduct.getFt_amt().getValue());
		
		//threshold details
		thresholdCurCode = masterBeneficiary.getThreshold_cur_code();
		thresholdAmt = masterBeneficiary.getThreshold_amt();
		
		if (StringUtils.isNotBlank(thresholdCurCode.toString()) && StringUtils.isNotBlank(thresholdAmt.getStringValue()))
		{
			AmountField pabThresholdAmt = new AmountField(thresholdCurCode.getStringValue());
			pabThresholdAmt.setValue(
					new BigDecimal(masterBeneficiary.getThreshold_amt().getStringValue()));
			
			// check if transaction amount exceeds Threshold amount
			boolean amtExceedsThreshold = FundTransferUtils
					.checkTransactionAmtExceedsPABThresholdAmt(
							pabThresholdAmt,
								ftAmount,
								issuingBank);
			if (amtExceedsThreshold)
			{
				Object[] args =
				{ ftAmount.getCurrencyName(), ftAmount.getValue(),
					pabThresholdAmt.getCurrencyName(), pabThresholdAmt.getValue() };
				message.setValue(
						Localization.getFormattedString(
								language,
									PAB_THRESHOLD_AMOUNT_EXCEEDED,
									args));
				message.setName(messageString);
				ftFile.getPresentationFields().addField(messageString, message);
				// clearing the invalid transaction amount
				theProduct.getFt_amt().setValue(null);
			}
		}
	
	return ftFile;
	}
		/**
	 * Validates the FX Contract details based on the user input.
	 *
	 * @param file FundTransferFile
	 * @throws GTPBusinessValidationException if any one of the validation fails like contract currency
	 *             code doesn't match with beneficiary currency code or total utilize amount exceeds the
	 *             allowed amount, etc.
	 */
	public static void validateFXContractDetails(FundTransferFile file)
			throws GTPBusinessValidationException
	{
		FundTransfer ft = file.getFundTransfer();
		String fxRateType = ft.getObjectData().getField("fx_rates_type").getStringValue();
		if (!FX_RATE_TYPE_CONTRACT.equals(fxRateType))
		{
			LOG.info("Can't validate FX contract details since fx rate is not of contract type.");
			return;
		}
		String beneCurrCode = file.getListOfCounterparties()
				.get(0)
				.getCounterparty_cur_code()
				.getValue();
		String contractCurCode1 = ft.getObjectData()
				.getField("fx_contract_nbr_cur_code_1")
				.getStringValue();
		String contractCurCode2 = ft.getObjectData()
				.getField("fx_contract_nbr_cur_code_2")
				.getStringValue();
		String contractCurCode3 = ft.getObjectData()
				.getField("fx_contract_nbr_cur_code_3")
				.getStringValue();
		String fxTotalUtiliseCurCode = ft.getObjectData()
				.getField("fx_total_utilise_cur_code")
				.getStringValue();
		if (StringUtils.isBlank(contractCurCode1)
				|| !contractCurCode1.equals(beneCurrCode)
					|| StringUtils.isBlank(contractCurCode2)
					|| !contractCurCode2.equals(beneCurrCode)
					|| StringUtils.isBlank(contractCurCode3)
					|| !contractCurCode3.equals(beneCurrCode)
					|| StringUtils.isBlank(fxTotalUtiliseCurCode)
					|| !fxTotalUtiliseCurCode.equals(beneCurrCode))
		{
			throw new GTPBusinessValidationException("FT Validator, FX Contract currency code invalid",
					ErrorCodes.FT_ERROR_099);
		}
		BigDecimal tnxAmt = ft.getFt_amt().getValue();
		AmountField temp = new AmountField(contractCurCode1);
		temp.setValue(BigDecimal.ZERO);
		AmountField contractAmt1 = (AmountField) ft.getObjectData().getField("fx_contract_nbr_amt_1");
		AmountField contractAmt2 = (AmountField) ft.getObjectData().getField("fx_contract_nbr_amt_2");
		AmountField contractAmt3 = (AmountField) ft.getObjectData().getField("fx_contract_nbr_amt_3");
		AmountField totalContractAmt = (AmountField) ft.getObjectData().getField("fx_total_utilise_amt");
		// Add all contract
		if (contractAmt1.getValue() != null)
		{
			temp = temp.addAmount(contractAmt1);
		}
		if (contractAmt2.getValue() != null)
		{
			temp = temp.addAmount(contractAmt2);
		}
		if (contractAmt3.getValue() != null)
		{
			temp = temp.addAmount(contractAmt3);
		}
		// subtract from total , which should become zero
		if (totalContractAmt.getValue() != null)
		{
			temp = temp.substractAmount(totalContractAmt);
		}
		if ((null != contractAmt1.getValue() && tnxAmt.compareTo(contractAmt1.getValue()) < 0)
				|| (null != contractAmt2.getValue() && tnxAmt.compareTo(contractAmt2.getValue()) < 0)
					|| (null != contractAmt3.getValue() && tnxAmt.compareTo(contractAmt3.getValue()) < 0)
					|| tnxAmt.compareTo(totalContractAmt.getValue()) < 0
					|| !BigDecimal.valueOf(BigDecimal.ZERO.doubleValue())
							.equals(BigDecimal.valueOf(temp.getValue().doubleValue())))
		{
			throw new GTPBusinessValidationException(
					"FT Validator, FX Contract amounts were manipulated", ErrorCodes.FT_ERROR_101);
		}
	}
	
	/**
	 * Resets the FX rate related data from Portal DB Customized for CIB
	 * 
	 * @param file FundTransferFile
	 * @param data
	 */
	public static void resetFXRatesCIB(RunData data, FundTransferFile file, String language)
			throws GTPBusinessValidationException {
		FundTransfer ft = file.getFundTransfer();
		String fromCurrency = ft.getApplicant_act_cur_code().getValue();
		BigDecimal amt = ft.getFt_amt().getValue();
		String toCurrency = ft.getFt_cur_code().getValue();
		String bankAbbvName = file.getMain_bank_abbv_name().getValue();
		String exchangeRate = "";
		int rateType = -1;
		BigDecimal convertedAmt = amt;

		BigDecimal toleranceRate = null;
		BigDecimal toleranceEquiAmount = null;

		String QUERY = "SELECT RATE FROM GTP_CCY_RATES WHERE FROM_CCY = ? AND TO_CCY = ?";
		int CROSS_RATE_TYPE = 3;

		try {
			if (StringUtils.isNotEmpty(fromCurrency) && StringUtils.isNotEmpty(toCurrency)
					&& fromCurrency.equals(toCurrency)) {
				return;
			}

			String fxRateType = ft.getObjectData().getField("fx_rates_type").getStringValue();
			if (FX_RATE_TYPE_CONTRACT.equals(fxRateType)) {
				validateFXContractDetails(file);
			}

			// Getting Rate object based on from/to currencies
			// Rate rate = CurrencyData.getRate(fromCurrency, toCurrency,
			// bankAbbvName);
			Connection con = null;
			PreparedStatement pstmt;

			con = PoolBrokerService.getConnection();
			pstmt = con.prepareStatement(QUERY);

			pstmt.setString(1, fromCurrency);
			pstmt.setString(2, toCurrency);
			ResultSet rset = pstmt.executeQuery();
			if (rset.next()) {
				exchangeRate = rset.getString(1);
			}
			PoolBrokerService.releaseConnection((Connection) con);

			/*
			 * rateType = SELL_RATE_TYPE;
			 * 
			 * if (exchangeRate != null && (rateType == BUY_RATE_TYPE || rateType ==
			 * CROSS_RATE_TYPE) && exchangeRate.length() > 0 &&
			 * Double.parseDouble(exchangeRate) != 0.0) { convertedAmt = amt.multiply(new
			 * BigDecimal(exchangeRate)).setScale(RATE_SCALE_TWO, ROUNDING_MODE); } else if
			 * (exchangeRate != null && (rateType == SELL_RATE_TYPE) &&
			 * exchangeRate.length() > 0 && Double.parseDouble(exchangeRate) != 0.0) {
			 * convertedAmt = amt.divide(new BigDecimal(exchangeRate), RATE_SCALE_TWO,
			 * DefaultResourceProvider.ROUNDING_MODE).setScale(RATE_SCALE_TWO,
			 * ROUNDING_MODE); }
			 */
			if (exchangeRate != null && exchangeRate.length() > 0) {
				convertedAmt = amt
						.divide(new BigDecimal(exchangeRate), RATE_SCALE_TWO, DefaultResourceProvider.ROUNDING_MODE)
						.setScale(RATE_SCALE_TWO, ROUNDING_MODE);
			}

			if (ft.getObjectData().getField("fx_exchange_rate") != null) {
				ft.getObjectData().getField("fx_exchange_rate").setValue(exchangeRate, language);
			} else if (exchangeRate != null) {
				DecimalField field = new DecimalField(new BigDecimal(exchangeRate));
				field.setName("fx_exchange_rate");
				field.setOwner(ft);
				ft.getObjectData().addField("fx_exchange_rate", field);
			}

			if (ft.getObjectData().getField("fx_exchange_rate_cur_code") != null) {
				ft.getObjectData().getField("fx_exchange_rate_cur_code").setValue(fromCurrency, language);
			} else if (StringUtils.isNotEmpty(toCurrency) && exchangeRate != null) {
				StringField field = new StringField(3);
				field.setValue(toCurrency);
				field.setName("fx_exchange_rate_cur_code");
				field.setOwner(ft);
				ft.getObjectData().addField("fx_exchange_rate_cur_code", field);
			}

			if (ft.getObjectData().getField("fx_exchange_rate_amt") != null) {
				((AmountField) ft.getObjectData().getField("fx_exchange_rate_amt")).setValue(convertedAmt.toString(),
						language);
			} else if (exchangeRate != null) {
				AmountField field = new AmountField("fx_exchange_rate_cur_code");
				field.setValue(convertedAmt);
				field.setName("fx_exchange_rate_amt");
				field.setOwner(ft);
				ft.getObjectData().addField("fx_exchange_rate_amt", field);
			}

			// Retrieve the tolerance related data
			StringBuilder fxRateXML = Utils.getProductsFXBankParametersForMultiBank(data, BusinessCodes.N001_FT,
					ft.getSub_product_code().getValue());

			String indicator = Utils.getValueFromXml(fxRateXML.toString(), "tolerance_disp_ind");

			if ("Y".equals(indicator)) {
				toleranceRate = calculateToleranceRate(fxRateXML.toString(), exchangeRate, rateType);

				if (toleranceRate != null) {
					if (rateType == BUY_RATE_TYPE || rateType == CROSS_RATE_TYPE) {
						toleranceEquiAmount = amt.multiply(toleranceRate).setScale(RATE_SCALE_TWO, ROUNDING_MODE);
					} else if (rateType == SELL_RATE_TYPE) {
						toleranceEquiAmount = amt.divide(toleranceRate, RATE_SCALE_TWO, ROUNDING_MODE)
								.setScale(RATE_SCALE_TWO, ROUNDING_MODE);
					}

					if (ft.getObjectData().getField("fx_tolerance_rate") != null) {
						ft.getObjectData().getField("fx_tolerance_rate").setValue(toleranceRate.toString(), language);
					} else {
						DecimalField field = new DecimalField(toleranceRate);
						field.setName("fx_tolerance_rate");
						field.setOwner(ft);
						ft.getObjectData().addField("fx_tolerance_rate", field);
					}

					if (ft.getObjectData().getField("fx_tolerance_rate_cur_code") != null) {
						ft.getObjectData().getField("fx_tolerance_rate_cur_code").setValue(toCurrency, language);
					} else {
						StringField field = new StringField(3);
						field.setValue(toCurrency);
						field.setName("fx_tolerance_rate_cur_code");
						field.setOwner(ft);
						ft.getObjectData().addField("fx_tolerance_rate_cur_code", field);
					}

					if (ft.getObjectData().getField("fx_tolerance_rate_amt") != null && toleranceEquiAmount != null) {
						((AmountField) ft.getObjectData().getField("fx_tolerance_rate_amt"))
								.setValue(toleranceEquiAmount.toString(), language);
					} else {
						AmountField field = new AmountField("fx_tolerance_rate_cur_code");
						field.setValue(toleranceEquiAmount);
						field.setName("fx_tolerance_rate_amt");
						field.setOwner(ft);
						ft.getObjectData().addField("fx_tolerance_rate_amt", field);
					}
				}
			}
		} catch (GTPBusinessValidationException e) {
			throw e;
		} catch (Exception e) {
			LOG.warn("Resetting FX rates failed due to: " + e.getMessage(), e);
		}
	}
	/**
	 * Method to check the account status of from account
	 *
	 * @param accNo
	 * @return account status
	 */
	public static boolean checkAccountStatus(String accNo) throws GTPBusinessValidationException {
		boolean isAccountActive = true;
		Connection con = null;
		PreparedStatement prest = null;
		ResultSet rset = null;
		String query = null;
		
		try{
				con = PoolBrokerService.getConnection();
				query =  "select ACTV_FLAG  from GTP_ACCOUNT where ACCOUNT_NO = ?";
				prest = con.prepareStatement(query);
				
				prest.setString(1, accNo);
				rset = prest.executeQuery();
				if(rset.next()){
					String activeFlag = rset.getString("ACTV_FLAG");
					if (activeFlag != null && activeFlag.equals("N")) {
						isAccountActive =false;
					}
				}
		}		
		catch (Exception e) 
		{
			throw new GTPBusinessValidationException(TECHNICAL_ERROR + e.getMessage(),
					ErrorCodes.FT_ERROR_099, e);
		} 
		finally {
			Utils.closeResources(con, prest, rset);
		}
		return isAccountActive;
		
	}

	public static void setBeneChangedFeildsForEmail(ObjectData theObj, StaticAccount masterBeneficiary)
	{
		if (theObj.contains(NOTIFY_BENEFICIARY)
				&& BusinessCodes.N034_YES.equals(theObj.getField(NOTIFY_BENEFICIARY).getStringValue())
					&& theObj.contains(NOTIFY_BENEFICIARY_CHOICE)
					&& DEFAULT_EMAIL.equals(theObj.getField(NOTIFY_BENEFICIARY_CHOICE).getStringValue()))
		{
			StringField email = (StringField) BulkFieldFactory
					.newAdditionalField(BulkFieldFactory.TYPE_STRING);
			if (!masterBeneficiary.getEmail_1().isNull()
					&& StringUtils.isNotBlank(masterBeneficiary.getEmail_1().getValue()))
			{
				email = masterBeneficiary.getEmail_1();
			}
			else if (!masterBeneficiary.getEmail_2().isNull()
					&& StringUtils.isNotBlank(masterBeneficiary.getEmail_2().getValue()))
			{
				email = masterBeneficiary.getEmail_2();
			}
			theObj.addField("bene_email_1", email);
		}
		
	}
	
	/**
	 * This method check whether the transfer date is not a holiday and it should be greater than or
	 * equal to current date.
	 *
	 * @param theFile
	 * @return
	 */
	public static void validateTransferDate(FundTransferFile theFile) throws GTPBusinessValidationException {
	    LOG.info("Start Validating the bulk transfer date");
	    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy");
	    GTPCompany ownerCompany = null;
	    int validDate = 0;
	    boolean isHoliday = false;
	    try {
	        FundTransfer ftObj = theFile.getFundTransfer();
	        String bankAbbvName = theFile.getMain_bank_abbv_name().getStringValue();
	        if (bankAbbvName != null && !bankAbbvName.isEmpty()) {
	            ownerCompany = GTPSecurity.getCompany(bankAbbvName);
	        } else {
	            ownerCompany = GTPSecurity.getCompany(GTPSecurity.getCompany(ftObj.getCompany_name().getStringValue()).getOwner_id());
	        }
	        sdf1.setTimeZone(TimeZone.getTimeZone(ownerCompany.getTimeZone()));
	        String country = ownerCompany.getCountry();
	        String currency = ftObj.getCur_code().getStringValue();
	        String productCode = ftObj.getProduct_code().getStringValue();
	        String subProductCode = ftObj.getSub_product_code().getStringValue();
	        String transferDate = sdf.format(ftObj.getIss_date().getValue());
	        String currentDate = sdf1.format(new Date());
	        Date d1 = sdf1.parse(currentDate);
	        Date d2 = sdf.parse(transferDate);
	        validDate = d2.compareTo(d1);
	        isHoliday = HolidaysAndCutOff.isHoliday(
	                transferDate,
	                bankAbbvName,
	                country,
	                currency,
	                productCode,
	                subProductCode);
	    } catch (GTPException | ParseException e) {
	        throw new GTPBusinessValidationException("Error validating transfer date", ErrorCodes.BK_ERROR_006, e);
	    }
	    if (validDate < 0) {
	        throw new GTPBusinessValidationException(
	                "Transfer Date must be greater than or equal to the current date.",
	                ErrorCodes.BK_ERROR_004);
	    } else if (isHoliday) {
	        throw new GTPBusinessValidationException(
	                "Transfer Date cannot be holiday which is set by bank as a parameter.",
	                ErrorCodes.BK_ERROR_005);
	    }
	    LOG.info("End of Validating the fund transfer date");
	}
	
	public static boolean comparePAB(TransactionProductFile file, GTPUser customerUser)
	{

		boolean invalid = false;
		boolean debitPAB = false;
		boolean creditPAB = false;
		String benePabStatus = null;
		String entity = file.getEntity().getValue();
		Entity userEntity = null;

		// skip PAB/Non-PAB check for Internal Payments
		if (DefaultResourceProvider.PAB_EXCLUDED_PRODUCTS_SUBPRODUCTS
				.contains(file.getSub_product_code().getValue())
				|| !file.getProduct_code().getValue().equals(BusinessCodes.N001_FT))
		{
			return false;
		}
		try
		{

			if (null != entity)
			{
				userEntity = customerUser.getEntity(entity);
			}
			if (file.getAccount() != null)
			{
				String accountId =null;
				if(file.getSub_product_code().getValue().equals(BusinessCodes.N047_TREASURY_PAYMENT_EXTERNAL) || file.getSub_product_code().getValue().equals(BusinessCodes.N047_TREASURY_TRANSFER_INTERNAL)) {
					accountId = Account.retrieveAccountIdFromNo(
							file.getAccount().getValue(),
								file.getCompany_id().getValue(),
								BusinessCodes.N081_TREASURY_ACCOUNT);
				}
				else {
					accountId = Account.retrieveAccountIdFromNo(
							file.getAccount().getValue(),
								file.getCompany_id().getValue(),
								BusinessCodes.N081_CUSTOMER);
					
				}
				
				if (accountId != null)
				{
					// Debit is PAB or Non-PAb
					debitPAB = Utils.isPAB(customerUser.getIdAsString(), accountId, userEntity);
				}
				// Credit is Pab based on Transaction status
				benePabStatus = (StringField) file.getProduct().getObjectData().getField(
						PRE_APPROVED_STATUS) == null ? null
								: ((StringField) file.getProduct().getObjectData().getField(
										PRE_APPROVED_STATUS)).getValue();
				if (benePabStatus != null && benePabStatus.equals(BusinessCodes.N034_YES))
				{
					creditPAB = true;
				}

				if (debitPAB && !creditPAB)
				{
					invalid = true;
				}
			}
			else
			{
				invalid = true;
			}
		}
		catch (Exception e)
		{
			invalid = true;
			LOG.error("error in retrieving data from DB", e);
		}
		return invalid;
	}



}
