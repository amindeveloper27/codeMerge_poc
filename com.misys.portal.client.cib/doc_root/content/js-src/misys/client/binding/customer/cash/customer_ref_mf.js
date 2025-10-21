dojo.provide("misys.client.binding.customer.cash.customer_ref_mf");
(function(/*Dojo*/d, /*Dijit*/dj, /*Misys*/m) {
//new function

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

function _CustomerNumberMF()
{
	   
	
    m.xhrPost( {
       url : m.getServletURL("/screen/AjaxScreen/action/GetCustomerList"),
       handleAs    : "json",
       sync        : true,
       content : {        
                        },
       load : _PageLoad
            
 });
             	                     
    }
	



d.mixin(m, {
	
onFormLoad: function()
{

	
	_CustomerNumberMF();
}

});


})(dojo, dijit, misys);