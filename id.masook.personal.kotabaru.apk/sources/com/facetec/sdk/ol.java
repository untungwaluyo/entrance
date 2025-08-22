package com.facetec.sdk;

import java.net.InetSocketAddress;
import java.net.Proxy;

public final class ol {

    /* renamed from: c  reason: collision with root package name */
    public static int f12276c;

    /* renamed from: d  reason: collision with root package name */
    public static int f12277d;

    /* renamed from: a  reason: collision with root package name */
    private nm f12278a;

    /* renamed from: b  reason: collision with root package name */
    private Proxy f12279b;

    /* renamed from: e  reason: collision with root package name */
    private InetSocketAddress f12280e;

    public ol(nm nmVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        if (nmVar == null) {
            throw new NullPointerException("address == null");
        } else if (proxy == null) {
            throw new NullPointerException("proxy == null");
        } else if (inetSocketAddress != null) {
            this.f12278a = nmVar;
            this.f12279b = proxy;
            this.f12280e = inetSocketAddress;
        } else {
            throw new NullPointerException("inetSocketAddress == null");
        }
    }

    public static int a() {
        int i6 = f12277d;
        int i9 = i6 % 8380157;
        f12277d = i6 + 1;
        if (i9 != 0) {
            return f12276c;
        }
        int freeMemory = (int) Runtime.getRuntime().freeMemory();
        f12276c = freeMemory;
        return freeMemory;
    }

    public final boolean b() {
        if (this.f12278a.f11997e == null || this.f12279b.type() != Proxy.Type.HTTP) {
            return false;
        }
        return true;
    }

    public final Proxy c() {
        return this.f12279b;
    }

    public final InetSocketAddress d() {
        return this.f12280e;
    }

    public final nm e() {
        return this.f12278a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ol)) {
            return false;
        }
        ol olVar = (ol) obj;
        if (!olVar.f12278a.equals(this.f12278a) || !olVar.f12279b.equals(this.f12279b) || !olVar.f12280e.equals(this.f12280e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode = this.f12279b.hashCode();
        return this.f12280e.hashCode() + ((hashCode + ((this.f12278a.hashCode() + 527) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Route{");
        sb.append(this.f12280e);
        sb.append("}");
        return sb.toString();
    }
}
