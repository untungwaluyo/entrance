package s0;

import I.J;
import I.K;
import K.h;
import V.C0200j;
import android.app.Activity;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentContainerView;
import androidx.lifecycle.C0316o;
import androidx.lifecycle.b0;
import b3.B;
import d.b;
import d.y;
import f.g;
import id.masook.personal.kotabaru.R;
import io.sentry.C1219j1;
import io.sentry.android.replay.capture.c;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.j;
import m6.k;
import q4.C1613b;
import t0.C1739d;

/* renamed from: s0.E  reason: case insensitive filesystem */
public abstract class C1689E {

    /* renamed from: A  reason: collision with root package name */
    public g f22895A;

    /* renamed from: B  reason: collision with root package name */
    public g f22896B;

    /* renamed from: C  reason: collision with root package name */
    public ArrayDeque f22897C;

    /* renamed from: D  reason: collision with root package name */
    public boolean f22898D;

    /* renamed from: E  reason: collision with root package name */
    public boolean f22899E;

    /* renamed from: F  reason: collision with root package name */
    public boolean f22900F;

    /* renamed from: G  reason: collision with root package name */
    public boolean f22901G;

    /* renamed from: H  reason: collision with root package name */
    public boolean f22902H;

    /* renamed from: I  reason: collision with root package name */
    public ArrayList f22903I;

    /* renamed from: J  reason: collision with root package name */
    public ArrayList f22904J;

    /* renamed from: K  reason: collision with root package name */
    public ArrayList f22905K;

    /* renamed from: L  reason: collision with root package name */
    public C1692H f22906L;

    /* renamed from: M  reason: collision with root package name */
    public final c f22907M;

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f22908a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public boolean f22909b;

    /* renamed from: c  reason: collision with root package name */
    public final C1613b f22910c = new C1613b(3);

    /* renamed from: d  reason: collision with root package name */
    public ArrayList f22911d;

    /* renamed from: e  reason: collision with root package name */
    public ArrayList f22912e;

    /* renamed from: f  reason: collision with root package name */
    public final w f22913f = new w(this);

    /* renamed from: g  reason: collision with root package name */
    public y f22914g;

    /* renamed from: h  reason: collision with root package name */
    public final k f22915h = new k(this);

    /* renamed from: i  reason: collision with root package name */
    public final AtomicInteger f22916i = new AtomicInteger();
    public final Map j = Collections.synchronizedMap(new HashMap());

    /* renamed from: k  reason: collision with root package name */
    public final Map f22917k = Collections.synchronizedMap(new HashMap());

    /* renamed from: l  reason: collision with root package name */
    public final C1219j1 f22918l;

    /* renamed from: m  reason: collision with root package name */
    public final CopyOnWriteArrayList f22919m;

    /* renamed from: n  reason: collision with root package name */
    public final x f22920n;

    /* renamed from: o  reason: collision with root package name */
    public final x f22921o;

    /* renamed from: p  reason: collision with root package name */
    public final x f22922p;

    /* renamed from: q  reason: collision with root package name */
    public final x f22923q;

    /* renamed from: r  reason: collision with root package name */
    public final y f22924r;

    /* renamed from: s  reason: collision with root package name */
    public int f22925s;

    /* renamed from: t  reason: collision with root package name */
    public s f22926t;

    /* renamed from: u  reason: collision with root package name */
    public u f22927u;

    /* renamed from: v  reason: collision with root package name */
    public C1709q f22928v;

    /* renamed from: w  reason: collision with root package name */
    public C1709q f22929w;
    public final z x;

    /* renamed from: y  reason: collision with root package name */
    public final B f22930y;

    /* renamed from: z  reason: collision with root package name */
    public g f22931z;

    public C1689E() {
        Collections.synchronizedMap(new HashMap());
        this.f22918l = new C1219j1(this);
        this.f22919m = new CopyOnWriteArrayList();
        this.f22920n = new x(this, 0);
        this.f22921o = new x(this, 1);
        this.f22922p = new x(this, 2);
        this.f22923q = new x(this, 3);
        this.f22924r = new y(this);
        this.f22925s = -1;
        this.x = new z(this);
        this.f22930y = new B(28);
        this.f22897C = new ArrayDeque();
        this.f22907M = new c(this, 12);
    }

    public static boolean H(C1709q qVar) {
        if (qVar.f23072C && qVar.f23073D) {
            return true;
        }
        Iterator it = qVar.f23108u.f22910c.k().iterator();
        boolean z9 = false;
        while (it.hasNext()) {
            C1709q qVar2 = (C1709q) it.next();
            if (qVar2 != null) {
                z9 = H(qVar2);
                continue;
            }
            if (z9) {
                return true;
            }
        }
        return false;
    }

    public static boolean J(C1709q qVar) {
        if (qVar == null) {
            return true;
        }
        if (!qVar.f23073D || (qVar.f23106s != null && !J(qVar.f23109v))) {
            return false;
        }
        return true;
    }

    public static boolean K(C1709q qVar) {
        if (qVar == null) {
            return true;
        }
        C1689E e9 = qVar.f23106s;
        if (!qVar.equals(e9.f22929w) || !K(e9.f22928v)) {
            return false;
        }
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r20v0, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v33, resolved type: s0.q} */
    /* JADX WARNING: Code restructure failed: missing block: B:153:0x0350, code lost:
        r16 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:168:0x03e5, code lost:
        r12 = r12 + 1;
        r3 = r16;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void A(java.util.ArrayList r24, java.util.ArrayList r25, int r26, int r27) {
        /*
            r23 = this;
            r1 = r23
            r0 = r24
            r2 = r25
            r3 = r26
            r4 = r27
            java.lang.Object r5 = r0.get(r3)
            s0.a r5 = (s0.C1693a) r5
            boolean r5 = r5.f23002o
            java.util.ArrayList r6 = r1.f22905K
            if (r6 != 0) goto L_0x001e
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r1.f22905K = r6
            goto L_0x0021
        L_0x001e:
            r6.clear()
        L_0x0021:
            java.util.ArrayList r6 = r1.f22905K
            q4.b r7 = r1.f22910c
            java.util.List r8 = r7.l()
            r6.addAll(r8)
            s0.q r6 = r1.f22929w
            r9 = r3
            r10 = 0
        L_0x0030:
            r12 = 1
            if (r9 >= r4) goto L_0x0187
            java.lang.Object r14 = r0.get(r9)
            s0.a r14 = (s0.C1693a) r14
            java.lang.Object r15 = r2.get(r9)
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            boolean r15 = r15.booleanValue()
            if (r15 != 0) goto L_0x0138
            java.util.ArrayList r15 = r1.f22905K
            r8 = 0
        L_0x0048:
            java.util.ArrayList r13 = r14.f22989a
            int r11 = r13.size()
            if (r8 >= r11) goto L_0x0135
            java.lang.Object r11 = r13.get(r8)
            s0.L r11 = (s0.L) r11
            int r3 = r11.f22964a
            if (r3 == r12) goto L_0x0083
            r12 = 2
            if (r3 == r12) goto L_0x00a3
            r12 = 3
            if (r3 == r12) goto L_0x0088
            r12 = 6
            if (r3 == r12) goto L_0x0088
            r12 = 7
            if (r3 == r12) goto L_0x0083
            r12 = 8
            if (r3 == r12) goto L_0x006b
            goto L_0x007e
        L_0x006b:
            s0.L r3 = new s0.L
            r2 = 9
            r12 = 0
            r3.<init>(r2, r6, r12)
            r13.add(r8, r3)
            r2 = 1
            r11.f22966c = r2
            int r8 = r8 + 1
            s0.q r2 = r11.f22965b
            r6 = r2
        L_0x007e:
            r21 = r7
            r0 = 1
            goto L_0x0129
        L_0x0083:
            r21 = r7
            r0 = 1
            goto L_0x0124
        L_0x0088:
            s0.q r2 = r11.f22965b
            r15.remove(r2)
            s0.q r2 = r11.f22965b
            if (r2 != r6) goto L_0x007e
            s0.L r3 = new s0.L
            r6 = 9
            r3.<init>(r6, r2)
            r13.add(r8, r3)
            int r8 = r8 + 1
            r21 = r7
            r0 = 1
            r6 = 0
            goto L_0x0129
        L_0x00a3:
            s0.q r2 = r11.f22965b
            int r3 = r2.x
            int r12 = r15.size()
            r17 = 1
            int r12 = r12 + -1
            r19 = 0
        L_0x00b1:
            if (r12 < 0) goto L_0x0111
            java.lang.Object r20 = r15.get(r12)
            r21 = r7
            r7 = r20
            s0.q r7 = (s0.C1709q) r7
            int r0 = r7.x
            if (r0 != r3) goto L_0x0105
            if (r7 != r2) goto L_0x00c9
            r18 = r3
            r0 = 1
            r19 = 1
            goto L_0x0108
        L_0x00c9:
            if (r7 != r6) goto L_0x00dd
            s0.L r0 = new s0.L
            r18 = r3
            r3 = 9
            r6 = 0
            r0.<init>(r3, r7, r6)
            r13.add(r8, r0)
            int r8 = r8 + 1
            r0 = 0
            r6 = 0
            goto L_0x00e2
        L_0x00dd:
            r18 = r3
            r0 = 0
            r3 = 9
        L_0x00e2:
            s0.L r3 = new s0.L
            r22 = r6
            r6 = 3
            r3.<init>(r6, r7, r0)
            int r0 = r11.f22967d
            r3.f22967d = r0
            int r0 = r11.f22969f
            r3.f22969f = r0
            int r0 = r11.f22968e
            r3.f22968e = r0
            int r0 = r11.f22970g
            r3.f22970g = r0
            r13.add(r8, r3)
            r15.remove(r7)
            r0 = 1
            int r8 = r8 + r0
            r6 = r22
            goto L_0x0108
        L_0x0105:
            r18 = r3
            r0 = 1
        L_0x0108:
            int r12 = r12 + -1
            r0 = r24
            r3 = r18
            r7 = r21
            goto L_0x00b1
        L_0x0111:
            r21 = r7
            r0 = 1
            if (r19 == 0) goto L_0x011c
            r13.remove(r8)
            int r8 = r8 + -1
            goto L_0x0129
        L_0x011c:
            r11.f22964a = r0
            r11.f22966c = r0
            r15.add(r2)
            goto L_0x0129
        L_0x0124:
            s0.q r2 = r11.f22965b
            r15.add(r2)
        L_0x0129:
            int r8 = r8 + r0
            r0 = r24
            r2 = r25
            r3 = r26
            r7 = r21
            r12 = 1
            goto L_0x0048
        L_0x0135:
            r21 = r7
            goto L_0x0171
        L_0x0138:
            r21 = r7
            r0 = 1
            java.util.ArrayList r2 = r1.f22905K
            java.util.ArrayList r3 = r14.f22989a
            int r7 = r3.size()
            int r7 = r7 - r0
        L_0x0144:
            if (r7 < 0) goto L_0x0171
            java.lang.Object r8 = r3.get(r7)
            s0.L r8 = (s0.L) r8
            int r11 = r8.f22964a
            if (r11 == r0) goto L_0x0167
            r0 = 3
            if (r11 == r0) goto L_0x0161
            switch(r11) {
                case 6: goto L_0x0161;
                case 7: goto L_0x0168;
                case 8: goto L_0x015f;
                case 9: goto L_0x015c;
                case 10: goto L_0x0157;
                default: goto L_0x0156;
            }
        L_0x0156:
            goto L_0x016d
        L_0x0157:
            androidx.lifecycle.o r11 = r8.f22971h
            r8.f22972i = r11
            goto L_0x016d
        L_0x015c:
            s0.q r6 = r8.f22965b
            goto L_0x016d
        L_0x015f:
            r6 = 0
            goto L_0x016d
        L_0x0161:
            s0.q r8 = r8.f22965b
            r2.add(r8)
            goto L_0x016d
        L_0x0167:
            r0 = 3
        L_0x0168:
            s0.q r8 = r8.f22965b
            r2.remove(r8)
        L_0x016d:
            int r7 = r7 + -1
            r0 = 1
            goto L_0x0144
        L_0x0171:
            if (r10 != 0) goto L_0x017a
            boolean r0 = r14.f22995g
            if (r0 == 0) goto L_0x0178
            goto L_0x017a
        L_0x0178:
            r10 = 0
            goto L_0x017b
        L_0x017a:
            r10 = 1
        L_0x017b:
            int r9 = r9 + 1
            r0 = r24
            r2 = r25
            r3 = r26
            r7 = r21
            goto L_0x0030
        L_0x0187:
            r21 = r7
            java.util.ArrayList r0 = r1.f22905K
            r0.clear()
            if (r5 != 0) goto L_0x01cf
            int r0 = r1.f22925s
            r2 = 1
            if (r0 < r2) goto L_0x01cf
            r0 = r26
        L_0x0197:
            if (r0 >= r4) goto L_0x01cf
            r2 = r24
            java.lang.Object r3 = r2.get(r0)
            s0.a r3 = (s0.C1693a) r3
            java.util.ArrayList r3 = r3.f22989a
            java.util.Iterator r3 = r3.iterator()
        L_0x01a7:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L_0x01ca
            java.lang.Object r5 = r3.next()
            s0.L r5 = (s0.L) r5
            s0.q r5 = r5.f22965b
            if (r5 == 0) goto L_0x01c5
            s0.E r6 = r5.f23106s
            if (r6 == 0) goto L_0x01c5
            s0.K r5 = r1.f(r5)
            r6 = r21
            r6.n(r5)
            goto L_0x01c7
        L_0x01c5:
            r6 = r21
        L_0x01c7:
            r21 = r6
            goto L_0x01a7
        L_0x01ca:
            r6 = r21
            int r0 = r0 + 1
            goto L_0x0197
        L_0x01cf:
            r2 = r24
            r0 = r26
        L_0x01d3:
            r3 = -1
            if (r0 >= r4) goto L_0x03ef
            java.lang.Object r5 = r2.get(r0)
            s0.a r5 = (s0.C1693a) r5
            r6 = r25
            java.lang.Object r7 = r6.get(r0)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            java.lang.String r8 = "FragmentManager"
            java.lang.String r9 = "Unknown cmd: "
            if (r7 == 0) goto L_0x02f5
            r5.c(r3)
            java.util.ArrayList r3 = r5.f22989a
            int r7 = r3.size()
            r10 = 1
            int r7 = r7 - r10
        L_0x01f9:
            if (r7 < 0) goto L_0x02f2
            java.lang.Object r11 = r3.get(r7)
            s0.L r11 = (s0.L) r11
            s0.q r12 = r11.f22965b
            if (r12 == 0) goto L_0x0246
            s0.p r13 = r12.f23079J
            if (r13 != 0) goto L_0x020a
            goto L_0x0210
        L_0x020a:
            s0.p r13 = r12.k()
            r13.f23059a = r10
        L_0x0210:
            int r10 = r5.f22994f
            r13 = 8194(0x2002, float:1.1482E-41)
            r14 = 4097(0x1001, float:5.741E-42)
            if (r10 == r14) goto L_0x0230
            if (r10 == r13) goto L_0x022e
            r13 = 4100(0x1004, float:5.745E-42)
            r14 = 8197(0x2005, float:1.1486E-41)
            if (r10 == r14) goto L_0x0230
            r15 = 4099(0x1003, float:5.744E-42)
            if (r10 == r15) goto L_0x022b
            if (r10 == r13) goto L_0x0228
            r13 = 0
            goto L_0x0230
        L_0x0228:
            r13 = 8197(0x2005, float:1.1486E-41)
            goto L_0x0230
        L_0x022b:
            r13 = 4099(0x1003, float:5.744E-42)
            goto L_0x0230
        L_0x022e:
            r13 = 4097(0x1001, float:5.741E-42)
        L_0x0230:
            s0.p r10 = r12.f23079J
            if (r10 != 0) goto L_0x0237
            if (r13 != 0) goto L_0x0237
            goto L_0x023e
        L_0x0237:
            r12.k()
            s0.p r10 = r12.f23079J
            r10.f23064f = r13
        L_0x023e:
            r12.k()
            s0.p r10 = r12.f23079J
            r10.getClass()
        L_0x0246:
            int r10 = r11.f22964a
            s0.E r13 = r5.f23003p
            switch(r10) {
                case 1: goto L_0x02dc;
                case 2: goto L_0x024d;
                case 3: goto L_0x02cd;
                case 4: goto L_0x02a7;
                case 5: goto L_0x0294;
                case 6: goto L_0x0285;
                case 7: goto L_0x0272;
                case 8: goto L_0x026d;
                case 9: goto L_0x0269;
                case 10: goto L_0x0261;
                default: goto L_0x024d;
            }
        L_0x024d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r9)
            int r3 = r11.f22964a
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
        L_0x0261:
            androidx.lifecycle.o r10 = r11.f22971h
            r13.W(r12, r10)
        L_0x0266:
            r10 = 1
            goto L_0x02ee
        L_0x0269:
            r13.X(r12)
            goto L_0x0266
        L_0x026d:
            r10 = 0
            r13.X(r10)
            goto L_0x0266
        L_0x0272:
            int r10 = r11.f22967d
            int r14 = r11.f22968e
            int r15 = r11.f22969f
            int r11 = r11.f22970g
            r12.U(r10, r14, r15, r11)
            r10 = 1
            r13.V(r12, r10)
            r13.g(r12)
            goto L_0x0266
        L_0x0285:
            int r10 = r11.f22967d
            int r14 = r11.f22968e
            int r15 = r11.f22969f
            int r11 = r11.f22970g
            r12.U(r10, r14, r15, r11)
            r13.c(r12)
            goto L_0x0266
        L_0x0294:
            int r10 = r11.f22967d
            int r14 = r11.f22968e
            int r15 = r11.f22969f
            int r11 = r11.f22970g
            r12.U(r10, r14, r15, r11)
            r10 = 1
            r13.V(r12, r10)
            r13.G(r12)
            goto L_0x0266
        L_0x02a7:
            int r10 = r11.f22967d
            int r14 = r11.f22968e
            int r15 = r11.f22969f
            int r11 = r11.f22970g
            r12.U(r10, r14, r15, r11)
            r13.getClass()
            r10 = 2
            boolean r11 = android.util.Log.isLoggable(r8, r10)
            if (r11 == 0) goto L_0x02bf
            java.util.Objects.toString(r12)
        L_0x02bf:
            boolean r10 = r12.f23112z
            if (r10 == 0) goto L_0x0266
            r10 = 0
            r12.f23112z = r10
            boolean r10 = r12.f23080K
            r11 = 1
            r10 = r10 ^ r11
            r12.f23080K = r10
            goto L_0x0266
        L_0x02cd:
            int r10 = r11.f22967d
            int r14 = r11.f22968e
            int r15 = r11.f22969f
            int r11 = r11.f22970g
            r12.U(r10, r14, r15, r11)
            r13.a(r12)
            goto L_0x0266
        L_0x02dc:
            int r10 = r11.f22967d
            int r14 = r11.f22968e
            int r15 = r11.f22969f
            int r11 = r11.f22970g
            r12.U(r10, r14, r15, r11)
            r10 = 1
            r13.V(r12, r10)
            r13.Q(r12)
        L_0x02ee:
            int r7 = r7 + -1
            goto L_0x01f9
        L_0x02f2:
            r10 = 0
            goto L_0x03eb
        L_0x02f5:
            r10 = 1
            r5.c(r10)
            java.util.ArrayList r3 = r5.f22989a
            int r7 = r3.size()
            r12 = 0
        L_0x0300:
            if (r12 >= r7) goto L_0x02f2
            java.lang.Object r10 = r3.get(r12)
            s0.L r10 = (s0.L) r10
            s0.q r11 = r10.f22965b
            if (r11 == 0) goto L_0x0330
            s0.p r13 = r11.f23079J
            if (r13 != 0) goto L_0x0311
            goto L_0x0318
        L_0x0311:
            s0.p r13 = r11.k()
            r14 = 0
            r13.f23059a = r14
        L_0x0318:
            int r13 = r5.f22994f
            s0.p r14 = r11.f23079J
            if (r14 != 0) goto L_0x0321
            if (r13 != 0) goto L_0x0321
            goto L_0x0328
        L_0x0321:
            r11.k()
            s0.p r14 = r11.f23079J
            r14.f23064f = r13
        L_0x0328:
            r11.k()
            s0.p r13 = r11.f23079J
            r13.getClass()
        L_0x0330:
            int r13 = r10.f22964a
            s0.E r14 = r5.f23003p
            switch(r13) {
                case 1: goto L_0x03d1;
                case 2: goto L_0x0337;
                case 3: goto L_0x03c0;
                case 4: goto L_0x03ae;
                case 5: goto L_0x0386;
                case 6: goto L_0x0375;
                case 7: goto L_0x035f;
                case 8: goto L_0x035a;
                case 9: goto L_0x0355;
                case 10: goto L_0x034b;
                default: goto L_0x0337;
            }
        L_0x0337:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r9)
            int r3 = r10.f22964a
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
        L_0x034b:
            androidx.lifecycle.o r10 = r10.f22972i
            r14.W(r11, r10)
        L_0x0350:
            r16 = r3
        L_0x0352:
            r10 = 0
            goto L_0x03e5
        L_0x0355:
            r13 = 0
            r14.X(r13)
            goto L_0x0350
        L_0x035a:
            r13 = 0
            r14.X(r11)
            goto L_0x0350
        L_0x035f:
            r13 = 0
            int r15 = r10.f22967d
            int r13 = r10.f22968e
            r16 = r3
            int r3 = r10.f22969f
            int r10 = r10.f22970g
            r11.U(r15, r13, r3, r10)
            r3 = 0
            r14.V(r11, r3)
            r14.c(r11)
            goto L_0x0352
        L_0x0375:
            r16 = r3
            int r3 = r10.f22967d
            int r13 = r10.f22968e
            int r15 = r10.f22969f
            int r10 = r10.f22970g
            r11.U(r3, r13, r15, r10)
            r14.g(r11)
            goto L_0x0352
        L_0x0386:
            r16 = r3
            int r3 = r10.f22967d
            int r13 = r10.f22968e
            int r15 = r10.f22969f
            int r10 = r10.f22970g
            r11.U(r3, r13, r15, r10)
            r3 = 0
            r14.V(r11, r3)
            r13 = 2
            boolean r10 = android.util.Log.isLoggable(r8, r13)
            if (r10 == 0) goto L_0x03a1
            java.util.Objects.toString(r11)
        L_0x03a1:
            boolean r10 = r11.f23112z
            if (r10 == 0) goto L_0x0352
            r11.f23112z = r3
            boolean r3 = r11.f23080K
            r10 = 1
            r3 = r3 ^ r10
            r11.f23080K = r3
            goto L_0x0352
        L_0x03ae:
            r16 = r3
            r13 = 2
            int r3 = r10.f22967d
            int r15 = r10.f22968e
            int r13 = r10.f22969f
            int r10 = r10.f22970g
            r11.U(r3, r15, r13, r10)
            r14.G(r11)
            goto L_0x0352
        L_0x03c0:
            r16 = r3
            int r3 = r10.f22967d
            int r13 = r10.f22968e
            int r15 = r10.f22969f
            int r10 = r10.f22970g
            r11.U(r3, r13, r15, r10)
            r14.Q(r11)
            goto L_0x0352
        L_0x03d1:
            r16 = r3
            int r3 = r10.f22967d
            int r13 = r10.f22968e
            int r15 = r10.f22969f
            int r10 = r10.f22970g
            r11.U(r3, r13, r15, r10)
            r10 = 0
            r14.V(r11, r10)
            r14.a(r11)
        L_0x03e5:
            int r12 = r12 + 1
            r3 = r16
            goto L_0x0300
        L_0x03eb:
            int r0 = r0 + 1
            goto L_0x01d3
        L_0x03ef:
            r6 = r25
            int r0 = r4 + -1
            java.lang.Object r0 = r6.get(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r5 = r26
        L_0x03ff:
            if (r5 >= r4) goto L_0x044a
            java.lang.Object r7 = r2.get(r5)
            s0.a r7 = (s0.C1693a) r7
            if (r0 == 0) goto L_0x0429
            java.util.ArrayList r8 = r7.f22989a
            int r8 = r8.size()
            r9 = 1
            int r8 = r8 - r9
        L_0x0411:
            if (r8 < 0) goto L_0x0447
            java.util.ArrayList r9 = r7.f22989a
            java.lang.Object r9 = r9.get(r8)
            s0.L r9 = (s0.L) r9
            s0.q r9 = r9.f22965b
            if (r9 == 0) goto L_0x0426
            s0.K r9 = r1.f(r9)
            r9.k()
        L_0x0426:
            int r8 = r8 + -1
            goto L_0x0411
        L_0x0429:
            java.util.ArrayList r7 = r7.f22989a
            java.util.Iterator r7 = r7.iterator()
        L_0x042f:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L_0x0447
            java.lang.Object r8 = r7.next()
            s0.L r8 = (s0.L) r8
            s0.q r8 = r8.f22965b
            if (r8 == 0) goto L_0x042f
            s0.K r8 = r1.f(r8)
            r8.k()
            goto L_0x042f
        L_0x0447:
            int r5 = r5 + 1
            goto L_0x03ff
        L_0x044a:
            int r5 = r1.f22925s
            r7 = 1
            r1.L(r5, r7)
            java.util.HashSet r5 = new java.util.HashSet
            r5.<init>()
            r7 = r26
        L_0x0457:
            if (r7 >= r4) goto L_0x0488
            java.lang.Object r8 = r2.get(r7)
            s0.a r8 = (s0.C1693a) r8
            java.util.ArrayList r8 = r8.f22989a
            java.util.Iterator r8 = r8.iterator()
        L_0x0465:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L_0x0485
            java.lang.Object r9 = r8.next()
            s0.L r9 = (s0.L) r9
            s0.q r9 = r9.f22965b
            if (r9 == 0) goto L_0x0465
            android.view.ViewGroup r9 = r9.f23075F
            if (r9 == 0) goto L_0x0465
            b3.B r10 = r23.F()
            s0.h r9 = s0.C1700h.f(r9, r10)
            r5.add(r9)
            goto L_0x0465
        L_0x0485:
            int r7 = r7 + 1
            goto L_0x0457
        L_0x0488:
            java.util.Iterator r5 = r5.iterator()
        L_0x048c:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L_0x04d7
            java.lang.Object r7 = r5.next()
            s0.h r7 = (s0.C1700h) r7
            r7.f23036d = r0
            java.util.ArrayList r8 = r7.f23034b
            monitor-enter(r8)
            r7.g()     // Catch:{ all -> 0x04cb }
            r9 = 0
            r7.f23037e = r9     // Catch:{ all -> 0x04cb }
            java.util.ArrayList r10 = r7.f23034b     // Catch:{ all -> 0x04cb }
            int r10 = r10.size()     // Catch:{ all -> 0x04cb }
            int r10 = r10 + -1
        L_0x04ab:
            if (r10 < 0) goto L_0x04d0
            java.util.ArrayList r11 = r7.f23034b     // Catch:{ all -> 0x04cb }
            java.lang.Object r11 = r11.get(r10)     // Catch:{ all -> 0x04cb }
            s0.P r11 = (s0.P) r11     // Catch:{ all -> 0x04cb }
            s0.q r12 = r11.f22983c     // Catch:{ all -> 0x04cb }
            android.view.View r12 = r12.f23076G     // Catch:{ all -> 0x04cb }
            int r12 = kotlin.jvm.internal.j.c(r12)     // Catch:{ all -> 0x04cb }
            int r13 = r11.f22981a     // Catch:{ all -> 0x04cb }
            r14 = 2
            if (r13 != r14) goto L_0x04cd
            if (r12 == r14) goto L_0x04cd
            s0.q r10 = r11.f22983c     // Catch:{ all -> 0x04cb }
            s0.p r10 = r10.f23079J     // Catch:{ all -> 0x04cb }
            r7.f23037e = r9     // Catch:{ all -> 0x04cb }
            goto L_0x04d0
        L_0x04cb:
            r0 = move-exception
            goto L_0x04d5
        L_0x04cd:
            int r10 = r10 + -1
            goto L_0x04ab
        L_0x04d0:
            monitor-exit(r8)     // Catch:{ all -> 0x04cb }
            r7.c()
            goto L_0x048c
        L_0x04d5:
            monitor-exit(r8)     // Catch:{ all -> 0x04cb }
            throw r0
        L_0x04d7:
            r0 = r26
        L_0x04d9:
            if (r0 >= r4) goto L_0x04f9
            java.lang.Object r5 = r2.get(r0)
            s0.a r5 = (s0.C1693a) r5
            java.lang.Object r7 = r6.get(r0)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L_0x04f3
            int r7 = r5.f23005r
            if (r7 < 0) goto L_0x04f3
            r5.f23005r = r3
        L_0x04f3:
            r5.getClass()
            int r0 = r0 + 1
            goto L_0x04d9
        L_0x04f9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.C1689E.A(java.util.ArrayList, java.util.ArrayList, int, int):void");
    }

    public final C1709q B(int i6) {
        C1613b bVar = this.f22910c;
        ArrayList arrayList = (ArrayList) bVar.f22361a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C1709q qVar = (C1709q) arrayList.get(size);
            if (qVar != null && qVar.f23110w == i6) {
                return qVar;
            }
        }
        for (K k2 : ((HashMap) bVar.f22362b).values()) {
            if (k2 != null) {
                C1709q qVar2 = k2.f22961c;
                if (qVar2.f23110w == i6) {
                    return qVar2;
                }
            }
        }
        return null;
    }

    public final C1709q C(String str) {
        C1613b bVar = this.f22910c;
        if (str != null) {
            ArrayList arrayList = (ArrayList) bVar.f22361a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                C1709q qVar = (C1709q) arrayList.get(size);
                if (qVar != null && str.equals(qVar.f23111y)) {
                    return qVar;
                }
            }
        }
        if (str != null) {
            for (K k2 : ((HashMap) bVar.f22362b).values()) {
                if (k2 != null) {
                    C1709q qVar2 = k2.f22961c;
                    if (str.equals(qVar2.f23111y)) {
                        return qVar2;
                    }
                }
            }
        } else {
            bVar.getClass();
        }
        return null;
    }

    public final ViewGroup D(C1709q qVar) {
        ViewGroup viewGroup = qVar.f23075F;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (qVar.x > 0 && this.f22927u.d()) {
            View c9 = this.f22927u.c(qVar.x);
            if (c9 instanceof ViewGroup) {
                return (ViewGroup) c9;
            }
        }
        return null;
    }

    public final z E() {
        C1709q qVar = this.f22928v;
        if (qVar != null) {
            return qVar.f23106s.E();
        }
        return this.x;
    }

    public final B F() {
        C1709q qVar = this.f22928v;
        if (qVar != null) {
            return qVar.f23106s.F();
        }
        return this.f22930y;
    }

    public final void G(C1709q qVar) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Objects.toString(qVar);
        }
        if (!qVar.f23112z) {
            qVar.f23112z = true;
            qVar.f23080K = true ^ qVar.f23080K;
            Y(qVar);
        }
    }

    public final boolean I() {
        C1709q qVar = this.f22928v;
        if (qVar == null) {
            return true;
        }
        if (!qVar.v() || !this.f22928v.p().I()) {
            return false;
        }
        return true;
    }

    public final void L(int i6, boolean z9) {
        HashMap hashMap;
        s sVar;
        if (this.f22926t == null && i6 != -1) {
            throw new IllegalStateException("No activity");
        } else if (z9 || i6 != this.f22925s) {
            this.f22925s = i6;
            C1613b bVar = this.f22910c;
            Iterator it = ((ArrayList) bVar.f22361a).iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                hashMap = (HashMap) bVar.f22362b;
                if (!hasNext) {
                    break;
                }
                K k2 = (K) hashMap.get(((C1709q) it.next()).f23094f);
                if (k2 != null) {
                    k2.k();
                }
            }
            for (K k5 : hashMap.values()) {
                if (k5 != null) {
                    k5.k();
                    C1709q qVar = k5.f22961c;
                    if (qVar.f23100m && !qVar.x()) {
                        bVar.o(k5);
                    }
                }
            }
            Z();
            if (this.f22898D && (sVar = this.f22926t) != null && this.f22925s == 7) {
                sVar.f23119e.invalidateOptionsMenu();
                this.f22898D = false;
            }
        }
    }

    public final void M() {
        if (this.f22926t != null) {
            this.f22899E = false;
            this.f22900F = false;
            this.f22906L.f22946g = false;
            for (C1709q qVar : this.f22910c.l()) {
                if (qVar != null) {
                    qVar.f23108u.M();
                }
            }
        }
    }

    public final boolean N() {
        return O(-1, 0);
    }

    public final boolean O(int i6, int i9) {
        y(false);
        x(true);
        C1709q qVar = this.f22929w;
        if (qVar != null && i6 < 0 && qVar.m().N()) {
            return true;
        }
        boolean P9 = P(this.f22903I, this.f22904J, i6, i9);
        if (P9) {
            this.f22909b = true;
            try {
                R(this.f22903I, this.f22904J);
            } finally {
                d();
            }
        }
        b0();
        u();
        ((HashMap) this.f22910c.f22362b).values().removeAll(Collections.singleton((Object) null));
        return P9;
    }

    public final boolean P(ArrayList arrayList, ArrayList arrayList2, int i6, int i9) {
        boolean z9;
        if ((i9 & 1) != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        ArrayList arrayList3 = this.f22911d;
        int i10 = -1;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            if (i6 < 0) {
                i10 = z9 ? 0 : this.f22911d.size() - 1;
            } else {
                int size = this.f22911d.size() - 1;
                while (size >= 0) {
                    C1693a aVar = (C1693a) this.f22911d.get(size);
                    if (i6 >= 0 && i6 == aVar.f23005r) {
                        break;
                    }
                    size--;
                }
                if (size >= 0) {
                    if (z9) {
                        while (size > 0) {
                            C1693a aVar2 = (C1693a) this.f22911d.get(size - 1);
                            if (i6 < 0 || i6 != aVar2.f23005r) {
                                break;
                            }
                            size--;
                        }
                    } else if (size != this.f22911d.size() - 1) {
                        size++;
                    }
                }
                i10 = size;
            }
        }
        if (i10 < 0) {
            return false;
        }
        for (int size2 = this.f22911d.size() - 1; size2 >= i10; size2--) {
            arrayList.add((C1693a) this.f22911d.remove(size2));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void Q(C1709q qVar) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Objects.toString(qVar);
        }
        boolean x9 = qVar.x();
        if (!qVar.f23070A || !x9) {
            C1613b bVar = this.f22910c;
            synchronized (((ArrayList) bVar.f22361a)) {
                ((ArrayList) bVar.f22361a).remove(qVar);
            }
            qVar.f23099l = false;
            if (H(qVar)) {
                this.f22898D = true;
            }
            qVar.f23100m = true;
            Y(qVar);
        }
    }

    public final void R(ArrayList arrayList, ArrayList arrayList2) {
        if (!arrayList.isEmpty()) {
            if (arrayList.size() == arrayList2.size()) {
                int size = arrayList.size();
                int i6 = 0;
                int i9 = 0;
                while (i6 < size) {
                    if (!((C1693a) arrayList.get(i6)).f23002o) {
                        if (i9 != i6) {
                            A(arrayList, arrayList2, i9, i6);
                        }
                        i9 = i6 + 1;
                        if (((Boolean) arrayList2.get(i6)).booleanValue()) {
                            while (i9 < size && ((Boolean) arrayList2.get(i9)).booleanValue() && !((C1693a) arrayList.get(i9)).f23002o) {
                                i9++;
                            }
                        }
                        A(arrayList, arrayList2, i6, i9);
                        i6 = i9 - 1;
                    }
                    i6++;
                }
                if (i9 != size) {
                    A(arrayList, arrayList2, i9, size);
                    return;
                }
                return;
            }
            throw new IllegalStateException("Internal error with the back stack records");
        }
    }

    /* JADX WARNING: type inference failed for: r13v1, types: [java.lang.Object, s0.L] */
    public final void S(Parcelable parcelable) {
        C1219j1 j1Var;
        boolean z9;
        K k2;
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3 = (Bundle) parcelable;
        for (String next : bundle3.keySet()) {
            if (next.startsWith("result_") && (bundle2 = bundle3.getBundle(next)) != null) {
                bundle2.setClassLoader(this.f22926t.f23116b.getClassLoader());
                this.f22917k.put(next.substring(7), bundle2);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (String next2 : bundle3.keySet()) {
            if (next2.startsWith("fragment_") && (bundle = bundle3.getBundle(next2)) != null) {
                bundle.setClassLoader(this.f22926t.f23116b.getClassLoader());
                arrayList.add((J) bundle.getParcelable("state"));
            }
        }
        C1613b bVar = this.f22910c;
        HashMap hashMap = (HashMap) bVar.f22363c;
        hashMap.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            J j5 = (J) it.next();
            hashMap.put(j5.f22948b, j5);
        }
        C1691G g5 = (C1691G) bundle3.getParcelable("state");
        if (g5 != null) {
            HashMap hashMap2 = (HashMap) bVar.f22362b;
            hashMap2.clear();
            Iterator it2 = g5.f22932a.iterator();
            while (true) {
                boolean hasNext = it2.hasNext();
                j1Var = this.f22918l;
                if (!hasNext) {
                    break;
                }
                J j9 = (J) ((HashMap) bVar.f22363c).remove((String) it2.next());
                if (j9 != null) {
                    C1709q qVar = (C1709q) this.f22906L.f22941b.get(j9.f22948b);
                    if (qVar != null) {
                        if (Log.isLoggable("FragmentManager", 2)) {
                            qVar.toString();
                        }
                        k2 = new K(j1Var, bVar, qVar, j9);
                    } else {
                        k2 = new K(this.f22918l, this.f22910c, this.f22926t.f23116b.getClassLoader(), E(), j9);
                    }
                    C1709q qVar2 = k2.f22961c;
                    qVar2.f23106s = this;
                    if (Log.isLoggable("FragmentManager", 2)) {
                        qVar2.toString();
                    }
                    k2.m(this.f22926t.f23116b.getClassLoader());
                    bVar.n(k2);
                    k2.f22963e = this.f22925s;
                }
            }
            C1692H h5 = this.f22906L;
            h5.getClass();
            Iterator it3 = new ArrayList(h5.f22941b.values()).iterator();
            while (it3.hasNext()) {
                C1709q qVar3 = (C1709q) it3.next();
                if (hashMap2.get(qVar3.f23094f) == null) {
                    if (Log.isLoggable("FragmentManager", 2)) {
                        qVar3.toString();
                        Objects.toString(g5.f22932a);
                    }
                    this.f22906L.f(qVar3);
                    qVar3.f23106s = this;
                    K k5 = new K(j1Var, bVar, qVar3);
                    k5.f22963e = 1;
                    k5.k();
                    qVar3.f23100m = true;
                    k5.k();
                }
            }
            ArrayList<String> arrayList2 = g5.f22933b;
            ((ArrayList) bVar.f22361a).clear();
            if (arrayList2 != null) {
                for (String str : arrayList2) {
                    C1709q f9 = bVar.f(str);
                    if (f9 != null) {
                        if (Log.isLoggable("FragmentManager", 2)) {
                            f9.toString();
                        }
                        bVar.b(f9);
                    } else {
                        throw new IllegalStateException(A1.c.k("No instantiated fragment for (", str, ")"));
                    }
                }
            }
            if (g5.f22934c != null) {
                this.f22911d = new ArrayList(g5.f22934c.length);
                int i6 = 0;
                while (true) {
                    C1694b[] bVarArr = g5.f22934c;
                    if (i6 >= bVarArr.length) {
                        break;
                    }
                    C1694b bVar2 = bVarArr[i6];
                    bVar2.getClass();
                    C1693a aVar = new C1693a(this);
                    int i9 = 0;
                    int i10 = 0;
                    while (true) {
                        int[] iArr = bVar2.f23006a;
                        if (i9 >= iArr.length) {
                            break;
                        }
                        ? obj = new Object();
                        int i11 = i9 + 1;
                        obj.f22964a = iArr[i9];
                        if (Log.isLoggable("FragmentManager", 2)) {
                            Objects.toString(aVar);
                            int i12 = iArr[i11];
                        }
                        obj.f22971h = C0316o.values()[bVar2.f23008c[i10]];
                        obj.f22972i = C0316o.values()[bVar2.f23009d[i10]];
                        int i13 = i9 + 2;
                        if (iArr[i11] != 0) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        obj.f22966c = z9;
                        int i14 = iArr[i13];
                        obj.f22967d = i14;
                        int i15 = iArr[i9 + 3];
                        obj.f22968e = i15;
                        int i16 = i9 + 5;
                        int i17 = iArr[i9 + 4];
                        obj.f22969f = i17;
                        i9 += 6;
                        int i18 = iArr[i16];
                        obj.f22970g = i18;
                        aVar.f22990b = i14;
                        aVar.f22991c = i15;
                        aVar.f22992d = i17;
                        aVar.f22993e = i18;
                        aVar.b(obj);
                        i10++;
                    }
                    aVar.f22994f = bVar2.f23010e;
                    aVar.f22996h = bVar2.f23011f;
                    aVar.f22995g = true;
                    aVar.f22997i = bVar2.f23013h;
                    aVar.j = bVar2.f23014i;
                    aVar.f22998k = bVar2.j;
                    aVar.f22999l = bVar2.f23015k;
                    aVar.f23000m = bVar2.f23016l;
                    aVar.f23001n = bVar2.f23017m;
                    aVar.f23002o = bVar2.f23018n;
                    aVar.f23005r = bVar2.f23012g;
                    int i19 = 0;
                    while (true) {
                        ArrayList arrayList3 = bVar2.f23007b;
                        if (i19 >= arrayList3.size()) {
                            break;
                        }
                        String str2 = (String) arrayList3.get(i19);
                        if (str2 != null) {
                            ((L) aVar.f22989a.get(i19)).f22965b = bVar.f(str2);
                        }
                        i19++;
                    }
                    aVar.c(1);
                    if (Log.isLoggable("FragmentManager", 2)) {
                        aVar.toString();
                        PrintWriter printWriter = new PrintWriter(new N());
                        aVar.f("  ", printWriter, false);
                        printWriter.close();
                    }
                    this.f22911d.add(aVar);
                    i6++;
                }
            } else {
                this.f22911d = null;
            }
            this.f22916i.set(g5.f22935d);
            String str3 = g5.f22936e;
            if (str3 != null) {
                C1709q f10 = bVar.f(str3);
                this.f22929w = f10;
                q(f10);
            }
            ArrayList arrayList4 = g5.f22937f;
            if (arrayList4 != null) {
                for (int i20 = 0; i20 < arrayList4.size(); i20++) {
                    this.j.put((String) arrayList4.get(i20), (C1695c) g5.f22938g.get(i20));
                }
            }
            this.f22897C = new ArrayDeque(g5.f22939h);
        }
    }

    /* JADX WARNING: type inference failed for: r1v17, types: [s0.G, android.os.Parcelable, java.lang.Object] */
    public final Bundle T() {
        int i6;
        ArrayList arrayList;
        C1694b[] bVarArr;
        int size;
        Bundle bundle = new Bundle();
        Iterator it = e().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C1700h hVar = (C1700h) it.next();
            if (hVar.f23037e) {
                Log.isLoggable("FragmentManager", 2);
                hVar.f23037e = false;
                hVar.c();
            }
        }
        Iterator it2 = e().iterator();
        while (it2.hasNext()) {
            ((C1700h) it2.next()).e();
        }
        y(true);
        this.f22899E = true;
        this.f22906L.f22946g = true;
        C1613b bVar = this.f22910c;
        bVar.getClass();
        HashMap hashMap = (HashMap) bVar.f22362b;
        ArrayList arrayList2 = new ArrayList(hashMap.size());
        Iterator it3 = hashMap.values().iterator();
        while (true) {
            Bundle bundle2 = null;
            if (!it3.hasNext()) {
                break;
            }
            K k2 = (K) it3.next();
            if (k2 != null) {
                C1709q qVar = k2.f22961c;
                J j5 = new J(qVar);
                if (qVar.f23089a <= -1 || j5.f22958m != null) {
                    j5.f22958m = qVar.f23090b;
                } else {
                    Bundle bundle3 = new Bundle();
                    qVar.J(bundle3);
                    qVar.f23086R.B(bundle3);
                    bundle3.putParcelable("android:support:fragments", qVar.f23108u.T());
                    k2.f22959a.y(false);
                    if (!bundle3.isEmpty()) {
                        bundle2 = bundle3;
                    }
                    if (qVar.f23076G != null) {
                        k2.o();
                    }
                    if (qVar.f23091c != null) {
                        if (bundle2 == null) {
                            bundle2 = new Bundle();
                        }
                        bundle2.putSparseParcelableArray("android:view_state", qVar.f23091c);
                    }
                    if (qVar.f23092d != null) {
                        if (bundle2 == null) {
                            bundle2 = new Bundle();
                        }
                        bundle2.putBundle("android:view_registry_state", qVar.f23092d);
                    }
                    if (!qVar.f23078I) {
                        if (bundle2 == null) {
                            bundle2 = new Bundle();
                        }
                        bundle2.putBoolean("android:user_visible_hint", qVar.f23078I);
                    }
                    j5.f22958m = bundle2;
                    if (qVar.f23097i != null) {
                        if (bundle2 == null) {
                            j5.f22958m = new Bundle();
                        }
                        j5.f22958m.putString("android:target_state", qVar.f23097i);
                        int i9 = qVar.j;
                        if (i9 != 0) {
                            j5.f22958m.putInt("android:target_req_state", i9);
                        }
                    }
                }
                J j9 = (J) ((HashMap) k2.f22960b.f22363c).put(qVar.f23094f, j5);
                C1709q qVar2 = k2.f22961c;
                arrayList2.add(qVar2.f23094f);
                if (Log.isLoggable("FragmentManager", 2)) {
                    qVar2.toString();
                    Objects.toString(qVar2.f23090b);
                }
            }
        }
        C1613b bVar2 = this.f22910c;
        bVar2.getClass();
        ArrayList arrayList3 = new ArrayList(((HashMap) bVar2.f22363c).values());
        if (arrayList3.isEmpty()) {
            Log.isLoggable("FragmentManager", 2);
        } else {
            C1613b bVar3 = this.f22910c;
            synchronized (((ArrayList) bVar3.f22361a)) {
                try {
                    if (((ArrayList) bVar3.f22361a).isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(((ArrayList) bVar3.f22361a).size());
                        Iterator it4 = ((ArrayList) bVar3.f22361a).iterator();
                        while (it4.hasNext()) {
                            C1709q qVar3 = (C1709q) it4.next();
                            arrayList.add(qVar3.f23094f);
                            if (Log.isLoggable("FragmentManager", 2)) {
                                qVar3.toString();
                            }
                        }
                    }
                } finally {
                    while (true) {
                    }
                }
            }
            ArrayList arrayList4 = this.f22911d;
            if (arrayList4 == null || (size = arrayList4.size()) <= 0) {
                bVarArr = null;
            } else {
                bVarArr = new C1694b[size];
                for (i6 = 0; i6 < size; i6++) {
                    bVarArr[i6] = new C1694b((C1693a) this.f22911d.get(i6));
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Objects.toString(this.f22911d.get(i6));
                    }
                }
            }
            ? obj = new Object();
            obj.f22936e = null;
            ArrayList arrayList5 = new ArrayList();
            obj.f22937f = arrayList5;
            ArrayList arrayList6 = new ArrayList();
            obj.f22938g = arrayList6;
            obj.f22932a = arrayList2;
            obj.f22933b = arrayList;
            obj.f22934c = bVarArr;
            obj.f22935d = this.f22916i.get();
            C1709q qVar4 = this.f22929w;
            if (qVar4 != null) {
                obj.f22936e = qVar4.f23094f;
            }
            arrayList5.addAll(this.j.keySet());
            arrayList6.addAll(this.j.values());
            obj.f22939h = new ArrayList(this.f22897C);
            bundle.putParcelable("state", obj);
            for (String str : this.f22917k.keySet()) {
                bundle.putBundle(A1.c.j("result_", str), (Bundle) this.f22917k.get(str));
            }
            Iterator it5 = arrayList3.iterator();
            while (it5.hasNext()) {
                J j10 = (J) it5.next();
                Bundle bundle4 = new Bundle();
                bundle4.putParcelable("state", j10);
                bundle.putBundle("fragment_" + j10.f22948b, bundle4);
            }
        }
        return bundle;
    }

    public final void U() {
        synchronized (this.f22908a) {
            try {
                if (this.f22908a.size() == 1) {
                    this.f22926t.f23117c.removeCallbacks(this.f22907M);
                    this.f22926t.f23117c.post(this.f22907M);
                    b0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void V(C1709q qVar, boolean z9) {
        ViewGroup D9 = D(qVar);
        if (D9 != null && (D9 instanceof FragmentContainerView)) {
            ((FragmentContainerView) D9).setDrawDisappearingViewsLast(!z9);
        }
    }

    public final void W(C1709q qVar, C0316o oVar) {
        if (!qVar.equals(this.f22910c.f(qVar.f23094f)) || !(qVar.f23107t == null || qVar.f23106s == this)) {
            throw new IllegalArgumentException("Fragment " + qVar + " is not an active fragment of FragmentManager " + this);
        }
        qVar.f23083N = oVar;
    }

    public final void X(C1709q qVar) {
        if (qVar != null) {
            if (!qVar.equals(this.f22910c.f(qVar.f23094f)) || !(qVar.f23107t == null || qVar.f23106s == this)) {
                throw new IllegalArgumentException("Fragment " + qVar + " is not an active fragment of FragmentManager " + this);
            }
        }
        C1709q qVar2 = this.f22929w;
        this.f22929w = qVar;
        q(qVar2);
        q(this.f22929w);
    }

    public final void Y(C1709q qVar) {
        int i6;
        int i9;
        int i10;
        int i11;
        ViewGroup D9 = D(qVar);
        if (D9 != null) {
            C1708p pVar = qVar.f23079J;
            boolean z9 = false;
            if (pVar == null) {
                i6 = 0;
            } else {
                i6 = pVar.f23060b;
            }
            if (pVar == null) {
                i9 = 0;
            } else {
                i9 = pVar.f23061c;
            }
            int i12 = i9 + i6;
            if (pVar == null) {
                i10 = 0;
            } else {
                i10 = pVar.f23062d;
            }
            int i13 = i10 + i12;
            if (pVar == null) {
                i11 = 0;
            } else {
                i11 = pVar.f23063e;
            }
            if (i11 + i13 > 0) {
                if (D9.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    D9.setTag(R.id.visible_removing_fragment_view_tag, qVar);
                }
                C1709q qVar2 = (C1709q) D9.getTag(R.id.visible_removing_fragment_view_tag);
                C1708p pVar2 = qVar.f23079J;
                if (pVar2 != null) {
                    z9 = pVar2.f23059a;
                }
                if (qVar2.f23079J != null) {
                    qVar2.k().f23059a = z9;
                }
            }
        }
    }

    public final void Z() {
        Iterator it = this.f22910c.j().iterator();
        while (it.hasNext()) {
            K k2 = (K) it.next();
            C1709q qVar = k2.f22961c;
            if (qVar.f23077H) {
                if (this.f22909b) {
                    this.f22902H = true;
                } else {
                    qVar.f23077H = false;
                    k2.k();
                }
            }
        }
    }

    public final K a(C1709q qVar) {
        String str = qVar.f23082M;
        if (str != null) {
            C1739d.c(qVar, str);
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            qVar.toString();
        }
        K f9 = f(qVar);
        qVar.f23106s = this;
        C1613b bVar = this.f22910c;
        bVar.n(f9);
        if (!qVar.f23070A) {
            bVar.b(qVar);
            qVar.f23100m = false;
            if (qVar.f23076G == null) {
                qVar.f23080K = false;
            }
            if (H(qVar)) {
                this.f22898D = true;
            }
        }
        return f9;
    }

    public final void a0(IllegalStateException illegalStateException) {
        illegalStateException.getMessage();
        PrintWriter printWriter = new PrintWriter(new N());
        s sVar = this.f22926t;
        if (sVar != null) {
            try {
                sVar.f23119e.dump("  ", (FileDescriptor) null, printWriter, new String[0]);
            } catch (Exception unused) {
            }
        } else {
            v("  ", (FileDescriptor) null, printWriter, new String[0]);
        }
        throw illegalStateException;
    }

    /* JADX WARNING: type inference failed for: r8v0, types: [s0.q] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(s0.s r6, s0.u r7, s0.C1709q r8) {
        /*
            r5 = this;
            s0.s r0 = r5.f22926t
            if (r0 != 0) goto L_0x01b6
            r5.f22926t = r6
            r5.f22927u = r7
            r5.f22928v = r8
            java.util.concurrent.CopyOnWriteArrayList r7 = r5.f22919m
            if (r8 == 0) goto L_0x0017
            s0.A r0 = new s0.A
            r0.<init>(r8)
            r7.add(r0)
            goto L_0x001e
        L_0x0017:
            boolean r0 = r6 instanceof s0.I
            if (r0 == 0) goto L_0x001e
            r7.add(r6)
        L_0x001e:
            s0.q r7 = r5.f22928v
            if (r7 == 0) goto L_0x0025
            r5.b0()
        L_0x0025:
            boolean r7 = r6 instanceof d.z
            if (r7 == 0) goto L_0x003b
            androidx.fragment.app.FragmentActivity r7 = r6.f23119e
            d.y r7 = r7.k()
            r5.f22914g = r7
            if (r8 == 0) goto L_0x0035
            r0 = r8
            goto L_0x0036
        L_0x0035:
            r0 = r6
        L_0x0036:
            m6.k r1 = r5.f22915h
            r7.a(r0, r1)
        L_0x003b:
            r7 = 0
            if (r8 == 0) goto L_0x005d
            s0.E r6 = r8.f23106s
            s0.H r6 = r6.f22906L
            java.util.HashMap r0 = r6.f22942c
            java.lang.String r1 = r8.f23094f
            java.lang.Object r1 = r0.get(r1)
            s0.H r1 = (s0.C1692H) r1
            if (r1 != 0) goto L_0x005a
            s0.H r1 = new s0.H
            boolean r6 = r6.f22944e
            r1.<init>(r6)
            java.lang.String r6 = r8.f23094f
            r0.put(r6, r1)
        L_0x005a:
            r5.f22906L = r1
            goto L_0x009f
        L_0x005d:
            boolean r0 = r6 instanceof androidx.lifecycle.b0
            if (r0 == 0) goto L_0x0098
            androidx.fragment.app.FragmentActivity r6 = r6.f23119e
            androidx.lifecycle.a0 r6 = r6.f()
            androidx.lifecycle.P r0 = s0.C1692H.f22940h
            w0.a r1 = w0.C1808a.f23802b
            java.lang.String r2 = "defaultCreationExtras"
            kotlin.jvm.internal.k.f(r1, r2)
            q4.b r2 = new q4.b
            r2.<init>(r6, r0, r1)
            java.lang.Class<s0.H> r6 = s0.C1692H.class
            kotlin.jvm.internal.d r6 = kotlin.jvm.internal.u.a(r6)
            java.lang.String r0 = r6.c()
            if (r0 == 0) goto L_0x0090
            java.lang.String r1 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r0 = r1.concat(r0)
            androidx.lifecycle.X r6 = r2.m(r6, r0)
            s0.H r6 = (s0.C1692H) r6
            r5.f22906L = r6
            goto L_0x009f
        L_0x0090:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "Local and anonymous classes can not be ViewModels"
            r6.<init>(r7)
            throw r6
        L_0x0098:
            s0.H r6 = new s0.H
            r6.<init>(r7)
            r5.f22906L = r6
        L_0x009f:
            s0.H r6 = r5.f22906L
            boolean r0 = r5.f22899E
            if (r0 != 0) goto L_0x00a9
            boolean r0 = r5.f22900F
            if (r0 == 0) goto L_0x00aa
        L_0x00a9:
            r7 = 1
        L_0x00aa:
            r6.f22946g = r7
            q4.b r7 = r5.f22910c
            r7.f22364d = r6
            s0.s r6 = r5.f22926t
            boolean r7 = r6 instanceof P0.e
            if (r7 == 0) goto L_0x00d3
            if (r8 != 0) goto L_0x00d3
            K5.h r6 = r6.a()
            d.e r7 = new d.e
            r0 = r5
            s0.F r0 = (s0.C1690F) r0
            r1 = 2
            r7.<init>(r0, r1)
            java.lang.String r0 = "android:support:fragments"
            r6.F(r0, r7)
            android.os.Bundle r6 = r6.p(r0)
            if (r6 == 0) goto L_0x00d3
            r5.S(r6)
        L_0x00d3:
            s0.s r6 = r5.f22926t
            boolean r7 = r6 instanceof f.h
            if (r7 == 0) goto L_0x013f
            androidx.fragment.app.FragmentActivity r6 = r6.f23119e
            if (r8 == 0) goto L_0x00eb
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r0 = r8.f23094f
            java.lang.String r1 = ":"
            java.lang.String r7 = A1.c.n(r7, r0, r1)
            goto L_0x00ed
        L_0x00eb:
            java.lang.String r7 = ""
        L_0x00ed:
            java.lang.String r0 = "FragmentManager:"
            java.lang.String r7 = A1.c.j(r0, r7)
            java.lang.String r0 = "StartActivityForResult"
            java.lang.String r0 = kotlin.jvm.internal.j.f(r7, r0)
            g.a r1 = new g.a
            r2 = 1
            r1.<init>(r2)
            i.w r2 = new i.w
            r3 = r5
            s0.F r3 = (s0.C1690F) r3
            r4 = 12
            r2.<init>(r3, r4)
            d.j r6 = r6.f6832i
            f.g r0 = r6.c(r0, r1, r2)
            r5.f22931z = r0
            java.lang.String r0 = "StartIntentSenderForResult"
            java.lang.String r0 = kotlin.jvm.internal.j.f(r7, r0)
            g.a r1 = new g.a
            r2 = 2
            r1.<init>(r2)
            io.sentry.v1 r2 = new io.sentry.v1
            r2.<init>((java.lang.Object) r3)
            f.g r0 = r6.c(r0, r1, r2)
            r5.f22895A = r0
            java.lang.String r0 = "RequestPermissions"
            java.lang.String r7 = kotlin.jvm.internal.j.f(r7, r0)
            g.a r0 = new g.a
            r1 = 0
            r0.<init>(r1)
            g6.w r1 = new g6.w
            r1.<init>((java.lang.Object) r3)
            f.g r6 = r6.c(r7, r0, r1)
            r5.f22896B = r6
        L_0x013f:
            s0.s r6 = r5.f22926t
            boolean r7 = r6 instanceof K.g
            if (r7 == 0) goto L_0x014c
            androidx.fragment.app.FragmentActivity r6 = r6.f23119e
            s0.x r7 = r5.f22920n
            r6.i(r7)
        L_0x014c:
            s0.s r6 = r5.f22926t
            boolean r7 = r6 instanceof K.h
            if (r7 == 0) goto L_0x0163
            androidx.fragment.app.FragmentActivity r6 = r6.f23119e
            s0.x r7 = r5.f22921o
            r6.getClass()
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.k.f(r7, r0)
            java.util.concurrent.CopyOnWriteArrayList r6 = r6.f6833k
            r6.add(r7)
        L_0x0163:
            s0.s r6 = r5.f22926t
            boolean r7 = r6 instanceof I.J
            if (r7 == 0) goto L_0x017a
            androidx.fragment.app.FragmentActivity r6 = r6.f23119e
            s0.x r7 = r5.f22922p
            r6.getClass()
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.k.f(r7, r0)
            java.util.concurrent.CopyOnWriteArrayList r6 = r6.f6835m
            r6.add(r7)
        L_0x017a:
            s0.s r6 = r5.f22926t
            boolean r7 = r6 instanceof I.K
            if (r7 == 0) goto L_0x0191
            androidx.fragment.app.FragmentActivity r6 = r6.f23119e
            s0.x r7 = r5.f22923q
            r6.getClass()
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.k.f(r7, r0)
            java.util.concurrent.CopyOnWriteArrayList r6 = r6.f6836n
            r6.add(r7)
        L_0x0191:
            s0.s r6 = r5.f22926t
            boolean r7 = r6 instanceof V.C0200j
            if (r7 == 0) goto L_0x01b5
            if (r8 != 0) goto L_0x01b5
            androidx.fragment.app.FragmentActivity r6 = r6.f23119e
            s0.y r7 = r5.f22924r
            r6.getClass()
            java.lang.String r8 = "provider"
            kotlin.jvm.internal.k.f(r7, r8)
            C.c r6 = r6.f6826c
            java.lang.Object r8 = r6.f464c
            java.util.concurrent.CopyOnWriteArrayList r8 = (java.util.concurrent.CopyOnWriteArrayList) r8
            r8.add(r7)
            java.lang.Object r6 = r6.f463b
            java.lang.Runnable r6 = (java.lang.Runnable) r6
            r6.run()
        L_0x01b5:
            return
        L_0x01b6:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "Already attached"
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.C1689E.b(s0.s, s0.u, s0.q):void");
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [V7.a, kotlin.jvm.internal.i] */
    /* JADX WARNING: type inference failed for: r1v10, types: [V7.a, kotlin.jvm.internal.i] */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001c, code lost:
        r0 = r4.f22915h;
        r1 = r4.f22911d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0021, code lost:
        if (r1 == null) goto L_0x0028;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0023, code lost:
        r1 = r1.size();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0028, code lost:
        r1 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0029, code lost:
        if (r1 <= 0) goto L_0x0034;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0031, code lost:
        if (K(r4.f22928v) == false) goto L_0x0034;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0034, code lost:
        r2 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0035, code lost:
        r0.f20604a = r2;
        r0 = r0.f20606c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0039, code lost:
        if (r0 == 0) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x003b, code lost:
        r0.invoke();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0018, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b0() {
        /*
            r4 = this;
            java.util.ArrayList r0 = r4.f22908a
            monitor-enter(r0)
            java.util.ArrayList r1 = r4.f22908a     // Catch:{ all -> 0x0019 }
            boolean r1 = r1.isEmpty()     // Catch:{ all -> 0x0019 }
            r2 = 1
            if (r1 != 0) goto L_0x001b
            m6.k r1 = r4.f22915h     // Catch:{ all -> 0x0019 }
            r1.f20604a = r2     // Catch:{ all -> 0x0019 }
            kotlin.jvm.internal.i r1 = r1.f20606c     // Catch:{ all -> 0x0019 }
            if (r1 == 0) goto L_0x0017
            r1.invoke()     // Catch:{ all -> 0x0019 }
        L_0x0017:
            monitor-exit(r0)     // Catch:{ all -> 0x0019 }
            return
        L_0x0019:
            r1 = move-exception
            goto L_0x003f
        L_0x001b:
            monitor-exit(r0)     // Catch:{ all -> 0x0019 }
            m6.k r0 = r4.f22915h
            java.util.ArrayList r1 = r4.f22911d
            r3 = 0
            if (r1 == 0) goto L_0x0028
            int r1 = r1.size()
            goto L_0x0029
        L_0x0028:
            r1 = 0
        L_0x0029:
            if (r1 <= 0) goto L_0x0034
            s0.q r1 = r4.f22928v
            boolean r1 = K(r1)
            if (r1 == 0) goto L_0x0034
            goto L_0x0035
        L_0x0034:
            r2 = 0
        L_0x0035:
            r0.f20604a = r2
            kotlin.jvm.internal.i r0 = r0.f20606c
            if (r0 == 0) goto L_0x003e
            r0.invoke()
        L_0x003e:
            return
        L_0x003f:
            monitor-exit(r0)     // Catch:{ all -> 0x0019 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.C1689E.b0():void");
    }

    public final void c(C1709q qVar) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Objects.toString(qVar);
        }
        if (qVar.f23070A) {
            qVar.f23070A = false;
            if (!qVar.f23099l) {
                this.f22910c.b(qVar);
                if (Log.isLoggable("FragmentManager", 2)) {
                    qVar.toString();
                }
                if (H(qVar)) {
                    this.f22898D = true;
                }
            }
        }
    }

    public final void d() {
        this.f22909b = false;
        this.f22904J.clear();
        this.f22903I.clear();
    }

    public final HashSet e() {
        HashSet hashSet = new HashSet();
        Iterator it = this.f22910c.j().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((K) it.next()).f22961c.f23075F;
            if (viewGroup != null) {
                hashSet.add(C1700h.f(viewGroup, F()));
            }
        }
        return hashSet;
    }

    public final K f(C1709q qVar) {
        String str = qVar.f23094f;
        C1613b bVar = this.f22910c;
        K k2 = (K) ((HashMap) bVar.f22362b).get(str);
        if (k2 != null) {
            return k2;
        }
        K k5 = new K(this.f22918l, bVar, qVar);
        k5.m(this.f22926t.f23116b.getClassLoader());
        k5.f22963e = this.f22925s;
        return k5;
    }

    public final void g(C1709q qVar) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Objects.toString(qVar);
        }
        if (!qVar.f23070A) {
            qVar.f23070A = true;
            if (qVar.f23099l) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    qVar.toString();
                }
                C1613b bVar = this.f22910c;
                synchronized (((ArrayList) bVar.f22361a)) {
                    ((ArrayList) bVar.f22361a).remove(qVar);
                }
                qVar.f23099l = false;
                if (H(qVar)) {
                    this.f22898D = true;
                }
                Y(qVar);
            }
        }
    }

    public final void h(boolean z9) {
        if (!z9 || !(this.f22926t instanceof K.g)) {
            for (C1709q qVar : this.f22910c.l()) {
                if (qVar != null) {
                    qVar.f23074E = true;
                    if (z9) {
                        qVar.f23108u.h(true);
                    }
                }
            }
            return;
        }
        a0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        throw null;
    }

    public final boolean i() {
        boolean z9;
        if (this.f22925s < 1) {
            return false;
        }
        for (C1709q qVar : this.f22910c.l()) {
            if (qVar != null) {
                if (!qVar.f23112z) {
                    z9 = qVar.f23108u.i();
                } else {
                    z9 = false;
                }
                if (z9) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean j() {
        boolean z9;
        boolean z10;
        if (this.f22925s < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z11 = false;
        for (C1709q qVar : this.f22910c.l()) {
            if (qVar != null && J(qVar)) {
                if (!qVar.f23112z) {
                    if (!qVar.f23072C || !qVar.f23073D) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    z9 = z10 | qVar.f23108u.j();
                } else {
                    z9 = false;
                }
                if (z9) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(qVar);
                    z11 = true;
                }
            }
        }
        if (this.f22912e != null) {
            for (int i6 = 0; i6 < this.f22912e.size(); i6++) {
                C1709q qVar2 = (C1709q) this.f22912e.get(i6);
                if (arrayList == null || !arrayList.contains(qVar2)) {
                    qVar2.getClass();
                }
            }
        }
        this.f22912e = arrayList;
        return z11;
    }

    public final void k() {
        boolean z9 = true;
        this.f22901G = true;
        y(true);
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((C1700h) it.next()).e();
        }
        s sVar = this.f22926t;
        boolean z10 = sVar instanceof b0;
        C1613b bVar = this.f22910c;
        if (z10) {
            z9 = ((C1692H) bVar.f22364d).f22945f;
        } else {
            FragmentActivity fragmentActivity = sVar.f23116b;
            if (fragmentActivity instanceof Activity) {
                z9 = true ^ fragmentActivity.isChangingConfigurations();
            }
        }
        if (z9) {
            for (C1695c cVar : this.j.values()) {
                for (String e9 : cVar.f23019a) {
                    C1692H h5 = (C1692H) bVar.f22364d;
                    h5.getClass();
                    Log.isLoggable("FragmentManager", 3);
                    h5.e(e9);
                }
            }
        }
        t(-1);
        s sVar2 = this.f22926t;
        if (sVar2 instanceof h) {
            FragmentActivity fragmentActivity2 = sVar2.f23119e;
            x xVar = this.f22921o;
            fragmentActivity2.getClass();
            kotlin.jvm.internal.k.f(xVar, "listener");
            fragmentActivity2.f6833k.remove(xVar);
        }
        s sVar3 = this.f22926t;
        if (sVar3 instanceof K.g) {
            FragmentActivity fragmentActivity3 = sVar3.f23119e;
            x xVar2 = this.f22920n;
            fragmentActivity3.getClass();
            kotlin.jvm.internal.k.f(xVar2, "listener");
            fragmentActivity3.j.remove(xVar2);
        }
        s sVar4 = this.f22926t;
        if (sVar4 instanceof J) {
            FragmentActivity fragmentActivity4 = sVar4.f23119e;
            x xVar3 = this.f22922p;
            fragmentActivity4.getClass();
            kotlin.jvm.internal.k.f(xVar3, "listener");
            fragmentActivity4.f6835m.remove(xVar3);
        }
        s sVar5 = this.f22926t;
        if (sVar5 instanceof K) {
            FragmentActivity fragmentActivity5 = sVar5.f23119e;
            x xVar4 = this.f22923q;
            fragmentActivity5.getClass();
            kotlin.jvm.internal.k.f(xVar4, "listener");
            fragmentActivity5.f6836n.remove(xVar4);
        }
        s sVar6 = this.f22926t;
        if (sVar6 instanceof C0200j) {
            FragmentActivity fragmentActivity6 = sVar6.f23119e;
            y yVar = this.f22924r;
            fragmentActivity6.getClass();
            kotlin.jvm.internal.k.f(yVar, "provider");
            C.c cVar2 = fragmentActivity6.f6826c;
            ((CopyOnWriteArrayList) cVar2.f464c).remove(yVar);
            if (((HashMap) cVar2.f465d).remove(yVar) == null) {
                ((Runnable) cVar2.f463b).run();
            } else {
                throw new ClassCastException();
            }
        }
        this.f22926t = null;
        this.f22927u = null;
        this.f22928v = null;
        if (this.f22914g != null) {
            Iterator it2 = this.f22915h.f20605b.iterator();
            while (it2.hasNext()) {
                ((b) it2.next()).cancel();
            }
            this.f22914g = null;
        }
        g gVar = this.f22931z;
        if (gVar != null) {
            gVar.f15926d.e(gVar.f15927e);
            g gVar2 = this.f22895A;
            gVar2.f15926d.e(gVar2.f15927e);
            g gVar3 = this.f22896B;
            gVar3.f15926d.e(gVar3.f15927e);
        }
    }

    public final void l(boolean z9) {
        if (!z9 || !(this.f22926t instanceof h)) {
            for (C1709q qVar : this.f22910c.l()) {
                if (qVar != null) {
                    qVar.f23074E = true;
                    if (z9) {
                        qVar.f23108u.l(true);
                    }
                }
            }
            return;
        }
        a0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        throw null;
    }

    public final void m(boolean z9) {
        if (!z9 || !(this.f22926t instanceof J)) {
            for (C1709q qVar : this.f22910c.l()) {
                if (qVar != null && z9) {
                    qVar.f23108u.m(true);
                }
            }
            return;
        }
        a0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        throw null;
    }

    public final void n() {
        Iterator it = this.f22910c.k().iterator();
        while (it.hasNext()) {
            C1709q qVar = (C1709q) it.next();
            if (qVar != null) {
                qVar.w();
                qVar.f23108u.n();
            }
        }
    }

    public final boolean o() {
        boolean z9;
        if (this.f22925s < 1) {
            return false;
        }
        for (C1709q qVar : this.f22910c.l()) {
            if (qVar != null) {
                if (!qVar.f23112z) {
                    z9 = qVar.f23108u.o();
                } else {
                    z9 = false;
                }
                if (z9) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void p() {
        if (this.f22925s >= 1) {
            for (C1709q qVar : this.f22910c.l()) {
                if (qVar != null && !qVar.f23112z) {
                    qVar.f23108u.p();
                }
            }
        }
    }

    public final void q(C1709q qVar) {
        if (qVar != null) {
            if (qVar.equals(this.f22910c.f(qVar.f23094f))) {
                qVar.f23106s.getClass();
                boolean K9 = K(qVar);
                Boolean bool = qVar.f23098k;
                if (bool == null || bool.booleanValue() != K9) {
                    qVar.f23098k = Boolean.valueOf(K9);
                    C1690F f9 = qVar.f23108u;
                    f9.b0();
                    f9.q(f9.f22929w);
                }
            }
        }
    }

    public final void r(boolean z9) {
        if (!z9 || !(this.f22926t instanceof K)) {
            for (C1709q qVar : this.f22910c.l()) {
                if (qVar != null && z9) {
                    qVar.f23108u.r(true);
                }
            }
            return;
        }
        a0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        throw null;
    }

    public final boolean s() {
        boolean z9;
        boolean z10;
        if (this.f22925s < 1) {
            return false;
        }
        boolean z11 = false;
        for (C1709q qVar : this.f22910c.l()) {
            if (qVar != null && J(qVar)) {
                if (!qVar.f23112z) {
                    if (!qVar.f23072C || !qVar.f23073D) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    z9 = qVar.f23108u.s() | z10;
                } else {
                    z9 = false;
                }
                if (z9) {
                    z11 = true;
                }
            }
        }
        return z11;
    }

    /* JADX INFO: finally extract failed */
    public final void t(int i6) {
        try {
            this.f22909b = true;
            for (K k2 : ((HashMap) this.f22910c.f22362b).values()) {
                if (k2 != null) {
                    k2.f22963e = i6;
                }
            }
            L(i6, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((C1700h) it.next()).e();
            }
            this.f22909b = false;
            y(true);
        } catch (Throwable th) {
            this.f22909b = false;
            throw th;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        C1709q qVar = this.f22928v;
        if (qVar != null) {
            sb.append(qVar.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.f22928v)));
            sb.append("}");
        } else {
            s sVar = this.f22926t;
            if (sVar != null) {
                sb.append(sVar.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.f22926t)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public final void u() {
        if (this.f22902H) {
            this.f22902H = false;
            Z();
        }
    }

    public final void v(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String f9 = j.f(str, "    ");
        C1613b bVar = this.f22910c;
        bVar.getClass();
        String str2 = str + "    ";
        HashMap hashMap = (HashMap) bVar.f22362b;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (K k2 : hashMap.values()) {
                printWriter.print(str);
                if (k2 != null) {
                    C1709q qVar = k2.f22961c;
                    printWriter.println(qVar);
                    qVar.j(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        ArrayList arrayList = (ArrayList) bVar.f22361a;
        int size3 = arrayList.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i6 = 0; i6 < size3; i6++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i6);
                printWriter.print(": ");
                printWriter.println(((C1709q) arrayList.get(i6)).toString());
            }
        }
        ArrayList arrayList2 = this.f22912e;
        if (arrayList2 != null && (size2 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i9 = 0; i9 < size2; i9++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i9);
                printWriter.print(": ");
                printWriter.println(((C1709q) this.f22912e.get(i9)).toString());
            }
        }
        ArrayList arrayList3 = this.f22911d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i10 = 0; i10 < size; i10++) {
                C1693a aVar = (C1693a) this.f22911d.get(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.f(f9, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f22916i.get());
        synchronized (this.f22908a) {
            try {
                int size4 = this.f22908a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i11 = 0; i11 < size4; i11++) {
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i11);
                        printWriter.print(": ");
                        printWriter.println((C1687C) this.f22908a.get(i11));
                    }
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f22926t);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f22927u);
        if (this.f22928v != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f22928v);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f22925s);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f22899E);
        printWriter.print(" mStopped=");
        printWriter.print(this.f22900F);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f22901G);
        if (this.f22898D) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f22898D);
        }
    }

    public final void w(C1687C c9, boolean z9) {
        if (!z9) {
            if (this.f22926t == null) {
                if (this.f22901G) {
                    throw new IllegalStateException("FragmentManager has been destroyed");
                }
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            } else if (this.f22899E || this.f22900F) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.f22908a) {
            try {
                if (this.f22926t != null) {
                    this.f22908a.add(c9);
                    U();
                } else if (!z9) {
                    throw new IllegalStateException("Activity has been destroyed");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void x(boolean z9) {
        if (this.f22909b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        } else if (this.f22926t == null) {
            if (this.f22901G) {
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            throw new IllegalStateException("FragmentManager has not been attached to a host.");
        } else if (Looper.myLooper() != this.f22926t.f23117c.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        } else if (!z9 && (this.f22899E || this.f22900F)) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        } else if (this.f22903I == null) {
            this.f22903I = new ArrayList();
            this.f22904J = new ArrayList();
        }
    }

    public final boolean y(boolean z9) {
        boolean z10;
        x(z9);
        boolean z11 = false;
        while (true) {
            ArrayList arrayList = this.f22903I;
            ArrayList arrayList2 = this.f22904J;
            synchronized (this.f22908a) {
                if (this.f22908a.isEmpty()) {
                    z10 = false;
                } else {
                    try {
                        int size = this.f22908a.size();
                        z10 = false;
                        for (int i6 = 0; i6 < size; i6++) {
                            z10 |= ((C1687C) this.f22908a.get(i6)).a(arrayList, arrayList2);
                        }
                    } finally {
                        this.f22908a.clear();
                        this.f22926t.f23117c.removeCallbacks(this.f22907M);
                    }
                }
            }
            if (z10) {
                z11 = true;
                this.f22909b = true;
                try {
                    R(this.f22903I, this.f22904J);
                } finally {
                    d();
                }
            } else {
                b0();
                u();
                ((HashMap) this.f22910c.f22362b).values().removeAll(Collections.singleton((Object) null));
                return z11;
            }
        }
    }

    /* JADX INFO: finally extract failed */
    public final void z(C1693a aVar, boolean z9) {
        if (!z9 || (this.f22926t != null && !this.f22901G)) {
            x(z9);
            aVar.a(this.f22903I, this.f22904J);
            this.f22909b = true;
            try {
                R(this.f22903I, this.f22904J);
                d();
                b0();
                u();
                ((HashMap) this.f22910c.f22362b).values().removeAll(Collections.singleton((Object) null));
            } catch (Throwable th) {
                d();
                throw th;
            }
        }
    }
}
