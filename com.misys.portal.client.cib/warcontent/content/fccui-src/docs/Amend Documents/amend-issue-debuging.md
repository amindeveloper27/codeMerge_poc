# Debugging and Fixing Amend Related Issue

## Issue Details

**Issue ID:** [MPS-85652](https://jira.finastra.com/browse/MPS-85652)

**Replication Steps:**
1. **Pre-requisite:** Language is set to French or Arabic.
2. Login to FCC as a customer.
3. Navigate to **Trade Services >> Import Letter Of Credit**.
4. Click on the **amend** icon.
5. Click on **Preview**.

**Actual Result:**  
Non-transferable, revolving checkboxes, and payment details are displayed as amended in the preview screen even though no changes are made.

**Expected Result:**  
Fields should not be displayed as amended when no changes are made.

**Module:**  
Import Letter of Credit.

---

## Investigate the Issue

The development team should analyze the code related to the preview functionality in the **Import Letter of Credit** module to identify the root cause of the defect.

### Step 1: Identify Where the Fields Are Added or Displayed
- Check the respective section and its logic:
  - **General Details Section:** `general-details.component.ts`
  - **Amount and Charge Details Section:** `amount-charge-details.component.ts`
- Check the `amend.common.service` where these masterValue and compare value is added.
  Use console.log to log the data which is getting added in the control params.
 
 ![updateFieldControlPreviousValue](/Amend%20Documents/assets/image.png)
 
 # Logged data in browser console
 ![console log data](/Amend%20Documents/assets/image-1.png)
### Step 2: Check If the Issue Is Replicated in Preview/View Screen or PDF
- Investigate amend-related code changes in:
  - `summary-details.component.ts`
  - `pdf-generator.service`
- Add `console.log` statements wherever `master` and `tnxVal` are set to trace the issue.

![console log screen shot](/Amend%20Documents/assets/amend-issue-debug-log.png)

---
If we observe the log data master value and current value are diffrent.

## Fix the Code

The root casue for the issue is on summary-details component.

Before fixing the issue the code changes are like this 

```typescript
 populateAmendMasterCheckboxValue(control: any, masterVal: any): string {
      return (masterVal.toLowerCase() === 'y' || masterVal.toLowerCase() === 'yes') ? `${this.translateService.instant('yes')}` :
                  `${this.translateService.instant('no')}`;
  }
```

Below is the fix changes where we are handling for other language as well.

```typescript
 populateAmendMasterCheckboxValue(control: any, masterVal: any): string {
      if(this.translateService.instant('yes') === masterVal || this.translateService.instant('no') === masterVal) {
         return masterVal;
      }
      return (masterVal.toLowerCase() === 'y' || masterVal.toLowerCase() === 'yes') ? `${this.translateService.instant('yes')}` :
                  `${this.translateService.instant('no')}`;
  }
```

Once the issue is identified, the development team should make the necessary code changes to ensure that the **non-transferable**, **revolving checkboxes**, and **payment details** are not displayed as amended when no changes are made.


