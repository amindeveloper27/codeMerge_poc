# Amend Framework

## Overview

Amend functionality is currently available for the following products in FCC:
- **ILC**: Import Letter of Credit
- **SI**: Issued Standby LC
- **BG**: Undertaking Issued  
- **EC**: Export Collection 

### Amend Functional Flow Diagram

![Functional Flow Diagram](../Amend%20Documents/assets/functional_flow_diagram.png)


## Core Components Related to Amend
- `summary-details` component
- `product` component
- `fcc-base`
- `pdf-generator` service
- `amend-view-comparision` component
- `amend-view-dialog` component
- `amend-common` service
- Product-specific section component and services

## Key amend form Json properties
- amendSpecificField            - IF true amend lable should not be dispalyed
- isNotRequiredForComparison    - IF true field should not be shown in comparision screen


## Post Fixing the Issue

### Steps to Follow:
1. Verify the change for all supported languages.
2. Verify the preview screen.
3. Verify the view screen.
4. Verify the comparison popup.
5. Verify the PDF document for every download option available.

---

## Form-Driven Amend Fields Rendering

### JSON Schema Example

A new JSON section has been created in the existing form model. The `amendFormFields` key is used to identify sections that should not be added to the stepper. Each section-level control uses a `true` or `false` boolean to determine rendering.

```json
"amendFormFields": {
  "formControls": {
    "generalDetails": {
      "requestTypeLC": false,
      "modeofTransmission": false,
      "advSendModeText": false,
      "amendNarrativeText": true,
      "amendmentNarrative": true,
      "createFrom": false,
      "createFromOptions": false,
      "provisionalLCToggle": false,
      "purchaseOrderReferenceView": false
    },
    "applicantBeneficiaryDetails": {
      "applicantcountry": true
    },
    "amountChargeDetails": {
      "amountChargeAmount": true,
      "orgLCAmt": true,
      "amount": false,
      "lcAvailableAmt": true,
      "outstandingAmount": true,
      "newLCAmt": true,
      "variationInDrawingText": true,
      "outStdcurCharges": false,
      "amendmentChargesLabel": false,
      "amendmentCharges": true
    },
    "shipmentDetails": {
      "shipmentPeriod": false
    },
    "drawerDraweeDetails": {
      "draweeFullAddress": false
    },
    "adviseThroughBank": {},
    "advisingBank": {
      "advisingBankcountry": false
    },
    "narrativeDetails": {
      "narrativeCount": false
    },
    "paymentDetails": {
      "paymentDetailsBankcountry": false
    }
  }
}
```

---

### Section-Wise Amend Fields Rendering Logic

The following method is used to determine control rendering (`true`/`false`) based on the amend form fields metadata from the respective form JSON. This method should also handle rendering for any new section or form model added.

#### Arguments:
- `@form`: Current section form
- `@sectionName`: Current section name

#### Example Code:

```typescript
amendFormFields() {
  this.amendCommonService.amendFormFields(this.form, this.sectionName);
  // Other business logic...
}
```

![amend general document](/Amend%20Documents/assets/amend-general-document.png)