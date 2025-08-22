package c1;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.k;
import w.C1807a;

/* renamed from: c1.j  reason: case insensitive filesystem */
public final class C0441j {
    /* JADX WARNING: type inference failed for: r0v2, types: [java.io.Serializable] */
    /* JADX WARNING: type inference failed for: r0v3, types: [java.lang.Double[], java.io.Serializable] */
    /* JADX WARNING: type inference failed for: r0v4, types: [java.lang.Float[], java.io.Serializable] */
    /* JADX WARNING: type inference failed for: r0v5, types: [java.lang.Long[], java.io.Serializable] */
    /* JADX WARNING: type inference failed for: r0v6, types: [java.lang.Integer[], java.io.Serializable] */
    /* JADX WARNING: type inference failed for: r0v7, types: [java.lang.Byte[], java.io.Serializable] */
    /* JADX WARNING: type inference failed for: r0v8, types: [java.lang.Boolean[], java.io.Serializable] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.io.Serializable a(java.io.DataInputStream r5, byte r6) {
        /*
            r0 = 0
            if (r6 != 0) goto L_0x0005
            goto L_0x0112
        L_0x0005:
            r1 = 1
            if (r6 != r1) goto L_0x0012
            boolean r5 = r5.readBoolean()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            goto L_0x0112
        L_0x0012:
            r1 = 2
            if (r6 != r1) goto L_0x001f
            byte r5 = r5.readByte()
            java.lang.Byte r0 = java.lang.Byte.valueOf(r5)
            goto L_0x0112
        L_0x001f:
            r1 = 3
            if (r6 != r1) goto L_0x002c
            int r5 = r5.readInt()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            goto L_0x0112
        L_0x002c:
            r1 = 4
            if (r6 != r1) goto L_0x0039
            long r5 = r5.readLong()
            java.lang.Long r0 = java.lang.Long.valueOf(r5)
            goto L_0x0112
        L_0x0039:
            r1 = 5
            if (r6 != r1) goto L_0x0046
            float r5 = r5.readFloat()
            java.lang.Float r0 = java.lang.Float.valueOf(r5)
            goto L_0x0112
        L_0x0046:
            r1 = 6
            if (r6 != r1) goto L_0x0053
            double r5 = r5.readDouble()
            java.lang.Double r0 = java.lang.Double.valueOf(r5)
            goto L_0x0112
        L_0x0053:
            r1 = 7
            if (r6 != r1) goto L_0x005c
            java.lang.String r0 = r5.readUTF()
            goto L_0x0112
        L_0x005c:
            r1 = 8
            r2 = 0
            if (r6 != r1) goto L_0x0076
            int r6 = r5.readInt()
            java.lang.Boolean[] r0 = new java.lang.Boolean[r6]
        L_0x0067:
            if (r2 >= r6) goto L_0x0112
            boolean r1 = r5.readBoolean()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0[r2] = r1
            int r2 = r2 + 1
            goto L_0x0067
        L_0x0076:
            r1 = 9
            if (r6 != r1) goto L_0x008f
            int r6 = r5.readInt()
            java.lang.Byte[] r0 = new java.lang.Byte[r6]
        L_0x0080:
            if (r2 >= r6) goto L_0x0112
            byte r1 = r5.readByte()
            java.lang.Byte r1 = java.lang.Byte.valueOf(r1)
            r0[r2] = r1
            int r2 = r2 + 1
            goto L_0x0080
        L_0x008f:
            r1 = 10
            if (r6 != r1) goto L_0x00a8
            int r6 = r5.readInt()
            java.lang.Integer[] r0 = new java.lang.Integer[r6]
        L_0x0099:
            if (r2 >= r6) goto L_0x0112
            int r1 = r5.readInt()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0[r2] = r1
            int r2 = r2 + 1
            goto L_0x0099
        L_0x00a8:
            r1 = 11
            if (r6 != r1) goto L_0x00c1
            int r6 = r5.readInt()
            java.lang.Long[] r0 = new java.lang.Long[r6]
        L_0x00b2:
            if (r2 >= r6) goto L_0x0112
            long r3 = r5.readLong()
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            r0[r2] = r1
            int r2 = r2 + 1
            goto L_0x00b2
        L_0x00c1:
            r1 = 12
            if (r6 != r1) goto L_0x00da
            int r6 = r5.readInt()
            java.lang.Float[] r0 = new java.lang.Float[r6]
        L_0x00cb:
            if (r2 >= r6) goto L_0x0112
            float r1 = r5.readFloat()
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r0[r2] = r1
            int r2 = r2 + 1
            goto L_0x00cb
        L_0x00da:
            r1 = 13
            if (r6 != r1) goto L_0x00f3
            int r6 = r5.readInt()
            java.lang.Double[] r0 = new java.lang.Double[r6]
        L_0x00e4:
            if (r2 >= r6) goto L_0x0112
            double r3 = r5.readDouble()
            java.lang.Double r1 = java.lang.Double.valueOf(r3)
            r0[r2] = r1
            int r2 = r2 + 1
            goto L_0x00e4
        L_0x00f3:
            r1 = 14
            if (r6 != r1) goto L_0x0113
            int r6 = r5.readInt()
            java.lang.String[] r1 = new java.lang.String[r6]
        L_0x00fd:
            if (r2 >= r6) goto L_0x0111
            java.lang.String r3 = r5.readUTF()
            java.lang.String r4 = "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d"
            boolean r4 = kotlin.jvm.internal.k.a(r3, r4)
            if (r4 == 0) goto L_0x010c
            r3 = r0
        L_0x010c:
            r1[r2] = r3
            int r2 = r2 + 1
            goto L_0x00fd
        L_0x0111:
            r0 = r1
        L_0x0112:
            return r0
        L_0x0113:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "Unsupported type "
            java.lang.String r6 = kotlin.jvm.internal.j.e(r6, r0)
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: c1.C0441j.a(java.io.DataInputStream, byte):java.io.Serializable");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v2, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v6, resolved type: java.lang.Double} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v9, resolved type: java.lang.Float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v12, resolved type: java.lang.Long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v15, resolved type: java.lang.Integer} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v18, resolved type: java.lang.Byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v21, resolved type: java.lang.Boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v24, resolved type: java.lang.String} */
    /* JADX WARNING: type inference failed for: r14v0 */
    /* JADX WARNING: type inference failed for: r14v25 */
    /* JADX WARNING: type inference failed for: r14v26 */
    /* JADX WARNING: type inference failed for: r14v27 */
    /* JADX WARNING: type inference failed for: r14v28 */
    /* JADX WARNING: type inference failed for: r14v29 */
    /* JADX WARNING: type inference failed for: r14v30 */
    /* JADX WARNING: type inference failed for: r14v31 */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void b(java.io.DataOutputStream r16, java.lang.String r17, java.lang.Object r18) {
        /*
            r0 = r16
            r1 = r18
            r2 = 0
            if (r1 != 0) goto L_0x000c
            r0.writeByte(r2)
            goto L_0x01b7
        L_0x000c:
            boolean r3 = r1 instanceof java.lang.Boolean
            if (r3 == 0) goto L_0x001f
            r2 = 1
            r0.writeByte(r2)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            r0.writeBoolean(r1)
            goto L_0x01b7
        L_0x001f:
            boolean r3 = r1 instanceof java.lang.Byte
            if (r3 == 0) goto L_0x0032
            r2 = 2
            r0.writeByte(r2)
            java.lang.Number r1 = (java.lang.Number) r1
            byte r1 = r1.byteValue()
            r0.writeByte(r1)
            goto L_0x01b7
        L_0x0032:
            boolean r3 = r1 instanceof java.lang.Integer
            if (r3 == 0) goto L_0x0045
            r2 = 3
            r0.writeByte(r2)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r0.writeInt(r1)
            goto L_0x01b7
        L_0x0045:
            boolean r3 = r1 instanceof java.lang.Long
            if (r3 == 0) goto L_0x0058
            r2 = 4
            r0.writeByte(r2)
            java.lang.Number r1 = (java.lang.Number) r1
            long r1 = r1.longValue()
            r0.writeLong(r1)
            goto L_0x01b7
        L_0x0058:
            boolean r3 = r1 instanceof java.lang.Float
            if (r3 == 0) goto L_0x006b
            r2 = 5
            r0.writeByte(r2)
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            r0.writeFloat(r1)
            goto L_0x01b7
        L_0x006b:
            boolean r3 = r1 instanceof java.lang.Double
            if (r3 == 0) goto L_0x007e
            r2 = 6
            r0.writeByte(r2)
            java.lang.Number r1 = (java.lang.Number) r1
            double r1 = r1.doubleValue()
            r0.writeDouble(r1)
            goto L_0x01b7
        L_0x007e:
            boolean r3 = r1 instanceof java.lang.String
            if (r3 == 0) goto L_0x008d
            r2 = 7
            r0.writeByte(r2)
            java.lang.String r1 = (java.lang.String) r1
            r0.writeUTF(r1)
            goto L_0x01b7
        L_0x008d:
            boolean r3 = r1 instanceof java.lang.Object[]
            java.lang.String r4 = "Unsupported value type "
            if (r3 == 0) goto L_0x01d9
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            java.lang.Class r3 = r1.getClass()
            kotlin.jvm.internal.d r3 = kotlin.jvm.internal.u.a(r3)
            java.lang.Class<java.lang.Boolean[]> r5 = java.lang.Boolean[].class
            kotlin.jvm.internal.d r5 = kotlin.jvm.internal.u.a(r5)
            boolean r5 = r3.equals(r5)
            r6 = 14
            r7 = 13
            r8 = 12
            r9 = 11
            r10 = 10
            r11 = 9
            r12 = 8
            if (r5 == 0) goto L_0x00ba
            r3 = 8
            goto L_0x0113
        L_0x00ba:
            java.lang.Class<java.lang.Byte[]> r5 = java.lang.Byte[].class
            kotlin.jvm.internal.d r5 = kotlin.jvm.internal.u.a(r5)
            boolean r5 = r3.equals(r5)
            if (r5 == 0) goto L_0x00c9
            r3 = 9
            goto L_0x0113
        L_0x00c9:
            java.lang.Class<java.lang.Integer[]> r5 = java.lang.Integer[].class
            kotlin.jvm.internal.d r5 = kotlin.jvm.internal.u.a(r5)
            boolean r5 = r3.equals(r5)
            if (r5 == 0) goto L_0x00d8
            r3 = 10
            goto L_0x0113
        L_0x00d8:
            java.lang.Class<java.lang.Long[]> r5 = java.lang.Long[].class
            kotlin.jvm.internal.d r5 = kotlin.jvm.internal.u.a(r5)
            boolean r5 = r3.equals(r5)
            if (r5 == 0) goto L_0x00e7
            r3 = 11
            goto L_0x0113
        L_0x00e7:
            java.lang.Class<java.lang.Float[]> r5 = java.lang.Float[].class
            kotlin.jvm.internal.d r5 = kotlin.jvm.internal.u.a(r5)
            boolean r5 = r3.equals(r5)
            if (r5 == 0) goto L_0x00f6
            r3 = 12
            goto L_0x0113
        L_0x00f6:
            java.lang.Class<java.lang.Double[]> r5 = java.lang.Double[].class
            kotlin.jvm.internal.d r5 = kotlin.jvm.internal.u.a(r5)
            boolean r5 = r3.equals(r5)
            if (r5 == 0) goto L_0x0105
            r3 = 13
            goto L_0x0113
        L_0x0105:
            java.lang.Class<java.lang.String[]> r5 = java.lang.String[].class
            kotlin.jvm.internal.d r5 = kotlin.jvm.internal.u.a(r5)
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L_0x01bb
            r3 = 14
        L_0x0113:
            r0.writeByte(r3)
            int r4 = r1.length
            r0.writeInt(r4)
            int r4 = r1.length
            r5 = 0
        L_0x011c:
            if (r5 >= r4) goto L_0x01b7
            r13 = r1[r5]
            r14 = 0
            if (r3 != r12) goto L_0x0137
            boolean r15 = r13 instanceof java.lang.Boolean
            if (r15 == 0) goto L_0x012a
            r14 = r13
            java.lang.Boolean r14 = (java.lang.Boolean) r14
        L_0x012a:
            if (r14 == 0) goto L_0x0131
            boolean r13 = r14.booleanValue()
            goto L_0x0132
        L_0x0131:
            r13 = 0
        L_0x0132:
            r0.writeBoolean(r13)
            goto L_0x01b3
        L_0x0137:
            if (r3 != r11) goto L_0x014d
            boolean r15 = r13 instanceof java.lang.Byte
            if (r15 == 0) goto L_0x0140
            r14 = r13
            java.lang.Byte r14 = (java.lang.Byte) r14
        L_0x0140:
            if (r14 == 0) goto L_0x0147
            byte r13 = r14.byteValue()
            goto L_0x0148
        L_0x0147:
            r13 = 0
        L_0x0148:
            r0.writeByte(r13)
            goto L_0x01b3
        L_0x014d:
            if (r3 != r10) goto L_0x0162
            boolean r15 = r13 instanceof java.lang.Integer
            if (r15 == 0) goto L_0x0156
            r14 = r13
            java.lang.Integer r14 = (java.lang.Integer) r14
        L_0x0156:
            if (r14 == 0) goto L_0x015d
            int r13 = r14.intValue()
            goto L_0x015e
        L_0x015d:
            r13 = 0
        L_0x015e:
            r0.writeInt(r13)
            goto L_0x01b3
        L_0x0162:
            if (r3 != r9) goto L_0x0178
            boolean r15 = r13 instanceof java.lang.Long
            if (r15 == 0) goto L_0x016b
            r14 = r13
            java.lang.Long r14 = (java.lang.Long) r14
        L_0x016b:
            if (r14 == 0) goto L_0x0172
            long r13 = r14.longValue()
            goto L_0x0174
        L_0x0172:
            r13 = 0
        L_0x0174:
            r0.writeLong(r13)
            goto L_0x01b3
        L_0x0178:
            if (r3 != r8) goto L_0x018d
            boolean r15 = r13 instanceof java.lang.Float
            if (r15 == 0) goto L_0x0181
            r14 = r13
            java.lang.Float r14 = (java.lang.Float) r14
        L_0x0181:
            if (r14 == 0) goto L_0x0188
            float r13 = r14.floatValue()
            goto L_0x0189
        L_0x0188:
            r13 = 0
        L_0x0189:
            r0.writeFloat(r13)
            goto L_0x01b3
        L_0x018d:
            if (r3 != r7) goto L_0x01a3
            boolean r15 = r13 instanceof java.lang.Double
            if (r15 == 0) goto L_0x0196
            r14 = r13
            java.lang.Double r14 = (java.lang.Double) r14
        L_0x0196:
            if (r14 == 0) goto L_0x019d
            double r13 = r14.doubleValue()
            goto L_0x019f
        L_0x019d:
            r13 = 0
        L_0x019f:
            r0.writeDouble(r13)
            goto L_0x01b3
        L_0x01a3:
            if (r3 != r6) goto L_0x01b3
            boolean r15 = r13 instanceof java.lang.String
            if (r15 == 0) goto L_0x01ac
            r14 = r13
            java.lang.String r14 = (java.lang.String) r14
        L_0x01ac:
            if (r14 != 0) goto L_0x01b0
            java.lang.String r14 = "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d"
        L_0x01b0:
            r0.writeUTF(r14)
        L_0x01b3:
            int r5 = r5 + 1
            goto L_0x011c
        L_0x01b7:
            r16.writeUTF(r17)
            return
        L_0x01bb:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r4)
            java.lang.Class r1 = r1.getClass()
            kotlin.jvm.internal.d r1 = kotlin.jvm.internal.u.a(r1)
            java.lang.String r1 = r1.c()
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
        L_0x01d9:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r4)
            java.lang.Class r1 = r18.getClass()
            kotlin.jvm.internal.d r1 = kotlin.jvm.internal.u.a(r1)
            java.lang.String r1 = r1.d()
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: c1.C0441j.b(java.io.DataOutputStream, java.lang.String, java.lang.Object):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x005f, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        w.C1807a.d(r9, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0063, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00ba, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:?, code lost:
        w.C1807a.d(r9, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00be, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final c1.C0443l fromByteArray(byte[] r9) {
        /*
            r8 = this;
            r0 = 1
            java.lang.String r1 = "bytes"
            kotlin.jvm.internal.k.f(r9, r1)
            int r1 = r9.length
            r2 = 10240(0x2800, float:1.4349E-41)
            if (r1 > r2) goto L_0x00d8
            int r1 = r9.length
            if (r1 != 0) goto L_0x0011
            c1.l r9 = c1.C0443l.f9036c
            return r9
        L_0x0011:
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch:{ IOException -> 0x00c9, ClassNotFoundException -> 0x00bf }
            r2.<init>(r9)     // Catch:{ IOException -> 0x00c9, ClassNotFoundException -> 0x00bf }
            r9 = 2
            byte[] r9 = new byte[r9]     // Catch:{ IOException -> 0x00c9, ClassNotFoundException -> 0x00bf }
            r2.read(r9)     // Catch:{ IOException -> 0x00c9, ClassNotFoundException -> 0x00bf }
            r3 = -21267(0xffffffffffffaced, float:NaN)
            byte r3 = (byte) r3     // Catch:{ IOException -> 0x00c9, ClassNotFoundException -> 0x00bf }
            r4 = 16777132(0xffffac, float:2.350977E-38)
            byte r4 = (byte) r4     // Catch:{ IOException -> 0x00c9, ClassNotFoundException -> 0x00bf }
            r5 = 0
            byte r6 = r9[r5]     // Catch:{ IOException -> 0x00c9, ClassNotFoundException -> 0x00bf }
            if (r6 != r4) goto L_0x0033
            byte r9 = r9[r0]     // Catch:{ IOException -> 0x00c9, ClassNotFoundException -> 0x00bf }
            if (r9 != r3) goto L_0x0033
            r9 = 1
            goto L_0x0034
        L_0x0033:
            r9 = 0
        L_0x0034:
            r2.reset()     // Catch:{ IOException -> 0x00c9, ClassNotFoundException -> 0x00bf }
            r3 = 0
            if (r9 == 0) goto L_0x0064
            java.io.ObjectInputStream r9 = new java.io.ObjectInputStream     // Catch:{ IOException -> 0x00c9, ClassNotFoundException -> 0x00bf }
            r9.<init>(r2)     // Catch:{ IOException -> 0x00c9, ClassNotFoundException -> 0x00bf }
            int r2 = r9.readInt()     // Catch:{ all -> 0x0057 }
        L_0x0043:
            if (r5 >= r2) goto L_0x0059
            java.lang.String r4 = r9.readUTF()     // Catch:{ all -> 0x0057 }
            java.lang.String r6 = "readUTF()"
            kotlin.jvm.internal.k.e(r4, r6)     // Catch:{ all -> 0x0057 }
            java.lang.Object r6 = r9.readObject()     // Catch:{ all -> 0x0057 }
            r1.put(r4, r6)     // Catch:{ all -> 0x0057 }
            int r5 = r5 + r0
            goto L_0x0043
        L_0x0057:
            r0 = move-exception
            goto L_0x005e
        L_0x0059:
            w.C1807a.d(r9, r3)     // Catch:{ IOException -> 0x00c9, ClassNotFoundException -> 0x00bf }
            goto L_0x00d2
        L_0x005e:
            throw r0     // Catch:{ all -> 0x005f }
        L_0x005f:
            r2 = move-exception
            w.C1807a.d(r9, r0)     // Catch:{ IOException -> 0x00c9, ClassNotFoundException -> 0x00bf }
            throw r2     // Catch:{ IOException -> 0x00c9, ClassNotFoundException -> 0x00bf }
        L_0x0064:
            java.io.DataInputStream r9 = new java.io.DataInputStream     // Catch:{ IOException -> 0x00c9, ClassNotFoundException -> 0x00bf }
            r9.<init>(r2)     // Catch:{ IOException -> 0x00c9, ClassNotFoundException -> 0x00bf }
            short r2 = r9.readShort()     // Catch:{ all -> 0x0093 }
            r4 = -21521(0xffffffffffffabef, float:NaN)
            if (r2 != r4) goto L_0x00a9
            short r2 = r9.readShort()     // Catch:{ all -> 0x0093 }
            if (r2 != r0) goto L_0x0099
            int r2 = r9.readInt()     // Catch:{ all -> 0x0093 }
        L_0x007b:
            if (r5 >= r2) goto L_0x0095
            byte r4 = r9.readByte()     // Catch:{ all -> 0x0093 }
            java.io.Serializable r4 = a(r9, r4)     // Catch:{ all -> 0x0093 }
            java.lang.String r6 = r9.readUTF()     // Catch:{ all -> 0x0093 }
            java.lang.String r7 = "key"
            kotlin.jvm.internal.k.e(r6, r7)     // Catch:{ all -> 0x0093 }
            r1.put(r6, r4)     // Catch:{ all -> 0x0093 }
            int r5 = r5 + r0
            goto L_0x007b
        L_0x0093:
            r0 = move-exception
            goto L_0x00b9
        L_0x0095:
            w.C1807a.d(r9, r3)     // Catch:{ IOException -> 0x00c9, ClassNotFoundException -> 0x00bf }
            goto L_0x00d2
        L_0x0099:
            java.lang.String r0 = "Unsupported version number: "
            java.lang.String r0 = kotlin.jvm.internal.j.e(r2, r0)     // Catch:{ all -> 0x0093 }
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0093 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x0093 }
            r2.<init>(r0)     // Catch:{ all -> 0x0093 }
            throw r2     // Catch:{ all -> 0x0093 }
        L_0x00a9:
            java.lang.String r0 = "Magic number doesn't match: "
            java.lang.String r0 = kotlin.jvm.internal.j.e(r2, r0)     // Catch:{ all -> 0x0093 }
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0093 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x0093 }
            r2.<init>(r0)     // Catch:{ all -> 0x0093 }
            throw r2     // Catch:{ all -> 0x0093 }
        L_0x00b9:
            throw r0     // Catch:{ all -> 0x00ba }
        L_0x00ba:
            r2 = move-exception
            w.C1807a.d(r9, r0)     // Catch:{ IOException -> 0x00c9, ClassNotFoundException -> 0x00bf }
            throw r2     // Catch:{ IOException -> 0x00c9, ClassNotFoundException -> 0x00bf }
        L_0x00bf:
            int r9 = c1.C0444m.f9038a
            c1.G r9 = c1.G.b()
            r9.getClass()
            goto L_0x00d2
        L_0x00c9:
            int r9 = c1.C0444m.f9038a
            c1.G r9 = c1.G.b()
            r9.getClass()
        L_0x00d2:
            c1.l r9 = new c1.l
            r9.<init>((java.util.LinkedHashMap) r1)
            return r9
        L_0x00d8:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "Data cannot occupy more than 10240 bytes when serialized"
            r9.<init>(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: c1.C0441j.fromByteArray(byte[]):c1.l");
    }

    public final byte[] toByteArrayInternalV1(C0443l lVar) {
        k.f(lVar, "data");
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            try {
                dataOutputStream.writeShort(-21521);
                dataOutputStream.writeShort(1);
                HashMap hashMap = lVar.f9037a;
                dataOutputStream.writeInt(hashMap.size());
                for (Map.Entry entry : hashMap.entrySet()) {
                    b(dataOutputStream, (String) entry.getKey(), entry.getValue());
                }
                dataOutputStream.flush();
                if (dataOutputStream.size() <= 10240) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    C1807a.d(dataOutputStream, (Throwable) null);
                    k.e(byteArray, "{\n                ByteAr…          }\n            }");
                    return byteArray;
                }
                throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
            } catch (Throwable th) {
                C1807a.d(dataOutputStream, th);
                throw th;
            }
        } catch (IOException unused) {
            int i6 = C0444m.f9038a;
            G.b().getClass();
            return new byte[0];
        }
    }
}
