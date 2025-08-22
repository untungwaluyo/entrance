package com.microsoft.clarity.c;

import kotlin.jvm.internal.k;

public final class a extends Exception {

    /* renamed from: a  reason: collision with root package name */
    public final String f14698a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(String str) {
        super(str);
        k.f(str, "message");
        this.f14698a = str;
    }

    public final String getMessage() {
        return this.f14698a;
    }
}
