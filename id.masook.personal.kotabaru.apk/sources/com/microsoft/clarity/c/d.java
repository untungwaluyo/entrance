package com.microsoft.clarity.c;

import A1.c;
import kotlin.jvm.internal.k;

public final class d extends Exception {

    /* renamed from: a  reason: collision with root package name */
    public final String f14699a;

    /* renamed from: b  reason: collision with root package name */
    public final String f14700b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(String str, String str2, String str3) {
        super(str);
        k.f(str2, "token");
        k.f(str3, "module");
        this.f14699a = str2;
        this.f14700b = str3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Unknown SkPicture token '");
        sb.append(this.f14699a);
        sb.append("' in module '");
        return c.n(sb, this.f14700b, "'.");
    }
}
