package com.misys.portal.cib.product.ic.common;

import com.misys.portal.cib.common.resources.CIBTechnicalResourceProvider;

/**
 * Template Import Collection bulk object. Creation date: (8/30/00 11:18:21 PM)
 *
 * @author: Qamar
 */

// Java
import com.misys.portal.common.bulk.field.AmountField;
import com.misys.portal.common.bulk.field.CodeField;
import com.misys.portal.common.bulk.field.CountryCodeField;
import com.misys.portal.common.bulk.field.CurrencyField;
import com.misys.portal.common.bulk.field.DateField;
import com.misys.portal.common.bulk.field.DecimalField;
import com.misys.portal.common.bulk.field.StringField;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.product.util.Template;

public class TemplateImportCollection extends Template
{
	public CodeField ic_type_code = new CodeField("N021");

	public StringField drawee_abbv_name = new StringField(35);

	public StringField drawee_name = new StringField(35);

	public StringField drawee_address_line_1 = new StringField(40);

	public StringField drawee_address_line_2 = new StringField(40);

	public StringField drawee_dom = new StringField(40);

	public CountryCodeField drawee_country = new CountryCodeField();

	public StringField drawee_reference = new StringField(64);

	public StringField drawer_abbv_name = new StringField(35);

	public StringField drawer_name = new StringField(
			Integer.parseInt(DefaultResourceProvider
					.getResource("MAXIMUM_ALLOWED_COMP_NAME")));

	public StringField drawer_address_line_1 = new StringField(40);

	public StringField drawer_address_line_2 = new StringField(40);

	public StringField drawer_dom = new StringField(40);

	public CountryCodeField drawer_country = new CountryCodeField();

	public StringField drawer_reference = new StringField(64);

	public StringField bol_number = new StringField(20);

	public StringField shipping_mode = new StringField(20);

	public StringField shipping_by = new StringField(65);

	public StringField ship_from = new StringField(65);

	public StringField ship_to = new StringField(65);

	public CodeField inco_term = new CodeField("N212");

	public StringField inco_place = new StringField(255);

	public CodeField term_code = new CodeField("N022");

	public CodeField docs_send_mode = new CodeField("N039");

	public CodeField accpt_adv_send_mode = new CodeField("N018");

	public CodeField protest_non_paymt = new CodeField("N034");

	public CodeField protest_non_accpt = new CodeField("N034");

	public CodeField protest_adv_send_mode = new CodeField("N018");

	public CodeField accpt_defd_flag = new CodeField("N034");

	public CodeField store_goods_flag = new CodeField("N034");

	public CodeField paymt_adv_send_mode = new CodeField("N018");

	public StringField tenor_desc = new StringField(255);

	public DecimalField tenor = new DecimalField();

	public StringField tenor_unit = new StringField(1);

	public StringField tenor_event = new StringField(255);

	public DateField tenor_start_date = new DateField();

	public DateField tenor_maturity_date = new DateField();
	
	public CodeField tenor_type = new CodeField("C054");
	
	public StringField tenor_days = new StringField(3);
	
	public CodeField tenor_period = new CodeField("C055");
	
	public CodeField tenor_from_after = new CodeField("C052");
	
	public CodeField tenor_days_type = new CodeField("C053");
	
	public StringField tenor_type_details = new StringField(222);
	
	public DateField tenor_base_date = new DateField();

	public CodeField open_chrg_brn_by_code = new CodeField("N017");

	public CodeField corr_chrg_brn_by_code = new CodeField("N017");

	public CodeField waive_chrg_flag = new CodeField("N034");

	public DecimalField int_rate = new DecimalField();

	public DateField int_start_date = new DateField();

	public DateField int_maturity_date = new DateField();

	public StringField principal_act_no = new StringField(34);

//	public StringField needs_refer_to = new StringField(143);

//	public CodeField needs_instr_by_code = new CodeField("N034");


	/**
	 * LetterOfCredit constructor comment.
	 */
	public TemplateImportCollection()
	{
		super();

		initAllFields();
	}

	public CodeField getAccpt_adv_send_mode()
	{
		return this.accpt_adv_send_mode;
	}

	public CodeField getAccpt_defd_flag()
	{
		return this.accpt_defd_flag;
	}

	@Override
	public AmountField getAmt()
	{
		return null;
	}

	@Override
	public String getAmtName()
	{
		return null;
	}

	public StringField getBol_number()
	{
		return this.bol_number;
	}

	public CodeField getCorr_chrg_brn_by_code()
	{
		return this.corr_chrg_brn_by_code;
	}

	public String getCounterparty_f_abbv_name()
	{
		return "drawee_abbv_name";
	}

	public String getCounterparty_f_name()
	{
		return "drawee_name";
	}

	@Override
	public CurrencyField getCur_code()
	{
		return null;
	}

	@Override
	public String getCurCodeName()
	{
		return null;
	}

	public String getCustomer_f_name()
	{
		return "drawer_name";
	}

	/**
	 * @return java.lang.String
	 */
	public String getDatabaseTableName()
	{
		return CIBTechnicalResourceProvider.TABLE_TEMPLATE_IC;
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

	public CodeField getOpen_chrg_brn_by_code()
	{
		return this.open_chrg_brn_by_code;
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

	public DecimalField getTenor()
	{
		return this.tenor;
	}

	public StringField getTenor_desc()
	{
		return this.tenor_desc;
	}

	public StringField getTenor_event()
	{
		return this.tenor_event;
	}

	public DateField getTenor_maturity_date()
	{
		return this.tenor_maturity_date;
	}
	
	public CodeField getTenor_type()
	{
		return this.tenor_type;
	}
	
	public StringField getTenor_days()
	{
		return this.tenor_days;
	}	
	
	public CodeField getTenor_period()
	{
		return this.tenor_period;
	}
	
	public CodeField getTenor_from_after()
	{
		return this.tenor_from_after;
	}

	public CodeField getTenor_days_type()
	{
		return this.tenor_days_type;
	}
	
	public StringField getTenor_type_details()
	{
		return this.tenor_type_details;
	}
	
	public DateField getTenor_base_date()
	{
		return this.tenor_base_date;
	}
	
	public DateField getTenor_start_date()
	{
		return this.tenor_start_date;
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

	public void setAccpt_adv_send_mode(CodeField accpt_adv_send_mode)
	{
		this.accpt_adv_send_mode = accpt_adv_send_mode;
	}

	public void setAccpt_defd_flag(CodeField accpt_defd_flag)
	{
		this.accpt_defd_flag = accpt_defd_flag;
	}

	@Override
	public void setAmt(AmountField amt)
	{
	}

	public void setBol_number(StringField bol_number)
	{
		this.bol_number = bol_number;
	}

	public void setCorr_chrg_brn_by_code(CodeField corr_chrg_brn_by_code)
	{
		this.corr_chrg_brn_by_code = corr_chrg_brn_by_code;
	}

	@Override
	public void setCur_code(CurrencyField curCode)
	{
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

	public void setEc_type_code(CodeField ec_type_code)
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

	public void setOpen_chrg_brn_by_code(CodeField open_chrg_brn_by_code)
	{
		this.open_chrg_brn_by_code = open_chrg_brn_by_code;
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

	public void setTenor(DecimalField tenor)
	{
		this.tenor = tenor;
	}

	public void setTenor_desc(StringField tenor_desc)
	{
		this.tenor_desc = tenor_desc;
	}

	public void setTenor_event(StringField tenor_event)
	{
		this.tenor_event = tenor_event;
	}

	public void setTenor_maturity_date(DateField tenor_maturity_date)
	{
		this.tenor_maturity_date = tenor_maturity_date;
	}
	
	public void setTenor_type(CodeField tenor_type)
	{
		this.tenor_type = tenor_type;
	}

	public void setTenor_days(StringField tenor_days)
	{
		this.tenor_days = tenor_days;
	}
	
	public void setTenor_period(CodeField tenor_period)
	{
		this.tenor_period = tenor_period;
	}
	
	public void setTenor_from_after(CodeField tenor_from_after)
	{
		this.tenor_from_after = tenor_from_after;
	}
	
	public void setTenor_days_type(CodeField tenor_days_type)
	{
		this.tenor_days_type = tenor_days_type;
	}
	
	public void setTenor_type_details(StringField tenor_type_details)
	{
		this.tenor_type_details = tenor_type_details;
	}
	
	public void setTenor_start_date(DateField tenor_start_date)
	{
		this.tenor_start_date = tenor_start_date;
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
}
