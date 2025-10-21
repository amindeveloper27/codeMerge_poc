package com.misys.portal.client.common.services;

/*
 * Copyright 2001-2004 The Apache Software Foundation.
 *
 * Licensed under the Apache License, Version 2.0 (the "License")
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import javax.servlet.http.HttpSession;

import org.apache.turbine.om.security.User;
import org.apache.turbine.services.InitializationException;

import com.misys.portal.services.session.UniqueSessionService;

/**
 * this is added because the login process to compare the concurrent session is
 * not performance good when try to get a user's session in all sessions
 */
public class CIBUniqueSessionService extends UniqueSessionService {

	// maintain another map.
	// user id -> Map < Session id, http Session> 
	private ConcurrentHashMap<String, ConcurrentHashMap<String, HttpSession>> activeSessionsMap;

	/**
	 * Adds a session to the current list. This method should only be called by the
	 * listener.
	 * 
	 * @param session Session to add
	 */
	public void addSession(final HttpSession session) {
		super.addSession(session);
		final User user = super.getUserFromSession(session);
		if (user != null) {
			ConcurrentHashMap<String, HttpSession> sessions = activeSessionsMap.get(String.valueOf(user.getId()));
			if (sessions == null) {
				sessions = new ConcurrentHashMap<String, HttpSession>();
			}
			sessions.put(session.getId(), session);
			 activeSessionsMap.put(String.valueOf(user.getId()), sessions);
		}
	}

	/**
	 * override the core logic.
	 * 
	 * @param user the user
	 * @return Collection of HtttSession objects
	 */
	public Collection getSessionsForUser(final User user) {

		//have to return a copy, otherwise, cannot operator from iterator. 
		final Collection sessions = new ArrayList();
		sessions.addAll(activeSessionsMap.get(String.valueOf(user.getId())).values());
		
		return sessions; 

		/**
		 * final Collection sessions = new ArrayList();
		 * 
		 * if (activeSessionsMap.containsKey(String.valueOf(user.getId()))) {
		 * sessions.add(activeSessionsMap.get(String.valueOf(user.getId()))); }
		 * 
		 * 
		 * return sessions;
		 **/
	}

	/**
	 * Initializes the service
	 */
	@Override
	public void init() {

		activeSessionsMap = new ConcurrentHashMap<String, ConcurrentHashMap<String, HttpSession>>();
		try {
			super.init();
		} catch (InitializationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	/**
	 * Removes a session from the current list. This method should only be called by
	 * the listener.
	 * 
	 * @param session Session to remove
	 */
	public void removeSession(final HttpSession session) {

		final User user = super.getUserFromSession(session);
		// no synch from core code as well.
		ConcurrentHashMap<String, HttpSession> sessions = this.activeSessionsMap.get(String.valueOf(user.getId()));
		if (sessions != null) {
			sessions.remove(session.getId());
		}
		if (!sessions.isEmpty()) {
			this.activeSessionsMap.put(String.valueOf(user.getId()), sessions);
		} else {
			this.activeSessionsMap.remove(String.valueOf(user.getId()));
		}

		super.removeSession(session);
	}

	/**
	 * Returns to uninitialized state.
	 */
	@Override
	public void shutdown() {
		activeSessionsMap = null;

		super.shutdown();
	}

}