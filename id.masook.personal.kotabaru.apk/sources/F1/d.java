package F1;

import K1.a;
import K1.f;
import K5.h;
import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;

public final class d {

    /* renamed from: a  reason: collision with root package name */
    public int[] f1109a;

    /* renamed from: b  reason: collision with root package name */
    public final int[] f1110b = new int[256];

    /* renamed from: c  reason: collision with root package name */
    public final h f1111c;

    /* renamed from: d  reason: collision with root package name */
    public ByteBuffer f1112d;

    /* renamed from: e  reason: collision with root package name */
    public byte[] f1113e;

    /* renamed from: f  reason: collision with root package name */
    public short[] f1114f;

    /* renamed from: g  reason: collision with root package name */
    public byte[] f1115g;

    /* renamed from: h  reason: collision with root package name */
    public byte[] f1116h;

    /* renamed from: i  reason: collision with root package name */
    public byte[] f1117i;
    public final int[] j;

    /* renamed from: k  reason: collision with root package name */
    public int f1118k;

    /* renamed from: l  reason: collision with root package name */
    public b f1119l;

    /* renamed from: m  reason: collision with root package name */
    public Bitmap f1120m;

    /* renamed from: n  reason: collision with root package name */
    public final boolean f1121n;

    /* renamed from: o  reason: collision with root package name */
    public int f1122o;

    /* renamed from: p  reason: collision with root package name */
    public final int f1123p;

    /* renamed from: q  reason: collision with root package name */
    public final int f1124q;

    /* renamed from: r  reason: collision with root package name */
    public final int f1125r;

    /* renamed from: s  reason: collision with root package name */
    public Boolean f1126s;

    /* renamed from: t  reason: collision with root package name */
    public Bitmap.Config f1127t = Bitmap.Config.ARGB_8888;

    public d(h hVar, b bVar, ByteBuffer byteBuffer, int i6) {
        byte[] bArr;
        int[] iArr;
        this.f1111c = hVar;
        this.f1119l = new b();
        synchronized (this) {
            if (i6 > 0) {
                try {
                    int highestOneBit = Integer.highestOneBit(i6);
                    this.f1122o = 0;
                    this.f1119l = bVar;
                    this.f1118k = -1;
                    ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                    this.f1112d = asReadOnlyBuffer;
                    asReadOnlyBuffer.position(0);
                    this.f1112d.order(ByteOrder.LITTLE_ENDIAN);
                    this.f1121n = false;
                    Iterator it = bVar.f1099e.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((a) it.next()).f1091g == 3) {
                                this.f1121n = true;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    this.f1123p = highestOneBit;
                    int i9 = bVar.f1100f;
                    this.f1125r = i9 / highestOneBit;
                    int i10 = bVar.f1101g;
                    this.f1124q = i10 / highestOneBit;
                    int i11 = i9 * i10;
                    f fVar = (f) this.f1111c.f3556c;
                    if (fVar == null) {
                        bArr = new byte[i11];
                    } else {
                        bArr = (byte[]) fVar.d(i11, byte[].class);
                    }
                    this.f1117i = bArr;
                    h hVar2 = this.f1111c;
                    int i12 = this.f1125r * this.f1124q;
                    f fVar2 = (f) hVar2.f3556c;
                    if (fVar2 == null) {
                        iArr = new int[i12];
                    } else {
                        iArr = (int[]) fVar2.d(i12, int[].class);
                    }
                    this.j = iArr;
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i6);
            }
        }
    }

    public final Bitmap a() {
        Bitmap.Config config;
        Boolean bool = this.f1126s;
        if (bool == null || bool.booleanValue()) {
            config = Bitmap.Config.ARGB_8888;
        } else {
            config = this.f1127t;
        }
        Bitmap f9 = ((a) this.f1111c.f3555b).f(this.f1125r, this.f1124q, config);
        f9.setHasAlpha(true);
        return f9;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0024 A[Catch:{ all -> 0x000e }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized android.graphics.Bitmap b() {
        /*
            r8 = this;
            monitor-enter(r8)
            F1.b r0 = r8.f1119l     // Catch:{ all -> 0x000e }
            int r0 = r0.f1097c     // Catch:{ all -> 0x000e }
            r1 = 3
            r2 = 1
            if (r0 <= 0) goto L_0x0011
            int r0 = r8.f1118k     // Catch:{ all -> 0x000e }
            if (r0 >= 0) goto L_0x001f
            goto L_0x0011
        L_0x000e:
            r0 = move-exception
            goto L_0x00a5
        L_0x0011:
            java.lang.String r0 = "d"
            boolean r0 = android.util.Log.isLoggable(r0, r1)     // Catch:{ all -> 0x000e }
            if (r0 == 0) goto L_0x001d
            F1.b r0 = r8.f1119l     // Catch:{ all -> 0x000e }
            int r0 = r0.f1097c     // Catch:{ all -> 0x000e }
        L_0x001d:
            r8.f1122o = r2     // Catch:{ all -> 0x000e }
        L_0x001f:
            int r0 = r8.f1122o     // Catch:{ all -> 0x000e }
            r3 = 0
            if (r0 == r2) goto L_0x009e
            r4 = 2
            if (r0 != r4) goto L_0x0029
            goto L_0x009e
        L_0x0029:
            r0 = 0
            r8.f1122o = r0     // Catch:{ all -> 0x000e }
            byte[] r5 = r8.f1113e     // Catch:{ all -> 0x000e }
            if (r5 != 0) goto L_0x0047
            K5.h r5 = r8.f1111c     // Catch:{ all -> 0x000e }
            java.lang.Object r5 = r5.f3556c     // Catch:{ all -> 0x000e }
            K1.f r5 = (K1.f) r5     // Catch:{ all -> 0x000e }
            r6 = 255(0xff, float:3.57E-43)
            if (r5 != 0) goto L_0x003d
            byte[] r5 = new byte[r6]     // Catch:{ all -> 0x000e }
            goto L_0x0045
        L_0x003d:
            java.lang.Class<byte[]> r7 = byte[].class
            java.lang.Object r5 = r5.d(r6, r7)     // Catch:{ all -> 0x000e }
            byte[] r5 = (byte[]) r5     // Catch:{ all -> 0x000e }
        L_0x0045:
            r8.f1113e = r5     // Catch:{ all -> 0x000e }
        L_0x0047:
            F1.b r5 = r8.f1119l     // Catch:{ all -> 0x000e }
            java.util.ArrayList r5 = r5.f1099e     // Catch:{ all -> 0x000e }
            int r6 = r8.f1118k     // Catch:{ all -> 0x000e }
            java.lang.Object r5 = r5.get(r6)     // Catch:{ all -> 0x000e }
            F1.a r5 = (F1.a) r5     // Catch:{ all -> 0x000e }
            int r6 = r8.f1118k     // Catch:{ all -> 0x000e }
            int r6 = r6 - r2
            if (r6 < 0) goto L_0x0063
            F1.b r7 = r8.f1119l     // Catch:{ all -> 0x000e }
            java.util.ArrayList r7 = r7.f1099e     // Catch:{ all -> 0x000e }
            java.lang.Object r6 = r7.get(r6)     // Catch:{ all -> 0x000e }
            F1.a r6 = (F1.a) r6     // Catch:{ all -> 0x000e }
            goto L_0x0064
        L_0x0063:
            r6 = r3
        L_0x0064:
            int[] r7 = r5.f1094k     // Catch:{ all -> 0x000e }
            if (r7 == 0) goto L_0x0069
            goto L_0x006d
        L_0x0069:
            F1.b r7 = r8.f1119l     // Catch:{ all -> 0x000e }
            int[] r7 = r7.f1095a     // Catch:{ all -> 0x000e }
        L_0x006d:
            r8.f1109a = r7     // Catch:{ all -> 0x000e }
            if (r7 != 0) goto L_0x007a
            java.lang.String r0 = "d"
            android.util.Log.isLoggable(r0, r1)     // Catch:{ all -> 0x000e }
            r8.f1122o = r2     // Catch:{ all -> 0x000e }
            monitor-exit(r8)
            return r3
        L_0x007a:
            boolean r1 = r5.f1090f     // Catch:{ all -> 0x000e }
            if (r1 == 0) goto L_0x0098
            int[] r1 = r8.f1110b     // Catch:{ all -> 0x000e }
            int r2 = r7.length     // Catch:{ all -> 0x000e }
            java.lang.System.arraycopy(r7, r0, r1, r0, r2)     // Catch:{ all -> 0x000e }
            int[] r1 = r8.f1110b     // Catch:{ all -> 0x000e }
            r8.f1109a = r1     // Catch:{ all -> 0x000e }
            int r2 = r5.f1092h     // Catch:{ all -> 0x000e }
            r1[r2] = r0     // Catch:{ all -> 0x000e }
            int r0 = r5.f1091g     // Catch:{ all -> 0x000e }
            if (r0 != r4) goto L_0x0098
            int r0 = r8.f1118k     // Catch:{ all -> 0x000e }
            if (r0 != 0) goto L_0x0098
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x000e }
            r8.f1126s = r0     // Catch:{ all -> 0x000e }
        L_0x0098:
            android.graphics.Bitmap r0 = r8.d(r5, r6)     // Catch:{ all -> 0x000e }
            monitor-exit(r8)
            return r0
        L_0x009e:
            java.lang.String r0 = "d"
            android.util.Log.isLoggable(r0, r1)     // Catch:{ all -> 0x000e }
            monitor-exit(r8)
            return r3
        L_0x00a5:
            monitor-exit(r8)     // Catch:{ all -> 0x000e }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: F1.d.b():android.graphics.Bitmap");
    }

    public final void c(Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.f1127t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r22v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r22v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v30, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v31, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r22v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r22v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r22v7, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r20v7, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v42, resolved type: byte} */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0045, code lost:
        if (r3.j == r1.f1092h) goto L_0x0047;
     */
    /* JADX WARNING: Incorrect type for immutable var: ssa=short, code=int, for r5v29, types: [short] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0060  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Bitmap d(F1.a r34, F1.a r35) {
        /*
            r33 = this;
            r0 = r33
            r1 = r34
            r2 = r35
            int[] r10 = r0.j
            K5.h r11 = r0.f1111c
            r12 = 0
            if (r2 != 0) goto L_0x001e
            android.graphics.Bitmap r3 = r0.f1120m
            if (r3 == 0) goto L_0x0018
            java.lang.Object r4 = r11.f3555b
            K1.a r4 = (K1.a) r4
            r4.h(r3)
        L_0x0018:
            r3 = 0
            r0.f1120m = r3
            java.util.Arrays.fill(r10, r12)
        L_0x001e:
            r13 = 3
            if (r2 == 0) goto L_0x002c
            int r3 = r2.f1091g
            if (r3 != r13) goto L_0x002c
            android.graphics.Bitmap r3 = r0.f1120m
            if (r3 != 0) goto L_0x002c
            java.util.Arrays.fill(r10, r12)
        L_0x002c:
            r14 = 2
            if (r2 == 0) goto L_0x0080
            int r3 = r2.f1091g
            if (r3 <= 0) goto L_0x0080
            if (r3 != r14) goto L_0x006e
            boolean r3 = r1.f1090f
            if (r3 != 0) goto L_0x0047
            F1.b r3 = r0.f1119l
            int r4 = r3.f1104k
            int[] r5 = r1.f1094k
            if (r5 == 0) goto L_0x0048
            int r3 = r3.j
            int r5 = r1.f1092h
            if (r3 != r5) goto L_0x0048
        L_0x0047:
            r4 = 0
        L_0x0048:
            int r3 = r2.f1088d
            int r5 = r0.f1123p
            int r3 = r3 / r5
            int r6 = r2.f1086b
            int r6 = r6 / r5
            int r7 = r2.f1087c
            int r7 = r7 / r5
            int r2 = r2.f1085a
            int r2 = r2 / r5
            int r5 = r0.f1125r
            int r6 = r6 * r5
            int r6 = r6 + r2
            int r3 = r3 * r5
            int r3 = r3 + r6
        L_0x005e:
            if (r6 >= r3) goto L_0x0080
            int r2 = r6 + r7
            r5 = r6
        L_0x0063:
            if (r5 >= r2) goto L_0x006a
            r10[r5] = r4
            int r5 = r5 + 1
            goto L_0x0063
        L_0x006a:
            int r2 = r0.f1125r
            int r6 = r6 + r2
            goto L_0x005e
        L_0x006e:
            if (r3 != r13) goto L_0x0080
            android.graphics.Bitmap r2 = r0.f1120m
            if (r2 == 0) goto L_0x0080
            int r8 = r0.f1125r
            int r9 = r0.f1124q
            r4 = 0
            r6 = 0
            r7 = 0
            r3 = r10
            r5 = r8
            r2.getPixels(r3, r4, r5, r6, r7, r8, r9)
        L_0x0080:
            java.nio.ByteBuffer r2 = r0.f1112d
            int r3 = r1.j
            r2.position(r3)
            int r2 = r1.f1087c
            int r3 = r1.f1088d
            int r2 = r2 * r3
            byte[] r3 = r0.f1117i
            if (r3 == 0) goto L_0x0094
            int r3 = r3.length
            if (r3 >= r2) goto L_0x00a7
        L_0x0094:
            java.lang.Object r3 = r11.f3556c
            K1.f r3 = (K1.f) r3
            if (r3 != 0) goto L_0x009d
            byte[] r3 = new byte[r2]
            goto L_0x00a5
        L_0x009d:
            java.lang.Class<byte[]> r4 = byte[].class
            java.lang.Object r3 = r3.d(r2, r4)
            byte[] r3 = (byte[]) r3
        L_0x00a5:
            r0.f1117i = r3
        L_0x00a7:
            byte[] r3 = r0.f1117i
            short[] r4 = r0.f1114f
            r5 = 4096(0x1000, float:5.74E-42)
            if (r4 != 0) goto L_0x00b3
            short[] r4 = new short[r5]
            r0.f1114f = r4
        L_0x00b3:
            short[] r4 = r0.f1114f
            byte[] r6 = r0.f1115g
            if (r6 != 0) goto L_0x00bd
            byte[] r6 = new byte[r5]
            r0.f1115g = r6
        L_0x00bd:
            byte[] r6 = r0.f1115g
            byte[] r7 = r0.f1116h
            if (r7 != 0) goto L_0x00c9
            r7 = 4097(0x1001, float:5.741E-42)
            byte[] r7 = new byte[r7]
            r0.f1116h = r7
        L_0x00c9:
            byte[] r7 = r0.f1116h
            java.nio.ByteBuffer r8 = r0.f1112d
            byte r8 = r8.get()
            r8 = r8 & 255(0xff, float:3.57E-43)
            r9 = 1
            int r11 = r9 << r8
            int r15 = r11 + 1
            int r16 = r11 + 2
            int r8 = r8 + r9
            int r17 = r9 << r8
            int r17 = r17 + -1
            r14 = 0
        L_0x00e0:
            if (r14 >= r11) goto L_0x00ec
            r4[r14] = r12
            byte r5 = (byte) r14
            r6[r14] = r5
            int r14 = r14 + 1
            r5 = 4096(0x1000, float:5.74E-42)
            goto L_0x00e0
        L_0x00ec:
            byte[] r5 = r0.f1113e
            r27 = r8
            r25 = r16
            r26 = r17
            r14 = 0
            r19 = -1
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r28 = 0
            r29 = 0
        L_0x0105:
            r30 = 8
            if (r14 >= r2) goto L_0x0133
            if (r20 != 0) goto L_0x013f
            java.nio.ByteBuffer r9 = r0.f1112d
            byte r9 = r9.get()
            r9 = r9 & 255(0xff, float:3.57E-43)
            if (r9 > 0) goto L_0x011a
            r31 = r8
            r32 = r14
            goto L_0x012e
        L_0x011a:
            java.nio.ByteBuffer r13 = r0.f1112d
            byte[] r12 = r0.f1113e
            r31 = r8
            int r8 = r13.remaining()
            int r8 = java.lang.Math.min(r9, r8)
            r32 = r14
            r14 = 0
            r13.get(r12, r14, r8)
        L_0x012e:
            if (r9 > 0) goto L_0x013a
            r8 = 3
            r0.f1122o = r8
        L_0x0133:
            r22 = r10
            r12 = r24
            r14 = 0
            goto L_0x01fd
        L_0x013a:
            r20 = r9
            r21 = 0
            goto L_0x0143
        L_0x013f:
            r31 = r8
            r32 = r14
        L_0x0143:
            byte r8 = r5[r21]
            r8 = r8 & 255(0xff, float:3.57E-43)
            int r8 = r8 << r22
            int r23 = r23 + r8
            int r22 = r22 + 8
            r8 = 1
            int r21 = r21 + 1
            r8 = -1
            int r20 = r20 + -1
            r9 = r19
            r12 = r22
            r13 = r25
            r8 = r27
            r14 = r32
            r19 = r5
            r5 = r28
        L_0x0161:
            if (r12 < r8) goto L_0x01ea
            r22 = r10
            r10 = r23 & r26
            int r23 = r23 >> r8
            int r12 = r12 - r8
            if (r10 != r11) goto L_0x0176
            r13 = r16
            r26 = r17
            r10 = r22
            r8 = r31
            r9 = -1
            goto L_0x0161
        L_0x0176:
            if (r10 != r15) goto L_0x018d
            r28 = r5
            r27 = r8
            r25 = r13
            r5 = r19
            r10 = r22
            r8 = r31
            r13 = 3
            r19 = r9
            r22 = r12
            r9 = 1
            r12 = 0
            goto L_0x0105
        L_0x018d:
            r25 = r12
            r12 = -1
            if (r9 != r12) goto L_0x01a1
            byte r5 = r6[r10]
            r3[r24] = r5
            int r24 = r24 + 1
            int r14 = r14 + 1
            r5 = r10
            r9 = r5
            r10 = r22
            r12 = r25
            goto L_0x0161
        L_0x01a1:
            if (r10 < r13) goto L_0x01aa
            byte r5 = (byte) r5
            r7[r29] = r5
            int r29 = r29 + 1
            r5 = r9
            goto L_0x01ab
        L_0x01aa:
            r5 = r10
        L_0x01ab:
            if (r5 < r11) goto L_0x01b6
            byte r12 = r6[r5]
            r7[r29] = r12
            int r29 = r29 + 1
            short r5 = r4[r5]
            goto L_0x01ab
        L_0x01b6:
            byte r5 = r6[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            byte r12 = (byte) r5
            r3[r24] = r12
        L_0x01bd:
            int r24 = r24 + 1
            int r14 = r14 + 1
            if (r29 <= 0) goto L_0x01ca
            int r29 = r29 + -1
            byte r27 = r7[r29]
            r3[r24] = r27
            goto L_0x01bd
        L_0x01ca:
            r27 = r5
            r5 = 4096(0x1000, float:5.74E-42)
            if (r13 >= r5) goto L_0x01e1
            short r9 = (short) r9
            r4[r13] = r9
            r6[r13] = r12
            int r13 = r13 + 1
            r9 = r13 & r26
            if (r9 != 0) goto L_0x01e1
            if (r13 >= r5) goto L_0x01e1
            int r8 = r8 + 1
            int r26 = r26 + r13
        L_0x01e1:
            r9 = r10
            r10 = r22
            r12 = r25
            r5 = r27
            goto L_0x0161
        L_0x01ea:
            r28 = r5
            r27 = r8
            r22 = r12
            r25 = r13
            r5 = r19
            r8 = r31
            r12 = 0
            r13 = 3
            r19 = r9
            r9 = 1
            goto L_0x0105
        L_0x01fd:
            java.util.Arrays.fill(r3, r12, r2, r14)
            boolean r2 = r1.f1089e
            if (r2 != 0) goto L_0x0279
            int r2 = r0.f1123p
            r3 = 1
            if (r2 == r3) goto L_0x020b
            goto L_0x0279
        L_0x020b:
            int[] r2 = r0.j
            int r3 = r1.f1088d
            int r4 = r1.f1086b
            int r5 = r1.f1087c
            int r6 = r1.f1085a
            int r7 = r0.f1118k
            if (r7 != 0) goto L_0x021b
            r7 = 1
            goto L_0x021c
        L_0x021b:
            r7 = 0
        L_0x021c:
            int r8 = r0.f1125r
            byte[] r9 = r0.f1117i
            int[] r10 = r0.f1109a
            r11 = -1
            r12 = 0
        L_0x0224:
            if (r12 >= r3) goto L_0x025b
            int r13 = r12 + r4
            int r13 = r13 * r8
            int r15 = r13 + r6
            int r14 = r15 + r5
            int r13 = r13 + r8
            if (r13 >= r14) goto L_0x0232
            r14 = r13
        L_0x0232:
            int r13 = r1.f1087c
            int r13 = r13 * r12
        L_0x0236:
            if (r15 >= r14) goto L_0x0253
            r16 = r3
            byte r3 = r9[r13]
            r17 = r4
            r4 = r3 & 255(0xff, float:3.57E-43)
            if (r4 == r11) goto L_0x024a
            r4 = r10[r4]
            if (r4 == 0) goto L_0x0249
            r2[r15] = r4
            goto L_0x024a
        L_0x0249:
            r11 = r3
        L_0x024a:
            int r13 = r13 + 1
            int r15 = r15 + 1
            r3 = r16
            r4 = r17
            goto L_0x0236
        L_0x0253:
            r16 = r3
            r17 = r4
            int r12 = r12 + 1
            r14 = 0
            goto L_0x0224
        L_0x025b:
            java.lang.Boolean r2 = r0.f1126s
            if (r2 == 0) goto L_0x0265
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L_0x026e
        L_0x0265:
            java.lang.Boolean r2 = r0.f1126s
            if (r2 != 0) goto L_0x0270
            if (r7 == 0) goto L_0x0270
            r2 = -1
            if (r11 == r2) goto L_0x0270
        L_0x026e:
            r12 = 1
            goto L_0x0271
        L_0x0270:
            r12 = 0
        L_0x0271:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r12)
            r0.f1126s = r2
            goto L_0x040b
        L_0x0279:
            int[] r2 = r0.j
            int r3 = r1.f1088d
            int r4 = r0.f1123p
            int r3 = r3 / r4
            int r5 = r1.f1086b
            int r5 = r5 / r4
            int r6 = r1.f1087c
            int r6 = r6 / r4
            int r7 = r1.f1085a
            int r7 = r7 / r4
            int r8 = r0.f1118k
            if (r8 != 0) goto L_0x028f
            r14 = 1
            goto L_0x0290
        L_0x028f:
            r14 = 0
        L_0x0290:
            int r8 = r0.f1125r
            int r9 = r0.f1124q
            byte[] r10 = r0.f1117i
            int[] r11 = r0.f1109a
            java.lang.Boolean r12 = r0.f1126s
            r13 = 0
            r15 = 0
            r16 = 1
            r17 = 8
        L_0x02a0:
            if (r13 >= r3) goto L_0x03f7
            r35 = r12
            boolean r12 = r1.f1089e
            if (r12 == 0) goto L_0x02d1
            if (r15 < r3) goto L_0x02cc
            int r12 = r16 + 1
            r18 = r3
            r3 = 2
            if (r12 == r3) goto L_0x02c7
            r3 = 3
            if (r12 == r3) goto L_0x02c0
            r3 = 4
            if (r12 == r3) goto L_0x02ba
            r16 = r12
            goto L_0x02ce
        L_0x02ba:
            r16 = r12
            r15 = 1
            r17 = 2
            goto L_0x02ce
        L_0x02c0:
            r3 = 4
            r16 = r12
            r15 = 2
            r17 = 4
            goto L_0x02ce
        L_0x02c7:
            r3 = 4
            r16 = r12
            r15 = 4
            goto L_0x02ce
        L_0x02cc:
            r18 = r3
        L_0x02ce:
            int r3 = r15 + r17
            goto L_0x02d5
        L_0x02d1:
            r18 = r3
            r3 = r15
            r15 = r13
        L_0x02d5:
            int r15 = r15 + r5
            r12 = 1
            if (r4 != r12) goto L_0x02db
            r12 = 1
            goto L_0x02dc
        L_0x02db:
            r12 = 0
        L_0x02dc:
            if (r15 >= r9) goto L_0x03d7
            int r15 = r15 * r8
            int r19 = r15 + r7
            r20 = r3
            int r3 = r19 + r6
            int r15 = r15 + r8
            if (r15 >= r3) goto L_0x02ea
            r3 = r15
        L_0x02ea:
            int r15 = r13 * r4
            r21 = r5
            int r5 = r1.f1087c
            int r15 = r15 * r5
            if (r12 == 0) goto L_0x031e
            r12 = r35
            r5 = r19
        L_0x02f8:
            if (r5 >= r3) goto L_0x0314
            r23 = r6
            byte r6 = r10[r15]
            r6 = r6 & 255(0xff, float:3.57E-43)
            r6 = r11[r6]
            if (r6 == 0) goto L_0x0307
            r2[r5] = r6
            goto L_0x030e
        L_0x0307:
            if (r14 == 0) goto L_0x030e
            if (r12 != 0) goto L_0x030e
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            r12 = r6
        L_0x030e:
            int r15 = r15 + r4
            int r5 = r5 + 1
            r6 = r23
            goto L_0x02f8
        L_0x0314:
            r23 = r6
        L_0x0316:
            r29 = r7
            r31 = r8
            r32 = r9
            goto L_0x03e5
        L_0x031e:
            r23 = r6
            int r5 = r3 - r19
            int r5 = r5 * r4
            int r5 = r5 + r15
            r12 = r35
            r6 = r19
        L_0x0329:
            if (r6 >= r3) goto L_0x0316
            r19 = r3
            int r3 = r1.f1087c
            r29 = r7
            r31 = r8
            r7 = r15
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
        L_0x033e:
            int r8 = r0.f1123p
            int r8 = r8 + r15
            if (r7 >= r8) goto L_0x0373
            byte[] r8 = r0.f1117i
            r32 = r9
            int r9 = r8.length
            if (r7 >= r9) goto L_0x0375
            if (r7 >= r5) goto L_0x0375
            byte r8 = r8[r7]
            r8 = r8 & 255(0xff, float:3.57E-43)
            int[] r9 = r0.f1109a
            r8 = r9[r8]
            if (r8 == 0) goto L_0x036e
            int r9 = r8 >> 24
            r9 = r9 & 255(0xff, float:3.57E-43)
            int r24 = r24 + r9
            int r9 = r8 >> 16
            r9 = r9 & 255(0xff, float:3.57E-43)
            int r25 = r25 + r9
            int r9 = r8 >> 8
            r9 = r9 & 255(0xff, float:3.57E-43)
            int r26 = r26 + r9
            r8 = r8 & 255(0xff, float:3.57E-43)
            int r27 = r27 + r8
            int r28 = r28 + 1
        L_0x036e:
            int r7 = r7 + 1
            r9 = r32
            goto L_0x033e
        L_0x0373:
            r32 = r9
        L_0x0375:
            int r3 = r3 + r15
            r7 = r3
        L_0x0377:
            int r8 = r0.f1123p
            int r8 = r8 + r3
            if (r7 >= r8) goto L_0x03a8
            byte[] r8 = r0.f1117i
            int r9 = r8.length
            if (r7 >= r9) goto L_0x03a8
            if (r7 >= r5) goto L_0x03a8
            byte r8 = r8[r7]
            r8 = r8 & 255(0xff, float:3.57E-43)
            int[] r9 = r0.f1109a
            r8 = r9[r8]
            if (r8 == 0) goto L_0x03a5
            int r9 = r8 >> 24
            r9 = r9 & 255(0xff, float:3.57E-43)
            int r24 = r24 + r9
            int r9 = r8 >> 16
            r9 = r9 & 255(0xff, float:3.57E-43)
            int r25 = r25 + r9
            int r9 = r8 >> 8
            r9 = r9 & 255(0xff, float:3.57E-43)
            int r26 = r26 + r9
            r8 = r8 & 255(0xff, float:3.57E-43)
            int r27 = r27 + r8
            int r28 = r28 + 1
        L_0x03a5:
            int r7 = r7 + 1
            goto L_0x0377
        L_0x03a8:
            if (r28 != 0) goto L_0x03ac
            r3 = 0
            goto L_0x03be
        L_0x03ac:
            int r24 = r24 / r28
            int r3 = r24 << 24
            int r25 = r25 / r28
            int r7 = r25 << 16
            r3 = r3 | r7
            int r26 = r26 / r28
            int r7 = r26 << 8
            r3 = r3 | r7
            int r27 = r27 / r28
            r3 = r3 | r27
        L_0x03be:
            if (r3 == 0) goto L_0x03c3
            r2[r6] = r3
            goto L_0x03ca
        L_0x03c3:
            if (r14 == 0) goto L_0x03ca
            if (r12 != 0) goto L_0x03ca
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r12 = r3
        L_0x03ca:
            int r15 = r15 + r4
            int r6 = r6 + 1
            r3 = r19
            r7 = r29
            r8 = r31
            r9 = r32
            goto L_0x0329
        L_0x03d7:
            r20 = r3
            r21 = r5
            r23 = r6
            r29 = r7
            r31 = r8
            r32 = r9
            r12 = r35
        L_0x03e5:
            int r13 = r13 + 1
            r3 = r18
            r15 = r20
            r5 = r21
            r6 = r23
            r7 = r29
            r8 = r31
            r9 = r32
            goto L_0x02a0
        L_0x03f7:
            r35 = r12
            java.lang.Boolean r2 = r0.f1126s
            if (r2 != 0) goto L_0x040b
            if (r35 != 0) goto L_0x0401
            r12 = 0
            goto L_0x0405
        L_0x0401:
            boolean r12 = r35.booleanValue()
        L_0x0405:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r12)
            r0.f1126s = r2
        L_0x040b:
            boolean r2 = r0.f1121n
            if (r2 == 0) goto L_0x042f
            int r1 = r1.f1091g
            if (r1 == 0) goto L_0x0416
            r2 = 1
            if (r1 != r2) goto L_0x042f
        L_0x0416:
            android.graphics.Bitmap r1 = r0.f1120m
            if (r1 != 0) goto L_0x0420
            android.graphics.Bitmap r1 = r33.a()
            r0.f1120m = r1
        L_0x0420:
            android.graphics.Bitmap r1 = r0.f1120m
            int r7 = r0.f1125r
            int r8 = r0.f1124q
            r3 = 0
            r5 = 0
            r6 = 0
            r2 = r22
            r4 = r7
            r1.setPixels(r2, r3, r4, r5, r6, r7, r8)
        L_0x042f:
            android.graphics.Bitmap r9 = r33.a()
            int r7 = r0.f1125r
            int r8 = r0.f1124q
            r3 = 0
            r5 = 0
            r6 = 0
            r1 = r9
            r2 = r22
            r4 = r7
            r1.setPixels(r2, r3, r4, r5, r6, r7, r8)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: F1.d.d(F1.a, F1.a):android.graphics.Bitmap");
    }
}
