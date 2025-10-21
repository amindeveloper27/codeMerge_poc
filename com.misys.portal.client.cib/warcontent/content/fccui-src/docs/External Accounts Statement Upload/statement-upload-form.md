## Design Documentation for External Statements Upload Form

### 1. Database Entry for Form

- **Step**: Introduced an entry in the `GTP_PARAM_DATA` table.
- **Details**:
  - **Table**: `GTP_PARAM_DATA`
  - **param_id**: `P707`
  - **product code**: `EU` (in `key_3`)
  - **category**: `CSF` (in `key_10`)

### 2. Form Model JSON

- **Step**: Created `EUFormModel.json`.
- **Details**:
  - Contains information about the contents of the form.
  - Specifies the components that the form will use.

### 3. Angular Components

- **Step**: Created two Angular components.
- **Details**:
  - **Component 1**: `csf-statement-upload-general-details`
    - Purpose: Renders the form for statement upload.
  - **Component 2**: `csf-statement-upload-dialog`
    - Purpose: Displays the file upload dialog for uploading files.

### 4. Database Entry for File Upload Constraints

- **Step**: Introduced an entry in the `GTP_PARAM_DATA` table to fetch file upload constraints.
- **Details**:
  - **Table**: `GTP_PARAM_DATA`
  - **param_id**: `P810`
  - Constraints:
    - Allowed file extensions
    - Maximum number of files allowed to be uploaded
    - Maximum size of the file allowed
  
### 5. PR for the Story Changes

-**PR**: https://github.com/fin-lending/fbcc-5.x/pull/3331

### Mermaid Diagram

```mermaid
---
id: 8984e29c-e81d-4024-b328-26f76ea2738a
---
graph  
    A[Database Entry] -->|P707 param_id| B[GTP_PARAM_DATA table]
    B -->|product code 'EU'| C[Form Entry]
    C -->|category 'CSF'| D[EUFormModel.json]
    D --> E[Form Contents & Components]

    E --> F[Angular Components]
    F -->|csf-statement-upload-general-details| G[Render Statement Upload Form]
    F -->|csf-statement-upload-dialog| H[Display File Upload Dialog]

    A -->|P810 param_id| I[Database Entry for File Upload]
    I --> J[Allowed File Extensions]
    I --> K[Max Number of Files]
    I --> L[Max File Size]
```

This documentation provides a detailed overview of the steps taken to bring up the External Statements Upload Form, along with the corresponding Mermaid diagram.