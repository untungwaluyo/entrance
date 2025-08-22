package l1;

import A1.c;
import O2.a;
import X0.l;
import c1.C0432a;
import c1.C0436e;
import c1.C0443l;
import c1.E;
import c1.G;
import c1.I;
import kotlin.jvm.internal.k;

public final class q {

    /* renamed from: y  reason: collision with root package name */
    public static final l f20383y = new l(26);

    /* renamed from: a  reason: collision with root package name */
    public final String f20384a;

    /* renamed from: b  reason: collision with root package name */
    public I f20385b;

    /* renamed from: c  reason: collision with root package name */
    public final String f20386c;

    /* renamed from: d  reason: collision with root package name */
    public final String f20387d;

    /* renamed from: e  reason: collision with root package name */
    public C0443l f20388e;

    /* renamed from: f  reason: collision with root package name */
    public final C0443l f20389f;

    /* renamed from: g  reason: collision with root package name */
    public final long f20390g;

    /* renamed from: h  reason: collision with root package name */
    public long f20391h;

    /* renamed from: i  reason: collision with root package name */
    public long f20392i;
    public C0436e j;

    /* renamed from: k  reason: collision with root package name */
    public final int f20393k;

    /* renamed from: l  reason: collision with root package name */
    public final C0432a f20394l;

    /* renamed from: m  reason: collision with root package name */
    public final long f20395m;

    /* renamed from: n  reason: collision with root package name */
    public long f20396n;

    /* renamed from: o  reason: collision with root package name */
    public final long f20397o;

    /* renamed from: p  reason: collision with root package name */
    public final long f20398p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f20399q;

    /* renamed from: r  reason: collision with root package name */
    public final E f20400r;

    /* renamed from: s  reason: collision with root package name */
    public final int f20401s;

    /* renamed from: t  reason: collision with root package name */
    public final int f20402t;

    /* renamed from: u  reason: collision with root package name */
    public final long f20403u;

    /* renamed from: v  reason: collision with root package name */
    public final int f20404v;

    /* renamed from: w  reason: collision with root package name */
    public final int f20405w;
    public String x;

    static {
        k.e(G.c("WorkSpec"), "tagWithPrefix(\"WorkSpec\")");
    }

    public q(String str, I i6, String str2, String str3, C0443l lVar, C0443l lVar2, long j5, long j9, long j10, C0436e eVar, int i9, C0432a aVar, long j11, long j12, long j13, long j14, boolean z9, E e9, int i10, int i11, long j15, int i12, int i13, String str4) {
        C0443l lVar3 = lVar;
        C0443l lVar4 = lVar2;
        C0436e eVar2 = eVar;
        C0432a aVar2 = aVar;
        E e10 = e9;
        k.f(str, "id");
        k.f(i6, "state");
        k.f(str2, "workerClassName");
        k.f(str3, "inputMergerClassName");
        k.f(lVar3, "input");
        k.f(lVar4, "output");
        k.f(eVar2, "constraints");
        k.f(aVar2, "backoffPolicy");
        k.f(e10, "outOfQuotaPolicy");
        this.f20384a = str;
        this.f20385b = i6;
        this.f20386c = str2;
        this.f20387d = str3;
        this.f20388e = lVar3;
        this.f20389f = lVar4;
        this.f20390g = j5;
        this.f20391h = j9;
        this.f20392i = j10;
        this.j = eVar2;
        this.f20393k = i9;
        this.f20394l = aVar2;
        this.f20395m = j11;
        this.f20396n = j12;
        this.f20397o = j13;
        this.f20398p = j14;
        this.f20399q = z9;
        this.f20400r = e10;
        this.f20401s = i10;
        this.f20402t = i11;
        this.f20403u = j15;
        this.f20404v = i12;
        this.f20405w = i13;
        this.x = str4;
    }

    public static q b(q qVar, String str, I i6, String str2, C0443l lVar, int i9, long j5, int i10, int i11, long j9, int i12, int i13) {
        String str3;
        I i14;
        String str4;
        C0443l lVar2;
        int i15;
        long j10;
        int i16;
        boolean z9;
        int i17;
        long j11;
        int i18;
        q qVar2 = qVar;
        int i19 = i13;
        if ((i19 & 1) != 0) {
            str3 = qVar2.f20384a;
        } else {
            str3 = str;
        }
        if ((i19 & 2) != 0) {
            i14 = qVar2.f20385b;
        } else {
            i14 = i6;
        }
        if ((i19 & 4) != 0) {
            str4 = qVar2.f20386c;
        } else {
            str4 = str2;
        }
        String str5 = qVar2.f20387d;
        if ((i19 & 16) != 0) {
            lVar2 = qVar2.f20388e;
        } else {
            lVar2 = lVar;
        }
        C0443l lVar3 = qVar2.f20389f;
        long j12 = qVar2.f20390g;
        long j13 = qVar2.f20391h;
        long j14 = qVar2.f20392i;
        C0436e eVar = qVar2.j;
        if ((i19 & 1024) != 0) {
            i15 = qVar2.f20393k;
        } else {
            i15 = i9;
        }
        C0432a aVar = qVar2.f20394l;
        long j15 = j14;
        long j16 = qVar2.f20395m;
        if ((i19 & 8192) != 0) {
            j10 = qVar2.f20396n;
        } else {
            j10 = j5;
        }
        long j17 = qVar2.f20397o;
        long j18 = qVar2.f20398p;
        boolean z10 = qVar2.f20399q;
        E e9 = qVar2.f20400r;
        if ((i19 & 262144) != 0) {
            z9 = z10;
            i16 = qVar2.f20401s;
        } else {
            z9 = z10;
            i16 = i10;
        }
        if ((524288 & i19) != 0) {
            i17 = qVar2.f20402t;
        } else {
            i17 = i11;
        }
        long j19 = j13;
        if ((1048576 & i19) != 0) {
            j11 = qVar2.f20403u;
        } else {
            j11 = j9;
        }
        if ((i19 & 2097152) != 0) {
            i18 = qVar2.f20404v;
        } else {
            i18 = i12;
        }
        int i20 = qVar2.f20405w;
        String str6 = qVar2.x;
        qVar.getClass();
        k.f(str3, "id");
        k.f(i14, "state");
        k.f(str4, "workerClassName");
        k.f(str5, "inputMergerClassName");
        k.f(lVar2, "input");
        k.f(lVar3, "output");
        k.f(eVar, "constraints");
        k.f(aVar, "backoffPolicy");
        k.f(e9, "outOfQuotaPolicy");
        String str7 = str6;
        return new q(str3, i14, str4, str5, lVar2, lVar3, j12, j19, j15, eVar, i15, aVar, j16, j10, j17, j18, z9, e9, i16, i17, j11, i18, i20, str7);
    }

    public final long a() {
        boolean z9;
        if (this.f20385b != I.f8974a || this.f20393k <= 0) {
            z9 = false;
        } else {
            z9 = true;
        }
        return a.a(z9, this.f20393k, this.f20394l, this.f20395m, this.f20396n, this.f20401s, d(), this.f20390g, this.f20392i, this.f20391h, this.f20403u);
    }

    public final boolean c() {
        return !k.a(C0436e.j, this.j);
    }

    public final boolean d() {
        if (this.f20391h != 0) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        if (k.a(this.f20384a, qVar.f20384a) && this.f20385b == qVar.f20385b && k.a(this.f20386c, qVar.f20386c) && k.a(this.f20387d, qVar.f20387d) && k.a(this.f20388e, qVar.f20388e) && k.a(this.f20389f, qVar.f20389f) && this.f20390g == qVar.f20390g && this.f20391h == qVar.f20391h && this.f20392i == qVar.f20392i && k.a(this.j, qVar.j) && this.f20393k == qVar.f20393k && this.f20394l == qVar.f20394l && this.f20395m == qVar.f20395m && this.f20396n == qVar.f20396n && this.f20397o == qVar.f20397o && this.f20398p == qVar.f20398p && this.f20399q == qVar.f20399q && this.f20400r == qVar.f20400r && this.f20401s == qVar.f20401s && this.f20402t == qVar.f20402t && this.f20403u == qVar.f20403u && this.f20404v == qVar.f20404v && this.f20405w == qVar.f20405w && k.a(this.x, qVar.x)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int i9;
        int hashCode = this.f20385b.hashCode();
        int d9 = c.d(this.f20387d, c.d(this.f20386c, (hashCode + (this.f20384a.hashCode() * 31)) * 31, 31), 31);
        int hashCode2 = this.f20389f.hashCode();
        long j5 = this.f20390g;
        long j9 = this.f20391h;
        long j10 = this.f20392i;
        int hashCode3 = this.j.hashCode();
        int hashCode4 = this.f20394l.hashCode();
        long j11 = this.f20395m;
        long j12 = this.f20396n;
        long j13 = this.f20397o;
        long j14 = this.f20398p;
        int hashCode5 = (((((((((hashCode4 + ((((hashCode3 + ((((((((hashCode2 + ((this.f20388e.hashCode() + d9) * 31)) * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31) + ((int) (j9 ^ (j9 >>> 32)))) * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31)) * 31) + this.f20393k) * 31)) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 31) + ((int) (j12 ^ (j12 >>> 32)))) * 31) + ((int) (j13 ^ (j13 >>> 32)))) * 31) + ((int) (j14 ^ (j14 >>> 32)))) * 31;
        if (this.f20399q) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        int hashCode6 = this.f20400r.hashCode();
        long j15 = this.f20403u;
        int i10 = (((((((((((hashCode6 + ((hashCode5 + i6) * 31)) * 31) + this.f20401s) * 31) + this.f20402t) * 31) + ((int) ((j15 >>> 32) ^ j15))) * 31) + this.f20404v) * 31) + this.f20405w) * 31;
        String str = this.x;
        if (str == null) {
            i9 = 0;
        } else {
            i9 = str.hashCode();
        }
        return i10 + i9;
    }

    public final String toString() {
        return "{WorkSpec: " + this.f20384a + '}';
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ q(java.lang.String r36, c1.I r37, java.lang.String r38, java.lang.String r39, c1.C0443l r40, c1.C0443l r41, long r42, long r44, long r46, c1.C0436e r48, int r49, c1.C0432a r50, long r51, long r53, long r55, long r57, boolean r59, c1.E r60, int r61, long r62, int r64, int r65, java.lang.String r66, int r67) {
        /*
            r35 = this;
            r0 = r67
            r1 = r0 & 2
            if (r1 == 0) goto L_0x000a
            c1.I r1 = c1.I.f8974a
            r4 = r1
            goto L_0x000c
        L_0x000a:
            r4 = r37
        L_0x000c:
            r1 = r0 & 8
            if (r1 == 0) goto L_0x0018
            java.lang.Class<androidx.work.OverwritingInputMerger> r1 = androidx.work.OverwritingInputMerger.class
            java.lang.String r1 = r1.getName()
            r6 = r1
            goto L_0x001a
        L_0x0018:
            r6 = r39
        L_0x001a:
            r1 = r0 & 16
            if (r1 == 0) goto L_0x0022
            c1.l r1 = c1.C0443l.f9036c
            r7 = r1
            goto L_0x0024
        L_0x0022:
            r7 = r40
        L_0x0024:
            r1 = r0 & 32
            if (r1 == 0) goto L_0x002c
            c1.l r1 = c1.C0443l.f9036c
            r8 = r1
            goto L_0x002e
        L_0x002c:
            r8 = r41
        L_0x002e:
            r1 = r0 & 64
            r2 = 0
            if (r1 == 0) goto L_0x0036
            r9 = r2
            goto L_0x0038
        L_0x0036:
            r9 = r42
        L_0x0038:
            r1 = r0 & 128(0x80, float:1.794E-43)
            if (r1 == 0) goto L_0x003e
            r11 = r2
            goto L_0x0040
        L_0x003e:
            r11 = r44
        L_0x0040:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L_0x0046
            r13 = r2
            goto L_0x0048
        L_0x0046:
            r13 = r46
        L_0x0048:
            r1 = r0 & 512(0x200, float:7.175E-43)
            if (r1 == 0) goto L_0x0050
            c1.e r1 = c1.C0436e.j
            r15 = r1
            goto L_0x0052
        L_0x0050:
            r15 = r48
        L_0x0052:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            r5 = 0
            if (r1 == 0) goto L_0x005a
            r16 = 0
            goto L_0x005c
        L_0x005a:
            r16 = r49
        L_0x005c:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L_0x0065
            c1.a r1 = c1.C0432a.f9000a
            r17 = r1
            goto L_0x0067
        L_0x0065:
            r17 = r50
        L_0x0067:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L_0x006e
            r18 = 30000(0x7530, double:1.4822E-319)
            goto L_0x0070
        L_0x006e:
            r18 = r51
        L_0x0070:
            r1 = r0 & 8192(0x2000, float:1.14794E-41)
            r20 = -1
            if (r1 == 0) goto L_0x0079
            r22 = r20
            goto L_0x007b
        L_0x0079:
            r22 = r53
        L_0x007b:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L_0x0082
            r24 = r2
            goto L_0x0084
        L_0x0082:
            r24 = r55
        L_0x0084:
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x008d
            r26 = r20
            goto L_0x008f
        L_0x008d:
            r26 = r57
        L_0x008f:
            r1 = 65536(0x10000, float:9.18355E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x0096
            r1 = 0
            goto L_0x0098
        L_0x0096:
            r1 = r59
        L_0x0098:
            r2 = 131072(0x20000, float:1.83671E-40)
            r2 = r2 & r0
            if (r2 == 0) goto L_0x00a2
            c1.E r2 = c1.E.f8963a
            r28 = r2
            goto L_0x00a4
        L_0x00a2:
            r28 = r60
        L_0x00a4:
            r2 = 262144(0x40000, float:3.67342E-40)
            r2 = r2 & r0
            if (r2 == 0) goto L_0x00ac
            r30 = 0
            goto L_0x00ae
        L_0x00ac:
            r30 = r61
        L_0x00ae:
            r2 = 1048576(0x100000, float:1.469368E-39)
            r2 = r2 & r0
            if (r2 == 0) goto L_0x00bb
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r31 = r2
            goto L_0x00bd
        L_0x00bb:
            r31 = r62
        L_0x00bd:
            r2 = 2097152(0x200000, float:2.938736E-39)
            r2 = r2 & r0
            if (r2 == 0) goto L_0x00c5
            r33 = 0
            goto L_0x00c7
        L_0x00c5:
            r33 = r64
        L_0x00c7:
            r2 = 4194304(0x400000, float:5.877472E-39)
            r2 = r2 & r0
            if (r2 == 0) goto L_0x00d1
            r2 = -256(0xffffffffffffff00, float:NaN)
            r34 = -256(0xffffffffffffff00, float:NaN)
            goto L_0x00d3
        L_0x00d1:
            r34 = r65
        L_0x00d3:
            r2 = 8388608(0x800000, float:1.17549435E-38)
            r0 = r0 & r2
            if (r0 == 0) goto L_0x00da
            r0 = 0
            goto L_0x00dc
        L_0x00da:
            r0 = r66
        L_0x00dc:
            r29 = 0
            r2 = r35
            r3 = r36
            r5 = r38
            r20 = r22
            r22 = r24
            r24 = r26
            r26 = r1
            r27 = r28
            r28 = r30
            r30 = r31
            r32 = r33
            r33 = r34
            r34 = r0
            r2.<init>((java.lang.String) r3, (c1.I) r4, (java.lang.String) r5, (java.lang.String) r6, (c1.C0443l) r7, (c1.C0443l) r8, (long) r9, (long) r11, (long) r13, (c1.C0436e) r15, (int) r16, (c1.C0432a) r17, (long) r18, (long) r20, (long) r22, (long) r24, (boolean) r26, (c1.E) r27, (int) r28, (int) r29, (long) r30, (int) r32, (int) r33, (java.lang.String) r34)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l1.q.<init>(java.lang.String, c1.I, java.lang.String, java.lang.String, c1.l, c1.l, long, long, long, c1.e, int, c1.a, long, long, long, long, boolean, c1.E, int, long, int, int, java.lang.String, int):void");
    }
}
