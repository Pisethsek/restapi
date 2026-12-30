package com.sethdevkh.api.users;

import java.time.Instant;

public record AuthToken(String accessToken, String refreshToken) {}
