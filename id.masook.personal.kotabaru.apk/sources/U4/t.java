package U4;

public abstract class t {

    /* renamed from: a  reason: collision with root package name */
    public static final t f5624a;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v0, resolved type: U4.p} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v7, resolved type: U4.p} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: U4.r} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v9, resolved type: U4.q} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v10, resolved type: U4.p} */
    /* JADX WARNING: Multi-variable type inference failed */
    static {
        /*
            r0 = 2
            r1 = 0
            r2 = 1
            java.lang.String r3 = "newInstance"
            java.lang.Class<java.io.ObjectStreamClass> r4 = java.io.ObjectStreamClass.class
            java.lang.Class<java.lang.Class> r5 = java.lang.Class.class
            r6 = 0
            java.lang.String r7 = "sun.misc.Unsafe"
            java.lang.Class r7 = java.lang.Class.forName(r7)     // Catch:{ Exception -> 0x002d }
            java.lang.String r8 = "theUnsafe"
            java.lang.reflect.Field r8 = r7.getDeclaredField(r8)     // Catch:{ Exception -> 0x002d }
            r8.setAccessible(r2)     // Catch:{ Exception -> 0x002d }
            java.lang.Object r8 = r8.get(r6)     // Catch:{ Exception -> 0x002d }
            java.lang.String r9 = "allocateInstance"
            java.lang.Class[] r10 = new java.lang.Class[r2]     // Catch:{ Exception -> 0x002d }
            r10[r1] = r5     // Catch:{ Exception -> 0x002d }
            java.lang.reflect.Method r7 = r7.getMethod(r9, r10)     // Catch:{ Exception -> 0x002d }
            U4.p r9 = new U4.p     // Catch:{ Exception -> 0x002d }
            r9.<init>(r7, r8)     // Catch:{ Exception -> 0x002d }
            goto L_0x0079
        L_0x002d:
            java.lang.String r7 = "getConstructorId"
            java.lang.Class[] r8 = new java.lang.Class[r2]     // Catch:{ Exception -> 0x005f }
            r8[r1] = r5     // Catch:{ Exception -> 0x005f }
            java.lang.reflect.Method r7 = r4.getDeclaredMethod(r7, r8)     // Catch:{ Exception -> 0x005f }
            r7.setAccessible(r2)     // Catch:{ Exception -> 0x005f }
            java.lang.Object[] r8 = new java.lang.Object[r2]     // Catch:{ Exception -> 0x005f }
            java.lang.Class<java.lang.Object> r9 = java.lang.Object.class
            r8[r1] = r9     // Catch:{ Exception -> 0x005f }
            java.lang.Object r6 = r7.invoke(r6, r8)     // Catch:{ Exception -> 0x005f }
            java.lang.Integer r6 = (java.lang.Integer) r6     // Catch:{ Exception -> 0x005f }
            int r6 = r6.intValue()     // Catch:{ Exception -> 0x005f }
            java.lang.Class[] r7 = new java.lang.Class[r0]     // Catch:{ Exception -> 0x005f }
            r7[r1] = r5     // Catch:{ Exception -> 0x005f }
            java.lang.Class r8 = java.lang.Integer.TYPE     // Catch:{ Exception -> 0x005f }
            r7[r2] = r8     // Catch:{ Exception -> 0x005f }
            java.lang.reflect.Method r4 = r4.getDeclaredMethod(r3, r7)     // Catch:{ Exception -> 0x005f }
            r4.setAccessible(r2)     // Catch:{ Exception -> 0x005f }
            U4.q r9 = new U4.q     // Catch:{ Exception -> 0x005f }
            r9.<init>(r4, r6)     // Catch:{ Exception -> 0x005f }
            goto L_0x0079
        L_0x005f:
            java.lang.Class<java.io.ObjectInputStream> r4 = java.io.ObjectInputStream.class
            java.lang.Class[] r0 = new java.lang.Class[r0]     // Catch:{ Exception -> 0x0074 }
            r0[r1] = r5     // Catch:{ Exception -> 0x0074 }
            r0[r2] = r5     // Catch:{ Exception -> 0x0074 }
            java.lang.reflect.Method r0 = r4.getDeclaredMethod(r3, r0)     // Catch:{ Exception -> 0x0074 }
            r0.setAccessible(r2)     // Catch:{ Exception -> 0x0074 }
            U4.r r9 = new U4.r     // Catch:{ Exception -> 0x0074 }
            r9.<init>(r0)     // Catch:{ Exception -> 0x0074 }
            goto L_0x0079
        L_0x0074:
            U4.s r9 = new U4.s
            r9.<init>()
        L_0x0079:
            f5624a = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: U4.t.<clinit>():void");
    }

    public abstract Object a(Class cls);
}
