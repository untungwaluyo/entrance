package io.sentry;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.protocol.t;
import java.util.concurrent.ConcurrentHashMap;

public final class C2 implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public final t f18021a;

    /* renamed from: b  reason: collision with root package name */
    public final String f18022b;

    /* renamed from: c  reason: collision with root package name */
    public final String f18023c;

    /* renamed from: d  reason: collision with root package name */
    public final String f18024d;

    /* renamed from: e  reason: collision with root package name */
    public final String f18025e;

    /* renamed from: f  reason: collision with root package name */
    public final String f18026f;

    /* renamed from: g  reason: collision with root package name */
    public final String f18027g;

    /* renamed from: h  reason: collision with root package name */
    public final String f18028h;

    /* renamed from: i  reason: collision with root package name */
    public final String f18029i;
    public final t j;

    /* renamed from: k  reason: collision with root package name */
    public ConcurrentHashMap f18030k;

    public C2(t tVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, t tVar2, String str8) {
        this.f18021a = tVar;
        this.f18022b = str;
        this.f18023c = str2;
        this.f18024d = str3;
        this.f18025e = str4;
        this.f18026f = str5;
        this.f18027g = str6;
        this.f18029i = str7;
        this.j = tVar2;
        this.f18028h = str8;
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        nVar.p("trace_id");
        nVar.E(iLogger, this.f18021a);
        nVar.p("public_key");
        nVar.H(this.f18022b);
        String str = this.f18023c;
        if (str != null) {
            nVar.p("release");
            nVar.H(str);
        }
        String str2 = this.f18024d;
        if (str2 != null) {
            nVar.p("environment");
            nVar.H(str2);
        }
        String str3 = this.f18025e;
        if (str3 != null) {
            nVar.p("user_id");
            nVar.H(str3);
        }
        String str4 = this.f18026f;
        if (str4 != null) {
            nVar.p("transaction");
            nVar.H(str4);
        }
        String str5 = this.f18027g;
        if (str5 != null) {
            nVar.p("sample_rate");
            nVar.H(str5);
        }
        String str6 = this.f18028h;
        if (str6 != null) {
            nVar.p("sample_rand");
            nVar.H(str6);
        }
        String str7 = this.f18029i;
        if (str7 != null) {
            nVar.p("sampled");
            nVar.H(str7);
        }
        t tVar = this.j;
        if (tVar != null) {
            nVar.p("replay_id");
            nVar.E(iLogger, tVar);
        }
        ConcurrentHashMap concurrentHashMap = this.f18030k;
        if (concurrentHashMap != null) {
            for (String str8 : concurrentHashMap.keySet()) {
                h.y(this.f18030k, str8, nVar, str8, iLogger);
            }
        }
        nVar.f();
    }
}
