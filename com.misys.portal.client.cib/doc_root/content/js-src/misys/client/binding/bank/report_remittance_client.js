dojo.provide('misys.client.binding.bank.report_remittance_client');
(function(/*Dojo*/d, /*Dijit*/dj, /*Misys*/m) {
'use strict'; // ECMA5 Strict Mode

	function _swiftClearIntermediaryBankDetails(){
		
	    var bankFieldsDisabled	=	true;
	    if(dj.byId("intermediary_bank_swift_bic_code").get("value").length ===0)
		{
	    	bankFieldsDisabled=false;
		}
		dj.byId("intermediary_bank_swift_bic_code").set("disabled", false);	
		dj.byId("intermediary_bank_name").set("disabled", bankFieldsDisabled);
		dj.byId("intermediary_bank_address_line_1").set("disabled", bankFieldsDisabled);
		dj.byId("intermediary_bank_address_line_2").set("disabled", bankFieldsDisabled);
		dj.byId("intermediary_bank_dom").set("disabled", bankFieldsDisabled);
		dj.byId("intermediary_bank_country").set("disabled", bankFieldsDisabled);
		if(dj.byId("sub_product_code").get("value") !== "MT103")
		{
			dj.byId("inter_bank_iso_img").set("disabled", false);
		}
		dj.byId("intermediary_bank_country_img").set("disabled", bankFieldsDisabled);
		
	}

	function _populateBeneficiaryClearingCodes() {
		if(dj.byId("beneficiary_bank_clearing_code_desc"))
		{
			var clearingCodeSelectWidget;
			dj.byId("beneficiary_bank_clearing_code_desc").reset();
			clearingCodeSelectWidget = dj.byId('beneficiary_bank_clearing_code_desc');	
			var counCurr, clearingCodesPair, i, j, prefix;
			var clearingCodesCollection = [];
			for(i = 0; i < m._config.countryCcy.length; i++)
			{
				counCurr = m._config.countryCcy[i];
				if(m._config.countryCurrencyPair[counCurr] === "Y")
				{
					if(m._config.clearingCodes[counCurr].length >= 1)
					{					
						for(j= 0; j < m._config.clearingCodes[counCurr].length; j++)
						{
							prefix = m._config.clearingCodes[counCurr][j];
							clearingCodesPair = {"name": m._config.clearingCodesDescription[counCurr][j], "value": prefix};
							clearingCodesCollection.push(clearingCodesPair);							
						}
					} 				
				}
			}
			clearingCodeSelectWidget.store =  new dojo.data.ItemFileReadStore({	data: {	identifier: "value",label: "name",items: clearingCodesCollection}});
			if (dj.byId("beneficiary_bank_clearing_code_desc_no_send").get("value") !== "")
			{
				clearingCodeSelectWidget.set("value", dj.byId("beneficiary_bank_clearing_code_desc_no_send").get("value"));
				dj.byId("beneficiary_bank_clearing_code_desc_no_send").set("value", "");
			}
		}
	}
	function _populateIntermediaryClearingCodes() {
		
		var clearingCodeSelectWidget;
		clearingCodeSelectWidget = dj.byId('intermediary_bank_clearing_code_desc');	
		if(dj.byId("intermediary_bank_clearing_code_desc")){
			dj.byId("intermediary_bank_clearing_code_desc").reset();	
		}
		var counCurr, clearingCodesPair, prefix, i, j;
		var clearingCodesCollection = [];
		if(dj.byId('intermediary_bank_clearing_code_desc'))					
		{
			for(i = 0; i < m._config.countryCcy.length; i++)
			{
				counCurr = m._config.countryCcy[i];
				if(m._config.countryCurrencyPair[counCurr] === "Y")
				{
					if(m._config.clearingCodes[counCurr].length >= 1)
					{					
						for(j= 0; j < m._config.clearingCodes[counCurr].length; j++)
						{
							prefix = m._config.clearingCodes[counCurr][j];
							clearingCodesPair = {"name": m._config.clearingCodesDescription[counCurr][j], "value": prefix};
							clearingCodesCollection.push(clearingCodesPair);							
						}
					} 				
				}
			}
			clearingCodeSelectWidget.store =  new dojo.data.ItemFileReadStore({	data: {	identifier: "value",label: "name",items: clearingCodesCollection}});
			if (dj.byId("intermediary_bank_clearing_code_desc_no_send").get("value") !== "")
			{
				clearingCodeSelectWidget.set("value", dj.byId("intermediary_bank_clearing_code_desc_no_send").get("value"));
				dj.byId("intermediary_bank_clearing_code_desc_no_send").set("value", "");
			}
		}
	}
	function _swiftClearBeneficiaryAddressFields(){
		
	    var bankFieldsDisabled	=	true;
		if(dj.byId("cpty_bank_swift_bic_code").get("value").length ===0)
    	{
	    	bankFieldsDisabled=false;	    	
    	}
		dj.byId("cpty_bank_swift_bic_code").set("disabled", !bankFieldsDisabled);
		m.toggleRequired("cpty_bank_swift_bic_code", bankFieldsDisabled);
		if(dj.byId("cpty_bank_name")){
			dj.byId("cpty_bank_name").set("readOnly", bankFieldsDisabled);
		}
		m.toggleRequired("cpty_bank_name", !bankFieldsDisabled);
		if(dj.byId("cpty_bank_address_line_1")){
			dj.byId("cpty_bank_address_line_1").set("readOnly", bankFieldsDisabled);
		}
		m.toggleRequired("cpty_bank_address_line_1", !bankFieldsDisabled);		
		if(dj.byId("cpty_bank_address_line_2")){
			dj.byId("cpty_bank_address_line_2").set("readOnly", bankFieldsDisabled);
		}
		if(dj.byId("cpty_bank_dom")){
			dj.byId("cpty_bank_dom").set("readOnly", bankFieldsDisabled);
		}
		if(dj.byId("cpty_bank_country")){
			dj.byId("cpty_bank_country").set("readOnly", bankFieldsDisabled);
		}
		m.toggleRequired("cpty_bank_country", !bankFieldsDisabled);
		if(dj.byId("bank_iso_img")){
			dj.byId("bank_iso_img").set("disabled", !bankFieldsDisabled);
		}
	}
	
	d.mixin(m, {
		onFormLoad : function() {
			
			 m.populateReportingStatus();
			
			if(dj.byId("beneficiary_bank_clearing_code_desc")){
				_populateBeneficiaryClearingCodes();
			}
			_populateIntermediaryClearingCodes();
			
			if(dj.byId("cpty_bank_swift_bic_code"))
		    {
				_swiftClearBeneficiaryAddressFields();
		    }
			
			if(dj.byId("ordering_bank_swift_bic_code")){
			
				_swiftClearOrderingAddressFields();
			}
			
			if(dj.byId("ordering_customer_swift_bic_code")){
				_swiftClearOrderingBankDetails();	
			}
			if(dj.byId("intermediary_bank_swift_bic_code")){			
				_swiftClearIntermediaryBankDetails();
			}
			
			m.setApplicantReference();
			//Show Recurring Payment details section and validate start date
			m.showSavedRecurringDetails(false);
			
			if(dj.byId('fx_rates_type_temp') && dj.byId('fx_rates_type_temp').get('value') !== ''){
				if(dj.byId('fx_nbr_contracts') && dj.byId('fx_nbr_contracts').get('value') > 0){
					m.onloadFXActions();
				}
				
			}
		}
	});

})(dojo, dijit, misys);