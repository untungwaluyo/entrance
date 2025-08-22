package com.facetec.sdk;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

public final class ea {

    /* renamed from: a  reason: collision with root package name */
    public static final er f11057a = es.f11160c;

    /* renamed from: c  reason: collision with root package name */
    public static final er f11058c = es.f11159b;

    /* renamed from: d  reason: collision with root package name */
    public static final String f11059d = null;

    /* renamed from: e  reason: collision with root package name */
    private static ee f11060e = ed.f11129a;

    /* renamed from: A  reason: collision with root package name */
    private List<ex> f11061A;

    /* renamed from: B  reason: collision with root package name */
    private er f11062B;

    /* renamed from: C  reason: collision with root package name */
    private List<et> f11063C;

    /* renamed from: D  reason: collision with root package name */
    private er f11064D;

    /* renamed from: b  reason: collision with root package name */
    private ThreadLocal<Map<gj<?>, b<?>>> f11065b;

    /* renamed from: f  reason: collision with root package name */
    private ConcurrentMap<gj<?>, ey<?>> f11066f;

    /* renamed from: g  reason: collision with root package name */
    private fa f11067g;

    /* renamed from: h  reason: collision with root package name */
    private ff f11068h;

    /* renamed from: i  reason: collision with root package name */
    private ft f11069i;
    private List<ex> j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f11070k;

    /* renamed from: l  reason: collision with root package name */
    private Map<Type, ei<?>> f11071l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f11072m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f11073n;

    /* renamed from: o  reason: collision with root package name */
    private ee f11074o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f11075p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f11076q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f11077r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f11078s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f11079t;

    /* renamed from: u  reason: collision with root package name */
    private List<ex> f11080u;

    /* renamed from: v  reason: collision with root package name */
    private int f11081v;

    /* renamed from: w  reason: collision with root package name */
    private int f11082w;
    private String x;

    /* renamed from: y  reason: collision with root package name */
    private eq f11083y;

    public static class b<T> extends gc<T> {

        /* renamed from: d  reason: collision with root package name */
        public static int f11102d;

        /* renamed from: e  reason: collision with root package name */
        public static int f11103e;

        /* renamed from: b  reason: collision with root package name */
        ey<T> f11104b;

        private ey<T> a() {
            ey<T> eyVar = this.f11104b;
            if (eyVar != null) {
                return eyVar;
            }
            throw new IllegalStateException("Delegate has not been set yet");
        }

        public static int c() {
            int i6 = f11103e;
            int i9 = i6 % 8530869;
            f11103e = i6 + 1;
            if (i9 != 0) {
                return f11102d;
            }
            int id2 = (int) Thread.currentThread().getId();
            f11102d = id2;
            return id2;
        }

        public final T b(gm gmVar) {
            return a().b(gmVar);
        }

        public final ey<T> d() {
            return a();
        }

        public final void b(gr grVar, T t2) {
            a().b(grVar, t2);
        }
    }

    public ea() {
        this(ff.f11276a, f11060e, Collections.emptyMap(), false, false, false, true, false, false, false, true, eq.f11155b, f11059d, 2, 2, Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), f11057a, f11058c, Collections.emptyList());
    }

    private void a(Object obj, Type type, gr grVar) {
        ey<?> d9 = d(gj.d(type));
        boolean i6 = grVar.i();
        grVar.e(true);
        boolean h5 = grVar.h();
        grVar.c(this.f11078s);
        boolean g5 = grVar.g();
        grVar.b(this.f11070k);
        try {
            d9.b(grVar, obj);
            grVar.e(i6);
            grVar.c(h5);
            grVar.b(g5);
        } catch (IOException e9) {
            throw new eg((Throwable) e9);
        } catch (AssertionError e10) {
            StringBuilder sb = new StringBuilder("AssertionError (GSON 2.10): ");
            sb.append(e10.getMessage());
            AssertionError assertionError = new AssertionError(sb.toString());
            assertionError.initCause(e10);
            throw assertionError;
        } catch (Throwable th) {
            grVar.e(i6);
            grVar.c(h5);
            grVar.b(g5);
            throw th;
        }
    }

    public static void b(double d9) {
        if (Double.isNaN(d9) || Double.isInfinite(d9)) {
            StringBuilder sb = new StringBuilder();
            sb.append(d9);
            sb.append(" is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
            throw new IllegalArgumentException(sb.toString());
        }
    }

    private ej e(Object obj, Type type) {
        fw fwVar = new fw();
        a(obj, type, fwVar);
        return fwVar.c();
    }

    public final <T> ey<T> c(ex exVar, gj<T> gjVar) {
        if (!this.j.contains(exVar)) {
            exVar = this.f11069i;
        }
        boolean z9 = false;
        for (ex next : this.j) {
            if (z9) {
                ey<T> a3 = next.a(this, gjVar);
                if (a3 != null) {
                    return a3;
                }
            } else if (next == exVar) {
                z9 = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize ".concat(String.valueOf(gjVar)));
    }

    public final <T> ey<T> d(gj<T> gjVar) {
        boolean z9;
        Objects.requireNonNull(gjVar, "type must not be null");
        ey<T> eyVar = this.f11066f.get(gjVar);
        if (eyVar != null) {
            return eyVar;
        }
        Map map = this.f11065b.get();
        if (map == null) {
            map = new HashMap();
            this.f11065b.set(map);
            z9 = true;
        } else {
            z9 = false;
        }
        b bVar = (b) map.get(gjVar);
        if (bVar != null) {
            return bVar;
        }
        try {
            b bVar2 = new b();
            map.put(gjVar, bVar2);
            for (ex a3 : this.j) {
                ey<T> a7 = a3.a(this, gjVar);
                if (a7 != null) {
                    ey<T> putIfAbsent = this.f11066f.putIfAbsent(gjVar, a7);
                    if (putIfAbsent != null) {
                        a7 = putIfAbsent;
                    }
                    if (bVar2.f11104b == null) {
                        bVar2.f11104b = a7;
                        return a7;
                    }
                    throw new AssertionError();
                }
            }
            throw new IllegalArgumentException("GSON (2.10) cannot handle ".concat(String.valueOf(gjVar)));
        } finally {
            map.remove(gjVar);
            if (z9) {
                this.f11065b.remove();
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{serializeNulls:");
        sb.append(this.f11070k);
        sb.append(",factories:");
        sb.append(this.j);
        sb.append(",instanceCreators:");
        sb.append(this.f11067g);
        sb.append("}");
        return sb.toString();
    }

    private void e(Object obj, Type type, Appendable appendable) {
        try {
            a(obj, type, c(fm.a(appendable)));
        } catch (IOException e9) {
            throw new eg((Throwable) e9);
        }
    }

    public final <T> ey<T> c(Class<T> cls) {
        return d(gj.a(cls));
    }

    public ea(ff ffVar, ee eeVar, Map<Type, ei<?>> map, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, eq eqVar, String str, int i6, int i9, List<ex> list, List<ex> list2, List<ex> list3, er erVar, er erVar2, List<et> list4) {
        final ey eyVar;
        ey eyVar2;
        ey eyVar3;
        boolean z17 = z10;
        boolean z18 = z15;
        boolean z19 = z16;
        eq eqVar2 = eqVar;
        List<et> list5 = list4;
        ArrayList arrayList = new ArrayList(list3);
        arrayList.add(new gs());
        this.f11065b = new ThreadLocal<>();
        this.f11066f = new ConcurrentHashMap();
        this.f11068h = ffVar;
        this.f11074o = eeVar;
        this.f11071l = map;
        this.f11067g = new fa(map, z19, list5);
        this.f11070k = z9;
        this.f11072m = z17;
        this.f11073n = z11;
        this.f11078s = z12;
        this.f11075p = z13;
        this.f11076q = z14;
        this.f11077r = z18;
        this.f11079t = z19;
        this.f11083y = eqVar2;
        this.x = str;
        this.f11082w = i6;
        this.f11081v = i9;
        this.f11080u = list;
        this.f11061A = list2;
        this.f11064D = erVar;
        this.f11062B = erVar2;
        this.f11063C = list5;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(gd.f11512B);
        arrayList2.add(gb.a(erVar));
        arrayList2.add(ffVar);
        arrayList2.addAll(arrayList);
        arrayList2.add(gd.f11548p);
        arrayList2.add(gd.f11540g);
        arrayList2.add(gd.f11536c);
        arrayList2.add(gd.f11534a);
        arrayList2.add(gd.j);
        if (eqVar2 == eq.f11155b) {
            eyVar = gd.f11544l;
        } else {
            eyVar = new ey<Number>() {

                /* renamed from: b  reason: collision with root package name */
                public static int f11090b;

                /* renamed from: c  reason: collision with root package name */
                public static int f11091c;

                public static int c() {
                    int i6 = f11090b;
                    int i9 = i6 % 9706843;
                    f11090b = i6 + 1;
                    if (i9 != 0) {
                        return f11091c;
                    }
                    int myTid = Process.myTid();
                    f11091c = myTid;
                    return myTid;
                }

                public final /* synthetic */ void b(gr grVar, Object obj) {
                    Number number = (Number) obj;
                    if (number == null) {
                        grVar.f();
                    } else {
                        grVar.b(number.toString());
                    }
                }

                public final /* synthetic */ Object b(gm gmVar) {
                    if (gmVar.h() != gi.NULL) {
                        return Long.valueOf(gmVar.o());
                    }
                    gmVar.m();
                    return null;
                }
            };
        }
        arrayList2.add(gd.d(Long.TYPE, Long.class, eyVar));
        Class cls = Double.TYPE;
        if (z18) {
            eyVar2 = gd.f11546n;
        } else {
            eyVar2 = new ey<Number>() {

                /* renamed from: d  reason: collision with root package name */
                public static int f11092d;

                /* renamed from: e  reason: collision with root package name */
                public static int f11093e;

                public final /* synthetic */ void b(gr grVar, Object obj) {
                    Number number = (Number) obj;
                    if (number == null) {
                        grVar.f();
                        return;
                    }
                    double doubleValue = number.doubleValue();
                    ea.b(doubleValue);
                    grVar.b(doubleValue);
                }

                public final /* synthetic */ Object b(gm gmVar) {
                    if (gmVar.h() != gi.NULL) {
                        return Double.valueOf(gmVar.l());
                    }
                    gmVar.m();
                    return null;
                }

                public static int b() {
                    int i6 = f11093e;
                    int i9 = i6 % 7000931;
                    f11093e = i6 + 1;
                    if (i9 != 0) {
                        return f11092d;
                    }
                    int uptimeMillis = (int) SystemClock.uptimeMillis();
                    f11092d = uptimeMillis;
                    return uptimeMillis;
                }
            };
        }
        arrayList2.add(gd.d(cls, Double.class, eyVar2));
        Class cls2 = Float.TYPE;
        if (z18) {
            eyVar3 = gd.f11543k;
        } else {
            eyVar3 = new ey<Number>() {

                /* renamed from: a  reason: collision with root package name */
                public static int f11084a;

                /* renamed from: d  reason: collision with root package name */
                public static int f11085d;

                public static int a() {
                    int i6 = f11084a;
                    int i9 = i6 % 5565834;
                    f11084a = i6 + 1;
                    if (i9 != 0) {
                        return f11085d;
                    }
                    int myPid = Process.myPid();
                    f11085d = myPid;
                    return myPid;
                }

                public final /* synthetic */ void b(gr grVar, Object obj) {
                    Number number = (Number) obj;
                    if (number == null) {
                        grVar.f();
                        return;
                    }
                    float floatValue = number.floatValue();
                    ea.b((double) floatValue);
                    if (!(number instanceof Float)) {
                        number = Float.valueOf(floatValue);
                    }
                    grVar.b(number);
                }

                public final /* synthetic */ Object b(gm gmVar) {
                    if (gmVar.h() != gi.NULL) {
                        return Float.valueOf((float) gmVar.l());
                    }
                    gmVar.m();
                    return null;
                }
            };
        }
        arrayList2.add(gd.d(cls2, Float.class, eyVar3));
        arrayList2.add(fv.a(erVar2));
        arrayList2.add(gd.f11541h);
        arrayList2.add(gd.f11539f);
        arrayList2.add(gd.d(AtomicLong.class, new ey<AtomicLong>() {
            private static final byte[] $$a = null;
            private static final int $$b = 0;
            private static final byte[] $$c = null;
            private static final int $$d = 0;
            private static int $10 = 0;
            private static int $11 = 1;

            /* renamed from: a  reason: collision with root package name */
            private static int f11095a = 1411967287;

            /* renamed from: b  reason: collision with root package name */
            private static int[] f11096b = {-54592907, 1410874703, 1253230147, -1595838751, 1985111867, -2028417766, 189161911, -148478321, 1870050358, 919492125, -1928952525, -1455010804, 1899762423, -46548698, 1476039831, -1834602830, 1775691180, 1463719228};

            /* renamed from: c  reason: collision with root package name */
            private static long f11097c = 111598463488175792L;

            /* renamed from: e  reason: collision with root package name */
            private static char f11098e = 59703;

            /* renamed from: g  reason: collision with root package name */
            private static int f11099g = 0;

            /* renamed from: i  reason: collision with root package name */
            private static int f11100i = 1;

            /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            private static java.lang.String $$e(byte r5, short r6, byte r7) {
                /*
                    byte[] r0 = $$c
                    int r7 = r7 * 3
                    int r1 = 1 - r7
                    int r6 = r6 * 4
                    int r6 = 3 - r6
                    int r5 = 110 - r5
                    byte[] r1 = new byte[r1]
                    r2 = 0
                    int r7 = 0 - r7
                    if (r0 != 0) goto L_0x0016
                    r4 = r7
                    r3 = 0
                    goto L_0x0028
                L_0x0016:
                    r3 = 0
                L_0x0017:
                    byte r4 = (byte) r5
                    int r6 = r6 + 1
                    r1[r3] = r4
                    if (r3 != r7) goto L_0x0024
                    java.lang.String r5 = new java.lang.String
                    r5.<init>(r1, r2)
                    return r5
                L_0x0024:
                    int r3 = r3 + 1
                    byte r4 = r0[r6]
                L_0x0028:
                    int r4 = -r4
                    int r5 = r5 + r4
                    goto L_0x0017
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ea.AnonymousClass5.$$e(byte, short, byte):java.lang.String");
            }

            static {
                init$1();
                init$0();
            }

            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v259, resolved type: java.lang.Object[]} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v261, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r46v7, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v151, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v152, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r46v8, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r46v9, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v153, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r46v10, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r46v11, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r46v12, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v205, resolved type: java.lang.Object[]} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v163, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v9, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r22v9, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v12, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r41v12, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v297, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v12, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v13, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v14, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v14, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v202, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v452, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v588, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r37v11, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r50v20, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r52v13, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r52v14, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r54v14, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r54v15, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r30v19, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r30v20, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v410, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v210, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v211, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r43v28, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r47v10, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r47v11, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r47v12, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r41v38, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r41v39, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r41v41, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v525, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r37v21, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r37v22, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r37v23, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v492, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v493, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v507, resolved type: long} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v824, resolved type: long} */
            /* JADX WARNING: Code restructure failed: missing block: B:152:0x1608, code lost:
                if (((r5 & r6) | (r5 ^ r6)) != 477111747) goto L_0x160a;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:165:0x1705, code lost:
                if (((r5 & r6) | (r5 ^ r6)) == 477111747) goto L_0x1707;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:166:0x1707, code lost:
                r6 = 0;
                r7 = 0;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:168:0x170b, code lost:
                if (r6 >= 28) goto L_0x188d;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:169:0x170d, code lost:
                r5 = r38[r6];
                r8 = -(android.os.Process.getElapsedCpuTime() > 0 ? 1 : (android.os.Process.getElapsedCpuTime() == 0 ? 0 : -1));
                r10 = ((r8 | 13) << 1) - (r8 ^ 13);
                r8 = new java.lang.Object[1];
                l(new int[]{-1320629217, 2098236879, -595879413, 2115900702, -1959307373, -760264766}, r10, r8);
             */
            /* JADX WARNING: Code restructure failed: missing block: B:171:?, code lost:
                r8 = new java.lang.Object[]{((java.lang.String) r8[0]).concat(java.lang.String.valueOf(r5))};
                r9 = com.facetec.sdk.jf.c(649460466);
             */
            /* JADX WARNING: Code restructure failed: missing block: B:172:0x1742, code lost:
                if (r9 != null) goto L_0x1788;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:173:0x1744, code lost:
                r41 = 24 - (android.os.SystemClock.elapsedRealtimeNanos() > 0 ? 1 : (android.os.SystemClock.elapsedRealtimeNanos() == 0 ? 0 : -1));
                r10 = (char) (24219 - (android.view.KeyEvent.getMaxKeyCode() >> 16));
                r9 = (android.view.ViewConfiguration.getDoubleTapTimeout() >> 16) + 2019;
                r12 = (byte) 2;
                r11 = (byte) (r12 - 2);
                r13 = new java.lang.Object[1];
                k(r12, r11, (byte) r11, r13);
                r9 = com.facetec.sdk.jf.c(r41, r10, r9, -164708644, false, (java.lang.String) r13[0], new java.lang.Class[]{r4});
             */
            /* JADX WARNING: Code restructure failed: missing block: B:174:0x1788, code lost:
                r8 = ((java.lang.Long) ((java.lang.reflect.Method) r9).invoke((java.lang.Object) null, r8)).longValue();
             */
            /* JADX WARNING: Code restructure failed: missing block: B:175:0x1795, code lost:
                r10 = (long) 258904559;
                r14 = (long) 530;
                r12 = (long) 529;
                r36 = r3;
                r19 = r4;
                r3 = (long) android.support.v4.media.session.h.h();
                r12 = ((r12 * (((r3 | r10) ^ r1) | (r8 ^ r1))) + ((((((r3 ^ r1) | r10) ^ r1) | ((r10 | r8) ^ r1)) * r12) + ((r14 * r8) + ((r14 * r10) + ((long) 1058))))) + ((long) -1125405539);
                r4 = java.lang.Thread.currentThread().getPriority();
                r3 = ((int) (r12 >> 32)) & ((((~(r4 | 191156107)) | 174115465) * 433) + ((((~(-1628382519 | r4)) | 191156107) * -433) + (((~((~r4) | 1802497983)) * 433) - 976530996)));
                r5 = (int) android.os.SystemClock.elapsedRealtime();
                r8 = ~(1053038215 | r5);
                r9 = ~r5;
                r4 = ((int) r12) & ((((~(r5 | 384188194)) | (~(-1053038216 | r9))) * 406) + (((~(-2238753 | r9)) * -406) + (((r8 | (~(-381949443 | r9))) * -406) + 1887572007)));
             */
            /* JADX WARNING: Code restructure failed: missing block: B:176:0x1832, code lost:
                if (((r3 & r4) | (r3 ^ r4)) != 0) goto L_0x183e;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:177:0x1834, code lost:
                f11100i = (f11099g + 37) % 128;
                r3 = 0;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:178:0x183e, code lost:
                r3 = 1;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:179:0x183f, code lost:
                r4 = com.facetec.sdk.rc.a();
                r5 = r3 * 866;
                r8 = -(-(r7 * -864));
                r9 = (r5 ^ r8) + ((r5 & r8) << 1);
                r5 = ~r7;
                r8 = ~r3;
                r10 = ~r4;
                r8 = ~(r8 | r10);
                r5 = (((r5 & r8) | (r5 ^ r8)) * -865) + r9;
                r8 = (~((r3 ^ r4) | (r3 & r4))) * 865;
                r9 = (r5 & r8) + (r5 | r8);
                r5 = ~r7;
                r4 = ~r4;
                r4 = ~((r4 & r5) | (r5 ^ r4));
                r3 = ~((r3 & r10) | (r10 ^ r3));
                r3 = ((r3 & r4) | (r4 ^ r3)) * 865;
                r7 = ((r9 | r3) << 1) - (r3 ^ r9);
                r6 = ((r6 | 1) << 1) - (r6 ^ 1);
                r4 = r19;
                r3 = r36;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:180:0x188d, code lost:
                r36 = r3;
                r19 = r4;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:181:0x1899, code lost:
                if (((double) r7) < 25.2d) goto L_0x189e;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:182:0x189b, code lost:
                r3 = true;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:289:0x2300, code lost:
                if (r3 == false) goto L_0x2302;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:469:0x2d74, code lost:
                if (r8 != null) goto L_0x2d61;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:499:0x2e9c, code lost:
                r7 = com.facetec.sdk.qc.b.AnonymousClass4.d();
                r7 = (r7 & 360894119) | (360894119 ^ r7);
                r8 = ~r7;
                r9 = -341805512 - (~(((r8 & 276955649) | (276955649 ^ r8)) * -196));
                r7 = -(-(((~r7) | 83938470) * 196));
                r8 = (r9 & r7) + (r7 | r9);
                r7 = com.facetec.sdk.FaceTecIDScanCustomization.c();
                r9 = ~r7;
                r11 = (((~((47741527 ^ r9) | (47741527 & r9))) | (~(-379969798 | r7))) * 217) - 1271852384;
                r7 = ~(r7 | 47741527);
                r7 = ((r7 & 338002176) | (338002176 ^ r7)) * 217;
                r10 = (r11 & r7) + (r7 | r11);
                r7 = ~((-379969798 ^ r9) | (r9 & -379969798));
                r7 = ((r7 & -47741528) | (-47741528 ^ r7)) * 217;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:500:0x2f01, code lost:
                if (r8 > ((r10 ^ r7) + ((r7 & r10) << 1))) goto L_0x2f05;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:501:0x2f03, code lost:
                r7 = false;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:502:0x2f05, code lost:
                r7 = true;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:503:0x2f06, code lost:
                if (r7 == false) goto L_0x2f10;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:504:0x2f08, code lost:
                r6 = r6 - -1;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:506:?, code lost:
                r4.close();
             */
            /* JADX WARNING: Code restructure failed: missing block: B:510:?, code lost:
                r6 = r6 / 0;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:527:0x2f34, code lost:
                if (r4 == null) goto L_0x2f37;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:60:0x06e3, code lost:
                if (((r5 & r8) | (r8 ^ r5)) != 477111747) goto L_0x06e8;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:70:0x080d, code lost:
                if (((r5 & r6) | (r5 ^ r6)) != -1032769152) goto L_0x080f;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:80:0x0924, code lost:
                if (((r5 & r6) | (r5 ^ r6)) == 542074309) goto L_0x0a3d;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:87:0x0a3b, code lost:
                if (((r6 & r7) | (r6 ^ r7)) == 542074309) goto L_0x0a3d;
             */
            /* JADX WARNING: Multi-variable type inference failed */
            /* JADX WARNING: Removed duplicated region for block: B:112:0x0c67  */
            /* JADX WARNING: Removed duplicated region for block: B:232:0x1de8  */
            /* JADX WARNING: Removed duplicated region for block: B:234:0x1ead  */
            /* JADX WARNING: Removed duplicated region for block: B:342:0x2473 A[Catch:{ all -> 0x242c, all -> 0x2383, Exception -> 0x245b }] */
            /* JADX WARNING: Removed duplicated region for block: B:343:0x2474 A[Catch:{ all -> 0x242c, all -> 0x2383, Exception -> 0x245b }] */
            /* JADX WARNING: Removed duplicated region for block: B:345:0x2477  */
            /* JADX WARNING: Removed duplicated region for block: B:347:0x24f9  */
            /* JADX WARNING: Removed duplicated region for block: B:464:0x2d6f A[SYNTHETIC, Splitter:B:464:0x2d6f] */
            /* JADX WARNING: Removed duplicated region for block: B:481:0x2d8f  */
            /* JADX WARNING: Removed duplicated region for block: B:483:0x2e40  */
            /* JADX WARNING: Removed duplicated region for block: B:522:0x2f2f A[SYNTHETIC, Splitter:B:522:0x2f2f] */
            /* JADX WARNING: Removed duplicated region for block: B:530:0x2f3a  */
            /* JADX WARNING: Removed duplicated region for block: B:532:0x2f3d  */
            /* JADX WARNING: Removed duplicated region for block: B:534:0x2f41  */
            /* JADX WARNING: Removed duplicated region for block: B:604:0x37c1 A[RETURN] */
            /* JADX WARNING: Removed duplicated region for block: B:605:0x37c2 A[SYNTHETIC, Splitter:B:605:0x37c2] */
            /* JADX WARNING: Removed duplicated region for block: B:694:0x42e7  */
            /* JADX WARNING: Removed duplicated region for block: B:698:0x43e5  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public static java.lang.Object[] d$596e44df(java.lang.Object r97) {
                /*
                    r6 = -1
                    r10 = 16
                    r12 = 2
                    r15 = 4
                    r4 = 0
                    r7 = 1
                    int r18 = f11100i
                    r19 = r18 | 25
                    int r19 = r19 << 1
                    r18 = r18 ^ 25
                    int r9 = r19 - r18
                    int r9 = r9 % 128
                    f11099g = r9
                    r9 = 179889082(0xab8e3ba, float:1.7804217E-32)
                    java.lang.Object r9 = com.facetec.sdk.jf.c((int) r9)     // Catch:{ all -> 0x0056 }
                    r13 = 48
                    r1 = 24
                    if (r9 != 0) goto L_0x005a
                    int r9 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x0056 }
                    int r9 = r9 >> r10
                    int r21 = r9 + 24
                    int r9 = android.graphics.Color.red(r4)     // Catch:{ all -> 0x0056 }
                    char r9 = (char) r9     // Catch:{ all -> 0x0056 }
                    char r5 = android.text.AndroidCharacter.getMirror(r13)     // Catch:{ all -> 0x0056 }
                    int r5 = 1900 - r5
                    byte r13 = (byte) r12     // Catch:{ all -> 0x0056 }
                    int r1 = r13 + -2
                    byte r1 = (byte) r1     // Catch:{ all -> 0x0056 }
                    byte r8 = (byte) r1     // Catch:{ all -> 0x0056 }
                    java.lang.Object[] r3 = new java.lang.Object[r7]     // Catch:{ all -> 0x0056 }
                    k(r13, r1, r8, r3)     // Catch:{ all -> 0x0056 }
                    r1 = r3[r4]     // Catch:{ all -> 0x0056 }
                    r26 = r1
                    java.lang.String r26 = (java.lang.String) r26     // Catch:{ all -> 0x0056 }
                    java.lang.Class[] r1 = new java.lang.Class[r4]     // Catch:{ all -> 0x0056 }
                    r24 = -635197548(0xffffffffda23a794, float:-1.15161688E16)
                    r25 = 0
                    r22 = r9
                    r23 = r5
                    r27 = r1
                    java.lang.Object r9 = com.facetec.sdk.jf.c(r21, r22, r23, r24, r25, r26, r27)     // Catch:{ all -> 0x0056 }
                    goto L_0x005a
                L_0x0056:
                    r0 = move-exception
                    r1 = r0
                    goto L_0x444a
                L_0x005a:
                    java.lang.reflect.Method r9 = (java.lang.reflect.Method) r9     // Catch:{ all -> 0x0056 }
                    r1 = 0
                    java.lang.Object r3 = r9.invoke(r1, r1)     // Catch:{ all -> 0x0056 }
                    java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x0056 }
                    long r8 = r3.longValue()     // Catch:{ all -> 0x0056 }
                    r3 = -1715937477(0xffffffff99b8df3b, float:-1.9115316E-23)
                    long r10 = (long) r3
                    java.lang.Runtime r3 = java.lang.Runtime.getRuntime()
                    long r13 = r3.maxMemory()
                    int r3 = (int) r13
                    r13 = 610(0x262, float:8.55E-43)
                    long r13 = (long) r13
                    r5 = 306(0x132, float:4.29E-43)
                    long r4 = (long) r5
                    long r25 = r4 * r10
                    long r25 = r25 + r13
                    long r4 = r4 * r8
                    long r4 = r4 + r25
                    r13 = 305(0x131, float:4.27E-43)
                    long r13 = (long) r13
                    long r25 = r10 | r8
                    long r1 = (long) r6
                    long r25 = r25 ^ r1
                    long r6 = (long) r3
                    long r33 = r10 | r6
                    long r33 = r33 ^ r1
                    long r25 = r25 | r33
                    long r25 = r25 * r13
                    long r25 = r25 + r4
                    long r3 = r8 ^ r1
                    long r5 = r6 ^ r1
                    long r5 = r5 | r10
                    long r5 = r5 ^ r1
                    long r3 = r3 | r5
                    long r13 = r13 * r3
                    long r13 = r13 + r25
                    r3 = -279583257(0xffffffffef55e5e7, float:-6.619824E28)
                    long r3 = (long) r3
                    long r13 = r13 + r3
                    r3 = 32
                    long r4 = r13 >> r3
                    int r5 = (int) r4
                    java.lang.Runtime r4 = java.lang.Runtime.getRuntime()
                    long r6 = r4.freeMemory()
                    int r4 = (int) r6
                    int r4 = ~r4
                    r6 = -528641(0xfffffffffff7eeff, float:NaN)
                    r6 = r6 | r4
                    int r6 = r6 * 184
                    r7 = 126550554(0x78b021a, float:2.091563E-34)
                    int r6 = r6 + r7
                    r7 = -207494491(0xfffffffff3a1e2a5, float:-2.5651754E31)
                    r4 = r4 | r7
                    int r4 = ~r4
                    r7 = 1851158111(0x6e566e5f, float:1.6590806E28)
                    r4 = r4 | r7
                    int r4 = r4 * 184
                    int r4 = r4 + r6
                    r4 = r4 & r5
                    int r5 = (int) r13
                    int r6 = android.os.Process.myUid()
                    int r7 = ~r6
                    r8 = -1553676181(0xffffffffa364c86b, float:-1.2402345E-17)
                    r9 = r8 | r7
                    int r9 = ~r9
                    r10 = 1304064705(0x4dba72c1, float:3.91010336E8)
                    r9 = r9 | r10
                    int r9 = r9 * -90
                    r11 = -1687905466(0xffffffff9b649b46, float:-1.890989E-22)
                    int r9 = r9 + r11
                    r11 = r8 | r6
                    int r11 = ~r11
                    r13 = -1572566998(0xffffffffa244882a, float:-2.6635038E-18)
                    r11 = r11 | r13
                    int r11 = r11 * -45
                    int r11 = r11 + r9
                    r9 = -1304064706(0xffffffffb2458d3e, float:-1.1499024E-8)
                    r6 = r6 | r9
                    int r6 = ~r6
                    r6 = r6 | r8
                    r7 = r7 | r10
                    int r7 = ~r7
                    r6 = r6 | r7
                    int r6 = r6 * 45
                    int r6 = r6 + r11
                    r5 = r5 & r6
                    r6 = r4 ^ r5
                    r4 = r4 & r5
                    r4 = r4 | r6
                    r6 = 1198390208(0x476dfbc0, float:60923.75)
                    r7 = -1198390209(0xffffffffb892043f, float:-6.9626134E-5)
                    if (r4 == 0) goto L_0x01bd
                    int r1 = f11100i
                    r2 = r1 ^ 117(0x75, float:1.64E-43)
                    r1 = r1 & 117(0x75, float:1.64E-43)
                    r3 = 1
                    int r1 = r1 << r3
                    int r2 = r2 + r1
                    int r2 = r2 % 128
                    f11099g = r2
                    java.lang.Object[] r1 = new java.lang.Object[r15]
                    int[] r2 = new int[r3]
                    r1[r3] = r2
                    int[] r2 = new int[r3]
                    r1[r12] = r2
                    int[] r4 = new int[r3]
                    r3 = 3
                    r1[r3] = r4
                    int[] r4 = (int[]) r4
                    r3 = 0
                    r4[r3] = r3
                    int[] r2 = (int[]) r2
                    r4 = 271(0x10f, float:3.8E-43)
                    r2[r3] = r4
                    r2 = 0
                    r1[r3] = r2
                    int r2 = android.os.Process.myTid()
                    int r3 = ~r2
                    r4 = -936329047(0xffffffffc830c0a9, float:-180994.64)
                    r4 = r4 | r3
                    int r4 = ~r4
                    r5 = -682493663(0xffffffffd751f921, float:-2.30867931E14)
                    r4 = r4 | r5
                    int r4 = r4 * 519
                    r8 = 1657257782(0x62c7bf36, float:1.8423401E21)
                    int r4 = r4 + r8
                    r8 = -546178647(0xffffffffdf71f9a9, float:-1.7436153E19)
                    r3 = r3 | r8
                    int r3 = ~r3
                    r8 = -136315017(0xfffffffff7dfff77, float:-9.086435E33)
                    r8 = r8 | r2
                    int r8 = ~r8
                    r3 = r3 | r8
                    int r3 = r3 * -519
                    int r3 = r3 + r4
                    r2 = r2 | r5
                    int r2 = ~r2
                    r4 = 936329046(0x37cf3f56, float:2.4705816E-5)
                    r2 = r2 | r4
                    int r2 = r2 * 519
                    int r2 = r2 + r3
                    r3 = 16
                    r4 = r2 & 16
                    r2 = r2 | r3
                    int r4 = r4 + r2
                    int r2 = com.facetec.sdk.ae.a.a()
                    int r3 = r4 * -445
                    r5 = 707698301(0x2a2e9e7d, float:1.5509291E-13)
                    int r3 = r3 + r5
                    int r5 = ~r4
                    r8 = r5 ^ r6
                    r9 = r5 & r6
                    r8 = r8 | r9
                    int r8 = ~r8
                    int r9 = ~r2
                    r10 = r6 ^ r9
                    r9 = r9 & r6
                    r9 = r9 | r10
                    int r9 = ~r9
                    r10 = r8 ^ r9
                    r8 = r8 & r9
                    r8 = r8 | r10
                    int r8 = r8 * 446
                    int r8 = -r8
                    int r8 = -r8
                    int r8 = ~r8
                    int r3 = r3 - r8
                    r8 = 1
                    int r3 = r3 - r8
                    int r8 = ~r4
                    r9 = r8 ^ r7
                    r7 = r7 & r8
                    r7 = r7 | r9
                    int r7 = ~r7
                    r8 = r6 ^ r4
                    r4 = r4 & r6
                    r4 = r4 | r8
                    r8 = r4 ^ r2
                    r2 = r2 & r4
                    r2 = r2 | r8
                    int r2 = ~r2
                    r4 = r7 ^ r2
                    r2 = r2 & r7
                    r2 = r2 | r4
                    int r2 = r2 * 446
                    int r2 = r2 + r3
                    r3 = r5 | r6
                    int r3 = ~r3
                    int r3 = r3 * 446
                    int r3 = r3 + r2
                    int r2 = r3 << 13
                    r4 = r3 & r2
                    int r4 = ~r4
                    r2 = r2 | r3
                    r2 = r2 & r4
                    int r3 = r2 >>> 17
                    int r4 = ~r3
                    r4 = r4 & r2
                    int r2 = ~r2
                    r2 = r2 & r3
                    r2 = r2 | r4
                    r3 = 5
                    int r3 = r2 << 5
                    int r4 = ~r3
                    r4 = r4 & r2
                    int r2 = ~r2
                    r2 = r2 & r3
                    r2 = r2 | r4
                    r4 = 1
                    r3 = r1[r4]
                    int[] r3 = (int[]) r3
                    r8 = 0
                    r3[r8] = r2
                    return r1
                L_0x01bd:
                    r4 = 1
                    r8 = 0
                    r9 = 6
                    int[] r10 = new int[r9]
                    r10 = {-2058048486, -914135114, -1714027770, -447165429, 30485633, -296432706} // fill-array
                    int r9 = android.os.Process.myTid()
                    int r9 = r9 >> 22
                    r11 = 11
                    int r9 = r9 + r11
                    java.lang.Object[] r11 = new java.lang.Object[r4]
                    l(r10, r9, r11)
                    r9 = r11[r8]
                    java.lang.String r9 = (java.lang.String) r9
                    java.lang.Object[] r10 = new java.lang.Object[r4]     // Catch:{ all -> 0x0056 }
                    r10[r8] = r9     // Catch:{ all -> 0x0056 }
                    r4 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                    java.lang.Object r8 = com.facetec.sdk.jf.c((int) r4)     // Catch:{ all -> 0x0056 }
                    java.lang.Class<java.lang.String> r4 = java.lang.String.class
                    if (r8 != 0) goto L_0x022a
                    int r8 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x0056 }
                    r5 = 16
                    int r8 = r8 >> r5
                    r9 = 24
                    int r33 = r8 + 24
                    int r8 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x0056 }
                    int r8 = r8 >> r5
                    r9 = 52382(0xcc9e, float:7.3403E-41)
                    int r8 = r8 + r9
                    char r8 = (char) r8     // Catch:{ all -> 0x0056 }
                    r9 = 0
                    int r11 = android.view.KeyEvent.getDeadChar(r9, r9)     // Catch:{ all -> 0x0056 }
                    int r9 = r11 + 1923
                    byte[] r11 = $$a     // Catch:{ all -> 0x0056 }
                    int r11 = r11.length     // Catch:{ all -> 0x0056 }
                    byte r11 = (byte) r11     // Catch:{ all -> 0x0056 }
                    int r14 = r11 + -4
                    byte r14 = (byte) r14     // Catch:{ all -> 0x0056 }
                    byte r5 = (byte) r14     // Catch:{ all -> 0x0056 }
                    r13 = 1
                    java.lang.Object[] r6 = new java.lang.Object[r13]     // Catch:{ all -> 0x0056 }
                    k(r11, r14, r5, r6)     // Catch:{ all -> 0x0056 }
                    r5 = 0
                    r6 = r6[r5]     // Catch:{ all -> 0x0056 }
                    r38 = r6
                    java.lang.String r38 = (java.lang.String) r38     // Catch:{ all -> 0x0056 }
                    java.lang.Class[] r6 = new java.lang.Class[r13]     // Catch:{ all -> 0x0056 }
                    r6[r5] = r4     // Catch:{ all -> 0x0056 }
                    r36 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                    r37 = 0
                    r34 = r8
                    r35 = r9
                    r39 = r6
                    java.lang.Object r8 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)     // Catch:{ all -> 0x0056 }
                L_0x022a:
                    java.lang.reflect.Method r8 = (java.lang.reflect.Method) r8     // Catch:{ all -> 0x0056 }
                    r5 = 0
                    java.lang.Object r6 = r8.invoke(r5, r10)     // Catch:{ all -> 0x0056 }
                    r8 = 0
                    r10 = 0
                    java.lang.String r11 = ""
                    if (r6 == 0) goto L_0x0c63
                    r5 = 0
                    int r33 = android.view.View.getDefaultSize(r5, r5)
                    int r5 = android.view.ViewConfiguration.getPressedStateDuration()
                    r13 = 16
                    int r14 = r5 >> 16
                    int r13 = -r14
                    int r13 = ~r13
                    int r13 = 6792 - r13
                    char r13 = (char) r13
                    r14 = 1
                    java.lang.Object[] r5 = new java.lang.Object[r14]
                    java.lang.String r34 = "잇䆙㴂혿"
                    java.lang.String r36 = "愨ไ褛椚"
                    java.lang.String r37 = "ኽ떩ﴌ๭淹䃚"
                    r35 = r13
                    r38 = r5
                    m(r33, r34, r35, r36, r37, r38)
                    r13 = 0
                    r5 = r5[r13]
                    java.lang.String r5 = (java.lang.String) r5
                    int r33 = android.graphics.Color.argb(r13, r13, r13, r13)
                    int r14 = android.graphics.ImageFormat.getBitsPerPixel(r13)
                    int r13 = -r14
                    int r14 = com.facetec.sdk.ps.a.b()
                    int r7 = r13 * 375
                    int r7 = r7 + 747
                    int r15 = ~r13
                    int r3 = ~r15
                    r3 = r3 | r15
                    int r3 = ~r3
                    int r14 = ~r14
                    r15 = r14 ^ r13
                    r34 = r14 & r13
                    r15 = r15 | r34
                    int r15 = ~r15
                    r34 = r3 ^ r15
                    r3 = r3 & r15
                    r3 = r34 | r3
                    int r3 = r3 * -374
                    int r3 = -r3
                    int r3 = -r3
                    r15 = r7 ^ r3
                    r3 = r3 & r7
                    r7 = 1
                    int r3 = r3 << r7
                    int r15 = r15 + r3
                    int r3 = ~r13
                    int r3 = r3 * 748
                    int r3 = -r3
                    int r3 = -r3
                    r32 = r15 | r3
                    int r34 = r32 << 1
                    r3 = r3 ^ r15
                    int r34 = r34 - r3
                    int r3 = ~r13
                    int r3 = ~r3
                    r7 = r14 ^ r13
                    r13 = r13 & r14
                    r7 = r7 | r13
                    int r7 = ~r7
                    r13 = r3 ^ r7
                    r3 = r3 & r7
                    r3 = r3 | r13
                    int r3 = r3 * 374
                    int r3 = -r3
                    int r3 = -r3
                    r7 = r34 | r3
                    r13 = 1
                    int r7 = r7 << r13
                    r3 = r34 ^ r3
                    int r7 = r7 - r3
                    char r3 = (char) r7
                    java.lang.Object[] r7 = new java.lang.Object[r13]
                    java.lang.String r34 = "잇䆙㴂혿"
                    java.lang.String r36 = "⭘㷍跭銤"
                    java.lang.String r37 = "Ვᇭꍛꪕﾌ忧"
                    r35 = r3
                    r38 = r7
                    m(r33, r34, r35, r36, r37, r38)
                    r3 = 0
                    r7 = r7[r3]
                    java.lang.String r7 = (java.lang.String) r7
                    java.lang.String[] r5 = new java.lang.String[]{r5, r7}
                    java.lang.Object[] r7 = new java.lang.Object[r12]     // Catch:{ all -> 0x0056 }
                    r13 = 1
                    r7[r13] = r5     // Catch:{ all -> 0x0056 }
                    r7[r3] = r6     // Catch:{ all -> 0x0056 }
                    r5 = 1111658202(0x42428eda, float:48.639503)
                    java.lang.Object r5 = com.facetec.sdk.jf.c((int) r5)     // Catch:{ all -> 0x0056 }
                    if (r5 != 0) goto L_0x0314
                    float r5 = android.util.TypedValue.complexToFloat(r3)     // Catch:{ all -> 0x0056 }
                    int r5 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
                    r6 = 24
                    int r41 = r5 + 24
                    int r5 = android.view.Gravity.getAbsoluteGravity(r3, r3)     // Catch:{ all -> 0x0056 }
                    char r5 = (char) r5     // Catch:{ all -> 0x0056 }
                    long r13 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x0056 }
                    int r6 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
                    int r6 = r6 + 830
                    byte r13 = (byte) r3     // Catch:{ all -> 0x0056 }
                    byte r14 = (byte) r13     // Catch:{ all -> 0x0056 }
                    byte r15 = (byte) r14     // Catch:{ all -> 0x0056 }
                    r10 = 1
                    java.lang.Object[] r8 = new java.lang.Object[r10]     // Catch:{ all -> 0x0056 }
                    k(r13, r14, r15, r8)     // Catch:{ all -> 0x0056 }
                    r8 = r8[r3]     // Catch:{ all -> 0x0056 }
                    r46 = r8
                    java.lang.String r46 = (java.lang.String) r46     // Catch:{ all -> 0x0056 }
                    java.lang.Class[] r8 = new java.lang.Class[r12]     // Catch:{ all -> 0x0056 }
                    r8[r3] = r4     // Catch:{ all -> 0x0056 }
                    java.lang.Class<java.lang.String[]> r3 = java.lang.String[].class
                    r9 = 1
                    r8[r9] = r3     // Catch:{ all -> 0x0056 }
                    r44 = -1831220492(0xffffffff92d9caf4, float:-1.3744657E-27)
                    r45 = 0
                    r42 = r5
                    r43 = r6
                    r47 = r8
                    java.lang.Object r5 = com.facetec.sdk.jf.c(r41, r42, r43, r44, r45, r46, r47)     // Catch:{ all -> 0x0056 }
                L_0x0314:
                    java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch:{ all -> 0x0056 }
                    r3 = 0
                    java.lang.Object r5 = r5.invoke(r3, r7)     // Catch:{ all -> 0x0056 }
                    java.lang.Long r5 = (java.lang.Long) r5     // Catch:{ all -> 0x0056 }
                    long r5 = r5.longValue()     // Catch:{ all -> 0x0056 }
                    r3 = 519887859(0x1efcdbf3, float:2.6772507E-20)
                    long r7 = (long) r3
                    java.lang.Thread r3 = java.lang.Thread.currentThread()
                    long r9 = r3.getId()
                    int r3 = (int) r9
                    r9 = 371(0x173, float:5.2E-43)
                    long r9 = (long) r9
                    long r13 = r9 * r7
                    long r9 = r9 * r5
                    long r9 = r9 + r13
                    r13 = -370(0xfffffffffffffe8e, float:NaN)
                    long r13 = (long) r13
                    long r36 = r5 ^ r1
                    r41 = r13
                    long r12 = (long) r3
                    long r43 = r12 ^ r1
                    long r45 = r36 | r43
                    long r45 = r45 ^ r1
                    long r47 = r7 ^ r1
                    long r49 = r47 | r12
                    long r49 = r49 ^ r1
                    long r45 = r45 | r49
                    long r45 = r45 * r41
                    long r45 = r45 + r9
                    long r9 = r47 | r43
                    long r9 = r9 ^ r1
                    long r12 = r36 | r12
                    long r12 = r12 ^ r1
                    long r9 = r9 | r12
                    long r5 = r5 | r7
                    long r5 = r5 ^ r1
                    long r7 = r9 | r5
                    long r13 = r41 * r7
                    long r13 = r13 + r45
                    r3 = 370(0x172, float:5.18E-43)
                    long r7 = (long) r3
                    long r7 = r7 * r5
                    long r7 = r7 + r13
                    r3 = -1072974216(0xffffffffc00bb678, float:-2.183012)
                    long r5 = (long) r3
                    long r7 = r7 + r5
                    r3 = 32
                    long r5 = r7 >> r3
                    int r3 = (int) r5
                    int r5 = java.lang.Thread.activeCount()
                    r6 = 1158152226(0x45080022, float:2176.0083)
                    r9 = r5 | r6
                    int r9 = r9 * 988
                    r10 = -1495844406(0xffffffffa6d739ca, float:-1.4934286E-15)
                    int r9 = r9 + r10
                    int r10 = ~r5
                    r12 = -989265882(0xffffffffc5090026, float:-2192.0093)
                    r12 = r12 | r10
                    int r12 = ~r12
                    r13 = 278943104(0x10a05580, float:6.3240606E-29)
                    r12 = r12 | r13
                    int r12 = r12 * -1976
                    int r12 = r12 + r9
                    r9 = 1868475003(0x6f5eaa7b, float:6.891177E28)
                    r5 = r5 | r9
                    int r5 = ~r5
                    r5 = r5 | r6
                    r6 = -1868475004(0xffffffff90a15584, float:-6.363506E-29)
                    r6 = r6 | r10
                    int r6 = ~r6
                    r5 = r5 | r6
                    int r5 = r5 * 988
                    int r5 = r5 + r12
                    r3 = r3 & r5
                    int r5 = (int) r7
                    java.lang.Thread r6 = java.lang.Thread.currentThread()
                    int r6 = r6.getPriority()
                    int r7 = ~r6
                    r8 = 537231433(0x20058049, float:1.1307984E-19)
                    r8 = r8 | r7
                    int r8 = r8 * -192
                    r9 = 1788176917(0x6a956a15, float:9.031545E25)
                    int r8 = r8 + r9
                    r9 = 902292985(0x35c7e5f9, float:1.4893586E-6)
                    r9 = r9 | r7
                    int r9 = ~r9
                    r10 = -1072164858(0xffffffffc0181006, float:-2.375978)
                    r9 = r9 | r10
                    int r9 = r9 * -384
                    int r9 = r9 + r8
                    r8 = 1072164857(0x3fe7eff9, float:1.8120109)
                    r8 = r8 | r6
                    int r8 = ~r8
                    r10 = -169871873(0xfffffffff5dff5ff, float:-5.678084E32)
                    r7 = r7 | r10
                    int r7 = ~r7
                    r7 = r7 | r8
                    r8 = -365061553(0xffffffffea3d9a4f, float:-5.730392E25)
                    r6 = r6 | r8
                    int r6 = ~r6
                    r6 = r6 | r7
                    int r6 = r6 * 192
                    int r6 = r6 + r9
                    r5 = r5 & r6
                    r6 = r3 ^ r5
                    r3 = r3 & r5
                    r3 = r3 | r6
                    if (r3 == 0) goto L_0x0c63
                    r3 = 1234301130(0x4991f0ca, float:1195545.2)
                    r5 = 48
                    int r6 = android.text.TextUtils.lastIndexOf(r11, r5)
                    int r41 = r6 + r3
                    r3 = 0
                    int r5 = android.view.View.resolveSize(r3, r3)
                    char r3 = (char) r5
                    r5 = 1
                    java.lang.Object[] r6 = new java.lang.Object[r5]
                    java.lang.String r42 = "잇䆙㴂혿"
                    java.lang.String r44 = "짵釰义㕣"
                    java.lang.String r45 = "朱╊؏鍣ᥬ?쉮핕黅㛫礉㼁馇䠻뽝?邱ꗮ⦄"
                    r43 = r3
                    r46 = r6
                    m(r41, r42, r43, r44, r45, r46)
                    r3 = 0
                    r5 = r6[r3]
                    java.lang.String r5 = (java.lang.String) r5
                    r6 = 1
                    java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ all -> 0x0056 }
                    r7[r3] = r5     // Catch:{ all -> 0x0056 }
                    r5 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                    java.lang.Object r6 = com.facetec.sdk.jf.c((int) r5)     // Catch:{ all -> 0x0056 }
                    if (r6 != 0) goto L_0x044c
                    r8 = 0
                    int r5 = android.widget.ExpandableListView.getPackedPositionGroup(r8)     // Catch:{ all -> 0x0056 }
                    r6 = 24
                    int r41 = 24 - r5
                    int r5 = android.graphics.Color.argb(r3, r3, r3, r3)     // Catch:{ all -> 0x0056 }
                    r6 = 52382(0xcc9e, float:7.3403E-41)
                    int r5 = r5 + r6
                    char r5 = (char) r5     // Catch:{ all -> 0x0056 }
                    int r6 = android.graphics.drawable.Drawable.resolveOpacity(r3, r3)     // Catch:{ all -> 0x0056 }
                    int r3 = r6 + 1923
                    byte[] r6 = $$a     // Catch:{ all -> 0x0056 }
                    int r6 = r6.length     // Catch:{ all -> 0x0056 }
                    byte r6 = (byte) r6     // Catch:{ all -> 0x0056 }
                    r8 = 4
                    int r9 = r6 + -4
                    byte r8 = (byte) r9     // Catch:{ all -> 0x0056 }
                    byte r9 = (byte) r8     // Catch:{ all -> 0x0056 }
                    r10 = 1
                    java.lang.Object[] r12 = new java.lang.Object[r10]     // Catch:{ all -> 0x0056 }
                    k(r6, r8, r9, r12)     // Catch:{ all -> 0x0056 }
                    r6 = 0
                    r8 = r12[r6]     // Catch:{ all -> 0x0056 }
                    r46 = r8
                    java.lang.String r46 = (java.lang.String) r46     // Catch:{ all -> 0x0056 }
                    java.lang.Class[] r8 = new java.lang.Class[r10]     // Catch:{ all -> 0x0056 }
                    r8[r6] = r4     // Catch:{ all -> 0x0056 }
                    r44 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                    r45 = 0
                    r42 = r5
                    r43 = r3
                    r47 = r8
                    java.lang.Object r6 = com.facetec.sdk.jf.c(r41, r42, r43, r44, r45, r46, r47)     // Catch:{ all -> 0x0056 }
                L_0x044c:
                    java.lang.reflect.Method r6 = (java.lang.reflect.Method) r6     // Catch:{ all -> 0x0056 }
                    r3 = 0
                    java.lang.Object r6 = r6.invoke(r3, r7)     // Catch:{ all -> 0x0056 }
                    r3 = 16
                    int[] r7 = new int[r3]
                    r7 = {1924575306, -1901145275, -601419136, -686936669, -385846744, 945488504, -793735972, 783829154, -571238379, 2050593886, 198878302, 230999005, 934261977, 1844788266, 1281959660, -2029858716} // fill-array
                    r3 = 0
                    int r8 = android.graphics.Color.blue(r3)
                    int r8 = -r8
                    r9 = r8 | 30
                    r10 = 1
                    int r9 = r9 << r10
                    r8 = r8 ^ 30
                    int r9 = r9 - r8
                    java.lang.Object[] r8 = new java.lang.Object[r10]
                    l(r7, r9, r8)
                    r7 = r8[r3]
                    java.lang.String r7 = (java.lang.String) r7
                    java.lang.Object[] r8 = new java.lang.Object[r10]     // Catch:{ all -> 0x0056 }
                    r8[r3] = r7     // Catch:{ all -> 0x0056 }
                    r7 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                    java.lang.Object r9 = com.facetec.sdk.jf.c((int) r7)     // Catch:{ all -> 0x0056 }
                    if (r9 != 0) goto L_0x04c2
                    int r7 = android.graphics.Color.blue(r3)     // Catch:{ all -> 0x0056 }
                    r9 = 24
                    int r41 = 24 - r7
                    long r9 = android.widget.ExpandableListView.getPackedPositionForGroup(r3)     // Catch:{ all -> 0x0056 }
                    r12 = 0
                    int r7 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
                    r9 = 52382(0xcc9e, float:7.3403E-41)
                    int r7 = r9 - r7
                    char r7 = (char) r7     // Catch:{ all -> 0x0056 }
                    int r9 = android.view.KeyEvent.normalizeMetaState(r3)     // Catch:{ all -> 0x0056 }
                    int r3 = 1923 - r9
                    byte[] r9 = $$a     // Catch:{ all -> 0x0056 }
                    int r9 = r9.length     // Catch:{ all -> 0x0056 }
                    byte r9 = (byte) r9     // Catch:{ all -> 0x0056 }
                    r10 = 4
                    int r12 = r9 + -4
                    byte r10 = (byte) r12     // Catch:{ all -> 0x0056 }
                    byte r12 = (byte) r10     // Catch:{ all -> 0x0056 }
                    r13 = 1
                    java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x0056 }
                    k(r9, r10, r12, r14)     // Catch:{ all -> 0x0056 }
                    r9 = 0
                    r10 = r14[r9]     // Catch:{ all -> 0x0056 }
                    r46 = r10
                    java.lang.String r46 = (java.lang.String) r46     // Catch:{ all -> 0x0056 }
                    java.lang.Class[] r10 = new java.lang.Class[r13]     // Catch:{ all -> 0x0056 }
                    r10[r9] = r4     // Catch:{ all -> 0x0056 }
                    r44 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                    r45 = 0
                    r42 = r7
                    r43 = r3
                    r47 = r10
                    java.lang.Object r9 = com.facetec.sdk.jf.c(r41, r42, r43, r44, r45, r46, r47)     // Catch:{ all -> 0x0056 }
                L_0x04c2:
                    java.lang.reflect.Method r9 = (java.lang.reflect.Method) r9     // Catch:{ all -> 0x0056 }
                    r3 = 0
                    java.lang.Object r7 = r9.invoke(r3, r8)     // Catch:{ all -> 0x0056 }
                    if (r6 == 0) goto L_0x05d0
                    r3 = 2
                    java.lang.Object[] r8 = new java.lang.Object[r3]     // Catch:{ all -> 0x0056 }
                    r3 = 42
                    java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x0056 }
                    r9 = 1
                    r8[r9] = r3     // Catch:{ all -> 0x0056 }
                    r3 = 0
                    r8[r3] = r6     // Catch:{ all -> 0x0056 }
                    r9 = 507135941(0x1e3a47c5, float:9.8616E-21)
                    java.lang.Object r10 = com.facetec.sdk.jf.c((int) r9)     // Catch:{ all -> 0x0056 }
                    if (r10 != 0) goto L_0x0528
                    r9 = 0
                    float r10 = android.graphics.PointF.length(r9, r9)     // Catch:{ all -> 0x0056 }
                    int r10 = (r10 > r9 ? 1 : (r10 == r9 ? 0 : -1))
                    r9 = 24
                    int r41 = 24 - r10
                    int r9 = android.view.View.getDefaultSize(r3, r3)     // Catch:{ all -> 0x0056 }
                    char r9 = (char) r9     // Catch:{ all -> 0x0056 }
                    int r10 = android.text.TextUtils.indexOf(r11, r11, r3)     // Catch:{ all -> 0x0056 }
                    int r3 = 689 - r10
                    byte[] r10 = $$a     // Catch:{ all -> 0x0056 }
                    int r10 = r10.length     // Catch:{ all -> 0x0056 }
                    byte r10 = (byte) r10     // Catch:{ all -> 0x0056 }
                    r12 = 4
                    int r13 = r10 + -4
                    byte r12 = (byte) r13     // Catch:{ all -> 0x0056 }
                    byte r13 = (byte) r12     // Catch:{ all -> 0x0056 }
                    r14 = 1
                    java.lang.Object[] r5 = new java.lang.Object[r14]     // Catch:{ all -> 0x0056 }
                    k(r10, r12, r13, r5)     // Catch:{ all -> 0x0056 }
                    r10 = 0
                    r5 = r5[r10]     // Catch:{ all -> 0x0056 }
                    r46 = r5
                    java.lang.String r46 = (java.lang.String) r46     // Catch:{ all -> 0x0056 }
                    r5 = 2
                    java.lang.Class[] r12 = new java.lang.Class[r5]     // Catch:{ all -> 0x0056 }
                    r12[r10] = r4     // Catch:{ all -> 0x0056 }
                    java.lang.Class r5 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0056 }
                    r10 = 1
                    r12[r10] = r5     // Catch:{ all -> 0x0056 }
                    r44 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
                    r45 = 0
                    r42 = r9
                    r43 = r3
                    r47 = r12
                    java.lang.Object r10 = com.facetec.sdk.jf.c(r41, r42, r43, r44, r45, r46, r47)     // Catch:{ all -> 0x0056 }
                L_0x0528:
                    java.lang.reflect.Method r10 = (java.lang.reflect.Method) r10     // Catch:{ all -> 0x0056 }
                    r3 = 0
                    java.lang.Object r5 = r10.invoke(r3, r8)     // Catch:{ all -> 0x0056 }
                    java.lang.Long r5 = (java.lang.Long) r5     // Catch:{ all -> 0x0056 }
                    long r8 = r5.longValue()     // Catch:{ all -> 0x0056 }
                    r3 = -403290023(0xffffffffe7f64859, float:-2.3260735E24)
                    long r12 = (long) r3
                    int r3 = android.os.Process.myPid()
                    r5 = 503(0x1f7, float:7.05E-43)
                    long r14 = (long) r5
                    long r36 = r14 * r12
                    long r14 = r14 * r8
                    long r14 = r14 + r36
                    r5 = -502(0xfffffffffffffe0a, float:NaN)
                    r36 = r11
                    long r10 = (long) r5
                    long r41 = r12 | r8
                    long r43 = r10 * r41
                    long r43 = r43 + r14
                    long r12 = r12 ^ r1
                    long r14 = r8 ^ r1
                    long r14 = r14 | r12
                    long r14 = r14 ^ r1
                    r38 = r6
                    long r5 = (long) r3
                    long r45 = r5 ^ r1
                    long r12 = r12 | r45
                    long r45 = r12 ^ r1
                    long r14 = r14 | r45
                    long r5 = r41 | r5
                    long r5 = r5 ^ r1
                    long r14 = r14 | r5
                    long r10 = r10 * r14
                    long r10 = r10 + r43
                    r3 = 502(0x1f6, float:7.03E-43)
                    long r14 = (long) r3
                    long r8 = r8 | r12
                    long r8 = r8 ^ r1
                    long r5 = r5 | r8
                    long r14 = r14 * r5
                    long r14 = r14 + r10
                    r3 = 2040937570(0x79a63c62, float:1.0789325E35)
                    long r5 = (long) r3
                    long r14 = r14 + r5
                    r3 = 32
                    long r5 = r14 >> r3
                    int r3 = (int) r5
                    long r5 = android.os.Process.getElapsedCpuTime()
                    int r6 = (int) r5
                    int r5 = ~r6
                    r6 = -1391771035(0xffffffffad0b4265, float:-7.915978E-12)
                    r8 = r5 | r6
                    int r8 = ~r8
                    r9 = 1382067354(0x5260ac9a, float:2.41242112E11)
                    r8 = r8 | r9
                    int r8 = r8 * -160
                    r9 = -1425230134(0xffffffffab0cb6ca, float:-4.999166E-13)
                    int r8 = r8 + r9
                    r9 = 1465969850(0x5760ecba, float:2.47307337E14)
                    r5 = r5 | r9
                    int r5 = ~r5
                    r5 = r5 | r6
                    int r5 = r5 * 160
                    int r5 = r5 + r8
                    r3 = r3 & r5
                    int r5 = (int) r14
                    java.lang.Thread r6 = java.lang.Thread.currentThread()
                    int r6 = r6.getPriority()
                    int r8 = ~r6
                    r9 = -972602631(0xffffffffc60742f9, float:-8656.743)
                    r10 = r9 | r8
                    int r10 = ~r10
                    r11 = 1885138255(0x705ced4f, float:2.7349436E29)
                    r12 = r11 | r6
                    int r12 = ~r12
                    r10 = r10 | r12
                    int r10 = r10 * 959
                    r12 = 1806077835(0x6ba68f8b, float:4.027191E26)
                    int r10 = r10 + r12
                    r6 = r6 | r9
                    int r6 = ~r6
                    r8 = r8 | r11
                    int r8 = ~r8
                    r6 = r6 | r8
                    int r6 = r6 * 959
                    int r6 = r6 + r10
                    r5 = r5 & r6
                    r6 = r3 ^ r5
                    r3 = r3 & r5
                    r3 = r3 | r6
                    r5 = 477111747(0x1c7025c3, float:7.9458145E-22)
                    if (r3 == r5) goto L_0x05cc
                    goto L_0x05d4
                L_0x05cc:
                    r3 = r36
                    goto L_0x0a3d
                L_0x05d0:
                    r38 = r6
                    r36 = r11
                L_0x05d4:
                    if (r7 == 0) goto L_0x06e6
                    r3 = 2
                    java.lang.Object[] r6 = new java.lang.Object[r3]     // Catch:{ all -> 0x0056 }
                    r3 = 42
                    java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x0056 }
                    r5 = 1
                    r6[r5] = r3     // Catch:{ all -> 0x0056 }
                    r3 = 0
                    r6[r3] = r7     // Catch:{ all -> 0x0056 }
                    r3 = 507135941(0x1e3a47c5, float:9.8616E-21)
                    java.lang.Object r8 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x0056 }
                    if (r8 != 0) goto L_0x063a
                    r3 = r36
                    int r5 = android.text.TextUtils.indexOf(r3, r3)     // Catch:{ all -> 0x0056 }
                    r8 = 24
                    int r41 = 24 - r5
                    int r5 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x0056 }
                    r8 = 16
                    int r9 = r5 >> 16
                    char r8 = (char) r9     // Catch:{ all -> 0x0056 }
                    r9 = 0
                    float r10 = android.graphics.PointF.length(r9, r9)     // Catch:{ all -> 0x0056 }
                    int r10 = (r10 > r9 ? 1 : (r10 == r9 ? 0 : -1))
                    int r9 = 689 - r10
                    byte[] r10 = $$a     // Catch:{ all -> 0x0056 }
                    int r10 = r10.length     // Catch:{ all -> 0x0056 }
                    byte r10 = (byte) r10     // Catch:{ all -> 0x0056 }
                    r11 = 4
                    int r12 = r10 + -4
                    byte r11 = (byte) r12     // Catch:{ all -> 0x0056 }
                    byte r12 = (byte) r11     // Catch:{ all -> 0x0056 }
                    r13 = 1
                    java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x0056 }
                    k(r10, r11, r12, r14)     // Catch:{ all -> 0x0056 }
                    r10 = 0
                    r11 = r14[r10]     // Catch:{ all -> 0x0056 }
                    r46 = r11
                    java.lang.String r46 = (java.lang.String) r46     // Catch:{ all -> 0x0056 }
                    r11 = 2
                    java.lang.Class[] r12 = new java.lang.Class[r11]     // Catch:{ all -> 0x0056 }
                    r12[r10] = r4     // Catch:{ all -> 0x0056 }
                    java.lang.Class r10 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0056 }
                    r11 = 1
                    r12[r11] = r10     // Catch:{ all -> 0x0056 }
                    r44 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
                    r45 = 0
                    r42 = r8
                    r43 = r9
                    r47 = r12
                    java.lang.Object r8 = com.facetec.sdk.jf.c(r41, r42, r43, r44, r45, r46, r47)     // Catch:{ all -> 0x0056 }
                    goto L_0x063c
                L_0x063a:
                    r3 = r36
                L_0x063c:
                    java.lang.reflect.Method r8 = (java.lang.reflect.Method) r8     // Catch:{ all -> 0x0056 }
                    r9 = 0
                    java.lang.Object r6 = r8.invoke(r9, r6)     // Catch:{ all -> 0x0056 }
                    java.lang.Long r6 = (java.lang.Long) r6     // Catch:{ all -> 0x0056 }
                    long r8 = r6.longValue()     // Catch:{ all -> 0x0056 }
                    r6 = 860643868(0x334c621c, float:4.758668E-8)
                    long r10 = (long) r6
                    int r6 = android.os.Process.myPid()
                    r12 = 491(0x1eb, float:6.88E-43)
                    long r12 = (long) r12
                    long r12 = r12 * r10
                    r14 = -489(0xfffffffffffffe17, float:NaN)
                    r36 = r6
                    long r5 = (long) r14
                    long r5 = r5 * r8
                    long r5 = r5 + r12
                    r12 = -490(0xfffffffffffffe16, float:NaN)
                    long r12 = (long) r12
                    long r41 = r10 ^ r1
                    long r8 = r8 ^ r1
                    long r43 = r41 | r8
                    r14 = r36
                    long r14 = (long) r14
                    long r45 = r14 ^ r1
                    long r43 = r43 | r45
                    long r12 = r12 * r43
                    long r12 = r12 + r5
                    r5 = 490(0x1ea, float:6.87E-43)
                    long r5 = (long) r5
                    long r10 = r10 | r8
                    long r10 = r10 ^ r1
                    long r8 = r8 | r14
                    long r8 = r8 ^ r1
                    long r8 = r8 | r10
                    long r8 = r8 * r5
                    long r8 = r8 + r12
                    long r5 = r5 * r41
                    long r5 = r5 + r8
                    r8 = 777003679(0x2e50229f, float:4.7324474E-11)
                    long r8 = (long) r8
                    long r5 = r5 + r8
                    r8 = 32
                    long r9 = r5 >> r8
                    int r8 = (int) r9
                    int r9 = android.support.v4.media.session.h.h()
                    r10 = -10968063(0xffffffffff58a401, float:-2.879648E38)
                    r11 = r10 | r9
                    int r11 = ~r11
                    r12 = 1448194473(0x5651b1a9, float:5.7640244E13)
                    r11 = r11 | r12
                    int r11 = r11 * 56
                    r13 = 1946637738(0x740755aa, float:4.2889255E31)
                    int r11 = r11 + r13
                    int r9 = ~r9
                    r9 = r9 | r12
                    int r9 = ~r9
                    r9 = r9 | r10
                    int r9 = r9 * 56
                    int r9 = r9 + r11
                    r8 = r8 & r9
                    int r6 = (int) r5
                    java.lang.Thread r5 = java.lang.Thread.currentThread()
                    long r9 = r5.getId()
                    int r5 = (int) r9
                    r9 = 1040049505(0x3dfde561, float:0.12397266)
                    r9 = r9 | r5
                    int r9 = ~r9
                    r10 = 33558536(0x2001008, float:9.408556E-38)
                    r10 = r10 | r9
                    int r10 = r10 * -280
                    r11 = -1245077335(0xffffffffb5c9a0a9, float:-1.5022425E-6)
                    int r10 = r10 + r11
                    r11 = 397176904(0x17ac7048, float:1.1143583E-24)
                    r11 = r11 | r5
                    int r11 = ~r11
                    r9 = r9 | r11
                    int r9 = r9 * 140
                    int r9 = r9 + r10
                    r10 = 1073608041(0x3ffdf569, float:1.9840518)
                    r10 = r10 | r5
                    int r10 = ~r10
                    int r5 = ~r5
                    r11 = -33558537(0xfffffffffdffeff7, float:-4.2524888E37)
                    r11 = r11 | r5
                    int r11 = ~r11
                    r10 = r10 | r11
                    r11 = -676431138(0xffffffffd7ae7ade, float:-3.83685468E14)
                    r5 = r5 | r11
                    int r5 = ~r5
                    r5 = r5 | r10
                    int r5 = r5 * 140
                    int r5 = r5 + r9
                    r5 = r5 & r6
                    r6 = r8 ^ r5
                    r5 = r5 & r8
                    r5 = r5 | r6
                    r6 = 477111747(0x1c7025c3, float:7.9458145E-22)
                    if (r5 == r6) goto L_0x0a3d
                    goto L_0x06e8
                L_0x06e6:
                    r3 = r36
                L_0x06e8:
                    if (r38 == 0) goto L_0x080f
                    r5 = 2
                    java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x0056 }
                    r5 = 42
                    java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ all -> 0x0056 }
                    r8 = 1
                    r6[r8] = r5     // Catch:{ all -> 0x0056 }
                    r5 = 0
                    r6[r5] = r38     // Catch:{ all -> 0x0056 }
                    r5 = 507135941(0x1e3a47c5, float:9.8616E-21)
                    java.lang.Object r8 = com.facetec.sdk.jf.c((int) r5)     // Catch:{ all -> 0x0056 }
                    if (r8 != 0) goto L_0x0749
                    int r5 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0056 }
                    r8 = 16
                    int r5 = r5 >> r8
                    r9 = 24
                    int r41 = r5 + 24
                    int r5 = android.text.TextUtils.getTrimmedLength(r3)     // Catch:{ all -> 0x0056 }
                    char r9 = (char) r5     // Catch:{ all -> 0x0056 }
                    int r5 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x0056 }
                    int r10 = r5 >> 16
                    int r8 = r10 + 689
                    byte[] r10 = $$a     // Catch:{ all -> 0x0056 }
                    int r10 = r10.length     // Catch:{ all -> 0x0056 }
                    byte r10 = (byte) r10     // Catch:{ all -> 0x0056 }
                    r11 = 4
                    int r12 = r10 + -4
                    byte r11 = (byte) r12     // Catch:{ all -> 0x0056 }
                    byte r12 = (byte) r11     // Catch:{ all -> 0x0056 }
                    r13 = 1
                    java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x0056 }
                    k(r10, r11, r12, r14)     // Catch:{ all -> 0x0056 }
                    r10 = 0
                    r11 = r14[r10]     // Catch:{ all -> 0x0056 }
                    r46 = r11
                    java.lang.String r46 = (java.lang.String) r46     // Catch:{ all -> 0x0056 }
                    r11 = 2
                    java.lang.Class[] r12 = new java.lang.Class[r11]     // Catch:{ all -> 0x0056 }
                    r12[r10] = r4     // Catch:{ all -> 0x0056 }
                    java.lang.Class r10 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0056 }
                    r11 = 1
                    r12[r11] = r10     // Catch:{ all -> 0x0056 }
                    r44 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
                    r45 = 0
                    r42 = r9
                    r43 = r8
                    r47 = r12
                    java.lang.Object r8 = com.facetec.sdk.jf.c(r41, r42, r43, r44, r45, r46, r47)     // Catch:{ all -> 0x0056 }
                L_0x0749:
                    java.lang.reflect.Method r8 = (java.lang.reflect.Method) r8     // Catch:{ all -> 0x0056 }
                    r9 = 0
                    java.lang.Object r6 = r8.invoke(r9, r6)     // Catch:{ all -> 0x0056 }
                    java.lang.Long r6 = (java.lang.Long) r6     // Catch:{ all -> 0x0056 }
                    long r8 = r6.longValue()     // Catch:{ all -> 0x0056 }
                    r6 = 1447289007(0x5643e0af, float:5.3842444E13)
                    long r10 = (long) r6
                    java.lang.Thread r6 = java.lang.Thread.currentThread()
                    long r12 = r6.getId()
                    int r6 = (int) r12
                    r12 = -830(0xfffffffffffffcc2, float:NaN)
                    long r12 = (long) r12
                    long r12 = r12 * r10
                    r14 = 832(0x340, float:1.166E-42)
                    r36 = r6
                    long r5 = (long) r14
                    long r5 = r5 * r8
                    long r5 = r5 + r12
                    r12 = -831(0xfffffffffffffcc1, float:NaN)
                    long r12 = (long) r12
                    long r37 = r8 ^ r1
                    r14 = r36
                    long r14 = (long) r14
                    long r41 = r14 ^ r1
                    long r43 = r37 | r41
                    long r43 = r43 ^ r1
                    long r45 = r10 | r8
                    long r45 = r45 | r14
                    long r45 = r45 ^ r1
                    long r43 = r43 | r45
                    long r12 = r12 * r43
                    long r12 = r12 + r5
                    r5 = -1662(0xfffffffffffff982, float:NaN)
                    long r5 = (long) r5
                    long r37 = r37 | r10
                    long r37 = r37 | r14
                    long r37 = r37 ^ r1
                    long r5 = r5 * r37
                    long r5 = r5 + r12
                    r12 = 831(0x33f, float:1.164E-42)
                    long r12 = (long) r12
                    long r37 = r10 ^ r1
                    long r37 = r37 | r41
                    long r37 = r37 ^ r1
                    long r10 = r10 | r14
                    long r10 = r10 ^ r1
                    long r10 = r37 | r10
                    long r8 = r8 | r14
                    long r8 = r8 ^ r1
                    long r8 = r8 | r10
                    long r12 = r12 * r8
                    long r12 = r12 + r5
                    r5 = 190358540(0xb58a40c, float:4.1723502E-32)
                    long r5 = (long) r5
                    long r12 = r12 + r5
                    r5 = 32
                    long r8 = r12 >> r5
                    int r5 = (int) r8
                    r6 = 221014525(0xd2c69fd, float:5.312917E-31)
                    int r6 = android.support.v4.media.session.h.i(r6)
                    int r6 = ~r6
                    r8 = -1375830273(0xffffffffadfe7eff, float:-2.8932854E-11)
                    r8 = r8 | r6
                    int r8 = ~r8
                    int r8 = r8 * -783
                    r9 = -1068617292(0xffffffffc04e31b4, float:-3.2217836)
                    int r8 = r8 + r9
                    r9 = -2114028971(0xffffffff81fe7a55, float:-9.34804E-38)
                    r6 = r6 | r9
                    int r6 = ~r6
                    r9 = 743711914(0x2c5424aa, float:3.0147365E-12)
                    r6 = r6 | r9
                    int r6 = r6 * 783
                    int r6 = r6 + r8
                    r5 = r5 & r6
                    int r6 = (int) r12
                    java.lang.Runtime r8 = java.lang.Runtime.getRuntime()
                    long r8 = r8.freeMemory()
                    int r9 = (int) r8
                    r8 = 2125728048(0x7eb40930, float:1.1965437E38)
                    r10 = r8 | r9
                    int r10 = r10 * -50
                    r11 = -470942597(0xffffffffe3edfc7b, float:-8.780143E21)
                    int r10 = r10 + r11
                    r11 = -715129121(0xffffffffd55ffedf, float:-1.53928598E13)
                    r11 = r11 | r9
                    int r11 = ~r11
                    int r9 = ~r9
                    r12 = -732012838(0xffffffffd45e5eda, float:-3.82029634E12)
                    r12 = r12 | r9
                    r13 = -16883718(0xfffffffffefe5ffa, float:-1.6906112E38)
                    r13 = r13 | r9
                    int r13 = ~r13
                    r11 = r11 | r13
                    int r11 = r11 * 50
                    int r11 = r11 + r10
                    int r10 = ~r12
                    r12 = 16883717(0x101a005, float:2.3808366E-38)
                    r10 = r10 | r12
                    r8 = r8 | r9
                    int r8 = ~r8
                    r8 = r8 | r10
                    int r8 = r8 * 50
                    int r8 = r8 + r11
                    r6 = r6 & r8
                    r8 = r5 ^ r6
                    r5 = r5 & r6
                    r5 = r5 | r8
                    r6 = -1032769152(0xffffffffc2713180, float:-60.29834)
                    if (r5 == r6) goto L_0x0a3d
                L_0x080f:
                    if (r7 == 0) goto L_0x0c64
                    int r5 = f11099g
                    r6 = r5 | 15
                    r8 = 1
                    int r6 = r6 << r8
                    r5 = r5 ^ 15
                    int r6 = r6 - r5
                    int r5 = r6 % 128
                    f11100i = r5
                    r5 = 2
                    int r6 = r6 % r5
                    if (r6 != 0) goto L_0x0928
                    java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x0056 }
                    r5 = 92
                    java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ all -> 0x0056 }
                    r8 = 1
                    r6[r8] = r5     // Catch:{ all -> 0x0056 }
                    r5 = 0
                    r6[r5] = r7     // Catch:{ all -> 0x0056 }
                    r7 = 507135941(0x1e3a47c5, float:9.8616E-21)
                    java.lang.Object r8 = com.facetec.sdk.jf.c((int) r7)     // Catch:{ all -> 0x0056 }
                    if (r8 != 0) goto L_0x0875
                    int r7 = android.graphics.ImageFormat.getBitsPerPixel(r5)     // Catch:{ all -> 0x0056 }
                    int r8 = r7 + 25
                    r7 = 48
                    char r9 = android.text.AndroidCharacter.getMirror(r7)     // Catch:{ all -> 0x0056 }
                    int r13 = 48 - r9
                    char r9 = (char) r13     // Catch:{ all -> 0x0056 }
                    int r7 = android.graphics.Color.blue(r5)     // Catch:{ all -> 0x0056 }
                    int r10 = 689 - r7
                    byte[] r5 = $$a     // Catch:{ all -> 0x0056 }
                    int r5 = r5.length     // Catch:{ all -> 0x0056 }
                    byte r5 = (byte) r5     // Catch:{ all -> 0x0056 }
                    r7 = 4
                    int r11 = r5 + -4
                    byte r7 = (byte) r11     // Catch:{ all -> 0x0056 }
                    byte r11 = (byte) r7     // Catch:{ all -> 0x0056 }
                    r12 = 1
                    java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ all -> 0x0056 }
                    k(r5, r7, r11, r13)     // Catch:{ all -> 0x0056 }
                    r5 = 0
                    r7 = r13[r5]     // Catch:{ all -> 0x0056 }
                    r13 = r7
                    java.lang.String r13 = (java.lang.String) r13     // Catch:{ all -> 0x0056 }
                    r7 = 2
                    java.lang.Class[] r14 = new java.lang.Class[r7]     // Catch:{ all -> 0x0056 }
                    r14[r5] = r4     // Catch:{ all -> 0x0056 }
                    java.lang.Class r5 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0056 }
                    r7 = 1
                    r14[r7] = r5     // Catch:{ all -> 0x0056 }
                    r11 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
                    r12 = 0
                    java.lang.Object r8 = com.facetec.sdk.jf.c(r8, r9, r10, r11, r12, r13, r14)     // Catch:{ all -> 0x0056 }
                L_0x0875:
                    java.lang.reflect.Method r8 = (java.lang.reflect.Method) r8     // Catch:{ all -> 0x0056 }
                    r5 = 0
                    java.lang.Object r6 = r8.invoke(r5, r6)     // Catch:{ all -> 0x0056 }
                    java.lang.Long r6 = (java.lang.Long) r6     // Catch:{ all -> 0x0056 }
                    long r5 = r6.longValue()     // Catch:{ all -> 0x0056 }
                    r7 = 1434936882(0x55876632, float:1.86091244E13)
                    long r7 = (long) r7
                    int r9 = android.os.Process.myTid()
                    r10 = -519(0xfffffffffffffdf9, float:NaN)
                    long r10 = (long) r10
                    long r10 = r10 * r7
                    r12 = 521(0x209, float:7.3E-43)
                    long r12 = (long) r12
                    long r12 = r12 * r5
                    long r12 = r12 + r10
                    r10 = 520(0x208, float:7.29E-43)
                    long r10 = (long) r10
                    long r36 = r7 ^ r1
                    long r41 = r5 ^ r1
                    long r43 = r36 | r41
                    long r14 = (long) r9
                    long r45 = r14 ^ r1
                    long r43 = r43 | r45
                    long r43 = r43 ^ r1
                    long r5 = r5 | r14
                    long r5 = r5 ^ r1
                    long r5 = r43 | r5
                    long r5 = r5 * r10
                    long r5 = r5 + r12
                    r9 = -1040(0xfffffffffffffbf0, float:NaN)
                    long r12 = (long) r9
                    long r43 = r41 | r45
                    long r43 = r43 ^ r1
                    long r14 = r14 | r7
                    long r14 = r14 ^ r1
                    long r43 = r43 | r14
                    long r12 = r12 * r43
                    long r12 = r12 + r5
                    long r5 = r36 | r45
                    long r5 = r5 ^ r1
                    long r7 = r41 | r7
                    long r7 = r7 ^ r1
                    long r5 = r5 | r7
                    long r5 = r5 | r14
                    long r10 = r10 * r5
                    long r10 = r10 + r12
                    r5 = 202710665(0xc151e89, float:1.1487731E-31)
                    long r5 = (long) r5
                    long r10 = r10 + r5
                    r5 = 50
                    long r5 = r10 << r5
                    int r6 = (int) r5
                    int r5 = android.os.Process.myTid()
                    int r7 = ~r5
                    r8 = -22423702(0xfffffffffea9d76a, float:-1.1287901E38)
                    r9 = r8 | r7
                    int r9 = ~r9
                    r12 = 1414802709(0x54542d15, float:3.64515767E12)
                    r13 = r12 | r5
                    int r13 = ~r13
                    r9 = r9 | r13
                    int r9 = r9 * 333
                    r13 = 1242968439(0x4a163177, float:2460765.8)
                    int r9 = r9 + r13
                    r5 = r5 | r8
                    int r5 = ~r5
                    r7 = r7 | r12
                    int r7 = ~r7
                    r5 = r5 | r7
                    int r5 = r5 * 333
                    int r5 = r5 + r9
                    r5 = r5 & r6
                    int r6 = (int) r10
                    long r7 = android.os.SystemClock.uptimeMillis()
                    int r8 = (int) r7
                    r7 = 1877922594(0x6feed322, float:1.4782535E29)
                    r9 = r7 | r8
                    int r9 = r9 * 140
                    r10 = 761031945(0x2d5c6d09, float:1.2529763E-11)
                    int r9 = r9 + r10
                    int r10 = ~r8
                    r7 = r7 | r10
                    int r7 = ~r7
                    r11 = 268436497(0x10000411, float:2.5246682E-29)
                    r7 = r7 | r11
                    int r7 = r7 * -280
                    int r7 = r7 + r9
                    r9 = 979818291(0x3a66d733, float:8.805871E-4)
                    r9 = r9 | r10
                    int r9 = ~r9
                    r10 = 1166540800(0x45880000, float:4352.0)
                    r9 = r9 | r10
                    r10 = -268436498(0xffffffffeffffbee, float:-1.5844648E29)
                    r8 = r8 | r10
                    int r8 = ~r8
                    r8 = r8 | r9
                    int r8 = r8 * 140
                    int r8 = r8 + r7
                    r6 = r6 & r8
                    r7 = r5 ^ r6
                    r5 = r5 & r6
                    r5 = r5 | r7
                    r6 = 542074309(0x204f65c5, float:1.7567255E-19)
                    if (r5 != r6) goto L_0x0c64
                    goto L_0x0a3d
                L_0x0928:
                    java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x0056 }
                    r5 = 42
                    java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ all -> 0x0056 }
                    r8 = 1
                    r6[r8] = r5     // Catch:{ all -> 0x0056 }
                    r8 = 0
                    r6[r8] = r7     // Catch:{ all -> 0x0056 }
                    r5 = 507135941(0x1e3a47c5, float:9.8616E-21)
                    java.lang.Object r7 = com.facetec.sdk.jf.c((int) r5)     // Catch:{ all -> 0x0056 }
                    if (r7 != 0) goto L_0x0985
                    int r5 = android.graphics.Color.red(r8)     // Catch:{ all -> 0x0056 }
                    r7 = 24
                    int r41 = r5 + 24
                    int r5 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x0056 }
                    r7 = 16
                    int r9 = r5 >> 16
                    char r7 = (char) r9     // Catch:{ all -> 0x0056 }
                    int r9 = android.view.View.resolveSizeAndState(r8, r8, r8)     // Catch:{ all -> 0x0056 }
                    int r8 = 689 - r9
                    byte[] r9 = $$a     // Catch:{ all -> 0x0056 }
                    int r9 = r9.length     // Catch:{ all -> 0x0056 }
                    byte r9 = (byte) r9     // Catch:{ all -> 0x0056 }
                    r10 = 4
                    int r11 = r9 + -4
                    byte r10 = (byte) r11     // Catch:{ all -> 0x0056 }
                    byte r11 = (byte) r10     // Catch:{ all -> 0x0056 }
                    r12 = 1
                    java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ all -> 0x0056 }
                    k(r9, r10, r11, r13)     // Catch:{ all -> 0x0056 }
                    r9 = 0
                    r10 = r13[r9]     // Catch:{ all -> 0x0056 }
                    r46 = r10
                    java.lang.String r46 = (java.lang.String) r46     // Catch:{ all -> 0x0056 }
                    r10 = 2
                    java.lang.Class[] r11 = new java.lang.Class[r10]     // Catch:{ all -> 0x0056 }
                    r11[r9] = r4     // Catch:{ all -> 0x0056 }
                    java.lang.Class r9 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0056 }
                    r10 = 1
                    r11[r10] = r9     // Catch:{ all -> 0x0056 }
                    r44 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
                    r45 = 0
                    r42 = r7
                    r43 = r8
                    r47 = r11
                    java.lang.Object r7 = com.facetec.sdk.jf.c(r41, r42, r43, r44, r45, r46, r47)     // Catch:{ all -> 0x0056 }
                L_0x0985:
                    java.lang.reflect.Method r7 = (java.lang.reflect.Method) r7     // Catch:{ all -> 0x0056 }
                    r8 = 0
                    java.lang.Object r6 = r7.invoke(r8, r6)     // Catch:{ all -> 0x0056 }
                    java.lang.Long r6 = (java.lang.Long) r6     // Catch:{ all -> 0x0056 }
                    long r6 = r6.longValue()     // Catch:{ all -> 0x0056 }
                    r8 = 1130523980(0x43626d4c, float:226.42694)
                    long r8 = (long) r8
                    java.lang.Runtime r10 = java.lang.Runtime.getRuntime()
                    long r10 = r10.freeMemory()
                    int r11 = (int) r10
                    r10 = -167(0xffffffffffffff59, float:NaN)
                    long r12 = (long) r10
                    long r36 = r12 * r8
                    long r12 = r12 * r6
                    long r12 = r12 + r36
                    r10 = 168(0xa8, float:2.35E-43)
                    long r14 = (long) r10
                    long r41 = r8 ^ r1
                    long r43 = r6 ^ r1
                    long r45 = r41 | r43
                    long r47 = r45 ^ r1
                    long r10 = (long) r11
                    long r49 = r10 ^ r1
                    long r51 = r43 | r49
                    long r51 = r51 ^ r1
                    long r47 = r47 | r51
                    long r47 = r47 * r14
                    long r47 = r47 + r12
                    long r12 = r45 | r10
                    long r12 = r12 ^ r1
                    long r12 = r12 * r14
                    long r12 = r12 + r47
                    long r45 = r41 | r49
                    long r45 = r45 ^ r1
                    long r6 = r41 | r6
                    long r6 = r6 ^ r1
                    long r6 = r45 | r6
                    long r8 = r43 | r8
                    long r8 = r8 | r10
                    long r8 = r8 ^ r1
                    long r6 = r6 | r8
                    long r14 = r14 * r6
                    long r14 = r14 + r12
                    r6 = 507123567(0x1e3a176f, float:9.851604E-21)
                    long r6 = (long) r6
                    long r14 = r14 + r6
                    r6 = 32
                    long r7 = r14 >> r6
                    int r6 = (int) r7
                    java.lang.Thread r7 = java.lang.Thread.currentThread()
                    int r7 = r7.getPriority()
                    int r7 = ~r7
                    r8 = -876189885(0xffffffffcbc66743, float:-2.6005126E7)
                    r7 = r7 | r8
                    int r7 = ~r7
                    r8 = 1107558656(0x42040100, float:33.000977)
                    r8 = r8 | r7
                    int r8 = r8 * -970
                    r9 = 2118034892(0x7e3ea5cc, float:6.3353546E37)
                    int r8 = r8 + r9
                    r9 = -1983748541(0xffffffff89c26643, float:-4.6799968E-33)
                    r7 = r7 | r9
                    int r7 = r7 * 970
                    int r7 = r7 + r8
                    r6 = r6 & r7
                    int r7 = (int) r14
                    java.lang.Runtime r8 = java.lang.Runtime.getRuntime()
                    long r8 = r8.totalMemory()
                    int r9 = (int) r8
                    r8 = -1219433353(0xffffffffb750ec77, float:-1.2452822E-5)
                    r10 = r8 | r9
                    int r10 = r10 * 140
                    r11 = 275438997(0x106add95, float:4.6319064E-29)
                    int r10 = r10 + r11
                    int r11 = ~r9
                    r8 = r8 | r11
                    int r8 = ~r8
                    r12 = 1074008456(0x40041188, float:2.06357)
                    r8 = r8 | r12
                    int r8 = r8 * -280
                    int r8 = r8 + r10
                    r10 = -217793058(0xfffffffff304bdde, float:-1.0516879E31)
                    r10 = r10 | r11
                    int r10 = ~r10
                    r11 = 72368161(0x4504021, float:2.4479729E-36)
                    r10 = r10 | r11
                    r11 = -1074008457(0xffffffffbffbee77, float:-1.9682149)
                    r9 = r9 | r11
                    int r9 = ~r9
                    r9 = r9 | r10
                    int r9 = r9 * 140
                    int r9 = r9 + r8
                    r7 = r7 & r9
                    r8 = r6 ^ r7
                    r6 = r6 & r7
                    r6 = r6 | r8
                    r7 = 542074309(0x204f65c5, float:1.7567255E-19)
                    if (r6 != r7) goto L_0x0c64
                L_0x0a3d:
                    int r6 = android.os.Build.VERSION.SDK_INT
                    r7 = 33
                    if (r6 <= r7) goto L_0x0b7b
                    int r6 = android.view.ViewConfiguration.getJumpTapTimeout()
                    r5 = 16
                    int r7 = r6 >> 16
                    r6 = 0
                    int r8 = android.view.View.resolveSizeAndState(r6, r6, r6)
                    r6 = 50968(0xc718, float:7.1421E-41)
                    r9 = r8 | r6
                    r10 = 1
                    int r9 = r9 << r10
                    r6 = r6 ^ r8
                    int r9 = r9 - r6
                    char r9 = (char) r9
                    java.lang.Object[] r6 = new java.lang.Object[r10]
                    java.lang.String r8 = "잇䆙㴂혿"
                    java.lang.String r10 = "죺웸᠖惇"
                    java.lang.String r11 = "烔顛?奙冠胰㏦㧆졞?믥ꐬ烾첁Ѝ鉒伜뼲됚ꉱᙩ႑?临޷"
                    r12 = r6
                    m(r7, r8, r9, r10, r11, r12)
                    r7 = 0
                    r6 = r6[r7]
                    java.lang.String r6 = (java.lang.String) r6
                    r8 = 1
                    java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x0056 }
                    r9[r7] = r6     // Catch:{ all -> 0x0056 }
                    r6 = 1072162292(0x3fe7e5f4, float:1.8117051)
                    java.lang.Object r6 = com.facetec.sdk.jf.c((int) r6)     // Catch:{ all -> 0x0056 }
                    if (r6 != 0) goto L_0x0ab5
                    int r6 = android.graphics.Color.green(r7)     // Catch:{ all -> 0x0056 }
                    int r41 = 23 - r6
                    long r6 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x0056 }
                    r10 = 0
                    int r8 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
                    int r6 = 24220 - r8
                    char r6 = (char) r6     // Catch:{ all -> 0x0056 }
                    long r7 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x0056 }
                    int r12 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
                    int r7 = r12 + 2018
                    r8 = 0
                    byte r10 = (byte) r8     // Catch:{ all -> 0x0056 }
                    byte r11 = (byte) r10     // Catch:{ all -> 0x0056 }
                    byte r12 = (byte) r11     // Catch:{ all -> 0x0056 }
                    r13 = 1
                    java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x0056 }
                    k(r10, r11, r12, r14)     // Catch:{ all -> 0x0056 }
                    r10 = r14[r8]     // Catch:{ all -> 0x0056 }
                    r46 = r10
                    java.lang.String r46 = (java.lang.String) r46     // Catch:{ all -> 0x0056 }
                    java.lang.Class[] r10 = new java.lang.Class[r13]     // Catch:{ all -> 0x0056 }
                    r10[r8] = r4     // Catch:{ all -> 0x0056 }
                    r44 = -277044774(0xffffffffef7ca1da, float:-7.818589E28)
                    r45 = 0
                    r42 = r6
                    r43 = r7
                    r47 = r10
                    java.lang.Object r6 = com.facetec.sdk.jf.c(r41, r42, r43, r44, r45, r46, r47)     // Catch:{ all -> 0x0056 }
                L_0x0ab5:
                    java.lang.reflect.Method r6 = (java.lang.reflect.Method) r6     // Catch:{ all -> 0x0056 }
                    r7 = 0
                    java.lang.Object r6 = r6.invoke(r7, r9)     // Catch:{ all -> 0x0056 }
                    java.lang.Long r6 = (java.lang.Long) r6     // Catch:{ all -> 0x0056 }
                    long r6 = r6.longValue()     // Catch:{ all -> 0x0056 }
                    r8 = 171562104(0xa39d478, float:8.947387E-33)
                    long r8 = (long) r8
                    java.lang.Thread r10 = java.lang.Thread.currentThread()
                    long r10 = r10.getId()
                    int r11 = (int) r10
                    r10 = -419(0xfffffffffffffe5d, float:NaN)
                    long r12 = (long) r10
                    long r12 = r12 * r8
                    r10 = 421(0x1a5, float:5.9E-43)
                    long r14 = (long) r10
                    long r14 = r14 * r6
                    long r14 = r14 + r12
                    r10 = 420(0x1a4, float:5.89E-43)
                    long r12 = (long) r10
                    long r10 = (long) r11
                    long r41 = r6 | r10
                    long r41 = r41 ^ r1
                    long r41 = r41 * r12
                    long r41 = r41 + r14
                    r14 = -420(0xfffffffffffffe5c, float:NaN)
                    long r14 = (long) r14
                    long r8 = r8 ^ r1
                    long r43 = r6 | r8
                    long r14 = r14 * r43
                    long r14 = r14 + r41
                    long r41 = r6 ^ r1
                    long r8 = r8 | r41
                    long r8 = r8 ^ r1
                    long r10 = r10 ^ r1
                    long r6 = r6 | r10
                    long r6 = r6 ^ r1
                    long r6 = r6 | r8
                    long r12 = r12 * r6
                    long r12 = r12 + r14
                    r6 = -915614744(0xffffffffc96cd3e8, float:-970046.5)
                    long r6 = (long) r6
                    long r12 = r12 + r6
                    r6 = 32
                    long r7 = r12 >> r6
                    int r6 = (int) r7
                    java.lang.Runtime r7 = java.lang.Runtime.getRuntime()
                    long r7 = r7.maxMemory()
                    int r8 = (int) r7
                    r7 = -1914693696(0xffffffff8de017c0, float:-1.3810783E-30)
                    r9 = r7 | r8
                    int r9 = ~r9
                    r10 = 207622784(0xc601280, float:1.72619E-31)
                    r9 = r9 | r10
                    int r9 = r9 * -502
                    r10 = -288804510(0xffffffffeec93162, float:-3.1133094E28)
                    int r9 = r9 + r10
                    int r10 = ~r8
                    r11 = -269844501(0xffffffffefea7feb, float:-1.4514827E29)
                    r10 = r10 | r11
                    int r10 = ~r10
                    int r10 = r10 * -502
                    int r10 = r10 + r9
                    r9 = 477467284(0x1c759294, float:8.125315E-22)
                    r8 = r8 | r9
                    int r8 = ~r8
                    r7 = r7 | r8
                    int r7 = r7 * 502
                    int r7 = r7 + r10
                    r6 = r6 & r7
                    int r7 = (int) r12
                    long r8 = android.os.Process.getElapsedCpuTime()
                    int r9 = (int) r8
                    r8 = 1393788620(0x531386cc, float:6.3362171E11)
                    r10 = r8 | r9
                    int r10 = ~r10
                    r11 = 8669201(0x844811, float:1.2148138E-38)
                    r10 = r10 | r11
                    r11 = -43437790(0xfffffffffd693122, float:-1.9372827E37)
                    r11 = r11 | r9
                    int r11 = ~r11
                    r10 = r10 | r11
                    int r10 = r10 * -754
                    r11 = -1694503833(0xffffffff9affec67, float:-1.05847457E-22)
                    int r10 = r10 + r11
                    r11 = -8669202(0xffffffffff7bb7ee, float:-3.3459124E38)
                    r11 = r11 | r9
                    int r11 = ~r11
                    int r9 = ~r9
                    r12 = -34768589(0xfffffffffded7933, float:-3.9457042E37)
                    r12 = r12 | r9
                    int r12 = ~r12
                    r11 = r11 | r12
                    int r11 = r11 * -754
                    int r11 = r11 + r10
                    r8 = r8 | r9
                    int r8 = r8 * 754
                    int r8 = r8 + r11
                    r7 = r7 & r8
                    r8 = r6 ^ r7
                    r6 = r6 & r7
                    r6 = r6 | r8
                    r7 = 1
                    if (r6 != r7) goto L_0x0b78
                    int r6 = f11099g
                    r8 = r6 | 77
                    int r8 = r8 << r7
                    r6 = r6 ^ 77
                    int r8 = r8 - r6
                    int r8 = r8 % 128
                    f11100i = r8
                    r6 = 1
                    goto L_0x0c5f
                L_0x0b78:
                    r6 = 0
                    goto L_0x0c5f
                L_0x0b7b:
                    r6 = 8
                    int[] r7 = new int[r6]
                    r7 = {-1616737708, 128179918, -1541359021, 1031486941, -2064644114, -1935767494, 1225398160, -1055968876} // fill-array
                    long r8 = android.os.SystemClock.elapsedRealtimeNanos()
                    r10 = 0
                    int r6 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
                    int r6 = -r6
                    r8 = r6 ^ 14
                    r6 = r6 & 14
                    r9 = 1
                    int r6 = r6 << r9
                    int r8 = r8 + r6
                    java.lang.Object[] r6 = new java.lang.Object[r9]
                    l(r7, r8, r6)
                    r7 = 0
                    r6 = r6[r7]
                    java.lang.String r6 = (java.lang.String) r6
                    java.lang.Object[] r8 = new java.lang.Object[r9]     // Catch:{ all -> 0x0056 }
                    r8[r7] = r6     // Catch:{ all -> 0x0056 }
                    r6 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                    java.lang.Object r9 = com.facetec.sdk.jf.c((int) r6)     // Catch:{ all -> 0x0056 }
                    if (r9 != 0) goto L_0x0bed
                    int r6 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x0056 }
                    r5 = 16
                    int r6 = r6 >> r5
                    r9 = 24
                    int r41 = 24 - r6
                    int r6 = android.view.KeyEvent.normalizeMetaState(r7)     // Catch:{ all -> 0x0056 }
                    r9 = 52382(0xcc9e, float:7.3403E-41)
                    int r6 = r9 - r6
                    char r6 = (char) r6     // Catch:{ all -> 0x0056 }
                    int r9 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r7)     // Catch:{ all -> 0x0056 }
                    int r7 = r9 + 1923
                    byte[] r9 = $$a     // Catch:{ all -> 0x0056 }
                    int r9 = r9.length     // Catch:{ all -> 0x0056 }
                    byte r9 = (byte) r9     // Catch:{ all -> 0x0056 }
                    r10 = 4
                    int r11 = r9 + -4
                    byte r10 = (byte) r11     // Catch:{ all -> 0x0056 }
                    byte r11 = (byte) r10     // Catch:{ all -> 0x0056 }
                    r12 = 1
                    java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ all -> 0x0056 }
                    k(r9, r10, r11, r13)     // Catch:{ all -> 0x0056 }
                    r9 = 0
                    r10 = r13[r9]     // Catch:{ all -> 0x0056 }
                    r46 = r10
                    java.lang.String r46 = (java.lang.String) r46     // Catch:{ all -> 0x0056 }
                    java.lang.Class[] r10 = new java.lang.Class[r12]     // Catch:{ all -> 0x0056 }
                    r10[r9] = r4     // Catch:{ all -> 0x0056 }
                    r44 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                    r45 = 0
                    r42 = r6
                    r43 = r7
                    r47 = r10
                    java.lang.Object r9 = com.facetec.sdk.jf.c(r41, r42, r43, r44, r45, r46, r47)     // Catch:{ all -> 0x0056 }
                L_0x0bed:
                    java.lang.reflect.Method r9 = (java.lang.reflect.Method) r9     // Catch:{ all -> 0x0056 }
                    r6 = 0
                    java.lang.Object r7 = r9.invoke(r6, r8)     // Catch:{ all -> 0x0056 }
                    r6 = 0
                    int r8 = android.text.TextUtils.indexOf(r3, r3, r6, r6)
                    int r6 = -r8
                    int r8 = com.facetec.sdk.fd.a.a()
                    int r9 = r6 * 934
                    r10 = 1582895540(0x5e5911b4, float:3.91037022E18)
                    int r9 = r9 - r10
                    int r10 = ~r6
                    int r11 = ~r8
                    r12 = r10 ^ r11
                    r10 = r10 & r11
                    r10 = r10 | r12
                    int r10 = ~r10
                    r11 = -1734431974(0xffffffff989eab1a, float:-4.101481E-24)
                    r12 = r11 ^ r10
                    r10 = r10 & r11
                    r10 = r10 | r12
                    int r10 = r10 * -933
                    int r10 = r10 + r9
                    int r8 = ~r8
                    r9 = r11 ^ r8
                    r8 = r8 & r11
                    r8 = r8 | r9
                    int r8 = ~r8
                    r9 = r11 ^ r6
                    r11 = r11 & r6
                    r9 = r9 | r11
                    int r9 = ~r9
                    r8 = r8 | r9
                    int r8 = r8 * 933
                    r9 = r10 | r8
                    r11 = 1
                    int r9 = r9 << r11
                    r8 = r8 ^ r10
                    int r9 = r9 - r8
                    r8 = 1734431973(0x676154e5, float:1.0640985E24)
                    r10 = r6 ^ r8
                    r6 = r6 & r8
                    r6 = r6 | r10
                    int r6 = ~r6
                    int r6 = r6 * 933
                    r8 = r9 ^ r6
                    r6 = r6 & r9
                    r9 = 1
                    int r6 = r6 << r9
                    int r10 = r8 + r6
                    int r6 = android.view.ViewConfiguration.getMinimumFlingVelocity()
                    r5 = 16
                    int r6 = r6 >> r5
                    int r6 = -r6
                    r8 = 44023(0xabf7, float:6.169E-41)
                    r11 = r6 & r8
                    r6 = r6 | r8
                    int r11 = r11 + r6
                    char r12 = (char) r11
                    java.lang.Object[] r6 = new java.lang.Object[r9]
                    java.lang.String r11 = "잇䆙㴂혿"
                    java.lang.String r13 = "慔튫"
                    java.lang.String r14 = "᳒"
                    r15 = r6
                    m(r10, r11, r12, r13, r14, r15)
                    r8 = 0
                    r6 = r6[r8]
                    java.lang.String r6 = (java.lang.String) r6
                    boolean r6 = r7.equals(r6)
                L_0x0c5f:
                    if (r6 == 0) goto L_0x0c64
                    r6 = 1
                    goto L_0x0c65
                L_0x0c63:
                    r3 = r11
                L_0x0c64:
                    r6 = 0
                L_0x0c65:
                    if (r6 != 0) goto L_0x43e5
                    int r7 = android.text.TextUtils.getTrimmedLength(r3)
                    r6 = 0
                    int r8 = android.view.View.MeasureSpec.getMode(r6)
                    char r9 = (char) r8
                    r6 = 1
                    java.lang.Object[] r13 = new java.lang.Object[r6]
                    java.lang.String r8 = "잇䆙㴂혿"
                    java.lang.String r10 = "ﺙ공霼咿"
                    java.lang.String r11 = "䗝Ｍ蜁怏衍猃﵀"
                    r12 = r13
                    m(r7, r8, r9, r10, r11, r12)
                    r6 = 0
                    r7 = r13[r6]
                    r41 = r7
                    java.lang.String r41 = (java.lang.String) r41
                    int r7 = android.view.KeyEvent.normalizeMetaState(r6)
                    int r8 = android.text.TextUtils.getOffsetAfter(r3, r6)
                    int r6 = -r8
                    r8 = r6 | 19828(0x4d74, float:2.7785E-41)
                    r9 = 1
                    int r8 = r8 << r9
                    r6 = r6 ^ 19828(0x4d74, float:2.7785E-41)
                    int r8 = r8 - r6
                    char r6 = (char) r8
                    java.lang.Object[] r13 = new java.lang.Object[r9]
                    java.lang.String r8 = "잇䆙㴂혿"
                    java.lang.String r10 = "̹瓨畍"
                    java.lang.String r11 = "廩⪼䯓齽ὸ"
                    r9 = r6
                    r12 = r13
                    m(r7, r8, r9, r10, r11, r12)
                    r6 = 0
                    r7 = r13[r6]
                    r42 = r7
                    java.lang.String r42 = (java.lang.String) r42
                    r6 = -658605815(0xffffffffd8be7909, float:-1.67541641E15)
                    r7 = -1180018085(0xffffffffb9aa5a5b, float:-3.2492247E-4)
                    r8 = 702250102(0x29db7c76, float:9.747144E-14)
                    r9 = 1084075864(0x409daf58, float:4.9276543)
                    int[] r6 = new int[]{r8, r9, r6, r7}
                    int r7 = android.view.ViewConfiguration.getMaximumFlingVelocity()
                    r5 = 16
                    int r7 = r7 >> r5
                    int r7 = -r7
                    r8 = 7
                    r9 = r7 ^ 7
                    r7 = r7 & r8
                    r8 = 1
                    int r7 = r7 << r8
                    int r9 = r9 + r7
                    java.lang.Object[] r7 = new java.lang.Object[r8]
                    l(r6, r9, r7)
                    r6 = 0
                    r7 = r7[r6]
                    r43 = r7
                    java.lang.String r43 = (java.lang.String) r43
                    r6 = 6
                    int[] r7 = new int[r6]
                    r7 = {-818801821, -2036307612, 1046002853, -1127849399, -379633538, 1240334847} // fill-array
                    int r6 = android.view.ViewConfiguration.getTouchSlop()
                    r8 = 8
                    int r6 = r6 >> r8
                    int r6 = -r6
                    r8 = r6 ^ 9
                    r6 = r6 & 9
                    r9 = 1
                    int r6 = r6 << r9
                    int r8 = r8 + r6
                    java.lang.Object[] r6 = new java.lang.Object[r9]
                    l(r7, r8, r6)
                    r7 = 0
                    r6 = r6[r7]
                    r44 = r6
                    java.lang.String r44 = (java.lang.String) r44
                    int r45 = android.graphics.drawable.Drawable.resolveOpacity(r7, r7)
                    int r6 = android.view.ViewConfiguration.getDoubleTapTimeout()
                    r5 = 16
                    int r6 = r6 >> r5
                    int r6 = -r6
                    r7 = 48795(0xbe9b, float:6.8376E-41)
                    r7 = r7 | r6
                    int r7 = r7 << r9
                    r8 = 48795(0xbe9b, float:6.8376E-41)
                    r6 = r6 ^ r8
                    int r7 = r7 - r6
                    char r6 = (char) r7
                    java.lang.Object[] r7 = new java.lang.Object[r9]
                    java.lang.String r46 = "잇䆙㴂혿"
                    java.lang.String r48 = "臧櫦魊䒾"
                    java.lang.String r49 = "㆕넠?쮂ᅐ盍"
                    r47 = r6
                    r50 = r7
                    m(r45, r46, r47, r48, r49, r50)
                    r6 = 0
                    r7 = r7[r6]
                    r45 = r7
                    java.lang.String r45 = (java.lang.String) r45
                    int r6 = android.view.ViewConfiguration.getTouchSlop()
                    r7 = 8
                    int r6 = r6 >> r7
                    r7 = 196511514(0xbb6871a, float:7.030713E-32)
                    int r46 = r7 - r6
                    long r6 = android.os.SystemClock.elapsedRealtime()
                    java.lang.String r47 = "잇䆙㴂혿"
                    java.lang.String r49 = "ᨈ뚇☋ݛ"
                    java.lang.String r50 = "ﾇ芌୴涯절풓뾻웭嘙艈鉗"
                    java.lang.String r52 = "잇䆙㴂혿"
                    java.lang.String r54 = "颞甥啀鑉"
                    java.lang.String r55 = "陟⬿⥚過"
                    java.lang.String r57 = "잇䆙㴂혿"
                    java.lang.String r59 = "Ⓝ펬㗰皊"
                    java.lang.String r60 = "꾡誴⺄禧消픙"
                    java.lang.String r62 = "잇䆙㴂혿"
                    java.lang.String r64 = "戓䤭䨍"
                    java.lang.String r65 = "Ƶ೔颌ॺ騚㛷뙝䈺"
                    java.lang.String r67 = "잇䆙㴂혿"
                    java.lang.String r69 = "ꛬᯕ⬇䜮"
                    java.lang.String r70 = "趙蘠"
                    java.lang.String r72 = "잇䆙㴂혿"
                    java.lang.String r74 = "磙툈䲈ꕀ"
                    java.lang.String r75 = "餁爸ꠜ䮜뢢侣玩?ꗅ⟘८魮ｋ쯋﮽羯㝎╕"
                    java.lang.String r77 = "잇䆙㴂혿"
                    java.lang.String r79 = "海?鷨鉮"
                    java.lang.String r80 = "닕聐ء耡㌦破"
                    java.lang.String r82 = "잇䆙㴂혿"
                    java.lang.String r84 = "䌂뒎䷧"
                    java.lang.String r85 = "맦坱"
                    java.lang.String r87 = "잇䆙㴂혿"
                    java.lang.String r89 = "量⾾ᷠ"
                    java.lang.String r90 = "踃ᑍႧ豀伜욍­럦ᣫ郼"
                    java.lang.String r92 = "잇䆙㴂혿"
                    java.lang.String r94 = "繷昸枱쯹"
                    java.lang.String r95 = "逼昄煐ｌꎸᰡ骡늅姺壽羯嬉㆏뽏"
                    r8 = 0
                    int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                    int r6 = -r10
                    int r6 = -r6
                    r7 = r6 | 23333(0x5b25, float:3.2696E-41)
                    r8 = 1
                    int r7 = r7 << r8
                    r6 = r6 ^ 23333(0x5b25, float:3.2696E-41)
                    int r7 = r7 - r6
                    char r6 = (char) r7
                    java.lang.Object[] r7 = new java.lang.Object[r8]
                    r48 = r6
                    r51 = r7
                    m(r46, r47, r48, r49, r50, r51)
                    r6 = 0
                    r7 = r7[r6]
                    r46 = r7
                    java.lang.String r46 = (java.lang.String) r46
                    long r7 = android.os.SystemClock.uptimeMillis()
                    r9 = 0
                    int r11 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
                    int r7 = -r11
                    int r7 = ~r7
                    r8 = 1081419160(0x40752598, float:3.8304195)
                    int r51 = r8 - r7
                    int r7 = android.os.Process.getThreadPriority(r6)
                    r6 = r7 & 20
                    r7 = r7 | 20
                    int r6 = r6 + r7
                    r7 = 6
                    int r6 = r6 >> r7
                    int r6 = -r6
                    int r6 = -r6
                    r7 = r6 & 18773(0x4955, float:2.6307E-41)
                    r6 = r6 | 18773(0x4955, float:2.6307E-41)
                    int r7 = r7 + r6
                    char r6 = (char) r7
                    r7 = 1
                    java.lang.Object[] r8 = new java.lang.Object[r7]
                    r53 = r6
                    r56 = r8
                    m(r51, r52, r53, r54, r55, r56)
                    r6 = 0
                    r7 = r8[r6]
                    r47 = r7
                    java.lang.String r47 = (java.lang.String) r47
                    r6 = 0
                    float r7 = android.graphics.PointF.length(r6, r6)
                    int r56 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
                    float r7 = android.media.AudioTrack.getMaxVolume()
                    int r7 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
                    int r6 = -r7
                    r7 = 35382(0x8a36, float:4.9581E-41)
                    r7 = r7 | r6
                    r8 = 1
                    int r7 = r7 << r8
                    r9 = 35382(0x8a36, float:4.9581E-41)
                    r6 = r6 ^ r9
                    int r7 = r7 - r6
                    char r6 = (char) r7
                    java.lang.Object[] r7 = new java.lang.Object[r8]
                    r58 = r6
                    r61 = r7
                    m(r56, r57, r58, r59, r60, r61)
                    r6 = 0
                    r7 = r7[r6]
                    r48 = r7
                    java.lang.String r48 = (java.lang.String) r48
                    r7 = -2056724213(0xffffffff8568e10b, float:-1.09499214E-35)
                    r8 = -550948556(0xffffffffdf293134, float:-1.2191583E19)
                    int[] r7 = new int[]{r7, r8}
                    int r8 = android.view.Gravity.getAbsoluteGravity(r6, r6)
                    int r8 = ~r8
                    r9 = 1
                    int r8 = 1 - r8
                    java.lang.Object[] r10 = new java.lang.Object[r9]
                    l(r7, r8, r10)
                    r7 = r10[r6]
                    r49 = r7
                    java.lang.String r49 = (java.lang.String) r49
                    r7 = 8
                    int[] r8 = new int[r7]
                    r8 = {1857446172, 2041462976, -1225970073, -656520037, 682684447, 1810757705, -1810114588, -965094948} // fill-array
                    long r9 = android.widget.ExpandableListView.getPackedPositionForChild(r6, r6)
                    r11 = 0
                    int r7 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
                    int r7 = -r7
                    int r7 = -r7
                    r9 = r7 | 17
                    r10 = 1
                    int r9 = r9 << r10
                    r7 = r7 ^ 17
                    int r9 = r9 - r7
                    java.lang.Object[] r7 = new java.lang.Object[r10]
                    l(r8, r9, r7)
                    r7 = r7[r6]
                    r50 = r7
                    java.lang.String r50 = (java.lang.String) r50
                    r6 = 6
                    int[] r7 = new int[r6]
                    r7 = {-1339238923, -1201936055, -1468705111, -285437309, 1378382596, 1032616729} // fill-array
                    float r6 = android.media.AudioTrack.getMaxVolume()
                    r8 = 0
                    int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                    int r6 = -r6
                    r8 = 11
                    r9 = r6 | 11
                    int r9 = r9 << r10
                    r6 = r6 ^ r8
                    int r9 = r9 - r6
                    java.lang.Object[] r6 = new java.lang.Object[r10]
                    l(r7, r9, r6)
                    r7 = 0
                    r6 = r6[r7]
                    r51 = r6
                    java.lang.String r51 = (java.lang.String) r51
                    int r61 = android.view.View.MeasureSpec.getSize(r7)
                    int r6 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
                    r7 = 24
                    int r6 = r6 >> r7
                    char r6 = (char) r6
                    java.lang.Object[] r7 = new java.lang.Object[r10]
                    r63 = r6
                    r66 = r7
                    m(r61, r62, r63, r64, r65, r66)
                    r6 = 0
                    r7 = r7[r6]
                    r52 = r7
                    java.lang.String r52 = (java.lang.String) r52
                    r7 = 6
                    int[] r8 = new int[r7]
                    r8 = {313788622, -1562230837, 1757084220, -1443450411, 927417624, -824333791} // fill-array
                    r7 = 48
                    int r9 = android.text.TextUtils.lastIndexOf(r3, r7, r6)
                    r7 = r9 | 13
                    r10 = 1
                    int r7 = r7 << r10
                    r9 = r9 ^ 13
                    int r7 = r7 - r9
                    java.lang.Object[] r9 = new java.lang.Object[r10]
                    l(r8, r7, r9)
                    r7 = r9[r6]
                    r53 = r7
                    java.lang.String r53 = (java.lang.String) r53
                    r6 = 8
                    int[] r7 = new int[r6]
                    r7 = {313788622, -1562230837, 1757084220, -1443450411, -691908514, 1046537548, -1931132844, 998173158} // fill-array
                    int r6 = android.view.ViewConfiguration.getKeyRepeatTimeout()
                    r5 = 16
                    int r6 = r6 >> r5
                    r8 = r6 & 14
                    r6 = r6 | 14
                    int r8 = r8 + r6
                    r6 = 1
                    java.lang.Object[] r9 = new java.lang.Object[r6]
                    l(r7, r8, r9)
                    r6 = 0
                    r7 = r9[r6]
                    r54 = r7
                    java.lang.String r54 = (java.lang.String) r54
                    r7 = 1735895669(0x6777aa75, float:1.1695689E24)
                    r8 = 1505773423(0x59c0476f, float:6.7652172E15)
                    r9 = 312804282(0x12a503ba, float:1.0413883E-27)
                    r10 = 112116278(0x6aec236, float:6.573689E-35)
                    int[] r7 = new int[]{r9, r10, r7, r8}
                    int r8 = android.view.KeyEvent.normalizeMetaState(r6)
                    r9 = 7
                    int r8 = 7 - r8
                    r9 = 1
                    java.lang.Object[] r10 = new java.lang.Object[r9]
                    l(r7, r8, r10)
                    r7 = r10[r6]
                    r55 = r7
                    java.lang.String r55 = (java.lang.String) r55
                    r6 = -853918908(0xffffffffcd1a3b44, float:-1.61723456E8)
                    r7 = 733640235(0x2bba762b, float:1.3248893E-12)
                    r8 = 2064341367(0x7b0b5977, float:7.235438E35)
                    r9 = 1283053198(0x4c79d68e, float:6.549356E7)
                    int[] r6 = new int[]{r8, r9, r6, r7}
                    r7 = 48
                    char r8 = android.text.AndroidCharacter.getMirror(r7)
                    int r7 = -r8
                    int r8 = com.facetec.sdk.FaceTecIDScanCustomization.c()
                    int r9 = r7 * -519
                    int r9 = r9 + 28655
                    int r10 = ~r7
                    r11 = r10 ^ -56
                    r10 = r10 & -56
                    r10 = r10 | r11
                    int r11 = ~r8
                    r12 = r10 ^ r11
                    r10 = r10 & r11
                    r10 = r10 | r12
                    int r10 = ~r10
                    r12 = r8 ^ 55
                    r14 = r8 & 55
                    r12 = r12 | r14
                    int r12 = ~r12
                    r14 = r10 ^ r12
                    r10 = r10 & r12
                    r10 = r10 | r14
                    int r10 = r10 * 520
                    int r10 = -r10
                    int r10 = -r10
                    int r10 = ~r10
                    int r9 = r9 - r10
                    r10 = 1
                    int r9 = r9 - r10
                    int r10 = ~r8
                    r12 = -56
                    r12 = r12 ^ r10
                    r14 = -56
                    r10 = r10 & r14
                    r10 = r10 | r12
                    int r10 = ~r10
                    r12 = r7 ^ r8
                    r8 = r8 & r7
                    r8 = r8 | r12
                    int r12 = ~r8
                    r10 = r10 | r12
                    int r10 = r10 * -1040
                    int r10 = -r10
                    int r10 = -r10
                    r12 = r9 | r10
                    r14 = 1
                    int r12 = r12 << r14
                    r9 = r9 ^ r10
                    int r12 = r12 - r9
                    int r9 = ~r7
                    r9 = r9 | r11
                    int r9 = ~r9
                    r10 = -56
                    r10 = r10 ^ r7
                    r11 = -56
                    r7 = r7 & r11
                    r7 = r7 | r10
                    int r7 = ~r7
                    r7 = r7 | r9
                    int r8 = ~r8
                    r9 = r7 ^ r8
                    r7 = r7 & r8
                    r7 = r7 | r9
                    int r7 = r7 * 520
                    int r7 = r7 + r12
                    r8 = 1
                    java.lang.Object[] r9 = new java.lang.Object[r8]
                    l(r6, r7, r9)
                    r6 = 0
                    r7 = r9[r6]
                    r56 = r7
                    java.lang.String r56 = (java.lang.String) r56
                    r7 = -223248613(0xfffffffff2b17f1b, float:-7.031361E30)
                    r8 = -287349096(0xffffffffeedf6698, float:-3.4569593E28)
                    r9 = -1741128400(0xffffffff98387d30, float:-2.3844646E-24)
                    r10 = -1870915405(0xffffffff907c18b3, float:-4.9717265E-29)
                    int[] r7 = new int[]{r9, r10, r7, r8}
                    r8 = 0
                    float r9 = android.util.TypedValue.complexToFraction(r6, r8, r8)
                    int r6 = (r9 > r8 ? 1 : (r9 == r8 ? 0 : -1))
                    int r6 = -r6
                    int r8 = com.facetec.sdk.fd.a.a()
                    int r9 = r6 * 615
                    int r9 = r9 + -4291
                    int r10 = ~r6
                    r11 = 7
                    r12 = r10 ^ 7
                    r14 = r10 & 7
                    r11 = r12 | r14
                    int r11 = ~r11
                    r12 = r8 ^ r11
                    r11 = r11 & r8
                    r11 = r11 | r12
                    r12 = -8
                    r12 = r12 ^ r6
                    r14 = -8
                    r14 = r14 & r6
                    r12 = r12 | r14
                    int r12 = ~r12
                    r14 = r11 ^ r12
                    r11 = r11 & r12
                    r11 = r11 | r14
                    int r11 = r11 * 614
                    int r11 = -r11
                    int r11 = -r11
                    r12 = r9 & r11
                    r9 = r9 | r11
                    int r12 = r12 + r9
                    int r9 = ~r6
                    int r11 = ~r8
                    r14 = r9 ^ r11
                    r15 = r9 & r11
                    r14 = r14 | r15
                    int r14 = ~r14
                    r15 = 7
                    r9 = r9 | r15
                    int r9 = ~r9
                    r9 = r9 | r14
                    r14 = r11 ^ 7
                    r22 = r11 & 7
                    r14 = r14 | r22
                    int r14 = ~r14
                    r15 = r9 ^ r14
                    r9 = r9 & r14
                    r9 = r9 | r15
                    int r9 = r9 * -1228
                    int r9 = r9 + r12
                    r12 = r10 ^ -8
                    r10 = r10 & -8
                    r10 = r10 | r12
                    int r8 = ~r8
                    r8 = r8 | r10
                    int r8 = ~r8
                    r6 = r6 | r11
                    r10 = 7
                    r11 = r6 ^ 7
                    r6 = r6 & r10
                    r6 = r6 | r11
                    int r6 = ~r6
                    r10 = r8 ^ r6
                    r6 = r6 & r8
                    r6 = r6 | r10
                    int r6 = r6 * 614
                    int r6 = -r6
                    int r6 = -r6
                    r8 = r9 ^ r6
                    r6 = r6 & r9
                    r9 = 1
                    int r6 = r6 << r9
                    int r8 = r8 + r6
                    java.lang.Object[] r6 = new java.lang.Object[r9]
                    l(r7, r8, r6)
                    r7 = 0
                    r6 = r6[r7]
                    r57 = r6
                    java.lang.String r57 = (java.lang.String) r57
                    r6 = 48
                    int r8 = android.text.TextUtils.lastIndexOf(r3, r6)
                    int r6 = -r8
                    r8 = -1
                    r6 = r6 ^ r8
                    int r66 = -2 - r6
                    int r6 = android.graphics.Color.rgb(r7, r7, r7)
                    int r6 = -r6
                    r7 = -16765397(0xffffffffff002e2b, float:-1.703809E38)
                    r7 = r7 | r6
                    r8 = 1
                    int r7 = r7 << r8
                    r9 = -16765397(0xffffffffff002e2b, float:-1.703809E38)
                    r6 = r6 ^ r9
                    int r7 = r7 - r6
                    char r6 = (char) r7
                    java.lang.Object[] r7 = new java.lang.Object[r8]
                    r68 = r6
                    r71 = r7
                    m(r66, r67, r68, r69, r70, r71)
                    r6 = 0
                    r7 = r7[r6]
                    r58 = r7
                    java.lang.String r58 = (java.lang.String) r58
                    int r71 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r6)
                    int r6 = android.view.ViewConfiguration.getMinimumFlingVelocity()
                    r5 = 16
                    int r6 = r6 >> r5
                    char r6 = (char) r6
                    r7 = 1
                    java.lang.Object[] r8 = new java.lang.Object[r7]
                    r73 = r6
                    r76 = r8
                    m(r71, r72, r73, r74, r75, r76)
                    r6 = 0
                    r7 = r8[r6]
                    r59 = r7
                    java.lang.String r59 = (java.lang.String) r59
                    long r6 = android.os.SystemClock.elapsedRealtime()
                    r8 = 0
                    int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                    r6 = -1
                    r7 = r10 ^ -1
                    r6 = 1
                    int r8 = r10 << 1
                    int r76 = r7 + r8
                    int r7 = android.view.ViewConfiguration.getScrollBarSize()
                    r8 = 8
                    int r7 = r7 >> r8
                    int r7 = -r7
                    r8 = r7 & 28317(0x6e9d, float:3.968E-41)
                    r7 = r7 | 28317(0x6e9d, float:3.968E-41)
                    int r8 = r8 + r7
                    char r7 = (char) r8
                    java.lang.Object[] r8 = new java.lang.Object[r6]
                    r78 = r7
                    r81 = r8
                    m(r76, r77, r78, r79, r80, r81)
                    r6 = 0
                    r7 = r8[r6]
                    r60 = r7
                    java.lang.String r60 = (java.lang.String) r60
                    r7 = 0
                    int r81 = android.widget.ExpandableListView.getPackedPositionType(r7)
                    int r7 = android.text.TextUtils.getOffsetAfter(r3, r6)
                    int r6 = -r7
                    r7 = 38477(0x964d, float:5.3918E-41)
                    r7 = r7 & r6
                    r8 = 38477(0x964d, float:5.3918E-41)
                    r6 = r6 | r8
                    int r7 = r7 + r6
                    char r6 = (char) r7
                    r7 = 1
                    java.lang.Object[] r8 = new java.lang.Object[r7]
                    r83 = r6
                    r86 = r8
                    m(r81, r82, r83, r84, r85, r86)
                    r6 = 0
                    r7 = r8[r6]
                    r61 = r7
                    java.lang.String r61 = (java.lang.String) r61
                    r6 = 8
                    int[] r7 = new int[r6]
                    r7 = {1933960681, 996435152, 1008061701, -590463942, 449534783, -1711280749, -982102795, 94859065} // fill-array
                    int r8 = android.view.ViewConfiguration.getScrollBarSize()
                    int r8 = r8 >> r6
                    int r6 = -r8
                    int r8 = com.facetec.sdk.op.d()
                    int r9 = r6 * -344
                    int r9 = r9 + -5504
                    int r10 = ~r6
                    r11 = -17
                    r12 = r10 ^ -17
                    r14 = r10 & -17
                    r11 = r12 | r14
                    int r11 = ~r11
                    int r12 = ~r6
                    r14 = r12 ^ r8
                    r12 = r12 & r8
                    r12 = r12 | r14
                    int r12 = ~r12
                    r11 = r11 | r12
                    int r11 = r11 * 345
                    int r11 = -r11
                    int r11 = -r11
                    r12 = r9 ^ r11
                    r9 = r9 & r11
                    r11 = 1
                    int r9 = r9 << r11
                    int r12 = r12 + r9
                    int r9 = ~r8
                    r9 = r9 | r10
                    int r9 = ~r9
                    r11 = -17
                    r6 = r6 | r11
                    int r6 = ~r6
                    r6 = r6 | r9
                    int r6 = r6 * 345
                    int r6 = ~r6
                    int r12 = r12 - r6
                    r6 = 1
                    int r12 = r12 - r6
                    r9 = r10 | -17
                    r10 = r9 ^ r8
                    r8 = r8 & r9
                    r8 = r8 | r10
                    int r8 = ~r8
                    int r8 = r8 * 345
                    r9 = r12 ^ r8
                    r8 = r8 & r12
                    int r8 = r8 << r6
                    int r9 = r9 + r8
                    java.lang.Object[] r8 = new java.lang.Object[r6]
                    l(r7, r9, r8)
                    r7 = 0
                    r8 = r8[r7]
                    r62 = r8
                    java.lang.String r62 = (java.lang.String) r62
                    r7 = 6
                    int[] r8 = new int[r7]
                    r8 = {-945689700, 422880753, 2048664907, -1932108760, -1724314236, 1073293296} // fill-array
                    long r9 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
                    r11 = 0
                    int r7 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
                    r9 = 8
                    r10 = r7 | 8
                    int r10 = r10 << r6
                    r7 = r7 ^ r9
                    int r10 = r10 - r7
                    java.lang.Object[] r7 = new java.lang.Object[r6]
                    l(r8, r10, r7)
                    r8 = 0
                    r7 = r7[r8]
                    r63 = r7
                    java.lang.String r63 = (java.lang.String) r63
                    r7 = 6
                    int[] r9 = new int[r7]
                    r9 = {-945689700, 422880753, 2048664907, -1932108760, 1762226230, 652489435} // fill-array
                    long r10 = android.os.Process.getElapsedCpuTime()
                    r14 = 0
                    int r12 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
                    r10 = 11
                    int r11 = 11 - r12
                    java.lang.Object[] r10 = new java.lang.Object[r6]
                    l(r9, r11, r10)
                    r6 = r10[r8]
                    r64 = r6
                    java.lang.String r64 = (java.lang.String) r64
                    int[] r6 = new int[r7]
                    r6 = {-945689700, 422880753, 1042735333, -847274045, -2032675916, -1830069055} // fill-array
                    long r7 = android.os.SystemClock.elapsedRealtimeNanos()
                    int r9 = (r7 > r14 ? 1 : (r7 == r14 ? 0 : -1))
                    int r7 = -r9
                    r8 = r7 ^ 12
                    r7 = r7 & 12
                    r9 = 1
                    int r7 = r7 << r9
                    int r8 = r8 + r7
                    java.lang.Object[] r7 = new java.lang.Object[r9]
                    l(r6, r8, r7)
                    r6 = 0
                    r7 = r7[r6]
                    r65 = r7
                    java.lang.String r65 = (java.lang.String) r65
                    int r7 = android.view.View.combineMeasuredStates(r6, r6)
                    int r6 = -r7
                    r7 = 70237841(0x42fbe91, float:2.0658655E-36)
                    r7 = r7 & r6
                    r8 = 70237841(0x42fbe91, float:2.0658655E-36)
                    r6 = r6 | r8
                    int r86 = r7 + r6
                    r6 = 0
                    int r8 = android.widget.ExpandableListView.getPackedPositionChild(r6)
                    int r6 = -r8
                    r7 = -1
                    r8 = r6 ^ -1
                    r7 = 1
                    int r6 = r6 << r7
                    int r8 = r8 + r6
                    char r6 = (char) r8
                    java.lang.Object[] r8 = new java.lang.Object[r7]
                    r88 = r6
                    r91 = r8
                    m(r86, r87, r88, r89, r90, r91)
                    r6 = 0
                    r7 = r8[r6]
                    r66 = r7
                    java.lang.String r66 = (java.lang.String) r66
                    r7 = -1318700930(0xffffffffb166387e, float:-3.3501517E-9)
                    int r8 = android.text.TextUtils.getCapsMode(r3, r6, r6)
                    int r91 = r7 - r8
                    int r6 = android.view.KeyEvent.getModifierMetaStateMask()
                    byte r6 = (byte) r6
                    r7 = 63848(0xf968, float:8.947E-41)
                    int r6 = r6 + r7
                    char r6 = (char) r6
                    r7 = 1
                    java.lang.Object[] r8 = new java.lang.Object[r7]
                    r93 = r6
                    r96 = r8
                    m(r91, r92, r93, r94, r95, r96)
                    r6 = 0
                    r7 = r8[r6]
                    r67 = r7
                    java.lang.String r67 = (java.lang.String) r67
                    r7 = 8
                    int[] r8 = new int[r7]
                    r8 = {-313530613, -295965847, -1338859621, 1903329358, 1129362147, -1854236311, -1292159654, 354119447} // fill-array
                    int r7 = android.graphics.Color.rgb(r6, r6, r6)
                    int r6 = -r7
                    int r7 = com.facetec.sdk.op.d()
                    int r9 = r6 * 569
                    r10 = -956293346(0xffffffffc7001f1e, float:-32799.117)
                    r10 = r10 | r9
                    r11 = 1
                    int r10 = r10 << r11
                    r11 = -956293346(0xffffffffc7001f1e, float:-32799.117)
                    r9 = r9 ^ r11
                    int r10 = r10 - r9
                    int r9 = ~r6
                    r11 = 16777201(0xfffff1, float:2.3509866E-38)
                    r11 = r11 | r9
                    int r11 = ~r11
                    int r12 = ~r7
                    r14 = r9 ^ r12
                    r9 = r9 & r12
                    r9 = r9 | r14
                    int r9 = ~r9
                    r14 = r11 ^ r9
                    r9 = r9 & r11
                    r9 = r9 | r14
                    r11 = 16777201(0xfffff1, float:2.3509866E-38)
                    r11 = r11 ^ r12
                    r14 = 16777201(0xfffff1, float:2.3509866E-38)
                    r14 = r14 & r12
                    r11 = r11 | r14
                    int r11 = ~r11
                    r9 = r9 | r11
                    int r9 = r9 * -1136
                    int r9 = -r9
                    int r9 = -r9
                    int r9 = ~r9
                    int r10 = r10 - r9
                    r9 = 1
                    int r10 = r10 - r9
                    int r9 = ~r6
                    r11 = r9 ^ r7
                    r14 = r9 & r7
                    r11 = r11 | r14
                    int r11 = ~r11
                    r14 = 16777201(0xfffff1, float:2.3509866E-38)
                    r14 = r14 ^ r7
                    r15 = 16777201(0xfffff1, float:2.3509866E-38)
                    r15 = r15 & r7
                    r14 = r14 | r15
                    int r14 = ~r14
                    r15 = r11 ^ r14
                    r11 = r11 & r14
                    r11 = r11 | r15
                    r14 = r12 ^ r6
                    r15 = r12 & r6
                    r14 = r14 | r15
                    r15 = -16777202(0xffffffffff00000e, float:-1.7014147E38)
                    r15 = r15 ^ r14
                    r22 = -16777202(0xffffffffff00000e, float:-1.7014147E38)
                    r14 = r14 & r22
                    r14 = r14 | r15
                    int r14 = ~r14
                    r11 = r11 | r14
                    int r11 = r11 * -568
                    int r11 = r11 + r10
                    int r10 = ~r7
                    r14 = r10 ^ r6
                    r6 = r6 & r10
                    r6 = r6 | r14
                    int r6 = ~r6
                    r10 = -16777202(0xffffffffff00000e, float:-1.7014147E38)
                    r10 = r10 | r12
                    int r10 = ~r10
                    r6 = r6 | r10
                    r10 = 16777201(0xfffff1, float:2.3509866E-38)
                    r10 = r10 ^ r9
                    r12 = 16777201(0xfffff1, float:2.3509866E-38)
                    r9 = r9 & r12
                    r9 = r9 | r10
                    r10 = r9 ^ r7
                    r7 = r7 & r9
                    r7 = r7 | r10
                    int r7 = ~r7
                    r9 = r6 ^ r7
                    r6 = r6 & r7
                    r6 = r6 | r9
                    int r6 = r6 * 568
                    r7 = r11 ^ r6
                    r6 = r6 & r11
                    r9 = 1
                    int r6 = r6 << r9
                    int r7 = r7 + r6
                    java.lang.Object[] r6 = new java.lang.Object[r9]
                    l(r8, r7, r6)
                    r7 = 0
                    r6 = r6[r7]
                    r68 = r6
                    java.lang.String r68 = (java.lang.String) r68
                    java.lang.String[] r6 = new java.lang.String[]{r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68}
                    r8 = 6
                    int[] r9 = new int[r8]
                    r9 = {-2058048486, -914135114, -1714027770, -447165429, 30485633, -296432706} // fill-array
                    int r8 = android.graphics.drawable.Drawable.resolveOpacity(r7, r7)
                    int r8 = -r8
                    int r8 = -r8
                    r10 = 11
                    r11 = r8 ^ 11
                    r8 = r8 & r10
                    r10 = 1
                    int r8 = r8 << r10
                    int r11 = r11 + r8
                    java.lang.Object[] r8 = new java.lang.Object[r10]
                    l(r9, r11, r8)
                    r8 = r8[r7]
                    java.lang.String r8 = (java.lang.String) r8
                    java.lang.Object[] r9 = new java.lang.Object[r10]     // Catch:{ all -> 0x0056 }
                    r9[r7] = r8     // Catch:{ all -> 0x0056 }
                    r8 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                    java.lang.Object r10 = com.facetec.sdk.jf.c((int) r8)     // Catch:{ all -> 0x0056 }
                    if (r10 != 0) goto L_0x1275
                    int r8 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x0056 }
                    r10 = 8
                    int r8 = r8 >> r10
                    r10 = 24
                    int r41 = r8 + 24
                    int r8 = android.graphics.Color.blue(r7)     // Catch:{ all -> 0x0056 }
                    r10 = 52382(0xcc9e, float:7.3403E-41)
                    int r8 = r10 - r8
                    char r8 = (char) r8     // Catch:{ all -> 0x0056 }
                    long r10 = android.widget.ExpandableListView.getPackedPositionForChild(r7, r7)     // Catch:{ all -> 0x0056 }
                    r14 = 0
                    int r7 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
                    int r7 = 1922 - r7
                    byte[] r10 = $$a     // Catch:{ all -> 0x0056 }
                    int r10 = r10.length     // Catch:{ all -> 0x0056 }
                    byte r10 = (byte) r10     // Catch:{ all -> 0x0056 }
                    r11 = 4
                    int r12 = r10 + -4
                    byte r11 = (byte) r12     // Catch:{ all -> 0x0056 }
                    byte r12 = (byte) r11     // Catch:{ all -> 0x0056 }
                    r14 = 1
                    java.lang.Object[] r15 = new java.lang.Object[r14]     // Catch:{ all -> 0x0056 }
                    k(r10, r11, r12, r15)     // Catch:{ all -> 0x0056 }
                    r10 = 0
                    r11 = r15[r10]     // Catch:{ all -> 0x0056 }
                    r46 = r11
                    java.lang.String r46 = (java.lang.String) r46     // Catch:{ all -> 0x0056 }
                    java.lang.Class[] r11 = new java.lang.Class[r14]     // Catch:{ all -> 0x0056 }
                    r11[r10] = r4     // Catch:{ all -> 0x0056 }
                    r44 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                    r45 = 0
                    r42 = r8
                    r43 = r7
                    r47 = r11
                    java.lang.Object r10 = com.facetec.sdk.jf.c(r41, r42, r43, r44, r45, r46, r47)     // Catch:{ all -> 0x0056 }
                L_0x1275:
                    java.lang.reflect.Method r10 = (java.lang.reflect.Method) r10     // Catch:{ all -> 0x0056 }
                    r7 = 0
                    java.lang.Object r8 = r10.invoke(r7, r9)     // Catch:{ all -> 0x0056 }
                    if (r8 == 0) goto L_0x1281
                    r7 = 1
                L_0x127f:
                    r9 = 1
                    goto L_0x1283
                L_0x1281:
                    r7 = 0
                    goto L_0x127f
                L_0x1283:
                    if (r7 == r9) goto L_0x128b
                L_0x1285:
                    r36 = r3
                    r19 = r4
                    goto L_0x189e
                L_0x128b:
                    r7 = 48
                    r10 = 0
                    int r11 = android.text.TextUtils.lastIndexOf(r3, r7, r10, r10)
                    int r7 = -r11
                    int r7 = -r7
                    r10 = r7 & 1
                    r7 = r7 | r9
                    int r41 = r10 + r7
                    int r7 = android.view.ViewConfiguration.getEdgeSlop()
                    r5 = 16
                    int r7 = r7 >> r5
                    int r7 = -r7
                    r10 = r7 & 6793(0x1a89, float:9.519E-42)
                    r7 = r7 | 6793(0x1a89, float:9.519E-42)
                    int r10 = r10 + r7
                    char r7 = (char) r10
                    java.lang.Object[] r10 = new java.lang.Object[r9]
                    java.lang.String r42 = "잇䆙㴂혿"
                    java.lang.String r44 = "愨ไ褛椚"
                    java.lang.String r45 = "ኽ떩ﴌ๭淹䃚"
                    r43 = r7
                    r46 = r10
                    m(r41, r42, r43, r44, r45, r46)
                    r7 = 0
                    r9 = r10[r7]
                    java.lang.String r9 = (java.lang.String) r9
                    r10 = 0
                    float r11 = android.util.TypedValue.complexToFraction(r7, r10, r10)
                    java.lang.String r42 = "잇䆙㴂혿"
                    java.lang.String r44 = "⭘㷍跭銤"
                    java.lang.String r45 = "Ვᇭꍛꪕﾌ忧"
                    int r41 = (r11 > r10 ? 1 : (r11 == r10 ? 0 : -1))
                    int r7 = android.view.ViewConfiguration.getTapTimeout()
                    r5 = 16
                    int r7 = r7 >> r5
                    char r7 = (char) r7
                    r10 = 1
                    java.lang.Object[] r11 = new java.lang.Object[r10]
                    r43 = r7
                    r46 = r11
                    m(r41, r42, r43, r44, r45, r46)
                    r7 = 0
                    r10 = r11[r7]
                    java.lang.String r10 = (java.lang.String) r10
                    java.lang.String[] r9 = new java.lang.String[]{r9, r10}
                    r10 = 2
                    java.lang.Object[] r11 = new java.lang.Object[r10]     // Catch:{ all -> 0x0056 }
                    r10 = 1
                    r11[r10] = r9     // Catch:{ all -> 0x0056 }
                    r11[r7] = r8     // Catch:{ all -> 0x0056 }
                    r7 = 1111658202(0x42428eda, float:48.639503)
                    java.lang.Object r7 = com.facetec.sdk.jf.c((int) r7)     // Catch:{ all -> 0x0056 }
                    if (r7 != 0) goto L_0x1338
                    int r7 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x0056 }
                    r5 = 16
                    int r7 = r7 >> r5
                    r8 = 24
                    int r41 = r7 + 24
                    int r7 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x0056 }
                    int r7 = r7 >> r5
                    char r7 = (char) r7     // Catch:{ all -> 0x0056 }
                    long r8 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x0056 }
                    r22 = -1
                    int r10 = (r8 > r22 ? 1 : (r8 == r22 ? 0 : -1))
                    int r8 = 832 - r10
                    r9 = 0
                    byte r10 = (byte) r9     // Catch:{ all -> 0x0056 }
                    byte r12 = (byte) r10     // Catch:{ all -> 0x0056 }
                    byte r14 = (byte) r12     // Catch:{ all -> 0x0056 }
                    r5 = 1
                    java.lang.Object[] r13 = new java.lang.Object[r5]     // Catch:{ all -> 0x0056 }
                    k(r10, r12, r14, r13)     // Catch:{ all -> 0x0056 }
                    r5 = r13[r9]     // Catch:{ all -> 0x0056 }
                    r46 = r5
                    java.lang.String r46 = (java.lang.String) r46     // Catch:{ all -> 0x0056 }
                    r5 = 2
                    java.lang.Class[] r10 = new java.lang.Class[r5]     // Catch:{ all -> 0x0056 }
                    r10[r9] = r4     // Catch:{ all -> 0x0056 }
                    java.lang.Class<java.lang.String[]> r5 = java.lang.String[].class
                    r9 = 1
                    r10[r9] = r5     // Catch:{ all -> 0x0056 }
                    r44 = -1831220492(0xffffffff92d9caf4, float:-1.3744657E-27)
                    r45 = 0
                    r42 = r7
                    r43 = r8
                    r47 = r10
                    java.lang.Object r7 = com.facetec.sdk.jf.c(r41, r42, r43, r44, r45, r46, r47)     // Catch:{ all -> 0x0056 }
                L_0x1338:
                    java.lang.reflect.Method r7 = (java.lang.reflect.Method) r7     // Catch:{ all -> 0x0056 }
                    r5 = 0
                    java.lang.Object r7 = r7.invoke(r5, r11)     // Catch:{ all -> 0x0056 }
                    java.lang.Long r7 = (java.lang.Long) r7     // Catch:{ all -> 0x0056 }
                    long r7 = r7.longValue()     // Catch:{ all -> 0x0056 }
                    r5 = 19416309(0x12844f5, float:3.09062E-38)
                    long r9 = (long) r5
                    long r11 = android.os.SystemClock.uptimeMillis()
                    int r5 = (int) r11
                    r11 = -523(0xfffffffffffffdf5, float:NaN)
                    long r11 = (long) r11
                    long r11 = r11 * r9
                    r13 = 263(0x107, float:3.69E-43)
                    long r13 = (long) r13
                    long r13 = r13 * r7
                    long r13 = r13 + r11
                    r11 = 262(0x106, float:3.67E-43)
                    long r11 = (long) r11
                    long r36 = r9 ^ r1
                    long r36 = r36 | r7
                    long r36 = r36 ^ r1
                    long r7 = r7 ^ r1
                    long r9 = r9 | r7
                    long r9 = r9 ^ r1
                    long r41 = r36 | r9
                    r38 = r6
                    long r5 = (long) r5
                    long r43 = r7 | r5
                    long r43 = r43 ^ r1
                    long r41 = r41 | r43
                    long r41 = r41 * r11
                    long r41 = r41 + r13
                    r13 = -786(0xfffffffffffffcee, float:NaN)
                    long r13 = (long) r13
                    long r13 = r13 * r9
                    long r13 = r13 + r41
                    long r5 = r5 ^ r1
                    long r5 = r5 | r7
                    long r5 = r5 ^ r1
                    long r5 = r5 | r36
                    long r5 = r5 | r9
                    long r11 = r11 * r5
                    long r11 = r11 + r13
                    r5 = -572502666(0xffffffffdde04d76, float:-2.02033805E18)
                    long r5 = (long) r5
                    long r11 = r11 + r5
                    r5 = 32
                    long r6 = r11 >> r5
                    int r5 = (int) r6
                    java.lang.Thread r6 = java.lang.Thread.currentThread()
                    int r6 = r6.getPriority()
                    int r7 = ~r6
                    r8 = 1123323247(0x42f48d6f, float:122.27624)
                    r8 = r8 | r7
                    int r8 = ~r8
                    r9 = -1744150000(0xffffffff980a6210, float:-1.788559E-24)
                    r8 = r8 | r9
                    r9 = -1113590886(0xffffffffbd9ff39a, float:-0.07810135)
                    r6 = r6 | r9
                    int r6 = ~r6
                    r8 = r8 | r6
                    int r8 = r8 * -252
                    r9 = -1909398(0xffffffffffe2dd6a, float:NaN)
                    int r8 = r8 + r9
                    r9 = -620826753(0xffffffffdafeef7f, float:-3.58789864E16)
                    r7 = r7 | r9
                    int r7 = ~r7
                    r6 = r6 | r7
                    int r6 = r6 * 252
                    int r6 = r6 + r8
                    r5 = r5 & r6
                    int r6 = (int) r11
                    java.lang.Runtime r7 = java.lang.Runtime.getRuntime()
                    long r7 = r7.maxMemory()
                    int r8 = (int) r7
                    r7 = -501570299(0xffffffffe21aa505, float:-7.131724E20)
                    r9 = r7 | r8
                    int r9 = r9 * -50
                    r10 = -1207772241(0xffffffffb802dbaf, float:-3.119901E-5)
                    int r9 = r9 + r10
                    r10 = 1072036607(0x3fe5faff, float:1.7967223)
                    r10 = r10 | r8
                    int r10 = ~r10
                    int r8 = ~r8
                    r11 = 935656111(0x37c4faaf, float:2.3481754E-5)
                    r11 = r11 | r8
                    r12 = -136380497(0xfffffffff7deffaf, float:-9.0459045E33)
                    r12 = r12 | r8
                    int r12 = ~r12
                    r10 = r10 | r12
                    int r10 = r10 * 50
                    int r10 = r10 + r9
                    int r9 = ~r11
                    r11 = 136380496(0x8210050, float:4.8449543E-34)
                    r9 = r9 | r11
                    r7 = r7 | r8
                    int r7 = ~r7
                    r7 = r7 | r9
                    int r7 = r7 * 50
                    int r7 = r7 + r10
                    r6 = r6 & r7
                    r7 = r5 ^ r6
                    r5 = r5 & r6
                    r5 = r5 | r7
                    if (r5 == 0) goto L_0x1285
                    int r5 = android.view.ViewConfiguration.getEdgeSlop()
                    r6 = 16
                    int r7 = r5 >> 16
                    r6 = 1234301129(0x4991f0c9, float:1195545.1)
                    int r8 = r7 + r6
                    float r6 = android.media.AudioTrack.getMaxVolume()
                    java.lang.String r9 = "잇䆙㴂혿"
                    java.lang.String r11 = "짵釰义㕣"
                    java.lang.String r12 = "朱╊؏鍣ᥬ?쉮핕黅㛫礉㼁馇䠻뽝?邱ꗮ⦄"
                    r7 = 0
                    int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
                    int r6 = ~r6
                    int r6 = -2 - r6
                    char r10 = (char) r6
                    r6 = 1
                    java.lang.Object[] r7 = new java.lang.Object[r6]
                    r13 = r7
                    m(r8, r9, r10, r11, r12, r13)
                    r8 = 0
                    r7 = r7[r8]
                    java.lang.String r7 = (java.lang.String) r7
                    java.lang.Object[] r9 = new java.lang.Object[r6]     // Catch:{ all -> 0x0056 }
                    r9[r8] = r7     // Catch:{ all -> 0x0056 }
                    r6 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                    java.lang.Object r7 = com.facetec.sdk.jf.c((int) r6)     // Catch:{ all -> 0x0056 }
                    if (r7 != 0) goto L_0x146c
                    int r6 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x0056 }
                    r5 = 16
                    int r6 = r6 >> r5
                    r7 = 24
                    int r41 = 24 - r6
                    int r6 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x0056 }
                    int r6 = r6 >> r5
                    r7 = 52382(0xcc9e, float:7.3403E-41)
                    int r6 = r6 + r7
                    char r6 = (char) r6     // Catch:{ all -> 0x0056 }
                    r7 = 0
                    int r8 = android.graphics.Color.alpha(r7)     // Catch:{ all -> 0x0056 }
                    int r7 = r8 + 1923
                    byte[] r8 = $$a     // Catch:{ all -> 0x0056 }
                    int r8 = r8.length     // Catch:{ all -> 0x0056 }
                    byte r8 = (byte) r8     // Catch:{ all -> 0x0056 }
                    r10 = 4
                    int r11 = r8 + -4
                    byte r10 = (byte) r11     // Catch:{ all -> 0x0056 }
                    byte r11 = (byte) r10     // Catch:{ all -> 0x0056 }
                    r12 = 1
                    java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ all -> 0x0056 }
                    k(r8, r10, r11, r13)     // Catch:{ all -> 0x0056 }
                    r8 = 0
                    r10 = r13[r8]     // Catch:{ all -> 0x0056 }
                    r46 = r10
                    java.lang.String r46 = (java.lang.String) r46     // Catch:{ all -> 0x0056 }
                    java.lang.Class[] r10 = new java.lang.Class[r12]     // Catch:{ all -> 0x0056 }
                    r10[r8] = r4     // Catch:{ all -> 0x0056 }
                    r44 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                    r45 = 0
                    r42 = r6
                    r43 = r7
                    r47 = r10
                    java.lang.Object r7 = com.facetec.sdk.jf.c(r41, r42, r43, r44, r45, r46, r47)     // Catch:{ all -> 0x0056 }
                L_0x146c:
                    java.lang.reflect.Method r7 = (java.lang.reflect.Method) r7     // Catch:{ all -> 0x0056 }
                    r6 = 0
                    java.lang.Object r7 = r7.invoke(r6, r9)     // Catch:{ all -> 0x0056 }
                    r5 = 16
                    int[] r6 = new int[r5]
                    r6 = {1924575306, -1901145275, -601419136, -686936669, -385846744, 945488504, -793735972, 783829154, -571238379, 2050593886, 198878302, 230999005, 934261977, 1844788266, 1281959660, -2029858716} // fill-array
                    int r8 = android.view.ViewConfiguration.getWindowTouchSlop()
                    r9 = 8
                    int r8 = r8 >> r9
                    int r8 = -r8
                    int r8 = ~r8
                    int r8 = 29 - r8
                    r9 = 1
                    java.lang.Object[] r10 = new java.lang.Object[r9]
                    l(r6, r8, r10)
                    r6 = 0
                    r8 = r10[r6]
                    java.lang.String r8 = (java.lang.String) r8
                    java.lang.Object[] r10 = new java.lang.Object[r9]     // Catch:{ all -> 0x0056 }
                    r10[r6] = r8     // Catch:{ all -> 0x0056 }
                    r8 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                    java.lang.Object r9 = com.facetec.sdk.jf.c((int) r8)     // Catch:{ all -> 0x0056 }
                    if (r9 != 0) goto L_0x14e0
                    r8 = 48
                    int r9 = android.text.TextUtils.lastIndexOf(r3, r8, r6)     // Catch:{ all -> 0x0056 }
                    int r41 = 23 - r9
                    int r8 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x0056 }
                    r5 = 16
                    int r8 = r8 >> r5
                    r9 = 52382(0xcc9e, float:7.3403E-41)
                    int r8 = r8 + r9
                    char r8 = (char) r8     // Catch:{ all -> 0x0056 }
                    int r9 = android.view.View.getDefaultSize(r6, r6)     // Catch:{ all -> 0x0056 }
                    int r6 = 1923 - r9
                    byte[] r9 = $$a     // Catch:{ all -> 0x0056 }
                    int r9 = r9.length     // Catch:{ all -> 0x0056 }
                    byte r9 = (byte) r9     // Catch:{ all -> 0x0056 }
                    r11 = 4
                    int r12 = r9 + -4
                    byte r11 = (byte) r12     // Catch:{ all -> 0x0056 }
                    byte r12 = (byte) r11     // Catch:{ all -> 0x0056 }
                    r13 = 1
                    java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x0056 }
                    k(r9, r11, r12, r14)     // Catch:{ all -> 0x0056 }
                    r9 = 0
                    r11 = r14[r9]     // Catch:{ all -> 0x0056 }
                    r46 = r11
                    java.lang.String r46 = (java.lang.String) r46     // Catch:{ all -> 0x0056 }
                    java.lang.Class[] r11 = new java.lang.Class[r13]     // Catch:{ all -> 0x0056 }
                    r11[r9] = r4     // Catch:{ all -> 0x0056 }
                    r44 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                    r45 = 0
                    r42 = r8
                    r43 = r6
                    r47 = r11
                    java.lang.Object r9 = com.facetec.sdk.jf.c(r41, r42, r43, r44, r45, r46, r47)     // Catch:{ all -> 0x0056 }
                L_0x14e0:
                    java.lang.reflect.Method r9 = (java.lang.reflect.Method) r9     // Catch:{ all -> 0x0056 }
                    r6 = 0
                    java.lang.Object r8 = r9.invoke(r6, r10)     // Catch:{ all -> 0x0056 }
                    if (r7 == 0) goto L_0x160a
                    int r6 = f11099g
                    int r6 = r6 + 65
                    int r6 = r6 % 128
                    f11100i = r6
                    r6 = 2
                    java.lang.Object[] r9 = new java.lang.Object[r6]     // Catch:{ all -> 0x0056 }
                    r6 = 42
                    java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch:{ all -> 0x0056 }
                    r10 = 1
                    r9[r10] = r6     // Catch:{ all -> 0x0056 }
                    r6 = 0
                    r9[r6] = r7     // Catch:{ all -> 0x0056 }
                    r6 = 507135941(0x1e3a47c5, float:9.8616E-21)
                    java.lang.Object r7 = com.facetec.sdk.jf.c((int) r6)     // Catch:{ all -> 0x0056 }
                    if (r7 != 0) goto L_0x1550
                    int r6 = android.os.Process.myPid()     // Catch:{ all -> 0x0056 }
                    int r6 = r6 >> 22
                    r7 = 24
                    int r41 = 24 - r6
                    int r6 = android.text.TextUtils.indexOf(r3, r3)     // Catch:{ all -> 0x0056 }
                    char r6 = (char) r6     // Catch:{ all -> 0x0056 }
                    int r7 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0056 }
                    r5 = 16
                    int r7 = r7 >> r5
                    int r7 = r7 + 689
                    byte[] r10 = $$a     // Catch:{ all -> 0x0056 }
                    int r10 = r10.length     // Catch:{ all -> 0x0056 }
                    byte r10 = (byte) r10     // Catch:{ all -> 0x0056 }
                    r11 = 4
                    int r12 = r10 + -4
                    byte r11 = (byte) r12     // Catch:{ all -> 0x0056 }
                    byte r12 = (byte) r11     // Catch:{ all -> 0x0056 }
                    r13 = 1
                    java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x0056 }
                    k(r10, r11, r12, r14)     // Catch:{ all -> 0x0056 }
                    r10 = 0
                    r11 = r14[r10]     // Catch:{ all -> 0x0056 }
                    r46 = r11
                    java.lang.String r46 = (java.lang.String) r46     // Catch:{ all -> 0x0056 }
                    r11 = 2
                    java.lang.Class[] r12 = new java.lang.Class[r11]     // Catch:{ all -> 0x0056 }
                    r12[r10] = r4     // Catch:{ all -> 0x0056 }
                    java.lang.Class r10 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0056 }
                    r11 = 1
                    r12[r11] = r10     // Catch:{ all -> 0x0056 }
                    r44 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
                    r45 = 0
                    r42 = r6
                    r43 = r7
                    r47 = r12
                    java.lang.Object r7 = com.facetec.sdk.jf.c(r41, r42, r43, r44, r45, r46, r47)     // Catch:{ all -> 0x0056 }
                L_0x1550:
                    java.lang.reflect.Method r7 = (java.lang.reflect.Method) r7     // Catch:{ all -> 0x0056 }
                    r6 = 0
                    java.lang.Object r7 = r7.invoke(r6, r9)     // Catch:{ all -> 0x0056 }
                    java.lang.Long r7 = (java.lang.Long) r7     // Catch:{ all -> 0x0056 }
                    long r6 = r7.longValue()     // Catch:{ all -> 0x0056 }
                    r9 = -304546283(0xffffffffedd8fe15, float:-8.394491E27)
                    long r9 = (long) r9
                    java.lang.Thread r11 = java.lang.Thread.currentThread()
                    int r11 = r11.getPriority()
                    r12 = 303(0x12f, float:4.25E-43)
                    long r12 = (long) r12
                    long r12 = r12 * r9
                    r14 = -301(0xfffffffffffffed3, float:NaN)
                    long r14 = (long) r14
                    long r14 = r14 * r6
                    long r14 = r14 + r12
                    r12 = -302(0xfffffffffffffed2, float:NaN)
                    long r12 = (long) r12
                    long r41 = r9 ^ r1
                    r43 = r6
                    long r5 = (long) r11
                    long r45 = r5 ^ r1
                    long r45 = r41 | r45
                    long r45 = r45 | r43
                    long r45 = r45 ^ r1
                    long r47 = r9 | r43
                    long r47 = r47 | r5
                    long r47 = r47 ^ r1
                    long r45 = r45 | r47
                    long r12 = r12 * r45
                    long r12 = r12 + r14
                    r7 = -604(0xfffffffffffffda4, float:NaN)
                    long r14 = (long) r7
                    long r41 = r41 | r43
                    long r41 = r41 | r5
                    long r41 = r41 ^ r1
                    long r14 = r14 * r41
                    long r14 = r14 + r12
                    r7 = 302(0x12e, float:4.23E-43)
                    long r11 = (long) r7
                    long r41 = r43 ^ r1
                    long r9 = r41 | r9
                    long r9 = r9 ^ r1
                    long r5 = r43 | r5
                    long r5 = r5 ^ r1
                    long r5 = r5 | r9
                    long r11 = r11 * r5
                    long r11 = r11 + r14
                    r5 = 1942193830(0x73c386a6, float:3.0982327E31)
                    long r5 = (long) r5
                    long r11 = r11 + r5
                    r5 = 32
                    long r6 = r11 >> r5
                    int r5 = (int) r6
                    int r6 = android.os.Process.myUid()
                    r7 = -1711474897(0xffffffff99fcf72f, float:-2.6156026E-23)
                    r7 = r7 | r6
                    int r7 = ~r7
                    int r9 = ~r6
                    r10 = -274248486(0xffffffffefa74cda, float:-1.0355381E29)
                    r9 = r9 | r10
                    int r9 = ~r9
                    r7 = r7 | r9
                    int r7 = r7 * -318
                    r9 = -173550306(0xfffffffff5a7d51e, float:-4.255059E32)
                    int r7 = r7 + r9
                    r9 = 1713850578(0x662748d2, float:1.9749463E23)
                    r9 = r9 | r6
                    int r9 = ~r9
                    r10 = -1988099064(0xffffffff89800408, float:-3.081867E-33)
                    r9 = r9 | r10
                    int r9 = r9 * -318
                    int r9 = r9 + r7
                    r7 = -1713850579(0xffffffff99d8b72d, float:-2.240786E-23)
                    r6 = r6 | r7
                    int r6 = ~r6
                    r7 = 276624167(0x107cf327, float:4.9885555E-29)
                    r6 = r6 | r7
                    int r6 = r6 * 318
                    int r6 = r6 + r9
                    r5 = r5 & r6
                    int r6 = (int) r11
                    long r9 = android.os.SystemClock.uptimeMillis()
                    int r7 = (int) r9
                    r9 = 1920730131(0x727c0413, float:4.9916895E30)
                    r9 = r9 | r7
                    int r9 = ~r9
                    r10 = -2130554492(0xffffffff81025184, float:-2.3935714E-38)
                    r9 = r9 | r10
                    int r9 = r9 * -566
                    r10 = -445258707(0xffffffffe575e42d, float:-7.2574306E22)
                    int r9 = r9 + r10
                    r10 = -209824361(0xfffffffff37e5597, float:-2.0150442E31)
                    r7 = r7 | r10
                    int r7 = ~r7
                    int r7 = r7 * 566
                    int r7 = r7 + r9
                    r6 = r6 & r7
                    r7 = r5 ^ r6
                    r5 = r5 & r6
                    r5 = r5 | r7
                    r6 = 477111747(0x1c7025c3, float:7.9458145E-22)
                    if (r5 == r6) goto L_0x1707
                L_0x160a:
                    if (r8 == 0) goto L_0x160f
                    r5 = 1
                L_0x160d:
                    r6 = 1
                    goto L_0x1611
                L_0x160f:
                    r5 = 0
                    goto L_0x160d
                L_0x1611:
                    if (r5 == r6) goto L_0x1615
                    goto L_0x1285
                L_0x1615:
                    r5 = 2
                    java.lang.Object[] r7 = new java.lang.Object[r5]     // Catch:{ all -> 0x0056 }
                    r5 = 42
                    java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ all -> 0x0056 }
                    r7[r6] = r5     // Catch:{ all -> 0x0056 }
                    r5 = 0
                    r7[r5] = r8     // Catch:{ all -> 0x0056 }
                    r6 = 507135941(0x1e3a47c5, float:9.8616E-21)
                    java.lang.Object r6 = com.facetec.sdk.jf.c((int) r6)     // Catch:{ all -> 0x0056 }
                    if (r6 != 0) goto L_0x1675
                    r8 = 0
                    int r6 = android.widget.ExpandableListView.getPackedPositionType(r8)     // Catch:{ all -> 0x0056 }
                    r10 = 24
                    int r41 = 24 - r6
                    int r6 = android.graphics.Color.rgb(r5, r5, r5)     // Catch:{ all -> 0x0056 }
                    r5 = 16777216(0x1000000, float:2.3509887E-38)
                    int r6 = r6 + r5
                    char r5 = (char) r6     // Catch:{ all -> 0x0056 }
                    long r10 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x0056 }
                    int r6 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
                    int r6 = 690 - r6
                    byte[] r8 = $$a     // Catch:{ all -> 0x0056 }
                    int r8 = r8.length     // Catch:{ all -> 0x0056 }
                    byte r8 = (byte) r8     // Catch:{ all -> 0x0056 }
                    r9 = 4
                    int r10 = r8 + -4
                    byte r9 = (byte) r10     // Catch:{ all -> 0x0056 }
                    byte r10 = (byte) r9     // Catch:{ all -> 0x0056 }
                    r11 = 1
                    java.lang.Object[] r12 = new java.lang.Object[r11]     // Catch:{ all -> 0x0056 }
                    k(r8, r9, r10, r12)     // Catch:{ all -> 0x0056 }
                    r8 = 0
                    r9 = r12[r8]     // Catch:{ all -> 0x0056 }
                    r46 = r9
                    java.lang.String r46 = (java.lang.String) r46     // Catch:{ all -> 0x0056 }
                    r9 = 2
                    java.lang.Class[] r10 = new java.lang.Class[r9]     // Catch:{ all -> 0x0056 }
                    r10[r8] = r4     // Catch:{ all -> 0x0056 }
                    java.lang.Class r8 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0056 }
                    r9 = 1
                    r10[r9] = r8     // Catch:{ all -> 0x0056 }
                    r44 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
                    r45 = 0
                    r42 = r5
                    r43 = r6
                    r47 = r10
                    java.lang.Object r6 = com.facetec.sdk.jf.c(r41, r42, r43, r44, r45, r46, r47)     // Catch:{ all -> 0x0056 }
                L_0x1675:
                    java.lang.reflect.Method r6 = (java.lang.reflect.Method) r6     // Catch:{ all -> 0x0056 }
                    r5 = 0
                    java.lang.Object r6 = r6.invoke(r5, r7)     // Catch:{ all -> 0x0056 }
                    java.lang.Long r6 = (java.lang.Long) r6     // Catch:{ all -> 0x0056 }
                    long r5 = r6.longValue()     // Catch:{ all -> 0x0056 }
                    r7 = 772556775(0x2e0c47e7, float:3.1896177E-11)
                    long r7 = (long) r7
                    long r9 = android.os.Process.getElapsedCpuTime()
                    int r10 = (int) r9
                    r9 = 217(0xd9, float:3.04E-43)
                    long r11 = (long) r9
                    long r11 = r11 * r7
                    r9 = -215(0xffffffffffffff29, float:NaN)
                    long r13 = (long) r9
                    long r13 = r13 * r5
                    long r13 = r13 + r11
                    r9 = 216(0xd8, float:3.03E-43)
                    long r11 = (long) r9
                    long r9 = (long) r10
                    long r36 = r7 | r9
                    long r36 = r36 ^ r1
                    long r36 = r36 * r11
                    long r36 = r36 + r13
                    r13 = -216(0xffffffffffffff28, float:NaN)
                    long r13 = (long) r13
                    long r41 = r5 ^ r1
                    long r41 = r7 | r41
                    long r9 = r9 ^ r1
                    long r41 = r41 | r9
                    long r13 = r13 * r41
                    long r13 = r13 + r36
                    long r7 = r7 | r9
                    long r7 = r7 ^ r1
                    long r5 = r5 | r7
                    long r11 = r11 * r5
                    long r11 = r11 + r13
                    r5 = 865090772(0x33903cd4, float:6.716587E-8)
                    long r5 = (long) r5
                    long r11 = r11 + r5
                    r5 = 32
                    long r6 = r11 >> r5
                    int r5 = (int) r6
                    long r6 = android.os.Process.getElapsedCpuTime()
                    int r7 = (int) r6
                    int r6 = ~r7
                    r7 = 2080341589(0x7bff7e55, float:2.653196E36)
                    r7 = r7 | r6
                    int r7 = ~r7
                    int r7 = r7 * -783
                    r8 = -615908945(0xffffffffdb49f9af, float:-5.6851E16)
                    int r7 = r7 + r8
                    r8 = 2037743104(0x79757e00, float:7.966677E34)
                    r6 = r6 | r8
                    int r6 = ~r6
                    r8 = 600516693(0x23cb2855, float:2.2026385E-17)
                    r6 = r6 | r8
                    int r6 = r6 * 783
                    int r6 = r6 + r7
                    r5 = r5 & r6
                    int r6 = (int) r11
                    int r7 = android.os.Process.myPid()
                    r8 = -693803614(0xffffffffd6a565a2, float:-9.0927964E13)
                    r9 = r8 | r7
                    int r9 = ~r9
                    r10 = -1449028187(0xffffffffa9a195a5, float:-7.1757955E-14)
                    r9 = r9 | r10
                    int r9 = r9 * 398
                    r10 = -1410578311(0xffffffffabec4879, float:-1.6788924E-12)
                    int r9 = r9 + r10
                    int r7 = ~r7
                    r7 = r7 | r8
                    int r7 = ~r7
                    r8 = -1449028187(0xffffffffa9a195a5, float:-7.1757955E-14)
                    r7 = r7 | r8
                    int r7 = r7 * 398
                    int r7 = r7 + r9
                    r6 = r6 & r7
                    r7 = r5 ^ r6
                    r5 = r5 & r6
                    r5 = r5 | r7
                    r6 = 477111747(0x1c7025c3, float:7.9458145E-22)
                    if (r5 != r6) goto L_0x1285
                L_0x1707:
                    r6 = 0
                    r7 = 0
                L_0x1709:
                    r5 = 28
                    if (r6 >= r5) goto L_0x188d
                    r5 = r38[r6]
                    r8 = 6
                    int[] r9 = new int[r8]
                    r9 = {-1320629217, 2098236879, -595879413, 2115900702, -1959307373, -760264766} // fill-array
                    long r10 = android.os.Process.getElapsedCpuTime()
                    r34 = 0
                    int r8 = (r10 > r34 ? 1 : (r10 == r34 ? 0 : -1))
                    int r8 = -r8
                    r10 = r8 | 13
                    r11 = 1
                    int r10 = r10 << r11
                    r8 = r8 ^ 13
                    int r10 = r10 - r8
                    java.lang.Object[] r8 = new java.lang.Object[r11]
                    l(r9, r10, r8)
                    r9 = 0
                    r8 = r8[r9]
                    java.lang.String r8 = (java.lang.String) r8
                    java.lang.String r5 = java.lang.String.valueOf(r5)
                    java.lang.String r5 = r8.concat(r5)
                    java.lang.Object[] r8 = new java.lang.Object[r11]     // Catch:{ all -> 0x0056 }
                    r8[r9] = r5     // Catch:{ all -> 0x0056 }
                    r5 = 649460466(0x26b5faf2, float:1.2627417E-15)
                    java.lang.Object r9 = com.facetec.sdk.jf.c((int) r5)     // Catch:{ all -> 0x0056 }
                    if (r9 != 0) goto L_0x1788
                    long r9 = android.os.SystemClock.elapsedRealtimeNanos()     // Catch:{ all -> 0x0056 }
                    r11 = 0
                    int r5 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
                    r9 = 24
                    int r41 = 24 - r5
                    int r5 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x0056 }
                    r9 = 16
                    int r5 = r5 >> r9
                    int r5 = 24219 - r5
                    char r10 = (char) r5     // Catch:{ all -> 0x0056 }
                    int r5 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x0056 }
                    int r11 = r5 >> 16
                    int r9 = r11 + 2019
                    r11 = 2
                    byte r12 = (byte) r11     // Catch:{ all -> 0x0056 }
                    int r14 = r12 + -2
                    byte r11 = (byte) r14     // Catch:{ all -> 0x0056 }
                    byte r14 = (byte) r11     // Catch:{ all -> 0x0056 }
                    r5 = 1
                    java.lang.Object[] r13 = new java.lang.Object[r5]     // Catch:{ all -> 0x0056 }
                    k(r12, r11, r14, r13)     // Catch:{ all -> 0x0056 }
                    r11 = 0
                    r12 = r13[r11]     // Catch:{ all -> 0x0056 }
                    r46 = r12
                    java.lang.String r46 = (java.lang.String) r46     // Catch:{ all -> 0x0056 }
                    java.lang.Class[] r12 = new java.lang.Class[r5]     // Catch:{ all -> 0x0056 }
                    r12[r11] = r4     // Catch:{ all -> 0x0056 }
                    r44 = -164708644(0xfffffffff62ebedc, float:-8.860652E32)
                    r45 = 0
                    r42 = r10
                    r43 = r9
                    r47 = r12
                    java.lang.Object r9 = com.facetec.sdk.jf.c(r41, r42, r43, r44, r45, r46, r47)     // Catch:{ all -> 0x0056 }
                L_0x1788:
                    java.lang.reflect.Method r9 = (java.lang.reflect.Method) r9     // Catch:{ all -> 0x0056 }
                    r5 = 0
                    java.lang.Object r8 = r9.invoke(r5, r8)     // Catch:{ all -> 0x0056 }
                    java.lang.Long r8 = (java.lang.Long) r8     // Catch:{ all -> 0x0056 }
                    long r8 = r8.longValue()     // Catch:{ all -> 0x0056 }
                    r5 = 258904559(0xf6e91ef, float:1.1762412E-29)
                    long r10 = (long) r5
                    int r5 = android.support.v4.media.session.h.h()
                    r12 = 1058(0x422, float:1.483E-42)
                    long r12 = (long) r12
                    r14 = 530(0x212, float:7.43E-43)
                    long r14 = (long) r14
                    long r41 = r14 * r10
                    long r41 = r41 + r12
                    long r14 = r14 * r8
                    long r14 = r14 + r41
                    r12 = 529(0x211, float:7.41E-43)
                    long r12 = (long) r12
                    r36 = r3
                    r19 = r4
                    long r3 = (long) r5
                    long r41 = r3 ^ r1
                    long r41 = r41 | r10
                    long r41 = r41 ^ r1
                    long r43 = r10 | r8
                    long r43 = r43 ^ r1
                    long r41 = r41 | r43
                    long r41 = r41 * r12
                    long r41 = r41 + r14
                    long r8 = r8 ^ r1
                    long r3 = r3 | r10
                    long r3 = r3 ^ r1
                    long r3 = r3 | r8
                    long r12 = r12 * r3
                    long r12 = r12 + r41
                    r3 = -1125405539(0xffffffffbcebac9d, float:-0.028768832)
                    long r3 = (long) r3
                    long r12 = r12 + r3
                    r3 = 32
                    long r4 = r12 >> r3
                    int r3 = (int) r4
                    java.lang.Thread r4 = java.lang.Thread.currentThread()
                    int r4 = r4.getPriority()
                    int r5 = ~r4
                    r8 = 1802497983(0x6b6fefbf, float:2.9006544E26)
                    r5 = r5 | r8
                    int r5 = ~r5
                    int r5 = r5 * 433
                    r8 = -976530996(0xffffffffc5cb51cc, float:-6506.2246)
                    int r5 = r5 + r8
                    r8 = -1628382519(0xffffffff9ef0dac9, float:-2.5501476E-20)
                    r8 = r8 | r4
                    int r8 = ~r8
                    r9 = 191156107(0xb64cf8b, float:4.406734E-32)
                    r8 = r8 | r9
                    int r8 = r8 * -433
                    int r8 = r8 + r5
                    r4 = r4 | r9
                    int r4 = ~r4
                    r5 = 174115465(0xa60ca89, float:1.08233E-32)
                    r4 = r4 | r5
                    int r4 = r4 * 433
                    int r4 = r4 + r8
                    r3 = r3 & r4
                    int r4 = (int) r12
                    long r8 = android.os.SystemClock.elapsedRealtime()
                    int r5 = (int) r8
                    r8 = 1053038215(0x3ec41687, float:0.38298437)
                    r8 = r8 | r5
                    int r8 = ~r8
                    int r9 = ~r5
                    r10 = -381949443(0xffffffffe93be9fd, float:-1.4198382E25)
                    r10 = r10 | r9
                    int r10 = ~r10
                    r8 = r8 | r10
                    int r8 = r8 * -406
                    r10 = 1887572007(0x70821027, float:3.2202063E29)
                    int r8 = r8 + r10
                    r10 = -2238753(0xffffffffffddd6df, float:NaN)
                    r10 = r10 | r9
                    int r10 = ~r10
                    int r10 = r10 * -406
                    int r10 = r10 + r8
                    r8 = 384188194(0x16e63f22, float:3.7198346E-25)
                    r5 = r5 | r8
                    int r5 = ~r5
                    r8 = -1053038216(0xffffffffc13be978, float:-11.744499)
                    r8 = r8 | r9
                    int r8 = ~r8
                    r5 = r5 | r8
                    int r5 = r5 * 406
                    int r5 = r5 + r10
                    r4 = r4 & r5
                    r5 = r3 ^ r4
                    r3 = r3 & r4
                    r3 = r3 | r5
                    if (r3 != 0) goto L_0x183e
                    int r3 = f11099g
                    int r3 = r3 + 37
                    int r3 = r3 % 128
                    f11100i = r3
                    r3 = 0
                    goto L_0x183f
                L_0x183e:
                    r3 = 1
                L_0x183f:
                    int r4 = com.facetec.sdk.rc.a()
                    int r5 = r3 * 866
                    int r8 = r7 * -864
                    int r8 = -r8
                    int r8 = -r8
                    r9 = r5 ^ r8
                    r5 = r5 & r8
                    r8 = 1
                    int r5 = r5 << r8
                    int r9 = r9 + r5
                    int r5 = ~r7
                    int r8 = ~r3
                    int r10 = ~r4
                    r8 = r8 | r10
                    int r8 = ~r8
                    r11 = r5 ^ r8
                    r5 = r5 & r8
                    r5 = r5 | r11
                    int r5 = r5 * -865
                    int r5 = r5 + r9
                    r8 = r3 ^ r4
                    r9 = r3 & r4
                    r8 = r8 | r9
                    int r8 = ~r8
                    int r8 = r8 * 865
                    r9 = r5 & r8
                    r5 = r5 | r8
                    int r9 = r9 + r5
                    int r5 = ~r7
                    int r4 = ~r4
                    r7 = r5 ^ r4
                    r4 = r4 & r5
                    r4 = r4 | r7
                    int r4 = ~r4
                    r5 = r10 ^ r3
                    r3 = r3 & r10
                    r3 = r3 | r5
                    int r3 = ~r3
                    r5 = r4 ^ r3
                    r3 = r3 & r4
                    r3 = r3 | r5
                    int r3 = r3 * 865
                    r4 = r9 | r3
                    r5 = 1
                    int r4 = r4 << r5
                    r3 = r3 ^ r9
                    int r7 = r4 - r3
                    r3 = r6 | 1
                    int r3 = r3 << r5
                    r4 = r6 ^ 1
                    int r6 = r3 - r4
                    r4 = r19
                    r3 = r36
                    goto L_0x1709
                L_0x188d:
                    r36 = r3
                    r19 = r4
                    double r3 = (double) r7
                    r5 = 4627786387095237427(0x4039333333333333, double:25.2)
                    int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                    if (r7 < 0) goto L_0x189e
                    r3 = 1
                L_0x189c:
                    r4 = 1
                    goto L_0x18a0
                L_0x189e:
                    r3 = 0
                    goto L_0x189c
                L_0x18a0:
                    if (r3 == r4) goto L_0x436c
                    long r5 = android.os.SystemClock.elapsedRealtimeNanos()
                    r3 = -23288787(0xfffffffffe9ca42d, float:-1.0410601E38)
                    java.lang.String r8 = "잇䆙㴂혿"
                    java.lang.String r10 = "Ⲝ鲤揾ᑔ"
                    java.lang.String r11 = "蝔ޥݪ窘䖴⑌碈ᾅﶴ栧쉸Ᏸꨈ콡፭礿碽商宄겣䐇"
                    r12 = 0
                    int r7 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
                    int r7 = r3 - r7
                    r3 = 0
                    int r5 = android.graphics.Color.red(r3)
                    char r9 = (char) r5
                    java.lang.Object[] r5 = new java.lang.Object[r4]
                    r12 = r5
                    m(r7, r8, r9, r10, r11, r12)
                    r5 = r5[r3]
                    java.lang.String r5 = (java.lang.String) r5
                    java.lang.Object[] r6 = new java.lang.Object[r4]     // Catch:{ all -> 0x0056 }
                    r6[r3] = r5     // Catch:{ all -> 0x0056 }
                    r3 = -310384837(0xffffffffed7fe73b, float:-4.9498886E27)
                    java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x0056 }
                    if (r3 != 0) goto L_0x1908
                    int r3 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x0056 }
                    r4 = 16
                    int r3 = r3 >> r4
                    r4 = 24
                    int r7 = r3 + 24
                    r3 = 0
                    int r8 = android.widget.ExpandableListView.getPackedPositionGroup(r3)     // Catch:{ all -> 0x0056 }
                    char r8 = (char) r8     // Catch:{ all -> 0x0056 }
                    float r3 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x0056 }
                    r4 = 0
                    int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
                    int r9 = 594 - r3
                    r3 = 0
                    byte r4 = (byte) r3     // Catch:{ all -> 0x0056 }
                    byte r10 = (byte) r4     // Catch:{ all -> 0x0056 }
                    byte r11 = (byte) r10     // Catch:{ all -> 0x0056 }
                    r12 = 1
                    java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ all -> 0x0056 }
                    k(r4, r10, r11, r13)     // Catch:{ all -> 0x0056 }
                    r4 = r13[r3]     // Catch:{ all -> 0x0056 }
                    java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x0056 }
                    java.lang.Class[] r13 = new java.lang.Class[r12]     // Catch:{ all -> 0x0056 }
                    r13[r3] = r19     // Catch:{ all -> 0x0056 }
                    r10 = 1038394133(0x3de4a315, float:0.11163918)
                    r11 = 0
                    r12 = r4
                    java.lang.Object r3 = com.facetec.sdk.jf.c(r7, r8, r9, r10, r11, r12, r13)     // Catch:{ all -> 0x0056 }
                L_0x1908:
                    java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x0056 }
                    r4 = 0
                    java.lang.Object r3 = r3.invoke(r4, r6)     // Catch:{ all -> 0x0056 }
                    java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x0056 }
                    long r3 = r3.longValue()     // Catch:{ all -> 0x0056 }
                    r6 = -1542555184(0xffffffffa40e79d0, float:-3.089452E-17)
                    long r6 = (long) r6
                    int r8 = android.os.Process.myUid()
                    r9 = -575(0xfffffffffffffdc1, float:NaN)
                    long r9 = (long) r9
                    long r11 = r9 * r6
                    long r13 = r9 * r3
                    long r13 = r13 + r11
                    r11 = 576(0x240, float:8.07E-43)
                    long r11 = (long) r11
                    long r41 = r6 ^ r1
                    long r43 = r3 ^ r1
                    long r45 = r41 | r43
                    long r45 = r45 ^ r1
                    r47 = r6
                    long r5 = (long) r8
                    long r7 = r43 | r5
                    long r7 = r7 ^ r1
                    long r7 = r45 | r7
                    long r7 = r7 * r11
                    long r7 = r7 + r13
                    long r3 = r41 | r3
                    long r3 = r3 ^ r1
                    long r5 = r5 ^ r1
                    long r5 = r43 | r5
                    long r5 = r5 | r47
                    long r5 = r5 ^ r1
                    long r3 = r3 | r5
                    long r3 = r3 * r11
                    long r3 = r3 + r7
                    long r45 = r45 * r11
                    long r45 = r45 + r3
                    r3 = 1709484044(0x65e4a80c, float:1.3497493E23)
                    long r3 = (long) r3
                    long r3 = r45 + r3
                    r5 = 32
                    long r6 = r3 >> r5
                    int r5 = (int) r6
                    int r6 = android.os.Process.myPid()
                    r7 = -100820417(0xfffffffff9fd9a3f, float:-1.6459745E35)
                    r7 = r7 | r6
                    int r7 = ~r7
                    r8 = 1336405994(0x4fa7efea, float:5.6350362E9)
                    r8 = r8 | r6
                    int r8 = ~r8
                    r7 = r7 | r8
                    int r7 = r7 * 69
                    r8 = 1742160360(0x67d741e8, float:2.0330491E24)
                    int r7 = r7 + r8
                    r8 = -253978601(0xfffffffff0dc9817, float:-5.4616454E29)
                    r8 = r8 | r6
                    int r8 = ~r8
                    r13 = 153158184(0x9210228, float:1.9380684E-33)
                    r8 = r8 | r13
                    r13 = 1183247810(0x4686edc2, float:17270.879)
                    r6 = r6 | r13
                    int r6 = ~r6
                    r6 = r6 | r8
                    r8 = -69
                    r13 = 1673046154(0x63b8a88a, float:6.812691E21)
                    int r6 = android.support.v4.media.session.h.k(r6, r8, r7, r13)
                    r5 = r5 & r6
                    int r4 = (int) r3
                    int r3 = android.os.Process.myTid()
                    r6 = 1350947104(0x5085d120, float:1.79605996E10)
                    r6 = r6 | r3
                    int r6 = ~r6
                    r7 = -86279306(0xfffffffffadb7b76, float:-5.6980855E35)
                    r6 = r6 | r7
                    int r6 = r6 * -366
                    r7 = 926822729(0x373e3149, float:1.1336358E-5)
                    int r6 = r6 + r7
                    r7 = -85984394(0xfffffffffadffb76, float:-5.814912E35)
                    r3 = r3 | r7
                    int r3 = ~r3
                    r7 = 1350652192(0x50815120, float:1.73566198E10)
                    r3 = r3 | r7
                    int r3 = r3 * 366
                    int r3 = r3 + r6
                    r3 = r3 & r4
                    r4 = r5 ^ r3
                    r3 = r3 & r5
                    r3 = r3 | r4
                    long r3 = (long) r3
                    long r5 = android.os.SystemClock.currentThreadTimeMillis()
                    r7 = -1
                    r13 = -1876902487(0xffffffff9020bda9, float:-3.1700545E-29)
                    java.lang.String r42 = "잇䆙㴂혿"
                    r14 = 53109(0xcf75, float:7.4422E-41)
                    java.lang.String r44 = "ꡰ₽疐뿏"
                    java.lang.String r45 = "䢷䳆뀊⑕᝸否箱≷⹋䝋ꊆ噕⏌켼㶯"
                    int r15 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                    int r5 = -r15
                    r6 = r5 ^ r13
                    r5 = r5 & r13
                    r7 = 1
                    int r5 = r5 << r7
                    int r41 = r6 + r5
                    r5 = 0
                    int r8 = android.widget.ExpandableListView.getPackedPositionType(r5)
                    int r5 = -r8
                    int r5 = -r5
                    r6 = r5 & r14
                    r5 = r5 | r14
                    int r6 = r6 + r5
                    char r5 = (char) r6
                    java.lang.Object[] r6 = new java.lang.Object[r7]
                    r43 = r5
                    r46 = r6
                    m(r41, r42, r43, r44, r45, r46)
                    r5 = 0
                    r6 = r6[r5]
                    java.lang.String r6 = (java.lang.String) r6
                    java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x0056 }
                    r8[r5] = r6     // Catch:{ all -> 0x0056 }
                    r6 = -310384837(0xffffffffed7fe73b, float:-4.9498886E27)
                    java.lang.Object r6 = com.facetec.sdk.jf.c((int) r6)     // Catch:{ all -> 0x0056 }
                    if (r6 != 0) goto L_0x1a2a
                    long r6 = android.os.SystemClock.elapsedRealtimeNanos()     // Catch:{ all -> 0x0056 }
                    r13 = 0
                    int r15 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1))
                    int r41 = 25 - r15
                    int r6 = android.view.KeyEvent.getDeadChar(r5, r5)     // Catch:{ all -> 0x0056 }
                    char r6 = (char) r6     // Catch:{ all -> 0x0056 }
                    int r7 = android.widget.ExpandableListView.getPackedPositionChild(r13)     // Catch:{ all -> 0x0056 }
                    int r7 = r7 + 594
                    byte r13 = (byte) r5     // Catch:{ all -> 0x0056 }
                    byte r14 = (byte) r13     // Catch:{ all -> 0x0056 }
                    byte r15 = (byte) r14     // Catch:{ all -> 0x0056 }
                    r48 = r11
                    r5 = 1
                    java.lang.Object[] r11 = new java.lang.Object[r5]     // Catch:{ all -> 0x0056 }
                    k(r13, r14, r15, r11)     // Catch:{ all -> 0x0056 }
                    r12 = 0
                    r11 = r11[r12]     // Catch:{ all -> 0x0056 }
                    r46 = r11
                    java.lang.String r46 = (java.lang.String) r46     // Catch:{ all -> 0x0056 }
                    java.lang.Class[] r11 = new java.lang.Class[r5]     // Catch:{ all -> 0x0056 }
                    r11[r12] = r19     // Catch:{ all -> 0x0056 }
                    r44 = 1038394133(0x3de4a315, float:0.11163918)
                    r45 = 0
                    r42 = r6
                    r43 = r7
                    r47 = r11
                    java.lang.Object r6 = com.facetec.sdk.jf.c(r41, r42, r43, r44, r45, r46, r47)     // Catch:{ all -> 0x0056 }
                    goto L_0x1a2c
                L_0x1a2a:
                    r48 = r11
                L_0x1a2c:
                    java.lang.reflect.Method r6 = (java.lang.reflect.Method) r6     // Catch:{ all -> 0x0056 }
                    r5 = 0
                    java.lang.Object r6 = r6.invoke(r5, r8)     // Catch:{ all -> 0x0056 }
                    java.lang.Long r6 = (java.lang.Long) r6     // Catch:{ all -> 0x0056 }
                    long r5 = r6.longValue()     // Catch:{ all -> 0x0056 }
                    r7 = -779730334(0xffffffffd1864262, float:-7.2079917E10)
                    long r7 = (long) r7
                    long r11 = android.os.Process.getElapsedCpuTime()
                    int r12 = (int) r11
                    r11 = -1965(0xfffffffffffff853, float:NaN)
                    long r13 = (long) r11
                    long r13 = r13 * r7
                    r11 = 984(0x3d8, float:1.379E-42)
                    r41 = r9
                    long r9 = (long) r11
                    long r9 = r9 * r5
                    long r9 = r9 + r13
                    r11 = 983(0x3d7, float:1.377E-42)
                    long r13 = (long) r11
                    long r43 = r5 ^ r1
                    long r45 = r7 | r43
                    long r45 = r45 * r13
                    long r45 = r45 + r9
                    r9 = -983(0xfffffffffffffc29, float:NaN)
                    long r9 = (long) r9
                    long r7 = r7 ^ r1
                    long r11 = (long) r12
                    long r11 = r11 ^ r1
                    long r43 = r43 | r11
                    long r43 = r43 ^ r1
                    long r43 = r7 | r43
                    long r9 = r9 * r43
                    long r9 = r9 + r45
                    long r11 = r11 | r7
                    long r11 = r11 ^ r1
                    long r5 = r5 | r7
                    long r5 = r5 ^ r1
                    long r5 = r5 | r11
                    long r13 = r13 * r5
                    long r13 = r13 + r9
                    r5 = 946659194(0x386cdf7a, float:5.6474913E-5)
                    long r5 = (long) r5
                    long r13 = r13 + r5
                    r5 = 32
                    long r6 = r13 >> r5
                    int r5 = (int) r6
                    int r6 = android.os.Process.myPid()
                    r7 = -1447749345(0xffffffffa9b5191f, float:-8.0423725E-14)
                    r7 = r7 | r6
                    int r7 = ~r7
                    int r8 = ~r6
                    r9 = -10522934(0xffffffffff5f6eca, float:-2.969931E38)
                    r9 = r9 | r8
                    int r9 = ~r9
                    r7 = r7 | r9
                    r9 = 1447749344(0x564ae6e0, float:5.5773237E13)
                    r9 = r9 | r8
                    int r9 = ~r9
                    r7 = r7 | r9
                    int r7 = r7 * -516
                    r10 = -2008522238(0xffffffff88486202, float:-6.030052E-34)
                    int r7 = r7 + r10
                    r10 = -1447716545(0xffffffffa9b5993f, float:-8.0645987E-14)
                    r6 = r6 | r10
                    int r6 = ~r6
                    r10 = 1458239477(0x56eaf7f5, float:1.29175344E14)
                    r8 = r8 | r10
                    int r8 = ~r8
                    r6 = r6 | r8
                    int r6 = r6 * 516
                    int r6 = r6 + r7
                    r7 = -1458239478(0xffffffffa915080a, float:-3.309162E-14)
                    r7 = r7 | r9
                    int r7 = r7 * 516
                    int r7 = r7 + r6
                    r5 = r5 & r7
                    int r6 = (int) r13
                    int r7 = android.os.Process.myUid()
                    int r8 = ~r7
                    r9 = 899020185(0x3595f599, float:1.1172843E-6)
                    r9 = r9 | r8
                    int r9 = ~r9
                    r10 = 538206224(0x20146010, float:1.2567872E-19)
                    r9 = r9 | r10
                    r10 = -873817242(0xffffffffcbea9b66, float:-3.0750412E7)
                    r7 = r7 | r10
                    int r7 = ~r7
                    r7 = r7 | r9
                    int r7 = r7 * -68
                    r9 = -1804313927(0xffffffff94745ab9, float:-1.2336744E-26)
                    int r7 = r7 + r9
                    r9 = -335611018(0xffffffffebfefb76, float:-6.165093E26)
                    r9 = r9 | r8
                    int r9 = ~r9
                    int r9 = r9 * -68
                    int r9 = r9 + r7
                    r7 = 873817241(0x34156499, float:1.3913304E-7)
                    r7 = r7 | r8
                    int r7 = ~r7
                    r8 = 563409168(0x2194f110, float:1.0092679E-18)
                    r7 = r7 | r8
                    int r7 = r7 * 68
                    int r7 = r7 + r9
                    r6 = r6 & r7
                    r5 = r5 | r6
                    long r5 = (long) r5
                    r7 = 0
                    int r9 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
                    if (r9 <= 0) goto L_0x1afb
                    int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                    if (r9 <= 0) goto L_0x1afb
                    r7 = 3
                    long r5 = r5 - r7
                    int r7 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                    if (r7 >= 0) goto L_0x1afb
                    int r3 = f11100i
                    int r3 = r3 + 43
                    int r3 = r3 % 128
                    f11099g = r3
                    r3 = 1
                    goto L_0x1afc
                L_0x1afb:
                    r3 = 0
                L_0x1afc:
                    if (r3 == 0) goto L_0x1b78
                    int r1 = f11099g
                    r2 = r1 | 49
                    r3 = 1
                    int r2 = r2 << r3
                    r1 = r1 ^ 49
                    int r2 = r2 - r1
                    int r2 = r2 % 128
                    f11100i = r2
                    r1 = 4
                    java.lang.Object[] r1 = new java.lang.Object[r1]
                    int[] r2 = new int[r3]
                    r1[r3] = r2
                    int[] r2 = new int[r3]
                    r4 = 2
                    r1[r4] = r2
                    int[] r4 = new int[r3]
                    r3 = 3
                    r1[r3] = r4
                    int[] r4 = (int[]) r4
                    r3 = 0
                    r4[r3] = r3
                    int[] r2 = (int[]) r2
                    r4 = 247(0xf7, float:3.46E-43)
                    r2[r3] = r4
                    r2 = 0
                    r1[r3] = r2
                    long r2 = android.os.Process.getElapsedCpuTime()
                    int r3 = (int) r2
                    int r2 = ~r3
                    r4 = 99772733(0x5f2693d, float:2.2796229E-35)
                    r4 = r4 | r2
                    int r4 = ~r4
                    r5 = 268533888(0x10018080, float:2.5539757E-29)
                    r4 = r4 | r5
                    r5 = -14698505(0xffffffffff1fb7f7, float:-2.1230245E38)
                    r3 = r3 | r5
                    int r3 = ~r3
                    r4 = r4 | r3
                    int r4 = r4 * -252
                    r5 = -795101577(0xffffffffd09bb677, float:-2.0899412E10)
                    int r4 = r4 + r5
                    r5 = 368306621(0x15f3e9bd, float:9.851569E-26)
                    r2 = r2 | r5
                    int r2 = ~r2
                    r2 = r2 | r3
                    int r2 = r2 * 252
                    int r2 = r2 + r4
                    r3 = 16
                    r4 = r2 ^ 16
                    r2 = r2 & r3
                    r3 = 1
                    int r2 = r2 << r3
                    int r4 = r4 + r2
                    r2 = -1198390209(0xffffffffb892043f, float:-6.9626134E-5)
                    r3 = r4 & r2
                    r2 = r2 | r4
                    int r3 = r3 + r2
                    int r2 = r3 << 13
                    int r4 = ~r2
                    r4 = r4 & r3
                    int r3 = ~r3
                    r2 = r2 & r3
                    r2 = r2 | r4
                    int r3 = r2 >>> 17
                    r2 = r2 ^ r3
                    r3 = 5
                    int r3 = r2 << 5
                    int r4 = ~r3
                    r4 = r4 & r2
                    int r2 = ~r2
                    r2 = r2 & r3
                    r2 = r2 | r4
                    r3 = 1
                    r3 = r1[r3]
                    int[] r3 = (int[]) r3
                    r4 = 0
                    r3[r4] = r2
                    return r1
                L_0x1b78:
                    r4 = 0
                    int r3 = android.graphics.drawable.Drawable.resolveOpacity(r4, r4)
                    int r3 = -r3
                    int r3 = -r3
                    r4 = -23288788(0xfffffffffe9ca42c, float:-1.04106E38)
                    r6 = r3 & r4
                    r3 = r3 | r4
                    int r7 = r6 + r3
                    int r3 = android.view.ViewConfiguration.getScrollBarSize()
                    r4 = 8
                    int r3 = r3 >> r4
                    char r9 = (char) r3
                    r3 = 1
                    java.lang.Object[] r4 = new java.lang.Object[r3]
                    java.lang.String r8 = "잇䆙㴂혿"
                    java.lang.String r10 = "Ⲝ鲤揾ᑔ"
                    java.lang.String r11 = "蝔ޥݪ窘䖴⑌碈ᾅﶴ栧쉸Ᏸꨈ콡፭礿碽商宄겣䐇"
                    r12 = r4
                    m(r7, r8, r9, r10, r11, r12)
                    r3 = 0
                    r4 = r4[r3]
                    java.lang.String r4 = (java.lang.String) r4
                    r6 = 1
                    java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ all -> 0x0056 }
                    r7[r3] = r4     // Catch:{ all -> 0x0056 }
                    r4 = -310384837(0xffffffffed7fe73b, float:-4.9498886E27)
                    java.lang.Object r4 = com.facetec.sdk.jf.c((int) r4)     // Catch:{ all -> 0x0056 }
                    if (r4 != 0) goto L_0x1be1
                    r6 = r36
                    int r4 = android.text.TextUtils.indexOf(r6, r6, r3)     // Catch:{ all -> 0x0056 }
                    r3 = 24
                    int r8 = 24 - r4
                    int r4 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x0056 }
                    int r4 = r4 >> r3
                    char r9 = (char) r4     // Catch:{ all -> 0x0056 }
                    int r3 = android.text.TextUtils.getTrimmedLength(r6)     // Catch:{ all -> 0x0056 }
                    int r10 = 593 - r3
                    r3 = 0
                    byte r4 = (byte) r3     // Catch:{ all -> 0x0056 }
                    byte r11 = (byte) r4     // Catch:{ all -> 0x0056 }
                    byte r12 = (byte) r11     // Catch:{ all -> 0x0056 }
                    r13 = 1
                    java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x0056 }
                    k(r4, r11, r12, r14)     // Catch:{ all -> 0x0056 }
                    r4 = r14[r3]     // Catch:{ all -> 0x0056 }
                    java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x0056 }
                    java.lang.Class[] r14 = new java.lang.Class[r13]     // Catch:{ all -> 0x0056 }
                    r14[r3] = r19     // Catch:{ all -> 0x0056 }
                    r11 = 1038394133(0x3de4a315, float:0.11163918)
                    r12 = 0
                    r13 = r4
                    java.lang.Object r4 = com.facetec.sdk.jf.c(r8, r9, r10, r11, r12, r13, r14)     // Catch:{ all -> 0x0056 }
                    goto L_0x1be3
                L_0x1be1:
                    r6 = r36
                L_0x1be3:
                    java.lang.reflect.Method r4 = (java.lang.reflect.Method) r4     // Catch:{ all -> 0x0056 }
                    r3 = 0
                    java.lang.Object r4 = r4.invoke(r3, r7)     // Catch:{ all -> 0x0056 }
                    java.lang.Long r4 = (java.lang.Long) r4     // Catch:{ all -> 0x0056 }
                    long r3 = r4.longValue()     // Catch:{ all -> 0x0056 }
                    r7 = -1189005642(0xffffffffb92136b6, float:-1.5374538E-4)
                    long r7 = (long) r7
                    java.lang.Thread r9 = java.lang.Thread.currentThread()
                    long r9 = r9.getId()
                    int r10 = (int) r9
                    r9 = -129(0xffffffffffffff7f, float:NaN)
                    long r11 = (long) r9
                    long r11 = r11 * r7
                    r9 = 131(0x83, float:1.84E-43)
                    long r13 = (long) r9
                    long r13 = r13 * r3
                    long r13 = r13 + r11
                    r9 = 130(0x82, float:1.82E-43)
                    long r11 = (long) r9
                    long r36 = r3 ^ r1
                    long r9 = (long) r10
                    long r43 = r9 ^ r1
                    long r43 = r36 | r43
                    long r43 = r43 | r7
                    long r43 = r43 ^ r1
                    long r43 = r43 * r11
                    long r43 = r43 + r13
                    r13 = -260(0xfffffffffffffefc, float:NaN)
                    long r13 = (long) r13
                    long r36 = r36 | r7
                    long r45 = r36 ^ r1
                    long r13 = r13 * r45
                    long r13 = r13 + r43
                    long r7 = r7 ^ r1
                    long r3 = r3 | r7
                    long r3 = r3 ^ r1
                    long r7 = r36 | r9
                    long r7 = r7 ^ r1
                    long r3 = r3 | r7
                    long r11 = r11 * r3
                    long r11 = r11 + r13
                    r3 = 1355934502(0x50d1eb26, float:2.81747907E10)
                    long r3 = (long) r3
                    long r11 = r11 + r3
                    r3 = 32
                    long r7 = r11 >> r3
                    int r3 = (int) r7
                    java.lang.Thread r4 = java.lang.Thread.currentThread()
                    long r7 = r4.getId()
                    int r4 = (int) r7
                    r7 = -277971459(0xffffffffef6e7dfd, float:-7.3809743E28)
                    r7 = r7 | r4
                    int r7 = ~r7
                    r8 = 1157638216(0x45002848, float:2050.5176)
                    r7 = r7 | r8
                    int r7 = r7 * 501
                    r8 = -543681832(0xffffffffdf9812d8, float:-2.1916117E19)
                    int r7 = r7 + r8
                    int r4 = ~r4
                    r8 = -277971459(0xffffffffef6e7dfd, float:-7.3809743E28)
                    r4 = r4 | r8
                    int r4 = ~r4
                    int r4 = r4 * 501
                    int r4 = r4 + r7
                    r3 = r3 & r4
                    int r4 = (int) r11
                    int r7 = android.os.Process.myUid()
                    int r8 = ~r7
                    r9 = -1691638213(0xffffffff9b2ba63b, float:-1.41985E-22)
                    r10 = r9 | r8
                    int r10 = ~r10
                    r11 = 1166102673(0x45815091, float:4138.071)
                    r12 = r11 | r7
                    int r12 = ~r12
                    r10 = r10 | r12
                    int r10 = r10 * 959
                    r12 = 1380333575(0x52463807, float:2.12835877E11)
                    int r10 = r10 + r12
                    r7 = r7 | r9
                    int r7 = ~r7
                    r8 = r8 | r11
                    int r8 = ~r8
                    r7 = r7 | r8
                    int r7 = r7 * 959
                    int r7 = r7 + r10
                    r4 = r4 & r7
                    r7 = r3 ^ r4
                    r3 = r3 & r4
                    r3 = r3 | r7
                    long r3 = (long) r3
                    int r7 = android.view.ViewConfiguration.getPressedStateDuration()
                    r5 = 16
                    int r8 = r7 >> 16
                    int r7 = android.view.KeyEvent.getModifierMetaStateMask()
                    byte r7 = (byte) r7
                    int r7 = ~r7
                    r9 = 46251(0xb4ab, float:6.4811E-41)
                    int r9 = r9 - r7
                    char r10 = (char) r9
                    r7 = 1
                    java.lang.Object[] r14 = new java.lang.Object[r7]
                    java.lang.String r9 = "잇䆙㴂혿"
                    java.lang.String r11 = "㓂狑ꮷ䦴"
                    java.lang.String r12 = "⼳뚨䯵磝"
                    r13 = r14
                    m(r8, r9, r10, r11, r12, r13)
                    r7 = 0
                    r8 = r14[r7]
                    java.lang.String r8 = (java.lang.String) r8
                    r9 = 1
                    java.lang.Object[] r10 = new java.lang.Object[r9]     // Catch:{ all -> 0x0056 }
                    r10[r7] = r8     // Catch:{ all -> 0x0056 }
                    r7 = -310384837(0xffffffffed7fe73b, float:-4.9498886E27)
                    java.lang.Object r7 = com.facetec.sdk.jf.c((int) r7)     // Catch:{ all -> 0x0056 }
                    if (r7 != 0) goto L_0x1cf3
                    float r7 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x0056 }
                    r8 = 0
                    int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
                    r8 = 24
                    int r50 = 24 - r7
                    int r7 = android.os.Process.myPid()     // Catch:{ all -> 0x0056 }
                    int r7 = r7 >> 22
                    char r7 = (char) r7     // Catch:{ all -> 0x0056 }
                    int r8 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x0056 }
                    r5 = 16
                    int r8 = r8 >> r5
                    int r8 = r8 + 593
                    r9 = 0
                    byte r11 = (byte) r9     // Catch:{ all -> 0x0056 }
                    byte r12 = (byte) r11     // Catch:{ all -> 0x0056 }
                    byte r13 = (byte) r12     // Catch:{ all -> 0x0056 }
                    r14 = 1
                    java.lang.Object[] r5 = new java.lang.Object[r14]     // Catch:{ all -> 0x0056 }
                    k(r11, r12, r13, r5)     // Catch:{ all -> 0x0056 }
                    r5 = r5[r9]     // Catch:{ all -> 0x0056 }
                    r55 = r5
                    java.lang.String r55 = (java.lang.String) r55     // Catch:{ all -> 0x0056 }
                    java.lang.Class[] r5 = new java.lang.Class[r14]     // Catch:{ all -> 0x0056 }
                    r5[r9] = r19     // Catch:{ all -> 0x0056 }
                    r53 = 1038394133(0x3de4a315, float:0.11163918)
                    r54 = 0
                    r51 = r7
                    r52 = r8
                    r56 = r5
                    java.lang.Object r7 = com.facetec.sdk.jf.c(r50, r51, r52, r53, r54, r55, r56)     // Catch:{ all -> 0x0056 }
                L_0x1cf3:
                    java.lang.reflect.Method r7 = (java.lang.reflect.Method) r7     // Catch:{ all -> 0x0056 }
                    r5 = 0
                    java.lang.Object r7 = r7.invoke(r5, r10)     // Catch:{ all -> 0x0056 }
                    java.lang.Long r7 = (java.lang.Long) r7     // Catch:{ all -> 0x0056 }
                    long r7 = r7.longValue()     // Catch:{ all -> 0x0056 }
                    r5 = -1305488194(0xffffffffb22fd4be, float:-1.0234713E-8)
                    long r9 = (long) r5
                    java.lang.Runtime r5 = java.lang.Runtime.getRuntime()
                    long r11 = r5.freeMemory()
                    int r5 = (int) r11
                    r11 = 758(0x2f6, float:1.062E-42)
                    long r11 = (long) r11
                    long r11 = r11 * r9
                    r13 = -756(0xfffffffffffffd0c, float:NaN)
                    long r13 = (long) r13
                    long r36 = r13 * r7
                    long r36 = r36 + r11
                    r11 = -757(0xfffffffffffffd0b, float:NaN)
                    long r11 = (long) r11
                    r43 = r13
                    long r13 = (long) r5
                    long r45 = r13 ^ r1
                    long r50 = r9 | r45
                    long r11 = r11 * r50
                    long r11 = r11 + r36
                    r5 = 1514(0x5ea, float:2.122E-42)
                    r36 = r6
                    long r5 = (long) r5
                    long r37 = r7 ^ r1
                    long r50 = r37 | r9
                    long r50 = r50 | r13
                    long r50 = r50 ^ r1
                    long r5 = r5 * r50
                    long r5 = r5 + r11
                    r11 = 757(0x2f5, float:1.061E-42)
                    long r11 = (long) r11
                    long r50 = r9 ^ r1
                    long r50 = r50 | r37
                    long r50 = r50 ^ r1
                    long r37 = r37 | r45
                    long r37 = r37 ^ r1
                    long r37 = r50 | r37
                    long r7 = r7 | r9
                    long r7 = r7 | r13
                    long r7 = r7 ^ r1
                    long r7 = r37 | r7
                    long r11 = r11 * r7
                    long r11 = r11 + r5
                    r5 = 1472417054(0x57c34d1e, float:4.29471966E14)
                    long r5 = (long) r5
                    long r11 = r11 + r5
                    r5 = 32
                    long r6 = r11 >> r5
                    int r5 = (int) r6
                    long r6 = android.os.SystemClock.elapsedRealtime()
                    int r7 = (int) r6
                    int r6 = ~r7
                    r8 = 1564882058(0x5d46348a, float:8.92637E17)
                    r9 = r8 | r6
                    int r9 = ~r9
                    r10 = -1565488587(0xffffffffa2b08a35, float:-4.785123E-18)
                    r9 = r9 | r10
                    r10 = 1292858826(0x4d0f75ca, float:1.50428832E8)
                    r13 = r10 | r6
                    int r13 = ~r13
                    r9 = r9 | r13
                    int r9 = r9 * -1136
                    r13 = 1738041050(0x679866da, float:1.439394E24)
                    int r9 = r9 + r13
                    r8 = r8 | r7
                    int r8 = ~r8
                    r10 = r10 | r7
                    int r10 = ~r10
                    r8 = r8 | r10
                    r10 = -1564882059(0xffffffffa2b9cb75, float:-5.035977E-18)
                    r10 = r10 | r6
                    r13 = -1292252299(0xffffffffb2f9cb75, float:-2.9079937E-8)
                    r13 = r13 | r6
                    int r13 = ~r13
                    r8 = r8 | r13
                    int r8 = r8 * -568
                    int r8 = r8 + r9
                    int r9 = ~r10
                    r10 = -1292858827(0xffffffffb2f08a35, float:-2.8002527E-8)
                    r6 = r6 | r10
                    int r6 = ~r6
                    r6 = r6 | r9
                    r9 = 1565488586(0x5d4f75ca, float:9.3431729E17)
                    r7 = r7 | r9
                    int r7 = ~r7
                    r6 = r6 | r7
                    int r6 = r6 * 568
                    int r6 = r6 + r8
                    r5 = r5 & r6
                    int r6 = (int) r11
                    int r7 = android.os.Process.myPid()
                    r8 = -96627121(0xfffffffffa3d964f, float:-2.4609818E35)
                    r8 = r8 | r7
                    int r8 = ~r8
                    int r8 = r8 * -301
                    r9 = -1160736854(0xffffffffbad08faa, float:-0.0015911956)
                    int r8 = r8 + r9
                    r9 = 233008112(0xde36bf0, float:1.401594E-30)
                    r10 = r9 | r7
                    int r10 = ~r10
                    int r11 = ~r7
                    r12 = -1204218298(0xffffffffb8391646, float:-4.412818E-5)
                    r11 = r11 | r12
                    int r11 = ~r11
                    r10 = r10 | r11
                    int r10 = r10 * -301
                    int r10 = r10 + r8
                    r8 = 1204218297(0x47c6e9b9, float:101843.445)
                    r7 = r7 | r8
                    int r7 = ~r7
                    r7 = r7 | r9
                    int r7 = r7 * 301
                    int r7 = r7 + r10
                    r6 = r6 & r7
                    r7 = r5 ^ r6
                    r5 = r5 & r6
                    r5 = r5 | r7
                    long r5 = (long) r5
                    r7 = 0
                    int r9 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
                    if (r9 <= 0) goto L_0x1de5
                    int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                    if (r9 <= 0) goto L_0x1de5
                    int r7 = f11099g
                    r8 = r7 & 69
                    r7 = r7 | 69
                    int r8 = r8 + r7
                    int r8 = r8 % 128
                    f11100i = r8
                    r7 = 100
                    long r5 = r5 + r7
                    int r7 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                    if (r7 >= 0) goto L_0x1de5
                    r3 = 1
                    goto L_0x1de6
                L_0x1de5:
                    r3 = 0
                L_0x1de6:
                    if (r3 == 0) goto L_0x1ead
                    r3 = 4
                    java.lang.Object[] r1 = new java.lang.Object[r3]
                    r2 = 1
                    int[] r3 = new int[r2]
                    r1[r2] = r3
                    int[] r3 = new int[r2]
                    r4 = 2
                    r1[r4] = r3
                    int[] r4 = new int[r2]
                    r2 = 3
                    r1[r2] = r4
                    int[] r4 = (int[]) r4
                    r2 = 0
                    r4[r2] = r2
                    int[] r3 = (int[]) r3
                    r4 = 248(0xf8, float:3.48E-43)
                    r3[r2] = r4
                    r3 = 0
                    r1[r2] = r3
                    java.lang.Runtime r2 = java.lang.Runtime.getRuntime()
                    long r2 = r2.maxMemory()
                    int r3 = (int) r2
                    int r2 = ~r3
                    r4 = -9831009(0xffffffffff69fd9f, float:-3.11027E38)
                    r2 = r2 | r4
                    int r2 = ~r2
                    r4 = -67110929(0xfffffffffbfff7ef, float:-2.6581288E36)
                    r4 = r4 | r3
                    int r4 = ~r4
                    r2 = r2 | r4
                    int r2 = r2 * -302
                    r4 = -1169000587(0xffffffffba527775, float:-8.028665E-4)
                    int r2 = r2 + r4
                    r4 = -9831009(0xffffffffff69fd9f, float:-3.11027E38)
                    r4 = r4 | r3
                    int r4 = ~r4
                    int r4 = r4 * -604
                    int r4 = r4 + r2
                    r2 = -76941937(0xfffffffffb69f58f, float:-1.2147857E36)
                    r2 = r2 | r3
                    int r2 = ~r2
                    r3 = -397888249(0xffffffffe848b507, float:-3.7912506E24)
                    r2 = r2 | r3
                    r3 = 302(0x12e, float:4.23E-43)
                    r5 = -16
                    int r2 = android.support.v4.media.session.h.z(r2, r3, r4, r5)
                    int r3 = com.facetec.sdk.ps.a.b()
                    int r4 = r2 * 221
                    r5 = 454450715(0x1b165e1b, float:1.2438116E-22)
                    r6 = r4 & r5
                    r4 = r4 | r5
                    int r6 = r6 + r4
                    int r4 = ~r2
                    r5 = 1198390208(0x476dfbc0, float:60923.75)
                    r7 = r4 ^ r5
                    r4 = r4 & r5
                    r4 = r4 | r7
                    int r4 = ~r4
                    int r5 = ~r3
                    r7 = r5 ^ r2
                    r8 = r5 & r2
                    r7 = r7 | r8
                    r8 = -1198390209(0xffffffffb892043f, float:-6.9626134E-5)
                    r9 = r7 ^ r8
                    r7 = r7 & r8
                    r7 = r7 | r9
                    int r7 = ~r7
                    r8 = r4 ^ r7
                    r4 = r4 & r7
                    r4 = r4 | r8
                    int r4 = r4 * 220
                    int r4 = -r4
                    int r4 = -r4
                    r7 = r6 & r4
                    r4 = r4 | r6
                    int r7 = r7 + r4
                    r4 = -1198390209(0xffffffffb892043f, float:-6.9626134E-5)
                    r6 = r5 ^ r4
                    r5 = r5 & r4
                    r4 = r6 | r5
                    int r4 = ~r4
                    r4 = r4 | r2
                    int r4 = r4 * -440
                    int r4 = -r4
                    int r4 = -r4
                    r5 = r7 | r4
                    r6 = 1
                    int r5 = r5 << r6
                    r4 = r4 ^ r7
                    int r5 = r5 - r4
                    r4 = -1198390209(0xffffffffb892043f, float:-6.9626134E-5)
                    r6 = r2 ^ r4
                    r2 = r2 & r4
                    r2 = r2 | r6
                    r4 = r2 ^ r3
                    r2 = r2 & r3
                    r2 = r2 | r4
                    int r2 = r2 * 220
                    int r2 = r2 + r5
                    int r3 = r2 << 13
                    r4 = r2 & r3
                    int r4 = ~r4
                    r2 = r2 | r3
                    r2 = r2 & r4
                    int r3 = r2 >>> 17
                    r4 = r2 & r3
                    int r4 = ~r4
                    r2 = r2 | r3
                    r2 = r2 & r4
                    r3 = 5
                    int r3 = r2 << 5
                    r4 = r2 & r3
                    int r4 = ~r4
                    r2 = r2 | r3
                    r2 = r2 & r4
                    r3 = 1
                    r3 = r1[r3]
                    int[] r3 = (int[]) r3
                    r4 = 0
                    r3[r4] = r2
                    return r1
                L_0x1ead:
                    r3 = 407574885(0x184b1965, float:2.6249956E-24)
                    r4 = -426820821(0xffffffffe68f3b2b, float:-3.3819493E23)
                    r5 = -1320629217(0xffffffffb148cc1f, float:-2.921986E-9)
                    r6 = 2098236879(0x7d108dcf, float:1.2009071E37)
                    int[] r3 = new int[]{r5, r6, r3, r4}
                    int r4 = android.view.ViewConfiguration.getScrollBarSize()
                    r5 = 8
                    int r4 = r4 >> r5
                    int r4 = -r4
                    r5 = 7
                    r6 = r4 & 7
                    r4 = r4 | r5
                    int r6 = r6 + r4
                    r4 = 1
                    java.lang.Object[] r5 = new java.lang.Object[r4]
                    l(r3, r6, r5)
                    r3 = 0
                    r5 = r5[r3]
                    r6 = r5
                    java.lang.String r6 = (java.lang.String) r6
                    int r3 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
                    r5 = 24
                    int r3 = r3 >> r5
                    r5 = -699346238(0xffffffffd650d2c2, float:-5.7400904E13)
                    r7 = r3 ^ r5
                    r3 = r3 & r5
                    int r3 = r3 << r4
                    int r8 = r7 + r3
                    int r3 = android.view.ViewConfiguration.getEdgeSlop()
                    r5 = 16
                    int r3 = r3 >> r5
                    char r10 = (char) r3
                    java.lang.Object[] r3 = new java.lang.Object[r4]
                    java.lang.String r9 = "잇䆙㴂혿"
                    java.lang.String r11 = "슴僒ᇖ啣"
                    java.lang.String r12 = "깸丂⦱畸鱈枼祁ﶗ鄲ࡸ䬿"
                    r13 = r3
                    m(r8, r9, r10, r11, r12, r13)
                    r4 = 0
                    r3 = r3[r4]
                    r7 = r3
                    java.lang.String r7 = (java.lang.String) r7
                    r3 = 48
                    char r4 = android.text.AndroidCharacter.getMirror(r3)
                    int r8 = r4 + -48
                    r3 = 0
                    int r9 = android.widget.ExpandableListView.getPackedPositionGroup(r3)
                    char r10 = (char) r9
                    r3 = 1
                    java.lang.Object[] r4 = new java.lang.Object[r3]
                    java.lang.String r9 = "잇䆙㴂혿"
                    java.lang.String r11 = "ꡘꁝᔹ䑒"
                    java.lang.String r12 = "桵柵繿ॅ嶴㻔ᾕ쁬㞨㯭腌"
                    r13 = r4
                    m(r8, r9, r10, r11, r12, r13)
                    r3 = 0
                    r4 = r4[r3]
                    r8 = r4
                    java.lang.String r8 = (java.lang.String) r8
                    r4 = 6
                    int[] r9 = new int[r4]
                    r9 = {-1320629217, 2098236879, -595879413, 2115900702, -1289143853, -1918217237} // fill-array
                    int r10 = android.view.MotionEvent.axisFromString(r36)
                    r14 = 11
                    int r10 = 11 - r10
                    r11 = 1
                    java.lang.Object[] r12 = new java.lang.Object[r11]
                    l(r9, r10, r12)
                    r9 = r12[r3]
                    java.lang.String r9 = (java.lang.String) r9
                    int[] r3 = new int[r4]
                    r22 = r43
                    r3 = {-676910252, 664680294, 94590565, 843530566, 897085308, -1278845696} // fill-array
                    r12 = r36
                    r4 = 48
                    int r10 = android.text.TextUtils.indexOf(r12, r4)
                    int r4 = -r10
                    int r10 = com.facetec.sdk.FaceTecIDScanCustomization.c()
                    int r11 = r4 * -500
                    r5 = r11 | -5000(0xffffffffffffec78, float:NaN)
                    r32 = 1
                    int r5 = r5 << 1
                    r11 = r11 ^ -5000(0xffffffffffffec78, float:NaN)
                    int r5 = r5 - r11
                    r11 = -11
                    r36 = r11 ^ r4
                    r11 = r11 & r4
                    r11 = r36 | r11
                    int r11 = ~r11
                    int r13 = ~r4
                    r16 = 10
                    r37 = r13 ^ 10
                    r38 = r13 & 10
                    r37 = r37 | r38
                    r38 = r37 ^ r10
                    r37 = r37 & r10
                    r14 = r38 | r37
                    int r14 = ~r14
                    r37 = r11 ^ r14
                    r11 = r11 & r14
                    r11 = r37 | r11
                    int r11 = r11 * 501
                    int r11 = ~r11
                    int r5 = r5 - r11
                    r11 = 1
                    int r5 = r5 - r11
                    int r4 = ~r4
                    r11 = r4 ^ -11
                    r4 = r4 & -11
                    r4 = r4 | r11
                    int r4 = ~r4
                    int r4 = r4 * 1002
                    int r4 = r4 + r5
                    int r5 = ~r10
                    r10 = r13 ^ r5
                    r5 = r5 & r13
                    r5 = r5 | r10
                    r10 = 10
                    r11 = r5 ^ 10
                    r5 = r5 & r10
                    r5 = r5 | r11
                    int r5 = ~r5
                    int r5 = r5 * 501
                    r10 = r4 & r5
                    r4 = r4 | r5
                    int r10 = r10 + r4
                    r4 = 1
                    java.lang.Object[] r5 = new java.lang.Object[r4]
                    l(r3, r10, r5)
                    r3 = 0
                    r4 = r5[r3]
                    r10 = r4
                    java.lang.String r10 = (java.lang.String) r10
                    r4 = -582394149(0xffffffffdd495edb, float:-9.0689224E17)
                    r5 = 1994363461(0x76df9245, float:2.267283E33)
                    r11 = -49009414(0xfffffffffd142cfa, float:-1.2309955E37)
                    r13 = -1423189450(0xffffffffab2bda36, float:-6.105423E-13)
                    int[] r4 = new int[]{r11, r13, r4, r5}
                    int r5 = android.view.View.MeasureSpec.getSize(r3)
                    int r5 = -r5
                    int r5 = -r5
                    int r5 = ~r5
                    r11 = 4
                    int r5 = 4 - r5
                    r11 = 1
                    java.lang.Object[] r13 = new java.lang.Object[r11]
                    l(r4, r5, r13)
                    r4 = r13[r3]
                    java.lang.String r4 = (java.lang.String) r4
                    int r50 = android.view.View.MeasureSpec.getSize(r3)
                    r5 = 16837644(0x100ec0c, float:2.3679242E-38)
                    int r13 = android.graphics.Color.rgb(r3, r3, r3)
                    int r13 = r13 + r5
                    char r3 = (char) r13
                    java.lang.Object[] r5 = new java.lang.Object[r11]
                    java.lang.String r51 = "잇䆙㴂혿"
                    java.lang.String r53 = "팵켽౞"
                    java.lang.String r54 = "䓘ᤴ粓㫐"
                    r52 = r3
                    r55 = r5
                    m(r50, r51, r52, r53, r54, r55)
                    r3 = 0
                    r5 = r5[r3]
                    r3 = r5
                    java.lang.String r3 = (java.lang.String) r3
                    r11 = r4
                    r4 = r12
                    r12 = r3
                    java.lang.String[] r3 = new java.lang.String[]{r6, r7, r8, r9, r10, r11, r12}
                    int r5 = f11099g
                    int r5 = r5 + 65
                    int r5 = r5 % 128
                    f11100i = r5
                    r5 = 0
                L_0x1ffa:
                    r6 = 7
                    if (r5 >= r6) goto L_0x2111
                    r6 = r3[r5]
                    r7 = 1
                    java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x0056 }
                    r7 = 0
                    r8[r7] = r6     // Catch:{ all -> 0x0056 }
                    r6 = -1797641616(0xffffffff94da2a70, float:-2.2029113E-26)
                    java.lang.Object r6 = com.facetec.sdk.jf.c((int) r6)     // Catch:{ all -> 0x0056 }
                    if (r6 != 0) goto L_0x2056
                    int r6 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x0056 }
                    r9 = 8
                    int r6 = r6 >> r9
                    r9 = 24
                    int r50 = 24 - r6
                    float r6 = android.util.TypedValue.complexToFloat(r7)     // Catch:{ all -> 0x0056 }
                    r9 = 65173(0xfe95, float:9.1327E-41)
                    r10 = 0
                    int r6 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
                    int r9 = r9 - r6
                    char r6 = (char) r9     // Catch:{ all -> 0x0056 }
                    float r9 = android.util.TypedValue.complexToFloat(r7)     // Catch:{ all -> 0x0056 }
                    int r7 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
                    int r7 = r7 + 713
                    byte[] r9 = $$a     // Catch:{ all -> 0x0056 }
                    int r9 = r9.length     // Catch:{ all -> 0x0056 }
                    byte r9 = (byte) r9     // Catch:{ all -> 0x0056 }
                    r10 = 4
                    int r11 = r9 + -4
                    byte r10 = (byte) r11     // Catch:{ all -> 0x0056 }
                    byte r11 = (byte) r10     // Catch:{ all -> 0x0056 }
                    r12 = 1
                    java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ all -> 0x0056 }
                    k(r9, r10, r11, r13)     // Catch:{ all -> 0x0056 }
                    r9 = 0
                    r10 = r13[r9]     // Catch:{ all -> 0x0056 }
                    r55 = r10
                    java.lang.String r55 = (java.lang.String) r55     // Catch:{ all -> 0x0056 }
                    java.lang.Class[] r10 = new java.lang.Class[r12]     // Catch:{ all -> 0x0056 }
                    r10[r9] = r19     // Catch:{ all -> 0x0056 }
                    r53 = 1145138782(0x44416e5e, float:773.7245)
                    r54 = 0
                    r51 = r6
                    r52 = r7
                    r56 = r10
                    java.lang.Object r6 = com.facetec.sdk.jf.c(r50, r51, r52, r53, r54, r55, r56)     // Catch:{ all -> 0x0056 }
                L_0x2056:
                    java.lang.reflect.Method r6 = (java.lang.reflect.Method) r6     // Catch:{ all -> 0x0056 }
                    r7 = 0
                    java.lang.Object r6 = r6.invoke(r7, r8)     // Catch:{ all -> 0x0056 }
                    java.lang.Long r6 = (java.lang.Long) r6     // Catch:{ all -> 0x0056 }
                    long r6 = r6.longValue()     // Catch:{ all -> 0x0056 }
                    r8 = 276111941(0x10752245, float:4.834413E-29)
                    long r8 = (long) r8
                    int r10 = java.lang.Thread.activeCount()
                    r11 = -464(0xfffffffffffffe30, float:NaN)
                    long r11 = (long) r11
                    long r11 = r11 * r8
                    r13 = -929(0xfffffffffffffc5f, float:NaN)
                    long r13 = (long) r13
                    long r13 = r13 * r6
                    long r13 = r13 + r11
                    r11 = -465(0xfffffffffffffe2f, float:NaN)
                    long r11 = (long) r11
                    long r8 = r8 ^ r1
                    r38 = r3
                    r37 = r4
                    long r3 = (long) r10
                    long r44 = r6 | r3
                    long r46 = r44 ^ r1
                    long r46 = r8 | r46
                    long r11 = r11 * r46
                    long r11 = r11 + r13
                    r10 = 930(0x3a2, float:1.303E-42)
                    long r13 = (long) r10
                    long r3 = r3 | r8
                    long r3 = r3 ^ r1
                    long r3 = r3 | r6
                    long r13 = r13 * r3
                    long r13 = r13 + r11
                    r3 = 465(0x1d1, float:6.52E-43)
                    long r3 = (long) r3
                    long r6 = r44 | r8
                    long r3 = r3 * r6
                    long r3 = r3 + r13
                    r6 = 143606028(0x88f410c, float:8.621792E-34)
                    long r6 = (long) r6
                    long r3 = r3 + r6
                    r6 = 32
                    long r7 = r3 >> r6
                    int r6 = (int) r7
                    int r7 = android.os.Process.myTid()
                    r8 = -360763058(0xffffffffea7f314e, float:-7.712723E25)
                    r8 = r8 | r7
                    int r8 = ~r8
                    r9 = 34481(0x86b1, float:4.8318E-41)
                    r8 = r8 | r9
                    int r9 = r8 * 992
                    r10 = 1537498186(0x5ba45c4a, float:9.2526738E16)
                    int r9 = r9 + r10
                    int r10 = ~r7
                    r11 = 1437191929(0x55a9cef9, float:2.33383007E13)
                    r10 = r10 | r11
                    int r10 = ~r10
                    r8 = r8 | r10
                    int r8 = r8 * -496
                    int r8 = r8 + r9
                    r9 = 1076463353(0x402986f9, float:2.648863)
                    r7 = r7 | r9
                    int r7 = r7 * 496
                    int r7 = r7 + r8
                    r6 = r6 & r7
                    int r4 = (int) r3
                    int r3 = android.os.Process.myTid()
                    r7 = -21235970(0xfffffffffebbf6fe, float:-1.2492405E38)
                    r7 = r7 | r3
                    int r7 = r7 * -381
                    r8 = 364990016(0x15c14e40, float:7.8075536E-26)
                    int r7 = r7 + r8
                    int r3 = ~r3
                    r8 = 1989243118(0x769170ee, float:1.4749483E33)
                    r3 = r3 | r8
                    int r3 = ~r3
                    r8 = -1163217290(0xffffffffbaaab676, float:-0.0013024348)
                    r3 = r3 | r8
                    r8 = 381(0x17d, float:5.34E-43)
                    r9 = -499030403(0xffffffffe241667d, float:-8.919017E20)
                    int r3 = android.support.v4.media.session.h.k(r3, r8, r7, r9)
                    r3 = r3 & r4
                    r4 = r6 ^ r3
                    r3 = r3 & r6
                    r3 = r3 | r4
                    if (r3 == 0) goto L_0x20f4
                    r3 = 10
                    goto L_0x20f6
                L_0x20f4:
                    r3 = 15
                L_0x20f6:
                    r4 = 15
                    if (r3 == r4) goto L_0x2102
                    r3 = r5 | 90
                    r4 = 1
                    int r3 = r3 << r4
                    r5 = r5 ^ 90
                    int r3 = r3 - r5
                    goto L_0x2114
                L_0x2102:
                    r4 = 1
                    r3 = r5 | -85
                    int r3 = r3 << r4
                    r4 = r5 ^ -85
                    int r3 = r3 - r4
                    int r5 = r3 + 86
                    r4 = r37
                    r3 = r38
                    goto L_0x1ffa
                L_0x2111:
                    r37 = r4
                    r3 = 0
                L_0x2114:
                    if (r3 == 0) goto L_0x2119
                    r4 = 22
                    goto L_0x211b
                L_0x2119:
                    r4 = 63
                L_0x211b:
                    r5 = 63
                    if (r4 == r5) goto L_0x21e4
                    r4 = 4
                    java.lang.Object[] r1 = new java.lang.Object[r4]
                    r2 = 1
                    int[] r4 = new int[r2]
                    r1[r2] = r4
                    int[] r4 = new int[r2]
                    r5 = 2
                    r1[r5] = r4
                    int[] r5 = new int[r2]
                    r2 = 3
                    r1[r2] = r5
                    int[] r5 = (int[]) r5
                    r2 = 0
                    r5[r2] = r2
                    int[] r4 = (int[]) r4
                    r4[r2] = r3
                    r3 = 0
                    r1[r2] = r3
                    int r2 = android.os.Process.myTid()
                    int r3 = ~r2
                    r4 = 304057677(0x121f8d4d, float:5.034572E-28)
                    r5 = r4 | r3
                    int r5 = ~r5
                    r6 = 557893061(0x2140c5c5, float:6.5313876E-19)
                    r7 = r2 | r6
                    int r7 = ~r7
                    r5 = r5 | r7
                    int r5 = r5 * 959
                    r7 = -2064093085(0xffffffff84f87063, float:-5.840773E-36)
                    int r5 = r5 + r7
                    r2 = r2 | r4
                    int r2 = ~r2
                    r3 = r3 | r6
                    int r3 = ~r3
                    r2 = r2 | r3
                    int r2 = r2 * 959
                    int r2 = r2 + r5
                    r3 = 16
                    r4 = r2 & 16
                    r2 = r2 | r3
                    int r4 = r4 + r2
                    int r2 = com.facetec.sdk.ae.a.a()
                    int r3 = r4 * -830
                    r5 = -628241216(0xffffffffda8dccc0, float:-1.99565484E16)
                    r6 = r3 & r5
                    r3 = r3 | r5
                    int r6 = r6 + r3
                    int r3 = ~r2
                    r5 = 1198390208(0x476dfbc0, float:60923.75)
                    r7 = r5 ^ r3
                    r3 = r3 & r5
                    r3 = r3 | r7
                    int r3 = ~r3
                    r5 = -1198390209(0xffffffffb892043f, float:-6.9626134E-5)
                    r7 = r4 | r5
                    r5 = r7 ^ r2
                    r7 = r7 & r2
                    r5 = r5 | r7
                    int r5 = ~r5
                    r7 = r3 ^ r5
                    r3 = r3 & r5
                    r3 = r3 | r7
                    int r3 = r3 * -831
                    int r3 = -r3
                    int r3 = -r3
                    r5 = r6 ^ r3
                    r3 = r3 & r6
                    r6 = 1
                    int r3 = r3 << r6
                    int r5 = r5 + r3
                    r3 = 1198390208(0x476dfbc0, float:60923.75)
                    r6 = r3 ^ r4
                    r3 = r3 & r4
                    r3 = r3 | r6
                    r6 = r3 ^ r2
                    r3 = r3 & r2
                    r3 = r3 | r6
                    int r3 = ~r3
                    int r3 = r3 * -1662
                    int r3 = ~r3
                    int r5 = r5 - r3
                    r3 = 1
                    int r5 = r5 - r3
                    int r3 = ~r4
                    int r6 = ~r2
                    r7 = r3 ^ r6
                    r3 = r3 & r6
                    r3 = r3 | r7
                    int r3 = ~r3
                    r6 = r4 ^ r2
                    r4 = r4 & r2
                    r4 = r4 | r6
                    int r4 = ~r4
                    r6 = r3 ^ r4
                    r3 = r3 & r4
                    r3 = r3 | r6
                    r4 = -1198390209(0xffffffffb892043f, float:-6.9626134E-5)
                    r6 = r2 ^ r4
                    r2 = r2 & r4
                    r2 = r2 | r6
                    int r2 = ~r2
                    r4 = r3 ^ r2
                    r2 = r2 & r3
                    r2 = r2 | r4
                    int r2 = r2 * 831
                    int r2 = -r2
                    int r2 = -r2
                    r3 = r5 ^ r2
                    r2 = r2 & r5
                    r4 = 1
                    int r2 = r2 << r4
                    int r3 = r3 + r2
                    int r2 = r3 << 13
                    r2 = r2 ^ r3
                    int r3 = r2 >>> 17
                    int r4 = ~r3
                    r4 = r4 & r2
                    int r2 = ~r2
                    r2 = r2 & r3
                    r2 = r2 | r4
                    r3 = 5
                    int r3 = r2 << 5
                    r4 = r2 & r3
                    int r4 = ~r4
                    r2 = r2 | r3
                    r2 = r2 & r4
                    r3 = 1
                    r3 = r1[r3]
                    int[] r3 = (int[]) r3
                    r4 = 0
                    r3[r4] = r2
                    return r1
                L_0x21e4:
                    r4 = 0
                    int r3 = android.view.View.combineMeasuredStates(r4, r4)     // Catch:{ Exception -> 0x2466 }
                    r4 = -2085438908(0xffffffff83b2ba44, float:-1.0504664E-36)
                    int r6 = r4 - r3
                    java.lang.String r7 = "잇䆙㴂혿"
                    float r3 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ Exception -> 0x2466 }
                    r4 = 40039(0x9c67, float:5.6107E-41)
                    r8 = 0
                    int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
                    int r3 = -r3
                    r8 = r3 | r4
                    r9 = 1
                    int r8 = r8 << r9
                    r3 = r3 ^ r4
                    int r8 = r8 - r3
                    char r8 = (char) r8     // Catch:{ Exception -> 0x2466 }
                    java.lang.String r3 = "䐡늺暃抜"
                    java.lang.String r10 = "抗旉?饂鹟⛬䑿檛籢쯦Η鄟"
                    java.lang.Object[] r4 = new java.lang.Object[r9]     // Catch:{ Exception -> 0x2466 }
                    r9 = r3
                    r11 = r4
                    m(r6, r7, r8, r9, r10, r11)     // Catch:{ Exception -> 0x2466 }
                    r3 = 0
                    r4 = r4[r3]     // Catch:{ Exception -> 0x2466 }
                    java.lang.String r4 = (java.lang.String) r4     // Catch:{ Exception -> 0x2466 }
                    r6 = 1
                    java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ all -> 0x2469 }
                    r7[r3] = r4     // Catch:{ all -> 0x2469 }
                    r4 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                    java.lang.Object r6 = com.facetec.sdk.jf.c((int) r4)     // Catch:{ all -> 0x2469 }
                    if (r6 != 0) goto L_0x2264
                    float r4 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x225c }
                    r6 = 0
                    int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                    r6 = 24
                    int r8 = r4 + 24
                    int r4 = android.view.View.getDefaultSize(r3, r3)     // Catch:{ all -> 0x225c }
                    r3 = 52382(0xcc9e, float:7.3403E-41)
                    int r4 = r4 + r3
                    char r9 = (char) r4     // Catch:{ all -> 0x225c }
                    int r3 = android.text.TextUtils.getTrimmedLength(r37)     // Catch:{ all -> 0x225c }
                    int r10 = r3 + 1923
                    byte[] r3 = $$a     // Catch:{ all -> 0x225c }
                    int r3 = r3.length     // Catch:{ all -> 0x225c }
                    byte r3 = (byte) r3     // Catch:{ all -> 0x225c }
                    r4 = 4
                    int r6 = r3 + -4
                    byte r4 = (byte) r6     // Catch:{ all -> 0x225c }
                    byte r6 = (byte) r4     // Catch:{ all -> 0x225c }
                    r11 = 1
                    java.lang.Object[] r12 = new java.lang.Object[r11]     // Catch:{ all -> 0x225c }
                    k(r3, r4, r6, r12)     // Catch:{ all -> 0x225c }
                    r3 = 0
                    r4 = r12[r3]     // Catch:{ all -> 0x225c }
                    r13 = r4
                    java.lang.String r13 = (java.lang.String) r13     // Catch:{ all -> 0x225c }
                    java.lang.Class[] r14 = new java.lang.Class[r11]     // Catch:{ all -> 0x2262 }
                    r14[r3] = r19     // Catch:{ all -> 0x2262 }
                    r11 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                    r12 = 0
                    java.lang.Object r6 = com.facetec.sdk.jf.c(r8, r9, r10, r11, r12, r13, r14)     // Catch:{ all -> 0x225c }
                    goto L_0x2264
                L_0x225c:
                    r0 = move-exception
                L_0x225d:
                    r3 = r0
                    r4 = r37
                    goto L_0x246d
                L_0x2262:
                    r0 = move-exception
                    goto L_0x225d
                L_0x2264:
                    java.lang.reflect.Method r6 = (java.lang.reflect.Method) r6     // Catch:{ all -> 0x2469 }
                    r3 = 0
                    java.lang.Object r4 = r6.invoke(r3, r7)     // Catch:{ all -> 0x2469 }
                    java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x2469 }
                    if (r4 == 0) goto L_0x2307
                    int r3 = f11099g
                    r6 = r3 ^ 23
                    r3 = r3 & 23
                    r7 = 1
                    int r3 = r3 << r7
                    int r6 = r6 + r3
                    int r6 = r6 % 128
                    f11100i = r6
                    r3 = 0
                    int r6 = android.graphics.Color.argb(r3, r3, r3, r3)     // Catch:{ Exception -> 0x22fd }
                    int r3 = -r6
                    int r6 = com.facetec.sdk.fd.a.a()     // Catch:{ Exception -> 0x22fd }
                    int r7 = r3 * -665
                    r8 = -1911838884(0xffffffff8e0ba75c, float:-1.7213653E-30)
                    int r7 = r7 - r8
                    int r3 = ~r3     // Catch:{ Exception -> 0x22fd }
                    int r8 = r3 * -333
                    r9 = r7 ^ r8
                    r7 = r7 & r8
                    r8 = 1
                    int r7 = r7 << r8
                    int r9 = r9 + r7
                    int r7 = ~r6     // Catch:{ Exception -> 0x22fd }
                    r8 = r3 ^ r7
                    r10 = r3 & r7
                    r8 = r8 | r10
                    int r8 = ~r8     // Catch:{ Exception -> 0x22fd }
                    r10 = -1537377954(0xffffffffa45d795e, float:-4.8024538E-17)
                    r11 = r6 ^ r10
                    r12 = r6 & r10
                    r11 = r11 | r12
                    int r11 = ~r11     // Catch:{ Exception -> 0x22fd }
                    r12 = r8 ^ r11
                    r8 = r8 & r11
                    r8 = r8 | r12
                    int r8 = r8 * 333
                    int r8 = -r8
                    int r8 = -r8
                    r11 = r9 ^ r8
                    r8 = r8 & r9
                    r9 = 1
                    int r8 = r8 << r9
                    int r11 = r11 + r8
                    r3 = r3 | r6
                    int r3 = ~r3     // Catch:{ Exception -> 0x22fd }
                    r6 = r7 | r10
                    int r6 = ~r6     // Catch:{ Exception -> 0x22fd }
                    r7 = r3 ^ r6
                    r3 = r3 & r6
                    r3 = r3 | r7
                    int r3 = r3 * 333
                    int r50 = r3 + r11
                    java.lang.String r51 = "잇䆙㴂혿"
                    r3 = 0
                    int r6 = android.graphics.Color.rgb(r3, r3, r3)     // Catch:{ Exception -> 0x22fd }
                    int r3 = -r6
                    int r3 = -r3
                    int r3 = ~r3     // Catch:{ Exception -> 0x22fd }
                    r6 = 16777215(0xffffff, float:2.3509886E-38)
                    int r6 = r6 - r3
                    char r3 = (char) r6     // Catch:{ Exception -> 0x22fd }
                    java.lang.String r53 = "常嵹ޤẫ"
                    java.lang.String r54 = "릞뮦猷縓㽛ཷ迻ґ푪첮徨"
                    r6 = 1
                    java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ Exception -> 0x22fd }
                    r52 = r3
                    r55 = r7
                    m(r50, r51, r52, r53, r54, r55)     // Catch:{ Exception -> 0x22fd }
                    r3 = 0
                    r6 = r7[r3]     // Catch:{ Exception -> 0x22fd }
                    java.lang.String r6 = (java.lang.String) r6     // Catch:{ Exception -> 0x22fd }
                    java.lang.String[] r3 = new java.lang.String[]{r6}     // Catch:{ Exception -> 0x22fd }
                    r6 = 0
                L_0x22e7:
                    if (r6 > 0) goto L_0x22ff
                    r7 = r3[r6]     // Catch:{ Exception -> 0x22fd }
                    boolean r7 = r4.contains(r7)     // Catch:{ Exception -> 0x22fd }
                    if (r7 == 0) goto L_0x22f3
                    r3 = 1
                    goto L_0x2300
                L_0x22f3:
                    r7 = r6 | -51
                    r8 = 1
                    int r7 = r7 << r8
                    r6 = r6 ^ -51
                    int r7 = r7 - r6
                    int r6 = r7 + 52
                    goto L_0x22e7
                L_0x22fd:
                    goto L_0x2302
                L_0x22ff:
                    r3 = 0
                L_0x2300:
                    if (r3 != 0) goto L_0x2307
                L_0x2302:
                    r4 = r37
                L_0x2304:
                    r3 = 0
                    goto L_0x2475
                L_0x2307:
                    int r3 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ Exception -> 0x2466 }
                    r4 = 16
                    int r6 = r3 >> 16
                    java.lang.String r7 = "잇䆙㴂혿"
                    r4 = r37
                    r3 = 48
                    r8 = 0
                    int r9 = android.text.TextUtils.lastIndexOf(r4, r3, r8, r8)     // Catch:{ Exception -> 0x245b }
                    int r3 = 28416 - r9
                    char r8 = (char) r3     // Catch:{ Exception -> 0x245b }
                    java.lang.String r9 = "ᠼē"
                    java.lang.String r10 = "楱｡䆴햛魘禀﵄騻巄숙뒉霦섐봋ꋯ"
                    r3 = 1
                    java.lang.Object[] r12 = new java.lang.Object[r3]     // Catch:{ Exception -> 0x245b }
                    r11 = r12
                    m(r6, r7, r8, r9, r10, r11)     // Catch:{ Exception -> 0x245b }
                    r3 = 0
                    r6 = r12[r3]     // Catch:{ Exception -> 0x245b }
                    java.lang.String r6 = (java.lang.String) r6     // Catch:{ Exception -> 0x245b }
                    r7 = 1
                    java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x2383 }
                    r8[r3] = r6     // Catch:{ all -> 0x2383 }
                    r6 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                    java.lang.Object r7 = com.facetec.sdk.jf.c((int) r6)     // Catch:{ all -> 0x2383 }
                    if (r7 != 0) goto L_0x2387
                    int r6 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x2383 }
                    r7 = 8
                    int r6 = r6 >> r7
                    r7 = 24
                    int r50 = 24 - r6
                    r6 = 0
                    float r7 = android.util.TypedValue.complexToFraction(r3, r6, r6)     // Catch:{ all -> 0x2383 }
                    int r7 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
                    r6 = 52382(0xcc9e, float:7.3403E-41)
                    int r7 = r6 - r7
                    char r6 = (char) r7     // Catch:{ all -> 0x2383 }
                    int r7 = android.graphics.Color.red(r3)     // Catch:{ all -> 0x2383 }
                    int r3 = r7 + 1923
                    byte[] r7 = $$a     // Catch:{ all -> 0x2383 }
                    int r7 = r7.length     // Catch:{ all -> 0x2383 }
                    byte r7 = (byte) r7     // Catch:{ all -> 0x2383 }
                    r9 = 4
                    int r10 = r7 + -4
                    byte r9 = (byte) r10     // Catch:{ all -> 0x2383 }
                    byte r10 = (byte) r9     // Catch:{ all -> 0x2383 }
                    r11 = 1
                    java.lang.Object[] r12 = new java.lang.Object[r11]     // Catch:{ all -> 0x2383 }
                    k(r7, r9, r10, r12)     // Catch:{ all -> 0x2383 }
                    r7 = 0
                    r9 = r12[r7]     // Catch:{ all -> 0x2383 }
                    r55 = r9
                    java.lang.String r55 = (java.lang.String) r55     // Catch:{ all -> 0x2383 }
                    java.lang.Class[] r9 = new java.lang.Class[r11]     // Catch:{ all -> 0x2383 }
                    r9[r7] = r19     // Catch:{ all -> 0x2383 }
                    r53 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                    r54 = 0
                    r51 = r6
                    r52 = r3
                    r56 = r9
                    java.lang.Object r7 = com.facetec.sdk.jf.c(r50, r51, r52, r53, r54, r55, r56)     // Catch:{ all -> 0x2383 }
                    goto L_0x2387
                L_0x2383:
                    r0 = move-exception
                    r3 = r0
                    goto L_0x245e
                L_0x2387:
                    java.lang.reflect.Method r7 = (java.lang.reflect.Method) r7     // Catch:{ all -> 0x2383 }
                    r3 = 0
                    java.lang.Object r6 = r7.invoke(r3, r8)     // Catch:{ all -> 0x2383 }
                    if (r6 == 0) goto L_0x2304
                    r3 = 818388608(0x30c79e80, float:1.4524204E-9)
                    r7 = -831076578(0xffffffffce76c71e, float:-1.03506112E9)
                    r8 = 1649483311(0x62511e2f, float:9.643861E20)
                    r9 = -945332033(0xffffffffc7a760bf, float:-85697.49)
                    int[] r3 = new int[]{r7, r8, r9, r3}     // Catch:{ Exception -> 0x245b }
                    long r7 = android.os.Process.getElapsedCpuTime()     // Catch:{ Exception -> 0x245b }
                    r9 = 0
                    int r11 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
                    r7 = 8
                    int r13 = 8 - r11
                    r7 = 1
                    java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ Exception -> 0x245b }
                    l(r3, r13, r8)     // Catch:{ Exception -> 0x245b }
                    r3 = 0
                    r7 = r8[r3]     // Catch:{ Exception -> 0x245b }
                    java.lang.String r7 = (java.lang.String) r7     // Catch:{ Exception -> 0x245b }
                    boolean r3 = r6.equals(r7)     // Catch:{ Exception -> 0x245b }
                    if (r3 != 0) goto L_0x23bf
                    goto L_0x2304
                L_0x23bf:
                    r3 = 12
                    int[] r3 = new int[r3]     // Catch:{ Exception -> 0x245b }
                    r3 = {-1549777647, -1832615495, -1375716303, -1147898602, 508495595, -704585604, -696043353, 662236171, -1076128032, -73361997, -1275728545, 1990588268} // fill-array     // Catch:{ Exception -> 0x245b }
                    r6 = 0
                    int r7 = android.view.View.MeasureSpec.getMode(r6)     // Catch:{ Exception -> 0x245b }
                    int r7 = -r7
                    r8 = r7 & 23
                    r7 = r7 | 23
                    int r8 = r8 + r7
                    r7 = 1
                    java.lang.Object[] r9 = new java.lang.Object[r7]     // Catch:{ Exception -> 0x245b }
                    l(r3, r8, r9)     // Catch:{ Exception -> 0x245b }
                    r3 = r9[r6]     // Catch:{ Exception -> 0x245b }
                    java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x245b }
                    java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x242c }
                    r8[r6] = r3     // Catch:{ all -> 0x242c }
                    r3 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                    java.lang.Object r7 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x242c }
                    if (r7 != 0) goto L_0x242f
                    r3 = 48
                    int r7 = android.text.TextUtils.lastIndexOf(r4, r3, r6)     // Catch:{ all -> 0x242c }
                    int r50 = 23 - r7
                    float r3 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x242c }
                    r7 = 52381(0xcc9d, float:7.3401E-41)
                    r9 = 0
                    int r3 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
                    int r3 = r3 + r7
                    char r3 = (char) r3     // Catch:{ all -> 0x242c }
                    int r7 = android.view.View.combineMeasuredStates(r6, r6)     // Catch:{ all -> 0x242c }
                    int r6 = 1923 - r7
                    byte[] r7 = $$a     // Catch:{ all -> 0x242c }
                    int r7 = r7.length     // Catch:{ all -> 0x242c }
                    byte r7 = (byte) r7     // Catch:{ all -> 0x242c }
                    r9 = 4
                    int r10 = r7 + -4
                    byte r9 = (byte) r10     // Catch:{ all -> 0x242c }
                    byte r10 = (byte) r9     // Catch:{ all -> 0x242c }
                    r11 = 1
                    java.lang.Object[] r12 = new java.lang.Object[r11]     // Catch:{ all -> 0x242c }
                    k(r7, r9, r10, r12)     // Catch:{ all -> 0x242c }
                    r7 = 0
                    r9 = r12[r7]     // Catch:{ all -> 0x242c }
                    r55 = r9
                    java.lang.String r55 = (java.lang.String) r55     // Catch:{ all -> 0x242c }
                    java.lang.Class[] r9 = new java.lang.Class[r11]     // Catch:{ all -> 0x242c }
                    r9[r7] = r19     // Catch:{ all -> 0x242c }
                    r53 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                    r54 = 0
                    r51 = r3
                    r52 = r6
                    r56 = r9
                    java.lang.Object r7 = com.facetec.sdk.jf.c(r50, r51, r52, r53, r54, r55, r56)     // Catch:{ all -> 0x242c }
                    goto L_0x242f
                L_0x242c:
                    r0 = move-exception
                    r3 = r0
                    goto L_0x2453
                L_0x242f:
                    java.lang.reflect.Method r7 = (java.lang.reflect.Method) r7     // Catch:{ all -> 0x242c }
                    r3 = 0
                    java.lang.Object r6 = r7.invoke(r3, r8)     // Catch:{ all -> 0x242c }
                    java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x242c }
                    if (r6 == 0) goto L_0x2449
                    int r3 = java.lang.Integer.parseInt(r6)     // Catch:{ Exception -> 0x245b }
                    if (r3 == 0) goto L_0x2449
                    r6 = r3 | 170(0xaa, float:2.38E-43)
                    r7 = 1
                    int r6 = r6 << r7
                    r3 = r3 ^ 170(0xaa, float:2.38E-43)
                    int r3 = r6 - r3
                    goto L_0x2475
                L_0x2449:
                    int r3 = f11099g
                    int r3 = r3 + 91
                    int r3 = r3 % 128
                    f11100i = r3
                    goto L_0x2304
                L_0x2453:
                    java.lang.Throwable r6 = r3.getCause()     // Catch:{ Exception -> 0x245b }
                    if (r6 == 0) goto L_0x245a
                    throw r6     // Catch:{ Exception -> 0x245b }
                L_0x245a:
                    throw r3     // Catch:{ Exception -> 0x245b }
                L_0x245b:
                    goto L_0x2304
                L_0x245e:
                    java.lang.Throwable r6 = r3.getCause()     // Catch:{ Exception -> 0x245b }
                    if (r6 == 0) goto L_0x2465
                    throw r6     // Catch:{ Exception -> 0x245b }
                L_0x2465:
                    throw r3     // Catch:{ Exception -> 0x245b }
                L_0x2466:
                    r4 = r37
                    goto L_0x245b
                L_0x2469:
                    r0 = move-exception
                    r4 = r37
                    r3 = r0
                L_0x246d:
                    java.lang.Throwable r6 = r3.getCause()     // Catch:{ Exception -> 0x245b }
                    if (r6 == 0) goto L_0x2474
                    throw r6     // Catch:{ Exception -> 0x245b }
                L_0x2474:
                    throw r3     // Catch:{ Exception -> 0x245b }
                L_0x2475:
                    if (r3 == 0) goto L_0x24f9
                    int r1 = f11100i
                    int r1 = r1 + 33
                    int r1 = r1 % 128
                    f11099g = r1
                    r1 = 4
                    java.lang.Object[] r1 = new java.lang.Object[r1]
                    r2 = 1
                    int[] r4 = new int[r2]
                    r1[r2] = r4
                    int[] r4 = new int[r2]
                    r6 = 2
                    r1[r6] = r4
                    int[] r6 = new int[r2]
                    r2 = 3
                    r1[r2] = r6
                    int[] r6 = (int[]) r6
                    r2 = 0
                    r6[r2] = r2
                    int[] r4 = (int[]) r4
                    r4[r2] = r3
                    r3 = 0
                    r1[r2] = r3
                    long r2 = android.os.SystemClock.uptimeMillis()
                    int r3 = (int) r2
                    r2 = 1038754430(0x3dea227e, float:0.1143236)
                    r2 = r2 | r3
                    int r2 = ~r2
                    r4 = -1072360063(0xffffffffc0151581, float:-2.3294375)
                    r4 = r4 | r2
                    int r4 = r4 * -814
                    r6 = -818185550(0xffffffffcf3b7ab2, float:-3.14538035E9)
                    int r4 = r4 + r6
                    int r6 = ~r3
                    r7 = 784919046(0x2ec8ea06, float:9.136518E-11)
                    r6 = r6 | r7
                    int r6 = ~r6
                    r7 = 751313414(0x2cc82206, float:5.6881192E-12)
                    r6 = r6 | r7
                    r2 = r2 | r6
                    int r2 = r2 * 407
                    int r2 = r2 + r4
                    r4 = -1038754431(0xffffffffc215dd81, float:-37.466312)
                    r4 = r4 | r3
                    int r4 = ~r4
                    r4 = r4 | r7
                    r6 = -784919047(0xffffffffd13715f9, float:-4.9146728E10)
                    r3 = r3 | r6
                    int r3 = ~r3
                    r3 = r3 | r4
                    int r3 = r3 * 407
                    int r3 = r3 + r2
                    r2 = 16
                    r4 = r3 ^ 16
                    r2 = r2 & r3
                    r3 = 1
                    int r2 = r2 << r3
                    int r4 = r4 + r2
                    r2 = -1198390209(0xffffffffb892043f, float:-6.9626134E-5)
                    int r4 = r4 + r2
                    int r2 = r4 << 13
                    int r3 = ~r2
                    r3 = r3 & r4
                    int r4 = ~r4
                    r2 = r2 & r4
                    r2 = r2 | r3
                    int r3 = r2 >>> 17
                    int r4 = ~r3
                    r4 = r4 & r2
                    int r2 = ~r2
                    r2 = r2 & r3
                    r2 = r2 | r4
                    r3 = 5
                    int r3 = r2 << 5
                    int r4 = ~r3
                    r4 = r4 & r2
                    int r2 = ~r2
                    r2 = r2 & r3
                    r2 = r2 | r4
                    r3 = 1
                    r3 = r1[r3]
                    int[] r3 = (int[]) r3
                    r6 = 0
                    r3[r6] = r2
                    return r1
                L_0x24f9:
                    r6 = 0
                    int r3 = android.text.TextUtils.getOffsetBefore(r4, r6)
                    int r3 = -r3
                    int r3 = -r3
                    r6 = -2085438908(0xffffffff83b2ba44, float:-1.0504664E-36)
                    r7 = r3 & r6
                    r3 = r3 | r6
                    int r8 = r7 + r3
                    long r6 = android.os.Process.getElapsedCpuTime()
                    java.lang.String r9 = "잇䆙㴂혿"
                    r3 = 40037(0x9c65, float:5.6104E-41)
                    java.lang.String r11 = "䐡늺暃抜"
                    java.lang.String r12 = "抗旉?饂鹟⛬䑿檛籢쯦Η鄟"
                    r13 = 0
                    int r10 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1))
                    int r6 = -r10
                    int r6 = -r6
                    r7 = r6 | r3
                    r14 = 1
                    int r7 = r7 << r14
                    r3 = r3 ^ r6
                    int r7 = r7 - r3
                    char r10 = (char) r7
                    java.lang.Object[] r3 = new java.lang.Object[r14]
                    r13 = r3
                    m(r8, r9, r10, r11, r12, r13)
                    r6 = 0
                    r3 = r3[r6]
                    java.lang.String r3 = (java.lang.String) r3
                    java.lang.Object[] r7 = new java.lang.Object[r14]     // Catch:{ all -> 0x0056 }
                    r7[r6] = r3     // Catch:{ all -> 0x0056 }
                    r3 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                    java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x0056 }
                    if (r3 != 0) goto L_0x257d
                    int r3 = android.view.View.MeasureSpec.getSize(r6)     // Catch:{ all -> 0x0056 }
                    r8 = 24
                    int r50 = 24 - r3
                    int r3 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x0056 }
                    r5 = 16
                    int r3 = r3 >> r5
                    r8 = 52382(0xcc9e, float:7.3403E-41)
                    int r3 = r3 + r8
                    char r3 = (char) r3     // Catch:{ all -> 0x0056 }
                    int r8 = android.graphics.Color.alpha(r6)     // Catch:{ all -> 0x0056 }
                    int r6 = r8 + 1923
                    byte[] r8 = $$a     // Catch:{ all -> 0x0056 }
                    int r8 = r8.length     // Catch:{ all -> 0x0056 }
                    byte r8 = (byte) r8     // Catch:{ all -> 0x0056 }
                    r9 = 4
                    int r10 = r8 + -4
                    byte r9 = (byte) r10     // Catch:{ all -> 0x0056 }
                    byte r10 = (byte) r9     // Catch:{ all -> 0x0056 }
                    r11 = 1
                    java.lang.Object[] r12 = new java.lang.Object[r11]     // Catch:{ all -> 0x0056 }
                    k(r8, r9, r10, r12)     // Catch:{ all -> 0x0056 }
                    r8 = 0
                    r9 = r12[r8]     // Catch:{ all -> 0x0056 }
                    r55 = r9
                    java.lang.String r55 = (java.lang.String) r55     // Catch:{ all -> 0x0056 }
                    java.lang.Class[] r9 = new java.lang.Class[r11]     // Catch:{ all -> 0x0056 }
                    r9[r8] = r19     // Catch:{ all -> 0x0056 }
                    r53 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                    r54 = 0
                    r51 = r3
                    r52 = r6
                    r56 = r9
                    java.lang.Object r3 = com.facetec.sdk.jf.c(r50, r51, r52, r53, r54, r55, r56)     // Catch:{ all -> 0x0056 }
                L_0x257d:
                    java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x0056 }
                    r6 = 0
                    java.lang.Object r3 = r3.invoke(r6, r7)     // Catch:{ all -> 0x0056 }
                    if (r3 == 0) goto L_0x26cf
                    r6 = 0
                    int r7 = android.graphics.Color.alpha(r6)
                    int r6 = -r7
                    r7 = -1537377954(0xffffffffa45d795e, float:-4.8024538E-17)
                    r8 = r6 | r7
                    r9 = 1
                    int r8 = r8 << r9
                    r6 = r6 ^ r7
                    int r50 = r8 - r6
                    float r6 = android.media.AudioTrack.getMaxVolume()
                    java.lang.String r51 = "잇䆙㴂혿"
                    java.lang.String r53 = "常嵹ޤẫ"
                    java.lang.String r54 = "릞뮦猷縓㽛ཷ迻ґ푪첮徨"
                    r7 = 0
                    int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
                    r7 = -1
                    int r6 = r6 + r7
                    char r6 = (char) r6
                    java.lang.Object[] r7 = new java.lang.Object[r9]
                    r52 = r6
                    r55 = r7
                    m(r50, r51, r52, r53, r54, r55)
                    r6 = 0
                    r7 = r7[r6]
                    java.lang.String r7 = (java.lang.String) r7
                    java.lang.String[] r7 = new java.lang.String[]{r7}
                    r8 = 2
                    java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x0056 }
                    r8 = 1
                    r9[r8] = r7     // Catch:{ all -> 0x0056 }
                    r9[r6] = r3     // Catch:{ all -> 0x0056 }
                    r3 = 1111658202(0x42428eda, float:48.639503)
                    java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x0056 }
                    if (r3 != 0) goto L_0x260a
                    float r3 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x0056 }
                    r6 = 0
                    int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
                    int r50 = 25 - r3
                    float r3 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x0056 }
                    int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
                    char r3 = (char) r3     // Catch:{ all -> 0x0056 }
                    r6 = 48
                    r7 = 0
                    int r8 = android.text.TextUtils.lastIndexOf(r4, r6, r7)     // Catch:{ all -> 0x0056 }
                    int r6 = 830 - r8
                    byte r8 = (byte) r7     // Catch:{ all -> 0x0056 }
                    byte r10 = (byte) r8     // Catch:{ all -> 0x0056 }
                    byte r11 = (byte) r10     // Catch:{ all -> 0x0056 }
                    r12 = 1
                    java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ all -> 0x0056 }
                    k(r8, r10, r11, r13)     // Catch:{ all -> 0x0056 }
                    r8 = r13[r7]     // Catch:{ all -> 0x0056 }
                    r55 = r8
                    java.lang.String r55 = (java.lang.String) r55     // Catch:{ all -> 0x0056 }
                    r8 = 2
                    java.lang.Class[] r10 = new java.lang.Class[r8]     // Catch:{ all -> 0x0056 }
                    r10[r7] = r19     // Catch:{ all -> 0x0056 }
                    java.lang.Class<java.lang.String[]> r7 = java.lang.String[].class
                    r8 = 1
                    r10[r8] = r7     // Catch:{ all -> 0x0056 }
                    r53 = -1831220492(0xffffffff92d9caf4, float:-1.3744657E-27)
                    r54 = 0
                    r51 = r3
                    r52 = r6
                    r56 = r10
                    java.lang.Object r3 = com.facetec.sdk.jf.c(r50, r51, r52, r53, r54, r55, r56)     // Catch:{ all -> 0x0056 }
                L_0x260a:
                    java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x0056 }
                    r6 = 0
                    java.lang.Object r3 = r3.invoke(r6, r9)     // Catch:{ all -> 0x0056 }
                    java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x0056 }
                    long r6 = r3.longValue()     // Catch:{ all -> 0x0056 }
                    r3 = 404202315(0x1817a34b, float:1.9598734E-24)
                    long r8 = (long) r3
                    r3 = 1212452625(0x48448f11, float:201276.27)
                    int r3 = android.support.v4.media.session.h.i(r3)
                    r10 = 868(0x364, float:1.216E-42)
                    long r10 = (long) r10
                    long r12 = r10 * r8
                    long r10 = r10 * r6
                    long r10 = r10 + r12
                    r12 = -867(0xfffffffffffffc9d, float:NaN)
                    long r12 = (long) r12
                    long r30 = r8 ^ r1
                    r37 = r6
                    long r5 = (long) r3
                    long r44 = r5 ^ r1
                    long r46 = r30 | r44
                    long r46 = r46 ^ r1
                    long r50 = r37 ^ r1
                    long r52 = r50 | r44
                    long r52 = r52 ^ r1
                    long r46 = r46 | r52
                    long r12 = r12 * r46
                    long r12 = r12 + r10
                    r3 = -1734(0xfffffffffffff93a, float:NaN)
                    long r10 = (long) r3
                    long r46 = r30 | r50
                    long r52 = r46 ^ r1
                    long r54 = r30 | r5
                    long r54 = r54 ^ r1
                    long r52 = r52 | r54
                    long r54 = r50 | r5
                    long r54 = r54 ^ r1
                    long r52 = r52 | r54
                    long r10 = r10 * r52
                    long r10 = r10 + r12
                    r3 = 867(0x363, float:1.215E-42)
                    long r12 = (long) r3
                    long r44 = r46 | r44
                    long r44 = r44 ^ r1
                    long r30 = r30 | r37
                    long r30 = r30 | r5
                    long r30 = r30 ^ r1
                    long r30 = r44 | r30
                    long r7 = r50 | r8
                    long r5 = r5 | r7
                    long r5 = r5 ^ r1
                    long r5 = r30 | r5
                    long r12 = r12 * r5
                    long r12 = r12 + r10
                    r3 = -957288672(0xffffffffc6f0ef20, float:-30839.562)
                    long r5 = (long) r3
                    long r12 = r12 + r5
                    r3 = 32
                    long r5 = r12 >> r3
                    int r3 = (int) r5
                    long r5 = android.os.SystemClock.uptimeMillis()
                    int r6 = (int) r5
                    int r5 = ~r6
                    r7 = 792538420(0x2f3d2d34, float:1.7205509E-10)
                    r5 = r5 | r7
                    int r5 = ~r5
                    r8 = -2065202465(0xffffffff84e782df, float:-5.4428025E-36)
                    r5 = r5 | r8
                    int r5 = r5 * -235
                    r9 = -108258451(0xfffffffff98c1b6d, float:-9.093473E34)
                    int r5 = r5 + r9
                    r7 = r7 | r6
                    int r7 = ~r7
                    r7 = r7 | r8
                    int r7 = r7 * -470
                    int r7 = r7 + r5
                    r5 = -1342197761(0xffffffffafffafff, float:-4.6509283E-10)
                    r5 = r5 | r6
                    int r5 = ~r5
                    r6 = 69533716(0x4250014, float:1.9395693E-36)
                    r5 = r5 | r6
                    int r5 = r5 * 235
                    int r5 = r5 + r7
                    r3 = r3 & r5
                    int r5 = (int) r12
                    java.lang.Runtime r6 = java.lang.Runtime.getRuntime()
                    long r6 = r6.maxMemory()
                    int r7 = (int) r6
                    int r6 = ~r7
                    r8 = -67112982(0xfffffffffbffefea, float:-2.6578035E36)
                    r6 = r6 | r8
                    int r6 = ~r6
                    int r6 = r6 * 130
                    r8 = 2024191147(0x78a6b4ab, float:2.7049552E34)
                    int r6 = r6 + r8
                    r8 = -67112982(0xfffffffffbffefea, float:-2.6578035E36)
                    r7 = r7 | r8
                    int r7 = ~r7
                    r8 = 5375360(0x520580, float:7.532484E-39)
                    r7 = r7 | r8
                    int r7 = r7 * 130
                    int r7 = r7 + r6
                    r5 = r5 & r7
                    r3 = r3 | r5
                    r5 = 1
                    if (r3 == r5) goto L_0x26cc
                    r3 = 0
                    goto L_0x26cd
                L_0x26cc:
                    r3 = 1
                L_0x26cd:
                    if (r3 == 0) goto L_0x26d3
                L_0x26cf:
                    r28 = r4
                    goto L_0x2a32
                L_0x26d3:
                    r3 = 6
                    int[] r6 = new int[r3]
                    r6 = {1505556308, 844846204, 815871044, 2011545854, -1745877390, 493153365} // fill-array
                    r7 = 0
                    int r3 = android.widget.ExpandableListView.getPackedPositionGroup(r7)
                    int r3 = 12 - r3
                    java.lang.Object[] r7 = new java.lang.Object[r5]
                    l(r6, r3, r7)
                    r3 = 0
                    r6 = r7[r3]
                    r50 = r6
                    java.lang.String r50 = (java.lang.String) r50
                    r6 = 48
                    int r7 = android.text.TextUtils.lastIndexOf(r4, r6)
                    int r51 = r7 + 1
                    int r6 = android.graphics.Color.red(r3)
                    int r6 = r6 + 8172
                    char r3 = (char) r6
                    java.lang.Object[] r6 = new java.lang.Object[r5]
                    java.lang.String r52 = "잇䆙㴂혿"
                    java.lang.String r54 = "䷿햎丟"
                    java.lang.String r55 = "᧭ᰂⳂ㟩똈・읺ꨡ嬱ۭ陔ꓻ硕돪"
                    r53 = r3
                    r56 = r6
                    m(r51, r52, r53, r54, r55, r56)
                    r3 = 0
                    r5 = r6[r3]
                    r51 = r5
                    java.lang.String r51 = (java.lang.String) r51
                    r3 = 10
                    int[] r6 = new int[r3]
                    r6 = {1505556308, 844846204, 815871044, 2011545854, -1745877390, 493153365, -1289143853, -1918217237, 1131050684, -1546187309} // fill-array
                    int r3 = android.view.ViewConfiguration.getKeyRepeatDelay()
                    r5 = 16
                    int r3 = r3 >> r5
                    int r3 = -r3
                    int r3 = -r3
                    r7 = r3 ^ 17
                    r3 = r3 & 17
                    r8 = 1
                    int r3 = r3 << r8
                    int r7 = r7 + r3
                    java.lang.Object[] r3 = new java.lang.Object[r8]
                    l(r6, r7, r3)
                    r6 = 0
                    r3 = r3[r6]
                    r52 = r3
                    java.lang.String r52 = (java.lang.String) r52
                    int r3 = android.view.ViewConfiguration.getJumpTapTimeout()
                    r5 = 16
                    int r6 = r3 >> 16
                    int r3 = android.view.MotionEvent.axisFromString(r4)
                    int r3 = -r3
                    r7 = r3 & 22453(0x57b5, float:3.1463E-41)
                    r3 = r3 | 22453(0x57b5, float:3.1463E-41)
                    int r7 = r7 + r3
                    char r8 = (char) r7
                    r3 = 1
                    java.lang.Object[] r12 = new java.lang.Object[r3]
                    java.lang.String r7 = "잇䆙㴂혿"
                    java.lang.String r9 = "믄髴뙡텗"
                    java.lang.String r10 = "䍡뗃痃ʽࡧ"
                    r11 = r12
                    m(r6, r7, r8, r9, r10, r11)
                    r3 = 0
                    r6 = r12[r3]
                    r53 = r6
                    java.lang.String r53 = (java.lang.String) r53
                    r6 = 6
                    int[] r7 = new int[r6]
                    r7 = {-1320629217, 2098236879, -595879413, 2115900702, -1959307373, -760264766} // fill-array
                    long r8 = android.widget.ExpandableListView.getPackedPositionForGroup(r3)
                    java.lang.String r55 = "잇䆙㴂혿"
                    java.lang.String r57 = "Ỡᡚℇ"
                    java.lang.String r58 = "鳥⁣畚齀ᄸ杅୛ਆ嶼跶위䣰噟⫝̸閆"
                    java.lang.String r60 = "잇䆙㴂혿"
                    java.lang.String r62 = "陇≗࿹ꁻ"
                    java.lang.String r63 = "쉩玣뎦뾔攢忂喡طឬ厏ᘝ쐜椋鲿썁퉉Ḥ랕빥₎"
                    java.lang.String r65 = "잇䆙㴂혿"
                    java.lang.String r67 = "헎㯱髂↑"
                    java.lang.String r68 = "섟㹨陽캚ｺཋ팬穇ꋳ᧚Ἣ䞔⋐"
                    java.lang.String r70 = "잇䆙㴂혿"
                    java.lang.String r72 = "᷁쩐⼍饝"
                    java.lang.String r73 = "㢥䂣吸ᕝ䔋뮴칍谊깚ꚃ좙"
                    r10 = 0
                    int r3 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
                    r6 = r3 & 12
                    r3 = r3 | 12
                    int r6 = r6 + r3
                    r3 = 1
                    java.lang.Object[] r8 = new java.lang.Object[r3]
                    l(r7, r6, r8)
                    r3 = 0
                    r6 = r8[r3]
                    java.lang.String r6 = (java.lang.String) r6
                    int r7 = android.text.TextUtils.getOffsetAfter(r4, r3)
                    int r3 = com.facetec.sdk.rc.a()
                    int r8 = r7 * -661
                    r9 = 383823734(0x16e0af76, float:3.6299883E-25)
                    int r8 = r8 - r9
                    int r9 = ~r3
                    int r10 = ~r7
                    r11 = -2014861855(0xffffffff87e7a5e1, float:-3.4854512E-34)
                    r11 = r11 | r10
                    int r11 = ~r11
                    r12 = r9 ^ r11
                    r9 = r9 & r11
                    r9 = r9 | r12
                    int r9 = r9 * 1324
                    int r9 = r9 + r8
                    r8 = r7 ^ r3
                    r11 = r7 & r3
                    r8 = r8 | r11
                    int r8 = ~r8
                    r11 = 2014861854(0x78185a1e, float:1.2360264E34)
                    r11 = r11 ^ r3
                    r12 = 2014861854(0x78185a1e, float:1.2360264E34)
                    r3 = r3 & r12
                    r3 = r3 | r11
                    int r3 = ~r3
                    r11 = r8 ^ r3
                    r3 = r3 & r8
                    r3 = r3 | r11
                    int r3 = r3 * -1324
                    int r3 = -r3
                    int r3 = -r3
                    r8 = r9 & r3
                    r3 = r3 | r9
                    int r8 = r8 + r3
                    r3 = 2014861854(0x78185a1e, float:1.2360264E34)
                    r3 = r3 ^ r10
                    r9 = 2014861854(0x78185a1e, float:1.2360264E34)
                    r9 = r9 & r10
                    r3 = r3 | r9
                    int r3 = ~r3
                    r9 = -2014861855(0xffffffff87e7a5e1, float:-3.4854512E-34)
                    r9 = r9 ^ r7
                    r10 = -2014861855(0xffffffff87e7a5e1, float:-3.4854512E-34)
                    r7 = r7 & r10
                    r7 = r7 | r9
                    int r7 = ~r7
                    r3 = r3 | r7
                    int r3 = r3 * 662
                    int r3 = ~r3
                    int r8 = r8 - r3
                    r3 = 1
                    int r54 = r8 + -1
                    r7 = 0
                    int r8 = android.view.KeyEvent.normalizeMetaState(r7)
                    int r7 = -r8
                    int r7 = -r7
                    int r7 = ~r7
                    int r7 = 2024 - r7
                    char r7 = (char) r7
                    java.lang.Object[] r8 = new java.lang.Object[r3]
                    r56 = r7
                    r59 = r8
                    m(r54, r55, r56, r57, r58, r59)
                    r3 = 0
                    r7 = r8[r3]
                    r55 = r7
                    java.lang.String r55 = (java.lang.String) r55
                    int r7 = android.text.TextUtils.getOffsetBefore(r4, r3)
                    int r3 = -r7
                    int r3 = -r3
                    r7 = -115189866(0xfffffffff9225796, float:-5.2683034E34)
                    r7 = r7 | r3
                    r8 = 1
                    int r7 = r7 << r8
                    r9 = -115189866(0xfffffffff9225796, float:-5.2683034E34)
                    r3 = r3 ^ r9
                    int r59 = r7 - r3
                    float r3 = android.media.AudioTrack.getMinVolume()
                    r7 = 0
                    int r3 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
                    char r3 = (char) r3
                    java.lang.Object[] r7 = new java.lang.Object[r8]
                    r61 = r3
                    r64 = r7
                    m(r59, r60, r61, r62, r63, r64)
                    r3 = 0
                    r7 = r7[r3]
                    r56 = r7
                    java.lang.String r56 = (java.lang.String) r56
                    int r64 = android.text.TextUtils.getTrimmedLength(r4)
                    r7 = 0
                    float r8 = android.util.TypedValue.complexToFraction(r3, r7, r7)
                    int r3 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
                    r7 = 37274(0x919a, float:5.2232E-41)
                    int r3 = r3 + r7
                    char r3 = (char) r3
                    r7 = 1
                    java.lang.Object[] r8 = new java.lang.Object[r7]
                    r66 = r3
                    r69 = r8
                    m(r64, r65, r66, r67, r68, r69)
                    r3 = 0
                    r7 = r8[r3]
                    r57 = r7
                    java.lang.String r57 = (java.lang.String) r57
                    r7 = 14
                    int[] r7 = new int[r7]
                    r7 = {-1320629217, 2098236879, -595879413, 2115900702, 744311988, 427396517, 906658465, 472825095, -161674517, 1546576286, -696043353, 662236171, 1131050684, -1546187309} // fill-array
                    int r8 = android.text.TextUtils.getOffsetAfter(r4, r3)
                    int r8 = r8 + 25
                    r9 = 1
                    java.lang.Object[] r10 = new java.lang.Object[r9]
                    l(r7, r8, r10)
                    r7 = r10[r3]
                    r58 = r7
                    java.lang.String r58 = (java.lang.String) r58
                    r7 = 0
                    float r8 = android.graphics.PointF.length(r7, r7)
                    int r8 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
                    int r7 = -r8
                    r8 = 231362589(0xdca501d, float:1.2468498E-30)
                    r8 = r8 & r7
                    r9 = 231362589(0xdca501d, float:1.2468498E-30)
                    r7 = r7 | r9
                    int r69 = r8 + r7
                    int r7 = android.os.Process.getThreadPriority(r3)
                    r3 = r7 | 20
                    r8 = 1
                    int r3 = r3 << r8
                    r7 = r7 ^ 20
                    int r3 = r3 - r7
                    r7 = 6
                    int r3 = r3 >> r7
                    r7 = r3 ^ 23855(0x5d2f, float:3.3428E-41)
                    r3 = r3 & 23855(0x5d2f, float:3.3428E-41)
                    int r3 = r3 << r8
                    int r7 = r7 + r3
                    char r3 = (char) r7
                    java.lang.Object[] r7 = new java.lang.Object[r8]
                    r71 = r3
                    r74 = r7
                    m(r69, r70, r71, r72, r73, r74)
                    r3 = 0
                    r7 = r7[r3]
                    r59 = r7
                    java.lang.String r59 = (java.lang.String) r59
                    r3 = 6
                    int[] r7 = new int[r3]
                    r7 = {1720824799, 1428558648, 1364417826, 1182802505, 1131050684, -1546187309} // fill-array
                    int r3 = android.view.MotionEvent.axisFromString(r4)
                    int r3 = -r3
                    r8 = 8
                    r9 = r3 | 8
                    r10 = 1
                    int r9 = r9 << r10
                    r3 = r3 ^ r8
                    int r9 = r9 - r3
                    java.lang.Object[] r3 = new java.lang.Object[r10]
                    l(r7, r9, r3)
                    r7 = 0
                    r3 = r3[r7]
                    r60 = r3
                    java.lang.String r60 = (java.lang.String) r60
                    r3 = -1959307373(0xffffffff8b375793, float:-3.5310402E-32)
                    r8 = -760264766(0xffffffffd2af47c2, float:-3.76411587E11)
                    r9 = 149213403(0x8e4d0db, float:1.37713525E-33)
                    r11 = -1113982624(0xffffffffbd99f960, float:-0.07518268)
                    int[] r3 = new int[]{r9, r11, r3, r8}
                    int r8 = android.text.TextUtils.getTrimmedLength(r4)
                    r9 = 8
                    int r8 = r8 + r9
                    java.lang.Object[] r9 = new java.lang.Object[r10]
                    l(r3, r8, r9)
                    r3 = r9[r7]
                    r61 = r3
                    java.lang.String r61 = (java.lang.String) r61
                    r54 = r6
                    java.lang.String[] r3 = new java.lang.String[]{r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61}
                    r6 = 0
                L_0x28e3:
                    r7 = 12
                    if (r6 >= r7) goto L_0x26cf
                    java.lang.StringBuilder r7 = new java.lang.StringBuilder
                    r7.<init>()
                    r8 = r3[r6]
                    r7.append(r8)
                    r8 = 0
                    int r50 = android.widget.ExpandableListView.getPackedPositionGroup(r8)
                    int r8 = android.view.ViewConfiguration.getLongPressTimeout()
                    r5 = 16
                    int r8 = r8 >> r5
                    r9 = 38477(0x964d, float:5.3918E-41)
                    int r9 = r9 - r8
                    char r8 = (char) r9
                    r9 = 1
                    java.lang.Object[] r10 = new java.lang.Object[r9]
                    java.lang.String r51 = "잇䆙㴂혿"
                    java.lang.String r53 = "䌂뒎䷧"
                    java.lang.String r54 = "맦坱"
                    r52 = r8
                    r55 = r10
                    m(r50, r51, r52, r53, r54, r55)
                    r8 = 0
                    r9 = r10[r8]
                    java.lang.String r9 = (java.lang.String) r9
                    r7.append(r9)
                    java.lang.String r7 = r7.toString()
                    r9 = 1
                    java.lang.Object[] r10 = new java.lang.Object[r9]     // Catch:{ all -> 0x0056 }
                    r10[r8] = r7     // Catch:{ all -> 0x0056 }
                    r7 = 649460466(0x26b5faf2, float:1.2627417E-15)
                    java.lang.Object r7 = com.facetec.sdk.jf.c((int) r7)     // Catch:{ all -> 0x0056 }
                    if (r7 != 0) goto L_0x296e
                    int r7 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x0056 }
                    r5 = 16
                    int r7 = r7 >> r5
                    int r50 = r7 + 23
                    long r7 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x0056 }
                    r11 = 0
                    int r9 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
                    int r7 = 24220 - r9
                    char r7 = (char) r7     // Catch:{ all -> 0x0056 }
                    r8 = 0
                    int r9 = android.text.TextUtils.indexOf(r4, r4, r8, r8)     // Catch:{ all -> 0x0056 }
                    int r8 = 2019 - r9
                    r9 = 2
                    byte r11 = (byte) r9     // Catch:{ all -> 0x0056 }
                    int r12 = r11 + -2
                    byte r9 = (byte) r12     // Catch:{ all -> 0x0056 }
                    byte r12 = (byte) r9     // Catch:{ all -> 0x0056 }
                    r14 = 1
                    java.lang.Object[] r5 = new java.lang.Object[r14]     // Catch:{ all -> 0x0056 }
                    k(r11, r9, r12, r5)     // Catch:{ all -> 0x0056 }
                    r9 = 0
                    r5 = r5[r9]     // Catch:{ all -> 0x0056 }
                    r55 = r5
                    java.lang.String r55 = (java.lang.String) r55     // Catch:{ all -> 0x0056 }
                    java.lang.Class[] r5 = new java.lang.Class[r14]     // Catch:{ all -> 0x0056 }
                    r5[r9] = r19     // Catch:{ all -> 0x0056 }
                    r53 = -164708644(0xfffffffff62ebedc, float:-8.860652E32)
                    r54 = 0
                    r51 = r7
                    r52 = r8
                    r56 = r5
                    java.lang.Object r7 = com.facetec.sdk.jf.c(r50, r51, r52, r53, r54, r55, r56)     // Catch:{ all -> 0x0056 }
                L_0x296e:
                    java.lang.reflect.Method r7 = (java.lang.reflect.Method) r7     // Catch:{ all -> 0x0056 }
                    r5 = 0
                    java.lang.Object r7 = r7.invoke(r5, r10)     // Catch:{ all -> 0x0056 }
                    java.lang.Long r7 = (java.lang.Long) r7     // Catch:{ all -> 0x0056 }
                    long r7 = r7.longValue()     // Catch:{ all -> 0x0056 }
                    r5 = 1005863409(0x3bf441f1, float:0.00745415)
                    long r9 = (long) r5
                    java.lang.Thread r5 = java.lang.Thread.currentThread()
                    long r11 = r5.getId()
                    int r5 = (int) r11
                    r11 = -716(0xfffffffffffffd34, float:NaN)
                    long r11 = (long) r11
                    long r11 = r11 * r9
                    r14 = 1435(0x59b, float:2.011E-42)
                    long r13 = (long) r14
                    long r13 = r13 * r7
                    long r13 = r13 + r11
                    r11 = -1434(0xfffffffffffffa66, float:NaN)
                    long r11 = (long) r11
                    long r37 = r9 ^ r1
                    long r44 = r7 | r37
                    long r11 = r11 * r44
                    long r11 = r11 + r13
                    r13 = 717(0x2cd, float:1.005E-42)
                    long r13 = (long) r13
                    r30 = r3
                    r28 = r4
                    long r3 = (long) r5
                    long r44 = r3 ^ r1
                    long r46 = r44 | r7
                    long r46 = r46 ^ r1
                    long r9 = r9 | r7
                    long r9 = r9 ^ r1
                    long r46 = r46 | r9
                    long r50 = r7 ^ r1
                    long r37 = r37 | r50
                    long r50 = r37 | r3
                    long r50 = r50 ^ r1
                    long r46 = r46 | r50
                    long r46 = r46 * r13
                    long r46 = r46 + r11
                    long r11 = r37 | r44
                    long r11 = r11 ^ r1
                    long r9 = r9 | r11
                    long r3 = r3 | r7
                    long r3 = r3 ^ r1
                    long r3 = r3 | r9
                    long r13 = r13 * r3
                    long r13 = r13 + r46
                    r3 = -1872364389(0xffffffff9065fc9b, float:-4.5356887E-29)
                    long r3 = (long) r3
                    long r13 = r13 + r3
                    r3 = 32
                    long r4 = r13 >> r3
                    int r3 = (int) r4
                    int r4 = android.os.Process.myUid()
                    r5 = 1039931628(0x3dfc18ec, float:0.12309441)
                    r5 = r5 | r4
                    int r5 = ~r5
                    r7 = 1073840384(0x40018100, float:2.0234985)
                    r5 = r5 | r7
                    int r5 = r5 * -283
                    r7 = 391377066(0x1753f0aa, float:6.848154E-25)
                    int r5 = r5 + r7
                    r7 = 2113772012(0x7dfd99ec, float:4.2136736E37)
                    r4 = r4 | r7
                    int r4 = ~r4
                    int r4 = r4 * 283
                    int r4 = r4 + r5
                    r3 = r3 & r4
                    int r4 = (int) r13
                    int r5 = android.os.Process.myPid()
                    r7 = 1090193696(0x40fb0920, float:7.844864)
                    int r8 = ~r5
                    r7 = r7 | r8
                    int r7 = ~r7
                    r8 = 1078984992(0x40500120, float:3.2500687)
                    r8 = r8 | r7
                    r9 = -1090193697(0xffffffffbf04f6df, float:-0.51939195)
                    r9 = r9 | r5
                    int r9 = ~r9
                    r8 = r8 | r9
                    int r8 = r8 * -338
                    r9 = -1812519275(0xffffffff93f72695, float:-6.238961E-27)
                    int r8 = r8 + r9
                    r9 = -11208705(0xffffffffff54f7ff, float:-2.83084E38)
                    r5 = r5 | r9
                    int r5 = ~r5
                    r5 = r5 | r7
                    int r5 = r5 * 338
                    int r5 = r5 + r8
                    r4 = r4 & r5
                    r5 = r3 ^ r4
                    r3 = r3 & r4
                    r3 = r3 | r5
                    if (r3 == 0) goto L_0x2a1c
                    r3 = 91
                    goto L_0x2a1e
                L_0x2a1c:
                    r3 = 97
                L_0x2a1e:
                    r4 = 97
                    if (r3 == r4) goto L_0x2a2a
                    r3 = r6 | 110(0x6e, float:1.54E-43)
                    r4 = 1
                    int r3 = r3 << r4
                    r4 = r6 ^ 110(0x6e, float:1.54E-43)
                    int r3 = r3 - r4
                    goto L_0x2a33
                L_0x2a2a:
                    r3 = -1
                    int r6 = r6 - r3
                    r4 = r28
                    r3 = r30
                    goto L_0x28e3
                L_0x2a32:
                    r3 = 0
                L_0x2a33:
                    if (r3 == 0) goto L_0x2ab1
                    r4 = 4
                    java.lang.Object[] r1 = new java.lang.Object[r4]
                    r2 = 1
                    int[] r4 = new int[r2]
                    r1[r2] = r4
                    int[] r4 = new int[r2]
                    r5 = 2
                    r1[r5] = r4
                    int[] r5 = new int[r2]
                    r2 = 3
                    r1[r2] = r5
                    int[] r5 = (int[]) r5
                    r2 = 0
                    r5[r2] = r2
                    int[] r4 = (int[]) r4
                    r4[r2] = r3
                    r3 = 0
                    r1[r2] = r3
                    java.lang.Thread r2 = java.lang.Thread.currentThread()
                    int r2 = r2.getPriority()
                    r3 = 567403032(0x21d1e218, float:1.4222237E-18)
                    r3 = r3 | r2
                    int r3 = ~r3
                    r4 = 270669952(0x10221880, float:3.196774E-29)
                    r3 = r3 | r4
                    int r2 = ~r2
                    r4 = 821238416(0x30f31a90, float:1.7688127E-9)
                    r5 = r2 | r4
                    r6 = -16834569(0xfffffffffeff1ff7, float:-1.6955955E38)
                    r6 = r6 | r2
                    int r6 = ~r6
                    r3 = r3 | r6
                    int r3 = r3 * 886
                    r6 = -297691203(0xffffffffee4197bd, float:-1.4978512E28)
                    int r3 = r3 + r6
                    r6 = -567403033(0xffffffffde2e1de7, float:-3.13660953E18)
                    r2 = r2 | r6
                    int r2 = ~r2
                    r2 = r2 | r4
                    int r2 = r2 * -1772
                    int r2 = r2 + r3
                    int r3 = ~r5
                    int r3 = r3 * 886
                    int r3 = r3 + r2
                    r2 = 16
                    r4 = r3 ^ 16
                    r2 = r2 & r3
                    r3 = 1
                    int r2 = r2 << r3
                    int r4 = r4 + r2
                    int r2 = -r4
                    int r2 = -r2
                    int r2 = ~r2
                    r3 = -1198390210(0xffffffffb892043e, float:-6.962613E-5)
                    int r3 = r3 - r2
                    int r2 = r3 << 13
                    r4 = r3 & r2
                    int r4 = ~r4
                    r2 = r2 | r3
                    r2 = r2 & r4
                    int r3 = r2 >>> 17
                    int r4 = ~r3
                    r4 = r4 & r2
                    int r2 = ~r2
                    r2 = r2 & r3
                    r2 = r2 | r4
                    r3 = 5
                    int r3 = r2 << 5
                    int r4 = ~r3
                    r4 = r4 & r2
                    int r2 = ~r2
                    r2 = r2 & r3
                    r2 = r2 | r4
                    r3 = 1
                    r3 = r1[r3]
                    int[] r3 = (int[]) r3
                    r4 = 0
                    r3[r4] = r2
                    return r1
                L_0x2ab1:
                    r3 = 1
                    r4 = 0
                    long[] r6 = new long[r3]
                    r7 = 472001035(0x1c222a0b, double:2.33199496E-315)
                    r6[r4] = r7
                    r3 = 10
                    int[] r7 = new int[r3]
                    r7 = {-2031918272, -1976346046, 1331224047, 1881974907, -1234522400, 70260136, -2004392354, -1360682235, -1135561547, 703075743} // fill-array
                    double r8 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r4)
                    r10 = 0
                    int r3 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
                    int r3 = -r3
                    int r3 = -r3
                    r8 = r3 & 17
                    r3 = r3 | 17
                    int r8 = r8 + r3
                    r3 = 1
                    java.lang.Object[] r9 = new java.lang.Object[r3]
                    l(r7, r8, r9)
                    r3 = r9[r4]
                    java.lang.String r3 = (java.lang.String) r3
                    r4 = 4
                    java.lang.Object[] r7 = new java.lang.Object[r4]     // Catch:{ all -> 0x0056 }
                    r4 = 3
                    r7[r4] = r6     // Catch:{ all -> 0x0056 }
                    r8 = 1073741823(0x3fffffff, double:5.304989472E-315)
                    java.lang.Long r4 = java.lang.Long.valueOf(r8)     // Catch:{ all -> 0x0056 }
                    r8 = 2
                    r7[r8] = r4     // Catch:{ all -> 0x0056 }
                    r4 = 5
                    java.lang.Integer r8 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x0056 }
                    r4 = 1
                    r7[r4] = r8     // Catch:{ all -> 0x0056 }
                    r4 = 0
                    r7[r4] = r3     // Catch:{ all -> 0x0056 }
                    r3 = 1378049443(0x52235da3, float:1.75412658E11)
                    java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x0056 }
                    if (r3 != 0) goto L_0x2b4d
                    long r3 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x0056 }
                    r8 = 0
                    int r10 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
                    int r50 = r10 + 23
                    int r3 = android.widget.ExpandableListView.getPackedPositionGroup(r8)     // Catch:{ all -> 0x0056 }
                    r4 = 34240(0x85c0, float:4.798E-41)
                    int r3 = r3 + r4
                    char r3 = (char) r3     // Catch:{ all -> 0x0056 }
                    int r4 = android.text.TextUtils.getTrimmedLength(r28)     // Catch:{ all -> 0x0056 }
                    int r4 = r4 + 665
                    r8 = 3
                    byte r9 = (byte) r8     // Catch:{ all -> 0x0056 }
                    int r10 = r9 + -3
                    byte r8 = (byte) r10     // Catch:{ all -> 0x0056 }
                    byte r10 = (byte) r8     // Catch:{ all -> 0x0056 }
                    r11 = 1
                    java.lang.Object[] r12 = new java.lang.Object[r11]     // Catch:{ all -> 0x0056 }
                    k(r9, r8, r10, r12)     // Catch:{ all -> 0x0056 }
                    r8 = 0
                    r9 = r12[r8]     // Catch:{ all -> 0x0056 }
                    r55 = r9
                    java.lang.String r55 = (java.lang.String) r55     // Catch:{ all -> 0x0056 }
                    r9 = 4
                    java.lang.Class[] r10 = new java.lang.Class[r9]     // Catch:{ all -> 0x0056 }
                    r10[r8] = r19     // Catch:{ all -> 0x0056 }
                    java.lang.Class r8 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0056 }
                    r9 = 1
                    r10[r9] = r8     // Catch:{ all -> 0x0056 }
                    java.lang.Class r8 = java.lang.Long.TYPE     // Catch:{ all -> 0x0056 }
                    r9 = 2
                    r10[r9] = r8     // Catch:{ all -> 0x0056 }
                    java.lang.Class<long[]> r8 = long[].class
                    r9 = 3
                    r10[r9] = r8     // Catch:{ all -> 0x0056 }
                    r53 = -2101864051(0xffffffff82b8198d, float:-2.7051035E-37)
                    r54 = 0
                    r51 = r3
                    r52 = r4
                    r56 = r10
                    java.lang.Object r3 = com.facetec.sdk.jf.c(r50, r51, r52, r53, r54, r55, r56)     // Catch:{ all -> 0x0056 }
                L_0x2b4d:
                    java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x0056 }
                    r4 = 0
                    java.lang.Object r3 = r3.invoke(r4, r7)     // Catch:{ all -> 0x0056 }
                    java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x0056 }
                    long r3 = r3.longValue()     // Catch:{ all -> 0x0056 }
                    r7 = -373806430(0xffffffffe9b82aa2, float:-2.783046E25)
                    long r7 = (long) r7
                    int r9 = java.lang.Thread.activeCount()
                    r10 = -112(0xffffffffffffff90, float:NaN)
                    long r10 = (long) r10
                    long r12 = r10 * r7
                    long r10 = r10 * r3
                    long r10 = r10 + r12
                    r12 = 226(0xe2, float:3.17E-43)
                    long r12 = (long) r12
                    long r30 = r3 ^ r1
                    r37 = r6
                    long r5 = (long) r9
                    long r44 = r5 ^ r1
                    long r44 = r30 | r44
                    long r46 = r44 ^ r1
                    long r46 = r7 | r46
                    long r12 = r12 * r46
                    long r12 = r12 + r10
                    r9 = -113(0xffffffffffffff8f, float:NaN)
                    long r9 = (long) r9
                    long r46 = r7 ^ r1
                    long r3 = r46 | r3
                    long r3 = r3 ^ r1
                    long r46 = r46 | r5
                    long r46 = r46 ^ r1
                    long r3 = r3 | r46
                    long r7 = r44 | r7
                    long r7 = r7 ^ r1
                    long r3 = r3 | r7
                    long r9 = r9 * r3
                    long r9 = r9 + r12
                    r3 = 113(0x71, float:1.58E-43)
                    long r3 = (long) r3
                    long r5 = r30 | r5
                    long r5 = r5 ^ r1
                    long r3 = r3 * r5
                    long r3 = r3 + r9
                    r5 = 1721705706(0x669f24ea, float:3.757686E23)
                    long r5 = (long) r5
                    long r3 = r3 + r5
                    r5 = 32
                    long r6 = r3 >> r5
                    int r5 = (int) r6
                    java.lang.Runtime r6 = java.lang.Runtime.getRuntime()
                    long r6 = r6.totalMemory()
                    int r7 = (int) r6
                    int r6 = ~r7
                    r8 = 1555828672(0x5cbc0fc0, float:4.23476903E17)
                    r8 = r8 | r6
                    int r8 = ~r8
                    r9 = -1606270934(0xffffffffa042402a, float:-1.6453669E-19)
                    r8 = r8 | r9
                    int r8 = r8 * -1188
                    r10 = -1781565538(0xffffffff95cf779e, float:-8.3795357E-26)
                    int r8 = r8 + r10
                    r10 = -1555828673(0xffffffffa343f03f, float:-1.0621845E-17)
                    r7 = r7 | r10
                    int r7 = ~r7
                    r7 = r7 | r9
                    r9 = -118602262(0xfffffffff8ee45ea, float:-3.866202E34)
                    r9 = r9 | r6
                    int r9 = ~r9
                    r7 = r7 | r9
                    int r7 = r7 * 594
                    int r7 = r7 + r8
                    r6 = r6 | r10
                    int r6 = ~r6
                    r8 = 68160000(0x4100a00, float:1.693171E-36)
                    r6 = r6 | r8
                    r6 = r6 | r9
                    int r6 = r6 * 594
                    int r6 = r6 + r7
                    r5 = r5 & r6
                    int r4 = (int) r3
                    java.lang.Runtime r3 = java.lang.Runtime.getRuntime()
                    long r6 = r3.freeMemory()
                    int r3 = (int) r6
                    r6 = 1997428667(0x770e57bb, float:2.887053E33)
                    r3 = r3 | r6
                    int r3 = ~r3
                    r6 = -860312219(0xffffffffccb8ad65, float:-9.6824104E7)
                    r6 = r6 | r3
                    int r6 = r6 * -220
                    r7 = -908468605(0xffffffffc9d9de83, float:-1784784.4)
                    int r6 = r6 + r7
                    r7 = -2001688508(0xffffffff88b0a844, float:-1.0632174E-33)
                    r3 = r3 | r7
                    r7 = 220(0xdc, float:3.08E-43)
                    r8 = 1465922606(0x5760342e, float:2.46514715E14)
                    int r3 = android.support.v4.media.session.h.k(r3, r7, r6, r8)
                    r3 = r3 & r4
                    r4 = r5 ^ r3
                    r3 = r3 & r5
                    r3 = r3 | r4
                    if (r3 == 0) goto L_0x2c08
                    r3 = 34
                    goto L_0x2c0a
                L_0x2c08:
                    r3 = 69
                L_0x2c0a:
                    r4 = 69
                    if (r3 == r4) goto L_0x2c1f
                    int r3 = f11100i
                    int r3 = r3 + 31
                    int r3 = r3 % 128
                    f11099g = r3
                    r3 = 240(0xf0, float:3.36E-43)
                    r3 = r28
                    r4 = 240(0xf0, float:3.36E-43)
                L_0x2c1c:
                    r8 = 1
                    goto L_0x2d8d
                L_0x2c1f:
                    int r3 = android.os.Build.VERSION.SDK_INT
                    r4 = 24
                    if (r3 < r4) goto L_0x2c36
                    int r3 = f11100i
                    r4 = r3 ^ 73
                    r3 = r3 & 73
                    r5 = 1
                    int r3 = r3 << r5
                    int r4 = r4 + r3
                    int r4 = r4 % 128
                    f11099g = r4
                    r3 = r28
                    r4 = 0
                    goto L_0x2c1c
                L_0x2c36:
                    r3 = r28
                    r4 = 0
                    int r5 = android.text.TextUtils.getOffsetBefore(r3, r4)
                    long r6 = android.widget.ExpandableListView.getPackedPositionForChild(r4, r4)
                    java.lang.String r4 = "잇䆙㴂혿"
                    java.lang.String r8 = "鴊ಁ멐럎"
                    java.lang.String r9 = "즶띸ﬂ쬽ﶅ"
                    r11 = -2031918272(0xffffffff86e36340, float:-8.5533744E-35)
                    r12 = -1976346046(0xffffffff8a335a42, float:-8.635512E-33)
                    r30 = 0
                    int r10 = (r6 > r30 ? 1 : (r6 == r30 ? 0 : -1))
                    int r6 = -r10
                    int r6 = -r6
                    int r6 = ~r6
                    r7 = 52922(0xceba, float:7.416E-41)
                    int r7 = r7 - r6
                    char r7 = (char) r7
                    r6 = 1
                    java.lang.Object[] r13 = new java.lang.Object[r6]
                    r6 = r4
                    r10 = r13
                    m(r5, r6, r7, r8, r9, r10)
                    r4 = 0
                    r5 = r13[r4]
                    java.lang.String r5 = (java.lang.String) r5
                    java.util.regex.Pattern r4 = java.util.regex.Pattern.compile(r5)
                    java.util.regex.Matcher r4 = r4.matcher(r3)
                    java.io.File r5 = new java.io.File
                    r6 = -1913277643(0xffffffff8df5b335, float:-1.5142433E-30)
                    r7 = 1527757981(0x5b0fbc9d, float:4.0458304E16)
                    int[] r6 = new int[]{r11, r12, r6, r7}
                    float r7 = android.media.AudioTrack.getMinVolume()
                    r8 = 0
                    int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
                    int r7 = -r7
                    r8 = 6
                    r9 = r7 | 6
                    r10 = 1
                    int r9 = r9 << r10
                    r7 = r7 ^ r8
                    int r9 = r9 - r7
                    java.lang.Object[] r7 = new java.lang.Object[r10]
                    l(r6, r9, r7)
                    r6 = 0
                    r7 = r7[r6]
                    java.lang.String r7 = (java.lang.String) r7
                    r5.<init>(r7)
                    java.io.File[] r5 = r5.listFiles()
                    if (r5 == 0) goto L_0x2cbe
                    r6 = 0
                    r7 = 0
                L_0x2c9e:
                    int r8 = r5.length
                    if (r6 >= r8) goto L_0x2ca4
                    r8 = 0
                L_0x2ca2:
                    r9 = 1
                    goto L_0x2ca6
                L_0x2ca4:
                    r8 = 1
                    goto L_0x2ca2
                L_0x2ca6:
                    if (r8 == r9) goto L_0x2cbe
                    int r8 = f11099g
                    int r8 = r8 + 49
                    int r9 = r8 % 128
                    f11100i = r9
                    r9 = 2
                    int r8 = r8 % r9
                    if (r8 != 0) goto L_0x2cc1
                    r8 = 5
                    if (r7 >= r8) goto L_0x2cba
                    r8 = 1
                L_0x2cb8:
                    r9 = 1
                    goto L_0x2cbc
                L_0x2cba:
                    r8 = 0
                    goto L_0x2cb8
                L_0x2cbc:
                    if (r8 == r9) goto L_0x2ccf
                L_0x2cbe:
                    r8 = 1
                    goto L_0x2d8c
                L_0x2cc1:
                    r8 = 3
                    if (r7 >= r8) goto L_0x2cc9
                    r8 = 10
                L_0x2cc6:
                    r9 = 10
                    goto L_0x2ccc
                L_0x2cc9:
                    r8 = 72
                    goto L_0x2cc6
                L_0x2ccc:
                    if (r8 == r9) goto L_0x2ccf
                    goto L_0x2cbe
                L_0x2ccf:
                    r8 = r5[r6]
                    if (r8 == 0) goto L_0x2d88
                    boolean r8 = r8.isDirectory()
                    if (r8 == 0) goto L_0x2d88
                    r8 = r5[r6]
                    java.lang.String r8 = r8.getName()
                    java.util.regex.Matcher r8 = r4.reset(r8)
                    boolean r8 = r8.matches()
                    if (r8 == 0) goto L_0x2d88
                    r8 = 1
                    r9 = r7 & 1
                    r7 = r7 | r8
                    int r9 = r9 + r7
                    java.lang.StringBuilder r7 = new java.lang.StringBuilder
                    r7.<init>()
                    r8 = r5[r6]
                    java.lang.String r8 = r8.getAbsolutePath()
                    r7.append(r8)
                    r8 = -1761420000(0xffffffff9702dd20, float:-4.2284364E-25)
                    r10 = -2106052997(0xffffffff82782e7b, float:-1.8233502E-37)
                    r11 = 203544922(0xc21d95a, float:1.2468396E-31)
                    r12 = -856472636(0xffffffffccf343c4, float:-1.27540768E8)
                    int[] r8 = new int[]{r11, r12, r8, r10}
                    r10 = 0
                    int r11 = android.view.Gravity.getAbsoluteGravity(r10, r10)
                    r12 = 7
                    int r11 = 7 - r11
                    r12 = 1
                    java.lang.Object[] r13 = new java.lang.Object[r12]
                    l(r8, r11, r13)
                    r8 = r13[r10]
                    java.lang.String r8 = (java.lang.String) r8
                    r7.append(r8)
                    java.lang.String r7 = r7.toString()
                    java.io.BufferedInputStream r8 = new java.io.BufferedInputStream     // Catch:{ IOException -> 0x2d6b, all -> 0x2d67 }
                    java.io.FileInputStream r10 = new java.io.FileInputStream     // Catch:{ IOException -> 0x2d6b, all -> 0x2d67 }
                    r10.<init>(r7)     // Catch:{ IOException -> 0x2d6b, all -> 0x2d67 }
                    r8.<init>(r10)     // Catch:{ IOException -> 0x2d6b, all -> 0x2d67 }
                    r10 = 0
                L_0x2d31:
                    int r7 = r8.read()     // Catch:{ IOException -> 0x2d5f, all -> 0x2d5b }
                    r12 = -1
                    if (r7 == r12) goto L_0x2d61
                    r12 = 5
                    long r10 = r10 << r12
                    long r12 = (long) r7     // Catch:{ IOException -> 0x2d5f, all -> 0x2d5b }
                    long r10 = r10 ^ r12
                    r12 = 1073741823(0x3fffffff, double:5.304989472E-315)
                    long r10 = r10 & r12
                    r7 = 0
                    r12 = 1
                L_0x2d42:
                    if (r7 >= r12) goto L_0x2d47
                    r13 = 52
                    goto L_0x2d49
                L_0x2d47:
                    r13 = 24
                L_0x2d49:
                    r14 = 52
                    if (r13 == r14) goto L_0x2d4e
                    goto L_0x2d31
                L_0x2d4e:
                    r13 = r37[r7]     // Catch:{ IOException -> 0x2d5f, all -> 0x2d5b }
                    int r28 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
                    int r7 = r7 + r12
                    if (r28 != 0) goto L_0x2d42
                    r8.close()     // Catch:{ Exception -> 0x2d59 }
                    goto L_0x2d78
                L_0x2d59:
                    goto L_0x2d78
                L_0x2d5b:
                    r0 = move-exception
                    r2 = r0
                    r1 = r8
                    goto L_0x2d6d
                L_0x2d5f:
                    goto L_0x2d74
                L_0x2d61:
                    r8.close()     // Catch:{ Exception -> 0x2d65 }
                    goto L_0x2d77
                L_0x2d65:
                    goto L_0x2d77
                L_0x2d67:
                    r0 = move-exception
                    r2 = r0
                    r1 = 0
                    goto L_0x2d6d
                L_0x2d6b:
                    goto L_0x2d73
                L_0x2d6d:
                    if (r1 == 0) goto L_0x2d72
                    r1.close()     // Catch:{ Exception -> 0x2d72 }
                L_0x2d72:
                    throw r2
                L_0x2d73:
                    r8 = 0
                L_0x2d74:
                    if (r8 == 0) goto L_0x2d77
                    goto L_0x2d61
                L_0x2d77:
                    r7 = 0
                L_0x2d78:
                    if (r7 == 0) goto L_0x2d7d
                    r7 = 39
                    goto L_0x2d7f
                L_0x2d7d:
                    r7 = 9
                L_0x2d7f:
                    r8 = 9
                    if (r7 == r8) goto L_0x2d87
                    r4 = 241(0xf1, float:3.38E-43)
                    goto L_0x2c1c
                L_0x2d87:
                    r7 = r9
                L_0x2d88:
                    r8 = 1
                    int r6 = r6 + r8
                    goto L_0x2c9e
                L_0x2d8c:
                    r4 = 0
                L_0x2d8d:
                    if (r4 == 0) goto L_0x2e40
                    com.facetec.sdk.FaceTecIDScanCustomization.c()
                    com.facetec.sdk.fd.a.a()
                    r1 = 4
                    java.lang.Object[] r1 = new java.lang.Object[r1]
                    int[] r2 = new int[r8]
                    r1[r8] = r2
                    int[] r2 = new int[r8]
                    r3 = 2
                    r1[r3] = r2
                    int[] r3 = new int[r8]
                    r5 = 3
                    r1[r5] = r3
                    int[] r3 = (int[]) r3
                    r5 = 0
                    r3[r5] = r5
                    int[] r2 = (int[]) r2
                    r2[r5] = r4
                    r2 = 0
                    r1[r5] = r2
                    int r2 = android.os.Process.myUid()
                    r3 = -626356533(0xffffffffdaaa8ecb, float:-2.40038743E16)
                    r4 = r2 | r3
                    int r4 = ~r4
                    r5 = 880191916(0x3476a9ac, float:2.2972262E-7)
                    r4 = r4 | r5
                    int r4 = r4 * 191
                    r5 = 265890647(0xfd92b57, float:2.1414546E-29)
                    int r4 = r4 + r5
                    int r2 = ~r2
                    r2 = r2 | r3
                    int r2 = ~r2
                    r3 = 609493284(0x24542124, float:4.5998243E-17)
                    r2 = r2 | r3
                    r3 = 191(0xbf, float:2.68E-43)
                    r5 = 16
                    int r2 = android.support.v4.media.session.h.k(r2, r3, r4, r5)
                    int r3 = com.facetec.sdk.op.d()
                    int r4 = r2 * 522
                    r5 = 392650760(0x17676008, float:7.4761334E-25)
                    r6 = r4 & r5
                    r4 = r4 | r5
                    int r6 = r6 + r4
                    int r4 = ~r3
                    r5 = -1198390209(0xffffffffb892043f, float:-6.9626134E-5)
                    r7 = r4 ^ r5
                    r4 = r4 & r5
                    r4 = r4 | r7
                    int r4 = ~r4
                    r4 = r4 | r2
                    int r4 = r4 * -1042
                    int r4 = -r4
                    int r4 = -r4
                    r7 = r6 & r4
                    r4 = r4 | r6
                    int r7 = r7 + r4
                    r4 = r3 ^ r5
                    r6 = r3 & r5
                    r4 = r4 | r6
                    int r4 = r4 * 521
                    int r4 = r4 + r7
                    int r5 = ~r2
                    r6 = 1198390208(0x476dfbc0, float:60923.75)
                    r7 = r5 ^ r6
                    r6 = r6 & r5
                    r6 = r6 | r7
                    int r6 = ~r6
                    r7 = r5 ^ r3
                    r5 = r5 & r3
                    r5 = r5 | r7
                    int r5 = ~r5
                    r7 = r6 ^ r5
                    r5 = r5 & r6
                    r5 = r5 | r7
                    int r3 = ~r3
                    r6 = r3 ^ r2
                    r2 = r2 & r3
                    r2 = r2 | r6
                    r3 = -1198390209(0xffffffffb892043f, float:-6.9626134E-5)
                    r6 = r2 ^ r3
                    r2 = r2 & r3
                    r2 = r2 | r6
                    int r2 = ~r2
                    r3 = r5 ^ r2
                    r2 = r2 & r5
                    r2 = r2 | r3
                    int r2 = r2 * 521
                    int r2 = ~r2
                    int r4 = r4 - r2
                    r2 = 1
                    int r4 = r4 - r2
                    int r2 = r4 << 13
                    int r3 = ~r2
                    r3 = r3 & r4
                    int r4 = ~r4
                    r2 = r2 & r4
                    r2 = r2 | r3
                    int r3 = r2 >>> 17
                    r2 = r2 ^ r3
                    r3 = 5
                    int r3 = r2 << 5
                    r4 = r2 & r3
                    int r4 = ~r4
                    r2 = r2 | r3
                    r2 = r2 & r4
                    r4 = 1
                    r3 = r1[r4]
                    int[] r3 = (int[]) r3
                    r6 = 0
                    r3[r6] = r2
                    return r1
                L_0x2e40:
                    r4 = 1
                    r6 = 0
                    long[] r7 = new long[r4]
                    r8 = 472001035(0x1c222a0b, double:2.33199496E-315)
                    r7[r6] = r8
                    long r8 = android.os.SystemClock.elapsedRealtimeNanos()
                    java.lang.String r51 = "잇䆙㴂혿"
                    java.lang.String r53 = "ﶌ픢ꋴ貤"
                    java.lang.String r54 = "젏㮹ꫛ緦ᓈ겺뀑☟媻Ӥ솘褘ﻌ쥃娑㙆觤?ಜᐢ"
                    r10 = 0
                    int r4 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
                    r6 = -1
                    int r50 = r4 + -1
                    int r4 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
                    r6 = 24
                    int r4 = r4 >> r6
                    char r4 = (char) r4
                    r6 = 1
                    java.lang.Object[] r8 = new java.lang.Object[r6]
                    r52 = r4
                    r55 = r8
                    m(r50, r51, r52, r53, r54, r55)
                    r4 = 0
                    r6 = r8[r4]
                    java.lang.String r6 = (java.lang.String) r6
                    java.io.BufferedInputStream r4 = new java.io.BufferedInputStream     // Catch:{ IOException -> 0x2f2b, all -> 0x2f27 }
                    java.io.FileInputStream r8 = new java.io.FileInputStream     // Catch:{ IOException -> 0x2f2b, all -> 0x2f27 }
                    r8.<init>(r6)     // Catch:{ IOException -> 0x2f2b, all -> 0x2f27 }
                    r4.<init>(r8)     // Catch:{ IOException -> 0x2f2b, all -> 0x2f27 }
                    r8 = 0
                L_0x2e7d:
                    int r6 = r4.read()     // Catch:{ IOException -> 0x2f17, all -> 0x2f13 }
                    r10 = -1
                    if (r6 == r10) goto L_0x2f21
                    r10 = 5
                    long r8 = r8 << r10
                    long r10 = (long) r6
                    long r8 = r8 ^ r10
                    r10 = 1073741823(0x3fffffff, double:5.304989472E-315)
                    long r8 = r8 & r10
                    r6 = 0
                L_0x2e8d:
                    r10 = 1
                    if (r6 >= r10) goto L_0x2e7d
                    com.facetec.sdk.FaceTecIDScanCustomization.c()
                    com.facetec.sdk.fa.AnonymousClass3.c()
                    r10 = r7[r6]     // Catch:{ IOException -> 0x2f17, all -> 0x2f13 }
                    int r12 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
                    if (r12 != 0) goto L_0x2f19
                    int r7 = com.facetec.sdk.qc.b.AnonymousClass4.d()
                    r8 = 360894119(0x1582cea7, float:5.283262E-26)
                    r9 = r8 ^ r7
                    r7 = r7 & r8
                    r7 = r7 | r9
                    int r8 = ~r7
                    r9 = 276955649(0x10820201, float:5.1279046E-29)
                    r10 = r9 ^ r8
                    r8 = r8 & r9
                    r8 = r8 | r10
                    int r8 = r8 * -196
                    int r8 = ~r8
                    r9 = -341805512(0xffffffffeba07638, float:-3.879728E26)
                    int r9 = r9 - r8
                    r8 = 83938470(0x500cca6, float:6.056119E-36)
                    int r7 = ~r7
                    r7 = r7 | r8
                    int r7 = r7 * 196
                    int r7 = -r7
                    int r7 = -r7
                    r8 = r9 & r7
                    r7 = r7 | r9
                    int r8 = r8 + r7
                    int r7 = com.facetec.sdk.FaceTecIDScanCustomization.c()
                    int r9 = ~r7
                    r10 = 47741527(0x2d87a57, float:3.1808567E-37)
                    r11 = r10 ^ r9
                    r12 = r10 & r9
                    r11 = r11 | r12
                    int r11 = ~r11
                    r12 = -379969798(0xffffffffe95a1efa, float:-1.6480757E25)
                    r13 = r12 | r7
                    int r13 = ~r13
                    r11 = r11 | r13
                    int r11 = r11 * 217
                    r13 = -1271852384(0xffffffffb43112a0, float:-1.6491185E-7)
                    int r11 = r11 + r13
                    r7 = r7 | r10
                    int r7 = ~r7
                    r10 = 338002176(0x14258100, float:8.355812E-27)
                    r13 = r10 ^ r7
                    r7 = r7 & r10
                    r7 = r7 | r13
                    int r7 = r7 * 217
                    r10 = r11 & r7
                    r7 = r7 | r11
                    int r10 = r10 + r7
                    r7 = r12 ^ r9
                    r9 = r9 & r12
                    r7 = r7 | r9
                    int r7 = ~r7
                    r9 = -47741528(0xfffffffffd2785a8, float:-1.3917191E37)
                    r11 = r9 ^ r7
                    r7 = r7 & r9
                    r7 = r7 | r11
                    int r7 = r7 * 217
                    r9 = r10 ^ r7
                    r7 = r7 & r10
                    r10 = 1
                    int r7 = r7 << r10
                    int r9 = r9 + r7
                    if (r8 > r9) goto L_0x2f05
                    r7 = 0
                    goto L_0x2f06
                L_0x2f05:
                    r7 = 1
                L_0x2f06:
                    if (r7 == 0) goto L_0x2f10
                    r10 = -1
                    int r6 = r6 - r10
                L_0x2f0a:
                    r4.close()     // Catch:{ Exception -> 0x2f0e }
                    goto L_0x2f38
                L_0x2f0e:
                    goto L_0x2f38
                L_0x2f10:
                    r7 = 0
                    int r6 = r6 / r7
                    goto L_0x2f0a
                L_0x2f13:
                    r0 = move-exception
                    r2 = r0
                    r1 = r4
                    goto L_0x2f2d
                L_0x2f17:
                    goto L_0x2f34
                L_0x2f19:
                    r10 = -1
                    r11 = 1
                    r12 = r6 & 1
                    r6 = r6 | r11
                    int r6 = r6 + r12
                    goto L_0x2e8d
                L_0x2f21:
                    r4.close()     // Catch:{ Exception -> 0x2f25 }
                    goto L_0x2f37
                L_0x2f25:
                    goto L_0x2f37
                L_0x2f27:
                    r0 = move-exception
                    r2 = r0
                    r1 = 0
                    goto L_0x2f2d
                L_0x2f2b:
                    goto L_0x2f33
                L_0x2f2d:
                    if (r1 == 0) goto L_0x2f32
                    r1.close()     // Catch:{ Exception -> 0x2f32 }
                L_0x2f32:
                    throw r2
                L_0x2f33:
                    r4 = 0
                L_0x2f34:
                    if (r4 == 0) goto L_0x2f37
                    goto L_0x2f21
                L_0x2f37:
                    r6 = 0
                L_0x2f38:
                    if (r6 == 0) goto L_0x2f3d
                    r4 = 1
                L_0x2f3b:
                    r6 = 1
                    goto L_0x2f3f
                L_0x2f3d:
                    r4 = 0
                    goto L_0x2f3b
                L_0x2f3f:
                    if (r4 == r6) goto L_0x42e7
                    r4 = -2135537705(0xffffffff80b647d7, float:-1.6739832E-38)
                    java.lang.Object r4 = com.facetec.sdk.jf.c((int) r4)     // Catch:{ all -> 0x0056 }
                    if (r4 != 0) goto L_0x2f81
                    r6 = 48
                    r7 = 0
                    int r4 = android.text.TextUtils.lastIndexOf(r3, r6, r7)     // Catch:{ all -> 0x0056 }
                    int r8 = 23 - r4
                    int r4 = android.text.TextUtils.getOffsetAfter(r3, r7)     // Catch:{ all -> 0x0056 }
                    char r9 = (char) r4     // Catch:{ all -> 0x0056 }
                    long r6 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x0056 }
                    r10 = -1
                    int r4 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
                    int r10 = 1805 - r4
                    byte[] r4 = $$a     // Catch:{ all -> 0x0056 }
                    int r4 = r4.length     // Catch:{ all -> 0x0056 }
                    byte r4 = (byte) r4     // Catch:{ all -> 0x0056 }
                    r6 = 4
                    int r7 = r4 + -4
                    byte r6 = (byte) r7     // Catch:{ all -> 0x0056 }
                    byte r7 = (byte) r6     // Catch:{ all -> 0x0056 }
                    r11 = 1
                    java.lang.Object[] r12 = new java.lang.Object[r11]     // Catch:{ all -> 0x0056 }
                    k(r4, r6, r7, r12)     // Catch:{ all -> 0x0056 }
                    r4 = 0
                    r6 = r12[r4]     // Catch:{ all -> 0x0056 }
                    r13 = r6
                    java.lang.String r13 = (java.lang.String) r13     // Catch:{ all -> 0x0056 }
                    java.lang.Class[] r14 = new java.lang.Class[r4]     // Catch:{ all -> 0x0056 }
                    r11 = 1345127417(0x502d03f9, float:1.16108749E10)
                    r12 = 0
                    java.lang.Object r4 = com.facetec.sdk.jf.c(r8, r9, r10, r11, r12, r13, r14)     // Catch:{ all -> 0x0056 }
                L_0x2f81:
                    java.lang.reflect.Method r4 = (java.lang.reflect.Method) r4     // Catch:{ all -> 0x0056 }
                    r6 = 0
                    java.lang.Object r4 = r4.invoke(r6, r6)     // Catch:{ all -> 0x0056 }
                    java.lang.Long r4 = (java.lang.Long) r4     // Catch:{ all -> 0x0056 }
                    long r6 = r4.longValue()     // Catch:{ all -> 0x0056 }
                    r4 = 757571464(0x2d279f88, float:9.528274E-12)
                    long r8 = (long) r4
                    long r10 = android.os.SystemClock.uptimeMillis()
                    int r4 = (int) r10
                    r10 = -518(0xfffffffffffffdfa, float:NaN)
                    long r10 = (long) r10
                    long r12 = r10 * r8
                    long r10 = r10 * r6
                    long r10 = r10 + r12
                    r12 = 519(0x207, float:7.27E-43)
                    long r12 = (long) r12
                    long r30 = r8 ^ r1
                    r36 = r6
                    long r5 = (long) r4
                    long r44 = r5 ^ r1
                    long r30 = r30 | r44
                    long r44 = r30 ^ r1
                    long r44 = r36 | r44
                    long r44 = r44 * r12
                    long r44 = r44 + r10
                    r4 = -519(0xfffffffffffffdf9, float:NaN)
                    long r10 = (long) r4
                    long r30 = r30 | r36
                    long r30 = r30 ^ r1
                    long r46 = r8 | r36
                    long r46 = r46 | r5
                    long r46 = r46 ^ r1
                    long r30 = r30 | r46
                    long r10 = r10 * r30
                    long r10 = r10 + r44
                    long r4 = r36 | r5
                    long r4 = r4 ^ r1
                    long r4 = r4 | r8
                    long r12 = r12 * r4
                    long r12 = r12 + r10
                    r4 = 1200736403(0x4791c893, float:74641.15)
                    long r4 = (long) r4
                    long r12 = r12 + r4
                    r4 = 32
                    long r5 = r12 >> r4
                    int r4 = (int) r5
                    long r5 = android.os.SystemClock.elapsedRealtime()
                    int r6 = (int) r5
                    r5 = 1004488183(0x3bdf45f7, float:0.0068137604)
                    r5 = r5 | r6
                    int r5 = ~r5
                    r7 = 1853252701(0x6e76645d, float:1.9063661E28)
                    r5 = r5 | r7
                    int r5 = r5 * -948
                    r7 = -1387862174(0xffffffffad46e762, float:-1.1306374E-11)
                    int r5 = r5 + r7
                    r7 = 2147444223(0x7fff65ff, float:NaN)
                    int r6 = ~r6
                    r6 = r6 | r7
                    int r6 = ~r6
                    r7 = -948(0xfffffffffffffc4c, float:NaN)
                    r8 = -1190568276(0xffffffffb9095eac, float:-1.3100606E-4)
                    int r5 = android.support.v4.media.session.h.k(r6, r7, r5, r8)
                    r4 = r4 & r5
                    int r5 = (int) r12
                    int r6 = java.lang.Thread.activeCount()
                    int r7 = ~r6
                    r8 = 711331072(0x2a660d00, float:2.0432614E-13)
                    r7 = r7 | r8
                    int r7 = r7 * 1324
                    r8 = 818885255(0x30cf3287, float:1.5075593E-9)
                    int r7 = r7 + r8
                    r8 = 2120621332(0x7e661d14, float:7.6468355E37)
                    r8 = r8 | r6
                    int r8 = ~r8
                    r9 = 737119553(0x2bef8d41, float:1.7021177E-12)
                    r6 = r6 | r9
                    int r6 = ~r6
                    r6 = r6 | r8
                    r8 = -1324(0xfffffffffffffad4, float:NaN)
                    r9 = 834354126(0x31bb3bce, float:5.4492153E-9)
                    int r6 = android.support.v4.media.session.h.k(r6, r8, r7, r9)
                    r5 = r5 & r6
                    r4 = r4 | r5
                    if (r4 == 0) goto L_0x3032
                    int r4 = f11099g
                    r5 = r4 ^ 17
                    r4 = r4 & 17
                    r6 = 1
                    int r4 = r4 << r6
                    int r5 = r5 + r4
                    int r5 = r5 % 128
                    f11100i = r5
                    r4 = 1
                    goto L_0x3033
                L_0x3032:
                    r4 = 0
                L_0x3033:
                    if (r4 == 0) goto L_0x3038
                    r4 = 95
                    goto L_0x303a
                L_0x3038:
                    r4 = 20
                L_0x303a:
                    r5 = 20
                    if (r4 == r5) goto L_0x3151
                    r4 = 4
                    java.lang.Object[] r6 = new java.lang.Object[r4]
                    r4 = 1
                    int[] r5 = new int[r4]
                    r6[r4] = r5
                    int[] r5 = new int[r4]
                    r7 = 2
                    r6[r7] = r5
                    int[] r7 = new int[r4]
                    r4 = 3
                    r6[r4] = r7
                    int[] r7 = (int[]) r7
                    r4 = 0
                    r7[r4] = r4
                    int[] r5 = (int[]) r5
                    r7 = 264(0x108, float:3.7E-43)
                    r5[r4] = r7
                    r5 = 0
                    r6[r4] = r5
                    java.lang.Thread r4 = java.lang.Thread.currentThread()
                    int r4 = r4.getPriority()
                    int r5 = ~r4
                    r7 = -385228878(0xffffffffe909dfb2, float:-1.041745E25)
                    r7 = r7 | r5
                    int r7 = ~r7
                    r8 = 270663688(0x10220008, float:3.194889E-29)
                    r7 = r7 | r8
                    r8 = -16828305(0xfffffffffeff386f, float:-1.6962308E38)
                    r4 = r4 | r8
                    int r4 = ~r4
                    r7 = r7 | r4
                    int r7 = r7 * -502
                    r8 = -1311946713(0xffffffffb1cd4827, float:-5.974488E-9)
                    int r7 = r7 + r8
                    r8 = -114565190(0xfffffffff92bdfba, float:-5.577628E34)
                    r5 = r5 | r8
                    int r5 = ~r5
                    r4 = r4 | r5
                    int r4 = r4 * 502
                    int r4 = r4 + r7
                    int r5 = com.facetec.sdk.ps.a.b()
                    int r7 = r4 * -575
                    int r7 = r7 + -9200
                    int r8 = ~r4
                    r9 = -17
                    r10 = r9 ^ r8
                    r11 = r9 & r8
                    r9 = r10 | r11
                    int r9 = ~r9
                    r10 = r8 ^ r5
                    r11 = r8 & r5
                    r10 = r10 | r11
                    int r10 = ~r10
                    r11 = r9 ^ r10
                    r9 = r9 & r10
                    r9 = r9 | r11
                    int r9 = r9 * 576
                    int r9 = ~r9
                    int r7 = r7 - r9
                    r9 = 1
                    int r7 = r7 - r9
                    r9 = -17
                    r10 = r9 ^ r4
                    r4 = r4 & r9
                    r4 = r4 | r10
                    int r4 = ~r4
                    int r5 = ~r5
                    r9 = r8 ^ r5
                    r5 = r5 & r8
                    r5 = r5 | r9
                    r9 = 16
                    r10 = r5 ^ 16
                    r11 = r5 & 16
                    r9 = r10 | r11
                    int r9 = ~r9
                    r10 = r4 ^ r9
                    r4 = r4 & r9
                    r4 = r4 | r10
                    int r4 = r4 * 576
                    r9 = r7 & r4
                    r4 = r4 | r7
                    int r9 = r9 + r4
                    r4 = -17
                    r7 = r4 ^ r8
                    r4 = r4 & r8
                    r4 = r4 | r7
                    int r4 = ~r4
                    int r4 = r4 * 576
                    int r4 = -r4
                    int r4 = -r4
                    r7 = r9 | r4
                    r8 = 1
                    int r7 = r7 << r8
                    r4 = r4 ^ r9
                    int r7 = r7 - r4
                    int r4 = com.facetec.sdk.qc.b.AnonymousClass4.d()
                    int r8 = r7 * -716
                    r9 = -1703031515(0xffffffff9a7dcd25, float:-5.2484888E-23)
                    int r8 = r8 + r9
                    int r9 = ~r7
                    r10 = -1198390209(0xffffffffb892043f, float:-6.9626134E-5)
                    r11 = r9 ^ r10
                    r12 = r9 & r10
                    r11 = r11 | r12
                    int r11 = r11 * -1434
                    int r11 = r11 + r8
                    int r8 = ~r4
                    r12 = r8 ^ r10
                    r13 = r8 & r10
                    r12 = r12 | r13
                    int r12 = ~r12
                    r13 = r7 ^ r10
                    r14 = r7 & r10
                    r10 = r13 | r14
                    int r10 = ~r10
                    r10 = r10 | r12
                    r12 = 1198390208(0x476dfbc0, float:60923.75)
                    r9 = r9 | r12
                    r12 = r9 ^ r4
                    r9 = r9 & r4
                    r9 = r9 | r12
                    int r9 = ~r9
                    r9 = r9 | r10
                    int r9 = r9 * 717
                    int r9 = -r9
                    int r9 = -r9
                    r10 = r11 ^ r9
                    r9 = r9 & r11
                    r11 = 1
                    int r9 = r9 << r11
                    int r10 = r10 + r9
                    int r9 = ~r7
                    r11 = 1198390208(0x476dfbc0, float:60923.75)
                    r12 = r9 ^ r11
                    r9 = r9 & r11
                    r9 = r9 | r12
                    r11 = r9 ^ r8
                    r8 = r8 & r9
                    r8 = r8 | r11
                    int r8 = ~r8
                    r9 = -1198390209(0xffffffffb892043f, float:-6.9626134E-5)
                    r7 = r7 | r9
                    int r7 = ~r7
                    r7 = r7 | r8
                    r8 = r4 ^ r9
                    r4 = r4 & r9
                    r4 = r4 | r8
                    int r4 = ~r4
                    r8 = r7 ^ r4
                    r4 = r4 & r7
                    r4 = r4 | r8
                    int r4 = r4 * 717
                    int r4 = -r4
                    int r4 = -r4
                    int r4 = ~r4
                    int r10 = r10 - r4
                    r4 = 1
                    int r10 = r10 - r4
                    int r4 = r10 << 13
                    int r7 = ~r4
                    r7 = r7 & r10
                    int r8 = ~r10
                    r4 = r4 & r8
                    r4 = r4 | r7
                    int r7 = r4 >>> 17
                    r4 = r4 ^ r7
                    r7 = 5
                    int r8 = r4 << 5
                    r7 = r4 & r8
                    int r7 = ~r7
                    r4 = r4 | r8
                    r4 = r4 & r7
                    r7 = 1
                    r8 = r6[r7]
                    int[] r8 = (int[]) r8
                    r7 = 0
                    r8[r7] = r4
                L_0x314e:
                    r4 = 3
                    goto L_0x37b2
                L_0x3151:
                    r7 = 0
                    r4 = -49596118(0xfffffffffd0b392a, float:-1.1566219E37)
                    java.lang.Object r4 = com.facetec.sdk.jf.c((int) r4)     // Catch:{ all -> 0x0056 }
                    if (r4 != 0) goto L_0x3189
                    r6 = 48
                    int r4 = android.text.TextUtils.lastIndexOf(r3, r6, r7)     // Catch:{ all -> 0x0056 }
                    int r8 = r4 + 25
                    int r4 = android.text.TextUtils.getCapsMode(r3, r7, r7)     // Catch:{ all -> 0x0056 }
                    char r9 = (char) r4     // Catch:{ all -> 0x0056 }
                    int r4 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x0056 }
                    r5 = 16
                    int r4 = r4 >> r5
                    int r10 = 855 - r4
                    byte r4 = (byte) r7     // Catch:{ all -> 0x0056 }
                    byte r6 = (byte) r4     // Catch:{ all -> 0x0056 }
                    byte r11 = (byte) r6     // Catch:{ all -> 0x0056 }
                    r12 = 1
                    java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ all -> 0x0056 }
                    k(r4, r6, r11, r13)     // Catch:{ all -> 0x0056 }
                    r4 = r13[r7]     // Catch:{ all -> 0x0056 }
                    r13 = r4
                    java.lang.String r13 = (java.lang.String) r13     // Catch:{ all -> 0x0056 }
                    java.lang.Class[] r14 = new java.lang.Class[r7]     // Catch:{ all -> 0x0056 }
                    r11 = 764443908(0x2d907d04, float:1.6426423E-11)
                    r12 = 0
                    java.lang.Object r4 = com.facetec.sdk.jf.c(r8, r9, r10, r11, r12, r13, r14)     // Catch:{ all -> 0x0056 }
                L_0x3189:
                    java.lang.reflect.Method r4 = (java.lang.reflect.Method) r4     // Catch:{ all -> 0x0056 }
                    r6 = 0
                    java.lang.Object r4 = r4.invoke(r6, r6)     // Catch:{ all -> 0x0056 }
                    java.lang.Long r4 = (java.lang.Long) r4     // Catch:{ all -> 0x0056 }
                    long r6 = r4.longValue()     // Catch:{ all -> 0x0056 }
                    r4 = 481056246(0x1cac55f6, float:1.1404226E-21)
                    long r8 = (long) r4
                    long r10 = android.os.SystemClock.uptimeMillis()
                    int r4 = (int) r10
                    r10 = 881(0x371, float:1.235E-42)
                    long r10 = (long) r10
                    long r12 = r10 * r8
                    long r10 = r10 * r6
                    long r10 = r10 + r12
                    r12 = -880(0xfffffffffffffc90, float:NaN)
                    long r12 = (long) r12
                    long r30 = r8 ^ r1
                    long r36 = r6 ^ r1
                    long r44 = r30 | r36
                    long r44 = r44 ^ r1
                    r46 = r6
                    long r5 = (long) r4
                    long r50 = r30 | r5
                    long r50 = r50 ^ r1
                    long r44 = r44 | r50
                    long r36 = r36 | r5
                    long r36 = r36 ^ r1
                    long r36 = r44 | r36
                    long r36 = r36 * r12
                    long r36 = r36 + r10
                    long r10 = r5 ^ r1
                    long r10 = r30 | r10
                    long r10 = r10 ^ r1
                    long r10 = r46 | r10
                    long r4 = r8 | r5
                    long r4 = r4 ^ r1
                    long r6 = r10 | r4
                    long r12 = r12 * r6
                    long r12 = r12 + r36
                    r6 = 880(0x370, float:1.233E-42)
                    long r6 = (long) r6
                    long r6 = r6 * r4
                    long r6 = r6 + r12
                    r4 = 1323013120(0x4edb9400, float:1.84195482E9)
                    long r4 = (long) r4
                    long r6 = r6 + r4
                    r4 = 32
                    long r8 = r6 >> r4
                    int r4 = (int) r8
                    int r5 = android.os.Process.myPid()
                    r8 = -1518005980(0xffffffffa5851124, float:-2.3083437E-16)
                    r8 = r8 | r5
                    int r8 = r8 * 614
                    r9 = 698131970(0x299ca602, float:6.9565894E-14)
                    int r8 = r8 + r9
                    int r5 = ~r5
                    r9 = -1494463080(0xffffffffa6ec4d98, float:-1.6396821E-15)
                    r9 = r9 | r5
                    int r9 = ~r9
                    r10 = 16846884(0x1011024, float:2.3705138E-38)
                    r9 = r9 | r10
                    r10 = -57236669(0xfffffffffc96a343, float:-6.257247E36)
                    r10 = r10 | r5
                    int r10 = ~r10
                    r9 = r9 | r10
                    int r9 = r9 * -1228
                    int r9 = r9 + r8
                    r8 = -1477616196(0xffffffffa7ed5dbc, float:-6.588234E-15)
                    r8 = r8 | r5
                    int r8 = ~r8
                    r10 = -40389785(0xfffffffffd97b367, float:-2.5205617E37)
                    r5 = r5 | r10
                    int r5 = ~r5
                    r5 = r5 | r8
                    int r5 = r5 * 614
                    int r5 = r5 + r9
                    r4 = r4 & r5
                    int r5 = (int) r6
                    int r6 = android.support.v4.media.session.h.h()
                    r7 = -76152931(0xfffffffffb75ff9d, float:-1.2772972E36)
                    r7 = r7 | r6
                    int r7 = ~r7
                    int r8 = ~r6
                    r9 = -1513379341(0xffffffffa5cba9f3, float:-3.5330049E-16)
                    r8 = r8 | r9
                    int r8 = ~r8
                    r7 = r7 | r8
                    int r7 = r7 * -318
                    r8 = 1981148663(0x7615edf7, float:7.602331E32)
                    int r7 = r7 + r8
                    r8 = 613124451(0x248b8963, float:6.051438E-17)
                    r8 = r8 | r6
                    int r8 = ~r8
                    r9 = -2126503792(0xffffffff81402090, float:-3.5288193E-38)
                    r8 = r8 | r9
                    int r8 = r8 * -318
                    int r8 = r8 + r7
                    r7 = -613124452(0xffffffffdb74769c, float:-6.8810307E16)
                    r6 = r6 | r7
                    int r6 = ~r6
                    r7 = 2050350861(0x7a35df0d, float:2.3608243E35)
                    r6 = r6 | r7
                    int r6 = r6 * 318
                    int r6 = r6 + r8
                    r5 = r5 & r6
                    r6 = r4 ^ r5
                    r4 = r4 & r5
                    r4 = r4 | r6
                    if (r4 == 0) goto L_0x324e
                    r4 = 1
                L_0x324c:
                    r5 = 1
                    goto L_0x3250
                L_0x324e:
                    r4 = 0
                    goto L_0x324c
                L_0x3250:
                    if (r4 == r5) goto L_0x3254
                    r4 = 0
                    goto L_0x3256
                L_0x3254:
                    r4 = 281(0x119, float:3.94E-43)
                L_0x3256:
                    if (r4 == 0) goto L_0x32e7
                    r6 = 4
                    java.lang.Object[] r7 = new java.lang.Object[r6]
                    int[] r6 = new int[r5]
                    r7[r5] = r6
                    int[] r6 = new int[r5]
                    r8 = 2
                    r7[r8] = r6
                    int[] r8 = new int[r5]
                    r5 = 3
                    r7[r5] = r8
                    int[] r8 = (int[]) r8
                    r5 = 0
                    r8[r5] = r5
                    int[] r6 = (int[]) r6
                    r6[r5] = r4
                    r4 = 0
                    r7[r5] = r4
                    java.lang.Runtime r4 = java.lang.Runtime.getRuntime()
                    long r4 = r4.totalMemory()
                    int r5 = (int) r4
                    int r4 = ~r5
                    r6 = -187563424(0xfffffffff4d20260, float:-1.3310919E32)
                    r8 = r6 | r4
                    int r8 = ~r8
                    r9 = 52508824(0x3213898, float:4.7378614E-37)
                    r8 = r8 | r9
                    r9 = -66271961(0xfffffffffc0cc527, float:-2.923681E36)
                    r10 = r9 | r4
                    int r10 = ~r10
                    r8 = r8 | r10
                    int r8 = r8 * -1136
                    r10 = -1596555137(0xffffffffa0d6807f, float:-3.6338042E-19)
                    int r8 = r8 + r10
                    r6 = r6 | r5
                    int r6 = ~r6
                    r9 = r9 | r5
                    int r9 = ~r9
                    r6 = r6 | r9
                    r9 = 187563423(0xb2dfd9f, float:3.350939E-32)
                    r9 = r9 | r4
                    r10 = 201326559(0xbffffdf, float:9.860742E-32)
                    r10 = r10 | r4
                    int r10 = ~r10
                    r6 = r6 | r10
                    int r6 = r6 * -568
                    int r6 = r6 + r8
                    int r8 = ~r9
                    r9 = 66271960(0x3f33ad8, float:1.4295766E-36)
                    r4 = r4 | r9
                    int r4 = ~r4
                    r4 = r4 | r8
                    r8 = -52508825(0xfffffffffcdec767, float:-9.253874E36)
                    r5 = r5 | r8
                    int r5 = ~r5
                    r4 = r4 | r5
                    r5 = 568(0x238, float:7.96E-43)
                    r8 = -16
                    int r4 = android.support.v4.media.session.h.z(r4, r5, r6, r8)
                    int r4 = -r4
                    int r4 = -r4
                    r5 = -1198390209(0xffffffffb892043f, float:-6.9626134E-5)
                    r6 = r4 | r5
                    r8 = 1
                    int r6 = r6 << r8
                    r4 = r4 ^ r5
                    int r6 = r6 - r4
                    int r4 = r6 << 13
                    r5 = r6 & r4
                    int r5 = ~r5
                    r4 = r4 | r6
                    r4 = r4 & r5
                    int r5 = r4 >>> 17
                    r4 = r4 ^ r5
                    r5 = 5
                    int r6 = r4 << 5
                    r5 = r4 & r6
                    int r5 = ~r5
                    r4 = r4 | r6
                    r4 = r4 & r5
                    r5 = 1
                    r6 = r7[r5]
                    int[] r6 = (int[]) r6
                    r5 = 0
                    r6[r5] = r4
                    r6 = r7
                L_0x32e3:
                    r4 = 3
                    r7 = 0
                    goto L_0x37b2
                L_0x32e7:
                    r5 = 0
                    r4 = 651076159(0x26cea23f, float:1.4338098E-15)
                    java.lang.Object r4 = com.facetec.sdk.jf.c((int) r4)     // Catch:{ all -> 0x0056 }
                    if (r4 != 0) goto L_0x331c
                    int r4 = android.view.KeyEvent.getDeadChar(r5, r5)     // Catch:{ all -> 0x0056 }
                    int r6 = 23 - r4
                    int r4 = android.view.View.resolveSizeAndState(r5, r5, r5)     // Catch:{ all -> 0x0056 }
                    int r4 = 32492 - r4
                    char r7 = (char) r4     // Catch:{ all -> 0x0056 }
                    int r4 = android.view.KeyEvent.keyCodeFromString(r3)     // Catch:{ all -> 0x0056 }
                    int r8 = r4 + 2042
                    byte r4 = (byte) r5     // Catch:{ all -> 0x0056 }
                    byte r9 = (byte) r4     // Catch:{ all -> 0x0056 }
                    byte r10 = (byte) r9     // Catch:{ all -> 0x0056 }
                    r11 = 1
                    java.lang.Object[] r12 = new java.lang.Object[r11]     // Catch:{ all -> 0x0056 }
                    k(r4, r9, r10, r12)     // Catch:{ all -> 0x0056 }
                    r4 = r12[r5]     // Catch:{ all -> 0x0056 }
                    r11 = r4
                    java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x0056 }
                    java.lang.Class[] r12 = new java.lang.Class[r5]     // Catch:{ all -> 0x0056 }
                    r9 = -162142703(0xfffffffff655e611, float:-1.08459525E33)
                    r10 = 0
                    java.lang.Object r4 = com.facetec.sdk.jf.c(r6, r7, r8, r9, r10, r11, r12)     // Catch:{ all -> 0x0056 }
                L_0x331c:
                    java.lang.reflect.Method r4 = (java.lang.reflect.Method) r4     // Catch:{ all -> 0x0056 }
                    r5 = 0
                    java.lang.Object r4 = r4.invoke(r5, r5)     // Catch:{ all -> 0x0056 }
                    java.lang.Long r4 = (java.lang.Long) r4     // Catch:{ all -> 0x0056 }
                    long r4 = r4.longValue()     // Catch:{ all -> 0x0056 }
                    r6 = -1119824737(0xffffffffbd40d49f, float:-0.04707777)
                    long r6 = (long) r6
                    int r8 = android.support.v4.media.session.h.h()
                    r9 = -432(0xfffffffffffffe50, float:NaN)
                    long r9 = (long) r9
                    long r9 = r9 * r6
                    r11 = 434(0x1b2, float:6.08E-43)
                    long r11 = (long) r11
                    long r11 = r11 * r4
                    long r11 = r11 + r9
                    r9 = 433(0x1b1, float:6.07E-43)
                    long r9 = (long) r9
                    long r30 = r6 ^ r1
                    long r14 = (long) r8
                    long r44 = r14 ^ r1
                    long r44 = r30 | r44
                    long r44 = r44 | r4
                    long r44 = r44 ^ r1
                    long r44 = r44 * r9
                    long r44 = r44 + r11
                    r8 = -433(0xfffffffffffffe4f, float:NaN)
                    long r11 = (long) r8
                    long r46 = r4 ^ r1
                    long r46 = r46 | r14
                    long r46 = r46 ^ r1
                    long r46 = r30 | r46
                    long r11 = r11 * r46
                    long r11 = r11 + r44
                    long r14 = r30 | r14
                    long r14 = r14 ^ r1
                    long r4 = r4 | r6
                    long r4 = r4 ^ r1
                    long r4 = r4 | r14
                    long r9 = r9 * r4
                    long r9 = r9 + r11
                    r4 = 1927879145(0x72e919e9, float:9.2340903E30)
                    long r4 = (long) r4
                    long r9 = r9 + r4
                    r4 = 32
                    long r5 = r9 >> r4
                    int r4 = (int) r5
                    java.lang.Runtime r5 = java.lang.Runtime.getRuntime()
                    long r5 = r5.totalMemory()
                    int r6 = (int) r5
                    int r5 = ~r6
                    r7 = 1783324155(0x6a4b5dfb, float:6.146394E25)
                    r7 = r7 | r5
                    int r7 = ~r7
                    r8 = -1242189178(0xffffffffb5f5b286, float:-1.830588E-6)
                    r8 = r8 | r6
                    int r8 = ~r8
                    r7 = r7 | r8
                    int r7 = r7 * 520
                    r8 = -1982753606(0xffffffff89d194ba, float:-5.045478E-33)
                    int r7 = r7 + r8
                    r8 = 1242189177(0x4a0a4d79, float:2265950.2)
                    r8 = r8 | r5
                    int r8 = ~r8
                    r11 = -1615551708(0xffffffff9fb4a324, float:-7.650286E-20)
                    r6 = r6 | r11
                    int r6 = ~r6
                    r8 = r8 | r6
                    int r8 = r8 * -1040
                    int r8 = r8 + r7
                    r7 = 1615551707(0x604b5cdb, float:5.8615312E19)
                    r5 = r5 | r7
                    int r5 = ~r5
                    r7 = 541134978(0x20411082, float:1.6353198E-19)
                    r5 = r5 | r7
                    r5 = r5 | r6
                    int r5 = r5 * 520
                    int r5 = r5 + r8
                    r4 = r4 & r5
                    int r5 = (int) r9
                    int r6 = android.os.Process.myUid()
                    r7 = -118013103(0xfffffffff8f74351, float:-4.0120708E34)
                    r7 = r7 | r6
                    int r7 = ~r7
                    r8 = 17310724(0x1082404, float:2.5005095E-38)
                    r8 = r8 | r7
                    int r8 = r8 * -814
                    r9 = 87254563(0x5336623, float:8.435299E-36)
                    int r8 = r8 + r9
                    int r9 = ~r6
                    r10 = 1319213307(0x4ea198fb, float:1.35557875E9)
                    r9 = r9 | r10
                    int r9 = ~r9
                    r10 = 1218510929(0x48a10051, float:329730.53)
                    r9 = r9 | r10
                    r7 = r7 | r9
                    int r7 = r7 * 407
                    int r7 = r7 + r8
                    r8 = 118013102(0x708bcae, float:1.0286951E-34)
                    r8 = r8 | r6
                    int r8 = ~r8
                    r8 = r8 | r10
                    r9 = -1319213308(0xffffffffb15e6704, float:-3.236381E-9)
                    r6 = r6 | r9
                    int r6 = ~r6
                    r6 = r6 | r8
                    int r6 = r6 * 407
                    int r6 = r6 + r7
                    r5 = r5 & r6
                    r6 = r4 ^ r5
                    r4 = r4 & r5
                    r4 = r4 | r6
                    if (r4 == 0) goto L_0x33e1
                    r4 = 0
                    goto L_0x33e2
                L_0x33e1:
                    r4 = 1
                L_0x33e2:
                    if (r4 == 0) goto L_0x372e
                    r4 = 651075198(0x26ce9e7e, float:1.4337081E-15)
                    java.lang.Object r4 = com.facetec.sdk.jf.c((int) r4)     // Catch:{ all -> 0x0056 }
                    if (r4 != 0) goto L_0x3424
                    r5 = 0
                    int r4 = android.graphics.Color.green(r5)     // Catch:{ all -> 0x0056 }
                    int r6 = 23 - r4
                    int r4 = android.os.Process.myTid()     // Catch:{ all -> 0x0056 }
                    int r4 = r4 >> 22
                    int r4 = 32492 - r4
                    char r7 = (char) r4     // Catch:{ all -> 0x0056 }
                    r4 = 48
                    int r8 = android.text.TextUtils.lastIndexOf(r3, r4, r5, r5)     // Catch:{ all -> 0x0056 }
                    int r8 = 2041 - r8
                    int r4 = $$b     // Catch:{ all -> 0x0056 }
                    r5 = 7
                    r4 = r4 & r5
                    byte r4 = (byte) r4     // Catch:{ all -> 0x0056 }
                    r5 = 1
                    int r9 = r4 + -1
                    byte r9 = (byte) r9     // Catch:{ all -> 0x0056 }
                    byte r10 = (byte) r9     // Catch:{ all -> 0x0056 }
                    java.lang.Object[] r11 = new java.lang.Object[r5]     // Catch:{ all -> 0x0056 }
                    k(r4, r9, r10, r11)     // Catch:{ all -> 0x0056 }
                    r4 = 0
                    r5 = r11[r4]     // Catch:{ all -> 0x0056 }
                    r11 = r5
                    java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x0056 }
                    java.lang.Class[] r12 = new java.lang.Class[r4]     // Catch:{ all -> 0x0056 }
                    r9 = -162145712(0xfffffffff655da50, float:-1.0843624E33)
                    r10 = 0
                    java.lang.Object r4 = com.facetec.sdk.jf.c(r6, r7, r8, r9, r10, r11, r12)     // Catch:{ all -> 0x0056 }
                L_0x3424:
                    java.lang.reflect.Method r4 = (java.lang.reflect.Method) r4     // Catch:{ all -> 0x0056 }
                    r5 = 0
                    java.lang.Object r4 = r4.invoke(r5, r5)     // Catch:{ all -> 0x0056 }
                    java.lang.Long r4 = (java.lang.Long) r4     // Catch:{ all -> 0x0056 }
                    long r4 = r4.longValue()     // Catch:{ all -> 0x0056 }
                    r6 = 213248198(0xcb5e8c6, float:2.802756E-31)
                    long r6 = (long) r6
                    int r8 = java.lang.Thread.activeCount()
                    r9 = 69
                    long r9 = (long) r9
                    long r9 = r9 * r6
                    r11 = -67
                    long r11 = (long) r11
                    long r11 = r11 * r4
                    long r11 = r11 + r9
                    r9 = -68
                    long r9 = (long) r9
                    long r14 = r6 ^ r1
                    long r30 = r4 ^ r1
                    long r44 = r14 | r30
                    r46 = r14
                    long r13 = (long) r8
                    long r50 = r13 ^ r1
                    long r44 = r44 | r50
                    long r44 = r44 ^ r1
                    long r6 = r6 | r4
                    long r6 = r6 ^ r1
                    long r6 = r44 | r6
                    long r13 = r13 | r4
                    long r13 = r13 ^ r1
                    long r6 = r6 | r13
                    long r6 = r6 * r9
                    long r6 = r6 + r11
                    long r11 = r46 | r50
                    long r4 = r4 | r11
                    long r4 = r4 ^ r1
                    long r9 = r9 * r4
                    long r9 = r9 + r6
                    r4 = 68
                    long r4 = (long) r4
                    long r6 = r30 | r50
                    long r6 = r6 ^ r1
                    long r6 = r46 | r6
                    long r4 = r4 * r6
                    long r4 = r4 + r9
                    r6 = 579497967(0x228a6fef, float:3.752349E-18)
                    long r6 = (long) r6
                    long r4 = r4 + r6
                    r6 = 32
                    long r7 = r4 >> r6
                    int r6 = (int) r7
                    java.lang.Thread r7 = java.lang.Thread.currentThread()
                    long r7 = r7.getId()
                    int r8 = (int) r7
                    int r7 = ~r8
                    r9 = 840916719(0x321f5eef, float:9.2766035E-9)
                    r7 = r7 | r9
                    int r7 = ~r7
                    r10 = -866123520(0xffffffffcc600100, float:-5.872128E7)
                    r7 = r7 | r10
                    int r7 = r7 * 529
                    r10 = 1520786966(0x5aa55e16, float:2.32734099E16)
                    int r7 = r7 + r10
                    r8 = r8 | r9
                    int r8 = ~r8
                    r9 = -596309692(0xffffffffdc750944, float:-2.75886228E17)
                    r8 = r8 | r9
                    int r8 = r8 * 529
                    int r8 = r8 + r7
                    r6 = r6 & r8
                    int r5 = (int) r4
                    long r7 = android.os.SystemClock.elapsedRealtime()
                    int r4 = (int) r7
                    r7 = -846116416(0xffffffffcd9149c0, float:-3.046912E8)
                    r8 = r7 | r4
                    int r8 = ~r8
                    r9 = -591109995(0xffffffffdcc46095, float:-4.42202308E17)
                    r8 = r8 | r9
                    int r8 = r8 * 56
                    r10 = -297300339(0xffffffffee478e8d, float:-1.5439963E28)
                    int r8 = r8 + r10
                    int r4 = ~r4
                    r4 = r4 | r9
                    int r4 = ~r4
                    r4 = r4 | r7
                    int r4 = r4 * 56
                    int r4 = r4 + r8
                    r4 = r4 & r5
                    r5 = r6 ^ r4
                    r4 = r4 & r6
                    r4 = r4 | r5
                    if (r4 == 0) goto L_0x3535
                    r4 = 4
                    java.lang.Object[] r6 = new java.lang.Object[r4]
                    r4 = 1
                    int[] r5 = new int[r4]
                    r6[r4] = r5
                    int[] r5 = new int[r4]
                    r7 = 2
                    r6[r7] = r5
                    int[] r7 = new int[r4]
                    r4 = 3
                    r6[r4] = r7
                    int[] r7 = (int[]) r7
                    r4 = 0
                    r7[r4] = r4
                    int[] r5 = (int[]) r5
                    r7 = 266(0x10a, float:3.73E-43)
                    r5[r4] = r7
                    r5 = 0
                    r6[r4] = r5
                    int r4 = android.os.Process.myTid()
                    int r5 = ~r4
                    r7 = 759960436(0x2d4c1374, float:1.1600377E-11)
                    r7 = r7 | r5
                    int r7 = ~r7
                    r8 = 270616712(0x10214888, float:3.1807527E-29)
                    r7 = r7 | r8
                    r8 = -16781329(0xfffffffffeffefef, float:-1.7009947E38)
                    r4 = r4 | r8
                    int r4 = ~r4
                    r7 = r7 | r4
                    int r7 = r7 * -252
                    r8 = -270229929(0xffffffffefe49e57, float:-1.4150801E29)
                    int r7 = r7 + r8
                    r8 = 1030577148(0x3d6d5bfc, float:0.05794905)
                    r5 = r5 | r8
                    int r5 = ~r5
                    r4 = r4 | r5
                    int r4 = r4 * 252
                    int r4 = r4 + r7
                    r5 = 16
                    r7 = r4 ^ 16
                    r4 = r4 & r5
                    r8 = 1
                    int r4 = r4 << r8
                    int r7 = r7 + r4
                    r4 = -1198390209(0xffffffffb892043f, float:-6.9626134E-5)
                    r8 = r7 & r4
                    r7 = r7 | r4
                    int r8 = r8 + r7
                    int r4 = r8 << 13
                    int r7 = ~r4
                    r7 = r7 & r8
                    int r8 = ~r8
                    r4 = r4 & r8
                    r4 = r4 | r7
                    int r7 = r4 >>> 17
                    r8 = r4 & r7
                    int r8 = ~r8
                    r4 = r4 | r7
                    r4 = r4 & r8
                    r7 = 5
                    int r8 = r4 << 5
                    int r7 = ~r8
                    r7 = r7 & r4
                    int r4 = ~r4
                    r4 = r4 & r8
                    r4 = r4 | r7
                    r7 = 1
                    r8 = r6[r7]
                    int[] r8 = (int[]) r8
                    r7 = 0
                    r8[r7] = r4
                    goto L_0x314e
                L_0x3535:
                    r7 = 0
                    r4 = -2136815869(0xffffffff80a2c703, float:-1.4948742E-38)
                    java.lang.Object r4 = com.facetec.sdk.jf.c((int) r4)     // Catch:{ all -> 0x0056 }
                    if (r4 != 0) goto L_0x3578
                    int r4 = android.view.View.combineMeasuredStates(r7, r7)     // Catch:{ all -> 0x0056 }
                    r6 = 24
                    int r8 = r4 + 24
                    int r4 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x0056 }
                    r5 = 16
                    int r4 = r4 >> r5
                    r6 = 41501(0xa21d, float:5.8155E-41)
                    int r4 = r4 + r6
                    char r9 = (char) r4     // Catch:{ all -> 0x0056 }
                    int r4 = android.text.TextUtils.getCapsMode(r3, r7, r7)     // Catch:{ all -> 0x0056 }
                    int r10 = 1394 - r4
                    byte[] r4 = $$a     // Catch:{ all -> 0x0056 }
                    int r4 = r4.length     // Catch:{ all -> 0x0056 }
                    byte r4 = (byte) r4     // Catch:{ all -> 0x0056 }
                    r6 = 4
                    int r7 = r4 + -4
                    byte r6 = (byte) r7     // Catch:{ all -> 0x0056 }
                    byte r7 = (byte) r6     // Catch:{ all -> 0x0056 }
                    r11 = 1
                    java.lang.Object[] r12 = new java.lang.Object[r11]     // Catch:{ all -> 0x0056 }
                    k(r4, r6, r7, r12)     // Catch:{ all -> 0x0056 }
                    r4 = 0
                    r6 = r12[r4]     // Catch:{ all -> 0x0056 }
                    r13 = r6
                    java.lang.String r13 = (java.lang.String) r13     // Catch:{ all -> 0x0056 }
                    java.lang.Class[] r14 = new java.lang.Class[r4]     // Catch:{ all -> 0x0056 }
                    r11 = 1345946413(0x5039832d, float:1.24495268E10)
                    r12 = 0
                    java.lang.Object r4 = com.facetec.sdk.jf.c(r8, r9, r10, r11, r12, r13, r14)     // Catch:{ all -> 0x0056 }
                L_0x3578:
                    java.lang.reflect.Method r4 = (java.lang.reflect.Method) r4     // Catch:{ all -> 0x0056 }
                    r6 = 0
                    java.lang.Object r4 = r4.invoke(r6, r6)     // Catch:{ all -> 0x0056 }
                    java.lang.Long r4 = (java.lang.Long) r4     // Catch:{ all -> 0x0056 }
                    long r6 = r4.longValue()     // Catch:{ all -> 0x0056 }
                    r4 = -509807262(0xffffffffe19cf562, float:-3.6192172E20)
                    long r8 = (long) r4
                    java.lang.Runtime r4 = java.lang.Runtime.getRuntime()
                    long r10 = r4.freeMemory()
                    int r4 = (int) r10
                    r10 = -755(0xfffffffffffffd0d, float:NaN)
                    long r10 = (long) r10
                    long r12 = r10 * r8
                    long r10 = r10 * r6
                    long r10 = r10 + r12
                    r12 = 1512(0x5e8, float:2.119E-42)
                    long r12 = (long) r12
                    long r30 = r8 ^ r1
                    long r36 = r6 ^ r1
                    long r30 = r30 | r36
                    long r30 = r30 ^ r1
                    long r12 = r12 * r30
                    long r12 = r12 + r10
                    long r6 = r6 | r8
                    long r8 = (long) r4
                    long r10 = r6 | r8
                    long r10 = r10 ^ r1
                    long r10 = r30 | r10
                    long r10 = r10 * r22
                    long r10 = r10 + r12
                    r4 = 756(0x2f4, float:1.06E-42)
                    long r12 = (long) r4
                    long r8 = r8 ^ r1
                    long r6 = r6 | r8
                    long r12 = r12 * r6
                    long r12 = r12 + r10
                    r4 = 956410533(0x3901aaa5, float:1.2365969E-4)
                    long r6 = (long) r4
                    long r12 = r12 + r6
                    r4 = 32
                    long r6 = r12 >> r4
                    int r4 = (int) r6
                    java.lang.Thread r6 = java.lang.Thread.currentThread()
                    int r6 = r6.getPriority()
                    int r7 = ~r6
                    r8 = -1242056073(0xffffffffb5f7ba77, float:-1.8457202E-6)
                    r7 = r7 | r8
                    int r7 = ~r7
                    int r7 = r7 * 433
                    r8 = 1407714340(0x53e80424, float:1.99300376E12)
                    int r7 = r7 + r8
                    r8 = -98635811(0xfffffffffa1eefdd, float:-2.0631198E35)
                    r8 = r8 | r6
                    int r8 = ~r8
                    r9 = -1338590601(0xffffffffb036ba77, float:-6.6476197E-10)
                    r8 = r8 | r9
                    int r8 = r8 * -433
                    int r8 = r8 + r7
                    r6 = r6 | r9
                    int r6 = ~r6
                    r7 = -1340691883(0xffffffffb016aa55, float:-5.481174E-10)
                    r6 = r6 | r7
                    int r6 = r6 * 433
                    int r6 = r6 + r8
                    r4 = r4 & r6
                    int r6 = (int) r12
                    long r7 = android.os.SystemClock.elapsedRealtime()
                    int r8 = (int) r7
                    r7 = -1708024603(0xffffffff9a319ce5, float:-3.672948E-23)
                    r9 = r7 | r8
                    int r9 = r9 * 140
                    r10 = -674666211(0xffffffffd7c9691d, float:-4.42906591E14)
                    int r9 = r9 + r10
                    int r10 = ~r8
                    r7 = r7 | r10
                    int r7 = ~r7
                    r11 = 262416(0x40110, float:3.67723E-40)
                    r7 = r7 | r11
                    int r7 = r7 * -280
                    int r7 = r7 + r9
                    r9 = 270798192(0x10240d70, float:3.235365E-29)
                    r9 = r9 | r10
                    int r9 = ~r9
                    r10 = -1978560379(0xffffffff8a119085, float:-7.008677E-33)
                    r9 = r9 | r10
                    r10 = -262417(0xfffffffffffbfeef, float:NaN)
                    r8 = r8 | r10
                    int r8 = ~r8
                    r8 = r8 | r9
                    int r8 = r8 * 140
                    int r8 = r8 + r7
                    r6 = r6 & r8
                    r4 = r4 | r6
                    if (r4 == 0) goto L_0x3621
                    r4 = 0
                    goto L_0x3622
                L_0x3621:
                    r4 = 1
                L_0x3622:
                    if (r4 == 0) goto L_0x368d
                    r4 = 4
                    java.lang.Object[] r6 = new java.lang.Object[r4]
                    r4 = 1
                    int[] r7 = new int[r4]
                    r6[r4] = r7
                    int[] r7 = new int[r4]
                    r8 = 2
                    r6[r8] = r7
                    int[] r8 = new int[r4]
                    r4 = 3
                    r6[r4] = r8
                    int[] r8 = (int[]) r8
                    r4 = 0
                    r8[r4] = r4
                    int[] r7 = (int[]) r7
                    r7[r4] = r4
                    r7 = 0
                    r6[r4] = r7
                    int r4 = android.os.Process.myPid()
                    int r7 = ~r4
                    r8 = 732009443(0x2ba193e3, float:1.1480785E-12)
                    r8 = r8 | r7
                    int r8 = ~r8
                    r9 = -1067572204(0xffffffffc05e2414, float:-3.470952)
                    r9 = r9 | r8
                    int r9 = r9 * -712
                    r10 = 1891607743(0x70bfa4bf, float:4.7448642E29)
                    int r9 = r9 + r10
                    r10 = 1067572203(0x3fa1dbeb, float:1.2645239)
                    r7 = r7 | r10
                    int r7 = ~r7
                    r10 = -335562761(0xffffffffebffb7f7, float:-6.1828967E26)
                    r4 = r4 | r10
                    int r4 = ~r4
                    r4 = r4 | r7
                    int r4 = r4 * -712
                    int r4 = r4 + r9
                    r7 = 478174059(0x1c805b6b, float:8.49396E-22)
                    r7 = r7 | r8
                    int r7 = r7 * 712
                    int r7 = r7 + r4
                    int r4 = -r7
                    int r4 = -r4
                    r7 = -1198390209(0xffffffffb892043f, float:-6.9626134E-5)
                    r8 = r4 ^ r7
                    r4 = r4 & r7
                    r7 = 1
                    int r4 = r4 << r7
                    int r8 = r8 + r4
                    int r4 = r8 << 13
                    r4 = r4 ^ r8
                    int r8 = r4 >>> 17
                    r9 = r4 & r8
                    int r9 = ~r9
                    r4 = r4 | r8
                    r4 = r4 & r9
                    r8 = 5
                    int r9 = r4 << 5
                    r4 = r4 ^ r9
                    r8 = r6[r7]
                    int[] r8 = (int[]) r8
                    r9 = 0
                    r8[r9] = r4
                    goto L_0x32e3
                L_0x368d:
                    r4 = 4
                    r7 = 1
                    r9 = 0
                    java.lang.Object[] r6 = new java.lang.Object[r4]
                    int[] r4 = new int[r7]
                    r6[r7] = r4
                    int[] r4 = new int[r7]
                    r8 = 2
                    r6[r8] = r4
                    int[] r8 = new int[r7]
                    r7 = 3
                    r6[r7] = r8
                    int[] r8 = (int[]) r8
                    r8[r9] = r9
                    int[] r4 = (int[]) r4
                    r7 = 280(0x118, float:3.92E-43)
                    r4[r9] = r7
                    r4 = 0
                    r6[r9] = r4
                    java.lang.Thread r4 = java.lang.Thread.currentThread()
                    int r4 = r4.getPriority()
                    int r7 = ~r4
                    r8 = -145347178(0xfffffffff7562d96, float:-4.3440473E33)
                    r9 = r7 | r8
                    int r9 = ~r9
                    r10 = 136368136(0x820d008, float:4.839279E-34)
                    r9 = r9 | r10
                    r11 = -390203521(0xffffffffe8bdf77f, float:-7.176742E24)
                    r12 = r11 | r4
                    int r12 = ~r12
                    r9 = r9 | r12
                    int r9 = r9 * 717
                    r12 = -475630726(0xffffffffe3a6737a, float:-6.140961E21)
                    int r9 = r9 + r12
                    r7 = r7 | r11
                    int r7 = ~r7
                    r7 = r7 | r10
                    r4 = r4 | r8
                    int r4 = ~r4
                    r4 = r4 | r7
                    int r4 = r4 * 717
                    int r4 = r4 + r9
                    int r7 = com.facetec.sdk.fa.AnonymousClass3.c()
                    int r8 = r4 * -489
                    r9 = 7856(0x1eb0, float:1.1009E-41)
                    r10 = r9 & r8
                    r8 = r8 | r9
                    int r10 = r10 + r8
                    int r8 = ~r4
                    r9 = -17
                    r11 = r9 ^ r8
                    r9 = r9 & r8
                    r9 = r9 | r11
                    int r11 = ~r7
                    r9 = r9 | r11
                    int r9 = r9 * -490
                    r11 = r10 ^ r9
                    r9 = r9 & r10
                    r10 = 1
                    int r9 = r9 << r10
                    int r11 = r11 + r9
                    r5 = 16
                    r9 = r8 ^ 16
                    r8 = r8 & r5
                    r8 = r8 | r9
                    int r8 = ~r8
                    int r4 = ~r4
                    r9 = r4 ^ r7
                    r4 = r4 & r7
                    r4 = r4 | r9
                    int r4 = ~r4
                    r7 = r8 ^ r4
                    r4 = r4 & r8
                    r4 = r4 | r7
                    int r4 = r4 * 490
                    int r4 = -r4
                    int r4 = -r4
                    int r4 = ~r4
                    int r11 = r11 - r4
                    r4 = 1198398540(0x476e1c4c, float:60956.297)
                    int r11 = r11 - r4
                    int r4 = r11 << 13
                    int r7 = ~r4
                    r7 = r7 & r11
                    int r8 = ~r11
                    r4 = r4 & r8
                    r4 = r4 | r7
                    int r7 = r4 >>> 17
                    int r8 = ~r7
                    r8 = r8 & r4
                    int r4 = ~r4
                    r4 = r4 & r7
                    r4 = r4 | r8
                    r7 = 5
                    int r8 = r4 << 5
                    int r7 = ~r8
                    r7 = r7 & r4
                    int r4 = ~r4
                    r4 = r4 & r8
                    r4 = r4 | r7
                    r7 = 1
                    r8 = r6[r7]
                    int[] r8 = (int[]) r8
                    r7 = 0
                    r8[r7] = r4
                    goto L_0x314e
                L_0x372e:
                    int r4 = f11100i
                    r6 = r4 | 125(0x7d, float:1.75E-43)
                    r7 = 1
                    int r6 = r6 << r7
                    r4 = r4 ^ 125(0x7d, float:1.75E-43)
                    int r6 = r6 - r4
                    int r6 = r6 % 128
                    f11099g = r6
                    r4 = 4
                    java.lang.Object[] r6 = new java.lang.Object[r4]
                    int[] r4 = new int[r7]
                    r6[r7] = r4
                    int[] r4 = new int[r7]
                    r8 = 2
                    r6[r8] = r4
                    int[] r8 = new int[r7]
                    r7 = 3
                    r6[r7] = r8
                    int[] r8 = (int[]) r8
                    r7 = 0
                    r8[r7] = r7
                    int[] r4 = (int[]) r4
                    r8 = 268(0x10c, float:3.76E-43)
                    r4[r7] = r8
                    r4 = 0
                    r6[r7] = r4
                    int r4 = android.os.Process.myPid()
                    r7 = 556074119(0x21250487, float:5.5910166E-19)
                    r8 = r7 | r4
                    int r8 = ~r8
                    r9 = 272775288(0x10423878, float:3.8303256E-29)
                    r8 = r8 | r9
                    int r8 = r8 * 336
                    r9 = 559163999(0x21542a5f, float:7.188447E-19)
                    int r8 = r8 + r9
                    r9 = 809909503(0x30463cff, float:7.211866E-10)
                    r10 = r4 | r9
                    int r10 = ~r10
                    r11 = 18939904(0x1210000, float:2.957103E-38)
                    r10 = r10 | r11
                    int r10 = r10 * -168
                    int r10 = r10 + r8
                    int r4 = ~r4
                    r4 = r4 | r9
                    int r4 = ~r4
                    r4 = r4 | r7
                    int r4 = r4 * 168
                    int r4 = r4 + r10
                    r5 = 16
                    r7 = r4 | 16
                    r8 = 1
                    int r7 = r7 << r8
                    r4 = r4 ^ r5
                    int r7 = r7 - r4
                    int r4 = -r7
                    int r4 = -r4
                    r7 = -1198390209(0xffffffffb892043f, float:-6.9626134E-5)
                    r8 = r4 & r7
                    r4 = r4 | r7
                    int r8 = r8 + r4
                    int r4 = r8 << 13
                    r7 = r8 & r4
                    int r7 = ~r7
                    r4 = r4 | r8
                    r4 = r4 & r7
                    int r7 = r4 >>> 17
                    r8 = r4 & r7
                    int r8 = ~r8
                    r4 = r4 | r7
                    r4 = r4 & r8
                    r7 = 5
                    int r8 = r4 << 5
                    int r7 = ~r8
                    r7 = r7 & r4
                    int r4 = ~r4
                    r4 = r4 & r8
                    r4 = r4 | r7
                    r7 = 1
                    r8 = r6[r7]
                    int[] r8 = (int[]) r8
                    r7 = 0
                    r8[r7] = r4
                    goto L_0x314e
                L_0x37b2:
                    r8 = r6[r4]
                    int[] r8 = (int[]) r8
                    r4 = r8[r7]
                    r8 = 2
                    r9 = r6[r8]
                    int[] r9 = (int[]) r9
                    r9 = r9[r7]
                    if (r4 == r9) goto L_0x37c2
                    return r6
                L_0x37c2:
                    java.lang.Integer r4 = java.lang.Integer.valueOf(r8)     // Catch:{ all -> 0x0056 }
                    r6 = 1
                    java.lang.Object[] r8 = new java.lang.Object[r6]     // Catch:{ all -> 0x0056 }
                    r8[r7] = r4     // Catch:{ all -> 0x0056 }
                    r4 = -1061919337(0xffffffffc0b46597, float:-5.637401)
                    java.lang.Object r4 = com.facetec.sdk.jf.c((int) r4)     // Catch:{ all -> 0x0056 }
                    if (r4 != 0) goto L_0x3814
                    int r4 = android.view.View.resolveSize(r7, r7)     // Catch:{ all -> 0x0056 }
                    r6 = 24
                    int r50 = r4 + 24
                    float r4 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x0056 }
                    r6 = 0
                    int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                    r6 = 1
                    int r4 = 1 - r4
                    char r4 = (char) r4     // Catch:{ all -> 0x0056 }
                    int r9 = android.view.View.getDefaultSize(r7, r7)     // Catch:{ all -> 0x0056 }
                    int r7 = r9 + 1178
                    r9 = 3
                    byte r10 = (byte) r9     // Catch:{ all -> 0x0056 }
                    int r11 = r10 + -3
                    byte r9 = (byte) r11     // Catch:{ all -> 0x0056 }
                    byte r11 = (byte) r9     // Catch:{ all -> 0x0056 }
                    java.lang.Object[] r12 = new java.lang.Object[r6]     // Catch:{ all -> 0x0056 }
                    k(r10, r9, r11, r12)     // Catch:{ all -> 0x0056 }
                    r9 = 0
                    r10 = r12[r9]     // Catch:{ all -> 0x0056 }
                    r55 = r10
                    java.lang.String r55 = (java.lang.String) r55     // Catch:{ all -> 0x0056 }
                    java.lang.Class[] r10 = new java.lang.Class[r6]     // Catch:{ all -> 0x0056 }
                    java.lang.Class r6 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0056 }
                    r10[r9] = r6     // Catch:{ all -> 0x0056 }
                    r53 = 271524281(0x102f21b9, float:3.4538644E-29)
                    r54 = 0
                    r51 = r4
                    r52 = r7
                    r56 = r10
                    java.lang.Object r4 = com.facetec.sdk.jf.c(r50, r51, r52, r53, r54, r55, r56)     // Catch:{ all -> 0x0056 }
                L_0x3814:
                    java.lang.reflect.Method r4 = (java.lang.reflect.Method) r4     // Catch:{ all -> 0x0056 }
                    r6 = 0
                    java.lang.Object r4 = r4.invoke(r6, r8)     // Catch:{ all -> 0x0056 }
                    java.lang.Long r4 = (java.lang.Long) r4     // Catch:{ all -> 0x0056 }
                    long r6 = r4.longValue()     // Catch:{ all -> 0x0056 }
                    r4 = 835754764(0x31d09b0c, float:6.0712235E-9)
                    long r8 = (long) r4
                    int r4 = android.os.Process.myTid()
                    r10 = 868(0x364, float:1.216E-42)
                    long r10 = (long) r10
                    long r12 = r10 * r8
                    long r10 = r10 * r6
                    long r10 = r10 + r12
                    r12 = -867(0xfffffffffffffc9d, float:NaN)
                    long r12 = (long) r12
                    long r22 = r8 ^ r1
                    r36 = r6
                    long r5 = (long) r4
                    long r44 = r5 ^ r1
                    long r46 = r22 | r44
                    long r46 = r46 ^ r1
                    long r50 = r36 ^ r1
                    long r52 = r50 | r44
                    long r52 = r52 ^ r1
                    long r46 = r46 | r52
                    long r12 = r12 * r46
                    long r12 = r12 + r10
                    r4 = -1734(0xfffffffffffff93a, float:NaN)
                    long r10 = (long) r4
                    long r46 = r22 | r50
                    long r52 = r46 ^ r1
                    long r54 = r22 | r5
                    long r54 = r54 ^ r1
                    long r52 = r52 | r54
                    long r54 = r50 | r5
                    long r54 = r54 ^ r1
                    long r52 = r52 | r54
                    long r10 = r10 * r52
                    long r10 = r10 + r12
                    r4 = 867(0x363, float:1.215E-42)
                    long r12 = (long) r4
                    long r44 = r46 | r44
                    long r44 = r44 ^ r1
                    long r22 = r22 | r36
                    long r22 = r22 | r5
                    long r22 = r22 ^ r1
                    long r22 = r44 | r22
                    long r7 = r50 | r8
                    long r4 = r7 | r5
                    long r4 = r4 ^ r1
                    long r4 = r22 | r4
                    long r12 = r12 * r4
                    long r12 = r12 + r10
                    r4 = -2101797545(0xffffffff82b91d57, float:-2.7200147E-37)
                    long r4 = (long) r4
                    long r12 = r12 + r4
                    r4 = 32
                    long r5 = r12 >> r4
                    int r4 = (int) r5
                    long r5 = android.os.SystemClock.uptimeMillis()
                    int r6 = (int) r5
                    int r5 = ~r6
                    r7 = 799563724(0x2fa85fcc, float:3.062709E-10)
                    r7 = r7 | r5
                    int r7 = ~r7
                    r8 = 2058177160(0x7aad4a88, float:4.498895E35)
                    r8 = r8 | r6
                    int r8 = ~r8
                    r7 = r7 | r8
                    int r7 = r7 * 1900
                    r8 = 1871737038(0x6f9070ce, float:8.940443E28)
                    int r7 = r7 + r8
                    r8 = -2058177161(0xffffffff8552b577, float:-9.9074824E-36)
                    r9 = r5 | r8
                    int r9 = ~r9
                    r10 = -799563725(0xffffffffd057a033, float:-1.4470401E10)
                    r11 = r10 | r6
                    int r11 = ~r11
                    r9 = r9 | r11
                    int r9 = r9 * -950
                    int r9 = r9 + r7
                    r5 = r5 | r10
                    int r5 = ~r5
                    r6 = r6 | r8
                    int r6 = ~r6
                    r5 = r5 | r6
                    int r5 = r5 * 950
                    int r5 = r5 + r9
                    r4 = r4 & r5
                    int r5 = (int) r12
                    int r6 = android.os.Process.myTid()
                    r7 = 2021878398(0x78836a7e, float:2.1323463E34)
                    r7 = r7 | r6
                    int r7 = ~r7
                    r8 = 39326848(0x2581480, float:1.5875057E-37)
                    r7 = r7 | r8
                    int r7 = r7 * 576
                    r8 = 1771465493(0x69966b15, float:2.273057E25)
                    int r7 = r7 + r8
                    int r6 = ~r6
                    r8 = 2061205246(0x7adb7efe, float:5.6984436E35)
                    r6 = r6 | r8
                    int r6 = ~r6
                    r8 = 545325140(0x20810054, float:2.1853667E-19)
                    r6 = r6 | r8
                    r8 = 576(0x240, float:8.07E-43)
                    r9 = 1177427968(0x462e2000, float:11144.0)
                    int r6 = android.support.v4.media.session.h.k(r6, r8, r7, r9)
                    r5 = r5 & r6
                    r6 = r4 ^ r5
                    r4 = r4 & r5
                    r4 = r4 | r6
                    r5 = 2
                    if (r4 != r5) goto L_0x38e6
                    r4 = 11
                L_0x38e4:
                    r6 = 4
                    goto L_0x38e8
                L_0x38e6:
                    r4 = 4
                    goto L_0x38e4
                L_0x38e8:
                    if (r4 == r6) goto L_0x395a
                    java.lang.Object[] r1 = new java.lang.Object[r6]
                    r2 = 1
                    int[] r3 = new int[r2]
                    r1[r2] = r3
                    int[] r3 = new int[r2]
                    r1[r5] = r3
                    int[] r4 = new int[r2]
                    r2 = 3
                    r1[r2] = r4
                    int[] r4 = (int[]) r4
                    r2 = 0
                    r4[r2] = r2
                    int[] r3 = (int[]) r3
                    r4 = 270(0x10e, float:3.78E-43)
                    r3[r2] = r4
                    r3 = 0
                    r1[r2] = r3
                    int r2 = java.lang.Thread.activeCount()
                    int r3 = ~r2
                    r4 = -776011693(0xffffffffd1bf0053, float:-1.02543024E11)
                    r4 = r4 | r3
                    int r4 = ~r4
                    r5 = 1029847076(0x3d623824, float:0.05522932)
                    r4 = r4 | r5
                    int r4 = r4 * -328
                    r6 = 61930075(0x3b0fa5b, float:1.0401829E-36)
                    int r4 = r4 + r6
                    r5 = r5 | r2
                    int r5 = r5 * 164
                    int r5 = r5 + r4
                    r4 = 776011692(0x2e40ffac, float:4.3882828E-11)
                    r2 = r2 | r4
                    int r2 = ~r2
                    r4 = 287440896(0x11220000, float:1.2779547E-28)
                    r2 = r2 | r4
                    r4 = -33605513(0xfffffffffdff3877, float:-4.240579E37)
                    r3 = r3 | r4
                    int r3 = ~r3
                    r2 = r2 | r3
                    r3 = 164(0xa4, float:2.3E-43)
                    r4 = 16
                    int r2 = android.support.v4.media.session.h.k(r2, r3, r5, r4)
                    r3 = -1198390209(0xffffffffb892043f, float:-6.9626134E-5)
                    r4 = r2 ^ r3
                    r2 = r2 & r3
                    r3 = 1
                    int r2 = r2 << r3
                    int r4 = r4 + r2
                    int r2 = r4 << 13
                    r3 = r4 & r2
                    int r3 = ~r3
                    r2 = r2 | r4
                    r2 = r2 & r3
                    int r3 = r2 >>> 17
                    int r4 = ~r3
                    r4 = r4 & r2
                    int r2 = ~r2
                    r2 = r2 & r3
                    r2 = r2 | r4
                    r3 = 5
                    int r3 = r2 << 5
                    r2 = r2 ^ r3
                    r3 = 1
                    r3 = r1[r3]
                    int[] r3 = (int[]) r3
                    r4 = 0
                    r3[r4] = r2
                    return r1
                L_0x395a:
                    r4 = 0
                    r6 = 338797758(0x1431a4be, float:8.968706E-27)
                    java.lang.Object r6 = com.facetec.sdk.jf.c((int) r6)     // Catch:{ all -> 0x0056 }
                    if (r6 != 0) goto L_0x3998
                    int r6 = android.graphics.Color.alpha(r4)     // Catch:{ all -> 0x0056 }
                    r7 = 24
                    int r8 = 24 - r6
                    int r6 = android.graphics.ImageFormat.getBitsPerPixel(r4)     // Catch:{ all -> 0x0056 }
                    int r6 = 10110 - r6
                    char r9 = (char) r6     // Catch:{ all -> 0x0056 }
                    int r6 = android.graphics.Color.alpha(r4)     // Catch:{ all -> 0x0056 }
                    int r10 = 1250 - r6
                    int r4 = $$b     // Catch:{ all -> 0x0056 }
                    r6 = 7
                    r4 = r4 & r6
                    byte r4 = (byte) r4     // Catch:{ all -> 0x0056 }
                    r6 = 1
                    int r7 = r4 + -1
                    byte r7 = (byte) r7     // Catch:{ all -> 0x0056 }
                    byte r11 = (byte) r7     // Catch:{ all -> 0x0056 }
                    java.lang.Object[] r12 = new java.lang.Object[r6]     // Catch:{ all -> 0x0056 }
                    k(r4, r7, r11, r12)     // Catch:{ all -> 0x0056 }
                    r4 = 0
                    r6 = r12[r4]     // Catch:{ all -> 0x0056 }
                    r13 = r6
                    java.lang.String r13 = (java.lang.String) r13     // Catch:{ all -> 0x0056 }
                    java.lang.Class[] r14 = new java.lang.Class[r4]     // Catch:{ all -> 0x0056 }
                    r11 = -995434352(0xffffffffc4aae090, float:-1367.0176)
                    r12 = 0
                    java.lang.Object r6 = com.facetec.sdk.jf.c(r8, r9, r10, r11, r12, r13, r14)     // Catch:{ all -> 0x0056 }
                L_0x3998:
                    java.lang.reflect.Method r6 = (java.lang.reflect.Method) r6     // Catch:{ all -> 0x0056 }
                    r4 = 0
                    java.lang.Object r6 = r6.invoke(r4, r4)     // Catch:{ all -> 0x0056 }
                    java.lang.Long r6 = (java.lang.Long) r6     // Catch:{ all -> 0x0056 }
                    long r6 = r6.longValue()     // Catch:{ all -> 0x0056 }
                    r4 = -1061163351(0xffffffffc0bfeea9, float:-5.9978833)
                    long r8 = (long) r4
                    long r10 = android.os.SystemClock.uptimeMillis()
                    int r4 = (int) r10
                    long r10 = r41 * r8
                    long r12 = r41 * r6
                    long r12 = r12 + r10
                    long r10 = r8 ^ r1
                    long r22 = r6 ^ r1
                    long r30 = r10 | r22
                    long r30 = r30 ^ r1
                    r36 = r6
                    long r5 = (long) r4
                    long r41 = r22 | r5
                    long r41 = r41 ^ r1
                    long r41 = r30 | r41
                    long r41 = r41 * r48
                    long r41 = r41 + r12
                    long r10 = r10 | r36
                    long r10 = r10 ^ r1
                    long r4 = r5 ^ r1
                    long r4 = r22 | r4
                    long r4 = r4 | r8
                    long r4 = r4 ^ r1
                    long r4 = r4 | r10
                    long r11 = r48 * r4
                    long r11 = r11 + r41
                    long r4 = r48 * r30
                    long r4 = r4 + r11
                    r6 = 1373375645(0x51dc0c9d, float:1.18138053E11)
                    long r6 = (long) r6
                    long r4 = r4 + r6
                    r6 = 32
                    long r7 = r4 >> r6
                    int r6 = (int) r7
                    long r7 = android.os.SystemClock.elapsedRealtime()
                    int r8 = (int) r7
                    int r7 = ~r8
                    r8 = -1469942361(0xffffffffa86275a7, float:-1.2571032E-14)
                    r8 = r8 | r7
                    int r8 = ~r8
                    r9 = 32715949(0x1f334ad, float:8.933969E-38)
                    r8 = r8 | r9
                    int r8 = r8 * -983
                    r10 = -1181746361(0xffffffffb98ffb47, float:-2.7462302E-4)
                    int r8 = r8 + r10
                    r7 = r7 | r9
                    int r7 = ~r7
                    r9 = -1476378366(0xffffffffa8004102, float:-7.119524E-15)
                    r7 = r7 | r9
                    int r7 = r7 * 983
                    int r7 = r7 + r8
                    r6 = r6 & r7
                    int r5 = (int) r4
                    int r4 = android.os.Process.myTid()
                    int r7 = ~r4
                    r8 = -1611694531(0xffffffff9fef7e3d, float:-1.0142928E-19)
                    r8 = r8 | r7
                    int r8 = r8 * -369
                    r9 = 802172634(0x2fd02eda, float:3.786827E-10)
                    int r8 = r8 + r9
                    r9 = 1905902051(0x7199c1e3, float:1.5227392E30)
                    r9 = r9 | r7
                    int r9 = ~r9
                    r10 = 468675641(0x1bef6c39, float:3.960917E-22)
                    r9 = r9 | r10
                    int r9 = r9 * -369
                    int r9 = r9 + r8
                    r8 = -1905902052(0xffffffff8e663e1c, float:-2.8379593E-30)
                    r4 = r4 | r8
                    int r4 = ~r4
                    r8 = 294207521(0x11894021, float:2.1654311E-28)
                    r4 = r4 | r8
                    r8 = 2080370171(0x7bffedfb, float:2.657725E36)
                    r7 = r7 | r8
                    int r7 = ~r7
                    r4 = r4 | r7
                    int r4 = r4 * 369
                    int r4 = r4 + r9
                    r4 = r4 & r5
                    r5 = r6 ^ r4
                    r4 = r4 & r6
                    r4 = r4 | r5
                    if (r4 == 0) goto L_0x3aa5
                    r4 = 4
                    java.lang.Object[] r1 = new java.lang.Object[r4]
                    r2 = 1
                    int[] r3 = new int[r2]
                    r1[r2] = r3
                    int[] r3 = new int[r2]
                    r4 = 2
                    r1[r4] = r3
                    int[] r4 = new int[r2]
                    r2 = 3
                    r1[r2] = r4
                    int[] r4 = (int[]) r4
                    r2 = 0
                    r4[r2] = r2
                    int[] r3 = (int[]) r3
                    r4 = 272(0x110, float:3.81E-43)
                    r3[r2] = r4
                    r3 = 0
                    r1[r2] = r3
                    java.lang.Thread r2 = java.lang.Thread.currentThread()
                    long r2 = r2.getId()
                    int r3 = (int) r2
                    r2 = -18493511(0xfffffffffee5cfb9, float:-1.5273588E38)
                    r2 = r2 | r3
                    int r2 = ~r2
                    r4 = -235341874(0xfffffffff1f8f7ce, float:-2.4656595E30)
                    r2 = r2 | r4
                    int r2 = r2 * -948
                    r4 = 840017467(0x3211a63b, float:8.477907E-9)
                    int r2 = r2 + r4
                    r4 = -131073(0xfffffffffffdffff, float:NaN)
                    int r3 = ~r3
                    r3 = r3 | r4
                    int r3 = ~r3
                    r4 = -948(0xfffffffffffffc4c, float:NaN)
                    r5 = -227722988(0xfffffffff26d3914, float:-4.6986848E30)
                    int r2 = android.support.v4.media.session.h.k(r3, r4, r2, r5)
                    r3 = 16
                    r4 = r2 | 16
                    r5 = 1
                    int r4 = r4 << r5
                    r2 = r2 ^ r3
                    int r4 = r4 - r2
                    r2 = -1198390209(0xffffffffb892043f, float:-6.9626134E-5)
                    r3 = r4 ^ r2
                    r2 = r2 & r4
                    int r2 = r2 << r5
                    int r3 = r3 + r2
                    int r2 = r3 << 13
                    r2 = r2 ^ r3
                    int r3 = r2 >>> 17
                    int r4 = ~r3
                    r4 = r4 & r2
                    int r2 = ~r2
                    r2 = r2 & r3
                    r2 = r2 | r4
                    r3 = 5
                    int r3 = r2 << 5
                    r2 = r2 ^ r3
                    r4 = 1
                    r3 = r1[r4]
                    int[] r3 = (int[]) r3
                    r6 = 0
                    r3[r6] = r2
                    return r1
                L_0x3aa5:
                    r4 = 1
                    r6 = 0
                    long[] r7 = new long[r4]
                    r8 = 624887784092251(0x238550665325b, double:3.087355866258434E-309)
                    r7[r6] = r8
                    r8 = 10
                    int[] r8 = new int[r8]
                    r8 = {-2031918272, -1976346046, 1331224047, 1881974907, -1234522400, 70260136, -2004392354, -1360682235, -1135561547, 703075743} // fill-array
                    int r9 = android.view.Gravity.getAbsoluteGravity(r6, r6)
                    int r9 = -r9
                    r10 = r9 ^ 17
                    r9 = r9 & 17
                    int r9 = r9 << r4
                    int r10 = r10 + r9
                    java.lang.Object[] r9 = new java.lang.Object[r4]
                    l(r8, r10, r9)
                    r4 = r9[r6]
                    java.lang.String r4 = (java.lang.String) r4
                    r6 = 4
                    java.lang.Object[] r8 = new java.lang.Object[r6]     // Catch:{ all -> 0x0056 }
                    r6 = 3
                    r8[r6] = r7     // Catch:{ all -> 0x0056 }
                    r9 = 2251799813685247(0x7ffffffffffff, double:1.1125369292536E-308)
                    java.lang.Long r7 = java.lang.Long.valueOf(r9)     // Catch:{ all -> 0x0056 }
                    r9 = 2
                    r8[r9] = r7     // Catch:{ all -> 0x0056 }
                    java.lang.Integer r7 = java.lang.Integer.valueOf(r6)     // Catch:{ all -> 0x0056 }
                    r6 = 1
                    r8[r6] = r7     // Catch:{ all -> 0x0056 }
                    r6 = 0
                    r8[r6] = r4     // Catch:{ all -> 0x0056 }
                    r4 = 1378049443(0x52235da3, float:1.75412658E11)
                    java.lang.Object r4 = com.facetec.sdk.jf.c((int) r4)     // Catch:{ all -> 0x0056 }
                    if (r4 != 0) goto L_0x3b43
                    int r4 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x0056 }
                    r5 = 16
                    int r4 = r4 >> r5
                    r6 = 24
                    int r41 = r4 + 24
                    float r4 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x0056 }
                    r6 = 34240(0x85c0, float:4.798E-41)
                    r7 = 0
                    int r4 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
                    int r4 = r4 + r6
                    char r4 = (char) r4     // Catch:{ all -> 0x0056 }
                    int r6 = android.view.KeyEvent.keyCodeFromString(r3)     // Catch:{ all -> 0x0056 }
                    int r6 = 665 - r6
                    r7 = 3
                    byte r9 = (byte) r7     // Catch:{ all -> 0x0056 }
                    int r10 = r9 + -3
                    byte r7 = (byte) r10     // Catch:{ all -> 0x0056 }
                    byte r10 = (byte) r7     // Catch:{ all -> 0x0056 }
                    r11 = 1
                    java.lang.Object[] r12 = new java.lang.Object[r11]     // Catch:{ all -> 0x0056 }
                    k(r9, r7, r10, r12)     // Catch:{ all -> 0x0056 }
                    r7 = 0
                    r9 = r12[r7]     // Catch:{ all -> 0x0056 }
                    r46 = r9
                    java.lang.String r46 = (java.lang.String) r46     // Catch:{ all -> 0x0056 }
                    r9 = 4
                    java.lang.Class[] r10 = new java.lang.Class[r9]     // Catch:{ all -> 0x0056 }
                    r10[r7] = r19     // Catch:{ all -> 0x0056 }
                    java.lang.Class r7 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0056 }
                    r9 = 1
                    r10[r9] = r7     // Catch:{ all -> 0x0056 }
                    java.lang.Class r7 = java.lang.Long.TYPE     // Catch:{ all -> 0x0056 }
                    r9 = 2
                    r10[r9] = r7     // Catch:{ all -> 0x0056 }
                    java.lang.Class<long[]> r7 = long[].class
                    r9 = 3
                    r10[r9] = r7     // Catch:{ all -> 0x0056 }
                    r44 = -2101864051(0xffffffff82b8198d, float:-2.7051035E-37)
                    r45 = 0
                    r42 = r4
                    r43 = r6
                    r47 = r10
                    java.lang.Object r4 = com.facetec.sdk.jf.c(r41, r42, r43, r44, r45, r46, r47)     // Catch:{ all -> 0x0056 }
                L_0x3b43:
                    java.lang.reflect.Method r4 = (java.lang.reflect.Method) r4     // Catch:{ all -> 0x0056 }
                    r6 = 0
                    java.lang.Object r4 = r4.invoke(r6, r8)     // Catch:{ all -> 0x0056 }
                    java.lang.Long r4 = (java.lang.Long) r4     // Catch:{ all -> 0x0056 }
                    long r6 = r4.longValue()     // Catch:{ all -> 0x0056 }
                    r4 = 819851712(0x30ddf1c0, float:1.6148576E-9)
                    long r8 = (long) r4
                    int r4 = java.lang.Thread.activeCount()
                    r10 = -1975(0xfffffffffffff849, float:NaN)
                    long r10 = (long) r10
                    long r10 = r10 * r8
                    r12 = 989(0x3dd, float:1.386E-42)
                    long r12 = (long) r12
                    long r12 = r12 * r6
                    long r12 = r12 + r10
                    r10 = 988(0x3dc, float:1.384E-42)
                    long r10 = (long) r10
                    long r4 = (long) r4
                    long r16 = r8 ^ r1
                    long r16 = r16 | r6
                    long r16 = r16 ^ r1
                    long r30 = r4 | r16
                    long r30 = r30 * r10
                    long r30 = r30 + r12
                    r12 = -1976(0xfffffffffffff848, float:NaN)
                    long r12 = (long) r12
                    long r36 = r6 ^ r1
                    long r41 = r36 | r8
                    long r41 = r41 ^ r1
                    long r43 = r4 ^ r1
                    long r8 = r43 | r8
                    long r8 = r8 ^ r1
                    long r8 = r41 | r8
                    long r12 = r12 * r8
                    long r12 = r12 + r30
                    long r4 = r36 | r4
                    long r4 = r4 ^ r1
                    long r4 = r16 | r4
                    long r6 = r43 | r6
                    long r6 = r6 ^ r1
                    long r4 = r4 | r6
                    long r10 = r10 * r4
                    long r10 = r10 + r12
                    r4 = 528047564(0x1f795dcc, float:5.2805388E-20)
                    long r4 = (long) r4
                    long r10 = r10 + r4
                    r4 = 32
                    long r5 = r10 >> r4
                    int r4 = (int) r5
                    int r5 = android.os.Process.myTid()
                    r6 = 1792997375(0x6adef7ff, float:1.3477633E26)
                    r6 = r6 | r5
                    int r6 = ~r6
                    r7 = 8912932(0x880024, float:1.2489678E-38)
                    r7 = r7 | r6
                    int r7 = r7 * -476
                    r8 = 153073818(0x91fb89a, float:1.9225728E-33)
                    int r7 = r7 + r8
                    int r6 = r6 * 952
                    int r6 = r6 + r7
                    int r5 = ~r5
                    r7 = 1792997375(0x6adef7ff, float:1.3477633E26)
                    r5 = r5 | r7
                    int r5 = ~r5
                    int r5 = r5 * 476
                    int r5 = r5 + r6
                    r4 = r4 & r5
                    int r5 = (int) r10
                    int r6 = android.os.Process.myTid()
                    int r7 = ~r6
                    r8 = 2117893(0x205105, float:2.9678E-39)
                    r8 = r8 | r7
                    int r8 = r8 * -192
                    r9 = 1788176917(0x6a956a15, float:9.031545E25)
                    int r8 = r8 + r9
                    r9 = 1440797015(0x55e0d157, float:3.08987141E13)
                    r9 = r9 | r7
                    int r9 = ~r9
                    r10 = 1452712(0x162aa8, float:2.035683E-39)
                    r9 = r9 | r10
                    int r9 = r9 * -384
                    int r9 = r9 + r8
                    r8 = -1452713(0xffffffffffe9d557, float:NaN)
                    r8 = r8 | r6
                    int r8 = ~r8
                    r10 = 1442249727(0x55f6fbff, float:3.39452719E13)
                    r7 = r7 | r10
                    int r7 = ~r7
                    r7 = r7 | r8
                    r8 = -1438679123(0xffffffffaa3f7fad, float:-1.7008504E-13)
                    r6 = r6 | r8
                    int r6 = ~r6
                    r6 = r6 | r7
                    int r6 = r6 * 192
                    int r6 = r6 + r9
                    r5 = r5 & r6
                    r4 = r4 | r5
                    if (r4 == 0) goto L_0x3bfb
                    int r4 = f11100i
                    int r4 = r4 + 25
                    int r4 = r4 % 128
                    f11099g = r4
                    r4 = 1
                    goto L_0x3bfc
                L_0x3bfb:
                    r4 = 0
                L_0x3bfc:
                    if (r4 == 0) goto L_0x3c01
                    r4 = 67
                    goto L_0x3c03
                L_0x3c01:
                    r4 = 86
                L_0x3c03:
                    r5 = 86
                    if (r4 == r5) goto L_0x3c85
                    r4 = 4
                    java.lang.Object[] r1 = new java.lang.Object[r4]
                    r2 = 1
                    int[] r3 = new int[r2]
                    r1[r2] = r3
                    int[] r3 = new int[r2]
                    r4 = 2
                    r1[r4] = r3
                    int[] r4 = new int[r2]
                    r2 = 3
                    r1[r2] = r4
                    int[] r4 = (int[]) r4
                    r2 = 0
                    r4[r2] = r2
                    int[] r3 = (int[]) r3
                    r4 = 275(0x113, float:3.85E-43)
                    r3[r2] = r4
                    r3 = 0
                    r1[r2] = r3
                    long r2 = android.os.Process.getElapsedCpuTime()
                    int r3 = (int) r2
                    r2 = 252782455(0xf112777, float:7.1566526E-30)
                    r2 = r2 | r3
                    int r2 = r2 * 614
                    r4 = -1989294311(0xffffffff896dc719, float:-2.8621453E-33)
                    int r2 = r2 + r4
                    int r3 = ~r3
                    r4 = -34155250(0xfffffffffdf6d50e, float:-4.1012041E37)
                    r4 = r4 | r3
                    int r4 = ~r4
                    r5 = 33628785(0x2012271, float:9.487307E-38)
                    r4 = r4 | r5
                    r5 = 219680134(0xd180d86, float:4.6854894E-31)
                    r5 = r5 | r3
                    int r5 = ~r5
                    r4 = r4 | r5
                    int r4 = r4 * -1228
                    int r4 = r4 + r2
                    r2 = -526465(0xfffffffffff7f77f, float:NaN)
                    r2 = r2 | r3
                    int r2 = ~r2
                    r5 = 253308919(0xf192ff7, float:7.55272E-30)
                    r3 = r3 | r5
                    int r3 = ~r3
                    r2 = r2 | r3
                    int r2 = r2 * 614
                    int r2 = r2 + r4
                    r3 = 16
                    r4 = r2 & 16
                    r2 = r2 | r3
                    int r4 = r4 + r2
                    r2 = -1198390209(0xffffffffb892043f, float:-6.9626134E-5)
                    r3 = r4 | r2
                    r5 = 1
                    int r3 = r3 << r5
                    r2 = r2 ^ r4
                    int r3 = r3 - r2
                    int r2 = r3 << 13
                    r4 = r3 & r2
                    int r4 = ~r4
                    r2 = r2 | r3
                    r2 = r2 & r4
                    int r3 = r2 >>> 17
                    r4 = r2 & r3
                    int r4 = ~r4
                    r2 = r2 | r3
                    r2 = r2 & r4
                    r3 = 5
                    int r3 = r2 << 5
                    int r4 = ~r3
                    r4 = r4 & r2
                    int r2 = ~r2
                    r2 = r2 & r3
                    r2 = r2 | r4
                    r3 = 1
                    r3 = r1[r3]
                    int[] r3 = (int[]) r3
                    r4 = 0
                    r3[r4] = r2
                    return r1
                L_0x3c85:
                    r4 = 0
                    float r6 = android.graphics.PointF.length(r4, r4)
                    r7 = -842408418(0xffffffffcdc9de1e, float:-4.23347136E8)
                    java.lang.String r9 = "잇䆙㴂혿"
                    java.lang.String r11 = "Ḳ짞?"
                    java.lang.String r12 = "菇걅붦溵夥먑봉퍈㲨쾺螱"
                    int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
                    int r4 = -r6
                    int r4 = -r4
                    r6 = r4 & r7
                    r4 = r4 | r7
                    int r8 = r6 + r4
                    int r4 = android.view.KeyEvent.getMaxKeyCode()
                    r5 = 16
                    int r4 = r4 >> r5
                    char r10 = (char) r4
                    r4 = 1
                    java.lang.Object[] r6 = new java.lang.Object[r4]
                    r13 = r6
                    m(r8, r9, r10, r11, r12, r13)
                    r7 = 0
                    r6 = r6[r7]
                    java.lang.String r6 = (java.lang.String) r6
                    java.lang.Object[] r8 = new java.lang.Object[r4]     // Catch:{ all -> 0x0056 }
                    r8[r7] = r6     // Catch:{ all -> 0x0056 }
                    r4 = 1072162292(0x3fe7e5f4, float:1.8117051)
                    java.lang.Object r4 = com.facetec.sdk.jf.c((int) r4)     // Catch:{ all -> 0x0056 }
                    if (r4 != 0) goto L_0x3cfd
                    int r4 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x0056 }
                    byte r4 = (byte) r4     // Catch:{ all -> 0x0056 }
                    r6 = 24
                    int r41 = r4 + 24
                    int r4 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x0056 }
                    r5 = 16
                    int r4 = r4 >> r5
                    int r4 = 24219 - r4
                    char r4 = (char) r4     // Catch:{ all -> 0x0056 }
                    long r6 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x0056 }
                    r9 = 0
                    int r11 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
                    int r6 = 2020 - r11
                    r7 = 0
                    byte r9 = (byte) r7     // Catch:{ all -> 0x0056 }
                    byte r10 = (byte) r9     // Catch:{ all -> 0x0056 }
                    byte r11 = (byte) r10     // Catch:{ all -> 0x0056 }
                    r12 = 1
                    java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ all -> 0x0056 }
                    k(r9, r10, r11, r13)     // Catch:{ all -> 0x0056 }
                    r9 = r13[r7]     // Catch:{ all -> 0x0056 }
                    r46 = r9
                    java.lang.String r46 = (java.lang.String) r46     // Catch:{ all -> 0x0056 }
                    java.lang.Class[] r9 = new java.lang.Class[r12]     // Catch:{ all -> 0x0056 }
                    r9[r7] = r19     // Catch:{ all -> 0x0056 }
                    r44 = -277044774(0xffffffffef7ca1da, float:-7.818589E28)
                    r45 = 0
                    r42 = r4
                    r43 = r6
                    r47 = r9
                    java.lang.Object r4 = com.facetec.sdk.jf.c(r41, r42, r43, r44, r45, r46, r47)     // Catch:{ all -> 0x0056 }
                L_0x3cfd:
                    java.lang.reflect.Method r4 = (java.lang.reflect.Method) r4     // Catch:{ all -> 0x0056 }
                    r6 = 0
                    java.lang.Object r4 = r4.invoke(r6, r8)     // Catch:{ all -> 0x0056 }
                    java.lang.Long r4 = (java.lang.Long) r4     // Catch:{ all -> 0x0056 }
                    long r6 = r4.longValue()     // Catch:{ all -> 0x0056 }
                    r4 = 206043559(0xc47f9a7, float:1.5405529E-31)
                    long r8 = (long) r4
                    long r10 = android.os.SystemClock.elapsedRealtime()
                    int r4 = (int) r10
                    r10 = 595(0x253, float:8.34E-43)
                    long r10 = (long) r10
                    long r10 = r10 * r8
                    r12 = -1187(0xfffffffffffffb5d, float:NaN)
                    long r12 = (long) r12
                    long r12 = r12 * r6
                    long r12 = r12 + r10
                    r10 = -1188(0xfffffffffffffb5c, float:NaN)
                    long r10 = (long) r10
                    long r16 = r8 ^ r1
                    long r16 = r16 | r6
                    long r16 = r16 ^ r1
                    long r4 = (long) r4
                    long r19 = r4 ^ r1
                    long r29 = r19 | r6
                    long r29 = r29 ^ r1
                    long r29 = r16 | r29
                    long r10 = r10 * r29
                    long r10 = r10 + r12
                    r12 = 594(0x252, float:8.32E-43)
                    long r12 = (long) r12
                    long r6 = r6 ^ r1
                    long r4 = r4 | r6
                    long r4 = r4 ^ r1
                    long r4 = r16 | r4
                    long r16 = r19 | r8
                    long r16 = r16 ^ r1
                    long r4 = r4 | r16
                    long r4 = r4 * r12
                    long r4 = r4 + r10
                    long r10 = r6 | r19
                    long r10 = r10 ^ r1
                    long r6 = r6 | r8
                    long r6 = r6 ^ r1
                    long r6 = r6 | r10
                    long r6 = r6 | r16
                    long r12 = r12 * r6
                    long r12 = r12 + r4
                    r4 = -950096199(0xffffffffc75eaeb9, float:-57006.723)
                    long r4 = (long) r4
                    long r12 = r12 + r4
                    r4 = 32
                    long r5 = r12 >> r4
                    int r4 = (int) r5
                    java.lang.Runtime r5 = java.lang.Runtime.getRuntime()
                    long r5 = r5.maxMemory()
                    int r6 = (int) r5
                    int r5 = ~r6
                    r7 = 2125240698(0x7eac997a, float:1.1471206E38)
                    r7 = r7 | r5
                    int r7 = ~r7
                    r8 = 16842880(0x1010080, float:2.3693917E-38)
                    r7 = r7 | r8
                    r8 = -732500187(0xffffffffd456ef25, float:-3.69254072E12)
                    r5 = r5 | r8
                    int r5 = ~r5
                    r5 = r5 | r7
                    int r5 = r5 * -397
                    r7 = 178368266(0xaa1af0a, float:1.5569578E-32)
                    int r5 = r5 + r7
                    r7 = 1426426272(0x550589a0, float:9.1766338E12)
                    r6 = r6 | r7
                    int r6 = r6 * 397
                    int r6 = r6 + r5
                    r4 = r4 & r6
                    int r5 = (int) r12
                    int r6 = android.os.Process.myPid()
                    int r6 = ~r6
                    r7 = 769186619(0x2dd8db3b, float:2.4653715E-11)
                    r6 = r6 | r7
                    int r6 = ~r6
                    r7 = 25169953(0x1801021, float:4.704292E-38)
                    r7 = r7 | r6
                    int r7 = r7 * -374
                    r8 = 297042575(0x11b4828f, float:2.8479456E-28)
                    int r7 = r7 + r8
                    r8 = 744016666(0x2c58cb1a, float:3.080819E-12)
                    r6 = r6 | r8
                    int r6 = r6 * 374
                    int r6 = r6 + r7
                    r5 = r5 & r6
                    r6 = r4 ^ r5
                    r4 = r4 & r5
                    r4 = r4 | r6
                    if (r4 == 0) goto L_0x3da5
                    r4 = 1
                    goto L_0x3da6
                L_0x3da5:
                    r4 = 0
                L_0x3da6:
                    if (r4 == 0) goto L_0x3e17
                    com.facetec.sdk.ae.a.a()
                    com.facetec.sdk.rc.a()
                    r1 = 4
                    java.lang.Object[] r1 = new java.lang.Object[r1]
                    r2 = 1
                    int[] r3 = new int[r2]
                    r1[r2] = r3
                    int[] r3 = new int[r2]
                    r4 = 2
                    r1[r4] = r3
                    int[] r4 = new int[r2]
                    r2 = 3
                    r1[r2] = r4
                    int[] r4 = (int[]) r4
                    r2 = 0
                    r4[r2] = r2
                    int[] r3 = (int[]) r3
                    r4 = 276(0x114, float:3.87E-43)
                    r3[r2] = r4
                    r3 = 0
                    r1[r2] = r3
                    long r2 = android.os.Process.getElapsedCpuTime()
                    int r3 = (int) r2
                    r2 = -171647262(0xfffffffff5c4dee2, float:-4.9912636E32)
                    int r4 = ~r3
                    r2 = r2 | r4
                    int r2 = ~r2
                    r4 = 79959618(0x4c41642, float:4.609982E-36)
                    r4 = r4 | r2
                    r5 = 171647261(0xa3b211d, float:9.0099504E-33)
                    r5 = r5 | r3
                    int r5 = ~r5
                    r4 = r4 | r5
                    int r4 = r4 * -338
                    r5 = 1510382491(0x5a069b9b, float:9.4721842E15)
                    int r4 = r4 + r5
                    r5 = 251606879(0xeff375f, float:6.2915674E-30)
                    r3 = r3 | r5
                    int r3 = ~r3
                    r2 = r2 | r3
                    r3 = 338(0x152, float:4.74E-43)
                    r5 = 1198390193(0x476dfbb1, float:60923.69)
                    int r2 = android.support.v4.media.session.h.z(r2, r3, r4, r5)
                    int r3 = r2 << 13
                    int r4 = ~r3
                    r4 = r4 & r2
                    int r2 = ~r2
                    r2 = r2 & r3
                    r2 = r2 | r4
                    int r3 = r2 >>> 17
                    r4 = r2 & r3
                    int r4 = ~r4
                    r2 = r2 | r3
                    r2 = r2 & r4
                    r3 = 5
                    int r3 = r2 << 5
                    int r4 = ~r3
                    r4 = r4 & r2
                    int r2 = ~r2
                    r2 = r2 & r3
                    r2 = r2 | r4
                    r3 = 1
                    r3 = r1[r3]
                    int[] r3 = (int[]) r3
                    r4 = 0
                    r3[r4] = r2
                    return r1
                L_0x3e17:
                    r4 = 1686235882(0x6481eaea, float:1.9172459E22)
                    java.lang.Object r4 = com.facetec.sdk.jf.c((int) r4)     // Catch:{ all -> 0x0056 }
                    if (r4 != 0) goto L_0x3e55
                    int r4 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0056 }
                    r5 = 16
                    int r4 = r4 >> r5
                    int r6 = 23 - r4
                    int r4 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x0056 }
                    int r4 = r4 >> r5
                    char r7 = (char) r4     // Catch:{ all -> 0x0056 }
                    r4 = 0
                    int r8 = android.text.TextUtils.indexOf(r3, r3, r4)     // Catch:{ all -> 0x0056 }
                    int r8 = 1757 - r8
                    byte[] r4 = $$a     // Catch:{ all -> 0x0056 }
                    int r4 = r4.length     // Catch:{ all -> 0x0056 }
                    byte r4 = (byte) r4     // Catch:{ all -> 0x0056 }
                    r9 = 4
                    int r10 = r4 + -4
                    byte r9 = (byte) r10     // Catch:{ all -> 0x0056 }
                    byte r10 = (byte) r9     // Catch:{ all -> 0x0056 }
                    r11 = 1
                    java.lang.Object[] r12 = new java.lang.Object[r11]     // Catch:{ all -> 0x0056 }
                    k(r4, r9, r10, r12)     // Catch:{ all -> 0x0056 }
                    r4 = 0
                    r9 = r12[r4]     // Catch:{ all -> 0x0056 }
                    r11 = r9
                    java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x0056 }
                    java.lang.Class[] r12 = new java.lang.Class[r4]     // Catch:{ all -> 0x0056 }
                    r9 = -1273319740(0xffffffffb41aaec4, float:-1.4405947E-7)
                    r10 = 0
                    java.lang.Object r4 = com.facetec.sdk.jf.c(r6, r7, r8, r9, r10, r11, r12)     // Catch:{ all -> 0x0056 }
                L_0x3e55:
                    java.lang.reflect.Method r4 = (java.lang.reflect.Method) r4     // Catch:{ all -> 0x0056 }
                    r6 = 0
                    java.lang.Object r4 = r4.invoke(r6, r6)     // Catch:{ all -> 0x0056 }
                    java.lang.Long r4 = (java.lang.Long) r4     // Catch:{ all -> 0x0056 }
                    long r6 = r4.longValue()     // Catch:{ all -> 0x0056 }
                    r4 = -999151676(0xffffffffc47227c4, float:-968.62134)
                    long r8 = (long) r4
                    java.lang.Thread r4 = java.lang.Thread.currentThread()
                    int r4 = r4.getPriority()
                    r10 = -495(0xfffffffffffffe11, float:NaN)
                    long r10 = (long) r10
                    long r12 = r10 * r8
                    long r10 = r10 * r6
                    long r10 = r10 + r12
                    r12 = 992(0x3e0, float:1.39E-42)
                    long r12 = (long) r12
                    long r16 = r8 ^ r1
                    long r19 = r6 ^ r1
                    long r19 = r16 | r19
                    long r19 = r19 ^ r1
                    r29 = r6
                    long r5 = (long) r4
                    long r16 = r16 | r5
                    long r16 = r16 ^ r1
                    long r16 = r19 | r16
                    long r12 = r12 * r16
                    long r12 = r12 + r10
                    r4 = -496(0xfffffffffffffe10, float:NaN)
                    long r10 = (long) r4
                    long r19 = r5 ^ r1
                    long r7 = r19 | r8
                    long r7 = r7 | r29
                    long r7 = r7 ^ r1
                    long r7 = r16 | r7
                    long r10 = r10 * r7
                    long r10 = r10 + r12
                    r4 = 496(0x1f0, float:6.95E-43)
                    long r7 = (long) r4
                    long r4 = r29 | r5
                    long r7 = r7 * r4
                    long r7 = r7 + r10
                    r4 = 1508372020(0x59e7ee34, float:8.1603283E15)
                    long r4 = (long) r4
                    long r7 = r7 + r4
                    r4 = 32
                    long r5 = r7 >> r4
                    int r4 = (int) r5
                    java.lang.Runtime r5 = java.lang.Runtime.getRuntime()
                    long r5 = r5.totalMemory()
                    int r6 = (int) r5
                    r5 = 2003274529(0x77678b21, float:4.6962595E33)
                    r9 = r5 | r6
                    int r9 = ~r9
                    r10 = 1166644242(0x45899412, float:4402.509)
                    r9 = r9 | r10
                    int r9 = r9 * 398
                    r10 = -1804898166(0xffffffff946b708a, float:-1.18866624E-26)
                    int r9 = r9 + r10
                    int r6 = ~r6
                    r5 = r5 | r6
                    int r5 = ~r5
                    r6 = 1166644242(0x45899412, float:4402.509)
                    r5 = r5 | r6
                    int r5 = r5 * 398
                    int r5 = r5 + r9
                    r4 = r4 & r5
                    int r5 = (int) r7
                    int r6 = android.support.v4.media.session.h.h()
                    int r6 = ~r6
                    r7 = -27920970(0xfffffffffe55f5b6, float:-7.110034E37)
                    r7 = r7 | r6
                    int r7 = r7 * 184
                    r8 = 1018892349(0x3cbb103d, float:0.022834891)
                    int r7 = r7 + r8
                    r8 = -564793338(0xffffffffde55f006, float:-3.85395703E18)
                    r6 = r6 | r8
                    int r6 = ~r6
                    r8 = -363481674(0xffffffffea55b5b6, float:-6.4589826E25)
                    r6 = r6 | r8
                    int r6 = r6 * 184
                    int r6 = r6 + r7
                    r5 = r5 & r6
                    r6 = r4 ^ r5
                    r4 = r4 & r5
                    r4 = r4 | r6
                    if (r4 == 0) goto L_0x3f5f
                    r4 = 4
                    java.lang.Object[] r1 = new java.lang.Object[r4]
                    r2 = 1
                    int[] r3 = new int[r2]
                    r1[r2] = r3
                    int[] r3 = new int[r2]
                    r4 = 2
                    r1[r4] = r3
                    int[] r4 = new int[r2]
                    r2 = 3
                    r1[r2] = r4
                    int[] r4 = (int[]) r4
                    r2 = 0
                    r4[r2] = r2
                    int[] r3 = (int[]) r3
                    r4 = 273(0x111, float:3.83E-43)
                    r3[r2] = r4
                    r3 = 0
                    r1[r2] = r3
                    long r2 = android.os.SystemClock.uptimeMillis()
                    int r3 = (int) r2
                    int r2 = ~r3
                    r3 = -643538939(0xffffffffd9a46005, float:-5.7834338E15)
                    r3 = r3 | r2
                    int r3 = ~r3
                    r4 = 389703554(0x173a6782, float:6.0230487E-25)
                    r3 = r3 | r4
                    int r3 = r3 * -933
                    r5 = -2098560248(0xffffffff82ea8308, float:-3.4458418E-37)
                    int r3 = r3 + r5
                    r2 = r2 | r4
                    int r2 = ~r2
                    r4 = -930873339(0xffffffffc8840005, float:-270336.16)
                    r2 = r2 | r4
                    r4 = 933(0x3a5, float:1.307E-42)
                    r5 = 1795022864(0x6afde010, float:1.5345817E26)
                    int r2 = android.support.v4.media.session.h.k(r2, r4, r3, r5)
                    int r2 = -r2
                    int r2 = -r2
                    int r2 = ~r2
                    r3 = -1198390210(0xffffffffb892043e, float:-6.962613E-5)
                    int r3 = r3 - r2
                    int r2 = r3 << 13
                    int r4 = ~r2
                    r4 = r4 & r3
                    int r3 = ~r3
                    r2 = r2 & r3
                    r2 = r2 | r4
                    int r3 = r2 >>> 17
                    r4 = r2 & r3
                    int r4 = ~r4
                    r2 = r2 | r3
                    r2 = r2 & r4
                    r3 = 5
                    int r3 = r2 << 5
                    r4 = r2 & r3
                    int r4 = ~r4
                    r2 = r2 | r3
                    r2 = r2 & r4
                    r3 = 1
                    r3 = r1[r3]
                    int[] r3 = (int[]) r3
                    r4 = 0
                    r3[r4] = r2
                    return r1
                L_0x3f5f:
                    r4 = -1973610220(0xffffffff8a5d1914, float:-1.06454796E-32)
                    java.lang.Object r4 = com.facetec.sdk.jf.c((int) r4)     // Catch:{ all -> 0x0056 }
                    if (r4 != 0) goto L_0x3f9f
                    int r4 = android.os.Process.myTid()     // Catch:{ all -> 0x0056 }
                    int r4 = r4 >> 22
                    int r6 = r4 + 23
                    int r4 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x0056 }
                    r5 = 16
                    int r4 = r4 >> r5
                    r7 = 36277(0x8db5, float:5.0835E-41)
                    int r4 = r4 + r7
                    char r7 = (char) r4     // Catch:{ all -> 0x0056 }
                    r4 = 0
                    int r8 = android.graphics.Color.blue(r4)     // Catch:{ all -> 0x0056 }
                    int r8 = r8 + 1466
                    r4 = 2
                    byte r9 = (byte) r4     // Catch:{ all -> 0x0056 }
                    int r10 = r9 + -2
                    byte r4 = (byte) r10     // Catch:{ all -> 0x0056 }
                    byte r10 = (byte) r4     // Catch:{ all -> 0x0056 }
                    r11 = 1
                    java.lang.Object[] r12 = new java.lang.Object[r11]     // Catch:{ all -> 0x0056 }
                    k(r9, r4, r10, r12)     // Catch:{ all -> 0x0056 }
                    r4 = 0
                    r9 = r12[r4]     // Catch:{ all -> 0x0056 }
                    r11 = r9
                    java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x0056 }
                    java.lang.Class[] r12 = new java.lang.Class[r4]     // Catch:{ all -> 0x0056 }
                    r9 = 1522949434(0x5ac65d3a, float:2.79172745E16)
                    r10 = 0
                    java.lang.Object r4 = com.facetec.sdk.jf.c(r6, r7, r8, r9, r10, r11, r12)     // Catch:{ all -> 0x0056 }
                L_0x3f9f:
                    java.lang.reflect.Method r4 = (java.lang.reflect.Method) r4     // Catch:{ all -> 0x0056 }
                    r6 = 0
                    java.lang.Object r4 = r4.invoke(r6, r6)     // Catch:{ all -> 0x0056 }
                    java.lang.Long r4 = (java.lang.Long) r4     // Catch:{ all -> 0x0056 }
                    long r6 = r4.longValue()     // Catch:{ all -> 0x0056 }
                    r4 = -1388359134(0xffffffffad3f5222, float:-1.087533E-11)
                    long r8 = (long) r4
                    int r4 = android.os.Process.myUid()
                    r10 = 399(0x18f, float:5.59E-43)
                    long r10 = (long) r10
                    long r12 = r10 * r8
                    long r10 = r10 * r6
                    long r10 = r10 + r12
                    r12 = 398(0x18e, float:5.58E-43)
                    long r12 = (long) r12
                    long r16 = r8 ^ r1
                    long r16 = r16 | r6
                    long r16 = r16 ^ r1
                    long r19 = r6 ^ r1
                    long r22 = r19 | r8
                    long r22 = r22 ^ r1
                    long r29 = r16 | r22
                    r36 = r6
                    long r5 = (long) r4
                    long r41 = r19 | r5
                    long r41 = r41 ^ r1
                    long r29 = r29 | r41
                    long r29 = r29 * r12
                    long r29 = r29 + r10
                    r4 = -1194(0xfffffffffffffb56, float:NaN)
                    long r10 = (long) r4
                    long r7 = r8 | r36
                    long r10 = r10 * r7
                    long r10 = r10 + r29
                    long r4 = r5 ^ r1
                    long r4 = r19 | r4
                    long r1 = r1 ^ r4
                    long r1 = r1 | r16
                    long r1 = r1 | r22
                    long r12 = r12 * r1
                    long r12 = r12 + r10
                    r1 = -217590281(0xfffffffff307d5f7, float:-1.0762021E31)
                    long r1 = (long) r1
                    long r12 = r12 + r1
                    r1 = 32
                    long r1 = r12 >> r1
                    int r2 = (int) r1
                    java.lang.Runtime r1 = java.lang.Runtime.getRuntime()
                    long r4 = r1.totalMemory()
                    int r1 = (int) r4
                    int r4 = ~r1
                    r5 = 1204284580(0x47c7eca4, float:102361.28)
                    r6 = r5 | r4
                    int r6 = ~r6
                    r7 = -1653456305(0xffffffff9d72424f, float:-3.2062714E-21)
                    r6 = r6 | r7
                    int r6 = r6 * -602
                    r8 = 776537455(0x2e49056f, float:4.5706935E-11)
                    int r6 = r6 + r8
                    r1 = r1 | r5
                    int r1 = ~r1
                    r5 = -1741684149(0xffffffff9830024b, float:-2.2748624E-24)
                    r1 = r1 | r5
                    r5 = -1116056737(0xffffffffbd7a535f, float:-0.061114665)
                    r5 = r5 | r4
                    int r5 = ~r5
                    r1 = r1 | r5
                    int r1 = r1 * -301
                    int r1 = r1 + r6
                    r4 = r4 | r7
                    int r4 = ~r4
                    int r4 = r4 * 301
                    int r4 = r4 + r1
                    r1 = r2 & r4
                    int r2 = (int) r12
                    int r4 = android.os.Process.myPid()
                    r5 = -815153281(0xffffffffcf69bf7f, float:-3.92164122E9)
                    r5 = r5 | r4
                    int r5 = ~r5
                    int r6 = ~r4
                    r7 = 2042587605(0x79bf69d5, float:1.242344E35)
                    r6 = r6 | r7
                    int r6 = ~r6
                    r5 = r5 | r6
                    int r5 = r5 * -318
                    r6 = -2003341889(0xffffffff88976dbf, float:-9.113783E-34)
                    int r5 = r5 + r6
                    r6 = 815229077(0x30976895, float:1.101642E-9)
                    r6 = r6 | r4
                    int r6 = ~r6
                    r7 = 1227358528(0x49280140, float:688148.0)
                    r6 = r6 | r7
                    int r6 = r6 * -318
                    int r6 = r6 + r5
                    r5 = -815229078(0xffffffffcf68976a, float:-3.90223718E9)
                    r4 = r4 | r5
                    int r4 = ~r4
                    r5 = -2042511809(0xffffffff8641be3f, float:-3.6439036E-35)
                    r4 = r4 | r5
                    int r4 = r4 * 318
                    int r4 = r4 + r6
                    r2 = r2 & r4
                    r4 = r1 ^ r2
                    r1 = r1 & r2
                    r1 = r1 | r4
                    if (r1 == 0) goto L_0x411f
                    r1 = 4
                    java.lang.Object[] r1 = new java.lang.Object[r1]
                    r2 = 1
                    int[] r3 = new int[r2]
                    r1[r2] = r3
                    int[] r3 = new int[r2]
                    r4 = 2
                    r1[r4] = r3
                    int[] r4 = new int[r2]
                    r2 = 3
                    r1[r2] = r4
                    int[] r4 = (int[]) r4
                    r2 = 0
                    r4[r2] = r2
                    int[] r3 = (int[]) r3
                    r4 = 279(0x117, float:3.91E-43)
                    r3[r2] = r4
                    r3 = 0
                    r1[r2] = r3
                    int r2 = android.os.Process.myUid()
                    int r3 = ~r2
                    r4 = 13644032(0xd03100, float:1.9119361E-38)
                    r4 = r4 | r3
                    int r4 = r4 * -192
                    r5 = 1745588663(0x680b91b7, float:2.6363876E24)
                    int r4 = r4 + r5
                    r5 = 47216960(0x2d07940, float:3.0632447E-37)
                    r5 = r5 | r3
                    int r5 = ~r5
                    r6 = 287408312(0x112180b8, float:1.2740325E-28)
                    r5 = r5 | r6
                    int r5 = r5 * -384
                    int r5 = r5 + r4
                    r4 = -287408313(0xffffffffeede7f47, float:-3.442977E28)
                    r4 = r4 | r2
                    int r4 = ~r4
                    r6 = 334625272(0x13f1f9f8, float:6.108344E-27)
                    r3 = r3 | r6
                    int r3 = ~r3
                    r3 = r3 | r4
                    r4 = -33572929(0xfffffffffdffb7bf, float:-4.24884E37)
                    r2 = r2 | r4
                    int r2 = ~r2
                    r2 = r2 | r3
                    r3 = 192(0xc0, float:2.69E-43)
                    r4 = 16
                    int r2 = android.support.v4.media.session.h.k(r2, r3, r5, r4)
                    int r3 = com.facetec.sdk.FaceTecIDScanCustomization.c()
                    int r4 = r2 * 46
                    r5 = 708625234(0x2a3cc352, float:1.676552E-13)
                    r6 = r4 | r5
                    r7 = 1
                    int r6 = r6 << r7
                    r4 = r4 ^ r5
                    int r6 = r6 - r4
                    int r4 = ~r3
                    r5 = 1198390208(0x476dfbc0, float:60923.75)
                    r7 = r5 ^ r4
                    r8 = r5 & r4
                    r7 = r7 | r8
                    int r7 = ~r7
                    r8 = r2 ^ r7
                    r7 = r7 & r2
                    r7 = r7 | r8
                    int r7 = r7 * -90
                    r8 = r6 & r7
                    r6 = r6 | r7
                    int r8 = r8 + r6
                    r6 = r5 ^ r3
                    r7 = r5 & r3
                    r5 = r6 | r7
                    int r5 = ~r5
                    r6 = -1198390209(0xffffffffb892043f, float:-6.9626134E-5)
                    r6 = r6 | r2
                    int r6 = ~r6
                    r7 = r5 ^ r6
                    r5 = r5 & r6
                    r5 = r5 | r7
                    int r5 = r5 * -45
                    int r5 = r5 + r8
                    int r6 = ~r2
                    r7 = r6 ^ r3
                    r3 = r3 & r6
                    r3 = r3 | r7
                    int r3 = ~r3
                    r6 = 1198390208(0x476dfbc0, float:60923.75)
                    r3 = r3 | r6
                    r6 = r4 ^ r2
                    r2 = r2 & r4
                    r2 = r2 | r6
                    int r2 = ~r2
                    r4 = r3 ^ r2
                    r2 = r2 & r3
                    r2 = r2 | r4
                    int r2 = r2 * 45
                    r3 = r5 | r2
                    r4 = 1
                    int r3 = r3 << r4
                    r2 = r2 ^ r5
                    int r3 = r3 - r2
                    int r2 = r3 << 13
                    int r4 = ~r2
                    r4 = r4 & r3
                    int r3 = ~r3
                    r2 = r2 & r3
                    r2 = r2 | r4
                    int r3 = r2 >>> 17
                    r2 = r2 ^ r3
                    r3 = 5
                    int r3 = r2 << 5
                    int r4 = ~r3
                    r4 = r4 & r2
                    int r2 = ~r2
                    r2 = r2 & r3
                    r2 = r2 | r4
                    r3 = 1
                    r3 = r1[r3]
                    int[] r3 = (int[]) r3
                    r4 = 0
                    r3[r4] = r2
                    return r1
                L_0x411f:
                    r1 = 4
                    java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch:{ all -> 0x0056 }
                    r1 = 16777216(0x1000000, float:2.3509887E-38)
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0056 }
                    r4 = 3
                    r2[r4] = r1     // Catch:{ all -> 0x0056 }
                    r1 = -1198390209(0xffffffffb892043f, float:-6.9626134E-5)
                    java.lang.Integer r4 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0056 }
                    r1 = 2
                    r2[r1] = r4     // Catch:{ all -> 0x0056 }
                    r1 = 1
                    r2[r1] = r97     // Catch:{ all -> 0x0056 }
                    r1 = 0
                    java.lang.Integer r4 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0056 }
                    r2[r1] = r4     // Catch:{ all -> 0x0056 }
                    r1 = 2007935931(0x77aeabbb, float:7.0854903E33)
                    java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x0056 }
                    if (r1 != 0) goto L_0x41a7
                    long r6 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x0056 }
                    r8 = 0
                    int r1 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                    int r40 = r1 + 23
                    int r1 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x0056 }
                    r4 = 16
                    int r1 = r1 >> r4
                    r4 = 35514(0x8aba, float:4.9766E-41)
                    int r4 = r4 - r1
                    char r1 = (char) r4     // Catch:{ all -> 0x0056 }
                    r4 = 0
                    int r6 = android.graphics.Color.red(r4)     // Catch:{ all -> 0x0056 }
                    int r6 = 2089 - r6
                    r7 = 48
                    int r3 = android.text.TextUtils.indexOf(r3, r7, r4)     // Catch:{ all -> 0x0056 }
                    int r3 = r3 + 25
                    float r4 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x0056 }
                    r7 = 0
                    int r4 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
                    char r4 = (char) r4     // Catch:{ all -> 0x0056 }
                    int r7 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x0056 }
                    r5 = 16
                    int r5 = r7 >> 16
                    int r5 = 2065 - r5
                    java.lang.Object r3 = com.facetec.sdk.jf.e(r3, r4, r5)     // Catch:{ all -> 0x0056 }
                    java.lang.Class r3 = (java.lang.Class) r3     // Catch:{ all -> 0x0056 }
                    r4 = 4
                    java.lang.Class[] r5 = new java.lang.Class[r4]     // Catch:{ all -> 0x0056 }
                    java.lang.Class r4 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0056 }
                    r7 = 0
                    r5[r7] = r4     // Catch:{ all -> 0x0056 }
                    r7 = 1
                    r5[r7] = r3     // Catch:{ all -> 0x0056 }
                    r3 = 2
                    r5[r3] = r4     // Catch:{ all -> 0x0056 }
                    r3 = 3
                    r5[r3] = r4     // Catch:{ all -> 0x0056 }
                    r43 = -1489637483(0xffffffffa735ef95, float:-2.5248674E-15)
                    r44 = 0
                    r45 = 0
                    r41 = r1
                    r42 = r6
                    r46 = r5
                    java.lang.Object r1 = com.facetec.sdk.jf.c(r40, r41, r42, r43, r44, r45, r46)     // Catch:{ all -> 0x0056 }
                L_0x41a7:
                    java.lang.reflect.Constructor r1 = (java.lang.reflect.Constructor) r1     // Catch:{ all -> 0x0056 }
                    java.lang.Object r1 = r1.newInstance(r2)     // Catch:{ all -> 0x0056 }
                    int r2 = f11099g
                    int r2 = r2 + 81
                    int r2 = r2 % 128
                    f11100i = r2
                    r2 = 0
                    long r3 = android.widget.ExpandableListView.getPackedPositionForGroup(r2)     // Catch:{ all -> 0x42dd }
                    r5 = 0
                    int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                    java.lang.String r8 = "잇䆙㴂혿"
                    int r2 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x42dd }
                    r3 = 8
                    int r2 = r2 >> r3
                    r3 = 46652(0xb63c, float:6.5373E-41)
                    r4 = r2 ^ r3
                    r2 = r2 & r3
                    r3 = 1
                    int r2 = r2 << r3
                    int r4 = r4 + r2
                    char r9 = (char) r4     // Catch:{ all -> 0x42dd }
                    java.lang.String r10 = "෹촯㰁슶"
                    java.lang.String r11 = "ꦫ葰퐴뽁湥苴ݖ蜯⛺䡁?襷驦銻?"
                    java.lang.Object[] r2 = new java.lang.Object[r3]     // Catch:{ all -> 0x42dd }
                    r12 = r2
                    m(r7, r8, r9, r10, r11, r12)     // Catch:{ all -> 0x42dd }
                    r3 = 0
                    r2 = r2[r3]     // Catch:{ all -> 0x42dd }
                    java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x42dd }
                    java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch:{ all -> 0x42dd }
                    float r3 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x42dd }
                    r4 = 0
                    int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
                    int r3 = -r3
                    int r3 = ~r3     // Catch:{ all -> 0x42dd }
                    r4 = 1614449657(0x603a8bf9, float:5.3768445E19)
                    int r5 = r4 - r3
                    java.lang.String r6 = "잇䆙㴂혿"
                    r3 = 0
                    int r4 = android.view.KeyEvent.normalizeMetaState(r3)     // Catch:{ all -> 0x42dd }
                    int r3 = -r4
                    r4 = r3 ^ 31776(0x7c20, float:4.4528E-41)
                    r3 = r3 & 31776(0x7c20, float:4.4528E-41)
                    r7 = 1
                    int r3 = r3 << r7
                    int r4 = r4 + r3
                    char r3 = (char) r4     // Catch:{ all -> 0x42dd }
                    java.lang.String r8 = "寮㪋⁠穼"
                    java.lang.String r9 = "㓃곈쟸初Ꮨ"
                    java.lang.Object[] r4 = new java.lang.Object[r7]     // Catch:{ all -> 0x42dd }
                    r7 = r3
                    r10 = r4
                    m(r5, r6, r7, r8, r9, r10)     // Catch:{ all -> 0x42dd }
                    r3 = 0
                    r4 = r4[r3]     // Catch:{ all -> 0x42dd }
                    java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x42dd }
                    r3 = 0
                    java.lang.reflect.Method r2 = r2.getMethod(r4, r3)     // Catch:{ all -> 0x42dd }
                    r2.invoke(r1, r3)     // Catch:{ all -> 0x42dd }
                    r1 = 4
                    java.lang.Object[] r1 = new java.lang.Object[r1]
                    r2 = 1
                    int[] r3 = new int[r2]
                    r1[r2] = r3
                    int[] r3 = new int[r2]
                    r4 = 2
                    r1[r4] = r3
                    int[] r4 = new int[r2]
                    r2 = 3
                    r1[r2] = r4
                    int[] r4 = (int[]) r4
                    r2 = 0
                    r4[r2] = r2
                    int[] r3 = (int[]) r3
                    r3[r2] = r2
                    r3 = 0
                    r1[r2] = r3
                    long r2 = android.os.SystemClock.elapsedRealtime()
                    int r3 = (int) r2
                    int r2 = ~r3
                    r4 = -8701645(0xffffffffff7b3933, float:-3.3393322E38)
                    r4 = r4 | r2
                    int r4 = ~r4
                    r5 = -245133740(0xfffffffff1638e54, float:-1.1268026E30)
                    r5 = r5 | r3
                    int r5 = ~r5
                    r4 = r4 | r5
                    int r4 = r4 * 1900
                    r5 = -371609891(0xffffffffe9d9aedd, float:-3.2895334E25)
                    int r4 = r4 + r5
                    r5 = 245133739(0xe9c71ab, float:3.8566427E-30)
                    r6 = r2 | r5
                    int r6 = ~r6
                    r7 = 8701644(0x84c6cc, float:1.21936E-38)
                    r8 = r3 | r7
                    int r8 = ~r8
                    r6 = r6 | r8
                    int r6 = r6 * -950
                    int r6 = r6 + r4
                    r2 = r2 | r7
                    int r2 = ~r2
                    r3 = r3 | r5
                    int r3 = ~r3
                    r2 = r2 | r3
                    int r2 = r2 * 950
                    int r2 = r2 + r6
                    r3 = 1
                    int r4 = r2 << 1
                    int r4 = r4 - r2
                    int r2 = com.facetec.sdk.qc.b.AnonymousClass4.d()
                    int r5 = r4 * -949
                    r6 = -894025099(0xffffffffcab64275, float:-5972282.5)
                    r7 = r5 | r6
                    int r7 = r7 << r3
                    r3 = r5 ^ r6
                    int r7 = r7 - r3
                    int r3 = ~r2
                    r5 = 1198390208(0x476dfbc0, float:60923.75)
                    r5 = r5 | r3
                    int r5 = ~r5
                    int r6 = ~r4
                    r6 = r6 | r2
                    int r6 = ~r6
                    r8 = r5 ^ r6
                    r5 = r5 & r6
                    r5 = r5 | r8
                    int r5 = r5 * 1900
                    r6 = r7 | r5
                    r8 = 1
                    int r6 = r6 << r8
                    r5 = r5 ^ r7
                    int r6 = r6 - r5
                    r5 = r3 | r4
                    int r5 = ~r5
                    r7 = -1198390209(0xffffffffb892043f, float:-6.9626134E-5)
                    r8 = r2 ^ r7
                    r9 = r2 & r7
                    r7 = r8 | r9
                    int r7 = ~r7
                    r8 = r5 ^ r7
                    r5 = r5 & r7
                    r5 = r5 | r8
                    int r5 = r5 * -950
                    int r5 = -r5
                    int r5 = -r5
                    r7 = r6 | r5
                    r8 = 1
                    int r7 = r7 << r8
                    r5 = r5 ^ r6
                    int r7 = r7 - r5
                    r5 = -1198390209(0xffffffffb892043f, float:-6.9626134E-5)
                    r6 = r3 ^ r5
                    r3 = r3 & r5
                    r3 = r3 | r6
                    int r3 = ~r3
                    r5 = r4 ^ r2
                    r2 = r2 & r4
                    r2 = r2 | r5
                    int r2 = ~r2
                    r4 = r3 ^ r2
                    r2 = r2 & r3
                    r2 = r2 | r4
                    int r2 = r2 * 950
                    int r2 = r2 + r7
                    int r3 = r2 << 13
                    r4 = r2 & r3
                    int r4 = ~r4
                    r2 = r2 | r3
                    r2 = r2 & r4
                    int r3 = r2 >>> 17
                    int r4 = ~r3
                    r4 = r4 & r2
                    int r2 = ~r2
                    r2 = r2 & r3
                    r2 = r2 | r4
                    r3 = 5
                    int r3 = r2 << 5
                    r4 = r2 & r3
                    int r4 = ~r4
                    r2 = r2 | r3
                    r2 = r2 & r4
                    r3 = 1
                    r3 = r1[r3]
                    int[] r3 = (int[]) r3
                    r4 = 0
                    r3[r4] = r2
                    return r1
                L_0x42dd:
                    r0 = move-exception
                    r1 = r0
                    java.lang.Throwable r2 = r1.getCause()
                    if (r2 == 0) goto L_0x42e6
                    throw r2
                L_0x42e6:
                    throw r1
                L_0x42e7:
                    int r1 = f11099g
                    r2 = r1 | 45
                    r3 = 1
                    int r2 = r2 << r3
                    r1 = r1 ^ 45
                    int r2 = r2 - r1
                    int r2 = r2 % 128
                    f11100i = r2
                    r1 = 4
                    java.lang.Object[] r1 = new java.lang.Object[r1]
                    int[] r2 = new int[r3]
                    r1[r3] = r2
                    int[] r2 = new int[r3]
                    r4 = 2
                    r1[r4] = r2
                    int[] r4 = new int[r3]
                    r3 = 3
                    r1[r3] = r4
                    int[] r4 = (int[]) r4
                    r3 = 0
                    r4[r3] = r3
                    int[] r2 = (int[]) r2
                    r4 = 242(0xf2, float:3.39E-43)
                    r2[r3] = r4
                    r2 = 0
                    r1[r3] = r2
                    java.lang.Runtime r2 = java.lang.Runtime.getRuntime()
                    long r2 = r2.totalMemory()
                    int r3 = (int) r2
                    r2 = 396770808(0x17a63df8, float:1.0743142E-24)
                    r4 = r3 | r2
                    int r4 = r4 * -859
                    r5 = 5021562(0x4c9f7a, float:7.036707E-39)
                    int r4 = r4 + r5
                    int r5 = ~r3
                    r2 = r2 | r5
                    int r2 = ~r2
                    r6 = -388118649(0xffffffffe8ddc787, float:-8.378589E24)
                    r3 = r3 | r6
                    int r3 = ~r3
                    r2 = r2 | r3
                    int r2 = r2 * 859
                    int r2 = r2 + r4
                    r3 = 142935424(0x8850580, float:8.005939E-34)
                    r3 = r3 | r5
                    int r3 = ~r3
                    r4 = -531054073(0xffffffffe058c207, float:-6.2476217E19)
                    r3 = r3 | r4
                    r4 = 859(0x35b, float:1.204E-42)
                    r5 = -16
                    int r2 = android.support.v4.media.session.h.z(r3, r4, r2, r5)
                    r3 = -1198390209(0xffffffffb892043f, float:-6.9626134E-5)
                    r4 = r2 | r3
                    r5 = 1
                    int r4 = r4 << r5
                    r2 = r2 ^ r3
                    int r4 = r4 - r2
                    int r2 = r4 << 13
                    r3 = r4 & r2
                    int r3 = ~r3
                    r2 = r2 | r4
                    r2 = r2 & r3
                    int r3 = r2 >>> 17
                    int r4 = ~r3
                    r4 = r4 & r2
                    int r2 = ~r2
                    r2 = r2 & r3
                    r2 = r2 | r4
                    r3 = 5
                    int r3 = r2 << 5
                    r4 = r2 & r3
                    int r4 = ~r4
                    r2 = r2 | r3
                    r2 = r2 & r4
                    r3 = 1
                    r3 = r1[r3]
                    int[] r3 = (int[]) r3
                    r4 = 0
                    r3[r4] = r2
                    return r1
                L_0x436c:
                    r1 = 4
                    java.lang.Object[] r1 = new java.lang.Object[r1]
                    r2 = 1
                    int[] r3 = new int[r2]
                    r1[r2] = r3
                    int[] r3 = new int[r2]
                    r4 = 2
                    r1[r4] = r3
                    int[] r4 = new int[r2]
                    r2 = 3
                    r1[r2] = r4
                    int[] r4 = (int[]) r4
                    r2 = 0
                    r4[r2] = r2
                    int[] r3 = (int[]) r3
                    r4 = 261(0x105, float:3.66E-43)
                    r3[r2] = r4
                    r3 = 0
                    r1[r2] = r3
                    int r2 = android.os.Process.myTid()
                    int r3 = ~r2
                    r4 = -71376447(0xfffffffffbbee1c1, float:-1.9822305E36)
                    r4 = r4 | r3
                    int r4 = ~r4
                    r6 = 67175430(0x4010406, float:1.5165725E-36)
                    r4 = r4 | r6
                    r6 = 182458937(0xae01a39, float:2.1580279E-32)
                    r6 = r6 | r3
                    int r6 = ~r6
                    r4 = r4 | r6
                    r6 = -178257922(0xfffffffff55ffffe, float:-2.839537E32)
                    r2 = r2 | r6
                    int r2 = ~r2
                    r2 = r2 | r4
                    int r2 = r2 * 590
                    r6 = -860324867(0xffffffffccb87bfd, float:-9.672292E7)
                    int r2 = r2 + r6
                    int r4 = r4 * -1180
                    int r4 = r4 + r2
                    r2 = -182458938(0xfffffffff51fe5c6, float:-2.0269423E32)
                    r2 = r2 | r3
                    int r2 = ~r2
                    r6 = 71376446(0x4411e3e, float:2.2700928E-36)
                    r3 = r3 | r6
                    int r3 = ~r3
                    r2 = r2 | r3
                    int r2 = r2 * 590
                    int r2 = r2 + r4
                    r3 = 16
                    r4 = r2 | 16
                    r5 = 1
                    int r4 = r4 << r5
                    r2 = r2 ^ r3
                    int r4 = r4 - r2
                    int r2 = ~r4
                    r3 = -1198390210(0xffffffffb892043e, float:-6.962613E-5)
                    int r3 = r3 - r2
                    int r2 = r3 << 13
                    int r4 = ~r2
                    r4 = r4 & r3
                    int r3 = ~r3
                    r2 = r2 & r3
                    r2 = r2 | r4
                    int r3 = r2 >>> 17
                    r2 = r2 ^ r3
                    r3 = 5
                    int r3 = r2 << 5
                    r4 = r2 & r3
                    int r4 = ~r4
                    r2 = r2 | r3
                    r2 = r2 & r4
                    r3 = 1
                    r3 = r1[r3]
                    int[] r3 = (int[]) r3
                    r4 = 0
                    r3[r4] = r2
                    return r1
                L_0x43e5:
                    r1 = 4
                    java.lang.Object[] r1 = new java.lang.Object[r1]
                    r2 = 1
                    int[] r3 = new int[r2]
                    r1[r2] = r3
                    int[] r3 = new int[r2]
                    r4 = 2
                    r1[r4] = r3
                    int[] r4 = new int[r2]
                    r2 = 3
                    r1[r2] = r4
                    int[] r4 = (int[]) r4
                    r2 = 0
                    r4[r2] = r2
                    int[] r3 = (int[]) r3
                    r4 = 260(0x104, float:3.64E-43)
                    r3[r2] = r4
                    r3 = 0
                    r1[r2] = r3
                    r2 = 1834110088(0x6d524c88, float:4.0677733E27)
                    int r2 = android.support.v4.media.session.h.i(r2)
                    r3 = -73466761(0xfffffffffb9efc77, float:-1.651007E36)
                    r4 = r3 | r2
                    int r4 = ~r4
                    r6 = 327302144(0x13823c00, float:3.287578E-27)
                    r4 = r4 | r6
                    int r4 = r4 * -756
                    r6 = -1707550453(0xffffffff9a38d90b, float:-3.8225634E-23)
                    int r4 = r4 + r6
                    int r2 = ~r2
                    r2 = r2 | r3
                    int r2 = r2 * 756
                    int r2 = r2 + r4
                    r3 = 16
                    r4 = r2 & 16
                    r2 = r2 | r3
                    int r4 = r4 + r2
                    r2 = -1198390209(0xffffffffb892043f, float:-6.9626134E-5)
                    int r4 = r4 + r2
                    int r2 = r4 << 13
                    r3 = r4 & r2
                    int r3 = ~r3
                    r2 = r2 | r4
                    r2 = r2 & r3
                    int r3 = r2 >>> 17
                    r4 = r2 & r3
                    int r4 = ~r4
                    r2 = r2 | r3
                    r2 = r2 & r4
                    r3 = 5
                    int r3 = r2 << 5
                    int r4 = ~r3
                    r4 = r4 & r2
                    int r2 = ~r2
                    r2 = r2 & r3
                    r2 = r2 | r4
                    r3 = 1
                    r3 = r1[r3]
                    int[] r3 = (int[]) r3
                    r4 = 0
                    r3[r4] = r2
                    return r1
                L_0x444a:
                    java.lang.Throwable r2 = r1.getCause()
                    if (r2 == 0) goto L_0x4451
                    throw r2
                L_0x4451:
                    throw r1
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ea.AnonymousClass5.d$596e44df(java.lang.Object):java.lang.Object[]");
            }

            public static void init$0() {
                $$a = new byte[]{88, 60, 12, -15};
                $$b = 73;
            }

            public static void init$1() {
                $$c = new byte[]{117, -100, -47, -121};
                $$d = 61;
            }

            /* JADX WARNING: Removed duplicated region for block: B:7:0x0025  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            private static void k(int r5, short r6, byte r7, java.lang.Object[] r8) {
                /*
                    int r5 = 101 - r5
                    byte[] r0 = $$a
                    int r6 = r6 * 3
                    int r1 = r6 + 1
                    int r7 = r7 * 4
                    int r7 = 4 - r7
                    byte[] r1 = new byte[r1]
                    r2 = -1
                    if (r0 != 0) goto L_0x0015
                    r2 = r0
                    r3 = -1
                    r0 = r7
                    goto L_0x002c
                L_0x0015:
                    int r2 = r2 + 1
                    byte r3 = (byte) r5
                    r1[r2] = r3
                    if (r2 != r6) goto L_0x0025
                    java.lang.String r5 = new java.lang.String
                    r6 = 0
                    r5.<init>(r1, r6)
                    r8[r6] = r5
                    return
                L_0x0025:
                    byte r3 = r0[r7]
                    r4 = r0
                    r0 = r7
                    r7 = r3
                    r3 = r2
                    r2 = r4
                L_0x002c:
                    int r7 = -r7
                    int r5 = r5 + r7
                    int r7 = r0 + 1
                    r0 = r2
                    r2 = r3
                    goto L_0x0015
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ea.AnonymousClass5.k(int, short, byte, java.lang.Object[]):void");
            }

            private static void l(int[] iArr, int i6, Object[] objArr) {
                Class<Object> cls;
                int[] iArr2;
                int[] iArr3 = iArr;
                int i9 = 2;
                int i10 = 0;
                int i11 = 1;
                gz gzVar = new gz();
                char[] cArr = new char[4];
                char[] cArr2 = new char[(iArr3.length * 2)];
                int[] iArr4 = f11096b;
                int i12 = -1061859755;
                if (iArr4 != null) {
                    int length = iArr4.length;
                    int[] iArr5 = new int[length];
                    int i13 = 0;
                    while (i13 < length) {
                        int i14 = $11 + 9;
                        $10 = i14 % 128;
                        if (i14 % i9 != 0) {
                            try {
                                Object[] objArr2 = new Object[1];
                                objArr2[i10] = Integer.valueOf(iArr4[i13]);
                                Object c9 = jf.c(i12);
                                if (c9 == null) {
                                    byte b9 = (byte) i10;
                                    c9 = jf.c(TextUtils.lastIndexOf("", '0', i10, i10) + 25, (char) (-1 - TextUtils.lastIndexOf("", '0', i10)), ExpandableListView.getPackedPositionChild(0) + 1179, 271452795, false, $$e((byte) 10, b9, (byte) b9), new Class[]{Integer.TYPE});
                                }
                                iArr5[i13] = ((Integer) ((Method) c9).invoke((Object) null, objArr2)).intValue();
                            } catch (Throwable th) {
                                Throwable cause = th.getCause();
                                if (cause != null) {
                                    throw cause;
                                }
                                throw th;
                            }
                        } else {
                            Object[] objArr3 = {Integer.valueOf(iArr4[i13])};
                            Object c10 = jf.c(-1061859755);
                            if (c10 == null) {
                                byte b10 = (byte) 0;
                                c10 = jf.c(View.MeasureSpec.makeMeasureSpec(0, 0) + 24, (char) Color.red(0), 1179 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)), 271452795, false, $$e((byte) 10, b10, (byte) b10), new Class[]{Integer.TYPE});
                            }
                            iArr5[i13] = ((Integer) ((Method) c10).invoke((Object) null, objArr3)).intValue();
                            i13++;
                        }
                        i9 = 2;
                        i10 = 0;
                        i12 = -1061859755;
                    }
                    $10 = ($11 + 71) % 128;
                    iArr4 = iArr5;
                }
                int length2 = iArr4.length;
                int[] iArr6 = new int[length2];
                int[] iArr7 = f11096b;
                if (iArr7 != null) {
                    $11 = ($10 + 29) % 128;
                    int length3 = iArr7.length;
                    int[] iArr8 = new int[length3];
                    int i15 = 0;
                    while (i15 < length3) {
                        $11 = ($10 + 29) % 128;
                        Object[] objArr4 = new Object[i11];
                        objArr4[0] = Integer.valueOf(iArr7[i15]);
                        Object c11 = jf.c(-1061859755);
                        if (c11 == null) {
                            iArr2 = iArr7;
                            byte b11 = (byte) 0;
                            c11 = jf.c(24 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) Drawable.resolveOpacity(0, 0), (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)) + 1178, 271452795, false, $$e((byte) 10, b11, (byte) b11), new Class[]{Integer.TYPE});
                        } else {
                            iArr2 = iArr7;
                        }
                        iArr8[i15] = ((Integer) ((Method) c11).invoke((Object) null, objArr4)).intValue();
                        i15++;
                        iArr7 = iArr2;
                        i11 = 1;
                    }
                    iArr7 = iArr8;
                } else {
                    int[] iArr9 = iArr7;
                }
                char c12 = 0;
                System.arraycopy(iArr7, 0, iArr6, 0, length2);
                gzVar.f11767e = 0;
                while (true) {
                    int i16 = gzVar.f11767e;
                    if (i16 < iArr3.length) {
                        int i17 = iArr3[i16];
                        int i18 = 16;
                        char c13 = (char) (i17 >> 16);
                        cArr[c12] = c13;
                        char c14 = (char) i17;
                        cArr[1] = c14;
                        char c15 = (char) (iArr3[i16 + 1] >> 16);
                        cArr[2] = c15;
                        char c16 = (char) iArr3[i16 + 1];
                        cArr[3] = c16;
                        gzVar.f11765a = (c13 << 16) + c14;
                        gzVar.f11766d = (c15 << 16) + c16;
                        gz.c(iArr6);
                        int i19 = 0;
                        while (true) {
                            cls = Object.class;
                            if (i19 >= i18) {
                                break;
                            }
                            int i20 = gzVar.f11765a ^ iArr6[i19];
                            gzVar.f11765a = i20;
                            int b12 = gz.b(i20);
                            Object[] objArr5 = new Object[4];
                            objArr5[3] = gzVar;
                            objArr5[2] = gzVar;
                            objArr5[1] = Integer.valueOf(b12);
                            objArr5[0] = gzVar;
                            Object c17 = jf.c(1049675146);
                            if (c17 == null) {
                                byte b13 = (byte) 0;
                                byte b14 = (byte) b13;
                                c17 = jf.c(24 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (char) (ViewConfiguration.getEdgeSlop() >> 16), TextUtils.indexOf("", "") + 546, -301235804, false, $$e(b13, b14, (byte) b14), new Class[]{cls, Integer.TYPE, cls, cls});
                            }
                            int intValue = ((Integer) ((Method) c17).invoke((Object) null, objArr5)).intValue();
                            gzVar.f11765a = gzVar.f11766d;
                            gzVar.f11766d = intValue;
                            i19++;
                            i18 = 16;
                        }
                        int i21 = gzVar.f11765a;
                        int i22 = gzVar.f11766d;
                        gzVar.f11765a = i22;
                        gzVar.f11766d = i21;
                        int i23 = i21 ^ iArr6[16];
                        gzVar.f11766d = i23;
                        int i24 = i22 ^ iArr6[17];
                        gzVar.f11765a = i24;
                        cArr[0] = (char) (i24 >>> 16);
                        cArr[1] = (char) i24;
                        cArr[2] = (char) (i23 >>> 16);
                        cArr[3] = (char) i23;
                        gz.c(iArr6);
                        int i25 = gzVar.f11767e;
                        cArr2[i25 * 2] = cArr[0];
                        cArr2[(i25 * 2) + 1] = cArr[1];
                        cArr2[(i25 * 2) + 2] = cArr[2];
                        cArr2[(i25 * 2) + 3] = cArr[3];
                        Object[] objArr6 = new Object[2];
                        objArr6[1] = gzVar;
                        objArr6[0] = gzVar;
                        Object c18 = jf.c(727041434);
                        if (c18 == null) {
                            byte b15 = (byte) 2;
                            byte b16 = (byte) (b15 - 2);
                            c18 = jf.c(23 - View.combineMeasuredStates(0, 0), (char) ((ViewConfiguration.getScrollBarSize() >> 8) + 32492), (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) + 2041, -70352460, false, $$e(b15, b16, (byte) b16), new Class[]{cls, cls});
                        }
                        ((Method) c18).invoke((Object) null, objArr6);
                        c12 = 0;
                    } else {
                        objArr[0] = new String(cArr2, 0, i6);
                        return;
                    }
                }
            }

            /* JADX WARNING: type inference failed for: r27v0, types: [java.lang.String] */
            /* JADX WARNING: Unknown variable types count: 1 */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            private static void m(int r23, java.lang.String r24, char r25, java.lang.String r26, java.lang.String r27, java.lang.Object[] r28) {
                /*
                    r0 = 3
                    r1 = 2
                    r2 = 1
                    r3 = 0
                    if (r27 == 0) goto L_0x001d
                    int r4 = $10
                    int r4 = r4 + r0
                    int r5 = r4 % 128
                    $11 = r5
                    int r4 = r4 % r1
                    if (r4 != 0) goto L_0x0018
                    char[] r4 = r27.toCharArray()
                    r5 = 55
                    int r5 = r5 / r3
                    goto L_0x001f
                L_0x0018:
                    char[] r4 = r27.toCharArray()
                    goto L_0x001f
                L_0x001d:
                    r4 = r27
                L_0x001f:
                    char[] r4 = (char[]) r4
                    if (r26 == 0) goto L_0x0028
                    char[] r5 = r26.toCharArray()
                    goto L_0x002a
                L_0x0028:
                    r5 = r26
                L_0x002a:
                    char[] r5 = (char[]) r5
                    if (r24 == 0) goto L_0x003b
                    int r6 = $10
                    int r6 = r6 + 75
                    int r6 = r6 % 128
                    $11 = r6
                    char[] r6 = r24.toCharArray()
                    goto L_0x003d
                L_0x003b:
                    r6 = r24
                L_0x003d:
                    char[] r6 = (char[]) r6
                    com.facetec.sdk.he r7 = new com.facetec.sdk.he
                    r7.<init>()
                    int r8 = r5.length
                    char[] r9 = new char[r8]
                    int r10 = r6.length
                    char[] r11 = new char[r10]
                    java.lang.System.arraycopy(r5, r3, r9, r3, r8)
                    java.lang.System.arraycopy(r6, r3, r11, r3, r10)
                    char r5 = r9[r3]
                    r5 = r5 ^ r25
                    char r5 = (char) r5
                    r9[r3] = r5
                    char r5 = r11[r1]
                    r6 = r23
                    char r6 = (char) r6
                    int r5 = r5 + r6
                    char r5 = (char) r5
                    r11[r1] = r5
                    int r5 = r4.length
                    char[] r6 = new char[r5]
                    r7.f11801c = r3
                L_0x0065:
                    int r8 = r7.f11801c
                    if (r8 >= r5) goto L_0x0221
                    int r8 = $11
                    r10 = 31
                    int r8 = r8 + r10
                    int r8 = r8 % 128
                    $10 = r8
                    java.lang.Object[] r8 = new java.lang.Object[r2]     // Catch:{ all -> 0x00af }
                    r8[r3] = r7     // Catch:{ all -> 0x00af }
                    r12 = 1595978595(0x5f20b363, float:1.1579708E19)
                    java.lang.Object r12 = com.facetec.sdk.jf.c((int) r12)     // Catch:{ all -> 0x00af }
                    java.lang.Class<java.lang.Object> r13 = java.lang.Object.class
                    if (r12 != 0) goto L_0x00b2
                    int r12 = android.graphics.Color.blue(r3)     // Catch:{ all -> 0x00af }
                    int r14 = 24 - r12
                    long r15 = android.widget.ExpandableListView.getPackedPositionForGroup(r3)     // Catch:{ all -> 0x00af }
                    r17 = 0
                    r12 = 36130(0x8d22, float:5.0629E-41)
                    int r19 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
                    int r12 = r12 - r19
                    char r15 = (char) r12     // Catch:{ all -> 0x00af }
                    int r12 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x00af }
                    int r12 = r12 >> 16
                    int r16 = 120 - r12
                    java.lang.String r19 = "N"
                    java.lang.Class[] r12 = new java.lang.Class[r2]     // Catch:{ all -> 0x00af }
                    r12[r3] = r13     // Catch:{ all -> 0x00af }
                    r17 = -1883506867(0xffffffff8fbbf74d, float:-1.853488E-29)
                    r18 = 0
                    r20 = r12
                    java.lang.Object r12 = com.facetec.sdk.jf.c(r14, r15, r16, r17, r18, r19, r20)     // Catch:{ all -> 0x00af }
                    goto L_0x00b2
                L_0x00af:
                    r0 = move-exception
                    goto L_0x0219
                L_0x00b2:
                    java.lang.reflect.Method r12 = (java.lang.reflect.Method) r12     // Catch:{ all -> 0x00af }
                    r14 = 0
                    java.lang.Object r8 = r12.invoke(r14, r8)     // Catch:{ all -> 0x00af }
                    java.lang.Integer r8 = (java.lang.Integer) r8     // Catch:{ all -> 0x00af }
                    int r8 = r8.intValue()     // Catch:{ all -> 0x00af }
                    java.lang.Object[] r12 = new java.lang.Object[r2]     // Catch:{ all -> 0x00af }
                    r12[r3] = r7     // Catch:{ all -> 0x00af }
                    r15 = 2112844323(0x7def7223, float:3.9784765E37)
                    java.lang.Object r15 = com.facetec.sdk.jf.c((int) r15)     // Catch:{ all -> 0x00af }
                    java.lang.String r10 = ""
                    if (r15 != 0) goto L_0x0104
                    float r15 = android.util.TypedValue.complexToFloat(r3)     // Catch:{ all -> 0x00af }
                    r16 = 0
                    int r15 = (r15 > r16 ? 1 : (r15 == r16 ? 0 : -1))
                    int r16 = r15 + 24
                    int r15 = android.view.Gravity.getAbsoluteGravity(r3, r3)     // Catch:{ all -> 0x00af }
                    char r15 = (char) r15     // Catch:{ all -> 0x00af }
                    r1 = 48
                    int r1 = android.text.TextUtils.indexOf(r10, r1)     // Catch:{ all -> 0x00af }
                    int r1 = 521 - r1
                    int r0 = $$d     // Catch:{ all -> 0x00af }
                    r0 = r0 & 227(0xe3, float:3.18E-43)
                    byte r0 = (byte) r0     // Catch:{ all -> 0x00af }
                    byte r14 = (byte) r3     // Catch:{ all -> 0x00af }
                    byte r3 = (byte) r14     // Catch:{ all -> 0x00af }
                    java.lang.String r21 = $$e(r0, r14, r3)     // Catch:{ all -> 0x00af }
                    java.lang.Class[] r0 = new java.lang.Class[r2]     // Catch:{ all -> 0x00af }
                    r3 = 0
                    r0[r3] = r13     // Catch:{ all -> 0x00af }
                    r19 = -1384892915(0xffffffffad74360d, float:-1.3881796E-11)
                    r20 = 0
                    r17 = r15
                    r18 = r1
                    r22 = r0
                    java.lang.Object r15 = com.facetec.sdk.jf.c(r16, r17, r18, r19, r20, r21, r22)     // Catch:{ all -> 0x00af }
                L_0x0104:
                    java.lang.reflect.Method r15 = (java.lang.reflect.Method) r15     // Catch:{ all -> 0x00af }
                    r0 = 0
                    java.lang.Object r1 = r15.invoke(r0, r12)     // Catch:{ all -> 0x00af }
                    java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ all -> 0x00af }
                    int r0 = r1.intValue()     // Catch:{ all -> 0x00af }
                    int r1 = r7.f11801c
                    int r1 = r1 % 4
                    char r1 = r9[r1]
                    int r1 = r1 * 32718
                    char r3 = r11[r8]
                    r12 = 3
                    java.lang.Object[] r14 = new java.lang.Object[r12]     // Catch:{ all -> 0x00af }
                    java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x00af }
                    r12 = 2
                    r14[r12] = r3     // Catch:{ all -> 0x00af }
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x00af }
                    r14[r2] = r1     // Catch:{ all -> 0x00af }
                    r1 = 0
                    r14[r1] = r7     // Catch:{ all -> 0x00af }
                    r3 = 377803504(0x1684d2f0, float:2.145887E-25)
                    java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x00af }
                    if (r3 != 0) goto L_0x0174
                    int r3 = android.text.TextUtils.getOffsetBefore(r10, r1)     // Catch:{ all -> 0x00af }
                    int r15 = 24 - r3
                    int r3 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x00af }
                    int r3 = r3 >> 8
                    r10 = 65173(0xfe95, float:9.1327E-41)
                    int r10 = r10 - r3
                    char r3 = (char) r10     // Catch:{ all -> 0x00af }
                    int r10 = android.view.View.resolveSize(r1, r1)     // Catch:{ all -> 0x00af }
                    int r10 = 713 - r10
                    r12 = 27
                    byte r12 = (byte) r12     // Catch:{ all -> 0x00af }
                    byte r2 = (byte) r1     // Catch:{ all -> 0x00af }
                    byte r1 = (byte) r2     // Catch:{ all -> 0x00af }
                    java.lang.String r20 = $$e(r12, r2, r1)     // Catch:{ all -> 0x00af }
                    r1 = 3
                    java.lang.Class[] r2 = new java.lang.Class[r1]     // Catch:{ all -> 0x00af }
                    r1 = 0
                    r2[r1] = r13     // Catch:{ all -> 0x00af }
                    java.lang.Class r1 = java.lang.Integer.TYPE     // Catch:{ all -> 0x00af }
                    r12 = 1
                    r2[r12] = r1     // Catch:{ all -> 0x00af }
                    r12 = 2
                    r2[r12] = r1     // Catch:{ all -> 0x00af }
                    r18 = -971008290(0xffffffffc61f96de, float:-10213.717)
                    r19 = 0
                    r16 = r3
                    r17 = r10
                    r21 = r2
                    java.lang.Object r3 = com.facetec.sdk.jf.c(r15, r16, r17, r18, r19, r20, r21)     // Catch:{ all -> 0x00af }
                L_0x0174:
                    java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x00af }
                    r1 = 0
                    r3.invoke(r1, r14)     // Catch:{ all -> 0x00af }
                    char r1 = r9[r0]
                    int r1 = r1 * 32718
                    char r2 = r11[r8]
                    r3 = 2
                    java.lang.Object[] r8 = new java.lang.Object[r3]     // Catch:{ all -> 0x00af }
                    java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x00af }
                    r3 = 1
                    r8[r3] = r2     // Catch:{ all -> 0x00af }
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x00af }
                    r2 = 0
                    r8[r2] = r1     // Catch:{ all -> 0x00af }
                    r1 = 860370357(0x334835b5, float:4.6614975E-8)
                    java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x00af }
                    if (r1 != 0) goto L_0x01d1
                    int r1 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x00af }
                    int r1 = r1 >> 24
                    int r12 = 24 - r1
                    int r1 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x00af }
                    int r1 = r1 >> 16
                    char r13 = (char) r1     // Catch:{ all -> 0x00af }
                    int r1 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x00af }
                    int r1 = r1 >> 8
                    int r14 = 617 - r1
                    r1 = 31
                    byte r1 = (byte) r1     // Catch:{ all -> 0x00af }
                    r2 = 0
                    byte r3 = (byte) r2     // Catch:{ all -> 0x00af }
                    byte r10 = (byte) r3     // Catch:{ all -> 0x00af }
                    java.lang.String r17 = $$e(r1, r3, r10)     // Catch:{ all -> 0x00af }
                    r3 = 2
                    java.lang.Class[] r1 = new java.lang.Class[r3]     // Catch:{ all -> 0x00af }
                    java.lang.Class r10 = java.lang.Integer.TYPE     // Catch:{ all -> 0x00af }
                    r1[r2] = r10     // Catch:{ all -> 0x00af }
                    r2 = 1
                    r1[r2] = r10     // Catch:{ all -> 0x00af }
                    r15 = -472682085(0xffffffffe3d3719b, float:-7.800898E21)
                    r16 = 0
                    r18 = r1
                    java.lang.Object r1 = com.facetec.sdk.jf.c(r12, r13, r14, r15, r16, r17, r18)     // Catch:{ all -> 0x00af }
                    goto L_0x01d2
                L_0x01d1:
                    r3 = 2
                L_0x01d2:
                    java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x00af }
                    r2 = 0
                    java.lang.Object r1 = r1.invoke(r2, r8)     // Catch:{ all -> 0x00af }
                    java.lang.Character r1 = (java.lang.Character) r1     // Catch:{ all -> 0x00af }
                    char r1 = r1.charValue()     // Catch:{ all -> 0x00af }
                    r11[r0] = r1
                    char r1 = r7.f11800b
                    r9[r0] = r1
                    int r0 = r7.f11801c
                    char r2 = r4[r0]
                    r1 = r1 ^ r2
                    long r1 = (long) r1
                    long r12 = f11097c
                    r14 = -2903899044647999177(0xd7b347345428e937, double:-2.967177653669072E114)
                    long r12 = r12 ^ r14
                    long r1 = r1 ^ r12
                    int r8 = f11095a
                    long r12 = (long) r8
                    long r12 = r12 ^ r14
                    int r8 = (int) r12
                    long r12 = (long) r8
                    long r1 = r1 ^ r12
                    char r8 = f11098e
                    long r12 = (long) r8
                    long r12 = r12 ^ r14
                    int r8 = (int) r12
                    char r8 = (char) r8
                    long r12 = (long) r8
                    long r1 = r1 ^ r12
                    int r2 = (int) r1
                    char r1 = (char) r2
                    r6[r0] = r1
                    r1 = 1
                    int r0 = r0 + r1
                    r7.f11801c = r0
                    int r0 = $10
                    r2 = 3
                    int r0 = r0 + r2
                    int r0 = r0 % 128
                    $11 = r0
                    r0 = 3
                    r1 = 2
                    r2 = 1
                    r3 = 0
                    goto L_0x0065
                L_0x0219:
                    java.lang.Throwable r1 = r0.getCause()
                    if (r1 == 0) goto L_0x0220
                    throw r1
                L_0x0220:
                    throw r0
                L_0x0221:
                    java.lang.String r0 = new java.lang.String
                    r0.<init>(r6)
                    r1 = 0
                    r28[r1] = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ea.AnonymousClass5.m(int, java.lang.String, char, java.lang.String, java.lang.String, java.lang.Object[]):void");
            }

            public final /* synthetic */ void b(gr grVar, Object obj) {
                int i6 = f11100i + 71;
                f11099g = i6 % 128;
                AtomicLong atomicLong = (AtomicLong) obj;
                if (i6 % 2 == 0) {
                    ey.this.b(grVar, Long.valueOf(atomicLong.get()));
                    int i9 = f11100i + 109;
                    f11099g = i9 % 128;
                    if (i9 % 2 != 0) {
                        int i10 = 13 / 0;
                        return;
                    }
                    return;
                }
                ey.this.b(grVar, Long.valueOf(atomicLong.get()));
                throw null;
            }

            public final /* synthetic */ Object b(gm gmVar) {
                AtomicLong atomicLong = new AtomicLong(((Number) ey.this.b(gmVar)).longValue());
                f11099g = (f11100i + 119) % 128;
                return atomicLong;
            }
        }.e()));
        arrayList2.add(gd.d(AtomicLongArray.class, new ey<AtomicLongArray>() {

            /* renamed from: b  reason: collision with root package name */
            public static int f11087b;

            /* renamed from: c  reason: collision with root package name */
            public static int f11088c;

            public final /* synthetic */ void b(gr grVar, Object obj) {
                AtomicLongArray atomicLongArray = (AtomicLongArray) obj;
                grVar.e();
                int length = atomicLongArray.length();
                for (int i6 = 0; i6 < length; i6++) {
                    ey.this.b(grVar, Long.valueOf(atomicLongArray.get(i6)));
                }
                grVar.a();
            }

            public final /* synthetic */ Object b(gm gmVar) {
                ArrayList arrayList = new ArrayList();
                gmVar.a();
                while (gmVar.d()) {
                    arrayList.add(Long.valueOf(((Number) ey.this.b(gmVar)).longValue()));
                }
                gmVar.e();
                int size = arrayList.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i6 = 0; i6 < size; i6++) {
                    atomicLongArray.set(i6, ((Long) arrayList.get(i6)).longValue());
                }
                return atomicLongArray;
            }

            public static int b() {
                int i6 = f11087b;
                int i9 = i6 % 5504399;
                f11087b = i6 + 1;
                if (i9 != 0) {
                    return f11088c;
                }
                int i10 = (int) Runtime.getRuntime().totalMemory();
                f11088c = i10;
                return i10;
            }
        }.e()));
        arrayList2.add(gd.f11542i);
        arrayList2.add(gd.f11545m);
        arrayList2.add(gd.f11551s);
        arrayList2.add(gd.f11552t);
        arrayList2.add(gd.d(BigDecimal.class, gd.f11547o));
        arrayList2.add(gd.d(BigInteger.class, gd.f11550r));
        arrayList2.add(gd.d(fg.class, gd.f11549q));
        arrayList2.add(gd.f11555w);
        arrayList2.add(gd.f11554v);
        arrayList2.add(gd.f11556y);
        arrayList2.add(gd.f11553u);
        arrayList2.add(gd.f11557z);
        arrayList2.add(gd.x);
        arrayList2.add(gd.f11538e);
        arrayList2.add(fq.f11374a);
        arrayList2.add(gd.f11514D);
        if (gl.f11708d) {
            arrayList2.add(gl.f11709e);
            arrayList2.add(gl.f11706b);
            arrayList2.add(gl.f11710g);
        }
        arrayList2.add(fo.f11360c);
        arrayList2.add(gd.f11535b);
        arrayList2.add(new fp(this.f11067g));
        arrayList2.add(new fu(this.f11067g, z17));
        ft ftVar = new ft(this.f11067g);
        this.f11069i = ftVar;
        arrayList2.add(ftVar);
        arrayList2.add(gd.f11511A);
        arrayList2.add(new ga(this.f11067g, eeVar, ffVar, this.f11069i, list4));
        this.j = Collections.unmodifiableList(arrayList2);
    }

    private void e(ej ejVar, gr grVar) {
        boolean i6 = grVar.i();
        grVar.e(true);
        boolean h5 = grVar.h();
        grVar.c(this.f11078s);
        boolean g5 = grVar.g();
        grVar.b(this.f11070k);
        try {
            fm.a(ejVar, grVar);
            grVar.e(i6);
            grVar.c(h5);
            grVar.b(g5);
        } catch (IOException e9) {
            throw new eg((Throwable) e9);
        } catch (AssertionError e10) {
            StringBuilder sb = new StringBuilder("AssertionError (GSON 2.10): ");
            sb.append(e10.getMessage());
            AssertionError assertionError = new AssertionError(sb.toString());
            assertionError.initCause(e10);
            throw assertionError;
        } catch (Throwable th) {
            grVar.e(i6);
            grVar.c(h5);
            grVar.b(g5);
            throw th;
        }
    }

    public final String c(Object obj) {
        if (obj == null) {
            return c((ej) ek.f11144b);
        }
        return c(obj, (Type) obj.getClass());
    }

    private String c(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        e(obj, type, stringWriter);
        return stringWriter.toString();
    }

    public final String c(ej ejVar) {
        StringWriter stringWriter = new StringWriter();
        d(ejVar, stringWriter);
        return stringWriter.toString();
    }

    private gr c(Writer writer) {
        if (this.f11073n) {
            writer.write(")]}'\n");
        }
        gr grVar = new gr(writer);
        if (this.f11075p) {
            grVar.c("  ");
        }
        grVar.c(this.f11078s);
        grVar.e(this.f11076q);
        grVar.b(this.f11070k);
        return grVar;
    }

    private <T> T a(String str, gj<T> gjVar) {
        if (str == null) {
            return null;
        }
        return a((Reader) new StringReader(str), gjVar);
    }

    public final ej d(Object obj) {
        if (obj == null) {
            return ek.f11144b;
        }
        return e(obj, (Type) obj.getClass());
    }

    private <T> T a(Reader reader, gj<T> gjVar) {
        gm d9 = d(reader);
        T c9 = c(d9, gjVar);
        c((Object) c9, d9);
        return c9;
    }

    private static void c(Object obj, gm gmVar) {
        if (obj != null) {
            try {
                if (gmVar.h() != gi.END_DOCUMENT) {
                    throw new ep("JSON document was not fully consumed.");
                }
            } catch (gq e9) {
                throw new ep((Throwable) e9);
            } catch (IOException e10) {
                throw new eg((Throwable) e10);
            }
        }
    }

    private void d(ej ejVar, Appendable appendable) {
        try {
            e(ejVar, c(fm.a(appendable)));
        } catch (IOException e9) {
            throw new eg((Throwable) e9);
        }
    }

    public final <T> T e(String str, Class<T> cls) {
        return fn.e(cls).cast(a(str, gj.a(cls)));
    }

    private gm d(Reader reader) {
        gm gmVar = new gm(reader);
        gmVar.b(this.f11076q);
        return gmVar;
    }

    private <T> T c(gm gmVar, gj<T> gjVar) {
        boolean p5 = gmVar.p();
        gmVar.b(true);
        try {
            gmVar.h();
            T b9 = d(gjVar).b(gmVar);
            gmVar.b(p5);
            return b9;
        } catch (EOFException e9) {
            if (1 != 0) {
                gmVar.b(p5);
                return null;
            }
            throw new ep((Throwable) e9);
        } catch (IllegalStateException e10) {
            throw new ep((Throwable) e10);
        } catch (IOException e11) {
            throw new ep((Throwable) e11);
        } catch (AssertionError e12) {
            StringBuilder sb = new StringBuilder("AssertionError (GSON 2.10): ");
            sb.append(e12.getMessage());
            AssertionError assertionError = new AssertionError(sb.toString());
            assertionError.initCause(e12);
            throw assertionError;
        } catch (Throwable th) {
            gmVar.b(p5);
            throw th;
        }
    }
}
