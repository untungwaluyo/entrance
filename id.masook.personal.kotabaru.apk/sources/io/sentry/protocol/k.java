package io.sentry.protocol;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

public final class k implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public String f19194a;

    /* renamed from: b  reason: collision with root package name */
    public String f19195b;

    /* renamed from: c  reason: collision with root package name */
    public String f19196c;

    /* renamed from: d  reason: collision with root package name */
    public Boolean f19197d;

    /* renamed from: e  reason: collision with root package name */
    public ConcurrentHashMap f19198e;

    /* renamed from: f  reason: collision with root package name */
    public ConcurrentHashMap f19199f;

    /* renamed from: g  reason: collision with root package name */
    public Boolean f19200g;

    /* renamed from: h  reason: collision with root package name */
    public Integer f19201h;

    /* renamed from: i  reason: collision with root package name */
    public Integer f19202i;
    public Boolean j;

    /* renamed from: k  reason: collision with root package name */
    public HashMap f19203k;

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        if (this.f19194a != null) {
            nVar.p("type");
            nVar.H(this.f19194a);
        }
        if (this.f19195b != null) {
            nVar.p("description");
            nVar.H(this.f19195b);
        }
        if (this.f19196c != null) {
            nVar.p("help_link");
            nVar.H(this.f19196c);
        }
        if (this.f19197d != null) {
            nVar.p("handled");
            nVar.F(this.f19197d);
        }
        if (this.f19198e != null) {
            nVar.p("meta");
            nVar.E(iLogger, this.f19198e);
        }
        if (this.f19199f != null) {
            nVar.p("data");
            nVar.E(iLogger, this.f19199f);
        }
        if (this.f19200g != null) {
            nVar.p("synthetic");
            nVar.F(this.f19200g);
        }
        if (this.f19201h != null) {
            nVar.p("exception_id");
            nVar.E(iLogger, this.f19201h);
        }
        if (this.f19202i != null) {
            nVar.p("parent_id");
            nVar.E(iLogger, this.f19202i);
        }
        if (this.j != null) {
            nVar.p("is_exception_group");
            nVar.F(this.j);
        }
        HashMap hashMap = this.f19203k;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                h.x(this.f19203k, str, nVar, str, iLogger);
            }
        }
        nVar.f();
    }
}
