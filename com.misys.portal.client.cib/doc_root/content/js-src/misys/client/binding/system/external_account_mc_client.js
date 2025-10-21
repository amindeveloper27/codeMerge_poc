dojo.provide('misys.client.binding.system.external_account_mc_client');
(function(/*Dojo*/d, /*Dijit*/dj, /*Misys*/m) {
'use strict'; // ECMA5 Strict Mode

d.mixin(m, {
    client : {
    	
		connectEventHandlers : function() {
	
			m.connect("acct_name", "onBlur", function(){
				var check = "N";
				var iban_account = dj.byId("acct_name").get("value");
				var ibanfield = dj.byId("acct_name");
				var AcType = dj.byId("format");
				
				var displayMessage = null;
				if(!iban_account == ''){
					if(!m.isIBAN(iban_account) && AcType.get("value") === "02" ) {
						ibanfield.focus();
						displayMessage = m.getLocalization("InvalidIBANNo");
						ibanfield.set("state","Error");
						dj.hideTooltip(ibanfield.domNode);
						dj.showTooltip(displayMessage,ibanfield.domNode,0);
					}
				}
			});
		}
	}
});

})(dojo, dijit, misys);