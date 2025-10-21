dojo.provide('misys.client.binding.cash.create_pi_client');
(function(/*Dojo*/d, /*Dijit*/dj, /*Misys*/m) {
'use strict'; // ECMA5 Strict Mode

	function _validatePaymentDetails() {
		var response = true;
		var charReg = /^[a-zA-Z0-9 :\,\/\\\\\\\\?.+()\r\n-]*$/;
		var inputVal;
		var text;
		if (dj.byId("narrative_additional_instructions")) {
			text = dj.byId("narrative_additional_instructions");
			inputVal = text.get("value");
		}
	
		if (!charReg.test(inputVal)) {
			var displayMessage = "";
			text.set("state", "Error");
			displayMessage = m.getLocalization("specialCharacterNotAllowed");
			dj.hideTooltip(text.domNode);
			dj.showTooltip(displayMessage, text.domNode, 0);
			response = false;
	
		}
		return response;
	}
	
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

	function _deliveryModeChangeHandler() {
		if(dj.byId("adv_send_mode")){
			if (dj.byId("adv_send_mode").get("value") === '08') {
			
				d.style("delivery_mode_08_div", "display", "block");
				d.style("delivery_mode_09_div", "display", "none"); 
				m.toggleFields(false,null,['mailing_other_name_address','mailing_other_postal_code','mailing_other_country']);
				m.toggleFields(true,null,['collecting_bank_code', 'collecting_branch_code']);
				
				dj.byId("collecting_bank_code").set("readOnly",true);
				dj.byId("collecting_branch_code").set("readOnly",true);
				dj.byId("collectors_name").set("readOnly",false);
				dj.byId("collectors_id").set("readOnly",false);
				dj.byId("collectors_name").set("required",true);
				dj.byId("collectors_id").set("required",true);
				dj.byId("collectors_name").set("disabled",false);
				dj.byId("collectors_id").set("disabled",false);
			} 
			else if(dj.byId("adv_send_mode").get("value") === '09') {
				
				d.style("delivery_mode_09_div", "display", "block");
				d.style("delivery_mode_08_div", "display", "none"); 
				m.toggleFields(false,null,['collecting_bank_code', 'collecting_branch_code', 'collectors_name','collectors_id']);
				m.toggleFields(true,null,['mailing_other_name_address','mailing_other_postal_code','mailing_other_country']);
				
			} 
			else {
				d.style("delivery_mode_08_div", "display", "none"); 
				d.style("delivery_mode_09_div", "display", "none"); 
				m.toggleFields(false,null,['collecting_bank_code', 'collecting_branch_code', 'collectors_name','collectors_id','mailing_other_name_address','mailing_other_postal_code','mailing_other_country']);
			} 
		}
	}


	d.mixin(m, {
	    client : {
	    	
	    	prepareScreen : function(){
	    		setValueDate();
	    	},
	    	connectEventHandlers : function() {
	    		
				m.connect("narrative_additional_instructions", "onChange", _validatePaymentDetails);
	    	},
	    	
	    	beforeSubmitValidations : function()
			{
	    		var paymentDetail = _validatePaymentDetails();
				if(!paymentDetail)
				{
					 return paymentDetail;
				}
				return true;
			}
	    }
	});

})(dojo, dijit, misys);