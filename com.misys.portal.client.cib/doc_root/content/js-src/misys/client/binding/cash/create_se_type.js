/*
 * ---------------------------------------------------------- 
 * Event Binding for Cheque Inquiry Status
 * 
 * Copyright (c) 2000-2011 Misys (http://www.misys.com), All Rights Reserved.
 * 
 * version: 1.0
 * 
 * author: Nijamudeen
 * ----------------------------------------------------------
 */
dojo.require("misys.validation.common");
dojo.require("dijit.form.ValidationTextBox");
dojo.require("misys.form.CurrencyTextBox");
dojo.provide("misys.client.binding.cash.create_se_type");
dojo.require("misys.form.BusinessDateTextBox");
dojo.require("misys.form.SpreadTextBox");
(function(/* Dojo */d, /* Dijit */dj, /* Misys */m) {
																
		
	function manageOnFormLoad(mainSEType,subSEType){
		var spotSection = d.byId("se_spot_section");
		var swapSection = d.byId("se_derivative_swap_section");
		var fwdSection = d.byId("se_derivate_fwd_section");
		var delSection = d.byId("fx_derivative_del_opt_section");
		var subTypeFade = d.byId("se_sub_type");
		var subTypeFixed = d.byId("se_sub_type_fi");
		var fixedTBillAuction = d.byId("treasury_bills_fi");
		var fixedTBondAuction = d.byId("treasury_bonds_fi");
		var fixedTBillSecondary = d.byId("treasury_bills_secondary_fi");
		var fixedTBondSecondary = d.byId("treasury_bonds_secondary_fi");
		var fixedEuroBuying = d.byId("treasury_euro_bonds_buying_fi");
		var fixedEuroSelling = d.byId("treasury_euro_bonds_selling_fi");
		var shareSubscibtion = d.byId("se_share_subs");
		var subFiTypeDiv = dj.byId("se_sub_type_fi");
		var subFiTypeOption = dj.byId("type_sub_se_fi");
		if(mainSEType === '02'){
			
			if(subSEType === '01'){
				m.animate("fadeIn",  swapSection);
				_deriSwapFieldValidation(true);
			}else{
			
				m.animate("fadeOut",  swapSection);
				_deriSwapFieldValidation(false);
			}
			
			if(subSEType === '02'){
				
				m.animate("fadeIn",  fwdSection);
				_deriFwdFieldValidation(true);
			}else{
				m.animate("fadeOut",  fwdSection);
				_deriFwdFieldValidation(false);
			}
			
			if(subSEType === '03'){
				m.animate("fadeIn",  delSection);
				_deriDelOptFieldValidation(true);
			}else{
				m.animate("fadeOut",  delSection);
				_deriDelOptFieldValidation(false);
			}
						
		}
		
		if(mainSEType === '03'){
			if(subSEType === '01'){
				m.animate("fadeIn",  fixedTBillAuction);
				_fiTBillAuction(true);
			}else{
				m.animate("fadeOut",  fixedTBillAuction);
				_fiTBillAuction(false);
			}
			
			if(subSEType === '02'){
				m.animate("fadeIn",  fixedTBondAuction);
				_fiTBondAuction(true);
			}else{
				m.animate("fadeOut",  fixedTBondAuction);
				_fiTBondAuction(false);
			}			
			if(subSEType === '03'){
				m.animate("fadeIn",  fixedTBillSecondary);
				_fiTbillSecondary(true);
			}else{
				m.animate("fadeOut",  fixedTBillSecondary);
				_fiTbillSecondary(false);
			}			
			if(subSEType === '04'){
				m.animate("fadeIn",  fixedTBondSecondary);
				_fiTBondSecondary(true);
			}else{
				m.animate("fadeOut",  fixedTBondSecondary);
				_fiTBondSecondary(false);
			}
			
			if(subSEType === '05'){
				m.animate("fadeIn",  fixedEuroBuying);
				_fiEuroBondBuying(true);
			}else{
				m.animate("fadeOut",  fixedEuroBuying);
				_fiEuroBondBuying(false);
			}											
			if(subSEType === '06'){
				m.animate("fadeIn",  fixedEuroSelling);
				_fiEuroBondSelling(true);
			}else{
				m.animate("fadeOut",  fixedEuroSelling);
				_fiEuroBondSelling(false);
			}
						
		}				
	}

	function deleteAttachment(){
		    	
			console.debug("[misys.grid.DataGrid] onDelete Furqan");
			var that = this;
			var callBack = function(){
					// Unselect all rows
		            var items = that.selection.getSelected();
		            if (items.length) {
		                // Iterate through the list of selected items and unselect them
		                dojo.forEach(items, function(selectedItem) {
		                    if (selectedItem !== null) {
		                        // Delete the item from the data store:
		                    	that.selection.setSelected(selectedItem, false);
		                    }
		                }, that);
		            }
		            
					// Then, select row to be removed
		            that.selection.setSelected(event.rowIndex, true);
					// Get all selected items from the Grid:
		            items = that.selection.getSelected();
		            if (items.length) {
		                // Iterate through the list of selected items
		            	// and remove them from the store
		                dojo.forEach(items, function(selectedItem) {
		                    if (selectedItem !== null) {
		                        // Delete the item from the data store:
		                    	that.store.deleteItem(selectedItem);
		                    }
		                }, that);
		                that.store.save();
		            }
		            
		            // Unselect all rows
		            items = that.selection.getSelected();
		            if (items.length) {
		                // Iterate through the list of selected items
		            	// and unselect them
		                dojo.forEach(items, function(selectedItem) {
		                    if (selectedItem !== null) {
		                        // Delete the item from the data store:
		                    	that.selection.setSelected(selectedItem, false);
		                    }
		                }, that);
		            }    
		            
					setTimeout(dojo.hitch(that.gridMultipleItemsWidget, "renderSections"), 100);
					// Publish a deleteGrid Record event to be able to take some actions in the page
					dojo.publish(that._deleteGridRecord);
			};
			misys.dialog.show("CONFIRMATION",misys.getLocalization("confirmDeletionGridRecord"),'',callBack);
    	

	}
	

	
	function _beneficiaryButtonHandler()
	{
		
		var applicantActNo = dj.byId('cus_debitacc_act_name').get('value');
		if (applicantActNo === "")
		{
			m.dialog.show("ERROR", m.getLocalization("selectDebitFirst"));
			return;
		}
		var subProdCode = dijit.byId('sub_product_code').get('value');
		var proSubProdCode = "FT:INT";
		m.showSearchUserAccountsDialog("useraccount", "['beneficiary_name', 'beneficiary_account', 'beneficiary_account_id', 'beneficiary_act_cur_code', 'beneficiary_id','beneficiary_act_pab','beneficiary_act_product_types']",
					'applicant_act_no', 'entity', 'credit', proSubProdCode, 'width:750px;height:400px;', m.getLocalization("ListOfAccountsTitleMessage"),'','','','','','','');
					}
	
	
	
	function checkNumber(){
		var fieldData = dj.byId(this).get("value");
		var field = dj.byId(this);
		var numberField;
		if(fieldData < 0 || fieldData > 0){
			numberField = true;
		}else{
			
			displayMessage = m.getLocalization("invalidvalue");
			field.set("state", "Error");
			//dijit.hideTooltip(field.domNode);
			//dijit.showTooltip(displayMessage,field.domNode, 0);
			dj.hideTooltip(field.domNode);
			dj.showTooltip(displayMessage,field.domNode, 0);						
		}
	}
	
	function _populateChqStatusResponse(response, ioArgs)
	{
	}

	function _spotFieldValidation(validationStatus){
		
		m.toggleRequired("val_date", validationStatus);
		m.toggleRequired("cus_debitacc_act_name", validationStatus);
		m.toggleRequired("sefi_credit_account_act_name", validationStatus);
		m.toggleRequired("rate_sefi", validationStatus);
		
		
		
	}
	
	function _deriSwapFieldValidation(validationStatus){

		m.toggleRequired("swap_debit_account_act_name", validationStatus);
		m.toggleRequired("swap_credit_account_act_name", validationStatus);		
		m.toggleRequired("value_date_swap_near", validationStatus);		
		m.toggleRequired("swap_credit_account_far_act_name", validationStatus);
		m.toggleRequired("swap_debit_account_far_act_name", validationStatus);
		m.toggleRequired("value_date_swap_far", validationStatus);
		m.toggleRequired("rate_swap_near", validationStatus);	
		m.toggleRequired("rate_swap_far", validationStatus);
	}
	
	function _deriFwdFieldValidation(validationStatus){

		m.toggleRequired("fwd_credit_act_name", validationStatus);
		m.toggleRequired("fwd_debit_act_name", validationStatus);
		m.toggleRequired("fwd_value_date", validationStatus);	
		m.toggleRequired("rate_fwd_deal", validationStatus);
	}
	
	function _deriDelOptFieldValidation(validationStatus){

		m.toggleRequired("del_opt_pre_date", validationStatus);
	
		m.toggleRequired("del_opt_debit_account_act_name", validationStatus);
		m.toggleRequired("del_opt_credit_account_act_name", validationStatus);
		m.toggleRequired("del_opt_exp_date", validationStatus);	
		m.toggleRequired("del_opt_strike_rate", validationStatus);
		m.toggleRequired("del_opt_option", validationStatus);
		m.toggleRequired("del_opt_option_type", validationStatus);
		m.toggleRequired("del_opt_option_style", validationStatus);
		m.toggleRequired("del_opt_option_cutoff", validationStatus);
		m.toggleRequired("transaction_amount_derivative", validationStatus);
		m.toggleRequired("premium_del_amount", validationStatus);
	//	m.toggleRequired("premium_del_amount_cur_code", validationStatus);
		m.toggleRequired("transaction_amount_derivative", validationStatus);
		
	}
	
	function _fiTBillAuction(validationStatus){
	
		m.toggleRequired("date_maturity", validationStatus);
		m.toggleRequired("date_issue", validationStatus);
		m.toggleRequired("face_value_cur_code", validationStatus);
		m.toggleRequired("face_value_amt", validationStatus);
		m.toggleRequired("rate_bill_auc", validationStatus);
		m.toggleRequired("deb_accnt_tbills_act_name", validationStatus);		
		m.toggleRequired("tel_fx_bill_auc", validationStatus);		
		//m.toggleRequired("remarks_tr_fx_inc", validationStatus);
		m.toggleRequired("face_value_treasury_bills_cur_code", validationStatus);
		m.toggleRequired("face_value_treasury_bills_amt", validationStatus);
		
		
	}
	function _fiTbillSecondary(validationStatus){
	
		m.toggleRequired("bills_maturity_mkt_req", validationStatus);		
		m.toggleRequired("settle_date", validationStatus);
		m.toggleRequired("select_sb_bills_secondary", validationStatus);
		m.toggleRequired("face_value_mkt_req_secondary_bills_cur_code", validationStatus);
		m.toggleRequired("face_value_mkt_req_secondary_bills_amt", validationStatus);
		m.toggleRequired("rate_mkt_req", validationStatus);
		m.toggleRequired("debit_acc_mkt_req_act_name", validationStatus);
		m.toggleRequired("credit_acc_mkt_req_act_name", validationStatus);
		m.toggleRequired("tel_mkt_req_secondary_bills", validationStatus);
		
	}
	
	function _fiTBondAuction(validationStatus){
		
	
		m.toggleRequired("bonds_type_km", validationStatus);
		m.toggleRequired("issue_date_km_fx_temp2", validationStatus);
		m.toggleRequired("_cur_code", validationStatus);
		m.toggleRequired("_amt", validationStatus);
		m.toggleRequired("arate_km_fx_temp2", validationStatus);		
		m.toggleRequired("deb_accnt_act_name", validationStatus);
		m.toggleRequired("unif_code_treasury_bills", validationStatus);
		m.toggleRequired("book_keep_name_treasury_bills", validationStatus);		
		m.toggleRequired("book_keep_code_treasury_bills", validationStatus);
		//m.toggleRequired("remarks_bond_auc_treasury_bills", validationStatus);
		m.toggleRequired("deb_accnt_treasury_bills_act_name", validationStatus);
		m.toggleRequired("tel_fx_bond_auction", validationStatus);
		
		
	}
	
	
	function _fiTBondSecondary(validationStatus){
		
		m.toggleRequired("maturity_date_bond_type", validationStatus);		
		m.toggleRequired("date_settle", validationStatus);
		m.toggleRequired("date_issue_tbonds_sec", validationStatus);
		m.toggleRequired("date_deal_tbonds_sec", validationStatus);
		m.toggleRequired("deb_accnt_secondary_bonds_act_name", validationStatus);		
		m.toggleRequired("deb_accnt", validationStatus);		
		m.toggleRequired("cred_accnt_act_name", validationStatus);		
		m.toggleRequired("select_sb", validationStatus);		
		m.toggleRequired("unif_code_bonds_secondary", validationStatus);		
		m.toggleRequired("book_keep_name_bonds_secondary", validationStatus);		
		m.toggleRequired("book_keep_code_bonds_secondary", validationStatus);		
		m.toggleRequired("tel_fx_bond_auc_sec", validationStatus);		
	//	m.toggleRequired("remarks_bond_auc", validationStatus);	
		m.toggleRequired("face_value_secondary_bond_cur_code", validationStatus);
		m.toggleRequired("face_value_secondary_bond_amt", validationStatus);

	}
	
	
	function _fiEuroBondBuying(validationStatus){
		
		m.toggleRequired("maturity_date_euro_buy", validationStatus);		
		m.toggleRequired("coupon_euro_buy", validationStatus);
		m.toggleRequired("rating_euro_buy", validationStatus);
		m.toggleRequired("cust_mob_euro_buy", validationStatus);
		m.toggleRequired("cust_acc_euro_buy_act_name", validationStatus);		
		m.toggleRequired("max_cost_euro_buy_cur_code", validationStatus);
		m.toggleRequired("max_cost_euro_buy_amt", validationStatus);
		m.toggleRequired("settle_amt_euro_buy_cur_code", validationStatus);
		m.toggleRequired("settle_amt_euro_buy_amt", validationStatus);
		m.toggleRequired("custody_name_euro_buy", validationStatus);
		m.toggleRequired("secure_name_euro_buy", validationStatus);
		m.toggleRequired("isin_no_euro_buy", validationStatus);
		m.toggleRequired("face_amt_euro_buy", validationStatus);
		m.toggleRequired("date_trade_euro_buy", validationStatus);
		m.toggleRequired("date_settle_euro_buy", validationStatus);
		m.toggleRequired("deal_price_euro_buy", validationStatus);
		m.toggleRequired("counterparty_name_euro_buy", validationStatus);
		m.toggleRequired("cpty_settle_details_euro_buy", validationStatus);
		
		
	}
	
	function _fiEuroBondSelling(validationStatus){
		
		m.toggleRequired("maturity_date_euro_sell", validationStatus);
		m.toggleRequired("coupon_euro_sell", validationStatus);
		m.toggleRequired("rating_euro_sell", validationStatus);
		m.toggleRequired("max_cost_euro_sell_amt", validationStatus);	
		m.toggleRequired("settle_amt_euro_sell_amt", validationStatus);	
		m.toggleRequired("cust_mob_euro_sell", validationStatus);
		m.toggleRequired("cust_acc_euro_sell_act_name", validationStatus);
		//m.toggleRequired("custody_name_euro_sell", validationStatus);
		m.toggleRequired("settle_amt_euro_sell_cur_code", validationStatus);
		m.toggleRequired("max_cost_euro_sell_cur_code", validationStatus);
		m.toggleRequired("secure_name_euro_sell", validationStatus);
		m.toggleRequired("isin_no_euro_sell", validationStatus);
		m.toggleRequired("face_amt_euro_sell", validationStatus);
		m.toggleRequired("date_trade_euro_sell", validationStatus);
		m.toggleRequired("date_settle_euro_sell", validationStatus);
		m.toggleRequired("deal_price_euro_sell", validationStatus);
		m.toggleRequired("counterparty_name_euro_sell", validationStatus);
		m.toggleRequired("cpty_settle_details_euro_sell", validationStatus);
		
	}
	
	function _shareSubscribtion(validationStatus)
	{//validationStatus = false;
		
		m.toggleRequired("share_order_acc_act_name", validationStatus);
		m.toggleRequired("ssubs_name", validationStatus);
		m.toggleRequired("shares_address", validationStatus);
		m.toggleRequired("shares_tel_num", validationStatus);
		m.toggleRequired("shares_uni_code", validationStatus);
		m.toggleRequired("shares_stock_name", validationStatus);
		//m.toggleRequired("shares_stock_symbol", validationStatus);
		m.toggleRequired("shares_total_sub_amt", validationStatus);
		m.toggleRequired("capital_incr", validationStatus);
		m.toggleRequired("no_share_sub", validationStatus);
		m.toggleRequired("paid_amt", validationStatus);
		m.toggleRequired("shares_paymt_method", validationStatus);
		m.toggleRequired("share_cust_unicode", validationStatus);
		m.toggleRequired("se_cur_code",validationStatus);
		m.toggleRequired("ft_amt",validationStatus);
		
	}
	
	function _validateMultiplesOfAmount()
		{
			
			// Test that the last shipment date is less than or equal to the 
			// expiry date.
			var field = dijit.byId(this);		
			var displayMessage = '';
			var amount = dijit.byId(this).get("value");
			if(amount % 25000 !== 0) 
				{																
					field.focus();
					displayMessage = m.getLocalization("multipleOftwentyfive");
					field.set("value", "");
					field.set("state", "Error");
					//dijit.hideTooltip(field.domNode);
					//dijit.showTooltip(displayMessage,field.domNode, 0);
					dj.hideTooltip(field.domNode);
					dj.showTooltip(displayMessage,field.domNode, 0);
							
				}		
		}
	
	function _validateMultiplesOfThousandAmount()
		{
			
			// Test that the last shipment date is less than or equal to the 
			// expiry date.
			var field = dijit.byId(this);		
			var displayMessage = '';
			var amount = dijit.byId(this).get("value");
			if(amount % 1000 !== 0) 
				{																
					field.focus();
					displayMessage = m.getLocalization("multipleOfthousand");
					field.set("value", "");
					field.set("state", "Error");
					//dijit.hideTooltip(field.domNode);
					//dijit.showTooltip(displayMessage,field.domNode, 0);
					dj.hideTooltip(field.domNode);
					dj.showTooltip(displayMessage,field.domNode, 0);
							
				}		
		}
	
	function _validateMaturityDateWithIssueDate()
	{
		//Inheriting the parent behaviour
		var maturity_date_val = dj.byId("date_maturity").get("value");
		var issue_date_val = dj.byId("date_issue").get("value");
		if(maturity_date_val){

			var dateMaturityObj = new Date(maturity_date_val);			
			var dateIssueObj = new Date(issue_date_val);			
			var issueMonth = dateIssueObj.getUTCMonth() + 1; //months from 1-12
			var issueDay = dateIssueObj.getUTCDate();
			var issueYear = dateIssueObj.getUTCFullYear();			
			var matMonth = dateMaturityObj.getUTCMonth() + 1; //months from 1-12
			var matDay = dateMaturityObj.getUTCDate();
			var matYear = dateMaturityObj.getUTCFullYear();
			var issueDateFinal = issueDay+issueMonth+issueYear;
			var matDateFinal = matDay+matMonth+matYear;		
			var maturity_date = dj.byId("date_maturity");
			var issue_date = dj.byId("date_issue");
			var comp = m.compareDateFields(issue_date, maturity_date);
			var matCheck = false;
			
			if(!m.compareDateFields(issue_date, maturity_date)) {
				
				displayMessage = m.getLocalization("maturitydategreaterissue");
				maturity_date.set("state", "Error");
				//dijit.hideTooltip(field.domNode);
				//dijit.showTooltip(displayMessage,field.domNode, 0);
				dj.hideTooltip(maturity_date.domNode);
				dj.showTooltip(displayMessage,maturity_date.domNode, 0);
				matCheck = true;
			
			}						
			if(!matCheck){
				
					if(issueDateFinal === matDateFinal){						
						
						displayMessage = m.getLocalization("maturitydategreaterissue");
						maturity_date.set("state", "Error");
						//dijit.hideTooltip(field.domNode);
						//dijit.showTooltip(displayMessage,field.domNode, 0);
						dj.hideTooltip(maturity_date.domNode);
						dj.showTooltip(displayMessage,maturity_date.domNode, 0);
					}	
			}
			
			
		}		
	}
	//Customization Starts for Auction Date (Treasury Bonds Auction)
	function _validateAuctionDate()
	{
		//Inheriting the parent behaviour
		var auc_date = dj.byId("issue_date_km_fx_temp2").get("value");
		var issue_date_val = dj.byId("appl_date").get("value");
		if(auc_date){

			var dateMaturityObj = new Date(auc_date);			
			var dateIssueObj = new Date(issue_date_val);			
			var issueMonth = dateIssueObj.getUTCMonth() + 1; //months from 1-12
			var issueDay = dateIssueObj.getUTCDate();
			var issueYear = dateIssueObj.getUTCFullYear();			
			var matMonth = dateMaturityObj.getUTCMonth() + 1; //months from 1-12
			var matDay = dateMaturityObj.getUTCDate();
			var matYear = dateMaturityObj.getUTCFullYear();
			var issueDateFinal = issueDay+issueMonth+issueYear;
			var matDateFinal = matDay+matMonth+matYear;		
			var maturity_date = dj.byId("issue_date_km_fx_temp2");
			var issue_date = dj.byId("appl_date");
			var comp = m.compareDateFields(issue_date, maturity_date);
			var matCheck = false;
			
			if(!m.compareDateFields(issue_date, maturity_date)) {
				
				displayMessage = m.getLocalization("auctionnottoday");
				maturity_date.set("state", "Error");
				//dijit.hideTooltip(field.domNode);
				//dijit.showTooltip(displayMessage,field.domNode, 0);
				dj.hideTooltip(maturity_date.domNode);
				dj.showTooltip(displayMessage,maturity_date.domNode, 0);
				matCheck = true;
			
			}						
			if(!matCheck){
				
					if(issueDateFinal === matDateFinal){						
						
						displayMessage = m.getLocalization("auctiondatemustFuture");
						maturity_date.set("state", "Error");
						//dijit.hideTooltip(field.domNode);
						//dijit.showTooltip(displayMessage,field.domNode, 0);
						dj.hideTooltip(maturity_date.domNode);
						dj.showTooltip(displayMessage,maturity_date.domNode, 0);
					}	
			}
			
			
		}		
		
	}
	//end
	//Customization Starts for Value Date (Swap Near)
	function _validateValueDateWithIssueDateSWAPNear()
	{
		//Inheriting the parent behaviour
		var maturity_date_val = dj.byId("value_date_swap_near").get("value");
		var issue_date_val = dj.byId("appl_date").get("value");
		if(maturity_date_val){

			var dateMaturityObj = new Date(maturity_date_val);			
			var dateIssueObj = new Date(issue_date_val);			
			var issueMonth = dateIssueObj.getUTCMonth() + 1; //months from 1-12
			var issueDay = dateIssueObj.getUTCDate();
			var issueYear = dateIssueObj.getUTCFullYear();			
			var matMonth = dateMaturityObj.getUTCMonth() + 1; //months from 1-12
			var matDay = dateMaturityObj.getUTCDate();
			var matYear = dateMaturityObj.getUTCFullYear();
			var issueDateFinal = issueDay+issueMonth+issueYear;
			var matDateFinal = matDay+matMonth+matYear;		
			var maturity_date = dj.byId("value_date_swap_near");
			var issue_date = dj.byId("appl_date");
			var comp = m.compareDateFields(issue_date, maturity_date);
			var matCheck = false;
			
			if(!m.compareDateFields(issue_date, maturity_date)) {
				
				displayMessage = m.getLocalization("valuedategreatersettle");
				maturity_date.set("state", "Error");
				//dijit.hideTooltip(field.domNode);
				//dijit.showTooltip(displayMessage,field.domNode, 0);
				dj.hideTooltip(maturity_date.domNode);
				dj.showTooltip(displayMessage,maturity_date.domNode, 0);
				matCheck = true;
			
			}						
			if(!matCheck){
				
					if(issueDateFinal === matDateFinal){						
						
						displayMessage = m.getLocalization("maturitydategreaterissue");
						maturity_date.set("state", "Error");
						//dijit.hideTooltip(field.domNode);
						//dijit.showTooltip(displayMessage,field.domNode, 0);
						dj.hideTooltip(maturity_date.domNode);
						dj.showTooltip(displayMessage,maturity_date.domNode, 0);
					}	
			}
			
			
		}		
		
	}
	//end
	//Customization Starts for Value Date (Swap Far)
	function _validateValueDateWithIssueDateSWAPFar()
	{
		//Inheriting the parent behaviour
		var maturity_date_val = dj.byId("value_date_swap_far").get("value");
		var issue_date_val = dj.byId("appl_date").get("value");
		if(maturity_date_val){

			var dateMaturityObj = new Date(maturity_date_val);			
			var dateIssueObj = new Date(issue_date_val);			
			var issueMonth = dateIssueObj.getUTCMonth() + 1; //months from 1-12
			var issueDay = dateIssueObj.getUTCDate();
			var issueYear = dateIssueObj.getUTCFullYear();			
			var matMonth = dateMaturityObj.getUTCMonth() + 1; //months from 1-12
			var matDay = dateMaturityObj.getUTCDate();
			var matYear = dateMaturityObj.getUTCFullYear();
			var issueDateFinal = issueDay+issueMonth+issueYear;
			var matDateFinal = matDay+matMonth+matYear;		
			var maturity_date = dj.byId("value_date_swap_far");
			var issue_date = dj.byId("appl_date");
			var comp = m.compareDateFields(issue_date, maturity_date);
			var matCheck = false;
			
			if(!m.compareDateFields(issue_date, maturity_date)) {
				
				displayMessage = m.getLocalization("valuedategreatersettle");
				maturity_date.set("state", "Error");
				//dijit.hideTooltip(field.domNode);
				//dijit.showTooltip(displayMessage,field.domNode, 0);
				dj.hideTooltip(maturity_date.domNode);
				dj.showTooltip(displayMessage,maturity_date.domNode, 0);
				matCheck = true;
			
			}						
			if(!matCheck){
				
					if(issueDateFinal === matDateFinal){						
						
						displayMessage = m.getLocalization("maturitydategreaterissue");
						maturity_date.set("state", "Error");
						//dijit.hideTooltip(field.domNode);
						//dijit.showTooltip(displayMessage,field.domNode, 0);
						dj.hideTooltip(maturity_date.domNode);
						dj.showTooltip(displayMessage,maturity_date.domNode, 0);
					}	
			}
			
			
		}		
		
	}
	//end
	//Customization Starts for Forward Value Date (Forward Deals)
	function _validateValueDateWithIssueDateFwdDeal()
	{
		//Inheriting the parent behaviour
		var maturity_date_val = dj.byId("fwd_value_date").get("value");
		var issue_date_val = dj.byId("appl_date").get("value");
		if(maturity_date_val){

			var dateMaturityObj = new Date(maturity_date_val);			
			var dateIssueObj = new Date(issue_date_val);			
			var issueMonth = dateIssueObj.getUTCMonth() + 1; //months from 1-12
			var issueDay = dateIssueObj.getUTCDate();
			var issueYear = dateIssueObj.getUTCFullYear();			
			var matMonth = dateMaturityObj.getUTCMonth() + 1; //months from 1-12
			var matDay = dateMaturityObj.getUTCDate();
			var matYear = dateMaturityObj.getUTCFullYear();
			var issueDateFinal = issueDay+issueMonth+issueYear;
			var matDateFinal = matDay+matMonth+matYear;		
			var maturity_date = dj.byId("fwd_value_date");
			var issue_date = dj.byId("appl_date");
			var comp = m.compareDateFields(issue_date, maturity_date);
			var matCheck = false;
			
			if(!m.compareDateFields(issue_date, maturity_date)) {
				
				displayMessage = m.getLocalization("valuedategreatersettle");
				maturity_date.set("state", "Error");
				//dijit.hideTooltip(field.domNode);
				//dijit.showTooltip(displayMessage,field.domNode, 0);
				dj.hideTooltip(maturity_date.domNode);
				dj.showTooltip(displayMessage,maturity_date.domNode, 0);
				matCheck = true;
			
			}						
			if(!matCheck){
				
					if(issueDateFinal === matDateFinal){						
						
						displayMessage = m.getLocalization("maturitydategreaterissue");
						maturity_date.set("state", "Error");
						//dijit.hideTooltip(field.domNode);
						//dijit.showTooltip(displayMessage,field.domNode, 0);
						dj.hideTooltip(maturity_date.domNode);
						dj.showTooltip(displayMessage,maturity_date.domNode, 0);
					}	
			}
			
			
		}		
		
	}
	//end
	//Customization Starts for Forward Value Date (Forward Deals)
	function _validateValueDate()
	{
		//Inheriting the parent behaviour
		var maturity_date_val = dj.byId("val_date").get("value");
		var issue_date_val = dj.byId("appl_date").get("value");
		if(maturity_date_val){

			var dateMaturityObj = new Date(maturity_date_val);			
			var dateIssueObj = new Date(issue_date_val);			
			var issueMonth = dateIssueObj.getUTCMonth() + 1; //months from 1-12
			var issueDay = dateIssueObj.getUTCDate();
			var issueYear = dateIssueObj.getUTCFullYear();			
			var matMonth = dateMaturityObj.getUTCMonth() + 1; //months from 1-12
			var matDay = dateMaturityObj.getUTCDate();
			var matYear = dateMaturityObj.getUTCFullYear();
			var issueDateFinal = issueDay+issueMonth+issueYear;
			var matDateFinal = matDay+matMonth+matYear;		
			var maturity_date = dj.byId("val_date");
			var issue_date = dj.byId("appl_date");
			var comp = m.compareDateFields(issue_date, maturity_date);
			var matCheck = false;
			
			if(!m.compareDateFields(issue_date, maturity_date)) {
				
				displayMessage = m.getLocalization("valuedategreatersettle");
				maturity_date.set("state", "Error");
				//dijit.hideTooltip(field.domNode);
				//dijit.showTooltip(displayMessage,field.domNode, 0);
				dj.hideTooltip(maturity_date.domNode);
				dj.showTooltip(displayMessage,maturity_date.domNode, 0);
				matCheck = true;
			
			}						
			if(!matCheck){
				
					if(issueDateFinal === matDateFinal){						
						
						displayMessage = m.getLocalization("maturitydategreaterissue");
						maturity_date.set("state", "Error");
						//dijit.hideTooltip(field.domNode);
						//dijit.showTooltip(displayMessage,field.domNode, 0);
						dj.hideTooltip(maturity_date.domNode);
						dj.showTooltip(displayMessage,maturity_date.domNode, 0);
					}	
			}
			
			
		}		
		
	}
	//end
	function _validateMaturityDateWithSettlementDate()
	{
		//Inheriting the parent behaviour
		var maturity_date_val = dj.byId("bills_maturity_mkt_req").get("value");
		var issue_date_val = dj.byId("settle_date").get("value");				
		if(maturity_date_val){

			var dateMaturityObj = new Date(maturity_date_val);			
			var dateIssueObj = new Date(issue_date_val);			
			var issueMonth = dateIssueObj.getUTCMonth() + 1; //months from 1-12
			var issueDay = dateIssueObj.getUTCDate();
			var issueYear = dateIssueObj.getUTCFullYear();			
			var matMonth = dateMaturityObj.getUTCMonth() + 1; //months from 1-12
			var matDay = dateMaturityObj.getUTCDate();
			var matYear = dateMaturityObj.getUTCFullYear();
			var issueDateFinal = issueDay+issueMonth+issueYear;
			var matDateFinal = matDay+matMonth+matYear;		
			var maturity_date = dj.byId("bills_maturity_mkt_req");
			var issue_date = dj.byId("settle_date");
			var comp = m.compareDateFields(issue_date, maturity_date);
			var matCheck = false;
			
			if(!m.compareDateFields(issue_date, maturity_date)) {
				
				displayMessage = m.getLocalization("maturitydategreatersettle");
				maturity_date.set("state", "Error");
				//dijit.hideTooltip(field.domNode);
				//dijit.showTooltip(displayMessage,field.domNode, 0);
				dj.hideTooltip(maturity_date.domNode);
				dj.showTooltip(displayMessage,maturity_date.domNode, 0);
				matCheck = true;
			
			}						
			if(!matCheck){
				
					if(issueDateFinal === matDateFinal){						
						
						displayMessage = m.getLocalization("maturitydategreatersettle");
						maturity_date.set("state", "Error");
						//dijit.hideTooltip(field.domNode);
						//dijit.showTooltip(displayMessage,field.domNode, 0);
						dj.hideTooltip(maturity_date.domNode);
						dj.showTooltip(displayMessage,maturity_date.domNode, 0);
					}	
			}
			
			
		}	
		
		
	}
	
	
	function _validateMaturityDateWithSettlementDateBo()
	{
		//Inheriting the parent behaviour
		var maturity_date_val = dj.byId("maturity_date_bond_type").get("value");
		var issue_date_val = dj.byId("date_settle").get("value");				
		var dateMaturityObj = new Date(maturity_date_val);			
		var dateIssueObj = new Date(issue_date_val);			
		var issueMonth = dateIssueObj.getUTCMonth() + 1; //months from 1-12
		var issueDay = dateIssueObj.getUTCDate();
		var issueYear = dateIssueObj.getUTCFullYear();			
		var matMonth = dateMaturityObj.getUTCMonth() + 1; //months from 1-12
		var matDay = dateMaturityObj.getUTCDate();
		var matYear = dateMaturityObj.getUTCFullYear();
		var issueDateFinal = issueDay+issueMonth+issueYear;
		var matDateFinal = matDay+matMonth+matYear;		
		
		var maturity_date = dj.byId("maturity_date_bond_type");
		var issue_date = dj.byId("date_settle");
		var comp = m.compareDateFields(issue_date, maturity_date);
		var matCheck = false;
		
		if(!m.compareDateFields(issue_date, maturity_date)) {
			
			displayMessage = m.getLocalization("maturitydategreatersettle");
			maturity_date.set("state", "Error");		
			dj.hideTooltip(maturity_date.domNode);
			dj.showTooltip(displayMessage,maturity_date.domNode, 0);
			matCheck = true;
		
		}						
		if(!matCheck){
			
				if(issueDateFinal === matDateFinal){						
					
					displayMessage = m.getLocalization("maturitydategreatersettle");
					maturity_date.set("state", "Error");
					dj.hideTooltip(maturity_date.domNode);
					dj.showTooltip(displayMessage,maturity_date.domNode, 0);
				}	
		}
			
			
			
		
		
	}
	
	function leftPad(number, targetLength) {
    var output = number + '';
    while (output.length < targetLength) {
        output = '0' + output;
    }
    return output;
	}
	
function _validateTuesday(){
		
		var issue_date = dj.byId(this).get("value");
		var issue_date_field = dj.byId(this);
		var dateCal = new Date(issue_date);
		
		dateCal.setHours(0,0,0,0);
		var dateDay = dateCal.getUTCDay();
		var currentDate = new Date();
		
		currentDate.setHours(0,0,0,0);
		var currentDayNo = currentDate.getUTCDay();
		
		var currentMonth = leftPad(currentDate.getUTCMonth() + 1,2); //months from 1-12
		var currentDay = leftPad(currentDate.getUTCDate(),2);
		var currentYear = currentDate.getUTCFullYear();
		
		var dateCalMonth = leftPad(dateCal.getUTCMonth() + 1,2); //months from 1-12
		var dateCalDay = leftPad(dateCal.getUTCDate(), 2);
		var dateCalYear = dateCal.getUTCFullYear();
		
		
		var difference = dateCalDay - currentDay;
		var calDateFinal = dateCalYear.toString()+dateCalMonth.toString()+dateCalDay.toString();
		var currentDateFinal = currentYear.toString()+currentMonth.toString()+currentDay.toString();
		console.log("Issue Date = "+dateCal+" => Day = "+dateCalDay+" Month = "+dateCalMonth+" Year = "+dateCalYear);
		console.log("Calendar Date = "+currentDate+" => Day = "+currentDay+" Month = "+currentMonth+" Year = "+currentYear);
		console.log("Cal Date Final = "+calDateFinal+" Current Date Final = "+currentDateFinal);
		
		var displayMessage = "";
		var error = false;
		var issueerror = "";
		if(dateDay === currentDayNo && calDateFinal === currentDateFinal){
			issueerror = "nocurrenttuesday";				
			error = true;
		}else if(dateDay != '1'){			
		
			issueerror = "tuesdayonly";
			error = true;
		}
		if(calDateFinal < currentDateFinal){
			issueerror = "nobackdated";				
			error = true;
		}else if(difference > 7){
			if(!error){
					issueerror = "withinseven";				
					error = true;
			}
			
			
		}		
		if(error){
			
			issue_date_field.set("state", "Error");			
			displayMessage = m.getLocalization("issueerror"+issueerror);
			//dijit.hideTooltip(field.domNode);
			//dijit.showTooltip(displayMessage,field.domNode, 0);
			dj.hideTooltip(issue_date_field.domNode);
			dj.showTooltip(displayMessage,issue_date_field.domNode, 0);
		}
		
	}
	
		function _setApplicantReference ()
	{
		
	}
	
	function _markFieldAsRequired(field)
	{
		
	}
	
	function _fieldValidation()
	{
	}
	
	function _validateNoOfChequeBooks()
	{
		
	}
	
	function _fixedCurrencytoEGP(){
		dj.byId(this).set("value","EGP");
	}
	// To validate read only field widgetId "applicant_act_name".
	function _validateAccountNo()
	{
	}
	
	d.mixin(m._config, {		
		initReAuthParams : function(){	
			
			var reAuthParams = { 	productCode : 'SE',
			         				subProductCode : dj.byId("sub_product_code").get("value"),
			        				transactionTypeCode : '01',
			        				entity : '',			        				
			        				currency : '',
			        				amount : '',
			        				
			        				es_field1 : '',
			        				es_field2 : ''
								  };
			return reAuthParams;
		}
	});
	
	
	
	
	
	
	
	d.mixin(m, {				
		
			bind : function(){
				
				//Validation on fields
				//AB Customization 
				m.setValidation("email_fx_bill_auc", m.validateEmailAddr);
				m.setValidation("email_fx_bond_auc", m.validateEmailAddr);
				m.setValidation("isin_no_euro_sell", m.validateAlphaNumeric);
				m.setValidation("isin_no_euro_buy", m.validateAlphaNumeric);
				m.setValidation("email_mkt_req_secondary_bills", m.validateEmailAddr);
				m.setValidation("email_fx_bond_auc_bonds_secondary", m.validateEmailAddr);
				m.setValidation("_cur_code", m.validateCurrency);
				m.setValidation("face_value_treasury_bills_cur_code", m.validateCurrency);
				m.setValidation("face_value_mkt_req_secondary_bills_cur_code", m.validateCurrency);
				m.setValidation("face_value_secondary_bond_cur_code", m.validateCurrency);
				m.setValidation("max_cost_euro_buy_cur_code", m.validateCurrency);
				m.setValidation("max_cost_euro_sell_cur_code", m.validateCurrency); 
				m.setValidation("settle_amt_euro_sell_cur_code", m.validateCurrency);
				m.setValidation("settle_amt_euro_buy_cur_code", m.validateCurrency);
				m.setValidation("put_ccy_currr_cur_code", m.validateCurrency);
				m.setValidation("call_ccy_cur_code", m.validateCurrency);
				m.setValidation("max_cost_euro_buy_cur_code", m.validateCurrency);
				m.setValidation("se_cur_code", m.validateCurrency);
				
				//end
				
				m.connect("type_se", "onChange", function(){
					var secureEmailType = dj.byId("type_se").get("value");					
					var subFiType = dj.byId("type_sub_se_fi").get("value");
					var subType = dj.byId("type_sub_se").get("value");					
					var spotSection = d.byId("se_spot_section");
					var swapSection = d.byId("se_derivative_swap_section");
					var fwdSection = d.byId("se_derivate_fwd_section");
					var delSection = d.byId("fx_derivative_del_opt_section");
					var subTypeFade = d.byId("se_sub_type");
					var subFiTypeDiv = d.byId("se_sub_type_fi");
					var fixedTBillAuction = d.byId("treasury_bills_fi");
					var fixedTBondAuction = d.byId("treasury_bonds_fi");
					var fixedTBillSecondary = d.byId("treasury_bills_secondary_fi");
					var fixedTBondSecondary = d.byId("treasury_bonds_secondary_fi");
					var fixedEuroBuying = d.byId("treasury_euro_bonds_buying_fi");
					var fixedEuroSelling = d.byId("treasury_euro_bonds_selling_fi");
					var shareSubscibtion = d.byId("se_share_subs");
					var subFiTypeOption = dj.byId("type_sub_se_fi");

					
					
					
					if(secureEmailType == ""){
						m.animate("fadeOut", spotSection);
				 		m.animate("fadeOut", swapSection);
				 		m.animate("fadeOut", fwdSection);
				 		m.animate("fadeOut", delSection);
				 		m.animate("fadeOut", subTypeFade);
						m.animate("fadeOut", subFiTypeDiv);						
						m.animate("fadeOut", fixedTBillAuction);											
						m.animate("fadeOut", fixedTBillSecondary);
						m.animate("fadeOut", fixedTBondAuction);
						m.animate("fadeOut", fixedTBondSecondary);
						m.animate("fadeOut", fixedEuroBuying);
						m.animate("fadeOut", fixedEuroSelling);
						m.animate("fadeOut", shareSubscibtion);
						
				 	}
				 	else if(secureEmailType === '01')
						{
							
							
							m.animate("fadeIn",  spotSection);
							dj.byId("sub_product_code").set("value","SSPOT");
					 		m.animate("fadeOut",  swapSection);
					 		m.animate("fadeOut",  fwdSection);
					 		m.animate("fadeOut",  delSection);
					 		m.animate("fadeOut",  subTypeFade);
							m.animate("fadeOut",  subFiTypeDiv);
							m.animate("fadeOut", fixedTBillAuction);													
							m.animate("fadeOut", fixedTBillSecondary);
							m.animate("fadeOut", fixedTBondAuction);
							m.animate("fadeOut", fixedTBondSecondary);
							m.animate("fadeOut", fixedEuroBuying);
							m.animate("fadeOut", fixedEuroSelling);		
							m.animate("fadeOut", shareSubscibtion);
							m.animate("fadeIn",fileuploadse);
							_deriFwdFieldValidation(false);
							_spotFieldValidation(true);
							_deriDelOptFieldValidation(false);
							_deriSwapFieldValidation(false);
							_fiEuroBondBuying(false);
							_fiEuroBondSelling(false);
							_fiTBillAuction(false);
							_fiTBondAuction(false);
							_fiTBondSecondary(false);
							_fiTbillSecondary(false);
							_shareSubscribtion(false);

						}
					else if (secureEmailType === '02')
						{
							
						m.animate("fadeOut",  spotSection);
				 		m.animate("fadeOut",  swapSection);
				 		m.animate("fadeOut",  fwdSection);
				 		m.animate("fadeOut",  delSection);
				 		m.animate("fadeIn",  subTypeFade);
						m.animate("fadeOut",  subFiTypeDiv);
						m.animate("fadeOut", fixedTBillAuction);						
						m.animate("fadeOut", fixedTBillSecondary);
						m.animate("fadeOut", fixedTBondAuction);
						m.animate("fadeOut", fixedTBondSecondary);
						m.animate("fadeOut", fixedEuroBuying);
						m.animate("fadeOut", fixedEuroSelling);
						m.animate("fadeOut", shareSubscibtion);
						m.animate("fadeIn",fileuploadse);
						_deriFwdFieldValidation(false);
						_spotFieldValidation(false);
						_deriDelOptFieldValidation(false);
						_deriSwapFieldValidation(true);
						_fiEuroBondBuying(false);
						_fiEuroBondSelling(false);
						_fiTBillAuction(false);
						_fiTBondAuction(false);
						_fiTBondSecondary(false);
						_fiTbillSecondary(false);
						_shareSubscribtion(false);
						
						}	
					else if(secureEmailType === '03'){
						
						m.animate("fadeOut",  spotSection);
				 		m.animate("fadeOut",  swapSection);
				 		m.animate("fadeOut",  fwdSection);
				 		m.animate("fadeOut",  delSection);
				 		m.animate("fadeOut",  subTypeFade);
						m.animate("fadeIn",  subFiTypeDiv);
						m.animate("fadeOut", fixedTBillAuction);						
						m.animate("fadeOut", fixedTBillSecondary);
						m.animate("fadeOut", fixedTBondAuction);
						m.animate("fadeOut", fixedTBondSecondary);
						m.animate("fadeOut", fixedEuroBuying);
						m.animate("fadeOut", fixedEuroSelling);
						m.animate("fadeIn", subFiTypeOption);
						m.animate("fadeOut", shareSubscibtion);
						m.animate("fadeIn",fileuploadse);
						_deriFwdFieldValidation(false);
						_spotFieldValidation(false);
						_deriDelOptFieldValidation(false);
						_deriSwapFieldValidation(false);
						_fiEuroBondBuying(false);
						_fiEuroBondSelling(false);
						_fiTBillAuction(false);
						_fiTBondAuction(false);
						_fiTBondSecondary(false);
						_fiTbillSecondary(false);
						_shareSubscribtion(false);
					}
					else if (secureEmailType === '04')
						{
						dj.byId("sub_product_code").set("value","SSUB");
						m.animate("fadeOut",  spotSection);
				 		m.animate("fadeOut",  swapSection);
				 		m.animate("fadeOut",  fwdSection);
				 		m.animate("fadeOut",  delSection);
				 		m.animate("fadeOut",  subTypeFade);
						m.animate("fadeOut",  subFiTypeDiv);
						m.animate("fadeOut", fixedTBillAuction);						
						m.animate("fadeOut", fixedTBillSecondary);
						m.animate("fadeOut", fixedTBondAuction);
						m.animate("fadeOut", fixedTBondSecondary);
						m.animate("fadeOut", fixedEuroBuying);
						m.animate("fadeOut", fixedEuroSelling);
						m.animate("fadeOut", subFiTypeOption);
						m.animate("fadeIn", shareSubscibtion);
						m.animate("fadeIn",fileuploadse);
						_deriFwdFieldValidation(false);
						_spotFieldValidation(false);
						_deriDelOptFieldValidation(false);
						_deriSwapFieldValidation(false);
						_fiEuroBondBuying(false);
						_fiEuroBondSelling(false);
						_fiTBillAuction(false);
						_fiTBondAuction(false);
						_fiTBondSecondary(false);
						_fiTbillSecondary(false);
						_shareSubscribtion(true);
						

						}
					
					
				});
				m.connect("face_value_treasury_bills_amt", "onChange", _validateMultiplesOfAmount);
				m.connect("date_maturity","onChange",_validateMaturityDateWithIssueDate);
				m.connect("date_maturity","onBlur",_validateMaturityDateWithIssueDate);
				m.connect("value_date_swap_near","onBlur",_validateValueDateWithIssueDateSWAPNear);
				m.connect("issue_date_km_fx_temp2","onBlur",_validateAuctionDate);
				m.connect("issue_date_km_fx_temp2","onChange",_validateAuctionDate);
				m.connect("value_date_swap_far","onBlur",_validateValueDateWithIssueDateSWAPFar);
				m.connect("fwd_value_date","onBlur",_validateValueDateWithIssueDateFwdDeal);
				m.connect("val_date","onBlur",_validateValueDate);
				m.connect("settle_date","onChange",_validateMaturityDateWithSettlementDate);
				m.connect("settle_date","onBlur",_validateMaturityDateWithSettlementDate);
				m.connect("unif_code_bonds_secondary","onBlur",checkNumber);
				m.connect("unif_code_treasury_bills","onBlur",checkNumber);
				
				m.connect("bills_maturity_mkt_req","onChange",_validateMaturityDateWithSettlementDate);
				m.connect("bills_maturity_mkt_req","onBlur",_validateMaturityDateWithSettlementDate);
				m.connect("face_value_mkt_req_secondary_bills_amt", "onChange", _validateMultiplesOfAmount);
				m.connect("date_issue","onChange",_validateTuesday);
				m.connect("date_issue","onBlur",_validateTuesday);
				m.connect("_amt", "onChange", _validateMultiplesOfThousandAmount);
				m.connect("face_value_secondary_bond_amt", "onChange", _validateMultiplesOfThousandAmount);
//				m.connect("se_cur_code", "onChange", _validateMultiplesOfAmount);
		
//				m.connect("issue_date_km_fx_temp2","onChange",_validateTuesday);
//				m.connect("issue_date_km_fx_temp2","onBlur",_validateTuesday);
				m.connect("bills_maturity_mkt_req","onChange",_validateTuesday);
				m.connect("bills_maturity_mkt_req","onBlur",_validateTuesday);
				m.connect("maturity_date_bond_type","onChange",_validateMaturityDateWithSettlementDateBo);
				m.connect("date_settle","onChange",_validateMaturityDateWithSettlementDateBo);
				m.connect("maturity_date_bond_type","onBlur",_validateMaturityDateWithSettlementDateBo);
				m.connect("date_settle","onBlur",_validateMaturityDateWithSettlementDateBo);
				
				
				//DR - CR Mandatory Deliveriable Option
			
			m.connect("del_opt_option","onChange",function(){
				//alert('Function Initiated');
				var del_option_opt = dj.byId("del_opt_option").get("value");
				
				if(del_option_opt === "BOUGHT")
					{
					
						d.style("del_opt_credit_account_act_name_row","display","none");
						d.style("del_opt_debit_account_act_name_row","display","block");
						m.toggleRequired("del_opt_credit_account_act_name", false);
						m.toggleRequired("del_opt_debit_account_act_name", true);
					
					}
				else if(del_option_opt === "SOLD")
					{
						
							d.style("del_opt_credit_account_act_name_row","display","block");
							d.style("del_opt_debit_account_act_name_row","display","none");
							m.toggleRequired("del_opt_debit_account_act_name", false);
							m.toggleRequired("del_opt_credit_account_act_name", true);
						
					
					}
				
			});
			
			
			
			
			//	Other Price Fields Start
				
				m.connect("mrkt_price_fi", "onClick",function(){
					if(dj.byId("mrkt_price_fi").get("checked")){
						
						d.style("other_price_row","display","none");
					}
				});
					
				m.connect("other_prices_fi", "onClick",function(){
					if(dj.byId("other_prices_fi").get("checked")){
						
						d.style("other_price_row","display","block");
					}
				});
				
				m.connect("sefi_credit_account_img","onClick",_beneficiaryButtonHandler);
				
				
				
				m.connect("mrkt_price_fi_sell", "onClick",function(){
					if(dj.byId("mrkt_price_fi_sell").get("checked")){
						
						d.style("other_price_sell_row","display","none");
					}
				});
					
				m.connect("other_prices_fi_sell", "onClick",function(){
					if(dj.byId("other_prices_fi_sell").get("checked")){
						
						d.style("other_price_sell_row","display","block");
					}
				});

//				Other Price Fields End
				
				//for derivative sub menus
				m.connect("type_sub_se", "onChange", function(){
					
					var subType = dj.byId("type_sub_se").get("value");					
					var spotSection = d.byId("se_spot_section");
					var swapSection = d.byId("se_derivative_swap_section");
					var fwdSection = d.byId("se_derivate_fwd_section");
					var delSection = d.byId("fx_derivative_del_opt_section");
					var subTypeFade = d.byId("se_sub_type");
					var fixedTBillAuction = d.byId("treasury_bills_fi");				
					var subFiTypeDiv = d.byId("se_sub_type_fi");
					var fixedTBondAuction = d.byId("treasury_bonds_fi");
					var fixedTBillSecondary = d.byId("treasury_bills_secondary_fi");
					var fixedTBondSecondary = d.byId("treasury_bonds_secondary_fi");
					var fixedEuroBuying = d.byId("treasury_euro_bonds_buying_fi");
					var fixedEuroSelling = d.byId("treasury_euro_bonds_selling_fi");
					
					
					if(subType === '01'){
						
						dj.byId("sub_product_code").set("value","SSWAP");
						m.animate("fadeOut",  spotSection);
						m.animate("fadeIn",  swapSection);
						m.animate("fadeOut",  fwdSection);
						m.animate("fadeOut",  delSection);
						m.animate("fadeIn",  subTypeFade);
						m.animate("fadeOut", fixedTBillAuction);						
						m.animate("fadeOut", fixedTBillSecondary);
						m.animate("fadeOut", fixedTBondAuction);
						m.animate("fadeOut", fixedTBondSecondary);
						m.animate("fadeOut", fixedEuroBuying);
						m.animate("fadeOut", fixedEuroSelling);
						
						_deriFwdFieldValidation(false);
						_spotFieldValidation(false);
						_deriDelOptFieldValidation(false);
						_deriSwapFieldValidation(true);
						_fiEuroBondBuying(false);
						_fiEuroBondSelling(false);
						_fiTBillAuction(false);
						_fiTBondAuction(false);
						_fiTBondSecondary(false);
						_fiTbillSecondary(false);
						_shareSubscribtion(false);
					}
					else if(subType === '02')
						{		
					
							dj.byId("sub_product_code").set("value","SFWD");
							m.animate("fadeOut",  spotSection);
							m.animate("fadeOut",  swapSection);
							m.animate("fadeIn",  fwdSection);
							m.animate("fadeOut",  delSection);
							m.animate("fadeIn",  subTypeFade);
							m.animate("fadeOut", fixedTBillAuction);
							m.animate("fadeOut", fixedTBillSecondary);
							m.animate("fadeOut", fixedTBondAuction);
							m.animate("fadeOut", fixedTBondSecondary);
							m.animate("fadeOut", fixedEuroBuying);
							m.animate("fadeOut", fixedEuroSelling);
							_deriFwdFieldValidation(true);
							_spotFieldValidation(false);
							_deriDelOptFieldValidation(false);
							_deriSwapFieldValidation(false);
							_fiEuroBondBuying(false);
							_fiEuroBondSelling(false);
							_fiTBillAuction(false);
							_fiTBondAuction(false);
							_fiTBondSecondary(false);
							_fiTbillSecondary(false);
							_shareSubscribtion(false);
						}
					else if (subType === '03')
						{
							
						dj.byId("sub_product_code").set("value","DEL");
						m.animate("fadeOut",  spotSection);
						m.animate("fadeOut",  swapSection);
						m.animate("fadeOut",  fwdSection);
						m.animate("fadeIn",  delSection);
						m.animate("fadeIn",  subTypeFade);
						m.animate("fadeOut", fixedTBillAuction);
						m.animate("fadeOut", fixedTBillSecondary);
						m.animate("fadeOut", fixedTBondAuction);
						m.animate("fadeOut", fixedTBondSecondary);
						m.animate("fadeOut", fixedEuroBuying);
						m.animate("fadeOut", fixedEuroSelling);
						_deriFwdFieldValidation(false);
						_spotFieldValidation(false);
						_deriDelOptFieldValidation(true);
						_deriSwapFieldValidation(false);
						_fiEuroBondBuying(false);
						_fiEuroBondSelling(false);
						_fiTBillAuction(false);
						_fiTBondAuction(false);
						_fiTBondSecondary(false);
						_fiTbillSecondary(false);
						_shareSubscribtion(false);
						}	
				});
				
				//For Fixed Income Menus
				m.connect("type_sub_se_fi", "onChange", function(){
					var secureEmailType = dj.byId("type_se").get("value");
					var subFiType = dj.byId("type_sub_se_fi").get("value");
					var spotSection = d.byId("se_spot_section");
					var swapSection = d.byId("se_derivative_swap_section");
					var fwdSection = d.byId("se_derivate_fwd_section");
					var delSection = d.byId("fx_derivative_del_opt_section");
					var subTypeFade = d.byId("se_sub_type");										
					var fixedTBillAuction = d.byId("treasury_bills_fi");					
					var fixedTBondAuction = d.byId("treasury_bonds_fi");
					var fixedTBillSecondary = d.byId("treasury_bills_secondary_fi");
					var fixedTBondSecondary = d.byId("treasury_bonds_secondary_fi");
					var fixedEuroBuying = d.byId("treasury_euro_bonds_buying_fi");
					var fixedEuroSelling = d.byId("treasury_euro_bonds_selling_fi");
					
					
					var subFiTypeDiv = dj.byId("se_sub_type_fi");
					
					if(secureEmailType === '03' && subFiType === '01'){
						m.animate("fadeIn", fixedTBillAuction);
						dj.byId("sub_product_code").set("value","TBIA");
						_fiTBillAuction(true);
						
					}else{
						m.animate("fadeOut", fixedTBillAuction);
						_fiTBillAuction(false);
					}
					
					if(secureEmailType === '03' && subFiType === '02'){
						dj.byId("sub_product_code").set("value","TBOA");
						m.animate("fadeIn", fixedTBondAuction);
						_fiTBondAuction(true);
					}else{
						m.animate("fadeOut", fixedTBondAuction);
						_fiTBondAuction(false);
					}
					
					if(secureEmailType === '03' && subFiType === '03'){
						dj.byId("sub_product_code").set("value","TBSI");
						m.animate("fadeIn", fixedTBillSecondary);
						_fiTbillSecondary(true);
					}else{
						m.animate("fadeOut", fixedTBillSecondary);
						_fiTbillSecondary(false);
					}
					
					if(secureEmailType === '03' && subFiType === '04'){
						dj.byId("sub_product_code").set("value","TBSO");
						m.animate("fadeIn", fixedTBondSecondary);
						_fiTBondSecondary(true);
					}else{
						m.animate("fadeOut", fixedTBondSecondary);
						_fiTBondSecondary(false);
					}
					
					if(secureEmailType === '03' && subFiType === '05'){
						dj.byId("sub_product_code").set("value","EBBO");
						m.animate("fadeIn", fixedEuroBuying);
						_fiEuroBondBuying(true);
						d.style("other_price_row","display","none");
					}else{
						m.animate("fadeOut", fixedEuroBuying);
						_fiEuroBondBuying(false);
					}
					
					if(secureEmailType === '03' && subFiType === '06'){
						dj.byId("sub_product_code").set("value","EBSO");
						m.animate("fadeIn", fixedEuroSelling);
						
						_fiEuroBondSelling(true);												
					}else{
						m.animate("fadeOut", fixedEuroSelling);
						_fiEuroBondSelling(false);
					}
					
					
				});

			},
			
			onFormLoad : function() {
				
				var spotSection = d.byId("se_spot_section");
				var swapSection = d.byId("se_derivative_swap_section");
				var fwdSection = d.byId("se_derivate_fwd_section");
				var delSection = d.byId("fx_derivative_del_opt_section");
				var subTypeFade = d.byId("se_sub_type");
				var subTypeFixed = d.byId("se_sub_type_fi");
				var fixedTBillAuction = d.byId("treasury_bills_fi");
				var fixedTBondAuction = d.byId("treasury_bonds_fi");
				var fixedTBillSecondary = d.byId("treasury_bills_secondary_fi");
				var fixedTBondSecondary = d.byId("treasury_bonds_secondary_fi");
				var fixedEuroBuying = d.byId("treasury_euro_bonds_buying_fi");
				var fixedEuroSelling = d.byId("treasury_euro_bonds_selling_fi");
				var shareSubscibtion = d.byId("se_share_subs");
				var subFiTypeDiv = dj.byId("se_sub_type_fi");
				var subFiTypeOption = dj.byId("type_sub_se_fi");
				var fileuploadse = dj.byId("fileuploadse");
				
				
				if(dj.byId("face_value_treasury_bills_cur_code")){
						dj.byId("face_value_treasury_bills_cur_code").set("value","EGP");
						dj.byId("face_value_treasury_bills_cur_code").set("readOnly", true);
				}
				
				if(dj.byId("_cur_code")){
						dj.byId("_cur_code").set("value","EGP");
				}
				
				if(dj.byId("face_value_mkt_req_secondary_bills_cur_code")){
						dj.byId("face_value_mkt_req_secondary_bills_cur_code").set("value","EGP");
				}
				
				if(dj.byId("face_value_secondary_bond_cur_code")){
						dj.byId("face_value_secondary_bond_cur_code").set("value","EGP");
				}
				
				if(dj.byId("max_cost_euro_buy_cur_code")){
						dj.byId("max_cost_euro_buy_cur_code").set("value","USD");
				}
				
				if(dj.byId("max_cost_euro_sell_cur_code")){
						dj.byId("max_cost_euro_sell_cur_code").set("value","USD");
				}
				
				//d.style("put_ccy_currr_amt","display","none")
				if(dj.byId("del_opt_credit_account_act_name")){
						d.style("del_opt_credit_account_act_name_row","display","none");
				}
				
				
				if(dj.byId("del_opt_debit_account_act_name")){
					d.style("del_opt_debit_account_act_name_row","display","none");
				}
				
				
				if(dj.byId("other_price_sell_row")){
					d.style("other_price_sell_row","display","none"); //Euro Sell Other Price Field 
				}
				
				
				if(dj.byId("other_price_row")){
					d.style("other_price_row","display","none"); //Euro Buy Other Price Field
				}												
				
				_deriFwdFieldValidation(false);
				_spotFieldValidation(false);
				_deriDelOptFieldValidation(false);
				_deriSwapFieldValidation(false);
				_fiEuroBondBuying(false);
				_fiEuroBondSelling(false);
				_fiTBillAuction(false);
				_fiTBondAuction(false);
				_fiTBondSecondary(false);
				_fiTbillSecondary(false);	
				_shareSubscribtion(false);
			
				

				 	var secureEmailType = dj.byId("type_se").get("value");
					var derivateType = dj.byId("type_sub_se").get("value");
					var fixedIncomeType = dj.byId("type_sub_se_fi").get("value");
				 	if(secureEmailType == ""){
				 		m.animate("fadeOut",  spotSection);
				 		m.animate("fadeOut",  swapSection);
				 		m.animate("fadeOut",  fwdSection);
				 		m.animate("fadeOut",  delSection);
				 		m.animate("fadeOut",  subTypeFade);
						m.animate("fadeOut",  subTypeFixed);
						m.animate("fadeOut", fixedTBillAuction);					
						m.animate("fadeOut", fixedTBillSecondary);
						m.animate("fadeOut", fixedTBondAuction);
						m.animate("fadeOut", fixedTBondSecondary);
						m.animate("fadeOut", fixedEuroBuying);
						m.animate("fadeOut", fixedEuroSelling);						
						m.animate("fadeOut", shareSubscibtion);
						m.animate("fadeOut",fileuploadse);
						
				 	}
				 	else if(secureEmailType === '01')
						{
							m.animate("fadeIn",  spotSection);
					 		m.animate("fadeOut",  swapSection);
					 		m.animate("fadeOut",  fwdSection);
					 		m.animate("fadeOut",  delSection);
					 		m.animate("fadeOut",  subTypeFade);
							m.animate("fadeOut", fixedTBillAuction);
							m.animate("fadeOut", fixedTBillSecondary);
							m.animate("fadeOut", fixedTBondAuction);
							m.animate("fadeOut", fixedTBondSecondary);
							m.animate("fadeOut", fixedEuroBuying);
							m.animate("fadeOut", fixedEuroSelling);						
							m.animate("fadeOut", subFiTypeDiv);
							m.animate("fadeOut",shareSubscibtion);
							m.animate("fadeOut",  subTypeFixed);
							m.animate("fadeIn",fileuploadse);
							_spotFieldValidation(true);
							
						}
					else if (secureEmailType === '02')
						{

						m.animate("fadeOut",  spotSection);				 		
				 		m.animate("fadeIn",  subTypeFade);
						m.animate("fadeOut", fixedTBillAuction);
						m.animate("fadeOut", fixedTBillSecondary);
						m.animate("fadeOut", fixedTBondAuction);
						m.animate("fadeOut", fixedTBondSecondary);
						m.animate("fadeOut", fixedEuroBuying);
						m.animate("fadeOut", fixedEuroSelling);												
						m.animate("fadeOut",shareSubscibtion);
						m.animate("fadeOut",  subTypeFixed);
						m.animate("fadeIn",fileuploadse);
						manageOnFormLoad(secureEmailType,derivateType);
						
						}
					else if(secureEmailType === '03'){
						m.animate("fadeOut",  spotSection);
				 		m.animate("fadeOut",  swapSection);
				 		m.animate("fadeOut",  fwdSection);
				 		m.animate("fadeOut",  delSection);
				 		m.animate("fadeOut",  subTypeFade);
						m.animate("fadeOut",shareSubscibtion);
						m.animate("fadeIn",  subTypeFixed);																		
						m.animate("fadeIn",fileuploadse);
						manageOnFormLoad(secureEmailType,fixedIncomeType);
						
					}
					else if(secureEmailType === '04'){
						m.animate("fadeOut",  spotSection);
				 		m.animate("fadeOut",  swapSection);
				 		m.animate("fadeOut",  fwdSection);
				 		m.animate("fadeOut",  delSection);
				 		m.animate("fadeOut",  subTypeFade);
						m.animate("fadeOut",  subTypeFixed);												
						m.animate("fadeOut", fixedTBillAuction);
						m.animate("fadeOut", fixedTBillSecondary);
						m.animate("fadeOut", fixedTBondAuction);
						m.animate("fadeOut", fixedTBondSecondary);
						m.animate("fadeOut", fixedEuroBuying);
						m.animate("fadeOut", fixedEuroSelling);						
						m.animate("fadeOut",shareSubscibtion);
						m.animate("fadeOut",  subTypeFixed);
						m.animate("fadeIn",fileuploadse);
						_shareSubscribtion(true);
						
					}
				 	
				 	var del_option_opt = dj.byId("del_opt_option").get("value");
					if(del_option_opt === "BOUGHT")
						{
						
							d.style("del_opt_credit_account_act_name_row","display","none");
							d.style("del_opt_debit_account_act_name_row","display","block");
							m.toggleRequired("del_opt_credit_account_act_name", false);
							m.toggleRequired("del_opt_debit_account_act_name", true);
						}
					else if(del_option_opt === "SOLD")
						{
								d.style("del_opt_credit_account_act_name_row","display","block");
								d.style("del_opt_debit_account_act_name_row","display","none");
								m.toggleRequired("del_opt_debit_account_act_name", false);
								m.toggleRequired("del_opt_credit_account_act_name", true);
						}
				
			}
	});
})(dojo, dijit, misys);//Including the client specific implementation
