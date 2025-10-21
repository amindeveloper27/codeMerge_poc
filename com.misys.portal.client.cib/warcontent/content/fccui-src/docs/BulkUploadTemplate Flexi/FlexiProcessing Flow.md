## ## Design Documentation for Processing the existing MT103 template ensuring SNA and HybridFields validations.

Specifically, we'll look processing logic after uploading  an MT103 template with SNA and hybrid fields, considering the mandatory SNA fields validations.

### Scenarios to consider:
1.Working Scenario: Uploading a file where all mandatory fields are provided.
<br>
2.Missing SNA Fields: Uploading a file without all mandatory SNA fields.
<br>
3.Incomplete Template Creation: Creating a template without selecting all mandatory fields.

### Param Id's being used
1.List of fields fetching from P341 - DATA_2 -  GTP_LARGE_PARAM_DATA
<br>
2.Mandatory SNA fetching from P608 - DATA_1 - GTP__PARAM_DATA

### Significance of methods which was newly Introduced

1.validateSNAFieldsForCustom() - Validates the SNA fields in the provided line of data and the 3 scenarios mentioned above was handled in this method.
<br>
2.validateFieldForCustom() - Perform both regex and length validations on a field value and updates the error codes map if validation fails.
<br>
3.Both methods was introduced under BulkUtils class.

### Mermaid Diagram for the Flow of bulk upload template processing
```mermaid

flowchart LR
    A["FCC UI"]
    B["BulkFileProcessor"]
    C["BulkUploadCSVCustomMode processUploadedBulkFile()"]
    D["Below methods will be trigreed respectively 
       processUploadedBulkFileForMulti()
       mapToBulk()
       ValidateFlexiInput()"]
    E["isInternationalPayment()?"]
    A -- BU Submission --- B
    B -- Based on mode - Custom --- C
    C -- Based on upload format - Flexi --- D
    D --- E
    E --> |Yes| I(("validateSNAFieldsForCustom method"))
    E --> |No| F[Further Processing]
```
### Mermaid Diagram for SNA processing logic


```mermaid
---
id: 8984e29c-e81d-4024-b328-26f76ea2738a
---
graph 
    A["validateSNAFieldsForCustom()"] -->B[enable.structured.address]
    B -->|false| C[Return ErrorCodes]
    B --> |true| D[Is all mandatory fields are selected while template creation?]
    D --> |false| K
    K --> C
    D --> |true| L[Iterating through all SNA fields]
    L --> E[Is current filed is mandatory and not present in transaction columns?]
    E --> |true| M
    E --> |false| F[validateFieldForCustom]
    F --> H[Regex Validation]
    F --> I[length Validation]
    H --> |Success|L
    H --> |Fail| M
    I --> |Success|L
    I --> |Fail| M
    K[Append ErrorCode]
    M[Append ErrorCode]
    M --> L
    L --> |loop exit| C
    C --> N[Further Processing]

    
    
```
    

