package com.facetec.sdk;

import android.support.v4.media.session.h;
import com.facebook.stetho.server.http.HttpHeaders;
import com.facetec.sdk.od;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public final class oi extends om {

    /* renamed from: c  reason: collision with root package name */
    private static final byte[] f12239c = {58, 32};

    /* renamed from: d  reason: collision with root package name */
    public static final og f12240d = og.e("multipart/form-data");

    /* renamed from: e  reason: collision with root package name */
    public static final og f12241e = og.e("multipart/mixed");

    /* renamed from: f  reason: collision with root package name */
    private static final byte[] f12242f = {13, 10};
    private static final byte[] j = {Framer.STDIN_FRAME_PREFIX, Framer.STDIN_FRAME_PREFIX};

    /* renamed from: g  reason: collision with root package name */
    private final qz f12243g;

    /* renamed from: h  reason: collision with root package name */
    private final og f12244h;

    /* renamed from: i  reason: collision with root package name */
    private final og f12245i;

    /* renamed from: l  reason: collision with root package name */
    private final List<c> f12246l;

    /* renamed from: m  reason: collision with root package name */
    private long f12247m = -1;

    public static final class c {

        /* renamed from: c  reason: collision with root package name */
        public static int f12248c;

        /* renamed from: d  reason: collision with root package name */
        public static int f12249d;

        /* renamed from: a  reason: collision with root package name */
        final om f12250a;

        /* renamed from: e  reason: collision with root package name */
        final od f12251e;

        private c(od odVar, om omVar) {
            this.f12251e = odVar;
            this.f12250a = omVar;
        }

        public static int a() {
            int i6 = f12248c;
            int i9 = i6 % 9395795;
            f12248c = i6 + 1;
            if (i9 != 0) {
                return f12249d;
            }
            int i10 = h.i(65774406);
            f12249d = i10;
            return i10;
        }

        private static c b(od odVar, om omVar) {
            if (omVar == null) {
                throw new NullPointerException("body == null");
            } else if (odVar != null && odVar.b(HttpHeaders.CONTENT_TYPE) != null) {
                throw new IllegalArgumentException("Unexpected header: Content-Type");
            } else if (odVar == null || odVar.b(HttpHeaders.CONTENT_LENGTH) == null) {
                return new c(odVar, omVar);
            } else {
                throw new IllegalArgumentException("Unexpected header: Content-Length");
            }
        }

        public static c e(String str, String str2, om omVar) {
            if (str != null) {
                StringBuilder sb = new StringBuilder("form-data; name=");
                oi.c(sb, str);
                if (str2 != null) {
                    sb.append("; filename=");
                    oi.c(sb, str2);
                }
                return b(new od.d().d("Content-Disposition", sb.toString()).c(), omVar);
            }
            throw new NullPointerException("name == null");
        }
    }

    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        public static int f12252a;

        /* renamed from: c  reason: collision with root package name */
        public static int f12253c;

        /* renamed from: b  reason: collision with root package name */
        public final qz f12254b;

        /* renamed from: d  reason: collision with root package name */
        public og f12255d;

        /* renamed from: e  reason: collision with root package name */
        public final List<c> f12256e;

        public e() {
            this(UUID.randomUUID().toString());
        }

        public static int e() {
            int i6 = f12253c;
            int i9 = i6 % 5730761;
            f12253c = i6 + 1;
            if (i9 != 0) {
                return f12252a;
            }
            int id2 = (int) Thread.currentThread().getId();
            f12252a = id2;
            return id2;
        }

        public final e b(c cVar) {
            if (cVar != null) {
                this.f12256e.add(cVar);
                return this;
            }
            throw new NullPointerException("part == null");
        }

        private e(String str) {
            this.f12255d = oi.f12241e;
            this.f12256e = new ArrayList();
            this.f12254b = qz.b(str);
        }
    }

    static {
        og.e("multipart/alternative");
        og.e("multipart/digest");
        og.e("multipart/parallel");
    }

    public oi(qz qzVar, og ogVar, List<c> list) {
        this.f12243g = qzVar;
        this.f12244h = ogVar;
        StringBuilder sb = new StringBuilder();
        sb.append(ogVar);
        sb.append("; boundary=");
        sb.append(qzVar.b());
        this.f12245i = og.e(sb.toString());
        this.f12246l = or.e(list);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v1, resolved type: com.facetec.sdk.ra} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v0, resolved type: com.facetec.sdk.qx} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: com.facetec.sdk.qx} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v3, resolved type: com.facetec.sdk.ra} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: com.facetec.sdk.qx} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private long c(com.facetec.sdk.ra r13, boolean r14) {
        /*
            r12 = this;
            if (r14 == 0) goto L_0x0009
            com.facetec.sdk.qx r13 = new com.facetec.sdk.qx
            r13.<init>()
            r0 = r13
            goto L_0x000a
        L_0x0009:
            r0 = 0
        L_0x000a:
            java.util.List<com.facetec.sdk.oi$c> r1 = r12.f12246l
            int r1 = r1.size()
            r2 = 0
            r3 = 0
            r5 = 0
        L_0x0014:
            if (r5 >= r1) goto L_0x00a4
            java.util.List<com.facetec.sdk.oi$c> r6 = r12.f12246l
            java.lang.Object r6 = r6.get(r5)
            com.facetec.sdk.oi$c r6 = (com.facetec.sdk.oi.c) r6
            com.facetec.sdk.od r7 = r6.f12251e
            com.facetec.sdk.om r6 = r6.f12250a
            byte[] r8 = j
            r13.d((byte[]) r8)
            com.facetec.sdk.qz r8 = r12.f12243g
            r13.d((com.facetec.sdk.qz) r8)
            byte[] r8 = f12242f
            r13.d((byte[]) r8)
            if (r7 == 0) goto L_0x0058
            int r8 = r7.a()
            r9 = 0
        L_0x0038:
            if (r9 >= r8) goto L_0x0058
            java.lang.String r10 = r7.d(r9)
            com.facetec.sdk.ra r10 = r13.c(r10)
            byte[] r11 = f12239c
            com.facetec.sdk.ra r10 = r10.d((byte[]) r11)
            java.lang.String r11 = r7.c(r9)
            com.facetec.sdk.ra r10 = r10.c(r11)
            byte[] r11 = f12242f
            r10.d((byte[]) r11)
            int r9 = r9 + 1
            goto L_0x0038
        L_0x0058:
            com.facetec.sdk.og r7 = r6.a()
            if (r7 == 0) goto L_0x0071
            java.lang.String r8 = "Content-Type: "
            com.facetec.sdk.ra r8 = r13.c(r8)
            java.lang.String r7 = r7.toString()
            com.facetec.sdk.ra r7 = r8.c(r7)
            byte[] r8 = f12242f
            r7.d((byte[]) r8)
        L_0x0071:
            long r7 = r6.b()
            r9 = -1
            int r11 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r11 == 0) goto L_0x008b
            java.lang.String r9 = "Content-Length: "
            com.facetec.sdk.ra r9 = r13.c(r9)
            com.facetec.sdk.ra r9 = r9.m(r7)
            byte[] r10 = f12242f
            r9.d((byte[]) r10)
            goto L_0x0091
        L_0x008b:
            if (r14 == 0) goto L_0x0091
            r0.p()
            return r9
        L_0x0091:
            byte[] r9 = f12242f
            r13.d((byte[]) r9)
            if (r14 == 0) goto L_0x009a
            long r3 = r3 + r7
            goto L_0x009d
        L_0x009a:
            r6.d(r13)
        L_0x009d:
            r13.d((byte[]) r9)
            int r5 = r5 + 1
            goto L_0x0014
        L_0x00a4:
            byte[] r1 = j
            r13.d((byte[]) r1)
            com.facetec.sdk.qz r2 = r12.f12243g
            r13.d((com.facetec.sdk.qz) r2)
            r13.d((byte[]) r1)
            byte[] r1 = f12242f
            r13.d((byte[]) r1)
            if (r14 == 0) goto L_0x00c0
            long r13 = r0.e()
            long r3 = r3 + r13
            r0.p()
        L_0x00c0:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.oi.c(com.facetec.sdk.ra, boolean):long");
    }

    public final og a() {
        return this.f12245i;
    }

    public final long b() {
        long j5 = this.f12247m;
        if (j5 != -1) {
            return j5;
        }
        long c9 = c((ra) null, true);
        this.f12247m = c9;
        return c9;
    }

    public final void d(ra raVar) {
        c(raVar, false);
    }

    public static StringBuilder c(StringBuilder sb, String str) {
        sb.append('\"');
        int length = str.length();
        for (int i6 = 0; i6 < length; i6++) {
            char charAt = str.charAt(i6);
            if (charAt == 10) {
                sb.append("%0A");
            } else if (charAt == 13) {
                sb.append("%0D");
            } else if (charAt != '\"') {
                sb.append(charAt);
            } else {
                sb.append("%22");
            }
        }
        sb.append('\"');
        return sb;
    }
}
