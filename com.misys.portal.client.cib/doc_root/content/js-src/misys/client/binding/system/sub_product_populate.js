dojo.provide("misys.client.binding.system.sub_product_populate");
dojo.require("dojo.data.ItemFileReadStore");
dojo.require("dijit.form.FilteringSelect");
(function(/* Dojo */d, /* Dijit */dj, /* Misys */m)
{
	"use strict"; // ECMA5 Strict Mode
	function _setInitialFilters()
	{
		dj.byId('BusinessArea').set("value","*");
	}
	function _PopulateSubProduct(response)
	{
		if (dj.byId('sub_product_code'))
			{
				var existingSubProductSelectWidget = dj.byId('sub_product_code');
			}
		var subProductsData =JSON.stringify(response); 
		var dataItems = {
		    identifier: 'ID',
		    label: 'name',
		    items: response
		};
		existingSubProductSelectWidget.store = new dojo.data.ItemFileReadStore({ data: dataItems, clearOnClose: true});
	}
	function _changeSubProductList()
	{
		var inputField;
		if(dijit.byId('parameter1'))
	    {
	    	inputField = dijit.byId('parameter1'); 
		}
		m.xhrPost({
	        url : m.getServletURL("/screen/AjaxScreen/action/GetSubProductCodes"),
	        handleAs    : "json",
	        sync        : true,
	        content : {
	        	Product_code : inputField.get("value")
	              
	              // bank : todo
	        },
	        load : _PopulateSubProduct
	  });
	}	
	d.mixin(m,
	{
		bind : function()
		{
			m.connect("parameter1", "onChange", _changeSubProductList);
		}
	});
})(dojo, dijit, misys);
       dojo.require('misys.client.binding.system.linked_product_select_client');