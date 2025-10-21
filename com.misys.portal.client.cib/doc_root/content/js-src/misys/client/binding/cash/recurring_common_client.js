dojo.provide('misys.client.binding.cash.recurring_common_client');
(function(/*Dojo*/d, /*Dijit*/dj, /*Misys*/m) {
'use strict'; // ECMA5 Strict Mode

function _enableDisableFields(field,isEnabled)
{
	//Summary:
	//Function to enable or disable a field
	if(field)
	{
		if(isEnabled)
		{
			field.set("disabled",false);
		}
		else
		{
			field.set("disabled",true);
		}
	}
}

d.mixin( m, {
/**
 *If Recurring Payment checkbox is checked, this will be defaulted to start date and this field will be non editable
 */
	setTransferDate : function() {		
		if (dj.byId("recurring_payment_enabled"))
		{
			if (dj.byId("recurring_payment_enabled").get("checked"))
			{				
				m.toggleRequired("iss_date", false);
				dj.byId("iss_date").set("value",dj.byId("recurring_start_date").get("value"));
			}
		}
	},

	validateRecurringPaymentDetails : function(){
		 //Summary:
		 //Function to validate all the recurring payment details
		if(dj.byId("recurring_frequency"))
		{
										
			var frequencyMode 		= 	dj.byId("recurring_frequency").get("value"),
				recurStartDate 		= 	dj.byId("recurring_start_date").get("value"),
				recurringOnDiv 		= 	d.byId('recurring_on_div'),
				exactDayField		=	dj.byId("exact_day"),
				LastDayOfMonthField	=	dj.byId("last_day"),
				DailyRecurOnDiv 	=  	d.byId("recurring_on_Daliy_div"),
				AnnaulRecurOnDiv	= 	d.byId("recurring_on_annual_div"),
				recurStartDay 		= 	recurStartDate == null ? null : recurStartDate.getDate(),
				normalDayField		=	dj.byId('normal_day'),
				firstDayField		=	dj.byId('first_day'),
				businessDayField 	= 	dj.byId('business_day'),
				middleofYearField	=	dj.byId('middle_year'),
				lastday_annualFiled	=	dj.byId('last_day_annual');
			
			
			//_fncHide(DailyRecurOnDiv);
			//this condition requires when the transaction from either template, draft case or unsigned 
			if((frequencyMode === "MONTHLY" || frequencyMode === "QUARTERLY") && 
					(recurStartDay ===29 || recurStartDay === 30 || recurStartDay === 31))
			{
				m._config.clearOnSecondCall = true;
			}
			var exactFlag,LastDayOfMonthFlag;
			if(misys._config.isMultiBank && dj.byId("customer_bank") && misys._config.frequency_mode && misys._config.frequency_mode[0][frequencyMode+"_"+dj.byId("customer_bank").get("value")])
				{
					exactFlag = misys._config.frequency_mode[0][frequencyMode+"_"+dj.byId("customer_bank").get("value")][0];
					LastDayOfMonthFlag = misys._config.frequency_mode[0][frequencyMode+"_"+dj.byId("customer_bank").get("value")][1];
					
				}
			else if(!misys._config.isMultiBank && misys._config.frequency_mode && misys._config.frequency_mode[0][frequencyMode])
				{
					exactFlag 			=	misys._config.frequency_mode[0][frequencyMode][0];
					LastDayOfMonthFlag 	=	misys._config.frequency_mode[0][frequencyMode][1];
				}
			 if(m._config.clearOnSecondCall && exactFlag && LastDayOfMonthFlag)
				{
					//Hide the 'Recurring On Section' DIV if exact day and last Day of the Month flag are set to 'N'
					if(exactFlag === 'N' && LastDayOfMonthFlag === 'N')
					{
						m.animate('fadeOut', recurringOnDiv, function(){});
						m.animate('fadeOut', DailyRecurOnDiv, function(){});
						m.animate('fadeOut', AnnaulRecurOnDiv, function(){});
					}						
					else
					{
						if(!(recurStartDate == null || recurStartDate === ""))
						{
							if(frequencyMode === "MONTHLY" || frequencyMode === "QUARTERLY")
							{
								//If start date is 31st then default the option to last day of month.
								if (recurStartDay === 31 && LastDayOfMonthFlag === 'Y')
								{									
									LastDayOfMonthField.set("checked", true);
									_enableDisableFields(exactDayField,false);
								}
								//If start is 29th or 30th then default to exact day and validate feb month
								else if(recurStartDay ===29 || recurStartDay === 30)
								{
									exactDayField.set("checked", true);
									//6413 - CX- (TRJ)-Cash- Recurring alert message shows twice if trx is submitted not filling in the mandatory fields.
									//m.validateRecurringOn();
								}
							
								m.animate('fadeIn', recurringOnDiv, function(){});
								m.animate('fadeOut', DailyRecurOnDiv, function(){});
								m.animate('fadeOut', AnnaulRecurOnDiv, function(){});
								
								if(exactFlag === 'Y')
								{
									_enableDisableFields(exactDayField,(exactFlag === 'Y' ? true : false));
	
									if(LastDayOfMonthField.get("value") == "")
									{
										exactDayField.set("checked", true);
									}
									
								}
								else{
									_enableDisableFields(exactDayField,(exactFlag === 'Y' ? true : false));
									LastDayOfMonthField.set("checked", true);
								}
							}
							
							if(frequencyMode === "WEEKLY") 
							{
								m.animate('fadeIn', recurringOnDiv, function(){});	
								m.animate('fadeOut', DailyRecurOnDiv, function(){});
								m.animate('fadeOut', AnnaulRecurOnDiv, function(){});
								if(exactFlag === 'Y')
								{
									_enableDisableFields(exactDayField,(exactFlag === 'Y' ? true : false));
	
									if(LastDayOfMonthField.get("value") == "")
									{
										exactDayField.set("checked", true);
									}
								}
								else{
									_enableDisableFields(exactDayField,(exactFlag === 'Y' ? true : false));
									LastDayOfMonthField.set("checked", true);
									}								
								}
							
							if(frequencyMode === "DAILY") 
							{
								m.animate('fadeOut', recurringOnDiv, function(){});	
								m.animate('fadeIn', DailyRecurOnDiv, function(){});
								m.animate('fadeOut', AnnaulRecurOnDiv, function(){});
								if(businessDayField.get("value") == "")
								{
									normalDayField.set("checked", true);
								}
							}
							
							if(frequencyMode === "ANNUAL") 
							{
								m.animate('fadeOut', recurringOnDiv, function(){});	
								m.animate('fadeOut', DailyRecurOnDiv, function(){});
								m.animate('fadeIn', AnnaulRecurOnDiv, function(){});
								if(middleofYearField.get("value") == "" && lastday_annualFiled.get("value") == "")
								{
									firstDayField.set("checked", true);
								}
							}
						}
						else
						{
							//If Start Date is null then 
							exactDayField.set("checked", false);
							LastDayOfMonthField.set("checked", false);	
						}
					}
				}
			 	else
				 {
			 		if(frequencyMode === "WEEKLY" ||frequencyMode === "MONTHLY" || frequencyMode === "QUARTERLY")
		 			{
			 			m.animate('fadeIn', recurringOnDiv, function(){});
						m.animate('fadeOut', DailyRecurOnDiv, function(){});
						m.animate('fadeOut', AnnaulRecurOnDiv, function(){});
			 			if(LastDayOfMonthField.get("value") != "")
			 			{
			 				LastDayOfMonthField.set("checked", true);
			 			}
			 			else
			 			{
			 				exactDayField.set("checked", true);
			 			}
		 			}
			 		if(frequencyMode === "DAILY")
		 			{
			 			m.animate('fadeOut', recurringOnDiv, function(){});
						m.animate('fadeIn', DailyRecurOnDiv, function(){});
						m.animate('fadeOut', AnnaulRecurOnDiv, function(){});
						normalDayField.set("checked", true);
	
		 			}
			 		if(frequencyMode === "ANNUAL")
		 			{
			 			m.animate('fadeOut', recurringOnDiv, function(){});
						m.animate('fadeOut', DailyRecurOnDiv, function(){});
						m.animate('fadeIn', AnnaulRecurOnDiv, function(){});
						firstDayField.set("checked", true);
		 			}
			 		if(frequencyMode === "")
		 			{
			 			m.animate('fadeOut', recurringOnDiv, function(){});
						m.animate('fadeOut', DailyRecurOnDiv, function(){});
						m.animate('fadeOut', AnnaulRecurOnDiv, function(){});
		 			}
				 }
			 m._config.clearOnSecondCall = true;
		}			
	}
});	
})(dojo, dijit, misys);