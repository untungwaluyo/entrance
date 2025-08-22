package com.microsoft.clarity.c;

import kotlin.jvm.internal.k;

public final class b extends Exception {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(String str) {
        super(str);
        k.f(str, "message");
    }
}
