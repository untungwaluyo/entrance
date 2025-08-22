package com.microsoft.clarity.a;

import H7.r;
import V7.a;
import android.app.Activity;
import android.content.Context;
import com.microsoft.clarity.ClarityConfig;
import com.microsoft.clarity.i.t;
import com.microsoft.clarity.models.LogLevel;
import com.microsoft.clarity.q.x;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

/* renamed from: com.microsoft.clarity.a.f  reason: case insensitive filesystem */
public final class C0719f extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClarityConfig f14659a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f14660b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Activity f14661c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0719f(Activity activity, Context context, ClarityConfig clarityConfig) {
        super(0);
        this.f14659a = clarityConfig;
        this.f14660b = context;
        this.f14661c = activity;
    }

    public final Object invoke() {
        this.f14659a.freeze$sdk_prodRelease();
        t tVar = G.f14627a;
        ClarityConfig clarityConfig = this.f14659a;
        int ordinal = LogLevel.valueOf("None").ordinal();
        int ordinal2 = clarityConfig.getLogLevel().ordinal();
        LogLevel logLevel = com.microsoft.clarity.q.l.f15423a;
        LogLevel logLevel2 = LogLevel.values()[Math.min(ordinal2, ordinal)];
        k.f(logLevel2, "<set-?>");
        com.microsoft.clarity.q.l.f15423a = logLevel2;
        com.microsoft.clarity.q.l.d("Initialize Clarity.");
        com.microsoft.clarity.q.l.b("Initialization configs: " + this.f14659a);
        Object obj = com.microsoft.clarity.b.a.f14686a;
        x.a("Clarity_Initialize", com.microsoft.clarity.b.a.b(this.f14660b, this.f14659a.getProjectId()), new C0718e(this.f14661c, this.f14660b, this.f14659a));
        return r.f2055a;
    }
}
