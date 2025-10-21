### Developer Guide: Amend-Related Changes in `PdfGeneratorService`

This guide provides a detailed explanation of the amend-related changes in the `PdfGeneratorService` class. It focuses on how amendments are handled, including detecting changes, rendering amended values, and applying specific styles for amended fields.

---

### **1. Overview of Amend Handling**
Amendments in the `PdfGeneratorService` are primarily used to highlight changes between the current and previous values of fields in a PDF. The service identifies amended fields, applies specific styles, and renders both the current and previous values for clarity.

Key components involved in amend handling:
- **`amendedValue`**: A boolean flag indicating whether the current operation involves amendments.
- **`previousValue`**: The value of a field before the amendment.
- **`renderAmendLabel`**: A flag to determine if the amended label should be rendered.
- **Amend-specific styles**: Custom styles for amended fields, such as strikethrough for previous values.

---

### **2. Key Properties and Flags**
#### **`amendedValue`**
- **Definition**: A boolean flag that determines if the current operation involves amendments.
- **Initialization**:
- **createPDF**: Method Name
  ```typescript
  this.amendedValue = ((this.tnxStatCode === FccGlobalConstant.N004_UNCONTROLLED ||
    this.tnxStatCode === FccGlobalConstant.N004_CONTROLLED) &&
    this.tnxTypeCode === FccGlobalConstant.N002_AMEND
    && this.queryParams.get(FccGlobalConstant.SUB_T_TYPE_CODE) != FccGlobalConstant.N003_AMEND_RELEASE
    && amendProductsList.includes(this.productCode) && (this.operationType === FccGlobalConstant.PREVIEW
      || this.operationType === FccGlobalConstant.LIST_INQUIRY)) ? true : false;
  ```

#### **`previousValue`**
- **Purpose**: Stores the value of a field before the amendment.
- **Usage**: Compared with the current value to determine if a field has been amended.

#### **`renderAmendLabel`**
- **Purpose**: A flag to determine if the amended label should be rendered.
- **Logic**:
- **addFieldDetailsInPdf**: Method Name
  ```typescript
  if (this.commonService.isNonEmptyValue(fieldPreviousValue)
    && (this.commonService.replaceNextLineToBr(fieldPreviousValue) !== this.commonService.replaceNextLineToBr(fieldValue))
    && !this.eventsection && this.amendedValue) {
    renderAmendLabel = true;
  } else {
    renderAmendLabel = false;
  }
  ```

---

### **3. Amend Detection Logic**
The service identifies amended fields by comparing the `value` and `previousValue` of a field. If the values differ, the field is marked as amended.

#### **Key Code Snippet**
```typescript
if (this.commonService.isNonEmptyValue(fieldPreviousValue)
  && (this.commonService.replaceNextLineToBr(fieldPreviousValue) !== this.commonService.replaceNextLineToBr(fieldValue))
  && !this.eventsection && this.amendedValue) {
  renderAmendLabel = true;
}
```

#### **Handling Empty or Null Values**
- If `previousValue` is empty or null, it is replaced with a default value (`this.notEntered`).
- Example:
- **getFieldDataDetails**: Method Name
  ```typescript
  if (previousValue === '' && sectionControl.type === FccGlobalConstant.VIEW_MODE_TYPE) {
    previousValue = this.notEntered;
  }
  ```

---

### **4. Rendering Amended Fields**
Amended fields are rendered with specific styles to differentiate between the current and previous values.

#### **Rendering Logic**
- **Label**: The label of the field is rendered normally.
- **Current Value**: Rendered with default styles.
- **Previous Value**: Rendered with a strikethrough to indicate it has been amended.

#### **Key Code Snippet**
```typescript
if (previousValue && renderAmendLabel) {
  this.setContentStyles(fieldValue, undefined, true, xcord, maxAllowedLength, fieldContentYCordPrevValue);
  this.addContentValueToPdf(previousValue, xcord, maxAllowedLength, false, false, true);
}
```

---

### **5. Styling for Amended Fields**
Amended fields use specific styles to highlight changes:
- **Font Color**: A distinct color (e.g., red) is used for previous values.
- **Strikethrough**: A line is drawn through the previous value.

#### **Key Code Snippet**
```typescript
if (previousValue && renderAmendLabel) {
  this.pdf.setTextColor(this.pdfStylesService.getAmendSectionContentFontColour());
  const textWidth = this.pdf.getTextWidth(previousValue);
  const lineHeight = this.pdf.getLineHeight();
  this.pdf.setDrawColor(0, 0, 0); // Set line color to black
  this.pdf.setLineWidth(0.5); // Set line width
  this.pdf.line(xcord, fieldContentYCordPrevValue - lineHeight / 4, xcord + textWidth, fieldContentYCordPrevValue - lineHeight / 4);
}
```

---

### **6. Single and Multi-Column Handling**
Amended fields can be rendered in single or multi-column layouts. The layout is determined based on the field's configuration.

#### **Single Column**
- Used for fields with long text or specific configurations.
- Example:
  ```typescript
  if (fieldDetails.singleColumn) {
    this.addContentValueToPdf(fieldValue, firstColumnXCord, PdfConstants.MAX_LENGTH_SINGLE_COLUMN_350, false, true, true);
  }
  ```

#### **Multi-Column**
- Used for fields with shorter text.
- Example:
  ```typescript
  if (isFirstColumn) {
    this.addContentValueToPdf(fieldValue, firstColumnXCord, PdfConstants.MAX_LENGTH_TWO_COLUMN_230, false, false, true);
  } else {
    this.addContentValueToPdf(fieldValue, secondColumnXCord, PdfConstants.MAX_LENGTH_TWO_COLUMN_230, true, false, false);
  }
  ```

---

### **7. Utility Methods for Amend Handling**
#### **`setContentStyles`**
- Applies styles to the content, including amended fields.
- Example:
  ```typescript
  this.pdf.setTextColor(this.pdfStylesService.getAmendSectionContentFontColour());
  ```

#### **`addContentValueToPdf`**
- Adds the content value to the PDF, handling both current and previous values.
- Example:
  ```typescript
  this.addContentValueToPdf(fieldValue, xcord, maxAllowedLength, false, false, true, fieldPreviousValue);
  ```

---

### **8. Testing Amend-Related Changes**
To ensure the amend-related changes work as expected:
1. **Test Cases**:
   - Fields with no amendments.
   - Fields with amendments (current and previous values differ).
   - Fields with empty or null `previousValue`.
2. **Scenarios**:
   - Single-column layout.
   - Multi-column layout.
   - Different languages (e.g., Arabic, English).
3. **Visual Verification**:
   - Verify the PDF output for correct rendering of amended fields.

---

### **9. Best Practices**
- **Reusability**: Use utility methods like `setContentStyles` and `addContentValueToPdf` to avoid code duplication.
- **Modularity**: Keep amend-related logic separate from other functionalities.
- **Testing**: Ensure thorough testing for all edge cases, including different layouts and languages.

---

### **10. Conclusion**
The amend-related changes in `PdfGeneratorService` provide a robust mechanism for handling and rendering amendments in PDFs. By following this guide, developers can understand, extend, and maintain the amend-related functionality effectively.