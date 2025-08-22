package Q2;

import B1.l;
import F2.f;
import F3.e;
import I2.D;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.os.Build;
import android.os.IBinder;
import d4.C0846b;
import io.sentry.hints.i;
import java.lang.reflect.Field;

public final class d {

    /* renamed from: b  reason: collision with root package name */
    public static final z4.d f4750b = new z4.d(11);

    /* renamed from: c  reason: collision with root package name */
    public static final e f4751c = new e(12);

    /* renamed from: d  reason: collision with root package name */
    public static final C0846b f4752d = new C0846b(12);

    /* renamed from: e  reason: collision with root package name */
    public static Boolean f4753e = null;

    /* renamed from: f  reason: collision with root package name */
    public static String f4754f = null;

    /* renamed from: g  reason: collision with root package name */
    public static boolean f4755g = false;

    /* renamed from: h  reason: collision with root package name */
    public static int f4756h = -1;

    /* renamed from: i  reason: collision with root package name */
    public static Boolean f4757i;
    public static final ThreadLocal j = new ThreadLocal();

    /* renamed from: k  reason: collision with root package name */
    public static final l f4758k = new l(5);

    /* renamed from: l  reason: collision with root package name */
    public static final i f4759l = new i(11);

    /* renamed from: m  reason: collision with root package name */
    public static i f4760m;

    /* renamed from: n  reason: collision with root package name */
    public static j f4761n;

    /* renamed from: a  reason: collision with root package name */
    public final Context f4762a;

    public d(Context context) {
        this.f4762a = context;
    }

    public static int a(Context context, String str) {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            Class<?> loadClass = classLoader.loadClass("com.google.android.gms.dynamite.descriptors." + str + ".ModuleDescriptor");
            Field declaredField = loadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = loadClass.getDeclaredField("MODULE_VERSION");
            if (D.j(declaredField.get((Object) null), str)) {
                return declaredField2.getInt((Object) null);
            }
            String.valueOf(declaredField.get((Object) null));
            return 0;
        } catch (ClassNotFoundException unused) {
            return 0;
        } catch (Exception e9) {
            "Failed to load module descriptor class: ".concat(String.valueOf(e9.getMessage()));
            return 0;
        }
    }

    /* JADX WARNING: type inference failed for: r8v0, types: [java.lang.Object, Q2.g] */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x015a, code lost:
        throw new java.lang.Exception("No cached result cursor holder");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x015c, code lost:
        if (r7 != 2) goto L_0x0168;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x015e, code lost:
        r0 = r0.T(new P2.b(r1), r3, r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x0168, code lost:
        r0 = r0.R(new P2.b(r1), r3, r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x0171, code lost:
        r0 = P2.b.S(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x0175, code lost:
        if (r0 == null) goto L_0x0180;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x0177, code lost:
        r4 = new Q2.d((android.content.Context) r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x0187, code lost:
        throw new java.lang.Exception("Failed to load remote module.");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x018f, code lost:
        throw new java.lang.Exception("Failed to create IDynamiteLoader.");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x0190, code lost:
        r19 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x0199, code lost:
        throw new java.lang.Exception("Failed to determine which loading route to use.");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0076, code lost:
        if (r0 == null) goto L_0x0190;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x007c, code lost:
        if (r0.booleanValue() == false) goto L_0x011f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x007e, code lost:
        r17 = Q2.d.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0080, code lost:
        monitor-enter(r17);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:?, code lost:
        r0 = f4761n;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0083, code lost:
        monitor-exit(r17);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0084, code lost:
        if (r0 == null) goto L_0x010e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:?, code lost:
        r6 = (Q2.g) r6.get();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x008c, code lost:
        if (r6 == null) goto L_0x0104;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0090, code lost:
        if (r6.f4765a == null) goto L_0x0104;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0092, code lost:
        r15 = r20.getApplicationContext();
        r6 = r6.f4765a;
        new P2.b((java.lang.Object) null);
        r4 = Q2.d.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00a0, code lost:
        monitor-enter(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00a3, code lost:
        r19 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00a6, code lost:
        if (f4756h < 2) goto L_0x00ab;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00a8, code lost:
        r18 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00ab, code lost:
        r18 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:?, code lost:
        monitor-exit(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00af, code lost:
        if (r18 == false) goto L_0x00c0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:?, code lost:
        r0 = r0.S(new P2.b(r15), r3, r13, new P2.b(r6));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00c0, code lost:
        r0 = r0.R(new P2.b(r15), r3, r13, new P2.b(r6));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00ce, code lost:
        r0 = (android.content.Context) P2.b.S(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x00d4, code lost:
        if (r0 == null) goto L_0x00e6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x00d6, code lost:
        r4 = new Q2.d(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x00db, code lost:
        r0 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x00dd, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x00e0, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x00e3, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x00ed, code lost:
        throw new java.lang.Exception("Failed to get module context");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x00ee, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x00f0, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x00f1, code lost:
        r19 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:?, code lost:
        monitor-exit(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:?, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x0104, code lost:
        r19 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x010d, code lost:
        throw new java.lang.Exception("No result cursor");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x010e, code lost:
        r19 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x0117, code lost:
        throw new java.lang.Exception("DynamiteLoaderV2 was not cached.");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x0118, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x0119, code lost:
        r19 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:?, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x011d, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x011f, code lost:
        r19 = r7;
        r0 = h(r20);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x0125, code lost:
        if (r0 == null) goto L_0x0188;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x0127, code lost:
        r4 = r0.d(r0.g(), 6);
        r7 = r4.readInt();
        r4.recycle();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x0138, code lost:
        if (r7 < 3) goto L_0x015b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x013a, code lost:
        r4 = (Q2.g) r6.get();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x0140, code lost:
        if (r4 == null) goto L_0x0153;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x0142, code lost:
        r0 = r0.S(new P2.b(r1), r3, r13, new P2.b(r4.f4765a));
     */
    /* JADX WARNING: Removed duplicated region for block: B:166:0x0254  */
    /* JADX WARNING: Removed duplicated region for block: B:167:0x025a  */
    /* JADX WARNING: Removed duplicated region for block: B:170:0x0263  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static Q2.d c(android.content.Context r20, Q2.c r21, java.lang.String r22) {
        /*
            r1 = r20
            r2 = r21
            r3 = r22
            java.lang.String r0 = "No acceptable module "
            java.lang.String r4 = "VersionPolicy returned invalid code:"
            android.content.Context r5 = r20.getApplicationContext()
            if (r5 == 0) goto L_0x026c
            java.lang.ThreadLocal r6 = j
            java.lang.Object r7 = r6.get()
            Q2.g r7 = (Q2.g) r7
            Q2.g r8 = new Q2.g
            r8.<init>()
            r6.set(r8)
            B1.l r9 = f4758k
            java.lang.Object r10 = r9.get()
            java.lang.Long r10 = (java.lang.Long) r10
            long r11 = r10.longValue()
            long r15 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x020e }
            java.lang.Long r15 = java.lang.Long.valueOf(r15)     // Catch:{ all -> 0x020e }
            r9.set(r15)     // Catch:{ all -> 0x020e }
            io.sentry.hints.i r9 = f4759l     // Catch:{ all -> 0x020e }
            L1.g r9 = r2.e(r1, r3, r9)     // Catch:{ all -> 0x020e }
            int r15 = r9.f3700a     // Catch:{ all -> 0x020e }
            int r13 = r9.f3701b     // Catch:{ all -> 0x020e }
            int r14 = r9.f3702c     // Catch:{ all -> 0x020e }
            if (r14 == 0) goto L_0x0225
            r17 = r4
            r4 = -1
            if (r14 != r4) goto L_0x004d
            if (r15 == 0) goto L_0x0225
            r14 = -1
        L_0x004d:
            r15 = 1
            if (r14 != r15) goto L_0x0052
            if (r13 == 0) goto L_0x0225
        L_0x0052:
            if (r14 != r4) goto L_0x0068
            java.lang.String r0 = "Selected local version of "
            r0.concat(r3)     // Catch:{ all -> 0x020e }
            Q2.d r0 = new Q2.d     // Catch:{ all -> 0x020e }
            r0.<init>(r5)     // Catch:{ all -> 0x020e }
            r19 = r7
        L_0x0060:
            r1 = 0
            goto L_0x01e4
        L_0x0064:
            r1 = 0
            goto L_0x0250
        L_0x0068:
            if (r14 != r15) goto L_0x0211
            java.lang.Class<Q2.d> r14 = Q2.d.class
            monitor-enter(r14)     // Catch:{ RemoteException -> 0x00ff, a -> 0x00fa, all -> 0x00f5 }
            boolean r0 = g(r20)     // Catch:{ all -> 0x019a }
            if (r0 == 0) goto L_0x019e
            java.lang.Boolean r0 = f4753e     // Catch:{ all -> 0x019a }
            monitor-exit(r14)     // Catch:{ all -> 0x019a }
            if (r0 == 0) goto L_0x0190
            boolean r0 = r0.booleanValue()     // Catch:{ RemoteException -> 0x00ff, a -> 0x00fa, all -> 0x00f5 }
            if (r0 == 0) goto L_0x011f
            java.lang.Class<Q2.d> r17 = Q2.d.class
            monitor-enter(r17)     // Catch:{ RemoteException -> 0x00ff, a -> 0x00fa, all -> 0x00f5 }
            Q2.j r0 = f4761n     // Catch:{ all -> 0x0118 }
            monitor-exit(r17)     // Catch:{ all -> 0x0118 }
            if (r0 == 0) goto L_0x010e
            java.lang.Object r6 = r6.get()     // Catch:{ RemoteException -> 0x00ff, a -> 0x00fa, all -> 0x00f5 }
            Q2.g r6 = (Q2.g) r6     // Catch:{ RemoteException -> 0x00ff, a -> 0x00fa, all -> 0x00f5 }
            if (r6 == 0) goto L_0x0104
            android.database.Cursor r15 = r6.f4765a     // Catch:{ RemoteException -> 0x00ff, a -> 0x00fa, all -> 0x00f5 }
            if (r15 == 0) goto L_0x0104
            android.content.Context r15 = r20.getApplicationContext()     // Catch:{ RemoteException -> 0x00ff, a -> 0x00fa, all -> 0x00f5 }
            android.database.Cursor r6 = r6.f4765a     // Catch:{ RemoteException -> 0x00ff, a -> 0x00fa, all -> 0x00f5 }
            P2.b r4 = new P2.b     // Catch:{ RemoteException -> 0x00ff, a -> 0x00fa, all -> 0x00f5 }
            r14 = 0
            r4.<init>(r14)     // Catch:{ RemoteException -> 0x00ff, a -> 0x00fa, all -> 0x00f5 }
            java.lang.Class<Q2.d> r4 = Q2.d.class
            monitor-enter(r4)     // Catch:{ RemoteException -> 0x00ff, a -> 0x00fa, all -> 0x00f5 }
            int r14 = f4756h     // Catch:{ all -> 0x00f0 }
            r19 = r7
            r7 = 2
            if (r14 < r7) goto L_0x00ab
            r18 = 1
            goto L_0x00ae
        L_0x00ab:
            r7 = 0
            r18 = 0
        L_0x00ae:
            monitor-exit(r4)     // Catch:{ all -> 0x00ee }
            if (r18 == 0) goto L_0x00c0
            P2.b r4 = new P2.b     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            r4.<init>(r15)     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            P2.b r7 = new P2.b     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            r7.<init>(r6)     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            P2.a r0 = r0.S(r4, r3, r13, r7)     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            goto L_0x00ce
        L_0x00c0:
            P2.b r4 = new P2.b     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            r4.<init>(r15)     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            P2.b r7 = new P2.b     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            r7.<init>(r6)     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            P2.a r0 = r0.R(r4, r3, r13, r7)     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
        L_0x00ce:
            java.lang.Object r0 = P2.b.S(r0)     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            android.content.Context r0 = (android.content.Context) r0     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            if (r0 == 0) goto L_0x00e6
            Q2.d r4 = new Q2.d     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            r4.<init>(r0)     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
        L_0x00db:
            r0 = r4
            goto L_0x0060
        L_0x00dd:
            r0 = move-exception
            goto L_0x01ab
        L_0x00e0:
            r0 = move-exception
            goto L_0x01ba
        L_0x00e3:
            r0 = move-exception
            goto L_0x01bb
        L_0x00e6:
            Q2.a r0 = new Q2.a     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            java.lang.String r4 = "Failed to get module context"
            r0.<init>(r4)     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            throw r0     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
        L_0x00ee:
            r0 = move-exception
            goto L_0x00f3
        L_0x00f0:
            r0 = move-exception
            r19 = r7
        L_0x00f3:
            monitor-exit(r4)     // Catch:{ all -> 0x00ee }
            throw r0     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
        L_0x00f5:
            r0 = move-exception
            r19 = r7
            goto L_0x01ab
        L_0x00fa:
            r0 = move-exception
            r19 = r7
            goto L_0x01ba
        L_0x00ff:
            r0 = move-exception
            r19 = r7
            goto L_0x01bb
        L_0x0104:
            r19 = r7
            Q2.a r0 = new Q2.a     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            java.lang.String r4 = "No result cursor"
            r0.<init>(r4)     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            throw r0     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
        L_0x010e:
            r19 = r7
            Q2.a r0 = new Q2.a     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            java.lang.String r4 = "DynamiteLoaderV2 was not cached."
            r0.<init>(r4)     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            throw r0     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
        L_0x0118:
            r0 = move-exception
            r19 = r7
        L_0x011b:
            monitor-exit(r17)     // Catch:{ all -> 0x011d }
            throw r0     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
        L_0x011d:
            r0 = move-exception
            goto L_0x011b
        L_0x011f:
            r19 = r7
            Q2.i r0 = h(r20)     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            if (r0 == 0) goto L_0x0188
            android.os.Parcel r4 = r0.g()     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            r7 = 6
            android.os.Parcel r4 = r0.d(r4, r7)     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            int r7 = r4.readInt()     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            r4.recycle()     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            r4 = 3
            if (r7 < r4) goto L_0x015b
            java.lang.Object r4 = r6.get()     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            Q2.g r4 = (Q2.g) r4     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            if (r4 == 0) goto L_0x0153
            P2.b r6 = new P2.b     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            r6.<init>(r1)     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            android.database.Cursor r4 = r4.f4765a     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            P2.b r7 = new P2.b     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            r7.<init>(r4)     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            P2.a r0 = r0.S(r6, r3, r13, r7)     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            goto L_0x0171
        L_0x0153:
            Q2.a r0 = new Q2.a     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            java.lang.String r4 = "No cached result cursor holder"
            r0.<init>(r4)     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            throw r0     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
        L_0x015b:
            r4 = 2
            if (r7 != r4) goto L_0x0168
            P2.b r4 = new P2.b     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            r4.<init>(r1)     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            P2.a r0 = r0.T(r4, r3, r13)     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            goto L_0x0171
        L_0x0168:
            P2.b r4 = new P2.b     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            r4.<init>(r1)     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            P2.a r0 = r0.R(r4, r3, r13)     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
        L_0x0171:
            java.lang.Object r0 = P2.b.S(r0)     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            if (r0 == 0) goto L_0x0180
            Q2.d r4 = new Q2.d     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            android.content.Context r0 = (android.content.Context) r0     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            r4.<init>(r0)     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            goto L_0x00db
        L_0x0180:
            Q2.a r0 = new Q2.a     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            java.lang.String r4 = "Failed to load remote module."
            r0.<init>(r4)     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            throw r0     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
        L_0x0188:
            Q2.a r0 = new Q2.a     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            java.lang.String r4 = "Failed to create IDynamiteLoader."
            r0.<init>(r4)     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            throw r0     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
        L_0x0190:
            r19 = r7
            Q2.a r0 = new Q2.a     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            java.lang.String r4 = "Failed to determine which loading route to use."
            r0.<init>(r4)     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
            throw r0     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
        L_0x019a:
            r0 = move-exception
            r19 = r7
            goto L_0x01a9
        L_0x019e:
            r19 = r7
            Q2.a r0 = new Q2.a     // Catch:{ all -> 0x01a8 }
            java.lang.String r4 = "Remote loading disabled"
            r0.<init>(r4)     // Catch:{ all -> 0x01a8 }
            throw r0     // Catch:{ all -> 0x01a8 }
        L_0x01a8:
            r0 = move-exception
        L_0x01a9:
            monitor-exit(r14)     // Catch:{ all -> 0x01a8 }
            throw r0     // Catch:{ RemoteException -> 0x00e3, a -> 0x00e0, all -> 0x00dd }
        L_0x01ab:
            Q2.a r4 = new Q2.a     // Catch:{ a -> 0x01b8 }
            java.lang.String r6 = "Failed to load remote module."
            r4.<init>(r6, r0)     // Catch:{ a -> 0x01b8 }
            throw r4     // Catch:{ a -> 0x01b8 }
        L_0x01b3:
            r0 = move-exception
        L_0x01b4:
            r7 = r19
            goto L_0x0064
        L_0x01b8:
            r0 = move-exception
            goto L_0x01c3
        L_0x01ba:
            throw r0     // Catch:{ a -> 0x01b8 }
        L_0x01bb:
            Q2.a r4 = new Q2.a     // Catch:{ a -> 0x01b8 }
            java.lang.String r6 = "Failed to load remote module."
            r4.<init>(r6, r0)     // Catch:{ a -> 0x01b8 }
            throw r4     // Catch:{ a -> 0x01b8 }
        L_0x01c3:
            r0.getMessage()     // Catch:{ all -> 0x01b3 }
            int r4 = r9.f3700a     // Catch:{ all -> 0x01b3 }
            if (r4 == 0) goto L_0x0204
            Q2.h r6 = new Q2.h     // Catch:{ all -> 0x01b3 }
            r6.<init>(r4)     // Catch:{ all -> 0x01b3 }
            L1.g r1 = r2.e(r1, r3, r6)     // Catch:{ all -> 0x01b3 }
            int r1 = r1.f3702c     // Catch:{ all -> 0x01b3 }
            r2 = -1
            if (r1 != r2) goto L_0x0204
            java.lang.String r0 = "Selected local version of "
            r0.concat(r3)     // Catch:{ all -> 0x0202 }
            Q2.d r0 = new Q2.d     // Catch:{ all -> 0x0202 }
            r0.<init>(r5)     // Catch:{ all -> 0x0202 }
            goto L_0x0060
        L_0x01e4:
            int r3 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r3 != 0) goto L_0x01ee
            B1.l r1 = f4758k
            r1.remove()
            goto L_0x01f3
        L_0x01ee:
            B1.l r1 = f4758k
            r1.set(r10)
        L_0x01f3:
            android.database.Cursor r1 = r8.f4765a
            if (r1 == 0) goto L_0x01fa
            r1.close()
        L_0x01fa:
            java.lang.ThreadLocal r1 = j
            r7 = r19
            r1.set(r7)
            return r0
        L_0x0202:
            r0 = move-exception
            goto L_0x01b4
        L_0x0204:
            r7 = r19
            Q2.a r1 = new Q2.a     // Catch:{ all -> 0x020e }
            java.lang.String r2 = "Remote load failed. No local fallback found."
            r1.<init>(r2, r0)     // Catch:{ all -> 0x020e }
            throw r1     // Catch:{ all -> 0x020e }
        L_0x020e:
            r0 = move-exception
            goto L_0x0064
        L_0x0211:
            Q2.a r0 = new Q2.a     // Catch:{ all -> 0x020e }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x020e }
            r2 = r17
            r1.<init>(r2)     // Catch:{ all -> 0x020e }
            r1.append(r14)     // Catch:{ all -> 0x020e }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x020e }
            r0.<init>(r1)     // Catch:{ all -> 0x020e }
            throw r0     // Catch:{ all -> 0x020e }
        L_0x0225:
            Q2.a r1 = new Q2.a     // Catch:{ all -> 0x020e }
            int r2 = r9.f3700a     // Catch:{ all -> 0x020e }
            int r4 = r9.f3701b     // Catch:{ all -> 0x020e }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x020e }
            r5.<init>(r0)     // Catch:{ all -> 0x020e }
            r5.append(r3)     // Catch:{ all -> 0x020e }
            java.lang.String r0 = " found. Local version is "
            r5.append(r0)     // Catch:{ all -> 0x020e }
            r5.append(r2)     // Catch:{ all -> 0x020e }
            java.lang.String r0 = " and remote version is "
            r5.append(r0)     // Catch:{ all -> 0x020e }
            r5.append(r4)     // Catch:{ all -> 0x020e }
            java.lang.String r0 = "."
            r5.append(r0)     // Catch:{ all -> 0x020e }
            java.lang.String r0 = r5.toString()     // Catch:{ all -> 0x020e }
            r1.<init>(r0)     // Catch:{ all -> 0x020e }
            throw r1     // Catch:{ all -> 0x020e }
        L_0x0250:
            int r3 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r3 != 0) goto L_0x025a
            B1.l r1 = f4758k
            r1.remove()
            goto L_0x025f
        L_0x025a:
            B1.l r1 = f4758k
            r1.set(r10)
        L_0x025f:
            android.database.Cursor r1 = r8.f4765a
            if (r1 == 0) goto L_0x0266
            r1.close()
        L_0x0266:
            java.lang.ThreadLocal r1 = j
            r1.set(r7)
            throw r0
        L_0x026c:
            Q2.a r0 = new Q2.a
            java.lang.String r1 = "null application Context"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Q2.d.c(android.content.Context, Q2.c, java.lang.String):Q2.d");
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:51:0x00a2=Splitter:B:51:0x00a2, B:32:0x005c=Splitter:B:32:0x005c, B:18:0x003f=Splitter:B:18:0x003f} */
    public static int d(android.content.Context r11, boolean r12, java.lang.String r13) {
        /*
            java.lang.Class<Q2.d> r0 = Q2.d.class
            monitor-enter(r0)     // Catch:{ all -> 0x00d4 }
            java.lang.Boolean r1 = f4753e     // Catch:{ all -> 0x004c }
            r2 = 1
            r3 = 0
            r4 = 0
            if (r1 != 0) goto L_0x00c8
            android.content.Context r1 = r11.getApplicationContext()     // Catch:{ ClassNotFoundException -> 0x00c0, IllegalAccessException -> 0x00be, NoSuchFieldException -> 0x00bc }
            java.lang.ClassLoader r1 = r1.getClassLoader()     // Catch:{ ClassNotFoundException -> 0x00c0, IllegalAccessException -> 0x00be, NoSuchFieldException -> 0x00bc }
            java.lang.Class<com.google.android.gms.dynamite.DynamiteModule$DynamiteLoaderClassLoader> r5 = com.google.android.gms.dynamite.DynamiteModule$DynamiteLoaderClassLoader.class
            java.lang.String r5 = r5.getName()     // Catch:{ ClassNotFoundException -> 0x00c0, IllegalAccessException -> 0x00be, NoSuchFieldException -> 0x00bc }
            java.lang.Class r1 = r1.loadClass(r5)     // Catch:{ ClassNotFoundException -> 0x00c0, IllegalAccessException -> 0x00be, NoSuchFieldException -> 0x00bc }
            java.lang.String r5 = "sClassLoader"
            java.lang.reflect.Field r1 = r1.getDeclaredField(r5)     // Catch:{ ClassNotFoundException -> 0x00c0, IllegalAccessException -> 0x00be, NoSuchFieldException -> 0x00bc }
            java.lang.Class r5 = r1.getDeclaringClass()     // Catch:{ ClassNotFoundException -> 0x00c0, IllegalAccessException -> 0x00be, NoSuchFieldException -> 0x00bc }
            monitor-enter(r5)     // Catch:{ ClassNotFoundException -> 0x00c0, IllegalAccessException -> 0x00be, NoSuchFieldException -> 0x00bc }
            java.lang.Object r6 = r1.get(r4)     // Catch:{ all -> 0x0037 }
            java.lang.ClassLoader r6 = (java.lang.ClassLoader) r6     // Catch:{ all -> 0x0037 }
            java.lang.ClassLoader r7 = java.lang.ClassLoader.getSystemClassLoader()     // Catch:{ all -> 0x0037 }
            if (r6 != r7) goto L_0x003a
            java.lang.Boolean r1 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0037 }
            goto L_0x00b8
        L_0x0037:
            r1 = move-exception
            goto L_0x00ba
        L_0x003a:
            if (r6 == 0) goto L_0x0043
            f(r6)     // Catch:{ a -> 0x003f }
        L_0x003f:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x0037 }
            goto L_0x00b8
        L_0x0043:
            boolean r6 = g(r11)     // Catch:{ all -> 0x0037 }
            if (r6 != 0) goto L_0x004f
            monitor-exit(r5)     // Catch:{ all -> 0x0037 }
            monitor-exit(r0)     // Catch:{ all -> 0x004c }
            return r3
        L_0x004c:
            r12 = move-exception
            goto L_0x01b9
        L_0x004f:
            boolean r6 = f4755g     // Catch:{ all -> 0x0037 }
            if (r6 != 0) goto L_0x00af
            java.lang.Boolean r6 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x0037 }
            boolean r7 = r6.equals(r4)     // Catch:{ all -> 0x0037 }
            if (r7 == 0) goto L_0x005c
            goto L_0x00af
        L_0x005c:
            int r7 = e(r11, r13, r12, r2)     // Catch:{ a -> 0x00a5 }
            java.lang.String r8 = f4754f     // Catch:{ a -> 0x00a5 }
            if (r8 == 0) goto L_0x00a2
            boolean r8 = r8.isEmpty()     // Catch:{ a -> 0x00a5 }
            if (r8 == 0) goto L_0x006b
            goto L_0x00a2
        L_0x006b:
            java.lang.ClassLoader r8 = Q2.e.G()     // Catch:{ a -> 0x00a5 }
            if (r8 == 0) goto L_0x0072
            goto L_0x0097
        L_0x0072:
            int r8 = android.os.Build.VERSION.SDK_INT     // Catch:{ a -> 0x00a5 }
            r9 = 29
            if (r8 < r9) goto L_0x0089
            Q1.E.c()     // Catch:{ a -> 0x00a5 }
            java.lang.String r8 = f4754f     // Catch:{ a -> 0x00a5 }
            I2.D.g(r8)     // Catch:{ a -> 0x00a5 }
            java.lang.ClassLoader r9 = java.lang.ClassLoader.getSystemClassLoader()     // Catch:{ a -> 0x00a5 }
            dalvik.system.DelegateLastClassLoader r8 = Q1.E.b(r9, r8)     // Catch:{ a -> 0x00a5 }
            goto L_0x0097
        L_0x0089:
            Q2.f r8 = new Q2.f     // Catch:{ a -> 0x00a5 }
            java.lang.String r9 = f4754f     // Catch:{ a -> 0x00a5 }
            I2.D.g(r9)     // Catch:{ a -> 0x00a5 }
            java.lang.ClassLoader r10 = java.lang.ClassLoader.getSystemClassLoader()     // Catch:{ a -> 0x00a5 }
            r8.<init>(r9, r10)     // Catch:{ a -> 0x00a5 }
        L_0x0097:
            f(r8)     // Catch:{ a -> 0x00a5 }
            r1.set(r4, r8)     // Catch:{ a -> 0x00a5 }
            f4753e = r6     // Catch:{ a -> 0x00a5 }
            monitor-exit(r5)     // Catch:{ all -> 0x0037 }
            monitor-exit(r0)     // Catch:{ all -> 0x004c }
            return r7
        L_0x00a2:
            monitor-exit(r5)     // Catch:{ all -> 0x0037 }
            monitor-exit(r0)     // Catch:{ all -> 0x004c }
            return r7
        L_0x00a5:
            java.lang.ClassLoader r6 = java.lang.ClassLoader.getSystemClassLoader()     // Catch:{ all -> 0x0037 }
            r1.set(r4, r6)     // Catch:{ all -> 0x0037 }
            java.lang.Boolean r1 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0037 }
            goto L_0x00b8
        L_0x00af:
            java.lang.ClassLoader r6 = java.lang.ClassLoader.getSystemClassLoader()     // Catch:{ all -> 0x0037 }
            r1.set(r4, r6)     // Catch:{ all -> 0x0037 }
            java.lang.Boolean r1 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0037 }
        L_0x00b8:
            monitor-exit(r5)     // Catch:{ all -> 0x0037 }
            goto L_0x00c6
        L_0x00ba:
            monitor-exit(r5)     // Catch:{ all -> 0x0037 }
            throw r1     // Catch:{ ClassNotFoundException -> 0x00c0, IllegalAccessException -> 0x00be, NoSuchFieldException -> 0x00bc }
        L_0x00bc:
            r1 = move-exception
            goto L_0x00c1
        L_0x00be:
            r1 = move-exception
            goto L_0x00c1
        L_0x00c0:
            r1 = move-exception
        L_0x00c1:
            r1.toString()     // Catch:{ all -> 0x004c }
            java.lang.Boolean r1 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x004c }
        L_0x00c6:
            f4753e = r1     // Catch:{ all -> 0x004c }
        L_0x00c8:
            monitor-exit(r0)     // Catch:{ all -> 0x004c }
            boolean r0 = r1.booleanValue()     // Catch:{ all -> 0x00d4 }
            if (r0 == 0) goto L_0x00dc
            int r11 = e(r11, r13, r12, r3)     // Catch:{ a -> 0x00d7 }
            return r11
        L_0x00d4:
            r12 = move-exception
            goto L_0x01bb
        L_0x00d7:
            r12 = move-exception
            r12.getMessage()     // Catch:{ all -> 0x00d4 }
            return r3
        L_0x00dc:
            Q2.i r5 = h(r11)     // Catch:{ all -> 0x00d4 }
            if (r5 != 0) goto L_0x00e4
            goto L_0x01b1
        L_0x00e4:
            android.os.Parcel r0 = r5.g()     // Catch:{ RemoteException -> 0x010e, all -> 0x010b }
            r1 = 6
            android.os.Parcel r0 = r5.d(r0, r1)     // Catch:{ RemoteException -> 0x010e, all -> 0x010b }
            int r1 = r0.readInt()     // Catch:{ RemoteException -> 0x010e, all -> 0x010b }
            r0.recycle()     // Catch:{ RemoteException -> 0x010e, all -> 0x010b }
            r0 = 3
            if (r1 < r0) goto L_0x0166
            java.lang.ThreadLocal r0 = j     // Catch:{ RemoteException -> 0x010e, all -> 0x010b }
            java.lang.Object r1 = r0.get()     // Catch:{ RemoteException -> 0x010e, all -> 0x010b }
            Q2.g r1 = (Q2.g) r1     // Catch:{ RemoteException -> 0x010e, all -> 0x010b }
            if (r1 == 0) goto L_0x0111
            android.database.Cursor r1 = r1.f4765a     // Catch:{ RemoteException -> 0x010e, all -> 0x010b }
            if (r1 == 0) goto L_0x0111
            int r3 = r1.getInt(r3)     // Catch:{ RemoteException -> 0x010e, all -> 0x010b }
            goto L_0x01b1
        L_0x010b:
            r12 = move-exception
            goto L_0x01a6
        L_0x010e:
            r12 = move-exception
            goto L_0x01a8
        L_0x0111:
            P2.b r6 = new P2.b     // Catch:{ RemoteException -> 0x010e, all -> 0x010b }
            r6.<init>(r11)     // Catch:{ RemoteException -> 0x010e, all -> 0x010b }
            B1.l r1 = f4758k     // Catch:{ RemoteException -> 0x010e, all -> 0x010b }
            java.lang.Object r1 = r1.get()     // Catch:{ RemoteException -> 0x010e, all -> 0x010b }
            java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ RemoteException -> 0x010e, all -> 0x010b }
            long r9 = r1.longValue()     // Catch:{ RemoteException -> 0x010e, all -> 0x010b }
            r7 = r13
            r8 = r12
            P2.a r12 = r5.U(r6, r7, r8, r9)     // Catch:{ RemoteException -> 0x010e, all -> 0x010b }
            java.lang.Object r12 = P2.b.S(r12)     // Catch:{ RemoteException -> 0x010e, all -> 0x010b }
            android.database.Cursor r12 = (android.database.Cursor) r12     // Catch:{ RemoteException -> 0x010e, all -> 0x010b }
            if (r12 == 0) goto L_0x0160
            boolean r13 = r12.moveToFirst()     // Catch:{ RemoteException -> 0x015a, all -> 0x0158 }
            if (r13 != 0) goto L_0x0137
            goto L_0x0160
        L_0x0137:
            int r13 = r12.getInt(r3)     // Catch:{ RemoteException -> 0x015a, all -> 0x0158 }
            if (r13 <= 0) goto L_0x0150
            java.lang.Object r0 = r0.get()     // Catch:{ RemoteException -> 0x015a, all -> 0x0158 }
            Q2.g r0 = (Q2.g) r0     // Catch:{ RemoteException -> 0x015a, all -> 0x0158 }
            if (r0 == 0) goto L_0x014c
            android.database.Cursor r1 = r0.f4765a     // Catch:{ RemoteException -> 0x015a, all -> 0x0158 }
            if (r1 != 0) goto L_0x014c
            r0.f4765a = r12     // Catch:{ RemoteException -> 0x015a, all -> 0x0158 }
            goto L_0x014d
        L_0x014c:
            r2 = 0
        L_0x014d:
            if (r2 == 0) goto L_0x0150
            goto L_0x0151
        L_0x0150:
            r4 = r12
        L_0x0151:
            if (r4 == 0) goto L_0x0156
            r4.close()     // Catch:{ all -> 0x00d4 }
        L_0x0156:
            r3 = r13
            goto L_0x01b1
        L_0x0158:
            r13 = move-exception
            goto L_0x015c
        L_0x015a:
            r13 = move-exception
            goto L_0x015e
        L_0x015c:
            r4 = r12
            goto L_0x01b3
        L_0x015e:
            r4 = r12
            goto L_0x01a9
        L_0x0160:
            if (r12 == 0) goto L_0x01b1
            r12.close()     // Catch:{ all -> 0x00d4 }
            goto L_0x01b1
        L_0x0166:
            r2 = 2
            if (r1 != r2) goto L_0x0188
            P2.b r0 = new P2.b     // Catch:{ RemoteException -> 0x010e, all -> 0x010b }
            r0.<init>(r11)     // Catch:{ RemoteException -> 0x010e, all -> 0x010b }
            android.os.Parcel r1 = r5.g()     // Catch:{ RemoteException -> 0x010e, all -> 0x010b }
            U2.a.c(r1, r0)     // Catch:{ RemoteException -> 0x010e, all -> 0x010b }
            r1.writeString(r13)     // Catch:{ RemoteException -> 0x010e, all -> 0x010b }
            r1.writeInt(r12)     // Catch:{ RemoteException -> 0x010e, all -> 0x010b }
            r12 = 5
            android.os.Parcel r12 = r5.d(r1, r12)     // Catch:{ RemoteException -> 0x010e, all -> 0x010b }
            int r13 = r12.readInt()     // Catch:{ RemoteException -> 0x010e, all -> 0x010b }
            r12.recycle()     // Catch:{ RemoteException -> 0x010e, all -> 0x010b }
            goto L_0x0156
        L_0x0188:
            P2.b r1 = new P2.b     // Catch:{ RemoteException -> 0x010e, all -> 0x010b }
            r1.<init>(r11)     // Catch:{ RemoteException -> 0x010e, all -> 0x010b }
            android.os.Parcel r2 = r5.g()     // Catch:{ RemoteException -> 0x010e, all -> 0x010b }
            U2.a.c(r2, r1)     // Catch:{ RemoteException -> 0x010e, all -> 0x010b }
            r2.writeString(r13)     // Catch:{ RemoteException -> 0x010e, all -> 0x010b }
            r2.writeInt(r12)     // Catch:{ RemoteException -> 0x010e, all -> 0x010b }
            android.os.Parcel r12 = r5.d(r2, r0)     // Catch:{ RemoteException -> 0x010e, all -> 0x010b }
            int r13 = r12.readInt()     // Catch:{ RemoteException -> 0x010e, all -> 0x010b }
            r12.recycle()     // Catch:{ RemoteException -> 0x010e, all -> 0x010b }
            goto L_0x0156
        L_0x01a6:
            r13 = r12
            goto L_0x01b3
        L_0x01a8:
            r13 = r12
        L_0x01a9:
            r13.getMessage()     // Catch:{ all -> 0x01b2 }
            if (r4 == 0) goto L_0x01b1
            r4.close()     // Catch:{ all -> 0x00d4 }
        L_0x01b1:
            return r3
        L_0x01b2:
            r13 = move-exception
        L_0x01b3:
            if (r4 == 0) goto L_0x01b8
            r4.close()     // Catch:{ all -> 0x00d4 }
        L_0x01b8:
            throw r13     // Catch:{ all -> 0x00d4 }
        L_0x01b9:
            monitor-exit(r0)     // Catch:{ all -> 0x004c }
            throw r12     // Catch:{ all -> 0x00d4 }
        L_0x01bb:
            I2.D.g(r11)     // Catch:{ Exception -> 0x01be }
        L_0x01be:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: Q2.d.d(android.content.Context, boolean, java.lang.String):int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:88:0x0131, code lost:
        if (r5 != false) goto L_0x013c;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0056 */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x0180  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00e2 A[SYNTHETIC, Splitter:B:58:0x00e2] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int e(android.content.Context r12, java.lang.String r13, boolean r14, boolean r15) {
        /*
            r0 = 0
            B1.l r1 = f4758k     // Catch:{ Exception -> 0x014b }
            java.lang.Object r1 = r1.get()     // Catch:{ Exception -> 0x014b }
            java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ Exception -> 0x014b }
            long r1 = r1.longValue()     // Catch:{ Exception -> 0x014b }
            java.lang.String r3 = "api_force_staging"
            java.lang.String r4 = "api"
            r5 = 1
            if (r5 == r14) goto L_0x0015
            r3 = r4
        L_0x0015:
            android.net.Uri$Builder r14 = new android.net.Uri$Builder     // Catch:{ Exception -> 0x014b }
            r14.<init>()     // Catch:{ Exception -> 0x014b }
            java.lang.String r4 = "content"
            android.net.Uri$Builder r14 = r14.scheme(r4)     // Catch:{ Exception -> 0x014b }
            java.lang.String r4 = "com.google.android.gms.chimera"
            android.net.Uri$Builder r14 = r14.authority(r4)     // Catch:{ Exception -> 0x014b }
            android.net.Uri$Builder r14 = r14.path(r3)     // Catch:{ Exception -> 0x014b }
            android.net.Uri$Builder r13 = r14.appendPath(r13)     // Catch:{ Exception -> 0x014b }
            java.lang.String r14 = "requestStartUptime"
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch:{ Exception -> 0x014b }
            android.net.Uri$Builder r13 = r13.appendQueryParameter(r14, r1)     // Catch:{ Exception -> 0x014b }
            android.net.Uri r7 = r13.build()     // Catch:{ Exception -> 0x014b }
            android.content.ContentResolver r12 = r12.getContentResolver()     // Catch:{ Exception -> 0x014b }
            android.content.ContentProviderClient r12 = r12.acquireUnstableContentProviderClient(r7)     // Catch:{ Exception -> 0x014b }
            r13 = 0
            r14 = 2
            if (r12 != 0) goto L_0x004b
        L_0x0048:
            r4 = r0
            goto L_0x00e0
        L_0x004b:
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r6 = r12
            android.database.Cursor r1 = r6.query(r7, r8, r9, r10, r11)     // Catch:{ RemoteException -> 0x0056, all -> 0x00d1 }
            if (r1 != 0) goto L_0x005a
        L_0x0056:
            r12.release()     // Catch:{ Exception -> 0x014b }
            goto L_0x0048
        L_0x005a:
            int r2 = r1.getCount()     // Catch:{ all -> 0x0090 }
            int r3 = r1.getColumnCount()     // Catch:{ all -> 0x0090 }
            android.database.MatrixCursor r4 = new android.database.MatrixCursor     // Catch:{ all -> 0x0090 }
            java.lang.String[] r6 = r1.getColumnNames()     // Catch:{ all -> 0x0090 }
            r4.<init>(r6, r2)     // Catch:{ all -> 0x0090 }
            r6 = 0
        L_0x006c:
            if (r6 >= r2) goto L_0x00ca
            boolean r7 = r1.moveToPosition(r6)     // Catch:{ all -> 0x0090 }
            if (r7 == 0) goto L_0x00c2
            java.lang.Object[] r7 = new java.lang.Object[r3]     // Catch:{ all -> 0x0090 }
            r8 = 0
        L_0x0077:
            if (r8 >= r3) goto L_0x00bc
            int r9 = r1.getType(r8)     // Catch:{ all -> 0x0090 }
            if (r9 == 0) goto L_0x00b7
            if (r9 == r5) goto L_0x00ac
            if (r9 == r14) goto L_0x00a1
            r10 = 3
            if (r9 == r10) goto L_0x009a
            r10 = 4
            if (r9 != r10) goto L_0x0092
            byte[] r9 = r1.getBlob(r8)     // Catch:{ all -> 0x0090 }
            r7[r8] = r9     // Catch:{ all -> 0x0090 }
            goto L_0x00b9
        L_0x0090:
            r2 = move-exception
            goto L_0x00d3
        L_0x0092:
            android.os.RemoteException r2 = new android.os.RemoteException     // Catch:{ all -> 0x0090 }
            java.lang.String r3 = "Unknown column type"
            r2.<init>(r3)     // Catch:{ all -> 0x0090 }
            throw r2     // Catch:{ all -> 0x0090 }
        L_0x009a:
            java.lang.String r9 = r1.getString(r8)     // Catch:{ all -> 0x0090 }
            r7[r8] = r9     // Catch:{ all -> 0x0090 }
            goto L_0x00b9
        L_0x00a1:
            double r9 = r1.getDouble(r8)     // Catch:{ all -> 0x0090 }
            java.lang.Double r9 = java.lang.Double.valueOf(r9)     // Catch:{ all -> 0x0090 }
            r7[r8] = r9     // Catch:{ all -> 0x0090 }
            goto L_0x00b9
        L_0x00ac:
            long r9 = r1.getLong(r8)     // Catch:{ all -> 0x0090 }
            java.lang.Long r9 = java.lang.Long.valueOf(r9)     // Catch:{ all -> 0x0090 }
            r7[r8] = r9     // Catch:{ all -> 0x0090 }
            goto L_0x00b9
        L_0x00b7:
            r7[r8] = r0     // Catch:{ all -> 0x0090 }
        L_0x00b9:
            int r8 = r8 + 1
            goto L_0x0077
        L_0x00bc:
            r4.addRow(r7)     // Catch:{ all -> 0x0090 }
            int r6 = r6 + 1
            goto L_0x006c
        L_0x00c2:
            android.os.RemoteException r2 = new android.os.RemoteException     // Catch:{ all -> 0x0090 }
            java.lang.String r3 = "Cursor read incomplete (ContentProvider dead?)"
            r2.<init>(r3)     // Catch:{ all -> 0x0090 }
            throw r2     // Catch:{ all -> 0x0090 }
        L_0x00ca:
            r1.close()     // Catch:{ RemoteException -> 0x0056, all -> 0x00d1 }
            r12.release()     // Catch:{ Exception -> 0x014b }
            goto L_0x00e0
        L_0x00d1:
            r13 = move-exception
            goto L_0x00dc
        L_0x00d3:
            r1.close()     // Catch:{ all -> 0x00d7 }
            goto L_0x00db
        L_0x00d7:
            r1 = move-exception
            r2.addSuppressed(r1)     // Catch:{ RemoteException -> 0x0056, all -> 0x00d1 }
        L_0x00db:
            throw r2     // Catch:{ RemoteException -> 0x0056, all -> 0x00d1 }
        L_0x00dc:
            r12.release()     // Catch:{ Exception -> 0x014b }
            throw r13     // Catch:{ Exception -> 0x014b }
        L_0x00e0:
            if (r4 == 0) goto L_0x0153
            boolean r12 = r4.moveToFirst()     // Catch:{ Exception -> 0x013a, all -> 0x0138 }
            if (r12 == 0) goto L_0x0153
            int r12 = r4.getInt(r13)     // Catch:{ Exception -> 0x013a, all -> 0x0138 }
            if (r12 <= 0) goto L_0x0134
            java.lang.Class<Q2.d> r1 = Q2.d.class
            monitor-enter(r1)     // Catch:{ Exception -> 0x013a, all -> 0x0138 }
            java.lang.String r14 = r4.getString(r14)     // Catch:{ all -> 0x0106 }
            f4754f = r14     // Catch:{ all -> 0x0106 }
            java.lang.String r14 = "loaderVersion"
            int r14 = r4.getColumnIndex(r14)     // Catch:{ all -> 0x0106 }
            if (r14 < 0) goto L_0x0108
            int r14 = r4.getInt(r14)     // Catch:{ all -> 0x0106 }
            f4756h = r14     // Catch:{ all -> 0x0106 }
            goto L_0x0108
        L_0x0106:
            r12 = move-exception
            goto L_0x0136
        L_0x0108:
            java.lang.String r14 = "disableStandaloneDynamiteLoader2"
            int r14 = r4.getColumnIndex(r14)     // Catch:{ all -> 0x0106 }
            if (r14 < 0) goto L_0x011c
            int r14 = r4.getInt(r14)     // Catch:{ all -> 0x0106 }
            if (r14 == 0) goto L_0x0118
            r14 = 1
            goto L_0x0119
        L_0x0118:
            r14 = 0
        L_0x0119:
            f4755g = r14     // Catch:{ all -> 0x0106 }
            goto L_0x011d
        L_0x011c:
            r14 = 0
        L_0x011d:
            monitor-exit(r1)     // Catch:{ all -> 0x0106 }
            java.lang.ThreadLocal r1 = j     // Catch:{ Exception -> 0x013a, all -> 0x0138 }
            java.lang.Object r1 = r1.get()     // Catch:{ Exception -> 0x013a, all -> 0x0138 }
            Q2.g r1 = (Q2.g) r1     // Catch:{ Exception -> 0x013a, all -> 0x0138 }
            if (r1 == 0) goto L_0x012f
            android.database.Cursor r2 = r1.f4765a     // Catch:{ Exception -> 0x013a, all -> 0x0138 }
            if (r2 != 0) goto L_0x012f
            r1.f4765a = r4     // Catch:{ Exception -> 0x013a, all -> 0x0138 }
            goto L_0x0130
        L_0x012f:
            r5 = 0
        L_0x0130:
            r13 = r14
            if (r5 == 0) goto L_0x0134
            goto L_0x013c
        L_0x0134:
            r0 = r4
            goto L_0x013c
        L_0x0136:
            monitor-exit(r1)     // Catch:{ all -> 0x0106 }
            throw r12     // Catch:{ Exception -> 0x013a, all -> 0x0138 }
        L_0x0138:
            r12 = move-exception
            goto L_0x015b
        L_0x013a:
            r12 = move-exception
            goto L_0x015d
        L_0x013c:
            if (r15 == 0) goto L_0x014d
            if (r13 != 0) goto L_0x0141
            goto L_0x014d
        L_0x0141:
            Q2.a r12 = new Q2.a     // Catch:{ Exception -> 0x014b }
            java.lang.String r13 = "forcing fallback to container DynamiteLoader impl"
            r12.<init>(r13)     // Catch:{ Exception -> 0x014b }
            throw r12     // Catch:{ Exception -> 0x014b }
        L_0x0149:
            r12 = move-exception
            goto L_0x017e
        L_0x014b:
            r12 = move-exception
            goto L_0x015e
        L_0x014d:
            if (r0 == 0) goto L_0x0152
            r0.close()
        L_0x0152:
            return r12
        L_0x0153:
            Q2.a r12 = new Q2.a     // Catch:{ Exception -> 0x013a, all -> 0x0138 }
            java.lang.String r13 = "Failed to connect to dynamite module ContentResolver."
            r12.<init>(r13)     // Catch:{ Exception -> 0x013a, all -> 0x0138 }
            throw r12     // Catch:{ Exception -> 0x013a, all -> 0x0138 }
        L_0x015b:
            r0 = r4
            goto L_0x017e
        L_0x015d:
            r0 = r4
        L_0x015e:
            boolean r13 = r12 instanceof Q2.a     // Catch:{ all -> 0x0149 }
            if (r13 == 0) goto L_0x0163
            throw r12     // Catch:{ all -> 0x0149 }
        L_0x0163:
            Q2.a r13 = new Q2.a     // Catch:{ all -> 0x0149 }
            java.lang.String r14 = r12.getMessage()     // Catch:{ all -> 0x0149 }
            java.lang.StringBuilder r15 = new java.lang.StringBuilder     // Catch:{ all -> 0x0149 }
            r15.<init>()     // Catch:{ all -> 0x0149 }
            java.lang.String r1 = "V2 version check failed: "
            r15.append(r1)     // Catch:{ all -> 0x0149 }
            r15.append(r14)     // Catch:{ all -> 0x0149 }
            java.lang.String r14 = r15.toString()     // Catch:{ all -> 0x0149 }
            r13.<init>(r14, r12)     // Catch:{ all -> 0x0149 }
            throw r13     // Catch:{ all -> 0x0149 }
        L_0x017e:
            if (r0 == 0) goto L_0x0183
            r0.close()
        L_0x0183:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: Q2.d.e(android.content.Context, java.lang.String, boolean, boolean):int");
    }

    /* JADX WARNING: type inference failed for: r1v4, types: [android.os.IInterface] */
    /* JADX WARNING: type inference failed for: r1v5, types: [S2.a] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void f(java.lang.ClassLoader r3) {
        /*
            java.lang.String r0 = "com.google.android.gms.dynamite.IDynamiteLoaderV2"
            java.lang.String r1 = "com.google.android.gms.dynamiteloader.DynamiteLoaderV2"
            java.lang.Class r3 = r3.loadClass(r1)     // Catch:{ ClassNotFoundException -> 0x002f, IllegalAccessException -> 0x002d, InstantiationException -> 0x002b, InvocationTargetException -> 0x0029, NoSuchMethodException -> 0x0027 }
            r1 = 0
            java.lang.Class[] r2 = new java.lang.Class[r1]     // Catch:{ ClassNotFoundException -> 0x002f, IllegalAccessException -> 0x002d, InstantiationException -> 0x002b, InvocationTargetException -> 0x0029, NoSuchMethodException -> 0x0027 }
            java.lang.reflect.Constructor r3 = r3.getConstructor(r2)     // Catch:{ ClassNotFoundException -> 0x002f, IllegalAccessException -> 0x002d, InstantiationException -> 0x002b, InvocationTargetException -> 0x0029, NoSuchMethodException -> 0x0027 }
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch:{ ClassNotFoundException -> 0x002f, IllegalAccessException -> 0x002d, InstantiationException -> 0x002b, InvocationTargetException -> 0x0029, NoSuchMethodException -> 0x0027 }
            java.lang.Object r3 = r3.newInstance(r1)     // Catch:{ ClassNotFoundException -> 0x002f, IllegalAccessException -> 0x002d, InstantiationException -> 0x002b, InvocationTargetException -> 0x0029, NoSuchMethodException -> 0x0027 }
            android.os.IBinder r3 = (android.os.IBinder) r3     // Catch:{ ClassNotFoundException -> 0x002f, IllegalAccessException -> 0x002d, InstantiationException -> 0x002b, InvocationTargetException -> 0x0029, NoSuchMethodException -> 0x0027 }
            if (r3 != 0) goto L_0x001b
            r3 = 0
            goto L_0x0038
        L_0x001b:
            android.os.IInterface r1 = r3.queryLocalInterface(r0)     // Catch:{ ClassNotFoundException -> 0x002f, IllegalAccessException -> 0x002d, InstantiationException -> 0x002b, InvocationTargetException -> 0x0029, NoSuchMethodException -> 0x0027 }
            boolean r2 = r1 instanceof Q2.j     // Catch:{ ClassNotFoundException -> 0x002f, IllegalAccessException -> 0x002d, InstantiationException -> 0x002b, InvocationTargetException -> 0x0029, NoSuchMethodException -> 0x0027 }
            if (r2 == 0) goto L_0x0031
            r3 = r1
            Q2.j r3 = (Q2.j) r3     // Catch:{ ClassNotFoundException -> 0x002f, IllegalAccessException -> 0x002d, InstantiationException -> 0x002b, InvocationTargetException -> 0x0029, NoSuchMethodException -> 0x0027 }
            goto L_0x0038
        L_0x0027:
            r3 = move-exception
            goto L_0x003b
        L_0x0029:
            r3 = move-exception
            goto L_0x003b
        L_0x002b:
            r3 = move-exception
            goto L_0x003b
        L_0x002d:
            r3 = move-exception
            goto L_0x003b
        L_0x002f:
            r3 = move-exception
            goto L_0x003b
        L_0x0031:
            Q2.j r1 = new Q2.j     // Catch:{ ClassNotFoundException -> 0x002f, IllegalAccessException -> 0x002d, InstantiationException -> 0x002b, InvocationTargetException -> 0x0029, NoSuchMethodException -> 0x0027 }
            r2 = 1
            r1.<init>(r3, r0, r2)     // Catch:{ ClassNotFoundException -> 0x002f, IllegalAccessException -> 0x002d, InstantiationException -> 0x002b, InvocationTargetException -> 0x0029, NoSuchMethodException -> 0x0027 }
            r3 = r1
        L_0x0038:
            f4761n = r3     // Catch:{ ClassNotFoundException -> 0x002f, IllegalAccessException -> 0x002d, InstantiationException -> 0x002b, InvocationTargetException -> 0x0029, NoSuchMethodException -> 0x0027 }
            return
        L_0x003b:
            Q2.a r0 = new Q2.a
            java.lang.String r1 = "Failed to instantiate dynamite loader"
            r0.<init>(r1, r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Q2.d.f(java.lang.ClassLoader):void");
    }

    public static boolean g(Context context) {
        int i6;
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals((Object) null) || bool.equals(f4757i)) {
            return true;
        }
        boolean z9 = false;
        if (f4757i == null) {
            PackageManager packageManager = context.getPackageManager();
            if (Build.VERSION.SDK_INT >= 29) {
                i6 = 268435456;
            } else {
                i6 = 0;
            }
            ProviderInfo resolveContentProvider = packageManager.resolveContentProvider("com.google.android.gms.chimera", i6);
            if (f.f1144b.b(context, 10000000) == 0 && resolveContentProvider != null && "com.google.android.gms".equals(resolveContentProvider.packageName)) {
                z9 = true;
            }
            f4757i = Boolean.valueOf(z9);
            if (z9 && (applicationInfo = resolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                f4755g = true;
            }
        }
        return z9;
    }

    /* JADX WARNING: type inference failed for: r2v5, types: [S2.a] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static Q2.i h(android.content.Context r5) {
        /*
            java.lang.Class<Q2.d> r0 = Q2.d.class
            monitor-enter(r0)
            Q2.i r1 = f4760m     // Catch:{ all -> 0x0009 }
            if (r1 == 0) goto L_0x000b
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            return r1
        L_0x0009:
            r5 = move-exception
            goto L_0x0049
        L_0x000b:
            r1 = 0
            java.lang.String r2 = "com.google.android.gms"
            r3 = 3
            android.content.Context r5 = r5.createPackageContext(r2, r3)     // Catch:{ Exception -> 0x0034 }
            java.lang.ClassLoader r5 = r5.getClassLoader()     // Catch:{ Exception -> 0x0034 }
            java.lang.String r2 = "com.google.android.gms.chimera.container.DynamiteLoaderImpl"
            java.lang.Class r5 = r5.loadClass(r2)     // Catch:{ Exception -> 0x0034 }
            java.lang.Object r5 = r5.newInstance()     // Catch:{ Exception -> 0x0034 }
            android.os.IBinder r5 = (android.os.IBinder) r5     // Catch:{ Exception -> 0x0034 }
            if (r5 != 0) goto L_0x0027
            r2 = r1
            goto L_0x003e
        L_0x0027:
            java.lang.String r2 = "com.google.android.gms.dynamite.IDynamiteLoader"
            android.os.IInterface r2 = r5.queryLocalInterface(r2)     // Catch:{ Exception -> 0x0034 }
            boolean r3 = r2 instanceof Q2.i     // Catch:{ Exception -> 0x0034 }
            if (r3 == 0) goto L_0x0036
            Q2.i r2 = (Q2.i) r2     // Catch:{ Exception -> 0x0034 }
            goto L_0x003e
        L_0x0034:
            r5 = move-exception
            goto L_0x0044
        L_0x0036:
            Q2.i r2 = new Q2.i     // Catch:{ Exception -> 0x0034 }
            java.lang.String r3 = "com.google.android.gms.dynamite.IDynamiteLoader"
            r4 = 1
            r2.<init>(r5, r3, r4)     // Catch:{ Exception -> 0x0034 }
        L_0x003e:
            if (r2 == 0) goto L_0x0047
            f4760m = r2     // Catch:{ Exception -> 0x0034 }
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            return r2
        L_0x0044:
            r5.getMessage()     // Catch:{ all -> 0x0009 }
        L_0x0047:
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            return r1
        L_0x0049:
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: Q2.d.h(android.content.Context):Q2.i");
    }

    public final IBinder b(String str) {
        try {
            return (IBinder) this.f4762a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e9) {
            throw new Exception("Failed to instantiate module class: ".concat(str), e9);
        }
    }
}
