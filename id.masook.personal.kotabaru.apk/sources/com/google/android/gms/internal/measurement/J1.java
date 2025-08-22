package com.google.android.gms.internal.measurement;

import A1.c;
import I7.m;
import N7.j;
import S3.b;
import V7.a;
import Y.h;
import Y1.e;
import a8.C0273c;
import android.content.res.Configuration;
import android.database.Cursor;
import android.graphics.Typeface;
import android.os.Build;
import android.support.v4.media.session.i;
import androidx.lifecycle.C;
import c1.C0431C;
import c1.G;
import c1.K;
import com.facebook.stetho.websocket.CloseCodes;
import d8.l;
import d8.s;
import f8.C0952h;
import io.sentry.B0;
import io.sentry.S1;
import io.sentry.U0;
import io.sentry.m2;
import io.sentry.util.f;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.k;
import org.joda.time.DateTimeFieldType;
import org.joda.time.IllegalFieldValueException;
import r8.C1681c;
import v7.C1806a;
import y.C1856h;
import y.C1861m;

public abstract class J1 implements h {

    /* renamed from: a  reason: collision with root package name */
    public static volatile b f13258a = null;

    /* renamed from: b  reason: collision with root package name */
    public static boolean f13259b = false;

    /* renamed from: c  reason: collision with root package name */
    public static Method f13260c = null;

    /* renamed from: d  reason: collision with root package name */
    public static boolean f13261d = false;

    /* renamed from: e  reason: collision with root package name */
    public static Field f13262e;

    public static final Object a(U3.b bVar, j jVar) {
        try {
            if (bVar.isDone()) {
                return C1856h.g(bVar);
            }
            C0952h hVar = new C0952h(1, K.p(jVar));
            bVar.b(new d1.j(bVar, hVar, 1), C1861m.f24364a);
            hVar.w(new B7.b(bVar, 11));
            return hVar.t();
        } catch (ExecutionException e9) {
            Throwable cause = e9.getCause();
            if (cause != null) {
                throw cause;
            }
            NullPointerException nullPointerException = new NullPointerException();
            k.k(nullPointerException, k.class.getName());
            throw nullPointerException;
        }
    }

    public static final void b(e eVar, String str, String str2) {
        k.f(eVar, "<this>");
        k.f(str, "name");
        k.f(str2, "value");
        ArrayList arrayList = eVar.f6456a;
        arrayList.add(str);
        arrayList.add(l.e0(str2).toString());
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v5, resolved type: i8.g[]} */
    /* JADX WARNING: type inference failed for: r10v6, types: [f0.s] */
    /* JADX WARNING: type inference failed for: r10v7, types: [i8.g] */
    /* JADX WARNING: type inference failed for: r2v5, types: [j8.i] */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final K0.l c(androidx.work.impl.WorkDatabase_Impl r8, boolean r9, java.lang.String[] r10, java.util.concurrent.Callable r11) {
        /*
            r0 = 0
            G6.c r1 = new G6.c
            r2 = 3
            r1.<init>(r11, r2)
            I0.n r11 = r8.j()
            int r2 = r10.length
            java.lang.Object[] r10 = java.util.Arrays.copyOf(r10, r2)
            java.lang.String[] r10 = (java.lang.String[]) r10
            java.lang.String r2 = "tables"
            kotlin.jvm.internal.k.f(r10, r2)
            I0.q0 r2 = r11.f2348c
            H7.g r10 = r2.g(r10)
            java.lang.Object r3 = r10.f2047a
            java.lang.String[] r3 = (java.lang.String[]) r3
            java.lang.Object r10 = r10.f2048b
            int[] r10 = (int[]) r10
            java.lang.String r4 = "resolvedTableNames"
            kotlin.jvm.internal.k.f(r3, r4)
            java.lang.String r4 = "tableIds"
            kotlin.jvm.internal.k.f(r10, r4)
            I0.g0 r4 = new I0.g0
            r5 = 0
            r4.<init>(r2, r10, r3, r5)
            f0.s r10 = new f0.s
            r10.<init>(r4)
            I0.v r11 = r11.f2355k
            if (r11 == 0) goto L_0x0045
            I0.q r5 = new I0.q
            i8.B r11 = r11.f2410h
            r5.<init>(r11, r3, r0)
        L_0x0045:
            if (r5 == 0) goto L_0x0062
            r11 = 2
            i8.g[] r11 = new i8.C1136g[r11]
            r11[r0] = r10
            r10 = 1
            r11[r10] = r5
            int r10 = i8.C1151v.f17554a
            I7.k r3 = new I7.k
            r3.<init>(r11, r0)
            j8.i r10 = new j8.i
            L7.j r4 = L7.j.f3822a
            h8.d r6 = h8.d.f17158a
            r5 = -2
            r7 = 1
            r2 = r10
            r2.<init>(r3, r4, r5, r6, r7)
        L_0x0062:
            i8.g r10 = i8.C1124C.d(r10)
            K0.l r11 = new K0.l
            r11.<init>(r10, r8, r9, r1)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.J1.c(androidx.work.impl.WorkDatabase_Impl, boolean, java.lang.String[], java.util.concurrent.Callable):K0.l");
    }

    public static final long d() {
        return Thread.currentThread().getId();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: java.lang.ref.WeakReference} */
    /* JADX WARNING: type inference failed for: r1v5, types: [androidx.core.view.b, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean e(android.view.View r4, android.view.KeyEvent r5) {
        /*
            java.util.WeakHashMap r0 = androidx.core.view.ViewCompat.f7245a
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            r2 = 0
            if (r0 < r1) goto L_0x000b
            goto L_0x0081
        L_0x000b:
            java.util.ArrayList r0 = androidx.core.view.b.f7310d
            r0 = 2131231956(0x7f0804d4, float:1.8080008E38)
            java.lang.Object r1 = r4.getTag(r0)
            androidx.core.view.b r1 = (androidx.core.view.b) r1
            r3 = 0
            if (r1 != 0) goto L_0x0027
            androidx.core.view.b r1 = new androidx.core.view.b
            r1.<init>()
            r1.f7311a = r3
            r1.f7312b = r3
            r1.f7313c = r3
            r4.setTag(r0, r1)
        L_0x0027:
            java.lang.ref.WeakReference r4 = r1.f7313c
            if (r4 == 0) goto L_0x0032
            java.lang.Object r4 = r4.get()
            if (r4 != r5) goto L_0x0032
            goto L_0x0081
        L_0x0032:
            java.lang.ref.WeakReference r4 = new java.lang.ref.WeakReference
            r4.<init>(r5)
            r1.f7313c = r4
            android.util.SparseArray r4 = r1.f7312b
            if (r4 != 0) goto L_0x0044
            android.util.SparseArray r4 = new android.util.SparseArray
            r4.<init>()
            r1.f7312b = r4
        L_0x0044:
            android.util.SparseArray r4 = r1.f7312b
            int r0 = r5.getAction()
            r1 = 1
            if (r0 != r1) goto L_0x0060
            int r0 = r5.getKeyCode()
            int r0 = r4.indexOfKey(r0)
            if (r0 < 0) goto L_0x0060
            java.lang.Object r3 = r4.valueAt(r0)
            java.lang.ref.WeakReference r3 = (java.lang.ref.WeakReference) r3
            r4.removeAt(r0)
        L_0x0060:
            if (r3 != 0) goto L_0x006d
            int r0 = r5.getKeyCode()
            java.lang.Object r4 = r4.get(r0)
            r3 = r4
            java.lang.ref.WeakReference r3 = (java.lang.ref.WeakReference) r3
        L_0x006d:
            if (r3 == 0) goto L_0x0081
            java.lang.Object r4 = r3.get()
            android.view.View r4 = (android.view.View) r4
            if (r4 == 0) goto L_0x0080
            boolean r0 = r4.isAttachedToWindow()
            if (r0 == 0) goto L_0x0080
            androidx.core.view.b.b(r4, r5)
        L_0x0080:
            r2 = 1
        L_0x0081:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.J1.e(android.view.View, android.view.KeyEvent):boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:54:0x00b6  */
    /* JADX WARNING: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean f(V.C0199i r7, android.view.View r8, android.view.Window.Callback r9, android.view.KeyEvent r10) {
        /*
            r0 = 1
            r1 = 0
            if (r7 != 0) goto L_0x0005
            return r1
        L_0x0005:
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 28
            if (r2 < r3) goto L_0x0010
            boolean r7 = r7.d(r10)
            return r7
        L_0x0010:
            boolean r2 = r9 instanceof android.app.Activity
            r3 = 0
            if (r2 == 0) goto L_0x0083
            android.app.Activity r9 = (android.app.Activity) r9
            r9.onUserInteraction()
            android.view.Window r7 = r9.getWindow()
            r8 = 8
            boolean r8 = r7.hasFeature(r8)
            if (r8 == 0) goto L_0x0066
            android.app.ActionBar r8 = r9.getActionBar()
            int r2 = r10.getKeyCode()
            r4 = 82
            if (r2 != r4) goto L_0x0066
            if (r8 == 0) goto L_0x0066
            boolean r2 = f13259b
            if (r2 != 0) goto L_0x004c
            java.lang.Class r2 = r8.getClass()     // Catch:{ NoSuchMethodException -> 0x004a }
            java.lang.String r4 = "onMenuKeyEvent"
            java.lang.Class[] r5 = new java.lang.Class[r0]     // Catch:{ NoSuchMethodException -> 0x004a }
            java.lang.Class<android.view.KeyEvent> r6 = android.view.KeyEvent.class
            r5[r1] = r6     // Catch:{ NoSuchMethodException -> 0x004a }
            java.lang.reflect.Method r2 = r2.getMethod(r4, r5)     // Catch:{ NoSuchMethodException -> 0x004a }
            f13260c = r2     // Catch:{ NoSuchMethodException -> 0x004a }
        L_0x004a:
            f13259b = r0
        L_0x004c:
            java.lang.reflect.Method r2 = f13260c
            if (r2 == 0) goto L_0x0063
            java.lang.Object[] r4 = new java.lang.Object[r0]     // Catch:{ IllegalAccessException | InvocationTargetException -> 0x0062 }
            r4[r1] = r10     // Catch:{ IllegalAccessException | InvocationTargetException -> 0x0062 }
            java.lang.Object r8 = r2.invoke(r8, r4)     // Catch:{ IllegalAccessException | InvocationTargetException -> 0x0062 }
            if (r8 != 0) goto L_0x005b
            goto L_0x0063
        L_0x005b:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch:{ IllegalAccessException | InvocationTargetException -> 0x0062 }
            boolean r1 = r8.booleanValue()     // Catch:{ IllegalAccessException | InvocationTargetException -> 0x0062 }
            goto L_0x0063
        L_0x0062:
        L_0x0063:
            if (r1 == 0) goto L_0x0066
            goto L_0x0082
        L_0x0066:
            boolean r8 = r7.superDispatchKeyEvent(r10)
            if (r8 == 0) goto L_0x006d
            goto L_0x0082
        L_0x006d:
            android.view.View r7 = r7.getDecorView()
            boolean r8 = androidx.core.view.ViewCompat.e(r7, r10)
            if (r8 == 0) goto L_0x0078
            goto L_0x0082
        L_0x0078:
            if (r7 == 0) goto L_0x007e
            android.view.KeyEvent$DispatcherState r3 = r7.getKeyDispatcherState()
        L_0x007e:
            boolean r0 = r10.dispatch(r9, r3, r9)
        L_0x0082:
            return r0
        L_0x0083:
            boolean r2 = r9 instanceof android.app.Dialog
            if (r2 == 0) goto L_0x00d7
            android.app.Dialog r9 = (android.app.Dialog) r9
            boolean r7 = f13261d
            if (r7 != 0) goto L_0x009c
            java.lang.Class<android.app.Dialog> r7 = android.app.Dialog.class
            java.lang.String r8 = "mOnKeyListener"
            java.lang.reflect.Field r7 = r7.getDeclaredField(r8)     // Catch:{ NoSuchFieldException -> 0x009a }
            f13262e = r7     // Catch:{ NoSuchFieldException -> 0x009a }
            r7.setAccessible(r0)     // Catch:{ NoSuchFieldException -> 0x009a }
        L_0x009a:
            f13261d = r0
        L_0x009c:
            java.lang.reflect.Field r7 = f13262e
            if (r7 == 0) goto L_0x00a8
            java.lang.Object r7 = r7.get(r9)     // Catch:{ IllegalAccessException -> 0x00a7 }
            android.content.DialogInterface$OnKeyListener r7 = (android.content.DialogInterface.OnKeyListener) r7     // Catch:{ IllegalAccessException -> 0x00a7 }
            goto L_0x00a9
        L_0x00a7:
        L_0x00a8:
            r7 = r3
        L_0x00a9:
            if (r7 == 0) goto L_0x00b6
            int r8 = r10.getKeyCode()
            boolean r7 = r7.onKey(r9, r8, r10)
            if (r7 == 0) goto L_0x00b6
            goto L_0x00d6
        L_0x00b6:
            android.view.Window r7 = r9.getWindow()
            boolean r8 = r7.superDispatchKeyEvent(r10)
            if (r8 == 0) goto L_0x00c1
            goto L_0x00d6
        L_0x00c1:
            android.view.View r7 = r7.getDecorView()
            boolean r8 = androidx.core.view.ViewCompat.e(r7, r10)
            if (r8 == 0) goto L_0x00cc
            goto L_0x00d6
        L_0x00cc:
            if (r7 == 0) goto L_0x00d2
            android.view.KeyEvent$DispatcherState r3 = r7.getKeyDispatcherState()
        L_0x00d2:
            boolean r0 = r10.dispatch(r9, r3, r9)
        L_0x00d6:
            return r0
        L_0x00d7:
            if (r8 == 0) goto L_0x00df
            boolean r8 = androidx.core.view.ViewCompat.e(r8, r10)
            if (r8 != 0) goto L_0x00e7
        L_0x00df:
            boolean r7 = r7.d(r10)
            if (r7 == 0) goto L_0x00e6
            goto L_0x00e7
        L_0x00e6:
            r0 = 0
        L_0x00e7:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.J1.f(V.i, android.view.View, android.view.Window$Callback, android.view.KeyEvent):boolean");
    }

    public static boolean g(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return obj.equals(obj2);
    }

    public static final int h(Cursor cursor, String str) {
        k.f(cursor, "c");
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        int columnIndex2 = cursor.getColumnIndex("`" + str + '`');
        if (columnIndex2 >= 0) {
            return columnIndex2;
        }
        int i6 = -1;
        if (Build.VERSION.SDK_INT > 25 || str.length() == 0) {
            return -1;
        }
        String[] columnNames = cursor.getColumnNames();
        k.c(columnNames);
        String concat = ".".concat(str);
        String str2 = "." + str + '`';
        int length = columnNames.length;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            if (i9 >= length) {
                break;
            }
            String str3 = columnNames[i9];
            int i11 = i10 + 1;
            if (str3.length() < str.length() + 2 || (!s.v(str3, concat, false) && (str3.charAt(0) != '`' || !s.v(str3, str2, false)))) {
                i9++;
                i10 = i11;
            }
        }
        i6 = i10;
        return i6;
    }

    public static final int i(Cursor cursor, String str) {
        String str2;
        k.f(cursor, "c");
        int h5 = h(cursor, str);
        if (h5 >= 0) {
            return h5;
        }
        try {
            String[] columnNames = cursor.getColumnNames();
            k.e(columnNames, "getColumnNames(...)");
            str2 = m.i0((String) null, 63, columnNames);
        } catch (Exception unused) {
            str2 = "unknown";
        }
        throw new IllegalArgumentException("column '" + str + "' does not exist. Available columns: " + str2);
    }

    public static final void j(String str) {
        k.f(str, "name");
        if (str.length() > 0) {
            int length = str.length();
            for (int i6 = 0; i6 < length; i6++) {
                char charAt = str.charAt(i6);
                if ('!' > charAt || charAt >= 127) {
                    StringBuilder sb = new StringBuilder("Unexpected char 0x");
                    C1806a.a(16);
                    String num = Integer.toString(charAt, 16);
                    k.e(num, "toString(...)");
                    if (num.length() < 2) {
                        num = "0".concat(num);
                    }
                    sb.append(num);
                    sb.append(" at ");
                    sb.append(i6);
                    sb.append(" in header name: ");
                    sb.append(str);
                    throw new IllegalArgumentException(sb.toString().toString());
                }
            }
            return;
        }
        throw new IllegalArgumentException("name is empty");
    }

    public static final void k(String str, String str2) {
        String str3;
        k.f(str, "value");
        k.f(str2, "name");
        int length = str.length();
        int i6 = 0;
        while (i6 < length) {
            char charAt = str.charAt(i6);
            if (charAt == 9 || (' ' <= charAt && charAt < 127)) {
                i6++;
            } else {
                StringBuilder sb = new StringBuilder("Unexpected char 0x");
                C1806a.a(16);
                String num = Integer.toString(charAt, 16);
                k.e(num, "toString(...)");
                if (num.length() < 2) {
                    num = "0".concat(num);
                }
                sb.append(num);
                sb.append(" at ");
                sb.append(i6);
                sb.append(" in ");
                sb.append(str2);
                sb.append(" value");
                if (C1681c.l(str2)) {
                    str3 = "";
                } else {
                    str3 = ": ".concat(str);
                }
                sb.append(str3);
                throw new IllegalArgumentException(sb.toString().toString());
            }
        }
    }

    /* JADX WARNING: type inference failed for: r6v0, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    /* JADX WARNING: type inference failed for: r7v1, types: [java.lang.Object, c1.G] */
    public static final G l(G g5, String str, Executor executor, a aVar) {
        k.f(g5, "tracer");
        k.f(str, "label");
        k.f(executor, "executor");
        A1.j(new C0431C(executor, g5, str, aVar, new C(G.f8971f)));
        return new Object();
    }

    public static Typeface m(Configuration configuration, Typeface typeface) {
        if (Build.VERSION.SDK_INT < 31 || configuration.fontWeightAdjustment == Integer.MAX_VALUE || configuration.fontWeightAdjustment == 0 || typeface == null) {
            return null;
        }
        return Typeface.create(typeface, i.g(configuration.fontWeightAdjustment + typeface.getWeight(), 1, CloseCodes.NORMAL_CLOSURE), typeface.isItalic());
    }

    public static final int n(Y7.e eVar, C0273c cVar) {
        k.f(cVar, "range");
        if (!cVar.isEmpty()) {
            int i6 = cVar.f6748a;
            int i9 = cVar.f6749b;
            if (i9 < Integer.MAX_VALUE) {
                return eVar.c(i6, i9 + 1);
            }
            if (i6 > Integer.MIN_VALUE) {
                return eVar.c(i6 - 1, i9) + 1;
            }
            return eVar.b();
        }
        throw new IllegalArgumentException("Cannot get random in empty range: " + cVar);
    }

    public static long p(long j, long j5) {
        long j9 = j + j5;
        if ((j ^ j9) >= 0 || (j ^ j5) < 0) {
            return j9;
        }
        throw new ArithmeticException("The calculation caused an overflow: " + j + " + " + j5);
    }

    public static long q(long j, long j5) {
        long j9 = j - j5;
        if ((j ^ j9) >= 0 || (j ^ j5) >= 0) {
            return j9;
        }
        throw new ArithmeticException("The calculation caused an overflow: " + j + " - " + j5);
    }

    public static int r(long j) {
        if (-2147483648L <= j && j <= 2147483647L) {
            return (int) j;
        }
        throw new ArithmeticException(c.h(j, "Value cannot fit in an int: "));
    }

    public static boolean s(m2 m2Var, m2 m2Var2, boolean z9) {
        String str;
        boolean z10 = f.f19463a;
        if (!z10 && (m2Var2.getVersionDetector() instanceof U0)) {
            m2Var2.setVersionDetector(new B0(m2Var2));
        }
        if (m2Var2.getVersionDetector().a()) {
            m2Var2.getLogger().h(S1.ERROR, "Not initializing Sentry because mixed SDK versions have been detected.", new Object[0]);
            if (z10) {
                str = "https://docs.sentry.io/platforms/android/troubleshooting/mixed-versions";
            } else {
                str = "https://docs.sentry.io/platforms/java/troubleshooting/mixed-versions";
            }
            throw new IllegalStateException(c.k("Sentry SDK has detected a mix of versions. This is not supported and likely leads to crashes. Please always use the same version of all SDK modules (dependencies). See ", str, " for more details."));
        } else if (z9 && m2Var != null && !m2Var2.isForceInit() && m2Var.getInitPriority().ordinal() > m2Var2.getInitPriority().ordinal()) {
            return false;
        } else {
            return true;
        }
    }

    public static void t(N8.b bVar, int i6, int i9, int i10) {
        if (i6 < i9 || i6 > i10) {
            throw new IllegalFieldValueException(bVar.y(), Integer.valueOf(i6), Integer.valueOf(i9), Integer.valueOf(i10));
        }
    }

    public static void u(DateTimeFieldType dateTimeFieldType, int i6, int i9, int i10) {
        if (i6 < i9 || i6 > i10) {
            throw new IllegalFieldValueException(dateTimeFieldType, Integer.valueOf(i6), Integer.valueOf(i9), Integer.valueOf(i10));
        }
    }

    public void o() {
        synchronized (this) {
        }
    }
}
