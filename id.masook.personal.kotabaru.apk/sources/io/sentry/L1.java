package io.sentry;

import V2.n;
import android.support.v4.media.session.h;
import java.util.HashMap;
import java.util.concurrent.Callable;
import k4.u0;

public final class L1 implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f18109a;

    /* renamed from: b  reason: collision with root package name */
    public final Integer f18110b;

    /* renamed from: c  reason: collision with root package name */
    public final String f18111c;

    /* renamed from: d  reason: collision with root package name */
    public final String f18112d;

    /* renamed from: e  reason: collision with root package name */
    public final R1 f18113e;

    /* renamed from: f  reason: collision with root package name */
    public final int f18114f;

    /* renamed from: g  reason: collision with root package name */
    public final Callable f18115g;

    /* renamed from: h  reason: collision with root package name */
    public final String f18116h;

    /* renamed from: i  reason: collision with root package name */
    public HashMap f18117i;

    public L1(R1 r12, int i6, String str, String str2, String str3, String str4, Integer num) {
        this.f18113e = r12;
        this.f18109a = str;
        this.f18114f = i6;
        this.f18111c = str2;
        this.f18115g = null;
        this.f18116h = str3;
        this.f18112d = str4;
        this.f18110b = num;
    }

    public final int a() {
        Callable callable = this.f18115g;
        if (callable == null) {
            return this.f18114f;
        }
        try {
            return ((Integer) callable.call()).intValue();
        } catch (Throwable unused) {
            return -1;
        }
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        String str = this.f18109a;
        if (str != null) {
            nVar.p("content_type");
            nVar.H(str);
        }
        String str2 = this.f18111c;
        if (str2 != null) {
            nVar.p("filename");
            nVar.H(str2);
        }
        nVar.p("type");
        nVar.E(iLogger, this.f18113e);
        String str3 = this.f18116h;
        if (str3 != null) {
            nVar.p("attachment_type");
            nVar.H(str3);
        }
        String str4 = this.f18112d;
        if (str4 != null) {
            nVar.p("platform");
            nVar.H(str4);
        }
        Integer num = this.f18110b;
        if (num != null) {
            nVar.p("item_count");
            nVar.G(num);
        }
        nVar.p("length");
        nVar.D((long) a());
        HashMap hashMap = this.f18117i;
        if (hashMap != null) {
            for (String str5 : hashMap.keySet()) {
                h.x(this.f18117i, str5, nVar, str5, iLogger);
            }
        }
        nVar.f();
    }

    public L1(R1 r12, Callable callable, String str, String str2, String str3) {
        this(r12, callable, str, str2, str3, (String) null, (Integer) null);
    }

    public L1(R1 r12, Callable callable, String str, String str2, String str3, String str4, Integer num) {
        u0.y(r12, "type is required");
        this.f18113e = r12;
        this.f18109a = str;
        this.f18114f = -1;
        this.f18111c = str2;
        this.f18115g = callable;
        this.f18116h = str3;
        this.f18112d = str4;
        this.f18110b = num;
    }
}
