package V3;

import A1.a;
import H1.d;
import H7.g;
import I7.i;
import I7.m;
import I7.s;
import J7.c;
import K5.e;
import Q1.y;
import a8.C0271a;
import a8.C0273c;
import android.app.Activity;
import android.app.Application;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.Path;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.ViewGroup;
import b7.C0412a;
import com.bumptech.glide.f;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.google.android.gms.internal.measurement.J1;
import d8.l;
import id.masook.personal.kotabaru.R;
import java.io.InputStream;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.k;
import org.joda.time.DateTime;
import org.joda.time.DateTimeFieldType;
import org.joda.time.LocalTime;
import q8.C1654t;
import w5.C1829b;
import w5.C1830c;

public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    public static String f5964a;

    /* renamed from: b  reason: collision with root package name */
    public static String f5965b;

    /* renamed from: c  reason: collision with root package name */
    public static String f5966c;

    /* renamed from: d  reason: collision with root package name */
    public static String f5967d;

    public static void A(Activity activity) {
        Application application = activity.getApplication();
        if (application instanceof C1830c) {
            C(activity, (C1830c) application);
            return;
        }
        throw new RuntimeException(j.g(application.getClass().getCanonicalName(), " does not implement ", C1830c.class.getCanonicalName()));
    }

    public static void B(Service service) {
        Application application = service.getApplication();
        if (application instanceof C1830c) {
            C(service, (C1830c) application);
            return;
        }
        throw new RuntimeException(j.g(application.getClass().getCanonicalName(), " does not implement ", C1830c.class.getCanonicalName()));
    }

    public static void C(Object obj, C1830c cVar) {
        C1829b b9 = cVar.b();
        e.f(b9, "%s.androidInjector() returned null", cVar.getClass());
        ((f) b9).a(obj);
    }

    public static final void D(Context context, Class cls, g[] gVarArr) {
        k.f(context, "ctx");
        context.startActivity(f(context, cls, gVarArr));
    }

    public static List F(Object obj) {
        List singletonList = Collections.singletonList(obj);
        k.e(singletonList, "singletonList(...)");
        return singletonList;
    }

    public static List G(Object... objArr) {
        if (objArr.length > 0) {
            return m.V(objArr);
        }
        return s.f2836a;
    }

    public static ArrayList H(Object... objArr) {
        if (objArr.length == 0) {
            return new ArrayList();
        }
        return new ArrayList(new i(objArr, true));
    }

    public static C1654t I(String... strArr) {
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        k.f(strArr2, "inputNamesAndValues");
        if (strArr2.length % 2 == 0) {
            String[] strArr3 = (String[]) Arrays.copyOf(strArr2, strArr2.length);
            int length = strArr3.length;
            int i6 = 0;
            int i9 = 0;
            while (i9 < length) {
                if (strArr3[i9] != null) {
                    strArr3[i9] = l.e0(strArr2[i9]).toString();
                    i9++;
                } else {
                    throw new IllegalArgumentException("Headers cannot be null");
                }
            }
            int u9 = u(0, strArr3.length - 1, 2);
            if (u9 >= 0) {
                while (true) {
                    String str = strArr3[i6];
                    String str2 = strArr3[i6 + 1];
                    J1.j(str);
                    J1.k(str2, str);
                    if (i6 == u9) {
                        break;
                    }
                    i6 += 2;
                }
            }
            return new C1654t(strArr3);
        }
        throw new IllegalArgumentException("Expected alternating header names and values");
    }

    public static void K() {
        throw new ArithmeticException("Index overflow has happened.");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v1, resolved type: kotlin.jvm.internal.t} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v8, resolved type: kotlin.jvm.internal.t} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v9, resolved type: kotlin.jvm.internal.t} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v10, resolved type: kotlin.jvm.internal.t} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v13, resolved type: kotlin.jvm.internal.t} */
    /* JADX WARNING: type inference failed for: r0v2, types: [N7.c] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0091  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object a(java.util.List r6, f0.C0904k r7, N7.c r8) {
        /*
            boolean r0 = r8 instanceof f0.C0898e
            if (r0 == 0) goto L_0x0013
            r0 = r8
            f0.e r0 = (f0.C0898e) r0
            int r1 = r0.f16036g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f16036g = r1
            goto L_0x0018
        L_0x0013:
            f0.e r0 = new f0.e
            r0.<init>(r8)
        L_0x0018:
            java.lang.Object r8 = r0.f16035f
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f16036g
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0042
            if (r2 == r4) goto L_0x003a
            if (r2 != r3) goto L_0x0032
            java.util.Iterator r6 = r0.f16034e
            java.io.Serializable r7 = r0.f16033d
            kotlin.jvm.internal.t r7 = (kotlin.jvm.internal.t) r7
            com.bumptech.glide.c.p(r8)     // Catch:{ all -> 0x0030 }
            goto L_0x0065
        L_0x0030:
            r8 = move-exception
            goto L_0x007e
        L_0x0032:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x003a:
            java.io.Serializable r6 = r0.f16033d
            java.util.List r6 = (java.util.List) r6
            com.bumptech.glide.c.p(r8)
            goto L_0x005c
        L_0x0042:
            com.bumptech.glide.c.p(r8)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            f0.g r2 = new f0.g
            r5 = 0
            r2.<init>(r6, r8, r5)
            r0.f16033d = r8
            r0.f16036g = r4
            java.lang.Object r6 = r7.a(r2, r0)
            if (r6 != r1) goto L_0x005b
            goto L_0x0093
        L_0x005b:
            r6 = r8
        L_0x005c:
            kotlin.jvm.internal.t r7 = new kotlin.jvm.internal.t
            r7.<init>()
            java.util.Iterator r6 = r6.iterator()
        L_0x0065:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L_0x008b
            java.lang.Object r8 = r6.next()
            V7.l r8 = (V7.l) r8
            r0.f16033d = r7     // Catch:{ all -> 0x0030 }
            r0.f16034e = r6     // Catch:{ all -> 0x0030 }
            r0.f16036g = r3     // Catch:{ all -> 0x0030 }
            java.lang.Object r8 = r8.invoke(r0)     // Catch:{ all -> 0x0030 }
            if (r8 != r1) goto L_0x0065
            goto L_0x0093
        L_0x007e:
            java.lang.Object r2 = r7.f20330a
            if (r2 != 0) goto L_0x0085
            r7.f20330a = r8
            goto L_0x0065
        L_0x0085:
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            android.support.v4.media.session.i.a(r2, r8)
            goto L_0x0065
        L_0x008b:
            java.lang.Object r6 = r7.f20330a
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            if (r6 != 0) goto L_0x0094
            H7.r r1 = H7.r.f2055a
        L_0x0093:
            return r1
        L_0x0094:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: V3.b.a(java.util.List, f0.k, N7.c):java.lang.Object");
    }

    public static ArrayList b(Object... objArr) {
        if (objArr.length == 0) {
            return new ArrayList();
        }
        return new ArrayList(new i(objArr, true));
    }

    public static c c(c cVar) {
        cVar.h();
        cVar.f3195c = true;
        if (cVar.f3194b > 0) {
            return cVar;
        }
        return c.f3192d;
    }

    public static boolean d(M.e[] eVarArr, M.e[] eVarArr2) {
        if (eVarArr == null || eVarArr2 == null || eVarArr.length != eVarArr2.length) {
            return false;
        }
        for (int i6 = 0; i6 < eVarArr.length; i6++) {
            M.e eVar = eVarArr[i6];
            char c9 = eVar.f3882a;
            M.e eVar2 = eVarArr2[i6];
            if (c9 != eVar2.f3882a || eVar.f3883b.length != eVar2.f3883b.length) {
                return false;
            }
        }
        return true;
    }

    public static float[] e(float[] fArr, int i6) {
        if (i6 >= 0) {
            int length = fArr.length;
            if (length >= 0) {
                int min = Math.min(i6, length);
                float[] fArr2 = new float[i6];
                System.arraycopy(fArr, 0, fArr2, 0, min);
                return fArr2;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
        throw new IllegalArgumentException();
    }

    public static final Intent f(Context context, Class cls, g[] gVarArr) {
        k.f(context, "ctx");
        Intent intent = new Intent(context, cls);
        if (gVarArr.length != 0) {
            for (g gVar : gVarArr) {
                Object obj = gVar.f2048b;
                Object obj2 = gVar.f2047a;
                if (obj == null) {
                    intent.putExtra((String) obj2, (Serializable) null);
                } else if (obj instanceof Integer) {
                    intent.putExtra((String) obj2, ((Number) obj).intValue());
                } else if (obj instanceof Long) {
                    intent.putExtra((String) obj2, ((Number) obj).longValue());
                } else if (obj instanceof CharSequence) {
                    intent.putExtra((String) obj2, (CharSequence) obj);
                } else if (obj instanceof String) {
                    intent.putExtra((String) obj2, (String) obj);
                } else if (obj instanceof Float) {
                    intent.putExtra((String) obj2, ((Number) obj).floatValue());
                } else if (obj instanceof Double) {
                    intent.putExtra((String) obj2, ((Number) obj).doubleValue());
                } else if (obj instanceof Character) {
                    intent.putExtra((String) obj2, ((Character) obj).charValue());
                } else if (obj instanceof Short) {
                    intent.putExtra((String) obj2, ((Number) obj).shortValue());
                } else if (obj instanceof Boolean) {
                    intent.putExtra((String) obj2, ((Boolean) obj).booleanValue());
                } else if (obj instanceof Serializable) {
                    intent.putExtra((String) obj2, (Serializable) obj);
                } else if (obj instanceof Bundle) {
                    intent.putExtra((String) obj2, (Bundle) obj);
                } else if (obj instanceof Parcelable) {
                    intent.putExtra((String) obj2, (Parcelable) obj);
                } else if (obj instanceof Object[]) {
                    Object[] objArr = (Object[]) obj;
                    if (objArr instanceof CharSequence[]) {
                        intent.putExtra((String) obj2, (Serializable) obj);
                    } else if (objArr instanceof String[]) {
                        intent.putExtra((String) obj2, (Serializable) obj);
                    } else if (objArr instanceof Parcelable[]) {
                        intent.putExtra((String) obj2, (Serializable) obj);
                    } else {
                        throw new a("Intent extra " + obj2 + " has wrong type " + obj.getClass().getName());
                    }
                } else if (obj instanceof int[]) {
                    intent.putExtra((String) obj2, (int[]) obj);
                } else if (obj instanceof long[]) {
                    intent.putExtra((String) obj2, (long[]) obj);
                } else if (obj instanceof float[]) {
                    intent.putExtra((String) obj2, (float[]) obj);
                } else if (obj instanceof double[]) {
                    intent.putExtra((String) obj2, (double[]) obj);
                } else if (obj instanceof char[]) {
                    intent.putExtra((String) obj2, (char[]) obj);
                } else if (obj instanceof short[]) {
                    intent.putExtra((String) obj2, (short[]) obj);
                } else if (obj instanceof boolean[]) {
                    intent.putExtra((String) obj2, (boolean[]) obj);
                } else {
                    throw new a("Intent extra " + obj2 + " has wrong type " + obj.getClass().getName());
                }
            }
        }
        return intent;
    }

    public static c g() {
        return new c(10);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0085, code lost:
        r13 = false;
        r15 = true;
        r16 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x008f, code lost:
        r13 = false;
     */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0098 A[Catch:{ NumberFormatException -> 0x00ac }, LOOP:3: B:22:0x006a->B:41:0x0098, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x00d9 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0097 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static M.e[] h(java.lang.String r17) {
        /*
            r0 = r17
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2 = 0
            r4 = 1
            r5 = 0
        L_0x000a:
            int r6 = r17.length()
            if (r4 >= r6) goto L_0x00e0
        L_0x0010:
            int r6 = r17.length()
            r7 = 69
            r8 = 101(0x65, float:1.42E-43)
            if (r4 >= r6) goto L_0x0036
            char r6 = r0.charAt(r4)
            int r9 = r6 + -65
            int r10 = r6 + -90
            int r10 = r10 * r9
            if (r10 <= 0) goto L_0x002e
            int r9 = r6 + -97
            int r10 = r6 + -122
            int r10 = r10 * r9
            if (r10 > 0) goto L_0x0033
        L_0x002e:
            if (r6 == r8) goto L_0x0033
            if (r6 == r7) goto L_0x0033
            goto L_0x0036
        L_0x0033:
            int r4 = r4 + 1
            goto L_0x0010
        L_0x0036:
            java.lang.String r5 = r0.substring(r5, r4)
            java.lang.String r5 = r5.trim()
            boolean r6 = r5.isEmpty()
            if (r6 != 0) goto L_0x00d9
            char r6 = r5.charAt(r2)
            r9 = 122(0x7a, float:1.71E-43)
            if (r6 == r9) goto L_0x00cb
            char r6 = r5.charAt(r2)
            r9 = 90
            if (r6 != r9) goto L_0x0056
            goto L_0x00cb
        L_0x0056:
            int r6 = r5.length()     // Catch:{ NumberFormatException -> 0x00ac }
            float[] r6 = new float[r6]     // Catch:{ NumberFormatException -> 0x00ac }
            int r9 = r5.length()     // Catch:{ NumberFormatException -> 0x00ac }
            r10 = 1
            r11 = 0
        L_0x0062:
            if (r10 >= r9) goto L_0x00b6
            r12 = r10
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
        L_0x006a:
            int r3 = r5.length()     // Catch:{ NumberFormatException -> 0x00ac }
            if (r12 >= r3) goto L_0x009c
            char r3 = r5.charAt(r12)     // Catch:{ NumberFormatException -> 0x00ac }
            r2 = 32
            if (r3 == r2) goto L_0x0093
            if (r3 == r7) goto L_0x0091
            if (r3 == r8) goto L_0x0091
            switch(r3) {
                case 44: goto L_0x0093;
                case 45: goto L_0x008a;
                case 46: goto L_0x0080;
                default: goto L_0x007f;
            }     // Catch:{ NumberFormatException -> 0x00ac }
        L_0x007f:
            goto L_0x008f
        L_0x0080:
            if (r14 != 0) goto L_0x0085
            r13 = 0
            r14 = 1
            goto L_0x0095
        L_0x0085:
            r13 = 0
            r15 = 1
            r16 = 1
            goto L_0x0095
        L_0x008a:
            if (r12 == r10) goto L_0x008f
            if (r13 != 0) goto L_0x008f
            goto L_0x0085
        L_0x008f:
            r13 = 0
            goto L_0x0095
        L_0x0091:
            r13 = 1
            goto L_0x0095
        L_0x0093:
            r13 = 0
            r15 = 1
        L_0x0095:
            if (r15 == 0) goto L_0x0098
            goto L_0x009c
        L_0x0098:
            int r12 = r12 + 1
            r2 = 0
            goto L_0x006a
        L_0x009c:
            if (r10 >= r12) goto L_0x00ae
            int r2 = r11 + 1
            java.lang.String r3 = r5.substring(r10, r12)     // Catch:{ NumberFormatException -> 0x00ac }
            float r3 = java.lang.Float.parseFloat(r3)     // Catch:{ NumberFormatException -> 0x00ac }
            r6[r11] = r3     // Catch:{ NumberFormatException -> 0x00ac }
            r11 = r2
            goto L_0x00ae
        L_0x00ac:
            r0 = move-exception
            goto L_0x00bd
        L_0x00ae:
            if (r16 == 0) goto L_0x00b3
            r10 = r12
        L_0x00b1:
            r2 = 0
            goto L_0x0062
        L_0x00b3:
            int r10 = r12 + 1
            goto L_0x00b1
        L_0x00b6:
            float[] r2 = e(r6, r11)     // Catch:{ NumberFormatException -> 0x00ac }
            r3 = r2
            r2 = 0
            goto L_0x00cd
        L_0x00bd:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "error in parsing \""
            java.lang.String r3 = "\""
            java.lang.String r2 = A1.c.k(r2, r5, r3)
            r1.<init>(r2, r0)
            throw r1
        L_0x00cb:
            float[] r3 = new float[r2]
        L_0x00cd:
            char r5 = r5.charAt(r2)
            M.e r2 = new M.e
            r2.<init>(r5, r3)
            r1.add(r2)
        L_0x00d9:
            int r2 = r4 + 1
            r5 = r4
            r4 = r2
            r2 = 0
            goto L_0x000a
        L_0x00e0:
            int r4 = r4 - r5
            r2 = 1
            if (r4 != r2) goto L_0x00fa
            int r2 = r17.length()
            if (r5 >= r2) goto L_0x00fa
            char r0 = r0.charAt(r5)
            r2 = 0
            float[] r3 = new float[r2]
            M.e r4 = new M.e
            r4.<init>(r0, r3)
            r1.add(r4)
            goto L_0x00fb
        L_0x00fa:
            r2 = 0
        L_0x00fb:
            M.e[] r0 = new M.e[r2]
            java.lang.Object[] r0 = r1.toArray(r0)
            M.e[] r0 = (M.e[]) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: V3.b.h(java.lang.String):M.e[]");
    }

    public static Path i(String str) {
        Path path = new Path();
        try {
            M.e.b(h(str), path);
            return path;
        } catch (RuntimeException e9) {
            throw new RuntimeException("Error in parsing ".concat(str), e9);
        }
    }

    public static M.e[] j(M.e[] eVarArr) {
        M.e[] eVarArr2 = new M.e[eVarArr.length];
        for (int i6 = 0; i6 < eVarArr.length; i6++) {
            eVarArr2[i6] = new M.e(eVarArr[i6]);
        }
        return eVarArr2;
    }

    public static int k(int i6, int i9) {
        if (i9 >= 0) {
            int i10 = i6 + (i6 >> 1) + 1;
            if (i10 < i9) {
                i10 = Integer.highestOneBit(i9 - 1) << 1;
            }
            if (i10 < 0) {
                return Integer.MAX_VALUE;
            }
            return i10;
        }
        throw new AssertionError("cannot store more than MAX_VALUE elements");
    }

    /* JADX WARNING: type inference failed for: r1v36, types: [android.view.ViewParent] */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x01f5, code lost:
        if (r0 == false) goto L_0x01f8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x009d, code lost:
        if (d8.l.D(r1, "sentry-unmask", false) == true) goto L_0x013f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00cf, code lost:
        if (d8.l.D(r7, "sentry-mask", false) == true) goto L_0x0138;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0144  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0190  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static io.sentry.android.replay.viewhierarchy.f l(android.view.View r13, io.sentry.android.replay.viewhierarchy.f r14, io.sentry.m2 r15) {
        /*
            boolean r1 = r13.isAttachedToWindow()
            r2 = 0
            r3 = 0
            if (r1 == 0) goto L_0x0066
            int r1 = r13.getWindowVisibility()
            if (r1 == 0) goto L_0x0016
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            H7.g r4 = new H7.g
            r4.<init>(r1, r2)
            goto L_0x006d
        L_0x0016:
            r1 = r13
        L_0x0017:
            boolean r4 = r1 instanceof android.view.View
            if (r4 == 0) goto L_0x004d
            int r4 = android.os.Build.VERSION.SDK_INT
            r5 = 29
            if (r4 < r5) goto L_0x0029
            r4 = r1
            android.view.View r4 = (android.view.View) r4
            float r4 = r4.getTransitionAlpha()
            goto L_0x002b
        L_0x0029:
            r4 = 1065353216(0x3f800000, float:1.0)
        L_0x002b:
            android.view.View r1 = (android.view.View) r1
            float r5 = r1.getAlpha()
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 <= 0) goto L_0x0045
            int r4 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r4 <= 0) goto L_0x0045
            int r4 = r1.getVisibility()
            if (r4 == 0) goto L_0x0040
            goto L_0x0045
        L_0x0040:
            android.view.ViewParent r1 = r1.getParent()
            goto L_0x0017
        L_0x0045:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            H7.g r4 = new H7.g
            r4.<init>(r1, r2)
            goto L_0x006d
        L_0x004d:
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            android.graphics.Point r4 = new android.graphics.Point
            r4.<init>()
            boolean r4 = r13.getGlobalVisibleRect(r1, r4)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            H7.g r5 = new H7.g
            r5.<init>(r4, r1)
            r4 = r5
            goto L_0x006d
        L_0x0066:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            H7.g r4 = new H7.g
            r4.<init>(r1, r2)
        L_0x006d:
            java.lang.Object r1 = r4.f2047a
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            java.lang.Object r4 = r4.f2048b
            r10 = r4
            android.graphics.Rect r10 = (android.graphics.Rect) r10
            r4 = 0
            r5 = 1
            if (r1 == 0) goto L_0x013f
            java.lang.Object r1 = r13.getTag()
            boolean r6 = r1 instanceof java.lang.String
            if (r6 == 0) goto L_0x0089
            java.lang.String r1 = (java.lang.String) r1
            goto L_0x008a
        L_0x0089:
            r1 = r2
        L_0x008a:
            java.lang.String r6 = "toLowerCase(...)"
            if (r1 == 0) goto L_0x00a1
            java.util.Locale r7 = java.util.Locale.ROOT
            java.lang.String r1 = r1.toLowerCase(r7)
            kotlin.jvm.internal.k.e(r1, r6)
            java.lang.String r7 = "sentry-unmask"
            boolean r1 = d8.l.D(r1, r7, r4)
            if (r1 != r5) goto L_0x00a1
            goto L_0x013f
        L_0x00a1:
            r1 = 2131231875(0x7f080483, float:1.8079843E38)
            java.lang.Object r7 = r13.getTag(r1)
            java.lang.String r9 = "unmask"
            boolean r7 = kotlin.jvm.internal.k.a(r7, r9)
            if (r7 == 0) goto L_0x00b2
            goto L_0x013f
        L_0x00b2:
            java.lang.Object r7 = r13.getTag()
            boolean r9 = r7 instanceof java.lang.String
            if (r9 == 0) goto L_0x00bd
            java.lang.String r7 = (java.lang.String) r7
            goto L_0x00be
        L_0x00bd:
            r7 = r2
        L_0x00be:
            if (r7 == 0) goto L_0x00d2
            java.util.Locale r9 = java.util.Locale.ROOT
            java.lang.String r7 = r7.toLowerCase(r9)
            kotlin.jvm.internal.k.e(r7, r6)
            java.lang.String r6 = "sentry-mask"
            boolean r6 = d8.l.D(r7, r6, r4)
            if (r6 != r5) goto L_0x00d2
            goto L_0x0138
        L_0x00d2:
            java.lang.Object r1 = r13.getTag(r1)
            java.lang.String r6 = "mask"
            boolean r1 = kotlin.jvm.internal.k.a(r1, r6)
            if (r1 == 0) goto L_0x00df
            goto L_0x0138
        L_0x00df:
            io.sentry.q2 r1 = r15.getSessionReplay()
            r1.getClass()
            android.view.ViewParent r1 = r13.getParent()
            if (r1 == 0) goto L_0x00fc
            android.view.ViewParent r1 = r13.getParent()
            java.lang.String r6 = "this.parent"
            kotlin.jvm.internal.k.e(r1, r6)
            io.sentry.q2 r1 = r15.getSessionReplay()
            r1.getClass()
        L_0x00fc:
            java.lang.Class r1 = r13.getClass()
            io.sentry.q2 r6 = r15.getSessionReplay()
            java.util.concurrent.CopyOnWriteArraySet r6 = r6.f19310d
            java.lang.String r7 = "options.sessionReplay.unmaskViewClasses"
            kotlin.jvm.internal.k.e(r6, r7)
        L_0x010b:
            if (r1 == 0) goto L_0x011d
            java.lang.String r7 = r1.getName()
            boolean r7 = r6.contains(r7)
            if (r7 == 0) goto L_0x0118
            goto L_0x013f
        L_0x0118:
            java.lang.Class r1 = r1.getSuperclass()
            goto L_0x010b
        L_0x011d:
            java.lang.Class r1 = r13.getClass()
            io.sentry.q2 r6 = r15.getSessionReplay()
            java.util.concurrent.CopyOnWriteArraySet r6 = r6.f19309c
            java.lang.String r7 = "options.sessionReplay.maskViewClasses"
            kotlin.jvm.internal.k.e(r6, r7)
        L_0x012c:
            if (r1 == 0) goto L_0x013f
            java.lang.String r7 = r1.getName()
            boolean r7 = r6.contains(r7)
            if (r7 == 0) goto L_0x013a
        L_0x0138:
            r9 = 1
            goto L_0x0140
        L_0x013a:
            java.lang.Class r1 = r1.getSuperclass()
            goto L_0x012c
        L_0x013f:
            r9 = 0
        L_0x0140:
            boolean r1 = r13 instanceof android.widget.TextView
            if (r1 == 0) goto L_0x0190
            r0 = r13
            android.widget.TextView r0 = (android.widget.TextView) r0
            android.text.Layout r1 = r0.getLayout()
            if (r1 == 0) goto L_0x0152
            g6.w r2 = new g6.w
            r2.<init>((java.lang.Object) r1)
        L_0x0152:
            r1 = r2
            int r2 = r0.getCurrentTextColor()
            r4 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r2 = r2 | r4
            int r4 = r0.getTotalPaddingLeft()
            int r5 = r0.getTotalPaddingTop()     // Catch:{ NullPointerException -> 0x0163 }
            goto L_0x0167
        L_0x0163:
            int r5 = r0.getExtendedPaddingTop()
        L_0x0167:
            r0.getX()
            r0.getY()
            int r6 = r0.getWidth()
            int r7 = r0.getHeight()
            if (r14 == 0) goto L_0x0179
            float r3 = r14.f18815c
        L_0x0179:
            float r0 = r0.getElevation()
            float r11 = r0 + r3
            io.sentry.android.replay.viewhierarchy.e r12 = new io.sentry.android.replay.viewhierarchy.e
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0 = r12
            r3 = r4
            r4 = r5
            r5 = r6
            r6 = r7
            r7 = r11
            r8 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r12
        L_0x0190:
            boolean r1 = r13 instanceof android.widget.ImageView
            if (r1 == 0) goto L_0x0202
            r0 = r13
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r0.getX()
            r0.getY()
            int r1 = r0.getWidth()
            int r2 = r0.getHeight()
            if (r14 == 0) goto L_0x01a9
            float r3 = r14.f18815c
        L_0x01a9:
            float r6 = r0.getElevation()
            float r3 = r3 + r6
            if (r9 == 0) goto L_0x01f8
            android.graphics.drawable.Drawable r0 = r0.getDrawable()
            if (r0 == 0) goto L_0x01f4
            boolean r6 = r0 instanceof android.graphics.drawable.InsetDrawable
            if (r6 == 0) goto L_0x01bc
            r6 = 1
            goto L_0x01be
        L_0x01bc:
            boolean r6 = r0 instanceof android.graphics.drawable.ColorDrawable
        L_0x01be:
            if (r6 == 0) goto L_0x01c2
            r6 = 1
            goto L_0x01c4
        L_0x01c2:
            boolean r6 = r0 instanceof android.graphics.drawable.VectorDrawable
        L_0x01c4:
            if (r6 == 0) goto L_0x01c8
            r6 = 1
            goto L_0x01ca
        L_0x01c8:
            boolean r6 = r0 instanceof android.graphics.drawable.GradientDrawable
        L_0x01ca:
            if (r6 == 0) goto L_0x01cd
            goto L_0x01d9
        L_0x01cd:
            boolean r6 = r0 instanceof android.graphics.drawable.BitmapDrawable
            if (r6 == 0) goto L_0x01ef
            android.graphics.drawable.BitmapDrawable r0 = (android.graphics.drawable.BitmapDrawable) r0
            android.graphics.Bitmap r0 = r0.getBitmap()
            if (r0 != 0) goto L_0x01db
        L_0x01d9:
            r0 = 0
            goto L_0x01f0
        L_0x01db:
            boolean r6 = r0.isRecycled()
            if (r6 != 0) goto L_0x01d9
            int r6 = r0.getHeight()
            r7 = 10
            if (r6 <= r7) goto L_0x01d9
            int r0 = r0.getWidth()
            if (r0 <= r7) goto L_0x01d9
        L_0x01ef:
            r0 = 1
        L_0x01f0:
            if (r0 != r5) goto L_0x01f4
            r0 = 1
            goto L_0x01f5
        L_0x01f4:
            r0 = 0
        L_0x01f5:
            if (r0 == 0) goto L_0x01f8
            goto L_0x01f9
        L_0x01f8:
            r5 = 0
        L_0x01f9:
            io.sentry.android.replay.viewhierarchy.d r7 = new io.sentry.android.replay.viewhierarchy.d
            r0 = r7
            r4 = r14
            r6 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r7
        L_0x0202:
            io.sentry.android.replay.viewhierarchy.c r7 = new io.sentry.android.replay.viewhierarchy.c
            r13.getX()
            r13.getY()
            int r1 = r13.getWidth()
            int r2 = r13.getHeight()
            if (r14 == 0) goto L_0x0216
            float r3 = r14.f18815c
        L_0x0216:
            float r0 = r13.getElevation()
            float r3 = r3 + r0
            r0 = r7
            r4 = r14
            r5 = r9
            r6 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: V3.b.l(android.view.View, io.sentry.android.replay.viewhierarchy.f, io.sentry.m2):io.sentry.android.replay.viewhierarchy.f");
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [a8.c, a8.a] */
    public static C0273c o(Collection collection) {
        k.f(collection, "<this>");
        return new C0271a(0, collection.size() - 1, 1);
    }

    public static C0412a p(Context context, String str, L5.f fVar) {
        String str2;
        try {
            String g5 = DateTime.m(str, org.joda.time.format.a.a("yyyy-MM-dd HH:mm:ss")).g("yyyy-MM-dd HH:mm:ss");
            k.c(g5);
            str2 = g5.substring(11, 16);
            k.e(str2, "substring(...)");
        } catch (Exception e9) {
            try {
                e9.printStackTrace();
                str2 = "";
            } catch (Exception e10) {
                e10.printStackTrace();
                return new C0412a(f5965b, f5964a, f5967d, f5966c, false);
            }
        }
        LocalTime n5 = LocalTime.n(str2);
        if (fVar == null) {
            return new C0412a(f5965b, f5964a, f5967d, f5966c, false);
        }
        Integer num = fVar.f3741G;
        if (num != null) {
            if (num.intValue() == 0) {
                Integer num2 = fVar.f3740F;
                if (num2 != null) {
                    if (num2.intValue() == 1) {
                        q(context, n5, fVar);
                        return new C0412a(f5965b, f5964a, f5967d, f5966c, true);
                    }
                }
                r(context, n5, fVar);
                return new C0412a(f5965b, f5964a, f5967d, f5966c, true);
            }
        }
        f5965b = context.getString(R.string.berhasil);
        f5964a = "1";
        f5967d = context.getString(R.string.tercatatMasuk);
        f5966c = "1";
        return new C0412a(f5965b, f5964a, f5967d, f5966c, true);
    }

    public static void q(Context context, LocalTime localTime, L5.f fVar) {
        LocalTime localTime2;
        LocalTime n5 = LocalTime.n(fVar.f3746e);
        String str = fVar.f3750i;
        if (str == null || l.N(str)) {
            localTime2 = n5;
        } else {
            localTime2 = LocalTime.n(str);
        }
        if (localTime.h(n5) || localTime.g(localTime2)) {
            f5965b = context.getString(R.string.absenDiabaikan);
            f5964a = "6";
            f5966c = "0";
            return;
        }
        f5965b = context.getString(R.string.datangTepatWaktu);
        f5964a = "1";
        f5967d = context.getString(R.string.tercatatMasuk);
        f5966c = "1";
    }

    public static void r(Context context, LocalTime localTime, L5.f fVar) {
        LocalTime localTime2;
        LocalTime localTime3;
        LocalTime localTime4;
        LocalTime localTime5;
        LocalTime localTime6;
        LocalTime localTime7;
        LocalTime localTime8;
        LocalTime localTime9;
        LocalTime localTime10;
        LocalTime localTime11;
        LocalTime localTime12;
        LocalTime localTime13;
        LocalTime localTime14;
        LocalTime localTime15;
        LocalTime localTime16;
        LocalTime localTime17;
        int i6;
        LocalTime localTime18;
        LocalTime localTime19;
        LocalTime localTime20;
        Context context2 = context;
        LocalTime localTime21 = localTime;
        L5.f fVar2 = fVar;
        LocalTime n5 = LocalTime.n(fVar2.f3746e);
        LocalTime n9 = LocalTime.n(fVar2.f3747f);
        DateTimeFieldType dateTimeFieldType = DateTimeFieldType.f21380r;
        LocalTime o5 = n5.o((n9.b(dateTimeFieldType) - n5.b(dateTimeFieldType)) / 2);
        String str = fVar2.f3750i;
        if (str != null && !l.N(str)) {
            n5 = LocalTime.n(str);
        }
        String str2 = fVar2.j;
        if (str2 != null && !l.N(str2)) {
            n9 = LocalTime.n(str2);
        }
        String str3 = fVar2.f3759s;
        LocalTime localTime22 = null;
        if (str3 == null || l.N(str3)) {
            localTime2 = null;
        } else {
            localTime2 = LocalTime.n(str3);
        }
        String str4 = fVar2.f3738D;
        if (str4 == null || l.N(str4)) {
            localTime3 = null;
        } else {
            localTime3 = LocalTime.n(str4);
        }
        String str5 = fVar2.f3761u;
        if (str5 == null || l.N(str5)) {
            localTime4 = null;
        } else {
            localTime4 = LocalTime.n(str5);
        }
        String str6 = fVar2.f3760t;
        if (str6 == null || l.N(str6)) {
            localTime5 = null;
        } else {
            localTime5 = LocalTime.n(str6);
        }
        String str7 = fVar2.f3739E;
        if (str7 == null || l.N(str7)) {
            localTime6 = null;
        } else {
            localTime6 = LocalTime.n(str7);
        }
        String str8 = fVar2.f3762v;
        if (str8 == null || l.N(str8)) {
            localTime7 = null;
        } else {
            localTime7 = LocalTime.n(str8);
        }
        String str9 = fVar2.f3748g;
        if (str9 == null || l.N(str9)) {
            localTime8 = o5;
        } else {
            localTime8 = LocalTime.n(str9);
        }
        String str10 = fVar2.f3749h;
        if (str10 != null && !l.N(str10)) {
            o5 = LocalTime.n(str10);
        }
        if (localTime8.g(o5)) {
            localTime9 = localTime8;
        } else {
            localTime9 = o5;
        }
        String str11 = fVar2.f3755o;
        if (str11 == null || l.N(str11)) {
            localTime10 = null;
        } else {
            localTime10 = LocalTime.n(str11);
        }
        String str12 = fVar2.f3756p;
        if (str12 == null || l.N(str12)) {
            localTime11 = null;
        } else {
            localTime11 = LocalTime.n(fVar2.f3756p);
        }
        String str13 = fVar2.f3757q;
        if (str13 == null || l.N(str13)) {
            localTime12 = null;
        } else {
            localTime12 = LocalTime.n(fVar2.f3757q);
        }
        String str14 = fVar2.f3758r;
        if (str14 != null && !l.N(str14)) {
            localTime22 = LocalTime.n(fVar2.f3758r);
        }
        LocalTime localTime23 = localTime22;
        if (localTime21.i(n5) || localTime21.h(n5)) {
            localTime17 = localTime23;
            localTime16 = localTime12;
            localTime15 = localTime11;
            localTime14 = localTime10;
            localTime13 = localTime8;
            i6 = R.string.datangTepatWaktu;
            f5965b = context2.getString(R.string.datangTepatWaktu);
            f5964a = "1";
            f5967d = context2.getString(R.string.tercatatMasuk);
            f5966c = "1";
        } else {
            if (localTime21.g(n5) && localTime21.h(localTime11)) {
                f5965b = context2.getString(R.string.datangTerlambat);
                f5964a = "2";
                f5967d = context2.getString(R.string.tercatatMasuk);
                f5966c = "1";
            } else if ((!localTime21.h(localTime11) && !localTime21.g(localTime12)) || localTime21.i(localTime11) || localTime21.i(localTime12)) {
                i6 = R.string.datangTepatWaktu;
                localTime17 = localTime23;
                localTime16 = localTime12;
                localTime15 = localTime11;
                localTime14 = localTime10;
                localTime13 = localTime8;
                z(context, localTime2, localTime8, localTime3, localTime4, localTime5, localTime9, localTime6, localTime7, localTime, fVar);
            } else if (localTime21.g(localTime12) && localTime21.h(n9)) {
                f5965b = context2.getString(R.string.pulangSebelumWaktunya);
                f5964a = "4";
                f5967d = context2.getString(R.string.tercatatKeluar);
                f5966c = "2";
            } else if (localTime21.i(n9) || localTime21.g(n9)) {
                f5965b = context2.getString(R.string.pulangTepatWaktu);
                f5964a = "5";
                f5967d = context2.getString(R.string.tercatatKeluar);
                f5966c = "2";
            }
            localTime17 = localTime23;
            localTime16 = localTime12;
            localTime15 = localTime11;
            localTime14 = localTime10;
            localTime13 = localTime8;
            i6 = R.string.datangTepatWaktu;
        }
        LocalTime localTime24 = localTime14;
        if (localTime24 != null) {
            localTime20 = localTime15;
            if (localTime20 != null) {
                localTime19 = localTime16;
                localTime18 = localTime17;
                if (!(localTime19 == null || localTime18 == null)) {
                    if ((localTime21.h(localTime24) || localTime21.g(localTime20)) && (localTime21.h(localTime19) || localTime21.g(localTime18))) {
                        f5965b = context2.getString(R.string.absenDiabaikan);
                        f5964a = "6";
                        f5966c = "0";
                        z(context, localTime2, localTime13, localTime3, localTime4, localTime5, localTime9, localTime6, localTime7, localTime, fVar);
                        return;
                    } else if (localTime21.i(localTime24)) {
                        f5965b = context2.getString(i6);
                        f5964a = "1";
                        f5967d = context2.getString(R.string.tercatatMasuk);
                        f5966c = "1";
                        return;
                    } else if (localTime21.i(localTime18)) {
                        f5965b = context2.getString(R.string.pulangTepatWaktu);
                        f5964a = "5";
                        f5967d = context2.getString(R.string.tercatatKeluar);
                        f5966c = "2";
                        return;
                    } else {
                        return;
                    }
                }
            } else {
                localTime18 = localTime17;
                localTime19 = localTime16;
            }
        } else {
            localTime18 = localTime17;
            localTime19 = localTime16;
            localTime20 = localTime15;
        }
        if (localTime24 != null && localTime20 == null && localTime19 == null && localTime18 != null) {
            if (localTime21.h(localTime24) || localTime21.g(localTime18)) {
                f5965b = context2.getString(R.string.absenDiabaikan);
                f5964a = "6";
                f5966c = "0";
                z(context, localTime2, localTime13, localTime3, localTime4, localTime5, localTime9, localTime6, localTime7, localTime, fVar);
            } else if (localTime21.i(localTime24)) {
                f5965b = context2.getString(i6);
                f5964a = "1";
                f5967d = context2.getString(R.string.tercatatMasuk);
                f5966c = "1";
            } else if (localTime21.i(localTime18)) {
                f5965b = context2.getString(R.string.pulangTepatWaktu);
                f5964a = "5";
                f5967d = context2.getString(R.string.tercatatKeluar);
                f5966c = "2";
            }
        }
    }

    public static int s(List list) {
        k.f(list, "<this>");
        return list.size() - 1;
    }

    public static int t(ArrayList arrayList, InputStream inputStream, K1.f fVar) {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new y(inputStream, fVar);
        }
        inputStream.mark(5242880);
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            try {
                int d9 = ((d) arrayList.get(i6)).d(inputStream, fVar);
                if (d9 != -1) {
                    return d9;
                }
                i6++;
            } finally {
                inputStream.reset();
            }
        }
        return -1;
    }

    public static final int u(int i6, int i9, int i10) {
        if (i10 > 0) {
            if (i6 >= i9) {
                return i9;
            }
            int i11 = i9 % i10;
            if (i11 < 0) {
                i11 += i10;
            }
            int i12 = i6 % i10;
            if (i12 < 0) {
                i12 += i10;
            }
            int i13 = (i11 - i12) % i10;
            if (i13 < 0) {
                i13 += i10;
            }
            return i9 - i13;
        } else if (i10 >= 0) {
            throw new IllegalArgumentException("Step is zero.");
        } else if (i6 <= i9) {
            return i9;
        } else {
            int i14 = -i10;
            int i15 = i6 % i14;
            if (i15 < 0) {
                i15 += i14;
            }
            int i16 = i9 % i14;
            if (i16 < 0) {
                i16 += i14;
            }
            int i17 = (i15 - i16) % i14;
            if (i17 < 0) {
                i17 += i14;
            }
            return i9 + i17;
        }
    }

    /* JADX INFO: finally extract failed */
    public static ImageHeaderParser$ImageType w(ArrayList arrayList, InputStream inputStream, K1.f fVar) {
        if (inputStream == null) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new y(inputStream, fVar);
        }
        inputStream.mark(5242880);
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            try {
                ImageHeaderParser$ImageType c9 = ((d) arrayList.get(i6)).c(inputStream);
                inputStream.reset();
                if (c9 != ImageHeaderParser$ImageType.UNKNOWN) {
                    return c9;
                }
                i6++;
            } catch (Throwable th) {
                inputStream.reset();
                throw th;
            }
        }
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    /* JADX INFO: finally extract failed */
    public static ImageHeaderParser$ImageType x(ArrayList arrayList, ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            try {
                ImageHeaderParser$ImageType a3 = ((d) arrayList.get(i6)).a(byteBuffer);
                AtomicReference atomicReference = d2.b.f15653a;
                ByteBuffer byteBuffer2 = (ByteBuffer) byteBuffer.position(0);
                if (a3 != ImageHeaderParser$ImageType.UNKNOWN) {
                    return a3;
                }
                i6++;
            } catch (Throwable th) {
                AtomicReference atomicReference2 = d2.b.f15653a;
                ByteBuffer byteBuffer3 = (ByteBuffer) byteBuffer.position(0);
                throw th;
            }
        }
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    public static void z(Context context, LocalTime localTime, LocalTime localTime2, LocalTime localTime3, LocalTime localTime4, LocalTime localTime5, LocalTime localTime6, LocalTime localTime7, LocalTime localTime8, LocalTime localTime9, L5.f fVar) {
        Integer num;
        Integer num2;
        Integer num3;
        Context context2 = context;
        LocalTime localTime10 = localTime;
        LocalTime localTime11 = localTime2;
        LocalTime localTime12 = localTime3;
        LocalTime localTime13 = localTime4;
        LocalTime localTime14 = localTime5;
        LocalTime localTime15 = localTime6;
        LocalTime localTime16 = localTime7;
        LocalTime localTime17 = localTime8;
        LocalTime localTime18 = localTime9;
        L5.f fVar2 = fVar;
        if (fVar2 == null || (num3 = fVar2.f3740F) == null || num3.intValue() != 3) {
            if (fVar2 == null || (num2 = fVar2.f3740F) == null || num2.intValue() != 4) {
                if (fVar2 == null || (num = fVar2.f3740F) == null || num.intValue() != 5) {
                    if ((localTime18.h(localTime11) || localTime18.g(localTime15)) && !localTime18.i(localTime11) && !localTime18.i(localTime15)) {
                        f5965b = context2.getString(R.string.absenDiabaikan);
                        f5964a = "6";
                        f5966c = "0";
                        return;
                    }
                    f5965b = context2.getString(R.string.istirahat);
                    f5964a = "3";
                    f5967d = context2.getString(R.string.tercatatKeluar);
                    f5966c = "3";
                } else if ((localTime18.h(localTime10) || localTime18.g(localTime13)) && !localTime18.i(localTime10) && !localTime18.i(localTime13)) {
                    if ((localTime18.h(localTime14) || localTime18.g(localTime17)) && !localTime18.i(localTime14) && !localTime18.i(localTime17)) {
                        f5965b = context2.getString(R.string.absenDiabaikan);
                        f5964a = "6";
                        f5966c = "0";
                    } else if (localTime16 != null && localTime18.g(localTime16)) {
                        f5965b = context2.getString(R.string.terlambatKembaliDariistirahat);
                        f5964a = "2";
                        f5967d = context2.getString(R.string.tercatatMasuk);
                        f5966c = "4";
                    } else if (localTime16 != null || !localTime18.g(localTime15)) {
                        f5965b = context2.getString(R.string.kembaliDariistirahat);
                        f5964a = "1";
                        f5967d = context2.getString(R.string.tercatatMasuk);
                        f5966c = "4";
                    } else {
                        f5965b = context2.getString(R.string.terlambatKembaliDariistirahat);
                        f5964a = "2";
                        f5967d = context2.getString(R.string.tercatatMasuk);
                        f5966c = "4";
                    }
                } else if (localTime12 != null && localTime18.g(localTime12)) {
                    f5965b = context2.getString(R.string.terlambatIstirahat);
                    f5964a = "2";
                    f5967d = context2.getString(R.string.tercatatKeluar);
                    f5966c = "3";
                } else if (localTime12 != null || !localTime18.g(localTime11)) {
                    f5965b = context2.getString(R.string.istirahat);
                    f5964a = "1";
                    f5967d = context2.getString(R.string.tercatatKeluar);
                    f5966c = "3";
                } else {
                    f5965b = context2.getString(R.string.terlambatIstirahat);
                    f5964a = "2";
                    f5967d = context2.getString(R.string.tercatatKeluar);
                    f5966c = "3";
                }
            } else if ((localTime18.h(localTime14) || localTime18.g(localTime17)) && !localTime18.i(localTime14) && !localTime18.i(localTime17)) {
                f5965b = context2.getString(R.string.absenDiabaikan);
                f5964a = "6";
                f5966c = "0";
            } else if (localTime16 != null && localTime18.g(localTime16)) {
                f5965b = context2.getString(R.string.terlambatKembaliDariistirahat);
                f5964a = "2";
                f5967d = context2.getString(R.string.tercatatMasuk);
                f5966c = "4";
            } else if (localTime16 != null || !localTime18.g(localTime15)) {
                f5965b = context2.getString(R.string.kembaliDariistirahat);
                f5964a = "1";
                f5967d = context2.getString(R.string.tercatatMasuk);
                f5966c = "4";
            } else {
                f5965b = context2.getString(R.string.terlambatKembaliDariistirahat);
                f5964a = "2";
                f5967d = context2.getString(R.string.tercatatMasuk);
                f5966c = "4";
            }
        } else if ((localTime18.h(localTime10) || localTime18.g(localTime13)) && !localTime18.i(localTime10) && !localTime18.i(localTime13)) {
            f5965b = context2.getString(R.string.absenDiabaikan);
            f5964a = "6";
            f5966c = "0";
        } else if (localTime12 != null && localTime18.g(localTime12)) {
            f5965b = context2.getString(R.string.terlambatIstirahat);
            f5964a = "2";
            f5967d = context2.getString(R.string.tercatatKeluar);
            f5966c = "3";
        } else if (localTime12 != null || !localTime18.g(localTime11)) {
            f5965b = context2.getString(R.string.istirahat);
            f5964a = "1";
            f5967d = context2.getString(R.string.tercatatKeluar);
            f5966c = "3";
        } else {
            f5965b = context2.getString(R.string.terlambatIstirahat);
            f5964a = "2";
            f5967d = context2.getString(R.string.tercatatKeluar);
            f5966c = "3";
        }
    }

    public abstract boolean E(Class cls);

    public abstract void J(ViewGroup viewGroup, float f9);

    public abstract Method m(Class cls, Field field);

    public abstract Constructor n(Class cls);

    public abstract String[] v(Class cls);

    public abstract float y(ViewGroup viewGroup);
}
