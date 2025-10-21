
---

### **Developer Guide: Amend-Related Changes**

This guide explains the amend-related changes in the `FCCBase` class, focusing on TypeScript methods and their implementation. The amend functionality ensures that changes to form fields are tracked and visually represented in the UI.

---

### **Key Methods for Amend Functionality**

#### 1. `addAmendLabelIcon`
This method adds an amend label or icon to a form control if its value has been modified.

**Code Example:**
```typescript
addAmendLabelIcon(control: any, form: any): void {
  const isArrayOrObject = this.isArrayOrObjectField(control, control.value, control.params.previousCompareValue, form);
  if (!isArrayOrObject) {
    const fields = Object.keys(form);
    if (control.params.grouphead) {
      fields.forEach(fieldName => {
        const fieldObj = form[fieldName];
        if (typeof fieldObj === FccGlobalConstant.OBJECT && fieldObj.key === control.params.grouphead) {
          this.groupAmendLabel(control, control.value, form, fieldObj);
        }
      });
    } else {
      if (control.params.isEmptyField && control.value !== control.params.previousCompareValue) {
        const isAmended = !control.params.isNotRequiredForComparison;
        this.patchFieldParameters(control, { isAmendedLabel: isAmended });
        if (control.params.groupHeaderForLabel) {
          this.patchFieldParameters(form[control.params.groupHeaderForLabel], { infoIcon: isAmended, infolabel: FccGlobalConstant.AMENDED });
        }
      } else {
        this.patchFieldParameters(control, { isAmendedLabel: false });
        if (control.params.groupHeaderForLabel) {
          this.patchFieldParameters(form[control.params.groupHeaderForLabel], { infoIcon: false, isAmendedLabel: false });
        }
      }
    }
  }
}
```

---

#### 2. `removeAmendIcon`
This method removes the amend label or icon from a form control.

**Code Example:**
```typescript
removeAmendIcon(control: any, form: any): void {
  const isArrayOrObject = this.isArrayOrObjectField(control, control.value, control.params.previousCompareValue, form);
  if (!isArrayOrObject) {
    const fields = Object.keys(form);
    if (control.params.grouphead) {
      fields.forEach(fieldName => {
        const fieldObj = form[fieldName];
        if (typeof fieldObj === FccGlobalConstant.OBJECT && fieldObj.key === control.params.grouphead) {
          this.removeGroupAmendLabel(control, control.value, form, fieldObj);
        }
      });
    } else {
      this.patchFieldParameters(control, { isAmendedLabel: false, infoIcon: false });
    }
  }
}
```

---

#### 3. `groupAmendLabel`
This method applies amend labels/icons to grouped fields.

**Code Example:**
```typescript
groupAmendLabel(control: any, value: any, form: any, fieldObj: any): void {
  if (control.params.isEmptyField && value !== control.params.previousCompareValue) {
    this.patchFieldParameters(control, { isAmendedLabel: true });
    if (control.params.isBankSection) {
      this.patchFieldParameters(control, { infoIcon: true, infolabel: FccGlobalConstant.AMENDED });
    }
  } else {
    this.patchFieldParameters(control, { isAmendedLabel: false, infoIcon: false });
  }
}
```

---

#### 4. `isArrayOrObjectField`
This utility method checks if a control is an array or object field and applies amend labels/icons accordingly.

**Code Example:**
```typescript
isArrayOrObjectField(control: any, value: any, previousValue: any, form: any): boolean {
  if (Array.isArray(value)) {
    if (JSON.stringify(value) !== JSON.stringify(previousValue)) {
      const differArray = value.filter(x => !previousValue.includes(x));
      this.patchFieldParameters(control, { infoIcon: true, infolabel: FccGlobalConstant.AMENDED, resultArray: differArray });
    } else {
      this.patchFieldParameters(control, { infoIcon: false });
      return true;
    }
  }
  return false;
}
```

---

#### 5. `patchFieldParameters`
This utility method updates the parameters of a form control.

**Code Example:**
```typescript
patchFieldParameters(control: any, params: any): void {
  if (!control) {
    return;
  }
  control.params = { ...control.params, ...params };
  if ('updateOptions' in control && params.options) {
    control.updateOptions();
  }
}
```

---

### **Usage Example**

Here’s how these methods can be used in the application:

```typescript
const form = this.hostComponentData[FccGlobalConstant.FORM];
const control = form.get('fieldName');

// Add amend label/icon
this.addAmendLabelIcon(control, form.controls);

// Remove amend label/icon
this.removeAmendIcon(control, form.controls);

// Apply group amend label
const fieldObj = form.get('groupFieldName');
this.groupAmendLabel(control, control.value, form, fieldObj);
```

---

### **Best Practices**

1. **Validation:** Ensure all form controls are validated before applying amend labels/icons.
2. **Performance:** Avoid unnecessary iterations over form fields to improve performance.
3. **Reusability:** Use utility methods like `patchFieldParameters` to reduce code duplication.
4. **Localization:** Use localized strings for labels/icons to support multiple languages.

---

### **References**

- Summary Details Documentation
- PDF Generator Service Documentation

This concludes the developer guide for amend-related changes. For further assistance, refer to the project documentation or contact the development team.