dojo.provide("misys.client.binding.customer.cash.statment_mf");

(function(/* Dojo */d, /* Dijit */dj, /* Misys */m) {
	
	// The function is for Change of Mutual Fund Type on Balance Screen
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
		if (dj.byId('cust_ref_id'))
			{
				var customerNumberSelectWidget = dj.byId('cust_ref_id');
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
	d.mixin(m, {
		bind : function(){
			m.connect("entity","onChange",function(){
				_CustomerNumberMF();
			});
	},
	initForm : function()
	{
	},
	onFormLoad: function()
	{
		_CustomerNumberMF();
	}
	});
	
})(dojo, dijit, misys);