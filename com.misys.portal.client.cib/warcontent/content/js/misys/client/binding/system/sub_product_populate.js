/*
	Copyright (c) 2004-2011, The Dojo Foundation All Rights Reserved.
	Available via Academic Free License >= 2.1 OR the modified BSD license.
	see: http://dojotoolkit.org/license for details
*/


if(!dojo._hasResource["misys.client.binding.system.sub_product_populate"]){dojo._hasResource["misys.client.binding.system.sub_product_populate"]=true;dojo.provide("misys.client.binding.system.sub_product_populate");dojo.require("dojo.data.ItemFileReadStore");dojo.require("dijit.form.FilteringSelect");(function(d,dj,m){function _1(){dj.byId("BusinessArea").set("value","*");};function _2(_3){if(dj.byId("sub_product_code")){var _4=dj.byId("sub_product_code");}var _5=JSON.stringify(_3);var _6={identifier:"ID",label:"name",items:_3};_4.store=new dojo.data.ItemFileReadStore({data:_6,clearOnClose:true});};function _7(){var _8;if(dijit.byId("parameter1")){_8=dijit.byId("parameter1");}m.xhrPost({url:m.getServletURL("/screen/AjaxScreen/action/GetSubProductCodes"),handleAs:"json",sync:true,content:{Product_code:_8.get("value")},load:_2});};d.mixin(m,{bind:function(){m.connect("parameter1","onChange",_7);}});})(dojo,dijit,misys);dojo.require("misys.client.binding.system.linked_product_select_client");}