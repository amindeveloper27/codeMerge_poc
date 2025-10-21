### Developer Guide: Amend-Related Changes in `ProductComponent`

This guide provides a detailed explanation of the amend-related changes in the `ProductComponent` class, focusing on the TypeScript methods and logic involved. The guide is structured to help developers understand the purpose, flow, and implementation of amend-related functionality.

---

### **Overview of Amend Functionality**

The amend functionality in the `ProductComponent` class is designed to handle scenarios where a user modifies an existing transaction. It ensures that changes are tracked, validated, and submitted correctly. Key features include:
- Validation of amended fields.
- Comparison of current and previous transaction states.
- Conditional logic for enabling/disabling actions based on amendments.
- Integration with the state management system to track changes.

---

### **Key Methods for Amend Functionality**

#### 1. **`checkFormAmended()`**
This method checks if any fields in the form have been amended. It iterates through all sections and fields, looking for specific flags (`INFO_ICON`, `IS_AMENDED_LABEL`, `IS_NARRATIVE_AMENDED`) that indicate changes.

```typescript
checkFormAmended() {
  let isAmended = false;
  const accordionSubSectionsListMap = this.formAccordionPanelService.getAccordionSubSectionListMap();
  this.referenceId = this.referenceId ?? this.commonService.getQueryParametersFromKey(FccGlobalConstant.REF_ID);

  this.stateService.getSectionNames(false, this.stateType).forEach(section => {
    const sectionData = this.stateService.getSectionData(section, this.productCode, false);

    if (accordionSubSectionsListMap.has(section)) {
      const accordionSubSectionsList = accordionSubSectionsListMap.get(section);
      accordionSubSectionsList.forEach(subSection => {
        const subSectionForm = sectionData.controls[subSection] as FCCFormGroup;
        Object.keys(subSectionForm.controls).forEach(field => {
          const fieldControl = this.stateService.getSubControl(section, subSection, field, false);
          if (fieldControl && fieldControl[FccGlobalConstant.PARAMS]) {
            if (fieldControl[FccGlobalConstant.PARAMS][FccGlobalConstant.INFO_ICON] === true ||
                fieldControl[FccGlobalConstant.PARAMS][FccGlobalConstant.IS_AMENDED_LABEL] === true ||
                fieldControl[FccGlobalConstant.PARAMS][FccGlobalConstant.IS_NARRATIVE_AMENDED] === true) {
              isAmended = true;
            }
          }
        });
      });
    } else {
      Object.keys(sectionData.controls).forEach(field => {
        const fieldControl = this.stateService.getControl(section, field, false);
        if (fieldControl && fieldControl[FccGlobalConstant.PARAMS]) {
          if (fieldControl[FccGlobalConstant.PARAMS][FccGlobalConstant.INFO_ICON] === true ||
              fieldControl[FccGlobalConstant.PARAMS][FccGlobalConstant.IS_AMENDED_LABEL] === true ||
              fieldControl[FccGlobalConstant.PARAMS][FccGlobalConstant.IS_NARRATIVE_AMENDED] === true) {
            isAmended = true;
          }
        }
      });
    }
  });

  if (!isAmended) {
    const tosterObj = {
      life: 5000,
      key: 'tc',
      severity: 'success',
      summary: `${this.referenceId}`,
      detail: this.translateService.instant('toasterMessageFormNotAmended')
    };
    this.messageService.add(tosterObj);
  }
  return isAmended;
}
```

**Key Points:**
- **Flags Checked:** `INFO_ICON`, `IS_AMENDED_LABEL`, `IS_NARRATIVE_AMENDED`.
- **Purpose:** Determines if the form has been amended and displays a success message if no changes are detected.

---

#### 2. **`checkAndAddAmendLabel()`**
This method compares the current transaction state with the master state to identify amended fields. It adds labels or flags to indicate changes.

```typescript
checkAndAddAmendLabel() {
  this.stateService.getSectionNames(true).forEach(section => {
    this.tabservice.initializeMaps(section, this.stateService.getSectionData(section, undefined, true));
    const tabSectionMasterControlMap = this.tabservice.getTabSectionControlMap();
    const tabSectionMasterControlMap1 = tabSectionMasterControlMap.get(section);

    this.tabservice.initializeMaps(section, this.stateService.getSectionData(section, undefined, false));
    const tabSectionControlMap = this.tabservice.getTabSectionControlMap();

    if (tabSectionControlMap.has(section)) {
      for (const [fieldName, control] of tabSectionControlMap.get(section)) {
        let masterControl = tabSectionMasterControlMap1?.get(fieldName);
        let comparisonValue = masterControl ? this.stateService.getNonLocalizedTabValue(masterControl, true) : '';
        this.amendCommonService.compareMasterAndTransactionForTabSection(
          masterControl, control, comparisonValue, tabSectionControlMap.get(section), true
        );
      }
    } else {
      Object.keys(this.stateService.getSectionData(section, undefined, true).controls).forEach(field => {
        const masterFieldControl = this.stateService.getControl(section, field, true);
        const transactionFieldControl = this.stateService.getControl(section, field, false);
        if (masterFieldControl && transactionFieldControl) {
          const transactionForm: FCCFormGroup = this.stateService.getSectionData(section, undefined, false);
          const comparisonValue = this.stateService.getNonLocalizedValue(section, field, true);
          this.amendCommonService.compareMasterAndTransaction(
            masterFieldControl, transactionFieldControl, comparisonValue, transactionForm, true
          );
        }
      });
    }
  });

  this.showSpinner = false;
  if (this.container) {
    this.container.eventRequired = false;
    this.container.type = 'summaryDetails';
    this.container.ngOnInit();
  }
}
```

**Key Points:**
- **Comparison Logic:** Compares master and transaction states for each field.
- **Amendment Flags:** Uses `compareMasterAndTransaction` and `compareMasterAndTransactionForTabSection` to set amendment flags.

---

#### 3. **`loadSection(index: number)`**
This method loads a specific section and validates whether all sections are valid. It also checks for amendments in the summary section.

```typescript
protected loadSection(index: number) {
  if (index === this.items.length) {
    this.container.type = FccGlobalConstant.SUMMARY_DETAILS;
  } else if (this.items[index]) {
    this.container.type = this.items[index];
  }

  if (this.option === FccGlobalConstant.TEMPLATE) {
    this.isParentFormValid = this.stateService.isParentStateValid();
    this.commonService.parentFormValidCheck.next(this.isParentFormValid);
  } else {
    this.isParentFormValid = this.stateService.isParentStateValid() && this.isSectionSet();
    this.commonService.parentFormValidCheck.next(this.isParentFormValid);
  }

  if (this.isParentFormValid && this.tnxType === FccGlobalConstant.N002_AMEND && this.container &&
      this.container.type === 'summaryDetails' &&
      this.subTnxType !== FccGlobalConstant.N003_AMEND_RELEASE &&
      this.subTnxType !== FccGlobalConstant.N003_INCREASE &&
      this.subTnxType !== FccGlobalConstant.N003_DRAWDOWN && this.productCode !== FccGlobalConstant.PRODUCT_TD) {
    this.isParentFormValid = this.checkFormAmended();
    this.commonService.parentFormValidCheck.next(this.isParentFormValid);
  }

  this.container.ngOnInit();
  this.leftSectionService.reEvaluateProgressBar.next(true);
}
```

**Key Points:**
- **Amendment Check:** Calls `checkFormAmended()` for the summary section.
- **Validation:** Ensures all sections are valid before proceeding.

---

#### 4. **`setErrors(form: FCCFormGroup, section, isStateSet = false)`**
This method sets validation errors for amended fields.

```typescript
setErrors(form: FCCFormGroup, section, isStateSet = false) {
  if (form && form.controls) {
    Object.keys(form.controls).forEach(controls => {
      this.tabservice.initializeMaps(section, this.stateService.getSectionData(section, undefined, false, this.stateType));
      const tabSectionControlMap = this.tabservice.getTabSectionControlMap();

      if (tabSectionControlMap.has(section)) {
        for (const [fieldName, control] of tabSectionControlMap.get(section)) {
          this.checkMandatoryEmptyFields(control);
          if (control[FccGlobalConstant.ERRORS]) {
            control.markAsDirty();
            control.markAsTouched();
          }
        }
      } else {
        this.checkMandatoryEmptyFields(form[FccGlobalConstant.CONTROLS][controls]);
        if (form[FccGlobalConstant.CONTROLS][controls][FccGlobalConstant.ERRORS]) {
          form[FccGlobalConstant.CONTROLS][controls].markAsDirty();
          form[FccGlobalConstant.CONTROLS][controls].markAsTouched();
        }
      }
    });
  }
}
```

**Key Points:**
- **Error Handling:** Marks fields as dirty and touched if errors are detected.
- **Mandatory Fields:** Calls `checkMandatoryEmptyFields()` to validate required fields.

---

### **Amend-Related State Management**

The amend functionality heavily relies on the state management system (`stateService`) to:
- Retrieve and update section data.
- Compare master and transaction states.
- Validate sections and fields.

---

### **Best Practices for Amend Development**

1. **Use State Management:** Always use `stateService` to manage and retrieve section data.
2. **Modularize Logic:** Keep comparison and validation logic modular (e.g., `compareMasterAndTransaction`).
3. **Handle Edge Cases:** Ensure proper handling of edge cases, such as empty fields or missing master data.
4. **Test Thoroughly:** Test amend functionality across different scenarios (e.g., new transactions, drafts, templates).

---

### **Conclusion**

The amend-related functionality in `ProductComponent` is a critical part of the application, ensuring that changes are tracked and validated effectively. By understanding the key methods and their interactions with the state management system, developers can confidently extend or modify this functionality as needed.