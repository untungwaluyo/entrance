package io.sentry.transport;

import java.net.Authenticator;
import java.net.PasswordAuthentication;
import k4.u0;

public final class k extends Authenticator {

    /* renamed from: a  reason: collision with root package name */
    public final String f19437a;

    /* renamed from: b  reason: collision with root package name */
    public final String f19438b;

    public k(String str, String str2) {
        u0.y(str, "user is required");
        this.f19437a = str;
        u0.y(str2, "password is required");
        this.f19438b = str2;
    }

    public final PasswordAuthentication getPasswordAuthentication() {
        if (getRequestorType() != Authenticator.RequestorType.PROXY) {
            return null;
        }
        return new PasswordAuthentication(this.f19437a, this.f19438b.toCharArray());
    }
}
