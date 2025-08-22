package com.google.android.gms.measurement.internal;

import C.c;
import E2.k;
import I0.N;
import I4.l;
import P2.b;
import U3.a;
import V2.n;
import W1.p;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import b3.C0339b0;
import b3.C0343c1;
import b3.C0381p0;
import b3.C0384q0;
import b3.C0389s0;
import b3.C0395v;
import b3.C0397w;
import b3.C1;
import b3.D;
import b3.E1;
import b3.F0;
import b3.G0;
import b3.K0;
import b3.M0;
import b3.N0;
import b3.P;
import b3.P1;
import b3.Q1;
import b3.R0;
import b3.T0;
import b3.U0;
import b3.W0;
import b3.Y;
import b3.Y0;
import com.google.android.gms.internal.measurement.I;
import com.google.android.gms.internal.measurement.L;
import com.google.android.gms.internal.measurement.Q;
import com.google.android.gms.internal.measurement.T;
import com.google.android.gms.internal.measurement.U;
import com.google.android.gms.internal.measurement.W;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import u.e;
import u.i;

public class AppMeasurementDynamiteService extends I {

    /* renamed from: g  reason: collision with root package name */
    public C0389s0 f13758g = null;

    /* renamed from: h  reason: collision with root package name */
    public final e f13759h = new i(0);

    /* JADX WARNING: type inference failed for: r0v2, types: [u.i, u.e] */
    public AppMeasurementDynamiteService() {
        super("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    public void beginAdUnitExposure(String str, long j) {
        e();
        D d9 = this.f13758g.f8744n;
        C0389s0.i(d9);
        d9.n(j, str);
    }

    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        e();
        R0 r02 = this.f13758g.f8743m;
        C0389s0.k(r02);
        r02.A(str, str2, bundle);
    }

    public void clearMeasurementEnabled(long j) {
        e();
        R0 r02 = this.f13758g.f8743m;
        C0389s0.k(r02);
        r02.n();
        C0381p0 p0Var = ((C0389s0) r02.f2148b).f8738g;
        C0389s0.l(p0Var);
        p0Var.v(new a(r02, (Boolean) null));
    }

    public final void e() {
        if (this.f13758g == null) {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }

    public void endAdUnitExposure(String str, long j) {
        e();
        D d9 = this.f13758g.f8744n;
        C0389s0.i(d9);
        d9.o(j, str);
    }

    public final void g(String str, L l5) {
        e();
        P1 p12 = this.f13758g.f8740i;
        C0389s0.j(p12);
        p12.V(str, l5);
    }

    public void generateEventId(L l5) {
        e();
        P1 p12 = this.f13758g.f8740i;
        C0389s0.j(p12);
        long j02 = p12.j0();
        e();
        P1 p13 = this.f13758g.f8740i;
        C0389s0.j(p13);
        p13.W(l5, j02);
    }

    public void getAppInstanceId(L l5) {
        e();
        C0381p0 p0Var = this.f13758g.f8738g;
        C0389s0.l(p0Var);
        p0Var.v(new C0384q0(this, l5, 0));
    }

    public void getCachedAppInstanceId(L l5) {
        e();
        R0 r02 = this.f13758g.f8743m;
        C0389s0.k(r02);
        g((String) r02.f8332h.get(), l5);
    }

    public void getConditionalUserProperties(String str, String str2, L l5) {
        e();
        C0381p0 p0Var = this.f13758g.f8738g;
        C0389s0.l(p0Var);
        p0Var.v(new N(this, l5, str, str2, 8, false));
    }

    public void getCurrentScreenClass(L l5) {
        String str;
        e();
        R0 r02 = this.f13758g.f8743m;
        C0389s0.k(r02);
        C0343c1 c1Var = ((C0389s0) r02.f2148b).f8742l;
        C0389s0.k(c1Var);
        Y0 y02 = c1Var.f8477d;
        if (y02 != null) {
            str = y02.f8430b;
        } else {
            str = null;
        }
        g(str, l5);
    }

    public void getCurrentScreenName(L l5) {
        String str;
        e();
        R0 r02 = this.f13758g.f8743m;
        C0389s0.k(r02);
        C0343c1 c1Var = ((C0389s0) r02.f2148b).f8742l;
        C0389s0.k(c1Var);
        Y0 y02 = c1Var.f8477d;
        if (y02 != null) {
            str = y02.f8429a;
        } else {
            str = null;
        }
        g(str, l5);
    }

    public void getGmpAppId(L l5) {
        String str;
        e();
        R0 r02 = this.f13758g.f8743m;
        C0389s0.k(r02);
        C0389s0 s0Var = (C0389s0) r02.f2148b;
        try {
            str = F0.b(s0Var.f8732a, s0Var.f8746p);
        } catch (IllegalStateException e9) {
            Y y8 = s0Var.f8737f;
            C0389s0.l(y8);
            y8.f8421g.b(e9, "getGoogleAppId failed with exception");
            str = null;
        }
        g(str, l5);
    }

    public void getMaxUserProperties(String str, L l5) {
        e();
        R0 r02 = this.f13758g.f8743m;
        C0389s0.k(r02);
        I2.D.d(str);
        ((C0389s0) r02.f2148b).getClass();
        e();
        P1 p12 = this.f13758g.f8740i;
        C0389s0.j(p12);
        p12.X(l5, 25);
    }

    public void getSessionId(L l5) {
        e();
        R0 r02 = this.f13758g.f8743m;
        C0389s0.k(r02);
        C0381p0 p0Var = ((C0389s0) r02.f2148b).f8738g;
        C0389s0.l(p0Var);
        p0Var.v(new a(r02, l5));
    }

    public void getTestFlag(L l5, int i6) {
        e();
        if (i6 == 0) {
            P1 p12 = this.f13758g.f8740i;
            C0389s0.j(p12);
            R0 r02 = this.f13758g.f8743m;
            C0389s0.k(r02);
            AtomicReference atomicReference = new AtomicReference();
            C0381p0 p0Var = ((C0389s0) r02.f2148b).f8738g;
            C0389s0.l(p0Var);
            p12.V((String) p0Var.w(atomicReference, 15000, "String test flag value", new M0(r02, atomicReference, 1)), l5);
        } else if (i6 == 1) {
            P1 p13 = this.f13758g.f8740i;
            C0389s0.j(p13);
            R0 r03 = this.f13758g.f8743m;
            C0389s0.k(r03);
            AtomicReference atomicReference2 = new AtomicReference();
            C0381p0 p0Var2 = ((C0389s0) r03.f2148b).f8738g;
            C0389s0.l(p0Var2);
            p13.W(l5, ((Long) p0Var2.w(atomicReference2, 15000, "long test flag value", new M0(r03, atomicReference2, 2))).longValue());
        } else if (i6 == 2) {
            P1 p14 = this.f13758g.f8740i;
            C0389s0.j(p14);
            R0 r04 = this.f13758g.f8743m;
            C0389s0.k(r04);
            AtomicReference atomicReference3 = new AtomicReference();
            C0381p0 p0Var3 = ((C0389s0) r04.f2148b).f8738g;
            C0389s0.l(p0Var3);
            double doubleValue = ((Double) p0Var3.w(atomicReference3, 15000, "double test flag value", new M0(r04, atomicReference3, 4))).doubleValue();
            Bundle bundle = new Bundle();
            bundle.putDouble("r", doubleValue);
            try {
                l5.p(bundle);
            } catch (RemoteException e9) {
                Y y8 = ((C0389s0) p14.f2148b).f8737f;
                C0389s0.l(y8);
                y8.j.b(e9, "Error returning double value to wrapper");
            }
        } else if (i6 == 3) {
            P1 p15 = this.f13758g.f8740i;
            C0389s0.j(p15);
            R0 r05 = this.f13758g.f8743m;
            C0389s0.k(r05);
            AtomicReference atomicReference4 = new AtomicReference();
            C0381p0 p0Var4 = ((C0389s0) r05.f2148b).f8738g;
            C0389s0.l(p0Var4);
            p15.X(l5, ((Integer) p0Var4.w(atomicReference4, 15000, "int test flag value", new M0(r05, atomicReference4, 3))).intValue());
        } else if (i6 == 4) {
            P1 p16 = this.f13758g.f8740i;
            C0389s0.j(p16);
            R0 r06 = this.f13758g.f8743m;
            C0389s0.k(r06);
            AtomicReference atomicReference5 = new AtomicReference();
            C0381p0 p0Var5 = ((C0389s0) r06.f2148b).f8738g;
            C0389s0.l(p0Var5);
            p16.Z(l5, ((Boolean) p0Var5.w(atomicReference5, 15000, "boolean test flag value", new M0(r06, atomicReference5, 0))).booleanValue());
        }
    }

    public void getUserProperties(String str, String str2, boolean z9, L l5) {
        e();
        C0381p0 p0Var = this.f13758g.f8738g;
        C0389s0.l(p0Var);
        p0Var.v(new k(this, l5, str, str2, z9));
    }

    public void initForTests(Map map) {
        e();
    }

    public void initialize(P2.a aVar, U u9, long j) {
        C0389s0 s0Var = this.f13758g;
        if (s0Var == null) {
            Context context = (Context) b.S(aVar);
            I2.D.g(context);
            this.f13758g = C0389s0.r(context, u9, Long.valueOf(j));
            return;
        }
        Y y8 = s0Var.f8737f;
        C0389s0.l(y8);
        y8.j.a("Attempting to initialize multiple times");
    }

    public void isDataCollectionEnabled(L l5) {
        e();
        C0381p0 p0Var = this.f13758g.f8738g;
        C0389s0.l(p0Var);
        p0Var.v(new C0384q0(this, l5, 1));
    }

    public void logEvent(String str, String str2, Bundle bundle, boolean z9, boolean z10, long j) {
        e();
        R0 r02 = this.f13758g.f8743m;
        C0389s0.k(r02);
        r02.r(str, str2, bundle, z9, z10, j);
    }

    public void logEventAndBundle(String str, String str2, Bundle bundle, L l5, long j) {
        Bundle bundle2;
        e();
        I2.D.d(str2);
        if (bundle != null) {
            bundle2 = new Bundle(bundle);
        } else {
            bundle2 = new Bundle();
        }
        bundle2.putString("_o", "app");
        C0397w wVar = new C0397w(str2, new C0395v(bundle), "app", j);
        C0381p0 p0Var = this.f13758g.f8738g;
        C0389s0.l(p0Var);
        p0Var.v(new N(this, l5, wVar, str));
    }

    public void logHealthData(int i6, String str, P2.a aVar, P2.a aVar2, P2.a aVar3) {
        Object obj;
        Object obj2;
        e();
        Object obj3 = null;
        if (aVar == null) {
            obj = null;
        } else {
            obj = b.S(aVar);
        }
        if (aVar2 == null) {
            obj2 = null;
        } else {
            obj2 = b.S(aVar2);
        }
        if (aVar3 != null) {
            obj3 = b.S(aVar3);
        }
        Object obj4 = obj3;
        Y y8 = this.f13758g.f8737f;
        C0389s0.l(y8);
        y8.v(i6, true, false, str, obj, obj2, obj4);
    }

    public void onActivityCreated(P2.a aVar, Bundle bundle, long j) {
        e();
        Activity activity = (Activity) b.S(aVar);
        I2.D.g(activity);
        onActivityCreatedByScionActivityInfo(W.a(activity), bundle, j);
    }

    public void onActivityCreatedByScionActivityInfo(W w7, Bundle bundle, long j) {
        e();
        R0 r02 = this.f13758g.f8743m;
        C0389s0.k(r02);
        l lVar = r02.f8328d;
        if (lVar != null) {
            R0 r03 = this.f13758g.f8743m;
            C0389s0.k(r03);
            r03.E();
            lVar.j(w7, bundle);
        }
    }

    public void onActivityDestroyed(P2.a aVar, long j) {
        e();
        Activity activity = (Activity) b.S(aVar);
        I2.D.g(activity);
        onActivityDestroyedByScionActivityInfo(W.a(activity), j);
    }

    public void onActivityDestroyedByScionActivityInfo(W w7, long j) {
        e();
        R0 r02 = this.f13758g.f8743m;
        C0389s0.k(r02);
        l lVar = r02.f8328d;
        if (lVar != null) {
            R0 r03 = this.f13758g.f8743m;
            C0389s0.k(r03);
            r03.E();
            lVar.k(w7);
        }
    }

    public void onActivityPaused(P2.a aVar, long j) {
        e();
        Activity activity = (Activity) b.S(aVar);
        I2.D.g(activity);
        onActivityPausedByScionActivityInfo(W.a(activity), j);
    }

    public void onActivityPausedByScionActivityInfo(W w7, long j) {
        e();
        R0 r02 = this.f13758g.f8743m;
        C0389s0.k(r02);
        l lVar = r02.f8328d;
        if (lVar != null) {
            R0 r03 = this.f13758g.f8743m;
            C0389s0.k(r03);
            r03.E();
            lVar.l(w7);
        }
    }

    public void onActivityResumed(P2.a aVar, long j) {
        e();
        Activity activity = (Activity) b.S(aVar);
        I2.D.g(activity);
        onActivityResumedByScionActivityInfo(W.a(activity), j);
    }

    public void onActivityResumedByScionActivityInfo(W w7, long j) {
        e();
        R0 r02 = this.f13758g.f8743m;
        C0389s0.k(r02);
        l lVar = r02.f8328d;
        if (lVar != null) {
            R0 r03 = this.f13758g.f8743m;
            C0389s0.k(r03);
            r03.E();
            lVar.m(w7);
        }
    }

    public void onActivitySaveInstanceState(P2.a aVar, L l5, long j) {
        e();
        Activity activity = (Activity) b.S(aVar);
        I2.D.g(activity);
        onActivitySaveInstanceStateByScionActivityInfo(W.a(activity), l5, j);
    }

    public void onActivitySaveInstanceStateByScionActivityInfo(W w7, L l5, long j) {
        e();
        R0 r02 = this.f13758g.f8743m;
        C0389s0.k(r02);
        l lVar = r02.f8328d;
        Bundle bundle = new Bundle();
        if (lVar != null) {
            R0 r03 = this.f13758g.f8743m;
            C0389s0.k(r03);
            r03.E();
            lVar.n(w7, bundle);
        }
        try {
            l5.p(bundle);
        } catch (RemoteException e9) {
            Y y8 = this.f13758g.f8737f;
            C0389s0.l(y8);
            y8.j.b(e9, "Error returning bundle value to wrapper");
        }
    }

    public void onActivityStarted(P2.a aVar, long j) {
        e();
        Activity activity = (Activity) b.S(aVar);
        I2.D.g(activity);
        onActivityStartedByScionActivityInfo(W.a(activity), j);
    }

    public void onActivityStartedByScionActivityInfo(W w7, long j) {
        e();
        R0 r02 = this.f13758g.f8743m;
        C0389s0.k(r02);
        if (r02.f8328d != null) {
            R0 r03 = this.f13758g.f8743m;
            C0389s0.k(r03);
            r03.E();
        }
    }

    public void onActivityStopped(P2.a aVar, long j) {
        e();
        Activity activity = (Activity) b.S(aVar);
        I2.D.g(activity);
        onActivityStoppedByScionActivityInfo(W.a(activity), j);
    }

    public void onActivityStoppedByScionActivityInfo(W w7, long j) {
        e();
        R0 r02 = this.f13758g.f8743m;
        C0389s0.k(r02);
        if (r02.f8328d != null) {
            R0 r03 = this.f13758g.f8743m;
            C0389s0.k(r03);
            r03.E();
        }
    }

    public void performAction(Bundle bundle, L l5, long j) {
        e();
        l5.p((Bundle) null);
    }

    public void registerOnMeasurementEventListener(Q q5) {
        Object obj;
        e();
        e eVar = this.f13759h;
        synchronized (eVar) {
            try {
                obj = (G0) eVar.get(Integer.valueOf(q5.f()));
                if (obj == null) {
                    obj = new Q1(this, q5);
                    eVar.put(Integer.valueOf(q5.f()), obj);
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        R0 r02 = this.f13758g.f8743m;
        C0389s0.k(r02);
        r02.n();
        if (!r02.f8330f.add(obj)) {
            Y y8 = ((C0389s0) r02.f2148b).f8737f;
            C0389s0.l(y8);
            y8.j.a("OnEventListener already registered");
        }
    }

    public void resetAnalyticsData(long j) {
        e();
        R0 r02 = this.f13758g.f8743m;
        C0389s0.k(r02);
        r02.f8332h.set((Object) null);
        C0381p0 p0Var = ((C0389s0) r02.f2148b).f8738g;
        C0389s0.l(p0Var);
        p0Var.v(new K0(r02, j, 1));
    }

    public void retrieveAndUploadBatches(com.google.android.gms.internal.measurement.N n5) {
        W0 w02;
        e();
        R0 r02 = this.f13758g.f8743m;
        C0389s0.k(r02);
        r02.n();
        C0389s0 s0Var = (C0389s0) r02.f2148b;
        C0381p0 p0Var = s0Var.f8738g;
        C0389s0.l(p0Var);
        if (!p0Var.s()) {
            C0381p0 p0Var2 = s0Var.f8738g;
            C0389s0.l(p0Var2);
            if (Thread.currentThread() == p0Var2.f8693e) {
                Y y8 = s0Var.f8737f;
                C0389s0.l(y8);
                y8.f8421g.a("Cannot retrieve and upload batches from analytics network thread");
            } else if (!F3.e.s()) {
                Y y9 = s0Var.f8737f;
                C0389s0.l(y9);
                y9.f8428o.a("[sgtm] Started client-side batch upload work.");
                boolean z9 = false;
                int i6 = 0;
                int i9 = 0;
                while (!z9) {
                    Y y10 = s0Var.f8737f;
                    C0389s0.l(y10);
                    y10.f8428o.a("[sgtm] Getting upload batches from service (FE)");
                    AtomicReference atomicReference = new AtomicReference();
                    C0381p0 p0Var3 = s0Var.f8738g;
                    C0389s0.l(p0Var3);
                    p0Var3.w(atomicReference, 10000, "[sgtm] Getting upload batches", new M0(r02, atomicReference, 6, false));
                    E1 e12 = (E1) atomicReference.get();
                    if (e12 == null) {
                        break;
                    }
                    ArrayList arrayList = e12.f8074a;
                    if (!arrayList.isEmpty()) {
                        Y y11 = s0Var.f8737f;
                        C0389s0.l(y11);
                        y11.f8428o.b(Integer.valueOf(arrayList.size()), "[sgtm] Retrieved upload batches. count");
                        i6 += arrayList.size();
                        Iterator it = arrayList.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z9 = false;
                                break;
                            }
                            C1 c12 = (C1) it.next();
                            try {
                                URL url = new URI(c12.f8056c).toURL();
                                AtomicReference atomicReference2 = new AtomicReference();
                                P q5 = ((C0389s0) r02.f2148b).q();
                                q5.n();
                                I2.D.g(q5.f8304h);
                                String str = q5.f8304h;
                                C0389s0 s0Var2 = (C0389s0) r02.f2148b;
                                Y y12 = s0Var2.f8737f;
                                C0389s0.l(y12);
                                b3.W w7 = y12.f8428o;
                                Long valueOf = Long.valueOf(c12.f8054a);
                                w7.d("[sgtm] Uploading data from app. row_id, url, uncompressed size", valueOf, c12.f8056c, Integer.valueOf(c12.f8055b.length));
                                if (!TextUtils.isEmpty(c12.f8060g)) {
                                    Y y13 = s0Var2.f8737f;
                                    C0389s0.l(y13);
                                    y13.f8428o.c(valueOf, c12.f8060g, "[sgtm] Uploading data from app. row_id");
                                }
                                HashMap hashMap = new HashMap();
                                Bundle bundle = c12.f8057d;
                                for (String next : bundle.keySet()) {
                                    String string = bundle.getString(next);
                                    if (!TextUtils.isEmpty(string)) {
                                        hashMap.put(next, string);
                                    }
                                }
                                U0 u02 = s0Var2.f8745o;
                                C0389s0.l(u02);
                                byte[] bArr = c12.f8055b;
                                c cVar = new c(r02, atomicReference2, c12, 21);
                                u02.o();
                                I2.D.g(url);
                                I2.D.g(bArr);
                                C0381p0 p0Var4 = ((C0389s0) u02.f2148b).f8738g;
                                C0389s0.l(p0Var4);
                                C0339b0 b0Var = r10;
                                C0339b0 b0Var2 = new C0339b0(u02, str, url, bArr, hashMap, (T0) cVar);
                                p0Var4.y(b0Var);
                                try {
                                    P1 p12 = s0Var2.f8740i;
                                    C0389s0.j(p12);
                                    C0389s0 s0Var3 = (C0389s0) p12.f2148b;
                                    s0Var3.f8741k.getClass();
                                    long j = 60000;
                                    long currentTimeMillis = System.currentTimeMillis() + 60000;
                                    synchronized (atomicReference2) {
                                        while (atomicReference2.get() == null && j > 0) {
                                            atomicReference2.wait(j);
                                            s0Var3.f8741k.getClass();
                                            j = currentTimeMillis - System.currentTimeMillis();
                                        }
                                    }
                                } catch (InterruptedException unused) {
                                    Y y14 = ((C0389s0) r02.f2148b).f8737f;
                                    C0389s0.l(y14);
                                    y14.j.a("[sgtm] Interrupted waiting for uploading batch");
                                } catch (Throwable th) {
                                    throw th;
                                }
                                if (atomicReference2.get() == null) {
                                    w02 = W0.UNKNOWN;
                                } else {
                                    w02 = (W0) atomicReference2.get();
                                }
                            } catch (MalformedURLException | URISyntaxException e9) {
                                Y y15 = ((C0389s0) r02.f2148b).f8737f;
                                C0389s0.l(y15);
                                y15.f8421g.d("[sgtm] Bad upload url for row_id", c12.f8056c, Long.valueOf(c12.f8054a), e9);
                                w02 = W0.FAILURE;
                            }
                            if (w02 == W0.SUCCESS) {
                                i9++;
                            } else if (w02 == W0.BACKOFF) {
                                z9 = true;
                                break;
                            }
                        }
                    } else {
                        break;
                    }
                }
                Y y16 = s0Var.f8737f;
                C0389s0.l(y16);
                y16.f8428o.c(Integer.valueOf(i6), Integer.valueOf(i9), "[sgtm] Completed client-side batch upload work. total, success");
                try {
                    n5.a();
                } catch (RemoteException e10) {
                    RemoteException remoteException = e10;
                    C0389s0 s0Var4 = this.f13758g;
                    I2.D.g(s0Var4);
                    Y y17 = s0Var4.f8737f;
                    C0389s0.l(y17);
                    y17.j.b(remoteException, "Failed to call IDynamiteUploadBatchesCallback");
                }
            } else {
                Y y18 = s0Var.f8737f;
                C0389s0.l(y18);
                y18.f8421g.a("Cannot retrieve and upload batches from main thread");
            }
        } else {
            Y y19 = s0Var.f8737f;
            C0389s0.l(y19);
            y19.f8421g.a("Cannot retrieve and upload batches from analytics worker thread");
        }
    }

    public void setConditionalUserProperty(Bundle bundle, long j) {
        e();
        if (bundle == null) {
            Y y8 = this.f13758g.f8737f;
            C0389s0.l(y8);
            y8.f8421g.a("Conditional user property must not be null");
            return;
        }
        R0 r02 = this.f13758g.f8743m;
        C0389s0.k(r02);
        r02.z(bundle, j);
    }

    public void setConsent(Bundle bundle, long j) {
    }

    public void setConsentThirdParty(Bundle bundle, long j) {
        e();
        R0 r02 = this.f13758g.f8743m;
        C0389s0.k(r02);
        r02.F(bundle, -20, j);
    }

    public void setCurrentScreen(P2.a aVar, String str, String str2, long j) {
        e();
        Activity activity = (Activity) b.S(aVar);
        I2.D.g(activity);
        setCurrentScreenByScionActivityInfo(W.a(activity), str, str2, j);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x008c, code lost:
        if (r3 <= 500) goto L_0x00a4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00b5, code lost:
        if (r3 <= 500) goto L_0x00cd;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setCurrentScreenByScionActivityInfo(com.google.android.gms.internal.measurement.W r6, java.lang.String r7, java.lang.String r8, long r9) {
        /*
            r5 = this;
            r5.e()
            b3.s0 r9 = r5.f13758g
            b3.c1 r9 = r9.f8742l
            b3.C0389s0.k(r9)
            java.lang.Object r10 = r9.f2148b
            b3.s0 r10 = (b3.C0389s0) r10
            b3.g r0 = r10.f8735d
            boolean r0 = r0.A()
            if (r0 != 0) goto L_0x0024
            b3.Y r6 = r10.f8737f
            b3.C0389s0.l(r6)
            b3.W r6 = r6.f8425l
            java.lang.String r7 = "setCurrentScreen cannot be called while screen reporting is disabled."
            r6.a(r7)
            goto L_0x00f6
        L_0x0024:
            b3.Y0 r0 = r9.f8477d
            if (r0 != 0) goto L_0x0036
            b3.Y r6 = r10.f8737f
            b3.C0389s0.l(r6)
            b3.W r6 = r6.f8425l
            java.lang.String r7 = "setCurrentScreen cannot be called while no activity active"
            r6.a(r7)
            goto L_0x00f6
        L_0x0036:
            java.util.concurrent.ConcurrentHashMap r1 = r9.f8480g
            int r2 = r6.f13374a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r3 = r1.get(r2)
            if (r3 != 0) goto L_0x0052
            b3.Y r6 = r10.f8737f
            b3.C0389s0.l(r6)
            b3.W r6 = r6.f8425l
            java.lang.String r7 = "setCurrentScreen must be called with an activity in the activity lifecycle"
            r6.a(r7)
            goto L_0x00f6
        L_0x0052:
            if (r8 != 0) goto L_0x005a
            java.lang.String r8 = r6.f13375b
            java.lang.String r8 = r9.t(r8)
        L_0x005a:
            java.lang.String r3 = r0.f8430b
            java.lang.String r0 = r0.f8429a
            boolean r3 = java.util.Objects.equals(r3, r8)
            boolean r0 = java.util.Objects.equals(r0, r7)
            if (r3 == 0) goto L_0x0079
            if (r0 != 0) goto L_0x006b
            goto L_0x0079
        L_0x006b:
            b3.Y r6 = r10.f8737f
            b3.C0389s0.l(r6)
            b3.W r6 = r6.f8425l
            java.lang.String r7 = "setCurrentScreen cannot be called with the same class and name"
            r6.a(r7)
            goto L_0x00f6
        L_0x0079:
            r0 = 500(0x1f4, float:7.0E-43)
            if (r7 == 0) goto L_0x00a4
            int r3 = r7.length()
            if (r3 <= 0) goto L_0x008f
            int r3 = r7.length()
            b3.g r4 = r10.f8735d
            r4.getClass()
            if (r3 > r0) goto L_0x008f
            goto L_0x00a4
        L_0x008f:
            b3.Y r6 = r10.f8737f
            b3.C0389s0.l(r6)
            b3.W r6 = r6.f8425l
            int r7 = r7.length()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.String r8 = "Invalid screen name length in setCurrentScreen. Length"
            r6.b(r7, r8)
            goto L_0x00f6
        L_0x00a4:
            if (r8 == 0) goto L_0x00cd
            int r3 = r8.length()
            if (r3 <= 0) goto L_0x00b8
            int r3 = r8.length()
            b3.g r4 = r10.f8735d
            r4.getClass()
            if (r3 > r0) goto L_0x00b8
            goto L_0x00cd
        L_0x00b8:
            b3.Y r6 = r10.f8737f
            b3.C0389s0.l(r6)
            b3.W r6 = r6.f8425l
            int r7 = r8.length()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.String r8 = "Invalid class name length in setCurrentScreen. Length"
            r6.b(r7, r8)
            goto L_0x00f6
        L_0x00cd:
            b3.Y r0 = r10.f8737f
            b3.C0389s0.l(r0)
            b3.W r0 = r0.f8428o
            if (r7 != 0) goto L_0x00d9
            java.lang.String r3 = "null"
            goto L_0x00da
        L_0x00d9:
            r3 = r7
        L_0x00da:
            java.lang.String r4 = "Setting current screen to name, class"
            r0.c(r3, r8, r4)
            b3.Y0 r0 = new b3.Y0
            b3.P1 r10 = r10.f8740i
            b3.C0389s0.j(r10)
            long r3 = r10.j0()
            r0.<init>(r3, r7, r8)
            r1.put(r2, r0)
            java.lang.String r6 = r6.f13375b
            r7 = 1
            r9.v(r6, r0, r7)
        L_0x00f6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.AppMeasurementDynamiteService.setCurrentScreenByScionActivityInfo(com.google.android.gms.internal.measurement.W, java.lang.String, java.lang.String, long):void");
    }

    public void setDataCollectionEnabled(boolean z9) {
        e();
        R0 r02 = this.f13758g.f8743m;
        C0389s0.k(r02);
        r02.n();
        C0381p0 p0Var = ((C0389s0) r02.f2148b).f8738g;
        C0389s0.l(p0Var);
        p0Var.v(new p(r02, z9));
    }

    public void setDefaultEventParameters(Bundle bundle) {
        Bundle bundle2;
        e();
        R0 r02 = this.f13758g.f8743m;
        C0389s0.k(r02);
        if (bundle == null) {
            bundle2 = new Bundle();
        } else {
            bundle2 = new Bundle(bundle);
        }
        C0381p0 p0Var = ((C0389s0) r02.f2148b).f8738g;
        C0389s0.l(p0Var);
        p0Var.v(new N0(r02, bundle2, 2));
    }

    public void setEventInterceptor(Q q5) {
        boolean z9;
        e();
        n nVar = new n(this, q5);
        C0381p0 p0Var = this.f13758g.f8738g;
        C0389s0.l(p0Var);
        if (p0Var.s()) {
            R0 r02 = this.f13758g.f8743m;
            C0389s0.k(r02);
            r02.m();
            r02.n();
            n nVar2 = r02.f8329e;
            if (nVar != nVar2) {
                if (nVar2 == null) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                I2.D.i("EventInterceptor already set.", z9);
            }
            r02.f8329e = nVar;
            return;
        }
        C0381p0 p0Var2 = this.f13758g.f8738g;
        C0389s0.l(p0Var2);
        p0Var2.v(new a(this, nVar));
    }

    public void setInstanceIdProvider(T t2) {
        e();
    }

    public void setMeasurementEnabled(boolean z9, long j) {
        e();
        R0 r02 = this.f13758g.f8743m;
        C0389s0.k(r02);
        Boolean valueOf = Boolean.valueOf(z9);
        r02.n();
        C0381p0 p0Var = ((C0389s0) r02.f2148b).f8738g;
        C0389s0.l(p0Var);
        p0Var.v(new a(r02, valueOf));
    }

    public void setMinimumSessionDuration(long j) {
        e();
    }

    public void setSessionTimeoutDuration(long j) {
        e();
        R0 r02 = this.f13758g.f8743m;
        C0389s0.k(r02);
        C0381p0 p0Var = ((C0389s0) r02.f2148b).f8738g;
        C0389s0.l(p0Var);
        p0Var.v(new K0(r02, j, 0));
    }

    public void setSgtmDebugInfo(Intent intent) {
        e();
        R0 r02 = this.f13758g.f8743m;
        C0389s0.k(r02);
        Uri data = intent.getData();
        C0389s0 s0Var = (C0389s0) r02.f2148b;
        if (data == null) {
            Y y8 = s0Var.f8737f;
            C0389s0.l(y8);
            y8.f8426m.a("Activity intent has no data. Preview Mode was not enabled.");
            return;
        }
        String queryParameter = data.getQueryParameter("sgtm_debug_enable");
        if (queryParameter == null || !queryParameter.equals("1")) {
            Y y9 = s0Var.f8737f;
            C0389s0.l(y9);
            y9.f8426m.a("[sgtm] Preview Mode was not enabled.");
            s0Var.f8735d.f8560d = null;
            return;
        }
        String queryParameter2 = data.getQueryParameter("sgtm_preview_key");
        if (!TextUtils.isEmpty(queryParameter2)) {
            Y y10 = s0Var.f8737f;
            C0389s0.l(y10);
            y10.f8426m.b(queryParameter2, "[sgtm] Preview Mode was enabled. Using the sgtmPreviewKey: ");
            s0Var.f8735d.f8560d = queryParameter2;
        }
    }

    public void setUserId(String str, long j) {
        e();
        R0 r02 = this.f13758g.f8743m;
        C0389s0.k(r02);
        C0389s0 s0Var = (C0389s0) r02.f2148b;
        if (str == null || !TextUtils.isEmpty(str)) {
            C0381p0 p0Var = s0Var.f8738g;
            C0389s0.l(p0Var);
            p0Var.v(new a((Object) r02, (Object) str, 28));
            r02.w((String) null, "_id", str, true, j);
            return;
        }
        Y y8 = s0Var.f8737f;
        C0389s0.l(y8);
        y8.j.a("User ID must be non-empty or null");
    }

    public void setUserProperty(String str, String str2, P2.a aVar, boolean z9, long j) {
        e();
        Object S9 = b.S(aVar);
        R0 r02 = this.f13758g.f8743m;
        C0389s0.k(r02);
        r02.w(str, str2, S9, z9, j);
    }

    public void unregisterOnMeasurementEventListener(Q q5) {
        Object obj;
        e();
        e eVar = this.f13759h;
        synchronized (eVar) {
            obj = (G0) eVar.remove(Integer.valueOf(q5.f()));
        }
        if (obj == null) {
            obj = new Q1(this, q5);
        }
        R0 r02 = this.f13758g.f8743m;
        C0389s0.k(r02);
        r02.n();
        if (!r02.f8330f.remove(obj)) {
            Y y8 = ((C0389s0) r02.f2148b).f8737f;
            C0389s0.l(y8);
            y8.j.a("OnEventListener had not been registered");
        }
    }
}
