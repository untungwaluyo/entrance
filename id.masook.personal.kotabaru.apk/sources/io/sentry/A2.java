package io.sentry;

import V2.n;
import com.facebook.stetho.server.http.HttpStatus;
import java.util.Locale;

public enum A2 implements C1269y0 {
    OK(0, 399),
    CANCELLED(499),
    INTERNAL_ERROR(HttpStatus.HTTP_INTERNAL_SERVER_ERROR),
    UNKNOWN(HttpStatus.HTTP_INTERNAL_SERVER_ERROR),
    UNKNOWN_ERROR(HttpStatus.HTTP_INTERNAL_SERVER_ERROR),
    INVALID_ARGUMENT(400),
    DEADLINE_EXCEEDED(504),
    NOT_FOUND(HttpStatus.HTTP_NOT_FOUND),
    ALREADY_EXISTS(409),
    PERMISSION_DENIED(403),
    RESOURCE_EXHAUSTED(429),
    FAILED_PRECONDITION(400),
    ABORTED(409),
    OUT_OF_RANGE(400),
    UNIMPLEMENTED(HttpStatus.HTTP_NOT_IMPLEMENTED),
    UNAVAILABLE(503),
    DATA_LOSS(HttpStatus.HTTP_INTERNAL_SERVER_ERROR),
    UNAUTHENTICATED(401);
    
    private final int maxHttpStatusCode;
    private final int minHttpStatusCode;

    private A2(int i6) {
        this.minHttpStatusCode = i6;
        this.maxHttpStatusCode = i6;
    }

    public static A2 fromApiNameSafely(String str) {
        if (str == null) {
            return null;
        }
        try {
            return valueOf(str.toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static A2 fromHttpStatusCode(int i6) {
        for (A2 a22 : values()) {
            if (a22.matches(i6)) {
                return a22;
            }
        }
        return null;
    }

    private boolean matches(int i6) {
        if (i6 < this.minHttpStatusCode || i6 > this.maxHttpStatusCode) {
            return false;
        }
        return true;
    }

    public String apiName() {
        return name().toLowerCase(Locale.ROOT);
    }

    public void serialize(V0 v0, ILogger iLogger) {
        ((n) v0).H(apiName());
    }

    public static A2 fromHttpStatusCode(Integer num, A2 a22) {
        A2 fromHttpStatusCode = num != null ? fromHttpStatusCode(num.intValue()) : a22;
        return fromHttpStatusCode != null ? fromHttpStatusCode : a22;
    }

    private A2(int i6, int i9) {
        this.minHttpStatusCode = i6;
        this.maxHttpStatusCode = i9;
    }
}
