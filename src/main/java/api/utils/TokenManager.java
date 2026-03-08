package api.utils;

import java.time.Instant;

public class TokenManager {
    private static String token;
    private static Instant expiry;
    private static final AuthService authService = new AuthService();

    public synchronized static String getToken() {
        if (token == null || isExpired()) {
            refreshToken();
        }
        return token;
    }

    private static boolean isExpired() {
        return expiry == null || Instant.now().isAfter(expiry);
    }

    private static void refreshToken() {
        TokenResponse resp = authService.fetchToken();
        if (resp == null || resp.getAccess_token() == null) {
            throw new RuntimeException("Failed to fetch token from auth server");
        }
        token = resp.getAccess_token();
        int expiresIn = resp.getExpires_in() != null ? resp.getExpires_in() : 300; // fallback 5min
        // postavi buffer od 30s da izbegnemo race condition
        expiry = Instant.now().plusSeconds(Math.max(30, expiresIn - 30));
    }

    // Opcionalno: forsirano osvežavanje (npr. u BeforeSuite)
    public synchronized static void forceRefresh() {
        refreshToken();
    }
}
