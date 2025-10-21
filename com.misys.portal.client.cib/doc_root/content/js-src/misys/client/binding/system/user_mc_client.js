dojo.provide('misys.client.binding.system.user_mc_client');
(function(/*Dojo*/d, /*Dijit*/dj, /*Misys*/m) {
'use strict'; // ECMA5 Strict Mode

d.mixin(m, {
    client : {
    	
    	prepareScreen : function(){
			if(dj.byId("appl_date") && (dj.byId("appl_date").get("value") === null || dj.byId("appl_date").get("value") === ""))
			{
				var currentObject = new Date();
				dj.byId("appl_date").set("value",currentObject);
			}
			
			var beneficiaryintermediarybankDiv = d.byId("vasco_div");
			m.animate("fadeOut", beneficiaryintermediarybankDiv);
    	},
    	connectEventHandlers : function() {
    		
			m.setValidation('date_of_birth', function(){
				
				var dob = dj.byId("date_of_birth").get("value");
				var dobObject = new Date(dob);
				var currentObject = new Date();
				var displayMessage = '';
				
				var field= dj.byId("date_of_birth");
				if(dobObject > currentObject)
					{
						field.invalidMessage = m.getLocalization("DOBFutureDate", [field.get("value")]);
						return false;
					}
				return true;
								
				
			});
			
			m.connect('reauth_mode', 'onChange', function(){
				
				if(dijit.byId("vasco_token_reg_step_one").get("value") === "Y")
				{
					dijit.byId("vasco_token_reg_step_one").set("value","N");
				}
				if(dijit.byId("vasco_token_reg_step_two").get("value") === "Y")
				{
					dijit.byId("vasco_token_reg_step_two").set("value","N");
				}
			});

			
    	},
    	
    	beforeSubmitValidations : function()
		 {
    		var valid = true;
    		if(dj.byId("clientSideEncryption"))
			{
				misys.encryptBeforeSubmit();
			}
	    	 if (dj.byId("company_limit_amt_1") && !isNaN(dj.byId("company_limit_amt_1").get("value")))
	    	 {
	    		 if (dj.byId("company_auth_level_1") && dj.byId("company_auth_level_1").get("value") === "")
	    			 {
		
		                m._config.onSubmitErrorMsg = m.getLocalization("Authorizationlevelrequriederror");
						console.debug("Authorization is necessary");
						valid =  false;
                     }
	    	}
	    	//MPS-21955
    	 	 if(dj.byId("legal_country") && dj.byId("legal_no") && dj.byId("legal_type"))
    		 {
		    	if(dj.byId("legal_country").get("value") !== "")
		    	{
		    		 if(dj.byId("legal_no").get("value") === "" || dj.byId("legal_type").get("value") === "")
		    		 {
		    		 	m._config.onSubmitErrorMsg = m.getLocalization("invalidIdNoFieldError");
						console.debug("Invalid Id No. field");
						valid =  false;
		    		 }
		    	 }
		    	if(dj.byId("legal_no").get("value") !== "")
		    	{
		    		 if(dj.byId("legal_country").get("value") === "" || dj.byId("legal_type").get("value") === "")
		    		 {
		    		 	m._config.onSubmitErrorMsg = m.getLocalization("invalidIdNoFieldError");
						console.debug("Invalid Id No. field");
						valid =  false;
		    		 }
		    	 }
		    	if(dj.byId("legal_type").get("value") !== "")
		    	{
		    		 if(dj.byId("legal_country").get("value") === "" || dj.byId("legal_type").get("value") === "")
		    		 {
		    		 	m._config.onSubmitErrorMsg = m.getLocalization("invalidIdNoFieldError");
						console.debug("Invalid Id No. field");
						valid =  false;
		    		 }
		    	 }
    		 }
    		if( dj.byId("date_of_birth")){
			var dob = dj.byId("date_of_birth").get("value");
			var dobObject = new Date(dob);
			var currentObject = new Date();
			var field= dj.byId("date_of_birth");
			
			if(dobObject > currentObject)
			{
				field.focus();
				m._config.onSubmitErrorMsg = m.getLocalization("DOBFutureDate");	
				valid = false;
				displayMessage = m.getLocalization("DOBFutureDate", [field.get("value")]);
                field.set("state", "Error");
                dj.hideTooltip(field.domNode);
                dj.showTooltip(displayMessage,field.domNode, 0);
				
			} 
    		}
      		 if(misys._config.entitlement && misys._config.entitlement.count > 0)
 			{
 				var checked = false;
 				var activeFlag = false;
 				var subsidiaryFlag = false;
 				for(var i=1; i<=misys._config.entitlement.count; i++)
 		 		{	
 					if(dijit.byId("entitlement_id_nosend_".concat(i))) 
 					{
 					var entitlementId = dijit.byId("entitlement_id_nosend_".concat(i)).get('value');
 					var activeFlagValue = dijit.byId("entitlement_valid_flag_nosend_"+entitlementId).get("value");
 					var defaultSubsidiaryValue = dijit.byId("default_subsidiary").get("value");
 					if(subsidiaryCodeList.length > 0) {
 						dijit.byId("subsidiary_code_List").set("value",subsidiaryCodeList);
 					}
 					if(subsidiaryIdList.length > 0) {
 						dijit.byId("subsidiary_id_List").set("value",subsidiaryIdList);
 					}
 						if(activeFlagValue == 'Y' && 
 							dijit.byId("entitlement_flag_nosend_"+entitlementId).checked == true ) 
 						{
 							checked = true;
 						}
 						
 					}
 					if(dijit.byId("entitlement_valid_flag_nosend_"+entitlementId) && activeFlagValue == 'Y') {
 						activeFlag = true;
 					}
 					subsidiaryFlag = false;
 					if((defaultSubsidiaryValue == '' || defaultSubsidiaryValue == undefined)) {
 						subsidiaryFlag = true;
 					}
 				}
 				if(checked == false && activeFlag == true) {
 					m._config.onSubmitErrorMsg = m.getLocalization("invalidCashEntitlementMessage");
 						console.debug("Atleast one entitlement has to be selected");
 						valid =  false;
 				}
 				if(checked == true && activeFlag == true && subsidiaryFlag == true) {
 					m._config.onSubmitErrorMsg = m.getLocalization("invalidCashSubsidiaryMessage");
 						console.debug("Please select a Default subsidiary");
 						valid =  false;
 				}
 				
 			}
			return valid;
		 }
    }
});




})(dojo, dijit, misys);