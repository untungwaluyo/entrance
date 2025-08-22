package M2;

import L1.d;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;

public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    public static final char[] f3913a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: b  reason: collision with root package name */
    public static final char[] f3914b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: c  reason: collision with root package name */
    public static Boolean f3915c;

    /* renamed from: d  reason: collision with root package name */
    public static Boolean f3916d;

    /* renamed from: e  reason: collision with root package name */
    public static Boolean f3917e;

    /* renamed from: f  reason: collision with root package name */
    public static Boolean f3918f;

    /* renamed from: g  reason: collision with root package name */
    public static String f3919g;

    /* renamed from: h  reason: collision with root package name */
    public static int f3920h;

    /* renamed from: i  reason: collision with root package name */
    public static Boolean f3921i;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: java.lang.String} */
    /* JADX WARNING: type inference failed for: r2v1 */
    /* JADX WARNING: type inference failed for: r2v3, types: [java.io.Closeable] */
    /* JADX WARNING: type inference failed for: r2v4 */
    /* JADX WARNING: type inference failed for: r2v5 */
    /* JADX WARNING: type inference failed for: r2v7 */
    /* JADX WARNING: type inference failed for: r2v8 */
    /* JADX WARNING: type inference failed for: r2v9 */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0068, code lost:
        if (r3 != null) goto L_0x004e;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0063 A[SYNTHETIC, Splitter:B:30:0x0063] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String a() {
        /*
            java.lang.String r0 = "/proc/"
            java.lang.String r1 = f3919g
            if (r1 != 0) goto L_0x006d
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 28
            if (r1 < r2) goto L_0x0013
            java.lang.String r0 = android.app.Application.getProcessName()
            f3919g = r0
            goto L_0x006d
        L_0x0013:
            int r1 = f3920h
            if (r1 != 0) goto L_0x001d
            int r1 = android.os.Process.myPid()
            f3920h = r1
        L_0x001d:
            r2 = 0
            if (r1 > 0) goto L_0x0021
            goto L_0x006b
        L_0x0021:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x005a, all -> 0x0058 }
            r3.<init>(r0)     // Catch:{ IOException -> 0x005a, all -> 0x0058 }
            r3.append(r1)     // Catch:{ IOException -> 0x005a, all -> 0x0058 }
            java.lang.String r0 = "/cmdline"
            r3.append(r0)     // Catch:{ IOException -> 0x005a, all -> 0x0058 }
            java.lang.String r0 = r3.toString()     // Catch:{ IOException -> 0x005a, all -> 0x0058 }
            android.os.StrictMode$ThreadPolicy r1 = android.os.StrictMode.allowThreadDiskReads()     // Catch:{ IOException -> 0x005a, all -> 0x0058 }
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch:{ all -> 0x005c }
            java.io.FileReader r4 = new java.io.FileReader     // Catch:{ all -> 0x005c }
            r4.<init>(r0)     // Catch:{ all -> 0x005c }
            r3.<init>(r4)     // Catch:{ all -> 0x005c }
            android.os.StrictMode.setThreadPolicy(r1)     // Catch:{ IOException -> 0x005a, all -> 0x0058 }
            java.lang.String r0 = r3.readLine()     // Catch:{ IOException -> 0x0054, all -> 0x0052 }
            I2.D.g(r0)     // Catch:{ IOException -> 0x0054, all -> 0x0052 }
            java.lang.String r2 = r0.trim()     // Catch:{ IOException -> 0x0054, all -> 0x0052 }
        L_0x004e:
            r3.close()     // Catch:{ IOException -> 0x006b }
            goto L_0x006b
        L_0x0052:
            r0 = move-exception
            goto L_0x0056
        L_0x0054:
            goto L_0x0068
        L_0x0056:
            r2 = r3
            goto L_0x0061
        L_0x0058:
            r0 = move-exception
            goto L_0x0061
        L_0x005a:
            goto L_0x0067
        L_0x005c:
            r0 = move-exception
            android.os.StrictMode.setThreadPolicy(r1)     // Catch:{ IOException -> 0x005a, all -> 0x0058 }
            throw r0     // Catch:{ IOException -> 0x005a, all -> 0x0058 }
        L_0x0061:
            if (r2 == 0) goto L_0x0066
            r2.close()     // Catch:{ IOException -> 0x0066 }
        L_0x0066:
            throw r0
        L_0x0067:
            r3 = r2
        L_0x0068:
            if (r3 == 0) goto L_0x006b
            goto L_0x004e
        L_0x006b:
            f3919g = r2
        L_0x006d:
            java.lang.String r0 = f3919g
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: M2.b.a():java.lang.String");
    }

    public static boolean b() {
        if (Build.VERSION.SDK_INT >= 26) {
            return true;
        }
        return false;
    }

    public static boolean c(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f3915c == null) {
            f3915c = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        if (f3915c.booleanValue() && Build.VERSION.SDK_INT < 24) {
            return true;
        }
        if (f3916d == null) {
            f3916d = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        if (!f3916d.booleanValue()) {
            return false;
        }
        if (!b() || Build.VERSION.SDK_INT >= 30) {
            return true;
        }
        return false;
    }

    public static boolean d(Context context, String str, int i6) {
        d a3 = O2.b.a(context);
        a3.getClass();
        try {
            AppOpsManager appOpsManager = (AppOpsManager) a3.f3693a.getSystemService("appops");
            if (appOpsManager != null) {
                appOpsManager.checkPackage(i6, str);
                return true;
            }
            throw new NullPointerException("context.getSystemService(Context.APP_OPS_SERVICE) is null");
        } catch (SecurityException unused) {
            return false;
        }
    }
}
