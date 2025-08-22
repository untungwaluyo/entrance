package y1;

import C.c;
import H1.b;
import H2.h;
import I0.N;
import I4.w;
import J1.n;
import J1.r;
import L0.e;
import M1.d;
import R8.C0170f;
import R8.C0172h;
import R8.C0175k;
import R8.C0187x;
import S0.g;
import U8.a;
import V.C0204n;
import a.C0252a;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import b3.C0389s0;
import b3.K1;
import b3.O1;
import b3.Y;
import com.facetec.sdk.FaceTecFaceScanResultCallback;
import d7.f;
import e2.C0863a;
import f0.X;
import f3.C0930g;
import f3.C0932i;
import f3.C0934k;
import f3.C0939p;
import h4.m;
import i8.C1127F;
import id.masook.masookpersonal.ui.cuti.riwayat.cuti.RiwayatCutiActivity;
import io.sentry.C1218j0;
import io.sentry.Q1;
import io.sentry.android.core.SentryAndroidOptions;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Objects;
import java.util.Optional;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipInputStream;
import kotlin.jvm.internal.k;
import n4.C1444b;
import p.L0;
import p.a1;
import p1.l;
import p1.z;
import p4.C1586a;
import q8.C1632P;

/* renamed from: y1.e  reason: case insensitive filesystem */
public final class C1868e implements L0, C0204n, C0863a, g, b, C0170f, C0175k, h, O1, f, C0932i, a1, C1218j0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f24376a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f24377b;

    public /* synthetic */ C1868e(Object obj, int i6) {
        this.f24376a = i6;
        this.f24377b = obj;
    }

    public static void g(Object... objArr) {
        k.f(objArr, "args");
        for (C1868e eVar : a.f5786b) {
            Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
            eVar.getClass();
            g(copyOf);
        }
    }

    public static void j(Object... objArr) {
        k.f(objArr, "args");
        for (C1868e eVar : a.f5786b) {
            Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
            eVar.getClass();
            j(copyOf);
        }
    }

    public static void t(Object... objArr) {
        k.f(objArr, "args");
        for (C1868e eVar : a.f5786b) {
            Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
            eVar.getClass();
            t(copyOf);
        }
    }

    public boolean a() {
        return Q1.c().b(((SentryAndroidOptions) this.f24377b).getFatalLogger());
    }

    public void b(String str, String str2, Bundle bundle) {
        boolean isEmpty = TextUtils.isEmpty(str);
        K1 k12 = (K1) this.f24377b;
        if (isEmpty) {
            C0389s0 s0Var = k12.f8246l;
            if (s0Var != null) {
                Y y8 = s0Var.f8737f;
                C0389s0.l(y8);
                y8.f8421g.b(str2, "AppId not known when logging event");
                return;
            }
            return;
        }
        k12.c().v(new N(this, str, str2, bundle));
    }

    public /* synthetic */ void c(Y2.b bVar) {
        ((V2.k) this.f24377b).f5919h.b();
    }

    public Object create() {
        C1444b bVar = (C1444b) this.f24377b;
        return new r((d) bVar.f20835a, (d) bVar.f20836b, (d) bVar.f20837c, (d) bVar.f20838d, (n) bVar.f20839e, (n) bVar.f20840f, (c) bVar.f20841g);
    }

    public void d(long j, long j5) {
        FaceTecFaceScanResultCallback faceTecFaceScanResultCallback = (FaceTecFaceScanResultCallback) ((w) this.f24377b).f2686e;
        k.c(faceTecFaceScanResultCallback);
        faceTecFaceScanResultCallback.uploadProgress(((float) j) / ((float) j5));
    }

    public String e() {
        return ((e) this.f24377b).f3684b;
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x003c A[SYNTHETIC, Splitter:B:22:0x003c] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0045 A[SYNTHETIC, Splitter:B:27:0x0045] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean f(java.lang.Object r5, java.io.File r6, H1.h r7) {
        /*
            r4 = this;
            java.io.InputStream r5 = (java.io.InputStream) r5
            r7 = 65536(0x10000, float:9.18355E-41)
            java.lang.Class<byte[]> r0 = byte[].class
            java.lang.Object r1 = r4.f24377b
            K1.f r1 = (K1.f) r1
            java.lang.Object r7 = r1.d(r7, r0)
            byte[] r7 = (byte[]) r7
            r0 = 0
            r2 = 0
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch:{ IOException -> 0x0034 }
            r3.<init>(r6)     // Catch:{ IOException -> 0x0034 }
        L_0x0017:
            int r6 = r5.read(r7)     // Catch:{ IOException -> 0x0025, all -> 0x0022 }
            r2 = -1
            if (r6 == r2) goto L_0x0027
            r3.write(r7, r0, r6)     // Catch:{ IOException -> 0x0025, all -> 0x0022 }
            goto L_0x0017
        L_0x0022:
            r5 = move-exception
            r2 = r3
            goto L_0x0043
        L_0x0025:
            r2 = r3
            goto L_0x0034
        L_0x0027:
            r3.close()     // Catch:{ IOException -> 0x0025, all -> 0x0022 }
            r3.close()     // Catch:{ IOException -> 0x002d }
        L_0x002d:
            r1.h(r7)
            r0 = 1
            goto L_0x0042
        L_0x0032:
            r5 = move-exception
            goto L_0x0043
        L_0x0034:
            java.lang.String r5 = "StreamEncoder"
            r6 = 3
            android.util.Log.isLoggable(r5, r6)     // Catch:{ all -> 0x0032 }
            if (r2 == 0) goto L_0x003f
            r2.close()     // Catch:{ IOException -> 0x003f }
        L_0x003f:
            r1.h(r7)
        L_0x0042:
            return r0
        L_0x0043:
            if (r2 == 0) goto L_0x0048
            r2.close()     // Catch:{ IOException -> 0x0048 }
        L_0x0048:
            r1.h(r7)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: y1.C1868e.f(java.lang.Object, java.io.File, H1.h):boolean");
    }

    public Object h(C0187x xVar) {
        C0172h hVar = new C0172h(xVar);
        xVar.n0(new C1867d(hVar, 11));
        return hVar;
    }

    public Object k(Object obj) {
        return Optional.ofNullable(((C0175k) this.f24377b).k((C1632P) obj));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0102, code lost:
        r2 = (android.view.ViewGroup.MarginLayoutParams) r2.getLayoutParams();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public androidx.core.view.WindowInsetsCompat l(android.view.View r18, androidx.core.view.WindowInsetsCompat r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r19
            r2 = 2
            java.lang.Object r3 = r0.f24377b
            r4 = 0
            r5 = 1
            int r6 = r0.f24376a
            switch(r6) {
                case 3: goto L_0x018d;
                default: goto L_0x000e;
            }
        L_0x000e:
            int r6 = r19.k()
            i.x r3 = (i.C1097x) r3
            r3.getClass()
            int r7 = r19.k()
            androidx.appcompat.widget.ActionBarContextView r8 = r3.f17405v
            r9 = 8
            if (r8 == 0) goto L_0x0167
            android.view.ViewGroup$LayoutParams r8 = r8.getLayoutParams()
            boolean r8 = r8 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r8 == 0) goto L_0x0167
            androidx.appcompat.widget.ActionBarContextView r8 = r3.f17405v
            android.view.ViewGroup$LayoutParams r8 = r8.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r8 = (android.view.ViewGroup.MarginLayoutParams) r8
            androidx.appcompat.widget.ActionBarContextView r10 = r3.f17405v
            boolean r10 = r10.isShown()
            if (r10 == 0) goto L_0x0155
            android.graphics.Rect r10 = r3.f17398r0
            if (r10 != 0) goto L_0x004b
            android.graphics.Rect r10 = new android.graphics.Rect
            r10.<init>()
            r3.f17398r0 = r10
            android.graphics.Rect r10 = new android.graphics.Rect
            r10.<init>()
            r3.f17400s0 = r10
        L_0x004b:
            android.graphics.Rect r10 = r3.f17398r0
            android.graphics.Rect r11 = r3.f17400s0
            int r12 = r19.i()
            int r13 = r19.k()
            int r14 = r19.j()
            int r15 = r19.h()
            r10.set(r12, r13, r14, r15)
            android.view.ViewGroup r12 = r3.f17363A
            int r13 = android.os.Build.VERSION.SDK_INT
            r14 = 29
            if (r13 < r14) goto L_0x0070
            boolean r2 = p.l1.f21858a
            p.k1.a(r12, r10, r11)
            goto L_0x00a4
        L_0x0070:
            boolean r13 = p.l1.f21858a
            if (r13 != 0) goto L_0x0095
            p.l1.f21858a = r5
            java.lang.Class<android.view.View> r13 = android.view.View.class
            java.lang.String r14 = "computeFitSystemWindows"
            java.lang.Class[] r15 = new java.lang.Class[r2]     // Catch:{ NoSuchMethodException -> 0x0094 }
            java.lang.Class<android.graphics.Rect> r16 = android.graphics.Rect.class
            r15[r4] = r16     // Catch:{ NoSuchMethodException -> 0x0094 }
            r15[r5] = r16     // Catch:{ NoSuchMethodException -> 0x0094 }
            java.lang.reflect.Method r13 = r13.getDeclaredMethod(r14, r15)     // Catch:{ NoSuchMethodException -> 0x0094 }
            p.l1.f21859b = r13     // Catch:{ NoSuchMethodException -> 0x0094 }
            boolean r13 = r13.isAccessible()     // Catch:{ NoSuchMethodException -> 0x0094 }
            if (r13 != 0) goto L_0x0095
            java.lang.reflect.Method r13 = p.l1.f21859b     // Catch:{ NoSuchMethodException -> 0x0094 }
            r13.setAccessible(r5)     // Catch:{ NoSuchMethodException -> 0x0094 }
            goto L_0x0095
        L_0x0094:
        L_0x0095:
            java.lang.reflect.Method r13 = p.l1.f21859b
            if (r13 == 0) goto L_0x00a4
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch:{ Exception -> 0x00a3 }
            r2[r4] = r10     // Catch:{ Exception -> 0x00a3 }
            r2[r5] = r11     // Catch:{ Exception -> 0x00a3 }
            r13.invoke(r12, r2)     // Catch:{ Exception -> 0x00a3 }
            goto L_0x00a4
        L_0x00a3:
        L_0x00a4:
            int r2 = r10.top
            int r11 = r10.left
            int r10 = r10.right
            android.view.ViewGroup r12 = r3.f17363A
            androidx.core.view.WindowInsetsCompat r12 = androidx.core.view.ViewCompat.z(r12)
            if (r12 != 0) goto L_0x00b4
            r13 = 0
            goto L_0x00b8
        L_0x00b4:
            int r13 = r12.i()
        L_0x00b8:
            if (r12 != 0) goto L_0x00bc
            r12 = 0
            goto L_0x00c0
        L_0x00bc:
            int r12 = r12.j()
        L_0x00c0:
            int r14 = r8.topMargin
            if (r14 != r2) goto L_0x00cf
            int r14 = r8.leftMargin
            if (r14 != r11) goto L_0x00cf
            int r14 = r8.rightMargin
            if (r14 == r10) goto L_0x00cd
            goto L_0x00cf
        L_0x00cd:
            r10 = 0
            goto L_0x00d6
        L_0x00cf:
            r8.topMargin = r2
            r8.leftMargin = r11
            r8.rightMargin = r10
            r10 = 1
        L_0x00d6:
            android.content.Context r11 = r3.f17388k
            if (r2 <= 0) goto L_0x00fe
            android.view.View r2 = r3.f17365C
            if (r2 != 0) goto L_0x00fe
            android.view.View r2 = new android.view.View
            r2.<init>(r11)
            r3.f17365C = r2
            r2.setVisibility(r9)
            android.widget.FrameLayout$LayoutParams r2 = new android.widget.FrameLayout$LayoutParams
            int r14 = r8.topMargin
            r15 = 51
            r9 = -1
            r2.<init>(r9, r14, r15)
            r2.leftMargin = r13
            r2.rightMargin = r12
            android.view.ViewGroup r12 = r3.f17363A
            android.view.View r13 = r3.f17365C
            r12.addView(r13, r9, r2)
            goto L_0x0121
        L_0x00fe:
            android.view.View r2 = r3.f17365C
            if (r2 == 0) goto L_0x0121
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            int r9 = r2.height
            int r14 = r8.topMargin
            if (r9 != r14) goto L_0x0116
            int r9 = r2.leftMargin
            if (r9 != r13) goto L_0x0116
            int r9 = r2.rightMargin
            if (r9 == r12) goto L_0x0121
        L_0x0116:
            r2.height = r14
            r2.leftMargin = r13
            r2.rightMargin = r12
            android.view.View r9 = r3.f17365C
            r9.setLayoutParams(r2)
        L_0x0121:
            android.view.View r2 = r3.f17365C
            if (r2 == 0) goto L_0x0126
            goto L_0x0127
        L_0x0126:
            r5 = 0
        L_0x0127:
            if (r5 == 0) goto L_0x014b
            int r2 = r2.getVisibility()
            if (r2 == 0) goto L_0x014b
            android.view.View r2 = r3.f17365C
            int r9 = androidx.core.view.ViewCompat.C(r2)
            r9 = r9 & 8192(0x2000, float:1.14794E-41)
            if (r9 == 0) goto L_0x0141
            r9 = 2131034119(0x7f050007, float:1.7678747E38)
            int r9 = K.e.c(r11, r9)
            goto L_0x0148
        L_0x0141:
            r9 = 2131034118(0x7f050006, float:1.7678745E38)
            int r9 = K.e.c(r11, r9)
        L_0x0148:
            r2.setBackgroundColor(r9)
        L_0x014b:
            boolean r2 = r3.f17370H
            if (r2 != 0) goto L_0x0152
            if (r5 == 0) goto L_0x0152
            r7 = 0
        L_0x0152:
            r2 = r5
            r5 = r10
            goto L_0x015f
        L_0x0155:
            int r2 = r8.topMargin
            if (r2 == 0) goto L_0x015d
            r8.topMargin = r4
            r2 = 0
            goto L_0x015f
        L_0x015d:
            r2 = 0
            r5 = 0
        L_0x015f:
            if (r5 == 0) goto L_0x0168
            androidx.appcompat.widget.ActionBarContextView r5 = r3.f17405v
            r5.setLayoutParams(r8)
            goto L_0x0168
        L_0x0167:
            r2 = 0
        L_0x0168:
            android.view.View r3 = r3.f17365C
            if (r3 == 0) goto L_0x0174
            if (r2 == 0) goto L_0x016f
            goto L_0x0171
        L_0x016f:
            r4 = 8
        L_0x0171:
            r3.setVisibility(r4)
        L_0x0174:
            if (r6 == r7) goto L_0x0186
            int r2 = r19.i()
            int r3 = r19.j()
            int r4 = r19.h()
            androidx.core.view.WindowInsetsCompat r1 = r1.p(r2, r7, r3, r4)
        L_0x0186:
            r2 = r18
            androidx.core.view.WindowInsetsCompat r1 = androidx.core.view.ViewCompat.P(r2, r1)
            return r1
        L_0x018d:
            androidx.coordinatorlayout.widget.CoordinatorLayout r3 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r3
            androidx.core.view.WindowInsetsCompat r2 = r3.f7193n
            boolean r2 = java.util.Objects.equals(r2, r1)
            if (r2 != 0) goto L_0x01e1
            r3.f7193n = r1
            if (r1 == 0) goto L_0x01a3
            int r2 = r19.k()
            if (r2 <= 0) goto L_0x01a3
            r2 = 1
            goto L_0x01a4
        L_0x01a3:
            r2 = 0
        L_0x01a4:
            r3.f7194o = r2
            if (r2 != 0) goto L_0x01b0
            android.graphics.drawable.Drawable r2 = r3.getBackground()
            if (r2 != 0) goto L_0x01b0
            r2 = 1
            goto L_0x01b1
        L_0x01b0:
            r2 = 0
        L_0x01b1:
            r3.setWillNotDraw(r2)
            boolean r2 = r19.o()
            if (r2 == 0) goto L_0x01bb
            goto L_0x01de
        L_0x01bb:
            int r2 = r3.getChildCount()
        L_0x01bf:
            if (r4 >= r2) goto L_0x01de
            android.view.View r6 = r3.getChildAt(r4)
            boolean r7 = androidx.core.view.ViewCompat.p(r6)
            if (r7 == 0) goto L_0x01dc
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            G.e r6 = (G.e) r6
            G.b r6 = r6.f1360a
            if (r6 == 0) goto L_0x01dc
            boolean r6 = r19.o()
            if (r6 == 0) goto L_0x01dc
            goto L_0x01de
        L_0x01dc:
            int r4 = r4 + r5
            goto L_0x01bf
        L_0x01de:
            r3.requestLayout()
        L_0x01e1:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: y1.C1868e.l(android.view.View, androidx.core.view.WindowInsetsCompat):androidx.core.view.WindowInsetsCompat");
    }

    public Type m() {
        return (Type) this.f24377b;
    }

    public z n(Context context, String str, InputStream inputStream, String str2, String str3) {
        z zVar;
        C1866c cVar;
        z g5;
        if (str2 == null) {
            str2 = "application/json";
        }
        boolean contains = str2.contains("application/zip");
        C1867d dVar = (C1867d) this.f24377b;
        if (contains || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            B1.c.a();
            C1866c cVar2 = C1866c.ZIP;
            if (str3 != null) {
                g5 = l.g(context, new ZipInputStream(new FileInputStream(dVar.G(str, inputStream, cVar2))), str);
            } else {
                g5 = l.g(context, new ZipInputStream(inputStream), (String) null);
            }
            zVar = g5;
            cVar = cVar2;
        } else if (str2.contains("application/gzip") || str2.contains("application/x-gzip") || str.split("\\?")[0].endsWith(".tgs")) {
            B1.c.a();
            cVar = C1866c.GZIP;
            if (str3 != null) {
                zVar = l.d(new GZIPInputStream(new FileInputStream(dVar.G(str, inputStream, cVar))), str);
            } else {
                zVar = l.d(new GZIPInputStream(inputStream), (String) null);
            }
        } else {
            B1.c.a();
            cVar = C1866c.JSON;
            if (str3 != null) {
                zVar = l.d(new FileInputStream(dVar.G(str, inputStream, cVar).getAbsolutePath()), str);
            } else {
                zVar = l.d(inputStream, (String) null);
            }
        }
        if (!(str3 == null || zVar.f22134a == null)) {
            File file = new File(dVar.D(), C1867d.u(str, cVar, true));
            File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
            boolean renameTo = file.renameTo(file2);
            file2.toString();
            B1.c.a();
            if (!renameTo) {
                B1.c.b("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + ".");
            }
        }
        return zVar;
    }

    public C0939p o(Object obj) {
        if (((C1586a) obj) == null) {
            return C0252a.q((Object) null);
        }
        m mVar = ((h4.k) this.f24377b).f16959e;
        return C0252a.C(Arrays.asList(new C0939p[]{m.a(mVar), mVar.f16975m.q(mVar.f16968e.f17438a, (String) null)}));
    }

    public boolean onQueryTextChange(String str) {
        RiwayatCutiActivity riwayatCutiActivity = (RiwayatCutiActivity) this.f24377b;
        riwayatCutiActivity.r().m(str, riwayatCutiActivity.f17767E);
        return true;
    }

    public boolean onQueryTextSubmit(String str) {
        RiwayatCutiActivity riwayatCutiActivity = (RiwayatCutiActivity) this.f24377b;
        riwayatCutiActivity.r().m(str, riwayatCutiActivity.f17767E);
        return true;
    }

    public void p(S0.f fVar) {
        e eVar = (e) this.f24377b;
        int length = eVar.f3676d.length;
        for (int i6 = 1; i6 < length; i6++) {
            int i9 = eVar.f3676d[i6];
            if (i9 == 1) {
                fVar.l(i6, eVar.f3677e[i6]);
            } else if (i9 == 2) {
                fVar.j(i6, eVar.f3678f[i6]);
            } else if (i9 == 3) {
                String str = eVar.f3679g[i6];
                k.c(str);
                fVar.g(i6, str);
            } else if (i9 == 4) {
                byte[] bArr = eVar.f3680h[i6];
                k.c(bArr);
                fVar.B(bArr, i6);
            } else if (i9 == 5) {
                fVar.i(i6);
            }
        }
    }

    public X q() {
        return (X) ((C1127F) this.f24377b).h();
    }

    public void r(C0930g gVar) {
        L8.h hVar = new L8.h((Object) gVar, 28);
        ((C0939p) this.f24377b).d(C0934k.f16152a, hVar);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: f0.X} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: f0.X} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: f0.X} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: f0.X} */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0027, code lost:
        if (r6.f16023a > r2.f16023a) goto L_0x0029;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0036  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void s(f0.X r6) {
        /*
            r5 = this;
            java.lang.String r0 = "newState"
            kotlin.jvm.internal.k.f(r6, r0)
        L_0x0005:
            java.lang.Object r0 = r5.f24377b
            i8.F r0 = (i8.C1127F) r0
            java.lang.Object r1 = r0.h()
            r2 = r1
            f0.X r2 = (f0.X) r2
            boolean r3 = r2 instanceof f0.P
            if (r3 == 0) goto L_0x0016
            r3 = 1
            goto L_0x001c
        L_0x0016:
            f0.Y r3 = f0.Y.f16024b
            boolean r3 = kotlin.jvm.internal.k.a(r2, r3)
        L_0x001c:
            if (r3 == 0) goto L_0x001f
            goto L_0x0029
        L_0x001f:
            boolean r3 = r2 instanceof f0.C0896c
            if (r3 == 0) goto L_0x002b
            int r3 = r2.f16023a
            int r4 = r6.f16023a
            if (r4 <= r3) goto L_0x002f
        L_0x0029:
            r2 = r6
            goto L_0x002f
        L_0x002b:
            boolean r3 = r2 instanceof f0.N
            if (r3 == 0) goto L_0x003e
        L_0x002f:
            k8.u r3 = j8.C1305c.f19737b
            if (r1 != 0) goto L_0x0034
            r1 = r3
        L_0x0034:
            if (r2 != 0) goto L_0x0037
            r2 = r3
        L_0x0037:
            boolean r0 = r0.i(r1, r2)
            if (r0 == 0) goto L_0x0005
            return
        L_0x003e:
            A1.a r6 = new A1.a
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: y1.C1868e.s(f0.X):void");
    }

    public /* synthetic */ C1868e(Object obj, Object obj2, int i6) {
        this.f24376a = i6;
        this.f24377b = obj;
    }

    public /* synthetic */ C1868e(O3.f fVar) {
        this.f24376a = 12;
        L8.h hVar = new L8.h((Object) fVar, 11);
        this.f24377b = P3.b.b(new K4.c((Object) P3.b.b(new c(P3.b.b(new K5.h((Object) hVar, (Object) P3.b.b(new O3.d(hVar, 1)), 13)), P3.b.b(new O3.d(hVar, 0)), hVar, 9)), 11));
    }

    public C1868e(K1 k12) {
        this.f24376a = 19;
        Objects.requireNonNull(k12);
        this.f24377b = k12;
    }

    public C1868e(int i6) {
        this.f24376a = i6;
        switch (i6) {
            case 22:
                this.f24377b = new C1127F(f0.Y.f16024b);
                return;
            case 23:
                this.f24377b = new C0939p();
                return;
            default:
                this.f24377b = new ThreadLocal();
                return;
        }
    }
}
