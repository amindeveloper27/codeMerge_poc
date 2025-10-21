dojo.provide('misys.client.binding.cash.create_ft_int_client');
(function(/*Dojo*/d, /*Dijit*/dj, /*Misys*/m) {
'use strict'; // ECMA5 Strict Mode

	var fxMsgType = d.byId("fx-message-type");
	var hasCustomerBankValue = false;
	var formLoading = true;
	var validationFailedOrDraftMode = false;
	var styeConst = "<style='width:800px;height:1000px;overflow:auto;'>";
	var spanConst = "<b><span class='legend'>";
	var spanConstEnd = "</span></b>";
	var fxSection = "fx-section";
	
	function setValueDate(){
		var currentDate = new Date();		
		currentDate.setHours(0,0,0,0);
		var currentDayNo = currentDate.getUTCDay();
		
		var currentMonth = currentDate.getUTCMonth(); //months from 1-12
		var currentDay = currentDate.getUTCDate();
		var currentYear = currentDate.getUTCFullYear();
		var issueDate = dj.byId("iss_date");
		if(issueDate)
		{
			if(dj.byId("iss_date").get("value") != null){
				var idate = dj.byId("iss_date").get("value");
				issueDate.set("value",idate);
			}else{
				issueDate.set("value",currentDate);
			}
		}
	}
	
	function _validatePaymentDetails() {
		var response = true;
		var charReg = /^[a-zA-Z0-9 \n]*$/;
		var inputVal;
		var text;
		if (dj.byId("payment_details_ft")) {
			text = dj.byId("payment_details_ft");
			inputVal = text.get("value").replace(/(\r\n|\n|\r)/gm, "");
		}
	
		if (!charReg.test(inputVal)) {
			var displayMessage = "";
			text.set("state", "Error");
			displayMessage = m.getLocalization("paymentDetailsinvalidCharError");
			dj.hideTooltip(text.domNode);
			dj.showTooltip(displayMessage, text.domNode, 0);
			response = false;
	
		}
		return response;
	}
	
	function _validateFXRateNumeric(){
		var response =  true;
		var text = "";
		var inputVal = "";
		if (dj.byId("fx_rate_custom")) {
			text = dj.byId("fx_rate_custom");
			inputVal = text.get("value");
			if(inputVal !== ""){
				console.log(isNumber(inputVal));
				if(!isNumber(inputVal)){
					var displayMessage = "";
					text.set("state", "Error");
					displayMessage = m.getLocalization("InvalidMFTYPE");
					dj.hideTooltip(text.domNode);
					dj.showTooltip(displayMessage, text.domNode, 0);
					response =  false;
				}
			}
			
			
		}
		return response;
	}
	
	function isNumber(n) {
		  return !isNaN(parseFloat(n)) && isFinite(n);
	}

	/**
	 * Open a popup to select a Master Beneficiary
	 */
	function _beneficiaryButtonHandler()
	{
		var applicantActNo = dj.byId('applicant_act_no').get('value');
		if (applicantActNo === "")
		{
			m.dialog.show("ERROR", m.getLocalization("selectDebitFirst"));
			return;
		}
		var subProdCode = dijit.byId('sub_product_code').get('value');
		var proSubProdCode = "FT:"+subProdCode;
		m.showSearchUserAccountsDialog("useraccount", "['beneficiary_name', 'beneficiary_account', 'beneficiary_account_id'," +
				"'beneficiary_act_cur_code', 'beneficiary_id','beneficiary_act_pab','beneficiary_act_product_types','','','','','beneficiary_account_nickname']",
				'applicant_act_no', 'entity', 'credit', proSubProdCode, 'width:750px;height:400px;',
				m.getLocalization("ListOfAccountsTitleMessage"),'','','','','','','');
	}
	
	function _changeBeneficiaryNotification()
	{
		var sendNotifyChecked = dj.byId("notify_beneficiary").get("checked");
		var choice1 = dj.byId("notify_beneficiary_choice_1");
		var choice2 = dj.byId("notify_beneficiary_choice_2");
		var notifyEmail = dj.byId("notify_beneficiary_email");
		choice1.set("disabled", !sendNotifyChecked);
		choice2.set("disabled", !sendNotifyChecked);
		notifyEmail.set("disabled",!sendNotifyChecked);
		choice1.set("checked", false);
		choice2.set("checked", false);
		notifyEmail.set("value","");
		var notifyEmailDOM = d.byId("notify_beneficiary_email_node");
		var notifyRadio2DOM = d.byId("label_notify_beneficiary_choice_2");		
		d.place(notifyEmailDOM, notifyRadio2DOM, "after");
		m.toggleRequired("notify_beneficiary_email", sendNotifyChecked);
		m.toggleRequired("notify_beneficiary_choice_1", sendNotifyChecked);
		m.toggleRequired("notify_beneficiary_choice_2", sendNotifyChecked);
	}
	function _changeBeneficiaryNotificationEmail()
	{
		var sendAlternativeChecked = dj.byId("notify_beneficiary_choice_2").get("checked") && !dj.byId("notify_beneficiary_choice_2").get("disabled");
		var notifyEmail = dj.byId("notify_beneficiary_email");
		var notifyRadio2 = dj.byId("notify_beneficiary_choice_2");
		var notifyEmailDOM = d.byId("notify_beneficiary_email_node");
		var notifyRadio1DOM = d.byId("label_notify_beneficiary_choice_1");
		var notifyRadio2DOM = d.byId("label_notify_beneficiary_choice_2");		
		var email = dj.byId("bene_email_1").get("value");
		if (!email)
		{
			email = dj.byId("bene_email_2").get("value");
		}
		if (sendAlternativeChecked)
		{
			d.place(notifyEmailDOM, notifyRadio2DOM, "after");
		}
		else
		{
			if (!email)
			{
				m.dialog.show("ERROR", m.getLocalization("noBeneficiaryEmail"));
				notifyRadio2.set("checked", true);
			}
			else
			{
				d.place(notifyEmailDOM, notifyRadio1DOM, "after");
			}
		}
		if (email && !sendAlternativeChecked)
		{
			notifyEmail.set("value", email);
			notifyEmail.set("readOnly", true);
		}
		else
		{
			notifyEmail.set("value", "");
			notifyEmail.set("readOnly", false);
		}
	}
	/*
	 Clear certain fields on change of entity
	 */
	function _onEntityChange()
	{
		dojo.forEach(["applicant_act_name","applicant_act_nickname","beneficiary_act_nickname", "beneficiary_name", "ft_cur_code", "beneficiary_act_cur_code", "ft_amt", "beneficiary_account"], function(currentField) {
			if (dj.byId(currentField)) 
			{
				dj.byId(currentField).set("value", "");
			}
		});
		// clear fx section
		if(d.byId(fxSection) && (d.style(d.byId(fxSection),"display") !== "none"))
		{
			m.animate("wipeOut", d.byId(fxSection));
		}	
	}
	
	function _accountSelectionHandler()
	{
		var applicantActNo = dj.byId("applicant_act_no").get("value");
		var beneficiaryActNo = dj.byId("beneficiary_account").get("value");
		if (applicantActNo!=="" && beneficiaryActNo!=="" && applicantActNo === beneficiaryActNo)
		{
			m.dialog.show("ERROR", m.getLocalization("sameBeneficiaryApplicantError"));
			dj.byId("applicant_act_no").set("value", "");
			dj.byId("applicant_act_name").set("value", "");
			dj.byId("beneficiary_name").set("value", "");
			dj.byId("beneficiary_account").set("value", "");
			return;
		} else {
			_actionOnAmtCurrencyField();
		}
        dojo.forEach(["beneficiary_name","ft_amt","beneficiary_act_cur_code"], function(currentField) {
            if (dj.byId(currentField)) 
                    {
                            dj.byId(currentField).set("value", "");
                    }
            });
	}
	function _getFeeforGPP(){	
		var accountNo = dj.byId("applicant_act_no") ? dj.byId("applicant_act_no").get("value") : "";	
		var accountCur = dj.byId("applicant_act_cur_code") ? dj.byId("applicant_act_cur_code").get("value") : "";	
		var amt = dj.byId("ft_amt") ? dj.byId("ft_amt").get("value") : "";	
		var cur = dj.byId("ft_cur_code") ? dj.byId("ft_cur_code").get("value") : "";	
		var iss_date = dj.byId("iss_date") ? dj.byId("iss_date").get("value") : "";	
		if(iss_date){	
			iss_date = iss_date.toISOString();	
		}	
		var product_code = dj.byId("productcode") ? dj.byId("productcode").get("value") : "";	
		var sub_prod_code = dj.byId("sub_product_code") ? dj.byId("sub_product_code").get("value") : "";	
		var bankAbbvName = dj.byId("issuing_bank_abbv_name") ? dj.byId("issuing_bank_abbv_name").get("value") : "";	
		var companyId = dj.byId("company_id") ? dj.byId("company_id").get("value") : "";	
		var paymentType;	
		var onlineResponse = "";	
		if(dj.byId("sub_product_code") && dj.byId("sub_product_code").get("value") === 'INT')	
		{	
			paymentType ="BOOK";	
		}	
		else if(dj.byId("sub_product_code") && dj.byId("sub_product_code").get("value") === 'MT101')	
		{	
			paymentType ="SWIFT";	
		}	
		var charge_bearer = "SLEV";	
		var bicCode = dj.byId("issuing_bank_iso_code") ? dj.byId("issuing_bank_iso_code").get("value") : "";	
			m.xhrPost({	
				url : m.getServletURL("/screen/AjaxScreen/action/GetFeeAPIAction"),	
				handleAs : "json",	
				sync : true,	
				content : {	
					accountIdentification : accountNo,	
					accountCurrency : accountCur,	
					bic:bicCode,	
					amount:amt,	
					currency:cur,	
					valueDate:iss_date,	
					clearingScheme:paymentType,	
					ChargeBearer:charge_bearer,	
					productcode:product_code,	
					sub_product_code:sub_prod_code,	
					bank_abbv_name:bankAbbvName,	
					company_id:companyId	
				},	
				load : function(response, args)	
				{	
					if(response.getFeeFlag === true && response.statusCode === "200")	
					{	
						dj.byId("payment_fee_amt").set("value", response.totalFeeAmount);	
						dj.byId("payment_fee_cur_code").set("value", response.debitAccountCurrency);	
						dj.byId("payment_fee_debit_amt").set("value", response.debitFeeAmount);	
						dj.byId("payment_tax_debit_fees").set("value", response.taxOnDebitFees);	
						dj.byId("payment_tax_debit_fees_tax").set("value", response.taxOnTaxOnDebitFees);	
						dj.byId("payment_fee_agent_amt").set("value", response.agentFees);	
						onlineResponse = response;	
					}	
					else	
					{	
						if(dj.byId("payment_fee_amt") && dj.byId("payment_fee_cur_code") && dj.byId("payment_fee_amt").get("value") !=="")	
						{	
							dj.byId("payment_fee_amt").set("value", "");	
							dj.byId("payment_fee_cur_code").set("value", "");	
							dj.byId("payment_fee_debit_amt").set("value", "");	
							dj.byId("payment_tax_debit_fees").set("value", "");	
							dj.byId("payment_tax_debit_fees_tax").set("value", "");	
							dj.byId("payment_fee_agent_amt").set("value", "");	
						}	
						onlineResponse = response;	
					}	
				},	
				error : function(response, args){	
					console.error("[misys.grid._base] GetProductConfirmPopUp error", response);	
				}	
			});	
			return onlineResponse;	
	}
	
	
	function _getFXRate()
	{
		
		var toCurrencyValue = dj.byId("ft_cur_code");
		var fromCurrencyValue = dj.byId("applicant_act_cur_code");
		
		if(toCurrencyValue){
			toCurrencyValue = toCurrencyValue.get("value");
		}else{
			toCurrencyValue = dj.byId("beneficiary_act_cur_code").get("value");
		}
		
		if(fromCurrencyValue){
			fromCurrencyValue = fromCurrencyValue.get("value");
		}else{
			fromCurrencyValue = "";
		}
		
		m.xhrPost({
			url 		: misys.getServletURL("/screen/AjaxScreen/action/GetFXRate"),
			handleAs 	: "json",
			sync 		: true,
			content 	: 
			{ fromCurrency : fromCurrencyValue,
			  toCurrency : toCurrencyValue
			  },
			load : function(response, args)
			{											
				
				var fxRate = response.rate;
				var fxrateField = dj.byId("fx_rate_custom");
				fxrateField.set("value",fxRate);
				
			},
			error : function(response, args) 
			{			
				console.debug("[] ");
				console.error(response);
			}
		});
	}
	
	function _checkForAttachments() {

	    //  summary:
	    //        Check which attachments have been added or deleted.
	    //  tags:
	    //        private
		
		console.debug('[FormEvents] Checking for lost attachments');
		var fileParameter = dijit.byId('file_upload_require').get("value");
		var attIdsField = dj.byId('attIds');
		var numOfFiles = false;
		var count = 0;
		if(attIdsField)
		{
				var grids = [dj.byId('attachment-file'), dj.byId('attachment-fileOTHER')];
				d.forEach(grids, function(gridContainer){
					if(gridContainer &&  gridContainer.grid) {
						var arr = gridContainer.grid.store._arrayOfAllItems;
						d.forEach(arr, function(attachment, i){
							if(attachment !== null) {
								numOfFiles = true;
								count++;
							}
						});
					}
				});
		}
		
		if(fileParameter === 'Y'){
				if(numOfFiles == false){
					m._config.onSubmitErrorMsg = m.getLocalization("fileuploadcustom");				
				}
				/*
				if(count>1){
					m._config.onSubmitErrorMsg = m.getLocalization("mandatoryMaximumFileUploadTypeError");				
					numOfFiles = false;
				}*/
		}else{
			numOfFiles = true;
		}
		
		
		return numOfFiles;
	}
	
	/**
	 * Customer Bank Field onChange handler
	 */
	function _handleCusomterBankOnChangeFields()
	{	
		var bank_desc_name= null;
		var customer_bank = dj.byId("customer_bank").get("value");
		if(misys && misys._config && misys._config.businessDateForBank && misys._config.businessDateForBank[customer_bank] && misys._config.businessDateForBank[customer_bank][0] && misys._config.businessDateForBank[customer_bank][0].value !== '')
		{
			var date = misys._config.businessDateForBank[customer_bank][0].value;
			var yearServer = date.substring(0,4);
			var monthServer = date.substring(5,7);
			var dateServer = date.substring(8,10);
			date = dateServer + "/" + monthServer + "/" + yearServer;
			var date1 = new Date(yearServer, monthServer - 1, dateServer);
			if(dj.byId("option_for_tnx") && dj.byId("option_for_tnx").get("value") === 'SCRATCH_INT')
			{
				dj.byId("appl_date").set("value", date);
				document.getElementById('appl_date_view_row').childNodes[1].innerHTML = date;
				dj.byId("appl_date_hidden").set("value", date1);
			}
			dj.byId("todays_date").set("value", date1);
		}
		if(!hasCustomerBankValue && !formLoading)
		{
			dj.byId("applicant_act_name").set("value", "");
			dj.byId("applicant_act_no").set("value", "");
			dj.byId("beneficiary_name").set("value", "");
			dj.byId("ft_cur_code").set("value", "");
			dj.byId("ft_amt").set("value", "");
			dj.byId("iss_date").set("value", null);
    		dj.byId("issuing_bank_abbv_name").set("value",customer_bank);
    		bank_desc_name = misys._config.customerBankDetails[customer_bank][0].value;
    		dj.byId("issuing_bank_name").set("value",bank_desc_name);
    		m.setApplicantReference();
		}
		if(!hasCustomerBankValue)
		{
			dj.byId("issuing_bank_abbv_name").set("value",dj.byId("customer_bank").get("value"));
			bank_desc_name = misys._config.customerBankDetails[dj.byId("customer_bank").get("value")][0].value;
    		dj.byId("issuing_bank_name").set("value",bank_desc_name);
		}
		
		hasCustomerBankValue = false;
		if(dj.byId("customer_bank") && dj.byId("customer_bank").get("value") !== "")
		{
			formLoading = false;
			if(dj.byId("issuing_bank_abbv_name").get("value")!== "")
			{
				bank_desc_name = misys._config.customerBankDetails[dj.byId("customer_bank").get("value")][0].value;
	    		dj.byId("issuing_bank_name").set("value",bank_desc_name);
			}
		}
		
		m.initializeFX(dj.byId("sub_product_code").get("value"), dj.byId("issuing_bank_abbv_name").get("value"));
		if(dj.byId('applicant_act_cur_code') && dj.byId('applicant_act_cur_code').get('value') !== '' && dj.byId('ft_cur_code') && dj.byId('ft_cur_code').get('value') !== '' && dj.byId('applicant_act_cur_code').get('value')!== dj.byId('ft_cur_code').get('value') && !isNaN(dj.byId("ft_amt").get("value")))
		{
			m.onloadFXActions();
		}
		else
		{
			m.defaultBindTheFXTypes();
		}
		_handleFXAction();
	}
	
	function _handleFXAction()
	{
		var subProduct = dj.byId("sub_product_code").get("value");			
		if(dj.byId("issuing_bank_abbv_name") && dj.byId("issuing_bank_abbv_name").get("value") !== "" && m._config.fxParamData && m._config.fxParamData[subProduct][dj.byId("issuing_bank_abbv_name").get("value")].isFXEnabled === "Y"){
			//Start FX Actions
			m.connect("ft_cur_code", "onChange", function(){
				m.setCurrency(this, ["ft_amt"]);
				if(dj.byId("ft_cur_code").get("value") !== "" && !isNaN(dj.byId("ft_amt").get("value"))){
					m.fireFXAction();
				}else{
					if(d.byId(fxSection) && (d.style(d.byId(fxSection),"display") !== "none"))
					{
						m.animate("wipeOut", d.byId(fxSection));
					}
					m.defaultBindTheFXTypes();
				}
			});
			m.connect("ft_cur_code", "onChange", function(){
				if(dj.byId("iss_date") && dj.byId("iss_date").get("value") !== "")
				{
					dj.byId("iss_date").validate();
				}
				if(dj.byId("recurring_start_date") && dj.byId("recurring_start_date").get("value") !== "")
				{
					dj.byId("recurring_start_date").validate();
				}
				m.setCurrency(this, ["ft_amt"]);
				if(dj.byId("ft_cur_code").get("value") !== "" && !isNaN(dj.byId("ft_amt").get("value"))){
					m.fireFXAction();
				}else{
					m.defaultBindTheFXTypes();
				}
			});
			m.connect("ft_amt", "onBlur", function(){
				m.setTnxAmt(this.get("value"));
				var ftCurrency="";
				if(dj.byId("ft_cur_code")){
					ftCurrency = dj.byId("ft_cur_code").get("value");					
				}
				if(!isNaN(dj.byId("ft_amt").get("value")) && ftCurrency !== ""){
					m.fireFXAction();
				}else{
					m.defaultBindTheFXTypes();
				}
			});
		}
		else
		{
			if(d.byId(fxSection))
			{
				d.style(fxSection,"display","none");
			}
		}
		if(dijit.byId("ft_cur_code") && dijit.byId("ft_amt"))
		{
			misys.setCurrency(dijit.byId("ft_cur_code"), ["ft_amt"]);
		}
	}
	function _compareApplicantAndBenificiaryCurrency()
	{
		var applicant_act_cur_code = dj.byId('applicant_act_cur_code').get('value');
		var beneficiary_act_cur_code = dj.byId('beneficiary_act_cur_code').get('value');
		if (applicant_act_cur_code !== "" && beneficiary_act_cur_code !== "" && applicant_act_cur_code !== beneficiary_act_cur_code)
			{
				m.dialog.show("ERROR",m.getLocalization("crossCurrency"));
				dj.byId('beneficiary_name').set('value','');
				dj.byId('beneficiary_account').set('value','');
				dj.byId('beneficiary_act_cur_code').set('value','');
				dj.byId("ft_cur_code").set("value",'');
				return;
			}
	}
	
	function _actionOnAmtCurrencyField()
	{
		var curTypes =  "";
		var fromCurCode, toCurCode;
		if(dj.byId("applicant_act_cur_code") && dj.byId("applicant_act_cur_code").get("value") !== '')
		{
			fromCurCode = dj.byId("applicant_act_cur_code").get("value");
		}
		if(dj.byId("beneficiary_act_cur_code") && dj.byId("beneficiary_act_cur_code").get("value"))
		{
			toCurCode = dj.byId("beneficiary_act_cur_code").get("value");
		}
		if(fromCurCode && toCurCode)
		{
			if(dj.byId('ft_cur_code')){
				curTypes = dj.byId('ft_cur_code');
				curTypes.store = null;
				var jsonData = {"identifier" :"id", "items" : []};
				var  productStore = new dojo.data.ItemFileWriteStore( {data : jsonData });
				if(fromCurCode !== toCurCode)
				{
					productStore.newItem( {"id" :  fromCurCode, "name" : fromCurCode});
					 productStore.newItem( {"id" :  toCurCode, "name" : toCurCode});
					 curTypes.store = productStore;
				}else{
					productStore.newItem( {"id" :  toCurCode, "name" : toCurCode});
					 curTypes.store = productStore;
				}
				 dj.byId("ft_cur_code").set("displayedValue", toCurCode);
			}
		}
	}
	
d.mixin(m, {
	
	bind : function()
	{
		// binding for tolerance
		m.setValidation("iss_date", m.validateTransferDateCustomer);
		m.connect("applicant_act_name", "onChange", m.checkNickNameDiv);
		m.connect("beneficiary_name", "onChange", function(){
			if(misys._config.nickname==="true"){
				if(dj.byId("beneficiary_act_nickname") && dj.byId("beneficiary_act_nickname").get("value")!=="" && 
						d.byId("beneficiary_name_nickname_row") && d.byId("ben_nickname")){
					d.style("ben_label", "display", "inline-block");
					d.byId("ben_nickname").innerHTML = dj.byId("beneficiary_act_nickname").get("value");
					d.byId("ben_nickname").value = dj.byId("beneficiary_act_nickname").get("value");
					d.style("ben_nickname", "display", "inline");
					m.animate("fadeIn", d.byId("beneficiary_name_nickname_row"));
				}else{
					if(d.byId("ben_nickname")){
						d.style("ben_nickname", "display", "none");
					}
				}
			}
		});
		// clear the date array to make ajax call for BusinessDate to get holidays and cutoff details
		m.connect("iss_date","onClick", function(){
			m.clearDateCache();
			if(misys._config.isMultiBank){
				var customer_bank;
				if(dijit.byId("customer_bank"))
				{
					customer_bank = dijit.byId("customer_bank").get("value");
				}
				if(customer_bank !== "" && misys && misys._config && misys._config.businessDateForBank && 
						misys._config.businessDateForBank[customer_bank][0] && misys._config.businessDateForBank[customer_bank][0].value !== "")
				{
					var yearServer = parseInt(misys._config.businessDateForBank[customer_bank][0].value.substring(0,4), 10);
					var monthServer = parseInt(misys._config.businessDateForBank[customer_bank][0].value.substring(5,7), 10);
					var dateServer = parseInt(misys._config.businessDateForBank[customer_bank][0].value.substring(8,10), 10);
					this.dropDown.currentFocus = new  Date(yearServer, monthServer - 1, dateServer);
				}
			}
		});
		m.setValidation("template_id", m.validateTemplateId);
		m.connect("applicant_act_no", "onChange", _accountSelectionHandler);
		m.connect("customer_bank", "onChange", function(){
			m.handleMultiBankRecurring(validationFailedOrDraftMode);
			//this is to handle an onchange event which was getting triggered while onformload
			validationFailedOrDraftMode = false;
		});
		if(dj.byId("bulk_ref_id") && dj.byId("bulk_ref_id").get("value") !== "" && dj.byId("issuing_bank_abbv_name") && 
				dj.byId("issuing_bank_abbv_name").get('value') !== "")
		{
			m.initializeFX(dj.byId("sub_product_code").get("value"), dj.byId("issuing_bank_abbv_name").get("value"));
			if(dj.byId('applicant_act_cur_code') && dj.byId('applicant_act_cur_code').get('value') !== '' && dj.byId('ft_cur_code') && 
					dj.byId('ft_cur_code').get('value') !== '' && dj.byId('applicant_act_cur_code').get('value')!== dj.byId('ft_cur_code').get('value') && 
					!isNaN(dj.byId("ft_amt").get("value")))
			{
				m.onloadFXActions();
			}
			else
			{
				m.defaultBindTheFXTypes();
			}
			_handleFXAction();
		}
		else
		{
			m.connect("customer_bank", "onChange", _handleCusomterBankOnChangeFields);
		}
		m.connect("entity", "onClick", m.validateRequiredField);
		m.connect("applicant_act_name", "onClick", m.validateRequiredField);
		m.connect("beneficiary_name", "onClick", m.validateRequiredField);
		m.connect("beneficiary_name", "onChange", function(){
			if(dj.byId("ft_cur_code") && !dj.byId("ft_cur_code").get("readOnly"))
			{
				_actionOnAmtCurrencyField();
			}
		});
		m.connect("beneficiary_act_cur_code", "onChange", function() {	
			if(dj.byId("ft_cur_code") && !dj.byId("ft_cur_code").get("readOnly"))
			{
				dj.byId("ft_cur_code").set("value",dj.byId("beneficiary_act_cur_code").get("value"));	
				dj.byId("ft_amt").set("value","");
				_actionOnAmtCurrencyField();
			}
		});
		//m.connect("beneficiary_name", "onChange", m.validateMandatoryRemarks);
		dj.byId("sub_product_code").set("value", "INT");
		//Bind all recurring payment details fields
		m.bindRecurringFields();
		m.connect("ft_cur_code", "onChange", function() {
			m.setCurrency(this, ["ft_amt"]);
			// m.validateMandatoryRemarks();
		});
		m.setValidation("beneficiary_act_cur_code", m.validateCurrency);
		m.connect("entity", "onChange", function() {
			_onEntityChange();
			formLoading = true;
			dj.byId("applicant_act_name").set("value", "");
			dj.byId("ft_cur_code").set("value", "");
			dj.byId("ft_amt").set("value", "");
//			dj.byId("iss_date").set("value", null);
			if(misys._config.isMultiBank && dj.byId("customer_bank")){
				dj.byId("customer_bank").set('disabled', false);
				dj.byId("customer_bank").set("value", "");
				m.populateCustomerBanks();
			}
			if(!misys._config.isMultiBank) {
				m.setApplicantReference();
			}
		});
		m.connect("beneficiary_name", "onChange", function() {
			var check_currency = dj.byId('currency_res').get('value');
			if(check_currency==="true" )
    		{
				_compareApplicantAndBenificiaryCurrency();
    		}
		});	
		m.connect("beneficiary_img", "onClick", _beneficiaryButtonHandler);
		m.connect("notify_beneficiary", "onClick", _changeBeneficiaryNotification);
		m.connect("notify_beneficiary_choice_1", "onClick", _changeBeneficiaryNotificationEmail);
		m.connect("notify_beneficiary_choice_2", "onClick", _changeBeneficiaryNotificationEmail);
		m.connect("recurring_flag", "onClick", m.showRecurring);
		m.connect("recurring_flag", "onClick", function(){
			 var gppFeeConfigFlag = dj.byId("gpp_fee_config_flag") ? dj.byId("gpp_fee_config_flag").get("value") : "false";
			 var gppFeeConfigAmtCur = dj.byId("gpp_fee_config_amt_cur_code") ? dj.byId("gpp_fee_config_amt_cur_code").get("value") : "",
			 gppFeeConfigAmtValue = dj.byId("gpp_fee_config_amt_val") ? dj.byId("gpp_fee_config_amt_val").get("value") : "";
				if(dj.byId("response_status")) {
					dj.byId("response_status").set("value", "");
				}
			 if(dj.byId("recurring_flag").get("checked") === true){
           			 if(dj.byId("payment_fee_details")) {
                		dj.byId("payment_fee_details").set("value", "");
           			 }
           		if((gppFeeConfigFlag === "true")) {
            		if(document.getElementById('NO_FEES_FOR_RECCURING_PAYMENT')) {
                		document.getElementById('NO_FEES_FOR_RECCURING_PAYMENT').style.display = "block";
            		}
            		m.hideFeeDetailsForError();
           		}
        
			} else{
					
				if((gppFeeConfigFlag === "true")) {
					
						m.hideAllDisclaimerMessages();
	                    dj.byId("add_fee_details_button").set('disabled', false);
	                    document.getElementById('FEE_DETAILS_CONFIRMATION_DISCLAIMER').style.display = "block";
	                    if(dj.byId("is_view_fees_btn")) {
	    					dj.byId("is_view_fees_btn").set("value","false");
	    				}
					}
				}          
 			});
		m.connect("applicant_act_name", "onChange",function(){
			if(dj.byId("ft_cur_code") && dj.byId("ft_cur_code").get("value") !== "")
			{
				dj.byId("ft_cur_code").set("value","");
				var jsonData = {"identifier" :"id", "items" : []};
				var currencyStore = new dojo.data.ItemFileWriteStore( {data : jsonData });
				dj.byId("ft_cur_code").set('store', currencyStore);
			}
		});
		m.setValidation("notify_beneficiary_email", m.validateEmailAddr);
		var subProduct = dj.byId("sub_product_code").get("value");			
		if(dj.byId("issuing_bank_abbv_name") && dj.byId("issuing_bank_abbv_name").get("value") !== "" && 
				m._config.fxParamData && m._config.fxParamData[subProduct][dj.byId("issuing_bank_abbv_name").get("value")].isFXEnabled === "Y"){
			//Start FX Actions
			m.connect("ft_cur_code", "onChange", function(){
				 m.setTnxCurCode(dj.byId("ft_cur_code").get("value"));
				m.setCurrency(this, ["ft_amt"]);
				if(dj.byId("ft_cur_code").get("value") !== "" && !isNaN(dj.byId("ft_amt").get("value"))){
					m.fireFXAction();
				}else{
					m.defaultBindTheFXTypes();
				}
			});
			m.connect("ft_amt", "onBlur", function(){
				m.setTnxAmt(this.get("value"));
				var ftCurrency="";
				if(dj.byId("ft_cur_code")){
					ftCurrency = dj.byId("ft_cur_code").get("value");					
				}
				if(!isNaN(dj.byId("ft_amt").get("value")) && ftCurrency !== ""){
					m.fireFXAction();
				}else{
					m.defaultBindTheFXTypes();
				}
			});
		}
		else
		{
			if(d.byId(fxSection))
			{
				d.style(fxSection,"display","none");
			}
		}
		if(dijit.byId("ft_cur_code") && dijit.byId("ft_amt"))
		{
			misys.setCurrency(dijit.byId("ft_cur_code"), ["ft_amt"]);
		}
		
		m.connect("ft_amt", "onChange", function(){
			var gppFeeConfigFlag = dj.byId("gpp_fee_config_flag") ? dj.byId("gpp_fee_config_flag").get("value") : "false";
			var gppFeeConfigAmtCur = dj.byId("gpp_fee_config_amt_cur_code") ? dj.byId("gpp_fee_config_amt_cur_code").get("value") : "",
			gppFeeConfigAmtValue = dj.byId("gpp_fee_config_amt_val") ? dj.byId("gpp_fee_config_amt_val").get("value") : "";
			if(gppFeeConfigFlag === "true") {
			if(dj.byId("payment_fee_details")) {
				dj.byId("payment_fee_details").set("value", "");
			}
			if(dj.byId("response_status")) {
				dj.byId("response_status").set("value", "");
			}
			if(dj.byId("is_view_fees_btn")) {
				dj.byId("is_view_fees_btn").set("value","false");
			}
			document.getElementById('ft_fee_details_div').style.display = "none";
			m.hideAllDisclaimerMessages();
			
			if(!(dj.byId("recurring_payment_enabled")) || (dj.byId("recurring_payment_enabled") && dj.byId("recurring_payment_enabled").get("checked") === false)) {
			dj.byId("add_fee_details_button").set('disabled', false);
			document.getElementById('FEE_DETAILS_CONFIRMATION_DISCLAIMER').style.display = "block";
			} else if((dj.byId("recurring_payment_enabled") && dj.byId("recurring_payment_enabled").get("checked") === true)) {
				document.getElementById('NO_FEES_FOR_RECCURING_PAYMENT').style.display = "block";	
			}
			}
		});
		
		m.connect("ft_cur_code", "onChange", function(){
			var gppFeeConfigFlag = dj.byId("gpp_fee_config_flag") ? dj.byId("gpp_fee_config_flag").get("value") : "false";
			var gppFeeConfigAmtCur = dj.byId("gpp_fee_config_amt_cur_code") ? dj.byId("gpp_fee_config_amt_cur_code").get("value") : "",
			gppFeeConfigAmtValue = dj.byId("gpp_fee_config_amt_val") ? dj.byId("gpp_fee_config_amt_val").get("value") : "";
			if(gppFeeConfigFlag === "true") {
			if(dj.byId("payment_fee_details")) {
				dj.byId("payment_fee_details").set("value", "");
			}
			if(dj.byId("response_status")) {
				dj.byId("response_status").set("value", "");
			}
			if(dj.byId("is_view_fees_btn")) {
				dj.byId("is_view_fees_btn").set("value","false");
			}
			document.getElementById('ft_fee_details_div').style.display = "none";
			document.getElementById('fee_agent_details_div').style.display = "none";
		    document.getElementById('grand_total_fee_details').style.display = "none";
			m.hideAllDisclaimerMessages();
			
			if(!(dj.byId("recurring_payment_enabled")) || (dj.byId("recurring_payment_enabled") && dj.byId("recurring_payment_enabled").get("checked") === false)) {
			dj.byId("add_fee_details_button").set('disabled', false);
			document.getElementById('FEE_DETAILS_CONFIRMATION_DISCLAIMER').style.display = "block";
			} else if((dj.byId("recurring_payment_enabled") && dj.byId("recurring_payment_enabled").get("checked") === true)) {
				document.getElementById('NO_FEES_FOR_RECCURING_PAYMENT').style.display = "block";	
			}
			}
		});
	},
	onFormLoad : function(){
		m.setCurrency(dj.byId("ft_cur_code"), ["ft_amt"]);
		m.initForm();
		var modeValue = dijit.byId("mode") ? dijit.byId("mode").get("value") : "";
		if(misys._config.nickname==="true" && dj.byId("applicant_act_nickname") && 
				dj.byId("applicant_act_nickname").get("value")!=="" && d.byId("nickname")){
			m.animate("fadeIn", d.byId("nickname"));
			d.style("nickname","display","inline");
			d.byId("nickname").innerHTML = dj.byId("applicant_act_nickname").get("value");
		}else if(misys._config.nickname==="true" && dj.byId("beneficiary_act_nickname") && 
				dj.byId("beneficiary_act_nickname").get("value")!=="" && d.byId("ben_nickname")){
			m.animate("fadeIn", d.byId("ben_nickname"));
			d.style("ben_nickname","display","inline");
			d.byId("ben_nickname").innerHTML = dj.byId("beneficiary_act_nickname").get("value");
		}else if(misys._config.option_for_app_date!=="SCRATCH"){
			m.animate("fadeOut", d.byId("applicant_act_nickname_row"));
			m.animate("fadeOut", d.byId("beneficiary_name_nickname_row"));
		}
		if(dj.byId("customer_bank") && dj.byId("customer_bank").get("value") !== '' && misys && 
				misys._config && misys._config.businessDateForBank && misys._config.businessDateForBank[dj.byId("customer_bank").get("value")] && 
				misys._config.businessDateForBank[dj.byId("customer_bank").get("value")][0] && 
				misys._config.businessDateForBank[dj.byId("customer_bank").get("value")][0].value !== '')
		{
			var date = misys._config.businessDateForBank[dj.byId("customer_bank").get("value")][0].value;
			var yearServer = date.substring(0,4);
			var monthServer = date.substring(5,7);
			var dateServer = date.substring(8,10);
			date = dateServer + "/" + monthServer + "/" + yearServer;
			var date1 = new Date(yearServer, monthServer - 1, dateServer);
			if(dj.byId("option_for_tnx") && dj.byId("option_for_tnx").get("value") === 'SCRATCH')
			{
				dj.byId("appl_date").set("value", date);
				document.getElementById('appl_date_view_row').childNodes[1].innerHTML = date;
				if(dj.byId("appl_date_hidden")){
					dj.byId("appl_date_hidden").set("value", date1);
				}
			}
			if(dj.byId("todays_date"))
			{
				dj.byId("todays_date").set("value", date1);
			}
		}
		if(misys._config.isMultiBank)
		{
			m.populateCustomerBanks(true);
			var entityField = dj.byId("entity");
			var linkedBankField = dj.byId("customer_bank");
			//Enable bank name drop down if it is non entity multi bank customer
			if(!entityField && linkedBankField)
			{
				linkedBankField.set('disabled', false);
				linkedBankField.set('required', true);
			}
			var linkedBankHiddenField = dj.byId("customer_bank_hidden");
			if(linkedBankField && linkedBankHiddenField)
			{
				linkedBankField.set("value", linkedBankHiddenField.get("value"));
			}
			if(dj.byId("issuing_bank_abbv_name") && dj.byId("issuing_bank_abbv_name").get("value") !== "")
			{
				hasCustomerBankValue = true;
				formLoading = true;
				linkedBankField.set("value", dj.byId("issuing_bank_abbv_name").get("value"));
				linkedBankHiddenField.set("value", dj.byId("issuing_bank_abbv_name").get("value"));
			}
			if(entityField && entityField.get("value") === "" && linkedBankField)
			{
				linkedBankField.set("disabled",true);
				linkedBankField.set("required",false);
			}
			if(misys._config.perBankRecurringAllowed && dojo.byId("recurring_payment_checkbox") && dj.byId("customer_bank"))
			{
				if(dj.byId("customer_bank").get("value") === "")
					{
						m.animate("fadeOut", dojo.byId("recurring_payment_checkbox"));
					}
				else if(dj.byId("customer_bank").get("value") !== "" && misys._config.perBankRecurringAllowed[dj.byId("customer_bank").get("value")] !== "Y")
					{
						m.animate("fadeOut", dojo.byId("recurring_payment_checkbox"));
					}
			}
			if(d.byId("server_message") && d.byId("server_message").innerHTML !== "" || dijit.byId("option_for_tnx") && (dijit.byId("option_for_tnx").get("value") === "" || dijit.byId("option_for_tnx").get("value") === "TEMPLATE"))
			{
				validationFailedOrDraftMode = true;
			}
			if(dijit.byId("recurring_frequency") && dijit.byId("customer_bank").get("value") !== "" && misys._config.perBankFrequency)
			{
				var frequencyStore = misys._config.perBankFrequency[dijit.byId("customer_bank").get("value")];
				if(frequencyStore)
					{
						dijit.byId("recurring_frequency").store = new dojo.data.ItemFileReadStore(
								{
									data :
									{
										identifier : "value",
										label : "name",
										items : frequencyStore
									}
								});
						dijit.byId("recurring_frequency").fetchProperties =
						{
							sort : [
							{
								attribute : "name"
							} ]
						};
					}
				dijit.byId("recurring_frequency").set("value",dijit.byId("recurring_frequency")._lastQuery);
			}
		}	
		else {
			m.setApplicantReference();
		}
		if(dj.byId("recurring_payment_enabled") && dj.byId("recurring_payment_enabled").get("checked"))
	      {
			 dj.byId("recurring_flag").set("checked", true);  
			//this is to mark recurring fields mandatory if recurring is enabled
			  m._config.clearOnSecondCall = true; 
		      m.showSavedRecurringDetails(false);
	      }
	   else
	   {
		if(d.byId("recurring_payment_div"))
	    {
		 d.style("recurring_payment_div","display","none");
	    }
	    m.hasRecurringPayment();
	    m.showSavedRecurringDetails(false);
	   }
		// on form load this value is not getting populated,set this field non mandatory
		if (dj.byId("applicant_act_product_types") && dj.byId("applicant_act_no").get("value") !== "")
		{
			m.toggleRequired("applicant_act_product_types", false);
		}
		// copy the default_email back to the hidden field in the case we're using it
		// this should allow to go back and forth default and alternative email when first
		// loading the page
		var notifyEmail = dj.byId("notify_beneficiary_email");
		var notifyChoice = dj.byId("notify_beneficiary_choice");
		if (notifyEmail && notifyEmail.get("value") !== "" 	&& notifyChoice && (notifyChoice.get("value") === "default_email"))
		{
			dj.byId("bene_email_1").set("value", notifyEmail.get("value"));
		}
		if(dj.byId("notify_beneficiary") && dj.byId("notify_beneficiary").get("checked") && (modeValue === "DRAFT"))
		{
			var sendNotifyChecked = dj.byId("notify_beneficiary").get("checked");
			m.toggleRequired("notify_beneficiary_email", sendNotifyChecked);
			m.toggleRequired("notify_beneficiary_choice_1", sendNotifyChecked);
			m.toggleRequired("notify_beneficiary_choice_2", sendNotifyChecked);
			if(dj.byId("notify_beneficiary_choice_1").get("checked"))
			{
				var notifyEmailDOM = d.byId("notify_beneficiary_email_node");
				var notifyRadio2DOM = d.byId("label_notify_beneficiary_choice_2");	
				_changeBeneficiaryNotificationEmail();
				if (dj.byId("notify_beneficiary_choice_2").get("checked"))
				{
					d.place(notifyEmailDOM, notifyRadio2DOM, "after");
				}
			}
		}
      //hide fx section by default
		var applicantField = dj.byId("applicant_act_cur_code");
		var beneficiaryField = dj.byId("beneficiary_act_cur_code");
		var ftCurField = dj.byId("ft_cur_code");
		if(!m._config.isMultiBank && dj.byId("issuing_bank_abbv_name") && dj.byId("issuing_bank_abbv_name").get("value") !== "" && m._config.fxParamData && dj.byId("sub_product_code") && dj.byId("sub_product_code").get("value") !== "" )
		{
			m.initializeFX(dj.byId("sub_product_code").get("value"), dj.byId("issuing_bank_abbv_name").get("value"));
			if(applicantField && applicantField.get("value") !== "" && ftCurField && ftCurField.get("value") !== "" && (applicantField.get("value")!== ftCurField.get("value") || ftCurField.get("value") !== beneficiaryField.get("value")))
			{
				m.onloadFXActions();
			}
			else
			{
				m.defaultBindTheFXTypes();
			}
		}
		else
		{
			m.animate("fadeOut", fxMsgType);
		}
		if(d.byId(fxSection))
		{
			//In case of bulk, from template will have amount and currency values on load, hence show fx section
			if(dj.byId("bulk_ref_id").get("value") !== "" && dj.byId("ft_cur_code").get("value") !== ""&& !isNaN(dj.byId("ft_amt").get("value")))
			{
				m.initializeFX(dj.byId("sub_product_code").get("value"), dj.byId("issuing_bank_abbv_name").get("value"));
				m.fireFXAction();
			}	
			else
			{
				//show fx section if previously enabled (in case of draft)
				if((dj.byId("fx_exchange_rate_cur_code") && dj.byId("fx_exchange_rate_cur_code").get("value")!== "")|| 
						(dj.byId("fx_total_utilise_cur_code") && dj.byId("fx_total_utilise_cur_code").get("value")!== ""))
				{
					m.animate("wipeIn", d.byId(fxSection));

				}
				else
				{
					d.style(fxSection,"display","none");
				}
			}
		}
		var ftCurrencyField = dj.byId("ft_cur_code");
		if(ftCurrencyField)
		{
			var tempCurValue = ftCurrencyField.get("displayedValue");
			_actionOnAmtCurrencyField();
			ftCurrencyField.set("displayedValue", tempCurValue);
		}
		m.validateMandatoryRemarks();
		
		var gppFeeConfigFlag = dj.byId("gpp_fee_config_flag") ? dj.byId("gpp_fee_config_flag").get("value") : "false";
		//var modeValue = dijit.byId("mode") ? dijit.byId("mode").get("value") : "";
		if(dj.byId("ft_amt") && dj.byId("ft_amt").get("value") != "")
    	 {
			var ftAmt = (dojo.number.parse(dj.byId("ft_amt").get("value")) > 0)?dojo.number.parse(dj.byId("ft_amt").get("value")):0 ;
    	 }
		 if((dj.byId("recurring_payment_enabled") && dj.byId("recurring_payment_enabled").get("checked") == true) && gppFeeConfigFlag === "true") {
			 document.getElementById('ftFeeFetails').style.display = "block";
			 document.getElementById('ft-fee-details-template').style.display = "block";
			 document.getElementById('NO_FEES_FOR_RECCURING_PAYMENT').style.display = "block";
		} else {
		if(gppFeeConfigFlag === "true") {
			document.getElementById('ftFeeFetails').style.display = "block";
			document.getElementById('ft-fee-details-template').style.display = "block";
			document.getElementById('FEE_DETAILS_CONFIRMATION_DISCLAIMER').style.display = "block";
			 if(modeValue === "DRAFT" && ftAmt > 0) {
				if(dj.byId("is_view_fees_btn")) {
					dj.byId("is_view_fees_btn").set("value","false");
				}
			}
		}
		}

	}
});

d.mixin(m, {
    client : {
    	
    	prepareScreen : function(){
    		setValueDate();
    	},
    	connectEventHandlers : function() {
    		
    		m.connect("payment_details_ft","onChange", _validatePaymentDetails);
    		
			m.connect('fx_rates_type_2', 'onChange', function(){
					 
				 if(dj.byId("fx_rates_type_2").get("checked"))
					 {							 							
						_getFXRate();														
					 }
				 else
					 {
						if(dj.byId("fx_rate_custom")){
							dj.byId("fx_rate_custom").set("value","");
							dj.byId("fx_dealer_name").set("value","");
						}						 	
					 }
					 
			});
    	},
    	
    	beforeSubmitValidations : function()
		 {
    		var isValid = true;
    		if (dj.byId("fx_rate_custom")) {
	    		 m.toggleRequired("fx_rate_custom", false);
	    	 }
			 var paymentDetail = _validatePaymentDetails();
			if(!paymentDetail)
			{
				 return paymentDetail;
			}
			
			var validateFXCustom = _validateFXRateNumeric();
			if(!validateFXCustom){
				return validateFXCustom;
			}
			
			if(dijit.byId('file_upload_require')){
					var fileUploadCheck = _checkForAttachments();
					if(!fileUploadCheck)
					{
						return fileUploadCheck;
					}
			 }
			return isValid;
		 }
    }
});

})(dojo, dijit, misys);