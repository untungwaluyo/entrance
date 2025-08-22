package com.microsoft.clarity.a;

import V7.a;
import android.app.Activity;
import android.content.Context;
import com.microsoft.clarity.ClarityConfig;
import kotlin.jvm.internal.l;

/* renamed from: com.microsoft.clarity.a.e  reason: case insensitive filesystem */
public final class C0718e extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f14656a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClarityConfig f14657b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Activity f14658c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0718e(Activity activity, Context context, ClarityConfig clarityConfig) {
        super(0);
        this.f14656a = context;
        this.f14657b = clarityConfig;
        this.f14658c = activity;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0071, code lost:
        if (d8.l.D("prod", "LiveIngest", true) == false) goto L_0x0081;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invoke() {
        /*
            r4 = this;
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            boolean r0 = kotlin.jvm.internal.k.a(r0, r1)
            if (r0 != 0) goto L_0x0013
            java.lang.String r0 = "Please make sure to call Clarity.initialize(...) on the main thread. Otherwise, some unexpected side effects could happen!"
            com.microsoft.clarity.q.l.e(r0)
        L_0x0013:
            boolean r0 = com.microsoft.clarity.a.G.f14628b
            if (r0 == 0) goto L_0x001d
            java.lang.String r0 = "Clarity already initialized."
            com.microsoft.clarity.q.l.d(r0)
            goto L_0x0081
        L_0x001d:
            boolean r0 = com.microsoft.clarity.a.G.a()
            if (r0 != 0) goto L_0x0029
            java.lang.String r0 = "API level not supported. We currently support 29-35 inclusive."
            com.microsoft.clarity.q.l.d(r0)
            goto L_0x0081
        L_0x0029:
            android.content.Context r0 = r4.f14656a
            boolean r0 = r0 instanceof android.app.Application
            if (r0 != 0) goto L_0x0035
            java.lang.String r0 = "You should pass the application context."
            com.microsoft.clarity.q.l.c(r0)
            goto L_0x0081
        L_0x0035:
            com.microsoft.clarity.ClarityConfig r0 = r4.f14657b
            java.lang.String r0 = r0.getProjectId()
            boolean r0 = d8.l.N(r0)
            if (r0 == 0) goto L_0x0047
            java.lang.String r0 = "Invalid project id. It cannot be a blank string."
            com.microsoft.clarity.q.l.c(r0)
            goto L_0x0081
        L_0x0047:
            com.microsoft.clarity.ClarityConfig r0 = r4.f14657b
            boolean r0 = r0.isReactNative$sdk_prodRelease()
            r1 = 1
            if (r0 != 0) goto L_0x0060
            com.microsoft.clarity.ClarityConfig r0 = r4.f14657b
            boolean r0 = r0.isCordova$sdk_prodRelease()
            if (r0 != 0) goto L_0x0060
            com.microsoft.clarity.ClarityConfig r0 = r4.f14657b
            boolean r0 = r0.isIonic$sdk_prodRelease()
            if (r0 == 0) goto L_0x0074
        L_0x0060:
            android.app.Activity r0 = r4.f14658c
            if (r0 != 0) goto L_0x0074
            java.lang.String r0 = "For Cordova, Ionic & ReactNative apps, 'activity' cannot be null."
            com.microsoft.clarity.q.l.c(r0)
            java.lang.String r0 = "prod"
            java.lang.String r2 = "LiveIngest"
            boolean r0 = d8.l.D(r0, r2, r1)
            if (r0 != 0) goto L_0x0074
            goto L_0x0081
        L_0x0074:
            android.content.Context r0 = r4.f14656a
            android.app.Application r0 = (android.app.Application) r0
            com.microsoft.clarity.ClarityConfig r2 = r4.f14657b
            android.app.Activity r3 = r4.f14658c
            com.microsoft.clarity.a.G.a((android.app.Application) r0, (com.microsoft.clarity.ClarityConfig) r2, (android.app.Activity) r3)
            com.microsoft.clarity.a.G.f14628b = r1
        L_0x0081:
            H7.r r0 = H7.r.f2055a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.clarity.a.C0718e.invoke():java.lang.Object");
    }
}
