package G2;

import G3.h;
import H2.A;
import H2.C0028a;
import H2.C0029b;
import H2.e;
import H2.g;
import H2.v;
import H2.z;
import I2.D;
import android.content.Context;
import f3.C0933j;
import f3.C0939p;
import io.sentry.internal.debugmeta.c;
import java.util.Collections;
import java.util.Set;

public abstract class f {

    /* renamed from: a  reason: collision with root package name */
    public final Context f1398a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1399b;

    /* renamed from: c  reason: collision with root package name */
    public final c f1400c;

    /* renamed from: d  reason: collision with root package name */
    public final b f1401d;

    /* renamed from: e  reason: collision with root package name */
    public final C0029b f1402e;

    /* renamed from: f  reason: collision with root package name */
    public final int f1403f;

    /* renamed from: g  reason: collision with root package name */
    public final C0028a f1404g;

    /* renamed from: h  reason: collision with root package name */
    public final e f1405h;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: H2.C} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v21, resolved type: H2.C} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v23, resolved type: H2.C} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v25, resolved type: H2.C} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v27, resolved type: H2.D} */
    /* JADX WARNING: type inference failed for: r9v15, types: [H2.D, s0.q] */
    /* JADX WARNING: type inference failed for: r9v17, types: [H2.D, s0.q] */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0072, code lost:
        if (r9 == null) goto L_0x0074;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0082, code lost:
        if (r0 != false) goto L_0x0084;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00c1, code lost:
        if (r9 == null) goto L_0x00c3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00d3, code lost:
        if (r0 != false) goto L_0x00d5;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public f(android.content.Context r5, android.app.Activity r6, io.sentry.internal.debugmeta.c r7, G2.b r8, G2.e r9) {
        /*
            r4 = this;
            r4.<init>()
            java.lang.String r0 = "Null context is not permitted."
            I2.D.h(r5, r0)
            java.lang.String r0 = "Api must not be null."
            I2.D.h(r7, r0)
            java.lang.String r0 = "Settings must not be null; use Settings.DEFAULT_SETTINGS instead."
            I2.D.h(r9, r0)
            android.content.Context r0 = r5.getApplicationContext()
            java.lang.String r1 = "The provided context did not have an application context."
            I2.D.h(r0, r1)
            r4.f1398a = r0
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 30
            if (r1 < r2) goto L_0x0028
            java.lang.String r5 = r5.getAttributionTag()
            goto L_0x0029
        L_0x0028:
            r5 = 0
        L_0x0029:
            r4.f1399b = r5
            r4.f1400c = r7
            r4.f1401d = r8
            H2.b r1 = new H2.b
            r1.<init>(r7, r8, r5)
            r4.f1402e = r1
            H2.r r5 = new H2.r
            H2.e r5 = H2.e.g(r0)
            r4.f1405h = r5
            java.util.concurrent.atomic.AtomicInteger r7 = r5.f1912h
            int r7 = r7.getAndIncrement()
            r4.f1403f = r7
            H2.a r7 = r9.f1397a
            r4.f1404g = r7
            if (r6 == 0) goto L_0x0110
            boolean r7 = r6 instanceof com.google.android.gms.common.api.GoogleApiActivity
            if (r7 != 0) goto L_0x0110
            android.os.Looper r7 = android.os.Looper.myLooper()
            android.os.Looper r8 = android.os.Looper.getMainLooper()
            if (r7 != r8) goto L_0x0110
            boolean r7 = r6 instanceof androidx.fragment.app.FragmentActivity
            if (r7 == 0) goto L_0x00af
            androidx.fragment.app.FragmentActivity r6 = (androidx.fragment.app.FragmentActivity) r6
            java.lang.String r7 = "SLifecycleFragmentImpl"
            java.util.WeakHashMap r8 = H2.D.f1890W
            java.lang.Object r9 = r8.get(r6)
            java.lang.ref.WeakReference r9 = (java.lang.ref.WeakReference) r9
            if (r9 == 0) goto L_0x0074
            java.lang.Object r9 = r9.get()
            H2.D r9 = (H2.D) r9
            if (r9 != 0) goto L_0x00f1
        L_0x0074:
            s0.F r9 = r6.n()     // Catch:{ ClassCastException -> 0x00a6 }
            s0.q r9 = r9.C(r7)     // Catch:{ ClassCastException -> 0x00a6 }
            H2.D r9 = (H2.D) r9     // Catch:{ ClassCastException -> 0x00a6 }
            if (r9 == 0) goto L_0x0084
            boolean r0 = r9.f23100m
            if (r0 == 0) goto L_0x009d
        L_0x0084:
            H2.D r9 = new H2.D
            r9.<init>()
            s0.F r0 = r6.n()
            r0.getClass()
            s0.a r2 = new s0.a
            r2.<init>(r0)
            r0 = 0
            r3 = 1
            r2.e(r0, r9, r7, r3)
            r2.d(r3)
        L_0x009d:
            java.lang.ref.WeakReference r7 = new java.lang.ref.WeakReference
            r7.<init>(r9)
            r8.put(r6, r7)
            goto L_0x00f1
        L_0x00a6:
            r5 = move-exception
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl"
            r6.<init>(r7, r5)
            throw r6
        L_0x00af:
            java.lang.String r7 = "LifecycleFragmentImpl"
            java.util.WeakHashMap r8 = H2.C.f1888b
            java.lang.Object r9 = r8.get(r6)
            java.lang.ref.WeakReference r9 = (java.lang.ref.WeakReference) r9
            if (r9 == 0) goto L_0x00c3
            java.lang.Object r9 = r9.get()
            H2.C r9 = (H2.C) r9
            if (r9 != 0) goto L_0x00f1
        L_0x00c3:
            android.app.FragmentManager r9 = r6.getFragmentManager()     // Catch:{ ClassCastException -> 0x0107 }
            android.app.Fragment r9 = r9.findFragmentByTag(r7)     // Catch:{ ClassCastException -> 0x0107 }
            H2.C r9 = (H2.C) r9     // Catch:{ ClassCastException -> 0x0107 }
            if (r9 == 0) goto L_0x00d5
            boolean r0 = r9.isRemoving()
            if (r0 == 0) goto L_0x00e9
        L_0x00d5:
            H2.C r9 = new H2.C
            r9.<init>()
            android.app.FragmentManager r0 = r6.getFragmentManager()
            android.app.FragmentTransaction r0 = r0.beginTransaction()
            android.app.FragmentTransaction r7 = r0.add(r9, r7)
            r7.commitAllowingStateLoss()
        L_0x00e9:
            java.lang.ref.WeakReference r7 = new java.lang.ref.WeakReference
            r7.<init>(r9)
            r8.put(r6, r7)
        L_0x00f1:
            H2.l r6 = r9.d()
            if (r6 != 0) goto L_0x00fe
            H2.l r6 = new H2.l
            java.lang.Object r7 = F2.e.f1141c
            r6.<init>(r9, r5)
        L_0x00fe:
            u.f r7 = r6.f1929f
            r7.add(r1)
            r5.a(r6)
            goto L_0x0110
        L_0x0107:
            r5 = move-exception
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl"
            r6.<init>(r7, r5)
            throw r6
        L_0x0110:
            S2.e r5 = r5.f1917n
            r6 = 7
            android.os.Message r6 = r5.obtainMessage(r6, r4)
            r5.sendMessage(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: G2.f.<init>(android.content.Context, android.app.Activity, io.sentry.internal.debugmeta.c, G2.b, G2.e):void");
    }

    public final C.c a() {
        C.c cVar = new C.c(3, false);
        Set emptySet = Collections.emptySet();
        if (((u.f) cVar.f463b) == null) {
            cVar.f463b = new u.f(0);
        }
        ((u.f) cVar.f463b).addAll(emptySet);
        Context context = this.f1398a;
        cVar.f465d = context.getClass().getName();
        cVar.f464c = context.getPackageName();
        return cVar;
    }

    public final C0939p b(g gVar, int i6) {
        D.h(gVar, "Listener key cannot be null.");
        e eVar = this.f1405h;
        eVar.getClass();
        C0933j jVar = new C0933j();
        eVar.f(jVar, i6, this);
        v vVar = new v(new z(gVar, jVar), eVar.f1913i.get(), this);
        S2.e eVar2 = eVar.f1917n;
        eVar2.sendMessage(eVar2.obtainMessage(13, vVar));
        return jVar.f16151a;
    }

    public final C0939p c(int i6, h hVar) {
        C0933j jVar = new C0933j();
        e eVar = this.f1405h;
        eVar.getClass();
        eVar.f(jVar, hVar.f1425c, this);
        v vVar = new v(new A(i6, hVar, jVar, this.f1404g), eVar.f1913i.get(), this);
        S2.e eVar2 = eVar.f1917n;
        eVar2.sendMessage(eVar2.obtainMessage(4, vVar));
        return jVar.f16151a;
    }
}
