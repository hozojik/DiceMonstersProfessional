package util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

public final class TradeSecurityUtil {
	public static final String TOKEN_PARAMETER = "tradeCsrfToken";
	public static final String TOKEN_ATTRIBUTE = "tradeCsrfToken";
	private static final String TOKEN_SESSION_KEY = "tradeCsrfToken";
	private static final int TOKEN_BYTE_LENGTH = 32;
	private static final SecureRandom SECURE_RANDOM = new SecureRandom();

	private TradeSecurityUtil() {
	}

	public static void exposeToken(HttpServletRequest request, HttpSession session) {
		String token = (String) session.getAttribute(TOKEN_SESSION_KEY);
		if (token == null) {
			byte[] randomBytes = new byte[TOKEN_BYTE_LENGTH];
			SECURE_RANDOM.nextBytes(randomBytes);
			token = Base64.getUrlEncoder().withoutPadding().encodeToString(randomBytes);
			session.setAttribute(TOKEN_SESSION_KEY, token);
		}
		request.setAttribute(TOKEN_ATTRIBUTE, token);
	}

	public static boolean isValidToken(HttpServletRequest request, HttpSession session) {
		String sessionToken = (String) session.getAttribute(TOKEN_SESSION_KEY);
		String requestToken = request.getParameter(TOKEN_PARAMETER);
		if (sessionToken == null || requestToken == null) {
			return false;
		}
		return MessageDigest.isEqual(sessionToken.getBytes(StandardCharsets.UTF_8),
				requestToken.getBytes(StandardCharsets.UTF_8));
	}
}