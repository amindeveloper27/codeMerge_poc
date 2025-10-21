dojo.provide('misys.client.binding.cash.create_chqService_custom');

(function(/*Dojo*/d, /*Dijit*/dj, /*Misys*/m) {

	function sleep(milliseconds) {
		  var start = new Date().getTime();
		  for (var i = 0; i < 1e7; i++) {
		    if ((new Date().getTime() - start) > milliseconds){
		      break;
		    }
		  }
	}
	
	d.mixin(m, {

		bind : function() {
//
//			m.connect("entity", "onClick", function() {
//				if (this.get("value") == "") {
//					_markFieldAsRequired(this);
//				}
//			});
//			m.connect("account_no", "onClick", function() {
//				if (this.get("value") == "") {
//					_markFieldAsRequired(this);
//				}
//			});
//
			
			m.connect("submitButton_row","onClick", function(){
				var accountNoField = dijit.byId("account_no");
				var chequeTypeField = dijit.byId("cheque_type");
				var displayMessage = '';
				var displayMessage1 = '';
				var gridDiv = d.byId("hugeDiv");
				var accountNo = dijit.byId(accountNoField).get("value");
				var chequeType = dijit.byId(chequeTypeField).get("value");
				if(accountNo === "") 
					{																
						accountNoField.focus();
						displayMessage = m.getLocalization("accountSelectFirst");
						accountNoField.set("value", "");
						accountNoField.set("state", "Error");
						//dijit.hideTooltip(field.domNode);
						//dijit.showTooltip(displayMessage,field.domNode, 0);
						dj.hideTooltip(accountNoField.domNode);
						dj.showTooltip(displayMessage,accountNoField.domNode, 0);
						hideTT = function() {dj.hideTooltip(accountNoField.domNode);};
						setTimeout(hideTT, 1500);
					}
				
				if(chequeType === " ") 
				{																
					chequeTypeField.focus();
					displayMessage1 = m.getLocalization("requiredFieldCustom");
					chequeTypeField.set("value", " ");
					chequeTypeField.set("state", "Error");
					//dijit.hideTooltip(field.domNode);
					//dijit.showTooltip(displayMessage,field.domNode, 0);
					dj.hideTooltip(chequeTypeField.domNode);
					dj.showTooltip(displayMessage1,chequeTypeField.domNode, 0);
					hideTT = function() {dj.hideTooltip(chequeTypeField.domNode);};
					setTimeout(hideTT, 1500);
				}
				if(chequeType !== " " && accountNo !== ""){
					
					d.style(gridDiv,"display","block");
				}else{
					d.style(gridDiv,"display","none");
				}
			});
			m.connect("cheque_type", "onChange", function() {
				var chequeType = dj.byId("cheque_type").get("value");
				var maturityDate = d.byId("maturity_date_row");
				var valueDate = d.byId("value_date_row");
				var returnCheque = d.byId("return_cheque_row");
				if (chequeType === 'Post Dated') {
					d.style(maturityDate, "display", "block");
					d.style(valueDate, "display", "none");
					d.style(returnCheque,"display", "none");
				} else {
					d.style(maturityDate, "display", "none");
					d.style(valueDate, "display", "block");
					d.style(returnCheque,"display", "block");
				}
			});
//
		},
		onFormLoad : function() {
			var maturityDate = d.byId("maturity_date_row");
			var valueDate = d.byId("value_date_row");
			var returnCheque = d.byId("return_cheque_row");
			var gridDiv = d.byId("hugeDiv");
			var accountNumber = dijit.byId("account_no");
			d.style(maturityDate,"display","none");
			d.style(returnCheque,"display", "none");
			d.style(valueDate, "display", "none");
			m.toggleRequired("account_no", true);
			m.toggleRequired("cheque_type", true);	
			d.style(gridDiv,"display","none");
			accountNumber.set("disabled", true);

//			d.style(submitButton,"cursor","not-allowed");
//			submitButton.set("disabled",true);
			
			//if (dj.byId("AmountRangevisible")) {
			//	m.toggleRequired("AmountRangevisible", true);
			//}

		}
	});

	//		

})(dojo, dijit, misys);//Including the client specific implementation
