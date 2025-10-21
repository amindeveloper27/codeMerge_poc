dojo.provide('misys.client.binding.cash.create_ft_cc');

dojo.require("dojo.parser");
dojo.require("dijit.layout.TabContainer");
dojo.require("dijit.form.DateTextBox");
dojo.require("misys.form.CurrencyTextBox");
dojo.require("dijit.form.NumberTextBox");
dojo.require("dijit.form.FilteringSelect");
dojo.require("dijit.form.Form");
dojo.require("dijit.form.Button");
dojo.require("dijit.form.TextBox");
dojo.require("dijit.Dialog");
dojo.require("dijit.ProgressBar");
dojo.require("dijit.form.ValidationTextBox");
dojo.require("dijit.form.CheckBox");
dojo.require("misys.form.PercentNumberTextBox");
dojo.require("misys.form.SimpleTextarea");
dojo.require("misys.widget.Collaboration");
dojo.require("misys.form.common");
dojo.require("misys.form.file");
dojo.require("misys.validation.common");
dojo.require("misys.binding.cash.ft_common");
dojo.require("misys.form.BusinessDateTextBox");

(function(/*Dojo*/d, /*Dijit*/dj, /*Misys*/m) {

	"use strict"; // ECMA5 Strict Mode
	var fxMsgType = d.byId("fx-message-type");
	
	
	function _validatePaymentDetails() {
		var response = true;		
		var charReg = /^[a-zA-Z0-9 \n]*$/;			
	if(dj.byId("payment_details_ft")){
		var text = dj.byId("payment_details_ft");
		var inputVal = text.get("value").replace(/(\r\n|\n|\r)/gm, "");
	}
	
	if (!charReg.test(inputVal)) {
		var displayMessage = "";
		text.set("state", "Error");			
		displayMessage = m.getLocalization("paymentDetailsinvalidCharError");					
		dj.hideTooltip(text.domNode);
		dj.showTooltip(displayMessage,text.domNode, 0);
		response = false;
		
	} 		
	return response;
	}
	
	
	
	function _clearRequiredFields(message)
	{
		var callback = function() {
			var widget = dijit.byId("ft_amt");
		 	widget.set("state","Error");
	 		m.defaultBindTheFXTypes();
		 	dj.byId("ft_amt").set("value", "");
		 	if(dj.byId("ft_cur_code") && !dj.byId("ft_cur_code").get("readOnly"))
		 	{
		 		dj.byId("ft_cur_code").set("value", "");
		 	}
		};
		m.dialog.show("ERROR", message, "", function()
		{
			setTimeout(callback, 500);
		});
		
		if(d.byId("fx-section") && (d.style(d.byId("fx-section"),"display") !== "none"))
		{
			m.animate("wipeOut", d.byId("fx-section"));
		}
	}
	
	function _getFXRate()
			{
				
				var toCurrencyValue = dj.byId("td_cur_code");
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
	
	function _preSubmissionFXValidation(){
		var valid = true;
		var error_message = "";
		var boardRateOption = dj.byId("fx_rates_type_2");
		var totalUtiliseAmt = dj.byId("fx_total_utilise_amt");
		var ftAmt = dj.byId("ft_amt");
		var fxParamObject = m._config.fxParamData[dj.byId("sub_product_code").get("value")][dj.byId("issuing_bank_abbv_name").get("value")];
		var maxNbrContracts = fxParamObject.maxNbrContracts;
		
		if (boardRateOption.get("checked") && totalUtiliseAmt && !isNaN(totalUtiliseAmt.get("value")) && ftAmt && !isNaN(ftAmt.get("value")))
		{
			if (ftAmt.get("value") < totalUtiliseAmt.get("value"))
			{
				error_message += m.getLocalization("FXUtiliseAmtGreaterMessage");
				valid = false;
			}
		}
		
		m._config.onSubmitErrorMsg =  error_message;
		if(boardRateOption.get("checked") && totalUtiliseAmt  && ftAmt)
		{
			var totalAmt = 0;
			for(var j = 1; j<=maxNbrContracts; j++)
			{
				var contractAmt = "fx_contract_nbr_amt_"+j;
				totalAmt = totalAmt + dj.byId(contractAmt).get("value");
				if(dj.byId(contractAmt).get("state") === 'Error' || totalAmt.toFixed(2) > totalUtiliseAmt.get("value"))
				{
					dj.byId(contractAmt).set("state", "Error");
					dj.byId(contractAmt).focus();
					valid = false;
				}
			}
		}
		return valid;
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
		var notifyRadio1 = dj.byId("notify_beneficiary_choice_1");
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
	
	
	function _actionOnAmtCurrencyField()
	{
		var typeItems 	= [],
        typeValues 	= [],
        array  = [],
	    curTypes =  "";
		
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
		m.showSearchUserAccountsDialog("useraccount", "['beneficiary_name', 'beneficiary_account', 'beneficiary_account_id', 'beneficiary_act_cur_code', 'beneficiary_id','beneficiary_act_pab','beneficiary_act_product_types']",
					'applicant_act_no', 'entity', 'credit', proSubProdCode, 'width:750px;height:400px;', m.getLocalization("ListOfAccountsTitleMessage"),'','','','','','','');
	}
	
	/*
	 Clear certain fields on change of entity
	 */
	function _onEntityChange()
	{
		dojo.forEach(["applicant_act_name", "beneficiary_name", "ft_cur_code", "beneficiary_act_cur_code", "ft_amt", "beneficiary_account"], function(currentField) {
				if (dj.byId(currentField)) 
				{
					dj.byId(currentField).set("value", "");
				}
			});
			// clear fx section
			if(d.byId("fx-section") && (d.style(d.byId("fx-section"),"display") !== "none"))
			{
				m.animate("wipeOut", d.byId('fx-section'));
			}	
	}
	
	function _accountSelectionHandler()
	{
		var applicantActNo = dj.byId('applicant_act_no').get('value');
		var beneficiaryActNo = dj.byId('beneficiary_account').get('value');
		if (applicantActNo == beneficiaryActNo)
		{
			m.dialog.show("ERROR", m.getLocalization("sameBeneficiaryApplicantError"));
			dj.byId('applicant_act_no').set("value", "");
			dj.byId('applicant_act_name').set("value", "");
			dj.byId('beneficiary_name').set("value", "");
			dj.byId('beneficiary_account').set("value", "");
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
	
	d.mixin(m._config, {

		initReAuthParams : function() {

			var reAuthParams = {
				productCode : 'FT',
				subProductCode : dj.byId("sub_product_code").get("value"),
				transactionTypeCode : '01',
				entity :dj.byId("entity") ? dj.byId("entity").get("value") : "",
				currency : dj.byId("ft_cur_code").get('value'),
				amount : m.trimAmount(dj.byId("ft_amt").get('value')),
				
				es_field1 : m.trimAmount(dj.byId("ft_amt").get('value')),
				es_field2 : (dj.byId("beneficiary_account")) ? dj.byId("beneficiary_account").get('value') : ''
			};
			return reAuthParams;
		}
	});
	
	d.mixin(m, {
		
		fireFXAction : function()
		{
			if (m._config.fxParamData && dj.byId("sub_product_code") && dj.byId("sub_product_code").get("value") !== "")
			{
				var fxParamObject = m._config.fxParamData[dj.byId("sub_product_code").get("value")][dj.byId("issuing_bank_abbv_name").get("value")];
				if (m._config.fxParamData && fxParamObject.isFXEnabled === "Y")
				{
					var fromCurrency,toCurrency;
					var ftCurrency="";
					if(dj.byId("ft_cur_code"))
					{
						ftCurrency = dj.byId("ft_cur_code").get("value");					
					}
					var amount = dj.byId("ft_amt").get("value");
					var ftAcctCurrency = dj.byId("applicant_act_cur_code").get("value");
					var productCode = m._config.productCode;
					var bankAbbvName = "";
					if(dj.byId("issuing_bank_abbv_name") && dj.byId("issuing_bank_abbv_name").get("value")!== "")
					{
						bankAbbvName = dj.byId("issuing_bank_abbv_name").get("value");
					}
					var masterCurrency = dj.byId("applicant_act_cur_code").get("value");
					
					var beneCur = dj.byId("beneficiary_act_cur_code");
					
					var isDirectConversion = false;
					
						if(ftCurrency !== "" && !isNaN(amount) && productCode !== "" && bankAbbvName !== "" )
						{	
							if (ftCurrency !== ftAcctCurrency)
							{
								fromCurrency = ftAcctCurrency;
								toCurrency   = ftCurrency;
								masterCurrency = ftAcctCurrency;
							}else if(masterCurrency && masterCurrency !== '' && ftCurrency && ftCurrency !== '' && masterCurrency === ftCurrency && (beneCur && beneCur.get("value") !== '' && ftCurrency !== beneCur.get("value")))
							{
								isDirectConversion = true;
								fromCurrency = ftCurrency;
								toCurrency   = beneCur.get("value");
								masterCurrency = toCurrency;
							}
							
							if(fromCurrency && fromCurrency !== "" && toCurrency && toCurrency !== "")
							{
								if(d.byId("fx-section")&&(d.style(d.byId("fx-section"),"display") === "none"))
								{
									m.animate("wipeIn", d.byId("fx-section"));
								}							
								m.fetchFXDetails(fromCurrency, toCurrency, amount, productCode, bankAbbvName, masterCurrency, isDirectConversion);
								if(dj.byId("fx_rates_type_1") && dj.byId("fx_rates_type_1").get("checked"))
								{
									if(isNaN(dj.byId("fx_exchange_rate").get("value")) || dj.byId("fx_exchange_rate_cur_code").get("value") === "" ||
											isNaN(dj.byId("fx_exchange_rate_amt").get("value")) || (fxParamObject.toleranceDispInd === "Y" && (isNaN(dj.byId("fx_tolerance_rate").get("value")) || 
											isNaN(dj.byId("fx_tolerance_rate_amt").get("value")) || dj.byId("fx_tolerance_rate_cur_code").get("value") === "")))
									{
										_clearRequiredFields(m.getLocalization("FXDefaultErrorMessage"));
									}
								}
							}
							else
							{
								if(d.byId("fx-section") && (d.style(d.byId("fx-section"),"display") !== "none"))
								{
									m.animate("wipeOut", d.byId("fx-section"));
								}
								m.defaultBindTheFXTypes();
							}
						}
					}
			}
		},
		
		bind : function()
		{
			// binding for tolerance
			m.setValidation("iss_date", m.validateTransferDateCustomer);
			m.setValidation("template_id", m.validateTemplateId);
			m.connect("applicant_act_no", "onChange", _accountSelectionHandler);
			m.connect("payment_details_ft","onChange", _validatePaymentDetails);

			m.connect("entity", "onClick", m.validateRequiredField);
			m.connect("applicant_act_name", "onClick", m.validateRequiredField);
			m.connect("beneficiary_name", "onClick", m.validateRequiredField);

			m.connect("beneficiary_name", "onChange", function(){
				if(dj.byId("ft_cur_code") && !dj.byId("ft_cur_code").get("readOnly"))
				{
					_actionOnAmtCurrencyField();										
				}
			});
			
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
			m.connect("beneficiary_act_cur_code", "onChange", function() {	
				if(dj.byId("ft_cur_code") && !dj.byId("ft_cur_code").get("readOnly"))
				{
					dj.byId("ft_cur_code").set("value",dj.byId("beneficiary_act_cur_code").get("value"));	
					dj.byId("ft_amt").set("value","");
					_actionOnAmtCurrencyField();
				}
			});
			dj.byId("sub_product_code").set("value", "CRD");

			//Bind all recurring payment details fields
			m.bindRecurringFields();
			m.connect("ft_cur_code", "onChange", function() {
				m.setCurrency(this, ["ft_amt"]);
			});

			m.setValidation("beneficiary_act_cur_code", m.validateCurrency);

			m.connect("entity", "onChange", function() {
				_onEntityChange();
				m.setApplicantReference();		
			});

			m.connect("beneficiary_img", "onClick", _beneficiaryButtonHandler);

			m.connect("notify_beneficiary", "onClick", _changeBeneficiaryNotification);

			m.connect("notify_beneficiary_choice_1", "onClick", _changeBeneficiaryNotificationEmail);

			m.connect("notify_beneficiary_choice_2", "onClick", _changeBeneficiaryNotificationEmail);
			m.connect("recurring_flag", "onClick", m.showRecurring);
			//m.setValidation("notify_beneficiary_email", m.validateEmailAddr);
			var subProduct = dj.byId("sub_product_code").get("value");	
			if(m._config.fxParamData && dj.byId("issuing_bank_abbv_name") && dj.byId("issuing_bank_abbv_name").get("value")!=="" && m._config.fxParamData[subProduct][dj.byId("issuing_bank_abbv_name").get("value")].isFXEnabled === "Y"){
				//Start FX Actions
				m.connect("ft_cur_code", "onChange", function(){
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
				if(d.byId("fx-section"))
				{
					d.style("fx-section","display","none");
				}
			}
			
			if(dijit.byId("ft_cur_code") && dijit.byId("ft_amt"))
			{
				misys.setCurrency(dijit.byId("ft_cur_code"), ["ft_amt"]);
			}

		},	
		
		onFormLoad : function(){

			m.setCurrency(dj.byId("ft_cur_code"), ["ft_amt"]);

			m.initForm();

			//m.setApplicantReference();
            
			
			
			if(dj.byId("recurring_payment_enabled") && dj.byId("recurring_payment_enabled").get("checked"))
		      {
				 dj.byId("recurring_flag").set("checked", true);       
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
			if (notifyEmail && notifyEmail.get("value") !== "" 	&& notifyChoice && (notifyChoice.get("value") == "default_email"))
			{
				dj.byId("bene_email_1").set("value", notifyEmail.get("value"));
			}
          //hide fx section by default
			var applicantField = dj.byId("applicant_act_cur_code");
			var beneficiaryField = dj.byId("beneficiary_act_cur_code");
			var ftCurField = dj.byId("ft_cur_code");
			if(m._config.fxParamData && dj.byId("sub_product_code") && dj.byId("sub_product_code").get("value") !== "" )
			{
				m.initializeFX(dj.byId("sub_product_code").get("value"));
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
			if(d.byId("fx-section"))
			{
				//In case of bulk, from template will have amount and currency values on load, hence show fx section
				if(dj.byId("bulk_ref_id").get("value") !== "" && dj.byId("ft_cur_code").get("value") !== ""&& !isNaN(dj.byId("ft_amt").get("value")))
				{
					m.initializeFX(dj.byId("sub_product_code").get("value"));
					m.fireFXAction();
				}	
				else
				{
					//show fx section if previously enabled (in case of draft)
					if((dj.byId("fx_exchange_rate_cur_code") && dj.byId("fx_exchange_rate_cur_code").get("value")!== "")|| (dj.byId("fx_total_utilise_cur_code") && dj.byId("fx_total_utilise_cur_code").get("value")!== ""))
					{
						m.animate("wipeIn", d.byId("fx-section"));

					}
					else
					{
						d.style("fx-section","display","none");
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
		},
		
		initForm : function()
		{
			// TODO remove from here, use the one in the product
			dj.byId("sub_product_code").set("value", "CRD");
			//d.style("file_upload_require_row","display","none");
			

		},
	     
		beforeSaveValidations : function(){
			var entity = dj.byId("entity") ;
			if(entity && entity.get("value")== "")
			{
				return false;
			}
			else
			{
				return true;
			}
		},
	      
	     beforeSubmitValidations : function()
	     {
			 var paymentDetail = _validatePaymentDetails();
			if(!paymentDetail)
			{
				 return paymentDetail;
			}
			 if(dijit.byId('file_upload_require')){
					var fileUploadCheck = _checkForAttachments();
					return fileUploadCheck;
			 }
			 
	    	 var modeValue = dijit.byId("mode") ? dijit.byId("mode").get("value") : "";			 		

	    	 // Validate Recurring payment details prior to transaction submit
	    	 if(!m.isRecurringDetailsValidForSubmit())
	    	 {
	    		 return false;
	    	 }

	    	 // Validate transfer amount should be greater than zero
	    	 if(dj.byId("ft_amt"))
	    	 {
	    		 if(!m.validateAmount((dj.byId("ft_amt"))?dj.byId("ft_amt"):0))
	    		 {
	    			 m._config.onSubmitErrorMsg =  m.getLocalization("amountcannotzero");
	    			 dj.byId("ft_amt").set("value", "");
	    			 return false;
	    		 }
	    	 }          
	    	 var fxParamObject = m._config.fxParamData[dj.byId("sub_product_code").get("value")][dj.byId("issuing_bank_abbv_name").get("value")];
	    	 if(m._config.fxParamData && fxParamObject.isFXEnabled === "Y"){
	    		 if(!m.fxBeforeSubmitValidation())
	    		 {
	    			 return false;
	    		 }
	    		 if(!_preSubmissionFXValidation())
	    		 {
	    			 return false;
	    		 }
	    	 }

	    	 // do not validate holiday and cut off in the transaction for bulks
	    	 // this will be handled in the bulk level
	    	 if (!dj.byId("bulk_ref_id").get("value"))
	    	 {
	    		 var valid = false;
	    		 if(modeValue === "DRAFT")
	    		 {		    	 
	    			 valid =  m.validateHolidaysAndCutOffTime("issuing_bank_abbv_name","sub_product_code",modeValue,["Transfer Date"],["iss_date"],"entity","ft_cur_code","ft_amt");		    		  
	    		 }
	    		 else if(modeValue === "UNSIGNED")
	    		 {
	    			 valid =  m.validateHolidaysAndCutOffTime("issuing_bank_abbv_name","sub_product_code_unsigned",modeValue,["Transfer Date"],["iss_date_unsigned"],"display_entity_unsigned","ft_cur_code_unsigned","ft_amt_unsigned");		    		   
	    		 }
	    		 else
	    		 {
	    			 m._config.onSubmitErrorMsg = m.getLocalization("technicalErrorWhileValidatingBusinessDays");
	    			 console.debug("Mode is unknown to validate Holidays and Cut-Off Time");
	    			 valid =  false;
	    		 }
	    		 //Beneficiary Advice Before Submit Validations 
	    		 if(valid)
	    		 {
	    			 m._config.holidayCutOffEnabled = false;
	    		 }
	    		 return valid;
	    	 }
	    	 else
	    	 {
	    		 return true;
	    	 }
			 
	     },
	     
	     showListOfBanks : function(){
	    	var subProdID = dijit.byId("sub_product_code").get("value");
    		m.showSearchDialog('bank',"['cpty_bank_name', 'cpty_bank_address_line_1', 'cpty_bank_address_line_2', 'cpty_bank_dom', 'cpty_bank_swift_bic_code', 'cpty_bank_contact_name', 'cpty_bank_phone', 'bank_country']", {swiftcode: false, bankcode: false}, '', '', 'width:710px;height:350px;', m.getLocalization("ListOfSwiftBanksTitleMessage"));
	     }
	});
})(dojo, dijit, misys);//Including the client specific implementation