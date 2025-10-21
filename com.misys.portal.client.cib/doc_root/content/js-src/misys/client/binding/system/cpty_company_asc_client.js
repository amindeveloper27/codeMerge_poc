dojo.provide('misys.client.binding.system.cpty_company_asc_client');
(function(/*Dojo*/d, /*Dijit*/dj, /*Misys*/m) {
'use strict'; // ECMA5 Strict Mode

	function _hideFields()
	{	
		var cptyCsompanyAscFieldsDiv = d.byId("cpty_cust_div");
		if (cptyCsompanyAscFieldsDiv)
		{
			m.animate("fadeOut", cptyCsompanyAscFieldsDiv);	
		}	
		dj.byId('cpty_company').set('value','');
		if(dj.byId('conditions_01'))
		{
			dj.byId("conditions_01").set("required",false);
		}
		if(dj.byId('conditions_02'))
		{
			dj.byId("conditions_02").set("required",false);
		}
		if(dj.byId('conditions_03'))
		{
			dj.byId("conditions_03").set("required",false);
		}
		if(dj.byId('conditions_04'))
		{
			dj.byId("conditions_04").set("required",false);
		}
		if(dj.byId('conditions_05'))
		{
			dj.byId("conditions_05").set("required",false);
		}
		if(dj.byId('conditions_06'))
		{
			dj.byId("conditions_06").set("required",false);
		}
	}

})(dojo, dijit, misys);