package com.misys.portal.client.common;

import org.json.JSONObject;

public class MockPartyAccountResponse {
    public static JSONObject accountResponse() {
        String jsonResponse = "{\n" +
                        "    \"PartyAcctRelInqRs\": {\n" +
                        "        \"Status\": {\n" +
                        "            \"StatusCode\": \"0\",\n" +
                        "            \"Severity\": \"Info\",\n" +
                        "            \"StatusDesc\": \"Success\"\n" +
                        "        },\n" +
                        "        \"RqUID\": \"faefe9b4-ffdd-4d5e-a8c3-eec6f9e6a50b\",\n" +
                        "        \"PartyAcctRelRec\": [\n" +
                        "            {\n" +
                        "                \"PartyAcctRelInfo\": {\n" +
                        "                    \"PartyRef\": {\n" +
                        "                        \"PartyKeys\": {\n" +
                        "                            \"PartyId\": \"2242\"\n" +
                        "                        }\n" +
                        "                    },\n" +
                        "                    \"AcctRef\": {\n" +
                        "                        \"AcctKeys\": {\n" +
                        "                            \"AcctId\": \"1000057479\",\n" +
                        "                            \"AcctNum\": \"1000057479\",\n" +
                        "                            \"AcctCur\": \"USD\",\n" +
                        "                            \"AcctTitle\": \"Tester\"\n" +
                        "                        },\n" +
                        "                        \"AcctRec\": {\n" +
                        "                            \"AcctEnvr\": {\n" +
                        "                                \"ChkBkInd\": \"false\",\n" +
                        "                                \"IslamicInd\": \"false\"\n" +
                        "                            },\n" +
                        "                            \"AcctStatus\": {\n" +
                        "                                \"AcctStatusCode\": \"Active\"\n" +
                        "                            }\n" +
                        "                        },\n" +
                        "                        \"AcctInfo\": {\n" +
                        "                            \"CurCode\": {\n" +
                        "                                \"CurCodeType\": \"ISO 4217\",\n" +
                        "                                \"CurCodeValue\": \"AED\"\n" +
                        "                            },\n" +
                        "                            \"IBAN\": \"AE920230000001000057479\",\n" +
                        "                            \"FIData\": {\n" +
                        "                                \"BranchIdent\": \"17\",\n" +
                        "                                \"BranchName\": \"Main Branch\"\n" +
                        "                            },\n" +
                        "                            \"AcctType\": [\n" +
                        "                                {\n" +
                        "                                    \"AcctTypeCode\": \"CIB AcctCode\",\n" +
                        "                                    \"AcctTypeValue\": \"CCA\"\n" +
                        "                                },\n" +
                        "                                {\n" +
                        "                                    \"AcctTypeCode\": \"CIB ApplicationType\",\n" +
                        "                                    \"AcctTypeValue\": \"CK\"\n" +
                        "                                }\n" +
                        "                            ],\n" +
                        "                            \"AcctTitle\": \"TAYEB AFSAR TRADING EST LLC\",\n" +
                        "                            \"OpenDt\": \"1985-02-06\",\n" +
                        "                            \"AcctBal\": [\n" +
                        "                                {\n" +
                        "                                    \"BalType\": \"CurBal\",\n" +
                        "                                    \"CurAmt\": {\n" +
                        "                                        \"Amt\": \"-20556414.56\",\n" +
                        "                                        \"CurCode\": {\n" +
                        "                                            \"CurCodeType\": \"ISO 4217\",\n" +
                        "                                            \"CurCodeValue\": \"AED\"\n" +
                        "                                        }\n" +
                        "                                    }\n" +
                        "                                },\n" +
                        "                                {\n" +
                        "                                    \"BalType\": \"AvlBal\",\n" +
                        "                                    \"CurAmt\": {\n" +
                        "                                        \"Amt\": \"-6863746.62\",\n" +
                        "                                        \"CurCode\": {\n" +
                        "                                            \"CurCodeType\": \"ISO 4217\",\n" +
                        "                                            \"CurCodeValue\": \"AED\"\n" +
                        "                                        }\n" +
                        "                                    }\n" +
                        "                                },\n" +
                        "                                {\n" +
                        "                                    \"BalType\": \"HoldBal\",\n" +
                        "                                    \"CurAmt\": {\n" +
                        "                                        \"Amt\": \"6307332.06\",\n" +
                        "                                        \"CurCode\": {\n" +
                        "                                            \"CurCodeType\": \"ISO 4217\",\n" +
                        "                                            \"CurCodeValue\": \"AED\"\n" +
                        "                                        }\n" +
                        "                                    }\n" +
                        "                                },\n" +
                        "                                {\n" +
                        "                                    \"BalType\": \"FloatBal\",\n" +
                        "                                    \"CurAmt\": {\n" +
                        "                                        \"Amt\": \"0.00\",\n" +
                        "                                        \"CurCode\": {\n" +
                        "                                            \"CurCodeType\": \"ISO 4217\",\n" +
                        "                                            \"CurCodeValue\": \"AED\"\n" +
                        "                                        }\n" +
                        "                                    }\n" +
                        "                                }\n" +
                        "                            ]\n" +
                        "\n" +
                        "                        }\n" +
                        "                    }\n" +
                        "                }\n" +
                        "            },\n" +
                        "\n" +
                        "\n" +
                        "            {\n" +
                        "                \"PartyAcctRelInfo\": {\n" +
                        "                    \"PartyRef\": {\n" +
                        "                        \"PartyKeys\": {\n" +
                        "                            \"PartyId\": \"2242\"\n" +
                        "                        }\n" +
                        "                    },\n" +
                        "                    \"AcctRef\": {\n" +
                        "                        \"AcctKeys\": {\n" +
                        "                            \"AcctId\": \"1001159753\"\n" +
                        "                        },\n" +
                        "                        \"AcctInfo\": {\n" +
                        "                            \"CurCode\": {\n" +
                        "                                \"CurCodeType\": \"ISO 4217\",\n" +
                        "                                \"CurCodeValue\": \"USD\"\n" +
                        "                            },\n" +
                        "                            \"IBAN\": \"AE400230000001001159753\",\n" +
                        "                            \"FIData\": {\n" +
                        "                                \"BranchIdent\": \"99\",\n" +
                        "                                \"BranchName\": \"Head Office\"\n" +
                        "                            },\n" +
                        "                            \"AcctType\": [\n" +
                        "                                {\n" +
                        "                                    \"AcctTypeCode\": \"CIB AcctCode\",\n" +
                        "                                    \"AcctTypeValue\": \"COB\"\n" +
                        "                                },\n" +
                        "                                {\n" +
                        "                                    \"AcctTypeCode\": \"CIB ApplicationType\",\n" +
                        "                                    \"AcctTypeValue\": \"CK\"\n" +
                        "                                }\n" +
                        "                            ],\n" +
                        "                            \"AcctTitle\": \"TAYEB AFSAR TRADING EST,\",\n" +
                        "                            \"OpenDt\": \"2009-07-14\",\n" +
                        "                            \"AcctBal\": [\n" +
                        "                                {\n" +
                        "                                    \"BalType\": \"CurBal\",\n" +
                        "                                    \"CurAmt\": {\n" +
                        "                                        \"Amt\": \"0.00\",\n" +
                        "                                        \"CurCode\": {\n" +
                        "                                            \"CurCodeType\": \"ISO 4217\",\n" +
                        "                                            \"CurCodeValue\": \"USD\"\n" +
                        "                                        }\n" +
                        "                                    }\n" +
                        "                                },\n" +
                        "                                {\n" +
                        "                                    \"BalType\": \"AvlBal\",\n" +
                        "                                    \"CurAmt\": {\n" +
                        "                                        \"Amt\": \"0.00\",\n" +
                        "                                        \"CurCode\": {\n" +
                        "                                            \"CurCodeType\": \"ISO 4217\",\n" +
                        "                                            \"CurCodeValue\": \"USD\"\n" +
                        "                                        }\n" +
                        "                                    }\n" +
                        "                                },\n" +
                        "                                {\n" +
                        "                                    \"BalType\": \"HoldBal\",\n" +
                        "                                    \"CurAmt\": {\n" +
                        "                                        \"Amt\": \"0.00\",\n" +
                        "                                        \"CurCode\": {\n" +
                        "                                            \"CurCodeType\": \"ISO 4217\",\n" +
                        "                                            \"CurCodeValue\": \"USD\"\n" +
                        "                                        }\n" +
                        "                                    }\n" +
                        "                                },\n" +
                        "                                {\n" +
                        "                                    \"BalType\": \"FloatBal\",\n" +
                        "                                    \"CurAmt\": {\n" +
                        "                                        \"Amt\": \"0.00\",\n" +
                        "                                        \"CurCode\": {\n" +
                        "                                            \"CurCodeType\": \"ISO 4217\",\n" +
                        "                                            \"CurCodeValue\": \"USD\"\n" +
                        "                                        }\n" +
                        "                                    }\n" +
                        "                                }\n" +
                        "                            ],\n" +
                        "                            \"Segmentation\": {\n" +
                        "                                \"SegmentCode\": \"10\",\n" +
                        "                                \"SegmentDesc\": null,\n" +
                        "                                \"ChargeSegmentId\": null\n" +
                        "                            },\n" +
                        "                            \"AcctClass\": {\n" +
                        "                                \"AcctClassCode\": \"301\",\n" +
                        "                                \"AcctClassDesc\": \"CK-Clean-OBC-USD\"\n" +
                        "                            },\n" +
                        "                            \"StmtPeriod\": null,\n" +
                        "                            \"SalaryTransfer\": null\n" +
                        "                        }\n" +
                        "                    }\n" +
                        "                }\n" +
                        "            }\n" +
                        "        ]\n" +
                        "    }\n" +
                        "}";
        
        JSONObject res = new JSONObject(jsonResponse);
        
        
        return res;
    }
}
