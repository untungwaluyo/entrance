package com.facetec.sdk;

import android.os.Process;
import com.facetec.sdk.et;
import java.lang.reflect.AccessibleObject;
import java.util.List;

public final class fl {

    /* renamed from: a  reason: collision with root package name */
    public static int f11340a;

    /* renamed from: d  reason: collision with root package name */
    public static int f11341d;

    public static abstract class a {

        /* renamed from: d  reason: collision with root package name */
        public static final a f11342d;

        /* JADX WARNING: Removed duplicated region for block: B:8:0x001f  */
        static {
            /*
                boolean r0 = com.facetec.sdk.fi.c()
                if (r0 == 0) goto L_0x001c
                java.lang.Class<java.lang.reflect.AccessibleObject> r0 = java.lang.reflect.AccessibleObject.class
                java.lang.String r1 = "canAccess"
                r2 = 1
                java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch:{ NoSuchMethodException -> 0x001c }
                java.lang.Class<java.lang.Object> r3 = java.lang.Object.class
                r4 = 0
                r2[r4] = r3     // Catch:{ NoSuchMethodException -> 0x001c }
                java.lang.reflect.Method r0 = r0.getDeclaredMethod(r1, r2)     // Catch:{ NoSuchMethodException -> 0x001c }
                com.facetec.sdk.fl$a$2 r1 = new com.facetec.sdk.fl$a$2     // Catch:{ NoSuchMethodException -> 0x001c }
                r1.<init>(r0)     // Catch:{ NoSuchMethodException -> 0x001c }
                goto L_0x001d
            L_0x001c:
                r1 = 0
            L_0x001d:
                if (r1 != 0) goto L_0x0024
                com.facetec.sdk.fl$a$1 r1 = new com.facetec.sdk.fl$a$1
                r1.<init>()
            L_0x0024:
                f11342d = r1
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fl.a.<clinit>():void");
        }

        private a() {
        }

        public abstract boolean b(AccessibleObject accessibleObject, Object obj);

        public /* synthetic */ a(byte b9) {
            this();
        }
    }

    private static boolean b(String str) {
        return str.startsWith("java.") || str.startsWith("javax.");
    }

    public static et.c c(List<et> list, Class<?> cls) {
        for (et e9 : list) {
            et.c e10 = e9.e(cls);
            if (e10 != et.c.INDECISIVE) {
                return e10;
            }
        }
        return et.c.ALLOW;
    }

    public static boolean e(Class<?> cls) {
        return b(cls.getName());
    }

    public static boolean b(AccessibleObject accessibleObject, Object obj) {
        return a.f11342d.b(accessibleObject, obj);
    }

    public static boolean e(String str) {
        return str.startsWith("android.") || str.startsWith("androidx.") || b(str);
    }

    public static int c() {
        int i6 = f11341d;
        int i9 = i6 % 5705027;
        f11341d = i6 + 1;
        if (i9 != 0) {
            return f11340a;
        }
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        f11340a = elapsedCpuTime;
        return elapsedCpuTime;
    }
}
