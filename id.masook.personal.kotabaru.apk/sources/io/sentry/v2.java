package io.sentry;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.util.a;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import k4.u0;

public final class v2 implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public final Date f19477a;

    /* renamed from: b  reason: collision with root package name */
    public Date f19478b;

    /* renamed from: c  reason: collision with root package name */
    public final AtomicInteger f19479c;

    /* renamed from: d  reason: collision with root package name */
    public final String f19480d;

    /* renamed from: e  reason: collision with root package name */
    public final String f19481e;

    /* renamed from: f  reason: collision with root package name */
    public Boolean f19482f;

    /* renamed from: g  reason: collision with root package name */
    public u2 f19483g;

    /* renamed from: h  reason: collision with root package name */
    public Long f19484h;

    /* renamed from: i  reason: collision with root package name */
    public Double f19485i;
    public final String j;

    /* renamed from: k  reason: collision with root package name */
    public String f19486k;

    /* renamed from: l  reason: collision with root package name */
    public final String f19487l;

    /* renamed from: m  reason: collision with root package name */
    public final String f19488m;

    /* renamed from: n  reason: collision with root package name */
    public String f19489n;

    /* renamed from: o  reason: collision with root package name */
    public final a f19490o = new ReentrantLock();

    /* renamed from: p  reason: collision with root package name */
    public ConcurrentHashMap f19491p;

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    public v2(u2 u2Var, Date date, Date date2, int i6, String str, String str2, Boolean bool, Long l5, Double d9, String str3, String str4, String str5, String str6, String str7) {
        this.f19483g = u2Var;
        this.f19477a = date;
        this.f19478b = date2;
        this.f19479c = new AtomicInteger(i6);
        this.f19480d = str;
        this.f19481e = str2;
        this.f19482f = bool;
        this.f19484h = l5;
        this.f19485i = d9;
        this.j = str3;
        this.f19486k = str4;
        this.f19487l = str5;
        this.f19488m = str6;
        this.f19489n = str7;
    }

    /* renamed from: a */
    public final v2 clone() {
        return new v2(this.f19483g, this.f19477a, this.f19478b, this.f19479c.get(), this.f19480d, this.f19481e, this.f19482f, this.f19484h, this.f19485i, this.j, this.f19486k, this.f19487l, this.f19488m, this.f19489n);
    }

    public final void b(Date date) {
        C1245q a3 = this.f19490o.a();
        try {
            this.f19482f = null;
            if (this.f19483g == u2.Ok) {
                this.f19483g = u2.Exited;
            }
            if (date != null) {
                this.f19478b = date;
            } else {
                this.f19478b = u0.f();
            }
            Date date2 = this.f19478b;
            if (date2 != null) {
                this.f19485i = Double.valueOf(((double) Math.abs(date2.getTime() - this.f19477a.getTime())) / 1000.0d);
                long time = this.f19478b.getTime();
                if (time < 0) {
                    time = Math.abs(time);
                }
                this.f19484h = Long.valueOf(time);
            }
            a3.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final boolean c(u2 u2Var, String str, boolean z9, String str2) {
        boolean z10;
        C1245q a3 = this.f19490o.a();
        boolean z11 = true;
        if (u2Var != null) {
            try {
                this.f19483g = u2Var;
                z10 = true;
            } catch (Throwable th) {
                th.addSuppressed(th);
            }
        } else {
            z10 = false;
        }
        if (str != null) {
            this.f19486k = str;
            z10 = true;
        }
        if (z9) {
            this.f19479c.addAndGet(1);
            z10 = true;
        }
        if (str2 != null) {
            this.f19489n = str2;
        } else {
            z11 = z10;
        }
        if (z11) {
            this.f19482f = null;
            Date f9 = u0.f();
            this.f19478b = f9;
            if (f9 != null) {
                long time = f9.getTime();
                if (time < 0) {
                    time = Math.abs(time);
                }
                this.f19484h = Long.valueOf(time);
            }
        }
        a3.close();
        return z11;
        throw th;
    }

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        String str = this.f19481e;
        if (str != null) {
            nVar.p("sid");
            nVar.H(str);
        }
        String str2 = this.f19480d;
        if (str2 != null) {
            nVar.p("did");
            nVar.H(str2);
        }
        if (this.f19482f != null) {
            nVar.p("init");
            nVar.F(this.f19482f);
        }
        nVar.p("started");
        nVar.E(iLogger, this.f19477a);
        nVar.p("status");
        nVar.E(iLogger, this.f19483g.name().toLowerCase(Locale.ROOT));
        if (this.f19484h != null) {
            nVar.p("seq");
            nVar.G(this.f19484h);
        }
        nVar.p("errors");
        nVar.D((long) this.f19479c.intValue());
        if (this.f19485i != null) {
            nVar.p("duration");
            nVar.G(this.f19485i);
        }
        if (this.f19478b != null) {
            nVar.p("timestamp");
            nVar.E(iLogger, this.f19478b);
        }
        if (this.f19489n != null) {
            nVar.p("abnormal_mechanism");
            nVar.E(iLogger, this.f19489n);
        }
        nVar.p("attrs");
        nVar.a();
        nVar.p("release");
        nVar.E(iLogger, this.f19488m);
        String str3 = this.f19487l;
        if (str3 != null) {
            nVar.p("environment");
            nVar.E(iLogger, str3);
        }
        String str4 = this.j;
        if (str4 != null) {
            nVar.p("ip_address");
            nVar.E(iLogger, str4);
        }
        if (this.f19486k != null) {
            nVar.p("user_agent");
            nVar.E(iLogger, this.f19486k);
        }
        nVar.f();
        ConcurrentHashMap concurrentHashMap = this.f19491p;
        if (concurrentHashMap != null) {
            for (String str5 : concurrentHashMap.keySet()) {
                h.y(this.f19491p, str5, nVar, str5, iLogger);
            }
        }
        nVar.f();
    }
}
