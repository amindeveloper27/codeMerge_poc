dojo.provide("misys.client.binding.cash.get_history_account");

dojo.require("misys.validation.common");
dojo.require("dijit.form.Form");
dojo.require("dijit.form.Button");
dojo.require("dijit.form.TextBox");
dojo.require("dijit.form.Select");
dojo.require("misys.form.common");

dojo.require("misys.widget.Dialog");
dojo.require("dijit.form.ValidationTextBox");


(function(/*Dojo*/d, /*Dijit*/dj, /*Misys*/m) {
	
	//showing the historical statement iframe
	 
	
	    d.mixin(m, {
	    	
	    	
	    	bind : function() {			
				m.connect("submit", "onClick", m.submit);
			},
			 	
			submit : function ()
			{
							
				var  parser, xmlDoc;
				    	strAccount = dj.byId("account_no").get("value");
				    	
				
				m.xhrPost({
					url 		: misys.getServletURL("/screen/AjaxScreen/action/AccountHistoryWebService") ,
					handleAs 	: "text",
					sync 		: true,
					content 	: { urlParameters : strAccount },
					load : function(response, args)
					{
						parser = new DOMParser();
						xmlDoc = parser.parseFromString(response,"text/xml");
						
						document.getElementById("WebSiteFrame").innerHTML='<iframe height="100%" allowTransparency="true" frameborder="0" scrolling="yes" style="width:100%;" src="'+dj.byId("WebSiteURL").get("value")+ xmlDoc.getElementsByTagName("string")[0].childNodes[0].nodeValue +'" type= "text/javascript"></iframe>';
					}
					
					});
					
				           
				          
				          
			},
	    	
	    
	    checkEntityForAccount : function (/*String*/ name, field, /*String*/ title, /*String*/ view)
		{
			if (dj.byId("entity") && dj.byId("entity").get("value") === "")
			{
				m.dialog.show("ERROR", m.getLocalization("entitynotselected"));
				return;
			}
			misys.showSearchUserAccountsDialog("useraccount", "['','" + name + "','" + field + "','','','','','','','','','customer_associated_bank']", "", "entity", "", "","width:650px;height:400px;", title, view);
		}		
	    });
	
	
})(dojo, dijit, misys);