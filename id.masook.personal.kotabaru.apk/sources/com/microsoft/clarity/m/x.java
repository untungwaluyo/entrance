package com.microsoft.clarity.m;

import I7.n;
import I7.o;
import V3.b;
import a8.C0271a;
import a8.C0273c;
import com.microsoft.clarity.d.a;
import com.microsoft.clarity.d.d;
import com.microsoft.clarity.f.e;
import com.microsoft.clarity.g.d0;
import com.microsoft.clarity.g.e0;
import com.microsoft.clarity.p.c;
import java.io.File;
import java.io.FileOutputStream;
import java.security.DigestOutputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

public final class x implements b {

    /* renamed from: c  reason: collision with root package name */
    public static final List f15196c;

    /* renamed from: d  reason: collision with root package name */
    public static final Set f15197d;

    /* renamed from: a  reason: collision with root package name */
    public final e0 f15198a;

    /* renamed from: b  reason: collision with root package name */
    public final c f15199b;

    static {
        List G9 = b.G(new C0271a(48, 57, 1), new C0271a(1632, 1641, 1), new C0271a(1776, 1785, 1), new C0271a(1984, 1993, 1), new C0271a(2406, 2415, 1), new C0271a(2534, 2543, 1), new C0271a(2662, 2671, 1), new C0271a(2790, 2799, 1), new C0271a(2918, 2927, 1), new C0271a(3046, 3055, 1), new C0271a(3174, 3183, 1), new C0271a(3302, 3311, 1), new C0271a(3430, 3439, 1), new C0271a(3558, 3567, 1), new C0271a(3664, 3673, 1), new C0271a(3792, 3801, 1), new C0271a(3872, 3881, 1), new C0271a(4160, 4169, 1), new C0271a(4240, 4249, 1), new C0271a(6112, 6121, 1), new C0271a(6160, 6169, 1), new C0271a(6470, 6479, 1), new C0271a(6608, 6617, 1), new C0271a(6784, 6793, 1), new C0271a(6800, 6809, 1), new C0271a(6992, 7001, 1), new C0271a(7088, 7097, 1), new C0271a(7232, 7241, 1), new C0271a(7248, 7257, 1), new C0271a(42528, 42537, 1), new C0271a(43216, 43225, 1), new C0271a(43264, 43273, 1), new C0271a(43472, 43481, 1), new C0271a(43504, 43513, 1), new C0271a(43600, 43609, 1), new C0271a(44016, 44025, 1), new C0271a(65296, 65305, 1), new C0271a(66720, 66729, 1), new C0271a(68912, 68921, 1), new C0271a(69734, 69743, 1), new C0271a(69872, 69881, 1), new C0271a(69942, 69951, 1), new C0271a(70096, 70105, 1), new C0271a(70384, 70393, 1), new C0271a(70736, 70745, 1), new C0271a(70864, 70873, 1), new C0271a(71248, 71257, 1), new C0271a(71360, 71369, 1), new C0271a(71472, 71481, 1), new C0271a(71904, 71913, 1), new C0271a(72016, 72025, 1), new C0271a(72784, 72793, 1), new C0271a(73040, 73049, 1), new C0271a(73120, 73129, 1), new C0271a(73552, 73561, 1), new C0271a(92768, 92777, 1), new C0271a(92864, 92873, 1), new C0271a(93008, 93017, 1), new C0271a(120782, 120791, 1), new C0271a(120792, 120801, 1), new C0271a(120802, 120811, 1), new C0271a(120812, 120821, 1), new C0271a(120822, 120831, 1), new C0271a(123200, 123209, 1), new C0271a(123632, 123641, 1), new C0271a(124144, 124153, 1), new C0271a(125264, 125273, 1), new C0271a(130032, 130041, 1));
        f15196c = G9;
        f15197d = n.s0(n.f0(8226, n.f0(64, n.f0(32, o.M(G9)))));
    }

    public x(e0 e0Var, c cVar) {
        k.f(e0Var, "typefaceCollection");
        k.f(cVar, "typefaceStore");
        this.f15198a = e0Var;
        this.f15199b = cVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004f, code lost:
        r21 = r14;
        r20 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00a6, code lost:
        r15 = r20;
        r14 = r21;
     */
    /* renamed from: b */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.microsoft.clarity.models.display.typefaces.Typeface a(com.microsoft.clarity.m.d r32) {
        /*
            r31 = this;
            r0 = r31
            r1 = r32
            java.lang.String r2 = "buffer"
            kotlin.jvm.internal.k.f(r1, r2)
            int r2 = r32.g()
            int r3 = r2 >>> 16
            r4 = 65535(0xffff, float:9.1834E-41)
            r3 = r3 & r4
            int r4 = r2 >>> 8
            r5 = 255(0xff, float:3.57E-43)
            r4 = r4 & r5
            r2 = r2 & r5
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r18 = 0
        L_0x0025:
            int r12 = r32.g()
            r6 = 1
            if (r12 == r6) goto L_0x016a
            r6 = 4
            if (r12 == r6) goto L_0x015c
            r6 = 6
            if (r12 == r6) goto L_0x014e
            if (r12 == r5) goto L_0x00e9
            switch(r12) {
                case 16: goto L_0x00dc;
                case 17: goto L_0x00d1;
                case 18: goto L_0x00c6;
                case 19: goto L_0x00b9;
                default: goto L_0x0037;
            }
        L_0x0037:
            r6 = 0
            switch(r12) {
                case 248: goto L_0x00ab;
                case 249: goto L_0x0093;
                case 250: goto L_0x0060;
                case 251: goto L_0x0054;
                case 252: goto L_0x004c;
                case 253: goto L_0x0042;
                default: goto L_0x003b;
            }
        L_0x003b:
            r21 = r14
            r20 = r15
            r1 = 0
            goto L_0x00f1
        L_0x0042:
            int r6 = r32.g()
            H7.m r7 = new H7.m
            r7.<init>(r6)
            goto L_0x0025
        L_0x004c:
            r32.g()
        L_0x004f:
            r21 = r14
            r20 = r15
            goto L_0x00a6
        L_0x0054:
            int r12 = r32.g()
        L_0x0058:
            if (r6 >= r12) goto L_0x004f
            r32.d()
            int r6 = r6 + 1
            goto L_0x0058
        L_0x0060:
            int r12 = r32.g()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
        L_0x0069:
            if (r6 >= r12) goto L_0x008a
            r18 = r12
            com.microsoft.clarity.models.display.typefaces.FontCoordinate r12 = new com.microsoft.clarity.models.display.typefaces.FontCoordinate
            r20 = r15
            java.lang.String r15 = r32.c()
            r21 = r14
            float r14 = r32.b()
            r12.<init>(r15, r14)
            r5.add(r12)
            int r6 = r6 + 1
            r12 = r18
            r15 = r20
            r14 = r21
            goto L_0x0069
        L_0x008a:
            r21 = r14
            r20 = r15
            r18 = r5
        L_0x0090:
            r5 = 255(0xff, float:3.57E-43)
            goto L_0x0025
        L_0x0093:
            r21 = r14
            r20 = r15
            int r5 = r32.g()
        L_0x009b:
            if (r6 >= r5) goto L_0x00a6
            r32.g()
            r32.c()
            int r6 = r6 + 1
            goto L_0x009b
        L_0x00a6:
            r15 = r20
            r14 = r21
            goto L_0x0090
        L_0x00ab:
            r21 = r14
            r20 = r15
            int r5 = r32.g()
            H7.m r11 = new H7.m
            r11.<init>(r5)
            goto L_0x00a6
        L_0x00b9:
            r21 = r14
            r20 = r15
            float r5 = r32.b()
            java.lang.Float r16 = java.lang.Float.valueOf(r5)
            goto L_0x0090
        L_0x00c6:
            r21 = r14
            float r5 = r32.b()
            java.lang.Float r15 = java.lang.Float.valueOf(r5)
            goto L_0x0090
        L_0x00d1:
            r20 = r15
            float r5 = r32.b()
            java.lang.Float r14 = java.lang.Float.valueOf(r5)
            goto L_0x0090
        L_0x00dc:
            r21 = r14
            r20 = r15
            float r5 = r32.b()
            java.lang.Float r13 = java.lang.Float.valueOf(r5)
            goto L_0x0090
        L_0x00e9:
            r21 = r14
            r20 = r15
            com.microsoft.clarity.g.d0 r1 = r0.a(r1, r8, r10, r9)
        L_0x00f1:
            if (r1 == 0) goto L_0x0107
            com.microsoft.clarity.g.e0 r5 = r0.f15198a
            java.util.LinkedHashMap r6 = r5.f14830a
            java.lang.String r12 = r1.f14821a
            boolean r6 = r6.containsKey(r12)
            if (r6 == 0) goto L_0x0100
            goto L_0x0107
        L_0x0100:
            java.util.LinkedHashMap r5 = r5.f14830a
            java.lang.String r6 = r1.f14821a
            r5.put(r6, r1)
        L_0x0107:
            com.microsoft.clarity.models.display.typefaces.Typeface r5 = new com.microsoft.clarity.models.display.typefaces.Typeface
            com.microsoft.clarity.models.display.typefaces.FontStyle r6 = new com.microsoft.clarity.models.display.typefaces.FontStyle
            long r14 = (long) r3
            r29 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r23 = r14 & r29
            long r3 = (long) r4
            long r25 = r3 & r29
            long r2 = (long) r2
            long r27 = r2 & r29
            r22 = r6
            r22.<init>(r23, r25, r27)
            if (r7 == 0) goto L_0x012b
            int r2 = r7.f2053a
            long r2 = (long) r2
            long r2 = r2 & r29
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r12 = r2
            goto L_0x012c
        L_0x012b:
            r12 = 0
        L_0x012c:
            if (r11 == 0) goto L_0x0138
            int r2 = r11.f2053a
            long r2 = (long) r2
            long r2 = r2 & r29
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            goto L_0x0139
        L_0x0138:
            r2 = 0
        L_0x0139:
            if (r1 == 0) goto L_0x0140
            java.lang.String r1 = r1.f14821a
            r19 = r1
            goto L_0x0142
        L_0x0140:
            r19 = 0
        L_0x0142:
            r7 = r5
            r11 = r6
            r14 = r21
            r15 = r20
            r17 = r2
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return r5
        L_0x014e:
            r21 = r14
            r20 = r15
            int r5 = r32.g()
            java.lang.String r10 = r1.a(r5)
            goto L_0x0090
        L_0x015c:
            r21 = r14
            r20 = r15
            int r5 = r32.g()
            java.lang.String r9 = r1.a(r5)
            goto L_0x0090
        L_0x016a:
            r21 = r14
            r20 = r15
            int r5 = r32.g()
            java.lang.String r8 = r1.a(r5)
            goto L_0x0090
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.clarity.m.x.a(com.microsoft.clarity.m.d):com.microsoft.clarity.models.display.typefaces.Typeface");
    }

    public static final void a(Set set, Set set2, Set set3, s sVar, d dVar) {
        e eVar;
        int i6;
        int i9;
        int i10;
        int i11;
        k.f(set, "$digitGlyphIds");
        k.f(set2, "$spaceGlyphIds");
        k.f(set3, "$atSignGlyphIds");
        k.f(sVar, "$piiPlaceholderGlyphId");
        synchronized (dVar) {
            eVar = (e) dVar.f14709b.get("cmap");
            if (eVar != null && !eVar.f14727e) {
                eVar.a(dVar);
            }
        }
        com.microsoft.clarity.f.b[] bVarArr = ((com.microsoft.clarity.f.c) eVar).f14721f;
        k.e(bVarArr, "ttf.cmap.cmaps");
        ArrayList arrayList = new ArrayList();
        for (com.microsoft.clarity.f.b bVar : bVarArr) {
            int i12 = bVar.f14718a;
            if (i12 == 0 || i12 == 3) {
                arrayList.add(bVar);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            com.microsoft.clarity.f.b bVar2 = (com.microsoft.clarity.f.b) it.next();
            for (C0273c cVar : f15196c) {
                int i13 = cVar.f6748a;
                int i14 = cVar.f6749b;
                if (i13 <= i14) {
                    while (true) {
                        Integer num = (Integer) bVar2.f14720c.get(Integer.valueOf(i13));
                        if (num == null) {
                            i11 = 0;
                        } else {
                            i11 = num.intValue();
                        }
                        set.add(Long.valueOf((long) i11));
                        if (i13 == i14) {
                            break;
                        }
                        i13++;
                    }
                }
            }
            Integer num2 = (Integer) bVar2.f14720c.get(32);
            if (num2 == null) {
                i6 = 0;
            } else {
                i6 = num2.intValue();
            }
            set2.add(Long.valueOf((long) i6));
            Integer num3 = (Integer) bVar2.f14720c.get(64);
            if (num3 == null) {
                i9 = 0;
            } else {
                i9 = num3.intValue();
            }
            set3.add(Long.valueOf((long) i9));
            if (sVar.f20329a == 0) {
                Integer num4 = (Integer) bVar2.f14720c.get(8226);
                if (num4 == null) {
                    i10 = 0;
                } else {
                    i10 = num4.intValue();
                }
                sVar.f20329a = (long) i10;
            }
        }
        set.remove(0L);
        set2.remove(0L);
        set3.remove(0L);
    }

    /* JADX WARNING: type inference failed for: r7v5, types: [kotlin.jvm.internal.s, java.lang.Object] */
    public final d0 a(d dVar, String str, String str2, String str3) {
        Object obj;
        com.microsoft.clarity.d.c cVar;
        byte[] bArr;
        d dVar2 = dVar;
        k.f(dVar2, "buffer");
        int g5 = dVar.g();
        if (Integer.compare(g5 ^ Integer.MIN_VALUE, Integer.MIN_VALUE) <= 0) {
            return null;
        }
        Collection values = this.f15198a.f14830a.values();
        ArrayList arrayList = new ArrayList();
        for (Object next : values) {
            if (k.a(((d0) next).f14823c, str)) {
                arrayList.add(next);
            }
        }
        String str4 = str;
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                String str5 = str2;
                String str6 = str3;
                obj = null;
                break;
            }
            obj = it.next();
            d0 d0Var = (d0) obj;
            if (g5 != d0Var.f14822b) {
                String str7 = str2;
            } else if (k.a(d0Var.f14824d, str2)) {
                if (k.a(d0Var.f14825e, str3)) {
                    break;
                }
            }
            String str8 = str3;
        }
        d0 d0Var2 = (d0) obj;
        if (d0Var2 != null) {
            dVar2.a(g5, true);
            return d0Var2;
        }
        String uuid = UUID.randomUUID().toString();
        k.e(uuid, "randomUUID().toString()");
        File a3 = com.microsoft.clarity.p.d.a(this.f15199b, uuid, false, true, 2);
        k.f(a3, "file");
        FileOutputStream fileOutputStream = new FileOutputStream(a3, false);
        MessageDigest messageDigest = com.microsoft.clarity.q.c.f15410a;
        DigestOutputStream digestOutputStream = new DigestOutputStream(fileOutputStream, MessageDigest.getInstance("MD5"));
        dVar2.f15173d = digestOutputStream;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        ? obj2 = new Object();
        int i6 = dVar2.f15171b + g5;
        com.microsoft.clarity.d.c cVar2 = new com.microsoft.clarity.d.c();
        Set set = f15197d;
        com.microsoft.clarity.e.b bVar = new com.microsoft.clarity.e.b(dVar2);
        int i9 = dVar2.f15171b;
        ArrayList b9 = cVar2.b(bVar, i9, g5, set);
        ArrayList a7 = cVar2.a(bVar, i9, b9);
        Iterator it2 = b9.iterator();
        while (it2.hasNext()) {
            d dVar3 = (d) it2.next();
            Iterator it3 = it2;
            int i10 = 0;
            while (i10 < cVar2.f14707d.size()) {
                int i11 = g5;
                e eVar = (e) dVar3.f14709b.get(cVar2.f14707d.get(i10));
                DigestOutputStream digestOutputStream2 = digestOutputStream;
                long j = eVar.f14724b;
                File file = a3;
                int i12 = i6;
                long j5 = eVar.f14725c;
                Iterator it4 = a7.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        cVar = cVar2;
                        bArr = null;
                        break;
                    }
                    cVar = cVar2;
                    a aVar = (a) it4.next();
                    if (aVar.f14701a == j && aVar.f14702b == j5) {
                        bArr = aVar.f14703c;
                        break;
                    }
                    d dVar4 = dVar;
                    cVar2 = cVar;
                }
                if (bArr != null) {
                    eVar.f14726d = bArr;
                    eVar.a(dVar3);
                }
                i10++;
                d dVar5 = dVar;
                g5 = i11;
                digestOutputStream = digestOutputStream2;
                a3 = file;
                i6 = i12;
                cVar2 = cVar;
            }
            a(linkedHashSet, linkedHashSet2, linkedHashSet3, obj2, dVar3);
            dVar2 = dVar;
            String str9 = str3;
            it2 = it3;
            g5 = g5;
            digestOutputStream = digestOutputStream;
            a3 = a3;
            i6 = i6;
            cVar2 = cVar2;
        }
        int i13 = g5;
        DigestOutputStream digestOutputStream3 = digestOutputStream;
        dVar2.a(i6 - dVar2.f15171b, false);
        dVar2.f15173d = null;
        digestOutputStream3.close();
        fileOutputStream.close();
        MessageDigest messageDigest2 = com.microsoft.clarity.q.c.f15410a;
        digestOutputStream3.flush();
        digestOutputStream3.close();
        MessageDigest messageDigest3 = digestOutputStream3.getMessageDigest();
        k.e(messageDigest3, "this.messageDigest");
        String a9 = com.microsoft.clarity.q.c.a(messageDigest3, (byte[]) null);
        k.f(a9, "name");
        a3.renameTo(com.microsoft.clarity.p.d.a(this.f15199b, a9, false, false, 6));
        return new d0(a9, g5, str, str2, str3, linkedHashSet, linkedHashSet2, linkedHashSet3, obj2.f20329a);
    }
}
