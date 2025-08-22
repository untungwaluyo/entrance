package com.microsoft.clarity.b;

import I7.m;
import android.app.Application;
import android.content.Context;
import com.microsoft.clarity.ClarityConfig;
import com.microsoft.clarity.g.B;
import com.microsoft.clarity.g.C0742t;
import com.microsoft.clarity.g.C0746x;
import com.microsoft.clarity.g.D;
import com.microsoft.clarity.g.F;
import com.microsoft.clarity.g.U;
import com.microsoft.clarity.g.V;
import com.microsoft.clarity.g.b0;
import com.microsoft.clarity.g.e0;
import com.microsoft.clarity.i.M;
import com.microsoft.clarity.i.r;
import com.microsoft.clarity.i.t;
import com.microsoft.clarity.k.C0765d;
import com.microsoft.clarity.k.C0766e;
import com.microsoft.clarity.k.C0767f;
import com.microsoft.clarity.k.L;
import com.microsoft.clarity.k.n;
import com.microsoft.clarity.k.x;
import com.microsoft.clarity.m.s;
import com.microsoft.clarity.models.DynamicConfig;
import com.microsoft.clarity.n.b;
import com.microsoft.clarity.n.c;
import com.microsoft.clarity.n.f;
import com.microsoft.clarity.o.e;
import com.microsoft.clarity.o.h;
import java.io.File;
import java.util.HashMap;
import kotlin.jvm.internal.k;

public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static final Object f14686a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static n f14687b;

    /* renamed from: c  reason: collision with root package name */
    public static C0765d f14688c;

    /* renamed from: d  reason: collision with root package name */
    public static b0 f14689d;

    /* renamed from: e  reason: collision with root package name */
    public static e f14690e;

    /* renamed from: f  reason: collision with root package name */
    public static F f14691f;

    /* renamed from: g  reason: collision with root package name */
    public static h f14692g;

    /* renamed from: h  reason: collision with root package name */
    public static c f14693h;

    /* renamed from: i  reason: collision with root package name */
    public static final HashMap f14694i = new HashMap();
    public static U j;

    /* renamed from: k  reason: collision with root package name */
    public static DynamicConfig f14695k;

    /* renamed from: l  reason: collision with root package name */
    public static V f14696l;

    /* renamed from: m  reason: collision with root package name */
    public static com.microsoft.clarity.h.a f14697m;

    public static t a(Context context, ClarityConfig clarityConfig) {
        C0765d dVar;
        Context context2 = context;
        ClarityConfig clarityConfig2 = clarityConfig;
        k.f(context2, "context");
        k.f(clarityConfig2, "config");
        Application application = (Application) context2;
        DynamicConfig a3 = a(context);
        k.c(a3);
        f14689d = b(context2, clarityConfig.getProjectId());
        C0767f a7 = a(application, clarityConfig2);
        k.f(a7, "lifecycleObserver");
        synchronized (f14686a) {
            try {
                if (f14688c == null) {
                    f14688c = new C0765d(a7);
                }
                dVar = f14688c;
                k.c(dVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        x xVar = new x();
        C0766e eVar = new C0766e();
        L l5 = !a3.getDisableWebViewCapture() ? new L(context2, a3) : null;
        e0 e0Var = new e0();
        D d9 = new D(a7);
        b0 b0Var = f14689d;
        k.c(b0Var);
        B b9 = new B(context2, b0Var);
        com.microsoft.clarity.h.a a9 = a(context2, a3);
        C0746x xVar2 = new C0746x(a());
        s sVar = new s(e0Var, d(context));
        b b10 = b((Context) application, 1);
        b0 b0Var2 = f14689d;
        k.c(b0Var2);
        d(application);
        Application application2 = application;
        ClarityConfig clarityConfig3 = clarityConfig;
        s sVar2 = sVar;
        DynamicConfig dynamicConfig = a3;
        C0746x xVar3 = xVar2;
        b bVar = b10;
        D d10 = d9;
        B b11 = b9;
        e0 e0Var2 = e0Var;
        M m4 = new M(application2, clarityConfig3, dynamicConfig, a9, bVar, a((Context) application, a3.getNetworkMaxDailyDataInMB()), b11, b0Var2);
        C0742t tVar = new C0742t(context2, new com.microsoft.clarity.q.e());
        b0 b0Var3 = f14689d;
        k.c(b0Var3);
        C0767f fVar = a7;
        r rVar = new r(application2, clarityConfig3, dynamicConfig, sVar2, a7, xVar, eVar, l5, dVar, b0Var3, d10, e0Var2, xVar3, tVar);
        b0 b0Var4 = f14689d;
        k.c(b0Var4);
        return new t(context, rVar, m4, b0Var4, fVar);
    }

    public static b0 b(Context context, String str) {
        b0 b0Var;
        k.f(context, "context");
        k.f(str, "projectId");
        V a3 = a();
        h c9 = c(context);
        synchronized (f14686a) {
            try {
                if (f14689d == null) {
                    f14689d = new b0(str, a3, c9);
                }
                b0Var = f14689d;
                k.c(b0Var);
            } catch (Throwable th) {
                throw th;
            }
        }
        return b0Var;
    }

    public static h c(Context context) {
        h hVar;
        synchronized (f14686a) {
            try {
                if (f14692g == null) {
                    f14692g = new h(context);
                }
                hVar = f14692g;
                k.c(hVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return hVar;
    }

    public static com.microsoft.clarity.p.c d(Context context) {
        return a(context, m.i0(String.valueOf(File.separatorChar), 62, new String[]{"assets", "typefaces"}));
    }

    public static b b(Context context, int i6) {
        b bVar;
        k.f(context, "context");
        synchronized (f14686a) {
            try {
                HashMap hashMap = f14694i;
                if (!hashMap.containsKey(Integer.valueOf(i6))) {
                    hashMap.put(Integer.valueOf(i6), a(context, i6));
                }
                Object obj = hashMap.get(Integer.valueOf(i6));
                k.c(obj);
                bVar = (b) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    public static com.microsoft.clarity.n.a b(Context context) {
        c cVar;
        k.f(context, "context");
        synchronized (f14686a) {
            try {
                if (f14693h == null) {
                    f14693h = new c(a(context, "metadata"));
                }
                cVar = f14693h;
                k.c(cVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    public static C0767f a(Application application, ClarityConfig clarityConfig) {
        n nVar;
        k.f(application, "app");
        k.f(clarityConfig, "config");
        synchronized (f14686a) {
            try {
                if (f14687b == null) {
                    f14687b = new n(application, clarityConfig);
                }
                nVar = f14687b;
                k.c(nVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return nVar;
    }

    public static DynamicConfig a(Context context) {
        DynamicConfig dynamicConfig;
        k.f(context, "context");
        synchronized (f14686a) {
            try {
                if (f14695k == null && DynamicConfig.Companion.isFetched(context)) {
                    f14695k = new DynamicConfig(context);
                }
                dynamicConfig = f14695k;
            } catch (Throwable th) {
                throw th;
            }
        }
        return dynamicConfig;
    }

    public static com.microsoft.clarity.o.a a(Context context, b0 b0Var, F f9) {
        e eVar;
        k.f(context, "context");
        k.f(b0Var, "telemetryTracker");
        synchronized (f14686a) {
            try {
                if (f14690e == null) {
                    f14690e = new e(context, b0Var, f9);
                }
                eVar = f14690e;
                k.c(eVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    public static F a(Context context, Long l5) {
        F f9;
        k.f(context, "context");
        synchronized (f14686a) {
            try {
                if (f14691f == null) {
                    f14691f = new F(context, l5);
                }
                f9 = f14691f;
                k.c(f9);
            } catch (Throwable th) {
                throw th;
            }
        }
        return f9;
    }

    public static com.microsoft.clarity.p.c a(Context context, String str) {
        k.f(context, "context");
        k.f(str, "directory");
        return new com.microsoft.clarity.p.c(context, str, (String) null);
    }

    public static V a() {
        V v9;
        synchronized (f14686a) {
            try {
                if (f14696l == null) {
                    f14696l = new V();
                }
                v9 = f14696l;
                k.c(v9);
            } catch (Throwable th) {
                throw th;
            }
        }
        return v9;
    }

    public static com.microsoft.clarity.h.a a(Context context, DynamicConfig dynamicConfig) {
        com.microsoft.clarity.h.a aVar;
        k.f(context, "context");
        k.f(dynamicConfig, "dynamicConfig");
        synchronized (f14686a) {
            try {
                if (f14697m == null) {
                    f14697m = new com.microsoft.clarity.h.a(context, dynamicConfig);
                }
                aVar = f14697m;
                k.c(aVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    public static f a(Context context, int i6) {
        if (i6 == 1) {
            com.microsoft.clarity.n.a b9 = b(context);
            com.microsoft.clarity.p.c a3 = a(context, "frames");
            com.microsoft.clarity.p.c a7 = a(context, "events");
            char c9 = File.separatorChar;
            com.microsoft.clarity.p.c a9 = a(context, m.i0(String.valueOf(c9), 62, new String[]{"assets", "images"}));
            com.microsoft.clarity.p.c d9 = d(context);
            String valueOf = String.valueOf(c9);
            return new f(b9, a3, a7, a9, d9, a(context, m.i0(valueOf, 62, new String[]{"assets", "web"})));
        }
        throw new com.microsoft.clarity.c.e(i6);
    }
}
