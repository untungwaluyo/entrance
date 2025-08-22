package com.google.android.gms.internal.measurement;

import S3.a;
import S3.b;
import S3.c;
import S3.d;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import u.e;
import u.i;

/* renamed from: com.google.android.gms.internal.measurement.v2  reason: case insensitive filesystem */
public final class C0624v2 implements d, C0644z2 {

    /* renamed from: b  reason: collision with root package name */
    public static final C0545f2 f13658b = new C0545f2(4);

    /* renamed from: a  reason: collision with root package name */
    public final Object f13659a;

    public /* synthetic */ C0624v2(Object obj) {
        this.f13659a = obj;
    }

    public boolean a(Class cls) {
        for (int i6 = 0; i6 < 2; i6++) {
            if (((C0644z2[]) this.f13659a)[i6].a(cls)) {
                return true;
            }
        }
        return false;
    }

    public H2 b(Class cls) {
        for (int i6 = 0; i6 < 2; i6++) {
            C0644z2 z2Var = ((C0644z2[]) this.f13659a)[i6];
            if (z2Var.a(cls)) {
                return z2Var.b(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    public void c(int i6, List list) {
        for (int i9 = 0; i9 < list.size(); i9++) {
            Z1 z12 = (Z1) this.f13659a;
            z12.Y((i6 << 3) | 2);
            z12.d0((String) list.get(i9));
        }
    }

    public void d(int i6, List list) {
        for (int i9 = 0; i9 < list.size(); i9++) {
            Z1 z12 = (Z1) this.f13659a;
            z12.Y((i6 << 3) | 2);
            z12.V((Y1) list.get(i9));
        }
    }

    public void e(int i6, C0611t tVar, C0634x2 x2Var) {
        for (Map.Entry entry : x2Var.entrySet()) {
            Z1 z12 = (Z1) this.f13659a;
            z12.P(i6, 2);
            z12.Y(C0629w2.b(tVar, entry.getKey(), entry.getValue()));
            C0629w2.a(z12, tVar, entry.getKey(), entry.getValue());
        }
    }

    /* JADX WARNING: type inference failed for: r3v4, types: [u.i] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:39:0x0082 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object f() {
        /*
            r8 = this;
            java.lang.Object r0 = r8.f13659a
            com.google.android.gms.internal.measurement.F1 r0 = (com.google.android.gms.internal.measurement.F1) r0
            android.content.ContentResolver r1 = r0.f13229a
            android.net.Uri r3 = r0.f13230b
            android.content.ContentProviderClient r0 = r1.acquireUnstableContentProviderClient(r3)
            if (r0 != 0) goto L_0x0014
            java.util.Map r0 = java.util.Collections.emptyMap()
            goto L_0x0087
        L_0x0014:
            java.lang.String[] r4 = com.google.android.gms.internal.measurement.F1.f13228i     // Catch:{ RemoteException -> 0x0082 }
            r7 = 0
            r5 = 0
            r6 = 0
            r2 = r0
            android.database.Cursor r1 = r2.query(r3, r4, r5, r6, r7)     // Catch:{ RemoteException -> 0x0082 }
            if (r1 != 0) goto L_0x002b
            java.util.Map r1 = java.util.Collections.emptyMap()     // Catch:{ all -> 0x0029 }
        L_0x0024:
            r0.release()
            r0 = r1
            goto L_0x0087
        L_0x0029:
            r2 = move-exception
            goto L_0x0077
        L_0x002b:
            int r2 = r1.getCount()     // Catch:{ all -> 0x0029 }
            if (r2 != 0) goto L_0x003f
            java.util.Map r2 = java.util.Collections.emptyMap()     // Catch:{ all -> 0x0029 }
        L_0x0035:
            r1.close()     // Catch:{ RemoteException -> 0x0082 }
            r0.release()
            r0 = r2
            goto L_0x0087
        L_0x003d:
            r1 = move-exception
            goto L_0x0088
        L_0x003f:
            r3 = 256(0x100, float:3.59E-43)
            if (r2 > r3) goto L_0x0049
            u.e r3 = new u.e     // Catch:{ all -> 0x0029 }
            r3.<init>(r2)     // Catch:{ all -> 0x0029 }
            goto L_0x0050
        L_0x0049:
            java.util.HashMap r3 = new java.util.HashMap     // Catch:{ all -> 0x0029 }
            r4 = 1065353216(0x3f800000, float:1.0)
            r3.<init>(r2, r4)     // Catch:{ all -> 0x0029 }
        L_0x0050:
            boolean r2 = r1.moveToNext()     // Catch:{ all -> 0x0029 }
            if (r2 == 0) goto L_0x0064
            r2 = 0
            java.lang.String r2 = r1.getString(r2)     // Catch:{ all -> 0x0029 }
            r4 = 1
            java.lang.String r4 = r1.getString(r4)     // Catch:{ all -> 0x0029 }
            r3.put(r2, r4)     // Catch:{ all -> 0x0029 }
            goto L_0x0050
        L_0x0064:
            boolean r2 = r1.isAfterLast()     // Catch:{ all -> 0x0029 }
            if (r2 != 0) goto L_0x006f
            java.util.Map r2 = java.util.Collections.emptyMap()     // Catch:{ all -> 0x0029 }
            goto L_0x0035
        L_0x006f:
            r1.close()     // Catch:{ RemoteException -> 0x0082 }
            r0.release()
            r0 = r3
            goto L_0x0087
        L_0x0077:
            if (r1 == 0) goto L_0x0081
            r1.close()     // Catch:{ all -> 0x007d }
            goto L_0x0081
        L_0x007d:
            r1 = move-exception
            r2.addSuppressed(r1)     // Catch:{ RemoteException -> 0x0082 }
        L_0x0081:
            throw r2     // Catch:{ RemoteException -> 0x0082 }
        L_0x0082:
            java.util.Map r1 = java.util.Collections.emptyMap()     // Catch:{ all -> 0x003d }
            goto L_0x0024
        L_0x0087:
            return r0
        L_0x0088:
            r0.release()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C0624v2.f():java.lang.Object");
    }

    public void g(int i6, int i9) {
        ((Z1) this.f13659a).S(i6, i9);
    }

    public Object get() {
        b bVar;
        StrictMode.ThreadPolicy allowThreadDiskReads;
        b bVar2;
        BufferedReader bufferedReader;
        Object obj = N1.f13295g;
        Context context = (Context) this.f13659a;
        b bVar3 = J1.f13258a;
        if (bVar3 == null) {
            synchronized (J1.class) {
                try {
                    bVar3 = J1.f13258a;
                    if (bVar3 == null) {
                        String str = Build.TYPE;
                        String str2 = Build.TAGS;
                        e eVar = M1.f13285a;
                        if (!str.equals("eng")) {
                            if (str.equals("userdebug")) {
                            }
                            bVar = a.f5276a;
                            J1.f13258a = bVar;
                            bVar3 = bVar;
                        }
                        if (!str2.contains("dev-keys")) {
                            if (str2.contains("test-keys")) {
                            }
                            bVar = a.f5276a;
                            J1.f13258a = bVar;
                            bVar3 = bVar;
                        }
                        if (D1.a() && !context.isDeviceProtectedStorage()) {
                            context = context.createDeviceProtectedStorageContext();
                        }
                        allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        StrictMode.allowThreadDiskWrites();
                        try {
                            File file = new File(context.getDir("phenotype_hermetic", 0), "overrides.txt");
                            if (file.exists()) {
                                bVar2 = new c(file);
                            } else {
                                bVar2 = a.f5276a;
                            }
                        } catch (RuntimeException unused) {
                            bVar2 = a.f5276a;
                        }
                        if (bVar2.b()) {
                            File file2 = (File) bVar2.a();
                            try {
                                bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file2)));
                                i iVar = new i(0);
                                HashMap hashMap = new HashMap();
                                while (true) {
                                    String readLine = bufferedReader.readLine();
                                    if (readLine == null) {
                                        break;
                                    }
                                    String[] split = readLine.split(" ", 3);
                                    if (split.length != 3) {
                                        new StringBuilder(readLine.length() + 9);
                                    } else {
                                        String str3 = new String(split[0]);
                                        String decode = Uri.decode(new String(split[1]));
                                        String str4 = (String) hashMap.get(split[2]);
                                        if (str4 == null) {
                                            String str5 = new String(split[2]);
                                            str4 = Uri.decode(str5);
                                            if (str4.length() < 1024 || str4 == str5) {
                                                hashMap.put(str5, str4);
                                            }
                                        }
                                        i iVar2 = (i) iVar.get(str3);
                                        if (iVar2 == null) {
                                            iVar2 = new i(0);
                                            iVar.put(str3, iVar2);
                                        }
                                        iVar2.put(decode, str4);
                                    }
                                }
                                new StringBuilder(file2.toString().length() + 28 + String.valueOf(context.getPackageName()).length());
                                G1 g12 = new G1(iVar);
                                bufferedReader.close();
                                bVar = new c(g12);
                            } catch (IOException e9) {
                                throw new RuntimeException(e9);
                            } catch (Throwable th) {
                                th.addSuppressed(th);
                            }
                        } else {
                            bVar = a.f5276a;
                        }
                        StrictMode.setThreadPolicy(allowThreadDiskReads);
                        J1.f13258a = bVar;
                        bVar3 = bVar;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return bVar3;
        throw th;
    }

    public void h(int i6, long j) {
        ((Z1) this.f13659a).T(i6, j);
    }

    public void i(int i6, long j) {
        ((Z1) this.f13659a).U(i6, j);
    }

    public void j(int i6, float f9) {
        ((Z1) this.f13659a).S(i6, Float.floatToRawIntBits(f9));
    }

    public void k(int i6, double d9) {
        ((Z1) this.f13659a).U(i6, Double.doubleToRawLongBits(d9));
    }

    public void l(int i6, int i9) {
        ((Z1) this.f13659a).Q(i6, i9);
    }

    public void m(int i6, long j) {
        ((Z1) this.f13659a).T(i6, j);
    }

    public void n(int i6, int i9) {
        ((Z1) this.f13659a).Q(i6, i9);
    }

    public void o(int i6, long j) {
        ((Z1) this.f13659a).U(i6, j);
    }

    public void p(int i6, int i9) {
        ((Z1) this.f13659a).S(i6, i9);
    }

    public void q(int i6, boolean z9) {
        Z1 z12 = (Z1) this.f13659a;
        z12.Y(i6 << 3);
        z12.W(z9 ? (byte) 1 : 0);
    }

    public void r(int i6, Y1 y12) {
        Z1 z12 = (Z1) this.f13659a;
        z12.Y((i6 << 3) | 2);
        z12.V(y12);
    }

    public void s(int i6, int i9) {
        ((Z1) this.f13659a).R(i6, i9);
    }

    public void t(int i6, int i9) {
        ((Z1) this.f13659a).R(i6, (i9 >> 31) ^ (i9 + i9));
    }

    public void u(int i6, long j) {
        ((Z1) this.f13659a).T(i6, (j >> 63) ^ (j + j));
    }

    public void v(int i6, Object obj, I2 i22) {
        S1 s12 = (S1) obj;
        Z1 z12 = (Z1) this.f13659a;
        z12.Y((i6 << 3) | 2);
        z12.Y(s12.b(i22));
        i22.g(s12, z12.f13400e);
    }

    public void w(int i6, Object obj, I2 i22) {
        Z1 z12 = (Z1) this.f13659a;
        z12.P(i6, 3);
        i22.g((S1) obj, z12.f13400e);
        z12.P(i6, 4);
    }

    public C0624v2(int i6) {
        switch (i6) {
            case 1:
                this.f13659a = new HashMap();
                return;
            default:
                F2 f22 = F2.f13236c;
                C0624v2 v2Var = new C0624v2((Object) new C0644z2[]{C0545f2.f13536b, f13658b});
                Charset charset = C0590o2.f13600a;
                this.f13659a = v2Var;
                return;
        }
    }

    public C0624v2(Z1 z12) {
        Charset charset = C0590o2.f13600a;
        this.f13659a = z12;
        z12.f13400e = this;
    }
}
