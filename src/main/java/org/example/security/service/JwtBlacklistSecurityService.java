package org.example.security.service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Profile("dev-rest")
@Service
public class JwtBlacklistSecurityService {

	private final Set<String> blacklist = ConcurrentHashMap.newKeySet();

	public void blacklistToken(String token) {
		blacklist.add(token);
	}

	public boolean isBlacklisted(String token) {
		return blacklist.contains(token);
	}
}
