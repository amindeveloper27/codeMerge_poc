## Design Documentation for External Accounts Form

### 1. Database Entry for Form

- **Step**: Introduced an entry in the `GTP_PARAM_DATA` table.
- **Details**:
  - **Table**: `GTP_PARAM_DATA`
  - **param_id**: `P707`
  - **product code**: `EX` (in `key_3`)
  - **category**: `CSF` (in `key_10`)

### 2. Form Model JSON

- **Step**: Created `EXFormModel.json`.
- **Details**:
  - Contains information about the contents of the form.
  - Specifies the components that the form will use.

### 3. Angular Components

- **Step**: Created angular component.
- **Details**:
  - **Component 1**: `csf-external-accounts-general-details`
    - Purpose: Renders the form for external accounts.

### 4. Database Entry for SNA fields

- **Step**: Introduced an entry in the `GTP_PARAM_DATA` table to fetch structured address configuration.
- **Details**:
  - **Table**: `GTP_PARAM_DATA`
  - **param_id**: `P608`

### 5. Property changes

- **Step**: Made the following changes in `portal.properties`
- **Details**:
  - **Property**: `angular.products,angular.makerCheckerScreens`
  - **value**: `EX`

  - **Property**: `angular.makerCheckerScreens`
  - **value**: `ENTITY_EXT_ACCOUNT_MAINTENANCE_MC`

  - **Property**: `admin.products`
  - **value**: `EX`



### Mermaid Diagram

```mermaid

graph TD
    A[External Accounts Form] --> B[Database Entry for Form]
    B -->|Table: GTP_PARAM_DATA| C[param_id: P707]
    C --> D[Product Code: EX (key_3)]
    C --> E[Category: CSF (key_10)]
    A --> F[Form Model JSON]
    F --> G[EXFormModel.json]
    G --> H[Contains form contents and components]
    A --> I[Angular Components]
    I --> J[Component: csf-external-accounts-general-details]
    J --> K[Renders form for external accounts]
    A --> L[Database Entry for SNA fields]
    L -->|Table: GTP_PARAM_DATA| M[param_id: P608]
    A --> N[Property Changes]
    N --> O[angular.products,angular.makerCheckerScreens: EX]
    N --> P[angular.makerCheckerScreens: ENTITY_EXT_ACCOUNT_MAINTENANCE_MC]
    N --> Q[admin.products: EX]
    
This documentation provides a detailed overview of the steps taken to bring up the External Accounts Form, along with the corresponding Mermaid diagram.