/*
	Copyright (c) 2004-2011, The Dojo Foundation All Rights Reserved.
	Available via Academic Free License >= 2.1 OR the modified BSD license.
	see: http://dojotoolkit.org/license for details
*/


if(!dojo._hasResource["misys.client.binding.system.external_account_mc_client"]){dojo._hasResource["misys.client.binding.system.external_account_mc_client"]=true;dojo.provide("misys.client.binding.system.external_account_mc_client");(function(d,dj,m){d.mixin(m,{client:{connectEventHandlers:function(){m.connect("acct_name","onBlur",function(){var _1="N";var _2=dj.byId("acct_name").get("value");var _3=dj.byId("acct_name");var _4=dj.byId("format");var _5=null;if(!_2==""){if(!m.isIBAN(_2)&&_4.get("value")==="02"){_3.focus();_5=m.getLocalization("InvalidIBANNo");_3.set("state","Error");dj.hideTooltip(_3.domNode);dj.showTooltip(_5,_3.domNode,0);}}});}}});})(dojo,dijit,misys);}