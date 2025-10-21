dojo.provide('misys.client.common_client');
(function(/*Dojo*/d, /*Dijit*/dj, /*Misys*/m) {
'use strict'; // ECMA5 Strict Mode

// use 'commonclient' as binding 


dojo.extend(misys.form.SimpleTextarea, {
	// summary:
	//	 Extend the misys.form.SimpleTextarea prototype to include a toXML method
	// description:
	//	 We need to escape the misys.form.SimpleTextarea as it will form part of an XML string.  
	
	toXML : function() {
		var value = this.get("value");
		if(this.id !== "static_text"){
			value = dojo.trim(dojox.html.entities.encode(value,
					dojox.html.entities.html));
		}else if (value !== "" ) {
			value= "<![CDATA[" + dojo.trim(value) + "]]>";
		}
		return value;
	}
});

/**
 * <h4>Summary:</h4>
 * Validates all fields with the swift class against the SWIFT standard.
 * It shows an error message in case validation fails.
 * @method _validateSWIFTFields
 * @return {boolean}
 *  True if field is valid otherwise false
 * 
 */
function _validateSWIFTFields() {
	//  summary:
    //        Validates all fields with the swift class against the SWIFT standard, 
	//        if we have to
	
	// TODO This needs to be refactored
	
	var advSendMode = dj.byId("adv_send_mode");
	var swiftCharError,swiftFieldError,swiftInvalidFirstCharError=false,swiftFieldErrorForTrade=false,swiftAdderessFieldError=false;
	var extendedErrorFields =false;
	var errorFields = false;
	//userType variable contains the company type value:
	//Values 03 or 06 represent a customer user,any other user represents a bank.
	var userType;
	if (document.getElementById("_userType"))
	{
		userType = document.getElementById("_userType").getAttribute('value');
	}
	misys._config = misys._config || {};
	misys._config.swiftRelatedSections = misys._config.swiftRelatedSections || [];
	dojo.mixin(misys._config, {				
	        swiftError : new Array()		       
   		});
	//edit here add new validation on payment details for ft to popup the special char
	if(dj.byId("payment_details_ft"))
	{
	 var ft_field = dj.byId("payment_details_ft") ;
	if(!_hasValidSWIFTChars(ft_field)){
			
			swiftCharError=true;
		} 
	if (swiftCharError)
	  {
	    _validateTabs();
		m._config.onSubmitErrorMsg = m.getLocalization("invalidSWIFTTransactionError");
		return false;
	  }	
	}
	//End
	var isBank = false;
	var isClient = true;
	if(m._config.isBank)
		{
		 if(m._config.isBank === true)
			{
				isBank = true;
				isClient = false;
			}
		 }
	if((advSendMode && advSendMode.get("value") === "01") || m._config.forceSWIFTValidation)
	{
	  if(isClient || ((isBank && misys._config.productCode != 'SR') && (isBank && misys._config.productCode != 'EL')))
	  {
		var invalidFields = [];
		misys._config.swiftRelatedSections.forEach(function(swiftRelatedSection) {
			var nameField = dj.byId(swiftRelatedSection.concat("_name"));
			var addressField = dj.byId(swiftRelatedSection.concat("_address_line_4"));
			if(nameField) {
				if(!_isValidSWIFTFieldSizeErrorForTrade(nameField)){
					//m.showTooltip(m.getLocalization("invalidSWIFTFieldSizeErrorForTrade"), swiftRelatedSection.concat("_name"));
					invalidFields.push(nameField);
					swiftFieldErrorForTrade=true;
					}
				}
			if(addressField && addressField.get("value")!=="") {
				if(isClient || ((isBank && misys._config.productCode != 'SR') && (isBank && misys._config.productCode != 'EL')))
			    {
				//m.showTooltip(m.getLocalization("invalidSWIFTAddressFieldErrorForTrade"), swiftRelatedSection.concat("_address_line_4"));
				invalidFields.push(addressField);
				swiftAdderessFieldError=true;
				}
			}
		  }
		);

		d.query(_SWIFTFieldSelector).forEach(function(node){
			var field = dj.byId(node.getAttribute("widgetid"));
			var ProductCodeValue =  misys._config.productCode;
			var is798 = dj.byId("is798") ? dj.byId("is798").get("value") : "";
			m._config.is798 = is798;
			if((field && field.id != 'cust_ref_id') || (field && field.id == 'cust_ref_id' && misys._config.is798 == 'Y')) {
				field.onBlur(field);
				if(!_isValidSWIFTTextarea(field) && !(ProductCodeValue != 'LC' || ProductCodeValue != 'SI' || ProductCodeValue != 'EL' || ProductCodeValue != 'SR')) {
					m.showTooltip(m.getLocalization("invalidSWIFTFieldSizeError"), node);
					invalidFields.push(field);
					m.connect(field, "onBlur", function(){
						m.setFieldState(this, _isValidSWIFTTextarea(this));
					});
					swiftFieldError=true;
				} else if(!_hasValidSWIFTChars(field) && field.id != 'template_id'){
					invalidFields.push(field);
					m.connect(field, "onBlur", function(){
						m.setFieldState(this, _hasValidSWIFTChars(this));
					});
					swiftCharError=true;
				} else if(m._config.swift2018Enabled && _isExtendedSwiftCharAllowed(node) && !_hasInvalidSWIFTFirstChars(field)){
					invalidFields.push(field);
					m.connect(field, "onBlur", function(){
						m.setFieldState(this, _hasInvalidSWIFTFirstChars(this));
					});
					swiftInvalidFirstCharError=true;
				} else if (!(field.get('required') && (field.get("value") === "" || isNaN(field.get("value")) ))) {
					m.setFieldState(field, true);
				}
			}
		});
		if(invalidFields.length > 0) {
			d.forEach(invalidFields, function(field, index){
				console.debug("[misys.common] The field", field.id, "is in error");
				m.setFieldState(field, false);
				if(m._config.swift2018Enabled && _isExtendedSwiftCharAllowed(field)){
					extendedErrorFields =true;
				}
				else{
					errorFields =true;
				}
				field.invalidMessage = m.getLocalization("invalidSWIFTTransactionError");
				misys._config.swiftError[index] = field.get("id");
			});
		
		  if(swiftFieldError)	
		  {
			  _validateTabs();
	          m._config.onSubmitErrorMsg = m.getLocalization("invalidSWIFTFieldSizeError");
	          return false;
		  }
		  else if(swiftFieldErrorForTrade)	
		  {
			  _validateTabs();
	          m._config.onSubmitErrorMsg = m.getLocalization("invalidSWIFTFieldSizeErrorForTrade");
	          return false;
		  }
		  else if (swiftCharError)
		  {
		    _validateTabs();
		    var errorMsg=m.getLocalization("invalidSWIFTTransactionErrorMsg");
		    if( errorFields && !extendedErrorFields && userType){
		    	errorMsg=errorMsg +m.getLocalization("invalidSWIFTTransactionValidValues");
		    }
		    if( !errorFields && extendedErrorFields && userType){
		    	errorMsg=errorMsg+ m.getLocalization("invalidSWIFTTransactionValidValuesExt");
		    }
		    if( errorFields && extendedErrorFields && userType){
		    	if(userType == '03' || userType == '06'){
		    		errorMsg=errorMsg+ m.getLocalization("invalidSWIFTTransactionValidValuesWithExt");
		    	}else{
		    		errorMsg=errorMsg+ m.getLocalization("invalidSWIFTTransactionValidValuesWithExtBank");
		    	}		    	
		    }
		    m._config.onSubmitErrorMsg =errorMsg;
			return false;
		  }
		  else if(swiftAdderessFieldError)	
		  {
			  _validateTabs();
	          m._config.onSubmitErrorMsg = m.getLocalization("invalidSWIFTAddressFieldErrorForTrade");
	          return false;
		  }
		  else if(swiftInvalidFirstCharError)
		  {
			  _validateTabs();
			  m._config.onSubmitErrorMsg = m.getLocalization("invalidSWIFTFirstCharErrorMsg");
	          return false;
		  }
	   }
    }
  }
	return true;
}

})(dojo, dijit, misys);