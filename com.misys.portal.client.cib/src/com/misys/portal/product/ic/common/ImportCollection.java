package com.misys.portal.product.ic.common;

import com.misys.portal.common.bulk.field.AccountField;
import com.misys.portal.common.bulk.field.AmountField;
import com.misys.portal.common.bulk.field.CodeField;
import com.misys.portal.common.bulk.field.CountryCodeField;
import com.misys.portal.common.bulk.field.CurrencyField;
import com.misys.portal.common.bulk.field.DateField;
import com.misys.portal.common.bulk.field.DecimalField;
import com.misys.portal.common.bulk.field.StringField;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.product.common.Correspondent;
import com.misys.portal.security.GTPUser;

public class ImportCollection  extends com.misys.portal.product.util.TransactionProduct{
	public StringField template_id = new StringField();
	
	public StringField imp_bill_ref_id = new StringField(20);
	
	public CodeField bo_status_update = new CodeField("N034");

	public CurrencyField ic_cur_code = new CurrencyField();

	public AmountField ic_amt = new AmountField("ic_cur_code");

	public AmountField ic_liab_amt = new AmountField("ic_cur_code");

	public AmountField ic_outstanding_amt = new AmountField("ic_cur_code");

	public CodeField ic_type_code = new CodeField("N021");

	public StringField drawee_abbv_name = new StringField();

	public StringField drawee_name = new StringField(
			Integer.parseInt(DefaultResourceProvider.getResource("NAME_TRADE_LENGTH")));

	public StringField drawee_address_line_1 = new StringField(
			Integer.parseInt(DefaultResourceProvider
					.getResource("ADDRESS1_TRADE_LENGTH")));

	public StringField drawee_address_line_2 = new StringField(
			Integer.parseInt(DefaultResourceProvider
					.getResource("ADDRESS2_TRADE_LENGTH")));
	
	public StringField drawee_address_line_4 = new StringField(
			Integer.parseInt(DefaultResourceProvider
					.getResource("ADDRESS4_TRADE_LENGTH")));

	public StringField drawee_dom = new StringField(
			Integer.parseInt(DefaultResourceProvider
					.getResource("DOM_TRADE_LENGTH")));

	public CountryCodeField drawee_country = new CountryCodeField();

	public StringField drawee_reference = new StringField();

	public StringField drawer_abbv_name = new StringField();

	public StringField drawer_name = new StringField(
			Integer.parseInt(DefaultResourceProvider.getResource("NAME_TRADE_LENGTH")));

	public StringField drawer_address_line_1 = new StringField(
			Integer.parseInt(DefaultResourceProvider
					.getResource("ADDRESS1_TRADE_LENGTH")));

	public StringField drawer_address_line_2 = new StringField(
			Integer.parseInt(DefaultResourceProvider
					.getResource("ADDRESS2_TRADE_LENGTH")));
	
	public StringField drawer_address_line_4 = new StringField(
			Integer.parseInt(DefaultResourceProvider
					.getResource("ADDRESS4_TRADE_LENGTH")));

	public StringField drawer_dom = new StringField(
			Integer.parseInt(DefaultResourceProvider
					.getResource("DOM_TRADE_LENGTH")));

	public CountryCodeField drawer_country = new CountryCodeField();

	public StringField drawer_reference = new StringField();
	
	public StringField drawer_lei = new StringField();
	
	public StringField drawee_lei = new StringField();

	public StringField bol_number = new StringField();

	public StringField shipping_mode = new StringField();

	public StringField shipping_by = new StringField();

	public StringField ship_from = new StringField();

	public StringField ship_to = new StringField();
	
	public StringField inco_term_year = new StringField();

	public CodeField inco_term = new CodeField("N212");

	public StringField inco_place = new StringField();

	public CodeField term_code = new CodeField("N022");

	public CodeField docs_send_mode = new CodeField("N039");

	public CodeField accpt_adv_send_mode = new CodeField("N018");

	public CodeField protest_non_paymt = new CodeField("N034");

	public CodeField protest_non_accpt = new CodeField("N034");

	public CodeField protest_adv_send_mode = new CodeField("N018");

	public CodeField accpt_defd_flag = new CodeField("N034");

	public CodeField store_goods_flag = new CodeField("N034");

	public CodeField paymt_adv_send_mode = new CodeField("N018");

	public StringField tenor_desc = new StringField();

	public DecimalField tenor = new DecimalField();

	public StringField tenor_unit = new StringField();

	public StringField tenor_event = new StringField();

	public DateField tenor_start_date = new DateField();

	public DateField tenor_maturity_date = new DateField();

	public CodeField open_chrg_brn_by_code = new CodeField("N017");

	public CodeField corr_chrg_brn_by_code = new CodeField("N017");

	public CodeField waive_chrg_flag = new CodeField("N034");

	public DecimalField int_rate = new DecimalField();

	public DateField int_start_date = new DateField();

	public DateField int_maturity_date = new DateField();

	public StringField principal_act_no = new StringField();

	public StringField fee_act_no = new StringField();

	public StringField fwd_contract_no = new StringField();

	public DateField maturity_date = new DateField();

	public DateField tenor_base_date = new DateField();

	public CodeField tenor_type = new CodeField("C054");

	public StringField tenor_days = new StringField(3);

	public CodeField tenor_period = new CodeField("C055");

	public CodeField tenor_from_after = new CodeField("C052");

	public CodeField tenor_days_type = new CodeField("C053");

	public StringField tenor_type_details = new StringField(222);

	public CodeField courier_partner = new CodeField("C103");

	public StringField courier_partner_waybill_no = new StringField(255);
	
	public CodeField multi_payment = new CodeField("N807");

	/**
	 * Import Collection default constructor. Does nothing.
	 */
	public ImportCollection()
	{
		super();

		initAllFields();
	}

	/**
	 * ImportCollection constructor from a MasterImportCollection.
	 */
	public ImportCollection(MasterImportCollection icMaster) throws GTPException
	{

		this();
		if (icMaster != null)
		{
			completeWith(icMaster);
		}
	}

	/**
	 * Default IC values : - Appl_date : current date - Corr_chrg_brn_by_code : drawee -
	 * Open_chrg_brn_by_code : drawer - Fwd_contract_no, Term_code, Lc_ref_id, Template_id, Bo_ref_id,
	 * Cust_ref_id Fee_act_no, Free_format_text, Principal_act_no : null - Protest_non_paymt,
	 * Protest_non_paymt, Accpt_defd_flag, Store_goods_flag, Waive_chrg_flag : no
	 *
	 * @param data org.apache.turbine.util.RunData
	 * @param productCode java.lang.String
	 */
	@Override
	public void defaultValues(org.apache.turbine.util.RunData data, java.lang.String productCode)
			throws com.misys.portal.common.tracer.GTPException
	{
		GTPUser user = (GTPUser) data.getUser();

		// Date
		getAppl_date().setValue(Utils.getUserDate(user.getTimeZone()));

		// Charge codes
		getCorr_chrg_brn_by_code().setValue(BusinessCodes.N017_DRAWEE);
		getOpen_chrg_brn_by_code().setValue(BusinessCodes.N017_DRAWER);

		// Set some values
		getFwd_contract_no().setValue(null);
		getTerm_code().setValue(null);
		getProtest_non_paymt().setValue(BusinessCodes.N034_NO);
		getProtest_non_accpt().setValue(BusinessCodes.N034_NO);
		getAccpt_defd_flag().setValue(BusinessCodes.N034_NO);
		getStore_goods_flag().setValue(BusinessCodes.N034_NO);
		getWaive_chrg_flag().setValue(BusinessCodes.N034_NO);

		// Reset
		getTemplate_id().setValue(null);
		getBo_ref_id().setValue(null);
		getCust_ref_id().setValue(null);
		getFee_act_no().setValue(null);
		getPrincipal_act_no().setValue(null);
	}

	@Override
	public StringField getAccount()
	{
		return null;
	}

	@Override
	public String getAccountName()
	{
		return null;
	}

	public CodeField getAccpt_adv_send_mode()
	{
		return this.accpt_adv_send_mode;
	}

	public CodeField getAccpt_defd_flag()
	{
		return this.accpt_defd_flag;
	}

	/**
	 * @return AmountField
	 */
	@Override
	public AmountField getAmt()
	{
		return getIc_amt();
	}

	@Override
	public String getAmtName()
	{
		return "ic_amt";
	}

	public StringField getBol_number()
	{
		return this.bol_number;
	}

	public CodeField getCorr_chrg_brn_by_code()
	{
		return this.corr_chrg_brn_by_code;
	}

	@Override
	public String getCounterparty_f_abbv_name()
	{
		return "drawer_abbv_name";
	}

	@Override
	public String getCounterparty_f_name()
	{
		return "drawer_name";
	}

	public CodeField getCourier_partner()
	{
		return this.courier_partner;
	}

	public StringField getCourier_partner_waybill_no()
	{
		return this.courier_partner_waybill_no;
	}

	/**
	 * @param java.lang.String
	 */
	@Override
	public CurrencyField getCur_code()
	{
		return getIc_cur_code();
	}

	@Override
	public String getCurCodeName()
	{
		return "ic_cur_code";
	}

	@Override
	public String getCustomer_f_name()
	{
		return "drawee_name";
	}

	/**
	 * @return java.lang.String
	 */
	@Override
	public String getDatabaseTableName()
	{
		return TechnicalResourceProvider.TABLE_PRODUCT_IC_TNX;
	}

	public CodeField getDocs_send_mode()
	{
		return this.docs_send_mode;
	}

	public StringField getDrawee_abbv_name()
	{
		return this.drawee_abbv_name;
	}

	public StringField getDrawee_address_line_1()
	{
		return this.drawee_address_line_1;
	}

	public StringField getDrawee_address_line_2()
	{
		return this.drawee_address_line_2;
	}

	public CountryCodeField getDrawee_country()
	{
		return this.drawee_country;
	}

	public StringField getDrawee_dom()
	{
		return this.drawee_dom;
	}

	public StringField getDrawee_name()
	{
		return this.drawee_name;
	}

	public StringField getDrawee_reference()
	{
		return this.drawee_reference;
	}

	public StringField getDrawer_abbv_name()
	{
		return this.drawer_abbv_name;
	}

	public StringField getDrawer_address_line_1()
	{
		return this.drawer_address_line_1;
	}

	public StringField getDrawer_address_line_2()
	{
		return this.drawer_address_line_2;
	}

	public CountryCodeField getDrawer_country()
	{
		return this.drawer_country;
	}

	public StringField getDrawer_dom()
	{
		return this.drawer_dom;
	}

	public StringField getDrawer_name()
	{
		return this.drawer_name;
	}

	public StringField getDrawer_reference()
	{
		return this.drawer_reference;
	}

	public StringField getFee_act_no()
	{
		return this.fee_act_no;
	}

	public StringField getFwd_contract_no()
	{
		return this.fwd_contract_no;
	}

	public AmountField getIc_amt()
	{
		return this.ic_amt;
	}

	public CurrencyField getIc_cur_code()
	{
		return this.ic_cur_code;
	}

	public AmountField getIc_liab_amt()
	{
		return this.ic_liab_amt;
	}

	public AmountField getIc_outstanding_amt()
	{
		return this.ic_outstanding_amt;
	}

	public CodeField getIc_type_code()
	{
		return this.ic_type_code;
	}

	public StringField getInco_place()
	{
		return this.inco_place;
	}

	public CodeField getInco_term()
	{
		return this.inco_term;
	}
	
	public StringField getInco_term_year()
	{
		return inco_term_year;
	}

	public DateField getInt_maturity_date()
	{
		return this.int_maturity_date;
	}

	public DecimalField getInt_rate()
	{
		return this.int_rate;
	}

	public DateField getInt_start_date()
	{
		return this.int_start_date;
	}

	/**
	 * @return AmountField
	 */
	@Override
	public AmountField getLiab_amt()
	{
		return getIc_liab_amt();
	}

	@Override
	public String getLiabAmtName()
	{
		return "ic_liab_amt";
	}

	public DateField getMaturity_date()
	{
		return this.maturity_date;
	}

	public CodeField getOpen_chrg_brn_by_code()
	{
		return this.open_chrg_brn_by_code;
	}

	/**
	 * @return AmountField
	 */
	@Override
	public AmountField getOutstanding_amt()
	{
		return getIc_outstanding_amt();
	}

	public CodeField getPaymt_adv_send_mode()
	{
		return this.paymt_adv_send_mode;
	}

	public StringField getPrincipal_act_no()
	{
		return this.principal_act_no;
	}

	public CodeField getProtest_adv_send_mode()
	{
		return this.protest_adv_send_mode;
	}

	public CodeField getProtest_non_accpt()
	{
		return this.protest_non_accpt;
	}

	public CodeField getProtest_non_paymt()
	{
		return this.protest_non_paymt;
	}
	
	public CodeField getMulti_payment()
	{
		return multi_payment;
	}

	public void setMulti_payment(CodeField multi_payment)
	{
		this.multi_payment = multi_payment;
	}

	/**
	 * Get Drawee as Receiver
	 *
	 * @return com.misys.portal.company.common.Correspondent
	 */
	@Override
	public com.misys.portal.product.common.Correspondent getReceiver()
	{

		Correspondent receiver = new Correspondent();

		if(!DefaultResourceProvider.CUSTOMER_INITIATE_IC_ALLOW)
		{
			receiver.setAbbv_name(getDrawee_abbv_name());
			receiver.setAddress_line_1(getDrawee_address_line_1());
			receiver.setAddress_line_2(getDrawee_address_line_2());
			receiver.setAddress_line_4(getDrawee_address_line_4());
			receiver.setDom(getDrawee_dom());
			receiver.setCountry(getDrawee_country());
			receiver.setName(getDrawee_name());
			receiver.setReference(getDrawee_reference());
		}
		else
		{
			receiver.setAbbv_name(getDrawer_abbv_name());
			receiver.setAddress_line_1(getDrawer_address_line_1());
			receiver.setAddress_line_2(getDrawer_address_line_2());
			receiver.setAddress_line_4(getDrawer_address_line_4());
			receiver.setDom(getDrawer_dom());
			receiver.setCountry(getDrawer_country());
			receiver.setName(getDrawer_name());
			receiver.setReference(getDrawer_reference());
		}

		return receiver;
	}

	/**
	 * Get Drawer as Sender
	 *
	 * @return com.misys.portal.company.common.Correspondent
	 */
	@Override
	public com.misys.portal.product.common.Correspondent getSender()
	{
		Correspondent sender = new Correspondent();
		sender.setAbbv_name(getDrawee_abbv_name());
		sender.setAddress_line_1(getDrawee_address_line_1());
		sender.setAddress_line_2(getDrawee_address_line_2());
		sender.setAddress_line_4(getDrawee_address_line_4());
		sender.setDom(getDrawee_dom());
		sender.setCountry(getDrawee_country());
		sender.setName(getDrawee_name());
		sender.setReference(getDrawee_reference());
		return sender;
	}
	
	
	@Override
	public com.misys.portal.product.common.Correspondent getDrawerDetails()
	{
		Correspondent drawer = new Correspondent();
		drawer.setAbbv_name(getDrawer_abbv_name());
		drawer.setAddress_line_1(getDrawer_address_line_1());
		drawer.setAddress_line_2(getDrawer_address_line_2());
		drawer.setAddress_line_4(getDrawer_address_line_4());
		drawer.setDom(getDrawer_dom());
		drawer.setCountry(getDrawer_country());
		drawer.setName(getDrawer_name());
		drawer.setReference(getDrawer_reference());
		return drawer;
	}

	@Override
	public StringField getSenderReference()
	{
		return getDrawee_reference();	
	}

	public StringField getShip_from()
	{
		return this.ship_from;
	}

	public StringField getShip_to()
	{
		return this.ship_to;
	}

	public StringField getShipping_by()
	{
		return this.shipping_by;
	}

	public StringField getShipping_mode()
	{
		return this.shipping_mode;
	}

	public CodeField getStore_goods_flag()
	{
		return this.store_goods_flag;
	}

	public StringField getTemplate_id()
	{
		return this.template_id;
	}

	public DecimalField getTenor()
	{
		return this.tenor;
	}

	public DateField getTenor_base_date()
	{
		return this.tenor_base_date;
	}

	public StringField getTenor_days()
	{
		return this.tenor_days;
	}

	public CodeField getTenor_days_type()
	{
		return this.tenor_days_type;
	}

	public StringField getTenor_desc()
	{
		return this.tenor_desc;
	}

	public StringField getTenor_event()
	{
		return this.tenor_event;
	}

	public CodeField getTenor_from_after()
	{
		return this.tenor_from_after;
	}

	public DateField getTenor_maturity_date()
	{
		return this.tenor_maturity_date;
	}

	public CodeField getTenor_period()
	{
		return this.tenor_period;
	}

	public DateField getTenor_start_date()
	{
		return this.tenor_start_date;
	}

	public CodeField getTenor_type()
	{
		return this.tenor_type;
	}

	public StringField getTenor_type_details()
	{
		return this.tenor_type_details;
	}

	public StringField getTenor_unit()
	{
		return this.tenor_unit;
	}

	public CodeField getTerm_code()
	{
		return this.term_code;
	}

	public CodeField getWaive_chrg_flag()
	{
		return this.waive_chrg_flag;
	}

	@Override
	public void setAccount(AccountField account)
	{}

	public void setAccpt_adv_send_mode(CodeField accpt_adv_send_mode)
	{
		this.accpt_adv_send_mode = accpt_adv_send_mode;
	}

	public void setAccpt_defd_flag(CodeField accpt_defd_flag)
	{
		this.accpt_defd_flag = accpt_defd_flag;
	}

	/**
	 * @param AmountField
	 */
	@Override
	public void setAmt(AmountField amt)
	{
		setIc_amt(amt);
	}

	public void setBol_number(StringField bol_number)
	{
		this.bol_number = bol_number;
	}

	public void setCorr_chrg_brn_by_code(CodeField corr_chrg_brn_by_code)
	{
		this.corr_chrg_brn_by_code = corr_chrg_brn_by_code;
	}

	public void setCourier_partner(CodeField courier_partner)
	{
		this.courier_partner = courier_partner;
	}

	public void setCourier_partner_waybill_no(StringField courier_partner_waybill_no)
	{
		this.courier_partner_waybill_no = courier_partner_waybill_no;
	}

	/**
	 * @param StringField
	 */
	@Override
	public void setCur_code(CurrencyField curCode)
	{
		setIc_cur_code(curCode);
	}

	public void setDocs_send_mode(CodeField docs_send_mode)
	{
		this.docs_send_mode = docs_send_mode;
	}

	public void setDrawee_abbv_name(StringField drawee_abbv_name)
	{
		this.drawee_abbv_name = drawee_abbv_name;
	}

	public void setDrawee_address_line_1(StringField drawee_address_line_1)
	{
		this.drawee_address_line_1 = drawee_address_line_1;
	}

	public void setDrawee_address_line_2(StringField drawee_address_line_2)
	{
		this.drawee_address_line_2 = drawee_address_line_2;
	}

	public void setDrawee_country(CountryCodeField drawee_country)
	{
		this.drawee_country = drawee_country;
	}

	public void setDrawee_dom(StringField drawee_dom)
	{
		this.drawee_dom = drawee_dom;
	}

	public void setDrawee_name(StringField drawee_name)
	{
		this.drawee_name = drawee_name;
	}

	public void setDrawee_reference(StringField drawee_reference)
	{
		this.drawee_reference = drawee_reference;
	}

	public void setDrawer_abbv_name(StringField drawer_abbv_name)
	{
		this.drawer_abbv_name = drawer_abbv_name;
	}

	public void setDrawer_address_line_1(StringField drawer_address_line_1)
	{
		this.drawer_address_line_1 = drawer_address_line_1;
	}

	public void setDrawer_address_line_2(StringField drawer_address_line_2)
	{
		this.drawer_address_line_2 = drawer_address_line_2;
	}

	public void setDrawer_country(CountryCodeField drawer_country)
	{
		this.drawer_country = drawer_country;
	}

	public void setDrawer_dom(StringField drawer_dom)
	{
		this.drawer_dom = drawer_dom;
	}

	public void setDrawer_name(StringField drawer_name)
	{
		this.drawer_name = drawer_name;
	}

	public void setDrawer_reference(StringField drawer_reference)
	{
		this.drawer_reference = drawer_reference;
	}

	public void setFee_act_no(StringField fee_act_no)
	{
		this.fee_act_no = fee_act_no;
	}

	public void setFwd_contract_no(StringField fwd_contract_no)
	{
		this.fwd_contract_no = fwd_contract_no;
	}

	public void setIc_amt(AmountField ic_amt)
	{
		this.ic_amt = ic_amt;
	}

	public void setIc_cur_code(CurrencyField ic_cur_code)
	{
		this.ic_cur_code = ic_cur_code;
	}

	public void setIc_liab_amt(AmountField ic_liab_amt)
	{
		this.ic_liab_amt = ic_liab_amt;
	}

	public void setIc_outstanding_amt(AmountField ic_outstanding_amt)
	{
		this.ic_outstanding_amt = ic_outstanding_amt;
	}

	public void setIc_type_code(CodeField ic_type_code)
	{
		this.ic_type_code = ic_type_code;
	}

	public void setInco_place(StringField inco_place)
	{
		this.inco_place = inco_place;
	}

	public void setInco_term(CodeField inco_term)
	{
		this.inco_term = inco_term;
	}

	public void setInco_term_year(StringField inco_term_year)
	{
		this.inco_term_year = inco_term_year;
	}

	public void setInt_maturity_date(DateField int_maturity_date)
	{
		this.int_maturity_date = int_maturity_date;
	}

	public void setInt_rate(DecimalField int_rate)
	{
		this.int_rate = int_rate;
	}

	public void setInt_start_date(DateField int_start_date)
	{
		this.int_start_date = int_start_date;
	}

	/**
	 * @param AmountField
	 */
	@Override
	public void setLiab_amt(AmountField newLiab_amt)
	{
		setIc_liab_amt(newLiab_amt);
	}

	public void setMaturity_date(DateField maturity_date)
	{
		this.maturity_date = maturity_date;
	}

	public void setOpen_chrg_brn_by_code(CodeField open_chrg_brn_by_code)
	{
		this.open_chrg_brn_by_code = open_chrg_brn_by_code;
	}

	/**
	 * @param AmountField
	 */
	@Override
	public void setOutstanding_amt(AmountField newOutstandingAmt)
	{
		setIc_outstanding_amt(newOutstandingAmt);
	}

	public void setPaymt_adv_send_mode(CodeField paymt_adv_send_mode)
	{
		this.paymt_adv_send_mode = paymt_adv_send_mode;
	}

	public void setPrincipal_act_no(StringField principal_act_no)
	{
		this.principal_act_no = principal_act_no;
	}

	public void setProtest_adv_send_mode(CodeField protest_adv_send_mode)
	{
		this.protest_adv_send_mode = protest_adv_send_mode;
	}

	public void setProtest_non_accpt(CodeField protest_non_accpt)
	{
		this.protest_non_accpt = protest_non_accpt;
	}

	public void setProtest_non_paymt(CodeField protest_non_paymt)
	{
		this.protest_non_paymt = protest_non_paymt;
	}

	/**
	 * Set Drawee as Receiver
	 *
	 * @param receiver com.misys.portal.company.common.Correspondent
	 */
	@Override
	public void setReceiver(com.misys.portal.product.common.Correspondent receiver)
	{
		if(!DefaultResourceProvider.CUSTOMER_INITIATE_IC_ALLOW)
		{
			setDrawee_abbv_name(receiver.getAbbv_name());
			setDrawee_address_line_1(receiver.getAddress_line_1());
			setDrawee_address_line_2(receiver.getAddress_line_2());
			setDrawee_address_line_4(receiver.getAddress_line_4());
			setDrawee_dom(receiver.getDom());
			setDrawee_country(receiver.getCountry());
			setDrawee_name(receiver.getName());
			setDrawee_reference(receiver.getReference());
		}
		else
		{
			setDrawer_abbv_name(receiver.getAbbv_name());
			setDrawer_address_line_1(receiver.getAddress_line_1());
			setDrawer_address_line_2(receiver.getAddress_line_2());
			setDrawer_address_line_4(receiver.getAddress_line_4());
			setDrawer_dom(receiver.getDom());
			setDrawer_country(receiver.getCountry());
			setDrawer_name(receiver.getName());
			setDrawer_reference(receiver.getReference());
		}
	}

	/**
	 * Set Drawer as Sender
	 *
	 * @param sender com.misys.portal.company.common.Correspondent
	 */
	@Override
	public void setSender(com.misys.portal.product.common.Correspondent sender)
	{

		if(!DefaultResourceProvider.CUSTOMER_INITIATE_IC_ALLOW)
		{
			setDrawer_abbv_name(sender.getAbbv_name());
			setDrawer_address_line_1(sender.getAddress_line_1());
			setDrawer_address_line_2(sender.getAddress_line_2());
			setDrawer_address_line_4(sender.getAddress_line_4());
			setDrawer_dom(sender.getDom());
			setDrawer_country(sender.getCountry());
			setDrawer_name(sender.getName());
			setDrawer_reference(sender.getReference());
		}
		else
		{
			setDrawee_abbv_name(sender.getAbbv_name());
			setDrawee_address_line_1(sender.getAddress_line_1());
			setDrawee_address_line_2(sender.getAddress_line_2());
			setDrawee_address_line_4(sender.getAddress_line_4());
			setDrawee_dom(sender.getDom());
			setDrawee_country(sender.getCountry());
			setDrawee_name(sender.getName());
			setDrawee_reference(sender.getReference());
			/*
			 * in this section above field of Drawee name properties are auto set to null 
			 * to reset name properties of the fileds just call initAllFields.
			 * resone to do this in outgoing xml the drawee tages is going null 
			 */
			initAllFields();
		}
	}

	public void setShip_from(StringField ship_from)
	{
		this.ship_from = ship_from;
	}

	public void setShip_to(StringField ship_to)
	{
		this.ship_to = ship_to;
	}

	public void setShipping_by(StringField shipping_by)
	{
		this.shipping_by = shipping_by;
	}

	public void setShipping_mode(StringField shipping_mode)
	{
		this.shipping_mode = shipping_mode;
	}

	public void setStore_goods_flag(CodeField store_goods_flag)
	{
		this.store_goods_flag = store_goods_flag;
	}

	public void setTemplate_id(StringField template_id)
	{
		this.template_id = template_id;
	}

	public void setTenor(DecimalField tenor)
	{
		this.tenor = tenor;
	}

	public void setTenor_base_date(DateField tenor_base_date)
	{
		this.tenor_base_date = tenor_base_date;
	}

	public void setTenor_days(StringField tenor_days)
	{
		this.tenor_days = tenor_days;
	}

	public void setTenor_days_type(CodeField tenor_days_type)
	{
		this.tenor_days_type = tenor_days_type;
	}

	public void setTenor_desc(StringField tenor_desc)
	{
		this.tenor_desc = tenor_desc;
	}

	public void setTenor_event(StringField tenor_event)
	{
		this.tenor_event = tenor_event;
	}

	public void setTenor_from_after(CodeField tenor_from_after)
	{
		this.tenor_from_after = tenor_from_after;
	}

	public void setTenor_maturity_date(DateField tenor_maturity_date)
	{
		this.tenor_maturity_date = tenor_maturity_date;
	}

	public void setTenor_period(CodeField tenor_period)
	{
		this.tenor_period = tenor_period;
	}

	public void setTenor_start_date(DateField tenor_start_date)
	{
		this.tenor_start_date = tenor_start_date;
	}

	public void setTenor_type(CodeField tenor_type)
	{
		this.tenor_type = tenor_type;
	}

	public void setTenor_type_details(StringField tenor_type_details)
	{
		this.tenor_type_details = tenor_type_details;
	}

	public void setTenor_unit(StringField tenor_unit)
	{
		this.tenor_unit = tenor_unit;
	}

	public void setTerm_code(CodeField term_code)
	{
		this.term_code = term_code;
	}

	public void setWaive_chrg_flag(CodeField waive_chrg_flag)
	{
		this.waive_chrg_flag = waive_chrg_flag;
	}

	public StringField getDrawee_address_line_4() {
		return drawee_address_line_4;
	}

	public void setDrawee_address_line_4(StringField drawee_address_line_4) {
		this.drawee_address_line_4 = drawee_address_line_4;
	}

	public StringField getDrawer_address_line_4() {
		return drawer_address_line_4;
	}

	public void setDrawer_address_line_4(StringField drawer_address_line_4) {
		this.drawer_address_line_4 = drawer_address_line_4;
			}

	/**
	 * ImportCollection constructor from template IC.
	 */
	
	public ImportCollection(com.misys.portal.cib.product.ic.common.TemplateImportCollection importCollection) throws GTPException {
		this();

		// set fields with template
		if (importCollection != null)
		{
			completeWith(importCollection);
		}
	}

	/**
	 * Return XML stream exported tru the interface module
	 */
	@Override
	public String toExportedXML()
	{
		StringBuilder xmlString = new StringBuilder();

		xmlString.append(this.brch_code.toExportedXML());
		xmlString.append(this.ref_id.toExportedXML());
		xmlString.append(this.template_id.toExportedXML());
		xmlString.append(this.bo_ref_id.toExportedXML());
		xmlString.append(this.bo_tnx_id.toExportedXML());
		xmlString.append(this.cust_ref_id.toExportedXML());
		xmlString.append(this.tnx_id.toExportedXML());
		xmlString.append(this.company_id.toExportedXML());
		xmlString.append(this.company_name.toExportedXML());
		xmlString.append(this.tnx_type_code.toExportedXML());
		xmlString.append(this.sub_tnx_type_code.toExportedXML());
		xmlString.append(this.prod_stat_code.toExportedXML());
		xmlString.append(this.tnx_stat_code.toExportedXML());
		// sub tnx stat code
		xmlString.append(this.sub_tnx_stat_code.toExportedXML());
		xmlString.append(this.product_code.toExportedXML());
		xmlString.append(this.sub_product_code.toExportedXML());
		xmlString.append(this.inp_user_id.toExportedXML());
		xmlString.append(this.inp_dttm.toExportedXML());
		xmlString.append(this.release_user_id.toExportedXML());
		xmlString.append(this.release_dttm.toExportedXML());
		xmlString.append(this.bo_inp_user_id.toExportedXML());
		xmlString.append(this.bo_inp_dttm.toExportedXML());
		xmlString.append(this.bo_release_user_id.toExportedXML());
		xmlString.append(this.bo_release_dttm.toExportedXML());
		xmlString.append(this.appl_date.toExportedXML());
		xmlString.append(this.tnx_val_date.toExportedXML());
		xmlString.append(this.tnx_cur_code.toExportedXML());
		xmlString.append(this.tnx_amt.toExportedXML());
		xmlString.append(this.ic_cur_code.toExportedXML());
		xmlString.append(this.ic_amt.toExportedXML());
		xmlString.append(this.ic_liab_amt.toExportedXML());
		xmlString.append(this.ic_outstanding_amt.toExportedXML());
		xmlString.append(this.ic_type_code.toExportedXML());
		xmlString.append(this.drawee_abbv_name.toExportedXML());
		xmlString.append(this.drawee_name.toExportedXML());
		xmlString.append(this.drawee_address_line_1.toExportedXML());
		xmlString.append(this.drawee_address_line_2.toExportedXML());
		xmlString.append(this.drawee_address_line_4.toExportedXML());
		xmlString.append(this.drawee_dom.toExportedXML());
		xmlString.append(this.drawee_country.toExportedXML());
		xmlString.append(this.drawee_reference.toExportedXML());
		if(DefaultResourceProvider.ENABLE_LEI) {
			xmlString.append(this.drawee_lei.toExportedXML());
		}
		xmlString.append(this.entity.toExportedXML());
		xmlString.append(this.drawer_abbv_name.toExportedXML());
		xmlString.append(this.drawer_name.toExportedXML());
		xmlString.append(this.drawer_address_line_1.toExportedXML());
		xmlString.append(this.drawer_address_line_2.toExportedXML());
		xmlString.append(this.drawer_address_line_4.toExportedXML());
		xmlString.append(this.drawer_dom.toExportedXML());
		xmlString.append(this.drawer_country.toExportedXML());
		xmlString.append(this.drawer_reference.toExportedXML());
		if(DefaultResourceProvider.ENABLE_LEI) {
			xmlString.append(this.drawer_lei.toExportedXML());
		}
		xmlString.append(this.bol_number.toExportedXML());
		xmlString.append(this.shipping_mode.toExportedXML());
		xmlString.append(this.shipping_by.toExportedXML());
		xmlString.append(this.ship_from.toExportedXML());
		xmlString.append(this.ship_to.toExportedXML());
		xmlString.append(this.inco_term.toExportedXML());
		xmlString.append(this.inco_term_year.toExportedXML());
		xmlString.append(this.inco_place.toExportedXML());
		xmlString.append(this.term_code.toExportedXML());
		xmlString.append(this.docs_send_mode.toExportedXML());
		xmlString.append(this.accpt_adv_send_mode.toExportedXML());
		xmlString.append(this.protest_non_paymt.toExportedXML());
		xmlString.append(this.protest_non_accpt.toExportedXML());
		xmlString.append(this.protest_adv_send_mode.toExportedXML());
		xmlString.append(this.accpt_defd_flag.toExportedXML());
		xmlString.append(this.store_goods_flag.toExportedXML());
		xmlString.append(this.paymt_adv_send_mode.toExportedXML());
		xmlString.append(this.tenor_desc.toExportedXML());
		xmlString.append(this.tenor.toExportedXML());
		xmlString.append(this.tenor_unit.toExportedXML());
		xmlString.append(this.tenor_event.toExportedXML());
		xmlString.append(this.tenor_start_date.toExportedXML());
		xmlString.append(this.tenor_maturity_date.toExportedXML());
		xmlString.append(this.open_chrg_brn_by_code.toExportedXML());
		xmlString.append(this.corr_chrg_brn_by_code.toExportedXML());
		xmlString.append(this.waive_chrg_flag.toExportedXML());
		xmlString.append(this.int_rate.toExportedXML());
		xmlString.append(this.int_start_date.toExportedXML());
		xmlString.append(this.int_maturity_date.toExportedXML());
		xmlString.append(this.principal_act_no.toExportedXML());
		xmlString.append(this.fee_act_no.toExportedXML());
		xmlString.append(this.fwd_contract_no.toExportedXML());
		// xmlString.append(bo_comment.toExportedXML());
		// xmlString.append(free_format_text.toExportedXML());
		xmlString.append(this.maturity_date.toExportedXML());
		xmlString.append(this.tenor_base_date.toExportedXML());
		xmlString.append(this.tenor_type.toExportedXML());
		xmlString.append(this.tenor_days.toExportedXML());
		xmlString.append(this.tenor_period.toExportedXML());
		xmlString.append(this.tenor_from_after.toExportedXML());
		xmlString.append(this.tenor_days_type.toExportedXML());
		xmlString.append(this.tenor_type_details.toExportedXML());
		xmlString.append(this.imp_bill_ref_id.toExportedXML());
		xmlString.append(this.courier_partner.toExportedXML());
		xmlString.append(this.courier_partner_waybill_no.toExportedXML());
		xmlString.append(this.multi_payment.toExportedXML());
		

		return xmlString.toString();
	}
	@Override
	public String getOutstandingAmtName() {
		return "ic_outstanding_amt";
	}

	public StringField getImp_bill_ref_id() {
		return imp_bill_ref_id;
	}

	public void setImp_bill_ref_id(StringField imp_bill_ref_id) {
		this.imp_bill_ref_id = imp_bill_ref_id;
	}	
	
	public CodeField getBo_status_update()
	{
		return this.bo_status_update;
	}

	public void setBo_status_update(CodeField bo_status_update)
	{
		this.bo_status_update = bo_status_update;
	}

	public StringField getDrawer_lei() {
		return drawer_lei;
	}

	public void setDrawer_lei(StringField drawer_lei) {
		this.drawer_lei = drawer_lei;
	}

	public StringField getDrawee_lei() {
		return drawee_lei;
	}

	public void setDrawee_lei(StringField drawee_lei) {
		this.drawee_lei = drawee_lei;
	}
	
}
