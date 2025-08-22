package com.facetec.sdk;

import java.io.IOException;

public enum oh {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic");
    

    /* renamed from: f  reason: collision with root package name */
    private final String f12238f;

    private oh(String str) {
        this.f12238f = str;
    }

    public static oh a(String str) {
        oh ohVar = HTTP_1_0;
        if (str.equals(ohVar.f12238f)) {
            return ohVar;
        }
        oh ohVar2 = HTTP_1_1;
        if (str.equals(ohVar2.f12238f)) {
            return ohVar2;
        }
        oh ohVar3 = H2_PRIOR_KNOWLEDGE;
        if (str.equals(ohVar3.f12238f)) {
            return ohVar3;
        }
        oh ohVar4 = HTTP_2;
        if (str.equals(ohVar4.f12238f)) {
            return ohVar4;
        }
        if (str.equals(SPDY_3.f12238f)) {
            return SPDY_3;
        }
        if (str.equals(QUIC.f12238f)) {
            return QUIC;
        }
        throw new IOException("Unexpected protocol: ".concat(str));
    }

    public final String toString() {
        return this.f12238f;
    }
}
