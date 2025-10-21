### Developer Guide: Amend-Related Changes in `AmendComparisonDialogComponent`

This guide provides a detailed explanation of the `AmendComparisonDialogComponent` and its amend-related functionality. It covers the purpose, key properties, methods, workflows, and best practices for maintaining and extending the component.

---

### 1. **Component Overview**
The `AmendComparisonDialogComponent` is designed to facilitate the comparison of transactions in an amendment workflow. It provides a dropdown for selecting transactions, displays transaction details in a comparison view, and dynamically updates the UI based on user interactions.

---

### 2. **Key Properties**
The following properties are central to the amend-related functionality:

| **Property**              | **Type**         | **Description**                                                                                     |
|---------------------------|------------------|-----------------------------------------------------------------------------------------------------|
| `transactionId`           | `string`         | Stores the ID of the currently selected transaction.                                                |
| `referenceId`             | `string`         | Extracted from query parameters, used to identify the transaction reference.                        |
| `tnxTypeCode`             | `string`         | Represents the transaction type code.                                                              |
| `selectedTransaction`     | `any`            | Holds the currently selected transaction object.                                                    |
| `transactionList`         | `any[]`          | Contains the list of transactions available for comparison.                                         |
| `dropdownOptions`         | `CardData[]`     | Stores the dropdown options for selecting transactions.                                             |
| `secondCardData`          | `CardData[]`     | Stores the data for the second card in the comparison view.                                         |
| `paramsForSecondCard`     | `any`            | Holds parameters required for rendering the second card.                                            |
| `previousTnxId`           | `string`         | Stores the ID of the previous transaction for comparison.                                           |
| `transaction1Header`      | `string`         | Header text for the first transaction card.                                                        |
| `transaction2Header`      | `string`         | Header text for the second transaction card.                                                       |
| `fetchSubTnxType`         | `any`            | Stores the sub-transaction type of the selected transaction.                                        |

---

### 3. **Key Methods**
#### 3.1 `ngOnInit()`
- **Purpose**: Initializes the component and sets up the transaction comparison data.
- **Key Steps**:
  1. Extracts `referenceId` and `tnxTypeCode` from query parameters.
  2. Sets the `operation` to `'PREVIEW'` and `mode` to `'view'`.
  3. Retrieves transaction data from `dynamicDialogConfig`.
  4. Calls `populateSecondCard()` to prepare data for the second card.
  5. Sets the selected dropdown option based on the current transaction.

#### 3.2 `populateSecondCard()`
- **Purpose**: Populates the data for the second card and dropdown options.
- **Key Steps**:
  1. Iterates over `transactionList` to filter and format transaction data.
  2. Adds valid transactions to `dropDownCardData` and `secondCardData`.
  3. Identifies the `previousTnxId` and sets the `transaction2Header`.
  4. Prepares `paramsForSecondCard` with necessary parameters for rendering.

#### 3.3 `onChangeDropdownField(event, selectedOption)`
- **Purpose**: Handles changes in the dropdown selection and updates the comparison parameters.
- **Key Steps**:
  1. Identifies the newly selected transaction and its corresponding previous transaction.
  2. Updates `paramsForSecondCard` with the new transaction details.
  3. Triggers the `initiateProdComp$` observable to refresh the comparison view.

#### 3.4 `fetchSubTnxTypeStr(subtnx: any)`
- **Purpose**: Translates sub-transaction type codes into human-readable strings.
- **Key Steps**:
  1. Checks if the `subtnx` value matches specific codes (`'01'`, `'02'`, `'03'`).
  2. Uses the `TranslateService` to fetch the corresponding localized string.

#### 3.5 `ngOnDestroy()`
- **Purpose**: Cleans up resources and resets states when the component is destroyed.
- **Key Steps**:
  1. Clears the state using `stateService`.
  2. Unsubscribes from the `subscription`.
  3. Resets flags in `commonService` (e.g., `comparisonPopup`, `amendtoggleValue`).

---

### 4. **Amendment Workflow**
#### 4.1 Initialization
- The component fetches the `referenceId` and `tnxTypeCode` from the query parameters.
- It retrieves the selected transaction and transaction list from `dynamicDialogConfig`.

#### 4.2 Dropdown Options
- The `populateSecondCard()` method filters and formats transactions into dropdown options.
- The dropdown options exclude transactions with specific `productStatCode` values (e.g., `PROD_STAT_CODE_AMENDMENT_AWAITING_BENE_APPROVAL`).

#### 4.3 Transaction Comparison
- The component identifies the `previousTnxId` for comparison based on the selected transaction.
- It updates the headers (`transaction1Header`, `transaction2Header`) and parameters (`paramsForSecondCard`) for the comparison view.

#### 4.4 Dropdown Change Handling
- When the user selects a new transaction from the dropdown, the `onChangeDropdownField()` method updates the comparison parameters and refreshes the view.

---

### 5. **Dynamic Dialog Configuration**
The `dynamicDialogConfig` provides the following data:
- `selectedTransaction`: The transaction currently selected by the user.
- `transactionList`: The list of all transactions available for comparison.
- `data`: Additional metadata required for rendering the component.

---

### 6. **Constants and Services**
#### 6.1 Constants
- `FccGlobalConstant`: Provides constants like `LENGTH_0`, `LENGTH_2`, `PROD_STAT_CODE_AMENDMENT_AWAITING_BENE_APPROVAL`, etc.

#### 6.2 Services
- `CommonService`: Manages global flags like `comparisonPopup` and triggers events using observables (e.g., `initiateProdComp$`).
- `TranslateService`: Handles localization and translation of strings.
- `ProductStateService`: Manages the state of the product during the amendment process.

---

### 7. **Styling**
The `ngAfterViewInit()` method applies custom styles to dropdown elements:
- Removes the bottom border of the dropdown label.
- Sets background color, border, and width for dropdown elements.

---

### 8. **Best Practices**
- **Subscription Management**: Always unsubscribe from observables in `ngOnDestroy()` to prevent memory leaks.
- **Constants Usage**: Use `FccGlobalConstant` for consistent and maintainable code.
- **Localization**: Use `TranslateService` for all user-facing strings to support multiple languages.

---

### 9. **Future Enhancements**
- **Error Handling**: Add error handling for cases where `referenceId` or `selectedTransaction` is missing.
- **Unit Tests**: Write unit tests for methods like `populateSecondCard()` and `onChangeDropdownField()` to ensure correctness.
- **Dynamic Styling**: Move inline styles in `ngAfterViewInit()` to a dedicated SCSS file for better maintainability.

---

This guide provides a comprehensive understanding of the amend-related changes in the `AmendComparisonDialogComponent`. It should help developers maintain, debug, and extend the component effectively.