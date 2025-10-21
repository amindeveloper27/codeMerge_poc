dojo.provide('misys.client.binding.cash.create_chqService_client');

(function(/*Dojo*/d, /*Dijit*/dj, /*Misys*/m) {
	
	
	function _validateNoOfChequeBooks()
	{
		//Summary:
		// Method to validate the minimum and maximum Number of cheque books that can be requested.
		
		//If the field is not empty
		if("S" + this.get("value") !== "S")
		{
			var noOfChequeBooks = this.get("value"),
				errorMessage	= "";
			//If Cheque Book Minimum Maximum configuration found
			if(misys._config._isNoOfChqBookConfigMissing === false)
			{
				if(misys._config.isMultiBank===true){
					var bank = dj.byId("customer_bank").get("value");
					if(noOfChequeBooks < misys._config.perBankChequeMin[bank])
					{
						this.set("value", "");
						errorMessage =  m.getLocalization("minChqBooksRequest",[misys._config.perBankChequeMin[bank]]);
						//this.set("state","Error");
						dj.hideTooltip(this.domNode);
						dj.showTooltip(errorMessage, this.domNode, 0);
						hideTT = function() {
							dj.hideTooltip(this.domNode);
						};
						setTimeout(hideTT, 1000);
						return;
					}
					if(noOfChequeBooks > misys._config.perBankChequeMax[bank])
					{ 
						this.set("value", "");
						errorMessage =  m.getLocalization("maxChqBooksRequest",[misys._config.perBankChequeMax[bank]]);
					 	//this.set("state","Error");
						dj.hideTooltip(this.domNode);
						dj.showTooltip(errorMessage, this.domNode, 0);
						hideTT = function() {
							dj.hideTooltip(this.domNode);
						};
						setTimeout(hideTT, 1000);
						return;
					}
				}
				else{
					if(noOfChequeBooks < misys._config._noOfChqBooksMin)
					{
						this.set("value", "");
						errorMessage =  m.getLocalization("minChqBooksRequest",[misys._config._noOfChqBooksMin]);
						//this.set("state","Error");
						dj.hideTooltip(this.domNode);
						dj.showTooltip(errorMessage, this.domNode, 0);
						hideTT = function() {
							dj.hideTooltip(this.domNode);
						};
						setTimeout(hideTT, 1000);
						return;
					}
					if(noOfChequeBooks > misys._config._noOfChqBooksMax)
					{ 
						this.set("value", "");
						errorMessage =  m.getLocalization("maxChqBooksRequest",[misys._config._noOfChqBooksMax]);
					 	//this.set("state","Error");
						dj.hideTooltip(this.domNode);
						dj.showTooltip(errorMessage, this.domNode, 0);
						hideTT = function() {
							dj.hideTooltip(this.domNode);
						};
						setTimeout(hideTT, 1000);
						return;
					}
				}
			}
			else
			{
				this.set("value", "");
				errorMessage =  m.getLocalization("minMaxChqBooksRequestConfigMissing");
				//this.set("state","Error");
				dj.hideTooltip(this.domNode);
				dj.showTooltip(errorMessage, this.domNode, 0);
				hideTT = function() {
					dj.hideTooltip(this.domNode);
				};
				setTimeout(hideTT, 1000);
				return;
			}
		}
	}
	
	/**
	 * called after selecting a deliveryMode
	 */
	function _deliveryModeChangeHandler() {
		if(dj.byId("adv_send_mode")){
			if (dj.byId("adv_send_mode").get("value") === 'Collect from Branch' || dj.byId("adv_send_mode").get("value") === '08') {
			
				d.style("delivery_mode_08_div", "display", "block");
				m.toggleFields(true,null,['collecting_bank_code', 'collecting_branch_code']);
				
				dj.byId("collecting_bank_code").set("readOnly",true);
				dj.byId("collecting_branch_code").set("readOnly",true);
			}  
			else {
				d.style("delivery_mode_08_div", "display", "none"); 
				m.toggleFields(false,null,['collecting_bank_code', 'collecting_branch_code','mailing_other_name_address','mailing_other_postal_code','mailing_other_country']);
			} 
		}
	}
	
	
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
		
		
		d.mixin(m, {			
			onFormLoad : function() {
				if(misys && misys._config && misys._config.option_for_app_date === "SCRATCH")
				{
					onLoad = false;
				}
				if(misys._config.isMultiBank && dj.byId("customer_bank")){
					populateBanks(true);
				}
				if(dj.byId("adv_send_mode") && dj.byId("adv_send_mode").get("value") !== "")
				{
					_deliveryModeChangeHandler();
				}
				if(misys._config.nickname==="true" && dj.byId("applicant_act_nickname") && dj.byId("applicant_act_nickname").get("value")!=="" && d.byId("nickname")){
					m.animate("fadeIn", d.byId("nickname"));
					d.style("nickname","display","inline");
					d.byId("nickname").innerHTML = dj.byId("applicant_act_nickname").get("value");
				}else{
					m.animate("wipeOut", d.byId("applicant_act_nickname_row"));
				}
				if(misys._config.isMultiBank && dj.byId("issuing_bank_name") && dj.byId("issuing_bank_name").get("value")!==""){
					dj.byId("customer_bank").set("value", dj.byId("issuing_bank_name").get("value"));
					if(dj.byId("cheque_number_range") ){
						dj.byId("cheque_number_range").set("value", misys._config.perBankChequeNumberRange[dj.byId("customer_bank").get("value")]);
					}
					if(dijit.byId("sub_product_code") && dijit.byId("sub_product_code").get("value")==="CQBKR"){
						populateDeliveryModes();
					}
					if(dj.byId("adv_send_mode") && dj.byId("adv_send_mode_hidden"))
					{
						dj.byId("adv_send_mode").set("value", dj.byId("adv_send_mode_hidden").get("value"));
					}
				}
				
				if((dj.byId("option")&& (dj.byId("option").get("value") === 'COCQS')) || (dj.byId("subproductcode") && dj.byId("subproductcode").get("value")==='COCQS'))
				{
					if (dj.byId("cheque_type").get("value") == '01') {
						console.log(d.byId("labelId").innerHTML);
						d.byId("labelId").innerHTML = m.getLocalization('cashier_order_label');
					}
				}
				
				if(dj.byId("adv_send_mode"))
				{
					_deliveryModeChangeHandler();
				}
				
				//_setApplicantReference();
				if(dj.byId("option") &&  dj.byId("option").get("value")==='COCQI')
				{
				 	var chqType = dj.byId("chqType").get("value");
					if(chqType === '01')
						{
							d.style("co_inquiry_disclaimer","display","block");
							d.style("chq_inquiry_disclaimer","display","none");
						}
					else if (chqType === '02')
						{
							d.style("chq_inquiry_disclaimer","display","block");
							d.style("co_inquiry_disclaimer","display","none");
						}
				}
				if(dijit.byId("chqType"))
				{
					dijit.byId("chqType").set("value","");
				}
				
			},
			
			bind : function() {		
				
				m.connect("entity", "onChange", function(){	
					onLoad= false;
					if(dj.byId("applicant_act_nickname")){
						dj.byId("applicant_act_nickname").set("value", "");
					}

					if(misys._config.isMultiBank && dj.byId("customer_bank")){
						dj.byId("customer_bank").set("value", "");
						populateBanks();
					}
					//_setApplicantReference();
					//Below code is to clear the applicant account information.
					//As COCQI and Other SubProducts (COCQS, CQBKR) are using different ids we are doing jimix
					if(dijit.byId("sub_product_code") && dijit.byId("sub_product_code").get("value")!=='COCQI'){
						dj.byId("applicant_act_name").set("value", "");
						if(dj.byId("account_no")){
							dj.byId("account_no").set("value", "");
						}
						if(dj.byId("cheque_number_from")){
							dj.byId("cheque_number_from").set("value", "");
						}
						if(dj.byId("cheque_number_to")){
							dj.byId("cheque_number_to").set("value", "");
						}
						if(dj.byId("customer_bank")){
							dj.byId("customer_bank").set("value", "");
						}
						if(dj.byId("no_of_cheque_books")){
							dj.byId("no_of_cheque_books").set("value", "");
						}
					}else{
						dj.byId("account_no").set("value", "");
						dj.byId("chqNumberFrom").set("value", "");
						dj.byId("chqNumberTo").set("value", "");
						if(dj.byId("customer_bank")){
							dj.byId("customer_bank").set("value", "");
						}
					}
				});
				
				m.connect("applicant_act_name", "onChange", function(){
					if(misys._config.nickname==="true"){
						if(dj.byId("applicant_act_nickname") && dj.byId("applicant_act_nickname").get("value")!==""){
							d.style("label", "display", "inline-block");
							m.animate("fadeIn", d.byId("applicant_act_nickname_row"));
							m.animate("fadeIn", d.byId("nickname"));
							 d.style("nickname","display","inline");
							d.byId("nickname").innerHTML = dj.byId("applicant_act_nickname").get("value");
						}else{
							m.animate("wipeOut", d.byId("applicant_act_nickname_row"));
						}
					}
				});
				
				m.connect("no_of_cheque_books", "onBlur", _validateNoOfChequeBooks);
				m.connect("adv_send_mode", "onChange", _deliveryModeChangeHandler);
				
				m.connect("customer_bank", "onChange", function()
					{
						handleBankChange(onLoad);
						onLoad = false;
					});
				m.connect("applicant_act_name", "onClick", m.validateRequiredField);
				m.connect("entity", "onClick", function() {
						if (this.get("value") == "") 
						{
						 _markFieldAsRequired(this);
						}
				});
				 m.connect("account_no", "onClick",function(){	
					 	if(this.get("value")=="")
					 	{
						 _markFieldAsRequired(this);
					 	}
				});
				
				m.connect("submitButton_label", "onClick", function(){									
					var chequeRow = d.byId("chequeData_row");
					d.style(chequeRow,"display","block");
				});
			
				m.connect("chqType","onChange",function(){
					var chequeType = dj.byId("chqType").get("value");
					var matDateRow = d.byId("matDateFrom_row");
					var matDateTo = d.byId("matDateTo_row");
						if(chequeType === '01')
							{
							d.style(matDateRow,"display","block");
							d.style(matDateTo,"display","block");
							}else{
							d.style(matDateRow,"display","none");
							d.style(matDateTo,"display","none");
							}
					});
			}
			
		});
		
		d.mixin(m, {
		    client : {
		    	prepareScreen : function(){
		    		var chequeData = d.byId("chequeData_row");
					var matDate = d.byId("matDateFrom_row");
					var matDateTo = d.byId("matDateTo_row");
					
					if(chequeData){
							d.style(chequeData,"display","none");
					}
					if(matDateTo){
							d.style(matDateTo,"display","none");
					}
					if(matDate){
							d.style(matDate,"display","none");
					}
		    	}
		    }
		 });
		
//		
		
	})(dojo, dijit, misys);//Including the client specific implementation
       