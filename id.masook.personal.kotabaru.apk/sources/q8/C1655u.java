package q8;

import F8.a;
import I7.o;
import V3.b;
import d8.l;
import java.util.ArrayList;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.k;
import r8.C1680b;

/* renamed from: q8.u  reason: case insensitive filesystem */
public final class C1655u {

    /* renamed from: a  reason: collision with root package name */
    public String f22615a;

    /* renamed from: b  reason: collision with root package name */
    public String f22616b = "";

    /* renamed from: c  reason: collision with root package name */
    public String f22617c = "";

    /* renamed from: d  reason: collision with root package name */
    public String f22618d;

    /* renamed from: e  reason: collision with root package name */
    public int f22619e = -1;

    /* renamed from: f  reason: collision with root package name */
    public final ArrayList f22620f = b.H("");

    /* renamed from: g  reason: collision with root package name */
    public ArrayList f22621g;

    /* renamed from: h  reason: collision with root package name */
    public String f22622h;

    public static ArrayList g(String str) {
        ArrayList arrayList = new ArrayList();
        int i6 = 0;
        while (i6 <= str.length()) {
            int K9 = l.K(str, '&', i6, 4);
            if (K9 == -1) {
                K9 = str.length();
            }
            int K10 = l.K(str, '=', i6, 4);
            if (K10 == -1 || K10 > K9) {
                String substring = str.substring(i6, K9);
                k.e(substring, "substring(...)");
                arrayList.add(substring);
                arrayList.add((Object) null);
            } else {
                String substring2 = str.substring(i6, K10);
                k.e(substring2, "substring(...)");
                arrayList.add(substring2);
                String substring3 = str.substring(K10 + 1, K9);
                k.e(substring3, "substring(...)");
                arrayList.add(substring3);
            }
            i6 = K9 + 1;
        }
        return arrayList;
    }

    public final C1656v a() {
        ArrayList arrayList;
        String str;
        String str2 = this.f22615a;
        if (str2 != null) {
            String d9 = a.d(this.f22616b, 0, 0, 7);
            String d10 = a.d(this.f22617c, 0, 0, 7);
            String str3 = this.f22618d;
            if (str3 != null) {
                int b9 = b();
                ArrayList<String> arrayList2 = this.f22620f;
                ArrayList arrayList3 = new ArrayList(o.L(arrayList2));
                for (String d11 : arrayList2) {
                    arrayList3.add(a.d(d11, 0, 0, 7));
                }
                ArrayList<String> arrayList4 = this.f22621g;
                String str4 = null;
                if (arrayList4 != null) {
                    arrayList = new ArrayList(o.L(arrayList4));
                    for (String str5 : arrayList4) {
                        if (str5 != null) {
                            str = a.d(str5, 0, 0, 3);
                        } else {
                            str = null;
                        }
                        arrayList.add(str);
                    }
                } else {
                    arrayList = null;
                }
                String str6 = this.f22622h;
                if (str6 != null) {
                    str4 = a.d(str6, 0, 0, 7);
                }
                return new C1656v(str2, d9, d10, str3, b9, arrayList3, arrayList, str4, toString());
            }
            throw new IllegalStateException("host == null");
        }
        throw new IllegalStateException("scheme == null");
    }

    public final int b() {
        int i6 = this.f22619e;
        if (i6 != -1) {
            return i6;
        }
        String str = this.f22615a;
        k.c(str);
        if (str.equals("http")) {
            return 80;
        }
        if (str.equals("https")) {
            return 443;
        }
        return -1;
    }

    public final void c(String str) {
        k.f(str, "host");
        String b9 = C1680b.b(a.d(str, 0, 0, 7));
        if (b9 != null) {
            this.f22618d = b9;
            return;
        }
        throw new IllegalArgumentException("unexpected host: ".concat(str));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:114:0x020f, code lost:
        if (r6 < 65536) goto L_0x0214;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0079, code lost:
        if (r15 == ':') goto L_0x0080;
     */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x01f6  */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x023c  */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x0263  */
    /* JADX WARNING: Removed duplicated region for block: B:134:0x026f  */
    /* JADX WARNING: Removed duplicated region for block: B:171:0x031f  */
    /* JADX WARNING: Removed duplicated region for block: B:172:0x0323  */
    /* JADX WARNING: Removed duplicated region for block: B:176:0x0330  */
    /* JADX WARNING: Removed duplicated region for block: B:177:0x0345  */
    /* JADX WARNING: Removed duplicated region for block: B:181:0x034f  */
    /* JADX WARNING: Removed duplicated region for block: B:182:0x0359  */
    /* JADX WARNING: Removed duplicated region for block: B:210:0x01ed A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:222:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0088  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00c1  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00f7  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x013e  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0144  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x01cb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d(q8.C1656v r17, java.lang.String r18) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            r3 = 6
            r4 = 1
            java.lang.String r5 = "input"
            kotlin.jvm.internal.k.f(r2, r5)
            byte[] r5 = r8.C1681c.f22883a
            int r5 = r18.length()
            r6 = 0
            int r5 = r8.C1681c.i(r2, r6, r5)
            int r7 = r18.length()
            int r7 = r8.C1681c.j(r2, r5, r7)
            int r8 = r7 - r5
            r9 = 48
            r10 = 91
            r11 = 2
            r12 = 58
            r13 = -1
            if (r8 >= r11) goto L_0x002e
        L_0x002c:
            r8 = -1
            goto L_0x0080
        L_0x002e:
            char r8 = r2.charAt(r5)
            r14 = 97
            int r15 = kotlin.jvm.internal.k.i(r8, r14)
            r11 = 65
            if (r15 < 0) goto L_0x0044
            r15 = 122(0x7a, float:1.71E-43)
            int r15 = kotlin.jvm.internal.k.i(r8, r15)
            if (r15 <= 0) goto L_0x0053
        L_0x0044:
            int r15 = kotlin.jvm.internal.k.i(r8, r11)
            if (r15 < 0) goto L_0x002c
            r15 = 90
            int r8 = kotlin.jvm.internal.k.i(r8, r15)
            if (r8 <= 0) goto L_0x0053
            goto L_0x002c
        L_0x0053:
            int r8 = r5 + 1
        L_0x0055:
            if (r8 >= r7) goto L_0x002c
            char r15 = r2.charAt(r8)
            if (r14 > r15) goto L_0x0062
            r14 = 123(0x7b, float:1.72E-43)
            if (r15 >= r14) goto L_0x0062
            goto L_0x007c
        L_0x0062:
            if (r11 > r15) goto L_0x0067
            if (r15 >= r10) goto L_0x0067
            goto L_0x007c
        L_0x0067:
            if (r9 > r15) goto L_0x006c
            if (r15 >= r12) goto L_0x006c
            goto L_0x007c
        L_0x006c:
            r14 = 43
            if (r15 == r14) goto L_0x007c
            r14 = 45
            if (r15 == r14) goto L_0x007c
            r14 = 46
            if (r15 != r14) goto L_0x0079
            goto L_0x007c
        L_0x0079:
            if (r15 != r12) goto L_0x002c
            goto L_0x0080
        L_0x007c:
            int r8 = r8 + r4
            r14 = 97
            goto L_0x0055
        L_0x0080:
            java.lang.String r11 = "http"
            java.lang.String r14 = "https"
            java.lang.String r15 = "substring(...)"
            if (r8 == r13) goto L_0x00c1
            java.lang.String r9 = "https:"
            boolean r9 = d8.s.z(r5, r2, r9, r4)
            if (r9 == 0) goto L_0x0094
            r0.f22615a = r14
            int r5 = r5 + r3
            goto L_0x00c7
        L_0x0094:
            java.lang.String r3 = "http:"
            boolean r3 = d8.s.z(r5, r2, r3, r4)
            if (r3 == 0) goto L_0x00a1
            r0.f22615a = r11
            int r5 = r5 + 5
            goto L_0x00c7
        L_0x00a1:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Expected URL scheme 'http' or 'https' but was '"
            r3.<init>(r4)
            java.lang.String r2 = r2.substring(r6, r8)
            kotlin.jvm.internal.k.e(r2, r15)
            r3.append(r2)
            r2 = 39
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r1.<init>(r2)
            throw r1
        L_0x00c1:
            if (r1 == 0) goto L_0x037b
            java.lang.String r3 = r1.f22623a
            r0.f22615a = r3
        L_0x00c7:
            r3 = r5
            r8 = 0
        L_0x00c9:
            r9 = 92
            r10 = 47
            if (r3 >= r7) goto L_0x00df
            char r12 = r2.charAt(r3)
            if (r12 == r10) goto L_0x00d8
            if (r12 == r9) goto L_0x00d8
            goto L_0x00df
        L_0x00d8:
            int r8 = r8 + r4
            int r3 = r3 + r4
            r10 = 91
            r12 = 58
            goto L_0x00c9
        L_0x00df:
            java.lang.String r12 = " \"'<>#"
            java.lang.String r3 = ""
            java.util.ArrayList r4 = r0.f22620f
            r9 = 35
            r10 = 2
            if (r8 >= r10) goto L_0x0133
            if (r1 == 0) goto L_0x0133
            java.lang.String r10 = r0.f22615a
            java.lang.String r13 = r1.f22623a
            boolean r10 = kotlin.jvm.internal.k.a(r13, r10)
            if (r10 != 0) goto L_0x00f7
            goto L_0x0133
        L_0x00f7:
            java.lang.String r8 = r17.e()
            r0.f22616b = r8
            java.lang.String r8 = r17.a()
            r0.f22617c = r8
            java.lang.String r8 = r1.f22626d
            r0.f22618d = r8
            int r8 = r1.f22627e
            r0.f22619e = r8
            r4.clear()
            java.util.ArrayList r8 = r17.c()
            r4.addAll(r8)
            if (r5 == r7) goto L_0x011d
            char r8 = r2.charAt(r5)
            if (r8 != r9) goto L_0x0264
        L_0x011d:
            java.lang.String r1 = r17.d()
            if (r1 == 0) goto L_0x012e
            r8 = 83
            java.lang.String r1 = F8.a.a(r1, r6, r6, r12, r8)
            java.util.ArrayList r1 = g(r1)
            goto L_0x012f
        L_0x012e:
            r1 = 0
        L_0x012f:
            r0.f22621g = r1
            goto L_0x0264
        L_0x0133:
            int r5 = r5 + r8
            r1 = 0
            r8 = 0
        L_0x0136:
            java.lang.String r10 = "@/\\?#"
            int r10 = r8.C1681c.e(r5, r7, r2, r10)
            if (r10 == r7) goto L_0x0144
            char r13 = r2.charAt(r10)
            r6 = -1
            goto L_0x0146
        L_0x0144:
            r6 = -1
            r13 = -1
        L_0x0146:
            if (r13 == r6) goto L_0x01c8
            if (r13 == r9) goto L_0x01c8
            r6 = 47
            if (r13 == r6) goto L_0x01c8
            r6 = 92
            if (r13 == r6) goto L_0x01c8
            r6 = 63
            if (r13 == r6) goto L_0x01c8
            r6 = 64
            if (r13 == r6) goto L_0x015c
            r6 = 0
            goto L_0x0136
        L_0x015c:
            java.lang.String r6 = " \"':;<=>@[]^`{}|/\\?#"
            java.lang.String r13 = "%40"
            if (r1 != 0) goto L_0x019d
            r17 = r1
            r9 = 58
            int r1 = r8.C1681c.f(r2, r5, r10, r9)
            r9 = 112(0x70, float:1.57E-43)
            java.lang.String r5 = F8.a.a(r2, r5, r1, r6, r9)
            if (r8 == 0) goto L_0x0186
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = r0.f22616b
            r8.append(r9)
            r8.append(r13)
            r8.append(r5)
            java.lang.String r5 = r8.toString()
        L_0x0186:
            r0.f22616b = r5
            if (r1 == r10) goto L_0x0196
            r5 = 1
            int r1 = r1 + r5
            r9 = 112(0x70, float:1.57E-43)
            java.lang.String r1 = F8.a.a(r2, r1, r10, r6, r9)
            r0.f22617c = r1
            r1 = 1
            goto L_0x019a
        L_0x0196:
            r9 = 112(0x70, float:1.57E-43)
            r1 = r17
        L_0x019a:
            r5 = 1
            r8 = 1
            goto L_0x01c0
        L_0x019d:
            r17 = r1
            r9 = 112(0x70, float:1.57E-43)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r9 = r0.f22617c
            r1.append(r9)
            r1.append(r13)
            r9 = 112(0x70, float:1.57E-43)
            java.lang.String r5 = F8.a.a(r2, r5, r10, r6, r9)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            r0.f22617c = r1
            r1 = r17
            r5 = 1
        L_0x01c0:
            int r6 = r10 + 1
            r5 = r6
            r6 = 0
            r9 = 35
            goto L_0x0136
        L_0x01c8:
            r1 = r5
        L_0x01c9:
            if (r1 >= r10) goto L_0x01ed
            char r6 = r2.charAt(r1)
            r8 = 58
            if (r6 == r8) goto L_0x01eb
            r9 = 91
            if (r6 == r9) goto L_0x01d9
            r6 = 1
            goto L_0x01e9
        L_0x01d9:
            r6 = 1
        L_0x01da:
            int r1 = r1 + r6
            if (r1 >= r10) goto L_0x01e9
            char r13 = r2.charAt(r1)
            r8 = 93
            if (r13 != r8) goto L_0x01e6
            goto L_0x01e9
        L_0x01e6:
            r8 = 58
            goto L_0x01da
        L_0x01e9:
            int r1 = r1 + r6
            goto L_0x01c9
        L_0x01eb:
            r6 = 1
            goto L_0x01ef
        L_0x01ed:
            r6 = 1
            r1 = r10
        L_0x01ef:
            int r8 = r1 + 1
            r6 = 4
            r9 = 34
            if (r8 >= r10) goto L_0x023c
            java.lang.String r6 = F8.a.d(r2, r5, r1, r6)
            java.lang.String r6 = r8.C1680b.b(r6)
            r0.f22618d = r6
            r6 = 120(0x78, float:1.68E-43)
            java.lang.String r6 = F8.a.a(r2, r8, r10, r3, r6)     // Catch:{ NumberFormatException -> 0x0212 }
            int r6 = java.lang.Integer.parseInt(r6)     // Catch:{ NumberFormatException -> 0x0212 }
            r11 = 1
            if (r11 > r6) goto L_0x0213
            r11 = 65536(0x10000, float:9.18355E-41)
            if (r6 >= r11) goto L_0x0213
            goto L_0x0214
        L_0x0212:
        L_0x0213:
            r6 = -1
        L_0x0214:
            r0.f22619e = r6
            r13 = -1
            if (r6 == r13) goto L_0x021a
            goto L_0x025f
        L_0x021a:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Invalid URL port: \""
            r1.<init>(r3)
            java.lang.String r2 = r2.substring(r8, r10)
            kotlin.jvm.internal.k.e(r2, r15)
            r1.append(r2)
            r1.append(r9)
            java.lang.String r1 = r1.toString()
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        L_0x023c:
            r13 = -1
            java.lang.String r6 = F8.a.d(r2, r5, r1, r6)
            java.lang.String r6 = r8.C1680b.b(r6)
            r0.f22618d = r6
            java.lang.String r6 = r0.f22615a
            kotlin.jvm.internal.k.c(r6)
            boolean r8 = r6.equals(r11)
            if (r8 == 0) goto L_0x0255
            r13 = 80
            goto L_0x025d
        L_0x0255:
            boolean r6 = r6.equals(r14)
            if (r6 == 0) goto L_0x025d
            r13 = 443(0x1bb, float:6.21E-43)
        L_0x025d:
            r0.f22619e = r13
        L_0x025f:
            java.lang.String r6 = r0.f22618d
            if (r6 == 0) goto L_0x0359
            r5 = r10
        L_0x0264:
            java.lang.String r1 = "?#"
            int r1 = r8.C1681c.e(r5, r7, r2, r1)
            if (r5 != r1) goto L_0x026f
        L_0x026c:
            r9 = 1
            goto L_0x0326
        L_0x026f:
            char r6 = r2.charAt(r5)
            r8 = 47
            if (r6 == r8) goto L_0x0285
            r8 = 92
            if (r6 == r8) goto L_0x0285
            int r6 = r4.size()
            r8 = 1
            int r6 = r6 - r8
            r4.set(r6, r3)
            goto L_0x028d
        L_0x0285:
            r8 = 1
            r4.clear()
            r4.add(r3)
            int r5 = r5 + r8
        L_0x028d:
            if (r5 >= r1) goto L_0x026c
            java.lang.String r6 = "/\\"
            int r6 = r8.C1681c.e(r5, r1, r2, r6)
            if (r6 >= r1) goto L_0x0299
            r8 = 1
            goto L_0x029a
        L_0x0299:
            r8 = 0
        L_0x029a:
            java.lang.String r9 = " \"<>^`{}|/\\?#"
            r10 = 112(0x70, float:1.57E-43)
            java.lang.String r5 = F8.a.a(r2, r5, r6, r9, r10)
            java.lang.String r9 = "."
            boolean r9 = r5.equals(r9)
            if (r9 != 0) goto L_0x02f7
            java.lang.String r9 = "%2e"
            boolean r9 = r5.equalsIgnoreCase(r9)
            if (r9 == 0) goto L_0x02b3
            goto L_0x02f7
        L_0x02b3:
            java.lang.String r9 = ".."
            boolean r9 = r5.equals(r9)
            if (r9 != 0) goto L_0x02f9
            java.lang.String r9 = "%2e."
            boolean r9 = r5.equalsIgnoreCase(r9)
            if (r9 != 0) goto L_0x02f9
            java.lang.String r9 = ".%2e"
            boolean r9 = r5.equalsIgnoreCase(r9)
            if (r9 != 0) goto L_0x02f9
            java.lang.String r9 = "%2e%2e"
            boolean r9 = r5.equalsIgnoreCase(r9)
            if (r9 == 0) goto L_0x02d4
            goto L_0x02f9
        L_0x02d4:
            int r9 = r4.size()
            r11 = 1
            int r9 = r9 - r11
            java.lang.Object r9 = r4.get(r9)
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
            int r9 = r9.length()
            if (r9 != 0) goto L_0x02ef
            int r9 = r4.size()
            int r9 = r9 - r11
            r4.set(r9, r5)
            goto L_0x02f2
        L_0x02ef:
            r4.add(r5)
        L_0x02f2:
            if (r8 == 0) goto L_0x02f7
            r4.add(r3)
        L_0x02f7:
            r9 = 1
            goto L_0x031d
        L_0x02f9:
            int r5 = r4.size()
            r9 = 1
            int r5 = r5 - r9
            java.lang.Object r5 = r4.remove(r5)
            java.lang.String r5 = (java.lang.String) r5
            int r5 = r5.length()
            if (r5 != 0) goto L_0x031a
            boolean r5 = r4.isEmpty()
            if (r5 != 0) goto L_0x031a
            int r5 = r4.size()
            int r5 = r5 - r9
            r4.set(r5, r3)
            goto L_0x031d
        L_0x031a:
            r4.add(r3)
        L_0x031d:
            if (r8 == 0) goto L_0x0323
            int r5 = r6 + 1
            goto L_0x028d
        L_0x0323:
            r5 = r6
            goto L_0x028d
        L_0x0326:
            if (r1 >= r7) goto L_0x0345
            char r4 = r2.charAt(r1)
            r5 = 63
            if (r4 != r5) goto L_0x0345
            r4 = 35
            int r5 = r8.C1681c.f(r2, r1, r7, r4)
            int r1 = r1 + r9
            r6 = 80
            java.lang.String r1 = F8.a.a(r2, r1, r5, r12, r6)
            java.util.ArrayList r1 = g(r1)
            r0.f22621g = r1
            r1 = r5
            goto L_0x0347
        L_0x0345:
            r4 = 35
        L_0x0347:
            if (r1 >= r7) goto L_0x0358
            char r5 = r2.charAt(r1)
            if (r5 != r4) goto L_0x0358
            int r1 = r1 + r9
            r4 = 48
            java.lang.String r1 = F8.a.a(r2, r1, r7, r3, r4)
            r0.f22622h = r1
        L_0x0358:
            return
        L_0x0359:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Invalid URL host: \""
            r3.<init>(r4)
            java.lang.String r1 = r2.substring(r5, r1)
            kotlin.jvm.internal.k.e(r1, r15)
            r3.append(r1)
            r3.append(r9)
            java.lang.String r1 = r3.toString()
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        L_0x037b:
            int r1 = r18.length()
            if (r1 <= r3) goto L_0x038c
            java.lang.String r1 = d8.l.d0(r3, r2)
            java.lang.String r2 = "..."
            java.lang.String r1 = r1.concat(r2)
            goto L_0x038d
        L_0x038c:
            r1 = r2
        L_0x038d:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Expected URL scheme 'http' or 'https' but no scheme was found for "
            java.lang.String r1 = A1.c.j(r3, r1)
            r2.<init>(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: q8.C1655u.d(q8.v, java.lang.String):void");
    }

    public final void e(int i6) {
        if (1 > i6 || i6 >= 65536) {
            throw new IllegalArgumentException(j.e(i6, "unexpected port: ").toString());
        }
        this.f22619e = i6;
    }

    public final void f(String str) {
        k.f(str, "scheme");
        if (str.equalsIgnoreCase("http")) {
            this.f22615a = "http";
        } else if (str.equalsIgnoreCase("https")) {
            this.f22615a = "https";
        } else {
            throw new IllegalArgumentException("unexpected scheme: ".concat(str));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0089, code lost:
        if (r1 != r3) goto L_0x008b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String toString() {
        /*
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r6.f22615a
            if (r1 == 0) goto L_0x0012
            r0.append(r1)
            java.lang.String r1 = "://"
            r0.append(r1)
            goto L_0x0017
        L_0x0012:
            java.lang.String r1 = "//"
            r0.append(r1)
        L_0x0017:
            java.lang.String r1 = r6.f22616b
            int r1 = r1.length()
            r2 = 58
            if (r1 <= 0) goto L_0x0022
            goto L_0x002a
        L_0x0022:
            java.lang.String r1 = r6.f22617c
            int r1 = r1.length()
            if (r1 <= 0) goto L_0x0044
        L_0x002a:
            java.lang.String r1 = r6.f22616b
            r0.append(r1)
            java.lang.String r1 = r6.f22617c
            int r1 = r1.length()
            if (r1 <= 0) goto L_0x003f
            r0.append(r2)
            java.lang.String r1 = r6.f22617c
            r0.append(r1)
        L_0x003f:
            r1 = 64
            r0.append(r1)
        L_0x0044:
            java.lang.String r1 = r6.f22618d
            if (r1 == 0) goto L_0x0063
            boolean r1 = d8.l.E(r1, r2)
            if (r1 == 0) goto L_0x005e
            r1 = 91
            r0.append(r1)
            java.lang.String r1 = r6.f22618d
            r0.append(r1)
            r1 = 93
            r0.append(r1)
            goto L_0x0063
        L_0x005e:
            java.lang.String r1 = r6.f22618d
            r0.append(r1)
        L_0x0063:
            int r1 = r6.f22619e
            r3 = -1
            if (r1 != r3) goto L_0x006c
            java.lang.String r1 = r6.f22615a
            if (r1 == 0) goto L_0x0091
        L_0x006c:
            int r1 = r6.b()
            java.lang.String r4 = r6.f22615a
            if (r4 == 0) goto L_0x008b
            java.lang.String r5 = "http"
            boolean r5 = r4.equals(r5)
            if (r5 == 0) goto L_0x007f
            r3 = 80
            goto L_0x0089
        L_0x007f:
            java.lang.String r5 = "https"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L_0x0089
            r3 = 443(0x1bb, float:6.21E-43)
        L_0x0089:
            if (r1 == r3) goto L_0x0091
        L_0x008b:
            r0.append(r2)
            r0.append(r1)
        L_0x0091:
            java.util.ArrayList r1 = r6.f22620f
            int r2 = r1.size()
            r3 = 0
        L_0x0098:
            if (r3 >= r2) goto L_0x00ab
            r4 = 47
            r0.append(r4)
            java.lang.Object r4 = r1.get(r3)
            java.lang.String r4 = (java.lang.String) r4
            r0.append(r4)
            int r3 = r3 + 1
            goto L_0x0098
        L_0x00ab:
            java.util.ArrayList r1 = r6.f22621g
            if (r1 == 0) goto L_0x00bc
            r1 = 63
            r0.append(r1)
            java.util.ArrayList r1 = r6.f22621g
            kotlin.jvm.internal.k.c(r1)
            q8.C1651q.b(r1, r0)
        L_0x00bc:
            java.lang.String r1 = r6.f22622h
            if (r1 == 0) goto L_0x00ca
            r1 = 35
            r0.append(r1)
            java.lang.String r1 = r6.f22622h
            r0.append(r1)
        L_0x00ca:
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: q8.C1655u.toString():java.lang.String");
    }
}
