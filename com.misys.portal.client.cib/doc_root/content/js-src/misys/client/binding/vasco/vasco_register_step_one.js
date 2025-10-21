dojo.provide("misys.client.binding.vasco.vasco_register_step_one");
/*
 -----------------------------------------------------------------------------
 Scripts for the login page.
 
 Note: the function fncFormSpecificValidation is required

 Copyright (c) 2000-2016 Misys (http://www.misys.com),
 All Rights Reserved. 

 version:   1.0
 date:      10/09/16
 -----------------------------------------------------------------------------
*/

dojo.require("dojo.parser");
dojo.require("dijit.form.FilteringSelect");
dojo.require("misys.validation.common");
dojo.require("dijit.form.Form");
dojo.require("dijit.form.Button");
dojo.require("dijit.form.TextBox");
dojo.require("dijit.form.ValidationTextBox");
dojo.require("dijit.form.CheckBox");
dojo.require("dojo._base.json");
dojo.require("misys.form.common");
dojo.require("misys.validation.login");
dojo.require("misys.validation.password");

(function(/*Dojo*/ d, /*Dijit*/dj, /*Misys*/m){
	
	"use strict"; // ECMA5 Strict Mode

	d.mixin(m, {
		bind : function() {
			//m.setValidation("vasco_token_reg_step_one", _ValidateInfoFromVASCO)
			//m.connect("submit", "onClick", _ValidateInfoFromVASCO);
			m.connect("vasco_primary_key", "onBlur", function(){
				dj.byId("vasco_primary_key_web").set("value",this.get("value"));
			});
			m.connect("vasco_serial_number", "onBlur", function(){
				dj.byId("vasco_serial_number_web").set("value",this.get("value"));
			});
			m.connect("vasco_mobile_number", "onBlur", function(){
				dj.byId("vasco_mobile_number_web").set("value",this.get("value"));
			});
			m.connect("vasco_OTP", "onBlur", function(){
				dj.byId("vasco_OTP_web").set("value",this.get("value"));
			});
		},
		
		beforeSubmitValidations : function(){
			
			if(dj.byId("vasco_primary_key").get("value") === "")
			{
				return false;
			}
			if(dj.byId("vasco_serial_number").get("value") === "")
			{
				return false;
			}
			if(dj.byId("vasco_mobile_number").get("value") === "")
			{
				return false;
			}
			if(dj.byId("vasco_OTP").get("value") === "")
			{
				return false;
			}

		}
	});
})(dojo, dijit, misys);