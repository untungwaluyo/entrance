package q0;

import A1.c;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public final class d {

    /* renamed from: a  reason: collision with root package name */
    public final int f22256a;

    /* renamed from: b  reason: collision with root package name */
    public final int f22257b;

    /* renamed from: c  reason: collision with root package name */
    public final long f22258c;

    /* renamed from: d  reason: collision with root package name */
    public final byte[] f22259d;

    public d(byte[] bArr, int i6, int i9) {
        this(-1, bArr, i6, i9);
    }

    public static d a(String str) {
        byte[] bytes = str.concat("\u0000").getBytes(h.f22292b0);
        return new d(bytes, 2, bytes.length);
    }

    public static d b(long j, ByteOrder byteOrder) {
        return c(new long[]{j}, byteOrder);
    }

    public static d c(long[] jArr, ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[(h.f22283S[4] * jArr.length)]);
        wrap.order(byteOrder);
        for (long j : jArr) {
            wrap.putInt((int) j);
        }
        return new d(wrap.array(), 4, jArr.length);
    }

    public static d d(f[] fVarArr, ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[(h.f22283S[5] * fVarArr.length)]);
        wrap.order(byteOrder);
        for (f fVar : fVarArr) {
            wrap.putInt((int) fVar.f22264a);
            wrap.putInt((int) fVar.f22265b);
        }
        return new d(wrap.array(), 5, fVarArr.length);
    }

    public static d e(int i6, ByteOrder byteOrder) {
        return f(new int[]{i6}, byteOrder);
    }

    public static d f(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[(h.f22283S[3] * iArr.length)]);
        wrap.order(byteOrder);
        for (int i6 : iArr) {
            wrap.putShort((short) i6);
        }
        return new d(wrap.array(), 3, iArr.length);
    }

    public final double g(ByteOrder byteOrder) {
        Serializable j = j(byteOrder);
        if (j == null) {
            throw new NumberFormatException("NULL can't be converted to a double value");
        } else if (j instanceof String) {
            return Double.parseDouble((String) j);
        } else {
            if (j instanceof long[]) {
                long[] jArr = (long[]) j;
                if (jArr.length == 1) {
                    return (double) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            } else if (j instanceof int[]) {
                int[] iArr = (int[]) j;
                if (iArr.length == 1) {
                    return (double) iArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            } else if (j instanceof double[]) {
                double[] dArr = (double[]) j;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            } else if (j instanceof f[]) {
                f[] fVarArr = (f[]) j;
                if (fVarArr.length == 1) {
                    f fVar = fVarArr[0];
                    return ((double) fVar.f22264a) / ((double) fVar.f22265b);
                }
                throw new NumberFormatException("There are more than one component");
            } else {
                throw new NumberFormatException("Couldn't find a double value");
            }
        }
    }

    public final int h(ByteOrder byteOrder) {
        Serializable j = j(byteOrder);
        if (j == null) {
            throw new NumberFormatException("NULL can't be converted to a integer value");
        } else if (j instanceof String) {
            return Integer.parseInt((String) j);
        } else {
            if (j instanceof long[]) {
                long[] jArr = (long[]) j;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            } else if (j instanceof int[]) {
                int[] iArr = (int[]) j;
                if (iArr.length == 1) {
                    return iArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            } else {
                throw new NumberFormatException("Couldn't find a integer value");
            }
        }
    }

    public final String i(ByteOrder byteOrder) {
        Serializable j = j(byteOrder);
        if (j == null) {
            return null;
        }
        if (j instanceof String) {
            return (String) j;
        }
        StringBuilder sb = new StringBuilder();
        int i6 = 0;
        if (j instanceof long[]) {
            long[] jArr = (long[]) j;
            while (i6 < jArr.length) {
                sb.append(jArr[i6]);
                i6++;
                if (i6 != jArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        } else if (j instanceof int[]) {
            int[] iArr = (int[]) j;
            while (i6 < iArr.length) {
                sb.append(iArr[i6]);
                i6++;
                if (i6 != iArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        } else if (j instanceof double[]) {
            double[] dArr = (double[]) j;
            while (i6 < dArr.length) {
                sb.append(dArr[i6]);
                i6++;
                if (i6 != dArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        } else if (!(j instanceof f[])) {
            return null;
        } else {
            f[] fVarArr = (f[]) j;
            while (i6 < fVarArr.length) {
                sb.append(fVarArr[i6].f22264a);
                sb.append('/');
                sb.append(fVarArr[i6].f22265b);
                i6++;
                if (i6 != fVarArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
    }

    /* JADX WARNING: type inference failed for: r13v17, types: [int[], java.io.Serializable] */
    /* JADX WARNING: type inference failed for: r13v18, types: [long[], java.io.Serializable] */
    /* JADX WARNING: type inference failed for: r13v19, types: [q0.f[], java.io.Serializable] */
    /* JADX WARNING: type inference failed for: r13v20, types: [int[], java.io.Serializable] */
    /* JADX WARNING: type inference failed for: r13v21, types: [int[], java.io.Serializable] */
    /* JADX WARNING: type inference failed for: r13v22, types: [q0.f[], java.io.Serializable] */
    /* JADX WARNING: type inference failed for: r13v23, types: [double[], java.io.Serializable] */
    /* JADX WARNING: type inference failed for: r13v24, types: [double[], java.io.Serializable] */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x0122 A[SYNTHETIC, Splitter:B:133:0x0122] */
    /* JADX WARNING: Removed duplicated region for block: B:138:0x0128 A[SYNTHETIC, Splitter:B:138:0x0128] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.io.Serializable j(java.nio.ByteOrder r13) {
        /*
            r12 = this;
            r0 = 0
            r1 = 1
            byte[] r2 = r12.f22259d
            r3 = 0
            q0.b r4 = new q0.b     // Catch:{ IOException -> 0x011d, all -> 0x011b }
            r4.<init>((byte[]) r2)     // Catch:{ IOException -> 0x011d, all -> 0x011b }
            r4.f22251b = r13     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            int r13 = r12.f22256a     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            int r7 = r12.f22257b
            switch(r13) {
                case 1: goto L_0x00f7;
                case 2: goto L_0x00be;
                case 3: goto L_0x00ae;
                case 4: goto L_0x009c;
                case 5: goto L_0x007f;
                case 6: goto L_0x00f7;
                case 7: goto L_0x00be;
                case 8: goto L_0x006f;
                case 9: goto L_0x005f;
                case 10: goto L_0x0044;
                case 11: goto L_0x0033;
                case 12: goto L_0x001c;
                default: goto L_0x0018;
            }
        L_0x0018:
            r4.close()     // Catch:{ IOException -> 0x001b }
        L_0x001b:
            return r3
        L_0x001c:
            double[] r13 = new double[r7]     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
        L_0x001e:
            if (r0 >= r7) goto L_0x002f
            double r5 = r4.readDouble()     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            r13[r0] = r5     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            int r0 = r0 + r1
            goto L_0x001e
        L_0x0028:
            r13 = move-exception
            r3 = r4
            goto L_0x0120
        L_0x002c:
            goto L_0x0126
        L_0x002f:
            r4.close()     // Catch:{ IOException -> 0x0032 }
        L_0x0032:
            return r13
        L_0x0033:
            double[] r13 = new double[r7]     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
        L_0x0035:
            if (r0 >= r7) goto L_0x0040
            float r2 = r4.readFloat()     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            double r5 = (double) r2     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            r13[r0] = r5     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            int r0 = r0 + r1
            goto L_0x0035
        L_0x0040:
            r4.close()     // Catch:{ IOException -> 0x0043 }
        L_0x0043:
            return r13
        L_0x0044:
            q0.f[] r13 = new q0.f[r7]     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
        L_0x0046:
            if (r0 >= r7) goto L_0x005b
            int r2 = r4.readInt()     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            long r5 = (long) r2     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            int r2 = r4.readInt()     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            long r8 = (long) r2     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            q0.f r2 = new q0.f     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            r2.<init>(r5, r8)     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            r13[r0] = r2     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            int r0 = r0 + r1
            goto L_0x0046
        L_0x005b:
            r4.close()     // Catch:{ IOException -> 0x005e }
        L_0x005e:
            return r13
        L_0x005f:
            int[] r13 = new int[r7]     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
        L_0x0061:
            if (r0 >= r7) goto L_0x006b
            int r2 = r4.readInt()     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            r13[r0] = r2     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            int r0 = r0 + r1
            goto L_0x0061
        L_0x006b:
            r4.close()     // Catch:{ IOException -> 0x006e }
        L_0x006e:
            return r13
        L_0x006f:
            int[] r13 = new int[r7]     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
        L_0x0071:
            if (r0 >= r7) goto L_0x007b
            short r2 = r4.readShort()     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            r13[r0] = r2     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            int r0 = r0 + r1
            goto L_0x0071
        L_0x007b:
            r4.close()     // Catch:{ IOException -> 0x007e }
        L_0x007e:
            return r13
        L_0x007f:
            q0.f[] r13 = new q0.f[r7]     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
        L_0x0081:
            if (r0 >= r7) goto L_0x0098
            int r2 = r4.readInt()     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            long r8 = (long) r2     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            long r8 = r8 & r5
            int r2 = r4.readInt()     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            long r10 = (long) r2     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            long r10 = r10 & r5
            q0.f r2 = new q0.f     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            r2.<init>(r8, r10)     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            r13[r0] = r2     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            int r0 = r0 + r1
            goto L_0x0081
        L_0x0098:
            r4.close()     // Catch:{ IOException -> 0x009b }
        L_0x009b:
            return r13
        L_0x009c:
            long[] r13 = new long[r7]     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
        L_0x009e:
            if (r0 >= r7) goto L_0x00aa
            int r2 = r4.readInt()     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            long r8 = (long) r2     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            long r8 = r8 & r5
            r13[r0] = r8     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            int r0 = r0 + r1
            goto L_0x009e
        L_0x00aa:
            r4.close()     // Catch:{ IOException -> 0x00ad }
        L_0x00ad:
            return r13
        L_0x00ae:
            int[] r13 = new int[r7]     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
        L_0x00b0:
            if (r0 >= r7) goto L_0x00ba
            int r2 = r4.readUnsignedShort()     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            r13[r0] = r2     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            int r0 = r0 + r1
            goto L_0x00b0
        L_0x00ba:
            r4.close()     // Catch:{ IOException -> 0x00bd }
        L_0x00bd:
            return r13
        L_0x00be:
            byte[] r13 = q0.h.f22284T     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            int r13 = r13.length     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            if (r7 < r13) goto L_0x00d3
            r13 = 0
        L_0x00c4:
            byte[] r5 = q0.h.f22284T     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            int r6 = r5.length     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            if (r13 >= r6) goto L_0x00d2
            byte r6 = r2[r13]     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            byte r5 = r5[r13]     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            if (r6 == r5) goto L_0x00d0
            goto L_0x00d3
        L_0x00d0:
            int r13 = r13 + r1
            goto L_0x00c4
        L_0x00d2:
            int r0 = r5.length     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
        L_0x00d3:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            r13.<init>()     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
        L_0x00d8:
            if (r0 >= r7) goto L_0x00ef
            byte r5 = r2[r0]     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            if (r5 != 0) goto L_0x00df
            goto L_0x00ef
        L_0x00df:
            r6 = 32
            if (r5 < r6) goto L_0x00e8
            char r5 = (char) r5     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            r13.append(r5)     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            goto L_0x00ed
        L_0x00e8:
            r5 = 63
            r13.append(r5)     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
        L_0x00ed:
            int r0 = r0 + r1
            goto L_0x00d8
        L_0x00ef:
            java.lang.String r13 = r13.toString()     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            r4.close()     // Catch:{ IOException -> 0x00f6 }
        L_0x00f6:
            return r13
        L_0x00f7:
            int r13 = r2.length     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            if (r13 != r1) goto L_0x0110
            byte r13 = r2[r0]     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            if (r13 < 0) goto L_0x0110
            if (r13 > r1) goto L_0x0110
            java.lang.String r2 = new java.lang.String     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            int r13 = r13 + 48
            char r13 = (char) r13     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            char[] r1 = new char[r1]     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            r1[r0] = r13     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            r2.<init>(r1)     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            r4.close()     // Catch:{ IOException -> 0x010f }
        L_0x010f:
            return r2
        L_0x0110:
            java.lang.String r13 = new java.lang.String     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            java.nio.charset.Charset r0 = q0.h.f22292b0     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            r13.<init>(r2, r0)     // Catch:{ IOException -> 0x002c, all -> 0x0028 }
            r4.close()     // Catch:{ IOException -> 0x011a }
        L_0x011a:
            return r13
        L_0x011b:
            r13 = move-exception
            goto L_0x0120
        L_0x011d:
            r4 = r3
            goto L_0x0126
        L_0x0120:
            if (r3 == 0) goto L_0x0125
            r3.close()     // Catch:{ IOException -> 0x0125 }
        L_0x0125:
            throw r13
        L_0x0126:
            if (r4 == 0) goto L_0x012b
            r4.close()     // Catch:{ IOException -> 0x012b }
        L_0x012b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: q0.d.j(java.nio.ByteOrder):java.io.Serializable");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(h.f22282R[this.f22256a]);
        sb.append(", data length:");
        return c.l(sb, this.f22259d.length, ")");
    }

    public d(long j, byte[] bArr, int i6, int i9) {
        this.f22256a = i6;
        this.f22257b = i9;
        this.f22258c = j;
        this.f22259d = bArr;
    }
}
