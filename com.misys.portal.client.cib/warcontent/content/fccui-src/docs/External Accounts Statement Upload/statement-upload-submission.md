## Design Documentation for External Statements Upload Form Submission

### 1. Database Details

**Master Table**: GTP_EXT_STMT_FILE_UPLOAD.

**Transaction Table**: GTP_EXT_STMT_FILE_UPLOAD_TNX

### 2. Server side Details
1. **Call API `documentsSystemFeatures` to upload the statement file and fetch the response to get the attachment id.**
2. **Submit the form by calling `generic-admin-save` API with proper payload.**
3. **Create API mapping model JSON file to map the payload value properly and map the attachment id along with that.**
4. **Insert proper action code combination into `module_CSFStaticData.xml` for submit scenario.**
5. **The `generic-admin-save` calls the `persistGenericFeature` method of `GenericAdminServiceImpl.java`, where the system fetches the bean for External Account statement upload based on product code `EU`.**
6. **Create a service class `CSFExternalAccountStatementUploadServiceImpl.java` with bean name `EUServiceImpl` and the service implements `CustomerSystemFeaturesService.java`.**
7. **Inside the `submit` method of `CSFExternalAccountStatementUploadServiceImpl.java`, call the method `saveExternalAccountStmtFileMC` of `ExternalAccountStatementUploadPortlet.java` portlet.**
8. **Once the submission is successful, call the `details` method to fetch submission details which will be shown as the response of `generic-admin-save` API.**

### 3. Flow Diagram

```mermaid
graph
    A[Call API /documentsSystemFeatures] --> B[Fetch attachment ID]
    B --> C[Submit form via /generic-admin-save API]
    C --> D[Create API mapping model JSON]
    D --> E[Insert action code in `module_CSFStaticData.xml`]
    E --> F[`persistGenericFeature` in `GenericAdminServiceImpl.java`]
    F --> G[Fetch bean for product code `EU`]
    G --> H[Create `CSFExternalAccountStatementUploadServiceImpl.java`]
    H --> I[`submit` calls `saveExternalAccountStmtFileMC` in `ExternalAccountStatementUploadPortlet.java`]
    I --> J[Call `details` method to fetch submission details]
    J --> K[Return response of `generic-admin-save` API]
```