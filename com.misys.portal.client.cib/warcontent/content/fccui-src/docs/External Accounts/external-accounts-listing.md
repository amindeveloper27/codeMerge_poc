# MPSSC-27402 External Accounts- Listing Page

As a user I should be able to see the listing screen where all the External accounts can be seen by user and can take respective actions.

## Tabs
User should be able to see the accounts in different tabs as per the status of the account

1. If maker-checker enabled tabs will be- Draft, Pending approval and Approved/Live
2. If maker-checker is disabled tabs will be - Draft and Approved/Live
```mermaid
flowchart TD
    A[External Accounts Listing Page] --> B{Maker-Checker Enabled?}
    B -->|Yes| C[Tabs: Draft, Pending Approval, Approved/Live]
    B -->|No| D[Tabs: Draft, Approved/Live]
```
## Property Changes

1. angular.makerCheckerScreens = BULK_TEMPLATE,BENEFICIARY_MASTER_MAINTENANCE_MC,BENEFICIARY_FILE_UPLOAD_MC,ENTITY_EXT_ACCOUNT_MAINTENANCE_MC 
2. admin.products = UT,BM,BU,EX

## Listing URL

http://localhost:4200/#/productListing?productCode=EX&option=ENTITY_EXT_ACCOUNT_MAINTENANCE_MC&category=CSF

## Candidates
Created two new candidates
1. ExternalAccount.java
2. ExternalAccountMaster.java
3. EntityAccountTnx.java - required for  GTP_ENTITY_ACCOUNT_TNX table data

## Listing Framework

1. Below entry added in urlaliases.xml
```xml
<alias name="LISTSCREEN_EX_CSF_ENTITY_EXT_ACCOUNT_MAINTENANCE_MC">/administration/listscreen/externalAccountsListScreen.json</alias>
```
```mermaid
flowchart TD
    A[External Accounts Tabs] --> B[Draft Tab]
    A --> C[Pending Approval Tab]
    A --> D[Approved/Live Tab]
    B --> E[externalAccountsDraftList.xml]
    C --> F[externalAccountsPendingApprovalList.xml]
    D --> G[externalAccountsApprovedList.xml]
```

## Columns and Actions in Listing

| Draft          | Pending Approval                              | Live  |
|-----------------------|------------------------------------------|-------------|
| Account Name           | Account Name         | Account Name                  |
| Account Number         | Account Number             | Account Number      |
| Currency        | Currency     | Currency      |
| Description      | Description           | Description      |
| Maker Name               | Maker Name             | -      |
| Event- New, Modify         | Event- New, Delete, Modify       | -        |
| Status- Draft, Returned   | Status-Pending Approval  | Status- Approved, Draft(Modified), Pending Approval (Deleted)        |
| Actions- Edit, Cancel, Details.              | Actions- Cancel, Authorise, Details, Edit        | Actions- Details, Modify, Delete      |

## Transaction Details in live tab

to get transaction details in live tab these columns are used

```xml
<column name="tnx@tnx_type_code" hidden = "y" />
	<column name="tnx@tnx_stat_code" hidden = "y" />
```

After getting the data the values are updated for all the row in one go from ViewerJson.java > visit method.

Where the condition added for candidate.

```java
else if (name.equalsIgnoreCase(EXTERNAL_ACCOUNT_MASTER) && TechnicalResourceProvider.YES.equalsIgnoreCase(node.isLockedbyBankCheck))
			        {
						try
						{
							items = AccountTnxSet.updateTnxDetailsInMasterAccounts(items, this.language);
						}
						catch (Exception e)
						{
							LOG.error("Failed to update tnx details in master accounts", e);
						}
			        }

```

Also this is the method responsible to update the values

```java
/**
	 * Updates transaction details in master accounts.
	 *
	 * @param items    A JSONArray containing account items to be updated.
	 * @param language The language code for localization.
	 * @return A JSONArray with updated transaction details.
	 * @throws Exception If any error occurs during the update process.
	 */
	public static JSONArray updateTnxDetailsInMasterAccounts(JSONArray items, String language) throws Exception
	{
		java.util.List<String> accountIds = new ArrayList();
		accountIds = items.toList().stream()
			.map(item -> new JSONObject((Map<?, ?>) item))
			.filter(rowData -> rowData.has(ACCOUNT_ID))
			.map(rowData -> rowData.getString(ACCOUNT_ID))
			.collect(Collectors.toList());
		
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rset = null;
		try
		{
			con = PoolBrokerService.getConnection();
			String formattedQuery = String.format(SQL_MASTER_ACCOUNT_TNX_DETAILS, 
				String.join(",", Collections.nCopies(accountIds.size(), "?")), 
				String.join(",", Collections.nCopies(accountIds.size(), "?")));
			pstmt = con.prepareStatement(formattedQuery);
			int index = 1;
			for (String accountId : accountIds) {
				pstmt.setString(index++, accountId);
			}
			pstmt.setString(index++, BusinessCodes.N004_BUSINESS_REJECT);
			pstmt.setString(index++, BusinessCodes.N004_CHECKER_RETURN_ACKNOWLEDGED);
			pstmt.setString(index++, BusinessCodes.N004_BUSINESS_REJECT);
			pstmt.setString(index++, BusinessCodes.N002_UPDATE);
			for (String accountId : accountIds) {
				pstmt.setString(index++, accountId);
			}
			rset = pstmt.executeQuery();
			Map<String, Map<String, String>> accountTnxMap = new HashMap<>();
			while (rset.next())
			{
				Map<String, String> tnxDetails = new HashMap<>();
				tnxDetails.put(TNX_TYPE_CODE, rset.getString(TNX_TYPE_CODE));
				tnxDetails.put(TNX_STAT_CODE, rset.getString(TNX_STAT_CODE));
				tnxDetails.put(MAKER_ID, rset.getString(MAKER_ID) == null ? "0" : rset.getString(MAKER_ID));
				tnxDetails.put(CHECKER_ID, rset.getString(CHECKER_ID) == null ? "0" : rset.getString(CHECKER_ID));
				accountTnxMap.put(rset.getString(ACCOUNT_ID), tnxDetails);
			}
			for (int i = 0; i < items.length(); i++)
			{
				String accountId = items.getJSONObject(i).getString(ACCOUNT_ID);
				String tnxStatCode = "";
				String tnxTypeCode = "";
				if (accountTnxMap.containsKey(accountId))
				{
					tnxStatCode = accountTnxMap.get(accountId).get(TNX_STAT_CODE);
					tnxTypeCode = accountTnxMap.get(accountId).get(TNX_TYPE_CODE);
					items.getJSONObject(i).put("tnx@tnx_type_code", tnxTypeCode);
					items.getJSONObject(i).put("tnx@tnx_stat_code", tnxStatCode);
					items.getJSONObject(i).put("tnx@maker_id", accountTnxMap.get(accountId).get(MAKER_ID));
					items.getJSONObject(i).put("tnx@checker_id", accountTnxMap.get(accountId).get(CHECKER_ID));
				}
				
				if(BusinessCodes.N004_ACKNOWLEDGED.equals(tnxStatCode) || BusinessCodes.N004_CHECKER_RETURN.equals(tnxStatCode) || BusinessCodes.N004_INCOMPLETE.equals(tnxStatCode) || BusinessCodes.N004_BUSINESS_REJECT.equals(tnxStatCode))
				{
					items.getJSONObject(i).put(STATUS, com.misys.portal.common.localization.Localization.getDecode(language,"N461",tnxStatCode));
				} else if("".equals(tnxStatCode)) {
					items.getJSONObject(i).put(STATUS, com.misys.portal.common.localization.Localization.getDecode(language,"N461",BusinessCodes.N004_ACKNOWLEDGED));
				} else
				{
					items.getJSONObject(i).put(STATUS, com.misys.portal.common.localization.Localization.getDecode(language,"N461",tnxTypeCode));
				}
				
				boolean isUpdateOrDelete = BusinessCodes.N002_UPDATE.equalsIgnoreCase(tnxTypeCode) ||
                        BusinessCodes.N002_DELETE.equalsIgnoreCase(tnxTypeCode);

				boolean isPending = BusinessCodes.N004_UNCONTROLLED.equalsIgnoreCase(tnxStatCode) || 
									BusinessCodes.N004_INCOMPLETE.equalsIgnoreCase(tnxStatCode) || 
									BusinessCodes.N004_CHECKER_RETURN.equalsIgnoreCase(tnxStatCode);
				String actions = items.getJSONObject(i).getString(ACTION);
				List<String> actionList = new ArrayList<>(Arrays.asList(actions.split(",")));
				// Edit
				if(BusinessCodes.N002_DELETE.equalsIgnoreCase(tnxTypeCode)) {
					actionList.remove(EDIT_BENEFICIARY);
					items.getJSONObject(i).put(ACTION, String.join(",", actionList));
				}
				// delete
				if (isUpdateOrDelete && isPending) {
					actionList.remove(DELETE_ADMIN_FEATURE);
					items.getJSONObject(i).put(ACTION, String.join(",", actionList));
				}
				
				
			}
		}
		catch (Exception exception)
		{
			LOG.error("Failed to get Master accounts", exception);
			throw exception;
		}
		finally
		{
			Utils.closeResources(con, pstmt, rset);
		}
		return items;
		
	}
```


For Draft and pending approval tab entity and maker id columns values are coming from joining the table at candidate level. Please refer below code in ExternalAccount.java

```java
@Override
	public ReferenceField getReference(String fieldName)
	{
		String referenceName = fieldName.substring(0, fieldName.indexOf('@'));
		if (referenceName.equalsIgnoreCase("EntityAccount"))
		{
			Candidate entityAccount = CandidateFactory.newCandidate("EntityAccountTnx");
			Filter filter = new Filter();
			filter.addOuterJoin("account_id", entityAccount, "account_id", ENTITY_ACCOUNT_TNX);
			ReferenceField ref = new ReferenceField(ENTITY_ACCOUNT_TNX,
					entityAccount.getField(new Column(fieldName.substring(fieldName.indexOf('@') + 1))),
					entityAccount, filter);
			return ref;
		}
		
		if (referenceName.startsWith(MAKER_ID)) {
			
			Candidate statement = CandidateFactory.newCandidate("User");
			Filter filter = new Filter();
			filter.addOuterJoin(
						"maker_id",
						statement,
						"user_id",
						"User"
						);
			
			return new ReferenceField("User",
					statement.getField(new Column(fieldName.substring(fieldName.indexOf('@') + 1))),
					statement, filter);
		}
		return null;
	}

```






