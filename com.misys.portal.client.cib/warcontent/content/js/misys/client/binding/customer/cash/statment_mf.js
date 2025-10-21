/*
	Copyright (c) 2004-2011, The Dojo Foundation All Rights Reserved.
	Available via Academic Free License >= 2.1 OR the modified BSD license.
	see: http://dojotoolkit.org/license for details
*/


if(!dojo._hasResource["misys.client.binding.customer.cash.statment_mf"]){dojo._hasResource["misys.client.binding.customer.cash.statment_mf"]=true;dojo.provide("misys.client.binding.customer.cash.statment_mf");(function(d,dj,m){function _1(){var _2="";if(dijit.byId("entity")){_2=dijit.byId("entity").get("value");}m.xhrPost({url:m.getServletURL("/screen/AjaxScreen/action/GetCustomerList"),handleAs:"json",sync:true,content:{entity_abbv_name:_2},load:_3});};function _3(_4){if(dj.byId("cust_ref_id")){var _5=dj.byId("cust_ref_id");}var _6=JSON.stringify(_4);var _7={identifier:"ID",label:"name",items:_4};_5.store=new dojo.data.ItemFileReadStore({data:_7,clearOnClose:true});};d.mixin(m,{bind:function(){m.connect("entity","onChange",function(){_1();});},initForm:function(){},onFormLoad:function(){_1();}});})(dojo,dijit,misys);}