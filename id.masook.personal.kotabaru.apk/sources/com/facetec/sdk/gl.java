package com.facetec.sdk;

import com.facetec.sdk.fs;
import java.sql.Timestamp;
import java.util.Date;

public final class gl {

    /* renamed from: a  reason: collision with root package name */
    public static final fs.a<? extends Date> f11705a;

    /* renamed from: b  reason: collision with root package name */
    public static final ex f11706b;

    /* renamed from: c  reason: collision with root package name */
    public static final fs.a<? extends Date> f11707c;

    /* renamed from: d  reason: collision with root package name */
    public static final boolean f11708d;

    /* renamed from: e  reason: collision with root package name */
    public static final ex f11709e;

    /* renamed from: g  reason: collision with root package name */
    public static final ex f11710g;

    static {
        boolean z9;
        try {
            Class.forName("java.sql.Date");
            z9 = true;
        } catch (ClassNotFoundException unused) {
            z9 = false;
        }
        f11708d = z9;
        if (z9) {
            f11707c = new fs.a<java.sql.Date>(java.sql.Date.class) {
                public final /* synthetic */ Date a(Date date) {
                    return new java.sql.Date(date.getTime());
                }
            };
            f11705a = new fs.a<Timestamp>(Timestamp.class) {
                public final /* synthetic */ Date a(Date date) {
                    return new Timestamp(date.getTime());
                }
            };
            f11706b = gg.f11678a;
            f11709e = gh.f11682c;
            f11710g = gk.f11701c;
            return;
        }
        f11707c = null;
        f11705a = null;
        f11706b = null;
        f11709e = null;
        f11710g = null;
    }
}
