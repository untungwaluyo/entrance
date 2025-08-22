package io.sentry;

import java.net.URI;
import k4.u0;

/* renamed from: io.sentry.x  reason: case insensitive filesystem */
public final class C1265x {

    /* renamed from: a  reason: collision with root package name */
    public final String f19530a;

    /* renamed from: b  reason: collision with root package name */
    public final String f19531b;

    /* renamed from: c  reason: collision with root package name */
    public final URI f19532c;

    public C1265x(String str) {
        String str2;
        try {
            u0.y(str, "The DSN is required.");
            URI normalize = new URI(str).normalize();
            String scheme = normalize.getScheme();
            if (!"http".equalsIgnoreCase(scheme)) {
                if (!"https".equalsIgnoreCase(scheme)) {
                    throw new IllegalArgumentException("Invalid DSN scheme: " + scheme);
                }
            }
            String userInfo = normalize.getUserInfo();
            if (userInfo != null) {
                if (!userInfo.isEmpty()) {
                    String[] split = userInfo.split(":", -1);
                    String str3 = split[0];
                    this.f19531b = str3;
                    if (str3 == null || str3.isEmpty()) {
                        throw new IllegalArgumentException("Invalid DSN: No public key provided.");
                    }
                    if (split.length > 1) {
                        str2 = split[1];
                    } else {
                        str2 = null;
                    }
                    this.f19530a = str2;
                    String path = normalize.getPath();
                    path = path.endsWith("/") ? path.substring(0, path.length() - 1) : path;
                    int lastIndexOf = path.lastIndexOf("/") + 1;
                    String substring = path.substring(0, lastIndexOf);
                    substring = !substring.endsWith("/") ? substring.concat("/") : substring;
                    String substring2 = path.substring(lastIndexOf);
                    if (!substring2.isEmpty()) {
                        String host = normalize.getHost();
                        int port = normalize.getPort();
                        this.f19532c = new URI(scheme, (String) null, host, port, substring + "api/" + substring2, (String) null, (String) null);
                        return;
                    }
                    throw new IllegalArgumentException("Invalid DSN: A Project Id is required.");
                }
            }
            throw new IllegalArgumentException("Invalid DSN: No public key provided.");
        } catch (Throwable th) {
            throw new IllegalArgumentException(th);
        }
    }
}
