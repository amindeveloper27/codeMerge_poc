dojo.provide("misys.client.binding.customer.cash.create_ft_mf");

(function(/* Dojo */d, /* Dijit */dj, /* Misys */m) {
	
	
	d.mixin(m._config, {

		initReAuthParams : function() {
			
			var reAuthParams = {
				productCode : 'FT',
				subProductCode : dj.byId("sub_product_code").get("value"),
				transactionTypeCode : '01',
				entity :dj.byId("entity") ? dj.byId("entity").get("value") : "",
				currency : "EGP", // use the EGP as default currency
				amount : "", // use empty for the amount
				bankAbbvName : dj.byId("customer_bank")? dj.byId("customer_bank").get("value") : "",
				
				es_field1 : "", // use empty for the amount
				es_field2 : (dj.byId("beneficiary_account")) ? dj.byId("beneficiary_account").get('value') : ''
			};
			return reAuthParams;
		}
	});
	
	function _GetCustomerReferenceNumber()
	{
		var inputField;
		var entity = "";
		if(dijit.byId('cust_ref_id'))
		    {
		          inputField = dijit.byId('cust_ref_id');      
		    }
		
		if(dijit.byId('entity'))
	    {
			entity = dijit.byId('entity').get("value");      
	    }

		m.xhrPost( {
	        url : m.getServletURL("/screen/AjaxScreen/action/GetCustomerReference"),
	        handleAs    : "json",
	        sync        : true,
	        content : {
	        	customer_no : inputField.get("value"),
	        	entity_abbv_name : entity
	        	
	        },
	        load : _MFCustomerNumber
	  });

	}

	function _MFCustomerNumber(response) {
        var customerNumberSelectWidget;
        if (dj.byId('cust_ref_id'))
        {
         customerNumberSelectWidget = dj.byId('cust_ref_id');
       }
        
        var varData =response;
       
        var dataItems = {
           identifier: 'ID',
           label: 'name',
           items: response
        };
 
        customerNumberSelectWidget.store = new dojo.data.ItemFileReadStore({ data: dataItems, clearOnClose: true});
        var selected;
        if(dj.byId('cust_ref_id')){
        	selected = dj.byId('cust_ref_id').get("value");
        	if(selected !== null || selected !== ""){
        		dj.byId("cust_ref_id").set("value",selected);
        	}
        }
    }

	function _checkCustomerFromHost()
	{
		//Clear the value of Application Account
		//dijit.byId("applicant_act_name").set("value","");
		
		// This function is  used to call the class GetCustomerStatusFromHost for gettting 
		//customer registration status from MF Host and in case of fail response the field is set to blank
		// user not able to submit the transaction
		var fldCustNo;
		var fldAcctNo;
	    if(dijit.byId("cust_ref_id"))
		{
			fldCustNo= dijit.byId("cust_ref_id");
			
		}
	    if(dijit.byId("applicant_act_no"))
		{
	    	fldAcctNo= dijit.byId("applicant_act_no");
			
		}
		if (fldCustNo.get("value") !== "" && fldAcctNo.get("value") !== "")
		{
			m.xhrPost( {
	        url : m.getServletURL("/screen/AjaxScreen/action/GetCustomerStatusFromHost"),
	        handleAs    : "json",
	        sync        : true,
	        content : {
	        	cust_ref_id : fldCustNo.get("value"),
	        	acct_no: fldAcctNo.get("value")
	        },
	        load : _ClearAcctno
			});
		}		
	}
	
	function _IsDecimal(){
        var reg = /^[0-9]*$/;
        if(this)
        {
               if(!reg.test(this.get("value")))
                     {
               this.invalidMessage = m.getLocalization("InvalidNumber");
               return false;
                     }       
        }
        return true;
 }


	function _ShowCustomerStatus(response)
	{
		// The fuction show the customer status as response from MF host.
		var displayMessage = '';
		if(dijit.byId("cust_ref_id"))
		{
		  mf_custno= dijit.byId("cust_ref_id");
		}
		if(response.items.error_MSG != null)
        {
			mf_custno.focus();
            displayMessage = response.items.error_MSG;
            mf_custno.set("value", "");
            mf_custno.set("state", "Error");
            dj.hideTooltip(mf_custno.domNode);
            dj.showTooltip(displayMessage,mf_custno.domNode, 0);                   
        }
		else
		{
			var mf_mode = dijit.byId('mf_mode').get("value");
			if (mf_mode == "SELL")
			{
				if(dijit.byId("cust_ref_id"))
				{
					fldCustNo= dijit.byId("cust_ref_id");
				}
				if(dijit.byId("fund_mf"))
				{
					fldFundMF= dijit.byId("fund_mf");
				}
				if(fldFundMF.get("value") !== "")
				{

					m.xhrPost({
				        url : m.getServletURL("/screen/AjaxScreen/action/GetFundDetails"),
				        handleAs    : "json",
				        sync        : true,
				        content : {
				        	Cust_ref_id : fldCustNo.get("value"),
				        	Fund_mf : fldFundMF.get("value")			       
				        },
				        load : _ShowUnitHeld
				  });
				}
			}
		}
	}
	function _ShowUnitHeld(response){
	    var UnitsHeld;
	    if(dijit.byId("units_held"))
	    {
	      UnitsHeld= dijit.byId("units_held");
	    }
	    UnitsHeld.set("value",response.items.MFType_UH);
	}

	function _showCustNo(response){
	    var field;
	    var UnitPrice;
	    var UnitsHeld;
	if(dijit.byId("mf_custno"))
	{
	  mf_custno= dijit.byId("mf_custno");
	}
	var displayMessage = '';
	          if(response.items.valid === false)
	          {
	        	  field.focus();
	                displayMessage = m.getLocalization("InvalidMFTYPE", [field.get("value")]);
	                field.set("value", "");
	                field.set("state", "Error");
	                dj.hideTooltip(field.domNode);
	                dj.showTooltip(displayMessage,field.domNode, 0);                   
	          }
	          else
	          {
	        	  mf_custno.set("value",response.items.MFType_UP);
	          }

	}
	function _ShowCustomerReference(response)
	{
	     var field;
	     var UnitPrice;
	  if(dijit.byId("applicant_act_no"))
	        {
	              field= dijit.byId("applicant_act_no");
	        }
	  if(dijit.byId("cust_ref_id"))
	  {
		  CustRefID= dijit.byId("cust_ref_id");
	  }
	     var displayMessage = '';
	     	if(response.items.error_MSG != null)
	     	{
	     		field.focus();
               displayMessage = response.items.error_MSG;
               field.set("value", "");
               field.set("state", "Error");
               dj.hideTooltip(field.domNode);
               dj.showTooltip(displayMessage,field.domNode, 0);                   
	     	}	  
	     	else if(response.items.valid == false)
	              {
	            	  field.focus();
	                    displayMessage = m.getLocalization("InvalidCustRef", [field.get("value")]);
	                    field.set("value", "");
	                    field.set("state", "Error");
	                    dj.hideTooltip(field.domNode);
	                    dj.showTooltip(displayMessage,field.domNode, 0);                   
	              }
	              else
	              {
	            	 CustRefID.set("value",response.items.MFType_CR);            	                     
	              }
	}
	function _showFundUnitPrice(response){
	        var field;
	        var UnitPrice;
			  if(dijit.byId("fund_mf"))
			        {
			              field= dijit.byId("fund_mf");
			        }
			  if(dijit.byId("unit_price"))
			  {
				  UnitPrice= dijit.byId("unit_price");
			  }
			  var displayMessage = '';
              if(response.items.error_MSG !=null)
              {
            	  	field.focus();
                    //displayMessage = m.getLocalization("Invalid Fund Code.", [field.get("value")]);
            	  	displayMessage = response.items.error_MSG;
                    field.set("state", "Error");
                    dj.hideTooltip(field.domNode);
                    dj.showTooltip(displayMessage,field.domNode, 0);                   
              }
              else if(response.items.Fund_Available === "false"){
            	  field.focus();
                  //displayMessage = m.getLocalization("Fund is not available on the Mentioned Date.", [field.get("value")]);
            	  //displayMessage = "Fund is not available on the Mentioned Date.";
            	  displayMessage= m.getLocalization("invalidFundDate");
            	  field.set("value", "");
                  field.set("state", "Error");
                  dj.hideTooltip(field.domNode);
                  dj.showTooltip(displayMessage,field.domNode, 0);
              }
              else
              {
            	  UnitPrice.set("value",response.items.MFType_UP);            	                     
              }              
  }
function _showMFDetails(response){
    var field;
    var UnitPrice;
    var UnitsHeld;
if(dijit.byId("fund_mf"))
    {
          field= dijit.byId("fund_mf");
    }
if(dijit.byId("unit_price"))
{
  UnitPrice= dijit.byId("unit_price");
}
if(dijit.byId("units_held"))
{
  UnitsHeld= dijit.byId("units_held");
}
var displayMessage = '';
          if(response.items.valid === false)
          {
        	  field.focus();
//                displayMessage = m.getLocalization("InvalidMFTYPE", [field.get("value")]);
        	  displayMessage = response.items.error_MSG;
        	  	field.set("value", "");                
                UnitPrice.set("value","");
                UnitsHeld.set("value","");
                field.set("state", "Error");
                UnitPrice.set("state", "Error");
                UnitsHeld.set("state", "Error");
                dj.hideTooltip(field.domNode);
                dj.showTooltip(displayMessage,field.domNode, 0);                   
          }
          else
          {
        	  UnitPrice.set("value",response.items.MFType_UP);            	                     
        	  UnitsHeld.set("value",response.items.MFType_UH);
          }          
}

function _ClearAcctno(response)
{
	// The fuction show the customer status as response from MF host.
	if(response.items.valid != true)
	{
		dijit.byId("applicant_act_name").set("value","");
	}
}

function _onChangeSelection()
{
	_getWorkingDayAndUnitPrice();	
}
function _onChangeAccount()
{
	if(dijit.byId('applicant_act_no'))
    {
          inputField = dijit.byId('applicant_act_no');                
    }
	m.xhrPost( {
        url : m.getServletURL("/screen/AjaxScreen/action/GetCustomerNo"),
        handleAs    : "json",
        sync        : true,
        content : {
        	Applicant_act_no : inputField.get("value")
              
              // bank : todo
        },
        load : _ShowCustomerReference
  });
}
function _getWorkingDayAndUnitPrice(){
		var inputField;
		var mf_mode = dijit.byId('mf_mode').get("value");
		if(dijit.byId('fund_mf'))
        {
              inputField = dijit.byId('fund_mf');                
        }
		if(inputField.get("value") !== "")
		{
			if (mf_mode == "BUY")
				{
					m.xhrPost( {
						url : m.getServletURL("/screen/AjaxScreen/action/GetUnitPrice"),
						handleAs    : "json",
						sync        : true,
						content : {
							Fund_mf : inputField.get("value")
						},
						load : _showFundUnitPrice
					});
			}
			else
			{
				_mutualFundSell();
			}
		}
	}
	function _mutualFundSell(){
		var inputField;
		var inputFieldCR;
		if(dijit.byId('fund_mf'))
        {
              inputField = dijit.byId('fund_mf');                
                                
        }
		if(dijit.byId('fund_mf'))
        {
			inputFieldCR = dijit.byId('cust_ref_id');
        }
		if(inputField.get("value") !== "")
		{
	         m.xhrPost( {
	            url : m.getServletURL("/screen/AjaxScreen/action/GetFundDetails"),
	            handleAs    : "json",
	            sync        : true,
	            content : {
	            	Fund_mf_sell : inputField.get("value"),
	            	Cust_ref_id : inputFieldCR.get("value")
	            },
	            load : _showMFDetails
	         });
		}
	}
	function _validateSellMF()
	{
			var displayMessage = '';
			var mf_mode = dijit.byId('mf_mode').get("value");
			if (mf_mode == "SELL")
				{
					if(dijit.byId('units_held'))
						{
							inputField = dijit.byId('units_held');                
						}
					if(dijit.byId('total_number'))
						{
							inputFieldtn = dijit.byId('total_number');                
						}					
					if (parseInt(inputField.get("value"),10) < parseInt(inputFieldtn.get("value"),10))
						{
							inputFieldtn.focus();
							displayMessage = m.getLocalization("InvalidSELLQTY", [inputFieldtn.get("value")]);
			                inputFieldtn.set("value", "");
			                inputFieldtn.set("state", "Error");
			                dj.hideTooltip(inputFieldtn.domNode);
			                dj.showTooltip(displayMessage,inputFieldtn.domNode, 0);
						}	
				}		
	}	
	function _onChangeAmount()
	{
			var TotalNumber;
			var UnitPrice; 
			var MFAmount;
	 if(dj.byId('unit_price'))
		{
			UnitPrice=dj.byId('unit_price').get('value');
		}
	if(dj.byId('ft_amt'))
		{
			MFAmount=dj.byId('ft_amt').get('value');
		}
		TotalNumber=Math.floor(MFAmount/UnitPrice);
		dj.byId('total_number').set("value",TotalNumber);
	}
	function _populateFundsList(response)
	{
		if (dj.byId('fund_mf'))
		{
			var MFFundList = dj.byId('fund_mf');
		}		
	var mfFundType =JSON.stringify(response); 
	var dataItems = {
	    identifier: 'ID',
	    label: 'name',
	    items: response
	};
	var tt = dataItems.items[0].ID;
	if(tt === "REQUEST_FAILED"){
		MFFundList.focus();
		displayMessage = m.getLocalization("webServiceRequestFailed");
		MFFundList.set("value", "");
		MFFundList.set("state", "Error");
		dj.hideTooltip(MFFundList.domNode);
		dj.showTooltip(displayMessage,MFFundList.domNode, 0);
	}
	MFFundList.store = new dojo.data.ItemFileReadStore({ data: dataItems, clearOnClose: true});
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
	function _onPageLoad()
	{
		var fldCustRefId;
		populateFundTypeList();
		if (dj.byId('cust_ref_id'))
			{
			fldCustRefId=dj.byId('cust_ref_id');
			if (fldCustRefId.get("value")!='')
				{
				_onChangeSelection();
				_checkCustomerFromHost();
				}
			}
	}
	d.mixin(m, {
		bind : function(){
			m.connect("fund_mf","onChange",_onChangeSelection);
			m.connect("total_number","onChange",_validateSellMF);
			//m.connect("applicant_act_no","onChange",_onChangeAccount);
			m.connect("cust_ref_id","onChange",_checkCustomerFromHost);
			dj.byId("sub_product_code").set("value", "MF");	
			dj.byId("sub_product_code").set("value", "MF");
			m.connect("ft_amt","onChange",_onChangeAmount);
			m.connect("entity", "onChange", function(){
				_GetCustomerReferenceNumber();
				
			});

	},
	initForm : function()
	{
		dj.byId("sub_product_code").set("value", "MF");
	},
	onFormLoad: function()
	{
		_onPageLoad();
		_GetCustomerReferenceNumber();
		if(dj.byId("cust_ref_id_hidden"))
		{
			var custrefid = dj.byId("cust_ref_id_hidden").get("value");
			dj.byId("cust_ref_id").set("value", custrefid );
		}
	},
	client : {
		registerValidations  : function() {
		        m.setValidation("total_number",_IsDecimal);
		}
		}
	});	
})(dojo, dijit, misys);