<?xml version="1.0"?>
<xsl:stylesheet version="1.0"
	xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
	
	
	<xsl:template name="product-additional-fields">

	<!-- Custmization Starts Product Reference Secure Email File Upload -->
		<xsl:if test="product">
			<additional_field name="product" type="string" scope="master" description="Product Reference">
				<xsl:value-of select="product" />
			</additional_field>
		</xsl:if>
		<!-- End -->
	
	<xsl:if test="type_sub_se_fi"><additional_field name="type_sub_se_fi" type="string" scope="master">
				<xsl:value-of select="type_sub_se_fi"/>
	</additional_field> </xsl:if>
	
	<xsl:if test="type_sub_se"><additional_field name="type_sub_se" type="string" scope="master">
				<xsl:value-of select="type_sub_se"/>
	</additional_field> </xsl:if>
	
	<xsl:if test="val_date"><additional_field name="val_date" type="string" scope="master">
				<xsl:value-of select="val_date"/>
	</additional_field> </xsl:if>
	
	<xsl:if test="cus_debitacc_act_name"><additional_field name="cus_debitacc_act_name" type="string" scope="master">
				<xsl:value-of select="cus_debitacc_act_name"/>
	</additional_field> </xsl:if>
	
	<xsl:if test="sefi_credit_account_act_name"><additional_field name="sefi_credit_account_act_name" type="string" scope="master">
				<xsl:value-of select="sefi_credit_account_act_name"/>
	</additional_field> </xsl:if>
	
	<xsl:if test="dealer_name_sefi"><additional_field name="dealer_name_sefi" type="string" scope="master">
				<xsl:value-of select="dealer_name_sefi"/>
	</additional_field> </xsl:if>
	
	<xsl:if test="rate_sefi"><additional_field name="rate_sefi" type="string" scope="master">
				<xsl:value-of select="rate_sefi"/>
	</additional_field> </xsl:if>
	<xsl:if test="fwd_credit_act_name"><additional_field name="fwd_credit_act_name" type="string" scope="master">
				<xsl:value-of select="fwd_credit_act_name"/>
	</additional_field> </xsl:if>
	<xsl:if test="swap_debit_account_act_name"><additional_field name="swap_debit_account_act_name" type="string" scope="master">
				<xsl:value-of select="swap_debit_account_act_name"/>
	</additional_field> </xsl:if>
	<xsl:if test="swap_credit_account_act_name"><additional_field name="swap_credit_account_act_name" type="string" scope="master">
				<xsl:value-of select="swap_credit_account_act_name"/>
	</additional_field> </xsl:if>
	<xsl:if test="value_date_swap_near"><additional_field name="value_date_swap_near" type="string" scope="master">
				<xsl:value-of select="value_date_swap_near"/>
	</additional_field> </xsl:if>
	<xsl:if test="rate_swap_near"><additional_field name="rate_swap_near" type="string" scope="master">
				<xsl:value-of select="rate_swap_near"/>
	</additional_field> </xsl:if>
	<xsl:if test="swap_credit_account_far_act_name"><additional_field name="swap_credit_account_far_act_name" type="string" scope="master">
				<xsl:value-of select="swap_credit_account_far_act_name"/>
	</additional_field> </xsl:if>
	<xsl:if test="swap_debit_account_far_act_name"><additional_field name="swap_debit_account_far_act_name" type="string" scope="master">
				<xsl:value-of select="swap_debit_account_far_act_name"/>
	</additional_field> </xsl:if>
	<xsl:if test="value_date_swap_far"><additional_field name="value_date_swap_far" type="string" scope="master">
				<xsl:value-of select="value_date_swap_far"/>
	</additional_field> </xsl:if>
	<xsl:if test="rate_swap_far"><additional_field name="rate_swap_far" type="string" scope="master">
				<xsl:value-of select="rate_swap_far"/>
	</additional_field> </xsl:if>
	<xsl:if test="dealer_name_swap"><additional_field name="dealer_name_swap" type="string" scope="master">
				<xsl:value-of select="dealer_name_swap"/>
	</additional_field> </xsl:if>
	<xsl:if test="fwd_debit_act_name"><additional_field name="fwd_debit_act_name" type="string" scope="master">
				<xsl:value-of select="fwd_debit_act_name"/>
	</additional_field> </xsl:if>	
	<xsl:if test="fwd_value_date"><additional_field name="fwd_value_date" type="string" scope="master">
				<xsl:value-of select="fwd_value_date"/>
	</additional_field> </xsl:if>
	
	<xsl:if test="rate_fwd_deal"><additional_field name="rate_fwd_deal" type="string" scope="master">
				<xsl:value-of select="rate_fwd_deal"/>
	</additional_field> </xsl:if>
	<xsl:if test="dealer_name_fwd_deal"><additional_field name="dealer_name_fwd_deal" type="string" scope="master">
				<xsl:value-of select="dealer_name_fwd_deal"/>
	</additional_field> </xsl:if>
	
	<xsl:if test="del_opt_strike_rate"><additional_field name="del_opt_strike_rate" type="string" scope="master">
				<xsl:value-of select="del_opt_strike_rate"/>
	</additional_field> </xsl:if>
	
	<xsl:if test="del_opt_exp_date"><additional_field name="del_opt_exp_date" type="string" scope="master">
				<xsl:value-of select="del_opt_exp_date"/>
	</additional_field> </xsl:if>
	<xsl:if test="del_opt_pre_date"><additional_field name="del_opt_pre_date" type="string" scope="master">
				<xsl:value-of select="del_opt_pre_date"/>
	</additional_field> </xsl:if>
	<xsl:if test="del_opt_option"><additional_field name="del_opt_option" type="string" scope="master">
				<xsl:value-of select="del_opt_option"/>
	</additional_field> </xsl:if>
	<xsl:if test="del_opt_debit_account_act_name"><additional_field name="del_opt_debit_account_act_name" type="string" scope="master">
				<xsl:value-of select="del_opt_debit_account_act_name"/>
	</additional_field> </xsl:if>
	<xsl:if test="del_opt_credit_account_act_name"><additional_field name="del_opt_credit_account" type="string" scope="master">
				<xsl:value-of select="del_opt_credit_account_act_name"/>
	</additional_field> </xsl:if>
	<xsl:if test="del_opt_option_type"><additional_field name="del_opt_option_type" type="string" scope="master">
				<xsl:value-of select="del_opt_option_type"/>
	</additional_field> </xsl:if>
	<xsl:if test="del_opt_option_cutoff"><additional_field name="del_opt_option_cutoff" type="string" scope="master">
				<xsl:value-of select="del_opt_option_cutoff"/>
	</additional_field> </xsl:if>
	<xsl:if test="del_opt_option_style"><additional_field name="del_opt_option_style" type="string" scope="master">
				<xsl:value-of select="del_opt_option_style"/>
	</additional_field> </xsl:if>
	<xsl:if test="premium_del_amount"><additional_field name="premium_del_amount" type="string" scope="master">
				<xsl:value-of select="premium_del_amount"/>
	</additional_field> </xsl:if>
	<xsl:if test="transaction_amount_derivative"><additional_field name="transaction_amount_derivative" type="string" scope="master">
				<xsl:value-of select="transaction_amount_derivative"/>
	</additional_field> </xsl:if>
	<xsl:if test="call_ccy"><additional_field name="call_ccy" type="string" scope="master">
				<xsl:value-of select="call_ccy"/>
	</additional_field> </xsl:if>
	<xsl:if test="put_ccy_currr_cur_code"><additional_field name="put_ccy_currr_cur_code" type="string" scope="master">
				<xsl:value-of select="put_ccy_currr_cur_code"/>
	</additional_field> </xsl:if>
	<xsl:if test="put_ccy_currr_amt"><additional_field name="put_ccy_currr_amt" type="string" scope="master">
				<xsl:value-of select="put_ccy_currr_amt"/>
	</additional_field> </xsl:if>
	<xsl:if test="call_ccy_cur_code"><additional_field name="call_ccy_cur_code" type="string" scope="master">
				<xsl:value-of select="call_ccy_cur_code"/>
	</additional_field> </xsl:if>
	<xsl:if test="call_ccy_amt"><additional_field name="call_ccy_amt" type="string" scope="master">
				<xsl:value-of select="call_ccy_amt"/>
	</additional_field> </xsl:if>
	<xsl:if test="premium_del_amount_cur_code"><additional_field name="premium_del_amount_cur_code" type="string" scope="master">
				<xsl:value-of select="premium_del_amount_cur_code"/>
	</additional_field> </xsl:if>
	<xsl:if test="premium_del_amount_amt"><additional_field name="premium_del_amount_amt" type="string" scope="master">
				<xsl:value-of select="premium_del_amount_amt"/>
	</additional_field> </xsl:if>
	<xsl:if test="transaction_amount_derivative_cur_code"><additional_field name="transaction_amount_derivative_cur_code" type="string" scope="master">
				<xsl:value-of select="transaction_amount_derivative_cur_code"/>
	</additional_field> </xsl:if>
	<xsl:if test="transaction_amount_derivative_amt"><additional_field name="transaction_amount_derivative_amt" type="string" scope="master">
				<xsl:value-of select="transaction_amount_derivative_amt"/>
	</additional_field> </xsl:if>
	<xsl:if test="date_maturity"><additional_field name="date_maturity" type="string" scope="master">
				<xsl:value-of select="date_maturity"/>
	</additional_field> </xsl:if>
	<xsl:if test="date_issue"><additional_field name="date_issue" type="string" scope="master">
				<xsl:value-of select="date_issue"/>
	</additional_field> </xsl:if>
	<xsl:if test="face_value_treasury_bills_cur_code"><additional_field name="face_value_treasury_bills_cur_code" type="string" scope="master">
				<xsl:value-of select="face_value_treasury_bills_cur_code"/>
	</additional_field> </xsl:if>
	<xsl:if test="face_value_treasury_bills_amt"><additional_field name="face_value_treasury_bills_amt" type="string" scope="master">
				<xsl:value-of select="face_value_treasury_bills_amt"/>
	</additional_field> </xsl:if>
	<xsl:if test="rate_bill_auc"><additional_field name="rate_bill_auc" type="string" scope="master">
				<xsl:value-of select="rate_bill_auc"/>
	</additional_field> </xsl:if>
	<xsl:if test="deb_accnt_tbills_act_name"><additional_field name="deb_accnt_tbills_act_name" type="string" scope="master">
				<xsl:value-of select="deb_accnt_tbills_act_name"/>
	</additional_field> </xsl:if>
	<xsl:if test="email_fx_bill_auc"><additional_field name="email_fx_bill_auc" type="string" scope="master">
				<xsl:value-of select="email_fx_bill_auc"/>
	</additional_field> </xsl:if>
	<xsl:if test="tel_fx_bill_auc"><additional_field name="tel_fx_bill_auc" type="string" scope="master">
				<xsl:value-of select="tel_fx_bill_auc"/>
	</additional_field> </xsl:if>
	<xsl:if test="remarks_tr_fx_inc"><additional_field name="remarks_tr_fx_inc" type="string" scope="master">
				<xsl:value-of select="remarks_tr_fx_inc"/>
	</additional_field> </xsl:if>
	<xsl:if test="bonds_type_km"><additional_field name="bonds_type_km" type="string" scope="master">
				<xsl:value-of select="bonds_type_km"/>
	</additional_field> </xsl:if>
	<xsl:if test="issue_date_km_fx_temp2"><additional_field name="issue_date_km_fx_temp2" type="string" scope="master">
				<xsl:value-of select="issue_date_km_fx_temp2"/>
	</additional_field> </xsl:if>
	<xsl:if test="_cur_code"><additional_field name="_cur_code" type="string" scope="master">
				<xsl:value-of select="_cur_code"/>
	</additional_field> </xsl:if>
	<xsl:if test="_amt"><additional_field name="_amt" type="string" scope="master">
				<xsl:value-of select="_amt"/>
	</additional_field> </xsl:if>
	<xsl:if test="arate_km_fx_temp2"><additional_field name="arate_km_fx_temp2" type="string" scope="master">
				<xsl:value-of select="arate_km_fx_temp2"/>
	</additional_field> </xsl:if>
	<xsl:if test="deb_accnt_treasury_bills_act_name"><additional_field name="deb_accnt_treasury_bills_act_name" type="string" scope="master">
				<xsl:value-of select="deb_accnt_treasury_bills_act_name"/>
	</additional_field> </xsl:if>
	<xsl:if test="unif_code_treasury_bills"><additional_field name="unif_code_treasury_bills" type="string" scope="master">
				<xsl:value-of select="unif_code_treasury_bills"/>
	</additional_field> </xsl:if>
	<xsl:if test="book_keep_name_treasury_bills"><additional_field name="book_keep_name_treasury_bills" type="string" scope="master">
				<xsl:value-of select="book_keep_name_treasury_bills"/>
	</additional_field> </xsl:if>
	<xsl:if test="book_keep_name_line2_treasury_bills"><additional_field name="book_keep_name_line2_treasury_bills" type="string" scope="master">
				<xsl:value-of select="book_keep_name_line2_treasury_bills"/>
	</additional_field> </xsl:if>
	<xsl:if test="book_keep_code_treasury_bills"><additional_field name="book_keep_code_treasury_bills" type="string" scope="master">
				<xsl:value-of select="book_keep_code_treasury_bills"/>
	</additional_field> </xsl:if>
	<xsl:if test="email_fx_bond_auc"><additional_field name="email_fx_bond_auc" type="string" scope="master">
				<xsl:value-of select="email_fx_bond_auc"/>
	</additional_field> </xsl:if>
	<xsl:if test="tel_fx_bond_auction"><additional_field name="tel_fx_bond_auction" type="string" scope="master">
				<xsl:value-of select="tel_fx_bond_auction"/>
	</additional_field> </xsl:if>
	<xsl:if test="remarks_bond_auc_treasury_bills"><additional_field name="remarks_bond_auc_treasury_bills" type="string" scope="master">
				<xsl:value-of select="remarks_bond_auc_treasury_bills"/>
	</additional_field> </xsl:if>
	<!-- Bills Secondary -->
	<xsl:if test="bills_maturity_mkt_req"><additional_field name="bills_maturity_mkt_req" type="string" scope="master">
				<xsl:value-of select="bills_maturity_mkt_req"/>
	</additional_field> </xsl:if>
	<xsl:if test="settle_date"><additional_field name="settle_date" type="string" scope="master">
				<xsl:value-of select="settle_date"/>
	</additional_field> </xsl:if>
	<xsl:if test="select_sb_bills_secondary"><additional_field name="select_sb_bills_secondary" type="string" scope="master">
				<xsl:value-of select="select_sb_bills_secondary"/>
	</additional_field> </xsl:if>
	<xsl:if test="face_value_mkt_req_secondary_bills_cur_code"><additional_field name="face_value_mkt_req_secondary_bills_cur_code" type="string" scope="master">
				<xsl:value-of select="face_value_mkt_req_secondary_bills_cur_code"/>
	</additional_field> </xsl:if>
	<xsl:if test="face_value_mkt_req_secondary_bills_amt"><additional_field name="face_value_mkt_req_secondary_bills_amt" type="string" scope="master">
				<xsl:value-of select="face_value_mkt_req_secondary_bills_amt"/>
	</additional_field> </xsl:if>
	<xsl:if test="rate_mkt_req"><additional_field name="rate_mkt_req" type="string" scope="master">
				<xsl:value-of select="rate_mkt_req"/>
	</additional_field> </xsl:if>
	<xsl:if test="debit_acc_mkt_req_act_name"><additional_field name="debit_acc_mkt_req_act_name" type="string" scope="master">
				<xsl:value-of select="debit_acc_mkt_req_act_name"/>
	</additional_field> </xsl:if> 
	<xsl:if test="credit_acc_mkt_req_act_name"><additional_field name="credit_acc_mkt_req_act_name" type="string" scope="master">
				<xsl:value-of select="credit_acc_mkt_req_act_name"/>
	</additional_field> </xsl:if>
	<xsl:if test="email_mkt_req_secondary_bills"><additional_field name="email_mkt_req_secondary_bills" type="string" scope="master">
				<xsl:value-of select="email_mkt_req_secondary_bills"/>
	</additional_field> </xsl:if>
	<xsl:if test="tel_mkt_req_secondary_bills"><additional_field name="tel_mkt_req_secondary_bills" type="string" scope="master">
				<xsl:value-of select="tel_mkt_req_secondary_bills"/>
	</additional_field> </xsl:if>
	<xsl:if test="remarks_mkt_req"><additional_field name="remarks_mkt_req" type="string" scope="master">
				<xsl:value-of select="remarks_mkt_req"/>
	</additional_field> </xsl:if>
	<!-- Euro Buying -->
	 <xsl:if test="maturity_date_euro_buy"><additional_field name="maturity_date_euro_buy" type="string" scope="master">
				<xsl:value-of select="maturity_date_euro_buy"/>
	</additional_field> </xsl:if>
	<xsl:if test="coupon_euro_buy"><additional_field name="coupon_euro_buy" type="string" scope="master">
				<xsl:value-of select="coupon_euro_buy"/>
	</additional_field> </xsl:if>
	<xsl:if test="rating_euro_buy"><additional_field name="rating_euro_buy" type="string" scope="master">
				<xsl:value-of select="rating_euro_buy"/>
	</additional_field> </xsl:if>
	<xsl:if test="mrkt_price_fi"><additional_field name="mrkt_price_fi" type="string" scope="master">
				<xsl:value-of select="mrkt_price_fi"/>
	</additional_field> </xsl:if> 
	<xsl:if test="other_price"><additional_field name="other_price" type="string" scope="master">
				<xsl:value-of select="other_price"/>
	</additional_field> </xsl:if>
	<xsl:if test="cust_phone_euro_buy"><additional_field name="cust_phone_euro_buy" type="string" scope="master">
				<xsl:value-of select="cust_phone_euro_buy"/>
	</additional_field> </xsl:if>
	<xsl:if test="cust_mob_euro_buy"><additional_field name="cust_mob_euro_buy" type="string" scope="master">
				<xsl:value-of select="cust_mob_euro_buy"/>
	</additional_field> </xsl:if>
	<xsl:if test="cust_acc_euro_buy_act_name"><additional_field name="cust_acc_euro_buy_act_name" type="string" scope="master">
				<xsl:value-of select="cust_acc_euro_buy_act_name"/>
	</additional_field> </xsl:if>
	<xsl:if test="max_cost_euro_buy_cur_code"><additional_field name="max_cost_euro_buy_cur_code" type="string" scope="master">
				<xsl:value-of select="max_cost_euro_buy_cur_code"/>
	</additional_field> </xsl:if>
	<xsl:if test="max_cost_euro_buy_amt"><additional_field name="max_cost_euro_buy_amt" type="string" scope="master">
				<xsl:value-of select="max_cost_euro_buy_amt"/>
	</additional_field> </xsl:if>
	<xsl:if test="custody_name_euro_buy"><additional_field name="custody_name_euro_buy" type="string" scope="master">
				<xsl:value-of select="custody_name_euro_buy"/>
	</additional_field> </xsl:if>
<!-- EURO SELLING -->
	<xsl:if test="maturity_date_euro_sell"><additional_field name="maturity_date_euro_sell" type="string" scope="master">
				<xsl:value-of select="maturity_date_euro_sell"/>
	</additional_field> </xsl:if>
	<xsl:if test="coupon_euro_sell"><additional_field name="coupon_euro_sell" type="string" scope="master">
				<xsl:value-of select="coupon_euro_sell"/>
	</additional_field> </xsl:if>
	<xsl:if test="rating_euro_sell"><additional_field name="rating_euro_sell" type="string" scope="master">
				<xsl:value-of select="rating_euro_sell"/>
	</additional_field> </xsl:if>
	<xsl:if test="mrkt_price_fi_sell"><additional_field name="mrkt_price_fi_sell" type="string" scope="master">
				<xsl:value-of select="mrkt_price_fi_sell"/>
	</additional_field> </xsl:if>
	<xsl:if test="other_price_sell"><additional_field name="other_price_sell" type="string" scope="master">
				<xsl:value-of select="other_price_sell"/>
	</additional_field> </xsl:if>
	<xsl:if test="cust_phone_euro_sell"><additional_field name="cust_phone_euro_sell" type="string" scope="master">
				<xsl:value-of select="cust_phone_euro_sell"/>
	</additional_field> </xsl:if>
	<xsl:if test="cust_mob_euro_sell"><additional_field name="cust_mob_euro_sell" type="string" scope="master">
				<xsl:value-of select="cust_mob_euro_sell"/>
	</additional_field> </xsl:if>
	<xsl:if test="cust_acc_euro_sell_act_name"><additional_field name="cust_acc_euro_sell_act_name" type="string" scope="master">
				<xsl:value-of select="cust_acc_euro_sell_act_name"/>
	</additional_field> </xsl:if>
	<xsl:if test="max_cost_euro_sell_cur_code"><additional_field name="max_cost_euro_sell_cur_code" type="string" scope="master">
				<xsl:value-of select="max_cost_euro_sell_cur_code"/>
	</additional_field> </xsl:if>
	<xsl:if test="max_cost_euro_sell_amt"><additional_field name="max_cost_euro_sell_amt" type="string" scope="master">
				<xsl:value-of select="max_cost_euro_sell_amt"/>
	</additional_field> </xsl:if>
	<xsl:if test="custody_name_euro_sell"><additional_field name="custody_name_euro_sell" type="string" scope="master">
				<xsl:value-of select="custody_name_euro_sell"/>
	</additional_field> </xsl:if>
	<!-- Shares Sub -->
	<xsl:if test="share_order_acc_act_name"><additional_field name="share_order_acc_act_name" type="string" scope="master">
				<xsl:value-of select="share_order_acc_act_name"/>
	</additional_field> </xsl:if>
	<xsl:if test="ssubs_name"><additional_field name="ssubs_name" type="string" scope="master">
				<xsl:value-of select="ssubs_name"/>
	</additional_field> </xsl:if>
	<xsl:if test="shares_address"><additional_field name="shares_address" type="string" scope="master">
				<xsl:value-of select="shares_address"/>
	</additional_field> </xsl:if>
	<xsl:if test="shares_address_line_2"><additional_field name="shares_address_line_2" type="string" scope="master">
				<xsl:value-of select="shares_address_line_2"/>
	</additional_field> </xsl:if>
	<xsl:if test="shares_tel_num"><additional_field name="shares_tel_num" type="string" scope="master">
				<xsl:value-of select="shares_tel_num"/>
	</additional_field> </xsl:if>
	<xsl:if test="shares_uni_code"><additional_field name="shares_uni_code" type="string" scope="master">
				<xsl:value-of select="shares_uni_code"/>
	</additional_field> </xsl:if>
	<xsl:if test="shares_stock_name"><additional_field name="shares_stock_name" type="string" scope="master">
				<xsl:value-of select="shares_stock_name"/>
	</additional_field> </xsl:if>
	
	<xsl:if test="shares_stock_symbol">
<additional_field name="shares_stock_symbol" type="string" scope="master">
				<xsl:value-of select="shares_stock_symbol"/>
	</additional_field>
	</xsl:if>
	
	<xsl:if test="se_cur_code">
	<additional_field name="se_cur_code" type="string" scope="master">
				<xsl:value-of select="se_cur_code"/>
	</additional_field>
	</xsl:if>
	
	<xsl:if test="ft_amt"><additional_field name="ft_amt" type="string" scope="master">
				<xsl:value-of select="ft_amt"/>
	</additional_field> </xsl:if>
	<xsl:if test="capital_incr"><additional_field name="capital_incr" type="string" scope="master">
				<xsl:value-of select="capital_incr"/>
	</additional_field> </xsl:if>
	<xsl:if test="no_share_sub"><additional_field name="no_share_sub" type="string" scope="master">
				<xsl:value-of select="no_share_sub"/>
	</additional_field> </xsl:if>
	<xsl:if test="paid_amt"><additional_field name="paid_amt" type="string" scope="master">
				<xsl:value-of select="paid_amt"/>
	</additional_field> </xsl:if>
		<xsl:if test="shares_paymt_method"><additional_field name="shares_paymt_method" type="string" scope="master">
				<xsl:value-of select="shares_paymt_method"/>
	</additional_field> </xsl:if>
	<xsl:if test="share_cust_unicode"><additional_field name="share_cust_unicode" type="string" scope="master">
				<xsl:value-of select="share_cust_unicode"/>
	</additional_field> </xsl:if>
	<xsl:if test="share_remarks"><additional_field name="share_remarks" type="string" scope="master">
				<xsl:value-of select="share_remarks"/>
	</additional_field> </xsl:if>
	<xsl:if test="date_issue_tbonds_sec"><additional_field name="date_issue_tbonds_sec" type="string" scope="master">
				<xsl:value-of select="date_issue_tbonds_sec"/>
	</additional_field> </xsl:if>
	<xsl:if test="date_deal_tbonds_sec"><additional_field name="date_deal_tbonds_sec" type="string" scope="master">
				<xsl:value-of select="date_deal_tbonds_sec"/>
	</additional_field> </xsl:if>
	<xsl:if test="maturity_date_bond_type"><additional_field name="maturity_date_bond_type" type="string" scope="master">
				<xsl:value-of select="maturity_date_bond_type"/>
	</additional_field> </xsl:if>
	<xsl:if test="date_settle"><additional_field name="date_settle" type="string" scope="master">
				<xsl:value-of select="date_settle"/>
	</additional_field> </xsl:if>
	<xsl:if test="select_sb"><additional_field name="select_sb" type="string" scope="master">
				<xsl:value-of select="select_sb"/>
	</additional_field> </xsl:if>
	<xsl:if test="face_value_secondary_bond_cur_code"><additional_field name="face_value_secondary_bond_cur_code" type="string" scope="master">
				<xsl:value-of select="face_value_secondary_bond_cur_code"/>
	</additional_field> </xsl:if>
	<xsl:if test="face_value_secondary_bond_amt"><additional_field name="face_value_secondary_bond_amt" type="string" scope="master">
				<xsl:value-of select="face_value_secondary_bond_amt"/>
	</additional_field> </xsl:if>
	<xsl:if test="deb_accnt"><additional_field name="deb_accnt" type="string" scope="master">
				<xsl:value-of select="deb_accnt"/>
	</additional_field> </xsl:if>
	<xsl:if test="deb_accnt_secondary_bonds_act_name"><additional_field name="deb_accnt_secondary_bonds_act_name" type="string" scope="master">
				<xsl:value-of select="deb_accnt_secondary_bonds_act_name"/>
	</additional_field> </xsl:if>
	<xsl:if test="cred_accnt_act_name"><additional_field name="cred_accnt_act_name" type="string" scope="master">
				<xsl:value-of select="cred_accnt_act_name"/>
	</additional_field> </xsl:if>
	<xsl:if test="unif_code_bonds_secondary"><additional_field name="unif_code_bonds_secondary" type="string" scope="master">
				<xsl:value-of select="unif_code_bonds_secondary"/>
	</additional_field> </xsl:if>
	<xsl:if test="book_keep_name_bonds_secondary"><additional_field name="book_keep_name_bonds_secondary" type="string" scope="master">
				<xsl:value-of select="book_keep_name_bonds_secondary"/>
	</additional_field> </xsl:if>
	<xsl:if test="book_keep_name_line2_secondary_bond"><additional_field name="book_keep_name_line2_secondary_bond" type="string" scope="master">
				<xsl:value-of select="book_keep_name_line2_secondary_bond"/>
	</additional_field> </xsl:if>
	<xsl:if test="book_keep_code_bonds_secondary"><additional_field name="book_keep_code_bonds_secondary" type="string" scope="master">
				<xsl:value-of select="book_keep_code_bonds_secondary"/>
	</additional_field> </xsl:if>
	<xsl:if test="email_fx_bond_auc_bonds_secondary"><additional_field name="email_fx_bond_auc_bonds_secondary" type="string" scope="master">
				<xsl:value-of select="email_fx_bond_auc_bonds_secondary"/>
	</additional_field> </xsl:if>
	<xsl:if test="tel_fx_bond_auc_sec"><additional_field name="tel_fx_bond_auc_sec" type="string" scope="master">
				<xsl:value-of select="tel_fx_bond_auc_sec"/>
	</additional_field> </xsl:if>
	<xsl:if test="remarks_bond_auc"><additional_field name="remarks_bond_auc" type="string" scope="master">
				<xsl:value-of select="remarks_bond_auc"/>
	</additional_field> </xsl:if>
	<xsl:if test="shares_total_sub_amt"><additional_field name="shares_total_sub_amt" type="string" scope="master">
				<xsl:value-of select="shares_total_sub_amt"/>
	</additional_field> </xsl:if>
	<xsl:if test="type_se"><additional_field name="type_se" type="string" scope="master">
				<xsl:value-of select="type_se"/>
	</additional_field> </xsl:if>
	<xsl:if test="type_sub_se_fi"><additional_field name="type_sub_se_fi" type="string" scope="master">
				<xsl:value-of select="type_sub_se_fi"/>
	</additional_field> </xsl:if>
		<!-- Secure Email Treasury SCREEN (START) -->
	

		<!-- Secure Email Treasury SCREEN (END) -->

  
  <xsl:if test="strike_rate">
  <additional_field name="strike_rate" type="string" scope="master">
    <xsl:value-of select="strike_rate"/>
  </additional_field>
</xsl:if>

<xsl:if test="expiry_date">
  <additional_field name="expiry_date" type="string" scope="master">
    <xsl:value-of select="expiry_date"/>
  </additional_field>
</xsl:if>

<xsl:if test="premium_date">
  <additional_field name="premium_date" type="string" scope="master">
    <xsl:value-of select="premium_date"/>
  </additional_field>
</xsl:if>

<xsl:if test="options">
  <additional_field name="options" type="string" scope="master">
    <xsl:value-of select="options"/>
  </additional_field>
</xsl:if>

<xsl:if test="premium_amount">
  <additional_field name="premium_amount" type="string" scope="master">
    <xsl:value-of select="premium_amount"/>
  </additional_field>
</xsl:if>

<xsl:if test="transaction_amount">
  <additional_field name="transaction_amount" type="string" scope="master">
    <xsl:value-of select="transaction_amount"/>
  </additional_field>
</xsl:if>

<xsl:if test="option_type">
  <additional_field name="option_type" type="string" scope="master">
    <xsl:value-of select="option_type"/>
  </additional_field>
</xsl:if>

<xsl:if test="option_style">
  <additional_field name="option_style" type="string" scope="master">
    <xsl:value-of select="option_style"/>
  </additional_field>
</xsl:if>

<xsl:if test="cut_off_time">
  <additional_field name="cut_off_time" type="string" scope="master">
    <xsl:value-of select="cut_off_time"/>
  </additional_field>
</xsl:if>

<xsl:if test="put_ccycurr_sold">
  <additional_field name="put_ccycurr_sold" type="string" scope="master">
    <xsl:value-of select="put_ccycurr_sold"/>
  </additional_field>
</xsl:if>

<xsl:if test="call_ccycurr_buy">
  <additional_field name="call_ccycurr_buy" type="string" scope="master">
    <xsl:value-of select="call_ccycurr_buy"/>
  </additional_field>
</xsl:if>

<xsl:if test="fx_derivative">
  <additional_field name="fx_derivative" type="string" scope="master">
    <xsl:value-of select="fx_derivative"/>
  </additional_field>
</xsl:if>

<xsl:if test="swap_deals">
  <additional_field name="swap_deals" type="string" scope="master">
    <xsl:value-of select="swap_deals"/>
  </additional_field>
</xsl:if>

<xsl:if test="credit_acc">
  <additional_field name="credit_acc" type="string" scope="master">
    <xsl:value-of select="credit_acc"/>
  </additional_field>
</xsl:if>

<xsl:if test="forward_deals">
  <additional_field name="forward_deals" type="string" scope="master">
    <xsl:value-of select="forward_deals"/>
  </additional_field>
</xsl:if>

<xsl:if test="debit_acc">
  <additional_field name="debit_acc" type="string" scope="master">
    <xsl:value-of select="debit_acc"/>
  </additional_field>
</xsl:if>

<xsl:if test="dealer_name">
  <additional_field name="dealer_name" type="string" scope="master">
    <xsl:value-of select="dealer_name"/>
  </additional_field>
</xsl:if>

<xsl:if test="rate">
  <additional_field name="rate" type="string" scope="master">
    <xsl:value-of select="rate"/>
  </additional_field>
</xsl:if>

<xsl:if test="account_number">
  <additional_field name="account_number" type="string" scope="master">
    <xsl:value-of select="account_number"/>
  </additional_field>
</xsl:if>
<xsl:if test="security_name">
  <additional_field name="security_name" type="string" scope="master">
    <xsl:value-of select="security_name"/>
  </additional_field>
</xsl:if>

<xsl:if test="isin_number">
  <additional_field name="isin_number" type="string" scope="master">
    <xsl:value-of select="isin_number"/>
  </additional_field>
</xsl:if>

<xsl:if test="face_amount_unit">
  <additional_field name="face_amount_unit" type="string" scope="master">
    <xsl:value-of select="face_amount_unit"/>
  </additional_field>
</xsl:if>

<xsl:if test="trade_date">
  <additional_field name="trade_date" type="string" scope="master">
    <xsl:value-of select="trade_date"/>
  </additional_field>
</xsl:if>

<xsl:if test="settlement_date">
  <additional_field name="settlement_date" type="string" scope="master">
    <xsl:value-of select="settlement_date"/>
  </additional_field>
</xsl:if>

<xsl:if test="maturity">
  <additional_field name="maturity" type="string" scope="master">
    <xsl:value-of select="maturity"/>
  </additional_field>
</xsl:if>

<xsl:if test="coupon">
  <additional_field name="coupon" type="string" scope="master">
    <xsl:value-of select="coupon"/>
  </additional_field>
</xsl:if>

<xsl:if test="deal_price">
  <additional_field name="deal_price" type="string" scope="master">
    <xsl:value-of select="deal_price"/>
  </additional_field>
</xsl:if>

<xsl:if test="total_settlement_amount">
  <additional_field name="total_settlement_amount" type="string" scope="master">
    <xsl:value-of select="total_settlement_amount"/>
  </additional_field>
</xsl:if>

<xsl:if test="counterparty_name">
  <additional_field name="counterparty_name" type="string" scope="master">
    <xsl:value-of select="counterparty_name"/>
  </additional_field>
</xsl:if>

<xsl:if test="counterparty_settlement_details">
  <additional_field name="counterparty_settlement_details" type="string" scope="master">
    <xsl:value-of select="counterparty_settlement_details"/>
  </additional_field>
</xsl:if>

<xsl:if test="rating">
  <additional_field name="rating" type="string" scope="master">
    <xsl:value-of select="rating"/>
  </additional_field>
</xsl:if>

<xsl:if test="mobile_number">
  <additional_field name="mobile_number" type="string" scope="master">
    <xsl:value-of select="mobile_number"/>
  </additional_field>
</xsl:if>

<xsl:if test="maximum_amount_available">
  <additional_field name="maximum_amount_available" type="string" scope="master">
    <xsl:value-of select="maximum_amount_available"/>
  </additional_field>
</xsl:if>

<xsl:if test="purchased_securities">
  <additional_field name="purchased_securities" type="string" scope="master">
    <xsl:value-of select="purchased_securities"/>
  </additional_field>
</xsl:if>

<xsl:if test="counterparty_contact_details">
  <additional_field name="counterparty_contact_details" type="string" scope="master">
    <xsl:value-of select="counterparty_contact_details"/>
  </additional_field>
</xsl:if>

<xsl:if test="maturity_date">
  <additional_field name="maturity_date" type="string" scope="master">
    <xsl:value-of select="maturity_date"/>
  </additional_field>
</xsl:if>

<xsl:if test="order_clean_price">
  <additional_field name="order_clean_price" type="string" scope="master">
    <xsl:value-of select="order_clean_price"/>
  </additional_field>
</xsl:if>

<xsl:if test="please_specify">
  <additional_field name="please_specify" type="string" scope="master">
    <xsl:value-of select="please_specify"/>
  </additional_field>
</xsl:if>

<xsl:if test="customer_phone_number">
  <additional_field name="customer_phone_number" type="string" scope="master">
    <xsl:value-of select="customer_phone_number"/>
  </additional_field>
</xsl:if>

<xsl:if test="euro_bond_sell">
  <additional_field name="euro_bond_sell" type="string" scope="master">
    <xsl:value-of select="euro_bond_sell"/>
  </additional_field>
</xsl:if>

<xsl:if test="euro_bond_buy">
  <additional_field name="euro_bond_buy" type="string" scope="master">
    <xsl:value-of select="euro_bond_buy"/>
  </additional_field>
</xsl:if>
<xsl:if test="face_value">
  <additional_field name="face_value" type="string" scope="master">
    <xsl:value-of select="face_value"/>
  </additional_field>
</xsl:if>

<xsl:if test="telephone_number">
  <additional_field name="telephone_number" type="string" scope="master">
    <xsl:value-of select="telephone_number"/>
  </additional_field>
</xsl:if>

<xsl:if test="issue_date">
  <additional_field name="issue_date" type="string" scope="master">
    <xsl:value-of select="issue_date"/>
  </additional_field>
</xsl:if>

<xsl:if test="maturity_date_tbar">
  <additional_field name="maturity_date_tbar" type="string" scope="master">
    <xsl:value-of select="maturity_date_tbar"/>
  </additional_field>
</xsl:if>

<xsl:if test="face_value_tbar">
  <additional_field name="face_value_tbar" type="string" scope="master">
    <xsl:value-of select="face_value_tbar"/>
  </additional_field>
</xsl:if>

<xsl:if test="rate_tbar">
  <additional_field name="rate_tbar" type="string" scope="master">
    <xsl:value-of select="rate_tbar"/>
  </additional_field>
</xsl:if>

<xsl:if test="debit_acc_tbar">
  <additional_field name="debit_acc_tbar" type="string" scope="master">
    <xsl:value-of select="debit_acc_tbar"/>
  </additional_field>
</xsl:if>

<xsl:if test="telephone_number_tbar">
  <additional_field name="telephone_number_tbar" type="string" scope="master">
    <xsl:value-of select="telephone_number_tbar"/>
  </additional_field>
</xsl:if>

<xsl:if test="email_tbar">
  <additional_field name="email_tbar" type="string" scope="master">
    <xsl:value-of select="email_tbar"/>
  </additional_field>
</xsl:if>

<xsl:if test="treasury_bond_type">
  <additional_field name="treasury_bond_type" type="string" scope="master">
    <xsl:value-of select="treasury_bond_type"/>
  </additional_field>
</xsl:if>

<xsl:if test="auction_date">
  <additional_field name="auction_date" type="string" scope="master">
    <xsl:value-of select="auction_date"/>
  </additional_field>
</xsl:if>

<xsl:if test="face_value_tbaucr">
  <additional_field name="face_value_tbaucr" type="string" scope="master">
    <xsl:value-of select="face_value_tbaucr"/>
  </additional_field>
</xsl:if>

<xsl:if test="rate_tbaucr">
  <additional_field name="rate_tbaucr" type="string" scope="master">
    <xsl:value-of select="rate_tbaucr"/>
  </additional_field>
</xsl:if>

<xsl:if test="debit_acc_tbaucr">
  <additional_field name="debit_acc_tbaucr" type="string" scope="master">
    <xsl:value-of select="debit_acc_tbaucr"/>
  </additional_field>
</xsl:if>

<xsl:if test="unified_code_tbaucr">
  <additional_field name="unified_code_tbaucr" type="string" scope="master">
    <xsl:value-of select="unified_code_tbaucr"/>
  </additional_field>
</xsl:if>

<xsl:if test="book_keeper_name_tbaucr">
  <additional_field name="book_keeper_name_tbaucr" type="string" scope="master">
    <xsl:value-of select="book_keeper_name_tbaucr"/>
  </additional_field>
</xsl:if>

<xsl:if test="book_keeper_unified_code_tbaucr">
  <additional_field name="book_keeper_unified_code_tbaucr" type="string" scope="master">
    <xsl:value-of select="book_keeper_unified_code_tbaucr"/>
  </additional_field>
</xsl:if>

<xsl:if test="email_tbaucr">
  <additional_field name="email_tbaucr" type="string" scope="master">
    <xsl:value-of select="email_tbaucr"/>
  </additional_field>
</xsl:if>

<xsl:if test="telephone_number_tbaucr">
  <additional_field name="telephone_number_tbaucr" type="string" scope="master">
    <xsl:value-of select="telephone_number_tbaucr"/>
  </additional_field>
</xsl:if>

<xsl:if test="treasury_bill_maturity_date">
  <additional_field name="treasury_bill_maturity_date" type="string" scope="master">
    <xsl:value-of select="treasury_bill_maturity_date"/>
  </additional_field>
</xsl:if>

<xsl:if test="buy_sell">
  <additional_field name="buy_sell" type="string" scope="master">
    <xsl:value-of select="buy_sell"/>
  </additional_field>
</xsl:if>

<xsl:if test="face_value_tbs">
  <additional_field name="face_value_tbs" type="string" scope="master">
    <xsl:value-of select="face_value_tbs"/>
  </additional_field>
</xsl:if>

<xsl:if test="rate_tbs">
  <additional_field name="rate_tbs" type="string" scope="master">
    <xsl:value-of select="rate_tbs"/>
  </additional_field>
</xsl:if>

<xsl:if test="debit_acc_tbs">
  <additional_field name="debit_acc_tbs" type="string" scope="master">
    <xsl:value-of select="debit_acc_tbs"/>
  </additional_field>
</xsl:if>

<xsl:if test="email_tbs">
  <additional_field name="email_tbs" type="string" scope="master">
    <xsl:value-of select="email_tbs"/>
  </additional_field>
</xsl:if>

<xsl:if test="telephone_number_tbs">
  <additional_field name="telephone_number_tbs" type="string" scope="master">
    <xsl:value-of select="telephone_number_tbs"/>
  </additional_field>
</xsl:if>
<xsl:if test="settlement_date_tbs">
  <additional_field name="settlement_date_tbs" type="string" scope="master">
    <xsl:value-of select="settlement_date_tbs"/>
  </additional_field>
</xsl:if>

<xsl:if test="issue_date_tbsm">
  <additional_field name="issue_date_tbsm" type="string" scope="master">
    <xsl:value-of select="issue_date_tbsm"/>
  </additional_field>
</xsl:if>

<xsl:if test="settlement_date_tbsm">
  <additional_field name="settlement_date_tbsm" type="string" scope="master">
    <xsl:value-of select="settlement_date_tbsm"/>
  </additional_field>
</xsl:if>

<xsl:if test="treasury_bill_maturity_date_tbsm">
  <additional_field name="treasury_bill_maturity_date_tbsm" type="string" scope="master">
    <xsl:value-of select="treasury_bill_maturity_date_tbsm"/>
  </additional_field>
</xsl:if>

<xsl:if test="treasury_bill_deal_date">
  <additional_field name="treasury_bill_deal_date" type="string" scope="master">
    <xsl:value-of select="treasury_bill_deal_date"/>
  </additional_field>
</xsl:if>

<xsl:if test="buy_sell_tbsm">
  <additional_field name="buy_sell_tbsm" type="string" scope="master">
    <xsl:value-of select="buy_sell_tbsm"/>
  </additional_field>
</xsl:if>

<xsl:if test="face_value_tbsm">
  <additional_field name="face_value_tbsm" type="string" scope="master">
    <xsl:value-of select="face_value_tbsm"/>
  </additional_field>
</xsl:if>

<xsl:if test="rate_tbsm">
  <additional_field name="rate_tbsm" type="string" scope="master">
    <xsl:value-of select="rate_tbsm"/>
  </additional_field>
</xsl:if>

<xsl:if test="debit_acc_tbsm">
  <additional_field name="debit_acc_tbsm" type="string" scope="master">
    <xsl:value-of select="debit_acc_tbsm"/>
  </additional_field>
</xsl:if>

<xsl:if test="unified_code_tbsm">
  <additional_field name="unified_code_tbsm" type="string" scope="master">
    <xsl:value-of select="unified_code_tbsm"/>
  </additional_field>
</xsl:if>

<xsl:if test="book_keeper_name_tbsm">
  <additional_field name="book_keeper_name_tbsm" type="string" scope="master">
    <xsl:value-of select="book_keeper_name_tbsm"/>
  </additional_field>
</xsl:if>

<xsl:if test="book_keeper_unified_code_tbsm">
  <additional_field name="book_keeper_unified_code_tbsm" type="string" scope="master">
    <xsl:value-of select="book_keeper_unified_code_tbsm"/>
  </additional_field>
</xsl:if>

<xsl:if test="email_tbsm">
  <additional_field name="email_tbsm" type="string" scope="master">
    <xsl:value-of select="email_tbsm"/>
  </additional_field>
</xsl:if>

<xsl:if test="telephone_number_tbsm">
  <additional_field name="telephone_number_tbsm" type="string" scope="master">
    <xsl:value-of select="telephone_number_tbsm"/>
  </additional_field>
</xsl:if>

<xsl:if test="stock_symbol_ss">
  <additional_field name="stock_symbol_ss" type="string" scope="master">
    <xsl:value-of select="stock_symbol_ss"/>
  </additional_field>
</xsl:if>

<xsl:if test="ordering_account_ss">
  <additional_field name="ordering_account_ss" type="string" scope="master">
    <xsl:value-of select="ordering_account_ss"/>
  </additional_field>
</xsl:if>

<xsl:if test="full_name_ss">
  <additional_field name="full_name_ss" type="string" scope="master">
    <xsl:value-of select="full_name_ss"/>
  </additional_field>
</xsl:if>

<xsl:if test="address_ss">
  <additional_field name="address_ss" type="string" scope="master">
    <xsl:value-of select="address_ss"/>
  </additional_field>
</xsl:if>

<xsl:if test="telephone_number_ss">
  <additional_field name="telephone_number_ss" type="string" scope="master">
    <xsl:value-of select="telephone_number_ss"/>
  </additional_field>
</xsl:if>

<xsl:if test="unified_code_ss">
  <additional_field name="unified_code_ss" type="string" scope="master">
    <xsl:value-of select="unified_code_ss"/>
  </additional_field>
</xsl:if>

<xsl:if test="stock_name_ss">
  <additional_field name="stock_name_ss" type="string" scope="master">
    <xsl:value-of select="stock_name_ss"/>
  </additional_field>
</xsl:if>

<xsl:if test="currency_ss">
  <additional_field name="currency_ss" type="string" scope="master">
    <xsl:value-of select="currency_ss"/>
  </additional_field>
</xsl:if>

<xsl:if test="subscription_amount_ss">
  <additional_field name="subscription_amount_ss" type="string" scope="master">
    <xsl:value-of select="subscription_amount_ss"/>
  </additional_field>
</xsl:if>

<xsl:if test="capital_increase_ss">
  <additional_field name="capital_increase_ss" type="string" scope="master">
    <xsl:value-of select="capital_increase_ss"/>
  </additional_field>
</xsl:if>

<xsl:if test="subscription_numberof_shares_ss">
  <additional_field name="subscription_numberof_shares_ss" type="string" scope="master">
    <xsl:value-of select="subscription_numberof_shares_ss"/>
  </additional_field>
</xsl:if>

<xsl:if test="paid_amount_ss">
  <additional_field name="paid_amount_ss" type="string" scope="master">
    <xsl:value-of select="paid_amount_ss"/>
  </additional_field>
</xsl:if>

<xsl:if test="method_of_payment_ss">
  <additional_field name="method_of_payment_ss" type="string" scope="master">
    <xsl:value-of select="method_of_payment_ss"/>
  </additional_field>
</xsl:if>
<xsl:if test="custom_unicode_ss">
  <additional_field name="custom_unicode_ss" type="string" scope="master">
    <xsl:value-of select="custom_unicode_ss"/>
  </additional_field>
</xsl:if>

<xsl:if test="dealer_name_swap">
  <additional_field name="dealer_name_swap" type="string" scope="master">
    <xsl:value-of select="dealer_name_swap"/>
  </additional_field>
</xsl:if>

<xsl:if test="debit_acc_nl">
  <additional_field name="debit_acc_nl" type="string" scope="master">
    <xsl:value-of select="debit_acc_nl"/>
  </additional_field>
</xsl:if>

<xsl:if test="credit_acc_nl">
  <additional_field name="credit_acc_nl" type="string" scope="master">
    <xsl:value-of select="credit_acc_nl"/>
  </additional_field>
</xsl:if>

<xsl:if test="trade_date_nl">
  <additional_field name="trade_date_nl" type="string" scope="master">
    <xsl:value-of select="trade_date_nl"/>
  </additional_field>
</xsl:if>

<xsl:if test="rate_nl">
  <additional_field name="rate_nl" type="string" scope="master">
    <xsl:value-of select="rate_nl"/>
  </additional_field>
</xsl:if>

<xsl:if test="debit_acc_fl">
  <additional_field name="debit_acc_fl" type="string" scope="master">
    <xsl:value-of select="debit_acc_fl"/>
  </additional_field>
</xsl:if>

<xsl:if test="credit_acc_fl">
  <additional_field name="credit_acc_fl" type="string" scope="master">
    <xsl:value-of select="credit_acc_fl"/>
  </additional_field>
</xsl:if>

<xsl:if test="trade_date_fl">
  <additional_field name="trade_date_fl" type="string" scope="master">
    <xsl:value-of select="trade_date_fl"/>
  </additional_field>
</xsl:if>

<xsl:if test="rate_fl">
  <additional_field name="rate_fl" type="string" scope="master">
    <xsl:value-of select="rate_fl"/>
  </additional_field>
</xsl:if>

	<!-- MUTUAL FUND REGISTERATION SCREEN (START) -->
              
              <xsl:if test="mf_customer_name">
                     <additional_field name="mf_customer_name" type="string" scope="master">
                           <xsl:value-of select="mf_customer_name"/>
                     </additional_field>
              </xsl:if>
              <xsl:if test="mf_customer_address">
                     <additional_field name="mf_customer_address" type="string" scope="master">
                           <xsl:value-of select="mf_customer_address"/>
                     </additional_field>
              </xsl:if>
              <xsl:if test="mf_customer_name_arabic">
                     <additional_field name="mf_customer_name_arabic" type="string" scope="master">
                           <xsl:value-of select="mf_customer_name_arabic"/>
                     </additional_field>
              </xsl:if>
              <xsl:if test="mf_customer_address_arabic">
                     <additional_field name="mf_customer_address_arabic" type="string" scope="master">
                           <xsl:value-of select="mf_customer_address_arabic"/>
                     </additional_field>
              </xsl:if>
              <xsl:if test="mf_customer_email">
                     <additional_field name="mf_customer_email" type="string" scope="master">
                           <xsl:value-of select="mf_customer_email"/>
                     </additional_field>
              </xsl:if>
              <xsl:if test="mf_customer_mailing_address">
                     <additional_field name="mf_customer_mailing_address" type="string" scope="master">
                           <xsl:value-of select="mf_customer_mailing_address"/>
                     </additional_field>
              </xsl:if>
              <xsl:if test="mf_city">
                     <additional_field name="mf_city" type="string" scope="master">
                           <xsl:value-of select="mf_city"/>
                     </additional_field>
              </xsl:if>
              <xsl:if test="mf_customer_zip_code">
                     <additional_field name="mf_customer_zip_code" type="string" scope="master">
                           <xsl:value-of select="mf_customer_zip_code"/>
                     </additional_field>
              </xsl:if>
              <xsl:if test="mf_sector">
                     <additional_field name="mf_sector" type="string" scope="master">
                           <xsl:value-of select="mf_sector"/>
                     </additional_field>
              </xsl:if>
              <xsl:if test="mf_customer_cr_number">
                     <additional_field name="mf_customer_cr_number" type="string" scope="master">
                           <xsl:value-of select="mf_customer_cr_number"/>
                     </additional_field>
              </xsl:if>
              <xsl:if test="mf_customer_cr_place_issuance">
                     <additional_field name="mf_customer_cr_place_issuance" type="string" scope="master">
                           <xsl:value-of select="mf_customer_cr_place_issuance"/>
                     </additional_field>
              </xsl:if>
              <xsl:if test="mf_customer_cr_issuance_date">
                     <additional_field name="mf_customer_cr_issuance_date" type="string" scope="master">
                           <xsl:value-of select="mf_customer_cr_issuance_date"/>
                     </additional_field>
              </xsl:if>
              <xsl:if test="mf_citizenship_country">
                     <additional_field name="mf_citizenship_country" type="string" scope="master">
                           <xsl:value-of select="mf_citizenship_country"/>
                     </additional_field>
              </xsl:if>
              <xsl:if test="mf_statement_frequency">
                     <additional_field name="mf_statement_frequency" type="string" scope="master">
                           <xsl:value-of select="mf_statement_frequency"/>
                     </additional_field>
              </xsl:if>
              <xsl:if test="mf_customer_branch">
                     <additional_field name="mf_customer_branch" type="string" scope="master">
                           <xsl:value-of select="mf_customer_branch"/>
                     </additional_field>
              </xsl:if>
              <!-- MUTUAL FUND REGISTERATION SCREEN (END) -->
			  <!-- BULK UPLOAD TEMPLATE -->	
              <xsl:if test="bk_template_product_group">
                     <additional_field name="bk_template_product_group" type="string" scope="master">
                           <xsl:value-of select="bk_template_product_group"/>
                     </additional_field>
              </xsl:if>
              <xsl:if test="upload_template_id">
                     <additional_field name="upload_template_id" type="string" scope="master">
                           <xsl:value-of select="upload_template_id"/>
                     </additional_field>
              </xsl:if>
              <!-- Cheque Book Format -->
               <xsl:if test="cheqbook_format">
                     <additional_field name="cheqbook_format" type="string" scope="master">
                           <xsl:value-of select="cheqbook_format"/>
                     </additional_field>
              </xsl:if>
              
               <xsl:if test="file_type_name">
                     <additional_field name="file_type_name" type="string" scope="master">
                           <xsl:value-of select="file_type_name"/>
                     </additional_field>
              </xsl:if>
              
              
              <!-- Euro Bonds Sell Additional -->
              <xsl:if test="isin_no_euro_sell">
                     <additional_field name="isin_no_euro_sell" type="string" scope="master">
                           <xsl:value-of select="isin_no_euro_sell"/>
                     </additional_field>
              </xsl:if>
              <xsl:if test="secure_name_euro_sell">
                     <additional_field name="secure_name_euro_sell" type="string" scope="master">
                           <xsl:value-of select="secure_name_euro_sell"/>
                     </additional_field>
              </xsl:if>
              <xsl:if test="face_amt_euro_sell">
                     <additional_field name="face_amt_euro_sell" type="string" scope="master">
                           <xsl:value-of select="face_amt_euro_sell"/>
                     </additional_field>
              </xsl:if>
              <xsl:if test="date_settle_euro_sell">
                     <additional_field name="date_settle_euro_sell" type="string" scope="master">
                           <xsl:value-of select="date_settle_euro_sell"/>
                     </additional_field>
              </xsl:if>
              <xsl:if test="date_trade_euro_sell">
                     <additional_field name="date_trade_euro_sell" type="string" scope="master">
                           <xsl:value-of select="date_trade_euro_sell"/>
                     </additional_field>
              </xsl:if>
              <xsl:if test="deal_price_euro_sell">
                     <additional_field name="deal_price_euro_sell" type="string" scope="master">
                           <xsl:value-of select="deal_price_euro_sell"/>
                     </additional_field>
              </xsl:if>
              <xsl:if test="settle_amt_euro_sell_amt">
                     <additional_field name="settle_amt_euro_sell_amt" type="string" scope="master">
                           <xsl:value-of select="settle_amt_euro_sell_amt"/>
                     </additional_field>
              </xsl:if>
              <xsl:if test="settle_amt_euro_sell_cur_code">
                     <additional_field name="settle_amt_euro_sell_cur_code" type="string" scope="master">
                           <xsl:value-of select="settle_amt_euro_sell_cur_code"/>
                     </additional_field>
              </xsl:if>
              <xsl:if test="counterparty_name_euro_sell">
                     <additional_field name="counterparty_name_euro_sell" type="string" scope="master">
                           <xsl:value-of select="counterparty_name_euro_sell"/>
                     </additional_field>
              </xsl:if>
              <xsl:if test="cpty_settle_details_euro_sell">
                     <additional_field name="cpty_settle_details_euro_sell" type="string" scope="master">
                           <xsl:value-of select="cpty_settle_details_euro_sell"/>
                     </additional_field>
              </xsl:if>
              <xsl:if test="cpty_contact_details_euro_sell">
                     <additional_field name="cpty_contact_details_euro_sell" type="string" scope="master">
                           <xsl:value-of select="cpty_contact_details_euro_sell"/>
                     </additional_field>
              </xsl:if>
                            <!-- end -->
                            
                          <!-- Euro Bonds Buy Additional -->
                <xsl:if test="isin_no_euro_buy">
                     <additional_field name="isin_no_euro_buy" type="string" scope="master">
                           <xsl:value-of select="isin_no_euro_buy"/>
                     </additional_field>
              </xsl:if>
              <xsl:if test="secure_name_euro_buy">
                     <additional_field name="secure_name_euro_buy" type="string" scope="master">
                           <xsl:value-of select="secure_name_euro_buy"/>
                     </additional_field>
              </xsl:if>
              <xsl:if test="face_amt_euro_buy">
                     <additional_field name="face_amt_euro_buy" type="string" scope="master">
                           <xsl:value-of select="face_amt_euro_buy"/>
                     </additional_field>
              </xsl:if>
              <xsl:if test="date_settle_euro_buy">
                     <additional_field name="date_settle_euro_buy" type="string" scope="master">
                           <xsl:value-of select="date_settle_euro_buy"/>
                     </additional_field>
              </xsl:if>
              <xsl:if test="date_trade_euro_buy">
                     <additional_field name="date_trade_euro_buy" type="string" scope="master">
                           <xsl:value-of select="date_trade_euro_buy"/>
                     </additional_field>
              </xsl:if>
              <xsl:if test="deal_price_euro_buy">
                     <additional_field name="deal_price_euro_buy" type="string" scope="master">
                           <xsl:value-of select="deal_price_euro_buy"/>
                     </additional_field>
              </xsl:if>
              <xsl:if test="settle_amt_euro_buy_amt">
                     <additional_field name="settle_amt_euro_buy_amt" type="string" scope="master">
                           <xsl:value-of select="settle_amt_euro_buy_amt"/>
                     </additional_field>
              </xsl:if>
              <xsl:if test="settle_amt_euro_buy_cur_code">
                     <additional_field name="settle_amt_euro_buy_cur_code" type="string" scope="master">
                           <xsl:value-of select="settle_amt_euro_buy_cur_code"/>
                     </additional_field>
              </xsl:if>
              <xsl:if test="counterparty_name_euro_buy">
                     <additional_field name="counterparty_name_euro_buy" type="string" scope="master">
                           <xsl:value-of select="counterparty_name_euro_buy"/>
                     </additional_field>
              </xsl:if>
              <xsl:if test="cpty_settle_details_euro_buy">
                     <additional_field name="cpty_settle_details_euro_buy" type="string" scope="master">
                           <xsl:value-of select="cpty_settle_details_euro_buy"/>
                     </additional_field>
              </xsl:if>
              <xsl:if test="cpty_contact_details_euro_buy">
                     <additional_field name="cpty_contact_details_euro_buy" type="string" scope="master">
                           <xsl:value-of select="cpty_contact_details_euro_buy"/>
                     </additional_field>
              </xsl:if>
                            <!-- end -->
              
	</xsl:template>

</xsl:stylesheet>