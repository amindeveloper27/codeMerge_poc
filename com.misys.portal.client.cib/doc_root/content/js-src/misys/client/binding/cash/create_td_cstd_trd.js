dojo.provide("misys.client.binding.cash.create_td_cstd_trd");

dojo.require("misys.form.DateTermField");
dojo.require("misys.form.DateOrTermField");
dojo.require("dijit.form.Form");
dojo.require("dijit.form.Button");
dojo.require("dijit.form.TextBox");
dojo.require("misys.widget.Dialog");
dojo.require("dijit.ProgressBar");
dojo.require("dijit.form.ValidationTextBox");
dojo.require("dijit.form.CheckBox");
dojo.require("dijit.layout.ContentPane");
dojo.require("dojo.data.ItemFileReadStore");
dojo.require("dijit.form.DateTextBox");
dojo.require("misys.form.CurrencyTextBox");
dojo.require("dijit.form.NumberTextBox");
dojo.require("dijit.form.FilteringSelect");
dojo.require("misys.form.file");
dojo.require("misys.form.SimpleTextarea");
dojo.require("misys.form.common");
dojo.require("misys.widget.Collaboration");
dojo.require("misys.validation.common");
dojo.require("dojox.xml.DomParser");
dojo.require("misys.form.BusinessDateTextBox");

(function(/*Dojo*/d, /*Dijit*/dj, /*m*/m) {
	
	var fxMsgType = d.byId('fx-message-type');
	
	function _setFieldValue(fieldName,fieldValue)
	{
		if(dj.byId(fieldName))
	   {
	    	dj.byId(fieldName).set('value', fieldValue);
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
					fxrateField.set("readOnly",false);
					
				},
				error : function(response, args) 
				{			
					console.debug("[] ");
					console.error(response);
				}
			});
			}
	
	function _clearFields()
	{
		if(dj.byId('display_interest'))
		{
			dj.byId('interest').set('value', '');
			dj.byId('display_interest').set('value', '');
			if(dj.byId('contract_amt'))
    		{
    			dj.byId('contract_amt').set('value','');
    		}
			if(dj.byId('fx_total_utilise_amt'))
    		{
    			dj.byId('fx_total_utilise_amt').set('value','');
    		}
		}
	}
	function _formatDate(dateWithOutSeperator)
	{
		//Summary:
		//		Formats the date dd/MM/yyyy format
		if(("S" + dateWithOutSeperator !== "S") && dateWithOutSeperator.length > 7)
		{
			var day 	=	"",
				month	=	"",
				year	=	"";
				day		=	dateWithOutSeperator.substring(0,2);
				month	=	dateWithOutSeperator.substring(2,4);
				year	=	dateWithOutSeperator.substring(4);
				
				return 	day + "/" + month + "/" + year;
		}
		else
		{
				console.debug("Unable to Format the date [Invalid Date Value]:"+dateWithOutSeperator);
				return dateWithOutSeperator;
		}
	}
	
	function _clearRequiredFields(message){
		var callback = function() {
			var widget = dijit.byId("td_amt");
		 	widget.set("state","Error");
	 		m.defaultBindTheFXTypes();
		 	dj.byId('td_amt').set('value', '');
		 	if(dj.byId('td_cur_code') && !dj.byId('td_cur_code').get('readOnly')){
		 		dj.byId('td_cur_code').set('value', '');
		 	}
		};
		m.dialog.show("ERROR", message, '', function(){
			setTimeout(callback, 500);
		});
		if(d.byId("fx-section") && (d.style(d.byId("fx-section"),"display") !== "none"))
		{
			m.animate("wipeOut", d.byId('fx-section'));
		}
	}		
	
	
	
	function _validateCurrency()
	
	{
		
		m.setValidation('td_cur_code',m.validateCurrency);
		
	}
	
	
	
	
	
	
	
	
	function _fncTenorForSelectedDeposit(depositType){
		var typeItems 	= [],
	        typeValues 	= [],
	        array  = [],
		    tenorTypes =  "";
		if(dj.byId('tenor_term_code')){
		tenorTypes	= dj.byId('tenor_term_code');
		tenorTypes.store = null;
		if (misys._config.depositTypes)
		{
		array = misys._config.depositTypes[depositType].tenor;
		dojo.forEach(array,function(tenorType,index){
			  typeItems[index] = misys._config.depositTypes[depositType].tenor[tenorType].key;
			  typeValues[index] = misys._config.depositTypes[depositType].tenor[tenorType].value;
		  });
		
		 jsonData = {"identifier" :"id", "items" : []};
		 productStore = new dojo.data.ItemFileWriteStore( {data : jsonData });
		 
		 for(var j = 0; j < typeItems.length; j++){
			 productStore.newItem( {"id" :  typeItems[j], "name" : typeValues[j]});
		 }
		 tenorTypes.store = productStore;
		}
		 //Remove previously entered text if any
		 tenorTypes.set("value","");
		}
	}
	
	function _showFXSection(){
		//hide all fields that are irrelevant for TD
		m.animate("wipeIn", d.byId('fx-section'));
		
	}
	
	function _loadFX(){
		if(!isNaN(dj.byId('td_amt').get('value')) && dj.byId('td_cur_code').get('value') !== ''){
			m.fireFXAction();
		}else{
			if(d.byId("fx-section") && (d.style(d.byId("fx-section"),"display") !== "none"))
			{
				m.animate("wipeOut", d.byId('fx-section'));
			}
			m.defaultBindTheFXTypes();
		}
	}
	
	function _fncValidCurrencies(depositType, tenorType){
		
		//depositType = 'FIXED_DEPOSIT';
		tenorType = '1_W';
		var typeItems 	= [],
	        typeValues 	= [],
	        array  = [],
		    curTypes =  "",
			currentCurrencyValue,
			isCurrentCurrValid = false;
		if(dj.byId('td_cur_code')){
			curTypes = dj.byId('td_cur_code');
			curTypes.store = null;
			if(dj.byId('td_cur_code'))
			{
				currentCurrencyValue = dj.byId('td_cur_code').get("value");
			}
			if (misys._config.depositTypes && misys._config.depositTypes[depositType] && misys._config.depositTypes[depositType].tenor[tenorType])
			{
			array = misys._config.depositTypes[depositType].tenor[tenorType].currency;
			array.sort();
			dojo.forEach(array,function(currency, index){
				  typeItems[index] = currency;
				  typeValues[index] = currency;
				  if(currentCurrencyValue === currency)
				  {
					  isCurrentCurrValid = true;
				  }
			  });
			
			 jsonData = {"identifier" :"id", "items" : []};
			 productStore = new dojo.data.ItemFileWriteStore( {data : jsonData });
			 
			 for(var j = 0; j < typeItems.length; j++){
				 productStore.newItem( {"id" :  typeItems[j], "name" : typeValues[j]});
			 }
			 curTypes.store = productStore;
			}
			if(!isCurrentCurrValid && dj.byId('td_cur_code'))
			{
				dj.byId('td_cur_code').set("value", "");
			}
			 //Remove previously entered text if any
			 //curTypes.set("value","");
			}
	}
	
	function _fncMaturityInstForSelectedDeposit(depositType){
		  var typeItems 	= [],
		      typeValues 	= [],
			  maturityTypes = "";
		  if(dj.byId('maturity_instruction')){
		  maturityTypes	= dj.byId('maturity_instruction');
		  maturityTypes.store = null;
		  var maturityCodes = misys._config.maturityCodes[depositType];
		  var maturityDesc = misys._config.maturityCodesDescription[depositType];
		  for(var i =0; i< maturityCodes.length ; i++){
			  typeItems[i] = maturityCodes[i];
		  }
		  for(var k =0; k< maturityDesc.length ; k++){
			  typeValues[k] = maturityDesc[k];
		  }
		 jsonData = {"identifier" :"id", "label" : "name","items" : []};	 
		 productStore = new dojo.data.ItemFileWriteStore( {data : jsonData });
		 
		 for(var j = 0; j < typeItems.length; j++){
			 productStore.newItem( {"id" : typeItems[j], "name" :typeValues[j]});
		 }
		 maturityTypes.store = productStore;
		 maturityTypes.set("value","");
		 }
	}
	
	function _fncMandatoryFlagForSelectedMaturityInst(depositType){
		  var typeItems 	= [],
		      typeMandatory 	= [],
		      mandatoryTypes = "";
		  if(dj.byId('maturity_mandatory')){
			  mandatoryTypes= dj.byId('maturity_mandatory');
			  mandatoryTypes.store = null;
		  var maturityCodes = misys._config.maturityCodes[depositType];
		  var MandatoryFlag = misys._config.maturityMandatoryFlag[depositType];
		  
		  for(var i =0; i< maturityCodes.length ; i++){
			  typeItems[i] = maturityCodes[i];
		  }
		  for(var k =0; k< MandatoryFlag.length ; k++){
			  typeMandatory[k] = MandatoryFlag[k];
		  }

		 jsonData = {"identifier" :"id", "label" : "name","items" : []};
		 
		 productStore1 = new dojo.data.ItemFileWriteStore( {data : jsonData });
		 
		 for(var j = 0; j < typeItems.length; j++){
			 productStore1.newItem( {"id" : typeItems[j], "name" :typeMandatory[j]});
		 }
		 mandatoryTypes.store = productStore1;
		 mandatoryTypes.set("value","");
		 }
	}
	
	
	function _fncDisplayOrHideEquivalentContractRate(){
		if(dj.byId('fx_rates_type_2') && dj.byId('fx_rates_type_2').get('checked'))
		   {
				m.animate("wipeIn", d.byId('equivalent-contract-amt'));
		   }
		else
		  {
			    m.animate("wipeOut", d.byId('equivalent-contract-amt'));
			    if(dj.byId("contract_amt"))
			    	{
			    		dj.byId("contract_amt").set("value","");
			    	}
			    d.forEach(d.query(".amtUtiliseDiv"),function(node){
				d.style(node,"display","none");
			    });	
		  }
		
	}
	function _fncDisplayOrHideInterestLink(){
	if(dj.byId('service_enabled')&& dj.byId('service_enabled').get('value')==='Y')
	 {
		if((dj.byId('tenor_term_code') && dj.byId('tenor_term_code').get('value') !== '') && (dj.byId('td_cur_code') && dj.byId('td_cur_code').get('value') !== '') && (dj.byId('td_amt') && !isNaN(dj.byId('td_amt').get('value'))) && (dj.byId('maturity_instruction') && dj.byId('maturity_instruction').get('value') !== '') && (dj.byId('applicant_act_name') && dj.byId('applicant_act_name').get('value') !== '') && (dj.byId('credit_act_name') && dj.byId('credit_act_name').get('value') !== ''))
		{
			d.style("interestLink","display","inline");
			_fncDisplayOrHideEquivalentContractRate();
		}
		else
		{
			d.style("interestLink","display","none");
			_fncDisplayOrHideEquivalentContractRate();
		}	
	 }
	}
	
	function _getInterestRateDetails(){
		//  summary:
	    //         Gets the  interest rate details from interface
	    //  tags:
	    //         public
		var tenor = dj.byId('tenor_term_code').getValue(),
			placementAmtCur = dj.byId('td_cur_code').getValue(),
			placementAmt =  dj.byId('td_amt').getValue(),
			refId        = dj.byId('ref_id').getValue(),
//			placementAcct = dj.byId('placement_act_no').getValue(),
			productCode   = "TD",
			renewal		= "",
			interestRate = "",
//			debitAcctNbr = dj.byId('applicant_act_no').getValue(),
//			debitAcctCur = dj.byId('applicant_act_cur_code').getValue(),
//			maturityInstruction = dj.byId('maturity_instruction').getValue(),
//			creditAcctNbr = dj.byId('credit_act_no').getValue(),
//			creditAcctCur = dj.byId('credit_act_cur_code').getValue(),
			tnxId = dj.byId('tnx_id').getValue(),
		    entity =dj.byId("entity") ? dj.byId("entity").get("value") : "",
		    applicantReference = dj.byId('applicant_reference').getValue(),
		    tdType = dj.byId('td_type').getValue(),
			fxRatesType = "", fxExchangeRate="", fxExchangeRateCur="", fxExchangeRateAmt="", fxContractNbr1="", fxContractNbrCur1="", fxContractNbrAmt1="";
		    if(dj.byId("fx_rates_type_1") && dj.byId("fx_rates_type_1").get('checked'))
	    	{
		    	fxRatesType = dj.byId("fx_rates_type_1").get("value");
	    	}
		    else if(dj.byId("fx_rates_type_2") && dj.byId("fx_rates_type_2").get('checked'))
	    	{
		    	fxRatesType = dj.byId("fx_rates_type_2").get("value");
	    	}
		    
		    if(fxRatesType && fxRatesType !== '' && fxRatesType === "01" && dj.byId('fx_exchange_rate')){
			    fxExchangeRate = dj.byId('fx_exchange_rate').getValue();
			    fxExchangeRateCur = dj.byId('fx_exchange_rate_cur_code').getValue();
			    fxExchangeRateAmt = dj.byId('fx_exchange_rate_amt').getValue();
		    }else if(fxRatesType && fxRatesType !== '' && fxRatesType === "02"){
				fxContractNbr1 = dj.byId('fx_contract_nbr_1').getValue();
				//since ideally, there is only one contract for TD placement, we can fetch values from td amt and td_cur_code
				if(dj.byId('fx_contract_nbr_cur_code_1'))
				{
					fxContractNbrCur1 = dj.byId('fx_contract_nbr_cur_code_1').getValue();
				}
				else
				{
					fxContractNbrCur1 = dj.byId('td_cur_code').getValue();
				}
				if(dj.byId('fx_contract_nbr_amt_1'))
				{
					fxContractNbrAmt1 = dj.byId('fx_contract_nbr_amt_1').getValue();
				}
				else
				{
					fxContractNbrAmt1 = dj.byId('td_amt').getValue();
				}
		    }
			
		     //clear the value for interest rate if its already set
		    _clearFields();
		    
		    if(isNaN(fxExchangeRateAmt))
		    {
		    	fxExchangeRateAmt = '';
		    }
		   
		    m.xhrPost( {
				url : misys.getServletURL("/screen/AjaxScreen/action/TDInterestRateInquiryDetails") ,
				handleAs : "json",
				sync : true,
				content : {
					tenor 				: tenor,
					placementAmtCur 	: placementAmtCur,
					placementAmt  		: placementAmt,
					refId		  		: refId,
					placementAcct 		: placementAcct,
					productCode   		: productCode,
					renewal       		: renewal,
					debitAcctNbr 		: debitAcctNbr,
					debitAcctCur  		: debitAcctCur,
					maturityInstruction : maturityInstruction,
					creditAcctNbr 		: creditAcctNbr,
					creditAcctCur 		: creditAcctCur,
					tnxId 				: tnxId,
					entity 				: entity,
					fxRatesType 		: fxRatesType,
					fxExchangeRate 		: fxExchangeRate,
					fxExchangeRateCur 	: fxExchangeRateCur,
					fxExchangeRateAmt 	: fxExchangeRateAmt,
					fxContractNbr1 		: fxContractNbr1,
					fxContractNbrCur1 	: fxContractNbrCur1,
					fxContractNbrAmt1 	: fxContractNbrAmt1,
					applicantReference 	: applicantReference,
					tdType 				: tdType
				},
				load : function(response, args){
					var interestField	=	dj.byId('display_interest'),
						tdAmountField	=	dj.byId('td_amt');
					switch(response.StatusCode)
					{
						case '0000000':
									   _setFieldValue('DueWtdrwDt',response.DueWtdrwDt);
									   _setFieldValue('bank_value_date',_formatDate(response.bank_value_date));
									   _setFieldValue('HoldCode',response.HoldCode);
									   _setFieldValue('display_interest',response.display_interest);
									   _setFieldValue('interest',response.interest);
									   _setFieldValue('PledgeBranchCode',response.PledgeBranchCode);
									   _setFieldValue('FundValDate',response.FundValDate);
									   _setFieldValue('ReplCost',response.ReplCost);
									   _setFieldValue('SibidSibor',response.SibidSibor);
									   _setFieldValue('WaiveIndicator',response.WaiveIndicator);
									   _setFieldValue('TranchNum',response.TranchNum);
									   _setFieldValue('MinAmt',response.MinAmt);
									   _setFieldValue('SgdDepAmt',response.SgdDepAmt);
									   _setFieldValue('SgdXchgRate',response.SgdXchgRate);
									   _setFieldValue('ConvertedAmt',response.ConvertedAmt);
									   _setFieldValue('CtrRate',response.CtrRate);
									   _setFieldValue('contract_amt',response.contract_amt);
									   _setFieldValue('FcfdAmt',response.FcfdAmt);
									   _setFieldValue('interestToken',response.Interest_Token);									  
									   break;
						case '0002001':
										//focus on the widget and set state to error and display a tool tip indicating the same
										tdAmountField.focus();
										tdAmountField.set("value","");
										tdAmountField.set("state","Error");
										dj.hideTooltip(tdAmountField.domNode);
										dj.showTooltip(response.ErrorDesc, tdAmountField.domNode, 0);
										break;
						case 'TECHNICAL_ERROR':
										var displayMessage = misys.getLocalization('technicalErrorWhileInterestRateFetch');
										//focus on the widget and set state to error and display a tool tip indicating the same
										interestField.focus();
										interestField.set("value","");
										interestField.set("state","Error");
										dj.hideTooltip(interestField.domNode);
										dj.showTooltip(displayMessage, interestField.domNode, 0);
										break;
						default:
										//focus on the widget and set state to error and display a tool tip indicating the same
								   		interestField.focus();
								   		interestField.set("value","");
								   		interestField.set("state","Error");
										dj.hideTooltip(interestField.domNode);
										dj.showTooltip(response.ErrorDesc, interestField.domNode, 0);
										break;
					
					}
				},
				error : function(response, args){
					console.error('[] ');
					console.error(response);					
				}
	     });
	}
		    
	d.mixin(m, {
		
		getInterestDetails : function(){
			if(dj.byId('service_enabled') && dj.byId('service_enabled').get('value')==='Y')
				{
			_getInterestRateDetails();
				}
		},
		
		fireFXAction : function(){
			if(m._config.fxParamData && m._config.fxParamData[m._config.productCode].fxParametersData.isFXEnabled === 'Y'){
				var fromCurrency,toCurrency;
				var tdCurrency = dj.byId('td_cur_code').get('value');
				var amount = dj.byId('td_amt').get('value');
				var tdAcctCurrency = dj.byId('applicant_act_cur_code').get('value');
				var productCode = m._config.productCode;
				var bankAbbvName = '';
				if(dj.byId('issuing_bank_abbv_name') && dj.byId('issuing_bank_abbv_name').get('value')!== ''){
					bankAbbvName = dj.byId('issuing_bank_abbv_name').get('value');
				}
				var masterCurrency = dj.byId('applicant_act_cur_code').get('value');
				var isDirectConversion = false;
					if(tdCurrency !== '' && !isNaN(amount) && productCode !== '' && bankAbbvName !== '' ){	
						if(tdCurrency !== tdAcctCurrency)
						{
							fromCurrency = tdAcctCurrency;
							toCurrency   = tdCurrency;
							masterCurrency = tdAcctCurrency;
						}
						if(fromCurrency && fromCurrency !== '' && toCurrency && toCurrency !== '' && fromCurrency !== toCurrency)
						{
							if(d.byId("fx-section") && (d.style(d.byId("fx-section"),"display") === "none"))
							{
								_showFXSection();								
							}
							m.fetchFXDetails(fromCurrency, toCurrency, amount, productCode, bankAbbvName, masterCurrency, isDirectConversion);
							if(dj.byId('fx_rates_type_1') && dj.byId('fx_rates_type_1').get('checked') && 
									(isNaN(dj.byId('fx_exchange_rate').get('value')) || dj.byId('fx_exchange_rate_cur_code').get('value') === '' || 
										isNaN(dj.byId('fx_exchange_rate_amt').get('value')) || (m._config.fxParamData[m._config.productCode].fxParametersData.toleranceDispInd === 'Y' && 
												(isNaN(dj.byId('fx_tolerance_rate').get('value')) || isNaN(dj.byId('fx_tolerance_rate_amt').get('value')) || dj.byId('fx_tolerance_rate_cur_code').get('value') === ''))))
							{
								_clearRequiredFields(m.getLocalization("FXDefaultErrorMessage"));
							}
						}else{
								if(d.byId("fx-section") && (d.style(d.byId("fx-section"),"display") !== "none"))
								{
									m.animate("wipeOut", d.byId('fx-section'));
								}
								 m.defaultBindTheFXTypes();
							}
					}
			}
		},
	
	  bind : function() {
		  
		  m.connect("maturity_date", 'onChange',function(){			  
				var maturity_date = dj.byId("maturity_date");
				var appl_date = dj.byId("appl_date");
				var comp = m.compareDateFields(appl_date, maturity_date);
			  if(!m.compareDateFields(appl_date, maturity_date)) {
					
					displayMessage = m.getLocalization("maturityDateShouldBeGreater");
					maturity_date.set("state", "Error");
					//dijit.hideTooltip(field.domNode);
					//dijit.showTooltip(displayMessage,field.domNode, 0);
					dj.hideTooltip(maturity_date.domNode);
					dj.showTooltip(displayMessage,maturity_date.domNode, 0);
					matCheck = true;
				
				}	
		  });
		 //validate transfer amount should be greater than zero
		  m.connect('maturity_date_term_code', 'onChange', function(){
			    var tenor_term_code;
				var matCode = dj.byId("maturity_date_term_code").get("value");
				var matDate = d.byId("maturity_date_row");
				var matTermCode = d.byId("tenor_term_code_row");
				if(matCode === 'Term'){
					m.animate("fadeIn",matTermCode);
					m.animate("fadeOut",matDate);
					m.toggleRequired("maturity_date",false);
					m.toggleRequired("tenor_term_code",false);
					dj.byId("maturity_date").reset();
				}else if(matCode === 'Maturity'){
					m.animate("fadeOut",matTermCode);
					m.animate("fadeIn",matDate);
					m.toggleRequired("maturity_date",false);
					m.toggleRequired("tenor_term_code",false);
					dj.byId("tenor_term_code").set("value","");
					_fncValidCurrencies(dj.byId('td_type').get('value'),1);
					
					
					
				}else{
					m.animate("fadeOut",matTermCode);
					m.animate("fadeOut",matDate);
					m.toggleRequired("maturity_date",false);
					m.toggleRequired("tenor_term_code",false);
				}
		  });
		  
		  
		  
		  m.connect('td_cur_code','onChange',_validateCurrency);
//		  m.setValidation('td_cur_code',m.validateCurrency);
		  
		  
		  if(dj.byId('tnxId') && dj.byId('tnxId').getValue() === '01' ){
			  m.connect('tenor_term_code', 'onChange', function(){
				  _clearFields();
				_fncDisplayOrHideInterestLink();
			  });
			  m.connect('td_cur_code', 'onChange', function(){
				m.setCurrency(this, ['td_amt']);
				_clearFields();
				_fncDisplayOrHideInterestLink();
			  });
			  m.connect('td_amt', 'onBlur', function(){
				m.setTnxAmt(this.get('value'));
				_clearFields();
				_fncDisplayOrHideInterestLink();
			  });
//			  m.connect('credit_act_name', 'onChange', function(){
//				  _clearFields();
//				  _fncDisplayOrHideInterestLink();
//			  });			 
//			  m.connect('maturity_instruction', 'onChange', function(){
//				  _clearFields();
//				  _fncDisplayOrHideInterestLink();
//			  });
//			  
//			  m.connect('applicant_act_name', 'onChange', function(){
//			      _clearFields();
//			      _fncDisplayOrHideInterestLink();
//			      if(m._config.fxParamData && m._config.fxParamData[m._config.productCode].fxParametersData.isFXEnabled === 'Y')
//			      {
//			       _loadFX();
//			      }
//			     });
		  }
		  m.connect("entity", "onClick", m.validateRequiredField);
//		  m.connect("applicant_act_name", "onClick", m.validateRequiredField);
//		  m.connect("credit_act_name", "onClick", m.validateRequiredField);
		 
		  
//		  m.connect("entity", "onChange", function() {
//			  if(dj.byId("tnx_type_code"))
//			  {
//				  if(dj.byId("tnx_type_code").get("value") === '01')
//				  {
//					  dj.byId('applicant_act_no').set('value', '');
//					  dj.byId('applicant_act_name').set('value', '');
//					  dj.byId('applicant_act_cur_code').set('value', '');
//					  dj.byId('applicant_act_description').set('value', '');
//					  dj.byId('applicant_act_pab').set('value', '');
//					  
//					  dj.byId('placement_act_no').set('value', '');
//					  dj.byId('placement_act_name').set('value', '');
//					  dj.byId('placement_act_cur_code').set('value', '');
//					  dj.byId('placement_act_description').set('value', '');
//					  dj.byId('placement_act_pab').set('value', '');
//				  }
//					
//				 	dj.byId('credit_act_no').set('value', '');
//					dj.byId('credit_act_name').set('value', '');
//					dj.byId('credit_act_cur_code').set('value', '');
//					dj.byId('credit_act_description').set('value', '');
//					dj.byId('credit_act_pab').set('value', '');
//					
//			  }
//		  });
		  /*
		  if(dj.byId('input_td_amt')){
			  m.connect('input_td_amt', 'onChange', function() {
				  var td_amt_fk = dijit.byId('input_td_amt').get('value');
				  console.log(dijit.byId('input_td_amt').get('value'));
				  _setFieldValue("td_amt",td_amt_fk);
				  //dj.byId('td_amt').set('value',td_amt_fk);
			  });
		  }
		  */
		 if(dj.byId('td_type')){
		  m.connect('td_type', 'onChange', function() {
			  var placement = d.byId('placment-div');
				if (dj.byId('td_type') && dj.byId('td_type').get('value') !== '')
				{
					var depositType = dijit.byId('td_type').get('value');
					_fncTenorForSelectedDeposit(depositType);
					_fncMaturityInstForSelectedDeposit(depositType);
					_fncMandatoryFlagForSelectedMaturityInst(depositType);
					if(dj.byId('placement_act_name'))
					{
						if(dj.byId('placement_account_enabled')&& dj.byId('placement_account_enabled').get('value') === 'Y')
							{
						m.animate('fadeIn', placement, function(){});
							}
						else
							{
							m.animate('fadeOut', placement, function(){});
							}
					}
					_fncValidCurrencies(dj.byId('td_type').get('value'),1);
				 }
//				 else
//				 {
//						if(dj.byId('placement_act_name'))
//						{
//							dj.byId('placement_act_name').set('value', '');
//							if(dj.byId('placement_account_enabled')&& dj.byId('placement_account_enabled').get('value') === 'Y')
//							{
//						m.animate('fadeIn', placement, function(){});
//							}
//						else
//							{
//							m.animate('fadeOut', placement, function(){});
//							}
//				 		}
//			 	 }
			});
		 }else if(dj.byId('selected_td_type') && dj.byId('selected_td_type').get('value') !== ''){
			 var depositType = dj.byId('selected_td_type').get('value');
			 _fncMaturityInstForSelectedDeposit(depositType);
			 _fncMandatoryFlagForSelectedMaturityInst(depositType);
		 }
		  if(dj.byId('selected_td_type') && dj.byId('selected_td_type').get('value') === '' && dj.byId('tenor_term_code') === undefined){			 
			 dj.byId('selected_td_type').set("value","*");
			 var depositType1 = dj.byId('selected_td_type').get('value');
			 _fncMaturityInstForSelectedDeposit(depositType1);
			 _fncMandatoryFlagForSelectedMaturityInst(depositType1);
		 }
		 if(dj.byId('tenor_term_code')){
			 m.connect('tenor_term_code', 'onChange', function() {
					if (dj.byId('td_type') && dj.byId('td_type').get('value')!== '' && dj.byId('tenor_term_code') && dj.byId('tenor_term_code').get('value') !== '') {
						_fncValidCurrencies(dj.byId('td_type').get('value'), dijit.byId('tenor_term_code'));
					}
				});
		 }

		 if(m._config.fxParamData && m._config.fxParamData[m._config.subProductCode].isFXEnabled === 'Y'){
				//Start FX Actions
				m.connect('td_cur_code', 'onChange', function(){
					m.setCurrency(this, ['td_amt']);
					if(dj.byId('td_cur_code').get('value') !== '' && !isNaN(dj.byId('td_amt').get('value'))){
							if(dj.byId('selected_td_cur') && dj.byId('selected_td_cur').get("value")!== dj.byId('td_cur_code').get('value'))
							{
								m.fireFXAction();
								dj.byId('selected_td_cur').set("value","");
							}
					}else{
						if(d.byId("fx-section") && (d.style(d.byId("fx-section"),"display") !== "none"))
						{
							m.animate("wipeOut", d.byId('fx-section'));
						}
						m.defaultBindTheFXTypes();
					}
				});
				m.connect('td_amt', 'onBlur', function(){
					m.setTnxAmt(this.get('value'));
					_loadFX();
				});
				
				 m.connect('fx_rates_type_2', 'onChange', function(){
					 
					 if(dj.byId("fx_rates_type_2").get("checked"))
						 {
							 
							m.animate("wipeIn", d.byId('equivalent-contract-amt'));
							_getFXRate();							
							 if(dj.byId("contract_cur_code"))
							 {
							 	dj.byId("contract_cur_code").set("value",dj.byId('applicant_act_cur_code').get("value"));								
								
							 }
						 }
					 else
						 {
						 	m.animate("wipeOut", d.byId('equivalent-contract-amt'));
						 	if(dj.byId("contract_cur_code"))
						 	{
						 		dj.byId("contract_cur_code").set("value","");
						 	}
						 	dj.byId("fx_rate_custom").set("value","");
							dj.byId("fx_dealer_name").set("value","");
						 }
					 if(dj.byId("interest"))
					 {
						 dj.byId("interest").reset();
					 }
					 if(dj.byId("display_interest"))
					 {
					 	dj.byId("display_interest").reset();
				 	 }
					 if(dj.byId("contract_amt"))
					 {
						 dj.byId("contract_amt").reset();
					 }
					 if(dj.byId('fx_total_utilise_amt'))
					 {
				 		dj.byId('fx_total_utilise_amt').reset();	
				 	 }
				 });
							
				 m.connect('contract_amt','onChange', function(){
					 if(dj.byId("contract_cur_code"))
						 {
						 	dj.byId("contract_cur_code").set("value",dj.byId('applicant_act_cur_code').get("value"));
						 }
				 });
				 m.setCurrency(dj.byId('applicant_act_cur_code'), ['contract_amt']);
				 m.connect('contract_amt','onChange',function(){				
				 if(dj.byId('fx_total_utilise_cur_code'))
			 		{					 
					 	dj.byId('fx_total_utilise_cur_code').set('value',dj.byId('contract_cur_code').get('value'));
			 		}
				 if(dj.byId('fx_total_utilise_amt'))
			 		{
					 dj.byId('fx_total_utilise_amt').set('value',dj.byId('contract_amt').get('value'));
			 		}
				 });
		}
		 
//		 m.connect("maturity_instruction", "onChange", function(){
//			 var instType = dj.byId("maturity_instruction").get("value");
//			 if(dj.byId("maturity_mandatory") && dj.byId("maturity_mandatory").store)
//			 {
//				 for(var i=0;i<dj.byId("maturity_mandatory").store._arrayOfAllItems.length;i++)
//				 {
//					 if(dj.byId("maturity_mandatory").store._arrayOfAllItems[i].id[0] === instType)
//					 {
//						 if(dj.byId("maturity_mandatory").store._arrayOfAllItems[i].name[0]==="Y" && dj.byId("credit_act_name"))
//						 {
//							 if((!m._config.preSelectedAccExist) && dj.byId("tnx_type_code") && dj.byId("tnx_type_code").get("value") !== '03')
//							 {
//								 dj.byId("credit_act_name").set("value",dj.byId("applicant_act_name").get("value"));
//								 dj.byId("credit_act_no").set("value",dj.byId("applicant_act_no").get("value"));
//								 dj.byId("credit_act_cur_code").set("value",dj.byId("applicant_act_cur_code").get("value"));
//							 }
//
//							 dj.byId("credit_img").set("disabled",false);
//							 m.toggleRequired("credit_act_name", true);
//
//							 m._config.preSelectedAccExist = false;
//							 return;
//						 }
//						 else
//						 {
//							 if(dj.byId("credit_act_name"))
//							 {
//								 m.toggleRequired("credit_act_name", false);
//								 if((!m._config.preSelectedAccExist) && dj.byId('credit_act_name').get("value") === dj.byId("applicant_act_name").get("value"))
//								 {
//									 dj.byId('credit_act_name').set('value', '');
//								 }
//								 dj.byId("credit_img").set("disabled",false);
//
//								 m._config.preSelectedAccExist = false;
//								 return;
//							 }
//						 }								
//					 }
//				 }
//			 }
//
//		 });
//		 
//		 m.connect('applicant_act_name', 'onChange', function(){
//			  if(dj.byId('applicant_act_name').get('value') && dj.byId('applicant_act_name').get('value') !== '' && dj.byId("maturity_instruction") && 
//					  (dj.byId("maturity_instruction").get("value") === 'D' || dj.byId("maturity_instruction").get("value") === 'X') && 
//					  dj.byId("credit_act_name") )
//			  {
//	 			dj.byId("credit_act_name").set("value",dj.byId("applicant_act_name").get("value"));
//	 			dj.byId("credit_img").set("disabled",true);
//			  }
//		  });
	  },

	  onFormLoad : function() {
		  var typeItems 	= [],
		      typeValues 	= [],
		      emptyFlag 	= true,
			  depositTypes = "",
			  tempDepositType = "",
			  tempMaturityType = "",
			  tempCurType = "",
			  timeoutInMs = -1,
			  setter = "",
			  issuingBankCustRef = "",
			  issuingBankAbbvName = "";
			  
			  
			var matCode = dj.byId("maturity_date_term_code").get("value");
			var matDate = d.byId("maturity_date_row");
			var matTermCode = d.byId("tenor_term_code_row");
			if(matCode === 'Term'){
				m.animate("fadeIn",matTermCode);
				m.animate("fadeOut",matDate);
				m.toggleRequired("maturity_date",false);
			}else if (matCode ==='Maturity'){
				m.animate("fadeOut",matTermCode);
				m.animate("fadeIn",matDate);
				m.toggleRequired("maturity_date",false);
			}else{
				m.animate("fadeOut",matTermCode);
				m.animate("fadeOut",matDate);
				m.toggleRequired("maturity_date",false);
				
			}
			
		  
		  if(dj.byId('tnxId') && dj.byId('tnxId').getValue() === '01' ){
		     issuingBankAbbvName = dj.byId("issuing_bank_abbv_name");
			 if(issuingBankAbbvName)
			 {
				issuingBankAbbvName.onChange();
			 }
			 issuingBankCustRef = dj.byId("issuing_bank_customer_reference");
			 if(issuingBankCustRef)
			 {
				issuingBankCustRef.onChange();
			 }
		
		  _fncDisplayOrHideInterestLink();	
		  
		  m.setCurrency(dj.byId('td_cur_code'), ['td_amt']);
		  }
		  if(dj.byId('td_type')){
			  depositTypes = dj.byId('td_type');
		  
			  depositTypes.store = null;
			  
			  m.setCurrency(dj.byId('td_cur_code'), ['td_amt']);
			  
			  var newindex = 0;
			  dojo.forEach(misys._config.depositTypes,function(depositType, index){
				  if(depositType && depositType.indexOf(','))
				  {
					  var depType = depositType.split(',');
					  typeItems[newindex] = depType[0];
					  typeValues[newindex] = depType[1];
					  newindex++;
				  }
			  });
		  
		  if(dj.byId('td_type')){
			 jsonData = {"identifier" :"id", "label" : "name","items" : []};
			 productStore = new dojo.data.ItemFileWriteStore( {data : jsonData });
			 
			 for(var j = 0; j < typeItems.length; j++){
				 productStore.newItem( {"id" : typeItems[j], "name" :typeValues[j]});
			 }
			 depositTypes.store = productStore;
			 if(dj.byId('selected_td_type') && !('S' + dj.byId('selected_td_type').get('value') === 'S')){
				 tempDepositType = dj.byId('selected_td_type').get('value');
				 dj.byId('td_type').set('value', tempDepositType);
				 
				 if((dj.byId('selected_tenor_type') && !('S' + dj.byId('selected_tenor_type').get('value') === 'S'))){
					 tempTenorType = dj.byId('selected_tenor_type').get('value');
					 _fncTenorForSelectedDeposit(tempDepositType);
					  setter = function() {
						  dj.byId('tenor_term_code').set('value', tempTenorType);
					  };
					  timeoutInMs = 1000;
					  setTimeout(setter, timeoutInMs);
				 }
				 if((dj.byId('selected_td_cur') && !('S' + dj.byId('selected_td_cur').get('value') === 'S'))){
					 tempCurType = dj.byId('selected_td_cur').get('value');
					 tempDepositType = dj.byId('selected_td_type').get('value');
					 tempTenorType = dj.byId('selected_tenor_type').get('value');
					 _fncValidCurrencies(tempDepositType, tempTenorType);
					  dj.byId('td_cur_code').set('value', tempCurType);					 
				 }
				 
				 if((dj.byId('selected_maturity_type') && !('S' + dj.byId('selected_maturity_type').get('value') === 'S'))){
					 tempMaturityType = dj.byId('selected_maturity_type').get('value');
					 if(dj.byId('maturity_instruction')){
					     _fncMaturityInstForSelectedDeposit(tempDepositType);
					     _fncMandatoryFlagForSelectedMaturityInst(tempDepositType);
					     setter = function() {
					    	 dj.byId('maturity_instruction').set('value', tempMaturityType);
						 };
						 timeoutInMs = 1000;
						 setTimeout(setter, timeoutInMs);
					}
				 }
			 }
			 else{
				 depositTypes.set("displayedValue","");
			 }
		  }
		  }else if(dj.byId('selected_td_type') && dj.byId('maturity_instruction') && 
				   (dj.byId('selected_maturity_type').get('value') !== '' || dj.byId('selected_td_type').get("value") !== '')){
				  tempMaturityType = dj.byId('selected_maturity_type').get('value');
				  if(!tempMaturityType || tempMaturityType ==='')
				  {
					  tempMaturityType = dj.byId('selected_td_type').get("value"); 
				  }
				  if(dj.byId('maturity_instruction')){
					     //_fncMaturityInstForSelectedDeposit(tempDepositType);
					     setter = function() {
					    	 dj.byId('maturity_instruction').set('value', tempMaturityType);
						 };
						 timeoutInMs = 1000;
						 setTimeout(setter, timeoutInMs);
					}
		 }
		 if(dj.byId('placement_act_name')){
			 var placement = d.byId('placment-div');
			 if((dj.byId('td_type') && dj.byId('td_type').getValue() !== '')&&(dj.byId('placement_account_enabled')&& dj.byId('placement_account_enabled').get('value')==='Y')){
			     m.animate('fadeIn', placement, function(){});
			 }else{
			     m.animate('fadeOut', placement, function(){});
			 }
		 }
		
			if(m._config.fxParamData && m._config.productCode && m._config.productCode !== '')
			{
				m.initializeFX(m._config.subProductCode);
				if(dj.byId('applicant_act_cur_code') && dj.byId('applicant_act_cur_code').get('value') !== '' && dj.byId('selected_td_cur') && dj.byId('selected_td_cur').get('value') !== '' && dj.byId('applicant_act_cur_code').get('value')!== dj.byId('selected_td_cur').get('value') && !isNaN(dj.byId("td_amt").get("value")))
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
				m.animate('fadeOut', fxMsgType);
			}
			
			//hide fx section by default
			if(d.byId("fx-section"))
			{
				//show fx section if previously enabled (in case of draft)
				if((dj.byId("fx_exchange_rate_cur_code") && dj.byId("fx_exchange_rate_cur_code").get("value")!== "")|| (dj.byId("fx_total_utilise_cur_code") && dj.byId("fx_total_utilise_cur_code").get("value")!== ""))
				{					
					_showFXSection();	
					if((dj.byId("fx_rates_type"))&&(dj.byId("fx_rates_type").get("value") === "02"))
						{
							_fncDisplayOrHideEquivalentContractRate();
						}
				}
				else
				{
					d.style("fx-section","display","none");
				}				
			}
			if(d.byId('totalUtiliseDiv'))
			{
				  m.animate("wipeOut", d.byId('totalUtiliseDiv'));
			}
			
			m._config.preSelectedAccExist = (dj.byId('credit_act_name') && dj.byId('credit_act_name').get('value') !== "")? true : false;
			
	  },
	  
	  beforeSaveValidations : function(){
	      var entity = dj.byId("entity") ;
	      if(entity && entity.get("value")=== "")
          {
                  return false;
          }
          else
          {
                  return true;
          }
      },
	  
	  beforeSubmitValidations : function(){
		  if(dj.byId('fx_rates_type_2') && dj.byId('fx_rates_type_2').get('checked') && 
				  dj.byId("fx_contract_nbr_1") && dj.byId("fx_contract_nbr_1").get("value")==="")
			{
			  dj.byId("fx_contract_nbr_1").focus();
			  return false;
			}	
		  if(dj.byId("td_amt") && !m.validateAmount((dj.byId("td_amt"))?dj.byId("td_amt"):0))
			{
				m._config.onSubmitErrorMsg =  m.getLocalization("amountcannotzero");
				dj.byId("td_amt").set("value","");
				return false;
			}
		    var maturity_date = dj.byId("maturity_date");
			var appl_date = dj.byId("appl_date");
			var comp = m.compareDateFields(appl_date, maturity_date);
		  if(!m.compareDateFields(appl_date, maturity_date)) {
				
				displayMessage = m.getLocalization("maturityDateShouldBeGreater");
				maturity_date.set("state", "Error");
				//dijit.hideTooltip(field.domNode);
				//dijit.showTooltip(displayMessage,field.domNode, 0);
				dj.hideTooltip(maturity_date.domNode);
				dj.showTooltip(displayMessage,maturity_date.domNode, 0);
				return false;
			
			}	
		  /*
		   * if(dj.byId('input_td_amt')){
				  var td_amt_fk = dijit.byId('input_td_amt').get('value');
				  alert("INPUT_TD_AMT = "+td_amt_fk);
				  console.log(dijit.byId('input_td_amt').get('value'));
				  _setFieldValue("td_amt",td_amt_fk);
				  var td_amt_fk1 = dijit.byId('td_amt').get('value');
				  alert("TD_AMT = "+td_amt_fk1);
				  //dj.byId('td_amt').set('value',td_amt_fk);
		  }*/
		  return true;
	  }
	});
	
	// Setup the XML transform function
	m._config = m._config || {};
	d.mixin(m._config, {
		preSelectedAccExist : false,
		xmlTransform : function(/*String*/ xml) {
				// Setup the root of the XML string
				var xmlRoot = m._config.xmlTagName,
				transformedXml = xmlRoot ? ["<", xmlRoot, ">"] : [],
				tdXMLStart = "<td_tnx_record>",
				tdXMLEnd   = "</td_tnx_record>",
				maturityInstructionType = "",
				subTDXML	= "",
				selectedIndex = -1,
				maturityCodes = [], 
				maturityDesc  = [], 
				depositType   = "", 
				selectedValue = "",
				selectedTenor = "",
				tenorNumber   = -1,
				tenorCode     = "",
				selectedTenorArray = [];
						
				/*
				 * Add additional tags, only in case of term deposit transaction.
				 * Else pass the input xml, without modification. (Ex : for create phrase from popup.)
				 */
				if(xml.indexOf(tdXMLStart) !== -1)
				{
						subTDXML = xml.substring(tdXMLStart.length,(xml.length-tdXMLEnd.length));
						transformedXml.push(subTDXML);
		
						if(dj.byId("maturity_instruction") && dj.byId("maturity_instruction").get('value') !== '' && dj.byId('td_type') && !('S' + dj.byId('td_type').get('value') === 'S')){
								maturityInstructionType = dj.byId("maturity_instruction").get("value");
								 depositType = dijit.byId('td_type').get('value');
								 maturityCodes = misys._config.maturityCodes[depositType];
								 maturityDesc = misys._config.maturityCodesDescription[depositType];
								 for(var i =0; i< maturityCodes.length ; i++)
								 {
									  if(maturityInstructionType === maturityCodes[i])
									  {
										  selectedIndex = i; 
										  break;
									  }
								 }
								  transformedXml.push("<maturity_instruction>",maturityInstructionType,"</maturity_instruction>");
								  selectedValue = maturityDesc[selectedIndex];
								  transformedXml.push("<maturity_instruction_name>",selectedValue,"</maturity_instruction_name>");
							}
						else if(dj.byId("maturity_instruction") && dj.byId("maturity_instruction").get('value') !== '' && !dj.byId('td_type')){
							maturityInstructionType = dj.byId("maturity_instruction").get("value");
							if(dj.byId('selected_td_type')){
							depositType = dj.byId('selected_td_type').get('value');
							 
							 maturityCodes = misys._config.maturityCodes[depositType];
							 maturityDesc = misys._config.maturityCodesDescription[depositType];
							 for(var j =0; j< maturityCodes.length ; j++)
							 {
								  if(maturityInstructionType === maturityCodes[j])
								  {
									  selectedIndex = j; 
									  break;
								  }
							 }
							  transformedXml.push("<maturity_instruction>",maturityInstructionType,"</maturity_instruction>");
							  selectedValue = maturityDesc[selectedIndex];
							  transformedXml.push("<maturity_instruction_name>",selectedValue,"</maturity_instruction_name>");
							  if(dj.byId("tnx_type_code") && dj.byId("tnx_type_code").get("value") === '03')
							  {
								  transformedXml.push("<td_type>",depositType,"</td_type>");
							  }
							}
						}
						
						
						if(dj.byId('tenor_term_code') && dj.byId('tenor_term_code').get('value') !== '' && dj.byId('td_type') && !('S' + dj.byId('td_type').get('value') === 'S')){
							selectedTenor = dj.byId('tenor_term_code').get('value');
							selectedTenorArray = selectedTenor.split('_');
							tenorNumber = selectedTenorArray[0];
							tenorCode = selectedTenorArray[1];
							transformedXml.push("<value_date_term_number>",tenorNumber,"</value_date_term_number>");
							selectedValue = maturityDesc[selectedIndex];
							transformedXml.push("<value_date_term_code>",tenorCode,"</value_date_term_code>");
						}
						if(xmlRoot) {
							transformedXml.push("</", xmlRoot, ">");
						}
						return transformedXml.join("");
				}
				else{
					return xml;
				}
		}
	});
	
	d.mixin(m._config, {		
		initReAuthParams : function(){	
			
			var reAuthParams = { 	productCode : 'TD',
			         				subProductCode : '',
			        				transactionTypeCode : '01',
			        				entity : dj.byId("entity") ? dj.byId("entity").get("value") : "",			        				
			        				currency : dj.byId("td_cur_code") ? dj.byId("td_cur_code").get("value") : "",
			        				amount : dj.byId("td_amt") ? m.trimAmount(dj.byId("td_amt").get("value")): "",
			        				
			        				es_field1 : dj.byId("td_amt") ? m.trimAmount(dj.byId("td_amt").get("value")): "",
			        				es_field2 : ''
								  };
			return reAuthParams;
		}
	});
	
})(dojo, dijit, misys);//Including the client specific implementation
       dojo.require('misys.client.binding.cash.create_td_cstd_client');