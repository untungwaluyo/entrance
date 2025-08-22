package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: com.google.android.gms.internal.measurement.d  reason: case insensitive filesystem */
public final class C0532d implements Iterable, C0582n, C0562j {

    /* renamed from: a  reason: collision with root package name */
    public final TreeMap f13504a;

    /* renamed from: b  reason: collision with root package name */
    public final TreeMap f13505b;

    public C0532d() {
        this.f13504a = new TreeMap();
        this.f13505b = new TreeMap();
    }

    public final Boolean a() {
        return Boolean.TRUE;
    }

    public final String b() {
        return x(",");
    }

    public final Double c() {
        TreeMap treeMap = this.f13504a;
        if (treeMap.size() == 1) {
            return r(0).c();
        }
        if (treeMap.size() <= 0) {
            return Double.valueOf(0.0d);
        }
        return Double.valueOf(Double.NaN);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0532d)) {
            return false;
        }
        C0532d dVar = (C0532d) obj;
        if (q() != dVar.q()) {
            return false;
        }
        TreeMap treeMap = this.f13504a;
        if (treeMap.isEmpty()) {
            return dVar.f13504a.isEmpty();
        }
        for (int intValue = ((Integer) treeMap.firstKey()).intValue(); intValue <= ((Integer) treeMap.lastKey()).intValue(); intValue++) {
            if (!r(intValue).equals(dVar.r(intValue))) {
                return false;
            }
        }
        return true;
    }

    public final Iterator f() {
        return new C0527c(this, this.f13504a.keySet().iterator(), this.f13505b.keySet().iterator());
    }

    public final C0582n g(String str) {
        C0582n nVar;
        if ("length".equals(str)) {
            return new C0547g(Double.valueOf((double) q()));
        }
        if (!h(str) || (nVar = (C0582n) this.f13505b.get(str)) == null) {
            return C0582n.f13587f0;
        }
        return nVar;
    }

    public final boolean h(String str) {
        if ("length".equals(str) || this.f13505b.containsKey(str)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f13504a.hashCode() * 31;
    }

    public final void i(String str, C0582n nVar) {
        TreeMap treeMap = this.f13505b;
        if (nVar == null) {
            treeMap.remove(str);
        } else {
            treeMap.put(str, nVar);
        }
    }

    public final Iterator iterator() {
        return new C0592p(this, 2);
    }

    /* JADX WARNING: type inference failed for: r1v109, types: [com.google.android.gms.internal.measurement.n] */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x01ec, code lost:
        r1 = 65535;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x01ed, code lost:
        r27 = com.google.android.gms.internal.measurement.C0582n.f13587f0;
        r9 = ",";
        r17 = r3;
        r16 = "every";
        r15 = r26;
        r3 = r15.f13504a;
        r18 = com.google.android.gms.internal.measurement.C0582n.f13591k0;
        r19 = com.google.android.gms.internal.measurement.C0582n.f13592l0;
        r22 = "forEach";
        r23 = "join";
        r24 = "indexOf";
        r11 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x020a, code lost:
        switch(r1) {
            case 0: goto L_0x08a5;
            case 1: goto L_0x0864;
            case 2: goto L_0x0801;
            case 3: goto L_0x07cf;
            case 4: goto L_0x072c;
            case 5: goto L_0x06e8;
            case 6: goto L_0x0634;
            case 7: goto L_0x05fe;
            case 8: goto L_0x05e5;
            case 9: goto L_0x05ab;
            case 10: goto L_0x05a0;
            case 11: goto L_0x0595;
            case 12: goto L_0x055b;
            case 13: goto L_0x0542;
            case 14: goto L_0x04b3;
            case 15: goto L_0x043c;
            case 16: goto L_0x03de;
            case 17: goto L_0x02b7;
            case 18: goto L_0x02a6;
            case 19: goto L_0x0215;
            default: goto L_0x020d;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x0214, code lost:
        throw new java.lang.IllegalArgumentException("Command not supported");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x0219, code lost:
        if (r29.isEmpty() != false) goto L_0x0296;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x021b, code lost:
        r0 = new com.google.android.gms.internal.measurement.C0532d();
        r1 = r29.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x0228, code lost:
        if (r1.hasNext() == false) goto L_0x024e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x022a, code lost:
        r6 = r28;
        r2 = ((com.google.android.gms.internal.measurement.C0611t) r6.f2684c).c(r6, (com.google.android.gms.internal.measurement.C0582n) r1.next());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x023c, code lost:
        if ((r2 instanceof com.google.android.gms.internal.measurement.C0542f) != false) goto L_0x0246;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x023e, code lost:
        r0.s(r0.q(), r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x024d, code lost:
        throw new java.lang.IllegalStateException("Argument evaluation failed");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:129:0x024e, code lost:
        r1 = r0.q();
        r2 = m();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x025a, code lost:
        if (r2.hasNext() == false) goto L_0x0273;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x025c, code lost:
        r4 = (java.lang.Integer) r2.next();
        r0.s(r4.intValue() + r1, r(r4.intValue()));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x0273, code lost:
        r3.clear();
        r1 = r0.m();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x027e, code lost:
        if (r1.hasNext() == false) goto L_0x0296;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x0280, code lost:
        r2 = (java.lang.Integer) r1.next();
        s(r2.intValue(), r0.r(r2.intValue()));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x02a6, code lost:
        O2.a.o(r8, 0, r29);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:139:0x02b7, code lost:
        r6 = r28;
        r1 = r29;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x02c0, code lost:
        if (r29.isEmpty() == false) goto L_0x02c9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x02c9, code lost:
        r0 = (int) O2.a.v(((com.google.android.gms.internal.measurement.C0611t) r6.f2684c).c(r6, (com.google.android.gms.internal.measurement.C0582n) r1.get(0)).c().doubleValue());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x02e4, code lost:
        if (r0 >= 0) goto L_0x02f2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x02e6, code lost:
        r0 = java.lang.Math.max(0, q() + r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:0x02f6, code lost:
        if (r0 <= q()) goto L_0x02fc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:0x02f8, code lost:
        r0 = q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:148:0x02fc, code lost:
        r2 = q();
        r4 = new com.google.android.gms.internal.measurement.C0532d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x030a, code lost:
        if (r29.size() <= 1) goto L_0x03c8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x030c, code lost:
        r7 = (com.google.android.gms.internal.measurement.C0611t) r6.f2684c;
        r5 = java.lang.Math.max(0, (int) O2.a.v(r7.c(r6, (com.google.android.gms.internal.measurement.C0582n) r1.get(1)).c().doubleValue()));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:151:0x032c, code lost:
        if (r5 <= 0) goto L_0x0348;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:152:0x032e, code lost:
        r8 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x0335, code lost:
        if (r8 >= java.lang.Math.min(r2, r0 + r5)) goto L_0x0348;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:0x0337, code lost:
        r4.s(r4.q(), r(r0));
        v(r0);
        r8 = r8 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:157:0x034d, code lost:
        if (r29.size() <= 2) goto L_0x03db;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x034f, code lost:
        r2 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:160:0x0354, code lost:
        if (r2 >= r29.size()) goto L_0x03db;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:161:0x0356, code lost:
        r5 = r7.c(r6, (com.google.android.gms.internal.measurement.C0582n) r1.get(r2));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:162:0x0362, code lost:
        if ((r5 instanceof com.google.android.gms.internal.measurement.C0542f) != false) goto L_0x03c0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:163:0x0364, code lost:
        r8 = (r0 + r2) - 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:164:0x0368, code lost:
        if (r8 < 0) goto L_0x039f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:166:0x036e, code lost:
        if (r8 < q()) goto L_0x0375;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:167:0x0370, code lost:
        s(r8, r5);
        r12 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:168:0x0375, code lost:
        r9 = ((java.lang.Integer) r3.lastKey()).intValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:169:0x037f, code lost:
        if (r9 < r8) goto L_0x0399;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:170:0x0381, code lost:
        r10 = java.lang.Integer.valueOf(r9);
        r11 = (com.google.android.gms.internal.measurement.C0582n) r3.get(r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:171:0x038c, code lost:
        if (r11 == null) goto L_0x0396;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:172:0x038e, code lost:
        s(r9 + 1, r11);
        r3.remove(r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:173:0x0396, code lost:
        r9 = r9 - 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:174:0x0399, code lost:
        r12 = 1;
        s(r8, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:175:0x039d, code lost:
        r2 = r2 + r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:176:0x039f, code lost:
        r2 = new java.lang.StringBuilder(java.lang.String.valueOf(r8).length() + 21);
        r2.append("Invalid value index: ");
        r2.append(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:177:0x03bf, code lost:
        throw new java.lang.IllegalArgumentException(r2.toString());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:179:0x03c7, code lost:
        throw new java.lang.IllegalArgumentException("Failed to parse elements to add");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:180:0x03c8, code lost:
        if (r0 >= r2) goto L_0x03db;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:181:0x03ca, code lost:
        r4.s(r4.q(), r(r0));
        s(r0, (com.google.android.gms.internal.measurement.C0582n) null);
        r0 = r0 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:183:0x03de, code lost:
        r6 = r28;
        r1 = r29;
        O2.a.q(r0, 1, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:184:0x03eb, code lost:
        if (q() < 2) goto L_0x0592;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:185:0x03ed, code lost:
        r0 = l();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:186:0x03f5, code lost:
        if (r29.isEmpty() != false) goto L_0x0416;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:187:0x03f7, code lost:
        r1 = ((com.google.android.gms.internal.measurement.C0611t) r6.f2684c).c(r6, (com.google.android.gms.internal.measurement.C0582n) r1.get(0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:188:0x0408, code lost:
        if ((r1 instanceof com.google.android.gms.internal.measurement.C0552h) == false) goto L_0x040e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:189:0x040a, code lost:
        r11 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:191:0x0415, code lost:
        throw new java.lang.IllegalArgumentException("Comparator should be a method");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:192:0x0416, code lost:
        java.util.Collections.sort(r0, new com.google.android.gms.internal.measurement.C0616u(r11, r6));
        r3.clear();
        r0 = ((java.util.ArrayList) r0).iterator();
        r5 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:194:0x042c, code lost:
        if (r0.hasNext() == false) goto L_0x0592;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:195:0x042e, code lost:
        s(r5, (com.google.android.gms.internal.measurement.C0582n) r0.next());
        r5 = r5 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:196:0x043c, code lost:
        r6 = r28;
        r1 = r29;
        O2.a.o(r10, 1, r1);
        r0 = ((com.google.android.gms.internal.measurement.C0611t) r6.f2684c).c(r6, (com.google.android.gms.internal.measurement.C0582n) r1.get(0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:197:0x0455, code lost:
        if ((r0 instanceof com.google.android.gms.internal.measurement.C0552h) == false) goto L_0x04ad;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:199:0x045b, code lost:
        if (q() != 0) goto L_0x0461;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:201:0x0461, code lost:
        r0 = (com.google.android.gms.internal.measurement.C0552h) r0;
        r1 = m();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:203:0x046b, code lost:
        if (r1.hasNext() == false) goto L_0x045d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:204:0x046d, code lost:
        r2 = ((java.lang.Integer) r1.next()).intValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:205:0x047b, code lost:
        if (u(r2) == false) goto L_0x0467;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:207:0x04a7, code lost:
        if (r0.d(r6, java.util.Arrays.asList(new com.google.android.gms.internal.measurement.C0582n[]{r(r2), new com.google.android.gms.internal.measurement.C0547g(java.lang.Double.valueOf((double) r2)), r15})).a().booleanValue() == false) goto L_0x0467;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:210:0x04b2, code lost:
        throw new java.lang.IllegalArgumentException("Callback should be a method");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:211:0x04b3, code lost:
        r6 = r28;
        r1 = r29;
        O2.a.q("slice", 2, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:212:0x04bf, code lost:
        if (r29.isEmpty() == false) goto L_0x04c7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:214:0x04c7, code lost:
        r2 = (double) q();
        r4 = O2.a.v(((com.google.android.gms.internal.measurement.C0611t) r6.f2684c).c(r6, (com.google.android.gms.internal.measurement.C0582n) r1.get(0)).c().doubleValue());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:215:0x04eb, code lost:
        if (r4 >= 0.0d) goto L_0x04f3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:216:0x04ed, code lost:
        r4 = java.lang.Math.max(r4 + r2, 0.0d);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:217:0x04f3, code lost:
        r4 = java.lang.Math.min(r4, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:219:0x04fc, code lost:
        if (r29.size() != 2) goto L_0x0529;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:220:0x04fe, code lost:
        r0 = O2.a.v(((com.google.android.gms.internal.measurement.C0611t) r6.f2684c).c(r6, (com.google.android.gms.internal.measurement.C0582n) r1.get(1)).c().doubleValue());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:221:0x051d, code lost:
        if (r0 >= 0.0d) goto L_0x0525;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:222:0x051f, code lost:
        r2 = java.lang.Math.max(r2 + r0, 0.0d);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:223:0x0525, code lost:
        r2 = java.lang.Math.min(r2, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:224:0x0529, code lost:
        r1 = new com.google.android.gms.internal.measurement.C0532d();
        r0 = (int) r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:226:0x0532, code lost:
        if (((double) r0) >= r2) goto L_0x0909;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:227:0x0534, code lost:
        r1.s(r1.q(), r(r0));
        r0 = r0 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:228:0x0542, code lost:
        O2.a.o("shift", 0, r29);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:229:0x054c, code lost:
        if (q() != 0) goto L_0x0552;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:231:0x0552, code lost:
        r1 = r(0);
        v(0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:232:0x055b, code lost:
        O2.a.o("reverse", 0, r29);
        r0 = q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:233:0x0565, code lost:
        if (r0 == 0) goto L_0x0592;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:234:0x0567, code lost:
        r5 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:236:0x056b, code lost:
        if (r5 >= (r0 / 2)) goto L_0x0592;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:238:0x0571, code lost:
        if (u(r5) == false) goto L_0x058e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:239:0x0573, code lost:
        r1 = r(r5);
        s(r5, (com.google.android.gms.internal.measurement.C0582n) null);
        r7 = (r0 - 1) - r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:240:0x0582, code lost:
        if (u(r7) == false) goto L_0x058b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:241:0x0584, code lost:
        s(r5, r(r7));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:242:0x058b, code lost:
        s(r7, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:243:0x058e, code lost:
        r5 = r5 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:247:0x05ab, code lost:
        r6 = r28;
        r1 = r29;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:248:0x05b3, code lost:
        if (r29.isEmpty() != false) goto L_0x05d5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:249:0x05b5, code lost:
        r0 = r29.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:251:0x05bd, code lost:
        if (r0.hasNext() == false) goto L_0x05d5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:252:0x05bf, code lost:
        s(q(), ((com.google.android.gms.internal.measurement.C0611t) r6.f2684c).c(r6, (com.google.android.gms.internal.measurement.C0582n) r0.next()));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:254:0x05e5, code lost:
        O2.a.o(r14, 0, r29);
        r0 = q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:255:0x05ef, code lost:
        if (r0 != 0) goto L_0x05f3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:256:0x05f3, code lost:
        r0 = r0 - 1;
        r1 = r(r0);
        v(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:257:0x05fe, code lost:
        r6 = r28;
        r1 = r29;
        O2.a.o(r5, 1, r1);
        r0 = ((com.google.android.gms.internal.measurement.C0611t) r6.f2684c).c(r6, (com.google.android.gms.internal.measurement.C0582n) r1.get(0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:258:0x0617, code lost:
        if ((r0 instanceof com.google.android.gms.internal.measurement.C0577m) == false) goto L_0x062e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:260:0x061d, code lost:
        if (q() != 0) goto L_0x0626;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:264:0x0633, code lost:
        throw new java.lang.IllegalArgumentException("Callback should be a method");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:265:0x0634, code lost:
        r6 = r28;
        r1 = r29;
        O2.a.q(r2, 2, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:266:0x0640, code lost:
        if (r29.isEmpty() != false) goto L_0x0652;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:267:0x0642, code lost:
        r9 = ((com.google.android.gms.internal.measurement.C0611t) r6.f2684c).c(r6, (com.google.android.gms.internal.measurement.C0582n) r1.get(0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:268:0x0652, code lost:
        r9 = r27;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:269:0x0654, code lost:
        r0 = q() - 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:270:0x065f, code lost:
        if (r29.size() <= 1) goto L_0x069f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:271:0x0661, code lost:
        r0 = ((com.google.android.gms.internal.measurement.C0611t) r6.f2684c).c(r6, (com.google.android.gms.internal.measurement.C0582n) r1.get(1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:272:0x067b, code lost:
        if (java.lang.Double.isNaN(r0.c().doubleValue()) == false) goto L_0x0687;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:273:0x067d, code lost:
        r0 = (double) (q() - 1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:274:0x0684, code lost:
        r2 = 0.0d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:275:0x0687, code lost:
        r0 = O2.a.v(r0.c().doubleValue());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:277:0x0696, code lost:
        if (r0 >= 0.0d) goto L_0x06a2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:278:0x0698, code lost:
        r0 = r0 + ((double) q());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:279:0x069f, code lost:
        r2 = 0.0d;
        r0 = (double) r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:281:0x06a4, code lost:
        if (r0 >= r2) goto L_0x06b1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:283:0x06b1, code lost:
        r0 = (int) java.lang.Math.min((double) q(), r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:284:0x06bb, code lost:
        if (r0 < 0) goto L_0x06dd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:286:0x06c1, code lost:
        if (u(r0) == false) goto L_0x06da;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:288:0x06cb, code lost:
        if (O2.a.t(r(r0), r9) == false) goto L_0x06da;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:289:0x06cd, code lost:
        r2 = new com.google.android.gms.internal.measurement.C0547g(java.lang.Double.valueOf((double) r0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:291:0x06da, code lost:
        r0 = r0 - 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:293:0x06e8, code lost:
        r6 = r28;
        r1 = r29;
        O2.a.q(r23, 1, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:294:0x06f6, code lost:
        if (q() != 0) goto L_0x06fc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:297:0x0700, code lost:
        if (r29.isEmpty() != false) goto L_0x0721;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:298:0x0702, code lost:
        r0 = ((com.google.android.gms.internal.measurement.C0611t) r6.f2684c).c(r6, (com.google.android.gms.internal.measurement.C0582n) r1.get(0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:299:0x0713, code lost:
        if ((r0 instanceof com.google.android.gms.internal.measurement.C0572l) != false) goto L_0x071f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:301:0x0717, code lost:
        if ((r0 instanceof com.google.android.gms.internal.measurement.r) == false) goto L_0x071a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:302:0x071a, code lost:
        r9 = r0.b();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:303:0x071f, code lost:
        r9 = "";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:305:0x072c, code lost:
        r6 = r28;
        r1 = r29;
        O2.a.q(r24, 2, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:306:0x073a, code lost:
        if (r29.isEmpty() != false) goto L_0x074c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:307:0x073c, code lost:
        r9 = ((com.google.android.gms.internal.measurement.C0611t) r6.f2684c).c(r6, (com.google.android.gms.internal.measurement.C0582n) r1.get(0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:308:0x074c, code lost:
        r9 = r27;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:310:0x0753, code lost:
        if (r29.size() <= 1) goto L_0x0793;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:311:0x0755, code lost:
        r0 = O2.a.v(((com.google.android.gms.internal.measurement.C0611t) r6.f2684c).c(r6, (com.google.android.gms.internal.measurement.C0582n) r1.get(1)).c().doubleValue());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:312:0x0776, code lost:
        if (r0 < ((double) q())) goto L_0x0783;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:315:0x0787, code lost:
        if (r0 >= 0.0d) goto L_0x0791;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:316:0x0789, code lost:
        r11 = ((double) q()) + r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:317:0x0791, code lost:
        r11 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:318:0x0793, code lost:
        r11 = 0.0d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:319:0x0796, code lost:
        r0 = m();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:321:0x079e, code lost:
        if (r0.hasNext() == false) goto L_0x07c4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:322:0x07a0, code lost:
        r1 = ((java.lang.Integer) r0.next()).intValue();
        r2 = (double) r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:323:0x07ad, code lost:
        if (r2 < r11) goto L_0x079a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:325:0x07b7, code lost:
        if (O2.a.t(r(r1), r9) == false) goto L_0x079a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:328:0x07cf, code lost:
        r6 = r28;
        r1 = r29;
        O2.a.o(r22, 1, r1);
        r0 = ((com.google.android.gms.internal.measurement.C0611t) r6.f2684c).c(r6, (com.google.android.gms.internal.measurement.C0582n) r1.get(0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:329:0x07ea, code lost:
        if ((r0 instanceof com.google.android.gms.internal.measurement.C0577m) == false) goto L_0x07fb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:331:0x07f0, code lost:
        if (r3.size() != 0) goto L_0x07f4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:332:0x07f4, code lost:
        B8.g.B(r15, r6, (com.google.android.gms.internal.measurement.C0577m) r0, (java.lang.Boolean) null, (java.lang.Boolean) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:334:0x0800, code lost:
        throw new java.lang.IllegalArgumentException("Callback should be a method");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:335:0x0801, code lost:
        r6 = r28;
        r1 = r29;
        O2.a.o(r17, 1, r1);
        r0 = ((com.google.android.gms.internal.measurement.C0611t) r6.f2684c).c(r6, (com.google.android.gms.internal.measurement.C0582n) r1.get(0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:336:0x081c, code lost:
        if ((r0 instanceof com.google.android.gms.internal.measurement.C0577m) == false) goto L_0x085e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:338:0x0822, code lost:
        if (r3.size() != 0) goto L_0x082b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:340:0x082b, code lost:
        r1 = (com.google.android.gms.internal.measurement.C0532d) k();
        r0 = B8.g.B(r15, r6, (com.google.android.gms.internal.measurement.C0577m) r0, (java.lang.Boolean) null, java.lang.Boolean.TRUE);
        r2 = new com.google.android.gms.internal.measurement.C0532d();
        r0 = r0.m();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:342:0x0846, code lost:
        if (r0.hasNext() == false) goto L_0x06d7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:343:0x0848, code lost:
        r2.s(r2.q(), r1.r(((java.lang.Integer) r0.next()).intValue()));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:345:0x0863, code lost:
        throw new java.lang.IllegalArgumentException("Callback should be a method");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:346:0x0864, code lost:
        r6 = r28;
        r1 = r29;
        O2.a.o(r16, 1, r1);
        r0 = ((com.google.android.gms.internal.measurement.C0611t) r6.f2684c).c(r6, (com.google.android.gms.internal.measurement.C0582n) r1.get(0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:347:0x087f, code lost:
        if ((r0 instanceof com.google.android.gms.internal.measurement.C0577m) == false) goto L_0x089f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:349:0x0885, code lost:
        if (q() != 0) goto L_0x0889;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:351:0x089b, code lost:
        if (B8.g.B(r15, r6, (com.google.android.gms.internal.measurement.C0577m) r0, java.lang.Boolean.FALSE, java.lang.Boolean.TRUE).q() == q()) goto L_0x04a9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:353:0x08a4, code lost:
        throw new java.lang.IllegalArgumentException("Callback should be a method");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:354:0x08a5, code lost:
        r6 = r28;
        r1 = r29;
        r0 = (com.google.android.gms.internal.measurement.C0532d) k();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:355:0x08b3, code lost:
        if (r29.isEmpty() != false) goto L_0x0908;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:356:0x08b5, code lost:
        r1 = r29.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:358:0x08bd, code lost:
        if (r1.hasNext() == false) goto L_0x0908;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:359:0x08bf, code lost:
        r2 = ((com.google.android.gms.internal.measurement.C0611t) r6.f2684c).c(r6, (com.google.android.gms.internal.measurement.C0582n) r1.next());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:360:0x08cf, code lost:
        if ((r2 instanceof com.google.android.gms.internal.measurement.C0542f) != false) goto L_0x0900;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:361:0x08d1, code lost:
        r3 = r0.q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:362:0x08d7, code lost:
        if ((r2 instanceof com.google.android.gms.internal.measurement.C0532d) == false) goto L_0x08fc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:363:0x08d9, code lost:
        r2 = (com.google.android.gms.internal.measurement.C0532d) r2;
        r4 = r2.m();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:365:0x08e3, code lost:
        if (r4.hasNext() == false) goto L_0x08b9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:366:0x08e5, code lost:
        r5 = (java.lang.Integer) r4.next();
        r0.s(r5.intValue() + r3, r2.r(r5.intValue()));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:367:0x08fc, code lost:
        r0.s(r3, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:369:0x0907, code lost:
        throw new java.lang.IllegalStateException("Failed evaluation of arguments");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:405:0x06d7, code lost:
        r2 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:411:?, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:412:?, code lost:
        return new com.google.android.gms.internal.measurement.C0547g(java.lang.Double.valueOf((double) q()));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:413:?, code lost:
        return new com.google.android.gms.internal.measurement.C0597q(x(r9));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:414:?, code lost:
        return new com.google.android.gms.internal.measurement.C0532d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:415:?, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:416:?, code lost:
        return r19;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:417:?, code lost:
        return r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:418:?, code lost:
        return k();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:419:?, code lost:
        return r27;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:420:?, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:421:?, code lost:
        return r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:422:?, code lost:
        return B8.g.A(r15, r28, r29, false);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:423:?, code lost:
        return B8.g.A(r15, r28, r29, true);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:424:?, code lost:
        return new com.google.android.gms.internal.measurement.C0547g(java.lang.Double.valueOf((double) q()));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:425:?, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:426:?, code lost:
        return new com.google.android.gms.internal.measurement.C0532d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:427:?, code lost:
        return B8.g.B(r15, r6, (com.google.android.gms.internal.measurement.C0577m) r0, (java.lang.Boolean) null, (java.lang.Boolean) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:428:?, code lost:
        return new com.google.android.gms.internal.measurement.C0547g(java.lang.Double.valueOf(-1.0d));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:429:?, code lost:
        return r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:430:?, code lost:
        return new com.google.android.gms.internal.measurement.C0547g(java.lang.Double.valueOf(-1.0d));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:431:?, code lost:
        return com.google.android.gms.internal.measurement.C0582n.f13593m0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:432:?, code lost:
        return new com.google.android.gms.internal.measurement.C0597q(x(r9));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:433:?, code lost:
        return new com.google.android.gms.internal.measurement.C0547g(java.lang.Double.valueOf(-1.0d));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:434:?, code lost:
        return new com.google.android.gms.internal.measurement.C0547g(java.lang.Double.valueOf(r2));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:435:?, code lost:
        return new com.google.android.gms.internal.measurement.C0547g(java.lang.Double.valueOf(-1.0d));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:436:?, code lost:
        return new com.google.android.gms.internal.measurement.C0532d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:437:?, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0118, code lost:
        r3 = r17;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x011a, code lost:
        r8 = r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0125, code lost:
        r3 = r17;
        r8 = r18;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x01b9  */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x01c5  */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x01d1  */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x01df  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x011e  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x012b  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0134  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x013d  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0146  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x014f  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x015c  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0165  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x016e  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x0177  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x017f  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0188  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0190  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x0199  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x01a1  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x01ad  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.gms.internal.measurement.C0582n j(java.lang.String r27, I4.w r28, java.util.ArrayList r29) {
        /*
            r26 = this;
            r0 = r26
            r1 = r27
            r2 = r28
            r3 = r29
            java.lang.String r9 = "concat"
            boolean r10 = r9.equals(r1)
            java.lang.String r11 = "unshift"
            java.lang.String r12 = "toString"
            java.lang.String r13 = "splice"
            java.lang.String r14 = "sort"
            java.lang.String r15 = "some"
            java.lang.String r4 = "slice"
            java.lang.String r7 = "shift"
            java.lang.String r6 = "reverse"
            java.lang.String r8 = "reduceRight"
            java.lang.String r5 = "reduce"
            r16 = r9
            java.lang.String r9 = "push"
            java.lang.String r0 = "pop"
            java.lang.String r2 = "map"
            java.lang.String r3 = "lastIndexOf"
            r17 = r11
            java.lang.String r11 = "join"
            r18 = r12
            java.lang.String r12 = "indexOf"
            r19 = r13
            java.lang.String r13 = "forEach"
            r20 = r14
            java.lang.String r14 = "filter"
            r21 = r15
            java.lang.String r15 = "every"
            if (r10 != 0) goto L_0x010e
            boolean r10 = r15.equals(r1)
            if (r10 != 0) goto L_0x010e
            boolean r10 = r14.equals(r1)
            if (r10 != 0) goto L_0x010e
            boolean r10 = r13.equals(r1)
            if (r10 != 0) goto L_0x010e
            boolean r10 = r12.equals(r1)
            if (r10 != 0) goto L_0x010e
            boolean r10 = r11.equals(r1)
            if (r10 != 0) goto L_0x010e
            boolean r10 = r3.equals(r1)
            if (r10 != 0) goto L_0x010e
            boolean r10 = r2.equals(r1)
            if (r10 != 0) goto L_0x010e
            boolean r10 = r0.equals(r1)
            if (r10 != 0) goto L_0x010e
            boolean r10 = r9.equals(r1)
            if (r10 != 0) goto L_0x010e
            boolean r10 = r5.equals(r1)
            if (r10 != 0) goto L_0x010e
            boolean r10 = r8.equals(r1)
            if (r10 != 0) goto L_0x010e
            boolean r10 = r6.equals(r1)
            if (r10 != 0) goto L_0x010e
            boolean r10 = r7.equals(r1)
            if (r10 != 0) goto L_0x010e
            boolean r10 = r4.equals(r1)
            if (r10 != 0) goto L_0x010e
            r10 = r21
            boolean r21 = r10.equals(r1)
            if (r21 != 0) goto L_0x00fe
            r21 = r0
            r0 = r20
            boolean r20 = r0.equals(r1)
            if (r20 != 0) goto L_0x00f8
            r20 = r2
            r2 = r19
            boolean r19 = r2.equals(r1)
            if (r19 != 0) goto L_0x00ea
            r19 = r3
            r3 = r18
            boolean r18 = r3.equals(r1)
            if (r18 != 0) goto L_0x00e5
            r18 = r3
            r3 = r17
            boolean r17 = r3.equals(r1)
            if (r17 == 0) goto L_0x00d5
        L_0x00c6:
            r17 = r14
            r14 = r21
            r25 = r20
            r20 = r2
            r2 = r19
            r19 = r5
            r5 = r25
            goto L_0x0111
        L_0x00d5:
            com.google.android.gms.internal.measurement.q r0 = new com.google.android.gms.internal.measurement.q
            r0.<init>(r1)
            r1 = r26
            r2 = r28
            r3 = r29
            com.google.android.gms.internal.measurement.n r0 = android.support.v4.media.session.h.B(r1, r0, r2, r3)
            return r0
        L_0x00e5:
            r18 = r3
            r3 = r17
            goto L_0x00c6
        L_0x00ea:
            r19 = r5
            r5 = r20
            r20 = r2
        L_0x00f0:
            r2 = r3
            r3 = r17
            r17 = r14
            r14 = r21
            goto L_0x0111
        L_0x00f8:
            r20 = r19
            r19 = r5
            r5 = r2
            goto L_0x00f0
        L_0x00fe:
            r25 = r14
            r14 = r0
            r0 = r20
            r20 = r19
            r19 = r5
            r5 = r2
            r2 = r3
            r3 = r17
            r17 = r25
            goto L_0x0111
        L_0x010e:
            r10 = r21
            goto L_0x00fe
        L_0x0111:
            int r21 = r27.hashCode()
            switch(r21) {
                case -1776922004: goto L_0x01df;
                case -1354795244: goto L_0x01d1;
                case -1274492040: goto L_0x01c5;
                case -934873754: goto L_0x01b9;
                case -895859076: goto L_0x01ad;
                case -678635926: goto L_0x01a1;
                case -467511597: goto L_0x0199;
                case -277637751: goto L_0x0190;
                case 107868: goto L_0x0188;
                case 111185: goto L_0x017f;
                case 3267882: goto L_0x0177;
                case 3452698: goto L_0x016e;
                case 3536116: goto L_0x0165;
                case 3536286: goto L_0x015c;
                case 96891675: goto L_0x014f;
                case 109407362: goto L_0x0146;
                case 109526418: goto L_0x013d;
                case 965561430: goto L_0x0134;
                case 1099846370: goto L_0x012b;
                case 1943291465: goto L_0x011e;
                default: goto L_0x0118;
            }
        L_0x0118:
            r3 = r17
        L_0x011a:
            r8 = r18
            goto L_0x01ec
        L_0x011e:
            boolean r1 = r1.equals(r12)
            if (r1 == 0) goto L_0x0118
            r1 = 4
        L_0x0125:
            r3 = r17
            r8 = r18
            goto L_0x01ed
        L_0x012b:
            boolean r1 = r1.equals(r6)
            if (r1 == 0) goto L_0x0118
            r1 = 12
            goto L_0x0125
        L_0x0134:
            boolean r1 = r1.equals(r8)
            if (r1 == 0) goto L_0x0118
            r1 = 11
            goto L_0x0125
        L_0x013d:
            boolean r1 = r1.equals(r4)
            if (r1 == 0) goto L_0x0118
            r1 = 14
            goto L_0x0125
        L_0x0146:
            boolean r1 = r1.equals(r7)
            if (r1 == 0) goto L_0x0118
            r1 = 13
            goto L_0x0125
        L_0x014f:
            boolean r1 = r1.equals(r15)
            if (r1 == 0) goto L_0x0118
            r3 = r17
            r8 = r18
            r1 = 1
            goto L_0x01ed
        L_0x015c:
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x0118
            r1 = 16
            goto L_0x0125
        L_0x0165:
            boolean r1 = r1.equals(r10)
            if (r1 == 0) goto L_0x0118
            r1 = 15
            goto L_0x0125
        L_0x016e:
            boolean r1 = r1.equals(r9)
            if (r1 == 0) goto L_0x0118
            r1 = 9
            goto L_0x0125
        L_0x0177:
            boolean r1 = r1.equals(r11)
            if (r1 == 0) goto L_0x0118
            r1 = 5
            goto L_0x0125
        L_0x017f:
            boolean r1 = r1.equals(r14)
            if (r1 == 0) goto L_0x0118
            r1 = 8
            goto L_0x0125
        L_0x0188:
            boolean r1 = r1.equals(r5)
            if (r1 == 0) goto L_0x0118
            r1 = 7
            goto L_0x0125
        L_0x0190:
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0118
            r1 = 19
            goto L_0x0125
        L_0x0199:
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0118
            r1 = 6
            goto L_0x0125
        L_0x01a1:
            boolean r1 = r1.equals(r13)
            if (r1 == 0) goto L_0x0118
            r3 = r17
            r8 = r18
            r1 = 3
            goto L_0x01ed
        L_0x01ad:
            r3 = r20
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0118
            r1 = 17
            goto L_0x0125
        L_0x01b9:
            r3 = r19
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0118
            r1 = 10
            goto L_0x0125
        L_0x01c5:
            r3 = r17
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x011a
            r8 = r18
            r1 = 2
            goto L_0x01ed
        L_0x01d1:
            r8 = r16
            r3 = r17
            boolean r1 = r1.equals(r8)
            if (r1 == 0) goto L_0x011a
            r8 = r18
            r1 = 0
            goto L_0x01ed
        L_0x01df:
            r3 = r17
            r8 = r18
            boolean r1 = r1.equals(r8)
            if (r1 == 0) goto L_0x01ec
            r1 = 18
            goto L_0x01ed
        L_0x01ec:
            r1 = -1
        L_0x01ed:
            com.google.android.gms.internal.measurement.r r9 = com.google.android.gms.internal.measurement.C0582n.f13587f0
            r27 = r9
            java.lang.String r9 = ","
            r17 = r3
            r16 = r15
            r15 = r26
            java.util.TreeMap r3 = r15.f13504a
            com.google.android.gms.internal.measurement.e r18 = com.google.android.gms.internal.measurement.C0582n.f13591k0
            com.google.android.gms.internal.measurement.e r19 = com.google.android.gms.internal.measurement.C0582n.f13592l0
            r20 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            r22 = r13
            java.lang.String r13 = "Callback should be a method"
            r23 = r11
            r24 = r12
            r11 = 0
            switch(r1) {
                case 0: goto L_0x08a5;
                case 1: goto L_0x0864;
                case 2: goto L_0x0801;
                case 3: goto L_0x07cf;
                case 4: goto L_0x072c;
                case 5: goto L_0x06e8;
                case 6: goto L_0x0634;
                case 7: goto L_0x05fe;
                case 8: goto L_0x05e5;
                case 9: goto L_0x05ab;
                case 10: goto L_0x05a0;
                case 11: goto L_0x0595;
                case 12: goto L_0x055b;
                case 13: goto L_0x0542;
                case 14: goto L_0x04b3;
                case 15: goto L_0x043c;
                case 16: goto L_0x03de;
                case 17: goto L_0x02b7;
                case 18: goto L_0x02a6;
                case 19: goto L_0x0215;
                default: goto L_0x020d;
            }
        L_0x020d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Command not supported"
            r0.<init>(r1)
            throw r0
        L_0x0215:
            boolean r0 = r29.isEmpty()
            if (r0 != 0) goto L_0x0296
            com.google.android.gms.internal.measurement.d r0 = new com.google.android.gms.internal.measurement.d
            r0.<init>()
            java.util.Iterator r1 = r29.iterator()
        L_0x0224:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x024e
            java.lang.Object r2 = r1.next()
            com.google.android.gms.internal.measurement.n r2 = (com.google.android.gms.internal.measurement.C0582n) r2
            r6 = r28
            java.lang.Object r4 = r6.f2684c
            com.google.android.gms.internal.measurement.t r4 = (com.google.android.gms.internal.measurement.C0611t) r4
            com.google.android.gms.internal.measurement.n r2 = r4.c(r6, r2)
            boolean r4 = r2 instanceof com.google.android.gms.internal.measurement.C0542f
            if (r4 != 0) goto L_0x0246
            int r4 = r0.q()
            r0.s(r4, r2)
            goto L_0x0224
        L_0x0246:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Argument evaluation failed"
            r0.<init>(r1)
            throw r0
        L_0x024e:
            int r1 = r0.q()
            java.util.Iterator r2 = r26.m()
        L_0x0256:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x0273
            java.lang.Object r4 = r2.next()
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r5 = r4.intValue()
            int r5 = r5 + r1
            int r4 = r4.intValue()
            com.google.android.gms.internal.measurement.n r4 = r15.r(r4)
            r0.s(r5, r4)
            goto L_0x0256
        L_0x0273:
            r3.clear()
            java.util.Iterator r1 = r0.m()
        L_0x027a:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0296
            java.lang.Object r2 = r1.next()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r3 = r2.intValue()
            int r2 = r2.intValue()
            com.google.android.gms.internal.measurement.n r2 = r0.r(r2)
            r15.s(r3, r2)
            goto L_0x027a
        L_0x0296:
            com.google.android.gms.internal.measurement.g r1 = new com.google.android.gms.internal.measurement.g
            int r0 = r26.q()
            double r2 = (double) r0
            java.lang.Double r0 = java.lang.Double.valueOf(r2)
            r1.<init>(r0)
            goto L_0x0909
        L_0x02a6:
            r1 = r29
            r0 = 0
            O2.a.o(r8, r0, r1)
            com.google.android.gms.internal.measurement.q r1 = new com.google.android.gms.internal.measurement.q
            java.lang.String r0 = r15.x(r9)
            r1.<init>(r0)
            goto L_0x0909
        L_0x02b7:
            r6 = r28
            r1 = r29
            r0 = 0
            boolean r2 = r29.isEmpty()
            if (r2 == 0) goto L_0x02c9
            com.google.android.gms.internal.measurement.d r1 = new com.google.android.gms.internal.measurement.d
            r1.<init>()
            goto L_0x0909
        L_0x02c9:
            java.lang.Object r2 = r1.get(r0)
            com.google.android.gms.internal.measurement.n r2 = (com.google.android.gms.internal.measurement.C0582n) r2
            java.lang.Object r0 = r6.f2684c
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C0611t) r0
            com.google.android.gms.internal.measurement.n r0 = r0.c(r6, r2)
            java.lang.Double r0 = r0.c()
            double r4 = r0.doubleValue()
            double r4 = O2.a.v(r4)
            int r0 = (int) r4
            if (r0 >= 0) goto L_0x02f2
            int r2 = r26.q()
            int r2 = r2 + r0
            r0 = 0
            int r2 = java.lang.Math.max(r0, r2)
            r0 = r2
            goto L_0x02fc
        L_0x02f2:
            int r2 = r26.q()
            if (r0 <= r2) goto L_0x02fc
            int r0 = r26.q()
        L_0x02fc:
            int r2 = r26.q()
            com.google.android.gms.internal.measurement.d r4 = new com.google.android.gms.internal.measurement.d
            r4.<init>()
            int r5 = r29.size()
            r7 = 1
            if (r5 <= r7) goto L_0x03c8
            java.lang.Object r5 = r1.get(r7)
            com.google.android.gms.internal.measurement.n r5 = (com.google.android.gms.internal.measurement.C0582n) r5
            java.lang.Object r7 = r6.f2684c
            com.google.android.gms.internal.measurement.t r7 = (com.google.android.gms.internal.measurement.C0611t) r7
            com.google.android.gms.internal.measurement.n r5 = r7.c(r6, r5)
            java.lang.Double r5 = r5.c()
            double r8 = r5.doubleValue()
            double r8 = O2.a.v(r8)
            int r5 = (int) r8
            r8 = 0
            int r5 = java.lang.Math.max(r8, r5)
            if (r5 <= 0) goto L_0x0348
            r8 = r0
        L_0x032f:
            int r9 = r0 + r5
            int r9 = java.lang.Math.min(r2, r9)
            if (r8 >= r9) goto L_0x0348
            com.google.android.gms.internal.measurement.n r9 = r15.r(r0)
            int r10 = r4.q()
            r4.s(r10, r9)
            r15.v(r0)
            r9 = 1
            int r8 = r8 + r9
            goto L_0x032f
        L_0x0348:
            int r2 = r29.size()
            r5 = 2
            if (r2 <= r5) goto L_0x03db
            r2 = 2
        L_0x0350:
            int r5 = r29.size()
            if (r2 >= r5) goto L_0x03db
            java.lang.Object r5 = r1.get(r2)
            com.google.android.gms.internal.measurement.n r5 = (com.google.android.gms.internal.measurement.C0582n) r5
            com.google.android.gms.internal.measurement.n r5 = r7.c(r6, r5)
            boolean r8 = r5 instanceof com.google.android.gms.internal.measurement.C0542f
            if (r8 != 0) goto L_0x03c0
            int r8 = r0 + r2
            int r8 = r8 + -2
            if (r8 < 0) goto L_0x039f
            int r9 = r26.q()
            if (r8 < r9) goto L_0x0375
            r15.s(r8, r5)
            r12 = 1
            goto L_0x039d
        L_0x0375:
            java.lang.Object r9 = r3.lastKey()
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r9 = r9.intValue()
        L_0x037f:
            if (r9 < r8) goto L_0x0399
            java.lang.Integer r10 = java.lang.Integer.valueOf(r9)
            java.lang.Object r11 = r3.get(r10)
            com.google.android.gms.internal.measurement.n r11 = (com.google.android.gms.internal.measurement.C0582n) r11
            r12 = 1
            if (r11 == 0) goto L_0x0396
            int r13 = r9 + 1
            r15.s(r13, r11)
            r3.remove(r10)
        L_0x0396:
            r10 = -1
            int r9 = r9 + r10
            goto L_0x037f
        L_0x0399:
            r12 = 1
            r15.s(r8, r5)
        L_0x039d:
            int r2 = r2 + r12
            goto L_0x0350
        L_0x039f:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = java.lang.String.valueOf(r8)
            int r1 = r1.length()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            int r1 = r1 + 21
            r2.<init>(r1)
            java.lang.String r1 = "Invalid value index: "
            r2.append(r1)
            r2.append(r8)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
        L_0x03c0:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Failed to parse elements to add"
            r0.<init>(r1)
            throw r0
        L_0x03c8:
            if (r0 >= r2) goto L_0x03db
            com.google.android.gms.internal.measurement.n r1 = r15.r(r0)
            int r3 = r4.q()
            r4.s(r3, r1)
            r15.s(r0, r11)
            r5 = 1
            int r0 = r0 + r5
            goto L_0x03c8
        L_0x03db:
            r1 = r4
            goto L_0x0909
        L_0x03de:
            r6 = r28
            r1 = r29
            r5 = 1
            O2.a.q(r0, r5, r1)
            int r0 = r26.q()
            r2 = 2
            if (r0 < r2) goto L_0x0592
            java.util.List r0 = r26.l()
            boolean r2 = r29.isEmpty()
            if (r2 != 0) goto L_0x0416
            r2 = 0
            java.lang.Object r1 = r1.get(r2)
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.C0582n) r1
            java.lang.Object r2 = r6.f2684c
            com.google.android.gms.internal.measurement.t r2 = (com.google.android.gms.internal.measurement.C0611t) r2
            com.google.android.gms.internal.measurement.n r1 = r2.c(r6, r1)
            boolean r2 = r1 instanceof com.google.android.gms.internal.measurement.C0552h
            if (r2 == 0) goto L_0x040e
            r11 = r1
            com.google.android.gms.internal.measurement.h r11 = (com.google.android.gms.internal.measurement.C0552h) r11
            goto L_0x0416
        L_0x040e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Comparator should be a method"
            r0.<init>(r1)
            throw r0
        L_0x0416:
            com.google.android.gms.internal.measurement.u r1 = new com.google.android.gms.internal.measurement.u
            r1.<init>(r11, r6)
            java.util.Collections.sort(r0, r1)
            r3.clear()
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r0 = r0.iterator()
            r5 = 0
        L_0x0428:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0592
            java.lang.Object r1 = r0.next()
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.C0582n) r1
            r2 = 1
            int r3 = r5 + 1
            r15.s(r5, r1)
            r5 = r3
            goto L_0x0428
        L_0x043c:
            r6 = r28
            r1 = r29
            r2 = 1
            O2.a.o(r10, r2, r1)
            r0 = 0
            java.lang.Object r1 = r1.get(r0)
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.C0582n) r1
            java.lang.Object r0 = r6.f2684c
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C0611t) r0
            com.google.android.gms.internal.measurement.n r0 = r0.c(r6, r1)
            boolean r1 = r0 instanceof com.google.android.gms.internal.measurement.C0552h
            if (r1 == 0) goto L_0x04ad
            int r1 = r26.q()
            if (r1 != 0) goto L_0x0461
        L_0x045d:
            r1 = r19
            goto L_0x0909
        L_0x0461:
            com.google.android.gms.internal.measurement.h r0 = (com.google.android.gms.internal.measurement.C0552h) r0
            java.util.Iterator r1 = r26.m()
        L_0x0467:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x045d
            java.lang.Object r2 = r1.next()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            boolean r3 = r15.u(r2)
            if (r3 == 0) goto L_0x0467
            com.google.android.gms.internal.measurement.n r3 = r15.r(r2)
            double r4 = (double) r2
            com.google.android.gms.internal.measurement.g r2 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r4 = java.lang.Double.valueOf(r4)
            r2.<init>(r4)
            r4 = 3
            com.google.android.gms.internal.measurement.n[] r5 = new com.google.android.gms.internal.measurement.C0582n[r4]
            r7 = 0
            r5[r7] = r3
            r3 = 1
            r5[r3] = r2
            r2 = 2
            r5[r2] = r15
            java.util.List r2 = java.util.Arrays.asList(r5)
            com.google.android.gms.internal.measurement.n r2 = r0.d(r6, r2)
            java.lang.Boolean r2 = r2.a()
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L_0x0467
        L_0x04a9:
            r1 = r18
            goto L_0x0909
        L_0x04ad:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r13)
            throw r0
        L_0x04b3:
            r6 = r28
            r1 = r29
            r0 = 2
            O2.a.q(r4, r0, r1)
            boolean r0 = r29.isEmpty()
            if (r0 == 0) goto L_0x04c7
            com.google.android.gms.internal.measurement.n r1 = r26.k()
            goto L_0x0909
        L_0x04c7:
            int r0 = r26.q()
            double r2 = (double) r0
            r0 = 0
            java.lang.Object r0 = r1.get(r0)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C0582n) r0
            java.lang.Object r4 = r6.f2684c
            com.google.android.gms.internal.measurement.t r4 = (com.google.android.gms.internal.measurement.C0611t) r4
            com.google.android.gms.internal.measurement.n r0 = r4.c(r6, r0)
            java.lang.Double r0 = r0.c()
            double r4 = r0.doubleValue()
            double r4 = O2.a.v(r4)
            r7 = 0
            int r0 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r0 >= 0) goto L_0x04f3
            double r4 = r4 + r2
            double r4 = java.lang.Math.max(r4, r7)
            goto L_0x04f7
        L_0x04f3:
            double r4 = java.lang.Math.min(r4, r2)
        L_0x04f7:
            int r0 = r29.size()
            r7 = 2
            if (r0 != r7) goto L_0x0529
            r0 = 1
            java.lang.Object r1 = r1.get(r0)
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.C0582n) r1
            java.lang.Object r0 = r6.f2684c
            com.google.android.gms.internal.measurement.t r0 = (com.google.android.gms.internal.measurement.C0611t) r0
            com.google.android.gms.internal.measurement.n r0 = r0.c(r6, r1)
            java.lang.Double r0 = r0.c()
            double r0 = r0.doubleValue()
            double r0 = O2.a.v(r0)
            r6 = 0
            int r8 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r8 >= 0) goto L_0x0525
            double r2 = r2 + r0
            double r2 = java.lang.Math.max(r2, r6)
            goto L_0x0529
        L_0x0525:
            double r2 = java.lang.Math.min(r2, r0)
        L_0x0529:
            com.google.android.gms.internal.measurement.d r1 = new com.google.android.gms.internal.measurement.d
            r1.<init>()
            int r0 = (int) r4
        L_0x052f:
            double r4 = (double) r0
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 >= 0) goto L_0x0909
            com.google.android.gms.internal.measurement.n r4 = r15.r(r0)
            int r5 = r1.q()
            r1.s(r5, r4)
            r4 = 1
            int r0 = r0 + r4
            goto L_0x052f
        L_0x0542:
            r1 = r29
            r0 = 0
            O2.a.o(r7, r0, r1)
            int r1 = r26.q()
            if (r1 != 0) goto L_0x0552
        L_0x054e:
            r1 = r27
            goto L_0x0909
        L_0x0552:
            com.google.android.gms.internal.measurement.n r1 = r15.r(r0)
            r15.v(r0)
            goto L_0x0909
        L_0x055b:
            r1 = r29
            r0 = 0
            O2.a.o(r6, r0, r1)
            int r0 = r26.q()
            if (r0 == 0) goto L_0x0592
            r1 = 2
            r5 = 0
        L_0x0569:
            int r2 = r0 / 2
            if (r5 >= r2) goto L_0x0592
            boolean r1 = r15.u(r5)
            if (r1 == 0) goto L_0x058e
            com.google.android.gms.internal.measurement.n r1 = r15.r(r5)
            r15.s(r5, r11)
            r2 = -1
            int r7 = r0 + -1
            int r7 = r7 - r5
            boolean r2 = r15.u(r7)
            if (r2 == 0) goto L_0x058b
            com.google.android.gms.internal.measurement.n r2 = r15.r(r7)
            r15.s(r5, r2)
        L_0x058b:
            r15.s(r7, r1)
        L_0x058e:
            r2 = 1
            int r5 = r5 + r2
            r1 = 2
            goto L_0x0569
        L_0x0592:
            r1 = r15
            goto L_0x0909
        L_0x0595:
            r6 = r28
            r1 = r29
            r0 = 0
            com.google.android.gms.internal.measurement.n r1 = B8.g.A(r15, r6, r1, r0)
            goto L_0x0909
        L_0x05a0:
            r6 = r28
            r1 = r29
            r2 = 1
            com.google.android.gms.internal.measurement.n r1 = B8.g.A(r15, r6, r1, r2)
            goto L_0x0909
        L_0x05ab:
            r6 = r28
            r1 = r29
            boolean r0 = r29.isEmpty()
            if (r0 != 0) goto L_0x05d5
            java.util.Iterator r0 = r29.iterator()
        L_0x05b9:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x05d5
            java.lang.Object r1 = r0.next()
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.C0582n) r1
            java.lang.Object r2 = r6.f2684c
            com.google.android.gms.internal.measurement.t r2 = (com.google.android.gms.internal.measurement.C0611t) r2
            com.google.android.gms.internal.measurement.n r1 = r2.c(r6, r1)
            int r2 = r26.q()
            r15.s(r2, r1)
            goto L_0x05b9
        L_0x05d5:
            com.google.android.gms.internal.measurement.g r1 = new com.google.android.gms.internal.measurement.g
            int r0 = r26.q()
            double r2 = (double) r0
            java.lang.Double r0 = java.lang.Double.valueOf(r2)
            r1.<init>(r0)
            goto L_0x0909
        L_0x05e5:
            r1 = r29
            r0 = 0
            O2.a.o(r14, r0, r1)
            int r0 = r26.q()
            if (r0 != 0) goto L_0x05f3
            goto L_0x054e
        L_0x05f3:
            r1 = -1
            int r0 = r0 + r1
            com.google.android.gms.internal.measurement.n r1 = r15.r(r0)
            r15.v(r0)
            goto L_0x0909
        L_0x05fe:
            r6 = r28
            r1 = r29
            r0 = 0
            r2 = 1
            O2.a.o(r5, r2, r1)
            java.lang.Object r0 = r1.get(r0)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C0582n) r0
            java.lang.Object r1 = r6.f2684c
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C0611t) r1
            com.google.android.gms.internal.measurement.n r0 = r1.c(r6, r0)
            boolean r1 = r0 instanceof com.google.android.gms.internal.measurement.C0577m
            if (r1 == 0) goto L_0x062e
            int r1 = r26.q()
            if (r1 != 0) goto L_0x0626
            com.google.android.gms.internal.measurement.d r1 = new com.google.android.gms.internal.measurement.d
            r1.<init>()
            goto L_0x0909
        L_0x0626:
            com.google.android.gms.internal.measurement.m r0 = (com.google.android.gms.internal.measurement.C0577m) r0
            com.google.android.gms.internal.measurement.d r1 = B8.g.B(r15, r6, r0, r11, r11)
            goto L_0x0909
        L_0x062e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r13)
            throw r0
        L_0x0634:
            r6 = r28
            r1 = r29
            r0 = 2
            O2.a.q(r2, r0, r1)
            boolean r0 = r29.isEmpty()
            if (r0 != 0) goto L_0x0652
            r0 = 0
            java.lang.Object r0 = r1.get(r0)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C0582n) r0
            java.lang.Object r2 = r6.f2684c
            com.google.android.gms.internal.measurement.t r2 = (com.google.android.gms.internal.measurement.C0611t) r2
            com.google.android.gms.internal.measurement.n r9 = r2.c(r6, r0)
            goto L_0x0654
        L_0x0652:
            r9 = r27
        L_0x0654:
            int r0 = r26.q()
            r2 = -1
            int r0 = r0 + r2
            int r2 = r29.size()
            r3 = 1
            if (r2 <= r3) goto L_0x069f
            java.lang.Object r0 = r1.get(r3)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C0582n) r0
            java.lang.Object r1 = r6.f2684c
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C0611t) r1
            com.google.android.gms.internal.measurement.n r0 = r1.c(r6, r0)
            java.lang.Double r1 = r0.c()
            double r1 = r1.doubleValue()
            boolean r1 = java.lang.Double.isNaN(r1)
            if (r1 == 0) goto L_0x0687
            int r0 = r26.q()
            r1 = -1
            int r0 = r0 + r1
            double r0 = (double) r0
        L_0x0684:
            r2 = 0
            goto L_0x0694
        L_0x0687:
            java.lang.Double r0 = r0.c()
            double r0 = r0.doubleValue()
            double r0 = O2.a.v(r0)
            goto L_0x0684
        L_0x0694:
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 >= 0) goto L_0x06a2
            int r4 = r26.q()
            double r4 = (double) r4
            double r0 = r0 + r4
            goto L_0x06a2
        L_0x069f:
            r2 = 0
            double r0 = (double) r0
        L_0x06a2:
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 >= 0) goto L_0x06b1
            com.google.android.gms.internal.measurement.g r1 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r0 = java.lang.Double.valueOf(r20)
            r1.<init>(r0)
            goto L_0x0909
        L_0x06b1:
            int r2 = r26.q()
            double r2 = (double) r2
            double r0 = java.lang.Math.min(r2, r0)
            int r0 = (int) r0
        L_0x06bb:
            if (r0 < 0) goto L_0x06dd
            boolean r1 = r15.u(r0)
            if (r1 == 0) goto L_0x06da
            com.google.android.gms.internal.measurement.n r1 = r15.r(r0)
            boolean r1 = O2.a.t(r1, r9)
            if (r1 == 0) goto L_0x06da
            double r0 = (double) r0
            com.google.android.gms.internal.measurement.g r2 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            r2.<init>(r0)
        L_0x06d7:
            r1 = r2
            goto L_0x0909
        L_0x06da:
            r1 = -1
            int r0 = r0 + r1
            goto L_0x06bb
        L_0x06dd:
            com.google.android.gms.internal.measurement.g r1 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r0 = java.lang.Double.valueOf(r20)
            r1.<init>(r0)
            goto L_0x0909
        L_0x06e8:
            r6 = r28
            r1 = r29
            r0 = r23
            r2 = 1
            O2.a.q(r0, r2, r1)
            int r0 = r26.q()
            if (r0 != 0) goto L_0x06fc
            com.google.android.gms.internal.measurement.q r1 = com.google.android.gms.internal.measurement.C0582n.f13593m0
            goto L_0x0909
        L_0x06fc:
            boolean r0 = r29.isEmpty()
            if (r0 != 0) goto L_0x0721
            r0 = 0
            java.lang.Object r0 = r1.get(r0)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C0582n) r0
            java.lang.Object r1 = r6.f2684c
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C0611t) r1
            com.google.android.gms.internal.measurement.n r0 = r1.c(r6, r0)
            boolean r1 = r0 instanceof com.google.android.gms.internal.measurement.C0572l
            if (r1 != 0) goto L_0x071f
            boolean r1 = r0 instanceof com.google.android.gms.internal.measurement.r
            if (r1 == 0) goto L_0x071a
            goto L_0x071f
        L_0x071a:
            java.lang.String r9 = r0.b()
            goto L_0x0721
        L_0x071f:
            java.lang.String r9 = ""
        L_0x0721:
            com.google.android.gms.internal.measurement.q r1 = new com.google.android.gms.internal.measurement.q
            java.lang.String r0 = r15.x(r9)
            r1.<init>(r0)
            goto L_0x0909
        L_0x072c:
            r6 = r28
            r1 = r29
            r0 = r24
            r2 = 2
            O2.a.q(r0, r2, r1)
            boolean r0 = r29.isEmpty()
            if (r0 != 0) goto L_0x074c
            r0 = 0
            java.lang.Object r0 = r1.get(r0)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C0582n) r0
            java.lang.Object r2 = r6.f2684c
            com.google.android.gms.internal.measurement.t r2 = (com.google.android.gms.internal.measurement.C0611t) r2
            com.google.android.gms.internal.measurement.n r9 = r2.c(r6, r0)
            goto L_0x074e
        L_0x074c:
            r9 = r27
        L_0x074e:
            int r0 = r29.size()
            r2 = 1
            if (r0 <= r2) goto L_0x0793
            java.lang.Object r0 = r1.get(r2)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C0582n) r0
            java.lang.Object r1 = r6.f2684c
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C0611t) r1
            com.google.android.gms.internal.measurement.n r0 = r1.c(r6, r0)
            java.lang.Double r0 = r0.c()
            double r0 = r0.doubleValue()
            double r0 = O2.a.v(r0)
            int r2 = r26.q()
            double r2 = (double) r2
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 < 0) goto L_0x0783
            com.google.android.gms.internal.measurement.g r1 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r0 = java.lang.Double.valueOf(r20)
            r1.<init>(r0)
            goto L_0x0909
        L_0x0783:
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 >= 0) goto L_0x0791
            int r2 = r26.q()
            double r2 = (double) r2
            double r11 = r2 + r0
            goto L_0x0796
        L_0x0791:
            r11 = r0
            goto L_0x0796
        L_0x0793:
            r2 = 0
            r11 = r2
        L_0x0796:
            java.util.Iterator r0 = r26.m()
        L_0x079a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x07c4
            java.lang.Object r1 = r0.next()
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            double r2 = (double) r1
            int r4 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r4 < 0) goto L_0x079a
            com.google.android.gms.internal.measurement.n r1 = r15.r(r1)
            boolean r1 = O2.a.t(r1, r9)
            if (r1 == 0) goto L_0x079a
            com.google.android.gms.internal.measurement.g r1 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r0 = java.lang.Double.valueOf(r2)
            r1.<init>(r0)
            goto L_0x0909
        L_0x07c4:
            com.google.android.gms.internal.measurement.g r1 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r0 = java.lang.Double.valueOf(r20)
            r1.<init>(r0)
            goto L_0x0909
        L_0x07cf:
            r6 = r28
            r1 = r29
            r0 = r22
            r2 = 1
            O2.a.o(r0, r2, r1)
            r0 = 0
            java.lang.Object r0 = r1.get(r0)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C0582n) r0
            java.lang.Object r1 = r6.f2684c
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C0611t) r1
            com.google.android.gms.internal.measurement.n r0 = r1.c(r6, r0)
            boolean r1 = r0 instanceof com.google.android.gms.internal.measurement.C0577m
            if (r1 == 0) goto L_0x07fb
            int r1 = r3.size()
            if (r1 != 0) goto L_0x07f4
            goto L_0x054e
        L_0x07f4:
            com.google.android.gms.internal.measurement.m r0 = (com.google.android.gms.internal.measurement.C0577m) r0
            B8.g.B(r15, r6, r0, r11, r11)
            goto L_0x054e
        L_0x07fb:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r13)
            throw r0
        L_0x0801:
            r6 = r28
            r1 = r29
            r0 = r17
            r2 = 1
            O2.a.o(r0, r2, r1)
            r0 = 0
            java.lang.Object r0 = r1.get(r0)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C0582n) r0
            java.lang.Object r1 = r6.f2684c
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C0611t) r1
            com.google.android.gms.internal.measurement.n r0 = r1.c(r6, r0)
            boolean r1 = r0 instanceof com.google.android.gms.internal.measurement.C0577m
            if (r1 == 0) goto L_0x085e
            int r1 = r3.size()
            if (r1 != 0) goto L_0x082b
            com.google.android.gms.internal.measurement.d r1 = new com.google.android.gms.internal.measurement.d
            r1.<init>()
            goto L_0x0909
        L_0x082b:
            com.google.android.gms.internal.measurement.n r1 = r26.k()
            com.google.android.gms.internal.measurement.d r1 = (com.google.android.gms.internal.measurement.C0532d) r1
            com.google.android.gms.internal.measurement.m r0 = (com.google.android.gms.internal.measurement.C0577m) r0
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            com.google.android.gms.internal.measurement.d r0 = B8.g.B(r15, r6, r0, r11, r2)
            com.google.android.gms.internal.measurement.d r2 = new com.google.android.gms.internal.measurement.d
            r2.<init>()
            java.util.Iterator r0 = r0.m()
        L_0x0842:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x06d7
            java.lang.Object r3 = r0.next()
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            com.google.android.gms.internal.measurement.n r3 = r1.r(r3)
            int r4 = r2.q()
            r2.s(r4, r3)
            goto L_0x0842
        L_0x085e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r13)
            throw r0
        L_0x0864:
            r6 = r28
            r1 = r29
            r0 = r16
            r2 = 1
            O2.a.o(r0, r2, r1)
            r0 = 0
            java.lang.Object r0 = r1.get(r0)
            com.google.android.gms.internal.measurement.n r0 = (com.google.android.gms.internal.measurement.C0582n) r0
            java.lang.Object r1 = r6.f2684c
            com.google.android.gms.internal.measurement.t r1 = (com.google.android.gms.internal.measurement.C0611t) r1
            com.google.android.gms.internal.measurement.n r0 = r1.c(r6, r0)
            boolean r1 = r0 instanceof com.google.android.gms.internal.measurement.C0577m
            if (r1 == 0) goto L_0x089f
            int r1 = r26.q()
            if (r1 != 0) goto L_0x0889
            goto L_0x04a9
        L_0x0889:
            com.google.android.gms.internal.measurement.m r0 = (com.google.android.gms.internal.measurement.C0577m) r0
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            com.google.android.gms.internal.measurement.d r0 = B8.g.B(r15, r6, r0, r1, r2)
            int r0 = r0.q()
            int r1 = r26.q()
            if (r0 == r1) goto L_0x04a9
            goto L_0x045d
        L_0x089f:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r13)
            throw r0
        L_0x08a5:
            r6 = r28
            r1 = r29
            com.google.android.gms.internal.measurement.n r0 = r26.k()
            com.google.android.gms.internal.measurement.d r0 = (com.google.android.gms.internal.measurement.C0532d) r0
            boolean r2 = r29.isEmpty()
            if (r2 != 0) goto L_0x0908
            java.util.Iterator r1 = r29.iterator()
        L_0x08b9:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0908
            java.lang.Object r2 = r1.next()
            com.google.android.gms.internal.measurement.n r2 = (com.google.android.gms.internal.measurement.C0582n) r2
            java.lang.Object r3 = r6.f2684c
            com.google.android.gms.internal.measurement.t r3 = (com.google.android.gms.internal.measurement.C0611t) r3
            com.google.android.gms.internal.measurement.n r2 = r3.c(r6, r2)
            boolean r3 = r2 instanceof com.google.android.gms.internal.measurement.C0542f
            if (r3 != 0) goto L_0x0900
            int r3 = r0.q()
            boolean r4 = r2 instanceof com.google.android.gms.internal.measurement.C0532d
            if (r4 == 0) goto L_0x08fc
            com.google.android.gms.internal.measurement.d r2 = (com.google.android.gms.internal.measurement.C0532d) r2
            java.util.Iterator r4 = r2.m()
        L_0x08df:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x08b9
            java.lang.Object r5 = r4.next()
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r7 = r5.intValue()
            int r7 = r7 + r3
            int r5 = r5.intValue()
            com.google.android.gms.internal.measurement.n r5 = r2.r(r5)
            r0.s(r7, r5)
            goto L_0x08df
        L_0x08fc:
            r0.s(r3, r2)
            goto L_0x08b9
        L_0x0900:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Failed evaluation of arguments"
            r0.<init>(r1)
            throw r0
        L_0x0908:
            r1 = r0
        L_0x0909:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C0532d.j(java.lang.String, I4.w, java.util.ArrayList):com.google.android.gms.internal.measurement.n");
    }

    public final C0582n k() {
        C0532d dVar = new C0532d();
        for (Map.Entry entry : this.f13504a.entrySet()) {
            boolean z9 = entry.getValue() instanceof C0562j;
            TreeMap treeMap = dVar.f13504a;
            if (z9) {
                treeMap.put((Integer) entry.getKey(), (C0582n) entry.getValue());
            } else {
                treeMap.put((Integer) entry.getKey(), ((C0582n) entry.getValue()).k());
            }
        }
        return dVar;
    }

    public final List l() {
        ArrayList arrayList = new ArrayList(q());
        for (int i6 = 0; i6 < q(); i6++) {
            arrayList.add(r(i6));
        }
        return arrayList;
    }

    public final Iterator m() {
        return this.f13504a.keySet().iterator();
    }

    public final int q() {
        TreeMap treeMap = this.f13504a;
        if (treeMap.isEmpty()) {
            return 0;
        }
        return ((Integer) treeMap.lastKey()).intValue() + 1;
    }

    public final C0582n r(int i6) {
        C0582n nVar;
        if (i6 >= q()) {
            throw new IndexOutOfBoundsException("Attempting to get element outside of current array");
        } else if (!u(i6) || (nVar = (C0582n) this.f13504a.get(Integer.valueOf(i6))) == null) {
            return C0582n.f13587f0;
        } else {
            return nVar;
        }
    }

    public final void s(int i6, C0582n nVar) {
        if (i6 > 32468) {
            throw new IllegalStateException("Array too large");
        } else if (i6 >= 0) {
            TreeMap treeMap = this.f13504a;
            if (nVar == null) {
                treeMap.remove(Integer.valueOf(i6));
            } else {
                treeMap.put(Integer.valueOf(i6), nVar);
            }
        } else {
            StringBuilder sb = new StringBuilder(String.valueOf(i6).length() + 21);
            sb.append("Out of bounds index: ");
            sb.append(i6);
            throw new IndexOutOfBoundsException(sb.toString());
        }
    }

    public final String toString() {
        return x(",");
    }

    public final boolean u(int i6) {
        if (i6 >= 0) {
            TreeMap treeMap = this.f13504a;
            if (i6 <= ((Integer) treeMap.lastKey()).intValue()) {
                return treeMap.containsKey(Integer.valueOf(i6));
            }
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i6).length() + 21);
        sb.append("Out of bounds index: ");
        sb.append(i6);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public final void v(int i6) {
        TreeMap treeMap = this.f13504a;
        int intValue = ((Integer) treeMap.lastKey()).intValue();
        if (i6 <= intValue && i6 >= 0) {
            treeMap.remove(Integer.valueOf(i6));
            if (i6 == intValue) {
                int i9 = i6 - 1;
                Integer valueOf = Integer.valueOf(i9);
                if (!treeMap.containsKey(valueOf) && i9 >= 0) {
                    treeMap.put(valueOf, C0582n.f13587f0);
                    return;
                }
                return;
            }
            while (true) {
                i6++;
                if (i6 <= ((Integer) treeMap.lastKey()).intValue()) {
                    Integer valueOf2 = Integer.valueOf(i6);
                    C0582n nVar = (C0582n) treeMap.get(valueOf2);
                    if (nVar != null) {
                        treeMap.put(Integer.valueOf(i6 - 1), nVar);
                        treeMap.remove(valueOf2);
                    }
                } else {
                    return;
                }
            }
        }
    }

    public final String x(String str) {
        String str2;
        StringBuilder sb = new StringBuilder();
        if (!this.f13504a.isEmpty()) {
            int i6 = 0;
            while (true) {
                if (str == null) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                if (i6 >= q()) {
                    break;
                }
                C0582n r7 = r(i6);
                sb.append(str2);
                if (!(r7 instanceof r) && !(r7 instanceof C0572l)) {
                    sb.append(r7.b());
                }
                i6++;
            }
            sb.delete(0, str2.length());
        }
        return sb.toString();
    }

    public C0532d(List list) {
        this();
        if (list != null) {
            for (int i6 = 0; i6 < list.size(); i6++) {
                s(i6, (C0582n) list.get(i6));
            }
        }
    }
}
