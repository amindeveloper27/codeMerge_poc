dojo.provide('misys.client.binding.common.mc_batch_info_client');
(function(/*Dojo*/d, /*Dijit*/dj, /*Misys*/m) {
'use strict'; // ECMA5 Strict Mode

	d.mixin(m._config, {
	
		initReAuthParams : function() {
									
			var reAuthParams = {
				productCode : 'MB',	
				subProductCode : '',
				transactionTypeCode : '01',	
				entity : dj.byId("entity") ? dj.byId("entity").get("value") : '',
				currency : '',				
				amount : '',
				batch_id : dj.byId("batch_id") ? dj.byId('batch_id').get("value") : "",
				list_keys: 'FT100_1_FT_INT',	//This is hotfix for Batch reauthentication issue			
				es_field1 : '',
				es_field2 : ''				
			};
			return reAuthParams;
		}
	});

	d.mixin(m, {
		checkAndShowReAuthDialog : function ( /* Collection */ paramsReAuth) {		
	
			// Summary: This function is to make a Ajax call to find out whether re-auth is needed 
			//          if needed it builds the re-auth pop up screen
			
			console.debug('[FormEvents] Checking for reAuth requirement');
			
			m.xhrPost({
			url : m.getServletURL("/screen/AjaxScreen/action/ReAuthenticationAjax"),
			handleAs : "text",
			sync : true,
			preventCache: true,
			content : {
				productCode : paramsReAuth.productCode,
				subProductCode : paramsReAuth.subProductCode,
				transactionTypeCode : paramsReAuth.transactionTypeCode,
				entity : (paramsReAuth.entity) ? paramsReAuth.entity : '',		
				currency : (paramsReAuth.currency) ? paramsReAuth.currency : '',
				amount : (paramsReAuth.amount) ? paramsReAuth.amount : '',
				list_keys: paramsReAuth.list_keys,				
				batch_id : paramsReAuth.batch_id ? paramsReAuth.batch_id : ""
			},		
			load : function(response, ioArgs)
			{   
				
					
				    if(!(response.indexOf('SC_UNAUTHORIZED') === -1))
				    {
				    	misys.showSessionOverDialog();
				    }
				    else
				    {
				    
						m.setContentInReAuthDialog(response, ioArgs);
						if (""+response+"" != '01')
						{
							dj.byId("reauth_dialog").show(); 
						}
				    }
			},
			customError : function(response, ioArgs)
			{
				console.debug("Error in ReAuthenticationAjax Call");
				console.error(response);
				m.setContentInReAuthDialog("ERROR", ioArgs);
				dj.byId("reauth_dialog").show();
			}
	
			});
		}
	});
	
})(dojo, dijit, misys);