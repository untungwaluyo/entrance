package K;

import A1.c;
import I.I;
import I.z;
import android.app.AppOpsManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import android.text.TextUtils;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import l1.C1393f;

public class e {

    /* renamed from: a  reason: collision with root package name */
    public static final Object f3267a = null;

    public static int a(Context context, String str) {
        boolean z9 = true;
        if (str != null) {
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
                return context.checkPermission(str, Process.myPid(), Process.myUid());
            }
            I i9 = new I(context);
            if (i6 >= 24) {
                z9 = z.a(i9.f2077a);
            } else {
                AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
                ApplicationInfo applicationInfo = context.getApplicationInfo();
                String packageName = context.getApplicationContext().getPackageName();
                int i10 = applicationInfo.uid;
                try {
                    Class<?> cls = Class.forName(AppOpsManager.class.getName());
                    Class cls2 = Integer.TYPE;
                    Method method = cls.getMethod("checkOpNoThrow", new Class[]{cls2, cls2, String.class});
                    Integer num = (Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class);
                    num.getClass();
                    if (((Integer) method.invoke(appOpsManager, new Object[]{num, Integer.valueOf(i10), packageName})).intValue() != 0) {
                        z9 = false;
                    }
                } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
                }
            }
            if (z9) {
                return 0;
            }
            return -1;
        }
        throw new NullPointerException("permission must be non-null");
    }

    public static Context b(Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            return b.a(context);
        }
        return null;
    }

    public static int c(Context context, int i6) {
        if (Build.VERSION.SDK_INT >= 23) {
            return a.c(context, i6);
        }
        return context.getResources().getColor(i6);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0046, code lost:
        if (r5.f3652c == r8.hashCode()) goto L_0x0048;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.content.res.ColorStateList d(android.content.Context r8, int r9) {
        /*
            android.content.res.Resources r0 = r8.getResources()
            android.content.res.Resources$Theme r8 = r8.getTheme()
            L.j r1 = new L.j
            r1.<init>(r0, r8)
            java.lang.Object r2 = L.l.f3657c
            monitor-enter(r2)
            java.util.WeakHashMap r3 = L.l.f3656b     // Catch:{ all -> 0x003c }
            java.lang.Object r3 = r3.get(r1)     // Catch:{ all -> 0x003c }
            android.util.SparseArray r3 = (android.util.SparseArray) r3     // Catch:{ all -> 0x003c }
            r4 = 0
            if (r3 == 0) goto L_0x004f
            int r5 = r3.size()     // Catch:{ all -> 0x003c }
            if (r5 <= 0) goto L_0x004f
            java.lang.Object r5 = r3.get(r9)     // Catch:{ all -> 0x003c }
            L.i r5 = (L.i) r5     // Catch:{ all -> 0x003c }
            if (r5 == 0) goto L_0x004f
            android.content.res.Configuration r6 = r5.f3651b     // Catch:{ all -> 0x003c }
            android.content.res.Configuration r7 = r0.getConfiguration()     // Catch:{ all -> 0x003c }
            boolean r6 = r6.equals(r7)     // Catch:{ all -> 0x003c }
            if (r6 == 0) goto L_0x004c
            if (r8 != 0) goto L_0x003e
            int r6 = r5.f3652c     // Catch:{ all -> 0x003c }
            if (r6 == 0) goto L_0x0048
            goto L_0x003e
        L_0x003c:
            r8 = move-exception
            goto L_0x0096
        L_0x003e:
            if (r8 == 0) goto L_0x004c
            int r6 = r5.f3652c     // Catch:{ all -> 0x003c }
            int r7 = r8.hashCode()     // Catch:{ all -> 0x003c }
            if (r6 != r7) goto L_0x004c
        L_0x0048:
            android.content.res.ColorStateList r3 = r5.f3650a     // Catch:{ all -> 0x003c }
            monitor-exit(r2)     // Catch:{ all -> 0x003c }
            goto L_0x0051
        L_0x004c:
            r3.remove(r9)     // Catch:{ all -> 0x003c }
        L_0x004f:
            monitor-exit(r2)     // Catch:{ all -> 0x003c }
            r3 = r4
        L_0x0051:
            if (r3 == 0) goto L_0x0054
            goto L_0x0095
        L_0x0054:
            java.lang.ThreadLocal r2 = L.l.f3655a
            java.lang.Object r3 = r2.get()
            android.util.TypedValue r3 = (android.util.TypedValue) r3
            if (r3 != 0) goto L_0x0066
            android.util.TypedValue r3 = new android.util.TypedValue
            r3.<init>()
            r2.set(r3)
        L_0x0066:
            r2 = 1
            r0.getValue(r9, r3, r2)
            int r2 = r3.type
            r3 = 28
            if (r2 < r3) goto L_0x0075
            r3 = 31
            if (r2 > r3) goto L_0x0075
            goto L_0x007f
        L_0x0075:
            android.content.res.XmlResourceParser r2 = r0.getXml(r9)
            android.content.res.ColorStateList r4 = L.c.a(r0, r2, r8)     // Catch:{ Exception -> 0x007e }
            goto L_0x007f
        L_0x007e:
        L_0x007f:
            if (r4 == 0) goto L_0x0086
            L.l.a(r1, r9, r4, r8)
            r3 = r4
            goto L_0x0095
        L_0x0086:
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 23
            if (r1 < r2) goto L_0x0091
            android.content.res.ColorStateList r3 = L.h.a(r0, r9, r8)
            goto L_0x0095
        L_0x0091:
            android.content.res.ColorStateList r3 = r0.getColorStateList(r9)
        L_0x0095:
            return r3
        L_0x0096:
            monitor-exit(r2)     // Catch:{ all -> 0x003c }
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: K.e.d(android.content.Context, int):android.content.res.ColorStateList");
    }

    public static Drawable e(Context context, int i6) {
        return context.getDrawable(i6);
    }

    @Deprecated
    public static File[] f(Context context) {
        return context.getExternalCacheDirs();
    }

    @Deprecated
    public static File[] g(Context context, String str) {
        return context.getExternalFilesDirs(str);
    }

    public static File h(Context context) {
        return context.getNoBackupFilesDir();
    }

    public static <T> T i(Context context, Class<T> cls) {
        if (Build.VERSION.SDK_INT >= 23) {
            return a.f(context, cls);
        }
        String j = j(context, cls);
        if (j != null) {
            return context.getSystemService(j);
        }
        return null;
    }

    public static String j(Context context, Class<?> cls) {
        if (Build.VERSION.SDK_INT >= 23) {
            return a.g(context, cls);
        }
        return (String) d.f3266a.get(cls);
    }

    public static String k(Context context) {
        String str = context.getApplicationContext().getPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
        if (C1393f.c(context, str) == 0) {
            return str;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            str = context.getOpPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
            if (C1393f.c(context, str) == 0) {
                return str;
            }
        }
        throw new RuntimeException(c.k("Permission ", str, " is required by your application to receive broadcasts, please add it to your manifest"));
    }

    public static Intent l(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i6) {
        return m(context, broadcastReceiver, intentFilter, (String) null, (Handler) null, i6);
    }

    public static Intent m(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i6) {
        int i9 = i6 & 1;
        if (i9 == 0 || (i6 & 4) == 0) {
            if (i9 != 0) {
                i6 |= 2;
            }
            int i10 = i6;
            int i11 = i10 & 2;
            if (i11 == 0 && (i10 & 4) == 0) {
                throw new IllegalArgumentException("One of either RECEIVER_EXPORTED or RECEIVER_NOT_EXPORTED is required");
            } else if (i11 == 0 || (i10 & 4) == 0) {
                int i12 = Build.VERSION.SDK_INT;
                if (i12 >= 33) {
                    return c.k(context, broadcastReceiver, intentFilter, str, handler, i10);
                }
                if (i12 >= 26) {
                    return c.j(context, broadcastReceiver, intentFilter, str, handler, i10);
                }
                if ((i10 & 4) == 0 || str != null) {
                    return context.registerReceiver(broadcastReceiver, intentFilter, str, handler);
                }
                return context.registerReceiver(broadcastReceiver, intentFilter, k(context), handler);
            } else {
                throw new IllegalArgumentException("Cannot specify both RECEIVER_EXPORTED and RECEIVER_NOT_EXPORTED");
            }
        } else {
            throw new IllegalArgumentException("Cannot specify both RECEIVER_VISIBLE_TO_INSTANT_APPS and RECEIVER_NOT_EXPORTED");
        }
    }

    public static boolean n(Context context, Intent[] intentArr, Bundle bundle) {
        context.startActivities(intentArr, bundle);
        return true;
    }

    @Deprecated
    public static void o(Context context, Intent intent, Bundle bundle) {
        context.startActivity(intent, bundle);
    }

    public static void p(Context context, Intent intent) {
        if (Build.VERSION.SDK_INT >= 26) {
            c.t(context, intent);
        } else {
            context.startService(intent);
        }
    }
}
