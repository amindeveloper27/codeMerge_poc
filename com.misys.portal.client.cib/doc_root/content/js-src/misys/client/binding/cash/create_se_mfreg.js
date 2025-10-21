/*
 * ---------------------------------------------------------- 
 * Event Binding for Cheque Inquiry Status
 * 
 * Copyright (c) 2000-2011 Misys (http://www.misys.com), All Rights Reserved.
 * 
 * version: 1.0
 * 
 * ----------------------------------------------------------
 */
dojo.provide("misys.client.binding.cash.create_se_mfreg");
dojo.require("misys.validation.common");

(function(/* Dojo */d, /* Dijit */dj, /* Misys */m) {
	
	function _showCustReference(response){
		var CustRefNo;
		var CustRefName;	
	    var CustAddress;
	  
	  if(dijit.byId("mf_customer_number"))
	  {
		  CustRefNo= dijit.byId("mf_customer_number");
	  }
	  if(dijit.byId("mf_customer_name"))
	  {
		  CustRefName= dijit.byId("mf_customer_name");
	  }
	  if(dijit.byId("mf_customer_address"))
	  {
		  CustAddress= dijit.byId("mf_customer_address");
	  }
	  
	     var displayMessage = '';
	              if(response.items.valid == false)
	              {
	            	  CustRefNo.focus();
	                    displayMessage = m.getLocalization("InvalidMFTYPE", [CustRefNo.get("value")]);
	                    CustRefNo.set("value", "");
	                    CustRefNo.set("state", "Error");
	                    dijit.hideTooltip(CustRefNo.domNode);
	                    dijit.showTooltip(displayMessage,CustRefNo.domNode, 0);                   
	              }
	              else
	              {
	            	  CustRefNo.set("value",response.items.MFType_CR);            	                     
	            	  CustAddress.set("value",response.items.MFAddress_CR);
	            	  CustRefName.set("value",response.items.MFName_CR);
	              }	
	}
	
	function _MFCustomerNumber(response) {
        var customerNumberSelectWidget;
        if (dj.byId('mf_customer_number'))
        {
         customerNumberSelectWidget = dj.byId('mf_customer_number');
       }
        
        var varData =response;
       
        var dataItems = {
           identifier: 'ID',
           label: 'name',
           items: response
        };
 
        customerNumberSelectWidget.store = new dojo.data.ItemFileReadStore({ data: dataItems, clearOnClose: true});
        var selected;
        if(dj.byId('mf_customer_number_fk')){
        	selected = dj.byId('mf_customer_number_fk').get("value");
        	if(selected !== null || selected !== ""){
        		dj.byId("mf_customer_number").set("value",selected);
        	}
        }
        }

	
function _onPageLoadMFRegister()
{
	var inputField;
	var entity = "";
	if(dijit.byId('mf_customer_number_fk'))
	    {
	          inputField = dijit.byId('mf_customer_number_fk');      
	    }
	
	if(dijit.byId('entity'))
    {
		entity = dijit.byId('entity').get("value");      
    }

	m.xhrPost( {
        url : m.getServletURL("/screen/AjaxScreen/action/GetCustomerReference"),
        handleAs    : "json",
        sync        : true,
        content : {
        	customer_no : inputField.get("value"),
        	entity_abbv_name : entity
        	
        },
        load : _MFCustomerNumber
  });

}

function _GetCustomerData(){
	var inputField;
	if(dijit.byId('mf_customer_number'))
	    {
	          inputField = dijit.byId('mf_customer_number');      
	    }
	     m.xhrPost( {
	        url : m.getServletURL("/screen/AjaxScreen/action/GetCustomerData"),
	        handleAs    : "json",
	        sync        : true,
	        content : {
	        InputValue : inputField.get("value")
	              
	              // bank : todo
	        },
	        load : _showCustomerName     
	  });
	}

function _showCustomerName(response){
    
	var CustRefNo;
	var CustRefName;
	 
	    var CustAddress;
	if(dijit.byId("mf_customer_number"))
	    {
	CustRefNo= dijit.byId("mf_customer_number");
	    }
	if(dijit.byId("mf_customer_name"))
	{
	CustRefName= dijit.byId("mf_customer_name");
	}
	if(dijit.byId("mf_customer_address"))
	{
	CustAddress= dijit.byId("mf_customer_address");
	}
	var displayMessage = '';
	          if(response.items.valid === false)
	          {
	          CustRefNo.focus();
	               displayMessage = m.getLocalization("InvalidMFTYPE", [CustRefNo.get("value")]);
	               CustRefNo.set("value", "");
	               CustRefNo.set("state", "Error");
	               dijit.hideTooltip(CustRefNo.domNode);
	               dijit.showTooltip(displayMessage,CustRefNo.domNode, 0);  
	                
	          }
	          else
	          {
	         CustRefName.set("readOnly",true);
	         CustAddress.set("readOnly",true);
	            CustAddress.set("value",response.items.MFAddress_CR);
	             CustRefName.set("value",response.items.MFName_CR);
	          }         
	}

	d.mixin(m, {
		bind : function(){
			m.setValidation("mf_customer_email", m.validateEmailAddr);
			m.connect("entity", "onChange", function(){
				_onPageLoadMFRegister();
				_GetCustomerData();
				
			});
			
	},

	onFormLoad: function()
	{
	_onPageLoadMFRegister();
	_GetCustomerData();
	}

	});
	
	d.mixin(m._config, {
		initReAuthParams : function(){				
			var reAuthParams = { 	productCode : 'SE',
			         				subProductCode : dj.byId("sub_product_code").get("value"),
			        				transactionTypeCode : '01',
			        				entity : '',			        				
			        				currency : '',
			        				amount : '',			        				
			        				es_field1 : '',
			        				es_field2 : ''
								  };
			return reAuthParams;
		}
	});
	
})(dojo, dijit, misys);