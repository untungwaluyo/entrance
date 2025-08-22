package com.facetec.sdk;

import java.nio.charset.Charset;

public abstract class om {

    /* renamed from: a  reason: collision with root package name */
    public static int f12281a;

    /* renamed from: b  reason: collision with root package name */
    public static int f12282b;

    public static om a(og ogVar, String str) {
        Charset charset = or.f12339c;
        if (ogVar != null) {
            Charset d9 = ogVar.d();
            if (d9 == null) {
                StringBuilder sb = new StringBuilder();
                sb.append(ogVar);
                sb.append("; charset=utf-8");
                ogVar = og.a(sb.toString());
            } else {
                charset = d9;
            }
        }
        return b(ogVar, str.getBytes(charset));
    }

    public static int c() {
        int i6 = f12281a;
        int i9 = i6 % 7194844;
        f12281a = i6 + 1;
        if (i9 != 0) {
            return f12282b;
        }
        int activeCount = Thread.activeCount();
        f12282b = activeCount;
        return activeCount;
    }

    public abstract og a();

    public long b() {
        return -1;
    }

    public abstract void d(ra raVar);

    public static om b(og ogVar, byte[] bArr) {
        return b(ogVar, bArr, bArr.length);
    }

    private static om b(final og ogVar, final byte[] bArr, final int i6) {
        if (bArr != null) {
            or.a((long) bArr.length, (long) i6);
            return new om() {

                /* renamed from: c  reason: collision with root package name */
                public static int f12283c;

                /* renamed from: e  reason: collision with root package name */
                public static int f12284e;
                private /* synthetic */ int j = 0;

                public static int e() {
                    int i6 = f12283c;
                    int i9 = i6 % 6725811;
                    f12283c = i6 + 1;
                    if (i9 != 0) {
                        return f12284e;
                    }
                    int freeMemory = (int) Runtime.getRuntime().freeMemory();
                    f12284e = freeMemory;
                    return freeMemory;
                }

                public final og a() {
                    return og.this;
                }

                public final long b() {
                    return (long) i6;
                }

                public final void d(ra raVar) {
                    raVar.a(bArr, this.j, i6);
                }
            };
        }
        throw new NullPointerException("content == null");
    }
}
