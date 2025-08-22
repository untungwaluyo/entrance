package F2;

import I2.D;
import L1.a;
import L1.d;
import X0.l;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import d2.f;
import d2.g;
import io.sentry.hints.i;
import java.io.File;
import java.util.concurrent.CopyOnWriteArraySet;
import y1.C1867d;

public final class h implements g {

    /* renamed from: c  reason: collision with root package name */
    public static h f1150c;

    /* renamed from: a  reason: collision with root package name */
    public final Object f1151a;

    /* renamed from: b  reason: collision with root package name */
    public volatile Object f1152b;

    public /* synthetic */ h(Object obj) {
        this.f1151a = obj;
    }

    public static h b(Context context) {
        D.g(context);
        synchronized (h.class) {
            try {
                if (f1150c == null) {
                    p.a(context);
                    f1150c = new h(context);
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return f1150c;
    }

    public static final m e(PackageInfo packageInfo, m... mVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr == null || signatureArr.length != 1) {
            return null;
        }
        n nVar = new n(packageInfo.signatures[0].toByteArray());
        for (int i6 = 0; i6 < mVarArr.length; i6++) {
            if (mVarArr[i6].equals(nVar)) {
                return mVarArr[i6];
            }
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0032  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0047 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean f(android.content.pm.PackageInfo r4, boolean r5) {
        /*
            r0 = 1
            r1 = 0
            if (r5 == 0) goto L_0x0027
            if (r4 == 0) goto L_0x0029
            java.lang.String r2 = "com.android.vending"
            java.lang.String r3 = r4.packageName
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x001a
            java.lang.String r2 = r4.packageName
            java.lang.String r3 = "com.google.android.gms"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L_0x0027
        L_0x001a:
            android.content.pm.ApplicationInfo r5 = r4.applicationInfo
            if (r5 != 0) goto L_0x0020
        L_0x001e:
            r5 = 0
            goto L_0x0027
        L_0x0020:
            int r5 = r5.flags
            r5 = r5 & 129(0x81, float:1.81E-43)
            if (r5 == 0) goto L_0x001e
            r5 = 1
        L_0x0027:
            r2 = r4
            goto L_0x002a
        L_0x0029:
            r2 = 0
        L_0x002a:
            if (r4 == 0) goto L_0x0048
            android.content.pm.Signature[] r4 = r2.signatures
            if (r4 == 0) goto L_0x0048
            if (r5 == 0) goto L_0x0039
            F2.m[] r4 = F2.o.f1165a
            F2.m r4 = e(r2, r4)
            goto L_0x0045
        L_0x0039:
            F2.m[] r4 = F2.o.f1165a
            r4 = r4[r1]
            F2.m[] r5 = new F2.m[r0]
            r5[r1] = r4
            F2.m r4 = e(r2, r5)
        L_0x0045:
            if (r4 == 0) goto L_0x0048
            return r0
        L_0x0048:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: F2.h.f(android.content.pm.PackageInfo, boolean):boolean");
    }

    /* JADX WARNING: type inference failed for: r1v3, types: [L1.c, java.lang.Object] */
    public a a() {
        File file;
        if (((a) this.f1152b) == null) {
            synchronized (this) {
                try {
                    if (((a) this.f1152b) == null) {
                        File cacheDir = ((d) ((C1867d) this.f1151a).f24375b).f3693a.getCacheDir();
                        Object obj = null;
                        if (cacheDir == null) {
                            file = null;
                        } else {
                            file = new File(cacheDir, "image_manager_disk_cache");
                        }
                        if (file != null) {
                            if (file.isDirectory() || file.mkdirs()) {
                                ? obj2 = new Object();
                                obj2.f3691d = new K5.h(8);
                                obj2.f3690c = file;
                                obj2.f3688a = 262144000;
                                obj2.f3689b = new K5.h(9);
                                obj = obj2;
                            }
                        }
                        this.f1152b = obj;
                    }
                    if (((a) this.f1152b) == null) {
                        this.f1152b = new i(8);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (a) this.f1152b;
    }

    public Object c(Context context) {
        if (this.f1152b == null) {
            synchronized (this) {
                try {
                    if (this.f1152b == null) {
                        this.f1152b = ((l) this.f1151a).k(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f1152b;
    }

    /* JADX WARNING: Removed duplicated region for block: B:107:0x01cf A[EDGE_INSN: B:107:0x01cf->B:96:0x01cf ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x01bf A[LOOP:0: B:5:0x001d->B:93:0x01bf, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean d(int r17) {
        /*
            r16 = this;
            r1 = r16
            r2 = 1
            java.lang.Object r0 = r1.f1151a
            android.content.Context r0 = (android.content.Context) r0
            android.content.pm.PackageManager r0 = r0.getPackageManager()
            r3 = r17
            java.lang.String[] r3 = r0.getPackagesForUid(r3)
            r4 = 3
            r5 = 0
            r6 = 0
            if (r3 == 0) goto L_0x01c7
            int r7 = r3.length
            if (r7 != 0) goto L_0x001b
            goto L_0x01c7
        L_0x001b:
            r0 = r5
            r8 = 0
        L_0x001d:
            if (r8 >= r7) goto L_0x01c3
            r9 = r3[r8]
            java.lang.String r0 = "null pkg"
            if (r9 != 0) goto L_0x002d
            F2.s r9 = new F2.s
            r9.<init>(r6, r0, r5)
        L_0x002a:
            r0 = r9
            goto L_0x01ba
        L_0x002d:
            java.lang.Object r10 = r1.f1152b
            java.lang.String r10 = (java.lang.String) r10
            boolean r10 = r9.equals(r10)
            if (r10 != 0) goto L_0x01b8
            F2.l r10 = F2.p.f1166a
            android.os.StrictMode$ThreadPolicy r10 = android.os.StrictMode.allowThreadDiskReads()
            F2.p.c()     // Catch:{ a | RemoteException -> 0x004e, all -> 0x0049 }
            I2.C r11 = F2.p.f1168c     // Catch:{ a | RemoteException -> 0x004e, all -> 0x0049 }
            I2.A r11 = (I2.A) r11     // Catch:{ a | RemoteException -> 0x004e, all -> 0x0049 }
            boolean r11 = r11.R()     // Catch:{ a | RemoteException -> 0x004e, all -> 0x0049 }
            goto L_0x004f
        L_0x0049:
            r0 = move-exception
            android.os.StrictMode.setThreadPolicy(r10)
            throw r0
        L_0x004e:
            r11 = 0
        L_0x004f:
            android.os.StrictMode.setThreadPolicy(r10)
            r10 = 2
            if (r11 == 0) goto L_0x0126
            java.lang.Object r0 = r1.f1151a
            android.content.Context r0 = (android.content.Context) r0
            boolean r0 = F2.g.a(r0)
            android.os.StrictMode$ThreadPolicy r11 = android.os.StrictMode.allowThreadDiskReads()
            android.content.Context r12 = F2.p.f1170e     // Catch:{ all -> 0x00e5 }
            I2.D.g(r12)     // Catch:{ all -> 0x00e5 }
            F2.p.c()     // Catch:{ a -> 0x0107 }
            android.content.Context r12 = F2.p.f1170e     // Catch:{ all -> 0x00e5 }
            P2.b r13 = new P2.b     // Catch:{ all -> 0x00e5 }
            r13.<init>(r12)     // Catch:{ all -> 0x00e5 }
            P2.a r12 = P2.b.R(r13)     // Catch:{ all -> 0x00e5 }
            java.lang.Object r12 = P2.b.S(r12)     // Catch:{ all -> 0x00e5 }
            android.content.Context r12 = (android.content.Context) r12     // Catch:{ all -> 0x00e5 }
            I2.C r13 = F2.p.f1168c     // Catch:{ RemoteException -> 0x00fe }
            I2.A r13 = (I2.A) r13     // Catch:{ RemoteException -> 0x00fe }
            android.os.Parcel r14 = r13.g()     // Catch:{ RemoteException -> 0x00fe }
            int r15 = U2.a.f5568a     // Catch:{ RemoteException -> 0x00fe }
            r14.writeInt(r2)     // Catch:{ RemoteException -> 0x00fe }
            r15 = 20293(0x4f45, float:2.8437E-41)
            int r15 = K5.e.E(r14, r15)     // Catch:{ RemoteException -> 0x00fe }
            K5.e.B(r14, r2, r9)     // Catch:{ RemoteException -> 0x00fe }
            r5 = 4
            K5.e.G(r14, r10, r5)     // Catch:{ RemoteException -> 0x00fe }
            r14.writeInt(r0)     // Catch:{ RemoteException -> 0x00fe }
            K5.e.G(r14, r4, r5)     // Catch:{ RemoteException -> 0x00fe }
            r14.writeInt(r6)     // Catch:{ RemoteException -> 0x00fe }
            P2.b r0 = new P2.b     // Catch:{ RemoteException -> 0x00fe }
            r0.<init>(r12)     // Catch:{ RemoteException -> 0x00fe }
            K5.e.z(r14, r5, r0)     // Catch:{ RemoteException -> 0x00fe }
            r0 = 5
            K5.e.G(r14, r0, r5)     // Catch:{ RemoteException -> 0x00fe }
            r14.writeInt(r6)     // Catch:{ RemoteException -> 0x00fe }
            r0 = 6
            K5.e.G(r14, r0, r5)     // Catch:{ RemoteException -> 0x00fe }
            r14.writeInt(r2)     // Catch:{ RemoteException -> 0x00fe }
            K5.e.F(r14, r15)     // Catch:{ RemoteException -> 0x00fe }
            android.os.Parcel r0 = r13.d(r14, r0)     // Catch:{ RemoteException -> 0x00fe }
            android.os.Parcelable$Creator<F2.q> r10 = F2.q.CREATOR     // Catch:{ RemoteException -> 0x00fe }
            android.os.Parcelable r10 = U2.a.a(r0, r10)     // Catch:{ RemoteException -> 0x00fe }
            F2.q r10 = (F2.q) r10     // Catch:{ RemoteException -> 0x00fe }
            r0.recycle()     // Catch:{ RemoteException -> 0x00fe }
            boolean r0 = r10.f1171a     // Catch:{ all -> 0x00e5 }
            if (r0 == 0) goto L_0x00d5
            int r0 = r10.f1174d     // Catch:{ all -> 0x00e5 }
            v7.C1806a.o(r0)     // Catch:{ all -> 0x00e5 }
            F2.s r0 = new F2.s     // Catch:{ all -> 0x00e5 }
            r5 = 0
            r0.<init>(r2, r5, r5)     // Catch:{ all -> 0x00e5 }
            goto L_0x011d
        L_0x00d5:
            java.lang.String r0 = r10.f1172b     // Catch:{ all -> 0x00e5 }
            int r12 = r10.f1173c     // Catch:{ all -> 0x00e5 }
            int r12 = w.C1807a.r(r12)     // Catch:{ all -> 0x00e5 }
            if (r12 != r5) goto L_0x00e7
            android.content.pm.PackageManager$NameNotFoundException r5 = new android.content.pm.PackageManager$NameNotFoundException     // Catch:{ all -> 0x00e5 }
            r5.<init>()     // Catch:{ all -> 0x00e5 }
            goto L_0x00e8
        L_0x00e5:
            r0 = move-exception
            goto L_0x0122
        L_0x00e7:
            r5 = 0
        L_0x00e8:
            java.lang.String r12 = "error checking package certificate"
            if (r0 != 0) goto L_0x00ed
            r0 = r12
        L_0x00ed:
            int r12 = r10.f1174d     // Catch:{ all -> 0x00e5 }
            v7.C1806a.o(r12)     // Catch:{ all -> 0x00e5 }
            int r10 = r10.f1173c     // Catch:{ all -> 0x00e5 }
            w.C1807a.r(r10)     // Catch:{ all -> 0x00e5 }
            F2.s r10 = new F2.s     // Catch:{ all -> 0x00e5 }
            r10.<init>(r6, r0, r5)     // Catch:{ all -> 0x00e5 }
        L_0x00fc:
            r0 = r10
            goto L_0x011d
        L_0x00fe:
            r0 = move-exception
            java.lang.String r5 = "module call"
            F2.s r10 = new F2.s     // Catch:{ all -> 0x00e5 }
            r10.<init>(r6, r5, r0)     // Catch:{ all -> 0x00e5 }
            goto L_0x00fc
        L_0x0107:
            r0 = move-exception
            r5 = r0
            java.lang.String r0 = r5.getMessage()     // Catch:{ all -> 0x00e5 }
            java.lang.String r10 = "module init: "
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch:{ all -> 0x00e5 }
            java.lang.String r0 = r10.concat(r0)     // Catch:{ all -> 0x00e5 }
            F2.s r10 = new F2.s     // Catch:{ all -> 0x00e5 }
            r10.<init>(r6, r0, r5)     // Catch:{ all -> 0x00e5 }
            goto L_0x00fc
        L_0x011d:
            android.os.StrictMode.setThreadPolicy(r11)
            goto L_0x01a3
        L_0x0122:
            android.os.StrictMode.setThreadPolicy(r11)
            throw r0
        L_0x0126:
            java.lang.Object r5 = r1.f1151a     // Catch:{ NameNotFoundException -> 0x01aa }
            android.content.Context r5 = (android.content.Context) r5     // Catch:{ NameNotFoundException -> 0x01aa }
            android.content.pm.PackageManager r5 = r5.getPackageManager()     // Catch:{ NameNotFoundException -> 0x01aa }
            r11 = 64
            android.content.pm.PackageInfo r5 = r5.getPackageInfo(r9, r11)     // Catch:{ NameNotFoundException -> 0x01aa }
            java.lang.Object r11 = r1.f1151a
            android.content.Context r11 = (android.content.Context) r11
            boolean r11 = F2.g.a(r11)
            if (r5 != 0) goto L_0x0146
            F2.s r5 = new F2.s
            r10 = 0
            r5.<init>(r6, r0, r10)
            r0 = r5
            goto L_0x01a3
        L_0x0146:
            android.content.pm.Signature[] r0 = r5.signatures
            if (r0 == 0) goto L_0x019b
            int r0 = r0.length
            if (r0 == r2) goto L_0x014e
            goto L_0x019b
        L_0x014e:
            F2.n r0 = new F2.n
            android.content.pm.Signature[] r12 = r5.signatures
            r12 = r12[r6]
            byte[] r12 = r12.toByteArray()
            r0.<init>(r12)
            java.lang.String r12 = r5.packageName
            android.os.StrictMode$ThreadPolicy r13 = android.os.StrictMode.allowThreadDiskReads()
            F2.s r11 = F2.p.b(r12, r0, r11, r6)     // Catch:{ all -> 0x0195 }
            android.os.StrictMode.setThreadPolicy(r13)
            boolean r13 = r11.f1177a
            if (r13 == 0) goto L_0x0193
            android.content.pm.ApplicationInfo r5 = r5.applicationInfo
            if (r5 == 0) goto L_0x0193
            int r5 = r5.flags
            r5 = r5 & r10
            if (r5 == 0) goto L_0x0193
            android.os.StrictMode$ThreadPolicy r5 = android.os.StrictMode.allowThreadDiskReads()
            F2.s r0 = F2.p.b(r12, r0, r6, r2)     // Catch:{ all -> 0x018d }
            android.os.StrictMode.setThreadPolicy(r5)
            boolean r0 = r0.f1177a
            if (r0 == 0) goto L_0x0193
            F2.s r0 = new F2.s
            java.lang.String r5 = "debuggable release cert app rejected"
            r10 = 0
            r0.<init>(r6, r5, r10)
            goto L_0x01a3
        L_0x018d:
            r0 = move-exception
            r2 = r0
            android.os.StrictMode.setThreadPolicy(r5)
            throw r2
        L_0x0193:
            r0 = r11
            goto L_0x01a3
        L_0x0195:
            r0 = move-exception
            r2 = r0
            android.os.StrictMode.setThreadPolicy(r13)
            throw r2
        L_0x019b:
            F2.s r0 = new F2.s
            java.lang.String r5 = "single cert required"
            r10 = 0
            r0.<init>(r6, r5, r10)
        L_0x01a3:
            boolean r5 = r0.f1177a
            if (r5 == 0) goto L_0x01ba
            r1.f1152b = r9
            goto L_0x01ba
        L_0x01aa:
            r0 = move-exception
            java.lang.String r5 = "no pkg "
            java.lang.String r5 = r5.concat(r9)
            F2.s r9 = new F2.s
            r9.<init>(r6, r5, r0)
            goto L_0x002a
        L_0x01b8:
            F2.s r0 = F2.s.f1176c
        L_0x01ba:
            boolean r5 = r0.f1177a
            if (r5 == 0) goto L_0x01bf
            goto L_0x01cf
        L_0x01bf:
            int r8 = r8 + r2
            r5 = 0
            goto L_0x001d
        L_0x01c3:
            I2.D.g(r0)
            goto L_0x01cf
        L_0x01c7:
            F2.s r0 = new F2.s
            java.lang.String r2 = "no pkgs"
            r3 = 0
            r0.<init>(r6, r2, r3)
        L_0x01cf:
            boolean r2 = r0.f1177a
            if (r2 != 0) goto L_0x01e6
            java.lang.String r2 = "GoogleCertificatesRslt"
            boolean r2 = android.util.Log.isLoggable(r2, r4)
            if (r2 == 0) goto L_0x01e6
            java.lang.Exception r2 = r0.f1178b
            if (r2 == 0) goto L_0x01e3
            r0.a()
            goto L_0x01e6
        L_0x01e3:
            r0.a()
        L_0x01e6:
            boolean r0 = r0.f1177a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: F2.h.d(int):boolean");
    }

    public Object get() {
        if (this.f1152b == null) {
            synchronized (this) {
                try {
                    if (this.f1152b == null) {
                        Object obj = ((g) this.f1151a).get();
                        f.c(obj, "Argument must not be null");
                        this.f1152b = obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f1152b;
    }

    public h(Context context) {
        this.f1151a = context.getApplicationContext();
    }

    public h(l lVar) {
        this.f1152b = null;
        this.f1151a = lVar;
    }

    public h() {
        this.f1151a = new CopyOnWriteArraySet();
    }
}
