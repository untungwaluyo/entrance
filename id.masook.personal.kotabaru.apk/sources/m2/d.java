package M2;

import K.e;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.os.WorkSource;
import android.util.Log;
import java.lang.reflect.Method;

public abstract class d {

    /* renamed from: a  reason: collision with root package name */
    public static final Method f3923a;

    /* renamed from: b  reason: collision with root package name */
    public static final Method f3924b;

    /* renamed from: c  reason: collision with root package name */
    public static final Method f3925c;

    /* renamed from: d  reason: collision with root package name */
    public static final Method f3926d;

    /* renamed from: e  reason: collision with root package name */
    public static Boolean f3927e = null;

    static {
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Class<String> cls = String.class;
        Class<WorkSource> cls2 = WorkSource.class;
        Process.myUid();
        try {
            method = cls2.getMethod("add", new Class[]{Integer.TYPE});
        } catch (Exception unused) {
            method = null;
        }
        f3923a = method;
        try {
            method2 = cls2.getMethod("add", new Class[]{Integer.TYPE, cls});
        } catch (Exception unused2) {
            method2 = null;
        }
        f3924b = method2;
        try {
            method3 = cls2.getMethod("size", new Class[0]);
        } catch (Exception unused3) {
            method3 = null;
        }
        f3925c = method3;
        try {
            cls2.getMethod("get", new Class[]{Integer.TYPE});
        } catch (Exception unused4) {
        }
        try {
            cls2.getMethod("getName", new Class[]{Integer.TYPE});
        } catch (Exception unused5) {
        }
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                cls2.getMethod("createWorkChain", new Class[0]);
            } catch (Exception unused6) {
            }
        }
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                Class.forName("android.os.WorkSource$WorkChain").getMethod("addNode", new Class[]{Integer.TYPE, cls});
            } catch (Exception unused7) {
            }
        }
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                method4 = cls2.getMethod("isEmpty", new Class[0]);
                try {
                    method4.setAccessible(true);
                } catch (Exception unused8) {
                }
            } catch (Exception unused9) {
            }
            f3926d = method4;
        }
        method4 = null;
        f3926d = method4;
    }

    public static void a(WorkSource workSource, int i6, String str) {
        Method method = f3924b;
        if (method != null) {
            if (str == null) {
                str = "";
            }
            try {
                method.invoke(workSource, new Object[]{Integer.valueOf(i6), str});
            } catch (Exception e9) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e9);
            }
        } else {
            Method method2 = f3923a;
            if (method2 != null) {
                try {
                    method2.invoke(workSource, new Object[]{Integer.valueOf(i6)});
                } catch (Exception e10) {
                    Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e10);
                }
            }
        }
    }

    public static synchronized boolean b(Context context) {
        synchronized (d.class) {
            Boolean bool = f3927e;
            if (bool != null) {
                boolean booleanValue = bool.booleanValue();
                return booleanValue;
            }
            boolean z9 = false;
            if (context == null) {
                return false;
            }
            if (e.a(context, "android.permission.UPDATE_DEVICE_STATS") == 0) {
                z9 = true;
            }
            f3927e = Boolean.valueOf(z9);
            return z9;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0035 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0037 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean c(android.os.WorkSource r3) {
        /*
            r0 = 0
            java.lang.reflect.Method r1 = f3926d
            if (r1 == 0) goto L_0x0016
            java.lang.Object[] r2 = new java.lang.Object[r0]     // Catch:{ Exception -> 0x0015 }
            java.lang.Object r1 = r1.invoke(r3, r2)     // Catch:{ Exception -> 0x0015 }
            I2.D.g(r1)     // Catch:{ Exception -> 0x0015 }
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch:{ Exception -> 0x0015 }
            boolean r3 = r1.booleanValue()     // Catch:{ Exception -> 0x0015 }
            return r3
        L_0x0015:
        L_0x0016:
            java.lang.reflect.Method r1 = f3925c
            if (r1 == 0) goto L_0x0032
            java.lang.Object[] r2 = new java.lang.Object[r0]     // Catch:{ Exception -> 0x002a }
            java.lang.Object r3 = r1.invoke(r3, r2)     // Catch:{ Exception -> 0x002a }
            I2.D.g(r3)     // Catch:{ Exception -> 0x002a }
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch:{ Exception -> 0x002a }
            int r3 = r3.intValue()     // Catch:{ Exception -> 0x002a }
            goto L_0x0033
        L_0x002a:
            r3 = move-exception
            java.lang.String r1 = "WorkSourceUtil"
            java.lang.String r2 = "Unable to assign blame through WorkSource"
            android.util.Log.wtf(r1, r2, r3)
        L_0x0032:
            r3 = 0
        L_0x0033:
            if (r3 != 0) goto L_0x0037
            r3 = 1
            return r3
        L_0x0037:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: M2.d.c(android.os.WorkSource):boolean");
    }
}
