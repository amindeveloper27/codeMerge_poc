/*
	Copyright (c) 2004-2011, The Dojo Foundation All Rights Reserved.
	Available via Academic Free License >= 2.1 OR the modified BSD license.
	see: http://dojotoolkit.org/license for details
*/


if(!dojo._hasResource["misys.client.binding.customer.cash.customer_ref_mf"]){dojo._hasResource["misys.client.binding.customer.cash.customer_ref_mf"]=true;dojo.provide("misys.client.binding.customer.cash.customer_ref_mf");(function(d,dj,m){function _1(_2){if(dj.byId("cust_ref_id")){var _3=dj.byId("cust_ref_id");}var _4=JSON.stringify(_2);var _5={identifier:"ID",label:"name",items:_2};_3.store=new dojo.data.ItemFileReadStore({data:_5,clearOnClose:true});};function _6(){m.xhrPost({url:m.getServletURL("/screen/AjaxScreen/action/GetCustomerList"),handleAs:"json",sync:true,content:{},load:_1});};d.mixin(m,{onFormLoad:function(){_6();}});})(dojo,dijit,misys);}