package com.google.protobuf;

import java.nio.ByteBuffer;

/* renamed from: com.google.protobuf.i  reason: case insensitive filesystem */
public abstract class C0676i {

    /* renamed from: a  reason: collision with root package name */
    public static final C0660c1 f14501a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final C0663d1 f14502b = new Object();

    public static int A(byte[] bArr, int i6, C0688m0 m0Var, C0673h hVar) {
        C0709x0 x0Var = (C0709x0) m0Var;
        int O9 = O(bArr, i6, hVar);
        int i9 = hVar.f14497a + O9;
        while (O9 < i9) {
            O9 = Q(bArr, O9, hVar);
            x0Var.c(C0700t.d(hVar.f14498b));
        }
        if (O9 == i9) {
            return O9;
        }
        throw C0694p0.g();
    }

    public static int B(byte[] bArr, int i6, C0688m0 m0Var, C0673h hVar) {
        C0665e0 e0Var = (C0665e0) m0Var;
        int O9 = O(bArr, i6, hVar);
        int i9 = hVar.f14497a + O9;
        while (O9 < i9) {
            O9 = O(bArr, O9, hVar);
            e0Var.c(hVar.f14497a);
        }
        if (O9 == i9) {
            return O9;
        }
        throw C0694p0.g();
    }

    public static int C(byte[] bArr, int i6, C0688m0 m0Var, C0673h hVar) {
        C0709x0 x0Var = (C0709x0) m0Var;
        int O9 = O(bArr, i6, hVar);
        int i9 = hVar.f14497a + O9;
        while (O9 < i9) {
            O9 = Q(bArr, O9, hVar);
            x0Var.c(hVar.f14498b);
        }
        if (O9 == i9) {
            return O9;
        }
        throw C0694p0.g();
    }

    public static int D(int i6, byte[] bArr, int i9, int i10, C0688m0 m0Var, C0673h hVar) {
        C0665e0 e0Var = (C0665e0) m0Var;
        int O9 = O(bArr, i9, hVar);
        e0Var.c(C0700t.c(hVar.f14497a));
        while (O9 < i10) {
            int O10 = O(bArr, O9, hVar);
            if (i6 != hVar.f14497a) {
                break;
            }
            O9 = O(bArr, O10, hVar);
            e0Var.c(C0700t.c(hVar.f14497a));
        }
        return O9;
    }

    public static int E(int i6, byte[] bArr, int i9, int i10, C0688m0 m0Var, C0673h hVar) {
        C0709x0 x0Var = (C0709x0) m0Var;
        int Q = Q(bArr, i9, hVar);
        x0Var.c(C0700t.d(hVar.f14498b));
        while (Q < i10) {
            int O9 = O(bArr, Q, hVar);
            if (i6 != hVar.f14497a) {
                break;
            }
            Q = Q(bArr, O9, hVar);
            x0Var.c(C0700t.d(hVar.f14498b));
        }
        return Q;
    }

    public static int F(byte[] bArr, int i6, C0673h hVar) {
        int O9 = O(bArr, i6, hVar);
        int i9 = hVar.f14497a;
        if (i9 < 0) {
            throw C0694p0.e();
        } else if (i9 == 0) {
            hVar.f14499c = "";
            return O9;
        } else {
            hVar.f14499c = new String(bArr, O9, i9, C0690n0.f14517a);
            return O9 + i9;
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0044 A[EDGE_INSN: B:21:0x0044->B:17:0x0044 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x001d  */
    public static int G(int r4, byte[] r5, int r6, int r7, com.google.protobuf.C0688m0 r8, com.google.protobuf.C0673h r9) {
        /*
            int r6 = O(r5, r6, r9)
            int r0 = r9.f14497a
            if (r0 < 0) goto L_0x0045
            java.lang.String r1 = ""
            if (r0 != 0) goto L_0x0010
            r8.add(r1)
            goto L_0x001b
        L_0x0010:
            java.lang.String r2 = new java.lang.String
            java.nio.charset.Charset r3 = com.google.protobuf.C0690n0.f14517a
            r2.<init>(r5, r6, r0, r3)
            r8.add(r2)
        L_0x001a:
            int r6 = r6 + r0
        L_0x001b:
            if (r6 >= r7) goto L_0x0044
            int r0 = O(r5, r6, r9)
            int r2 = r9.f14497a
            if (r4 == r2) goto L_0x0026
            goto L_0x0044
        L_0x0026:
            int r6 = O(r5, r0, r9)
            int r0 = r9.f14497a
            if (r0 < 0) goto L_0x003f
            if (r0 != 0) goto L_0x0034
            r8.add(r1)
            goto L_0x001b
        L_0x0034:
            java.lang.String r2 = new java.lang.String
            java.nio.charset.Charset r3 = com.google.protobuf.C0690n0.f14517a
            r2.<init>(r5, r6, r0, r3)
            r8.add(r2)
            goto L_0x001a
        L_0x003f:
            com.google.protobuf.p0 r4 = com.google.protobuf.C0694p0.e()
            throw r4
        L_0x0044:
            return r6
        L_0x0045:
            com.google.protobuf.p0 r4 = com.google.protobuf.C0694p0.e()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C0676i.G(int, byte[], int, int, com.google.protobuf.m0, com.google.protobuf.h):int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x003e, code lost:
        r2 = r7 + r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0046, code lost:
        if (com.google.protobuf.B1.f14347a.X(r6, r7, r2) != 0) goto L_0x0053;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0048, code lost:
        r9.add(new java.lang.String(r6, r7, r0, com.google.protobuf.C0690n0.f14517a));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0057, code lost:
        throw com.google.protobuf.C0694p0.b();
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x005d A[EDGE_INSN: B:28:0x005d->B:23:0x005d ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int H(int r5, byte[] r6, int r7, int r8, com.google.protobuf.C0688m0 r9, com.google.protobuf.C0673h r10) {
        /*
            int r7 = O(r6, r7, r10)
            int r0 = r10.f14497a
            if (r0 < 0) goto L_0x0063
            java.lang.String r1 = ""
            if (r0 != 0) goto L_0x0010
            r9.add(r1)
            goto L_0x0025
        L_0x0010:
            int r2 = r7 + r0
            com.google.protobuf.i r3 = com.google.protobuf.B1.f14347a
            int r3 = r3.X(r6, r7, r2)
            if (r3 != 0) goto L_0x005e
            java.lang.String r3 = new java.lang.String
            java.nio.charset.Charset r4 = com.google.protobuf.C0690n0.f14517a
            r3.<init>(r6, r7, r0, r4)
            r9.add(r3)
        L_0x0024:
            r7 = r2
        L_0x0025:
            if (r7 >= r8) goto L_0x005d
            int r0 = O(r6, r7, r10)
            int r2 = r10.f14497a
            if (r5 == r2) goto L_0x0030
            goto L_0x005d
        L_0x0030:
            int r7 = O(r6, r0, r10)
            int r0 = r10.f14497a
            if (r0 < 0) goto L_0x0058
            if (r0 != 0) goto L_0x003e
            r9.add(r1)
            goto L_0x0025
        L_0x003e:
            int r2 = r7 + r0
            com.google.protobuf.i r3 = com.google.protobuf.B1.f14347a
            int r3 = r3.X(r6, r7, r2)
            if (r3 != 0) goto L_0x0053
            java.lang.String r3 = new java.lang.String
            java.nio.charset.Charset r4 = com.google.protobuf.C0690n0.f14517a
            r3.<init>(r6, r7, r0, r4)
            r9.add(r3)
            goto L_0x0024
        L_0x0053:
            com.google.protobuf.p0 r5 = com.google.protobuf.C0694p0.b()
            throw r5
        L_0x0058:
            com.google.protobuf.p0 r5 = com.google.protobuf.C0694p0.e()
            throw r5
        L_0x005d:
            return r7
        L_0x005e:
            com.google.protobuf.p0 r5 = com.google.protobuf.C0694p0.b()
            throw r5
        L_0x0063:
            com.google.protobuf.p0 r5 = com.google.protobuf.C0694p0.e()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C0676i.H(int, byte[], int, int, com.google.protobuf.m0, com.google.protobuf.h):int");
    }

    public static int I(byte[] bArr, int i6, C0673h hVar) {
        int O9 = O(bArr, i6, hVar);
        int i9 = hVar.f14497a;
        if (i9 < 0) {
            throw C0694p0.e();
        } else if (i9 == 0) {
            hVar.f14499c = "";
            return O9;
        } else {
            hVar.f14499c = B1.f14347a.K(bArr, O9, i9);
            return O9 + i9;
        }
    }

    public static int J(int i6, byte[] bArr, int i9, int i10, p1 p1Var, C0673h hVar) {
        if ((i6 >>> 3) != 0) {
            int i11 = i6 & 7;
            if (i11 == 0) {
                int Q = Q(bArr, i9, hVar);
                p1Var.f(i6, Long.valueOf(hVar.f14498b));
                return Q;
            } else if (i11 == 1) {
                p1Var.f(i6, Long.valueOf(m(bArr, i9)));
                return i9 + 8;
            } else if (i11 == 2) {
                int O9 = O(bArr, i9, hVar);
                int i12 = hVar.f14497a;
                if (i12 < 0) {
                    throw C0694p0.e();
                } else if (i12 <= bArr.length - O9) {
                    if (i12 == 0) {
                        p1Var.f(i6, C0691o.f14519b);
                    } else {
                        p1Var.f(i6, C0691o.c(bArr, O9, i12));
                    }
                    return O9 + i12;
                } else {
                    throw C0694p0.g();
                }
            } else if (i11 == 3) {
                p1 p1Var2 = new p1();
                int i13 = (i6 & -8) | 4;
                int i14 = 0;
                while (true) {
                    if (i9 >= i10) {
                        break;
                    }
                    int O10 = O(bArr, i9, hVar);
                    int i15 = hVar.f14497a;
                    if (i15 == i13) {
                        i14 = i15;
                        i9 = O10;
                        break;
                    }
                    i14 = i15;
                    i9 = J(i15, bArr, O10, i10, p1Var2, hVar);
                }
                if (i9 > i10 || i14 != i13) {
                    throw C0694p0.f();
                }
                p1Var.f(i6, p1Var2);
                return i9;
            } else if (i11 == 5) {
                p1Var.f(i6, Integer.valueOf(k(bArr, i9)));
                return i9 + 4;
            } else {
                throw C0694p0.a();
            }
        } else {
            throw C0694p0.a();
        }
    }

    public static String L(ByteBuffer byteBuffer, int i6, int i9) {
        if ((i6 | i9 | ((byteBuffer.limit() - i6) - i9)) >= 0) {
            int i10 = i6 + i9;
            char[] cArr = new char[i9];
            int i11 = 0;
            while (r13 < i10) {
                byte b9 = byteBuffer.get(r13);
                if (!b(b9)) {
                    break;
                }
                i6 = r13 + 1;
                cArr[i11] = (char) b9;
                i11++;
            }
            int i12 = i11;
            while (r13 < i10) {
                int i13 = r13 + 1;
                byte b10 = byteBuffer.get(r13);
                if (b(b10)) {
                    int i14 = i12 + 1;
                    cArr[i12] = (char) b10;
                    while (i13 < i10) {
                        byte b11 = byteBuffer.get(i13);
                        if (!b(b11)) {
                            break;
                        }
                        i13++;
                        cArr[i14] = (char) b11;
                        i14++;
                    }
                    i12 = i14;
                    r13 = i13;
                } else if (b10 < -32) {
                    if (i13 < i10) {
                        r13 += 2;
                        c(b10, byteBuffer.get(i13), cArr, i12);
                        i12++;
                    } else {
                        throw C0694p0.b();
                    }
                } else if (b10 < -16) {
                    if (i13 < i10 - 1) {
                        int i15 = r13 + 2;
                        r13 += 3;
                        d(b10, byteBuffer.get(i13), byteBuffer.get(i15), cArr, i12);
                        i12++;
                    } else {
                        throw C0694p0.b();
                    }
                } else if (i13 < i10 - 2) {
                    byte b12 = byteBuffer.get(i13);
                    int i16 = r13 + 3;
                    byte b13 = byteBuffer.get(r13 + 2);
                    r13 += 4;
                    a(b10, b12, b13, byteBuffer.get(i16), cArr, i12);
                    i12 += 2;
                } else {
                    throw C0694p0.b();
                }
            }
            return new String(cArr, 0, i12);
        }
        throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", new Object[]{Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i6), Integer.valueOf(i9)}));
    }

    public static int N(int i6, byte[] bArr, int i9, C0673h hVar) {
        int i10 = i6 & 127;
        int i11 = i9 + 1;
        byte b9 = bArr[i9];
        if (b9 >= 0) {
            hVar.f14497a = i10 | (b9 << 7);
            return i11;
        }
        int i12 = i10 | ((b9 & Byte.MAX_VALUE) << 7);
        int i13 = i9 + 2;
        byte b10 = bArr[i11];
        if (b10 >= 0) {
            hVar.f14497a = i12 | (b10 << 14);
            return i13;
        }
        int i14 = i12 | ((b10 & Byte.MAX_VALUE) << 14);
        int i15 = i9 + 3;
        byte b11 = bArr[i13];
        if (b11 >= 0) {
            hVar.f14497a = i14 | (b11 << 21);
            return i15;
        }
        int i16 = i14 | ((b11 & Byte.MAX_VALUE) << 21);
        int i17 = i9 + 4;
        byte b12 = bArr[i15];
        if (b12 >= 0) {
            hVar.f14497a = i16 | (b12 << 28);
            return i17;
        }
        int i18 = i16 | ((b12 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i19 = i17 + 1;
            if (bArr[i17] < 0) {
                i17 = i19;
            } else {
                hVar.f14497a = i18;
                return i19;
            }
        }
    }

    public static int O(byte[] bArr, int i6, C0673h hVar) {
        int i9 = i6 + 1;
        byte b9 = bArr[i6];
        if (b9 < 0) {
            return N(b9, bArr, i9, hVar);
        }
        hVar.f14497a = b9;
        return i9;
    }

    public static int P(int i6, byte[] bArr, int i9, int i10, C0688m0 m0Var, C0673h hVar) {
        C0665e0 e0Var = (C0665e0) m0Var;
        int O9 = O(bArr, i9, hVar);
        e0Var.c(hVar.f14497a);
        while (O9 < i10) {
            int O10 = O(bArr, O9, hVar);
            if (i6 != hVar.f14497a) {
                break;
            }
            O9 = O(bArr, O10, hVar);
            e0Var.c(hVar.f14497a);
        }
        return O9;
    }

    public static int Q(byte[] bArr, int i6, C0673h hVar) {
        int i9 = i6 + 1;
        long j = (long) bArr[i6];
        if (j >= 0) {
            hVar.f14498b = j;
            return i9;
        }
        int i10 = i6 + 2;
        byte b9 = bArr[i9];
        long j5 = (j & 127) | (((long) (b9 & Byte.MAX_VALUE)) << 7);
        int i11 = 7;
        while (b9 < 0) {
            int i12 = i10 + 1;
            byte b10 = bArr[i10];
            i11 += 7;
            j5 |= ((long) (b10 & Byte.MAX_VALUE)) << i11;
            int i13 = i12;
            b9 = b10;
            i10 = i13;
        }
        hVar.f14498b = j5;
        return i10;
    }

    public static int R(int i6, byte[] bArr, int i9, int i10, C0688m0 m0Var, C0673h hVar) {
        C0709x0 x0Var = (C0709x0) m0Var;
        int Q = Q(bArr, i9, hVar);
        x0Var.c(hVar.f14498b);
        while (Q < i10) {
            int O9 = O(bArr, Q, hVar);
            if (i6 != hVar.f14497a) {
                break;
            }
            Q = Q(bArr, O9, hVar);
            x0Var.c(hVar.f14498b);
        }
        return Q;
    }

    public static String T(C0691o oVar) {
        StringBuilder sb = new StringBuilder(oVar.size());
        for (int i6 = 0; i6 < oVar.size(); i6++) {
            byte a3 = oVar.a(i6);
            if (a3 == 34) {
                sb.append("\\\"");
            } else if (a3 == 39) {
                sb.append("\\'");
            } else if (a3 != 92) {
                switch (a3) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (a3 >= 32 && a3 <= 126) {
                            sb.append((char) a3);
                            break;
                        } else {
                            sb.append('\\');
                            sb.append((char) (((a3 >>> 6) & 3) + 48));
                            sb.append((char) (((a3 >>> 3) & 7) + 48));
                            sb.append((char) ((a3 & 7) + 48));
                            break;
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static boolean U(byte b9) {
        if (b9 > -65) {
            return true;
        }
        return false;
    }

    public static int V(Object obj, Z0 z0, byte[] bArr, int i6, int i9, int i10, C0673h hVar) {
        int G9 = ((J0) z0).G(obj, bArr, i6, i9, i10, hVar);
        hVar.f14499c = obj;
        return G9;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: byte} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int W(java.lang.Object r6, com.google.protobuf.Z0 r7, byte[] r8, int r9, int r10, com.google.protobuf.C0673h r11) {
        /*
            int r0 = r9 + 1
            byte r9 = r8[r9]
            if (r9 >= 0) goto L_0x000c
            int r0 = N(r9, r8, r0, r11)
            int r9 = r11.f14497a
        L_0x000c:
            r3 = r0
            if (r9 < 0) goto L_0x001e
            int r10 = r10 - r3
            if (r9 > r10) goto L_0x001e
            int r9 = r9 + r3
            r0 = r7
            r1 = r6
            r2 = r8
            r4 = r9
            r5 = r11
            r0.g(r1, r2, r3, r4, r5)
            r11.f14499c = r6
            return r9
        L_0x001e:
            com.google.protobuf.p0 r6 = com.google.protobuf.C0694p0.g()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C0676i.W(java.lang.Object, com.google.protobuf.Z0, byte[], int, int, com.google.protobuf.h):int");
    }

    public static Object Y(C0700t tVar, J1 j12, int i6) {
        switch (j12.ordinal()) {
            case 0:
                return Double.valueOf(tVar.n());
            case 1:
                return Float.valueOf(tVar.r());
            case 2:
                return Long.valueOf(tVar.u());
            case 3:
                return Long.valueOf(tVar.G());
            case 4:
                return Integer.valueOf(tVar.t());
            case 5:
                return Long.valueOf(tVar.q());
            case 6:
                return Integer.valueOf(tVar.p());
            case 7:
                return Boolean.valueOf(tVar.l());
            case 8:
                if (i6 == 1) {
                    return tVar.C();
                }
                if (i6 != 2) {
                    return tVar.m();
                }
                return tVar.D();
            case 9:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle nested groups.");
            case 10:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle embedded messages.");
            case 11:
                return tVar.m();
            case 12:
                return Integer.valueOf(tVar.F());
            case 13:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle enums.");
            case 14:
                return Integer.valueOf(tVar.y());
            case 15:
                return Long.valueOf(tVar.z());
            case 16:
                return Integer.valueOf(tVar.A());
            case 17:
                return Long.valueOf(tVar.B());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int Z(int i6, byte[] bArr, int i9, int i10, C0673h hVar) {
        if ((i6 >>> 3) != 0) {
            int i11 = i6 & 7;
            if (i11 == 0) {
                return Q(bArr, i9, hVar);
            }
            if (i11 == 1) {
                return i9 + 8;
            }
            if (i11 == 2) {
                return O(bArr, i9, hVar) + hVar.f14497a;
            }
            if (i11 == 3) {
                int i12 = (i6 & -8) | 4;
                int i13 = 0;
                while (i9 < i10) {
                    i9 = O(bArr, i9, hVar);
                    i13 = hVar.f14497a;
                    if (i13 == i12) {
                        break;
                    }
                    i9 = Z(i13, bArr, i9, i10, hVar);
                }
                if (i9 <= i10 && i13 == i12) {
                    return i9;
                }
                throw C0694p0.f();
            } else if (i11 == 5) {
                return i9 + 4;
            } else {
                throw C0694p0.a();
            }
        } else {
            throw C0694p0.a();
        }
    }

    public static void a(byte b9, byte b10, byte b11, byte b12, char[] cArr, int i6) {
        if (!U(b10)) {
            if ((((b10 + 112) + (b9 << 28)) >> 30) == 0 && !U(b11) && !U(b12)) {
                byte b13 = ((b9 & 7) << 18) | ((b10 & 63) << 12) | ((b11 & 63) << 6) | (b12 & 63);
                cArr[i6] = (char) ((b13 >>> 10) + 55232);
                cArr[i6 + 1] = (char) ((b13 & 1023) + 56320);
                return;
            }
        }
        throw C0694p0.b();
    }

    public static boolean b(byte b9) {
        if (b9 >= 0) {
            return true;
        }
        return false;
    }

    public static void c(byte b9, byte b10, char[] cArr, int i6) {
        if (b9 < -62 || U(b10)) {
            throw C0694p0.b();
        }
        cArr[i6] = (char) (((b9 & 31) << 6) | (b10 & 63));
    }

    public static void d(byte b9, byte b10, byte b11, char[] cArr, int i6) {
        if (U(b10) || ((b9 == -32 && b10 < -96) || ((b9 == -19 && b10 >= -96) || U(b11)))) {
            throw C0694p0.b();
        }
        cArr[i6] = (char) (((b9 & 15) << 12) | ((b10 & 63) << 6) | (b11 & 63));
    }

    public static int e(int i6, byte[] bArr, int i9, int i10, C0688m0 m0Var, C0673h hVar) {
        boolean z9;
        boolean z10;
        C0682k kVar = (C0682k) m0Var;
        int Q = Q(bArr, i9, hVar);
        if (hVar.f14498b != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        kVar.c(z9);
        while (Q < i10) {
            int O9 = O(bArr, Q, hVar);
            if (i6 != hVar.f14497a) {
                break;
            }
            Q = Q(bArr, O9, hVar);
            if (hVar.f14498b != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            kVar.c(z10);
        }
        return Q;
    }

    public static int f(byte[] bArr, int i6, C0673h hVar) {
        int O9 = O(bArr, i6, hVar);
        int i9 = hVar.f14497a;
        if (i9 < 0) {
            throw C0694p0.e();
        } else if (i9 > bArr.length - O9) {
            throw C0694p0.g();
        } else if (i9 == 0) {
            hVar.f14499c = C0691o.f14519b;
            return O9;
        } else {
            hVar.f14499c = C0691o.c(bArr, O9, i9);
            return O9 + i9;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x004d A[EDGE_INSN: B:30:0x004d->B:22:0x004d ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x001e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int g(int r2, byte[] r3, int r4, int r5, com.google.protobuf.C0688m0 r6, com.google.protobuf.C0673h r7) {
        /*
            int r4 = O(r3, r4, r7)
            int r0 = r7.f14497a
            if (r0 < 0) goto L_0x0053
            int r1 = r3.length
            int r1 = r1 - r4
            if (r0 > r1) goto L_0x004e
            if (r0 != 0) goto L_0x0014
            com.google.protobuf.n r0 = com.google.protobuf.C0691o.f14519b
            r6.add(r0)
            goto L_0x001c
        L_0x0014:
            com.google.protobuf.n r1 = com.google.protobuf.C0691o.c(r3, r4, r0)
            r6.add(r1)
        L_0x001b:
            int r4 = r4 + r0
        L_0x001c:
            if (r4 >= r5) goto L_0x004d
            int r0 = O(r3, r4, r7)
            int r1 = r7.f14497a
            if (r2 == r1) goto L_0x0027
            goto L_0x004d
        L_0x0027:
            int r4 = O(r3, r0, r7)
            int r0 = r7.f14497a
            if (r0 < 0) goto L_0x0048
            int r1 = r3.length
            int r1 = r1 - r4
            if (r0 > r1) goto L_0x0043
            if (r0 != 0) goto L_0x003b
            com.google.protobuf.n r0 = com.google.protobuf.C0691o.f14519b
            r6.add(r0)
            goto L_0x001c
        L_0x003b:
            com.google.protobuf.n r1 = com.google.protobuf.C0691o.c(r3, r4, r0)
            r6.add(r1)
            goto L_0x001b
        L_0x0043:
            com.google.protobuf.p0 r2 = com.google.protobuf.C0694p0.g()
            throw r2
        L_0x0048:
            com.google.protobuf.p0 r2 = com.google.protobuf.C0694p0.e()
            throw r2
        L_0x004d:
            return r4
        L_0x004e:
            com.google.protobuf.p0 r2 = com.google.protobuf.C0694p0.g()
            throw r2
        L_0x0053:
            com.google.protobuf.p0 r2 = com.google.protobuf.C0694p0.e()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C0676i.g(int, byte[], int, int, com.google.protobuf.m0, com.google.protobuf.h):int");
    }

    public static double h(byte[] bArr, int i6) {
        return Double.longBitsToDouble(m(bArr, i6));
    }

    public static int i(int i6, byte[] bArr, int i9, int i10, C0688m0 m0Var, C0673h hVar) {
        C0708x xVar = (C0708x) m0Var;
        xVar.c(h(bArr, i9));
        int i11 = i9 + 8;
        while (i11 < i10) {
            int O9 = O(bArr, i11, hVar);
            if (i6 != hVar.f14497a) {
                break;
            }
            xVar.c(Double.longBitsToDouble(m(bArr, O9)));
            i11 = O9 + 8;
        }
        return i11;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:55:0x01ec, code lost:
        r1 = r3 + 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x01ee, code lost:
        r13 = r1;
        r1 = r0;
        r0 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x01fa, code lost:
        r1 = r3 + 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x0227, code lost:
        if (r8.f14458c == false) goto L_0x022d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0229, code lost:
        r7.a(r8, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x022d, code lost:
        r7.p(r8, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0230, code lost:
        r1 = r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int j(int r14, byte[] r15, int r16, int r17, java.lang.Object r18, com.google.protobuf.G0 r19, com.google.protobuf.q1 r20, com.google.protobuf.C0673h r21) {
        /*
            r2 = r15
            r3 = r16
            r6 = r21
            r0 = 0
            int r1 = r14 >>> 3
            com.google.protobuf.H r4 = r6.f14500d
            r5 = r19
            com.google.protobuf.Z r1 = r4.a(r1, r5)
            if (r1 != 0) goto L_0x0033
            int[] r0 = com.google.protobuf.J0.f14367p
            r0 = r18
            com.google.protobuf.b0 r0 = (com.google.protobuf.C0656b0) r0
            com.google.protobuf.p1 r1 = r0.unknownFields
            com.google.protobuf.p1 r4 = com.google.protobuf.p1.f14523f
            if (r1 != r4) goto L_0x0025
            com.google.protobuf.p1 r1 = new com.google.protobuf.p1
            r1.<init>()
            r0.unknownFields = r1
        L_0x0025:
            r4 = r1
            r0 = r14
            r1 = r15
            r2 = r16
            r3 = r17
            r5 = r21
            int r0 = J(r0, r1, r2, r3, r4, r5)
            return r0
        L_0x0033:
            r4 = r18
            com.google.protobuf.GeneratedMessageLite$ExtendableMessage r4 = (com.google.protobuf.GeneratedMessageLite$ExtendableMessage) r4
            r4.ensureExtensionsAreMutable()
            com.google.protobuf.P r7 = r4.extensions
            int r5 = r14 >>> 3
            com.google.protobuf.Y r8 = r1.f14467d
            boolean r9 = r8.f14458c
            com.google.protobuf.J1 r10 = r8.f14457b
            r11 = 1
            r12 = 0
            if (r9 == 0) goto L_0x010c
            boolean r9 = r8.f14459d
            if (r9 == 0) goto L_0x010c
            int r0 = r10.ordinal()
            r1 = 10
            switch(r0) {
                case 0: goto L_0x00fc;
                case 1: goto L_0x00ec;
                case 2: goto L_0x00de;
                case 3: goto L_0x00de;
                case 4: goto L_0x00d0;
                case 5: goto L_0x00c2;
                case 6: goto L_0x00b4;
                case 7: goto L_0x00a4;
                case 8: goto L_0x0055;
                case 9: goto L_0x0055;
                case 10: goto L_0x0055;
                case 11: goto L_0x0055;
                case 12: goto L_0x00d0;
                case 13: goto L_0x0087;
                case 14: goto L_0x00b4;
                case 15: goto L_0x00c2;
                case 16: goto L_0x0079;
                case 17: goto L_0x006b;
                default: goto L_0x0055;
            }
        L_0x0055:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Type cannot be packed: "
            r1.<init>(r2)
            com.google.protobuf.J1 r2 = r8.f14457b
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x006b:
            com.google.protobuf.x0 r0 = new com.google.protobuf.x0
            r0.<init>()
            int r1 = A(r15, r3, r0, r6)
            r7.p(r8, r0)
            goto L_0x0231
        L_0x0079:
            com.google.protobuf.e0 r0 = new com.google.protobuf.e0
            r0.<init>()
            int r1 = z(r15, r3, r0, r6)
            r7.p(r8, r0)
            goto L_0x0231
        L_0x0087:
            com.google.protobuf.e0 r0 = new com.google.protobuf.e0
            r0.<init>()
            int r1 = B(r15, r3, r0, r6)
            r2 = 0
            r3 = 0
            r14 = r4
            r15 = r5
            r16 = r0
            r17 = r2
            r18 = r3
            r19 = r20
            com.google.protobuf.C0654a1.z(r14, r15, r16, r17, r18, r19)
            r7.p(r8, r0)
            goto L_0x0231
        L_0x00a4:
            com.google.protobuf.k r0 = new com.google.protobuf.k
            boolean[] r1 = new boolean[r1]
            r0.<init>(r1, r12, r11)
            int r1 = u(r15, r3, r0, r6)
            r7.p(r8, r0)
            goto L_0x0231
        L_0x00b4:
            com.google.protobuf.e0 r0 = new com.google.protobuf.e0
            r0.<init>()
            int r1 = w(r15, r3, r0, r6)
            r7.p(r8, r0)
            goto L_0x0231
        L_0x00c2:
            com.google.protobuf.x0 r0 = new com.google.protobuf.x0
            r0.<init>()
            int r1 = x(r15, r3, r0, r6)
            r7.p(r8, r0)
            goto L_0x0231
        L_0x00d0:
            com.google.protobuf.e0 r0 = new com.google.protobuf.e0
            r0.<init>()
            int r1 = B(r15, r3, r0, r6)
            r7.p(r8, r0)
            goto L_0x0231
        L_0x00de:
            com.google.protobuf.x0 r0 = new com.google.protobuf.x0
            r0.<init>()
            int r1 = C(r15, r3, r0, r6)
            r7.p(r8, r0)
            goto L_0x0231
        L_0x00ec:
            com.google.protobuf.S r0 = new com.google.protobuf.S
            float[] r1 = new float[r1]
            r0.<init>(r1, r12, r11)
            int r1 = y(r15, r3, r0, r6)
            r7.p(r8, r0)
            goto L_0x0231
        L_0x00fc:
            com.google.protobuf.x r0 = new com.google.protobuf.x
            double[] r1 = new double[r1]
            r0.<init>(r1, r12, r11)
            int r1 = v(r15, r3, r0, r6)
            r7.p(r8, r0)
            goto L_0x0231
        L_0x010c:
            com.google.protobuf.J1 r4 = com.google.protobuf.J1.ENUM
            if (r10 == r4) goto L_0x0233
            int r4 = r10.ordinal()
            com.google.protobuf.G0 r1 = r1.f14466c
            switch(r4) {
                case 0: goto L_0x021c;
                case 1: goto L_0x0213;
                case 2: goto L_0x0208;
                case 3: goto L_0x0208;
                case 4: goto L_0x01fd;
                case 5: goto L_0x01f2;
                case 6: goto L_0x01e4;
                case 7: goto L_0x01d1;
                case 8: goto L_0x01ca;
                case 9: goto L_0x0186;
                case 10: goto L_0x014d;
                case 11: goto L_0x0145;
                case 12: goto L_0x01fd;
                case 13: goto L_0x013d;
                case 14: goto L_0x01e4;
                case 15: goto L_0x01f2;
                case 16: goto L_0x012d;
                case 17: goto L_0x011d;
                default: goto L_0x0119;
            }
        L_0x0119:
            r1 = r0
            r0 = r3
            goto L_0x0225
        L_0x011d:
            int r0 = Q(r15, r3, r6)
            long r1 = r6.f14498b
            long r1 = com.google.protobuf.C0700t.d(r1)
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            goto L_0x0225
        L_0x012d:
            int r0 = O(r15, r3, r6)
            int r1 = r6.f14497a
            int r1 = com.google.protobuf.C0700t.c(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L_0x0225
        L_0x013d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Shouldn't reach here."
            r0.<init>(r1)
            throw r0
        L_0x0145:
            int r0 = f(r15, r3, r6)
            java.lang.Object r1 = r6.f14499c
            goto L_0x0225
        L_0x014d:
            com.google.protobuf.W0 r0 = com.google.protobuf.W0.f14450c
            java.lang.Class r1 = r1.getClass()
            com.google.protobuf.Z0 r1 = r0.a(r1)
            boolean r0 = r8.f14458c
            if (r0 == 0) goto L_0x0168
            r4 = r17
            int r0 = s(r1, r15, r3, r4, r6)
            java.lang.Object r1 = r6.f14499c
            r7.a(r8, r1)
            goto L_0x0232
        L_0x0168:
            r4 = r17
            com.google.protobuf.b1 r0 = r7.f14432a
            java.lang.Object r0 = r0.get(r8)
            if (r0 != 0) goto L_0x0179
            java.lang.Object r0 = r1.newInstance()
            r7.p(r8, r0)
        L_0x0179:
            r2 = r15
            r3 = r16
            r4 = r17
            r5 = r21
            int r0 = W(r0, r1, r2, r3, r4, r5)
            goto L_0x0232
        L_0x0186:
            r4 = r17
            int r0 = r5 << 3
            r5 = r0 | 4
            com.google.protobuf.W0 r0 = com.google.protobuf.W0.f14450c
            java.lang.Class r1 = r1.getClass()
            com.google.protobuf.Z0 r1 = r0.a(r1)
            boolean r0 = r8.f14458c
            if (r0 == 0) goto L_0x01ae
            r0 = r1
            r1 = r15
            r2 = r16
            r3 = r17
            r4 = r5
            r5 = r21
            int r0 = q(r0, r1, r2, r3, r4, r5)
            java.lang.Object r1 = r6.f14499c
            r7.a(r8, r1)
            goto L_0x0232
        L_0x01ae:
            com.google.protobuf.b1 r0 = r7.f14432a
            java.lang.Object r0 = r0.get(r8)
            if (r0 != 0) goto L_0x01bd
            java.lang.Object r0 = r1.newInstance()
            r7.p(r8, r0)
        L_0x01bd:
            r2 = r15
            r3 = r16
            r4 = r17
            r6 = r21
            int r0 = V(r0, r1, r2, r3, r4, r5, r6)
            goto L_0x0232
        L_0x01ca:
            int r0 = F(r15, r3, r6)
            java.lang.Object r1 = r6.f14499c
            goto L_0x0225
        L_0x01d1:
            int r0 = Q(r15, r3, r6)
            long r1 = r6.f14498b
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L_0x01de
            goto L_0x01df
        L_0x01de:
            r11 = 0
        L_0x01df:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r11)
            goto L_0x0225
        L_0x01e4:
            int r0 = k(r15, r16)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L_0x01ec:
            int r1 = r3 + 4
        L_0x01ee:
            r13 = r1
            r1 = r0
            r0 = r13
            goto L_0x0225
        L_0x01f2:
            long r0 = m(r15, r16)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L_0x01fa:
            int r1 = r3 + 8
            goto L_0x01ee
        L_0x01fd:
            int r0 = O(r15, r3, r6)
            int r1 = r6.f14497a
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L_0x0225
        L_0x0208:
            int r0 = Q(r15, r3, r6)
            long r1 = r6.f14498b
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            goto L_0x0225
        L_0x0213:
            float r0 = o(r15, r16)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            goto L_0x01ec
        L_0x021c:
            double r0 = h(r15, r16)
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            goto L_0x01fa
        L_0x0225:
            boolean r2 = r8.f14458c
            if (r2 == 0) goto L_0x022d
            r7.a(r8, r1)
            goto L_0x0230
        L_0x022d:
            r7.p(r8, r1)
        L_0x0230:
            r1 = r0
        L_0x0231:
            r0 = r1
        L_0x0232:
            return r0
        L_0x0233:
            O(r15, r3, r6)
            int r1 = r6.f14497a
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C0676i.j(int, byte[], int, int, java.lang.Object, com.google.protobuf.G0, com.google.protobuf.q1, com.google.protobuf.h):int");
    }

    public static int k(byte[] bArr, int i6) {
        return ((bArr[i6 + 3] & 255) << 24) | (bArr[i6] & 255) | ((bArr[i6 + 1] & 255) << 8) | ((bArr[i6 + 2] & 255) << 16);
    }

    public static int l(int i6, byte[] bArr, int i9, int i10, C0688m0 m0Var, C0673h hVar) {
        C0665e0 e0Var = (C0665e0) m0Var;
        e0Var.c(k(bArr, i9));
        int i11 = i9 + 4;
        while (i11 < i10) {
            int O9 = O(bArr, i11, hVar);
            if (i6 != hVar.f14497a) {
                break;
            }
            e0Var.c(k(bArr, O9));
            i11 = O9 + 4;
        }
        return i11;
    }

    public static long m(byte[] bArr, int i6) {
        return ((((long) bArr[i6 + 7]) & 255) << 56) | (((long) bArr[i6]) & 255) | ((((long) bArr[i6 + 1]) & 255) << 8) | ((((long) bArr[i6 + 2]) & 255) << 16) | ((((long) bArr[i6 + 3]) & 255) << 24) | ((((long) bArr[i6 + 4]) & 255) << 32) | ((((long) bArr[i6 + 5]) & 255) << 40) | ((((long) bArr[i6 + 6]) & 255) << 48);
    }

    public static int n(int i6, byte[] bArr, int i9, int i10, C0688m0 m0Var, C0673h hVar) {
        C0709x0 x0Var = (C0709x0) m0Var;
        x0Var.c(m(bArr, i9));
        int i11 = i9 + 8;
        while (i11 < i10) {
            int O9 = O(bArr, i11, hVar);
            if (i6 != hVar.f14497a) {
                break;
            }
            x0Var.c(m(bArr, O9));
            i11 = O9 + 8;
        }
        return i11;
    }

    public static float o(byte[] bArr, int i6) {
        return Float.intBitsToFloat(k(bArr, i6));
    }

    public static int p(int i6, byte[] bArr, int i9, int i10, C0688m0 m0Var, C0673h hVar) {
        S s3 = (S) m0Var;
        s3.c(o(bArr, i9));
        int i11 = i9 + 4;
        while (i11 < i10) {
            int O9 = O(bArr, i11, hVar);
            if (i6 != hVar.f14497a) {
                break;
            }
            s3.c(Float.intBitsToFloat(k(bArr, O9)));
            i11 = O9 + 4;
        }
        return i11;
    }

    public static int q(Z0 z0, byte[] bArr, int i6, int i9, int i10, C0673h hVar) {
        Object newInstance = z0.newInstance();
        int V8 = V(newInstance, z0, bArr, i6, i9, i10, hVar);
        z0.b(newInstance);
        hVar.f14499c = newInstance;
        return V8;
    }

    public static int r(Z0 z0, int i6, byte[] bArr, int i9, int i10, C0688m0 m0Var, C0673h hVar) {
        int i11 = (i6 & -8) | 4;
        int q5 = q(z0, bArr, i9, i10, i11, hVar);
        m0Var.add(hVar.f14499c);
        while (q5 < i10) {
            int O9 = O(bArr, q5, hVar);
            if (i6 != hVar.f14497a) {
                break;
            }
            q5 = q(z0, bArr, O9, i10, i11, hVar);
            m0Var.add(hVar.f14499c);
        }
        return q5;
    }

    public static int s(Z0 z0, byte[] bArr, int i6, int i9, C0673h hVar) {
        Object newInstance = z0.newInstance();
        int W8 = W(newInstance, z0, bArr, i6, i9, hVar);
        z0.b(newInstance);
        hVar.f14499c = newInstance;
        return W8;
    }

    public static int t(Z0 z0, int i6, byte[] bArr, int i9, int i10, C0688m0 m0Var, C0673h hVar) {
        int s3 = s(z0, bArr, i9, i10, hVar);
        m0Var.add(hVar.f14499c);
        while (s3 < i10) {
            int O9 = O(bArr, s3, hVar);
            if (i6 != hVar.f14497a) {
                break;
            }
            s3 = s(z0, bArr, O9, i10, hVar);
            m0Var.add(hVar.f14499c);
        }
        return s3;
    }

    public static int u(byte[] bArr, int i6, C0688m0 m0Var, C0673h hVar) {
        boolean z9;
        C0682k kVar = (C0682k) m0Var;
        int O9 = O(bArr, i6, hVar);
        int i9 = hVar.f14497a + O9;
        while (O9 < i9) {
            O9 = Q(bArr, O9, hVar);
            if (hVar.f14498b != 0) {
                z9 = true;
            } else {
                z9 = false;
            }
            kVar.c(z9);
        }
        if (O9 == i9) {
            return O9;
        }
        throw C0694p0.g();
    }

    public static int v(byte[] bArr, int i6, C0688m0 m0Var, C0673h hVar) {
        C0708x xVar = (C0708x) m0Var;
        int O9 = O(bArr, i6, hVar);
        int i9 = hVar.f14497a + O9;
        while (O9 < i9) {
            xVar.c(Double.longBitsToDouble(m(bArr, O9)));
            O9 += 8;
        }
        if (O9 == i9) {
            return O9;
        }
        throw C0694p0.g();
    }

    public static int w(byte[] bArr, int i6, C0688m0 m0Var, C0673h hVar) {
        C0665e0 e0Var = (C0665e0) m0Var;
        int O9 = O(bArr, i6, hVar);
        int i9 = hVar.f14497a + O9;
        while (O9 < i9) {
            e0Var.c(k(bArr, O9));
            O9 += 4;
        }
        if (O9 == i9) {
            return O9;
        }
        throw C0694p0.g();
    }

    public static int x(byte[] bArr, int i6, C0688m0 m0Var, C0673h hVar) {
        C0709x0 x0Var = (C0709x0) m0Var;
        int O9 = O(bArr, i6, hVar);
        int i9 = hVar.f14497a + O9;
        while (O9 < i9) {
            x0Var.c(m(bArr, O9));
            O9 += 8;
        }
        if (O9 == i9) {
            return O9;
        }
        throw C0694p0.g();
    }

    public static int y(byte[] bArr, int i6, C0688m0 m0Var, C0673h hVar) {
        S s3 = (S) m0Var;
        int O9 = O(bArr, i6, hVar);
        int i9 = hVar.f14497a + O9;
        while (O9 < i9) {
            s3.c(Float.intBitsToFloat(k(bArr, O9)));
            O9 += 4;
        }
        if (O9 == i9) {
            return O9;
        }
        throw C0694p0.g();
    }

    public static int z(byte[] bArr, int i6, C0688m0 m0Var, C0673h hVar) {
        C0665e0 e0Var = (C0665e0) m0Var;
        int O9 = O(bArr, i6, hVar);
        int i9 = hVar.f14497a + O9;
        while (O9 < i9) {
            O9 = O(bArr, O9, hVar);
            e0Var.c(C0700t.c(hVar.f14497a));
        }
        if (O9 == i9) {
            return O9;
        }
        throw C0694p0.g();
    }

    public abstract String K(byte[] bArr, int i6, int i9);

    public abstract String M(ByteBuffer byteBuffer, int i6, int i9);

    public abstract int S(String str, byte[] bArr, int i6, int i9);

    public abstract int X(byte[] bArr, int i6, int i9);

    public abstract void a0(byte[] bArr, int i6, int i9);
}
