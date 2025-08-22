package com.microsoft.clarity.a;

import I4.C0094h;
import V7.a;
import a8.C0271a;
import android.app.Activity;
import android.app.Application;
import android.os.Build;
import com.microsoft.clarity.ClarityConfig;
import com.microsoft.clarity.SessionStartedCallback;
import com.microsoft.clarity.g.b0;
import com.microsoft.clarity.i.p;
import com.microsoft.clarity.i.t;
import com.microsoft.clarity.k.C0767f;
import com.microsoft.clarity.k.C0768g;
import com.microsoft.clarity.k.n;
import com.microsoft.clarity.models.LogLevel;
import com.microsoft.clarity.models.PageMetadata;
import com.microsoft.clarity.models.telemetry.ErrorType;
import com.microsoft.clarity.q.g;
import com.microsoft.clarity.q.l;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.k;

public final class G {

    /* renamed from: a  reason: collision with root package name */
    public static t f14627a;

    /* renamed from: b  reason: collision with root package name */
    public static boolean f14628b;

    /* renamed from: c  reason: collision with root package name */
    public static ClarityConfig f14629c;

    /* renamed from: d  reason: collision with root package name */
    public static final ArrayList f14630d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    public static final ArrayList f14631e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    public static String f14632f;

    /* renamed from: g  reason: collision with root package name */
    public static String f14633g;

    /* renamed from: h  reason: collision with root package name */
    public static final LinkedHashMap f14634h = new LinkedHashMap();

    /* renamed from: i  reason: collision with root package name */
    public static final ArrayList f14635i = new ArrayList();
    public static String j;

    /* renamed from: k  reason: collision with root package name */
    public static SessionStartedCallback f14636k;

    /* renamed from: l  reason: collision with root package name */
    public static boolean f14637l;

    /* renamed from: m  reason: collision with root package name */
    public static SessionStartedCallback f14638m;

    /* renamed from: n  reason: collision with root package name */
    public static boolean f14639n;

    /* renamed from: o  reason: collision with root package name */
    public static final Object f14640o = new Object();

    public static boolean a(String str) {
        k.f(str, "customUserId");
        LogLevel logLevel = l.f15423a;
        l.d("Setting custom user id to " + str + '.');
        if (d8.l.N(str)) {
            l.c("Custom user id cannot be blank.");
            return false;
        } else if (str.length() <= 255) {
            return g.a((a) new w(str), (V7.l) x.f14683a, (p) null, 26);
        } else {
            l.c("Custom user id length cannot exceed 255 characters.");
            return false;
        }
    }

    public static final boolean a() {
        C0271a aVar = new C0271a(29, 35, 1);
        int i6 = Build.VERSION.SDK_INT;
        if (29 > i6 || i6 > aVar.f6749b) {
            return false;
        }
        return true;
    }

    public static void a(Application application, ClarityConfig clarityConfig, Activity activity) {
        f14629c = clarityConfig;
        C0767f a3 = com.microsoft.clarity.b.a.a(application, clarityConfig);
        if (activity != null) {
            n nVar = (n) a3;
            nVar.getClass();
            nVar.f15116c.put(Integer.valueOf(activity.hashCode()), C0768g.ON_RESUME);
            nVar.f15117d = new WeakReference(activity);
        }
        new Thread(new C0094h(application, clarityConfig, a3, 7)).start();
    }

    public static final void a(Application application, ClarityConfig clarityConfig, C0767f fVar) {
        k.f(application, "$context");
        k.f(clarityConfig, "$config");
        k.f(fVar, "$lifecycleObserver");
        g.a((a) new C0722i(application, clarityConfig, fVar), (V7.l) C0723j.f14668a, (a) null, 10);
    }

    public static final void a(Exception exc, ErrorType errorType) {
        t tVar = f14627a;
        if (tVar != null) {
            k.f(exc, "exception");
            k.f(errorType, "errorType");
            tVar.f15044c.a(exc, errorType, tVar.f15043b.a());
            return;
        }
        b0 b0Var = com.microsoft.clarity.b.a.f14689d;
        if (b0Var != null) {
            b0Var.a(exc, errorType, (PageMetadata) null);
        }
        if (b0Var == null) {
            l.c(exc.toString());
        }
    }
}
