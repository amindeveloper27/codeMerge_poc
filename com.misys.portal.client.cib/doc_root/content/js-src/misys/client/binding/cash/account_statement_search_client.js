dojo.provide("misys.client.binding.cash.account_statement_search_client");

dojo.require("misys.validation.common");
dojo.require("dijit.form.Form");
dojo.require("dijit.form.Button");
dojo.require("dijit.form.TextBox");
dojo.require("dijit.form.Select");
dojo.require("misys.form.common");
dojo.require("dijit.Tooltip");
dojo.require("misys.widget.Dialog");
dojo.require("misys.common");

(function(/*Dojo*/d, /*Dijit*/dj, /*Misys*/m) {
	
	function sleep(milliseconds) {
		  var start = new Date().getTime();
		  for (var i = 0; i < 1e7; i++) {
		    if ((new Date().getTime() - start) > milliseconds){
		      break;
		    }
		  }
	}
	var formloading = true;
	var range_options = ['Current Day','Previous Day','Current Month','Previous Month','dateRange','any_date','Current Day1','Previous Day1','Current Month1','Previous Month1','dateRange1'];
	var flagBtn = 0;
	/**
		 * To change extension of the file depending on the output format selected
		 */
		function _setExportFileName()
		{
			var extension = dj.byId("export_list_option");
			if(extension != "screen")
				{
					var name = "AccountStatement." + extension;
					dj.byId("filename_option").set("value", name);
				}	
		}
		
		function getParameterByName(name, url) {
		    if (!url) 
	    	{
		    	url = window.location.href;
	    	}
		    name = name.replace(/[\[\]]/g, "\\$&");
		    var regex = new RegExp("[?&]" + name + "(=([^&#]*)|&|#|$)"),
		        results = regex.exec(url);
		    if (!results) 
	    	{
		    	return null;
	    	}
		    if (!results[2]) 
	    	{
	    		return '';
	    	}
		    return decodeURIComponent(results[2].replace(/\+/g, " "));
		}
		
		function _validateDateRange()
		{
			if((dj.byId("from_date").get("value") !== "" && dj.byId("to_date").get("value") !== "" )&& (dj.byId("from_date").get("value") !== null && dj.byId("to_date").get("value") !== null ))
			{
				var from = dj.byId('from_date');
				var to =  dj.byId('to_date');
				flagBtn = 0;
				
				// Test that the 'To' date is greater than or equal to
				// the 'From' date
				var standardizedFromDate = m.localizeDate(from);
				var standardizedToDate = m.localizeDate(to);
				var actualRange = ((standardizedToDate.getTime() - standardizedFromDate.getTime())/(1000 * 60 * 60 * 24));
				console.debug("Range "+ actualRange);
				var limitRange = parseInt(dj.byId('limit_range').getValue(), 10);
				
				if(!m.compareDateFields(from, to)) {
						this.invalidMessage = m.getLocalization("toDateGreaterThanFromDateError", [
										dj.byId('from_date').get("displayedValue"),
										dj.byId('to_date').get("displayedValue")]);
						m.showTooltip(m.getLocalization('toDateGreaterThanFromDateError',
								[dj.byId('to_date').get("displayedValue"),dj.byId('from_date').get("displayedValue")]), d.byId('to_date'), ['below']);
						to.set("state","Error");
						flagBtn = 1;
						//dj.byId("to_date").set("value", null);
						return false;
					}	
				
				//Test the range between 'To' date and 'From' date
				if(actualRange > limitRange) {
					to.set("state","Error");
					this.invalidMessage = m.getLocalization("actualRangeGreaterThanLimitRangeError", [
									dj.byId('limit_range').get("displayedValue")]);
					m.showTooltip(m.getLocalization('actualRangeGreaterThanLimitRangeError',
							[dj.byId('limit_range').get("displayedValue")]), d.byId('to_date'), ['below']);
					dj.byId('to_date').set("value", null);
					flagBtn = 1;
					return false;
				}	
			}
		}
		
		function _validateDateRange1()
		{
			if((dj.byId("from_date1").get("value") !== "" && dj.byId("to_date1").get("value") !== "" )&& (dj.byId("from_date1").get("value") !== null && dj.byId("to_date1").get("value") !== null ))
			{
				var from1 = dj.byId('from_date1');
				var to1 =  dj.byId('to_date1');
				
				// Test that the 'To' date is greater than or equal to
				// the 'From' date
				var standardizedFromDate1 = m.localizeDate(from1);
				var standardizedToDate1 = m.localizeDate(to1);
				var actualRange1 = ((standardizedToDate1.getTime() - standardizedFromDate1.getTime())/(1000 * 60 * 60 * 24));
				console.debug("Range "+ actualRange1);
				var limitRange1 = parseInt(dj.byId('limit_range1').getValue(), 10);
				
				if(!m.compareDateFields(from1, to1)) {
						this.invalidMessage = m.getLocalization("toDateGreaterThanFromDateError", [
										dj.byId('from_date1').get("displayedValue"),
										dj.byId('to_date1').get("displayedValue")]);
						m.showTooltip(m.getLocalization('toDateGreaterThanFromDateError',
								[dj.byId('to_date1').get("displayedValue"),dj.byId('from_date1').get("displayedValue")]), d.byId('to_date1'), ['below']);
						dj.byId("to_date1").set("value", null);
						return false;
					}	
				
				//Test the range between 'To' date and 'From' date
				if(actualRange1 > limitRange1) {
					this.invalidMessage = m.getLocalization("actualRangeGreaterThanLimitRangeError", [
									dj.byId('limit_range1').get("displayedValue")]);
					m.showTooltip(m.getLocalization('actualRangeGreaterThanLimitRangeError',
							[dj.byId('limit_range1').get("displayedValue")]), d.byId('to_date1'), ['below']);
					dj.byId('to_date1').set("value", null);
					return false;
				}	
			}
		}
		
		
		
		
		function _validateToDate()
		{
			var to = dj.byId('to_date');
			var today = dj.byId('today');
			var ystdy = dj.byId('yesterday');
			flagBtn = 0;
			displayMessage = misys.getLocalization('requiredToolTip');
			if((to.get("value") === "" ) || (to.get("value") === null ))
			{
				to.set("state","Error");
				dj.hideTooltip(to.domNode);
				dj.showTooltip(displayMessage, to.domNode, 0);
				hideTT = function() {dj.hideTooltip(to.domNode);};
				setTimeout(hideTT, 1500);
				return false;	
				
			}
			// Test if 'To' date is less than todays date
			/*else if (!m.compareDateFields(to, today)) //MPG-8877
			{
				to.set("state","Error");
				this.invalidMessage = m.getLocalization("toDateLessThanOrEqualToTodaysDateError", [
						dj.byId('to_date').get("displayedValue"), dj.byId('today').get("value") ]);
				m.showTooltip(m.getLocalization('toDateLessThanOrEqualToTodaysDateError', [
						dj.byId('to_date').get("displayedValue"), dj.byId('today').get("value") ]), d.byId('to_date'), [ 'below' ]);
				dj.byId("to_date").set("value", null);
				flagBtn = 1;	
				return false;
			}*/
			return true;
		}
			
		
		//Customization Starts
		
		function _validateToDate1()
		{
			var to1 = dj.byId('to_date1');
			var today1 = dj.byId('today1');
			var ystdy1 = dj.byId('yesterday1');
			displayMessage = misys.getLocalization('requiredToolTip');
			if((to1.get("value") === "" ) || (to1.get("value") === null ))
			{
				to1.set("state","Error");
				dj.hideTooltip(to1.domNode);
				dj.showTooltip(displayMessage, to1.domNode, 0);
				hideTT = function() {dj.hideTooltip(to1.domNode);};
				setTimeout(hideTT, 1500);
				return false;	
				
			}
			// Test if 'To' date is less than todays date
			/*else if (!m.compareDateFields(to1, today1)) //MPG-8877
			{
				this.invalidMessage = m.getLocalization("toDateLessThanOrEqualToTodaysDateError", [
						dj.byId('to_date1').get("displayedValue"), dj.byId('today1').get("value") ]);
				m.showTooltip(m.getLocalization('toDateLessThanOrEqualToTodaysDateError', [
						dj.byId('to_date1').get("displayedValue"), dj.byId('today1').get("value") ]), d.byId('to_date1'), [ 'below' ]);
				dj.byId("to_date1").set("value", null);
				return false;
			}*/
			return true;
		}
		
		
		//ends
		
		
		
		
		function _populateDateRange()
		{		 
			d.forEach(range_options ,function(node, i)
					{
						if (dj.byId(node))
						{
							if(dj.byId(node).get("checked"))
							 {
							 	dj.byId("rangeOption").set("value",i+1);							 	
							 }
						}
					});
		}

		function _validateFromDate()
		{	
			var from = dj.byId('from_date');
			flagBtn = 0;
			displayMessage = misys.getLocalization('requiredToolTip');
			if((from.get("value") === "") || (from.get("value") === null))
			{
				from.set("state","Error");
				dj.hideTooltip(from.domNode);
				dj.showTooltip(displayMessage, from.domNode, 0);
				hideTT = function() {dj.hideTooltip(from.domNode);};
				setTimeout(hideTT, 1500);
				//dj.byId("from_date").set("value", null);
				flagBtn = 1;				
				return false;	
			}
			else if((dj.byId("from_date").get("value") !== "")&& (dj.byId("from_date").get("value") !== null))
			{			
				var today = dj.byId('today');
				var ystdy = dj.byId('yesterday');
				
				// Test if 'From' date is less than todays date 
				if(!m.compareDateFields(from, today)) {
					this.invalidMessage = m.getLocalization("fromDateLessThanOrEqualToTodaysDateError", [
					                                                                   		dj.byId('from_date').get("displayedValue"),
					                                										dj.byId('today').get("value")]);
					m.showTooltip(m.getLocalization('fromDateLessThanOrEqualToTodaysDateError',[
					                                                                   		dj.byId('from_date').get("displayedValue"),
					                                										dj.byId('today').get("value")]), d.byId('from_date'), ['below']);
					dj.byId("from_date").set("value", null);
					return false;
				}
			}
			return true;
		}
		
		//Customization Starts
		
		function _validateFromDate1()
		{	
			var from1 = dj.byId('from_date1'),
			displayMessage = misys.getLocalization('requiredToolTip');
			if((from1.get("value") === "") || (from1.get("value") === null))
			{
				from1.set("state","Error");
				dj.hideTooltip(from1.domNode);
				dj.showTooltip(displayMessage, from1.domNode, 0);
				hideTT = function() {dj.hideTooltip(from1.domNode);};
				setTimeout(hideTT, 1500);
				return false;	
			}
			else if((dj.byId("from_date1").get("value") !== "")&& (dj.byId("from_date1").get("value") !== null))
			{			
				var today1 = dj.byId('today1');
				var ystdy1 = dj.byId('yesterday1');
				
				// Test if 'From' date is less than todays date 
				if(!m.compareDateFields(from1, today1)) {
					this.invalidMessage = m.getLocalization("fromDateLessThanOrEqualToTodaysDateError", [
					                                                                   		dj.byId('from_date1').get("displayedValue"),
					                                										dj.byId('today1').get("value")]);
					m.showTooltip(m.getLocalization('fromDateLessThanOrEqualToTodaysDateError',[
					                                                                   		dj.byId('from_date1').get("displayedValue"),
					                                										dj.byId('today1').get("value")]), d.byId('from_date1'), ['below']);
					dj.byId("from_date1").set("value", null);
					return false;
				}
			}
			return true;
		}
		
		
		//ends
		function _fieldValidation() 
		{
			var hideTT;
			var asteriskVal=/^[^\*]/;
			var entityExists=dj.byId("entity");
			if(entityExists)
			{
				if(dj.byId("entity").get("value")!== "" && dj.byId("entity").get("value").search(asteriskVal) === -1)
				{
					dj.byId("entity").set("value","");
					dijit.byId("entity").focus();
					m.showTooltip(m.getLocalization('entityInputError'),d.byId("entity"),0);
					hideTT = function() {
							dj.hideTooltip(dijit.byId("entity").domNode);
						};
					setTimeout(hideTT, 1500);	
					return false;
				}				
		
				else if(dj.byId("entity").get("value") === "")
				{
					displayMessage = misys.getLocalization('mandatoryEntMessage', [dijit.byId("entity").get("value")]);
					//focus on the widget and set state to error and display a tooltip indicating the same
					dijit.byId("entity").focus();
					dijit.hideTooltip(dijit.byId("entity").domNode);
					dijit.showTooltip(displayMessage, dijit.byId("entity").domNode, 0);
					hideTT = function() {
							dj.hideTooltip(dijit.byId("entity").domNode);
						};
					setTimeout(hideTT, 1500);	
					return false;
				}
			}
			else if (dj.byId("account_no").get("value")!== "" && dj.byId("account_no").get("value").search(asteriskVal) === -1)
			{			
//FK				dj.byId("account_no").set("value","");
				dijit.byId("account_no").focus();
				m.showTooltip(m.getLocalization('accountInputError'),d.byId("account_no"),0);
				hideTT = function() {
						dj.hideTooltip(dijit.byId("account_no").domNode);
					};
				setTimeout(hideTT, 1500);	
				return false;
			}
					
			else if(dj.byId("account_no").get("value") === "")
			{
				displayMessage = misys.getLocalization('mandatoryAcctNumberMessage', [dijit.byId("account_no").get("value")]);
			      //focus on the widget and set state to error and display a tooltip indicating the same
				dijit.byId("account_no").focus();
			    dijit.hideTooltip(dijit.byId("account_no").domNode);
			    dijit.showTooltip(displayMessage, dijit.byId("account_no").domNode, 0);
			    hideTT = function() {
					dj.hideTooltip(dijit.byId("account_no").domNode);
				};
				setTimeout(hideTT, 1500);	
				return false;
			}	
			return true;
		}
		function _openPopup( /*String*/ url,
				 /*String*/ name,
				 /*String*/ props) {
	
		var windowName = name || misys.getLocalization("transactionPopupWindowTitle"),
		   windowProps = props || "width=800,height=500,resizable=yes,scrollbars=yes",
		   popupWindow = d.global.open(url, windowName, windowProps);
		
		console.debug("[misys.common] Opening a standard popup with name", windowName, "at URL", url);
		if(!popupWindow.opener){
			popupWindow.opener = self;
		}
		
		popupWindow.focus();
		}
		
		function _isNotBlank(dateFieldId) {
			if (dj.byId(dateFieldId) && (dj.byId(dateFieldId).get("value") == "" || dj.byId(dateFieldId).get("value") == null)) {	
				dj.byId(dateFieldId).set("state","Error");				
				this.invalidMessage = m.getLocalization("awbToolTip", 
						[dj.byId(dateFieldId).get("displayedValue"), dj.byId(dateFieldId).get("value") ]);
				m.showTooltip(m.getLocalization('awbToolTip', 
						[dj.byId(dateFieldId).get("displayedValue"), dj.byId(dateFieldId).get("value") ]), d.byId(dateFieldId), [ 'below' ]);
				return false;
			}	
			return true;
		}
		
		function populateBanks()
		{
			var entity = null;
			var bank = null;
			if(dj.byId("bank_abbv_name"))
			{
				bank = dj.byId("bank_abbv_name");
			}
			
			if(dj.byId("entity") && dj.byId("entity").get("value") !== "")
			{
				entity = dj.byId("entity").get("value");
			}
			else
			{
				entity = "All";
			}
			
			
			if(misys._config.entityBanksMap)
			{
				var customerBankDataStore = null;
				customerBankDataStore = m._config.entityBanksMap[entity];
				console.log(customerBankDataStore);
				if (customerBankDataStore)
				{	
					bank.store = new dojo.data.ItemFileReadStore({
						data :
						{
							identifier : "value",
							label : "name",
							items : customerBankDataStore
						}
					});
					bank.fetchProperties =
					{
						sort : [
						{
							attribute : "name"
						} ]
					};
				}	
			}
		}
		
		function _handleBankOnChangeFields()
		{
			var bank_abbv_name = dj.byId('bank_abbv_name').get('value');
			if(misys && misys._config && misys._config.businessDateForBank && misys._config.businessDateForBank[bank_abbv_name][0] && misys._config.businessDateForBank[bank_abbv_name][0].value !== '')
			{
				var dateFocussed = misys._config.businessDateForBank[bank_abbv_name][0].value;
				var yearServer = dateFocussed.substring(0,4);
				var monthServer = dateFocussed.substring(5,7);
				var dateServer = dateFocussed.substring(8,10);
				var today = dateServer + "/" + monthServer + "/" + yearServer;
				var yesterday = new Date(yearServer, monthServer - 1, dateServer);
				yesterday.setDate(yesterday.getDate() - 1);
				yesterday = yesterday.getDate() + "/" + (yesterday.getMonth() + 1) + "/" + yesterday.getFullYear(); 
				var currentMonthStart = new Date(yearServer, monthServer - 1, 1);
				currentMonthStart = currentMonthStart.getDate() + "/" + (currentMonthStart.getMonth() + 1) + "/" + currentMonthStart.getFullYear(); 
				var previousMonthStart = new Date(yearServer, monthServer-2,1);
				var previousMonthEnd = new Date(previousMonthStart.getFullYear(), previousMonthStart.getMonth() + 1, 0);
				previousMonthStart = previousMonthStart.getDate() + "/" + (previousMonthStart.getMonth() + 1) + "/" + previousMonthStart.getFullYear(); 
				previousMonthEnd = previousMonthEnd.getDate() + "/" + (previousMonthEnd.getMonth() + 1) + "/" + previousMonthEnd.getFullYear(); 
				
				dj.byId("today").set("value", today);
				dj.byId("yesterday").set("value", yesterday);
				dj.byId("currentMonthStart").set("value", currentMonthStart);
				dj.byId("previousMonthStart").set("value", previousMonthStart);
				dj.byId("previousMonthEnd").set("value", previousMonthEnd);
			}
			if(formloading && dj.byId("account_no"))
			{
				dj.byId("account_no").set("value", "");
			}
				
				formloading = true;
		}
		
		
		d.mixin(m, {
			openAdditionalPostingDetails : function(ref_id,line_id)
			{
				var urlScreen = "/screen/AjaxScreen/action/AdditionalPostingDetailsAction";
				var query = {};
				var diagTitle = m.getLocalization("additionalPostingDetailsTitle");
				query.ref_id = ref_id;
				query.line_id = line_id;
				
				//m.dialog.show("URL", "", title, null, null, m.getServletURL(urlScreen), null, null, query);
		        
				var dialogAccountDetails = new dj.Dialog({
					id: "account_details_dialog",
		            title: diagTitle,
		            ioMethod: misys.xhrPost,
		            ioArgs: {content: query},
		            href: m.getServletURL(urlScreen),
		            style: "width: 640px;height:auto"
				});
				
				dialogAccountDetails.connect(dialogAccountDetails, "hide", function(e){
				    dj.byId("account_details_dialog").destroy(); 
				});
				
				dialogAccountDetails.show();
			},
			openAdvise : function(ref_id,type)
			{
				var urlScreen = "/screen/AjaxScreen/action/GetAdviseAndSwiftAction";
				var query = {};
				var diagTitle = "";
				
				if(type === "dradvise" || type === "111")
				{
					diagTitle = m.getLocalization("additionalPostingDetailsTitleDr");
				}
				else if	(type === "cradvise" || type === "222")
				{
					diagTitle = m.getLocalization("additionalPostingDetailsTitleCr");
				}
				else
				{
					diagTitle = m.getLocalization("additionalPostingDetailsTitleSwift");
				}
				query.ref_id = ref_id;
				query.type = type;
				
				//m.dialog.show("URL", "", title, null, null, m.getServletURL(urlScreen), null, null, query);
		        
				var dialogAccountDetails = new dj.Dialog({
					id: ref_id,
		            title: diagTitle,
		            ioMethod: misys.xhrPost,
		            ioArgs: {content: query},
		            href: m.getServletURL(urlScreen),
		            style: "width: 740px;height:auto"
				});
				
				dialogAccountDetails.connect(dialogAccountDetails, "hide", function(e){
				    dj.byId(ref_id).destroy(); 
				});
				
				dialogAccountDetails.show();
			},
			
			openAccountDetails : function(accountId, entityID)
			{
				var urlScreen = "/screen/AjaxScreen/action/AccountAdditionalDetailsAction";
				var query = {};
				var diagTitle = m.getLocalization("accountDetailsTitle");
				query.accountfeatureid = accountId;
				query.custentity = entityID;
						        
				var dialogAccountDetails = new dj.Dialog({
					id: "account_details_dialog",
		            title: diagTitle,
		            ioMethod: misys.xhrPost,
		            ioArgs: {content: query},
		            href: m.getServletURL(urlScreen),
		            style: "width: 640px;height:auto"
				});
				
				dialogAccountDetails.connect(dialogAccountDetails, "hide", function(e){
				    dj.byId("account_details_dialog").destroy(); 
				});
				
				dialogAccountDetails.show();
			},			
			bind : function() {								
				m.connect("dateRange", "onChange", function()
						{							
							if (dj.byId("dateRange").get("checked"))
							{
								dj.byId("from_date").set("displayedValue","");
								dj.byId("to_date").set("displayedValue","");
								dj.byId("from_date").set("disabled", false);
								dj.byId("to_date").set("disabled", false);
								m.toggleRequired("from_date", true);
								m.toggleRequired("to_date", true);
							}
							else
							{								
								dj.byId("from_date").set("disabled", true);
								dj.byId("to_date").set("disabled", true);
								m.toggleRequired("from_date", false);
								m.toggleRequired("to_date", false);								
							}								
						});	
						
				
				//Customization Starts
				m.connect("dijit_form_DropDownButton_1","onClick",function(){
					var accountNo;
					if(dj.byId("account_no")){
						accountField = dj.byId("account_no");
						accountNo = dj.byId("account_no").get("value");
					}
					if(accountNo === ""){
						d.style("dijit_TooltipDialog_1", "display", "none");
						displayMessage = m.getLocalization("accountSelectFirst");
						accountField.set("state", "Error");
						//dijit.hideTooltip(field.domNode);
						//dijit.showTooltip(displayMessage,field.domNode, 0);						
						dj.hideTooltip(accountField.domNode);
						dj.showTooltip(displayMessage,accountField.domNode, 0);
						hideTT = function() {dj.hideTooltip(accountField.domNode);};
						setTimeout(hideTT, 1500);
					}else{
						d.style("dijit_TooltipDialog_1", "display", "block");
					}
				});
				
				m.connect("dateRange1", "onChange", function()
						{
					
							if (dj.byId("dateRange1").get("checked"))
							{
								dj.byId("from_date1").set("displayedValue","");
								dj.byId("to_date1").set("displayedValue","");
								dj.byId("from_date1").set("disabled", false);
								dj.byId("to_date1").set("disabled", false);
								m.toggleRequired("from_date1", true);
								m.toggleRequired("to_date1", true);
							}
							else
							{								
								dj.byId("from_date1").set("disabled", true);
								dj.byId("to_date1").set("disabled", true);
								m.toggleRequired("from_date1", false);
								m.toggleRequired("to_date1", false);	
								
							}								
					
						});	
				
//				m.connect("account_no", "onChange", function()
//						{							
//					var fk_operation = getParameterByName('operation');
//					if(fk_operation === 'LIST_STATEMENT' || fk_operation === 'LIST_EXT_STATEMENT'){
//							if (dj.byId("dateRange1").get("checked"))
//							{
//								dj.byId("from_date1").set("displayedValue","");
//								dj.byId("to_date1").set("displayedValue","");
//								dj.byId("from_date1").set("disabled", false);
//								dj.byId("to_date1").set("disabled", false);
//								m.toggleRequired("from_date1", true);
//								m.toggleRequired("to_date1", true);
//							}
//							else
//							{								
//								dj.byId("from_date1").set("disabled", true);
//								dj.byId("to_date1").set("disabled", true);
//								m.toggleRequired("from_date1", false);
//								m.toggleRequired("to_date1", false);								
//							}								
//					}
//					});
				
				m.connect("account_no", "onBlur", function()
					{
					var fk_operation = getParameterByName('operation');
					if(fk_operation === 'LIST_CC_STATEMENT'){

						var str = dj.byId("account_no").get("value");
					    //var res = str.slice(0, 4)+" "+str.slice(4, 8)+" "+str.slice(8, 12)+" "+str.slice(12, 16);
//						var res = str.slice(0, 4)+" XXXX XXXX "+str.slice(12, 16);

//						dj.byId("account_no").set("value",res);
					}
					});
				//ends
				
				// Check for valid dates
				m.connect("account_no", "onChange" , _fieldValidation);
				
				m.connect("account_no", "onChange", function(){
					dj.byId("account_no").set("state","");
				});
				
				m.connect("Current Day","onChange", function(){
					if(dj.byId("Current Day").get("checked"))
						{
							dj.byId("create_date").set("displayedValue", dj.byId("today").get("value"));
							dj.byId("create_date2").set("displayedValue", dj.byId("today").get("value"));
						}
				});
				
				m.connect("Previous Day","onChange", function(){
					if(dj.byId("Previous Day").get("checked"))
						{
							dj.byId("create_date").set("displayedValue", dj.byId("yesterday").get("value"));
							dj.byId("create_date2").set("displayedValue", dj.byId("yesterday").get("value"));
						}
				});
				
				m.connect("Current Month","onChange", function(){
					if(dj.byId("Current Month").get("checked"))
						{
						// if today is 1st day of the month, then we set dates for today
						  if(dj.byId("currentMonthStart").get("value") === dj.byId("today").get("value"))
							{
								dj.byId("create_date").set("displayedValue", dj.byId("today").get("value"));
								dj.byId("create_date2").set("displayedValue", dj.byId("today").get("value"));
							}
						else
							{
								dj.byId("create_date").set("displayedValue", dj.byId("currentMonthStart").get("value"));
								dj.byId("create_date2").set("displayedValue", dj.byId("today").get("value"));
							}
						}
				});
				
				m.connect("Previous Month","onChange", function(){
					if(dj.byId("Previous Month").get("checked"))
						{
							dj.byId("create_date").set("displayedValue", dj.byId("previousMonthStart").get("value"));
							dj.byId("create_date2").set("displayedValue", dj.byId("previousMonthEnd").get("value"));
						}
				});
				
				//Customization Starts
				
				m.connect("Current Day1","onChange", function(){
					if(dj.byId("Current Day1").get("checked"))
						{
							dj.byId("create_datev").set("displayedValue", dj.byId("today").get("value"));
							dj.byId("create_date2v").set("displayedValue", dj.byId("today").get("value"));
						}
				});
				
				m.connect("Previous Day1","onChange", function(){
					if(dj.byId("Previous Day1").get("checked"))
						{
							dj.byId("create_datev").set("displayedValue", dj.byId("yesterday").get("value"));
							dj.byId("create_date2v").set("displayedValue", dj.byId("yesterday").get("value"));
						}
				});
				
				m.connect("any_date","onChange", function(){
					if(dj.byId("any_date").get("checked"))
						{
							dj.byId("create_datev").set("displayedValue", "");
							dj.byId("create_date2v").set("displayedValue", "");
						}
				});
				m.connect("Current Month1","onChange", function(){
					if(dj.byId("Current Month1").get("checked"))
						{
						// if today is 1st day of the month, then we set dates for today
						  if(dj.byId("currentMonthStart1").get("value") === dj.byId("today").get("value"))
							{
								dj.byId("create_datev").set("displayedValue", dj.byId("today").get("value"));
								dj.byId("create_date2v").set("displayedValue", dj.byId("today").get("value"));
							}
						else
							{
								dj.byId("create_datev").set("displayedValue", dj.byId("currentMonthStart").get("value"));
								dj.byId("create_date2v").set("displayedValue", dj.byId("today").get("value"));
							}
						}
				});
				
				m.connect("Previous Month1","onChange", function(){
					if(dj.byId("Previous Month1").get("checked"))
						{
							dj.byId("create_datev").set("displayedValue", dj.byId("previousMonthStart").get("value"));
							dj.byId("create_date2v").set("displayedValue", dj.byId("previousMonthEnd").get("value"));
						}
				});
				
				
				//ends
				
				
				
				if(d.byId("TransactionSearchForm")) 
				{
						m.connect("TransactionSearchForm", "onSubmit",  function(/*Event*/ e)
						{							
							var entity_field	=	dj.byId("entity"),
							account_no_field	=	dj.byId("account_no"),
							displayMessage  = 	"This value is required";
							var hideTT;
							if(entity_field)
							{
								if (e && (account_no_field.get("value") === "" || entity_field.get("value") === "")) 
								{
									_fieldValidation;
									e.preventDefault();
								}
								displayMessage = misys.getLocalization('accountStatementErrorToolTip', [entity_field.get("value"),account_no_field.get("value")]);
								
								//focus on the widget and set state to error and display a tool tip indicating the same
								if("S" + entity_field.get("value") === "S")
								{
									entity_field.set("focus", true);
									entity_field.set("state","Error");
									dj.hideTooltip(entity_field.domNode);
									dj.showTooltip(displayMessage, entity_field.domNode, 0);
									hideTT = function() {dj.hideTooltip(entity_field.domNode);};
									setTimeout(hideTT, 1500);
								}
							}
							if (e && (account_no_field.get("value") === "")) 
							{
								_fieldValidation;
								e.preventDefault();
							}
							displayMessage = misys.getLocalization('accountStatementErrorToolTip', [account_no_field.get("value")]);
							
							if(dj.byId("export_list").get("value") === "screen")
							{
								dj.byId("export_list").set("value","");
							}
							
							/*if(dj.byId("export_list").get("value") === "")
							{
								dj.byId("account_no").set("value","");
							}*/
							
							if(!( dj.byId('account_id') && dj.byId('account_id').get('value')))
							{
								if("S" + account_no_field.get("value") === "S")
								{
									account_no_field.set("focus", true);
									account_no_field.set("state","Error");
									dj.hideTooltip(account_no_field.domNode);
									dj.showTooltip(displayMessage, account_no_field.domNode, 0);
									hideTT = function() {dj.hideTooltip(account_no_field.domNode);};
									setTimeout(hideTT, 1500);
								}
							}
							var fk_operation = getParameterByName('operation');

							if(fk_operation === 'LIST_STATEMENT' || fk_operation === 'LIST_CC_STATEMENT' || fk_operation === 'LIST_EXT_STATEMENT'){
							if (dj.byId("dateRange").get("checked") && (dj.byId("from_date").get("displayedValue") === "" || dj.byId("to_date").get("displayedValue") === ""))
							{
								m.toggleRequired("from_date", true);
								m.toggleRequired("to_date", true);
								_validateFromDate();
								_validateToDate();
								_validateDateRange();
								e.preventDefault();
							}
							}
							

							if(fk_operation === 'LIST_STATEMENT' || fk_operation === 'LIST_EXT_STATEMENT'){
								if (dj.byId("dateRange1").get("checked") && (dj.byId("from_date1").get("displayedValue") === "" || dj.byId("to_date1").get("displayedValue") === ""))
								{
									m.toggleRequired("from_date1", true);
									m.toggleRequired("to_date1", true);
									_validateFromDate1();
									_validateToDate1();
									_validateDateRange1();
									e.preventDefault();
								}
							}
							
						});
					}
				
				m.connect("from_date", "onChange" , function(){
					_validateFromDate();
					_validateDateRange();
					if(flagBtn==1) {
						dojo.query('input:submit', 'TransactionSearchForm').attr("disabled","true");
					} else {
						dojo.query('input:submit', 'TransactionSearchForm').removeAttr("disabled");
					}	
					if(dj.byId("from_date"))
						{
							dj.byId("create_date").set("value", dj.byId("from_date").get("value"));
						}
				});
				
				m.connect("from_date1", "onChange" , function(){
					_validateFromDate1();
					_validateDateRange1();
					if(flagBtn==1) {
						dojo.query('input:submit', 'TransactionSearchForm').attr("disabled","true");
					} else {
						dojo.query('input:submit', 'TransactionSearchForm').removeAttr("disabled");
					}
					if(dj.byId("from_date1"))
						{
							dj.byId("create_datev").set("value", dj.byId("from_date1").get("value"));
						}
				});
				
				m.connect("to_date", "onBlur" , function(){
					_validateToDate();
					_validateDateRange();
					if(flagBtn==1) {
						dojo.query('input:submit', 'TransactionSearchForm').attr("disabled","true");
					} else {
						dojo.query('input:submit', 'TransactionSearchForm').removeAttr("disabled");
					}
					if(dj.byId("to_date"))
						{
							dj.byId("create_date2").set("value", dj.byId("to_date").get("value"));
						}
				});
				
				m.connect("to_date1", "onBlur" , function(){
					_validateToDate1();
					_validateDateRange1();
					if(dj.byId("to_date1"))
						{
							dj.byId("create_date2v").set("value", dj.byId("to_date1").get("value"));
						}
				});
				
				m.connect("account_type", "onChange" , function(){					
					if(dj.byId("account_type").get("value") === '02')
						{
							dj.byId("dateRange").reset();
							d.style("dateRanges", "display", "none");	
							d.style("note_div", "display", "none");	
						}			
					else
						{
							d.style("note_div", "display", "block");
							d.style("dateRanges", "display", "block");
						}
				});				
				// CUstomization Starts
				m.connect("account_type", "onChange" , function(){	
					var fk_operation = getParameterByName('operation');
					if(dj.byId("account_type").get("value") === '02')
						{
							dj.byId("dateRange1").reset();
							d.style("dateRanges1", "display", "none");	
							
						}			
					else
						{
						if(fk_operation != 'LIST_CC_STATEMENT'){
							d.style("dateRanges1", "display", "block");
						}
						}
				});				
				//end
				m.connect("entity", "onChange", function(){
					if(dj.byId("entity").get("value")=== "*"||dj.byId("entity").get("value")==="**")
						{
							dj.byId("entity").set("value","");
							dijit.byId("entity").focus();
							m.showTooltip(m.getLocalization('entityInputError'),d.byId("entity"),0);
						}
					if(dj.byId("account_no"))
					{
						dj.byId("account_no").set("value", "");
						dj.byId("account_id").set("value", "");
					}
					if(dj.byId("bank_abbv_name"))
		    		{
		    			dj.byId("bank_abbv_name").set("value","");
		    		}
					if(dj.byId("entity").get("value") !== "")
					{
						dj.byId("entity").set("state","");
						dj.byId("account_no").set("state","");
					}
					populateBanks();
				});
				
				// fix a problem with this grid that it doesn't size properly, 
				// truncating the last column
				d.query(".dojoxGrid").forEach(function(g){
					m.connect(g.id, "_onFetchComplete", function(){
						m.resizeGrids();
					});
				});
			},
			
			/*
			 * For External Account PopUp
			 */
			
			/**
			 * <h4>Summary:</h4>
			 * This function is for showing user account dialog
			 * @param String
			 * @param String[]
			 * @param String
			 * @param String
			 * @param String
			 * @param String
			 * @param String
			 * @param String
			 * @param String
			 * @param String
			 * @param String 
			 * @param boolean
			 * @param String
			 * @param String[]
			 * @param String
			 * @param String
			 *@method  showSearchUserAccountsDialog     
			 */
			showSearchExtAccountsDialog : function( /*String*/ type,
													 /*String[]*/ fields, 
													 /*String*/ excludedValueField,
													 /*String*/ entityField,
													 /*String*/ drCr,
													 /*String*/ productTypes,
													 /*String*/ dimensions, 
													 /*String*/ title,
													 /*String*/ parameter,
													 /*String*/ companyId,
								 					 /*String*/ action, 
								 					 /*boolean*/ isQueryReadStore, 
								 					 /*String*/ userAction,
								 					 /*String[]*/ ccy_code_fields,
								 					 /*String*/ accountType,
								 					 /*String*/ excludedaccttype){
					//  summary:
					//        Open a popup window to perform the search in the available list of user accounts
					var url = [],
					query = {},
					contentURL = "/screen/AjaxScreen/action/",
					queryStore = {},
					urlAction = "GetStaticData",
					urlScreen = "AjaxScreen/action/GetStaticDataPopup",
					onLoadCallback,
					entity,
					excludedValue,
					excludedAcctTypeValue;
		
					if (dj.byId(entityField))
					{
						entity = dj.byId(entityField).get('value'); 
						
						if( dj.byId("applicant_abbv_name"))
							{
							var recipient = dj.byId("applicant_abbv_name").get('value');
							if ((entity === "")&&(recipient === ""))
							{
								console.debug("[misys.form.common] cannot select an account if entity is mandatory");
								m.showTooltip(m.getLocalization("entitynotselected"), document.activeElement, ["after"]);
								return;
							}	
							}
						else if((entity === ""))
							{
								console.debug("[misys.form.common] cannot select an account if entity is mandatory");
								m.showTooltip(m.getLocalization("entitynotselected"), document.activeElement, ["after"]);
								return;
							}
					}
					else if(misys._config.isEntityRequired)
					{
						console.debug("[misys.form.common] cannot select an account as user does not have any entity level permission");
						m.showTooltip(m.getLocalization("entitynotselected"), document.activeElement, ["after"]);
						return;
					}
					
					if (dj.byId(excludedValueField))
					{
					    excludedValue = dj.byId(excludedValueField).get('value'); 
					    if (excludedValue === "")
					     {
					         console.debug("[misys.form.common] cannot select an account if excluded value is mandatory");
					         return;
					     }
					}
					var ccyValues = [];
					if (ccy_code_fields && ccy_code_fields !== "")
					{
						var ccyArray = ccy_code_fields.split(",");
						for(var i in ccyArray)
						{
							if (dj.byId(ccyArray[i]))
							{
								ccyValues.push(dj.byId(ccyArray[i]).get('value'));
							}
						}
					}
											
					// Check that the dimensions have a trailing semi-colon
					// as it will be appended to other rules later
					if(dimensions.slice(dimensions.length - 1) !== ";") {
						dimensions += ";";
					}
					
					contentURL += urlAction;
					queryStore.option = type;
					queryStore.user_action = userAction;
					queryStore.fields = fields;
					queryStore.entity = entity;
					queryStore['excluded-value'] = excludedValue;
					queryStore['dr-cr'] = drCr;
					queryStore['product-types'] = productTypes;
					queryStore.parameter = parameter;
					queryStore.companyId = companyId;
					queryStore.accountType = accountType;
					queryStore.ownerType = "05";
					
					if(productTypes.length > 0 && "FX" === productTypes && parameter.indexOf("ownerType:") > -1) {
						queryStore.ownerType = parameter.substring(10);
					}
					
					
					if(ccyValues.length > 0){
						queryStore.ccy_codes = ccyValues.join(",");
					}
					url.push("/screen/", urlScreen);
					query.option = type;
					query.dimensions = dimensions;
					
					if(urlScreen){
						query.popupType = "LIST_DATA";
					}
					
					if (companyId) {
						query.companyid = companyId;
					}
					
					console.debug("[misys.form.common] Retrieving grid content from URL", contentURL);
					
					if (!isQueryReadStore) {
						// Load data
						onLoadCallback = function() {
							var grid = dj.byId(type + "data_grid");
							grid.showMessage(grid.loadingMessage);
							m.grid.setStoreURL(grid, m.getServletURL(contentURL), queryStore);
						};
					}
					
					m.dialog.show("URL", "", title, null, onLoadCallback, m.getServletURL(url.join("")), null, null, query);
					 m.connect("accountNo", "onKeyPress", function(evnt){
			                                        if(evnt.keyCode === dojo.keys.ENTER){
			                                                m.grid.filter(dj.byId('exteranlaccountdata_grid'), ['ACCOUNTNOTEMP'], ['accountNo']);
			                                  }
			                                });
			                                m.connect("curCode", "onKeyPress", function(evnt){
			                                        if(evnt.keyCode === dojo.keys.ENTER){
			                                                m.grid.filter(dj.byId('exteranlaccountdata_grid'), ['CURCODE'], ['curCode']);
			                                  }
		                                });
			                                m.connect("descriptionDialog", "onKeyPress", function(evnt){
			                                        if(evnt.keyCode === dojo.keys.ENTER){
			                                                m.grid.filter(dj.byId('exteranlaccountdata_grid'), ['DESCRIPTION'], ['descriptionDialog']);
			                                  }
			                                });
			                                m.connect("bankName", "onKeyPress", function(evnt){
		                                        if(evnt.keyCode === dojo.keys.ENTER){
		                                                m.grid.filter(dj.byId('exteranlaccountdata_grid'), ['BANKNAME'], ['bankName']);
		                                  }
		                                });
			                                m.connect("bankCode", "onKeyPress", function(evnt){
		                                        if(evnt.keyCode === dojo.keys.ENTER){
		                                                m.grid.filter(dj.byId('exteranlaccountdata_grid'), ['ISOCODE'], ['bankCode']);
		                                  }
		                                });
				},
/*
 * External Account Popup End
 */

				
				/*
				 * For Account Statement PopUp
				 */
				
				/**
				 * <h4>Summary:</h4>
				 * This function is for showing user account dialog
				 * @param String
				 * @param String[]
				 * @param String
				 * @param String
				 * @param String
				 * @param String
				 * @param String
				 * @param String
				 * @param String
				 * @param String
				 * @param String 
				 * @param boolean
				 * @param String
				 * @param String[]
				 * @param String
				 * @param String
				 *@method  showSearchUserAccountsDialog     
				 */
				showSearchUserAccountsDialog : function( /*String*/ type,
														 /*String[]*/ fields, 
														 /*String*/ excludedValueField,
														 /*String*/ entityField,
														 /*String*/ drCr,
														 /*String*/ productTypes,
														 /*String*/ dimensions, 
														 /*String*/ title,
														 /*String*/ parameter,
														 /*String*/ companyId,
									 					 /*String*/ action, 
									 					 /*boolean*/ isQueryReadStore, 
									 					 /*String*/ userAction,
									 					 /*String[]*/ ccy_code_fields,
									 					 /*String*/ accountType,
									 					 /*String*/ excludedaccttype){
						//  summary:
						//        Open a popup window to perform the search in the available list of user accounts
						var url = [],
						query = {},
						contentURL = "/screen/AjaxScreen/action/",
						queryStore = {},
						urlAction = "GetStaticData",
						urlScreen = "AjaxScreen/action/GetStaticDataPopup",
						onLoadCallback,
						entity,
						excludedValue,
						excludedAcctTypeValue;
			
						if (dj.byId(entityField))
						{
							entity = dj.byId(entityField).get('value'); 
							
							if( dj.byId("applicant_abbv_name"))
								{
								var recipient = dj.byId("applicant_abbv_name").get('value');
								if ((entity === "")&&(recipient === ""))
								{
									console.debug("[misys.form.common] cannot select an account if entity is mandatory");
									m.showTooltip(m.getLocalization("entitynotselected"), document.activeElement, ["after"]);
									return;
								}	
								}
							else if((entity === ""))
								{
									console.debug("[misys.form.common] cannot select an account if entity is mandatory");
									m.showTooltip(m.getLocalization("entitynotselected"), document.activeElement, ["after"]);
									return;
								}
						}
						else if(misys._config.isEntityRequired)
						{
							console.debug("[misys.form.common] cannot select an account as user does not have any entity level permission");
							m.showTooltip(m.getLocalization("entitynotselected"), document.activeElement, ["after"]);
							return;
						}
						
						if (dj.byId(excludedValueField))
						{
						    excludedValue = dj.byId(excludedValueField).get('value'); 
						    if (excludedValue === "")
						     {
						         console.debug("[misys.form.common] cannot select an account if excluded value is mandatory");
						         return;
						     }
						}
						var ccyValues = [];
						if (ccy_code_fields && ccy_code_fields !== "")
						{
							var ccyArray = ccy_code_fields.split(",");
							for(var i in ccyArray)
							{
								if (dj.byId(ccyArray[i]))
								{
									ccyValues.push(dj.byId(ccyArray[i]).get('value'));
								}
							}
						}
												
						// Check that the dimensions have a trailing semi-colon
						// as it will be appended to other rules later
						if(dimensions.slice(dimensions.length - 1) !== ";") {
							dimensions += ";";
						}
						
						contentURL += urlAction;
						queryStore.option = type;
						queryStore.user_action = userAction;
						queryStore.fields = fields;
						queryStore.entity = entity;
						queryStore['excluded-value'] = excludedValue;
						queryStore['dr-cr'] = drCr;
						queryStore['product-types'] = productTypes;
						queryStore.parameter = parameter;
						queryStore.companyId = companyId;
						queryStore.accountType = accountType;
						queryStore.ownerType = "01";
						
						if(productTypes.length > 0 && "FX" === productTypes && parameter.indexOf("ownerType:") > -1) {
							queryStore.ownerType = parameter.substring(10);
						}
						
						
						if(ccyValues.length > 0){
							queryStore.ccy_codes = ccyValues.join(",");
						}
						url.push("/screen/", urlScreen);
						query.option = type;
						query.dimensions = dimensions;
						
						if(urlScreen){
							query.popupType = "LIST_DATA";
						}
						
						if (companyId) {
							query.companyid = companyId;
						}
						
						console.debug("[misys.form.common] Retrieving grid content from URL", contentURL);
						
						if (!isQueryReadStore) {
							// Load data
							onLoadCallback = function() {
								var grid = dj.byId(type + "data_grid");
								grid.showMessage(grid.loadingMessage);
								m.grid.setStoreURL(grid, m.getServletURL(contentURL), queryStore);
							};
						}
						
						m.dialog.show("URL", "", title, null, onLoadCallback, m.getServletURL(url.join("")), null, null, query);
						 m.connect("accountNo", "onKeyPress", function(evnt){
				                                        if(evnt.keyCode === dojo.keys.ENTER){
				                                                m.grid.filter(dj.byId('useraccountdata_grid'), ['ACCOUNTNOTEMP'], ['accountNo']);
				                                  }
				                                });
				                                m.connect("curCode", "onKeyPress", function(evnt){
				                                        if(evnt.keyCode === dojo.keys.ENTER){
				                                                m.grid.filter(dj.byId('useraccountdata_grid'), ['CURCODE'], ['curCode']);
				                                  }
			                                });
				                                m.connect("descriptionDialog", "onKeyPress", function(evnt){
				                                        if(evnt.keyCode === dojo.keys.ENTER){
				                                                m.grid.filter(dj.byId('useraccountdata_grid'), ['DESCRIPTION'], ['descriptionDialog']);
				                                  }
				                                });
					},
	/*
	 * Account Statment Popup End
	 */
			exportABStatementListToFormat : function( /*String*/ pdfOption) {
				
				//as options always will be upper case
				// in module files, convert the final option to upper case
				pdfOption = pdfOption.toUpperCase();
				_populateDateRange();
				_populateDateRange1();
				var url = ["/screen/AccountBalanceScreen?operation=LIST_STATEMENTS"];
				url.push("&export_list_option=", pdfOption);
				url.push("&filename=", "AccountStatement.pdf");
				url.push("&in_memory_export=", "true");
				url.push("&type=", "export");
				if(dj.byId("entity"))
				{
					url.push("&entity=", dj.byId("entity").get("value"));
				}
				url.push("&account_no=", dj.byId("account_no").get("value"));
				url.push("&stmtrange=", dj.byId("rangeOption").get("value"));
				url.push("&stmtrange1=", dj.byId("rangeOption").get("value"));
				url.push("&create_date=", dj.byId("create_date").get("displayedValue"));
				url.push("&create_date2=", dj.byId("create_date2").get("displayedValue"));
				url.push("&create_datev=", dj.byId("create_datev").get("displayedValue"));
				url.push("&create_date2v=", dj.byId("create_date2v").get("displayedValue"));
				url.push("&owner_type=", dj.byId("owner_type").get("value"));
				url.push("&bic_code=", dj.byId("bic_code").get("value"));
				_openPopup(misys.getServletURL(url.join("")));
			},		
			
			onFormLoad : function() {
				m.connect("export_list_option", "onChange", _setExportFileName);
				m.connect("bank_abbv_name", "onChange", _handleBankOnChangeFields);
				
				dj.byId("from_date").attr("required","true");
				dj.byId("to_date").attr("required","true");
				
//				dj.byId("Current Day").set("checked" , false);

				d.style("rangeParametersDiv","display","none");
				var fk_operation = getParameterByName('operation');
				var fk_featureid = getParameterByName('featureid');
				if(!dj.byId("dateRange").get("checked") && dj.byId("from_date") && dj.byId("to_date"))
					{
						dj.byId("from_date").reset();
						dj.byId("to_date").reset();
						dj.byId("from_date").set("disabled", true);
						dj.byId("to_date").set("disabled", true);
					}
									
				if(dj.byId("bank_abbv_name") && dj.byId("bank_abbv_name").get("value") === "")
				{
					dj.byId("bank_abbv_name").set("required",false);
				}	
				
				
				/*if(fk_operation === 'LIST_STATEMENTS')
				{
					dj.byId("any_date").set("checked" , true);
				}*/
					
				if(fk_operation === 'LIST_EXT_STATEMENT')
				{
					d.style("chequerow_row", "display", "none");
				}

				if(fk_operation != 'LIST_CC_STATEMENT'){
					var ac_no = dj.byId("account_no").get("value");
					if(fk_featureid === null)
					{
						if(ac_no === "" && formloading === true)
						{
							dj.byId("any_date").set("checked" , true);
							dj.byId("Current Day").set("checked" , true);
						}
					}
					else
					{
						if(fk_featureid !== "")
						{
							//if(ac_no === "" && formloading === true)
							//{
								dj.byId("any_date").set("checked" , true);
								dj.byId("Current Day").set("checked" , true);
							//}
						}
					}

					/*var ac_no = dj.byId("account_no").get("value");
					if(ac_no === "" && formloading === true || fk_featureid !== "")
					{
						dj.byId("any_date").set("checked" , true);
					}*/
				 if(!dj.byId("dateRange1").get("checked") && dj.byId("from_date1") && dj.byId("to_date1"))
					{
						dj.byId("from_date1").reset();
						dj.byId("to_date1").reset();
						dj.byId("from_date1").set("disabled", true);
						dj.byId("to_date1").set("disabled", true);
					}
				}
				// Check if any range has been selected, if not default to previous day
				var isChecked =  false;
				
				d.forEach(range_options ,function(node, i)
						{
							if (dj.byId(node))
							{
								if(dj.byId(node).get("checked"))
								 {
								 	isChecked =  true;								 	
								 }
							}
						});	
				
				if(!dj.byId("dateRange").get("checked"))
					{
						if(!isChecked)
						{
							dj.byId("Previous Day").set("checked" , true);
						}
					}	
				
				if(fk_operation != "LIST_CC_STATEMENT"){							
					if(!dj.byId("dateRange1").get("checked"))
					{
						if(!isChecked)
						{
							dj.byId("Previous Day1").set("checked" , true);
//							dj.byId("create_datev").set("displayedValue", dj.byId("yesterday1").get("value"));
//							dj.byId("create_date2v").set("displayedValue", dj.byId("yesterday1").get("value"));
							
						}
					}	
				}
				
				
				if(dj.byId("account_type").get("value") === '02')
					{
						dj.byId("dateRange").reset();
						d.style("dateRanges", "display", "none");								
					}	
				if(dj.byId("account_type").get("value") === '02')
				{
					dj.byId("dateRange1").reset();
					d.style("dateRanges1", "display", "none");								
				}	
					
				m.toggleRequired("entity", true);
				m.toggleRequired("account_no", true);
					populateBanks();
				
				if(dj.byId("bank_name_hidden") && dj.byId("bank_name_hidden").get("value") !== '' && dj.byId("bank_abbv_name"))
				{
					if(dj.byId("bank_abbv_name").get("value") === '')
					{
						formloading = false;
					}
					dj.byId("bank_abbv_name").set("value", dj.byId("bank_name_hidden").get("value"));
				}
				m.toggleRequired("entity", true);
				
				if(dj.byId("account_no").get("value") === "" && formloading === "true")
				{
					m.dialog.show("ERROR", m.getLocalization("accountInputError"));
					return;
				}	
				m.connect("account_no", "onChange", function() {
					if(dj.byId("bank_abbv_name") && dj.byId("account_no") && dj.byId("account_no").get("value") !== "" && dj.byId("bank_abbv_name").get("value") === '')
					{	
						formloading = false;
						dj.byId("bank_abbv_name").set("value", m._config.customerBankName);
					}
				});

			}
		});
	})(dojo, dijit, misys);//Including the client specific implementation
       