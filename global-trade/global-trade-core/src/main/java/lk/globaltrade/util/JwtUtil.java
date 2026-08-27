package lk.globaltrade.util;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;

import java.util.Date;
import java.util.List;

public class JwtUtil {

    private static final String SECRET =
            "GlobalTrade-Supply-Chain-JWT-Secret-Key-2026";

    private static final Algorithm ALGORITHM =
            Algorithm.HMAC256(SECRET);

    private static final long EXPIRATION_TIME =
            15 * 60 * 1000; // 15 minutes

    public static String generateToken(String email, String role) {

        Date now = new Date();

        Date expiration =
                new Date(
                        now.getTime() + EXPIRATION_TIME
                );

        return JWT.create()
                .withSubject(email)
                .withClaim("roles", List.of(role))
                .withIssuedAt(now)
                .withExpiresAt(expiration)
                .sign(ALGORITHM);

    }

    public static boolean isValid(String token) {

        try {

            JWT.require(ALGORITHM)
                    .build()
                    .verify(token);

            return true;

        } catch (Exception e) {

            return false;
        }
    }

    public static DecodedJWT parseToken(String token) {

        return JWT.require(ALGORITHM)
                .build()
                .verify(token);
    }


}
