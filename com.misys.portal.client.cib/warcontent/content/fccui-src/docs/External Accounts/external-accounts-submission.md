## Design Documentation for External Accounts Form Submission

### 1. Database Details

**Master Table**: GTP_ACCOUNT.

**Transaction Table**: GTP_ACCOUNT_TNX

**Dependent Tables**: GTP_ENTITY_ACCOUNT, GTP_ENTITY_ACCOUNT_TNX, GTP_CUSTOMER_ACCOUNT, GTP_CUSTOMER_ACCOUNT_TNX

### 2. Server side Details
1. **Generic save api is triggered by either manual save, or on clicking next.**
2. **Submit the form by calling `generic-admin-save` API with proper payload.**
3. **Create API mapping model JSON file to map the payload value properly and map the form values.**
4. **Insert proper action code combination into `module_CSFStaticData.xml` for submit scenario.**
5. **The `generic-admin-save` calls the `persistGenericFeature` method of `GenericAdminServiceImpl.java`, where the system fetches the bean for External Account Form based on product code `EX`.**
6. **Create a service class `CSFExternalAccountsService.java` with bean name `EXServiceImpl` and the service implements `CustomerSystemFeaturesService.java`.**
7. **For saving a new transaction, inside the `save` method of `CSFExternalAccountsService.java`, call the method `saveOnlyNewExternalAccountMasterMC` of `CSFExternalAccountMCPortlet.java` portlet.**
7. **For submission of the same, inside the `submit` method of `CSFExternalAccountsService.java`, call the method `saveExternalAccountMC` of `CSFExternalAccountMCPortlet.java` portlet.**
8. **Once the submission is successful, call the `details` method to fetch submission details which will be shown as the response of `generic-admin-save` API.**

### 3. Flow Diagram

```mermaid
graph
  A[User triggers save or next] --> B[Call generic-admin-save API with payload]
  B --> C[API mapping model maps form values]
  C --> D[Action code inserted in module_CSFStaticData.xml]
  D --> E[persistGenericFeature in GenericAdminServiceImpl.java]
  E --> F{Product code 'EX'?}
  F -- Yes --> G[Fetch EXServiceImpl bean (CSFExternalAccountsService.java)]
  G --> H{Action: Save or Submit?}
  H -- Save --> I[Call saveOnlyNewExternalAccountMasterMC in CSFExternalAccountMCPortlet.java]
  H -- Submit --> J[Call saveExternalAccountMC in CSFExternalAccountMCPortlet.java]
  I & J --> K[On success, call details method]
  K --> L[Return submission details in generic-admin-save API response]

```