package O2;

import L8.h;
import O3.b;
import O3.e;
import O3.f;
import P3.c;
import X0.w;
import a8.C0272b;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Rect;
import android.hardware.Camera;
import android.os.Build;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import b3.C0334A;
import c1.C0432a;
import com.google.android.gms.internal.measurement.C0532d;
import com.google.android.gms.internal.measurement.C0537e;
import com.google.android.gms.internal.measurement.C0547g;
import com.google.android.gms.internal.measurement.C0567k;
import com.google.android.gms.internal.measurement.C0572l;
import com.google.android.gms.internal.measurement.C0582n;
import com.google.android.gms.internal.measurement.C0597q;
import com.google.android.gms.internal.measurement.C0626w;
import com.google.android.gms.internal.measurement.r;
import e8.C0879a;
import e8.C0880b;
import e8.C0881c;
import f8.C0966w;
import io.fotoapparat.view.CameraView;
import io.sentry.android.replay.A;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.k;
import l1.C1393f;
import o7.C1510b;
import y1.C1868e;

public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static Context f4477a = null;

    /* renamed from: b  reason: collision with root package name */
    public static Boolean f4478b = null;

    /* renamed from: c  reason: collision with root package name */
    public static boolean f4479c = true;

    public static long a(boolean z9, int i6, C0432a aVar, long j, long j5, int i9, boolean z10, long j9, long j10, long j11, long j12) {
        long j13;
        long j14;
        int i10 = i6;
        C0432a aVar2 = aVar;
        long j15 = j;
        k.f(aVar, "backoffPolicy");
        if (j12 != Long.MAX_VALUE && z10) {
            if (i9 != 0) {
                long j16 = 900000 + j5;
                if (j12 < j16) {
                    return j16;
                }
            }
            return j12;
        } else if (z9) {
            if (aVar2 == C0432a.f9001b) {
                j14 = ((long) i10) * j15;
            } else {
                j14 = (long) Math.scalb((float) j15, i10 - 1);
            }
            if (j14 > 18000000) {
                j14 = 18000000;
            }
            return j14 + j5;
        } else if (z10) {
            if (i9 == 0) {
                j13 = j5 + j9;
            } else {
                j13 = j5 + j11;
            }
            if (j10 == j11 || i9 != 0) {
                return j13;
            }
            return (j11 - j10) + j13;
        } else if (j5 == -1) {
            return Long.MAX_VALUE;
        } else {
            return j5 + j9;
        }
    }

    public static int b(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static e c(Context context) {
        C1868e eVar;
        synchronized (b.class) {
            try {
                if (b.f4485a == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        context = applicationContext;
                    }
                    b.f4485a = new C1868e(new f(context, false));
                }
                eVar = b.f4485a;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return (e) ((c) eVar.f24377b).a();
    }

    public static final long d(long j) {
        long j5 = (j << 1) + 1;
        int i6 = C0879a.f15903d;
        int i9 = C0880b.f15905a;
        return j5;
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [H7.d, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v7, types: [H7.d, java.lang.Object] */
    public static final Window e(View view) {
        Field field;
        k.f(view, "<this>");
        Object obj = A.f18636a;
        View rootView = view.getRootView();
        k.e(rootView, "rootView");
        Class cls = (Class) A.f18636a.getValue();
        if (cls == null || !cls.isInstance(rootView) || (field = (Field) A.f18637b.getValue()) == null) {
            return null;
        }
        Object obj2 = field.get(rootView);
        k.d(obj2, "null cannot be cast to non-null type android.view.Window");
        return (Window) obj2;
    }

    public static SharedPreferences f(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return context.getSharedPreferences("com.google.firebase.messaging", 0);
    }

    public static T0.c g(h hVar, SQLiteDatabase sQLiteDatabase) {
        k.f(hVar, "refHolder");
        T0.c cVar = (T0.c) hVar.f3856b;
        if (cVar != null && cVar.f5421a.equals(sQLiteDatabase)) {
            return cVar;
        }
        T0.c cVar2 = new T0.c(sQLiteDatabase);
        hVar.f3856b = cVar2;
        return cVar2;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(4:18|19|20|21) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:20:0x0040 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized boolean h(android.content.Context r4) {
        /*
            java.lang.Class<O2.a> r0 = O2.a.class
            monitor-enter(r0)
            android.content.Context r1 = r4.getApplicationContext()     // Catch:{ all -> 0x0018 }
            android.content.Context r2 = f4477a     // Catch:{ all -> 0x0018 }
            if (r2 == 0) goto L_0x001a
            java.lang.Boolean r3 = f4478b     // Catch:{ all -> 0x0018 }
            if (r3 == 0) goto L_0x001a
            if (r2 == r1) goto L_0x0012
            goto L_0x001a
        L_0x0012:
            boolean r4 = r3.booleanValue()     // Catch:{ all -> 0x0018 }
            monitor-exit(r0)
            return r4
        L_0x0018:
            r4 = move-exception
            goto L_0x004e
        L_0x001a:
            r2 = 0
            f4478b = r2     // Catch:{ all -> 0x0018 }
            boolean r2 = M2.b.b()     // Catch:{ all -> 0x0018 }
            if (r2 == 0) goto L_0x0032
            android.content.pm.PackageManager r4 = r1.getPackageManager()     // Catch:{ all -> 0x0018 }
            boolean r4 = r4.isInstantApp()     // Catch:{ all -> 0x0018 }
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)     // Catch:{ all -> 0x0018 }
            f4478b = r4     // Catch:{ all -> 0x0018 }
            goto L_0x0044
        L_0x0032:
            java.lang.ClassLoader r4 = r4.getClassLoader()     // Catch:{ ClassNotFoundException -> 0x0040 }
            java.lang.String r2 = "com.google.android.instantapps.supervisor.InstantAppsRuntime"
            r4.loadClass(r2)     // Catch:{ ClassNotFoundException -> 0x0040 }
            java.lang.Boolean r4 = java.lang.Boolean.TRUE     // Catch:{ ClassNotFoundException -> 0x0040 }
            f4478b = r4     // Catch:{ ClassNotFoundException -> 0x0040 }
            goto L_0x0044
        L_0x0040:
            java.lang.Boolean r4 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0018 }
            f4478b = r4     // Catch:{ all -> 0x0018 }
        L_0x0044:
            f4477a = r1     // Catch:{ all -> 0x0018 }
            java.lang.Boolean r4 = f4478b     // Catch:{ all -> 0x0018 }
            boolean r4 = r4.booleanValue()     // Catch:{ all -> 0x0018 }
            monitor-exit(r0)
            return r4
        L_0x004e:
            monitor-exit(r0)     // Catch:{ all -> 0x0018 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: O2.a.h(android.content.Context):boolean");
    }

    public static final void i(CameraView cameraView, Rect rect) {
        Iterator it = C1393f.x(0, cameraView.getChildCount()).iterator();
        while (((C0272b) it).f6753c) {
            cameraView.getChildAt(((C0272b) it).a()).layout(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:114:0x00f8 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00e3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static q8.C1641g j(q8.C1654t r25) {
        /*
            r0 = r25
            java.lang.String r2 = "headers"
            kotlin.jvm.internal.k.f(r0, r2)
            int r2 = r25.size()
            r6 = 0
            r7 = 1
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = -1
            r12 = -1
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = -1
            r17 = -1
            r18 = 0
            r19 = 0
            r20 = 0
        L_0x001f:
            if (r6 >= r2) goto L_0x01ee
            java.lang.String r3 = r0.b(r6)
            java.lang.String r5 = r0.f(r6)
            java.lang.String r4 = "Cache-Control"
            boolean r4 = r3.equalsIgnoreCase(r4)
            if (r4 == 0) goto L_0x0037
            if (r8 == 0) goto L_0x0035
        L_0x0033:
            r7 = 0
            goto L_0x0040
        L_0x0035:
            r8 = r5
            goto L_0x0040
        L_0x0037:
            java.lang.String r4 = "Pragma"
            boolean r3 = r3.equalsIgnoreCase(r4)
            if (r3 == 0) goto L_0x01e4
            goto L_0x0033
        L_0x0040:
            r3 = 0
        L_0x0041:
            int r4 = r5.length()
            if (r3 >= r4) goto L_0x01dd
            int r4 = r5.length()
            r1 = r3
        L_0x004c:
            if (r1 >= r4) goto L_0x0064
            char r0 = r5.charAt(r1)
            r22 = r2
            java.lang.String r2 = "=,;"
            boolean r0 = d8.l.E(r2, r0)
            if (r0 == 0) goto L_0x005d
            goto L_0x006a
        L_0x005d:
            r0 = 1
            int r1 = r1 + r0
            r0 = r25
            r2 = r22
            goto L_0x004c
        L_0x0064:
            r22 = r2
            int r1 = r5.length()
        L_0x006a:
            java.lang.String r0 = r5.substring(r3, r1)
            java.lang.String r2 = "substring(...)"
            kotlin.jvm.internal.k.e(r0, r2)
            java.lang.CharSequence r0 = d8.l.e0(r0)
            java.lang.String r0 = r0.toString()
            int r3 = r5.length()
            if (r1 == r3) goto L_0x0091
            char r3 = r5.charAt(r1)
            r4 = 44
            if (r3 == r4) goto L_0x0091
            char r3 = r5.charAt(r1)
            r4 = 59
            if (r3 != r4) goto L_0x0096
        L_0x0091:
            r23 = r7
            r3 = 1
            goto L_0x010d
        L_0x0096:
            r3 = 1
            int r1 = r1 + r3
            byte[] r3 = r8.C1681c.f22883a
            int r3 = r5.length()
        L_0x009e:
            if (r1 >= r3) goto L_0x00b5
            char r4 = r5.charAt(r1)
            r23 = r3
            r3 = 32
            if (r4 == r3) goto L_0x00b0
            r3 = 9
            if (r4 == r3) goto L_0x00b0
            r3 = 1
            goto L_0x00ba
        L_0x00b0:
            r3 = 1
            int r1 = r1 + r3
            r3 = r23
            goto L_0x009e
        L_0x00b5:
            r3 = 1
            int r1 = r5.length()
        L_0x00ba:
            int r4 = r5.length()
            if (r1 >= r4) goto L_0x00da
            char r4 = r5.charAt(r1)
            r23 = r7
            r7 = 34
            if (r4 != r7) goto L_0x00dc
            int r1 = r1 + r3
            r4 = 4
            int r4 = d8.l.K(r5, r7, r1, r4)
            java.lang.String r1 = r5.substring(r1, r4)
            kotlin.jvm.internal.k.e(r1, r2)
            int r4 = r4 + r3
        L_0x00d8:
            r3 = r4
            goto L_0x0110
        L_0x00da:
            r23 = r7
        L_0x00dc:
            int r3 = r5.length()
            r4 = r1
        L_0x00e1:
            if (r4 >= r3) goto L_0x00f8
            char r7 = r5.charAt(r4)
            r24 = r3
            java.lang.String r3 = ",;"
            boolean r3 = d8.l.E(r3, r7)
            if (r3 == 0) goto L_0x00f3
            r3 = 1
            goto L_0x00fd
        L_0x00f3:
            r3 = 1
            int r4 = r4 + r3
            r3 = r24
            goto L_0x00e1
        L_0x00f8:
            r3 = 1
            int r4 = r5.length()
        L_0x00fd:
            java.lang.String r1 = r5.substring(r1, r4)
            kotlin.jvm.internal.k.e(r1, r2)
            java.lang.CharSequence r1 = d8.l.e0(r1)
            java.lang.String r1 = r1.toString()
            goto L_0x00d8
        L_0x010d:
            int r1 = r1 + r3
            r3 = r1
            r1 = 0
        L_0x0110:
            java.lang.String r2 = "no-cache"
            boolean r2 = r2.equalsIgnoreCase(r0)
            if (r2 == 0) goto L_0x0121
            r0 = r25
            r2 = r22
            r7 = r23
            r9 = 1
            goto L_0x0041
        L_0x0121:
            java.lang.String r2 = "no-store"
            boolean r2 = r2.equalsIgnoreCase(r0)
            if (r2 == 0) goto L_0x0132
            r0 = r25
            r2 = r22
            r7 = r23
            r10 = 1
            goto L_0x0041
        L_0x0132:
            java.lang.String r2 = "max-age"
            boolean r2 = r2.equalsIgnoreCase(r0)
            if (r2 == 0) goto L_0x0147
            r2 = -1
            int r11 = r8.C1681c.o(r2, r1)
        L_0x013f:
            r0 = r25
            r2 = r22
            r7 = r23
            goto L_0x0041
        L_0x0147:
            r2 = -1
            java.lang.String r4 = "s-maxage"
            boolean r4 = r4.equalsIgnoreCase(r0)
            if (r4 == 0) goto L_0x0155
            int r12 = r8.C1681c.o(r2, r1)
            goto L_0x013f
        L_0x0155:
            java.lang.String r2 = "private"
            boolean r2 = r2.equalsIgnoreCase(r0)
            if (r2 == 0) goto L_0x0166
            r0 = r25
            r2 = r22
            r7 = r23
            r13 = 1
            goto L_0x0041
        L_0x0166:
            java.lang.String r2 = "public"
            boolean r2 = r2.equalsIgnoreCase(r0)
            if (r2 == 0) goto L_0x0177
            r0 = r25
            r2 = r22
            r7 = r23
            r14 = 1
            goto L_0x0041
        L_0x0177:
            java.lang.String r2 = "must-revalidate"
            boolean r2 = r2.equalsIgnoreCase(r0)
            if (r2 == 0) goto L_0x0188
            r0 = r25
            r2 = r22
            r7 = r23
            r15 = 1
            goto L_0x0041
        L_0x0188:
            java.lang.String r2 = "max-stale"
            boolean r2 = r2.equalsIgnoreCase(r0)
            if (r2 == 0) goto L_0x0198
            r0 = 2147483647(0x7fffffff, float:NaN)
            int r16 = r8.C1681c.o(r0, r1)
            goto L_0x013f
        L_0x0198:
            java.lang.String r2 = "min-fresh"
            boolean r2 = r2.equalsIgnoreCase(r0)
            if (r2 == 0) goto L_0x01a6
            r2 = -1
            int r17 = r8.C1681c.o(r2, r1)
            goto L_0x013f
        L_0x01a6:
            r2 = -1
            java.lang.String r1 = "only-if-cached"
            boolean r1 = r1.equalsIgnoreCase(r0)
            if (r1 == 0) goto L_0x01b9
            r0 = r25
            r2 = r22
            r7 = r23
            r18 = 1
            goto L_0x0041
        L_0x01b9:
            java.lang.String r1 = "no-transform"
            boolean r1 = r1.equalsIgnoreCase(r0)
            if (r1 == 0) goto L_0x01cb
            r0 = r25
            r2 = r22
            r7 = r23
            r19 = 1
            goto L_0x0041
        L_0x01cb:
            java.lang.String r1 = "immutable"
            boolean r0 = r1.equalsIgnoreCase(r0)
            if (r0 == 0) goto L_0x013f
            r0 = r25
            r2 = r22
            r7 = r23
            r20 = 1
            goto L_0x0041
        L_0x01dd:
            r22 = r2
            r23 = r7
        L_0x01e1:
            r2 = -1
            r0 = 1
            goto L_0x01e7
        L_0x01e4:
            r22 = r2
            goto L_0x01e1
        L_0x01e7:
            int r6 = r6 + r0
            r0 = r25
            r2 = r22
            goto L_0x001f
        L_0x01ee:
            if (r7 != 0) goto L_0x01f3
            r21 = 0
            goto L_0x01f5
        L_0x01f3:
            r21 = r8
        L_0x01f5:
            q8.g r0 = new q8.g
            r8 = r0
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: O2.a.j(q8.t):q8.g");
    }

    public static final void k(o7.e eVar, C1510b bVar) {
        k.g(eVar, "receiver$0");
        k.g(bVar, "cameraDevice");
        bVar.j.getClass();
        C0334A.h();
        Camera camera = bVar.f21334e;
        if (camera != null) {
            camera.stopPreview();
            C0334A.h();
            Surface surface = bVar.f21333d;
            if (surface != null) {
                surface.release();
                Camera camera2 = bVar.f21334e;
                if (camera2 != null) {
                    camera2.release();
                    eVar.f21349c = C0966w.a();
                    return;
                }
                k.m("camera");
                throw null;
            }
            k.m("surface");
            throw null;
        }
        k.m("camera");
        throw null;
    }

    public static void l(ViewGroup viewGroup, boolean z9) {
        if (Build.VERSION.SDK_INT >= 29) {
            w.b(viewGroup, z9);
        } else if (f4479c) {
            try {
                w.b(viewGroup, z9);
            } catch (NoSuchMethodError unused) {
                f4479c = false;
            }
        }
    }

    public static final long m(int i6, C0881c cVar) {
        k.f(cVar, "unit");
        if (cVar.compareTo(C0881c.SECONDS) > 0) {
            return n((long) i6, cVar);
        }
        long h5 = b.h((long) i6, cVar, C0881c.NANOSECONDS) << 1;
        int i9 = C0879a.f15903d;
        int i10 = C0880b.f15905a;
        return h5;
    }

    public static final long n(long j, C0881c cVar) {
        k.f(cVar, "unit");
        C0881c cVar2 = C0881c.NANOSECONDS;
        long h5 = b.h(4611686018426999999L, cVar2, cVar);
        if ((-h5) > j || j > h5) {
            C0881c cVar3 = C0881c.MILLISECONDS;
            k.f(cVar3, "targetUnit");
            return d(C1393f.f(cVar3.f15913a.convert(j, cVar.f15913a), -4611686018427387903L, 4611686018427387903L));
        }
        long h9 = b.h(j, cVar, cVar2) << 1;
        int i6 = C0879a.f15903d;
        int i9 = C0880b.f15905a;
        return h9;
    }

    public static void o(String str, int i6, List list) {
        if (list.size() != i6) {
            int size = list.size();
            throw new IllegalArgumentException(str + " operation requires " + i6 + " parameters found " + size);
        }
    }

    public static void p(String str, int i6, List list) {
        if (list.size() < i6) {
            int size = list.size();
            throw new IllegalArgumentException(str + " operation requires at least " + i6 + " parameters found " + size);
        }
    }

    public static void q(String str, int i6, ArrayList arrayList) {
        if (arrayList.size() > i6) {
            int size = arrayList.size();
            throw new IllegalArgumentException(str + " operation requires at most " + i6 + " parameters found " + size);
        }
    }

    public static boolean r(C0582n nVar) {
        if (nVar == null) {
            return false;
        }
        Double c9 = nVar.c();
        if (c9.isNaN() || c9.doubleValue() < 0.0d || !c9.equals(Double.valueOf(Math.floor(c9.doubleValue())))) {
            return false;
        }
        return true;
    }

    public static C0626w s(String str) {
        C0626w wVar = null;
        if (str != null && !str.isEmpty()) {
            wVar = (C0626w) C0626w.f13661A0.get(Integer.valueOf(Integer.parseInt(str)));
        }
        if (wVar != null) {
            return wVar;
        }
        throw new IllegalArgumentException(A1.c.j("Unsupported commandId ", str));
    }

    public static boolean t(C0582n nVar, C0582n nVar2) {
        if (!nVar.getClass().equals(nVar2.getClass())) {
            return false;
        }
        if ((nVar instanceof r) || (nVar instanceof C0572l)) {
            return true;
        }
        if (nVar instanceof C0547g) {
            if (Double.isNaN(nVar.c().doubleValue()) || Double.isNaN(nVar2.c().doubleValue())) {
                return false;
            }
            return nVar.c().equals(nVar2.c());
        } else if (nVar instanceof C0597q) {
            return nVar.b().equals(nVar2.b());
        } else {
            if (nVar instanceof C0537e) {
                return nVar.a().equals(nVar2.a());
            }
            if (nVar == nVar2) {
                return true;
            }
            return false;
        }
    }

    public static int u(double d9) {
        int i6;
        int i9;
        if (Double.isNaN(d9) || Double.isInfinite(d9) || d9 == 0.0d) {
            return 0;
        }
        if (i6 > 0) {
            i9 = 1;
        } else {
            i9 = -1;
        }
        return (int) ((long) ((((double) i9) * Math.floor(Math.abs(d9))) % 4.294967296E9d));
    }

    public static double v(double d9) {
        int i6;
        int i9;
        if (Double.isNaN(d9)) {
            return 0.0d;
        }
        if (Double.isInfinite(d9) || d9 == 0.0d || i6 == 0) {
            return d9;
        }
        if (i6 > 0) {
            i9 = 1;
        } else {
            i9 = -1;
        }
        return ((double) i9) * Math.floor(Math.abs(d9));
    }

    public static Object w(C0582n nVar) {
        if (C0582n.g0.equals(nVar)) {
            return null;
        }
        if (C0582n.f13587f0.equals(nVar)) {
            return "";
        }
        if (nVar instanceof C0567k) {
            return x((C0567k) nVar);
        }
        if (nVar instanceof C0532d) {
            ArrayList arrayList = new ArrayList();
            C0532d dVar = (C0532d) nVar;
            dVar.getClass();
            int i6 = 0;
            while (i6 < dVar.q()) {
                if (i6 < dVar.q()) {
                    int i9 = i6 + 1;
                    Object w7 = w(dVar.r(i6));
                    if (w7 != null) {
                        arrayList.add(w7);
                    }
                    i6 = i9;
                } else {
                    StringBuilder sb = new StringBuilder(String.valueOf(i6).length() + 21);
                    sb.append("Out of bounds index: ");
                    sb.append(i6);
                    throw new NoSuchElementException(sb.toString());
                }
            }
            return arrayList;
        } else if (!nVar.c().isNaN()) {
            return nVar.c();
        } else {
            return nVar.b();
        }
    }

    public static HashMap x(C0567k kVar) {
        HashMap hashMap = new HashMap();
        Iterator it = new ArrayList(kVar.f13568a.keySet()).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Object w7 = w(kVar.g(str));
            if (w7 != null) {
                hashMap.put(str, w7);
            }
        }
        return hashMap;
    }

    public static void y(I4.w wVar) {
        int u9 = u(wVar.H("runtime.counter").c().doubleValue() + 1.0d);
        if (u9 <= 1000000) {
            wVar.F("runtime.counter", new C0547g(Double.valueOf((double) u9)));
            return;
        }
        throw new IllegalStateException("Instructions allowed exceeded");
    }
}
