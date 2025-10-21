# Amend-Related Changes in `summary-details.component.ts`

This document provides an overview of the amend-related changes in the `summary-details.component.ts` file, focusing on the logic and functionality for handling amendments in the summary details view.

---

## **1. Overview of Amend Logic**
The amend-related logic is responsible for:
- Comparing master values and transaction values.
- Highlighting differences between the original (master) and amended (transaction) values.
- Rendering amended values in the UI with appropriate styles.
- Handling specific cases for clubbed fields, group headers, and nested accordion structures.

---

## **2. Key Amend-Related Functions**

### **2.1 `amendAccordionValues`**
This function compares the master value and transaction value for a field and determines the appropriate styles and values to display.

```typescript
amendAccordionValues(masterVal: string, tnxVal: string, sectionName: string, fieldName: string) {
    if (masterVal !== null && masterVal !== undefined && masterVal !== '' &&
        tnxVal !== null && tnxVal !== undefined && tnxVal !== '' && masterVal === tnxVal) {
        this.masterAccordionVal = masterVal;
        this.tnxAccordionVal = '';
        this.amendStyle = 'valueAccordionStyle';
        this.amendTnxStyle = 'valueAccordionStyle';
    } else if (masterVal !== null && masterVal !== undefined && masterVal !== '' &&
        tnxVal !== null && tnxVal !== undefined && tnxVal !== '' && masterVal !== tnxVal) {
        this.masterAccordionVal = masterVal;
        this.tnxAccordionVal = tnxVal;
        this.amendStyle = 'masterAccordionStyle';
        this.amendTnxStyle = 'tnxAccordionStyle';
    } else if ((masterVal === null || masterVal === undefined || masterVal === '') &&
        tnxVal !== null && tnxVal !== undefined && tnxVal !== '') {
        this.masterAccordionVal = `${this.translateService.instant('summarymasterempty')}`;
        this.tnxAccordionVal = tnxVal;
        this.amendStyle = 'masterAccordionStyle';
        this.amendTnxStyle = 'tnxAccordionStyle';
    } else {
        this.masterAccordionVal = `${this.translateService.instant('summarymasterempty')}`;
        this.tnxAccordionVal = '';
        this.amendStyle = 'valueAccordionStyle';
        this.amendTnxStyle = 'valueAccordionStyle';
    }
}
```

**Key Points**:
- **Inputs**: `masterVal`, `tnxVal`, `sectionName`, `fieldName`.
- **Outputs**: Sets `masterAccordionVal`, `tnxAccordionVal`, `amendStyle`, and `amendTnxStyle` based on the comparison.
- **Use Case**: Highlights differences between master and transaction values in the UI.

---

### **2.2 Handling Clubbed Fields**

Clubbed fields combine multiple values into a single display. The amend logic ensures that differences in clubbed fields are highlighted.

```typescript
if (this.clubbeItemsMap.has(groupChild) && this.clubbedDetailsMap.get(sectionName).has(groupChild)) {
    let masterVal = this.clubbedDetailsMap.get(sectionName).get(groupChild).masterValue;
    let tnxVal = this.clubbedDetailsMap.get(sectionName).get(groupChild).value;

    if (groupChild === FccGlobalConstant.BG_INC_DEC_TYPE) {
        const bgVariationTypeMasterVal = this.getIncreaseDecreaseTypeValue("uiUndertakingDetails", "bgVariationType", true);
        const bgVariationTypeTnxVal = this.getIncreaseDecreaseTypeValue("uiUndertakingDetails", "bgVariationType", false);
        const bgOperationTypeMasterVal = this.getIncreaseDecreaseTypeValue("uiUndertakingDetails", "bgOperationType", true);
        const bgOperationTypeTnxVal = this.getIncreaseDecreaseTypeValue("uiUndertakingDetails", "bgOperationType", false);
        masterVal = bgVariationTypeMasterVal ? `${bgVariationTypeMasterVal} ${bgOperationTypeMasterVal}` : "";
        tnxVal = bgVariationTypeTnxVal? `${bgVariationTypeTnxVal} ${bgOperationTypeTnxVal}` : "";
    } else if(groupChild === FccGlobalConstant.CU_INC_DEC_TYPE) {
          const cuVariationTypeMasterVal = this.getIncreaseDecreaseTypeValue("uiCuCounterDetails", "cuVariationType", true);
          const cuVariationTypeTnxVal = this.getIncreaseDecreaseTypeValue("uiCuCounterDetails", "cuVariationType", false);
          const cuOperationTypeMasterVal = this.getIncreaseDecreaseTypeValue("uiCuCounterDetails", "cuOperationType", true);
          const cuOperationTypeTnxVal = this.getIncreaseDecreaseTypeValue("uiCuCounterDetails", "cuOperationType", false);
          masterVal = cuVariationTypeMasterVal ? `${cuVariationTypeMasterVal} ${cuOperationTypeMasterVal}` : "";
          tnxVal = cuVariationTypeTnxVal? `${cuVariationTypeTnxVal} ${cuOperationTypeTnxVal}` : "";
      }
}
```

**Key Points**:
- Handles clubbed fields like `BG_INC_DEC_TYPE`.
- Combines multiple values (e.g., `bgOperationType` and `bgVariationType`) for comparison.
- Ensures undefined values are not processed.

---

### **2.3 `amendNewAmt`**

This function highlights the new amount field if there is a difference between the original and amended amounts.

```typescript
amendNewAmt(orgAmt: string) {
    if (this.masterAccordionVal !== `${this.translateService.instant('summarymasterempty')}`) {
        const orgAmtArr = orgAmt.split(" ");
        const newAmtArr = this.masterAccordionVal.split(" ");
        if (orgAmtArr[orgAmtArr.length - 1] !== newAmtArr[newAmtArr.length - 1]) {
            this.amendStyle = "tnxAccordionStyle";
            this.amendTnxStyle = "tnxAccordionStyle";
        }
    }
}
```

**Key Points**:
- Compares the last part of the original and amended amounts.
- Updates styles (`amendStyle`, `amendTnxStyle`) if there is a difference.

---

## **3. Amend-Related UI Rendering**

### **3.1 Group and Clubbed Fields**

The amend logic is integrated into the rendering of group and clubbed fields. Differences are highlighted using styles like `masterAccordionStyle` and `tnxAccordionStyle`.

```typescript
this.groupArray.push({
    label: this.translateService.instant(this.clubbeItemsMap.get(groupChild).keys().next().value),
    value: this.tnxAccordionVal,
    masterValue: this.masterAccordionVal,
    amendSummaryStyle: this.amendStyle,
    amendTnxSummaryStyle: this.amendTnxStyle,
    invalidValue, fieldName: groupChild, clubbedInvalidField
});
```

---

### **3.2 Single Row Fields**

For single-row fields, the amend logic ensures that both master and transaction values are displayed when they differ.

```typescript
this.itemArray.push({
    label: `${this.translateService.instant(fieldName)}`,
    value: valueData,
    masterValue: masterValueData,
    fullWidth: true,
    invalidValue, fieldName
});
```

---

## **4. Styles Used**

- `valueAccordionStyle`: Used when master and transaction values are identical.
- `masterAccordionStyle`: Used for the master value when there is a difference.
- `tnxAccordionStyle`: Used for the transaction value when there is a difference.

---

## **5. Testing Considerations**

Ensure all amend scenarios are covered:
- Master and transaction values are identical.
- Master and transaction values differ.
- Master value is empty, and transaction value is present.
- Both master and transaction values are empty.
- Test clubbed fields and group headers for proper rendering.
- Validate styles (`amendStyle`, `amendTnxStyle`) are applied correctly.

---

## **6. Future Enhancements**

- Refactor repetitive logic for handling clubbed fields.
- Add unit tests for amend-related functions.
- Optimize performance for large datasets with multiple amendments.

This document provides a comprehensive overview of the amend-related changes in `summary-details.component.ts`. For further clarification, refer to the specific code sections mentioned above.


### **1. Methods Potentially Related to Amendments**
Here are some methods that might be amend-related but are not explicitly documented as such:

#### **1.1 `setAmendNarrativeValueControl`**
This method appears to handle narrative fields for amendments. It sets the value and style for narrative fields in the amendment context.

#### **1.2 `setAmendValueControl`**
This method sets the value and style for fields in the amendment context. It seems to handle cases where the master and transaction values differ.

#### **1.3 `setMasterValueControl`**
This method sets the master value for fields. It might be used in the context of amendments to display the original (master) value alongside the amended value.

#### **1.4 `amendNewAmt`**
This method highlights the "New Amount" field if there is a difference between the original and amended amounts. It is amend-specific but not explicitly documented in your summary.

#### **1.5 `amendAccordionValues`**
This method compares master and transaction values and determines the styles and values to display. It is amend-specific and already partially documented.

---

### **2. Methods That Could Be Related to Amendments**
The following methods might indirectly support amendments or could be extended to handle amend-related logic:

#### **2.1 `populateClubbedDetailsMap`**
This method populates clubbed details. Since clubbed fields are often involved in amendments, this method might need to handle amend-specific logic.

#### **2.2 `populateSummaryDetailsMap`**
This method populates the summary details map. It could be extended to include amend-specific logic for fields that require comparison between master and transaction values.

#### **2.3 `populateAmendMasterCheckboxValue`**
This method appears to handle checkbox values in the amendment context. It might be amend-specific but is not explicitly documented.

#### **2.4 `getamendInfoLabelForComparioson`**
This method retrieves information labels for comparison. It seems to be amend-related but is not explicitly highlighted in your documentation.

#### **2.5 `setFieldsToSections`**
This method sets fields to sections. It might need to handle amend-specific logic for displaying master and transaction values.

In this method summaryDetailsMap will be update with section name, fieldName and valueDetails
```typescript
this.summaryDetailsMap.get(sectionName).set(fieldName, valueDetails);
```
![setFieldToSection](image-2.png)


#### **2.6 `setGroupClubControls`**
This method handles group and clubbed controls. Since amendments often involve grouped fields, this method might need to handle amend-specific logic.

#### **2.7 `handleClubbedItems`**
This method processes clubbed items. It already contains amend-related logic but might need further documentation or enhancements.

---
