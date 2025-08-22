package org.joda.time.tz;

import java.security.PrivilegedAction;

public final class h implements PrivilegedAction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f21637a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ i f21638b;

    public h(i iVar, String str) {
        this.f21638b = iVar;
        this.f21637a = str;
    }

    public final Object run() {
        ClassLoader classLoader = this.f21638b.f21641c;
        String str = this.f21637a;
        if (classLoader != null) {
            return classLoader.getResourceAsStream(str);
        }
        return ClassLoader.getSystemResourceAsStream(str);
    }
}
