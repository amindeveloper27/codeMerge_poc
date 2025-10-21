/*
	Copyright (c) 2004-2011, The Dojo Foundation All Rights Reserved.
	Available via Academic Free License >= 2.1 OR the modified BSD license.
	see: http://dojotoolkit.org/license for details
*/


if(!dojo._hasResource["misys.client.binding.vasco.vasco_register_step_two"]){dojo._hasResource["misys.client.binding.vasco.vasco_register_step_two"]=true;dojo.provide("misys.client.binding.vasco.vasco_register_step_two");dojo.require("dojo.parser");dojo.require("dijit.form.FilteringSelect");dojo.require("misys.validation.common");dojo.require("dijit.form.Form");dojo.require("dijit.form.Button");dojo.require("dijit.form.TextBox");dojo.require("dijit.form.ValidationTextBox");dojo.require("dijit.form.CheckBox");dojo.require("dojo._base.json");dojo.require("misys.form.common");dojo.require("misys.validation.login");dojo.require("misys.validation.password");(function(d,dj,m){d.mixin(m,{bind:function(){m.connect("vasco_OTP","onBlur",function(){dj.byId("vasco_OTP_web").set("value",this.get("value"));});m.connect("vasco_finger_print","onBlur",function(){dj.byId("vasco_finger_print_web").set("value",this.get("value"));});},beforeSubmitValidations:function(){if(dj.byId("vasco_token_web").get("value")==="SOFT_TOKEN"){if(dj.byId("vasco_finger_print").get("value")===""){return false;}}else{if(dj.byId("vasco_OTP").get("value")===""){return false;}}}});})(dojo,dijit,misys);}