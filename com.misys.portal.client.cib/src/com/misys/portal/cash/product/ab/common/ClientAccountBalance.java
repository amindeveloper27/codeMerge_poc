package com.misys.portal.cash.product.ab.common;

import com.misys.portal.common.tracer.GTPException;

public class ClientAccountBalance extends AccountBalance {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	//if no balance id from the message, delete/insert, otherwise update. 
	public void saveIntoDB() throws GTPException {
		if (this.getBalance_id().isNull()) {
			this.getBalance_id().setValue(generateId());
			super.saveIntoDB();
		} else {
			super.update();
		}

	}

}
