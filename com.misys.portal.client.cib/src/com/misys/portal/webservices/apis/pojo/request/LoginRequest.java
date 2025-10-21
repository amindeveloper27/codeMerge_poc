package com.misys.portal.webservices.apis.pojo.request;

public class LoginRequest extends BaseRequest
{

	private Login requestData;

		private VascoData vascoData;

	public Login getRequestData() {
		return requestData;
	}

	public void setRequestData(Login requestData) {
		this.requestData = requestData;
	}
		public VascoData getVascoData() {
		return vascoData;
	}

	public void setVascoData(VascoData vascoData) {
		this.vascoData = vascoData;
	}
}
