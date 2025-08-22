package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.measurement.q  reason: case insensitive filesystem */
public final class C0597q implements Iterable, C0582n {

    /* renamed from: a  reason: collision with root package name */
    public final String f13609a;

    public C0597q(String str) {
        if (str != null) {
            this.f13609a = str;
            return;
        }
        throw new IllegalArgumentException("StringValue cannot be null.");
    }

    public final Boolean a() {
        return Boolean.valueOf(!this.f13609a.isEmpty());
    }

    public final String b() {
        return this.f13609a;
    }

    public final Double c() {
        String str = this.f13609a;
        if (str.isEmpty()) {
            return Double.valueOf(0.0d);
        }
        try {
            return Double.valueOf(str);
        } catch (NumberFormatException unused) {
            return Double.valueOf(Double.NaN);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0597q)) {
            return false;
        }
        return this.f13609a.equals(((C0597q) obj).f13609a);
    }

    public final Iterator f() {
        return new C0592p(this);
    }

    public final int hashCode() {
        return this.f13609a.hashCode();
    }

    public final Iterator iterator() {
        return new C0592p(this, 1);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x0182, code lost:
        O2.a.o("toUpperCase", 0, r23);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x0193, code lost:
        O2.a.o("toUpperCase", 0, r23);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x01a6, code lost:
        O2.a.o("toString", 0, r23);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x01ae, code lost:
        O2.a.o("toLowerCase", 0, r23);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x01c1, code lost:
        O2.a.o("toLocaleLowerCase", 0, r23);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x01d2, code lost:
        O2.a.o(r10, 0, r23);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x01e3, code lost:
        r1 = r23;
        O2.a.q("substring", 2, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x01ee, code lost:
        if (r23.isEmpty() != false) goto L_0x020e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x01f0, code lost:
        r3 = r22;
        r4 = (int) O2.a.v(((com.google.android.gms.internal.measurement.C0611t) r3.f2684c).c(r3, (com.google.android.gms.internal.measurement.C0582n) r1.get(0)).c().doubleValue());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x020e, code lost:
        r3 = r22;
        r4 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x0216, code lost:
        if (r23.size() <= 1) goto L_0x0235;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x0218, code lost:
        r1 = (int) O2.a.v(((com.google.android.gms.internal.measurement.C0611t) r3.f2684c).c(r3, (com.google.android.gms.internal.measurement.C0582n) r1.get(1)).c().doubleValue());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x0235, code lost:
        r1 = r2.length();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x023a, code lost:
        r4 = java.lang.Math.min(java.lang.Math.max(r4, 0), r2.length());
        r1 = java.lang.Math.min(java.lang.Math.max(r1, 0), r2.length());
        r3 = new com.google.android.gms.internal.measurement.C0597q(r2.substring(java.lang.Math.min(r4, r1), java.lang.Math.max(r4, r1)));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x0266, code lost:
        r3 = r22;
        r1 = r23;
        O2.a.q("split", 2, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x0272, code lost:
        if (r2.length() != 0) goto L_0x0285;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x0285, code lost:
        r5 = new java.util.ArrayList();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x028f, code lost:
        if (r23.isEmpty() == false) goto L_0x0296;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:0x0291, code lost:
        r5.add(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x0296, code lost:
        r4 = ((com.google.android.gms.internal.measurement.C0611t) r3.f2684c).c(r3, (com.google.android.gms.internal.measurement.C0582n) r1.get(0)).b();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x02ad, code lost:
        if (r23.size() <= 1) goto L_0x02d1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x02af, code lost:
        r6 = ((long) O2.a.u(((com.google.android.gms.internal.measurement.C0611t) r3.f2684c).c(r3, (com.google.android.gms.internal.measurement.C0582n) r1.get(1)).c().doubleValue())) & 4294967295L;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x02d1, code lost:
        r6 = 2147483647L;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x02d8, code lost:
        if (r6 != 0) goto L_0x02e1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x02e1, code lost:
        r1 = r2.split(java.util.regex.Pattern.quote(r4), ((int) r6) + 1);
        r2 = r1.length;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x02f1, code lost:
        if (r4.isEmpty() == false) goto L_0x0309;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x02f3, code lost:
        if (r2 <= 0) goto L_0x0309;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x02f5, code lost:
        r3 = r1[0].isEmpty();
        r4 = -1;
        r8 = r2 - 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x0305, code lost:
        if (r1[r8].isEmpty() != false) goto L_0x030c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x0307, code lost:
        r8 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x0309, code lost:
        r4 = -1;
        r8 = r2;
        r3 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x030f, code lost:
        if (((long) r2) <= r6) goto L_0x0312;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:139:0x0311, code lost:
        r8 = r8 + r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x0312, code lost:
        if (r3 >= r8) goto L_0x0321;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:141:0x0314, code lost:
        r5.add(new com.google.android.gms.internal.measurement.C0597q(r1[r3]));
        r3 = r3 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x0328, code lost:
        r3 = r22;
        r1 = r23;
        O2.a.q("slice", 2, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x0334, code lost:
        if (r23.isEmpty() != false) goto L_0x034e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:145:0x0336, code lost:
        r4 = ((com.google.android.gms.internal.measurement.C0611t) r3.f2684c).c(r3, (com.google.android.gms.internal.measurement.C0582n) r1.get(0)).c().doubleValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:0x034e, code lost:
        r4 = 0.0d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:0x0350, code lost:
        r4 = O2.a.v(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:148:0x0358, code lost:
        if (r4 >= 0.0d) goto L_0x0365;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x035a, code lost:
        r4 = java.lang.Math.max(((double) r2.length()) + r4, 0.0d);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x0365, code lost:
        r4 = java.lang.Math.min(r4, (double) r2.length());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:152:0x0373, code lost:
        if (r23.size() <= 1) goto L_0x038c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:153:0x0375, code lost:
        r6 = ((com.google.android.gms.internal.measurement.C0611t) r3.f2684c).c(r3, (com.google.android.gms.internal.measurement.C0582n) r1.get(1)).c().doubleValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x038c, code lost:
        r6 = (double) r2.length();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:0x0391, code lost:
        r6 = O2.a.v(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:156:0x0399, code lost:
        if (r6 >= 0.0d) goto L_0x03a6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:157:0x039b, code lost:
        r6 = java.lang.Math.max(((double) r2.length()) + r6, 0.0d);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x03a6, code lost:
        r6 = java.lang.Math.min(r6, (double) r2.length());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:159:0x03af, code lost:
        r1 = (int) r4;
        r4 = new com.google.android.gms.internal.measurement.C0597q(r2.substring(r1, java.lang.Math.max(0, ((int) r6) - r1) + r1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:161:0x03c4, code lost:
        r3 = r22;
        r1 = r23;
        O2.a.q("search", 1, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:162:0x03d1, code lost:
        if (r23.isEmpty() != false) goto L_0x03e5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:163:0x03d3, code lost:
        r16 = ((com.google.android.gms.internal.measurement.C0611t) r3.f2684c).c(r3, (com.google.android.gms.internal.measurement.C0582n) r1.get(0)).b();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:164:0x03e5, code lost:
        r1 = java.util.regex.Pattern.compile(r16).matcher(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:165:0x03f1, code lost:
        if (r1.find() == false) goto L_0x0404;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:166:0x03f3, code lost:
        r2 = new com.google.android.gms.internal.measurement.C0547g(java.lang.Double.valueOf((double) r1.start()));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:169:0x0411, code lost:
        r3 = r22;
        r1 = r23;
        O2.a.q(r17, 2, r1);
        r4 = com.google.android.gms.internal.measurement.C0582n.f13587f0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:170:0x0421, code lost:
        if (r23.isEmpty() != false) goto L_0x044b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:171:0x0423, code lost:
        r16 = ((com.google.android.gms.internal.measurement.C0611t) r3.f2684c).c(r3, (com.google.android.gms.internal.measurement.C0582n) r1.get(0)).b();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:172:0x043b, code lost:
        if (r23.size() <= 1) goto L_0x044b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:173:0x043d, code lost:
        r4 = ((com.google.android.gms.internal.measurement.C0611t) r3.f2684c).c(r3, (com.google.android.gms.internal.measurement.C0582n) r1.get(1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:174:0x044b, code lost:
        r1 = r16;
        r5 = r2.indexOf(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:175:0x0451, code lost:
        if (r5 < 0) goto L_0x0654;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:177:0x0455, code lost:
        if ((r4 instanceof com.google.android.gms.internal.measurement.C0552h) == false) goto L_0x047d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:178:0x0457, code lost:
        r8 = 0;
        r4 = ((com.google.android.gms.internal.measurement.C0552h) r4).d(r3, java.util.Arrays.asList(new com.google.android.gms.internal.measurement.C0582n[]{new com.google.android.gms.internal.measurement.C0597q(r1), new com.google.android.gms.internal.measurement.C0547g(java.lang.Double.valueOf((double) r5)), r0}));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:179:0x047d, code lost:
        r8 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:180:0x047e, code lost:
        r6 = r2.substring(r8, r5);
        r4 = r4.b();
        r1 = r2.substring(r1.length() + r5);
        r8 = new java.lang.StringBuilder((java.lang.String.valueOf(r6).length() + java.lang.String.valueOf(r4).length()) + java.lang.String.valueOf(r1).length());
        r8.append(r6);
        r8.append(r4);
        r8.append(r1);
        r3 = new com.google.android.gms.internal.measurement.C0597q(r8.toString());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:181:0x04c2, code lost:
        r3 = r22;
        r1 = r23;
        O2.a.q(r18, 1, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:182:0x04d0, code lost:
        if (r23.size() > 0) goto L_0x04d5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:183:0x04d2, code lost:
        r1 = "";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:184:0x04d5, code lost:
        r1 = ((com.google.android.gms.internal.measurement.C0611t) r3.f2684c).c(r3, (com.google.android.gms.internal.measurement.C0582n) r1.get(0)).b();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:185:0x04e8, code lost:
        r1 = java.util.regex.Pattern.compile(r1).matcher(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:186:0x04f4, code lost:
        if (r1.find() == false) goto L_0x0510;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:187:0x04f6, code lost:
        r2 = new com.google.android.gms.internal.measurement.C0532d(java.util.Arrays.asList(new com.google.android.gms.internal.measurement.C0582n[]{new com.google.android.gms.internal.measurement.C0597q(r1.group())}));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:189:0x0514, code lost:
        r3 = r22;
        r1 = r23;
        O2.a.q(r19, 2, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:190:0x0523, code lost:
        if (r23.size() > 0) goto L_0x0528;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:191:0x0525, code lost:
        r4 = r16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:192:0x0528, code lost:
        r16 = ((com.google.android.gms.internal.measurement.C0611t) r3.f2684c).c(r3, (com.google.android.gms.internal.measurement.C0582n) r1.get(0)).b();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:194:0x0540, code lost:
        if (r23.size() >= 2) goto L_0x0545;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:195:0x0542, code lost:
        r5 = Double.NaN;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:196:0x0545, code lost:
        r5 = ((com.google.android.gms.internal.measurement.C0611t) r3.f2684c).c(r3, (com.google.android.gms.internal.measurement.C0582n) r1.get(1)).c().doubleValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:198:0x0560, code lost:
        if (java.lang.Double.isNaN(r5) == false) goto L_0x0565;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:199:0x0562, code lost:
        r5 = Double.POSITIVE_INFINITY;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:200:0x0565, code lost:
        r5 = O2.a.v(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:201:0x0569, code lost:
        r3 = new com.google.android.gms.internal.measurement.C0547g(java.lang.Double.valueOf((double) r2.lastIndexOf(r4, (int) r5)));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:202:0x057a, code lost:
        r3 = r22;
        r1 = r23;
        O2.a.q("indexOf", 2, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:203:0x0588, code lost:
        if (r23.size() > 0) goto L_0x058d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:204:0x058a, code lost:
        r4 = r16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:205:0x058d, code lost:
        r16 = ((com.google.android.gms.internal.measurement.C0611t) r3.f2684c).c(r3, (com.google.android.gms.internal.measurement.C0582n) r1.get(0)).b();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:207:0x05a6, code lost:
        if (r23.size() >= 2) goto L_0x05aa;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:208:0x05a8, code lost:
        r5 = 0.0d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:209:0x05aa, code lost:
        r5 = ((com.google.android.gms.internal.measurement.C0611t) r3.f2684c).c(r3, (com.google.android.gms.internal.measurement.C0582n) r1.get(1)).c().doubleValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:210:0x05c1, code lost:
        r3 = new com.google.android.gms.internal.measurement.C0547g(java.lang.Double.valueOf((double) r2.indexOf(r4, (int) O2.a.v(r5))));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:211:0x05d6, code lost:
        r3 = r22;
        r1 = r23;
        O2.a.o(r12, 1, r1);
        r1 = ((com.google.android.gms.internal.measurement.C0611t) r3.f2684c).c(r3, (com.google.android.gms.internal.measurement.C0582n) r1.get(0));
        r3 = "length".equals(r1.b());
        r4 = com.google.android.gms.internal.measurement.C0582n.f13591k0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:212:0x05f9, code lost:
        if (r3 == false) goto L_0x05fd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:213:0x05fd, code lost:
        r5 = r1.c().doubleValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:214:0x060b, code lost:
        if (r5 != java.lang.Math.floor(r5)) goto L_0x0617;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:215:0x060d, code lost:
        r1 = (int) r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:216:0x060e, code lost:
        if (r1 < 0) goto L_0x0617;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:218:0x0614, code lost:
        if (r1 >= r2.length()) goto L_0x0617;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:220:0x061b, code lost:
        r3 = r22;
        r1 = r23;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:221:0x0623, code lost:
        if (r23.isEmpty() != false) goto L_0x0654;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:222:0x0625, code lost:
        r4 = new java.lang.StringBuilder(r2);
        r7 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:224:0x062f, code lost:
        if (r7 >= r23.size()) goto L_0x0649;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:225:0x0631, code lost:
        r4.append(((com.google.android.gms.internal.measurement.C0611t) r3.f2684c).c(r3, (com.google.android.gms.internal.measurement.C0582n) r1.get(r7)).b());
        r7 = r7 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:226:0x0649, code lost:
        r2 = new com.google.android.gms.internal.measurement.C0597q(r4.toString());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:228:0x0656, code lost:
        r3 = r22;
        r1 = r23;
        O2.a.q(r11, 1, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:229:0x0662, code lost:
        if (r23.isEmpty() != false) goto L_0x0681;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:230:0x0664, code lost:
        r7 = (int) O2.a.v(((com.google.android.gms.internal.measurement.C0611t) r3.f2684c).c(r3, (com.google.android.gms.internal.measurement.C0582n) r1.get(0)).c().doubleValue());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:231:0x0681, code lost:
        r7 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:232:0x0683, code lost:
        if (r7 < 0) goto L_0x069a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:234:0x0689, code lost:
        if (r7 < r2.length()) goto L_0x068c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:240:?, code lost:
        return com.google.android.gms.internal.measurement.C0582n.f13593m0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:241:?, code lost:
        return new com.google.android.gms.internal.measurement.C0597q(r2.trim());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:242:?, code lost:
        return new com.google.android.gms.internal.measurement.C0597q(r2.toUpperCase(java.util.Locale.ENGLISH));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:243:?, code lost:
        return new com.google.android.gms.internal.measurement.C0597q(r2.toLowerCase(java.util.Locale.ENGLISH));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:244:?, code lost:
        return new com.google.android.gms.internal.measurement.C0597q(r2.toLowerCase());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:245:?, code lost:
        return new com.google.android.gms.internal.measurement.C0597q(r2.toUpperCase());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:246:?, code lost:
        return r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:247:?, code lost:
        return new com.google.android.gms.internal.measurement.C0532d(java.util.Arrays.asList(new com.google.android.gms.internal.measurement.C0582n[]{r0}));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:248:?, code lost:
        return new com.google.android.gms.internal.measurement.C0532d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:249:?, code lost:
        return new com.google.android.gms.internal.measurement.C0532d(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:250:?, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:251:?, code lost:
        return r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:252:?, code lost:
        return new com.google.android.gms.internal.measurement.C0547g(java.lang.Double.valueOf(-1.0d));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:253:?, code lost:
        return com.google.android.gms.internal.measurement.C0582n.g0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:254:?, code lost:
        return com.google.android.gms.internal.measurement.C0582n.f13592l0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:255:?, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:256:?, code lost:
        return new com.google.android.gms.internal.measurement.C0597q(java.lang.String.valueOf(r2.charAt(r7)));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00b8, code lost:
        r11 = r16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00ba, code lost:
        r12 = r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00d2, code lost:
        r11 = r16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00d4, code lost:
        r12 = r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x016a, code lost:
        r1 = 65535;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x016b, code lost:
        r16 = "undefined";
        r17 = "replace";
        r18 = "match";
        r19 = "lastIndexOf";
        r0 = r20;
        r2 = r0.f13609a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x0177, code lost:
        switch(r1) {
            case 0: goto L_0x0656;
            case 1: goto L_0x061b;
            case 2: goto L_0x05d6;
            case 3: goto L_0x057a;
            case 4: goto L_0x0514;
            case 5: goto L_0x04c2;
            case 6: goto L_0x0411;
            case 7: goto L_0x03c4;
            case 8: goto L_0x0328;
            case 9: goto L_0x0266;
            case 10: goto L_0x01e3;
            case 11: goto L_0x01d2;
            case 12: goto L_0x01c1;
            case 13: goto L_0x01ae;
            case 14: goto L_0x01a6;
            case 15: goto L_0x0193;
            case 16: goto L_0x0182;
            default: goto L_0x017a;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x0181, code lost:
        throw new java.lang.IllegalArgumentException("Command not supported");
     */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00be  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00cb  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00d8  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00e1  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00ea  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00f3  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00fb  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0104  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x010d  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0115  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x011e  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0126  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x012f  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x013b  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x0147  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0152  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x015e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.gms.internal.measurement.C0582n j(java.lang.String r21, I4.w r22, java.util.ArrayList r23) {
        /*
            r20 = this;
            r0 = r20
            r1 = r21
            r2 = r22
            r3 = r23
            java.lang.String r9 = "charAt"
            boolean r10 = r9.equals(r1)
            java.lang.String r11 = "trim"
            java.lang.String r12 = "concat"
            java.lang.String r13 = "toLocaleUpperCase"
            java.lang.String r14 = "toString"
            java.lang.String r15 = "toLocaleLowerCase"
            java.lang.String r4 = "toLowerCase"
            java.lang.String r6 = "substring"
            java.lang.String r8 = "split"
            java.lang.String r5 = "slice"
            java.lang.String r7 = "search"
            java.lang.String r2 = "replace"
            java.lang.String r3 = "match"
            java.lang.String r0 = "lastIndexOf"
            r16 = r9
            java.lang.String r9 = "indexOf"
            r17 = r11
            java.lang.String r11 = "hasOwnProperty"
            r18 = r13
            java.lang.String r13 = "toUpperCase"
            if (r10 != 0) goto L_0x00ae
            boolean r10 = r12.equals(r1)
            if (r10 != 0) goto L_0x00ae
            boolean r10 = r11.equals(r1)
            if (r10 != 0) goto L_0x00ae
            boolean r10 = r9.equals(r1)
            if (r10 != 0) goto L_0x00ae
            boolean r10 = r0.equals(r1)
            if (r10 != 0) goto L_0x00ae
            boolean r10 = r3.equals(r1)
            if (r10 != 0) goto L_0x00ae
            boolean r10 = r2.equals(r1)
            if (r10 != 0) goto L_0x00ae
            boolean r10 = r7.equals(r1)
            if (r10 != 0) goto L_0x00ae
            boolean r10 = r5.equals(r1)
            if (r10 != 0) goto L_0x00ae
            boolean r10 = r8.equals(r1)
            if (r10 != 0) goto L_0x00ae
            boolean r10 = r6.equals(r1)
            if (r10 != 0) goto L_0x00ae
            boolean r10 = r4.equals(r1)
            if (r10 != 0) goto L_0x00ae
            boolean r10 = r15.equals(r1)
            if (r10 != 0) goto L_0x00ae
            boolean r10 = r14.equals(r1)
            if (r10 != 0) goto L_0x00ae
            boolean r10 = r13.equals(r1)
            if (r10 != 0) goto L_0x00ae
            r10 = r18
            boolean r18 = r10.equals(r1)
            if (r18 != 0) goto L_0x00a9
            r18 = r11
            r11 = r17
            boolean r17 = r11.equals(r1)
            if (r17 == 0) goto L_0x009d
            goto L_0x00b1
        L_0x009d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = " is not a String function"
            java.lang.String r1 = r1.concat(r2)
            r0.<init>(r1)
            throw r0
        L_0x00a9:
            r18 = r11
            r11 = r17
            goto L_0x00b1
        L_0x00ae:
            r10 = r18
            goto L_0x00a9
        L_0x00b1:
            int r17 = r21.hashCode()
            switch(r17) {
                case -1789698943: goto L_0x015e;
                case -1776922004: goto L_0x0152;
                case -1464939364: goto L_0x0147;
                case -1361633751: goto L_0x013b;
                case -1354795244: goto L_0x012f;
                case -1137582698: goto L_0x0126;
                case -906336856: goto L_0x011e;
                case -726908483: goto L_0x0115;
                case -467511597: goto L_0x010d;
                case -399551817: goto L_0x0104;
                case 3568674: goto L_0x00fb;
                case 103668165: goto L_0x00f3;
                case 109526418: goto L_0x00ea;
                case 109648666: goto L_0x00e1;
                case 530542161: goto L_0x00d8;
                case 1094496948: goto L_0x00cb;
                case 1943291465: goto L_0x00be;
                default: goto L_0x00b8;
            }
        L_0x00b8:
            r11 = r16
        L_0x00ba:
            r12 = r18
            goto L_0x016a
        L_0x00be:
            boolean r1 = r1.equals(r9)
            if (r1 == 0) goto L_0x00b8
            r11 = r16
            r12 = r18
            r1 = 3
            goto L_0x016b
        L_0x00cb:
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x00b8
            r1 = 6
        L_0x00d2:
            r11 = r16
        L_0x00d4:
            r12 = r18
            goto L_0x016b
        L_0x00d8:
            boolean r1 = r1.equals(r6)
            if (r1 == 0) goto L_0x00b8
            r1 = 10
            goto L_0x00d2
        L_0x00e1:
            boolean r1 = r1.equals(r8)
            if (r1 == 0) goto L_0x00b8
            r1 = 9
            goto L_0x00d2
        L_0x00ea:
            boolean r1 = r1.equals(r5)
            if (r1 == 0) goto L_0x00b8
            r1 = 8
            goto L_0x00d2
        L_0x00f3:
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x00b8
            r1 = 5
            goto L_0x00d2
        L_0x00fb:
            boolean r1 = r1.equals(r11)
            if (r1 == 0) goto L_0x00b8
            r1 = 16
            goto L_0x00d2
        L_0x0104:
            boolean r1 = r1.equals(r13)
            if (r1 == 0) goto L_0x00b8
            r1 = 15
            goto L_0x00d2
        L_0x010d:
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x00b8
            r1 = 4
            goto L_0x00d2
        L_0x0115:
            boolean r1 = r1.equals(r10)
            if (r1 == 0) goto L_0x00b8
            r1 = 11
            goto L_0x00d2
        L_0x011e:
            boolean r1 = r1.equals(r7)
            if (r1 == 0) goto L_0x00b8
            r1 = 7
            goto L_0x00d2
        L_0x0126:
            boolean r1 = r1.equals(r4)
            if (r1 == 0) goto L_0x00b8
            r1 = 13
            goto L_0x00d2
        L_0x012f:
            boolean r1 = r1.equals(r12)
            if (r1 == 0) goto L_0x00b8
            r11 = r16
            r12 = r18
            r1 = 1
            goto L_0x016b
        L_0x013b:
            r11 = r16
            boolean r1 = r1.equals(r11)
            if (r1 == 0) goto L_0x00ba
            r12 = r18
            r1 = 0
            goto L_0x016b
        L_0x0147:
            r11 = r16
            boolean r1 = r1.equals(r15)
            if (r1 == 0) goto L_0x00ba
            r1 = 12
            goto L_0x00d4
        L_0x0152:
            r11 = r16
            boolean r1 = r1.equals(r14)
            if (r1 == 0) goto L_0x00ba
            r1 = 14
            goto L_0x00d4
        L_0x015e:
            r11 = r16
            r12 = r18
            boolean r1 = r1.equals(r12)
            if (r1 == 0) goto L_0x016a
            r1 = 2
            goto L_0x016b
        L_0x016a:
            r1 = -1
        L_0x016b:
            java.lang.String r16 = "undefined"
            r17 = r2
            r18 = r3
            r19 = r0
            r0 = r20
            java.lang.String r2 = r0.f13609a
            switch(r1) {
                case 0: goto L_0x0656;
                case 1: goto L_0x061b;
                case 2: goto L_0x05d6;
                case 3: goto L_0x057a;
                case 4: goto L_0x0514;
                case 5: goto L_0x04c2;
                case 6: goto L_0x0411;
                case 7: goto L_0x03c4;
                case 8: goto L_0x0328;
                case 9: goto L_0x0266;
                case 10: goto L_0x01e3;
                case 11: goto L_0x01d2;
                case 12: goto L_0x01c1;
                case 13: goto L_0x01ae;
                case 14: goto L_0x01a6;
                case 15: goto L_0x0193;
                case 16: goto L_0x0182;
                default: goto L_0x017a;
            }
        L_0x017a:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Command not supported"
            r1.<init>(r2)
            throw r1
        L_0x0182:
            r1 = r23
            r3 = 0
            O2.a.o(r13, r3, r1)
            com.google.android.gms.internal.measurement.q r1 = new com.google.android.gms.internal.measurement.q
            java.lang.String r2 = r2.trim()
            r1.<init>(r2)
            goto L_0x069c
        L_0x0193:
            r1 = r23
            r3 = 0
            O2.a.o(r13, r3, r1)
            com.google.android.gms.internal.measurement.q r1 = new com.google.android.gms.internal.measurement.q
            java.util.Locale r3 = java.util.Locale.ENGLISH
            java.lang.String r2 = r2.toUpperCase(r3)
            r1.<init>(r2)
            goto L_0x069c
        L_0x01a6:
            r1 = r23
            r3 = 0
            O2.a.o(r14, r3, r1)
            goto L_0x0654
        L_0x01ae:
            r1 = r23
            r3 = 0
            O2.a.o(r4, r3, r1)
            com.google.android.gms.internal.measurement.q r1 = new com.google.android.gms.internal.measurement.q
            java.util.Locale r3 = java.util.Locale.ENGLISH
            java.lang.String r2 = r2.toLowerCase(r3)
            r1.<init>(r2)
            goto L_0x069c
        L_0x01c1:
            r1 = r23
            r3 = 0
            O2.a.o(r15, r3, r1)
            com.google.android.gms.internal.measurement.q r1 = new com.google.android.gms.internal.measurement.q
            java.lang.String r2 = r2.toLowerCase()
            r1.<init>(r2)
            goto L_0x069c
        L_0x01d2:
            r1 = r23
            r3 = 0
            O2.a.o(r10, r3, r1)
            com.google.android.gms.internal.measurement.q r1 = new com.google.android.gms.internal.measurement.q
            java.lang.String r2 = r2.toUpperCase()
            r1.<init>(r2)
            goto L_0x069c
        L_0x01e3:
            r1 = r23
            r3 = 0
            r4 = 2
            O2.a.q(r6, r4, r1)
            boolean r4 = r23.isEmpty()
            if (r4 != 0) goto L_0x020e
            java.lang.Object r4 = r1.get(r3)
            com.google.android.gms.internal.measurement.n r4 = (com.google.android.gms.internal.measurement.C0582n) r4
            r3 = r22
            java.lang.Object r5 = r3.f2684c
            com.google.android.gms.internal.measurement.t r5 = (com.google.android.gms.internal.measurement.C0611t) r5
            com.google.android.gms.internal.measurement.n r4 = r5.c(r3, r4)
            java.lang.Double r4 = r4.c()
            double r4 = r4.doubleValue()
            double r4 = O2.a.v(r4)
            int r4 = (int) r4
            goto L_0x0211
        L_0x020e:
            r3 = r22
            r4 = 0
        L_0x0211:
            int r5 = r23.size()
            r6 = 1
            if (r5 <= r6) goto L_0x0235
            java.lang.Object r1 = r1.get(r6)
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.C0582n) r1
            java.lang.Object r5 = r3.f2684c
            com.google.android.gms.internal.measurement.t r5 = (com.google.android.gms.internal.measurement.C0611t) r5
            com.google.android.gms.internal.measurement.n r1 = r5.c(r3, r1)
            java.lang.Double r1 = r1.c()
            double r5 = r1.doubleValue()
            double r5 = O2.a.v(r5)
            int r1 = (int) r5
        L_0x0233:
            r3 = 0
            goto L_0x023a
        L_0x0235:
            int r1 = r2.length()
            goto L_0x0233
        L_0x023a:
            int r4 = java.lang.Math.max(r4, r3)
            int r5 = r2.length()
            int r4 = java.lang.Math.min(r4, r5)
            int r1 = java.lang.Math.max(r1, r3)
            int r3 = r2.length()
            int r1 = java.lang.Math.min(r1, r3)
            com.google.android.gms.internal.measurement.q r3 = new com.google.android.gms.internal.measurement.q
            int r5 = java.lang.Math.min(r4, r1)
            int r1 = java.lang.Math.max(r4, r1)
            java.lang.String r1 = r2.substring(r5, r1)
            r3.<init>(r1)
        L_0x0263:
            r1 = r3
            goto L_0x069c
        L_0x0266:
            r3 = r22
            r1 = r23
            r4 = 2
            O2.a.q(r8, r4, r1)
            int r4 = r2.length()
            if (r4 != 0) goto L_0x0285
            com.google.android.gms.internal.measurement.d r1 = new com.google.android.gms.internal.measurement.d
            r2 = 1
            com.google.android.gms.internal.measurement.n[] r2 = new com.google.android.gms.internal.measurement.C0582n[r2]
            r4 = 0
            r2[r4] = r0
            java.util.List r2 = java.util.Arrays.asList(r2)
            r1.<init>(r2)
            goto L_0x069c
        L_0x0285:
            r4 = 0
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            boolean r6 = r23.isEmpty()
            if (r6 == 0) goto L_0x0296
            r5.add(r0)
            goto L_0x0321
        L_0x0296:
            java.lang.Object r6 = r1.get(r4)
            com.google.android.gms.internal.measurement.n r6 = (com.google.android.gms.internal.measurement.C0582n) r6
            java.lang.Object r4 = r3.f2684c
            com.google.android.gms.internal.measurement.t r4 = (com.google.android.gms.internal.measurement.C0611t) r4
            com.google.android.gms.internal.measurement.n r4 = r4.c(r3, r6)
            java.lang.String r4 = r4.b()
            int r6 = r23.size()
            r7 = 1
            if (r6 <= r7) goto L_0x02d1
            java.lang.Object r1 = r1.get(r7)
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.C0582n) r1
            java.lang.Object r6 = r3.f2684c
            com.google.android.gms.internal.measurement.t r6 = (com.google.android.gms.internal.measurement.C0611t) r6
            com.google.android.gms.internal.measurement.n r1 = r6.c(r3, r1)
            java.lang.Double r1 = r1.c()
            double r6 = r1.doubleValue()
            int r1 = O2.a.u(r6)
            long r6 = (long) r1
            r8 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r8
            goto L_0x02d4
        L_0x02d1:
            r6 = 2147483647(0x7fffffff, double:1.060997895E-314)
        L_0x02d4:
            r8 = 0
            int r1 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r1 != 0) goto L_0x02e1
            com.google.android.gms.internal.measurement.d r1 = new com.google.android.gms.internal.measurement.d
            r1.<init>()
            goto L_0x069c
        L_0x02e1:
            java.lang.String r1 = java.util.regex.Pattern.quote(r4)
            int r3 = (int) r6
            r8 = 1
            int r3 = r3 + r8
            java.lang.String[] r1 = r2.split(r1, r3)
            int r2 = r1.length
            boolean r3 = r4.isEmpty()
            if (r3 == 0) goto L_0x0309
            if (r2 <= 0) goto L_0x0309
            r3 = 0
            r3 = r1[r3]
            boolean r3 = r3.isEmpty()
            r4 = -1
            int r8 = r2 + -1
            r9 = r1[r8]
            boolean r9 = r9.isEmpty()
            if (r9 != 0) goto L_0x030c
            r8 = r2
            goto L_0x030c
        L_0x0309:
            r4 = -1
            r8 = r2
            r3 = 0
        L_0x030c:
            long r9 = (long) r2
            int r2 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r2 <= 0) goto L_0x0312
            int r8 = r8 + r4
        L_0x0312:
            if (r3 >= r8) goto L_0x0321
            com.google.android.gms.internal.measurement.q r2 = new com.google.android.gms.internal.measurement.q
            r4 = r1[r3]
            r2.<init>(r4)
            r5.add(r2)
            r2 = 1
            int r3 = r3 + r2
            goto L_0x0312
        L_0x0321:
            com.google.android.gms.internal.measurement.d r1 = new com.google.android.gms.internal.measurement.d
            r1.<init>(r5)
            goto L_0x069c
        L_0x0328:
            r3 = r22
            r1 = r23
            r4 = 2
            O2.a.q(r5, r4, r1)
            boolean r4 = r23.isEmpty()
            if (r4 != 0) goto L_0x034e
            r4 = 0
            java.lang.Object r5 = r1.get(r4)
            com.google.android.gms.internal.measurement.n r5 = (com.google.android.gms.internal.measurement.C0582n) r5
            java.lang.Object r4 = r3.f2684c
            com.google.android.gms.internal.measurement.t r4 = (com.google.android.gms.internal.measurement.C0611t) r4
            com.google.android.gms.internal.measurement.n r4 = r4.c(r3, r5)
            java.lang.Double r4 = r4.c()
            double r4 = r4.doubleValue()
            goto L_0x0350
        L_0x034e:
            r4 = 0
        L_0x0350:
            double r4 = O2.a.v(r4)
            r6 = 0
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 >= 0) goto L_0x0365
            int r8 = r2.length()
            double r8 = (double) r8
            double r8 = r8 + r4
            double r4 = java.lang.Math.max(r8, r6)
            goto L_0x036e
        L_0x0365:
            int r6 = r2.length()
            double r6 = (double) r6
            double r4 = java.lang.Math.min(r4, r6)
        L_0x036e:
            int r6 = r23.size()
            r7 = 1
            if (r6 <= r7) goto L_0x038c
            java.lang.Object r1 = r1.get(r7)
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.C0582n) r1
            java.lang.Object r6 = r3.f2684c
            com.google.android.gms.internal.measurement.t r6 = (com.google.android.gms.internal.measurement.C0611t) r6
            com.google.android.gms.internal.measurement.n r1 = r6.c(r3, r1)
            java.lang.Double r1 = r1.c()
            double r6 = r1.doubleValue()
            goto L_0x0391
        L_0x038c:
            int r1 = r2.length()
            double r6 = (double) r1
        L_0x0391:
            double r6 = O2.a.v(r6)
            r10 = 0
            int r1 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r1 >= 0) goto L_0x03a6
            int r1 = r2.length()
            double r8 = (double) r1
            double r8 = r8 + r6
            double r6 = java.lang.Math.max(r8, r10)
            goto L_0x03af
        L_0x03a6:
            int r1 = r2.length()
            double r8 = (double) r1
            double r6 = java.lang.Math.min(r6, r8)
        L_0x03af:
            int r1 = (int) r4
            int r3 = (int) r6
            int r3 = r3 - r1
            r4 = 0
            int r3 = java.lang.Math.max(r4, r3)
            int r3 = r3 + r1
            com.google.android.gms.internal.measurement.q r4 = new com.google.android.gms.internal.measurement.q
            java.lang.String r1 = r2.substring(r1, r3)
            r4.<init>(r1)
        L_0x03c1:
            r1 = r4
            goto L_0x069c
        L_0x03c4:
            r3 = r22
            r1 = r23
            r4 = 0
            r5 = 1
            O2.a.q(r7, r5, r1)
            boolean r5 = r23.isEmpty()
            if (r5 != 0) goto L_0x03e5
            java.lang.Object r1 = r1.get(r4)
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.C0582n) r1
            java.lang.Object r4 = r3.f2684c
            com.google.android.gms.internal.measurement.t r4 = (com.google.android.gms.internal.measurement.C0611t) r4
            com.google.android.gms.internal.measurement.n r1 = r4.c(r3, r1)
            java.lang.String r16 = r1.b()
        L_0x03e5:
            java.util.regex.Pattern r1 = java.util.regex.Pattern.compile(r16)
            java.util.regex.Matcher r1 = r1.matcher(r2)
            boolean r2 = r1.find()
            if (r2 == 0) goto L_0x0404
            com.google.android.gms.internal.measurement.g r2 = new com.google.android.gms.internal.measurement.g
            int r1 = r1.start()
            double r3 = (double) r1
            java.lang.Double r1 = java.lang.Double.valueOf(r3)
            r2.<init>(r1)
        L_0x0401:
            r1 = r2
            goto L_0x069c
        L_0x0404:
            com.google.android.gms.internal.measurement.g r1 = new com.google.android.gms.internal.measurement.g
            r2 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            java.lang.Double r2 = java.lang.Double.valueOf(r2)
            r1.<init>(r2)
            goto L_0x069c
        L_0x0411:
            r3 = r22
            r1 = r23
            r4 = r17
            r5 = 2
            O2.a.q(r4, r5, r1)
            com.google.android.gms.internal.measurement.r r4 = com.google.android.gms.internal.measurement.C0582n.f13587f0
            boolean r5 = r23.isEmpty()
            if (r5 != 0) goto L_0x044b
            r5 = 0
            java.lang.Object r6 = r1.get(r5)
            com.google.android.gms.internal.measurement.n r6 = (com.google.android.gms.internal.measurement.C0582n) r6
            java.lang.Object r5 = r3.f2684c
            com.google.android.gms.internal.measurement.t r5 = (com.google.android.gms.internal.measurement.C0611t) r5
            com.google.android.gms.internal.measurement.n r5 = r5.c(r3, r6)
            java.lang.String r16 = r5.b()
            int r5 = r23.size()
            r6 = 1
            if (r5 <= r6) goto L_0x044b
            java.lang.Object r1 = r1.get(r6)
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.C0582n) r1
            java.lang.Object r4 = r3.f2684c
            com.google.android.gms.internal.measurement.t r4 = (com.google.android.gms.internal.measurement.C0611t) r4
            com.google.android.gms.internal.measurement.n r4 = r4.c(r3, r1)
        L_0x044b:
            r1 = r16
            int r5 = r2.indexOf(r1)
            if (r5 < 0) goto L_0x0654
            boolean r6 = r4 instanceof com.google.android.gms.internal.measurement.C0552h
            if (r6 == 0) goto L_0x047d
            com.google.android.gms.internal.measurement.h r4 = (com.google.android.gms.internal.measurement.C0552h) r4
            com.google.android.gms.internal.measurement.q r6 = new com.google.android.gms.internal.measurement.q
            r6.<init>(r1)
            double r7 = (double) r5
            com.google.android.gms.internal.measurement.g r9 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r7 = java.lang.Double.valueOf(r7)
            r9.<init>(r7)
            r7 = 3
            com.google.android.gms.internal.measurement.n[] r7 = new com.google.android.gms.internal.measurement.C0582n[r7]
            r8 = 0
            r7[r8] = r6
            r6 = 1
            r7[r6] = r9
            r6 = 2
            r7[r6] = r0
            java.util.List r6 = java.util.Arrays.asList(r7)
            com.google.android.gms.internal.measurement.n r4 = r4.d(r3, r6)
            goto L_0x047e
        L_0x047d:
            r8 = 0
        L_0x047e:
            com.google.android.gms.internal.measurement.q r3 = new com.google.android.gms.internal.measurement.q
            java.lang.String r6 = r2.substring(r8, r5)
            java.lang.String r4 = r4.b()
            int r1 = r1.length()
            int r1 = r1 + r5
            java.lang.String r1 = r2.substring(r1)
            java.lang.String r2 = java.lang.String.valueOf(r6)
            int r2 = r2.length()
            java.lang.String r5 = java.lang.String.valueOf(r4)
            int r5 = r5.length()
            java.lang.String r7 = java.lang.String.valueOf(r1)
            int r7 = r7.length()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            int r2 = r2 + r5
            int r2 = r2 + r7
            r8.<init>(r2)
            r8.append(r6)
            r8.append(r4)
            r8.append(r1)
            java.lang.String r1 = r8.toString()
            r3.<init>(r1)
            goto L_0x0263
        L_0x04c2:
            r3 = r22
            r1 = r23
            r4 = r18
            r5 = 1
            O2.a.q(r4, r5, r1)
            int r4 = r23.size()
            if (r4 > 0) goto L_0x04d5
            java.lang.String r1 = ""
            goto L_0x04e8
        L_0x04d5:
            r4 = 0
            java.lang.Object r1 = r1.get(r4)
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.C0582n) r1
            java.lang.Object r4 = r3.f2684c
            com.google.android.gms.internal.measurement.t r4 = (com.google.android.gms.internal.measurement.C0611t) r4
            com.google.android.gms.internal.measurement.n r1 = r4.c(r3, r1)
            java.lang.String r1 = r1.b()
        L_0x04e8:
            java.util.regex.Pattern r1 = java.util.regex.Pattern.compile(r1)
            java.util.regex.Matcher r1 = r1.matcher(r2)
            boolean r2 = r1.find()
            if (r2 == 0) goto L_0x0510
            com.google.android.gms.internal.measurement.d r2 = new com.google.android.gms.internal.measurement.d
            com.google.android.gms.internal.measurement.q r3 = new com.google.android.gms.internal.measurement.q
            java.lang.String r1 = r1.group()
            r3.<init>(r1)
            r1 = 1
            com.google.android.gms.internal.measurement.n[] r1 = new com.google.android.gms.internal.measurement.C0582n[r1]
            r4 = 0
            r1[r4] = r3
            java.util.List r1 = java.util.Arrays.asList(r1)
            r2.<init>(r1)
            goto L_0x0401
        L_0x0510:
            com.google.android.gms.internal.measurement.l r1 = com.google.android.gms.internal.measurement.C0582n.g0
            goto L_0x069c
        L_0x0514:
            r3 = r22
            r1 = r23
            r5 = r19
            r4 = 0
            r6 = 2
            O2.a.q(r5, r6, r1)
            int r5 = r23.size()
            if (r5 > 0) goto L_0x0528
        L_0x0525:
            r4 = r16
            goto L_0x053b
        L_0x0528:
            java.lang.Object r4 = r1.get(r4)
            com.google.android.gms.internal.measurement.n r4 = (com.google.android.gms.internal.measurement.C0582n) r4
            java.lang.Object r5 = r3.f2684c
            com.google.android.gms.internal.measurement.t r5 = (com.google.android.gms.internal.measurement.C0611t) r5
            com.google.android.gms.internal.measurement.n r4 = r5.c(r3, r4)
            java.lang.String r16 = r4.b()
            goto L_0x0525
        L_0x053b:
            int r5 = r23.size()
            r6 = 2
            if (r5 >= r6) goto L_0x0545
            r5 = 9221120237041090560(0x7ff8000000000000, double:NaN)
            goto L_0x055c
        L_0x0545:
            r5 = 1
            java.lang.Object r1 = r1.get(r5)
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.C0582n) r1
            java.lang.Object r5 = r3.f2684c
            com.google.android.gms.internal.measurement.t r5 = (com.google.android.gms.internal.measurement.C0611t) r5
            com.google.android.gms.internal.measurement.n r1 = r5.c(r3, r1)
            java.lang.Double r1 = r1.c()
            double r5 = r1.doubleValue()
        L_0x055c:
            boolean r1 = java.lang.Double.isNaN(r5)
            if (r1 == 0) goto L_0x0565
            r5 = 9218868437227405312(0x7ff0000000000000, double:Infinity)
            goto L_0x0569
        L_0x0565:
            double r5 = O2.a.v(r5)
        L_0x0569:
            int r1 = (int) r5
            com.google.android.gms.internal.measurement.g r3 = new com.google.android.gms.internal.measurement.g
            int r1 = r2.lastIndexOf(r4, r1)
            double r1 = (double) r1
            java.lang.Double r1 = java.lang.Double.valueOf(r1)
            r3.<init>(r1)
            goto L_0x0263
        L_0x057a:
            r3 = r22
            r1 = r23
            r4 = 2
            r10 = 0
            O2.a.q(r9, r4, r1)
            int r4 = r23.size()
            if (r4 > 0) goto L_0x058d
        L_0x058a:
            r4 = r16
            goto L_0x05a1
        L_0x058d:
            r4 = 0
            java.lang.Object r4 = r1.get(r4)
            com.google.android.gms.internal.measurement.n r4 = (com.google.android.gms.internal.measurement.C0582n) r4
            java.lang.Object r5 = r3.f2684c
            com.google.android.gms.internal.measurement.t r5 = (com.google.android.gms.internal.measurement.C0611t) r5
            com.google.android.gms.internal.measurement.n r4 = r5.c(r3, r4)
            java.lang.String r16 = r4.b()
            goto L_0x058a
        L_0x05a1:
            int r5 = r23.size()
            r6 = 2
            if (r5 >= r6) goto L_0x05aa
            r5 = r10
            goto L_0x05c1
        L_0x05aa:
            r5 = 1
            java.lang.Object r1 = r1.get(r5)
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.C0582n) r1
            java.lang.Object r5 = r3.f2684c
            com.google.android.gms.internal.measurement.t r5 = (com.google.android.gms.internal.measurement.C0611t) r5
            com.google.android.gms.internal.measurement.n r1 = r5.c(r3, r1)
            java.lang.Double r1 = r1.c()
            double r5 = r1.doubleValue()
        L_0x05c1:
            double r5 = O2.a.v(r5)
            int r1 = (int) r5
            com.google.android.gms.internal.measurement.g r3 = new com.google.android.gms.internal.measurement.g
            int r1 = r2.indexOf(r4, r1)
            double r1 = (double) r1
            java.lang.Double r1 = java.lang.Double.valueOf(r1)
            r3.<init>(r1)
            goto L_0x0263
        L_0x05d6:
            r3 = r22
            r1 = r23
            r4 = 1
            O2.a.o(r12, r4, r1)
            r4 = 0
            java.lang.Object r1 = r1.get(r4)
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.C0582n) r1
            java.lang.Object r4 = r3.f2684c
            com.google.android.gms.internal.measurement.t r4 = (com.google.android.gms.internal.measurement.C0611t) r4
            com.google.android.gms.internal.measurement.n r1 = r4.c(r3, r1)
            java.lang.String r3 = r1.b()
            java.lang.String r4 = "length"
            boolean r3 = r4.equals(r3)
            com.google.android.gms.internal.measurement.e r4 = com.google.android.gms.internal.measurement.C0582n.f13591k0
            if (r3 == 0) goto L_0x05fd
        L_0x05fb:
            goto L_0x03c1
        L_0x05fd:
            java.lang.Double r1 = r1.c()
            double r5 = r1.doubleValue()
            double r7 = java.lang.Math.floor(r5)
            int r1 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r1 != 0) goto L_0x0617
            int r1 = (int) r5
            if (r1 < 0) goto L_0x0617
            int r2 = r2.length()
            if (r1 >= r2) goto L_0x0617
            goto L_0x05fb
        L_0x0617:
            com.google.android.gms.internal.measurement.e r1 = com.google.android.gms.internal.measurement.C0582n.f13592l0
            goto L_0x069c
        L_0x061b:
            r3 = r22
            r1 = r23
            boolean r4 = r23.isEmpty()
            if (r4 != 0) goto L_0x0654
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r2)
            r7 = 0
        L_0x062b:
            int r2 = r23.size()
            if (r7 >= r2) goto L_0x0649
            java.lang.Object r2 = r1.get(r7)
            com.google.android.gms.internal.measurement.n r2 = (com.google.android.gms.internal.measurement.C0582n) r2
            java.lang.Object r5 = r3.f2684c
            com.google.android.gms.internal.measurement.t r5 = (com.google.android.gms.internal.measurement.C0611t) r5
            com.google.android.gms.internal.measurement.n r2 = r5.c(r3, r2)
            java.lang.String r2 = r2.b()
            r4.append(r2)
            r5 = 1
            int r7 = r7 + r5
            goto L_0x062b
        L_0x0649:
            java.lang.String r1 = r4.toString()
            com.google.android.gms.internal.measurement.q r2 = new com.google.android.gms.internal.measurement.q
            r2.<init>(r1)
            goto L_0x0401
        L_0x0654:
            r1 = r0
            goto L_0x069c
        L_0x0656:
            r3 = r22
            r1 = r23
            r5 = 1
            O2.a.q(r11, r5, r1)
            boolean r4 = r23.isEmpty()
            if (r4 != 0) goto L_0x0681
            r4 = 0
            java.lang.Object r1 = r1.get(r4)
            com.google.android.gms.internal.measurement.n r1 = (com.google.android.gms.internal.measurement.C0582n) r1
            java.lang.Object r4 = r3.f2684c
            com.google.android.gms.internal.measurement.t r4 = (com.google.android.gms.internal.measurement.C0611t) r4
            com.google.android.gms.internal.measurement.n r1 = r4.c(r3, r1)
            java.lang.Double r1 = r1.c()
            double r3 = r1.doubleValue()
            double r3 = O2.a.v(r3)
            int r7 = (int) r3
            goto L_0x0683
        L_0x0681:
            r4 = 0
            r7 = 0
        L_0x0683:
            if (r7 < 0) goto L_0x069a
            int r1 = r2.length()
            if (r7 < r1) goto L_0x068c
            goto L_0x069a
        L_0x068c:
            com.google.android.gms.internal.measurement.q r1 = new com.google.android.gms.internal.measurement.q
            char r2 = r2.charAt(r7)
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r1.<init>(r2)
            goto L_0x069c
        L_0x069a:
            com.google.android.gms.internal.measurement.q r1 = com.google.android.gms.internal.measurement.C0582n.f13593m0
        L_0x069c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C0597q.j(java.lang.String, I4.w, java.util.ArrayList):com.google.android.gms.internal.measurement.n");
    }

    public final C0582n k() {
        return new C0597q(this.f13609a);
    }

    public final String toString() {
        String str = this.f13609a;
        StringBuilder sb = new StringBuilder(str.length() + 2);
        sb.append("\"");
        sb.append(str);
        sb.append("\"");
        return sb.toString();
    }
}
