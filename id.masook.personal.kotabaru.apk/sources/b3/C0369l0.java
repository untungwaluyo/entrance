package b3;

import C.c;
import E1.a;
import H0.w0;
import I0.K;
import I2.D;
import L8.h;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.B0;
import com.google.android.gms.internal.measurement.C0;
import com.google.android.gms.internal.measurement.C0600q2;
import com.google.android.gms.internal.measurement.C0623v1;
import com.google.android.gms.internal.measurement.C0624v2;
import com.google.android.gms.internal.measurement.C0628w1;
import com.google.android.gms.internal.measurement.C0637y0;
import com.google.android.gms.internal.measurement.D0;
import com.google.android.gms.internal.measurement.E0;
import com.google.android.gms.internal.measurement.F0;
import com.google.android.gms.internal.measurement.G0;
import com.google.android.gms.internal.measurement.K0;
import com.google.android.gms.internal.measurement.P;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.k;
import u.e;
import u.i;

/* renamed from: b3.l0  reason: case insensitive filesystem */
public final class C0369l0 extends F1 implements C0350f {

    /* renamed from: e  reason: collision with root package name */
    public final e f8635e = new i(0);

    /* renamed from: f  reason: collision with root package name */
    public final e f8636f = new i(0);

    /* renamed from: g  reason: collision with root package name */
    public final e f8637g = new i(0);

    /* renamed from: h  reason: collision with root package name */
    public final e f8638h = new i(0);

    /* renamed from: i  reason: collision with root package name */
    public final e f8639i = new i(0);
    public final e j = new i(0);

    /* renamed from: k  reason: collision with root package name */
    public final C0363j0 f8640k = new C0363j0(this);

    /* renamed from: l  reason: collision with root package name */
    public final h f8641l = new h(this);

    /* renamed from: m  reason: collision with root package name */
    public final e f8642m = new i(0);

    /* renamed from: n  reason: collision with root package name */
    public final e f8643n = new i(0);

    /* renamed from: o  reason: collision with root package name */
    public final e f8644o = new i(0);

    /* JADX WARNING: type inference failed for: r2v1, types: [u.i, u.e] */
    /* JADX WARNING: type inference failed for: r2v2, types: [u.i, u.e] */
    /* JADX WARNING: type inference failed for: r2v3, types: [u.i, u.e] */
    /* JADX WARNING: type inference failed for: r2v4, types: [u.i, u.e] */
    /* JADX WARNING: type inference failed for: r2v5, types: [u.i, u.e] */
    /* JADX WARNING: type inference failed for: r2v6, types: [u.i, u.e] */
    /* JADX WARNING: type inference failed for: r2v7, types: [u.i, u.e] */
    /* JADX WARNING: type inference failed for: r2v8, types: [u.i, u.e] */
    /* JADX WARNING: type inference failed for: r2v9, types: [u.i, u.e] */
    public C0369l0(K1 k12) {
        super(k12);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [u.i, u.e] */
    public static final e w(G0 g0) {
        ? iVar = new i(0);
        for (K0 k02 : g0.t()) {
            iVar.put(k02.p(), k02.q());
        }
        return iVar;
    }

    public static final D0 x(int i6) {
        int i9 = i6 - 1;
        if (i9 == 1) {
            return D0.AD_STORAGE;
        }
        if (i9 == 2) {
            return D0.ANALYTICS_STORAGE;
        }
        if (i9 == 3) {
            return D0.AD_USER_DATA;
        }
        if (i9 != 4) {
            return null;
        }
        return D0.AD_PERSONALIZATION;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:100:0x0373, code lost:
        r3 = r24;
        r7 = r25;
        r1 = r26;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x037b, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:?, code lost:
        r1 = r5.f8737f;
        b3.C0389s0.l(r1);
        r1.f8421g.c(b3.Y.u(r29), r0, "Error storing event filter. appId");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x0392, code lost:
        r26 = r1;
        r0 = r0.r().iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x03a0, code lost:
        if (r0.hasNext() == false) goto L_0x0491;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x03a2, code lost:
        r1 = (com.google.android.gms.internal.measurement.C0627w0) r0.next();
        r8.n();
        r8.m();
        I2.D.d(r29);
        I2.D.g(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x03bc, code lost:
        if (r1.r().isEmpty() == false) goto L_0x03e8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x03be, code lost:
        r0 = r5.f8737f;
        b3.C0389s0.l(r0);
        r0 = r0.j;
        r4 = b3.Y.u(r29);
        r5 = java.lang.Integer.valueOf(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x03d3, code lost:
        if (r1.p() == false) goto L_0x03de;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x03d5, code lost:
        r1 = java.lang.Integer.valueOf(r1.q());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x03de, code lost:
        r1 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x03df, code lost:
        r0.d("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", r4, r5, java.lang.String.valueOf(r1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x03e8, code lost:
        r7 = r1.a();
        r10 = new android.content.ContentValues();
        r10.put(r3, r2);
        r25 = r0;
        r10.put("audience_id", java.lang.Integer.valueOf(r6));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x0401, code lost:
        if (r1.p() == false) goto L_0x040c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x0403, code lost:
        r0 = java.lang.Integer.valueOf(r1.q());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x040c, code lost:
        r0 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x040d, code lost:
        r10.put("filter_id", r0);
        r27 = r3;
        r10.put("property_name", r1.r());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x041f, code lost:
        if (r1.v() == false) goto L_0x042a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:0x0421, code lost:
        r0 = java.lang.Boolean.valueOf(r1.w());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x042a, code lost:
        r0 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x042b, code lost:
        r10.put("session_scoped", r0);
        r10.put("data", r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x043f, code lost:
        if (r8.d0().insertWithOnConflict("property_filters", (java.lang.String) null, r10, 5) != -1) goto L_0x0454;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x0441, code lost:
        r0 = r5.f8737f;
        b3.C0389s0.l(r0);
        r0.f8421g.b(b3.Y.u(r29), "Failed to insert property filter (got -1). appId");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:129:0x0452, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x0454, code lost:
        r0 = r25;
        r3 = r27;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:?, code lost:
        r1 = r5.f8737f;
        b3.C0389s0.l(r1);
        r1.f8421g.c(b3.Y.u(r29), r0, "Error storing property filter. appId");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:?, code lost:
        r7 = r0.r().iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x027f, code lost:
        if (r7.hasNext() == false) goto L_0x02a3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x028b, code lost:
        if (((com.google.android.gms.internal.measurement.C0627w0) r7.next()).p() != false) goto L_0x027b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x028d, code lost:
        r0 = r5.f8737f;
        b3.C0389s0.l(r0);
        r0.j.c(b3.Y.u(r29), java.lang.Integer.valueOf(r6), "Property filter with no ID. Audience definition ignored. appId, audienceId");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:?, code lost:
        r7 = r0.u().iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x02af, code lost:
        r24 = r3;
        r3 = "app_id";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x02bb, code lost:
        if (r7.hasNext() == false) goto L_0x0392;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:?, code lost:
        r10 = (com.google.android.gms.internal.measurement.C0593p0) r7.next();
        r8.n();
        r8.m();
        I2.D.d(r29);
        I2.D.g(r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x02d7, code lost:
        if (r10.r().isEmpty() == false) goto L_0x0305;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:?, code lost:
        r0 = r5.f8737f;
        b3.C0389s0.l(r0);
        r0 = r0.j;
        r4 = b3.Y.u(r29);
        r5 = java.lang.Integer.valueOf(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x02ee, code lost:
        if (r10.p() == false) goto L_0x02f9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x02f0, code lost:
        r7 = java.lang.Integer.valueOf(r10.q());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x02f9, code lost:
        r7 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x02fa, code lost:
        r0.d("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", r4, r5, java.lang.String.valueOf(r7));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0301, code lost:
        r26 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0305, code lost:
        r25 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:?, code lost:
        r7 = r10.a();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x030b, code lost:
        r26 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:?, code lost:
        r1 = new android.content.ContentValues();
        r1.put(r3, r2);
        r1.put("audience_id", java.lang.Integer.valueOf(r6));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x0320, code lost:
        if (r10.p() == false) goto L_0x0330;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x0322, code lost:
        r3 = java.lang.Integer.valueOf(r10.q());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x032b, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x0330, code lost:
        r3 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x0331, code lost:
        r1.put("filter_id", r3);
        r1.put("event_name", r10.r());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x0341, code lost:
        if (r10.z() == false) goto L_0x034c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x0343, code lost:
        r3 = java.lang.Boolean.valueOf(r10.A());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x034c, code lost:
        r3 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x034d, code lost:
        r1.put("session_scoped", r3);
        r1.put("data", r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x0361, code lost:
        if (r8.d0().insertWithOnConflict("event_filters", (java.lang.String) null, r1, 5) != -1) goto L_0x0373;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x0363, code lost:
        r1 = r5.f8737f;
        b3.C0389s0.l(r1);
        r1.f8421g.b(b3.Y.u(r29), "Failed to insert event filter (got -1). appId");
     */
    /* JADX WARNING: Removed duplicated region for block: B:178:0x05f8 A[Catch:{ SQLiteException -> 0x0609 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void A(java.lang.String r29, byte[] r30, java.lang.String r31, java.lang.String r32) {
        /*
            r28 = this;
            r1 = r28
            r2 = r29
            r3 = r31
            r4 = r32
            r28.n()
            r28.m()
            I2.D.d(r29)
            com.google.android.gms.internal.measurement.G0 r0 = r28.v(r29, r30)
            com.google.android.gms.internal.measurement.g2 r0 = r0.i()
            r5 = r0
            com.google.android.gms.internal.measurement.F0 r5 = (com.google.android.gms.internal.measurement.F0) r5
            r1.t(r2, r5)
            com.google.android.gms.internal.measurement.h2 r0 = r5.e()
            com.google.android.gms.internal.measurement.G0 r0 = (com.google.android.gms.internal.measurement.G0) r0
            r1.u(r2, r0)
            com.google.android.gms.internal.measurement.h2 r0 = r5.e()
            com.google.android.gms.internal.measurement.G0 r0 = (com.google.android.gms.internal.measurement.G0) r0
            u.e r6 = r1.f8639i
            r6.put(r2, r0)
            com.google.android.gms.internal.measurement.h2 r0 = r5.f13543b
            com.google.android.gms.internal.measurement.G0 r0 = (com.google.android.gms.internal.measurement.G0) r0
            java.lang.String r0 = r0.A()
            u.e r7 = r1.f8642m
            r7.put(r2, r0)
            u.e r0 = r1.f8643n
            r0.put(r2, r3)
            u.e r0 = r1.f8644o
            r0.put(r2, r4)
            com.google.android.gms.internal.measurement.h2 r0 = r5.e()
            com.google.android.gms.internal.measurement.G0 r0 = (com.google.android.gms.internal.measurement.G0) r0
            u.e r0 = w(r0)
            u.e r7 = r1.f8635e
            r7.put(r2, r0)
            b3.K1 r7 = r1.f8030c
            b3.o r8 = r7.f8238c
            b3.K1.S(r8)
            java.util.ArrayList r9 = new java.util.ArrayList
            com.google.android.gms.internal.measurement.h2 r0 = r5.f13543b
            com.google.android.gms.internal.measurement.G0 r0 = (com.google.android.gms.internal.measurement.G0) r0
            com.google.android.gms.internal.measurement.n2 r0 = r0.w()
            java.util.List r0 = java.util.Collections.unmodifiableList(r0)
            r9.<init>(r0)
            java.lang.String r10 = "app_id=? and audience_id=?"
            java.lang.String r0 = "app_id=?"
            java.lang.String r11 = "event_filters"
            java.lang.String r12 = "property_filters"
            r14 = 0
        L_0x007a:
            int r15 = r9.size()
            if (r14 >= r15) goto L_0x01cf
            java.lang.Object r15 = r9.get(r14)
            com.google.android.gms.internal.measurement.n0 r15 = (com.google.android.gms.internal.measurement.C0583n0) r15
            com.google.android.gms.internal.measurement.g2 r15 = r15.i()
            com.google.android.gms.internal.measurement.m0 r15 = (com.google.android.gms.internal.measurement.C0578m0) r15
            com.google.android.gms.internal.measurement.h2 r13 = r15.f13543b
            com.google.android.gms.internal.measurement.n0 r13 = (com.google.android.gms.internal.measurement.C0583n0) r13
            int r13 = r13.v()
            if (r13 == 0) goto L_0x0161
            r16 = r6
            r13 = 0
        L_0x0099:
            com.google.android.gms.internal.measurement.h2 r6 = r15.f13543b
            com.google.android.gms.internal.measurement.n0 r6 = (com.google.android.gms.internal.measurement.C0583n0) r6
            int r6 = r6.v()
            if (r13 >= r6) goto L_0x015a
            com.google.android.gms.internal.measurement.h2 r6 = r15.f13543b
            com.google.android.gms.internal.measurement.n0 r6 = (com.google.android.gms.internal.measurement.C0583n0) r6
            com.google.android.gms.internal.measurement.p0 r6 = r6.w(r13)
            com.google.android.gms.internal.measurement.g2 r6 = r6.i()
            com.google.android.gms.internal.measurement.o0 r6 = (com.google.android.gms.internal.measurement.C0588o0) r6
            com.google.android.gms.internal.measurement.g2 r17 = r6.clone()
            r4 = r17
            com.google.android.gms.internal.measurement.o0 r4 = (com.google.android.gms.internal.measurement.C0588o0) r4
            com.google.android.gms.internal.measurement.h2 r3 = r6.f13543b
            com.google.android.gms.internal.measurement.p0 r3 = (com.google.android.gms.internal.measurement.C0593p0) r3
            java.lang.String r3 = r3.r()
            r17 = r7
            java.lang.String[] r7 = b3.F0.f8077a
            java.lang.String[] r1 = b3.F0.f8079c
            java.lang.String r1 = b3.F0.g(r3, r7, r1)
            if (r1 == 0) goto L_0x00d9
            r4.b()
            com.google.android.gms.internal.measurement.h2 r7 = r4.f13543b
            com.google.android.gms.internal.measurement.p0 r7 = (com.google.android.gms.internal.measurement.C0593p0) r7
            r7.C(r1)
            r1 = 1
            goto L_0x00da
        L_0x00d9:
            r1 = 0
        L_0x00da:
            r7 = 0
        L_0x00db:
            com.google.android.gms.internal.measurement.h2 r3 = r6.f13543b
            com.google.android.gms.internal.measurement.p0 r3 = (com.google.android.gms.internal.measurement.C0593p0) r3
            int r3 = r3.t()
            if (r7 >= r3) goto L_0x012b
            com.google.android.gms.internal.measurement.h2 r3 = r6.f13543b
            com.google.android.gms.internal.measurement.p0 r3 = (com.google.android.gms.internal.measurement.C0593p0) r3
            com.google.android.gms.internal.measurement.r0 r3 = r3.u(r7)
            r19 = r6
            java.lang.String r6 = r3.w()
            r20 = r5
            java.lang.String[] r5 = b3.F0.f8081e
            r21 = r10
            java.lang.String[] r10 = b3.F0.f8082f
            java.lang.String r5 = b3.F0.g(r6, r5, r10)
            if (r5 == 0) goto L_0x0122
            com.google.android.gms.internal.measurement.g2 r1 = r3.i()
            com.google.android.gms.internal.measurement.q0 r1 = (com.google.android.gms.internal.measurement.C0598q0) r1
            r1.b()
            com.google.android.gms.internal.measurement.h2 r3 = r1.f13543b
            com.google.android.gms.internal.measurement.r0 r3 = (com.google.android.gms.internal.measurement.C0602r0) r3
            r3.y(r5)
            com.google.android.gms.internal.measurement.h2 r1 = r1.e()
            com.google.android.gms.internal.measurement.r0 r1 = (com.google.android.gms.internal.measurement.C0602r0) r1
            r4.b()
            com.google.android.gms.internal.measurement.h2 r3 = r4.f13543b
            com.google.android.gms.internal.measurement.p0 r3 = (com.google.android.gms.internal.measurement.C0593p0) r3
            r3.D(r7, r1)
            r1 = 1
        L_0x0122:
            int r7 = r7 + 1
            r6 = r19
            r5 = r20
            r10 = r21
            goto L_0x00db
        L_0x012b:
            r20 = r5
            r21 = r10
            if (r1 == 0) goto L_0x014a
            r15.b()
            com.google.android.gms.internal.measurement.h2 r1 = r15.f13543b
            com.google.android.gms.internal.measurement.n0 r1 = (com.google.android.gms.internal.measurement.C0583n0) r1
            com.google.android.gms.internal.measurement.h2 r3 = r4.e()
            com.google.android.gms.internal.measurement.p0 r3 = (com.google.android.gms.internal.measurement.C0593p0) r3
            r1.y(r13, r3)
            com.google.android.gms.internal.measurement.h2 r1 = r15.e()
            com.google.android.gms.internal.measurement.n0 r1 = (com.google.android.gms.internal.measurement.C0583n0) r1
            r9.set(r14, r1)
        L_0x014a:
            int r13 = r13 + 1
            r1 = r28
            r3 = r31
            r4 = r32
            r7 = r17
            r5 = r20
            r10 = r21
            goto L_0x0099
        L_0x015a:
            r20 = r5
        L_0x015c:
            r17 = r7
            r21 = r10
            goto L_0x0166
        L_0x0161:
            r20 = r5
            r16 = r6
            goto L_0x015c
        L_0x0166:
            com.google.android.gms.internal.measurement.h2 r1 = r15.f13543b
            com.google.android.gms.internal.measurement.n0 r1 = (com.google.android.gms.internal.measurement.C0583n0) r1
            int r1 = r1.s()
            if (r1 == 0) goto L_0x01bd
            r1 = 0
        L_0x0171:
            com.google.android.gms.internal.measurement.h2 r3 = r15.f13543b
            com.google.android.gms.internal.measurement.n0 r3 = (com.google.android.gms.internal.measurement.C0583n0) r3
            int r3 = r3.s()
            if (r1 >= r3) goto L_0x01bd
            com.google.android.gms.internal.measurement.h2 r3 = r15.f13543b
            com.google.android.gms.internal.measurement.n0 r3 = (com.google.android.gms.internal.measurement.C0583n0) r3
            com.google.android.gms.internal.measurement.w0 r3 = r3.t(r1)
            java.lang.String r4 = r3.r()
            java.lang.String[] r5 = b3.F0.f8085i
            java.lang.String[] r6 = b3.F0.j
            java.lang.String r4 = b3.F0.g(r4, r5, r6)
            if (r4 == 0) goto L_0x01ba
            com.google.android.gms.internal.measurement.g2 r3 = r3.i()
            com.google.android.gms.internal.measurement.v0 r3 = (com.google.android.gms.internal.measurement.C0622v0) r3
            r3.b()
            com.google.android.gms.internal.measurement.h2 r5 = r3.f13543b
            com.google.android.gms.internal.measurement.w0 r5 = (com.google.android.gms.internal.measurement.C0627w0) r5
            r5.y(r4)
            r15.b()
            com.google.android.gms.internal.measurement.h2 r4 = r15.f13543b
            com.google.android.gms.internal.measurement.n0 r4 = (com.google.android.gms.internal.measurement.C0583n0) r4
            com.google.android.gms.internal.measurement.h2 r3 = r3.e()
            com.google.android.gms.internal.measurement.w0 r3 = (com.google.android.gms.internal.measurement.C0627w0) r3
            r4.x(r1, r3)
            com.google.android.gms.internal.measurement.h2 r3 = r15.e()
            com.google.android.gms.internal.measurement.n0 r3 = (com.google.android.gms.internal.measurement.C0583n0) r3
            r9.set(r14, r3)
        L_0x01ba:
            int r1 = r1 + 1
            goto L_0x0171
        L_0x01bd:
            int r14 = r14 + 1
            r1 = r28
            r3 = r31
            r4 = r32
            r6 = r16
            r7 = r17
            r5 = r20
            r10 = r21
            goto L_0x007a
        L_0x01cf:
            r20 = r5
            r16 = r6
            r17 = r7
            r21 = r10
            r8.n()
            r8.m()
            I2.D.d(r29)
            android.database.sqlite.SQLiteDatabase r1 = r8.d0()
            r1.beginTransaction()
            r8.n()     // Catch:{ all -> 0x0239 }
            r8.m()     // Catch:{ all -> 0x0239 }
            I2.D.d(r29)     // Catch:{ all -> 0x0239 }
            android.database.sqlite.SQLiteDatabase r3 = r8.d0()     // Catch:{ all -> 0x0239 }
            java.lang.String[] r4 = new java.lang.String[]{r29}     // Catch:{ all -> 0x0239 }
            r3.delete(r12, r0, r4)     // Catch:{ all -> 0x0239 }
            java.lang.String[] r4 = new java.lang.String[]{r29}     // Catch:{ all -> 0x0239 }
            r3.delete(r11, r0, r4)     // Catch:{ all -> 0x0239 }
            java.util.Iterator r3 = r9.iterator()     // Catch:{ all -> 0x0239 }
        L_0x0206:
            boolean r0 = r3.hasNext()     // Catch:{ all -> 0x0239 }
            java.lang.Object r5 = r8.f2148b
            b3.s0 r5 = (b3.C0389s0) r5
            if (r0 == 0) goto L_0x0497
            java.lang.Object r0 = r3.next()     // Catch:{ all -> 0x038e }
            com.google.android.gms.internal.measurement.n0 r0 = (com.google.android.gms.internal.measurement.C0583n0) r0     // Catch:{ all -> 0x038e }
            r8.n()     // Catch:{ all -> 0x038e }
            r8.m()     // Catch:{ all -> 0x038e }
            I2.D.d(r29)     // Catch:{ all -> 0x038e }
            I2.D.g(r0)     // Catch:{ all -> 0x038e }
            boolean r6 = r0.p()     // Catch:{ all -> 0x038e }
            if (r6 != 0) goto L_0x0240
            b3.Y r0 = r5.f8737f     // Catch:{ all -> 0x0239 }
            b3.C0389s0.l(r0)     // Catch:{ all -> 0x0239 }
            b3.W r0 = r0.j     // Catch:{ all -> 0x0239 }
            java.lang.String r4 = "Audience with no ID. appId"
            b3.X r5 = b3.Y.u(r29)     // Catch:{ all -> 0x0239 }
            r0.b(r5, r4)     // Catch:{ all -> 0x0239 }
            goto L_0x0206
        L_0x0239:
            r0 = move-exception
            r3 = r28
            r26 = r1
            goto L_0x0630
        L_0x0240:
            int r6 = r0.q()     // Catch:{ all -> 0x038e }
            com.google.android.gms.internal.measurement.n2 r7 = r0.u()     // Catch:{ all -> 0x038e }
            java.util.Iterator r7 = r7.iterator()     // Catch:{ all -> 0x038e }
        L_0x024c:
            boolean r10 = r7.hasNext()     // Catch:{ all -> 0x038e }
            if (r10 == 0) goto L_0x0273
            java.lang.Object r10 = r7.next()     // Catch:{ all -> 0x0239 }
            com.google.android.gms.internal.measurement.p0 r10 = (com.google.android.gms.internal.measurement.C0593p0) r10     // Catch:{ all -> 0x0239 }
            boolean r10 = r10.p()     // Catch:{ all -> 0x0239 }
            if (r10 != 0) goto L_0x024c
            b3.Y r0 = r5.f8737f     // Catch:{ all -> 0x0239 }
            b3.C0389s0.l(r0)     // Catch:{ all -> 0x0239 }
            b3.W r0 = r0.j     // Catch:{ all -> 0x0239 }
            java.lang.String r4 = "Event filter with no ID. Audience definition ignored. appId, audienceId"
            b3.X r5 = b3.Y.u(r29)     // Catch:{ all -> 0x0239 }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch:{ all -> 0x0239 }
            r0.c(r5, r6, r4)     // Catch:{ all -> 0x0239 }
            goto L_0x0206
        L_0x0273:
            java.util.List r7 = r0.r()     // Catch:{ all -> 0x038e }
            java.util.Iterator r7 = r7.iterator()     // Catch:{ all -> 0x038e }
        L_0x027b:
            boolean r10 = r7.hasNext()     // Catch:{ all -> 0x038e }
            if (r10 == 0) goto L_0x02a3
            java.lang.Object r10 = r7.next()     // Catch:{ all -> 0x0239 }
            com.google.android.gms.internal.measurement.w0 r10 = (com.google.android.gms.internal.measurement.C0627w0) r10     // Catch:{ all -> 0x0239 }
            boolean r10 = r10.p()     // Catch:{ all -> 0x0239 }
            if (r10 != 0) goto L_0x027b
            b3.Y r0 = r5.f8737f     // Catch:{ all -> 0x0239 }
            b3.C0389s0.l(r0)     // Catch:{ all -> 0x0239 }
            b3.W r0 = r0.j     // Catch:{ all -> 0x0239 }
            java.lang.String r4 = "Property filter with no ID. Audience definition ignored. appId, audienceId"
            b3.X r5 = b3.Y.u(r29)     // Catch:{ all -> 0x0239 }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch:{ all -> 0x0239 }
            r0.c(r5, r6, r4)     // Catch:{ all -> 0x0239 }
            goto L_0x0206
        L_0x02a3:
            com.google.android.gms.internal.measurement.n2 r7 = r0.u()     // Catch:{ all -> 0x038e }
            java.util.Iterator r7 = r7.iterator()     // Catch:{ all -> 0x038e }
        L_0x02ab:
            boolean r10 = r7.hasNext()     // Catch:{ all -> 0x038e }
            java.lang.String r13 = "data"
            java.lang.String r14 = "session_scoped"
            java.lang.String r4 = "filter_id"
            java.lang.String r15 = "audience_id"
            r24 = r3
            java.lang.String r3 = "app_id"
            if (r10 == 0) goto L_0x0392
            java.lang.Object r10 = r7.next()     // Catch:{ all -> 0x038e }
            com.google.android.gms.internal.measurement.p0 r10 = (com.google.android.gms.internal.measurement.C0593p0) r10     // Catch:{ all -> 0x038e }
            r8.n()     // Catch:{ all -> 0x038e }
            r8.m()     // Catch:{ all -> 0x038e }
            I2.D.d(r29)     // Catch:{ all -> 0x038e }
            I2.D.g(r10)     // Catch:{ all -> 0x038e }
            java.lang.String r25 = r10.r()     // Catch:{ all -> 0x038e }
            boolean r25 = r25.isEmpty()     // Catch:{ all -> 0x038e }
            if (r25 == 0) goto L_0x0305
            b3.Y r0 = r5.f8737f     // Catch:{ all -> 0x0239 }
            b3.C0389s0.l(r0)     // Catch:{ all -> 0x0239 }
            b3.W r0 = r0.j     // Catch:{ all -> 0x0239 }
            java.lang.String r3 = "Event filter had no event name. Audience definition ignored. appId, audienceId, filterId"
            b3.X r4 = b3.Y.u(r29)     // Catch:{ all -> 0x0239 }
            java.lang.Integer r5 = java.lang.Integer.valueOf(r6)     // Catch:{ all -> 0x0239 }
            boolean r7 = r10.p()     // Catch:{ all -> 0x0239 }
            if (r7 == 0) goto L_0x02f9
            int r7 = r10.q()     // Catch:{ all -> 0x0239 }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ all -> 0x0239 }
            goto L_0x02fa
        L_0x02f9:
            r7 = 0
        L_0x02fa:
            java.lang.String r7 = java.lang.String.valueOf(r7)     // Catch:{ all -> 0x0239 }
            r0.d(r3, r4, r5, r7)     // Catch:{ all -> 0x0239 }
            r26 = r1
            goto L_0x046a
        L_0x0305:
            r25 = r7
            byte[] r7 = r10.a()     // Catch:{ all -> 0x038e }
            r26 = r1
            android.content.ContentValues r1 = new android.content.ContentValues     // Catch:{ all -> 0x032b }
            r1.<init>()     // Catch:{ all -> 0x032b }
            r1.put(r3, r2)     // Catch:{ all -> 0x032b }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r6)     // Catch:{ all -> 0x032b }
            r1.put(r15, r3)     // Catch:{ all -> 0x032b }
            boolean r3 = r10.p()     // Catch:{ all -> 0x032b }
            if (r3 == 0) goto L_0x0330
            int r3 = r10.q()     // Catch:{ all -> 0x032b }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x032b }
            goto L_0x0331
        L_0x032b:
            r0 = move-exception
        L_0x032c:
            r3 = r28
            goto L_0x0630
        L_0x0330:
            r3 = 0
        L_0x0331:
            r1.put(r4, r3)     // Catch:{ all -> 0x032b }
            java.lang.String r3 = "event_name"
            java.lang.String r4 = r10.r()     // Catch:{ all -> 0x032b }
            r1.put(r3, r4)     // Catch:{ all -> 0x032b }
            boolean r3 = r10.z()     // Catch:{ all -> 0x032b }
            if (r3 == 0) goto L_0x034c
            boolean r3 = r10.A()     // Catch:{ all -> 0x032b }
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)     // Catch:{ all -> 0x032b }
            goto L_0x034d
        L_0x034c:
            r3 = 0
        L_0x034d:
            r1.put(r14, r3)     // Catch:{ all -> 0x032b }
            r1.put(r13, r7)     // Catch:{ all -> 0x032b }
            android.database.sqlite.SQLiteDatabase r3 = r8.d0()     // Catch:{ SQLiteException -> 0x037b }
            r4 = 0
            r7 = 5
            long r13 = r3.insertWithOnConflict(r11, r4, r1, r7)     // Catch:{ SQLiteException -> 0x037b }
            r3 = -1
            int r1 = (r13 > r3 ? 1 : (r13 == r3 ? 0 : -1))
            if (r1 != 0) goto L_0x0373
            b3.Y r1 = r5.f8737f     // Catch:{ SQLiteException -> 0x037b }
            b3.C0389s0.l(r1)     // Catch:{ SQLiteException -> 0x037b }
            b3.W r1 = r1.f8421g     // Catch:{ SQLiteException -> 0x037b }
            java.lang.String r3 = "Failed to insert event filter (got -1). appId"
            b3.X r4 = b3.Y.u(r29)     // Catch:{ SQLiteException -> 0x037b }
            r1.b(r4, r3)     // Catch:{ SQLiteException -> 0x037b }
        L_0x0373:
            r3 = r24
            r7 = r25
            r1 = r26
            goto L_0x02ab
        L_0x037b:
            r0 = move-exception
            b3.Y r1 = r5.f8737f     // Catch:{ all -> 0x032b }
            b3.C0389s0.l(r1)     // Catch:{ all -> 0x032b }
            b3.W r1 = r1.f8421g     // Catch:{ all -> 0x032b }
            java.lang.String r3 = "Error storing event filter. appId"
            b3.X r4 = b3.Y.u(r29)     // Catch:{ all -> 0x032b }
            r1.c(r4, r0, r3)     // Catch:{ all -> 0x032b }
            goto L_0x046a
        L_0x038e:
            r0 = move-exception
            r26 = r1
            goto L_0x032c
        L_0x0392:
            r26 = r1
            java.util.List r0 = r0.r()     // Catch:{ all -> 0x032b }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x032b }
        L_0x039c:
            boolean r1 = r0.hasNext()     // Catch:{ all -> 0x032b }
            if (r1 == 0) goto L_0x0491
            java.lang.Object r1 = r0.next()     // Catch:{ all -> 0x032b }
            com.google.android.gms.internal.measurement.w0 r1 = (com.google.android.gms.internal.measurement.C0627w0) r1     // Catch:{ all -> 0x032b }
            r8.n()     // Catch:{ all -> 0x032b }
            r8.m()     // Catch:{ all -> 0x032b }
            I2.D.d(r29)     // Catch:{ all -> 0x032b }
            I2.D.g(r1)     // Catch:{ all -> 0x032b }
            java.lang.String r7 = r1.r()     // Catch:{ all -> 0x032b }
            boolean r7 = r7.isEmpty()     // Catch:{ all -> 0x032b }
            if (r7 == 0) goto L_0x03e8
            b3.Y r0 = r5.f8737f     // Catch:{ all -> 0x032b }
            b3.C0389s0.l(r0)     // Catch:{ all -> 0x032b }
            b3.W r0 = r0.j     // Catch:{ all -> 0x032b }
            java.lang.String r3 = "Property filter had no property name. Audience definition ignored. appId, audienceId, filterId"
            b3.X r4 = b3.Y.u(r29)     // Catch:{ all -> 0x032b }
            java.lang.Integer r5 = java.lang.Integer.valueOf(r6)     // Catch:{ all -> 0x032b }
            boolean r7 = r1.p()     // Catch:{ all -> 0x032b }
            if (r7 == 0) goto L_0x03de
            int r1 = r1.q()     // Catch:{ all -> 0x032b }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x032b }
            goto L_0x03df
        L_0x03de:
            r1 = 0
        L_0x03df:
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch:{ all -> 0x032b }
            r0.d(r3, r4, r5, r1)     // Catch:{ all -> 0x032b }
            goto L_0x046a
        L_0x03e8:
            byte[] r7 = r1.a()     // Catch:{ all -> 0x032b }
            android.content.ContentValues r10 = new android.content.ContentValues     // Catch:{ all -> 0x032b }
            r10.<init>()     // Catch:{ all -> 0x032b }
            r10.put(r3, r2)     // Catch:{ all -> 0x032b }
            r25 = r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)     // Catch:{ all -> 0x032b }
            r10.put(r15, r0)     // Catch:{ all -> 0x032b }
            boolean r0 = r1.p()     // Catch:{ all -> 0x032b }
            if (r0 == 0) goto L_0x040c
            int r0 = r1.q()     // Catch:{ all -> 0x032b }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x032b }
            goto L_0x040d
        L_0x040c:
            r0 = 0
        L_0x040d:
            r10.put(r4, r0)     // Catch:{ all -> 0x032b }
            java.lang.String r0 = "property_name"
            r27 = r3
            java.lang.String r3 = r1.r()     // Catch:{ all -> 0x032b }
            r10.put(r0, r3)     // Catch:{ all -> 0x032b }
            boolean r0 = r1.v()     // Catch:{ all -> 0x032b }
            if (r0 == 0) goto L_0x042a
            boolean r0 = r1.w()     // Catch:{ all -> 0x032b }
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch:{ all -> 0x032b }
            goto L_0x042b
        L_0x042a:
            r0 = 0
        L_0x042b:
            r10.put(r14, r0)     // Catch:{ all -> 0x032b }
            r10.put(r13, r7)     // Catch:{ all -> 0x032b }
            android.database.sqlite.SQLiteDatabase r0 = r8.d0()     // Catch:{ SQLiteException -> 0x0452 }
            r1 = 0
            r3 = 5
            long r22 = r0.insertWithOnConflict(r12, r1, r10, r3)     // Catch:{ SQLiteException -> 0x0452 }
            r18 = -1
            int r0 = (r22 > r18 ? 1 : (r22 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x0454
            b3.Y r0 = r5.f8737f     // Catch:{ SQLiteException -> 0x0452 }
            b3.C0389s0.l(r0)     // Catch:{ SQLiteException -> 0x0452 }
            b3.W r0 = r0.f8421g     // Catch:{ SQLiteException -> 0x0452 }
            java.lang.String r1 = "Failed to insert property filter (got -1). appId"
            b3.X r3 = b3.Y.u(r29)     // Catch:{ SQLiteException -> 0x0452 }
            r0.b(r3, r1)     // Catch:{ SQLiteException -> 0x0452 }
            goto L_0x046a
        L_0x0452:
            r0 = move-exception
            goto L_0x045a
        L_0x0454:
            r0 = r25
            r3 = r27
            goto L_0x039c
        L_0x045a:
            b3.Y r1 = r5.f8737f     // Catch:{ all -> 0x032b }
            b3.C0389s0.l(r1)     // Catch:{ all -> 0x032b }
            b3.W r1 = r1.f8421g     // Catch:{ all -> 0x032b }
            java.lang.String r3 = "Error storing property filter. appId"
            b3.X r4 = b3.Y.u(r29)     // Catch:{ all -> 0x032b }
            r1.c(r4, r0, r3)     // Catch:{ all -> 0x032b }
        L_0x046a:
            r8.n()     // Catch:{ all -> 0x032b }
            r8.m()     // Catch:{ all -> 0x032b }
            I2.D.d(r29)     // Catch:{ all -> 0x032b }
            android.database.sqlite.SQLiteDatabase r0 = r8.d0()     // Catch:{ all -> 0x032b }
            java.lang.String r1 = java.lang.String.valueOf(r6)     // Catch:{ all -> 0x032b }
            java.lang.String[] r1 = new java.lang.String[]{r2, r1}     // Catch:{ all -> 0x032b }
            r3 = r21
            r0.delete(r12, r3, r1)     // Catch:{ all -> 0x032b }
            java.lang.String r1 = java.lang.String.valueOf(r6)     // Catch:{ all -> 0x032b }
            java.lang.String[] r1 = new java.lang.String[]{r2, r1}     // Catch:{ all -> 0x032b }
            r0.delete(r11, r3, r1)     // Catch:{ all -> 0x032b }
            r21 = r3
        L_0x0491:
            r3 = r24
            r1 = r26
            goto L_0x0206
        L_0x0497:
            r26 = r1
            r1 = 0
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch:{ all -> 0x032b }
            r0.<init>()     // Catch:{ all -> 0x032b }
            java.util.Iterator r3 = r9.iterator()     // Catch:{ all -> 0x032b }
        L_0x04a3:
            boolean r4 = r3.hasNext()     // Catch:{ all -> 0x032b }
            if (r4 == 0) goto L_0x04c3
            java.lang.Object r4 = r3.next()     // Catch:{ all -> 0x032b }
            com.google.android.gms.internal.measurement.n0 r4 = (com.google.android.gms.internal.measurement.C0583n0) r4     // Catch:{ all -> 0x032b }
            boolean r6 = r4.p()     // Catch:{ all -> 0x032b }
            if (r6 == 0) goto L_0x04be
            int r4 = r4.q()     // Catch:{ all -> 0x032b }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x032b }
            goto L_0x04bf
        L_0x04be:
            r4 = r1
        L_0x04bf:
            r0.add(r4)     // Catch:{ all -> 0x032b }
            goto L_0x04a3
        L_0x04c3:
            java.lang.String r1 = "("
            java.lang.String r3 = ")"
            java.lang.String r4 = "audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in "
            java.lang.String r6 = " order by rowid desc limit -1 offset ?)"
            I2.D.d(r29)     // Catch:{ all -> 0x032b }
            r8.n()     // Catch:{ all -> 0x032b }
            r8.m()     // Catch:{ all -> 0x032b }
            android.database.sqlite.SQLiteDatabase r7 = r8.d0()     // Catch:{ all -> 0x032b }
            java.lang.String r9 = "select count(1) from audience_filter_values where app_id=?"
            java.lang.String[] r10 = new java.lang.String[]{r29}     // Catch:{ SQLiteException -> 0x0566 }
            long r8 = r8.I(r9, r10)     // Catch:{ SQLiteException -> 0x0566 }
            b3.g r5 = r5.f8735d     // Catch:{ all -> 0x032b }
            b3.G r10 = b3.H.f8139V     // Catch:{ all -> 0x032b }
            int r5 = r5.u(r2, r10)     // Catch:{ all -> 0x032b }
            r10 = 2000(0x7d0, float:2.803E-42)
            int r5 = java.lang.Math.min(r10, r5)     // Catch:{ all -> 0x032b }
            r10 = 0
            int r5 = java.lang.Math.max(r10, r5)     // Catch:{ all -> 0x032b }
            long r11 = (long) r5     // Catch:{ all -> 0x032b }
            int r13 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r13 > 0) goto L_0x04fc
            goto L_0x0577
        L_0x04fc:
            java.util.ArrayList r8 = new java.util.ArrayList     // Catch:{ all -> 0x032b }
            r8.<init>()     // Catch:{ all -> 0x032b }
            r13 = 0
        L_0x0502:
            int r9 = r0.size()     // Catch:{ all -> 0x032b }
            if (r13 >= r9) goto L_0x051e
            java.lang.Object r9 = r0.get(r13)     // Catch:{ all -> 0x032b }
            java.lang.Integer r9 = (java.lang.Integer) r9     // Catch:{ all -> 0x032b }
            if (r9 == 0) goto L_0x0577
            int r9 = r9.intValue()     // Catch:{ all -> 0x032b }
            java.lang.String r9 = java.lang.Integer.toString(r9)     // Catch:{ all -> 0x032b }
            r8.add(r9)     // Catch:{ all -> 0x032b }
            int r13 = r13 + 1
            goto L_0x0502
        L_0x051e:
            java.lang.String r0 = ","
            java.lang.String r0 = android.text.TextUtils.join(r0, r8)     // Catch:{ all -> 0x032b }
            java.lang.String r8 = java.lang.String.valueOf(r0)     // Catch:{ all -> 0x032b }
            int r8 = r8.length()     // Catch:{ all -> 0x032b }
            int r8 = r8 + 2
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ all -> 0x032b }
            r9.<init>(r8)     // Catch:{ all -> 0x032b }
            r9.append(r1)     // Catch:{ all -> 0x032b }
            r9.append(r0)     // Catch:{ all -> 0x032b }
            r9.append(r3)     // Catch:{ all -> 0x032b }
            java.lang.String r0 = r9.toString()     // Catch:{ all -> 0x032b }
            java.lang.String r1 = "audience_filter_values"
            int r3 = r0.length()     // Catch:{ all -> 0x032b }
            int r3 = r3 + 140
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x032b }
            r8.<init>(r3)     // Catch:{ all -> 0x032b }
            r8.append(r4)     // Catch:{ all -> 0x032b }
            r8.append(r0)     // Catch:{ all -> 0x032b }
            r8.append(r6)     // Catch:{ all -> 0x032b }
            java.lang.String r0 = r8.toString()     // Catch:{ all -> 0x032b }
            java.lang.String r3 = java.lang.Integer.toString(r5)     // Catch:{ all -> 0x032b }
            java.lang.String[] r3 = new java.lang.String[]{r2, r3}     // Catch:{ all -> 0x032b }
            r7.delete(r1, r0, r3)     // Catch:{ all -> 0x032b }
            goto L_0x0577
        L_0x0566:
            r0 = move-exception
            b3.Y r1 = r5.f8737f     // Catch:{ all -> 0x032b }
            b3.C0389s0.l(r1)     // Catch:{ all -> 0x032b }
            b3.W r1 = r1.f8421g     // Catch:{ all -> 0x032b }
            java.lang.String r3 = "Database error querying filters. appId"
            b3.X r4 = b3.Y.u(r29)     // Catch:{ all -> 0x032b }
            r1.c(r4, r0, r3)     // Catch:{ all -> 0x032b }
        L_0x0577:
            r26.setTransactionSuccessful()     // Catch:{ all -> 0x032b }
            r26.endTransaction()
            r20.b()     // Catch:{ RuntimeException -> 0x059c }
            r1 = r20
            com.google.android.gms.internal.measurement.h2 r0 = r1.f13543b     // Catch:{ RuntimeException -> 0x0598 }
            com.google.android.gms.internal.measurement.G0 r0 = (com.google.android.gms.internal.measurement.G0) r0     // Catch:{ RuntimeException -> 0x0598 }
            r0.I()     // Catch:{ RuntimeException -> 0x0598 }
            com.google.android.gms.internal.measurement.h2 r0 = r1.e()     // Catch:{ RuntimeException -> 0x0598 }
            com.google.android.gms.internal.measurement.G0 r0 = (com.google.android.gms.internal.measurement.G0) r0     // Catch:{ RuntimeException -> 0x0598 }
            byte[] r0 = r0.a()     // Catch:{ RuntimeException -> 0x0598 }
            r3 = r28
        L_0x0595:
            r4 = r17
            goto L_0x05b7
        L_0x0598:
            r0 = move-exception
        L_0x0599:
            r3 = r28
            goto L_0x05a0
        L_0x059c:
            r0 = move-exception
            r1 = r20
            goto L_0x0599
        L_0x05a0:
            java.lang.Object r4 = r3.f2148b
            b3.s0 r4 = (b3.C0389s0) r4
            b3.Y r4 = r4.f8737f
            b3.C0389s0.l(r4)
            b3.X r5 = b3.Y.u(r29)
            java.lang.String r6 = "Unable to serialize reduced-size config. Storing full config instead. appId"
            b3.W r4 = r4.j
            r4.c(r5, r0, r6)
            r0 = r30
            goto L_0x0595
        L_0x05b7:
            b3.o r4 = r4.f8238c
            b3.K1.S(r4)
            java.lang.Object r5 = r4.f2148b
            b3.s0 r5 = (b3.C0389s0) r5
            I2.D.d(r29)
            r4.m()
            r4.n()
            android.content.ContentValues r6 = new android.content.ContentValues
            r6.<init>()
            java.lang.String r7 = "remote_config"
            r6.put(r7, r0)
            java.lang.String r0 = "config_last_modified_time"
            r7 = r31
            r6.put(r0, r7)
            java.lang.String r0 = "e_tag"
            r7 = r32
            r6.put(r0, r7)
            android.database.sqlite.SQLiteDatabase r0 = r4.d0()     // Catch:{ SQLiteException -> 0x0609 }
            java.lang.String r4 = "apps"
            java.lang.String r7 = "app_id = ?"
            java.lang.String[] r8 = new java.lang.String[]{r29}     // Catch:{ SQLiteException -> 0x0609 }
            int r0 = r0.update(r4, r6, r7, r8)     // Catch:{ SQLiteException -> 0x0609 }
            long r6 = (long) r0     // Catch:{ SQLiteException -> 0x0609 }
            r8 = 0
            int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r0 != 0) goto L_0x061a
            b3.Y r0 = r5.f8737f     // Catch:{ SQLiteException -> 0x0609 }
            b3.C0389s0.l(r0)     // Catch:{ SQLiteException -> 0x0609 }
            b3.W r0 = r0.f8421g     // Catch:{ SQLiteException -> 0x0609 }
            java.lang.String r4 = "Failed to update remote config (got 0). appId"
            b3.X r6 = b3.Y.u(r29)     // Catch:{ SQLiteException -> 0x0609 }
            r0.b(r6, r4)     // Catch:{ SQLiteException -> 0x0609 }
            goto L_0x061a
        L_0x0609:
            r0 = move-exception
            b3.Y r4 = r5.f8737f
            b3.C0389s0.l(r4)
            b3.X r5 = b3.Y.u(r29)
            java.lang.String r6 = "Error storing remote config. appId"
            b3.W r4 = r4.f8421g
            r4.c(r5, r0, r6)
        L_0x061a:
            r1.b()
            com.google.android.gms.internal.measurement.h2 r0 = r1.f13543b
            com.google.android.gms.internal.measurement.G0 r0 = (com.google.android.gms.internal.measurement.G0) r0
            r0.J()
            com.google.android.gms.internal.measurement.h2 r0 = r1.e()
            com.google.android.gms.internal.measurement.G0 r0 = (com.google.android.gms.internal.measurement.G0) r0
            r1 = r16
            r1.put(r2, r0)
            return
        L_0x0630:
            r26.endTransaction()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.C0369l0.A(java.lang.String, byte[], java.lang.String, java.lang.String):void");
    }

    public final boolean B(String str, String str2) {
        Boolean bool;
        m();
        s(str);
        if ("1".equals(b(str, "measurement.upload.blacklist_internal")) && P1.L(str2)) {
            return true;
        }
        if ("1".equals(b(str, "measurement.upload.blacklist_public")) && P1.l0(str2)) {
            return true;
        }
        Map map = (Map) this.f8637g.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean C(String str, String str2) {
        Boolean bool;
        m();
        s(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map map = (Map) this.f8638h.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final int D(String str, String str2) {
        Integer num;
        m();
        s(str);
        Map map = (Map) this.j.get(str);
        if (map == null || (num = (Integer) map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    public final boolean E(String str) {
        m();
        s(str);
        e eVar = this.f8636f;
        if (eVar.get(str) == null) {
            return false;
        }
        if (((Set) eVar.get(str)).contains("os_version") || ((Set) eVar.get(str)).contains("device_info")) {
            return true;
        }
        return false;
    }

    public final boolean F(String str) {
        m();
        s(str);
        e eVar = this.f8636f;
        if (eVar.get(str) == null || !((Set) eVar.get(str)).contains("app_instance_id")) {
            return false;
        }
        return true;
    }

    public final boolean G(String str, D0 d02) {
        m();
        s(str);
        B0 H8 = H(str);
        if (H8 == null) {
            return false;
        }
        Iterator it = H8.p().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C0637y0 y0Var = (C0637y0) it.next();
            if (d02 == x(y0Var.p())) {
                if (y0Var.q() == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    public final B0 H(String str) {
        m();
        s(str);
        G0 y8 = y(str);
        if (y8 == null || !y8.B()) {
            return null;
        }
        return y8.C();
    }

    public final String b(String str, String str2) {
        m();
        s(str);
        Map map = (Map) this.f8635e.get(str);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }

    public final B0 q(String str, D0 d02) {
        m();
        s(str);
        B0 H8 = H(str);
        B0 b02 = B0.UNINITIALIZED;
        if (H8 == null) {
            return b02;
        }
        for (C0637y0 y0Var : H8.u()) {
            if (x(y0Var.p()) == d02) {
                int q5 = y0Var.q() - 1;
                if (q5 == 1) {
                    return B0.GRANTED;
                }
                if (q5 != 2) {
                    return b02;
                }
                return B0.DENIED;
            }
        }
        return b02;
    }

    public final boolean r(String str) {
        m();
        s(str);
        B0 H8 = H(str);
        if (H8 == null) {
            return false;
        }
        for (C0637y0 y0Var : H8.p()) {
            if (y0Var.p() == 3 && y0Var.r() == 3) {
                return true;
            }
        }
        return false;
    }

    public final void s(String str) {
        n();
        m();
        D.d(str);
        e eVar = this.f8639i;
        if (eVar.get(str) == null) {
            C0377o oVar = this.f8030c.f8238c;
            K1.S(oVar);
            c u02 = oVar.u0(str);
            e eVar2 = this.f8644o;
            e eVar3 = this.f8643n;
            e eVar4 = this.f8642m;
            e eVar5 = this.f8635e;
            if (u02 == null) {
                eVar5.put(str, (Object) null);
                this.f8637g.put(str, (Object) null);
                this.f8636f.put(str, (Object) null);
                this.f8638h.put(str, (Object) null);
                eVar.put(str, (Object) null);
                eVar4.put(str, (Object) null);
                eVar3.put(str, (Object) null);
                eVar2.put(str, (Object) null);
                this.j.put(str, (Object) null);
                return;
            }
            F0 f02 = (F0) v(str, (byte[]) u02.f463b).i();
            t(str, f02);
            eVar5.put(str, w((G0) f02.e()));
            eVar.put(str, (G0) f02.e());
            u(str, (G0) f02.e());
            eVar4.put(str, ((G0) f02.f13543b).A());
            eVar3.put(str, (String) u02.f464c);
            eVar2.put(str, (String) u02.f465d);
        }
    }

    public final void t(String str, F0 f02) {
        HashSet hashSet = new HashSet();
        i iVar = new i(0);
        i iVar2 = new i(0);
        i iVar3 = new i(0);
        for (C0 p5 : Collections.unmodifiableList(((G0) f02.f13543b).z())) {
            hashSet.add(p5.p());
        }
        for (int i6 = 0; i6 < ((G0) f02.f13543b).u(); i6++) {
            D0 d02 = (D0) ((G0) f02.f13543b).v(i6).i();
            boolean isEmpty = d02.h().isEmpty();
            C0389s0 s0Var = (C0389s0) this.f2148b;
            if (isEmpty) {
                Y y8 = s0Var.f8737f;
                C0389s0.l(y8);
                y8.j.a("EventConfig contained null event name");
            } else {
                String h5 = d02.h();
                String g5 = F0.g(d02.h(), F0.f8077a, F0.f8079c);
                if (!TextUtils.isEmpty(g5)) {
                    d02.b();
                    ((E0) d02.f13543b).w(g5);
                    f02.b();
                    ((G0) f02.f13543b).H(i6, (E0) d02.e());
                }
                if (((E0) d02.f13543b).q() && ((E0) d02.f13543b).r()) {
                    iVar.put(h5, Boolean.TRUE);
                }
                if (((E0) d02.f13543b).s() && ((E0) d02.f13543b).t()) {
                    iVar2.put(d02.h(), Boolean.TRUE);
                }
                if (((E0) d02.f13543b).u()) {
                    if (((E0) d02.f13543b).v() < 2 || ((E0) d02.f13543b).v() > 65535) {
                        Y y9 = s0Var.f8737f;
                        C0389s0.l(y9);
                        y9.j.c(d02.h(), Integer.valueOf(((E0) d02.f13543b).v()), "Invalid sampling rate. Event name, sample rate");
                    } else {
                        iVar3.put(d02.h(), Integer.valueOf(((E0) d02.f13543b).v()));
                    }
                }
            }
        }
        this.f8636f.put(str, hashSet);
        this.f8637g.put(str, iVar);
        this.f8638h.put(str, iVar2);
        this.j.put(str, iVar3);
    }

    public final void u(String str, G0 g0) {
        if (g0.y() != 0) {
            C0389s0 s0Var = (C0389s0) this.f2148b;
            Y y8 = s0Var.f8737f;
            C0389s0.l(y8);
            y8.f8428o.b(Integer.valueOf(g0.y()), "EES programs found");
            C0628w1 w1Var = (C0628w1) g0.x().get(0);
            try {
                com.google.android.gms.internal.measurement.D d9 = new com.google.android.gms.internal.measurement.D();
                ((HashMap) ((C0624v2) d9.f13213a.f2686e).f13659a).put("internal.remoteConfig", new C0366k0(this, str, 2));
                ((HashMap) ((C0624v2) d9.f13213a.f2686e).f13659a).put("internal.appMetadata", new C0366k0(this, str, 0));
                ((HashMap) ((C0624v2) d9.f13213a.f2686e).f13659a).put("internal.logger", new a(this, 1));
                d9.b(w1Var);
                this.f8640k.k(str, d9);
                Y y9 = s0Var.f8737f;
                C0389s0.l(y9);
                y9.f8428o.c(str, Integer.valueOf(w1Var.q().q()), "EES program loaded for appId, activities");
                for (C0623v1 p5 : w1Var.q().p()) {
                    Y y10 = s0Var.f8737f;
                    C0389s0.l(y10);
                    y10.f8428o.b(p5.p(), "EES program activity");
                }
            } catch (P unused) {
                Y y11 = ((C0389s0) this.f2148b).f8737f;
                C0389s0.l(y11);
                y11.f8421g.b(str, "Failed to load EES program. appId");
            }
        } else {
            C0363j0 j0Var = this.f8640k;
            j0Var.getClass();
            k.f(str, "key");
            synchronized (((C0334A) j0Var.f1846g)) {
                K k2 = (K) j0Var.f1845f;
                k2.getClass();
                Object remove = k2.f2198a.remove(str);
                if (remove != null) {
                    int i6 = j0Var.f1842c;
                    w0.l(str, remove);
                    j0Var.f1842c = i6 - 1;
                }
            }
        }
    }

    public final G0 v(String str, byte[] bArr) {
        Long l5;
        C0389s0 s0Var = (C0389s0) this.f2148b;
        if (bArr == null) {
            return G0.G();
        }
        try {
            G0 g0 = (G0) ((F0) C0342c0.Z(G0.F(), bArr)).e();
            Y y8 = s0Var.f8737f;
            C0389s0.l(y8);
            W w7 = y8.f8428o;
            String str2 = null;
            if (g0.p()) {
                l5 = Long.valueOf(g0.q());
            } else {
                l5 = null;
            }
            if (g0.r()) {
                str2 = g0.s();
            }
            w7.c(l5, str2, "Parsed config. version, gmp_app_id");
            return g0;
        } catch (C0600q2 e9) {
            Y y9 = s0Var.f8737f;
            C0389s0.l(y9);
            y9.j.c(Y.u(str), e9, "Unable to merge remote config. appId");
            return G0.G();
        } catch (RuntimeException e10) {
            Y y10 = s0Var.f8737f;
            C0389s0.l(y10);
            y10.j.c(Y.u(str), e10, "Unable to merge remote config. appId");
            return G0.G();
        }
    }

    public final G0 y(String str) {
        n();
        m();
        D.d(str);
        s(str);
        return (G0) this.f8639i.get(str);
    }

    public final String z(String str) {
        m();
        s(str);
        return (String) this.f8642m.get(str);
    }

    public final void p() {
    }
}
