package com.misys.portal.common.tools;

import java.io.BufferedInputStream;
import com.misys.portal.product.common.Bank;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.Character.UnicodeScript;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.net.URL;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.sql.Blob;
import java.sql.Clob;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Queue;
import java.util.Random;
import java.util.Set;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.TreeSet;
// Java
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpression;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;

import org.apache.commons.io.IOUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.ecs.ElementContainer;
import org.apache.ecs.html.A;
import org.apache.ecs.html.Div;
import org.apache.ecs.html.Option;
import org.apache.ecs.html.UL;
import org.apache.torque.Torque;
import org.apache.torque.adapter.IDMethod;
import org.apache.turbine.Turbine;
import org.apache.turbine.om.security.User;
import org.apache.turbine.services.TurbineServices;
import org.apache.turbine.util.RunData;
import org.apache.turbine.util.security.DataBackendException;
import org.apache.turbine.util.security.UnknownEntityException;
import org.apache.xpath.NodeSet;
import org.apache.xpath.XPathAPI;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.XML;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.client.RestTemplate;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.traversal.NodeIterator;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import com.finastra.portal.openapi.exceptions.CommonEtagException;
import com.google.common.net.InetAddresses;
import com.google.gson.JsonArray;
import com.google.gson.JsonParser;
import com.misys.portal.Version;
import com.misys.portal.alert.common.CompanyAlertKeyValue;
import com.misys.portal.beneficiaries.services.BeneficiariesService;
import com.misys.portal.beneficiaries.services.Beneficiary;
import com.misys.portal.beneficiaries.services.CDPService;
import com.misys.portal.beneficiary.validate.IBANValidateService;
import com.misys.portal.cash.product.ab.common.Account;
import com.misys.portal.cash.product.ab.common.EntityAccount;
import com.misys.portal.cash.product.ab.common.UserAccount;
import com.misys.portal.cash.product.ab.common.UserAccountSet;
import com.misys.portal.cash.product.ft.common.FundTransferFile;
import com.misys.portal.cash.product.td.common.TermDepositFile;
import com.misys.portal.common.boreference.BOReferenceBrokerService;
import com.misys.portal.common.bulk.BulkObject;
import com.misys.portal.common.bulk.BulkReference;
import com.misys.portal.common.bulk.BulkReferencesSet;
import com.misys.portal.common.bulk.field.AmountField;
import com.misys.portal.common.bulk.field.BulkField;
import com.misys.portal.common.bulk.field.BulkFieldFactory;
import com.misys.portal.common.bulk.field.IdField;
import com.misys.portal.common.bulk.field.IntegerField;
import com.misys.portal.common.bulk.field.StringField;
import com.misys.portal.common.bulk.field.TextField;
import com.misys.portal.common.bulk.field.XMLTextField;
import com.misys.portal.common.currency.Currency;
import com.misys.portal.common.currency.CurrencyData;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BindingCodesResourceProvider;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.BusinessCodesResourceProvider;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.ErrorCodes;
import com.misys.portal.common.resources.Parameters;
import com.misys.portal.common.resources.PermissionsResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.security.GTPSecurityCheck;
import com.misys.portal.common.services.Audit;
import com.misys.portal.common.tracer.CompanyNotFoundException;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.tracer.GTPMessage;
import com.misys.portal.common.validation.CustomerReferenceValidationException;
import com.misys.portal.common.validation.GTPBusinessValidationException;
import com.misys.portal.core.cache.ApplicationCache;
import com.misys.portal.core.cache.FAOApplicationCacheUtils;
import com.misys.portal.core.util.EngineContext;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.interfaces.core.event.InterfaceErrorEvent;
import com.misys.portal.openaccount.product.baseline.common.BaseLineFile;
import com.misys.portal.openaccount.product.baseline.common.BaseLineOAFile;
import com.misys.portal.openaccount.product.baseline.common.LineItemFile;
import com.misys.portal.openaccount.product.baseline.common.MasterLineItemFile;
import com.misys.portal.openaccount.product.baseline.common.MasterRoutingSummaryFile;
import com.misys.portal.openaccount.product.baseline.common.RoutingSummaryFile;
import com.misys.portal.openaccount.product.baseline.util.Allowance;
import com.misys.portal.openaccount.product.baseline.util.ContactPerson;
import com.misys.portal.openaccount.product.baseline.util.IncoTerm;
import com.misys.portal.openaccount.product.baseline.util.MasterAllowance;
import com.misys.portal.openaccount.product.baseline.util.MasterContactPerson;
import com.misys.portal.openaccount.product.baseline.util.MasterIncoTerm;
import com.misys.portal.openaccount.product.baseline.util.MasterPaymentTerm;
import com.misys.portal.openaccount.product.baseline.util.MasterUserInfo;
import com.misys.portal.openaccount.product.baseline.util.PaymentTerm;
import com.misys.portal.openaccount.product.baseline.util.UserInfo;
import com.misys.portal.payments.services.Payments;
import com.misys.portal.payments.services.PaymentsService;
import com.misys.portal.product.bg.common.BankerGuarantee;
import com.misys.portal.product.bg.common.BankerGuaranteeFile;
import com.misys.portal.product.bg.common.MasterBankerGuaranteeFile;
import com.misys.portal.product.common.Attachment;
import com.misys.portal.product.common.AttachmentStatus;
import com.misys.portal.product.common.MasterBank;
import com.misys.portal.product.common.MasterNarrative;
import com.misys.portal.product.el.common.ExportLetterOfCredit;
import com.misys.portal.product.el.common.ExportLetterOfCreditFile;
import com.misys.portal.product.iu.common.IssuedUndertaking;
import com.misys.portal.product.lc.common.LetterOfCredit;
import com.misys.portal.product.lc.common.LetterOfCreditFile;
import com.misys.portal.product.se.common.SecureEmailFile;
import com.misys.portal.product.si.common.StandbyIssuedFile;
import com.misys.portal.product.util.CustomerReference;
import com.misys.portal.product.util.CustomerReferenceSet;
import com.misys.portal.product.util.EntityReference;
import com.misys.portal.product.util.MasterProduct;
import com.misys.portal.product.util.MasterProductFile;
import com.misys.portal.product.util.ProductFile;
import com.misys.portal.product.util.TransactionProduct;
import com.misys.portal.product.util.TransactionProductFile;
import com.misys.portal.product.util.builder.ProductFactory;
import com.misys.portal.product.util.generator.ReferenceIdGenerator;
import com.misys.portal.product.util.generator.TransactionIdGenerator;
import com.misys.portal.security.GTPCompany;
import com.misys.portal.security.GTPExtendedCompany;
import com.misys.portal.security.GTPPermission;
import com.misys.portal.security.GTPRole;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.security.GTPUserTnx;
import com.misys.portal.security.crypto.Crypto;
import com.misys.portal.security.util.CompanySet;
import com.misys.portal.security.util.GTPAccessControlList;
import com.misys.portal.security.util.GTPRoleSet;
import com.misys.portal.security.util.GTPUserSet;
import com.misys.portal.services.db.PoolBrokerService;
import com.misys.portal.services.resources.PortalResources;
import com.misys.portal.services.rundata.GTPRunData;
import com.misys.portal.systemfeatures.account.AccountSet;
import com.misys.portal.systemfeatures.authorisation.Authorisation;
import com.misys.portal.systemfeatures.authorisation.AuthorisationFile;
import com.misys.portal.systemfeatures.authorisation.AuthorisationTnx;
import com.misys.portal.systemfeatures.authorisation.AuthorisationTnxFile;
import com.misys.portal.systemfeatures.authorisation.Level;
import com.misys.portal.systemfeatures.authorisation.LevelTnx;
import com.misys.portal.systemfeatures.common.StaticAccount;
import com.misys.portal.systemfeatures.common.StaticAccountTnx;
import com.misys.portal.systemfeatures.common.StaticBank;
import com.misys.portal.systemfeatures.common.StaticBeneficiary;
import com.misys.portal.systemfeatures.common.StaticBeneficiarySet;
import com.misys.portal.systemfeatures.entityreference.EntityReferenceSet;
import com.misys.portal.util.db.SearchCriteria;
import com.misys.portal.util.db.adapter.DBAdapter;
import com.misys.portal.util.db.adapter.DBMSSQL;
import com.misys.portal.webservices.apis.config.RestAPIConstants;


public class Utils
{

	protected static final String YYYYMMDD_DATE_FORMAT = "yyyyMMdd";
	
	protected static final String MMDDYYY_DATE_FORMAT = "MM/dd/yy";

	private static final String DEFAULT_BANK = "*";

	private static final String DEFAULT_PARAM_VALUE = "*";

	private static final String FILE_UPLOAD_EXTENSIONS = "FILE_UPLOAD_EXTENSIONS";
	
	private static final String FILE_UPLOAD_SIZE = "FILE_UPLOAD_SIZE";

	private static final String FILE_UPLOAD_LIMIT = "FILE_UPLOAD_LIMIT";
	
	private static final String FILE_UPLOAD_NAME_LENGTH = "FILE_UPLOAD_NAME_LENGTH";

	private static final Logger LOG = LoggerFactory.getLogger(Utils.class);

	public static final boolean showProdSpecificBOCustRef = JetspeedResources
			.getBoolean(JetspeedResources.REFERENCE_BACK_OFFICE_ENABLED, false)
			&& !JetspeedResources
					.getBoolean(JetspeedResources.REFERENCE_EMPTY_BACK_OFFICE_USE_REFERENCE, true)
				&& JetspeedResources.getBoolean(
						JetspeedResources.REFERENCE_BACK_OFFICE_SHOW_TNX_SPECIFIC_REFERENCES,
							true);

	private static final String AUTO_FWD_DATE = "auto_fwd_date";
	
	static final String LAYOUT_JSON = "LAYOUT_JSON";

	public static final String SHORT = "SHORT";

	public static final String MEDIUM = "MEDIUM";

	public static final String LONG = "LONG";

	public static final String FULL = "FULL";

	private static final String EMPTY_STRING = "";

	// FX Bank Parameters Constants
	public static final String FX_NBR_CONTRACT = "FX_NBR_CONTRACT";

	public static final String FX_TOLERANCE_RATE = "FX_TOLERANCE_RATE";

	public static final String FX_BOARD_RATE = "FX_BOARD_RATE";

	public static final String FX_CONTRACT_OPT = "FX_CONTRACT_OPT";

	public static final String FX_ASSIGN_PRODUCTS = "FX_ASSIGN_PRODUCTS";

	public static final String CONTEXT_KEY_PAB = "PAB";

	public static final String CHARGE_OPTION_CODE_ID = "C081";

	public static final String PURPOSE_OF_TRANSFER_CODE_ID = "C008";

	public static final String TIMEZONE_DATE_TIME_FORMAT = "TIMEZONE_DATE_TIME_FORMAT";

	public static final String TIMEZONE_DATE_FORMAT = "TIMEZONE_DATE_FORMAT";

	public static final String USER_THEME_KEY = "theme_key";

	public static final String REPAYMENT_ACTION_NAME = "REPAY";

	public static final String REPAYMENT_PENDING_ACTION_NAME = "REPAY_PENDING";

	public static final String REPAYMENT_DISABLED_ACTION_NAME = "REPAY_DISABLED";
	
	public static final String POST_DATE = "post_date";
	
	public static final String POST_DATE2 = "post_date2";
	
	private static final String _500 = "500";
	private static final String _404 = "404";
	private static final String _403 = "403";
	private static final String _401 = "401";
	private static final String _400 = "400";
	private static final String _200 = "200";
	private static final String _201 = "201";

	private static final String SQL_POSTAL_CODES_LENGTH = "select key_1, data_1 from "
			+ TechnicalResourceProvider.TABLE_PARAM_DATA
				+ " where parm_id='"
				+ Parameters.POSTAL_CODE_LENGTH
				+ "'";

	private static final String SQL_GET_USER_IDS = "select user_id from "
			+ TechnicalResourceProvider.TABLE_USER
				+ " where company_id= ? and actv_flag = 'A' "; // For the external account fetching all
																// the active users for a particular
																// company.
	private static final String SQL_GET_USER_SUBSIDIARY = "select subsidiary_id from "
			+ TechnicalResourceProvider.TABLE_USER_SUBSIDIARY
				+ " where user_id= ? and entitlement_code = ? ";
	
	private static final String SQL_GET_USER_SUBSIDIARY_TNX = "select subsidiary_id from "
			+ TechnicalResourceProvider.TABLE_USER_SUBSIDIARY_TNX
				+ " where user_id= ? and entitlement_code = ? ";
	
	private static final String SQL_GET_USER_SUBSIDIARY_CODE = "select subsidiary_code from "
			+ TechnicalResourceProvider.TABLE_USER_SUBSIDIARY
				+ " where user_id= ? and entitlement_code = ? ";
	
	private static final String SQL_GET_USER_SUBSIDIARY_TNX_CODE = "select subsidiary_code from "
			+ TechnicalResourceProvider.TABLE_USER_SUBSIDIARY_TNX
				+ " where user_id= ? and entitlement_code = ? ";
	
	private static final String SQL_SELECT_GTP_LARGE_PARAM_KEY_CUSTOMER_ACCOUNT_TYPE = "Select distinct key_3 from gtp_large_param_key  where parm_id = ? and company_id = ?  order by key_3";

	private static final String GET_MOST_ACTIVE_ACCOUNTS = "SELECT DISTINCT( SELECT numberofrecord from ( SELECT trim(ac.account_no),COUNT(*) AS numberofrecord FROM gtp_account ac,gtp_account_statement stm, gtp_account_statement_line  stmtln WHERE ac.account_id = stm.account_id AND stmtln.statement_id = stm.statement_id GROUP BY trim(ac.account_no) ORDER BY numberofrecord DESC ) where trim(account_no) = trim(a3.account_no) ) as no FROM (((gtp_account_statement_line  a1 LEFT OUTER JOIN gtp_account_statement a2 ON a1.statement_id = a2.statement_id)LEFT OUTER JOIN gtp_account a3 ON a2.account_id = a3.account_id )LEFT OUTER JOIN gtp_user_account a4 ON a3.account_id = a4.account_id)WHERE ( a4.user_id = ? AND a2.account_id = ? AND a2.statement_id = ? AND trunc(a1.post_date, 'DD') >= trunc(to_date(?, 'YYYYMMDD'), 'DD') AND trunc(a1.post_date, 'DD') <= trunc(to_date(?, 'YYYYMMDD'), 'DD')) ORDER BY no ASC";
	
	private static final String ACCOUNT_EXISTS = "Select acct.account_id, ref.customer_id from "
			+ TechnicalResourceProvider.TABLE_ACCOUNT
				+ " acct LEFT OUTER JOIN "
				+ TechnicalResourceProvider.TABLE_CUSTOMER_REFERENCE
				+ " ref ON acct.BO_CUST_NUMBER = ref.REFERENCE "
				+ " where acct.bo_cust_number = ? and trim(acct.account_no) = trim(?)";

	private static final String USER_ACCOUNT_PAB_FLAG = "SELECT CONTEXT_VALUE FROM "
			+ TechnicalResourceProvider.TABLE_USER_ACCOUNT
				+ " WHERE CONTEXT_KEY = 'PAB'"
				+ " AND USER_ID = ?"
				+ " AND ACCOUNT_ID IN (SELECT ACCOUNT_ID FROM "
				+ TechnicalResourceProvider.TABLE_ACCOUNT
				+ " WHERE TRIM(GTP_ACCOUNT.ACCOUNT_NO) = TRIM(?)) "
				+ " AND ENTITY_ID IN (SELECT ENTITY_ID FROM "
				+ TechnicalResourceProvider.TABLE_ENTITY
				+ " WHERE GTP_ENTITY.ABBV_NAME = ?)";

	private static final String ACCOUNT_FOR_CUSTOMER = "Select a.account_id, ca.customer_id from "
			+ TechnicalResourceProvider.TABLE_ACCOUNT
				+ " a LEFT OUTER JOIN "
				+ TechnicalResourceProvider.TABLE_CUSTOMER_ACCOUNT
				+ " ca ON a.account_id = ca.account_id WHERE trim(a.account_no) = trim(?) and ca.customer_id = ? ";

	private static final String ACCOUNT_FOR_ENTITY = "Select a.account_id, ea.entity_id from "
			+ TechnicalResourceProvider.TABLE_ACCOUNT
				+ " a LEFT OUTER JOIN "
				+ TechnicalResourceProvider.TABLE_ENTITY_ACCOUNT
				+ " ea ON a.account_id = ea.account_id WHERE trim(a.account_no) = trim(?) and (ea.entity_id = ? or ea.entity_id is NULL)";

	private static final String USER_ACCOUNTS_ENTITY_LINKAGE = "select  entity_id, e.abbv_name from  "
			+ TechnicalResourceProvider.TABLE_USER_ENTITY 
			+" e where e.entity_id in( "
			+ " Select DISTINCT( ua.entity_id ) from "
			+ TechnicalResourceProvider.TABLE_USER_ACCOUNT
			+ " ua LEFT OUTER JOIN " 
			+ TechnicalResourceProvider.TABLE_ACCOUNT 
			+" a ON ua.account_id = a.account_id " 
			+" where trim(a.account_no) = trim(?) and a.cur_code = ? " 
			+ " and ua.USER_ID = e.USER_ID) " 
			+ " AND e.USER_ID = ? " 
			+ " order by e.abbv_name asc";

	private static final String GET_ACCOUNT_NO = "Select a.account_id from "
			+ TechnicalResourceProvider.TABLE_ACCOUNT
				+ " a where a.account_id = ?";

	private static final String CUSTOMER_REFERENCE = "Select customer_id from "
			+ TechnicalResourceProvider.TABLE_CUSTOMER_REFERENCE
				+ " where reference = ?";

	private static final String CUSTOMER_ID_FROM_CUSTOMER_REFERENCE = "Select ref.customer_id from "
			+ TechnicalResourceProvider.TABLE_CUSTOMER_REFERENCE
				+ " ref inner join "
				+ TechnicalResourceProvider.TABLE_COMPANY
				+ " c on ref.customer_id = c.company_id "
				+ " inner join "
				+ TechnicalResourceProvider.TABLE_COMPANY
				+ " B on B.COMPANY_ID = ref.BANK_ID where ref.reference = ? and c.type = '"
				+ BusinessCodes.N010_CUSTOMER
				+ "'";

	private static final String STATEMENT_ID_EXISTS = "Select statement_id from "
			+ TechnicalResourceProvider.TABLE_ACCOUNT_STATEMENT
				+ " where account_id in (select account_id from "
				+ TechnicalResourceProvider.TABLE_CUSTOMER_ACCOUNT
				+ " where reference = ?)";

	private static final String DELETE_ACCOUNT_STATEMENT = "delete from "
			+ TechnicalResourceProvider.TABLE_ACCOUNT_STATEMENT
				+ " where account_id in (select account_id from "
				+ TechnicalResourceProvider.TABLE_CUSTOMER_ACCOUNT
				+ " where reference = ?)";

	private static final String SQL_BANK_COUNTRY_BY_BIC = "select country from "
			+ TechnicalResourceProvider.TABLE_BANK_DATA
				+ " where type = '01' and bic = ? ";

	private static final String SQL_BIC_CODE = "select key_1,data_8 from "
			+ TechnicalResourceProvider.TABLE_PARAM_DATA
				+ " where parm_id = ? and key_1 = ? ";

	// update gtp_account set actv_flag='N' where account_id in (select account_id from
	// gtp_customer_account where reference=401)
	private static final String DISABLE_CUSTOMER_ACCOUNT_BY_REFERENCE = "Update "
			+ TechnicalResourceProvider.TABLE_ACCOUNT
				+ " set actv_flag = ? where account_id in (select account_id from "
				+ TechnicalResourceProvider.TABLE_CUSTOMER_ACCOUNT
				+ " where reference = ?)";

	private static final String GET_CUST_REF = "select reference from "
			+ TechnicalResourceProvider.TABLE_CUSTOMER_REFERENCE
				+ " where customer_id = ?";

	private static final String GET_CURRENCY_CODES = "SELECT iso_code FROM "
			+ TechnicalResourceProvider.TABLE_MASTER_CURRENCY
				+ " a INNER JOIN "
				+ TechnicalResourceProvider.TABLE_GTP_PARAM_DATA
				+ " b ON a.iso_code=b.key_2 where (b.parm_id = ? and b.company_id = ?)";

	private static final String SQL_QUERY_STATIC_BANKS = "select a.abbv_name, a.name, a.address_line_1, a.address_line_2, a.dom from "
			+ TechnicalResourceProvider.TABLE_MASTER_BANK
				+ " a where a.iso_code = ? and a.company_id = ?";

	private static final String SQL_SELECT_GTP_LARGE_PARAM_KEY_CUSTOMER_ACCOUNT_TYPE_PER_BANK = "Select distinct key_3 from gtp_large_param_key  where parm_id = ? and company_id in ( ?, ? )  order by key_3";

	private static final String GET_ALL_LN_CUST_REF_FOR_BNK = "select reference from "
			+ TechnicalResourceProvider.TABLE_CUSTOMER_REFERENCE
				+ " where bank_id = ? and back_office_3 is not null";

	private static final String CUSTOMER_REFERENCE_BACK_OFFICE = "Select reference from "
			+ TechnicalResourceProvider.TABLE_CUSTOMER_REFERENCE;

	private static final String CUSTOMER_DESCRIPTION_BACK_OFFICE = "Select DISTINCT DESCRIPTION from "
			+ TechnicalResourceProvider.TABLE_CUSTOMER_REFERENCE;

	private static final String GET_ALL_LN_CUST_REF_FOR_BNK_FOR_RM = "select ref.reference from "
			+ TechnicalResourceProvider.TABLE_CUSTOMER_REFERENCE
				+ " ref inner join "
				+ TechnicalResourceProvider.TABLE_COMPANY
				+ " c on ref.customer_id = c.company_id "
				+ " where ref.bank_id = ? and back_office_3 is not null ";

	private static final String SQL_QUERY_REFERENCE_CUSTOMERID_FROM_REFERENCE_LIST_AND_BANK = "select reference,CUSTOMER_ID from "
			+ TechnicalResourceProvider.TABLE_CUSTOMER_REFERENCE
				+ " WHERE BANK_ABBV_NAME = ? ";
			//	+ " AND REFERENCE IN ";

	private static final String SQL_UPDATE_ATTACHMENT_TNX_TABLE_CUSTOMER_ID_COLUMN = "UPDATE "
			+ TechnicalResourceProvider.TABLE_ATTACHMENT
				+ " SET CUSTOMER_ID = ? WHERE ATTACHMENT_ID = ? AND CUSTOMER_ID IS NULL ";
	
	private static final String SQL_UPDATE_ATTACHMENT_TNX_TABLE_STATUS_NULL = "UPDATE "
			+ TechnicalResourceProvider.TABLE_ATTACHMENT
				+ " SET STATUS = NULL WHERE ATTACHMENT_ID = ?";
	
	private static final String SQL_SELECT_NONLINKED_CUSTOMER_ID_FROM_ATTACHMENT_TNX_TABLE = "SELECT CUSTOMER_ID FROM "
			+ TechnicalResourceProvider.TABLE_ATTACHMENT
				+ " WHERE ATTACHMENT_ID = ? ";

	protected static final String INTERNAL_DATE_FORMAT = "dd/MM/yyyy";

	private static final String SQL_PAB_ACCOUNT = "select context_value from "
			+ TechnicalResourceProvider.TABLE_USER_ACCOUNT
				+ " where context_key = 'PAB' and account_id in (select account_id from "
				+ TechnicalResourceProvider.TABLE_ACCOUNT
				+ " where trim(account_no) = trim(?)) and user_id = ?";

	private static final String SQL_PAB_ACCOUNT_ENTITY = "select context_value from "
			+ TechnicalResourceProvider.TABLE_USER_ACCOUNT
				+ " where context_key = 'PAB' and account_id in (select account_id from "
				+ TechnicalResourceProvider.TABLE_ACCOUNT
				+ " where trim(account_no) = trim(?)) and entity_id = ? and user_id = ?";

	private static final String SQL_SELECT_GTP_COMPANY_FOR_BANK_DETAILS = "select c.abbv_name , c.Address_line_1, c.Address_line_2, c.Email, c.Fax, c.DOM, c.iso_code, c.phone, c.telex, c.web_address, a.reference from "
			+ TechnicalResourceProvider.TABLE_GTP_CUSTOMER_ACCOUNT
				+ " a left outer join "
				+ TechnicalResourceProvider.TABLE_CUSTOMER_REFERENCE
				+ " b on b.reference = a.reference left outer join "
				+ TechnicalResourceProvider.TABLE_COMPANY
				+ " c on B.bank_id = c.company_id "
				+ " where account_id =? ";

	public static final String SELECT_ENTITY_COLUMNS_TO_UPDATE = " SELECT NAME,ADDRESS_LINE_1,ADDRESS_LINE_2,COUNTRY,DOM FROM "
			+ TechnicalResourceProvider.TABLE_ENTITY
				+ " WHERE ABBV_NAME = ? ";

	public static final String SELECT_ENTITY_COLUMNS_TO_UPDATE_FSCM = " SELECT NAME,STREET_NAME,TOWN_NAME,COUNTRY,BEI FROM "
			+ TechnicalResourceProvider.TABLE_ENTITY
				+ " WHERE ABBV_NAME = ? ";

	private static final String SQL_SELECT_CUSTOMER_PAYEE_NAME = "select PAYEE_NAME from "
			+ TechnicalResourceProvider.TABLE_CUSTOMER_PAYEE
				+ " where CUSTOMER_PAYEE_ID= ?";

	private static final String SQL_SELECT_MASTER_BENEFICIARY = "SELECT 1 FROM "
			+ TechnicalResourceProvider.TABLE_MASTER_BENEFICIARY
				+ " WHERE ABBV_NAME=? AND COMPANY_ID=?";

	private static final String SQL_STATIC_LOGO_BY_LOGO_ID = "SELECT COMPANY_ID FROM "
			+ TechnicalResourceProvider.TABLE_STATIC_LOGO
				+ " where LOGO_ID = ?";

	private static final String SQL_STATIC_COMPANY_NAME_FROM_COMAPNY_ID = "SELECT NAME FROM "
			+ TechnicalResourceProvider.TABLE_COMPANY
				+ " where COMPANY_ID in (select company_id ";

	private static final String SQL_STATIC_COMPANY_NAME_FROM_COMAPNY_ID_ABBV_NAME = "SELECT ABBV_NAME FROM "
			+ TechnicalResourceProvider.TABLE_COMPANY
				+ " where COMPANY_ID in (select company_id ";

	private static final String SQL_CHECK_IF_INCOMING_DEAL_IS_EXISTING_FT = "SELECT REF_ID FROM "
			+ TechnicalResourceProvider.TABLE_PRODUCT_FT_TNX
				+ " WHERE BO_REF_ID =?";

	public static final String SQL_SELECT_DEBIT_CURCODE_FT = "SELECT APPLICANT_ACT_CUR_CODE from "
			+ TechnicalResourceProvider.TABLE_PRODUCT_FT_TNX
				+ " where BO_REF_ID =?";

	public static final String VERSION_SUFFIX = "?v=" + Version.getVersion();

	public static final List<String> CNAPSPayments = Arrays.asList(new String[]
	{ "UPHVP", "ULHVM", "ULHVX", "UPHXB", "ULHXM", "ULHXX" });

	private static final String SQL_TRANSACTIONS_COUNT_FOR_TD_WITHDRAWAL_EVENT = "select count(*) from "
			+ TechnicalResourceProvider.TABLE_PRODUCT_TD_TNX
				+ " where APPLICANT_ACT_NO =?  and tnx_stat_code in (?,?) and APPLICANT_REFERENCE = ?";
	
	private static final String SQL_USERC_PENDING_TNX = "select count(*) from "
			+ TechnicalResourceProvider.TABLE_USER_TNX
				+ " where tnx_stat_code in (?,?, ?,?) and login_id = ? and COMPANY_ABBV_NAME=?";

	private static final String SQL_COUNTERPARTY_PENDING_TNX = "select count(*) from "
			+ TechnicalResourceProvider.TABLE_MASTER_ACCOUNT_TNX
				+ " where tnx_stat_code in (?,?, ?,?) and account_id = ?";

	private static final String SQL_BENE_UPLOAD_PENDING_TNX = "select count(*) from "
			+ TechnicalResourceProvider.TABLE_BENEFICIARY_FILE_UPLOAD_TNX
				+ " where tnx_stat_code in (?,?, ?,?) and BENE_UPLOAD_ID = ?";

	private static final String SQL_EXT_ACCT_PENDING_TNX = "select count(*) from "
			+ TechnicalResourceProvider.TABLE_ACCOUNT_TNX
				+ " where tnx_stat_code in (?,?, ?,?) and  account_id = ?";

	private static final String SQL_EXT_UPLOAD_PENDING_TNX = "select count(*) from "
			+ TechnicalResourceProvider.TABLE_EXT_STMT_FILE_UPLOAD_TNX
				+ " where tnx_stat_code in (?,?, ?,?) and statement_upload_id = ?";

	private static final String SQL_USER_PENDING_TNX = "select count(*) from "
			+ TechnicalResourceProvider.TABLE_USER_TNX
				+ " where tnx_stat_code in (?,?, ?,?) and login_id = ?";

	private static final String SQL_BANK_USER_PENDING_TNX = "select count(*) from "
			+ TechnicalResourceProvider.TABLE_COMPANY_TNX
				+ " where tnx_stat_code in (?,?, ?,?) and abbv_name = ?";

	private static final String SQL_ROLES_PENDING_TNX = "select count(*) from "
			+ TechnicalResourceProvider.TABLE_GTP_ROLE_TNX
				+ " where tnx_stat_code in (?,?, ?,?) and rolename = ?";

	private static final String SQL_GET_AVAILABLE_USER_IDS = "select user_id from "
			+ TechnicalResourceProvider.TABLE_USER
				+ " where company_id= (?) and actv_flag not in (?)";

	private static final String FRENCH_LANGUAGE = "fr";

	private static final String ENGLISH_LANGUAGE = "en";

	private static final String CODE_VAL = "code_val";

	private static final String LONG_DESC = "long_desc";

	private static final String SELECT_USER_ID = "SELECT USER_ID FROM ";

	private static final String SQL_SELECT_USER_ID = SELECT_USER_ID
			+ TechnicalResourceProvider.TABLE_USER
				+ " WHERE COMPANY_ABBV_NAME = ? AND UPPER(EMAIL) = ?";

	private static final String SQL_SE_TNX_WITH_FT_TNX = "select p.STRING_VALUE from "
			+ TechnicalResourceProvider.TABLE_PRODUCT_BK_TNX
				+ " b join "
				+ TechnicalResourceProvider.TABLE_PRODUCT_FT_TNX
				+ " f on  b.REF_ID = f.bulk_ref_id"
				+ " join GTP_PRODUCT_OBJECTDATA_TNX p"
				+ " on b.upload_file_id = p.ref_id"
				+ " and f.ref_id= ? "
				+ " and p.name='amendable'";

	private static final String SQL_SELECT_DISTINCT_CUSTOMER_BANKS_BY_COMPANY_ABBV_NAME = " SELECT DISTINCT BANK_ABBV_NAME FROM "
			+ TechnicalResourceProvider.TABLE_CUSTOMER_REFERENCE
				+ " WHERE CUSTOMER_ABBV_NAME = ? ORDER BY BANK_ABBV_NAME ";

	private static final String SQL_SELECT_ENTITY_EXIST_FT = "SELECT DISTINCT ENTITY FROM "
			+ TechnicalResourceProvider.TABLE_PRODUCT_FT_TNX
				+ " WHERE REF_ID= ?";

	private static final String SQL_SELECT_ENTITY_EXIST_SE = "SELECT DISTINCT ENTITY FROM "
			+ TechnicalResourceProvider.TABLE_PRODUCT_SE_TNX
				+ " WHERE REF_ID= ?";

	private static final String SQL_SELECT_GTP_ENTITY_MERGE_DEMERGE = "select STRING_VALUE from "
			+ TechnicalResourceProvider.TABLE_ENTITY_OBJECT_DATA
				+ " eo join "
				+ TechnicalResourceProvider.TABLE_ENTITY
				+ " e ON eo.entity_id = e.entity_id where e.ABBV_NAME= ? and eo.name='merge_demerge_allowed'";

	private static final String SQL_SE_TNX_COMPANY_MERGE_DEMERGE = "select merge_demerge_allowed from "
			+ TechnicalResourceProvider.TABLE_COMPANY
				+ " c join GTP_PRODUCT_SE_TNX se ON c.ABBV_NAME= se.APPLICANT_ABBV_NAME and se.ref_id = ?";

	private static final String SQL_FT_TNX_COMPANY_MERGE_DEMERGE = "select merge_demerge_allowed from "
			+ TechnicalResourceProvider.TABLE_COMPANY
				+ " c join GTP_PRODUCT_FT_TNX ft ON c.ABBV_NAME= ft.COMPANY_NAME and ft.ref_id = ?";

	private static final String SQL_SELECT_GTP_PRODUCT_BR_VARIATION_TNX = "SELECT REF_ID, SEQUENCE FROM "
			+ TechnicalResourceProvider.TABLE_PRODUCT_BR_VARIATION_TNX
				+ " WHERE REF_ID=? AND TNX_ID = ? ORDER BY SEQUENCE";

	private static final String SQL_SELECT_GTP_PRODUCT_BR_VARIATION = "SELECT REF_ID, SEQUENCE FROM "
			+ TechnicalResourceProvider.TABLE_PRODUCT_BR_VARIATION
				+ " WHERE REF_ID=? ORDER BY SEQUENCE";

	private static final String SQL_SELECT_GTP_PRODUCT_BG_VARIATION_TNX = "SELECT REF_ID, SECTION_TYPE, SEQUENCE FROM "
			+ TechnicalResourceProvider.TABLE_PRODUCT_BG_VARIATION_TNX
				+ " WHERE REF_ID=? AND TNX_ID = ? ORDER BY REF_ID";

	private static final String SQL_SELECT_GTP_PRODUCT_BG_VARIATION = "SELECT REF_ID, SECTION_TYPE, SEQUENCE FROM "
			+ TechnicalResourceProvider.TABLE_PRODUCT_BG_VARIATION
				+ " WHERE REF_ID=? ORDER BY SECTION_TYPE";

	private static final String SQL_GET_MEPS_BIC_CODES = "SELECT bic,bank_name,name,address,postcode,city,country,branch FROM "
			+ TechnicalResourceProvider.TABLE_BANK_DATA
				+ " WHERE bic= ? and type= '01'";

	private static final String GET_BULK_PROD_GROUP = "SELECT KEY_3 FROM "
			+ TechnicalResourceProvider.TABLE_PARAM_DATA
				+ " where KEY_1= ? and PARM_ID = '"
				+ Parameters.BULK_FILE_UPLOAD_TYPE
				+ "'";

	private static final String GET_BULK_FILE_TYPE = "SELECT DATA_2 FROM "
			+ TechnicalResourceProvider.TABLE_PARAM_DATA
				+ " where KEY_1= ? and DATA_1= ? and PARM_ID = '"
				+ Parameters.BULK_FILE_UPLOAD_TYPE
				+ "'";

	private static final String SQL_GET_BENE_ACT_ACTV_FLAG = "SELECT actv_flag FROM "
			+ TechnicalResourceProvider.TABLE_ACCOUNT
				+ " where trim(account_no) = trim(?)";

	private static final String CARD_IDENTIFIER = "CARD";

	public static final String INSIGHTS_PAGE = "angular_page";

	public static final String SQL_SELECT_COUNT_OF_XCH_RATES_CONFIGURED_TO_BANK_FOR_FROM_AND_TO_CURRENCIES = "SELECT COUNT(*) FROM GTP_XCH_RATES WHERE ISO_CODE = ? AND BASE_ISO_CODE = ? AND BANK_ABBV_NAME = ? ";

	public static final String ZERO = "0";

	private static final String BANK_ABBV_NAME = "bank_abbv_name";

	private static final String COMPANY_ID = "company_id";

	private static final String PRODUCT_CODE = "productcode";

	private static final String SUB_PDT_CODE = "sub_product_code";

	private static final String ZERO_FEES = "0.00";

	private static final String TOTAL_TRANSACTION_FEES = "totalTransFee";

	private static final String GTAND_TATAL_FEES = "GrandTotal";
	
	private static final String GET_LAST_CONTROLLER = "getLastController ";
	
	private static final String BENE_ACCOUNTS_BY_GROUP = "select account_no from ("
			+ "select account_no, default_flag from "
			+ TechnicalResourceProvider.TABLE_MASTER_ACCOUNT + " where beneficiary_group_id = ?"
			+ " union"
			+ " select account_no, default_flag from "
			+ TechnicalResourceProvider.TABLE_MASTER_ACCOUNT_TNX + " where beneficiary_group_id = ?)"
			+ " order by default_flag desc";
	
	private static final String GET_SELLER_REFERENCE = "select b.cpty_customer_reference from "
			+ TechnicalResourceProvider.TABLE_FSCM_PROGRAM
			+ " a join "
			+ TechnicalResourceProvider.TABLE_PROGRAM_CPTY_ASSOCIATION
			+ " b ON(a.COMPANY_ID = b.CPTY_CUSTOMER_ID and a.program_code = b.program_code)"
			+ " join "
			+ TechnicalResourceProvider.TABLE_MASTER_BENEFICIARY
			+ " c on(a.COMPANY_ID = c.company_id and b.CPTY_CUSTOMER_ID = c.company_id)"
			+ " and (b.BENEFICIARY_ID = c.BENEFICIARY_ID) "
			+ " where a.program_code = ? and a.customer_reference = ? "
			+ " and (c.abbv_name = ? or c.BENEFICIARY_COMPANY_ABBV_NAME= ?)" ;
	
	public static final List<String> PRODUCT_LIST_TO_SHOW_BILL_REFERENCE = Arrays.asList(BusinessCodes.N001_LC,
			BusinessCodes.N001_EL, BusinessCodes.N001_SI, BusinessCodes.N001_SR);

	protected static Map<String, String> entityIdNameMap = new HashMap<>();
	/*
	 * 
	 * The below method is used by reg.xsl for setting the value of actv_flag for the customer based on
	 * the <cust_status> value sent as part of the REG/CUSTDETAIL message from the back office if in case
	 * the value is missing
	 */
	public static String activeFlagBusinessCodeForCustomer(String status, String customer_exist,
			String existCuststatus) throws Exception
	{
		if ((status != null) && !("".equals(status)))
		{
			if (TechnicalResourceProvider.ACTIVE_STATUS.equalsIgnoreCase(status))
			{
				return BusinessCodes.N020_ACTIVE;
			}
			else if (TechnicalResourceProvider.DELETE_STATUS.equalsIgnoreCase(status)
					|| TechnicalResourceProvider.INACTIVE_STATUS.equalsIgnoreCase(status))
			{
				return BusinessCodes.N020_INACTIVE;
			}
		}
		else
		{
			if ("true".equalsIgnoreCase(customer_exist)
					&& (existCuststatus != null)
						&& !("".equals(existCuststatus)))
			{
				return existCuststatus.equalsIgnoreCase(BusinessCodes.N020_ACTIVE)
						? BusinessCodes.N020_ACTIVE
						: BusinessCodes.N020_INACTIVE;
			}
			else if (TechnicalResourceProvider.ACTIVE_STATUS.equalsIgnoreCase(
					JetspeedResources.getString(
							JetspeedResources.DEFAULT_CUSTOMER_STATUS,
								TechnicalResourceProvider.ACTIVE_STATUS)))
			{
				return BusinessCodes.N020_ACTIVE;
			}
			else if (TechnicalResourceProvider.INACTIVE_STATUS.equalsIgnoreCase(
					JetspeedResources.getString(
							JetspeedResources.DEFAULT_CUSTOMER_STATUS,
								TechnicalResourceProvider.ACTIVE_STATUS)))
			{
				return BusinessCodes.N020_INACTIVE;
			}
		}
		// default.customer.status property value has been mispelt, hence by default ACTIVE status is
		// used
		return BusinessCodes.N020_ACTIVE;
	}

	/*
	 * The below method is used by reg.xsl for setting the value of actv_flag for the user based on the
	 * <cust_status> value sent as part of the REG/CUSTDETAIL message from the back office if in case the
	 * value is missing
	 */
	public static String activeFlagBusinessCodeForUser(String status)
	{
		if ((status != null) && !("".equals(status)))
		{
			if (TechnicalResourceProvider.ACTIVE_STATUS.equalsIgnoreCase(status))
			{
				return BusinessCodes.N020_ACTIVE;
			}
			else if (TechnicalResourceProvider.DELETE_STATUS.equalsIgnoreCase(status)
					|| TechnicalResourceProvider.INACTIVE_STATUS.equalsIgnoreCase(status))
			{
				return BusinessCodes.N020_INACTIVE;
			}
		}
		else
		{
			if (TechnicalResourceProvider.ACTIVE_STATUS.equalsIgnoreCase(
					JetspeedResources.getString(
							JetspeedResources.DEFAULT_CUSTOMER_USER_STATUS,
								TechnicalResourceProvider.ACTIVE_STATUS)))
			{
				return BusinessCodes.N020_ACTIVE;
			}
			else if (TechnicalResourceProvider.INACTIVE_STATUS.equalsIgnoreCase(
					JetspeedResources.getString(
							JetspeedResources.DEFAULT_CUSTOMER_USER_STATUS,
								TechnicalResourceProvider.ACTIVE_STATUS)))
			{
				return BusinessCodes.N020_INACTIVE;
			}
		}
		// default.customer.user.status property value has been mispelt, hence by default ACTIVE status
		// is used
		return BusinessCodes.N020_ACTIVE;
	}

	/**
	 * Adds the [name, abbvName, searchSelfAdmin] criteria to the list if the search values are present.
	 *
	 * @param abbvColumn
	 * @param nameColumn
	 * @param selfAdminColumn
	 * @param searchAbbvName
	 * @param searchName
	 * @param searchSelfAdmin
	 * @param searchCriteriaList
	 * @throws GTPException
	 */
	public static void addNameAndABBVNameSearchCriterionToList(String abbvColumn, String nameColumn,
			String selfAdminColumn, String searchAbbvName, String searchName, String searchSelfAdmin,
			List<SearchCriteria> searchCriteriaList) throws GTPException
	{
		if ((searchAbbvName != null) && !("".equals(searchAbbvName)))
		{
			SearchCriteria searchAbbvNameCriteria = Utils.prepareNameSearchCriteria(
					abbvColumn,
						searchAbbvName,
						DefaultResourceProvider.COMPANY_ABBV_NAME_SEARCH_CASE_SENSITIVE_ENABLE,
						DefaultResourceProvider.COMPANY_ABBV_NAME_SEARCH_MIXEDCASE_ENABLE);
			searchCriteriaList.add(searchAbbvNameCriteria);
		}
		if ((searchName != null) && !("".equals(searchName)))
		{
			SearchCriteria searchNameCriteria = Utils.prepareNameSearchCriteria(
					nameColumn,
						searchName,
						DefaultResourceProvider.COMPANY_NAME_SEARCH_CASE_SENSITIVE_ENABLE,
						DefaultResourceProvider.COMPANY_NAME_SEARCH_MIXEDCASE_ENABLE);
			searchCriteriaList.add(searchNameCriteria);
		}
		if ((searchSelfAdmin != null) && !("".equals(searchSelfAdmin)))
		{
			SearchCriteria searchNameCriteria = Utils.prepareNameSearchCriteria(
					selfAdminColumn,
					searchSelfAdmin,
					DefaultResourceProvider.COMPANY_NAME_SEARCH_CASE_SENSITIVE_ENABLE,
					DefaultResourceProvider.COMPANY_NAME_SEARCH_MIXEDCASE_ENABLE);
			searchCriteriaList.add(searchNameCriteria);
		}
	}
	
	public static void addCompanyFieldsSearchCriterionToList(Map<String, String> searchColumn2FieldMap, String abbvColumn, String nameColumn,
			String searchAbbvName, String searchName, List<SearchCriteria> searchCriteriaList)
					throws GTPException
	{
		for(Entry<String, String> aCol2Field: searchColumn2FieldMap.entrySet())
		{
			SearchCriteria searchAbbvNameCriteria = Utils.prepareNameSearchCriteria(
					aCol2Field.getKey(),
					aCol2Field.getValue(),
					DefaultResourceProvider.COMPANY_ABBV_NAME_SEARCH_CASE_SENSITIVE_ENABLE,
					DefaultResourceProvider.COMPANY_ABBV_NAME_SEARCH_MIXEDCASE_ENABLE);
			searchCriteriaList.add(searchAbbvNameCriteria);
		}
		if ((searchAbbvName != null) && !("".equals(searchAbbvName)))
		{
			SearchCriteria searchAbbvNameCriteria = Utils.prepareNameSearchCriteria(
					abbvColumn,
					searchAbbvName,
					DefaultResourceProvider.COMPANY_ABBV_NAME_SEARCH_CASE_SENSITIVE_ENABLE,
					DefaultResourceProvider.COMPANY_ABBV_NAME_SEARCH_MIXEDCASE_ENABLE);
			searchCriteriaList.add(searchAbbvNameCriteria);
		}
		if ((searchName != null) && !("".equals(searchName)))
		{
			SearchCriteria searchNameCriteria = Utils.prepareNameSearchCriteria(
					nameColumn,
					searchName,
					DefaultResourceProvider.COMPANY_NAME_SEARCH_CASE_SENSITIVE_ENABLE,
					DefaultResourceProvider.COMPANY_NAME_SEARCH_MIXEDCASE_ENABLE);
			searchCriteriaList.add(searchNameCriteria);
		}
		if (("selfAdmin" != null) && !("".equals("selfAdmin")))
		{
			SearchCriteria searchNameCriteria = Utils.prepareNameSearchCriteria(
					"dual_control",
					"self",
					DefaultResourceProvider.COMPANY_NAME_SEARCH_CASE_SENSITIVE_ENABLE,
					DefaultResourceProvider.COMPANY_NAME_SEARCH_MIXEDCASE_ENABLE);
			searchCriteriaList.add(searchNameCriteria);
		}
	}

	// Convert string into Amount string for Limit Amount in user profile
	public static String bigDecimalToAmountString(String limitAmount, String currency, String language)
			throws Exception
	{
		if ((limitAmount != null) && !("".equals(limitAmount)))
		{
			BigDecimal amount = new BigDecimal(limitAmount);
			String result;
			try
			{
				result = ConvertTools.bigDecimalToAmountString(amount, currency, language);
				return result;
			}
			catch (Exception e)
			{
				throw new GTPException("Error in bigDecimalToAmountString", e);
			}
		}
		else
		{
			return "";
		}
	}

	/**
	 * This method receives an ArrayList of objects of the following types: {@link java.math.BigDecimal},
	 * {@link java.sql.Blob}, {@link java.lang.Boolean}, {@link java.lang.Byte}, byte[],
	 * {@link java.sql.Clob}, {@link java.lang.Double}, {@link java.lang.Float},
	 * {@link java.lang.Integer}, {@link java.sql.Date}, {@link java.util.Date}, {@link java.lang.Long},
	 * {@link java.lang.Short}, {@link java.lang.String}, {@link java.sql.Time},
	 * {@link java.sql.Timestamp} or {@link java.net.URL} and passes them as parameters to the
	 * PreparedStatement passed as argument.
	 *
	 * @param pstmt The PreparedStatement to populate. It should have been already initialized with a
	 *            query.
	 * @param values the ArrayList containing the values.
	 * @throws SQLException If any of the items in the list if not of the types above, an SQLException is
	 *             thrown
	 */
	public static int bindValueToPreparedStatement(PreparedStatement pstmt, List values)
			throws SQLException
	{
		return bindValueToPreparedStatement(pstmt, values, 1);
	}

	public static int bindValueToPreparedStatement(PreparedStatement pstmt, List values, int startIndex)
			throws SQLException
	{
		int index = startIndex;
		for (Object currentValue : values)
		{
			if (currentValue instanceof String)
			{
				pstmt.setString(index++, (String) currentValue);
			}
			else if (currentValue instanceof BigDecimal)
			{
				pstmt.setBigDecimal(index++, (BigDecimal) currentValue);
			}
			else if (currentValue instanceof Blob)
			{
				pstmt.setBlob(index++, (Blob) currentValue);
			}
			else if (currentValue instanceof Boolean)
			{
				pstmt.setBoolean(index++, (Boolean) currentValue);
			}
			else if (currentValue instanceof Byte)
			{
				pstmt.setByte(index++, (Byte) currentValue);
			}
			else if (currentValue instanceof byte[])
			{	
				pstmt.setBytes(index++, (byte[]) currentValue);
			}
			else if (currentValue instanceof Clob)
			{
				pstmt.setClob(index++, (Clob) currentValue);
			}
			else if (currentValue instanceof java.sql.Date)
			{
				pstmt.setDate(index++, (java.sql.Date) currentValue);
			}
			else if (currentValue instanceof Double)
			{
				pstmt.setDouble(index++, (Double) currentValue);
			}
			else if (currentValue instanceof Float)
			{
				pstmt.setFloat(index++, (Float) currentValue);
			}
			else if (currentValue instanceof Integer)
			{
				pstmt.setInt(index++, (Integer) currentValue);
			}
			else if (currentValue instanceof Long)
			{
				pstmt.setLong(index++, (Long) currentValue);
			}
			else if (currentValue instanceof Short)
			{
				pstmt.setShort(index++, (Short) currentValue);
			}
			else if (currentValue instanceof Time)
			{
				pstmt.setTime(index++, (Time) currentValue);
			}
			else if (currentValue instanceof Timestamp)
			{
				pstmt.setTimestamp(index++, (Timestamp) currentValue);
			}
			else if (currentValue instanceof java.util.Date)
			{
				pstmt.setDate(index++, new java.sql.Date(((java.util.Date) currentValue).getTime()));
			}
			else if (currentValue instanceof URL)
			{
				pstmt.setURL(index++, (URL) currentValue);
			}
			else if (currentValue == null)
			{
				pstmt.setString(index++, null);
			}
			else
			{
				throw new SQLException("Type not recognized: "
						+ currentValue.getClass()
							+ ". Make sure all parameters in the ArrayList are of the following types: "
							+ "java.math.BigDecimal, java.sql.Blob, java.lang.Boolean, java.lang.Byte, byte[], java.sql.Clob, java.lang.Double, "
							+ "java.lang.Float, java.lang.Integer, java.sql.Date, java.util.Date, java.lang.Long, java.lang.Short, java.lang.String, "
							+ "java.sql.Time, java.sql.Timestamp or java.net.URL.");
			}
		}
		return index;
	}

	/**
	 * Add available currencies for static bank to the presentation fields.
	 *
	 * @param data RunData
	 * @param sb StaticBank - Static Bank Object to which the presentation fields needs to be saved.
	 * @throws GTPException - If an error occurs while retreiving from the backend.
	 */
	public static void buildAvailCurrencyXml(RunData data, StaticBank sb) throws GTPException
	{
		StringBuilder xmlBuffer = new StringBuilder();
		String curCode = null;
		String curDesc = null;
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		StringBuilder query = new StringBuilder();
		try
		{
			con = PoolBrokerService.getConnection();
			query.append("SELECT iso_code, name FROM ");
			query.append(TechnicalResourceProvider.TABLE_MASTER_CURRENCY);
			query.append(" WHERE iso_code NOT IN ");
			query.append("(" + GET_CURRENCY_CODES + ")");
			stmt = con.prepareStatement(query.toString());
			stmt.setString(1, Parameters.CORRESPONDENT_BANK);
			stmt.setString(2, sb.getCompany_id().getStringValue());
			rset = stmt.executeQuery();
			while (rset.next())
			{
				curCode = rset.getString(1);
				curDesc = rset.getString(2);
				xmlBuffer.append("<avail_currency_details>");
				xmlBuffer.append("<currency_description>")
						.append(curDesc)
						.append("</currency_description>");
				xmlBuffer.append("<currency_code>").append(curCode).append("</currency_code>");
				xmlBuffer.append("</avail_currency_details>");
			}
		}
		catch (SQLException e)
		{
			throw new GTPException("Error while retrieving currency details", e);
		}
		catch (Exception e)
		{
			throw new GTPException("Error while retrieving currency details", e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
		XMLTextField currencyField = (XMLTextField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
		currencyField.setValue(xmlBuffer.toString());
		sb.getPresentationFields().put(TechnicalResourceProvider.AVAIL_CURRENCY_DETAILS, currencyField);
	}

	/**
	 * Fetch code data value and description and add to presentation fields
	 *
	 * @param data
	 * @param productCode
	 * @param parameterId
	 * @param detailTag
	 * @param codeTag
	 * @param descTag
	 * @return XMLString
	 * @throws GTPException
	 */
	public static String buildCodeDataFields(RunData data, String productCode, String parameterId,
			String detailTag, String codeTag, String descTag) throws GTPException
	{
		return buildCodeDataFields(
				data,
					productCode,
					parameterId,
					detailTag,
					codeTag,
					descTag,
					BusinessCodes.N034_NO);
	}

	/**
	 * Fetch code data value and description and add to presentation fields
	 *
	 * @param data
	 * @param productCode
	 * @param parameterId
	 * @param detailTag
	 * @param codeTag
	 * @param descTag
	 * @param specificOrderFlag flag to denote whether specific order is required or not. Valid values
	 *            are 'Y' and 'N'.
	 * @return XMLString
	 * @throws GTPException
	 */
	public static String buildCodeDataFields(RunData data, String productCode, String parameterId,
			String detailTag, String codeTag, String descTag, String specificOrderFlag)
			throws GTPException
	{
		return buildCodeDataFields(
				data,
					productCode,
					parameterId,
					detailTag,
					codeTag,
					descTag,
					specificOrderFlag,
					null,
					BusinessCodes.N034_NO);
	}

	/**
	 * Fetch code data value and description and add to presentation fields
	 *
	 * @param data
	 * @param productCode
	 * @param parameterId
	 * @param detailTag
	 * @param codeTag
	 * @param descTag
	 * @param specificOrderFlag flag to denote whether specific order is required or not. Valid values
	 *            are 'Y' and 'N'.
	 * @return XMLString
	 * @throws GTPException
	 */
	public static String buildCodeDataFields(RunData data, String productCode, String parameterId,
			String detailTag, String codeTag, String descTag, String specificOrderFlag, List savedCodes)
			throws GTPException
	{
		return buildCodeDataFields(
				data,
					productCode,
					parameterId,
					detailTag,
					codeTag,
					descTag,
					specificOrderFlag,
					savedCodes,
					BusinessCodes.N034_NO);
	}

	/**
	 * Fetch code data value and description and add to presentation fields
	 *
	 * @param data
	 * @param productCode
	 * @param parameterId
	 * @param detailTag
	 * @param codeTag
	 * @param descTag
	 * @param specificOrderFlag flag to denote whether specific order is required or not. Valid values
	 *            are 'Y' and 'N'.
	 * @return XMLString
	 * @throws GTPException
	 */
	public static String buildCodeDataFields(RunData data, String productCode, String parameterId,
			String detailTag, String codeTag, String descTag, String specificOrderFlag,
			String bankSpecific) throws GTPException
	{
		return buildCodeDataFields(
				data,
					productCode,
					parameterId,
					detailTag,
					codeTag,
					descTag,
					specificOrderFlag,
					null,
					bankSpecific);
	}

	/**
	 * Fetch code data value and description and add to presentation fields with specific savedCode of
	 * list (liquidity frequency , liquidity balanace type)
	 *
	 * @param data
	 * @param productCode
	 * @param parameterId
	 * @param detailTag
	 * @param codeTag
	 * @param descTag
	 * @param specificOrderFlag
	 * @param savedCodes
	 * @return
	 * @throws GTPException
	 */
	public static String buildCodeDataFields(RunData data, String productCode, String parameterId,
			String detailTag, String codeTag, String descTag, String specificOrderFlag, List savedCodes,
			String bankSpecific) throws GTPException
	{
		StringBuilder xmlBuffer = new StringBuilder();
		StringBuilder savedCodesAsString = new StringBuilder();
		ListComparator tmpComparator = null;
		tmpComparator = new ListComparator(LONG_DESC, CODE_VAL, true);
		boolean specificOrderRequired = (BusinessCodes.N034_YES.equalsIgnoreCase(specificOrderFlag))
				? true
				: false;
		boolean bankSpecificFetch = (BusinessCodes.N034_YES.equalsIgnoreCase(bankSpecific)) ? true
				: false;
		int companyId = ((GTPUser) data.getUser()).getCompanyId();
		if (bankSpecificFetch)
		{
			String bankAbbvName = Utils.getBankAbbvName(data);
			String companyIdStr = Utils.getBankIdFromBankAbbvName(bankAbbvName);
			companyId = StringUtils.isNotEmpty(companyIdStr) ? Integer.parseInt(companyIdStr)
					: companyId;
		}
		ListElementSet tmpSet = CodeData.retrieveCodeData(
				DefaultResourceProvider.BRANCH_CODE,
					Integer.toString(companyId),
					productCode,
					TechnicalResourceProvider.WILDCARD,
					parameterId,
					((GTPUser) data.getUser()).getLanguage(),
					tmpComparator,
					true,
					specificOrderRequired,
					null);
		String codeValue = null;
		String codeDescription = null;
		for (Iterator itr = tmpSet.elements(); itr.hasNext();)
		{
			ListElement element = (ListElement) itr.next();
			codeValue = (String) element.getData(CODE_VAL, "");
			codeDescription = (String) element.getData(LONG_DESC, "");
			xmlBuffer.append("<").append(detailTag).append(">");
			xmlBuffer.append("<")
					.append(descTag)
					.append(">")
					.append(codeDescription)
					.append("</")
					.append(descTag)
					.append(">");
			xmlBuffer.append("<")
					.append(codeTag)
					.append(">")
					.append(codeValue)
					.append("</")
					.append(codeTag)
					.append(">");
			if ((savedCodes != null) && !savedCodes.isEmpty())
			{
				for (int i = 0; i < savedCodes.size(); i++)
				{
					savedCodesAsString.append(savedCodes.get(i));
					if (i != (savedCodes.size() - 1))
					{
						savedCodesAsString.append(", ");
					}
				}
				xmlBuffer.append("<").append(TechnicalResourceProvider.IS_CHECKED).append(">");
				if (savedCodesAsString.toString().contains(codeValue))
				{
					xmlBuffer.append(BusinessCodes.N034_YES);
				}
				else
				{
					xmlBuffer.append(BusinessCodes.N034_NO);
				}
				xmlBuffer.append("</").append(TechnicalResourceProvider.IS_CHECKED).append(">");
			}
			xmlBuffer.append("</").append(detailTag).append(">");
		}
		return xmlBuffer.toString();
	}

	/**
	 * Fetch code data values and description and add to presentation fields under the field name tag
	 *
	 * @param data : Rundata
	 * @param tp : Transaction Product File
	 * @param productCode : Product Code
	 * @param parameterId : Code data Id
	 * @param detailTag : Parent Xml tag for every code data row
	 * @param codeTag : Code value tag
	 * @param descTag : Code description tag
	 * @param fieldName : Parent Xml tag for the presentation field
	 * @throws GTPException
	 */
	public static void buildCodeDataFields(RunData data, TransactionProductFile tp, String productCode,
			String parameterId, String detailTag, String codeTag, String descTag, String fieldName)
			throws GTPException
	{
		StringBuilder xmlBuffer = new StringBuilder();
		ListComparator tmpComparator = null;
		tmpComparator = new ListComparator(LONG_DESC, CODE_VAL, true);
		ListElementSet tmpSet = CodeData.retrieveCodeData(
				data,
					DefaultResourceProvider.BRANCH_CODE,
					Integer.toString(((GTPUser) data.getUser()).getCompanyId()),
					productCode,
					TechnicalResourceProvider.WILDCARD,
					parameterId,
					((GTPUser) data.getUser()).getLanguage(),
					tmpComparator,null);
		String codeValue = null;
		String codeDescription = null;
		for (Iterator itr = tmpSet.elements(); itr.hasNext();)
		{
			ListElement element = (ListElement) itr.next();
			codeValue = (String) element.getData(CODE_VAL, "");
			codeDescription = (String) element.getData(LONG_DESC, "");
			xmlBuffer.append("<").append(detailTag).append(">");
			xmlBuffer.append("<")
					.append(descTag)
					.append(">")
					.append(codeDescription)
					.append("</")
					.append(descTag)
					.append(">");
			xmlBuffer.append("<")
					.append(codeTag)
					.append(">")
					.append(codeValue)
					.append("</")
					.append(codeTag)
					.append(">");
			xmlBuffer.append("</").append(detailTag).append(">");
		}
		XMLTextField ruleField = (XMLTextField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
		ruleField.setValue(xmlBuffer.toString());
		ruleField.setName(fieldName);
		tp.getPresentationFields().addField(fieldName, ruleField);
	}

	/**
	 * Add existing/selected currencies for static bank to the presentation fields.
	 *
	 * @param data RunData
	 * @param sb StaticBank - Static Bank Object to which the presentation fields needs to be saved.
	 * @throws GTPException - If an error occurs while retreiving from the backend.
	 */
	public static void buildExistingCurrencyXml(RunData data, StaticBank sb) throws GTPException
	{
		StringBuilder xmlBuffer = new StringBuilder();
		String curCode = null;
		String curDesc = null;
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		StringBuilder query = new StringBuilder();
		try
		{
			con = PoolBrokerService.getConnection();
			query.append("SELECT iso_code, name FROM ");
			query.append(TechnicalResourceProvider.TABLE_MASTER_CURRENCY);
			query.append(" a INNER JOIN ");
			query.append(TechnicalResourceProvider.TABLE_GTP_PARAM_DATA);
			query.append(
					" b ON a.iso_code=b.key_2 where (b.parm_id = ? and b.company_id = ? and b.key_1 = ?)");
			stmt = con.prepareStatement(query.toString());
			stmt.setString(1, Parameters.CORRESPONDENT_BANK);
			stmt.setString(2, sb.getCompany_id().getStringValue());
			stmt.setString(3, sb.getBank_id().getStringValue());
			rset = stmt.executeQuery();
			while (rset.next())
			{
				curCode = rset.getString(1);
				curDesc = rset.getString(2);
				xmlBuffer.append("<existing_currency_details>");
				xmlBuffer.append("<currency_description>")
						.append(curDesc)
						.append("</currency_description>");
				xmlBuffer.append("<currency_code>").append(curCode).append("</currency_code>");
				xmlBuffer.append("</existing_currency_details>");
			}
		}
		catch (SQLException e)
		{
			throw new GTPException("Error while retrieving currency details", e);
		}
		catch (Exception e)
		{
			throw new GTPException("Error while retrieving currency details", e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
		XMLTextField currencyField = (XMLTextField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
		currencyField.setValue(xmlBuffer.toString());
		sb.getPresentationFields().put(TechnicalResourceProvider.EXIST_CURRENCY_DETAILS, currencyField);
	}

	/**
	 * <p>
	 * Add Finance repayment options to XML/as a XML.
	 * </p>
	 *
	 * @param data the RunData object
	 * @param tp the product file
	 * @param productCode
	 * @param parameterId The parameter Id of code Finance repayment options
	 * @throws GTPException when encountered any problem in retrieving the code data.
	 */
	public static void buildFinanceRepaymentOptions(RunData data, TransactionProductFile tp,
			String productCode, String parameterId) throws GTPException
	{
		LOG.info("START::: building finance repayment options ");
		StringBuilder xmlBuffer = new StringBuilder();
		ListComparator tmpComparator = null;
		tmpComparator = new ListComparator(LONG_DESC, CODE_VAL, true);
		ListElementSet tmpSet = CodeData.retrieveCodeData(
				data,
					DefaultResourceProvider.BRANCH_CODE,
					Integer.toString(((GTPUser) data.getUser()).getCompanyId()),
					productCode,
					TechnicalResourceProvider.WILDCARD,
					parameterId,
					((GTPUser) data.getUser()).getLanguage(),
					tmpComparator,null);
		String codeValue = null;
		String codeDescription = null;
		for (Iterator itr = tmpSet.elements(); itr.hasNext();)
		{
			ListElement element = (ListElement) itr.next();
			codeValue = (String) element.getData(CODE_VAL, "");
			codeDescription = (String) element.getData(LONG_DESC, "");
			xmlBuffer.append("<finance_repayment_details>");
			xmlBuffer.append("<finance_repayment_description>")
					.append(codeDescription)
					.append("</finance_repayment_description>");
			xmlBuffer.append("<finance_repayment_code>")
					.append(codeValue)
					.append("</finance_repayment_code>");
			xmlBuffer.append("</finance_repayment_details>");
		}
		XMLTextField ruleField = (XMLTextField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
		ruleField.setValue(xmlBuffer.toString());
		ruleField.setName(TechnicalResourceProvider.FINANCE_REPAYMENT);
		tp.getPresentationFields().addField(TechnicalResourceProvider.FINANCE_REPAYMENT, ruleField);
		LOG.info("END::: building finance repayment options ");
	}

	/**
	 * FX Param Data Construction when the sub-product code is known
	 *
	 * @param data
	 * @param file
	 * @param subProductCode
	 * @throws GTPException
	 */
	public static void buildFXParamData(RunData data, TransactionProductFile file, String productCode,
			String subProductCode) throws GTPException
	{
		LOG.info("START::: building fx parameter data");
		List<String> subProducts = new ArrayList<String>();
		subProducts.add(subProductCode);
		buildSubProductFXParamData(data, file, productCode, subProducts);
		LOG.info("END::: building fx parameter data");
	}

	/**
	 * Add Product Rules Applicable to the presentation fields
	 *
	 * @param data
	 * @param tp
	 * @param productCode
	 * @param parameterId
	 * @throws GTPException
	 */
	public static void buildProductRulesDetailsXml(RunData data, TransactionProductFile tp,
			String productCode, String parameterId) throws GTPException
	{
		StringBuilder xmlBuffer = new StringBuilder();
		ListComparator tmpComparator = null;
		tmpComparator = new ListComparator(LONG_DESC, CODE_VAL, true);
		ListElementSet tmpSet = CodeData.retrieveCodeData(
				data,
					DefaultResourceProvider.BRANCH_CODE,
					Integer.toString(((GTPUser) data.getUser()).getCompanyId()),
					productCode,
					TechnicalResourceProvider.WILDCARD,
					parameterId,
					((GTPUser) data.getUser()).getLanguage(),
					tmpComparator,null);
		String codeValue = null;
		String codeDescription = null;
		for (Iterator itr = tmpSet.elements(); itr.hasNext();)
		{
			ListElement element = (ListElement) itr.next();
			codeValue = (String) element.getData(CODE_VAL, "");
			codeDescription = (String) element.getData(LONG_DESC, "");
			xmlBuffer.append("<product_rule_details>");
			xmlBuffer.append("<product_rule_description>")
					.append(codeDescription)
					.append("</product_rule_description>");
			xmlBuffer.append("<product_rule_code>").append(codeValue).append("</product_rule_code>");
			xmlBuffer.append("</product_rule_details>");
		}
		XMLTextField ruleField = (XMLTextField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
		ruleField.setValue(xmlBuffer.toString());
		ruleField.setName(TechnicalResourceProvider.PRODUCT_RULE);
		tp.getPresentationFields().addField(TechnicalResourceProvider.PRODUCT_RULE, ruleField);
	}

	/**
	 * Add Product Type Code Details of all products to the presentation fields. Pass wildCardFlag as
	 * true to get value including wildCard
	 *
	 * @param data
	 * @param productCode
	 * @param parameterId
	 * @param getWildCardValue TODO
	 * @param tp
	 * @throws GTPException
	 */
	public static String buildProductTypeCodeDetailsXml(RunData data, String productCode,
			String parameterId, boolean getWildCardValue) throws GTPException
	{
		StringBuilder xmlBuffer = new StringBuilder();
		ListComparator tmpComparator = null;
		tmpComparator = new ListComparator("product_code", CODE_VAL, true);
		ListElementSet tmpSet = CodeData.retrieveCodeData(
				DefaultResourceProvider.BRANCH_CODE,
					Integer.toString(((GTPUser) data.getUser()).getCompanyId()),
					productCode,
					TechnicalResourceProvider.WILDCARD,
					parameterId,
					((GTPUser) data.getUser()).getLanguage(),
					tmpComparator,
					false,
					null);
		String codeValue = null;
		String codeDescription = null;
		Map<String, List<ListElement>> map = new HashMap<String, List<ListElement>>();
		for (Iterator itr = tmpSet.elements(); itr.hasNext();)
		{
			ListElement element = (ListElement) itr.next();
			String keyCode = (String) element.getData("product_code", "");
			if (!getWildCardValue)
			{
				String keyValue = (String) element.getData(CODE_VAL, "");
				if (keyValue.equals(TechnicalResourceProvider.WILDCARD))
				{
					continue;
				}
			}
			List<ListElement> existingList;
			if (map.containsKey(keyCode))
			{
				existingList = map.get(keyCode);
				map.put(keyCode, existingList);
			}
			else
			{
				existingList = new ArrayList<ListElement>();
			}
			existingList.add(element);
			map.put(keyCode, existingList);
		}
		for (String key : map.keySet())
		{
			xmlBuffer.append("<product_type_element>");
			xmlBuffer.append("<product_code>");
			xmlBuffer.append(BusinessCodes.N001_WILDCARD.equals(key) ? "ALL" : key);
			xmlBuffer.append("</product_code>");
			List<ListElement> tempList = map.get(key);
			for (ListElement element : tempList)
			{
				codeValue = (String) element.getData(CODE_VAL, "");
				codeDescription = (String) element.getData(LONG_DESC, "");
				xmlBuffer.append("<product_type_details>");
				xmlBuffer.append("<product_type_description>")
						.append(codeDescription)
						.append("</product_type_description>");
				xmlBuffer.append("<product_type_code>").append(codeValue).append("</product_type_code>");
				xmlBuffer.append("</product_type_details>");
			}
			xmlBuffer.append("</product_type_element>");
		}
		return xmlBuffer.toString();
	}

	/**
	 * Add Product Type Code Details to the presentation fields
	 *
	 * @param data
	 * @param tp
	 * @param productCode
	 * @param parameterId
	 * @throws GTPException
	 */
	public static void buildProductTypeCodeDetailsXml(RunData data, TransactionProductFile tp,
			String productCode, String parameterId) throws GTPException
	{
		StringBuilder xmlBuffer = new StringBuilder();
		ListComparator tmpComparator = null;
		tmpComparator = new ListComparator(LONG_DESC, CODE_VAL, true);
		ListElementSet tmpSet = CodeData.retrieveCodeData(
				data,
					DefaultResourceProvider.BRANCH_CODE,
					Integer.toString(((GTPUser) data.getUser()).getCompanyId()),
					productCode,
					TechnicalResourceProvider.WILDCARD,
					parameterId,
					((GTPUser) data.getUser()).getLanguage(),
					tmpComparator,null);
		String codeValue = null;
		String codeDescription = null;
		for (Iterator itr = tmpSet.elements(); itr.hasNext();)
		{
			ListElement element = (ListElement) itr.next();
			codeValue = (String) element.getData(CODE_VAL, "");
			if (TechnicalResourceProvider.WILDCARD.equals(codeValue))
			{
				continue;
			}
			codeDescription = (String) element.getData(LONG_DESC, "");
			xmlBuffer.append("<product_type_details>");
			xmlBuffer.append("<product_type_description>")
					.append(codeDescription)
					.append("</product_type_description>");
			xmlBuffer.append("<product_type_code>").append(codeValue).append("</product_type_code>");
			xmlBuffer.append("</product_type_details>");
		}
		XMLTextField transferPurposeField = (XMLTextField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
		transferPurposeField.setValue(xmlBuffer.toString());
		transferPurposeField.setName(TechnicalResourceProvider.PRODUCT_TYPE_CODE);
		tp.getPresentationFields()
				.addField(TechnicalResourceProvider.PRODUCT_TYPE_CODE, transferPurposeField);
	}

	public static void buildProvisionalXml(TransactionProductFile tpFile) throws GTPException
	{
		StringBuilder xmlString = new StringBuilder();
		String productCode = tpFile.getProduct_code().getStringValue();
		LargeParameterKey pKey = new LargeParameterKey();
		pKey.setBrch_code(tpFile.getBrch_code().getValue());
		pKey.setCompany_id(tpFile.getCompany_id().getStringValue());
		pKey.setParm_id(Parameters.PROVISIONAL);
		pKey.addKey(LargeParameterKey.PARAMETER_KEY_1, tpFile.getMain_bank_abbv_name().getValue());
		pKey.addKey(LargeParameterKey.PARAMETER_KEY_2, productCode);
		pKey.addKey(
				LargeParameterKey.PARAMETER_KEY_3,
					tpFile.getSub_product_code().getStringValue() != null
							? tpFile.getSub_product_code().getStringValue()
							: TechnicalResourceProvider.WILDCARD);
		pKey.addKey(LargeParameterKey.PARAMETER_KEY_4, tpFile.getTnx_type_code().getStringValue());
		LargeParameterDataSet list = new LargeParameterDataSet(pKey);
		for (Iterator ite = list.iterator(); ite.hasNext();)
		{
			LargeParameterData paramData = (LargeParameterData) ite.next();
			for (int i = 0; i < paramData.getData().size(); i++)
			{
				boolean isProvisionalEnabled = BusinessCodes.N034_YES.equals(
						paramData.getData().get(i).get(LargeParameterData.PARAMETER_DATA_2)) ? true
								: false;
				xmlString.append("<provisional enabled=\"").append(isProvisionalEnabled).append("\">");
				xmlString.append(
						"<type_code>"
								+ paramData.getData().get(i).get(LargeParameterData.PARAMETER_DATA_1)
									+ "</type_code>");
				xmlString.append("</provisional>");
			}
		}
		XMLTextField provisional = (XMLTextField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
		provisional.setValue(xmlString.toString());
		provisional.setName(TechnicalResourceProvider.PROVISIONAL_FLAG);
		tpFile.getPresentationFields().addField(TechnicalResourceProvider.PROVISIONAL_FLAG, provisional);
	}

	/**
	 * Build the list of applicable templates for a particular company type for a company owner as XML
	 *
	 * @param xml, the original XML to which the template list is added
	 * @param ownerAbbvName, the abbreviated name of the owner company
	 * @param companyType, the type of the company which is being added/modified
	 * @throws GTPException, if there is any error in reading the parameter setup
	 */
	public static void buildPSMLTemplateXML(StringBuilder xml, String ownerAbbvName, String companyType)
			throws GTPException
	{
		LargeParameterKey largeKeys = new LargeParameterKey();
		// P241
		largeKeys.setParm_id(Parameters.CUSTOMER_PSML_TEMPLATE);
		largeKeys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
		largeKeys.setCompany_id(ParameterKey.KEY_WILDCARD);
		largeKeys.addKey(ParameterKey.PARAMETER_KEY_1, companyType);
		largeKeys.addKey(ParameterKey.PARAMETER_KEY_2, ownerAbbvName);
		LargeParameterData lData = LargeParameterData.retrieveBestMatchLargeParameterData(largeKeys);
		Set<String> psmlSet = new HashSet<String>();
		for (Map<String, String> eachPsml : lData.getData())
		{
			psmlSet.add(eachPsml.get(LargeParameterData.PARAMETER_DATA_1));
		}
		// add application default psmls also - ideally it can go to P241 with * as abbvname
		if (BusinessCodes.N010_BANK_GROUP.equals(companyType)
				|| BusinessCodes.N010_BANK.equals(companyType))
		{
			psmlSet.add(DefaultResourceProvider.BANK_TEMPLATE_FILTER);
		}
		else if (BusinessCodes.N010_CUSTOMER.equals(companyType)
				|| BusinessCodes.N010_COUNTERPARTY.equals(companyType))
		{
			psmlSet.add(DefaultResourceProvider.CUSTOMER_TEMPLATE_FILTER);
		}
		// split the legal ids to get list of legal ids
		xml.append("<psml_templates>");
		// parse the legal id and append to xml
		for (Iterator iterator = psmlSet.iterator(); iterator.hasNext();)
		{
			String templateName = (String) iterator.next();
			xml.append("<template><name>").append(templateName).append("</name></template>");
		}
		xml.append("</psml_templates>");
	}

	/**
	 * Retrieve the RM Group Names from the param data
	 *
	 * @param compId
	 * @param abbv_Name
	 * @return
	 * @throws GTPException
	 */
	public static String buildRMGroupJson(Integer compId, String abbv_Name) throws GTPException
	{
		JSONObject jsonParentObject = new JSONObject();
		try
		{
			jsonParentObject.put("identifier", "rmGroupName");
			jsonParentObject.put("label", "rmGroupName");
			JSONArray jsonParentArray = new JSONArray();
			new ParameterData();
			ParameterKey key = new ParameterKey();
			key.setParm_id(Parameters.RMGROUP);
			key.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
			key.setCompany_id(compId);
			key.addKey(ParameterKey.PARAMETER_KEY_1, abbv_Name);
			List<ParameterData> rmGroupData = ParameterData.retrieveAllParameterSet(key);
			TreeSet<String> rmGroupSet = new TreeSet<String>();
			for (ParameterData paramData : rmGroupData)
			{
				ParameterKey pKey = paramData.getKeys();
				String groupName = pKey.getKey(ParameterKey.PARAMETER_KEY_2);
				rmGroupSet.add(groupName);
			}
			for (String groupName : rmGroupSet)
			{
				JSONObject jsonObj = new JSONObject();
				StringBuilder fieldsValues = new StringBuilder();
				fieldsValues.append("['").append(groupName).append("']");
				StringBuilder jsPassBackCall = new StringBuilder();
				jsPassBackCall.append("javascript:misys.dialog.passBack(")
						.append("['rmGroup']")
						.append(", ")
						.append(fieldsValues)
						.append(")");
				A link = new A(jsPassBackCall.toString()).addElement(groupName);
				jsonObj.put("rmGroupName", link);
				jsonObj.put("rmGroupId", ConvertTools.filterNull(groupName));
				jsonParentArray.put(jsonObj);
			}
			jsonParentObject.put("items", jsonParentArray);
		}
		catch (GTPException e)
		{
			throw new GTPException(null, "Retrieve RMSGroup, query=", e);
		}
		catch (JSONException e)
		{
			// TODO Auto-generated catch block
			throw new GTPException(null, "Retrieve RMSGroup, query=", e);
		}
		return jsonParentObject.toString();
	}

	/**
	 * FX Param Data Construction when sub-product code is not known
	 *
	 * @param data
	 * @param file
	 * @param subProductCode
	 * @throws GTPException
	 */
	public static void buildSubProductFXParamData(RunData data, TransactionProductFile file,
			String productCode, List<String> subProductCodes) throws GTPException
	{
		StringBuilder fxBankParamXML = new StringBuilder();
		fxBankParamXML.append("<fx_bank_params>");
		for (String subProductCode : subProductCodes)
		{
			fxBankParamXML.append(Utils.getProductsFXBankParameters(data, productCode, subProductCode));
		}
		fxBankParamXML.append("</fx_bank_params>");
		XMLTextField bankFxfield = (XMLTextField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
		bankFxfield.setValue(Utils.cutXMLHeader(fxBankParamXML.toString()));
		bankFxfield.setName("banks_fx_rates");
		file.getPresentationFields().addField("banks_fx_rates", bankFxfield);
	}

	/**
	 * Add Tenor Type Code Details to the presentation fields
	 *
	 * @param data
	 * @param tp
	 * @param productCode
	 * @param parameterId
	 * @throws GTPException
	 */
	public static String buildTenorTypeDetailsXml(RunData data, String productCode, String parameterId)
			throws GTPException
	{
		StringBuilder xmlBuffer = new StringBuilder();
		ListComparator tmpComparator = null;
		tmpComparator = new ListComparator("product_code", CODE_VAL, true);
		ListElementSet tmpSet = CodeData.retrieveCodeData(
				DefaultResourceProvider.BRANCH_CODE,
					Integer.toString(((GTPUser) data.getUser()).getCompanyId()),
					productCode,
					CodeData.WILDCARD,
					parameterId,
					((GTPUser) data.getUser()).getLanguage(),
					tmpComparator,
					false,null);
		String codeValue = null;
		String codeDescription = null;
		Map<String, List<ListElement>> map = new HashMap<String, List<ListElement>>();
		for (Iterator itr = tmpSet.elements(); itr.hasNext();)
		{
			ListElement element = (ListElement) itr.next();
			String keyCode = (String) element.getData("product_code", "");
			if (map.containsKey(keyCode))
			{
				List<ListElement> existingList = map.get(keyCode);
				existingList.add(element);
				map.put(keyCode, existingList);
			}
			else
			{
				List<ListElement> newList = new ArrayList<ListElement>();
				newList.add(element);
				map.put(keyCode, newList);
			}
		}
		for (String key : map.keySet())
		{
			xmlBuffer.append("<tenor_type>");
			xmlBuffer.append("<product_code>");
			xmlBuffer.append(BusinessCodes.N001_WILDCARD.equals(key) ? "ALL" : key);
			xmlBuffer.append("</product_code>");
			List<ListElement> tempList = map.get(key);
			for (ListElement element : tempList)
			{
				codeValue = (String) element.getData(CODE_VAL, "");
				codeDescription = (String) element.getData(LONG_DESC, "");
				xmlBuffer.append("<tenor_type_details>");
				xmlBuffer.append("<tenor_type_description>")
						.append(codeDescription)
						.append("</tenor_type_description>");
				xmlBuffer.append("<tenor_type_code>").append(codeValue).append("</tenor_type_code>");
				xmlBuffer.append("</tenor_type_details>");
			}
			xmlBuffer.append("</tenor_type>");
		}
		return xmlBuffer.toString();
	}

	/**
	 * This functions creates an XML string containing paramters info associated with the main bank.
	 * Currently, it only adds the mt798 info.
	 *
	 * @param file
	 * @return xml string with main bank parameter.
	 * @throws GTPException
	 */
	public static StringBuilder buildXMLforMainBankParameters(TransactionProductFile file)
			throws GTPException
	{
		// Add communication channel (MT798 or not)
		boolean isMT798Enable = Utils.isMT798Enable(
				file.getCompany_id().getStringValue(),
					file.getMain_bank_abbv_name().getStringValue(),
					file.getProduct_code().getValue(),
					file.getSub_product_code().getValue());
		StringBuilder xmlString = new StringBuilder();
		xmlString.append("<bank mt798_enabled=\"").append(isMT798Enable).append("\">");
		xmlString.append("<abbv_name>")
				.append(file.getMain_bank_abbv_name().getStringValue())
				.append("</abbv_name>");
		xmlString.append("</bank>");
		return xmlString;
	}

	public static boolean checkBenficiaryDuplicateAccountNumber(RunData data, String beneficiaryName,
			String accountNumber, String companyId, String accountId)
	{
		String language = null;
		if (data != null)
		{
			GTPUser user = (GTPUser) data.getUser();
			language = user.getLanguage();
		}
		else
		{
			language = DefaultResourceProvider.LANGUAGE;
		}
		try
		{
			return checkDuplicateAccNo(language, accountNumber, companyId, accountId);
		}
		catch (Exception e)
		{
			new GTPException(data, "Save Beneficiary")
					.toECS(language, "ERROR_MSG_SAVEBENEFICIARIES_SAVE");
		}
		return false;
	}

	public static boolean checkAttachementExists(String ref_id) throws GTPException
	{
		Connection con = null;
		PreparedStatement psmt = null;
		StringBuilder query = new StringBuilder();
		Boolean exists = false;
		ResultSet resultSet = null;
		try
		{
			// get a connection to the db
			con = PoolBrokerService.getConnection();
			query.append("select ref_id from GTP_ATTACHMENT_TNX where ref_id = ? ");
			psmt = con.prepareStatement(query.toString());
			psmt.setString(1, ref_id);
			psmt.execute();
			resultSet = psmt.getResultSet();
			exists = resultSet.next();
		}
		catch (Exception e)
		{
			throw new GTPException("synchronize Attachment ", e);
		}
		finally
		{
			Utils.closeResources(con, psmt, resultSet);
		}
		return exists;
	}
	
	public static boolean checkDuplicateAccNo(String language, String accountNumber, String companyId,
			String accountId) throws Exception
	{
		return checkDuplicateAccNo(language, accountNumber, Integer.parseInt(companyId),  StringUtils.isEmpty(accountId) ? 0 : Integer.parseInt(accountId));
	}

	public static boolean checkDuplicateAccNo(String language, String accountNumber, int companyId,
			int accountId) throws Exception
	{
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		PreparedStatement stmt1 = null;
		ResultSet rset1 = null;
		try
		{
			con = PoolBrokerService.getConnection();
			String beneficiaryNameValidatorQuery = "Select 1 from "
					+ TechnicalResourceProvider.TABLE_MASTER_ACCOUNT
						+ " c where c.COMPANY_ID = ? and c.ACCOUNT_NO = ?";
			StringBuilder query = new StringBuilder();
			query.append(beneficiaryNameValidatorQuery);
			if (accountId != 0)
			{
				query.append(" and c.ACCOUNT_ID <> ? ");
				stmt = con.prepareStatement(query.toString());
				stmt.setInt(1, companyId);
				stmt.setString(2, accountNumber);
				stmt.setInt(3, accountId);
			}
			else
			{
				stmt = con.prepareStatement(query.toString());
				stmt.setInt(1, companyId);
				stmt.setString(2, accountNumber);
			}
			rset = stmt.executeQuery();
			if (rset.next())
			{
				return true;
			}
			// Check in Tnx Table
			Utils.closeResources(rset);
			Utils.closeResources(stmt);
			// Search Tnx Table.
			query.setLength(0);
			query.append("select 1  from ")
					.append(TechnicalResourceProvider.TABLE_MASTER_ACCOUNT_TNX)
					.append(" c where c.COMPANY_ID = ? and c.ACCOUNT_NO = ? ")
					.append(" and tnx_stat_code in (?, ?, ?) ");
			// .append(BusinessCodes.N004_INCOMPLETE)
			// .append(",")
			// .append(BusinessCodes.N004_UNCONTROLLED)
			// .append(",")
			// .append(BusinessCodes.N004_CHECKER_RETURN)
			// .append(") ");
			Utils.closeResources(stmt);
			if (accountId != 0)
			{
				query.append(" and account_id not in ( ? ) ");
				stmt1 = con.prepareStatement(query.toString());
				stmt1.setInt(1, companyId);
				stmt1.setString(2, accountNumber);
				stmt1.setString(3, BusinessCodes.N004_INCOMPLETE);
				stmt1.setString(4, BusinessCodes.N004_UNCONTROLLED);
				stmt1.setString(5, BusinessCodes.N004_CHECKER_RETURN);
				stmt1.setInt(6, accountId);
			}
			else
			{
				stmt1 = con.prepareStatement(query.toString());
				stmt1.setInt(1, companyId);
				stmt1.setString(2, accountNumber);
				stmt1.setString(3, BusinessCodes.N004_INCOMPLETE);
				stmt1.setString(4, BusinessCodes.N004_UNCONTROLLED);
				stmt1.setString(5, BusinessCodes.N004_CHECKER_RETURN);
			}

			rset1 = stmt1.executeQuery();
			if (rset1.next())
			{
				return true;
			}
			Utils.closeResources(rset1);
			Utils.closeResources(stmt1);
		}
		catch (SQLException e)
		{
			LOG.error(e.getMessage(), e);
		}
		catch (Exception e)
		{
			LOG.error(e.getMessage(), e);
		}
		finally
		{
			Utils.closeResources(rset1);			
			Utils.closeResources(stmt1);
			Utils.closeResources(con, stmt, rset);

		}
		return false;
	}
	
	/*
	 * To Do - remove this once all all the calls are diverted to checkBeneficiaryDuplicateName(String language, String beneName,
			int companyId, String accountNo, String benId, String entityId, String beneType,
			String accountId)
	 */
	public static boolean checkBeneficiaryDuplicateName(String language, String beneName,
			String companyId, String accountNo, String benId, String entityId, String beneType,
			String accountId)
	{
		return checkBeneficiaryDuplicateName(language, beneName, Integer.parseInt(companyId), accountNo, benId, entityId, beneType, accountId);
	}

	/**
	 * This method checks whether duplicate beneficiary exist in system or not.
	 *
	 * @param language
	 * @param beneName
	 * @param companyId
	 * @param accountNo
	 * @param benId
	 * @param entityId
	 * @param beneType
	 * @param accountId
	 * @throws GTPException
	 */
	public static boolean checkBeneficiaryDuplicateName(String language, String beneName,
			int companyId, String accountNo, String benId, String entityId, String beneType,
			String accountId)
	{
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		List<Object> bindValues = new ArrayList<>();
		int count = 0;
		try
		{
			con = PoolBrokerService.getConnection();
			StringBuilder query = new StringBuilder();
			query.setLength(0);
			query.append("Select c.ACCOUNT_ID");
			// from
			query.append(" from ")
					.append(TechnicalResourceProvider.TABLE_MASTER_ACCOUNT)
					.append(" c where (UPPER(c.COUNTERPARTY_NAME) = UPPER(?) ");
			bindValues.add(beneName);
			if ((benId != null) && !StringUtils.isEmpty(benId))
			{
				query.append("OR UPPER(c.BENEFICIARY_ID) = UPPER(?)) ").append("and c.COMPANY_ID=?");
				bindValues.add(benId);
				bindValues.add(companyId);
			}
			else
			{
				query.append(")and c.COMPANY_ID=?");
				bindValues.add(companyId);
			}
			if (!StringUtils.isEmpty(entityId))
			{
				query.append(" and c.entity=?");
				bindValues.add(entityId);
			}
			if (!StringUtils.isEmpty(accountNo))
			{
				query.append(" and c.account_no=?");
				bindValues.add(accountNo);
			}
			if (!StringUtils.isEmpty(beneType))
			{
				query.append(" and c.product_type=?");
				bindValues.add(beneType);
			}
			stmt = con.prepareStatement(query.toString());
			Utils.bindValueToPreparedStatement(stmt, bindValues);
			rset = stmt.executeQuery();
			while (rset.next())
			{
				count++;
				if (rset.getString(1).equals(accountId))
				{
					return false;
				}
			}
			if (count == 0)
			{
				return false;
			}
		}
		catch (SQLException e)
		{
			LOG.error(TechnicalResourceProvider.SQL_EXCEPTION_MSG + e.getMessage(), e);
		}
		catch (Exception e)
		{
			LOG.error(TechnicalResourceProvider.EXCEPTION_MSG + e.getMessage(), e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
		return true;
	}

	/**
	 * This method checks for already existing external accounts with given account number and bic code
	 *
	 * @param accountNo
	 * @param bicCode
	 * @param accountId
	 * @return
	 * @throws GTPException
	 */
	public static boolean checkDuplicateAccount(String accountNo, String bicCode, int accountId)
			throws GTPException
	{
		Connection con = null;
		PreparedStatement preparedStmt = null;
		ResultSet rset = null;
		StringBuilder queryString = new StringBuilder();
		// Search Master Table
		queryString.append("select account_id  from ")
				.append(TechnicalResourceProvider.TABLE_ACCOUNT)
				.append(" where trim(account_no) = trim(?)")
				.append(" and iso_code = ? ")
				.append(" and account_id not in ( ? ) ");
		try
		{
			con = PoolBrokerService.getConnection();
			// execute
			preparedStmt = con.prepareStatement(queryString.toString());
			preparedStmt.setString(1, accountNo);
			preparedStmt.setString(2, bicCode);
			preparedStmt.setInt(3, accountId);
			rset = preparedStmt.executeQuery();
			if (rset.next())
			{
				return true;
			}
			rset.close();
			rset = null;
			preparedStmt.close();
			preparedStmt = null;
			// Search Tnx Table.
			queryString.setLength(0);
			queryString.append("select account_id  from ")
					.append(TechnicalResourceProvider.TABLE_ACCOUNT_TNX)
					.append(" where trim(account_no) = trim(?)")
					.append(" and iso_code = ? ")
					.append(" and account_id not in ( ? ) ")
					.append(" and tnx_stat_code in (?, ?, ?)");
			// .append(BusinessCodes.N004_INCOMPLETE)
			// .append("','")
			// .append(BusinessCodes.N004_UNCONTROLLED)
			// .append("','")
			// .append(BusinessCodes.N004_CHECKER_RETURN)
			// .append("')");
			Utils.closeResources(rset);
			Utils.closeResources(preparedStmt);
			preparedStmt = con.prepareStatement(queryString.toString());
			int index = 1;
			preparedStmt.setString(index++, accountNo);
			preparedStmt.setString(index++, bicCode);
			preparedStmt.setInt(index++, accountId);
			preparedStmt.setString(index++, BusinessCodes.N004_INCOMPLETE);
			preparedStmt.setString(index++, BusinessCodes.N004_UNCONTROLLED);
			preparedStmt.setString(index++, BusinessCodes.N004_CHECKER_RETURN);
			rset = preparedStmt.executeQuery();
			if (rset.next())
			{
				return true;
			}
		}
		catch (Exception e)
		{
			GTPException.log("BSFExternalAccountMC.class : Error while retrieving Account", e);
			throw new GTPException("BSFExternalAccountMC.class : Error while retrieving Account", e);
		}
		finally
		{
			Utils.closeResources(con, preparedStmt, rset);
		}
		return false;
	}

	/**
	 * checks if the transaction belongs to the RM Group and user is super User
	 *
	 * @param runData
	 * @param tnxRmGroup
	 * @return
	 * @throws GTPException
	 * @throws CompanyNotFoundException
	 */
	public static boolean checkSuperUserRMAccess(RunData runData, ProductFile theFile)
			throws CompanyNotFoundException, GTPException
	{
		GTPUser user = (GTPUser) runData.getUser();
		Boolean accessRecord = false;
		Boolean dispNonRMGrpFlag = DefaultResourceProvider.DISPLY_NON_RM_GROUP_TNXS;
		String bankUserRMGroup = user.getRmGroup();
		GTPCompany customer = GTPSecurity.getCompany(theFile.getCompany_id().getValue());
		String tnxRmGroup = customer.getRmGroup();
		if ((dispNonRMGrpFlag
				&& ((StringUtils.isNotEmpty(bankUserRMGroup) && bankUserRMGroup.equals(tnxRmGroup))
						|| StringUtils.isEmpty(tnxRmGroup)))
				|| (!dispNonRMGrpFlag
						&& StringUtils.isNotEmpty(bankUserRMGroup)
							&& bankUserRMGroup.equals(tnxRmGroup)))
		{
			accessRecord = true;
		}
		return accessRecord;
	}

	/**
	 * Tests for uniqueness of JSON list data
	 *
	 * @throws GTPException
	 */
	public static List checkUniquenessJSONStore(JSONObject json) throws GTPException
	{
		List listOfDuplicates = new ArrayList<String>();
		try
		{
			String identifier = json.get("identifier").toString();
			JSONArray arrayOfItems = (JSONArray) json.get("items");
			List listOfItemsValues = new ArrayList<String>();
			for (int i = 0; i < arrayOfItems.length(); i++)
			{
				JSONObject jsonTemp = (JSONObject) arrayOfItems.get(i);
				String id = jsonTemp.get(identifier).toString();
				if (listOfItemsValues.contains(id))
				{
					listOfDuplicates.add(id);
				}
				else
				{
					listOfItemsValues.add(id);
				}
			}
		}
		catch (JSONException e)
		{
			throw new GTPException(e);
		}
		return listOfDuplicates;
	}
	
	public static boolean emailValidForExistingUser(final String newEmail, String oldEmail, String company, int userId) 
				throws GTPException 
	{
		//Method to check if email is valid for existing user
		if (LOG.isDebugEnabled()) {
			LOG.debug("Inside - emailValidForExistingUser()");
		}
		boolean emailValid = true;
		Connection connection = null;
		PreparedStatement preparedStmt = null;
		ResultSet resultSet = null;
		try {
			connection = PoolBrokerService.getConnection();
			StringBuilder validEmailQuery = new StringBuilder("Select count(*) from ");
			validEmailQuery.append(TechnicalResourceProvider.TABLE_USER);
			validEmailQuery.append(" where lower(email) = lower(?) and company_abbv_name = ? and user_id = ?");
			preparedStmt = connection.prepareStatement(validEmailQuery.toString());
			preparedStmt.setString(1, newEmail);
			preparedStmt.setString(2, company);
			preparedStmt.setInt(3, userId);
			resultSet = preparedStmt.executeQuery();
			emailValid = resultSet.getFetchSize() > 0 ? true : false;
		} catch(SQLException sqlException) {
			LOG.error("LOGERR: Error in executing the query.", sqlException);
			throw new GTPException("Exception Caught in GTPException()", sqlException);
		} catch(Exception e) {
			LOG.error("LOGERR: Error in executing the query.", e);
			throw new GTPException("Exception Caught in GTPException()", e);
		} finally {
			Utils.closeResources(connection, preparedStmt, resultSet);
		}
		if (LOG.isDebugEnabled()) {
			LOG.info("Leaving - checkUniqueEmail()");
		}
		return emailValid;
	}

	public static boolean checkUniqueEmail(final String newEmail, String oldEmail,
			String companyInContext, int userId) throws GTPException
	{
		int count = 0;
		boolean uniqueEmail = true;
		Connection connection = null;
		PreparedStatement preparedStmt = null;
		ResultSet resultSet = null;
		try {
		connection = PoolBrokerService.getConnection();
		String uniqueEmailQuery = "SELECT COUNT(*) FROM " + TechnicalResourceProvider.TABLE_USER +
		" WHERE LOWER(email) = LOWER(?) AND company_abbv_name = ? AND user_id != ?";
		preparedStmt = connection.prepareStatement(uniqueEmailQuery);
		preparedStmt.setString(1, newEmail);
		preparedStmt.setString(2, companyInContext);
		preparedStmt.setInt(3, userId);
		resultSet = preparedStmt.executeQuery();
		if (resultSet.next()) {
		count = resultSet.getInt(1);
		uniqueEmail = count == 0;
		}
		} 
		catch (Exception e) 
		{
		LOG.error("LOGERR: Error in executing the query.", e);
		throw new GTPException("Exception Caught in GTPException()", e);
		}
		finally 
		{
		Utils.closeResources(connection, preparedStmt, resultSet);
		}
		return uniqueEmail;
	}
	
	/**
	 * This function checks if the account number is valid against the Clearing code format
	 *
	 * @param clearingCode The clearing Code.
	 * @param clearingCodeType The clearing Code Type
	 * @param account The account number
	 * @param branchCode The branch Code
	 * @param ccy The remittance currency
	 * @param country The bank's country
	 * @return true if account is in Clearing code format
	 * @throws GTPException
	 */
	public static boolean clearingCodeValidation(String clearingCode, String clearingCodeType,
			String account, String branchCode, String ccy, String country) throws GTPException
	{
		if ((!StringUtils.isEmpty(clearingCodeType)) && (!StringUtils.isEmpty(account)))
		{
			ParameterKey pKeyReport = new ParameterKey();
			pKeyReport.setBrch_code(branchCode);
			pKeyReport.setParm_id(Parameters.CLEARING_CODE);
			pKeyReport.addKey(ParameterKey.PARAMETER_KEY_4, clearingCodeType);
			pKeyReport.addKey(ParameterKey.PARAMETER_KEY_1, country);
			pKeyReport.addKey(ParameterKey.PARAMETER_KEY_2, ccy);
			List<ParameterData> result = ParameterData.retrieveAllParameterSet(pKeyReport);
			if (result.isEmpty())
			{
				return false;
			}
			String mandatoryIndicator, regExp;
			// for (Iterator iteReports = result.iterator(); iteReports.hasNext();) {
			ParameterData reportParamData = result.get(0);
			mandatoryIndicator = reportParamData.getData(ParameterData.PARAMETER_DATA_2);
			// Special case: United Kingdom/GBP/SC -- Mandatory clearing code validation if account
			// number is not IBAN
			if ("SC".equals(clearingCodeType) && !Utils.isIBAN(account, branchCode, "GB", "GBP"))
			{
				mandatoryIndicator = BusinessCodes.N034_YES;
			}
			String clearingCodeValue = "";
			if (BusinessCodes.N034_YES.equals(mandatoryIndicator))
			{
				if (!StringUtils.isEmpty(clearingCode) && clearingCode.startsWith(clearingCodeType))
				{
					clearingCodeValue = clearingCode
							.substring(clearingCodeType.length(), clearingCode.length());
					regExp = reportParamData.getData(ParameterData.PARAMETER_DATA_4);
					Pattern p = Pattern.compile(regExp);
					Matcher m = p.matcher(clearingCodeValue);
					if (!m.matches())
					{
						return false;
					}
				}
				else
				{
					return false;
				}
			}
			else if (BusinessCodes.N034_NO.equals(mandatoryIndicator))
			{
				if (!StringUtils.isEmpty(clearingCode))
				{
					if (clearingCode.startsWith(clearingCodeType))
					{
						clearingCodeValue = clearingCode
								.substring(clearingCodeType.length(), clearingCode.length());
						regExp = reportParamData.getData(ParameterData.PARAMETER_DATA_4);
						Pattern p = Pattern.compile(regExp);
						Matcher m = p.matcher(clearingCodeValue);
						if (!m.matches())
						{
							return false;
						}
					}
					else
					{
						return false;
					}
				}
			}
			else
			{
				if (!StringUtils.isEmpty(clearingCode))
				{
					return false;
				}
			}
		}
		else if (StringUtils.isEmpty(clearingCodeType))
		{
			ParameterKey pKeyReport = new ParameterKey();
			pKeyReport.setBrch_code(branchCode);
			pKeyReport.setParm_id(Parameters.CLEARING_CODE);
			pKeyReport.addKey(ParameterKey.PARAMETER_KEY_1, country);
			pKeyReport.addKey(ParameterKey.PARAMETER_KEY_2, ccy);
			List<ParameterData> result = ParameterData.retrieveAllParameterSet(pKeyReport);
			for (ParameterData parameterData : result)
			{
				if (parameterData.getData(ParameterData.PARAMETER_DATA_2).equals(BusinessCodes.N034_YES))
				{
					// The clearing code description is mandatory
					return false;
				}
			}
		}
		return true;
	}

	/**
	 * Close a Map of Prepared Statements, and make them eligible for garbage collection
	 *
	 * @param psMap
	 */
	public static void closePreparedStatementsMap(Map<String, PreparedStatement> psMap)
	{
		if (psMap != null) 
		{
			Iterator entries = psMap.entrySet().iterator();
			while (entries.hasNext())
			{
				try
				{
					Entry thisEntry = (Entry) entries.next();
					PreparedStatement psmt = (PreparedStatement) thisEntry.getValue(); // NOPMD
					if (psmt != null) 
					{
						psmt.close();
					}
				}
				catch (SQLException e)
				{
					LOG.warn("Error while closing Prepared Statement", e);
					new GTPException("Error while closing Prepared Statement", e);
				}
			}
		}
	}

	/**
	 * The method to close commonly used database objects.
	 *
	 * @param connection
	 */
	public static void closeResources(Connection connection)
	{
		try
		{
			PoolBrokerService.releaseConnection(connection);
		}
		catch (Exception exc)
		{
			LOG.warn("Error in releasing the connection", exc);
		}
	}

	/**
	 * The method to close commonly used database objects.
	 *
	 * @param connection
	 * @param statement
	 */
	public static void closeResources(Connection connection, Statement statement)
	{
		try
		{
			if (statement != null)
			{
				statement.close();
			}
		}
		catch (Exception exc)
		{
			LOG.warn("Error in closing statement", exc);
		}
		try
		{
			PoolBrokerService.releaseConnection(connection);
		}
		catch (Exception exc)
		{
			LOG.warn("Error in releasing the connection", exc);
		}
	}

	/**
	 * The method to close commonly used database objects.
	 *
	 * @param connection
	 * @param statement
	 * @param resultSet
	 */
	public static void closeResources(Connection connection, Statement statement, ResultSet resultSet)
	{
		try
		{
			if (resultSet != null)
			{
				resultSet.close();
			}
		}
		catch (Exception exc)
		{
			LOG.warn("Error in closing result set", exc);
		}
		try
		{
			if (statement != null)
			{
				statement.close();
			}
		}
		catch (Exception exc)
		{
			LOG.warn("Error in closing statement", exc);
		}
		try
		{
			if (connection != null)
			{
				PoolBrokerService.releaseConnection(connection);

			}
		}
		catch (Exception exc)
		{
			LOG.warn("Error in releasing the connection", exc);
		}
	}

	/**
	 * @param resultSet
	 */
	public static void closeResources(ResultSet resultSet)
	{
		try
		{
			if (resultSet != null)
			{
				resultSet.close();
			}
		}
		catch (Exception exc)
		{
			LOG.warn("Error in closing result set", exc);
		}
	}

	/**
	 * This method is used to close commonly used connection/resource objects only.
	 * 
	 * @param inputStream
	 */
	public static void closeResources(InputStream inputStream)
	{

		try
		{
			if (inputStream != null)
			{
				inputStream.close();
			}
		}
		catch (IOException ioException)
		{
			LOG.warn("Error in closing File Input Stream.", ioException);
		}
	}

	/**
	 * This method is used to close commonly used connection/resource objects only.
	 * 
	 * @param ouputStream
	 */
	public static void closeResources(OutputStream ouputStream)
	{
		try
		{
			if (ouputStream != null)
			{
				ouputStream.close();
			}
		}
		catch (IOException ioException)
		{
			LOG.warn("Error in closing Output Stream.", ioException);
		}
	}

	/**
	 * This method is used to close commonly used connection/resource objects only.
	 * 
	 * @param writer
	 */
	public static void closeResources(Writer writer)
	{
		try
		{
			if (writer != null)
			{
				writer.close();
			}
		}
		catch (IOException ioException)
		{
			LOG.warn("Error in closing writer.", ioException);
		}
	}

	public static String companyTypeBusinessCode(String companyType)
	{
		/*
		 * if (companyType != null) { if (TechnicalResourceProvider.CUSTOMER_TYPE_CORPORATE
		 * .equals(companyType)) return BusinessCodesResourceProvider.N010_CUSTOMER; else if
		 * (TechnicalResourceProvider.CUSTOMER_TYPE_RETAIL .equals(companyType)) return
		 * BusinessCodesResourceProvider.N010_CONTRACT; }
		 */
		return BusinessCodes.N010_CUSTOMER;
	}

	/**
	 * Helper method to prepare comma separated inner query values
	 *
	 * @param List List of values (same data type)
	 * @return String
	 * @throws GTPException
	 */
	public static String convertToInnerQueryValues(List values) throws GTPException
	{
		StringBuilder innerQueryValues = new StringBuilder();
		int index = 0;
		for (Object value : values)
		{
			if (index == 0)
			{
				if (value instanceof Integer)
				{
					innerQueryValues.append(value);
				}
				else if (value instanceof String)
				{
					innerQueryValues.append("'").append(value).append("'");
				}
				else
				{
					throw new GTPException(
							"Error at Utils.convertToInnerQueryValues(). Date Type not Handled: "
									+ value.getClass());
				}
			}
			else
			{
				if (value instanceof Integer)
				{
					innerQueryValues.append(",").append(value);
				}
				else if (value instanceof String)
				{
					innerQueryValues.append(",").append("'").append(value).append("'");
				}
				else
				{
					throw new GTPException(
							"Error at Utils.convertToInnerQueryValues(). Date Type not Handled: "
									+ value.getClass());
				}
			}
			index++;
		}
		return innerQueryValues.toString();
	}

	public static void createAndSetXmlTagValueFromXPath(Document document, String xpathString,
			Element elt) throws TransformerException
	{
		Node node = XPathAPI.selectSingleNode(document, xpathString);
		if (node != null)
		{
			setXmlTagValueFromXPath(document, xpathString, elt);
		}
		else
		{
			// Node doesn't exist, lets try the parent
			String xpath = xpathString.substring(0, xpathString.lastIndexOf('/'));
			node = XPathAPI.selectSingleNode(document, xpath);
			String nodeName = xpathString.substring(xpathString.lastIndexOf('/') + 1);
			Element elt2 = document.createElement(nodeName);
			if (node != null)
			{
				elt2.appendChild(elt);
				node.appendChild(elt2);
			}
			else
			{
				elt2.appendChild(elt);
				createAndSetXmlTagValueFromXPath(document, xpath, elt2);
			}
		}
	}

	/**
	 * Sets a specific tag value in a XML document based on a Xpath expression If the XML node is not
	 * present, it is created
	 *
	 * @param document
	 * @param xpathString
	 * @param value
	 * @return
	 * @throws TransformerException
	 * @throws Exception
	 */
	public static void createAndSetXmlTagValueFromXPath(Document document, String xpathString,
			String value) throws TransformerException
	{
		Node node = XPathAPI.selectSingleNode(document, xpathString);
		if (node != null)
		{
			setXmlTagValueFromXPath(document, xpathString, value);
		}
		else
		{
			// Node doesn't exist, lets try the parent
			String xpath = xpathString.substring(0, xpathString.lastIndexOf('/'));
			node = XPathAPI.selectSingleNode(document, xpath);
			String nodeName = xpathString.substring(xpathString.lastIndexOf('/') + 1);
			Element elt = document.createElement(nodeName);
			if (node != null)
			{
				elt.setTextContent(value);
				node.appendChild(elt);
			}
			else
			{
				elt.setTextContent(value);
				createAndSetXmlTagValueFromXPath(document, xpath, elt);
			}
		}
	}
	
	public static byte[] getBLOBData(ResultSet rset, ByteArrayOutputStream output, DBAdapter dbAdapter, String databaseAdaptor,
			byte[] bdata) throws SQLException, IOException {
		if ("DBPostgreSQL".contentEquals(databaseAdaptor)) {
			dbAdapter.retrieveBLOB(output, rset, LAYOUT_JSON);
			bdata = output.toByteArray();
		} else {
			Blob blobField = rset.getBlob(LAYOUT_JSON);
			if (blobField != null) {
				bdata = rset.getBlob(LAYOUT_JSON).getBytes(1, (int) rset.getBlob(LAYOUT_JSON).length());
			}
		}
		return bdata;
	}

	/**
	 * Create a string standing for the list of available options for a specific code.
	 *
	 * @param code
	 * @return A string standing for the list of available options
	 */
	public static String createListOfSelectOptions(String language, String codeId)
	{
		ElementContainer result = new ElementContainer();
		Option option = new Option();
		result.addElement(option);
		List values = BusinessCodesResourceProvider.getValues(codeId);
		Iterator valuesIterator = values.iterator();
		while (valuesIterator.hasNext())
		{
			String codeValue = valuesIterator.next().toString();
			option = new Option();
			option.setValue(codeValue);
			option.addElement(Localization.getDecode(language, codeId, codeValue));
			result.addElement(option);
		}
		return result.toString();
	}

	/**
	 * Return the input string minus the XML header if exists
	 *
	 * @refer TechnicalResourceProvider.XML_HEADER
	 * @param xmlString
	 * @return
	 */
	public static String cutXMLHeader(String xmlString)
	{
		if (xmlString.indexOf(TechnicalResourceProvider.XML_HEADER) != -1)
		{
			return xmlString.substring(
					xmlString.indexOf(TechnicalResourceProvider.XML_HEADER)
							+ TechnicalResourceProvider.XML_HEADER_LENGHT);
		}
		return xmlString;
	}

	public static String decryptApplicantReference(String applicantReference)
	{
		String decryptApplicantReference = null;
		try
		{
			decryptApplicantReference = Crypto.decrypt(applicantReference);
		}
		catch (GTPException e)
		{
			if (LOG.isDebugEnabled())
			{
				LOG.debug("Exception while decryptApplicantReference", e);
			}
			decryptApplicantReference = applicantReference;
		}
		return decryptApplicantReference;
	}

	public static void deleteCustomerBalances(String reference) throws GTPException
	{
		// TODO GTP_ACCOUNT_STATEMENT_TNX(TABLE_ACCOUNT_STATEMENT_TNX) is available as part of the Data
		// Model. Should be Reviewed
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rset = null;
		StringBuilder query = new StringBuilder();
		try
		{
			// Get a connection
			con = PoolBrokerService.getConnection();
			query.setLength(0);
			query.append("DELETE FROM ");
			query.append(TechnicalResourceProvider.TABLE_ACCOUNT_BALANCE);
			query.append(" WHERE STATEMENT_ID IN ");
			query.append("(" + STATEMENT_ID_EXISTS + ")");
			pstmt = con.prepareStatement(query.toString());
			pstmt.setString(1, reference);
			pstmt.executeUpdate();
			pstmt.close();
			query.setLength(0);
			query.append("DELETE FROM ");
			query.append(TechnicalResourceProvider.TABLE_ACCOUNT_STATEMENT_LINE);
			query.append(" WHERE STATEMENT_ID IN ");
			query.append("(" + STATEMENT_ID_EXISTS + ")");
			pstmt = con.prepareStatement(query.toString());
			pstmt.setString(1, reference);
			pstmt.executeUpdate();
			pstmt.close();
			query.setLength(0);
			query.append(DELETE_ACCOUNT_STATEMENT);
			pstmt = con.prepareStatement(query.toString());
			pstmt.setString(1, reference);
			pstmt.executeUpdate();
		}
		catch (Exception e)
		{
			throw new GTPException(null,
					"Problem in deleting customer statements and balances: " + query.toString(), e);
		}
		finally
		{
			Utils.closeResources(con, pstmt, rset);
		}
	}

	public static void disableCustomerAccounts(String reference) throws GTPException
	{
		PreparedStatement stmt = null;
		Connection con = null;
		try
		{
			con = PoolBrokerService.getConnection();
			StringBuilder query = new StringBuilder();
			query.append(DISABLE_CUSTOMER_ACCOUNT_BY_REFERENCE);
			stmt = con.prepareStatement(query.toString());
			stmt.setString(1, BusinessCodes.N034_NO);
			stmt.setString(2, reference);
			stmt.executeUpdate();
		}
		catch (Exception e)
		{
			throw new GTPException(
					"Exception while updating account status for the company reference : " + reference,
					e);
		}
		finally
		{
			Utils.closeResources(con, stmt);
		}
	}

	// Check the existence of a master product in the database
	public static boolean doesMasterProductExist(String productCode, String refId) throws GTPException
	{
		MasterProduct masterProduct = ProductFactory.newMasterProduct(productCode);
		masterProduct.retrieveFromMaster(refId);
		return refId.equals(masterProduct.getRef_id().getValue());
	}

	/**
	 * Returns basically sanitised {@link String} for <b>Stored Cross-Site-Scripting(SXSS)</b> attack.
	 * <br/>
	 * Usage: This method is preferred to use if-and-only-if the return {@link String} is expected to
	 * contain special-characters and rendered to UI.
	 * 
	 * @param inputToSanitse
	 * @return {@link String}
	 */
	public static String encodeHTMLForSXSS(String inputToSanitse)
	{
		String sanitisedStringForHTML = inputToSanitse;
		if (StringUtils.isNotBlank(inputToSanitse) && inputToSanitse.contains("<"))
		{
			sanitisedStringForHTML = SecurityUtils.encodeHTML(inputToSanitse);
		}
		return sanitisedStringForHTML;
	}

	public static void expireList(RunData data)
	{
		// May not expire this page
		if (!"-1".equals(Turbine.getConfiguration().getString("http.response.lists.expire", "-1")))
		{
			data.getResponse()
					.addDateHeader(
							"Expires",
								new java.util.Date().getTime()
										+ Turbine.getConfiguration()
												.getInt("http.response.lists.expire", -1));
		}
	}

	/**
	 * Extracts the valid country code from the country text, which nothing but city text followed by a
	 * space and then two letter country code.
	 *
	 * @param cityCountryText the full country text
	 * @return String a valid country code if it presents, otherwise a blank string
	 */
	public static String extractCountryCode(String cityCountryText)
	{
		if (StringUtils.isEmpty(cityCountryText))
		{
			return "";
		}
		String[] arr = cityCountryText.split(" ");
		if ((arr[arr.length - 1].length() == 2) && isValidCountryCode(arr[arr.length - 1]))
		{
			return arr[arr.length - 1];
		}
		return "";
	}

	/**
	 * Loops through the Xpath and retrieves a list of tag value in a XML document based on a Xpath
	 * expression
	 *
	 * @param xmlString
	 * @param xmlTagName
	 * @returnList
	 * @throws Exception
	 */
	public static List<String> extractListofXmlTagValueFromXPath(Node document, String xpathString)
			throws GTPException
	{
		List values = new ArrayList();
		try
		{
			// create an XPathFactory
			XPathFactory xFactory = XPathFactory.newInstance();
			LOG.info("Created XPathFactory");
			if (xFactory != null)
			{
				// create an XPath object
				XPath xpath = xFactory.newXPath();
				LOG.info("Created XPath");
				XPathExpression expr = null;
				// compile the XPath expression
				if (StringUtils.isNotEmpty(xpathString))
				{
					expr = xpath.compile(xpathString);
					LOG.info("Compiled : " + xpathString);
					// run the query and get a nodeset
					Object result = expr.evaluate(document, XPathConstants.NODESET);
					// cast the result to a DOM NodeList
					NodeList nodes = (NodeList) result;
					LOG.info("Fetched node list");
					if (nodes != null)
					{
						for (int i = 0; i < nodes.getLength(); i++)
						{
							values.add(nodes.item(i).getNodeValue());
						}
						LOG.info("Extracted node values");
					}
				}
			}
			return values;
		}
		catch (XPathExpressionException e)
		{
			throw new GTPException("can't extract value for " + xpathString, e);
		}
		catch (Exception e)
		{
			throw new GTPException("error extracting value " + xpathString, e);
		}
	}

	/**
	 * Loops through the Xpath and returns the no.of occurrences of an XML path in a XML based on a Xpath
	 * expression
	 *
	 * @param xmlString
	 * @param xmlTagName
	 * @returnList
	 * @throws Exception
	 */
	public static int extractXmlTagCountFromXPath(Node document, String xpathString) throws GTPException
	{
		try
		{
			// create an XPathFactory
			XPathFactory xFactory = XPathFactory.newInstance();
			// create an XPath object
			XPath xpath = xFactory.newXPath();
			XPathExpression expr = null;
			// compile the XPath expression
			expr = xpath.compile(xpathString);
			// run the query and get a nodeset
			Number result = (Number) expr.evaluate(document, XPathConstants.NUMBER);
			return result.intValue();
		}
		catch (XPathExpressionException e)
		{
			throw new GTPException("can't extract value for " + xpathString, e);
		}
	}

	/**
	 * Extracts a specific tag value in a XML document
	 *
	 * @param xmlString
	 * @param xmlTagName
	 * @return
	 */
	public static String extractXmlTagValue(String xmlString, String xmlTagName)
	{
		String startXmlTagName = "<" + xmlTagName + ">";
		String endXmlTagName = "</" + xmlTagName + ">";
		int startIndex = xmlString.indexOf(startXmlTagName);
		int endIndex = xmlString.indexOf(endXmlTagName);
		if ((startIndex == -1) || (endIndex == -1))
		{
			return "";
		}
		String tagValue = xmlString.substring(startIndex + startXmlTagName.length(), endIndex);
		return tagValue;
	}

	public static String replaceXmlTagValue(String xmlString, String xmlTagName, String content)
	{
		String startXmlTagName = "<" + xmlTagName + ">";
		String endXmlTagName = "</" + xmlTagName + ">";
		int startIndex = xmlString.indexOf(startXmlTagName);
		int endIndex = xmlString.indexOf(endXmlTagName);
		if ((startIndex == -1) || (endIndex == -1))
		{
			return "";
		}

		return (xmlString
				.replace(xmlString.substring(startIndex + startXmlTagName.length(), endIndex), content));
	}
	
	public static String replaceXmlStartTag(String xmlString, String xmlTagName, String xmlNewTag)
    {
        String startXmlTagName = "<" + xmlTagName + ">";
        int startIndex = xmlString.indexOf(startXmlTagName);
        if (startIndex == -1)
        {
            return xmlString;
        }
        return (xmlString
                .replace(xmlString.substring(startIndex, startIndex + startXmlTagName.length()), xmlNewTag));
    }

	/**
	 * Extracts a specific tag value in a XML document based on a Xpath expression
	 *
	 * @param xmlString
	 * @param xmlTagName
	 * @return
	 * @throws Exception
	 */
	public static String extractXmlTagValueFromXPath(Node node, String xpathString) throws GTPException
	{
		try
		{
			String tagValue = XPathAPI.eval(node, xpathString).toString();
			return tagValue;
		}
		catch (TransformerException te)
		{
			throw new GTPException("can't extract value for " + xpathString, te);
		}
	}

	/**
	 * @deprecated use filterCriteriaBind and filterCriteriaBindVariable as a replacement
	 *             filterCriteriaBind and filterCriteriaBindVariable make use of bind variable in place
	 *             of string concatenation
	 */
	@Deprecated
	public static void filterCriteria(List<SearchCriteria> searchCriteriaList, StringBuilder query)
	{
		boolean bFirst = true;
		for (SearchCriteria searchCriteria : searchCriteriaList)
		{
			if (SearchCriteria.LOGICAL_OPERATOR_OR == searchCriteria.getLogicalOperator())
			{
				query.append(" or ");
			}
			else
			{
				query.append(" and ");
			}
			if (bFirst)
			{
				query.append(" ( ");
				bFirst = false;
			}
			query.append(searchCriteria.getColumnName());
			if (searchCriteria.getOperator().equals(SearchCriteria.OPERATOR_ISNULL))
			{
				query.append(" IS NULL ");
			}
			else
			{
				if (searchCriteria.getOperator().equals(SearchCriteria.OPERATOR_LIKE))
				{
					query.append(" like '");
				}
				else if (searchCriteria.getOperator().equals(SearchCriteria.OPERATOR_IN))
				{
					query.append(" in ");
				}
				else
				{
					query.append("=");
				}
				if (searchCriteria.getColumnDataType().equals(SearchCriteria.DATA_TYPE_NUMBER))
				{
					query.append(searchCriteria.getValue());
				}
				else
				{
					if (searchCriteria.getOperator().equals(SearchCriteria.OPERATOR_EQUAL))
					{
						query.append("'");
						query.append(ConvertTools.prepareStringForQuery(searchCriteria.getValue()));
					}
					else if (searchCriteria.getOperator().equals(SearchCriteria.OPERATOR_IN))
					{
						query.append(searchCriteria.getValue());
					}
					else
					{
						query.append(
								ConvertTools.prepareStringForQuery(
										searchCriteria.getValue().replace('*', '%')));
					}
					if (!searchCriteria.getOperator().equals(SearchCriteria.OPERATOR_IN))
					{
						query.append("'");
					}
				}
			}
		}
		if (!bFirst)
		{
			// add bracket only if any elements present
			query.append(" ) ");
		}
	}

	public static void filterCriteriaBind(List<SearchCriteria> searchCriteriaList, StringBuilder query)
	{
		boolean bFirst = true;
		for (SearchCriteria searchCriteria : searchCriteriaList)
		{
			if (SearchCriteria.LOGICAL_OPERATOR_OR == searchCriteria.getLogicalOperator())
			{
				query.append(" or ");
			}
			else
			{
				query.append(" and ");
			}
			if (bFirst)
			{
				query.append(" ( ");
				bFirst = false;
			}
			query.append(searchCriteria.getColumnName());
			if (searchCriteria.getOperator().equals(SearchCriteria.OPERATOR_ISNULL))
			{
				query.append(" IS NULL ");
			}
			else
			{
				if (searchCriteria.getOperator().equals(SearchCriteria.OPERATOR_LIKE))
				{
					query.append(" like ");
				}
				else if (searchCriteria.getOperator().equals(SearchCriteria.OPERATOR_IN))
				{
					query.append(" in ");
				}
				else if (searchCriteria.getOperator().equals(SearchCriteria.OPERATOR_NOT_EQUAL))
				{
					query.append("!=");
				}
				else if (searchCriteria.getOperator().equals(SearchCriteria.OPERATOR_EQUAL))
				{
					query.append("=");
				}
				else if (searchCriteria.getOperator().equals(SearchCriteria.OPERATOR_LESSTHAN_EQ))
				{
					query.append(" <= ");
				}
				else if (searchCriteria.getOperator().equals(SearchCriteria.OPERATOR_GREATERTHAN_EQ))
				{
					query.append(" >= ");
				}
				if (searchCriteria.getColumnDataType().equals(SearchCriteria.DATA_TYPE_NUMBER))
				{
					query.append(" ? ");
				}
				else
				{
					if (searchCriteria.getOperator().equals(SearchCriteria.OPERATOR_EQUAL))
					{
						query.append(" ? ");
					}
					else if (searchCriteria.getOperator().equals(SearchCriteria.OPERATOR_IN))
					{
						String inclause = Utils
								.preparePlaceHolders(searchCriteria.getListValue().size());
						query.append(" (");
						query.append(inclause);
						query.append(" )");
					}
					else
					{
						// tosupport like *
						// query.append(ConvertTools.prepareStringForQuery(searchCriteria.getValue() *
						// .replace('*', '%')));
						query.append(" ? ");
					}
					/*
						 * if (!searchCriteria.getOperator().equals(SearchCriteria.OPERATOR_IN)) {
						 * query.append("'"); }
						 */
				}
			}
		}
		if (!bFirst)
		{
			// add bracket only if any elements present
			query.append(" ) ");
		}
	}

	public static void filterCriteriaBindVariable(List<SearchCriteria> searchCriteriaList, List pstmtMap)
			throws NumberFormatException, SQLException
	{
		for (SearchCriteria searchCriteria : searchCriteriaList)
		{
			if (searchCriteria.getOperator().equals(SearchCriteria.OPERATOR_ISNULL))
			{
				// nothing to bind
			}
			else
			{
				if (searchCriteria.getColumnDataType().equals(SearchCriteria.DATA_TYPE_NUMBER))
				{
					pstmtMap.add(Integer.parseInt(searchCriteria.getValue()));
				}
				else if (searchCriteria.getColumnDataType().equals(SearchCriteria.DATA_TYPE_DATE))
				{
					pstmtMap.add(searchCriteria.getDateValue());
				}
				else
				{
					if (searchCriteria.getOperator().equals(SearchCriteria.OPERATOR_EQUAL))
					{
						pstmtMap.add(searchCriteria.getValue());
					}
					else if (searchCriteria.getOperator().equals(SearchCriteria.OPERATOR_IN))
					{
						// query.append(searchCriteria.getValue()); query.append(" ? ");//todo count the
						// number of values and put that many number of ?
						for (String value : searchCriteria.getListValue())
						{
							pstmtMap.add(value);
						}
					}
					else
					{
						// tosupport like *
						// query.append(ConvertTools.prepareStringForQuery(searchCriteria.getValue() *
						// .replace('*', '%'))); query.append(" ? ");
						String value = searchCriteria.getValue();
						pstmtMap.add(value.replace('*', '%'));
					}
					/*
						 * if (!searchCriteria.getOperator().equals(SearchCriteria.OPERATOR_IN)) {
						 * query.append("'"); }
						 */
				}
			}
		}
	}

	/*
	 * The function to use bind the vlaues to preparestatemtn usering criteria
	 */
	public static Integer filterCriteriaBindVariable(List<SearchCriteria> searchCriteriaList,
			PreparedStatement stmt, Integer indexValue) throws NumberFormatException, SQLException
	{
		int index = indexValue;
		for (SearchCriteria searchCriteria : searchCriteriaList)
		{
			if (searchCriteria.getOperator().equals(SearchCriteria.OPERATOR_ISNULL))
			{
				// nothing to bind
			}
			else
			{
				if (searchCriteria.getColumnDataType().equals(SearchCriteria.DATA_TYPE_NUMBER))
				{
					stmt.setInt(index++, Integer.parseInt(searchCriteria.getValue()));
				}
				else if (searchCriteria.getColumnDataType().equals(SearchCriteria.DATA_TYPE_DATE))
				{
					stmt.setTimestamp(index++, searchCriteria.getDateValue());
				}
				else
				{
					if (searchCriteria.getOperator().equals(SearchCriteria.OPERATOR_EQUAL))
					{
						stmt.setString(index++, searchCriteria.getValue());
					}
					else if (searchCriteria.getOperator().equals(SearchCriteria.OPERATOR_IN))
					{
						// query.append(searchCriteria.getValue()); query.append(" ? ");//todo count the
						// number of values and put that many number of ?
						for (String value : searchCriteria.getListValue())
						{
							stmt.setString(index++, value);
						}
					}
					else
					{
						// tosupport like *
						// query.append(ConvertTools.prepareStringForQuery(searchCriteria.getValue() *
						// .replace('*', '%'))); query.append(" ? ");
						String value = searchCriteria.getValue();
						stmt.setString(index++, value.replace('*', '%'));
					}
					/*
						 * if (!searchCriteria.getOperator().equals(SearchCriteria.OPERATOR_IN)) {
						 * query.append("'"); }
						 */
				}
			}
		}
		return index;
	}

	/**
	 * Format amendment number to 3 digit
	 *
	 * @param String amdNo
	 * @return formatted 3 digit amendment number
	 */
	public static String formatAmdNo(String amdNo)
	{
		String formattedAmdNo = "";
		if (StringUtils.isNotEmpty(amdNo) && !("null".equals(amdNo)))
		{
			java.text.DecimalFormat formatter = new java.text.DecimalFormat("000");
			formattedAmdNo = formatter.format(new Integer(amdNo));
		}
		return formattedAmdNo;
	}

	/**
	 * Format an IBAN account number to RIB
	 *
	 * @param iban_act_no
	 * @return
	 */
	public static String formatIBAN2RIB(String iban_act_no)
	{
		StringBuilder result = new StringBuilder();
		if (iban_act_no.length() > 4)
		{
			ConvertTools.normalizeXML(
					result.append(
							iban_act_no
									.substring(4, iban_act_no.length() > 9 ? 9 : iban_act_no.length())));
		}
		if (iban_act_no.length() > 9)
		{
			result.append("&nbsp;");
			ConvertTools.normalizeXML(
					result.append(
							iban_act_no.substring(
									9,
										iban_act_no.length() > 14 ? 14 : iban_act_no.length())));
		}
		if (iban_act_no.length() > 14)
		{
			result.append("&nbsp;");
			ConvertTools.normalizeXML(
					result.append(
							iban_act_no.substring(
									14,
										iban_act_no.length() > 25 ? 25 : iban_act_no.length())));
		}
		if (iban_act_no.length() > 25)
		{
			result.append("&nbsp;");
			ConvertTools.normalizeXML(
					result.append(
							iban_act_no.substring(
									25,
										iban_act_no.length() > 27 ? 27 : iban_act_no.length())));
		}
		return result.toString();
	}

	/**
	 * Get Account from IBAN (null if not possible)
	 *
	 * @param iban_act_no
	 * @return
	 */
	public static String getAccountFromIBAN(String iban_act_no)
	{
		if (iban_act_no.length() >= 25)
		{
			return iban_act_no.substring(14, 25);
		}
		return null;
	}

	/**
	 * Get the account information for an existing account
	 *
	 * @param custRefNo
	 * @param accountNo
	 * @return String array
	 * @throws Exception
	 */
	public static Integer getAccountIdForCustomer(String accountNo, int customerId) throws GTPException
	{
		Connection connection = null;
		PreparedStatement statement = null;
		ResultSet resultSet = null;
		Integer result = null;
		int count = 0;
		try
		{
			connection = PoolBrokerService.getConnection();
			StringBuilder query = new StringBuilder();
			query.append(ACCOUNT_FOR_CUSTOMER);
			statement = connection.prepareStatement(query.toString());
			statement.setString(1, accountNo);
			statement.setInt(2, customerId);
			resultSet = statement.executeQuery();
			while (resultSet.next())
			{
				result = resultSet.getInt(1);
				count++;
			}
			if (count > 1)
			{
				String errorMsg = "Found more than one time the account ("
						+ accountNo
							+ ") linked to customer with id: "
							+ customerId;
				LOG.error(errorMsg);
				throw new GTPException(errorMsg);
			}
		}
		catch (Exception e)
		{
			LOG.error(
					"Error while getting the account if for account number ("
							+ accountNo
								+ ") and customer id: "
								+ accountNo,
						e);
			throw new GTPException(e);
		}
		finally
		{
			Utils.closeResources(connection, statement, resultSet);
		}
		return result;
	}

	/**
	 * Get the account information for an existing account
	 *
	 * @param custRefNo
	 * @param accountNo
	 * @return String array
	 * @throws Exception
	 */
	public static String[] getAccountInfo(String CustRefNo, String accountNo) throws GTPException
	{
		Connection connection = null;
		PreparedStatement statement = null;
		ResultSet resultSet = null;
		String[] result = new String[2];
		try
		{
			connection = PoolBrokerService.getConnection();
			StringBuilder query = new StringBuilder();
			query.append(ACCOUNT_EXISTS);
			statement = connection.prepareStatement(query.toString());
			statement.setString(1, CustRefNo);
			statement.setString(2, accountNo);
			resultSet = statement.executeQuery();
			// TODO What to do when there's more than one link here?
			while (resultSet.next())
			{
				result[0] = String.valueOf(resultSet.getInt(1));
				result[1] = String.valueOf(resultSet.getInt(2));
			}
		}
		catch (Exception e)
		{
			LOG.error("error on get Account info CustRefNo " + CustRefNo + " accountNo " + accountNo, e);
			throw new GTPException("Error in getAccountInfo", e);
		}
		finally
		{
			Utils.closeResources(connection, statement, resultSet);
		}
		return result;
	}

	/**
	 * Get account description for the specific account
	 *
	 * @param acctId
	 * @return
	 * @throws GTPException
	 */
	public static String getAcctDescription(String acctNo) throws GTPException
	{
		Connection connection = null;
		PreparedStatement stmt = null;
		ResultSet resultSet = null;
		StringBuilder query = new StringBuilder();
		String description = "";
		query.append("select description from gtp_account where trim(account_no) = trim(?) ");
		try
		{
			connection = PoolBrokerService.getConnection();
			stmt = connection.prepareStatement(query.toString());
			stmt.setString(1, acctNo);
			resultSet = stmt.executeQuery();
			if (resultSet.next())
			{
				description = resultSet.getString(1);
			}
			resultSet.close();
			stmt.close();
			// prevent closing twice
			stmt = null;
		}
		catch (Exception e)
		{
			throw new GTPException("Error while retrieving account Description for account: " + acctNo,
					e);
		}
		finally
		{
			Utils.closeResources(connection, stmt, resultSet);
		}
		return description;
	}

	/**
	 * Get option from the parameter data
	 *
	 * @param Product Code
	 * @param Sub Product Code
	 * @param Tnx Type Code
	 * @throws GTPException
	 */
	public static String getActionRequiredOption(String prodCode, String subProdCode, String tnxTypeCode,
			String prodStatCode) throws GTPException
	{
		String option = BindingCodesResourceProvider.OPTION_SUMMARY;
		ParameterKey pkey = new ParameterKey();
		pkey.setParm_id(Parameters.REPORTING_OPTION);
		pkey.setCompany_id(ParameterKey.KEY_WILDCARD);
		pkey.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
		pkey.addKey(ParameterKey.PARAMETER_KEY_1, prodCode);
		pkey.addKey(
				ParameterKey.PARAMETER_KEY_2,
					subProdCode != null ? subProdCode : BusinessCodes.N047_WILDCARD);
		pkey.addKey(ParameterKey.PARAMETER_KEY_3, tnxTypeCode);
		pkey.addKey(ParameterKey.PARAMETER_KEY_4, prodStatCode);
		ParameterData pData = new ParameterData(pkey);
		if (pData.match)
		{
			option = pData.getData(ParameterData.PARAMETER_DATA_2);
		}
		return option;
	}
	
	/**
	 * Returns the address type which is fetched from DB.
	 *
	 * IMPORTANT: Based on Wild_card_ind logic, config's results will be as follows
	 * 		- PRODUCT CONFIG -> SWIFT_BANK_CONFIG's -> COMMON_CONFIG
	 * 		- EX: 
	 * 			KEY_1 = LC => KEY_1 = *, KEY_3 = 'SWIFT_BANK', => KEY_1 = 'LC'  
	 *
	 * @param address_type_result
	 * @param productCode
	 * @param sub_product_code
	 * @return
	 */
	public static String getAddressType(List<ParameterData> address_type_result, String productCode,
			String sub_product_code) 
	{
		String address_type = "";
		int i = 0;
		String SWIFT_BANK = "swiftBank";
		boolean isProductOrSubProdConfigFound = false;
		address_type = address_type_result.get(i).getData(ParameterData.PARAMETER_DATA_1);
		// KEY_1 = LC => KEY_1 = *, KEY_3 = 'SWIFT_BANK', => KEY_1 = 'LC'  
		for (ParameterData paramData : address_type_result)
		{
			
			if (paramData.getKeys()
					.getKey(ParameterKey.PARAMETER_KEY_3)
					.equalsIgnoreCase(SWIFT_BANK)) {
				i++;
				continue;
			}
			
			// Initialize common config If Product Specefic And Sub product Specefic config not defined
			if (!isProductOrSubProdConfigFound
					&& ParameterKey.KEY_NOT_SET
							.equalsIgnoreCase(paramData.getKeys().getKey(ParameterKey.PARAMETER_KEY_1))) {
				address_type = address_type_result.get(i).getData(ParameterData.PARAMETER_DATA_1);
			}
			
			if (!StringUtils.isEmpty(sub_product_code)
					&& paramData.getKeys()
							.getKey(ParameterKey.PARAMETER_KEY_2)
							.equalsIgnoreCase(sub_product_code))
			{
				address_type = address_type_result.get(i).getData(ParameterData.PARAMETER_DATA_1);
				isProductOrSubProdConfigFound = true;
				break;
			}
			else if (productCode
					.equalsIgnoreCase(paramData.getKeys().getKey(ParameterKey.PARAMETER_KEY_1))
					&& ParameterKey.KEY_NOT_SET
							.equalsIgnoreCase(paramData.getKeys().getKey(ParameterKey.PARAMETER_KEY_2)))
			{
				address_type = address_type_result.get(i).getData(ParameterData.PARAMETER_DATA_1);
				isProductOrSubProdConfigFound = true;
			}
			
			i++;
		}
		
		return address_type;
	}
	
	/**
	 * Returns the addressMapping from P347 which is fetched from DB when Structured address is enabled.
	 *
	 * PARM_ID = P347, DATA_1 = SA/CA
	 * returns DATA_2 = streetName, DATA_3 = townName, DATA_4 = postCode
	 *
	 * @param address_type_result
	 * @param productCode
	 * @param sub_product_code
	 * @return
	 */
	public static LinkedHashMap getAddressMapping(List<ParameterData> address_type_result, String productCode,
			String sub_product_code) {
		LinkedHashMap<String, String> addrMap = new LinkedHashMap<>();
		int i = 0;
		String SWIFT_BANK = "swiftBank";
		boolean isProductOrSubProdConfigFound = false;
		addrMap = populateAddrMap(addrMap, address_type_result, i);
		  
		for (ParameterData paramData : address_type_result)
		{
			if (paramData.getKeys()
					.getKey(ParameterKey.PARAMETER_KEY_3)
					.equalsIgnoreCase(SWIFT_BANK)) {
				i++;
				continue;
			}
			// Initialize common config If Product Specefic And Sub product Specefic config not defined
			if (!isProductOrSubProdConfigFound
					&& ParameterKey.KEY_NOT_SET
							.equalsIgnoreCase(paramData.getKeys().getKey(ParameterKey.PARAMETER_KEY_1))) {
				addrMap = populateAddrMap(addrMap, address_type_result, i);
			}
			
			if (!StringUtils.isEmpty(sub_product_code)
					&& paramData.getKeys()
							.getKey(ParameterKey.PARAMETER_KEY_2)
							.equalsIgnoreCase(sub_product_code))
			{
				addrMap = populateAddrMap(addrMap, address_type_result, i);
				isProductOrSubProdConfigFound = true;
				break;
			}
			else if (productCode
					.equalsIgnoreCase(paramData.getKeys().getKey(ParameterKey.PARAMETER_KEY_1))
					&& ParameterKey.KEY_NOT_SET
							.equalsIgnoreCase(paramData.getKeys().getKey(ParameterKey.PARAMETER_KEY_2)))
			{
				addrMap = populateAddrMap(addrMap, address_type_result, i);
				isProductOrSubProdConfigFound = true;
			}
			
			i++;
		}
		
		return addrMap;
	}
	
	public static LinkedHashMap populateAddrMap(LinkedHashMap addrMap, List<ParameterData> address_type_result, int index) {
		if(StringUtils.isNotEmpty(address_type_result.get(index).getData(ParameterData.PARAMETER_DATA_2))) {
			addrMap.put(ParameterData.PARAMETER_DATA_2, address_type_result.get(index).getData(ParameterData.PARAMETER_DATA_2));
		}
		if(StringUtils.isNotEmpty(address_type_result.get(index).getData(ParameterData.PARAMETER_DATA_3))) {
			addrMap.put(ParameterData.PARAMETER_DATA_3, address_type_result.get(index).getData(ParameterData.PARAMETER_DATA_3));
		}
		if(StringUtils.isNotEmpty(address_type_result.get(index).getData(ParameterData.PARAMETER_DATA_4))) {
			addrMap.put(ParameterData.PARAMETER_DATA_4, address_type_result.get(index).getData(ParameterData.PARAMETER_DATA_4));
		}
		return addrMap;
	}

	public static String getAllBankBusinessDate(RunData data)
	{
		GTPUser user = (GTPUser) data.getUser();
		String bankTimeZone = null;
		Timestamp result = null;
		StringBuilder json = new StringBuilder();
		try
		{
			if (StringUtils.isNotBlank(user.getCompany_abbv_name()))
			{
				GTPCompany company = GTPSecurity.getCompany(user.getCompany_abbv_name());
				CompanySet bankSet = null;
				if (GTPSecurity.isBank(company))
				{
					bankSet = GTPSecurity.getBranches(company);
				}
				else
				{
					bankSet = GTPSecurity.getRelations(company);
				}
				Iterator itr = bankSet.elements();
				while (itr.hasNext())
				{
					GTPExtendedCompany bank = (GTPExtendedCompany) itr.next();
					bankTimeZone = bank.getTimeZone();
					result = getUserDate(bankTimeZone);
					SimpleDateFormat formatter;
					formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.S");
					if (result != null)
					{
						Date date = formatter.parse(result.toString());
						formatter = new SimpleDateFormat("yyyy/MM/dd");
						json.append("\"" + bank.getAbbv_name() + "\"")
								.append(":")
								.append("[")
								.append("{")
								.append("value:'")
								.append(formatter.format(date))
								.append("',")
								.append("name:'")
								.append(result)
								.append("'},]");
					}
					if (itr.hasNext())
					{
						json.append(",");
					}
				}
			}
		}
		catch (ParseException e)
		{
			LOG.error(e.getMessage(), e);
		}
		catch (CompanyNotFoundException e)
		{
			LOG.error(e.getMessage(), e);
		}
		catch (GTPException e)
		{
			LOG.error(e.getMessage(), e);
		}
		return json.toString();
	}

	/**
	 * Get the all list of borrowers w.r.t to company id
	 */
	public static List getAllLNCustomerReferencesForBnk(Boolean isRMSuperUser, int companyId,
			String rmGroupName)
	{
		List referenceList = new ArrayList();
		Connection con = null;
		PreparedStatement preparedStmt = null;
		ResultSet rset = null;
		String query = null;
		try
		{
			// get a connection to the db
			con = PoolBrokerService.getConnection();
			Boolean isRMGroupEnable = DefaultResourceProvider.RM_GROUP_ENABLED;
			Boolean dispNonRMGrpFlag = DefaultResourceProvider.DISPLY_NON_RM_GROUP_TNXS;
			StringBuilder sb = new StringBuilder();
			List<Object> values = new ArrayList<Object>();
			values.add(companyId);
			if (isRMGroupEnable && !isRMSuperUser)
			{
				sb = new StringBuilder(GET_ALL_LN_CUST_REF_FOR_BNK_FOR_RM);
				if (StringUtils.isNotEmpty(rmGroupName))
				{
					if (dispNonRMGrpFlag)
					{
						sb.append(" and (c.rmGroup is null or c.rmGroup=?)");
						values.add(rmGroupName);
					}
					else
					{
						sb.append(" and c.rmGroup=?");
						values.add(rmGroupName);
					}
				}
				else
				{
					sb.append(" c.rmGroup is null");
				}
			}
			else
			{
				sb = new StringBuilder(GET_ALL_LN_CUST_REF_FOR_BNK);
			}
			query = sb.toString();
			// execute
			preparedStmt = con.prepareStatement(query);
			bindValueToPreparedStatement(preparedStmt, values);
			rset = preparedStmt.executeQuery();
			// get the key values
			while (rset.next())
			{
				referenceList.add(rset.getString(1));
			}
		}
		catch (Exception e)
		{
			GTPException.log("Exception while retrieving the Customer References", e);
		}
		finally
		{
			Utils.closeResources(con, preparedStmt, rset);
		}
		return referenceList;
	}

	/**
	 * Get the list of available products as product codes separated by a comma.
	 *
	 * @return
	 */
	public static String[] getAvailableProductsAsString()
	{
		StringBuilder productsString = new StringBuilder();
		boolean isFirstItem = true;
		Iterator products = ProductFactory.getAvailableProductsIterator();
		while (products.hasNext())
		{
			productsString.append(isFirstItem ? "" : ",").append((String) products.next());
			isFirstItem = false;
		}
		return productsString.toString().split(",");
	}

	/**
	 * Returns Bank Abbreviated Name based on whether user is GroupCustomer or not
	 *
	 * @param data - Rundata
	 * @return bankAbbvName - String
	 */
	public static String getBankAbbvName(RunData data) throws GTPException
	{
		GTPUser user = (GTPUser) data.getUser();
		String bankAbbvName = "";
		boolean isGroupCustomer = GTPSecurity.isGroupCustomer(user);
		if (isGroupCustomer)
		{
			bankAbbvName = MultiBankUtils.getBankAbbvNameForTransaction(data);
		}
		else
		{
			bankAbbvName = retrieveBankAbbvName(user);
		}
		return bankAbbvName;
	}

	/**
	 * Retrieves Bank Abbreviated Name from Transaction
	 *
	 * @param theFile
	 * @param company
	 */
	public static String getBankAbbvnameFromTransaction(TransactionProductFile theFile,
			GTPCompany company)
	{
		String bankAbbvName = "";
		// If bank user then bank is his company else get the bank for the user's company
		if (GTPSecurity.isBank(company))
		{
			bankAbbvName = company.getAbbv_name();
		}
		else if (GTPSecurity.isCustomer(company))
		{
			if (theFile instanceof FundTransferFile)
			{
				bankAbbvName = ((FundTransferFile) theFile).getIssuing_Bank().toString();
			}
			else if (theFile instanceof TermDepositFile)
			{
				bankAbbvName = ((TermDepositFile) theFile).getIssuing_bank().toString();
			}
		}
		return bankAbbvName;
	}

	public static java.sql.Timestamp getBankBusinessDate(RunData data)
	{
		Timestamp result = null;
		String userBankTimeZone = String.valueOf(
				data.getSession().getAttribute(GTPAccessControlList.SESSION_KEY + ".userBankTimeZone"));
		result = getUserDate(userBankTimeZone);
		return result;
	}

	/**
	 * Get Bank from customerBankReference (null if not possible)
	 *
	 * @param customerBankReference
	 * @return
	 * @throws Exception
	 */
	public static String getBankFromCustomerReference(String customerBankReference) throws GTPException
	{
		CustomerReferenceSet customerReferenceSet = new CustomerReferenceSet();
		customerReferenceSet.retrieveByCustomerReference(customerBankReference);
		if ((!DefaultResourceProvider.REFERENCE_BACK_OFFICE_ENABLED
				|| !DefaultResourceProvider.REFERENCE_BACK_OFFICE_DUPLICATE)
				&& (customerReferenceSet.getListOfCustomerReferences().size() > 1))
		{
			// At least two different companies have the same customer reference We should never go here
			throw new GTPException("N30123 - At least two companies exist for the  customer reference: "
					+ customerBankReference);
		}
		if (!customerReferenceSet.getListOfCustomerReferences().isEmpty())
		{
			CustomerReference customerReference = customerReferenceSet.getListOfCustomerReferences()
					.iterator()
					.next();
			// GTPCompany bankCompany =
			// GTPSecurity.getCompany(customerReference.getBank_id().intValue());
			return customerReference.getBank();
		}
		return null;
	}

	/**
	 * Get Bank from customerBankReference (null if not possible)
	 * 
	 * @param custRef
	 * @param custId
	 * @param bankAbbvName
	 * @return
	 * @throws GTPException
	 */

	public static String getBankFromCustomerReference(String custRef, String custId, String bankAbbvName)
			throws GTPException
	{

		CustomerReferenceSet customerReferenceSet = new CustomerReferenceSet();
		customerReferenceSet.retrieveByCustomerReference(custRef, custId, bankAbbvName);
		if (customerReferenceSet.getListOfCustomerReferences().size() > 1)
		{
			// At least two different companies have the same customer reference We should never go here
			throw new GTPException(
					"N30123 - At least two companies exist for the  customer reference: " + custRef);
		}
		if (!customerReferenceSet.getListOfCustomerReferences().isEmpty())
		{
			CustomerReference customerReference = customerReferenceSet.getListOfCustomerReferences()
					.iterator()
					.next();
			// GTPCompany bankCompany =
			// GTPSecurity.getCompany(customerReference.getBank_id().intValue());
			return customerReference.getBank();
		}
		return null;

	}

	/**
	 * Get Bank from IBAN (null if not possible)
	 *
	 * @param iban_act_no
	 * @return
	 */
	public static String getBankFromIBAN(String iban_act_no)
	{
		if (iban_act_no.length() >= 9)
		{
			return iban_act_no.substring(4, 9);
		}
		return null;
	}

	/**
	 * Get back-office customer references for a User for a Product code and Sub-Product code. Delegates
	 * call to {@link com.misys.portal.common.boreference.BOReferenceService}
	 *
	 * @param user - The user for which customer references are required. Instance of
	 *            {@link com.misys.portal.security.GTPUser}
	 * @param product_code - Product code in context. Used to resolve the back-office type. See
	 *            {@link BusinessCodes.N001}
	 * @param sub_product_code - Sub-Product code in context. Used to resolve the back-office type. See
	 *            {@link BusinessCodes.N047}
	 * @return
	 * @throws GTPException
	 */
	public static Map<String, Set<String>> getBOTypeCustRefSet(GTPUser user, String product_code,
			String sub_product_code) throws GTPException
	{
		/*
		 * search customer's references
		 */
		Map<String, Set<String>> refMap = new HashMap<String, Set<String>>();
		// get customer's company
		GTPCompany customerCompany = GTPSecurity
				.getCompany(user.getCompany_abbv_name(), BusinessCodes.N010_CUSTOMER);
		// Get all linked Banks
		CompanySet partners = GTPSecurity.getRelations(customerCompany);
		for (GTPCompany partner : (List<GTPCompany>) partners.getCompanies())
		{
			Set<String> references = null;
			if (refMap.containsKey(partner.getAbbv_name()))
			{
				references = refMap.remove(partner.getAbbv_name());
			}
			else
			{
				references = new HashSet<String>();
			}
			if (user.getEntities(product_code).isEmpty())
			{
				// company has no entities searching in ALL customer's references
				CustomerReferenceSet customerReferences = GTPSecurity.getReferences(customerCompany);
				for (Iterator iter = customerReferences.getListOfCustomerReferences().iterator(); iter
						.hasNext();)
				{
					CustomerReference ref = (CustomerReference) iter.next();
					if (ref.getBank().equals(partner.getAbbv_name()))
					{
						String cRef = BOReferenceBrokerService
								.getBOTypeCustRef(ref, product_code, sub_product_code);
						references.add(cRef);
					}
				}
			}
			else
			{
				// company has entities
				for (Iterator iterCustomerEntities = user.getEntities(product_code)
						.iterator(); iterCustomerEntities.hasNext();)
				{
					Entity customerEntity = (Entity) iterCustomerEntities.next();
					EntityReferenceSet entRefSet = new EntityReferenceSet();
					entRefSet.retrieveEntityReferenceFromEntity(
							customerEntity.getEntity_id().getStringValue());
					for (EntityReference er : entRefSet.getListEntityReference())
					{
						if (er.getBank_abbv_name().getValue().equals(partner.getAbbv_name()))
						{
							String cRef = BOReferenceBrokerService.getBOTypeCustRef(
									er.getReference().getValue(),
										product_code,
										sub_product_code);
							references.add(cRef);
						}
					}
				}
			}
			refMap.put(partner.getAbbv_name(), references);
		}
		return refMap;
	}

	/**
	 * Get branch name from the branch id
	 *
	 * @param acctId
	 * @return
	 * @throws GTPException
	 */
	public static String getBranchName(String branchId) throws GTPException
	{
		Connection connection = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		StringBuilder query = new StringBuilder();
		String descriton = "";
		query.append(
				"select distinct bank_name from "
						+ TechnicalResourceProvider.TABLE_BANK_DATA
							+ " where branch ='"
							+ branchId
							+ "' and type = '"
							+ BusinessCodes.N500_BANK_BRANCH_CODE
							+ "' and internal = '"
							+ BusinessCodes.N034_YES
							+ "'");
		try
		{
			connection = PoolBrokerService.getConnection();
			stmt = connection.prepareStatement(query.toString());
			rset = stmt.executeQuery();
			if (rset.next())
			{
				descriton = rset.getString(1);
			}
			rset.close();
			stmt.close();
			// prevent closing twice
			stmt = null;
		}
		catch (Exception e)
		{
			throw new GTPException(
					" Utils: Error while retrieving Branch name for branch Id: " + branchId, e);
		}
		finally
		{
			Utils.closeResources(connection, stmt, rset);
		}
		return descriton;
	}

	public static String getBankBusinessDateAndTimezone(Timestamp inputDate, TimeZone userTimezone,
			String language)
	{
		TimeZone timezone = (userTimezone != null) ? userTimezone
				: TimeZone.getTimeZone(DefaultResourceProvider.TIMEZONE);
		Date date = new Date(inputDate.getYear(), inputDate.getMonth(), inputDate.getDate(),
				inputDate.getHours(), inputDate.getMinutes(), inputDate.getSeconds());
		DateFormat formatOfDate = new SimpleDateFormat(
				Localization.getString(language, TIMEZONE_DATE_FORMAT).trim());
		formatOfDate.setTimeZone(timezone);
		
		return transformNiceDate(new Timestamp(date.getTime()), timezone, language, Utils.SHORT, Utils.SHORT);
	}

	public static String getChrgCodes(String code, String language) throws GTPException
	{
		List codes = BusinessCodesResourceProvider.getValues(code);
		Integer size = codes.size();
		Integer count = 0;
		StringBuilder val = new StringBuilder();
		for (Iterator ite = codes.iterator(); ite.hasNext();)
		{
			String defaultVal = (String) ite.next();
			if (LOG.isDebugEnabled())
			{
				LOG.debug("Checking duplicate values for Charge Code N006");
			}
			if (codes.indexOf(defaultVal) < count)
			{
				throw new GTPException("Duplicate value exist for Code Value N006 " + defaultVal);
			}
			count++;
			val.append("[\"")
					.append(defaultVal)
					.append("\",\"")
					.append(Localization.getDecode(language, "N006", defaultVal))
					.append("\"]");
			if (size > 1)
			{
				val.append(",");
				size--;
			}
		}
		return val.toString();
	}

	public static String getClearingCodes() throws GTPException
	{
		// Clearing code implementation
		StringBuilder xmlString = new StringBuilder();
		ParameterKey pKeyReport = new ParameterKey();
		pKeyReport.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
		pKeyReport.setParm_id(Parameters.CLEARING_CODE);
		pKeyReport.setCompany_id(ParameterKey.KEY_NOT_SET);
		String country, currency, counCurr, clearingCodePrefix, clearingCodeDescription,
				mandatoryIndicator, format, regExp = null;
		for (Iterator iteReports = ParameterData.retrieveAllParameterSet(pKeyReport)
				.iterator(); iteReports.hasNext();)
		{
			ParameterData reportParamData = (ParameterData) iteReports.next();
			country = reportParamData.getKeys().getKey(ParameterKey.PARAMETER_KEY_1);
			currency = reportParamData.getKeys().getKey(ParameterKey.PARAMETER_KEY_2);
			counCurr = country + currency;
			clearingCodePrefix = reportParamData.getKeys().getKey(ParameterKey.PARAMETER_KEY_4);
			clearingCodeDescription = reportParamData.getData(ParameterData.PARAMETER_DATA_1);
			mandatoryIndicator = reportParamData.getData(ParameterData.PARAMETER_DATA_2);
			format = reportParamData.getData(ParameterData.PARAMETER_DATA_3);
			regExp = reportParamData.getData(ParameterData.PARAMETER_DATA_4);
			if (xmlString.indexOf(country + currency) == -1)
			{
				xmlString.append("<clearing_code_set>");
				xmlString.append("<country_currency>").append(counCurr).append("</country_currency>");
				xmlString.append("<codes_set>");
				xmlString.append("<clearing_code>");
				xmlString.append("<code>").append(clearingCodePrefix).append("</code>");
				xmlString.append("<description>")
						.append(clearingCodeDescription)
						.append("</description>");
				xmlString.append("<mandatoryIndicator>")
						.append(mandatoryIndicator)
						.append("</mandatoryIndicator>");
				xmlString.append("<format>").append(format).append("</format>");
				xmlString.append("<regExp>").append(regExp).append("</regExp>");
				xmlString.append("</clearing_code>");
				xmlString.append("</codes_set>");
				xmlString.append("</clearing_code_set>");
			}
			else
			{
				StringBuilder tmpString = new StringBuilder();
				tmpString.append("<clearing_code>");
				tmpString.append("<code>").append(clearingCodePrefix).append("</code>");
				tmpString.append("<description>")
						.append(clearingCodeDescription)
						.append("</description>");
				tmpString.append("<mandatoryIndicator>")
						.append(mandatoryIndicator)
						.append("</mandatoryIndicator>");
				tmpString.append("<format>").append(format).append("</format>");
				tmpString.append("<regExp>").append(regExp).append("</regExp>");
				tmpString.append("</clearing_code>");
				// 30 is the number of characters of the nodes </country_currency> and <codes_set>
				xmlString.insert((xmlString.indexOf(counCurr) + counCurr.length() + 30), tmpString);
			}
		}
		return xmlString.toString();
	}

	/**
	 * Returns the clearing code description based on clearing code
	 *
	 * @param code
	 * @return xml string
	 * @throws GTPException
	 */
	public static String getDescFromClearingCode(String code, RunData data) throws GTPException
	{
		ParameterKey pKeyReport = new ParameterKey();
		pKeyReport.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
		pKeyReport.setParm_id(Parameters.CLEARING_CODE);
		pKeyReport.setCompany_id(ParameterKey.KEY_NOT_SET);
		String clearingCodeDescription = null;
		ListComparator tmpComparator = null;
		tmpComparator = new ListComparator(LONG_DESC, CODE_VAL, true);
		ListElementSet tmpSet = CodeData.retrieveCodeData(
				DefaultResourceProvider.BRANCH_CODE,
					Integer.toString(((GTPUser) data.getUser()).getCompanyId()),
					TechnicalResourceProvider.WILDCARD,
					TechnicalResourceProvider.WILDCARD,
					Parameters.CLEARING_CODES_TRSRY,
					((GTPUser) data.getUser()).getLanguage(),
					tmpComparator,
					true,
					false,
					null);
		String codeValue = null;
		String codeDescription = null;
		for (Iterator itr = tmpSet.elements(); itr.hasNext();)
		{
			ListElement element = (ListElement) itr.next();
			codeValue = (String) element.getData("code_val", "");
			codeDescription = (String) element.getData("long_desc", "");
			if (codeValue.equals(code))
			{
				clearingCodeDescription = codeDescription;
			}
		}

		return clearingCodeDescription;

	}

	/**
	 * Getting the customer references based on below configurations.
	 * <ol>
	 * <li>When, {@link DefaultResourceProvider#REFERENCE_BACK_OFFICE_ENABLED} is {@code true}.</li>
	 * <li>And, {@link DefaultResourceProvider#REFERENCE_EMPTY_BACK_OFFICE_USE_REFERENCE} is
	 * {@code false}</li>
	 * </ol>
	 *
	 * @param company
	 * @throws GTPException
	 */
	public static CustomerReferenceSet getConfigEnabledCustomerReferences(GTPCompany company,
			String productCode, String subProductCode) throws GTPException
	{
		CustomerReferenceSet customerReferences = new CustomerReferenceSet();
		// filter references per product if feature is enabled.
		if (showProdSpecificBOCustRef)
		{
			CustomerReferenceSet filteredCustomerReferences = new CustomerReferenceSet();
			for (Iterator ite = GTPSecurity.getReferences(company)
					.getListOfCustomerReferences()
					.iterator(); ite.hasNext();)
			{
				try
				{
					CustomerReference ref = (CustomerReference) ite.next();
					if (BOReferenceBrokerService
							.isValidCustomerReference(ref, productCode, subProductCode))
					{
						filteredCustomerReferences.getListOfCustomerReferences().add(ref);
					}
				}
				catch (Exception e)
				{
					throw new GTPException("Error while validating the customer reference.", e);
				}
			}
			customerReferences = filteredCustomerReferences;
		}
		else
		{
			customerReferences = GTPSecurity.getReferences(company);
		}
		return customerReferences;
	}

	/**
	 * Get Counter from IBAN (null if not possible)
	 *
	 * @param iban_act_no
	 * @return
	 */
	public static String getCounterFromIBAN(String iban_act_no)
	{
		if (iban_act_no.length() >= 14)
		{
			return iban_act_no.substring(9, 14);
		}
		return null;
	}

	/**
	 * Returns the counterparty of the user having counterparty as its abbv name
	 *
	 * @param user
	 * @param counterparty
	 * @param productCode
	 * @return StaticBeneficiary
	 * @throws GTPException
	 */
	public static StaticBeneficiary getCounterParty(GTPUser user, String counterparty,
			String productCode) throws GTPException
	{
		StaticBeneficiarySet setBeneficiarySet = new StaticBeneficiarySet();
		StaticBeneficiary staticBeneficiary = setBeneficiarySet
				.getStaticBeneficiary(user.getCompanyId(), counterparty);
		return staticBeneficiary;
	}

	/**
	 * <p>
	 * The method returns the static beneficiary for the customer company and the counter party abbv
	 * name.
	 * </p>
	 *
	 * @param customerCompanyId
	 * @param cptyAbbvName
	 * @return StaticBeneficiary
	 * @throws GTPException
	 */
	public static StaticBeneficiary getCounterParty(int customerCompanyId, String cptyAbbvName)
			throws GTPException
	{
		StaticBeneficiarySet setBeneficiarySet = new StaticBeneficiarySet();
		StaticBeneficiary staticBeneficiary = new StaticBeneficiary();
		staticBeneficiary = setBeneficiarySet.getStaticBeneficiary(customerCompanyId, cptyAbbvName);
		return staticBeneficiary;
	}

	/**
	 * Returns the counterparty information based on seller name and product code
	 *
	 * @param data
	 * @param counterparty
	 * @param productCode
	 * @return xml string
	 * @throws GTPException
	 */
	public static StaticBeneficiary getCounterParty(RunData data, String counterparty,
			String productCode) throws GTPException
	{
		GTPUser user = (GTPUser) data.getUser();
		StaticBeneficiarySet setBeneficiarySet = new StaticBeneficiarySet();
		StaticBeneficiary staticBeneficiary = new StaticBeneficiary();
		staticBeneficiary = setBeneficiarySet.getStaticBeneficiary(counterparty);
		if (staticBeneficiary.isEmpty())
		{
			staticBeneficiary = setBeneficiarySet
					.getStaticBeneficiary(user.getCompanyId(), counterparty);
		}
		return staticBeneficiary;
	}

	/**
	 * Returns the counterparty information based on seller name and product code
	 *
	 * @param data
	 * @param counterparty
	 * @param productCode
	 * @return xml string
	 * @throws GTPException
	 */
	public static String getCounterPartyTermsConditions(RunData data, String counterparty,
			String productCode) throws GTPException
	{
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		StringBuilder xmlBuffer = new StringBuilder();
		StaticBeneficiarySet setBeneficiarySet = new StaticBeneficiarySet();
		StaticBeneficiary staticBeneficiary = new StaticBeneficiary();
		staticBeneficiary = setBeneficiarySet.getStaticBeneficiary(counterparty);
		if (staticBeneficiary.isEmpty())
		{
			staticBeneficiary = setBeneficiarySet
					.getStaticBeneficiary(user.getCompanyId(), counterparty);
		}
		if (staticBeneficiary.isEmpty())
		{
			xmlBuffer.append("<is_counterparty_company>")
					.append(BusinessCodes.N034_NO)
					.append("</is_counterparty_company>");
		}
		else
		{
			xmlBuffer.append("<is_counterparty_company>")
					.append(BusinessCodes.N034_YES)
					.append("</is_counterparty_company>");
			xmlBuffer.append("<access_opened>")
					.append(staticBeneficiary.getAccess_opened().getStringValue())
					.append("</access_opened>");
			xmlBuffer.append(staticBeneficiary.getObjectData().toXML(language));
		}
		return xmlBuffer.toString();
	}

	public static int getCountOfBOTypeCustRef(GTPUser user, String product_code, String sub_product_code)
			throws GTPException
	{
		Map<String, Set<String>> references = getBOTypeCustRefSet(user, product_code, sub_product_code);
		int count = 0;
		for (Set<String> refSet : references.values())
		{
			count = count + refSet.size();
		}
		return count;
	}

	/**
	 * Retrieves the currency name from a the amount field name.
	 *
	 * @param sequenceName java.lang.String The sequence name.
	 * @return int
	 * @throws Exception
	 */
	public static String getCurrencyFieldFromAmountFieldString(String productCode,
			String amountFieldName) throws GTPException
	{
		// Instantiate product based on product code
		final TransactionProduct product = ProductFactory.newTransactionProduct(productCode);
		Class clazz = product.getClass();
		Field field = null;
		try
		{
			if (amountFieldName.equalsIgnoreCase("inc_amt") || amountFieldName.equalsIgnoreCase("dec_amt")) {
				amountFieldName = "tnx_amt";
			}
			if (amountFieldName.equalsIgnoreCase("org_lc_amt")) {
				amountFieldName = "lc_amt";
			}
			field = clazz.getField(amountFieldName);
		}
		catch (NoSuchFieldException nsfe)
		{
			LOG.info("Product: " + productCode + ", Field: " + amountFieldName, nsfe);
		}
		AmountField amountField = null;
		try
		{
			if (field != null) {
			amountField = (AmountField) field.get(product);
			}
		}
		catch (IllegalAccessException iae)
		{
			throw new GTPException(iae);
		}
		if (field != null && amountField != null) {
			return amountField.getCurrencyName();
		}
		return null;
		
	}

	/**
	 * get the available customer account types associated with the account type
	 *
	 * @param xmlBuffer
	 * @throws Exception
	 */
	public static void getCustomerAccountTypes(StringBuilder xmlBuffer) throws GTPException
	{
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet resultSet = null;
		try
		{
			// get a connection to the db
			con = PoolBrokerService.getConnection();
			// execute the query
			stmt = con.prepareStatement(SQL_SELECT_GTP_LARGE_PARAM_KEY_CUSTOMER_ACCOUNT_TYPE);
			stmt.setObject(1, Parameters.ACCOUNT_PRODUCT_TYPE_MAPPING);
			stmt.setObject(2, ParameterKey.KEY_WILDCARD);
			resultSet = stmt.executeQuery();
			while (resultSet.next())
			{
				String custAccountType = resultSet.getString(1);
				xmlBuffer.append("<customer_account_types>");
				xmlBuffer.append("<customer_account_type>")
						.append(custAccountType)
						.append("</customer_account_type>");
				xmlBuffer.append("</customer_account_types>");
			}
			stmt.close();
			stmt = null;
		}
		catch (Exception e)
		{
			throw new GTPException(null,
					"Error while processing getCustomerAccountTypes(xmlResult), unable to get customer account type :",
					e);
		}
		finally
		{
			Utils.closeResources(con, stmt, resultSet);
		}
	}

	/**
	 * get the available customer account types associated with the account type per bank
	 *
	 * @param xmlBuffer
	 * @throws GTPException
	 */
	public static void getCustomerAccountTypesPerBank(StringBuilder xmlBuffer, RunData data,
			CompanySet banksPotential) throws GTPException
	{
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet resultSet = null;
		xmlBuffer.append("<customer_account_types_per_bank>");
		try
		{
			// get a connection to the db
			con = PoolBrokerService.getConnection();
			// execute the query
			for (Iterator iteratorBankPotential = banksPotential.elements(); iteratorBankPotential
					.hasNext();)
			{
				xmlBuffer.append("<customer_account_type_per_bank>");
				GTPCompany tmpBank = (GTPCompany) iteratorBankPotential.next();
				xmlBuffer.append("<bank>");
				xmlBuffer.append(tmpBank.getAbbv_name());
				xmlBuffer.append("</bank>");
				stmt = con
						.prepareStatement(SQL_SELECT_GTP_LARGE_PARAM_KEY_CUSTOMER_ACCOUNT_TYPE_PER_BANK);
				stmt.setObject(1, Parameters.ACCOUNT_PRODUCT_TYPE_MAPPING);
				stmt.setObject(2, tmpBank.getIdAsString());
				stmt.setObject(3, ParameterKey.KEY_WILDCARD);
				resultSet = stmt.executeQuery();
				while (resultSet.next())
				{
					xmlBuffer.append("<customer_account_types>");
					String custAccountType = resultSet.getString(1);
					xmlBuffer.append("<customer_account_type>")
							.append(custAccountType)
							.append("</customer_account_type>");
					xmlBuffer.append("</customer_account_types>");
				}
				xmlBuffer.append("</customer_account_type_per_bank>");
				Utils.closeResources(null, stmt, resultSet);
			}
		}
		catch (Exception e)
		{
			throw new GTPException(null,
					"Error while processing getCustomerAccountTypes(xmlResult), unable to get customer account type :",
					e);
		}
		finally
		{
			Utils.closeResources(con, stmt, resultSet);
		}
		xmlBuffer.append("</customer_account_types_per_bank>");
	}

	/**
	 * Get the customer id that holds a customer reference
	 *
	 * @param customerReference
	 * @return int Customer Id
	 * @throws Exception
	 */
	public static Integer getCustomerIdFromCustomerReference(String customerReference, List banks)
			throws GTPException
	{
		Connection connection = null;
		PreparedStatement statement = null;
		ResultSet resultSet = null;
		Integer result = 0;
		int count = 0;
		try
		{
			connection = PoolBrokerService.getConnection();
			StringBuilder query = new StringBuilder();
			query.append(CUSTOMER_ID_FROM_CUSTOMER_REFERENCE);
			if (!((null == banks) || banks.isEmpty()))
			{
				String inPlaceHolders = Utils.preparePlaceHolders(banks.size());
				query.append(" AND ref.BANK_ABBV_NAME IN (" + inPlaceHolders + ") ");
			}
			statement = connection.prepareStatement(query.toString());
			statement.setString(1, customerReference);
			if (!((null == banks) || banks.isEmpty()))
			{
				Iterator iterator = banks.iterator();
				int i = 2;
				while (iterator.hasNext())
				{
					statement.setString(i++, (String) iterator.next());
				}
			}
			resultSet = statement.executeQuery();
			while (resultSet.next())
			{
				result = resultSet.getInt(1);
				count++;
			}
			/*
			 * if (count > 1) { String errorMsg = "Found more than one customer linked to reference " +
			 * customerReference; Log.error(Utils.class, errorMsg); throw new GTPException(errorMsg); }
			 */
			if (count <= 0)
			{
				String errorMsg = "Found no customer linked to reference " + customerReference;
				LOG.error(errorMsg);
				throw new GTPException(errorMsg);
			}
		}
		catch (Exception e)
		{
			LOG.error("Error while getting Customer from Customer Reference " + customerReference, e);
			throw new GTPException(e);
		}
		finally
		{
			Utils.closeResources(connection, statement, resultSet);
		}
		return result;
	}

	/**
	 * Retrieve customer reference using back office reference.
	 *
	 * @param backOfficeColumn
	 * @param backOfficeRef
	 * @throws Exception
	 * @return customer reference
	 */
	public static String getCustomerReferenceByBackOffice(String backOfficeColumn, String backOfficeRef)
			throws Exception
	{
		Connection connection = null;
		PreparedStatement statement = null;
		ResultSet resultSet = null;
		String result = null;
		try
		{
			connection = PoolBrokerService.getConnection();
			StringBuffer query = new StringBuffer();
			query.append(CUSTOMER_REFERENCE_BACK_OFFICE);
			query.append(" where " + backOfficeColumn + " = ?");
			statement = connection.prepareStatement(query.toString());
			statement.setString(1, backOfficeRef);
			resultSet = statement.executeQuery();
			while (resultSet.next())
			{
				result = String.valueOf(resultSet.getString(1));
			}
		}
		catch (Exception e)
		{
			LOG.error(
					"error while retrieving Customer Ref from back office reference " + backOfficeRef,
						e);
			throw e;
		}
		finally
		{
			Utils.closeResources(connection, statement, resultSet);
		}
		return result;
	}

	/**
	 * To get the customer reference list for the given company id
	 *
	 * @param companyId
	 * @return List of customer reference
	 */
	public static List getCustomerReferences(int companyId)
	{
		List referenceList = new ArrayList();
		Connection con = null;
		PreparedStatement preparedStmt = null;
		ResultSet rset = null;
		try
		{
			// get a connection to the db
			con = PoolBrokerService.getConnection();
			String query = GET_CUST_REF;
			// execute
			preparedStmt = con.prepareStatement(query);
			preparedStmt.setInt(1, companyId);
			rset = preparedStmt.executeQuery();
			// get the key values
			while (rset.next())
			{
				referenceList.add(rset.getString(1));
			}
		}
		catch (Exception e)
		{
			GTPException.log("Exception while retrieving the Customer References", e);
		}
		finally
		{
			Utils.closeResources(con, preparedStmt, rset);
		}
		return referenceList;
	}

	/**
	 * Get the customer information from the customer reference number.
	 *
	 * @param CustRefNo
	 * @return string array
	 * @throws Exception
	 */
	public static String[] getCustomerRefInfo(String CustRefNo) throws GTPException
	{
		Connection connection = null;
		PreparedStatement statement = null;
		ResultSet resultSet = null;
		String[] result = new String[1];
		try
		{
			connection = PoolBrokerService.getConnection();
			StringBuilder query = new StringBuilder();
			query.append(CUSTOMER_REFERENCE);
			statement = connection.prepareStatement(query.toString());
			statement.setString(1, CustRefNo);
			resultSet = statement.executeQuery();
			// TODO Shouldn't it fail if there's more than one?
			while (resultSet.next())
			{
				result[0] = String.valueOf(resultSet.getInt(1));
			}
		}
		catch (Exception e)
		{
			LOG.error("error on get Customer Ref info CustRefNo " + CustRefNo, e);
			throw new GTPException("Error in getCustomerRefInfo", e);
		}
		finally
		{
			Utils.closeResources(connection, statement, resultSet);
		}
		return result;
	}

	/**
	 * Get the portal customer reference for the BO Type reference
	 *
	 * @param boRefId
	 * @param productCode
	 * @return
	 * @throws GTPException
	 */
	public static String getCustRefByBOType(String boRefId, String productCode) throws GTPException
	{
		String boColumnName = BOReferenceBrokerService.getBOTypeCustRefColumnName(productCode, null);
		CustomerReference reference = null;
		CustomerReferenceSet customerReferences = new CustomerReferenceSet();
		customerReferences.retrieveUniqueReferenceByBankIdBOCustRef(boRefId, boColumnName, null);
		Iterator itr = customerReferences.iterator();
		while (itr.hasNext())
		{
			reference = (CustomerReference) itr.next();
			return reference.getReference();
		}
		return null;
	}

	// * Get the portal customer reference for the BO Type reference * * @param boRefId * @param
	// productCode * @return * @throws GTPException * public static String getCustRefByBOType(String
	// boRefId, String productCode) throws * GTPException { String boColumnName = *
	// BOReferenceBrokerService.getBOTypeCustRefColumnName(productCode, null); CustomerReference *
	// reference = null; CustomerReferenceSet customerReferences = new CustomerReferenceSet(); *
	// customerReferences.retrieveUniqueReferenceByBankIdBOCustRef(boRefId, boColumnName, null); *
	// Iterator itr = customerReferences.iterator(); while (itr.hasNext()) { reference = *
	// (CustomerReference) itr.next(); return reference.getReference(); } return null; }
	public static Map<String, Set<String>> getCustRefSet(GTPUser user, String product_code,
			String sub_product_code, boolean addBackOfficeRef) throws GTPException
	{
		/*
		 * search customer's references
		 */
		Map<String, Set<String>> refMap = new HashMap<String, Set<String>>();
		// get customer's company
		GTPCompany customerCompany = GTPSecurity
				.getCompany(user.getCompany_abbv_name(), BusinessCodes.N010_CUSTOMER);
		// Get all linked Banks
		CompanySet partners = GTPSecurity.getRelations(customerCompany);
		for (GTPCompany partner : (List<GTPCompany>) partners.getCompanies())
		{
			Set<String> references = null;
			if (refMap.containsKey(partner.getAbbv_name()))
			{
				references = refMap.remove(partner.getAbbv_name());
			}
			else
			{
				references = new HashSet<String>();
			}

			String boColumnName = BOReferenceBrokerService
					.getBOTypeCustRefColumnName(product_code, null);
			if (user.getEntities(product_code).size() == 0)
			{
				// company has no entities searching in ALL customer's references
				CustomerReferenceSet customerReferences = Utils.getConfigEnabledCustomerReferences(
						customerCompany,
							product_code,
							sub_product_code);
				for (Iterator iter = customerReferences.getListOfCustomerReferences().iterator(); iter
						.hasNext();)
				{
					CustomerReference ref = (CustomerReference) iter.next();
					if (ref.getBank().equals(partner.getAbbv_name()))
					{
						String cRef = ref.getReference();
						references.add(cRef);
						if (StringUtils.isNotEmpty(ref.getBOTypeRef(boColumnName)) && addBackOfficeRef)
						{
							references.add(ref.getBOTypeRef(boColumnName));
						}
					}
				}
			}
			else
			{
				try
				{
					// company has entities
					for (Iterator iterCustomerEntities = user.getEntities(product_code)
							.iterator(); iterCustomerEntities.hasNext();)
					{
						Entity customerEntity = (Entity) iterCustomerEntities.next();
						EntityReferenceSet entRefSet = new EntityReferenceSet();
						entRefSet.retrieveEntityReferenceFromEntity(
								customerEntity.getEntity_id().getStringValue());
						boolean showProdSpecificBOCustRef1 = DefaultResourceProvider.REFERENCE_BACK_OFFICE_SHOW_TNX_SPECIFIC_REFERENCES;
						for (EntityReference er : entRefSet.getListEntityReference())
						{
							if (er.getBank_abbv_name().getValue().equals(partner.getAbbv_name()))
							{
								String cRef = er.getReference().getValue();
								CustomerReference ref = new CustomerReference();
								BulkReferencesSet customerReferenceKey = new BulkReferencesSet();
								customerReferenceKey.add(
										new BulkReference("bank_id",
												Integer.toString(customerCompany.getOwner_id())));
								customerReferenceKey.add(
										new BulkReference("customer_id",
												customerCompany.getIdAsString()));
								customerReferenceKey.add(new BulkReference("reference", cRef));
								ref.retrieveFromDB(customerReferenceKey);

								String backOfficeReference = ref.getBOTypeRef(boColumnName);
								if (showProdSpecificBOCustRef1)
								{
									boolean isCustRefSpecificToTnx = BOReferenceBrokerService
											.isValidCustomerReference(
													cRef,
														product_code,
														sub_product_code);
									if (isCustRefSpecificToTnx)
									{
										references.add(cRef);
										if (StringUtils.isNotEmpty(backOfficeReference)
												&& addBackOfficeRef)
										{
											references.add(backOfficeReference);
										}
									}
								}
								else
								{
									references.add(cRef);
									if (StringUtils.isNotEmpty(backOfficeReference) && addBackOfficeRef)
									{
										references.add(backOfficeReference);
									}
								}
							}
						}
					}
				}
				catch (Exception e)
				{
					throw new GTPException(
							"Error while validating the customer reference for with-entity user.", e);
				}
			}
			refMap.put(partner.getAbbv_name(), references);
		}
		return refMap;
	}

	public static StringBuilder getEntityBanksJSONforScript(RunData rundata, int currentUserEntityCount)
	{
		Map<String, List<String>> entityBanks = new HashMap<String, List<String>>();
		StringBuilder entityBanksMap = new StringBuilder();
		entityBanks = GTPSecurityCheck.getEntityAndCustomerBanksByCompanyInMap(rundata);
		if (!entityBanks.isEmpty() && currentUserEntityCount > 0)
		{
			entityBanksMap.append("{");
			for (String entity : entityBanks.keySet())
			{
				List<String> banks = entityBanks.get(entity);
				entityBanksMap.append(entity).append(":").append("[");
				for (String bank : banks)
				{
					entityBanksMap.append("{")
							.append("value:'")
							.append(SecurityUtils.encodeJavaScript(bank))
							.append("',name:'")
							.append(SecurityUtils.encodeJavaScript(bank))
							.append("'},");
				}
				entityBanksMap.deleteCharAt(entityBanksMap.length() - 1);
				entityBanksMap.append("],");
			}
			entityBanksMap.deleteCharAt(entityBanksMap.length() - 1);
			entityBanksMap.append("}");
		}
		else
		{
			List<String> associatedBanks = new ArrayList<String>();
			associatedBanks = GTPSecurityCheck.getCustomerBanksInList(rundata);
			entityBanksMap.append("{");
			entityBanksMap.append("All").append(":").append("[");
			for (String bank : associatedBanks)
			{
				entityBanksMap.append("{")
						.append("value:'")
						.append(SecurityUtils.encodeJavaScript(bank))
						.append("',name:'")
						.append(SecurityUtils.encodeJavaScript(bank))
						.append("'},");
			}
			entityBanksMap.deleteCharAt(entityBanksMap.length() - 1);
			entityBanksMap.append("]");
			entityBanksMap.append("}");
		}
		return entityBanksMap;
	}

	public static String getEntityNameFromEntityId(String entityID, String compAbbvName)
	{
		String entityName = null;
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		StringBuilder query = new StringBuilder();
		try
		{
			// Get a connection
			con = PoolBrokerService.getConnection();
			query.append("SELECT ABBV_NAME FROM GTP_ENTITY WHERE COMPANY_ABBV_NAME = ?");
			query.append(" AND ENTITY_ID =? ");
			stmt = con.prepareStatement(query.toString());
			stmt.setString(1, compAbbvName);
			stmt.setString(2, entityID);
			rset = stmt.executeQuery();
			if (rset.next())
			{
				entityName = rset.getString(1);
			}
		}
		catch (Exception e)
		{
			GTPException.log("Error in closing resource", e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
		return entityName;
	}
	
	public static String getEntityNameFromEntityId(String entityID, RunData runData, String compAlertId)
	{
		String entityName = null;
		String compAbbvNameEntityIdKey = null;
		String compAbbvName = null;
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		if(TechnicalResourceProvider.WILDCARD.equals(entityID)) {
			entityName = TechnicalResourceProvider.WILDCARD;
		}
		else if(runData != null) {
			GTPUser user = (GTPUser) runData.getUser();
			if(GTPSecurity.isBank(user)) {
				CompanyAlertKeyValue compAlertValues = new CompanyAlertKeyValue();
				BulkReferencesSet referencesSet = new BulkReferencesSet();
				referencesSet.add(new BulkReference("company_alert_id", compAlertId));
				referencesSet.add(new BulkReference("alert_key", "CUSTOMER_ABBV_NAME"));
				try {
					for(BulkObject bulkObj: compAlertValues.permissiveRetrieveFromBulk (referencesSet))
					{
						CompanyAlertKeyValue tmpObj = (CompanyAlertKeyValue) bulkObj;
						LOG.info("### alert_key:"+ tmpObj.alert_key.getStringValue() + "### alert_value:"+ tmpObj.alert_value.getStringValue());
						compAbbvName = tmpObj.alert_value.getStringValue();	
					}
				} catch (GTPException e) {
					GTPException.log("Error in getting CompanyAlertKeyValue", e);
				}
			}
			else if(GTPSecurity.isCustomer(user)) {
				compAbbvName = user.getCompany_abbv_name();
			}
			compAbbvNameEntityIdKey = compAbbvName + entityID;
			if(entityIdNameMap.containsKey(compAbbvNameEntityIdKey)) {
				return entityIdNameMap.get(compAbbvNameEntityIdKey);
			}
			StringBuilder query = new StringBuilder();
			try
			{
				// Get a connection
				con = PoolBrokerService.getConnection();
				query.append("SELECT ABBV_NAME FROM GTP_ENTITY WHERE COMPANY_ABBV_NAME = ?");
				query.append(" AND ENTITY_ID =? ");
				stmt = con.prepareStatement(query.toString());
				stmt.setString(1, compAbbvName);
				stmt.setString(2, entityID);
				rset = stmt.executeQuery();
				if (rset.next())
				{
					if(!entityIdNameMap.containsKey(compAbbvNameEntityIdKey)) {
						entityIdNameMap.put(compAbbvName+entityID, rset.getString(1));
					}
					entityName = rset.getString(1);
				}
			}
			catch (Exception e)
			{
				GTPException.log("Error in closing resource", e);
			}
			finally
			{
				Utils.closeResources(con, stmt, rset);
			}
		}
		return entityName;
	}

	/**
	 * <p>
	 * This method retrives the error pop up window configuration based on the product.
	 * </p>
	 *
	 * @param data RunData
	 * @param productCode product code
	 * @param subProductCode sub-product code if available
	 * @return error - if error pop has configured none - if error pop is not configured
	 */
	public static String getErrorPopupDisplayMode(RunData data, String productCode,
			String subProductCode)
	{
		String errorPopUpMode = "none";
		GTPUser user = (GTPUser) data.getUser();
		ParameterKey keys = new ParameterKey();
		keys.setParm_id(Parameters.ERROR_FLOATING_WINDOW);
		keys.setCompany_id(user.getCompanyId());
		keys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
		if (StringUtils.isEmpty(productCode))
		{
			LOG.warn("No Product Code specified, Hence setting errorPopupMode to " + errorPopUpMode);
			return errorPopUpMode;
		}
		else
		{
			keys.addKey(ParameterKey.PARAMETER_KEY_1, productCode);
		}
		if (StringUtils.isEmpty(subProductCode))
		{
			keys.addKey(ParameterKey.PARAMETER_KEY_2, ParameterKey.KEY_WILDCARD);
		}
		else
		{
			keys.addKey(ParameterKey.PARAMETER_KEY_2, subProductCode);
		}
		try
		{
			List paramDataList = ParameterData.retrieveBestMatchParameterSet(keys);
			if (!paramDataList.isEmpty())
			{
				if (LOG.isDebugEnabled())
				{
					LOG.debug("able to retrive some values from the paramter");
				}
				ParameterData paramData = (ParameterData) paramDataList.get(0);
				if (paramData.getData(ParameterData.PARAMETER_DATA_1)
						.equalsIgnoreCase(BusinessCodes.N034_YES))
				{
					LOG.info("Error pop up mode is enabled");
					errorPopUpMode = "error";
				}
			}
		}
		catch (GTPException e)
		{
			LOG.error("Error while getting parameter data, setting errorPopupMode " + errorPopUpMode, e);
		}
		return errorPopUpMode;
	}

	public static String getFileName(String accountNumber, String append)
	{
		String filename = null;
		if (accountNumber.length() >= 12)
		{
			filename = accountNumber.substring(0, 4)
					+ accountNumber.substring(4, accountNumber.length() - 4).replaceAll("\\S", "X")
						+ accountNumber.substring(accountNumber.length() - 4, accountNumber.length())
						+ append;
		}
		else if ((accountNumber.length() < 12) && (accountNumber.length() >= 8))
		{
			filename = accountNumber.substring(0, 2)
					+ accountNumber.substring(2, accountNumber.length() - 2).replaceAll("\\S", "X")
						+ accountNumber.substring(accountNumber.length() - 2, accountNumber.length())
						+ append;
		}
		else if ((accountNumber.length() < 8) && (accountNumber.length() > 1))
		{
			filename = accountNumber.substring(0, accountNumber.length() - 1).replaceAll("\\S", "X")
					+ accountNumber.substring(accountNumber.length() - 1, accountNumber.length())
						+ append;
		}
		else
		{
			filename = "X" + append;
		}
		return filename;
	}

	public static String getIbanCodes() throws GTPException
	{
		// Clearing code implementation
		StringBuilder xmlString = new StringBuilder();
		ParameterKey pKeyReport = new ParameterKey();
		pKeyReport.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
		pKeyReport.setParm_id(Parameters.IBAN);
		pKeyReport.setCompany_id(ParameterKey.KEY_NOT_SET);
		String countryCurr, mandatoryIndicator = null;
		for (Iterator iteReports = ParameterData.retrieveAllParameterSet(pKeyReport)
				.iterator(); iteReports.hasNext();)
		{
			ParameterData reportParamData = (ParameterData) iteReports.next();
			countryCurr = reportParamData.getKeys().getKey(ParameterKey.PARAMETER_KEY_1)
					+ reportParamData.getKeys().getKey(ParameterKey.PARAMETER_KEY_2);
			mandatoryIndicator = reportParamData.getData(ParameterData.PARAMETER_DATA_1);
			xmlString.append("<iban_set>");
			xmlString.append("<code>").append(countryCurr).append("</code>");
			xmlString.append("<mandatoryIndicator>")
					.append(mandatoryIndicator)
					.append("</mandatoryIndicator>");
			xmlString.append("</iban_set>");
		}
		return xmlString.toString();
	}

	public static IBANValidateService getIBANValidatorInstance()
	{
		return (IBANValidateService) TurbineServices.getInstance()
				.getService(IBANValidateService.SERVICE_NAME);
	}

	/**
	 * Get Counter from IBAN (null if not possible)
	 *
	 * @param iban_act_no
	 * @return
	 */
	public static String getKeyFromIBAN(String iban_act_no)
	{
		if (iban_act_no.length() >= 27)
		{
			return iban_act_no.substring(25, 27);
		}
		return null;
	}

	/**
	 * get the legal id type from the property file
	 *
	 * @param buffer
	 */
	public static void getLegalTypes(StringBuilder buffer)
	{
		String legalIdTypes = JetspeedResources.getString("legal_id_types");
		String[] legalId;
		// split the legal ids to get list of legal ids
		buffer.append("<legal_types>");
		if (legalIdTypes.contains(";"))
		{
			legalId = legalIdTypes.split(";");
			// parse the legal id and append to xml
			for (int i = 0; i < legalId.length; i++)
			{
				buffer.append("<legal_id_type>").append(legalId[i]).append("</legal_id_type>");
			}
		}
		buffer.append("</legal_types>");
	}

	/**
	 * Get references to licenses associated to master
	 *
	 * @param refId of the master Transaction
	 * @return list of linked licenses
	 * @throws GTPException if any exception occurs while retrieving the list of linked licenses
	 */
	public static List getLinkedLicenses(String refId) throws GTPException
	{
		if (LOG.isDebugEnabled())
		{
			LOG.debug("Start: get Linked Licenses for refId is " + refId);
		}
		List result = new ArrayList();
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		StringBuilder query = new StringBuilder();
		query.append("select ")
				.append("REF_ID, LS_REF_ID")
				.append(" from ")
				.append(TechnicalResourceProvider.TABLE_PRODUCT_LS_LINK)
				.append(" where REF_ID=?")
				.append(" order by 2");
		try
		{
			// get a connection to the db
			con = PoolBrokerService.getConnection();
			// execute the query
			stmt = con.prepareStatement(query.toString());
			stmt.setString(1, refId);
			rset = stmt.executeQuery();
			while (rset.next())
			{
				List references = new ArrayList();
				references.add(rset.getString(1));
				references.add(rset.getString(2));
				result.add(references);
			}
			if (LOG.isDebugEnabled())
			{
				LOG.debug("END get Linked Licenses ");
			}
			return result;
		}
		catch (Exception e)
		{
			throw new GTPException(null, " Linked Licenses getLinkedLicenses - " + query, e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
	}

	/**
	 * Get references to licenses associated to given transaction.
	 *
	 * @param refId of the Transaction
	 * @param tnxId of the Transaction
	 * @return list of linked licenses
	 * @throws GTPException if any exception occurs while retrieving the list of linked licenses
	 */
	public static List getLinkedLicenses(String refId, String tnxId) throws GTPException
	{
		if (LOG.isDebugEnabled())
		{
			LOG.debug("Start: get Linked Licenses for refId and tnxID are " + refId + " " + tnxId);
		}
		List result = new ArrayList();
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		StringBuilder query = new StringBuilder();
		query.append("select ")
				.append("REF_ID,TNX_ID, LS_REF_ID")
				.append(" from ")
				.append(TechnicalResourceProvider.TABLE_PRODUCT_LS_LINK_TNX)
				.append(" where REF_ID=? and TNX_ID = ?")
				.append(" order by 3");
		try
		{
			// get a connection to the db
			con = PoolBrokerService.getConnection();
			// execute the query
			stmt = con.prepareStatement(query.toString());
			stmt.setString(1, refId);
			stmt.setString(2, tnxId);
			rset = stmt.executeQuery();
			while (rset.next())
			{
				List references = new ArrayList();
				references.add(rset.getString(1));
				references.add(rset.getString(2));
				references.add(rset.getString(3));
				result.add(references);
			}
			if (LOG.isDebugEnabled())
			{
				LOG.debug("END get Linked Licenses ");
			}
			return result;
		}
		catch (Exception e)
		{
			throw new GTPException(null, "Linked Licenses getLinkedLicenses - " + query, e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
	}
	
	/**
	 * Get maximum size allowed or configured per attachment from the company, which is set at customer
	 * profile level.
	 *
	 * @param companyId
	 * @return
	 * @throws GTPException
	 */
	public static Long getMaxSizePerAttachment(RunData data) throws GTPException
	{
		Long longValue = DefaultResourceProvider.FILE_UPLOAD_SIZE_PER_FILE_MAX_LIMIT;
		GTPUser user = (GTPUser) data.getUser();
		int companyId = user.getCompanyId();
		if (BusinessCodes.N010_CUSTOMER.equals(user.getCompanyType()) && (companyId > 0))
		{
			GTPCompany customerCompany = GTPSecurity.getCompany(companyId);
			if (StringUtils.isNotBlank(customerCompany.getAttachmentMaxUploadSize()))
			{
				longValue = Long.parseLong(customerCompany.getAttachmentMaxUploadSize());
			}
		}
		return longValue;
	}

	public static TextField getMasterDataForTnx(TransactionProductFile tnxFile, TextField textval,
			MasterProductFile existingFile, String productCode)
	{

		if (textval.getValue() != null)
		{
			StringBuilder xml = new StringBuilder();
			@SuppressWarnings("unused")
			int amdId = 0;
			if (DefaultResourceProvider.isSwift2018Enabled()
					&& productCode.equals(BusinessCodes.N001_LC))
			{

				LetterOfCredit temp = (LetterOfCredit) tnxFile.getProduct();
				amdId = temp.getAmd_no().getValue() != null ? temp.getAmd_no().getValue() : 0;
			}
			if (DefaultResourceProvider.isSwift2018Enabled()
					&& productCode.equals(BusinessCodes.N001_SI))
			{

				LetterOfCredit temp = (LetterOfCredit) tnxFile.getProduct();
				amdId = temp.getAmd_no().getValue() != null ? temp.getAmd_no().getValue() : 0;
			}
			if (DefaultResourceProvider.isSwift2018Enabled()
					&& (productCode.equals(BusinessCodes.N001_SR)
							|| productCode.equals(BusinessCodes.N001_EL)))
			{

				ExportLetterOfCredit temp = (ExportLetterOfCredit) tnxFile.getProduct();
				amdId = temp.getAmd_no().getValue() != null ? temp.getAmd_no().getValue() : 0;
			}
			JSONObject jsonData = XML.toJSONObject(textval.getValue());
			xml.append("<issuance>");
			if (jsonData.has("issuance")) {
				JSONObject issJson = jsonData.getJSONObject("issuance");	
				xml.append(XML.toString(issJson));
			}
			xml.append("</issuance>");

			if (jsonData.has("amendments"))
			{
				JSONObject amendJson = jsonData.getJSONObject("amendments");
				JSONArray amendArray = new JSONArray();
				if (amendJson.get("amendment") instanceof JSONArray)
					amendArray = amendJson.getJSONArray("amendment");
				else
					amendArray.put(amendJson.getJSONObject("amendment"));
				int len = amendArray.length();
				JSONArray tmpArray = amendArray;
				//MPS-88858 - To load repective amendments under events tab. Else(MPS-87131) to load all amendments in details in pending at bank tab
				if((BusinessCodes.N004_ACKNOWLEDGED).equalsIgnoreCase(tnxFile.getTnx_stat_code().getStringValue())) {
					for (int i = len - 1; i >= 0; i--) {
					    JSONObject amendObj = tmpArray.getJSONObject(i);
					    @SuppressWarnings("unused")
					    int amendSeq = 0;
					    if (amendObj.has("sequence")) {
					        amendSeq = (StringUtils.isNotBlank(amendObj.get("sequence").toString()) ? amendObj.getInt("sequence") : 0);
					    }
	
					    if (amendSeq > amdId) {
					        amendArray.remove(i);
					    }
					}
				} else {
					for (int i = 0; i < len; i++)
					{
						JSONObject amendObj = tmpArray.getJSONObject(i);
						@SuppressWarnings("unused")
						int amendSeq = 0;
						if (amendObj.has("sequence"))
						{
							amendSeq = ( StringUtils.isNotBlank(amendObj.get("sequence").toString()) ? amendObj.getInt("sequence") : 0);
						}

						/*if (amendSeq > amdId)
						{
							amendArray.remove(i);
							len=len-1;
						}*/
					}
				}
				xml.append("<amendments>");
				for (int i = 0; i < amendArray.length(); i++)
				{
					JSONObject jsonObject = amendArray.getJSONObject(i);
					xml.append("<amendment>").append(XML.toString(jsonObject)).append("</amendment>");
				}
				xml.append("</amendments>");
			}
			TextField textV = new TextField(xml.toString());
			return textV;
		}
		else
		{
			return textval;
		}

	}

	/**
	 * @param sequenceName
	 * @param numOfSequences
	 * @return
	 * @throws GTPException
	 */
	public static Queue<Integer> getNextBatchId(String sequenceName, int numOfSequences, String type)
			throws GTPException
	{
		Connection con = null;
		ResultSet rset = null;
		PreparedStatement pstmt = null;
		Queue<Integer> batchIds = new LinkedList<Integer>();
		DBAdapter dbAdapter;
		String batchQuery = TechnicalResourceProvider.EMPTY_STRING;
		try
		{
			dbAdapter = PoolBrokerService.getDBAdapter();
		}
		catch (Exception e1)
		{
			LOG.error("Error while getting DB Adaptor from Poolbroker service");
			throw new GTPException("Error in getting DB Adaptor" , e1);
		}
		String databaseAdaptor = dbAdapter.getName();
		if ("DBOracle".equals(databaseAdaptor) || "DBOracle8i".equals(databaseAdaptor)) {
			batchQuery = dbAdapter.generateSequences(sequenceName, numOfSequences);
			try
			{
				con = PoolBrokerService.getConnection();
				pstmt = con.prepareStatement(batchQuery);
				pstmt.setInt(1, numOfSequences);
				rset = pstmt.executeQuery();
				while (rset.next())
				{
					batchIds.add(rset.getInt(1));
				}
			}
			catch (Exception e)
			{
				LOG.error("Error while generating Ids");
				throw new GTPException("Error while generating Ids", e);
			}
			finally
			{
				Utils.closeResources(con, pstmt, rset);
			}
		}else {
			 for (int i = 0; i < numOfSequences; i++) {
				 if(TechnicalResourceProvider.SEQUENCE_TYPE_REFERENCE.equals(type)){
					 batchIds.add(getNextId(TechnicalResourceProvider.SEQUENCE_REFERENCE));
				 }else if(TechnicalResourceProvider.SEQUENCE_TYPE_TRANSACTION.equals(type)) {
					 batchIds.add(getNextId(TechnicalResourceProvider.SEQUENCE_TRANSACTION));
				 }		
			}
		}
		return batchIds;
	}


	/**
	 * Get a batch of IDs as String
	 *
	 * @param sequenceName
	 * @param numOfSequences
	 * @return
	 * @throws Exception
	 */
	public static Queue<String> getNextBatchStringId(String sequenceName, int numOfSequences)
			throws GTPException
	{
		Connection con = null;
		ResultSet rset = null;
		PreparedStatement pstmt = null;
		Queue<String> batchIds = new LinkedList<String>();
		StringBuilder query = new StringBuilder();
		query.append("select ").append(sequenceName).append(".nextval from dual connect by level <= ?");
		try
		{
			con = PoolBrokerService.getConnection();
			pstmt = con.prepareStatement(query.toString());
			pstmt.setInt(1, numOfSequences);
			rset = pstmt.executeQuery();
			while (rset.next())
			{
				batchIds.add(String.valueOf(rset.getInt(1)));
			}
		}
		catch (Exception e)
		{
			LOG.error("Error while generating Ids", e);
			throw new GTPException("Error while generating Ids", e);
		}
		finally
		{
			Utils.closeResources(con, pstmt, rset);
		}
		return batchIds;
	}

	/**
	 * Retrieve the next sequence of the sequence.
	 *
	 * @param sequenceName java.lang.String The sequence name.
	 * @return int
	 * @throws Exception
	 */
	public static int getNextId(String sequenceName) throws GTPException
	{
		DBAdapter dbAdapter;
		try
		{
			dbAdapter = PoolBrokerService.getDBAdapter();
		}
		catch (Exception e1)
		{
			throw new GTPException("Error in bigDecimalToAmountString", e1);
		}
		if (IDMethod.ID_BROKER.equals(dbAdapter.getIDMethodType()))
		{
			Connection connection = null;
			try
			{
				connection = PoolBrokerService.getConnection();
				return Torque.getDatabaseMap()
						.getIDBroker()
						.getIdAsInt(connection, sequenceName.toLowerCase());
			}
			catch (Exception e)
			{
				throw new GTPException("Error in bigDecimalToAmountString", e);
			}
			finally
			{
				if (connection != null)
				{
					PoolBrokerService.releaseConnection(connection);
				}
			}
		}
		if (IDMethod.SEQUENCE.equals(dbAdapter.getIDMethodType()))
		{
			Connection con = null;
			ResultSet rset = null;
			PreparedStatement pstmt = null;
			String query = dbAdapter.getSequenceSql(sequenceName);
			try
			{
				int result = -1;
				// Get a connection
				con = PoolBrokerService.getConnection();
				// Execute query
				pstmt = con.prepareStatement(query);
				rset = pstmt.executeQuery();
				if (rset.next())
				{
					// Set all values
					result = rset.getInt(1);
				}
				return result;
			}
			catch (Exception e)
			{
				GTPException.log("E10003 - Error while retrieving ID  : ", e);
				throw new GTPException(null, "E10003 - Error while retrieving ID : " + e.getMessage(),
						e);
			}
			finally
			{
				Utils.closeResources(con, pstmt, rset);
			}
		}
		throw new GTPException(null, "E10003 - Unsupported Sequence management");
	}

	/**
	 * Retrieve the next sequence of the sequence. To be used by XALAN callbacks
	 *
	 * @param sequenceName java.lang.String The sequence name.
	 * @return String
	 * @throws Exception
	 */
	public static String getNextStringId(String sequenceName) throws GTPException
	{
		try
		{
			return String.valueOf(getNextId(sequenceName));
		}
		catch (Exception e)
		{
			throw new GTPException("Error in getNextStringId", e);
		}
	}

	/**
	 * Returns a string composed with day(2)+month(2)+year(4) according to the timezone of the user.
	 *
	 * @param java.lang.String
	 * @return java.lang.String
	 */
	public static String getNiceDateDDMMYYYY(String userTimezone)
	{
		String timezone = (userTimezone != null) ? userTimezone : DefaultResourceProvider.TIMEZONE;
		Calendar theCalendar = Calendar.getInstance(
				TimeZone.getTimeZone(timezone),
					new Locale(DefaultResourceProvider.LANGUAGE, ""));
		String day = Integer.toString((theCalendar.get(Calendar.DAY_OF_MONTH)));
		if (theCalendar.get(Calendar.DAY_OF_MONTH) < 10)
		{
			day = "0" + day;
		}
		String month = Integer.toString(theCalendar.get(Calendar.MONTH) + 1);
		if ((theCalendar.get(Calendar.MONTH) + 1) < 10)
		{
			month = "0" + month;
		}
		String year = Integer.toString(theCalendar.get(Calendar.YEAR));
		StringBuilder buffer = new StringBuilder().append(day).append(month).append(year);
		return buffer.toString();
	}

	/**
	 * Return a string according to the timezone of the user. Creation date: (6/07/00 2:33:09 PM)
	 *
	 * @param java.lang.String
	 * @param boolean
	 * @return java.lang.String
	 * @exception java.lang.Exception<br>
	 */
	public static String getNiceDateTime(String userLanguage, boolean SetDay)
	{
		int IsSetDay = 0;
		// Default language
		String language = (userLanguage != null) ? userLanguage : DefaultResourceProvider.LANGUAGE;
		if (!SetDay)
		{
			IsSetDay = 1;
		}
		return DateFormat.getDateTimeInstance(IsSetDay, 2, new Locale(language, EMPTY_STRING))
				.format(new Date());
	}

	/**
	 * Return a string composed with year(4)+month(2)+day(2) according to the timezone of the user.
	 * Creation date: (6/07/00 2:33:09 PM)
	 *
	 * @param java.lang.String
	 * @return java.lang.String
	 * @exception java.lang.Exception<br>
	 */
	public static String getNiceDateYYYYMMDD(String userTimezone)
	{
		String timezone = (userTimezone != null) ? userTimezone : DefaultResourceProvider.TIMEZONE;
		Calendar theCalendar = Calendar.getInstance(
				TimeZone.getTimeZone(timezone),
					new Locale(DefaultResourceProvider.LANGUAGE, ""));
		String day = String.valueOf(theCalendar.get(Calendar.DAY_OF_MONTH));
		if (theCalendar.get(Calendar.DAY_OF_MONTH) < 10)
		{
			day = "0" + day;
		}
		String month = String.valueOf(theCalendar.get(Calendar.MONTH) + 1);
		if ((theCalendar.get(Calendar.MONTH) + 1) < 10)
		{
			month = "0" + month;
		}
		String year = Integer.toString(theCalendar.get(Calendar.YEAR));
		StringBuilder buffer = new StringBuilder().append(year).append(month).append(day);
		return buffer.toString();
	}
	
	public static String getDateFormatYYYYMMDD(String date) throws ParseException
	{
		SimpleDateFormat formatter = new SimpleDateFormat(YYYYMMDD_DATE_FORMAT);
		Date d1 = new SimpleDateFormat(INTERNAL_DATE_FORMAT).parse(date);
        return (formatter.format(d1));
	}

	/**
	 * @param date
	 * @return
	 */
	public static String getDateFormatMMddyyyy(Date date)
	{
		SimpleDateFormat formatter = new SimpleDateFormat(MMDDYYY_DATE_FORMAT);
		return (formatter.format(date));

	}

	/**
	 * @param date
	 * @return
	 * @throws ParseException
	 */
	public static String getDateFormatMMddyyyyNextMonth(Date date) throws ParseException
	{
		SimpleDateFormat formatter = new SimpleDateFormat(MMDDYYY_DATE_FORMAT);
		final Date curdate = formatter.parse(formatter.format(date));
		final Calendar calendar = Calendar.getInstance();
		calendar.setTime(curdate);
		calendar.add(Calendar.MONTH, 1);
		return formatter.format(calendar.getTime());

	}
	
	/**
	 * Retrieve option value based on productcode, subproductcode and mode
	 *
	 * @param productCode
	 * @param subProductCode
	 * @param mode
	 * @return
	 */
	public static String getOptionValueForSubProductCode(String productCode, String subProductCode,
			String mode)
	{
		StringBuilder optionValue = new StringBuilder();
		if ((!StringUtils.isEmpty(subProductCode)))
		{
			optionValue.append(
					TechnicalResourceProvider.getTechnicalResource(
							productCode.toUpperCase() + "_" + subProductCode.toUpperCase() + "_OPTION"));
		}
		if (optionValue.length() == 0)
		{
			optionValue.append(
					TechnicalResourceProvider
							.getTechnicalResource(productCode.toUpperCase() + "_OPTION"));
		}
		if (BusinessCodes.N001_TF.equals(productCode))
		{
			optionValue.append("_").append(mode);
		}
		return optionValue.toString();
	}

	public static String getOptionValueForSubTnxTypeCode(String productCode, String subTnxTypeCode,
			String mode)
	{
		StringBuilder optionValue = new StringBuilder();
		if ((!StringUtils.isEmpty(subTnxTypeCode)))
		{
			optionValue.append(
					TechnicalResourceProvider.getTechnicalResource(
							productCode.toUpperCase() + "_" + subTnxTypeCode.toUpperCase() + "_OPTION"));
		}
		if (optionValue.length() == 0)
		{
			optionValue.append(
					TechnicalResourceProvider
							.getTechnicalResource(productCode.toUpperCase() + "_OPTION"));
		}
		return optionValue.toString();
	}

	public static String getParamaterName(RunData data, String paramName)
	{
		return data.getParameters().get(paramName);
	}

	public static ParameterData getParamDataForGuarantees(String branchCode, int compId, String paramId,
			String Gteename) throws GTPException
	{
		ParameterKey pKey = new ParameterKey();
		pKey.setBrch_code(branchCode);
		pKey.setCompany_id(compId);
		pKey.setParm_id(paramId);
		pKey.addKey(ParameterKey.PARAMETER_KEY_1, Gteename);
		ParameterData pData = new ParameterData(pKey);
		return pData;
	}

	/**
	 * Sets the <code>{@link Map}</code> dictionary, with {@link Parameters#NARRATIVE_FIELD_SIZE}, which shall be used in XSL
	 * file to set maximum allowed characters for a column, and maximum rows allowed for the field
	 * in-context.
	 * 
	 * @param dic {@link Map}
	 * @param scratchFile
	 * @param data
	 * @throws GTPException
	 */
	public static void getProductNarrativeFieldMaxLinesConfiguration(Map dic,
			TransactionProductFile scratchFile, RunData data) throws GTPException
	{
		ParameterKey keys = new ParameterKey();
		keys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
		keys.setParm_id(Parameters.NARRATIVE_FIELD_SIZE);
		keys.setCompany_id(ParameterKey.KEY_NOT_SET);
		keys.addKey(ParameterKey.PARAMETER_KEY_1, scratchFile.getProduct_code().getValue());
		String advSendMode = TechnicalResourceProvider.EMPTY_STRING;
		if (scratchFile instanceof LetterOfCreditFile)
		{
			advSendMode = ((LetterOfCreditFile) scratchFile).getLetterOfCredit()
					.getAdv_send_mode()
					.getStringValue();
		}
		else if (scratchFile instanceof StandbyIssuedFile)
		{
			advSendMode = ((StandbyIssuedFile) scratchFile).getLetterOfCredit()
					.getAdv_send_mode()
					.getStringValue();
		}
		String advSendModeValue = BusinessCodes.N018_SWIFT.equals(advSendMode) ? BusinessCodes.N018_SWIFT
				: TechnicalResourceProvider.VALUE_NOT_SET;
		for (Iterator itr = ParameterData.retrieveBestMatchParameterSet(keys).iterator(); itr.hasNext();)
		{
			ParameterData paramData = (ParameterData) itr.next();
			if (advSendModeValue.equals(paramData.getKeys().getKey(ParameterKey.PARAMETER_KEY_3))) {
				dic.put(
						paramData.getData(ParameterData.PARAMETER_DATA_2),
							paramData.getData(ParameterData.PARAMETER_DATA_1));
				    if(!"**".equals(paramData.getData(ParameterData.PARAMETER_DATA_1))) {
					dic.put(
							paramData.getData(ParameterData.PARAMETER_DATA_2) + "_cols",
								paramData.getData(ParameterData.PARAMETER_DATA_1));
					}
					if(!"**".equals(paramData.getData(ParameterData.PARAMETER_DATA_3))) {
					dic.put(
							paramData.getData(ParameterData.PARAMETER_DATA_2) + "_rows",
								paramData.getData(ParameterData.PARAMETER_DATA_3));
					}
					if(!"**".equals(paramData.getData(ParameterData.PARAMETER_DATA_4))) {
					dic.put(
							paramData.getData(ParameterData.PARAMETER_DATA_2) + "_maxlength",
								paramData.getData(ParameterData.PARAMETER_DATA_4));
					}
			}	
		}
	}

	/**
	 * Prepares a Map of Prepared Statements or retrieves prepared statement if already exist
	 *
	 * @param psMap
	 * @throws SQLException
	 */
	public static PreparedStatement getPreparedStatementFromMap(Connection con,
			Map<String, PreparedStatement> psMap, String sqlIdentifier) throws GTPException
	{
		PreparedStatement psmt; // NOPMD
		psmt = psMap.get(sqlIdentifier);
		if (psmt == null)
		{
			try
			{
				psmt = con.prepareStatement(sqlIdentifier);
			}
			catch (SQLException e)
			{
				LOG.error("Error while getting Prepared Statement");
				throw new GTPException("Error while getting Prepared Statement", e);
			}
			psMap.put(sqlIdentifier, psmt);
		}
		return psmt;
	}

	// FX Bank Parameters fetches and prepare the xml
	public static StringBuilder getProductsFXBankParameters(RunData data, String productCode,
			String subProductCode) throws GTPException
	{
		StringBuilder fxBankParamXML = new StringBuilder();
		if ((productCode == null) || !(productCode.length() > 0))
		{
			LOG.debug("Build FX xml - Product Code is null or empty.");
			return fxBankParamXML;
		}
		fxBankParamXML.append("<fx_product>");
		GTPUser user = (GTPUser) data.getUser();
		GTPCompany usercompany = GTPSecurity.getCompany(user.getCompany_abbv_name());
		CompanySet attachedBanks = GTPSecurity.getRelations(usercompany);
		Iterator itr = attachedBanks.elements();
		while (itr.hasNext())
		{
			GTPCompany attachedbank = (GTPCompany) itr.next();
			String attachedCompanyId = attachedbank.getIdAsString();
			ParameterKey keys = new ParameterKey();
			keys.setCompany_id(attachedCompanyId);
			keys.setParm_id(Parameters.FX);
			keys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
			keys.addKey(ParameterKey.PARAMETER_KEY_1, Utils.FX_ASSIGN_PRODUCTS);
			keys.addKey(ParameterKey.PARAMETER_KEY_2, productCode);
			if (!"".equals(productCode))
			{
				keys.addKey(ParameterKey.PARAMETER_KEY_3, subProductCode);
			}
			List paramDataList1 = ParameterData.retrieveBestMatchParameterSet(keys);
			if (!paramDataList1.isEmpty())
			{
				List paramDataList2;
				ParameterData param;
				LOG.debug("Build FX xml -" + Utils.FX_ASSIGN_PRODUCTS + ": Configured");
				param = (ParameterData) paramDataList1.get(0);
				if (BusinessCodes.N034_YES.equals(param.getData(ParameterData.PARAMETER_DATA_1)))
				{
					LOG.debug(
							"Build FX xml -FX enabled for the product code: "
									+ productCode
										+ "and sub product code: "
										+ subProductCode);
					fxBankParamXML.append("<name>");
					fxBankParamXML.append(attachedbank.getAbbv_name());
					fxBankParamXML.append("</name>");
					if ((subProductCode != null)
							&& (!"**".equals(subProductCode))
								&& (subProductCode.length() > 0))
					{
						fxBankParamXML.append("<sub_product_name>");
						fxBankParamXML.append(subProductCode);
						fxBankParamXML.append("</sub_product_name>");
					}
					else
					{
						fxBankParamXML.append("<sub_product_name>");
						fxBankParamXML.append(productCode);
						fxBankParamXML.append("</sub_product_name>");
					}
					fxBankParamXML.append("<fx_assign_products>");
					fxBankParamXML.append(param.getData(ParameterData.PARAMETER_DATA_1));
					fxBankParamXML.append("</fx_assign_products>");
					keys.remove(ParameterKey.PARAMETER_KEY_1);
					keys.addKey(ParameterKey.PARAMETER_KEY_1, Utils.FX_NBR_CONTRACT);
					ParameterData.retrieveBestMatchParameterSet(keys);
					keys.remove(ParameterKey.PARAMETER_KEY_1);
					keys.addKey(ParameterKey.PARAMETER_KEY_1, Utils.FX_NBR_CONTRACT);
					paramDataList2 = ParameterData.retrieveBestMatchParameterSet(keys);
					if (!paramDataList2.isEmpty())
					{
						param = (ParameterData) paramDataList2.get(0);
						String minContracts = param.getData(ParameterData.PARAMETER_DATA_1);
						String maxContracts = param.getData(ParameterData.PARAMETER_DATA_2);
						fxBankParamXML.append("<fx_nbr_contract>");
						fxBankParamXML.append("<max_nbr_contracts>");
						fxBankParamXML.append(minContracts);
						fxBankParamXML.append("</max_nbr_contracts>");
						fxBankParamXML.append("<amt_utilise_ind>");
						fxBankParamXML.append(maxContracts);
						fxBankParamXML.append("</amt_utilise_ind>");
						fxBankParamXML.append("</fx_nbr_contract>");
						LOG.debug(
								"Build FX xml -"
										+ Utils.FX_NBR_CONTRACT
											+ ": Configured with Min Nbr Contracts:"
											+ minContracts
											+ "and Max Nbr Contracts:"
											+ maxContracts);
					}
					keys.remove(ParameterKey.PARAMETER_KEY_1);
					keys.addKey(ParameterKey.PARAMETER_KEY_1, Utils.FX_TOLERANCE_RATE);
					paramDataList2 = ParameterData.retrieveBestMatchParameterSet(keys);
					if (!paramDataList2.isEmpty())
					{
						param = (ParameterData) paramDataList2.get(0);
						String toleranceIndicator = param.getData(ParameterData.PARAMETER_DATA_1);
						String tolerancePercentage = param.getData(ParameterData.PARAMETER_DATA_2);
						fxBankParamXML.append("<fx_tolerance_rate>");
						fxBankParamXML.append("<tolerance_disp_ind>");
						fxBankParamXML.append(toleranceIndicator);
						fxBankParamXML.append("</tolerance_disp_ind>");
						fxBankParamXML.append("<tolerance_percentage>");
						fxBankParamXML.append(tolerancePercentage);
						fxBankParamXML.append("</tolerance_percentage>");
						fxBankParamXML.append("</fx_tolerance_rate>");
						LOG.debug(
								"Build FX xml -"
										+ Utils.FX_TOLERANCE_RATE
											+ ": Configured with tolerance display :"
											+ toleranceIndicator
											+ "and tolerance percentage:"
											+ tolerancePercentage);
					}
					keys.addKey(ParameterKey.PARAMETER_KEY_1, Utils.FX_BOARD_RATE);
					keys.addKey(ParameterKey.PARAMETER_KEY_2, ParameterData.DATA_NOT_SET);
					paramDataList2 = ParameterData.retrieveBestMatchParameterSet(keys);
					fxBankParamXML.append("<fx_board_rate>");
					for (int i = 0; i < paramDataList2.size(); i++)
					{
						param = (ParameterData) paramDataList2.get(i);
						String currency = param.getKeys().getKey(ParameterKey.PARAMETER_KEY_2);
						if (BusinessCodes.N034_YES
								.equalsIgnoreCase(param.getData(ParameterData.PARAMETER_DATA_3)))
						{
							fxBankParamXML.append("<board_rate_currency>");
							String minRange = param.getData(ParameterData.PARAMETER_DATA_1);
							String maxRange = param.getData(ParameterData.PARAMETER_DATA_2);
							fxBankParamXML.append("<currency_code>");
							fxBankParamXML.append(currency);
							fxBankParamXML.append("</currency_code>");
							fxBankParamXML.append("<board_rate_flag>");
							fxBankParamXML.append(param.getData(ParameterData.PARAMETER_DATA_3));
							fxBankParamXML.append("</board_rate_flag>");
							fxBankParamXML.append("<min_amt>");
							fxBankParamXML.append(minRange);
							fxBankParamXML.append("</min_amt>");
							fxBankParamXML.append("<max_amt>");
							fxBankParamXML.append(maxRange);
							fxBankParamXML.append("</max_amt>");
							fxBankParamXML.append("</board_rate_currency>");
							LOG.debug(
									"Build FX xml -"
											+ Utils.FX_BOARD_RATE
												+ ": Configured for the currencies with Min Range:"
												+ minRange
												+ " and Max Range:"
												+ maxRange);
						}
						else
						{
							LOG.debug(
									"Build FX xml -"
											+ Utils.FX_BOARD_RATE
												+ ": is not allowed(i.e 'N') for currency"
												+ currency);
						}
					}
					fxBankParamXML.append("</fx_board_rate>");
					keys.addKey(ParameterKey.PARAMETER_KEY_1, Utils.FX_CONTRACT_OPT);
					keys.addKey(ParameterKey.PARAMETER_KEY_2, ParameterData.DATA_NOT_SET);
					paramDataList2 = ParameterData.retrieveBestMatchParameterSet(keys);
					fxBankParamXML.append("<fx_contract_opt>");
					for (int i = 0; i < paramDataList2.size(); i++)
					{
						param = (ParameterData) paramDataList2.get(i);
						String currency = param.getKeys().getKey(ParameterKey.PARAMETER_KEY_2);
						if (BusinessCodes.N034_YES
								.equalsIgnoreCase(param.getData(ParameterData.PARAMETER_DATA_3)))
						{
							String minRange = param.getData(ParameterData.PARAMETER_DATA_1);
							String maxRange = param.getData(ParameterData.PARAMETER_DATA_2);
							fxBankParamXML.append("<contract_opt_currency>");
							fxBankParamXML.append("<currency_code>");
							fxBankParamXML.append(currency);
							fxBankParamXML.append("</currency_code>");
							fxBankParamXML.append("<contract_opt_flag>");
							fxBankParamXML.append(param.getData(ParameterData.PARAMETER_DATA_3));
							fxBankParamXML.append("</contract_opt_flag>");
							fxBankParamXML.append("<min_amt>");
							fxBankParamXML.append(minRange);
							fxBankParamXML.append("</min_amt>");
							fxBankParamXML.append("<max_amt>");
							fxBankParamXML.append(maxRange);
							fxBankParamXML.append("</max_amt>");
							fxBankParamXML.append("</contract_opt_currency>");
							LOG.debug(
									"Build FX xml -"
											+ Utils.FX_CONTRACT_OPT
												+ ": Configured for the currencies with Min Range:"
												+ minRange
												+ " and Max Range:"
												+ maxRange);
						}
						else
						{
							LOG.debug(
									"Build FX xml -"
											+ Utils.FX_CONTRACT_OPT
												+ ": is not allowed(i.e 'N') for currency"
												+ currency);
						}
					}
					fxBankParamXML.append("</fx_contract_opt>");
				}
				else
				{
					LOG.debug(
							"Build FX xml -FX Configured but not enabled for product code: "
									+ productCode
										+ "and sub product code: "
										+ subProductCode);
				}
			}
			else
			{
				LOG.debug("Build FX xml -FX not Configured");
				fxBankParamXML.append("<name>");
				fxBankParamXML.append(attachedbank.getAbbv_name());
				fxBankParamXML.append("</name>");
				if ((subProductCode != null) && (subProductCode.length() > 0))
				{
					fxBankParamXML.append("<sub_product_name>");
					fxBankParamXML.append(subProductCode);
					fxBankParamXML.append("</sub_product_name>");
				}
				else
				{
					fxBankParamXML.append("<sub_product_name>");
					fxBankParamXML.append(LargeParameterData.DATA_NOT_SET);
					fxBankParamXML.append("</sub_product_name>");
				}
				fxBankParamXML.append("<fx_assign_products>");
				fxBankParamXML.append(BusinessCodes.N034_NO);
				fxBankParamXML.append("</fx_assign_products>");
			}
		}
		fxBankParamXML.append("</fx_product>");
		return fxBankParamXML;
	}

	public static StringBuilder getProductsFXBankParametersForMultiBank(RunData data, String productCode,
			String subProductCode) throws GTPException
	{
		return getProductsFXBankParametersForMultiBank(data.getUser(), productCode, subProductCode);
	}

	// FX Bank Parameters fetches and prepare the xml
	public static StringBuilder getProductsFXBankParametersForMultiBank(User userData,
			String productCode, String subProductCode) throws GTPException
	{
		StringBuilder fxBankParamXML = new StringBuilder();
		if ((productCode == null) || !(productCode.length() > 0))
		{
			LOG.debug("Build FX xml - Product Code is null or empty.");
			return fxBankParamXML;
		}
		GTPUser user = (GTPUser) userData;
		GTPCompany usercompany = GTPSecurity.getCompany(user.getCompany_abbv_name());
		CompanySet attachedBanks = GTPSecurity.getRelations(usercompany);
		fxBankParamXML.append("<fx_bank_product_details>");
		fxBankParamXML.append("<fx_sub_product_name>")
				.append(subProductCode)
				.append("</fx_sub_product_name>");
		Iterator itr = attachedBanks.elements();
		while (itr.hasNext())
		{
			fxBankParamXML.append("<fx_bank_properties>");
			GTPCompany attachedbank = (GTPCompany) itr.next();
			String attachedCompanyId = attachedbank.getIdAsString();
			ParameterKey keys = new ParameterKey();
			keys.setCompany_id(attachedCompanyId);
			keys.setParm_id(Parameters.FX);
			keys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
			keys.addKey(ParameterKey.PARAMETER_KEY_1, Utils.FX_ASSIGN_PRODUCTS);
			keys.addKey(ParameterKey.PARAMETER_KEY_2, productCode);
			if (!"".equals(productCode))
			{
				keys.addKey(ParameterKey.PARAMETER_KEY_3, subProductCode);
			}
			List paramDataList1 = ParameterData.retrieveBestMatchParameterSet(keys);
			if (!paramDataList1.isEmpty())
			{
				List paramDataList2;
				ParameterData param;
				LOG.debug("Build FX xml -" + Utils.FX_ASSIGN_PRODUCTS + ": Configured");
				param = (ParameterData) paramDataList1.get(0);
				if (BusinessCodes.N034_YES.equals(param.getData(ParameterData.PARAMETER_DATA_1)))
				{
					LOG.debug(
							"Build FX xml -FX enabled for the product code: "
									+ productCode
										+ "and sub product code: "
										+ subProductCode);
					fxBankParamXML.append("<name>");
					fxBankParamXML.append(attachedbank.getAbbv_name());
					fxBankParamXML.append("</name>");
					if ((subProductCode != null)
							&& (!"**".equals(subProductCode))
								&& (subProductCode.length() > 0))
					{
						fxBankParamXML.append("<sub_product_name>");
						fxBankParamXML.append(subProductCode);
						fxBankParamXML.append("</sub_product_name>");
					}
					else
					{
						fxBankParamXML.append("<sub_product_name>");
						fxBankParamXML.append(productCode);
						fxBankParamXML.append("</sub_product_name>");
					}
					fxBankParamXML.append("<fx_assign_products>");
					fxBankParamXML.append(param.getData(ParameterData.PARAMETER_DATA_1));
					fxBankParamXML.append("</fx_assign_products>");
					keys.remove(ParameterKey.PARAMETER_KEY_1);
					keys.addKey(ParameterKey.PARAMETER_KEY_1, Utils.FX_NBR_CONTRACT);
					ParameterData.retrieveBestMatchParameterSet(keys);
					keys.remove(ParameterKey.PARAMETER_KEY_1);
					keys.addKey(ParameterKey.PARAMETER_KEY_1, Utils.FX_NBR_CONTRACT);
					paramDataList2 = ParameterData.retrieveBestMatchParameterSet(keys);
					if (!paramDataList2.isEmpty())
					{
						param = (ParameterData) paramDataList2.get(0);
						String minContracts = param.getData(ParameterData.PARAMETER_DATA_1);
						String maxContracts = param.getData(ParameterData.PARAMETER_DATA_2);
						fxBankParamXML.append("<fx_nbr_contract>");
						fxBankParamXML.append("<max_nbr_contracts>");
						fxBankParamXML.append(minContracts);
						fxBankParamXML.append("</max_nbr_contracts>");
						fxBankParamXML.append("<amt_utilise_ind>");
						fxBankParamXML.append(maxContracts);
						fxBankParamXML.append("</amt_utilise_ind>");
						fxBankParamXML.append("</fx_nbr_contract>");
						LOG.debug(
								"Build FX xml -"
										+ Utils.FX_NBR_CONTRACT
											+ ": Configured with Min Nbr Contracts:"
											+ minContracts
											+ "and Max Nbr Contracts:"
											+ maxContracts);
					}
					keys.remove(ParameterKey.PARAMETER_KEY_1);
					keys.addKey(ParameterKey.PARAMETER_KEY_1, Utils.FX_TOLERANCE_RATE);
					paramDataList2 = ParameterData.retrieveBestMatchParameterSet(keys);
					if (!paramDataList2.isEmpty())
					{
						param = (ParameterData) paramDataList2.get(0);
						String toleranceIndicator = param.getData(ParameterData.PARAMETER_DATA_1);
						String tolerancePercentage = param.getData(ParameterData.PARAMETER_DATA_2);
						fxBankParamXML.append("<fx_tolerance_rate>");
						fxBankParamXML.append("<tolerance_disp_ind>");
						fxBankParamXML.append(toleranceIndicator);
						fxBankParamXML.append("</tolerance_disp_ind>");
						fxBankParamXML.append("<tolerance_percentage>");
						fxBankParamXML.append(tolerancePercentage);
						fxBankParamXML.append("</tolerance_percentage>");
						fxBankParamXML.append("</fx_tolerance_rate>");
						LOG.debug(
								"Build FX xml -"
										+ Utils.FX_TOLERANCE_RATE
											+ ": Configured with tolerance display :"
											+ toleranceIndicator
											+ "and tolerance percentage:"
											+ tolerancePercentage);
					}
					keys.addKey(ParameterKey.PARAMETER_KEY_1, Utils.FX_BOARD_RATE);
					keys.addKey(ParameterKey.PARAMETER_KEY_2, ParameterData.DATA_NOT_SET);
					paramDataList2 = ParameterData.retrieveBestMatchParameterSet(keys);
					fxBankParamXML.append("<fx_board_rate>");
					for (int i = 0; i < paramDataList2.size(); i++)
					{
						param = (ParameterData) paramDataList2.get(i);
						String currency = param.getKeys().getKey(ParameterKey.PARAMETER_KEY_2);
						if (BusinessCodes.N034_YES
								.equalsIgnoreCase(param.getData(ParameterData.PARAMETER_DATA_3)))
						{
							fxBankParamXML.append("<board_rate_currency>");
							String minRange = param.getData(ParameterData.PARAMETER_DATA_1);
							String maxRange = param.getData(ParameterData.PARAMETER_DATA_2);
							fxBankParamXML.append("<currency_code>");
							fxBankParamXML.append(currency);
							fxBankParamXML.append("</currency_code>");
							fxBankParamXML.append("<board_rate_flag>");
							fxBankParamXML.append(param.getData(ParameterData.PARAMETER_DATA_3));
							fxBankParamXML.append("</board_rate_flag>");
							fxBankParamXML.append("<min_amt>");
							fxBankParamXML.append(minRange);
							fxBankParamXML.append("</min_amt>");
							fxBankParamXML.append("<max_amt>");
							fxBankParamXML.append(maxRange);
							fxBankParamXML.append("</max_amt>");
							fxBankParamXML.append("</board_rate_currency>");
							LOG.debug(
									"Build FX xml -"
											+ Utils.FX_BOARD_RATE
												+ ": Configured for the currencies with Min Range:"
												+ minRange
												+ " and Max Range:"
												+ maxRange);
						}
						else
						{
							LOG.debug(
									"Build FX xml -"
											+ Utils.FX_BOARD_RATE
												+ ": is not allowed(i.e 'N') for currency"
												+ currency);
						}
					}
					fxBankParamXML.append("</fx_board_rate>");
					keys.addKey(ParameterKey.PARAMETER_KEY_1, Utils.FX_CONTRACT_OPT);
					keys.addKey(ParameterKey.PARAMETER_KEY_2, ParameterData.DATA_NOT_SET);
					paramDataList2 = ParameterData.retrieveBestMatchParameterSet(keys);
					fxBankParamXML.append("<fx_contract_opt>");
					for (int i = 0; i < paramDataList2.size(); i++)
					{
						param = (ParameterData) paramDataList2.get(i);
						String currency = param.getKeys().getKey(ParameterKey.PARAMETER_KEY_2);
						if (BusinessCodes.N034_YES
								.equalsIgnoreCase(param.getData(ParameterData.PARAMETER_DATA_3)))
						{
							String minRange = param.getData(ParameterData.PARAMETER_DATA_1);
							String maxRange = param.getData(ParameterData.PARAMETER_DATA_2);
							fxBankParamXML.append("<contract_opt_currency>");
							fxBankParamXML.append("<currency_code>");
							fxBankParamXML.append(currency);
							fxBankParamXML.append("</currency_code>");
							fxBankParamXML.append("<contract_opt_flag>");
							fxBankParamXML.append(param.getData(ParameterData.PARAMETER_DATA_3));
							fxBankParamXML.append("</contract_opt_flag>");
							fxBankParamXML.append("<min_amt>");
							fxBankParamXML.append(minRange);
							fxBankParamXML.append("</min_amt>");
							fxBankParamXML.append("<max_amt>");
							fxBankParamXML.append(maxRange);
							fxBankParamXML.append("</max_amt>");
							fxBankParamXML.append("</contract_opt_currency>");
							LOG.debug(
									"Build FX xml -"
											+ Utils.FX_CONTRACT_OPT
												+ ": Configured for the currencies with Min Range:"
												+ minRange
												+ " and Max Range:"
												+ maxRange);
						}
						else
						{
							LOG.debug(
									"Build FX xml -"
											+ Utils.FX_CONTRACT_OPT
												+ ": is not allowed(i.e 'N') for currency"
												+ currency);
						}
					}
					fxBankParamXML.append("</fx_contract_opt>");
				}
				else
				{
					LOG.debug(
							"Build FX xml -FX Configured but not enabled for product code: "
									+ productCode
										+ "and sub product code: "
										+ subProductCode);
				}
			}
			else
			{
				LOG.debug("Build FX xml -FX not Configured");
				fxBankParamXML.append("<name>");
				fxBankParamXML.append(attachedbank.getAbbv_name());
				fxBankParamXML.append("</name>");
				if ((subProductCode != null) && (subProductCode.length() > 0))
				{
					fxBankParamXML.append("<sub_product_name>");
					fxBankParamXML.append(subProductCode);
					fxBankParamXML.append("</sub_product_name>");
				}
				else
				{
					fxBankParamXML.append("<sub_product_name>");
					fxBankParamXML.append(LargeParameterData.DATA_NOT_SET);
					fxBankParamXML.append("</sub_product_name>");
				}
				fxBankParamXML.append("<fx_assign_products>");
				fxBankParamXML.append(BusinessCodes.N034_NO);
				fxBankParamXML.append("</fx_assign_products>");
			}
			fxBankParamXML.append("</fx_bank_properties>");
		}
		fxBankParamXML.append("</fx_bank_product_details>");
		return fxBankParamXML;
	}

	/**
	 * Get the send and verify permissions for all products for a user
	 * 
	 * @param productCode
	 * @param userACL
	 * @return the send and verify permissions for all products for a user
	 */
	public static List<String> getProductsSendVerifyPermissions(String productCode,
			GTPAccessControlList userACL)
	{
		List<String> permissionList = new ArrayList<String>();
		for (Iterator iterator = userACL.getPermissions().elements(); iterator.hasNext();)
		{
			String permissionName = ((GTPPermission) iterator.next()).getName();
			if (permissionName.startsWith(productCode)
					&& (permissionName.contains("send") || permissionName.contains("verify")))
			{
				permissionList.add(permissionName);
			}
		}
		return permissionList;
	}

	/**
	 * get the random numbers
	 *
	 * @param start start range of random number
	 * @param end end range of random number
	 * @param maxNumbers maximum numbers of random numbers to be generated
	 * @return
	 */
	public static final Set getRandomNumber(int start, int end, int maxNumbers)
	{
		Set uniqueSet = new TreeSet();
		Random random;
		try
		{
			random = SecureRandom.getInstanceStrong();
			while (uniqueSet.size() < maxNumbers)
			{
				generateRandomInteger(start, end, random, uniqueSet);
			}
		}
		catch (NoSuchAlgorithmException e)
		{
			LOG.warn("No such Alogorithm", e);
		}
		return uniqueSet;
	}

	public static Map<String, List<String>> getReferenceCompanyMap(List<String> references,
			String bankAbbvName)
	{
		if (LOG.isDebugEnabled())
		{
			LOG.debug("Start: get Linked Licenses for refId is ");
		}
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		Map<String, List<String>> resultMap = new HashMap<String, List<String>>();
		try
		{
			con = PoolBrokerService.getConnection();
			// execute the query
			StringBuilder sql = new StringBuilder(
					SQL_QUERY_REFERENCE_CUSTOMERID_FROM_REFERENCE_LIST_AND_BANK);
			String inPlaceHolders = Utils.preparePlaceHolders(references.size());
			if (!inPlaceHolders.isEmpty()){
			sql.append(" AND REFERENCE IN ");
			sql.append(" (");
			sql.append(inPlaceHolders);
			sql.append(") ");
			}
			stmt = con.prepareStatement(sql.toString());
			stmt.setString(1, bankAbbvName);
			if (!inPlaceHolders.isEmpty()){
			int bindIndex = 2;
			for (String customerReference : references)
			{
				stmt.setString(bindIndex++, customerReference);
			}}
			rset = stmt.executeQuery();
			while (rset.next())
			{
				if (resultMap.containsKey(rset.getString(1)))
				{
					List<String> existingList = resultMap.get(rset.getString(1));
					existingList.add(rset.getString(2));
					resultMap.put(rset.getString(1), existingList);
				}
				else
				{
					List<String> newList = new ArrayList<String>();
					newList.add(rset.getString(2));
					resultMap.put(rset.getString(1), newList);
				}
			}
		}
		catch (Exception e)
		{
			LOG.info("Error occured", e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
		return resultMap;
	}

	/**
	 * Get option from the parameter data
	 *
	 * @param Product Code
	 * @param Sub Product Code
	 * @param Tnx Type Code
	 * @throws GTPException
	 */
	public static String getReviewDetailsOption(String prodCode, String subProdCode, String tnxTypeCode,
			String prodStatCode) throws GTPException
	{
		String option = BindingCodesResourceProvider.OPTION_SUMMARY;
		ParameterKey pkey = new ParameterKey();
		pkey.setParm_id(Parameters.REPORTING_OPTION);
		pkey.setCompany_id(ParameterKey.KEY_WILDCARD);
		pkey.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
		pkey.addKey(ParameterKey.PARAMETER_KEY_1, prodCode);
		pkey.addKey(
				ParameterKey.PARAMETER_KEY_2,
					subProdCode != null ? subProdCode : BusinessCodes.N047_WILDCARD);
		pkey.addKey(ParameterKey.PARAMETER_KEY_3, tnxTypeCode);
		pkey.addKey(ParameterKey.PARAMETER_KEY_4, prodStatCode);
		ParameterData pData = new ParameterData(pkey);
		if (pData.match)
		{
			option = pData.getData(ParameterData.PARAMETER_DATA_1);
		}
		return option;
	}

	public static String getRoleId(String roleName) throws DataBackendException, UnknownEntityException
	{
		GTPRole role = GTPSecurity.getRole(roleName);
		Integer roleId = role.getId();
		return roleId.toString();
	}

	/**
	 * Retrieve Screen Name name form the database from productcode and subproductcode
	 *
	 * @param productCode
	 * @param subProductCode
	 * @return
	 */
	public static String getScreenName(String productCode, String subProductCode)
	{
		String screenName = null;
		if (!StringUtils.isEmpty(productCode) && DefaultResourceProvider.isSwift2019Enabled())
		{
			if (BusinessCodes.N001_BG.equals(productCode))
			{
				productCode = BusinessCodes.N001_IU;
			}
			else if (BusinessCodes.N001_BR.equals(productCode))
			{
				productCode = BusinessCodes.N001_RU;
			}

		}
		if ((!StringUtils.isEmpty(subProductCode)))
		{
			screenName = TechnicalResourceProvider.getTechnicalResource(
					productCode.toUpperCase() + "_" + subProductCode.toUpperCase() + "_SCREEN");
		}
		if (StringUtils.isEmpty(screenName))
		{
			screenName = TechnicalResourceProvider
					.getTechnicalResource(productCode.toUpperCase() + "_SCREEN");
		}
		return screenName;
	}

	/**
	 * Retrieve Screen Name name from the database from productcode and subproductcode and mode
	 *
	 * @param productCode
	 * @param subProductCode
	 * @param mode
	 * @return
	 */
	public static String getScreenName(String productCode, String subProductCode, String mode)
	{
		String screenName = null;
		if (!StringUtils.isEmpty(mode) && !StringUtils.isEmpty(subProductCode))
		{
			screenName = TechnicalResourceProvider.getTechnicalResource(
					productCode.toUpperCase()
							+ "_"
								+ subProductCode.toUpperCase()
								+ "_"
								+ mode.toUpperCase()
								+ "_SCREEN");
		}
		if (StringUtils.isEmpty(screenName) && !StringUtils.isEmpty(subProductCode))
		{
			screenName = TechnicalResourceProvider.getTechnicalResource(
					productCode.toUpperCase() + "_" + subProductCode.toUpperCase() + "_SCREEN");
		}
		if (StringUtils.isEmpty(screenName))
		{
			screenName = TechnicalResourceProvider
					.getTechnicalResource(productCode.toUpperCase() + "_SCREEN");
		}if(DefaultResourceProvider.isSwift2019Enabled() && 
				(TechnicalResourceProvider.BG_SCREEN.equalsIgnoreCase(screenName)))
		{
			screenName= TechnicalResourceProvider.IU_SCREEN;
		}
		else if(DefaultResourceProvider.isSwift2019Enabled() && 
				(TechnicalResourceProvider.BR_SCREEN.equalsIgnoreCase(screenName)))
		{
			screenName= TechnicalResourceProvider.RU_SCREEN;
		}
		return screenName;
	}

	/**
	 * Get some specific data from table, this is faster than creating an object and then getting the
	 * same data
	 *
	 * @param requirements
	 * @param tableName
	 * @param criteria
	 * @return
	 * @throws GTPException
	 */
	public static Map<String, Object> getTableData(List<String> requirements, String tableName,
			Map<String, Object> criteria) throws GTPException
	{
		Connection con = null;
		ResultSet rset = null;
		PreparedStatement stmt = null;
		StringBuilder query = new StringBuilder();
		boolean isFirst = true;
		Map<String, Object> requiredData = new HashMap<String, Object>();
		try
		{
			// Get a connection
			con = PoolBrokerService.getConnection();
			// Build select query
			query.append("select ");
			for (String requirement : requirements)
			{
				if (!isFirst)
				{
					query.append(",");
				}
				isFirst = false;
				query.append(requirement);
			}
			// Build from table
			query.append(" from ").append(tableName).append(" where ");
			isFirst = true;
			List<Object> values = new ArrayList<Object>();
			for (String keys : criteria.keySet())
			{
				if (!isFirst)
				{
					query.append(" and ");
				}
				query.append(keys).append("= ? ");
				isFirst = false;
				values.add(criteria.get(keys));
			}
			stmt = con.prepareStatement(query.toString());
			bindValueToPreparedStatement(stmt, values);
			rset = stmt.executeQuery();
			if (rset.next())
			{
				for (int i = 1; i <= requirements.size(); i++)
				{
					requiredData.put(requirements.get(i - 1), rset.getObject(i));
				}
			}
			return requiredData;
		}
		catch (Exception e)
		{
			throw new GTPException(null, "E10003 - Error while retrieving Data : ", e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
	}

	/**
	 * get the user ACL object from rundata, used to call from xsl.
	 *
	 * @param data
	 * @return
	 */
	public static GTPAccessControlList getUserACL(RunData data)
	{
		return ((GTPRunData) data).getUserAcl();
	}

	/**
	 * Get the user authorisation levels for different banks as a hashmap
	 *
	 * @param user
	 * @param userACL
	 * @return the user authorisation levels for different banks as a hashmap
	 */
	public static Map<String, String> getUserBankAuthorisationLevels(GTPUser user,
			GTPAccessControlList userACL)
	{
		GTPCompany userCompany = null;
		List<GTPCompany> attachedBanks = new ArrayList<GTPCompany>();
		Map<String, String> userBankAuthorisationLevels = new HashMap<String, String>();
		try
		{
			userCompany = GTPSecurity.getCompany(user.getCompanyId());
			attachedBanks = GTPSecurity.getRelations(userCompany).getCompanies();
		}
		catch (GTPException e)
		{
			LOG.error(
					"Error while retrieving company and attached banks for user "
							+ user.getCompany_abbv_name(),
						e);
		}
		try
		{
			for (GTPCompany bank : attachedBanks)
			{
				String bankName = bank.getAbbv_name();
				String roleCode = null;
				// Iterate through roles and get the authorisation level
				GTPRoleSet gtpRoleSet = userACL.getRoles(GTPSecurity.getGroup(bank.getAbbv_name()));
				if (gtpRoleSet != null)
				{
					for (Iterator<GTPRole> iteRole = gtpRoleSet.elements(); iteRole.hasNext();)
					{
						GTPRole role = iteRole.next();
						if (BusinessCodes.N052_LEVEL.equals(role.getType()))
						{
							roleCode = String.valueOf(role.getId());
							break;
						}
					}
				}
				userBankAuthorisationLevels.put(bankName, roleCode);
			}
		}
		catch (DataBackendException e)
		{
			LOG.error(
					"Error while retrieving authorisation levels for user "
							+ user.getCompany_abbv_name(),
						e);
		}
		catch (UnknownEntityException e)
		{
			LOG.error(
					"Error while retrieving authorisation levels for user "
							+ user.getCompany_abbv_name(),
						e);
		}
		return userBankAuthorisationLevels;
	}

	/**
	 * Returns the current time according to the timezone of the user.
	 *
	 * @param userTimezone the ID for a <code>TimeZone</code>, either an abbreviation such as "PST", a
	 *            full name such as "America/Los_Angeles", or a custom ID such as "GMT-8:00". Note that
	 *            the support of abbreviations is for JDK 1.1.x compatibility only and full names should
	 *            be used.
	 * @return the current time
	 */
	public static java.sql.Timestamp getUserDate(String userTimezone)
	{
		Timestamp result = null;
		String timezone = userTimezone;
		if (timezone == null)
		{
			timezone = DefaultResourceProvider.TIMEZONE;
		}
		String ddmmyyyy = getNiceDateDDMMYYYY(timezone);
		try
		{
			String yyyy = ddmmyyyy.substring(4, 8);
			String mm = ddmmyyyy.substring(2, 4);
			String dd = ddmmyyyy.substring(0, 2);
			result = ConvertTools.stringDateToTimestamp(dd + "/" + mm + "/" + yyyy);
		}
		catch (Exception exc)
		{
			LOG.error("An error occured in getUSerDate", exc);
		}
		return result;
	}

	/**
	 * returns the date object depending on the timezone.
	 *
	 * @param data
	 * @return
	 * @throws GTPException
	 */
	public static Date getUserDateTime(String userBankTimeZone) throws GTPException
	{
		String timeZone = (userBankTimeZone == null) ? DefaultResourceProvider.TIMEZONE
				: userBankTimeZone;
		try
		{
			String datePattern = "E MMM dd HH:mm:ss yyyy";
			SimpleDateFormat formatter = new SimpleDateFormat(datePattern);
			TimeZone t = TimeZone.getTimeZone(timeZone);
			formatter.setTimeZone(t);
			Date currentTime = new Date();
			String currentBankTime = formatter.format(currentTime);
			SimpleDateFormat parser = new SimpleDateFormat(datePattern);
			return parser.parse(currentBankTime);
		}
		catch (Exception e)
		{
			throw new GTPException(null, "Entity does not have permission for this product", e);
		}
	}

	/**
	 * get users entities if any, used to call from xsl
	 *
	 * @param data
	 * @return
	 */
	public static List<Entity> getUserEntities(RunData data)
	{
		return ((GTPUser) data.getUser()).getEntities();
	}

	/**
	 * get users entities if any, used to call from xsl
	 *
	 * @param data
	 * @return
	 */
	public static boolean getUserEntitiesSize(RunData data)
	{
		return !((GTPUser) data.getUser()).getEntities().isEmpty();
	}

	public static List<String> getUserIdsFromCompanyID(String compID)
	{
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		List<String> userIDarr = new ArrayList<String>();
		try
		{
			con = PoolBrokerService.getConnection();
			pstmt = con.prepareStatement(SQL_GET_USER_IDS);
			pstmt.setInt(1, Integer.parseInt(compID));
			rs = pstmt.executeQuery();
			while (rs.next())
			{
				userIDarr.add(rs.getString(1));
			}
			pstmt.close();
			pstmt = null;
		}
		catch (Exception e)
		{
			LOG.error("User ID unavailable ", e);
		}
		finally
		{
			Utils.closeResources(con, pstmt, rs);
		}
		return userIDarr;
	}

	/**
	 * Getting node value from xml using tag name
	 *
	 * @param xmlString
	 * @param tagName
	 * @return
	 * @throws Exception
	 */
	public static String getValueFromXml(String xmlString, String tagName) throws GTPException
	{
		try
		{
			DocumentBuilder db = DocumentBuilderFactory.newInstance().newDocumentBuilder();
			InputSource is = new InputSource();
			is.setCharacterStream(new StringReader(xmlString));
			Document doc = db.parse(is);
			NodeList nodelist = doc.getElementsByTagName(tagName);
			return nodelist.item(0).getFirstChild().getNodeValue();
		}
		catch (ParserConfigurationException e)
		{
			throw new GTPException("Error in getValueFromXml", e);
		}
		catch (SAXException e)
		{
			throw new GTPException("Error in getValueFromXml", e);
		}
		catch (IOException e)
		{
			throw new GTPException("Error in getValueFromXml", e);
		}
	}

	public static String transformNarratives(String xmlString, List<String> tagNameList)
			throws GTPException
	{
		Document doc;
		String output = null;
		try
		{
			DocumentBuilder db = XMLUtils.getDocumentBuilderFactory().newDocumentBuilder();
			InputSource is = new InputSource();
			is.setCharacterStream(new StringReader(xmlString));
			doc = db.parse(is);

			for (String tagName : tagNameList)
			{
				NodeList srcNodelist = doc.getElementsByTagName(tagName);
				String textValue = null;

				for (int temp = 0; temp < srcNodelist.getLength(); temp++)
				{
					Node nNode = srcNodelist.item(temp);

					if (nNode.getNodeType() == Node.ELEMENT_NODE)
					{
						Element eElement = (Element) nNode;
						if (eElement.getElementsByTagName("text") != null
								&& eElement.getElementsByTagName("text").item(0) != null)
						{
							Node childNode = eElement.getElementsByTagName("text").item(0);
							textValue = childNode.getTextContent();
							childNode.getParentNode().removeChild(childNode);
						}

					}
				}
				if (StringUtils.isNotEmpty(textValue))
				{
					NodeList destNodelist = doc.getElementsByTagName(tagName);
					destNodelist.item(0).setTextContent(textValue);
				}
			}
		}
		catch (ParserConfigurationException e)
		{
			throw new GTPException("Error in transformNarratives", e);
		}
		catch (SAXException e)
		{
			throw new GTPException("Error in transformNarratives", e);
		}
		catch (IOException e)
		{
			throw new GTPException("Error in transformNarratives", e);
		}
		TransformerFactory tf = TransformerFactory.newInstance();
		Transformer transformer;
		try
		{
			transformer = tf.newTransformer();
			StringWriter writer = new StringWriter();
			transformer.transform(new DOMSource(doc), new StreamResult(writer));
			output = writer.getBuffer().toString();
		}
		catch (TransformerException e)
		{
			throw new GTPException("Error transforming doc to string", e);
		}
		return output;

	}

	public static List<String> getValuesFromXML(List<String> listofNodeNames, String xmlString)
			throws GTPException
	{
		try
		{
			List<String> nodeValues = new ArrayList<String>();
			DocumentBuilder db = XMLUtils.getDocumentBuilderFactory().newDocumentBuilder();
			InputSource is = new InputSource();
			is.setCharacterStream(new StringReader(xmlString));
			Document doc = db.parse(is);
			for (String tagName : listofNodeNames)
			{
				NodeList nodelist = doc.getElementsByTagName(tagName);
				if (null != nodelist.item(0) && null != nodelist.item(0).getFirstChild())
				{
					nodeValues.add(nodelist.item(0).getFirstChild().getNodeValue());
				}
			}
			return nodeValues;
		}
		catch (ParserConfigurationException e)
		{
			throw new GTPException("Error in getValuesFromXML", e);
		}
		catch (SAXException e)
		{
			throw new GTPException("Error in getValuesFromXML", e);
		}
		catch (IOException e)
		{
			throw new GTPException("Error in getValuesFromXML", e);
		}
	}

	/**
	 * Checks if the user/entity has any occurrences of a certain account type TODO Currently, this
	 * method is used only by the AccountSummary portlets to decide if the portlet for a certain account
	 * type will be displayed or not. If a account summary refactor takes place, we can probably remove
	 * this method.
	 *
	 * @param user
	 * @param entity
	 * @param accountTypes List<String> containing the list of account types to search for
	 * @param ownerType
	 * @return true if the user has access to at least one account of the specified type, false otherwise
	 * @throws Exception
	 */
	public static boolean hasAccountType(GTPUser user, String entity, List<String> accountTypes,
			String ownerType) throws GTPException
	{
		Connection connection = null;
		PreparedStatement statement = null;
		ResultSet resultSet = null;
		int result = 0;
		try
		{
			StringBuilder sqlHasAccountStatement = new StringBuilder();
			sqlHasAccountStatement.append("SELECT count(*) FROM ");
			sqlHasAccountStatement.append(TechnicalResourceProvider.TABLE_ACCOUNT);
			sqlHasAccountStatement.append(" a LEFT OUTER JOIN ");
			sqlHasAccountStatement.append(TechnicalResourceProvider.TABLE_USER_ACCOUNT);
			sqlHasAccountStatement.append(" g ON a.account_id = g.account_id LEFT OUTER JOIN ");
			sqlHasAccountStatement.append(TechnicalResourceProvider.TABLE_ENTITY);
			sqlHasAccountStatement.append(" f ON g.entity_id = f.entity_id LEFT OUTER JOIN ");
			sqlHasAccountStatement.append(TechnicalResourceProvider.TABLE_ENTITY_ACCOUNT);
			sqlHasAccountStatement.append(" e ON e.entity_id = f.entity_id ");
			sqlHasAccountStatement.append(" WHERE a.owner_type = ?");
			sqlHasAccountStatement.append(" AND g.context_key = ?");
			sqlHasAccountStatement.append(" AND g.context_value = ?");
			sqlHasAccountStatement.append(" AND g.user_id = ?");
			List values = new ArrayList();
			values.add(ownerType);
			values.add(UserAccountSet.ViewSTMT);
			values.add(BusinessCodes.N034_YES);
			values.add(user.getId());
			if ((accountTypes != null) && (!accountTypes.isEmpty()))
			{
				sqlHasAccountStatement.append(" AND a.account_type in (");
				sqlHasAccountStatement.append(preparePlaceHolders(accountTypes.size()));
				sqlHasAccountStatement.append(")");
				for (String accountType : accountTypes)
				{
					values.add(accountType);
				}
			}
			if (user.hasEntities()
					&& (((user.getEntities().size() == 1) && (entity != null))
							|| (user.getEntities().size() > 1)))
			{
				sqlHasAccountStatement.append(" AND f.abbv_name = ?");
				values.add(entity);
			}
			connection = PoolBrokerService.getConnection();
			statement = connection.prepareStatement(sqlHasAccountStatement.toString());
			bindValueToPreparedStatement(statement, values);
			resultSet = statement.executeQuery();
			if (resultSet.next())
			{
				result = resultSet.getInt(1);
			}
			return result > 0;
		}
		catch (Exception e)
		{
			LOG.error(
					"Error while getting available account types for user: "
							+ user.getName()
								+ "with owner type:"
								+ ownerType
								+ "and account type: "
								+ accountTypes,
						e);
			throw new GTPException(e);
		}
		finally
		{
			Utils.closeResources(connection, statement, resultSet);
		}
	}

	/**
	 * Validating loginid as per regex value.
	 *
	 * @param value loginId
	 * @return flag
	 */
	public static boolean validateLoginId(String value)
	{
		Pattern pattern = Pattern
				.compile(DefaultResourceProvider.LOGINID_VALIDATION_REGEX, Pattern.CASE_INSENSITIVE);
		Matcher matcher = pattern.matcher(value);
		boolean b = matcher.find();
		return b;
	}

	/**
	 * Validating value for space character only.
	 *
	 * @param value
	 * @return flag
	 */
	public static boolean isCharactersExcludeSpace(String value)
	{
		Pattern pattern = Pattern
				.compile(DefaultResourceProvider.COMPANYNAME_VALIDATION_REGEX, Pattern.CASE_INSENSITIVE);
		Matcher matcher = pattern.matcher(value);
		boolean b = matcher.find();
		return b;
	}
	
	public static boolean isPhraseAbbvNameValid(String value)
	{
		Pattern pattern = Pattern
				.compile(DefaultResourceProvider.PHRASENAME_VALIDATION_REGEX, Pattern.CASE_INSENSITIVE);
		Matcher matcher = pattern.matcher(value);
		boolean b = matcher.find();
		return b;
	}

	/**
	 * Check if a company is associated to a beneficiary.
	 */
	public static boolean isCompanyAssociatedWithBeneficiary(String companyAbbvName) throws GTPException
	{
		Connection con = null;
		ResultSet rset = null;
		PreparedStatement pstmt = null;
		List<Object> bindValues = new ArrayList<Object>();
		StringBuilder query = new StringBuilder();
		boolean hasBeneficiaryBeenFound = false;
		try
		{
			// Get a connection
			con = PoolBrokerService.getConnection();
			// Build select query
			query.append("select beneficiary.beneficiary_id ")
					.append("from gtp_master_beneficiary beneficiary, gtp_company company, ")
					.append("gtp_master_objectdata objectdata ")
					.append("where company.abbv_name = ? ")
					.append("and beneficiary.beneficiary_company_abbv_name = company.abbv_name ")
					.append("and objectdata.element_id = beneficiary.beneficiary_id ")
					.append("and ((objectdata.name = 'access_opened_prog_01' and string_value = 'Y') ")
					.append("or (objectdata.name = 'access_opened_prog_02' and string_value = 'Y') ")
					.append("or (objectdata.name = 'access_opened_prog_03' and string_value = 'Y') ")
					.append("or (objectdata.name = 'access_opened_prog_04' and string_value = 'Y') ")
					.append("or (objectdata.name = 'access_opened_prog_06' and string_value = 'Y')) ");
			bindValues.add(companyAbbvName);
			// Execute query
			pstmt = con.prepareStatement(query.toString());
			rset = pstmt.executeQuery();
			if (rset.next())
			{
				hasBeneficiaryBeenFound = true;
			}
			return hasBeneficiaryBeenFound;
		}
		catch (SQLException se)
		{
			throw new GTPException("E10002 - SQL Error while retrieving company : ", se);
		}
		catch (Exception e)
		{
			throw new GTPException("E10003 - Error while retrieving company : ", e);
		}
		finally
		{
			Utils.closeResources(con, pstmt, rset);
		}
	}

	/**
	 * @param data
	 * @param product
	 * @return
	 * @throws Exception
	 */
	public static String isFaciltyRequired(RunData data, String product)
	{
		GTPUser user = (GTPUser) data.getUser();
		GTPCompany userCompany = null;
		try
		{
			userCompany = GTPSecurity.getCompany(user.getCompany_abbv_name());
		}
		catch (GTPException e)
		{
			// Ignore exception as this cannot be possibly thrown
			LOG.warn("Company not found for user", e);
		}
		String result = null;
		try
		{
			ParameterKey pKey = new ParameterKey();
			pKey.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
			pKey.setParm_id(Parameters.LIMIT_VALID_PRODUCTS);
			pKey.setCompany_id("*");
			if (userCompany != null)
			{
				pKey.addKey(
						ParameterKey.PARAMETER_KEY_1,
							GTPSecurity.getCompany(userCompany.getOwner_id()).getAbbv_name());
			}
			pKey.addKey(ParameterKey.PARAMETER_KEY_2, product);
			pKey.addKey(ParameterKey.PARAMETER_KEY_3, "*");
			List<ParameterData> paramDataList = ParameterData.retrieveAllParameterSet(pKey);
			for (ParameterData paramData : paramDataList)
			{
				result = paramData.getData(ParameterData.PARAMETER_DATA_1);
			}
			// setting the result to false if no value is configured for data_1
			if ((!"true".equals(result) && (!"false".equals(result))))
			{
				result = "false";
			}
			return result;
		}
		catch (GTPException e)
		{
			LOG.error("error while retrieving Parameter Data for product " + product, e);

		}
		return "false";
	}

	/**
	 * This function checks if the account number is valid against the IBAN format
	 *
	 * @param account - Account number
	 * @param branchCode
	 * @param country
	 * @param currency
	 * @return true if account is in IBAN format
	 * @throws GTPException
	 */
	public static boolean isIBAN(String account, String branchCode, String country, String currency)
			throws GTPException
	{
		return getIBANValidatorInstance().isIBANService(account, branchCode, country, currency);
	}

	/**
	 * This Method returns whether MT798 is configured for given combination
	 *
	 * @param companyId
	 * @param bankAbbvName
	 * @param subProductCode
	 * @param productCode
	 * @return
	 * @throws GTPException
	 */
	public static boolean isMT798Enable(String companyId, String bankAbbvName, String productCode,
			String subProductCode) throws GTPException
	{
		ParameterKey keys = new ParameterKey();
		keys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
		keys.setParm_id(Parameters.CUSTOMER_MT798_MODE);
		keys.setCompany_id(companyId);
		keys.addKey(ParameterKey.PARAMETER_KEY_1, bankAbbvName);
		keys.addKey(ParameterKey.PARAMETER_KEY_2, productCode);
		if (StringUtils.isBlank(subProductCode))
		{
			keys.addKey(ParameterKey.PARAMETER_KEY_3, ParameterKey.KEY_WILDCARD);
		}
		else
		{
			keys.addKey(ParameterKey.PARAMETER_KEY_3, subProductCode);
		}
		for (Iterator itr = ParameterData.retrieveAllParameterSet(keys).iterator(); itr.hasNext();)
		{
			ParameterData paramData = (ParameterData) itr.next();
			if (BusinessCodes.N034_YES.equals(paramData.getData(ParameterData.PARAMETER_DATA_1)))
			{
				return true;
			}
		}
		return false;
	}

	public static boolean isProvisionalApplicable(TransactionProductFile tpFile) throws GTPException
	{
		boolean result = false;
		String productTypeCode = BusinessCodes.N047_WILDCARD;
		String productCode = tpFile.getProduct_code().getStringValue();
		if (BusinessCodes.N001_BG.equals(productCode))
		{
			if (DefaultResourceProvider.isSwift2019Enabled())
			{
				IssuedUndertaking iu = (IssuedUndertaking) tpFile.getProduct();
				productTypeCode = iu.getBg_type_code().getStringValue();
			}
			else
			{
				BankerGuarantee bg = (BankerGuarantee) tpFile.getProduct();
				productTypeCode = bg.getBg_type_code().getStringValue();
			}
		}
		else if (BusinessCodes.N001_SI.equals(productCode))
		{
			LetterOfCredit si = (LetterOfCredit) tpFile.getProduct();
			productTypeCode = si.getProduct_type_code().getStringValue();
		}
		LargeParameterKey pKey = new LargeParameterKey();
		pKey.setBrch_code(tpFile.getBrch_code().getValue());
		pKey.setCompany_id(tpFile.getCompany_id().getStringValue());
		pKey.setParm_id(Parameters.PROVISIONAL);
		pKey.addKey(LargeParameterKey.PARAMETER_KEY_1, tpFile.getMain_bank_abbv_name().getValue());
		pKey.addKey(LargeParameterKey.PARAMETER_KEY_2, productCode);
		pKey.addKey(
				LargeParameterKey.PARAMETER_KEY_3,
					tpFile.getSub_product_code().getStringValue() != null
							? tpFile.getSub_product_code().getStringValue()
							: BusinessCodes.N047_WILDCARD);
		pKey.addKey(LargeParameterKey.PARAMETER_KEY_4, tpFile.getTnx_type_code().getStringValue());
		LargeParameterDataSet list = new LargeParameterDataSet(pKey);
		for (Iterator ite = list.iterator(); ite.hasNext();)
		{
			LargeParameterData paramData = (LargeParameterData) ite.next();
			for (int i = 0; i < paramData.getData().size(); i++)

			{
				// we don't need check for type of BG(IU) for Swift 2019 enabled scenario
				// Provisional will be applicable for all types of Undertaking
				if (DefaultResourceProvider.ANGULAR_HOMEPAGE
						|| DefaultResourceProvider.isSwift2019Enabled())
				{
					if (paramData.getData()
							.get(i)
							.get(LargeParameterData.PARAMETER_DATA_2)
							.equals(BusinessCodes.N034_YES))
					{
						result = true;
						break;
					}
				}
				else
				{
					if (paramData.getData()
							.get(i)
							.get(LargeParameterData.PARAMETER_DATA_1)
							.equals(productTypeCode)
							&& paramData.getData()
									.get(i)
									.get(LargeParameterData.PARAMETER_DATA_2)
									.equals(BusinessCodes.N034_YES))
					{
						result = true;
						break;
					}
				}
			}
		}
		return result;
	}

	/**
	 * Check if the RM Group is associated to any corporate or Bank User
	 *
	 * @param rmGroupId
	 * @return
	 * @throws GTPException
	 */
	public static boolean isRMGroupAssociated(String rmGroupId) throws GTPException
	{
		Connection con = null;
		PreparedStatement preparedStmt = null;
		ResultSet rset = null;
		boolean flag = false;
		try
		{
			StringBuilder queryString = new StringBuilder();
			// check if corporate is associate to given RM Group
			queryString.append("SELECT COMPANY_ID from GTP_COMPANY where rmGroup=?");
			// Create query string to get the keys of the bulk object
			con = PoolBrokerService.getConnection();
			preparedStmt = con.prepareStatement(queryString.toString());
			preparedStmt.setString(1, rmGroupId);
			rset = preparedStmt.executeQuery();
			if (rset.next())
			{
				flag = true;
			}
			else
			{
				// check if Bank User is associate to given RM Group
				queryString = new StringBuilder();
				queryString.append("SELECT USER_ID from GTP_USER where rmGroup=? and actv_flag !='D'");
				rset.close();
				preparedStmt.close();
				preparedStmt = con.prepareStatement(queryString.toString());
				preparedStmt.setString(1, rmGroupId);
				rset = preparedStmt.executeQuery();
				if (rset.next())
				{
					flag = true;
				}
			}
			return flag;
		}
		catch (Exception e)
		{
			throw new GTPException(null, "Retrieve RMGroup, query=", e);
		}
		finally
		{
			Utils.closeResources(con, preparedStmt, rset);
		}
	}

	/**
	 * Check whether the Sub Product Code is Trade FT specific
	 *
	 * @return boolean
	 */
	public static boolean isTradeFundTransfer(String subProductCode)
	{
		if (BusinessCodes.N047_TRADE_INTERNAL_TRANSFER.equals(subProductCode)
				|| BusinessCodes.N047_TRADE_OUTGOING_TRANSFER.equals(subProductCode))
		{
			return true;
		}
		return false;
	}

	/**
	 * Checks for the validity of the account number
	 *
	 * @param account
	 * @param regularExpression
	 */
	public static boolean isValidAccountNumber(Account account, String userAccountValidationRegex)
	{
		String accountNumber = account.getAccount_no().getStringValue();
		Pattern pattern = Pattern.compile(userAccountValidationRegex);
		Matcher matcher = pattern.matcher(accountNumber);
		return matcher.matches();
	}

	/**
	 * This method validates whether the input country code is valid country code or not. This checks
	 * with Code data "C006", which is used to store all valid country code details in GTP_CODE_DATA
	 * table.
	 *
	 * @param countryCode input country code
	 * @return boolean true: if valid country code, false: otherwise
	 */
	public static boolean isValidCountryCode(String countryCode)
	{
		try
		{
			if (StringUtils.isNotEmpty(countryCode) && CodeData.containsValue("C006", countryCode))
			{
				return true;
			}
			else
			{
				LOG.info("Invalid Country field, value: " + countryCode);
				return false;
			}
		}
		catch (GTPException e)
		{
			LOG.error("Error while retrieving country code.", e);
		}
		return false;
	}

	/**
	 * This function returns a string left-padded to the specified length with the specified sequence of
	 * characters.
	 *
	 * @param string
	 * @param length
	 */
	public static String leftPad(String string, int length, char character)
	{
		StringBuilder tempString = new StringBuilder();
		int nbLeadingChars = length - string.length();
		for (int i = 0; i < nbLeadingChars; i++)
		{
			tempString.append(character);
		}
		tempString.append(string);
		return tempString.toString();
	}

	/**
	 * Fetches the values from code data as per Product and Sub Product Code
	 *
	 * @param data
	 * @param productCode
	 * @param parameterId
	 * @param detailTag
	 * @param codeTag
	 * @param descTag
	 * @param specificOrderFlag
	 * @param subProductCode
	 * @return
	 * @throws GTPException
	 */
	public static String makeCodeDataFields(RunData data, String productCode, String parameterId,
			String detailTag, String codeTag, String descTag, String specificOrderFlag,
			String subProductCode) throws GTPException
	{
		return makeCodeDataFields(
				data,
					productCode,
					parameterId,
					detailTag,
					codeTag,
					descTag,
					specificOrderFlag,
					subProductCode,
					BusinessCodes.N034_NO);
	}

	/**
	 * Fetches the values from code data as per Product and Sub Product Code
	 *
	 * @param data
	 * @param productCode
	 * @param parameterId
	 * @param detailTag
	 * @param codeTag
	 * @param descTag
	 * @param specificOrderFlag
	 * @param subProductCode
	 * @param bankSpecific Search
	 * @return
	 * @throws GTPException
	 */
	public static String makeCodeDataFields(RunData data, String productCode, String parameterId,
			String detailTag, String codeTag, String descTag, String specificOrderFlag,
			String subProductCode, String bankSpecific) throws GTPException
	{
		StringBuilder xmlBuffer = new StringBuilder();
		ListComparator tmpComparator = null;
		tmpComparator = new ListComparator(LONG_DESC, CODE_VAL, true);
		boolean specificOrderRequired = (BusinessCodes.N034_YES.equalsIgnoreCase(specificOrderFlag))
				? true
				: false;
		ListElementSet tmpSet = CodeData.retrieveCodeData(
				DefaultResourceProvider.BRANCH_CODE,
					Integer.toString(((GTPUser) data.getUser()).getCompanyId()),
					productCode,
					subProductCode,
					parameterId,
					((GTPUser) data.getUser()).getLanguage(),
					tmpComparator,
					true,
					specificOrderRequired,
					null);
		String codeValue = null;
		String codeDescription = null;
		for (Iterator itr = tmpSet.elements(); itr.hasNext();)
		{
			ListElement element = (ListElement) itr.next();
			codeValue = (String) element.getData(CODE_VAL, "");
			codeDescription = (String) element.getData(LONG_DESC, "");
			xmlBuffer.append("<").append(detailTag).append(">");
			xmlBuffer.append("<")
					.append(descTag)
					.append(">")
					.append(codeDescription)
					.append("</")
					.append(descTag)
					.append(">");
			xmlBuffer.append("<")
					.append(codeTag)
					.append(">")
					.append(codeValue)
					.append("</")
					.append(codeTag)
					.append(">");
			xmlBuffer.append("</").append(detailTag).append(">");
		}
		return xmlBuffer.toString();
	}

	/**
	 * Fetches the values from code data as per Product and Sub Product Code
	 *
	 * @param data
	 * @param productCode
	 * @param parameterId
	 * @param detailTag
	 * @param codeTag
	 * @param descTag
	 * @param specificOrderFlag
	 * @param subProductCode
	 * @return
	 * @throws GTPException
	 */
	public static String makeExactCodeDataFields(RunData data, String productCode, String parameterId,
			String detailTag, String codeTag, String descTag, String specificOrderFlag,
			String subProductCode, String bankSpecific) throws GTPException
	{
		StringBuilder xmlBuffer = new StringBuilder();
		ListComparator tmpComparator = null;
		tmpComparator = new ListComparator(LONG_DESC, CODE_VAL, true);
		boolean specificOrderRequired = (BusinessCodes.N034_YES.equalsIgnoreCase(specificOrderFlag))
				? true
				: false;
		boolean bankSpecificFetch = (BusinessCodes.N034_YES.equalsIgnoreCase(bankSpecific)) ? true
				: false;
		int companyId = ((GTPUser) data.getUser()).getCompanyId();
		if (bankSpecificFetch)
		{
			String bankAbbvName = Utils.getBankAbbvName(data);
			String companyIdStr = Utils.getBankIdFromBankAbbvName(bankAbbvName);
			companyId = StringUtils.isNotEmpty(companyIdStr) ? Integer.parseInt(companyIdStr)
					: companyId;
		}
		ListElementSet tmpSet = CodeData.retrieveExactMatchCodeData(
				DefaultResourceProvider.BRANCH_CODE,
					Integer.toString(companyId),
					productCode,
					subProductCode,
					parameterId,
					((GTPUser) data.getUser()).getLanguage(),
					tmpComparator,
					true,
					specificOrderRequired);
		if (!tmpSet.iterator().hasNext() && parameterId.equals(CHARGE_OPTION_CODE_ID))
		{
			tmpSet = CodeData.retrieveExactMatchCodeData(
					DefaultResourceProvider.BRANCH_CODE,
						Integer.toString(companyId),
						TechnicalResourceProvider.WILDCARD,
						TechnicalResourceProvider.WILDCARD,
						parameterId,
						((GTPUser) data.getUser()).getLanguage(),
						tmpComparator,
						true,
						specificOrderRequired);
		}
		String codeValue = null;
		String codeDescription = null;
		for (Iterator itr = tmpSet.elements(); itr.hasNext();)
		{
			ListElement element = (ListElement) itr.next();
			codeValue = (String) element.getData(CODE_VAL, "");
			codeDescription = (String) element.getData(LONG_DESC, "");
			xmlBuffer.append("<").append(detailTag).append(">");
			xmlBuffer.append("<")
					.append(descTag)
					.append(">")
					.append(codeDescription)
					.append("</")
					.append(descTag)
					.append(">");
			xmlBuffer.append("<")
					.append(codeTag)
					.append(">")
					.append(codeValue)
					.append("</")
					.append(codeTag)
					.append(">");
			xmlBuffer.append("</").append(detailTag).append(">");
		}
		return xmlBuffer.toString();
	}

	/**
	 * Checks whether a string matches a given wildcard pattern. Only does ? and *, and multiple patterns
	 * separated by | Creation date: (8/31/00 8:16:15 AM)
	 *
	 * @return boolean
	 * @param pattern java.lang.String
	 * @param string java.lang.String
	 */
	public static boolean match(String pattern, String string)
	{
		for (int p = 0;; ++p)
		{
			for (int s = 0;; ++p, ++s)
			{
				boolean sEnd = (s >= string.length());
				boolean pEnd = ((p >= pattern.length()) || (pattern.charAt(p) == '|'));
				if (sEnd && pEnd)
				{
					return true;
				}
				// If the pattern ends with '*' chars, the match is accepted
				if (sEnd && (pattern.charAt(p) == '*'))
				{
					while ((p < pattern.length()) && (pattern.charAt(p) == '*'))
					{
						++p;
						pEnd = ((p >= pattern.length()) || (pattern.charAt(p) == '|'));
					}
					if (pEnd)
					{
						return true;
					}
				}
				if (sEnd || pEnd)
				{
					break;
				}
				if (pattern.charAt(p) == '?')
				{
					continue;
				}
				if (pattern.charAt(p) == '*')
				{
					int i;
					++p;
					for (i = string.length(); i >= s; --i)
					{
						if (match(pattern.substring(p), string.substring(i)))
						{
							return true;
						}
					}
					break;
				}
				if (pattern.charAt(p) != string.charAt(s))
				{
					break;
				}
			}
			p = pattern.indexOf('|', p);
			if (p == -1)
			{
				return false;
			}
		}
	}

	/**
	 * Returns the contextual message with respect to whether the duplicate Beneficiary Name or
	 * Beneficiary ID. <br />
	 * That is, the return value of <blockquote>
	 * {@link Utils#checkBeneficiaryDuplicateName(String, String, String, String, String, String, String, String)}
	 * </blockquote>
	 *
	 * @param language
	 * @param staticAccount
	 * @return
	 */
	public static GTPMessage messageForBeneficiaryDuplicateName(String language,
			StaticAccount staticAccount)
	{
		GTPMessage returnMsg = null;
		String contextualMsg = null;
			contextualMsg = "ERROR_MSG_BENEFICIARY_ALREADY_EXISTS_CIB";
			returnMsg = new GTPMessage(language, contextualMsg, new Object[]
			{ staticAccount.getCounterparty_name().getValue(),
						staticAccount.getAccount_no().getStringValue() });
		return returnMsg;
	}

	/**
	 * Returns the contextual message with respect to whether the duplicate Beneficiary Account Number
	 * <br />
	 * That is, the return value of <blockquote>
	 * {@link Utils#checkBeneficiaryDuplicateName(String, String, String, String, String, String, String, String)}
	 * </blockquote>
	 *
	 * @param language
	 * @param staticAccount
	 * @return
	 */
	public static GTPMessage messageForBeneficiaryDuplicateAccountNumber(String language,
			StaticAccount staticAccount)
	{
		GTPMessage returnMsg = null;
		String contextualMsg = null;
		contextualMsg = "ERROR_MSG_BENEFICIARY_ACCOUNT_NUMBER_ALREADY_EXISTS";
		returnMsg = new GTPMessage(language, contextualMsg, new Object[]
		{ staticAccount.getAccount_no().getValue() });
		return returnMsg;
	}

	/**
	 * Returns the number of occurrences of a particular substring in a string
	 *
	 * @param string
	 * @param subString
	 * @return int
	 */
	public static int noOfOccurrencesOfSubstring(String string, String subString)
	{
		int count = 0;
		Pattern p = Pattern.compile(subString);
		Matcher m = p.matcher(string);
		while (m.find())
		{
			count++;
		}
		return count;
	}

	public static boolean performRegexValidation(String value, String regex)
	{
		boolean isValid = true;
		if (!StringUtils.isEmpty(value) && !StringUtils.isEmpty(regex))
		{
			Pattern p = Pattern.compile(regex);
			Matcher m = p.matcher(value);
			if (!m.matches())
			{
				isValid = false;
			}
		}
		return isValid;
	}

	/**
	 * This method prepares the ABBVR and Name search criteria for Company considering the case sensitive
	 * and insensitive search
	 *
	 * @param columnName
	 * @param searchName
	 * @param caseSensitiveSearch
	 * @param mixedCaseSearch
	 * @return SearchCriteria with like
	 * @throws Exception
	 */
	public static SearchCriteria prepareNameSearchCriteria(String columnName, String searchName,
			Boolean caseSensitiveSearch, Boolean mixedCaseSearch) throws GTPException
	{
		if (StringUtils.isEmpty(columnName) || StringUtils.isEmpty(searchName))
		{
			throw new GTPException("ColumnName or SearchString Missing, cannot create search criteria");
		}
		SearchCriteria searchCriteria = new SearchCriteria();
		DBAdapter dbAdapter = null;
		try
		{
			dbAdapter = PoolBrokerService.getDBAdapter();
			// needed for database specific upper conversion
		}
		catch (Exception e)
		{
			LOG.error(e.getMessage(), e);
			throw new GTPException("Unable to search", e);
		}
		if (caseSensitiveSearch && !mixedCaseSearch)
		{
			if (dbAdapter instanceof DBMSSQL)
			{
				searchCriteria.setColumnName(columnName + "  COLLATE SQL_Latin1_General_CP1_CS_AS");
			}
			else
			{
				searchCriteria.setColumnName(columnName);
			}
			searchCriteria.setValue(searchName);
		}
		else
		{
			// for both case sensitive with mixed case search and case in-sensitive
			searchCriteria.setColumnName(dbAdapter.toUpperCase(columnName));
			searchCriteria.setValue(searchName.toUpperCase());
		}
		searchCriteria.setColumnDataType(SearchCriteria.DATA_TYPE_STRING);
		searchCriteria.setOperator(SearchCriteria.OPERATOR_LIKE);
		return searchCriteria;
	}

	public static String preparePlaceHolders(int numQs)
	{
		StringBuilder items = new StringBuilder(numQs * 3);
		for (int i = 0; i < numQs; i++)
		{
			items.append('?');
			if (i < (numQs - 1))
			{
				items.append(", ");
			}
		}
		return items.toString();
	}

	/**
	 * Returns the string by reading the file from the given path
	 *
	 * @param string
	 * @return string
	 */
	public static String readFile(String path) throws GTPException
	{
		if (LOG.isDebugEnabled())
		{
			LOG.debug("Trying to fetch file " + path);
		}
		try
		{
			File file = new File(path);
			if (file.exists())
			{
				try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream(path)))
				{
					return IOUtils.toString(bis);
				}
			}
			else
			{
				return readFile(PortalResources.getResource(path));
			}
		}
		catch (Exception e)
		{
			LOG.error("Error in retrieving file:" + e.getMessage());
			throw new GTPException(e);
		}
	}

	public static String readFile(URL path) throws GTPException
	{
		StringBuilder out = new StringBuilder();
		InputStreamReader is = null;
		BufferedReader br = null;
		try
		{
			is = new InputStreamReader(path.openStream());
			br = new BufferedReader(is);
			for (String s = br.readLine(); s != null; s = br.readLine())
			{
				out.append(s);
			}
		}
		catch (IOException e)
		{
			LOG.error("unable to read " + path, e);
			throw new GTPException(e);
		}
		finally
		{
			if (br != null)
			{
				try
				{
					br.close();
				}
				catch (IOException e)
				{
					LOG.warn("Error in closing Buffer Reader", e);
				}
			}
			if (is != null)
			{
				try
				{
					is.close();
				}
				catch (IOException e)
				{
					LOG.warn("Error in closing Buffer Reader", e);
				}
			}
		}
		return out.toString();
	}

	/**
	 * Persist a Map of Prepared Statements
	 *
	 * @param psMap
	 * @throws SQLException
	 */
	public static void persistPreparedStatements(Map<String, PreparedStatement> psMap)
			throws SQLException
	{
		Iterator entries = psMap.entrySet().iterator();
		while (entries.hasNext())
		{
			Entry thisEntry = (Entry) entries.next();
			PreparedStatement psmt = (PreparedStatement) thisEntry.getValue(); // NOPMD
			psmt.executeBatch();
			psmt.clearBatch();
		}
	}

	/**
	 * Replace a substring with another one. Should be used if JVM is under v1.4 where the String class
	 * does not use regular expressions.
	 */
	public static String replace(final String aInput, final String aOldPattern, final String aNewPattern)
	{
		if ("".equals(aOldPattern))
		{
			throw new IllegalArgumentException("Old pattern must have content.");
		}
		final StringBuilder result = new StringBuilder();
		// startIdx and idxOld delimit various chunks of aInput; these chunks always end where
		// aOldPattern begins
		int startIdx = 0;
		int idxOld = 0;
		while ((idxOld = aInput.indexOf(aOldPattern, startIdx)) >= 0)
		{
			// grab a part of aInput which does not include aOldPattern
			result.append(aInput.substring(startIdx, idxOld));
			// add aNewPattern to take place of aOldPattern
			result.append(aNewPattern);
			// reset the startIdx to just after the current match, to see if there are any further
			// matches
			startIdx = idxOld + aOldPattern.length();
		}
		// the final chunk will go to the end of aInput
		result.append(aInput.substring(startIdx));
		return result.toString();
	}

	/**
	 * Resets the Hour, Minute, Second and Millisecond to 0
	 *
	 * @param calendar
	 */
	public static void resetTimeToZero(Calendar calendar)
	{
		calendar.set(Calendar.HOUR_OF_DAY, 0);
		calendar.set(Calendar.MINUTE, 0);
		calendar.set(Calendar.SECOND, 0);
		calendar.set(Calendar.MILLISECOND, 0);
	}

	/**
	 * Retrieve a XML representation of the account types available in the system.
	 *
	 * @param abbvName the abbreviated name company.
	 * @return a String containing the XML strutcture.
	 * @exception GTPException if there is a problem accessing the storage.
	 */
	public static Map retrieveAccountTypes(RunData runData, String bank_abbv_name) throws GTPException
	{
		GTPUser user = (GTPUser) runData.getUser();
		Map result = new TreeMap();
		try
		{
			List set = new ArrayList();
			ParameterKey pKey = new ParameterKey();
			pKey.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
			pKey.setParm_id(Parameters.ACCOUNT_TYPE_MAPPING);
			pKey.setCompany_id(ParameterKey.KEY_WILDCARD);
			pKey.addKey(ParameterKey.PARAMETER_KEY_1, ParameterKey.KEY_NOT_SET);
			pKey.addKey(ParameterKey.PARAMETER_KEY_2, ParameterKey.KEY_NOT_SET);
			pKey.addKey(ParameterKey.PARAMETER_KEY_3, bank_abbv_name);
			pKey.addKey(ParameterKey.PARAMETER_KEY_4, ParameterKey.KEY_NOT_SET);
			pKey.addKey(ParameterKey.PARAMETER_KEY_5, ParameterKey.KEY_NOT_SET);
			pKey.addKey(ParameterKey.PARAMETER_KEY_6, ParameterKey.KEY_NOT_SET);
			pKey.addKey(ParameterKey.PARAMETER_KEY_7, ParameterKey.KEY_NOT_SET);
			pKey.addKey(ParameterKey.PARAMETER_KEY_8, ParameterKey.KEY_NOT_SET);
			pKey.addKey(ParameterKey.PARAMETER_KEY_9, ParameterKey.KEY_NOT_SET);
			pKey.addKey(ParameterKey.PARAMETER_KEY_10, ParameterKey.KEY_NOT_SET);
			List pDatas = ParameterData.retrieveAllParameterSet(runData, pKey);
			for (Iterator ite = pDatas.iterator(); ite.hasNext();)
			{
				ParameterData pData = (ParameterData) ite.next();
				set.add(pData);
			}
			StringBuilder xml = new StringBuilder();
			xml.append("<limits>");
			for (Iterator ite = set.iterator(); ite.hasNext();)
			{
				ParameterData pData = (ParameterData) ite.next();
				result.put(
						pData.getKeys().get(ParameterKey.PARAMETER_KEY_1),
							Localization.getDecode(
									user.getLanguage(),
										"N068",
										pData.getKeys().get(ParameterKey.PARAMETER_KEY_1).toString()));
			}
			return result;
		}
		catch (Exception e)
		{
			throw new GTPException("Error while retrieving account types : ", e);
		}
	}
	
	/**
	 * Retrieve a XML representation of the account types available in the system.
	 *
	 * @param abbvName the abbreviated name company.
	 * @return a String containing the XML strutcture.
	 * @exception GTPException if there is a problem accessing the storage.
	 */
	public static String retrieveAccountTypesBasedOnAccountType(String company_id, String key1,
			String key2) throws GTPException
	{
		String internalType = null;
		String msg = "NOT_VALID_COMBINATION";
		try
		{
			ParameterKey keys = new ParameterKey();
			keys.setCompany_id(company_id);
			keys.setParm_id(Parameters.ACCOUNT_TYPE_MAPPING);
			keys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
			keys.addKey(ParameterKey.PARAMETER_KEY_1, key1);
			keys.addKey(ParameterKey.PARAMETER_KEY_2, key2);
			List list = ParameterData.retrieveBestMatchParameterSet(keys);
			if (!list.isEmpty())
			{
				ParameterData paramData = (ParameterData) list.get(0);
				internalType = paramData.getData(ParameterData.PARAMETER_DATA_1);
			}
			else
			{
				return msg;
			}

			return internalType;

		}
		catch (Exception e)
		{
			String message = "Account type, retrieve, unable to retrieve Account type: "
					+ ", error:"
						+ e.getMessage();
			LOG.error(message, e);
			return msg;
		}
	}
	
	/**
	 * Retrieve account types available in the system.
	 *
	 * @return a Map containing the account Types.
	 */
	public static Map retrieveAccountTypesAndCode()
	{
		Map<String,Map<String,String>> result = new TreeMap();
		try
		{
			List set = new ArrayList();
			ParameterKey pKey = new ParameterKey();
			pKey.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
			pKey.setParm_id(Parameters.ACCOUNT_TYPE_MAPPING);
			pKey.setCompany_id(ParameterKey.KEY_WILDCARD);
			pKey.addKey(ParameterKey.PARAMETER_KEY_1, ParameterKey.KEY_NOT_SET);
			pKey.addKey(ParameterKey.PARAMETER_KEY_2, ParameterKey.KEY_NOT_SET);
			pKey.addKey(ParameterKey.PARAMETER_KEY_3, ParameterKey.KEY_NOT_SET);
			pKey.addKey(ParameterKey.PARAMETER_KEY_4, ParameterKey.KEY_NOT_SET);
			pKey.addKey(ParameterKey.PARAMETER_KEY_5, ParameterKey.KEY_NOT_SET);
			pKey.addKey(ParameterKey.PARAMETER_KEY_6, ParameterKey.KEY_NOT_SET);
			pKey.addKey(ParameterKey.PARAMETER_KEY_7, ParameterKey.KEY_NOT_SET);
			pKey.addKey(ParameterKey.PARAMETER_KEY_8, ParameterKey.KEY_NOT_SET);
			pKey.addKey(ParameterKey.PARAMETER_KEY_9, ParameterKey.KEY_NOT_SET);
			pKey.addKey(ParameterKey.PARAMETER_KEY_10, ParameterKey.KEY_NOT_SET);
			List pDatas = ParameterData.retrieveAllParameterSet(null, pKey);
			for (Iterator ite = pDatas.iterator(); ite.hasNext();)
			{
				ParameterData pData = (ParameterData) ite.next();
				set.add(pData);
			}
			for (Iterator ite = set.iterator(); ite.hasNext();)
			{
				HashMap<String,String> temp = new HashMap();
				ParameterData pData = (ParameterData) ite.next();
				temp.put(pData.getKeys().get(ParameterKey.PARAMETER_KEY_2).toString(), pData.getData(ParameterData.PARAMETER_DATA_1));
				result.put(pData.getKeys().get(ParameterKey.PARAMETER_KEY_1).toString(),temp);
			}
			return result;
		}
		catch (Exception e)
		{
			LOG.debug("Error while retrieving account types : ", e);
		}
		return result;
	}
	

	/**
	 * Retrieve BANK_ABBV_NAME details for a given reference
	 *
	 * @param customerReference
	 * @throws GTPException
	 */
	public static String retrieveBankAbbvNameByCustomerReference(String customerReference)
			throws GTPException
	{
		ArrayList<Object> bindvalues = new ArrayList<Object>();
		bindvalues.add(customerReference);
		String SELECT_BANK_ABBV_NAME_BY_CUSTOMER_REFERENCE = "select BANK_ABBV_NAME from "
				+ TechnicalResourceProvider.TABLE_CUSTOMER_REFERENCE
					+ " where REFERENCE = ? order by REFERENCE ";
		Connection con = null;
		PreparedStatement preparedStmt = null;
		ResultSet rset = null;
		String result = null;
		try
		{
			// get a connection to the db
			con = PoolBrokerService.getConnection();
			// execute
			preparedStmt = con.prepareStatement(SELECT_BANK_ABBV_NAME_BY_CUSTOMER_REFERENCE);
			preparedStmt.setString(1, customerReference);
			rset = preparedStmt.executeQuery();
			// get the key values
			if (rset.next())
			{
				result = rset.getString(1);
			}
		}
		catch (Exception e)
		{
			throw new GTPException(null,
					"Error while retrieving bank abbv name with cust ref :" + bindvalues, e);
		}
		finally
		{
			Utils.closeResources(con, preparedStmt, rset);
		}
		return result;
	}

	/**
	 * Returns User's Owner Bank Abbreviated Name, if user company type is of Customer/Counterparty, else
	 * returns user's Company Abbreviated Name if user company type is of Bank Group/Bank
	 *
	 * @param user - GTPUser
	 * @return
	 */
	public static String retrieveBankAbbvName(GTPUser user)
	{
		if ((BusinessCodes.N010_CUSTOMER.equals(user.getCompanyType())
				|| BusinessCodes.N010_COUNTERPARTY.equals(user.getCompanyType()))
				&& StringUtils.isNotBlank(user.getOwnerBankAbbvname()))
		{
			return user.getOwnerBankAbbvname();
		}
		else if (BusinessCodes.N010_BANK_GROUP.equals(user.getCompanyType())
				|| BusinessCodes.N010_BANK.equals(user.getCompanyType()))
		{
			return user.getCompany_abbv_name();
		}
		return "";
	}

	/*
	 * Retrieve the abbreviated name from company
	 */
	public static String retrieveBeneficiaryAbbvNameFromCompany(int companyId, String companyAbbName)
			throws GTPException
	{
		Connection connection = null;
		PreparedStatement pstmt = null;
		List<Object> bindValues = new ArrayList<Object>();
		ResultSet rset = null;
		String beneficiaryAbbvName = null;
		try
		{
			// get a connection to the db
			connection = PoolBrokerService.getConnection();
			StringBuilder query = new StringBuilder();
			query.append("select ABBV_NAME  from ")
					.append(TechnicalResourceProvider.TABLE_MASTER_BENEFICIARY)
					.append(" where COMPANY_ID = ? and (BENEFICIARY_COMPANY_ABBV_NAME = ? or ABBV_NAME = ?) ");
			bindValues.add(companyId);
			bindValues.add(companyAbbName);
			bindValues.add(companyAbbName);
			// execute the query
			pstmt = connection.prepareStatement(query.toString());
			bindValueToPreparedStatement(pstmt, bindValues);
			rset = pstmt.executeQuery();
			if (rset.next())
			{
				beneficiaryAbbvName = rset.getString(1);
			}
			return beneficiaryAbbvName;
		}
		catch (Exception e)
		{
			throw new GTPException("Utils: unable to retrive beneficiary abbv name", e);
		}
		finally
		{
			Utils.closeResources(connection, pstmt, rset);
		}
	}

	/**
	 * Retrieve SWIFT bic code from bank abbv name
	 *
	 * @param abbv_name
	 * @param context
	 * @return
	 * @throws Exception
	 */
	public static String retrieveBICFrom(String abbv_name) throws GTPException
	{
		GTPCompany company = GTPSecurity.getCompany(abbv_name, BusinessCodes.N010_BANK);
		return company.getIso_code();
	}

	// * Retrieve a company from GTP internal storage using companyId as the key. This should be used for
	// * lists and data access only, since it won't go thru the security system. Returns an empty Company
	// * if no record is found in the database. * * @param companyId the Id of the company. * @return a
	// GTPCompany object. * @exception GTPException if there is a problem accessing the storage. Raja: I
	// really don't understand why this method is written??? we should have got the company abject from
	// GRPSecurity. I am retaining this method and changed the code inside This methods implementation is
	// being changed due to we bring PARAMETERDATA into core columns
	public static GTPCompany retrieveCompanyData(int companyId) throws GTPException
	{
		GTPCompany company = GTPSecurity.getCompanyInstance();
		try
		{
			// This is being commented as we bring PARAMETERDATA into core columns
			company = GTPSecurity.getCompany(companyId);
			return company;
		}
		catch (CompanyNotFoundException e)
		{
			GTPException.log("Exception while retrieving company", e);
			return company;
		}
		catch (Exception e)
		{
			LOG.error("E10003 - Error while retrieving company : ", e);
			throw new GTPException(null, "E10003 - Error while retrieving company : ", e);
		}
	}

	// * Retrieve a company from GTP internal storage using abbvName as the key. This should be used for
	// * lists and data access only, since it won't go thru the security system. Returns an empty Company
	// * if no record is found in the database. * * @param abbvName the abbreviated name company. *
	// @return a GTPCompany object. * @exception GTPException if there is a problem accessing the
	// storage. Raja: I really don't understand why this method is written??? we should have got the
	// company abject from GRPSecurity. I am retaining this method and changed the code inside This
	// methods implementation is being changed due to we bring PARAMETERDATA into core columns
	public static GTPCompany retrieveCompanyData(String abbvName) throws GTPException
	{
		GTPCompany company = GTPSecurity.getCompanyInstance();
		try
		{
			// This is being commented as we bring PARAMETERDATA into core columns
			company = GTPSecurity.getCompany(abbvName);
			return company;
		}
		catch (CompanyNotFoundException e)
		{
			GTPException.log("Exception in retrieveCompanyData", e);
			return company;
		}
		catch (Exception e)
		{
			GTPException.log("E10003 - Error while retrieving company :", e);
			throw new GTPException(null, "E10003 - Error while retrieving company : ", e);
		}
	}

	/*
	 * Retrieve the counterparty as a MTP company based on the counterparty abbreviated name.
	 */
	public static GTPCompany retrieveCounterparty(int companyId, String abbvName) throws GTPException
	{
		Connection connection = null;
		PreparedStatement pstmt = null;
		List<Object> bindValues = new ArrayList<Object>();
		ResultSet rset = null;
		GTPCompany company = null;
		String companyAbbvName = null;
		try
		{
			// get a connection to the db
			connection = PoolBrokerService.getConnection();
			StringBuilder query = new StringBuilder();
			query.append("select distinct BENEFICIARY_COMPANY_ABBV_NAME from ")
					.append(TechnicalResourceProvider.TABLE_MASTER_BENEFICIARY)
					.append(" where COMPANY_ID = ? and ABBV_NAME = ? ");
			bindValues.add(companyId);
			bindValues.add(abbvName);
			// execute the query
			pstmt = connection.prepareStatement(query.toString());
			bindValueToPreparedStatement(pstmt, bindValues);
			rset = pstmt.executeQuery();
			if (rset.next())
			{
				companyAbbvName = rset.getString(1);
			}
			if (rset.next())
			{
				LOG.debug(
						"Utils:  more than one counterparty for company="
								+ companyId
									+ " and counterparty abbv name="
									+ abbvName);
			}
			rset.close();
			if (companyAbbvName != null)
			{
				company = GTPSecurity.getCompany(
						companyAbbvName,
							DefaultResourceProvider.CUSTOMER_COUNTERPARTY_TYPE_LIST);
			}
			return company;
		}
		catch (Exception e)
		{
			throw new GTPException("Utils: unable to retrive counterparty", e);
		}
		finally
		{
			Utils.closeResources(connection, pstmt, rset);
		}
	}

	/**
	 * Retrieve the entity name from customer company_id and the counter party abbreviated name.
	 *
	 * @param companyId
	 * @param abbvName
	 * @return
	 * @throws GTPException
	 */
	public static String retrieveCounterpartyEntity(int companyId, String abbvName) throws GTPException
	{
		Connection connection = null;
		PreparedStatement pstmt = null;
		List<Object> bindValues = new ArrayList<Object>();
		ResultSet rset = null;
		String entityName = null;
		try
		{
			// get a connection to the db
			connection = PoolBrokerService.getConnection();
			StringBuilder query = new StringBuilder();
			query.append("select entity from ")
					.append(TechnicalResourceProvider.TABLE_MASTER_BENEFICIARY)
					.append(" where COMPANY_ID = ? and ABBV_NAME = ? ");
			bindValues.add(companyId);
			bindValues.add(abbvName);
			// execute the query
			pstmt = connection.prepareStatement(query.toString());
			bindValueToPreparedStatement(pstmt, bindValues);
			rset = pstmt.executeQuery();
			if (rset.next())
			{
				entityName = rset.getString(1);
			}
			if (rset.next())
			{
				LOG.debug(
						"Utils:  more than one entity for company="
								+ companyId
									+ " and counterparty abbv name="
									+ abbvName);
			}
			rset.close();
			return entityName;
		}
		catch (Exception e)
		{
			throw new GTPException("Utils: unable to retrive counterparty", e);
		}
		finally
		{
			Utils.closeResources(connection, pstmt, rset);
		}
	}

	/**
	 * Retrieve the counterparty reference associated to a BaselineCreditNote. It is possible only if the
	 * counterparty is associated with the same bank as the issuing party. If several references are
	 * available, the default one is returned. Otherwise, no reference is returned.
	 *
	 * @param TransactionProductFile
	 * @param counterparty
	 * @throws Exception
	 */
	public static String retrieveCounterpartyReference(TransactionProductFile baselineFile,
			GTPCompany counterparty) throws GTPException
	{
		String counterpartyReference = null;
		String mainBankAbbvName = baselineFile.getMain_bank().getAbbv_name().getStringValue();
		try
		{
			GTPCompany mainBank = GTPSecurity.getCompany(mainBankAbbvName);
			CustomerReferenceSet customerReferenceSet = new CustomerReferenceSet();
			customerReferenceSet.retrieveByCustomerIdBankId(
					counterparty.getIdAsInteger(),
						mainBank.getIdAsInteger());
			if (customerReferenceSet.getListOfCustomerReferences().size() == 1)
			{
				Object obj = customerReferenceSet.getListOfCustomerReferences().iterator().next();
				counterpartyReference = ((CustomerReference) obj).getReference();
			}
			else
			{
				CustomerReference customerReference;
				Iterator customerReferenceIterator = customerReferenceSet.getListOfCustomerReferences()
						.iterator();
				while (customerReferenceIterator.hasNext())
				{
					customerReference = (CustomerReference) customerReferenceIterator.next();
					if (BusinessCodes.N034_YES
							.equals(customerReference.getDefaultReference().getStringValue()))
					{
						counterpartyReference = customerReference.getReference();
						break;
					}
				}
			}
		}
		catch (GTPException gtpException)
		{
			LOG.error(
					"retrieveCounterpartyReference, error upon retrieving counterparty reference.",
						gtpException);
		}
		return counterpartyReference;
	}

	/**
	 * Retrieve internal account type as per the bank account type
	 *
	 * @param acctType
	 * @param company_id
	 * @return String as internal account type
	 * @throws Exception
	 */
	public static String retrieveInternalAccountType(String bankAcctType, String company_id)
			throws GTPException
	{
		String internalType = null;
		try
		{
			String externalTypeTrim = bankAcctType == null ? null : bankAcctType.trim();
			ParameterKey keys = new ParameterKey();
			keys.setCompany_id(company_id);
			keys.setParm_id(Parameters.ACCOUNT_TYPE_MAPPING);
			keys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
			keys.addKey(ParameterKey.PARAMETER_KEY_1, externalTypeTrim);
			List list = ParameterData.retrieveBestMatchParameterSet(keys);
			if (!list.isEmpty())
			{
				ParameterData paramData = (ParameterData) list.get(0);
				internalType = paramData.getData(ParameterData.PARAMETER_DATA_1);
			}
			else
			{
				String msg = "Account type, retrieve, can't find Account Type: " + bankAcctType;
				LOG.error(msg);
				throw new GTPException(msg);
			}

			return internalType;

		}
		catch (Exception e)
		{
			String msg = "Account type, retrieve, unable to retrieve Account type: "
					+ bankAcctType
						+ ", error:"
						+ e.getMessage();
			LOG.error(msg, e);
			throw new GTPException(msg, e);

		}
	}

	/**
	 * Retrieve type code and description in xml format
	 *
	 * @param data
	 * @param productCode
	 * @param parameterId
	 * @throws GTPException
	 * @return xmlString
	 */
	public static String retrieveProductTypeCodeXml(RunData data, String productCode, String parameterId)
			throws GTPException
	{
		StringBuilder xmlBuffer = new StringBuilder();
		ListComparator tmpComparator = null;
		tmpComparator = new ListComparator(LONG_DESC, CODE_VAL, true);
		ListElementSet tmpSet = CodeData.retrieveCodeData(
					DefaultResourceProvider.BRANCH_CODE,
					Integer.toString(((GTPUser) data.getUser()).getCompanyId()),
					productCode,
					BusinessCodes.N047_WILDCARD,
					parameterId,
					((GTPUser) data.getUser()).getLanguage(),
					tmpComparator,true,null);
		String codeValue = null;
		String codeDescription = null;
		xmlBuffer.append("<").append(TechnicalResourceProvider.PRODUCT_TYPE_CODE).append(">");
		for (Iterator itr = tmpSet.elements(); itr.hasNext();)
		{
			ListElement element = (ListElement) itr.next();
			codeValue = (String) element.getData(CODE_VAL, "");
			if (CodeData.WILDCARD.equals(codeValue))
			{
				continue;
			}
			codeDescription = (String) element.getData(LONG_DESC, "");
			xmlBuffer.append("<product_type_details>");
			xmlBuffer.append("<product_type_description>")
					.append(codeDescription)
					.append("</product_type_description>");
			xmlBuffer.append("<product_type_code>").append(codeValue).append("</product_type_code>");
			xmlBuffer.append("</product_type_details>");
		}
		xmlBuffer.append("</").append(TechnicalResourceProvider.PRODUCT_TYPE_CODE).append(">");
		return xmlBuffer.toString();
	}
	
	/**
	 * Retrieve type code and description in xml format
	 *
	 * @param data
	 * @param productCode
	 * @param parameterId
	 * @throws GTPException
	 * @return xmlString
	 */
	public static boolean isValidGuaranteeType(RunData data, String productCode, String parameterId, String guaranteeType)
			throws GTPException
	{
		ListComparator tmpComparator = null;
		tmpComparator = new ListComparator(LONG_DESC, CODE_VAL, true);
		ListElementSet tmpSet = CodeData.retrieveCodeData(
					DefaultResourceProvider.BRANCH_CODE,
					Integer.toString(((GTPUser) data.getUser()).getCompanyId()),
					productCode,
					BusinessCodes.N047_WILDCARD,
					parameterId,
					((GTPUser) data.getUser()).getLanguage(),
					tmpComparator,true,null);
		String codeValue = null;
		ArrayList<String> codeValues = new ArrayList<String>();
		for (Iterator itr = tmpSet.elements(); itr.hasNext();)
		{
			ListElement element = (ListElement) itr.next();
			codeValue = (String) element.getData(CODE_VAL, "");
			codeValues.add(codeValue);		
		}
		
		if (codeValues.contains(guaranteeType)) 
		{
			return true;
		}
		return false;
	}

	public static String retrieveTransferPurposeDesc(RunData data, String transferPurposeCode)
			throws GTPException
	{
		ListComparator tmpComparator = null;
		Map codeMap = new HashMap<String, String>();
		tmpComparator = new ListComparator(LONG_DESC, CODE_VAL, true);
		ListElementSet tmpSet = CodeData.retrieveCodeData(
				data,
					DefaultResourceProvider.BRANCH_CODE,
					String.valueOf(((GTPUser) data.getUser()).getCompanyId()),
					BusinessCodes.N001_WILDCARD,
					BusinessCodes.N047_WILDCARD,
					Parameters.TRANSFER_PURPOSE,
					((GTPUser) data.getUser()).getLanguage(),
					tmpComparator,null);
		String codeValue = null;
		String codeDescription = null;
		for (Iterator itr = tmpSet.elements(); itr.hasNext();)
		{
			ListElement element = (ListElement) itr.next();
			codeValue = (String) element.getData(CODE_VAL, "");
			codeDescription = (String) element.getData(LONG_DESC, "");
			codeMap.put(codeValue, codeDescription);
		}
		return (String) codeMap.get(transferPurposeCode);
	}

	public static String retrieveTransferPurposeDescRTGS(RunData data, String transferPurposeCode)
			throws GTPException
	{
		ListComparator tmpComparator = null;
		Map codeMap = new HashMap<String, String>();
		tmpComparator = new ListComparator(LONG_DESC, CODE_VAL, true);
		ListElementSet tmpSet = CodeData.retrieveCodeData(
				data,
					DefaultResourceProvider.BRANCH_CODE,
					String.valueOf(((GTPUser) data.getUser()).getCompanyId()),
					BusinessCodes.N001_FT,
					BusinessCodes.N047_HK_RTGS,
					Parameters.TRANSFER_PURPOSE,
					((GTPUser) data.getUser()).getLanguage(),
					tmpComparator,null);
		String codeValue = null;
		String codeDescription = null;
		for (Iterator itr = tmpSet.elements(); itr.hasNext();)
		{
			ListElement element = (ListElement) itr.next();
			codeValue = (String) element.getData(CODE_VAL, "");
			codeDescription = (String) element.getData(LONG_DESC, "");
			codeMap.put(codeValue, codeDescription);
		}
		return (String) codeMap.get(transferPurposeCode);
	}
	

	/**
	 * This method retrieves the user first name, last name and company name from our local user copy
	 * table GTP_USER. Important: This query is not related to jurisdiciton data, but only to informative
	 * data. It therefore don't go through GTPSecurity facade. Creation date: (18/01/2002 12:03:51)
	 */
	public static GTPUser retrieveUserData(int userId) throws GTPException
	{
		//If present return the light weight GTPUser from cache
		GTPUser user = null;
		user = FAOApplicationCacheUtils.getLightWeightGtpUserFromCache(userId);
		if(user != null) {
			LOG.debug("Retrieving Lite GTPUser from cache.");
			return user;
		}else {
			user = getLightWeightGTPUser(userId);
			FAOApplicationCacheUtils.updateLightWeightGtpUserInCache(userId, user);
		}
		
		return user;
	}

	private static GTPUser getLightWeightGTPUser(int userId) throws GTPException
	{
		GTPUser user = null;
		try
		{
			user = GTPSecurity.getUserInstance();
		}
		catch (UnknownEntityException uee)
		{
			throw new GTPException(uee);
		}
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		StringBuilder query = new StringBuilder();
		try
		{
			// Get a connection
			con = PoolBrokerService.getConnection();
			query.append(
					"Select GTP_USER.user_id, GTP_USER.login_id, GTP_USER.first_name, GTP_USER.last_name, GTP_USER.company_abbv_name, ");
			query.append(
					" GTP_USER.company_id, GTP_USER.language, GTP_USER.cur_code, GTP_COMPANY.type, GTP_USER.email, GTP_USER.phone, GTP_USER.correspondence_language ");
			query.append(" from GTP_USER, GTP_COMPANY ");
			query.append(" where GTP_USER.user_id = ? ");
			query.append(" and GTP_USER.company_id = GTP_COMPANY.company_id");
			stmt = con.prepareStatement(query.toString());
			stmt.setInt(1, userId);
			rset = stmt.executeQuery();
			if (rset.next())
			{
				user.setId(rset.getInt(1));
				user.setName(rset.getString(2));
				user.setFirst_name(rset.getString(3));
				user.setLast_name(rset.getString(4));
				user.setCompany_abbv_name(rset.getString(5));
				user.setCompanyId(rset.getBigDecimal(6, 2).intValue());
				user.setLanguage(rset.getString(7));
				user.setCur_code(rset.getString(8));
				user.setCompanyType(rset.getString(9));
				user.setEmail(rset.getString(10));
				user.setPhone(rset.getString(11));
				user.setCorrespondenceLanguage(rset.getString(12));
			}
			return user;
		}
		catch (Exception e)
		{
			throw new GTPException(null, "Error retrieving user data from GTP_USER", e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
	}

	public static Document retrieveUserDataAsDocument(int userId, RunData data) throws GTPException
	{
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		StringBuilder query = new StringBuilder();
		try
		{
			// Get a connection
			con = PoolBrokerService.getConnection();
			query.append("Select GTP_USER.company_abbv_name, GTP_COMPANY.type, GTP_USER.login_id ");
			query.append(" from GTP_USER, GTP_COMPANY ");
			query.append(" where GTP_USER.user_id =? ");
			query.append(" and GTP_USER.company_id=GTP_COMPANY.company_id ");
			stmt = con.prepareStatement(query.toString());
			stmt.setInt(1, userId);
			rset = stmt.executeQuery();
			if (rset.next())
			{
				GTPCompany company = GTPSecurity.getCompany(rset.getString(1), rset.getString(2));
				GTPUser user = GTPSecurity.getUser(rset.getString(3), company);
				try
				{
					DocumentBuilderFactory dbf = XMLUtils.getDocumentBuilderFactory();
					DocumentBuilder dBuilder = dbf.newDocumentBuilder();
					Document doc = dBuilder.parse(
							new InputSource(new StringReader("<user>"
									+ user.toXML(((GTPUser) data.getUser()).getLanguage())
										+ "</user>")));
					return doc;
				}
				catch (Exception e)
				{
					throw new GTPException("Utils, Failed to build user data as document.", e);
				}
			}
			return null;
		}
		catch (Exception e)
		{
			throw new GTPException(null, "Utils, Error retrieving user data from GTP_USER", e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
	}

	/**
	 * Flags a set of fields as non-persistent for a BulkObject instance. Any field marked as
	 * non-persistent does not get included in UPDATE
	 *
	 * @param target
	 * @param excludedFields
	 */
	public static void setNonPersistedFieldsForBulkObject(Object target, List<String> excludedFields)
	{
		if (target instanceof BulkObject)
		{
			((BulkObject) target).setNonPersistedFields(excludedFields);
		}
	}

	public static void setXmlTagValueFromXPath(Document document, String xpathString, Element value)
			throws TransformerException
	{
		Node node = XPathAPI.selectSingleNode(document, xpathString);
		if (node != null)
		{
			node.appendChild(value);
		}
	}

	/**
	 * Sets a specific tag value in a XML document based on a Xpath expression
	 *
	 * @param xmlString
	 * @param xmlTagName
	 * @return
	 * @throws TransformerException
	 * @throws Exception
	 */
	public static void setXmlTagValueFromXPath(Document document, String xpathString, String value)
			throws TransformerException
	{
		Node node = XPathAPI.selectSingleNode(document, xpathString);
		if (node != null)
		{
			node.setTextContent(value);
		}
	}

	/**
	 * This function sorts an array of display elements. A display element is defines as an array of 2
	 * elements : - the first one is the value to sort, - the second element is an Integer object
	 * representing the index in the initial list.
	 *
	 * @param displayOrder
	 * @return The sorted array.
	 */
	public static Object[][] sortDisplayElements(Object[][] displayOrder)
	{
		// Sort order attributes
		int size = displayOrder.length;
		int j = 0;
		int h = 1;
		// int v = 0;
		Object[] element;
		while (((h * 3) + 1) < size)
		{
			h = (3 * h) + 1;
		}
		while (h > 0)
		{
			for (int i = h - 1; i < size; i++)
			{
				element = displayOrder[i];
				j = i;
				for (j = i; (j >= h)
						&& (((String) (displayOrder[j - h])[0])
								.compareTo((String) element[0]) > 0); j -= h)
				{
					displayOrder[j] = displayOrder[j - h];
				}
				displayOrder[j] = element;
			}
			h = h / 3;
		}
		return displayOrder;
	}

	/**
	 * Output the spellout string corresponding to the number passed, in the language required. Note:
	 * this is currently implemented for english ("en") only. For other languages the decimal number
	 * representation is returned.
	 *
	 * @param String Language
	 * @param BigDecimal Number
	 * @param String Currency
	 * @return String of Amount in words.
	 */
	public static String spellout(String language, BigDecimal number, String currency)
	{
		try
		{
			// Needs locale support Currently it is only for English
			String curMajor = currency;
			String curMinor = EMPTY_STRING;
			Currency cur = CurrencyData.getCurrency(currency);
			curMajor = cur.getMajor_name().getValue();
			curMinor = cur.getMinor_name().getValue();
			Long pos = number.longValue();
			int dec = number.subtract(new BigDecimal(EMPTY_STRING + number.intValue()))
					.unscaledValue()
					.intValue();
			if (dec == 0)
			{
				return spellout(pos,language) + " " + curMajor;
			}
			return spellout(pos, language)
					+ " "
						+ curMajor
						+ " and "
						+ spellout(new Long(dec), language)
						+ " "
						+ curMinor;
		}
		catch (Exception e)
		{
			GTPException.log("Exception in spellout", e);
			return currency + " " + number.toString();
		}
	}

	/**
	 * Output the spellout string corresponding to the number passed, in the language required. The
	 * string is supposed to be expressed in the internal representation (if required, you can use the
	 * ConvertTools transformation methods to get this internal representation) Note: this is currently
	 * implemented for english ("en") only. For other languages the decimal number representation is
	 * returned.
	 */
	public static String spellout(String language, String number, String currency)
	{
		try
		{
			if (FRENCH_LANGUAGE.equals(language))
			{
				// to handle the 'en' format numbers from the screen
				if (number.contains(",") && number.contains("."))
				{
					String formattedNum = number.replace(",", " ");
					number = formattedNum.replace(".", ",");
				}
				return spellout(
						language,
							ConvertTools.stringAmountToBigDecimal(
									number,
										ConvertTools.INTERNAL_DIGIT_DECIMAL_DELIMITER_FRENCH,
										ConvertTools.INTERNAL_DIGIT_GROUPING_SEPARATOR_FRENCH),
							currency);
			}

			return spellout(
					language,
						ConvertTools.stringAmountToBigDecimal(
								number,
									ConvertTools.INTERNAL_DIGIT_DECIMAL_DELIMITER,
									ConvertTools.INTERNAL_DIGIT_GROUPING_SEPARATOR),
						currency);
			// todo: check why this below method doesn't wotk with some decimals
			// return spellout(language, ConvertTools.stringAmountToBigDecimal(number), currency);
		}
		catch (Exception e)
		{
			GTPException.log("Exception in spellout", e);
			return currency + " " + number;
		}
	}

	public static String[] splitValues(String value)
	{
		int startIndex = value.indexOf('[');
		int endIndex = value.indexOf(']');
		String resultValue = value.substring(startIndex + 1, endIndex);
		return resultValue.split(", ");
	}
	
	public static void synchronizeAttachment(String attachmentIdStr, String status) throws GTPException
	{
		int attachmentID = StringUtils.isEmpty(attachmentIdStr) ? 0 : Integer.parseInt(attachmentIdStr);
		synchronizeAttachment(attachmentID, status);
	}

	public static void synchronizeAttachment(int attachmentId, String status) throws GTPException
	{
		Connection con = null;
		PreparedStatement psmt = null;
		StringBuilder query = new StringBuilder();
		try
		{
			// get a connection to the db
			con = PoolBrokerService.getConnection();
			query.append("update GTP_ATTACHMENT_TNX set status = ? where attachment_id = ? ");
			psmt = con.prepareStatement(query.toString());
			psmt.setString(1, status);
			psmt.setInt(2, attachmentId);
			psmt.executeUpdate();
		}
		catch (Exception e)
		{
			throw new GTPException("synchronize Attachment ", e);
		}
		finally
		{
			Utils.closeResources(con, psmt);
		}
	}
	
	public static void updateAttachmentTableCustomerID(String companyIDStr, String attachmentIDStr)
			throws GTPException
	{
		int companyID = StringUtils.isEmpty(companyIDStr) ? 0 : Integer.parseInt(companyIDStr);
		int attachmentID = StringUtils.isEmpty(attachmentIDStr) ? 0 : Integer.parseInt(attachmentIDStr);
		
		updateAttachmentTableCustomerID(companyID, attachmentID);
	}
	
	public static void updateAttachmentTableStatusNull(String attachmentId) 
			throws GTPException
	{
		int attachmentID = StringUtils.isEmpty(attachmentId) ? 0 : Integer.parseInt(attachmentId);
		
		updateAttachmentTableStatusNull(attachmentID);
	}
	
	public static void updateAttachmentTableStatusNull(int attachmentID)
			throws GTPException
	{
		LOG.info("Entering - Utils.updateAttachmentTableStatusNull()");
		Connection con = null;
		PreparedStatement psmt = null;
		List<Object> bindValues = new ArrayList<Object>();
		int updateCount = 0;
		try
		{
			con = PoolBrokerService.getConnection();
			bindValues.add(attachmentID);
			psmt = con.prepareStatement(Utils.SQL_UPDATE_ATTACHMENT_TNX_TABLE_STATUS_NULL);
			bindValueToPreparedStatement(psmt, bindValues);
			updateCount = psmt.executeUpdate();
			LOG.info("Number of records updated : " + updateCount);
		}
		catch (Exception e)
		{
			throw new GTPException("synchronize Attachment ", e);
		}
		finally
		{
			Utils.closeResources(con, psmt);
		}
		LOG.info("Leaving - Utils.updateAttachmentTableStatusNull()");
	}
	

	/**
	 * This method updates the customer-id for whom the attachment should be accessible.
	 *
	 * @param customerID
	 * @param attachmentID
	 * @throws GTPException
	 */
	public static void updateAttachmentTableCustomerID(int customerID, int attachmentID)
			throws GTPException
	{
		LOG.info("Entering - Utils.updateAttachmentTableCustomerID()");
		Connection con = null;
		PreparedStatement psmt = null;
		List<Object> bindValues = new ArrayList<Object>();
		int updateCount = 0;
		try
		{
			con = PoolBrokerService.getConnection();
			bindValues.add(customerID);
			bindValues.add(attachmentID);
			psmt = con.prepareStatement(Utils.SQL_UPDATE_ATTACHMENT_TNX_TABLE_CUSTOMER_ID_COLUMN);
			bindValueToPreparedStatement(psmt, bindValues);
			updateCount = psmt.executeUpdate();
			LOG.info("Number of records updated : " + updateCount);
		}
		catch (Exception e)
		{
			throw new GTPException("synchronize Attachment ", e);
		}
		finally
		{
			Utils.closeResources(con, psmt);
		}
		LOG.info("Leaving - Utils.updateAttachmentTableCustomerID()");
	}

	/**
	 * This method returns <b>boolean</b>:
	 * <ul>
	 * <li><code>TRUE</code>, if the Bulk File Upload attachment is valid to get mapped to the
	 * customer.</li>
	 * <li><code>FALSE</code>, if the Bulk File Upload attachment is already mapped to specific
	 * customer.</li>
	 * </ul>
	 *
	 * @param data
	 * @param attachmentID
	 * @return {@link Boolean}
	 * @throws GTPException
	 */
	public static boolean isAttachmentValidForBeneFileUploaded(RunData data, String attachmentID)
	{
		LOG.info("Entering - Utils.isAttachmentValidForBeneFileUploaded()");
		Connection con = null;
		PreparedStatement psmt = null;
		ResultSet resultSet = null;
		List<Object> bindValues = new ArrayList<Object>();
		boolean attachmentValid = true;
		try
		{
			con = PoolBrokerService.getConnection();
			bindValues.add(StringUtils.isEmpty(attachmentID)? 0: Integer.parseInt(attachmentID));
			psmt = con
					.prepareStatement(Utils.SQL_SELECT_NONLINKED_CUSTOMER_ID_FROM_ATTACHMENT_TNX_TABLE);
			bindValueToPreparedStatement(psmt, bindValues);
			resultSet = psmt.executeQuery();
			if (resultSet.next() && StringUtils.isNotBlank(resultSet.getString(1)))
			{
				attachmentValid = false;
				LOG.info(
						"This beneficiary file upload, attachment record is already linked to customer.");
			}
		}
		catch (Exception e)
		{
			LOG.error(
					"Error occurred while identifying whether the attachment is mapped to the customer or not.",
						e);
		}
		finally
		{
			Utils.closeResources(con, psmt, resultSet);
		}
		LOG.info("Leaving - Utils.isAttachmentValidForBeneFileUploaded()");
		return attachmentValid;
	}

	/**
	 * This method returns <b>boolean</b>:
	 * <ul>
	 * <li><code>TRUE</code>, if the Bulk File Upload attachment is valid to get mapped to the
	 * customer.</li>
	 * <li><code>FALSE</code>, if the Bulk File Upload attachment is already mapped to specific
	 * customer.</li>
	 * </ul>
	 *
	 * @param data
	 * @param attachmentID
	 * @return {@link Boolean}
	 * @throws GTPException
	 */
	public static boolean isAttachmentValidForCounterpartyFileUploaded(RunData data, String attachmentID)
	{
		LOG.info("Entering - Utils.isAttachmentValidForCounterpartyFileUploaded()");
		Connection con = null;
		PreparedStatement psmt = null;
		ResultSet resultSet = null;
		List<Object> bindValues = new ArrayList<Object>();
		boolean attachmentValid = true;
		try
		{
			con = PoolBrokerService.getConnection();
			bindValues.add(attachmentID);
			psmt = con
					.prepareStatement(Utils.SQL_SELECT_NONLINKED_CUSTOMER_ID_FROM_ATTACHMENT_TNX_TABLE);
			bindValueToPreparedStatement(psmt, bindValues);
			resultSet = psmt.executeQuery();
			if (resultSet.next() && StringUtils.isNotBlank(resultSet.getString(1)))
			{
				attachmentValid = false;
				LOG.info(
						"This counterparty file upload, attachment record is already linked to customer.");
			}
		}
		catch (Exception e)
		{
			LOG.error(
					"Error occurred while identifying whether the attachment is mapped to the customer or not.",
						e);
		}
		finally
		{
			Utils.closeResources(con, psmt, resultSet);
		}
		LOG.info("Leaving - Utils.isAttachmentValidForCounterpartyFileUploaded()");
		return attachmentValid;
	}

	/**
	 * Convert the String Date into a screen representation. Creation date: (8/31/00 8:16:15 AM)
	 *
	 * @return java.lang.String
	 * @param stringDate java.lang.String
	 */
	public static String transformNiceDate(String stringDate, GTPUser user, String dateConf,
			String timeConf) throws Exception
	{
		String userBankTimeZone = null;
		if (user != null && null != user.getTemp(TechnicalResourceProvider.USER_BANK_TIME_ZONE))
		{
			userBankTimeZone = String
					.valueOf(user.getTemp(TechnicalResourceProvider.USER_BANK_TIME_ZONE));
		}
		String language = ((user != null) && (user.getLanguage() != null)) ? user.getLanguage()
				: DefaultResourceProvider.LANGUAGE;
		String timeZoneId = (userBankTimeZone != null) ? userBankTimeZone
				: DefaultResourceProvider.TIMEZONE;
		TimeZone tm = TimeZone.getTimeZone(timeZoneId);
		Date date = new Date((Integer.parseInt(stringDate.substring(0, 4)) - 1900),
				(Integer.parseInt(stringDate.substring(4, 6)) - 1),
				Integer.parseInt(stringDate.substring(6, 8)),
				Integer.parseInt(stringDate.substring(8, 10)),
				Integer.parseInt(stringDate.substring(10, 12)),
				Integer.parseInt(stringDate.substring(12, 14)));
		return transformNiceDate(new Timestamp(date.getTime()), tm, language, dateConf, timeConf);
	}

	public static String convertToNiceDate(String stringDate, GTPUser user, String dateConf,
			String timeConf) throws Exception
	{
		String userBankTimeZone = null;
		if (user != null && null != user.getTemp(TechnicalResourceProvider.USER_BANK_TIME_ZONE))
		{
			userBankTimeZone = String
					.valueOf(user.getTemp(TechnicalResourceProvider.USER_BANK_TIME_ZONE));
		}
		String language = ((user != null) && (user.getLanguage() != null)) ? user.getLanguage()
				: DefaultResourceProvider.LANGUAGE;
		String timeZoneId = (userBankTimeZone != null) ? userBankTimeZone
				: DefaultResourceProvider.TIMEZONE;
		TimeZone tm = TimeZone.getTimeZone(timeZoneId);
		Date date = new Date((Integer.parseInt(stringDate.substring(0, 4)) - 1900),
				(Integer.parseInt(stringDate.substring(5, 7)) - 1),
				Integer.parseInt(stringDate.substring(8, 10)),
				Integer.parseInt(stringDate.substring(11, 13)),
				Integer.parseInt(stringDate.substring(14, 16)),
				Integer.parseInt(stringDate.substring(17, 19)));
		return transformNiceDate(new Timestamp(date.getTime()), tm, language, dateConf, timeConf);
	}
	public static String transformNiceDate(String inputDate, String dateConf, String timeConf)
			throws GTPException
	{
		try
		{
			return transformNiceDate(inputDate, null, dateConf, timeConf);
		}
		catch (Exception e)
		{
			throw new GTPException("Error in transformNiceDate", e);
		}
	}

	/**
	 * Transform timestamp value to string value in default timezone
	 * 
	 * @param timestamp
	 * @return String
	 */
	public static String transformNiceDateWithTimeZone(Timestamp timestamp, TimeZone bankTimeZone)
	{
		return transformNiceDate(
				timestamp,
					bankTimeZone,
					DefaultResourceProvider.LANGUAGE,
					"FULL",
					"FULL");
	}

	/**
	 * Transform datestamp value to string value.
	 * 
	 * @param timestamp
	 * @return String
	 */
	public static String transformOnlyNiceDate(Timestamp timestamp, TimeZone bankTimeZone)
	{
		return transformNiceDate(
				timestamp,
					bankTimeZone,
					DefaultResourceProvider.LANGUAGE,
					"FULL",
					null);
	}

	/**
	 * Transform datestamp value to string value.
	 * 
	 * @param timestamp
	 * @return String
	 */
	public static String transformOnlyNiceDateWithoutTimeZone(Timestamp timestamp, TimeZone bankTimeZone)
	{
		return transformNiceDateWithoutTimeZone(
				timestamp,
					bankTimeZone,
					DefaultResourceProvider.LANGUAGE,
					"FULL",
					null);
	}

	public static String transformNiceDateWithoutTimeZone(Timestamp inputDate, TimeZone timezone,
			String language, String dateConf, String timeConf)
	{
		Calendar cal = Calendar.getInstance(timezone);
		cal.set(
				inputDate.getYear() + 1900,
					inputDate.getMonth(),
					inputDate.getDate(),
					inputDate.getHours(),
					inputDate.getMinutes(),
					inputDate.getSeconds());
		int dateFormat;
		if (dateConf.equals(FULL))
		{
			dateFormat = DateFormat.FULL;
		}
		else if (dateConf.equals(LONG))
		{
			dateFormat = DateFormat.LONG;
		}
		else if (dateConf.equals(MEDIUM))
		{
			dateFormat = DateFormat.MEDIUM;
		}
		else
		{
			dateFormat = DateFormat.SHORT;
		}
		int timeFormat;
		DateFormat formatOfDate = null;
		if (timeConf != null)
		{
			if (timeConf.equals(FULL))
			{
				timeFormat = DateFormat.FULL;
			}
			else if (timeConf.equals(LONG))
			{
				timeFormat = DateFormat.LONG;
			}
			else if (timeConf.equals(MEDIUM))
			{
				timeFormat = DateFormat.MEDIUM;
			}
			else
			{
				timeFormat = DateFormat.SHORT;
			}
			formatOfDate = DateFormat
					.getDateTimeInstance(dateFormat, timeFormat, new Locale(language, EMPTY_STRING));
			formatOfDate.setTimeZone(timezone);
		}
		else
		{
			formatOfDate = DateFormat.getDateInstance(dateFormat, new Locale(language, EMPTY_STRING));
		}
		// For Short date, we use the default localized version
		if (dateFormat == DateFormat.SHORT)
		{
			formatOfDate = new SimpleDateFormat(
					Localization.getString(language, TIMEZONE_DATE_TIME_FORMAT).trim());
			formatOfDate.setTimeZone(timezone);
		}
		return formatOfDate.format(cal.getTime());
	}

	public static String transformNiceDateWithoutTimeZone(Timestamp timestamp, TimeZone bankTimeZone)
	{
		return transformNiceDateWithoutTimeZone(
				timestamp,
					bankTimeZone,
					DefaultResourceProvider.LANGUAGE,
					"FULL",
					"FULL");
	}

	/**
	 * Transform a date into a well formatted date string
	 *
	 * @param inputDate
	 * @param dateConf
	 * @param timeConf
	 * @return String
	 */
	public static String transformNiceDate(Timestamp inputDate)
	{
		return new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(inputDate);
	}
	
	public static String transformNiceDate(Timestamp inputDate, String userLanguage)
	{
		SimpleDateFormat formatter = new SimpleDateFormat(
				Localization.getGTPString(userLanguage, TechnicalResourceProvider.DATE_TIME_FORMAT).trim());
		return formatter.format(inputDate).toString();
	}

	/**
	 * Transform a date into a well formatted date string
	 *
	 * @param inputDate
	 * @param dateConf
	 * @param timeConf
	 * @return String
	 */
	public static String transformNiceDate(Timestamp inputDate, GTPUser user, String dateConf,
			String timeConf)
	{
		String userBankTimeZone = null;
		if (user != null)
		{
			userBankTimeZone = String
					.valueOf(user.getTemp(TechnicalResourceProvider.USER_BANK_TIME_ZONE));
			if (userBankTimeZone.equalsIgnoreCase("null")) {
			GTPCompany company;
			try
			{
				company = GTPSecurity.getCompany(user.getCompany_abbv_name());
				if (GTPSecurity.isBank(company))
				{
					userBankTimeZone = (!StringUtils.isEmpty(company.getTimeZone())) ? company.getTimeZone()
							: userBankTimeZone;
				}
				else
				{
					GTPCompany bank = GTPSecurity.getCompany(company.getOwner_id());
					userBankTimeZone = (!StringUtils.isEmpty(bank.getTimeZone())) ? bank.getTimeZone()
							:userBankTimeZone;
				}
			}
			catch (CompanyNotFoundException e)
			{
				LOG.error("This company does not exist" + e.getMessage(), e);
			}
			catch (GTPException e)
			{
				LOG.error(e.getMessage(), e);
			}
			}
		}
		String language = ((user != null) && (user.getLanguage() != null)) ? user.getLanguage()
				: DefaultResourceProvider.LANGUAGE;
		String timeZoneId = ((user != null) && (userBankTimeZone != null)) ? userBankTimeZone
				: DefaultResourceProvider.TIMEZONE;
		TimeZone tm = TimeZone.getTimeZone(timeZoneId);
		Date date = new Date(inputDate.getYear(), inputDate.getMonth(), inputDate.getDate(),
				inputDate.getHours(), inputDate.getMinutes(), inputDate.getSeconds());
		return transformNiceDate(new Timestamp(date.getTime()), tm, language, dateConf, timeConf);
	}

	/**
	 * Transform a date into a well formatted date string
	 *
	 * @param inputDate
	 * @param dateConf
	 * @param timeConf
	 * @return String
	 */
	public static String transformNiceDate(Timestamp inputDate, TimeZone userTimezone, String language,
			String dateConf, String timeConf)
	{
		TimeZone timezone = (userTimezone != null) ? userTimezone
				: TimeZone.getTimeZone(DefaultResourceProvider.TIMEZONE);
		Date date = new Date(inputDate.getYear(), inputDate.getMonth(), inputDate.getDate(),
				inputDate.getHours(), inputDate.getMinutes(), inputDate.getSeconds());
		int dateFormat;
		if (dateConf.equals(FULL))
		{
			dateFormat = DateFormat.FULL;
		}
		else if (dateConf.equals(LONG))
		{
			dateFormat = DateFormat.LONG;
		}
		else if (dateConf.equals(MEDIUM))
		{
			dateFormat = DateFormat.MEDIUM;
		}
		else
		{
			dateFormat = DateFormat.SHORT;
		}
		int timeFormat;
		DateFormat formatOfDate = null;
		if (timeConf != null)
		{
			if (timeConf.equals(FULL))
			{
				timeFormat = DateFormat.FULL;
			}
			else if (timeConf.equals(LONG))
			{
				timeFormat = DateFormat.LONG;
			}
			else if (timeConf.equals(MEDIUM))
			{
				timeFormat = DateFormat.MEDIUM;
			}
			else
			{
				timeFormat = DateFormat.SHORT;
			}
			formatOfDate = DateFormat
					.getDateTimeInstance(dateFormat, timeFormat, new Locale(language, EMPTY_STRING));
			formatOfDate.setTimeZone(timezone);
		}
		else
		{
			formatOfDate = DateFormat.getDateInstance(dateFormat, new Locale(language, EMPTY_STRING));
		}
		// For Short date, we use the default localized version
		if (dateFormat == DateFormat.SHORT)
		{
			formatOfDate = new SimpleDateFormat(
					Localization.getString(language, TIMEZONE_DATE_TIME_FORMAT).trim());
			formatOfDate.setTimeZone(timezone);
		}
		return formatOfDate.format(date);
	}

	/**
	 * Transform a date into a well formatted date string
	 *
	 * @param inputDate
	 * @param dateConf
	 * @param timeConf
	 * @return String
	 */
	public static String transformToTMADate(Timestamp inputDate)
	{
		return new SimpleDateFormat("yyyy-MM-dd'T'hh:mm:ss").format(inputDate);
	}

	/**
	 * Converts the TMA time format to Portal format
	 *
	 * @param inputDate
	 * @return
	 * @throws ParseException
	 */
	public static Timestamp transformToTMADateInISO(String inputDate) throws ParseException
	{
		Timestamp ts = null;
		if (!StringUtils.isEmpty(inputDate))
		{
			String inputFormat = "yyyy-MM-dd'T'HH:mm:ss";
			SimpleDateFormat tmaDateTimeFormat = new SimpleDateFormat(inputFormat);
			Date dt = null;
			try
			{
				dt = tmaDateTimeFormat.parse(inputDate);
			}
			catch (ParseException pe)
			{
				inputFormat = "yyyy-MM-dd";
				tmaDateTimeFormat = new SimpleDateFormat(inputFormat);
				dt = tmaDateTimeFormat.parse(inputDate);
			}
			ts = Timestamp.valueOf(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(dt));
		}
		return ts;
	}

	public static String transformToTMADateInISO(Timestamp inputDate)
	{
		return new SimpleDateFormat("yyyy-MM-dd").format(inputDate);
	}

	public static String trimAmount(String amountValue)
	{
		String trimeAmountInDigits = null;
		if (null != amountValue)
		{
			String amountInDigits = amountValue;
			int dotIndex = amountInDigits.indexOf('.');
			int strlength = amountInDigits.length();
			trimeAmountInDigits = amountInDigits;
			if (dotIndex != -1)
			{
				for (int v = strlength; v > dotIndex; v--)
				{
					int n = amountInDigits.charAt(v - 1);
					if ((n == '0') || (n == '.'))
					{
						trimeAmountInDigits = trimeAmountInDigits.substring(0, v - 1);
					}
					else
					{
						break;
					}
				}
			}
		}
		return trimeAmountInDigits;
	}

	/**
	 * The function used for trim the value
	 *
	 * @param strValue
	 * @return the string
	 * @throws GTPException
	 */
	public static String trimTheValue(String strValue) throws GTPException
	{
		if (null != strValue)
		{
			return strValue.trim();
		}
		else
		{
			throw new GTPException("The input value is null");
		}
	}

	/**
	 * Update list of Attachments Information from DB. Creation date: (16/12/2000 16:44:58)
	 */
	public static final void updateAttachmentsInfo(TransactionProductFile productFile)
			throws GTPException
	{
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		String referenceId = productFile.getRef_id().getValue();
		String tnxId = productFile.getTnx_id().getValue();
		StringBuilder query = new StringBuilder();
		try
		{
			// get a connection to the db
			con = PoolBrokerService.getConnection();
			query.append("select attachment_id ")
					.append(" from ")
					.append(TechnicalResourceProvider.TABLE_ATTACHMENT)
					.append(" where ref_id= ? and tnx_id= ? ");
			stmt = con.prepareStatement(query.toString());
			stmt.setString(1, referenceId);
			stmt.setString(2, tnxId);
			rset = stmt.executeQuery();
			while (rset.next())
			{
				String attId = (rset.getString(1) != null ? rset.getString(1) : "");
				Attachment tmpAtt = new Attachment();
				tmpAtt.retrieveAttachmentsFromTnx(referenceId, tnxId, attId);
				productFile.getListOfAttachments().add(tmpAtt);
			}
		}
		catch (GTPException gtpException)
		{
			throw gtpException;
		}
		catch (SQLException sqle)
		{
			if (query.length() == 0)
			{
				query = new StringBuilder("No Statement");
			}
			throw new GTPException(null, "updateAttachmentsInfo - " + query.toString(), sqle);
		}
		catch (Exception e)
		{
			if (query.length() == 0)
			{
				query = new StringBuilder("No Statement");
			}
			throw new GTPException(null, "updateAttachmentsInfo - " + query.toString(), e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
	}

	/**
	 * if(showProdSpecificBOCustRef &&
	 * !BOReferenceBrokerService.isValidCustomerReference(customerReference, productCode, subProdCode))
	 * Validates if similar entry exists in the master table in case of a sequential matrix line
	 *
	 * @param authorisationTnxFile
	 * @return
	 */
	public static boolean validateAuthorisation(AuthorisationFile authorisationFile)
	{
		// AuthorisationTnx file-> authorisation + list of levels
		Authorisation authorisation = authorisationFile.getAuthorisation();
		List<Level> newLevels = authorisationFile.getLevels();
		String isSequential = authorisation.getSequential().getValue();
		List<String> newMatrixLineRoles = new ArrayList<String>(newLevels.size());
		for (Level level : newLevels)
		{
			newMatrixLineRoles.add(level.role_id.getStringValue());
		}
		List<AuthorisationFile> existingAuthorisationsList = AuthorisationFile
				.retrieveAuthorisationList(authorisation);
		List<Level> existingLevels = null;
		List<String> existingMatrixLineRoles = null;
		for (AuthorisationFile existingAuthorisationFile : existingAuthorisationsList)
		{
			Authorisation existingAuthorisation = existingAuthorisationFile.getAuthorisation();
			if ((existingAuthorisation != null)
					&& !existingAuthorisation.getMatrix_id()
							.getValue()
							.equals(authorisation.getMatrix_id().getValue()))
			{
				existingLevels = existingAuthorisationFile.getLevels();
				// Check the number of levels
				if (newLevels.size() == existingLevels.size())
				{
					// For single level sequential/non sequential doesnot matter
					if (newLevels.size() == 1)
					{
						// If level roles are same
						if (newLevels.get(0)
								.getRole_id()
								.getValue()
								.equals(existingLevels.get(0).getRole_id().getValue()))
						{
							return false;
						}
					}
					else // For more than 1 role in levels
					{
						existingMatrixLineRoles = new ArrayList<String>(existingLevels.size());
						for (Level level : existingLevels)
						{
							existingMatrixLineRoles.add(level.role_id.getStringValue());
						}
						// Non Sequential case
						if (BusinessCodes.N034_NO.equals(isSequential))
						{
							for (int i = 0; i < newMatrixLineRoles.size(); i++)
							{
								existingMatrixLineRoles.remove(newMatrixLineRoles.get(i));
							}
						}
						else // Sequential case
						{
							for (int i = 0; i < newMatrixLineRoles.size(); i++)
							{
								if (newMatrixLineRoles.get(i).equals(existingMatrixLineRoles.get(0)))
								{
									existingMatrixLineRoles.remove(newMatrixLineRoles.get(i));
								}
							}
						}
						// If the existing matrix line is empty it means all roles are same in the new
						// authorisation
						if (existingMatrixLineRoles.isEmpty())
						{
							return false;
						}
					}
				}
			}
		}
		return true;
	}

	/**
	 * Validates if similar entry exists in the master table in case of a sequential matrix line when
	 * maker checker is enabled
	 *
	 * @param authorisationTnxFile
	 * @return
	 */
	public static boolean validateAuthorisation(AuthorisationTnxFile authorisationFile)
	{
		// AuthorisationTnx file-> authorisation + list of levels
		AuthorisationTnx authorisation = authorisationFile.getAuthorisationTnx();
		List<LevelTnx> newLevels = authorisationFile.getLevels();
		String isSequential = authorisation.getSequential().getValue();
		List<String> newMatrixLineRoles = new ArrayList<String>(newLevels.size());
		for (LevelTnx level : newLevels)
		{
			newMatrixLineRoles.add(level.role_id.getStringValue());
		}
		List<AuthorisationFile> existingAuthorisationsList = AuthorisationTnxFile
				.retrieveAuthorisationList(authorisation);
		List<Level> existingLevels = null;
		List<String> existingMatrixLineRoles = null;
		for (AuthorisationFile existingAuthorisationFile : existingAuthorisationsList)
		{
			Authorisation existingAuthorisation = existingAuthorisationFile.getAuthorisation();
			if ((existingAuthorisation != null)
					&& !existingAuthorisation.getMatrix_id()
							.getValue()
							.equals(authorisation.getMatrix_id().getValue()))
			{
				existingLevels = existingAuthorisationFile.getLevels();
				// Check the number of levels
				if (newLevels.size() == existingLevels.size())
				{
					// For single level sequential/non sequential doesnot matter
					if (newLevels.size() == 1)
					{
						// If level roles are same
						if (newLevels.get(0)
								.getRole_id()
								.getValue()
								.equals(existingLevels.get(0).getRole_id().getValue()))
						{
							return false;
						}
					}
					else // For more than 1 role in levels
					{
						existingMatrixLineRoles = new ArrayList<String>(existingLevels.size());
						for (Level level : existingLevels)
						{
							existingMatrixLineRoles.add(level.role_id.getStringValue());
						}
						// Non Sequential case
						if (BusinessCodes.N034_NO.equals(isSequential))
						{
							for (int i = 0; i < newMatrixLineRoles.size(); i++)
							{
								existingMatrixLineRoles.remove(newMatrixLineRoles.get(i));
							}
						}
						else // Sequential case
						{
							for (int i = 0; i < newMatrixLineRoles.size(); i++)
							{
								if (newMatrixLineRoles.get(i).equals(existingMatrixLineRoles.get(0)))
								{
									existingMatrixLineRoles.remove(newMatrixLineRoles.get(i));
								}
							}
						}
						// If the existing matrix line is empty it means all roles are same in the new
						// authorisation
						if (existingMatrixLineRoles.isEmpty())
						{
							return false;
						}
					}
				}
			}
		}
		return true;
	}

	/**
	 * This method validates the customer reference in the Transaction Product file.
	 *
	 * @param theFile
	 * @throws GTPBusinessValidationException
	 */
	public static void validateBOSpecificCustomerReference(TransactionProductFile theFile)
			throws GTPBusinessValidationException
	{
		String customerReference = theFile.getProduct().getSenderReference().getStringValue();
		String productCode = theFile.getProduct_code().getStringValue();
		String subProdCode = theFile.getSub_product_code().getStringValue();
		Object[] arg =
		{ theFile.getRef_id().getStringValue() };
		try
		{
			if (showProdSpecificBOCustRef
					&& !BOReferenceBrokerService
							.isValidCustomerReference(customerReference, productCode, subProdCode))
			{
				throw new GTPBusinessValidationException("Encountered some Technical Error!!",
						ErrorCodes.CFB_ERROR_54, arg);
			}
		}
		catch (GTPException e)
		{
			throw new GTPBusinessValidationException("Exception: encountered some Technical Error!!",
					ErrorCodes.CFB_ERROR_54, arg, e);
		}
	}

	/**
	 * Validate the email id provided for each entry
	 */
	public static boolean ValidateEmailId(String email)
	{
		// TODO introduce standared default email validation in common class
		String EMAIL_REGEX = DefaultResourceProvider.EMAIL_FORMAT_REGEX;
		if (!email.matches(EMAIL_REGEX))
		{
			return false;
		}
		return true;
	}

	/**
	 * Validate multiple email id provided for each entry
	 */
	public static boolean ValidateEmailMultipleId(String email)
	{
		String[] emailArray = email.split(";");
		for (String emailAddr : emailArray)
		{
			if (!ValidateEmailId(emailAddr))
			{
				return false;
			}
		}
		return true;
	}

	/**
	 * Validate the Swift Code provided for each entry - Applicable for Remittance
	 */
	public static boolean ValidateSwiftCode(String bicCode, String country)
	{
		if (StringUtils.isEmpty(bicCode))
		{
			return true;
		}
		boolean isvalidSwiftCode = false;
		// get keys based on the values
		Connection con = null;
		PreparedStatement preparedStmt = null;
		ResultSet rset = null;
		List<Object> bindValues = new ArrayList<>();
		String sqlOtherBank = "select bic, bank_name, city, country, address, postCode from "
				+ TechnicalResourceProvider.TABLE_BANK_DATA
					+ " where type = '01' and bic = ? ";
		try
		{
			// get a connection to the db
			con = PoolBrokerService.getConnection();
			String query = sqlOtherBank;
			bindValues.add(bicCode);
			if (!StringUtils.isEmpty(country))
			{
				query = query + " and country = ?";
				bindValues.add(country);
			}
			// execute
			preparedStmt = con.prepareStatement(query);
			bindValueToPreparedStatement(preparedStmt, bindValues);
			rset = preparedStmt.executeQuery();
			// get the key values
			if (rset.next())
			{
				isvalidSwiftCode = true;
			}
		}
		catch (Exception e)
		{
			GTPException.log("Exception while  validating the swift code", e);
		}
		finally
		{
			Utils.closeResources(con, preparedStmt, rset);
		}
		return isvalidSwiftCode;
	}

	/**
	 * gets the random number
	 *
	 * @param aStart - random starting number
	 * @param aEnd - random ending number
	 * @param aRandom
	 */
	private static void generateRandomInteger(int aStart, int aEnd, Random aRandom, Set unqueSet)
	{
		if (aStart > aEnd)
		{
			throw new IllegalArgumentException("Start cannot exceed End.");
		}
		// get the range, casting to long to avoid overflow problems
		long range = ((long) aEnd - (long) aStart) + 1;
		// compute a fraction of the range, 0 <= frac < range
		long fraction = (long) (range * aRandom.nextDouble());
		int randomNumber = (int) (fraction + aStart);
		unqueSet.add(randomNumber);
	}

	/*	*//**
			 * Output the english spellout string corresponding to the int parameter
			 *//*
				private static String spellout(int x)
				{
				// The following is used for number to litteral conversion English litteral definition
				String[] ones =
				{ "zero", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine" };
				String[] teens =
				{ "ten", "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen",
						"eighteen", "nineteen" };
				String[] tens =
				{ EMPTY_STRING, "ten", "twenty", "thirty", "forty", "fifty", "sixty", "seventy", "eighty",
						"ninety" };
				String hundred = " hundred";
				String[] thousands =
				{ " thousand", " million", " billion", " trillion" };
				if (x < 10)
				{
					return ones[x];
				}
				if (x < 20)
				{
					return teens[x - 10];
				}
				if (x < 100)
				{
					if ((x % 10) == 0)
					{
						return tens[x / 10];
					}
					return tens[x / 10] + "-" + ones[x % 10];
				}
				if (x < 1000)
				{
					if ((x % 100) == 0)
					{
						return ones[x / 100] + hundred;
					}
					return ones[x / 100] + hundred + " " + spellout(x % 100);
				}
				if (x < 1000000)
				{
					if ((x % 1000) == 0)
					{
						return spellout(x / 1000) + thousands[0];
					}
					return spellout(x / 1000) + thousands[0] + " " + spellout(x % 1000);
				}
				if (x < 1000000000)
				{
					if ((x % 1000000) == 0)
					{
						return spellout(x / 1000000) + thousands[1];
					}
					return spellout(x / 1000000) + thousands[1] + " " + spellout(x % 1000000);
				}
				//
				return EMPTY_STRING + x;
				}*/

	/**
	 * Output the english spellout string corresponding to the int parameter
	 * 
	 * @param language
	 * @param Long number
	 * @return String of Amount in words.
	 */
	private static String spellout(Long x, String language)
	{
		// The following is used for number to litteral conversion if (showProdSpecificBOCustRef) English
		// litteral definition Needs locale support
		if (ENGLISH_LANGUAGE.equals(language))
		{
			String[] ones =
			{ "Zero", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine" };
			String[] teens =
			{ "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen",
					"Eighteen", "Nineteen" };
			String[] tens =
			{ EMPTY_STRING, "Ten", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty",
					"Ninety" };
			String hundred = " Hundred";
			String[] thousands =
			{ " Thousand", " Million", " Billion", " Trillion" };

			String spellout = spellvalidation(language, x, ones, teens, tens, hundred, thousands);
			return spellout;
		}
		else if (FRENCH_LANGUAGE.equals(language))
		{
			String[] ones =
			{ "Z�ro", "Un", "Deux", "Trois", "Quatre", "Cinq", "Six", "Sept", "Huit", "Neuf" };
			String[] teens =
			{ "Dix", "Onze", "Douze", "Treize", "Quatorze", "Quinze", "Seize", "Dix-sept", "Dix-huit",
					"Dix-neuf" };
			String[] tens =
			{ EMPTY_STRING, "Dix", "Vingt", "Trente", "Quarante", "Cinquante", "Soixante",
					"Soixante-dix", "Quatre-vingts", "Quatre-vingt-dix" };
			String hundred = " Cent";
			String[] thousands =
			{ " Mille", " Millions", " Milliard", " Billion" };

			String spellout = spellvalidation(language, x, ones, teens, tens, hundred, thousands);
			return spellout;
		}
		return EMPTY_STRING + x;
	}

	private static String spellvalidation(String language, Long x, String[] ones, String[] teens,
			String[] tens, String hundred, String[] thousands)
	{

		if (x < 10)
		{
			return ones[x.intValue()];
		}
		if (x < 20)
		{
			return teens[x.intValue() - 10];
		}
		if (x < 100)
		{
			if ((x % 10) == 0)
			{
				return tens[x.intValue() / 10];
			}
			return tens[x.intValue() / 10] + "-" + ones[x.intValue() % 10];
		}
		if (x < 1000)
		{
			if ((x % 100) == 0)
			{
				return ones[x.intValue() / 100] + hundred;
			}
			return ones[x.intValue() / 100] + hundred + " " + spellout((x % 100), language);
		}
		if (x < 1000000)
		{
			if ((x % 1000) == 0)
			{
				return spellout((x / 1000), language) + thousands[0];
			}
			return spellout((x / 1000), language) + thousands[0] + " " + spellout((x % 1000), language);
		}
		if (x < 1000000000)
		{
			if ((x % 1000000) == 0)
			{
				return spellout((x / 1000000), language) + thousands[1];
			}
			return spellout((x / 1000000), language)
					+ thousands[1]
						+ " "
						+ spellout((x % 1000000), language);
		}
		if (x < 1000000000000L)
		{
			if ((x % 1000000000) == 0)
			{
				return spellout((x / 1000000000), language) + thousands[2];
			}
			return spellout((x / 1000000000), language)
					+ thousands[2]
						+ " "
						+ spellout((x % 1000000000), language);
		}
		if (x < 1000000000000000L)
		{
			if ((x % 1000000000000L) == 0)
			{
				return spellout((x / 1000000000000L), language) + thousands[3];
			}
			return spellout((x / 1000000000000L), language)
					+ thousands[3]
						+ " "
						+ spellout((x % 1000000000000L), language);
		}
		return EMPTY_STRING + x;
	}

	/**
	 * * Returns an XML content containing country wise postal code length
	 *
	 * @return String
	 * @throws GTPException
	 */
	public String getPostalCodesLength(boolean header) throws GTPException
	{
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		StringBuilder xmlBuffer = new StringBuilder();
		try
		{
			con = PoolBrokerService.getConnection();
			pstmt = con.prepareStatement(SQL_POSTAL_CODES_LENGTH);
			rs = pstmt.executeQuery();
			if (header)
			{
				xmlBuffer.append("<postal_codes>");
			}
			while (rs.next())
			{
				xmlBuffer.append("<postal_code>");
				xmlBuffer.append("<code>").append(rs.getString(1)).append("</code>");
				xmlBuffer.append("<length>").append(rs.getString(2)).append("</length>");
				xmlBuffer.append("</postal_code>");
			}
			if (header)
			{
				xmlBuffer.append("</postal_codes>");
			}
			pstmt.close();
			pstmt = null;
		}
		catch (Exception e)
		{
			throw new GTPException(null, "Utils, Error retrieving user data from GTP_USER", e);
		}
		finally
		{
			Utils.closeResources(con, pstmt, rs);
		}
		return xmlBuffer.toString();
	}

	/**
	 * Returns a Node with processing bank details, if notification of guarantee MT798 message (MT762)
	 * contains a different iso_code than the one sent on initiation.
	 *
	 * @return String refId
	 * @return String tnxId
	 * @return String isoCode
	 * @throws GTPException
	 */
	public Node getProcessingBank(String refId, String tnxId, String isoCode) throws GTPException
	{
		try
		{
			Document result = XMLUtils.getDocumentBuilderFactory().newDocumentBuilder().newDocument();
			Node root = result.createElement("processing_bank");
			result.appendChild(root);
			if (BusinessCodes.N001_BG.equals(refId.substring(0, 2)))
			{
				Node bank_abbv_name = result.createElement("abbv_name");
				root.appendChild(bank_abbv_name);
				Node bank_name = result.createElement("name");
				root.appendChild(bank_name);
				Node bank_address_1 = result.createElement("address_line_1");
				root.appendChild(bank_address_1);
				Node bank_address_2 = result.createElement("address_line_2");
				root.appendChild(bank_address_2);
				Node bank_dom = result.createElement("address_dom");
				root.appendChild(bank_dom);
				Node bank_iso_code = result.createElement("iso_code");
				root.appendChild(bank_iso_code);
				if (StringUtils.isNotEmpty(tnxId))
				{
					BankerGuaranteeFile theFile = new BankerGuaranteeFile();
					theFile.retrieveFileFromTnx(refId, tnxId);
					if (!isoCode.equals(theFile.getProcessing_bank().getIso_code().getValue()))
					{
						List<Map<String, Object>> list = queryStaticBanksWithIsoCode(
								isoCode,
									theFile.getCompany_id().getValue());
						if (list.isEmpty())
						{
							bank_abbv_name.setTextContent(isoCode);
							bank_name.setTextContent(isoCode);
							bank_address_1.setTextContent(isoCode);
							bank_address_2.setTextContent(isoCode);
							bank_dom.setTextContent(isoCode);
							bank_iso_code.setTextContent(isoCode);
						}
						else
						{
							Map<String, Object> map = list.get(0);
							bank_abbv_name.setTextContent((String) map.get("abbvName"));
							bank_name.setTextContent((String) map.get("name"));
							bank_address_1.setTextContent((String) map.get("addressLine_1"));
							bank_address_2.setTextContent((String) map.get("addressLine_2"));
							bank_dom.setTextContent((String) map.get("dom"));
							bank_iso_code.setTextContent(isoCode);
						}
					}
					else
					{
						bank_abbv_name
								.setTextContent(theFile.getProcessing_bank().getAbbv_name().getValue());
						bank_name.setTextContent(theFile.getProcessing_bank().getName().getValue());
						bank_address_1.setTextContent(
								theFile.getProcessing_bank().getAddress_line_1().getValue());
						bank_address_2.setTextContent(
								theFile.getProcessing_bank().getAddress_line_2().getValue());
						bank_dom.setTextContent(theFile.getProcessing_bank().getDom().getValue());
						bank_iso_code
								.setTextContent(theFile.getProcessing_bank().getIso_code().getValue());
					}
				}
				else
				{
					MasterBankerGuaranteeFile masterFile = new MasterBankerGuaranteeFile();
					masterFile.retrieveFileFromExisting(refId);
					if (!isoCode.equals(masterFile.getProcessing_bank().getIso_code().getValue()))
					{
						List<Map<String, Object>> list = queryStaticBanksWithIsoCode(
								isoCode,
									masterFile.getCompany_id().getValue());
						if (list.isEmpty())
						{
							bank_abbv_name.setTextContent(isoCode);
							bank_name.setTextContent(isoCode);
							bank_address_1.setTextContent(isoCode);
							bank_address_2.setTextContent(isoCode);
							bank_dom.setTextContent(isoCode);
							bank_iso_code.setTextContent(isoCode);
						}
						else
						{
							Map<String, Object> map = list.get(0);
							bank_abbv_name.setTextContent((String) map.get("abbvName"));
							bank_name.setTextContent((String) map.get("name"));
							bank_address_1.setTextContent((String) map.get("addressLine_1"));
							bank_address_2.setTextContent((String) map.get("addressLine_2"));
							bank_dom.setTextContent((String) map.get("dom"));
							bank_iso_code.setTextContent(isoCode);
						}
					}
					else
					{
						bank_abbv_name.setTextContent(
								masterFile.getProcessing_bank().getAbbv_name().getValue());
						bank_name.setTextContent(masterFile.getProcessing_bank().getName().getValue());
						bank_address_1.setTextContent(
								masterFile.getProcessing_bank().getAddress_line_1().getValue());
						bank_address_2.setTextContent(
								masterFile.getProcessing_bank().getAddress_line_2().getValue());
						bank_dom.setTextContent(masterFile.getProcessing_bank().getDom().getValue());
						bank_iso_code.setTextContent(
								masterFile.getProcessing_bank().getIso_code().getValue());
					}
				}
			}
			return result;
		}
		catch (Exception e)
		{
			LOG.error("Error While retrieving processing bank");
			throw new GTPException(e);
		}
	}

	/**
	 * Returns the tnx_id of an invoice from the database
	 *
	 * @return String tnx_id of the bulked invoice. Returns null if the invoice is not yet bulked.
	 */
	public String getTnxIdForInvoiceBulked(String bulk_ref_id, String invoice_ref_id) throws GTPException
	{
		StringBuilder query = new StringBuilder();
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		String tnx_id = null;
		List<Object> bindVariable = new ArrayList<Object>();
		try
		{
			query.append("SELECT tnx_id FROM ");
			query.append(TechnicalResourceProvider.TABLE_PRODUCT_PO_TNX);
			query.append(" WHERE bulk_ref_id = ?");
			bindVariable.add(bulk_ref_id);
			query.append(" AND ref_id = ?");
			bindVariable.add(invoice_ref_id);
			con = PoolBrokerService.getConnection();
			stmt = con.prepareStatement(query.toString());
			bindValueToPreparedStatement(stmt, bindVariable);
			rset = stmt.executeQuery();
			while (rset.next())
			{
				tnx_id = rset.getString("tnx_id");
			}
		}
		catch (Exception e)
		{
			throw new GTPException(e.getMessage(), e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
		return tnx_id;
	}

	/**
	 * Returns an XML content containing country wise postal code length
	 *
	 * @return boolean true - if buyer BIC editable, false - if buyer BIC non-editable
	 */
	public boolean isBuyerBICEditable()
	{
		return DefaultResourceProvider.IO_BUYER_BANK_BIC_EDITABLE;
	}

	
	/**
	 * Retrieve an Entity
	 *
	 * @param company_abbv_nam
	 * @param abbv_name
	 * @return true if exists
	 */
	public boolean isEntityExist(String companyId, String entityAbbvName) throws GTPException
	{
		int company_Id = !StringUtils.isEmpty(companyId)? Integer.parseInt(companyId) : 0;
		return isEntityExist(company_Id, entityAbbvName);
	}
	public boolean isEntityExist(int companyId1, String entityAbbvName) throws GTPException
	{
		Entity entity = new Entity();
		entityAbbvName = entityAbbvName.toUpperCase();
		entity.abbv_name = new StringField(entityAbbvName);
		entity.company_id = new IdField(companyId1);
		// get keys based on the values
		Connection con = null;
		PreparedStatement preparedStmt = null;
		ResultSet rset = null;
		boolean flag = false;
		try
		{
			StringBuilder queryString = new StringBuilder();
			// Create query string to get the keys of the bulk object
			con = PoolBrokerService.getConnection();
			if (!GTPSecurity.isMakerCheckerEnabled())
			{
				queryString.append(" select GTP_ENTITY.ENTITY_ID from ")
						.append(TechnicalResourceProvider.TABLE_ENTITY)
						.append(" where company_id = ? and UPPER(abbv_name) = ?  ");
			}
			else
			{
				queryString.append(" select GTP_ENTITY.ENTITY_ID from ")
						.append(TechnicalResourceProvider.TABLE_ENTITY)
						.append(" where company_id = ? and UPPER(abbv_name) = ?  ")
						.append(" UNION ")
						.append(" select GTP_ENTITY_TNX.ENTITY_ID from ")
						.append(TechnicalResourceProvider.TABLE_ENTITY_TNX)
						.append(" where company_id = ? and UPPER(abbv_name) = ?  ")
						.append(" and tnx_stat_code in (")
						.append(BusinessCodes.N004_INCOMPLETE)
						.append(",")
						.append(BusinessCodes.N004_UNCONTROLLED)
						.append(",")
						.append(BusinessCodes.N004_CHECKER_RETURN)
						.append(")");
			}
			// get a connection to the db execute
			preparedStmt = con.prepareStatement(queryString.toString());
			preparedStmt.setInt(1, companyId1);
			preparedStmt.setString(2, entityAbbvName);
			if (GTPSecurity.isMakerCheckerEnabled())
			{
				preparedStmt.setInt(3, companyId1);
				preparedStmt.setString(4, entityAbbvName);
			}
			rset = preparedStmt.executeQuery();
			// get the key values
			if (rset.next())
			{
				flag = true;
			}
			return flag;
		}
		catch (Exception e)
		{
			throw new GTPException(null, "Retrieve Enity, query=", e);
		}
		finally
		{
			Utils.closeResources(con, preparedStmt, rset);
		}
	}

	/**
	 * @param isoCode
	 * @return
	 * @throws Exception
	 */
	public List<Map<String, Object>> queryStaticBanksWithIsoCode(String isoCode, int companyId)
			throws GTPException
	{
		Connection con = null;
		PreparedStatement pStmt = null;
		ResultSet rSet = null;
		List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
		try
		{
			con = PoolBrokerService.getConnection();
			pStmt = con.prepareStatement(SQL_QUERY_STATIC_BANKS);
			pStmt.setString(1, isoCode);
			pStmt.setInt(2, companyId);
			rSet = pStmt.executeQuery();
			while (rSet.next())
			{
				// abbv_name
				String abbvName = rSet.getString(1);
				// Name
				String name = rSet.getString(2);
				// address_line_1
				String addressLine_1 = rSet.getString(3);
				// address_line_2
				String addressLine_2 = rSet.getString(4);
				// address_dom
				String dom = rSet.getString(5);
				Map<String, Object> map = new HashMap<String, Object>();
				map.put("abbvName", abbvName);
				map.put("name", name);
				map.put("addressLine_1", addressLine_1);
				map.put("addressLine_2", addressLine_2);
				map.put("dom", dom);
				list.add(map);
			}
		}
		catch (SQLException sqlException)
		{
			LOG.error(
					TechnicalResourceProvider.SQL_EXCEPTION_MSG + sqlException.getMessage(),
						sqlException);
		}
		catch (Exception e)
		{
			LOG.error("Error while retreiving the static bank data", e);
			throw new GTPException("Error in bigDecimalToAmountString", e);
		}
		finally
		{
			Utils.closeResources(con, pStmt, rSet);
		}
		return list;
	}

	/**
	 * This method returns comma separated entities for the given company.
	 *
	 * @param companyAbbvName
	 * @return String
	 */
	public String getEntityArrayForCompany(String companyAbbvName)
	{
		try
		{
			GTPCompany company = GTPSecurity.getCompany(companyAbbvName);
			StringBuilder entityArray = new StringBuilder();
			List<Entity> entities = Entity.retrieveFromCompany(company.getIdAsString());
			Iterator<Entity> itr = entities.iterator();
			while (itr.hasNext())
			{
				entityArray.append(itr.next().getAbbv_name());
				if (itr.hasNext())
				{
					entityArray.append(",");
				}
			}
			return entityArray.toString();
		}
		catch (CompanyNotFoundException e)
		{
			LOG.error("Company with abbreviated name " + companyAbbvName + " not found.", e);
		}
		catch (GTPException e)
		{
			LOG.error(e.getMessage(), e);
		}
		return "";
	}

	/**
	 * Convert InternalDateDate To Millisecond
	 *
	 * @param user
	 * @param datatoMaintain
	 */
	public static void convertLargeParamDateToMilliseconds(GTPUser user,
			LargeParameterData datatoMaintain)
	{
		HashMap<String, String> element;
		SimpleDateFormat sdf = new SimpleDateFormat(INTERNAL_DATE_FORMAT);
		int j = datatoMaintain.getData().size();
		for (int i = 0; i < j; i++)
		{
			try
			{
				element = (HashMap<String, String>) datatoMaintain.getData().get(i);
				if (element.get(LargeParameterData.PARAMETER_DATA_1) != null)
				{
					Date startDate;
					startDate = sdf.parse((element.get(LargeParameterData.PARAMETER_DATA_1)));
					long timeinmillis = startDate.getTime();
					element.put(LargeParameterData.PARAMETER_DATA_1, Long.toString(timeinmillis));
				}
			}
			catch (ParseException e)
			{
				LOG.error("Something wrong with parsing date");
			}
		}
	}

	/**
	 * Get the existing user account PAB flag
	 *
	 * @param userId
	 * @param accountNo
	 * @param entityAbbvName
	 * @return String
	 * @throws Exception
	 */
	public static String getUserAccountPABFlag(String userId, String accountNo, String entityAbbvName)
			throws GTPException
	{
		Connection connection = null;
		PreparedStatement statement = null;
		ResultSet resultSet = null;
		try
		{
			connection = PoolBrokerService.getConnection();
			StringBuilder query = new StringBuilder();
			query.append(USER_ACCOUNT_PAB_FLAG);
			statement = connection.prepareStatement(query.toString());
			statement.setString(1, userId);
			statement.setString(2, accountNo);
			statement.setString(3, entityAbbvName);
			resultSet = statement.executeQuery();
			if (resultSet.next())
			{
				return resultSet.getString(1);
			}
		}
		catch (Exception e)
		{
			LOG.error("error on get user Account pab flag accountNo " + accountNo, e);
		}
		finally
		{
			Utils.closeResources(connection, statement, resultSet);
		}
		return null;
	}

	public static void validateSenderReference(String xmlResultMsg) throws GTPException
	{
		DocumentBuilder docBuilder;
		try
		{
			docBuilder = XMLUtils.getDocumentBuilderFactory().newDocumentBuilder();
			Document document = docBuilder.parse(new InputSource(new StringReader(xmlResultMsg)));
			NodeIterator iterRef = XPathAPI
					.selectNodeIterator(document, "/MeridianMessages/MeridianMessage/SenderReference");
			List<String> refIdList = null;
			Node senderReference = iterRef.nextNode();
			refIdList = new ArrayList<String>();
			while (senderReference != null)
			{
				refIdList.add(senderReference.getTextContent());
				senderReference = iterRef.nextNode();
			}
			for (int i = 1; i < refIdList.size(); i++)
			{
				if (!refIdList.get(0).equals(refIdList.get(i)))
				{
					throw new GTPException("Sender Reference Mismatch for MT710 and MT711");
				}
			}
		}
		catch (ParserConfigurationException e)
		{
			throw new GTPException(e);
		}
		catch (TransformerException e)
		{
			throw new GTPException(e);
		}
		catch (SAXException e)
		{
			throw new GTPException(e);
		}
		catch (IOException e)
		{
			throw new GTPException(e);
		}
	}

	/**
	 * Get the tnx id for LC when ref id of LC is given
	 *
	 * @param refId
	 * @return String
	 * @throws Exception
	 */
	public static String getTnxIdforLC(String refId) throws GTPException
	{
		StringBuilder query = new StringBuilder();
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		String childTnxId = null;
		query.append("SELECT tnx_id FROM ");
		query.append(TechnicalResourceProvider.TABLE_PRODUCT_LC_TNX);
		query.append(" WHERE ref_id = ?");
		try
		{
			con = PoolBrokerService.getConnection();
			stmt = con.prepareStatement(query.toString());
			stmt.setString(1, refId);
			rset = stmt.executeQuery();
			if (rset.next())
			{
				childTnxId = rset.getString("tnx_id");
			}
		}
		catch (SQLException e)
		{
			throw new GTPException(e.getMessage(), e);
		}
		catch (Exception e)
		{
			throw new GTPException(e.getMessage(), e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
		return childTnxId;
	}

	/**
	 * this method fetches the account type for an account
	 * 
	 * @param accountNo
	 * @return
	 * @throws GTPException
	 */
	public static String getAccountType(String accountNo) throws GTPException
	{
		LOG.debug("entered into getAccountType(String accountNo) method");
		StringBuilder query = new StringBuilder();
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		String acctType = null;
		String accountId = AccountUtils.getAccountIdFromAccountNo(accountNo);
		query.append(" select string_value from ")
				.append(TechnicalResourceProvider.TABLE_ACCOUNT_OBJECT_DATA);
		query.append(" where account_id = ? and name ='bank_account_type'");
		try
		{
			con = PoolBrokerService.getConnection();
			stmt = con.prepareStatement(query.toString());
			stmt.setString(1, accountId);
			rset = stmt.executeQuery();
			if (rset.next())
			{
				acctType = rset.getString("string_value");
			}
		}
		catch (SQLException ex)
		{
			LOG.error("Error while retreiving account type ", ex);
		}
		catch (Exception e)
		{
			throw new GTPException(e.getMessage(), e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
		LOG.debug("exited getAccountType(String accountNo) method");
		return acctType;
	}

	private static void validateNarrativeFieldSize(List<String> list) throws GTPException
	{
		for (int i = 0; i < list.size(); i++)
		{
			if (list.get(i).split("\\\\n").length > 100)
			{
				throw new GTPException("Narrative Size exceeded : Max number of Rows 100");
			}
			String[] buffer = list.get(i).toString().split("\\\\n");
			for (int j = 0; j < buffer.length; j++)
			{
				if (buffer[j].length() > 65)
				{
					throw new GTPException("Narrative Size exceeded : Max number of Columns 65");
				}
			}
		}
	}

	public static void validateNarrativeFields(String xmlResultMsg) throws GTPException
	{
		DocumentBuilder docBuilder;
		try
		{
			docBuilder = XMLUtils.getDocumentBuilderFactory().newDocumentBuilder();
			Document document = docBuilder.parse(new InputSource(new StringReader(xmlResultMsg)));
			NodeIterator iterDesc = XPathAPI.selectNodeIterator(
					document,
						"/MeridianMessages/MeridianMessage/DescriptionOfGoodsAndServices");
			NodeIterator iterDesc711 = XPathAPI
					.selectNodeIterator(document, "/MeridianMessages/MeridianMessage/Description");
			NodeIterator iterDocs = XPathAPI
					.selectNodeIterator(document, "/MeridianMessages/MeridianMessage/DocumentsRequired");
			NodeIterator iterCondn = XPathAPI.selectNodeIterator(
					document,
						"/MeridianMessages/MeridianMessage/AdditionalConditions");
			List<String> descList = new ArrayList<String>();
			List<String> docList = new ArrayList<String>();
			List<String> condnList = new ArrayList<String>();
			Node desc711 = iterDesc711.nextNode();
			Node description = iterDesc.nextNode();
			Node docsReqd = iterDocs.nextNode();
			Node addnlCond = iterCondn.nextNode();
			while (description != null)
			{
				descList.add(description.getTextContent());
				description = iterDesc.nextNode();
			}
			while (desc711 != null)
			{
				descList.add(desc711.getTextContent());
				desc711 = iterDesc711.nextNode();
			}
			while (docsReqd != null)
			{
				docList.add(docsReqd.getTextContent());
				docsReqd = iterDocs.nextNode();
			}
			while (addnlCond != null)
			{
				condnList.add(addnlCond.getTextContent());
				addnlCond = iterCondn.nextNode();
			}
			validateNarrativeFieldSize(descList);
			validateNarrativeFieldSize(docList);
			validateNarrativeFieldSize(condnList);
		}
		catch (ParserConfigurationException e)
		{
			throw new GTPException(e);
		}
		catch (TransformerException e)
		{
			throw new GTPException(e);
		}
		catch (SAXException e)
		{
			throw new GTPException(e);
		}
		catch (IOException e)
		{
			throw new GTPException(e);
		}
	}
	
	public static boolean isPAB(String userId, String accountId, Entity entity) {
		return isPAB(Integer.parseInt(userId), Integer.parseInt(accountId), entity);
	}

	/**
	 * This method will return true is credit account is PAB
	 *
	 * @param userId
	 * @param accountId
	 * @param entity
	 * @return boolean
	 */
	public static boolean isPAB(int userId, int accountId, Entity entity)
	{
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		boolean isFound = false;
		try
		{
			con = PoolBrokerService.getConnection();
			StringBuilder query = new StringBuilder();
			query.setLength(0);
			query.append("Select c.CONTEXT_VALUE");
			query.append(" from ")
					.append(TechnicalResourceProvider.TABLE_USER_ACCOUNT)
					.append(" c where c.ACCOUNT_ID=? and c.USER_ID=?")
					.append(" and c.CONTEXT_KEY=?");
			if (null != entity)
			{
				query.append(" and c.ENTITY_ID=?");
			}
			stmt = con.prepareStatement(query.toString());
			stmt.setInt(1, accountId);
			stmt.setInt(2, userId);
			stmt.setString(3, CONTEXT_KEY_PAB);
			if (null != entity)
			{
				stmt.setInt(4, Integer.parseInt(entity.getEntity_id().getStringValue()));
			}
			rset = stmt.executeQuery();
			if (rset.next())
			{
				isFound = true;
				LOG.info("Account is found as PAB");
			}
			else
			{
				LOG.info("No match (PAB) found");
			}
		}
		catch (Exception e)
		{
			LOG.error("Exception while retrieving PAB status", e);
			isFound = false;
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
		return isFound;
	}

	public static void validateMandatoryFields(String xmlResultMsg) throws GTPException
	{
		ArrayList<String> Error = new ArrayList<String>();
		if (!xmlResultMsg.contains("SequenceOfTotal"))
		{
			Error.add("Tag 27");
		}
		if (!xmlResultMsg.contains("FormOfDocumentaryCredit"))
		{
			Error.add("Tag 40B");
		}
		if (!xmlResultMsg.contains("SenderReference"))
		{
			Error.add("Tag 20");
		}
		if (!xmlResultMsg.contains("DocumentaryCreditNumber"))
		{
			Error.add("Tag 21");
		}
		if (!xmlResultMsg.contains("DateOfIssue"))
		{
			Error.add("Tag 31C");
		}
		if (!xmlResultMsg.contains("ApplicableRules"))
		{
			Error.add("Tag 40E");
		}
		if (!xmlResultMsg.contains("DateAndPlaceOfExpiry"))
		{
			Error.add("Tag 31D");
		}
		if (!xmlResultMsg.contains("Applicant"))
		{
			Error.add("Tag 50");
		}
		if (!xmlResultMsg.contains("Benificiary"))
		{
			Error.add("Tag 59");
		}
		if (!xmlResultMsg.contains("CcyCodeAmount"))
		{
			Error.add("Tag 32B");
		}
		if (!(xmlResultMsg.contains("AvailableWithByA") || xmlResultMsg.contains("AvailableWithByD")))
		{
			Error.add("Tag 41A or Tag 41D");
		}
		if (!xmlResultMsg.contains("ConfirmationInstructions"))
		{
			Error.add("Tag 49");
		}
		StringBuffer msg = new StringBuffer();
		if (Error.size() > 0)
		{
			msg.append(Error.get(0));
			for (int i = 1; i < Error.size(); i++)
			{
				msg.append(" , ").append(Error.get(i));
			}
			msg.append(" is Mandatory ");
			throw new GTPException(msg.toString());
		}
	}

	/**
	 * Returns an replaced Backslash to match for Regular expression
	 *
	 * @param RegExp
	 */
	public static String replaceBsackslashReg(String RegExp)
	{
		return RegExp.replaceAll("\\\\\\\\", Matcher.quoteReplacement("\\"));
	}

	public static String getCountryCodeByBIC(String bicCode) throws Exception
	{
		Connection con = null;
		PreparedStatement preparedStmt = null;
		ResultSet rset = null;
		try
		{
			con = PoolBrokerService.getConnection();
			String query = SQL_BANK_COUNTRY_BY_BIC;
			preparedStmt = con.prepareStatement(query);
			preparedStmt.setString(1, bicCode);
			rset = preparedStmt.executeQuery();
			if (rset.next())
			{
				return rset.getString(1);
			}
		}
		catch (Exception e)
		{
			LOG.error("Error while Retriving country by BIC Code : " + bicCode, e);
			throw e;
		}
		finally
		{
			Utils.closeResources(con, preparedStmt, rset);
		}
		return null;
	}

	/**
	 * Returns whether the Auto Forward functionality is enabled.
	 *
	 * @param data
	 * @param user
	 * @return autoForwardEnabled
	 * @throws GTPException
	 * @throws CompanyNotFoundException
	 */
	public static String isAutoForwardFromEntityOrCompany(RunData data, TransactionProductFile theFile)
			throws GTPException, CompanyNotFoundException
	{
		GTPCompany company = GTPSecurity.getCompany(theFile.getCompany_name().toString());
		String entityAbbvName = theFile.getEntity().toString();
		String autoForwardEnabled = null;
		if (StringUtils.isEmpty(entityAbbvName))
		{
			// with out entity scenario
			autoForwardEnabled = company.getAutoFwdDate() != null ? company.getAutoFwdDate()
					: BusinessCodes.N034_NO;
		}
		else
		{
			// Get Entity from Entity Abbv Name
			Entity entity = new Entity();
			entity.retrieve(company.getIdAsString(), entityAbbvName);
			BulkField autoForwardField = entity.getObjectData().getField(AUTO_FWD_DATE);
			autoForwardEnabled = autoForwardField != null ? autoForwardField.getStringValue()
					: BusinessCodes.N034_NO;
		}
		return autoForwardEnabled;
	}

	public static boolean isReauthPopUpExist(StaticAccount staticAccount)
	{
		if ((StringUtils.isNotEmpty(staticAccount.getPre_approved().getStringValue())
				&& staticAccount.getPre_approved().getStringValue().equals(BusinessCodes.N034_YES))
				|| (staticAccount.getPre_approved().getStringValue().equals(BusinessCodes.N034_NO)
						&& DefaultResourceProvider.REAUTH_POPUP_NONPAB_FLAG == true))
		{
			return true;
		}
		return false;
	}

	public static boolean isReauthPopUpExist(StaticAccountTnx staticAccount)
	{
		if ((StringUtils.isNotEmpty(staticAccount.getPre_approved().getStringValue())
				&& staticAccount.getPre_approved().getStringValue().equals(BusinessCodes.N034_YES))
				|| (staticAccount.getPre_approved().getStringValue().equals(BusinessCodes.N034_NO)
						&& DefaultResourceProvider.REAUTH_POPUP_NONPAB_FLAG == true))
		{
			return true;
		}
		return false;
	}

	/**
	 * this method is to handle the nickname of accouts
	 *
	 * @param entityName
	 * @param companyId
	 * @param accountNumber
	 * @return
	 */
	public static String getNickNameForXML(String entityName, String companyId, String accountNumber) {
		int company_id =  !StringUtils.isEmpty(companyId)? Integer.parseInt(companyId) : 0;
		return getNickNameForXML(entityName, company_id, accountNumber);
	}
	
	public static String getNickNameForXML(String entityName, int companyId, String accountNumber)
	{
		LOG.debug("entered getNickNameForXML method");
		String nickName = "";
		try
		{
			AccountSet acc = new AccountSet();
			acc.retrieveAccountFromAccountNo(entityName, companyId, accountNumber);
			if (StringUtils.isEmpty(entityName))
			{
				nickName = acc.getAccount().getNickname().getValue();
			}
			else
			{
				Entity entity = new Entity();
				entity.retrieve(companyId, entityName);
				EntityAccount ea = new EntityAccount();
				BulkReferencesSet referencesSet = new BulkReferencesSet();
				referencesSet.add(
						new BulkReference("account_id",
								acc.getAccount().getAccount_id().getStringValue()));
				referencesSet
						.add(new BulkReference("entity_id", entity.getEntity_id().getStringValue()));
				ea.retrieveFromDB(referencesSet);
				nickName = ea.getNick_Name().getStringValue();
			}
		}
		catch (GTPException e)
		{
			LOG.error("Exception in retrieving account nick name in fundtransfer file", e);
		}
		LOG.debug("exited getNickNameForXML method");
		return nickName;
	}

	/**
	 * Gets PAB value for account associated with entity and user. returns pab value of the account.
	 */
	public static String accountPABValue(String account_no, Integer entityId, Integer userId)
	{
		LOG.info(" accountPABValue - Start.");
		Connection con = null;
		PreparedStatement preparedStmt = null;
		ResultSet rset = null;
		String pabflag = "N";
		try
		{
			con = PoolBrokerService.getConnection();
			if (entityId == null)
			{
				String query = SQL_PAB_ACCOUNT;
				// execute
				preparedStmt = con.prepareStatement(query);
				preparedStmt.setString(1, account_no);
				preparedStmt.setInt(2, userId);
			}
			else
			{
				String query = SQL_PAB_ACCOUNT_ENTITY;
				// execute
				preparedStmt = con.prepareStatement(query);
				preparedStmt.setString(1, account_no);
				preparedStmt.setInt(2, entityId);
				preparedStmt.setInt(3, userId);
			}
			rset = preparedStmt.executeQuery();
			// get the key values
			if (rset.next())
			{
				pabflag = rset.getString(1);
			}
			preparedStmt.close();
			preparedStmt = null;
		}
		catch (Exception e)
		{
			GTPException.log(" accountPABValue", e);
		}
		finally
		{
			Utils.closeResources(con, preparedStmt, rset);
		}
		LOG.info("  accountPABValue - End.");
		return pabflag;
	}

	/**
	 * This method gets EntityId from Entity abbv name and logged in company Id. returns entity Id.
	 */
	public static Integer getEntityIdFromEntityName(Integer compId, String entityName)
	{
		Integer entityId = null;
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		StringBuffer query = new StringBuffer();
		try
		{
			// Get a connection
			con = PoolBrokerService.getConnection();
			query.append("SELECT ENTITY_ID FROM GTP_ENTITY WHERE COMPANY_ID = ?");
			query.append(" AND ABBV_NAME =? ");
			stmt = con.prepareStatement(query.toString());
			stmt.setInt(1, compId);
			stmt.setString(2, entityName);
			rset = stmt.executeQuery();
			if (rset.next())
			{
				entityId = rset.getInt(1);
			}
		}
		catch (Exception e)
		{
			GTPException.log("Error in closing resource", e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
		return entityId;
	}

	/**
	 * get xmlString from Document
	 *
	 * @param Document
	 * @return
	 */
	public static String getStringFromDocument(Document doc) throws GTPException
	{
		try
		{
			DOMSource domSource = new DOMSource(doc);
			StringWriter writer = new StringWriter();
			StreamResult result = new StreamResult(writer);
			TransformerFactory.newInstance().newTransformer().transform(domSource, result);
			return writer.toString();
		}
		catch (TransformerException e)
		{
			throw new GTPException("Error while converting String From Document", e);
		}
	}

	public static Boolean isSmartPortalEnabled(GTPUser user)
	{
		boolean isSmartPortalEnabled = JetspeedResources.getBoolean("smartPortal.enabled", false);
		try
		{
			String companyType = user.getCompanyType();
			if (BusinessCodes.N010_BANK_GROUP.equals(companyType)
					|| BusinessCodes.N010_BANK.equals(companyType))
			{
				return false;
			}
		}
		catch (Exception ex)
		{
			LOG.debug(ex.getMessage());
			return false;
		}
		return isSmartPortalEnabled;
	}

	/*
	 * return value|advising bank|advise thru bank
	 *  00         | N           |   N
	 *  10         | Y           |   N
	 *  11         | Y           |   Y
	 *  01         | N           |   Y
	 */
	public static int checkMasterRecordForBanks(String refId)
	{
		int banksExsits = 0;
		MasterBank mb = new MasterBank();
		try
		{
			mb.retrieveBankFromProduct(refId, BusinessCodes.N008_ADVISING_BANK);
			if ((!mb.getName().isNull() && !mb.getAddress_line_1().isNull())
					|| !mb.getIso_code().isNull())
			{
				banksExsits += 10;
			}
			mb = new MasterBank();
			mb.retrieveBankFromProduct(refId, BusinessCodes.N008_ADVISE_THRU_BANK);
			if ((!mb.getName().isNull() && !mb.getAddress_line_1().isNull())
					|| !mb.getIso_code().isNull())
			{
				banksExsits += 1;
			}
		}
		catch (GTPException e)
		{
			// TODO Auto-generated catch block
			banksExsits = 0;
		}
		return banksExsits;
	}

	public static boolean isTransferToNONPABAllowed(SecureEmailFile seFile, String debitaccountnumber)
			throws GTPException
	{
		if (StringUtils.isBlank(debitaccountnumber) || debitaccountnumber.length() > 34)
		{
			return true;
		}
		Account debitAccount = null;
		GTPUser user = getUser(seFile);
		UserAccountSet userAccounts = user.getAccounts();
		Entity userEntity = user.getEntity(seFile.getEntity().getStringValue());
		for (Iterator<Account> ite = userAccounts.getAccounts().values().iterator(); ite.hasNext();)
		{
			Account account = ite.next();
			if (debitaccountnumber.equals(account.getAccount_no().getValue()))
			{
				debitAccount = account;
				break;
			}
		}
		if (debitAccount != null)
		{
			List<String> pab = userAccounts.getAccountProperties(
					debitAccount.getAccount_id().getValue(),
						userEntity == null ? null : userEntity.getEntity_id().getValue(),
						UserAccountSet.PAB);
			if ((pab.size() > 0) && BusinessCodes.N034_YES.equals(pab.get(0)))
			{
				return false;
			}
			else
			{
				return true;
			}
		}
		else
		{
			return true;
		}
	}

	private static GTPUser getUser(SecureEmailFile seFile) throws GTPException
	{
		try
		{
			GTPUser user = GTPSecurity.getUser(seFile.getInp_user_id().getStringValue());
			populateUserDetails(user);
			return user;
		}
		catch (DataBackendException dbex)
		{
			LOG.error("Error occured", dbex);
			throw new GTPException(dbex);
		}
		catch (UnknownEntityException unex)
		{
			LOG.error("Error occured", unex);
			throw new GTPException(unex);
		}
	}

	private static void populateUserDetails(GTPUser user) throws GTPException
	{
		GTPAccessControlList userAcl;
		// Populate user ACL
		try
		{
			userAcl = GTPSecurity.getACL(user);
			user.setACL(userAcl);
			// Populate users entities
			user.setEntities(
					Entity.retrieveFromUser(Integer.toString(user.getCompanyId()), user.getName()));
		}
		catch (DataBackendException e)
		{
			throw new GTPException("Unable to get ACL for user " + user.getName(), e);
		}
		catch (UnknownEntityException e)
		{
			throw new GTPException("Unable to get ACL for user " + user.getName(), e);
		}
		catch (GTPException e)
		{
			throw new GTPException("Unable to get entities for user " + user.getName(), e);
		}
	}

	public static String getImageFolderBaseUrl()
	{
		return DefaultResourceProvider.getImageFolderBaseUrl();
	}

	public static void getBankDetailsofAccount(RunData data, GTPUser user, int accountId,
			boolean isExternal) throws GTPException
	{
		// get Bank Details
		GTPCompany mycompany = GTPSecurity.getCompany(user.getCompanyId());
		JSONObject jsonBankDetails = null;
		jsonBankDetails = new JSONObject();
		PreparedStatement stmt = null;
		Connection con = null;
		ResultSet rset = null;
		try
		{
			if (!isExternal && accountId != 0)
			{
				con = PoolBrokerService.getConnection();
				stmt = con.prepareStatement(SQL_SELECT_GTP_COMPANY_FOR_BANK_DETAILS);
				stmt.setInt(1, accountId);
				rset = stmt.executeQuery();
				while (rset.next())
				{
					jsonBankDetails.put("name", rset.getString(1));
					jsonBankDetails.put("address_line_1", rset.getString(2));
					jsonBankDetails.put("address_line_2", rset.getString(3));
					jsonBankDetails.put("email", rset.getString(4));
					jsonBankDetails.put("fax", rset.getString(5));
					jsonBankDetails.put("dom", rset.getString(6));
					jsonBankDetails.put("iso_code", rset.getString(7));
					jsonBankDetails.put("phone", rset.getString(8));
					jsonBankDetails.put("telex", rset.getString(9));
				}
			}
			else
			{
				// For External Accounts
				GTPCompany myBankDetails = GTPSecurity.getCompany(mycompany.getOwner_id());
				jsonBankDetails.put("name", myBankDetails.getName());
				jsonBankDetails.put("address_line_1", myBankDetails.getAddress_line_1());
				jsonBankDetails.put("address_line_2", myBankDetails.getAddress_line_2());
				jsonBankDetails.put("email", myBankDetails.getEmail());
				jsonBankDetails.put("fax", myBankDetails.getFax());
				jsonBankDetails.put("dom", myBankDetails.getDom());
				jsonBankDetails.put("iso_code", myBankDetails.getIso_code());
				jsonBankDetails.put("phone", myBankDetails.getPhone());
				jsonBankDetails.put("telex", myBankDetails.getTelex());
			}
			data.getUser().getTempStorage().put("bank_details", new JSONArray().put(jsonBankDetails));
		}
		catch (Exception e)
		{
			LOG.error("Unable to retrieve Bank Details for account : " + accountId, e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
	}

	/**
	 */
	public static String generateCurrentTimeMillis()
	{
		return String.valueOf(System.currentTimeMillis());
	}

	/**
	 * Retrieve the list of static accounts, and check that the beneficiary id exists already
	 */
	public static boolean checkDuplicateBeneficiaryId(GTPUser user, String companyID,
			String beneficiaryId, String accountNo) throws GTPException
	{
		int companyIDNumeric = StringUtils.isNotEmpty(companyID) ? Integer.parseInt(companyID) : 0;
		return checkDuplicateBeneficiaryId(user, companyIDNumeric, beneficiaryId, accountNo);
	}
	
	/*
	 * Retrieve the list of static accounts, and check that the beneficiary id exists already
	 */
	public static boolean checkDuplicateBeneficiaryId(GTPUser user, int companyID,
			String beneficiaryId, String accountNo) throws GTPException
	{
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		boolean isValid = true;
		try
		{
			con = PoolBrokerService.getConnection();
			StringBuilder query = new StringBuilder();
			query.setLength(0);
			if ((companyID != 0)
					&& (DefaultResourceProvider.BENEFICIARY_VALIDATION_EXCLUDED_PRODUCTS != null))
			{
				query.append("Select c.ACCOUNT_ID");
				// from
				query.append(" from ")
						.append(TechnicalResourceProvider.TABLE_MASTER_ACCOUNT)
						.append(" c where UPPER(c.BENEFICIARY_ID) = UPPER(?) and c.COMPANY_ID=?");
				stmt = con.prepareStatement(query.toString());
				stmt.setString(1, beneficiaryId);
				stmt.setInt(2, companyID);
				rset = stmt.executeQuery();
			}
			else
			{
				int companyid = user.getCompanyId();
				query.append("SELECT c.ACCOUNT_ID");
				// from
				query.append(" FROM ")
						.append(TechnicalResourceProvider.TABLE_MASTER_ACCOUNT)
						.append(" c WHERE UPPER(c.BENEFICIARY_ID) = UPPER(?) and c.COMPANY_ID=?");
				stmt = con.prepareStatement(query.toString());
				stmt.setString(1, beneficiaryId);
				stmt.setInt(2, companyid);
				rset = stmt.executeQuery();
			}
			// Return false if beneficiary Id exists.
			if (rset.next())
			{
				isValid = false;
			}
		}
		catch (Exception e)
		{
			LOG.error("Exception while checking beneficiary id", e);
			throw new GTPException("Exception while checking beneficiary id", e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
		return isValid;
	}

	/**
	 * Returns the contextual message for the duplicate Beneficiary ID. <br />
	 * That is, the return value of <blockquote>
	 * {@link Utils#CheckBeneficiaryDuplicateId(RunData, String, String, String, String)} </blockquote>
	 *
	 * @param language
	 * @param staticAccount
	 * @return
	 */
	public static GTPMessage messageForBeneficiaryDuplicateId(String language,
			StaticAccount staticAccount)
	{
		GTPMessage returnMsg = null;
		String contextualMsg = null;
		if (StringUtils.isNotEmpty(staticAccount.getBeneficiary_id().getStringValue()))
		{
			contextualMsg = "ERROR_MSG_BENEFICIARY_ID_ALREADY_EXISTS";
			returnMsg = new GTPMessage(language, contextualMsg, new Object[]
			{ staticAccount.getBeneficiary_id().getStringValue() });
		}
		return returnMsg;
	}

	/**
	 * Exclude sensitive column from Audit product
	 */
	public static List<String> excludeUserColumnForAudit()
	{
		List<String> columns = new ArrayList<String>();
		columns.add("User@lastlogin");
		columns.add("User@one_fa_last_login");
		columns.add("User@password_value");
		columns.add("User@login_attempts");
		columns.add("User@password_expiry");
		columns.add("User@terms_conds_accept_date");
		columns.add("User@creator_id");
		columns.add("User@creator_login");
		columns.add("User@creator_company");
		columns.add("User@password_history");
		return columns;
	}

	/**
	 * get list of bundle names for corresponding product from parameter table
	 *
	 * @param bundles list of product code and subproduct combination
	 * @param productCode product code for a product
	 * @return
	 * @throws GTPException
	 */

	public static ArrayList getBundlesForProduct(String productCode, String SubProductCode)
			throws GTPException
	{
		ArrayList<String> bundleList = new ArrayList<String>();
		ParameterKey keys = new ParameterKey();
		keys.setCompany_id(ParameterKey.KEY_WILDCARD);
		keys.setParm_id(Parameters.RETRIVE_BUNDLE_NAME);
		keys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
		keys.addKey(ParameterKey.PARAMETER_KEY_1, productCode);
		keys.addKey(ParameterKey.PARAMETER_KEY_2, SubProductCode);
		List paramKeys = ParameterData.retrieveAllParameterSet(keys);
		for (Iterator it = paramKeys.iterator(); it.hasNext();)
		{
			ParameterData param = (ParameterData) it.next();
			bundleList.add(param.getData(ParameterData.PARAMETER_DATA_1));

			if (param.getData(ParameterData.PARAMETER_DATA_2) != ParameterKey.KEY_NOT_SET)
			{
				bundleList.add(param.getData(ParameterData.PARAMETER_DATA_2));
			}
		}

		return bundleList;
	}

	
	/**
	 * Formats given FirstName and LastName to required style according to the configuration.
	 *
	 * @param firstName
	 * @param lastName
	 * @param withComma - true : Format's given input using a 'comma', false otherwise
	 * @param defaultStyle - true : If portal standard for current screen is Firstname Lastname, false
	 *            otherwise
	 * @return
	 */
	public static String getFirstNameLastName(String firstName, String lastName, boolean defaultStyle)
	{
		int displayStyle = DefaultResourceProvider.USERNAME_DISPLAY_STYLE;
		String userName = null;
		switch (displayStyle)
		{
			case 1:
				userName = firstName + " " + lastName;
				break;
			case 2:
				userName = lastName + ", " + firstName;
				break;
			default:
				userName = lastName + ", " + firstName;
				if (defaultStyle)
				{
					userName = firstName + " " + lastName;
				}
				break;
		}
		return userName;
	}

	/**
	 * returns true if charge_option is there in GTP_CODE_DATA
	 * 
	 * @param charge_option
	 * @return
	 */
	public static boolean isValidRemittanceChargeOption(String charge_option, String language)
	{
		boolean isValid = false;
		LOG.info("validating charge option");

		try
		{
			ListElementSet elementset = CodeData.getCodeData(CHARGE_OPTION_CODE_ID, language);
			ListElement le;
			for (Iterator<ListElement> iter = elementset.getListElementVector().iterator(); iter
					.hasNext();)
			{
				le = iter.next();
				if (le.getData(CODE_VAL).toString().equals(charge_option))
				{
					isValid = true;
					break;
				}
			}
		}
		catch (GTPException e)
		{
			LOG.error("exception while validating charge option", e);
		}
		LOG.info("isValidRemittanceChargeOption - End.");
		return isValid;
	}

	/**
	 * @param bankAbbvName
	 * @return boolean
	 */
	public static boolean checkCompanyType(String bankAbbvName)
	{
		GTPCompany comp = null;
		boolean type = true;
		try
		{
			comp = GTPSecurity.getCompany(bankAbbvName);
		}
		catch (CompanyNotFoundException e)
		{
			LOG.error("This company does not exist" + e.getMessage(), e);
		}
		catch (GTPException e)
		{
			LOG.error("exception while retrieving company" + e.getMessage(), e);
		}
		if (comp != null)
		{
			type = !(GTPSecurity.isGroup(comp));
		}
		return type;
	}

	public static void lockExistingUser(GTPUserTnx userTnx) throws DataBackendException
	{
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		try
		{
			con = PoolBrokerService.getConnection();

			// Get DB adapter
			DBAdapter dbAdapter = PoolBrokerService.getDBAdapter();

			StringBuilder mdlString = new StringBuilder();
			mdlString.append(SELECT_USER_ID)
					.append(TechnicalResourceProvider.TABLE_USER)
					.append(" WHERE USER_ID = ? ")
					.append(dbAdapter.getLockString());
			stmt = con.prepareStatement(mdlString.toString());
			stmt.setInt(1, userTnx.getId());
			rset = stmt.executeQuery();
		}
		catch (Exception e)
		{
			// error scenario.either error in locking the record or timeout occured in locking the
			// record.
			LOG.error("Error in locking the record . ", e);
			throw new DataBackendException("Error in locking the record error message is ", e);

		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
	}

	/**
	 * Validate the Application Date
	 *
	 * @throws GTPException, GTPBusinessValidationException
	 */
	public static void validateApplicationDate(TransactionProductFile file, GTPUser user)
			throws GTPBusinessValidationException, GTPException
	{
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy");
		String bankAbbvName = null;
		GTPCompany ownerCompany = null;
		if (null != file.getMain_bank_abbv_name()
				&& StringUtils.isNotBlank(file.getMain_bank_abbv_name().getStringValue()))
		{
			bankAbbvName = file.getMain_bank_abbv_name().getStringValue();
		}
		else
		{
			bankAbbvName = user.getOwnerBankAbbvname();
		}
		if (null != bankAbbvName)
		{
			ownerCompany = GTPSecurity.getCompany(bankAbbvName);
		}
		if (null != ownerCompany && null != ownerCompany.getTimeZone())
		{
			sdf1.setTimeZone(TimeZone.getTimeZone(ownerCompany.getTimeZone()));
		}
		String applicationDate = sdf.format(file.getAppl_date().getValue());
		String currentDate = sdf1.format(new Date(System.currentTimeMillis()));
		Date applDate = ConvertTools.stringDateTimeToTimestamp(applicationDate);
		Date currDate = ConvertTools.stringDateTimeToTimestamp(currentDate);
		Date transDate = null;
		if (null != file.getTnx_val_date().getValue())
		{
			String transferDate = sdf.format(file.getTnx_val_date().getValue());
			transDate = ConvertTools.stringDateTimeToTimestamp(transferDate);
		}

		String refId = file.getRef_id().getValue();
		String tnxId = file.getTnx_id().getValue();
		String prodCode = file.getProduct_code().getValue();
		if (file.existsInDB())
		{
			retrieveExistingAppDate(tnxId, refId, prodCode, sdf);
		}
		else if (StringUtils.isNotBlank(file.getTnx_type_code().getValue())
				&& BusinessCodes.N002_AMEND.equals(file.getTnx_type_code().getValue()))
		{
			try
			{
				tnxId = BOReferenceBrokerService.retrieveTnxIdFromRefId(
						refId,
							prodCode,
							BusinessCodes.N002_NEW,
							BusinessCodes.N005_NEW);
				if (StringUtils.isNotBlank(tnxId))
				{
					retrieveExistingAppDate(tnxId, refId, prodCode, sdf);
				}
			}
			catch (Exception e)
			{
				LOG.error("Error while retreiving tnxId from RefId.");
				throw new GTPException("Error while retreiving tnxId from RefId", e);
			}
		}
		if (applDate.compareTo(currDate) > 0)
		{
			throw new GTPBusinessValidationException(
					"Application Date cannot be greater than the current date.",
					ErrorCodes.GENERAL_DATE_ERROR_001);

		}
		else if (!file.existsInDB()
				&& StringUtils.isNotBlank(file.getTnx_type_code().getValue())
					&& !(BusinessCodes.N002_INQUIRE.equals(file.getTnx_type_code().getValue())
							|| BusinessCodes.N002_AMEND.equals(file.getTnx_type_code().getValue())
								|| BusinessCodes.N002_REPORTING
										.equals(file.getTnx_type_code().getValue()))
					&& (applDate.compareTo(currDate) < 0))
		{
			throw new GTPBusinessValidationException(
					"Application Date cannot be a post date unless the transaction is unsigned.",
					ErrorCodes.GENERAL_DATE_ERROR_002);
		}

		/*   else if(file.existsInDB() && (null != existingApplDate && applDate.compareTo(existingApplDate)!=0))
		 * else if(file.existsInDB() && (null != existingApplDate &&
		 * applDate.compareTo(existingApplDate)!=0)) { throw new
		 * GTPBusinessValidationException(
		   }*/
		else if (!(BusinessCodes.N001_BG.equals(file.getProduct_code().getValue())
				|| BusinessCodes.N001_EC.equals(file.getProduct_code().getValue())
					|| BusinessCodes.N001_LC.equals(file.getProduct_code().getValue())
					|| BusinessCodes.N001_SI.equals(file.getProduct_code().getValue())
					|| BusinessCodes.N001_LI.equals(file.getProduct_code().getValue())
					|| BusinessCodes.N001_LS.equals(file.getProduct_code().getValue())
					|| BusinessCodes.N001_SG.equals(file.getProduct_code().getValue())
					|| BusinessCodes.N001_TF.equals(file.getProduct_code().getValue())
					|| BusinessCodes.N001_EL.equals(file.getProduct_code().getValue()))
				&& null != transDate
					&& applDate.compareTo(transDate) > 0)

		{
			throw new GTPBusinessValidationException(
					"Transfer Date cannot be less than Application Date.",
					ErrorCodes.GENERAL_DATE_ERROR_003);
		}
	}

	/**
	 * Extracts the Application Date for an Unsigned transaction or a transaction in case of an AMEND
	 * Event
	 *
	 * @throws GTPException
	 */
	private static Date retrieveExistingAppDate(String tnxId, String refId, String prodCode,
			SimpleDateFormat sdf) throws GTPException
	{
		TransactionProductFile existingFile = ProductFactory.newTransactionProductFile(prodCode);
		existingFile.retrieveFileFromTnxWithoutChildren(refId, tnxId);
		String existingApplicationDate = sdf.format(existingFile.getAppl_date().getValue());
		return ConvertTools.stringDateTimeToTimestamp(existingApplicationDate);
	}

	/**
	 * returns true if Purpose of transfer is there in GTP_CODE_DATA (for DOM FT)
	 * 
	 * @param purposeOfTransfer
	 * @return
	 */
	public static boolean isValidPurposeOfTransfer(String purposeOfTransfer, String language)
	{
		boolean isValid = false;
		LOG.info("validating purpose of transer");

		try
		{
			ListElementSet elementset = CodeData.getCodeData(PURPOSE_OF_TRANSFER_CODE_ID, language);
			ListElement le;
			for (Iterator<ListElement> iter = elementset.getListElementVector().iterator(); iter
					.hasNext();)
			{
				le = iter.next();
				if (le.getData(CODE_VAL).toString().equals(purposeOfTransfer))
				{
					isValid = true;
					break;
				}
			}
		}
		catch (GTPException e)
		{
			LOG.error("exception while validating purpose of transer", e);
		}
		LOG.info("isValidTranferPurpose - End.");
		return isValid;
	}

	/**
	 * The method verifies if there's already an amendment request pending with a reference id
	 * 
	 * @return boolean
	 */
	public static boolean hasTransactionRecord(RunData data, MasterProductFile masterFile)
			throws GTPException
	{
		String companyId = masterFile.getCompany_id().getStringValue();
		String productCode = masterFile.getProduct_code().getValue();
		String refId = masterFile.getRef_id().getValue();
		return hasAmendPendingTransaction(companyId, productCode, refId);
	}

	/**
	 * The method verifies if there's already an amendment request pending with a reference id, companyId
	 * and product code
	 * 
	 * @return boolean
	 */
	public static boolean hasAmendPendingTransaction(String companyId, String productCode, String refId)
			throws GTPException
	{
		// Create query string
		StringBuffer query = new StringBuffer();
		// select
		query.append("Select a.tnx_id");
		// from
		query.append(" from ").append(ProductFactory.getTransactionTableName(productCode)).append(" a");
		// where
		query.append(" where a.company_id = ?")
				.append(" and a.product_code = ?")
				.append(" and a.ref_id = ?")
				.append(" and a.tnx_type_code = ?")
				.append(" and a.sub_tnx_type_code != ?")
				.append(" and ( a.tnx_stat_code = ?")
				.append(" or a.tnx_stat_code = ?")
				.append(" or a.tnx_stat_code = ?")
				.append(" or a.tnx_stat_code = ?")
				.append(" or a.tnx_stat_code = ?")
				.append(" )");

		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		try
		{
			con = PoolBrokerService.getConnection();

			stmt = con.prepareStatement(query.toString());
			List<Object> bindVariable = new ArrayList<Object>();
			bindVariable.add(companyId);
			bindVariable.add(productCode);
			bindVariable.add(refId);
			bindVariable.add(BusinessCodes.N002_AMEND);
			bindVariable.add(BusinessCodes.N003_AMEND_RELEASE);
			bindVariable.add(BusinessCodes.N004_CONTROLLED);
			bindVariable.add(BusinessCodes.N004_UNCONTROLLED);
			bindVariable.add(BusinessCodes.N004_INCOMPLETE);
			bindVariable.add(BusinessCodes.N004_INCOMPLETE_BANK);
			bindVariable.add(BusinessCodes.N004_UNCONTROLLED_BANK);
			bindValueToPreparedStatement(stmt, bindVariable);
			rset = stmt.executeQuery();

			if (rset.next())
			{
				return true;
			}

			return false;
		}
		catch (Exception e)
		{
			throw new GTPException("Error while checking multiple amendments.", e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
	}

	public static String checkRepaymentRequestStatus(BigDecimal liabAmt,  BigDecimal finAmt, String refId,
			String productCode) throws GTPException
	{
		BigDecimal financeAmt = finAmt;
		BigDecimal totalPaymentTnxAmt = new BigDecimal(0);
		List tnxAmtLists = Utils.fetchRepaymentTnxAmountList(refId, productCode);
		String tnxStatus = "";
		for (Iterator itr = tnxAmtLists.iterator(); itr.hasNext();)
		{
			List tnxmAmtStatusList = (List) itr.next();
			BigDecimal tnxAmt = (BigDecimal) tnxmAmtStatusList.get(0);
			tnxStatus = (String) tnxmAmtStatusList.get(1);
			totalPaymentTnxAmt = totalPaymentTnxAmt.add(tnxAmt);
		}
		BigDecimal updatedOutstandingAmt = new BigDecimal(0);
		if (financeAmt.compareTo(totalPaymentTnxAmt) >= 0) {
			updatedOutstandingAmt = financeAmt.subtract(totalPaymentTnxAmt);
		} else {
			updatedOutstandingAmt = totalPaymentTnxAmt.subtract(financeAmt);
		}
		if (BusinessCodes.N004_UNCONTROLLED.equals(tnxStatus))
		{
			return REPAYMENT_PENDING_ACTION_NAME;
		}
		else if (BusinessCodes.N004_CONTROLLED.equals(tnxStatus))
		{
			return REPAYMENT_DISABLED_ACTION_NAME;
		}
		else
		{
			return REPAYMENT_ACTION_NAME;
		}
	}

	public static List fetchRepaymentTnxAmountList(String referenceId, String productCode)
			throws GTPException
	{
		Connection connection = null;
		ResultSet rs = null;
		PreparedStatement statement = null;
		List result = new ArrayList();
		try
		{
			connection = PoolBrokerService.getConnection();

			StringBuilder query = new StringBuilder();
			query.append(" select tnx_amt, tnx_stat_code from ");
			query.append(ProductFactory.getTransactionTableName(productCode));
			query.append(
					" where ref_id = ? and sub_tnx_type_code in (?,?) ORDER BY inp_dttm ASC");
			statement = connection.prepareStatement(query.toString());
			statement.setString(1, referenceId);
			statement.setString(2, BusinessCodes.N003_PARTIAL_PAYMENT);
			statement.setString(3, BusinessCodes.N003_FINAL_FULL_PAYMENT);
			rs = statement.executeQuery();
			while (rs.next())
			{
				List TnxAmtStatList = new ArrayList();
				String amt = rs.getString(1);
				BigDecimal amount = new BigDecimal(0);
				if (StringUtils.isNotEmpty(amt))
				{
					amount = amount.add(new BigDecimal(amt));
				}
				TnxAmtStatList.add(amount);
				TnxAmtStatList.add(rs.getString(2));
				result.add(TnxAmtStatList);
			}

		}
		catch (Exception e)
		{
			throw new GTPException(null, "Error while checking the sum of Outstanding Amount", e);
		}
		finally
		{
			Utils.closeResources(connection, statement, rs);
		}

		return result;
	}

	/**
	 * validates closing date for Generic Parameter Maintenance, as it should be greater than current
	 * date.
	 * 
	 * @param data
	 * @param xmlString
	 * @return
	 */
	public static boolean validateClosingDate(RunData data, String xmlString)
	{
		LOG.info("start of validateClosingDate method");
		GTPUser user = (GTPUser) data.getUser();
		boolean isValid = true;
		DocumentBuilder docBuilder;
		try
		{
			docBuilder = XMLUtils.getDocumentBuilderFactory().newDocumentBuilder();
			Document document = docBuilder.parse(new InputSource(new StringReader(xmlString)));

			ArrayList<String> closingDateList = (ArrayList<String>) Utils
					.extractListofXmlTagValueFromXPath(
							document,
								"/maintainParameter/data/datum/data_1/text()");
			ArrayList<String> editedList = (ArrayList<String>) Utils.extractListofXmlTagValueFromXPath(
					document,
						"/maintainParameter/data/datum/edit/text()");

			for (int i = 0; i < closingDateList.size(); i++)
			{
				String closingDate = closingDateList.get(i);
				String edited = editedList.get(i);
				if (closingDate != null && BusinessCodes.N034_YES.equalsIgnoreCase(edited))
				{
					int validDate = 0;
					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy");
					Date parsedDate = sdf.parse(closingDate);
					Timestamp timestamp = new Timestamp(parsedDate.getTime());
					sdf1.setTimeZone(TimeZone.getTimeZone(user.getTimeZone()));
					String closingDate1 = sdf.format(timestamp);
					String currentDate = sdf1.format(new Date(System.currentTimeMillis()));
					Date d1 = ConvertTools.stringDateTimeToTimestamp(currentDate);
					Date d2 = ConvertTools.stringDateTimeToTimestamp(closingDate1);
					validDate = d2.compareTo(d1);
					if (validDate < 0)
					{
						LOG.error("invalid closing date");
						isValid = false;
						break;
					}
				}
			}
		}
		catch (ParseException e)
		{
			Audit.audit(data, BusinessCodes.N019_TECHNICAL_ERROR);
		}
		catch (ParserConfigurationException e)
		{
			Audit.audit(data, BusinessCodes.N019_TECHNICAL_ERROR);
		}
		catch (SAXException e)
		{
			Audit.audit(data, BusinessCodes.N019_TECHNICAL_ERROR);
		}
		catch (IOException e)
		{
			Audit.audit(data, BusinessCodes.N019_TECHNICAL_ERROR);
		}
		catch (GTPException gtpException)
		{
			LOG.error(gtpException.getMessage(), gtpException);
		}
		LOG.info("end of validateClosingDate method");
		return isValid;
	}

	/**
	 * Update entity into master and all transactions files.
	 *
	 * @param entity
	 * @throws GTPException
	 */
	public static void updateEntity(TransactionProductFile theFile, String entity, RunData data)
			throws GTPException
	{
		String productCode = theFile.getProduct_code().getValue();
		String refId = theFile.getRef_id().getValue();

		if ((entity == null) || (entity.length() == 0))
		{
			throw new GTPException(null, "Product File, update entity, invalid entity:" + entity);
		}

		Connection con = null;
		PreparedStatement pStmt = null;
		PreparedStatement pStmt1 = null;
		List<Object> bindValues = new ArrayList<Object>();
		boolean isExport = productCode.equals(BusinessCodes.N001_EL)
				|| productCode.equals(BusinessCodes.N001_RI)
					|| productCode.equals(BusinessCodes.N001_BR)
					|| productCode.equals(BusinessCodes.N001_IR)
					|| productCode.equals(BusinessCodes.N001_SR);
		try
		{
			// get the entity details
			Map<String, String> tempEntityValues = new HashMap<String, String>();
			String subProductCode = theFile.getSub_product_code().getValue();
			GTPUser user = (GTPUser) data.getUser();
			Map<String, String> addressMap = null;
			String country = null;
			String entityName = null;
			Entity entityObj = null;
			List<Entity> userEntityList = user.getEntities();
			if (StringUtils.isNotBlank(entity))
			{
				for (Entity entityObject : userEntityList)
				{
					if (entityObject.getAbbv_name().getStringValue().equals(entity))
					{
						entityObj = entityObject;
						break;
					}
				}
			}
			if (entityObj != null)
			{
				country = entityObj.getCountry().getValue();
				addressMap = getEntityAddressDetails(productCode, subProductCode, entityObj);
				entityName = entityObj.getName().getValue();
			}
			if (addressMap != null)
			{
				tempEntityValues.put("NAME", entityName);
				tempEntityValues.put("ADDRESS_LINE_1", addressMap.get("addressLine1"));
				tempEntityValues.put("ADDRESS_LINE_2", addressMap.get("addressLine2"));
				tempEntityValues.put("COUNTRY", country);
				tempEntityValues.put("DOM", addressMap.get("dom"));
			}
			else
			{
				throw new GTPException(null,
						"Product File, update entity, file does not exist into DB.");
			}

			// Update Tnx files
			StringBuilder query = new StringBuilder();
			bindValues.clear();
			query.append("update ");
			query.append(ProductFactory.getTransactionTableName(productCode));
			if (productCode.equals(BusinessCodes.N001_IC))
			{
				query.append(
						" set entity = ?,  DRAWEE_NAME = ?, DRAWEE_ADDRESS_LINE_1 = ?, DRAWEE_ADDRESS_LINE_2 = ?, DRAWEE_COUNTRY = ?, DRAWEE_DOM = ? where ref_id = ?");
			}
			else if (productCode.equals(BusinessCodes.N001_LN))
			{
				query.append(" set entity = ? where ref_id = ?");
			}
			else if (productCode.equals(BusinessCodes.N001_EC))
			{
				query.append(
						" set entity = ?,  DRAWER_NAME = ?, DRAWER_ADDRESS_LINE_1 = ?, DRAWER_ADDRESS_LINE_2 = ?, DRAWER_COUNTRY = ?, DRAWER_DOM = ? where ref_id = ?");
			}
			else if (isExport)
			{
				query.append(
						" set entity = ?,  BENEFICIARY_NAME = ?, BENEFICIARY_ADDRESS_LINE_1 = ?, BENEFICIARY_ADDRESS_LINE_2 = ?, BENEFICIARY_COUNTRY = ?, BENEFICIARY_DOM = ? where ref_id = ?");
			}
			else
			{
				query.append(
						" set entity = ?,  APPLICANT_NAME = ?, APPLICANT_ADDRESS_LINE_1 = ?, APPLICANT_ADDRESS_LINE_2 = ?, APPLICANT_COUNTRY = ?, APPLICANT_DOM = ? where ref_id = ?");
			}
			PoolBrokerService.beginTransaction();
			con = PoolBrokerService.getConnection();
			pStmt = con.prepareStatement(query.toString());
			bindValues.add(entity);
			if (!productCode.equals(BusinessCodes.N001_LN))
			{
				bindValues.add(tempEntityValues.get("NAME"));
				bindValues.add(tempEntityValues.get("ADDRESS_LINE_1"));
				bindValues.add(tempEntityValues.get("ADDRESS_LINE_2"));
				bindValues.add(tempEntityValues.get("COUNTRY"));
				bindValues.add(tempEntityValues.get("DOM"));
			}
			bindValues.add(refId);
			bindValueToPreparedStatement(pStmt, bindValues);
			pStmt.executeUpdate();
			Utils.closeResources(pStmt);

			// Update Master
			query = new StringBuilder();
			bindValues.clear();
			query.append("update ");
			query.append(ProductFactory.getMasterTableName(productCode));

			if (productCode.equals(BusinessCodes.N001_IC))
			{
				query.append(
						" set entity = ?,  DRAWEE_NAME = ?, DRAWEE_ADDRESS_LINE_1 = ?, DRAWEE_ADDRESS_LINE_2 = ?, DRAWEE_COUNTRY = ?, DRAWEE_DOM = ? where ref_id = ?");
			}
			else if (productCode.equals(BusinessCodes.N001_LN))
			{
				query.append(" set entity = ? where ref_id = ?");
			}
			else if (productCode.equals(BusinessCodes.N001_EC))
			{
				query.append(
						" set entity = ?,  DRAWER_NAME = ?, DRAWER_ADDRESS_LINE_1 = ?, DRAWER_ADDRESS_LINE_2 = ?, DRAWER_COUNTRY = ?, DRAWER_DOM = ? where ref_id = ?");
			}
			else if (isExport)
			{
				query.append(
						" set entity = ?,  BENEFICIARY_NAME = ?, BENEFICIARY_ADDRESS_LINE_1 = ?, BENEFICIARY_ADDRESS_LINE_2 = ?, BENEFICIARY_COUNTRY = ?, BENEFICIARY_DOM = ? where ref_id = ?");
			}
			else
			{
				query.append(
						" set entity = ?,  APPLICANT_NAME = ?, APPLICANT_ADDRESS_LINE_1 = ?, APPLICANT_ADDRESS_LINE_2 = ?, APPLICANT_COUNTRY = ?, APPLICANT_DOM = ? where ref_id = ?");
			}
			pStmt1 = con.prepareStatement(query.toString());
			bindValues.add(entity);
			if (!productCode.equals(BusinessCodes.N001_LN))
			{
				bindValues.add(tempEntityValues.get("NAME"));
				bindValues.add(tempEntityValues.get("ADDRESS_LINE_1"));
				bindValues.add(tempEntityValues.get("ADDRESS_LINE_2"));
				bindValues.add(tempEntityValues.get("COUNTRY"));
				bindValues.add(tempEntityValues.get("DOM"));
			}
			bindValues.add(refId);

			bindValueToPreparedStatement(pStmt1, bindValues);
			pStmt1.executeUpdate();
			Utils.closeResources(pStmt1);

			PoolBrokerService.commitTransaction();

		}
		catch (Exception e)
		{
			try
			{
				PoolBrokerService.rollbackTransaction();
			}
			catch (Exception ee)
			{
				LOG.warn("Error while closing ResultSet or Rollback.", ee.toString(), ee);
			}

			throw new GTPException(null,
					"Product File, Update entity, ref_id = " + refId + ", entity = " + entity, e);
		}
		finally
		{
			Utils.closeResources(pStmt1);			
			Utils.closeResources(con, pStmt);
		}
	}

	/**
	 * Update entity into master and all transactions files.
	 *
	 * @param entity
	 * @throws GTPException
	 */
	public static void updateEntityForFSCM(TransactionProductFile theFile, String entity)
			throws GTPException
	{
		String productCode = theFile.getProduct_code().getValue();
		String refId = theFile.getRef_id().getValue();

		if ((entity == null) || (entity.length() == 0))
		{
			throw new GTPException(null, "Product File, update entity, invalid entity:" + entity);
		}

		Connection con = null;
		ResultSet rset = null;
		PreparedStatement pStmt = null;
		PreparedStatement pStmt1 = null;
		PreparedStatement pStmt2 = null;
		List<Object> bindValues = new ArrayList<Object>();

		try
		{
			con = PoolBrokerService.getConnection();

			// get the entity details
			Map<String, String> tempEntityValues = new HashMap<String, String>();

			pStmt = con.prepareStatement(SELECT_ENTITY_COLUMNS_TO_UPDATE_FSCM);
			bindValues.add(entity);
			bindValueToPreparedStatement(pStmt, bindValues);
			rset = pStmt.executeQuery();
			if (rset.next())
			{
				tempEntityValues.put("NAME", rset.getString("name"));
				tempEntityValues.put("STREET_NAME", rset.getString("STREET_NAME"));
				tempEntityValues.put("TOWN_NAME", rset.getString("TOWN_NAME"));
				tempEntityValues.put("COUNTRY", rset.getString("COUNTRY"));
				tempEntityValues.put("BEI", rset.getString("BEI"));
			}
			else
			{
				throw new GTPException(null,
						"Product File, update entity, file does not exist into DB.");
			}
			Utils.closeResources(pStmt);
			Utils.closeResources(con);
			
			PoolBrokerService.beginTransaction();
			con = PoolBrokerService.getConnection();
			// Update Tnx files
			StringBuilder query = new StringBuilder();
			bindValues.clear();
			query.append("update ");
			query.append(ProductFactory.getTransactionTableName(productCode));
			if (productCode.equals(BusinessCodes.N001_IN) || productCode.equals(BusinessCodes.N001_CN))
			{
				query.append(
						" set entity = ?,  SELLER_NAME = ?, SELLER_STREET_NAME = ?, SELLER_TOWN_NAME = ?, SELLER_COUNTRY = ?, SELLER_BEI = ? where ref_id = ?");
			}
			else if (productCode.equals(BusinessCodes.N001_IP)
					|| productCode.equals(BusinessCodes.N001_CR))
			{
				query.append(
						" set entity = ?,  BUYER_NAME = ?, BUYER_STREET_NAME = ?, BUYER_TOWN_NAME = ?, BUYER_COUNTRY = ?, BUYER_BEI = ? where ref_id = ?");
			}
			pStmt1 = con.prepareStatement(query.toString());
			bindValues.add(entity);
			bindValues.add(tempEntityValues.get("NAME"));
			bindValues.add(tempEntityValues.get("STREET_NAME"));
			bindValues.add(tempEntityValues.get("TOWN_NAME"));
			bindValues.add(tempEntityValues.get("COUNTRY"));
			bindValues.add(tempEntityValues.get("BEI"));
			bindValues.add(refId);
			bindValueToPreparedStatement(pStmt1, bindValues);
			pStmt1.executeUpdate();
			pStmt1.close();
			pStmt1 = null;

			// Update Master
			query = new StringBuilder();
			bindValues.clear();
			query.append("update ");
			query.append(ProductFactory.getMasterTableName(productCode));

			if (productCode.equals(BusinessCodes.N001_IN) || productCode.equals(BusinessCodes.N001_CN))
			{
				query.append(
						" set entity = ?,  SELLER_NAME = ?, SELLER_STREET_NAME = ?, SELLER_TOWN_NAME = ?, SELLER_COUNTRY = ?, SELLER_BEI = ? where ref_id = ?");
			}
			else if (productCode.equals(BusinessCodes.N001_IP)
					|| productCode.equals(BusinessCodes.N001_CR))
			{
				query.append(
						" set entity = ?,  BUYER_NAME = ?, BUYER_STREET_NAME = ?, BUYER_TOWN_NAME = ?, BUYER_COUNTRY = ?, BUYER_BEI = ? where ref_id = ?");
			}
			pStmt2 = con.prepareStatement(query.toString());
			bindValues.add(entity);
			bindValues.add(tempEntityValues.get("NAME"));
			bindValues.add(tempEntityValues.get("STREET_NAME"));
			bindValues.add(tempEntityValues.get("TOWN_NAME"));
			bindValues.add(tempEntityValues.get("COUNTRY"));
			bindValues.add(tempEntityValues.get("BEI"));
			bindValues.add(refId);

			bindValueToPreparedStatement(pStmt2, bindValues);
			pStmt2.executeUpdate();
			pStmt2.close();
			pStmt2 = null;

			rset.close();
			PoolBrokerService.commitTransaction();

		}
		catch (Exception e)
		{
			try
			{
				Utils.closeResources(rset);
				PoolBrokerService.rollbackTransaction();
			}
			catch (Exception ee)
			{
				LOG.warn("Error while closing ResultSet or Rollback.", ee.toString(), ee);
			}

			throw new GTPException(null,
					"Product File, Update entity, ref_id = " + refId + ", entity = " + entity, e);
		}
		finally
		{
			Utils.closeResources(pStmt1);
			Utils.closeResources(pStmt2);			
			Utils.closeResources(con, pStmt, rset);
		}
	}

	/**
	 * This method retrieved last authorizer name of the masterFile if the transaction was initiated from
	 * the user.
	 * 
	 * @param masterFile
	 * @return release user id and application date
	 * @throws GTPException
	 */
	public static Map<String, Object> retrieveDrawDownApplDateAndAuthoriser(MasterProductFile masterFile)
			throws GTPException
	{
		LOG.info("Entering - Method to retrieve last authoriser user and application date");
		Map resultMap = new HashMap();
		Connection con = null;
		PreparedStatement psmt = null;
		ResultSet rset = null;
		int releaseUserId = 0;
		Timestamp applDate = null;
		StringBuilder query = new StringBuilder();

		try
		{
			con = PoolBrokerService.getConnection();
			query.append("SELECT DISTINCT RELEASE_USER_ID,APPL_DATE from ");
			query.append(
					ProductFactory.getTransactionTableName(masterFile.getProduct_code().getValue()));
			query.append(" where RELEASE_DTTM = (SELECT MAX(RELEASE_DTTM) FROM ");
			query.append(
					ProductFactory.getTransactionTableName(masterFile.getProduct_code().getValue()));
			query.append(" where PROD_STAT_CODE = ? and REF_ID = ?)"); // PROD_STAT_CODE = 03 gives SQL
																		// error ,so we set the value as
																		// a string parameter
			psmt = con.prepareStatement(query.toString());
			psmt.setString(1, BusinessCodes.N005_NEW);
			psmt.setString(2, masterFile.getRef_id().getValue());
			rset = psmt.executeQuery();
			while (rset.next())
			{
				releaseUserId = rset.getInt(1);
				applDate = rset.getTimestamp(2);
			}

			resultMap.put("releaseUserId", releaseUserId);
			resultMap.put("applDate", applDate);
			LOG.info("Release user_id and application date successfully retrieved");
		}
		catch (SQLException e)
		{
			LOG.error(
					"SQLException caught while retrieveing the release user id and application date",
						e);
		}
		catch (Exception e)
		{
			throw new GTPException(
					"Exception caught while retrieveing the release user id and application date", e);
		}
		finally
		{
			Utils.closeResources(con, psmt, rset);
		}
		return resultMap;
	}

	/**
	 * method to add bank details to the xml. only used for multibank scenario.
	 * 
	 * @param xmlBuffer
	 * @param data
	 * @throws CompanyNotFoundException
	 * @throws GTPException
	 */
	public static void addBanks(StringBuilder xmlBuffer, RunData data)
			throws CompanyNotFoundException, GTPException
	{
		LOG.debug("into addBanks(StringBuilder xmlBuffer, RunData data) method");
		if (GTPSecurity.isGroupCustomer(data) || GTPSecurity.isGroup(data))
		{

			GTPCompany currentCompany = GTPSecurity.getCompany(
					((GTPUser) data.getUser()).getCompany(),
						((GTPUser) data.getUser()).getCompanyType());
			int ownerId = currentCompany.getOwner_id();
			GTPCompany ownerCompany = null;
			if (ownerId == currentCompany.getIdAsInt())
			{
				ownerCompany = currentCompany;
			}
			else
			{
				ownerCompany = GTPSecurity.getCompany(ownerId);
			}
			CompanySet banks = GTPSecurity.getBranches(ownerCompany);
			xmlBuffer.append("<banks>");
			for (Iterator bank = banks.elements(); bank.hasNext();)
			{

				GTPCompany tempBank = (GTPCompany) bank.next();
				String tempBankName = tempBank.getAbbv_name();
				String productCode = BusinessCodes.N001_FT;
				String subProductCode = BusinessCodes.N047_BILLP;
				if (GTPSecurityCheck.hasProductPermission(
						GTPSecurity.getACL(tempBank),
							tempBank.getType(),
							productCode,
							subProductCode,
							((GTPUser) data.getUser()).getEntities()))
				{
					xmlBuffer.append("<bank_abbv_name>")
							.append(tempBankName)
							.append("</bank_abbv_name>");
				}

			}

			xmlBuffer.append("</banks>");
		}
		LOG.debug("exited addBanks(StringBuilder xmlBuffer, RunData data) method");
	}

	public static void deleteEntryFromTable(String tableName, ArrayList<String> tnxIDList,
			int noOfRecordsToDelete)
	{
		Connection con = null;
		PreparedStatement stmt = null;
		List<String> tempList = new ArrayList<String>();
		StringBuffer query = new StringBuffer();

		try
		{
			if (tnxIDList.size() > 0)
			{
				// Get a connection

				int listSize = tnxIDList.size();
				double count1 = (double) listSize / noOfRecordsToDelete;
				int count = (int) Math.ceil(count1);
				int startIndex = 0;
				int endIndex = noOfRecordsToDelete;

				if (count == 1)
				{
					endIndex = listSize;
				}

				for (int i = 0; i < count; i++)
				{
					tempList = tnxIDList.subList(startIndex, endIndex);
					con = PoolBrokerService.getConnection();
					query.append("DELETE FROM ").append(tableName);
					query.append(" where tnx_id in (");
					query.append(preparePlaceHolders(tempList.size()));
					query.append(")");

					stmt = con.prepareStatement(query.toString());
					bindValueToPreparedStatement(stmt, tempList, 1);
					stmt.executeUpdate();

					startIndex = endIndex;
					if (i == count - 2)
						endIndex = tnxIDList.size();
					else
						endIndex = endIndex + noOfRecordsToDelete;

				}
			}
		}
		catch (Exception e)
		{
			LOG.error("Error in Deleting entry from " + tableName, e);
		}
		finally
		{
			Utils.closeResources(con, stmt);
		}

	}

	public static BigDecimal getELAvailableAmtFromReference(String refId) throws GTPException {
	 	BigDecimal utilizedAmt;
	 	Connection con = null;
	    PreparedStatement stmt = null;
	    ResultSet rset = null;
	    StringBuilder query = new StringBuilder();
	    query.append("select ")
			.append("lc_available_amt")
	   	  	.append(" from ")
	   	  	.append(TechnicalResourceProvider.TABLE_PRODUCT_EL)
	   	  	.append(" where ref_id=?");
	    try {
	        con = PoolBrokerService.getConnection();
	 		stmt = con.prepareStatement(query.toString());
	 		stmt.setString(1, refId);
	 		rset = stmt.executeQuery();
	 		String masterLCAvlAmt="0";
			while (rset.next())
			{
				masterLCAvlAmt = rset.getString(1);
	 		}
			if(masterLCAvlAmt == null) {
				masterLCAvlAmt="0";
			}
	 		utilizedAmt = new BigDecimal(masterLCAvlAmt);
	 		return utilizedAmt;
	 		}
	        catch (Exception e)
	 		{
	 			throw new GTPException(null, "EL Transfer getLCUtilizedAmt - " + query, e);
	 		}
	 		finally
	 		{
	 			Utils.closeResources(con, stmt, rset);
	 		}
	 }
	
	public static BigDecimal getELCUtilizedAmt(String refId, String tnxId) throws GTPException
	{
		if (LOG.isDebugEnabled())
		{
			LOG.debug("Start: get List of all Transaction amount based on refId" + refId + " ");
		}
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		StringBuilder query = new StringBuilder();
		BigDecimal utilizedAmt = BigDecimal.ZERO;
        	  query.append("select ")
        	  .append("REF_ID, TNX_ID, TNX_AMT, SUB_TNX_TYPE_CODE, TNX_STAT_CODE, SUB_TNX_STAT_CODE")
        	  .append(" from ")
        	  .append(TechnicalResourceProvider.TABLE_PRODUCT_EL_TNX)
        	  .append(" where REF_ID=?")
        	  .append(" and tnx_id !=?")
        	  .append(" and ((sub_tnx_type_code in (?,?) and tnx_stat_code in (?,?,?) and sub_tnx_stat_code in (?,?)) or (prod_stat_code in (?) and ref_id=? and tnx_id !=?)) and prod_stat_code not in (?)");
		try
		{
			con = PoolBrokerService.getConnection();
			stmt = con.prepareStatement(query.toString());
			stmt.setString(1, refId);
			stmt.setString(2, tnxId);
			stmt.setString(3,BusinessCodes.N003_TRANSFER);
			stmt.setString(4,BusinessCodes.N003_ASSIGNEE);
			stmt.setString(5,BusinessCodes.N004_UNCONTROLLED);
			stmt.setString(6,BusinessCodes.N004_CONTROLLED);
			stmt.setString(7,BusinessCodes.N004_ACKNOWLEDGED);
			stmt.setString(8,BusinessCodes.N015_PENDING_AUTHORISE);
			stmt.setString(9,BusinessCodes.N015_SENT);
			stmt.setString(10,BusinessCodes.N005_TRANSFER_ADVISE);	
			stmt.setString(11, refId);
			stmt.setString(12, tnxId);
			stmt.setString(13,BusinessCodes.N005_REJECTED);
			rset = stmt.executeQuery();

			while (rset.next())
			{
				String tnxAmt = rset.getString(3);
				if (StringUtils.isEmpty(tnxAmt))						
				{
					tnxAmt = ZERO;
				}
				utilizedAmt = utilizedAmt.add(new BigDecimal(tnxAmt));
			}

			if (LOG.isDebugEnabled())
			{
				LOG.debug("END get list of EL getLCUtilizedAmt");
			}

			return utilizedAmt;
		}
		catch (Exception e)
		{
			throw new GTPException(null, "EL Transfer getLCUtilizedAmt - " + query, e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
	}
	public static BigDecimal getLCUtilizedAmt(String refId) throws GTPException
	{
		if (LOG.isDebugEnabled())
		{
			LOG.debug("Start: get List of all Transaction amount based on refId" + refId + " ");
		}
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		StringBuilder query = new StringBuilder();
		BigDecimal utilizedAmt = BigDecimal.ZERO;
		query.append("select ")
				.append("REF_ID,TNX_ID, TNX_AMT")
				.append(" from ")
				.append(TechnicalResourceProvider.TABLE_PRODUCT_LC_TNX)
				.append(" where REF_ID=?");
		if (DefaultResourceProvider.POSTGRES_ADAPTER != null)
		{
			query.append(" and tnx_type_code IN ( " + "\'" + BusinessCodes.N002_AMEND + "\'")
					.append(
							" ) and sub_tnx_type_code IN ( "
									+ "\'"
										+ BusinessCodes.N003_AMEND_RELEASE
										+ "\'")
					.append(",")
					.append("\'" + BusinessCodes.N003_AMEND_TERMS + "\'")
					.append(") and tnx_stat_code in (")
					.append("\'" + BusinessCodes.N004_UNCONTROLLED + "\'")
					.append(",")
					.append("\'" + BusinessCodes.N004_CONTROLLED + "\'")
					.append(",")
					.append("\'" + BusinessCodes.N004_ACKNOWLEDGED + "\'")
					.append(")")
					.append(" and sub_tnx_stat_code in (")
					.append("\'" + BusinessCodes.N015_PENDING_AUTHORISE + "\'")
					.append(",")
					.append("\'" + BusinessCodes.N015_SENT + "\'")
					.append(")");
		}
		else
		{
			query.append(" and tnx_type_code IN ( " + BusinessCodes.N002_AMEND)
					.append(" ) and sub_tnx_type_code IN ( " + BusinessCodes.N003_AMEND_RELEASE)
					.append(",")
					.append(BusinessCodes.N003_AMEND_TERMS)
					.append(") and tnx_stat_code in (")
					.append(BusinessCodes.N004_UNCONTROLLED)
					.append(",")
					.append(BusinessCodes.N004_CONTROLLED)
					.append(",")
					.append(BusinessCodes.N004_ACKNOWLEDGED)
					.append(")")
					.append(" and sub_tnx_stat_code in (")
					.append(BusinessCodes.N015_PENDING_AUTHORISE)
					.append(",")
					.append(BusinessCodes.N015_SENT)
					.append(")");
		}

		try
		{
			con = PoolBrokerService.getConnection();
			stmt = con.prepareStatement(query.toString());
			stmt.setString(1, refId);
			rset = stmt.executeQuery();

			while (rset.next())
			{
				String tnxAmt = rset.getString(3);
				if (StringUtils.isEmpty(tnxAmt))
				{
					tnxAmt = ZERO;
				}
				utilizedAmt = utilizedAmt.add(new BigDecimal(tnxAmt));
			}

			if (LOG.isDebugEnabled())
			{
				LOG.debug("END get list of LC getLCUtilizedAmt");
			}

			return utilizedAmt;
		}
		catch (Exception e)
		{
			throw new GTPException(null, "LC Amend release getLCUtilizedAmt - " + query, e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
	}

	/**
	 * Checks whether a specified beneficiary is in active state. The beneficiary name is used for
	 * looking up the status.
	 *
	 * @param beneficiaryName String - The name of the beneficiary to be checked.
	 * @return boolean - true, if the beneficiary is active. false, if the beneficiary is inactive
	 * @throws GTPException - if there was an error accessing the data backend.
	 */
	public static boolean checkBeneficiaryStatus(String beneficiaryName, String companyId)
			throws GTPException
	{
		Connection con = null;
		PreparedStatement stmt = null;
		boolean active = false;
		ResultSet rset = null;
		try
		{
			if (!StringUtils.isEmpty(beneficiaryName) && !StringUtils.isEmpty(companyId))
			{
				// Get a connection
				con = PoolBrokerService.getConnection();
				// Build query
				StringBuilder query = new StringBuilder();
				query.append(
						"select active_flag from gtp_master_account where counterparty_name = ? and company_id = ? ");
				stmt = con.prepareStatement(query.toString());
				stmt.setString(1, beneficiaryName);
				stmt.setString(2, companyId);
				rset = stmt.executeQuery();
				if (rset.next() && BusinessCodes.N034_YES.equals(rset.getString(1)))
				{
					active = true;
				}
			}
		}
		catch (Exception e)
		{
			LOG.error("Error while retrieving the status of the beneficiary ", e);
			throw new GTPException(null,
					"E10003 - SQL Error while processing ValidateBeneficiaryStatus.checkBeneficiaryStatus(beneficiaryName):",
					e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
		return active;
	}

	/**
	 * Returns TRUE if Rate(From currency and TO currency) configured for the Bank Abbreviation Name.
	 *
	 * @param isoCcyCode - From Currency.
	 * @param baseIsoCcyCode - To Currency (usually, Bank's Base Currency)
	 * @param bankAbbvName - user's Bank Abbreviation Name.
	 * @return
	 * @throws GTPException
	 */
	public static boolean checkRateExist(String isoCcyCode, String baseIsoCcyCode, String bankAbbvName)
	{
		Connection con = null;
		PreparedStatement pStmt = null;
		boolean isRateConfiguredForBank = false;
		ResultSet resultSet = null;
		List<Object> bindValues = new ArrayList<>();
		try
		{
			if (!StringUtils.isEmpty(isoCcyCode)
					&& !StringUtils.isEmpty(baseIsoCcyCode)
						&& !StringUtils.isEmpty(bankAbbvName))
			{
				con = PoolBrokerService.getConnection();
				pStmt = con.prepareStatement(
						SQL_SELECT_COUNT_OF_XCH_RATES_CONFIGURED_TO_BANK_FOR_FROM_AND_TO_CURRENCIES);
				bindValues.add(isoCcyCode);
				bindValues.add(baseIsoCcyCode);
				bindValues.add(bankAbbvName);
				Utils.bindValueToPreparedStatement(pStmt, bindValues);
				resultSet = pStmt.executeQuery();
				if (resultSet.next())
				{
					isRateConfiguredForBank = resultSet.getInt(1) > 0;
				}
			}
		}
		catch (Exception e)
		{
			LOG.error(
					String.format(
							"LOGERR: Error while checking whether or not - the (FromCcy: %s, ToCcy: %s) is configured for the Bank: %s ",
								isoCcyCode,
								baseIsoCcyCode,
								bankAbbvName),
						e);
		}
		finally
		{
			Utils.closeResources(con, pStmt, resultSet);
		}
		return isRateConfiguredForBank;
	}

	/**
	 * Method to return tnxId from reference id.The product table name is picked on the basis of product
	 * code.
	 * 
	 * @param referenceId
	 * @return
	 * @throws Exception
	 */
	public static String retrieveTnxIdFromRefId(String referenceId) throws Exception
	{

		StringBuilder query = new StringBuilder();
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		String tnxId = null;
		String productCode = referenceId.substring(0, 2);
		query.append("SELECT tnx_id FROM ");
		query.append(ProductFactory.getTransactionTableName(productCode));
		query.append(" WHERE ref_id = ?");
		try
		{
			con = PoolBrokerService.getConnection();
			stmt = con.prepareStatement(query.toString());
			stmt.setString(1, referenceId);
			rset = stmt.executeQuery();
			if (rset.next())
			{
				tnxId = rset.getString(1);
			}
		}
		catch (SQLException e)
		{
			LOG.error("Error while retreiving transaction id ", e);
			throw new GTPException("Error in retrieve TnxId From RefId", e);
		}
		catch (Exception e)
		{
			LOG.error("Error while retreiving transaction id ", e);
			throw new GTPException("Error in retrieve TnxId From RefId", e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
		return tnxId;

	}

	/**
	 * This method convert \n from string to new line and add each line in to string array and append the
	 * same into xml tag.
	 * 
	 * @param narrativeDetails
	 * @return String e.g. <Line1>desc1<Line1> <Line2>desc2<Line2> <Line3/> <Line4/>
	 */
	public String convertNarrativeIntoSwiftFormat(String narrativeDetails)
	{
		StringBuilder result = new StringBuilder();
		int count = 1;
		if (StringUtils.isNotBlank(narrativeDetails))
		{
			String[] lines = narrativeDetails.split("\\r?\\n");
			for (String line : lines)
			{
				result = result.append("<Line")
						.append(count)
						.append(">")
						.append(line)
						.append("</Line")
						.append(count)
						.append(">");
				count++;
			}
		}
		while (count < 5)
		{
			result = result.append("<Line").append(count++).append("/>");
		}
		return result.toString();
	}

	/**
	 * Retrieve customer payee name by customerPayeeId
	 * 
	 * @param custPayeeId
	 * @return String customerPayeeName
	 */
	public static String getCustomerPayeeFromId(String custPayeeId)
	{
		Connection connection = null;
		PreparedStatement pstmt = null;
		ResultSet rset = null;
		String customerPayeeName = "";
		LOG.info("retrieving customer payee name...");
		try
		{
			connection = PoolBrokerService.getConnection();
			pstmt = connection.prepareStatement(SQL_SELECT_CUSTOMER_PAYEE_NAME);
			pstmt.setString(1, custPayeeId);
			rset = pstmt.executeQuery();
			while (rset.next())
			{
				customerPayeeName = rset.getString(1);
			}
		}
		catch (Exception e)
		{
			LOG.error("customer payee name is unavailable ", e);
		}
		finally
		{
			Utils.closeResources(connection, pstmt, rset);
		}
		return customerPayeeName;
	}

	/**
	 * This method returns true if the user/entity has the required permissions to get the respective
	 * drop-down values
	 * 
	 * @param subCodeDesc
	 * @param user
	 * @param data
	 * @return true/false based on the availability of permissions
	 * @throws GTPException
	 */
	public static boolean isPermissionForBulkUpload(String bkType, GTPUser user, Entity entity,
			String payRollType, RunData data) throws GTPException
	{
		boolean hasPermission = false;
		boolean hasMandatoryPermission = false;
		if (null == payRollType)
		{
			payRollType = "**";
		}
		List<String> bkuplPermissionsList = getPermissionsFromSubProdCodesForBulkUpload(
				Parameters.BULK_MAPPER,
					user.getOwnerBankAbbvname(),
					"U",
					bkType,
					payRollType);
		List<String> mandatoryPermissionsList = Arrays.asList(new String[]
		{ "bk_access", "bk_save", "bk_submit" });
		List<String> permissionsList = new ArrayList<String>();
		String groupName = PermissionsResourceProvider.GTP_DEFAULT_GROUP;
		if (entity != null
				&& !TechnicalResourceProvider.WILDCARD.equals(entity.getAbbv_name().toString()))
		{
			groupName = user.getCompany_abbv_name() + "/" + entity.getAbbv_name().getStringValue();
		}
		if (entity != null)
		{
			permissionsList = getPermissions(
					entity.getEntity_id().getStringValue(),
						user.getIdAsString(),
						groupName);
		}
		else
		{
			permissionsList = getPermissions(null, user.getIdAsString(), groupName);
		}
		for (String permission : mandatoryPermissionsList)
		{
			hasMandatoryPermission = user.getACL().hasPermission(permission);
			if (hasMandatoryPermission) {
				break;
			}
		}
		// check if user/entity has permission for bulk upload type like payment, collection etc.
		for (String permission : bkuplPermissionsList)
		{
			if (!permissionsList.isEmpty() && permissionsList.size() > 0)
			{
				hasPermission = GTPSecurityCheck.hasPermission(data, permission);
				if (hasPermission) {
					break;
				}
			}
		}
		return hasMandatoryPermission && hasPermission;
	}

	/**
	 * This method fetches the List of Sub Product Codes for Bulk Upload file type from GTP_PARAM_DATA
	 * and then constructs a list of permissions required out of these sub product codes.
	 * 
	 * @param parmId
	 * @param abbvName
	 * @param uploadType
	 * @param bulkType
	 * @param payrollType
	 * @return
	 */
	public static List getPermissionsFromSubProdCodesForBulkUpload(String parmId, String abbvName,
			String uploadType, String bulkType, String payrollType)
	{
		List subProdCodes = new ArrayList();
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		try
		{
			con = PoolBrokerService.getConnection();
			StringBuilder query = new StringBuilder();
			query.setLength(0);
			query.append("SELECT DATA_1");
			query.append(" from ")
					.append(TechnicalResourceProvider.TABLE_GTP_PARAM_DATA)
					.append(
							" where parm_id = ? and key_1 = ? and key_2 = ? and key_3 = ? and key_4 = ?");
			stmt = con.prepareStatement(query.toString());
			stmt.setString(1, parmId);
			stmt.setString(2, abbvName);
			stmt.setString(3, uploadType);
			stmt.setString(4, bulkType);
			stmt.setString(5, payrollType);
			rset = stmt.executeQuery();
			while (rset.next())
			{
				subProdCodes.add("bk_" + rset.getString(1).toLowerCase() + "_access");
			}
		}
		catch (Exception e)
		{
			LOG.error("Exception while fetching sub product codes", e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
		return subProdCodes;
	}

	/**
	 * This method returns a list of Permissions any Entity of a User has.
	 * 
	 * @param entityId
	 * @param userId
	 * @return
	 * @throws GTPException
	 */
	public static List getPermissions(String entityId, String userId, String groupName)
			throws GTPException
	{
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		List entityPermissions = new ArrayList();
		try
		{
			con = PoolBrokerService.getConnection();
			StringBuilder query = new StringBuilder();
			query.setLength(0);
			query.append("SELECT DISTINCT p.PERMISSION");
			query.append(" from ")
					.append(TechnicalResourceProvider.TABLE_GTP_PERMISSION)
					.append(" p INNER JOIN ")
					.append(TechnicalResourceProvider.TABLE_GTP_ROLE_PERMISSION)
					.append(" rp ON rp.PERMISSION_ID = p.PERMISSION_ID INNER JOIN ")
					.append(TechnicalResourceProvider.TABLE_GTP_ROLE)
					.append(" r ON rp.ROLE_ID = r.ROLE_ID INNER JOIN ");
			if (entityId != null)
			{
				query.append(TechnicalResourceProvider.TABLE_GTP_ENTITY_ROLE)
						.append(" er ON r.ROLE_ID = er.ROLE_ID INNER JOIN ")
						.append(TechnicalResourceProvider.TABLE_GTP_USER_GROUP_ROLE)
						.append(" gr ON gr.ROLE_ID = er.ROLE_ID INNER JOIN ")
						.append(TechnicalResourceProvider.TABLE_GTP_GROUP)
						.append(" g on g.GROUP_ID = gr.GROUP_ID where ");
			}
			else
			{
				query.append(TechnicalResourceProvider.TABLE_GTP_USER_GROUP_ROLE)
						.append(" gr ON gr.ROLE_ID = r.ROLE_ID INNER JOIN ")
						.append(TechnicalResourceProvider.TABLE_GTP_GROUP)
						.append(" g on g.GROUP_ID = gr.GROUP_ID where ");
			}
			if (entityId != null)
			{
				query.append("er.entity_id = ? AND ");
			}
			query.append(" gr.USER_ID = ? AND g.Groupname=?");
			stmt = con.prepareStatement(query.toString());
			if (entityId != null)
			{
				stmt.setString(1, entityId);
				stmt.setString(2, userId);
				stmt.setString(3, groupName);
			}
			else
			{
				stmt.setString(1, userId);
				stmt.setString(2, groupName);
			}
			rset = stmt.executeQuery();
			while (rset.next())
			{
				entityPermissions.add(rset.getString(1));
			}
		}
		catch (Exception e)
		{
			LOG.error("Exception while checking role permission", e);
			throw new GTPException("Exception while checking role permission", e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
		return entityPermissions;
	}

	/**
	 * Copies BaseLineOA(PO File) file to BAseline file(IP File)
	 *
	 * @param srcBaseline
	 * @param destBaseLine
	 */
	public static void copyBaseLineOAFile2BaseLineFile(BaseLineOAFile srcBaseline,
			BaseLineFile destBaseLine) throws GTPException
	{
		LOG.info("Copying BaselineOA file to BAseLine File");
		// baseline
		String ref_id = ReferenceIdGenerator.generate(BusinessCodes.N001_IP);
		String tnx_id = TransactionIdGenerator.generate();
		destBaseLine.getTnx_id().setValue(tnx_id);
		destBaseLine.getProduct().completeWith(srcBaseline.getProduct());
		destBaseLine.getRef_id().setValue(ref_id);
		destBaseLine.getBaseLine()
				.getPo_issue_date()
				.setValue(srcBaseline.getBaseLine().getIss_date().getValue());
		destBaseLine.getBaseLine()
				.getPo_ref_id()
				.setValue(srcBaseline.getBaseLine().getIssuer_ref_id().getValue());

		if ((destBaseLine.getCrossReferences() != null)
				&& (destBaseLine.getCrossReferences().size() != 0))
		{
			destBaseLine.getCrossReferences().clear();
		}
		LOG.info("Copying MainBank Details file to BAseLine File MainBank Details");
		destBaseLine.setMain_bank(srcBaseline.getMain_bank());
		destBaseLine.getMain_bank().getRef_id().setValue(ref_id);
		destBaseLine.getMain_bank().getTnx_id().setValue(tnx_id);
		destBaseLine.getMain_bank().getRole_code().setValue(srcBaseline.getMain_bank_role_code());
		destBaseLine.getMain_bank()
				.getCompany_id()
				.setValue(srcBaseline.getMain_bank().getCompany_id().getValue());
		// Banks
		destBaseLine.setIssuing_bank(srcBaseline.getIssuing_bank());
		destBaseLine.setSeller_bank(srcBaseline.getSeller_bank());
		destBaseLine.setBuyer_bank(srcBaseline.getBuyer_bank());
		destBaseLine.setAdvising_bank(srcBaseline.getAdvising_bank());

		LOG.info("Copying Dataset details like line item, payement term etc");

		// Line items
		for (Iterator<LineItemFile> ite = srcBaseline.getListOfItems().iterator(); ite.hasNext();)
		{
			LineItemFile tnx = new LineItemFile(new MasterLineItemFile(ite.next()));
			tnx.getRef_id().setValue(ReferenceIdGenerator.generate(BusinessCodes.N001_LT));
			tnx.getTnx_id().setValue(TransactionIdGenerator.generate());
			tnx.getPo_ref_id().setValue(ref_id);
			tnx.getCompany_id().setValue(srcBaseline.getCompany_id().getValue());
			tnx.getCompany_name().setValue(srcBaseline.getCompany_name().getValue());
			tnx.getEntity().setValue(null);
			destBaseLine.getListOfItems().add(tnx);
		}

		// User Info
		for (Iterator<UserInfo> ite = srcBaseline.getListOfUserInfo().iterator(); ite.hasNext();)
		{
			UserInfo tnx = new UserInfo(new MasterUserInfo(ite.next()));
			tnx.getRef_id().setValue(ref_id);
			tnx.getTnx_id().setValue(tnx_id);
			tnx.getCompany_id().setValue(srcBaseline.getCompany_id().getValue());
			destBaseLine.getListOfUserInfo().add(tnx);
		}

		// Contacts
		for (Iterator<ContactPerson> ite = srcBaseline.getListOfContacts().iterator(); ite.hasNext();)
		{
			ContactPerson tnx = new ContactPerson(new MasterContactPerson(ite.next()));
			tnx.getRef_id().setValue(ref_id);
			tnx.getTnx_id().setValue(tnx_id);
			tnx.getCompany_id().setValue(srcBaseline.getCompany_id().getValue());
			destBaseLine.getListOfContacts().add(tnx);
		}

		// Payments
		for (Iterator<PaymentTerm> ite = srcBaseline.getListOfPayments().iterator(); ite.hasNext();)
		{
			PaymentTerm tnx = new PaymentTerm(new MasterPaymentTerm(ite.next()));
			tnx.getRef_id().setValue(ref_id);
			tnx.getTnx_id().setValue(tnx_id);
			tnx.getCompany_id().setValue(srcBaseline.getCompany_id().getValue());
			if (!tnx.getAmt().isNull())
			{
				destBaseLine.getBaseLine().getPayment_terms_type().setValue("AMNT");
			}
			else if (!tnx.getPct().isNull())
			{
				destBaseLine.getBaseLine().getPayment_terms_type().setValue("PRCT");
			}
			destBaseLine.getListOfPayments().add(tnx);
		}

		// Inco Terms
		for (Iterator<IncoTerm> ite = srcBaseline.getListOfIncoTerms().iterator(); ite.hasNext();)
		{
			IncoTerm tnx = new IncoTerm(new MasterIncoTerm(ite.next()));
			tnx.getRef_id().setValue(ref_id);
			tnx.getTnx_id().setValue(tnx_id);
			tnx.getCompany_id().setValue(srcBaseline.getCompany_id().getValue());
			destBaseLine.getListOfIncoTerms().add(tnx);
		}

		// Adjustments
		for (Iterator<Allowance> ite = srcBaseline.getListOfAdjustments().iterator(); ite.hasNext();)
		{
			Allowance tnx = new Allowance(new MasterAllowance(ite.next()));
			tnx.getRef_id().setValue(ref_id);
			tnx.getTnx_id().setValue(tnx_id);
			tnx.getCompany_id().setValue(srcBaseline.getCompany_id().getValue());
			destBaseLine.getListOfAdjustments().add(tnx);
		}

		// Taxes
		for (Iterator<Allowance> ite = srcBaseline.getListOfTaxes().iterator(); ite.hasNext();)
		{
			Allowance tnx = new Allowance(new MasterAllowance(ite.next()));
			tnx.getRef_id().setValue(ref_id);
			tnx.getTnx_id().setValue(tnx_id);
			tnx.getCompany_id().setValue(srcBaseline.getCompany_id().getValue());
			destBaseLine.getListOfTaxes().add(tnx);
		}

		// User Defined Informations (Buyer & Seller)
		for (Iterator<UserInfo> ite = srcBaseline.getListOfUserInfo().iterator(); ite.hasNext();)
		{
			UserInfo tnx = new UserInfo(new MasterUserInfo(ite.next()));
			tnx.getRef_id().setValue(ref_id);
			tnx.getTnx_id().setValue(tnx_id);
			tnx.getCompany_id().setValue(srcBaseline.getCompany_id().getValue());
			destBaseLine.getListOfUserInfo().add(tnx);
		}

		// Freight Charges
		for (Iterator<Allowance> ite = srcBaseline.getListOfFreightCharges().iterator(); ite.hasNext();)
		{
			Allowance tnx = new Allowance(new MasterAllowance(ite.next()));
			tnx.getRef_id().setValue(ref_id);
			tnx.getTnx_id().setValue(tnx_id);
			tnx.getCompany_id().setValue(srcBaseline.getCompany_id().getValue());
			destBaseLine.getListOfFreightCharges().add(tnx);
		}

		// Routing Summaries
		for (Iterator<RoutingSummaryFile> ite = srcBaseline.getListOfRoutingSummaries().iterator(); ite
				.hasNext();)
		{
			RoutingSummaryFile tnx = new RoutingSummaryFile(new MasterRoutingSummaryFile(ite.next()));
			tnx.getRef_id().setValue(ref_id);
			tnx.getTnx_id().setValue(tnx_id);
			tnx.getCompany_id().setValue(srcBaseline.getCompany_id().getValue());
			destBaseLine.getListOfRoutingSummaries().add(tnx);
		}
		LOG.info("Line item, payement term etc successfully copied");

	}

	/**
	 * Get the ref id for LC when tnx id of LC is given
	 *
	 * @param tnxId
	 * @return String
	 * @throws Exception
	 */
	public static String getRefIdfromTnxId(String tnxId, String productCode) throws GTPException
	{
		StringBuilder query = new StringBuilder();
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		String refId = "";
		String productCodeVal = null;
		if (tnxId != null && productCode != null && productCode.length() == 2)
		{
		switch (productCode)
		{
			case BusinessCodes.N001_SI:
				productCodeVal = BusinessCodes.N001_LC;
				break;
			case BusinessCodes.N001_SR:
				productCodeVal = BusinessCodes.N001_EL;
				break;
			default:
				productCodeVal = productCode;
				break;
		}
		query.append("SELECT ref_id FROM ");
		query.append("GTP_PRODUCT_");
		query.append(productCodeVal.toUpperCase());
		query.append("_TNX");
		query.append(" WHERE tnx_id = ?");
		try
		{
			con = PoolBrokerService.getConnection();
			stmt = con.prepareStatement(query.toString());
			stmt.setString(1, tnxId);
			rset = stmt.executeQuery();
			if (rset.next())
			{
				refId = SecurityUtils.encodeHTML(rset.getString("ref_id"));
			}
		}
		catch (SQLException e)
		{
			throw new GTPException(e.getMessage(), e);
		}
		catch (Exception e)
		{
			throw new GTPException(e.getMessage(), e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
		}

		return refId;
	}

	/* * Returns an XML content containing encoded master content
	 *   for narrative fields
	 * @param String
	 * @param MasterNarrative
	 * @param MasterNarrative
	 * @param MasterNarrative
	 * @param MasterNarrative
	 * @param MasterNarrative
	 * @return String
	 */

	public static String toXMLMasterNarrative(String language, MasterNarrative mGoods,
			MasterNarrative mDocuments, MasterNarrative mAdditional, MasterNarrative mBeneficiary,
			MasterNarrative mRecBank)
	{
		StringBuilder xmlString = new StringBuilder();

		xmlString.append("<narrative_description_goods>");
		if (mGoods.getText().getValue() != null)
		{
			xmlString.append(mGoods.getText().getValue());
		}
		xmlString.append("</narrative_description_goods>");

		xmlString.append("<narrative_documents_required>");
		if (mDocuments.getText().getValue() != null)
		{
			xmlString.append(mDocuments.getText().getValue());
		}
		xmlString.append("</narrative_documents_required>");

		xmlString.append("<narrative_additional_instructions>");
		if (mAdditional.getText().getValue() != null)
		{
			xmlString.append(mAdditional.getText().getValue());
		}
		xmlString.append("</narrative_additional_instructions>");

		xmlString.append("<narrative_special_beneficiary>");
		if (mBeneficiary.getText().getValue() != null)
		{
			xmlString.append(mBeneficiary.getText().getValue());
		}
		xmlString.append("</narrative_special_beneficiary>");

		xmlString.append("<narrative_special_recvbank>");
		if (mRecBank.getText().getValue() != null)
		{
			xmlString.append(mRecBank.getText().getValue());
		}
		xmlString.append("</narrative_special_recvbank>");

		return xmlString.toString();
	}

	/**
	 * Retrieves KEY_2 value from GTP_PARAM_DATA for P327
	 * 
	 * @param paramId
	 * @param branchRef
	 * @return String
	 * @throws GTPException
	 */
	public static String retrieveParameter(String paramId, String branchRef) throws GTPException
	{
		String branchDescription = null;
		List<ParameterData> tempSet;
		try
		{
			ParameterKey pKey = new ParameterKey();
			pKey.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
			pKey.setParm_id(Parameters.LIQUIDITY_BRANCH_REFERENCE);
			pKey.setCompany_id(0);
			tempSet = ParameterData.retrieveAllParameterSet(pKey);
			for (ParameterData pData : tempSet)
			{
				if (pData.getKeys().getKey(ParameterKey.PARAMETER_KEY_1).equals(branchRef))
				{

					branchDescription = pData.getData(ParameterData.PARAMETER_DATA_1);
				}
			}
		}
		catch (GTPException e)
		{
			LOG.error("Error while fetching description of liquidity branch reference ", e);
		}
		return branchDescription;
	}

	/**
	 * Get the account information for an existing account
	 * 
	 * @param accountNo
	 * @param entityId
	 * @return boolean
	 * @throws GTPException
	 */
	public static boolean checkAccountNoForEntity(String accountNo, int entityId) throws GTPException
	{
		Connection connection = null;
		PreparedStatement statement = null;
		ResultSet resultSet = null;
		boolean flag = false;
		try
		{
			connection = PoolBrokerService.getConnection();
			StringBuilder query = new StringBuilder();
			query.append(ACCOUNT_FOR_ENTITY);
			statement = connection.prepareStatement(query.toString());
			statement.setString(1, accountNo);
			statement.setInt(2, entityId);
			resultSet = statement.executeQuery();
			if (resultSet.next())
			{
				flag = true;
			}
		}
		catch (Exception e)
		{
			LOG.error("error while checking account no for entity ", e);
			throw new GTPException(e);
		}
		finally
		{
			Utils.closeResources(connection, statement, resultSet);
		}
		return flag;
	}

	/**
	 * This method is used to check for the portal account type whether to display the reserved balance
	 * info to the user or not. If return 'Y' display the info to the user.
	 * 
	 * @param parmId
	 * @param accountType
	 * @return
	 */
	public static boolean checkReservedBalanceAllow(String parmId, String accountType)
	{
		boolean reservedBalanceFlag = false;
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		try
		{
			con = PoolBrokerService.getConnection();
			StringBuilder query = new StringBuilder();
			query.setLength(0);
			query.append("SELECT DATA_3");
			query.append(" from ")
					.append(TechnicalResourceProvider.TABLE_GTP_PARAM_DATA)
					.append(" where parm_id = ? and DATA_1 in (?) "); // '"+accountType+"
			stmt = con.prepareStatement(query.toString());
			stmt.setString(1, parmId);
			stmt.setString(2, accountType);
			rset = stmt.executeQuery();
			while (rset.next())
			{
				if ("Y".equalsIgnoreCase(rset.getString(ParameterData.PARAMETER_DATA_3)))
				{
					reservedBalanceFlag = true;
					break;
				}
			}
		}
		catch (Exception e)
		{
			LOG.error("Exception while fetching Data_3 values", e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
		return reservedBalanceFlag;
	}

	/**
	 * Transform a date into a well formatted date string with taking timezone as company's time zone if
	 * available
	 *
	 * @param inputDate
	 * @param dateConf
	 * @param timeConf
	 * @return String
	 */
	public static String transformNiceDateTimeZone(Timestamp inputDate, GTPUser user, String dateConf,
			String timeConf)
	{
		String userBankTimeZone = null;
		if (user != null)
		{
			userBankTimeZone = String
					.valueOf(user.getTemp(TechnicalResourceProvider.USER_BANK_TIME_ZONE));
		}
		if ("null".equals(userBankTimeZone))
		{

			String bankTimeZone = DefaultResourceProvider.TIMEZONE;
			GTPCompany company = null;
			try
			{

				company = GTPSecurity.getCompany(user.getCompany_abbv_name());
			}
			catch (CompanyNotFoundException e)
			{

				LOG.error("Company Not Found", e);
			}
			catch (GTPException e)
			{

				LOG.error("GTP Exception for Company Not Found", e);
			}

			if (company != null && GTPSecurity.isBank(company))
			{
				bankTimeZone = (!StringUtils.isEmpty(company.getTimeZone())) ? company.getTimeZone()
						: bankTimeZone;
			}
			else
			{
				GTPCompany bank = null;
				try
				{
					if (company != null)
					{
						bank = GTPSecurity.getCompany(company.getOwner_id());
						bankTimeZone = (!StringUtils.isEmpty(bank.getTimeZone())) ? bank.getTimeZone()
								: bankTimeZone;
					}
				}
				catch (CompanyNotFoundException e)
				{

					LOG.error("Bank Company Not Found", e);
				}
				catch (GTPException e)
				{

					LOG.error("GTP Exception for Bank Company Not Found", e);
				}

			}

			userBankTimeZone = bankTimeZone;

		}
		String language = ((user != null) && (user.getLanguage() != null)) ? user.getLanguage()
				: DefaultResourceProvider.LANGUAGE;
		String timeZoneId = ((user != null) && (userBankTimeZone != null)) ? userBankTimeZone
				: DefaultResourceProvider.TIMEZONE;
		TimeZone tm = TimeZone.getTimeZone(timeZoneId);

		Date date = new Date(inputDate.getYear(), inputDate.getMonth(), inputDate.getDate(),
				inputDate.getHours(), inputDate.getMinutes(), inputDate.getSeconds());

		return transformNiceDate(new Timestamp(date.getTime()), tm, language, dateConf, timeConf);
	}

	/**
	 * @param file
	 * @param language
	 * @throws GTPException
	 */
	public static void buildPendingListXml(TransactionProductFile file, String language)
			throws GTPException
	{
		LOG.info("START : buildPendingListXml()");
		String query = null;

		String refId = file.getRef_id().getValue();
		Connection connection = null;
		PreparedStatement psmt = null;
		ResultSet rset = null;
		try
		{
			connection = PoolBrokerService.getConnection();
			if (BusinessCodes.N003_CANCELLATION_REQUEST.equals(file.getSub_tnx_type_code().getValue()))
			{
				query = "Select tnx_id from GTP_PRODUCT_LC_TNX where ref_id = ? and (CANCELLATION_REQ_FLAG in (?,?) OR CANCELLATION_REQ_FLAG is null) and tnx_stat_code != ? and ((tnx_type_code = ? and sub_tnx_type_code!= ?) or (tnx_type_code = ? and (sub_tnx_type_code in (?,?))))";
				psmt = connection.prepareStatement(query);
				psmt.setString(1, refId);
				psmt.setString(2, BusinessCodes.N433_NO);
				psmt.setString(3, BusinessCodes.N433_PENDING);
				psmt.setString(4, BusinessCodes.N004_ACKNOWLEDGED);
				psmt.setString(5, BusinessCodes.N002_AMEND);
				psmt.setString(6, BusinessCodes.N003_NEW_UPLOAD);
				psmt.setString(7, BusinessCodes.N002_INQUIRE);
				psmt.setString(8, BusinessCodes.N003_DISCREPANT_ACK);
				psmt.setString(9, BusinessCodes.N003_DISCREPANT_NACK);
			}
			else
			{
				query = "Select tnx_id from GTP_PRODUCT_LC_TNX where ref_id = ? and (CANCELLATION_REQ_FLAG = ? OR CANCELLATION_REQ_FLAG is null) and tnx_stat_code != ? and ((tnx_type_code = ? and sub_tnx_type_code!= ?) or (tnx_type_code = ? and (sub_tnx_type_code in (?,?))))";
				psmt = connection.prepareStatement(query);
				psmt.setString(1, refId);
				psmt.setString(2, BusinessCodes.N433_NO);
				psmt.setString(3, BusinessCodes.N004_ACKNOWLEDGED);
				psmt.setString(4, BusinessCodes.N002_AMEND);
				psmt.setString(5, BusinessCodes.N003_NEW_UPLOAD);
				psmt.setString(6, BusinessCodes.N002_INQUIRE);
				psmt.setString(7, BusinessCodes.N003_DISCREPANT_ACK);
				psmt.setString(8, BusinessCodes.N003_DISCREPANT_NACK);
			}

			rset = psmt.executeQuery();
			List tnxList = new ArrayList();
			while (rset.next())
			{
				tnxList.add(rset.getString("tnx_id"));
			}

			if (!tnxList.isEmpty())
			{
				LOG.info("Found pending records.");
				XMLTextField pendingListField = (XMLTextField) BulkFieldFactory
						.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
				pendingListField.setName("pending_list");
				StringBuilder xmlString = new StringBuilder();
				for (int i = 0; i < tnxList.size(); i++)
				{
					String tnxId = (String) tnxList.get(i);
					LetterOfCreditFile eventFile = (LetterOfCreditFile) ProductFactory
							.newTransactionProductFile(BusinessCodes.N001_LC);

					eventFile.retrieveFileFromTnx(refId, tnxId);
					xmlString.append("<pending_record>");
					xmlString.append("<tnx_id>")
							.append(eventFile.getTnx_id().getValue())
							.append("</tnx_id>");
					String prodStatCode = eventFile.getProd_stat_code().getValue();
					String tnxStatCode = eventFile.getTnx_stat_code().getValue();
					String subTnxStatCode = eventFile.getSub_tnx_stat_code().getValue();
					StringBuilder status = new StringBuilder();
					if (StringUtils.isNotEmpty(prodStatCode))
					{
						status.append(Localization.getDecode(language, "N005", prodStatCode));
					}
					if (StringUtils.isNotEmpty(tnxStatCode))
					{
						status.append("(")
								.append(Localization.getDecode(language, "N004", tnxStatCode))
								.append(")");
					}
					if (StringUtils.isNotEmpty(subTnxStatCode))
					{
						status.append("(")
								.append(Localization.getDecode(language, "N015", subTnxStatCode))
								.append(")");
					}
					xmlString.append("<status>").append(status).append("</status>");
					xmlString.append("<bo_tnx_id>")
							.append(
									StringUtils.isNotEmpty(eventFile.getBo_tnx_id().getValue())
											? eventFile.getBo_tnx_id().getValue()
											: "")
							.append("</bo_tnx_id>");
					String tnxTypeCode = eventFile.getTnx_type_code().getValue();
					String subTnxTypeCode = eventFile.getSub_tnx_type_code().getValue();
					Integer amdNo = eventFile.getLetterOfCredit().getAmd_no().getValue();
					StringBuilder tnxTypeValue = new StringBuilder();
					if (StringUtils.isNotEmpty(tnxTypeCode))
					{
						tnxTypeValue.append(Localization.getDecode(language, "N002", tnxTypeCode));
					}
					if (StringUtils.isNotEmpty(subTnxTypeCode))
					{
						tnxTypeValue.append(" (")
								.append(Localization.getDecode(language, "N003", subTnxTypeCode))
								.append(") ");
					}
					if (amdNo != null)
					{
						tnxTypeValue.append(formatAmdNo(Integer.toString(amdNo)));
					}
					xmlString.append("<tnx_type_code>")
							.append(tnxTypeValue.toString())
							.append("</tnx_type_code>");
					xmlString.append("<bo_tnx_id>")
							.append(eventFile.getBo_tnx_id().getValue())
							.append("</bo_tnx_id>");
					xmlString.append("<tnx_cur_code>")
							.append(
									StringUtils.isNotEmpty(eventFile.getTnx_cur_code().getValue())
											? eventFile.getTnx_cur_code().getValue()
											: "")
							.append("</tnx_cur_code>");
					xmlString.append("<tnx_amt>")
							.append(
									eventFile.getTnx_amt().getValue() != null
											? eventFile.getTnx_amt().getValue()
											: "")
							.append("</tnx_amt>");
					xmlString.append("<tnx_date>")
							.append(
									eventFile.getRelease_dttm().getValue() != null
											? eventFile.getRelease_dttm().getValue()
											: "")
							.append("</tnx_date>");
					xmlString.append("</pending_record>");
				}
				pendingListField.setValue(xmlString.toString());
				file.getPresentationFields().addField("pending_list", pendingListField);
				XMLTextField pendingListCountField = (XMLTextField) BulkFieldFactory
						.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
				pendingListCountField.setName("pending_list_count");
				pendingListCountField.setValue(Integer.toString(tnxList.size()));
				file.getPresentationFields().addField("pending_list_count", pendingListCountField);
			}

		}
		catch (GTPException e)
		{
			LOG.error(
					"error while retrieving tnx_id from GTP_PRODUCT_LC_TNX for MT798 Cancellation Request.",
						e);
		}
		catch (SQLException e)
		{
			LOG.error(
					"error while retrieving tnx_id from GTP_PRODUCT_LC_TNX for MT798 Cancellation Request.",
						e);
		}
		catch (Exception e)
		{
			LOG.error(
					"error while retrieving tnx_id from GTP_PRODUCT_LC_TNX for MT798 Cancellation Request.",
						e);
		}
		finally
		{
			Utils.closeResources(connection, psmt, rset);
		}
		LOG.info("END : buildPendingListXml()");
	}

	/**
	 * @param file
	 * @param language
	 * @throws GTPException
	 */
	public static void buildPendingListXmlForEL(TransactionProductFile file, String language)
			throws GTPException
	{
		LOG.info("START : buildPendingListXmlForEL()");
		String query = null;
		Connection connection = null;
		PreparedStatement psmt = null;
		ResultSet rset = null;
		String refId = file.getRef_id().getValue();
		try
		{
			connection = PoolBrokerService.getConnection();

			if (BusinessCodes.N003_CANCELLATION_REQUEST.equals(file.getSub_tnx_type_code().getValue()))
			{
				query = "Select tnx_id from GTP_PRODUCT_EL_TNX where ref_id = ? and (CANCELLATION_REQ_FLAG in (?,?) OR CANCELLATION_REQ_FLAG is null) and tnx_stat_code != ? and tnx_type_code = ? and (sub_tnx_type_code in (?,?,?,?,?))";
				psmt = connection.prepareStatement(query);
				psmt.setString(1, refId);
				psmt.setString(2, BusinessCodes.N433_NO);
				psmt.setString(3, BusinessCodes.N433_PENDING);
				psmt.setString(4, BusinessCodes.N004_ACKNOWLEDGED);
				psmt.setString(5, BusinessCodes.N002_INQUIRE);
				psmt.setString(6, BusinessCodes.N003_TRANSFER);
				psmt.setString(7, BusinessCodes.N003_DISCREPANT_ACK);
				psmt.setString(8, BusinessCodes.N003_DISCREPANT_NACK);
				psmt.setString(9, BusinessCodes.N003_AMENDMENT_ADVICE_ACK);
				psmt.setString(10, BusinessCodes.N003_AMENDMENT_ADVICE_NACK);
			}
			else
			{
				query = "Select tnx_id from GTP_PRODUCT_EL_TNX where ref_id = ? and (CANCELLATION_REQ_FLAG = ? OR CANCELLATION_REQ_FLAG is null) and tnx_stat_code != ? and tnx_type_code = ? and (sub_tnx_type_code in (?,?,?,?,?))";
				psmt = connection.prepareStatement(query);
				psmt.setString(1, refId);
				psmt.setString(2, BusinessCodes.N433_NO);
				psmt.setString(3, BusinessCodes.N004_ACKNOWLEDGED);
				psmt.setString(4, BusinessCodes.N002_INQUIRE);
				psmt.setString(5, BusinessCodes.N003_TRANSFER);
				psmt.setString(6, BusinessCodes.N003_DISCREPANT_ACK);
				psmt.setString(7, BusinessCodes.N003_DISCREPANT_NACK);
				psmt.setString(8, BusinessCodes.N003_AMENDMENT_ADVICE_ACK);
				psmt.setString(9, BusinessCodes.N003_AMENDMENT_ADVICE_NACK);
			}

			rset = psmt.executeQuery();
			List tnxList = new ArrayList();
			while (rset.next())
			{
				tnxList.add(rset.getString("tnx_id"));
			}

			if (!tnxList.isEmpty())
			{
				LOG.info("Found pending records.");
				XMLTextField pendingListField = (XMLTextField) BulkFieldFactory
						.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
				pendingListField.setName("pending_list");
				StringBuilder xmlString = new StringBuilder();
				for (int i = 0; i < tnxList.size(); i++)
				{
					String tnxId = (String) tnxList.get(i);
					ExportLetterOfCreditFile eventFile = (ExportLetterOfCreditFile) ProductFactory
							.newTransactionProductFile(BusinessCodes.N001_EL);
					eventFile.retrieveFileFromTnx(refId, tnxId);
					xmlString.append("<pending_record>");
					xmlString.append("<tnx_id>")
							.append(eventFile.getTnx_id().getValue())
							.append("</tnx_id>");
					String prodStatCode = eventFile.getProd_stat_code().getValue();
					String tnxStatCode = eventFile.getTnx_stat_code().getValue();
					String subTnxStatCode = eventFile.getSub_tnx_stat_code().getValue();
					StringBuilder status = new StringBuilder();
					if (StringUtils.isNotEmpty(prodStatCode))
					{
						status.append(Localization.getDecode(language, "N005", prodStatCode));
					}
					if (StringUtils.isNotEmpty(tnxStatCode))
					{
						status.append("(")
								.append(Localization.getDecode(language, "N004", tnxStatCode))
								.append(")");
					}
					if (StringUtils.isNotEmpty(subTnxStatCode))
					{
						status.append("(")
								.append(Localization.getDecode(language, "N015", subTnxStatCode))
								.append(")");
					}
					xmlString.append("<status>").append(status).append("</status>");
					xmlString.append("<bo_tnx_id>")
							.append(
									StringUtils.isNotEmpty(eventFile.getBo_tnx_id().getValue())
											? eventFile.getBo_tnx_id().getValue()
											: "")
							.append("</bo_tnx_id>");
					String tnxTypeCode = eventFile.getTnx_type_code().getValue();
					String subTnxTypeCode = eventFile.getSub_tnx_type_code().getValue();
					Integer amdNo = eventFile.getExportLetterOfCredit().getAmd_no().getValue();
					StringBuilder tnxTypeValue = new StringBuilder();
					if (StringUtils.isNotEmpty(tnxTypeCode))
					{
						tnxTypeValue.append(Localization.getDecode(language, "N002", tnxTypeCode));
					}
					if (StringUtils.isNotEmpty(subTnxTypeCode))
					{
						tnxTypeValue.append(" (")
								.append(Localization.getDecode(language, "N003", subTnxTypeCode))
								.append(") ");
					}
					if (amdNo != null)
					{
						tnxTypeValue.append(formatAmdNo(Integer.toString(amdNo)));
					}
					xmlString.append("<tnx_type_code>")
							.append(tnxTypeValue.toString())
							.append("</tnx_type_code>");
					xmlString.append("<bo_tnx_id>")
							.append(eventFile.getBo_tnx_id().getValue())
							.append("</bo_tnx_id>");
					xmlString.append("<tnx_cur_code>")
							.append(
									StringUtils.isNotEmpty(eventFile.getTnx_cur_code().getValue())
											? eventFile.getTnx_cur_code().getValue()
											: "")
							.append("</tnx_cur_code>");
					xmlString.append("<tnx_amt>")
							.append(
									eventFile.getTnx_amt().getValue() != null
											? eventFile.getTnx_amt().getValue()
											: "")
							.append("</tnx_amt>");
					xmlString.append("<tnx_date>")
							.append(
									eventFile.getRelease_dttm().getValue() != null
											? eventFile.getRelease_dttm().getValue()
											: "")
							.append("</tnx_date>");
					xmlString.append("</pending_record>");
				}
				pendingListField.setValue(xmlString.toString());
				file.getPresentationFields().addField("pending_list", pendingListField);
				XMLTextField pendingListCountField = (XMLTextField) BulkFieldFactory
						.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
				pendingListCountField.setName("pending_list_count");
				pendingListCountField.setValue(Integer.toString(tnxList.size()));
				file.getPresentationFields().addField("pending_list_count", pendingListCountField);
			}

		}
		catch (GTPException e)
		{
			LOG.error(
					"error while retrieving tnx_id from GTP_PRODUCT_EL_TNX for MT798 Cancellation Request.",
						e);
		}
		catch (SQLException e)
		{
			LOG.error(
					"error while retrieving tnx_id from GTP_PRODUCT_EL_TNX for MT798 Cancellation Request.",
						e);
		}
		catch (Exception e)
		{
			LOG.error(
					"error while retrieving tnx_id from GTP_PRODUCT_EL_TNX for MT798 Cancellation Request.",
						e);
		}
		finally
		{
			Utils.closeResources(connection, psmt, rset);
		}
		LOG.info("END : buildPendingListXmlForEL()");
	}

	public String getImagePath(String imageName)
	{
		return imageName + VERSION_SUFFIX;
	}

	/**
	 * validates Event date as it should be greater than or equal to current date.
	 * 
	 * @param data
	 * @param xmlString
	 * @return
	 */
	public static boolean validateEventDate(RunData data, String xmlString)
	{
		LOG.info("start of validateClosingDate method");
		GTPUser user = (GTPUser) data.getUser();
		boolean isValid = true;
		try
		{
			String closingDate = Utils.extractXmlTagValue(xmlString, "evt_date");
			if (closingDate != null)
			{
				int validDate = 0;
				SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
				SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy");
				Date parsedDate = sdf.parse(closingDate);
				Timestamp timestamp = new Timestamp(parsedDate.getTime());
				sdf1.setTimeZone(TimeZone.getTimeZone(user.getTimeZone()));
				String closingDate1 = sdf.format(timestamp);
				String currentDate = sdf1.format(new Date(System.currentTimeMillis()));
				Date d1 = ConvertTools.stringDateTimeToTimestamp(currentDate);
				Date d2 = ConvertTools.stringDateTimeToTimestamp(closingDate1);
				validDate = d2.compareTo(d1);
				if (validDate < 0)
				{
					LOG.error("invalid event date");
					isValid = false;
				}
			}
		}

		catch (ParseException e)
		{
			Audit.audit(data, BusinessCodes.N019_TECHNICAL_ERROR);
		}

		LOG.info("end of validateEventDate method");
		return isValid;
	}
	
	public static List getBankJurisdictionRoles(String roleDest) {
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		ArrayList bindVarList = new ArrayList();
		List roles = new ArrayList();
		try
		{
			StringBuilder query = new StringBuilder();
			query.append("SELECT role_id FROM ");
			query.append(TechnicalResourceProvider.TABLE_GTP_ROLE);
			query.append(" WHERE roletype = ? AND roledest = ?");
			con = PoolBrokerService.getConnection();
			pstmt = con.prepareStatement(query.toString());
			bindVarList.add("02");
			bindVarList.add(roleDest);
			bindValueToPreparedStatement(pstmt, bindVarList);
			rs = pstmt.executeQuery();
			while(rs.next()) {
				String role = rs.getString("role_id");
				roles.add(role);
			}
		} catch (Exception e) {
			LOG.error("Error while validating roles : " + e);
		} finally {
			Utils.closeResources(con, pstmt, rs);
		}
		return roles;
	}
	
	public static List getCustomerJurisdictionRoles() {
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		ArrayList bindVarList = new ArrayList();
		List roles = new ArrayList();
		try
		{
			StringBuilder query = new StringBuilder();
			query.append("SELECT role_id FROM ");
			query.append(TechnicalResourceProvider.TABLE_GTP_ROLE);
			query.append(" WHERE roletype = ? AND roledest = ?");
			con = PoolBrokerService.getConnection();
			pstmt = con.prepareStatement(query.toString());
			bindVarList.add("02");
			bindVarList.add("03");
			bindValueToPreparedStatement(pstmt, bindVarList);
			rs = pstmt.executeQuery();
			while(rs.next()) {
				String role = rs.getString("role_id");
				roles.add(role);
			}
		} catch (Exception e) {
			LOG.error("Error while validating roles : " + e);
		} finally {
			Utils.closeResources(con, pstmt, rs);
		}
		return roles;
	}

	public static String getBankIdFromBankAbbvName(String bankAbbvName)
	{

		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		ArrayList bindVarList = new ArrayList();
		bindVarList.add(bankAbbvName);
		String bankId = null;
		try
		{
			StringBuilder query = new StringBuilder();
			query.append("SELECT COMPANY_ID FROM ");
			query.append(TechnicalResourceProvider.TABLE_COMPANY);
			query.append(" WHERE ABBV_NAME = ?");
			con = PoolBrokerService.getConnection();
			pstmt = con.prepareStatement(query.toString());
			bindValueToPreparedStatement(pstmt, bindVarList);
			rs = pstmt.executeQuery();
			while (rs.next())
			{
				bankId = rs.getString(1);
			}

		}
		catch (Exception e)
		{
			LOG.error("Error while fetching ban id from abbv name : " + e);
		}
		finally
		{
			Utils.closeResources(con, pstmt, rs);
		}
		return bankId;
	}

	public static UL arrayToHtmlUL(String values)
	{
		String[] input = values.split(",");
		UL ul = new UL(input);
		ul.addAttribute("class", "listing");
		return ul;
	}

	/**
	 * This method checks if the counterparty is FSCM Enabled or not
	 * 
	 * @param companyId
	 * @param counterpartyAbbvName
	 * @return
	 * @throws GTPException
	 */
	public static boolean isCounterpartyFSCMEnabled(int companyId, String counterpartyAbbvName)
			throws GTPException
	{
		boolean isCounterpartyFSCMEnabled = false;
		StaticBeneficiarySet setBeneficiarySet = new StaticBeneficiarySet();
		GTPCompany counterpartyCompany = null;
		StaticBeneficiary anchorParty = null;
		try {
		   counterpartyCompany = GTPSecurity.getCompany(counterpartyAbbvName);
		}
		catch(CompanyNotFoundException e) {
			LOG.error("Error fetching company details.");
		}
		GTPCompany anchorpartyCompany = GTPSecurity.getCompany(companyId);
		StaticBeneficiary poBeneficiary = setBeneficiarySet
				.getStaticBeneficiary(companyId, counterpartyAbbvName);
		if (counterpartyCompany != null ) {
		   anchorParty = setBeneficiarySet
				.getStaticBeneficiary(counterpartyCompany.getIdAsInt(), anchorpartyCompany.getName());
		}
		if ((counterpartyCompany != null && BusinessCodes.N010_CUSTOMER.equals(counterpartyCompany.getType()) && 
				anchorParty != null && StringUtils.equals(anchorParty.getFscm_enabled().getValue(), BusinessCodes.N034_YES)) ||
				(StringUtils.equals(poBeneficiary.getFscm_enabled().getValue(), BusinessCodes.N034_YES)))
		{
			isCounterpartyFSCMEnabled = true;
		}
		
		return isCounterpartyFSCMEnabled;
	}

	/**
	 * This method checks the parameter configuration and returns a Map of the address details, based on
	 * the config of "P347".
	 * 
	 * @param productCode
	 * @param subProductCode
	 * @param entity
	 * @return
	 * @throws GTPException
	 */
	public static Map<String, String> getEntityAddressDetails(String productCode, String subProductCode,
			Entity entity) throws GTPException
	{

		String addressType = "";
		ParameterKey pKeyReport = new ParameterKey();
		pKeyReport.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
		pKeyReport.setParm_id(Parameters.ADDRESS_TYPE);
		pKeyReport.addKey(ParameterKey.PARAMETER_KEY_1, productCode);
		// Check sub_product_code only for FT
		if (productCode.equalsIgnoreCase("FT"))
		{
			pKeyReport.addKey(ParameterKey.PARAMETER_KEY_2, subProductCode);
		}
		List<ParameterData> result;
		try
		{
			result = ParameterData.retrieveAllParameterSet(pKeyReport);
		}
		catch (GTPException e)
		{
			LOG.error("Error fetching address type parameter details.");
			throw e;
		}
		if (result.size() != 0)
		{
			addressType = Utils.getAddressType(result, productCode, subProductCode);
		}
		String addressLine1 = null, addressLine2 = null, dom = null;
		if (!StringUtils.isEmpty(addressType)
				&& addressType.equalsIgnoreCase(TechnicalResourceProvider.POSTAL_ADDRESS))
		{
			addressLine1 = entity.getStreet_name().getStringValue();
			addressLine2 = entity.getTown_name().getValue();
			dom = entity.getCountry_sub_div().getValue();
		}
		else if (!StringUtils.isEmpty(addressType)
				&& addressType.equalsIgnoreCase(TechnicalResourceProvider.SWIFT_ADDRESS))
		{
			if (entity.getObjectData().contains("alternative_address_line_1"))
			{
				addressLine1 = entity.getObjectData().getField("alternative_address_line_1").toString();
			}
			if (entity.getObjectData().contains("alternative_address_line_2"))
			{
				addressLine2 = entity.getObjectData().getField("alternative_address_line_2").toString();
			}
			if (entity.getObjectData().contains("alternative_address_line_3"))
			{
				dom = entity.getObjectData().getField("alternative_address_line_3").toString();
			}
		}
		else if (!StringUtils.isEmpty(addressType)
				&& addressType.equalsIgnoreCase(TechnicalResourceProvider.CHARGE_ACCOUNT_ADDRESS))
		{
			addressLine1 = entity.getAddress_line_1().getValue();
			addressLine2 = entity.getAddress_line_2().getValue();
			dom = entity.getDom().getValue();
		}
		Map addressMap = new HashMap<String, String>();
		addressMap.put("addressLine1", addressLine1);
		addressMap.put("addressLine2", addressLine2);
		addressMap.put("dom", dom);
		return addressMap;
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

	/**
	 * Retrieves country code (ISO code) of the owner bank to which the user belongs. If user is a Bank
	 * or bank group user the country code of Bank group would be retrieved.
	 * 
	 * @param userId User id of the user
	 * @return String country ISO code, returns null if system fails or any exception occurs while
	 *         retrieving the ISO code.
	 */
	public static String getOwnerBankCountryCodeForUser(String userId)
	{
		try
		{
			GTPUser user = GTPSecurity.getUser(userId);
			String bank_abbv_name = null;

			if ((BusinessCodes.N010_CUSTOMER.equals(user.getCompanyType())
					|| BusinessCodes.N010_COUNTERPARTY.equals(user.getCompanyType()))
					&& StringUtils.isNotBlank(user.getOwnerBankAbbvname()))
			{
				bank_abbv_name = user.getOwnerBankAbbvname();
			}
			else if (BusinessCodes.N010_BANK_GROUP.equals(user.getCompanyType()))
			{
				bank_abbv_name = user.getCompany_abbv_name();
			}
			else if (BusinessCodes.N010_BANK.equals(user.getCompanyType()))
			{
				GTPCompany bank = GTPSecurity.getCompany(user.getCompany_abbv_name());
				// return bank group (owner) country code
				return GTPSecurity.getCompany(bank.getOwner_id()).getCountry();
			}

			if (StringUtils.isNotBlank(bank_abbv_name))
			{
				return GTPSecurity.getCompany(bank_abbv_name).getCountry();
			}
			return "";
		}
		catch (DataBackendException e)
		{
			LOG.error("Fail to retrieve Bank country code " + userId + " : " + e.getMessage(), e);
			return "";
		}
		catch (UnknownEntityException e)
		{
			LOG.error("Fail to retrieve Bank country code " + userId + " : " + e.getMessage(), e);
			return "";
		}
		catch (GTPException e)
		{
			LOG.error("Fail to retrieve Bank country code " + userId + " : " + e.getMessage(), e);
			return "";
		}
	}

	/**
	 * Retrieves country code (ISO code) of the Company (Bank/Customer) to which the user belongs.
	 * 
	 * @param userId User id of the user
	 * @return String country ISO code, returns null if system fails or any exception occurs while
	 *         retrieving the ISO code.
	 */
	public static String getCompanyCountryCodeForUser(String userId)
	{
		try
		{
			if (StringUtils.isNotBlank(userId))
			{
				return GTPSecurity.getCompany(GTPSecurity.getUser(userId).getCompany_abbv_name())
						.getCountry();
			}
			return "";
		}
		catch (DataBackendException | UnknownEntityException | GTPException e)
		{
			LOG.error("Fail to retrieve Company country code for " + userId + " : " + e.getMessage(), e);
			return "";
		}
	}

	/**
	 * This method checks whether refId belongs to company or not
	 * 
	 * @param companyId
	 * @param productCode
	 * @param refId
	 * @param tnxId
	 * @return
	 * @throws GTPException
	 */
	public static boolean validateRefId(String companyId, String productCode, String refId, String tnxId)
			throws GTPException 
	{		
		int company_Id = StringUtils.isNotBlank(companyId) ? Integer.parseInt(companyId) : 0;
		return validateRefId(company_Id,productCode,refId,tnxId);	
	}
	
	public static boolean validateRefId(int companyId, String productCode, String refId, String tnxId)
			throws GTPException
	{
		boolean isValid = true;
		StringBuilder query = new StringBuilder();
		Connection connection = null;
		PreparedStatement psmt = null;
		ResultSet rset = null;
		List<Object> bindValues = new ArrayList<>();
		String prodCode = productCode;
		
		List<String> allProducts = ProductFactory.getAvailableProductsList();
		if(!allProducts.contains(prodCode))
		{
			return false;
		}

		if (BusinessCodes.N001_BK.equals(productCode)
				&& refId.substring(0, 2).equals(BusinessCodes.N001_LN))
		{
			return true;
		}
		if(refId.contains("_cr") || refId.contains("_dr") || refId.contains("_sw")) {
			return true;
		}
		if("111".equals(tnxId) || "222".equals(tnxId) || "333".equals(tnxId))
		{
			return true;
		}

		switch (productCode)
		{
			case BusinessCodes.N001_IN:
			case BusinessCodes.N001_IP:
			case BusinessCodes.N001_SO:
			case BusinessCodes.N001_PO:
				// There is common table for IN, IP, SO and PO i.e. GTP_PRODUCT_PO_TNX, so validation
				// will be done
				// through only this table when product code is any of these
				prodCode = BusinessCodes.N001_PO;
				break;
			case BusinessCodes.N001_SI:
				prodCode = BusinessCodes.N001_LC;
				break;
			case BusinessCodes.N001_SR:
				prodCode = BusinessCodes.N001_EL;
				break;
			case BusinessCodes.N001_CR:
				prodCode = BusinessCodes.N001_CN;
				break;
			default:
				if (productCode.length() == 2)
				{
					prodCode = productCode;
				}
				break;
		}
		try
		{
			connection = PoolBrokerService.getConnection();
			query.append(
					"select 1 from GTP_PRODUCT_"
							+ prodCode
								+ "_TNX where COMPANY_ID = ? and REF_ID = ? ");
			bindValues.add(companyId);
			bindValues.add(refId);
			if (tnxId != null)
			{
				query.append(" and TNX_ID = ? ");
				bindValues.add(tnxId);
			}
			psmt = connection.prepareStatement(query.toString());
			bindValueToPreparedStatement(psmt, bindValues);
			rset = psmt.executeQuery();
			if (!rset.next())
			{
				isValid = false;
			}
		}
		catch (Exception e)
		{
			LOG.error("error while checking refId", e);
			throw new GTPException("Input parameter is not valid", e);
		}
		finally
		{
			Utils.closeResources(connection, psmt, rset);
		}
		return isValid;
	}

	/**
	 * This method checks whether logged-in user can access refId.
	 * 
	 * @param data
	 * @param productCode
	 * @param refId
	 * @return
	 * @throws GTPException
	 */
	public static boolean canUserAccessRefId(RunData data, String productCode, String refId)
			throws GTPException
	{
		boolean canUserAccessRefId = true;
		final GTPUser currentUser = (GTPUser) data.getUser();
		final int currentUserCompanyId = currentUser.getCompanyId();
		final String currentUserCompanyType = currentUser.getCompanyType();
		String query = null;
		Connection connection = null;
		PreparedStatement pStmt = null;
		ResultSet rSet = null;
		List<Object> bindValues = new ArrayList<Object>();

		try
		{
			if (DefaultResourceProvider.BANK_BANKGROUP_TYPE_LIST.contains(currentUserCompanyType)
					&& ProductFactory.getAvailableProductsList().contains(productCode))
			{
				connection = PoolBrokerService.getConnection();
				// getOwnerIdByRefId
				query = "SELECT OWNER_ID FROM GTP_COMPANY WHERE COMPANY_ID IN (SELECT COMPANY_ID FROM GTP_PRODUCT_"
						+ productCode
							+ "_TNX WHERE REF_ID = ? ) ";
				bindValues.add(refId);
				pStmt = connection.prepareStatement(query);
				bindValueToPreparedStatement(pStmt, bindValues);
				rSet = pStmt.executeQuery();
				if (rSet.next())
				{
					canUserAccessRefId = StringUtils
							.equals(rSet.getString(1), String.valueOf(currentUserCompanyId));
				}
			}
		}
		catch (Exception e)
		{
			LOG.error("Error occured while checking whether the current user has access to refId.");
			throw new GTPException(e);
		}
		finally
		{
			Utils.closeResources(connection, pStmt, rSet);
		}
		return canUserAccessRefId;
	}

	/**
	 * This method fetches the customer description based on BO ref id and column value.
	 * 
	 * @param backOfficeColumn
	 * @param backOfficeRef
	 * @return
	 * @throws Exception
	 */

	public static String getCustomerDescByBackOffice(String backOfficeColumn, String backOfficeRef)
			throws Exception
	{
		Connection connection = null;
		PreparedStatement statement = null;
		ResultSet resultSet = null;
		String result = null;
		try
		{
			connection = PoolBrokerService.getConnection();
			StringBuffer query = new StringBuffer();
			query.append(CUSTOMER_DESCRIPTION_BACK_OFFICE);
			query.append(" where " + backOfficeColumn + " = ?");
			statement = connection.prepareStatement(query.toString());
			statement.setString(1, backOfficeRef);
			resultSet = statement.executeQuery();
			while (resultSet.next())
			{
				result = String.valueOf(resultSet.getString(1));
			}
		}
		catch (Exception e)
		{
			LOG.error(
					"error while retrieving Customer Description from back office reference "
							+ backOfficeRef,
						e);
			throw e;
		}
		finally
		{
			Utils.closeResources(connection, statement, resultSet);
		}
		return result;
	}

	public static int getNoOfContracts(TransactionProductFile file, RunData data)
	{

		String productCode = file.getProduct_code().getStringValue();
		String subProductCode = file.getSub_product_code().getStringValue();
		int noOfContracts = 0;
		try
		{
			if ((productCode == null) || !(productCode.length() > 0))
			{
				LOG.debug("Build FX xml - Product Code is null or empty.");
			}

			GTPUser user = (GTPUser) data.getUser();
			GTPCompany usercompany = GTPSecurity.getCompany(user.getCompany_abbv_name());
			CompanySet attachedBanks = GTPSecurity.getRelations(usercompany);

			Iterator itr = attachedBanks.elements();
			String noOfContract = "";

			while (itr.hasNext())
			{
				GTPCompany attachedbank = (GTPCompany) itr.next();
				String attachedCompanyId = attachedbank.getIdAsString();

				ParameterKey keys = new ParameterKey();
				keys.setCompany_id(attachedCompanyId);
				keys.setParm_id(Parameters.FX);
				keys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
				keys.addKey(ParameterKey.PARAMETER_KEY_1, Utils.FX_NBR_CONTRACT);
				keys.addKey(ParameterKey.PARAMETER_KEY_2, productCode);
				keys.addKey(ParameterKey.PARAMETER_KEY_3, subProductCode);
				List paramDataList = ParameterData.retrieveBestMatchParameterSet(keys);

				if (paramDataList.size() > 0)
				{
					ParameterData paramData = (ParameterData) paramDataList.get(0);

					if (LOG.isDebugEnabled())
					{
						LOG.debug("able to retrive some values from the paramter");
					}
					noOfContract = paramData.getData(ParameterData.PARAMETER_DATA_1);
				}

			}

			noOfContracts = Integer.parseInt(noOfContract);
		}
		catch (Exception e)
		{
			LOG.error("Error in closing resource", e);
		}
		return noOfContracts;

	}

	/**
	 * Copies BaseLine(SO File) file to BAseline file(IN File)
	 *
	 * @param srcBaseline
	 * @param destBaseLine
	 */
	public static void copyBaseLineFile2BaseLineFile(BaseLineFile srcBaseline, BaseLineFile destBaseLine)
			throws GTPException
	{
		LOG.info("Copying BaselineOA file to BAseLine File");
		// baseline
		String ref_id = ReferenceIdGenerator.generate(BusinessCodes.N001_IN);
		String tnx_id = TransactionIdGenerator.generate();
		destBaseLine.getTnx_id().setValue(tnx_id);
		destBaseLine.getProduct().completeWith(srcBaseline.getProduct());
		destBaseLine.getAppl_date().setValue(new Timestamp(System.currentTimeMillis()));
		destBaseLine.getRef_id().setValue(ref_id);
		destBaseLine.getBaseLine()
				.getIss_date()
				.setValue(srcBaseline.getBaseLine().getIss_date().getValue());
		destBaseLine.getBaseLine()
				.getPo_ref_id()
				.setValue(srcBaseline.getBaseLine().getIssuer_ref_id().getValue());
		if ((destBaseLine.getCrossReferences() != null)
				&& (destBaseLine.getCrossReferences().size() != 0))
		{
			destBaseLine.getCrossReferences().clear();
		}
		LOG.info("Copying MainBank Details file to BAseLine File MainBank Details");
		destBaseLine.setMain_bank(srcBaseline.getMain_bank());
		destBaseLine.getMain_bank().getRef_id().setValue(ref_id);
		destBaseLine.getMain_bank().getTnx_id().setValue(tnx_id);
		destBaseLine.getMain_bank().getRole_code().setValue(srcBaseline.getMain_bank_role_code());
		destBaseLine.getMain_bank()
				.getCompany_id()
				.setValue(srcBaseline.getMain_bank().getCompany_id().getValue());
		// Banks
		destBaseLine.setIssuing_bank(srcBaseline.getIssuing_bank());
		destBaseLine.setSeller_bank(srcBaseline.getSeller_bank());
		destBaseLine.setBuyer_bank(srcBaseline.getBuyer_bank());
		destBaseLine.setAdvising_bank(srcBaseline.getAdvising_bank());
		LOG.info("Copying Dataset details like line item, payement term etc");
		// Line items
		for (Iterator<LineItemFile> ite = srcBaseline.getListOfItems().iterator(); ite.hasNext();)
		{
			LineItemFile tnx = new LineItemFile(new MasterLineItemFile(ite.next()));
			tnx.getRef_id().setValue(ReferenceIdGenerator.generate(BusinessCodes.N001_LT));
			tnx.getTnx_id().setValue(TransactionIdGenerator.generate());
			tnx.getPo_ref_id().setValue(ref_id);
			tnx.getCompany_id().setValue(srcBaseline.getCompany_id().getValue());
			tnx.getCompany_name().setValue(srcBaseline.getCompany_name().getValue());
			tnx.getEntity().setValue(null);
			destBaseLine.getListOfItems().add(tnx);
		}

		// Contacts
		for (Iterator<ContactPerson> ite = srcBaseline.getListOfContacts().iterator(); ite.hasNext();)
		{
			ContactPerson tnx = new ContactPerson(new MasterContactPerson(ite.next()));
			tnx.getRef_id().setValue(ref_id);
			tnx.getTnx_id().setValue(tnx_id);
			tnx.getCompany_id().setValue(srcBaseline.getCompany_id().getValue());
			destBaseLine.getListOfContacts().add(tnx);
		}

		// Payments
		for (Iterator<PaymentTerm> ite = srcBaseline.getListOfPayments().iterator(); ite.hasNext();)
		{
			PaymentTerm tnx = new PaymentTerm(new MasterPaymentTerm(ite.next()));
			tnx.getRef_id().setValue(ref_id);
			tnx.getTnx_id().setValue(tnx_id);
			tnx.getCompany_id().setValue(srcBaseline.getCompany_id().getValue());
			destBaseLine.getListOfPayments().add(tnx);
			if (!tnx.getAmt().isNull())
			{
				destBaseLine.getBaseLine().getPayment_terms_type().setValue("AMNT");
			}
			else if (!tnx.getPct().isNull())
			{
				destBaseLine.getBaseLine().getPayment_terms_type().setValue("PRCT");
			}
		}

		// Inco Terms
		for (Iterator<IncoTerm> ite = srcBaseline.getListOfIncoTerms().iterator(); ite.hasNext();)
		{
			IncoTerm tnx = new IncoTerm(new MasterIncoTerm(ite.next()));
			tnx.getRef_id().setValue(ref_id);
			tnx.getTnx_id().setValue(tnx_id);
			tnx.getCompany_id().setValue(srcBaseline.getCompany_id().getValue());
			destBaseLine.getListOfIncoTerms().add(tnx);
		}

		// Adjustments
		for (Iterator<Allowance> ite = srcBaseline.getListOfAdjustments().iterator(); ite.hasNext();)
		{
			Allowance tnx = new Allowance(new MasterAllowance(ite.next()));
			tnx.getRef_id().setValue(ref_id);
			tnx.getTnx_id().setValue(tnx_id);
			tnx.getCompany_id().setValue(srcBaseline.getCompany_id().getValue());
			destBaseLine.getListOfAdjustments().add(tnx);
		}
		// Taxes
		for (Iterator<Allowance> ite = srcBaseline.getListOfTaxes().iterator(); ite.hasNext();)
		{
			Allowance tnx = new Allowance(new MasterAllowance(ite.next()));
			tnx.getRef_id().setValue(ref_id);
			tnx.getTnx_id().setValue(tnx_id);
			tnx.getCompany_id().setValue(srcBaseline.getCompany_id().getValue());
			destBaseLine.getListOfTaxes().add(tnx);
		}
		// User Defined Informations (Buyer & Seller)
		for (Iterator<UserInfo> ite = srcBaseline.getListOfUserInfo().iterator(); ite.hasNext();)
		{
			UserInfo tnx = new UserInfo(new MasterUserInfo(ite.next()));
			tnx.getRef_id().setValue(ref_id);
			tnx.getTnx_id().setValue(tnx_id);
			tnx.getCompany_id().setValue(srcBaseline.getCompany_id().getValue());
			destBaseLine.getListOfUserInfo().add(tnx);
		}
		// Freight Charges
		for (Iterator<Allowance> ite = srcBaseline.getListOfFreightCharges().iterator(); ite.hasNext();)
		{
			Allowance tnx = new Allowance(new MasterAllowance(ite.next()));
			tnx.getRef_id().setValue(ref_id);
			tnx.getTnx_id().setValue(tnx_id);
			tnx.getCompany_id().setValue(srcBaseline.getCompany_id().getValue());
			destBaseLine.getListOfFreightCharges().add(tnx);
		}

		// Routing Summaries
		for (Iterator<RoutingSummaryFile> ite = srcBaseline.getListOfRoutingSummaries().iterator(); ite
				.hasNext();)
		{
			RoutingSummaryFile tnx = new RoutingSummaryFile(new MasterRoutingSummaryFile(ite.next()));
			tnx.getRef_id().setValue(ref_id);
			tnx.getTnx_id().setValue(tnx_id);
			tnx.getCompany_id().setValue(srcBaseline.getCompany_id().getValue());
			destBaseLine.getListOfRoutingSummaries().add(tnx);
		}
		LOG.info("Line item, payement term etc successfully copied");

	}

	/**
	 * public method to retrieve bank's time-zone
	 * 
	 * @param runData
	 * @return
	 */
	public static TimeZone getBankTimeZone(RunData runData)
	{
		// Retrieve bank's timeZone
		GTPUser user = (GTPUser) runData.getUser();
		TimeZone bankTz = null;
		try
		{
			if (user.getCompany_abbv_name() != null)
			{
				GTPCompany company = GTPSecurity.getCompany(user.getCompany_abbv_name());
				bankTz = GTPSecurity.retrieveBankTimezone(company);
			}
			else
			{
				String bankName = runData.getParameters().getString(TechnicalResourceProvider.COMPANY);
				GTPCompany bank = GTPSecurity.getCompany(bankName);
				bankTz = TimeZone.getTimeZone(bank.getTimeZone());
			}
		}
		catch (GTPException e)
		{
			LOG.error("Company doesn't exist", e);
		}
		return bankTz;
	}

	/**
	 * Method to whether beneficiary name belongs to companyID or not in Master Beneficiary table
	 * 
	 * @param abbvName
	 * @param companyId
	 * @return
	 * @throws Exception
	 */
	public static boolean isBeneficiaryNameBelongsToCompany(String abbvName, String companyId)
	{
		boolean isAbbvNameExist = false;
		Connection connection = null;
		PreparedStatement statement = null;
		ResultSet resultSet = null;
		try
		{
			connection = PoolBrokerService.getConnection();
			StringBuffer query = new StringBuffer();
			query.append(SQL_SELECT_MASTER_BENEFICIARY);
			statement = connection.prepareStatement(query.toString());
			statement.setString(1, abbvName);
			statement.setString(2, companyId);
			resultSet = statement.executeQuery();
			if (resultSet.next())
			{
				isAbbvNameExist = true;
			}
		}
		catch (Exception e)
		{
			LOG.error("error while checking abbv name");
		}
		finally
		{
			Utils.closeResources(connection, statement, resultSet);
		}
		return isAbbvNameExist;
	}

	public static boolean checkIfExistingFTDeal(String tradeId)
	{
		boolean isExistingFT = false;
		Connection connection = null;
		PreparedStatement statement = null;
		ResultSet resultSet = null;
		try
		{
			connection = PoolBrokerService.getConnection();
			StringBuilder query = new StringBuilder();
			query.append(SQL_CHECK_IF_INCOMING_DEAL_IS_EXISTING_FT);
			statement = connection.prepareStatement(query.toString());
			statement.setString(1, tradeId);
			resultSet = statement.executeQuery();
			if (resultSet.next())
			{
				isExistingFT = true;
			}
		}
		catch (Exception e)
		{
			LOG.error("error while checking if incoming deal is an existing FT" + e);
		}
		finally
		{
			Utils.closeResources(connection, statement, resultSet);
		}
		return isExistingFT;

	}

	public static boolean isDebitSideOftheFundTransfer(String tradeId, String ccy)
	{
		boolean isDebitSide = false;
		Connection connection = null;
		PreparedStatement statement = null;
		ResultSet resultSet = null;
		try
		{
			connection = PoolBrokerService.getConnection();
			StringBuilder query = new StringBuilder();
			query.append(SQL_SELECT_DEBIT_CURCODE_FT);
			statement = connection.prepareStatement(query.toString());
			statement.setString(1, tradeId);
			resultSet = statement.executeQuery();
			if (resultSet.next())
			{
				if (ccy.equals(resultSet.getString(1)))
				{
					isDebitSide = true;
				}
			}
		}
		catch (Exception e)
		{
			LOG.error("error while checking if incoming deal is an existing FT", e);
		}
		finally
		{
			Utils.closeResources(connection, statement, resultSet);
		}
		return isDebitSide;
	}

	public static String getCompanyIdByLogo(String logoId) throws GTPException
	{
		String companyId = "";
		Connection con = null;
		PreparedStatement preparedStmt = null;
		ResultSet rset = null;
		try
		{
			con = PoolBrokerService.getConnection();
			String query = SQL_STATIC_LOGO_BY_LOGO_ID;
			preparedStmt = con.prepareStatement(query);
			preparedStmt.setString(1, logoId);
			rset = preparedStmt.executeQuery();
			if (rset.next())
			{
				companyId = rset.getString(1);
			}
		}
		catch (Exception e)
		{
			LOG.error("Error while validating logo : " + logoId, e);
			throw new GTPException(e);
		}
		finally
		{
			Utils.closeResources(con, preparedStmt, rset);
		}
		return companyId;
	}

	public static String getCompanyName(String ref_id, String product_code) throws GTPException
	{

		Connection con = null;
		PreparedStatement preparedStmt = null;
		ResultSet rset = null;
		String company_name = "";
		String prodCode = product_code;
		try
		{			
			if (prodCode == null || prodCode.length() != 2)
			{
				LOG.warn("Invalid product_code : " + product_code + " , retrieving product code from ref_id ...");
				prodCode = (StringUtils.isNotBlank(ref_id) &&  ref_id.length() >= 2) ? ref_id.substring(0, 2) : "";
			}
			
			if (StringUtils.isBlank(prodCode))
			{
				LOG.error("Error while getting company name for ref_id : " + ref_id + " product_code : " + product_code);
				throw new GTPException("Invalid Input parameter ref_id or product_code");
			}
			
			if (BusinessCodes.N001_IN.equals(product_code)
					|| BusinessCodes.N001_IP.equals(product_code)
						|| BusinessCodes.N001_SO.equals(product_code)
						|| BusinessCodes.N001_PO.equals(product_code))
			{
				prodCode = BusinessCodes.N001_PO;
			}
			else if (BusinessCodes.N001_SI.equals(product_code))
			{
				prodCode = BusinessCodes.N001_LC;
			}
			else if (BusinessCodes.N001_SR.equals(product_code))
			{
				prodCode = BusinessCodes.N001_EL;
			}
			else if (BusinessCodes.N001_CR.equals(product_code))
			{
				prodCode = BusinessCodes.N001_CN;
			}

			con = PoolBrokerService.getConnection();
			String query = SQL_STATIC_COMPANY_NAME_FROM_COMAPNY_ID
					+ "from GTP_PRODUCT_"
						+ prodCode
						+ "_TNX where ref_id = ?) ";
			preparedStmt = con.prepareStatement(query);
			preparedStmt.setString(1, ref_id);
			rset = preparedStmt.executeQuery();
			if (rset.next())
			{
				company_name = rset.getString(1);
			}
		}
		catch (GTPException e)
		{
			throw e;
		}
		catch (Exception e)
		{
			LOG.error("Error while getting company name for ref_id : " + ref_id, e);
			throw new GTPException(e);
		}
		finally
		{
			Utils.closeResources(con, preparedStmt, rset);
		}
		return company_name;
	}

	public static String getCompanyNameFromCompanyId(String company_id) throws GTPException
	{
		Connection con = null;
		PreparedStatement preparedStmt = null;
		ResultSet rset = null;
		String company_name = "";
		try
		{
			con = PoolBrokerService.getConnection();
			String query = SQL_STATIC_COMPANY_NAME_FROM_COMAPNY_ID_ABBV_NAME
					+ "from GTP_COMPANY where company_id = ?) ";
			preparedStmt = con.prepareStatement(query);
			preparedStmt.setString(1, company_id);
			rset = preparedStmt.executeQuery();
			if (rset.next())
			{
				company_name = encodeHTMLForSXSS(rset.getString(1));
			}
		}
		catch (Exception e)
		{
			LOG.error("Error while getting company name for ref_id : " + company_id, e);
			throw new GTPException(e);
		}
		finally
		{
			Utils.closeResources(con, preparedStmt, rset);
		}
		return company_name;
	}
	public static List getActiveCompanies() {
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rset = null;
		List activeCompanies = new ArrayList();
		List bindVarList = new ArrayList();
		try {
			StringBuilder query = new StringBuilder();
			query.append("SELECT abbv_name FROM ");
			query.append(TechnicalResourceProvider.TABLE_COMPANY);
			query.append(" WHERE actv_flag = ?");
			con = PoolBrokerService.getConnection();
			pstmt = con.prepareStatement(query.toString());
			bindVarList.add("A");
			bindValueToPreparedStatement(pstmt, bindVarList);
			rset = pstmt.executeQuery();
			while (rset.next()) {
				activeCompanies.add(rset.getString("abbv_name"));	
			}
		} catch (Exception e) {
			LOG.error("Error while fetching companies. ", e);
		} finally {
			Utils.closeResources(con, pstmt, rset);
		}
		return activeCompanies;
	}
	/**
	 * Converts datetime (in milliseconds) from one TimeZone to another.
	 * 
	 * @param dateTime in milliseconds.
	 * @param fromTZ from-TimeZone
	 * @param toTZ to-TimeZone
	 */
	public static Date ConvertTimeZone(long dateTime, TimeZone fromTZ, TimeZone toTZ)
	{
		Calendar calendar = Calendar.getInstance();

		calendar.setTimeZone(fromTZ);
		calendar.setTimeInMillis(dateTime);

		calendar.add(Calendar.MILLISECOND, fromTZ.getRawOffset() * -1);
		if (fromTZ.inDaylightTime(calendar.getTime()))
		{
			calendar.add(Calendar.MILLISECOND, calendar.getTimeZone().getDSTSavings() * -1);
		}

		calendar.add(Calendar.MILLISECOND, toTZ.getRawOffset());
		if (toTZ.inDaylightTime(calendar.getTime()))
		{
			calendar.add(Calendar.MILLISECOND, toTZ.getDSTSavings());
		}

		return calendar.getTime();
	}

	/**
	 * Extract List of Authorizer id's and returns a formatted string to be displayed in preview and
	 * pdf's
	 * 
	 * @param userIds
	 * @return
	 * @throws NumberFormatException
	 */
	public String extractUserName(String userIds) throws NumberFormatException
	{
		if (StringUtils.isEmpty(userIds))
		{
			return "";
		}
		LOG.debug("List of authorizers : " + userIds);

		StringBuilder userList = new StringBuilder();
		String[] ids = userIds.split(",");
		try
		{
			for (String id : ids)
			{
				GTPUser user = Utils.retrieveUserData(Integer.parseInt(id));
				userList.append(
						"\n ["
								+ Utils.getFirstNameLastName(
										user.getFirstName(),
											user.getLastName(),
											false)
									+ "] ");
			}
		}
		catch (GTPException exception)
		{
			LOG.error("Error while retrieving user data");
		}
		return userList.toString();
	}

	public static boolean checkAccountIdExist(String account_id) throws GTPException
	{
		Connection connection = null;
		PreparedStatement statement = null;
		ResultSet resultSet = null;
		boolean flag = false;
		try
		{
			connection = PoolBrokerService.getConnection();
			StringBuilder query = new StringBuilder();
			query.append(GET_ACCOUNT_NO);
			statement = connection.prepareStatement(query.toString());
				statement.setString(1, account_id);
			resultSet = statement.executeQuery();
			if (resultSet.next())
			{
				flag = true;
			}
		}
		catch (Exception e)
		{
			LOG.error("error while checking account no for entity ", e);
			throw new GTPException(e);
		}
		finally
		{
			Utils.closeResources(connection, statement, resultSet);
		}
		return flag;
	}

	public static boolean ValidateCurrencyCode(String currencyCode, String companyAbbvName)
	{
		boolean isValidCurcode = false;
		Connection con = null;
		PreparedStatement preparedStmt = null;
		ResultSet rset = null;
		String SQL_CURRENCY_CODE = "select distinct iso_code from "
				+ TechnicalResourceProvider.TABLE_BANK_CURRENCY
					+ " where iso_code=? and (bank_abbv_name = '*' or bank_abbv_name = ?)";
		try
		{
			// get a connection to the db
			con = PoolBrokerService.getConnection();
			String query = SQL_CURRENCY_CODE;
			preparedStmt = con.prepareStatement(query);
			preparedStmt.setString(1, currencyCode);
			preparedStmt.setString(2, companyAbbvName);
			rset = preparedStmt.executeQuery();
			if (rset.next())
			{
				isValidCurcode = true;
			}
		}
		catch (Exception e)
		{
			isValidCurcode = false;
			GTPException.log("Exception while validating Currency code", e);
		}
		finally
		{
			Utils.closeResources(con, preparedStmt, rset);
		}
		// TODO Connection leak
		return isValidCurcode;
	}

	public static void closeResources(Statement pstmt)
	{
		try
		{
			if (pstmt != null)
			{
				pstmt.close();
			}
		}
		catch (Exception exc)
		{
			LOG.warn("Error in closing result set", exc);
		}

	}

	public static boolean validateSwiftBICCode(String bicCode, String paramId) throws Exception
	{
		Connection con = null;
		PreparedStatement preparedStmt = null;
		ResultSet rset = null;
		try
		{
			con = PoolBrokerService.getConnection();
			StringBuilder query = new StringBuilder();
			query.append(SQL_BIC_CODE);
			preparedStmt = con.prepareStatement(query.toString());
			preparedStmt.setString(1, paramId);
			preparedStmt.setString(2, bicCode);
			rset = preparedStmt.executeQuery();
			if (rset.next())
			{
				return true;
			}
		}
		catch (Exception e)
		{
			LOG.error("Error while Retriving BIC Code : " + bicCode, e);
		}
		finally
		{
			Utils.closeResources(con, preparedStmt, rset);
		}
		return false;
	}

	public static String getIntermediaryFlagbyBICCode(String bicCode, String paramId)
	{
		Connection con = null;
		PreparedStatement preparedStmt = null;
		ResultSet rset = null;
		try
		{
			con = PoolBrokerService.getConnection();
			StringBuilder query = new StringBuilder();
			query.append(SQL_BIC_CODE);
			preparedStmt = con.prepareStatement(query.toString());
			preparedStmt.setString(1, paramId);
			preparedStmt.setString(2, bicCode);
			rset = preparedStmt.executeQuery();
			if (rset.next())
			{
				return rset.getString(2);
			}
		}
		catch (Exception e)
		{
			LOG.error("Error while Retriving BIC Code : " + bicCode, e);
		}
		finally
		{
			Utils.closeResources(con, preparedStmt, rset);
		}
		return null;
	}

	public static boolean validateIntermediarySwiftBICCode(String bicCode, String paramId)
	{
		Connection con = null;
		PreparedStatement preparedStmt = null;
		ResultSet rset = null;
		try
		{
			con = PoolBrokerService.getConnection();
			StringBuilder query = new StringBuilder();
			query.append(SQL_BIC_CODE);
			if (paramId.equals(Parameters.HK_RTGS_BIC_CODE))
			{
				query.append(" and data_8 = 'N' ");
			}
			preparedStmt = con.prepareStatement(query.toString());
			preparedStmt.setString(1, paramId);
			preparedStmt.setString(2, bicCode);
			rset = preparedStmt.executeQuery();
			if (rset.next())
			{
				return true;
			}
		}
		catch (Exception e)
		{
			LOG.error("Error while Retriving BIC Code : " + bicCode, e);
		}
		finally
		{
			Utils.closeResources(con, preparedStmt, rset);
		}
		return false;
	}

	public static boolean validateMEPSBICCode(String bicCode)
	{
		Connection con = null;
		PreparedStatement preparedStmt = null;
		ResultSet rset = null;
		try
		{
			con = PoolBrokerService.getConnection();
			StringBuilder query = new StringBuilder();
			query.append(SQL_GET_MEPS_BIC_CODES);
			preparedStmt = con.prepareStatement(query.toString());
			preparedStmt.setString(1, bicCode);
			rset = preparedStmt.executeQuery();
			if (rset.next())
			{
				return true;
			}
		}
		catch (Exception e)
		{
			LOG.error("Error while Retriving BIC Code : " + bicCode, e);
		}
		finally
		{
			Utils.closeResources(con, preparedStmt, rset);
		}
		return false;
	}

	public static String getCounterpartyNickname(String counterPartname, int companyId)
			throws GTPException
	{
		LOG.debug("entered getCounterpartyNickname method");
		String nickName = "";
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rset = null;
		try
		{
			con = PoolBrokerService.getConnection();
			String query = "select counterparty_nickname from gtp_master_account where counterparty_name=? and company_id=?";
			pstmt = con.prepareStatement(query);
			pstmt.setString(1, counterPartname);
			pstmt.setInt(2, companyId);
			rset = pstmt.executeQuery();
			while (rset.next())

			{
				nickName = encodeHTMLForSXSS(rset.getString(1));
			}

		}
		catch (Exception ex)
		{
			throw new GTPException(null,
					"unable to retrieve beneficiary nickname from beneficiary name :" + counterPartname,
					ex);
		}
		finally
		{
			Utils.closeResources(con, pstmt, rset);
		}
		LOG.debug("exited getCounterpartyNickname method");
		return nickName;
	}

	/**
	 * Checks if the entered bank code for a bank is valid or not.
	 * 
	 * @param beneficiaryBankCode
	 * @param bankAbbvname
	 * @return true - if the bank code is valid, else false
	 * @throws GTPException
	 */
	public static boolean bankCodeValidation(String beneficiaryBankCode, String beneficiaryBranchCode)
			throws GTPException
	{
		LOG.info("entered bankCodeValidation method");
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rset = null;
		try
		{
			con = PoolBrokerService.getConnection();
			String query = "select bank_code, bank_name from gtp_bank_data where bank_code=? and branch=?";
			pstmt = con.prepareStatement(query);
			pstmt.setString(1, beneficiaryBankCode);
			pstmt.setString(2, beneficiaryBranchCode);
			rset = pstmt.executeQuery();
			if (rset.next())
			{
				return true;
			}

		}
		catch (Exception ex)
		{
			throw new GTPException(
					"Unable to validate bank code and branch code for bank :" + beneficiaryBankCode, ex);
		}
		finally
		{
			Utils.closeResources(con, pstmt, rset);
		}
		LOG.info("exited bankCodeValidation method");
		return false;
	}

	public static String stringISODateTime(String dateString)
	{
		String dateStringTime = dateString.substring(10);
		String convertDateSring = ConvertTools.stringDateToIsoDateString(dateString);
		dateString = convertDateSring.concat(dateStringTime);
		DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
		LocalDateTime newDate = LocalDateTime.parse(dateString, format);
		dateString = newDate.toString().concat("Z");
		return dateString;
	}

	public static String stringUTCDateTime(String dateString)
	{
		String dateStringTime = dateString.substring(10);
		String convertDateSring = ConvertTools.stringDateToIsoDateString(dateString);
		dateString = convertDateSring.concat(dateStringTime);
		DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
		LocalDateTime newDate = LocalDateTime.parse(dateString, format);
		ZonedDateTime zonedtime = newDate.atZone(ZoneId.systemDefault());
		dateString = zonedtime.withZoneSameInstant(ZoneOffset.UTC).toString();
		return dateString;

	}

	public static String retrieveNackMessage(Object object)
	{
		InterfaceErrorEvent interfaceerror = (InterfaceErrorEvent) object;
		String xml = interfaceerror.getTrigger().toString();
		StringBuilder message = new StringBuilder();
		DateFormat dateFormat = new SimpleDateFormat(
				Localization.getString(DefaultResourceProvider.LANGUAGE, TIMEZONE_DATE_TIME_FORMAT)
						.trim());
		Date date = new Date();
		String formattedDate = dateFormat.format(date);
		String boRefId = Utils.extractXmlTagValue(xml, "bo_ref_id");
		String boTnxId = Utils.extractXmlTagValue(xml, "bo_tnx_id");
		Object[] args = new Object[3];
		args[0] = formattedDate;
		args[1] = boRefId;
		args[2] = boTnxId;
		message.append(
				ConvertTools.formatMessage(
						Localization.getGTPString(
								DefaultResourceProvider.LANGUAGE,
									"ALERT_BODY_NACK_KEY_BO"),
							args));
		StackTraceElement[] stackTrace = interfaceerror.getError().getStackTrace();
		message.append(interfaceerror.getError().getCause()).append("\n").append("\nStack Trace\n");
		for (StackTraceElement msg : stackTrace)
		{
			message.append(msg.toString() + "\n");
		}

		return message.toString();
	}

	public static CustomerReferenceSet getDeletedReferencesforBO(
			CustomerReferenceSet deletedCustomerReferences, String companyId) throws GTPException

	{
		CustomerReferenceSet custRefSet = new CustomerReferenceSet();
		CustomerReferenceSet nonattachedcustRefSet = new CustomerReferenceSet();
		if (deletedCustomerReferences.getListOfCustomerReferences() != null
				&& !deletedCustomerReferences.getListOfCustomerReferences().isEmpty())
		{
			for (CustomerReference reference : deletedCustomerReferences.getListOfCustomerReferences())
			{
				String customerReferenceValue = reference.getReference();
				if (DefaultResourceProvider.REFERENCE_BACK_OFFICE_DUPLICATE)
				{
					try
					{
						custRefSet.retrieveUniqueReferenceByBankIdCustRef(
								customerReferenceValue,
									companyId);
					}
					catch (GTPException e)
					{
						throw new CustomerReferenceValidationException(e);
					}
				}
				if (custRefSet.size() == 0)
				{
					nonattachedcustRefSet = deletedCustomerReferences;
				}
			}
		}

		return nonattachedcustRefSet;
	}

	/*
	 * 		Retrieves the list of company_id's with a particular customer reference within a bank.
	 */
	/*
	 * 		Retrieves the list of company_id's with a particular customer reference within a bank.
	 */
	public static List<Integer> getListofCustomerIdFromCustomerReference(String customerReference,
			List banks) throws GTPException
	{
		Connection connection = null;
		PreparedStatement statement = null;
		ResultSet resultSet = null;
		List<Integer> companyIdList = new ArrayList<Integer>();
		int count = 0;
		try
		{
			connection = PoolBrokerService.getConnection();
			StringBuilder query = new StringBuilder();
			query.append(CUSTOMER_ID_FROM_CUSTOMER_REFERENCE);
			if (!((null == banks) || banks.isEmpty()))
			{
				String inPlaceHolders = Utils.preparePlaceHolders(banks.size());
				query.append(" AND ref.BANK_ABBV_NAME IN (" + inPlaceHolders + ") ");
			}
			statement = connection.prepareStatement(query.toString());
			statement.setString(1, customerReference);
			if (!((null == banks) || banks.isEmpty()))
			{
				Iterator iterator = banks.iterator();
				int i = 2;
				while (iterator.hasNext())
				{
					statement.setString(i++, (String) iterator.next());
				}
			}
			resultSet = statement.executeQuery();
			while (resultSet.next())
			{
				Integer result = 0;
				result = resultSet.getInt(1);
				companyIdList.add(result);
				count++;
			}

			if (count <= 0)
			{
				String errorMsg = "Found no customer linked to reference " + customerReference;
				LOG.error(errorMsg);
				throw new GTPException(errorMsg);
			}
		}
		catch (Exception e)
		{
			LOG.error("Error while getting Customer from Customer Reference " + customerReference, e);
			throw new GTPException(e);
		}
		finally
		{
			Utils.closeResources(connection, statement, resultSet);
		}
		return companyIdList;
	}

	/*
	 * Cnaps validations
	 */
	public static boolean isDomesticCode(String _bankCode)
	{

		boolean domesticBankCode = true;
		String crossBorderBankCode = JetspeedResources.getString("cross.border.cnaps.bank.code", "");
		if (!"".equals(crossBorderBankCode))
		{
			String bankCodePrefix = _bankCode.substring(0, 3);
			String[] bankCodeList = crossBorderBankCode.split(";");
			for (int i = 0; i < bankCodeList.length; i++)
			{
				if (bankCodePrefix.equals(bankCodeList[i].trim()))
				{
					domesticBankCode = false;
					break;
				}
			}
		}

		return domesticBankCode;
	}

	public static String getCNAPSBankName(String _bankCode)
	{

		String SELECT_BANK_CODE = "select bank_name from GTP_BANK_DATA bank_data where 1=1 and id like 'CNP%' and bank_code = ? "
				+ "and type = '02'";

		String bankName = null;
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		sdf.setTimeZone(TimeZone.getTimeZone("Asia/Shanghai"));

		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try
		{
			con = PoolBrokerService.getConnection();
			pstmt = con.prepareStatement(SELECT_BANK_CODE);

			pstmt.setString(1, _bankCode);
			/*
			 * pstmt.setString(2, strDate); pstmt.setString(3, strDate);
			 */

			rs = pstmt.executeQuery();

			if (rs.next())
			{
				bankName = rs.getString(1).trim();
				if ("".equals(bankName))
					bankName = null;
			}
		}
		catch (SQLException e)
		{
			LOG.error("SQL Exception : \n" + e);
		}
		catch (Exception e1)
		{
			LOG.error("Exception : \n" + e1);
		}
		finally
		{
			Utils.closeResources(con, pstmt, rs);
		}
		return bankName;
	}

	/*
	 * Cross Currency Validations
	 */
	public static boolean hasCrossCurrencyRestriction(String bankAbbvName)
	{
		ParameterKey keys = new ParameterKey();
		keys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
		keys.setParm_id(Parameters.CROSS_CURRENCY);
		keys.setCompany_id(ParameterKey.KEY_WILDCARD);
		keys.addKey(ParameterKey.PARAMETER_KEY_1, bankAbbvName);
		List<ParameterData> dataSet = null;
		boolean currencyRestriction = false;
		String data = "";
		try
		{
			dataSet = ParameterData.retrieveBestMatchParameterSetFromCache(keys);
			if (dataSet != null && !dataSet.isEmpty())
			{
				data = (dataSet.get(0)).getData(ParameterData.PARAMETER_DATA_1);
				currencyRestriction  = BusinessCodes.N034_YES.equals(data);
			}
		}
		catch (GTPException e)
		{
			LOG.error(e.getMessage(), e);
		}

		return currencyRestriction;
	}

	public static Set<String> businessCnapsDetailTypeList(String cnapsType)
	{

		Set<String> resultList = new HashSet<String>();
		String[] businessDetailTypeList;
		String businessDetailTypeKey = "CNAPS_BUSINESS_DETAIL_TYPE".concat("_").concat(cnapsType);

		String businessDetailType = JetspeedResources.getString(businessDetailTypeKey, "");
		businessDetailTypeList = businessDetailType.split(";");

		for (String bdtype : businessDetailTypeList)
		{
			bdtype = bdtype.replace("*", "");
			resultList.add(bdtype.trim().toUpperCase());
		}

		return resultList;
	}

	public static Set<String> businessCnapsTypeList(String cnapsType)
	{

		Set<String> resultList = new HashSet<String>();
		String[] businessTypeList;
		String businessTypeKey = "CNAPS_BUSINESS_TYPE".concat("_").concat(cnapsType);

		String businessType = JetspeedResources.getString(businessTypeKey, "");
		businessTypeList = businessType.split(";");

		for (String btype : businessTypeList)
		{
			btype = btype.replace("*", "");
			resultList.add(btype.trim().toUpperCase());
		}

		return resultList;
	}

	public static boolean checkDateFormat(String date) throws GTPException
	{
		SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy");
		boolean isDateFormatCorrect = true;
		sdf1.setLenient(false);

		try
		{
			sdf1.parse(date);
		}
		catch (ParseException e)
		{
			LOG.error("Date format error. Received Date format: " + date + e.getMessage(), e);
			isDateFormatCorrect = false;
		}
		return isDateFormatCorrect;

	}

	public static void setObjectValue(FundTransferFile ftFile, String name, String value)
	{

		StringField objectData = new StringField();
		objectData.setName(name);
		objectData.setValue(value);
		ftFile.getFundTransfer().getObjectData().getFieldsCollector().put(name, objectData);

	}

	public static boolean isValidAmountForCCY(String _amount, String _ccy)
	{

		String SELECT_CCY_CODE = "select decimal_number from GTP_MASTER_CURRENCY where iso_code = ?";

		boolean amountValid = true;

		try
		{
			Double.parseDouble(_amount);
		}
		catch (NumberFormatException nfe)
		{
			amountValid = false;
			return amountValid;
		}

		int indexOfDot = _amount.indexOf('.');

		if (indexOfDot != -1)
		{
			String amountDecimalNumber = _amount.substring(indexOfDot + 1);
			int fractionAmount = Integer.parseInt(amountDecimalNumber);

			if (fractionAmount != 0)
			{
				Connection con = null;
				PreparedStatement pstmt = null;
				ResultSet rs = null;
				try
				{
					con = PoolBrokerService.getConnection();
					pstmt = con.prepareStatement(SELECT_CCY_CODE);

					pstmt.setString(1, _ccy);

					rs = pstmt.executeQuery();

					if (rs.next())
					{
						int ccyDecimalNumber = rs.getInt(1);
						if (amountDecimalNumber.length() > ccyDecimalNumber)
						{
							amountValid = false;
						}
					}
				}
				catch (SQLException e)
				{
					LOG.error("SQL Exception : \n" + e);
				}
				catch (Exception e1)
				{
					LOG.error("Exception : \n" + e1);
				}
				finally
				{
					Utils.closeResources(con, pstmt, rs);
				}
			}
		}
		return amountValid;
	}

	public static boolean WithinAllowedEmails(String _emails, int limit)
	{

		String[] emailList = _emails.split(";");
		return (emailList.length <= limit);
	}

	public static void buildCnapsBusinessType(FundTransferFile ftFile, String cnapsType)
			throws GTPException
	{

		StringBuffer businessTypes = new StringBuffer();
		String[] businessTypeList;
		String businessTypeKey = "CNAPS_BUSINESS_TYPE".concat("_").concat(cnapsType);
		int defaultItem = -1;

		String businessType = JetspeedResources.getString(businessTypeKey, "");

		businessTypeList = businessType.split(";");
		if (businessTypeList.length == 1)
			defaultItem = 0;

		for (int i = 0; i < businessTypeList.length; i++)
		{
			String bt = businessTypeList[i];
			if (bt.contains("*"))
			{
				bt = bt.replace("*", "");
				businessTypeList[i] = bt;
				defaultItem = i;
			}
			businessTypes.append("<business_type>");
			businessTypes.append("<code>").append(bt.trim()).append("</code>");
			businessTypes.append("<description>")
					.append(businessTypeKey.concat("_").concat(bt.trim()))
					.append("</description>");
			businessTypes.append("</business_type>");
		}

		XMLTextField businessTypeXML = (XMLTextField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
		businessTypeXML.setValue(businessTypes.toString());
		businessTypeXML.setName("business_types");
		ftFile.getPresentationFields().addField("business_types", businessTypeXML);

		// default selection if there is 1 entry or default to marked item
		if (defaultItem != -1)
		{

			XMLTextField defaultBusinessType = (XMLTextField) BulkFieldFactory
					.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
			defaultBusinessType.setValue(businessTypeList[defaultItem]);
			ftFile.getPresentationFields().addField("business_type", defaultBusinessType);
		}

	}

	public static void buildCnapsBusinessDetailType(FundTransferFile ftFile, String cnapsType)
			throws GTPException
	{

		StringBuffer businessDetailTypes = new StringBuffer();
		String[] businessDetailTypeList;
		String businessDetailTypeKey = "CNAPS_BUSINESS_DETAIL_TYPE".concat("_").concat(cnapsType);
		int defaultItem = -1;

		String businessDetailType = JetspeedResources.getString(businessDetailTypeKey, "");

		businessDetailTypeList = businessDetailType.split(";");
		if (businessDetailTypeList.length == 1)
			defaultItem = 0;

		for (int i = 0; i < businessDetailTypeList.length; i++)
		{

			String bdt = businessDetailTypeList[i];
			if (bdt.contains("*"))
			{
				bdt = bdt.replace("*", "");
				businessDetailTypeList[i] = bdt;
				defaultItem = i;
			}

			businessDetailTypes.append("<business_detail_type>");
			businessDetailTypes.append("<code>").append(bdt.trim()).append("</code>");
			businessDetailTypes.append("<description>")
					.append(businessDetailTypeKey.concat("_").concat(bdt.trim()))
					.append("</description>");
			businessDetailTypes.append("</business_detail_type>");
		}

		XMLTextField businessDetailTypeXML = (XMLTextField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
		businessDetailTypeXML.setValue(businessDetailTypes.toString());
		businessDetailTypeXML.setName("business_detail_types");
		ftFile.getPresentationFields().addField("business_detail_types", businessDetailTypeXML);

		// default selection if there is 1 entry or default to marked item
		if (defaultItem != -1)
		{

			XMLTextField defaultBusinessDetailType = (XMLTextField) BulkFieldFactory
					.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
			defaultBusinessDetailType.setValue(businessDetailTypeList[defaultItem]);
			ftFile.getPresentationFields().addField("business_detail_type", defaultBusinessDetailType);
		}

	}

	public static void setCnapsDefaultAccount(GTPUser user, FundTransferFile ftFile, String productType)
			throws GTPException
	{

		Account accountNumber = retrieveOnlyAccount(user, productType);

		if (accountNumber != null)
		{
			ftFile.getFundTransfer()
					.getApplicant_act_cur_code()
					.setValue(accountNumber.cur_code.toString());
			ftFile.getFundTransfer().getApplicant_act_no().setValue(accountNumber.account_no.toString());
			ftFile.getFundTransfer()
					.getApplicant_act_name()
					.setValue(accountNumber.acct_name.toString());
			ftFile.getFundTransfer()
					.getApplicant_act_description()
					.setValue(accountNumber.getDescription().toString());
			ftFile.getFundTransfer()
					.getApplicant_reference()
					.setValue(accountNumber.bo_cust_number.toString());
			setObjectValue(
					ftFile,
						"applicant_act_nra_flag",
						accountNumber.getObjectData().getFieldsCollector().get("nra").toString());
			setObjectValue(
					ftFile,
						"applicant_act_bank_account_type",
						accountNumber.getObjectData()
								.getFieldsCollector()
								.get("bank_account_type")
								.toString());
			setObjectValue(ftFile, "applicant_act_routing_bic", accountNumber.routing_bic.toString());
			setObjectValue(
					ftFile,
						"applicant_act_pab",
						accountNumber.getObjectData()
								.getFieldsCollector()
								.get("applicant_act_pab")
								.toString());
		}

	}

	public static Account retrieveOnlyAccount(GTPUser user, String _context)
	{

		Account accountNumber = null;
		List<UserAccount> matchingUserAccountAssignment = null;

		int recCount = 0;

		Map<Integer, Map<Integer, List<UserAccount>>> userEntityAccountMap = user.getAccounts()
				.getUserAccounts();
		for (Map.Entry<Integer, Map<Integer, List<UserAccount>>> userAccountMap : userEntityAccountMap
				.entrySet())
		{

			for (Map.Entry<Integer, List<UserAccount>> ua : userAccountMap.getValue().entrySet())
			{

				Account _account = user.getAccounts().getAccounts().get(ua.getKey());
				if (_account != null && "Y".equalsIgnoreCase(_account.actv_flag.getValue()))
				{

					List<UserAccount> userAccountAssignment = ua.getValue();
					for (int i = 0; i < userAccountAssignment.size(); i++)
					{
						String context = userAccountAssignment.get(i).context_value.toString();
						if (context.equals(_context))
						{
							accountNumber = _account;
							matchingUserAccountAssignment = userAccountAssignment;
							recCount += 1;
							break;

						}
					}

				}
				if (recCount > 1)
					break;
			}
			if (recCount > 1)
				break;
		}

		if (recCount == 1)
		{

			String PAB = "N";

			for (int i = 0; i < matchingUserAccountAssignment.size(); i++)
			{
				if (matchingUserAccountAssignment.get(i).getContext_key().toString().equals("PAB"))
				{
					PAB = matchingUserAccountAssignment.get(i).getContext_value().toString();
					break;
				}
			}

			StringField objectData = new StringField();
			objectData.setName("applicant_act_pab");
			objectData.setValue(PAB);
			accountNumber.getObjectData().addField("applicant_act_pab", objectData);

			return accountNumber;

		}

		return null;
	}

	public static String getProductSpecificRegex(String defaultResource, String defaultRegex,
			String productType)
	{
		String regex = DefaultResourceProvider.getResource(defaultResource + "_" + productType);
		return regex != null ? regex : defaultRegex;
	}

	/**
	 * Validation for IP Address
	 * 
	 * @param ipAddress
	 * @return
	 */
	public static boolean isValidIPAddress(String ipAddress)
	{
		boolean isValid = false;
		if (DefaultResourceProvider.AUDITING_IPADDRESS_ENABLED && StringUtils.isNotBlank(ipAddress))
		{
			isValid = InetAddresses.isInetAddress(ipAddress);
		}
		return isValid;
	}

	public static boolean hasPendingBankUserTransactionsCheck(String abbv_name) throws Exception
	{
		if (DefaultResourceProvider.SYSTEM_FEATURES_CONCURRENCY)
		{
			Connection con = null;
			PreparedStatement pstmt = null;
			ResultSet rset = null;
			try
			{
				con = PoolBrokerService.getConnection();
				pstmt = con.prepareStatement(SQL_BANK_USER_PENDING_TNX);
				pstmt.setString(1, BusinessCodes.N004_UNCONTROLLED);
				pstmt.setString(2, BusinessCodes.N004_UNCONTROLLED_BANK);
				pstmt.setString(3, BusinessCodes.N004_INCOMPLETE);
				pstmt.setString(4, BusinessCodes.N004_INCOMPLETE_BANK);
				pstmt.setString(5, abbv_name);
				rset = pstmt.executeQuery();
				if (rset.next())
				{
					return rset.getInt(1) > 0;
				}
			}
			catch (Exception exception)
			{
				LOG.error(
						"Failed to get pending Transactions for the matrix id " + abbv_name,
							exception);
				throw exception;
			}
			finally
			{
				Utils.closeResources(con, pstmt, rset);
			}
			return false;
		}
		else
			return false;
	}

	public static boolean hasPendingUserTransactionsCheck(String loginId) throws Exception
	{
		if (DefaultResourceProvider.SYSTEM_FEATURES_CONCURRENCY)
		{

			Connection con = null;
			PreparedStatement pstmt = null;
			ResultSet rset = null;
			try
			{
				con = PoolBrokerService.getConnection();
				pstmt = con.prepareStatement(SQL_USER_PENDING_TNX);
				pstmt.setString(1, BusinessCodes.N004_UNCONTROLLED);
				pstmt.setString(2, BusinessCodes.N004_UNCONTROLLED_BANK);
				pstmt.setString(3, BusinessCodes.N004_INCOMPLETE);
				pstmt.setString(4, BusinessCodes.N004_INCOMPLETE_BANK);
				pstmt.setString(5, loginId);
				rset = pstmt.executeQuery();
				if (rset.next())
				{
					return rset.getInt(1) > 0;
				}
			}
			catch (Exception exception)
			{
				LOG.error("Failed to get pending Transactions for the matrix id " + loginId, exception);
				throw exception;
			}
			finally
			{
				Utils.closeResources(con, pstmt, rset);
			}
			return false;
		}
		else
			return false;

	}

	public static boolean hasPendingUserTransactionsCheck(String loginId, String companyAbbvName)
			throws Exception
	{
		if (DefaultResourceProvider.SYSTEM_FEATURES_CONCURRENCY)
		{
			Connection con = null;
			PreparedStatement pstmt = null;
			ResultSet rset = null;
			try
			{
				con = PoolBrokerService.getConnection();
				pstmt = con.prepareStatement(SQL_USERC_PENDING_TNX);
				pstmt.setString(1, BusinessCodes.N004_UNCONTROLLED);
				pstmt.setString(2, BusinessCodes.N004_UNCONTROLLED_BANK);
				pstmt.setString(3, BusinessCodes.N004_INCOMPLETE);
				pstmt.setString(4, BusinessCodes.N004_INCOMPLETE_BANK);
				pstmt.setString(5, loginId);
				pstmt.setString(6, companyAbbvName);
				rset = pstmt.executeQuery();
				if (rset.next())
				{
					return rset.getInt(1) > 0;
				}
			}
			catch (Exception exception)
			{
				LOG.error("Failed to get pending Transactions for the matrix id " + loginId, exception);
				throw exception;
			}
			finally
			{
				Utils.closeResources(con, pstmt, rset);
			}
			return false;
		}
		else
			return false;

	}

	public static boolean hasPendingJMTransactionsCheck(String roleId) throws Exception
	{
		if (DefaultResourceProvider.SYSTEM_FEATURES_CONCURRENCY)
		{
			Connection con = null;
			PreparedStatement pstmt = null;
			ResultSet rset = null;
			try
			{
				con = PoolBrokerService.getConnection();
				pstmt = con.prepareStatement(SQL_ROLES_PENDING_TNX);
				pstmt.setString(1, BusinessCodes.N004_UNCONTROLLED);
				pstmt.setString(2, BusinessCodes.N004_UNCONTROLLED_BANK);
				pstmt.setString(3, BusinessCodes.N004_INCOMPLETE);
				pstmt.setString(4, BusinessCodes.N004_INCOMPLETE_BANK);
				pstmt.setString(5, roleId);
				rset = pstmt.executeQuery();
				if (rset.next())
				{
					return rset.getInt(1) > 0;
				}
			}
			catch (Exception exception)
			{
				LOG.error("Failed to get pending Transactions for the matrix id " + roleId, exception);
				throw exception;
			}
			finally
			{
				Utils.closeResources(con, pstmt, rset);
			}
			return false;
		}
		else
			return false;
	}

	public static boolean hasPendingBeneUploadTransactionsCheck(String accountId) throws Exception
	{
		if (DefaultResourceProvider.SYSTEM_FEATURES_CONCURRENCY)
		{
			Connection con = null;
			PreparedStatement pstmt = null;
			ResultSet rset = null;
			try
			{
				con = PoolBrokerService.getConnection();
				pstmt = con.prepareStatement(SQL_BENE_UPLOAD_PENDING_TNX);
				pstmt.setString(1, BusinessCodes.N004_UNCONTROLLED);
				pstmt.setString(2, BusinessCodes.N004_UNCONTROLLED_BANK);
				pstmt.setString(3, BusinessCodes.N004_INCOMPLETE);
				pstmt.setString(4, BusinessCodes.N004_INCOMPLETE_BANK);
				pstmt.setString(5, accountId);
				rset = pstmt.executeQuery();
				if (rset.next())
				{
					return rset.getInt(1) > 0;
				}
			}
			catch (Exception exception)
			{
				LOG.error(
						"Failed to get pending Transactions for the matrix id " + accountId,
							exception);
				throw exception;
			}
			finally
			{
				Utils.closeResources(con, pstmt, rset);
			}
			return false;
		}
		else
			return false;
	}

	public static boolean hasPendingExternalAcctTransactionsCheck(String accountId) throws Exception
	{
		if (DefaultResourceProvider.SYSTEM_FEATURES_CONCURRENCY)
		{
			Connection con = null;
			PreparedStatement pstmt = null;
			ResultSet rset = null;
			try
			{
				con = PoolBrokerService.getConnection();
				pstmt = con.prepareStatement(SQL_EXT_ACCT_PENDING_TNX);
				pstmt.setString(1, BusinessCodes.N004_UNCONTROLLED);
				pstmt.setString(2, BusinessCodes.N004_UNCONTROLLED_BANK);
				pstmt.setString(3, BusinessCodes.N004_INCOMPLETE);
				pstmt.setString(4, BusinessCodes.N004_INCOMPLETE_BANK);
				pstmt.setString(5, accountId);
				rset = pstmt.executeQuery();
				if (rset.next())
				{
					return rset.getInt(1) > 0;
				}
			}
			catch (Exception exception)
			{
				LOG.error(
						"Failed to get pending Transactions for the matrix id " + accountId,
							exception);
				throw exception;
			}
			finally
			{
				Utils.closeResources(con, pstmt, rset);
			}
			return false;
		}
		else
			return false;
	}

	public static boolean hasPendingCounterpartyTransactionsCheck(String accountId) throws Exception
	{
		if (DefaultResourceProvider.SYSTEM_FEATURES_CONCURRENCY)
		{
			Connection con = null;
			PreparedStatement pstmt = null;
			ResultSet rset = null;
			try
			{
				con = PoolBrokerService.getConnection();
				pstmt = con.prepareStatement(SQL_COUNTERPARTY_PENDING_TNX);
				pstmt.setString(1, BusinessCodes.N004_UNCONTROLLED);
				pstmt.setString(2, BusinessCodes.N004_UNCONTROLLED_BANK);
				pstmt.setString(3, BusinessCodes.N004_INCOMPLETE);
				pstmt.setString(4, BusinessCodes.N004_INCOMPLETE_BANK);
				pstmt.setString(5, accountId);
				rset = pstmt.executeQuery();
				if (rset.next())
				{
					return rset.getInt(1) > 0;
				}
			}
			catch (Exception exception)
			{
				LOG.error(
						"Failed to get pending Transactions for the matrix id " + accountId,
							exception);
				throw exception;
			}
			finally
			{
				Utils.closeResources(con, pstmt, rset);
			}
			return false;
		}
		else
			return false;
	}

	public static boolean hasPendingExtAcctUploadTransactionsCheck(String accountId) throws Exception
	{
		if (DefaultResourceProvider.SYSTEM_FEATURES_CONCURRENCY)
		{
			Connection con = null;
			PreparedStatement pstmt = null;
			ResultSet rset = null;
			try
			{
				con = PoolBrokerService.getConnection();
				pstmt = con.prepareStatement(SQL_EXT_UPLOAD_PENDING_TNX);
				pstmt.setString(1, BusinessCodes.N004_UNCONTROLLED);
				pstmt.setString(2, BusinessCodes.N004_UNCONTROLLED_BANK);
				pstmt.setString(3, BusinessCodes.N004_INCOMPLETE);
				pstmt.setString(4, BusinessCodes.N004_INCOMPLETE_BANK);
				pstmt.setString(5, accountId);
				rset = pstmt.executeQuery();
				if (rset.next())
				{
					return rset.getInt(1) > 0;
				}
			}
			catch (Exception exception)
			{
				LOG.error(
						"Failed to get pending Transactions for the matrix id " + accountId,
							exception);
				throw exception;
			}
			finally
			{
				Utils.closeResources(con, pstmt, rset);
			}
			return false;
		}
		else
			return false;
	}

	public static boolean checkBeneficiaryDupNmTxn(String beneName) throws Exception
	{
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		try
		{
			String beneficiaryAccountValidatorQuery = "Select 1 from "
					+ TechnicalResourceProvider.TABLE_MASTER_ACCOUNT_TNX
						+ " c where UPPER(c.COUNTERPARTY_NAME) = UPPER(?)";
			con = PoolBrokerService.getConnection();
			StringBuffer query = new StringBuffer();
			query.setLength(0);
			query.append(beneficiaryAccountValidatorQuery);

			query.append(" and tnx_stat_code in (?,?,?) ");
			// .append(BusinessCodes.N004_INCOMPLETE)
			// .append("','")
			// .append(BusinessCodes.N004_UNCONTROLLED)
			// .append("','")
			// .append(BusinessCodes.N004_CHECKER_RETURN)
			// .append("') ");

			if (beneName != null)
			{
				stmt = con.prepareStatement(query.toString());
				int index = 1;
				stmt.setString(index++, beneName);
				stmt.setString(index++, BusinessCodes.N004_INCOMPLETE);
				stmt.setString(index++, BusinessCodes.N004_UNCONTROLLED);
				stmt.setString(index++, BusinessCodes.N004_CHECKER_RETURN);
				rset = stmt.executeQuery();

				if (rset.next())
				{
					return true;
				}

			}

		}
		catch (Exception e)
		{
			throw e;
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
		return false;
	}

	public static boolean checkBeneficiaryDupNmTxn(String beneName, String accountId) throws Exception
	{
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		try
		{
			String beneficiaryAccountValidatorQuery = "Select c.ACCOUNT_ID from "
					+ TechnicalResourceProvider.TABLE_MASTER_ACCOUNT_TNX
						+ " c where UPPER(c.COUNTERPARTY_NAME) = UPPER(?)";
			con = PoolBrokerService.getConnection();
			StringBuffer query = new StringBuffer();
			query.setLength(0);
			query.append(beneficiaryAccountValidatorQuery);
			query.append(" and tnx_stat_code in (?,?,?) ");

			if (beneName != null)
			{
				stmt = con.prepareStatement(query.toString());
				int index = 1;
				stmt.setString(index++, beneName);
				stmt.setString(index++, BusinessCodes.N004_INCOMPLETE);
				stmt.setString(index++, BusinessCodes.N004_UNCONTROLLED);
				stmt.setString(index++, BusinessCodes.N004_CHECKER_RETURN);
				rset = stmt.executeQuery();

				if (rset.next())
				{
					if (!rset.getString(1).equals(accountId))
					{
						return true;
					}
				}

			}

		}
		catch (Exception e)
		{
			throw e;
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
		return false;
	}
	public static ArrayList<String> getAvailableUserIdsFromCompanyID(String compID)
	{
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		ArrayList<String> userIDarr = new ArrayList<String>();
		try
		{
			con = PoolBrokerService.getConnection();
			pstmt = con.prepareStatement(SQL_GET_AVAILABLE_USER_IDS);
			pstmt.setString(1, compID);
			pstmt.setString(2, BusinessCodes.N020_DELETED);
			rs = pstmt.executeQuery();

			while (rs.next())
			{
				userIDarr.add(rs.getString(1));
			}

			pstmt.close();
			pstmt = null;
		}
		catch (Exception e)
		{
			LOG.error( "User ID unavailable", e);
		}
		finally
		{
			Utils.closeResources(con, pstmt, rs);
		}
		return userIDarr;

	}

	public static boolean validateEmailCount(String email_1)
	{

		if (email_1 == null)
		{
			return true;
		}

		String[] listOfEmails = email_1.split(";");
		int count = 0;
		for (int i = 0; i <= listOfEmails.length - 1; i++)
		{
			if (listOfEmails[i] != null
					&& listOfEmails[i].indexOf('@') != -1
						&& count < 10
						&& email_1.length() <= 500)
			{
				count++;
			}
		}
		if (count > 10)
		{
			return false;
		}
		else
		{
			return true;
		}
	}

	public static NodeSet getReportDesignerSubProductCodeXML(RunData data, String language)
			throws SAXException, IOException, ParserConfigurationException
	{
		StringBuilder builder = new StringBuilder("<product_sub_product_list>");
		for (Iterator iterator = ProductFactory.getAvailableProductsIterator(); iterator.hasNext();)
		{
			String productCode = (String) iterator.next();
			builder.append("<sub_product_codes product=\"").append(productCode).append("\">");
			if (GTPSecurityCheck.hasCompanyProductPermission(data, productCode))
			{
				List<String> subProductList = ProductFactory.getSubProductCode(productCode);
				for (String subProduct : subProductList)
				{
					String subProductPermission = GTPSecurityCheck.getSubProductPermission(
							productCode,
								subProduct,
								GTPSecurity.isCustomer(data));
					if (GTPSecurityCheck.hasPermission(data, subProductPermission))
					{
						builder.append("<value>").append(subProduct).append("</value>");
					}
				}
			}
			builder.append("</sub_product_codes>");
		}
		builder.append("</product_sub_product_list>");
		Document doc = XMLUtils.getDocumentBuilderFactory()
				.newDocumentBuilder()
				.parse(new InputSource(new StringReader(builder.toString())));
		Node nod = doc.getDocumentElement();
		NodeSet node = new NodeSet(nod);

		return node;
	}

	public static NodeSet getReportDesignerTDtypeListXML(RunData data, String language)
			throws SAXException, IOException, ParserConfigurationException
	{
		StringBuilder builder = new StringBuilder("<td_type_list>");
		GTPUser user = (GTPUser) data.getUser();
		try
		{
			String bankAbbvName = null;
			GTPCompany company = GTPSecurity.getCompany(user.getCompany_abbv_name());
			if (GTPSecurity.isBank(company))
			{
				bankAbbvName = company.getAbbv_name();
			}
			else if (GTPSecurity.isCustomer(company))
			{
				bankAbbvName = Utils.getBankAbbvName(data);
			}

			ParameterKey paramKeys = new ParameterKey();
			paramKeys.setParm_id(Parameters.DEPOSIT_TYPE);
			paramKeys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
			paramKeys.setCompany_id(ParameterKey.KEY_WILDCARD);
			paramKeys.addKey(ParameterKey.PARAMETER_KEY_1, bankAbbvName);
			List<ParameterData> paramDataList = ParameterData.retrieveBestMatchParameterSet(paramKeys);
			List<String> depositTypeList = new ArrayList<String>();

			for (ParameterData parameterData : paramDataList)
			{
				String depositType = parameterData.getData(ParameterData.PARAMETER_DATA_1);

				if ((depositTypeList.isEmpty())
						|| ((!depositTypeList.isEmpty()) && !depositTypeList.contains(depositType)))
				{
					builder.append("<value>").append(depositType).append("</value>");
					depositTypeList.add(depositType);
				}

			}

		}
		catch (Exception e)
		{
			LOG.error("Error whle fetching TD details", e);
		}

		builder.append("</td_type_list>");
		Document doc = XMLUtils.getDocumentBuilderFactory()
				.newDocumentBuilder()
				.parse(new InputSource(new StringReader(builder.toString())));
		Node nod = doc.getDocumentElement();
		NodeSet node = new NodeSet(nod);

		return node;

	}

	public static NodeSet getReportDesignerTDInstructionListXML(RunData data, String language)
			throws SAXException, IOException, ParserConfigurationException
	{
		StringBuilder builder = new StringBuilder("<instruction_list>");
		GTPUser user = (GTPUser) data.getUser();
		try
		{
			String bankAbbvName = null;
			GTPCompany company = GTPSecurity.getCompany(user.getCompany_abbv_name());
			if (GTPSecurity.isBank(company))

			{
				bankAbbvName = company.getAbbv_name();
			}
			else if (GTPSecurity.isCustomer(company))
			{
				bankAbbvName = Utils.getBankAbbvName(data);
			}
			ParameterKey paramKeys = new ParameterKey();
			paramKeys.setParm_id(Parameters.MATURITY_TYPE);
			paramKeys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
			paramKeys.setCompany_id(ParameterKey.KEY_WILDCARD);
			paramKeys.addKey(ParameterKey.PARAMETER_KEY_1, bankAbbvName);
			List<ParameterData> paramDataList = ParameterData.retrieveBestMatchParameterSet(paramKeys);
			List<String> instructionList = new ArrayList<String>();

			for (ParameterData parameterData : paramDataList)
			{
				String instruction = parameterData.getData(ParameterData.PARAMETER_DATA_3);

				if ((instructionList.isEmpty())
						|| ((!instructionList.isEmpty()) && !instructionList.contains(instruction)))
				{
					builder.append("<value>").append(instruction).append("</value>");
					instructionList.add(instruction);
				}
			}

		}
		catch (Exception e)
		{
			LOG.error("Error whle fetching TD details", e);
		}
		builder.append("</instruction_list>");
		Document doc = XMLUtils.getDocumentBuilderFactory()
				.newDocumentBuilder()
				.parse(new InputSource(new StringReader(builder.toString())));
		Node nod = doc.getDocumentElement();
		NodeSet node = new NodeSet(nod);

		return node;
	}

	public static boolean validateRTGSBeneficaryBank(String bicCode, String rtgsIndicator)
	{
		try
		{
			ParameterKey pKey = new ParameterKey();
			pKey.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
			pKey.setParm_id(Parameters.HK_RTGS_BIC_CODE);
			pKey.addKey(ParameterKey.PARAMETER_KEY_1, bicCode);
			List<ParameterData> result;
			result = ParameterData.retrieveBestMatchParameterSet(pKey);
			if (!result.isEmpty())
			{
				String bankCountry = (result.get(0)).getData(ParameterData.PARAMETER_DATA_7);
				if ("HK".equals(bankCountry))
				{
					return true;
				}
				else if (BusinessCodes.N034_YES.equalsIgnoreCase(rtgsIndicator))
				{
					return true;
				}
				else if (BusinessCodes.N047_HK_RTGS
						.equals(DefaultResourceProvider.UPLOAD_DEFAULT_TNX_TYPE))
				{
					return true;
				}
			}

		}
		catch (GTPException e)
		{
			LOG.error("Error getting bic code list for RTGS", e);
		}
		return false;
	}

	public String retrieveSubProductCodeFromTnxId(String tnx_id, String product_code) throws Exception
	{
		Connection connection = null;
		PreparedStatement statement = null;
		ResultSet resultSet = null;
		try
		{
			connection = PoolBrokerService.getConnection();
			StringBuffer query = new StringBuffer();
			query.append("select P.sub_product_code from ")
					.append(ProductFactory.getTransactionTableName(product_code.toUpperCase()))
					.append(" P where P.TNX_ID = ?");

			statement = connection.prepareStatement(query.toString());
			statement.setString(1, tnx_id);

			resultSet = statement.executeQuery();
			String result = null;
			if (resultSet.next())
			{
				result = resultSet.getString(1);
				if (resultSet.next())
				{
					throw new Exception(
							"N30123 - At least two references exist for the tnx_id: " + tnx_id);
				}
			}
			if (result != null)
			{
				LOG.info(
						"sub product code: "
								+ result
									+ " has been retrieved from the tnx id: "
									+ tnx_id);
			}
			resultSet.close();
			return result;
		}
		catch (Exception e)
		{
			LOG.error(e.toString(), e);
			throw e;
		}
		finally
		{
			Utils.closeResources(connection, statement, resultSet);
		}
	}
	
	
	public static List<String> getBoRefIdAndBoTnxId(String ref_id, String tnx_id, String product_code){
		Connection connection = null;
		PreparedStatement statement = null;
		ResultSet resultSet = null;
		String boRefId = "";
		String boTnxId = "";
		List<String> result = new ArrayList<String>();
		try
		{
			StringBuffer query = new StringBuffer();
			connection = PoolBrokerService.getConnection();
			if(StringUtils.isNotBlank(tnx_id)){
				query.append("select bo_ref_id, bo_tnx_id from " + ProductFactory.getTransactionTableName(product_code.toUpperCase()) + " where ref_id = ? and tnx_id = ?");
				statement = connection.prepareStatement(query.toString());
				statement.setString(1, ref_id);
				statement.setString(2, tnx_id);
			}else {
				query.append("select bo_ref_id from " + ProductFactory.getMasterTableName(product_code.toUpperCase()) + " where ref_id = ?");
				statement = connection.prepareStatement(query.toString());
				statement.setString(1, ref_id);
			}

			resultSet = statement.executeQuery();
			if (resultSet.next())
			{
				boRefId = StringUtils.isNotBlank(resultSet.getString(1)) ? resultSet.getString(1) : boRefId;
				boTnxId = StringUtils.isNotBlank(tnx_id) && StringUtils.isNotBlank(resultSet.getString(2)) ? resultSet.getString(2) : boTnxId;
			}
			result.add(boRefId);
			result.add(boTnxId);
			return result;
		}
		catch (Exception e)
		{
			result.add(boRefId);
			result.add(boTnxId);
			return result;
		}
		finally
		{
			Utils.closeResources(connection, statement, resultSet);
		}
	}

	public static List<String> getCurrentUseRole(RunData data, GTPUserTnx approveUserTnx)
	{
		Connection con = null;
		PreparedStatement prest = null;
		ResultSet rset = null;
		String query = null;
		GTPUser user = (GTPUser) data.getUser();

		String loginName = data.getParameters().getString(TechnicalResourceProvider.FEATURE_ID, null);
		List<String> currentRole = new ArrayList<String>();

		try
		{
			String option = data.getParameters().getString(TechnicalResourceProvider.OPTION_CODE);
			String companyName;
			if (BindingCodesResourceProvider.OPTION_BANK_USER_PROFILE_MAINTENANCE_MC.equals(option))
			{
				companyName = data.getParameters().getString(TechnicalResourceProvider.COMPANY, null);
				if (companyName == null)
				{
					throw new GTPException(data, "Save Attached Bank User Account");
				}
			}
			else // Else we are dealing with our own bank
			{
				companyName = user.getCompany();
			}

			con = PoolBrokerService.getConnection();
			query = "select distinct role_description from gtp_company_role where role_id in "
					+ "(select role_id  from GTP_USER_GROUP_ROLE where user_id in "
						+ "(select user_id from GTP_USER where login_id =? and company_abbv_name =?)"
						+ "and role_id not in (select role_id from GTP_ROLE where roletype = '02')) ";
			prest = con.prepareStatement(query);
			// 1
			prest.setString(1, loginName);
			prest.setString(2, companyName);
			rset = prest.executeQuery();
			while (rset.next())
			{
				String bkadd = rset.getString("role_description");
				if (!currentRole.contains(bkadd))
				{
					currentRole.add(bkadd);
				}
			}
		}

		catch (Exception e)
		{
			LOG.error("Error: Audit Action List, Query: " + query, e);
		}
		finally
		{
			Utils.closeResources(con, prest, rset);

		}

		return currentRole;
	}

	public static String getBeneficiaryAccountNRA(RunData data, String accountNumber)
	{

		//GTPUser user = (GTPUser) data.getUser();
		// And we build the list
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		List<Object> bindvalues = new ArrayList<>();
		StringBuilder query = new StringBuilder();
		String beneNRAFlag = null;
		try
		{
			con = PoolBrokerService.getConnection();
			query.append("select a.STRING_VALUE");
			query.append(" from ").append(TechnicalResourceProvider.TABLE_MASTER_ACCOUNT);
			query.append(" account,").append(TechnicalResourceProvider.TABLE_MASTER_OBJECTDATA);
			query.append(" a");
			query.append(" where ");
			query.append(
					"account.account_id = a.element_id and a.NAME = 'bene_nra_flag' and account.ACCOUNT_NO = ?");
			stmt = con.prepareStatement(query.toString());
			bindvalues.add(accountNumber);
			bindValueToPreparedStatement(stmt, bindvalues);
			rset = stmt.executeQuery();
			while (rset.next())
			{
				beneNRAFlag = rset.getString(1);
			}
		}
		catch (Exception e)
		{
			GTPException.log("Error on List of Static Counterparties : ", e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}

		return beneNRAFlag;
	}

	public static String fromUserAccountNRA(RunData data, String accountNumber)
	{

		//GTPUser user = (GTPUser) data.getUser();
		// And we build the list
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		StringBuilder query = new StringBuilder();
		String userAccNRAFlag = null;
		try
		{
			con = PoolBrokerService.getConnection();
			query.append("select a.STRING_VALUE");
			query.append(" from ").append(TechnicalResourceProvider.TABLE_ACCOUNT);
			query.append(" account,").append(TechnicalResourceProvider.TABLE_ACCOUNT_OBJECT_DATA);
			query.append(" a");
			query.append(" where ");
			query.append(
					"account.account_id = a.account_id and a.NAME = 'nra' and trim(account.ACCOUNT_NO) = trim(?)");
			stmt = con.prepareStatement(query.toString());
			List<Object> bindvalues = new ArrayList<>();
			bindvalues.add(accountNumber);
			bindValueToPreparedStatement(stmt, bindvalues);
			rset = stmt.executeQuery();
			while (rset.next())
			{
				userAccNRAFlag = rset.getString(1);
			}
		}
		catch (Exception e)
		{
			GTPException.log("Error on List of Static Counterparties : ", e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
		return userAccNRAFlag;
	}

	public String retrievePaymentNarrativeFromTnxId(String tnx_id) throws Exception
	{
		Connection connection = null;
		PreparedStatement statement = null;
		ResultSet resultSet = null;
		try
		{
			connection = PoolBrokerService.getConnection();
			StringBuilder query = new StringBuilder();
			query.append("select P.Text from GTP_PRODUCT_NARRATIVE_TNX P ")
					.append(" where P.TYPE_CODE = 12 and P.TNX_ID = ?");

			statement = connection.prepareStatement(query.toString());
			statement.setString(1, tnx_id);

			resultSet = statement.executeQuery();
			String result = null;
			while (resultSet.next())
			{
				result = resultSet.getString(1);
				if (resultSet.next())
				{
					Utils.closeResources(connection, statement, resultSet);
					throw new Exception("N30123 - At least two records exist for the tnx_id: " + tnx_id);
				}
			}
			if (result != null)
			{
				LOG.debug(
						"payment narrative: "
								+ result
									+ " has been retrieved from the tnx id: "
									+ tnx_id);
			}
			resultSet.close();
			return result;
		}
		catch (Exception e)
		{
			LOG.error(e.toString(), e);
			throw e;
		}
		finally
		{
			Utils.closeResources(connection, statement, resultSet);
		}
	}

	public static boolean isBeneficiaryExist(String language, String accountNumber, String companyId,
			String accountId) {
		    int company_id = !StringUtils.isEmpty(companyId)? Integer.parseInt(companyId) : 0;
			return isBeneficiaryExist(language, accountNumber, company_id,accountId);
	}


	public static boolean isBeneficiaryExist(String language, String accountNumber, int companyId,
			String accountId)
	{

		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		try
		{
			con = PoolBrokerService.getConnection();
			String beneficiaryNameValidatorQuery = "Select 1 from "
					+ TechnicalResourceProvider.TABLE_MASTER_ACCOUNT
						+ " c where c.COMPANY_ID = ? and c.ACCOUNT_NO = ?";
			StringBuilder query = new StringBuilder();
			query.append(beneficiaryNameValidatorQuery);
			if (!StringUtils.isEmpty(accountId))
			{
				query.append(" and c.ACCOUNT_ID <> ? ");
				stmt = con.prepareStatement(query.toString());
				stmt.setInt(1, companyId);
				stmt.setString(2, accountNumber);
				stmt.setString(3, accountId);
			}
			else
			{
				stmt = con.prepareStatement(query.toString());
				stmt.setInt(1, companyId);
				stmt.setString(2, accountNumber);
			}
			rset = stmt.executeQuery();
			if (rset.next())
			{
				return true;
			}
			// Check in Tnx Table

		}
		catch (SQLException e)
		{
			LOG.error(e.getMessage(), e);
		}
		catch (Exception e)
		{
			LOG.error(e.getMessage(), e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
		return false;
	}

	public static String intermediaryBankCountryCodeValidation(String bankAbbvname,
			String creditCurrency, String countryCode, String companyId)
	{

		String mandatoryIndicator = null;
		String issuingBank = bankAbbvname;
		String userCurrency = creditCurrency;
		int count = 0;
		try
		{

			if (!ParameterData
					.checkParameterExistance(Parameters.INTERMEDIARY_DETAIL_VALIDATION_EXCLUDED_CCY))
			{
				mandatoryIndicator = "N";
				return mandatoryIndicator;
			}
			ParameterKey pKeyReport = new ParameterKey();
			pKeyReport.setCompany_id(companyId);
			pKeyReport.setParm_id(Parameters.INTERMEDIARY_DETAIL_VALIDATION_EXCLUDED_CCY);// "P516"
			pKeyReport.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
			pKeyReport.addKey(ParameterKey.PARAMETER_KEY_1, issuingBank);
			pKeyReport.addKey(ParameterKey.PARAMETER_KEY_2, userCurrency);

			List paramKeys = ParameterData.retrieveBestMatchParameterSetFromCache(pKeyReport);

			// If the currency is defined on the users branch, then the intermediary
			// mandatory check will be skipped

			Iterator iterator = paramKeys.iterator();
			while (iterator.hasNext())
			{
				mandatoryIndicator = "N";
				count++;
				break;
			}
			// check if country code is defined in P515
			if (!"N".equalsIgnoreCase(mandatoryIndicator))
			{
				LargeParameterData lData = null;
				LargeParameterKey lKey = new LargeParameterKey();
				lKey.setParm_id(Parameters.VALID_COUNTRY_TRANSACTION_CURRENCY);
				lKey.setCompany_id(companyId);
				lKey.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
				lKey.addKey(LargeParameterKey.PARAMETER_KEY_1, issuingBank);
				lKey.addKey(LargeParameterKey.PARAMETER_KEY_2, userCurrency);
				lData = LargeParameterData.retrieveBestMatchLargeParameterData(lKey);

				if (lData.getData().size() != 0)
				{
					for (Iterator<Map<String, String>> iter = lData.getData().iterator(); iter
							.hasNext();)
					{
						Map<String, String> largeData = iter.next();
						String couCode = largeData.get(LargeParameterData.PARAMETER_DATA_1);
						if (countryCode.equalsIgnoreCase(couCode))
						{
							mandatoryIndicator = "N";
							count++;
							break;
						}
					}
				}
			}
			// check if the pair exists in GTP_MASTER_CURRENCY
			if (count == 0
					&& !CurrencyUtils.validateMasterCurrencyCountryCode(countryCode, userCurrency))
			{
				mandatoryIndicator = "Y";
			}
		}
		catch (Exception e)
		{
			LOG.error(e.getMessage(), e);
		}
		return mandatoryIndicator;

	}

	public static String remittanceDescription(String bankAbbvname, String debitCurrency,
			String companyId) throws GTPException
	{

		String bankName = bankAbbvname;
		String mandatoryIndicator = "";

		ParameterKey key = new ParameterKey();
		key.setCompany_id(companyId);
		key.setParm_id(Parameters.REMITTANCE_REASON_PARM_ID);
		key.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
		key.addKey(ParameterKey.PARAMETER_KEY_1, bankName);
		key.addKey(ParameterKey.PARAMETER_KEY_2, debitCurrency);

		for (Iterator paramKeys = ParameterData.retrieveBestMatchParameterSetFromCache(key)
				.iterator(); paramKeys.hasNext();)
		{
			ParameterData param = (ParameterData) paramKeys.next();
			mandatoryIndicator = param.getData(ParameterData.PARAMETER_DATA_1);
		}
		return mandatoryIndicator;

	}

	public static String validCountryCode(String bankAbbvname, String creditCurrency, String countryCode,
			String companyId) throws GTPException
	{

		String issuingBank = bankAbbvname;
		String userCurrency = creditCurrency;
		String mandatoryIndicator = null;
		int count = 0;
		try
		{

			if (!ParameterData.checkParameterExistance(Parameters.INTERMEDIARY_BANK_DETAILS))
			{
				mandatoryIndicator = "N";
				return mandatoryIndicator;

			}
			ParameterKey pKeyReport = new ParameterKey();
			pKeyReport.setCompany_id(companyId);
			pKeyReport.setParm_id(Parameters.INTERMEDIARY_BANK_DETAILS);// "P514"
			pKeyReport.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
			pKeyReport.addKey(ParameterKey.PARAMETER_KEY_1, issuingBank);
			pKeyReport.addKey(ParameterKey.PARAMETER_KEY_2, userCurrency);

			List paramKeys = ParameterData.retrieveBestMatchParameterSetFromCache(pKeyReport);
			Iterator iterator = paramKeys.iterator();

			while (iterator.hasNext())
			{
				mandatoryIndicator = "N";
				count++;
				break;
			}
			// check if country code is defined in P515
			if (!"N".equalsIgnoreCase(mandatoryIndicator))
			{
				LargeParameterData lData = null;
				LargeParameterKey lKey = new LargeParameterKey();
				lKey.setParm_id(Parameters.VALID_COUNTRY_TRANSACTION_CURRENCY);
				lKey.setCompany_id(companyId);
				lKey.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
				lKey.addKey(LargeParameterKey.PARAMETER_KEY_1, issuingBank);
				lKey.addKey(LargeParameterKey.PARAMETER_KEY_2, userCurrency);
				lData = LargeParameterData.retrieveBestMatchLargeParameterData(lKey);

				if (lData.getData().size() != 0)
				{
					for (Iterator<Map<String, String>> iter = lData.getData().iterator(); iter
							.hasNext();)
					{
						Map<String, String> largeData = iter.next();
						String couCode = largeData.get(LargeParameterData.PARAMETER_DATA_1);
						if (countryCode.equalsIgnoreCase(couCode))
						{

							mandatoryIndicator = "N";
							count++;
							break;
						}
					}
				}
			}

			// check if the pair exists in GTP_MASTER_CURRENCY
			if (count == 0
					&& !CurrencyUtils.validateMasterCurrencyCountryCode(countryCode, userCurrency))
			{
				mandatoryIndicator = "Y";
			}
		}
		catch (Exception e)
		{
			LOG.error(e.getMessage(), e);
		}

		return mandatoryIndicator;

	}

	public static boolean allowedCurrencyMT103(String bankAbbvname, String productCode,
			String paymentType, String currency) throws GTPException
	{

		boolean doFilterCurrencies = CurrencyUtils.filterCurrenciesByProductType;
		boolean isProductEnabled = false;
		Set<String> productCurrencies = new HashSet<String>();
		if (doFilterCurrencies)
		{
			Map productCcyConfig = CurrencyUtils
					.retrieveCurrencies(BusinessCodes.N001_FT, paymentType, bankAbbvname);

			isProductEnabled = BusinessCodes.N034_YES
					.equals(productCcyConfig.get(CurrencyUtils.PRODUCT_CURRENCY_ENABLED));
			productCurrencies = (Set<String>) productCcyConfig
					.get(CurrencyUtils.PRODUCT_CURRENCIES_LIST);

		}

		if (!(doFilterCurrencies && isProductEnabled)
				|| (doFilterCurrencies && isProductEnabled && (productCurrencies.contains(currency))))
		{
			return true;
		}

		return false;

	}

	public static String intTptMt103transactionRemarks(String bankAbbvname, String paymentType,
			String debitCurrency, String creditCurrency, String companyId) throws GTPException
	{
		String mandatoryIndicator = null;
		ParameterKey pKeyReport = new ParameterKey();
		pKeyReport.setCompany_id(companyId);
		pKeyReport.setParm_id(Parameters.TNX_REMARK_PAY_NARRATIVE_MANDATORY);
		pKeyReport.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
		pKeyReport.addKey(ParameterKey.PARAMETER_KEY_1, bankAbbvname);
		pKeyReport.addKey(ParameterKey.PARAMETER_KEY_2, paymentType);
		pKeyReport.addKey(ParameterKey.PARAMETER_KEY_3, debitCurrency);
		pKeyReport.addKey(ParameterKey.PARAMETER_KEY_4, creditCurrency);

		List paramKeys = ParameterData.retrieveBestMatchParameterSetFromCache(pKeyReport);
		Iterator iterator = paramKeys.iterator();
		if (iterator.hasNext())
		{
			ParameterData param = (ParameterData) iterator.next();
			mandatoryIndicator = (String) param.getData().get(ParameterData.PARAMETER_DATA_1);
		}
		if (mandatoryIndicator == null
				|| mandatoryIndicator.equalsIgnoreCase("N")
					|| "".equals(mandatoryIndicator))
		{
			mandatoryIndicator = "N";
		}
		return mandatoryIndicator;
	}

	/**
	 * Retrieves the Bookmarks from DB for a user.<br>
	 *
	 * @param user user whose bookmarks are retrieved
	 * @return bookmarks for the given user
	 */
	public static LargeParameterData retrieveBookmarksParamData(GTPUser user) throws GTPException
	{
		LargeParameterKey keys = new LargeParameterKey();
		keys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
		keys.setParm_id(Parameters.BOOKMARKS);
		keys.setCompany_id(user.getCompanyId());
		keys.addKey(LargeParameterKey.PARAMETER_KEY_1, String.valueOf(user.getId()));
		keys.addKey(LargeParameterKey.PARAMETER_KEY_2, "*");
		keys.addKey(LargeParameterKey.PARAMETER_KEY_3, "*");
		keys.addKey(LargeParameterKey.PARAMETER_KEY_4, "*");
		keys.addKey(LargeParameterKey.PARAMETER_KEY_5, "*");
		keys.addKey(LargeParameterKey.PARAMETER_KEY_6, "*");
		keys.addKey(LargeParameterKey.PARAMETER_KEY_7, "*");
		keys.addKey(LargeParameterKey.PARAMETER_KEY_8, "*");
		keys.addKey(LargeParameterKey.PARAMETER_KEY_9, "*");
		keys.addKey(LargeParameterKey.PARAMETER_KEY_10, "*");
		LargeParameterData bookmark = new LargeParameterData();
		bookmark.retrieveBestMatchFrom(keys);

		return bookmark;
	}

	/*
	 * This method removes root <amendments> tag and merges the two text element; post that it appends <amendments> back : for successive amendments
	 * For Issuance : simple append
	 */
	public static String appendNewAmendment(String existingText, String newText, int newAmdNo)
			throws GTPException
	{
		String finalNarrativeText = null;

		if (existingText == null || newText == null)
		{
			LOG.debug("Invaid Operation.exsiting or new text is null.Returning");
			return existingText;
		}

		if (existingText.contains("</issuance>") && newText.contains("</issuance>"))
		{
			LOG.debug(
					"Invaid Operation.Issuance text already exist and trying to add again issuing data.");
			return existingText;
		}
		if (existingText.endsWith("</issuance>"))
		{ // if issuance then simply append amendments
			StringBuffer newNarrativeText = new StringBuffer();
			newNarrativeText.append(newText);
			if (newText.contains("<sequence>") && newText.contains("</sequence>"))
			{
				String amdNo = StringUtils.substringBetween("<sequence>", "</sequence>");
				String amdNumberString = StringUtils.substringAfter(newText, "<sequence>");
				if (amdNumberString.startsWith("<"))
				{
					if (StringUtils.isEmpty(amdNo))
					{
						newNarrativeText.insert(33, newAmdNo);
					}
				}
			}
			finalNarrativeText = existingText.concat(newNarrativeText.toString());
		}
		else if (existingText.endsWith("</amendments>"))
		{ // if amendments then append as last element

			StringBuffer existingBuffer = new StringBuffer();
			existingBuffer.append(existingText.replace("</amendments>", ""));

			StringBuffer newBuffer = new StringBuffer();
			newBuffer.append(newText.replace("<amendments>", ""));
			if (newBuffer.toString().contains("<sequence>")
					&& newBuffer.toString().contains("</sequence>"))
			{
				String amdNo = StringUtils.substringBetween("<sequence>", "</sequence>");
				String amdNumberString = StringUtils.substringAfter(newBuffer.toString(), "<sequence>");
				if (amdNumberString.startsWith("<"))
				{
					if (StringUtils.isEmpty(amdNo))
					{
						newBuffer.insert(21, newAmdNo);
					}
				}
			}

			existingBuffer.append(newBuffer);

			finalNarrativeText = existingBuffer.toString();
		}
		else
		{
			LOG.debug("Existing text end neither with issuance or amendments");
		}
		return finalNarrativeText;
	}
	
	public static String getCurrentDateTimeFormat() throws Exception
	{
		// converting the current date to yyyy-MM-dd HH:mm:ss.SSS format
		return LocalDateTime.now()
			       .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS"));
	}
	

	public static String getLastController(String referenceId, String tnXID) throws GTPException
	{

		Connection con = null;
		PreparedStatement preparedStmt = null;
		ResultSet rset = null;

		String last_name = "";
		String first_name = "";

		try
		{
			// get a connection to the db
			con = PoolBrokerService.getConnection();

			String query = "SELECT "
					+ "b.last_name,b.first_name "
						+ "FROM "
						+ TechnicalResourceProvider.TABLE_PRODUCT_JURISDICTION_TNX
						+ " a LEFT OUTER JOIN "
						+ TechnicalResourceProvider.TABLE_USER
						+ " b ON a.user_id = b.user_id "
						+ "WHERE ref_id   = ? and tnx_id   = ? and a.status ='N'  and "
						+ "a.validation_dttm IN  (SELECT MAX(validation_dttm)   "
						+ "FROM gtp_product_jurisdiction_tnx  "
						+ " WHERE"
						+ " ref_id =? and tnx_id =? and status ='N') ";

			// execute the query
			preparedStmt = con.prepareStatement(query);

			preparedStmt.setString(1, referenceId);
			preparedStmt.setString(2, tnXID);
			preparedStmt.setString(3, referenceId);
			preparedStmt.setString(4, tnXID);
			rset = preparedStmt.executeQuery();

			while (rset.next())
			{
				last_name = rset.getString(1);
				first_name = rset.getString(2);
			}
			rset.close();
		}
		catch (Exception e)
		{
			throw new GTPException(null, GET_LAST_CONTROLLER, e);
		}
		finally
		{
			Utils.closeResources(con, preparedStmt, rset);
		}
		if (StringUtils.isNotBlank(first_name) || StringUtils.isNotBlank(last_name)) {
        	return  Utils.getFirstNameLastName(first_name, last_name, true);
        }
        else {
        	return "-";
        }
	}
	
	public static String getInputUser(String referenceId, String tnXID) throws GTPException
	{

		Connection con = null;
		PreparedStatement preparedStmt = null;
		ResultSet rset = null;

		String last_name = "";
		String first_name = "";
		String productCode = referenceId.substring(0, 2);
		String productTableName = ProductFactory.getTransactionTableName(productCode);

		try
		{
			// get a connection to the db
			con = PoolBrokerService.getConnection();

			String query = "SELECT "
					+ "b.last_name,b.first_name "
						+ "FROM "
						+ productTableName
						+ " a LEFT OUTER JOIN "
						+ TechnicalResourceProvider.TABLE_USER
						+ " b ON a.inp_user_id = b.user_id "
						+ "WHERE a.ref_id   = ? and a.tnx_id   = ? ";
			// execute the query
			preparedStmt = con.prepareStatement(query);

			preparedStmt.setString(1, referenceId);
			preparedStmt.setString(2, tnXID);
			rset = preparedStmt.executeQuery();

			while (rset.next())
			{
				last_name = rset.getString(1);
				first_name = rset.getString(2);
			}
			rset.close();
		}
		catch (Exception e)
		{
			throw new GTPException(null, GET_LAST_CONTROLLER, e);
		}
		finally
		{
			Utils.closeResources(con, preparedStmt, rset);
		}
        if (StringUtils.isNotBlank(first_name) || StringUtils.isNotBlank(last_name)) {
        	return Utils.getFirstNameLastName(first_name, last_name, true);
        }
        else {
        	return "-";
        }
	}	
	
	
	
	public static String getAccountsCount(String accountID, String statementID, RunData data) throws GTPException, ParseException {
		Connection con = null;
		PreparedStatement preparedStmt = null;
		ResultSet rset = null;
		String count = "0";
		String fromDate = data.getParameters().get(POST_DATE);
		String formattedFromDate = StringUtils.isNotBlank(fromDate) ? getDateFormatYYYYMMDD(fromDate) : "";
		String toDate = data.getParameters().get(POST_DATE2);
		String formattedToDate = StringUtils.isNotBlank(toDate) ? getDateFormatYYYYMMDD(toDate) : "";
		int userID = data.getUser().getId();
		try
		{
			// get a connection to the db
			con = PoolBrokerService.getConnection();
			preparedStmt = con.prepareStatement(GET_MOST_ACTIVE_ACCOUNTS);
			preparedStmt.setInt(1, userID);
			preparedStmt.setString(2, accountID);
			preparedStmt.setString(3, statementID);
			preparedStmt.setString(4, formattedFromDate);
			preparedStmt.setString(5, formattedToDate);
			rset = preparedStmt.executeQuery();
			while (rset.next())
			{
				count = rset.getString(1);
			}
			rset.close();
						    
		}
		catch (Exception e)
		{
			throw new GTPException(null, GET_LAST_CONTROLLER, e);
		}
		finally
		{
			Utils.closeResources(con, preparedStmt, rset);
		}
		return count;
		
	}
	

	public static boolean isCashUnificationEnabled(String productCode, String subProductCode)
	{
		if (BusinessCodes.N001_FT.equals(productCode) || BusinessCodes.N001_BK.equals(productCode))
		{
			if (BusinessCodes.N047_BANKB.equals(subProductCode)
					|| BusinessCodes.N047_IN_BULK_FINANCING.equals(subProductCode)
						|| BusinessCodes.N047_IP_BULK_FINANCING.equals(subProductCode)
						|| BusinessCodes.N047_IP_BULK_REPAYMENT.equals(subProductCode)
						|| BusinessCodes.N047_IN_BULK_REPAYMENT.equals(subProductCode)
						|| BusinessCodes.N047_BK_LOAN_REPRICING.equals(subProductCode))
			{
				return true;
			}
		}
		return false;
	}

	/**
	 * returns the result value.
	 *
	 * @param result
	 * @return
	 */
	public static String getAuditResult(String resVal)
	{
		String result = null;
		switch (resVal)
		{
			case "SUCCESSFUL":
				result = BusinessCodes.N019_ACKNOWLEGMENT;
				break;
			case "FAILURE":
				result = BusinessCodes.N019_TECHNICAL_ERROR;
				break;
			case "SIGNAUTHORIZATION":
				result = BusinessCodes.N019_SIGN_AUTHORISATION;
				break;
			case "AWAITINGBANKCONFIRMATION":
				result = BusinessCodes.N019_AWAITING_BANK_CONFIRMATION;
				break;
			case "CONTEXTFAILURE":
				result = BusinessCodes.N019_CONTEXT_FAILURE;
				break;
			case "SIGNFAILURE":
				result = BusinessCodes.N019_SIGN_FAILURE;
				break;
			case "MIXEDSIGNAUTHORIZATION":
				result = BusinessCodes.N019_MIXED_SIGN_AUTHORISATION;
				break;
			case "JURISDICTIONFAILURE":
				result = BusinessCodes.N019_JURISDICTION_FAILURE;
				break;
			case "PENDING":
				result = BusinessCodes.N019_PENDING;
				break;
			case "SIGNUNAUTHENTICATED":
				result = BusinessCodes.N019_SIGN_UNAUTHENTICATED;
				break;
			case "REAUTHENTICATIONFAILURE":
				result = BusinessCodes.N019_REAUTHENTICATION_FAILURE;
				break;
			case "REAUTHENTICATIONSUCCESS":
				result = BusinessCodes.N019_REAUTHENTICATION_SUCCESS;
				break;
			case "BUSINESSVALIDATIONERROR":
				result = BusinessCodes.N019_BUSINESS_VALIDATION_ERROR;
				break;
			case "BUSINESSERROR":
				result = BusinessCodes.N019_BUSINESS_ERROR;
				break;
			case "INVALIDOLDPASSWORD":
				result = BusinessCodes.N019_INVALID_OLD_PASSWORD;
				break;
			default:
				result = "";
				break;
		}
		return result;
	}

	/**
	 * The Method to navigate to new Angular Screens and Pop Ups.
	 *
	 * @return org.apache.ecs.ElementContainer
	 * @param data org.apache.turbine.util.RunData
	 */
	public static ElementContainer navigate(RunData data)
	{
		String buildNum = Version.getBuildNumber();
		String styles = null;
		String vendorjs = null;
		String runtimejs = data.getContextPath() + "/content/TRADEUI/runtime.js?" + buildNum;
		String polyfillsjs = data.getContextPath() + "/content/TRADEUI/polyfills.js?" + buildNum;
		String productCode = data.getParameters().getString(TechnicalResourceProvider.PRODUCT_CODE);
		boolean isBankUser = GTPSecurity.isBank(data) ? true : false;

		if (DefaultResourceProvider.ANGULAR_PROD_MODE)
		{
			styles = data.getContextPath() + "/content/TRADEUI/styles.css?" + buildNum;
		}
		else
		{
			vendorjs = data.getContextPath() + "/content/TRADEUI/vendor.js?" + buildNum;
			//styles = data.getContextPath() + "/content/TRADEUI/styles.js?" + buildNum;
			styles = data.getContextPath() + "/content/TRADEUI/styles.css?" + buildNum;
		}

		String mainjs = data.getContextPath() + "/content/TRADEUI/main.js?" + buildNum;
		String scriptsjs = data.getContextPath() + "/content/TRADEUI/scripts.js?" + buildNum;
		String language = ((GTPUser) data.getUser()).getLanguage();
		String strHtml = "<head> <meta charset=\"utf-8\">"
					+ "<base href=''/>"	
					+ "<link rel=\"stylesheet\" href="
					+ data.getContextPath()
					+ "/content/TRADEUI/assets/primeicons.css?"
					+ buildNum
					+ ">"
					+ "<link rel=\"stylesheet\" href=" + styles + buildNum + ">" 
					+ "<link rel=\"stylesheet\" href=\"https://use.fontawesome.com/releases/v5.8.1/css/all.css\""
					+ "integrity=\"sha384-50oBUHEmvpQ+1lW4y57PTFmhCaXp0ML5d60M1M7uH2+nqUivzIebhndOJK28anvf\""
					+ "crossorigin=\"anonymous\">"
					+ "<link href=\"https://fonts.googleapis.com/icon?family=Material+Icons\" rel=\"stylesheet\">"
					+ "<script>var CONTEXT_PATH="
					+ "'"
					+ data.getContextPath()
					+ "'"
					+ ";var ACTION_CODE="
					+ "'"
					+ data.getAction()
					+ "'"
					+ ";var SERVLET_NAME="
					+ "'"
					+ EngineContext.getServletPath()
					+ "'"
					+ ";var RESTPORTAL_NAME="
					+ "'/"
					+ JetspeedResources.getString(JetspeedResources.RESTPORTAL_NAME, "restportal")
					+ "'"
					+ ";var PRODUCT_CODE="
					+ "'"
					+ productCode
					+ "'"
					+ ";var USER_LANGUAGE="
					+ "'"
					+ language
					+ "'"
					+ ";var BANK_USER="
					+ "'"
					+ isBankUser
					+ "'"
					+ ";</script>"
					+ "</head>";

		String scriptSrc = "<script type=\"text/javascript\" src=";
		strHtml = strHtml
				+ " <body><fcc-common-app></fcc-common-app> "
					+ "<script src="
					+ scriptsjs
					+ "></script>"
					+ scriptSrc
					+ runtimejs
					+ "></script>"
					+ scriptSrc
					+ polyfillsjs
					+ "></script>"
					+ (!DefaultResourceProvider.ANGULAR_PROD_MODE
							? scriptSrc + vendorjs + "></script>"
							: "")
					+ scriptSrc
					+ mainjs
					+ "></script>"
					+ "</body> "
					+ "</html>";

		Div retDiv = new Div(strHtml);
		return new ElementContainer(retDiv);
	}

	public static boolean getAmendable(String se_ref_id)
	{
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		try
		{
			con = PoolBrokerService.getConnection();
			String amendableQuery = "select STRING_VALUE from "
					+ TechnicalResourceProvider.TABLE_OBJECTDATA_TNX
						+ " where REF_ID = ? and name='amendable'";
			StringBuilder query = new StringBuilder();
			query.append(amendableQuery);
			if (!StringUtils.isEmpty(se_ref_id))
			{
				stmt = con.prepareStatement(query.toString());
				stmt.setString(1, se_ref_id);
				rset = stmt.executeQuery();
				if (rset.next())
				{
					String isNo = rset.getString(1);
					if (BusinessCodes.N034_NO.equals(isNo))
					{
						return false;
					}
				}

				rset.close();
				rset = null;
				stmt.close();
				// prevent closing twice
				stmt = null;
			}

			else
			{
				return true; // When ref_id is not there the button should be displayed
			}
		}
		catch (Exception exc)
		{
			LOG.error("Error in retreiving the data", exc);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);

		}
		return true;

	}

	// THis is when the input is FT reference
	public static boolean getAmendableFromRefId(String ft_ref_id)
	{
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		try
		{
			con = PoolBrokerService.getConnection();

			StringBuilder query = new StringBuilder();
			query.append(SQL_SE_TNX_WITH_FT_TNX);
			if (!StringUtils.isEmpty(ft_ref_id))
			{
				stmt = con.prepareStatement(query.toString());
				stmt.setString(1, ft_ref_id);
				rset = stmt.executeQuery();
				if (rset.next())
				{
					String isNo = rset.getString(1);
					if (BusinessCodes.N034_NO.equals(isNo))
					{
						return false;
					}
				}

				rset.close();
				rset = null;
				stmt.close();
				// prevent closing twice
				stmt = null;
			}

			else
			{
				return true; // When ref_id is not there the button should be displayed
			}
		}
		catch (Exception exc)
		{
			LOG.error("Error in retreiving the data", exc);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);

		}
		return true;

	}

	public static String getFormattedAmount(BigDecimal amount, String currency)
	{
		Double amt = amount.doubleValue();
		String formattedAmount = null;

		if (DefaultResourceProvider.CURRENCY_DECIMALPLACES_THREE.contains(currency))
		{
			formattedAmount = String.format("%,.3f", amt);
		}
		else if (DefaultResourceProvider.CURRENCY_DECIMALPLACES_ZERO.contains(currency))
		{
			formattedAmount = String.format("%,.0f", amt);
		}
		else
		{
			formattedAmount = String.format("%,.2f", amt);
		}
		return formattedAmount;
	}

	public static String getCustomerBanks(String customer_abbv_name)
	{
		String aBank = "";
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		try
		{
			con = PoolBrokerService.getConnection();
			stmt = con.prepareStatement(SQL_SELECT_DISTINCT_CUSTOMER_BANKS_BY_COMPANY_ABBV_NAME);
			stmt.setString(1, customer_abbv_name);
			rset = stmt.executeQuery();
			while (rset.next())
			{
				aBank = rset.getString(1);
				return aBank;
			}
		}
		catch (SQLException sqlE)
		{
			LOG.error("Error occured while executing the query: ", sqlE);
		}
		catch (Exception e)
		{
			LOG.error("Unable to Get Entity and Customer associated Banks", e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
		return aBank;
	}

	public static boolean checkMergeDeMergeForFT(String ft_ref_id)
	{
		String entity = getEntityFromFundTransfer(ft_ref_id);
		boolean mergeordemerge = false;
		if (entity != null && !entity.isEmpty())
		{

			mergeordemerge = getMergeDemergeFromEntity(entity);
			return mergeordemerge;

		}
		else
		{
			mergeordemerge = getMergeDemergeFromCompanyForFT(ft_ref_id);
			return mergeordemerge;

		}

	}

	public static boolean checkMergeDeMergeForSE(String se_ref_id)
	{
		String entity = getEntityFromSecureEmail(se_ref_id);
		boolean mergeordemerge = false;
		if (entity != null && !entity.isEmpty())
		{

			mergeordemerge = getMergeDemergeFromEntity(entity);
			return mergeordemerge;

		}
		else
		{
			mergeordemerge = getMergeDemergeFromCompanyForSE(se_ref_id);
			return mergeordemerge;

		}

	}

	public static boolean getMergeDemergeFromCompanyForFT(String ft_ref_id)
	{
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		String mergeordemerge = "";
		try
		{
			con = PoolBrokerService.getConnection();

			StringBuilder query = new StringBuilder();
			query.append(SQL_FT_TNX_COMPANY_MERGE_DEMERGE);
			if (!StringUtils.isEmpty(ft_ref_id))
			{
				stmt = con.prepareStatement(query.toString());
				stmt.setString(1, ft_ref_id);
				rset = stmt.executeQuery();
				if (rset.next())
				{
					mergeordemerge = rset.getString(1);
					if (BusinessCodes.N034_NO.equals(mergeordemerge))
					{
						return false;
					}

				}

				rset.close();
				rset = null;
				stmt.close();
				// prevent closing twice
				stmt = null;
			}

		}
		catch (Exception exc)
		{
			LOG.error("Error in retreiving the data", exc);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);

		}

		return true;
	}

	public static boolean getMergeDemergeFromCompanyForSE(String se_ref_id)
	{
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		String mergeordemerge = "";
		try
		{
			con = PoolBrokerService.getConnection();

			StringBuilder query = new StringBuilder();
			query.append(SQL_SE_TNX_COMPANY_MERGE_DEMERGE);
			if (!StringUtils.isEmpty(se_ref_id))
			{
				stmt = con.prepareStatement(query.toString());
				stmt.setString(1, se_ref_id);
				rset = stmt.executeQuery();
				if (rset.next())
				{
					mergeordemerge = rset.getString(1);
					if (BusinessCodes.N034_NO.equals(mergeordemerge))
					{
						return false;
					}

				}

				rset.close();
				rset = null;
				stmt.close();
				// prevent closing twice
				stmt = null;
			}

		}
		catch (Exception exc)
		{
			LOG.error("Error in retreiving the data", exc);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);

		}

		return true;
	}

	public static boolean getMergeDemergeFromEntity(String entity)
	{
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		String mergeordemerge = "";
		try
		{
			con = PoolBrokerService.getConnection();

			StringBuilder query = new StringBuilder();
			query.append(SQL_SELECT_GTP_ENTITY_MERGE_DEMERGE);
			if (!StringUtils.isEmpty(entity))
			{
				stmt = con.prepareStatement(query.toString());
				stmt.setString(1, entity);
				rset = stmt.executeQuery();
				if (rset.next())
				{
					mergeordemerge = rset.getString(1);
					if (BusinessCodes.N034_NO.equals(mergeordemerge))
					{
						return false;
					}

				}

				rset.close();
				rset = null;
				stmt.close();
				// prevent closing twice
				stmt = null;
			}

		}
		catch (Exception exc)
		{
			LOG.error("Error in retreiving the data", exc);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);

		}

		return true;
	}

	public static String getEntityFromFundTransfer(String ft_ref_id)
	{

		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		String entity = "";
		try
		{
			con = PoolBrokerService.getConnection();

			StringBuilder query = new StringBuilder();
			query.append(SQL_SELECT_ENTITY_EXIST_FT);
			if (!StringUtils.isEmpty(ft_ref_id))
			{
				stmt = con.prepareStatement(query.toString());
				stmt.setString(1, ft_ref_id);
				rset = stmt.executeQuery();
				if (rset.next())
				{
					entity = rset.getString(1);

				}

				rset.close();
				rset = null;
				stmt.close();
				// prevent closing twice
				stmt = null;
			}

		}
		catch (Exception exc)
		{
			LOG.error("Error in retreiving the data", exc);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);

		}
		return entity;

	}

	public static String getEntityFromSecureEmail(String se_ref_id)
	{

		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		String entity = "";
		try
		{
			con = PoolBrokerService.getConnection();

			StringBuilder query = new StringBuilder();
			query.append(SQL_SELECT_ENTITY_EXIST_SE);
			if (!StringUtils.isEmpty(se_ref_id))
			{
				stmt = con.prepareStatement(query.toString());
				stmt.setString(1, se_ref_id);
				rset = stmt.executeQuery();
				if (rset.next())
				{
					entity = rset.getString(1);

				}

				rset.close();
				rset = null;
				stmt.close();
				// prevent closing twice
				stmt = null;
			}

		}
		catch (Exception exc)
		{
			LOG.error("Error in retreiving the data", exc);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);

		}
		return entity;
	}

	/**
	 * Method to check if reference id exists or not .
	 * 
	 * @param referenceId
	 * @param scope - whether reference id is to be checked in tnx or master table
	 * @return - boolean . True if reference id exists else false
	 * @throws GTPException
	 */
	public static boolean checkReferenceIdExists(String referenceId, String scope) throws GTPException
	{
		StringBuilder query = new StringBuilder();
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		String productCode = referenceId.substring(0, 2);
		query.append("SELECT ref_id FROM ");
		if ("transaction".equals(scope))
		{
			query.append(ProductFactory.getTransactionTableName(productCode));
		}
		else
		{
			query.append(ProductFactory.getMasterTableName(productCode));
		}
		query.append(" WHERE ref_id = ?");
		try
		{
			con = PoolBrokerService.getConnection();
			stmt = con.prepareStatement(query.toString());
			stmt.setString(1, referenceId);
			rset = stmt.executeQuery();
			if (rset.next())
			{
				return true;
			}
		}
		catch (Exception e)
		{
			throw new GTPException("Error while retreiving reference id ", e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
		return false;
	}

	/**
	 * Checks if the template is present in the template table for given product.
	 * 
	 * @param templateName
	 * @param productCode
	 * @param userId
	 * @return true - if template exists else false
	 * @throws GTPException
	 */
	public static boolean checkTemplateIdExists(String templateName, String productCode, int companyId)
			throws GTPException
	{
		StringBuilder query = new StringBuilder();
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		if (productCode != null && productCode.length() == 2)
		{
		query.append("SELECT template_id FROM ");
		query.append(" GTP_TEMPLATE_");
		query.append(productCode.toUpperCase());
		query.append(" WHERE template_id = ? and company_id = ?");
		try
		{
			con = PoolBrokerService.getConnection();
			stmt = con.prepareStatement(query.toString());
			stmt.setString(1, templateName);
			stmt.setInt(2, companyId);
			rset = stmt.executeQuery();
			if (rset.next())
			{
				return true;
			}
		}
		catch (Exception e)
		{
			throw new GTPException("Error while retreiving template id ", e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
		}		
		return false;

	}

	/**
	 * Checks if the template is present in the template table for given product.
	 * 
	 * @param templateName
	 * @param productCode
	 * @param userId
	 * @param subProductCode
	 * @return true - if template exists else false
	 * @throws GTPException
	 */
	public static boolean checkTemplateIdExists(String templateName, String productCode, int companyId,
			String subProductCode) throws GTPException
	{
		if (StringUtils.isNotBlank(productCode) && BusinessCodes.N001_SI.equals(productCode))
		{
			productCode = BusinessCodes.N001_LC;
		}
		if(BusinessCodes.N001_TF.equals(productCode))
		{
			subProductCode = TechnicalResourceProvider.OTHER;
		}
		if (StringUtils.isBlank(subProductCode))
		{
			subProductCode = TechnicalResourceProvider.WILDCARD;
		}
		StringBuilder query = new StringBuilder();
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		query.append("SELECT template_id FROM ");
		query.append(" GTP_TEMPLATE_");
		query.append(productCode.toUpperCase());
		query.append(" WHERE template_id = ? and company_id = ? and sub_product_code = ?");
		try
		{
			con = PoolBrokerService.getConnection();
			stmt = con.prepareStatement(query.toString());
			stmt.setString(1, templateName);
			stmt.setInt(2, companyId);
			stmt.setString(3, subProductCode);
			rset = stmt.executeQuery();
			if (rset.next())
			{
				return true;
			}
		}
		catch (Exception e)
		{
			throw new GTPException("Error while retreiving template id ", e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
		return false;

	}
	
	public static boolean checkTemplateIdExists(String templateName, String systemFeature, String companyAbbvName)
			throws GTPException
	{

		StringBuilder query = new StringBuilder();
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		query.append("SELECT ");
		query.append(TechnicalResourceProvider.TABLE_ALERT_TEMPLATE_COLUMN_TEMPLATE_ID);
		query.append(" FROM ");
		query.append(TechnicalResourceProvider.TABLE_ALERT_TEMPLATE);
		query.append(" WHERE ");
		query.append(TechnicalResourceProvider.TABLE_ALERT_TEMPLATE_COLUMN_TEMPLATE_NAME);
		query.append(" = ?");
		query.append(" AND ");
		query.append(TechnicalResourceProvider.TABLE_ALERT_TEMPLATE_COLUMN_OWNER);
		query.append(" = ?");
		try
		{
			con = PoolBrokerService.getConnection();
			stmt = con.prepareStatement(query.toString());
			stmt.setString(1, templateName);
			stmt.setString(2, companyAbbvName);
			rset = stmt.executeQuery();
			if (rset.next())
			{
				return true;
			}
		}
		catch (Exception e)
		{
			throw new GTPException("Error while retreiving template id ", e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}		
		return false;

	}

	/* Get variation details from DB for the given transaction or master.
	*
	* @param refId of the Transaction or master
	* @param tnxId of the Transaction
	* @throws GTPException if any exception occurs while retrieving the list of variations
	*/
	public static List getVariationList(String refId, String tnxId) throws GTPException
	{
		if (LOG.isDebugEnabled())
		{
			LOG.debug("Start: get Variation Lists for refId and tnxID are " + refId + " " + tnxId);
		}
		List result = new ArrayList();
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		try
		{
			// get a connection to the db
			con = PoolBrokerService.getConnection();
			// execute the query

			if (!StringUtils.isEmpty(tnxId))
			{
				stmt = con.prepareStatement(SQL_SELECT_GTP_PRODUCT_BG_VARIATION_TNX);
				stmt.setString(2, tnxId);
			}
			else
			{
				stmt = con.prepareStatement(SQL_SELECT_GTP_PRODUCT_BG_VARIATION);
			}
			stmt.setString(1, refId);
			rset = stmt.executeQuery();
			while (rset.next())
			{
				List references = new ArrayList();
				references.add(rset.getString(1));
				references.add(rset.getString(2));
				references.add(rset.getString(3));
				result.add(references);
			}
			if (LOG.isDebugEnabled())
			{
				LOG.debug("END get variation Details ");
			}
			return result;
		}
		catch (Exception e)
		{
			throw new GTPException(null, "Variations getVariationLists", e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}

	}

	/* Get variation details from DB for the given transaction or master.
	*
	* @param refId of the Transaction or master
	* @param tnxId of the Transaction
	* @throws GTPException if any exception occurs while retrieving the list of variations
	*/
	public static List getRuVariations(String refId, String tnxId) throws GTPException
	{
		if (LOG.isDebugEnabled())
		{
			LOG.debug("Start: get Variation Lists for refId and tnxID are " + refId + " " + tnxId);
		}
		List result = new ArrayList();
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		try
		{
			// get a connection to the db
			con = PoolBrokerService.getConnection();
			// execute the query

			if (!StringUtils.isEmpty(tnxId))
			{
				stmt = con.prepareStatement(SQL_SELECT_GTP_PRODUCT_BR_VARIATION_TNX);
				stmt.setString(2, tnxId);
			}
			else
			{
				stmt = con.prepareStatement(SQL_SELECT_GTP_PRODUCT_BR_VARIATION);
			}

			stmt.setString(1, refId);
			rset = stmt.executeQuery();
			while (rset.next())
			{
				List references = new ArrayList();
				references.add(rset.getString(1));
				references.add(rset.getString(2));
				result.add(references);
			}
			if (LOG.isDebugEnabled())
			{
				LOG.debug("END get variation Details ");
			}
			return result;
		}
		catch (Exception e)
		{
			throw new GTPException(null, "Variations getVariationLists", e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}

	}

	public static GTPUserSet retrieveControlUsersSet(String refId, String tnxId) throws GTPException
	{
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		StringBuffer query = new StringBuffer();

		GTPUserSet controlUsers = new GTPUserSet();

		Set<BigDecimal> controlUserIds = new HashSet<BigDecimal>();

		try
		{
			con = PoolBrokerService.getConnection();
			query.append("Select USER_ID from GTP_PRODUCT_JURISDICTION_TNX ");
			query.append(" where REF_ID  = ? ");
			query.append(" and TNX_ID = ? ");
			query.append(" and STATUS in (?,?,?) ");

			stmt = con.prepareStatement(query.toString());
			stmt.setString(1, refId);
			stmt.setString(2, tnxId);
			stmt.setString(3, BusinessCodes.N078_AUTHORISED);
			stmt.setString(4, BusinessCodes.N078_VERIFIED);
			stmt.setString(5, BusinessCodes.N078_NOT_RELEASED);

			rset = stmt.executeQuery();

			while (rset.next())
			{
				controlUserIds.add(rset.getBigDecimal(1));
			}
		}
		catch (Exception e)
		{
			throw new GTPException(null, "Error retrieving user data from GTP_USER", e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}

		if (controlUserIds.size() > 0)
		{
			for (Iterator iterator = controlUserIds.iterator(); iterator.hasNext();)
			{
				BigDecimal userId = (BigDecimal) iterator.next();

				try
				{

					GTPUser ctlUser = GTPSecurity.getUser(userId.toString());
					if ((ctlUser != null)
							&& BusinessCodes.N010_CUSTOMER.equals(ctlUser.getCompanyType()))
					{
						controlUsers.add(ctlUser);
					}

				}
				catch (DataBackendException e)
				{
					LOG.error("error occured while retieving user with id :");
				}
				catch (UnknownEntityException e)
				{
					LOG.error("error occured while retieving user with id :");
				}

			}
		}

		return controlUsers;
	}

	public static GTPUserSet retrieveInputUsersSet(String refId, String tnxId) throws GTPException
	{
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		StringBuffer query = new StringBuffer();

		GTPUserSet inputUsers = new GTPUserSet();

		Set<BigDecimal> inputUserIds = new HashSet<BigDecimal>();

		try
		{
			con = PoolBrokerService.getConnection();
			query.append("Select USER_ID from GTP_PRODUCT_JURISDICTION_TNX ");
			query.append(" where REF_ID  = ? ");
			query.append(" and TNX_ID = ? ");
			query.append(" and STATUS in (?) ");

			stmt = con.prepareStatement(query.toString());
			stmt.setString(1, refId);
			stmt.setString(2, tnxId);
			stmt.setString(3, BusinessCodes.N078_RESET);

			rset = stmt.executeQuery();

			while (rset.next())
			{
				inputUserIds.add(rset.getBigDecimal(1));
			}
		}
		catch (Exception e)
		{
			throw new GTPException(null, "Error retrieving user data from GTP_USER", e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}

		if (inputUserIds.size() > 0)
		{
			for (Iterator iterator = inputUserIds.iterator(); iterator.hasNext();)
			{
				BigDecimal userId = (BigDecimal) iterator.next();

				try
				{

					GTPUser inputUser = GTPSecurity.getUser(userId.toString());
					if ((inputUser != null)
							&& BusinessCodes.N010_CUSTOMER.equals(inputUser.getCompanyType()))
					{
						inputUsers.add(inputUser);
					}

				}
				catch (DataBackendException e)
				{
					LOG.error("error occured while retieving user with id :");
				}
				catch (UnknownEntityException e)
				{
					LOG.error("error occured while retieving user with id :");
				}

			}
		}

		return inputUsers;
	}

	public static String handleSpace(String value)
	{

		if (value.contains(" "))
		{
			return value.replace(" ", DefaultResourceProvider.LIQ_HANDLE_SPACE);
		}
		else
		{
			return value;
		}
	}

	public static boolean validateIncoYear(String incoYear, String mainBank)
			throws GTPBusinessValidationException
	{
		boolean flag = false;
		LargeParameterKey pKey = new LargeParameterKey();
		pKey.setParm_id(Parameters.INCO_TERM_MAPPING);
		pKey.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
		pKey.addKey(LargeParameterKey.PARAMETER_KEY_1, mainBank);
		try
		{
			LargeParameterDataSet list = new LargeParameterDataSet(pKey);
			for (Iterator ite = list.iterator(); ite.hasNext();)
			{

				LargeParameterData paramData = (LargeParameterData) ite.next();
				LargeParameterKey pKey1 = paramData.getKeys();
				String incoTermYear = pKey1.getKey(LargeParameterKey.PARAMETER_KEY_2);
				String includeYear = pKey1.getKey(LargeParameterKey.PARAMETER_KEY_3);
				if (incoTermYear.equalsIgnoreCase(incoYear) && includeYear.equalsIgnoreCase("Y"))
				{
					flag = true;
					return flag;

				}

			}
		}
		catch (GTPException e)
		{
			throw new GTPBusinessValidationException(
					incoYear + " Incoterm Rule is not as per the bank's operational guidelines.",
					"The Incoterm rules and/or the Incoterm is not as per the bank's operational guidelines.",
					e);

		}
		if (!flag)
		{
			throw new GTPBusinessValidationException(
					incoYear + " Incoterm Rule is not as per the bank's operational guidelines.",
					"The Incoterm rules and/or the Incoterm is not as per the bank's operational guidelines.");
		}
		return flag;

	}

	public static boolean validateIncoTerm(String incoYear, String incoTerm, String mainBank)
			throws GTPBusinessValidationException
	{

		boolean flag = false;
		if (StringUtils.isEmpty(incoYear) && !StringUtils.isEmpty(incoTerm))
		{
			incoYear = DefaultResourceProvider.DEFAULT_INCOTERM_YEAR;
		}
		LargeParameterKey pKey = new LargeParameterKey();
		pKey.setParm_id(Parameters.INCO_TERM_MAPPING);
		pKey.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
		pKey.addKey(LargeParameterKey.PARAMETER_KEY_1, mainBank);
		pKey.addKey(LargeParameterKey.PARAMETER_KEY_2, incoYear);
		try
		{
			LargeParameterDataSet list = new LargeParameterDataSet(pKey);
			for (Iterator ite = list.iterator(); ite.hasNext();)
			{

				LargeParameterData paramData = (LargeParameterData) ite.next();
				for (int i = 0; i < paramData.getData().size(); i++)
				{
					String incoTermValue = paramData.getData()
							.get(i)
							.get(LargeParameterData.PARAMETER_DATA_1);
					String includeTerm = paramData.getData()
							.get(i)
							.get(LargeParameterData.PARAMETER_DATA_2);
					if (incoTermValue.equalsIgnoreCase(incoTerm) && includeTerm.equalsIgnoreCase("Y"))
					{
						flag = true;
						return flag;

					}
				}
			}
		}
		catch (GTPException e)
		{
			LOG.error(incoTerm + " Incoterm is not as per the bank's operational guidelines.");
			throw new GTPBusinessValidationException(
					incoTerm + " Incoterm is not as per the bank's operational guidelines.",
					"The Incoterm rules and/or the Incoterm is not as per the bank's operational guidelines.",
					e, LOG.isDebugEnabled());
		}
		if (!flag)
		{
			LOG.error(incoTerm + " Incoterm is not as per the bank's operational guidelines.");
			throw new GTPBusinessValidationException(
					incoTerm + " Incoterm is not as per the bank's operational guidelines.",
					"The Incoterm rules and/or the Incoterm is not as per the bank's operational guidelines.",
					null, LOG.isDebugEnabled());
		}
		return flag;


	}

	/* Decrypt the client side encrypted fields and set it to the rundata.
	*
	* @param data RunData
	* @param fields List of fields to be decrypted
	* @throws GTPException if any exception occurs while decrypting
	*/
	public static void handleDecryptionForEncryptedData(RunData data, List fields, String language)
			throws GTPException
	{
		for (int i = 0; i < fields.size(); i++)
		{
			String fieldToDecrypt = data.getParameters().getString(fields.get(i).toString());
			if (!StringUtils.isEmpty(fieldToDecrypt))
			{
				data.getParameters()
						.setString(
								fields.get(i).toString(),
									Crypto.decryptKeys(data, fieldToDecrypt, language));
			}
		}
	}

	public static HashSet<String> getProductGroup(String abbv_name)
	{
		HashSet<String> productGrpSet = new HashSet<String>();
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		try
		{
			con = PoolBrokerService.getConnection();
			stmt = con.prepareStatement(GET_BULK_PROD_GROUP);
			stmt.setString(1, abbv_name);
			rset = stmt.executeQuery();

			while (rset.next())
			{
				String productGrp = rset.getString(1);
				productGrpSet.add(productGrp);
			}
		}
		catch (Exception e)
		{
			LOG.error("", e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
		return productGrpSet;
	}

	public static boolean checkFileType(RunData runData, String abbv_name, String bulkType)
	{

		String language = ((GTPUser) runData.getUser()).getLanguage();

		String fileType = Localization.getDecode(language, "P119", bulkType);

		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;

		try
		{
			con = PoolBrokerService.getConnection();
			stmt = con.prepareStatement(GET_BULK_FILE_TYPE);
			stmt.setString(1, abbv_name);
			stmt.setString(2, fileType);

			rset = stmt.executeQuery();

			while (rset.next())
			{
				String permission = rset.getString(1);
				boolean hasPermission = GTPSecurityCheck.hasPermission(
						((GTPRunData) runData).getUserAcl(),
							permission,
							((GTPUser) runData.getUser()).getEntities());
				if (PermissionsResourceProvider.NO_PERMISSION.equals(permission))
				{
					return true;
				}
				else if (hasPermission == true)
				{
					return true;
				}

			}
		}
		catch (Exception e)
		{
			LOG.error("", e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}

		return false;
	}

	/**
	 * Validates the etag version. Internally calls update version when the etag version is not -1.
	 * 
	 * @param tnxId
	 * @param etagVersionField
	 * @param productCode
	 * @return true - if etag is validated and updated successfully, false for a new save operation.
	 */
	public static boolean validateEtagVersion(String tnxId, IntegerField etagVersionField,
			String productCode)
	{
		if (!DefaultResourceProvider.ETAG_VALIDATION_ENABLED)
		{
			return true;
		}
		// if version is -1 i.e. first time save, skip the update
		if (etagVersionField.getValue() != null && etagVersionField.getValue() != -1)
		{
			if (updateVersionInDB(tnxId, productCode, etagVersionField.getValue()))
			{
				return true;
			}
			else
			{
				throw new CommonEtagException("VERSION_TAG_MISMATCH", "If-Match",
						etagVersionField.getValue());
			}
		}
		return false;

	}

	/**
	 * Updates the version of a tnx in DB .
	 * 
	 * @param tnxId
	 * @param productCode
	 * @param versionValue
	 * @return - true - if a row is updated successfully, else false.
	 */
	public static boolean updateVersionInDB(String tnxId, String productCode, Integer versionValue)
	{
		Connection conn = null;
		PreparedStatement preparedStmt = null;
		try
		{
			conn = PoolBrokerService.getConnection();
			StringBuilder query = new StringBuilder();
			query.append("update ")
					.append(ProductFactory.getTransactionTableName(productCode.toUpperCase()))
					.append(" set version = ? where tnx_id = ? and version = ?");
			preparedStmt = conn.prepareStatement(query.toString());
			preparedStmt.setInt(1, versionValue + 1);
			preparedStmt.setString(2, tnxId);
			preparedStmt.setInt(3, versionValue);
			int executeUpdate = preparedStmt.executeUpdate();
			if (executeUpdate == 1)
			{
				return true;
			}
		}
		catch (Exception e)
		{
			LOG.error("Error while retrieving version from db: ", e);
		}
		finally
		{
			Utils.closeResources(conn, preparedStmt);
		}
		return false;

	}

	public static String removeOpicsCodeWrdIfExists(String value, String code)
	{
		String resultValue = value;
		if (StringUtils.isNotBlank(value) && value.startsWith(code))
		{
			resultValue = value.substring(code.length(), value.length());
		}
		return resultValue;
	}

	public static String addOpicsCodeWrd(String value, String code)
	{
		String result = value;
		if (StringUtils.isNotBlank(value))
		{
			result = code.concat(value);
		}
		return result;
	}

	/**
	 * Retrieves the version from DB on the basis of tnxId and product code defined
	 * 
	 * @param tnxId
	 * @param productCode
	 * @return version
	 */
	public static int getVersionFromDB(String tnxId, String productCode)
	{
		Connection conn = null;
		PreparedStatement preparedStmt = null;
		ResultSet rset = null;
		try
		{
			conn = PoolBrokerService.getConnection();
			StringBuilder query = new StringBuilder();
			query.append("select version from ")
					.append(ProductFactory.getTransactionTableName(productCode.toUpperCase()))
					.append(" where tnx_id = ?");
			preparedStmt = conn.prepareStatement(query.toString());
			preparedStmt.setString(1, tnxId);
			rset = preparedStmt.executeQuery();
			if (rset.next())
			{
				return rset.getInt(1);
			}
		}
		catch (Exception e)
		{
			LOG.error("Error while retrieving version from db: ", e);
		}
		finally
		{
			Utils.closeResources(conn, preparedStmt, rset);
		}
		return -1;
	}

	public static String getClearingCodesForTreasury(RunData data) throws GTPException
	{
		String prodCode = StringUtils.isNotBlank(data.getParameters().getString("product_code"))
				? data.getParameters().getString("product_code")
				: TechnicalResourceProvider.WILDCARD;

		String subProdCode = StringUtils.isNotBlank(data.getParameters().getString("sub_product_code"))
				? data.getParameters().getString("sub_product_code")
				: TechnicalResourceProvider.WILDCARD;

		StringBuilder xmlString = new StringBuilder();
		ListComparator tmpComparator = null;
		tmpComparator = new ListComparator(LONG_DESC, CODE_VAL, true);
		ListElementSet tmpSet = CodeData.retrieveCodeData(
				DefaultResourceProvider.BRANCH_CODE,
					Integer.toString(((GTPUser) data.getUser()).getCompanyId()),
					prodCode,
					subProdCode,
					Parameters.CLEARING_CODES_TRSRY,
					((GTPUser) data.getUser()).getLanguage(),
					tmpComparator,
					true,
					false,
					null);
		String codeValue = null;
		String codeDescription = null;
		xmlString.append("<clearing_code_set>");
		for (Iterator itr = tmpSet.elements(); itr.hasNext();)
		{
			ListElement element = (ListElement) itr.next();
			codeValue = (String) element.getData("code_val", "");
			codeDescription = (String) element.getData("long_desc", "");
			xmlString.append("<clearing_code>");
			xmlString.append("<code>").append(codeValue).append("</code>");
			xmlString.append("<description>").append(codeDescription).append("</description>");
			xmlString.append("</clearing_code>");
		}
		xmlString.append("</clearing_code_set>");
		return xmlString.toString();

	}

	/*
	 * Retrieves the customization data from parameter P994
	 */
	public static List<Map<String, String>> landingPageCards(RunData data) throws GTPException
	{
		GTPUser user = (GTPUser) data.getUser();
		List<Map<String, String>> cardData = new ArrayList<Map<String, String>>();
		GTPCompany company = GTPSecurity.getCompany(user.getCompanyId());
		GTPCompany bank = GTPSecurity.getCompany(company.getOwner_id());
		LargeParameterData cards = null;
		LargeParameterKey key = new LargeParameterKey();
		key.setParm_id(Parameters.LANDING_PAGE_URL);
		key.setCompany_id(user.getCompanyId());
		key.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
		key.addKey(LargeParameterKey.PARAMETER_KEY_1, bank.getAbbv_name());
		cards = LargeParameterData.retrieveBestMatchLargeParameterData(key);
		List<Map<String, String>> result = cards.getData();
		Iterator<Map<String, String>> ite = result.iterator();
		while (ite.hasNext())
		{
			Map<String, String> obj = ite.next();
			if (obj.containsKey(LargeParameterData.PARAMETER_DATA_5)
					&& CARD_IDENTIFIER.equalsIgnoreCase(obj.get(LargeParameterData.PARAMETER_DATA_5)))
			{
				cardData.add(obj);
			}
		}
		return cardData;
	}
	
	/*
	 * Retrieves the customization data from parameter P710
	 */
	public static List<Map<String, String>> getDeepLinkingData(RunData data, String urlKey, String productProcessor) throws GTPException
	{
		GTPUser user = (GTPUser) data.getUser();
		LargeParameterData largeParameterData = null;
		LargeParameterKey key = new LargeParameterKey();
		key.setParm_id(Parameters.DEEP_LINKING);
		key.setCompany_id(user.getCompanyId());
		key.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
		key.addKey(LargeParameterKey.PARAMETER_KEY_1, productProcessor);
		largeParameterData = LargeParameterData.retrieveBestMatchLargeParameterData(key);
		List<Map<String, String>> result = largeParameterData.getData().stream().filter(response -> response.get(LargeParameterData.PARAMETER_DATA_1).equalsIgnoreCase(urlKey))
				.collect(Collectors.toList());
		return result;
	}

	public static String sendRestRequest(String url, String method, HttpEntity entity)
	{
		if (RestAPIConstants.POST.equalsIgnoreCase(method))
		{
			return new RestTemplate().postForEntity(url, entity, String.class).getBody();
		}
		else if (RestAPIConstants.GET.equalsIgnoreCase(method))
		{
			return new RestTemplate().getForEntity(url, String.class, entity).getBody();
		}
		else
		{
			return TechnicalResourceProvider.BLANK;
		}
	}

	/**
	 * Retrieves the version from DB on the basis of tnxId and product code defined
	 * 
	 * @param companyAbbvName
	 * @param email
	 * @return userId
	 * @throws GTPBusinessValidationException
	 */
	public static List<String> getUserIdForUser(String compAbbvName, String email)
			throws GTPBusinessValidationException
	{
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		List<String> userIdArr = new ArrayList<>();

		try
		{
			con = PoolBrokerService.getConnection();
			pstmt = con.prepareStatement(SQL_SELECT_USER_ID);
			pstmt.setString(1, compAbbvName);
			pstmt.setString(2, email.toUpperCase());
			rs = pstmt.executeQuery();
			while (rs.next())
			{
				userIdArr.add(rs.getString(1));
			}
			pstmt.close();
			pstmt = null;
		}
		catch (Exception e)
		{
			throw new GTPBusinessValidationException("Error fetching User Id", e);
		}
		finally
		{
			Utils.closeResources(con, pstmt, rs);
		}
		return userIdArr;
	}

	/**
	 * This method checks whether the Maximum File Upload
	 * limit({@link DefaultResourceProvider#FILE_UPLOAD_MAX_LIMIT}) is reached or not.
	 * 
	 * @param refId
	 * @param tnxId
	 * @return
	 * @throws GTPException
	 */
	public static boolean isFileUploadMaxLimitReached(final String refId, final String tnxId)
			throws GTPException
	{
		boolean isMaxFileUploaded = false;
		String query = null;
		Connection connection = null;
		PreparedStatement pStmt = null;
		ResultSet rSet = null;
		List<Object> bindValues = new ArrayList<Object>();

		try
		{
			if (refId != null && tnxId != null)
			{
				DBAdapter dbAdapter = PoolBrokerService.getDBAdapter();
				connection = PoolBrokerService.getConnection();
				query = "SELECT * from "
						+ TechnicalResourceProvider.TABLE_ATTACHMENT
							+ " where REF_ID = ? and TNX_ID = ? and (STATUS != ? or STATUS is NULL)";
				bindValues.add(refId);
				bindValues.add(tnxId);
				bindValues.add(AttachmentStatus.DELETED_PENDING);
				pStmt = connection.prepareStatement(dbAdapter.getCountQuery(query));
				bindValueToPreparedStatement(pStmt, bindValues);
				rSet = pStmt.executeQuery();
				rSet.next();
				if (Integer.valueOf(rSet.getString(1)) >= Integer
						.valueOf(DefaultResourceProvider.FILE_UPLOAD_MAX_LIMIT))
				{
					isMaxFileUploaded = true;
				}
			}
		}
		catch (Exception e)
		{
			if (LOG.isErrorEnabled())
			{
				LOG.error(
						String.format(
								"Error occured while checking whether maximum number of files uploaded for %s and %s.",
									refId,
									tnxId),
							e);
			}
			throw new GTPException("Technical Error while fetching the attachment count.", e);
		}
		finally
		{
			Utils.closeResources(connection, pStmt, rSet);
		}
		return isMaxFileUploaded;
	}

	// Chineese text validation:From Rabo
	public static boolean isChineseString(String str)
	{
		UnicodeScript tmp = null;
		for (int i = 0; i < str.length();)
		{
			int codepoint = str.codePointAt(i);
			i += Character.charCount(codepoint);
			tmp = Character.UnicodeScript.of(codepoint);
			if (Character.UnicodeScript.HAN.equals(tmp))
			{
				return true;
			}
		}
		return false;
	}

	/**
	 * @param subdomainName
	 * @param gtpUser
	 * @return
	 * @throws GTPException
	 */
	public static String getSubdomianTheme(String subdomainName, GTPUser gtpUser, boolean isuserloggedin)
			throws GTPException
	{

		ParameterKey keys = new ParameterKey();
		keys.setParm_id(Parameters.CSS_THEME);
		keys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
		keys.setCompany_id(ParameterKey.KEY_WILDCARD);
		// company type
		if (isuserloggedin)
		{
			String userCompType = gtpUser.getCompanyType();
			if (userCompType.equals("03"))
			{
				keys.addKey(ParameterKey.PARAMETER_KEY_2, gtpUser.getOwnerBankAbbvname());
			}
			else if (userCompType.equals("02"))
			{
				keys.addKey(ParameterKey.PARAMETER_KEY_3, gtpUser.getCompany_abbv_name());
			}
			else if (userCompType.equals("01"))
			{
				keys.addKey(ParameterKey.PARAMETER_KEY_2, gtpUser.getCompany_abbv_name());
			}

		}
		else
		{
			keys.addKey(ParameterKey.PARAMETER_KEY_1, subdomainName);
		}

		List themes = ParameterData.retrieveBestMatchParameterSetFromCache(keys);
		if ((themes != null) && (themes.size() != 0))
		{
			String specificTheme = ((ParameterData) themes.get(0))
					.getData(ParameterData.PARAMETER_DATA_1);
			if (specificTheme != null)
			{
				if (gtpUser != null && isuserloggedin)
				{
					gtpUser.getTempStorage().put(USER_THEME_KEY, specificTheme);
				}
				return specificTheme;
			}
		}

		return null;
	}

	public static String generateSequenceNo() throws GTPException
	{
		String seqNumber = Integer
				.toString(Utils.getNextId(TechnicalResourceProvider.STANDING_ORDER_PROFILE_REFERENCE));
		String profileSequence = "SO_PROFILE_".concat(seqNumber);
		return profileSequence;
	}
	
	public static String getStatusColorCodeFromCache(String statusName, String statusColorMapping, String status, RunData rundata) {
		ParameterKey keys = new ParameterKey();
		keys.setParm_id(Parameters.STATUS_COLOR_MAPPING);
		keys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
		keys.addKey(ParameterKey.PARAMETER_KEY_2, statusColorMapping);
		AtomicReference<String> data = new AtomicReference(null);
		try {
			List<ParameterData> paramDataList = ParameterData.retrieveBestMatchParameterSetFromCache(keys);
			if (!paramDataList.isEmpty()) {
				JsonArray statusColorCodeJson = getCachedJsonArray(paramDataList.get(0).getData(ParameterData.PARAMETER_DATA_1));
				IntStream.range(0, statusColorCodeJson.size())
						.mapToObj(statusTypeObj -> statusColorCodeJson.get(statusTypeObj))
						.filter(fi -> fi.getAsJsonObject().get(statusName) != null).findFirst()
						.ifPresent(statusTypeObj -> {
							IntStream.range(0, statusTypeObj.getAsJsonObject().get(statusName).getAsJsonArray().size())
							.mapToObj(json -> statusTypeObj.getAsJsonObject().get(statusName).getAsJsonArray().get(json))
									.filter(el -> el.getAsJsonObject().get(status) != null).findFirst()
									.ifPresent(myData -> data.set(myData.getAsJsonObject().get(status).getAsString()));
						});
			}
		} catch (Exception e) {
			LOG.error("Unable to get status color code data : {}", e.getMessage());
		}
		return data.get();
	}

	private static JsonArray getCachedJsonArray(String path) throws IOException {
		Object jsonObj = FAOApplicationCacheUtils.getJsonFileObjectFromCache(ApplicationCache.STATUS_COLOR_MAP, Parameters.STATUS_COLOR_MAPPING);
		if (jsonObj != null) {
			return (JsonArray) jsonObj;
		} else {
			JsonArray statusColorCodeJson = (JsonArray) JsonParser.parseReader(new InputStreamReader(PortalResources.getResource(path).openStream()));
			FAOApplicationCacheUtils.setJsonFileObjectFromCache(ApplicationCache.STATUS_COLOR_MAP, Parameters.STATUS_COLOR_MAPPING,
					statusColorCodeJson);
			return statusColorCodeJson;
		}
	}

	public static String getFeeConfigValues(RunData rundata) throws GTPException
	{

		String bankAbbvName = rundata.getParameters().getString(BANK_ABBV_NAME);
		String companyId = rundata.getParameters().getString(COMPANY_ID);
		String productCode = rundata.getParameters().getString(PRODUCT_CODE);
		String subProductCode = rundata.getParameters().getString(SUB_PDT_CODE);
		ParameterKey keys = new ParameterKey();
		keys.setParm_id(Parameters.GETFEE_REFERENCE);
		keys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
		keys.setCompany_id(companyId);
		keys.addKey(ParameterKey.PARAMETER_KEY_1, bankAbbvName);
		keys.addKey(ParameterKey.PARAMETER_KEY_2, productCode);
		keys.addKey(ParameterKey.PARAMETER_KEY_3, subProductCode);
		keys.addKey(ParameterKey.PARAMETER_KEY_4, DefaultResourceProvider.PAYMENT_SYSTEM);
		String paramData1 = null;
		String paramData2 = null;
		String feeConfigDetails = "";
		try
		{
			List result = ParameterData.retrieveBestMatchParameterSet(keys);
			if (result.size() == 1)
			{
				for (Iterator iterator = result.iterator(); iterator.hasNext();)
				{
					ParameterData data = (ParameterData) iterator.next();
					paramData1 = data.getData(ParameterData.PARAMETER_DATA_1);
					paramData2 = data.getData(ParameterData.PARAMETER_DATA_2);
				}
				feeConfigDetails = "true".concat("_").concat(paramData1).concat("_").concat(paramData2);
			}
			else
			{
				feeConfigDetails = "false";
			}
			LOG.info("Getting GetFee parameter details configuration: End");
		}
		catch (Exception e)
		{
			LOG.error("Unable to retrieve GetFee parameter details configuration data");
		}
		return feeConfigDetails;

	}

	public static String getPaymentFeesXml(JSONObject feesJSON, String language)
	{
		StringBuilder paymentXml = new StringBuilder();
		if (feesJSON.has("DebitfeesInformation")
				&& feesJSON.getJSONArray("DebitfeesInformation").length() > 0)
		{
			StringBuilder debitFeesInfo = new StringBuilder("<Debit_fees>");
			JSONArray items = feesJSON.getJSONArray("DebitfeesInformation");
			for (int i = 0; i < items.length(); i++)
			{
				JSONObject feeInfo = items.getJSONObject(i);
				debitFeesInfo.append("<feeDetails>");
				getFeeInforTagsForDebit(debitFeesInfo, feeInfo, i, language);
				debitFeesInfo.append("</feeDetails>");
			}
			debitFeesInfo.append("</Debit_fees>");
			paymentXml.append(debitFeesInfo.toString());
		}
		if (feesJSON.has("AgentfeesInformation")
				&& feesJSON.getJSONArray("AgentfeesInformation").length() > 0)
		{
			StringBuilder agentFeesInfo = new StringBuilder("<Agent_fees>");
			JSONArray items = feesJSON.getJSONArray("AgentfeesInformation");
			for (int i = 0; i < items.length(); i++)
			{
				JSONObject feeInfo = items.getJSONObject(i);
				agentFeesInfo.append("<feeDetails>");
				getFeeInfoTagsForAgent(agentFeesInfo, feeInfo, i, language);
				agentFeesInfo.append("</feeDetails>");
			}
			agentFeesInfo.append("</Agent_fees>");
			paymentXml.append(agentFeesInfo.toString());
		}
		return paymentXml.toString();

	}

	private static String getFeeInforTagsForDebit(StringBuilder debitFeesInfo, JSONObject feeInfo, int i,
			String language)
	{
		try
		{
			String feeCurrency = feeInfo.getString("feeCurrency");
			if (feeInfo.has("feeAmount") && StringUtils.isNotBlank(feeInfo.get("feeAmount").toString()))
			{
				debitFeesInfo.append("<fee_amt>")
						.append(
								ConvertTools.getLocaleAmountRepresentation(
										feeInfo.get("feeAmount").toString(),
											feeCurrency,
											language))
						.append("</fee_amt>");
			}
			if (feeInfo.has("feeCurrency") && StringUtils.isNotBlank(feeInfo.getString("feeCurrency")))
			{
				debitFeesInfo.append("<fee_ccy>")
						.append(feeInfo.getString("feeCurrency"))
						.append("</fee_ccy>");
			}
			if (feeInfo.has("feeName") && StringUtils.isNotBlank(feeInfo.getString("feeName")))
			{
				debitFeesInfo.append("<fee_name>")
						.append(feeInfo.getString("feeName"))
						.append("</fee_name>");
			}
			if (feeInfo.has("taxAmount") && StringUtils.isNotBlank(feeInfo.get("taxAmount").toString()))
			{
				debitFeesInfo.append("<tax_amount>")
						.append(
								ConvertTools.getLocaleAmountRepresentation(
										feeInfo.get("taxAmount").toString(),
											feeCurrency,
											language))
						.append("</tax_amount>");
			}
			if (feeInfo.has("taxOnTaxAmount")
					&& StringUtils.isNotBlank(feeInfo.get("taxOnTaxAmount").toString()))
			{
				debitFeesInfo.append("<tax_on_tax_amt>")
						.append(
								ConvertTools.getLocaleAmountRepresentation(
										feeInfo.get("taxOnTaxAmount").toString(),
											feeCurrency,
											language))
						.append("</tax_on_tax_amt>");
			}
			if (feeInfo.has("payingParty") && StringUtils.isNotBlank(feeInfo.getString("payingParty")))
			{
				debitFeesInfo.append("<paying_party>")
						.append(feeInfo.getString("payingParty"))
						.append("</paying_party>");
			}
			if (feeInfo.has("rebate") && StringUtils.isNotBlank(feeInfo.get("rebate").toString()))
			{
				debitFeesInfo.append("<rebate_amt>")
						.append(
								ConvertTools.getLocaleAmountRepresentation(
										feeInfo.get("rebate").toString(),
											feeCurrency,
											language))
						.append("</rebate_amt>");
			}
			if (feeInfo.has("totalFee") && StringUtils.isNotBlank(feeInfo.get("totalFee").toString()))
			{
				debitFeesInfo.append("<total_fee>")
						.append(
								ConvertTools.getLocaleAmountRepresentation(
										feeInfo.get("totalFee").toString(),
											feeCurrency,
											language))
						.append("</total_fee>");
			}
			if (feeInfo.has(TOTAL_TRANSACTION_FEES)
					&& StringUtils.isNotBlank(feeInfo.get(TOTAL_TRANSACTION_FEES).toString()))
			{
				String totalTransactionFees = ZERO_FEES
						.equals(feeInfo.get(TOTAL_TRANSACTION_FEES).toString())
								? ZERO_FEES
								: ConvertTools.getLocaleAmountRepresentation(
										feeInfo.get(TOTAL_TRANSACTION_FEES).toString(),
											feeCurrency,
											language);
				debitFeesInfo.append("<total_transaction_fee>")
						.append(totalTransactionFees)
						.append("</total_transaction_fee>");
			}
			if (feeInfo.has(GTAND_TATAL_FEES)
					&& StringUtils.isNotBlank(feeInfo.get(GTAND_TATAL_FEES).toString()))
			{
				String grandTotal = ZERO_FEES.equals(feeInfo.get(GTAND_TATAL_FEES).toString())
						? ZERO_FEES
						: ConvertTools.getLocaleAmountRepresentation(
								feeInfo.get(GTAND_TATAL_FEES).toString(),
									feeCurrency,
									language);
				debitFeesInfo.append("<grand_total_fees>")
						.append(grandTotal)
						.append("</grand_total_fees>");
			}
		}
		catch (Exception e)
		{
			LOG.error("Error while converting amount based on locale");
		}
		return debitFeesInfo.toString();
	}

	private static String getFeeInfoTagsForAgent(StringBuilder agentFeesInfo, JSONObject feeInfo, int i,
			String language)
	{
		try
		{
			String feeCurrency = feeInfo.getString("feeCurrency");
			if (feeInfo.has("feeAmount") && StringUtils.isNotBlank(feeInfo.get("feeAmount").toString()))
			{
				agentFeesInfo.append("<fee_amt>")
						.append(
								ConvertTools.getLocaleAmountRepresentation(
										feeInfo.get("feeAmount").toString(),
											feeCurrency,
											language))
						.append("</fee_amt>");
			}
			if (feeInfo.has("feeCurrency") && StringUtils.isNotBlank(feeInfo.getString("feeCurrency")))
			{
				agentFeesInfo.append("<fee_ccy>")
						.append(feeInfo.getString("feeCurrency"))
						.append("</fee_ccy>");
			}
			if (feeInfo.has("feeName") && StringUtils.isNotBlank(feeInfo.getString("feeName")))
			{
				agentFeesInfo.append("<fee_name>")
						.append(feeInfo.getString("feeName"))
						.append("</fee_name>");
			}
			if (feeInfo.has("taxAmount") && StringUtils.isNotBlank(feeInfo.get("taxAmount").toString()))
			{
				agentFeesInfo.append("<tax_amount>")
						.append(
								ConvertTools.getLocaleAmountRepresentation(
										feeInfo.get("taxAmount").toString(),
											feeCurrency,
											language))
						.append("</tax_amount>");
			}
			if (feeInfo.has("taxOnTaxAmount")
					&& StringUtils.isNotBlank(feeInfo.get("taxOnTaxAmount").toString()))
			{
				agentFeesInfo.append("<tax_on_tax_amt>")
						.append(
								ConvertTools.getLocaleAmountRepresentation(
										feeInfo.get("taxOnTaxAmount").toString(),
											feeCurrency,
											language))
						.append("</tax_on_tax_amt>");
			}
			if (feeInfo.has("payingParty") && StringUtils.isNotBlank(feeInfo.getString("payingParty")))
			{
				agentFeesInfo.append("<paying_party>")
						.append(feeInfo.getString("payingParty"))
						.append("</paying_party>");
			}
			if (feeInfo.has("rebate") && StringUtils.isNotBlank(feeInfo.get("rebate").toString()))
			{
				agentFeesInfo.append("<rebate_amt>")
						.append(
								ConvertTools.getLocaleAmountRepresentation(
										feeInfo.get("rebate").toString(),
											feeCurrency,
											language))
						.append("</rebate_amt>");
			}
			if (feeInfo.has("totalFee") && StringUtils.isNotBlank(feeInfo.get("totalFee").toString()))
			{
				agentFeesInfo.append("<total_fee>")
						.append(
								ConvertTools.getLocaleAmountRepresentation(
										feeInfo.get("totalFee").toString(),
											feeCurrency,
											language))
						.append("</total_fee>");
			}
			if (feeInfo.has("totalAgentFee")
					&& StringUtils.isNotBlank(feeInfo.get("totalAgentFee").toString()))
			{
				String totalAgentFee = ZERO_FEES.equals(feeInfo.get("totalAgentFee").toString())
						? ZERO_FEES
						: ConvertTools.getLocaleAmountRepresentation(
								feeInfo.get("totalAgentFee").toString(),
									feeCurrency,
									language);
				agentFeesInfo.append("<total_agent_fee>")
						.append(totalAgentFee)
						.append("</total_agent_fee>");
			}
			if (feeInfo.has(GTAND_TATAL_FEES)
					&& StringUtils.isNotBlank(feeInfo.get(GTAND_TATAL_FEES).toString()))
			{
				String grand_total = "0.00".equals(feeInfo.get(GTAND_TATAL_FEES).toString()) ? "0.00"
						: ConvertTools.getLocaleAmountRepresentation(
								feeInfo.get(GTAND_TATAL_FEES).toString(),
									feeCurrency,
									language);
				agentFeesInfo.append("<grand_total_fees>")
						.append(grand_total)
						.append("</grand_total_fees>");
			}
		}
		catch (Exception e)
		{
			LOG.error("Error while converting amount based on locale");
		}
		return agentFeesInfo.toString();
	}

	/**
	 * Get account status flag for the specific account
	 *
	 * @param acctNo
	 * @return
	 * @throws GTPException
	 */
	public static String getAcctActFlag(String acctNo) throws GTPException
	{
		Connection connection = null;
		PreparedStatement stmt = null;
		ResultSet resultSet = null;
		StringBuilder query = new StringBuilder();
		String actFlag = TechnicalResourceProvider.EMPTY_STRING;
		query.append(SQL_GET_BENE_ACT_ACTV_FLAG);
		try
		{
			connection = PoolBrokerService.getConnection();
			stmt = connection.prepareStatement(query.toString());
			stmt.setString(1, acctNo);
			resultSet = stmt.executeQuery();
			if (resultSet.next())
			{
				actFlag = resultSet.getString(1);
			}
			resultSet.close();
			stmt.close();
			// prevent closing twice
			stmt = null;
		}
		catch (Exception e)
		{
			throw new GTPException("Error while retrieving account status for account: " + acctNo, e);
		}
		finally
		{
			Utils.closeResources(connection, stmt, resultSet);
		}
		return actFlag;
	}

	public static String fetchAdditionalField(TransactionProductFile file, String fieldName)
	{
		String fieldValue = "";
		if (null != file.getTransactionProduct().getObjectData())
		{
			BulkField field = file.getTransactionProduct().getObjectData().getField(fieldName);
			if (null != field)
			{
				fieldValue = field.getStringValue();
			}
		}
		return fieldValue;
	}

	public static String getCreditAvailableBankDetails(Bank creditAvailableBank,
			String creditAvailableType)
	{
		if (!StringUtils.isEmpty(creditAvailableType) && !"99".equals(creditAvailableType))
		{
			String name = Localization.getCodeData("en", "*", "*", "C098", creditAvailableType);
			StringBuilder xmlString = new StringBuilder();
		    // This code needs to be changed later after TICC changes (we need to send code here, not name).
			xmlString.append("<" + "name" + ">")
					.append(ConvertTools.normalizeExportedXML(name))
					.append("</" + "name" + ">");
			return xmlString.toString();
		}
		else
		{
			return creditAvailableBank.toExportedXML();
		}

	}

	public static boolean checkSubProductCodeForIU(String subProductCode)
	{
		boolean isApplicableSubProdCode = false;
		if (StringUtils.isNotBlank(subProductCode)
				&& (BusinessCodes.N047_DEMAND_GUARANTEE.equals(subProductCode)
						|| BusinessCodes.N047_STANDBY.equals(subProductCode)
							|| BusinessCodes.N047_DEPENDENT_UNDERTAKING.equals(subProductCode)))
		{
			isApplicableSubProdCode = true;
		}
		return isApplicableSubProdCode;
	}
	
	public static List<String> getSubsidiariesIDs(int userID, String entitlementCode, boolean flag)
	{
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		List<String> subsidiaryIDs = new ArrayList<String>();
		try
		{
			con = PoolBrokerService.getConnection();
			if (flag) {
				pstmt = con.prepareStatement(SQL_GET_USER_SUBSIDIARY);
			} else {
				pstmt = con.prepareStatement(SQL_GET_USER_SUBSIDIARY_TNX);
			}
			pstmt.setInt(1, userID);
			pstmt.setString(2, entitlementCode);
			rs = pstmt.executeQuery();
			while (rs.next())
			{
				subsidiaryIDs.add(rs.getString(1));
			}
			pstmt.close();
			pstmt = null;
		}
		catch (Exception e)
		{
			LOG.error("User ID unavailable ", e);
		}
		finally
		{
			Utils.closeResources(con, pstmt, rs);
		}
		return subsidiaryIDs;
	}
	
	public static List<String> getSubsidiariesCodes(int userID, String entitlementCode, boolean flag)
	{
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		List<String> subsidiaryCodes = new ArrayList<String>();
		try
		{
			con = PoolBrokerService.getConnection();
			if (flag) {
				pstmt = con.prepareStatement(SQL_GET_USER_SUBSIDIARY_CODE);
			} else {
				pstmt = con.prepareStatement(SQL_GET_USER_SUBSIDIARY_TNX_CODE);
			}
			pstmt.setInt(1, userID);
			pstmt.setString(2, entitlementCode);
			rs = pstmt.executeQuery();
			while (rs.next())
			{
				subsidiaryCodes.add(rs.getString(1));
			}
			pstmt.close();
			pstmt = null;
		}
		catch (Exception e)
		{
			LOG.error("User ID unavailable ", e);
		}
		finally
		{
			Utils.closeResources(con, pstmt, rs);
		}
		return subsidiaryCodes;
    }
	/**
	 * Returns a Date and Time with timezone on string format.
	 *
	 * @return java.lang.String
	 * @param java.lang.String date - date param contain that value which will format
	 * @param java.lang.String parseFormat - parseFormat param contain that format which date param already defined
	 * @param java.lang.String format - format param contain that required return format.
	 * @param com.misys.portal.security.GTPUser
	 */
	public static String formatDateAndTime(String date,String parseFormat,String format,GTPUser user) {
		if(date != null && !date.isEmpty() && format != null && !format.isEmpty()) {
			SimpleDateFormat out = new SimpleDateFormat(format);
			if(user != null) {
				String userBankTimeZone = String
							.valueOf(user.getTemp(TechnicalResourceProvider.USER_BANK_TIME_ZONE));
				String timeZoneId = ((user != null) && (userBankTimeZone != null)) ? userBankTimeZone
						: DefaultResourceProvider.TIMEZONE;
				out.setTimeZone(TimeZone.getTimeZone(timeZoneId));
			}
			try {
				Date d = new SimpleDateFormat(parseFormat).parse(date);
				return out.format(d);
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		return null;
	}
	/**
	 * Gets base currency from RunData
	 * 
	 * @param runData
	 * @return
	 * @throws GTPException
	 */
	public static String getBaseCurrency(RunData runData) throws GTPException
	{
		GTPCompany company = null;
		GTPUser user = (GTPUser) runData.getUser();
		String bankBaseCurrency = "";
		try
		{
			company = GTPSecurity.getCompany(user.getCompany_abbv_name());
			if(DefaultResourceProvider.CUSTOMER_COUNTERPARTY_TYPE_LIST.contains(user.getCompanyType())) {
				
				if (GTPSecurity.isGroupCustomer(user))
				{
					String bankAbbvName = user.getOwnerBankAbbvname();
					GTPCompany companyDetails = GTPSecurity.getCompany(bankAbbvName);
					bankBaseCurrency = companyDetails.getBase_cur_code();
				}
				else
				{
					CompanySet bankSet = GTPSecurity.getRelations(company);
					Iterator itr = bankSet.elements();
					if (itr.hasNext())
					{
						GTPCompany bank = (GTPCompany) itr.next();
						bankBaseCurrency = StringUtils.isNotBlank(bank.getBase_cur_code())
								? bank.getBase_cur_code() : "";
					}
				}
			} else {
				bankBaseCurrency = company.getBase_cur_code();
			}
			return bankBaseCurrency;
		}
		catch (GTPException e)
		{
			throw new GTPException(runData, "Error in fetching base currency details : " + e.getMessage(), e);
		}
	}
	
	public static String getAccountTypeFromAccountId(String accountId) throws GTPException
	{
		LOG.debug("entered into getAccountTypeFromAccountId(String accountId) method");
		StringBuilder query = new StringBuilder();
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		String acctType = null;
		query.append(" select account_type from ")
				.append("GTP_ACCOUNT");
		query.append(" where account_id = ?");
		try
		{
			con = PoolBrokerService.getConnection();
			stmt = con.prepareStatement(query.toString());
			stmt.setString(1, accountId);
			rset = stmt.executeQuery();
			if (rset.next())
			{
				acctType = rset.getString("account_type");
			}
		}
		catch (SQLException ex)
		{
			LOG.error("Error while retreiving account type ", ex);
		}
		catch (Exception e)
		{
			throw new GTPException(e.getMessage(), e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
		LOG.debug("exited getAccountType(String accountNo) method");
		return acctType;
	}
	
	/**
	 * Retursn default entity mandatory check configuration
	 * @param compId
	 * @param abbvname
	 * @return
	 * @throws GTPException
	 */
	public static String getDefaultEntityMandatoryCheck(Integer compId, String abbvname) throws GTPException{
		String isDefaultEntityMandatory = "N";
		try {
			ParameterKey paramKeys = new ParameterKey();
			paramKeys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
			paramKeys.setCompany_id(compId);
			paramKeys.setParm_id(Parameters.DEFAULT_ENTITY_MANDATORY);
			paramKeys.addKey(ParameterKey.PARAMETER_KEY_1, abbvname);
		
			List<ParameterData> paramDataList= ParameterData.retrieveBestMatchParameterSet(paramKeys);
			if (!paramDataList.isEmpty()) {
				isDefaultEntityMandatory = paramDataList.get(0).getData(ParameterData.PARAMETER_DATA_1);
				return isDefaultEntityMandatory;
			}
		} catch (GTPException e) {
			LOG.error("Error while fetching param data for p711 from cache ", e);
		}
		return isDefaultEntityMandatory;
	}
	
	/**
	 * Check for single accounts multiple entity for grouping accounts and entities in listing screens
	 * @param runData
	 * @return
	 */
	public static boolean checkForSingleAccountMultipleEntity(RunData runData) {
		String channel = runData.getParameters().getString(RestAPIConstants.REST_API_CHANNEL_CONSTANT);
		boolean issingleAccountMultipleEntityEnabled = false;
		GTPUser user = (GTPUser) runData.getUser();
		if(null!=channel && "restAPI".equals(channel) && !user.getEntities().isEmpty() && user.getEntities().size()>1) {
			String bankAbbvName;
			try {
				bankAbbvName = Utils.getBankAbbvName(runData);
				String defaultEntityMandatoryConfig = Utils.getDefaultEntityMandatoryCheck(user.getCompanyId(), bankAbbvName);
				if(RestAPIConstants.DEFAULT_ENTITY_CONFIGURED.equals(defaultEntityMandatoryConfig)) {
					issingleAccountMultipleEntityEnabled = true;
				}
			} catch (GTPException e) {
				LOG.error("Error while fetching param data for p711 from cache ", e);
			}
		}
		
		return issingleAccountMultipleEntityEnabled;
	}
	
	/**
	 * 
	 * @param beneGroupId
	 * @param list of accounts linked to beneficiary
	 * @return
	 */
	public static List<String> getAccountLinkedToBeneGroup(String beneGroupId)
	{
		Connection connection = null;
		PreparedStatement statement = null;
		ResultSet resultSet = null;
		List<String> accountList = new ArrayList();
		
		try
		{
			connection = PoolBrokerService.getConnection();
			StringBuilder query = new StringBuilder();
			query.append(BENE_ACCOUNTS_BY_GROUP);
			LOG.debug("Fetching accounts linked to bene: " + query.toString());
			statement = connection.prepareStatement(query.toString());
			statement.setString(1, beneGroupId);
			statement.setString(2, beneGroupId);
			resultSet = statement.executeQuery();

			while (resultSet.next())
			{
				String result = resultSet.getString(1);
				accountList.add(result);
			}
				
		}
		catch (Exception e)
		{
			LOG.error("Error while fetching accounts linked to bene ", e);
		}
		finally
		{
			Utils.closeResources(connection, statement, resultSet);
		}
		return accountList;
	}
	
	/**
	 * 
	 * @param userID
	 * @param accountNo
	 * @param list of entities linked to account
	 * @return
	 */
	public static List<String> getEntitiesLinkedToAccount(GTPUser user, String accountNo, String currency)
	{
		Connection connection = null;
		PreparedStatement statement = null;
		ResultSet resultSet = null;
		List<String> entityList = new ArrayList();
		
		try
		{
			connection = PoolBrokerService.getConnection();
			StringBuilder query = new StringBuilder();
			query.append(USER_ACCOUNTS_ENTITY_LINKAGE);
			LOG.debug("Fetching accountslinked to entity: " + query.toString());
			statement = connection.prepareStatement(query.toString());
			statement.setString(1, accountNo);
			statement.setString(2, currency);
			statement.setString(3, user.getIdAsString());
			resultSet = statement.executeQuery();

			while (resultSet.next())
			{
				String result = resultSet.getString(2);
				if(StringUtils.isNotBlank(result)) {
					entityList.add(result);
				}
			}
				
		}
		catch (Exception e)
		{
			LOG.error("Error while fetching entities linked to an account ", e);
		}
		finally
		{
			Utils.closeResources(connection, statement, resultSet);
		}
		return entityList;
	}
	public static List<Node> extractListofXmlNodeFromXPath(Node document, String xpathString)
			throws GTPException
	{
		List values = new ArrayList();
		try
		{
			// create an XPathFactory
			XPathFactory xFactory = XPathFactory.newInstance();
			LOG.info("Created XPathFactory");
			if (xFactory != null)
			{
				// create an XPath object
				XPath xpath = xFactory.newXPath();
				LOG.info("Created XPath");
				XPathExpression expr = null;
				// compile the XPath expression
				if (StringUtils.isNotEmpty(xpathString))
				{
					expr = xpath.compile(xpathString);
					LOG.info("Compiled : " + xpathString);
					// run the query and get a nodeset
					Object result = expr.evaluate(document, XPathConstants.NODESET);
					// cast the result to a DOM NodeList
					NodeList nodes = (NodeList) result;
					LOG.info("Fetched node list");
					if (nodes != null)
					{
						for (int i = 0; i < nodes.getLength(); i++)
						{
							values.add(nodes.item(i));
						}
						LOG.info("Extracted node values");
					}
				}
			}
			return values;
		}
		catch (XPathExpressionException e)
		{
			throw new GTPException("can't extract value for " + xpathString, e);
		}
		catch (Exception e)
		{
			throw new GTPException("error extracting value " + xpathString, e);
		}
	}
	
	public static String getDefaultEntityName(String userEntityXml) {
		String defaultEntityName = "";
		StringBuilder xml = new StringBuilder();
		String wellFormedXML;
		xml = xml.append("<root>").append(userEntityXml).append("</root>");
		wellFormedXML = xml.toString();
		try 
		{
			org.w3c.dom.Document doc = XMLUtils.parse(wellFormedXML);
			List<Node> issueDataList = Utils.extractListofXmlNodeFromXPath(doc, "//entity_record");
			for (int i = 0; i < issueDataList.size(); i++)
			{
				Node node = issueDataList.get(i);
				String defaultEntityFlag = Utils.extractXmlTagValueFromXPath(node, "default_entity");
				if(BusinessCodes.N034_YES.equalsIgnoreCase(defaultEntityFlag)) {
					String companyId = Utils.extractXmlTagValueFromXPath(doc, "//company_id");
					String entityAbbvName = Utils.extractXmlTagValueFromXPath(node, "entity_abbv_name");
					Entity entity = new Entity();
					entity.retrieve(companyId, entityAbbvName);
					return entity.getName().getValue();
				}
			}
		} 
		catch (Exception e) 
		{
			LOG.error("Exception Caught in getDataList()", e);
		}
		return defaultEntityName;
	}
	
	public static boolean checkQueryForExistingTransactions(String loadOnCondtionStr,
			String accountNumberStr, String boCustNoFieldStr)
	{
		boolean isValid = true;
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rset = null;
		try
		{
			con = PoolBrokerService.getConnection();
			pstmt = con.prepareStatement(SQL_TRANSACTIONS_COUNT_FOR_TD_WITHDRAWAL_EVENT);
			pstmt.setString(1, accountNumberStr);
			pstmt.setString(2, BusinessCodes.N004_CONTROLLED);
			pstmt.setString(3, BusinessCodes.N004_UNCONTROLLED);
			pstmt.setString(4, boCustNoFieldStr);
			rset = pstmt.executeQuery();
			if (rset.next() && rset.getInt(1) > 0)
			{
				isValid = false;
			}
		}
		catch (Exception e)
		{
			LOG.error("Failed to get uncontrolled or submitted transactions for TD withdrawal ", e);
		}
		finally
		{
			Utils.closeResources(con, pstmt, rset);
		}
		return isValid;
	}
	
	/**
	 * This method gets Entity Abbv Name from Entity name and logged in company Id. returns entity Abbv Name.
	 */
	public static String getEntityAbbvNameFromEntityName(Integer compId, String entityName)
	{
		String entityAbbvName = null;
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		StringBuffer query = new StringBuffer();
		try
		{
			// Get a connection
			con = PoolBrokerService.getConnection();
			query.append("SELECT ABBV_NAME FROM GTP_ENTITY WHERE COMPANY_ID = ?");
			query.append(" AND NAME =? ");
			stmt = con.prepareStatement(query.toString());
			stmt.setInt(1, compId);
			stmt.setString(2, entityName);
			rset = stmt.executeQuery();
			if (rset.next())
			{
				entityAbbvName = rset.getString(1);
			}
		}
		catch (Exception e)
		{
			GTPException.log("Error in closing resource", e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
		return entityAbbvName;
	}
	
	/**
	 * This method gets company data based on fields defined for the Reports encryption.
	 */
	public static String getSchedulerReportsEncryptionAttribute(List<String> attribs, Integer compId)
	{
		StringBuffer encryptedString = new StringBuffer();
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		StringBuffer query = new StringBuffer();
		try
		{
			// Get a connection
			con = PoolBrokerService.getConnection();
			StringBuffer columns = new StringBuffer();
			attribs.forEach(x -> columns.append(x).append(","));
			query.append("SELECT ");
			query.append(columns.substring(0, columns.length() - 1));
			query.append(" FROM GTP_COMPANY WHERE COMPANY_ID = ?");
			stmt = con.prepareStatement(query.toString());
			stmt.setInt(1, compId);
			rset = stmt.executeQuery();
			if (rset.next())
			{
				for(int i = 1; i <= attribs.size(); i++)
				{
					encryptedString.append(rset.getString(i));
				}
			}
		}
		catch (Exception e)
		{
			GTPException.log("Error in getting company attributes", e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
		return encryptedString.toString().toUpperCase();
	}
	
	/**
	 * Get the reference for CN when bo_ref_id is given
	 *
	 * @param boRefId
	 * @return String
	 * @throws Exception
	 */
	public static String getReferenceByBORef(String refId, String productCode) throws GTPException
	{
		LOG.info("Start - getReferenceByBORef method.");
		StringBuilder query = new StringBuilder();
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		String reference = "";
		if (refId != null && productCode != null && productCode.length() == 2)
		{
			query.append("SELECT ");
			query.append(getColumnFromProductCode(productCode.toUpperCase()));
			query.append(" FROM GTP_PRODUCT_");
			query.append(productCode.toUpperCase());
			query.append(" WHERE bo_ref_id = ?");
			try
			{
				con = PoolBrokerService.getConnection();
				stmt = con.prepareStatement(query.toString());
				stmt.setString(1, refId);
				rset = stmt.executeQuery();
				if (rset.next())
				{
					reference = rset.getString(1);
				}
			}
			catch (SQLException e)
			{
				throw new GTPException(e.getMessage(), e);
			}
			catch (Exception e)
			{
				throw new GTPException(e.getMessage(), e);
			}
			finally
			{
				Utils.closeResources(con, stmt, rset);
			}
		}

		LOG.info("End - getReferenceByBORef method.");

		return reference;
	}

	/**
	 * Return reference column for ProductCode
	 */
	private static String getColumnFromProductCode(String productCode)
	{
		String column = null;
		if (StringUtils.isNotEmpty(productCode) && productCode.length() == 2  && StringUtils.equals(productCode, BusinessCodes.N001_CN ))
		{
			column = "SELLER_REFERENCE";
		}
       return column;
	}

	/**
	 * Retursn default entity mandatory check configuration
	 * @param compId
	 * @param abbvname
	 * @return
	 * @throws GTPException
	 */
	public static boolean getMenuConfiguration(Integer compId, String abbvname) throws GTPException{
		boolean isMenuConfigured = false;
		try {
			ParameterKey paramKeys = new ParameterKey();
			paramKeys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
			paramKeys.setCompany_id(compId);
			paramKeys.setParm_id(Parameters.MENU_NAVIGATION);
			paramKeys.addKey(ParameterKey.PARAMETER_KEY_1, abbvname);
		
			List<ParameterData> paramDataList= ParameterData.retrieveBestMatchParameterSetFromCache(paramKeys);
			if (!paramDataList.isEmpty()) {
				isMenuConfigured = (paramDataList.get(0).getData(ParameterData.PARAMETER_DATA_1).equalsIgnoreCase("Y")) ? true:false;
				return isMenuConfigured;
			}
		} catch (GTPException e) {
			LOG.error("Error while fetching param data for p711 from cache ", e);
		}
		return isMenuConfigured;
	}
	
	/**
	 * Retrieves KEY_2 value from GTP_PARAM_DATA for P987
	 * 
	 * @param paramId
	 * @param AccountStatementPdf
	 * @return String
	 * @throws GTPException
	 */
	
	public static String getDownloadStatementLimit(Integer compId, String abbvname) throws GTPException
	{
		String limit =null;
		try {
			ParameterKey paramKeys = new ParameterKey();
			paramKeys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
			paramKeys.setCompany_id(compId);
			paramKeys.addKey(ParameterKey.PARAMETER_KEY_1, abbvname);
			paramKeys.setParm_id(Parameters.STATEMENT_LIMIT);
			List<ParameterData> paramDataList= ParameterData.retrieveBestMatchParameterSetFromCache(paramKeys);
			if (!paramDataList.isEmpty()) {
				limit = paramDataList.get(0).getData(ParameterData.PARAMETER_DATA_1);
				return limit;
			}
		} catch (GTPException e) {
			LOG.error("Error while fetching param data for P770 from cache ", e);
	    }
		return limit;
    }

	/**
	 * Retursn default entity mandatory check configuration
	 * @param compId
	 * @param abbvname
	 * @return
	 * @throws GTPException
	 */
	public static String getConfidentialPayments(Integer compId, String abbvname) throws GTPException{
		String confidentialflag = TechnicalResourceProvider.EMPTY_STRING;
		try {
			ParameterKey paramKeys = new ParameterKey();
			paramKeys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
			paramKeys.setCompany_id(compId);
			paramKeys.setParm_id(Parameters.CONFIDENTIAL_PAYMENTS);
			paramKeys.addKey(ParameterKey.PARAMETER_KEY_1, abbvname);
		
			List<ParameterData> paramDataList= ParameterData.retrieveBestMatchParameterSetFromCache(paramKeys);
			if (!paramDataList.isEmpty()) {
				confidentialflag = paramDataList.get(0).getData(ParameterData.PARAMETER_DATA_1);
				return confidentialflag;
			}
		} catch (GTPException e) {
			LOG.error("Error while fetching param data for P770 from cache ", e);
		}
		return confidentialflag;
	}

	public static String addPlaceHoldersForMultiInputs(int size)
	{
		StringBuilder builder = new StringBuilder();
		for( int i = 0 ; i < size; i++ ) {
		    builder.append("?,");
		}
		builder.deleteCharAt( builder.length() -1 ).toString();
		return builder.toString();
	}

	public static String getScreenName(String productCode)
	{String screenName = null;
	if (!StringUtils.isEmpty(productCode) && DefaultResourceProvider.isSwift2019Enabled())
	{
		if (BusinessCodes.N001_BG.equals(productCode))
		{
			productCode = BusinessCodes.N001_IU;
		}
		else if (BusinessCodes.N001_BR.equals(productCode))
		{
			productCode = BusinessCodes.N001_RU;
		}

	}
		screenName = TechnicalResourceProvider.getTechnicalResource(
				productCode.toUpperCase() + "_SCREEN");
		
	return screenName;
	}
	
	
	public static BeneficiariesService getBeneficiariesServiceInstance() {
		return (BeneficiariesService) TurbineServices.getInstance().getService(Beneficiary.SERVICE_NAME);
	}
	
	public static CDPService getCDPServiceInstance() {
		return (CDPService) TurbineServices.getInstance().getService(Beneficiary.CDP_SERVICE_NAME);
	}

	public static String getFCMBeneBusinessCodeBasedOnStatCode(String beneStatCode) {
		String statCode = "";
		if (beneStatCode != null && !beneStatCode.isEmpty()) {
			if(beneStatCode.contains("-")) {
				statCode = beneStatCode.toUpperCase().replace("-", "_");
			} else {
				statCode = beneStatCode.trim().toUpperCase().replace(" ", "_");
			}
		} else {
			return null;
		}

		switch (statCode) {
		case "NEW":
			return "01";
		case "NEW_REJECTED":
			return "02";
		case "APPROVED":
			return "03";
		case "SUSPENDED":
			return "04";
		case "MODIFIED":
			return "05";
		case "SUSPEND_REQUEST":
			return "06";
		case "ENABLE_REQUEST":
			return "07";
		case "SUSPEND_REQUEST_REJECTED":
			return "08";
		case "ENABLE_REQUEST_REJECTED":
			return "09";
		case "SUBMITTED":
			return "10";
		case "MODIFIED_REJECTED":
			return "11";
		case "MODIFIED_SUBMITTED":
			return "12";
		}

		return null;
	}
	
	public static String getFCMPaymentsBusinessCodeBasedOnStatCode(String paymentsStatCode) {
		String statCode = "";
		if (paymentsStatCode != null && !paymentsStatCode.isEmpty()) {
			if(paymentsStatCode.contains("-")) {
				statCode = paymentsStatCode.toUpperCase().replace("-", "_");
			} else {
				statCode = paymentsStatCode.trim().toUpperCase().replace(" ", "_");
			}
		} else {
			return null;
		}
		switch (statCode) {
		case "DRAFT":
			return "01";
		case "PENDING_MY_APPROVAL":
			return "02";
		case "PENDING_APPROVAL":
			return "03";
		case "PENDING_SUBMIT":
			return "04";
		case "PENDING_SEND":
			return "05";
		case "REJECTED":
			return "06";
		case "SENT_TO_BANK":
			return "07";
		case "DELETED":
			return "08";
		case "DEBITED":
			return "09";
		case "DEBIT_FAILED":
			return "10";
		case "RETURNED":
			return "11";
		case "STOPPED":
			return "12";
		case "STOP_PAYMENT_FOR_AUTH":
			return "13";
		case "STOP_PAYMENT_FAILED":
			return "14";
		case "REVERSAL_FOR_AUTH":
			return "15";
		case "REVERSAL_REQUEST_SENT":
			return "16";
		case "PAID":
			return "17";
		case "STOP_PAYMENT_SENT":
			return "18";
		case "PENDING_REPAIR":
			return "19";
		case "PARTIALLY_REJECTED":
			return "20";
		case "PENDING_MY_VERIFICATION":
			return "21";
		case "PENDING_VERIFICATION":
			return "22";
		case "VERIFIER_REJECTED":
			return "23";
		case "PARTIALLY_VERIFIED":
			return "24";
		case "VERIFIED":
			return "25";
		case "CANCELLED":
			return "26";
		case "FOR_CANCEL_APPROVE":
			return "27";
		case "CANCEL_REQUESTED":
			return "28";
		case "IN_PROCESS":
			return "29";
		case "PROCESSED":
			return "30";
		case "FAILED":
			return "31";
		case "TECHNICAL_RETURN":
			return "32";
		case "WAREHOUSED":
			return "33";
		case "STALE":
			return "34";
		case "PRINTED":
			return "35";
		case "MIXED":
			return "36";
		case "IN_PROGRESS":
			return "37";
		}

		return null;
	}

	public static PaymentsService getPaymentsServiceInstance()
	{
		return (PaymentsService) TurbineServices.getInstance().getService(Payments.SERVICE_NAME);
	}
	
	public static HttpStatus getHttpStatus(String errorCode)
	{
		HttpStatus httpstatus = HttpStatus.BAD_REQUEST;
		switch (errorCode)
		{
			case _200:
				httpstatus = HttpStatus.OK;
				break;
			case _201:
				httpstatus = HttpStatus.CREATED;
				break;
			case _400:
				httpstatus = HttpStatus.BAD_REQUEST;
				break;
			case _401:
				httpstatus = HttpStatus.UNAUTHORIZED;
				break;
			case _403:
				httpstatus = HttpStatus.FORBIDDEN;
				break;
			case _404:
				httpstatus = HttpStatus.NOT_FOUND;
				break;
			case _500:
				httpstatus = HttpStatus.INTERNAL_SERVER_ERROR;
				break;
		}
		return httpstatus;
	}
	
	public static String convertArabicToEnglishNumber(String num)
	{
		Locale locale = Locale.forLanguageTag("ar-u-nu-arab");
		NumberFormat numberFormat = NumberFormat.getNumberInstance(locale);

		String formattedNumber = num.replace(numberFormat.format(1), "1")
				.replace(numberFormat.format(2), "2")
				.replace(numberFormat.format(3), "3")
				.replace(numberFormat.format(4), "4")
				.replace(numberFormat.format(5), "5")
				.replace(numberFormat.format(6), "6")
				.replace(numberFormat.format(7), "7")
				.replace(numberFormat.format(8), "8")
				.replace(numberFormat.format(9), "9")
				.replace(numberFormat.format(0), "0");

		return formattedNumber;
	}
	
	public static boolean getAmountConfiguration(String currency, GTPUser user)
	{
		boolean isAmountConfigured = false;
		String bankAbbvName = DEFAULT_BANK;
		String amtFormat = "";
		if (user != null)
		{
			bankAbbvName = retrieveBankAbbvName(user);
			amtFormat = user.getAmtFormat();
		}

		if (!StringUtils.isEmpty(amtFormat) && amtFormat != null)
		{
			isAmountConfigured = amtFormat.equalsIgnoreCase("2") ? true : false;
			return isAmountConfigured;
		}
		else
		{
			try
			{
				ParameterKey paramKeys = new ParameterKey();
				paramKeys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
				paramKeys.setCompany_id(ParameterKey.KEY_NOT_SET);
				paramKeys.setParm_id(Parameters.AMOUNT_FORMAT);
				paramKeys.addKey(ParameterKey.PARAMETER_KEY_1, bankAbbvName);
				paramKeys.addKey(ParameterKey.PARAMETER_KEY_2, currency);

				List<ParameterData> paramDataList = ParameterData
						.retrieveBestMatchParameterSetFromCache(paramKeys);
				if (!paramDataList.isEmpty())
				{
					isAmountConfigured = (paramDataList.get(0)
							.getData(ParameterData.PARAMETER_DATA_1)
							.equalsIgnoreCase("2")) ? true : false;
					return isAmountConfigured;
				}
			}
			catch (GTPException e)
			{
				LOG.error("Error while fetching param data for P808 from cache ", e);
			}
		}
		return isAmountConfigured;
	}

	public static boolean isStandbyRefId(String product_code, String ref_id) {
		boolean isStandby = false;
		if ((ref_id != null) && !("".equals(ref_id))) {
			if (ref_id.indexOf(product_code) == -1 && (ref_id.indexOf("SI") == 0 || ref_id.indexOf("SR") == 0)){
				isStandby = true;
			}
		}	
		return isStandby;
	}
	public static String TimeRecurrenceFromDB(String BankAbbvName) throws GTPException
	{
		Connection con = null;
		PreparedStatement timezonestmt = null;
		ResultSet resultSet = null;
		String hrs;
		String mins;
		String timeRecurrence = "";
		try
		{
			con = PoolBrokerService.getConnection();
			PoolBrokerService.getDBAdapter();
			StringBuilder query = new StringBuilder();
			query.append("SELECT DATA_1, DATA_2 FROM GTP_PARAM_DATA WHERE PARM_ID = ? AND KEY_1 = ?");
			timezonestmt = con.prepareStatement(query.toString());
			timezonestmt.setString(1, Parameters.TIME_RECURRENCE);
			timezonestmt.setString(2, BankAbbvName);
			resultSet = timezonestmt.executeQuery();
			if (resultSet.next())
				{
					timeRecurrence = "";
					hrs = resultSet.getString(1);
					mins = resultSet.getString(2);
					timeRecurrence = hrs + ":" + mins;
				} else {
					timeRecurrence = "12:00";
				}
			return timeRecurrence;
			}
			catch (Exception e)
			{
				LOG.error("Error while retreiving Time Recurrence from DB");
				throw new GTPException("Error while retreiving Time Recurrence from DB", e);
			}
			finally
			{
				Utils.closeResources(con, timezonestmt, resultSet);
			}
	}
	
	

	/**
	 * @param document
	 * @param xpathRefString
	 * @param xpathOSReayAmtString
	 * @return
	 * @throws GTPException
	 */
	public static Map<String, BigDecimal> extractListofRefIdOsRepayAmtValFromPath(Node document, String xpathRefString, String xpathOSReayAmtString ,RunData data)
			throws GTPException
	{
		ArrayList<String> refIdvalues = new ArrayList();
		ArrayList<BigDecimal> amtValueList =  new ArrayList<>();
		try
		{
			// create an XPathFactory
			Map<String, BigDecimal> refAmtValMap = new HashMap<String, BigDecimal>();
			XPathFactory xFactory = XPathFactory.newInstance();
			LOG.info("Created XPathFactory");
			if (xFactory != null)
			{
				// create an XPath object
				XPath xpath = xFactory.newXPath();
				LOG.info("Created XPath");
				XPathExpression expr = null;
				// compile the XPath expression
				if (StringUtils.isNotEmpty(xpathRefString))
				{
					expr = xpath.compile(xpathRefString);
					LOG.info("Compiled : " + xpathRefString);
					// run the query and get a nodeset
					Object result = expr.evaluate(document, XPathConstants.NODESET);
					// cast the result to a DOM NodeList
					NodeList nodes = (NodeList) result;
					LOG.info("Fetched node list");
					if (nodes != null)
					{
						for (int i = 0; i < nodes.getLength(); i++)
						{
							refIdvalues.add(nodes.item(i).getNodeValue());
						}
						LOG.info("Extracted node values");
					}
				}
			}
			if (xFactory != null)
			{
				// create an XPath object
				XPath xpath = xFactory.newXPath();
				LOG.info("Created XPath");
				XPathExpression expr = null;
				// compile the XPath expression
				if (StringUtils.isNotEmpty(xpathOSReayAmtString))
				{
					expr = xpath.compile(xpathOSReayAmtString);
					LOG.info("Compiled : " + xpathOSReayAmtString);
					// run the query and get a nodeset
					Object result = expr.evaluate(document, XPathConstants.NODESET);
					// cast the result to a DOM NodeList
					NodeList nodes = (NodeList) result;
					LOG.info("Fetched node list");
					if (nodes != null)
					{
						for (int i = 0; i < nodes.getLength(); i++)
						{
							BigDecimal osRepayAmt = ConvertTools.stringAmountToBigDecimal(nodes.item(i).getNodeValue(), data);
							amtValueList.add(osRepayAmt);
						}
						LOG.info("Extracted node values");
					}
				}
			}
			int listSize = refIdvalues.size();
			for(int i=0; i<listSize; i++)
			{
				refAmtValMap.put(refIdvalues.get(i), amtValueList.get(i));
			}
			return refAmtValMap;
		}
		catch (XPathExpressionException e)
		{
			throw new GTPException("can't extract value for refId's and OS Repay Amt" , e);
		}
		catch (Exception e)
		{
			throw new GTPException("error extracting value for refId's and OS Repay Amt", e);
		}
	}
	
   public static BigDecimal calculateUtilizedAmount(String cnAmt, String cnBalanceAmt)
	{	
		BigDecimal cnAmount = ConvertTools.stringAmountToBigDecimal(cnAmt, Utils.ENGLISH_LANGUAGE);
		BigDecimal cnBalanceAmount = ConvertTools.stringAmountToBigDecimal(cnBalanceAmt, Utils.ENGLISH_LANGUAGE);
		BigDecimal cn_utilized_amt =  cnAmount.subtract(cnBalanceAmount);
		return cn_utilized_amt;		
	}
	
	public static String calculateUtilizationStatus(String cnAmt, String cnBalanceAmt)
	{	
		BigDecimal cnAmount = ConvertTools.stringAmountToBigDecimal(cnAmt, Utils.ENGLISH_LANGUAGE);
		BigDecimal cnBalanceAmount = ConvertTools.stringAmountToBigDecimal(cnBalanceAmt, Utils.ENGLISH_LANGUAGE);
		BigDecimal cnUtilizedAmount =  cnAmount.subtract(cnBalanceAmount);
		String utilizationStatus = null;	
		if (cnUtilizedAmount.compareTo(BigDecimal.ZERO) == 0) { 
			utilizationStatus = BusinessCodes.N098_UNUTILIZED;
		}  else if((cnUtilizedAmount).compareTo(cnAmount) == 0) {
			utilizationStatus = BusinessCodes.N098_FULLY_UTILIZED;
		} else {
			utilizationStatus = BusinessCodes.N098_PARTIALLY_UTILIZED;
		}
		
		return utilizationStatus;
	}
	
	public static String setFinanceRequestedFlag(String tnx_type_code, String tnx_stat_code, String finance_requested_flag)
	{
		if (BusinessCodes.N002_FINANCE.equals(tnx_type_code) && BusinessCodes.N004_ACKNOWLEDGED.equals(tnx_stat_code)){
			return BusinessCodes.N086_YES;
		}
		return finance_requested_flag;
	}
	
	/**
	 * @param xmlNarrativeValue
	 * @return
	 * @throws GTPException
	 */
	public static String getFormattedNarrativeDataFromXML(String xmlNarrativeValue) {
		if(StringUtils.isNotEmpty(xmlNarrativeValue)) {
			try {
				boolean isValidXml = true;
				DocumentBuilder docBuilder = XMLUtils.getDocumentBuilderFactory().newDocumentBuilder();
				try {
					docBuilder.parse(new InputSource(new StringReader("<root>"+xmlNarrativeValue+"</root>")));
				} catch (SAXException | IOException e) {
					isValidXml = false;
					LOG.info("xml format is not proper : {}", xmlNarrativeValue);
				}
				if(isValidXml) {
					return Utils.getNarrativeFormatted(xmlNarrativeValue);
				} else {
					return xmlNarrativeValue;
				}
			} catch (ParserConfigurationException e) {
				LOG.error("xml format is not proper : {}", xmlNarrativeValue);
				return xmlNarrativeValue;
			}
		}
		return xmlNarrativeValue;
	}
	
	private static String getNarrativeFormatted(String xmlNarrativeValue) {
		StringBuilder newNarrativeText = new StringBuilder();
		if (xmlNarrativeValue.startsWith("<issuance>")) {
			String issuanceXml = StringUtils.substringBefore(xmlNarrativeValue, "<amendments>");
			String issueanceNarrativeText = Utils.extractXmlTagValue(issuanceXml, "text");
			if(StringUtils.isNotEmpty(issueanceNarrativeText)) {
				newNarrativeText.append("Issuance - ");
				newNarrativeText.append(issueanceNarrativeText);
			}
		}
		if (xmlNarrativeValue.contains("<amendments>")) {
			if (StringUtils.isNotEmpty(newNarrativeText.toString())) {
				newNarrativeText.append("\n\n");
			}
			Utils.getAmendmentNarrative(xmlNarrativeValue, newNarrativeText);
		}
		if(StringUtils.isNotEmpty(newNarrativeText.toString())) {
			return newNarrativeText.toString();
		}
		else if (!(xmlNarrativeValue.startsWith("<issuance>")) && !(xmlNarrativeValue.contains("<amendments>"))) {
			return xmlNarrativeValue;
		}
		else {
			return null;
		}
	}
	
	private static String getAmendmentNarrative(String xmlNarrativeValue, StringBuilder narrativeText) {
		StringBuilder newNarrativeText = new StringBuilder();
		String amendmentXml;
		if (xmlNarrativeValue.contains("<issuance>")) {
			amendmentXml = StringUtils.substringAfter(xmlNarrativeValue, "</issuance>");
		} else {
			amendmentXml = xmlNarrativeValue;
		}
		Document amendNarrativeXml;
		try {
			DocumentBuilder docBuilder = XMLUtils.getDocumentBuilderFactory().newDocumentBuilder();
			amendNarrativeXml = docBuilder
					.parse(new InputSource(new StringReader(amendmentXml)));
			// amendmentsList will get the list of amendment tags.
			NodeList amendmentsList = XMLUtils.extractNodesFromXPath(amendNarrativeXml, "//amendments/amendment");
			for (int temp = 0; temp <= amendmentsList.getLength() - 1; temp++) {
				// creating each datum element and attaching to data
				Node node = amendmentsList.item(temp);
				if (node.getNodeType() == Node.ELEMENT_NODE) {
					Element eElement = (Element) node;
					// get sequence for each amendment to append in report data.
					String amendmentSquence = eElement.getElementsByTagName("sequence").item(0).getTextContent();
					// pass list of datam for iterating.
					NodeList datumNodesList = eElement.getElementsByTagName("datum");
					String amendNarrativeText = Utils.createAndAppendDatumElement(datumNodesList, amendmentSquence, narrativeText);
					if (StringUtils.isNotEmpty(newNarrativeText.toString())) {
						newNarrativeText.append("\n\n");
					}
					newNarrativeText.append(amendNarrativeText);
				}
			}
			return narrativeText.toString();
		} catch (ParserConfigurationException | SAXException | IOException | GTPException e) {
			LOG.error("xml format is not proper : {}", xmlNarrativeValue);
			return narrativeText.toString();
		}
	
	}
	
	private static String createAndAppendDatumElement(NodeList datamList, String amendmentSquence, StringBuilder narrativeText) {
		StringBuilder amendNarrativeText = new StringBuilder("");
		for (int temp = 0; temp <= datamList.getLength() - 1; temp++) {// creating each datum element and attaching to
																		// data
			Node node = datamList.item(temp);
			if (node.getNodeType() == Node.ELEMENT_NODE) {
				if (temp > 0) {
					amendNarrativeText.append("\n\n");
				}
				String operation = ((Element) node).getElementsByTagName("verb").item(0).getTextContent();
				String textValue = ((Element) node).getElementsByTagName("text").item(0).getTextContent();
				if("REPALL".equals(operation)) {
					narrativeText.setLength(0);
				}
				if(StringUtils.isEmpty(amendNarrativeText.toString()) && StringUtils.isNotEmpty(textValue)) {
					amendNarrativeText.append("Amendment ");
					if (StringUtils.isNotEmpty(amendmentSquence)) {
						amendNarrativeText.append(amendmentSquence);
					}
					amendNarrativeText.append(" - ");
				}
				amendNarrativeText.append("/").append(operation).append("/ ").append(textValue);
				if("REPALL".equals(operation)) {
					amendNarrativeText.append("\n\n");
				}
			}
		}
		narrativeText.append(amendNarrativeText);
		return narrativeText.toString();
	}
	
	public static String removeAmountFormatting(String amount)
	{
		if (amount.contains(" "))
		{
			return amount.replace(" ", "").replace(",", ".");
		}
		else if (amount.contains("٫"))
		{
			return amount.replace("٬", "").replace("٫", ".");
		}
		else if (amount.contains(","))
		{
			return amount.replace(",", "");
		}
		else
		{
			return amount;
		}
	}
	
	public static String getSellerReference(String programCode,String buyerReference,String sellerAbbvName) throws GTPException
	{
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet resultSet = null;
		String sellerReference = "";
		try
		{
			con = PoolBrokerService.getConnection();
			PoolBrokerService.getDBAdapter();
			StringBuilder query = new StringBuilder();
			query.append(GET_SELLER_REFERENCE);
			stmt = con.prepareStatement(query.toString());
			stmt.setString(1, programCode);
			stmt.setString(2, buyerReference);
			stmt.setString(3, sellerAbbvName);
			stmt.setString(4, sellerAbbvName);
			resultSet = stmt.executeQuery();
			if (resultSet.next())
				{
				sellerReference = resultSet.getString(1);
				} 
			return sellerReference;
			}
			catch (Exception e)
			{
				LOG.error("Error while retreiving seller reference DB");
				throw new GTPException("Error while retreiving seller reference from DB", e);
			}
			finally
			{
				Utils.closeResources(con, stmt, resultSet);
			}
	}
	
	/*
	 * This method removes the Issuance or Preceding amendment elements if the current approved amendment is REPALL and store it in the amended_text field of Master Narrative table.
	 * In case of ADD or DELETE it adds the amended text in the amended_text field along with the previous data.
	 */
	public static String updateNarrativeAmendmentText(String existingText, String newText, int newAmdNo, String existingAmendedNarrativeTextValue){
		String finalNarrativeText = null;
		String verb = "";
		
		if(existingText == null || newText == null){
			LOG.debug("Invalid Operation. Existing or new text is null. Returning");
			if(existingAmendedNarrativeTextValue == null) {
				return existingText;
			} else {
				return existingAmendedNarrativeTextValue;
			}
		}
		if(newText != null && newText.contains("</verb>")){	
			verb = StringUtils.substringBetween(newText, "<verb>", "</verb>");
			}
		
		if(newText.contains("</verb>") && StringUtils.equals(verb,"REPALL")){
			StringBuffer newAmendedNarrativeText = new StringBuffer();
			newAmendedNarrativeText.append(newText);
			if (newText.contains("<sequence>") && newText.contains("</sequence>")) {
				String amdNo = StringUtils.substringBetween("<sequence>","</sequence>"); 
				String amdNumberString = StringUtils.substringAfter(newText, "<sequence>");
				if (amdNumberString.startsWith("<")) {
				if (StringUtils.isEmpty(amdNo)) {
					newAmendedNarrativeText.insert(33,newAmdNo);
				}
			   }
			}
			finalNarrativeText = newAmendedNarrativeText.toString();
			return finalNarrativeText;
		}
		else{
			if(existingText.contains("</issuance>") && newText.contains("</issuance>")){
				LOG.debug("Invaid Operation. Issuance text already exist and trying to add again issuing data.");
				return existingText;
			}
			if(existingText.endsWith("</issuance>")) { // if issuance then simply append amendments
				 StringBuffer newNarrativeText = new StringBuffer();
				 newNarrativeText.append(newText);
				if (newText.contains("<sequence>") && newText.contains("</sequence>")) {
					String amdNo = StringUtils.substringBetween("<sequence>","</sequence>");
					String amdNumberString = StringUtils.substringAfter(newText, "<sequence>");
					if (amdNumberString.startsWith("<")) {
					if (StringUtils.isEmpty(amdNo)) {
						newNarrativeText.insert(33, newAmdNo);
					}
					}
				}
				finalNarrativeText = existingText.concat(newNarrativeText.toString());
			}else if(existingText.endsWith("</amendments>")) { // if amendments then append as last element
				
				StringBuffer existingBuffer = new StringBuffer();
				if(existingAmendedNarrativeTextValue == null)
					existingBuffer.append(existingText.replace("</amendments>", ""));
				else 
					existingBuffer.append(existingAmendedNarrativeTextValue.replace("</amendments>", ""));
				
				StringBuffer newBuffer = new StringBuffer();
				newBuffer.append(newText.replace("<amendments>", "")); 
				if (newBuffer.toString().contains("<sequence>") && newBuffer.toString().contains("</sequence>")) {
					String amdNo = StringUtils.substringBetween("<sequence>","</sequence>"); 
					String amdNumberString = StringUtils.substringAfter(newBuffer.toString(), "<sequence>");
					if (amdNumberString.startsWith("<")) {
					if (StringUtils.isEmpty(amdNo)) {
					 newBuffer.insert(21,newAmdNo);
					}
				   }
				}
				
				existingBuffer.append(newBuffer);
				
				finalNarrativeText = existingBuffer.toString();
			}else {
				LOG.debug("Existing text end neither with issuance or amendments");
			}
			return finalNarrativeText;
			}
	}
	
	public static Map<String, String> fetchFileUploadConfig(String productCode, String subProductCode)
			throws GTPBusinessValidationException
	{
		String bankAbbvName = DEFAULT_BANK;
		String subProduct = DEFAULT_PARAM_VALUE;
		if(subProductCode != null) {
			subProduct = subProductCode;
		}
		try
			{
				ParameterKey paramKeys = new ParameterKey();
				paramKeys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
				paramKeys.setCompany_id(ParameterKey.KEY_NOT_SET);
				paramKeys.setParm_id(Parameters.FILE_UPLOAD_CONFIGURATION);
				paramKeys.addKey(ParameterKey.PARAMETER_KEY_1, bankAbbvName);
				paramKeys.addKey(ParameterKey.PARAMETER_KEY_2, productCode);
				paramKeys.addKey(ParameterKey.PARAMETER_KEY_3, subProduct);

				List<ParameterData> paramDataList = ParameterData
						.retrieveBestMatchParameterSetFromCache(paramKeys);
				if (!paramDataList.isEmpty())
				{
					Map<String, String> uploadConfig = new HashMap();
					uploadConfig.put(FILE_UPLOAD_EXTENSIONS, paramDataList.get(0).getData(ParameterData.PARAMETER_DATA_1));
					uploadConfig.put(FILE_UPLOAD_SIZE, paramDataList.get(0).getData(ParameterData.PARAMETER_DATA_2));
					uploadConfig.put(FILE_UPLOAD_LIMIT, paramDataList.get(0).getData(ParameterData.PARAMETER_DATA_3));
					uploadConfig.put(FILE_UPLOAD_NAME_LENGTH, paramDataList.get(0).getData(ParameterData.PARAMETER_DATA_4));
					return uploadConfig;
				}
			}
			catch (GTPException e)
			{
				LOG.error("Error while fetching param data for P810 from cache ", e);
			}
		return null;

	}
	
	/**
	 * MT940 message
	 * Checks whether a Tnx Type has less than 4 char
	 * If Yes append N to the Tnx Type
	 *
	 * @return TnxType
	 */
	public static String acctStatementLineAppendN(String tnxType)
	{
		if(tnxType.length() < 4)
		{
			tnxType = "N" + tnxType;
		}
		return tnxType;
	}
	
	public static void updateCreditAvailBankDetails (StandbyIssuedFile theFile, String language) {
        if (!DefaultResourceProvider.ANGULAR_HOMEPAGE) {
			//save type field
			StringField nameValue = theFile.getCredit_available_with_bank().getName();
			StringField DraweeName = theFile.getDrawee_details_bank().getName();
			StringField type = new StringField(20);
          if(!nameValue.equals(null))
			{
				
				 if((nameValue.toString()).equals(Localization.getGTPString(language,"XSL_PAYMENTDETAILS_CR_AVAIL_WITH_ADVISING_BANK")))
				 {
					 type.setValue("02");
					 theFile.getCredit_available_with_bank().getType().setValue("02");
					 
				 }
				 else if((nameValue.toString()).equals(Localization.getGTPString(language,"XSL_PAYMENTDETAILS_CR_AVAIL_WITH_ISSUING_BANK")))
				 {
					 type.setValue("01");
					 theFile.getCredit_available_with_bank().getType().setValue("01");
					 
				 }
				 else if((nameValue.toString()).equals(Localization.getGTPString(language,"XSL_PAYMENTDETAILS_CR_AVAIL_WITH_ANY_BANK")))
				 {
					 type.setValue("03");
					 theFile.getCredit_available_with_bank().getType().setValue("03");
					 
				 }
				 else
				 {
					 type.setValue(
						StringUtils.isNotEmpty(theFile.getCredit_available_with_bank().getType().getStringValue()) ?
							theFile.getCredit_available_with_bank().getType().getStringValue() : "04"
					 );
					 
					 theFile.getCredit_available_with_bank().getType().setValue(
								StringUtils.isNotEmpty(theFile.getCredit_available_with_bank().getType().getStringValue()) ?
									theFile.getCredit_available_with_bank().getType().getStringValue() : "04"
							 );
				 }
				
			}
			
			if(!DraweeName.equals(null))
			{
				 if((DraweeName.toString()).equals(Localization.getGTPString(language,"XSL_PAYMENTDETAILS_DRAWEE_DETAILS_ISSUING_BANK")))
				 {
					 type.setValue("01");
					 theFile.getDrawee_details_bank().getType().setValue("01");
					 
				 }
				 else if((DraweeName.toString()).equals(Localization.getGTPString(language,"XSL_PAYMENTDETAILS_DRAWEE_DETAILS_ADVISING_BANK")))
				 {
					 type.setValue("02");
					 theFile.getDrawee_details_bank().getType().setValue("02");
					 
				 }
				 else if((DraweeName.toString()).equals(Localization.getGTPString(language,"XSL_PAYMENTDETAILS_DRAWEE_DETAILS_CONFIRMING_BANK")))
				 {
					 type.setValue("04");
					 theFile.getDrawee_details_bank().getType().setValue("04");
					 
				 }
				 else if((DraweeName.toString()).equals(Localization.getGTPString(language,"XSL_PAYMENTDETAILS_DRAWEE_DETAILS_NEGOTIATING_BANK")))
				 {
					 type.setValue("05");
					 theFile.getDrawee_details_bank().getType().setValue("05");
					 
				 }
				 else if((DraweeName.toString()).equals(Localization.getGTPString(language,"XSL_PAYMENTDETAILS_DRAWEE_DETAILS_REIMBURSING_BANK")))
				 {
					 type.setValue("06");
					 theFile.getDrawee_details_bank().getType().setValue("06");
					 
				 }
				 else if((DraweeName.toString()).equals(Localization.getGTPString(language,"XSL_PAYMENTDETAILS_DRAWEE_DETAILS_APPLICANT")))
				 {
					 type.setValue("07");
					 theFile.getDrawee_details_bank().getType().setValue("07");
					 
				 }
				 else
				 {
					 type.setValue("04");
					 theFile.getDrawee_details_bank().getType().setValue("04");
					 
				 }
			}
			}
	}
	
	public static String retrieveRelatedEventRef(String refId, String tnxId, String prodCode) 
			throws Exception
	{ 
		StringBuilder query = new StringBuilder();
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		String boTnxId = null;
		query.append("SELECT bo_tnx_id FROM ");
		query.append(ProductFactory.getTransactionTableName(prodCode));
		query.append(" WHERE ref_id = ? and tnx_id = ?");
		try
		{
			con = PoolBrokerService.getConnection();
			stmt = con.prepareStatement(query.toString());
			stmt.setString(1, refId);
			stmt.setString(2, tnxId);
			rset = stmt.executeQuery();
			if (rset.next())
			{
				boTnxId = rset.getString(1);
			}
		}
		catch (SQLException e)
		{
			LOG.error("Error while retreiving transaction id ", e);
			throw new GTPException("Error in retrieve TnxId From RefId", e);
		}
		catch (Exception e)
		{
			LOG.error("Error while retreiving transaction id ", e);
			throw new GTPException("Error in retrieve TnxId From RefId", e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
		return boTnxId;
	}

	public static String getTopic(String id)
    {
        String topicName = null;
        ParameterKey pKey1 = new ParameterKey();
        pKey1.setParm_id(Parameters.SECURE_EMAIL_TOPICS);
        pKey1.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
        pKey1.addKey(ParameterKey.PARAMETER_KEY_1, id);
        try {
            List pDatas = ParameterData.retrieveAllParameterSet(null, pKey1);
                if (!pDatas.isEmpty())
                {
                    ParameterData paramData = (ParameterData) pDatas.get(0);
                    topicName = paramData.getData(ParameterData.PARAMETER_DATA_2);
                }
        }
        catch (GTPException gtpException)
        {
            LOG.error(
                    "Sub Topic retrival, error upon retrieving Topic.",
                        gtpException);
        }
        return topicName;
        
    }
    
    public static String getSubTopic(String id)
    {
        String subTopicName = null;
        ParameterKey pKey1 = new ParameterKey();
        pKey1.setParm_id(Parameters.SECURE_EMAIL_SUB_TOPIC);
        pKey1.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
        pKey1.addKey(ParameterKey.PARAMETER_KEY_1, id);
        try {
            List pDatas = ParameterData.retrieveAllParameterSet(null, pKey1);
                if (!pDatas.isEmpty())
                {
                    ParameterData paramData = (ParameterData) pDatas.get(0);
                    subTopicName = paramData.getData(ParameterData.PARAMETER_DATA_2);
                }
        }
        catch (GTPException gtpException)
        {
            LOG.error(
                    "Sub Topic retrival, error upon retrieving Sub Topic.",
                        gtpException);
        }
        return subTopicName;
        
        
    }
   
	public static String getParentTnxId(String parentRefId , String childRefId ){
		 String CROSS_REFERENCE_QUERY= "select tnx_id from "
					+ TechnicalResourceProvider.TABLE_PRODUCT_CROSS_REFERENCE_TNX 
					+ " where (ref_id = ? and child_ref_id = ? ) order by tnx_id desc ";
			Connection con = null;
			PreparedStatement preparedStmt = null;
			ResultSet rset = null;
			String tnxId =null;
	 
			try
			{
				con = PoolBrokerService.getConnection();
				preparedStmt = con.prepareStatement(CROSS_REFERENCE_QUERY);
				preparedStmt.setString(1, parentRefId);
				preparedStmt.setString(2, childRefId);
				rset = preparedStmt.executeQuery();
				while (rset.next())
				{
					tnxId = rset.getString(1);
					return tnxId;
				}
			}
			catch (Exception e)
			{
				LOG.info("No corss reference found");
			}
			finally
			{
				Utils.closeResources(con, preparedStmt, rset);
			}
		return tnxId;
		}
	
    public static String generateIdForPaymentTenor() throws GTPException
	{   
		StringBuilder paymentTenorId = new StringBuilder();

		String ddmmyyyy = Utils.getNiceDateDDMMYYYY(DefaultResourceProvider.TIMEZONE);
		String year = ddmmyyyy.substring(4, 8);
		String month = ddmmyyyy.substring(2, 4);
		String day = ddmmyyyy.substring(0, 2);

		String paymenTenorSeq = "00000000";
		String sequence = null;

		try
		{
			sequence = Integer.toString(Utils.getNextId(TechnicalResourceProvider.SEQUENCE_PAYMENT_TENOR));
		}
		catch (Exception e)
		{
			throw new GTPException(null, "PaymentTenorId generator", e);
		}
		//first 8 characters will be the date and next 8 characters will be the unique sequence
		paymenTenorSeq = paymenTenorSeq.substring(0, 8 - sequence.length()) + sequence;
		paymentTenorId.append(year).append(month).append(day).append(paymenTenorSeq);
		
		return (paymentTenorId.toString());
		
	}
    
    /*
     * Converts liab amount and outstanding amount to Bigdecimal and validate if repay action is allowed
     * **/
    public static boolean isAllowedRepayAction(RunData runData, String liabAmt, String OutstandingAmt) {
    	if(liabAmt != null 
    			&& StringUtils.isNotEmpty(liabAmt)
    			&& OutstandingAmt != null
    			&& StringUtils.isNotEmpty(OutstandingAmt)) {
    		return isAllowedRepayAction(ConvertTools.stringAmountToBigDecimal(liabAmt, runData),
    				ConvertTools.stringAmountToBigDecimal(OutstandingAmt, runData));
    	}
    	
    	return false;
    }
    
    /*
     * This method used for TF product only for now 
     * 
     * To get display repay action <b>liab amount</b> and <b>outstanding amount</b> should be 
     * greater than 0
     * 
     * **/
    public static boolean isAllowedRepayAction(BigDecimal liabAmt, BigDecimal OutstandingAmt) {
    	return ((liabAmt != null 
					&& liabAmt.compareTo(new BigDecimal(0)) == 1)
					&& (OutstandingAmt != null 
					&& OutstandingAmt.compareTo(new BigDecimal(0)) == 1));
    }
}