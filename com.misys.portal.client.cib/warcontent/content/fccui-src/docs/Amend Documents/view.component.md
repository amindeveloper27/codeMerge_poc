### Developer Guide: Amend Related Changes

This guide provides a detailed explanation of the amend-related changes in the view.component.ts file. It includes the relevant TypeScript methods, their purpose, and how they interact with the rest of the application.

---

### **Overview**
The amend functionality in this application is designed to handle modifications to transactions. It includes fetching transaction details, comparing amendments, and managing the display of amended data. The following sections outline the key methods and their roles in implementing the amend functionality.

---

### **Key Methods**

#### 1. **`checkAmendNeeded()`**
This method determines whether the amend functionality is required for the current transaction.

```typescript
checkAmendNeeded() {
  if (this.amendProductsList.includes(this.productCode)) {
    if (this.tnxTypeCode === FccGlobalConstant.N002_AMEND &&
      (this.eventTnxStatCode === FccGlobalConstant.N004_UNCONTROLLED || this.eventTnxStatCode === FccGlobalConstant.N004_CONTROLLED)) {
      return false;
    } else {
      return true;
    }
  }
  return true;
}
```

- **Purpose**: Checks if the product code is part of the amendable products list and validates the transaction type and status codes.
- **Usage**: Called during the component initialization (`ngOnInit`) to decide whether to proceed with amend-related operations.

---

#### 2. **`fetchPreviousTnxDetails()`**
This method retrieves details of the previous transactions for comparison.

```typescript
fetchPreviousTnxDetails() {
  this.xmlName = this.commonService.getAmendXML(this.productCode);
  const refIdkey = 'ref_id';
  const refId = {};
  refId[refIdkey] = this.referenceId;
  this.filterParams = JSON.stringify(refId);
  const paginatorParams = {};
  this.listService.getTableData(this.xmlName, this.filterParams, JSON.stringify(paginatorParams))
    .subscribe(result => {
      if (result && this.transactionId && this.amendCompare) {
        if (this.subProductCode !== undefined && this.subProductCode !== '') {
          this.fetchDetails(this.transactionId, this.productCode, this.subProductCode);
        } else {
          this.fetchDetails(this.transactionId, this.productCode);
        }
      } else if (result && this.referenceId && this.amendCompare) {
        if (this.subProductCode !== undefined && this.subProductCode !== '') {
          this.fetchDetails(this.referenceId, this.productCode, this.subProductCode, false, true);
        } else {
          this.fetchDetails(this.referenceId);
        }
      }
      for (let i = 0; i < result.count; i++) {
        const TNX_ID = result.rowDetails[i].index.find(x => x.name == "tnx_id").value;
        if (this.tnxIds.indexOf(TNX_ID) === -1) {
          this.tnxIdList.set(i.toString(), result.rowDetails[i].index[1].value);
          this.tnxIds.push(TNX_ID);
          this.refIdList.set(i.toString(), result.rowDetails[i].index[0].value);
          this.lastTnxId = TNX_ID;
          this.transactionList.push({
            currentTnxId: TNX_ID,
            tnxTypeCode: result.rowDetails[i].index.find(x => x.name == "tnx_type_code").value,
            subTnxType: result.rowDetails[i].index.find(x => x.name == "sub_tnx_type_code").value,
            productStatCode: result.rowDetails[i].index.find(x => x.name == "prod_stat_code").value
          });
        }
      }
      this.showSpinner = false;
      this.populateSecondCard();
    });
}
```

- **Purpose**: Fetches the previous transaction details for comparison with the current transaction.
- **Usage**: Invoked during initialization if `amendCompare` is true.

---

#### 3. **`fetchDetails()`**
This method retrieves the details of a specific transaction.

```typescript
private fetchDetails(id: any, productCode?: undefined, subProductCode?: undefined, isTemplate = false, isRefId = false) {
  this.transactionDetailService.fetchTransactionDetails(id, productCode, isTemplate, subProductCode, isRefId,
    FccGlobalConstant.CODE_N).toPromise()
    .then(response => {
      const responseObj = response.body;
      if (responseObj) {
        if (responseObj.prod_stat_code) {
          this.params[FccGlobalConstant.eventprodStatCode] = responseObj.prod_stat_code;
        }
        if (responseObj.tnx_stat_code) {
          this.params[FccGlobalConstant.eventTnxStatCode] = responseObj.tnx_stat_code;
        }
        if (responseObj.sub_tnx_type_code) {
          this.params[FccGlobalConstant.SUB_TRANSACTION_TYPE_CODE] = responseObj.sub_tnx_type_code;
          this.showSpinner = false;
        }
        this.commonService.getBankDetailsRequest(responseObj);
        this.commonService.setOtherModelIdFromDetailsVal(productCode, subProductCode, responseObj);
        this.showSpinner = false;
      }
    });
}
```

- **Purpose**: Fetches transaction details based on the provided ID and optional parameters.
- **Usage**: Called by `fetchPreviousTnxDetails()` to retrieve specific transaction data.

---

#### 4. **`populateSecondCard()`**
This method prepares the parameters for displaying the second card in the UI.

```typescript
populateSecondCard() {
  const modeValue = 'mode';
  const prodCode = 'productCode';
  const componentType = 'componentType';
  const accordionViewRequired = 'accordionViewRequired';
  const tnxTypeCode = 'tnxTypeCode';
  const operation = 'operation';
  const eventTnxStatCode = 'eventTnxStatCode';
  this.paramsForSecondCard[prodCode] = this.productCode;
  this.paramsForSecondCard[modeValue] = this.mode;
  this.paramsForSecondCard[FccGlobalConstant.refId] = this.referenceId;
  this.paramsForSecondCard[FccGlobalConstant.tnxId] = this.transactionId;
  this.paramsForSecondCard[componentType] = 'summaryDetails';
  this.paramsForSecondCard[accordionViewRequired] = false;
  this.paramsForSecondCard[tnxTypeCode] = this.tnxTypeCode;
  this.paramsForSecondCard[operation] = this.operation;
  this.paramsForSecondCard[eventTnxStatCode] = this.eventTnxStatCode;
  this.paramsForSecondCard[FccGlobalConstant.eventTab] = false;
  this.paramsForSecondCard[this.tnxIdForAmend] = this.transactionId;
  this.paramsForSecondCard[this.previousTnxIdForAmend] = this.transactionList[0].currentTnxId;
}
```

- **Purpose**: Sets up the parameters required for rendering the second card in the UI.
- **Usage**: Called after fetching transaction details to prepare the UI for amendments.

---

### **Amend Workflow**

1. **Initialization (`ngOnInit`)**:
   - Query parameters are retrieved to identify the transaction.
   - `checkAmendNeeded()` is called to determine if amendments are required.
   - If amendments are needed, `fetchPreviousTnxDetails()` is invoked.

2. **Fetching Data**:
   - `fetchPreviousTnxDetails()` retrieves the previous transaction details.
   - `fetchDetails()` fetches specific transaction data for comparison.

3. **UI Preparation**:
   - `populateSecondCard()` prepares the parameters for displaying the second card with amend-related details.

4. **Comparison and Display**:
   - The fetched data is compared and displayed in the UI for user review.

---

### **Best Practices**

- **Security**: Ensure all amend-related data is validated and sanitized before processing.
- **Localization**: Use the `TranslateService` to support multiple languages (EN, UK, FR, AR).
- **Error Handling**: Implement robust error handling for API calls to handle failures gracefully.
- **Performance**: Optimize API calls and data processing to minimize UI latency.

---

### **Additional Notes**

- **PDF Generation**: Amend-related data can be exported as a PDF using the `downloadPDF()` method.
- **Styling**: Use SCSS for styling amend-related UI components.
- **Routing**: Ensure proper routing for amend-related screens using Angular's routing module.

This guide should help developers understand and implement amend-related changes effectively in the view.component.ts file.