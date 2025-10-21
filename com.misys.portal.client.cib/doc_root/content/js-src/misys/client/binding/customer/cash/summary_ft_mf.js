dojo.provide("misys.client.binding.customer.cash.summary_ft_mf");

(function(/* Dojo */d, /* Dijit */dj, /* Misys */m) {
	
	// The function is for Change of Mutual Fund Type on Balance Screen
	function _onChangeAccountSummary(){
		var inputField;
		if(dijit.byId('mutual_fund_mf'))
        {
              inputField = dijit.byId('mutual_fund_mf');
        }
         m.xhrPost( {
            url : m.getServletURL("/screen/AjaxScreen/action/GetFundDetails"),
            handleAs    : "json",
            sync        : true,
            content : {
            	Fund_mf_sell : inputField.get("value")
                  
                  // bank : todo
            },
            load : _showMFDetailsAccountSummary
      });
	}
	
	function populateFundTypeList()
	{
	    m.xhrPost( {
            url : m.getServletURL("/screen/AjaxScreen/action/GetMFFundList"),
            handleAs    : "json",
            sync        : true,
            content : {        	
            },
            load : _populateFundsList
      });
	}
	function _populateFundsList(response)
	{
		if (dj.byId('mutual_fund_mf'))
		{
			var MFFundList = dj.byId('mutual_fund_mf');
		}
	var mfFundType =JSON.stringify(response); 
	var dataItems = {
	    identifier: 'ID',
	    label: 'name',
	    items: response
	};
	MFFundList.store = new dojo.data.ItemFileReadStore({ data: dataItems, clearOnClose: true});
	}
	function _CustomerNumberMF()
	{
		var entity = "";
		if(dijit.byId('entity'))
	    {
			entity = dijit.byId('entity').get("value");      
	    }

	    m.xhrPost( {
           url : m.getServletURL("/screen/AjaxScreen/action/GetCustomerList"),
           handleAs    : "json",
           sync        : true,
           content : { entity_abbv_name : entity        
                     },
           load : _PageLoad
            
     });           	                     
        }
function _PageLoad(response) {
		if (dj.byId('cust_number_mf'))
			{
				var customerNumberSelectWidget = dj.byId('cust_number_mf');
			}
		var varData =JSON.stringify(response); 
		var dataItems = {
		    identifier: 'ID',
		    label: 'name',
		    items: response
		};
		customerNumberSelectWidget.store = new dojo.data.ItemFileReadStore({ data: dataItems, clearOnClose: true});
	}
	//The function is for Change of Mutual Fund Type on Balance Screen
	function _showMFDetailsAccountSummary(response){
	    var field;
	    var UnitPrice;
	    var UnitsHeld;
	if(dijit.byId("mutual_fund_mf"))
	    {
	          field= dijit.byId("mutual_fund_mf");
	    }
	if(dijit.byId("unit_price_mf"))
	{
	  UnitPrice= dijit.byId("unit_price_mf");
	}
	if(dijit.byId("number_units_mf"))
	{
	  UnitsHeld= dijit.byId("number_units_mf");
	}
	var displayMessage = '';
	          if(response.items.valid === false)
	          {
	        	  field.focus();
	                displayMessage = m.getLocalization("InvalidMFTYPE", [field.get("value")]);
	                field.set("value", "");
	                field.set("state", "Error");
	                dijit.hideTooltip(field.domNode);
	                dijit.showTooltip(displayMessage,field.domNode, 0);                   
	          }
	          else
	          {
	        	  UnitPrice.set("readOnly",true);
	        	  UnitsHeld.set("readOnly",true);
	        	  UnitPrice.set("value",response.items.MFType_UP);            	                     
	        	  UnitsHeld.set("value",response.items.MFType_UH);
	          }	          
	}
	d.mixin(m, {
		bind : function(){
			//m.connect("mutual_fund_mf","onChange",_onChangeAccountSummary);
			m.connect("entity","onChange",function(){
				populateFundTypeList();
				_CustomerNumberMF();
			});
	},
	initForm : function()
	{
	},
	onFormLoad: function()
	{
		_CustomerNumberMF();
		populateFundTypeList();
	}
	});
	
})(dojo, dijit, misys);