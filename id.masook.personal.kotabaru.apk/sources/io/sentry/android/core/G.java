package io.sentry.android.core;

import J1.C;
import android.content.Context;
import android.content.Intent;
import io.sentry.C1245q;
import io.sentry.S1;
import io.sentry.m2;
import io.sentry.protocol.m;
import io.sentry.util.a;
import io.sentry.util.d;
import java.util.concurrent.locks.ReentrantLock;

public final class G {

    /* renamed from: i  reason: collision with root package name */
    public static volatile G f18276i;
    public static final a j = new ReentrantLock();

    /* renamed from: a  reason: collision with root package name */
    public final Context f18277a;

    /* renamed from: b  reason: collision with root package name */
    public final SentryAndroidOptions f18278b;

    /* renamed from: c  reason: collision with root package name */
    public final D f18279c;

    /* renamed from: d  reason: collision with root package name */
    public final Boolean f18280d;

    /* renamed from: e  reason: collision with root package name */
    public final B2.a f18281e;

    /* renamed from: f  reason: collision with root package name */
    public final C f18282f;

    /* renamed from: g  reason: collision with root package name */
    public final m f18283g;

    /* renamed from: h  reason: collision with root package name */
    public final Long f18284h;

    /* JADX WARNING: type inference failed for: r6v1, types: [java.lang.Object, io.sentry.protocol.m] */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x011a, code lost:
        if (r7 == null) goto L_0x011d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x011d, code lost:
        r0 = false;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:70:0x0111 */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x01a6  */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x01af  */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x01bd  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x01d1  */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x01de  */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x01e7  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x014e  */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:70:0x0111=Splitter:B:70:0x0111, B:65:0x0102=Splitter:B:65:0x0102} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public G(android.content.Context r17, io.sentry.android.core.SentryAndroidOptions r18) {
        /*
            r16 = this;
            r1 = r16
            r2 = r17
            r3 = 0
            r4 = 1
            r16.<init>()
            r1.f18277a = r2
            r5 = r18
            r1.f18278b = r5
            io.sentry.android.core.D r0 = new io.sentry.android.core.D
            io.sentry.ILogger r6 = r18.getLogger()
            r0.<init>((io.sentry.ILogger) r6)
            r1.f18279c = r0
            io.sentry.android.core.internal.util.e r0 = io.sentry.android.core.internal.util.e.f18508c
            r0.a()
            io.sentry.protocol.m r6 = new io.sentry.protocol.m
            r6.<init>()
            java.lang.String r0 = "Android"
            r6.f19208a = r0
            java.lang.String r0 = android.os.Build.VERSION.RELEASE
            r6.f19209b = r0
            java.lang.String r0 = android.os.Build.DISPLAY
            r6.f19211d = r0
            io.sentry.ILogger r7 = r18.getLogger()
            io.sentry.util.d r0 = io.sentry.android.core.C.f18259a
            java.lang.String r0 = "os.version"
            java.lang.String r8 = java.lang.System.getProperty(r0)
            java.io.File r0 = new java.io.File
            java.lang.String r9 = "/proc/version"
            r0.<init>(r9)
            boolean r9 = r0.canRead()
            if (r9 != 0) goto L_0x004a
            goto L_0x0072
        L_0x004a:
            java.io.BufferedReader r9 = new java.io.BufferedReader     // Catch:{ IOException -> 0x005d }
            java.io.FileReader r10 = new java.io.FileReader     // Catch:{ IOException -> 0x005d }
            r10.<init>(r0)     // Catch:{ IOException -> 0x005d }
            r9.<init>(r10)     // Catch:{ IOException -> 0x005d }
            java.lang.String r0 = r9.readLine()     // Catch:{ all -> 0x005f }
            r9.close()     // Catch:{ IOException -> 0x005d }
            r8 = r0
            goto L_0x0072
        L_0x005d:
            r0 = move-exception
            goto L_0x006b
        L_0x005f:
            r0 = move-exception
            r10 = r0
            r9.close()     // Catch:{ all -> 0x0065 }
            goto L_0x006a
        L_0x0065:
            r0 = move-exception
            r9 = r0
            r10.addSuppressed(r9)     // Catch:{ IOException -> 0x005d }
        L_0x006a:
            throw r10     // Catch:{ IOException -> 0x005d }
        L_0x006b:
            io.sentry.S1 r9 = io.sentry.S1.ERROR
            java.lang.String r10 = "Exception while attempting to read kernel information"
            r7.q(r9, r10, r0)
        L_0x0072:
            if (r8 == 0) goto L_0x0076
            r6.f19212e = r8
        L_0x0076:
            boolean r0 = r18.isEnableRootCheck()
            if (r0 == 0) goto L_0x015e
            io.sentry.android.core.internal.util.i r9 = new io.sentry.android.core.internal.util.i
            io.sentry.android.core.D r0 = r1.f18279c
            io.sentry.ILogger r10 = r18.getLogger()
            android.content.Context r11 = r1.f18277a
            r9.<init>(r11, r10, r0)
            io.sentry.android.core.D r0 = r9.f18523b
            r0.getClass()
            java.lang.String r0 = android.os.Build.TAGS
            if (r0 == 0) goto L_0x009c
            java.lang.String r10 = "test-keys"
            boolean r0 = r0.contains(r10)
            if (r0 == 0) goto L_0x009c
            goto L_0x0150
        L_0x009c:
            java.lang.String[] r10 = r9.f18525d
            int r11 = r10.length
            r12 = 0
        L_0x00a0:
            io.sentry.ILogger r13 = r9.f18524c
            if (r12 >= r11) goto L_0x00c1
            r14 = r10[r12]
            java.io.File r0 = new java.io.File     // Catch:{ RuntimeException -> 0x00b3 }
            r0.<init>(r14)     // Catch:{ RuntimeException -> 0x00b3 }
            boolean r0 = r0.exists()     // Catch:{ RuntimeException -> 0x00b3 }
            if (r0 == 0) goto L_0x00bf
            goto L_0x0150
        L_0x00b3:
            r0 = move-exception
            io.sentry.S1 r15 = io.sentry.S1.ERROR
            java.lang.String r8 = "Error when trying to check if root file %s exists."
            java.lang.Object[] r7 = new java.lang.Object[r4]
            r7[r3] = r14
            r13.m(r15, r0, r8, r7)
        L_0x00bf:
            int r12 = r12 + r4
            goto L_0x00a0
        L_0x00c1:
            java.lang.String r0 = "/system/xbin/which"
            java.lang.String r7 = "su"
            java.lang.String[] r0 = new java.lang.String[]{r0, r7}
            java.lang.Runtime r7 = r9.f18527f     // Catch:{ IOException -> 0x0100, all -> 0x00fd }
            java.lang.Process r7 = r7.exec(r0)     // Catch:{ IOException -> 0x0100, all -> 0x00fd }
            java.io.BufferedReader r8 = new java.io.BufferedReader     // Catch:{ IOException -> 0x0111, all -> 0x00ef }
            java.io.InputStreamReader r0 = new java.io.InputStreamReader     // Catch:{ IOException -> 0x0111, all -> 0x00ef }
            java.io.InputStream r10 = r7.getInputStream()     // Catch:{ IOException -> 0x0111, all -> 0x00ef }
            java.nio.charset.Charset r11 = io.sentry.android.core.internal.util.i.f18521g     // Catch:{ IOException -> 0x0111, all -> 0x00ef }
            r0.<init>(r10, r11)     // Catch:{ IOException -> 0x0111, all -> 0x00ef }
            r8.<init>(r0)     // Catch:{ IOException -> 0x0111, all -> 0x00ef }
            java.lang.String r0 = r8.readLine()     // Catch:{ all -> 0x00f1 }
            if (r0 == 0) goto L_0x00e7
            r0 = 1
            goto L_0x00e8
        L_0x00e7:
            r0 = 0
        L_0x00e8:
            r8.close()     // Catch:{ IOException -> 0x0111, all -> 0x00ef }
            r7.destroy()
            goto L_0x011e
        L_0x00ef:
            r0 = move-exception
            goto L_0x0102
        L_0x00f1:
            r0 = move-exception
            r10 = r0
            r8.close()     // Catch:{ all -> 0x00f7 }
            goto L_0x00fc
        L_0x00f7:
            r0 = move-exception
            r8 = r0
            r10.addSuppressed(r8)     // Catch:{ IOException -> 0x0111, all -> 0x00ef }
        L_0x00fc:
            throw r10     // Catch:{ IOException -> 0x0111, all -> 0x00ef }
        L_0x00fd:
            r0 = move-exception
            r7 = 0
            goto L_0x0102
        L_0x0100:
            r7 = 0
            goto L_0x0111
        L_0x0102:
            io.sentry.S1 r8 = io.sentry.S1.DEBUG     // Catch:{ all -> 0x010f }
            java.lang.String r10 = "Error when trying to check if SU exists."
            r13.q(r8, r10, r0)     // Catch:{ all -> 0x010f }
            if (r7 == 0) goto L_0x011d
        L_0x010b:
            r7.destroy()
            goto L_0x011d
        L_0x010f:
            r0 = move-exception
            goto L_0x0158
        L_0x0111:
            io.sentry.S1 r0 = io.sentry.S1.DEBUG     // Catch:{ all -> 0x010f }
            java.lang.String r8 = "SU isn't found on this Device."
            java.lang.Object[] r10 = new java.lang.Object[r3]     // Catch:{ all -> 0x010f }
            r13.h(r0, r8, r10)     // Catch:{ all -> 0x010f }
            if (r7 == 0) goto L_0x011d
            goto L_0x010b
        L_0x011d:
            r0 = 0
        L_0x011e:
            if (r0 != 0) goto L_0x0150
            java.lang.String r0 = "The ILogger object is required."
            k4.u0.y(r13, r0)
            android.content.Context r0 = r9.f18522a
            android.content.pm.PackageManager r0 = r0.getPackageManager()
            if (r0 == 0) goto L_0x014a
            java.lang.String[] r7 = r9.f18526e
            int r8 = r7.length
            r9 = 0
        L_0x0131:
            if (r9 >= r8) goto L_0x014a
            r10 = r7[r9]
            int r11 = android.os.Build.VERSION.SDK_INT     // Catch:{ NameNotFoundException -> 0x0148 }
            r12 = 33
            if (r11 < r12) goto L_0x0143
            android.content.pm.PackageManager$PackageInfoFlags r11 = android.content.pm.PackageManager.PackageInfoFlags.of(0)     // Catch:{ NameNotFoundException -> 0x0148 }
            r0.getPackageInfo(r10, r11)     // Catch:{ NameNotFoundException -> 0x0148 }
            goto L_0x0146
        L_0x0143:
            r0.getPackageInfo(r10, r3)     // Catch:{ NameNotFoundException -> 0x0148 }
        L_0x0146:
            r0 = 1
            goto L_0x014b
        L_0x0148:
            int r9 = r9 + r4
            goto L_0x0131
        L_0x014a:
            r0 = 0
        L_0x014b:
            if (r0 == 0) goto L_0x014e
            goto L_0x0150
        L_0x014e:
            r0 = 0
            goto L_0x0151
        L_0x0150:
            r0 = 1
        L_0x0151:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r6.f19213f = r0
            goto L_0x015e
        L_0x0158:
            if (r7 == 0) goto L_0x015d
            r7.destroy()
        L_0x015d:
            throw r0
        L_0x015e:
            r1.f18283g = r6
            io.sentry.android.core.D r0 = r1.f18279c
            java.lang.Boolean r0 = r0.b()
            r1.f18280d = r0
            io.sentry.ILogger r0 = r18.getLogger()
            io.sentry.android.core.D r6 = r1.f18279c
            android.content.pm.PackageInfo r6 = io.sentry.android.core.C.c(r2, r6)     // Catch:{ IllegalArgumentException -> 0x018c }
            android.content.pm.PackageManager r7 = r17.getPackageManager()     // Catch:{ IllegalArgumentException -> 0x018c }
            if (r6 == 0) goto L_0x0198
            if (r7 == 0) goto L_0x0198
            java.lang.String r6 = r6.packageName     // Catch:{ IllegalArgumentException -> 0x018c }
            java.lang.String r7 = r7.getInstallerPackageName(r6)     // Catch:{ IllegalArgumentException -> 0x018d }
            B2.a r8 = new B2.a     // Catch:{ IllegalArgumentException -> 0x018d }
            if (r7 != 0) goto L_0x0186
            r9 = 1
            goto L_0x0187
        L_0x0186:
            r9 = 0
        L_0x0187:
            r10 = 4
            r8.<init>((boolean) r9, (java.lang.String) r7, (int) r10)     // Catch:{ IllegalArgumentException -> 0x018d }
            goto L_0x0199
        L_0x018c:
            r6 = 0
        L_0x018d:
            io.sentry.S1 r7 = io.sentry.S1.DEBUG
            java.lang.String r8 = "%s package isn't installed."
            java.lang.Object[] r4 = new java.lang.Object[r4]
            r4[r3] = r6
            r0.h(r7, r8, r4)
        L_0x0198:
            r8 = 0
        L_0x0199:
            r1.f18281e = r8
            io.sentry.android.core.D r0 = r1.f18279c
            r0.getClass()
            int r4 = android.os.Build.VERSION.SDK_INT
            r6 = 33
            if (r4 < r6) goto L_0x01af
            F2.h r4 = io.sentry.android.core.C.f18263e
            java.lang.Object r4 = r4.c(r2)
            android.content.pm.ApplicationInfo r4 = (android.content.pm.ApplicationInfo) r4
            goto L_0x01b7
        L_0x01af:
            F2.h r4 = io.sentry.android.core.C.f18264f
            java.lang.Object r4 = r4.c(r2)
            android.content.pm.ApplicationInfo r4 = (android.content.pm.ApplicationInfo) r4
        L_0x01b7:
            android.content.pm.PackageInfo r0 = io.sentry.android.core.C.c(r2, r0)
            if (r0 == 0) goto L_0x01d1
            java.lang.String[] r0 = r0.splitNames
            if (r4 == 0) goto L_0x01cb
            android.os.Bundle r4 = r4.metaData
            if (r4 == 0) goto L_0x01cb
            java.lang.String r3 = "com.android.vending.splits.required"
            boolean r3 = r4.getBoolean(r3)
        L_0x01cb:
            J1.C r4 = new J1.C
            r4.<init>((boolean) r3, (java.lang.String[]) r0)
            goto L_0x01d2
        L_0x01d1:
            r4 = 0
        L_0x01d2:
            r1.f18282f = r4
            io.sentry.ILogger r0 = r18.getLogger()
            android.app.ActivityManager$MemoryInfo r0 = io.sentry.android.core.C.b(r2, r0)
            if (r0 == 0) goto L_0x01e7
            long r2 = r0.totalMem
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            r1.f18284h = r0
            goto L_0x01ea
        L_0x01e7:
            r2 = 0
            r1.f18284h = r2
        L_0x01ea:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.G.<init>(android.content.Context, io.sentry.android.core.SentryAndroidOptions):void");
    }

    public static Float b(Intent intent, m2 m2Var) {
        try {
            int intExtra = intent.getIntExtra("level", -1);
            int intExtra2 = intent.getIntExtra("scale", -1);
            if (intExtra != -1) {
                if (intExtra2 != -1) {
                    return Float.valueOf((((float) intExtra) / ((float) intExtra2)) * 100.0f);
                }
            }
            return null;
        } catch (Throwable th) {
            m2Var.getLogger().q(S1.ERROR, "Error getting device battery level.", th);
            return null;
        }
    }

    public static G c(Context context, SentryAndroidOptions sentryAndroidOptions) {
        if (f18276i == null) {
            C1245q a3 = j.a();
            try {
                if (f18276i == null) {
                    d dVar = C.f18259a;
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        context = applicationContext;
                    }
                    f18276i = new G(context, sentryAndroidOptions);
                }
                a3.close();
            } catch (Throwable th) {
                th.addSuppressed(th);
            }
        }
        return f18276i;
        throw th;
    }

    public static Boolean d(Intent intent, m2 m2Var) {
        try {
            int intExtra = intent.getIntExtra("plugged", -1);
            boolean z9 = true;
            if (intExtra != 1) {
                if (intExtra != 2) {
                    z9 = false;
                }
            }
            return Boolean.valueOf(z9);
        } catch (Throwable th) {
            m2Var.getLogger().q(S1.ERROR, "Error getting device charging state.", th);
            return null;
        }
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [io.sentry.protocol.f, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x0243 A[Catch:{ all -> 0x0284 }] */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x026a A[Catch:{ all -> 0x0284 }] */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x027a A[Catch:{ all -> 0x0284 }] */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x0294 A[SYNTHETIC, Splitter:B:123:0x0294] */
    /* JADX WARNING: Removed duplicated region for block: B:135:0x02d3  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00ae  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00f3  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0120 A[SYNTHETIC, Splitter:B:45:0x0120] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x013c  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x014e  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0181  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0186  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x018c  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x01cb  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x01d2  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x01f8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final io.sentry.protocol.C1243f a(boolean r13, boolean r14) {
        /*
            r12 = this;
            android.content.Context r0 = r12.f18277a
            io.sentry.protocol.f r1 = new io.sentry.protocol.f
            r1.<init>()
            java.lang.String r2 = android.os.Build.MANUFACTURER
            r1.f19147b = r2
            java.lang.String r2 = android.os.Build.BRAND
            r1.f19148c = r2
            io.sentry.android.core.SentryAndroidOptions r2 = r12.f18278b
            io.sentry.ILogger r3 = r2.getLogger()
            java.lang.String r3 = io.sentry.android.core.C.a(r3)
            r1.f19149d = r3
            java.lang.String r3 = android.os.Build.MODEL
            r1.f19150e = r3
            java.lang.String r3 = android.os.Build.ID
            r1.f19151f = r3
            java.lang.String[] r3 = android.os.Build.SUPPORTED_ABIS
            r1.f19152g = r3
            io.sentry.android.core.D r3 = r12.f18279c
            r3.getClass()
            int r3 = android.os.Build.VERSION.SDK_INT
            r4 = 31
            if (r3 < r4) goto L_0x0050
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = android.os.Build.SOC_MANUFACTURER
            r3.append(r4)
            java.lang.String r4 = " "
            r3.append(r4)
            java.lang.String r4 = android.os.Build.SOC_MODEL
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r1.f19144H = r3
        L_0x0050:
            r3 = 2
            r4 = 1
            r5 = 0
            r6 = 0
            android.content.res.Resources r7 = r0.getResources()     // Catch:{ all -> 0x0081 }
            android.content.res.Configuration r7 = r7.getConfiguration()     // Catch:{ all -> 0x0081 }
            int r7 = r7.orientation     // Catch:{ all -> 0x0081 }
            if (r7 == r4) goto L_0x0069
            if (r7 == r3) goto L_0x0064
            r7 = r5
            goto L_0x006b
        L_0x0064:
            io.sentry.protocol.e r7 = io.sentry.protocol.C1242e.LANDSCAPE     // Catch:{ all -> 0x0067 }
            goto L_0x006b
        L_0x0067:
            r7 = move-exception
            goto L_0x007e
        L_0x0069:
            io.sentry.protocol.e r7 = io.sentry.protocol.C1242e.PORTRAIT     // Catch:{ all -> 0x0067 }
        L_0x006b:
            if (r7 != 0) goto L_0x008e
            io.sentry.ILogger r8 = r2.getLogger()     // Catch:{ all -> 0x007c }
            io.sentry.S1 r9 = io.sentry.S1.INFO     // Catch:{ all -> 0x007c }
            java.lang.String r10 = "No device orientation available (ORIENTATION_SQUARE|ORIENTATION_UNDEFINED)"
            java.lang.Object[] r11 = new java.lang.Object[r6]     // Catch:{ all -> 0x007c }
            r8.h(r9, r10, r11)     // Catch:{ all -> 0x007c }
            r7 = r5
            goto L_0x008e
        L_0x007c:
            r8 = move-exception
            goto L_0x0083
        L_0x007e:
            r8 = r7
        L_0x007f:
            r7 = r5
            goto L_0x0083
        L_0x0081:
            r8 = move-exception
            goto L_0x007f
        L_0x0083:
            io.sentry.ILogger r9 = r2.getLogger()
            io.sentry.S1 r10 = io.sentry.S1.ERROR
            java.lang.String r11 = "Error getting device orientation."
            r9.q(r10, r11, r8)
        L_0x008e:
            r1.f19155k = r7
            java.lang.Boolean r7 = r12.f18280d
            if (r7 == 0) goto L_0x0096
            r1.f19156l = r7
        L_0x0096:
            io.sentry.ILogger r7 = r2.getLogger()
            android.content.res.Resources r8 = r0.getResources()     // Catch:{ all -> 0x00a3 }
            android.util.DisplayMetrics r7 = r8.getDisplayMetrics()     // Catch:{ all -> 0x00a3 }
            goto L_0x00ac
        L_0x00a3:
            r8 = move-exception
            io.sentry.S1 r9 = io.sentry.S1.ERROR
            java.lang.String r10 = "Error getting DisplayMetrics."
            r7.q(r9, r10, r8)
            r7 = r5
        L_0x00ac:
            if (r7 == 0) goto L_0x00ce
            int r8 = r7.widthPixels
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r1.f19165u = r8
            int r8 = r7.heightPixels
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r1.f19166v = r8
            float r8 = r7.density
            java.lang.Float r8 = java.lang.Float.valueOf(r8)
            r1.f19167w = r8
            int r7 = r7.densityDpi
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r1.x = r7
        L_0x00ce:
            long r7 = java.lang.System.currentTimeMillis()     // Catch:{ IllegalArgumentException -> 0x00dc }
            long r9 = android.os.SystemClock.elapsedRealtime()     // Catch:{ IllegalArgumentException -> 0x00dc }
            long r7 = r7 - r9
            java.util.Date r7 = k4.u0.g(r7)     // Catch:{ IllegalArgumentException -> 0x00dc }
            goto L_0x00eb
        L_0x00dc:
            r7 = move-exception
            io.sentry.ILogger r8 = r2.getLogger()
            io.sentry.S1 r9 = io.sentry.S1.ERROR
            java.lang.Object[] r10 = new java.lang.Object[r6]
            java.lang.String r11 = "Error getting the device's boot time."
            r8.m(r9, r7, r11, r10)
            r7 = r5
        L_0x00eb:
            r1.f19168y = r7
            int r7 = android.os.Build.VERSION.SDK_INT
            r8 = 24
            if (r7 < r8) goto L_0x0112
            android.content.res.Resources r7 = r0.getResources()
            android.content.res.Configuration r7 = r7.getConfiguration()
            android.os.LocaleList r7 = r7.getLocales()
            boolean r8 = r7.isEmpty()
            if (r8 != 0) goto L_0x0112
            java.util.Locale r7 = r7.get(0)
            java.util.Calendar r7 = java.util.Calendar.getInstance(r7)
            java.util.TimeZone r7 = r7.getTimeZone()
            goto L_0x011a
        L_0x0112:
            java.util.Calendar r7 = java.util.Calendar.getInstance()
            java.util.TimeZone r7 = r7.getTimeZone()
        L_0x011a:
            r1.f19169z = r7
            java.lang.String r7 = r1.f19137A
            if (r7 != 0) goto L_0x0134
            java.lang.String r7 = io.sentry.android.core.L.a(r0)     // Catch:{ all -> 0x0125 }
            goto L_0x0132
        L_0x0125:
            r7 = move-exception
            io.sentry.ILogger r8 = r2.getLogger()
            io.sentry.S1 r9 = io.sentry.S1.ERROR
            java.lang.String r10 = "Error getting installationId."
            r8.q(r9, r10, r7)
            r7 = r5
        L_0x0132:
            r1.f19137A = r7
        L_0x0134:
            java.util.Locale r7 = java.util.Locale.getDefault()
            java.lang.String r8 = r1.f19138B
            if (r8 != 0) goto L_0x0142
            java.lang.String r7 = r7.toString()
            r1.f19138B = r7
        L_0x0142:
            io.sentry.android.core.internal.util.e r7 = io.sentry.android.core.internal.util.e.f18508c
            java.util.ArrayList r7 = r7.a()
            boolean r8 = r7.isEmpty()
            if (r8 != 0) goto L_0x0168
            java.lang.Object r8 = java.util.Collections.max(r7)
            java.lang.Integer r8 = (java.lang.Integer) r8
            double r8 = r8.doubleValue()
            java.lang.Double r8 = java.lang.Double.valueOf(r8)
            r1.f19142F = r8
            int r7 = r7.size()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r1.f19141E = r7
        L_0x0168:
            java.lang.Long r7 = r12.f18284h
            r1.f19157m = r7
            if (r13 == 0) goto L_0x02dd
            boolean r13 = r2.isCollectAdditionalContext()
            if (r13 == 0) goto L_0x02dd
            android.content.IntentFilter r13 = new android.content.IntentFilter
            java.lang.String r7 = "android.intent.action.BATTERY_CHANGED"
            r13.<init>(r7)
            int r7 = android.os.Build.VERSION.SDK_INT
            r8 = 33
            if (r7 < r8) goto L_0x0186
            android.content.Intent r13 = r0.registerReceiver(r5, r13, 4)
            goto L_0x018a
        L_0x0186:
            android.content.Intent r13 = r0.registerReceiver(r5, r13)
        L_0x018a:
            if (r13 == 0) goto L_0x01b9
            java.lang.Float r7 = b(r13, r2)
            r1.f19153h = r7
            java.lang.Boolean r7 = d(r13, r2)
            r1.f19154i = r7
            java.lang.String r7 = "temperature"
            r8 = -1
            int r13 = r13.getIntExtra(r7, r8)     // Catch:{ all -> 0x01aa }
            if (r13 == r8) goto L_0x01b6
            float r13 = (float) r13     // Catch:{ all -> 0x01aa }
            r7 = 1092616192(0x41200000, float:10.0)
            float r13 = r13 / r7
            java.lang.Float r13 = java.lang.Float.valueOf(r13)     // Catch:{ all -> 0x01aa }
            goto L_0x01b7
        L_0x01aa:
            r13 = move-exception
            io.sentry.ILogger r7 = r2.getLogger()
            io.sentry.S1 r8 = io.sentry.S1.ERROR
            java.lang.String r9 = "Error getting battery temperature."
            r7.q(r8, r9, r13)
        L_0x01b6:
            r13 = r5
        L_0x01b7:
            r1.f19140D = r13
        L_0x01b9:
            int[] r13 = io.sentry.android.core.F.f18275a
            io.sentry.M r7 = r2.getConnectionStatusProvider()
            io.sentry.K r7 = r7.a()
            int r7 = r7.ordinal()
            r13 = r13[r7]
            if (r13 == r4) goto L_0x01d2
            if (r13 == r3) goto L_0x01cf
            r13 = r5
            goto L_0x01d4
        L_0x01cf:
            java.lang.Boolean r13 = java.lang.Boolean.TRUE
            goto L_0x01d4
        L_0x01d2:
            java.lang.Boolean r13 = java.lang.Boolean.FALSE
        L_0x01d4:
            r1.j = r13
            io.sentry.ILogger r13 = r2.getLogger()
            android.app.ActivityManager$MemoryInfo r13 = io.sentry.android.core.C.b(r0, r13)
            if (r13 == 0) goto L_0x01f2
            if (r14 == 0) goto L_0x01f2
            long r3 = r13.availMem
            java.lang.Long r14 = java.lang.Long.valueOf(r3)
            r1.f19158n = r14
            boolean r13 = r13.lowMemory
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r13)
            r1.f19160p = r13
        L_0x01f2:
            java.io.File r13 = r0.getExternalFilesDir(r5)
            if (r13 == 0) goto L_0x023d
            android.os.StatFs r14 = new android.os.StatFs
            java.lang.String r3 = r13.getPath()
            r14.<init>(r3)
            long r3 = r14.getBlockSizeLong()     // Catch:{ all -> 0x0210 }
            long r7 = r14.getBlockCountLong()     // Catch:{ all -> 0x0210 }
            long r7 = r7 * r3
            java.lang.Long r3 = java.lang.Long.valueOf(r7)     // Catch:{ all -> 0x0210 }
            goto L_0x021d
        L_0x0210:
            r3 = move-exception
            io.sentry.ILogger r4 = r2.getLogger()
            io.sentry.S1 r7 = io.sentry.S1.ERROR
            java.lang.String r8 = "Error getting total internal storage amount."
            r4.q(r7, r8, r3)
            r3 = r5
        L_0x021d:
            r1.f19161q = r3
            long r3 = r14.getBlockSizeLong()     // Catch:{ all -> 0x022e }
            long r7 = r14.getAvailableBlocksLong()     // Catch:{ all -> 0x022e }
            long r7 = r7 * r3
            java.lang.Long r14 = java.lang.Long.valueOf(r7)     // Catch:{ all -> 0x022e }
            goto L_0x023b
        L_0x022e:
            r14 = move-exception
            io.sentry.ILogger r3 = r2.getLogger()
            io.sentry.S1 r4 = io.sentry.S1.ERROR
            java.lang.String r7 = "Error getting unused internal storage amount."
            r3.q(r4, r7, r14)
            r14 = r5
        L_0x023b:
            r1.f19162r = r14
        L_0x023d:
            java.io.File[] r14 = r0.getExternalFilesDirs(r5)     // Catch:{ all -> 0x0284 }
            if (r14 == 0) goto L_0x026a
            if (r13 == 0) goto L_0x024a
            java.lang.String r13 = r13.getAbsolutePath()     // Catch:{ all -> 0x0284 }
            goto L_0x024b
        L_0x024a:
            r13 = r5
        L_0x024b:
            int r0 = r14.length     // Catch:{ all -> 0x0284 }
            r3 = 0
        L_0x024d:
            if (r3 >= r0) goto L_0x0277
            r4 = r14[r3]     // Catch:{ all -> 0x0284 }
            if (r4 != 0) goto L_0x0254
            goto L_0x0267
        L_0x0254:
            if (r13 == 0) goto L_0x0278
            boolean r7 = r13.isEmpty()     // Catch:{ all -> 0x0284 }
            if (r7 == 0) goto L_0x025d
            goto L_0x0278
        L_0x025d:
            java.lang.String r7 = r4.getAbsolutePath()     // Catch:{ all -> 0x0284 }
            boolean r7 = r7.contains(r13)     // Catch:{ all -> 0x0284 }
            if (r7 == 0) goto L_0x0278
        L_0x0267:
            int r3 = r3 + 1
            goto L_0x024d
        L_0x026a:
            io.sentry.ILogger r13 = r2.getLogger()     // Catch:{ all -> 0x0284 }
            io.sentry.S1 r14 = io.sentry.S1.INFO     // Catch:{ all -> 0x0284 }
            java.lang.String r0 = "Not possible to read getExternalFilesDirs"
            java.lang.Object[] r3 = new java.lang.Object[r6]     // Catch:{ all -> 0x0284 }
            r13.h(r14, r0, r3)     // Catch:{ all -> 0x0284 }
        L_0x0277:
            r4 = r5
        L_0x0278:
            if (r4 == 0) goto L_0x0291
            android.os.StatFs r13 = new android.os.StatFs     // Catch:{ all -> 0x0284 }
            java.lang.String r14 = r4.getPath()     // Catch:{ all -> 0x0284 }
            r13.<init>(r14)     // Catch:{ all -> 0x0284 }
            goto L_0x0292
        L_0x0284:
            io.sentry.ILogger r13 = r2.getLogger()
            io.sentry.S1 r14 = io.sentry.S1.INFO
            java.lang.String r0 = "Not possible to read external files directory"
            java.lang.Object[] r3 = new java.lang.Object[r6]
            r13.h(r14, r0, r3)
        L_0x0291:
            r13 = r5
        L_0x0292:
            if (r13 == 0) goto L_0x02cf
            long r3 = r13.getBlockSizeLong()     // Catch:{ all -> 0x02a3 }
            long r6 = r13.getBlockCountLong()     // Catch:{ all -> 0x02a3 }
            long r6 = r6 * r3
            java.lang.Long r14 = java.lang.Long.valueOf(r6)     // Catch:{ all -> 0x02a3 }
            goto L_0x02b0
        L_0x02a3:
            r14 = move-exception
            io.sentry.ILogger r0 = r2.getLogger()
            io.sentry.S1 r3 = io.sentry.S1.ERROR
            java.lang.String r4 = "Error getting total external storage amount."
            r0.q(r3, r4, r14)
            r14 = r5
        L_0x02b0:
            r1.f19163s = r14
            long r3 = r13.getBlockSizeLong()     // Catch:{ all -> 0x02c1 }
            long r13 = r13.getAvailableBlocksLong()     // Catch:{ all -> 0x02c1 }
            long r13 = r13 * r3
            java.lang.Long r5 = java.lang.Long.valueOf(r13)     // Catch:{ all -> 0x02c1 }
            goto L_0x02cd
        L_0x02c1:
            r13 = move-exception
            io.sentry.ILogger r14 = r2.getLogger()
            io.sentry.S1 r0 = io.sentry.S1.ERROR
            java.lang.String r3 = "Error getting unused external storage amount."
            r14.q(r0, r3, r13)
        L_0x02cd:
            r1.f19164t = r5
        L_0x02cf:
            java.lang.String r13 = r1.f19139C
            if (r13 != 0) goto L_0x02dd
            io.sentry.M r13 = r2.getConnectionStatusProvider()
            java.lang.String r13 = r13.c()
            r1.f19139C = r13
        L_0x02dd:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.G.a(boolean, boolean):io.sentry.protocol.f");
    }
}
