<?xml version="1.0"?>
<!DOCTYPE xsl:stylesheet [
	<!ENTITY nbsp "&#160;">
]>
<xsl:stylesheet
	version="1.0"
	xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
	xmlns:localization="xalan://com.misys.portal.common.localization.Localization"
	xmlns:securityCheck="xalan://com.misys.portal.common.security.GTPSecurityCheck"
	xmlns:security="xalan://com.misys.portal.security.GTPSecurity"
	xmlns:converttools="xalan://com.misys.portal.common.tools.ConvertTools"
	xmlns:business_codes="xalan://com.misys.portal.common.resources.BusinessCodesResourceProvider"
	xmlns:defaultresource="xalan://com.misys.portal.common.resources.DefaultResourceProvider"
	xmlns:utils="xalan://com.misys.portal.common.tools.Utils"
	exclude-result-prefixes="localization securityCheck security converttools business_codes defaultresource utils">

<!-- Include the contact details columns in master column array -->
	<xsl:template name="Client_Columns_Definitions">
		arrColumn["ObjectDataString@bic_code"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'XSL_REPORT_BIC_CODE')"/>");
		arrColumn["ObjectDataString@tax_card_no"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'XSL_REPORT_TAX_CARD_NO')"/>");
		arrColumn["ObjectDataString@iban_ac_no"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'XSL_REPORT_IBAN_AC_NO')"/>");
		arrColumn["ObjectDataString@product_type"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'XSL_REPORT_CLIENT_PRODUCT_TYPE')"/>");
		arrColumn["ObjectDataString@operative_flag"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'XSL_REPORT_OPERATIVE_FLAG')"/>");
		<!-- Secure Email Start -->
		<!-- SE Spot Start -->
		arrColumn["ObjectDataString@val_date"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'VALUE_DATE_SPOT')"/>");
		arrColumn["ObjectDataString@cus_debitacc_act_name"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'DEBIT_ACCOUNT_SPOT')"/>");
		arrColumn["ObjectDataString@sefi_credit_account_act_name"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'CREDIT_ACCOUNT_SPOT')"/>");
		arrColumn["ObjectDataString@rate_sefi"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'RATE_SPOT')"/>");
		arrColumn["ObjectDataString@dealer_name_sefi"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'DEALER_NAME_SPOT')"/>");
		<!-- SE Spot End -->
		
		
		<!-- SE Derivative Swap Start -->
		arrColumn["ObjectDataString@swap_debit_account_act_name"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'DEBIT_ACC_NEAR_LEG_SWAP_DEAL')"/>");
		arrColumn["ObjectDataString@swap_credit_account_act_name"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'CREDIT_ACC_NEAR_LEG_SWAP_DEAL')"/>");
		arrColumn["ObjectDataString@value_date_swap_near"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'VALUE_DATE_NEAR_LEG_SWAP_DEAL')"/>");
		arrColumn["ObjectDataString@rate_swap_near"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'RATE_NEAR_LEG_SWAP_DEAL')"/>");
		arrColumn["ObjectDataString@swap_credit_account_far_act_name"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'CREDIT_ACCOUNT_FAR_LEG_SWAP_DEAL')"/>");
		arrColumn["ObjectDataString@swap_debit_account_far_act_name"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'DEBIT_ACC_FAR_LEG_SWAP_DEAL')"/>");
		arrColumn["ObjectDataString@value_date_swap_far"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'VALUE_DATE_FAR_LEG_SWAP_DEAL')"/>");
		arrColumn["ObjectDataString@rate_swap_far"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'RATE_FAR_LEG_SWAP_DEAL')"/>");
		arrColumn["ObjectDataString@dealer_name_swap"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'DEALER_NAME_SWAP_DEAL')"/>");
		<!-- SE Derivative Swap End -->
		
		<!-- SE Derivative Forward Deals Start  -->
		arrColumn["ObjectDataString@fwd_credit_act_name"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'CREDIT_ACC_FORWARD_DEAL')"/>");		
		arrColumn["ObjectDataString@fwd_debit_act_name"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'DEBIT_ACC_FORWARD_DEAL')"/>");
		arrColumn["ObjectDataString@fwd_value_date"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'FWD_VALUE_FORWARD_DEAL')"/>");
		arrColumn["ObjectDataString@rate_fwd_deal"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'RATE_FORWARD_DEAL')"/>");
		arrColumn["ObjectDataString@dealer_name_fwd_deal"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'DEALER_NAME_FORWARD_DEAL')"/>");
		<!-- SE Derivative Forward Deals End  -->
		
		<!-- SE Derivative Deliverable Deals Start -->
		arrColumn["ObjectDataString@del_opt_strike_rate"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'STRIKE_RATE_DELIVERABLE_DEAL')"/>");
		arrColumn["ObjectDataString@put_ccy_currr_cur_code"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'PUT_CCY_DELIVERABLE_DEAL')"/>");
		arrColumn["ObjectDataString@call_ccy_cur_code"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'CALL_CCY_DELIVERABLE_DEAL')"/>");
		arrColumn["ObjectDataString@del_opt_exp_date"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'EXPIRY_DATE_DELIVERABLE_DEAL')"/>");
		arrColumn["ObjectDataString@del_opt_pre_date"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'PREMIUM_DATE_DELIVERABLE_DEAL')"/>");
		arrColumn["ObjectDataString@del_opt_option"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'OPTION_DELIVERABLE_DEAL')"/>");
		arrColumn["ObjectDataString@premium_del_amount"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'PREMIUM_AMOUNT_DELIVERABLE_DEAL')"/>");
		arrColumn["ObjectDataString@transaction_amount_derivative"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'TRANSACTION_AMOUNT_DELIVERABLE_DEAL')"/>");
		arrColumn["ObjectDataString@del_opt_credit_account_act_name"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'CREDIT_ACCOUNT_DELIVERABLE_DEAL')"/>");
		arrColumn["ObjectDataString@del_opt_debit_account_act_name"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'DEBIT_ACCOUNT_DELIVERABLE_DEAL')"/>");
		arrColumn["ObjectDataString@del_opt_option_type"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'OPTION_TYPE_DELIVERABLE_DEAL')"/>");
		arrColumn["ObjectDataString@del_opt_option_style"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'OPTION_STYLE_DELIVERABLE_DEAL')"/>");
		arrColumn["ObjectDataString@del_opt_option_cutoff"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'CUT_OFF_TIME_DELIVERABLE_DEAL')"/>");
		<!-- SE Derivative Deliverable Deals End -->
		
		<!-- SE Fix Income Treasury Bills Auction Start -->
		arrColumn["ObjectDataString@date_issue"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'ISSUE_DATE_FIX_INCOME_BILLS')"/>");
		arrColumn["ObjectDataString@date_maturity"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'MATURITY_DATE_FIX_INCOME_BILLS')"/>");
		arrColumn["ObjectDataString@face_value_treasury_bills_cur_code"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'CURRENCY_FIX_INCOME_BILLS')"/>");
		arrColumn["ObjectDataString@face_value_treasury_bills_amt"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'FACE_VALUE_FIX_INCOME_BILLS')"/>");
		arrColumn["ObjectDataString@rate_bill_auc"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'RATE_FIX_INCOME_BILLS')"/>");
		arrColumn["ObjectDataString@deb_accnt_tbills_act_name"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'DEBIT_ACCOUNT_FIX_INCOME_BILLS')"/>");
		arrColumn["ObjectDataString@email_fx_bill_auc"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'EMAIL_FIX_INCOME_BILLS')"/>");
		arrColumn["ObjectDataString@tel_fx_bill_auc"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'TEL_FIX_INCOME_BILLS')"/>");
		arrColumn["ObjectDataString@remarks_tr_fx_inc"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'REMARKS__FIX_INCOME_BILLS')"/>");
		<!-- SE Fix Income Treasury Bills Auction End -->
		
		<!-- SE Fix Income Treasury Bonds Auction Start -->
		arrColumn["ObjectDataString@bonds_type_km"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'TREASURY_BONDS_TYPE_BONDS_AUCTION')"/>");
		arrColumn["ObjectDataString@issue_date_km_fx_temp2"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'ISSUE_DATE_BONDS_AUCTION')"/>");
		arrColumn["ObjectDataString@_cur_code"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'FACE_CURRENCY_BONDS_AUCTION')"/>");
		arrColumn["ObjectDataString@_amt"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'FACE_VALUE_BONDS_AUCTION')"/>");
		arrColumn["ObjectDataString@arate_km_fx_temp2"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'RATE_BONDS_AUCTION')"/>");
		arrColumn["ObjectDataString@deb_accnt_treasury_bills_act_name"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'DEBIT_ACCOUNT_BONDS_AUCTION')"/>");
		arrColumn["ObjectDataString@unif_code_treasury_bills"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'UNIFIED_CODE_BONDS_AUCTION')"/>");
		arrColumn["ObjectDataString@book_keep_name_treasury_bills"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'BOOK_KEEPER_NAME_BONDS_AUCTION')"/>");
		arrColumn["ObjectDataString@book_keep_name_line2_treasury_bills"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'BOOK_KEEPER_BONDS_AUCTION')"/>");
		arrColumn["ObjectDataString@book_keep_code_treasury_bills"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'BOOK_KEEPER_UNIFIED_BONDS_AUCTION')"/>");
		arrColumn["ObjectDataString@email_fx_bond_auc"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'EMAIL_BONDS_AUCTION')"/>");
		arrColumn["ObjectDataString@tel_fx_bond_auction"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'TEL_BONDS_AUCTION')"/>");
		arrColumn["ObjectDataString@remarks_bond_auc_treasury_bills"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'REMARKS_BONDS_AUCTION')"/>");
		<!-- SE Fix Income Treasury Bonds Auction End -->
		
		<!-- SE Fix Income Treasury Bills Secondary Market Start -->
		arrColumn["ObjectDataString@settle_date"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'SETTLEMENT_DATE_BILLS_SECONDARY')"/>");
		arrColumn["ObjectDataString@bills_maturity_mkt_req"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'BILLS_MATURITY_BILLS_SECONDARY')"/>");
		arrColumn["ObjectDataString@select_sb_bills_secondary"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'SELL_BUY__BILLS_SECONDARY')"/>");
		arrColumn["ObjectDataString@face_value_mkt_req_secondary_bills_cur_code"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'FACE_CURR_BILLS_SECONDARY')"/>");
		arrColumn["ObjectDataString@face_value_mkt_req_secondary_bills_amt"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'FACE_VALUE_BILLS_SECONDARY')"/>");
		arrColumn["ObjectDataString@rate_mkt_req"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'RATE_BILLS_SECONDARY')"/>");
		arrColumn["ObjectDataString@debit_acc_mkt_req_act_name"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'DEBIT_ACCOUNT_BILLS_SECONDARY')"/>");
		arrColumn["ObjectDataString@credit_acc_mkt_req_act_name"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'CREDIT_ACCOUNT_BILLS_SECONDARY')"/>");
		arrColumn["ObjectDataString@email_mkt_req_secondary_bills"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'EMAIL_BILLS_SECONDARY')"/>");
		arrColumn["ObjectDataString@tel_mkt_req_secondary_bills"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'TEL_BILLS_SECONDARY')"/>");
		arrColumn["ObjectDataString@remarks_mkt_req"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'REMARKS_BILLS_SECONDARY')"/>");
		<!-- SE Fix Income Treasury Bills Secondary Market End -->
		
		
		arrColumn["ObjectDataString@date_settle"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'SETTLEMENT_DATE_BONDS_SECONDARY')"/>");
		arrColumn["ObjectDataString@maturity_date_bond_type"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'MATURITY_DATE_BONDS_SECONDARY')"/>");
		arrColumn["ObjectDataString@select_sb"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'SELL_BUY_BONDS_SECONDARY')"/>");
		arrColumn["ObjectDataString@face_value_secondary_bond_cur_code"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'FACE_CURR_BONDS_SECONDARY')"/>");
		arrColumn["ObjectDataString@face_value_secondary_bond_amt"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'FACE_VALUE_BONDS_SECONDARY')"/>");
		arrColumn["ObjectDataString@deb_accnt"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'RATE_BONDS_SECONDARY')"/>");
		arrColumn["ObjectDataString@deb_accnt_secondary_bonds_act_name"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'DEBIT_ACCOUNT_BONDS_SECONDARY')"/>");
		arrColumn["ObjectDataString@cred_accnt_act_name"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'CREDIT_ACCOUNT_BONDS_SECONDARY')"/>");
		arrColumn["ObjectDataString@unif_code_bonds_secondary"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'UNIFIED_CODE_BONDS_SECONDARY')"/>");
		arrColumn["ObjectDataString@book_keep_name_bonds_secondary"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'BOOK_KEEPER_NAME_BONDS_SECONDARY')"/>");
		arrColumn["ObjectDataString@book_keep_name_line2_secondary_bond"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'BOOK_KEEPER_BONDS_SECONDARY')"/>");
		arrColumn["ObjectDataString@book_keep_code_bonds_secondary"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'BOOK_KEEPER_UNIFIED_BONDS_SECONDARY')"/>");
		arrColumn["ObjectDataString@email_fx_bond_auc_bonds_secondary"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'EMAIL_BONDS_SECONDARY')"/>");
		arrColumn["ObjectDataString@tel_fx_bond_auc_sec"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'TEL_BONDS_SECONDARY')"/>");
		arrColumn["ObjectDataString@remarks_bond_auc"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'REMARKS_BONDS_SECONDARY')"/>");
		<!-- SE Fix Income Treasury Bonds Secondary Market End-->
		
		<!-- SE Fix Income Euro Bonds Buying Start -->
		arrColumn["ObjectDataString@maturity_date_euro_buy"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'MATURITY_DATE_BOND_BUYING')"/>");
		arrColumn["ObjectDataString@coupon_euro_buy"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'COUPON_BOND_BUYING')"/>");
		arrColumn["ObjectDataString@rating_euro_buy"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'RATING_BOND_BUYING')"/>");
		arrColumn["ObjectDataString@mrkt_price_fi"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'MARKET_BOND_BUYING')"/>");
		arrColumn["ObjectDataString@other_prices_fi"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'OTHER_BOND_BUYING')"/>");
		arrColumn["ObjectDataString@cust_phone_euro_buy"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'CUSTOMER_PHONE_BOND_BUYING')"/>");
		arrColumn["ObjectDataString@cust_mob_euro_buy"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'MOBILE_NUMBER_BOND_BUYING')"/>");
		arrColumn["ObjectDataString@cust_acc_euro_buy_act_name"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'ACCOUNT_NUMBER_BOND_BUYING')"/>");
		arrColumn["ObjectDataString@max_cost_euro_buy_cur_code"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'MAXIMUM_AMOUNT_BOND_BUYING')"/>");
		arrColumn["ObjectDataString@max_cost_euro_buy_amt"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'MAXIMUM_CURR_BOND_BUYING')"/>");
		arrColumn["ObjectDataString@custody_name_euro_buy"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'PURCHASED_SECURITIES_BOND_BUYING')"/>");
		<!-- SE Fix Income Euro Bonds Buying End-->		
		
		<!-- SE Fix Income Euro Bonds Selling Start -->
		arrColumn["ObjectDataString@maturity_date_euro_sell"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'MATURITY_DATE_BOND_SELLING')"/>");
		arrColumn["ObjectDataString@coupon_euro_sell"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'COUPON_BOND_SELLING')"/>");
		arrColumn["ObjectDataString@rating_euro_sell"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'RATING_BOND_SELLING')"/>");
		arrColumn["ObjectDataString@mrkt_price_fi_sell"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'MARKET_BOND_SELLING')"/>");
		arrColumn["ObjectDataString@other_prices_fi_sell"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'OTHER_BOND_SELLING')"/>");
		arrColumn["ObjectDataString@cust_phone_euro_sell"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'CUSTOMER_PHONE_BOND_SELLING')"/>");
		arrColumn["ObjectDataString@cust_mob_euro_sell"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'MOBILE_NUMBER_BOND_SELLING')"/>");
		arrColumn["ObjectDataString@cust_acc_euro_sell_act_name"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'ACCOUNT_NUMBER_BOND_SELLING')"/>");
		arrColumn["ObjectDataString@max_cost_euro_sell_cur_code"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'FACE_CURR_BOND_SELLING')"/>");
		arrColumn["ObjectDataString@max_cost_euro_sell_amt"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'FACE_VALUE_BOND_SELLING')"/>");
		<!-- SE Fix Income Euro Bonds Selling End -->
		
		<!-- SE Shares Subscribtion Start -->
		arrColumn["ObjectDataString@share_order_acc_act_name"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'ORDERING_ACCOUNT_SHARE_SUB')"/>");
		arrColumn["ObjectDataString@ssubs_name"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'FULL_NAME_SHARE_SUB')"/>");
		arrColumn["ObjectDataString@shares_address"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'ADDRESS_SHARE_SUB')"/>");
		arrColumn["ObjectDataString@shares_address_line_2"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'ADDRESS_LINE_SHARE_SUB')"/>");
		arrColumn["ObjectDataString@shares_tel_num"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'TEL_SHARE_SUB')"/>");
		arrColumn["ObjectDataString@shares_uni_code"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'UNIFIED_CODE_SHARE_SUB')"/>");
		arrColumn["ObjectDataString@shares_stock_name"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'STOCK_NAME_SHARE_SUB')"/>");
		arrColumn["ObjectDataString@shares_stock_symbol"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'STOCK_SYMBOL_SHARE_SUB')"/>");
		arrColumn["ObjectDataString@se_cur_code"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'CURRENCY_SHARE_SUB')"/>");
		arrColumn["ObjectDataString@shares_total_sub_amt"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'TOTAL_SUBS_SHARE_SUB')"/>");
		arrColumn["ObjectDataString@capital_incr"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'CAPITAL_INCR_SHARE_SUB')"/>");
		arrColumn["ObjectDataString@no_share_sub"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'NUM_OF_SHARES_SHARE_SUB')"/>");
		arrColumn["ObjectDataString@paid_amt"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'PAID_AMOUNT_SHARE_SUB')"/>");
		arrColumn["ObjectDataString@shares_paymt_method"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'METHOD_SHARE_SUB')"/>");
		arrColumn["ObjectDataString@share_cust_unicode"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'CUSTOMER_UNICODE_SHARE_SUB')"/>");
		arrColumn["ObjectDataString@share_remarks"] = new Array("String", "<xsl:value-of select="localization:getGTPString($language, 'REMARKS_SHARE_SUB')"/>");
		<!-- SE Shares Subscribtion End -->
		
		
		
		
		<!-- Secure Email End -->
	</xsl:template>
	
	<!-- FK Start -->
	<!--*************************-->
	<!-- SE Transaction columns *-->
	<!--*************************-->
	<xsl:template name="SETnx_Columns">
		<xsl:param name="isTemplate"/>

		<!-- Bank only -->
		<xsl:if test="security:isBank($rundata) and $isTemplate!='true'">
      		<!-- arrProductColumn["SETnx"][17] = "tnx_stat_code"; -->
			arrProductColumn["SETnx"][150] = "company_name";
			arrProductColumn["SETnx"][151] = "BOInputter@last_name";
			arrProductColumn["SETnx"][152] = "BOInputter@first_name";
			arrProductColumn["SETnx"][153] = "bo_inp_dttm";
			arrProductColumn["SETnx"][154] = "BOController@last_name";
			arrProductColumn["SETnx"][155] = "BOController@first_name";
			arrProductColumn["SETnx"][156] = "bo_ctl_dttm";
			arrProductColumn["SETnx"][157] = "BOReleaser@last_name";
			arrProductColumn["SETnx"][158] = "BOReleaser@first_name";
		</xsl:if>
		arrProductColumn["SETnx"][159] = "ObjectDataString@val_date";
		arrProductColumn["SETnx"][160] = "ObjectDataString@cus_debitacc_act_name";
		arrProductColumn["SETnx"][161] = "ObjectDataString@sefi_credit_account_act_name";
		arrProductColumn["SETnx"][162] = "ObjectDataString@rate_sefi";
		arrProductColumn["SETnx"][163] = "ObjectDataString@dealer_name_sefi";
		
		<!--SE Derivative Swap Start  -->
		arrProductColumn["SETnx"][164] = "ObjectDataString@swap_debit_account_act_name";
		arrProductColumn["SETnx"][165] = "ObjectDataString@swap_credit_account_act_name";
		arrProductColumn["SETnx"][166] = "ObjectDataString@value_date_swap_near";
		arrProductColumn["SETnx"][167] = "ObjectDataString@rate_swap_near";
		arrProductColumn["SETnx"][168] = "ObjectDataString@swap_credit_account_far_act_name";
		arrProductColumn["SETnx"][169] = "ObjectDataString@swap_debit_account_far_act_name";
		arrProductColumn["SETnx"][170] = "ObjectDataString@value_date_swap_far";
		arrProductColumn["SETnx"][171] = "ObjectDataString@rate_swap_far";
		arrProductColumn["SETnx"][172] = "ObjectDataString@dealer_name_swap";
		<!-- SE Derivative Swap End -->
		
		<!-- SE Derivative Forward Deals Start  -->
		arrProductColumn["SETnx"][173] = "ObjectDataString@fwd_credit_act_name";
		arrProductColumn["SETnx"][174] = "ObjectDataString@fwd_debit_act_name";
		arrProductColumn["SETnx"][175] = "ObjectDataString@fwd_value_date";
		arrProductColumn["SETnx"][176] = "ObjectDataString@rate_fwd_deal";
		arrProductColumn["SETnx"][177] = "ObjectDataString@dealer_name_fwd_deal";
		<!-- SE Derivative Forward Deals End  -->
		
		<!-- SE Derivative Deliverable Deals Start -->
		arrProductColumn["SETnx"][178] = "ObjectDataString@del_opt_strike_rate";
		arrProductColumn["SETnx"][179] = "ObjectDataString@put_ccy_currr_cur_code";
		arrProductColumn["SETnx"][180] = "ObjectDataString@call_ccy_cur_code";
		arrProductColumn["SETnx"][181] = "ObjectDataString@del_opt_exp_date";
		arrProductColumn["SETnx"][182] = "ObjectDataString@del_opt_pre_date";
		arrProductColumn["SETnx"][183] = "ObjectDataString@del_opt_option";
		arrProductColumn["SETnx"][184] = "ObjectDataString@premium_del_amount";
		arrProductColumn["SETnx"][185] = "ObjectDataString@transaction_amount_derivative";
		arrProductColumn["SETnx"][186] = "ObjectDataString@del_opt_credit_account_act_name";
		arrProductColumn["SETnx"][187] = "ObjectDataString@del_opt_debit_account_act_name";
		arrProductColumn["SETnx"][188] = "ObjectDataString@del_opt_option_type";
		arrProductColumn["SETnx"][189] = "ObjectDataString@del_opt_option_style";
		arrProductColumn["SETnx"][190] = "ObjectDataString@del_opt_option_cutoff";
		<!-- SE Derivative Deliverable Deals End -->
		
		<!-- SE Fix Income Treasury Bills Auction Start -->
		arrProductColumn["SETnx"][191] = "ObjectDataString@date_issue";
		arrProductColumn["SETnx"][192] = "ObjectDataString@date_maturity";
		arrProductColumn["SETnx"][193] = "ObjectDataString@face_value_treasury_bills_cur_code";
		arrProductColumn["SETnx"][194] = "ObjectDataString@face_value_treasury_bills_amt";
		arrProductColumn["SETnx"][195] = "ObjectDataString@rate_bill_auc";
		arrProductColumn["SETnx"][196] = "ObjectDataString@deb_accnt_tbills_act_name";
		arrProductColumn["SETnx"][197] = "ObjectDataString@email_fx_bill_auc";
		arrProductColumn["SETnx"][198] = "ObjectDataString@tel_fx_bill_auc";
		arrProductColumn["SETnx"][199] = "ObjectDataString@remarks_tr_fx_inc";
		<!-- SE Fix Income Treasury Bills Auction End -->
		
		<!-- SE Fix Income Treasury Bonds Auction Start -->
		arrProductColumn["SETnx"][200] = "ObjectDataString@bonds_type_km";
		arrProductColumn["SETnx"][201] = "ObjectDataString@issue_date_km_fx_temp2";
		arrProductColumn["SETnx"][202] = "ObjectDataString@_cur_code";
		arrProductColumn["SETnx"][203] = "ObjectDataString@_amt";
		arrProductColumn["SETnx"][204] = "ObjectDataString@arate_km_fx_temp2";
		arrProductColumn["SETnx"][205] = "ObjectDataString@deb_accnt_treasury_bills_act_name";
		arrProductColumn["SETnx"][206] = "ObjectDataString@unif_code_treasury_bills";
		arrProductColumn["SETnx"][207] = "ObjectDataString@book_keep_name_treasury_bills";
		arrProductColumn["SETnx"][208] = "ObjectDataString@book_keep_name_line2_treasury_bills";
		arrProductColumn["SETnx"][209] = "ObjectDataString@book_keep_code_treasury_bills";
		arrProductColumn["SETnx"][210] = "ObjectDataString@email_fx_bond_auc";
		arrProductColumn["SETnx"][211] = "ObjectDataString@tel_fx_bond_auction";
		arrProductColumn["SETnx"][212] = "ObjectDataString@remarks_bond_auc_treasury_bills";
		<!-- SE Fix Income Treasury Bonds Auction End -->
		
		<!-- SE Fix Income Treasury Bills Secondary Market Start -->
		arrProductColumn["SETnx"][213] = "ObjectDataString@settle_date";
		arrProductColumn["SETnx"][214] = "ObjectDataString@bills_maturity_mkt_req";
		arrProductColumn["SETnx"][215] = "ObjectDataString@select_sb_bills_secondary";
		arrProductColumn["SETnx"][216] = "ObjectDataString@face_value_mkt_req_secondary_bills_cur_code";
		arrProductColumn["SETnx"][217] = "ObjectDataString@face_value_mkt_req_secondary_bills_amt";
		arrProductColumn["SETnx"][218] = "ObjectDataString@rate_mkt_req";
		arrProductColumn["SETnx"][219] = "ObjectDataString@debit_acc_mkt_req_act_name";
		arrProductColumn["SETnx"][220] = "ObjectDataString@credit_acc_mkt_req_act_name";
		arrProductColumn["SETnx"][221] = "ObjectDataString@email_mkt_req_secondary_bills";
		arrProductColumn["SETnx"][222] = "ObjectDataString@tel_mkt_req_secondary_bills";
		arrProductColumn["SETnx"][223] = "ObjectDataString@remarks_mkt_req";
		<!-- SE Fix Income Treasury Bills Secondary Market End -->
		
		<!-- SE Fix Income Treasury Bonds Secondary Market Start -->
		arrProductColumn["SETnx"][224] = "ObjectDataString@date_settle";
		arrProductColumn["SETnx"][225] = "ObjectDataString@maturity_date_bond_type";
		arrProductColumn["SETnx"][226] = "ObjectDataString@select_sb";
		arrProductColumn["SETnx"][227] = "ObjectDataString@face_value_secondary_bond_cur_code";
		arrProductColumn["SETnx"][228] = "ObjectDataString@face_value_secondary_bond_amt";
		arrProductColumn["SETnx"][229] = "ObjectDataString@deb_accnt";
		arrProductColumn["SETnx"][230] = "ObjectDataString@deb_accnt_secondary_bonds_act_name";
		arrProductColumn["SETnx"][231] = "ObjectDataString@cred_accnt_act_name";
		arrProductColumn["SETnx"][232] = "ObjectDataString@unif_code_bonds_secondary";
		arrProductColumn["SETnx"][233] = "ObjectDataString@book_keep_name_bonds_secondary";
		arrProductColumn["SETnx"][234] = "ObjectDataString@book_keep_name_line2_secondary_bond";
		arrProductColumn["SETnx"][235] = "ObjectDataString@book_keep_code_bonds_secondary";
		arrProductColumn["SETnx"][236] = "ObjectDataString@email_fx_bond_auc_bonds_secondary";
		arrProductColumn["SETnx"][237] = "ObjectDataString@tel_fx_bond_auc_sec";
		arrProductColumn["SETnx"][238] = "ObjectDataString@remarks_bond_auc";
		<!-- SE Fix Income Treasury Bonds Secondary Market End-->
		
			<!-- SE Fix Income Euro Bonds Buying Start -->
		arrProductColumn["SETnx"][239] = "ObjectDataString@maturity_date_euro_buy";
		arrProductColumn["SETnx"][240] = "ObjectDataString@coupon_euro_buy";
		arrProductColumn["SETnx"][241] = "ObjectDataString@rating_euro_buy";
		arrProductColumn["SETnx"][242] = "ObjectDataString@mrkt_price_fi";
		arrProductColumn["SETnx"][243] = "ObjectDataString@other_prices_fi";
		arrProductColumn["SETnx"][244] = "ObjectDataString@cust_phone_euro_buy";
		arrProductColumn["SETnx"][245] = "ObjectDataString@cust_mob_euro_buy";
		arrProductColumn["SETnx"][246] = "ObjectDataString@cust_acc_euro_buy_act_name";
		arrProductColumn["SETnx"][247] = "ObjectDataString@max_cost_euro_buy_cur_code";
		arrProductColumn["SETnx"][248] = "ObjectDataString@max_cost_euro_buy_amt";
		arrProductColumn["SETnx"][249] = "ObjectDataString@custody_name_euro_buy";
		<!-- SE Fix Income Euro Bonds Buying End -->
		
		<!-- SE Fix Income Euro Bonds Selling Start -->
		arrProductColumn["SETnx"][250] = "ObjectDataString@maturity_date_euro_sell";
		arrProductColumn["SETnx"][251] = "ObjectDataString@coupon_euro_sell";
		arrProductColumn["SETnx"][252] = "ObjectDataString@rating_euro_sell";
		arrProductColumn["SETnx"][253] = "ObjectDataString@mrkt_price_fi_sell";
		arrProductColumn["SETnx"][254] = "ObjectDataString@other_prices_fi_sell";
		arrProductColumn["SETnx"][255] = "ObjectDataString@cust_phone_euro_sell";
		arrProductColumn["SETnx"][256] = "ObjectDataString@cust_mob_euro_sell";
		arrProductColumn["SETnx"][257] = "ObjectDataString@cust_acc_euro_sell_act_name";
		arrProductColumn["SETnx"][258] = "ObjectDataString@max_cost_euro_sell_cur_code";
		arrProductColumn["SETnx"][259] = "ObjectDataString@max_cost_euro_sell_amt";
		<!-- SE Fix Income Euro Bonds Selling End -->
		
		<!-- SE Shares Subscribtion Start -->
		arrProductColumn["SETnx"][260] = "ObjectDataString@share_order_acc_act_name";
		arrProductColumn["SETnx"][261] = "ObjectDataString@ssubs_name";
		arrProductColumn["SETnx"][262] = "ObjectDataString@shares_address";
		arrProductColumn["SETnx"][263] = "ObjectDataString@shares_address_line_2";
		arrProductColumn["SETnx"][264] = "ObjectDataString@shares_tel_num";
		arrProductColumn["SETnx"][265] = "ObjectDataString@shares_uni_code";
		arrProductColumn["SETnx"][266] = "ObjectDataString@shares_stock_name";
		arrProductColumn["SETnx"][267] = "ObjectDataString@shares_stock_symbol";
		arrProductColumn["SETnx"][268] = "ObjectDataString@se_cur_code";
		arrProductColumn["SETnx"][269] = "ObjectDataString@shares_total_sub_amt";
		arrProductColumn["SETnx"][270] = "ObjectDataString@capital_incr";
		arrProductColumn["SETnx"][271] = "ObjectDataString@no_share_sub";
		arrProductColumn["SETnx"][272] = "ObjectDataString@paid_amt";
		arrProductColumn["SETnx"][273] = "ObjectDataString@shares_paymt_method";
		arrProductColumn["SETnx"][274] = "ObjectDataString@share_cust_unicode";
		arrProductColumn["SETnx"][275] = "ObjectDataString@share_remarks";
		<!-- SE Shares Subscribtion End -->
		
	</xsl:template>
	<!--********************-->
	<!-- SE Master columns *-->
	<!--********************-->
	<xsl:template name="SE_Columns">
		<xsl:param name="isTemplate"/>
		<!-- Bank only -->
		<xsl:if test="security:isBank($rundata)and $isTemplate!='true'">
			arrProductColumn["SE"][120] = "company_name";
		</xsl:if>
		arrProductColumn["SE"][121] = "ObjectDataString@val_date";
		arrProductColumn["SE"][122] = "ObjectDataString@cus_debitacc_act_name";
		arrProductColumn["SE"][123] = "ObjectDataString@sefi_credit_account_act_name";
		arrProductColumn["SE"][124] = "ObjectDataString@rate_sefi";
		arrProductColumn["SE"][125] = "ObjectDataString@dealer_name_sefi";
		
		<!--SE Derivative Swap Start  -->
		arrProductColumn["SE"][126] = "ObjectDataString@swap_debit_account_act_name";
		arrProductColumn["SE"][127] = "ObjectDataString@swap_credit_account_act_name";
		arrProductColumn["SE"][128] = "ObjectDataString@value_date_swap_near";
		arrProductColumn["SE"][129] = "ObjectDataString@rate_swap_near";
		arrProductColumn["SE"][130] = "ObjectDataString@swap_credit_account_far_act_name";
		arrProductColumn["SE"][131] = "ObjectDataString@swap_debit_account_far_act_name";
		arrProductColumn["SE"][132] = "ObjectDataString@value_date_swap_far";
		arrProductColumn["SE"][133] = "ObjectDataString@rate_swap_far";
		arrProductColumn["SE"][134] = "ObjectDataString@dealer_name_swap";
		<!-- SE Derivative Swap End -->
		
			<!-- SE Derivative Forward Deals Start  -->
		arrProductColumn["SE"][135] = "ObjectDataString@fwd_credit_act_name";
		arrProductColumn["SE"][136] = "ObjectDataString@fwd_debit_act_name";
		arrProductColumn["SE"][137] = "ObjectDataString@fwd_value_date";
		arrProductColumn["SE"][138] = "ObjectDataString@rate_fwd_deal";
		arrProductColumn["SE"][139] = "ObjectDataString@dealer_name_fwd_deal";
		<!-- SE Derivative Forward Deals End  -->
		
		<!-- SE Derivative Deliverable Deals Start -->
		arrProductColumn["SE"][140] = "ObjectDataString@del_opt_strike_rate";
		arrProductColumn["SE"][141] = "ObjectDataString@put_ccy_currr_cur_code";
		arrProductColumn["SE"][142] = "ObjectDataString@call_ccy_cur_code";
		arrProductColumn["SE"][143] = "ObjectDataString@del_opt_exp_date";
		arrProductColumn["SE"][144] = "ObjectDataString@del_opt_pre_date";
		arrProductColumn["SE"][145] = "ObjectDataString@del_opt_option";
		arrProductColumn["SE"][146] = "ObjectDataString@premium_del_amount";
		arrProductColumn["SE"][147] = "ObjectDataString@transaction_amount_derivative";
		arrProductColumn["SE"][148] = "ObjectDataString@del_opt_credit_account_act_name";
		arrProductColumn["SE"][149] = "ObjectDataString@del_opt_debit_account_act_name";
		arrProductColumn["SE"][150] = "ObjectDataString@del_opt_option_type";
		arrProductColumn["SE"][151] = "ObjectDataString@del_opt_option_style";
		arrProductColumn["SE"][152] = "ObjectDataString@del_opt_option_cutoff";
		<!-- SE Derivative Deliverable Deals End -->
		
		<!-- SE Fix Income Treasury Bills Auction Start -->
		arrProductColumn["SE"][153] = "ObjectDataString@date_issue";
		arrProductColumn["SE"][154] = "ObjectDataString@date_maturity";
		arrProductColumn["SE"][155] = "ObjectDataString@face_value_treasury_bills_cur_code";
		arrProductColumn["SE"][156] = "ObjectDataString@face_value_treasury_bills_amt";
		arrProductColumn["SE"][157] = "ObjectDataString@rate_bill_auc";
		arrProductColumn["SE"][158] = "ObjectDataString@deb_accnt_tbills_act_name";
		arrProductColumn["SE"][159] = "ObjectDataString@email_fx_bill_auc";
		arrProductColumn["SE"][160] = "ObjectDataString@tel_fx_bill_auc";
		arrProductColumn["SE"][161] = "ObjectDataString@remarks_tr_fx_inc";
		<!-- SE Fix Income Treasury Bills Auction End -->
		
				<!-- SE Fix Income Treasury Bonds Auction Start -->
		arrProductColumn["SE"][162] = "ObjectDataString@bonds_type_km";
		arrProductColumn["SE"][163] = "ObjectDataString@issue_date_km_fx_temp2";
		arrProductColumn["SE"][164] = "ObjectDataString@_cur_code";
		arrProductColumn["SE"][165] = "ObjectDataString@_amt";
		arrProductColumn["SE"][166] = "ObjectDataString@arate_km_fx_temp2";
		arrProductColumn["SE"][167] = "ObjectDataString@deb_accnt_treasury_bills_act_name";
		arrProductColumn["SE"][168] = "ObjectDataString@unif_code_treasury_bills";
		arrProductColumn["SE"][169] = "ObjectDataString@book_keep_name_treasury_bills";
		arrProductColumn["SE"][170] = "ObjectDataString@book_keep_name_line2_treasury_bills";
		arrProductColumn["SE"][171] = "ObjectDataString@book_keep_code_treasury_bills";
		arrProductColumn["SE"][172] = "ObjectDataString@email_fx_bond_auc";
		arrProductColumn["SE"][173] = "ObjectDataString@tel_fx_bond_auction";
		arrProductColumn["SE"][174] = "ObjectDataString@remarks_bond_auc_treasury_bills";
		<!-- SE Fix Income Treasury Bonds Auction End -->
		
		<!-- SE Fix Income Treasury Bills Secondary Market Start -->
		arrProductColumn["SE"][175] = "ObjectDataString@settle_date";
		arrProductColumn["SE"][176] = "ObjectDataString@bills_maturity_mkt_req";
		arrProductColumn["SE"][177] = "ObjectDataString@select_sb_bills_secondary";
		arrProductColumn["SE"][178] = "ObjectDataString@face_value_mkt_req_secondary_bills_cur_code";
		arrProductColumn["SE"][179] = "ObjectDataString@face_value_mkt_req_secondary_bills_amt";
		arrProductColumn["SE"][180] = "ObjectDataString@rate_mkt_req";
		arrProductColumn["SE"][181] = "ObjectDataString@debit_acc_mkt_req_act_name";
		arrProductColumn["SE"][182] = "ObjectDataString@credit_acc_mkt_req_act_name";
		arrProductColumn["SE"][183] = "ObjectDataString@email_mkt_req_secondary_bills";
		arrProductColumn["SE"][184] = "ObjectDataString@tel_mkt_req_secondary_bills";
		arrProductColumn["SE"][185] = "ObjectDataString@remarks_mkt_req";
		<!-- SE Fix Income Treasury Bills Secondary Market End -->
		
				<!-- SE Fix Income Treasury Bonds Secondary Market Start -->
		arrProductColumn["SE"][186] = "ObjectDataString@date_settle";
		arrProductColumn["SE"][187] = "ObjectDataString@maturity_date_bond_type";
		arrProductColumn["SE"][188] = "ObjectDataString@select_sb";
		arrProductColumn["SE"][189] = "ObjectDataString@face_value_secondary_bond_cur_code";
		arrProductColumn["SE"][190] = "ObjectDataString@face_value_secondary_bond_amt";
		arrProductColumn["SE"][191] = "ObjectDataString@deb_accnt";
		arrProductColumn["SE"][192] = "ObjectDataString@deb_accnt_secondary_bonds_act_name";
		arrProductColumn["SE"][193] = "ObjectDataString@cred_accnt_act_name";
		arrProductColumn["SE"][194] = "ObjectDataString@unif_code_bonds_secondary";
		arrProductColumn["SE"][195] = "ObjectDataString@book_keep_name_bonds_secondary";
		arrProductColumn["SE"][196] = "ObjectDataString@book_keep_name_line2_secondary_bond";
		arrProductColumn["SE"][197] = "ObjectDataString@book_keep_code_bonds_secondary";
		arrProductColumn["SE"][198] = "ObjectDataString@email_fx_bond_auc_bonds_secondary";
		arrProductColumn["SE"][199] = "ObjectDataString@tel_fx_bond_auc_sec";
		arrProductColumn["SE"][200] = "ObjectDataString@remarks_bond_auc";
		<!-- SE Fix Income Treasury Bonds Secondary Market End-->
		
					<!-- SE Fix Income Euro Bonds Buying Start -->
		arrProductColumn["SE"][201] = "ObjectDataString@maturity_date_euro_buy";
		arrProductColumn["SE"][202] = "ObjectDataString@coupon_euro_buy";
		arrProductColumn["SE"][203] = "ObjectDataString@rating_euro_buy";
		arrProductColumn["SE"][204] = "ObjectDataString@mrkt_price_fi";
		arrProductColumn["SE"][205] = "ObjectDataString@other_prices_fi";
		arrProductColumn["SE"][206] = "ObjectDataString@cust_phone_euro_buy";
		arrProductColumn["SE"][207] = "ObjectDataString@cust_mob_euro_buy";
		arrProductColumn["SE"][208] = "ObjectDataString@cust_acc_euro_buy_act_name";
		arrProductColumn["SE"][209] = "ObjectDataString@max_cost_euro_buy_cur_code";
		arrProductColumn["SE"][210] = "ObjectDataString@max_cost_euro_buy_amt";
		arrProductColumn["SE"][211] = "ObjectDataString@custody_name_euro_buy";
		<!-- SE Fix Income Euro Bonds Buying End -->
		
		<!-- SE Fix Income Euro Bonds Selling Start -->
		arrProductColumn["SE"][212] = "ObjectDataString@maturity_date_euro_sell";
		arrProductColumn["SE"][213] = "ObjectDataString@coupon_euro_sell";
		arrProductColumn["SE"][214] = "ObjectDataString@rating_euro_sell";
		arrProductColumn["SE"][215] = "ObjectDataString@mrkt_price_fi_sell";
		arrProductColumn["SE"][216] = "ObjectDataString@other_prices_fi_sell";
		arrProductColumn["SE"][217] = "ObjectDataString@cust_phone_euro_sell";
		arrProductColumn["SE"][218] = "ObjectDataString@cust_mob_euro_sell";
		arrProductColumn["SE"][219] = "ObjectDataString@cust_acc_euro_sell_act_name";
		arrProductColumn["SE"][220] = "ObjectDataString@max_cost_euro_sell_cur_code";
		arrProductColumn["SE"][221] = "ObjectDataString@max_cost_euro_sell_amt";
		<!-- SE Fix Income Euro Bonds Selling End -->
		
			<!-- SE Shares Subscribtion Start -->
		arrProductColumn["SE"][222] = "ObjectDataString@share_order_acc_act_name";
		arrProductColumn["SE"][223] = "ObjectDataString@ssubs_name";
		arrProductColumn["SE"][224] = "ObjectDataString@shares_address";
		arrProductColumn["SE"][225] = "ObjectDataString@shares_address_line_2";
		arrProductColumn["SE"][226] = "ObjectDataString@shares_tel_num";
		arrProductColumn["SE"][227] = "ObjectDataString@shares_uni_code";
		arrProductColumn["SE"][228] = "ObjectDataString@shares_stock_name";
		arrProductColumn["SE"][229] = "ObjectDataString@shares_stock_symbol";
		arrProductColumn["SE"][230] = "ObjectDataString@se_cur_code";
		arrProductColumn["SE"][231] = "ObjectDataString@shares_total_sub_amt";
		arrProductColumn["SE"][232] = "ObjectDataString@capital_incr";
		arrProductColumn["SE"][233] = "ObjectDataString@no_share_sub";
		arrProductColumn["SE"][234] = "ObjectDataString@paid_amt";
		arrProductColumn["SE"][235] = "ObjectDataString@shares_paymt_method";
		arrProductColumn["SE"][236] = "ObjectDataString@share_cust_unicode";
		arrProductColumn["SE"][237] = "ObjectDataString@share_remarks";
		<!-- SE Shares Subscribtion End -->
	</xsl:template>


	<!--**********************-->
	<!-- SE Template columns *-->
	<!--**********************-->
	<xsl:template name="SETemplate_Columns">
		<xsl:param name="isTemplate"/>

		<!-- Bank only -->
		<xsl:if test="security:isBank($rundata)and $isTemplate!='true'">
			arrProductColumn["SETemplate"][113] = "company_name";
		</xsl:if>
		

		<!-- Object Data -->
		<xsl:if test="securityCheck:hasCompanyPermission($rundata,'se_display_po') or $isTemplate='true'">
			arrProductColumn["SETemplate"][114] = "ObjectDataString@po_ref_id";
		</xsl:if>
		
		arrProductColumn["SETemplate"][115] = "ObjectDataString@val_date";
		arrProductColumn["SETemplate"][116] = "ObjectDataString@cus_debitacc_act_name";
		arrProductColumn["SETemplate"][117] = "ObjectDataString@sefi_credit_account_act_name";
		arrProductColumn["SETemplate"][118] = "ObjectDataString@rate_sefi";
		arrProductColumn["SETemplate"][119] = "ObjectDataString@dealer_name_sefi";

		<!--SE Derivative Swap Start  -->
		arrProductColumn["SETemplate"][120] = "ObjectDataString@swap_debit_account_act_name";
		arrProductColumn["SETemplate"][121] = "ObjectDataString@swap_credit_account_act_name";
		arrProductColumn["SETemplate"][122] = "ObjectDataString@value_date_swap_near";
		arrProductColumn["SETemplate"][123] = "ObjectDataString@rate_swap_near";
		arrProductColumn["SETemplate"][124] = "ObjectDataString@swap_credit_account_far_act_name";
		arrProductColumn["SETemplate"][125] = "ObjectDataString@swap_debit_account_far_act_name";
		arrProductColumn["SETemplate"][126] = "ObjectDataString@value_date_swap_far";
		arrProductColumn["SETemplate"][127] = "ObjectDataString@rate_swap_far";
		arrProductColumn["SETemplate"][128] = "ObjectDataString@dealer_name_swap";
		<!-- SE Derivative Swap End -->
		
			<!-- SE Derivative Forward Deals Start  -->
		arrProductColumn["SETemplate"][129] = "ObjectDataString@fwd_credit_act_name";
		arrProductColumn["SETemplate"][130] = "ObjectDataString@fwd_debit_act_name";
		arrProductColumn["SETemplate"][131] = "ObjectDataString@fwd_value_date";
		arrProductColumn["SETemplate"][132] = "ObjectDataString@rate_fwd_deal";
		arrProductColumn["SETemplate"][133] = "ObjectDataString@dealer_name_fwd_deal";
		<!-- SE Derivative Forward Deals End -->
		
		<!-- SE Derivative Deliverable Deals Start -->
		arrProductColumn["SETemplate"][134] = "ObjectDataString@del_opt_strike_rate";
		arrProductColumn["SETemplate"][135] = "ObjectDataString@put_ccy_currr_cur_code";
		arrProductColumn["SETemplate"][136] = "ObjectDataString@call_ccy_cur_code";
		arrProductColumn["SETemplate"][137] = "ObjectDataString@del_opt_exp_date";
		arrProductColumn["SETemplate"][138] = "ObjectDataString@del_opt_pre_date";
		arrProductColumn["SETemplate"][139] = "ObjectDataString@del_opt_option";
		arrProductColumn["SETemplate"][140] = "ObjectDataString@premium_del_amount";
		arrProductColumn["SETemplate"][141] = "ObjectDataString@transaction_amount_derivative";
		arrProductColumn["SETemplate"][142] = "ObjectDataString@del_opt_credit_account_act_name";
		arrProductColumn["SETemplate"][143] = "ObjectDataString@del_opt_debit_account_act_name";
		arrProductColumn["SETemplate"][144] = "ObjectDataString@del_opt_option_type";
		arrProductColumn["SETemplate"][145] = "ObjectDataString@del_opt_option_style";
		arrProductColumn["SETemplate"][146] = "ObjectDataString@del_opt_option_cutoff";
		<!-- SE Derivative Deliverable Deals End -->
		
			<!-- SE Fix Income Treasury Bills Auction Start -->
		arrProductColumn["SETemplate"][147] = "ObjectDataString@date_issue";
		arrProductColumn["SETemplate"][148] = "ObjectDataString@date_maturity";
		arrProductColumn["SETemplate"][149] = "ObjectDataString@face_value_treasury_bills_cur_code";
		arrProductColumn["SETemplate"][150] = "ObjectDataString@face_value_treasury_bills_amt";
		arrProductColumn["SETemplate"][151] = "ObjectDataString@rate_bill_auc";
		arrProductColumn["SETemplate"][152] = "ObjectDataString@deb_accnt_tbills_act_name";
		arrProductColumn["SETemplate"][153] = "ObjectDataString@email_fx_bill_auc";
		arrProductColumn["SETemplate"][154] = "ObjectDataString@tel_fx_bill_auc";
		arrProductColumn["SETemplate"][155] = "ObjectDataString@remarks_tr_fx_inc";
		<!-- SE Fix Income Treasury Bills Auction End -->
		
						<!-- SE Fix Income Treasury Bonds Auction Start -->
		arrProductColumn["SETemplate"][156] = "ObjectDataString@bonds_type_km";
		arrProductColumn["SETemplate"][157] = "ObjectDataString@issue_date_km_fx_temp2";
		arrProductColumn["SETemplate"][158] = "ObjectDataString@_cur_code";
		arrProductColumn["SETemplate"][159] = "ObjectDataString@_amt";
		arrProductColumn["SETemplate"][160] = "ObjectDataString@arate_km_fx_temp2";
		arrProductColumn["SETemplate"][161] = "ObjectDataString@deb_accnt_treasury_bills_act_name";
		arrProductColumn["SETemplate"][162] = "ObjectDataString@unif_code_treasury_bills";
		arrProductColumn["SETemplate"][163] = "ObjectDataString@book_keep_name_treasury_bills";
		arrProductColumn["SETemplate"][164] = "ObjectDataString@book_keep_name_line2_treasury_bills";
		arrProductColumn["SETemplate"][165] = "ObjectDataString@book_keep_code_treasury_bills";
		arrProductColumn["SETemplate"][166] = "ObjectDataString@email_fx_bond_auc";
		arrProductColumn["SETemplate"][167] = "ObjectDataString@tel_fx_bond_auction";
		arrProductColumn["SETemplate"][168] = "ObjectDataString@remarks_bond_auc_treasury_bills";
		<!-- SE Fix Income Treasury Bonds Auction End -->
		
		<!-- SE Fix Income Treasury Bills Secondary Market Start -->
		arrProductColumn["SETemplate"][169] = "ObjectDataString@settle_date";
		arrProductColumn["SETemplate"][170] = "ObjectDataString@bills_maturity_mkt_req";
		arrProductColumn["SETemplate"][171] = "ObjectDataString@select_sb_bills_secondary";
		arrProductColumn["SETemplate"][172] = "ObjectDataString@face_value_mkt_req_secondary_bills_cur_code";
		arrProductColumn["SETemplate"][173] = "ObjectDataString@face_value_mkt_req_secondary_bills_amt";
		arrProductColumn["SETemplate"][174] = "ObjectDataString@rate_mkt_req";
		arrProductColumn["SETemplate"][175] = "ObjectDataString@debit_acc_mkt_req_act_name";
		arrProductColumn["SETemplate"][176] = "ObjectDataString@credit_acc_mkt_req_act_name";
		arrProductColumn["SETemplate"][177] = "ObjectDataString@email_mkt_req_secondary_bills";
		arrProductColumn["SETemplate"][178] = "ObjectDataString@tel_mkt_req_secondary_bills";
		arrProductColumn["SETemplate"][179] = "ObjectDataString@remarks_mkt_req";
		<!-- SE Fix Income Treasury Bills Secondary Market End -->
		
				<!-- SE Fix Income Treasury Bonds Secondary Market Start -->
		arrProductColumn["SETemplate"][180] = "ObjectDataString@date_settle";
		arrProductColumn["SETemplate"][181] = "ObjectDataString@maturity_date_bond_type";
		arrProductColumn["SETemplate"][182] = "ObjectDataString@select_sb";
		arrProductColumn["SETemplate"][183] = "ObjectDataString@face_value_secondary_bond_cur_code";
		arrProductColumn["SETemplate"][184] = "ObjectDataString@face_value_secondary_bond_amt";
		arrProductColumn["SETemplate"][185] = "ObjectDataString@deb_accnt";
		arrProductColumn["SETemplate"][186] = "ObjectDataString@deb_accnt_secondary_bonds_act_name";
		arrProductColumn["SETemplate"][187] = "ObjectDataString@cred_accnt_act_name";
		arrProductColumn["SETemplate"][188] = "ObjectDataString@unif_code_bonds_secondary";
		arrProductColumn["SETemplate"][189] = "ObjectDataString@book_keep_name_bonds_secondary";
		arrProductColumn["SETemplate"][190] = "ObjectDataString@book_keep_name_line2_secondary_bond";
		arrProductColumn["SETemplate"][191] = "ObjectDataString@book_keep_code_bonds_secondary";
		arrProductColumn["SETemplate"][192] = "ObjectDataString@email_fx_bond_auc_bonds_secondary";
		arrProductColumn["SETemplate"][193] = "ObjectDataString@tel_fx_bond_auc_sec";
		arrProductColumn["SETemplate"][194] = "ObjectDataString@remarks_bond_auc";
		<!-- SE Fix Income Treasury Bonds Secondary Market End-->
		
							<!-- SE Fix Income Euro Bonds Buying Start -->
		arrProductColumn["SETemplate"][195] = "ObjectDataString@maturity_date_euro_buy";
		arrProductColumn["SETemplate"][196] = "ObjectDataString@coupon_euro_buy";
		arrProductColumn["SETemplate"][197] = "ObjectDataString@rating_euro_buy";
		arrProductColumn["SETemplate"][198] = "ObjectDataString@mrkt_price_fi";
		arrProductColumn["SETemplate"][199] = "ObjectDataString@other_prices_fi";
		arrProductColumn["SETemplate"][200] = "ObjectDataString@cust_phone_euro_buy";
		arrProductColumn["SETemplate"][201] = "ObjectDataString@cust_mob_euro_buy";
		arrProductColumn["SETemplate"][202] = "ObjectDataString@cust_acc_euro_buy_act_name";
		arrProductColumn["SETemplate"][203] = "ObjectDataString@max_cost_euro_buy_cur_code";
		arrProductColumn["SETemplate"][204] = "ObjectDataString@max_cost_euro_buy_amt";
		arrProductColumn["SETemplate"][205] = "ObjectDataString@custody_name_euro_buy";
		<!-- SE Fix Income Euro Bonds Buying End -->
		
		<!-- SE Fix Income Euro Bonds Selling Start -->
		arrProductColumn["SETemplate"][206] = "ObjectDataString@maturity_date_euro_sell";
		arrProductColumn["SETemplate"][207] = "ObjectDataString@coupon_euro_sell";
		arrProductColumn["SETemplate"][208] = "ObjectDataString@rating_euro_sell";
		arrProductColumn["SETemplate"][209] = "ObjectDataString@mrkt_price_fi_sell";
		arrProductColumn["SETemplate"][210] = "ObjectDataString@other_prices_fi_sell";
		arrProductColumn["SETemplate"][211] = "ObjectDataString@cust_phone_euro_sell";
		arrProductColumn["SETemplate"][212] = "ObjectDataString@cust_mob_euro_sell";
		arrProductColumn["SETemplate"][213] = "ObjectDataString@cust_acc_euro_sell_act_name";
		arrProductColumn["SETemplate"][214] = "ObjectDataString@max_cost_euro_sell_cur_code";
		arrProductColumn["SETemplate"][215] = "ObjectDataString@max_cost_euro_sell_amt";
		<!-- SE Fix Income Euro Bonds Selling End -->
		
			<!-- SE Shares Subscribtion Start -->
		arrProductColumn["SETemplate"][216] = "ObjectDataString@share_order_acc_act_name";
		arrProductColumn["SETemplate"][217] = "ObjectDataString@ssubs_name";
		arrProductColumn["SETemplate"][218] = "ObjectDataString@shares_address";
		arrProductColumn["SETemplate"][219] = "ObjectDataString@shares_address_line_2";
		arrProductColumn["SETemplate"][220] = "ObjectDataString@shares_tel_num";
		arrProductColumn["SETemplate"][221] = "ObjectDataString@shares_uni_code";
		arrProductColumn["SETemplate"][222] = "ObjectDataString@shares_stock_name";
		arrProductColumn["SETemplate"][223] = "ObjectDataString@shares_stock_symbol";
		arrProductColumn["SETemplate"][224] = "ObjectDataString@se_cur_code";
		arrProductColumn["SETemplate"][225] = "ObjectDataString@shares_total_sub_amt";
		arrProductColumn["SETemplate"][226] = "ObjectDataString@capital_incr";
		arrProductColumn["SETemplate"][227] = "ObjectDataString@no_share_sub";
		arrProductColumn["SETemplate"][228] = "ObjectDataString@paid_amt";
		arrProductColumn["SETemplate"][229] = "ObjectDataString@shares_paymt_method";
		arrProductColumn["SETemplate"][230] = "ObjectDataString@share_cust_unicode";
		arrProductColumn["SETemplate"][231] = "ObjectDataString@share_remarks";
		<!-- SE Shares Subscribtion End -->
	</xsl:template>
	<!-- FK End -->

	<!--*************************-->
	<!-- LC Transaction columns  -->
	<!-- 
		Include the contact details columns in LC specific column array
	 -->
	<!--*************************-->
	<xsl:template name="ICTnx_Columns">
		<xsl:param name="isTemplate"/>
		<!-- Bank only -->
		<xsl:if test="security:isBank($rundata) and $isTemplate!='true'">
			arrProductColumn["ICTnx"][150] = "company_name";
			arrProductColumn["ICTnx"][151] = "BOInputter@last_name";
			arrProductColumn["ICTnx"][152] = "BOInputter@first_name";
			arrProductColumn["ICTnx"][153] = "bo_inp_dttm";
			arrProductColumn["ICTnx"][154] = "BOController@last_name";
			arrProductColumn["ICTnx"][155] = "BOController@first_name";
			arrProductColumn["ICTnx"][156] = "bo_ctl_dttm";
			arrProductColumn["ICTnx"][157] = "BOReleaser@last_name";
			arrProductColumn["ICTnx"][158] = "BOReleaser@first_name";
		</xsl:if>
		<!-- Object Data -->
		<xsl:if test="securityCheck:hasCompanyPermission($rundata,'ic_display_po') or $isTemplate='true'">
			arrProductColumn["ICTnx"][159] = "ObjectDataString@po_ref_id";
		</xsl:if>
		
		arrProductColumn["ICTnx"][160] = "ObjectDataString@bic_code";
		arrProductColumn["ICTnx"][161] = "ObjectDataString@tax_card_no";
		arrProductColumn["ICTnx"][162] = "ObjectDataString@iban_ac_no";
		
	</xsl:template>	
	
	<xsl:template name="SGTnx_Columns">
		<xsl:param name="isTemplate"/>
		<!-- Bank only -->
		<xsl:if test="security:isBank($rundata) and $isTemplate!='true'">
			arrProductColumn["SGTnx"][150] = "company_name";
			arrProductColumn["SGTnx"][151] = "BOInputter@last_name";
			arrProductColumn["SGTnx"][152] = "BOInputter@first_name";
			arrProductColumn["SGTnx"][153] = "bo_inp_dttm";
			arrProductColumn["SGTnx"][154] = "BOController@last_name";
			arrProductColumn["SGTnx"][155] = "BOController@first_name";
			arrProductColumn["SGTnx"][156] = "bo_ctl_dttm";
			arrProductColumn["SGTnx"][157] = "BOReleaser@last_name";
			arrProductColumn["SGTnx"][158] = "BOReleaser@first_name";
		</xsl:if>
		<!-- Object Data -->
		<xsl:if test="securityCheck:hasCompanyPermission($rundata,'ic_display_po') or $isTemplate='true'">
			arrProductColumn["SGTnx"][159] = "ObjectDataString@po_ref_id";
		</xsl:if>
		
		arrProductColumn["SGTnx"][160] = "ObjectDataString@product_type";
		
	</xsl:template>
	<xsl:template name="ELTnx_Columns">
		<xsl:param name="isTemplate"/>
		<!-- Bank only -->
		<xsl:if test="security:isBank($rundata) and $isTemplate!='true'">
			arrProductColumn["ELTnx"][150] = "company_name";
			arrProductColumn["ELTnx"][151] = "BOInputter@last_name";
			arrProductColumn["ELTnx"][152] = "BOInputter@first_name";
			arrProductColumn["ELTnx"][153] = "bo_inp_dttm";
			arrProductColumn["ELTnx"][154] = "BOController@last_name";
			arrProductColumn["ELTnx"][155] = "BOController@first_name";
			arrProductColumn["ELTnx"][156] = "bo_ctl_dttm";
			arrProductColumn["ELTnx"][157] = "BOReleaser@last_name";
			arrProductColumn["ELTnx"][158] = "BOReleaser@first_name";
		</xsl:if>
		<!-- SWIFT 2018 -->
		<xsl:if test="$swift2018Enabled">
			arrProductColumn["ELTnx"][159] = "Narrative@splPaymentBeneficiary";
			arrProductColumn["ELTnx"][160] = "Narrative@splPaymentReceiving";
			arrProductColumn["ELTnx"][161] = "RequestedConfirmationParty@name";
			arrProductColumn["ELTnx"][162] = "RequestedConfirmationParty@address_line_1";
			arrProductColumn["ELTnx"][163] = "RequestedConfirmationParty@address_line_2";
			arrProductColumn["ELTnx"][164] = "RequestedConfirmationParty@dom";
			arrProductColumn["ELTnx"][165] = "RequestedConfirmationParty@iso_code";
			arrProductColumn["ELTnx"][166] = "period_presentation_days"; 
			arrProductColumn["ELTnx"][167] = "req_conf_party_flag";	
			arrProductColumn["ELTnx"][171] = "Narrative@legacyPartialShipment";
			arrProductColumn["ELTnx"][172] = "Narrative@legacyTranShipment";
			arrProductColumn["ELTnx"][173] = "Narrative@legacyPeriodOfPresentation";
		</xsl:if>
		arrProductColumn["ELTnx"][168] = "Narrative@senderToReceiver";
		arrProductColumn["ELTnx"][169] = "Narrative@paymentInstructions";
		arrProductColumn["ELTnx"][170] = "Narrative@additionalAmount"
		
		<!-- Object Data -->
		<xsl:if test="securityCheck:hasCompanyPermission($rundata,'ic_display_po') or $isTemplate='true'">
			arrProductColumn["ELTnx"][174] = "ObjectDataString@po_ref_id";
		</xsl:if>
		
		arrProductColumn["ELTnx"][175] = "ObjectDataString@operative_flag";
		
	</xsl:template>
			
</xsl:stylesheet>