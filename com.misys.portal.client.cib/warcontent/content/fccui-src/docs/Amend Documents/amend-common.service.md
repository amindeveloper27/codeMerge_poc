### Developer Guide: Amend-Related Changes in `AmendCommonService`

This guide provides a detailed explanation of the `AmendCommonService` class, focusing on its amend-related functionality. The service is responsible for handling amendments to form fields, comparing master and transaction values, and updating the state of controls in the application.

---

### **1. Overview of `AmendCommonService`**

The `AmendCommonService` is an Angular service that provides utilities for managing amendments in forms. It interacts with various services like `CommonService`, `TabPanelService`, `ProductStateService`, `FormAccordionPanelService`, and `TranslateService` to perform its operations.

---

### **2. Key Responsibilities**

1. **Amend Form Fields**:
   - Dynamically updates form controls based on the amendment model.
   - Ensures the rendered state of form controls matches the amendment requirements.

2. **Set Values from Master to Previous**:
   - Updates the previous values of form controls from the master data.
   - Handles specific sections or all sections based on the provided parameters.

3. **Handle Tenor Master**:
   - Updates specific form controls based on conditions (e.g., `inputValNum`).

4. **Compare Master and Transaction Values**:
   - Compares master and transaction values to determine if amendments are required.
   - Updates the state of controls with amendment-related metadata.

5. **Complex Field Comparison**:
   - Handles comparison of complex fields like arrays and objects.
   - Updates controls with amendment labels or icons based on the comparison results.

---

### **3. Key Methods**

#### **3.1 `amendFormFields(form: FormGroup, sectionName: string)`**
- **Purpose**: Updates the form controls in a given section based on the amendment model.
- **Steps**:
  1. Fetches the amendment model for the section.
  2. Iterates through the controls in the section.
  3. Updates the `RENDERED` parameter of each control based on the amendment model.

```typescript
amendFormFields(form: FormGroup, sectionName: string) {
  const amendFormControlsModel = this.stateService.getAmendFormSectionControls();
  if (!amendFormControlsModel || !amendFormControlsModel.formControls[sectionName]) {
    console.warn(`No form controls found for section: ${sectionName}`);
    return;
  }

  const controlList = Object.keys(amendFormControlsModel.formControls[sectionName]);
  controlList.forEach(controlName => {
    const controlRenderValue = amendFormControlsModel.formControls[sectionName][controlName];
    const formControl = form.get(controlName);

    if (formControl) {
      formControl[FccGlobalConstant.PARAMS][FccGlobalConstant.RENDERED] = controlRenderValue;
    }
  });
}
```

---

#### **3.2 `setValueFromMasterToPrevious(sectionName?: any, productCode?: any)`**
- **Purpose**: Updates the previous values of controls from the master data.
- **Steps**:
  1. Checks if there are pending client-bank views for amendments.
  2. Updates controls for a specific section or all sections.

```typescript
setValueFromMasterToPrevious(sectionName?: any, productCode?: any) {
  if (this.commonServices.checkPendingClientBankViewForAmendTnx()) {
    if (sectionName) {
      this.updateFieldControlPreviousValue(sectionName, productCode);
    } else {
      this.stateService.getSectionNames(true).forEach(section => {
        this.updateFieldControlPreviousValue(section, productCode);
      });
    }
  }
}
```
---

#### **3.3 `compareMasterAndTransaction(...)`**
- **Purpose**: Compares master and transaction values for a control and updates its state.
- **Steps**:
  1. Checks if the control is complex (array or object).
  2. Compares values and updates amendment labels/icons accordingly.

```typescript
compareMasterAndTransaction(masterControl: any, transactionControl: any, masterComparisonValue: any,
                            transactionForm: FCCFormGroup, masterUpdate = false): void {
  const isComplexField = this.isComplexField(transactionControl?.value || '');
  if (isComplexField && this.commonServices.isNonEmptyValue(masterComparisonValue)) {
    this.compareComplexField(transactionControl, transactionControl.value, masterComparisonValue, transactionForm,
      masterControl, masterUpdate);
  } else if (!isComplexField) {
    const fields = Object.keys(transactionForm.controls);
    if (transactionControl?.params?.grouphead) {
      fields.forEach(fieldName => {
        const fieldObj = transactionForm.controls[fieldName];
        if (this.commonServices.isNonEmptyValue(fieldObj) && fieldObj[FccGlobalConstant.KEY] === transactionControl.params.grouphead) {
          this.groupAmendLabel(transactionControl, transactionControl.value, fieldObj, masterComparisonValue,
            transactionForm.controls, masterControl, masterUpdate);
        }
      });
    } else {
      if (this.isValueSame(transactionControl?.value, masterComparisonValue)) {
        this.assignAmendInfoLabel(transactionControl, masterControl, masterUpdate);
      } else {
        this.removeAmendInfoLabel(transactionControl, masterControl, masterUpdate);
      }
    }
  }
 }
```

---

#### **3.4 `compareComplexField(...)`**
- **Purpose**: Handles comparison for complex fields (arrays or objects).
- **Steps**:
  1. For arrays, compares each element and identifies differences.
  2. For objects, compares key-value pairs and updates controls.

```typescript
compareComplexField(transactionControl: any, transactionValue: any, masterComparisonValue: any,
                    transactionForm: FCCFormGroup, masterControl?: any, masterUpdate = false) {
  if (transactionValue instanceof Array) {
    if (JSON.stringify(transactionValue) !== JSON.stringify(masterComparisonValue)) {
      const differArray = transactionValue.filter(x => masterComparisonValue.indexOf(x) === -1);
      this.patchFieldParameters(transactionControl, { infoIcon: true, infolabel: FccGlobalConstant.AMENDED, resultArray: differArray });
      transactionControl.updateValueAndValidity();
    } else {
      this.removeAmendInfoLabel(transactionControl, masterControl, masterUpdate);
    }
  } else if (transactionValue instanceof Object) {
    // Handle object comparison logic
  }
}
```
---

#### **3.5 `patchFieldParameters(control: any, params: any)`**
- **Purpose**: Updates the parameters of a control.
- **Steps**:
  1. Merges the new parameters with the existing ones.
  2. Triggers control updates if necessary.
  
```typescript
patchFieldParameters(control: any, params: any) {
  if (this.commonServices.isNonEmptyValue(control)) {
    control.params = Object.assign(control.params, params);
    Object.keys(params).forEach(element => {
      if ('updateOptions' in control && element === 'options') {
        control.updateOptions();
      }
    });
  }
}
```
---

### **4. Key Constants**

The service relies on constants from `FccGlobalConstant` for various operations:
- **`PARAMS`**: Used to store metadata for controls.
- **`RENDERED`**: Indicates whether a control is rendered.
- **`AMENDED_INFO_LABEL`**: Label for amended controls.
- **`NOAMEND_INFO_ICON`**: Icon for controls with no amendments.

---

### **5. Interaction with Other Services**

#### **5.1 `CommonService`**
- Provides utility methods like `isNonEmptyValue` and `checkPendingClientBankViewForAmendTnx`.

#### **5.2 `TabPanelService`**
- Manages tab panel states and control maps.

#### **5.3 `ProductStateService`**
- Provides access to the amendment model and section data.

#### **5.4 `FormAccordionPanelService`**
- Manages accordion panel states and sub-section lists.

#### **5.5 `TranslateService`**
- Handles translations for labels and values.

---

### **6. Example Workflow**

#### **Scenario**: Updating a Form Section for Amendments

1. **Fetch Amendment Model**:
   - The `stateService.getAmendFormSectionControls()` method retrieves the amendment model for the section.

2. **Update Controls**:
   - The `amendFormFields()` method iterates through the controls and updates their `RENDERED` state.

3. **Compare Values**:
   - The `compareMasterAndTransaction()` method compares master and transaction values for each control.

4. **Update Labels/Icons**:
   - Based on the comparison, the `assignAmendInfoLabel()` or `removeAmendInfoLabel()` method updates the control's state.

---

### **7. Best Practices**

1. **Use Constants**:
   - Always use constants like `FccGlobalConstant` to avoid hardcoding values.

2. **Handle Null/Undefined Values**:
   - Ensure null/undefined checks are in place to prevent runtime errors.

3. **Optimize Comparisons**:
   - Use efficient comparison methods for arrays and objects to improve performance.

4. **Leverage Translation Service**:
   - Use `TranslateService` for all user-facing labels to support localization.

---

### **8. Common Issues and Debugging Tips**

1. **Missing Amendment Model**:
   - Check if `stateService.getAmendFormSectionControls()` returns valid data.

2. **Control Not Found**:
   - Ensure the control exists in the form before updating its state.

3. **Incorrect Labels/Icons**:
   - Verify the logic in `assignAmendInfoLabel()` and `removeAmendInfoLabel()`.

---

### **9. Conclusion**

The `AmendCommonService` is a critical component for managing amendments in forms. By following the guidelines and best practices outlined in this document, developers can effectively implement and maintain amend-related functionality in the application.