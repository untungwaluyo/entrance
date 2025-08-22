package com.facetec.sdk;

import android.content.Context;
import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.support.v4.media.session.h;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.facebook.stetho.server.http.HttpStatus;
import com.facetec.sdk.bu;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

public final class gd {

    /* renamed from: A  reason: collision with root package name */
    public static final ex f11511A = new ex() {

        /* renamed from: a  reason: collision with root package name */
        public static int f11601a;

        /* renamed from: b  reason: collision with root package name */
        public static int f11602b;

        public static int b() {
            int i6 = f11602b;
            int i9 = i6 % 5063049;
            f11602b = i6 + 1;
            if (i9 != 0) {
                return f11601a;
            }
            int elapsedRealtime = (int) SystemClock.elapsedRealtime();
            f11601a = elapsedRealtime;
            return elapsedRealtime;
        }

        /* JADX WARNING: type inference failed for: r3v0, types: [com.facetec.sdk.gj, com.facetec.sdk.gj<T>] */
        /* JADX WARNING: Unknown variable types count: 1 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final <T> com.facetec.sdk.ey<T> a(com.facetec.sdk.ea r2, com.facetec.sdk.gj<T> r3) {
            /*
                r1 = this;
                java.lang.Class r2 = r3.d()
                java.lang.Class<java.lang.Enum> r3 = java.lang.Enum.class
                boolean r0 = r3.isAssignableFrom(r2)
                if (r0 == 0) goto L_0x001f
                if (r2 != r3) goto L_0x000f
                goto L_0x001f
            L_0x000f:
                boolean r3 = r2.isEnum()
                if (r3 != 0) goto L_0x0019
                java.lang.Class r2 = r2.getSuperclass()
            L_0x0019:
                com.facetec.sdk.gd$a r3 = new com.facetec.sdk.gd$a
                r3.<init>(r2)
                return r3
            L_0x001f:
                r2 = 0
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.gd.AnonymousClass24.a(com.facetec.sdk.ea, com.facetec.sdk.gj):com.facetec.sdk.ey");
        }
    };

    /* renamed from: B  reason: collision with root package name */
    public static final ex f11512B;

    /* renamed from: C  reason: collision with root package name */
    public static final ey<ej> f11513C;

    /* renamed from: D  reason: collision with root package name */
    public static final ex f11514D;

    /* renamed from: E  reason: collision with root package name */
    private static ey<Boolean> f11515E = new ey<Boolean>() {

        /* renamed from: b  reason: collision with root package name */
        public static int f11590b;

        /* renamed from: d  reason: collision with root package name */
        public static int f11591d;

        public static int a() {
            int i6 = f11591d;
            int i9 = i6 % 7225999;
            f11591d = i6 + 1;
            if (i9 != 0) {
                return f11590b;
            }
            int myUid = Process.myUid();
            f11590b = myUid;
            return myUid;
        }

        public final /* synthetic */ void b(gr grVar, Object obj) {
            grVar.e((Boolean) obj);
        }

        public final /* synthetic */ Object b(gm gmVar) {
            gi h5 = gmVar.h();
            if (h5 == gi.NULL) {
                gmVar.m();
                return null;
            } else if (h5 == gi.STRING) {
                return Boolean.valueOf(Boolean.parseBoolean(gmVar.f()));
            } else {
                return Boolean.valueOf(gmVar.g());
            }
        }
    };

    /* renamed from: F  reason: collision with root package name */
    private static ey<Class> f11516F;

    /* renamed from: G  reason: collision with root package name */
    private static ey<Number> f11517G;

    /* renamed from: H  reason: collision with root package name */
    private static ey<BitSet> f11518H;

    /* renamed from: I  reason: collision with root package name */
    private static ey<Number> f11519I;

    /* renamed from: J  reason: collision with root package name */
    private static ey<Character> f11520J;

    /* renamed from: K  reason: collision with root package name */
    private static ey<AtomicBoolean> f11521K;

    /* renamed from: L  reason: collision with root package name */
    private static ey<Number> f11522L;

    /* renamed from: M  reason: collision with root package name */
    private static ey<AtomicIntegerArray> f11523M;

    /* renamed from: N  reason: collision with root package name */
    private static ey<AtomicInteger> f11524N;

    /* renamed from: O  reason: collision with root package name */
    private static ey<StringBuffer> f11525O;

    /* renamed from: P  reason: collision with root package name */
    private static ey<String> f11526P = new ey<String>() {

        /* renamed from: d  reason: collision with root package name */
        public static int f11645d;

        /* renamed from: e  reason: collision with root package name */
        public static int f11646e;

        public final /* bridge */ /* synthetic */ void b(gr grVar, Object obj) {
            grVar.b((String) obj);
        }

        public final /* synthetic */ Object b(gm gmVar) {
            gi h5 = gmVar.h();
            if (h5 == gi.NULL) {
                gmVar.m();
                return null;
            } else if (h5 == gi.BOOLEAN) {
                return Boolean.toString(gmVar.g());
            } else {
                return gmVar.f();
            }
        }

        public static int b() {
            int i6 = f11645d;
            int i9 = i6 % 9831497;
            f11645d = i6 + 1;
            if (i9 != 0) {
                return f11646e;
            }
            int id2 = (int) Thread.currentThread().getId();
            f11646e = id2;
            return id2;
        }
    };
    private static ey<URI> Q;

    /* renamed from: R  reason: collision with root package name */
    private static ey<StringBuilder> f11527R;

    /* renamed from: S  reason: collision with root package name */
    private static ey<URL> f11528S;

    /* renamed from: T  reason: collision with root package name */
    private static ey<Locale> f11529T;

    /* renamed from: U  reason: collision with root package name */
    private static ey<Currency> f11530U;

    /* renamed from: V  reason: collision with root package name */
    private static ey<UUID> f11531V;

    /* renamed from: W  reason: collision with root package name */
    private static ey<Calendar> f11532W;

    /* renamed from: X  reason: collision with root package name */
    private static ey<InetAddress> f11533X;

    /* renamed from: a  reason: collision with root package name */
    public static final ex f11534a;

    /* renamed from: b  reason: collision with root package name */
    public static final ex f11535b;

    /* renamed from: c  reason: collision with root package name */
    public static final ex f11536c = d(Boolean.TYPE, Boolean.class, f11515E);

    /* renamed from: d  reason: collision with root package name */
    public static final ey<Boolean> f11537d = new ey<Boolean>() {

        /* renamed from: a  reason: collision with root package name */
        public static int f11616a;

        /* renamed from: c  reason: collision with root package name */
        public static int f11617c;

        public static int c() {
            int i6 = f11616a;
            int i9 = i6 % 6838699;
            f11616a = i6 + 1;
            if (i9 != 0) {
                return f11617c;
            }
            int myTid = Process.myTid();
            f11617c = myTid;
            return myTid;
        }

        public final /* synthetic */ void b(gr grVar, Object obj) {
            Boolean bool = (Boolean) obj;
            grVar.b(bool == null ? "null" : bool.toString());
        }

        public final /* synthetic */ Object b(gm gmVar) {
            if (gmVar.h() != gi.NULL) {
                return Boolean.valueOf(gmVar.f());
            }
            gmVar.m();
            return null;
        }
    };

    /* renamed from: e  reason: collision with root package name */
    public static final ex f11538e;

    /* renamed from: f  reason: collision with root package name */
    public static final ex f11539f;

    /* renamed from: g  reason: collision with root package name */
    public static final ex f11540g;

    /* renamed from: h  reason: collision with root package name */
    public static final ex f11541h;

    /* renamed from: i  reason: collision with root package name */
    public static final ex f11542i;
    public static final ex j;

    /* renamed from: k  reason: collision with root package name */
    public static final ey<Number> f11543k = new ey<Number>() {

        /* renamed from: b  reason: collision with root package name */
        public static int f11641b;

        /* renamed from: e  reason: collision with root package name */
        public static int f11642e;

        public static int c() {
            int i6 = f11642e;
            int i9 = i6 % 8600084;
            f11642e = i6 + 1;
            if (i9 != 0) {
                return f11641b;
            }
            int freeMemory = (int) Runtime.getRuntime().freeMemory();
            f11641b = freeMemory;
            return freeMemory;
        }

        public final /* synthetic */ void b(gr grVar, Object obj) {
            Number number = (Number) obj;
            if (number == null) {
                grVar.f();
                return;
            }
            if (!(number instanceof Float)) {
                number = Float.valueOf(number.floatValue());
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

    /* renamed from: l  reason: collision with root package name */
    public static final ey<Number> f11544l = new ey<Number>() {

        /* renamed from: b  reason: collision with root package name */
        public static int f11586b;

        /* renamed from: c  reason: collision with root package name */
        public static int f11587c;

        public static int c() {
            int i6 = f11587c;
            int i9 = i6 % 9639502;
            f11587c = i6 + 1;
            if (i9 != 0) {
                return f11586b;
            }
            int priority = Thread.currentThread().getPriority();
            f11586b = priority;
            return priority;
        }

        private static Number d(gm gmVar) {
            if (gmVar.h() == gi.NULL) {
                gmVar.m();
                return null;
            }
            try {
                return Long.valueOf(gmVar.o());
            } catch (NumberFormatException e9) {
                throw new ep((Throwable) e9);
            }
        }

        public final /* synthetic */ Object b(gm gmVar) {
            return d(gmVar);
        }

        public final /* synthetic */ void b(gr grVar, Object obj) {
            Number number = (Number) obj;
            if (number == null) {
                grVar.f();
            } else {
                grVar.c(number.longValue());
            }
        }
    };

    /* renamed from: m  reason: collision with root package name */
    public static final ex f11545m;

    /* renamed from: n  reason: collision with root package name */
    public static final ey<Number> f11546n = new ey<Number>() {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10 = 0;
        private static int $11 = 1;

        /* renamed from: a  reason: collision with root package name */
        private static int f11558a = 11143812;

        /* renamed from: b  reason: collision with root package name */
        private static boolean f11559b = true;

        /* renamed from: c  reason: collision with root package name */
        private static char[] f11560c = {2586, 2581, 2646, 2580, 2600, 2591, 2601, 2584, 2585, 2563, 2607, 2583, 2603, 2582, 2606, 2645, 2579, 2576, 2577, 2647, 2602, 2605, 2649, 2597, 2589, 2604, 2562, 2654, 2588, 2590, 2593, 2644, 2627, 2599, 2641, 2578, 2616};

        /* renamed from: d  reason: collision with root package name */
        private static char[] f11561d = {25502, 25365, 25399, 25392, 25353, 25362, 25360, 25366, 25361, 25362, 25360, 25560, 25484, 25479, 25482, 25477, 25483, 25553, 25481, 25487, 25482, 25479, 25477, 25484, 25487, 25536, 25478, 25444, 25450, 25443, 25443, 25451, 25448, 25443, 25498, 25499, 25441, 25445, 25503, 25503, 25473, 25477, 25443, 25440, 25440, 25501, 25444, 25445, 25594, 25459, 25284, 25341, 25338, 25335, 25330, 25329, 25328, 25441, 25318, 25312, 25323, 25321, 25320, 25329, 25326, 25320, 25566, 25494, 25494, 25495, 25489, 25492, 25558, 25484, 25522, 25514, 25478, 25473, 25481, 25484, 25512, 25522, 25480, 25476, 25481, 25473, 25391, 25462, 25288, 25290, 25288, 25285, 25283, 25280, 25316, 25327, 25285, 25502, 25371, 25370, 25363, 25360, 25363, 25357, 25366, 25451, 25445, 25497, 25449, 25496, 25502, 25441, 25441, 25444, 25496, 25503, 25444, 25562, 25491, 25490, 25480, 25478, 25483, 25487, 25486, 25482, 25478, 25481, 25481, 25481, 25490, 25563, 25487, 25481, 25489, 25488, 25477, 25482, 25502, 25328, 25296, 25302, 25298, 25302, 25306, 25523, 25409, 25558, 25484, 25480, 25482, 25480, 25478, 25472, 25483, 25489, 25593, 25517, 25484, 25480, 25482, 25480, 25478, 25472, 25483, 25489, 25557, 25491, 25494, 25485, 25487, 25482, 25477, 25489, 25492, 25483, 25475, 25483, 25481, 25490, 25561, 25487, 25478, 25515, 25555, 25514, 25516, 25483, 25486, 25489, 25492, 25492, 25523, 25516, 25481, 25542, 25481, 25458, 25458, 25455, 25444, 25441, 25482, 25487, 25445, 25501, 25447, 25567, 25500, 25446, 25477, 25480, 25563, 25490, 25516, 25514, 25481, 25485, 25480, 25482, 25515, 25513, 25481, 25491, 25489, 25556, 25487, 25483, 25476, 25481, 25484, 25477, 25487, 25484, 25473, 25483, 25563, 25522, 25514, 25486, 25494, 25522, 25523, 25484, 25481, 25481, 25481, 25484, 25484, 25483, 25473, 25472, 25475, 25480, 25557, 25484, 25491, 25489, 25486, 25480, 25481, 25529, 25394, 25355, 25363, 25363, 25389, 25398, 25366, 25362, 25355, 25359, 25398, 25389, 25358, 25360, 25399, 25447, 25316, 25321, 25360, 25394, 25357, 25563, 25492, 25492, 25523, 25549, 25512, 25479, 25473, 25480, 25485, 25480, 25479, 25473, 25512, 25516, 25481, 25479, 25514, 25516, 25483, 25486, 25589, 25523, 25492, 25492, 25489, 25486, 25483, 25516, 25521, 25487, 25479, 25481, 25516, 25560, 25494, 25488, 25522, 25514, 25479, 25481, 25516, 25549, 25452, 25342, 25336, 25336, 25337, 25333, 25365, 25533, 25436, 25430, 25431, 25436};

        /* renamed from: e  reason: collision with root package name */
        private static boolean f11562e = true;

        /* renamed from: g  reason: collision with root package name */
        private static int f11563g = 1;

        /* renamed from: h  reason: collision with root package name */
        private static int f11564h = 0;

        /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String $$e(short r6, byte r7, int r8) {
            /*
                int r6 = 119 - r6
                int r7 = r7 * 4
                int r0 = 1 - r7
                int r8 = r8 * 2
                int r8 = r8 + 4
                byte[] r1 = $$c
                byte[] r0 = new byte[r0]
                r2 = 0
                int r7 = 0 - r7
                if (r1 != 0) goto L_0x0017
                r3 = r1
                r4 = 0
                r1 = r8
                goto L_0x002b
            L_0x0017:
                r3 = 0
            L_0x0018:
                byte r4 = (byte) r6
                r0[r3] = r4
                int r4 = r3 + 1
                if (r3 != r7) goto L_0x0025
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                return r6
            L_0x0025:
                byte r3 = r1[r8]
                r5 = r1
                r1 = r6
                r6 = r3
                r3 = r5
            L_0x002b:
                int r8 = r8 + 1
                int r6 = r6 + r1
                r1 = r3
                r3 = r4
                goto L_0x0018
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.gd.AnonymousClass1.$$e(short, byte, int):java.lang.String");
        }

        static {
            init$1();
            init$0();
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r37v0, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v5, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v222, resolved type: java.lang.Object[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r27v0, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r46v10, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v78, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v165, resolved type: java.lang.Object[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v274, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v275, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v294, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v295, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v204, resolved type: java.lang.Object[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v344, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v339, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v8, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v390, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v391, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v44, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v45, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v356, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v19, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v203, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v204, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r40v24, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r40v25, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r40v27, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r40v28, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v480, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v639, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v656, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v658, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v663, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v181, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v696, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v182, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v183, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v697, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v698, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v699, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v24, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v25, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v26, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v11, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v12, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v14, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v222, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v264, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v31, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v32, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v33, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v793, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v794, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v795, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v2, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v3, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v274, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v275, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v995, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v997, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v998, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v1000, resolved type: java.lang.String} */
        /* JADX WARNING: Code restructure failed: missing block: B:149:0x1121, code lost:
            if (((r1 | (((((~(-424704679 | r7)) | 1861931088) * 68) + (((~(2147154678 | r7)) * -68) + ((((~(r4 | 424704678)) | ((~(-285223591 | r7)) | 1722450000)) * -68) + 1985331385))) & r5)) != 477111747 ? (char) 18 : 20) != 20) goto L_0x1123;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:158:0x123f, code lost:
            if ((r1 | (r4 & (((((~(r6 | 886104661)) | 594176) | r8) * 594) + (((((~(r5 | 886104661)) | 335577089) | r8) * 594) + ((((~(-886104662 | r6)) | 335577089) * -1188) - 1960679885))))) == 477111747) goto L_0x1241;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:159:0x1241, code lost:
            r1 = 0;
            r4 = 0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:161:0x1245, code lost:
            if (r1 >= 28) goto L_0x13cd;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:162:0x1247, code lost:
            r5 = r3[r1];
            r8 = new java.lang.Object[1];
            l((java.lang.String) null, (int[]) null, 127 - android.text.TextUtils.getTrimmedLength(r2), "", r8);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:164:?, code lost:
            r8 = new java.lang.Object[]{((java.lang.String) r8[0]).concat(java.lang.String.valueOf(r5))};
            r5 = com.facetec.sdk.jf.c(1072162292);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:165:0x1270, code lost:
            if (r5 != null) goto L_0x12aa;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:166:0x1272, code lost:
            r6 = (byte) 0;
            r14 = new java.lang.Object[1];
            i(r6, (byte) r6, (byte) $$a.length, r14);
            r5 = com.facetec.sdk.jf.c(23 - (android.view.ViewConfiguration.getPressedStateDuration() >> 16), (char) ((android.view.ViewConfiguration.getFadingEdgeLength() >> 16) + 24219), 2019 - (android.view.ViewConfiguration.getLongPressTimeout() >> 16), -277044774, false, (java.lang.String) r14[0], new java.lang.Class[]{r34});
         */
        /* JADX WARNING: Code restructure failed: missing block: B:167:0x12aa, code lost:
            r5 = ((java.lang.Long) ((java.lang.reflect.Method) r5).invoke((java.lang.Object) null, r8)).longValue();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:168:0x12b7, code lost:
            r7 = (long) 779741525;
            r35 = r7 ^ r37;
            r9 = (long) ((int) android.os.Process.getElapsedCpuTime());
            r11 = ((((long) 302) * (((r5 | r9) ^ r37) | (((r5 ^ r37) | r7) ^ r37))) + ((((long) -604) * (((r35 | r5) | r9) ^ r37)) + ((((long) -302) * ((((r35 | (r9 ^ r37)) | r5) ^ r37) | (((r7 | r5) | r9) ^ r37))) + ((((long) -301) * r5) + (((long) 303) * r7))))) + ((long) -1523794165);
            r7 = (int) android.os.Process.getElapsedCpuTime();
            r6 = ~r7;
            r5 = ((int) (r11 >> 32)) & (((((~(r6 | 2146434558)) | 711306326) | (~(r7 | -997174647))) * 717) + (((((~(r6 | -997174647)) | 711306326) | (~(2146434558 | r7))) * 717) + 1917335681));
            r8 = (int) java.lang.Thread.currentThread().getId();
            r7 = ~r8;
            r6 = ((int) r11) & ((((~(r7 | -1140971640)) | (~(r8 | 296254770))) * 959) + ((((~(296254770 | r7)) | (~(-1140971640 | r8))) * 959) + 228116121));
         */
        /* JADX WARNING: Code restructure failed: missing block: B:169:0x135c, code lost:
            if (((r5 & r6) | (r5 ^ r6)) != 0) goto L_0x136f;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:170:0x135e, code lost:
            r5 = f11563g + 45;
            f11564h = r5 % 128;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:171:0x1368, code lost:
            if ((r5 % 2) == 0) goto L_0x136c;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:172:0x136a, code lost:
            r5 = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:173:0x136c, code lost:
            r5 = false;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:174:0x136d, code lost:
            if (r5 == false) goto L_0x1371;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:175:0x136f, code lost:
            r5 = 1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:176:0x1371, code lost:
            r5 = 0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:177:0x1372, code lost:
            r6 = com.facetec.sdk.gd.AnonymousClass7.b();
            r7 = r5 * 765;
            r8 = -(-(r4 * -1527));
            r9 = ((r7 | r8) << 1) - (r7 ^ r8);
            r7 = ~r6;
            r8 = ~((r7 ^ r5) | (r7 & r5));
            r8 = (((r8 & r4) | (r4 ^ r8)) * 764) + r9;
            r9 = ~r5;
            r10 = ~(r9 | r4);
            r7 = ~((r7 & r4) | (r7 ^ r4));
            r7 = -(-(((r7 & r10) | (r10 ^ r7)) * -1528));
            r10 = ((r8 | r7) << 1) - (r7 ^ r8);
            r7 = ~((r9 ^ r4) | (r9 & r4));
            r4 = ~r4;
            r4 = ~((r4 & r5) | (r4 ^ r5));
            r4 = (r4 & r7) | (r7 ^ r4);
            r6 = ~r6;
            r5 = ~((r5 & r6) | (r6 ^ r5));
            r4 = (((r4 & r5) | (r4 ^ r5)) * 764) + r10;
            r1 = ((r1 | 1) << 1) - (r1 ^ 1);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:179:0x13d5, code lost:
            if (((double) r4) < 25.2d) goto L_0x13d9;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:180:0x13d7, code lost:
            r1 = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:293:0x1d18, code lost:
            if (r6 == false) goto L_0x1d1a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:503:0x264f, code lost:
            if (r8 != null) goto L_0x263c;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:71:0x0763, code lost:
            if (((r1 & r2) | (r1 ^ r2)) != -1032769152) goto L_0x0768;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:81:0x0875, code lost:
            if (((r1 & r2) | (r1 ^ r2)) == 542074309) goto L_0x0877;
         */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:103:0x0a43  */
        /* JADX WARNING: Removed duplicated region for block: B:109:0x0a50  */
        /* JADX WARNING: Removed duplicated region for block: B:111:0x0ac1  */
        /* JADX WARNING: Removed duplicated region for block: B:216:0x16e6  */
        /* JADX WARNING: Removed duplicated region for block: B:218:0x17ac  */
        /* JADX WARNING: Removed duplicated region for block: B:243:0x19e3  */
        /* JADX WARNING: Removed duplicated region for block: B:245:0x1a9f  */
        /* JADX WARNING: Removed duplicated region for block: B:349:0x1eb6 A[Catch:{ Exception -> 0x1e9e }] */
        /* JADX WARNING: Removed duplicated region for block: B:350:0x1eb7 A[Catch:{ Exception -> 0x1e9e }] */
        /* JADX WARNING: Removed duplicated region for block: B:357:0x1ec5 A[Catch:{ Exception -> 0x1e9e }] */
        /* JADX WARNING: Removed duplicated region for block: B:358:0x1ec6 A[Catch:{ Exception -> 0x1e9e }] */
        /* JADX WARNING: Removed duplicated region for block: B:363:0x1ed1 A[Catch:{ Exception -> 0x1e9e }] */
        /* JADX WARNING: Removed duplicated region for block: B:364:0x1ed2 A[Catch:{ Exception -> 0x1e9e }] */
        /* JADX WARNING: Removed duplicated region for block: B:366:0x1ed5  */
        /* JADX WARNING: Removed duplicated region for block: B:368:0x1eda  */
        /* JADX WARNING: Removed duplicated region for block: B:370:0x1edf  */
        /* JADX WARNING: Removed duplicated region for block: B:411:0x22d4  */
        /* JADX WARNING: Removed duplicated region for block: B:413:0x234f  */
        /* JADX WARNING: Removed duplicated region for block: B:498:0x264a A[SYNTHETIC, Splitter:B:498:0x264a] */
        /* JADX WARNING: Removed duplicated region for block: B:599:0x30cf A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:600:0x30d0 A[SYNTHETIC, Splitter:B:600:0x30d0] */
        /* JADX WARNING: Removed duplicated region for block: B:691:0x3c13  */
        /* JADX WARNING: Removed duplicated region for block: B:713:0x2655 A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:720:0x2663 A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:84:0x087d  */
        /* JADX WARNING: Removed duplicated region for block: B:95:0x0991  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static java.lang.Object[] a$596e44df(java.lang.Object r71) {
            /*
                r5 = -1
                r11 = 2
                r15 = 16
                r2 = 0
                r6 = 1
                r18 = 179889082(0xab8e3ba, float:1.7804217E-32)
                java.lang.Object r18 = com.facetec.sdk.jf.c((int) r18)     // Catch:{ all -> 0x004b }
                r10 = 23
                r7 = 0
                if (r18 != 0) goto L_0x004f
                float r18 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x004b }
                int r18 = (r18 > r7 ? 1 : (r18 == r7 ? 0 : -1))
                int r20 = r18 + 23
                int r18 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x004b }
                int r10 = r18 >> 16
                char r10 = (char) r10     // Catch:{ all -> 0x004b }
                int r18 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x004b }
                int r7 = r18 >> 16
                int r7 = 1852 - r7
                byte r8 = (byte) r2     // Catch:{ all -> 0x004b }
                byte r3 = (byte) r8     // Catch:{ all -> 0x004b }
                int r15 = r3 + 2
                byte r15 = (byte) r15     // Catch:{ all -> 0x004b }
                java.lang.Object[] r9 = new java.lang.Object[r6]     // Catch:{ all -> 0x004b }
                i(r8, r3, r15, r9)     // Catch:{ all -> 0x004b }
                r3 = r9[r2]     // Catch:{ all -> 0x004b }
                r25 = r3
                java.lang.String r25 = (java.lang.String) r25     // Catch:{ all -> 0x004b }
                java.lang.Class[] r3 = new java.lang.Class[r2]     // Catch:{ all -> 0x004b }
                r23 = -635197548(0xffffffffda23a794, float:-1.15161688E16)
                r24 = 0
                r21 = r10
                r22 = r7
                r26 = r3
                java.lang.Object r18 = com.facetec.sdk.jf.c(r20, r21, r22, r23, r24, r25, r26)     // Catch:{ all -> 0x004b }
                goto L_0x004f
            L_0x004b:
                r0 = move-exception
                r1 = r0
                goto L_0x3d79
            L_0x004f:
                r3 = r18
                java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x004b }
                r7 = 0
                java.lang.Object r3 = r3.invoke(r7, r7)     // Catch:{ all -> 0x004b }
                java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x004b }
                long r8 = r3.longValue()     // Catch:{ all -> 0x004b }
                r3 = -1220759708(0xffffffffb73caf64, float:-1.12465095E-5)
                long r12 = (long) r3
                java.lang.Thread r3 = java.lang.Thread.currentThread()
                int r3 = r3.getPriority()
                r10 = -743(0xfffffffffffffd19, float:NaN)
                long r14 = (long) r10
                long r22 = r14 * r12
                long r14 = r14 * r8
                long r14 = r14 + r22
                r10 = -744(0xfffffffffffffd18, float:NaN)
                long r1 = (long) r10
                long r24 = r12 | r8
                long r6 = (long) r5
                long r29 = r24 ^ r6
                long r4 = (long) r3
                long r31 = r12 | r4
                long r31 = r31 ^ r6
                long r29 = r29 | r31
                long r31 = r8 | r4
                long r31 = r31 ^ r6
                long r29 = r29 | r31
                long r1 = r1 * r29
                long r1 = r1 + r14
                r3 = 744(0x2e8, float:1.043E-42)
                long r14 = (long) r3
                long r29 = r4 ^ r6
                long r12 = r12 ^ r6
                long r8 = r8 ^ r6
                long r8 = r8 | r12
                long r8 = r8 ^ r6
                long r8 = r29 | r8
                long r8 = r8 * r14
                long r8 = r8 + r1
                long r1 = r24 | r4
                long r14 = r14 * r1
                long r14 = r14 + r8
                r1 = -774761026(0xffffffffd1d215be, float:-1.12788488E11)
                long r1 = (long) r1
                long r14 = r14 + r1
                r1 = 32
                long r2 = r14 >> r1
                int r3 = (int) r2
                int r2 = android.os.Process.myUid()
                int r2 = ~r2
                r4 = 30774484(0x1d594d4, float:7.84574E-38)
                r5 = r2 | r4
                int r5 = ~r5
                r8 = -1406522583(0xffffffffac2a2b29, float:-2.4182412E-12)
                r5 = r5 | r8
                int r5 = r5 * -160
                r8 = -897037622(0xffffffffca884aca, float:-4466021.0)
                int r5 = r5 + r8
                r8 = -1406451927(0xffffffffac2b3f29, float:-2.4335622E-12)
                r2 = r2 | r8
                int r2 = ~r2
                r2 = r2 | r4
                int r2 = r2 * 160
                int r2 = r2 + r5
                r2 = r2 & r3
                int r3 = (int) r14
                int r4 = android.os.Process.myUid()
                int r5 = ~r4
                r8 = -731741237(0xffffffffd46283cb, float:-3.89149491E12)
                r8 = r8 | r5
                int r8 = ~r8
                r9 = 26289152(0x1912400, float:5.3316245E-38)
                r8 = r8 | r9
                int r8 = r8 * -108
                r9 = 839922125(0x321031cd, float:8.393227E-9)
                int r8 = r8 + r9
                r9 = 705485173(0x2a0cd975, float:1.2509943E-13)
                r9 = r9 | r4
                int r9 = ~r9
                r10 = 33089(0x8141, float:4.6368E-41)
                r9 = r9 | r10
                r12 = -705485174(0xffffffffd5f3268a, float:-3.34183562E13)
                r5 = r5 | r12
                int r5 = ~r5
                r5 = r5 | r9
                r9 = 54
                int r5 = r5 * 54
                int r5 = r5 + r8
                r4 = r4 | r10
                int r4 = r4 * 54
                int r4 = r4 + r5
                r3 = r3 & r4
                r2 = r2 | r3
                r3 = 745564202(0x2c70682a, float:3.4163874E-12)
                r4 = 4
                if (r2 == 0) goto L_0x01a7
                java.lang.Object[] r1 = new java.lang.Object[r4]
                r2 = 1
                int[] r4 = new int[r2]
                r1[r2] = r4
                int[] r4 = new int[r2]
                r1[r11] = r4
                int[] r5 = new int[r2]
                r2 = 3
                r1[r2] = r5
                int[] r5 = (int[]) r5
                r2 = 0
                r5[r2] = r2
                int[] r4 = (int[]) r4
                r5 = 271(0x10f, float:3.8E-43)
                r4[r2] = r5
                r4 = 0
                r1[r2] = r4
                long r4 = android.os.SystemClock.elapsedRealtime()
                int r2 = (int) r4
                r4 = 652404376(0x26e2e698, float:1.5744403E-15)
                r5 = r4 | r2
                int r5 = ~r5
                r6 = 268704000(0x10041900, float:2.605167E-29)
                r5 = r5 | r6
                int r5 = r5 * 336
                r6 = 559163999(0x21542a5f, float:7.188447E-19)
                int r5 = r5 + r6
                r6 = 906239760(0x36041f10, float:1.9687614E-6)
                r7 = r2 | r6
                int r7 = ~r7
                r8 = 14868616(0xe2e088, float:2.0835369E-38)
                r7 = r7 | r8
                int r7 = r7 * -168
                int r7 = r7 + r5
                int r2 = ~r2
                r2 = r2 | r6
                int r2 = ~r2
                r2 = r2 | r4
                r4 = 168(0xa8, float:2.35E-43)
                r5 = -16
                int r2 = android.support.v4.media.session.h.z(r2, r4, r7, r5)
                int r4 = com.facetec.sdk.fd.c.e()
                int r5 = r2 * -464
                r6 = -1139409002(0xffffffffbc15ff96, float:-0.009155175)
                r7 = r5 & r6
                r5 = r5 | r6
                int r7 = r7 + r5
                int r5 = ~r2
                r6 = r4 | r3
                int r6 = ~r6
                r8 = r5 ^ r6
                r6 = r6 & r5
                r6 = r6 | r8
                int r6 = r6 * -465
                int r6 = ~r6
                int r7 = r7 - r6
                r6 = 1
                int r7 = r7 - r6
                int r2 = ~r2
                r6 = r2 ^ r4
                r2 = r2 & r4
                r2 = r2 | r6
                int r2 = ~r2
                r2 = r2 | r3
                int r2 = r2 * 930
                int r2 = -r2
                int r2 = -r2
                int r2 = ~r2
                int r7 = r7 - r2
                r2 = 1
                int r7 = r7 - r2
                r2 = r4 ^ r3
                r3 = r3 & r4
                r2 = r2 | r3
                r3 = r2 ^ r5
                r2 = r2 & r5
                r2 = r2 | r3
                int r2 = r2 * 465
                int r2 = -r2
                int r2 = -r2
                r3 = r7 | r2
                r4 = 1
                int r3 = r3 << r4
                r2 = r2 ^ r7
                int r3 = r3 - r2
                r2 = 13
                int r2 = r3 << 13
                int r4 = ~r2
                r4 = r4 & r3
                int r3 = ~r3
                r2 = r2 & r3
                r2 = r2 | r4
                r3 = 17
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
                r5 = 1
                r3 = r1[r5]
                int[] r3 = (int[]) r3
                r8 = 0
                r3[r8] = r2
                return r1
            L_0x01a7:
                r5 = 1
                r8 = 0
                r2 = 135(0x87, float:1.89E-43)
                r9 = 11
                int[] r2 = new int[]{r8, r9, r2, r8}
                java.lang.Object[] r9 = new java.lang.Object[r5]
                java.lang.String r12 = "\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001"
                k(r8, r12, r2, r9)
                r2 = r9[r8]
                java.lang.String r2 = (java.lang.String) r2
                java.lang.Object[] r9 = new java.lang.Object[r5]     // Catch:{ all -> 0x004b }
                r9[r8] = r2     // Catch:{ all -> 0x004b }
                r2 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                java.lang.Object r5 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x004b }
                r8 = 24
                java.lang.Class<java.lang.String> r12 = java.lang.String.class
                if (r5 != 0) goto L_0x020b
                int r5 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x004b }
                r13 = 16
                int r5 = r5 >> r13
                int r31 = r5 + 24
                int r5 = android.os.Process.myTid()     // Catch:{ all -> 0x004b }
                r13 = 22
                int r5 = r5 >> r13
                r13 = 52382(0xcc9e, float:7.3403E-41)
                int r5 = r5 + r13
                char r5 = (char) r5     // Catch:{ all -> 0x004b }
                r13 = 0
                int r14 = android.view.View.MeasureSpec.getMode(r13)     // Catch:{ all -> 0x004b }
                int r14 = 1923 - r14
                byte r10 = (byte) r13     // Catch:{ all -> 0x004b }
                byte r15 = (byte) r10     // Catch:{ all -> 0x004b }
                byte r3 = (byte) r15     // Catch:{ all -> 0x004b }
                r4 = 1
                java.lang.Object[] r2 = new java.lang.Object[r4]     // Catch:{ all -> 0x004b }
                i(r10, r15, r3, r2)     // Catch:{ all -> 0x004b }
                r2 = r2[r13]     // Catch:{ all -> 0x004b }
                r36 = r2
                java.lang.String r36 = (java.lang.String) r36     // Catch:{ all -> 0x004b }
                java.lang.Class[] r2 = new java.lang.Class[r4]     // Catch:{ all -> 0x004b }
                r2[r13] = r12     // Catch:{ all -> 0x004b }
                r34 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                r35 = 0
                r32 = r5
                r33 = r14
                r37 = r2
                java.lang.Object r5 = com.facetec.sdk.jf.c(r31, r32, r33, r34, r35, r36, r37)     // Catch:{ all -> 0x004b }
            L_0x020b:
                java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch:{ all -> 0x004b }
                r2 = 0
                java.lang.Object r3 = r5.invoke(r2, r9)     // Catch:{ all -> 0x004b }
                java.lang.String r9 = ""
                if (r3 == 0) goto L_0x0a4a
                r10 = 6
                r13 = 0
                r14 = 11
                int[] r10 = new int[]{r14, r10, r13, r13}
                r14 = 1
                java.lang.Object[] r15 = new java.lang.Object[r14]
                java.lang.String r2 = "\u0001\u0001\u0001\u0001\u0001\u0001"
                k(r14, r2, r10, r15)
                r2 = r15[r13]
                java.lang.String r2 = (java.lang.String) r2
                r10 = 8
                r15 = 17
                int[] r10 = new int[]{r15, r10, r13, r13}
                java.lang.Object[] r15 = new java.lang.Object[r14]
                java.lang.String r4 = "\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001"
                k(r13, r4, r10, r15)
                r4 = r15[r13]
                java.lang.String r4 = (java.lang.String) r4
                java.lang.String[] r2 = new java.lang.String[]{r2, r4}
                java.lang.Object[] r4 = new java.lang.Object[r11]     // Catch:{ all -> 0x004b }
                r4[r14] = r2     // Catch:{ all -> 0x004b }
                r4[r13] = r3     // Catch:{ all -> 0x004b }
                r2 = 1111658202(0x42428eda, float:48.639503)
                java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x004b }
                if (r2 != 0) goto L_0x0292
                int r2 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x004b }
                r3 = 16
                int r2 = r2 >> r3
                int r33 = r2 + 24
                r2 = 0
                float r3 = android.graphics.PointF.length(r2, r2)     // Catch:{ all -> 0x004b }
                int r3 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
                char r2 = (char) r3     // Catch:{ all -> 0x004b }
                int r3 = android.text.TextUtils.indexOf(r9, r9)     // Catch:{ all -> 0x004b }
                int r3 = r3 + 831
                r5 = 0
                byte r10 = (byte) r5     // Catch:{ all -> 0x004b }
                byte r13 = (byte) r10     // Catch:{ all -> 0x004b }
                byte[] r14 = $$a     // Catch:{ all -> 0x004b }
                int r14 = r14.length     // Catch:{ all -> 0x004b }
                byte r14 = (byte) r14     // Catch:{ all -> 0x004b }
                r15 = 1
                java.lang.Object[] r8 = new java.lang.Object[r15]     // Catch:{ all -> 0x004b }
                i(r10, r13, r14, r8)     // Catch:{ all -> 0x004b }
                r8 = r8[r5]     // Catch:{ all -> 0x004b }
                r38 = r8
                java.lang.String r38 = (java.lang.String) r38     // Catch:{ all -> 0x004b }
                java.lang.Class[] r8 = new java.lang.Class[r11]     // Catch:{ all -> 0x004b }
                r8[r5] = r12     // Catch:{ all -> 0x004b }
                java.lang.Class<java.lang.String[]> r5 = java.lang.String[].class
                r10 = 1
                r8[r10] = r5     // Catch:{ all -> 0x004b }
                r36 = -1831220492(0xffffffff92d9caf4, float:-1.3744657E-27)
                r37 = 0
                r34 = r2
                r35 = r3
                r39 = r8
                java.lang.Object r2 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)     // Catch:{ all -> 0x004b }
            L_0x0292:
                java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x004b }
                r3 = 0
                java.lang.Object r2 = r2.invoke(r3, r4)     // Catch:{ all -> 0x004b }
                java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x004b }
                long r2 = r2.longValue()     // Catch:{ all -> 0x004b }
                r4 = 1313891514(0x4e5064ba, float:8.7406554E8)
                long r4 = (long) r4
                long r13 = android.os.SystemClock.uptimeMillis()
                int r8 = (int) r13
                r10 = -813(0xfffffffffffffcd3, float:NaN)
                long r13 = (long) r10
                long r13 = r13 * r4
                r10 = 408(0x198, float:5.72E-43)
                r34 = r12
                long r11 = (long) r10
                long r11 = r11 * r2
                long r11 = r11 + r13
                r10 = -814(0xfffffffffffffcd2, float:NaN)
                long r13 = (long) r10
                long r35 = r2 ^ r6
                long r37 = r35 | r4
                long r37 = r37 ^ r6
                r40 = r2
                long r1 = (long) r8
                long r42 = r4 | r1
                long r42 = r42 ^ r6
                long r37 = r37 | r42
                long r13 = r13 * r37
                long r13 = r13 + r11
                r3 = 407(0x197, float:5.7E-43)
                long r10 = (long) r3
                long r37 = r1 ^ r6
                long r35 = r35 | r37
                long r35 = r35 ^ r6
                long r3 = r4 ^ r6
                long r37 = r3 | r40
                long r37 = r37 ^ r6
                long r35 = r35 | r37
                long r35 = r35 | r42
                long r35 = r35 * r10
                long r35 = r35 + r13
                long r3 = r3 | r1
                long r3 = r3 ^ r6
                long r3 = r37 | r3
                long r1 = r40 | r1
                long r1 = r1 ^ r6
                long r1 = r1 | r3
                long r10 = r10 * r1
                long r10 = r10 + r35
                r1 = -1866977871(0xffffffff90b82db1, float:-7.26456E-29)
                long r1 = (long) r1
                long r10 = r10 + r1
                r1 = 32
                long r2 = r10 >> r1
                int r1 = (int) r2
                java.lang.Runtime r2 = java.lang.Runtime.getRuntime()
                long r2 = r2.freeMemory()
                int r3 = (int) r2
                int r2 = ~r3
                r4 = -559601545(0xffffffffdea52877, float:-5.9504464E18)
                r5 = r4 | r2
                int r5 = ~r5
                r8 = -877624867(0xffffffffcbb081dd, float:-2.3135162E7)
                r12 = r8 | r3
                int r12 = ~r12
                r5 = r5 | r12
                int r5 = r5 * 217
                r12 = 1917257288(0x72470648, float:3.942087E30)
                int r5 = r5 + r12
                r3 = r3 | r4
                int r3 = ~r3
                r4 = 541742592(0x204a5600, float:1.713852E-19)
                r3 = r3 | r4
                int r3 = r3 * 217
                int r3 = r3 + r5
                r2 = r2 | r8
                int r2 = ~r2
                r4 = 559601544(0x215ad788, float:7.4146526E-19)
                r2 = r2 | r4
                int r2 = r2 * 217
                int r2 = r2 + r3
                r1 = r1 & r2
                int r2 = (int) r10
                int r3 = android.os.Process.myPid()
                int r4 = ~r3
                r5 = -1408802122(0xffffffffac0762b6, float:-1.923945E-12)
                r5 = r5 | r4
                int r5 = ~r5
                r8 = 1380451593(0x52480509, float:2.14769484E11)
                r5 = r5 | r8
                int r5 = r5 * -1188
                r10 = 1773257899(0x69b1c4ab, float:2.6863576E25)
                int r5 = r5 + r10
                r10 = 1408802121(0x53f89d49, float:2.13558139E12)
                r3 = r3 | r10
                int r3 = ~r3
                r3 = r3 | r8
                r8 = -28424289(0xfffffffffe4e479f, float:-6.854821E37)
                r8 = r8 | r4
                int r8 = ~r8
                r3 = r3 | r8
                int r3 = r3 * 594
                int r3 = r3 + r5
                r4 = r4 | r10
                int r4 = ~r4
                r5 = 73760(0x12020, float:1.0336E-40)
                r4 = r4 | r5
                r4 = r4 | r8
                int r4 = r4 * 594
                int r4 = r4 + r3
                r2 = r2 & r4
                r3 = r1 ^ r2
                r1 = r1 & r2
                r1 = r1 | r3
                if (r1 == 0) goto L_0x0a48
                r1 = 25
                r2 = 23
                r3 = 22
                r4 = 3
                int[] r1 = new int[]{r1, r2, r3, r4}
                r2 = 1
                java.lang.Object[] r3 = new java.lang.Object[r2]
                java.lang.String r4 = "\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000"
                k(r2, r4, r1, r3)
                r1 = 0
                r3 = r3[r1]
                java.lang.String r3 = (java.lang.String) r3
                java.lang.Object[] r4 = new java.lang.Object[r2]     // Catch:{ all -> 0x004b }
                r4[r1] = r3     // Catch:{ all -> 0x004b }
                r1 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                java.lang.Object r2 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x004b }
                if (r2 != 0) goto L_0x03c1
                long r1 = android.os.SystemClock.elapsedRealtimeNanos()     // Catch:{ all -> 0x004b }
                r10 = 0
                int r3 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
                int r40 = 25 - r3
                int r1 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x004b }
                r2 = 16
                int r1 = r1 >> r2
                r2 = 52382(0xcc9e, float:7.3403E-41)
                int r8 = r2 - r1
                char r1 = (char) r8     // Catch:{ all -> 0x004b }
                r2 = 0
                int r3 = android.text.TextUtils.indexOf(r9, r9, r2)     // Catch:{ all -> 0x004b }
                int r3 = 1923 - r3
                byte r5 = (byte) r2     // Catch:{ all -> 0x004b }
                byte r8 = (byte) r5     // Catch:{ all -> 0x004b }
                byte r10 = (byte) r8     // Catch:{ all -> 0x004b }
                r11 = 1
                java.lang.Object[] r12 = new java.lang.Object[r11]     // Catch:{ all -> 0x004b }
                i(r5, r8, r10, r12)     // Catch:{ all -> 0x004b }
                r5 = r12[r2]     // Catch:{ all -> 0x004b }
                r45 = r5
                java.lang.String r45 = (java.lang.String) r45     // Catch:{ all -> 0x004b }
                java.lang.Class[] r5 = new java.lang.Class[r11]     // Catch:{ all -> 0x004b }
                r5[r2] = r34     // Catch:{ all -> 0x004b }
                r43 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                r44 = 0
                r41 = r1
                r42 = r3
                r46 = r5
                java.lang.Object r2 = com.facetec.sdk.jf.c(r40, r41, r42, r43, r44, r45, r46)     // Catch:{ all -> 0x004b }
            L_0x03c1:
                java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x004b }
                r1 = 0
                java.lang.Object r2 = r2.invoke(r1, r4)     // Catch:{ all -> 0x004b }
                long r3 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
                java.lang.String r5 = ""
                r10 = 0
                int r8 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
                int r8 = r8 + 126
                r3 = 1
                java.lang.Object[] r4 = new java.lang.Object[r3]
                l(r1, r1, r8, r5, r4)
                r1 = 0
                r4 = r4[r1]
                java.lang.String r4 = (java.lang.String) r4
                java.lang.Object[] r5 = new java.lang.Object[r3]     // Catch:{ all -> 0x004b }
                r5[r1] = r4     // Catch:{ all -> 0x004b }
                r3 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                java.lang.Object r4 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x004b }
                if (r4 != 0) goto L_0x0427
                int r3 = android.view.View.resolveSizeAndState(r1, r1, r1)     // Catch:{ all -> 0x004b }
                r4 = 24
                int r40 = 24 - r3
                r3 = 0
                int r8 = android.widget.ExpandableListView.getPackedPositionChild(r3)     // Catch:{ all -> 0x004b }
                r3 = 52383(0xcc9f, float:7.3404E-41)
                int r8 = r8 + r3
                char r3 = (char) r8     // Catch:{ all -> 0x004b }
                int r4 = android.text.TextUtils.getOffsetBefore(r9, r1)     // Catch:{ all -> 0x004b }
                int r4 = r4 + 1923
                byte r8 = (byte) r1     // Catch:{ all -> 0x004b }
                byte r10 = (byte) r8     // Catch:{ all -> 0x004b }
                byte r11 = (byte) r10     // Catch:{ all -> 0x004b }
                r12 = 1
                java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ all -> 0x004b }
                i(r8, r10, r11, r13)     // Catch:{ all -> 0x004b }
                r8 = r13[r1]     // Catch:{ all -> 0x004b }
                r45 = r8
                java.lang.String r45 = (java.lang.String) r45     // Catch:{ all -> 0x004b }
                java.lang.Class[] r8 = new java.lang.Class[r12]     // Catch:{ all -> 0x004b }
                r8[r1] = r34     // Catch:{ all -> 0x004b }
                r43 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                r44 = 0
                r41 = r3
                r42 = r4
                r46 = r8
                java.lang.Object r4 = com.facetec.sdk.jf.c(r40, r41, r42, r43, r44, r45, r46)     // Catch:{ all -> 0x004b }
            L_0x0427:
                java.lang.reflect.Method r4 = (java.lang.reflect.Method) r4     // Catch:{ all -> 0x004b }
                r1 = 0
                java.lang.Object r3 = r4.invoke(r1, r5)     // Catch:{ all -> 0x004b }
                if (r2 == 0) goto L_0x0550
                r1 = 2
                java.lang.Object[] r4 = new java.lang.Object[r1]     // Catch:{ all -> 0x004b }
                r1 = 42
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x004b }
                r5 = 1
                r4[r5] = r1     // Catch:{ all -> 0x004b }
                r1 = 0
                r4[r1] = r2     // Catch:{ all -> 0x004b }
                r5 = 507135941(0x1e3a47c5, float:9.8616E-21)
                java.lang.Object r5 = com.facetec.sdk.jf.c((int) r5)     // Catch:{ all -> 0x004b }
                if (r5 != 0) goto L_0x0488
                int r5 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x004b }
                r8 = 16
                int r5 = r5 >> r8
                r8 = 24
                int r40 = r5 + 24
                int r5 = android.text.TextUtils.getOffsetBefore(r9, r1)     // Catch:{ all -> 0x004b }
                char r5 = (char) r5     // Catch:{ all -> 0x004b }
                r8 = 48
                int r10 = android.text.TextUtils.indexOf(r9, r8, r1)     // Catch:{ all -> 0x004b }
                int r8 = 688 - r10
                byte r10 = (byte) r1     // Catch:{ all -> 0x004b }
                byte r11 = (byte) r10     // Catch:{ all -> 0x004b }
                byte r12 = (byte) r11     // Catch:{ all -> 0x004b }
                r13 = 1
                java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x004b }
                i(r10, r11, r12, r14)     // Catch:{ all -> 0x004b }
                r10 = r14[r1]     // Catch:{ all -> 0x004b }
                r45 = r10
                java.lang.String r45 = (java.lang.String) r45     // Catch:{ all -> 0x004b }
                r10 = 2
                java.lang.Class[] r11 = new java.lang.Class[r10]     // Catch:{ all -> 0x004b }
                r11[r1] = r34     // Catch:{ all -> 0x004b }
                java.lang.Class r1 = java.lang.Integer.TYPE     // Catch:{ all -> 0x004b }
                r10 = 1
                r11[r10] = r1     // Catch:{ all -> 0x004b }
                r43 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
                r44 = 0
                r41 = r5
                r42 = r8
                r46 = r11
                java.lang.Object r5 = com.facetec.sdk.jf.c(r40, r41, r42, r43, r44, r45, r46)     // Catch:{ all -> 0x004b }
            L_0x0488:
                java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch:{ all -> 0x004b }
                r1 = 0
                java.lang.Object r4 = r5.invoke(r1, r4)     // Catch:{ all -> 0x004b }
                java.lang.Long r4 = (java.lang.Long) r4     // Catch:{ all -> 0x004b }
                long r4 = r4.longValue()     // Catch:{ all -> 0x004b }
                r1 = 1451882202(0x5689f6da, float:7.5846656E13)
                long r10 = (long) r1
                java.lang.Thread r1 = java.lang.Thread.currentThread()
                long r12 = r1.getId()
                int r1 = (int) r12
                r8 = -1975(0xfffffffffffff849, float:NaN)
                long r12 = (long) r8
                long r12 = r12 * r10
                r8 = 989(0x3dd, float:1.386E-42)
                long r14 = (long) r8
                long r14 = r14 * r4
                long r14 = r14 + r12
                r8 = 988(0x3dc, float:1.384E-42)
                long r12 = (long) r8
                r8 = r2
                long r1 = (long) r1
                long r35 = r10 ^ r6
                long r35 = r35 | r4
                long r35 = r35 ^ r6
                long r37 = r1 | r35
                long r37 = r37 * r12
                long r37 = r37 + r14
                r14 = -1976(0xfffffffffffff848, float:NaN)
                long r14 = (long) r14
                long r40 = r4 ^ r6
                long r42 = r40 | r10
                long r42 = r42 ^ r6
                long r44 = r1 ^ r6
                long r10 = r44 | r10
                long r10 = r10 ^ r6
                long r10 = r42 | r10
                long r14 = r14 * r10
                long r14 = r14 + r37
                long r1 = r40 | r1
                long r1 = r1 ^ r6
                long r1 = r35 | r1
                long r4 = r44 | r4
                long r4 = r4 ^ r6
                long r1 = r1 | r4
                long r12 = r12 * r1
                long r12 = r12 + r14
                r1 = 185765345(0xb128de1, float:2.8225315E-32)
                long r1 = (long) r1
                long r12 = r12 + r1
                r1 = 32
                long r4 = r12 >> r1
                int r1 = (int) r4
                int r2 = android.os.Process.myUid()
                r4 = -760871479(0xffffffffd2a605c9, float:-3.56530815E11)
                r5 = r4 | r2
                int r5 = r5 * 140
                r10 = -1771065122(0xffffffff966fb0de, float:-1.9362076E-25)
                int r5 = r5 + r10
                int r10 = ~r2
                r4 = r4 | r10
                int r4 = ~r4
                r11 = 16796192(0x1004a20, float:2.356307E-38)
                r4 = r4 | r11
                int r4 = r4 * -280
                int r4 = r4 + r5
                r5 = -2096869407(0xffffffff83044fe1, float:-3.888301E-37)
                r5 = r5 | r10
                int r5 = ~r5
                r10 = 1352794120(0x50a20008, float:2.17432883E10)
                r5 = r5 | r10
                r10 = -16796193(0xfffffffffeffb5df, float:-1.6994873E38)
                r2 = r2 | r10
                int r2 = ~r2
                r2 = r2 | r5
                int r2 = r2 * 140
                int r2 = r2 + r4
                r1 = r1 & r2
                int r2 = (int) r12
                int r4 = android.os.Process.myTid()
                int r5 = ~r4
                r10 = -1073758209(0xffffffffbfffbfff, float:-1.9980468)
                r10 = r10 | r5
                int r10 = ~r10
                r11 = -148145585(0xfffffffff72b7a4f, float:-3.4779823E33)
                r11 = r11 | r4
                int r11 = ~r11
                r10 = r10 | r11
                r11 = 988(0x3dc, float:1.384E-42)
                int r10 = r10 * 988
                r11 = 509173741(0x1e595fed, float:1.1507721E-20)
                int r10 = r10 + r11
                r11 = 215322617(0xcd58ff9, float:3.2904497E-31)
                r4 = r4 | r11
                int r4 = ~r4
                r11 = -1289080826(0xffffffffb32a3006, float:-3.9624886E-8)
                r4 = r4 | r11
                r11 = -148145585(0xfffffffff72b7a4f, float:-3.4779823E33)
                r5 = r5 | r11
                int r5 = ~r5
                r4 = r4 | r5
                r5 = 988(0x3dc, float:1.384E-42)
                int r4 = r4 * 988
                int r4 = r4 + r10
                r2 = r2 & r4
                r4 = r1 ^ r2
                r1 = r1 & r2
                r1 = r1 | r4
                r2 = 477111747(0x1c7025c3, float:7.9458145E-22)
                if (r1 == r2) goto L_0x054c
                goto L_0x0551
            L_0x054c:
                r40 = r9
                goto L_0x0877
            L_0x0550:
                r8 = r2
            L_0x0551:
                if (r3 == 0) goto L_0x0660
                com.facetec.sdk.fc.b()
                com.facetec.sdk.dx.d()
                r1 = 2
                java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch:{ all -> 0x004b }
                r1 = 42
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x004b }
                r4 = 1
                r2[r4] = r1     // Catch:{ all -> 0x004b }
                r1 = 0
                r2[r1] = r3     // Catch:{ all -> 0x004b }
                r4 = 507135941(0x1e3a47c5, float:9.8616E-21)
                java.lang.Object r4 = com.facetec.sdk.jf.c((int) r4)     // Catch:{ all -> 0x004b }
                if (r4 != 0) goto L_0x05af
                int r4 = android.text.TextUtils.getOffsetAfter(r9, r1)     // Catch:{ all -> 0x004b }
                r5 = 24
                int r40 = 24 - r4
                int r4 = android.os.Process.getGidForName(r9)     // Catch:{ all -> 0x004b }
                r5 = -1
                int r4 = -1 - r4
                char r4 = (char) r4     // Catch:{ all -> 0x004b }
                int r5 = android.view.KeyEvent.normalizeMetaState(r1)     // Catch:{ all -> 0x004b }
                int r5 = 689 - r5
                byte r10 = (byte) r1     // Catch:{ all -> 0x004b }
                byte r11 = (byte) r10     // Catch:{ all -> 0x004b }
                byte r12 = (byte) r11     // Catch:{ all -> 0x004b }
                r13 = 1
                java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x004b }
                i(r10, r11, r12, r14)     // Catch:{ all -> 0x004b }
                r10 = r14[r1]     // Catch:{ all -> 0x004b }
                r45 = r10
                java.lang.String r45 = (java.lang.String) r45     // Catch:{ all -> 0x004b }
                r10 = 2
                java.lang.Class[] r11 = new java.lang.Class[r10]     // Catch:{ all -> 0x004b }
                r11[r1] = r34     // Catch:{ all -> 0x004b }
                java.lang.Class r1 = java.lang.Integer.TYPE     // Catch:{ all -> 0x004b }
                r10 = 1
                r11[r10] = r1     // Catch:{ all -> 0x004b }
                r43 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
                r44 = 0
                r41 = r4
                r42 = r5
                r46 = r11
                java.lang.Object r4 = com.facetec.sdk.jf.c(r40, r41, r42, r43, r44, r45, r46)     // Catch:{ all -> 0x004b }
            L_0x05af:
                java.lang.reflect.Method r4 = (java.lang.reflect.Method) r4     // Catch:{ all -> 0x004b }
                r1 = 0
                java.lang.Object r2 = r4.invoke(r1, r2)     // Catch:{ all -> 0x004b }
                java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x004b }
                long r1 = r2.longValue()     // Catch:{ all -> 0x004b }
                r4 = 1020193453(0x3cceeaad, float:0.025258387)
                long r4 = (long) r4
                r10 = 1559705033(0x5cf735c9, float:5.56667653E17)
                int r10 = android.support.v4.media.session.h.i(r10)
                r11 = -661(0xfffffffffffffd6b, float:NaN)
                long r11 = (long) r11
                long r13 = r11 * r4
                long r11 = r11 * r1
                long r11 = r11 + r13
                r13 = 1324(0x52c, float:1.855E-42)
                long r13 = (long) r13
                r35 = r9
                long r9 = (long) r10
                long r36 = r9 ^ r6
                long r40 = r4 ^ r6
                long r42 = r1 ^ r6
                long r44 = r40 | r42
                long r44 = r44 ^ r6
                long r36 = r36 | r44
                long r13 = r13 * r36
                long r13 = r13 + r11
                r11 = -1324(0xfffffffffffffad4, float:NaN)
                long r11 = (long) r11
                long r36 = r4 | r9
                long r36 = r36 ^ r6
                long r9 = r9 | r1
                long r9 = r9 ^ r6
                long r9 = r36 | r9
                long r11 = r11 * r9
                long r11 = r11 + r13
                r9 = 662(0x296, float:9.28E-43)
                long r9 = (long) r9
                long r1 = r40 | r1
                long r1 = r1 ^ r6
                long r4 = r42 | r4
                long r4 = r4 ^ r6
                long r1 = r1 | r4
                long r9 = r9 * r1
                long r9 = r9 + r11
                r1 = 617454094(0x24cd9a0e, float:8.916556E-17)
                long r1 = (long) r1
                long r9 = r9 + r1
                r1 = 32
                long r4 = r9 >> r1
                int r1 = (int) r4
                java.lang.Thread r2 = java.lang.Thread.currentThread()
                int r2 = r2.getPriority()
                r4 = 22175770(0x152601a, float:3.8639858E-38)
                r4 = r4 | r2
                int r4 = ~r4
                r5 = 1454151109(0x56ac95c5, float:9.4879628E13)
                r4 = r4 | r5
                int r5 = r4 * 992
                r11 = 1537498186(0x5ba45c4a, float:9.2526738E16)
                int r5 = r5 + r11
                int r11 = ~r2
                r12 = -16924699(0xfffffffffefdbfe5, float:-1.6864553E38)
                r11 = r11 | r12
                int r11 = ~r11
                r4 = r4 | r11
                int r4 = r4 * -496
                int r4 = r4 + r5
                r5 = 1459402181(0x56fcb5c5, float:1.38928812E14)
                r2 = r2 | r5
                int r2 = r2 * 496
                int r2 = r2 + r4
                r1 = r1 & r2
                int r2 = (int) r9
                int r4 = android.support.v4.media.session.h.h()
                r5 = -723190334(0xffffffffd4e4fdc2, float:-7.8680791E12)
                r9 = r5 | r4
                int r9 = ~r9
                r10 = 1411492389(0x5421aa25, float:2.77737714E12)
                r9 = r9 | r10
                int r9 = r9 * 398
                r10 = 255621625(0xf3c79f9, float:9.292607E-30)
                int r9 = r9 + r10
                int r4 = ~r4
                r4 = r4 | r5
                int r4 = ~r4
                r5 = 1411492389(0x5421aa25, float:2.77737714E12)
                r4 = r4 | r5
                int r4 = r4 * 398
                int r4 = r4 + r9
                r2 = r2 & r4
                r4 = r1 ^ r2
                r1 = r1 & r2
                r1 = r1 | r4
                r2 = 477111747(0x1c7025c3, float:7.9458145E-22)
                if (r1 == r2) goto L_0x065c
                goto L_0x0662
            L_0x065c:
                r40 = r35
                goto L_0x0877
            L_0x0660:
                r35 = r9
            L_0x0662:
                if (r8 == 0) goto L_0x0766
                r1 = 2
                java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch:{ all -> 0x004b }
                r1 = 42
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x004b }
                r4 = 1
                r2[r4] = r1     // Catch:{ all -> 0x004b }
                r1 = 0
                r2[r1] = r8     // Catch:{ all -> 0x004b }
                r4 = 507135941(0x1e3a47c5, float:9.8616E-21)
                java.lang.Object r4 = com.facetec.sdk.jf.c((int) r4)     // Catch:{ all -> 0x004b }
                if (r4 != 0) goto L_0x06b6
                r5 = r35
                int r4 = android.text.TextUtils.getOffsetAfter(r5, r1)     // Catch:{ all -> 0x004b }
                r8 = 24
                int r9 = 24 - r4
                int r4 = android.os.Process.getThreadPriority(r1)     // Catch:{ all -> 0x004b }
                int r4 = r4 + 20
                int r4 = r4 >> 6
                char r10 = (char) r4     // Catch:{ all -> 0x004b }
                int r4 = android.view.View.combineMeasuredStates(r1, r1)     // Catch:{ all -> 0x004b }
                int r11 = r4 + 689
                byte r4 = (byte) r1     // Catch:{ all -> 0x004b }
                byte r8 = (byte) r4     // Catch:{ all -> 0x004b }
                byte r12 = (byte) r8     // Catch:{ all -> 0x004b }
                r13 = 1
                java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x004b }
                i(r4, r8, r12, r14)     // Catch:{ all -> 0x004b }
                r4 = r14[r1]     // Catch:{ all -> 0x004b }
                r14 = r4
                java.lang.String r14 = (java.lang.String) r14     // Catch:{ all -> 0x004b }
                r4 = 2
                java.lang.Class[] r15 = new java.lang.Class[r4]     // Catch:{ all -> 0x004b }
                r15[r1] = r34     // Catch:{ all -> 0x004b }
                java.lang.Class r1 = java.lang.Integer.TYPE     // Catch:{ all -> 0x004b }
                r4 = 1
                r15[r4] = r1     // Catch:{ all -> 0x004b }
                r12 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
                r13 = 0
                java.lang.Object r4 = com.facetec.sdk.jf.c(r9, r10, r11, r12, r13, r14, r15)     // Catch:{ all -> 0x004b }
                goto L_0x06b8
            L_0x06b6:
                r5 = r35
            L_0x06b8:
                java.lang.reflect.Method r4 = (java.lang.reflect.Method) r4     // Catch:{ all -> 0x004b }
                r1 = 0
                java.lang.Object r2 = r4.invoke(r1, r2)     // Catch:{ all -> 0x004b }
                java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x004b }
                long r1 = r2.longValue()     // Catch:{ all -> 0x004b }
                r4 = -264435912(0xfffffffff03d0738, float:-2.3400558E29)
                long r8 = (long) r4
                long r10 = android.os.SystemClock.uptimeMillis()
                int r4 = (int) r10
                r10 = -751(0xfffffffffffffd11, float:NaN)
                long r10 = (long) r10
                long r12 = r10 * r8
                long r10 = r10 * r1
                long r10 = r10 + r12
                r12 = 1504(0x5e0, float:2.108E-42)
                long r12 = (long) r12
                long r14 = r8 ^ r6
                long r35 = r1 ^ r6
                long r37 = r14 | r35
                long r37 = r37 ^ r6
                r40 = r5
                long r4 = (long) r4
                long r41 = r14 | r4
                long r41 = r41 ^ r6
                long r37 = r37 | r41
                long r12 = r12 * r37
                long r12 = r12 + r10
                r10 = -1504(0xfffffffffffffa20, float:NaN)
                long r10 = (long) r10
                long r1 = r1 | r14
                long r4 = r4 | r1
                long r4 = r4 ^ r6
                long r10 = r10 * r4
                long r10 = r10 + r12
                r4 = 752(0x2f0, float:1.054E-42)
                long r4 = (long) r4
                long r1 = r1 ^ r6
                long r8 = r35 | r8
                long r8 = r8 ^ r6
                long r1 = r1 | r8
                long r4 = r4 * r1
                long r4 = r4 + r10
                r1 = 1902083459(0x715f7d83, float:1.1066703E30)
                long r1 = (long) r1
                long r4 = r4 + r1
                r1 = 32
                long r8 = r4 >> r1
                int r1 = (int) r8
                long r8 = android.os.SystemClock.uptimeMillis()
                int r2 = (int) r8
                r8 = 1794636415(0x6af7fa7f, float:1.4989381E26)
                r8 = r8 | r2
                int r8 = ~r8
                r9 = 4114(0x1012, float:5.765E-42)
                r8 = r8 | r9
                int r8 = r8 * 449
                r10 = -228568826(0xfffffffff2605106, float:-4.443046E30)
                int r8 = r8 + r10
                int r2 = ~r2
                r10 = 1794636415(0x6af7fa7f, float:1.4989381E26)
                r2 = r2 | r10
                int r2 = ~r2
                r2 = r2 | r9
                int r2 = r2 * 449
                int r2 = r2 + r8
                r1 = r1 & r2
                int r2 = (int) r4
                java.lang.Runtime r4 = java.lang.Runtime.getRuntime()
                long r4 = r4.freeMemory()
                int r5 = (int) r4
                r4 = 2092708774(0x7cbc33a6, float:7.817595E36)
                r4 = r4 | r5
                int r4 = ~r4
                r8 = 50449496(0x301cc58, float:3.814427E-37)
                r4 = r4 | r8
                int r5 = ~r5
                r8 = 655482364(0x2711ddfc, float:2.024313E-15)
                r9 = r5 | r8
                r10 = -1487675907(0xffffffffa753ddfd, float:-2.9402472E-15)
                r10 = r10 | r5
                int r10 = ~r10
                r4 = r4 | r10
                int r4 = r4 * 886
                r10 = -849544545(0xffffffffcd5cfa9f, float:-2.31713264E8)
                int r4 = r4 + r10
                r10 = -2092708775(0xffffffff8343cc59, float:-5.753993E-37)
                r5 = r5 | r10
                int r5 = ~r5
                r5 = r5 | r8
                int r5 = r5 * -1772
                int r5 = r5 + r4
                int r4 = ~r9
                int r4 = r4 * 886
                int r4 = r4 + r5
                r2 = r2 & r4
                r4 = r1 ^ r2
                r1 = r1 & r2
                r1 = r1 | r4
                r2 = -1032769152(0xffffffffc2713180, float:-60.29834)
                if (r1 == r2) goto L_0x0877
                goto L_0x0768
            L_0x0766:
                r40 = r35
            L_0x0768:
                if (r3 == 0) goto L_0x0a45
                r1 = 2
                java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch:{ all -> 0x004b }
                r1 = 42
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x004b }
                r4 = 1
                r2[r4] = r1     // Catch:{ all -> 0x004b }
                r1 = 0
                r2[r1] = r3     // Catch:{ all -> 0x004b }
                r3 = 507135941(0x1e3a47c5, float:9.8616E-21)
                java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x004b }
                if (r3 != 0) goto L_0x07bd
                long r3 = android.widget.ExpandableListView.getPackedPositionForChild(r1, r1)     // Catch:{ all -> 0x004b }
                r8 = 0
                int r5 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
                r3 = 23
                int r8 = 23 - r5
                int r3 = android.graphics.Color.argb(r1, r1, r1, r1)     // Catch:{ all -> 0x004b }
                char r9 = (char) r3     // Catch:{ all -> 0x004b }
                int r3 = android.os.Process.getThreadPriority(r1)     // Catch:{ all -> 0x004b }
                int r3 = r3 + 20
                int r3 = r3 >> 6
                int r10 = r3 + 689
                byte r3 = (byte) r1     // Catch:{ all -> 0x004b }
                byte r4 = (byte) r3     // Catch:{ all -> 0x004b }
                byte r5 = (byte) r4     // Catch:{ all -> 0x004b }
                r11 = 1
                java.lang.Object[] r12 = new java.lang.Object[r11]     // Catch:{ all -> 0x004b }
                i(r3, r4, r5, r12)     // Catch:{ all -> 0x004b }
                r3 = r12[r1]     // Catch:{ all -> 0x004b }
                r13 = r3
                java.lang.String r13 = (java.lang.String) r13     // Catch:{ all -> 0x004b }
                r3 = 2
                java.lang.Class[] r14 = new java.lang.Class[r3]     // Catch:{ all -> 0x004b }
                r14[r1] = r34     // Catch:{ all -> 0x004b }
                java.lang.Class r1 = java.lang.Integer.TYPE     // Catch:{ all -> 0x004b }
                r3 = 1
                r14[r3] = r1     // Catch:{ all -> 0x004b }
                r11 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
                r12 = 0
                java.lang.Object r3 = com.facetec.sdk.jf.c(r8, r9, r10, r11, r12, r13, r14)     // Catch:{ all -> 0x004b }
            L_0x07bd:
                java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x004b }
                r1 = 0
                java.lang.Object r2 = r3.invoke(r1, r2)     // Catch:{ all -> 0x004b }
                java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x004b }
                long r1 = r2.longValue()     // Catch:{ all -> 0x004b }
                r3 = 290192576(0x114bfcc0, float:1.6091761E-28)
                long r3 = (long) r3
                int r5 = android.os.Process.myPid()
                r8 = 503(0x1f7, float:7.05E-43)
                long r8 = (long) r8
                long r10 = r8 * r3
                long r8 = r8 * r1
                long r8 = r8 + r10
                r10 = -502(0xfffffffffffffe0a, float:NaN)
                long r10 = (long) r10
                long r12 = r3 | r1
                long r14 = r10 * r12
                long r14 = r14 + r8
                long r3 = r3 ^ r6
                long r8 = r1 ^ r6
                long r8 = r8 | r3
                long r8 = r8 ^ r6
                r35 = r1
                long r1 = (long) r5
                long r37 = r1 ^ r6
                long r3 = r3 | r37
                long r37 = r3 ^ r6
                long r8 = r8 | r37
                long r1 = r1 | r12
                long r1 = r1 ^ r6
                long r8 = r8 | r1
                long r10 = r10 * r8
                long r10 = r10 + r14
                r5 = 502(0x1f6, float:7.03E-43)
                long r8 = (long) r5
                long r3 = r3 | r35
                long r3 = r3 ^ r6
                long r1 = r1 | r3
                long r8 = r8 * r1
                long r8 = r8 + r10
                r1 = 1347454971(0x505087fb, float:1.39942902E10)
                long r1 = (long) r1
                long r8 = r8 + r1
                r1 = 32
                long r2 = r8 >> r1
                int r1 = (int) r2
                java.lang.Runtime r2 = java.lang.Runtime.getRuntime()
                long r2 = r2.maxMemory()
                int r3 = (int) r2
                int r2 = ~r3
                r4 = -2063466517(0xffffffff8501ffeb, float:-6.1125556E-36)
                r5 = r4 | r2
                int r5 = ~r5
                r10 = 626240105(0x2553aa69, float:1.835907E-16)
                r11 = r10 | r3
                int r11 = ~r11
                r5 = r5 | r11
                int r5 = r5 * 217
                r11 = 1996072860(0x76f9a79c, float:2.5317997E33)
                int r5 = r5 + r11
                r3 = r3 | r4
                int r3 = ~r3
                r4 = 1521221652(0x5aac0014, float:2.42068909E16)
                r3 = r3 | r4
                int r3 = r3 * 217
                int r3 = r3 + r5
                r2 = r2 | r10
                int r2 = ~r2
                r4 = 2063466516(0x7afe0014, float:6.594225E35)
                r2 = r2 | r4
                int r2 = r2 * 217
                int r2 = r2 + r3
                r1 = r1 & r2
                int r2 = (int) r8
                java.lang.Thread r3 = java.lang.Thread.currentThread()
                long r3 = r3.getId()
                int r4 = (int) r3
                r3 = -1230516636(0xffffffffb6a7ce64, float:-5.001015E-6)
                r3 = r3 | r4
                int r3 = ~r3
                r5 = -206709775(0xfffffffff3addbf1, float:-2.7549081E31)
                r3 = r3 | r5
                int r3 = r3 * 672
                r8 = -770654315(0xffffffffd210bf95, float:-1.55422376E11)
                int r3 = r3 + r8
                int r8 = ~r4
                r9 = 1230516635(0x4958319b, float:885529.7)
                r9 = r9 | r8
                int r9 = ~r9
                r4 = r4 | r5
                int r4 = ~r4
                r4 = r4 | r9
                int r4 = r4 * -672
                int r4 = r4 + r3
                r3 = 206709774(0xc52240e, float:1.6188661E-31)
                r3 = r3 | r8
                int r3 = ~r3
                r5 = 1091047825(0x41081191, float:8.504289)
                r3 = r3 | r5
                int r3 = r3 * 672
                int r3 = r3 + r4
                r2 = r2 & r3
                r3 = r1 ^ r2
                r1 = r1 & r2
                r1 = r1 | r3
                r2 = 542074309(0x204f65c5, float:1.7567255E-19)
                if (r1 != r2) goto L_0x0a45
            L_0x0877:
                int r1 = android.os.Build.VERSION.SDK_INT
                r2 = 33
                if (r1 <= r2) goto L_0x0991
                float r1 = android.view.ViewConfiguration.getScrollFriction()
                java.lang.String r2 = ""
                r3 = 0
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                int r1 = -r1
                r3 = r1 & 128(0x80, float:1.794E-43)
                r1 = r1 | 128(0x80, float:1.794E-43)
                int r3 = r3 + r1
                r1 = 1
                java.lang.Object[] r4 = new java.lang.Object[r1]
                r5 = 0
                l(r5, r5, r3, r2, r4)
                r2 = 0
                r3 = r4[r2]
                java.lang.String r3 = (java.lang.String) r3
                java.lang.Object[] r4 = new java.lang.Object[r1]     // Catch:{ all -> 0x004b }
                r4[r2] = r3     // Catch:{ all -> 0x004b }
                r1 = 1072162292(0x3fe7e5f4, float:1.8117051)
                java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x004b }
                if (r1 != 0) goto L_0x08e1
                r5 = r40
                r3 = 48
                int r1 = android.text.TextUtils.lastIndexOf(r5, r3)     // Catch:{ all -> 0x004b }
                r3 = 24
                int r8 = r1 + 24
                double r9 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r2)     // Catch:{ all -> 0x004b }
                r1 = 0
                int r3 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
                int r1 = 24219 - r3
                char r9 = (char) r1     // Catch:{ all -> 0x004b }
                int r1 = android.text.TextUtils.indexOf(r5, r5)     // Catch:{ all -> 0x004b }
                int r10 = r1 + 2019
                r1 = 0
                byte r2 = (byte) r1     // Catch:{ all -> 0x004b }
                byte r3 = (byte) r2     // Catch:{ all -> 0x004b }
                byte[] r11 = $$a     // Catch:{ all -> 0x004b }
                int r11 = r11.length     // Catch:{ all -> 0x004b }
                byte r11 = (byte) r11     // Catch:{ all -> 0x004b }
                r12 = 1
                java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ all -> 0x004b }
                i(r2, r3, r11, r13)     // Catch:{ all -> 0x004b }
                r2 = r13[r1]     // Catch:{ all -> 0x004b }
                r13 = r2
                java.lang.String r13 = (java.lang.String) r13     // Catch:{ all -> 0x004b }
                java.lang.Class[] r14 = new java.lang.Class[r12]     // Catch:{ all -> 0x004b }
                r14[r1] = r34     // Catch:{ all -> 0x004b }
                r11 = -277044774(0xffffffffef7ca1da, float:-7.818589E28)
                r12 = 0
                java.lang.Object r1 = com.facetec.sdk.jf.c(r8, r9, r10, r11, r12, r13, r14)     // Catch:{ all -> 0x004b }
                goto L_0x08e3
            L_0x08e1:
                r5 = r40
            L_0x08e3:
                java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x004b }
                r2 = 0
                java.lang.Object r1 = r1.invoke(r2, r4)     // Catch:{ all -> 0x004b }
                java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x004b }
                long r1 = r1.longValue()     // Catch:{ all -> 0x004b }
                r3 = 1360309682(0x5114adb2, float:3.991058E10)
                long r3 = (long) r3
                java.lang.Thread r8 = java.lang.Thread.currentThread()
                int r8 = r8.getPriority()
                r9 = 375(0x177, float:5.25E-43)
                long r9 = (long) r9
                long r9 = r9 * r3
                r11 = -747(0xfffffffffffffd15, float:NaN)
                long r11 = (long) r11
                long r11 = r11 * r1
                long r11 = r11 + r9
                r9 = -374(0xfffffffffffffe8a, float:NaN)
                long r9 = (long) r9
                long r13 = r3 ^ r6
                long r35 = r13 | r1
                long r35 = r35 ^ r6
                r37 = r13
                long r13 = (long) r8
                long r13 = r13 ^ r6
                long r13 = r13 | r3
                long r13 = r13 ^ r6
                long r35 = r35 | r13
                long r9 = r9 * r35
                long r9 = r9 + r11
                r8 = 748(0x2ec, float:1.048E-42)
                long r11 = (long) r8
                long r1 = r1 ^ r6
                long r3 = r3 | r1
                long r3 = r3 ^ r6
                long r11 = r11 * r3
                long r11 = r11 + r9
                r3 = 374(0x176, float:5.24E-43)
                long r3 = (long) r3
                long r1 = r37 | r1
                long r1 = r1 ^ r6
                long r1 = r1 | r13
                long r3 = r3 * r1
                long r3 = r3 + r11
                r1 = -2104362322(0xffffffff8291faae, float:-2.1449718E-37)
                long r1 = (long) r1
                long r3 = r3 + r1
                r1 = 32
                long r8 = r3 >> r1
                int r1 = (int) r8
                java.lang.Runtime r2 = java.lang.Runtime.getRuntime()
                long r8 = r2.maxMemory()
                int r2 = (int) r8
                r8 = -2170901(0xffffffffffdedfeb, float:NaN)
                r8 = r8 | r2
                int r8 = ~r8
                r9 = 285247744(0x11008900, float:1.0139636E-28)
                r8 = r8 | r9
                int r8 = r8 * 449
                r10 = 2008055958(0x77b08096, float:7.1597834E33)
                int r8 = r8 + r10
                int r2 = ~r2
                r10 = -2170901(0xffffffffffdedfeb, float:NaN)
                r2 = r2 | r10
                int r2 = ~r2
                r2 = r2 | r9
                int r2 = r2 * 449
                int r2 = r2 + r8
                r1 = r1 & r2
                int r2 = (int) r3
                int r3 = android.support.v4.media.session.h.h()
                r4 = -2129345163(0xffffffff8114c575, float:-2.7324975E-38)
                r4 = r4 | r3
                int r4 = ~r4
                r8 = 675291264(0x28402080, float:1.0665188E-14)
                r4 = r4 | r8
                int r4 = r4 * -140
                r8 = -1503247977(0xffffffffa6664197, float:-7.988617E-16)
                int r4 = r4 + r8
                r8 = -1454053899(0xffffffffa954e5f5, float:-4.7272912E-14)
                r8 = r8 | r3
                int r8 = ~r8
                int r8 = r8 * 70
                int r8 = r8 + r4
                r4 = 692118752(0x2940e4e0, float:4.283108E-14)
                r3 = r3 | r4
                int r3 = ~r3
                r4 = -1470881387(0xffffffffa8542195, float:-1.1775646E-14)
                r3 = r3 | r4
                int r3 = r3 * 70
                int r3 = r3 + r8
                r2 = r2 & r3
                r3 = r1 ^ r2
                r1 = r1 & r2
                r1 = r1 | r3
                r2 = 1
                if (r1 != r2) goto L_0x098e
                r1 = 1
                goto L_0x0a41
            L_0x098e:
                r1 = 0
                goto L_0x0a41
            L_0x0991:
                r5 = r40
                r1 = 0
                int r2 = android.graphics.ImageFormat.getBitsPerPixel(r1)
                int r1 = com.facetec.sdk.nm.i()
                int r3 = r2 * 284
                r4 = -36096(0xffffffffffff7300, float:NaN)
                int r3 = r3 + r4
                int r4 = ~r2
                r8 = r4 | 128(0x80, float:1.794E-43)
                int r8 = ~r8
                r9 = r4 ^ r1
                r10 = r4 & r1
                r9 = r9 | r10
                int r9 = ~r9
                r10 = r8 ^ r9
                r8 = r8 & r9
                r8 = r8 | r10
                int r8 = r8 * -283
                int r8 = -r8
                int r8 = -r8
                int r8 = ~r8
                int r3 = r3 - r8
                r8 = 1
                int r3 = r3 - r8
                r8 = -129(0xffffffffffffff7f, float:NaN)
                r9 = r8 ^ r2
                r2 = r2 & r8
                r2 = r2 | r9
                int r2 = ~r2
                int r2 = r2 * 283
                int r2 = r2 + r3
                r3 = r4 ^ -129(0xffffffffffffff7f, float:NaN)
                r4 = r4 & -129(0xffffffffffffff7f, float:NaN)
                r3 = r3 | r4
                r4 = r3 ^ r1
                r1 = r1 & r3
                r1 = r1 | r4
                int r1 = ~r1
                int r1 = r1 * 283
                int r1 = -r1
                int r1 = -r1
                r3 = r2 ^ r1
                r1 = r1 & r2
                r2 = 1
                int r1 = r1 << r2
                int r3 = r3 + r1
                java.lang.Object[] r1 = new java.lang.Object[r2]
                java.lang.String r4 = ""
                r8 = 0
                l(r8, r8, r3, r4, r1)
                r3 = 0
                r1 = r1[r3]
                java.lang.String r1 = (java.lang.String) r1
                java.lang.Object[] r4 = new java.lang.Object[r2]     // Catch:{ all -> 0x004b }
                r4[r3] = r1     // Catch:{ all -> 0x004b }
                r1 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                java.lang.Object r2 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x004b }
                if (r2 != 0) goto L_0x0a23
                r1 = 48
                int r2 = android.text.TextUtils.lastIndexOf(r5, r1, r3)     // Catch:{ all -> 0x004b }
                r1 = 23
                int r8 = 23 - r2
                int r1 = android.text.TextUtils.getTrimmedLength(r5)     // Catch:{ all -> 0x004b }
                r2 = 52382(0xcc9e, float:7.3403E-41)
                int r1 = r1 + r2
                char r9 = (char) r1     // Catch:{ all -> 0x004b }
                int r1 = android.graphics.Color.alpha(r3)     // Catch:{ all -> 0x004b }
                int r10 = 1923 - r1
                byte r1 = (byte) r3     // Catch:{ all -> 0x004b }
                byte r2 = (byte) r1     // Catch:{ all -> 0x004b }
                byte r11 = (byte) r2     // Catch:{ all -> 0x004b }
                r12 = 1
                java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ all -> 0x004b }
                i(r1, r2, r11, r13)     // Catch:{ all -> 0x004b }
                r1 = r13[r3]     // Catch:{ all -> 0x004b }
                r13 = r1
                java.lang.String r13 = (java.lang.String) r13     // Catch:{ all -> 0x004b }
                java.lang.Class[] r14 = new java.lang.Class[r12]     // Catch:{ all -> 0x004b }
                r14[r3] = r34     // Catch:{ all -> 0x004b }
                r11 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                r12 = 0
                java.lang.Object r2 = com.facetec.sdk.jf.c(r8, r9, r10, r11, r12, r13, r14)     // Catch:{ all -> 0x004b }
            L_0x0a23:
                java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x004b }
                r1 = 0
                java.lang.Object r2 = r2.invoke(r1, r4)     // Catch:{ all -> 0x004b }
                r1 = 48
                r3 = 1
                r4 = 0
                int[] r8 = new int[]{r1, r3, r4, r3}
                java.lang.Object[] r1 = new java.lang.Object[r3]
                java.lang.String r3 = "\u0001"
                k(r4, r3, r8, r1)
                r1 = r1[r4]
                java.lang.String r1 = (java.lang.String) r1
                boolean r1 = r2.equals(r1)
            L_0x0a41:
                if (r1 == 0) goto L_0x0a4d
                r1 = 1
                goto L_0x0a4e
            L_0x0a45:
                r5 = r40
                goto L_0x0a4d
            L_0x0a48:
                r5 = r9
                goto L_0x0a4d
            L_0x0a4a:
                r5 = r9
                r34 = r12
            L_0x0a4d:
                r1 = 0
            L_0x0a4e:
                if (r1 == 0) goto L_0x0ac1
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
                long r2 = android.os.SystemClock.elapsedRealtime()
                int r3 = (int) r2
                r2 = 503156073(0x1dfd8d69, float:6.7114757E-21)
                r2 = r2 | r3
                int r2 = ~r2
                r4 = -756991458(0xffffffffd2e13a1e, float:-4.83671343E11)
                r2 = r2 | r4
                int r2 = r2 * -948
                r4 = -365115717(0xffffffffea3cc6bb, float:-5.7054133E25)
                int r2 = r2 + r4
                r4 = -537018497(0xffffffffdffdbf7f, float:-3.6568945E19)
                int r3 = ~r3
                r3 = r3 | r4
                int r3 = ~r3
                r4 = -948(0xfffffffffffffc4c, float:NaN)
                r5 = -1756986668(0xffffffff974682d4, float:-6.414238E-25)
                int r2 = android.support.v4.media.session.h.k(r3, r4, r2, r5)
                r3 = 16
                r4 = r2 | 16
                r5 = 1
                int r4 = r4 << r5
                r2 = r2 ^ r3
                int r4 = r4 - r2
                int r2 = -r4
                int r2 = -r2
                int r2 = ~r2
                r3 = 745564201(0x2c706829, float:3.4163872E-12)
                int r3 = r3 - r2
                r2 = 13
                int r2 = r3 << 13
                r4 = r3 & r2
                int r4 = ~r4
                r2 = r2 | r3
                r2 = r2 & r4
                r3 = 17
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
            L_0x0ac1:
                r3 = 1
                r4 = 0
                r1 = 8
                r2 = 176(0xb0, float:2.47E-43)
                r8 = 49
                int[] r1 = new int[]{r8, r1, r2, r4}
                java.lang.Object[] r2 = new java.lang.Object[r3]
                java.lang.String r8 = "\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001"
                k(r3, r8, r1, r2)
                r1 = r2[r4]
                r40 = r1
                java.lang.String r40 = (java.lang.String) r40
                long r1 = android.view.ViewConfiguration.getZoomControlsTimeout()
                java.lang.String r3 = ""
                java.lang.String r4 = ""
                java.lang.String r8 = "\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001"
                java.lang.String r11 = "\u0001\u0001\u0001\u0000\u0001\u0000"
                java.lang.String r12 = "\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001"
                java.lang.String r14 = ""
                java.lang.String r10 = ""
                java.lang.String r15 = "\u0000\u0000"
                java.lang.String r13 = ""
                java.lang.String r9 = "\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001"
                r37 = r6
                java.lang.String r7 = "\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001"
                java.lang.String r6 = "\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000"
                r68 = r5
                java.lang.String r5 = ""
                r54 = r5
                java.lang.String r5 = "\u0001\u0001\u0001\u0000\u0000\u0000\u0001"
                r55 = r5
                java.lang.String r5 = "\u0001\u0000\u0001\u0001\u0001\u0001\u0000"
                r56 = r5
                java.lang.String r5 = "\u0001\u0000"
                r58 = r5
                java.lang.String r5 = ""
                r59 = r5
                java.lang.String r5 = ""
                r60 = r5
                java.lang.String r5 = ""
                r61 = r5
                java.lang.String r5 = ""
                r62 = r5
                java.lang.String r5 = "\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0000"
                r63 = r5
                java.lang.String r5 = "\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0000"
                r64 = r5
                java.lang.String r5 = ""
                r65 = r5
                java.lang.String r5 = ""
                r66 = r5
                java.lang.String r5 = ""
                r67 = r5
                java.lang.String r5 = "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0000"
                r69 = r5
                java.lang.String r5 = "\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001"
                r70 = r5
                r31 = 0
                int r5 = (r1 > r31 ? 1 : (r1 == r31 ? 0 : -1))
                int r1 = -r5
                int r1 = -r1
                r2 = r1 & 126(0x7e, float:1.77E-43)
                r1 = r1 | 126(0x7e, float:1.77E-43)
                int r2 = r2 + r1
                r1 = 1
                java.lang.Object[] r5 = new java.lang.Object[r1]
                r1 = 0
                l(r1, r1, r2, r3, r5)
                r2 = 0
                r3 = r5[r2]
                r41 = r3
                java.lang.String r41 = (java.lang.String) r41
                int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r2)
                int r3 = -r3
                r5 = r3 ^ 127(0x7f, float:1.78E-43)
                r3 = r3 & 127(0x7f, float:1.78E-43)
                r2 = 1
                int r3 = r3 << r2
                int r5 = r5 + r3
                java.lang.Object[] r3 = new java.lang.Object[r2]
                l(r1, r1, r5, r4, r3)
                r1 = 0
                r3 = r3[r1]
                r42 = r3
                java.lang.String r42 = (java.lang.String) r42
                r3 = 9
                r4 = 159(0x9f, float:2.23E-43)
                r5 = 57
                int[] r3 = new int[]{r5, r3, r4, r1}
                java.lang.Object[] r4 = new java.lang.Object[r2]
                k(r1, r8, r3, r4)
                r3 = r4[r1]
                r43 = r3
                java.lang.String r43 = (java.lang.String) r43
                r3 = 66
                r4 = 6
                r5 = 13
                r8 = 5
                int[] r3 = new int[]{r3, r4, r5, r8}
                java.lang.Object[] r8 = new java.lang.Object[r2]
                k(r2, r11, r3, r8)
                r3 = r8[r1]
                r44 = r3
                java.lang.String r44 = (java.lang.String) r44
                r3 = 72
                r8 = 11
                int[] r3 = new int[]{r3, r5, r1, r8}
                java.lang.Object[] r5 = new java.lang.Object[r2]
                k(r1, r12, r3, r5)
                r2 = r5[r1]
                r45 = r2
                java.lang.String r45 = (java.lang.String) r45
                int r1 = android.view.KeyEvent.getModifierMetaStateMask()
                byte r1 = (byte) r1
                int r1 = -r1
                int r2 = com.facetec.sdk.qh.b.c()
                int r3 = r1 * -244
                r5 = r3 | 30996(0x7914, float:4.3435E-41)
                r8 = 1
                int r5 = r5 << r8
                r3 = r3 ^ 30996(0x7914, float:4.3435E-41)
                int r5 = r5 - r3
                int r3 = ~r2
                r8 = -127(0xffffffffffffff81, float:NaN)
                r11 = r8 ^ r3
                r3 = r3 & r8
                r3 = r3 | r11
                int r3 = ~r3
                r11 = r8 ^ r1
                r12 = r8 & r1
                r11 = r11 | r12
                int r11 = ~r11
                r12 = r3 ^ r11
                r3 = r3 & r11
                r3 = r3 | r12
                int r3 = r3 * -245
                r11 = r5 & r3
                r3 = r3 | r5
                int r11 = r11 + r3
                r3 = r8 ^ r2
                r5 = r8 & r2
                r3 = r3 | r5
                int r3 = ~r3
                int r3 = r3 * -245
                int r3 = r3 + r11
                r5 = -127(0xffffffffffffff81, float:NaN)
                r2 = r2 | r5
                int r2 = ~r2
                r1 = r1 | r2
                int r1 = r1 * 245
                int r1 = ~r1
                int r3 = r3 - r1
                r1 = 1
                int r3 = r3 - r1
                java.lang.Object[] r2 = new java.lang.Object[r1]
                r5 = 0
                l(r5, r5, r3, r14, r2)
                r3 = 0
                r2 = r2[r3]
                r46 = r2
                java.lang.String r46 = (java.lang.String) r46
                int r2 = android.graphics.Color.argb(r3, r3, r3, r3)
                int r2 = -r2
                r8 = r2 & 127(0x7f, float:1.78E-43)
                r2 = r2 | 127(0x7f, float:1.78E-43)
                int r8 = r8 + r2
                java.lang.Object[] r2 = new java.lang.Object[r1]
                l(r5, r5, r8, r10, r2)
                r2 = r2[r3]
                r47 = r2
                java.lang.String r47 = (java.lang.String) r47
                r2 = 85
                r5 = 93
                r8 = 2
                int[] r2 = new int[]{r2, r8, r5, r8}
                java.lang.Object[] r5 = new java.lang.Object[r1]
                k(r3, r15, r2, r5)
                r2 = r5[r3]
                r48 = r2
                java.lang.String r48 = (java.lang.String) r48
                long r2 = android.view.ViewConfiguration.getZoomControlsTimeout()
                r10 = 0
                int r5 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
                int r2 = -r5
                r3 = r2 | 128(0x80, float:1.794E-43)
                int r3 = r3 << r1
                r2 = r2 ^ 128(0x80, float:1.794E-43)
                int r3 = r3 - r2
                java.lang.Object[] r2 = new java.lang.Object[r1]
                r5 = 0
                l(r5, r5, r3, r13, r2)
                r3 = 0
                r2 = r2[r3]
                r49 = r2
                java.lang.String r49 = (java.lang.String) r49
                r2 = 10
                r5 = 189(0xbd, float:2.65E-43)
                r8 = 87
                int[] r2 = new int[]{r8, r2, r5, r3}
                java.lang.Object[] r5 = new java.lang.Object[r1]
                k(r3, r9, r2, r5)
                r2 = r5[r3]
                r50 = r2
                java.lang.String r50 = (java.lang.String) r50
                r2 = 8
                r5 = 136(0x88, float:1.9E-43)
                r8 = 97
                int[] r2 = new int[]{r8, r2, r5, r3}
                java.lang.Object[] r5 = new java.lang.Object[r1]
                k(r3, r7, r2, r5)
                r2 = r5[r3]
                r51 = r2
                java.lang.String r51 = (java.lang.String) r51
                r2 = 105(0x69, float:1.47E-43)
                r5 = 12
                r7 = 23
                r8 = 2
                int[] r2 = new int[]{r2, r5, r7, r8}
                java.lang.Object[] r5 = new java.lang.Object[r1]
                r7 = 0
                k(r1, r7, r2, r5)
                r2 = r5[r3]
                r52 = r2
                java.lang.String r52 = (java.lang.String) r52
                r2 = 117(0x75, float:1.64E-43)
                r5 = 14
                int[] r2 = new int[]{r2, r5, r3, r3}
                java.lang.Object[] r5 = new java.lang.Object[r1]
                k(r3, r6, r2, r5)
                r2 = r5[r3]
                r53 = r2
                java.lang.String r53 = (java.lang.String) r53
                int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r3)
                int r2 = -r2
                r5 = r2 ^ 127(0x7f, float:1.78E-43)
                r2 = r2 & 127(0x7f, float:1.78E-43)
                int r2 = r2 << r1
                int r5 = r5 + r2
                java.lang.Object[] r2 = new java.lang.Object[r1]
                r7 = r54
                r6 = 0
                l(r6, r6, r5, r7, r2)
                r2 = r2[r3]
                r54 = r2
                java.lang.String r54 = (java.lang.String) r54
                r2 = 131(0x83, float:1.84E-43)
                r5 = 7
                int[] r2 = new int[]{r2, r5, r3, r3}
                java.lang.Object[] r5 = new java.lang.Object[r1]
                r6 = r55
                k(r3, r6, r2, r5)
                r2 = r5[r3]
                r55 = r2
                java.lang.String r55 = (java.lang.String) r55
                r2 = 7
                r5 = 198(0xc6, float:2.77E-43)
                r6 = 138(0x8a, float:1.93E-43)
                int[] r2 = new int[]{r6, r2, r5, r3}
                java.lang.Object[] r5 = new java.lang.Object[r1]
                r6 = r56
                k(r1, r6, r2, r5)
                r2 = r5[r3]
                r56 = r2
                java.lang.String r56 = (java.lang.String) r56
                r2 = 145(0x91, float:2.03E-43)
                r5 = 48
                r6 = 2
                int[] r2 = new int[]{r2, r6, r5, r6}
                java.lang.Object[] r5 = new java.lang.Object[r1]
                r6 = r58
                k(r1, r6, r2, r5)
                r2 = r5[r3]
                r57 = r2
                java.lang.String r57 = (java.lang.String) r57
                r2 = r68
                int r5 = android.text.TextUtils.indexOf(r2, r2, r3, r3)
                int r5 = 127 - r5
                java.lang.Object[] r6 = new java.lang.Object[r1]
                r8 = r59
                r7 = 0
                l(r7, r7, r5, r8, r6)
                r5 = r6[r3]
                r58 = r5
                java.lang.String r58 = (java.lang.String) r58
                float r5 = android.media.AudioTrack.getMinVolume()
                r6 = 0
                int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
                r6 = r5 ^ 127(0x7f, float:1.78E-43)
                r5 = r5 & 127(0x7f, float:1.78E-43)
                int r5 = r5 << r1
                int r6 = r6 + r5
                java.lang.Object[] r5 = new java.lang.Object[r1]
                r1 = r60
                l(r7, r7, r6, r1, r5)
                r1 = r5[r3]
                r59 = r1
                java.lang.String r59 = (java.lang.String) r59
                int r1 = android.view.ViewConfiguration.getJumpTapTimeout()
                r3 = 16
                int r1 = r1 >> r3
                int r1 = -r1
                int r3 = com.facetec.sdk.aq.c.c()
                int r5 = r1 * 302
                r6 = 76581(0x12b25, float:1.07313E-40)
                int r5 = r5 + r6
                int r6 = ~r1
                int r7 = ~r3
                r8 = r6 ^ r7
                r6 = r6 & r7
                r6 = r6 | r8
                int r6 = ~r6
                r8 = r6 ^ 127(0x7f, float:1.78E-43)
                r6 = r6 & 127(0x7f, float:1.78E-43)
                r6 = r6 | r8
                int r6 = r6 * -602
                int r6 = -r6
                int r6 = -r6
                r8 = r5 & r6
                r5 = r5 | r6
                int r8 = r8 + r5
                int r5 = ~r1
                r6 = -128(0xffffffffffffff80, float:NaN)
                r9 = r5 ^ -128(0xffffffffffffff80, float:NaN)
                r10 = r5 & -128(0xffffffffffffff80, float:NaN)
                r6 = r9 | r10
                int r6 = ~r6
                r9 = r5 ^ r3
                r5 = r5 & r3
                r5 = r5 | r9
                int r5 = ~r5
                r9 = r6 ^ r5
                r5 = r5 & r6
                r5 = r5 | r9
                r6 = r7 ^ r1
                r1 = r1 & r7
                r1 = r1 | r6
                r6 = r1 ^ 127(0x7f, float:1.78E-43)
                r1 = r1 & 127(0x7f, float:1.78E-43)
                r1 = r1 | r6
                int r1 = ~r1
                r1 = r1 | r5
                int r1 = r1 * -301
                int r1 = -r1
                int r1 = -r1
                int r1 = ~r1
                int r8 = r8 - r1
                r1 = 1
                int r8 = r8 - r1
                int r1 = ~r3
                r3 = r1 ^ 127(0x7f, float:1.78E-43)
                r1 = r1 & 127(0x7f, float:1.78E-43)
                r1 = r1 | r3
                int r1 = ~r1
                int r1 = r1 * 301
                int r1 = -r1
                int r1 = -r1
                r3 = r8 & r1
                r1 = r1 | r8
                int r3 = r3 + r1
                r1 = 1
                java.lang.Object[] r5 = new java.lang.Object[r1]
                r7 = r61
                r6 = 0
                l(r6, r6, r3, r7, r5)
                r3 = 0
                r5 = r5[r3]
                r60 = r5
                java.lang.String r60 = (java.lang.String) r60
                long r5 = android.os.SystemClock.currentThreadTimeMillis()
                r7 = -1
                int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                int r3 = -r3
                r5 = r3 | 128(0x80, float:1.794E-43)
                int r5 = r5 << r1
                r3 = r3 ^ 128(0x80, float:1.794E-43)
                int r5 = r5 - r3
                java.lang.Object[] r3 = new java.lang.Object[r1]
                r7 = r62
                r6 = 0
                l(r6, r6, r5, r7, r3)
                r5 = 0
                r3 = r3[r5]
                r61 = r3
                java.lang.String r61 = (java.lang.String) r61
                r3 = 147(0x93, float:2.06E-43)
                r6 = 9
                int[] r3 = new int[]{r3, r6, r5, r5}
                java.lang.Object[] r6 = new java.lang.Object[r1]
                r7 = r63
                k(r1, r7, r3, r6)
                r3 = r6[r5]
                r62 = r3
                java.lang.String r62 = (java.lang.String) r62
                r3 = 156(0x9c, float:2.19E-43)
                r6 = 10
                int[] r3 = new int[]{r3, r6, r5, r5}
                java.lang.Object[] r6 = new java.lang.Object[r1]
                r7 = r64
                k(r1, r7, r3, r6)
                r3 = r6[r5]
                r63 = r3
                java.lang.String r63 = (java.lang.String) r63
                double r6 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r5)
                r8 = 0
                int r3 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                int r3 = -r3
                r6 = r3 ^ 127(0x7f, float:1.78E-43)
                r3 = r3 & 127(0x7f, float:1.78E-43)
                int r3 = r3 << r1
                int r6 = r6 + r3
                java.lang.Object[] r3 = new java.lang.Object[r1]
                r8 = r65
                r7 = 0
                l(r7, r7, r6, r8, r3)
                r3 = r3[r5]
                r64 = r3
                java.lang.String r64 = (java.lang.String) r64
                r3 = 48
                int r6 = android.text.TextUtils.lastIndexOf(r2, r3, r5)
                int r3 = -r6
                int r3 = -r3
                r6 = r3 & 128(0x80, float:1.794E-43)
                r3 = r3 | 128(0x80, float:1.794E-43)
                int r6 = r6 + r3
                java.lang.Object[] r3 = new java.lang.Object[r1]
                r8 = r66
                l(r7, r7, r6, r8, r3)
                r3 = r3[r5]
                r65 = r3
                java.lang.String r65 = (java.lang.String) r65
                r3 = 0
                float r6 = android.util.TypedValue.complexToFraction(r5, r3, r3)
                int r6 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
                int r3 = -r6
                r6 = r3 | 127(0x7f, float:1.78E-43)
                int r6 = r6 << r1
                r3 = r3 ^ 127(0x7f, float:1.78E-43)
                int r6 = r6 - r3
                java.lang.Object[] r3 = new java.lang.Object[r1]
                r8 = r67
                r7 = 0
                l(r7, r7, r6, r8, r3)
                r3 = r3[r5]
                r66 = r3
                java.lang.String r66 = (java.lang.String) r66
                r3 = 166(0xa6, float:2.33E-43)
                r6 = 14
                r7 = 2
                int[] r3 = new int[]{r3, r6, r5, r7}
                java.lang.Object[] r6 = new java.lang.Object[r1]
                r7 = r69
                k(r1, r7, r3, r6)
                r3 = r6[r5]
                r67 = r3
                java.lang.String r67 = (java.lang.String) r67
                java.lang.String[] r3 = new java.lang.String[]{r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67}
                r6 = 135(0x87, float:1.89E-43)
                r7 = 11
                int[] r6 = new int[]{r5, r7, r6, r5}
                java.lang.Object[] r7 = new java.lang.Object[r1]
                r8 = r70
                k(r5, r8, r6, r7)
                r6 = r7[r5]
                java.lang.String r6 = (java.lang.String) r6
                java.lang.Object[] r7 = new java.lang.Object[r1]     // Catch:{ all -> 0x004b }
                r7[r5] = r6     // Catch:{ all -> 0x004b }
                r1 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                java.lang.Object r5 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x004b }
                if (r5 != 0) goto L_0x0e8b
                float r1 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x004b }
                r5 = 0
                int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
                r5 = 24
                int r8 = r1 + 24
                long r5 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x004b }
                r1 = 52383(0xcc9f, float:7.3404E-41)
                r9 = 0
                int r11 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
                int r1 = r1 - r11
                char r9 = (char) r1     // Catch:{ all -> 0x004b }
                r1 = 0
                int r5 = android.view.View.MeasureSpec.getMode(r1)     // Catch:{ all -> 0x004b }
                int r10 = r5 + 1923
                byte r5 = (byte) r1     // Catch:{ all -> 0x004b }
                byte r6 = (byte) r5     // Catch:{ all -> 0x004b }
                byte r11 = (byte) r6     // Catch:{ all -> 0x004b }
                r12 = 1
                java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ all -> 0x004b }
                i(r5, r6, r11, r13)     // Catch:{ all -> 0x004b }
                r5 = r13[r1]     // Catch:{ all -> 0x004b }
                r13 = r5
                java.lang.String r13 = (java.lang.String) r13     // Catch:{ all -> 0x004b }
                java.lang.Class[] r14 = new java.lang.Class[r12]     // Catch:{ all -> 0x004b }
                r14[r1] = r34     // Catch:{ all -> 0x004b }
                r11 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                r12 = 0
                java.lang.Object r5 = com.facetec.sdk.jf.c(r8, r9, r10, r11, r12, r13, r14)     // Catch:{ all -> 0x004b }
            L_0x0e8b:
                java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch:{ all -> 0x004b }
                r1 = 0
                java.lang.Object r5 = r5.invoke(r1, r7)     // Catch:{ all -> 0x004b }
                java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x004b }
                if (r5 == 0) goto L_0x13d9
                int r1 = f11564h
                r6 = r1 ^ 59
                r1 = r1 & 59
                r7 = 1
                int r1 = r1 << r7
                int r6 = r6 + r1
                int r6 = r6 % 128
                f11563g = r6
                r1 = 6
                r6 = 0
                r8 = 11
                int[] r1 = new int[]{r8, r1, r6, r6}
                java.lang.Object[] r8 = new java.lang.Object[r7]
                java.lang.String r9 = "\u0001\u0001\u0001\u0001\u0001\u0001"
                k(r7, r9, r1, r8)
                r1 = r8[r6]
                java.lang.String r1 = (java.lang.String) r1
                r8 = 8
                r9 = 17
                int[] r8 = new int[]{r9, r8, r6, r6}
                java.lang.Object[] r9 = new java.lang.Object[r7]
                java.lang.String r7 = "\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001"
                k(r6, r7, r8, r9)
                r7 = r9[r6]
                java.lang.String r7 = (java.lang.String) r7
                java.lang.String[] r1 = new java.lang.String[]{r1, r7}
                r6 = 0
            L_0x0ece:
                r7 = 2
                if (r6 >= r7) goto L_0x0ede
                r7 = r1[r6]
                boolean r7 = r5.contains(r7)
                if (r7 == 0) goto L_0x0edb
                r1 = 1
                goto L_0x0edf
            L_0x0edb:
                r7 = -1
                int r6 = r6 - r7
                goto L_0x0ece
            L_0x0ede:
                r1 = 0
            L_0x0edf:
                if (r1 == 0) goto L_0x13d9
                r1 = 25
                r5 = 23
                r6 = 22
                r7 = 3
                int[] r1 = new int[]{r1, r5, r6, r7}
                r5 = 1
                java.lang.Object[] r6 = new java.lang.Object[r5]
                java.lang.String r7 = "\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000"
                k(r5, r7, r1, r6)
                r1 = 0
                r6 = r6[r1]
                java.lang.String r6 = (java.lang.String) r6
                java.lang.Object[] r7 = new java.lang.Object[r5]     // Catch:{ all -> 0x004b }
                r7[r1] = r6     // Catch:{ all -> 0x004b }
                r5 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                java.lang.Object r6 = com.facetec.sdk.jf.c((int) r5)     // Catch:{ all -> 0x004b }
                if (r6 != 0) goto L_0x0f3c
                int r5 = android.view.KeyEvent.getDeadChar(r1, r1)     // Catch:{ all -> 0x004b }
                r1 = 24
                int r8 = r5 + 24
                r1 = 0
                float r5 = android.graphics.PointF.length(r1, r1)     // Catch:{ all -> 0x004b }
                int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
                r1 = 52382(0xcc9e, float:7.3403E-41)
                int r5 = r1 - r5
                char r9 = (char) r5     // Catch:{ all -> 0x004b }
                int r1 = android.os.Process.getGidForName(r2)     // Catch:{ all -> 0x004b }
                int r10 = 1922 - r1
                r1 = 0
                byte r5 = (byte) r1     // Catch:{ all -> 0x004b }
                byte r6 = (byte) r5     // Catch:{ all -> 0x004b }
                byte r11 = (byte) r6     // Catch:{ all -> 0x004b }
                r12 = 1
                java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ all -> 0x004b }
                i(r5, r6, r11, r13)     // Catch:{ all -> 0x004b }
                r5 = r13[r1]     // Catch:{ all -> 0x004b }
                r13 = r5
                java.lang.String r13 = (java.lang.String) r13     // Catch:{ all -> 0x004b }
                java.lang.Class[] r14 = new java.lang.Class[r12]     // Catch:{ all -> 0x004b }
                r14[r1] = r34     // Catch:{ all -> 0x004b }
                r11 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                r12 = 0
                java.lang.Object r6 = com.facetec.sdk.jf.c(r8, r9, r10, r11, r12, r13, r14)     // Catch:{ all -> 0x004b }
            L_0x0f3c:
                java.lang.reflect.Method r6 = (java.lang.reflect.Method) r6     // Catch:{ all -> 0x004b }
                r1 = 0
                java.lang.Object r5 = r6.invoke(r1, r7)     // Catch:{ all -> 0x004b }
                int r1 = android.text.TextUtils.indexOf(r2, r2)
                int r6 = com.facetec.sdk.dx.d()
                int r7 = r1 * 755
                r8 = -95631(0xfffffffffffe8a71, float:NaN)
                r9 = r7 & r8
                r7 = r7 | r8
                int r9 = r9 + r7
                int r7 = ~r1
                r8 = r7 ^ 127(0x7f, float:1.78E-43)
                r10 = r7 & 127(0x7f, float:1.78E-43)
                r8 = r8 | r10
                int r8 = ~r8
                r10 = r7 ^ r6
                r7 = r7 & r6
                r7 = r7 | r10
                int r7 = ~r7
                r10 = r8 ^ r7
                r7 = r7 & r8
                r7 = r7 | r10
                r8 = r6 ^ 127(0x7f, float:1.78E-43)
                r10 = r6 & 127(0x7f, float:1.78E-43)
                r8 = r8 | r10
                int r8 = ~r8
                r7 = r7 | r8
                int r7 = r7 * -754
                int r7 = -r7
                int r7 = -r7
                int r7 = ~r7
                int r9 = r9 - r7
                r7 = 1
                int r9 = r9 - r7
                int r7 = ~r1
                r8 = r7 ^ 127(0x7f, float:1.78E-43)
                r10 = r7 & 127(0x7f, float:1.78E-43)
                r8 = r8 | r10
                r10 = r8 ^ r6
                r8 = r8 & r6
                r8 = r8 | r10
                int r8 = ~r8
                int r6 = ~r6
                r10 = r6 ^ r1
                r1 = r1 & r6
                r1 = r1 | r10
                r1 = r1 | 127(0x7f, float:1.78E-43)
                int r1 = ~r1
                r10 = r8 ^ r1
                r1 = r1 & r8
                r1 = r1 | r10
                int r1 = r1 * -754
                int r1 = -r1
                int r1 = -r1
                r8 = r9 | r1
                r10 = 1
                int r8 = r8 << r10
                r1 = r1 ^ r9
                int r8 = r8 - r1
                r1 = r7 ^ r6
                r6 = r6 & r7
                r1 = r1 | r6
                int r1 = r1 * 754
                r6 = r8 | r1
                int r6 = r6 << r10
                r1 = r1 ^ r8
                int r6 = r6 - r1
                java.lang.Object[] r1 = new java.lang.Object[r10]
                java.lang.String r7 = ""
                r8 = 0
                l(r8, r8, r6, r7, r1)
                r6 = 0
                r1 = r1[r6]
                java.lang.String r1 = (java.lang.String) r1
                java.lang.Object[] r7 = new java.lang.Object[r10]     // Catch:{ all -> 0x004b }
                r7[r6] = r1     // Catch:{ all -> 0x004b }
                r1 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                java.lang.Object r8 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x004b }
                if (r8 != 0) goto L_0x0ff2
                int r1 = android.view.View.combineMeasuredStates(r6, r6)     // Catch:{ all -> 0x004b }
                r6 = 24
                int r8 = r1 + 24
                float r1 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x004b }
                r6 = 0
                int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
                r6 = 52382(0xcc9e, float:7.3403E-41)
                int r1 = r1 + r6
                char r9 = (char) r1     // Catch:{ all -> 0x004b }
                long r10 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x004b }
                r12 = 0
                int r1 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
                int r10 = r1 + 1922
                r1 = 0
                byte r6 = (byte) r1     // Catch:{ all -> 0x004b }
                byte r11 = (byte) r6     // Catch:{ all -> 0x004b }
                byte r12 = (byte) r11     // Catch:{ all -> 0x004b }
                r13 = 1
                java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x004b }
                i(r6, r11, r12, r14)     // Catch:{ all -> 0x004b }
                r6 = r14[r1]     // Catch:{ all -> 0x004b }
                java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x004b }
                java.lang.Class[] r14 = new java.lang.Class[r13]     // Catch:{ all -> 0x004b }
                r14[r1] = r34     // Catch:{ all -> 0x004b }
                r11 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                r12 = 0
                r13 = r6
                java.lang.Object r8 = com.facetec.sdk.jf.c(r8, r9, r10, r11, r12, r13, r14)     // Catch:{ all -> 0x004b }
            L_0x0ff2:
                java.lang.reflect.Method r8 = (java.lang.reflect.Method) r8     // Catch:{ all -> 0x004b }
                r1 = 0
                java.lang.Object r6 = r8.invoke(r1, r7)     // Catch:{ all -> 0x004b }
                if (r5 == 0) goto L_0x1123
                r1 = 2
                java.lang.Object[] r7 = new java.lang.Object[r1]     // Catch:{ all -> 0x004b }
                r1 = 42
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x004b }
                r8 = 1
                r7[r8] = r1     // Catch:{ all -> 0x004b }
                r1 = 0
                r7[r1] = r5     // Catch:{ all -> 0x004b }
                r5 = 507135941(0x1e3a47c5, float:9.8616E-21)
                java.lang.Object r5 = com.facetec.sdk.jf.c((int) r5)     // Catch:{ all -> 0x004b }
                if (r5 != 0) goto L_0x1052
                int r5 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x004b }
                r8 = 16
                int r5 = r5 >> r8
                r9 = 24
                int r40 = 24 - r5
                int r5 = android.graphics.Color.alpha(r1)     // Catch:{ all -> 0x004b }
                char r5 = (char) r5     // Catch:{ all -> 0x004b }
                int r9 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x004b }
                int r9 = r9 >> r8
                int r8 = r9 + 689
                byte r9 = (byte) r1     // Catch:{ all -> 0x004b }
                byte r10 = (byte) r9     // Catch:{ all -> 0x004b }
                byte r11 = (byte) r10     // Catch:{ all -> 0x004b }
                r12 = 1
                java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ all -> 0x004b }
                i(r9, r10, r11, r13)     // Catch:{ all -> 0x004b }
                r9 = r13[r1]     // Catch:{ all -> 0x004b }
                r45 = r9
                java.lang.String r45 = (java.lang.String) r45     // Catch:{ all -> 0x004b }
                r9 = 2
                java.lang.Class[] r10 = new java.lang.Class[r9]     // Catch:{ all -> 0x004b }
                r10[r1] = r34     // Catch:{ all -> 0x004b }
                java.lang.Class r1 = java.lang.Integer.TYPE     // Catch:{ all -> 0x004b }
                r9 = 1
                r10[r9] = r1     // Catch:{ all -> 0x004b }
                r43 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
                r44 = 0
                r41 = r5
                r42 = r8
                r46 = r10
                java.lang.Object r5 = com.facetec.sdk.jf.c(r40, r41, r42, r43, r44, r45, r46)     // Catch:{ all -> 0x004b }
            L_0x1052:
                java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch:{ all -> 0x004b }
                r1 = 0
                java.lang.Object r5 = r5.invoke(r1, r7)     // Catch:{ all -> 0x004b }
                java.lang.Long r5 = (java.lang.Long) r5     // Catch:{ all -> 0x004b }
                long r7 = r5.longValue()     // Catch:{ all -> 0x004b }
                r1 = 394158370(0x177e6122, float:8.2194425E-25)
                long r9 = (long) r1
                java.lang.Thread r1 = java.lang.Thread.currentThread()
                int r1 = r1.getPriority()
                r5 = 302(0x12e, float:4.23E-43)
                long r11 = (long) r5
                long r11 = r11 * r9
                r5 = 603(0x25b, float:8.45E-43)
                long r13 = (long) r5
                long r13 = r13 * r7
                long r13 = r13 + r11
                r5 = -602(0xfffffffffffffda6, float:NaN)
                long r11 = (long) r5
                long r35 = r9 ^ r37
                long r4 = (long) r1
                long r40 = r4 ^ r37
                long r42 = r35 | r40
                long r42 = r42 ^ r37
                long r42 = r7 | r42
                long r11 = r11 * r42
                long r11 = r11 + r13
                r1 = -301(0xfffffffffffffed3, float:NaN)
                long r13 = (long) r1
                long r42 = r7 ^ r37
                long r42 = r35 | r42
                long r42 = r42 ^ r37
                long r4 = r35 | r4
                long r4 = r4 ^ r37
                long r4 = r42 | r4
                long r9 = r40 | r9
                long r9 = r9 | r7
                long r9 = r9 ^ r37
                long r4 = r4 | r9
                long r13 = r13 * r4
                long r13 = r13 + r11
                r1 = 301(0x12d, float:4.22E-43)
                long r4 = (long) r1
                long r7 = r40 | r7
                long r7 = r7 ^ r37
                long r4 = r4 * r7
                long r4 = r4 + r13
                r1 = 1243489177(0x4a1e2399, float:2590950.2)
                long r7 = (long) r1
                long r4 = r4 + r7
                r1 = 32
                long r7 = r4 >> r1
                int r1 = (int) r7
                int r7 = android.support.v4.media.session.h.h()
                r8 = 25428224(0x1840100, float:4.8490577E-38)
                r9 = r7 | r8
                r10 = 988(0x3dc, float:1.384E-42)
                int r9 = r9 * 988
                r10 = 1176998126(0x462790ee, float:10724.232)
                int r9 = r9 + r10
                int r10 = ~r7
                r11 = 160373521(0x98f1b11, float:3.445145E-33)
                r11 = r11 | r10
                int r11 = ~r11
                r12 = 1141907592(0x44102088, float:576.5083)
                r11 = r11 | r12
                int r11 = r11 * -1976
                int r11 = r11 + r9
                r9 = -1276852890(0xffffffffb3e4c566, float:-1.0652984E-7)
                r7 = r7 | r9
                int r7 = ~r7
                r7 = r7 | r8
                r8 = 1276852889(0x4c1b3a99, float:4.0692324E7)
                r8 = r8 | r10
                int r8 = ~r8
                r7 = r7 | r8
                r8 = 988(0x3dc, float:1.384E-42)
                int r7 = r7 * 988
                int r7 = r7 + r11
                r1 = r1 & r7
                int r5 = (int) r4
                long r7 = android.os.SystemClock.elapsedRealtime()
                int r4 = (int) r7
                int r7 = ~r4
                r8 = -285223591(0xffffffffeeffd559, float:-3.95883E28)
                r8 = r8 | r7
                int r8 = ~r8
                r9 = 1722450000(0x66aa8050, float:4.0258462E23)
                r8 = r8 | r9
                r9 = 424704678(0x19507aa6, float:1.0778117E-23)
                r4 = r4 | r9
                int r4 = ~r4
                r4 = r4 | r8
                int r4 = r4 * -68
                r8 = 1985331385(0x7655c0b9, float:1.0838556E33)
                int r4 = r4 + r8
                r8 = 2147154678(0x7ffafaf6, float:NaN)
                r8 = r8 | r7
                int r8 = ~r8
                int r8 = r8 * -68
                int r8 = r8 + r4
                r4 = -424704679(0xffffffffe6af8559, float:-4.14437E23)
                r4 = r4 | r7
                int r4 = ~r4
                r7 = 1861931088(0x6efad050, float:3.8811543E28)
                r4 = r4 | r7
                int r4 = r4 * 68
                int r4 = r4 + r8
                r4 = r4 & r5
                r1 = r1 | r4
                r4 = 477111747(0x1c7025c3, float:7.9458145E-22)
                if (r1 == r4) goto L_0x111d
                r1 = 18
                goto L_0x111f
            L_0x111d:
                r1 = 20
            L_0x111f:
                r4 = 20
                if (r1 == r4) goto L_0x1241
            L_0x1123:
                if (r6 == 0) goto L_0x13d9
                r1 = 2
                java.lang.Object[] r4 = new java.lang.Object[r1]     // Catch:{ all -> 0x004b }
                r1 = 42
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x004b }
                r5 = 1
                r4[r5] = r1     // Catch:{ all -> 0x004b }
                r1 = 0
                r4[r1] = r6     // Catch:{ all -> 0x004b }
                r1 = 507135941(0x1e3a47c5, float:9.8616E-21)
                java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x004b }
                if (r1 != 0) goto L_0x117c
                float r1 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x004b }
                r5 = 0
                int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
                r5 = 23
                int r6 = r1 + 23
                long r7 = android.os.SystemClock.elapsedRealtimeNanos()     // Catch:{ all -> 0x004b }
                r9 = 0
                int r1 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
                r5 = -1
                int r1 = r1 + r5
                char r7 = (char) r1     // Catch:{ all -> 0x004b }
                long r11 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x004b }
                int r1 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
                int r8 = 690 - r1
                r1 = 0
                byte r5 = (byte) r1     // Catch:{ all -> 0x004b }
                byte r9 = (byte) r5     // Catch:{ all -> 0x004b }
                byte r10 = (byte) r9     // Catch:{ all -> 0x004b }
                r11 = 1
                java.lang.Object[] r12 = new java.lang.Object[r11]     // Catch:{ all -> 0x004b }
                i(r5, r9, r10, r12)     // Catch:{ all -> 0x004b }
                r5 = r12[r1]     // Catch:{ all -> 0x004b }
                r11 = r5
                java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x004b }
                r5 = 2
                java.lang.Class[] r12 = new java.lang.Class[r5]     // Catch:{ all -> 0x004b }
                r12[r1] = r34     // Catch:{ all -> 0x004b }
                java.lang.Class r1 = java.lang.Integer.TYPE     // Catch:{ all -> 0x004b }
                r5 = 1
                r12[r5] = r1     // Catch:{ all -> 0x004b }
                r9 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
                r10 = 0
                java.lang.Object r1 = com.facetec.sdk.jf.c(r6, r7, r8, r9, r10, r11, r12)     // Catch:{ all -> 0x004b }
            L_0x117c:
                java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x004b }
                r5 = 0
                java.lang.Object r1 = r1.invoke(r5, r4)     // Catch:{ all -> 0x004b }
                java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x004b }
                long r4 = r1.longValue()     // Catch:{ all -> 0x004b }
                r1 = 1026083745(0x3d28cba1, float:0.04120982)
                long r6 = (long) r1
                int r1 = java.lang.Thread.activeCount()
                r8 = 371(0x173, float:5.2E-43)
                long r8 = (long) r8
                long r10 = r8 * r6
                long r8 = r8 * r4
                long r8 = r8 + r10
                r10 = -370(0xfffffffffffffe8e, float:NaN)
                long r10 = (long) r10
                long r12 = r4 ^ r37
                long r14 = (long) r1
                long r35 = r14 ^ r37
                long r40 = r12 | r35
                long r40 = r40 ^ r37
                long r42 = r6 ^ r37
                long r44 = r42 | r14
                long r44 = r44 ^ r37
                long r40 = r40 | r44
                long r40 = r40 * r10
                long r40 = r40 + r8
                long r8 = r42 | r35
                long r8 = r8 ^ r37
                long r12 = r12 | r14
                long r12 = r12 ^ r37
                long r8 = r8 | r12
                long r4 = r4 | r6
                long r4 = r4 ^ r37
                long r6 = r8 | r4
                long r10 = r10 * r6
                long r10 = r10 + r40
                r1 = 370(0x172, float:5.18E-43)
                long r6 = (long) r1
                long r6 = r6 * r4
                long r6 = r6 + r10
                r1 = 611563802(0x2473b91a, float:5.2849013E-17)
                long r4 = (long) r1
                long r6 = r6 + r4
                r1 = 32
                long r4 = r6 >> r1
                int r1 = (int) r4
                java.lang.Runtime r4 = java.lang.Runtime.getRuntime()
                long r4 = r4.maxMemory()
                int r5 = (int) r4
                r4 = 1731569148(0x6735a5fc, float:8.578102E23)
                r8 = r4 | r5
                int r8 = ~r8
                int r9 = ~r5
                r10 = -604340257(0xffffffffdbfa7fdf, float:-1.4101868E17)
                r10 = r10 | r9
                int r10 = ~r10
                r8 = r8 | r10
                int r8 = r8 * 920
                r10 = 2038856378(0x79867aba, float:8.728212E34)
                int r8 = r8 + r10
                r10 = 1730511992(0x67258478, float:7.816341E23)
                r10 = r10 | r9
                int r10 = ~r10
                r11 = -1731569149(0xffffffff98ca5a03, float:-5.2306665E-24)
                r10 = r10 | r11
                int r10 = r10 * 920
                int r10 = r10 + r8
                r4 = r4 | r9
                int r4 = ~r4
                r8 = -1057157(0xffffffffffefde7b, float:NaN)
                r8 = r8 | r5
                int r8 = ~r8
                r4 = r4 | r8
                r8 = -604340257(0xffffffffdbfa7fdf, float:-1.4101868E17)
                r5 = r5 | r8
                int r5 = ~r5
                r4 = r4 | r5
                int r4 = r4 * 920
                int r4 = r4 + r10
                r1 = r1 & r4
                int r4 = (int) r6
                int r5 = android.os.Process.myUid()
                int r6 = ~r5
                r7 = -886104662(0xffffffffcb2f1daa, float:-1.1476394E7)
                r7 = r7 | r6
                int r7 = ~r7
                r8 = 335577089(0x14008001, float:6.487593E-27)
                r7 = r7 | r8
                int r7 = r7 * -1188
                r9 = -1960679885(0xffffffff8b226633, float:-3.127695E-32)
                int r7 = r7 + r9
                r9 = 886104661(0x34d0e255, float:3.8907697E-7)
                r5 = r5 | r9
                int r5 = ~r5
                r5 = r5 | r8
                r8 = -551121749(0xffffffffdf268cab, float:-1.2001155E19)
                r8 = r8 | r6
                int r8 = ~r8
                r5 = r5 | r8
                int r5 = r5 * 594
                int r5 = r5 + r7
                r6 = r6 | r9
                int r6 = ~r6
                r7 = 594176(0x91100, float:8.32618E-40)
                r6 = r6 | r7
                r6 = r6 | r8
                int r6 = r6 * 594
                int r6 = r6 + r5
                r4 = r4 & r6
                r1 = r1 | r4
                r4 = 477111747(0x1c7025c3, float:7.9458145E-22)
                if (r1 != r4) goto L_0x13d9
            L_0x1241:
                r1 = 0
                r4 = 0
            L_0x1243:
                r5 = 28
                if (r1 >= r5) goto L_0x13cd
                r5 = r3[r1]
                int r6 = android.text.TextUtils.getTrimmedLength(r2)
                int r6 = 127 - r6
                r7 = 1
                java.lang.Object[] r8 = new java.lang.Object[r7]
                java.lang.String r9 = ""
                r10 = 0
                l(r10, r10, r6, r9, r8)
                r6 = 0
                r8 = r8[r6]
                java.lang.String r8 = (java.lang.String) r8
                java.lang.String r5 = java.lang.String.valueOf(r5)
                java.lang.String r5 = r8.concat(r5)
                java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x004b }
                r8[r6] = r5     // Catch:{ all -> 0x004b }
                r5 = 1072162292(0x3fe7e5f4, float:1.8117051)
                java.lang.Object r5 = com.facetec.sdk.jf.c((int) r5)     // Catch:{ all -> 0x004b }
                if (r5 != 0) goto L_0x12aa
                int r5 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x004b }
                r6 = 16
                int r5 = r5 >> r6
                r7 = 23
                int r9 = 23 - r5
                int r5 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x004b }
                int r5 = r5 >> r6
                int r5 = r5 + 24219
                char r10 = (char) r5     // Catch:{ all -> 0x004b }
                int r5 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x004b }
                int r5 = r5 >> r6
                int r11 = 2019 - r5
                r5 = 0
                byte r6 = (byte) r5     // Catch:{ all -> 0x004b }
                byte r7 = (byte) r6     // Catch:{ all -> 0x004b }
                byte[] r12 = $$a     // Catch:{ all -> 0x004b }
                int r12 = r12.length     // Catch:{ all -> 0x004b }
                byte r12 = (byte) r12     // Catch:{ all -> 0x004b }
                r13 = 1
                java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x004b }
                i(r6, r7, r12, r14)     // Catch:{ all -> 0x004b }
                r6 = r14[r5]     // Catch:{ all -> 0x004b }
                r14 = r6
                java.lang.String r14 = (java.lang.String) r14     // Catch:{ all -> 0x004b }
                java.lang.Class[] r15 = new java.lang.Class[r13]     // Catch:{ all -> 0x004b }
                r15[r5] = r34     // Catch:{ all -> 0x004b }
                r12 = -277044774(0xffffffffef7ca1da, float:-7.818589E28)
                r13 = 0
                java.lang.Object r5 = com.facetec.sdk.jf.c(r9, r10, r11, r12, r13, r14, r15)     // Catch:{ all -> 0x004b }
            L_0x12aa:
                java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch:{ all -> 0x004b }
                r6 = 0
                java.lang.Object r5 = r5.invoke(r6, r8)     // Catch:{ all -> 0x004b }
                java.lang.Long r5 = (java.lang.Long) r5     // Catch:{ all -> 0x004b }
                long r5 = r5.longValue()     // Catch:{ all -> 0x004b }
                r7 = 779741525(0x2e79e955, float:5.6823286E-11)
                long r7 = (long) r7
                long r9 = android.os.Process.getElapsedCpuTime()
                int r10 = (int) r9
                r9 = 303(0x12f, float:4.25E-43)
                long r11 = (long) r9
                long r11 = r11 * r7
                r9 = -301(0xfffffffffffffed3, float:NaN)
                long r13 = (long) r9
                long r13 = r13 * r5
                long r13 = r13 + r11
                r9 = -302(0xfffffffffffffed2, float:NaN)
                long r11 = (long) r9
                long r35 = r7 ^ r37
                long r9 = (long) r10
                long r40 = r9 ^ r37
                long r40 = r35 | r40
                long r40 = r40 | r5
                long r40 = r40 ^ r37
                long r42 = r7 | r5
                long r42 = r42 | r9
                long r42 = r42 ^ r37
                long r40 = r40 | r42
                long r11 = r11 * r40
                long r11 = r11 + r13
                r13 = -604(0xfffffffffffffda4, float:NaN)
                long r13 = (long) r13
                long r35 = r35 | r5
                long r35 = r35 | r9
                long r35 = r35 ^ r37
                long r13 = r13 * r35
                long r13 = r13 + r11
                r11 = 302(0x12e, float:4.23E-43)
                long r11 = (long) r11
                long r35 = r5 ^ r37
                long r7 = r35 | r7
                long r7 = r7 ^ r37
                long r5 = r5 | r9
                long r5 = r5 ^ r37
                long r5 = r5 | r7
                long r11 = r11 * r5
                long r11 = r11 + r13
                r5 = -1523794165(0xffffffffa52cbf0b, float:-1.498335E-16)
                long r5 = (long) r5
                long r11 = r11 + r5
                r5 = 32
                long r6 = r11 >> r5
                int r5 = (int) r6
                long r6 = android.os.Process.getElapsedCpuTime()
                int r7 = (int) r6
                int r6 = ~r7
                r8 = -997174647(0xffffffffc4905289, float:-1154.5792)
                r9 = r6 | r8
                int r9 = ~r9
                r10 = 711306326(0x2a65ac56, float:2.0399077E-13)
                r9 = r9 | r10
                r13 = 2146434558(0x7feffdfe, float:NaN)
                r14 = r13 | r7
                int r14 = ~r14
                r9 = r9 | r14
                int r9 = r9 * 717
                r14 = 1917335681(0x72483881, float:3.96578E30)
                int r9 = r9 + r14
                r6 = r6 | r13
                int r6 = ~r6
                r6 = r6 | r10
                r7 = r7 | r8
                int r7 = ~r7
                r6 = r6 | r7
                int r6 = r6 * 717
                int r6 = r6 + r9
                r5 = r5 & r6
                int r6 = (int) r11
                java.lang.Thread r7 = java.lang.Thread.currentThread()
                long r7 = r7.getId()
                int r8 = (int) r7
                int r7 = ~r8
                r9 = 296254770(0x11a87d32, float:2.6582884E-28)
                r10 = r9 | r7
                int r10 = ~r10
                r11 = -1140971640(0xffffffffbbfe2788, float:-0.0077561773)
                r12 = r11 | r8
                int r12 = ~r12
                r10 = r10 | r12
                int r10 = r10 * 959
                r12 = 228116121(0xd98c699, float:9.415534E-31)
                int r10 = r10 + r12
                r8 = r8 | r9
                int r8 = ~r8
                r7 = r7 | r11
                int r7 = ~r7
                r7 = r7 | r8
                int r7 = r7 * 959
                int r7 = r7 + r10
                r6 = r6 & r7
                r7 = r5 ^ r6
                r5 = r5 & r6
                r5 = r5 | r7
                if (r5 != 0) goto L_0x136f
                int r5 = f11563g
                int r5 = r5 + 45
                int r6 = r5 % 128
                f11564h = r6
                r6 = 2
                int r5 = r5 % r6
                if (r5 == 0) goto L_0x136c
                r5 = 1
                goto L_0x136d
            L_0x136c:
                r5 = 0
            L_0x136d:
                if (r5 == 0) goto L_0x1371
            L_0x136f:
                r5 = 1
                goto L_0x1372
            L_0x1371:
                r5 = 0
            L_0x1372:
                int r6 = com.facetec.sdk.gd.AnonymousClass7.b()
                int r7 = r5 * 765
                int r8 = r4 * -1527
                int r8 = -r8
                int r8 = -r8
                r9 = r7 | r8
                r10 = 1
                int r9 = r9 << r10
                r7 = r7 ^ r8
                int r9 = r9 - r7
                int r7 = ~r6
                r8 = r7 ^ r5
                r10 = r7 & r5
                r8 = r8 | r10
                int r8 = ~r8
                r10 = r4 ^ r8
                r8 = r8 & r4
                r8 = r8 | r10
                int r8 = r8 * 764
                int r8 = r8 + r9
                int r9 = ~r5
                r10 = r9 | r4
                int r10 = ~r10
                r11 = r7 ^ r4
                r7 = r7 & r4
                r7 = r7 | r11
                int r7 = ~r7
                r11 = r10 ^ r7
                r7 = r7 & r10
                r7 = r7 | r11
                int r7 = r7 * -1528
                int r7 = -r7
                int r7 = -r7
                r10 = r8 | r7
                r11 = 1
                int r10 = r10 << r11
                r7 = r7 ^ r8
                int r10 = r10 - r7
                r7 = r9 ^ r4
                r8 = r9 & r4
                r7 = r7 | r8
                int r7 = ~r7
                int r4 = ~r4
                r8 = r4 ^ r5
                r4 = r4 & r5
                r4 = r4 | r8
                int r4 = ~r4
                r8 = r7 ^ r4
                r4 = r4 & r7
                r4 = r4 | r8
                int r6 = ~r6
                r7 = r6 ^ r5
                r5 = r5 & r6
                r5 = r5 | r7
                int r5 = ~r5
                r6 = r4 ^ r5
                r4 = r4 & r5
                r4 = r4 | r6
                int r4 = r4 * 764
                int r4 = r4 + r10
                r5 = 1
                r6 = r1 | 1
                int r6 = r6 << r5
                r1 = r1 ^ r5
                int r1 = r6 - r1
                goto L_0x1243
            L_0x13cd:
                double r3 = (double) r4
                r5 = 4627786387095237427(0x4039333333333333, double:25.2)
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 < 0) goto L_0x13d9
                r1 = 1
                goto L_0x13da
            L_0x13d9:
                r1 = 0
            L_0x13da:
                if (r1 == 0) goto L_0x1444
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
                int r2 = java.lang.Thread.activeCount()
                r3 = -651975194(0xffffffffd923a5e6, float:-2.87892678E15)
                r2 = r2 | r3
                int r2 = ~r2
                r3 = -905810578(0xffffffffca026d6e, float:-2136923.5)
                r3 = r3 | r2
                int r3 = r3 * -220
                r4 = 696092413(0x297d86fd, float:5.629437E-14)
                int r3 = r3 + r4
                r4 = 33572872(0x2004808, float:9.424627E-38)
                r2 = r2 | r4
                r4 = 220(0xdc, float:3.08E-43)
                r5 = -948185806(0xffffffffc77bd532, float:-64469.195)
                int r2 = android.support.v4.media.session.h.k(r2, r4, r3, r5)
                r3 = 745564202(0x2c70682a, float:3.4163874E-12)
                r4 = r2 | r3
                r5 = 1
                int r4 = r4 << r5
                r2 = r2 ^ r3
                int r4 = r4 - r2
                r2 = 13
                int r2 = r4 << 13
                r2 = r2 ^ r4
                r3 = 17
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
            L_0x1444:
                int r1 = android.view.ViewConfiguration.getKeyRepeatDelay()
                r3 = 16
                int r1 = r1 >> r3
                int r1 = -r1
                int r3 = com.facetec.sdk.qc.e.a()
                int r4 = r1 * -716
                r5 = 182245(0x2c7e5, float:2.5538E-40)
                r6 = r4 ^ r5
                r4 = r4 & r5
                r5 = 1
                int r4 = r4 << r5
                int r6 = r6 + r4
                int r4 = ~r1
                r5 = r4 | 127(0x7f, float:1.78E-43)
                int r5 = r5 * -1434
                r7 = r6 & r5
                r5 = r5 | r6
                int r7 = r7 + r5
                int r5 = ~r3
                r6 = r5 ^ 127(0x7f, float:1.78E-43)
                r8 = r5 & 127(0x7f, float:1.78E-43)
                r6 = r6 | r8
                int r6 = ~r6
                r8 = r1 ^ 127(0x7f, float:1.78E-43)
                r9 = r1 & 127(0x7f, float:1.78E-43)
                r8 = r8 | r9
                int r9 = ~r8
                r11 = r6 ^ r9
                r6 = r6 & r9
                r6 = r6 | r11
                int r1 = ~r1
                r9 = -128(0xffffffffffffff80, float:NaN)
                r11 = r1 ^ -128(0xffffffffffffff80, float:NaN)
                r1 = r1 & r9
                r1 = r1 | r11
                r9 = r1 ^ r3
                r1 = r1 & r3
                r1 = r1 | r9
                int r1 = ~r1
                r9 = r6 ^ r1
                r1 = r1 & r6
                r1 = r1 | r9
                int r1 = r1 * 717
                int r1 = r1 + r7
                r6 = -128(0xffffffffffffff80, float:NaN)
                r7 = r4 ^ -128(0xffffffffffffff80, float:NaN)
                r4 = r4 & r6
                r4 = r4 | r7
                r6 = r4 ^ r5
                r4 = r4 & r5
                r4 = r4 | r6
                int r4 = ~r4
                int r5 = ~r8
                r4 = r4 | r5
                r5 = r3 ^ 127(0x7f, float:1.78E-43)
                r3 = r3 & 127(0x7f, float:1.78E-43)
                r3 = r3 | r5
                int r3 = ~r3
                r5 = r4 ^ r3
                r3 = r3 & r4
                r3 = r3 | r5
                int r3 = r3 * 717
                int r3 = -r3
                int r3 = -r3
                r4 = r1 ^ r3
                r1 = r1 & r3
                r3 = 1
                int r1 = r1 << r3
                int r4 = r4 + r1
                java.lang.Object[] r1 = new java.lang.Object[r3]
                java.lang.String r5 = ""
                r6 = 0
                l(r6, r6, r4, r5, r1)
                r4 = 0
                r1 = r1[r4]
                java.lang.String r1 = (java.lang.String) r1
                java.lang.Object[] r5 = new java.lang.Object[r3]     // Catch:{ all -> 0x004b }
                r5[r4] = r1     // Catch:{ all -> 0x004b }
                r1 = -310384837(0xffffffffed7fe73b, float:-4.9498886E27)
                java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x004b }
                if (r1 != 0) goto L_0x14ff
                int r1 = android.view.View.resolveSize(r4, r4)     // Catch:{ all -> 0x004b }
                r3 = 24
                int r40 = r1 + 24
                int r1 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x004b }
                byte r1 = (byte) r1     // Catch:{ all -> 0x004b }
                r3 = 1
                int r1 = r1 + r3
                char r1 = (char) r1     // Catch:{ all -> 0x004b }
                int r3 = android.view.KeyEvent.keyCodeFromString(r2)     // Catch:{ all -> 0x004b }
                int r3 = 593 - r3
                r4 = 0
                byte r6 = (byte) r4     // Catch:{ all -> 0x004b }
                byte r7 = (byte) r6     // Catch:{ all -> 0x004b }
                byte[] r8 = $$a     // Catch:{ all -> 0x004b }
                int r8 = r8.length     // Catch:{ all -> 0x004b }
                byte r8 = (byte) r8     // Catch:{ all -> 0x004b }
                r9 = 1
                java.lang.Object[] r11 = new java.lang.Object[r9]     // Catch:{ all -> 0x004b }
                i(r6, r7, r8, r11)     // Catch:{ all -> 0x004b }
                r6 = r11[r4]     // Catch:{ all -> 0x004b }
                r45 = r6
                java.lang.String r45 = (java.lang.String) r45     // Catch:{ all -> 0x004b }
                java.lang.Class[] r6 = new java.lang.Class[r9]     // Catch:{ all -> 0x004b }
                r6[r4] = r34     // Catch:{ all -> 0x004b }
                r43 = 1038394133(0x3de4a315, float:0.11163918)
                r44 = 0
                r41 = r1
                r42 = r3
                r46 = r6
                java.lang.Object r1 = com.facetec.sdk.jf.c(r40, r41, r42, r43, r44, r45, r46)     // Catch:{ all -> 0x004b }
            L_0x14ff:
                java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x004b }
                r3 = 0
                java.lang.Object r1 = r1.invoke(r3, r5)     // Catch:{ all -> 0x004b }
                java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x004b }
                long r3 = r1.longValue()     // Catch:{ all -> 0x004b }
                r1 = 59178072(0x386fc58, float:7.933747E-37)
                long r5 = (long) r1
                int r1 = android.os.Process.myPid()
                r7 = -964(0xfffffffffffffc3c, float:NaN)
                long r7 = (long) r7
                r9 = -963(0xfffffffffffffc3d, float:NaN)
                long r11 = (long) r9
                long r11 = r11 * r5
                long r11 = r11 + r7
                r9 = 965(0x3c5, float:1.352E-42)
                long r13 = (long) r9
                long r13 = r13 * r3
                long r13 = r13 + r11
                long r11 = r5 ^ r37
                long r3 = r3 ^ r37
                r35 = r11
                long r10 = (long) r1
                long r40 = r3 | r10
                long r40 = r40 ^ r37
                long r35 = r35 | r40
                long r35 = r35 * r7
                long r35 = r35 + r13
                long r9 = r10 ^ r37
                long r9 = r9 | r3
                long r9 = r9 ^ r37
                long r3 = r3 | r5
                long r3 = r3 ^ r37
                long r3 = r3 | r9
                long r7 = r7 * r3
                long r7 = r7 + r35
                r1 = 107750788(0x66c2584, float:4.441423E-35)
                long r3 = (long) r1
                long r7 = r7 + r3
                r1 = 32
                long r3 = r7 >> r1
                int r1 = (int) r3
                java.lang.Runtime r3 = java.lang.Runtime.getRuntime()
                long r3 = r3.maxMemory()
                int r4 = (int) r3
                r3 = -163742273(0xfffffffff63d7dbf, float:-9.608345E32)
                r3 = r3 | r4
                int r3 = ~r3
                int r5 = ~r4
                r6 = -33558787(0xfffffffffdffeefd, float:-4.2524255E37)
                r6 = r6 | r5
                int r6 = ~r6
                r3 = r3 | r6
                int r3 = r3 * 497
                r6 = -124197664(0xfffffffff898e4e0, float:-2.4808477E34)
                int r3 = r3 + r6
                r6 = -1239925353(0xffffffffb6183d97, float:-2.2685615E-6)
                r5 = r5 | r6
                int r5 = ~r5
                r6 = 1076183080(0x40254028, float:2.5820408)
                r5 = r5 | r6
                r6 = -33558787(0xfffffffffdffeefd, float:-4.2524255E37)
                r4 = r4 | r6
                int r4 = ~r4
                r4 = r4 | r5
                int r4 = r4 * 497
                int r4 = r4 + r3
                r1 = r1 & r4
                int r3 = (int) r7
                int r4 = android.os.Process.myUid()
                int r5 = ~r4
                r6 = 1110109774(0x422aee4e, float:42.73272)
                r6 = r6 | r5
                int r6 = ~r6
                r7 = 290783505(0x11550111, float:1.6803066E-28)
                r6 = r6 | r7
                r8 = -327116636(0xffffffffec8098a4, float:-1.2437066E27)
                r5 = r5 | r8
                int r5 = ~r5
                r5 = r5 | r6
                int r5 = r5 * 464
                r6 = 1094337221(0x413a42c5, float:11.641301)
                int r5 = r5 + r6
                r6 = 1400893279(0x537fef5f, float:1.09923264E12)
                r6 = r6 | r4
                int r6 = r6 * -464
                int r6 = r6 + r5
                r4 = r4 | r8
                int r4 = ~r4
                r4 = r4 | r7
                int r4 = r4 * 464
                int r4 = r4 + r6
                r3 = r3 & r4
                r4 = r1 ^ r3
                r1 = r1 & r3
                r1 = r1 | r4
                long r3 = (long) r1
                r1 = 0
                int r5 = android.view.View.MeasureSpec.getMode(r1)
                r6 = r5 | 127(0x7f, float:1.78E-43)
                r7 = 1
                int r6 = r6 << r7
                r5 = r5 ^ 127(0x7f, float:1.78E-43)
                int r6 = r6 - r5
                java.lang.Object[] r5 = new java.lang.Object[r7]
                java.lang.String r8 = ""
                r9 = 0
                l(r9, r9, r6, r8, r5)
                r5 = r5[r1]
                java.lang.String r5 = (java.lang.String) r5
                java.lang.Object[] r6 = new java.lang.Object[r7]     // Catch:{ all -> 0x004b }
                r6[r1] = r5     // Catch:{ all -> 0x004b }
                r5 = -310384837(0xffffffffed7fe73b, float:-4.9498886E27)
                java.lang.Object r5 = com.facetec.sdk.jf.c((int) r5)     // Catch:{ all -> 0x004b }
                if (r5 != 0) goto L_0x1601
                int r5 = android.text.TextUtils.indexOf(r2, r2, r1)     // Catch:{ all -> 0x004b }
                r1 = 24
                int r7 = 24 - r5
                int r1 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x004b }
                r5 = 16
                int r1 = r1 >> r5
                char r8 = (char) r1     // Catch:{ all -> 0x004b }
                int r1 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x004b }
                int r1 = r1 >> r5
                int r9 = r1 + 593
                r1 = 0
                byte r5 = (byte) r1     // Catch:{ all -> 0x004b }
                byte r10 = (byte) r5     // Catch:{ all -> 0x004b }
                byte[] r11 = $$a     // Catch:{ all -> 0x004b }
                int r11 = r11.length     // Catch:{ all -> 0x004b }
                byte r11 = (byte) r11     // Catch:{ all -> 0x004b }
                r12 = 1
                java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ all -> 0x004b }
                i(r5, r10, r11, r13)     // Catch:{ all -> 0x004b }
                r5 = r13[r1]     // Catch:{ all -> 0x004b }
                java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x004b }
                java.lang.Class[] r13 = new java.lang.Class[r12]     // Catch:{ all -> 0x004b }
                r13[r1] = r34     // Catch:{ all -> 0x004b }
                r10 = 1038394133(0x3de4a315, float:0.11163918)
                r11 = 0
                r12 = r5
                java.lang.Object r5 = com.facetec.sdk.jf.c(r7, r8, r9, r10, r11, r12, r13)     // Catch:{ all -> 0x004b }
            L_0x1601:
                java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch:{ all -> 0x004b }
                r1 = 0
                java.lang.Object r5 = r5.invoke(r1, r6)     // Catch:{ all -> 0x004b }
                java.lang.Long r5 = (java.lang.Long) r5     // Catch:{ all -> 0x004b }
                long r5 = r5.longValue()     // Catch:{ all -> 0x004b }
                r1 = -179273747(0xfffffffff5507fed, float:-2.6430478E32)
                long r7 = (long) r1
                long r9 = android.os.SystemClock.uptimeMillis()
                int r1 = (int) r9
                r9 = 71
                long r9 = (long) r9
                long r9 = r9 * r7
                r11 = -69
                long r11 = (long) r11
                long r11 = r11 * r5
                long r11 = r11 + r9
                r9 = -140(0xffffffffffffff74, float:NaN)
                long r9 = (long) r9
                long r13 = r7 ^ r37
                long r13 = r13 | r5
                long r13 = r13 ^ r37
                r35 = r2
                long r1 = (long) r1
                long r40 = r5 | r1
                long r40 = r40 ^ r37
                long r40 = r13 | r40
                long r9 = r9 * r40
                long r9 = r9 + r11
                r11 = 70
                long r11 = (long) r11
                long r40 = r7 | r5
                long r40 = r40 | r1
                long r40 = r40 ^ r37
                long r40 = r40 * r11
                long r40 = r40 + r9
                long r5 = r5 ^ r37
                long r5 = r5 | r7
                long r5 = r5 ^ r37
                long r5 = r5 | r13
                long r1 = r1 | r7
                long r1 = r1 ^ r37
                long r1 = r1 | r5
                long r11 = r11 * r1
                long r11 = r11 + r40
                r1 = 346202607(0x14a2a1ef, float:1.6421691E-26)
                long r1 = (long) r1
                long r11 = r11 + r1
                r1 = 32
                long r5 = r11 >> r1
                int r1 = (int) r5
                java.lang.Runtime r2 = java.lang.Runtime.getRuntime()
                long r5 = r2.freeMemory()
                int r2 = (int) r5
                r5 = -1535492603(0xffffffffa47a3e05, float:-5.426264E-17)
                r6 = r5 | r2
                int r6 = ~r6
                r7 = 25247818(0x181404a, float:4.7479366E-38)
                r6 = r6 | r7
                r7 = -98266192(0xfffffffffa2493b0, float:-2.1363304E35)
                r7 = r7 | r2
                int r7 = ~r7
                r6 = r6 | r7
                int r6 = r6 * -754
                r7 = 635743134(0x25e4ab9e, float:3.9667988E-16)
                int r6 = r6 + r7
                r7 = -25247819(0xfffffffffe7ebfb5, float:-8.465483E37)
                r7 = r7 | r2
                int r7 = ~r7
                int r2 = ~r2
                r8 = -73018374(0xfffffffffba5d3fa, float:-1.7220568E36)
                r8 = r8 | r2
                int r8 = ~r8
                r7 = r7 | r8
                int r7 = r7 * -754
                int r7 = r7 + r6
                r2 = r2 | r5
                int r2 = r2 * 754
                int r2 = r2 + r7
                r1 = r1 & r2
                int r2 = (int) r11
                java.lang.Thread r5 = java.lang.Thread.currentThread()
                long r5 = r5.getId()
                int r6 = (int) r5
                r5 = -165988640(0xfffffffff61b36e0, float:-7.870303E32)
                r5 = r5 | r6
                int r5 = ~r5
                r6 = 1109476757(0x42214595, float:40.31795)
                r6 = r6 | r5
                int r6 = r6 * -658
                r7 = 1358117717(0x50f33b55, float:3.2646015E10)
                int r6 = r6 + r7
                r7 = 2113813(0x204115, float:2.962083E-39)
                r5 = r5 | r7
                int r5 = r5 * 658
                int r5 = r5 + r6
                r2 = r2 & r5
                r5 = r1 ^ r2
                r1 = r1 & r2
                r1 = r1 | r5
                long r1 = (long) r1
                r5 = 0
                int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r7 <= 0) goto L_0x16e3
                int r7 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
                if (r7 <= 0) goto L_0x16e3
                r5 = 3
                long r1 = r1 - r5
                int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r5 >= 0) goto L_0x16c8
                r1 = 0
            L_0x16c6:
                r2 = 1
                goto L_0x16ca
            L_0x16c8:
                r1 = 1
                goto L_0x16c6
            L_0x16ca:
                if (r1 == r2) goto L_0x16e3
                int r1 = f11563g
                int r1 = r1 + 87
                int r2 = r1 % 128
                f11564h = r2
                r2 = 2
                int r1 = r1 % r2
                if (r1 == 0) goto L_0x16db
                r1 = 82
                goto L_0x16dd
            L_0x16db:
                r1 = 61
            L_0x16dd:
                r2 = 82
                if (r1 == r2) goto L_0x16e3
                r1 = 1
                goto L_0x16e4
            L_0x16e3:
                r1 = 0
            L_0x16e4:
                if (r1 == 0) goto L_0x17ac
                int r1 = f11563g
                r2 = r1 | 73
                r3 = 1
                int r2 = r2 << r3
                r1 = r1 ^ 73
                int r2 = r2 - r1
                int r2 = r2 % 128
                f11564h = r2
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
                java.lang.Runtime r2 = java.lang.Runtime.getRuntime()
                long r2 = r2.maxMemory()
                int r3 = (int) r2
                int r2 = ~r3
                r4 = -235091027(0xfffffffff1fccbad, float:-2.5035664E30)
                r5 = r4 | r2
                int r5 = ~r5
                r6 = -18744358(0xfffffffffee1fbda, float:-1.5019199E38)
                r7 = r6 | r3
                int r7 = ~r7
                r5 = r5 | r7
                int r5 = r5 * 217
                r7 = 1530987030(0x5b410216, float:5.4326964E16)
                int r5 = r5 + r7
                r3 = r3 | r4
                int r3 = ~r3
                r4 = 132096(0x20400, float:1.85106E-40)
                r3 = r3 | r4
                int r3 = r3 * 217
                int r3 = r3 + r5
                r2 = r2 | r6
                int r2 = ~r2
                r4 = 235091026(0xe033452, float:1.6172188E-30)
                r2 = r2 | r4
                int r2 = r2 * 217
                int r2 = r2 + r3
                int r3 = com.facetec.sdk.gd.AnonymousClass7.b()
                int r4 = r2 * -103
                int r4 = ~r4
                int r4 = -1649 - r4
                int r5 = ~r2
                r6 = -17
                r7 = r6 ^ r5
                r5 = r5 & r6
                r5 = r5 | r7
                int r5 = ~r5
                int r6 = ~r2
                r6 = r6 | r3
                int r6 = ~r6
                r7 = r5 ^ r6
                r5 = r5 & r6
                r5 = r5 | r7
                int r5 = r5 * 104
                int r5 = -r5
                int r5 = -r5
                r6 = r4 & r5
                r4 = r4 | r5
                int r6 = r6 + r4
                int r4 = ~r3
                r5 = 16
                r7 = r4 ^ 16
                r4 = r4 & r5
                r4 = r4 | r7
                r5 = r4 ^ r2
                r2 = r2 & r4
                r2 = r2 | r5
                int r2 = ~r2
                int r2 = r2 * -104
                int r2 = -r2
                int r2 = -r2
                r4 = r6 ^ r2
                r2 = r2 & r6
                r5 = 1
                int r2 = r2 << r5
                int r4 = r4 + r2
                r2 = 16
                r6 = r3 ^ 16
                r2 = r2 & r3
                r2 = r2 | r6
                int r2 = r2 * 104
                r3 = r4 ^ r2
                r2 = r2 & r4
                int r2 = r2 << r5
                int r3 = r3 + r2
                int r2 = ~r3
                r3 = 745564201(0x2c706829, float:3.4163872E-12)
                int r3 = r3 - r2
                r2 = 13
                int r2 = r3 << 13
                int r4 = ~r2
                r4 = r4 & r3
                int r3 = ~r3
                r2 = r2 & r3
                r2 = r2 | r4
                r3 = 17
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
            L_0x17ac:
                r3 = 1
                r4 = 0
                int r1 = android.graphics.Color.red(r4)
                int r1 = -r1
                r2 = r1 | 127(0x7f, float:1.78E-43)
                int r2 = r2 << r3
                r1 = r1 ^ 127(0x7f, float:1.78E-43)
                int r2 = r2 - r1
                java.lang.Object[] r1 = new java.lang.Object[r3]
                java.lang.String r5 = ""
                r6 = 0
                l(r6, r6, r2, r5, r1)
                r1 = r1[r4]
                java.lang.String r1 = (java.lang.String) r1
                java.lang.Object[] r2 = new java.lang.Object[r3]     // Catch:{ all -> 0x004b }
                r2[r4] = r1     // Catch:{ all -> 0x004b }
                r1 = -310384837(0xffffffffed7fe73b, float:-4.9498886E27)
                java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x004b }
                if (r1 != 0) goto L_0x180f
                int r1 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x004b }
                r3 = 16
                int r1 = r1 >> r3
                r4 = 24
                int r40 = r1 + 24
                int r1 = android.view.KeyEvent.keyCodeFromString(r35)     // Catch:{ all -> 0x004b }
                char r1 = (char) r1     // Catch:{ all -> 0x004b }
                int r4 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x004b }
                int r4 = r4 >> r3
                int r3 = r4 + 593
                r4 = 0
                byte r5 = (byte) r4     // Catch:{ all -> 0x004b }
                byte r6 = (byte) r5     // Catch:{ all -> 0x004b }
                byte[] r7 = $$a     // Catch:{ all -> 0x004b }
                int r7 = r7.length     // Catch:{ all -> 0x004b }
                byte r7 = (byte) r7     // Catch:{ all -> 0x004b }
                r8 = 1
                java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x004b }
                i(r5, r6, r7, r9)     // Catch:{ all -> 0x004b }
                r5 = r9[r4]     // Catch:{ all -> 0x004b }
                r45 = r5
                java.lang.String r45 = (java.lang.String) r45     // Catch:{ all -> 0x004b }
                java.lang.Class[] r5 = new java.lang.Class[r8]     // Catch:{ all -> 0x004b }
                r5[r4] = r34     // Catch:{ all -> 0x004b }
                r43 = 1038394133(0x3de4a315, float:0.11163918)
                r44 = 0
                r41 = r1
                r42 = r3
                r46 = r5
                java.lang.Object r1 = com.facetec.sdk.jf.c(r40, r41, r42, r43, r44, r45, r46)     // Catch:{ all -> 0x004b }
            L_0x180f:
                java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x004b }
                r3 = 0
                java.lang.Object r1 = r1.invoke(r3, r2)     // Catch:{ all -> 0x004b }
                java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x004b }
                long r1 = r1.longValue()     // Catch:{ all -> 0x004b }
                r3 = -131767640(0xfffffffff82562a8, float:-1.3417656E34)
                long r3 = (long) r3
                java.lang.Runtime r5 = java.lang.Runtime.getRuntime()
                long r5 = r5.freeMemory()
                int r6 = (int) r5
                r5 = 491(0x1eb, float:6.88E-43)
                long r7 = (long) r5
                long r7 = r7 * r3
                r5 = -489(0xfffffffffffffe17, float:NaN)
                long r11 = (long) r5
                long r11 = r11 * r1
                long r11 = r11 + r7
                r5 = -490(0xfffffffffffffe16, float:NaN)
                long r7 = (long) r5
                long r13 = r3 ^ r37
                long r1 = r1 ^ r37
                long r40 = r13 | r1
                long r5 = (long) r6
                long r42 = r5 ^ r37
                long r40 = r40 | r42
                long r7 = r7 * r40
                long r7 = r7 + r11
                r9 = 490(0x1ea, float:6.87E-43)
                long r11 = (long) r9
                long r3 = r3 | r1
                long r3 = r3 ^ r37
                long r1 = r1 | r5
                long r1 = r1 ^ r37
                long r1 = r1 | r3
                long r1 = r1 * r11
                long r1 = r1 + r7
                long r11 = r11 * r13
                long r11 = r11 + r1
                r1 = 298696500(0x11cdbf34, float:3.2461135E-28)
                long r1 = (long) r1
                long r11 = r11 + r1
                r1 = 32
                long r2 = r11 >> r1
                int r1 = (int) r2
                java.lang.Thread r2 = java.lang.Thread.currentThread()
                long r2 = r2.getId()
                int r3 = (int) r2
                r2 = -522737694(0xffffffffe0d7a7e2, float:-1.243171E20)
                r2 = r2 | r3
                int r2 = ~r2
                r3 = -1959964105(0xffffffff8b2d5237, float:-3.338044E-32)
                r3 = r3 | r2
                int r3 = r3 * -220
                r4 = -1077031722(0xffffffffbfcdccd6, float:-1.6078136)
                int r3 = r3 + r4
                r4 = 187191317(0xb285015, float:3.241587E-32)
                r2 = r2 | r4
                r4 = 220(0xdc, float:3.08E-43)
                r5 = -1708499444(0xffffffff9a2a5e0c, float:-3.5231146E-23)
                int r2 = android.support.v4.media.session.h.k(r2, r4, r3, r5)
                r1 = r1 & r2
                int r2 = (int) r11
                java.lang.Runtime r3 = java.lang.Runtime.getRuntime()
                long r3 = r3.freeMemory()
                int r4 = (int) r3
                int r3 = ~r4
                r5 = -361463752(0xffffffffea748038, float:-7.389585E25)
                r6 = r5 | r3
                int r6 = ~r6
                r7 = -1798690162(0xffffffff94ca2a8e, float:-2.0413572E-26)
                r6 = r6 | r7
                int r6 = r6 * -602
                r8 = -490538692(0xffffffffe2c2f93c, float:-1.7983138E21)
                int r6 = r6 + r8
                r4 = r4 | r5
                int r4 = ~r4
                r5 = 344599174(0x148a2a86, float:1.3951212E-26)
                r4 = r4 | r5
                r5 = -1781825585(0xffffffff95cb7fcf, float:-8.2192693E-26)
                r5 = r5 | r3
                int r5 = ~r5
                r4 = r4 | r5
                int r4 = r4 * -301
                int r4 = r4 + r6
                r3 = r3 | r7
                int r3 = ~r3
                int r3 = r3 * 301
                int r3 = r3 + r4
                r2 = r2 & r3
                r1 = r1 | r2
                long r1 = (long) r1
                r3 = 180(0xb4, float:2.52E-43)
                r4 = 4
                r5 = 0
                int[] r3 = new int[]{r3, r4, r5, r4}
                r4 = 1
                java.lang.Object[] r6 = new java.lang.Object[r4]
                java.lang.String r7 = "\u0000\u0001\u0001\u0001"
                k(r4, r7, r3, r6)
                r3 = r6[r5]
                java.lang.String r3 = (java.lang.String) r3
                java.lang.Object[] r6 = new java.lang.Object[r4]     // Catch:{ all -> 0x004b }
                r6[r5] = r3     // Catch:{ all -> 0x004b }
                r3 = -310384837(0xffffffffed7fe73b, float:-4.9498886E27)
                java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x004b }
                if (r3 != 0) goto L_0x1919
                float r3 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x004b }
                r4 = 0
                int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
                int r40 = 25 - r3
                r3 = 0
                int r5 = android.widget.ExpandableListView.getPackedPositionChild(r3)     // Catch:{ all -> 0x004b }
                r7 = -1
                int r5 = -1 - r5
                char r5 = (char) r5     // Catch:{ all -> 0x004b }
                long r7 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x004b }
                int r9 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
                int r3 = r9 + 592
                r4 = 0
                byte r7 = (byte) r4     // Catch:{ all -> 0x004b }
                byte r8 = (byte) r7     // Catch:{ all -> 0x004b }
                byte[] r9 = $$a     // Catch:{ all -> 0x004b }
                int r9 = r9.length     // Catch:{ all -> 0x004b }
                byte r9 = (byte) r9     // Catch:{ all -> 0x004b }
                r11 = 1
                java.lang.Object[] r12 = new java.lang.Object[r11]     // Catch:{ all -> 0x004b }
                i(r7, r8, r9, r12)     // Catch:{ all -> 0x004b }
                r7 = r12[r4]     // Catch:{ all -> 0x004b }
                r45 = r7
                java.lang.String r45 = (java.lang.String) r45     // Catch:{ all -> 0x004b }
                java.lang.Class[] r7 = new java.lang.Class[r11]     // Catch:{ all -> 0x004b }
                r7[r4] = r34     // Catch:{ all -> 0x004b }
                r43 = 1038394133(0x3de4a315, float:0.11163918)
                r44 = 0
                r41 = r5
                r42 = r3
                r46 = r7
                java.lang.Object r3 = com.facetec.sdk.jf.c(r40, r41, r42, r43, r44, r45, r46)     // Catch:{ all -> 0x004b }
            L_0x1919:
                java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x004b }
                r4 = 0
                java.lang.Object r3 = r3.invoke(r4, r6)     // Catch:{ all -> 0x004b }
                java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x004b }
                long r3 = r3.longValue()     // Catch:{ all -> 0x004b }
                r5 = -730129(0xfffffffffff4dbef, float:NaN)
                long r5 = (long) r5
                long r7 = android.os.Process.getElapsedCpuTime()
                int r8 = (int) r7
                r7 = 302(0x12e, float:4.23E-43)
                long r11 = (long) r7
                long r13 = r11 * r5
                r7 = 603(0x25b, float:8.45E-43)
                r40 = r11
                long r10 = (long) r7
                long r10 = r10 * r3
                long r10 = r10 + r13
                r7 = -602(0xfffffffffffffda6, float:NaN)
                long r12 = (long) r7
                long r42 = r5 ^ r37
                long r7 = (long) r8
                long r44 = r7 ^ r37
                long r46 = r42 | r44
                long r46 = r46 ^ r37
                long r46 = r3 | r46
                long r12 = r12 * r46
                long r12 = r12 + r10
                r9 = -301(0xfffffffffffffed3, float:NaN)
                long r9 = (long) r9
                long r46 = r3 ^ r37
                long r46 = r42 | r46
                long r46 = r46 ^ r37
                long r7 = r42 | r7
                long r7 = r7 ^ r37
                long r7 = r46 | r7
                long r5 = r44 | r5
                long r5 = r5 | r3
                long r5 = r5 ^ r37
                long r5 = r5 | r7
                long r5 = r5 * r9
                long r5 = r5 + r12
                r7 = 301(0x12d, float:4.22E-43)
                long r7 = (long) r7
                long r3 = r44 | r3
                long r3 = r3 ^ r37
                long r3 = r3 * r7
                long r3 = r3 + r5
                r5 = 167658989(0x9fe45ed, float:6.1214034E-33)
                long r5 = (long) r5
                long r3 = r3 + r5
                r5 = 32
                long r11 = r3 >> r5
                int r5 = (int) r11
                int r6 = java.lang.Thread.activeCount()
                int r6 = ~r6
                r11 = -1942283880(0xffffffff8c3b1998, float:-1.4413658E-31)
                r6 = r6 | r11
                int r11 = r6 * 495
                r12 = 173461673(0xa56d0a9, float:1.034297E-32)
                int r11 = r11 + r12
                r12 = -2010441712(0xffffffff882b1810, float:-5.1486726E-34)
                int r6 = ~r6
                r6 = r6 | r12
                int r6 = r6 * 495
                int r6 = r6 + r11
                r5 = r5 & r6
                int r4 = (int) r3
                java.lang.Runtime r3 = java.lang.Runtime.getRuntime()
                long r11 = r3.totalMemory()
                int r3 = (int) r11
                int r6 = ~r3
                r11 = 819437972(0x30d7a194, float:1.5689232E-9)
                r11 = r11 | r6
                int r11 = ~r11
                r12 = 67113985(0x4001401, float:1.5055513E-36)
                r11 = r11 | r12
                r12 = -617788438(0xffffffffdb2d4bea, float:-4.8778639E16)
                r6 = r6 | r12
                int r6 = ~r6
                r6 = r6 | r11
                int r6 = r6 * -397
                r11 = -762161451(0xffffffffd29256d5, float:-3.14261012E11)
                int r6 = r6 + r11
                r11 = 335877505(0x14051581, float:6.719025E-27)
                r3 = r3 | r11
                int r3 = r3 * 397
                int r3 = r3 + r6
                r3 = r3 & r4
                r4 = r5 ^ r3
                r3 = r3 & r5
                r3 = r3 | r4
                long r3 = (long) r3
                r5 = 0
                int r11 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
                if (r11 <= 0) goto L_0x19e0
                int r11 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r11 <= 0) goto L_0x19e0
                r5 = 100
                long r3 = r3 + r5
                int r5 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                if (r5 >= 0) goto L_0x19d2
                r1 = 0
            L_0x19d0:
                r2 = 1
                goto L_0x19d4
            L_0x19d2:
                r1 = 1
                goto L_0x19d0
            L_0x19d4:
                if (r1 == r2) goto L_0x19e0
                int r1 = f11563g
                int r1 = r1 + 83
                int r1 = r1 % 128
                f11564h = r1
                r1 = 1
                goto L_0x19e1
            L_0x19e0:
                r1 = 0
            L_0x19e1:
                if (r1 == 0) goto L_0x1a9f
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
                r4 = 248(0xf8, float:3.48E-43)
                r3[r2] = r4
                r3 = 0
                r1[r2] = r3
                java.lang.Runtime r2 = java.lang.Runtime.getRuntime()
                long r2 = r2.freeMemory()
                int r3 = (int) r2
                int r2 = ~r3
                r4 = -51381349(0xfffffffffceffb9b, float:-9.968497E36)
                r2 = r2 | r4
                int r2 = ~r2
                int r2 = r2 * 433
                r4 = 1011344230(0x3c47e366, float:0.012200212)
                int r2 = r2 + r4
                r4 = -202185612(0xfffffffff3f2e474, float:-3.8487836E31)
                r4 = r4 | r3
                int r4 = ~r4
                r5 = -51649773(0xfffffffffcebe313, float:-9.798363E36)
                r4 = r4 | r5
                int r4 = r4 * -433
                int r4 = r4 + r2
                r2 = r5 | r3
                int r2 = ~r2
                r3 = -253566960(0xfffffffff0e2e010, float:-5.617159E29)
                r2 = r2 | r3
                int r2 = r2 * 433
                int r2 = r2 + r4
                int r3 = com.facetec.sdk.aq.c.c()
                int r4 = r2 * -67
                int r4 = r4 + 1104
                int r5 = ~r2
                r6 = -17
                r7 = r6 | r5
                int r6 = ~r3
                r8 = r7 ^ r6
                r7 = r7 & r6
                r7 = r7 | r8
                int r7 = ~r7
                r8 = 16
                r9 = r2 ^ 16
                r8 = r8 & r2
                r8 = r8 | r9
                int r8 = ~r8
                r9 = r7 ^ r8
                r7 = r7 & r8
                r7 = r7 | r9
                r3 = r3 | r2
                int r3 = ~r3
                r8 = r7 ^ r3
                r3 = r3 & r7
                r3 = r3 | r8
                int r3 = r3 * -68
                int r3 = r3 + r4
                r4 = -17
                r7 = r4 ^ r6
                r8 = r4 & r6
                r4 = r7 | r8
                r7 = r4 ^ r2
                r2 = r2 & r4
                r2 = r2 | r7
                int r2 = ~r2
                int r2 = r2 * -68
                int r2 = r2 + r3
                r3 = r5 ^ r6
                r4 = r5 & r6
                r3 = r3 | r4
                int r3 = ~r3
                r4 = -17
                r5 = r4 ^ r3
                r3 = r3 & r4
                r3 = r3 | r5
                int r3 = r3 * 68
                r4 = r2 & r3
                r2 = r2 | r3
                int r4 = r4 + r2
                r2 = 745564202(0x2c70682a, float:3.4163874E-12)
                r3 = r4 ^ r2
                r2 = r2 & r4
                r4 = 1
                int r2 = r2 << r4
                int r3 = r3 + r2
                r2 = 13
                int r2 = r3 << 13
                int r4 = ~r2
                r4 = r4 & r3
                int r3 = ~r3
                r2 = r2 & r3
                r2 = r2 | r4
                r3 = 17
                int r3 = r2 >>> 17
                r4 = r2 & r3
                int r4 = ~r4
                r2 = r2 | r3
                r2 = r2 & r4
                r3 = 5
                int r3 = r2 << 5
                r2 = r2 ^ r3
                r3 = 1
                r3 = r1[r3]
                int[] r3 = (int[]) r3
                r4 = 0
                r3[r4] = r2
                return r1
            L_0x1a9f:
                r1 = r9
                r3 = 1
                int r4 = android.view.KeyEvent.getModifierMetaStateMask()
                byte r4 = (byte) r4
                int r4 = -r4
                r5 = r4 ^ 126(0x7e, float:1.77E-43)
                r4 = r4 & 126(0x7e, float:1.77E-43)
                int r4 = r4 << r3
                int r5 = r5 + r4
                java.lang.Object[] r4 = new java.lang.Object[r3]
                java.lang.String r6 = ""
                r9 = 0
                l(r9, r9, r5, r6, r4)
                r5 = 0
                r4 = r4[r5]
                r42 = r4
                java.lang.String r42 = (java.lang.String) r42
                r4 = 9
                r6 = 184(0xb8, float:2.58E-43)
                r9 = 11
                int[] r4 = new int[]{r6, r9, r5, r4}
                java.lang.Object[] r6 = new java.lang.Object[r3]
                java.lang.String r9 = "\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001"
                k(r3, r9, r4, r6)
                r4 = r6[r5]
                r43 = r4
                java.lang.String r43 = (java.lang.String) r43
                int r4 = android.view.ViewConfiguration.getJumpTapTimeout()
                r6 = 16
                int r4 = r4 >> r6
                int r4 = 127 - r4
                java.lang.Object[] r6 = new java.lang.Object[r3]
                java.lang.String r9 = ""
                r11 = 0
                l(r11, r11, r4, r9, r6)
                r4 = r6[r5]
                r44 = r4
                java.lang.String r44 = (java.lang.String) r44
                r4 = 12
                r6 = 26
                r9 = 195(0xc3, float:2.73E-43)
                int[] r4 = new int[]{r9, r4, r6, r5}
                java.lang.Object[] r6 = new java.lang.Object[r3]
                java.lang.String r9 = "\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001"
                k(r5, r9, r4, r6)
                r4 = r6[r5]
                r45 = r4
                java.lang.String r45 = (java.lang.String) r45
                int r4 = android.view.Gravity.getAbsoluteGravity(r5, r5)
                int r4 = ~r4
                int r4 = 126 - r4
                java.lang.Object[] r6 = new java.lang.Object[r3]
                java.lang.String r9 = ""
                r11 = 0
                l(r11, r11, r4, r9, r6)
                r4 = r6[r5]
                r46 = r4
                java.lang.String r46 = (java.lang.String) r46
                r4 = 207(0xcf, float:2.9E-43)
                r6 = 25
                r9 = 5
                r10 = 3
                int[] r4 = new int[]{r4, r9, r6, r10}
                java.lang.Object[] r6 = new java.lang.Object[r3]
                java.lang.String r9 = "\u0001\u0001\u0001\u0001\u0000"
                k(r5, r9, r4, r6)
                r4 = r6[r5]
                r47 = r4
                java.lang.String r47 = (java.lang.String) r47
                r11 = 0
                int r4 = android.widget.ExpandableListView.getPackedPositionType(r11)
                int r4 = 127 - r4
                java.lang.Object[] r6 = new java.lang.Object[r3]
                java.lang.String r3 = ""
                r9 = 0
                l(r9, r9, r4, r3, r6)
                r3 = r6[r5]
                r48 = r3
                java.lang.String r48 = (java.lang.String) r48
                java.lang.String[] r3 = new java.lang.String[]{r42, r43, r44, r45, r46, r47, r48}
                r4 = 0
            L_0x1b48:
                r5 = 7
                if (r4 >= r5) goto L_0x1c67
                r5 = r3[r4]
                r6 = 1
                java.lang.Object[] r9 = new java.lang.Object[r6]     // Catch:{ all -> 0x004b }
                r6 = 0
                r9[r6] = r5     // Catch:{ all -> 0x004b }
                r5 = -1797641616(0xffffffff94da2a70, float:-2.2029113E-26)
                java.lang.Object r5 = com.facetec.sdk.jf.c((int) r5)     // Catch:{ all -> 0x004b }
                if (r5 != 0) goto L_0x1b9d
                int r5 = android.os.Process.myPid()     // Catch:{ all -> 0x004b }
                r6 = 22
                int r5 = r5 >> r6
                r6 = 24
                int r42 = 24 - r5
                int r5 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x004b }
                r6 = 16
                int r5 = r5 >> r6
                r11 = 65173(0xfe95, float:9.1327E-41)
                int r5 = r5 + r11
                char r5 = (char) r5     // Catch:{ all -> 0x004b }
                int r11 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x004b }
                int r11 = r11 >> r6
                int r6 = 713 - r11
                r11 = 0
                byte r12 = (byte) r11     // Catch:{ all -> 0x004b }
                byte r13 = (byte) r12     // Catch:{ all -> 0x004b }
                byte r14 = (byte) r13     // Catch:{ all -> 0x004b }
                r10 = 1
                java.lang.Object[] r15 = new java.lang.Object[r10]     // Catch:{ all -> 0x004b }
                i(r12, r13, r14, r15)     // Catch:{ all -> 0x004b }
                r12 = r15[r11]     // Catch:{ all -> 0x004b }
                r47 = r12
                java.lang.String r47 = (java.lang.String) r47     // Catch:{ all -> 0x004b }
                java.lang.Class[] r12 = new java.lang.Class[r10]     // Catch:{ all -> 0x004b }
                r12[r11] = r34     // Catch:{ all -> 0x004b }
                r45 = 1145138782(0x44416e5e, float:773.7245)
                r46 = 0
                r43 = r5
                r44 = r6
                r48 = r12
                java.lang.Object r5 = com.facetec.sdk.jf.c(r42, r43, r44, r45, r46, r47, r48)     // Catch:{ all -> 0x004b }
            L_0x1b9d:
                java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch:{ all -> 0x004b }
                r6 = 0
                java.lang.Object r5 = r5.invoke(r6, r9)     // Catch:{ all -> 0x004b }
                java.lang.Long r5 = (java.lang.Long) r5     // Catch:{ all -> 0x004b }
                long r5 = r5.longValue()     // Catch:{ all -> 0x004b }
                r9 = -1702276090(0xffffffff9a895406, float:-5.679762E-23)
                long r9 = (long) r9
                int r11 = android.os.Process.myUid()
                r12 = -115(0xffffffffffffff8d, float:NaN)
                long r12 = (long) r12
                long r14 = r12 * r9
                long r12 = r12 * r5
                long r12 = r12 + r14
                r14 = -116(0xffffffffffffff8c, float:NaN)
                long r14 = (long) r14
                r42 = r7
                long r7 = (long) r11
                long r44 = r7 ^ r37
                long r44 = r44 | r9
                long r44 = r44 | r5
                long r44 = r44 ^ r37
                long r14 = r14 * r44
                long r14 = r14 + r12
                r11 = 116(0x74, float:1.63E-43)
                long r11 = (long) r11
                long r44 = r9 | r7
                long r44 = r44 * r11
                long r44 = r44 + r14
                long r9 = r9 ^ r37
                long r5 = r5 ^ r37
                long r9 = r9 | r5
                long r9 = r9 ^ r37
                long r5 = r5 | r7
                long r5 = r5 ^ r37
                long r5 = r5 | r9
                long r11 = r11 * r5
                long r11 = r11 + r44
                r5 = 2121994059(0x7e7b0f4b, float:8.342891E37)
                long r5 = (long) r5
                long r11 = r11 + r5
                r5 = 32
                long r6 = r11 >> r5
                int r5 = (int) r6
                java.lang.Runtime r6 = java.lang.Runtime.getRuntime()
                long r6 = r6.maxMemory()
                int r7 = (int) r6
                r6 = -854028(0xfffffffffff2f7f4, float:NaN)
                int r8 = ~r7
                r6 = r6 | r8
                int r6 = ~r6
                r8 = 1436372383(0x559d4d9f, float:2.16195882E13)
                r8 = r8 | r7
                int r8 = ~r8
                r6 = r6 | r8
                int r6 = r6 * -272
                r8 = 1818396778(0x6c62886a, float:1.0954457E27)
                int r6 = r6 + r8
                r8 = -854284(0xfffffffffff2f6f4, float:NaN)
                r8 = r8 | r7
                int r8 = ~r8
                r9 = 256(0x100, float:3.59E-43)
                r8 = r8 | r9
                int r8 = r8 * -272
                int r8 = r8 + r6
                r6 = 854283(0xd090b, float:1.197105E-39)
                r6 = r6 | r7
                int r6 = ~r6
                r7 = 1436372127(0x559d4c9f, float:2.16190513E13)
                r6 = r6 | r7
                int r6 = r6 * 272
                int r6 = r6 + r8
                r5 = r5 & r6
                int r6 = (int) r11
                long r7 = android.os.Process.getElapsedCpuTime()
                int r8 = (int) r7
                r7 = 1435744667(0x5593b99b, float:2.03031723E13)
                r9 = r7 | r8
                int r9 = ~r9
                r10 = 1421996218(0x54c1f0ba, float:6.6637393E12)
                r9 = r9 | r10
                int r9 = r9 * 56
                r11 = 771164381(0x2df708dd, float:2.8084585E-11)
                int r9 = r9 + r11
                int r8 = ~r8
                r8 = r8 | r10
                int r8 = ~r8
                r7 = r7 | r8
                int r7 = r7 * 56
                int r7 = r7 + r9
                r6 = r6 & r7
                r7 = r5 ^ r6
                r5 = r5 & r6
                r5 = r5 | r7
                if (r5 == 0) goto L_0x1c55
                int r3 = f11564h
                r5 = r3 & 121(0x79, float:1.7E-43)
                r3 = r3 | 121(0x79, float:1.7E-43)
                int r5 = r5 + r3
                int r5 = r5 % 128
                f11563g = r5
                r3 = r4 & 90
                r4 = r4 | 90
                int r3 = r3 + r4
                goto L_0x1c6a
            L_0x1c55:
                r5 = r4 & -53
                r4 = r4 | -53
                int r5 = r5 + r4
                r4 = 54
                r6 = r5 | 54
                r7 = 1
                int r6 = r6 << r7
                r5 = r5 ^ r4
                int r4 = r6 - r5
                r7 = r42
                goto L_0x1b48
            L_0x1c67:
                r42 = r7
                r3 = 0
            L_0x1c6a:
                if (r3 == 0) goto L_0x1c6f
                r4 = 1
            L_0x1c6d:
                r5 = 1
                goto L_0x1c71
            L_0x1c6f:
                r4 = 0
                goto L_0x1c6d
            L_0x1c71:
                if (r4 == r5) goto L_0x3c93
                java.lang.String r3 = "\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0000\u0001"
                r4 = 212(0xd4, float:2.97E-43)
                r6 = 0
                r7 = 13
                int[] r4 = new int[]{r4, r7, r6, r6}     // Catch:{ Exception -> 0x1eb8 }
                java.lang.Object[] r7 = new java.lang.Object[r5]     // Catch:{ Exception -> 0x1eb8 }
                k(r6, r3, r4, r7)     // Catch:{ Exception -> 0x1eb8 }
                r3 = r7[r6]     // Catch:{ Exception -> 0x1eb8 }
                java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x1eb8 }
                java.lang.Object[] r4 = new java.lang.Object[r5]     // Catch:{ all -> 0x1ec7 }
                r4[r6] = r3     // Catch:{ all -> 0x1ec7 }
                r3 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                java.lang.Object r5 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x1ec7 }
                if (r5 != 0) goto L_0x1cd0
                int r3 = android.view.Gravity.getAbsoluteGravity(r6, r6)     // Catch:{ all -> 0x1cc8 }
                r5 = 24
                int r7 = 24 - r3
                int r3 = android.view.View.resolveSize(r6, r6)     // Catch:{ all -> 0x1cc8 }
                r8 = 52382(0xcc9e, float:7.3403E-41)
                int r3 = r8 - r3
                char r8 = (char) r3     // Catch:{ all -> 0x1cc8 }
                int r3 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x1cc8 }
                int r3 = r3 >> r5
                int r9 = 1923 - r3
                byte r3 = (byte) r6     // Catch:{ all -> 0x1cc8 }
                byte r5 = (byte) r3     // Catch:{ all -> 0x1cc8 }
                byte r10 = (byte) r5     // Catch:{ all -> 0x1cc8 }
                r11 = 1
                java.lang.Object[] r12 = new java.lang.Object[r11]     // Catch:{ all -> 0x1cc8 }
                i(r3, r5, r10, r12)     // Catch:{ all -> 0x1cc8 }
                r3 = r12[r6]     // Catch:{ all -> 0x1cc8 }
                r12 = r3
                java.lang.String r12 = (java.lang.String) r12     // Catch:{ all -> 0x1cc8 }
                java.lang.Class[] r13 = new java.lang.Class[r11]     // Catch:{ all -> 0x1cce }
                r13[r6] = r34     // Catch:{ all -> 0x1cce }
                r10 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                r11 = 0
                java.lang.Object r5 = com.facetec.sdk.jf.c(r7, r8, r9, r10, r11, r12, r13)     // Catch:{ all -> 0x1cc8 }
                goto L_0x1cd0
            L_0x1cc8:
                r0 = move-exception
            L_0x1cc9:
                r3 = r0
                r4 = r35
                goto L_0x1ecb
            L_0x1cce:
                r0 = move-exception
                goto L_0x1cc9
            L_0x1cd0:
                java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch:{ all -> 0x1ec7 }
                r3 = 0
                java.lang.Object r4 = r5.invoke(r3, r4)     // Catch:{ all -> 0x1ec7 }
                java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x1ec7 }
                if (r4 == 0) goto L_0x1d1f
                java.lang.String r3 = "\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001"
                r5 = 9
                r6 = 225(0xe1, float:3.15E-43)
                r7 = 0
                r8 = 11
                int[] r5 = new int[]{r6, r8, r7, r5}     // Catch:{ Exception -> 0x1d15 }
                r6 = 1
                java.lang.Object[] r8 = new java.lang.Object[r6]     // Catch:{ Exception -> 0x1d15 }
                k(r6, r3, r5, r8)     // Catch:{ Exception -> 0x1d15 }
                r3 = r8[r7]     // Catch:{ Exception -> 0x1d15 }
                java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x1d15 }
                java.lang.String[] r3 = new java.lang.String[]{r3}     // Catch:{ Exception -> 0x1d15 }
                r5 = 0
            L_0x1cf7:
                if (r5 > 0) goto L_0x1d17
                r6 = r3[r5]     // Catch:{ Exception -> 0x1d15 }
                boolean r6 = r4.contains(r6)     // Catch:{ Exception -> 0x1d15 }
                if (r6 == 0) goto L_0x1d0f
                int r3 = f11563g
                r4 = r3 | 7
                r6 = 1
                int r4 = r4 << r6
                r3 = r3 ^ 7
                int r4 = r4 - r3
                int r4 = r4 % 128
                f11564h = r4
                goto L_0x1d18
            L_0x1d0f:
                r6 = 1
                r7 = r5 & 1
                r5 = r5 | r6
                int r5 = r5 + r7
                goto L_0x1cf7
            L_0x1d15:
                goto L_0x1d1a
            L_0x1d17:
                r6 = 0
            L_0x1d18:
                if (r6 != 0) goto L_0x1d1f
            L_0x1d1a:
                r4 = r35
            L_0x1d1c:
                r3 = 0
                goto L_0x1ed3
            L_0x1d1f:
                java.lang.String r3 = "\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000"
                r4 = 10
                r5 = 236(0xec, float:3.31E-43)
                r6 = 18
                r7 = 0
                int[] r4 = new int[]{r5, r6, r7, r4}     // Catch:{ Exception -> 0x1eb8 }
                r5 = 1
                java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ Exception -> 0x1eb8 }
                k(r5, r3, r4, r6)     // Catch:{ Exception -> 0x1eb8 }
                r3 = r6[r7]     // Catch:{ Exception -> 0x1eb8 }
                java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x1eb8 }
                java.lang.Object[] r4 = new java.lang.Object[r5]     // Catch:{ all -> 0x1ebb }
                r4[r7] = r3     // Catch:{ all -> 0x1ebb }
                r3 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                java.lang.Object r5 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x1ebb }
                if (r5 != 0) goto L_0x1d89
                long r5 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x1d81 }
                r7 = -1
                int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                r5 = 23
                int r6 = r3 + 23
                int r3 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x1d81 }
                r5 = 16
                int r3 = r3 >> r5
                r5 = 52382(0xcc9e, float:7.3403E-41)
                int r3 = r3 + r5
                char r7 = (char) r3     // Catch:{ all -> 0x1d81 }
                r3 = 0
                long r8 = android.widget.ExpandableListView.getPackedPositionForChild(r3, r3)     // Catch:{ all -> 0x1d81 }
                r10 = 0
                int r5 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
                int r8 = 1922 - r5
                byte r5 = (byte) r3     // Catch:{ all -> 0x1d81 }
                byte r9 = (byte) r5     // Catch:{ all -> 0x1d81 }
                byte r10 = (byte) r9     // Catch:{ all -> 0x1d81 }
                r11 = 1
                java.lang.Object[] r12 = new java.lang.Object[r11]     // Catch:{ all -> 0x1d81 }
                i(r5, r9, r10, r12)     // Catch:{ all -> 0x1d81 }
                r5 = r12[r3]     // Catch:{ all -> 0x1d81 }
                java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x1d81 }
                java.lang.Class[] r12 = new java.lang.Class[r11]     // Catch:{ all -> 0x1d87 }
                r12[r3] = r34     // Catch:{ all -> 0x1d87 }
                r9 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                r10 = 0
                r11 = r5
                java.lang.Object r5 = com.facetec.sdk.jf.c(r6, r7, r8, r9, r10, r11, r12)     // Catch:{ all -> 0x1d81 }
                goto L_0x1d89
            L_0x1d81:
                r0 = move-exception
            L_0x1d82:
                r3 = r0
                r4 = r35
                goto L_0x1ebf
            L_0x1d87:
                r0 = move-exception
                goto L_0x1d82
            L_0x1d89:
                java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch:{ all -> 0x1ebb }
                r3 = 0
                java.lang.Object r4 = r5.invoke(r3, r4)     // Catch:{ all -> 0x1ebb }
                if (r4 == 0) goto L_0x1d1a
                java.lang.String r3 = "\u0000\u0000\u0001\u0001\u0001\u0001\u0001"
                r5 = 254(0xfe, float:3.56E-43)
                r6 = 7
                r7 = 4
                r8 = 0
                int[] r5 = new int[]{r5, r6, r8, r7}     // Catch:{ Exception -> 0x1eb8 }
                r6 = 1
                java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ Exception -> 0x1eb8 }
                k(r6, r3, r5, r7)     // Catch:{ Exception -> 0x1eb8 }
                r3 = r7[r8]     // Catch:{ Exception -> 0x1eb8 }
                java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x1eb8 }
                boolean r3 = r4.equals(r3)     // Catch:{ Exception -> 0x1eb8 }
                if (r3 != 0) goto L_0x1daf
                goto L_0x1d1a
            L_0x1daf:
                int r3 = android.graphics.Color.green(r8)     // Catch:{ Exception -> 0x1eb8 }
                int r3 = -r3
                r4 = r3 ^ 127(0x7f, float:1.78E-43)
                r3 = r3 & 127(0x7f, float:1.78E-43)
                r5 = 1
                int r3 = r3 << r5
                int r4 = r4 + r3
                java.lang.String r3 = ""
                java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ Exception -> 0x1eb8 }
                r7 = 0
                l(r7, r7, r4, r3, r6)     // Catch:{ Exception -> 0x1eb8 }
                r3 = 0
                r4 = r6[r3]     // Catch:{ Exception -> 0x1eb8 }
                java.lang.String r4 = (java.lang.String) r4     // Catch:{ Exception -> 0x1eb8 }
                java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x1e0d }
                r6[r3] = r4     // Catch:{ all -> 0x1e0d }
                r4 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                java.lang.Object r5 = com.facetec.sdk.jf.c((int) r4)     // Catch:{ all -> 0x1e0d }
                if (r5 != 0) goto L_0x1e11
                int r4 = android.view.KeyEvent.getDeadChar(r3, r3)     // Catch:{ all -> 0x1e0d }
                r5 = 24
                int r7 = r4 + 24
                r4 = r35
                int r5 = android.text.TextUtils.indexOf(r4, r4, r3, r3)     // Catch:{ all -> 0x1e09 }
                r8 = 52382(0xcc9e, float:7.3403E-41)
                int r5 = r5 + r8
                char r8 = (char) r5     // Catch:{ all -> 0x1e09 }
                int r5 = android.text.TextUtils.indexOf(r4, r4, r3, r3)     // Catch:{ all -> 0x1e09 }
                int r9 = r5 + 1923
                byte r5 = (byte) r3     // Catch:{ all -> 0x1e09 }
                byte r10 = (byte) r5     // Catch:{ all -> 0x1e09 }
                byte r11 = (byte) r10     // Catch:{ all -> 0x1e09 }
                r12 = 1
                java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ all -> 0x1e09 }
                i(r5, r10, r11, r13)     // Catch:{ all -> 0x1e09 }
                r5 = r13[r3]     // Catch:{ all -> 0x1e09 }
                java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x1e09 }
                java.lang.Class[] r13 = new java.lang.Class[r12]     // Catch:{ all -> 0x1e09 }
                r13[r3] = r34     // Catch:{ all -> 0x1e09 }
                r10 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                r11 = 0
                r12 = r5
                java.lang.Object r5 = com.facetec.sdk.jf.c(r7, r8, r9, r10, r11, r12, r13)     // Catch:{ all -> 0x1e09 }
                goto L_0x1e13
            L_0x1e09:
                r0 = move-exception
            L_0x1e0a:
                r3 = r0
                goto L_0x1eb0
            L_0x1e0d:
                r0 = move-exception
                r4 = r35
                goto L_0x1e0a
            L_0x1e11:
                r4 = r35
            L_0x1e13:
                java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch:{ all -> 0x1e09 }
                r3 = 0
                java.lang.Object r5 = r5.invoke(r3, r6)     // Catch:{ all -> 0x1e09 }
                java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x1e09 }
                if (r5 == 0) goto L_0x1e23
                r3 = 54
            L_0x1e20:
                r6 = 54
                goto L_0x1e26
            L_0x1e23:
                r3 = 67
                goto L_0x1e20
            L_0x1e26:
                if (r3 == r6) goto L_0x1e29
                goto L_0x1ea1
            L_0x1e29:
                int r3 = java.lang.Integer.parseInt(r5)     // Catch:{ Exception -> 0x1e9e }
                if (r3 == 0) goto L_0x1ea1
                int r5 = com.facetec.sdk.qh.b.c()     // Catch:{ Exception -> 0x1e9e }
                int r6 = r3 * 591
                int r6 = -r6
                int r6 = -r6
                r7 = -100130(0xfffffffffffe78de, float:NaN)
                r8 = r7 ^ r6
                r6 = r6 & r7
                r7 = 1
                int r6 = r6 << r7
                int r8 = r8 + r6
                int r6 = ~r3
                int r7 = ~r5
                r9 = r6 ^ r7
                r10 = r6 & r7
                r9 = r9 | r10
                int r9 = ~r9
                r10 = r6 ^ 170(0xaa, float:2.38E-43)
                r11 = r6 & 170(0xaa, float:2.38E-43)
                r10 = r10 | r11
                int r10 = ~r10
                r11 = r9 ^ r10
                r9 = r9 & r10
                r9 = r9 | r11
                r10 = r7 ^ 170(0xaa, float:2.38E-43)
                r11 = r7 & 170(0xaa, float:2.38E-43)
                r10 = r10 | r11
                int r10 = ~r10
                r11 = r9 ^ r10
                r9 = r9 & r10
                r9 = r9 | r11
                r10 = -171(0xffffffffffffff55, float:NaN)
                r11 = r10 | r3
                r12 = r11 ^ r5
                r11 = r11 & r5
                r11 = r11 | r12
                int r11 = ~r11
                r12 = r9 ^ r11
                r9 = r9 & r11
                r9 = r9 | r12
                int r9 = r9 * 590
                int r9 = -r9
                int r9 = -r9
                int r9 = ~r9
                int r8 = r8 - r9
                r9 = 1
                int r8 = r8 - r9
                int r9 = ~r3
                r11 = r9 ^ r7
                r7 = r7 & r9
                r7 = r7 | r11
                int r7 = ~r7
                r6 = r6 | 170(0xaa, float:2.38E-43)
                int r6 = ~r6
                r6 = r6 | r7
                int r5 = ~r5
                r7 = r5 ^ 170(0xaa, float:2.38E-43)
                r9 = r5 & 170(0xaa, float:2.38E-43)
                r7 = r7 | r9
                int r7 = ~r7
                r9 = r6 ^ r7
                r6 = r6 & r7
                r6 = r6 | r9
                int r6 = r6 * -1180
                r7 = r8 | r6
                r9 = 1
                int r7 = r7 << r9
                r6 = r6 ^ r8
                int r7 = r7 - r6
                r6 = r10 | r5
                int r6 = ~r6
                r8 = r5 ^ r3
                r3 = r3 & r5
                r3 = r3 | r8
                int r3 = ~r3
                r5 = r6 ^ r3
                r3 = r3 & r6
                r3 = r3 | r5
                int r3 = r3 * 590
                int r3 = r3 + r7
                goto L_0x1ed3
            L_0x1e9e:
                goto L_0x1d1c
            L_0x1ea1:
                int r3 = f11564h
                r5 = r3 | 99
                r6 = 1
                int r5 = r5 << r6
                r3 = r3 ^ 99
                int r5 = r5 - r3
                int r5 = r5 % 128
                f11563g = r5
                goto L_0x1d1c
            L_0x1eb0:
                java.lang.Throwable r5 = r3.getCause()     // Catch:{ Exception -> 0x1e9e }
                if (r5 == 0) goto L_0x1eb7
                throw r5     // Catch:{ Exception -> 0x1e9e }
            L_0x1eb7:
                throw r3     // Catch:{ Exception -> 0x1e9e }
            L_0x1eb8:
                r4 = r35
                goto L_0x1e9e
            L_0x1ebb:
                r0 = move-exception
                r4 = r35
                r3 = r0
            L_0x1ebf:
                java.lang.Throwable r5 = r3.getCause()     // Catch:{ Exception -> 0x1e9e }
                if (r5 == 0) goto L_0x1ec6
                throw r5     // Catch:{ Exception -> 0x1e9e }
            L_0x1ec6:
                throw r3     // Catch:{ Exception -> 0x1e9e }
            L_0x1ec7:
                r0 = move-exception
                r4 = r35
                r3 = r0
            L_0x1ecb:
                java.lang.Throwable r5 = r3.getCause()     // Catch:{ Exception -> 0x1e9e }
                if (r5 == 0) goto L_0x1ed2
                throw r5     // Catch:{ Exception -> 0x1e9e }
            L_0x1ed2:
                throw r3     // Catch:{ Exception -> 0x1e9e }
            L_0x1ed3:
                if (r3 == 0) goto L_0x1eda
                r5 = 55
            L_0x1ed7:
                r6 = 55
                goto L_0x1edd
            L_0x1eda:
                r5 = 72
                goto L_0x1ed7
            L_0x1edd:
                if (r5 == r6) goto L_0x3c13
                r3 = 212(0xd4, float:2.97E-43)
                r5 = 0
                r6 = 13
                int[] r3 = new int[]{r3, r6, r5, r5}
                r6 = 1
                java.lang.Object[] r7 = new java.lang.Object[r6]
                java.lang.String r8 = "\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0000\u0001"
                k(r5, r8, r3, r7)
                r3 = r7[r5]
                java.lang.String r3 = (java.lang.String) r3
                java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ all -> 0x004b }
                r7[r5] = r3     // Catch:{ all -> 0x004b }
                r3 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x004b }
                if (r3 != 0) goto L_0x1f36
                int r3 = android.view.KeyEvent.normalizeMetaState(r5)     // Catch:{ all -> 0x004b }
                r5 = 24
                int r8 = 24 - r3
                int r3 = android.text.TextUtils.indexOf(r4, r4)     // Catch:{ all -> 0x004b }
                r5 = 52382(0xcc9e, float:7.3403E-41)
                int r3 = r3 + r5
                char r9 = (char) r3     // Catch:{ all -> 0x004b }
                int r3 = android.os.Process.myPid()     // Catch:{ all -> 0x004b }
                r5 = 22
                int r3 = r3 >> r5
                int r10 = r3 + 1923
                r3 = 0
                byte r5 = (byte) r3     // Catch:{ all -> 0x004b }
                byte r6 = (byte) r5     // Catch:{ all -> 0x004b }
                byte r11 = (byte) r6     // Catch:{ all -> 0x004b }
                r12 = 1
                java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ all -> 0x004b }
                i(r5, r6, r11, r13)     // Catch:{ all -> 0x004b }
                r5 = r13[r3]     // Catch:{ all -> 0x004b }
                r13 = r5
                java.lang.String r13 = (java.lang.String) r13     // Catch:{ all -> 0x004b }
                java.lang.Class[] r14 = new java.lang.Class[r12]     // Catch:{ all -> 0x004b }
                r14[r3] = r34     // Catch:{ all -> 0x004b }
                r11 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                r12 = 0
                java.lang.Object r3 = com.facetec.sdk.jf.c(r8, r9, r10, r11, r12, r13, r14)     // Catch:{ all -> 0x004b }
            L_0x1f36:
                java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x004b }
                r5 = 0
                java.lang.Object r3 = r3.invoke(r5, r7)     // Catch:{ all -> 0x004b }
                java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x004b }
                if (r3 == 0) goto L_0x22cd
                int r5 = f11563g
                r6 = 11
                r7 = r5 & 11
                r5 = r5 | r6
                int r7 = r7 + r5
                int r5 = r7 % 128
                f11564h = r5
                r5 = 2
                int r7 = r7 % r5
                r5 = 1
                if (r7 == 0) goto L_0x1f6b
                java.lang.String[] r7 = new java.lang.String[r5]
                r8 = 9
                r9 = 225(0xe1, float:3.15E-43)
                r10 = 0
                int[] r6 = new int[]{r9, r6, r10, r8}
                java.lang.Object[] r8 = new java.lang.Object[r5]
                java.lang.String r9 = "\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001"
                k(r5, r9, r6, r8)
                r6 = r8[r10]
                java.lang.String r6 = (java.lang.String) r6
                r7[r5] = r6
                goto L_0x1f84
            L_0x1f6b:
                r10 = 0
                java.lang.String[] r7 = new java.lang.String[r5]
                r8 = 9
                r9 = 225(0xe1, float:3.15E-43)
                int[] r6 = new int[]{r9, r6, r10, r8}
                java.lang.Object[] r8 = new java.lang.Object[r5]
                java.lang.String r9 = "\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001"
                k(r5, r9, r6, r8)
                r5 = r8[r10]
                java.lang.String r5 = (java.lang.String) r5
                r7[r10] = r5
                r10 = 0
            L_0x1f84:
                if (r10 > 0) goto L_0x1f89
                r5 = 23
                goto L_0x1f8b
            L_0x1f89:
                r5 = 64
            L_0x1f8b:
                r6 = 64
                if (r5 == r6) goto L_0x1fa5
                r5 = r7[r10]
                boolean r5 = r3.contains(r5)
                if (r5 == 0) goto L_0x1fa2
                int r3 = f11563g
                int r3 = r3 + 93
                int r3 = r3 % 128
                f11564h = r3
                r3 = 1
                r5 = 1
                goto L_0x1fa7
            L_0x1fa2:
                r5 = 1
                int r10 = r10 + r5
                goto L_0x1f84
            L_0x1fa5:
                r5 = 1
                r3 = 0
            L_0x1fa7:
                if (r3 == r5) goto L_0x22cd
                int r3 = f11563g
                r6 = r3 ^ 71
                r3 = r3 & 71
                int r3 = r3 << r5
                int r6 = r6 + r3
                int r6 = r6 % 128
                f11564h = r6
                long r5 = android.view.ViewConfiguration.getZoomControlsTimeout()
                java.lang.String r3 = ""
                java.lang.String r7 = "\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001"
                java.lang.String r8 = ""
                java.lang.String r9 = "\u0000\u0001\u0001\u0000\u0000\u0001"
                java.lang.String r11 = ""
                java.lang.String r13 = ""
                java.lang.String r14 = "\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001"
                java.lang.String r15 = ""
                java.lang.String r12 = ""
                java.lang.String r10 = "\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001"
                r35 = r1
                java.lang.String r1 = "\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000"
                java.lang.String r2 = ""
                r68 = r4
                r31 = 0
                int r4 = (r5 > r31 ? 1 : (r5 == r31 ? 0 : -1))
                int r4 = 128 - r4
                r5 = 1
                java.lang.Object[] r6 = new java.lang.Object[r5]
                r5 = 0
                l(r5, r5, r4, r3, r6)
                r3 = 0
                r4 = r6[r3]
                r45 = r4
                java.lang.String r45 = (java.lang.String) r45
                r4 = 261(0x105, float:3.66E-43)
                r5 = 135(0x87, float:1.89E-43)
                r6 = 16
                int[] r4 = new int[]{r4, r6, r5, r3}
                r5 = 1
                java.lang.Object[] r6 = new java.lang.Object[r5]
                k(r3, r7, r4, r6)
                r4 = r6[r3]
                r46 = r4
                java.lang.String r46 = (java.lang.String) r46
                int r4 = android.graphics.Color.argb(r3, r3, r3, r3)
                int r4 = -r4
                r6 = r4 & 127(0x7f, float:1.78E-43)
                r4 = r4 | 127(0x7f, float:1.78E-43)
                int r6 = r6 + r4
                java.lang.Object[] r4 = new java.lang.Object[r5]
                r7 = 0
                l(r7, r7, r6, r8, r4)
                r4 = r4[r3]
                r47 = r4
                java.lang.String r47 = (java.lang.String) r47
                r4 = 6
                r6 = 161(0xa1, float:2.26E-43)
                r7 = 4
                r8 = 277(0x115, float:3.88E-43)
                int[] r4 = new int[]{r8, r4, r6, r7}
                java.lang.Object[] r6 = new java.lang.Object[r5]
                k(r5, r9, r4, r6)
                r4 = r6[r3]
                r48 = r4
                java.lang.String r48 = (java.lang.String) r48
                int r4 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
                r6 = 24
                int r4 = r4 >> r6
                int r4 = 127 - r4
                java.lang.Object[] r6 = new java.lang.Object[r5]
                r5 = 0
                l(r5, r5, r4, r11, r6)
                r4 = r6[r3]
                r49 = r4
                java.lang.String r49 = (java.lang.String) r49
                long r3 = android.os.Process.getElapsedCpuTime()
                r5 = 0
                int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                int r3 = -r7
                int r4 = com.facetec.sdk.aq.c.c()
                int r5 = r3 * 303
                r6 = -38528(0xffffffffffff6980, float:NaN)
                int r5 = r5 + r6
                int r6 = ~r3
                int r7 = ~r4
                r8 = r6 ^ r7
                r7 = r7 & r6
                r7 = r7 | r8
                r8 = r7 ^ 128(0x80, float:1.794E-43)
                r7 = r7 & 128(0x80, float:1.794E-43)
                r7 = r7 | r8
                int r7 = ~r7
                r8 = r3 ^ 128(0x80, float:1.794E-43)
                r9 = r3 & 128(0x80, float:1.794E-43)
                r8 = r8 | r9
                r9 = r8 ^ r4
                r8 = r8 & r4
                r8 = r8 | r9
                int r8 = ~r8
                r9 = r7 ^ r8
                r7 = r7 & r8
                r7 = r7 | r9
                int r7 = r7 * -302
                r8 = r5 | r7
                r9 = 1
                int r8 = r8 << r9
                r5 = r5 ^ r7
                int r8 = r8 - r5
                r5 = r6 | 128(0x80, float:1.794E-43)
                r6 = r5 ^ r4
                r5 = r5 & r4
                r5 = r5 | r6
                int r5 = ~r5
                int r5 = r5 * -604
                r6 = r8 ^ r5
                r5 = r5 & r8
                int r5 = r5 << r9
                int r6 = r6 + r5
                r5 = -129(0xffffffffffffff7f, float:NaN)
                r7 = r5 ^ r3
                r3 = r3 & r5
                r3 = r3 | r7
                int r3 = ~r3
                r4 = r4 | 128(0x80, float:1.794E-43)
                int r4 = ~r4
                r5 = r3 ^ r4
                r3 = r3 & r4
                r3 = r3 | r5
                int r3 = r3 * 302
                int r3 = -r3
                int r3 = -r3
                r4 = r6 ^ r3
                r3 = r3 & r6
                r5 = 1
                int r3 = r3 << r5
                int r4 = r4 + r3
                java.lang.Object[] r3 = new java.lang.Object[r5]
                r6 = 0
                l(r6, r6, r4, r13, r3)
                r4 = 0
                r3 = r3[r4]
                r50 = r3
                java.lang.String r50 = (java.lang.String) r50
                r3 = 283(0x11b, float:3.97E-43)
                r6 = 21
                r7 = 4
                int[] r3 = new int[]{r3, r6, r4, r7}
                java.lang.Object[] r6 = new java.lang.Object[r5]
                k(r5, r14, r3, r6)
                r3 = r6[r4]
                r51 = r3
                java.lang.String r51 = (java.lang.String) r51
                int r3 = android.graphics.Color.alpha(r4)
                int r4 = com.facetec.sdk.pj.h()
                int r6 = r3 * -919
                r7 = -116713(0xfffffffffffe3817, float:NaN)
                r8 = r6 ^ r7
                r6 = r6 & r7
                int r6 = r6 << r5
                int r8 = r8 + r6
                int r5 = ~r3
                r6 = -128(0xffffffffffffff80, float:NaN)
                r7 = r5 ^ -128(0xffffffffffffff80, float:NaN)
                r9 = r5 & -128(0xffffffffffffff80, float:NaN)
                r7 = r7 | r9
                r9 = r7 ^ r4
                r7 = r7 & r4
                r7 = r7 | r9
                int r7 = ~r7
                int r9 = ~r4
                r9 = r9 | r6
                r6 = r9 ^ r3
                r9 = r9 & r3
                r6 = r6 | r9
                int r6 = ~r6
                r6 = r6 | r7
                int r6 = r6 * 920
                int r6 = -r6
                int r6 = -r6
                r7 = r8 & r6
                r6 = r6 | r8
                int r7 = r7 + r6
                r6 = -128(0xffffffffffffff80, float:NaN)
                r5 = r5 | r6
                int r5 = ~r5
                int r6 = ~r3
                int r8 = ~r4
                r9 = r6 ^ r8
                r11 = r6 & r8
                r9 = r9 | r11
                int r9 = ~r9
                r5 = r5 | r9
                int r5 = r5 * 920
                int r5 = ~r5
                int r7 = r7 - r5
                r5 = 1
                int r7 = r7 - r5
                r5 = -128(0xffffffffffffff80, float:NaN)
                r9 = r6 ^ -128(0xffffffffffffff80, float:NaN)
                r11 = r6 & -128(0xffffffffffffff80, float:NaN)
                r5 = r9 | r11
                r9 = r5 ^ r8
                r5 = r5 & r8
                r5 = r5 | r9
                int r5 = ~r5
                r6 = r6 | 127(0x7f, float:1.78E-43)
                r6 = r6 | r4
                int r6 = ~r6
                r8 = r5 ^ r6
                r5 = r5 & r6
                r5 = r5 | r8
                r6 = -128(0xffffffffffffff80, float:NaN)
                r8 = r6 ^ r3
                r3 = r3 & r6
                r3 = r3 | r8
                r3 = r3 | r4
                int r3 = ~r3
                r4 = r5 ^ r3
                r3 = r3 & r5
                r3 = r3 | r4
                int r3 = r3 * 920
                r4 = r7 ^ r3
                r3 = r3 & r7
                r5 = 1
                int r3 = r3 << r5
                int r4 = r4 + r3
                java.lang.Object[] r3 = new java.lang.Object[r5]
                r6 = 0
                l(r6, r6, r4, r15, r3)
                r4 = 0
                r3 = r3[r4]
                r52 = r3
                java.lang.String r52 = (java.lang.String) r52
                int r3 = android.os.Process.myPid()
                r4 = 22
                int r3 = r3 >> r4
                int r3 = -r3
                int r3 = -r3
                r4 = r3 | 127(0x7f, float:1.78E-43)
                int r4 = r4 << r5
                r3 = r3 ^ 127(0x7f, float:1.78E-43)
                int r4 = r4 - r3
                java.lang.Object[] r3 = new java.lang.Object[r5]
                r6 = 0
                l(r6, r6, r4, r12, r3)
                r4 = 0
                r3 = r3[r4]
                r53 = r3
                java.lang.String r53 = (java.lang.String) r53
                r3 = 304(0x130, float:4.26E-43)
                r6 = 13
                int[] r3 = new int[]{r3, r6, r4, r4}
                java.lang.Object[] r6 = new java.lang.Object[r5]
                k(r4, r10, r3, r6)
                r3 = r6[r4]
                r54 = r3
                java.lang.String r54 = (java.lang.String) r54
                r3 = 9
                r6 = 8
                r7 = 317(0x13d, float:4.44E-43)
                int[] r3 = new int[]{r7, r3, r4, r6}
                java.lang.Object[] r6 = new java.lang.Object[r5]
                k(r4, r1, r3, r6)
                r1 = r6[r4]
                r55 = r1
                java.lang.String r55 = (java.lang.String) r55
                int r1 = android.view.ViewConfiguration.getScrollBarFadeDuration()
                r3 = 16
                int r1 = r1 >> r3
                r3 = r1 | 127(0x7f, float:1.78E-43)
                int r3 = r3 << r5
                r1 = r1 ^ 127(0x7f, float:1.78E-43)
                int r3 = r3 - r1
                java.lang.Object[] r1 = new java.lang.Object[r5]
                r5 = 0
                l(r5, r5, r3, r2, r1)
                r1 = r1[r4]
                r56 = r1
                java.lang.String r56 = (java.lang.String) r56
                java.lang.String[] r1 = new java.lang.String[]{r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56}
                r2 = 0
            L_0x2195:
                r3 = 12
                if (r2 >= r3) goto L_0x22c8
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                r4 = r1[r2]
                r3.append(r4)
                r4 = 0
                int r5 = android.graphics.Color.argb(r4, r4, r4, r4)
                int r5 = -r5
                int r5 = -r5
                int r5 = ~r5
                int r5 = 126 - r5
                r6 = 1
                java.lang.Object[] r7 = new java.lang.Object[r6]
                java.lang.String r8 = ""
                r9 = 0
                l(r9, r9, r5, r8, r7)
                r5 = r7[r4]
                java.lang.String r5 = (java.lang.String) r5
                r3.append(r5)
                java.lang.String r3 = r3.toString()
                java.lang.Object[] r5 = new java.lang.Object[r6]     // Catch:{ all -> 0x004b }
                r5[r4] = r3     // Catch:{ all -> 0x004b }
                r3 = 649460466(0x26b5faf2, float:1.2627417E-15)
                java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x004b }
                if (r3 != 0) goto L_0x220a
                r7 = r68
                r6 = 48
                int r3 = android.text.TextUtils.lastIndexOf(r7, r6, r4)     // Catch:{ all -> 0x004b }
                r4 = 22
                int r8 = 22 - r3
                long r9 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x004b }
                r11 = 0
                int r3 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
                int r3 = r3 + 24218
                char r9 = (char) r3     // Catch:{ all -> 0x004b }
                int r3 = android.view.KeyEvent.keyCodeFromString(r7)     // Catch:{ all -> 0x004b }
                int r10 = 2019 - r3
                r3 = 0
                byte r6 = (byte) r3     // Catch:{ all -> 0x004b }
                byte r11 = (byte) r6     // Catch:{ all -> 0x004b }
                r12 = 2
                int r13 = r11 + 2
                byte r12 = (byte) r13     // Catch:{ all -> 0x004b }
                r13 = 1
                java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x004b }
                i(r6, r11, r12, r14)     // Catch:{ all -> 0x004b }
                r6 = r14[r3]     // Catch:{ all -> 0x004b }
                java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x004b }
                java.lang.Class[] r14 = new java.lang.Class[r13]     // Catch:{ all -> 0x004b }
                r14[r3] = r34     // Catch:{ all -> 0x004b }
                r11 = -164708644(0xfffffffff62ebedc, float:-8.860652E32)
                r12 = 0
                r13 = r6
                java.lang.Object r3 = com.facetec.sdk.jf.c(r8, r9, r10, r11, r12, r13, r14)     // Catch:{ all -> 0x004b }
                goto L_0x220e
            L_0x220a:
                r7 = r68
                r4 = 22
            L_0x220e:
                java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x004b }
                r6 = 0
                java.lang.Object r3 = r3.invoke(r6, r5)     // Catch:{ all -> 0x004b }
                java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x004b }
                long r5 = r3.longValue()     // Catch:{ all -> 0x004b }
                r3 = -334276986(0xffffffffec135686, float:-7.124828E26)
                long r8 = (long) r3
                int r3 = android.os.Process.myTid()
                r10 = 860(0x35c, float:1.205E-42)
                long r10 = (long) r10
                long r10 = r10 * r8
                r12 = -858(0xfffffffffffffca6, float:NaN)
                long r12 = (long) r12
                long r12 = r12 * r5
                long r12 = r12 + r10
                r10 = -859(0xfffffffffffffca5, float:NaN)
                long r10 = (long) r10
                long r14 = (long) r3
                long r27 = r8 | r14
                long r10 = r10 * r27
                long r10 = r10 + r12
                r3 = 859(0x35b, float:1.204E-42)
                long r12 = (long) r3
                long r27 = r14 ^ r37
                long r44 = r27 | r8
                long r44 = r44 ^ r37
                long r46 = r8 ^ r37
                long r5 = r5 ^ r37
                long r46 = r46 | r5
                long r14 = r46 | r14
                long r14 = r14 ^ r37
                long r14 = r44 | r14
                long r14 = r14 * r12
                long r14 = r14 + r10
                long r10 = r5 | r27
                long r10 = r10 ^ r37
                long r5 = r5 | r8
                long r5 = r5 ^ r37
                long r5 = r5 | r10
                long r12 = r12 * r5
                long r12 = r12 + r14
                r3 = -532223994(0xffffffffe046e806, float:-5.733085E19)
                long r5 = (long) r3
                long r12 = r12 + r5
                r3 = 32
                long r5 = r12 >> r3
                int r3 = (int) r5
                long r5 = android.os.SystemClock.elapsedRealtime()
                int r6 = (int) r5
                int r5 = ~r6
                r6 = 1194147696(0x472d3f70, float:44351.438)
                r6 = r6 | r5
                int r6 = ~r6
                r8 = 1663593188(0x63286ae4, float:3.1067553E21)
                r6 = r6 | r8
                int r6 = r6 * -933
                r9 = 1343206254(0x500fb36e, float:9.643604E9)
                int r6 = r6 + r9
                r5 = r5 | r8
                int r5 = ~r5
                r8 = 67441936(0x4051510, float:1.5643746E-36)
                r5 = r5 | r8
                r8 = 933(0x3a5, float:1.307E-42)
                r9 = -1050513440(0xffffffffc1626fe0, float:-14.152313)
                int r5 = android.support.v4.media.session.h.k(r5, r8, r6, r9)
                r3 = r3 & r5
                int r5 = (int) r12
                int r6 = android.os.Process.myPid()
                r8 = -1832911955(0xffffffff92bffbad, float:-1.21158375E-27)
                r9 = r8 | r6
                int r9 = r9 * 140
                r10 = 238414077(0xe35e8fd, float:2.2422152E-30)
                int r9 = r9 + r10
                int r10 = ~r6
                r8 = r8 | r10
                int r8 = ~r8
                r11 = 83887104(0x5000400, float:6.019266E-36)
                r8 = r8 | r11
                int r8 = r8 * -280
                int r8 = r8 + r9
                r9 = 395685544(0x1795aea8, float:9.672989E-25)
                r9 = r9 | r10
                int r9 = ~r9
                r10 = -2144710395(0xffffffff802a5105, float:-3.886155E-39)
                r9 = r9 | r10
                r10 = -83887105(0xfffffffffafffbff, float:-6.645734E35)
                r6 = r6 | r10
                int r6 = ~r6
                r6 = r6 | r9
                int r6 = r6 * 140
                int r6 = r6 + r8
                r5 = r5 & r6
                r6 = r3 ^ r5
                r3 = r3 & r5
                r3 = r3 | r6
                if (r3 == 0) goto L_0x22c2
                r1 = r2 & 110(0x6e, float:1.54E-43)
                r2 = r2 | 110(0x6e, float:1.54E-43)
                int r1 = r1 + r2
                goto L_0x22d2
            L_0x22c2:
                r3 = 1
                int r2 = r2 + r3
                r68 = r7
                goto L_0x2195
            L_0x22c8:
                r7 = r68
            L_0x22ca:
                r4 = 22
                goto L_0x22d1
            L_0x22cd:
                r35 = r1
                r7 = r4
                goto L_0x22ca
            L_0x22d1:
                r1 = 0
            L_0x22d2:
                if (r1 == 0) goto L_0x234f
                r2 = 4
                java.lang.Object[] r2 = new java.lang.Object[r2]
                r3 = 1
                int[] r4 = new int[r3]
                r2[r3] = r4
                int[] r4 = new int[r3]
                r5 = 2
                r2[r5] = r4
                int[] r5 = new int[r3]
                r3 = 3
                r2[r3] = r5
                int[] r5 = (int[]) r5
                r3 = 0
                r5[r3] = r3
                int[] r4 = (int[]) r4
                r4[r3] = r1
                r1 = 0
                r2[r3] = r1
                java.lang.Runtime r1 = java.lang.Runtime.getRuntime()
                long r3 = r1.freeMemory()
                int r1 = (int) r3
                r3 = -75776049(0xfffffffffb7bbfcf, float:-1.30715685E36)
                r3 = r3 | r1
                int r3 = r3 * -627
                r4 = 494830572(0x1d7e83ec, float:3.3684822E-21)
                int r3 = r3 + r4
                r4 = 94716088(0x5a540b8, float:1.55403E-35)
                r4 = r4 | r1
                int r4 = ~r4
                r5 = 348551472(0x14c67930, float:2.0040691E-26)
                r4 = r4 | r5
                int r4 = r4 * -627
                int r4 = r4 + r3
                int r3 = ~r1
                r6 = -94716089(0xfffffffffa5abf47, float:-2.8395007E35)
                r3 = r3 | r6
                int r3 = ~r3
                r1 = r1 | r5
                int r1 = ~r1
                r1 = r1 | r3
                int r1 = r1 * 627
                int r1 = r1 + r4
                r3 = 16
                r4 = r1 & 16
                r1 = r1 | r3
                int r4 = r4 + r1
                int r1 = -r4
                int r1 = -r1
                r3 = 745564202(0x2c70682a, float:3.4163874E-12)
                r4 = r1 & r3
                r1 = r1 | r3
                int r4 = r4 + r1
                r1 = 13
                int r1 = r4 << 13
                int r3 = ~r1
                r3 = r3 & r4
                int r4 = ~r4
                r1 = r1 & r4
                r1 = r1 | r3
                r3 = 17
                int r3 = r1 >>> 17
                r4 = r1 & r3
                int r4 = ~r4
                r1 = r1 | r3
                r1 = r1 & r4
                r3 = 5
                int r3 = r1 << 5
                r4 = r1 & r3
                int r4 = ~r4
                r1 = r1 | r3
                r1 = r1 & r4
                r3 = 1
                r3 = r2[r3]
                int[] r3 = (int[]) r3
                r5 = 0
                r3[r5] = r1
                return r2
            L_0x234f:
                r3 = 1
                r5 = 0
                long[] r1 = new long[r3]
                r2 = 472001035(0x1c222a0b, double:2.33199496E-315)
                r1[r5] = r2
                int r2 = android.text.TextUtils.indexOf(r7, r7)
                int r2 = -r2
                int r3 = com.facetec.sdk.qh.b.c()
                int r5 = r2 * -919
                r6 = -116713(0xfffffffffffe3817, float:NaN)
                r8 = r5 & r6
                r5 = r5 | r6
                int r8 = r8 + r5
                int r5 = ~r2
                r6 = -128(0xffffffffffffff80, float:NaN)
                r9 = r5 | -128(0xffffffffffffff80, float:NaN)
                r11 = r9 ^ r3
                r9 = r9 & r3
                r9 = r9 | r11
                int r9 = ~r9
                int r11 = ~r3
                r12 = r6 ^ r11
                r13 = r6 & r11
                r6 = r12 | r13
                r12 = r6 ^ r2
                r6 = r6 & r2
                r6 = r6 | r12
                int r6 = ~r6
                r6 = r6 | r9
                int r6 = r6 * 920
                int r6 = -r6
                int r6 = -r6
                r9 = r8 | r6
                r12 = 1
                int r9 = r9 << r12
                r6 = r6 ^ r8
                int r9 = r9 - r6
                int r6 = ~r2
                r8 = -128(0xffffffffffffff80, float:NaN)
                r12 = r6 ^ -128(0xffffffffffffff80, float:NaN)
                r13 = r6 & -128(0xffffffffffffff80, float:NaN)
                r8 = r12 | r13
                int r8 = ~r8
                r12 = r5 ^ r11
                r13 = r5 & r11
                r12 = r12 | r13
                int r12 = ~r12
                r13 = r8 ^ r12
                r8 = r8 & r12
                r8 = r8 | r13
                int r8 = r8 * 920
                r12 = r9 & r8
                r8 = r8 | r9
                int r12 = r12 + r8
                r8 = -128(0xffffffffffffff80, float:NaN)
                r9 = r5 ^ -128(0xffffffffffffff80, float:NaN)
                r5 = r5 & r8
                r5 = r5 | r9
                r8 = r5 ^ r11
                r5 = r5 & r11
                r5 = r5 | r8
                int r5 = ~r5
                r8 = r6 ^ 127(0x7f, float:1.78E-43)
                r6 = r6 & 127(0x7f, float:1.78E-43)
                r6 = r6 | r8
                r8 = r6 ^ r3
                r6 = r6 & r3
                r6 = r6 | r8
                int r6 = ~r6
                r8 = r5 ^ r6
                r5 = r5 & r6
                r5 = r5 | r8
                r6 = -128(0xffffffffffffff80, float:NaN)
                r2 = r2 | r6
                r2 = r2 | r3
                int r2 = ~r2
                r3 = r5 ^ r2
                r2 = r2 & r5
                r2 = r2 | r3
                int r2 = r2 * 920
                int r2 = -r2
                int r2 = -r2
                r3 = r12 | r2
                r5 = 1
                int r3 = r3 << r5
                r2 = r2 ^ r12
                int r3 = r3 - r2
                java.lang.Object[] r2 = new java.lang.Object[r5]
                java.lang.String r5 = ""
                r6 = 0
                l(r6, r6, r3, r5, r2)
                r3 = 0
                r2 = r2[r3]
                java.lang.String r2 = (java.lang.String) r2
                r3 = 4
                java.lang.Object[] r5 = new java.lang.Object[r3]     // Catch:{ all -> 0x004b }
                r3 = 3
                r5[r3] = r1     // Catch:{ all -> 0x004b }
                r8 = 1073741823(0x3fffffff, double:5.304989472E-315)
                java.lang.Long r3 = java.lang.Long.valueOf(r8)     // Catch:{ all -> 0x004b }
                r6 = 2
                r5[r6] = r3     // Catch:{ all -> 0x004b }
                r3 = 5
                java.lang.Integer r6 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x004b }
                r3 = 1
                r5[r3] = r6     // Catch:{ all -> 0x004b }
                r3 = 0
                r5[r3] = r2     // Catch:{ all -> 0x004b }
                r2 = 1378049443(0x52235da3, float:1.75412658E11)
                java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x004b }
                if (r2 != 0) goto L_0x2455
                long r8 = android.widget.ExpandableListView.getPackedPositionForChild(r3, r3)     // Catch:{ all -> 0x004b }
                r2 = 0
                int r6 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
                r8 = 23
                int r44 = 23 - r6
                int r6 = android.widget.ExpandableListView.getPackedPositionGroup(r2)     // Catch:{ all -> 0x004b }
                r2 = 34240(0x85c0, float:4.798E-41)
                int r2 = r2 - r6
                char r2 = (char) r2     // Catch:{ all -> 0x004b }
                float r3 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x004b }
                r6 = 0
                int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
                int r3 = 666 - r3
                r6 = 0
                byte r8 = (byte) r6     // Catch:{ all -> 0x004b }
                byte r9 = (byte) r8     // Catch:{ all -> 0x004b }
                r11 = 1
                int r12 = r9 + 1
                byte r12 = (byte) r12     // Catch:{ all -> 0x004b }
                java.lang.Object[] r13 = new java.lang.Object[r11]     // Catch:{ all -> 0x004b }
                i(r8, r9, r12, r13)     // Catch:{ all -> 0x004b }
                r8 = r13[r6]     // Catch:{ all -> 0x004b }
                r49 = r8
                java.lang.String r49 = (java.lang.String) r49     // Catch:{ all -> 0x004b }
                r8 = 4
                java.lang.Class[] r8 = new java.lang.Class[r8]     // Catch:{ all -> 0x004b }
                r8[r6] = r34     // Catch:{ all -> 0x004b }
                java.lang.Class r6 = java.lang.Integer.TYPE     // Catch:{ all -> 0x004b }
                r9 = 1
                r8[r9] = r6     // Catch:{ all -> 0x004b }
                java.lang.Class r6 = java.lang.Long.TYPE     // Catch:{ all -> 0x004b }
                r9 = 2
                r8[r9] = r6     // Catch:{ all -> 0x004b }
                java.lang.Class<long[]> r6 = long[].class
                r9 = 3
                r8[r9] = r6     // Catch:{ all -> 0x004b }
                r47 = -2101864051(0xffffffff82b8198d, float:-2.7051035E-37)
                r48 = 0
                r45 = r2
                r46 = r3
                r50 = r8
                java.lang.Object r2 = com.facetec.sdk.jf.c(r44, r45, r46, r47, r48, r49, r50)     // Catch:{ all -> 0x004b }
            L_0x2455:
                java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x004b }
                r3 = 0
                java.lang.Object r2 = r2.invoke(r3, r5)     // Catch:{ all -> 0x004b }
                java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x004b }
                long r2 = r2.longValue()     // Catch:{ all -> 0x004b }
                r5 = 718747649(0x2ad73801, float:3.8230533E-13)
                long r5 = (long) r5
                r8 = 2055440934(0x7a838a26, float:3.4149644E35)
                int r8 = android.support.v4.media.session.h.i(r8)
                r9 = -575(0xfffffffffffffdc1, float:NaN)
                long r11 = (long) r9
                long r13 = r11 * r5
                long r11 = r11 * r2
                long r11 = r11 + r13
                r9 = 576(0x240, float:8.07E-43)
                long r13 = (long) r9
                long r18 = r5 ^ r37
                long r27 = r2 ^ r37
                long r44 = r18 | r27
                long r44 = r44 ^ r37
                long r8 = (long) r8
                long r46 = r27 | r8
                long r46 = r46 ^ r37
                long r46 = r44 | r46
                long r46 = r46 * r13
                long r46 = r46 + r11
                long r2 = r18 | r2
                long r2 = r2 ^ r37
                long r8 = r8 ^ r37
                long r8 = r27 | r8
                long r5 = r5 | r8
                long r5 = r5 ^ r37
                long r2 = r2 | r5
                long r2 = r2 * r13
                long r2 = r2 + r46
                long r13 = r13 * r44
                long r13 = r13 + r2
                r2 = 629151627(0x2580178b, float:2.2220414E-16)
                long r2 = (long) r2
                long r13 = r13 + r2
                r2 = 32
                long r5 = r13 >> r2
                int r2 = (int) r5
                long r5 = android.os.SystemClock.elapsedRealtime()
                int r3 = (int) r5
                int r5 = ~r3
                r6 = -301978229(0xffffffffee002d8b, float:-9.917285E27)
                r6 = r6 | r5
                int r6 = ~r6
                r8 = 27918356(0x1aa0014, float:6.244825E-38)
                r6 = r6 | r8
                int r6 = r6 * 184
                r8 = -478266550(0xffffffffe37e3b4a, float:-4.6897452E21)
                int r6 = r6 + r8
                r8 = -2013264512(0xffffffff88000580, float:-3.8525064E-34)
                r3 = r3 | r8
                int r3 = r3 * -184
                int r3 = r3 + r6
                r6 = -1739204640(0xffffffff9855d7e0, float:-2.7638594E-24)
                r5 = r5 | r6
                int r5 = ~r5
                int r5 = r5 * 184
                int r5 = r5 + r3
                r2 = r2 & r5
                int r3 = (int) r13
                int r5 = android.os.Process.myTid()
                int r6 = ~r5
                r8 = -1225785377(0xffffffffb6efffdf, float:-7.1525424E-6)
                r6 = r6 | r8
                int r6 = ~r6
                int r6 = r6 * 433
                r8 = -2103239442(0xffffffff82a31cee, float:-2.3967302E-37)
                int r6 = r6 + r8
                r8 = -818077152(0xffffffffcf3d2220, float:-3.17313024E9)
                r8 = r8 | r5
                int r8 = ~r8
                r9 = -2039663735(0xffffffff866d3389, float:-4.4612608E-35)
                r8 = r8 | r9
                int r8 = r8 * -433
                int r8 = r8 + r6
                r5 = r5 | r9
                int r5 = ~r5
                r6 = -2043862528(0xffffffff862d2200, float:-3.2562663E-35)
                r5 = r5 | r6
                int r5 = r5 * 433
                int r5 = r5 + r8
                r3 = r3 & r5
                r2 = r2 | r3
                if (r2 == 0) goto L_0x24fb
                r1 = 240(0xf0, float:3.36E-43)
                goto L_0x267a
            L_0x24fb:
                int r2 = android.os.Build.VERSION.SDK_INT
                r3 = 24
                if (r2 < r3) goto L_0x2504
                r3 = 98
                goto L_0x2506
            L_0x2504:
                r3 = 22
            L_0x2506:
                r2 = 98
                if (r3 == r2) goto L_0x2671
                int r2 = android.text.TextUtils.indexOf(r7, r7)
                int r2 = 127 - r2
                r3 = 1
                java.lang.Object[] r4 = new java.lang.Object[r3]
                java.lang.String r3 = "£¢¡ "
                r5 = 0
                l(r5, r5, r2, r3, r4)
                r2 = 0
                r3 = r4[r2]
                java.lang.String r3 = (java.lang.String) r3
                java.util.regex.Pattern r3 = java.util.regex.Pattern.compile(r3)
                java.util.regex.Matcher r3 = r3.matcher(r7)
                java.io.File r4 = new java.io.File
                long r5 = android.widget.ExpandableListView.getPackedPositionForGroup(r2)
                java.lang.String r8 = ""
                r11 = 0
                int r9 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1))
                r5 = r9 ^ 127(0x7f, float:1.78E-43)
                r6 = r9 & 127(0x7f, float:1.78E-43)
                r9 = 1
                int r6 = r6 << r9
                int r5 = r5 + r6
                java.lang.Object[] r6 = new java.lang.Object[r9]
                r9 = 0
                l(r9, r9, r5, r8, r6)
                r5 = r6[r2]
                java.lang.String r5 = (java.lang.String) r5
                r4.<init>(r5)
                java.io.File[] r2 = r4.listFiles()
                if (r2 == 0) goto L_0x266f
                r4 = 0
                r5 = 0
            L_0x254e:
                int r6 = r2.length
                if (r4 >= r6) goto L_0x2553
                r6 = 0
                goto L_0x2554
            L_0x2553:
                r6 = 1
            L_0x2554:
                if (r6 == 0) goto L_0x2558
                goto L_0x266f
            L_0x2558:
                r6 = 3
                if (r5 >= r6) goto L_0x266f
                int r6 = f11564h
                int r6 = r6 + 91
                int r8 = r6 % 128
                f11563g = r8
                r8 = 2
                int r6 = r6 % r8
                if (r6 != 0) goto L_0x256a
                r6 = 67
                goto L_0x256c
            L_0x256a:
                r6 = 71
            L_0x256c:
                r8 = 67
                if (r6 == r8) goto L_0x266b
                r6 = r2[r4]
                if (r6 == 0) goto L_0x2663
                boolean r6 = r6.isDirectory()
                if (r6 == 0) goto L_0x257e
                r6 = 2
            L_0x257b:
                r8 = 55
                goto L_0x2581
            L_0x257e:
                r6 = 55
                goto L_0x257b
            L_0x2581:
                if (r6 == r8) goto L_0x2663
                r6 = r2[r4]
                java.lang.String r6 = r6.getName()
                java.util.regex.Matcher r6 = r3.reset(r6)
                boolean r6 = r6.matches()
                if (r6 == 0) goto L_0x2663
                r6 = 1
                int r5 = r5 + r6
                java.lang.StringBuilder r8 = new java.lang.StringBuilder
                r8.<init>()
                r9 = r2[r4]
                java.lang.String r9 = r9.getAbsolutePath()
                r8.append(r9)
                r9 = 7
                r11 = 169(0xa9, float:2.37E-43)
                r12 = 326(0x146, float:4.57E-43)
                r13 = 0
                int[] r9 = new int[]{r12, r9, r11, r13}
                java.lang.Object[] r11 = new java.lang.Object[r6]
                java.lang.String r12 = "\u0000\u0001\u0000\u0001\u0000\u0000\u0000"
                k(r6, r12, r9, r11)
                r6 = r11[r13]
                java.lang.String r6 = (java.lang.String) r6
                r8.append(r6)
                java.lang.String r6 = r8.toString()
                java.io.BufferedInputStream r8 = new java.io.BufferedInputStream     // Catch:{ IOException -> 0x2646, all -> 0x2642 }
                java.io.FileInputStream r9 = new java.io.FileInputStream     // Catch:{ IOException -> 0x2646, all -> 0x2642 }
                r9.<init>(r6)     // Catch:{ IOException -> 0x2646, all -> 0x2642 }
                r8.<init>(r9)     // Catch:{ IOException -> 0x2646, all -> 0x2642 }
                r11 = 0
            L_0x25cb:
                int r6 = r8.read()     // Catch:{ IOException -> 0x25f3, all -> 0x25ef }
                r9 = -1
                if (r6 == r9) goto L_0x263c
                int r9 = f11563g
                r13 = 55
                r14 = r9 ^ 55
                r9 = r9 & r13
                r13 = 1
                int r9 = r9 << r13
                int r14 = r14 + r9
                int r9 = r14 % 128
                f11564h = r9
                r9 = 2
                int r14 = r14 % r9
                if (r14 == 0) goto L_0x25f5
                r9 = 5
                long r11 = r11 << r9
                long r13 = (long) r6
                long r11 = r11 / r13
                r13 = 1073741823(0x3fffffff, double:5.304989472E-315)
                long r11 = r11 / r13
                r6 = 1
            L_0x25ed:
                r9 = 1
                goto L_0x25ff
            L_0x25ef:
                r0 = move-exception
                r1 = r0
                r7 = r8
                goto L_0x2648
            L_0x25f3:
                goto L_0x264f
            L_0x25f5:
                r9 = 5
                long r11 = r11 << r9
                long r13 = (long) r6     // Catch:{ IOException -> 0x25f3, all -> 0x25ef }
                long r11 = r11 ^ r13
                r13 = 1073741823(0x3fffffff, double:5.304989472E-315)
                long r11 = r11 & r13
                r6 = 0
                goto L_0x25ed
            L_0x25ff:
                if (r6 >= r9) goto L_0x2604
                r9 = 86
                goto L_0x2606
            L_0x2604:
                r9 = 31
            L_0x2606:
                r13 = 31
                if (r9 == r13) goto L_0x25cb
                r13 = r1[r6]     // Catch:{ IOException -> 0x25f3, all -> 0x25ef }
                int r9 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
                if (r9 != 0) goto L_0x2613
                r9 = 68
                goto L_0x2615
            L_0x2613:
                r9 = 57
            L_0x2615:
                r13 = 57
                if (r9 == r13) goto L_0x2639
                int r9 = f11564h
                int r9 = r9 + 103
                int r9 = r9 % 128
                f11563g = r9
                r9 = 1
                r11 = r6 ^ 1
                r6 = r6 & r9
                int r6 = r6 << r9
                int r6 = r6 + r11
                r8.close()     // Catch:{ Exception -> 0x2637 }
                int r8 = f11563g
                r11 = r8 ^ 97
                r8 = r8 & 97
                int r8 = r8 << r9
                int r11 = r11 + r8
                int r11 = r11 % 128
                f11564h = r11
                goto L_0x2653
            L_0x2637:
                goto L_0x2653
            L_0x2639:
                r9 = 1
                int r6 = r6 + r9
                goto L_0x25ff
            L_0x263c:
                r8.close()     // Catch:{ Exception -> 0x2640 }
                goto L_0x2652
            L_0x2640:
                goto L_0x2652
            L_0x2642:
                r0 = move-exception
                r1 = r0
                r7 = 0
                goto L_0x2648
            L_0x2646:
                goto L_0x264e
            L_0x2648:
                if (r7 == 0) goto L_0x264d
                r7.close()     // Catch:{ Exception -> 0x264d }
            L_0x264d:
                throw r1
            L_0x264e:
                r8 = 0
            L_0x264f:
                if (r8 == 0) goto L_0x2652
                goto L_0x263c
            L_0x2652:
                r6 = 0
            L_0x2653:
                if (r6 == 0) goto L_0x2663
                int r1 = f11564h
                r2 = r1 & 119(0x77, float:1.67E-43)
                r1 = r1 | 119(0x77, float:1.67E-43)
                int r2 = r2 + r1
                int r2 = r2 % 128
                f11563g = r2
                r1 = 241(0xf1, float:3.38E-43)
                goto L_0x267a
            L_0x2663:
                r6 = 1
                r8 = r4 ^ 1
                r4 = r4 & r6
                int r4 = r4 << r6
                int r4 = r4 + r8
                goto L_0x254e
            L_0x266b:
                r1 = r2[r4]
                r1 = 0
                throw r1
            L_0x266f:
                r1 = 0
                goto L_0x267a
            L_0x2671:
                int r1 = f11564h
                int r1 = r1 + 107
                int r1 = r1 % 128
                f11563g = r1
                goto L_0x266f
            L_0x267a:
                if (r1 == 0) goto L_0x267f
                r2 = 45
                goto L_0x2680
            L_0x267f:
                r2 = 6
            L_0x2680:
                r3 = 45
                if (r2 == r3) goto L_0x3b9a
                r2 = 1
                long[] r1 = new long[r2]
                r3 = 472001035(0x1c222a0b, double:2.33199496E-315)
                r5 = 0
                r1[r5] = r3
                r3 = 48
                int r4 = android.text.TextUtils.indexOf(r7, r3, r5, r5)
                int r3 = -r4
                int r3 = ~r3
                int r3 = 125 - r3
                java.lang.Object[] r4 = new java.lang.Object[r2]
                java.lang.String r2 = ""
                r6 = 0
                l(r6, r6, r3, r2, r4)
                r2 = r4[r5]
                java.lang.String r2 = (java.lang.String) r2
                r3 = 4
                java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch:{ all -> 0x004b }
                r3 = 3
                r4[r3] = r1     // Catch:{ all -> 0x004b }
                r5 = 1073741823(0x3fffffff, double:5.304989472E-315)
                java.lang.Long r1 = java.lang.Long.valueOf(r5)     // Catch:{ all -> 0x004b }
                r3 = 2
                r4[r3] = r1     // Catch:{ all -> 0x004b }
                r1 = 5
                java.lang.Integer r3 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x004b }
                r1 = 1
                r4[r1] = r3     // Catch:{ all -> 0x004b }
                r1 = 0
                r4[r1] = r2     // Catch:{ all -> 0x004b }
                r2 = 1378049443(0x52235da3, float:1.75412658E11)
                java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x004b }
                if (r2 != 0) goto L_0x2717
                r3 = 48
                int r2 = android.text.TextUtils.indexOf(r7, r3)     // Catch:{ all -> 0x004b }
                r5 = 23
                int r44 = 23 - r2
                r2 = 0
                float r5 = android.util.TypedValue.complexToFraction(r1, r2, r2)     // Catch:{ all -> 0x004b }
                r6 = 34240(0x85c0, float:4.798E-41)
                int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
                int r6 = r6 - r5
                char r2 = (char) r6     // Catch:{ all -> 0x004b }
                int r5 = android.text.TextUtils.lastIndexOf(r7, r3, r1)     // Catch:{ all -> 0x004b }
                int r3 = r5 + 666
                byte r5 = (byte) r1     // Catch:{ all -> 0x004b }
                byte r6 = (byte) r5     // Catch:{ all -> 0x004b }
                r8 = 1
                int r9 = r6 + 1
                byte r9 = (byte) r9     // Catch:{ all -> 0x004b }
                java.lang.Object[] r11 = new java.lang.Object[r8]     // Catch:{ all -> 0x004b }
                i(r5, r6, r9, r11)     // Catch:{ all -> 0x004b }
                r5 = r11[r1]     // Catch:{ all -> 0x004b }
                r49 = r5
                java.lang.String r49 = (java.lang.String) r49     // Catch:{ all -> 0x004b }
                r5 = 4
                java.lang.Class[] r5 = new java.lang.Class[r5]     // Catch:{ all -> 0x004b }
                r5[r1] = r34     // Catch:{ all -> 0x004b }
                java.lang.Class r1 = java.lang.Integer.TYPE     // Catch:{ all -> 0x004b }
                r6 = 1
                r5[r6] = r1     // Catch:{ all -> 0x004b }
                java.lang.Class r1 = java.lang.Long.TYPE     // Catch:{ all -> 0x004b }
                r6 = 2
                r5[r6] = r1     // Catch:{ all -> 0x004b }
                java.lang.Class<long[]> r1 = long[].class
                r6 = 3
                r5[r6] = r1     // Catch:{ all -> 0x004b }
                r47 = -2101864051(0xffffffff82b8198d, float:-2.7051035E-37)
                r48 = 0
                r45 = r2
                r46 = r3
                r50 = r5
                java.lang.Object r2 = com.facetec.sdk.jf.c(r44, r45, r46, r47, r48, r49, r50)     // Catch:{ all -> 0x004b }
            L_0x2717:
                java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x004b }
                r1 = 0
                java.lang.Object r2 = r2.invoke(r1, r4)     // Catch:{ all -> 0x004b }
                java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x004b }
                long r1 = r2.longValue()     // Catch:{ all -> 0x004b }
                r3 = 1299708500(0x4d77fa54, float:2.60023616E8)
                long r3 = (long) r3
                long r5 = android.os.SystemClock.uptimeMillis()
                int r6 = (int) r5
                r5 = 471(0x1d7, float:6.6E-43)
                long r8 = (long) r5
                long r11 = r8 * r3
                long r8 = r8 * r1
                long r8 = r8 + r11
                r5 = -470(0xfffffffffffffe2a, float:NaN)
                long r11 = (long) r5
                long r13 = r3 | r1
                long r13 = r13 * r11
                long r13 = r13 + r8
                long r8 = r3 ^ r37
                long r18 = r1 ^ r37
                long r8 = r8 | r18
                long r8 = r8 ^ r37
                long r5 = (long) r6
                long r27 = r18 | r5
                long r27 = r27 ^ r37
                long r8 = r8 | r27
                long r27 = r5 ^ r37
                long r27 = r27 | r3
                long r1 = r27 | r1
                long r1 = r1 ^ r37
                long r8 = r8 | r1
                long r11 = r11 * r8
                long r11 = r11 + r13
                r8 = 470(0x1d6, float:6.59E-43)
                long r8 = (long) r8
                long r3 = r18 | r3
                long r3 = r3 | r5
                long r3 = r3 ^ r37
                long r1 = r1 | r3
                long r8 = r8 * r1
                long r8 = r8 + r11
                r1 = 48190776(0x2df5538, float:3.2815818E-37)
                long r1 = (long) r1
                long r8 = r8 + r1
                r1 = 32
                long r2 = r8 >> r1
                int r1 = (int) r2
                java.lang.Thread r2 = java.lang.Thread.currentThread()
                int r2 = r2.getPriority()
                r3 = -34930689(0xfffffffffdeaffff, float:-3.904607E37)
                r3 = r3 | r2
                int r3 = ~r3
                r4 = 1346379816(0x50402028, float:1.28933315E10)
                r3 = r3 | r4
                int r3 = r3 * 501
                r4 = 890398562(0x35126762, float:5.453968E-7)
                int r3 = r3 + r4
                int r2 = ~r2
                r4 = -34930689(0xfffffffffdeaffff, float:-3.904607E37)
                r2 = r2 | r4
                int r2 = ~r2
                int r2 = r2 * 501
                int r2 = r2 + r3
                r1 = r1 & r2
                int r2 = (int) r8
                java.lang.Runtime r3 = java.lang.Runtime.getRuntime()
                long r3 = r3.totalMemory()
                int r4 = (int) r3
                int r3 = ~r4
                r5 = -732363118(0xffffffffd4590692, float:-3.72847254E12)
                r5 = r5 | r3
                int r5 = ~r5
                r6 = 27566401(0x1a4a141, float:6.0475473E-38)
                r5 = r5 | r6
                int r5 = r5 * -108
                r6 = 940666847(0x38116fdf, float:3.4674882E-5)
                int r5 = r5 + r6
                r6 = 704863292(0x2a035c3c, float:1.1667138E-13)
                r6 = r6 | r4
                int r6 = ~r6
                r8 = 66576(0x10410, float:9.3293E-41)
                r6 = r6 | r8
                r9 = -704863293(0xffffffffd5fca3c3, float:-3.47225352E13)
                r3 = r3 | r9
                int r3 = ~r3
                r3 = r3 | r6
                r6 = 54
                int r3 = r3 * 54
                int r3 = r3 + r5
                r4 = r4 | r8
                int r4 = r4 * 54
                int r4 = r4 + r3
                r2 = r2 & r4
                r3 = r1 ^ r2
                r1 = r1 & r2
                r1 = r1 | r3
                if (r1 == 0) goto L_0x27d2
                int r1 = f11563g
                int r1 = r1 + 55
                int r1 = r1 % 128
                f11564h = r1
                r1 = 1
                goto L_0x27d3
            L_0x27d2:
                r1 = 0
            L_0x27d3:
                if (r1 == 0) goto L_0x2840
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
                r4 = 242(0xf2, float:3.39E-43)
                r3[r2] = r4
                r3 = 0
                r1[r2] = r3
                java.lang.Runtime r2 = java.lang.Runtime.getRuntime()
                long r2 = r2.freeMemory()
                int r3 = (int) r2
                r2 = -488063211(0xffffffffe2e8bf15, float:-2.1467068E21)
                r2 = r2 | r3
                int r2 = ~r2
                r4 = 219545698(0xd160062, float:4.622278E-31)
                r2 = r2 | r4
                int r2 = r2 * -566
                r4 = -37351133(0xfffffffffdc61123, float:-3.2909515E37)
                int r2 = r2 + r4
                r4 = -268517513(0xffffffffeffebf77, float:-1.5768132E29)
                r3 = r3 | r4
                int r3 = ~r3
                int r3 = r3 * 566
                int r3 = r3 + r2
                r2 = 16
                r4 = r3 ^ 16
                r2 = r2 & r3
                r3 = 1
                int r2 = r2 << r3
                int r4 = r4 + r2
                r2 = 745564202(0x2c70682a, float:3.4163874E-12)
                int r4 = r4 + r2
                r2 = 13
                int r2 = r4 << 13
                int r3 = ~r2
                r3 = r3 & r4
                int r4 = ~r4
                r2 = r2 & r4
                r2 = r2 | r3
                r3 = 17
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
            L_0x2840:
                r4 = 0
                r1 = -2135537705(0xffffffff80b647d7, float:-1.6739832E-38)
                java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x004b }
                if (r1 != 0) goto L_0x2883
                int r1 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x004b }
                r2 = 16
                int r1 = r1 >> r2
                r2 = 24
                int r44 = r1 + 24
                int r1 = android.graphics.ImageFormat.getBitsPerPixel(r4)     // Catch:{ all -> 0x004b }
                r2 = 1
                int r1 = r1 + r2
                char r1 = (char) r1     // Catch:{ all -> 0x004b }
                r5 = 0
                int r3 = android.widget.ExpandableListView.getPackedPositionGroup(r5)     // Catch:{ all -> 0x004b }
                int r3 = 1804 - r3
                byte r5 = (byte) r4     // Catch:{ all -> 0x004b }
                byte r6 = (byte) r5     // Catch:{ all -> 0x004b }
                byte r8 = (byte) r6     // Catch:{ all -> 0x004b }
                java.lang.Object[] r9 = new java.lang.Object[r2]     // Catch:{ all -> 0x004b }
                i(r5, r6, r8, r9)     // Catch:{ all -> 0x004b }
                r2 = r9[r4]     // Catch:{ all -> 0x004b }
                r49 = r2
                java.lang.String r49 = (java.lang.String) r49     // Catch:{ all -> 0x004b }
                java.lang.Class[] r2 = new java.lang.Class[r4]     // Catch:{ all -> 0x004b }
                r47 = 1345127417(0x502d03f9, float:1.16108749E10)
                r48 = 0
                r45 = r1
                r46 = r3
                r50 = r2
                java.lang.Object r1 = com.facetec.sdk.jf.c(r44, r45, r46, r47, r48, r49, r50)     // Catch:{ all -> 0x004b }
            L_0x2883:
                java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x004b }
                r2 = 0
                java.lang.Object r1 = r1.invoke(r2, r2)     // Catch:{ all -> 0x004b }
                java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x004b }
                long r1 = r1.longValue()     // Catch:{ all -> 0x004b }
                r3 = 158801440(0x9771e20, float:2.9745708E-33)
                long r3 = (long) r3
                java.lang.Runtime r5 = java.lang.Runtime.getRuntime()
                long r5 = r5.maxMemory()
                int r6 = (int) r5
                r5 = -300(0xfffffffffffffed4, float:NaN)
                long r8 = (long) r5
                long r8 = r8 * r3
                long r11 = r40 * r1
                long r11 = r11 + r8
                long r8 = r3 | r1
                long r5 = (long) r6
                long r8 = r8 | r5
                long r8 = r8 ^ r37
                long r8 = r8 * r35
                long r8 = r8 + r11
                long r1 = r1 ^ r37
                long r11 = r1 | r5
                long r11 = r11 ^ r37
                long r13 = r5 ^ r37
                long r13 = r13 | r3
                long r13 = r13 ^ r37
                long r11 = r11 | r13
                long r11 = r11 * r35
                long r11 = r11 + r8
                long r3 = r3 ^ r37
                long r3 = r3 | r5
                long r3 = r3 ^ r37
                long r1 = r1 | r3
                long r1 = r1 * r42
                long r1 = r1 + r11
                r3 = 1799506427(0x6b4249fb, float:2.3488097E26)
                long r3 = (long) r3
                long r1 = r1 + r3
                r3 = 32
                long r4 = r1 >> r3
                int r3 = (int) r4
                int r4 = android.support.v4.media.session.h.h()
                r5 = 906263607(0x36047c37, float:1.9741835E-6)
                r5 = r5 | r4
                int r5 = ~r5
                int r6 = ~r4
                r8 = -1951477278(0xffffffff8baed1e2, float:-6.733816E-32)
                r8 = r8 | r6
                int r8 = ~r8
                r5 = r5 | r8
                r8 = -906263608(0xffffffffc9fb83c8, float:-2060409.0)
                r8 = r8 | r6
                int r8 = ~r8
                r5 = r5 | r8
                int r5 = r5 * -516
                r9 = -398399166(0xffffffffe840e942, float:-3.6439888E24)
                int r5 = r5 + r9
                r9 = 1985314367(0x76557e3f, float:1.0825389E33)
                r4 = r4 | r9
                int r4 = ~r4
                r9 = -33837091(0xfffffffffdfbafdd, float:-4.181867E37)
                r6 = r6 | r9
                int r6 = ~r6
                r4 = r4 | r6
                int r4 = r4 * 516
                int r4 = r4 + r5
                r5 = 33837090(0x2045022, float:9.720825E-38)
                r5 = r5 | r8
                int r5 = r5 * 516
                int r5 = r5 + r4
                r3 = r3 & r5
                int r2 = (int) r1
                java.lang.Runtime r1 = java.lang.Runtime.getRuntime()
                long r4 = r1.freeMemory()
                int r1 = (int) r4
                int r4 = ~r1
                r5 = -178826241(0xfffffffff55753ff, float:-2.729608E32)
                r5 = r5 | r4
                int r5 = ~r5
                r6 = 1794882987(0x6afbbdab, float:1.5216803E26)
                r6 = r6 | r1
                int r6 = ~r6
                r5 = r5 | r6
                r6 = -4098(0xffffffffffffeffe, float:NaN)
                r6 = r6 | r1
                int r6 = ~r6
                r5 = r5 | r6
                int r5 = r5 * 765
                r6 = -2137818800(0xffffffff80937950, float:-1.3543337E-38)
                int r5 = r5 + r6
                r6 = 1616056747(0x605311ab, float:6.08365E19)
                r8 = r6 | r4
                int r8 = ~r8
                r9 = 178826240(0xaa8ac00, float:1.6242511E-32)
                r8 = r8 | r9
                int r8 = r8 * 1530
                int r8 = r8 + r5
                r1 = r1 | r6
                int r1 = ~r1
                r4 = r4 | -4098(0xffffffffffffeffe, float:NaN)
                int r4 = ~r4
                r1 = r1 | r4
                int r1 = r1 * 765
                int r1 = r1 + r8
                r1 = r1 & r2
                r1 = r1 | r3
                if (r1 == 0) goto L_0x2942
                r1 = 55
                r6 = 55
                goto L_0x2946
            L_0x2942:
                r6 = 72
                r1 = 55
            L_0x2946:
                if (r6 == r1) goto L_0x294a
                r1 = 0
                goto L_0x294b
            L_0x294a:
                r1 = 1
            L_0x294b:
                if (r1 == 0) goto L_0x2950
                r1 = 52
                goto L_0x2952
            L_0x2950:
                r1 = 34
            L_0x2952:
                r2 = 34
                if (r1 == r2) goto L_0x2a09
                r1 = 4
                java.lang.Object[] r2 = new java.lang.Object[r1]
                r1 = 1
                int[] r3 = new int[r1]
                r2[r1] = r3
                int[] r3 = new int[r1]
                r4 = 2
                r2[r4] = r3
                int[] r4 = new int[r1]
                r1 = 3
                r2[r1] = r4
                int[] r4 = (int[]) r4
                r1 = 0
                r4[r1] = r1
                int[] r3 = (int[]) r3
                r4 = 264(0x108, float:3.7E-43)
                r3[r1] = r4
                r3 = 0
                r2[r1] = r3
                java.lang.Thread r1 = java.lang.Thread.currentThread()
                int r1 = r1.getPriority()
                int r3 = ~r1
                r4 = -16039100(0xffffffffff0b4344, float:-1.8511195E38)
                r5 = r3 | r4
                int r5 = ~r5
                r6 = 269874483(0x1015f533, float:2.9573963E-29)
                r5 = r5 | r6
                int r5 = r5 * -1042
                r6 = -1109043234(0xffffffffbde557de, float:-0.111984)
                int r5 = r5 + r6
                r4 = r4 | r1
                int r4 = r4 * 521
                int r4 = r4 + r5
                r5 = -269874484(0xffffffffefea0acc, float:-1.4486509E29)
                r1 = r1 | r5
                int r1 = ~r1
                r5 = 268517632(0x10014100, float:2.5490838E-29)
                r1 = r1 | r5
                r5 = -14682249(0xffffffffff1ff777, float:-2.1263216E38)
                r3 = r3 | r5
                int r3 = ~r3
                r1 = r1 | r3
                int r1 = r1 * 521
                int r1 = r1 + r4
                int r3 = com.facetec.sdk.aq.c.c()
                int r4 = r1 * -282
                r5 = 4544(0x11c0, float:6.368E-42)
                r6 = r5 ^ r4
                r4 = r4 & r5
                r5 = 1
                int r4 = r4 << r5
                int r6 = r6 + r4
                r4 = -17
                r5 = r4 | r1
                int r5 = ~r5
                r8 = r4 ^ r3
                r9 = r4 & r3
                r4 = r8 | r9
                int r4 = ~r4
                r8 = r5 ^ r4
                r4 = r4 & r5
                r4 = r4 | r8
                int r4 = r4 * -283
                int r4 = ~r4
                int r6 = r6 - r4
                r4 = 1
                int r6 = r6 - r4
                int r4 = ~r1
                r5 = 16
                r8 = r4 ^ 16
                r4 = r4 & r5
                r4 = r4 | r8
                int r4 = ~r4
                int r4 = r4 * 283
                int r4 = -r4
                int r4 = -r4
                r5 = r6 & r4
                r4 = r4 | r6
                int r5 = r5 + r4
                int r1 = ~r1
                r4 = -17
                r1 = r1 | r4
                r1 = r1 | r3
                int r1 = ~r1
                int r1 = r1 * 283
                int r1 = -r1
                int r1 = -r1
                int r1 = ~r1
                int r5 = r5 - r1
                r1 = -745564201(0xffffffffd38f97d7, float:-1.23345555E12)
                int r5 = r5 - r1
                r1 = 13
                int r3 = r5 << 13
                r1 = r5 ^ r3
                r3 = 17
                int r4 = r1 >>> 17
                r1 = r1 ^ r4
                r3 = 5
                int r4 = r1 << 5
                r3 = r1 & r4
                int r3 = ~r3
                r1 = r1 | r4
                r1 = r1 & r3
                r3 = 1
                r4 = r2[r3]
                int[] r4 = (int[]) r4
                r3 = 0
                r4[r3] = r1
            L_0x2a04:
                r3 = r2
                r1 = 3
                r2 = 0
                goto L_0x30c0
            L_0x2a09:
                r3 = 0
                r1 = -49596118(0xfffffffffd0b392a, float:-1.1566219E37)
                java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x004b }
                if (r1 != 0) goto L_0x2a4c
                int r1 = android.view.View.combineMeasuredStates(r3, r3)     // Catch:{ all -> 0x004b }
                r2 = 24
                int r40 = r1 + 24
                int r1 = android.view.MotionEvent.axisFromString(r7)     // Catch:{ all -> 0x004b }
                r2 = -1
                int r5 = -1 - r1
                char r1 = (char) r5     // Catch:{ all -> 0x004b }
                int r2 = android.view.View.MeasureSpec.getMode(r3)     // Catch:{ all -> 0x004b }
                int r2 = r2 + 855
                byte r4 = (byte) r3     // Catch:{ all -> 0x004b }
                byte r5 = (byte) r4     // Catch:{ all -> 0x004b }
                byte[] r6 = $$a     // Catch:{ all -> 0x004b }
                int r6 = r6.length     // Catch:{ all -> 0x004b }
                byte r6 = (byte) r6     // Catch:{ all -> 0x004b }
                r8 = 1
                java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x004b }
                i(r4, r5, r6, r9)     // Catch:{ all -> 0x004b }
                r4 = r9[r3]     // Catch:{ all -> 0x004b }
                r45 = r4
                java.lang.String r45 = (java.lang.String) r45     // Catch:{ all -> 0x004b }
                java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch:{ all -> 0x004b }
                r43 = 764443908(0x2d907d04, float:1.6426423E-11)
                r44 = 0
                r41 = r1
                r42 = r2
                r46 = r4
                java.lang.Object r1 = com.facetec.sdk.jf.c(r40, r41, r42, r43, r44, r45, r46)     // Catch:{ all -> 0x004b }
            L_0x2a4c:
                java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x004b }
                r2 = 0
                java.lang.Object r1 = r1.invoke(r2, r2)     // Catch:{ all -> 0x004b }
                java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x004b }
                long r1 = r1.longValue()     // Catch:{ all -> 0x004b }
                r3 = -342266511(0xffffffffeb996d71, float:-3.7096495E26)
                long r3 = (long) r3
                java.lang.Runtime r5 = java.lang.Runtime.getRuntime()
                long r5 = r5.maxMemory()
                int r6 = (int) r5
                r5 = 367(0x16f, float:5.14E-43)
                long r8 = (long) r5
                long r11 = r8 * r3
                long r8 = r8 * r1
                long r8 = r8 + r11
                r5 = -366(0xfffffffffffffe92, float:NaN)
                long r11 = (long) r5
                long r13 = r3 | r1
                long r13 = r13 * r11
                long r13 = r13 + r8
                long r8 = r1 ^ r37
                long r5 = (long) r6
                long r18 = r8 | r5
                long r18 = r18 ^ r37
                long r18 = r3 | r18
                long r11 = r11 * r18
                long r11 = r11 + r13
                r13 = 366(0x16e, float:5.13E-43)
                long r13 = (long) r13
                long r18 = r3 ^ r37
                long r1 = r18 | r1
                long r1 = r1 ^ r37
                long r3 = r3 | r8
                long r3 = r3 | r5
                long r3 = r3 ^ r37
                long r1 = r1 | r3
                long r13 = r13 * r1
                long r13 = r13 + r11
                r1 = 2146335877(0x7fee7c85, float:NaN)
                long r1 = (long) r1
                long r13 = r13 + r1
                r1 = 32
                long r2 = r13 >> r1
                int r1 = (int) r2
                long r2 = android.os.Process.getElapsedCpuTime()
                int r3 = (int) r2
                int r2 = ~r3
                r4 = 1200649524(0x47907534, float:73962.41)
                r5 = r4 | r2
                int r5 = ~r5
                r6 = 541392896(0x20450000, float:1.6686549E-19)
                r5 = r5 | r6
                int r5 = r5 * 98
                r6 = -751302493(0xffffffffd33808a3, float:-7.9041888E11)
                int r5 = r5 + r6
                r6 = 1657091360(0x62c53520, float:1.8189183E21)
                r2 = r2 | r6
                int r2 = ~r2
                r2 = r2 | r4
                r6 = -1657091361(0xffffffff9d3acadf, float:-2.4721777E-21)
                r6 = r6 | r3
                int r6 = ~r6
                r2 = r2 | r6
                int r2 = r2 * -49
                int r2 = r2 + r5
                r3 = r3 | r4
                int r3 = ~r3
                r4 = 1115698464(0x42803520, float:64.10376)
                r3 = r3 | r4
                int r3 = r3 * 49
                int r3 = r3 + r2
                r1 = r1 & r3
                int r2 = (int) r13
                java.lang.Thread r3 = java.lang.Thread.currentThread()
                long r3 = r3.getId()
                int r4 = (int) r3
                int r3 = ~r4
                r5 = 1221561949(0x48cf8e5d, float:425074.9)
                r5 = r5 | r3
                int r5 = ~r5
                int r5 = r5 * -560
                r6 = -1179947675(0xffffffffb9ab6d65, float:-3.2697167E-4)
                int r5 = r5 + r6
                r6 = -553652641(0xffffffffdeffee5f, float:-9.220891E18)
                r4 = r4 | r6
                int r4 = ~r4
                int r4 = r4 * -560
                int r4 = r4 + r5
                r5 = 1636178936(0x61861bf8, float:3.092349E20)
                r3 = r3 | r5
                int r3 = ~r3
                r5 = 139035653(0x8498405, float:6.0641426E-34)
                r3 = r3 | r5
                int r3 = r3 * 560
                int r3 = r3 + r4
                r2 = r2 & r3
                r3 = r1 ^ r2
                r1 = r1 & r2
                r1 = r1 | r3
                if (r1 == 0) goto L_0x2b0c
                int r1 = f11563g
                r2 = r1 | 81
                r3 = 1
                int r2 = r2 << r3
                r1 = r1 ^ 81
                int r2 = r2 - r1
                int r2 = r2 % 128
                f11564h = r2
                r1 = 281(0x119, float:3.94E-43)
                goto L_0x2b0d
            L_0x2b0c:
                r1 = 0
            L_0x2b0d:
                if (r1 == 0) goto L_0x2b11
                r2 = 0
                goto L_0x2b12
            L_0x2b11:
                r2 = 1
            L_0x2b12:
                if (r2 == 0) goto L_0x3047
                r1 = 651076159(0x26cea23f, float:1.4338098E-15)
                java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x004b }
                if (r1 != 0) goto L_0x2b5b
                r2 = 48
                int r1 = android.text.TextUtils.lastIndexOf(r7, r2)     // Catch:{ all -> 0x004b }
                r2 = 24
                int r40 = r1 + 24
                int r1 = android.text.TextUtils.indexOf(r7, r7)     // Catch:{ all -> 0x004b }
                int r1 = r1 + 32492
                char r1 = (char) r1     // Catch:{ all -> 0x004b }
                int r2 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x004b }
                r3 = 16
                int r2 = r2 >> r3
                int r2 = 2042 - r2
                r3 = 0
                byte r4 = (byte) r3     // Catch:{ all -> 0x004b }
                byte r5 = (byte) r4     // Catch:{ all -> 0x004b }
                byte[] r6 = $$a     // Catch:{ all -> 0x004b }
                int r6 = r6.length     // Catch:{ all -> 0x004b }
                byte r6 = (byte) r6     // Catch:{ all -> 0x004b }
                r8 = 1
                java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x004b }
                i(r4, r5, r6, r9)     // Catch:{ all -> 0x004b }
                r4 = r9[r3]     // Catch:{ all -> 0x004b }
                r45 = r4
                java.lang.String r45 = (java.lang.String) r45     // Catch:{ all -> 0x004b }
                java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch:{ all -> 0x004b }
                r43 = -162142703(0xfffffffff655e611, float:-1.08459525E33)
                r44 = 0
                r41 = r1
                r42 = r2
                r46 = r4
                java.lang.Object r1 = com.facetec.sdk.jf.c(r40, r41, r42, r43, r44, r45, r46)     // Catch:{ all -> 0x004b }
            L_0x2b5b:
                java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x004b }
                r2 = 0
                java.lang.Object r1 = r1.invoke(r2, r2)     // Catch:{ all -> 0x004b }
                java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x004b }
                long r1 = r1.longValue()     // Catch:{ all -> 0x004b }
                r3 = 170058611(0xa22e373, float:7.842795E-33)
                long r3 = (long) r3
                int r5 = android.os.Process.myTid()
                r6 = 495(0x1ef, float:6.94E-43)
                long r8 = (long) r6
                long r8 = r8 * r3
                r6 = -493(0xfffffffffffffe13, float:NaN)
                long r11 = (long) r6
                long r11 = r11 * r1
                long r11 = r11 + r8
                r6 = -988(0xfffffffffffffc24, float:NaN)
                long r8 = (long) r6
                long r13 = r1 ^ r37
                long r18 = r3 | r13
                long r8 = r8 * r18
                long r8 = r8 + r11
                r6 = 494(0x1ee, float:6.92E-43)
                long r11 = (long) r6
                long r18 = r3 ^ r37
                long r27 = r1 | r18
                long r5 = (long) r5
                long r5 = r5 ^ r37
                long r27 = r27 | r5
                long r27 = r27 * r11
                long r27 = r27 + r8
                long r8 = r18 | r13
                long r8 = r8 ^ r37
                long r5 = r5 | r1
                long r5 = r5 ^ r37
                long r5 = r5 | r8
                long r1 = r1 | r3
                long r1 = r1 ^ r37
                long r1 = r1 | r5
                long r11 = r11 * r1
                long r11 = r11 + r27
                r1 = 637995797(0x26070b15, float:4.6852553E-16)
                long r1 = (long) r1
                long r11 = r11 + r1
                r1 = 32
                long r2 = r11 >> r1
                int r1 = (int) r2
                r2 = 237921601(0xe2e6541, float:2.1495908E-30)
                int r2 = android.support.v4.media.session.h.i(r2)
                r3 = -2134976797(0xffffffff80bed6e3, float:-1.7525831E-38)
                r4 = r3 | r2
                int r4 = ~r4
                r5 = -1456994926(0xffffffffa9280592, float:-3.7308325E-14)
                r4 = r4 | r5
                int r4 = r4 * 398
                r5 = 1139589386(0x43ecc10a, float:473.50812)
                int r4 = r4 + r5
                int r2 = ~r2
                r2 = r2 | r3
                int r2 = ~r2
                r3 = -1456994926(0xffffffffa9280592, float:-3.7308325E-14)
                r2 = r2 | r3
                int r2 = r2 * 398
                int r2 = r2 + r4
                r1 = r1 & r2
                int r2 = (int) r11
                java.lang.Runtime r3 = java.lang.Runtime.getRuntime()
                long r3 = r3.totalMemory()
                int r4 = (int) r3
                r3 = 1661428156(0x630761bc, float:2.497353E21)
                r3 = r3 | r4
                int r3 = ~r3
                r5 = 71829505(0x4480801, float:2.3513562E-36)
                r3 = r3 | r5
                int r3 = r3 * -140
                r5 = 364432067(0x15b8cac3, float:7.463691E-26)
                int r3 = r3 + r5
                r5 = 1733257661(0x674f69bd, float:9.794804E23)
                r5 = r5 | r4
                int r5 = ~r5
                int r5 = r5 * 70
                int r5 = r5 + r3
                r3 = 1196312729(0x474e4899, float:52808.598)
                r3 = r3 | r4
                int r3 = ~r3
                r4 = 608774437(0x24492925, float:4.3619778E-17)
                r3 = r3 | r4
                int r3 = r3 * 70
                int r3 = r3 + r5
                r2 = r2 & r3
                r3 = r1 ^ r2
                r1 = r1 & r2
                r1 = r1 | r3
                if (r1 == 0) goto L_0x2c08
                r1 = 68
                goto L_0x2c0a
            L_0x2c08:
                r1 = 59
            L_0x2c0a:
                r2 = 59
                if (r1 == r2) goto L_0x2c89
                r1 = 4
                java.lang.Object[] r2 = new java.lang.Object[r1]
                r1 = 1
                int[] r3 = new int[r1]
                r2[r1] = r3
                int[] r3 = new int[r1]
                r4 = 2
                r2[r4] = r3
                int[] r4 = new int[r1]
                r1 = 3
                r2[r1] = r4
                int[] r4 = (int[]) r4
                r1 = 0
                r4[r1] = r1
                int[] r3 = (int[]) r3
                r4 = 268(0x10c, float:3.76E-43)
                r3[r1] = r4
                r3 = 0
                r2[r1] = r3
                long r3 = android.os.SystemClock.elapsedRealtime()
                int r1 = (int) r3
                int r3 = ~r1
                r4 = -601424134(0xffffffffdc26fefa, float:-1.88020783E17)
                r4 = r4 | r3
                int r4 = ~r4
                r5 = 9502725(0x910005, float:1.3316154E-38)
                r4 = r4 | r5
                r5 = 939510157(0x37ffc98d, float:3.0492223E-5)
                r1 = r1 | r5
                int r1 = ~r1
                r4 = r4 | r1
                int r4 = r4 * -713
                r5 = -1704811806(0xffffffff9a62a2e2, float:-4.686728E-23)
                int r4 = r4 + r5
                int r1 = r1 * 1426
                int r1 = r1 + r4
                r4 = 347588749(0x14b7c88d, float:1.8557381E-26)
                r3 = r3 | r4
                int r3 = ~r3
                int r3 = r3 * 713
                int r3 = r3 + r1
                r1 = 16
                r4 = r3 & 16
                r3 = r3 | r1
                int r4 = r4 + r3
                int r1 = -r4
                int r1 = -r1
                r3 = 745564202(0x2c70682a, float:3.4163874E-12)
                r4 = r1 | r3
                r5 = 1
                int r4 = r4 << r5
                r1 = r1 ^ r3
                int r4 = r4 - r1
                r1 = 13
                int r3 = r4 << 13
                int r1 = ~r3
                r1 = r1 & r4
                int r4 = ~r4
                r3 = r3 & r4
                r1 = r1 | r3
                r3 = 17
                int r4 = r1 >>> 17
                int r3 = ~r4
                r3 = r3 & r1
                int r1 = ~r1
                r1 = r1 & r4
                r1 = r1 | r3
                r3 = 5
                int r4 = r1 << 5
                int r3 = ~r4
                r3 = r3 & r1
                int r1 = ~r1
                r1 = r1 & r4
                r1 = r1 | r3
                r3 = 1
                r4 = r2[r3]
                int[] r4 = (int[]) r4
                r3 = 0
                r4[r3] = r1
                goto L_0x2a04
            L_0x2c89:
                r1 = 651075198(0x26ce9e7e, float:1.4337081E-15)
                java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x004b }
                if (r1 != 0) goto L_0x2cce
                int r1 = android.text.TextUtils.getTrimmedLength(r7)     // Catch:{ all -> 0x004b }
                r2 = 23
                int r40 = r1 + 23
                int r1 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x004b }
                r2 = 16
                int r1 = r1 >> r2
                int r1 = 32492 - r1
                char r1 = (char) r1     // Catch:{ all -> 0x004b }
                r2 = 0
                int r3 = android.text.TextUtils.getOffsetAfter(r7, r2)     // Catch:{ all -> 0x004b }
                int r3 = r3 + 2042
                byte r4 = (byte) r2     // Catch:{ all -> 0x004b }
                byte r5 = (byte) r4     // Catch:{ all -> 0x004b }
                r6 = 3
                int r8 = r5 + 3
                byte r6 = (byte) r8     // Catch:{ all -> 0x004b }
                r8 = 1
                java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x004b }
                i(r4, r5, r6, r9)     // Catch:{ all -> 0x004b }
                r4 = r9[r2]     // Catch:{ all -> 0x004b }
                r45 = r4
                java.lang.String r45 = (java.lang.String) r45     // Catch:{ all -> 0x004b }
                java.lang.Class[] r4 = new java.lang.Class[r2]     // Catch:{ all -> 0x004b }
                r43 = -162145712(0xfffffffff655da50, float:-1.0843624E33)
                r44 = 0
                r41 = r1
                r42 = r3
                r46 = r4
                java.lang.Object r1 = com.facetec.sdk.jf.c(r40, r41, r42, r43, r44, r45, r46)     // Catch:{ all -> 0x004b }
            L_0x2cce:
                java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x004b }
                r2 = 0
                java.lang.Object r1 = r1.invoke(r2, r2)     // Catch:{ all -> 0x004b }
                java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x004b }
                long r1 = r1.longValue()     // Catch:{ all -> 0x004b }
                r3 = -518735267(0xffffffffe114ba5d, float:-1.7147169E20)
                long r3 = (long) r3
                r5 = 667762913(0x27cd40e1, float:5.696927E-15)
                int r5 = android.support.v4.media.session.h.i(r5)
                r6 = -129(0xffffffffffffff7f, float:NaN)
                long r8 = (long) r6
                long r8 = r8 * r3
                r6 = 131(0x83, float:1.84E-43)
                long r11 = (long) r6
                long r11 = r11 * r1
                long r11 = r11 + r8
                r6 = 130(0x82, float:1.82E-43)
                long r8 = (long) r6
                long r13 = r1 ^ r37
                long r5 = (long) r5
                long r18 = r5 ^ r37
                long r18 = r13 | r18
                long r18 = r18 | r3
                long r18 = r18 ^ r37
                long r18 = r18 * r8
                long r18 = r18 + r11
                r11 = -260(0xfffffffffffffefc, float:NaN)
                long r11 = (long) r11
                long r13 = r13 | r3
                long r27 = r13 ^ r37
                long r11 = r11 * r27
                long r11 = r11 + r18
                long r3 = r3 ^ r37
                long r1 = r1 | r3
                long r1 = r1 ^ r37
                long r3 = r13 | r5
                long r3 = r3 ^ r37
                long r1 = r1 | r3
                long r8 = r8 * r1
                long r8 = r8 + r11
                r1 = 1311481432(0x4e2b9e58, float:7.1982029E8)
                long r1 = (long) r1
                long r8 = r8 + r1
                r1 = 32
                long r2 = r8 >> r1
                int r1 = (int) r2
                java.lang.Thread r2 = java.lang.Thread.currentThread()
                int r2 = r2.getPriority()
                int r3 = ~r2
                r4 = 1707621496(0x65c83c78, float:1.1819859E23)
                r4 = r4 | r3
                int r4 = ~r4
                r5 = -1149774937(0xffffffffbb77d3a7, float:-0.0037815364)
                r5 = r5 | r2
                int r5 = ~r5
                r4 = r4 | r5
                int r4 = r4 * -831
                r5 = 2009442630(0x77c5a946, float:8.018092E33)
                int r4 = r4 + r5
                r5 = -344453(0xfffffffffffabe7b, float:NaN)
                r5 = r5 | r2
                int r5 = ~r5
                int r5 = r5 * -1662
                int r5 = r5 + r4
                r4 = 1150119388(0x448d6ddc, float:1131.4331)
                r3 = r3 | r4
                int r3 = ~r3
                r4 = -1150119389(0xffffffffbb729223, float:-0.0037013374)
                r4 = r4 | r2
                int r4 = ~r4
                r3 = r3 | r4
                r4 = -1707621497(0xffffffff9a37c387, float:-3.800146E-23)
                r2 = r2 | r4
                int r2 = ~r2
                r2 = r2 | r3
                int r2 = r2 * 831
                int r2 = r2 + r5
                r1 = r1 & r2
                int r2 = (int) r8
                java.lang.Runtime r3 = java.lang.Runtime.getRuntime()
                long r3 = r3.maxMemory()
                int r4 = (int) r3
                int r3 = ~r4
                r5 = 133981043(0x7fc6373, float:3.7975197E-34)
                r5 = r5 | r3
                int r5 = ~r5
                r6 = 1208061956(0x48019004, float:132672.06)
                r5 = r5 | r6
                r6 = -1303245367(0xffffffffb2520dc9, float:-1.2226743E-8)
                r3 = r3 | r6
                int r3 = ~r3
                r3 = r3 | r5
                int r3 = r3 * -397
                r5 = 339982472(0x1443b888, float:9.8813765E-27)
                int r3 = r3 + r5
                r5 = 1246859589(0x4a519145, float:3433553.2)
                r4 = r4 | r5
                int r4 = r4 * 397
                int r4 = r4 + r3
                r2 = r2 & r4
                r3 = r1 ^ r2
                r1 = r1 & r2
                r1 = r1 | r3
                if (r1 == 0) goto L_0x2e3a
                r1 = 4
                java.lang.Object[] r2 = new java.lang.Object[r1]
                r1 = 1
                int[] r3 = new int[r1]
                r2[r1] = r3
                int[] r3 = new int[r1]
                r4 = 2
                r2[r4] = r3
                int[] r4 = new int[r1]
                r1 = 3
                r2[r1] = r4
                int[] r4 = (int[]) r4
                r1 = 0
                r4[r1] = r1
                int[] r3 = (int[]) r3
                r4 = 266(0x10a, float:3.73E-43)
                r3[r1] = r4
                r3 = 0
                r2[r1] = r3
                java.lang.Thread r1 = java.lang.Thread.currentThread()
                int r1 = r1.getPriority()
                int r3 = ~r1
                r4 = -189151262(0xfffffffff4b9c7e2, float:-1.1775257E32)
                r4 = r4 | r3
                int r4 = ~r4
                r5 = 134494213(0x8043805, float:3.9788156E-34)
                r4 = r4 | r5
                r5 = 64684122(0x3db005a, float:1.2871744E-36)
                r3 = r3 | r5
                int r3 = ~r3
                r3 = r3 | r4
                int r3 = r3 * -397
                r4 = 568054301(0x21dbd21d, float:1.4895634E-18)
                int r3 = r3 + r4
                r4 = 144521287(0x89d3847, float:9.4623245E-34)
                r1 = r1 | r4
                int r1 = r1 * 397
                int r1 = r1 + r3
                r3 = 16
                r4 = r1 ^ 16
                r1 = r1 & r3
                r3 = 1
                int r1 = r1 << r3
                int r4 = r4 + r1
                int r1 = com.facetec.sdk.gd.AnonymousClass7.b()
                int r3 = r4 * -665
                r5 = 89659700(0x5581934, float:1.01609E-35)
                int r3 = r3 - r5
                int r5 = ~r4
                int r6 = r5 * -333
                int r6 = r6 + r3
                int r3 = ~r4
                int r4 = ~r1
                r8 = r3 ^ r4
                r3 = r3 & r4
                r3 = r3 | r8
                int r3 = ~r3
                r4 = 745564202(0x2c70682a, float:3.4163874E-12)
                r8 = r1 | r4
                int r4 = ~r8
                r8 = r3 ^ r4
                r3 = r3 & r4
                r3 = r3 | r8
                int r3 = r3 * 333
                int r3 = -r3
                int r3 = -r3
                int r3 = ~r3
                int r6 = r6 - r3
                r3 = 1
                int r6 = r6 - r3
                r3 = r5 ^ r1
                r4 = r5 & r1
                r3 = r3 | r4
                int r3 = ~r3
                int r1 = ~r1
                r4 = 745564202(0x2c70682a, float:3.4163874E-12)
                r5 = r1 ^ r4
                r1 = r1 & r4
                r1 = r1 | r5
                int r1 = ~r1
                r4 = r3 ^ r1
                r1 = r1 & r3
                r1 = r1 | r4
                int r1 = r1 * 333
                r3 = r6 & r1
                r1 = r1 | r6
                int r3 = r3 + r1
                r1 = 13
                int r4 = r3 << 13
                int r1 = ~r4
                r1 = r1 & r3
                int r3 = ~r3
                r3 = r3 & r4
                r1 = r1 | r3
                r3 = 17
                int r4 = r1 >>> 17
                r3 = r1 & r4
                int r3 = ~r3
                r1 = r1 | r4
                r1 = r1 & r3
                r3 = 5
                int r4 = r1 << 5
                int r3 = ~r4
                r3 = r3 & r1
                int r1 = ~r1
                r1 = r1 & r4
                r1 = r1 | r3
                r3 = 1
                r4 = r2[r3]
                int[] r4 = (int[]) r4
                r3 = 0
                r4[r3] = r1
                goto L_0x2a04
            L_0x2e3a:
                r3 = 0
                r1 = -2136815869(0xffffffff80a2c703, float:-1.4948742E-38)
                java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x004b }
                if (r1 != 0) goto L_0x2e80
                int r1 = android.graphics.Color.argb(r3, r3, r3, r3)     // Catch:{ all -> 0x004b }
                r2 = 24
                int r40 = 24 - r1
                int r1 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x004b }
                byte r1 = (byte) r1     // Catch:{ all -> 0x004b }
                r2 = 41502(0xa21e, float:5.8157E-41)
                int r1 = r1 + r2
                char r1 = (char) r1     // Catch:{ all -> 0x004b }
                int r2 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x004b }
                r3 = 16
                int r2 = r2 >> r3
                int r2 = r2 + 1394
                r3 = 0
                byte r4 = (byte) r3     // Catch:{ all -> 0x004b }
                byte r5 = (byte) r4     // Catch:{ all -> 0x004b }
                byte r6 = (byte) r5     // Catch:{ all -> 0x004b }
                r8 = 1
                java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x004b }
                i(r4, r5, r6, r9)     // Catch:{ all -> 0x004b }
                r4 = r9[r3]     // Catch:{ all -> 0x004b }
                r45 = r4
                java.lang.String r45 = (java.lang.String) r45     // Catch:{ all -> 0x004b }
                java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch:{ all -> 0x004b }
                r43 = 1345946413(0x5039832d, float:1.24495268E10)
                r44 = 0
                r41 = r1
                r42 = r2
                r46 = r4
                java.lang.Object r1 = com.facetec.sdk.jf.c(r40, r41, r42, r43, r44, r45, r46)     // Catch:{ all -> 0x004b }
            L_0x2e80:
                java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x004b }
                r2 = 0
                java.lang.Object r1 = r1.invoke(r2, r2)     // Catch:{ all -> 0x004b }
                java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x004b }
                long r1 = r1.longValue()     // Catch:{ all -> 0x004b }
                r3 = 18805605(0x11ef365, float:2.9194644E-38)
                long r3 = (long) r3
                int r5 = android.os.Process.myUid()
                r6 = -1529(0xfffffffffffffa07, float:NaN)
                long r8 = (long) r6
                long r8 = r8 * r3
                r6 = -764(0xfffffffffffffd04, float:NaN)
                long r11 = (long) r6
                long r11 = r11 * r1
                long r11 = r11 + r8
                r6 = 765(0x2fd, float:1.072E-42)
                long r8 = (long) r6
                long r13 = r3 ^ r37
                long r18 = r1 ^ r37
                long r27 = r13 | r18
                long r5 = (long) r5
                long r35 = r5 ^ r37
                long r40 = r27 | r35
                long r40 = r40 ^ r37
                long r1 = r1 | r13
                long r1 = r1 | r5
                long r1 = r1 ^ r37
                long r1 = r40 | r1
                long r40 = r18 | r3
                long r40 = r40 | r5
                long r40 = r40 ^ r37
                long r1 = r1 | r40
                long r1 = r1 * r8
                long r1 = r1 + r11
                r11 = 1530(0x5fa, float:2.144E-42)
                long r11 = (long) r11
                long r27 = r27 ^ r37
                long r40 = r13 | r35
                long r40 = r40 ^ r37
                long r27 = r27 | r40
                long r11 = r11 * r27
                long r11 = r11 + r1
                long r1 = r13 | r5
                long r1 = r1 ^ r37
                long r5 = r18 | r35
                long r3 = r3 | r5
                long r3 = r3 ^ r37
                long r1 = r1 | r3
                long r8 = r8 * r1
                long r8 = r8 + r11
                r1 = 427797666(0x197faca2, float:1.3218054E-23)
                long r1 = (long) r1
                long r8 = r8 + r1
                r1 = 32
                long r2 = r8 >> r1
                int r1 = (int) r2
                java.lang.Thread r2 = java.lang.Thread.currentThread()
                int r2 = r2.getPriority()
                int r3 = ~r2
                r4 = -1115804295(0xffffffffbd7e2d79, float:-0.062055085)
                r4 = r4 | r3
                int r4 = ~r4
                r5 = -1741936591(0xffffffff982c2831, float:-2.225077E-24)
                r4 = r4 | r5
                int r4 = r4 * 220
                r5 = -80434230(0xfffffffffb34abca, float:-9.380977E35)
                int r4 = r4 + r5
                r5 = -1132582535(0xffffffffbc7e2979, float:-0.015512818)
                r3 = r3 | r5
                int r3 = ~r3
                r5 = -1725158351(0xffffffff992c2c31, float:-8.901116E-24)
                r3 = r3 | r5
                int r3 = r3 * -440
                int r3 = r3 + r4
                r4 = -1115804295(0xffffffffbd7e2d79, float:-0.062055085)
                r2 = r2 | r4
                int r2 = r2 * 220
                int r2 = r2 + r3
                r1 = r1 & r2
                int r2 = (int) r8
                java.lang.Thread r3 = java.lang.Thread.currentThread()
                long r3 = r3.getId()
                int r4 = (int) r3
                r3 = 1494416748(0x5912fd6c, float:2.58587418E15)
                r5 = r3 | r4
                int r5 = ~r5
                int r5 = r5 * 420
                r6 = -451242359(0xffffffffe51a9689, float:-4.5626333E22)
                int r5 = r5 + r6
                int r4 = ~r4
                r3 = r3 | r4
                int r3 = ~r3
                r4 = 1359129704(0x5102ac68, float:3.507739E10)
                r3 = r3 | r4
                int r3 = r3 * 420
                int r3 = r3 + r5
                r2 = r2 & r3
                r1 = r1 | r2
                if (r1 == 0) goto L_0x2fdc
                r1 = 4
                java.lang.Object[] r2 = new java.lang.Object[r1]
                r1 = 1
                int[] r3 = new int[r1]
                r2[r1] = r3
                int[] r3 = new int[r1]
                r4 = 2
                r2[r4] = r3
                int[] r4 = new int[r1]
                r1 = 3
                r2[r1] = r4
                int[] r4 = (int[]) r4
                r1 = 0
                r4[r1] = r1
                int[] r3 = (int[]) r3
                r4 = 280(0x118, float:3.92E-43)
                r3[r1] = r4
                r3 = 0
                r2[r1] = r3
                int r1 = android.os.Process.myUid()
                int r1 = ~r1
                r3 = 208809688(0xc722ed8, float:1.8657098E-31)
                r1 = r1 | r3
                int r3 = r1 * 495
                r4 = -850224002(0xffffffffcd529c7e, float:-2.20841952E8)
                int r3 = r3 + r4
                r4 = 2230424(0x220898, float:3.12549E-39)
                int r1 = ~r1
                r1 = r1 | r4
                int r1 = r1 * 495
                int r1 = r1 + r3
                int r3 = com.facetec.sdk.qc.e.a()
                int r4 = r1 * 53
                int r4 = r4 + -816
                int r5 = ~r3
                r6 = 16
                r8 = r5 ^ 16
                r9 = r5 & 16
                r6 = r8 | r9
                r8 = r6 ^ r1
                r9 = r6 & r1
                r8 = r8 | r9
                int r8 = ~r8
                int r8 = r8 * 52
                r9 = r4 ^ r8
                r4 = r4 & r8
                r8 = 1
                int r4 = r4 << r8
                int r9 = r9 + r4
                int r4 = ~r1
                int r3 = ~r3
                r3 = r3 | r4
                int r3 = ~r3
                int r4 = ~r1
                r8 = 16
                r11 = r4 ^ 16
                r4 = r4 & r8
                r4 = r4 | r11
                int r4 = ~r4
                r8 = r3 ^ r4
                r3 = r3 & r4
                r3 = r3 | r8
                int r4 = ~r6
                r6 = r3 ^ r4
                r3 = r3 & r4
                r3 = r3 | r6
                int r3 = r3 * -52
                int r3 = r3 + r9
                r4 = -17
                r6 = r4 ^ r5
                r5 = r5 & r4
                r5 = r5 | r6
                int r5 = ~r5
                r6 = r4 ^ r1
                r1 = r1 & r4
                r1 = r1 | r6
                int r1 = ~r1
                r1 = r1 | r5
                int r1 = r1 * 52
                r4 = r3 & r1
                r1 = r1 | r3
                int r4 = r4 + r1
                r1 = 745564202(0x2c70682a, float:3.4163874E-12)
                r3 = r4 | r1
                r5 = 1
                int r3 = r3 << r5
                r4 = r4 ^ r1
                int r3 = r3 - r4
                r1 = 13
                int r4 = r3 << 13
                int r1 = ~r4
                r1 = r1 & r3
                int r3 = ~r3
                r3 = r3 & r4
                r1 = r1 | r3
                r3 = 17
                int r4 = r1 >>> 17
                r1 = r1 ^ r4
                r3 = 5
                int r4 = r1 << 5
                r1 = r1 ^ r4
                r3 = 1
                r4 = r2[r3]
                int[] r4 = (int[]) r4
                r5 = 0
                r4[r5] = r1
                goto L_0x2a04
            L_0x2fdc:
                r1 = 4
                r3 = 1
                r5 = 0
                java.lang.Object[] r2 = new java.lang.Object[r1]
                int[] r1 = new int[r3]
                r2[r3] = r1
                int[] r1 = new int[r3]
                r4 = 2
                r2[r4] = r1
                int[] r4 = new int[r3]
                r3 = 3
                r2[r3] = r4
                int[] r4 = (int[]) r4
                r4[r5] = r5
                int[] r1 = (int[]) r1
                r1[r5] = r5
                r1 = 0
                r2[r5] = r1
                java.lang.Runtime r1 = java.lang.Runtime.getRuntime()
                long r3 = r1.maxMemory()
                int r1 = (int) r3
                r3 = -347994618(0xffffffffeb420606, float:-2.3456005E26)
                r4 = r1 | r3
                int r4 = ~r4
                r5 = 601830001(0x23df3271, float:2.4199071E-17)
                r4 = r4 | r5
                int r4 = r4 * 191
                r5 = -774040223(0xffffffffd1dd1561, float:-1.18693306E11)
                int r4 = r4 + r5
                int r1 = ~r1
                r1 = r1 | r3
                int r1 = ~r1
                r3 = 10301553(0x9d3071, float:1.443555E-38)
                r1 = r1 | r3
                r3 = 191(0xbf, float:2.68E-43)
                r5 = 745564202(0x2c70682a, float:3.4163874E-12)
                int r1 = android.support.v4.media.session.h.k(r1, r3, r4, r5)
                r3 = 13
                int r4 = r1 << 13
                r3 = r1 & r4
                int r3 = ~r3
                r1 = r1 | r4
                r1 = r1 & r3
                r3 = 17
                int r4 = r1 >>> 17
                int r3 = ~r4
                r3 = r3 & r1
                int r1 = ~r1
                r1 = r1 & r4
                r1 = r1 | r3
                r3 = 5
                int r4 = r1 << 5
                int r3 = ~r4
                r3 = r3 & r1
                int r1 = ~r1
                r1 = r1 & r4
                r1 = r1 | r3
                r3 = 1
                r4 = r2[r3]
                int[] r4 = (int[]) r4
                r3 = 0
                r4[r3] = r1
                goto L_0x2a04
            L_0x3047:
                r2 = 4
                java.lang.Object[] r3 = new java.lang.Object[r2]
                r2 = 1
                int[] r4 = new int[r2]
                r3[r2] = r4
                int[] r4 = new int[r2]
                r5 = 2
                r3[r5] = r4
                int[] r5 = new int[r2]
                r2 = 3
                r3[r2] = r5
                int[] r5 = (int[]) r5
                r2 = 0
                r5[r2] = r2
                int[] r4 = (int[]) r4
                r4[r2] = r1
                r1 = 0
                r3[r2] = r1
                java.lang.Runtime r1 = java.lang.Runtime.getRuntime()
                long r1 = r1.maxMemory()
                int r2 = (int) r1
                int r1 = ~r2
                r4 = -94954820(0xfffffffffa571abc, float:-2.7922152E35)
                r4 = r4 | r1
                int r4 = ~r4
                r5 = -158880565(0xfffffffff687accb, float:-1.3759077E33)
                r5 = r5 | r2
                int r5 = ~r5
                r4 = r4 | r5
                int r4 = r4 * 210
                r5 = -1729742631(0xffffffff98e638d9, float:-5.9511008E-24)
                int r4 = r4 + r5
                r5 = -139465269(0xfffffffff7afedcb, float:-7.136523E33)
                r1 = r1 | r5
                int r1 = ~r1
                r5 = -75539524(0xfffffffffb7f5bbc, float:-1.3258963E36)
                r2 = r2 | r5
                int r2 = ~r2
                r1 = r1 | r2
                int r1 = r1 * 210
                int r1 = r1 + r4
                r2 = 16
                r4 = r1 & 16
                r1 = r1 | r2
                int r4 = r4 + r1
                r1 = 745564202(0x2c70682a, float:3.4163874E-12)
                r2 = r4 ^ r1
                r4 = r4 & r1
                r1 = 1
                int r4 = r4 << r1
                int r2 = r2 + r4
                r1 = 13
                int r4 = r2 << 13
                r1 = r2 & r4
                int r1 = ~r1
                r2 = r2 | r4
                r1 = r1 & r2
                r2 = 17
                int r4 = r1 >>> 17
                r2 = r1 & r4
                int r2 = ~r2
                r1 = r1 | r4
                r1 = r1 & r2
                r2 = 5
                int r4 = r1 << 5
                r2 = r1 & r4
                int r2 = ~r2
                r1 = r1 | r4
                r1 = r1 & r2
                r2 = 1
                r4 = r3[r2]
                int[] r4 = (int[]) r4
                r2 = 0
                r4[r2] = r1
                r1 = 3
            L_0x30c0:
                r4 = r3[r1]
                int[] r4 = (int[]) r4
                r1 = r4[r2]
                r4 = 2
                r5 = r3[r4]
                int[] r5 = (int[]) r5
                r5 = r5[r2]
                if (r1 == r5) goto L_0x30d0
                return r3
            L_0x30d0:
                java.lang.Integer r1 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x004b }
                r3 = 1
                java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch:{ all -> 0x004b }
                r4[r2] = r1     // Catch:{ all -> 0x004b }
                r1 = -1061919337(0xffffffffc0b46597, float:-5.637401)
                java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x004b }
                if (r1 != 0) goto L_0x311e
                int r1 = android.text.TextUtils.getCapsMode(r7, r2, r2)     // Catch:{ all -> 0x004b }
                r3 = 24
                int r40 = r1 + 24
                int r1 = android.graphics.Color.rgb(r2, r2, r2)     // Catch:{ all -> 0x004b }
                r3 = -16777216(0xffffffffff000000, float:-1.7014118E38)
                int r3 = r3 - r1
                char r1 = (char) r3     // Catch:{ all -> 0x004b }
                int r3 = android.view.View.MeasureSpec.getSize(r2)     // Catch:{ all -> 0x004b }
                int r3 = r3 + 1178
                byte r5 = (byte) r2     // Catch:{ all -> 0x004b }
                byte r6 = (byte) r5     // Catch:{ all -> 0x004b }
                r8 = 1
                int r9 = r6 + 1
                byte r9 = (byte) r9     // Catch:{ all -> 0x004b }
                java.lang.Object[] r11 = new java.lang.Object[r8]     // Catch:{ all -> 0x004b }
                i(r5, r6, r9, r11)     // Catch:{ all -> 0x004b }
                r5 = r11[r2]     // Catch:{ all -> 0x004b }
                r45 = r5
                java.lang.String r45 = (java.lang.String) r45     // Catch:{ all -> 0x004b }
                java.lang.Class[] r5 = new java.lang.Class[r8]     // Catch:{ all -> 0x004b }
                java.lang.Class r6 = java.lang.Integer.TYPE     // Catch:{ all -> 0x004b }
                r5[r2] = r6     // Catch:{ all -> 0x004b }
                r43 = 271524281(0x102f21b9, float:3.4538644E-29)
                r44 = 0
                r41 = r1
                r42 = r3
                r46 = r5
                java.lang.Object r1 = com.facetec.sdk.jf.c(r40, r41, r42, r43, r44, r45, r46)     // Catch:{ all -> 0x004b }
            L_0x311e:
                java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x004b }
                r2 = 0
                java.lang.Object r1 = r1.invoke(r2, r4)     // Catch:{ all -> 0x004b }
                java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x004b }
                long r1 = r1.longValue()     // Catch:{ all -> 0x004b }
                r3 = 363128277(0x15a4e5d5, float:6.6601683E-26)
                long r3 = (long) r3
                java.lang.Runtime r5 = java.lang.Runtime.getRuntime()
                long r5 = r5.maxMemory()
                int r6 = (int) r5
                r5 = 829(0x33d, float:1.162E-42)
                long r8 = (long) r5
                long r11 = r8 * r3
                long r8 = r8 * r1
                long r8 = r8 + r11
                r5 = -828(0xfffffffffffffcc4, float:NaN)
                long r11 = (long) r5
                long r13 = r3 ^ r37
                long r16 = r1 ^ r37
                long r13 = r13 | r16
                long r13 = r13 ^ r37
                long r5 = (long) r6
                long r5 = r5 ^ r37
                long r16 = r5 | r3
                long r16 = r16 | r1
                long r16 = r16 ^ r37
                long r13 = r13 | r16
                long r13 = r13 * r11
                long r13 = r13 + r8
                long r1 = r1 | r3
                long r3 = r1 | r5
                long r11 = r11 * r3
                long r11 = r11 + r13
                r3 = 828(0x33c, float:1.16E-42)
                long r3 = (long) r3
                long r1 = r1 ^ r37
                long r3 = r3 * r1
                long r3 = r3 + r11
                r1 = -1629171058(0xffffffff9ee4d28e, float:-2.4227522E-20)
                long r1 = (long) r1
                long r3 = r3 + r1
                r1 = 32
                long r5 = r3 >> r1
                int r1 = (int) r5
                r2 = 344832728(0x148dbad8, float:1.4311058E-26)
                int r2 = android.support.v4.media.session.h.i(r2)
                int r5 = ~r2
                r6 = 4465704(0x442428, float:6.257784E-39)
                r6 = r6 | r5
                int r6 = r6 * -192
                r8 = -1788177110(0xffffffff956a952a, float:-4.7373593E-26)
                int r6 = r6 + r8
                r8 = -1404278978(0xffffffffac4c673e, float:-2.9047455E-12)
                r8 = r8 | r5
                int r8 = ~r8
                r9 = 28481729(0x1b298c1, float:6.5606064E-38)
                r8 = r8 | r9
                int r8 = r8 * -384
                int r8 = r8 + r6
                r6 = -28481730(0xfffffffffe4d673e, float:-6.825695E37)
                r6 = r6 | r2
                int r6 = ~r6
                r9 = -1375797249(0xffffffffadfeffff, float:-2.8990142E-11)
                r5 = r5 | r9
                int r5 = ~r5
                r5 = r5 | r6
                r6 = 1408744681(0x53f7bce9, float:2.12805262E12)
                r2 = r2 | r6
                int r2 = ~r2
                r2 = r2 | r5
                int r2 = r2 * 192
                int r2 = r2 + r8
                r1 = r1 & r2
                int r2 = (int) r3
                r3 = 1905855720(0x71990ce8, float:1.5157379E30)
                int r3 = android.support.v4.media.session.h.i(r3)
                r4 = 1816801956(0x6c4a32a4, float:9.777686E26)
                r5 = r4 | r3
                int r5 = r5 * -859
                r6 = -690817098(0xffffffffd6d2f7b6, float:-1.15980676E14)
                int r5 = r5 + r6
                int r6 = ~r3
                r4 = r4 | r6
                int r4 = ~r4
                r8 = -738865825(0xffffffffd3f5cd5f, float:-2.11142509E12)
                r3 = r3 | r8
                int r3 = ~r3
                r3 = r3 | r4
                int r3 = r3 * 859
                int r3 = r3 + r5
                r4 = -1040938930(0xffffffffc1f4884e, float:-30.566555)
                r4 = r4 | r6
                int r4 = ~r4
                r5 = 302073105(0x12014511, float:4.0790354E-28)
                r4 = r4 | r5
                int r4 = r4 * 859
                int r4 = r4 + r3
                r2 = r2 & r4
                r1 = r1 | r2
                r2 = 2
                if (r1 != r2) goto L_0x324f
                r1 = 4
                java.lang.Object[] r1 = new java.lang.Object[r1]
                r3 = 1
                int[] r4 = new int[r3]
                r1[r3] = r4
                int[] r4 = new int[r3]
                r1[r2] = r4
                int[] r2 = new int[r3]
                r3 = 3
                r1[r3] = r2
                int[] r2 = (int[]) r2
                r3 = 0
                r2[r3] = r3
                int[] r4 = (int[]) r4
                r2 = 270(0x10e, float:3.78E-43)
                r4[r3] = r2
                r2 = 0
                r1[r3] = r2
                java.lang.Runtime r2 = java.lang.Runtime.getRuntime()
                long r2 = r2.maxMemory()
                int r3 = (int) r2
                r2 = -6293860(0xffffffffff9ff69c, float:NaN)
                r2 = r2 | r3
                int r2 = ~r2
                r4 = 4196608(0x400900, float:5.8807E-39)
                r2 = r2 | r4
                int r3 = ~r3
                r4 = 247541524(0xec12f14, float:4.7623508E-30)
                r5 = r3 | r4
                r6 = 249638775(0xee12f77, float:5.551249E-30)
                r6 = r6 | r3
                int r6 = ~r6
                r2 = r2 | r6
                int r2 = r2 * 886
                r6 = -470640059(0xffffffffe3f29a45, float:-8.9504567E21)
                int r2 = r2 + r6
                r6 = 6293859(0x600963, float:8.819575E-39)
                r3 = r3 | r6
                int r3 = ~r3
                r3 = r3 | r4
                int r3 = r3 * -1772
                int r3 = r3 + r2
                int r2 = ~r5
                int r2 = r2 * 886
                int r2 = r2 + r3
                r3 = 16
                r4 = r2 | 16
                r5 = 1
                int r4 = r4 << r5
                r2 = r2 ^ r3
                int r4 = r4 - r2
                r2 = 745564202(0x2c70682a, float:3.4163874E-12)
                int r4 = r4 + r2
                r2 = 13
                int r2 = r4 << 13
                r2 = r2 ^ r4
                r3 = 17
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
            L_0x324f:
                r4 = 0
                r1 = 338797758(0x1431a4be, float:8.968706E-27)
                java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x004b }
                if (r1 != 0) goto L_0x329a
                float r1 = android.util.TypedValue.complexToFloat(r4)     // Catch:{ all -> 0x004b }
                r2 = 0
                int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
                r3 = 24
                int r40 = r1 + 24
                int r1 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x004b }
                r3 = 16
                int r1 = r1 >> r3
                int r1 = 10111 - r1
                char r1 = (char) r1     // Catch:{ all -> 0x004b }
                float r3 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x004b }
                int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
                int r2 = 1251 - r2
                r3 = 0
                byte r4 = (byte) r3     // Catch:{ all -> 0x004b }
                byte r5 = (byte) r4     // Catch:{ all -> 0x004b }
                r6 = 3
                int r8 = r5 + 3
                byte r6 = (byte) r8     // Catch:{ all -> 0x004b }
                r8 = 1
                java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x004b }
                i(r4, r5, r6, r9)     // Catch:{ all -> 0x004b }
                r4 = r9[r3]     // Catch:{ all -> 0x004b }
                r45 = r4
                java.lang.String r45 = (java.lang.String) r45     // Catch:{ all -> 0x004b }
                java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch:{ all -> 0x004b }
                r43 = -995434352(0xffffffffc4aae090, float:-1367.0176)
                r44 = 0
                r41 = r1
                r42 = r2
                r46 = r4
                java.lang.Object r1 = com.facetec.sdk.jf.c(r40, r41, r42, r43, r44, r45, r46)     // Catch:{ all -> 0x004b }
            L_0x329a:
                java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x004b }
                r2 = 0
                java.lang.Object r1 = r1.invoke(r2, r2)     // Catch:{ all -> 0x004b }
                java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x004b }
                long r1 = r1.longValue()     // Catch:{ all -> 0x004b }
                r3 = 3963922(0x3c7c12, float:5.554638E-39)
                long r3 = (long) r3
                int r5 = android.os.Process.myPid()
                r6 = -129(0xffffffffffffff7f, float:NaN)
                long r8 = (long) r6
                long r8 = r8 * r3
                r6 = 131(0x83, float:1.84E-43)
                long r11 = (long) r6
                long r11 = r11 * r1
                long r11 = r11 + r8
                r6 = 130(0x82, float:1.82E-43)
                long r8 = (long) r6
                long r13 = r1 ^ r37
                long r5 = (long) r5
                long r16 = r5 ^ r37
                long r16 = r13 | r16
                long r16 = r16 | r3
                long r16 = r16 ^ r37
                long r16 = r16 * r8
                long r16 = r16 + r11
                r11 = -260(0xfffffffffffffefc, float:NaN)
                long r11 = (long) r11
                long r13 = r13 | r3
                long r18 = r13 ^ r37
                long r11 = r11 * r18
                long r11 = r11 + r16
                long r3 = r3 ^ r37
                long r1 = r1 | r3
                long r1 = r1 ^ r37
                long r3 = r13 | r5
                long r3 = r3 ^ r37
                long r1 = r1 | r3
                long r8 = r8 * r1
                long r8 = r8 + r11
                r1 = 308248372(0x125f7f34, float:7.0523183E-28)
                long r1 = (long) r1
                long r8 = r8 + r1
                r1 = 32
                long r2 = r8 >> r1
                int r1 = (int) r2
                int r2 = android.os.Process.myUid()
                int r2 = ~r2
                r3 = -297473(0xfffffffffffb75ff, float:NaN)
                r3 = r3 | r2
                int r3 = r3 * 494
                r4 = -59186938(0xfffffffffc78e106, float:-5.1690146E36)
                int r3 = r3 + r4
                r4 = 899380725(0x359b75f5, float:1.158273E-6)
                r2 = r2 | r4
                int r2 = ~r2
                r4 = -362129985(0xffffffffea6a55bf, float:-7.082339E25)
                r2 = r2 | r4
                int r2 = r2 * 494
                int r2 = r2 + r3
                r1 = r1 & r2
                int r2 = (int) r8
                java.lang.Thread r3 = java.lang.Thread.currentThread()
                int r3 = r3.getPriority()
                r4 = -126227881(0xfffffffff879ea57, float:-2.0275545E34)
                r5 = r4 | r3
                int r5 = r5 * -50
                r6 = 1966731191(0x7539efb7, float:2.3570237E32)
                int r5 = r5 + r6
                r6 = 1336300969(0x4fa655a9, float:5.5812634E9)
                r6 = r6 | r3
                int r6 = ~r6
                int r3 = ~r3
                r8 = 1310998529(0x4e244001, float:6.889145E8)
                r8 = r8 | r3
                r9 = -25302441(0xfffffffffe7dea57, float:-8.437786E37)
                r9 = r9 | r3
                int r9 = ~r9
                r6 = r6 | r9
                int r6 = r6 * 50
                int r6 = r6 + r5
                int r5 = ~r8
                r8 = 25302440(0x18215a8, float:4.7785533E-38)
                r5 = r5 | r8
                r3 = r3 | r4
                int r3 = ~r3
                r3 = r3 | r5
                int r3 = r3 * 50
                int r3 = r3 + r6
                r2 = r2 & r3
                r3 = r1 ^ r2
                r1 = r1 & r2
                r1 = r1 | r3
                if (r1 == 0) goto L_0x3345
                r1 = 74
                goto L_0x3347
            L_0x3345:
                r1 = 30
            L_0x3347:
                r2 = 30
                if (r1 == r2) goto L_0x33c0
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
                r4 = 272(0x110, float:3.81E-43)
                r3[r2] = r4
                r3 = 0
                r1[r2] = r3
                int r2 = android.os.Process.myTid()
                int r3 = ~r2
                r4 = -1001638635(0xffffffffc44c3515, float:-816.8294)
                r5 = r4 | r3
                int r5 = ~r5
                r6 = -747803251(0xffffffffd36d6d8d, float:-1.01974521E12)
                r5 = r5 | r6
                int r5 = r5 * -602
                r7 = 1893362475(0x70da6b2b, float:5.4077832E29)
                int r5 = r5 + r7
                r2 = r2 | r4
                int r2 = ~r2
                r4 = 320948360(0x13214888, float:2.0356818E-27)
                r2 = r2 | r4
                r4 = -67112977(0xfffffffffbffefef, float:-2.6578043E36)
                r4 = r4 | r3
                int r4 = ~r4
                r2 = r2 | r4
                int r2 = r2 * -301
                int r2 = r2 + r5
                r3 = r3 | r6
                int r3 = ~r3
                int r3 = r3 * 301
                int r3 = r3 + r2
                r2 = 16
                r4 = r3 & 16
                r2 = r2 | r3
                int r4 = r4 + r2
                int r2 = -r4
                int r2 = -r2
                int r2 = ~r2
                r3 = 745564201(0x2c706829, float:3.4163872E-12)
                int r3 = r3 - r2
                r2 = 13
                int r2 = r3 << 13
                r2 = r2 ^ r3
                r3 = 17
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
            L_0x33c0:
                r3 = 1
                r4 = 0
                long[] r1 = new long[r3]
                r5 = 624887784092251(0x238550665325b, double:3.087355866258434E-309)
                r1[r4] = r5
                int r2 = android.text.TextUtils.getTrimmedLength(r7)
                int r2 = -r2
                int r2 = -r2
                r5 = r2 ^ 127(0x7f, float:1.78E-43)
                r2 = r2 & 127(0x7f, float:1.78E-43)
                int r2 = r2 << r3
                int r5 = r5 + r2
                java.lang.Object[] r2 = new java.lang.Object[r3]
                java.lang.String r3 = ""
                r6 = 0
                l(r6, r6, r5, r3, r2)
                r2 = r2[r4]
                java.lang.String r2 = (java.lang.String) r2
                r3 = 4
                java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch:{ all -> 0x004b }
                r3 = 3
                r4[r3] = r1     // Catch:{ all -> 0x004b }
                r5 = 2251799813685247(0x7ffffffffffff, double:1.1125369292536E-308)
                java.lang.Long r1 = java.lang.Long.valueOf(r5)     // Catch:{ all -> 0x004b }
                r5 = 2
                r4[r5] = r1     // Catch:{ all -> 0x004b }
                java.lang.Integer r1 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x004b }
                r3 = 1
                r4[r3] = r1     // Catch:{ all -> 0x004b }
                r1 = 0
                r4[r1] = r2     // Catch:{ all -> 0x004b }
                r2 = 1378049443(0x52235da3, float:1.75412658E11)
                java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x004b }
                if (r2 != 0) goto L_0x345a
                long r2 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x004b }
                r5 = 0
                int r8 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
                r2 = 23
                int r40 = r8 + 23
                long r2 = android.widget.ExpandableListView.getPackedPositionForGroup(r1)     // Catch:{ all -> 0x004b }
                r8 = 34240(0x85c0, float:4.798E-41)
                int r9 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
                int r8 = r8 - r9
                char r2 = (char) r8     // Catch:{ all -> 0x004b }
                int r3 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x004b }
                byte r3 = (byte) r3     // Catch:{ all -> 0x004b }
                int r3 = r3 + 666
                byte r5 = (byte) r1     // Catch:{ all -> 0x004b }
                byte r6 = (byte) r5     // Catch:{ all -> 0x004b }
                r8 = 1
                int r9 = r6 + 1
                byte r9 = (byte) r9     // Catch:{ all -> 0x004b }
                java.lang.Object[] r11 = new java.lang.Object[r8]     // Catch:{ all -> 0x004b }
                i(r5, r6, r9, r11)     // Catch:{ all -> 0x004b }
                r5 = r11[r1]     // Catch:{ all -> 0x004b }
                r45 = r5
                java.lang.String r45 = (java.lang.String) r45     // Catch:{ all -> 0x004b }
                r5 = 4
                java.lang.Class[] r5 = new java.lang.Class[r5]     // Catch:{ all -> 0x004b }
                r5[r1] = r34     // Catch:{ all -> 0x004b }
                java.lang.Class r1 = java.lang.Integer.TYPE     // Catch:{ all -> 0x004b }
                r6 = 1
                r5[r6] = r1     // Catch:{ all -> 0x004b }
                java.lang.Class r1 = java.lang.Long.TYPE     // Catch:{ all -> 0x004b }
                r6 = 2
                r5[r6] = r1     // Catch:{ all -> 0x004b }
                java.lang.Class<long[]> r1 = long[].class
                r6 = 3
                r5[r6] = r1     // Catch:{ all -> 0x004b }
                r43 = -2101864051(0xffffffff82b8198d, float:-2.7051035E-37)
                r44 = 0
                r41 = r2
                r42 = r3
                r46 = r5
                java.lang.Object r2 = com.facetec.sdk.jf.c(r40, r41, r42, r43, r44, r45, r46)     // Catch:{ all -> 0x004b }
            L_0x345a:
                java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x004b }
                r1 = 0
                java.lang.Object r2 = r2.invoke(r1, r4)     // Catch:{ all -> 0x004b }
                java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x004b }
                long r1 = r2.longValue()     // Catch:{ all -> 0x004b }
                r3 = 83817547(0x4fef44b, float:5.993946E-36)
                long r3 = (long) r3
                r5 = 1140863965(0x440033dd, float:512.81036)
                int r5 = android.support.v4.media.session.h.i(r5)
                r6 = 483(0x1e3, float:6.77E-43)
                long r8 = (long) r6
                long r8 = r8 * r3
                r6 = 242(0xf2, float:3.39E-43)
                long r11 = (long) r6
                long r11 = r11 * r1
                long r11 = r11 + r8
                r6 = -241(0xffffffffffffff0f, float:NaN)
                long r8 = (long) r6
                long r13 = r3 ^ r37
                long r16 = r1 ^ r37
                long r18 = r13 | r16
                long r18 = r18 ^ r37
                long r5 = (long) r5
                long r5 = r5 ^ r37
                long r5 = r5 | r13
                long r13 = r5 ^ r37
                long r13 = r18 | r13
                long r8 = r8 * r13
                long r8 = r8 + r11
                r11 = -482(0xfffffffffffffe1e, float:NaN)
                long r11 = (long) r11
                long r13 = r3 | r1
                long r11 = r11 * r13
                long r11 = r11 + r8
                r8 = 241(0xf1, float:3.38E-43)
                long r8 = (long) r8
                long r3 = r16 | r3
                long r3 = r3 ^ r37
                long r1 = r1 | r5
                long r1 = r1 ^ r37
                long r1 = r1 | r3
                long r8 = r8 * r1
                long r8 = r8 + r11
                r1 = 1264081729(0x4b585b41, float:1.4179137E7)
                long r1 = (long) r1
                long r8 = r8 + r1
                r1 = 32
                long r2 = r8 >> r1
                int r1 = (int) r2
                java.lang.Thread r2 = java.lang.Thread.currentThread()
                int r2 = r2.getPriority()
                int r3 = ~r2
                r4 = -1535439913(0xffffffffa47b0bd7, float:-5.4436978E-17)
                r4 = r4 | r3
                int r4 = ~r4
                r5 = 1510236160(0x5a046000, float:9.3150625E15)
                r4 = r4 | r5
                r5 = -73009750(0xfffffffffba5f5aa, float:-1.7234233E36)
                r2 = r2 | r5
                int r2 = ~r2
                r4 = r4 | r2
                int r4 = r4 * -252
                r5 = -235350614(0xfffffffff1f8d5aa, float:-2.4643388E30)
                int r4 = r4 + r5
                r5 = -25203753(0xfffffffffe7f6bd7, float:-8.487827E37)
                r3 = r3 | r5
                int r3 = ~r3
                r2 = r2 | r3
                int r2 = r2 * 252
                int r2 = r2 + r4
                r1 = r1 & r2
                int r2 = (int) r8
                java.lang.Thread r3 = java.lang.Thread.currentThread()
                int r3 = r3.getPriority()
                r4 = 363399189(0x15a90815, float:6.827131E-26)
                r5 = r3 | r4
                r6 = 988(0x3dc, float:1.384E-42)
                int r5 = r5 * 988
                r6 = -1742587203(0xffffffff98223abd, float:-2.0967665E-24)
                int r5 = r5 + r6
                int r6 = ~r3
                r8 = -536934219(0xffffffffdfff08b5, float:-3.6754275E19)
                r8 = r8 | r6
                int r8 = ~r8
                r9 = 41216(0xa100, float:5.7756E-41)
                r8 = r8 | r9
                int r8 = r8 * -1976
                int r8 = r8 + r5
                r5 = 900292191(0x35a95e5f, float:1.2618947E-6)
                r3 = r3 | r5
                int r3 = ~r3
                r3 = r3 | r4
                r4 = -900292192(0xffffffffca56a1a0, float:-3516520.0)
                r4 = r4 | r6
                int r4 = ~r4
                r3 = r3 | r4
                r4 = 988(0x3dc, float:1.384E-42)
                int r3 = r3 * 988
                int r3 = r3 + r8
                r2 = r2 & r3
                r3 = r1 ^ r2
                r1 = r1 & r2
                r1 = r1 | r3
                if (r1 == 0) goto L_0x3518
                r1 = 1
                goto L_0x3519
            L_0x3518:
                r1 = 0
            L_0x3519:
                if (r1 == 0) goto L_0x3520
                r1 = 13
            L_0x351d:
                r2 = 13
                goto L_0x3523
            L_0x3520:
                r1 = 44
                goto L_0x351d
            L_0x3523:
                if (r1 == r2) goto L_0x3adc
                r1 = 0
                int r2 = android.view.View.MeasureSpec.getMode(r1)
                int r2 = -r2
                r3 = r2 & 127(0x7f, float:1.78E-43)
                r2 = r2 | 127(0x7f, float:1.78E-43)
                int r3 = r3 + r2
                r2 = 1
                java.lang.Object[] r4 = new java.lang.Object[r2]
                java.lang.String r5 = ""
                r6 = 0
                l(r6, r6, r3, r5, r4)
                r3 = r4[r1]
                java.lang.String r3 = (java.lang.String) r3
                java.lang.Object[] r4 = new java.lang.Object[r2]     // Catch:{ all -> 0x004b }
                r4[r1] = r3     // Catch:{ all -> 0x004b }
                r1 = 649460466(0x26b5faf2, float:1.2627417E-15)
                java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x004b }
                if (r1 != 0) goto L_0x3589
                int r1 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x004b }
                r2 = 16
                int r1 = r1 >> r2
                r3 = 23
                int r40 = r1 + 23
                int r1 = android.text.TextUtils.getTrimmedLength(r7)     // Catch:{ all -> 0x004b }
                int r1 = 24219 - r1
                char r1 = (char) r1     // Catch:{ all -> 0x004b }
                int r3 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x004b }
                int r3 = r3 >> r2
                int r2 = r3 + 2019
                r3 = 0
                byte r5 = (byte) r3     // Catch:{ all -> 0x004b }
                byte r6 = (byte) r5     // Catch:{ all -> 0x004b }
                r8 = 2
                int r11 = r6 + 2
                byte r8 = (byte) r11     // Catch:{ all -> 0x004b }
                r9 = 1
                java.lang.Object[] r11 = new java.lang.Object[r9]     // Catch:{ all -> 0x004b }
                i(r5, r6, r8, r11)     // Catch:{ all -> 0x004b }
                r5 = r11[r3]     // Catch:{ all -> 0x004b }
                r45 = r5
                java.lang.String r45 = (java.lang.String) r45     // Catch:{ all -> 0x004b }
                java.lang.Class[] r5 = new java.lang.Class[r9]     // Catch:{ all -> 0x004b }
                r5[r3] = r34     // Catch:{ all -> 0x004b }
                r43 = -164708644(0xfffffffff62ebedc, float:-8.860652E32)
                r44 = 0
                r41 = r1
                r42 = r2
                r46 = r5
                java.lang.Object r1 = com.facetec.sdk.jf.c(r40, r41, r42, r43, r44, r45, r46)     // Catch:{ all -> 0x004b }
            L_0x3589:
                java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x004b }
                r2 = 0
                java.lang.Object r1 = r1.invoke(r2, r4)     // Catch:{ all -> 0x004b }
                java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x004b }
                long r1 = r1.longValue()     // Catch:{ all -> 0x004b }
                r3 = 615583293(0x24b10e3d, float:7.6785634E-17)
                long r3 = (long) r3
                int r5 = android.os.Process.myTid()
                r6 = -813(0xfffffffffffffcd3, float:NaN)
                long r8 = (long) r6
                long r8 = r8 * r3
                r6 = 408(0x198, float:5.72E-43)
                long r11 = (long) r6
                long r11 = r11 * r1
                long r11 = r11 + r8
                r6 = -814(0xfffffffffffffcd2, float:NaN)
                long r8 = (long) r6
                long r13 = r1 ^ r37
                long r16 = r13 | r3
                long r16 = r16 ^ r37
                long r5 = (long) r5
                long r18 = r3 | r5
                long r18 = r18 ^ r37
                long r16 = r16 | r18
                long r8 = r8 * r16
                long r8 = r8 + r11
                r11 = 407(0x197, float:5.7E-43)
                long r11 = (long) r11
                long r16 = r5 ^ r37
                long r13 = r13 | r16
                long r13 = r13 ^ r37
                long r3 = r3 ^ r37
                long r16 = r3 | r1
                long r16 = r16 ^ r37
                long r13 = r13 | r16
                long r13 = r13 | r18
                long r13 = r13 * r11
                long r13 = r13 + r8
                long r3 = r3 | r5
                long r3 = r3 ^ r37
                long r3 = r16 | r3
                long r1 = r1 | r5
                long r1 = r1 ^ r37
                long r1 = r1 | r3
                long r11 = r11 * r1
                long r11 = r11 + r13
                r1 = -1482084273(0xffffffffa7a9304f, float:-4.69593E-15)
                long r1 = (long) r1
                long r11 = r11 + r1
                r1 = 32
                long r2 = r11 >> r1
                int r1 = (int) r2
                r2 = 1855979979(0x6ea001cb, float:2.4759885E28)
                int r2 = android.support.v4.media.session.h.i(r2)
                r3 = -925527258(0xffffffffc8d59326, float:-437401.2)
                r3 = r3 | r2
                int r3 = ~r3
                r4 = 511699153(0x1e7fe8d1, float:1.3547733E-20)
                r3 = r3 | r4
                int r3 = r3 * -366
                r4 = 105656440(0x64c3078, float:3.8403745E-35)
                int r3 = r3 + r4
                r4 = -553649161(0xffffffffdefffbf7, float:-9.2228041E18)
                r2 = r2 | r4
                int r2 = ~r2
                r4 = 139821056(0x8558000, float:6.424782E-34)
                r2 = r2 | r4
                int r2 = r2 * 366
                int r2 = r2 + r3
                r1 = r1 & r2
                int r2 = (int) r11
                int r3 = java.lang.Thread.activeCount()
                r4 = 2145250328(0x7fddec18, float:NaN)
                r4 = r4 | r3
                int r4 = ~r4
                r5 = 708023918(0x2a33966e, float:1.5950584E-13)
                r4 = r4 | r5
                int r4 = r4 * -366
                r5 = -619972567(0xffffffffdb0bf829, float:-3.9397877E16)
                int r4 = r4 + r5
                r5 = 2147483262(0x7ffffe7e, float:NaN)
                r3 = r3 | r5
                int r3 = ~r3
                r5 = 705790984(0x2a118408, float:1.2924395E-13)
                r3 = r3 | r5
                int r3 = r3 * 366
                int r3 = r3 + r4
                r2 = r2 & r3
                r3 = r1 ^ r2
                r1 = r1 & r2
                r1 = r1 | r3
                if (r1 == 0) goto L_0x3634
                r1 = 1
                goto L_0x3635
            L_0x3634:
                r1 = 0
            L_0x3635:
                if (r1 == 0) goto L_0x36be
                int r1 = f11564h
                int r1 = r1 + 37
                int r1 = r1 % 128
                f11563g = r1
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
                int r2 = android.os.Process.myUid()
                int r3 = ~r2
                r4 = -774849029(0xffffffffd1d0bdfb, float:-1.12067568E11)
                r5 = r4 | r3
                int r5 = ~r5
                r6 = 521013644(0x1f0e098c, float:3.0077567E-20)
                r7 = r6 | r3
                int r7 = ~r7
                r5 = r5 | r7
                int r5 = r5 * -867
                r7 = 1285780348(0x4ca3737c, float:8.5695456E7)
                int r5 = r5 + r7
                r4 = r4 | r2
                int r4 = ~r4
                r7 = 539050496(0x20214200, float:1.3659068E-19)
                r4 = r4 | r7
                r6 = r6 | r2
                int r6 = ~r6
                r4 = r4 | r6
                int r4 = r4 * -1734
                int r4 = r4 + r5
                r5 = -539050497(0xffffffffdfdebdff, float:-3.210053E19)
                r3 = r3 | r5
                int r3 = ~r3
                r5 = -235798533(0xfffffffff1f1fffb, float:-2.3966512E30)
                r5 = r5 | r2
                int r5 = ~r5
                r3 = r3 | r5
                r5 = 1060064140(0x3f2f4b8c, float:0.6847465)
                r2 = r2 | r5
                int r2 = ~r2
                r2 = r2 | r3
                r3 = 867(0x363, float:1.215E-42)
                r5 = 16
                int r2 = android.support.v4.media.session.h.k(r2, r3, r4, r5)
                int r2 = -r2
                int r2 = -r2
                int r2 = ~r2
                r3 = 745564201(0x2c706829, float:3.4163872E-12)
                int r3 = r3 - r2
                r2 = 13
                int r2 = r3 << 13
                r2 = r2 ^ r3
                r3 = 17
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
            L_0x36be:
                r4 = 0
                r1 = 1686235882(0x6481eaea, float:1.9172459E22)
                java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x004b }
                if (r1 != 0) goto L_0x3700
                int r1 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x004b }
                r2 = 16
                int r1 = r1 >> r2
                r2 = 23
                int r40 = 23 - r1
                int r1 = android.view.View.resolveSize(r4, r4)     // Catch:{ all -> 0x004b }
                char r1 = (char) r1     // Catch:{ all -> 0x004b }
                r2 = 48
                char r2 = android.text.AndroidCharacter.getMirror(r2)     // Catch:{ all -> 0x004b }
                int r2 = r2 + 1709
                byte r3 = (byte) r4     // Catch:{ all -> 0x004b }
                byte r5 = (byte) r3     // Catch:{ all -> 0x004b }
                byte r6 = (byte) r5     // Catch:{ all -> 0x004b }
                r8 = 1
                java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x004b }
                i(r3, r5, r6, r9)     // Catch:{ all -> 0x004b }
                r3 = r9[r4]     // Catch:{ all -> 0x004b }
                r45 = r3
                java.lang.String r45 = (java.lang.String) r45     // Catch:{ all -> 0x004b }
                java.lang.Class[] r3 = new java.lang.Class[r4]     // Catch:{ all -> 0x004b }
                r43 = -1273319740(0xffffffffb41aaec4, float:-1.4405947E-7)
                r44 = 0
                r41 = r1
                r42 = r2
                r46 = r3
                java.lang.Object r1 = com.facetec.sdk.jf.c(r40, r41, r42, r43, r44, r45, r46)     // Catch:{ all -> 0x004b }
            L_0x3700:
                java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x004b }
                r2 = 0
                java.lang.Object r1 = r1.invoke(r2, r2)     // Catch:{ all -> 0x004b }
                java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x004b }
                long r1 = r1.longValue()     // Catch:{ all -> 0x004b }
                r3 = -10737317(0xffffffffff5c295b, float:-2.9264489E38)
                long r3 = (long) r3
                java.lang.Thread r5 = java.lang.Thread.currentThread()
                long r5 = r5.getId()
                int r6 = (int) r5
                r5 = 758(0x2f6, float:1.062E-42)
                long r8 = (long) r5
                long r8 = r8 * r3
                r5 = -756(0xfffffffffffffd0c, float:NaN)
                long r11 = (long) r5
                long r11 = r11 * r1
                long r11 = r11 + r8
                r5 = -757(0xfffffffffffffd0b, float:NaN)
                long r8 = (long) r5
                long r5 = (long) r6
                long r13 = r5 ^ r37
                long r16 = r3 | r13
                long r8 = r8 * r16
                long r8 = r8 + r11
                r11 = 1514(0x5ea, float:2.122E-42)
                long r11 = (long) r11
                long r16 = r1 ^ r37
                long r18 = r16 | r3
                long r18 = r18 | r5
                long r18 = r18 ^ r37
                long r11 = r11 * r18
                long r11 = r11 + r8
                r8 = 757(0x2f5, float:1.061E-42)
                long r8 = (long) r8
                long r18 = r3 ^ r37
                long r18 = r18 | r16
                long r18 = r18 ^ r37
                long r13 = r16 | r13
                long r13 = r13 ^ r37
                long r13 = r18 | r13
                long r1 = r1 | r3
                long r1 = r1 | r5
                long r1 = r1 ^ r37
                long r1 = r1 | r13
                long r8 = r8 * r1
                long r8 = r8 + r11
                r1 = 519957661(0x1efdec9d, float:2.6885278E-20)
                long r1 = (long) r1
                long r8 = r8 + r1
                r1 = 32
                long r2 = r8 >> r1
                int r1 = (int) r2
                int r2 = android.os.Process.myUid()
                int r2 = ~r2
                r3 = 1813326365(0x6c152a1d, float:7.213153E26)
                r3 = r3 | r2
                int r3 = ~r3
                r4 = -2119543360(0xffffffff81aa55c0, float:-6.257118E-38)
                r3 = r3 | r4
                int r3 = r3 * -241
                r4 = 320372194(0x13187de2, float:1.9247162E-27)
                int r3 = r3 + r4
                r4 = -306216995(0xffffffffedbf7fdd, float:-7.408277E27)
                r2 = r2 | r4
                int r2 = ~r2
                r4 = 1075128840(0x40152a08, float:2.3306904)
                r2 = r2 | r4
                int r2 = r2 * 241
                int r2 = r2 + r3
                r1 = r1 & r2
                int r2 = (int) r8
                java.lang.Runtime r3 = java.lang.Runtime.getRuntime()
                long r3 = r3.freeMemory()
                int r4 = (int) r3
                int r3 = ~r4
                r4 = -112402497(0xfffffffff94cdfbf, float:-6.6485417E34)
                r4 = r4 | r3
                int r4 = ~r4
                r5 = -1324823914(0xffffffffb108ca96, float:-1.9905761E-9)
                r4 = r4 | r5
                int r4 = r4 * -828
                r5 = -1754753727(0xffffffff97689541, float:-7.515163E-25)
                int r4 = r4 + r5
                r5 = -112402497(0xfffffffff94cdfbf, float:-6.6485417E34)
                r3 = r3 | r5
                r5 = -828(0xfffffffffffffcc4, float:NaN)
                r6 = -1420013824(0xffffffffab5c4f00, float:-7.8269335E-13)
                int r3 = android.support.v4.media.session.h.k(r3, r5, r4, r6)
                r2 = r2 & r3
                r3 = r1 ^ r2
                r1 = r1 & r2
                r1 = r1 | r3
                if (r1 == 0) goto L_0x381d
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
                r4 = 273(0x111, float:3.83E-43)
                r3[r2] = r4
                r3 = 0
                r1[r2] = r3
                java.lang.Thread r2 = java.lang.Thread.currentThread()
                int r2 = r2.getPriority()
                int r3 = ~r2
                r4 = 270680192(0x10224080, float:3.1998556E-29)
                r3 = r3 | r4
                int r3 = r3 * 1324
                r4 = -281463619(0xffffffffef3934bd, float:-5.7318483E28)
                int r3 = r3 + r4
                r4 = 279594692(0x10aa46c4, float:6.716221E-29)
                r4 = r4 | r2
                int r4 = ~r4
                r5 = -25759309(0xfffffffffe76f1b3, float:-8.2061265E37)
                r2 = r2 | r5
                int r2 = ~r2
                r2 = r2 | r4
                r4 = -1324(0xfffffffffffffad4, float:NaN)
                r5 = -1362989622(0xffffffffaec26dca, float:-8.841601E-11)
                int r2 = android.support.v4.media.session.h.k(r2, r4, r3, r5)
                int r2 = ~r2
                r3 = 745564201(0x2c706829, float:3.4163872E-12)
                int r3 = r3 - r2
                r2 = 13
                int r2 = r3 << 13
                int r4 = ~r2
                r4 = r4 & r3
                int r3 = ~r3
                r2 = r2 & r3
                r2 = r2 | r4
                r3 = 17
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
            L_0x381d:
                r1 = -1973610220(0xffffffff8a5d1914, float:-1.06454796E-32)
                java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x004b }
                if (r1 != 0) goto L_0x3867
                int r1 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x004b }
                r2 = 24
                int r1 = r1 >> r2
                r2 = 23
                int r40 = r1 + 23
                int r1 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x004b }
                r2 = 16
                int r1 = r1 >> r2
                r2 = 36277(0x8db5, float:5.0835E-41)
                int r1 = r1 + r2
                char r1 = (char) r1     // Catch:{ all -> 0x004b }
                r2 = 0
                int r3 = android.text.TextUtils.getOffsetAfter(r7, r2)     // Catch:{ all -> 0x004b }
                int r3 = 1466 - r3
                byte r4 = (byte) r2     // Catch:{ all -> 0x004b }
                byte r5 = (byte) r4     // Catch:{ all -> 0x004b }
                r6 = 2
                int r11 = r5 + 2
                byte r6 = (byte) r11     // Catch:{ all -> 0x004b }
                r8 = 1
                java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x004b }
                i(r4, r5, r6, r9)     // Catch:{ all -> 0x004b }
                r4 = r9[r2]     // Catch:{ all -> 0x004b }
                r45 = r4
                java.lang.String r45 = (java.lang.String) r45     // Catch:{ all -> 0x004b }
                java.lang.Class[] r4 = new java.lang.Class[r2]     // Catch:{ all -> 0x004b }
                r43 = 1522949434(0x5ac65d3a, float:2.79172745E16)
                r44 = 0
                r41 = r1
                r42 = r3
                r46 = r4
                java.lang.Object r1 = com.facetec.sdk.jf.c(r40, r41, r42, r43, r44, r45, r46)     // Catch:{ all -> 0x004b }
            L_0x3867:
                java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x004b }
                r2 = 0
                java.lang.Object r1 = r1.invoke(r2, r2)     // Catch:{ all -> 0x004b }
                java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x004b }
                long r1 = r1.longValue()     // Catch:{ all -> 0x004b }
                r3 = -1026394489(0xffffffffc2d27687, float:-105.2315)
                long r3 = (long) r3
                int r5 = java.lang.Thread.activeCount()
                r6 = -500(0xfffffffffffffe0c, float:NaN)
                long r8 = (long) r6
                long r11 = r8 * r3
                long r8 = r8 * r1
                long r8 = r8 + r11
                r6 = 501(0x1f5, float:7.02E-43)
                long r11 = (long) r6
                long r13 = r1 ^ r37
                long r16 = r13 | r3
                long r16 = r16 ^ r37
                long r3 = r3 ^ r37
                long r18 = r3 | r1
                long r5 = (long) r5
                long r18 = r18 | r5
                long r18 = r18 ^ r37
                long r16 = r16 | r18
                long r16 = r16 * r11
                long r16 = r16 + r8
                r8 = 1002(0x3ea, float:1.404E-42)
                long r8 = (long) r8
                long r13 = r13 | r3
                long r13 = r13 ^ r37
                long r8 = r8 * r13
                long r8 = r8 + r16
                long r5 = r5 ^ r37
                long r3 = r3 | r5
                long r1 = r1 | r3
                long r1 = r1 ^ r37
                long r11 = r11 * r1
                long r11 = r11 + r8
                r1 = -579554926(0xffffffffdd74b192, float:-1.10200216E18)
                long r1 = (long) r1
                long r11 = r11 + r1
                r1 = 32
                long r1 = r11 >> r1
                int r2 = (int) r1
                r1 = 2052441480(0x7a55c588, float:2.7749141E35)
                int r1 = android.support.v4.media.session.h.i(r1)
                int r1 = ~r1
                r3 = -293601301(0xffffffffee7fffeb, float:-1.9807016E28)
                r3 = r3 | r1
                int r3 = r3 * 494
                r4 = -500536418(0xffffffffe22a6b9e, float:-7.859253E20)
                int r3 = r3 + r4
                r4 = 605630187(0x24192eeb, float:3.3216328E-17)
                r1 = r1 | r4
                int r1 = ~r1
                r4 = -361236565(0xffffffffea77f7ab, float:-7.4943564E25)
                r1 = r1 | r4
                int r1 = r1 * 494
                int r1 = r1 + r3
                r1 = r1 & r2
                int r2 = (int) r11
                int r3 = android.support.v4.media.session.h.h()
                int r4 = ~r3
                r5 = -134299905(0xfffffffff7febeff, float:-1.03337286E34)
                r4 = r4 | r5
                int r4 = ~r4
                r5 = -370180149(0xffffffffe9ef7fcb, float:-3.6192095E25)
                r5 = r5 | r3
                int r5 = ~r5
                r4 = r4 | r5
                int r4 = r4 * -302
                r5 = -1924631641(0xffffffff8d4873a7, float:-6.176897E-31)
                int r4 = r4 + r5
                r5 = -134299905(0xfffffffff7febeff, float:-1.03337286E34)
                r5 = r5 | r3
                int r5 = ~r5
                int r5 = r5 * -604
                int r5 = r5 + r4
                r4 = -504480053(0xffffffffe1ee3ecb, float:-5.4935622E20)
                r3 = r3 | r4
                int r3 = ~r3
                r4 = 562566209(0x21881441, float:9.22108E-19)
                r3 = r3 | r4
                int r3 = r3 * 302
                int r3 = r3 + r5
                r2 = r2 & r3
                r1 = r1 | r2
                if (r1 == 0) goto L_0x398f
                int r1 = f11563g
                r2 = r1 | 99
                r3 = 1
                int r2 = r2 << r3
                r1 = r1 ^ 99
                int r2 = r2 - r1
                int r2 = r2 % 128
                f11564h = r2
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
                r4 = 279(0x117, float:3.91E-43)
                r2[r3] = r4
                r2 = 0
                r1[r3] = r2
                long r2 = android.os.Process.getElapsedCpuTime()
                int r3 = (int) r2
                int r2 = ~r3
                r4 = 216022775(0xce03ef7, float:3.455056E-31)
                r5 = r4 | r2
                int r5 = ~r5
                r6 = -484540416(0xffffffffe31e8000, float:-2.923809E21)
                r5 = r5 | r6
                int r5 = r5 * 98
                r6 = 1497444262(0x59412fa6, float:3.39856628E15)
                int r5 = r5 + r6
                r6 = -469858160(0xffffffffe3fe8890, float:-9.390627E21)
                r2 = r2 | r6
                int r2 = ~r2
                r2 = r2 | r4
                r6 = 469858159(0x1c01776f, float:4.2836884E-22)
                r6 = r6 | r3
                int r6 = ~r6
                r2 = r2 | r6
                int r2 = r2 * -49
                int r2 = r2 + r5
                r3 = r3 | r4
                int r3 = ~r3
                r4 = 14682256(0xe00890, float:2.0574223E-38)
                r3 = r3 | r4
                int r3 = r3 * 49
                int r3 = r3 + r2
                r2 = 16
                r4 = r3 & 16
                r2 = r2 | r3
                int r4 = r4 + r2
                r2 = 745564202(0x2c70682a, float:3.4163874E-12)
                r3 = r4 ^ r2
                r2 = r2 & r4
                r4 = 1
                int r2 = r2 << r4
                int r3 = r3 + r2
                r2 = 13
                int r2 = r3 << 13
                int r4 = ~r2
                r4 = r4 & r3
                int r3 = ~r3
                r2 = r2 & r3
                r2 = r2 | r4
                r3 = 17
                int r3 = r2 >>> 17
                r4 = r2 & r3
                int r4 = ~r4
                r2 = r2 | r3
                r2 = r2 & r4
                r3 = 5
                int r3 = r2 << 5
                r2 = r2 ^ r3
                r3 = 1
                r3 = r1[r3]
                int[] r3 = (int[]) r3
                r4 = 0
                r3[r4] = r2
                return r1
            L_0x398f:
                r1 = 4
                java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch:{ all -> 0x004b }
                r1 = 16777216(0x1000000, float:2.3509887E-38)
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x004b }
                r3 = 3
                r2[r3] = r1     // Catch:{ all -> 0x004b }
                r1 = 745564202(0x2c70682a, float:3.4163874E-12)
                java.lang.Integer r3 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x004b }
                r1 = 2
                r2[r1] = r3     // Catch:{ all -> 0x004b }
                r1 = 1
                r2[r1] = r71     // Catch:{ all -> 0x004b }
                r1 = 0
                java.lang.Integer r3 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x004b }
                r2[r1] = r3     // Catch:{ all -> 0x004b }
                r1 = 2007935931(0x77aeabbb, float:7.0854903E33)
                java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x004b }
                if (r1 != 0) goto L_0x3a11
                long r3 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x004b }
                r5 = 0
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                r3 = 23
                int r40 = r1 + 23
                int r1 = android.text.TextUtils.getTrimmedLength(r7)     // Catch:{ all -> 0x004b }
                r3 = 35514(0x8aba, float:4.9766E-41)
                int r1 = r1 + r3
                char r1 = (char) r1     // Catch:{ all -> 0x004b }
                int r3 = android.widget.ExpandableListView.getPackedPositionType(r5)     // Catch:{ all -> 0x004b }
                int r3 = 2089 - r3
                int r4 = android.text.TextUtils.getTrimmedLength(r7)     // Catch:{ all -> 0x004b }
                r8 = 24
                int r4 = r4 + r8
                int r5 = android.widget.ExpandableListView.getPackedPositionChild(r5)     // Catch:{ all -> 0x004b }
                r6 = -1
                int r5 = -1 - r5
                char r5 = (char) r5     // Catch:{ all -> 0x004b }
                r6 = 0
                int r7 = android.text.TextUtils.getOffsetAfter(r7, r6)     // Catch:{ all -> 0x004b }
                int r7 = r7 + 2065
                java.lang.Object r4 = com.facetec.sdk.jf.e(r4, r5, r7)     // Catch:{ all -> 0x004b }
                java.lang.Class r4 = (java.lang.Class) r4     // Catch:{ all -> 0x004b }
                r5 = 4
                java.lang.Class[] r5 = new java.lang.Class[r5]     // Catch:{ all -> 0x004b }
                java.lang.Class r6 = java.lang.Integer.TYPE     // Catch:{ all -> 0x004b }
                r7 = 0
                r5[r7] = r6     // Catch:{ all -> 0x004b }
                r7 = 1
                r5[r7] = r4     // Catch:{ all -> 0x004b }
                r4 = 2
                r5[r4] = r6     // Catch:{ all -> 0x004b }
                r4 = 3
                r5[r4] = r6     // Catch:{ all -> 0x004b }
                r43 = -1489637483(0xffffffffa735ef95, float:-2.5248674E-15)
                r44 = 0
                r45 = 0
                r41 = r1
                r42 = r3
                r46 = r5
                java.lang.Object r1 = com.facetec.sdk.jf.c(r40, r41, r42, r43, r44, r45, r46)     // Catch:{ all -> 0x004b }
            L_0x3a11:
                java.lang.reflect.Constructor r1 = (java.lang.reflect.Constructor) r1     // Catch:{ all -> 0x004b }
                java.lang.Object r1 = r1.newInstance(r2)     // Catch:{ all -> 0x004b }
                int r2 = f11564h
                int r2 = r2 + 5
                int r2 = r2 % 128
                f11563g = r2
                int r2 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x3ad2 }
                r3 = 16
                int r2 = r2 >> r3
                int r2 = -r2
                r3 = r2 ^ 127(0x7f, float:1.78E-43)
                r2 = r2 & 127(0x7f, float:1.78E-43)
                r4 = 1
                int r2 = r2 << r4
                int r3 = r3 + r2
                java.lang.String r2 = "¥¤"
                java.lang.Object[] r5 = new java.lang.Object[r4]     // Catch:{ all -> 0x3ad2 }
                r4 = 0
                l(r4, r4, r3, r2, r5)     // Catch:{ all -> 0x3ad2 }
                r2 = 0
                r3 = r5[r2]     // Catch:{ all -> 0x3ad2 }
                java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x3ad2 }
                java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ all -> 0x3ad2 }
                java.lang.String r4 = "\u0001\u0000\u0001\u0001\u0001"
                r5 = 333(0x14d, float:4.67E-43)
                r6 = 75
                r7 = 5
                int[] r5 = new int[]{r5, r7, r6, r2}     // Catch:{ all -> 0x3ad2 }
                r6 = 1
                java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ all -> 0x3ad2 }
                k(r6, r4, r5, r7)     // Catch:{ all -> 0x3ad2 }
                r4 = r7[r2]     // Catch:{ all -> 0x3ad2 }
                java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x3ad2 }
                r2 = 0
                java.lang.reflect.Method r3 = r3.getMethod(r4, r2)     // Catch:{ all -> 0x3ad2 }
                r3.invoke(r1, r2)     // Catch:{ all -> 0x3ad2 }
                r1 = 4
                java.lang.Object[] r1 = new java.lang.Object[r1]
                int[] r2 = new int[r6]
                r1[r6] = r2
                int[] r2 = new int[r6]
                r3 = 2
                r1[r3] = r2
                int[] r3 = new int[r6]
                r4 = 3
                r1[r4] = r3
                int[] r3 = (int[]) r3
                r4 = 0
                r3[r4] = r4
                int[] r2 = (int[]) r2
                r2[r4] = r4
                r2 = 0
                r1[r4] = r2
                r2 = 836559999(0x31dce47f, float:6.4288197E-9)
                int r2 = android.support.v4.media.session.h.i(r2)
                int r3 = ~r2
                r4 = -49679969(0xfffffffffd09f19f, float:-1.1459925E37)
                r4 = r4 | r3
                int r4 = ~r4
                r5 = 303515352(0x121746d8, float:4.773452E-28)
                r4 = r4 | r5
                int r4 = r4 * -328
                r6 = -1951674117(0xffffffff8babd0fb, float:-6.6181243E-32)
                int r4 = r4 + r6
                r5 = r5 | r2
                int r5 = r5 * 164
                int r5 = r5 + r4
                r4 = 49679968(0x2f60e60, float:3.6154702E-37)
                r2 = r2 | r4
                int r2 = ~r2
                r4 = 268517528(0x10014098, float:2.5490525E-29)
                r2 = r2 | r4
                r4 = -14682145(0xffffffffff1ff7df, float:-2.1263427E38)
                r3 = r3 | r4
                int r3 = ~r3
                r2 = r2 | r3
                int r2 = r2 * 164
                int r2 = r2 + r5
                int r2 = -r2
                int r2 = -r2
                r3 = 745564202(0x2c70682a, float:3.4163874E-12)
                r4 = r2 & r3
                r2 = r2 | r3
                int r4 = r4 + r2
                r2 = 13
                int r2 = r4 << 13
                int r3 = ~r2
                r3 = r3 & r4
                int r4 = ~r4
                r2 = r2 & r4
                r2 = r2 | r3
                r3 = 17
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
            L_0x3ad2:
                r0 = move-exception
                r1 = r0
                java.lang.Throwable r2 = r1.getCause()
                if (r2 == 0) goto L_0x3adb
                throw r2
            L_0x3adb:
                throw r1
            L_0x3adc:
                int r1 = f11563g
                r2 = r1 | 71
                r3 = 1
                int r2 = r2 << r3
                r1 = r1 ^ 71
                int r2 = r2 - r1
                int r2 = r2 % 128
                f11564h = r2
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
                r4 = 275(0x113, float:3.85E-43)
                r2[r3] = r4
                r2 = 0
                r1[r3] = r2
                int r2 = android.support.v4.media.session.h.h()
                r3 = -1037965836(0xffffffffc221e5f4, float:-40.474564)
                r4 = r3 | r2
                int r4 = ~r4
                r5 = 289544712(0x11421a08, float:1.5311923E-28)
                r4 = r4 | r5
                r5 = 784130451(0x2ebce193, float:8.58932E-11)
                r5 = r5 | r2
                int r5 = ~r5
                r4 = r4 | r5
                int r4 = r4 * -880
                r5 = 290673031(0x11535187, float:1.6670088E-28)
                int r4 = r4 + r5
                int r5 = ~r2
                r3 = r3 | r5
                int r3 = ~r3
                r5 = -784130452(0xffffffffd1431e6c, float:-5.2376814E10)
                r3 = r3 | r5
                r5 = 1037965835(0x3dde1a0b, float:0.10844811)
                r2 = r2 | r5
                int r2 = ~r2
                r3 = r3 | r2
                int r3 = r3 * -880
                int r3 = r3 + r4
                int r2 = r2 * 880
                int r2 = r2 + r3
                int r3 = com.facetec.sdk.dx.d()
                int r4 = r2 * 306
                r5 = 5506(0x1582, float:7.716E-42)
                r6 = r5 & r4
                r4 = r4 | r5
                int r6 = r6 + r4
                r4 = 16
                r5 = r2 ^ 16
                r7 = r2 & 16
                r5 = r5 | r7
                int r5 = ~r5
                r7 = r3 ^ 16
                r8 = r3 & 16
                r4 = r7 | r8
                int r4 = ~r4
                r7 = r5 ^ r4
                r4 = r4 & r5
                r4 = r4 | r7
                int r4 = r4 * 305
                int r4 = ~r4
                int r6 = r6 - r4
                r4 = 1
                int r6 = r6 - r4
                int r2 = ~r2
                int r3 = ~r3
                r4 = 16
                r5 = r3 ^ 16
                r3 = r3 & r4
                r3 = r3 | r5
                int r3 = ~r3
                r4 = r2 ^ r3
                r2 = r2 & r3
                r2 = r2 | r4
                int r2 = r2 * 305
                int r2 = -r2
                int r2 = -r2
                r3 = r6 ^ r2
                r2 = r2 & r6
                r4 = 1
                int r2 = r2 << r4
                int r3 = r3 + r2
                int r2 = -r3
                int r2 = -r2
                r3 = 745564202(0x2c70682a, float:3.4163874E-12)
                r5 = r2 | r3
                int r5 = r5 << r4
                r2 = r2 ^ r3
                int r5 = r5 - r2
                r2 = 13
                int r2 = r5 << 13
                r2 = r2 ^ r5
                r3 = 17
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
            L_0x3b9a:
                int r2 = f11563g
                r3 = r2 ^ 95
                r2 = r2 & 95
                r4 = 1
                int r2 = r2 << r4
                int r3 = r3 + r2
                int r3 = r3 % 128
                f11564h = r3
                r2 = 4
                java.lang.Object[] r2 = new java.lang.Object[r2]
                int[] r3 = new int[r4]
                r2[r4] = r3
                int[] r3 = new int[r4]
                r5 = 2
                r2[r5] = r3
                int[] r5 = new int[r4]
                r4 = 3
                r2[r4] = r5
                int[] r5 = (int[]) r5
                r4 = 0
                r5[r4] = r4
                int[] r3 = (int[]) r3
                r3[r4] = r1
                r1 = 0
                r2[r4] = r1
                int r1 = android.os.Process.myTid()
                int r1 = ~r1
                r3 = 218467532(0xd058ccc, float:4.1153267E-31)
                r3 = r3 | r1
                int r3 = ~r3
                r4 = -472302917(0xffffffffe3d93abb, float:-8.014351E21)
                r3 = r3 | r4
                int r3 = r3 * -983
                r5 = -789980312(0xffffffffd0e9db68, float:-3.13877627E10)
                int r3 = r3 + r5
                r1 = r1 | r4
                int r1 = ~r1
                r4 = 201622596(0xc048444, float:1.0208712E-31)
                r1 = r1 | r4
                int r1 = r1 * 983
                int r1 = r1 + r3
                r3 = 16
                r4 = r1 & 16
                r1 = r1 | r3
                int r4 = r4 + r1
                int r1 = -r4
                int r1 = -r1
                r3 = 745564202(0x2c70682a, float:3.4163874E-12)
                r4 = r1 & r3
                r1 = r1 | r3
                int r4 = r4 + r1
                r1 = 13
                int r1 = r4 << 13
                int r3 = ~r1
                r3 = r3 & r4
                int r4 = ~r4
                r1 = r1 & r4
                r1 = r1 | r3
                r3 = 17
                int r3 = r1 >>> 17
                int r4 = ~r3
                r4 = r4 & r1
                int r1 = ~r1
                r1 = r1 & r3
                r1 = r1 | r4
                r3 = 5
                int r3 = r1 << 5
                int r4 = ~r3
                r4 = r4 & r1
                int r1 = ~r1
                r1 = r1 & r3
                r1 = r1 | r4
                r3 = 1
                r3 = r2[r3]
                int[] r3 = (int[]) r3
                r4 = 0
                r3[r4] = r1
                return r2
            L_0x3c13:
                r1 = 4
                java.lang.Object[] r1 = new java.lang.Object[r1]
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
                long r2 = android.os.SystemClock.uptimeMillis()
                int r3 = (int) r2
                r2 = 741486395(0x2c322f3b, float:2.532154E-12)
                r2 = r2 | r3
                int r2 = ~r2
                r4 = -1026752508(0xffffffffc2cd0004, float:-102.50003)
                r4 = r4 | r2
                int r4 = r4 * -814
                r5 = 1368832321(0x5196b941, float:8.0919142E10)
                int r4 = r4 + r5
                int r5 = ~r3
                r6 = 487651011(0x1d10f6c3, float:1.9185814E-21)
                r5 = r5 | r6
                int r5 = ~r5
                r6 = 202384899(0xc102603, float:1.1104795E-31)
                r5 = r5 | r6
                r2 = r2 | r5
                int r2 = r2 * 407
                int r2 = r2 + r4
                r4 = -741486396(0xffffffffd3cdd0c4, float:-1.7679416E12)
                r4 = r4 | r3
                int r4 = ~r4
                r4 = r4 | r6
                r5 = -487651012(0xffffffffe2ef093c, float:-2.2047186E21)
                r3 = r3 | r5
                int r3 = ~r3
                r3 = r3 | r4
                r4 = 407(0x197, float:5.7E-43)
                r5 = -16
                int r2 = android.support.v4.media.session.h.z(r3, r4, r2, r5)
                r3 = 745564202(0x2c70682a, float:3.4163874E-12)
                r4 = r2 | r3
                r5 = 1
                int r4 = r4 << r5
                r2 = r2 ^ r3
                int r4 = r4 - r2
                r2 = 13
                int r2 = r4 << 13
                r3 = r4 & r2
                int r3 = ~r3
                r2 = r2 | r4
                r2 = r2 & r3
                r3 = 17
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
                r4 = 1
                r3 = r1[r4]
                int[] r3 = (int[]) r3
                r5 = 0
                r3[r5] = r2
                return r1
            L_0x3c93:
                r1 = 4
                r4 = 1
                r5 = 0
                java.lang.Object[] r1 = new java.lang.Object[r1]
                int[] r2 = new int[r4]
                r1[r4] = r2
                int[] r2 = new int[r4]
                r6 = 2
                r1[r6] = r2
                int[] r6 = new int[r4]
                r4 = 3
                r1[r4] = r6
                int[] r6 = (int[]) r6
                r6[r5] = r5
                int[] r2 = (int[]) r2
                r2[r5] = r3
                r2 = 0
                r1[r5] = r2
                long r2 = android.os.SystemClock.elapsedRealtime()
                int r3 = (int) r2
                r2 = 892407599(0x35310f2f, float:6.5959733E-7)
                r2 = r2 | r3
                int r2 = ~r2
                r3 = -322886041(0xffffffffecc12667, float:-1.8680323E27)
                r3 = r3 | r2
                int r3 = r3 * -658
                r4 = -1715271499(0xffffffff99c308b5, float:-2.0166044E-23)
                int r3 = r3 + r4
                r4 = -926932928(0xffffffffc8c02040, float:-393474.0)
                r2 = r2 | r4
                int r2 = r2 * 658
                int r2 = r2 + r3
                int r3 = com.facetec.sdk.fd.c.e()
                int r4 = r2 * 367
                int r4 = ~r4
                int r4 = 5871 - r4
                r5 = 16
                r6 = r2 | 16
                int r6 = r6 * -366
                r7 = r4 ^ r6
                r4 = r4 & r6
                r6 = 1
                int r4 = r4 << r6
                int r7 = r7 + r4
                int r4 = ~r2
                r8 = r4 | r3
                int r8 = ~r8
                r8 = r8 | r5
                int r8 = r8 * -366
                int r8 = ~r8
                int r7 = r7 - r8
                int r7 = r7 - r6
                r6 = -17
                r2 = r2 | r6
                int r2 = ~r2
                r6 = r4 ^ 16
                r4 = r4 & r5
                r4 = r4 | r6
                r5 = r4 ^ r3
                r3 = r3 & r4
                r3 = r3 | r5
                int r3 = ~r3
                r2 = r2 | r3
                int r2 = r2 * 366
                int r2 = r2 + r7
                int r3 = com.facetec.sdk.fh.c.c()
                int r4 = r2 * -1975
                r5 = -1371379134(0xffffffffae426a42, float:-4.420487E-11)
                r6 = r4 ^ r5
                r4 = r4 & r5
                r5 = 1
                int r4 = r4 << r5
                int r6 = r6 + r4
                int r4 = ~r2
                r7 = 745564202(0x2c70682a, float:3.4163874E-12)
                r4 = r4 | r7
                int r4 = ~r4
                r7 = r3 ^ r4
                r4 = r4 & r3
                r4 = r4 | r7
                r7 = 988(0x3dc, float:1.384E-42)
                int r4 = r4 * 988
                r7 = r6 | r4
                int r7 = r7 << r5
                r4 = r4 ^ r6
                int r7 = r7 - r4
                r4 = -745564203(0xffffffffd38f97d5, float:-1.23345528E12)
                r5 = r4 ^ r2
                r4 = r4 & r2
                r4 = r4 | r5
                int r4 = ~r4
                int r5 = ~r3
                r6 = r5 ^ r2
                r5 = r5 & r2
                r5 = r5 | r6
                int r5 = ~r5
                r6 = r4 ^ r5
                r4 = r4 & r5
                r4 = r4 | r6
                int r4 = r4 * -1976
                int r4 = -r4
                int r4 = -r4
                int r4 = ~r4
                int r7 = r7 - r4
                r4 = 1
                int r7 = r7 - r4
                int r2 = ~r2
                r4 = 745564202(0x2c70682a, float:3.4163874E-12)
                r5 = r2 ^ r4
                r2 = r2 & r4
                r2 = r2 | r5
                int r2 = ~r2
                r5 = -745564203(0xffffffffd38f97d5, float:-1.23345528E12)
                r5 = r5 | r3
                int r5 = ~r5
                r2 = r2 | r5
                int r3 = ~r3
                r5 = r3 ^ r4
                r3 = r3 & r4
                r3 = r3 | r5
                int r3 = ~r3
                r4 = r2 ^ r3
                r2 = r2 & r3
                r2 = r2 | r4
                r3 = 988(0x3dc, float:1.384E-42)
                int r2 = r2 * 988
                int r2 = r2 + r7
                r3 = 13
                int r3 = r2 << 13
                int r4 = ~r3
                r4 = r4 & r2
                int r2 = ~r2
                r2 = r2 & r3
                r2 = r2 | r4
                r3 = 17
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
            L_0x3d79:
                java.lang.Throwable r2 = r1.getCause()
                if (r2 == 0) goto L_0x3d80
                throw r2
            L_0x3d80:
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.gd.AnonymousClass1.a$596e44df(java.lang.Object):java.lang.Object[]");
        }

        /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static void i(int r6, byte r7, byte r8, java.lang.Object[] r9) {
            /*
                int r7 = r7 * 3
                int r0 = r7 + 1
                int r6 = r6 * 2
                int r6 = r6 + 4
                int r8 = r8 + 97
                byte[] r1 = $$a
                byte[] r0 = new byte[r0]
                r2 = 0
                if (r1 != 0) goto L_0x0015
                r4 = r8
                r3 = 0
                r8 = r6
                goto L_0x002a
            L_0x0015:
                r3 = 0
                r5 = r8
                r8 = r6
                r6 = r5
            L_0x0019:
                byte r4 = (byte) r6
                r0[r3] = r4
                if (r3 != r7) goto L_0x0026
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                r9[r2] = r6
                return
            L_0x0026:
                byte r4 = r1[r8]
                int r3 = r3 + 1
            L_0x002a:
                int r4 = -r4
                int r6 = r6 + r4
                int r8 = r8 + 1
                goto L_0x0019
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.gd.AnonymousClass1.i(int, byte, byte, java.lang.Object[]):void");
        }

        public static void init$0() {
            $$a = new byte[]{126, -13, -80, -84};
            $$b = HttpStatus.HTTP_OK;
        }

        public static void init$1() {
            $$c = new byte[]{28, 112, -42, 17};
            $$d = 220;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v14, resolved type: byte[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v15, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v16, resolved type: java.lang.String} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static void k(boolean r24, java.lang.String r25, int[] r26, java.lang.Object[] r27) {
            /*
                r0 = r25
                r1 = 5
                r2 = 2
                r3 = 0
                r4 = 1
                if (r0 == 0) goto L_0x000e
                java.lang.String r5 = "ISO-8859-1"
                byte[] r0 = r0.getBytes(r5)
            L_0x000e:
                byte[] r0 = (byte[]) r0
                com.facetec.sdk.hd r5 = new com.facetec.sdk.hd
                r5.<init>()
                r6 = r26[r3]
                r7 = r26[r4]
                r8 = r26[r2]
                r9 = 3
                r10 = r26[r9]
                char[] r11 = f11561d
                if (r11 == 0) goto L_0x0098
                int r13 = r11.length
                char[] r14 = new char[r13]
                int r15 = $11
                int r15 = r15 + 25
                int r15 = r15 % 128
                $10 = r15
                r15 = 0
            L_0x002e:
                if (r15 >= r13) goto L_0x0097
                char r16 = r11[r15]
                java.lang.Integer r16 = java.lang.Integer.valueOf(r16)     // Catch:{ all -> 0x007b }
                java.lang.Object[] r9 = new java.lang.Object[r4]     // Catch:{ all -> 0x007b }
                r9[r3] = r16     // Catch:{ all -> 0x007b }
                r16 = 127723732(0x79ce8d4, float:2.3609115E-34)
                java.lang.Object r16 = com.facetec.sdk.jf.c((int) r16)     // Catch:{ all -> 0x007b }
                if (r16 != 0) goto L_0x007e
                int r16 = android.graphics.Color.argb(r3, r3, r3, r3)     // Catch:{ all -> 0x007b }
                int r17 = 31 - r16
                int r16 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x007b }
                int r2 = r16 >> 16
                int r2 = r2 + 16304
                char r2 = (char) r2     // Catch:{ all -> 0x007b }
                int r16 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x007b }
                int r12 = r16 >> 16
                int r12 = 1100 - r12
                byte r3 = (byte) r1     // Catch:{ all -> 0x007b }
                int r4 = r3 + -5
                byte r4 = (byte) r4     // Catch:{ all -> 0x007b }
                byte r1 = (byte) r4     // Catch:{ all -> 0x007b }
                java.lang.String r22 = $$e(r3, r4, r1)     // Catch:{ all -> 0x007b }
                r1 = 1
                java.lang.Class[] r3 = new java.lang.Class[r1]     // Catch:{ all -> 0x007b }
                java.lang.Class r1 = java.lang.Integer.TYPE     // Catch:{ all -> 0x007b }
                r4 = 0
                r3[r4] = r1     // Catch:{ all -> 0x007b }
                r20 = -687362822(0xffffffffd707acfa, float:-1.49176998E14)
                r21 = 0
                r18 = r2
                r19 = r12
                r23 = r3
                java.lang.Object r16 = com.facetec.sdk.jf.c(r17, r18, r19, r20, r21, r22, r23)     // Catch:{ all -> 0x007b }
                goto L_0x007e
            L_0x007b:
                r0 = move-exception
                goto L_0x01d5
            L_0x007e:
                r1 = r16
                java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x007b }
                r2 = 0
                java.lang.Object r1 = r1.invoke(r2, r9)     // Catch:{ all -> 0x007b }
                java.lang.Character r1 = (java.lang.Character) r1     // Catch:{ all -> 0x007b }
                char r1 = r1.charValue()     // Catch:{ all -> 0x007b }
                r14[r15] = r1
                r1 = 1
                int r15 = r15 + r1
                r1 = 5
                r2 = 2
                r3 = 0
                r4 = 1
                r9 = 3
                goto L_0x002e
            L_0x0097:
                r11 = r14
            L_0x0098:
                char[] r1 = new char[r7]
                r2 = 0
                java.lang.System.arraycopy(r11, r6, r1, r2, r7)
                if (r0 == 0) goto L_0x01de
                int r2 = $10
                int r2 = r2 + 13
                int r3 = r2 % 128
                $11 = r3
                r3 = 2
                int r2 = r2 % r3
                if (r2 != 0) goto L_0x00b3
                char[] r2 = new char[r7]
                r3 = 1
            L_0x00af:
                r5.f11799a = r3
                r3 = 0
                goto L_0x00b7
            L_0x00b3:
                char[] r2 = new char[r7]
                r3 = 0
                goto L_0x00af
            L_0x00b7:
                int r4 = r5.f11799a
                if (r4 >= r7) goto L_0x01dd
                int r6 = $11
                r9 = 3
                int r6 = r6 + r9
                int r6 = r6 % 128
                $10 = r6
                byte r6 = r0[r4]
                java.lang.String r11 = ""
                r12 = 1
                if (r6 != r12) goto L_0x012c
                char r6 = r1[r4]
                r13 = 2
                java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x007b }
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x007b }
                r14[r12] = r3     // Catch:{ all -> 0x007b }
                java.lang.Integer r3 = java.lang.Integer.valueOf(r6)     // Catch:{ all -> 0x007b }
                r6 = 0
                r14[r6] = r3     // Catch:{ all -> 0x007b }
                r3 = 1156791717(0x44f33da5, float:1945.9264)
                java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x007b }
                if (r3 != 0) goto L_0x0114
                int r3 = android.text.TextUtils.indexOf(r11, r11, r6, r6)     // Catch:{ all -> 0x007b }
                int r15 = 24 - r3
                r12 = 0
                int r3 = android.widget.ExpandableListView.getPackedPositionGroup(r12)     // Catch:{ all -> 0x007b }
                char r3 = (char) r3     // Catch:{ all -> 0x007b }
                int r6 = android.os.Process.myTid()     // Catch:{ all -> 0x007b }
                int r6 = r6 >> 22
                int r17 = 48 - r6
                java.lang.String r20 = "s"
                r6 = 2
                java.lang.Class[] r12 = new java.lang.Class[r6]     // Catch:{ all -> 0x007b }
                java.lang.Class r6 = java.lang.Integer.TYPE     // Catch:{ all -> 0x007b }
                r13 = 0
                r12[r13] = r6     // Catch:{ all -> 0x007b }
                r13 = 1
                r12[r13] = r6     // Catch:{ all -> 0x007b }
                r18 = -1805092469(0xffffffff9468798b, float:-1.1736977E-26)
                r19 = 0
                r16 = r3
                r21 = r12
                java.lang.Object r3 = com.facetec.sdk.jf.c(r15, r16, r17, r18, r19, r20, r21)     // Catch:{ all -> 0x007b }
            L_0x0114:
                java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x007b }
                r6 = 0
                java.lang.Object r3 = r3.invoke(r6, r14)     // Catch:{ all -> 0x007b }
                java.lang.Character r3 = (java.lang.Character) r3     // Catch:{ all -> 0x007b }
                char r3 = r3.charValue()     // Catch:{ all -> 0x007b }
                r2[r4] = r3
                int r3 = $11
                int r3 = r3 + 59
                int r3 = r3 % 128
                $10 = r3
                goto L_0x0185
            L_0x012c:
                char r6 = r1[r4]
                r12 = 2
                java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ all -> 0x007b }
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x007b }
                r12 = 1
                r13[r12] = r3     // Catch:{ all -> 0x007b }
                java.lang.Integer r3 = java.lang.Integer.valueOf(r6)     // Catch:{ all -> 0x007b }
                r6 = 0
                r13[r6] = r3     // Catch:{ all -> 0x007b }
                r3 = -618215645(0xffffffffdb26c723, float:-4.6943799E16)
                java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x007b }
                if (r3 != 0) goto L_0x0176
                int r3 = android.graphics.drawable.Drawable.resolveOpacity(r6, r6)     // Catch:{ all -> 0x007b }
                int r14 = r3 + 24
                int r3 = android.os.Process.myTid()     // Catch:{ all -> 0x007b }
                int r3 = r3 >> 22
                char r15 = (char) r3     // Catch:{ all -> 0x007b }
                double r16 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r6)     // Catch:{ all -> 0x007b }
                r18 = 0
                int r3 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
                int r16 = r3 + 48
                java.lang.String r19 = "q"
                r3 = 2
                java.lang.Class[] r12 = new java.lang.Class[r3]     // Catch:{ all -> 0x007b }
                java.lang.Class r3 = java.lang.Integer.TYPE     // Catch:{ all -> 0x007b }
                r12[r6] = r3     // Catch:{ all -> 0x007b }
                r6 = 1
                r12[r6] = r3     // Catch:{ all -> 0x007b }
                r17 = 196969229(0xbbd830d, float:7.2997335E-32)
                r18 = 0
                r20 = r12
                java.lang.Object r3 = com.facetec.sdk.jf.c(r14, r15, r16, r17, r18, r19, r20)     // Catch:{ all -> 0x007b }
            L_0x0176:
                java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x007b }
                r6 = 0
                java.lang.Object r3 = r3.invoke(r6, r13)     // Catch:{ all -> 0x007b }
                java.lang.Character r3 = (java.lang.Character) r3     // Catch:{ all -> 0x007b }
                char r3 = r3.charValue()     // Catch:{ all -> 0x007b }
                r2[r4] = r3
            L_0x0185:
                int r3 = r5.f11799a
                char r3 = r2[r3]
                r4 = 2
                java.lang.Object[] r6 = new java.lang.Object[r4]     // Catch:{ all -> 0x007b }
                r4 = 1
                r6[r4] = r5     // Catch:{ all -> 0x007b }
                r4 = 0
                r6[r4] = r5     // Catch:{ all -> 0x007b }
                r4 = -1772808291(0xffffffff9655179d, float:-1.7213454E-25)
                java.lang.Object r4 = com.facetec.sdk.jf.c((int) r4)     // Catch:{ all -> 0x007b }
                if (r4 != 0) goto L_0x01cd
                int r4 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x007b }
                int r4 = r4 >> 8
                int r12 = 24 - r4
                int r4 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x007b }
                int r4 = r4 >> 16
                char r13 = (char) r4     // Catch:{ all -> 0x007b }
                r4 = 0
                int r11 = android.text.TextUtils.indexOf(r11, r11, r4, r4)     // Catch:{ all -> 0x007b }
                int r14 = r11 + 617
                byte r11 = (byte) r4     // Catch:{ all -> 0x007b }
                byte r15 = (byte) r11     // Catch:{ all -> 0x007b }
                byte r9 = (byte) r15     // Catch:{ all -> 0x007b }
                java.lang.String r17 = $$e(r11, r15, r9)     // Catch:{ all -> 0x007b }
                r9 = 2
                java.lang.Class[] r11 = new java.lang.Class[r9]     // Catch:{ all -> 0x007b }
                java.lang.Class<java.lang.Object> r9 = java.lang.Object.class
                r11[r4] = r9     // Catch:{ all -> 0x007b }
                r4 = 1
                r11[r4] = r9     // Catch:{ all -> 0x007b }
                r15 = 1187926963(0x46ce53b3, float:26409.85)
                r16 = 0
                r18 = r11
                java.lang.Object r4 = com.facetec.sdk.jf.c(r12, r13, r14, r15, r16, r17, r18)     // Catch:{ all -> 0x007b }
            L_0x01cd:
                java.lang.reflect.Method r4 = (java.lang.reflect.Method) r4     // Catch:{ all -> 0x007b }
                r9 = 0
                r4.invoke(r9, r6)     // Catch:{ all -> 0x007b }
                goto L_0x00b7
            L_0x01d5:
                java.lang.Throwable r1 = r0.getCause()
                if (r1 == 0) goto L_0x01dc
                throw r1
            L_0x01dc:
                throw r0
            L_0x01dd:
                r1 = r2
            L_0x01de:
                if (r10 <= 0) goto L_0x01f7
                int r0 = $11
                int r0 = r0 + 63
                int r0 = r0 % 128
                $10 = r0
                char[] r0 = new char[r7]
                r2 = 0
                java.lang.System.arraycopy(r1, r2, r0, r2, r7)
                int r3 = r7 - r10
                java.lang.System.arraycopy(r0, r2, r1, r3, r10)
                java.lang.System.arraycopy(r0, r10, r1, r2, r3)
                goto L_0x01f8
            L_0x01f7:
                r2 = 0
            L_0x01f8:
                if (r24 == 0) goto L_0x0217
                char[] r0 = new char[r7]
                r5.f11799a = r2
            L_0x01fe:
                int r2 = r5.f11799a
                if (r2 >= r7) goto L_0x0216
                int r3 = r7 - r2
                r4 = 1
                int r3 = r3 - r4
                char r3 = r1[r3]
                r0[r2] = r3
                int r2 = r2 + r4
                r5.f11799a = r2
                int r2 = $10
                int r2 = r2 + 11
                int r2 = r2 % 128
                $11 = r2
                goto L_0x01fe
            L_0x0216:
                r1 = r0
            L_0x0217:
                if (r8 <= 0) goto L_0x0234
                r0 = 0
            L_0x021a:
                r5.f11799a = r0
                int r0 = r5.f11799a
                if (r0 >= r7) goto L_0x0234
                int r2 = $11
                int r2 = r2 + 35
                int r2 = r2 % 128
                $10 = r2
                char r2 = r1[r0]
                r3 = 2
                r4 = r26[r3]
                int r2 = r2 - r4
                char r2 = (char) r2
                r1[r0] = r2
                r2 = 1
                int r0 = r0 + r2
                goto L_0x021a
            L_0x0234:
                java.lang.String r0 = new java.lang.String
                r0.<init>(r1)
                r1 = 0
                r27[r1] = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.gd.AnonymousClass1.k(boolean, java.lang.String, int[], java.lang.Object[]):void");
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v15, resolved type: byte[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v16, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v17, resolved type: java.lang.String} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static void l(java.lang.String r22, int[] r23, int r24, java.lang.String r25, java.lang.Object[] r26) {
            /*
                r0 = r23
                r1 = r25
                r2 = 2
                r3 = 0
                r4 = 1
                if (r1 == 0) goto L_0x000f
                java.lang.String r5 = "ISO-8859-1"
                byte[] r1 = r1.getBytes(r5)
            L_0x000f:
                byte[] r1 = (byte[]) r1
                r5 = 0
                if (r22 == 0) goto L_0x0028
                int r6 = $11
                int r6 = r6 + 97
                int r7 = r6 % 128
                $10 = r7
                int r6 = r6 % r2
                if (r6 != 0) goto L_0x0024
                char[] r6 = r22.toCharArray()
                goto L_0x002a
            L_0x0024:
                r22.toCharArray()
                throw r5
            L_0x0028:
                r6 = r22
            L_0x002a:
                char[] r6 = (char[]) r6
                com.facetec.sdk.hj r7 = new com.facetec.sdk.hj
                r7.<init>()
                char[] r8 = f11560c
                java.lang.String r9 = ""
                if (r8 == 0) goto L_0x009f
                int r10 = r8.length
                char[] r11 = new char[r10]
                r12 = 0
            L_0x003b:
                if (r12 >= r10) goto L_0x009e
                char r13 = r8[r12]
                java.lang.Integer r13 = java.lang.Integer.valueOf(r13)     // Catch:{ all -> 0x0085 }
                java.lang.Object[] r14 = new java.lang.Object[r4]     // Catch:{ all -> 0x0085 }
                r14[r3] = r13     // Catch:{ all -> 0x0085 }
                r13 = -1021532692(0xffffffffc31ca5ec, float:-156.64813)
                java.lang.Object r13 = com.facetec.sdk.jf.c((int) r13)     // Catch:{ all -> 0x0085 }
                if (r13 != 0) goto L_0x0088
                int r13 = android.text.TextUtils.getOffsetAfter(r9, r3)     // Catch:{ all -> 0x0085 }
                int r15 = r13 + 23
                int r13 = android.text.TextUtils.getOffsetAfter(r9, r3)     // Catch:{ all -> 0x0085 }
                int r13 = r13 + 7054
                char r13 = (char) r13     // Catch:{ all -> 0x0085 }
                int r2 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x0085 }
                byte r2 = (byte) r2     // Catch:{ all -> 0x0085 }
                int r2 = 1709 - r2
                r5 = 53
                byte r5 = (byte) r5     // Catch:{ all -> 0x0085 }
                byte r4 = (byte) r3     // Catch:{ all -> 0x0085 }
                byte r3 = (byte) r4     // Catch:{ all -> 0x0085 }
                java.lang.String r20 = $$e(r5, r4, r3)     // Catch:{ all -> 0x0085 }
                r3 = 1
                java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch:{ all -> 0x0085 }
                java.lang.Class r3 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0085 }
                r5 = 0
                r4[r5] = r3     // Catch:{ all -> 0x0085 }
                r18 = 327672258(0x1387e1c2, float:3.4301405E-27)
                r19 = 0
                r16 = r13
                r17 = r2
                r21 = r4
                java.lang.Object r13 = com.facetec.sdk.jf.c(r15, r16, r17, r18, r19, r20, r21)     // Catch:{ all -> 0x0085 }
                goto L_0x0088
            L_0x0085:
                r0 = move-exception
                goto L_0x0240
            L_0x0088:
                java.lang.reflect.Method r13 = (java.lang.reflect.Method) r13     // Catch:{ all -> 0x0085 }
                r2 = 0
                java.lang.Object r3 = r13.invoke(r2, r14)     // Catch:{ all -> 0x0085 }
                java.lang.Character r3 = (java.lang.Character) r3     // Catch:{ all -> 0x0085 }
                char r2 = r3.charValue()     // Catch:{ all -> 0x0085 }
                r11[r12] = r2
                r2 = 1
                int r12 = r12 + r2
                r2 = 2
                r3 = 0
                r4 = 1
                r5 = 0
                goto L_0x003b
            L_0x009e:
                r8 = r11
            L_0x009f:
                int r2 = f11558a
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0085 }
                r3 = 1
                java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch:{ all -> 0x0085 }
                r3 = 0
                r4[r3] = r2     // Catch:{ all -> 0x0085 }
                r2 = 1780075504(0x6a19cbf0, float:4.648218E25)
                java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0085 }
                r10 = 0
                if (r2 != 0) goto L_0x00e2
                int r2 = android.graphics.Color.argb(r3, r3, r3, r3)     // Catch:{ all -> 0x0085 }
                int r12 = 24 - r2
                int r2 = android.os.Process.myPid()     // Catch:{ all -> 0x0085 }
                int r2 = r2 >> 22
                int r2 = r2 + 10665
                char r13 = (char) r2     // Catch:{ all -> 0x0085 }
                long r2 = android.os.SystemClock.elapsedRealtimeNanos()     // Catch:{ all -> 0x0085 }
                int r5 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
                int r14 = 238 - r5
                java.lang.String r17 = "D"
                r2 = 1
                java.lang.Class[] r3 = new java.lang.Class[r2]     // Catch:{ all -> 0x0085 }
                java.lang.Class r2 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0085 }
                r5 = 0
                r3[r5] = r2     // Catch:{ all -> 0x0085 }
                r15 = -1165848610(0xffffffffba828fde, float:-9.961089E-4)
                r16 = 0
                r18 = r3
                java.lang.Object r2 = com.facetec.sdk.jf.c(r12, r13, r14, r15, r16, r17, r18)     // Catch:{ all -> 0x0085 }
            L_0x00e2:
                java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0085 }
                r3 = 0
                java.lang.Object r2 = r2.invoke(r3, r4)     // Catch:{ all -> 0x0085 }
                java.lang.Integer r2 = (java.lang.Integer) r2     // Catch:{ all -> 0x0085 }
                int r2 = r2.intValue()     // Catch:{ all -> 0x0085 }
                boolean r3 = f11559b
                r4 = 46
                r5 = 2077780618(0x7bd86a8a, float:2.247394E36)
                java.lang.Class<java.lang.Object> r12 = java.lang.Object.class
                if (r3 == 0) goto L_0x017f
                int r0 = $10
                int r0 = r0 + 59
                int r0 = r0 % 128
                $11 = r0
                int r0 = r1.length
                r7.f11812c = r0
                char[] r0 = new char[r0]
                r3 = 0
                r7.f11811a = r3
            L_0x010a:
                int r3 = r7.f11811a
                int r6 = r7.f11812c
                if (r3 >= r6) goto L_0x0176
                int r9 = $10
                int r9 = r9 + 61
                int r9 = r9 % 128
                $11 = r9
                r9 = 1
                int r6 = r6 - r9
                int r6 = r6 - r3
                byte r6 = r1[r6]
                int r6 = r6 + r24
                char r6 = r8[r6]
                int r6 = r6 - r2
                char r6 = (char) r6
                r0[r3] = r6
                r3 = 2
                java.lang.Object[] r6 = new java.lang.Object[r3]     // Catch:{ all -> 0x0085 }
                r6[r9] = r7     // Catch:{ all -> 0x0085 }
                r3 = 0
                r6[r3] = r7     // Catch:{ all -> 0x0085 }
                java.lang.Object r9 = com.facetec.sdk.jf.c((int) r5)     // Catch:{ all -> 0x0085 }
                if (r9 != 0) goto L_0x0165
                int r9 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x0085 }
                int r9 = r9 >> 16
                int r13 = 24 - r9
                int r9 = android.graphics.Color.rgb(r3, r3, r3)     // Catch:{ all -> 0x0085 }
                r14 = 16777216(0x1000000, float:2.3509887E-38)
                int r9 = r9 + r14
                char r14 = (char) r9     // Catch:{ all -> 0x0085 }
                long r15 = android.os.SystemClock.elapsedRealtimeNanos()     // Catch:{ all -> 0x0085 }
                int r9 = (r15 > r10 ? 1 : (r15 == r10 ? 0 : -1))
                int r15 = r9 + 1488
                byte r9 = (byte) r4     // Catch:{ all -> 0x0085 }
                byte r10 = (byte) r3     // Catch:{ all -> 0x0085 }
                byte r11 = (byte) r10     // Catch:{ all -> 0x0085 }
                java.lang.String r18 = $$e(r9, r10, r11)     // Catch:{ all -> 0x0085 }
                r9 = 2
                java.lang.Class[] r10 = new java.lang.Class[r9]     // Catch:{ all -> 0x0085 }
                r10[r3] = r12     // Catch:{ all -> 0x0085 }
                r3 = 1
                r10[r3] = r12     // Catch:{ all -> 0x0085 }
                r16 = -1421660508(0xffffffffab432ea4, float:-6.9342644E-13)
                r17 = 0
                r19 = r10
                java.lang.Object r9 = com.facetec.sdk.jf.c(r13, r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x0085 }
            L_0x0165:
                java.lang.reflect.Method r9 = (java.lang.reflect.Method) r9     // Catch:{ all -> 0x0085 }
                r3 = 0
                r9.invoke(r3, r6)     // Catch:{ all -> 0x0085 }
                int r3 = $11
                int r3 = r3 + 77
                int r3 = r3 % 128
                $10 = r3
                r10 = 0
                goto L_0x010a
            L_0x0176:
                java.lang.String r1 = new java.lang.String
                r1.<init>(r0)
                r3 = 0
                r26[r3] = r1
                return
            L_0x017f:
                r3 = 0
                boolean r1 = f11562e
                if (r1 == 0) goto L_0x0200
                int r0 = r6.length
                r7.f11812c = r0
                char[] r0 = new char[r0]
                r7.f11811a = r3
            L_0x018b:
                int r1 = r7.f11811a
                int r3 = r7.f11812c
                if (r1 >= r3) goto L_0x01e4
                r10 = 1
                int r3 = r3 - r10
                int r3 = r3 - r1
                char r3 = r6[r3]
                int r3 = r3 - r24
                char r3 = r8[r3]
                int r3 = r3 - r2
                char r3 = (char) r3
                r0[r1] = r3
                r1 = 2
                java.lang.Object[] r3 = new java.lang.Object[r1]     // Catch:{ all -> 0x0085 }
                r3[r10] = r7     // Catch:{ all -> 0x0085 }
                r1 = 0
                r3[r1] = r7     // Catch:{ all -> 0x0085 }
                java.lang.Object r10 = com.facetec.sdk.jf.c((int) r5)     // Catch:{ all -> 0x0085 }
                if (r10 != 0) goto L_0x01db
                r10 = 48
                int r10 = android.text.TextUtils.indexOf(r9, r10, r1, r1)     // Catch:{ all -> 0x0085 }
                int r13 = 23 - r10
                int r10 = android.view.View.resolveSize(r1, r1)     // Catch:{ all -> 0x0085 }
                char r14 = (char) r10     // Catch:{ all -> 0x0085 }
                int r10 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x0085 }
                int r10 = r10 >> 16
                int r15 = r10 + 1489
                byte r10 = (byte) r4     // Catch:{ all -> 0x0085 }
                byte r11 = (byte) r1     // Catch:{ all -> 0x0085 }
                byte r4 = (byte) r11     // Catch:{ all -> 0x0085 }
                java.lang.String r18 = $$e(r10, r11, r4)     // Catch:{ all -> 0x0085 }
                r4 = 2
                java.lang.Class[] r10 = new java.lang.Class[r4]     // Catch:{ all -> 0x0085 }
                r10[r1] = r12     // Catch:{ all -> 0x0085 }
                r1 = 1
                r10[r1] = r12     // Catch:{ all -> 0x0085 }
                r16 = -1421660508(0xffffffffab432ea4, float:-6.9342644E-13)
                r17 = 0
                r19 = r10
                java.lang.Object r10 = com.facetec.sdk.jf.c(r13, r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x0085 }
            L_0x01db:
                java.lang.reflect.Method r10 = (java.lang.reflect.Method) r10     // Catch:{ all -> 0x0085 }
                r1 = 0
                r10.invoke(r1, r3)     // Catch:{ all -> 0x0085 }
                r4 = 46
                goto L_0x018b
            L_0x01e4:
                java.lang.String r1 = new java.lang.String
                r1.<init>(r0)
                int r0 = $11
                int r0 = r0 + 79
                int r2 = r0 % 128
                $10 = r2
                r2 = 2
                int r0 = r0 % r2
                if (r0 == 0) goto L_0x01fc
                r0 = 40
                r3 = 0
                int r0 = r0 / r3
                r26[r3] = r1
                return
            L_0x01fc:
                r3 = 0
                r26[r3] = r1
                return
            L_0x0200:
                int r1 = r0.length
                r7.f11812c = r1
                char[] r1 = new char[r1]
            L_0x0205:
                r7.f11811a = r3
                int r3 = r7.f11811a
                int r4 = r7.f11812c
                if (r3 >= r4) goto L_0x0237
                int r5 = $10
                int r5 = r5 + 41
                int r6 = r5 % 128
                $11 = r6
                r6 = 2
                int r5 = r5 % r6
                if (r5 != 0) goto L_0x0228
                r5 = 1
                int r4 = r4 << r5
                int r4 = r4 << r3
                r4 = r0[r4]
                int r4 = r4 % r24
                char r4 = r8[r4]
                int r4 = r4 - r2
                char r4 = (char) r4
                r1[r3] = r4
                r3 = 0
                goto L_0x0205
            L_0x0228:
                r5 = 1
                int r4 = r4 - r5
                int r4 = r4 - r3
                r4 = r0[r4]
                int r4 = r4 - r24
                char r4 = r8[r4]
                int r4 = r4 - r2
                char r4 = (char) r4
                r1[r3] = r4
                int r3 = r3 + r5
                goto L_0x0205
            L_0x0237:
                java.lang.String r0 = new java.lang.String
                r0.<init>(r1)
                r1 = 0
                r26[r1] = r0
                return
            L_0x0240:
                java.lang.Throwable r1 = r0.getCause()
                if (r1 == 0) goto L_0x0247
                throw r1
            L_0x0247:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.gd.AnonymousClass1.l(java.lang.String, int[], int, java.lang.String, java.lang.Object[]):void");
        }

        public final /* synthetic */ void b(gr grVar, Object obj) {
            f11563g = (f11564h + 13) % 128;
            Number number = (Number) obj;
            if (number == null) {
                grVar.f();
                return;
            }
            grVar.b(number.doubleValue());
            f11564h = (f11563g + 33) % 128;
        }

        public final /* synthetic */ Object b(gm gmVar) {
            if (gmVar.h() != gi.NULL) {
                return Double.valueOf(gmVar.l());
            }
            f11563g = (f11564h + 13) % 128;
            gmVar.m();
            int i6 = f11564h + 21;
            f11563g = i6 % 128;
            if (i6 % 2 != 0) {
                return null;
            }
            throw null;
        }
    };

    /* renamed from: o  reason: collision with root package name */
    public static final ey<BigDecimal> f11547o = new ey<BigDecimal>() {

        /* renamed from: d  reason: collision with root package name */
        public static int f11649d;

        /* renamed from: e  reason: collision with root package name */
        public static int f11650e;

        private static BigDecimal c(gm gmVar) {
            if (gmVar.h() == gi.NULL) {
                gmVar.m();
                return null;
            }
            String f9 = gmVar.f();
            try {
                return new BigDecimal(f9);
            } catch (NumberFormatException e9) {
                StringBuilder s3 = h.s("Failed parsing '", f9, "' as BigDecimal; at path ");
                s3.append(gmVar.q());
                throw new ep(s3.toString(), e9);
            }
        }

        public static int d() {
            int i6 = f11650e;
            int i9 = i6 % 5015438;
            f11650e = i6 + 1;
            if (i9 != 0) {
                return f11649d;
            }
            int myUid = Process.myUid();
            f11649d = myUid;
            return myUid;
        }

        public final /* synthetic */ Object b(gm gmVar) {
            return c(gmVar);
        }

        public final /* bridge */ /* synthetic */ void b(gr grVar, Object obj) {
            grVar.b((Number) (BigDecimal) obj);
        }
    };

    /* renamed from: p  reason: collision with root package name */
    public static final ex f11548p = d(String.class, f11526P);

    /* renamed from: q  reason: collision with root package name */
    public static final ey<fg> f11549q = new ey<fg>() {

        /* renamed from: a  reason: collision with root package name */
        public static int f11565a;

        /* renamed from: d  reason: collision with root package name */
        public static int f11566d;

        public final /* bridge */ /* synthetic */ void b(gr grVar, Object obj) {
            grVar.b((Number) (fg) obj);
        }

        public final /* synthetic */ Object b(gm gmVar) {
            if (gmVar.h() != gi.NULL) {
                return new fg(gmVar.f());
            }
            gmVar.m();
            return null;
        }

        public static int b() {
            int i6 = f11565a;
            int i9 = i6 % 7607524;
            f11565a = i6 + 1;
            if (i9 != 0) {
                return f11566d;
            }
            int myPid = Process.myPid();
            f11566d = myPid;
            return myPid;
        }
    };

    /* renamed from: r  reason: collision with root package name */
    public static final ey<BigInteger> f11550r = new ey<BigInteger>() {

        /* renamed from: b  reason: collision with root package name */
        public static int f11643b;

        /* renamed from: e  reason: collision with root package name */
        public static int f11644e;

        private static BigInteger a(gm gmVar) {
            if (gmVar.h() == gi.NULL) {
                gmVar.m();
                return null;
            }
            String f9 = gmVar.f();
            try {
                return new BigInteger(f9);
            } catch (NumberFormatException e9) {
                StringBuilder s3 = h.s("Failed parsing '", f9, "' as BigInteger; at path ");
                s3.append(gmVar.q());
                throw new ep(s3.toString(), e9);
            }
        }

        public final /* synthetic */ Object b(gm gmVar) {
            return a(gmVar);
        }

        public final /* bridge */ /* synthetic */ void b(gr grVar, Object obj) {
            grVar.b((Number) (BigInteger) obj);
        }

        public static int b() {
            int i6 = f11643b;
            int i9 = i6 % 9196502;
            f11643b = i6 + 1;
            if (i9 != 0) {
                return f11644e;
            }
            int i10 = h.i(1003816545);
            f11644e = i10;
            return i10;
        }
    };

    /* renamed from: s  reason: collision with root package name */
    public static final ex f11551s;

    /* renamed from: t  reason: collision with root package name */
    public static final ex f11552t;

    /* renamed from: u  reason: collision with root package name */
    public static final ex f11553u;

    /* renamed from: v  reason: collision with root package name */
    public static final ex f11554v;

    /* renamed from: w  reason: collision with root package name */
    public static final ex f11555w;
    public static final ex x;

    /* renamed from: y  reason: collision with root package name */
    public static final ex f11556y;

    /* renamed from: z  reason: collision with root package name */
    public static final ex f11557z;

    /* renamed from: com.facetec.sdk.gd$27  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass27 {

        /* renamed from: e  reason: collision with root package name */
        static final /* synthetic */ int[] f11615e;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|1|2|3|4|5|6|7|8|9|10|11|12|14) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.facetec.sdk.gi[] r0 = com.facetec.sdk.gi.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f11615e = r0
                com.facetec.sdk.gi r1 = com.facetec.sdk.gi.NUMBER     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f11615e     // Catch:{ NoSuchFieldError -> 0x001d }
                com.facetec.sdk.gi r1 = com.facetec.sdk.gi.STRING     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f11615e     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.facetec.sdk.gi r1 = com.facetec.sdk.gi.BOOLEAN     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f11615e     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.facetec.sdk.gi r1 = com.facetec.sdk.gi.BEGIN_ARRAY     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f11615e     // Catch:{ NoSuchFieldError -> 0x003e }
                com.facetec.sdk.gi r1 = com.facetec.sdk.gi.BEGIN_OBJECT     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f11615e     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.facetec.sdk.gi r1 = com.facetec.sdk.gi.NULL     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.gd.AnonymousClass27.<clinit>():void");
        }
    }

    static {
        ey<Class> e9 = new ey<Class>() {
            private static final byte[] $$a = null;
            private static final int $$b = 0;

            /* renamed from: b  reason: collision with root package name */
            public static int f11637b;

            /* renamed from: c  reason: collision with root package name */
            public static int f11638c;

            /* renamed from: d  reason: collision with root package name */
            private static int f11639d = 0;

            /* renamed from: e  reason: collision with root package name */
            private static int f11640e = 1;

            static {
                init$0();
            }

            public static int a() {
                int i6 = f11638c;
                int i9 = i6 % 8509729;
                f11638c = i6 + 1;
                if (i9 != 0) {
                    return f11637b;
                }
                int elapsedRealtime = (int) SystemClock.elapsedRealtime();
                f11637b = elapsedRealtime;
                return elapsedRealtime;
            }

            public static void e(long j, long j5) {
                f11640e = (-2 - ((f11639d + 68) ^ -1)) % 128;
                Class<bu.a> cls = bu.a.class;
                Object obj = cls.getField("b").get((Object) null);
                int i6 = f11639d;
                int i9 = i6 & 87;
                int i10 = ((i6 ^ 87) | i9) << 1;
                int i11 = -((i6 | 87) & (~i9));
                f11640e = ((i10 ^ i11) + ((i11 & i10) << 1)) % 128;
                try {
                    Object[] objArr = new Object[2];
                    objArr[1] = obj;
                    objArr[0] = null;
                    byte[] bArr = $$a;
                    byte b9 = bArr[9];
                    byte b10 = (byte) (b9 + 1);
                    Object[] objArr2 = new Object[1];
                    g(b10, (byte) b10, (byte) (-b9), objArr2);
                    Class<?> cls2 = Class.forName((String) objArr2[0]);
                    byte b11 = (byte) (-bArr[9]);
                    byte b12 = (byte) b11;
                    Object[] objArr3 = new Object[1];
                    g(b11, b12, (byte) (b12 - 1), objArr3);
                    Method method = cls2.getMethod((String) objArr3[0], new Class[]{Context.class, cls});
                    method.setAccessible(true);
                    method.invoke((Object) null, objArr);
                    f11639d = (f11640e + 111) % 128;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th;
                }
            }

            /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            private static void g(int r5, short r6, int r7, java.lang.Object[] r8) {
                /*
                    byte[] r0 = $$a
                    int r6 = r6 * 17
                    int r1 = 18 - r6
                    int r5 = r5 * 17
                    int r5 = r5 + 4
                    int r7 = r7 * 2
                    int r7 = r7 + 97
                    byte[] r1 = new byte[r1]
                    int r6 = 17 - r6
                    r2 = 0
                    if (r0 != 0) goto L_0x0018
                    r4 = r6
                    r3 = 0
                    goto L_0x002a
                L_0x0018:
                    r3 = 0
                L_0x0019:
                    byte r4 = (byte) r7
                    r1[r3] = r4
                    if (r3 != r6) goto L_0x0026
                    java.lang.String r5 = new java.lang.String
                    r5.<init>(r1, r2)
                    r8[r2] = r5
                    return
                L_0x0026:
                    int r3 = r3 + 1
                    byte r4 = r0[r5]
                L_0x002a:
                    int r7 = r7 + r4
                    int r7 = r7 + 3
                    int r5 = r5 + 1
                    goto L_0x0019
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.gd.AnonymousClass4.g(int, short, int, java.lang.Object[]):void");
            }

            public static void init$0() {
                $$a = new byte[]{108, Framer.STDOUT_FRAME_PREFIX, -9, -25, 9, -5, -66, 53, -8, -1, -1, 12, -18, -5, -56, 66, -18, 4, -64, Framer.STDOUT_FRAME_PREFIX, 16};
                $$b = 140;
            }

            public final /* synthetic */ void b(gr grVar, Object obj) {
                StringBuilder sb = new StringBuilder("Attempted to serialize java.lang.Class: ");
                sb.append(((Class) obj).getName());
                sb.append(". Forgot to register a type adapter?");
                throw new UnsupportedOperationException(sb.toString());
            }

            public final /* synthetic */ Object b(gm gmVar) {
                throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
            }
        }.e();
        f11516F = e9;
        f11535b = d(Class.class, e9);
        ey<BitSet> e10 = new ey<BitSet>() {

            /* renamed from: b  reason: collision with root package name */
            public static int f11574b;

            /* renamed from: e  reason: collision with root package name */
            public static int f11575e;

            public static int a() {
                int i6 = f11574b;
                int i9 = i6 % 5998627;
                f11574b = i6 + 1;
                if (i9 != 0) {
                    return f11575e;
                }
                int id2 = (int) Thread.currentThread().getId();
                f11575e = id2;
                return id2;
            }

            public final /* synthetic */ void b(gr grVar, Object obj) {
                BitSet bitSet = (BitSet) obj;
                grVar.e();
                int length = bitSet.length();
                for (int i6 = 0; i6 < length; i6++) {
                    grVar.c(bitSet.get(i6) ? 1 : 0);
                }
                grVar.a();
            }

            public final /* synthetic */ Object b(gm gmVar) {
                BitSet bitSet = new BitSet();
                gmVar.a();
                gi h5 = gmVar.h();
                int i6 = 0;
                while (h5 != gi.END_ARRAY) {
                    int i9 = AnonymousClass27.f11615e[h5.ordinal()];
                    boolean z9 = true;
                    if (i9 == 1 || i9 == 2) {
                        int k2 = gmVar.k();
                        if (k2 == 0) {
                            z9 = false;
                        } else if (k2 != 1) {
                            StringBuilder r7 = h.r(k2, "Invalid bitset value ", ", expected 0 or 1; at path ");
                            r7.append(gmVar.q());
                            throw new ep(r7.toString());
                        }
                    } else if (i9 == 3) {
                        z9 = gmVar.g();
                    } else {
                        StringBuilder sb = new StringBuilder("Invalid bitset value type: ");
                        sb.append(h5);
                        sb.append("; at path ");
                        sb.append(gmVar.r());
                        throw new ep(sb.toString());
                    }
                    if (z9) {
                        bitSet.set(i6);
                    }
                    i6++;
                    h5 = gmVar.h();
                }
                gmVar.e();
                return bitSet;
            }
        }.e();
        f11518H = e10;
        f11538e = d(BitSet.class, e10);
        AnonymousClass30 r02 = new ey<Number>() {

            /* renamed from: a  reason: collision with root package name */
            public static int f11625a;

            /* renamed from: d  reason: collision with root package name */
            public static int f11626d;

            public static int a() {
                int i6 = f11626d;
                int i9 = i6 % 7538575;
                f11626d = i6 + 1;
                if (i9 != 0) {
                    return f11625a;
                }
                int myUid = Process.myUid();
                f11625a = myUid;
                return myUid;
            }

            private static Number c(gm gmVar) {
                if (gmVar.h() == gi.NULL) {
                    gmVar.m();
                    return null;
                }
                try {
                    int k2 = gmVar.k();
                    if (k2 <= 255 && k2 >= -128) {
                        return Byte.valueOf((byte) k2);
                    }
                    StringBuilder r7 = h.r(k2, "Lossy conversion from ", " to byte; at path ");
                    r7.append(gmVar.q());
                    throw new ep(r7.toString());
                } catch (NumberFormatException e9) {
                    throw new ep((Throwable) e9);
                }
            }

            public final /* synthetic */ Object b(gm gmVar) {
                return c(gmVar);
            }

            public final /* synthetic */ void b(gr grVar, Object obj) {
                Number number = (Number) obj;
                if (number == null) {
                    grVar.f();
                } else {
                    grVar.c((long) number.byteValue());
                }
            }
        };
        f11517G = r02;
        f11534a = d(Byte.TYPE, Byte.class, r02);
        AnonymousClass33 r03 = new ey<Number>() {

            /* renamed from: c  reason: collision with root package name */
            public static int f11629c;

            /* renamed from: d  reason: collision with root package name */
            public static int f11630d;

            public static int a() {
                int i6 = f11629c;
                int i9 = i6 % 8067399;
                f11629c = i6 + 1;
                if (i9 != 0) {
                    return f11630d;
                }
                int uptimeMillis = (int) SystemClock.uptimeMillis();
                f11630d = uptimeMillis;
                return uptimeMillis;
            }

            private static Number c(gm gmVar) {
                if (gmVar.h() == gi.NULL) {
                    gmVar.m();
                    return null;
                }
                try {
                    int k2 = gmVar.k();
                    if (k2 <= 65535 && k2 >= -32768) {
                        return Short.valueOf((short) k2);
                    }
                    StringBuilder r7 = h.r(k2, "Lossy conversion from ", " to short; at path ");
                    r7.append(gmVar.q());
                    throw new ep(r7.toString());
                } catch (NumberFormatException e9) {
                    throw new ep((Throwable) e9);
                }
            }

            public final /* synthetic */ Object b(gm gmVar) {
                return c(gmVar);
            }

            public final /* synthetic */ void b(gr grVar, Object obj) {
                Number number = (Number) obj;
                if (number == null) {
                    grVar.f();
                } else {
                    grVar.c((long) number.shortValue());
                }
            }
        };
        f11519I = r03;
        j = d(Short.TYPE, Short.class, r03);
        AnonymousClass35 r04 = new ey<Number>() {
            private static final byte[] $$a = null;
            private static final int $$b = 0;
            private static final byte[] $$c = null;
            private static final int $$d = 0;
            private static int $10 = 0;
            private static int $11 = 1;

            /* renamed from: b  reason: collision with root package name */
            private static char f11633b = 63029;

            /* renamed from: c  reason: collision with root package name */
            private static char[] f11634c = {63034, 50125, 50112, 50119, 50138, 50120, 63030, 50123, 63029, 63031, 50141, 63033, 50137, 50122, 50127, 50072, 63026, 50139, 50157, 50140, 63024, 63025, 50117, 50055, 50166, 50126, 50142, 50159, 50114, 63035, 63028, 50124, 50154, 50128, 50118, 50054};

            /* renamed from: d  reason: collision with root package name */
            private static int f11635d = 0;

            /* renamed from: e  reason: collision with root package name */
            private static int f11636e = 1;

            /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            private static java.lang.String $$e(byte r7, short r8, int r9) {
                /*
                    int r7 = r7 * 3
                    int r7 = r7 + 65
                    byte[] r0 = $$c
                    int r9 = r9 * 2
                    int r9 = r9 + 4
                    int r8 = r8 * 4
                    int r8 = 1 - r8
                    byte[] r1 = new byte[r8]
                    r2 = 0
                    if (r0 != 0) goto L_0x0018
                    r7 = r8
                    r3 = r0
                    r4 = 0
                    r0 = r9
                    goto L_0x002c
                L_0x0018:
                    r3 = 0
                L_0x0019:
                    int r4 = r3 + 1
                    byte r5 = (byte) r7
                    r1[r3] = r5
                    if (r4 != r8) goto L_0x0026
                    java.lang.String r7 = new java.lang.String
                    r7.<init>(r1, r2)
                    return r7
                L_0x0026:
                    byte r3 = r0[r9]
                    r6 = r0
                    r0 = r9
                    r9 = r3
                    r3 = r6
                L_0x002c:
                    int r7 = r7 + r9
                    int r9 = r0 + 1
                    r0 = r3
                    r3 = r4
                    goto L_0x0019
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.gd.AnonymousClass35.$$e(byte, short, int):java.lang.String");
            }

            static {
                init$1();
                init$0();
            }

            private static void a(byte b9, int i6, String str, Object[] objArr) {
                Object obj;
                int i9;
                int length;
                char[] cArr;
                int i10 = i6;
                Class<Object> cls = Object.class;
                int i11 = 2;
                int i12 = 0;
                if (str != null) {
                    int i13 = $11 + 23;
                    $10 = i13 % 128;
                    if (i13 % 2 == 0) {
                        obj = str.toCharArray();
                    } else {
                        str.toCharArray();
                        throw null;
                    }
                } else {
                    obj = str;
                }
                char[] cArr2 = (char[]) obj;
                hc hcVar = new hc();
                char[] cArr3 = f11634c;
                if (cArr3 != null) {
                    int i14 = $10 + 95;
                    $11 = i14 % 128;
                    if (i14 % 2 == 0) {
                        length = cArr3.length;
                        cArr = new char[length];
                    } else {
                        length = cArr3.length;
                        cArr = new char[length];
                    }
                    int i15 = 0;
                    while (i15 < length) {
                        int i16 = $11 + 87;
                        $10 = i16 % 128;
                        if (i16 % i11 != 0) {
                            try {
                                Object[] objArr2 = new Object[1];
                                objArr2[i12] = Integer.valueOf(cArr3[i15]);
                                Object c9 = jf.c(-1292548554);
                                if (c9 == null) {
                                    byte b10 = (byte) i12;
                                    byte b11 = (byte) b10;
                                    c9 = jf.c((SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 22, (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) + 32491), Color.argb(i12, i12, i12, i12) + 2042, 1651376664, false, $$e(b10, b11, (byte) b11), new Class[]{Integer.TYPE});
                                }
                                cArr[i15] = ((Character) ((Method) c9).invoke((Object) null, objArr2)).charValue();
                            } catch (Throwable th) {
                                Throwable cause = th.getCause();
                                if (cause != null) {
                                    throw cause;
                                }
                                throw th;
                            }
                        } else {
                            Object[] objArr3 = {Integer.valueOf(cArr3[i15])};
                            Object c10 = jf.c(-1292548554);
                            if (c10 == null) {
                                byte b12 = (byte) 0;
                                byte b13 = (byte) b12;
                                c10 = jf.c(23 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 32492), (ViewConfiguration.getLongPressTimeout() >> 16) + 2042, 1651376664, false, $$e(b12, b13, (byte) b13), new Class[]{Integer.TYPE});
                            }
                            cArr[i15] = ((Character) ((Method) c10).invoke((Object) null, objArr3)).charValue();
                            i15++;
                        }
                        i12 = 0;
                        i11 = 2;
                    }
                    cArr3 = cArr;
                }
                Object[] objArr4 = {Integer.valueOf(f11633b)};
                Object c11 = jf.c(-1292548554);
                if (c11 == null) {
                    byte b14 = (byte) 0;
                    byte b15 = (byte) b14;
                    c11 = jf.c(22 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)), (char) (32493 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1))), (Process.myPid() >> 22) + 2042, 1651376664, false, $$e(b14, b15, (byte) b15), new Class[]{Integer.TYPE});
                }
                char charValue = ((Character) ((Method) c11).invoke((Object) null, objArr4)).charValue();
                char[] cArr4 = new char[i10];
                if (i10 % 2 != 0) {
                    i9 = i10 - 1;
                    cArr4[i9] = (char) (cArr2[i9] - b9);
                } else {
                    i9 = i10;
                }
                if (i9 > 1) {
                    int i17 = 0;
                    while (true) {
                        hcVar.f11792a = i17;
                        int i18 = hcVar.f11792a;
                        if (i18 >= i9) {
                            break;
                        }
                        char c12 = cArr2[i18];
                        hcVar.f11796e = c12;
                        char c13 = cArr2[i18 + 1];
                        hcVar.f11795d = c13;
                        if (c12 == c13) {
                            $11 = ($10 + 61) % 128;
                            cArr4[i18] = (char) (c12 - b9);
                            cArr4[i18 + 1] = (char) (c13 - b9);
                        } else {
                            Object[] objArr5 = new Object[13];
                            objArr5[12] = hcVar;
                            objArr5[11] = Integer.valueOf(charValue);
                            objArr5[10] = hcVar;
                            objArr5[9] = hcVar;
                            objArr5[8] = Integer.valueOf(charValue);
                            objArr5[7] = hcVar;
                            objArr5[6] = hcVar;
                            objArr5[5] = Integer.valueOf(charValue);
                            objArr5[4] = hcVar;
                            objArr5[3] = hcVar;
                            objArr5[2] = Integer.valueOf(charValue);
                            objArr5[1] = hcVar;
                            objArr5[0] = hcVar;
                            Object c14 = jf.c(-732887385);
                            if (c14 == null) {
                                Class cls2 = Integer.TYPE;
                                c14 = jf.c(Color.blue(0) + 24, (char) ((ViewConfiguration.getEdgeSlop() >> 16) + 6432), 23 - TextUtils.indexOf("", '0'), 80364169, false, "C", new Class[]{cls, cls, cls2, cls, cls, cls2, cls, cls, cls2, cls, cls, cls2, cls});
                            }
                            int intValue = ((Integer) ((Method) c14).invoke((Object) null, objArr5)).intValue();
                            int i19 = hcVar.f11797h;
                            if (intValue == i19) {
                                Object[] objArr6 = new Object[11];
                                objArr6[10] = hcVar;
                                objArr6[9] = Integer.valueOf(charValue);
                                objArr6[8] = hcVar;
                                objArr6[7] = Integer.valueOf(charValue);
                                objArr6[6] = Integer.valueOf(charValue);
                                objArr6[5] = hcVar;
                                objArr6[4] = hcVar;
                                objArr6[3] = Integer.valueOf(charValue);
                                objArr6[2] = Integer.valueOf(charValue);
                                objArr6[1] = hcVar;
                                objArr6[0] = hcVar;
                                Object c15 = jf.c(-2060413198);
                                if (c15 == null) {
                                    int indexOf = TextUtils.indexOf("", '0', 0, 0) + 24;
                                    char myTid = (char) (61572 - (Process.myTid() >> 22));
                                    Class cls3 = Integer.TYPE;
                                    c15 = jf.c(indexOf, myTid, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 3372, 1437323996, false, "z", new Class[]{cls, cls, cls3, cls3, cls, cls, cls3, cls3, cls, cls3, cls});
                                }
                                int intValue2 = ((Integer) ((Method) c15).invoke((Object) null, objArr6)).intValue();
                                int i20 = (hcVar.f11794c * charValue) + hcVar.f11797h;
                                int i21 = hcVar.f11792a;
                                cArr4[i21] = cArr3[intValue2];
                                cArr4[i21 + 1] = cArr3[i20];
                            } else {
                                int i22 = hcVar.f11793b;
                                int i23 = hcVar.f11794c;
                                if (i22 == i23) {
                                    int i24 = ((hcVar.f11798i + charValue) - 1) % charValue;
                                    hcVar.f11798i = i24;
                                    int i25 = ((i19 + charValue) - 1) % charValue;
                                    hcVar.f11797h = i25;
                                    int i26 = (i22 * charValue) + i24;
                                    int i27 = hcVar.f11792a;
                                    cArr4[i27] = cArr3[i26];
                                    cArr4[i27 + 1] = cArr3[(i23 * charValue) + i25];
                                } else {
                                    int i28 = (i23 * charValue) + hcVar.f11798i;
                                    int i29 = hcVar.f11792a;
                                    cArr4[i29] = cArr3[(i22 * charValue) + i19];
                                    cArr4[i29 + 1] = cArr3[i28];
                                }
                            }
                        }
                        i17 = hcVar.f11792a + 2;
                    }
                }
                for (int i30 = 0; i30 < i10; i30++) {
                    cArr4[i30] = (char) (cArr4[i30] ^ 13722);
                }
                objArr[0] = new String(cArr4);
            }

            /* JADX WARNING: Removed duplicated region for block: B:101:0x08e7  */
            /* JADX WARNING: Removed duplicated region for block: B:102:0x08ea  */
            /* JADX WARNING: Removed duplicated region for block: B:106:0x08f4  */
            /* JADX WARNING: Removed duplicated region for block: B:113:0x09d1  */
            /* JADX WARNING: Removed duplicated region for block: B:63:0x0776  */
            /* JADX WARNING: Removed duplicated region for block: B:67:0x078d A[SYNTHETIC, Splitter:B:67:0x078d] */
            /* JADX WARNING: Removed duplicated region for block: B:79:0x0816 A[SYNTHETIC, Splitter:B:79:0x0816] */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public static java.lang.Object[] c(int r26, int r27) {
                /*
                    r1 = r26
                    r2 = r27
                    java.lang.String r3 = ""
                    r0 = 32
                    r7 = 0
                    r10 = 16
                    r12 = 2
                    r13 = 0
                    r14 = 1
                    int r15 = android.graphics.Color.blue(r13)     // Catch:{ Exception -> 0x02ce }
                    r16 = r15 ^ 32
                    r15 = r15 & r0
                    int r15 = r15 << r14
                    int r15 = r16 + r15
                    byte r15 = (byte) r15     // Catch:{ Exception -> 0x02ce }
                    int r16 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ Exception -> 0x02ce }
                    int r0 = r16 >> 16
                    int r9 = r0 * -716
                    int r9 = r9 + 27265
                    int r8 = ~r0     // Catch:{ Exception -> 0x02ce }
                    r17 = r8 ^ 19
                    r8 = r8 & 19
                    r8 = r17 | r8
                    int r8 = r8 * -1434
                    int r8 = -r8
                    int r8 = -r8
                    int r8 = ~r8     // Catch:{ Exception -> 0x02ce }
                    int r9 = r9 - r8
                    int r9 = r9 - r14
                    int r8 = ~r1     // Catch:{ Exception -> 0x02ce }
                    r17 = r8 ^ 19
                    r18 = r8 & 19
                    r11 = r17 | r18
                    int r11 = ~r11     // Catch:{ Exception -> 0x02ce }
                    r10 = r0 | 19
                    int r10 = ~r10     // Catch:{ Exception -> 0x02ce }
                    r18 = r11 ^ r10
                    r10 = r10 & r11
                    r10 = r18 | r10
                    int r11 = ~r0     // Catch:{ Exception -> 0x02ce }
                    r18 = r11 | -20
                    r19 = r18 ^ r1
                    r18 = r18 & r1
                    r6 = r19 | r18
                    int r6 = ~r6     // Catch:{ Exception -> 0x02ce }
                    r6 = r6 | r10
                    int r6 = r6 * 717
                    int r6 = -r6
                    int r6 = -r6
                    int r6 = ~r6     // Catch:{ Exception -> 0x02ce }
                    int r9 = r9 - r6
                    int r9 = r9 - r14
                    r6 = r11 ^ -20
                    r10 = r11 & -20
                    r6 = r6 | r10
                    r6 = r6 | r8
                    int r6 = ~r6     // Catch:{ Exception -> 0x02ce }
                    r10 = r0 ^ 19
                    r0 = r0 & 19
                    r0 = r0 | r10
                    int r0 = ~r0     // Catch:{ Exception -> 0x02ce }
                    r10 = r6 ^ r0
                    r0 = r0 & r6
                    r0 = r0 | r10
                    r6 = r1 ^ 19
                    r10 = r1 & 19
                    r6 = r6 | r10
                    int r6 = ~r6     // Catch:{ Exception -> 0x02ce }
                    r10 = r0 ^ r6
                    r0 = r0 & r6
                    r0 = r0 | r10
                    int r0 = r0 * 717
                    r6 = r9 | r0
                    int r6 = r6 << r14
                    r0 = r0 ^ r9
                    int r6 = r6 - r0
                    java.lang.String r0 = "\u0003\u0005\u0013\u001e\r\u0019㘝㘝#\r!#㘔㘔\u0001\u0013\u0007\"㘞"
                    java.lang.Object[] r9 = new java.lang.Object[r14]     // Catch:{ Exception -> 0x02ce }
                    a(r15, r6, r0, r9)     // Catch:{ Exception -> 0x02ce }
                    r0 = r9[r13]     // Catch:{ Exception -> 0x02ce }
                    java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x02ce }
                    float r6 = android.util.TypedValue.complexToFloat(r13)     // Catch:{ Exception -> 0x02ce }
                    int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
                    r9 = r6 & 26
                    r6 = r6 | 26
                    int r9 = r9 + r6
                    byte r6 = (byte) r9     // Catch:{ Exception -> 0x02ce }
                    r9 = 48
                    int r9 = android.text.TextUtils.indexOf(r3, r9)     // Catch:{ Exception -> 0x02ce }
                    int r9 = -r9
                    int r10 = com.facetec.sdk.qc.b.c()     // Catch:{ Exception -> 0x02ce }
                    int r11 = r9 * 85
                    r15 = r11 ^ 1445(0x5a5, float:2.025E-42)
                    r11 = r11 & 1445(0x5a5, float:2.025E-42)
                    int r11 = r11 << r14
                    int r15 = r15 + r11
                    int r11 = ~r9     // Catch:{ Exception -> 0x02ce }
                    r18 = -18
                    r11 = r11 | -18
                    int r11 = ~r11     // Catch:{ Exception -> 0x02ce }
                    int r7 = ~r9     // Catch:{ Exception -> 0x02ce }
                    int r4 = ~r10     // Catch:{ Exception -> 0x02ce }
                    r5 = r7 | r4
                    int r5 = ~r5     // Catch:{ Exception -> 0x02ce }
                    r7 = r11 ^ r5
                    r5 = r5 & r11
                    r5 = r5 | r7
                    r7 = r18 ^ r4
                    r11 = r18 & r4
                    r7 = r7 | r11
                    int r7 = ~r7     // Catch:{ Exception -> 0x02ce }
                    r11 = r5 ^ r7
                    r5 = r5 & r7
                    r5 = r5 | r11
                    r7 = r9 | 17
                    r7 = r7 | r10
                    int r7 = ~r7     // Catch:{ Exception -> 0x02ce }
                    r5 = r5 | r7
                    int r5 = r5 * -84
                    int r5 = -r5
                    int r5 = -r5
                    r7 = r15 ^ r5
                    r5 = r5 & r15
                    int r5 = r5 << r14
                    int r7 = r7 + r5
                    r5 = r18 | r10
                    int r5 = ~r5     // Catch:{ Exception -> 0x02ce }
                    r11 = r9 ^ r5
                    r5 = r5 & r9
                    r5 = r5 | r11
                    r11 = r4 ^ 17
                    r4 = r4 & 17
                    r4 = r4 | r11
                    int r4 = ~r4     // Catch:{ Exception -> 0x02ce }
                    r11 = r5 ^ r4
                    r4 = r4 & r5
                    r4 = r4 | r11
                    int r4 = r4 * -84
                    int r4 = -r4
                    int r4 = -r4
                    r5 = r7 & r4
                    r4 = r4 | r7
                    int r5 = r5 + r4
                    int r4 = ~r10     // Catch:{ Exception -> 0x02ce }
                    r7 = r4 ^ 17
                    r4 = r4 & 17
                    r4 = r4 | r7
                    int r4 = ~r4     // Catch:{ Exception -> 0x02ce }
                    r7 = r9 ^ 17
                    r9 = r9 & 17
                    r7 = r7 | r9
                    int r7 = ~r7     // Catch:{ Exception -> 0x02ce }
                    r9 = r4 ^ r7
                    r4 = r4 & r7
                    r4 = r4 | r9
                    int r4 = r4 * 84
                    r7 = r5 ^ r4
                    r4 = r4 & r5
                    int r4 = r4 << r14
                    int r7 = r7 + r4
                    java.lang.String r4 = "\u001d\u0002\u0004\b\u0003\u0004\u001a\u001c#\u0010\u0013\u001e\r\u0019㘗㘗#\r"
                    java.lang.Object[] r5 = new java.lang.Object[r14]     // Catch:{ Exception -> 0x02ce }
                    a(r6, r7, r4, r5)     // Catch:{ Exception -> 0x02ce }
                    r4 = r5[r13]     // Catch:{ Exception -> 0x02ce }
                    java.lang.String r4 = (java.lang.String) r4     // Catch:{ Exception -> 0x02ce }
                    java.lang.String[] r0 = new java.lang.String[]{r0, r4}     // Catch:{ Exception -> 0x02ce }
                    r4 = 0
                L_0x0107:
                    if (r4 >= r12) goto L_0x027a
                    r5 = r0[r4]     // Catch:{ Exception -> 0x02ce }
                    long r6 = android.os.Process.getElapsedCpuTime()     // Catch:{ Exception -> 0x02ce }
                    r9 = 0
                    int r11 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
                    int r6 = com.facetec.sdk.oy.a.c()     // Catch:{ Exception -> 0x02ce }
                    int r7 = r11 * 483
                    r9 = r7 | 15488(0x3c80, float:2.1703E-41)
                    int r9 = r9 << r14
                    r7 = r7 ^ 15488(0x3c80, float:2.1703E-41)
                    int r9 = r9 - r7
                    int r7 = ~r11     // Catch:{ Exception -> 0x02ce }
                    r10 = r7 ^ -65
                    r15 = r7 & -65
                    r10 = r10 | r15
                    int r10 = ~r10     // Catch:{ Exception -> 0x02ce }
                    int r6 = ~r6     // Catch:{ Exception -> 0x02ce }
                    r7 = r7 | r6
                    int r7 = ~r7     // Catch:{ Exception -> 0x02ce }
                    r15 = r10 ^ r7
                    r7 = r7 & r10
                    r7 = r7 | r15
                    int r7 = r7 * -241
                    int r7 = r7 + r9
                    r9 = r11 | 64
                    int r9 = r9 * -482
                    int r9 = -r9
                    int r9 = -r9
                    r10 = r7 | r9
                    int r10 = r10 << r14
                    r7 = r7 ^ r9
                    int r10 = r10 - r7
                    r7 = -65
                    r9 = r7 ^ r11
                    r7 = r7 & r11
                    r7 = r7 | r9
                    int r7 = ~r7     // Catch:{ Exception -> 0x02ce }
                    int r9 = ~r11     // Catch:{ Exception -> 0x02ce }
                    r11 = r9 ^ r6
                    r6 = r6 & r9
                    r6 = r6 | r11
                    r9 = r6 ^ 64
                    r6 = r6 & 64
                    r6 = r6 | r9
                    int r6 = ~r6     // Catch:{ Exception -> 0x02ce }
                    r9 = r7 ^ r6
                    r6 = r6 & r7
                    r6 = r6 | r9
                    int r6 = r6 * 241
                    int r6 = -r6
                    int r6 = -r6
                    int r6 = ~r6     // Catch:{ Exception -> 0x02ce }
                    int r10 = r10 - r6
                    int r10 = r10 - r14
                    byte r6 = (byte) r10     // Catch:{ Exception -> 0x02ce }
                    int r7 = android.os.Process.myTid()     // Catch:{ Exception -> 0x02ce }
                    int r7 = r7 >> 22
                    int r9 = com.facetec.sdk.fl.c()     // Catch:{ Exception -> 0x02ce }
                    int r10 = r7 * -419
                    r11 = r10 ^ 6736(0x1a50, float:9.439E-42)
                    r10 = r10 & 6736(0x1a50, float:9.439E-42)
                    int r10 = r10 << r14
                    int r11 = r11 + r10
                    r10 = r9 | 16
                    int r10 = ~r10     // Catch:{ Exception -> 0x02ce }
                    int r10 = r10 * 420
                    int r10 = ~r10     // Catch:{ Exception -> 0x02ce }
                    int r11 = r11 - r10
                    int r11 = r11 - r14
                    int r7 = ~r7     // Catch:{ Exception -> 0x02ce }
                    r10 = r7 ^ 16
                    r15 = r7 & 16
                    r10 = r10 | r15
                    int r10 = r10 * -420
                    int r10 = r10 + r11
                    r11 = -17
                    r7 = r7 | r11
                    int r7 = ~r7     // Catch:{ Exception -> 0x02ce }
                    int r9 = ~r9     // Catch:{ Exception -> 0x02ce }
                    r11 = r9 ^ 16
                    r15 = 16
                    r9 = r9 & r15
                    r9 = r9 | r11
                    int r9 = ~r9     // Catch:{ Exception -> 0x02ce }
                    r11 = r7 ^ r9
                    r7 = r7 & r9
                    r7 = r7 | r11
                    int r7 = r7 * 420
                    int r7 = r7 + r10
                    java.lang.String r9 = "\u0000\u0004\u0005\r \u0004\u0005\u0013\u0004\n\u0012\u0013\u0001\r\u0019\u001f"
                    java.lang.Object[] r10 = new java.lang.Object[r14]     // Catch:{ Exception -> 0x02ce }
                    a(r6, r7, r9, r10)     // Catch:{ Exception -> 0x02ce }
                    r6 = r10[r13]     // Catch:{ Exception -> 0x02ce }
                    java.lang.String r6 = (java.lang.String) r6     // Catch:{ Exception -> 0x02ce }
                    java.lang.Class r6 = java.lang.Class.forName(r6)     // Catch:{ Exception -> 0x02ce }
                    java.lang.Class[] r7 = new java.lang.Class[r13]     // Catch:{ Exception -> 0x02ce }
                    java.lang.reflect.Method r5 = r6.getMethod(r5, r7)     // Catch:{ Exception -> 0x02ce }
                    r7 = 0
                    java.lang.Object r5 = r5.invoke(r6, r7)     // Catch:{ Exception -> 0x02ce }
                    java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ Exception -> 0x02ce }
                    boolean r5 = r5.booleanValue()     // Catch:{ Exception -> 0x02ce }
                    if (r5 == r14) goto L_0x01b8
                    r5 = r4 & 1
                    r4 = r4 | 1
                    int r4 = r4 + r5
                    goto L_0x0107
                L_0x01b8:
                    int r0 = f11636e
                    int r4 = r0 + 29
                    int r4 = r4 % 128
                    f11635d = r4
                    r4 = r1 & 1
                    int r4 = ~r4
                    r5 = r1 | 1
                    r4 = r4 & r5
                    r5 = 4
                    java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ Exception -> 0x02ce }
                    int[] r5 = new int[r14]     // Catch:{ Exception -> 0x02ce }
                    r6[r13] = r5     // Catch:{ Exception -> 0x02ce }
                    int[] r7 = new int[r14]     // Catch:{ Exception -> 0x02ce }
                    r6[r12] = r7     // Catch:{ Exception -> 0x02ce }
                    int[] r9 = new int[r14]     // Catch:{ Exception -> 0x02ce }
                    r10 = 3
                    r6[r10] = r9     // Catch:{ Exception -> 0x02ce }
                    int[] r9 = (int[]) r9     // Catch:{ Exception -> 0x02ce }
                    r9[r13] = r1     // Catch:{ Exception -> 0x02ce }
                    int[] r7 = (int[]) r7     // Catch:{ Exception -> 0x02ce }
                    r7[r13] = r4     // Catch:{ Exception -> 0x02ce }
                    r4 = 0
                    r6[r14] = r4     // Catch:{ Exception -> 0x02ce }
                    r4 = -947827143(0xffffffffc7814e39, float:-66204.445)
                    r7 = r4 | r8
                    int r7 = ~r7
                    r9 = 405261583(0x1827cd0f, float:2.1687772E-24)
                    r7 = r7 | r9
                    int r7 = r7 * -90
                    r10 = 2112539206(0x7deaca46, float:3.9011202E37)
                    int r7 = r7 + r10
                    r10 = r4 | r1
                    int r10 = ~r10
                    r11 = -947912144(0xffffffffc7800230, float:-65540.375)
                    r10 = r10 | r11
                    int r10 = r10 * -45
                    int r10 = r10 + r7
                    r7 = -405261584(0xffffffffe7d832f0, float:-2.0419416E24)
                    r7 = r7 | r1
                    int r7 = ~r7
                    r4 = r4 | r7
                    r7 = r8 | r9
                    int r7 = ~r7
                    r4 = r4 | r7
                    r7 = 45
                    r9 = 16
                    int r4 = android.support.v4.media.session.h.k(r4, r7, r10, r9)
                    int r7 = r4 * 765
                    int r9 = r2 * -1527
                    r10 = r7 & r9
                    r7 = r7 | r9
                    int r10 = r10 + r7
                    r7 = r8 ^ r4
                    r9 = r8 & r4
                    r7 = r7 | r9
                    int r7 = ~r7
                    r9 = r2 ^ r7
                    r7 = r7 & r2
                    r7 = r7 | r9
                    int r7 = r7 * 764
                    r9 = r10 | r7
                    int r9 = r9 << r14
                    r7 = r7 ^ r10
                    int r9 = r9 - r7
                    int r7 = ~r4
                    r10 = r7 ^ r2
                    r7 = r7 & r2
                    r7 = r7 | r10
                    int r7 = ~r7
                    r10 = r8 | r2
                    int r10 = ~r10
                    r7 = r7 | r10
                    int r7 = r7 * -1528
                    int r7 = -r7
                    int r7 = -r7
                    r10 = r9 & r7
                    r7 = r7 | r9
                    int r10 = r10 + r7
                    int r7 = ~r4
                    r9 = r7 ^ r2
                    r7 = r7 & r2
                    r7 = r7 | r9
                    int r7 = ~r7
                    int r9 = ~r2
                    r11 = r9 ^ r4
                    r9 = r9 & r4
                    r9 = r9 | r11
                    int r9 = ~r9
                    r11 = r7 ^ r9
                    r7 = r7 & r9
                    r7 = r7 | r11
                    r9 = r8 ^ r4
                    r4 = r4 & r8
                    r4 = r4 | r9
                    int r4 = ~r4
                    r4 = r4 | r7
                    int r4 = r4 * 764
                    r7 = r10 | r4
                    int r7 = r7 << r14
                    r4 = r4 ^ r10
                    int r7 = r7 - r4
                    int r4 = r7 << 13
                    int r8 = ~r4
                    r8 = r8 & r7
                    int r7 = ~r7
                    r4 = r4 & r7
                    r4 = r4 | r8
                    int r7 = r4 >>> 17
                    int r8 = ~r7
                    r8 = r8 & r4
                    int r4 = ~r4
                    r4 = r4 & r7
                    r4 = r4 | r8
                    int r7 = r4 << 5
                    r8 = r4 & r7
                    int r8 = ~r8
                    r4 = r4 | r7
                    r4 = r4 & r8
                    int[] r5 = (int[]) r5     // Catch:{ Exception -> 0x02ce }
                    r5[r13] = r4     // Catch:{ Exception -> 0x02ce }
                    r4 = r0 | 117(0x75, float:1.64E-43)
                    int r4 = r4 << r14
                    r0 = r0 ^ 117(0x75, float:1.64E-43)
                    int r4 = r4 - r0
                    int r4 = r4 % 128
                    f11635d = r4
                    goto L_0x037d
                L_0x027a:
                    r4 = 4
                    java.lang.Object[] r6 = new java.lang.Object[r4]     // Catch:{ Exception -> 0x02ce }
                    int[] r0 = new int[r14]     // Catch:{ Exception -> 0x02ce }
                    r6[r13] = r0     // Catch:{ Exception -> 0x02ce }
                    int[] r4 = new int[r14]     // Catch:{ Exception -> 0x02ce }
                    r6[r12] = r4     // Catch:{ Exception -> 0x02ce }
                    int[] r5 = new int[r14]     // Catch:{ Exception -> 0x02ce }
                    r7 = 3
                    r6[r7] = r5     // Catch:{ Exception -> 0x02ce }
                    int[] r5 = (int[]) r5     // Catch:{ Exception -> 0x02ce }
                    r5[r13] = r1     // Catch:{ Exception -> 0x02ce }
                    int[] r4 = (int[]) r4     // Catch:{ Exception -> 0x02ce }
                    r4[r13] = r1     // Catch:{ Exception -> 0x02ce }
                    r4 = 0
                    r6[r14] = r4     // Catch:{ Exception -> 0x02ce }
                    r4 = -942102005(0xffffffffc7d8aa0b, float:-110932.086)
                    r4 = r4 | r8
                    int r4 = ~r4     // Catch:{ Exception -> 0x02ce }
                    r5 = -410986722(0xffffffffe780d71e, float:-1.2168622E24)
                    r4 = r4 | r5
                    int r4 = r4 * -983
                    r7 = -304158928(0xffffffffeddee730, float:-8.623145E27)
                    int r4 = r4 + r7
                    r5 = r5 | r8
                    int r5 = ~r5     // Catch:{ Exception -> 0x02ce }
                    r7 = 5777409(0x582801, float:8.095874E-39)
                    r5 = r5 | r7
                    int r5 = r5 * 983
                    int r5 = r5 + r4
                    int r4 = -r5
                    int r4 = -r4
                    r5 = r2 & r4
                    r4 = r4 | r2
                    int r5 = r5 + r4
                    int r4 = r5 << 13
                    r4 = r4 ^ r5
                    int r5 = r4 >>> 17
                    r4 = r4 ^ r5
                    int r5 = r4 << 5
                    r7 = r4 & r5
                    int r7 = ~r7     // Catch:{ Exception -> 0x02ce }
                    r4 = r4 | r5
                    r4 = r4 & r7
                    int[] r0 = (int[]) r0     // Catch:{ Exception -> 0x02ce }
                    r0[r13] = r4     // Catch:{ Exception -> 0x02ce }
                    int r0 = f11636e
                    int r0 = r0 + 105
                    int r0 = r0 % 128
                    f11635d = r0
                    goto L_0x037d
                L_0x02ce:
                    r0 = r1 & -3
                    int r4 = ~r1
                    r4 = r4 & r12
                    r0 = r0 | r4
                    r4 = 4
                    java.lang.Object[] r6 = new java.lang.Object[r4]
                    int[] r4 = new int[r14]
                    r6[r13] = r4
                    int[] r4 = new int[r14]
                    r6[r12] = r4
                    int[] r5 = new int[r14]
                    r7 = 3
                    r6[r7] = r5
                    int[] r5 = (int[]) r5
                    r5[r13] = r1
                    int[] r4 = (int[]) r4
                    r4[r13] = r0
                    r4 = 0
                    r6[r14] = r4
                    java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
                    long r4 = r0.freeMemory()
                    int r0 = (int) r4
                    r4 = 1050800298(0x3ea1f0aa, float:0.31628925)
                    r0 = r0 | r4
                    int r0 = ~r0
                    r4 = -302288428(0xffffffffedfb71d4, float:-9.7272934E27)
                    r4 = r4 | r0
                    int r4 = r4 * -220
                    r5 = 2085015911(0x7c46d167, float:4.129288E36)
                    int r4 = r4 + r5
                    r5 = -1051066028(0xffffffffc15a0154, float:-13.625324)
                    r0 = r0 | r5
                    r5 = 220(0xdc, float:3.08E-43)
                    r7 = 790387566(0x2f1c5b6e, float:1.42206E-10)
                    int r0 = android.support.v4.media.session.h.k(r0, r5, r4, r7)
                    int r4 = com.facetec.sdk.FaceTecCancelButtonCustomization.a()
                    int r5 = r0 * -167
                    int r5 = -r5
                    int r5 = -r5
                    r7 = -2672(0xfffffffffffff590, float:NaN)
                    r8 = r7 & r5
                    r5 = r5 | r7
                    int r8 = r8 + r5
                    int r5 = ~r0
                    r7 = -17
                    r9 = r7 ^ r5
                    r10 = r7 & r5
                    r7 = r9 | r10
                    int r7 = ~r7
                    r9 = r5 ^ r4
                    r5 = r5 & r4
                    r5 = r5 | r9
                    int r5 = ~r5
                    r9 = r7 ^ r5
                    r5 = r5 & r7
                    r5 = r5 | r9
                    int r5 = r5 * 336
                    int r5 = ~r5
                    int r8 = r8 - r5
                    int r8 = r8 - r14
                    r5 = r0 ^ 16
                    r7 = r0 & 16
                    r5 = r5 | r7
                    int r5 = ~r5
                    r7 = r4 | 16
                    int r7 = ~r7
                    r5 = r5 | r7
                    int r5 = r5 * -168
                    int r5 = r5 + r8
                    int r0 = ~r0
                    int r4 = ~r4
                    r7 = r4 ^ 16
                    r8 = 16
                    r4 = r4 & r8
                    r4 = r4 | r7
                    int r4 = ~r4
                    r7 = r0 ^ r4
                    r0 = r0 & r4
                    r0 = r0 | r7
                    int r0 = r0 * 168
                    int r0 = -r0
                    int r0 = -r0
                    r4 = r5 | r0
                    int r4 = r4 << r14
                    r0 = r0 ^ r5
                    int r4 = r4 - r0
                    int r0 = -r4
                    int r0 = -r0
                    int r0 = ~r0
                    int r0 = r2 - r0
                    int r0 = r0 - r14
                    int r4 = r0 << 13
                    r5 = r0 & r4
                    int r5 = ~r5
                    r0 = r0 | r4
                    r0 = r0 & r5
                    int r4 = r0 >>> 17
                    r5 = r0 & r4
                    int r5 = ~r5
                    r0 = r0 | r4
                    r0 = r0 & r5
                    int r4 = r0 << 5
                    int r5 = ~r4
                    r5 = r5 & r0
                    int r0 = ~r0
                    r0 = r0 & r4
                    r0 = r0 | r5
                    r4 = r6[r13]
                    int[] r4 = (int[]) r4
                    r4[r13] = r0
                L_0x037d:
                    r0 = r6[r12]
                    int[] r0 = (int[]) r0
                    r0 = r0[r13]
                    if (r1 == r0) goto L_0x0394
                    int r0 = f11635d
                    int r0 = r0 + 63
                    int r1 = r0 % 128
                    f11636e = r1
                    int r0 = r0 % r12
                    if (r0 != 0) goto L_0x0393
                    r0 = 86
                    int r0 = r0 / r13
                L_0x0393:
                    return r6
                L_0x0394:
                    r0 = 784632420(0x2ec48a64, float:8.937631E-11)
                    java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x03d3 }
                    if (r0 != 0) goto L_0x03d6
                    float r0 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x03d3 }
                    r4 = 0
                    int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
                    int r5 = 25 - r0
                    int r0 = android.graphics.Color.green(r13)     // Catch:{ all -> 0x03d3 }
                    r6 = 44502(0xadd6, float:6.236E-41)
                    int r6 = r6 - r0
                    char r6 = (char) r6     // Catch:{ all -> 0x03d3 }
                    float r0 = android.util.TypedValue.complexToFraction(r13, r4, r4)     // Catch:{ all -> 0x03d3 }
                    int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
                    int r7 = 1662 - r0
                    byte r0 = (byte) r13     // Catch:{ all -> 0x03d3 }
                    int r4 = r0 + -1
                    byte r4 = (byte) r4     // Catch:{ all -> 0x03d3 }
                    int r8 = r4 + 1
                    byte r8 = (byte) r8     // Catch:{ all -> 0x03d3 }
                    java.lang.Object[] r9 = new java.lang.Object[r14]     // Catch:{ all -> 0x03d3 }
                    g(r0, r4, r8, r9)     // Catch:{ all -> 0x03d3 }
                    r0 = r9[r13]     // Catch:{ all -> 0x03d3 }
                    r10 = r0
                    java.lang.String r10 = (java.lang.String) r10     // Catch:{ all -> 0x03d3 }
                    java.lang.Class[] r11 = new java.lang.Class[r13]     // Catch:{ all -> 0x03d3 }
                    r8 = -27275702(0xfffffffffe5fce4a, float:-7.437224E37)
                    r9 = 0
                    java.lang.Object r0 = com.facetec.sdk.jf.c(r5, r6, r7, r8, r9, r10, r11)     // Catch:{ all -> 0x03d3 }
                    goto L_0x03d6
                L_0x03d3:
                    r0 = move-exception
                    goto L_0x0a68
                L_0x03d6:
                    java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x03d3 }
                    r4 = 0
                    java.lang.Object r0 = r0.invoke(r4, r4)     // Catch:{ all -> 0x03d3 }
                    java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x03d3 }
                    long r4 = r0.longValue()     // Catch:{ all -> 0x03d3 }
                    r0 = -854769322(0xffffffffcd0d4156, float:-1.48116832E8)
                    long r6 = (long) r0
                    int r0 = android.os.Process.myUid()
                    r8 = -813(0xfffffffffffffcd3, float:NaN)
                    long r8 = (long) r8
                    long r8 = r8 * r6
                    r10 = 408(0x198, float:5.72E-43)
                    long r10 = (long) r10
                    long r10 = r10 * r4
                    long r10 = r10 + r8
                    r8 = -814(0xfffffffffffffcd2, float:NaN)
                    long r8 = (long) r8
                    r15 = -1
                    long r12 = (long) r15
                    long r20 = r4 ^ r12
                    long r22 = r20 | r6
                    long r22 = r22 ^ r12
                    long r14 = (long) r0
                    long r24 = r6 | r14
                    long r24 = r24 ^ r12
                    long r22 = r22 | r24
                    long r8 = r8 * r22
                    long r8 = r8 + r10
                    r0 = 407(0x197, float:5.7E-43)
                    long r10 = (long) r0
                    long r22 = r14 ^ r12
                    long r20 = r20 | r22
                    long r20 = r20 ^ r12
                    long r6 = r6 ^ r12
                    long r22 = r6 | r4
                    long r22 = r22 ^ r12
                    long r20 = r20 | r22
                    long r20 = r20 | r24
                    long r20 = r20 * r10
                    long r20 = r20 + r8
                    long r6 = r6 | r14
                    long r6 = r6 ^ r12
                    long r6 = r22 | r6
                    long r4 = r4 | r14
                    long r4 = r4 ^ r12
                    long r4 = r4 | r6
                    long r10 = r10 * r4
                    long r10 = r10 + r20
                    r0 = -397105345(0xffffffffe854a73f, float:-4.0169074E24)
                    long r4 = (long) r0
                    long r10 = r10 + r4
                    r0 = 32
                    long r4 = r10 >> r0
                    int r0 = (int) r4
                    int r4 = ~r1
                    r5 = 441259777(0x1a4d1701, float:4.241159E-23)
                    r5 = r5 | r4
                    int r5 = ~r5
                    r6 = 995966633(0x3b5d3ea9, float:0.0033759272)
                    r7 = r6 | r5
                    int r7 = r7 * 764
                    r8 = 2133654510(0x7f2cfbee, float:2.299353E38)
                    int r7 = r7 + r8
                    r6 = r6 | r4
                    int r6 = ~r6
                    r8 = 256(0x100, float:3.59E-43)
                    r6 = r6 | r8
                    int r6 = r6 * -1528
                    int r6 = r6 + r7
                    r7 = 554707368(0x211029a8, float:4.884423E-19)
                    r5 = r5 | r7
                    int r5 = r5 * 764
                    int r5 = r5 + r6
                    r0 = r0 & r5
                    int r5 = (int) r10
                    r6 = 1118956379(0x42b1eb5b, float:88.95968)
                    int r6 = android.support.v4.media.session.h.i(r6)
                    r7 = 1572321262(0x5db7b7ee, float:1.65478891E18)
                    r7 = r7 | r6
                    int r7 = ~r7
                    r8 = 134283584(0x8010140, float:3.8820995E-34)
                    r7 = r7 | r8
                    int r7 = r7 * 501
                    r8 = 1760112336(0x68e92ed0, float:8.8093994E24)
                    int r7 = r7 + r8
                    int r6 = ~r6
                    r8 = 1572321262(0x5db7b7ee, float:1.65478891E18)
                    r6 = r6 | r8
                    int r6 = ~r6
                    int r6 = r6 * 501
                    int r6 = r6 + r7
                    r5 = r5 & r6
                    r0 = r0 | r5
                    r5 = 1
                    if (r0 != r5) goto L_0x0527
                    r0 = r1 & -11
                    r6 = r4 & 10
                    r0 = r0 | r6
                    r6 = 4
                    java.lang.Object[] r7 = new java.lang.Object[r6]
                    int[] r6 = new int[r5]
                    r8 = 0
                    r7[r8] = r6
                    int[] r9 = new int[r5]
                    r10 = 2
                    r7[r10] = r9
                    int[] r10 = new int[r5]
                    r11 = 3
                    r7[r11] = r10
                    int[] r10 = (int[]) r10
                    r10[r8] = r1
                    int[] r9 = (int[]) r9
                    r9[r8] = r0
                    r8 = 0
                    r7[r5] = r8
                    r0 = -541866585(0xffffffffdfb3c5a7, float:-2.5907887E19)
                    r0 = r0 | r4
                    int r0 = ~r0
                    r5 = -811222142(0xffffffffcfa5bb82, float:-5.5610583E9)
                    r0 = r0 | r5
                    int r0 = r0 * -983
                    r8 = -270150416(0xffffffffefe5d4f0, float:-1.4225899E29)
                    int r0 = r0 + r8
                    r5 = r5 | r4
                    int r5 = ~r5
                    r8 = 269632549(0x10124425, float:2.884592E-29)
                    r5 = r5 | r8
                    int r5 = r5 * 983
                    int r5 = r5 + r0
                    r0 = r5 | 16
                    r8 = 1
                    int r0 = r0 << r8
                    r9 = 16
                    r5 = r5 ^ r9
                    int r0 = r0 - r5
                    int r5 = r0 * -563
                    int r9 = r2 * 565
                    int r9 = -r9
                    int r9 = -r9
                    r10 = r5 ^ r9
                    r5 = r5 & r9
                    int r5 = r5 << r8
                    int r10 = r10 + r5
                    int r5 = ~r0
                    int r8 = ~r2
                    r9 = r8 ^ r4
                    r8 = r8 & r4
                    r8 = r8 | r9
                    int r8 = ~r8
                    r9 = r5 ^ r8
                    r8 = r8 & r5
                    r8 = r8 | r9
                    r9 = r2 ^ r1
                    r11 = r2 & r1
                    r9 = r9 | r11
                    int r9 = ~r9
                    r11 = r8 ^ r9
                    r8 = r8 & r9
                    r8 = r8 | r11
                    int r8 = r8 * -564
                    r9 = r10 | r8
                    r11 = 1
                    int r9 = r9 << r11
                    r8 = r8 ^ r10
                    int r9 = r9 - r8
                    int r8 = ~r0
                    r10 = r8 ^ r2
                    r8 = r8 & r2
                    r8 = r8 | r10
                    r8 = r8 | r1
                    int r8 = ~r8
                    int r8 = r8 * 1128
                    r10 = r9 & r8
                    r8 = r8 | r9
                    int r10 = r10 + r8
                    r5 = r5 | r4
                    int r5 = ~r5
                    r8 = r0 ^ r2
                    r0 = r0 & r2
                    r0 = r0 | r8
                    int r0 = ~r0
                    r8 = r5 ^ r0
                    r0 = r0 & r5
                    r0 = r0 | r8
                    int r0 = r0 * 564
                    int r0 = -r0
                    int r0 = -r0
                    r5 = r10 & r0
                    r0 = r0 | r10
                    int r5 = r5 + r0
                    int r0 = r5 << 13
                    r8 = r5 & r0
                    int r8 = ~r8
                    r0 = r0 | r5
                    r0 = r0 & r8
                    int r5 = r0 >>> 17
                    r0 = r0 ^ r5
                    int r5 = r0 << 5
                    int r8 = ~r5
                    r8 = r8 & r0
                    int r0 = ~r0
                    r0 = r0 & r5
                    r0 = r0 | r8
                    int[] r6 = (int[]) r6
                    r5 = 0
                    r6[r5] = r0
                    int r0 = f11635d
                    int r0 = r0 + 103
                    int r0 = r0 % 128
                    f11636e = r0
                L_0x0524:
                    r6 = 2
                    goto L_0x05ed
                L_0x0527:
                    r5 = 0
                    r6 = 4
                    java.lang.Object[] r7 = new java.lang.Object[r6]
                    r6 = 1
                    int[] r0 = new int[r6]
                    r7[r5] = r0
                    int[] r0 = new int[r6]
                    r8 = 2
                    r7[r8] = r0
                    int[] r8 = new int[r6]
                    r9 = 3
                    r7[r9] = r8
                    int[] r8 = (int[]) r8
                    r8[r5] = r1
                    int[] r0 = (int[]) r0
                    r0[r5] = r1
                    r5 = 0
                    r7[r6] = r5
                    r0 = -812013470(0xffffffffcf99a862, float:-5.1558984E9)
                    r0 = r0 | r1
                    int r0 = ~r0
                    r5 = -541075257(0xffffffffdfbfd8c7, float:-2.7648036E19)
                    r0 = r0 | r5
                    int r0 = r0 * -948
                    r5 = 504476889(0x1e11b4d9, float:7.7136345E-21)
                    int r0 = r0 + r5
                    r5 = -541067033(0xffffffffdfbff8e7, float:-2.766612E19)
                    r5 = r5 | r4
                    int r5 = ~r5
                    r6 = -948(0xfffffffffffffc4c, float:NaN)
                    r8 = 840814536(0x321dcfc8, float:9.185847E-9)
                    int r0 = android.support.v4.media.session.h.k(r5, r6, r0, r8)
                    int r5 = r0 * -1187
                    int r6 = ~r1
                    r8 = r6 ^ r0
                    r9 = r6 & r0
                    r8 = r8 | r9
                    int r8 = ~r8
                    int r8 = r8 * -1188
                    int r8 = r8 + r5
                    r5 = -1
                    r9 = r5 ^ r0
                    r5 = r9 | r0
                    int r5 = ~r5
                    int r9 = ~r0
                    r10 = r9 ^ r1
                    r9 = r9 & r1
                    r9 = r9 | r10
                    int r9 = ~r9
                    r10 = r5 ^ r9
                    r5 = r5 & r9
                    r5 = r5 | r10
                    int r6 = ~r6
                    r5 = r5 | r6
                    int r5 = r5 * 594
                    r6 = r8 & r5
                    r5 = r5 | r8
                    int r6 = r6 + r5
                    int r0 = ~r0
                    r5 = r0 | r4
                    int r5 = ~r5
                    int r0 = ~r0
                    r0 = r0 | r5
                    int r5 = ~r4
                    r8 = r0 ^ r5
                    r0 = r0 & r5
                    r0 = r0 | r8
                    int r0 = r0 * 594
                    int r0 = r0 + r6
                    int r5 = com.facetec.sdk.oy.a.c()
                    int r6 = r0 * -103
                    int r8 = r2 * -103
                    int r8 = r8 + r6
                    int r6 = ~r0
                    int r9 = ~r2
                    r10 = r6 ^ r9
                    r6 = r6 & r9
                    r6 = r6 | r10
                    int r6 = ~r6
                    int r9 = ~r2
                    r10 = r9 ^ r5
                    r9 = r9 & r5
                    r9 = r9 | r10
                    int r9 = ~r9
                    r10 = r6 ^ r9
                    r6 = r6 & r9
                    r6 = r6 | r10
                    int r6 = r6 * 104
                    int r6 = -r6
                    int r6 = -r6
                    r9 = r8 | r6
                    r10 = 1
                    int r9 = r9 << r10
                    r6 = r6 ^ r8
                    int r9 = r9 - r6
                    int r6 = ~r5
                    r8 = r6 ^ r0
                    r6 = r6 & r0
                    r6 = r6 | r8
                    r6 = r6 | r2
                    int r6 = ~r6
                    int r6 = r6 * -104
                    int r6 = -r6
                    int r6 = -r6
                    r8 = r9 ^ r6
                    r6 = r6 & r9
                    r9 = 1
                    int r6 = r6 << r9
                    int r8 = r8 + r6
                    r0 = r0 | r5
                    int r0 = r0 * 104
                    int r0 = -r0
                    int r0 = -r0
                    r5 = r8 | r0
                    int r5 = r5 << r9
                    r0 = r0 ^ r8
                    int r5 = r5 - r0
                    int r0 = r5 << 13
                    r0 = r0 ^ r5
                    int r5 = r0 >>> 17
                    r6 = r0 & r5
                    int r6 = ~r6
                    r0 = r0 | r5
                    r0 = r0 & r6
                    int r5 = r0 << 5
                    r6 = r0 & r5
                    int r6 = ~r6
                    r0 = r0 | r5
                    r0 = r0 & r6
                    r5 = 0
                    r6 = r7[r5]
                    int[] r6 = (int[]) r6
                    r6[r5] = r0
                    goto L_0x0524
                L_0x05ed:
                    r0 = r7[r6]
                    int[] r0 = (int[]) r0
                    r0 = r0[r5]
                    if (r1 == r0) goto L_0x05f6
                    return r7
                L_0x05f6:
                    java.io.File r0 = new java.io.File     // Catch:{ Exception -> 0x06ee }
                    int r6 = android.text.TextUtils.indexOf(r3, r3, r5)     // Catch:{ Exception -> 0x06ee }
                    int r5 = -r6
                    int r6 = r5 * -419
                    r7 = r6 ^ 18945(0x4a01, float:2.6548E-41)
                    r6 = r6 & 18945(0x4a01, float:2.6548E-41)
                    r8 = 1
                    int r6 = r6 << r8
                    int r7 = r7 + r6
                    r6 = r1 ^ 45
                    r8 = r1 & 45
                    r6 = r6 | r8
                    int r6 = ~r6     // Catch:{ Exception -> 0x06ee }
                    int r6 = r6 * 420
                    int r6 = -r6
                    int r6 = -r6
                    r8 = r7 & r6
                    r6 = r6 | r7
                    int r8 = r8 + r6
                    int r6 = ~r5     // Catch:{ Exception -> 0x06ee }
                    r7 = r6 ^ 45
                    r6 = r6 & 45
                    r6 = r6 | r7
                    int r6 = r6 * -420
                    int r6 = r6 + r8
                    int r5 = ~r5     // Catch:{ Exception -> 0x06ee }
                    r7 = r5 ^ -46
                    r5 = r5 & -46
                    r5 = r5 | r7
                    int r5 = ~r5     // Catch:{ Exception -> 0x06ee }
                    int r7 = ~r1     // Catch:{ Exception -> 0x06ee }
                    r8 = r7 ^ 45
                    r7 = r7 & 45
                    r7 = r7 | r8
                    int r7 = ~r7     // Catch:{ Exception -> 0x06ee }
                    r5 = r5 | r7
                    int r5 = r5 * 420
                    r7 = r6 ^ r5
                    r5 = r5 & r6
                    r6 = 1
                    int r5 = r5 << r6
                    int r7 = r7 + r5
                    byte r5 = (byte) r7     // Catch:{ Exception -> 0x06ee }
                    int r6 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ Exception -> 0x06ee }
                    r7 = 16
                    int r6 = r6 >> r7
                    int r6 = -r6
                    int r7 = r6 * -167
                    int r7 = r7 + -6680
                    int r8 = ~r6     // Catch:{ Exception -> 0x06ee }
                    r9 = -41
                    r8 = r8 | r9
                    int r8 = ~r8     // Catch:{ Exception -> 0x06ee }
                    r9 = r9 | r1
                    int r9 = ~r9     // Catch:{ Exception -> 0x06ee }
                    r10 = r8 ^ r9
                    r8 = r8 & r9
                    r8 = r8 | r10
                    int r8 = r8 * 336
                    r9 = r7 & r8
                    r7 = r7 | r8
                    int r9 = r9 + r7
                    r7 = r6 ^ 40
                    r8 = r6 & 40
                    r7 = r7 | r8
                    int r7 = ~r7     // Catch:{ Exception -> 0x06ee }
                    r8 = r6 ^ r1
                    r10 = r6 & r1
                    r8 = r8 | r10
                    int r8 = ~r8     // Catch:{ Exception -> 0x06ee }
                    r10 = r7 ^ r8
                    r7 = r7 & r8
                    r7 = r7 | r10
                    int r7 = r7 * -168
                    int r7 = r7 + r9
                    r8 = r4 ^ r6
                    r6 = r6 & r4
                    r6 = r6 | r8
                    int r6 = ~r6     // Catch:{ Exception -> 0x06ee }
                    r8 = -41
                    r9 = r8 ^ r6
                    r6 = r6 & r8
                    r6 = r6 | r9
                    int r6 = r6 * 168
                    int r6 = -r6
                    int r6 = -r6
                    r8 = r7 ^ r6
                    r6 = r6 & r7
                    r7 = 1
                    int r6 = r6 << r7
                    int r8 = r8 + r6
                    java.lang.String r6 = "\"\u0005\"\u0003\"\u001d#\r\u0001!\u0017\"\u0007\u0001\r\u0019\u001d\u001f\u000b\u0010\u0001\u0011\u0003\u0004\u001d\u001f\u0013\u0019㘕㘕!\u0001\u0006\u001c\u000b\u0010\u0001\u0011#\r"
                    java.lang.Object[] r9 = new java.lang.Object[r7]     // Catch:{ Exception -> 0x06ee }
                    a(r5, r8, r6, r9)     // Catch:{ Exception -> 0x06ee }
                    r5 = 0
                    r6 = r9[r5]     // Catch:{ Exception -> 0x06ee }
                    java.lang.String r6 = (java.lang.String) r6     // Catch:{ Exception -> 0x06ee }
                    r0.<init>(r6)     // Catch:{ Exception -> 0x06ee }
                    boolean r5 = r0.canRead()     // Catch:{ Exception -> 0x06ee }
                    if (r5 != 0) goto L_0x069e
                    int r0 = f11635d
                    r5 = r0 | 55
                    r6 = 1
                    int r5 = r5 << r6
                    r0 = r0 ^ 55
                    int r5 = r5 - r0
                    int r5 = r5 % 128
                    f11636e = r5
                L_0x069c:
                    r7 = 0
                    goto L_0x06fa
                L_0x069e:
                    java.io.FileReader r5 = new java.io.FileReader     // Catch:{ Exception -> 0x06ee }
                    r5.<init>(r0)     // Catch:{ Exception -> 0x06ee }
                    java.io.BufferedReader r6 = new java.io.BufferedReader     // Catch:{ Exception -> 0x06ee }
                    r6.<init>(r5)     // Catch:{ Exception -> 0x06ee }
                    java.lang.String r7 = r6.readLine()     // Catch:{ all -> 0x06e6 }
                    int r0 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x06e6 }
                    r8 = 16
                    int r0 = r0 >> r8
                    int r0 = -r0
                    int r0 = ~r0     // Catch:{ all -> 0x06e6 }
                    int r0 = 23 - r0
                    byte r0 = (byte) r0     // Catch:{ all -> 0x06e6 }
                    r8 = 0
                    int r10 = android.widget.ExpandableListView.getPackedPositionGroup(r8)     // Catch:{ all -> 0x06e6 }
                    int r8 = -r10
                    r9 = r8 | 3
                    r10 = 1
                    int r9 = r9 << r10
                    r11 = 3
                    r8 = r8 ^ r11
                    int r9 = r9 - r8
                    java.lang.String r8 = "\u0004!㘂"
                    java.lang.Object[] r11 = new java.lang.Object[r10]     // Catch:{ all -> 0x06e6 }
                    a(r0, r9, r8, r11)     // Catch:{ all -> 0x06e6 }
                    r8 = 0
                    r0 = r11[r8]     // Catch:{ all -> 0x06e6 }
                    java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x06e6 }
                    boolean r0 = r7.equals(r0)     // Catch:{ all -> 0x06e6 }
                    if (r0 != 0) goto L_0x06df
                    r5.close()     // Catch:{ Exception -> 0x06ee }
                    r6.close()     // Catch:{ Exception -> 0x06ee }
                    goto L_0x06fa
                L_0x06df:
                    r5.close()     // Catch:{ Exception -> 0x06ee }
                    r6.close()     // Catch:{ Exception -> 0x06ee }
                    goto L_0x06ee
                L_0x06e6:
                    r0 = move-exception
                    r5.close()     // Catch:{ Exception -> 0x06ee }
                    r6.close()     // Catch:{ Exception -> 0x06ee }
                    throw r0     // Catch:{ Exception -> 0x06ee }
                L_0x06ee:
                    int r0 = f11636e
                    r5 = r0 & 53
                    r0 = r0 | 53
                    int r5 = r5 + r0
                    int r5 = r5 % 128
                    f11635d = r5
                    goto L_0x069c
                L_0x06fa:
                    java.io.File r0 = new java.io.File     // Catch:{ Exception -> 0x0809 }
                    float r5 = android.media.AudioTrack.getMaxVolume()     // Catch:{ Exception -> 0x0809 }
                    r6 = 0
                    int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
                    int r5 = -r5
                    int r6 = com.facetec.sdk.ok.c()     // Catch:{ Exception -> 0x0809 }
                    int r8 = r5 * 905
                    r9 = r8 ^ -9030(0xffffffffffffdcba, float:NaN)
                    r8 = r8 & -9030(0xffffffffffffdcba, float:NaN)
                    r10 = 1
                    int r8 = r8 << r10
                    int r9 = r9 + r8
                    int r8 = ~r5     // Catch:{ Exception -> 0x0809 }
                    r8 = r8 | r6
                    int r8 = ~r8     // Catch:{ Exception -> 0x0809 }
                    int r10 = ~r6     // Catch:{ Exception -> 0x0809 }
                    r11 = r10 | 10
                    int r11 = ~r11     // Catch:{ Exception -> 0x0809 }
                    r8 = r8 | r11
                    int r8 = r8 * -1808
                    int r8 = -r8
                    int r8 = -r8
                    r11 = r9 & r8
                    r8 = r8 | r9
                    int r11 = r11 + r8
                    int r8 = ~r5     // Catch:{ Exception -> 0x0809 }
                    r9 = r8 ^ -11
                    r12 = r8 & -11
                    r9 = r9 | r12
                    r12 = r9 ^ r6
                    r9 = r9 & r6
                    r9 = r9 | r12
                    int r9 = ~r9     // Catch:{ Exception -> 0x0809 }
                    r12 = r10 ^ r5
                    r5 = r5 & r10
                    r5 = r5 | r12
                    r10 = r5 ^ 10
                    r12 = r5 & 10
                    r10 = r10 | r12
                    int r10 = ~r10     // Catch:{ Exception -> 0x0809 }
                    r12 = r9 ^ r10
                    r9 = r9 & r10
                    r9 = r9 | r12
                    int r9 = r9 * 904
                    int r9 = r9 + r11
                    r10 = r8 ^ 10
                    r8 = r8 & 10
                    r8 = r8 | r10
                    int r8 = ~r8     // Catch:{ Exception -> 0x0809 }
                    r10 = -11
                    r11 = r10 ^ r6
                    r6 = r6 & r10
                    r6 = r6 | r11
                    int r6 = ~r6     // Catch:{ Exception -> 0x0809 }
                    r6 = r6 | r8
                    int r5 = ~r5     // Catch:{ Exception -> 0x0809 }
                    r8 = r6 ^ r5
                    r5 = r5 & r6
                    r5 = r5 | r8
                    int r5 = r5 * 904
                    int r5 = r5 + r9
                    byte r5 = (byte) r5     // Catch:{ Exception -> 0x0809 }
                    r6 = 0
                    int r8 = android.view.View.resolveSize(r6, r6)     // Catch:{ Exception -> 0x0809 }
                    int r6 = -r8
                    r8 = r6 | 31
                    r9 = 1
                    int r8 = r8 << r9
                    r6 = r6 ^ 31
                    int r8 = r8 - r6
                    java.lang.String r6 = "\u001e\u0011\u0010#\u0011\u001f\u0003\"\u0005\"\u0019\"\u000f\u0005\"\u0013 \u0011\u000b\u0010\u0001\u0011\u001e\u0019!\u0001\u0001\u000b\u0013\"㘇"
                    java.lang.Object[] r10 = new java.lang.Object[r9]     // Catch:{ Exception -> 0x0809 }
                    a(r5, r8, r6, r10)     // Catch:{ Exception -> 0x0809 }
                    r5 = 0
                    r6 = r10[r5]     // Catch:{ Exception -> 0x0809 }
                    java.lang.String r6 = (java.lang.String) r6     // Catch:{ Exception -> 0x0809 }
                    r0.<init>(r6)     // Catch:{ Exception -> 0x0809 }
                    boolean r5 = r0.canRead()     // Catch:{ Exception -> 0x0809 }
                    if (r5 != 0) goto L_0x078d
                    int r0 = f11636e
                    r5 = r0 ^ 55
                    r0 = r0 & 55
                    r6 = 1
                    int r0 = r0 << r6
                    int r5 = r5 + r0
                    int r0 = r5 % 128
                    f11635d = r0
                    r6 = 2
                    int r5 = r5 % r6
                    if (r5 == 0) goto L_0x078a
                    r0 = 1
                    goto L_0x0814
                L_0x078a:
                    r0 = 0
                    goto L_0x0814
                L_0x078d:
                    java.io.FileReader r5 = new java.io.FileReader     // Catch:{ Exception -> 0x0809 }
                    r5.<init>(r0)     // Catch:{ Exception -> 0x0809 }
                    java.io.BufferedReader r6 = new java.io.BufferedReader     // Catch:{ Exception -> 0x0809 }
                    r6.<init>(r5)     // Catch:{ Exception -> 0x0809 }
                    java.lang.String r0 = r6.readLine()     // Catch:{ all -> 0x080c }
                    long r8 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x080c }
                    r10 = -1
                    r12 = -28
                    int r13 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
                    int r8 = r13 * 677
                    int r8 = r8 + -18225
                    r9 = r13 ^ r1
                    r10 = r13 & r1
                    r9 = r9 | r10
                    r10 = r9 ^ -28
                    r9 = r9 & r12
                    r9 = r9 | r10
                    int r9 = r9 * -676
                    r10 = r8 | r9
                    r11 = 1
                    int r10 = r10 << r11
                    r8 = r8 ^ r9
                    int r10 = r10 - r8
                    r8 = r12 | r13
                    int r8 = ~r8     // Catch:{ all -> 0x080c }
                    r9 = r4 ^ r13
                    r11 = r4 & r13
                    r9 = r9 | r11
                    int r9 = ~r9     // Catch:{ all -> 0x080c }
                    r11 = r8 ^ r9
                    r8 = r8 & r9
                    r8 = r8 | r11
                    int r8 = r8 * 676
                    int r8 = r8 + r10
                    int r9 = ~r13     // Catch:{ all -> 0x080c }
                    r9 = r9 | r12
                    int r9 = ~r9     // Catch:{ all -> 0x080c }
                    r10 = r12 ^ r4
                    r11 = r12 & r4
                    r10 = r10 | r11
                    int r10 = ~r10     // Catch:{ all -> 0x080c }
                    r9 = r9 | r10
                    r10 = r13 | 27
                    r11 = r10 ^ r1
                    r10 = r10 & r1
                    r10 = r10 | r11
                    int r10 = ~r10     // Catch:{ all -> 0x080c }
                    r11 = r9 ^ r10
                    r9 = r9 & r10
                    r9 = r9 | r11
                    int r9 = r9 * 676
                    r10 = r8 & r9
                    r8 = r8 | r9
                    int r10 = r10 + r8
                    byte r8 = (byte) r10     // Catch:{ all -> 0x080c }
                    r9 = 0
                    int r10 = android.view.View.combineMeasuredStates(r9, r9)     // Catch:{ all -> 0x080c }
                    int r9 = -r10
                    r10 = r9 | 1
                    r11 = 1
                    int r10 = r10 << r11
                    r9 = r9 ^ r11
                    int r10 = r10 - r9
                    java.lang.String r9 = "㗇"
                    java.lang.Object[] r12 = new java.lang.Object[r11]     // Catch:{ all -> 0x080c }
                    a(r8, r10, r9, r12)     // Catch:{ all -> 0x080c }
                    r8 = 0
                    r9 = r12[r8]     // Catch:{ all -> 0x080c }
                    java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x080c }
                    boolean r0 = r0.equals(r9)     // Catch:{ all -> 0x080c }
                    r5.close()     // Catch:{ Exception -> 0x0809 }
                    r6.close()     // Catch:{ Exception -> 0x0809 }
                    goto L_0x0814
                L_0x0809:
                    goto L_0x078a
                L_0x080c:
                    r0 = move-exception
                    r5.close()     // Catch:{ Exception -> 0x0809 }
                    r6.close()     // Catch:{ Exception -> 0x0809 }
                    throw r0     // Catch:{ Exception -> 0x0809 }
                L_0x0814:
                    if (r0 == 0) goto L_0x09d1
                    java.io.File r0 = new java.io.File     // Catch:{ Exception -> 0x08da }
                    r5 = 0
                    int r6 = android.view.View.getDefaultSize(r5, r5)     // Catch:{ Exception -> 0x08da }
                    int r6 = -r6
                    int r6 = ~r6     // Catch:{ Exception -> 0x08da }
                    int r6 = 47 - r6
                    byte r6 = (byte) r6     // Catch:{ Exception -> 0x08da }
                    long r8 = android.widget.ExpandableListView.getPackedPositionForGroup(r5)     // Catch:{ Exception -> 0x08da }
                    r10 = 0
                    int r12 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
                    int r12 = r12 + 36
                    java.lang.String r8 = "\"\u0005\"\u0003\"\u001d#\r\u0001!\u0017\"\u0007\u0001\r\u0019\u001d\u001f\u000b\u0010\u0001\u0011\u0003\u0004\u001d\u001f\u000b\u0010\u0001\u0011\u0003\u0004\u001a\u0019!\u0004"
                    r9 = 1
                    java.lang.Object[] r10 = new java.lang.Object[r9]     // Catch:{ Exception -> 0x08da }
                    a(r6, r12, r8, r10)     // Catch:{ Exception -> 0x08da }
                    r6 = r10[r5]     // Catch:{ Exception -> 0x08da }
                    java.lang.String r6 = (java.lang.String) r6     // Catch:{ Exception -> 0x08da }
                    r0.<init>(r6)     // Catch:{ Exception -> 0x08da }
                    boolean r5 = r0.canRead()     // Catch:{ Exception -> 0x08da }
                    if (r5 != 0) goto L_0x0846
                    r5 = 92
                L_0x0843:
                    r6 = 16
                    goto L_0x0849
                L_0x0846:
                    r5 = 16
                    goto L_0x0843
                L_0x0849:
                    if (r5 == r6) goto L_0x0856
                    int r0 = f11635d
                    int r0 = r0 + 49
                    int r0 = r0 % 128
                    f11636e = r0
                L_0x0853:
                    r0 = 0
                    goto L_0x08e5
                L_0x0856:
                    java.io.FileReader r5 = new java.io.FileReader     // Catch:{ Exception -> 0x08da }
                    r5.<init>(r0)     // Catch:{ Exception -> 0x08da }
                    java.io.BufferedReader r6 = new java.io.BufferedReader     // Catch:{ Exception -> 0x08da }
                    r6.<init>(r5)     // Catch:{ Exception -> 0x08da }
                    java.lang.String r0 = r6.readLine()     // Catch:{ all -> 0x08dd }
                    int r8 = android.text.TextUtils.getTrimmedLength(r3)     // Catch:{ all -> 0x08dd }
                    int r9 = r8 * 567
                    r10 = r9 | -15820(0xffffffffffffc234, float:NaN)
                    r11 = 1
                    int r10 = r10 << r11
                    r9 = r9 ^ -15820(0xffffffffffffc234, float:NaN)
                    int r10 = r10 - r9
                    int r9 = ~r8     // Catch:{ all -> 0x08dd }
                    r11 = r9 ^ 28
                    r12 = r9 & 28
                    r11 = r11 | r12
                    int r11 = ~r11     // Catch:{ all -> 0x08dd }
                    int r12 = ~r8     // Catch:{ all -> 0x08dd }
                    r13 = r12 ^ r1
                    r12 = r12 & r1
                    r12 = r12 | r13
                    int r12 = ~r12     // Catch:{ all -> 0x08dd }
                    r11 = r11 | r12
                    int r11 = r11 * -566
                    r12 = r10 ^ r11
                    r10 = r10 & r11
                    r11 = 1
                    int r10 = r10 << r11
                    int r12 = r12 + r10
                    r10 = -29
                    r11 = r10 ^ r8
                    r8 = r8 & r10
                    r8 = r8 | r11
                    int r8 = ~r8     // Catch:{ all -> 0x08dd }
                    int r8 = r8 * 566
                    int r8 = -r8
                    int r8 = -r8
                    r11 = r12 ^ r8
                    r8 = r8 & r12
                    r12 = 1
                    int r8 = r8 << r12
                    int r11 = r11 + r8
                    r8 = r9 ^ -29
                    r9 = r9 & r10
                    r8 = r8 | r9
                    r9 = r8 ^ r1
                    r8 = r8 & r1
                    r8 = r8 | r9
                    int r8 = ~r8     // Catch:{ all -> 0x08dd }
                    int r8 = r8 * 566
                    int r8 = -r8
                    int r8 = -r8
                    r9 = r11 ^ r8
                    r8 = r8 & r11
                    r10 = 1
                    int r8 = r8 << r10
                    int r9 = r9 + r8
                    byte r8 = (byte) r9     // Catch:{ all -> 0x08dd }
                    int r3 = android.view.KeyEvent.keyCodeFromString(r3)     // Catch:{ all -> 0x08dd }
                    int r3 = -r3
                    r9 = r3 ^ 1
                    r3 = r3 & r10
                    int r3 = r3 << r10
                    int r9 = r9 + r3
                    java.lang.String r3 = "㗇"
                    java.lang.Object[] r11 = new java.lang.Object[r10]     // Catch:{ all -> 0x08dd }
                    a(r8, r9, r3, r11)     // Catch:{ all -> 0x08dd }
                    r3 = 0
                    r8 = r11[r3]     // Catch:{ all -> 0x08dd }
                    java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x08dd }
                    boolean r0 = r0.equals(r8)     // Catch:{ all -> 0x08dd }
                    r5.close()     // Catch:{ Exception -> 0x08da }
                    r6.close()     // Catch:{ Exception -> 0x08da }
                    int r3 = f11636e
                    r5 = r3 ^ 93
                    r3 = r3 & 93
                    r6 = 1
                    int r3 = r3 << r6
                    int r5 = r5 + r3
                    int r5 = r5 % 128
                    f11635d = r5
                    goto L_0x08e5
                L_0x08da:
                    goto L_0x0853
                L_0x08dd:
                    r0 = move-exception
                    r5.close()     // Catch:{ Exception -> 0x08da }
                    r6.close()     // Catch:{ Exception -> 0x08da }
                    throw r0     // Catch:{ Exception -> 0x08da }
                L_0x08e5:
                    if (r0 == 0) goto L_0x08ea
                    r0 = 75
                    goto L_0x08ec
                L_0x08ea:
                    r0 = 22
                L_0x08ec:
                    r3 = 75
                    if (r0 == r3) goto L_0x08f4
                L_0x08f0:
                    r3 = 4
                    r5 = 0
                    goto L_0x09d3
                L_0x08f4:
                    if (r7 == 0) goto L_0x08f9
                    r0 = 63
                    goto L_0x08fb
                L_0x08f9:
                    r0 = 47
                L_0x08fb:
                    r3 = 63
                    if (r0 == r3) goto L_0x0900
                    goto L_0x08f0
                L_0x0900:
                    r0 = r1 & -21
                    r3 = r4 & 20
                    r0 = r0 | r3
                    r3 = 4
                    java.lang.Object[] r3 = new java.lang.Object[r3]
                    r4 = 1
                    int[] r5 = new int[r4]
                    r6 = 0
                    r3[r6] = r5
                    int[] r5 = new int[r4]
                    r8 = 2
                    r3[r8] = r5
                    int[] r8 = new int[r4]
                    r9 = 3
                    r3[r9] = r8
                    int[] r8 = (int[]) r8
                    r8[r6] = r1
                    int[] r5 = (int[]) r5
                    r5[r6] = r0
                    r3[r4] = r7
                    int r0 = java.lang.Thread.activeCount()
                    r1 = 427558465(0x197c0641, float:1.3029358E-23)
                    r4 = r0 | r1
                    int r4 = r4 * -50
                    r5 = -2070664545(0xffffffff84942a9f, float:-3.4833774E-36)
                    int r4 = r4 + r5
                    r5 = -287834113(0xffffffffeed7ffff, float:-3.3424379E28)
                    r5 = r5 | r0
                    int r5 = ~r5
                    int r0 = ~r0
                    r6 = -925530261(0xffffffffc8d5876b, float:-437307.34)
                    r6 = r6 | r0
                    r7 = -637696149(0xffffffffd9fd876b, float:-8.9202578E15)
                    r7 = r7 | r0
                    int r7 = ~r7
                    r5 = r5 | r7
                    int r5 = r5 * 50
                    int r5 = r5 + r4
                    int r4 = ~r6
                    r6 = 637696148(0x26027894, float:4.5266224E-16)
                    r4 = r4 | r6
                    r0 = r0 | r1
                    int r0 = ~r0
                    r0 = r0 | r4
                    int r0 = r0 * 50
                    int r0 = r0 + r5
                    int r1 = com.facetec.sdk.gd.AnonymousClass26.c()
                    int r4 = r0 * 193
                    r5 = 3088(0xc10, float:4.327E-42)
                    r6 = r5 | r4
                    r7 = 1
                    int r6 = r6 << r7
                    r4 = r4 ^ r5
                    int r6 = r6 - r4
                    int r4 = ~r1
                    r5 = -17
                    r7 = r5 ^ r0
                    r8 = r5 & r0
                    r7 = r7 | r8
                    int r7 = ~r7
                    r8 = r4 ^ r7
                    r7 = r7 & r4
                    r7 = r7 | r8
                    int r7 = r7 * -192
                    int r7 = r7 + r6
                    int r6 = ~r0
                    r8 = r5 ^ r6
                    r9 = r5 & r6
                    r5 = r8 | r9
                    int r5 = ~r5
                    r8 = r6 ^ r4
                    r4 = r4 & r6
                    r4 = r4 | r8
                    int r4 = ~r4
                    r8 = r5 ^ r4
                    r4 = r4 & r5
                    r4 = r4 | r8
                    int r4 = r4 * -384
                    int r4 = -r4
                    int r4 = -r4
                    int r4 = ~r4
                    int r7 = r7 - r4
                    r4 = 1
                    int r7 = r7 - r4
                    int r4 = ~r0
                    r5 = -17
                    r8 = r5 ^ r4
                    r4 = r4 & r5
                    r4 = r4 | r8
                    r5 = r4 ^ r1
                    r4 = r4 & r1
                    r4 = r4 | r5
                    int r4 = ~r4
                    int r5 = ~r1
                    r5 = r5 | r6
                    r6 = r5 ^ 16
                    r8 = 16
                    r5 = r5 & r8
                    r5 = r5 | r6
                    int r5 = ~r5
                    r6 = r4 ^ r5
                    r4 = r4 & r5
                    r4 = r4 | r6
                    r5 = r0 ^ 16
                    r0 = r0 & r8
                    r0 = r0 | r5
                    r5 = r0 ^ r1
                    r0 = r0 & r1
                    r0 = r0 | r5
                    int r0 = ~r0
                    r1 = r4 ^ r0
                    r0 = r0 & r4
                    r0 = r0 | r1
                    int r0 = r0 * 192
                    int r0 = ~r0
                    int r7 = r7 - r0
                    r1 = 1
                    int r7 = r7 - r1
                    int r0 = -r7
                    int r0 = -r0
                    r1 = r2 & r0
                    r0 = r0 | r2
                    int r1 = r1 + r0
                    int r0 = r1 << 13
                    r2 = r1 & r0
                    int r2 = ~r2
                    r0 = r0 | r1
                    r0 = r0 & r2
                    int r1 = r0 >>> 17
                    int r2 = ~r1
                    r2 = r2 & r0
                    int r0 = ~r0
                    r0 = r0 & r1
                    r0 = r0 | r2
                    int r1 = r0 << 5
                    r0 = r0 ^ r1
                    r5 = 0
                    r1 = r3[r5]
                    int[] r1 = (int[]) r1
                    r1[r5] = r0
                    return r3
                L_0x09d1:
                    r5 = 0
                    r3 = 4
                L_0x09d3:
                    java.lang.Object[] r0 = new java.lang.Object[r3]
                    r3 = 1
                    int[] r6 = new int[r3]
                    r0[r5] = r6
                    int[] r6 = new int[r3]
                    r7 = 2
                    r0[r7] = r6
                    int[] r7 = new int[r3]
                    r8 = 3
                    r0[r8] = r7
                    int[] r7 = (int[]) r7
                    r7[r5] = r1
                    int[] r6 = (int[]) r6
                    r6[r5] = r1
                    r1 = 0
                    r0[r3] = r1
                    java.lang.Runtime r1 = java.lang.Runtime.getRuntime()
                    long r5 = r1.totalMemory()
                    int r1 = (int) r5
                    int r3 = ~r1
                    r5 = 1053141347(0x3ec5a963, float:0.38605794)
                    r5 = r5 | r3
                    int r5 = ~r5
                    r6 = 18895888(0x1205410, float:2.944767E-38)
                    r5 = r5 | r6
                    int r5 = r5 * -108
                    r6 = -1699737827(0xffffffff9ab00f1d, float:-7.281631E-23)
                    int r5 = r5 + r6
                    r6 = -299947379(0xffffffffee1f2a8d, float:-1.2314889E28)
                    r6 = r6 | r1
                    int r6 = ~r6
                    r7 = 772089857(0x2e052801, float:3.027623E-11)
                    r6 = r6 | r7
                    r8 = 299947378(0x11e0d572, float:3.5472514E-28)
                    r3 = r3 | r8
                    int r3 = ~r3
                    r3 = r3 | r6
                    int r3 = r3 * 54
                    int r3 = r3 + r5
                    r1 = r1 | r7
                    int r1 = r1 * 54
                    int r1 = r1 + r3
                    int r3 = r1 * -747
                    int r3 = -r3
                    int r3 = -r3
                    r5 = -1
                    r6 = r5 ^ r1
                    r5 = r6 | r1
                    int r5 = ~r5
                    int r6 = ~r4
                    r7 = r5 ^ r6
                    r5 = r5 & r6
                    r5 = r5 | r7
                    int r5 = r5 * -374
                    r6 = r3 & r5
                    r3 = r3 | r5
                    int r6 = r6 + r3
                    int r1 = ~r1
                    int r3 = ~r1
                    int r3 = r3 * 748
                    int r3 = -r3
                    int r3 = -r3
                    r5 = r6 ^ r3
                    r3 = r3 & r6
                    r6 = 1
                    int r3 = r3 << r6
                    int r5 = r5 + r3
                    r3 = -1
                    r3 = r3 ^ r1
                    r1 = r1 | r3
                    int r1 = ~r1
                    int r3 = ~r4
                    r4 = r1 ^ r3
                    r1 = r1 & r3
                    r1 = r1 | r4
                    int r1 = r1 * 374
                    r3 = r5 & r1
                    r1 = r1 | r5
                    int r3 = r3 + r1
                    int r1 = ~r3
                    int r1 = r2 - r1
                    r2 = 1
                    int r1 = r1 - r2
                    int r2 = r1 << 13
                    r1 = r1 ^ r2
                    int r2 = r1 >>> 17
                    r3 = r1 & r2
                    int r3 = ~r3
                    r1 = r1 | r2
                    r1 = r1 & r3
                    int r2 = r1 << 5
                    r1 = r1 ^ r2
                    r2 = 0
                    r3 = r0[r2]
                    int[] r3 = (int[]) r3
                    r3[r2] = r1
                    return r0
                L_0x0a68:
                    java.lang.Throwable r1 = r0.getCause()
                    if (r1 == 0) goto L_0x0a6f
                    throw r1
                L_0x0a6f:
                    throw r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.gd.AnonymousClass35.c(int, int):java.lang.Object[]");
            }

            private static Number e(gm gmVar) {
                if (gmVar.h() == gi.NULL) {
                    gmVar.m();
                    int i6 = f11636e + 59;
                    f11635d = i6 % 128;
                    if (i6 % 2 == 0) {
                        return null;
                    }
                    throw null;
                }
                try {
                    Integer valueOf = Integer.valueOf(gmVar.k());
                    int i9 = f11636e + 7;
                    f11635d = i9 % 128;
                    if (i9 % 2 == 0) {
                        return valueOf;
                    }
                    throw null;
                } catch (NumberFormatException e9) {
                    throw new ep((Throwable) e9);
                }
            }

            /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            private static void g(byte r6, int r7, int r8, java.lang.Object[] r9) {
                /*
                    int r6 = r6 * 2
                    int r0 = r6 + 1
                    int r8 = r8 * 2
                    int r8 = r8 + 99
                    int r7 = r7 + 4
                    byte[] r1 = $$a
                    byte[] r0 = new byte[r0]
                    r2 = 0
                    if (r1 != 0) goto L_0x0016
                    r3 = r1
                    r4 = 0
                    r1 = r8
                    r8 = r7
                    goto L_0x0030
                L_0x0016:
                    r3 = 0
                L_0x0017:
                    byte r4 = (byte) r8
                    int r7 = r7 + 1
                    r0[r3] = r4
                    if (r3 != r6) goto L_0x0026
                    java.lang.String r6 = new java.lang.String
                    r6.<init>(r0, r2)
                    r9[r2] = r6
                    return
                L_0x0026:
                    int r3 = r3 + 1
                    byte r4 = r1[r7]
                    r5 = r8
                    r8 = r7
                    r7 = r4
                    r4 = r3
                    r3 = r1
                    r1 = r5
                L_0x0030:
                    int r7 = -r7
                    int r7 = r7 + r1
                    r1 = r3
                    r3 = r4
                    r5 = r8
                    r8 = r7
                    r7 = r5
                    goto L_0x0017
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.gd.AnonymousClass35.g(byte, int, int, java.lang.Object[]):void");
            }

            public static void init$0() {
                $$a = new byte[]{69, Framer.STDIN_FRAME_PREFIX, 121, 48};
                $$b = 156;
            }

            public static void init$1() {
                $$c = new byte[]{89, 11, -111, 78};
                $$d = 11;
            }

            public final /* synthetic */ Object b(gm gmVar) {
                int i6 = f11636e + 93;
                f11635d = i6 % 128;
                if (i6 % 2 == 0) {
                    Number e9 = e(gmVar);
                    f11636e = (f11635d + 7) % 128;
                    return e9;
                }
                e(gmVar);
                throw null;
            }

            public final /* synthetic */ void b(gr grVar, Object obj) {
                int i6 = (f11636e + 125) % 128;
                f11635d = i6;
                Number number = (Number) obj;
                if (number == null) {
                    int i9 = i6 + 11;
                    f11636e = i9 % 128;
                    if (i9 % 2 != 0) {
                        grVar.f();
                    } else {
                        grVar.f();
                        throw null;
                    }
                } else {
                    grVar.c((long) number.intValue());
                }
            }
        };
        f11522L = r04;
        f11540g = d(Integer.TYPE, Integer.class, r04);
        ey<AtomicInteger> e11 = new ey<AtomicInteger>() {

            /* renamed from: a  reason: collision with root package name */
            public static int f11627a;

            /* renamed from: c  reason: collision with root package name */
            public static int f11628c;

            private static AtomicInteger a(gm gmVar) {
                try {
                    return new AtomicInteger(gmVar.k());
                } catch (NumberFormatException e9) {
                    throw new ep((Throwable) e9);
                }
            }

            public static int c() {
                int i6 = f11628c;
                int i9 = i6 % 9814084;
                f11628c = i6 + 1;
                if (i9 != 0) {
                    return f11627a;
                }
                int myTid = Process.myTid();
                f11627a = myTid;
                return myTid;
            }

            public final /* synthetic */ Object b(gm gmVar) {
                return a(gmVar);
            }

            public final /* synthetic */ void b(gr grVar, Object obj) {
                grVar.c((long) ((AtomicInteger) obj).get());
            }
        }.e();
        f11524N = e11;
        f11541h = d(AtomicInteger.class, e11);
        ey<AtomicBoolean> e12 = new ey<AtomicBoolean>() {

            /* renamed from: b  reason: collision with root package name */
            public static int f11631b;

            /* renamed from: e  reason: collision with root package name */
            public static int f11632e;

            public final /* synthetic */ void b(gr grVar, Object obj) {
                grVar.d(((AtomicBoolean) obj).get());
            }

            public final /* synthetic */ Object b(gm gmVar) {
                return new AtomicBoolean(gmVar.g());
            }

            public static int b() {
                int i6 = f11631b;
                int i9 = i6 % 9386762;
                f11631b = i6 + 1;
                if (i9 != 0) {
                    return f11632e;
                }
                int freeMemory = (int) Runtime.getRuntime().freeMemory();
                f11632e = freeMemory;
                return freeMemory;
            }
        }.e();
        f11521K = e12;
        f11539f = d(AtomicBoolean.class, e12);
        ey<AtomicIntegerArray> e13 = new ey<AtomicIntegerArray>() {

            /* renamed from: a  reason: collision with root package name */
            public static int f11623a;

            /* renamed from: e  reason: collision with root package name */
            public static int f11624e;

            private static AtomicIntegerArray a(gm gmVar) {
                ArrayList arrayList = new ArrayList();
                gmVar.a();
                while (gmVar.d()) {
                    try {
                        arrayList.add(Integer.valueOf(gmVar.k()));
                    } catch (NumberFormatException e9) {
                        throw new ep((Throwable) e9);
                    }
                }
                gmVar.e();
                int size = arrayList.size();
                AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
                for (int i6 = 0; i6 < size; i6++) {
                    atomicIntegerArray.set(i6, ((Integer) arrayList.get(i6)).intValue());
                }
                return atomicIntegerArray;
            }

            public static int d() {
                int i6 = f11624e;
                int i9 = i6 % 7038244;
                f11624e = i6 + 1;
                if (i9 != 0) {
                    return f11623a;
                }
                int activeCount = Thread.activeCount();
                f11623a = activeCount;
                return activeCount;
            }

            public final /* synthetic */ Object b(gm gmVar) {
                return a(gmVar);
            }

            public final /* synthetic */ void b(gr grVar, Object obj) {
                AtomicIntegerArray atomicIntegerArray = (AtomicIntegerArray) obj;
                grVar.e();
                int length = atomicIntegerArray.length();
                for (int i6 = 0; i6 < length; i6++) {
                    grVar.c((long) atomicIntegerArray.get(i6));
                }
                grVar.a();
            }
        }.e();
        f11523M = e13;
        f11542i = d(AtomicIntegerArray.class, e13);
        AnonymousClass8 r05 = new ey<Character>() {

            /* renamed from: b  reason: collision with root package name */
            public static int f11647b;

            /* renamed from: d  reason: collision with root package name */
            public static int f11648d;

            public static int d() {
                int i6 = f11648d;
                int i9 = i6 % 7961859;
                f11648d = i6 + 1;
                if (i9 != 0) {
                    return f11647b;
                }
                int myPid = Process.myPid();
                f11647b = myPid;
                return myPid;
            }

            public final /* synthetic */ void b(gr grVar, Object obj) {
                String str;
                Character ch = (Character) obj;
                if (ch == null) {
                    str = null;
                } else {
                    str = String.valueOf(ch);
                }
                grVar.b(str);
            }

            public final /* synthetic */ Object b(gm gmVar) {
                if (gmVar.h() == gi.NULL) {
                    gmVar.m();
                    return null;
                }
                String f9 = gmVar.f();
                if (f9.length() == 1) {
                    return Character.valueOf(f9.charAt(0));
                }
                StringBuilder s3 = h.s("Expecting character, got: ", f9, "; at ");
                s3.append(gmVar.q());
                throw new ep(s3.toString());
            }
        };
        f11520J = r05;
        f11545m = d(Character.TYPE, Character.class, r05);
        AnonymousClass13 r06 = new ey<StringBuilder>() {

            /* renamed from: a  reason: collision with root package name */
            public static int f11572a;

            /* renamed from: e  reason: collision with root package name */
            public static int f11573e;

            public final /* synthetic */ void b(gr grVar, Object obj) {
                String str;
                StringBuilder sb = (StringBuilder) obj;
                if (sb == null) {
                    str = null;
                } else {
                    str = sb.toString();
                }
                grVar.b(str);
            }

            public final /* synthetic */ Object b(gm gmVar) {
                if (gmVar.h() != gi.NULL) {
                    return new StringBuilder(gmVar.f());
                }
                gmVar.m();
                return null;
            }

            public static int b() {
                int i6 = f11573e;
                int i9 = i6 % 9905203;
                f11573e = i6 + 1;
                if (i9 != 0) {
                    return f11572a;
                }
                int i10 = (int) Runtime.getRuntime().totalMemory();
                f11572a = i10;
                return i10;
            }
        };
        f11527R = r06;
        f11551s = d(StringBuilder.class, r06);
        AnonymousClass11 r07 = new ey<StringBuffer>() {

            /* renamed from: b  reason: collision with root package name */
            public static int f11567b;

            /* renamed from: d  reason: collision with root package name */
            public static int f11568d;

            public static int d() {
                int i6 = f11568d;
                int i9 = i6 % 9320307;
                f11568d = i6 + 1;
                if (i9 != 0) {
                    return f11567b;
                }
                int h5 = h.h();
                f11567b = h5;
                return h5;
            }

            public final /* synthetic */ void b(gr grVar, Object obj) {
                String str;
                StringBuffer stringBuffer = (StringBuffer) obj;
                if (stringBuffer == null) {
                    str = null;
                } else {
                    str = stringBuffer.toString();
                }
                grVar.b(str);
            }

            public final /* synthetic */ Object b(gm gmVar) {
                if (gmVar.h() != gi.NULL) {
                    return new StringBuffer(gmVar.f());
                }
                gmVar.m();
                return null;
            }
        };
        f11525O = r07;
        f11552t = d(StringBuffer.class, r07);
        AnonymousClass12 r08 = new ey<URL>() {
            private static final byte[] $$a = null;
            private static final int $$b = 0;
            private static final byte[] $$c = null;
            private static final int $$d = 0;
            private static int $10 = 0;
            private static int $11 = 1;

            /* renamed from: a  reason: collision with root package name */
            private static int f11569a = 0;

            /* renamed from: b  reason: collision with root package name */
            private static int f11570b = -697709063;

            /* renamed from: c  reason: collision with root package name */
            private static int f11571c = 1;

            /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            private static java.lang.String $$e(byte r6, short r7, int r8) {
                /*
                    int r8 = r8 * 3
                    int r0 = r8 + 1
                    int r7 = r7 * 2
                    int r7 = r7 + 69
                    int r6 = r6 * 2
                    int r6 = 3 - r6
                    byte[] r1 = $$c
                    byte[] r0 = new byte[r0]
                    r2 = 0
                    if (r1 != 0) goto L_0x0018
                    r3 = r1
                    r4 = 0
                    r1 = r7
                    r7 = r6
                    goto L_0x002f
                L_0x0018:
                    r3 = 0
                L_0x0019:
                    byte r4 = (byte) r7
                    r0[r3] = r4
                    int r4 = r3 + 1
                    if (r3 != r8) goto L_0x0026
                    java.lang.String r6 = new java.lang.String
                    r6.<init>(r0, r2)
                    return r6
                L_0x0026:
                    int r6 = r6 + 1
                    byte r3 = r1[r6]
                    r5 = r7
                    r7 = r6
                    r6 = r3
                    r3 = r1
                    r1 = r5
                L_0x002f:
                    int r6 = -r6
                    int r6 = r6 + r1
                    r1 = r3
                    r3 = r4
                    r5 = r7
                    r7 = r6
                    r6 = r5
                    goto L_0x0019
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.gd.AnonymousClass12.$$e(byte, short, int):java.lang.String");
            }

            static {
                init$1();
                init$0();
            }

            private static void d(int i6, boolean z9, int i9, int i10, String str, Object[] objArr) {
                Object obj;
                Class<Object> cls;
                int i11;
                int i12 = i6;
                int i13 = i9;
                int i14 = 0;
                if (str != null) {
                    int i15 = $11 + 123;
                    $10 = i15 % 128;
                    if (i15 % 2 == 0) {
                        obj = str.toCharArray();
                    } else {
                        str.toCharArray();
                        throw null;
                    }
                } else {
                    obj = str;
                }
                char[] cArr = (char[]) obj;
                ha haVar = new ha();
                char[] cArr2 = new char[i13];
                haVar.f11776d = 0;
                while (true) {
                    int i16 = haVar.f11776d;
                    cls = Object.class;
                    if (i16 >= i13) {
                        break;
                    }
                    $10 = ($11 + 33) % 128;
                    char c9 = cArr[i16];
                    haVar.f11774a = c9;
                    char c10 = (char) (i10 + c9);
                    cArr2[i16] = c10;
                    try {
                        Object[] objArr2 = new Object[2];
                        objArr2[1] = Integer.valueOf(f11570b);
                        objArr2[i14] = Integer.valueOf(c10);
                        Object c11 = jf.c(-46826885);
                        if (c11 == null) {
                            byte b9 = (byte) i14;
                            byte b10 = (byte) (b9 + 1);
                            String $$e = $$e(b9, b10, (byte) (b10 - 1));
                            Class cls2 = Integer.TYPE;
                            c11 = jf.c((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 24, (char) (TypedValue.complexToFloat(i14) > 0.0f ? 1 : (TypedValue.complexToFloat(i14) == 0.0f ? 0 : -1)), 593 - KeyEvent.keyCodeFromString(""), 766393941, false, $$e, new Class[]{cls2, cls2});
                        }
                        cArr2[i16] = ((Character) ((Method) c11).invoke((Object) null, objArr2)).charValue();
                        Object[] objArr3 = new Object[2];
                        objArr3[1] = haVar;
                        objArr3[0] = haVar;
                        Object c12 = jf.c(857350968);
                        if (c12 == null) {
                            byte b11 = (byte) 0;
                            byte b12 = (byte) b11;
                            c12 = jf.c(Color.alpha(0) + 24, (char) Color.argb(0, 0, 0, 0), (ViewConfiguration.getJumpTapTimeout() >> 16) + 641, -478058730, false, $$e(b11, b12, (byte) b12), new Class[]{cls, cls});
                        }
                        ((Method) c12).invoke((Object) null, objArr3);
                        i14 = 0;
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause != null) {
                            throw cause;
                        }
                        throw th;
                    }
                }
                if (i12 > 0) {
                    haVar.f11775c = i12;
                    char[] cArr3 = new char[i13];
                    i11 = 0;
                    System.arraycopy(cArr2, 0, cArr3, 0, i13);
                    int i17 = haVar.f11775c;
                    System.arraycopy(cArr3, 0, cArr2, i13 - i17, i17);
                    int i18 = haVar.f11775c;
                    System.arraycopy(cArr3, i18, cArr2, 0, i13 - i18);
                } else {
                    i11 = 0;
                }
                if (z9) {
                    char[] cArr4 = new char[i13];
                    haVar.f11776d = i11;
                    $10 = ($11 + 95) % 128;
                    while (true) {
                        int i19 = haVar.f11776d;
                        if (i19 >= i13) {
                            break;
                        }
                        cArr4[i19] = cArr2[(i13 - i19) - 1];
                        Object[] objArr4 = new Object[2];
                        objArr4[1] = haVar;
                        objArr4[0] = haVar;
                        Object c13 = jf.c(857350968);
                        if (c13 == null) {
                            byte b13 = (byte) 0;
                            byte b14 = (byte) b13;
                            c13 = jf.c((SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 23, (char) ((Process.getThreadPriority(0) + 20) >> 6), ((byte) KeyEvent.getModifierMetaStateMask()) + 642, -478058730, false, $$e(b13, b14, (byte) b14), new Class[]{cls, cls});
                        }
                        ((Method) c13).invoke((Object) null, objArr4);
                    }
                    cArr2 = cArr4;
                }
                objArr[0] = new String(cArr2);
            }

            /* JADX WARNING: Code restructure failed: missing block: B:39:0x05fe, code lost:
                if (r0.contains(((java.lang.reflect.Field) r3).get((java.lang.Object) null)) != false) goto L_0x0600;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:55:0x081f, code lost:
                r0 = move-exception;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:56:0x0820, code lost:
                r7 = r4;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:68:0x08e9, code lost:
                throw r3;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:69:0x08ea, code lost:
                throw r0;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:78:0x096f, code lost:
                r0 = move-exception;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:86:?, code lost:
                r4 = r0.getCause();
             */
            /* JADX WARNING: Code restructure failed: missing block: B:87:0x09ba, code lost:
                if (r4 != null) goto L_0x09bc;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:88:0x09bc, code lost:
                throw r4;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:89:0x09bd, code lost:
                throw r0;
             */
            /* JADX WARNING: Exception block dominator not found, dom blocks: [B:51:0x07d5, B:59:0x0895, B:74:0x0925] */
            /* JADX WARNING: Removed duplicated region for block: B:91:0x09c0  */
            /* JADX WARNING: Removed duplicated region for block: B:92:0x09c3  */
            /* JADX WARNING: Removed duplicated region for block: B:95:0x09c9  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public static java.lang.Object[] e(android.content.Context r35, int r36, int r37, int r38) {
                /*
                    r0 = r35
                    r1 = r36
                    r2 = r38
                    r3 = 3
                    r5 = 33
                    r6 = 4
                    r8 = -14
                    r9 = 0
                    r10 = 1
                    int r11 = f11571c
                    r12 = -117(0xffffffffffffff8b, float:NaN)
                    int r11 = r11 - r12
                    int r13 = r11 % 128
                    f11569a = r13
                    r14 = 2
                    int r11 = r11 % r14
                    r15 = 0
                    if (r11 != 0) goto L_0x0afa
                    if (r0 != 0) goto L_0x00ac
                    r0 = r13 & 73
                    r4 = r13 | 73
                    int r0 = r0 + r4
                    int r0 = r0 % 128
                    f11571c = r0
                    java.lang.Object[] r0 = new java.lang.Object[r6]
                    int[] r4 = new int[r10]
                    r0[r9] = r4
                    int[] r5 = new int[r10]
                    r0[r14] = r5
                    int[] r6 = new int[r10]
                    r0[r3] = r6
                    int[] r6 = (int[]) r6
                    r6[r9] = r1
                    int[] r5 = (int[]) r5
                    r5[r9] = r1
                    r0[r10] = r15
                    int r3 = ~r1
                    r5 = 1071020991(0x3fd67bbf, float:1.6756514)
                    r5 = r5 | r3
                    int r5 = ~r5
                    int r5 = r5 * -116
                    r6 = -986380719(0xffffffffc5350651, float:-2896.3948)
                    int r5 = r5 + r6
                    r6 = 517098271(0x1ed24b1f, float:2.2265684E-20)
                    r6 = r6 | r1
                    int r6 = r6 * 116
                    int r6 = r6 + r5
                    r5 = -835990455(0xffffffffce2bcc49, float:-7.2057299E8)
                    r5 = r5 | r1
                    int r5 = ~r5
                    r7 = 282067734(0x10d00316, float:8.204629E-29)
                    r5 = r5 | r7
                    int r5 = r5 * 116
                    int r5 = r5 + r6
                    int r6 = r5 << 1
                    int r6 = r6 - r5
                    int r5 = r6 * 217
                    int r7 = r2 * -215
                    int r7 = r7 + r5
                    r5 = r6 ^ r1
                    r1 = r1 & r6
                    r1 = r1 | r5
                    int r1 = ~r1
                    int r1 = r1 * 216
                    int r1 = ~r1
                    int r7 = r7 - r1
                    int r7 = r7 - r10
                    int r1 = ~r2
                    r5 = r6 ^ r1
                    r1 = r1 & r6
                    r1 = r1 | r5
                    r5 = r1 ^ r3
                    r1 = r1 & r3
                    r1 = r1 | r5
                    int r1 = r1 * -216
                    int r1 = -r1
                    int r1 = -r1
                    r5 = r7 | r1
                    int r5 = r5 << r10
                    r1 = r1 ^ r7
                    int r5 = r5 - r1
                    r1 = r3 ^ r6
                    r3 = r3 & r6
                    r1 = r1 | r3
                    int r1 = ~r1
                    r3 = r2 ^ r1
                    r1 = r1 & r2
                    r1 = r1 | r3
                    int r1 = r1 * 216
                    int r1 = -r1
                    int r1 = -r1
                    r2 = r5 | r1
                    int r2 = r2 << r10
                    r1 = r1 ^ r5
                    int r2 = r2 - r1
                    int r1 = r2 << 13
                    r1 = r1 ^ r2
                    int r2 = r1 >>> 17
                    r3 = r1 & r2
                    int r3 = ~r3
                    r1 = r1 | r2
                    r1 = r1 & r3
                    int r2 = r1 << 5
                    r1 = r1 ^ r2
                    int[] r4 = (int[]) r4
                    r4[r9] = r1
                    int r13 = r13 + 21
                    int r13 = r13 % 128
                    f11571c = r13
                    return r0
                L_0x00ac:
                    int r11 = android.view.Gravity.getAbsoluteGravity(r9, r9)     // Catch:{ all -> 0x0af1 }
                    int r11 = -r11
                    int r13 = r11 * -209
                    int r13 = r13 + -2717
                    int r7 = ~r11     // Catch:{ all -> 0x0af1 }
                    r17 = r7 ^ -14
                    r18 = r7 & -14
                    r4 = r17 | r18
                    int r4 = ~r4     // Catch:{ all -> 0x0af1 }
                    int r4 = r4 * 210
                    int r4 = -r4
                    int r4 = -r4
                    int r4 = ~r4     // Catch:{ all -> 0x0af1 }
                    int r13 = r13 - r4
                    int r13 = r13 - r10
                    int r4 = ~r1     // Catch:{ all -> 0x0af1 }
                    r3 = r8 | r4
                    int r3 = ~r3     // Catch:{ all -> 0x0af1 }
                    r18 = r7 ^ r1
                    r7 = r7 & r1
                    r7 = r18 | r7
                    int r7 = ~r7     // Catch:{ all -> 0x0af1 }
                    r18 = r3 ^ r7
                    r3 = r3 & r7
                    r3 = r18 | r3
                    int r3 = r3 * 210
                    r7 = r13 ^ r3
                    r3 = r3 & r13
                    int r3 = r3 << r10
                    int r7 = r7 + r3
                    int r3 = ~r11     // Catch:{ all -> 0x0af1 }
                    r13 = r3 ^ r4
                    r3 = r3 & r4
                    r3 = r3 | r13
                    r13 = r3 ^ 13
                    r3 = r3 & 13
                    r3 = r3 | r13
                    int r3 = ~r3     // Catch:{ all -> 0x0af1 }
                    r13 = r8 ^ r11
                    r8 = r8 & r11
                    r8 = r8 | r13
                    r11 = r8 ^ r1
                    r8 = r8 & r1
                    r8 = r8 | r11
                    int r8 = ~r8     // Catch:{ all -> 0x0af1 }
                    r11 = r3 ^ r8
                    r3 = r3 & r8
                    r3 = r3 | r11
                    int r3 = r3 * 210
                    int r3 = -r3
                    int r3 = -r3
                    r8 = r7 & r3
                    r3 = r3 | r7
                    int r20 = r8 + r3
                    int r3 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x0af1 }
                    int r3 = r3 >> 8
                    int r7 = r3 * -183
                    int r7 = r7 + 4255
                    int r8 = ~r3     // Catch:{ all -> 0x0af1 }
                    r8 = r8 | 23
                    int r8 = r8 * -368
                    int r8 = r8 + r7
                    r7 = r3 ^ -24
                    r11 = r3 & -24
                    r7 = r7 | r11
                    r11 = r7 ^ r4
                    r7 = r7 & r4
                    r7 = r7 | r11
                    int r7 = r7 * 184
                    r11 = r8 ^ r7
                    r7 = r7 & r8
                    int r7 = r7 << r10
                    int r11 = r11 + r7
                    int r7 = ~r3     // Catch:{ all -> 0x0af1 }
                    r7 = r7 | -24
                    int r7 = ~r7     // Catch:{ all -> 0x0af1 }
                    r8 = r4 ^ r3
                    r13 = r4 & r3
                    r8 = r8 | r13
                    int r8 = ~r8     // Catch:{ all -> 0x0af1 }
                    r7 = r7 | r8
                    r3 = r3 | 23
                    int r3 = ~r3     // Catch:{ all -> 0x0af1 }
                    r8 = r7 ^ r3
                    r3 = r3 & r7
                    r3 = r3 | r8
                    int r3 = r3 * 184
                    int r3 = -r3
                    int r3 = -r3
                    r7 = r11 & r3
                    r3 = r3 | r11
                    int r22 = r7 + r3
                    r3 = 0
                    float r7 = android.util.TypedValue.complexToFraction(r9, r3, r3)     // Catch:{ all -> 0x0af1 }
                    int r7 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
                    int r23 = 114 - r7
                    java.lang.String r24 = "\u0000\u000f\t\n￾￉￿\u0004\n\r￿\t￼\u000f\u0013\u0000\u000f\t\n￞￉\u000f\t"
                    java.lang.Object[] r7 = new java.lang.Object[r10]     // Catch:{ all -> 0x0af1 }
                    r21 = 1
                    r25 = r7
                    d(r20, r21, r22, r23, r24, r25)     // Catch:{ all -> 0x0af1 }
                    r7 = r7[r9]     // Catch:{ all -> 0x0af1 }
                    java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x0af1 }
                    java.lang.Class r7 = java.lang.Class.forName(r7)     // Catch:{ all -> 0x0af1 }
                    int r8 = android.graphics.Color.alpha(r9)     // Catch:{ all -> 0x0af1 }
                    int r8 = -r8
                    int r8 = ~r8     // Catch:{ all -> 0x0af1 }
                    int r20 = 5 - r8
                    long r21 = android.os.SystemClock.elapsedRealtimeNanos()     // Catch:{ all -> 0x0af1 }
                    r26 = 0
                    int r8 = (r21 > r26 ? 1 : (r21 == r26 ? 0 : -1))
                    r11 = r8 & 17
                    r8 = r8 | 17
                    int r22 = r11 + r8
                    int r8 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x0af1 }
                    int r8 = r8 >> 8
                    int r11 = r8 * 55
                    int r11 = r11 + -12412
                    int r13 = ~r8     // Catch:{ all -> 0x0af1 }
                    r18 = r13 ^ 116(0x74, float:1.63E-43)
                    r21 = r13 & 116(0x74, float:1.63E-43)
                    r6 = r18 | r21
                    int r6 = ~r6     // Catch:{ all -> 0x0af1 }
                    r18 = r4 ^ 116(0x74, float:1.63E-43)
                    r21 = r4 & 116(0x74, float:1.63E-43)
                    r14 = r18 | r21
                    int r14 = ~r14     // Catch:{ all -> 0x0af1 }
                    r18 = r6 ^ r14
                    r6 = r6 & r14
                    r6 = r18 | r6
                    int r6 = r6 * -108
                    int r6 = r6 + r11
                    r11 = r13 ^ r1
                    r13 = r13 & r1
                    r11 = r11 | r13
                    int r11 = ~r11     // Catch:{ all -> 0x0af1 }
                    r13 = r12 | r8
                    int r13 = ~r13     // Catch:{ all -> 0x0af1 }
                    r14 = r11 ^ r13
                    r11 = r11 & r13
                    r11 = r11 | r14
                    r13 = r4 ^ r8
                    r14 = r4 & r8
                    r13 = r13 | r14
                    int r13 = ~r13     // Catch:{ all -> 0x0af1 }
                    r11 = r11 | r13
                    int r11 = r11 * 54
                    int r11 = r11 + r6
                    r6 = r12 | r8
                    int r6 = ~r6     // Catch:{ all -> 0x0af1 }
                    r8 = r1 ^ r6
                    r6 = r6 & r1
                    r6 = r6 | r8
                    int r6 = r6 * 54
                    r8 = r11 & r6
                    r6 = r6 | r11
                    int r23 = r8 + r6
                    java.lang.String r24 = "\b\u0007￢\u0007￿\b\u0000￾\rￚ\t\t\u0005\u0002￼￺\r\u0002"
                    java.lang.Object[] r6 = new java.lang.Object[r10]     // Catch:{ all -> 0x0af1 }
                    r21 = 0
                    r25 = r6
                    d(r20, r21, r22, r23, r24, r25)     // Catch:{ all -> 0x0af1 }
                    r6 = r6[r9]     // Catch:{ all -> 0x0af1 }
                    java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x0af1 }
                    java.lang.reflect.Method r6 = r7.getMethod(r6, r15)     // Catch:{ all -> 0x0af1 }
                    java.lang.Object r0 = r6.invoke(r0, r15)     // Catch:{ all -> 0x0af1 }
                    int r6 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
                    int r6 = r6 >> 24
                    int r7 = r6 * 714
                    int r7 = r7 + -23496
                    int r8 = ~r6
                    int r11 = ~r1
                    r12 = r8 ^ r11
                    r13 = r8 & r11
                    r12 = r12 | r13
                    int r12 = ~r12
                    r13 = r8 ^ 33
                    r8 = r8 & r5
                    r8 = r8 | r13
                    int r8 = ~r8
                    r13 = r12 ^ r8
                    r8 = r8 & r12
                    r8 = r8 | r13
                    r12 = -34
                    r13 = r12 ^ r6
                    r14 = r12 & r6
                    r13 = r13 | r14
                    r14 = r13 ^ r1
                    r13 = r13 & r1
                    r13 = r13 | r14
                    int r13 = ~r13
                    r14 = r8 ^ r13
                    r8 = r8 & r13
                    r8 = r8 | r14
                    int r8 = r8 * -713
                    int r8 = -r8
                    int r8 = -r8
                    r13 = r7 ^ r8
                    r7 = r7 & r8
                    int r7 = r7 << r10
                    int r13 = r13 + r7
                    r7 = -34
                    r8 = r7 ^ r6
                    r6 = r6 & r7
                    r6 = r6 | r8
                    r7 = r6 ^ r1
                    r6 = r6 & r1
                    r6 = r6 | r7
                    int r6 = ~r6
                    int r6 = r6 * 1426
                    int r6 = r6 + r13
                    r7 = r12 ^ r4
                    r8 = r12 & r4
                    r7 = r7 | r8
                    int r7 = ~r7
                    int r7 = r7 * 713
                    r8 = r6 & r7
                    r6 = r6 | r7
                    int r20 = r8 + r6
                    java.lang.String r6 = ""
                    int r7 = android.text.TextUtils.getOffsetBefore(r6, r9)
                    int r22 = 34 - r7
                    int r7 = android.view.ViewConfiguration.getMinimumFlingVelocity()
                    int r7 = r7 >> 16
                    int r8 = com.facetec.sdk.gd.AnonymousClass16.a()
                    int r12 = r7 * -432
                    r13 = -48608(0xffffffffffff4220, float:NaN)
                    int r12 = r12 - r13
                    int r13 = ~r7
                    int r14 = ~r8
                    r18 = r13 ^ r14
                    r14 = r14 & r13
                    r14 = r18 | r14
                    r18 = r14 ^ 112(0x70, float:1.57E-43)
                    r14 = r14 & 112(0x70, float:1.57E-43)
                    r14 = r18 | r14
                    int r14 = ~r14
                    int r14 = r14 * 433
                    int r14 = -r14
                    int r14 = -r14
                    r18 = r12 & r14
                    r12 = r12 | r14
                    int r18 = r18 + r12
                    r12 = -113(0xffffffffffffff8f, float:NaN)
                    r14 = r12 ^ r8
                    r12 = r12 & r8
                    r12 = r12 | r14
                    int r12 = ~r12
                    r14 = r13 ^ r12
                    r12 = r12 & r13
                    r12 = r12 | r14
                    int r12 = r12 * -433
                    int r12 = -r12
                    int r12 = -r12
                    r14 = r18 ^ r12
                    r12 = r18 & r12
                    int r12 = r12 << r10
                    int r14 = r14 + r12
                    r8 = r8 | r13
                    int r8 = ~r8
                    r7 = r7 | 112(0x70, float:1.57E-43)
                    int r7 = ~r7
                    r12 = r8 ^ r7
                    r7 = r7 & r8
                    r7 = r7 | r12
                    int r7 = r7 * 433
                    int r7 = ~r7
                    int r14 = r14 - r7
                    int r23 = r14 + -1
                    java.lang.Object[] r7 = new java.lang.Object[r10]
                    r21 = 1
                    java.lang.String r24 = "\u0003\u000b￦\u000b\f\u0006\u0011￾\u0000\u0006\t\r\r￞ￋ\n\rￋ\u0011\u000b\u0002\u0011\u000b\f\u0000ￋ\u0001\u0006\f\u000f\u0001\u000b￾\f"
                    r25 = r7
                    d(r20, r21, r22, r23, r24, r25)
                    r7 = r7[r9]
                    java.lang.String r7 = (java.lang.String) r7
                    java.lang.Class r7 = java.lang.Class.forName(r7)
                    r8 = 48
                    char r12 = android.text.AndroidCharacter.getMirror(r8)
                    int r13 = com.facetec.sdk.fz.a()
                    int r14 = r12 * 450
                    r5 = r14 ^ 19264(0x4b40, float:2.6995E-41)
                    r14 = r14 & 19264(0x4b40, float:2.6995E-41)
                    int r14 = r14 << r10
                    int r5 = r5 + r14
                    int r14 = ~r12
                    r20 = r14 ^ -43
                    r14 = r14 & -43
                    r14 = r20 | r14
                    int r14 = ~r14
                    r20 = 42
                    r21 = r20 ^ r12
                    r20 = r20 & r12
                    r20 = r21 | r20
                    r21 = r20 ^ r13
                    r20 = r20 & r13
                    r8 = r21 | r20
                    int r8 = ~r8
                    r20 = r14 ^ r8
                    r8 = r8 & r14
                    r8 = r20 | r8
                    int r8 = r8 * 449
                    int r8 = -r8
                    int r8 = -r8
                    r20 = r5 | r8
                    int r20 = r20 << 1
                    r5 = r5 ^ r8
                    int r20 = r20 - r5
                    int r14 = r14 * -1347
                    int r5 = -r14
                    int r5 = -r5
                    int r5 = ~r5
                    int r20 = r20 - r5
                    int r20 = r20 + -1
                    int r5 = ~r12
                    r8 = r5 ^ -43
                    r5 = r5 & -43
                    r5 = r5 | r8
                    int r5 = ~r5
                    int r8 = ~r13
                    r13 = 42
                    r14 = r13 ^ r8
                    r8 = r8 & r13
                    r8 = r8 | r14
                    r13 = r8 ^ r12
                    r8 = r8 & r12
                    r8 = r8 | r13
                    int r8 = ~r8
                    r12 = r5 ^ r8
                    r5 = r5 & r8
                    r5 = r5 | r12
                    int r5 = r5 * 449
                    r8 = r20 | r5
                    int r8 = r8 << r10
                    r5 = r20 ^ r5
                    int r20 = r8 - r5
                    int r5 = android.view.ViewConfiguration.getScrollDefaultDelay()
                    int r5 = r5 >> 16
                    int r5 = -r5
                    int r5 = -r5
                    r8 = r5 ^ 5
                    r5 = r5 & 5
                    int r5 = r5 << r10
                    int r22 = r8 + r5
                    float r5 = android.media.AudioTrack.getMinVolume()
                    r21 = 1
                    r8 = 40002(0x9c42, float:5.6055E-41)
                    java.lang.String r24 = "\n￾￸\u0003�"
                    int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                    int r12 = com.facetec.sdk.ej.n()
                    int r13 = r5 * -337
                    r14 = r13 & r8
                    r8 = r8 | r13
                    int r14 = r14 + r8
                    int r8 = ~r5
                    int r13 = ~r12
                    r23 = r8 ^ r13
                    r8 = r8 & r13
                    r8 = r23 | r8
                    int r8 = ~r8
                    r23 = -119(0xffffffffffffff89, float:NaN)
                    r3 = r23 | r5
                    int r3 = ~r3
                    r3 = r3 | r8
                    r8 = r5 ^ r12
                    r23 = r5 & r12
                    r8 = r8 | r23
                    int r8 = ~r8
                    r23 = r3 ^ r8
                    r3 = r3 & r8
                    r3 = r23 | r3
                    int r3 = r3 * -338
                    int r3 = r3 + r14
                    int r8 = ~r5
                    r14 = r8 | 118(0x76, float:1.65E-43)
                    int r14 = ~r14
                    int r14 = r14 * 338
                    r23 = r3 | r14
                    int r23 = r23 << 1
                    r3 = r3 ^ r14
                    int r23 = r23 - r3
                    r3 = r8 ^ r13
                    r8 = r8 & r13
                    r3 = r3 | r8
                    int r3 = ~r3
                    r8 = r5 ^ 118(0x76, float:1.65E-43)
                    r5 = r5 & 118(0x76, float:1.65E-43)
                    r5 = r5 | r8
                    r8 = r5 ^ r12
                    r5 = r5 & r12
                    r5 = r5 | r8
                    int r5 = ~r5
                    r3 = r3 | r5
                    int r3 = r3 * 338
                    int r3 = -r3
                    int r3 = -r3
                    r5 = r23 ^ r3
                    r3 = r23 & r3
                    int r3 = r3 << r10
                    int r23 = r5 + r3
                    java.lang.Object[] r3 = new java.lang.Object[r10]
                    r25 = r3
                    d(r20, r21, r22, r23, r24, r25)
                    r3 = r3[r9]
                    java.lang.String r3 = (java.lang.String) r3
                    java.lang.reflect.Field r3 = r7.getField(r3)
                    int r0 = r3.getInt(r0)
                    r3 = 2
                    r0 = r0 & r3
                    if (r0 == 0) goto L_0x0408
                    com.facetec.sdk.pu.e()
                    r0 = r1 & 1
                    int r0 = ~r0
                    r3 = r1 | 1
                    r0 = r0 & r3
                    r3 = 4
                    java.lang.Object[] r5 = new java.lang.Object[r3]
                    int[] r3 = new int[r10]
                    r5[r9] = r3
                    int[] r7 = new int[r10]
                    r8 = 2
                    r5[r8] = r7
                    int[] r8 = new int[r10]
                    r12 = 3
                    r5[r12] = r8
                    int[] r8 = (int[]) r8
                    r8[r9] = r1
                    int[] r7 = (int[]) r7
                    r7[r9] = r0
                    r5[r10] = r15
                    r0 = 670992787(0x27fe8993, float:7.064832E-15)
                    r0 = r0 | r1
                    int r0 = ~r0
                    r7 = 682095938(0x28a7f542, float:1.8647088E-14)
                    r0 = r0 | r7
                    int r0 = r0 * 672
                    r8 = -620231115(0xffffffffdb080635, float:-3.8287422E16)
                    int r0 = r0 + r8
                    r8 = -670992788(0xffffffffd801766c, float:-5.6938247E14)
                    r8 = r8 | r4
                    int r8 = ~r8
                    r7 = r7 | r1
                    int r7 = ~r7
                    r7 = r7 | r8
                    int r7 = r7 * -672
                    int r7 = r7 + r0
                    r0 = -682095939(0xffffffffd7580abd, float:-2.37540632E14)
                    r0 = r0 | r4
                    int r0 = ~r0
                    r8 = 134313024(0x8017440, float:3.8956177E-34)
                    r0 = r0 | r8
                    int r0 = r0 * 672
                    int r0 = r0 + r7
                    int r7 = r0 * 603
                    r8 = 4832(0x12e0, float:6.771E-42)
                    r12 = r8 | r7
                    int r12 = r12 << r10
                    r7 = r7 ^ r8
                    int r12 = r12 - r7
                    r7 = -17
                    r8 = r7 | r4
                    int r8 = ~r8
                    r8 = r8 | r0
                    int r8 = r8 * -602
                    int r8 = -r8
                    int r8 = -r8
                    r13 = r12 & r8
                    r8 = r8 | r12
                    int r13 = r13 + r8
                    int r8 = ~r0
                    r12 = r7 ^ r8
                    r7 = r7 & r8
                    r7 = r7 | r12
                    int r7 = ~r7
                    r8 = -17
                    r12 = r8 ^ r1
                    r8 = r8 & r1
                    r8 = r8 | r12
                    int r8 = ~r8
                    r12 = r7 ^ r8
                    r7 = r7 & r8
                    r7 = r7 | r12
                    r8 = r4 ^ 16
                    r12 = r4 & 16
                    r8 = r8 | r12
                    r8 = r8 | r0
                    int r8 = ~r8
                    r12 = r7 ^ r8
                    r7 = r7 & r8
                    r7 = r7 | r12
                    int r7 = r7 * -301
                    r8 = r13 & r7
                    r7 = r7 | r13
                    int r8 = r8 + r7
                    r7 = r4 ^ r0
                    r0 = r0 & r4
                    r0 = r0 | r7
                    int r0 = ~r0
                    int r0 = r0 * 301
                    r7 = r8 & r0
                    r0 = r0 | r8
                    int r7 = r7 + r0
                    int r7 = r7 + r2
                    int r0 = r7 << 13
                    int r8 = ~r0
                    r8 = r8 & r7
                    int r7 = ~r7
                    r0 = r0 & r7
                    r0 = r0 | r8
                    int r7 = r0 >>> 17
                    int r8 = ~r7
                    r8 = r8 & r0
                    int r0 = ~r0
                    r0 = r0 & r7
                    r0 = r0 | r8
                    int r7 = r0 << 5
                    r8 = r0 & r7
                    int r8 = ~r8
                    r0 = r0 | r7
                    r0 = r0 & r8
                    int[] r3 = (int[]) r3
                    r3[r9] = r0
                L_0x0405:
                    r3 = 2
                    goto L_0x04b6
                L_0x0408:
                    int r0 = f11571c
                    r3 = r0 ^ 67
                    r0 = r0 & 67
                    int r0 = r0 << r10
                    int r3 = r3 + r0
                    int r3 = r3 % 128
                    f11569a = r3
                    r3 = 4
                    java.lang.Object[] r5 = new java.lang.Object[r3]
                    int[] r0 = new int[r10]
                    r5[r9] = r0
                    int[] r3 = new int[r10]
                    r7 = 2
                    r5[r7] = r3
                    int[] r7 = new int[r10]
                    r8 = 3
                    r5[r8] = r7
                    int[] r7 = (int[]) r7
                    r7[r9] = r1
                    int[] r3 = (int[]) r3
                    r3[r9] = r1
                    r5[r10] = r15
                    r3 = -388064993(0xffffffffe8de991f, float:-8.4095196E24)
                    r3 = r3 | r4
                    int r3 = ~r3
                    r7 = 285279968(0x110106e0, float:1.0178424E-28)
                    r3 = r3 | r7
                    r7 = -965023734(0xffffffffc67ae80a, float:-16058.01)
                    r8 = r7 | r4
                    int r8 = ~r8
                    r3 = r3 | r8
                    r8 = 1067808757(0x3fa577f5, float:1.2927233)
                    r8 = r8 | r1
                    int r8 = ~r8
                    r3 = r3 | r8
                    int r3 = r3 * -84
                    r8 = -951575367(0xffffffffc7481cb9, float:-51228.723)
                    int r3 = r3 + r8
                    r7 = r7 | r1
                    int r7 = ~r7
                    r8 = 388064992(0x172166e0, float:5.215175E-25)
                    r7 = r7 | r8
                    r8 = 965023733(0x398517f5, float:2.5385586E-4)
                    r8 = r8 | r4
                    int r8 = ~r8
                    r7 = r7 | r8
                    int r7 = r7 * -84
                    int r7 = r7 + r3
                    r3 = -1067808758(0xffffffffc05a880a, float:-3.4145532)
                    r3 = r3 | r8
                    int r3 = r3 * 84
                    int r3 = r3 + r7
                    int r7 = r3 * -391
                    int r8 = r2 * -195
                    int r8 = -r8
                    int r8 = -r8
                    r12 = r7 & r8
                    r7 = r7 | r8
                    int r12 = r12 + r7
                    int r7 = ~r2
                    r8 = r7 ^ r3
                    r7 = r7 & r3
                    r7 = r7 | r8
                    int r7 = ~r7
                    r8 = r2 ^ r1
                    r13 = r2 & r1
                    r8 = r8 | r13
                    int r8 = ~r8
                    r13 = r7 ^ r8
                    r7 = r7 & r8
                    r7 = r7 | r13
                    int r7 = r7 * -196
                    int r7 = -r7
                    int r7 = -r7
                    r13 = r12 & r7
                    r7 = r7 | r12
                    int r13 = r13 + r7
                    r7 = r3 | r2
                    int r7 = r7 * 392
                    int r7 = -r7
                    int r7 = -r7
                    r12 = r13 | r7
                    int r12 = r12 << r10
                    r7 = r7 ^ r13
                    int r12 = r12 - r7
                    int r3 = ~r3
                    int r7 = ~r2
                    r13 = r3 ^ r7
                    r3 = r3 & r7
                    r3 = r3 | r13
                    int r3 = ~r3
                    r3 = r3 | r8
                    int r3 = r3 * 196
                    int r3 = ~r3
                    int r12 = r12 - r3
                    int r12 = r12 - r10
                    int r3 = r12 << 13
                    int r7 = ~r3
                    r7 = r7 & r12
                    int r8 = ~r12
                    r3 = r3 & r8
                    r3 = r3 | r7
                    int r7 = r3 >>> 17
                    r8 = r3 & r7
                    int r8 = ~r8
                    r3 = r3 | r7
                    r3 = r3 & r8
                    int r7 = r3 << 5
                    r8 = r3 & r7
                    int r8 = ~r8
                    r3 = r3 | r7
                    r3 = r3 & r8
                    int[] r0 = (int[]) r0
                    r0[r9] = r3
                    goto L_0x0405
                L_0x04b6:
                    r0 = r5[r3]
                    int[] r0 = (int[]) r0
                    r0 = r0[r9]
                    if (r0 == r1) goto L_0x04bf
                    return r5
                L_0x04bf:
                    r0 = 1918958650(0x7260fc3a, float:4.4562922E30)
                    java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x0507 }
                    if (r0 != 0) goto L_0x050a
                    int r0 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x0507 }
                    int r0 = r0 >> 8
                    int r28 = r0 + 24
                    long r7 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x0507 }
                    r12 = -1
                    int r0 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
                    int r0 = 1 - r0
                    char r0 = (char) r0     // Catch:{ all -> 0x0507 }
                    int r3 = android.graphics.drawable.Drawable.resolveOpacity(r9, r9)     // Catch:{ all -> 0x0507 }
                    int r3 = 1418 - r3
                    byte r5 = (byte) r9     // Catch:{ all -> 0x0507 }
                    r7 = 3
                    int r8 = r5 + 3
                    byte r7 = (byte) r8     // Catch:{ all -> 0x0507 }
                    r8 = 4
                    int r12 = r7 + -4
                    byte r8 = (byte) r12     // Catch:{ all -> 0x0507 }
                    java.lang.Object[] r12 = new java.lang.Object[r10]     // Catch:{ all -> 0x0507 }
                    g(r5, r7, r8, r12)     // Catch:{ all -> 0x0507 }
                    r5 = r12[r9]     // Catch:{ all -> 0x0507 }
                    r33 = r5
                    java.lang.String r33 = (java.lang.String) r33     // Catch:{ all -> 0x0507 }
                    java.lang.Class[] r5 = new java.lang.Class[r9]     // Catch:{ all -> 0x0507 }
                    r31 = -1560561644(0xffffffffa2fbb814, float:-6.8228587E-18)
                    r32 = 0
                    r29 = r0
                    r30 = r3
                    r34 = r5
                    java.lang.Object r0 = com.facetec.sdk.jf.c(r28, r29, r30, r31, r32, r33, r34)     // Catch:{ all -> 0x0507 }
                    goto L_0x050a
                L_0x0507:
                    r0 = move-exception
                    goto L_0x0ae9
                L_0x050a:
                    java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x0507 }
                    java.lang.Object r0 = r0.invoke(r15, r15)     // Catch:{ all -> 0x0507 }
                    java.util.Set r0 = (java.util.Set) r0     // Catch:{ all -> 0x0507 }
                    r3 = 1580732257(0x5e380f61, float:3.31573152E18)
                    java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)
                    if (r3 != 0) goto L_0x0553
                    r3 = 48
                    int r5 = android.text.TextUtils.indexOf(r6, r3)
                    int r28 = r5 + 25
                    r3 = 0
                    float r5 = android.util.TypedValue.complexToFraction(r9, r3, r3)
                    r31 = -1901900977(0xffffffff8ea34b4f, float:-4.0255122E-30)
                    r32 = 0
                    int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                    char r3 = (char) r5
                    int r5 = android.view.ViewConfiguration.getDoubleTapTimeout()
                    int r5 = r5 >> 16
                    int r5 = r5 + 1418
                    byte r7 = (byte) r9
                    int r8 = r7 + 1
                    byte r8 = (byte) r8
                    int r12 = -r8
                    byte r12 = (byte) r12
                    java.lang.Object[] r13 = new java.lang.Object[r10]
                    g(r7, r8, r12, r13)
                    r7 = r13[r9]
                    r33 = r7
                    java.lang.String r33 = (java.lang.String) r33
                    r34 = 0
                    r29 = r3
                    r30 = r5
                    java.lang.Object r3 = com.facetec.sdk.jf.c(r28, r29, r30, r31, r32, r33, r34)
                L_0x0553:
                    java.lang.reflect.Field r3 = (java.lang.reflect.Field) r3
                    java.lang.Object r3 = r3.get(r15)
                    boolean r3 = r0.contains(r3)
                    if (r3 != 0) goto L_0x0600
                    int r3 = f11569a
                    int r3 = r3 + 71
                    int r5 = r3 % 128
                    f11571c = r5
                    r5 = 2
                    int r3 = r3 % r5
                    if (r3 != 0) goto L_0x05b6
                    r1 = 1577961694(0x5e0dc8de, float:2.55416496E18)
                    java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)
                    if (r1 != 0) goto L_0x05ac
                    r2 = 0
                    float r1 = android.graphics.PointF.length(r2, r2)
                    r19 = -1902736144(0xffffffff8e968cf0, float:-3.7113573E-30)
                    r20 = 0
                    int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
                    int r16 = r1 + 24
                    int r1 = android.view.ViewConfiguration.getKeyRepeatDelay()
                    int r1 = r1 >> 16
                    char r1 = (char) r1
                    int r2 = android.text.TextUtils.indexOf(r6, r6, r9)
                    int r2 = r2 + 1418
                    byte r3 = (byte) r9
                    byte[] r4 = $$a
                    int r4 = r4.length
                    byte r4 = (byte) r4
                    int r5 = r4 + -5
                    byte r5 = (byte) r5
                    java.lang.Object[] r6 = new java.lang.Object[r10]
                    g(r3, r4, r5, r6)
                    r3 = r6[r9]
                    r21 = r3
                    java.lang.String r21 = (java.lang.String) r21
                    r22 = 0
                    r17 = r1
                    r18 = r2
                    java.lang.Object r1 = com.facetec.sdk.jf.c(r16, r17, r18, r19, r20, r21, r22)
                L_0x05ac:
                    java.lang.reflect.Field r1 = (java.lang.reflect.Field) r1
                    java.lang.Object r1 = r1.get(r15)
                    r0.contains(r1)
                    throw r15
                L_0x05b6:
                    r3 = 1577961694(0x5e0dc8de, float:2.55416496E18)
                    java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)
                    if (r3 != 0) goto L_0x05f4
                    int r3 = android.view.ViewConfiguration.getJumpTapTimeout()
                    int r3 = r3 >> 16
                    int r28 = r3 + 24
                    int r3 = android.view.Gravity.getAbsoluteGravity(r9, r9)
                    char r3 = (char) r3
                    int r5 = android.widget.ExpandableListView.getPackedPositionGroup(r26)
                    int r5 = r5 + 1418
                    byte r7 = (byte) r9
                    byte[] r8 = $$a
                    int r8 = r8.length
                    byte r8 = (byte) r8
                    int r12 = r8 + -5
                    byte r12 = (byte) r12
                    java.lang.Object[] r13 = new java.lang.Object[r10]
                    g(r7, r8, r12, r13)
                    r7 = r13[r9]
                    r33 = r7
                    java.lang.String r33 = (java.lang.String) r33
                    r34 = 0
                    r31 = -1902736144(0xffffffff8e968cf0, float:-3.7113573E-30)
                    r32 = 0
                    r29 = r3
                    r30 = r5
                    java.lang.Object r3 = com.facetec.sdk.jf.c(r28, r29, r30, r31, r32, r33, r34)
                L_0x05f4:
                    java.lang.reflect.Field r3 = (java.lang.reflect.Field) r3
                    java.lang.Object r3 = r3.get(r15)
                    boolean r0 = r0.contains(r3)
                    if (r0 == 0) goto L_0x06d4
                L_0x0600:
                    int r0 = android.os.Build.VERSION.SDK_INT
                    r3 = 30
                    if (r0 != r3) goto L_0x06d4
                    r3 = 4
                    java.lang.Object[] r0 = new java.lang.Object[r3]
                    int[] r3 = new int[r10]
                    r0[r9] = r3
                    int[] r3 = new int[r10]
                    r4 = 2
                    r0[r4] = r3
                    int[] r4 = new int[r10]
                    r5 = 3
                    r0[r5] = r4
                    int[] r4 = (int[]) r4
                    r4[r9] = r1
                    int[] r3 = (int[]) r3
                    r3[r9] = r1
                    r0[r10] = r15
                    long r3 = android.os.SystemClock.elapsedRealtime()
                    int r4 = (int) r3
                    int r3 = ~r4
                    r5 = 1073643117(0x3ffe7e6d, float:1.9882332)
                    r5 = r5 | r3
                    int r5 = ~r5
                    r6 = 279445608(0x10a80068, float:6.626494E-29)
                    r5 = r5 | r6
                    int r5 = r5 * 220
                    r6 = 1633983265(0x61649b21, float:2.6356474E20)
                    int r5 = r5 + r6
                    r6 = 871131752(0x33ec6a68, float:1.10089616E-7)
                    r3 = r3 | r6
                    int r3 = ~r3
                    r6 = 481956973(0x1cba146d, float:1.2313727E-21)
                    r3 = r3 | r6
                    int r3 = r3 * -440
                    int r3 = r3 + r5
                    r5 = 1073643117(0x3ffe7e6d, float:1.9882332)
                    r4 = r4 | r5
                    int r4 = r4 * 220
                    int r4 = r4 + r3
                    int r3 = r4 * 399
                    int r3 = -r3
                    int r3 = -r3
                    int r5 = r3 << 1
                    int r5 = r5 - r3
                    r3 = -1
                    r3 = r3 ^ r4
                    r3 = r3 | r4
                    int r3 = ~r3
                    int r6 = ~r4
                    int r7 = ~r6
                    r8 = r3 ^ r7
                    r7 = r7 & r3
                    r7 = r7 | r8
                    int r8 = ~r4
                    r12 = r8 ^ r1
                    r8 = r8 & r1
                    r8 = r8 | r12
                    int r8 = ~r8
                    r12 = r7 ^ r8
                    r7 = r7 & r8
                    r7 = r7 | r12
                    int r7 = r7 * 398
                    int r7 = r7 + r5
                    int r4 = r4 * -1194
                    r5 = r7 & r4
                    r4 = r4 | r7
                    int r5 = r5 + r4
                    r4 = r6 | r11
                    int r4 = ~r4
                    r7 = r4 ^ r3
                    r3 = r3 & r4
                    r3 = r3 | r7
                    int r4 = ~r6
                    r6 = r3 ^ r4
                    r3 = r3 & r4
                    r3 = r3 | r6
                    int r3 = r3 * 398
                    int r3 = -r3
                    int r3 = -r3
                    r4 = r5 | r3
                    int r4 = r4 << r10
                    r3 = r3 ^ r5
                    int r4 = r4 - r3
                    int r3 = r4 * 659
                    int r5 = r2 * -657
                    r6 = r3 & r5
                    r3 = r3 | r5
                    int r6 = r6 + r3
                    int r3 = ~r4
                    r3 = r3 | r2
                    int r3 = ~r3
                    int r5 = ~r2
                    r7 = r5 ^ r4
                    r8 = r5 & r4
                    r7 = r7 | r8
                    int r7 = ~r7
                    r8 = r3 ^ r7
                    r3 = r3 & r7
                    r3 = r3 | r8
                    r7 = r4 ^ r1
                    r1 = r1 & r4
                    r1 = r1 | r7
                    int r1 = ~r1
                    r7 = r3 ^ r1
                    r3 = r3 & r1
                    r3 = r3 | r7
                    int r3 = r3 * -658
                    r7 = r6 & r3
                    r3 = r3 | r6
                    int r7 = r7 + r3
                    r3 = r5 ^ r4
                    r5 = r5 & r4
                    r3 = r3 | r5
                    int r3 = ~r3
                    int r3 = r3 * 658
                    int r3 = r3 + r7
                    int r2 = ~r2
                    r5 = r2 ^ r4
                    r2 = r2 & r4
                    r2 = r2 | r5
                    int r2 = ~r2
                    r4 = r2 ^ r1
                    r1 = r1 & r2
                    r1 = r1 | r4
                    int r1 = r1 * 658
                    int r1 = r1 + r3
                    int r2 = r1 << 13
                    r3 = r1 & r2
                    int r3 = ~r3
                    r1 = r1 | r2
                    r1 = r1 & r3
                    int r2 = r1 >>> 17
                    int r3 = ~r2
                    r3 = r3 & r1
                    int r1 = ~r1
                    r1 = r1 & r2
                    r1 = r1 | r3
                    int r2 = r1 << 5
                    r1 = r1 ^ r2
                    r2 = r0[r9]
                    int[] r2 = (int[]) r2
                    r2[r9] = r1
                    return r0
                L_0x06d4:
                    r0 = r37 & 32
                    if (r0 != 0) goto L_0x0a4e
                    int r0 = f11569a
                    r3 = -109(0xffffffffffffff93, float:NaN)
                    int r0 = r0 - r3
                    int r0 = r0 % 128
                    f11571c = r0
                    int r0 = android.os.Build.VERSION.SDK_INT     // Catch:{ Exception -> 0x08eb }
                    r3 = 33
                    if (r0 <= r3) goto L_0x08ed
                    int r0 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ Exception -> 0x08eb }
                    byte r0 = (byte) r0     // Catch:{ Exception -> 0x08eb }
                    int r0 = -r0
                    int r3 = com.facetec.sdk.fx.AnonymousClass1.a()     // Catch:{ Exception -> 0x08eb }
                    int r5 = r0 * -183
                    r7 = r5 & 2775(0xad7, float:3.889E-42)
                    r5 = r5 | 2775(0xad7, float:3.889E-42)
                    int r7 = r7 + r5
                    int r5 = ~r0     // Catch:{ Exception -> 0x08eb }
                    r8 = 15
                    r12 = r5 ^ 15
                    r5 = r5 & r8
                    r5 = r5 | r12
                    int r5 = ~r5     // Catch:{ Exception -> 0x08eb }
                    int r12 = ~r3     // Catch:{ Exception -> 0x08eb }
                    r13 = r12 ^ 15
                    r12 = r12 & r8
                    r12 = r12 | r13
                    int r12 = ~r12     // Catch:{ Exception -> 0x08eb }
                    r13 = r5 ^ r12
                    r5 = r5 & r12
                    r5 = r5 | r13
                    int r5 = r5 * 184
                    r12 = r7 ^ r5
                    r5 = r5 & r7
                    int r5 = r5 << r10
                    int r12 = r12 + r5
                    r5 = -16
                    r7 = r5 ^ r0
                    r5 = r5 & r0
                    r5 = r5 | r7
                    int r5 = ~r5     // Catch:{ Exception -> 0x08eb }
                    r5 = r5 | r3
                    int r5 = r5 * -184
                    r7 = r12 ^ r5
                    r5 = r5 & r12
                    int r5 = r5 << r10
                    int r7 = r7 + r5
                    int r0 = ~r0     // Catch:{ Exception -> 0x08eb }
                    int r3 = ~r3     // Catch:{ Exception -> 0x08eb }
                    r0 = r0 | r3
                    int r0 = ~r0     // Catch:{ Exception -> 0x08eb }
                    int r0 = r0 * 184
                    int r20 = r0 + r7
                    int r0 = android.text.TextUtils.indexOf(r6, r6)     // Catch:{ Exception -> 0x08eb }
                    int r0 = -r0
                    int r3 = r0 * 530
                    r5 = r3 | 1058(0x422, float:1.483E-42)
                    int r5 = r5 << r10
                    r3 = r3 ^ 1058(0x422, float:1.483E-42)
                    int r5 = r5 - r3
                    r3 = r5 & 14840(0x39f8, float:2.0795E-41)
                    r5 = r5 | 14840(0x39f8, float:2.0795E-41)
                    int r3 = r3 + r5
                    r5 = r11 ^ r0
                    r7 = r11 & r0
                    r5 = r5 | r7
                    int r5 = ~r5     // Catch:{ Exception -> 0x08eb }
                    r7 = r0 ^ 28
                    r11 = r0 & 28
                    r7 = r7 | r11
                    int r7 = ~r7     // Catch:{ Exception -> 0x08eb }
                    r11 = r5 ^ r7
                    r5 = r5 & r7
                    r5 = r5 | r11
                    int r5 = r5 * 529
                    int r5 = r5 + r3
                    r3 = r0 ^ r1
                    r0 = r0 & r1
                    r0 = r0 | r3
                    int r0 = ~r0     // Catch:{ Exception -> 0x08eb }
                    r3 = -29
                    r7 = r3 ^ r0
                    r0 = r0 & r3
                    r0 = r0 | r7
                    int r0 = r0 * 529
                    int r22 = r0 + r5
                    long r11 = android.os.SystemClock.elapsedRealtimeNanos()     // Catch:{ Exception -> 0x08eb }
                    int r0 = (r11 > r26 ? 1 : (r11 == r26 ? 0 : -1))
                    int r0 = -r0
                    int r3 = com.facetec.sdk.gd.AnonymousClass13.b()     // Catch:{ Exception -> 0x08eb }
                    int r5 = r0 * 615
                    r7 = -66204(0xfffffffffffefd64, float:NaN)
                    r11 = r5 & r7
                    r5 = r5 | r7
                    int r11 = r11 + r5
                    int r5 = ~r0     // Catch:{ Exception -> 0x08eb }
                    r7 = r5 ^ 108(0x6c, float:1.51E-43)
                    r12 = r5 & 108(0x6c, float:1.51E-43)
                    r7 = r7 | r12
                    int r7 = ~r7     // Catch:{ Exception -> 0x08eb }
                    r7 = r7 | r3
                    r12 = -109(0xffffffffffffff93, float:NaN)
                    r13 = r12 ^ r0
                    r14 = r12 & r0
                    r12 = r13 | r14
                    int r12 = ~r12     // Catch:{ Exception -> 0x08eb }
                    r13 = r7 ^ r12
                    r7 = r7 & r12
                    r7 = r7 | r13
                    int r7 = r7 * 614
                    int r7 = r7 + r11
                    int r11 = ~r3     // Catch:{ Exception -> 0x08eb }
                    r12 = r5 ^ r11
                    r11 = r11 & r5
                    r11 = r11 | r12
                    int r11 = ~r11     // Catch:{ Exception -> 0x08eb }
                    int r12 = ~r0     // Catch:{ Exception -> 0x08eb }
                    r13 = r12 ^ 108(0x6c, float:1.51E-43)
                    r12 = r12 & 108(0x6c, float:1.51E-43)
                    r12 = r12 | r13
                    int r12 = ~r12     // Catch:{ Exception -> 0x08eb }
                    r11 = r11 | r12
                    int r3 = ~r3     // Catch:{ Exception -> 0x08eb }
                    r12 = r3 ^ 108(0x6c, float:1.51E-43)
                    r13 = r3 & 108(0x6c, float:1.51E-43)
                    r12 = r12 | r13
                    int r12 = ~r12     // Catch:{ Exception -> 0x08eb }
                    r13 = r11 ^ r12
                    r11 = r11 & r12
                    r11 = r11 | r13
                    int r11 = r11 * -1228
                    r12 = r7 & r11
                    r7 = r7 | r11
                    int r12 = r12 + r7
                    r7 = -109(0xffffffffffffff93, float:NaN)
                    r11 = r5 ^ -109(0xffffffffffffff93, float:NaN)
                    r5 = r5 & r7
                    r5 = r5 | r11
                    r7 = r5 ^ r3
                    r5 = r5 & r3
                    r5 = r5 | r7
                    int r5 = ~r5     // Catch:{ Exception -> 0x08eb }
                    r7 = r3 ^ r0
                    r0 = r0 & r3
                    r0 = r0 | r7
                    r0 = r0 | 108(0x6c, float:1.51E-43)
                    int r0 = ~r0     // Catch:{ Exception -> 0x08eb }
                    r3 = r5 ^ r0
                    r0 = r0 & r5
                    r0 = r0 | r3
                    int r0 = r0 * 614
                    int r0 = -r0
                    int r0 = -r0
                    r3 = r12 & r0
                    r0 = r0 | r12
                    int r23 = r3 + r0
                    java.lang.String r24 = "\r\u0006ￏ\u0006\u0007\u0004\u0017\t\t\u0003\u0004\u000e\u0007￐\u0014\u0005￑\u0007\u0016\u0005￑\u000b\u0010\u000b\u0016￑\u000e\u000e"
                    java.lang.Object[] r0 = new java.lang.Object[r10]     // Catch:{ Exception -> 0x08eb }
                    r21 = 0
                    r25 = r0
                    d(r20, r21, r22, r23, r24, r25)     // Catch:{ Exception -> 0x08eb }
                    r0 = r0[r9]     // Catch:{ Exception -> 0x08eb }
                    java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x08eb }
                    java.lang.Object[] r3 = new java.lang.Object[r10]     // Catch:{ all -> 0x081f }
                    r3[r9] = r0     // Catch:{ all -> 0x081f }
                    r0 = 1072162292(0x3fe7e5f4, float:1.8117051)
                    java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x081f }
                    if (r0 != 0) goto L_0x0823
                    long r11 = android.widget.ExpandableListView.getPackedPositionForChild(r9, r9)     // Catch:{ all -> 0x081f }
                    int r0 = (r11 > r26 ? 1 : (r11 == r26 ? 0 : -1))
                    int r18 = 22 - r0
                    int r0 = android.text.TextUtils.indexOf(r6, r6, r9, r9)     // Catch:{ all -> 0x081f }
                    int r0 = 24219 - r0
                    char r0 = (char) r0     // Catch:{ all -> 0x081f }
                    int r5 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x081f }
                    int r5 = r5 >> 16
                    int r5 = 2019 - r5
                    byte r6 = (byte) r9     // Catch:{ all -> 0x081f }
                    byte r7 = (byte) r6     // Catch:{ all -> 0x081f }
                    int r11 = r7 + -1
                    byte r11 = (byte) r11     // Catch:{ all -> 0x081f }
                    java.lang.Object[] r12 = new java.lang.Object[r10]     // Catch:{ all -> 0x081f }
                    g(r6, r7, r11, r12)     // Catch:{ all -> 0x081f }
                    r6 = r12[r9]     // Catch:{ all -> 0x081f }
                    r23 = r6
                    java.lang.String r23 = (java.lang.String) r23     // Catch:{ all -> 0x081f }
                    java.lang.Class[] r6 = new java.lang.Class[r10]     // Catch:{ all -> 0x081f }
                    java.lang.Class<java.lang.String> r7 = java.lang.String.class
                    r6[r9] = r7     // Catch:{ all -> 0x081f }
                    r21 = -277044774(0xffffffffef7ca1da, float:-7.818589E28)
                    r22 = 0
                    r19 = r0
                    r20 = r5
                    r24 = r6
                    java.lang.Object r0 = com.facetec.sdk.jf.c(r18, r19, r20, r21, r22, r23, r24)     // Catch:{ all -> 0x081f }
                    goto L_0x0823
                L_0x081f:
                    r0 = move-exception
                    r7 = r4
                    goto L_0x08e3
                L_0x0823:
                    java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x081f }
                    java.lang.Object r0 = r0.invoke(r15, r3)     // Catch:{ all -> 0x081f }
                    java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x081f }
                    long r5 = r0.longValue()     // Catch:{ all -> 0x081f }
                    r0 = 575621937(0x224f4b31, float:2.8093537E-18)
                    long r11 = (long) r0
                    r0 = -495(0xfffffffffffffe11, float:NaN)
                    long r13 = (long) r0
                    long r18 = r13 * r11
                    long r13 = r13 * r5
                    long r13 = r13 + r18
                    r0 = 992(0x3e0, float:1.39E-42)
                    long r8 = (long) r0
                    r0 = -1
                    r7 = r4
                    long r3 = (long) r0
                    long r18 = r11 ^ r3
                    long r20 = r5 ^ r3
                    long r20 = r18 | r20
                    long r20 = r20 ^ r3
                    r23 = r11
                    long r10 = (long) r1
                    long r18 = r18 | r10
                    long r18 = r18 ^ r3
                    long r18 = r20 | r18
                    long r8 = r8 * r18
                    long r8 = r8 + r13
                    r0 = -496(0xfffffffffffffe10, float:NaN)
                    long r12 = (long) r0
                    long r20 = r10 ^ r3
                    long r20 = r20 | r23
                    long r20 = r20 | r5
                    long r3 = r20 ^ r3
                    long r3 = r18 | r3
                    long r12 = r12 * r3
                    long r12 = r12 + r8
                    r0 = 496(0x1f0, float:6.95E-43)
                    long r3 = (long) r0
                    long r5 = r5 | r10
                    long r3 = r3 * r5
                    long r3 = r3 + r12
                    r0 = -1319674577(0xffffffffb1575d2f, float:-3.1339586E-9)
                    long r5 = (long) r0
                    long r3 = r3 + r5
                    r0 = 32
                    long r5 = r3 >> r0
                    int r0 = (int) r5
                    r5 = 34813224(0x2133528, float:1.081511E-37)
                    r6 = r5 | r1
                    int r6 = ~r6
                    int r6 = r6 * 216
                    r8 = -1906589254(0xffffffff8e5bc1ba, float:-2.708711E-30)
                    int r6 = r6 + r8
                    r8 = -1367605379(0xffffffffae7bff7d, float:-5.729771E-11)
                    r8 = r8 | r7
                    int r8 = r8 * -216
                    int r8 = r8 + r6
                    r5 = r5 | r7
                    int r5 = ~r5
                    r6 = 1402413186(0x53972082, float:1.2981709E12)
                    r5 = r5 | r6
                    int r5 = r5 * 216
                    int r5 = r5 + r8
                    r0 = r0 & r5
                    int r4 = (int) r3
                    int r3 = android.os.Process.myPid()     // Catch:{ Exception -> 0x08e1 }
                    int r5 = ~r3     // Catch:{ Exception -> 0x08e1 }
                    r6 = -540135339(0xffffffffdfce3055, float:-2.9714937E19)
                    r8 = r6 | r5
                    int r8 = ~r8     // Catch:{ Exception -> 0x08e1 }
                    r9 = 2214570(0x21caaa, float:3.103274E-39)
                    r8 = r8 | r9
                    r9 = 1977361748(0x75dc2554, float:5.5813594E32)
                    r10 = r9 | r5
                    int r10 = ~r10     // Catch:{ Exception -> 0x08e1 }
                    r8 = r8 | r10
                    int r8 = r8 * -1136
                    r10 = -1738041619(0xffffffff986796ed, float:-2.9932248E-24)
                    int r8 = r8 + r10
                    r6 = r6 | r3
                    int r6 = ~r6     // Catch:{ Exception -> 0x08e1 }
                    r9 = r9 | r3
                    int r9 = ~r9     // Catch:{ Exception -> 0x08e1 }
                    r6 = r6 | r9
                    r9 = 540135338(0x2031cfaa, float:1.5061193E-19)
                    r9 = r9 | r5
                    r10 = -1439440981(0xffffffffaa33dfab, float:-1.5975994E-13)
                    r10 = r10 | r5
                    int r10 = ~r10     // Catch:{ Exception -> 0x08e1 }
                    r6 = r6 | r10
                    int r6 = r6 * -568
                    int r6 = r6 + r8
                    int r8 = ~r9     // Catch:{ Exception -> 0x08e1 }
                    r9 = -1977361749(0xffffffff8a23daab, float:-7.8892914E-33)
                    r5 = r5 | r9
                    int r5 = ~r5     // Catch:{ Exception -> 0x08e1 }
                    r5 = r5 | r8
                    r8 = -2214571(0xffffffffffde3555, float:NaN)
                    r3 = r3 | r8
                    int r3 = ~r3     // Catch:{ Exception -> 0x08e1 }
                    r3 = r3 | r5
                    int r3 = r3 * 568
                    int r3 = r3 + r6
                    r3 = r3 & r4
                    r4 = r0 ^ r3
                    r0 = r0 & r3
                    r0 = r0 | r4
                    r3 = 1
                    if (r0 != r3) goto L_0x08de
                    r0 = 1
                    goto L_0x09be
                L_0x08de:
                    r0 = 0
                    goto L_0x09be
                L_0x08e1:
                    goto L_0x08de
                L_0x08e3:
                    java.lang.Throwable r3 = r0.getCause()     // Catch:{ Exception -> 0x08e1 }
                    if (r3 == 0) goto L_0x08ea
                    throw r3     // Catch:{ Exception -> 0x08e1 }
                L_0x08ea:
                    throw r0     // Catch:{ Exception -> 0x08e1 }
                L_0x08eb:
                    r7 = r4
                    goto L_0x08e1
                L_0x08ed:
                    r7 = r4
                    int r0 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ Exception -> 0x08e1 }
                    int r0 = r0 >> 16
                    int r0 = -r0
                    r3 = 4
                    r4 = r0 & 4
                    r0 = r0 | r3
                    int r8 = r4 + r0
                    float r0 = android.media.AudioTrack.getMaxVolume()     // Catch:{ Exception -> 0x08e1 }
                    r3 = 0
                    int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
                    int r0 = -r0
                    r3 = r0 | 14
                    r4 = 1
                    int r3 = r3 << r4
                    r0 = r0 ^ 14
                    int r10 = r3 - r0
                    r0 = 48
                    int r3 = android.text.TextUtils.lastIndexOf(r6, r0)     // Catch:{ Exception -> 0x08e1 }
                    int r0 = -r3
                    int r0 = ~r0     // Catch:{ Exception -> 0x08e1 }
                    int r11 = 110 - r0
                    java.lang.String r12 = "￾￿\t\u0002\u000f\fￋ\u0001\u0002￿\u0012\u0004\u0004"
                    r3 = 1
                    java.lang.Object[] r0 = new java.lang.Object[r3]     // Catch:{ Exception -> 0x08e1 }
                    r9 = 0
                    r13 = r0
                    d(r8, r9, r10, r11, r12, r13)     // Catch:{ Exception -> 0x08e1 }
                    r3 = 0
                    r0 = r0[r3]     // Catch:{ Exception -> 0x08e1 }
                    java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x08e1 }
                    r4 = 1
                    java.lang.Object[] r5 = new java.lang.Object[r4]     // Catch:{ all -> 0x096f }
                    r5[r3] = r0     // Catch:{ all -> 0x096f }
                    r0 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                    java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x096f }
                    if (r0 != 0) goto L_0x0971
                    float r0 = android.util.TypedValue.complexToFloat(r3)     // Catch:{ all -> 0x096f }
                    r4 = 0
                    int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
                    int r8 = 24 - r0
                    int r0 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x096f }
                    int r0 = r0 >> 16
                    r4 = 52382(0xcc9e, float:7.3403E-41)
                    int r4 = r4 - r0
                    char r9 = (char) r4     // Catch:{ all -> 0x096f }
                    int r0 = android.graphics.Color.argb(r3, r3, r3, r3)     // Catch:{ all -> 0x096f }
                    int r10 = 1923 - r0
                    byte r0 = (byte) r3     // Catch:{ all -> 0x096f }
                    byte[] r4 = $$a     // Catch:{ all -> 0x096f }
                    int r4 = r4.length     // Catch:{ all -> 0x096f }
                    byte r4 = (byte) r4     // Catch:{ all -> 0x096f }
                    int r11 = r4 + -5
                    byte r11 = (byte) r11     // Catch:{ all -> 0x096f }
                    r12 = 1
                    java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ all -> 0x096f }
                    g(r0, r4, r11, r13)     // Catch:{ all -> 0x096f }
                    r3 = 0
                    r0 = r13[r3]     // Catch:{ all -> 0x096f }
                    r13 = r0
                    java.lang.String r13 = (java.lang.String) r13     // Catch:{ all -> 0x096f }
                    java.lang.Class[] r14 = new java.lang.Class[r12]     // Catch:{ all -> 0x096f }
                    java.lang.Class<java.lang.String> r0 = java.lang.String.class
                    r14[r3] = r0     // Catch:{ all -> 0x096f }
                    r11 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                    r12 = 0
                    java.lang.Object r0 = com.facetec.sdk.jf.c(r8, r9, r10, r11, r12, r13, r14)     // Catch:{ all -> 0x096f }
                    goto L_0x0971
                L_0x096f:
                    r0 = move-exception
                    goto L_0x09b6
                L_0x0971:
                    java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x096f }
                    java.lang.Object r0 = r0.invoke(r15, r5)     // Catch:{ all -> 0x096f }
                    r3 = 0
                    int r4 = android.graphics.Color.blue(r3)     // Catch:{ Exception -> 0x08e1 }
                    int r4 = -r4
                    r5 = 1
                    r8 = r4 & 1
                    r4 = r4 | r5
                    int r9 = r8 + r4
                    int r4 = android.view.View.MeasureSpec.getMode(r3)     // Catch:{ Exception -> 0x08e1 }
                    r8 = r4 | 1
                    int r8 = r8 << r5
                    r4 = r4 ^ r5
                    int r11 = r8 - r4
                    r4 = 48
                    int r4 = android.text.TextUtils.indexOf(r6, r4)     // Catch:{ Exception -> 0x08e1 }
                    int r4 = ~r4     // Catch:{ Exception -> 0x08e1 }
                    int r12 = 62 - r4
                    java.lang.String r13 = "\u0000"
                    java.lang.Object[] r4 = new java.lang.Object[r5]     // Catch:{ Exception -> 0x08e1 }
                    r10 = 1
                    r14 = r4
                    d(r9, r10, r11, r12, r13, r14)     // Catch:{ Exception -> 0x08e1 }
                    r3 = 0
                    r4 = r4[r3]     // Catch:{ Exception -> 0x08e1 }
                    java.lang.String r4 = (java.lang.String) r4     // Catch:{ Exception -> 0x08e1 }
                    boolean r0 = r0.equals(r4)     // Catch:{ Exception -> 0x08e1 }
                    int r4 = f11569a
                    r5 = r4 ^ 47
                    r4 = r4 & 47
                    r6 = 1
                    int r4 = r4 << r6
                    int r5 = r5 + r4
                    int r5 = r5 % 128
                    f11571c = r5
                    goto L_0x09be
                L_0x09b6:
                    java.lang.Throwable r4 = r0.getCause()     // Catch:{ Exception -> 0x08e1 }
                    if (r4 == 0) goto L_0x09bd
                    throw r4     // Catch:{ Exception -> 0x08e1 }
                L_0x09bd:
                    throw r0     // Catch:{ Exception -> 0x08e1 }
                L_0x09be:
                    if (r0 == 0) goto L_0x09c3
                    r0 = 15
                    goto L_0x09c5
                L_0x09c3:
                    r0 = 18
                L_0x09c5:
                    r4 = 18
                    if (r0 == r4) goto L_0x0a4b
                    int r0 = f11569a
                    r4 = r0 ^ 79
                    r0 = r0 & 79
                    r5 = 1
                    int r0 = r0 << r5
                    int r4 = r4 + r0
                    int r4 = r4 % 128
                    f11571c = r4
                    r0 = r1 & 10
                    int r0 = ~r0
                    r4 = r1 | 10
                    r0 = r0 & r4
                    r4 = 4
                    java.lang.Object[] r4 = new java.lang.Object[r4]
                    r5 = 1
                    int[] r6 = new int[r5]
                    r3 = 0
                    r4[r3] = r6
                    int[] r6 = new int[r5]
                    r7 = 2
                    r4[r7] = r6
                    int[] r7 = new int[r5]
                    r8 = 3
                    r4[r8] = r7
                    int[] r7 = (int[]) r7
                    r7[r3] = r1
                    int[] r6 = (int[]) r6
                    r6[r3] = r0
                    r4[r5] = r15
                    java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
                    long r0 = r0.maxMemory()
                    int r1 = (int) r0
                    int r0 = ~r1
                    r5 = 1030102282(0x3d661d0a, float:0.056180038)
                    r5 = r5 | r0
                    int r5 = ~r5
                    r6 = 33579201(0x20060c1, float:9.431722E-38)
                    r5 = r5 | r6
                    int r5 = r5 * -108
                    r6 = 2032590703(0x7926df6f, float:5.4153316E34)
                    int r5 = r5 + r6
                    r6 = -322986444(0xffffffffecbf9e34, float:-1.8532154E27)
                    r6 = r6 | r1
                    int r6 = ~r6
                    r7 = 740695040(0x2c261c00, float:2.3605562E-12)
                    r6 = r6 | r7
                    r8 = 322986443(0x134061cb, float:2.4282023E-27)
                    r0 = r0 | r8
                    int r0 = ~r0
                    r0 = r0 | r6
                    int r0 = r0 * 54
                    int r0 = r0 + r5
                    r1 = r1 | r7
                    int r1 = r1 * 54
                    int r1 = r1 + r0
                    r0 = r1 & 16
                    r1 = r1 | 16
                    int r0 = r0 + r1
                    int r0 = r0 + r2
                    int r1 = r0 << 13
                    int r2 = ~r1
                    r2 = r2 & r0
                    int r0 = ~r0
                    r0 = r0 & r1
                    r0 = r0 | r2
                    int r1 = r0 >>> 17
                    r2 = r0 & r1
                    int r2 = ~r2
                    r0 = r0 | r1
                    r0 = r0 & r2
                    int r1 = r0 << 5
                    int r2 = ~r1
                    r2 = r2 & r0
                    int r0 = ~r0
                    r0 = r0 & r1
                    r0 = r0 | r2
                    r3 = 0
                    r1 = r4[r3]
                    int[] r1 = (int[]) r1
                    r1[r3] = r0
                    return r4
                L_0x0a4b:
                    r3 = 0
                    r4 = 4
                    goto L_0x0a50
                L_0x0a4e:
                    r7 = r4
                    goto L_0x0a4b
                L_0x0a50:
                    java.lang.Object[] r0 = new java.lang.Object[r4]
                    r4 = 1
                    int[] r5 = new int[r4]
                    r0[r3] = r5
                    int[] r5 = new int[r4]
                    r6 = 2
                    r0[r6] = r5
                    int[] r6 = new int[r4]
                    r8 = 3
                    r0[r8] = r6
                    int[] r6 = (int[]) r6
                    r6[r3] = r1
                    int[] r5 = (int[]) r5
                    r5[r3] = r1
                    r0[r4] = r15
                    r4 = -641812489(0xffffffffd9beb7f7, float:-6.7103146E15)
                    r1 = r1 | r4
                    int r1 = ~r1
                    r4 = 134231745(0x80036c1, float:3.858296E-34)
                    r1 = r1 | r4
                    int r1 = r1 * 449
                    r5 = 661067723(0x276717cb, float:3.2070588E-15)
                    int r1 = r1 + r5
                    r5 = -641812489(0xffffffffd9beb7f7, float:-6.7103146E15)
                    r5 = r5 | r7
                    int r5 = ~r5
                    r4 = r4 | r5
                    int r4 = r4 * 449
                    int r4 = r4 + r1
                    int r1 = com.facetec.sdk.oe.e()
                    int r5 = r4 * -1975
                    int r6 = r2 * 989
                    int r6 = -r6
                    int r6 = -r6
                    int r6 = ~r6
                    int r5 = r5 - r6
                    r6 = 1
                    int r5 = r5 - r6
                    int r7 = ~r4
                    r7 = r7 | r2
                    int r7 = ~r7
                    r8 = r1 ^ r7
                    r7 = r7 & r1
                    r7 = r7 | r8
                    int r7 = r7 * 988
                    r8 = r5 ^ r7
                    r5 = r5 & r7
                    int r5 = r5 << r6
                    int r8 = r8 + r5
                    int r5 = ~r2
                    r6 = r5 ^ r4
                    r5 = r5 & r4
                    r5 = r5 | r6
                    int r5 = ~r5
                    int r6 = ~r1
                    r7 = r6 ^ r4
                    r6 = r6 & r4
                    r6 = r6 | r7
                    int r6 = ~r6
                    r5 = r5 | r6
                    int r5 = r5 * -1976
                    r6 = r8 | r5
                    r7 = 1
                    int r6 = r6 << r7
                    r5 = r5 ^ r8
                    int r6 = r6 - r5
                    int r4 = ~r4
                    r4 = r4 | r2
                    int r4 = ~r4
                    int r5 = ~r2
                    r7 = r5 ^ r1
                    r5 = r5 & r1
                    r5 = r5 | r7
                    int r5 = ~r5
                    r4 = r4 | r5
                    int r1 = ~r1
                    r5 = r1 ^ r2
                    r1 = r1 & r2
                    r1 = r1 | r5
                    int r1 = ~r1
                    r2 = r4 ^ r1
                    r1 = r1 & r4
                    r1 = r1 | r2
                    int r1 = r1 * 988
                    r2 = r6 ^ r1
                    r1 = r1 & r6
                    r4 = 1
                    int r1 = r1 << r4
                    int r2 = r2 + r1
                    int r1 = r2 << 13
                    r1 = r1 ^ r2
                    int r2 = r1 >>> 17
                    int r4 = ~r2
                    r4 = r4 & r1
                    int r1 = ~r1
                    r1 = r1 & r2
                    r1 = r1 | r4
                    int r2 = r1 << 5
                    int r4 = ~r2
                    r4 = r4 & r1
                    int r1 = ~r1
                    r1 = r1 & r2
                    r1 = r1 | r4
                    r2 = 0
                    r3 = r0[r2]
                    int[] r3 = (int[]) r3
                    r3[r2] = r1
                    return r0
                L_0x0ae9:
                    java.lang.Throwable r1 = r0.getCause()
                    if (r1 == 0) goto L_0x0af0
                    throw r1
                L_0x0af0:
                    throw r0
                L_0x0af1:
                    r0 = move-exception
                    java.lang.Throwable r1 = r0.getCause()
                    if (r1 == 0) goto L_0x0af9
                    throw r1
                L_0x0af9:
                    throw r0
                L_0x0afa:
                    throw r15
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.gd.AnonymousClass12.e(android.content.Context, int, int, int):java.lang.Object[]");
            }

            /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            private static void g(byte r6, byte r7, int r8, java.lang.Object[] r9) {
                /*
                    int r7 = 101 - r7
                    int r8 = r8 + 4
                    byte[] r0 = $$a
                    int r6 = r6 * 3
                    int r1 = r6 + 1
                    byte[] r1 = new byte[r1]
                    r2 = 0
                    if (r0 != 0) goto L_0x0013
                    r4 = 0
                    r3 = r6
                    r7 = r8
                    goto L_0x002a
                L_0x0013:
                    r3 = 0
                L_0x0014:
                    byte r4 = (byte) r7
                    r1[r3] = r4
                    int r4 = r3 + 1
                    int r8 = r8 + 1
                    if (r3 != r6) goto L_0x0025
                    java.lang.String r6 = new java.lang.String
                    r6.<init>(r1, r2)
                    r9[r2] = r6
                    return
                L_0x0025:
                    byte r3 = r0[r8]
                    r5 = r8
                    r8 = r7
                    r7 = r5
                L_0x002a:
                    int r3 = -r3
                    int r8 = r8 + r3
                    r3 = r4
                    r5 = r8
                    r8 = r7
                    r7 = r5
                    goto L_0x0014
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.gd.AnonymousClass12.g(byte, byte, int, java.lang.Object[]):void");
            }

            public static void init$0() {
                $$a = new byte[]{30, -117, 97, -19};
                $$b = 79;
            }

            public static void init$1() {
                $$c = new byte[]{7, 7, 118, -108};
                $$d = 114;
            }

            public final /* synthetic */ Object b(gm gmVar) {
                f11571c = (f11569a + 21) % 128;
                if (gmVar.h() == gi.NULL) {
                    f11569a = (f11571c + 27) % 128;
                    gmVar.m();
                    return null;
                }
                String f9 = gmVar.f();
                if (!"null".equals(f9)) {
                    return new URL(f9);
                }
                f11571c = (f11569a + 111) % 128;
                return null;
            }

            public final /* synthetic */ void b(gr grVar, Object obj) {
                String str;
                URL url = (URL) obj;
                if (url == null) {
                    f11569a = (f11571c + 55) % 128;
                    str = null;
                } else {
                    str = url.toExternalForm();
                }
                grVar.b(str);
                f11571c = (f11569a + 99) % 128;
            }
        };
        f11528S = r08;
        f11555w = d(URL.class, r08);
        AnonymousClass15 r09 = new ey<URI>() {

            /* renamed from: c  reason: collision with root package name */
            public static int f11576c;

            /* renamed from: d  reason: collision with root package name */
            public static int f11577d;

            public static int a() {
                int i6 = f11577d;
                int i9 = i6 % 7464326;
                f11577d = i6 + 1;
                if (i9 != 0) {
                    return f11576c;
                }
                int elapsedRealtime = (int) SystemClock.elapsedRealtime();
                f11576c = elapsedRealtime;
                return elapsedRealtime;
            }

            private static URI d(gm gmVar) {
                if (gmVar.h() == gi.NULL) {
                    gmVar.m();
                    return null;
                }
                try {
                    String f9 = gmVar.f();
                    if ("null".equals(f9)) {
                        return null;
                    }
                    return new URI(f9);
                } catch (URISyntaxException e9) {
                    throw new eg((Throwable) e9);
                }
            }

            public final /* synthetic */ Object b(gm gmVar) {
                return d(gmVar);
            }

            public final /* synthetic */ void b(gr grVar, Object obj) {
                String str;
                URI uri = (URI) obj;
                if (uri == null) {
                    str = null;
                } else {
                    str = uri.toASCIIString();
                }
                grVar.b(str);
            }
        };
        Q = r09;
        f11554v = d(URI.class, r09);
        AnonymousClass19 r010 = new ey<InetAddress>() {

            /* renamed from: a  reason: collision with root package name */
            public static int f11584a;

            /* renamed from: c  reason: collision with root package name */
            public static int f11585c;

            public final /* synthetic */ void b(gr grVar, Object obj) {
                String str;
                InetAddress inetAddress = (InetAddress) obj;
                if (inetAddress == null) {
                    str = null;
                } else {
                    str = inetAddress.getHostAddress();
                }
                grVar.b(str);
            }

            public final /* synthetic */ Object b(gm gmVar) {
                if (gmVar.h() != gi.NULL) {
                    return InetAddress.getByName(gmVar.f());
                }
                gmVar.m();
                return null;
            }

            public static int b() {
                int i6 = f11585c;
                int i9 = i6 % 9196036;
                f11585c = i6 + 1;
                if (i9 != 0) {
                    return f11584a;
                }
                int elapsedRealtime = (int) SystemClock.elapsedRealtime();
                f11584a = elapsedRealtime;
                return elapsedRealtime;
            }
        };
        f11533X = r010;
        x = b(InetAddress.class, r010);
        AnonymousClass17 r011 = new ey<UUID>() {

            /* renamed from: b  reason: collision with root package name */
            public static int f11580b;

            /* renamed from: c  reason: collision with root package name */
            public static int f11581c;

            private static UUID c(gm gmVar) {
                if (gmVar.h() == gi.NULL) {
                    gmVar.m();
                    return null;
                }
                String f9 = gmVar.f();
                try {
                    return UUID.fromString(f9);
                } catch (IllegalArgumentException e9) {
                    StringBuilder s3 = h.s("Failed parsing '", f9, "' as UUID; at path ");
                    s3.append(gmVar.q());
                    throw new ep(s3.toString(), e9);
                }
            }

            public final /* synthetic */ Object b(gm gmVar) {
                return c(gmVar);
            }

            public final /* synthetic */ void b(gr grVar, Object obj) {
                String str;
                UUID uuid = (UUID) obj;
                if (uuid == null) {
                    str = null;
                } else {
                    str = uuid.toString();
                }
                grVar.b(str);
            }

            public static int b() {
                int i6 = f11581c;
                int i9 = i6 % 7217465;
                f11581c = i6 + 1;
                if (i9 != 0) {
                    return f11580b;
                }
                int freeMemory = (int) Runtime.getRuntime().freeMemory();
                f11580b = freeMemory;
                return freeMemory;
            }
        };
        f11531V = r011;
        f11556y = d(UUID.class, r011);
        ey<Currency> e14 = new ey<Currency>() {

            /* renamed from: b  reason: collision with root package name */
            public static int f11588b;

            /* renamed from: d  reason: collision with root package name */
            public static int f11589d;

            public static int c() {
                int i6 = f11589d;
                int i9 = i6 % 7383695;
                f11589d = i6 + 1;
                if (i9 != 0) {
                    return f11588b;
                }
                int h5 = h.h();
                f11588b = h5;
                return h5;
            }

            private static Currency d(gm gmVar) {
                String f9 = gmVar.f();
                try {
                    return Currency.getInstance(f9);
                } catch (IllegalArgumentException e9) {
                    StringBuilder s3 = h.s("Failed parsing '", f9, "' as Currency; at path ");
                    s3.append(gmVar.q());
                    throw new ep(s3.toString(), e9);
                }
            }

            public final /* synthetic */ Object b(gm gmVar) {
                return d(gmVar);
            }

            public final /* synthetic */ void b(gr grVar, Object obj) {
                grVar.b(((Currency) obj).getCurrencyCode());
            }
        }.e();
        f11530U = e14;
        f11553u = d(Currency.class, e14);
        final AnonymousClass18 r012 = new ey<Calendar>() {

            /* renamed from: b  reason: collision with root package name */
            public static int f11582b;

            /* renamed from: e  reason: collision with root package name */
            public static int f11583e;

            public static int d() {
                int i6 = f11582b;
                int i9 = i6 % 9888653;
                f11582b = i6 + 1;
                if (i9 != 0) {
                    return f11583e;
                }
                int myPid = Process.myPid();
                f11583e = myPid;
                return myPid;
            }

            public final /* synthetic */ void b(gr grVar, Object obj) {
                Calendar calendar = (Calendar) obj;
                if (calendar == null) {
                    grVar.f();
                    return;
                }
                grVar.d();
                grVar.e("year");
                grVar.c((long) calendar.get(1));
                grVar.e("month");
                grVar.c((long) calendar.get(2));
                grVar.e("dayOfMonth");
                grVar.c((long) calendar.get(5));
                grVar.e("hourOfDay");
                grVar.c((long) calendar.get(11));
                grVar.e("minute");
                grVar.c((long) calendar.get(12));
                grVar.e("second");
                grVar.c((long) calendar.get(13));
                grVar.b();
            }

            public final /* synthetic */ Object b(gm gmVar) {
                if (gmVar.h() == gi.NULL) {
                    gmVar.m();
                    return null;
                }
                gmVar.c();
                int i6 = 0;
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                while (gmVar.h() != gi.END_OBJECT) {
                    String j = gmVar.j();
                    int k2 = gmVar.k();
                    if ("year".equals(j)) {
                        i6 = k2;
                    } else if ("month".equals(j)) {
                        i9 = k2;
                    } else if ("dayOfMonth".equals(j)) {
                        i10 = k2;
                    } else if ("hourOfDay".equals(j)) {
                        i11 = k2;
                    } else if ("minute".equals(j)) {
                        i12 = k2;
                    } else if ("second".equals(j)) {
                        i13 = k2;
                    }
                }
                gmVar.b();
                return new GregorianCalendar(i6, i9, i10, i11, i12, i13);
            }
        };
        f11532W = r012;
        final Class<Calendar> cls = Calendar.class;
        final Class<GregorianCalendar> cls2 = GregorianCalendar.class;
        f11514D = new ex() {

            /* renamed from: a  reason: collision with root package name */
            public static int f11618a;

            /* renamed from: c  reason: collision with root package name */
            public static int f11619c;

            public final <T> ey<T> a(ea eaVar, gj<T> gjVar) {
                Class<? super T> d9 = gjVar.d();
                if (d9 == cls || d9 == cls2) {
                    return r012;
                }
                return null;
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("Factory[type=");
                sb.append(cls.getName());
                sb.append("+");
                sb.append(cls2.getName());
                sb.append(",adapter=");
                sb.append(r012);
                sb.append("]");
                return sb.toString();
            }

            public static int a() {
                int i6 = f11618a;
                int i9 = i6 % 5803729;
                f11618a = i6 + 1;
                if (i9 != 0) {
                    return f11619c;
                }
                int maxMemory = (int) Runtime.getRuntime().maxMemory();
                f11619c = maxMemory;
                return maxMemory;
            }
        };
        AnonymousClass16 r013 = new ey<Locale>() {

            /* renamed from: a  reason: collision with root package name */
            public static int f11578a;

            /* renamed from: d  reason: collision with root package name */
            public static int f11579d;

            public static int a() {
                int i6 = f11579d;
                int i9 = i6 % 7874447;
                f11579d = i6 + 1;
                if (i9 != 0) {
                    return f11578a;
                }
                int freeMemory = (int) Runtime.getRuntime().freeMemory();
                f11578a = freeMemory;
                return freeMemory;
            }

            public final /* synthetic */ void b(gr grVar, Object obj) {
                String str;
                Locale locale = (Locale) obj;
                if (locale == null) {
                    str = null;
                } else {
                    str = locale.toString();
                }
                grVar.b(str);
            }

            public final /* synthetic */ Object b(gm gmVar) {
                String str = null;
                if (gmVar.h() == gi.NULL) {
                    gmVar.m();
                    return null;
                }
                StringTokenizer stringTokenizer = new StringTokenizer(gmVar.f(), "_");
                String nextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                String nextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                if (stringTokenizer.hasMoreElements()) {
                    str = stringTokenizer.nextToken();
                }
                if (nextToken2 == null && str == null) {
                    return new Locale(nextToken);
                }
                if (str == null) {
                    return new Locale(nextToken, nextToken2);
                }
                return new Locale(nextToken, nextToken2, str);
            }
        };
        f11529T = r013;
        f11557z = d(Locale.class, r013);
        AnonymousClass25 r014 = new ey<ej>() {

            /* renamed from: c  reason: collision with root package name */
            public static int f11603c;

            /* renamed from: d  reason: collision with root package name */
            public static int f11604d;

            /* access modifiers changed from: private */
            /* renamed from: a */
            public void b(gr grVar, ej ejVar) {
                if (ejVar == null || ejVar.l()) {
                    grVar.f();
                } else if (ejVar.j()) {
                    el o5 = ejVar.o();
                    if (o5.m()) {
                        grVar.b(o5.b());
                    } else if (o5.f()) {
                        grVar.d(o5.g());
                    } else {
                        grVar.b(o5.c());
                    }
                } else if (ejVar.h()) {
                    grVar.e();
                    if (ejVar.h()) {
                        Iterator<ej> it = ((eh) ejVar).iterator();
                        while (it.hasNext()) {
                            b(grVar, it.next());
                        }
                        grVar.a();
                        return;
                    }
                    throw new IllegalStateException("Not a JSON Array: ".concat(String.valueOf(ejVar)));
                } else if (ejVar.i()) {
                    grVar.d();
                    if (ejVar.i()) {
                        for (Map.Entry next : ((eo) ejVar).f()) {
                            grVar.e((String) next.getKey());
                            b(grVar, (ej) next.getValue());
                        }
                        grVar.b();
                        return;
                    }
                    throw new IllegalStateException("Not a JSON Object: ".concat(String.valueOf(ejVar)));
                } else {
                    StringBuilder sb = new StringBuilder("Couldn't write ");
                    sb.append(ejVar.getClass());
                    throw new IllegalArgumentException(sb.toString());
                }
            }

            private static ej d(gm gmVar, gi giVar) {
                int i6 = AnonymousClass27.f11615e[giVar.ordinal()];
                if (i6 == 1) {
                    return new el((Number) new fg(gmVar.f()));
                }
                if (i6 == 2) {
                    return new el(gmVar.f());
                }
                if (i6 == 3) {
                    return new el(Boolean.valueOf(gmVar.g()));
                }
                if (i6 == 6) {
                    gmVar.m();
                    return ek.f11144b;
                }
                throw new IllegalStateException("Unexpected token: ".concat(String.valueOf(giVar)));
            }

            private static ej b(gm gmVar, gi giVar) {
                int i6 = AnonymousClass27.f11615e[giVar.ordinal()];
                if (i6 == 4) {
                    gmVar.a();
                    return new eh();
                } else if (i6 != 5) {
                    return null;
                } else {
                    gmVar.c();
                    return new eo();
                }
            }

            public final /* synthetic */ Object b(gm gmVar) {
                if (gmVar instanceof fx) {
                    fx fxVar = (fx) gmVar;
                    gi h5 = fxVar.h();
                    if (h5 == gi.NAME || h5 == gi.END_ARRAY || h5 == gi.END_OBJECT || h5 == gi.END_DOCUMENT) {
                        StringBuilder sb = new StringBuilder("Unexpected ");
                        sb.append(h5);
                        sb.append(" when reading a JsonElement.");
                        throw new IllegalStateException(sb.toString());
                    }
                    ej ejVar = (ej) fxVar.i();
                    fxVar.n();
                    return ejVar;
                }
                gi h9 = gmVar.h();
                ej b9 = b(gmVar, h9);
                if (b9 == null) {
                    return d(gmVar, h9);
                }
                ArrayDeque arrayDeque = new ArrayDeque();
                while (true) {
                    if (gmVar.d()) {
                        String j = b9 instanceof eo ? gmVar.j() : null;
                        gi h10 = gmVar.h();
                        ej b10 = b(gmVar, h10);
                        boolean z9 = b10 != null;
                        if (b10 == null) {
                            b10 = d(gmVar, h10);
                        }
                        if (b9 instanceof eh) {
                            ((eh) b9).d(b10);
                        } else {
                            ((eo) b9).d(j, b10);
                        }
                        if (z9) {
                            arrayDeque.addLast(b9);
                            b9 = b10;
                        }
                    } else {
                        if (b9 instanceof eh) {
                            gmVar.e();
                        } else {
                            gmVar.b();
                        }
                        if (arrayDeque.isEmpty()) {
                            return b9;
                        }
                        b9 = (ej) arrayDeque.removeLast();
                    }
                }
            }

            public static int b() {
                int i6 = f11603c;
                int i9 = i6 % 7836073;
                f11603c = i6 + 1;
                if (i9 != 0) {
                    return f11604d;
                }
                int id2 = (int) Thread.currentThread().getId();
                f11604d = id2;
                return id2;
            }
        };
        f11513C = r014;
        f11512B = b(ej.class, r014);
    }

    private static <T1> ex b(final Class<T1> cls, final ey<T1> eyVar) {
        return new ex() {

            /* renamed from: d  reason: collision with root package name */
            public static int f11605d;

            /* renamed from: e  reason: collision with root package name */
            public static int f11606e;

            public static int c() {
                int i6 = f11606e;
                int i9 = i6 % 6511346;
                f11606e = i6 + 1;
                if (i9 != 0) {
                    return f11605d;
                }
                int i10 = (int) Runtime.getRuntime().totalMemory();
                f11605d = i10;
                return i10;
            }

            public final <T2> ey<T2> a(ea eaVar, gj<T2> gjVar) {
                final Class<? super T2> d9 = gjVar.d();
                if (!cls.isAssignableFrom(d9)) {
                    return null;
                }
                return new ey<T1>() {
                    private static final byte[] $$a = null;
                    private static final int $$b = 0;
                    private static final byte[] $$c = null;
                    private static final int $$d = 0;
                    private static int $10 = 0;
                    private static int $11 = 1;

                    /* renamed from: b  reason: collision with root package name */
                    private static int f11609b = 0;

                    /* renamed from: c  reason: collision with root package name */
                    private static char f11610c = 63029;

                    /* renamed from: e  reason: collision with root package name */
                    private static char[] f11611e = {50139, 50140, 50072, 50123, 50141, 49201, 50114, 49203, 50122, 50052, 50120, 50136, 50118, 50154, 50142, 50119, 50116, 50126, 50129, 50144, 50137, 50112, 50113, 50138, 50127, 50143, 50117, 50115, 49202, 50125, 50152, 50054, 49200, 50055, 50124, 50121};

                    /* renamed from: h  reason: collision with root package name */
                    private static int f11612h = 1;

                    /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
                    /* Code decompiled incorrectly, please refer to instructions dump. */
                    private static java.lang.String $$e(byte r5, byte r6, byte r7) {
                        /*
                            int r6 = r6 * 4
                            int r0 = 1 - r6
                            int r5 = r5 * 3
                            int r5 = 4 - r5
                            int r7 = r7 * 3
                            int r7 = 65 - r7
                            byte[] r1 = $$c
                            byte[] r0 = new byte[r0]
                            r2 = 0
                            int r6 = 0 - r6
                            if (r1 != 0) goto L_0x0019
                            r4 = 0
                            r3 = r5
                            r7 = r6
                            goto L_0x0029
                        L_0x0019:
                            r3 = 0
                        L_0x001a:
                            byte r4 = (byte) r7
                            r0[r3] = r4
                            int r4 = r3 + 1
                            if (r3 != r6) goto L_0x0027
                            java.lang.String r5 = new java.lang.String
                            r5.<init>(r0, r2)
                            return r5
                        L_0x0027:
                            byte r3 = r1[r5]
                        L_0x0029:
                            int r5 = r5 + 1
                            int r3 = -r3
                            int r7 = r7 + r3
                            r3 = r4
                            goto L_0x001a
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.gd.AnonymousClass26.AnonymousClass3.$$e(byte, byte, byte):java.lang.String");
                    }

                    static {
                        init$1();
                        init$0();
                    }

                    /* JADX WARNING: Code restructure failed: missing block: B:34:0x04d5, code lost:
                        if (r0.contains(((java.lang.reflect.Field) r3).get((java.lang.Object) null)) != false) goto L_0x04d7;
                     */
                    /* JADX WARNING: Removed duplicated region for block: B:82:0x0834  */
                    /* JADX WARNING: Removed duplicated region for block: B:83:0x0837  */
                    /* JADX WARNING: Removed duplicated region for block: B:86:0x083d  */
                    /* Code decompiled incorrectly, please refer to instructions dump. */
                    public static java.lang.Object[] c(android.content.Context r32, int r33, int r34, int r35) {
                        /*
                            r0 = r32
                            r1 = r33
                            r2 = r35
                            r3 = 48
                            r6 = -5
                            r7 = -114(0xffffffffffffff8e, float:NaN)
                            r8 = 3
                            r10 = 4
                            r11 = 0
                            r12 = 1
                            java.lang.String r13 = ""
                            r14 = 2
                            r15 = 0
                            if (r0 != 0) goto L_0x006a
                            java.lang.Object[] r0 = new java.lang.Object[r10]
                            int[] r3 = new int[r12]
                            r0[r11] = r3
                            int[] r3 = new int[r12]
                            r0[r14] = r3
                            int[] r4 = new int[r12]
                            r0[r8] = r4
                            int[] r4 = (int[]) r4
                            r4[r11] = r1
                            int[] r3 = (int[]) r3
                            r3[r11] = r1
                            r0[r12] = r15
                            long r3 = android.os.SystemClock.uptimeMillis()
                            int r1 = (int) r3
                            r3 = 998670438(0x3b868066, float:0.0041046618)
                            r4 = r1 | r3
                            int r4 = ~r4
                            int r4 = r4 * 420
                            r5 = 178684025(0xaa68079, float:1.6033545E-32)
                            int r4 = r4 + r5
                            int r1 = ~r1
                            r1 = r1 | r3
                            int r1 = ~r1
                            r3 = 285638758(0x11068066, float:1.0610302E-28)
                            r1 = r1 | r3
                            int r1 = r1 * 420
                            int r1 = r1 + r4
                            int r3 = r1 << 1
                            int r3 = r3 - r1
                            int r1 = -r3
                            int r1 = -r1
                            r3 = r2 | r1
                            int r3 = r3 << r12
                            r1 = r1 ^ r2
                            int r3 = r3 - r1
                            int r1 = r3 << 13
                            r1 = r1 ^ r3
                            int r2 = r1 >>> 17
                            int r3 = ~r2
                            r3 = r3 & r1
                            int r1 = ~r1
                            r1 = r1 & r2
                            r1 = r1 | r3
                            int r2 = r1 << 5
                            int r3 = ~r2
                            r3 = r3 & r1
                            int r1 = ~r1
                            r1 = r1 & r2
                            r1 = r1 | r3
                            r2 = r0[r11]
                            int[] r2 = (int[]) r2
                            r2[r11] = r1
                            return r0
                        L_0x006a:
                            int r16 = android.text.TextUtils.lastIndexOf(r13, r3, r11, r11)     // Catch:{ all -> 0x0962 }
                            r17 = r16 ^ 55
                            r16 = r16 & 55
                            int r16 = r16 << 1
                            int r4 = r17 + r16
                            byte r4 = (byte) r4     // Catch:{ all -> 0x0962 }
                            long r16 = android.widget.ExpandableListView.getPackedPositionForGroup(r11)     // Catch:{ all -> 0x0962 }
                            r19 = 0
                            int r21 = (r16 > r19 ? 1 : (r16 == r19 ? 0 : -1))
                            r16 = r21 & 23
                            r17 = r21 | 23
                            int r3 = r16 + r17
                            java.lang.String r5 = "\t\u0010\u0018\u0005\u000f\u0012\u001b#\u0006\u000e\u0010\u0003!\u0010\u0003\"\u000e\r\u0010\u0003\u001e\u0016㘤"
                            java.lang.Object[] r9 = new java.lang.Object[r12]     // Catch:{ all -> 0x0962 }
                            g(r4, r3, r5, r9)     // Catch:{ all -> 0x0962 }
                            r3 = r9[r11]     // Catch:{ all -> 0x0962 }
                            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x0962 }
                            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ all -> 0x0962 }
                            long r4 = android.widget.ExpandableListView.getPackedPositionForChild(r11, r11)     // Catch:{ all -> 0x0962 }
                            int r9 = (r4 > r19 ? 1 : (r4 == r19 ? 0 : -1))
                            int r4 = -r9
                            int r5 = r4 * 567
                            r9 = -63845(0xffffffffffff069b, float:NaN)
                            int r5 = r5 + r9
                            int r9 = ~r4     // Catch:{ all -> 0x0962 }
                            r22 = r9 ^ 113(0x71, float:1.58E-43)
                            r9 = r9 & 113(0x71, float:1.58E-43)
                            r9 = r22 | r9
                            int r9 = ~r9     // Catch:{ all -> 0x0962 }
                            int r8 = ~r4     // Catch:{ all -> 0x0962 }
                            r23 = r8 ^ r1
                            r24 = r8 & r1
                            r14 = r23 | r24
                            int r14 = ~r14     // Catch:{ all -> 0x0962 }
                            r23 = r9 ^ r14
                            r9 = r9 & r14
                            r9 = r23 | r9
                            int r9 = r9 * -566
                            int r9 = -r9
                            int r9 = -r9
                            r14 = r5 ^ r9
                            r5 = r5 & r9
                            int r5 = r5 << r12
                            int r14 = r14 + r5
                            r5 = r7 ^ r4
                            r4 = r4 & r7
                            r4 = r4 | r5
                            int r4 = ~r4     // Catch:{ all -> 0x0962 }
                            int r4 = r4 * 566
                            r5 = r14 | r4
                            int r5 = r5 << r12
                            r4 = r4 ^ r14
                            int r5 = r5 - r4
                            r4 = r8 ^ -114(0xffffffffffffff8e, float:NaN)
                            r7 = r7 & r8
                            r4 = r4 | r7
                            r7 = r4 ^ r1
                            r4 = r4 & r1
                            r4 = r4 | r7
                            int r4 = ~r4     // Catch:{ all -> 0x0962 }
                            int r4 = r4 * 566
                            int r4 = r4 + r5
                            byte r4 = (byte) r4     // Catch:{ all -> 0x0962 }
                            long r7 = android.os.SystemClock.elapsedRealtimeNanos()     // Catch:{ all -> 0x0962 }
                            int r5 = (r7 > r19 ? 1 : (r7 == r19 ? 0 : -1))
                            int r5 = -r5
                            r7 = r5 | 19
                            int r7 = r7 << r12
                            r5 = r5 ^ 19
                            int r7 = r7 - r5
                            java.lang.String r5 = "\u0010#\u0000\"㙜㙜\u001b\u0014\t\u000b\u0003\u0016\r\u0010\u0015\r\u001e\u0012"
                            java.lang.Object[] r8 = new java.lang.Object[r12]     // Catch:{ all -> 0x0962 }
                            g(r4, r7, r5, r8)     // Catch:{ all -> 0x0962 }
                            r4 = r8[r11]     // Catch:{ all -> 0x0962 }
                            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x0962 }
                            java.lang.reflect.Method r3 = r3.getMethod(r4, r15)     // Catch:{ all -> 0x0962 }
                            java.lang.Object r0 = r3.invoke(r0, r15)     // Catch:{ all -> 0x0962 }
                            int r3 = android.graphics.Color.argb(r11, r11, r11, r11)
                            int r3 = -r3
                            int r4 = r3 * 758
                            r5 = -67284(0xfffffffffffef92c, float:NaN)
                            int r4 = r4 + r5
                            int r5 = ~r1
                            r7 = r3 ^ r5
                            r8 = r3 & r5
                            r7 = r7 | r8
                            int r7 = r7 * -757
                            int r7 = -r7
                            int r7 = -r7
                            int r7 = ~r7
                            int r4 = r4 - r7
                            int r4 = r4 - r12
                            r7 = -90
                            r8 = r7 ^ r3
                            r9 = r7 & r3
                            r8 = r8 | r9
                            r8 = r8 | r1
                            int r8 = ~r8
                            int r8 = r8 * 1514
                            int r8 = -r8
                            int r8 = -r8
                            r9 = r4 & r8
                            r4 = r4 | r8
                            int r9 = r9 + r4
                            int r4 = ~r3
                            r4 = r4 | r7
                            int r4 = ~r4
                            r8 = r7 ^ r5
                            r7 = r7 & r5
                            r7 = r7 | r8
                            int r7 = ~r7
                            r4 = r4 | r7
                            r7 = r3 ^ 89
                            r3 = r3 & 89
                            r3 = r3 | r7
                            r3 = r3 | r1
                            int r3 = ~r3
                            r3 = r3 | r4
                            int r3 = r3 * 757
                            int r3 = -r3
                            int r3 = -r3
                            r4 = r9 | r3
                            int r4 = r4 << r12
                            r3 = r3 ^ r9
                            int r4 = r4 - r3
                            byte r3 = (byte) r4
                            double r7 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r11)
                            r23 = 0
                            r4 = -35
                            java.lang.String r14 = "\t\u0010\u0018\u0005\u000f\u0012\u001b#\u0006\u000e\u0010\u0003!\u0010\u0003\"\u0016\u000e\"\u001f㙃㙃\u001b\u0014\t\u000b\u0003\u0016\r\u0010\u0015\r\u001e\u0012"
                            java.lang.String r9 = "\u0019\u001b\u000b\u0010㘩"
                            int r15 = (r7 > r23 ? 1 : (r7 == r23 ? 0 : -1))
                            int r7 = -r15
                            int r8 = r7 * 399
                            int r8 = r8 + 13566
                            int r15 = ~r7
                            r15 = r15 | 34
                            int r15 = ~r15
                            r23 = r4 ^ r7
                            r24 = r4 & r7
                            r10 = r23 | r24
                            int r10 = ~r10
                            r23 = r15 ^ r10
                            r10 = r10 & r15
                            r10 = r23 | r10
                            r15 = r4 | r1
                            int r15 = ~r15
                            r10 = r10 | r15
                            int r10 = r10 * 398
                            int r10 = ~r10
                            int r8 = r8 - r10
                            int r8 = r8 - r12
                            r10 = r7 ^ 34
                            r15 = r7 & 34
                            r10 = r10 | r15
                            int r10 = r10 * -1194
                            int r10 = r10 + r8
                            r8 = r4 ^ r5
                            r15 = r4 & r5
                            r8 = r8 | r15
                            int r8 = ~r8
                            int r15 = ~r7
                            r15 = r15 | 34
                            int r15 = ~r15
                            r8 = r8 | r15
                            r15 = r4 ^ r7
                            r4 = r4 & r7
                            r4 = r4 | r15
                            int r4 = ~r4
                            r7 = r8 ^ r4
                            r4 = r4 & r8
                            r4 = r4 | r7
                            int r4 = r4 * 398
                            int r4 = r4 + r10
                            java.lang.Object[] r7 = new java.lang.Object[r12]
                            g(r3, r4, r14, r7)
                            r3 = r7[r11]
                            java.lang.String r3 = (java.lang.String) r3
                            java.lang.Class r3 = java.lang.Class.forName(r3)
                            int r4 = android.view.ViewConfiguration.getTouchSlop()
                            int r4 = r4 >> 8
                            int r4 = -r4
                            int r7 = r4 * -494
                            r8 = r7 & -31616(0xffffffffffff8480, float:NaN)
                            r7 = r7 | -31616(0xffffffffffff8480, float:NaN)
                            int r8 = r8 + r7
                            r7 = r4 ^ 64
                            r10 = r4 & 64
                            r7 = r7 | r10
                            int r7 = ~r7
                            int r7 = r7 * -495
                            r10 = r8 ^ r7
                            r7 = r7 & r8
                            int r7 = r7 << r12
                            int r10 = r10 + r7
                            r7 = r4 ^ r5
                            r8 = r4 & r5
                            r7 = r7 | r8
                            int r7 = r7 * 495
                            int r7 = r7 + r10
                            int r8 = ~r4
                            r8 = r8 | -65
                            int r8 = ~r8
                            r10 = r5 ^ r4
                            r4 = r4 & r5
                            r4 = r4 | r10
                            int r4 = ~r4
                            r10 = r8 ^ r4
                            r4 = r4 & r8
                            r4 = r4 | r10
                            int r4 = r4 * 495
                            int r4 = -r4
                            int r4 = -r4
                            r8 = r7 ^ r4
                            r4 = r4 & r7
                            int r4 = r4 << r12
                            int r8 = r8 + r4
                            byte r4 = (byte) r8
                            long r7 = android.os.SystemClock.elapsedRealtime()
                            int r10 = (r7 > r19 ? 1 : (r7 == r19 ? 0 : -1))
                            int r7 = r10 * -519
                            int r7 = r7 + 2084
                            int r8 = ~r10
                            r14 = r8 ^ -5
                            r8 = r8 & r6
                            r8 = r8 | r14
                            int r14 = ~r1
                            r15 = r8 ^ r14
                            r8 = r8 & r14
                            r8 = r8 | r15
                            int r8 = ~r8
                            r15 = 4
                            r11 = r1 | 4
                            int r11 = ~r11
                            r8 = r8 | r11
                            int r8 = r8 * 520
                            int r8 = -r8
                            int r8 = -r8
                            int r8 = ~r8
                            int r7 = r7 - r8
                            int r7 = r7 - r12
                            r8 = r6 ^ r5
                            r11 = r6 & r5
                            r8 = r8 | r11
                            int r8 = ~r8
                            r11 = r10 ^ r1
                            r15 = r10 & r1
                            r11 = r11 | r15
                            int r11 = ~r11
                            r15 = r8 ^ r11
                            r8 = r8 & r11
                            r8 = r8 | r15
                            int r8 = r8 * -1040
                            int r8 = ~r8
                            int r7 = r7 - r8
                            int r7 = r7 - r12
                            int r8 = ~r10
                            r11 = r8 ^ r14
                            r8 = r8 & r14
                            r8 = r8 | r11
                            int r8 = ~r8
                            r11 = r6 ^ r10
                            r6 = r6 & r10
                            r6 = r6 | r11
                            int r6 = ~r6
                            r11 = r8 ^ r6
                            r6 = r6 & r8
                            r6 = r6 | r11
                            r8 = r10 | r1
                            int r8 = ~r8
                            r10 = r6 ^ r8
                            r6 = r6 & r8
                            r6 = r6 | r10
                            int r6 = r6 * 520
                            r8 = r7 | r6
                            int r8 = r8 << r12
                            r6 = r6 ^ r7
                            int r8 = r8 - r6
                            java.lang.Object[] r6 = new java.lang.Object[r12]
                            g(r4, r8, r9, r6)
                            r4 = 0
                            r6 = r6[r4]
                            java.lang.String r6 = (java.lang.String) r6
                            java.lang.reflect.Field r3 = r3.getField(r6)
                            int r0 = r3.getInt(r0)
                            r3 = 2
                            r0 = r0 & r3
                            if (r0 == 0) goto L_0x0312
                            int r0 = f11609b
                            int r0 = r0 + 65
                            int r0 = r0 % 128
                            f11612h = r0
                            r0 = r1 & 1
                            int r0 = ~r0
                            r3 = r1 | 1
                            r0 = r0 & r3
                            r3 = 4
                            java.lang.Object[] r4 = new java.lang.Object[r3]
                            int[] r3 = new int[r12]
                            r6 = 0
                            r4[r6] = r3
                            int[] r3 = new int[r12]
                            r7 = 2
                            r4[r7] = r3
                            int[] r7 = new int[r12]
                            r8 = 3
                            r4[r8] = r7
                            int[] r7 = (int[]) r7
                            r7[r6] = r1
                            int[] r3 = (int[]) r3
                            r3[r6] = r0
                            r3 = 0
                            r4[r12] = r3
                            r0 = -362294307(0xffffffffea67d3dd, float:-7.006559E25)
                            r0 = r0 | r1
                            int r0 = ~r0
                            r3 = 285736994(0x11080022, float:1.0728549E-28)
                            r0 = r0 | r3
                            int r0 = r0 * 1504
                            r3 = 1737616677(0x6791ed25, float:1.3782354E24)
                            int r0 = r0 + r3
                            r3 = -76557313(0xfffffffffb6fd3ff, float:-1.24525874E36)
                            r3 = r3 | r1
                            int r3 = ~r3
                            r6 = -1504(0xfffffffffffffa20, float:NaN)
                            r7 = -636237328(0xffffffffda13c9f0, float:-1.03997136E16)
                            int r0 = android.support.v4.media.session.h.k(r3, r6, r0, r7)
                            int r3 = com.facetec.sdk.fa.AnonymousClass19.e()
                            int r6 = r0 * -667
                            int r6 = -r6
                            int r6 = -r6
                            int r6 = ~r6
                            int r6 = -21361 - r6
                            int r7 = ~r0
                            r8 = 16
                            r9 = r3 ^ 16
                            r10 = r3 & 16
                            r8 = r9 | r10
                            int r9 = ~r8
                            r10 = r7 ^ r9
                            r9 = r9 & r7
                            r9 = r9 | r10
                            int r9 = r9 * -668
                            int r9 = -r9
                            int r9 = -r9
                            int r9 = ~r9
                            int r6 = r6 - r9
                            int r6 = r6 - r12
                            int r0 = ~r0
                            r9 = r0 ^ r3
                            r0 = r0 & r3
                            r0 = r0 | r9
                            int r0 = ~r0
                            r3 = 16
                            r9 = r0 ^ 16
                            r0 = r0 & r3
                            r0 = r0 | r9
                            int r0 = r0 * 1336
                            int r0 = -r0
                            int r0 = -r0
                            int r0 = ~r0
                            int r6 = r6 - r0
                            int r6 = r6 - r12
                            r0 = r8 ^ r7
                            r3 = r8 & r7
                            r0 = r0 | r3
                            int r0 = r0 * 668
                            int r0 = ~r0
                            int r6 = r6 - r0
                            int r6 = r6 - r12
                            int r0 = r6 * -167
                            int r3 = r2 * -167
                            int r3 = ~r3
                            int r0 = r0 - r3
                            int r0 = r0 - r12
                            int r3 = ~r6
                            int r7 = ~r2
                            r8 = r3 ^ r7
                            r3 = r3 & r7
                            r3 = r3 | r8
                            int r3 = ~r3
                            int r8 = ~r2
                            r9 = r8 ^ r1
                            r8 = r8 & r1
                            r8 = r8 | r9
                            int r8 = ~r8
                            r9 = r3 ^ r8
                            r3 = r3 & r8
                            r3 = r3 | r9
                            int r3 = r3 * 336
                            r8 = r0 ^ r3
                            r0 = r0 & r3
                            int r0 = r0 << r12
                            int r8 = r8 + r0
                            r0 = r6 ^ r2
                            r3 = r6 & r2
                            r0 = r0 | r3
                            int r0 = ~r0
                            r3 = r6 | r1
                            int r3 = ~r3
                            r9 = r0 ^ r3
                            r0 = r0 & r3
                            r0 = r0 | r9
                            int r0 = r0 * -168
                            r3 = r8 & r0
                            r0 = r0 | r8
                            int r3 = r3 + r0
                            r0 = r5 | r6
                            int r0 = ~r0
                            r0 = r0 | r7
                            int r0 = r0 * 168
                            int r0 = r0 + r3
                            int r3 = r0 << 13
                            r0 = r0 ^ r3
                            int r3 = r0 >>> 17
                            r6 = r0 & r3
                            int r6 = ~r6
                            r0 = r0 | r3
                            r0 = r0 & r6
                            int r3 = r0 << 5
                            int r6 = ~r3
                            r6 = r6 & r0
                            int r0 = ~r0
                            r0 = r0 & r3
                            r0 = r0 | r6
                            r3 = 0
                            r6 = r4[r3]
                            int[] r6 = (int[]) r6
                            r6[r3] = r0
                            r0 = r4
                            r3 = 2
                            r4 = 0
                            goto L_0x03ce
                        L_0x0312:
                            r3 = 0
                            r4 = 4
                            java.lang.Object[] r0 = new java.lang.Object[r4]
                            int[] r4 = new int[r12]
                            r0[r3] = r4
                            int[] r4 = new int[r12]
                            r6 = 2
                            r0[r6] = r4
                            int[] r6 = new int[r12]
                            r7 = 3
                            r0[r7] = r6
                            int[] r6 = (int[]) r6
                            r6[r3] = r1
                            int[] r4 = (int[]) r4
                            r4[r3] = r1
                            r3 = 0
                            r0[r12] = r3
                            r3 = 700417590(0x29bf8636, float:8.505386E-14)
                            r3 = r3 | r5
                            int r3 = ~r3
                            r4 = 104888457(0x6407889, float:3.6199742E-35)
                            r3 = r3 | r4
                            int r3 = r3 * -1188
                            r6 = -674722517(0xffffffffd7c88d2b, float:-4.41017275E14)
                            int r3 = r3 + r6
                            r6 = -700417591(0xffffffffd64079c9, float:-5.2907324E13)
                            r7 = r6 | r1
                            int r7 = ~r7
                            r4 = r4 | r7
                            r7 = 652671135(0x26e6f89f, float:1.6026845E-15)
                            r7 = r7 | r5
                            int r7 = ~r7
                            r4 = r4 | r7
                            int r4 = r4 * 594
                            int r4 = r4 + r3
                            r3 = r6 | r5
                            int r3 = ~r3
                            r6 = 152634912(0x9190620, float:1.8419585E-33)
                            r3 = r3 | r6
                            r3 = r3 | r7
                            int r3 = r3 * 594
                            int r3 = r3 + r4
                            int r4 = com.facetec.sdk.eg.b()
                            int r6 = r3 * -919
                            int r6 = -r6
                            int r6 = -r6
                            int r7 = r6 << 1
                            int r7 = r7 - r6
                            int r6 = ~r3
                            r8 = -1
                            r9 = r8 ^ r6
                            r8 = r9 | r6
                            r9 = r8 ^ r4
                            r8 = r8 & r4
                            r8 = r8 | r9
                            int r8 = ~r8
                            int r9 = ~r4
                            r10 = r6 ^ r9
                            r6 = r6 & r9
                            r6 = r6 | r10
                            int r6 = ~r6
                            r10 = r8 ^ r6
                            r6 = r6 & r8
                            r6 = r6 | r10
                            int r6 = r6 * 920
                            int r6 = -r6
                            int r6 = -r6
                            r8 = r7 | r6
                            int r8 = r8 << r12
                            r6 = r6 ^ r7
                            int r8 = r8 - r6
                            int r6 = ~r3
                            r7 = -1
                            r10 = r7 ^ r6
                            r10 = r10 | r6
                            int r10 = ~r10
                            r11 = r7 ^ r9
                            r11 = r11 | r9
                            int r11 = ~r11
                            r15 = r10 ^ r11
                            r10 = r10 & r11
                            r10 = r10 | r15
                            int r10 = r10 * 920
                            int r10 = r10 + r8
                            r8 = r7 ^ r6
                            r8 = r8 | r6
                            r11 = r8 ^ r9
                            r8 = r8 & r9
                            r8 = r8 | r11
                            int r8 = ~r8
                            r9 = r7 ^ r3
                            r3 = r3 | r9
                            r7 = r3 ^ r4
                            r3 = r3 & r4
                            r3 = r3 | r7
                            int r3 = ~r3
                            r3 = r3 | r8
                            r7 = r6 ^ r4
                            r4 = r4 & r6
                            r4 = r4 | r7
                            int r4 = ~r4
                            r3 = r3 | r4
                            int r3 = r3 * 920
                            int r3 = ~r3
                            int r10 = r10 - r3
                            int r10 = r10 - r12
                            int r3 = -r10
                            int r3 = -r3
                            r4 = r2 & r3
                            r3 = r3 | r2
                            int r4 = r4 + r3
                            int r3 = r4 << 13
                            r3 = r3 ^ r4
                            int r4 = r3 >>> 17
                            r6 = r3 & r4
                            int r6 = ~r6
                            r3 = r3 | r4
                            r3 = r3 & r6
                            int r4 = r3 << 5
                            int r6 = ~r4
                            r6 = r6 & r3
                            int r3 = ~r3
                            r3 = r3 & r4
                            r3 = r3 | r6
                            r4 = 0
                            r6 = r0[r4]
                            int[] r6 = (int[]) r6
                            r6[r4] = r3
                            r3 = 2
                        L_0x03ce:
                            r6 = r0[r3]
                            int[] r6 = (int[]) r6
                            r3 = r6[r4]
                            if (r3 == r1) goto L_0x03e8
                            int r1 = f11609b
                            r2 = r1 & 17
                            r1 = r1 | 17
                            int r2 = r2 + r1
                            int r1 = r2 % 128
                            f11612h = r1
                            r1 = 2
                            int r2 = r2 % r1
                            if (r2 == 0) goto L_0x03e6
                            return r0
                        L_0x03e6:
                            r1 = 0
                            throw r1
                        L_0x03e8:
                            r0 = 1918958650(0x7260fc3a, float:4.4562922E30)
                            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x042e }
                            if (r0 != 0) goto L_0x0431
                            r3 = 0
                            int r0 = android.view.View.combineMeasuredStates(r3, r3)     // Catch:{ all -> 0x042e }
                            int r25 = r0 + 24
                            long r3 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x042e }
                            int r0 = (r3 > r19 ? 1 : (r3 == r19 ? 0 : -1))
                            r3 = -1
                            int r0 = r0 + r3
                            char r0 = (char) r0     // Catch:{ all -> 0x042e }
                            int r3 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x042e }
                            r4 = 16
                            int r3 = r3 >> r4
                            int r3 = r3 + 1418
                            r4 = 3
                            byte r6 = (byte) r4     // Catch:{ all -> 0x042e }
                            int r7 = r6 + -3
                            byte r4 = (byte) r7     // Catch:{ all -> 0x042e }
                            byte r7 = (byte) r4     // Catch:{ all -> 0x042e }
                            java.lang.Object[] r8 = new java.lang.Object[r12]     // Catch:{ all -> 0x042e }
                            i(r6, r4, r7, r8)     // Catch:{ all -> 0x042e }
                            r4 = 0
                            r6 = r8[r4]     // Catch:{ all -> 0x042e }
                            r30 = r6
                            java.lang.String r30 = (java.lang.String) r30     // Catch:{ all -> 0x042e }
                            java.lang.Class[] r6 = new java.lang.Class[r4]     // Catch:{ all -> 0x042e }
                            r28 = -1560561644(0xffffffffa2fbb814, float:-6.8228587E-18)
                            r29 = 0
                            r26 = r0
                            r27 = r3
                            r31 = r6
                            java.lang.Object r0 = com.facetec.sdk.jf.c(r25, r26, r27, r28, r29, r30, r31)     // Catch:{ all -> 0x042e }
                            goto L_0x0431
                        L_0x042e:
                            r0 = move-exception
                            goto L_0x095a
                        L_0x0431:
                            java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x042e }
                            r3 = 0
                            java.lang.Object r0 = r0.invoke(r3, r3)     // Catch:{ all -> 0x042e }
                            java.util.Set r0 = (java.util.Set) r0     // Catch:{ all -> 0x042e }
                            r3 = 1580732257(0x5e380f61, float:3.31573152E18)
                            java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)
                            if (r3 != 0) goto L_0x0479
                            int r3 = android.view.ViewConfiguration.getScrollDefaultDelay()
                            r4 = 16
                            int r3 = r3 >> r4
                            int r25 = r3 + 24
                            int r3 = android.view.KeyEvent.keyCodeFromString(r13)
                            char r3 = (char) r3
                            int r4 = android.view.ViewConfiguration.getWindowTouchSlop()
                            int r4 = r4 >> 8
                            int r4 = r4 + 1418
                            byte r6 = (byte) r12
                            int r7 = r6 + -1
                            byte r7 = (byte) r7
                            byte r8 = (byte) r7
                            java.lang.Object[] r9 = new java.lang.Object[r12]
                            i(r6, r7, r8, r9)
                            r6 = 0
                            r7 = r9[r6]
                            r30 = r7
                            java.lang.String r30 = (java.lang.String) r30
                            r31 = 0
                            r28 = -1901900977(0xffffffff8ea34b4f, float:-4.0255122E-30)
                            r29 = 0
                            r26 = r3
                            r27 = r4
                            java.lang.Object r3 = com.facetec.sdk.jf.c(r25, r26, r27, r28, r29, r30, r31)
                        L_0x0479:
                            java.lang.reflect.Field r3 = (java.lang.reflect.Field) r3
                            r4 = 0
                            java.lang.Object r3 = r3.get(r4)
                            boolean r3 = r0.contains(r3)
                            if (r3 == 0) goto L_0x0487
                            goto L_0x04d7
                        L_0x0487:
                            r3 = 1577961694(0x5e0dc8de, float:2.55416496E18)
                            java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)
                            if (r3 != 0) goto L_0x04ca
                            r4 = 0
                            int r3 = android.view.View.getDefaultSize(r4, r4)
                            int r25 = 24 - r3
                            int r3 = android.view.ViewConfiguration.getKeyRepeatTimeout()
                            r4 = 16
                            int r3 = r3 >> r4
                            char r3 = (char) r3
                            int r6 = android.view.ViewConfiguration.getJumpTapTimeout()
                            int r6 = r6 >> r4
                            int r4 = r6 + 1418
                            byte[] r6 = $$a
                            int r6 = r6.length
                            byte r6 = (byte) r6
                            r7 = 4
                            int r8 = r6 + -4
                            byte r7 = (byte) r8
                            byte r8 = (byte) r7
                            java.lang.Object[] r9 = new java.lang.Object[r12]
                            i(r6, r7, r8, r9)
                            r6 = 0
                            r7 = r9[r6]
                            r30 = r7
                            java.lang.String r30 = (java.lang.String) r30
                            r31 = 0
                            r28 = -1902736144(0xffffffff8e968cf0, float:-3.7113573E-30)
                            r29 = 0
                            r26 = r3
                            r27 = r4
                            java.lang.Object r3 = com.facetec.sdk.jf.c(r25, r26, r27, r28, r29, r30, r31)
                        L_0x04ca:
                            java.lang.reflect.Field r3 = (java.lang.reflect.Field) r3
                            r4 = 0
                            java.lang.Object r3 = r3.get(r4)
                            boolean r0 = r0.contains(r3)
                            if (r0 == 0) goto L_0x0570
                        L_0x04d7:
                            int r0 = android.os.Build.VERSION.SDK_INT
                            r3 = 30
                            if (r0 != r3) goto L_0x0570
                            int r0 = f11612h
                            r3 = r0 & 63
                            r0 = r0 | 63
                            int r3 = r3 + r0
                            int r3 = r3 % 128
                            f11609b = r3
                            r3 = 4
                            java.lang.Object[] r0 = new java.lang.Object[r3]
                            int[] r3 = new int[r12]
                            r4 = 0
                            r0[r4] = r3
                            int[] r3 = new int[r12]
                            r5 = 2
                            r0[r5] = r3
                            int[] r5 = new int[r12]
                            r6 = 3
                            r0[r6] = r5
                            int[] r5 = (int[]) r5
                            r5[r4] = r1
                            int[] r3 = (int[]) r3
                            r3[r4] = r1
                            r1 = 0
                            r0[r12] = r1
                            long r3 = android.os.SystemClock.elapsedRealtime()
                            int r1 = (int) r3
                            r3 = -869216968(0xffffffffcc30cd38, float:-4.6347488E7)
                            r3 = r3 | r1
                            int r3 = ~r3
                            r4 = -483871759(0xffffffffe328b3f1, float:-3.1120191E21)
                            r3 = r3 | r4
                            int r3 = r3 * -948
                            r4 = 1588126697(0x5ea8e3e9, float:6.0849134E18)
                            int r3 = r3 + r4
                            r4 = -281477127(0xffffffffef38fff9, float:-5.7254694E28)
                            int r1 = ~r1
                            r1 = r1 | r4
                            int r1 = ~r1
                            r4 = -948(0xfffffffffffffc4c, float:NaN)
                            r5 = 1168378264(0x45a40998, float:5249.199)
                            int r1 = android.support.v4.media.session.h.k(r1, r4, r3, r5)
                            int r3 = com.facetec.sdk.eb.e()
                            int r4 = r1 * -391
                            int r5 = r2 * -195
                            int r5 = r5 + r4
                            int r4 = ~r2
                            r6 = r4 ^ r1
                            r7 = r4 & r1
                            r6 = r6 | r7
                            int r6 = ~r6
                            r3 = r3 | r2
                            int r3 = ~r3
                            r7 = r6 ^ r3
                            r6 = r6 & r3
                            r6 = r6 | r7
                            int r6 = r6 * -196
                            r7 = r5 & r6
                            r5 = r5 | r6
                            int r7 = r7 + r5
                            r5 = r1 ^ r2
                            r2 = r2 & r1
                            r2 = r2 | r5
                            int r2 = r2 * 392
                            int r2 = ~r2
                            int r7 = r7 - r2
                            int r7 = r7 - r12
                            int r1 = ~r1
                            r2 = r1 ^ r4
                            r1 = r1 & r4
                            r1 = r1 | r2
                            int r1 = ~r1
                            r1 = r1 | r3
                            int r1 = r1 * 196
                            int r1 = r1 + r7
                            int r2 = r1 << 13
                            r1 = r1 ^ r2
                            int r2 = r1 >>> 17
                            r3 = r1 & r2
                            int r3 = ~r3
                            r1 = r1 | r2
                            r1 = r1 & r3
                            int r2 = r1 << 5
                            int r3 = ~r2
                            r3 = r3 & r1
                            int r1 = ~r1
                            r1 = r1 & r2
                            r1 = r1 | r3
                            r2 = 0
                            r3 = r0[r2]
                            int[] r3 = (int[]) r3
                            r3[r2] = r1
                            return r0
                        L_0x0570:
                            r0 = r34 & 32
                            if (r0 != 0) goto L_0x08b2
                            int r0 = f11612h
                            r3 = 3
                            r4 = r0 ^ 3
                            r0 = r0 & r3
                            int r0 = r0 << r12
                            int r4 = r4 + r0
                            int r4 = r4 % 128
                            f11609b = r4
                            int r0 = android.os.Build.VERSION.SDK_INT     // Catch:{ Exception -> 0x06e7 }
                            r3 = 33
                            if (r0 <= r3) goto L_0x06f1
                            r3 = 0
                            long r6 = android.widget.ExpandableListView.getPackedPositionForGroup(r3)     // Catch:{ Exception -> 0x06e7 }
                            int r0 = (r6 > r19 ? 1 : (r6 == r19 ? 0 : -1))
                            int r0 = r0 + 116
                            byte r0 = (byte) r0     // Catch:{ Exception -> 0x06e7 }
                            int r3 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ Exception -> 0x06e7 }
                            int r3 = r3 >> 24
                            int r3 = -r3
                            int r4 = r3 * -344
                            int r4 = r4 + -9632
                            int r6 = ~r3     // Catch:{ Exception -> 0x06e7 }
                            r7 = -29
                            r8 = r6 | -29
                            int r7 = ~r8     // Catch:{ Exception -> 0x06e7 }
                            r6 = r6 | r1
                            int r6 = ~r6     // Catch:{ Exception -> 0x06e7 }
                            r8 = r7 ^ r6
                            r6 = r6 & r7
                            r6 = r6 | r8
                            int r6 = r6 * 345
                            int r6 = ~r6     // Catch:{ Exception -> 0x06e7 }
                            int r4 = r4 - r6
                            int r4 = r4 - r12
                            int r6 = ~r3     // Catch:{ Exception -> 0x06e7 }
                            r7 = r6 | r14
                            int r7 = ~r7     // Catch:{ Exception -> 0x06e7 }
                            r8 = -29
                            r9 = r8 ^ r3
                            r3 = r3 & r8
                            r3 = r3 | r9
                            int r3 = ~r3     // Catch:{ Exception -> 0x06e7 }
                            r9 = r7 ^ r3
                            r3 = r3 & r7
                            r3 = r3 | r9
                            int r3 = r3 * 345
                            int r3 = r3 + r4
                            r4 = r6 ^ -29
                            r6 = r6 & r8
                            r4 = r4 | r6
                            r6 = r4 ^ r1
                            r4 = r4 & r1
                            r4 = r4 | r6
                            int r4 = ~r4     // Catch:{ Exception -> 0x06e7 }
                            int r4 = r4 * 345
                            int r4 = r4 + r3
                            java.lang.String r3 = " #\u0002\n!\u0013\u0015\u001b\u0001\"㙪㙪\u000b\u0018\u000b\u001b!\u0004\u0005\r\u0010\u000b\u0002\u001b#\"\u0002\u0006"
                            java.lang.Object[] r6 = new java.lang.Object[r12]     // Catch:{ Exception -> 0x06e7 }
                            g(r0, r4, r3, r6)     // Catch:{ Exception -> 0x06e7 }
                            r3 = 0
                            r0 = r6[r3]     // Catch:{ Exception -> 0x06e7 }
                            java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x06e7 }
                            java.lang.Object[] r4 = new java.lang.Object[r12]     // Catch:{ all -> 0x061f }
                            r4[r3] = r0     // Catch:{ all -> 0x061f }
                            r0 = 1072162292(0x3fe7e5f4, float:1.8117051)
                            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x061f }
                            if (r0 != 0) goto L_0x0622
                            r6 = 48
                            int r0 = android.text.TextUtils.lastIndexOf(r13, r6, r3)     // Catch:{ all -> 0x061f }
                            int r25 = r0 + 24
                            long r6 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x061f }
                            int r0 = (r6 > r19 ? 1 : (r6 == r19 ? 0 : -1))
                            int r0 = r0 + 24218
                            char r0 = (char) r0     // Catch:{ all -> 0x061f }
                            int r3 = android.view.KeyEvent.keyCodeFromString(r13)     // Catch:{ all -> 0x061f }
                            int r3 = 2019 - r3
                            r6 = 0
                            byte r7 = (byte) r6     // Catch:{ all -> 0x061f }
                            byte r8 = (byte) r7     // Catch:{ all -> 0x061f }
                            byte r9 = (byte) r8     // Catch:{ all -> 0x061f }
                            java.lang.Object[] r10 = new java.lang.Object[r12]     // Catch:{ all -> 0x061f }
                            i(r7, r8, r9, r10)     // Catch:{ all -> 0x061f }
                            r7 = r10[r6]     // Catch:{ all -> 0x061f }
                            r30 = r7
                            java.lang.String r30 = (java.lang.String) r30     // Catch:{ all -> 0x061f }
                            java.lang.Class[] r7 = new java.lang.Class[r12]     // Catch:{ all -> 0x061f }
                            java.lang.Class<java.lang.String> r8 = java.lang.String.class
                            r7[r6] = r8     // Catch:{ all -> 0x061f }
                            r28 = -277044774(0xffffffffef7ca1da, float:-7.818589E28)
                            r29 = 0
                            r26 = r0
                            r27 = r3
                            r31 = r7
                            java.lang.Object r0 = com.facetec.sdk.jf.c(r25, r26, r27, r28, r29, r30, r31)     // Catch:{ all -> 0x061f }
                            goto L_0x0622
                        L_0x061f:
                            r0 = move-exception
                            goto L_0x06e9
                        L_0x0622:
                            java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x061f }
                            r3 = 0
                            java.lang.Object r0 = r0.invoke(r3, r4)     // Catch:{ all -> 0x061f }
                            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x061f }
                            long r3 = r0.longValue()     // Catch:{ all -> 0x061f }
                            r0 = 730354407(0x2b8852e7, float:9.686391E-13)
                            long r6 = (long) r0
                            int r0 = android.os.Process.myUid()     // Catch:{ Exception -> 0x06e7 }
                            r8 = 69
                            long r8 = (long) r8     // Catch:{ Exception -> 0x06e7 }
                            long r8 = r8 * r6
                            r10 = -67
                            long r10 = (long) r10     // Catch:{ Exception -> 0x06e7 }
                            long r10 = r10 * r3
                            long r10 = r10 + r8
                            r8 = -68
                            long r8 = (long) r8     // Catch:{ Exception -> 0x06e7 }
                            r13 = -1
                            long r13 = (long) r13     // Catch:{ Exception -> 0x06e7 }
                            long r15 = r6 ^ r13
                            long r18 = r3 ^ r13
                            long r20 = r15 | r18
                            long r0 = (long) r0     // Catch:{ Exception -> 0x06e7 }
                            long r25 = r0 ^ r13
                            long r20 = r20 | r25
                            long r20 = r20 ^ r13
                            long r6 = r6 | r3
                            long r6 = r6 ^ r13
                            long r6 = r20 | r6
                            long r0 = r0 | r3
                            long r0 = r0 ^ r13
                            long r0 = r0 | r6
                            long r0 = r0 * r8
                            long r0 = r0 + r10
                            long r6 = r15 | r25
                            long r3 = r3 | r6
                            long r3 = r3 ^ r13
                            long r8 = r8 * r3
                            long r8 = r8 + r0
                            r0 = 68
                            long r0 = (long) r0     // Catch:{ Exception -> 0x06e7 }
                            long r3 = r18 | r25
                            long r3 = r3 ^ r13
                            long r3 = r3 | r15
                            long r0 = r0 * r3
                            long r0 = r0 + r8
                            r3 = -1474407047(0xffffffffa81e5579, float:-8.789296E-15)
                            long r3 = (long) r3     // Catch:{ Exception -> 0x06e7 }
                            long r0 = r0 + r3
                            r3 = 32
                            long r3 = r0 >> r3
                            int r4 = (int) r3     // Catch:{ Exception -> 0x06e7 }
                            java.lang.Runtime r3 = java.lang.Runtime.getRuntime()     // Catch:{ Exception -> 0x06e7 }
                            long r6 = r3.totalMemory()     // Catch:{ Exception -> 0x06e7 }
                            int r3 = (int) r6
                            int r3 = ~r3
                            r6 = 444595783(0x1a7ffe47, float:5.2938168E-23)
                            r6 = r6 | r3
                            int r6 = ~r6
                            r7 = -1881822195(0xffffffff8fd5ac0d, float:-2.1069693E-29)
                            r6 = r6 | r7
                            int r6 = r6 * -933
                            r8 = -152262584(0xfffffffff6eca848, float:-2.3999906E33)
                            int r6 = r6 + r8
                            r3 = r3 | r7
                            int r3 = ~r3
                            r7 = 271209026(0x102a5242, float:3.3589958E-29)
                            r3 = r3 | r7
                            r7 = 933(0x3a5, float:1.307E-42)
                            r8 = -1438912967(0xffffffffaa3bee39, float:-1.6691587E-13)
                            int r3 = android.support.v4.media.session.h.k(r3, r7, r6, r8)
                            r3 = r3 & r4
                            int r1 = (int) r0
                            r0 = 816735365(0x30ae6485, float:1.2688736E-9)
                            r0 = r0 | r33
                            int r0 = ~r0
                            r4 = 1224802640(0x49010150, float:528405.0)
                            r4 = r4 | r0
                            int r4 = r4 * -814
                            r6 = 1220675871(0x48c2091f, float:397384.97)
                            int r4 = r4 + r6
                            r6 = -2041005521(0xffffffff8658ba2f, float:-4.076187E-35)
                            r6 = r6 | r5
                            int r6 = ~r6
                            r7 = 532485(0x82005, float:7.4617E-40)
                            r6 = r6 | r7
                            r0 = r0 | r6
                            int r0 = r0 * 407
                            int r0 = r0 + r4
                            r4 = -816735366(0xffffffffcf519b7a, float:-3.51662746E9)
                            r4 = r4 | r33
                            int r4 = ~r4
                            r4 = r4 | r7
                            r6 = 2041005520(0x79a745d0, float:1.0856619E35)
                            r6 = r6 | r33
                            int r6 = ~r6
                            r4 = r4 | r6
                            int r4 = r4 * 407
                            int r4 = r4 + r0
                            r0 = r1 & r4
                            r0 = r0 | r3
                            if (r0 != r12) goto L_0x06d9
                            r0 = 1
                            goto L_0x0832
                        L_0x06d9:
                            int r0 = f11612h
                            r1 = r0 & 41
                            r0 = r0 | 41
                            int r1 = r1 + r0
                            int r1 = r1 % 128
                            f11609b = r1
                        L_0x06e4:
                            r0 = 0
                            goto L_0x0832
                        L_0x06e7:
                            goto L_0x06e4
                        L_0x06e9:
                            java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x06e7 }
                            if (r1 == 0) goto L_0x06f0
                            throw r1     // Catch:{ Exception -> 0x06e7 }
                        L_0x06f0:
                            throw r0     // Catch:{ Exception -> 0x06e7 }
                        L_0x06f1:
                            int r0 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ Exception -> 0x06e7 }
                            r1 = 16
                            int r0 = r0 >> r1
                            int r0 = -r0
                            int r1 = com.facetec.sdk.qf.c()     // Catch:{ Exception -> 0x06e7 }
                            int r3 = r0 * 367
                            r4 = 42939(0xa7bb, float:6.017E-41)
                            int r3 = r3 + r4
                            r4 = r0 ^ 117(0x75, float:1.64E-43)
                            r6 = r0 & 117(0x75, float:1.64E-43)
                            r4 = r4 | r6
                            int r4 = r4 * -366
                            int r4 = ~r4     // Catch:{ Exception -> 0x06e7 }
                            int r3 = r3 - r4
                            int r3 = r3 - r12
                            r4 = -118(0xffffffffffffff8a, float:NaN)
                            r6 = r4 ^ r1
                            r7 = r4 & r1
                            r6 = r6 | r7
                            int r6 = ~r6     // Catch:{ Exception -> 0x06e7 }
                            r7 = r0 ^ r6
                            r6 = r6 & r0
                            r6 = r6 | r7
                            int r6 = r6 * -366
                            int r6 = -r6
                            int r6 = -r6
                            r7 = r3 ^ r6
                            r3 = r3 & r6
                            int r3 = r3 << r12
                            int r7 = r7 + r3
                            int r3 = ~r0     // Catch:{ Exception -> 0x06e7 }
                            r6 = r3 ^ 117(0x75, float:1.64E-43)
                            r3 = r3 & 117(0x75, float:1.64E-43)
                            r3 = r3 | r6
                            int r3 = ~r3     // Catch:{ Exception -> 0x06e7 }
                            r6 = r4 ^ r0
                            r0 = r0 & r4
                            r0 = r0 | r6
                            r4 = r0 ^ r1
                            r0 = r0 & r1
                            r0 = r0 | r4
                            int r0 = ~r0     // Catch:{ Exception -> 0x06e7 }
                            r1 = r3 ^ r0
                            r0 = r0 & r3
                            r0 = r0 | r1
                            int r0 = r0 * 366
                            int r0 = -r0
                            int r0 = -r0
                            r1 = r7 ^ r0
                            r0 = r0 & r7
                            int r0 = r0 << r12
                            int r1 = r1 + r0
                            byte r0 = (byte) r1     // Catch:{ Exception -> 0x06e7 }
                            r1 = 0
                            r3 = 0
                            float r4 = android.util.TypedValue.complexToFraction(r3, r1, r1)     // Catch:{ Exception -> 0x06e7 }
                            int r3 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
                            int r3 = -r3
                            int r4 = r3 * -519
                            r6 = r4 | 6773(0x1a75, float:9.491E-42)
                            int r6 = r6 << r12
                            r4 = r4 ^ 6773(0x1a75, float:9.491E-42)
                            int r6 = r6 - r4
                            int r4 = ~r3     // Catch:{ Exception -> 0x06e7 }
                            r7 = -14
                            r8 = r4 ^ -14
                            r4 = r4 & r7
                            r4 = r4 | r8
                            r7 = r4 ^ r5
                            r4 = r4 & r5
                            r4 = r4 | r7
                            int r4 = ~r4     // Catch:{ Exception -> 0x06e7 }
                            r7 = r33 ^ 13
                            r8 = r33 & 13
                            r7 = r7 | r8
                            int r7 = ~r7     // Catch:{ Exception -> 0x06e7 }
                            r8 = r4 ^ r7
                            r4 = r4 & r7
                            r4 = r4 | r8
                            int r4 = r4 * 520
                            r7 = r6 & r4
                            r4 = r4 | r6
                            int r7 = r7 + r4
                            r4 = -14
                            r6 = r4 | r5
                            int r4 = ~r6     // Catch:{ Exception -> 0x06e7 }
                            r6 = r3 ^ r33
                            r8 = r3 & r33
                            r6 = r6 | r8
                            int r8 = ~r6     // Catch:{ Exception -> 0x06e7 }
                            r9 = r4 ^ r8
                            r4 = r4 & r8
                            r4 = r4 | r9
                            int r4 = r4 * -1040
                            int r4 = ~r4     // Catch:{ Exception -> 0x06e7 }
                            int r7 = r7 - r4
                            int r7 = r7 - r12
                            int r4 = ~r3     // Catch:{ Exception -> 0x06e7 }
                            r4 = r4 | r5
                            int r4 = ~r4     // Catch:{ Exception -> 0x06e7 }
                            r8 = -14
                            r3 = r3 | r8
                            int r3 = ~r3     // Catch:{ Exception -> 0x06e7 }
                            r8 = r4 ^ r3
                            r3 = r3 & r4
                            r3 = r3 | r8
                            int r4 = ~r6     // Catch:{ Exception -> 0x06e7 }
                            r6 = r3 ^ r4
                            r3 = r3 & r4
                            r3 = r3 | r6
                            int r3 = r3 * 520
                            int r3 = -r3
                            int r3 = -r3
                            int r3 = ~r3     // Catch:{ Exception -> 0x06e7 }
                            int r7 = r7 - r3
                            int r7 = r7 - r12
                            java.lang.String r3 = "\u0006\u0012#\u001b!\u0004\u0005\r\u0010\u000b\u0002\u001b㙴"
                            java.lang.Object[] r4 = new java.lang.Object[r12]     // Catch:{ Exception -> 0x06e7 }
                            g(r0, r7, r3, r4)     // Catch:{ Exception -> 0x06e7 }
                            r3 = 0
                            r0 = r4[r3]     // Catch:{ Exception -> 0x06e7 }
                            java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x06e7 }
                            java.lang.Object[] r4 = new java.lang.Object[r12]     // Catch:{ all -> 0x07f7 }
                            r4[r3] = r0     // Catch:{ all -> 0x07f7 }
                            r0 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x07f7 }
                            if (r0 != 0) goto L_0x07f9
                            int r0 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x07f7 }
                            r6 = 16
                            int r0 = r0 >> r6
                            int r25 = r0 + 24
                            float r0 = android.util.TypedValue.complexToFraction(r3, r1, r1)     // Catch:{ all -> 0x07f7 }
                            r3 = 52382(0xcc9e, float:7.3403E-41)
                            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                            int r3 = r3 - r0
                            char r0 = (char) r3     // Catch:{ all -> 0x07f7 }
                            int r1 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x07f7 }
                            int r1 = r1 >> r6
                            int r1 = 1923 - r1
                            byte[] r3 = $$a     // Catch:{ all -> 0x07f7 }
                            int r3 = r3.length     // Catch:{ all -> 0x07f7 }
                            byte r3 = (byte) r3     // Catch:{ all -> 0x07f7 }
                            r6 = 4
                            int r7 = r3 + -4
                            byte r6 = (byte) r7     // Catch:{ all -> 0x07f7 }
                            byte r7 = (byte) r6     // Catch:{ all -> 0x07f7 }
                            java.lang.Object[] r8 = new java.lang.Object[r12]     // Catch:{ all -> 0x07f7 }
                            i(r3, r6, r7, r8)     // Catch:{ all -> 0x07f7 }
                            r3 = 0
                            r6 = r8[r3]     // Catch:{ all -> 0x07f7 }
                            r30 = r6
                            java.lang.String r30 = (java.lang.String) r30     // Catch:{ all -> 0x07f7 }
                            java.lang.Class[] r6 = new java.lang.Class[r12]     // Catch:{ all -> 0x07f7 }
                            java.lang.Class<java.lang.String> r7 = java.lang.String.class
                            r6[r3] = r7     // Catch:{ all -> 0x07f7 }
                            r28 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                            r29 = 0
                            r26 = r0
                            r27 = r1
                            r31 = r6
                            java.lang.Object r0 = com.facetec.sdk.jf.c(r25, r26, r27, r28, r29, r30, r31)     // Catch:{ all -> 0x07f7 }
                            goto L_0x07f9
                        L_0x07f7:
                            r0 = move-exception
                            goto L_0x082a
                        L_0x07f9:
                            java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x07f7 }
                            r1 = 0
                            java.lang.Object r0 = r0.invoke(r1, r4)     // Catch:{ all -> 0x07f7 }
                            long r3 = android.os.SystemClock.uptimeMillis()     // Catch:{ Exception -> 0x06e7 }
                            int r1 = (r3 > r19 ? 1 : (r3 == r19 ? 0 : -1))
                            int r1 = -r1
                            r3 = r1 & 8
                            r1 = r1 | 8
                            int r3 = r3 + r1
                            byte r1 = (byte) r3     // Catch:{ Exception -> 0x06e7 }
                            r3 = 0
                            int r4 = android.view.View.MeasureSpec.getSize(r3)     // Catch:{ Exception -> 0x06e7 }
                            int r3 = -r4
                            int r3 = -r3
                            r4 = r3 | 1
                            int r4 = r4 << r12
                            r3 = r3 ^ r12
                            int r4 = r4 - r3
                            java.lang.String r3 = "㖲"
                            java.lang.Object[] r6 = new java.lang.Object[r12]     // Catch:{ Exception -> 0x06e7 }
                            g(r1, r4, r3, r6)     // Catch:{ Exception -> 0x06e7 }
                            r1 = 0
                            r3 = r6[r1]     // Catch:{ Exception -> 0x06e7 }
                            java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x06e7 }
                            boolean r0 = r0.equals(r3)     // Catch:{ Exception -> 0x06e7 }
                            goto L_0x0832
                        L_0x082a:
                            java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x06e7 }
                            if (r1 == 0) goto L_0x0831
                            throw r1     // Catch:{ Exception -> 0x06e7 }
                        L_0x0831:
                            throw r0     // Catch:{ Exception -> 0x06e7 }
                        L_0x0832:
                            if (r0 == 0) goto L_0x0837
                            r0 = 65
                            goto L_0x0839
                        L_0x0837:
                            r0 = 42
                        L_0x0839:
                            r1 = 42
                            if (r0 == r1) goto L_0x08b2
                            int r0 = f11612h
                            int r0 = r0 + 71
                            int r0 = r0 % 128
                            f11609b = r0
                            r0 = r33 & -11
                            r1 = r5 & 10
                            r0 = r0 | r1
                            r1 = 4
                            java.lang.Object[] r1 = new java.lang.Object[r1]
                            int[] r3 = new int[r12]
                            r4 = 0
                            r1[r4] = r3
                            int[] r3 = new int[r12]
                            r5 = 2
                            r1[r5] = r3
                            int[] r5 = new int[r12]
                            r6 = 3
                            r1[r6] = r5
                            int[] r5 = (int[]) r5
                            r5[r4] = r33
                            int[] r3 = (int[]) r3
                            r3[r4] = r0
                            r3 = 0
                            r1[r12] = r3
                            int r0 = android.os.Process.myTid()
                            r3 = -1016582817(0xffffffffc3682d5f, float:-232.17723)
                            r4 = r3 | r0
                            int r4 = ~r4
                            r5 = -1017118390(0xffffffffc360014a, float:-224.00504)
                            r4 = r4 | r5
                            int r4 = r4 * -502
                            r5 = -845687641(0xffffffffcd97d4a7, float:-3.18412E8)
                            int r4 = r4 + r5
                            int r5 = ~r0
                            r6 = -680612481(0xffffffffd76ead7f, float:-2.62428927E14)
                            r5 = r5 | r6
                            int r5 = ~r5
                            int r5 = r5 * -502
                            int r5 = r5 + r4
                            r4 = -336505910(0xffffffffebf153ca, float:-5.834936E26)
                            r0 = r0 | r4
                            int r0 = ~r0
                            r0 = r0 | r3
                            r3 = 502(0x1f6, float:7.03E-43)
                            r4 = 16
                            int r0 = android.support.v4.media.session.h.k(r0, r3, r5, r4)
                            int r0 = -r0
                            int r0 = -r0
                            r3 = r2 | r0
                            int r3 = r3 << r12
                            r0 = r0 ^ r2
                            int r3 = r3 - r0
                            int r0 = r3 << 13
                            r2 = r3 & r0
                            int r2 = ~r2
                            r0 = r0 | r3
                            r0 = r0 & r2
                            int r2 = r0 >>> 17
                            r0 = r0 ^ r2
                            int r2 = r0 << 5
                            r3 = r0 & r2
                            int r3 = ~r3
                            r0 = r0 | r2
                            r0 = r0 & r3
                            r3 = 0
                            r2 = r1[r3]
                            int[] r2 = (int[]) r2
                            r2[r3] = r0
                            return r1
                        L_0x08b2:
                            r3 = 0
                            r1 = 4
                            java.lang.Object[] r0 = new java.lang.Object[r1]
                            int[] r1 = new int[r12]
                            r0[r3] = r1
                            int[] r1 = new int[r12]
                            r4 = 2
                            r0[r4] = r1
                            int[] r4 = new int[r12]
                            r6 = 3
                            r0[r6] = r4
                            int[] r4 = (int[]) r4
                            r4[r3] = r33
                            int[] r1 = (int[]) r1
                            r1[r3] = r33
                            r1 = 0
                            r0[r12] = r1
                            r1 = -675295750(0xffffffffd7bfcdfa, float:-4.21782767E14)
                            r1 = r33 | r1
                            int r1 = r1 * -676
                            r3 = -1195600415(0xffffffffb8bc95e1, float:-8.992456E-5)
                            int r1 = r1 + r3
                            r3 = 398281904(0x17bd4cb0, float:1.2233197E-24)
                            r3 = r3 | r5
                            int r3 = ~r3
                            r4 = 675295749(0x28403205, float:1.0668987E-14)
                            r3 = r3 | r4
                            int r3 = r3 * 676
                            int r3 = r3 + r1
                            r1 = -954806822(0xffffffffc716cdda, float:-38605.85)
                            r1 = r1 | r5
                            int r1 = ~r1
                            r4 = 279511072(0x10a90020, float:6.665894E-29)
                            r1 = r1 | r4
                            r4 = 1073577653(0x3ffd7eb5, float:1.9804293)
                            r4 = r4 | r33
                            int r4 = ~r4
                            r1 = r1 | r4
                            int r1 = r1 * 676
                            int r1 = r1 + r3
                            int r3 = com.facetec.sdk.eb.e()
                            int r4 = r1 * -167
                            int r5 = r2 * -167
                            int r5 = -r5
                            int r5 = -r5
                            int r5 = ~r5
                            int r4 = r4 - r5
                            int r4 = r4 - r12
                            int r5 = ~r1
                            int r6 = ~r2
                            r7 = r5 | r6
                            int r7 = ~r7
                            int r8 = ~r3
                            r9 = r6 ^ r8
                            r6 = r6 & r8
                            r6 = r6 | r9
                            int r6 = ~r6
                            r9 = r7 ^ r6
                            r6 = r6 & r7
                            r6 = r6 | r9
                            int r6 = r6 * 168
                            int r6 = ~r6
                            int r4 = r4 - r6
                            int r4 = r4 - r12
                            int r6 = ~r2
                            r7 = r5 ^ r6
                            r9 = r5 & r6
                            r7 = r7 | r9
                            r7 = r7 | r3
                            int r7 = ~r7
                            int r7 = r7 * 168
                            int r7 = r7 + r4
                            r4 = r5 ^ r8
                            r5 = r5 & r8
                            r4 = r4 | r5
                            int r4 = ~r4
                            int r5 = ~r1
                            r8 = r5 ^ r2
                            r2 = r2 & r5
                            r2 = r2 | r8
                            int r2 = ~r2
                            r5 = r4 ^ r2
                            r2 = r2 & r4
                            r2 = r2 | r5
                            r4 = r6 ^ r1
                            r1 = r1 & r6
                            r1 = r1 | r4
                            r4 = r1 ^ r3
                            r1 = r1 & r3
                            r1 = r1 | r4
                            int r1 = ~r1
                            r1 = r1 | r2
                            int r1 = r1 * 168
                            int r1 = r1 + r7
                            int r2 = r1 << 13
                            r3 = r1 & r2
                            int r3 = ~r3
                            r1 = r1 | r2
                            r1 = r1 & r3
                            int r2 = r1 >>> 17
                            r3 = r1 & r2
                            int r3 = ~r3
                            r1 = r1 | r2
                            r1 = r1 & r3
                            int r2 = r1 << 5
                            r1 = r1 ^ r2
                            r2 = 0
                            r3 = r0[r2]
                            int[] r3 = (int[]) r3
                            r3[r2] = r1
                            return r0
                        L_0x095a:
                            java.lang.Throwable r1 = r0.getCause()
                            if (r1 == 0) goto L_0x0961
                            throw r1
                        L_0x0961:
                            throw r0
                        L_0x0962:
                            r0 = move-exception
                            java.lang.Throwable r1 = r0.getCause()
                            if (r1 == 0) goto L_0x096a
                            throw r1
                        L_0x096a:
                            throw r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.gd.AnonymousClass26.AnonymousClass3.c(android.content.Context, int, int, int):java.lang.Object[]");
                    }

                    private static void g(byte b9, int i6, String str, Object[] objArr) {
                        Object obj;
                        int i9;
                        int i10 = i6;
                        Class<Object> cls = Object.class;
                        int i11 = 0;
                        if (str != null) {
                            $10 = ($11 + 63) % 128;
                            obj = str.toCharArray();
                        } else {
                            obj = str;
                        }
                        char[] cArr = (char[]) obj;
                        hc hcVar = new hc();
                        char[] cArr2 = f11611e;
                        if (cArr2 != null) {
                            int length = cArr2.length;
                            char[] cArr3 = new char[length];
                            int i12 = 0;
                            while (i12 < length) {
                                $10 = ($11 + 73) % 128;
                                try {
                                    Object[] objArr2 = new Object[1];
                                    objArr2[i11] = Integer.valueOf(cArr2[i12]);
                                    Object c9 = jf.c(-1292548554);
                                    if (c9 == null) {
                                        byte b10 = (byte) i11;
                                        byte b11 = (byte) b10;
                                        c9 = jf.c(KeyEvent.keyCodeFromString("") + 23, (char) ((SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 32491), 2041 - MotionEvent.axisFromString(""), 1651376664, false, $$e(b10, b11, (byte) b11), new Class[]{Integer.TYPE});
                                    }
                                    cArr3[i12] = ((Character) ((Method) c9).invoke((Object) null, objArr2)).charValue();
                                    i12++;
                                    i11 = 0;
                                } catch (Throwable th) {
                                    Throwable cause = th.getCause();
                                    if (cause != null) {
                                        throw cause;
                                    }
                                    throw th;
                                }
                            }
                            cArr2 = cArr3;
                        }
                        Object[] objArr3 = {Integer.valueOf(f11610c)};
                        Object c10 = jf.c(-1292548554);
                        if (c10 == null) {
                            byte b12 = (byte) 0;
                            byte b13 = (byte) b12;
                            c10 = jf.c(Color.rgb(0, 0, 0) + 16777239, (char) (32492 - (ViewConfiguration.getScrollBarSize() >> 8)), TextUtils.indexOf("", '0', 0, 0) + 2043, 1651376664, false, $$e(b12, b13, (byte) b13), new Class[]{Integer.TYPE});
                        }
                        char charValue = ((Character) ((Method) c10).invoke((Object) null, objArr3)).charValue();
                        char[] cArr4 = new char[i10];
                        if (i10 % 2 != 0) {
                            i9 = i10 - 1;
                            cArr4[i9] = (char) (cArr[i9] - b9);
                            $11 = ($10 + 11) % 128;
                        } else {
                            i9 = i10;
                        }
                        if (i9 > 1) {
                            int i13 = 0;
                            while (true) {
                                hcVar.f11792a = i13;
                                int i14 = hcVar.f11792a;
                                if (i14 >= i9) {
                                    break;
                                }
                                char c11 = cArr[i14];
                                hcVar.f11796e = c11;
                                char c12 = cArr[i14 + 1];
                                hcVar.f11795d = c12;
                                if (c11 == c12) {
                                    int i15 = $11 + 119;
                                    $10 = i15 % 128;
                                    if (i15 % 2 != 0) {
                                        cArr4[i14] = (char) (c11 - b9);
                                        cArr4[i14 >> 1] = (char) (c12 - b9);
                                    } else {
                                        cArr4[i14] = (char) (c11 - b9);
                                        cArr4[i14 + 1] = (char) (c12 - b9);
                                    }
                                } else {
                                    Object[] objArr4 = new Object[13];
                                    objArr4[12] = hcVar;
                                    objArr4[11] = Integer.valueOf(charValue);
                                    objArr4[10] = hcVar;
                                    objArr4[9] = hcVar;
                                    objArr4[8] = Integer.valueOf(charValue);
                                    objArr4[7] = hcVar;
                                    objArr4[6] = hcVar;
                                    objArr4[5] = Integer.valueOf(charValue);
                                    objArr4[4] = hcVar;
                                    objArr4[3] = hcVar;
                                    objArr4[2] = Integer.valueOf(charValue);
                                    objArr4[1] = hcVar;
                                    objArr4[0] = hcVar;
                                    Object c13 = jf.c(-732887385);
                                    if (c13 == null) {
                                        int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 24;
                                        int keyRepeatTimeout = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 24;
                                        Class cls2 = Integer.TYPE;
                                        c13 = jf.c(absoluteGravity, (char) (6433 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), keyRepeatTimeout, 80364169, false, "C", new Class[]{cls, cls, cls2, cls, cls, cls2, cls, cls, cls2, cls, cls, cls2, cls});
                                    }
                                    int intValue = ((Integer) ((Method) c13).invoke((Object) null, objArr4)).intValue();
                                    int i16 = hcVar.f11797h;
                                    if (intValue == i16) {
                                        Object[] objArr5 = new Object[11];
                                        objArr5[10] = hcVar;
                                        objArr5[9] = Integer.valueOf(charValue);
                                        objArr5[8] = hcVar;
                                        objArr5[7] = Integer.valueOf(charValue);
                                        objArr5[6] = Integer.valueOf(charValue);
                                        objArr5[5] = hcVar;
                                        objArr5[4] = hcVar;
                                        objArr5[3] = Integer.valueOf(charValue);
                                        objArr5[2] = Integer.valueOf(charValue);
                                        objArr5[1] = hcVar;
                                        objArr5[0] = hcVar;
                                        Object c14 = jf.c(-2060413198);
                                        if (c14 == null) {
                                            int i17 = 24 - (SystemClock.elapsedRealtimeNanos() > 0 ? 1 : (SystemClock.elapsedRealtimeNanos() == 0 ? 0 : -1));
                                            char c15 = (char) ((SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 61571);
                                            Class cls3 = Integer.TYPE;
                                            c14 = jf.c(i17, c15, (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 3372, 1437323996, false, "z", new Class[]{cls, cls, cls3, cls3, cls, cls, cls3, cls3, cls, cls3, cls});
                                        }
                                        int intValue2 = ((Integer) ((Method) c14).invoke((Object) null, objArr5)).intValue();
                                        int i18 = (hcVar.f11794c * charValue) + hcVar.f11797h;
                                        int i19 = hcVar.f11792a;
                                        cArr4[i19] = cArr2[intValue2];
                                        cArr4[i19 + 1] = cArr2[i18];
                                    } else {
                                        int i20 = hcVar.f11793b;
                                        int i21 = hcVar.f11794c;
                                        if (i20 == i21) {
                                            int i22 = ((hcVar.f11798i + charValue) - 1) % charValue;
                                            hcVar.f11798i = i22;
                                            int i23 = ((i16 + charValue) - 1) % charValue;
                                            hcVar.f11797h = i23;
                                            int i24 = (i21 * charValue) + i23;
                                            int i25 = hcVar.f11792a;
                                            cArr4[i25] = cArr2[(i20 * charValue) + i22];
                                            cArr4[i25 + 1] = cArr2[i24];
                                            $10 = ($11 + 125) % 128;
                                        } else {
                                            int i26 = (i20 * charValue) + i16;
                                            int i27 = (i21 * charValue) + hcVar.f11798i;
                                            int i28 = hcVar.f11792a;
                                            cArr4[i28] = cArr2[i26];
                                            cArr4[i28 + 1] = cArr2[i27];
                                        }
                                    }
                                }
                                i13 = hcVar.f11792a + 2;
                            }
                        }
                        for (int i29 = 0; i29 < i10; i29++) {
                            cArr4[i29] = (char) (cArr4[i29] ^ 13722);
                        }
                        objArr[0] = new String(cArr4);
                    }

                    /* JADX WARNING: Removed duplicated region for block: B:8:0x0028  */
                    /* Code decompiled incorrectly, please refer to instructions dump. */
                    private static void i(int r7, byte r8, byte r9, java.lang.Object[] r10) {
                        /*
                            int r8 = r8 * 3
                            int r8 = r8 + 4
                            int r7 = 101 - r7
                            int r9 = r9 * 2
                            int r9 = 1 - r9
                            byte[] r0 = $$a
                            byte[] r1 = new byte[r9]
                            r2 = 0
                            if (r0 != 0) goto L_0x0015
                            r7 = r8
                            r3 = r9
                            r4 = 0
                            goto L_0x002a
                        L_0x0015:
                            r3 = 0
                            r6 = r8
                            r8 = r7
                            r7 = r6
                        L_0x0019:
                            int r4 = r3 + 1
                            byte r5 = (byte) r8
                            r1[r3] = r5
                            if (r4 != r9) goto L_0x0028
                            java.lang.String r7 = new java.lang.String
                            r7.<init>(r1, r2)
                            r10[r2] = r7
                            return
                        L_0x0028:
                            byte r3 = r0[r7]
                        L_0x002a:
                            int r3 = -r3
                            int r8 = r8 + r3
                            int r7 = r7 + 1
                            r3 = r4
                            goto L_0x0019
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.gd.AnonymousClass26.AnonymousClass3.i(int, byte, byte, java.lang.Object[]):void");
                    }

                    public static void init$0() {
                        $$a = new byte[]{71, 100, 91, -53};
                        $$b = 230;
                    }

                    public static void init$1() {
                        $$c = new byte[]{58, -68, -98, -33};
                        $$d = 112;
                    }

                    public final void b(gr grVar, T1 t12) {
                        int i6 = f11612h + 97;
                        f11609b = i6 % 128;
                        if (i6 % 2 == 0) {
                            eyVar.b(grVar, t12);
                            f11609b = (f11612h + 123) % 128;
                            return;
                        }
                        eyVar.b(grVar, t12);
                        throw null;
                    }

                    public final T1 b(gm gmVar) {
                        T1 b9 = eyVar.b(gmVar);
                        if (b9 != null) {
                            f11612h = (f11609b + 71) % 128;
                            if (!d9.isInstance(b9)) {
                                StringBuilder sb = new StringBuilder("Expected a ");
                                sb.append(d9.getName());
                                sb.append(" but was ");
                                sb.append(b9.getClass().getName());
                                sb.append("; at path ");
                                sb.append(gmVar.q());
                                throw new ep(sb.toString());
                            }
                        }
                        f11612h = (f11609b + 91) % 128;
                        return b9;
                    }
                };
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("Factory[typeHierarchy=");
                sb.append(cls.getName());
                sb.append(",adapter=");
                sb.append(eyVar);
                sb.append("]");
                return sb.toString();
            }
        };
    }

    public static <TT> ex d(final Class<TT> cls, final ey<TT> eyVar) {
        return new ex() {

            /* renamed from: c  reason: collision with root package name */
            public static int f11597c;

            /* renamed from: d  reason: collision with root package name */
            public static int f11598d;

            public static int d() {
                int i6 = f11598d;
                int i9 = i6 % 9577900;
                f11598d = i6 + 1;
                if (i9 != 0) {
                    return f11597c;
                }
                int i10 = (int) Runtime.getRuntime().totalMemory();
                f11597c = i10;
                return i10;
            }

            public final <T> ey<T> a(ea eaVar, gj<T> gjVar) {
                if (gjVar.d() == cls) {
                    return eyVar;
                }
                return null;
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("Factory[type=");
                sb.append(cls.getName());
                sb.append(",adapter=");
                sb.append(eyVar);
                sb.append("]");
                return sb.toString();
            }
        };
    }

    public static final class a<T extends Enum<T>> extends ey<T> {

        /* renamed from: b  reason: collision with root package name */
        public static int f11651b;

        /* renamed from: e  reason: collision with root package name */
        public static int f11652e;

        /* renamed from: a  reason: collision with root package name */
        private final Map<String, T> f11653a = new HashMap();

        /* renamed from: c  reason: collision with root package name */
        private final Map<T, String> f11654c = new HashMap();

        /* renamed from: d  reason: collision with root package name */
        private final Map<String, T> f11655d = new HashMap();

        public a(final Class<T> cls) {
            try {
                for (Field field : (Field[]) AccessController.doPrivileged(new PrivilegedAction<Field[]>() {

                    /* renamed from: c  reason: collision with root package name */
                    public static int f11656c;

                    /* renamed from: e  reason: collision with root package name */
                    public static int f11657e;

                    public static int b() {
                        int i6 = f11656c;
                        int i9 = i6 % 6025099;
                        f11656c = i6 + 1;
                        if (i9 != 0) {
                            return f11657e;
                        }
                        int id2 = (int) Thread.currentThread().getId();
                        f11657e = id2;
                        return id2;
                    }

                    public final /* synthetic */ Object run() {
                        Field[] declaredFields = cls.getDeclaredFields();
                        ArrayList arrayList = new ArrayList(declaredFields.length);
                        for (Field field : declaredFields) {
                            if (field.isEnumConstant()) {
                                arrayList.add(field);
                            }
                        }
                        Field[] fieldArr = (Field[]) arrayList.toArray(new Field[0]);
                        AccessibleObject.setAccessible(fieldArr, true);
                        return fieldArr;
                    }
                })) {
                    Enum enumR = (Enum) field.get((Object) null);
                    String name = enumR.name();
                    String obj = enumR.toString();
                    ew ewVar = (ew) field.getAnnotation(ew.class);
                    if (ewVar != null) {
                        name = ewVar.c();
                        for (String put : ewVar.e()) {
                            this.f11655d.put(put, enumR);
                        }
                    }
                    this.f11655d.put(name, enumR);
                    this.f11653a.put(obj, enumR);
                    this.f11654c.put(enumR, name);
                }
            } catch (IllegalAccessException e9) {
                throw new AssertionError(e9);
            }
        }

        public static int a() {
            int i6 = f11651b;
            int i9 = i6 % 7082159;
            f11651b = i6 + 1;
            if (i9 != 0) {
                return f11652e;
            }
            int elapsedRealtime = (int) SystemClock.elapsedRealtime();
            f11652e = elapsedRealtime;
            return elapsedRealtime;
        }

        public final /* synthetic */ void b(gr grVar, Object obj) {
            String str;
            Enum enumR = (Enum) obj;
            if (enumR == null) {
                str = null;
            } else {
                str = this.f11654c.get(enumR);
            }
            grVar.b(str);
        }

        public final /* synthetic */ Object b(gm gmVar) {
            if (gmVar.h() == gi.NULL) {
                gmVar.m();
                return null;
            }
            String f9 = gmVar.f();
            Enum enumR = (Enum) this.f11655d.get(f9);
            return enumR == null ? (Enum) this.f11653a.get(f9) : enumR;
        }
    }

    public static <TT> ex d(final Class<TT> cls, final Class<TT> cls2, final ey<? super TT> eyVar) {
        return new ex() {

            /* renamed from: c  reason: collision with root package name */
            public static int f11592c;

            /* renamed from: e  reason: collision with root package name */
            public static int f11593e;

            public final <T> ey<T> a(ea eaVar, gj<T> gjVar) {
                Class<? super T> d9 = gjVar.d();
                if (d9 == cls || d9 == cls2) {
                    return eyVar;
                }
                return null;
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("Factory[type=");
                sb.append(cls2.getName());
                sb.append("+");
                sb.append(cls.getName());
                sb.append(",adapter=");
                sb.append(eyVar);
                sb.append("]");
                return sb.toString();
            }

            public static int a() {
                int i6 = f11592c;
                int i9 = i6 % 7342473;
                f11592c = i6 + 1;
                if (i9 != 0) {
                    return f11593e;
                }
                int id2 = (int) Thread.currentThread().getId();
                f11593e = id2;
                return id2;
            }
        };
    }
}
