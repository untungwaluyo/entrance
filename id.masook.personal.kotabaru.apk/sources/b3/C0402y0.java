package b3;

import E1.a;
import E2.j;
import F2.h;
import I0.N;
import I2.D;
import M2.b;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.media.g;
import com.google.android.gms.internal.measurement.C0631x;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: b3.y0  reason: case insensitive filesystem */
public final class C0402y0 extends C0631x implements K {

    /* renamed from: g  reason: collision with root package name */
    public final K1 f8814g;

    /* renamed from: h  reason: collision with root package name */
    public Boolean f8815h;

    /* renamed from: i  reason: collision with root package name */
    public String f8816i = null;

    public C0402y0(K1 k12) {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
        D.g(k12);
        this.f8814g = k12;
    }

    public final String A(R1 r12) {
        g(r12);
        K1 k12 = this.f8814g;
        try {
            return (String) k12.c().t(new C0392t0(k12, r12)).get(30000, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e9) {
            Y a3 = k12.a();
            a3.f8421g.c(Y.u(r12.f8352a), e9, "Failed to get app instance id. appId");
            return null;
        }
    }

    public final void B(R1 r12) {
        D.d(r12.f8352a);
        D.g(r12.f8369s);
        e(new C0394u0(this, r12, 5, false));
    }

    public final void C(R1 r12) {
        D.d(r12.f8352a);
        D.g(r12.f8369s);
        e(new C0394u0(this, r12, 6, false));
    }

    public final void D(R1 r12, Bundle bundle, M m4) {
        g(r12);
        String str = r12.f8352a;
        D.g(str);
        this.f8814g.c().v(new g(this, r12, bundle, m4, str));
    }

    public final void F(C0347e eVar, R1 r12) {
        D.g(eVar);
        D.g(eVar.f8540c);
        g(r12);
        C0347e eVar2 = new C0347e(eVar);
        eVar2.f8538a = r12.f8352a;
        P(new j(this, eVar2, r12));
    }

    public final List G(String str, String str2, boolean z9, R1 r12) {
        g(r12);
        String str3 = r12.f8352a;
        D.g(str3);
        K1 k12 = this.f8814g;
        try {
            List<N1> list = (List) k12.c().t(new C0398w0(this, str3, str, str2, 0)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (N1 n1 : list) {
                if (!z9) {
                    if (!P1.L(n1.f8292c)) {
                    }
                }
                arrayList.add(new M1(n1));
            }
            return arrayList;
        } catch (InterruptedException e9) {
            e = e9;
            Y a3 = k12.a();
            a3.f8421g.c(Y.u(str3), e, "Failed to query user properties. appId");
            return Collections.emptyList();
        } catch (ExecutionException e10) {
            e = e10;
            Y a32 = k12.a();
            a32.f8421g.c(Y.u(str3), e, "Failed to query user properties. appId");
            return Collections.emptyList();
        }
    }

    public final void H(R1 r12) {
        g(r12);
        P(new C0394u0(this, r12, 1));
    }

    public final void J(R1 r12) {
        g(r12);
        P(new C0394u0(this, r12, 0));
    }

    public final void K(R1 r12) {
        String str = r12.f8352a;
        D.d(str);
        O(str, false);
        P(new C0394u0(this, r12, 3));
    }

    public final void L(M1 m12, R1 r12) {
        D.g(m12);
        g(r12);
        P(new j(this, m12, r12));
    }

    public final void M(C0397w wVar, R1 r12) {
        D.g(wVar);
        g(r12);
        P(new j(this, wVar, r12));
    }

    public final void O(String str, boolean z9) {
        boolean isEmpty = TextUtils.isEmpty(str);
        K1 k12 = this.f8814g;
        if (!isEmpty) {
            if (z9) {
                try {
                    if (this.f8815h == null) {
                        boolean z10 = true;
                        if (!"com.google.android.gms".equals(this.f8816i)) {
                            Context context = k12.f8246l.f8732a;
                            if (b.d(context, "com.google.android.gms", Binder.getCallingUid())) {
                                try {
                                    PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.google.android.gms", 64);
                                    h b9 = h.b(context);
                                    b9.getClass();
                                    if (packageInfo != null) {
                                        if (!h.f(packageInfo, false)) {
                                            if (h.f(packageInfo, true) && F2.g.a((Context) b9.f1151a)) {
                                            }
                                        }
                                    }
                                } catch (PackageManager.NameNotFoundException unused) {
                                    Log.isLoggable("UidVerifier", 3);
                                }
                            }
                            if (!h.b(k12.f8246l.f8732a).d(Binder.getCallingUid())) {
                                z10 = false;
                            }
                        }
                        this.f8815h = Boolean.valueOf(z10);
                    }
                    if (this.f8815h.booleanValue()) {
                        return;
                    }
                } catch (SecurityException e9) {
                    Y a3 = k12.a();
                    a3.f8421g.b(Y.u(str), "Measurement Service called with invalid calling package. appId");
                    throw e9;
                }
            }
            if (this.f8816i == null) {
                Context context2 = k12.f8246l.f8732a;
                int callingUid = Binder.getCallingUid();
                AtomicBoolean atomicBoolean = F2.g.f1145a;
                if (b.d(context2, str, callingUid)) {
                    this.f8816i = str;
                }
            }
            if (!str.equals(this.f8816i)) {
                throw new SecurityException("Unknown calling package name '" + str + "'.");
            }
            return;
        }
        k12.a().f8421g.a("Measurement Service called without app package");
        throw new SecurityException("Measurement Service called without app package");
    }

    public final void P(Runnable runnable) {
        K1 k12 = this.f8814g;
        if (k12.c().s()) {
            runnable.run();
        } else {
            k12.c().v(runnable);
        }
    }

    /* JADX WARNING: type inference failed for: r2v0 */
    /* JADX WARNING: type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARNING: type inference failed for: r2v2 */
    /* JADX WARNING: type inference failed for: r2v9, types: [b3.O] */
    /* JADX WARNING: type inference failed for: r2v11 */
    /* JADX WARNING: type inference failed for: r2v14, types: [b3.M] */
    /* JADX WARNING: type inference failed for: r2v16 */
    /* JADX WARNING: type inference failed for: r2v19 */
    /* JADX WARNING: type inference failed for: r2v20 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean d(int r12, android.os.Parcel r13, android.os.Parcel r14) {
        /*
            r11 = this;
            r0 = 3
            b3.K1 r1 = r11.f8814g
            r2 = 0
            r3 = 0
            r4 = 1
            switch(r12) {
                case 1: goto L_0x03ae;
                case 2: goto L_0x0394;
                case 3: goto L_0x0009;
                case 4: goto L_0x0382;
                case 5: goto L_0x035b;
                case 6: goto L_0x0349;
                case 7: goto L_0x02d2;
                case 8: goto L_0x0009;
                case 9: goto L_0x02b7;
                case 10: goto L_0x029b;
                case 11: goto L_0x0284;
                case 12: goto L_0x0269;
                case 13: goto L_0x023a;
                case 14: goto L_0x0212;
                case 15: goto L_0x01ee;
                case 16: goto L_0x01cf;
                case 17: goto L_0x01b4;
                case 18: goto L_0x01a1;
                case 19: goto L_0x0186;
                case 20: goto L_0x0173;
                case 21: goto L_0x0152;
                case 22: goto L_0x0009;
                case 23: goto L_0x0009;
                case 24: goto L_0x00ca;
                case 25: goto L_0x00b7;
                case 26: goto L_0x00a4;
                case 27: goto L_0x0091;
                case 28: goto L_0x0009;
                case 29: goto L_0x005b;
                case 30: goto L_0x0040;
                case 31: goto L_0x000a;
                default: goto L_0x0009;
            }
        L_0x0009:
            return r3
        L_0x000a:
            android.os.Parcelable$Creator<b3.R1> r12 = b3.R1.CREATOR
            android.os.Parcelable r12 = com.google.android.gms.internal.measurement.C0636y.a(r13, r12)
            b3.R1 r12 = (b3.R1) r12
            android.os.Parcelable$Creator r1 = android.os.Bundle.CREATOR
            android.os.Parcelable r1 = com.google.android.gms.internal.measurement.C0636y.a(r13, r1)
            android.os.Bundle r1 = (android.os.Bundle) r1
            android.os.IBinder r3 = r13.readStrongBinder()
            if (r3 != 0) goto L_0x0021
            goto L_0x0035
        L_0x0021:
            java.lang.String r2 = "com.google.android.gms.measurement.internal.ITriggerUrisCallback"
            android.os.IInterface r5 = r3.queryLocalInterface(r2)
            boolean r6 = r5 instanceof b3.M
            if (r6 == 0) goto L_0x002f
            r2 = r5
            b3.M r2 = (b3.M) r2
            goto L_0x0035
        L_0x002f:
            b3.L r5 = new b3.L
            r5.<init>(r3, r2, r0)
            r2 = r5
        L_0x0035:
            com.google.android.gms.internal.measurement.C0636y.d(r13)
            r11.D(r12, r1, r2)
            r14.writeNoException()
            goto L_0x03c7
        L_0x0040:
            android.os.Parcelable$Creator<b3.R1> r12 = b3.R1.CREATOR
            android.os.Parcelable r12 = com.google.android.gms.internal.measurement.C0636y.a(r13, r12)
            b3.R1 r12 = (b3.R1) r12
            android.os.Parcelable$Creator<b3.d> r0 = b3.C0344d.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.measurement.C0636y.a(r13, r0)
            b3.d r0 = (b3.C0344d) r0
            com.google.android.gms.internal.measurement.C0636y.d(r13)
            r11.q(r12, r0)
            r14.writeNoException()
            goto L_0x03c7
        L_0x005b:
            android.os.Parcelable$Creator<b3.R1> r12 = b3.R1.CREATOR
            android.os.Parcelable r12 = com.google.android.gms.internal.measurement.C0636y.a(r13, r12)
            b3.R1 r12 = (b3.R1) r12
            android.os.Parcelable$Creator<b3.D1> r1 = b3.D1.CREATOR
            android.os.Parcelable r1 = com.google.android.gms.internal.measurement.C0636y.a(r13, r1)
            b3.D1 r1 = (b3.D1) r1
            android.os.IBinder r3 = r13.readStrongBinder()
            if (r3 != 0) goto L_0x0072
            goto L_0x0086
        L_0x0072:
            java.lang.String r2 = "com.google.android.gms.measurement.internal.IUploadBatchesCallback"
            android.os.IInterface r5 = r3.queryLocalInterface(r2)
            boolean r6 = r5 instanceof b3.O
            if (r6 == 0) goto L_0x0080
            r2 = r5
            b3.O r2 = (b3.O) r2
            goto L_0x0086
        L_0x0080:
            b3.N r5 = new b3.N
            r5.<init>(r3, r2, r0)
            r2 = r5
        L_0x0086:
            com.google.android.gms.internal.measurement.C0636y.d(r13)
            r11.i(r12, r1, r2)
            r14.writeNoException()
            goto L_0x03c7
        L_0x0091:
            android.os.Parcelable$Creator<b3.R1> r12 = b3.R1.CREATOR
            android.os.Parcelable r12 = com.google.android.gms.internal.measurement.C0636y.a(r13, r12)
            b3.R1 r12 = (b3.R1) r12
            com.google.android.gms.internal.measurement.C0636y.d(r13)
            r11.H(r12)
            r14.writeNoException()
            goto L_0x03c7
        L_0x00a4:
            android.os.Parcelable$Creator<b3.R1> r12 = b3.R1.CREATOR
            android.os.Parcelable r12 = com.google.android.gms.internal.measurement.C0636y.a(r13, r12)
            b3.R1 r12 = (b3.R1) r12
            com.google.android.gms.internal.measurement.C0636y.d(r13)
            r11.B(r12)
            r14.writeNoException()
            goto L_0x03c7
        L_0x00b7:
            android.os.Parcelable$Creator<b3.R1> r12 = b3.R1.CREATOR
            android.os.Parcelable r12 = com.google.android.gms.internal.measurement.C0636y.a(r13, r12)
            b3.R1 r12 = (b3.R1) r12
            com.google.android.gms.internal.measurement.C0636y.d(r13)
            r11.C(r12)
            r14.writeNoException()
            goto L_0x03c7
        L_0x00ca:
            android.os.Parcelable$Creator<b3.R1> r12 = b3.R1.CREATOR
            android.os.Parcelable r12 = com.google.android.gms.internal.measurement.C0636y.a(r13, r12)
            b3.R1 r12 = (b3.R1) r12
            android.os.Parcelable$Creator r0 = android.os.Bundle.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.measurement.C0636y.a(r13, r0)
            android.os.Bundle r0 = (android.os.Bundle) r0
            com.google.android.gms.internal.measurement.C0636y.d(r13)
            r11.g(r12)
            java.lang.String r13 = r12.f8352a
            I2.D.g(r13)
            b3.g r5 = r1.d0()
            b3.G r6 = b3.H.Z0
            boolean r2 = r5.w(r2, r6)
            java.lang.String r5 = "Failed to get trigger URIs. appId"
            if (r2 == 0) goto L_0x0122
            b3.p0 r2 = r1.c()
            b3.x0 r6 = new b3.x0
            r6.<init>(r11, r12, r0, r3)
            b3.n0 r12 = r2.u(r6)
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ TimeoutException -> 0x010f, InterruptedException -> 0x010d, ExecutionException -> 0x010b }
            r2 = 10000(0x2710, double:4.9407E-320)
            java.lang.Object r12 = r12.get(r2, r0)     // Catch:{ TimeoutException -> 0x010f, InterruptedException -> 0x010d, ExecutionException -> 0x010b }
            java.util.List r12 = (java.util.List) r12     // Catch:{ TimeoutException -> 0x010f, InterruptedException -> 0x010d, ExecutionException -> 0x010b }
            goto L_0x014a
        L_0x010b:
            r12 = move-exception
            goto L_0x0110
        L_0x010d:
            r12 = move-exception
            goto L_0x0110
        L_0x010f:
            r12 = move-exception
        L_0x0110:
            b3.Y r0 = r1.a()
            b3.X r13 = b3.Y.u(r13)
            b3.W r0 = r0.f8421g
            r0.c(r13, r12, r5)
            java.util.List r12 = java.util.Collections.emptyList()
            goto L_0x014a
        L_0x0122:
            b3.p0 r2 = r1.c()
            b3.x0 r3 = new b3.x0
            r3.<init>(r11, r12, r0, r4)
            b3.n0 r12 = r2.t(r3)
            java.lang.Object r12 = r12.get()     // Catch:{ InterruptedException -> 0x0138, ExecutionException -> 0x0136 }
            java.util.List r12 = (java.util.List) r12     // Catch:{ InterruptedException -> 0x0138, ExecutionException -> 0x0136 }
            goto L_0x014a
        L_0x0136:
            r12 = move-exception
            goto L_0x0139
        L_0x0138:
            r12 = move-exception
        L_0x0139:
            b3.Y r0 = r1.a()
            b3.X r13 = b3.Y.u(r13)
            b3.W r0 = r0.f8421g
            r0.c(r13, r12, r5)
            java.util.List r12 = java.util.Collections.emptyList()
        L_0x014a:
            r14.writeNoException()
            r14.writeTypedList(r12)
            goto L_0x03c7
        L_0x0152:
            android.os.Parcelable$Creator<b3.R1> r12 = b3.R1.CREATOR
            android.os.Parcelable r12 = com.google.android.gms.internal.measurement.C0636y.a(r13, r12)
            b3.R1 r12 = (b3.R1) r12
            com.google.android.gms.internal.measurement.C0636y.d(r13)
            b3.i r12 = r11.n(r12)
            r14.writeNoException()
            if (r12 != 0) goto L_0x016b
            r14.writeInt(r3)
            goto L_0x03c7
        L_0x016b:
            r14.writeInt(r4)
            r12.writeToParcel(r14, r4)
            goto L_0x03c7
        L_0x0173:
            android.os.Parcelable$Creator<b3.R1> r12 = b3.R1.CREATOR
            android.os.Parcelable r12 = com.google.android.gms.internal.measurement.C0636y.a(r13, r12)
            b3.R1 r12 = (b3.R1) r12
            com.google.android.gms.internal.measurement.C0636y.d(r13)
            r11.w(r12)
            r14.writeNoException()
            goto L_0x03c7
        L_0x0186:
            android.os.Parcelable$Creator r12 = android.os.Bundle.CREATOR
            android.os.Parcelable r12 = com.google.android.gms.internal.measurement.C0636y.a(r13, r12)
            android.os.Bundle r12 = (android.os.Bundle) r12
            android.os.Parcelable$Creator<b3.R1> r0 = b3.R1.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.measurement.C0636y.a(r13, r0)
            b3.R1 r0 = (b3.R1) r0
            com.google.android.gms.internal.measurement.C0636y.d(r13)
            r11.k(r12, r0)
            r14.writeNoException()
            goto L_0x03c7
        L_0x01a1:
            android.os.Parcelable$Creator<b3.R1> r12 = b3.R1.CREATOR
            android.os.Parcelable r12 = com.google.android.gms.internal.measurement.C0636y.a(r13, r12)
            b3.R1 r12 = (b3.R1) r12
            com.google.android.gms.internal.measurement.C0636y.d(r13)
            r11.K(r12)
            r14.writeNoException()
            goto L_0x03c7
        L_0x01b4:
            java.lang.String r12 = r13.readString()
            java.lang.String r0 = r13.readString()
            java.lang.String r1 = r13.readString()
            com.google.android.gms.internal.measurement.C0636y.d(r13)
            java.util.List r12 = r11.z(r12, r0, r1)
            r14.writeNoException()
            r14.writeTypedList(r12)
            goto L_0x03c7
        L_0x01cf:
            java.lang.String r12 = r13.readString()
            java.lang.String r0 = r13.readString()
            android.os.Parcelable$Creator<b3.R1> r1 = b3.R1.CREATOR
            android.os.Parcelable r1 = com.google.android.gms.internal.measurement.C0636y.a(r13, r1)
            b3.R1 r1 = (b3.R1) r1
            com.google.android.gms.internal.measurement.C0636y.d(r13)
            java.util.List r12 = r11.y(r12, r0, r1)
            r14.writeNoException()
            r14.writeTypedList(r12)
            goto L_0x03c7
        L_0x01ee:
            java.lang.String r12 = r13.readString()
            java.lang.String r0 = r13.readString()
            java.lang.String r1 = r13.readString()
            java.lang.ClassLoader r2 = com.google.android.gms.internal.measurement.C0636y.f13726a
            int r2 = r13.readInt()
            if (r2 == 0) goto L_0x0203
            r3 = 1
        L_0x0203:
            com.google.android.gms.internal.measurement.C0636y.d(r13)
            java.util.List r12 = r11.j(r12, r0, r1, r3)
            r14.writeNoException()
            r14.writeTypedList(r12)
            goto L_0x03c7
        L_0x0212:
            java.lang.String r12 = r13.readString()
            java.lang.String r0 = r13.readString()
            java.lang.ClassLoader r1 = com.google.android.gms.internal.measurement.C0636y.f13726a
            int r1 = r13.readInt()
            if (r1 == 0) goto L_0x0223
            r3 = 1
        L_0x0223:
            android.os.Parcelable$Creator<b3.R1> r1 = b3.R1.CREATOR
            android.os.Parcelable r1 = com.google.android.gms.internal.measurement.C0636y.a(r13, r1)
            b3.R1 r1 = (b3.R1) r1
            com.google.android.gms.internal.measurement.C0636y.d(r13)
            java.util.List r12 = r11.G(r12, r0, r3, r1)
            r14.writeNoException()
            r14.writeTypedList(r12)
            goto L_0x03c7
        L_0x023a:
            android.os.Parcelable$Creator<b3.e> r12 = b3.C0347e.CREATOR
            android.os.Parcelable r12 = com.google.android.gms.internal.measurement.C0636y.a(r13, r12)
            b3.e r12 = (b3.C0347e) r12
            com.google.android.gms.internal.measurement.C0636y.d(r13)
            I2.D.g(r12)
            b3.M1 r13 = r12.f8540c
            I2.D.g(r13)
            java.lang.String r13 = r12.f8538a
            I2.D.d(r13)
            java.lang.String r13 = r12.f8538a
            r11.O(r13, r4)
            b3.e r13 = new b3.e
            r13.<init>(r12)
            U3.a r12 = new U3.a
            r12.<init>((b3.C0402y0) r11, (b3.C0347e) r13)
            r11.P(r12)
            r14.writeNoException()
            goto L_0x03c7
        L_0x0269:
            android.os.Parcelable$Creator<b3.e> r12 = b3.C0347e.CREATOR
            android.os.Parcelable r12 = com.google.android.gms.internal.measurement.C0636y.a(r13, r12)
            b3.e r12 = (b3.C0347e) r12
            android.os.Parcelable$Creator<b3.R1> r0 = b3.R1.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.measurement.C0636y.a(r13, r0)
            b3.R1 r0 = (b3.R1) r0
            com.google.android.gms.internal.measurement.C0636y.d(r13)
            r11.F(r12, r0)
            r14.writeNoException()
            goto L_0x03c7
        L_0x0284:
            android.os.Parcelable$Creator<b3.R1> r12 = b3.R1.CREATOR
            android.os.Parcelable r12 = com.google.android.gms.internal.measurement.C0636y.a(r13, r12)
            b3.R1 r12 = (b3.R1) r12
            com.google.android.gms.internal.measurement.C0636y.d(r13)
            java.lang.String r12 = r11.A(r12)
            r14.writeNoException()
            r14.writeString(r12)
            goto L_0x03c7
        L_0x029b:
            long r7 = r13.readLong()
            java.lang.String r6 = r13.readString()
            java.lang.String r9 = r13.readString()
            java.lang.String r10 = r13.readString()
            com.google.android.gms.internal.measurement.C0636y.d(r13)
            r5 = r11
            r5.l(r6, r7, r9, r10)
            r14.writeNoException()
            goto L_0x03c7
        L_0x02b7:
            android.os.Parcelable$Creator<b3.w> r12 = b3.C0397w.CREATOR
            android.os.Parcelable r12 = com.google.android.gms.internal.measurement.C0636y.a(r13, r12)
            b3.w r12 = (b3.C0397w) r12
            java.lang.String r0 = r13.readString()
            com.google.android.gms.internal.measurement.C0636y.d(r13)
            byte[] r12 = r11.x(r12, r0)
            r14.writeNoException()
            r14.writeByteArray(r12)
            goto L_0x03c7
        L_0x02d2:
            android.os.Parcelable$Creator<b3.R1> r12 = b3.R1.CREATOR
            android.os.Parcelable r12 = com.google.android.gms.internal.measurement.C0636y.a(r13, r12)
            b3.R1 r12 = (b3.R1) r12
            int r0 = r13.readInt()
            if (r0 == 0) goto L_0x02e1
            r3 = 1
        L_0x02e1:
            com.google.android.gms.internal.measurement.C0636y.d(r13)
            r11.g(r12)
            java.lang.String r12 = r12.f8352a
            I2.D.g(r12)
            b3.p0 r13 = r1.c()
            b3.t0 r0 = new b3.t0
            r0.<init>((b3.C0402y0) r11, (java.lang.String) r12)
            b3.n0 r13 = r13.t(r0)
            java.lang.Object r13 = r13.get()     // Catch:{ InterruptedException -> 0x0325, ExecutionException -> 0x0323 }
            java.util.List r13 = (java.util.List) r13     // Catch:{ InterruptedException -> 0x0325, ExecutionException -> 0x0323 }
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch:{ InterruptedException -> 0x0325, ExecutionException -> 0x0323 }
            int r5 = r13.size()     // Catch:{ InterruptedException -> 0x0325, ExecutionException -> 0x0323 }
            r0.<init>(r5)     // Catch:{ InterruptedException -> 0x0325, ExecutionException -> 0x0323 }
            java.util.Iterator r13 = r13.iterator()     // Catch:{ InterruptedException -> 0x0325, ExecutionException -> 0x0323 }
        L_0x030c:
            boolean r5 = r13.hasNext()     // Catch:{ InterruptedException -> 0x0325, ExecutionException -> 0x0323 }
            if (r5 == 0) goto L_0x0330
            java.lang.Object r5 = r13.next()     // Catch:{ InterruptedException -> 0x0325, ExecutionException -> 0x0323 }
            b3.N1 r5 = (b3.N1) r5     // Catch:{ InterruptedException -> 0x0325, ExecutionException -> 0x0323 }
            if (r3 != 0) goto L_0x0327
            java.lang.String r6 = r5.f8292c     // Catch:{ InterruptedException -> 0x0325, ExecutionException -> 0x0323 }
            boolean r6 = b3.P1.L(r6)     // Catch:{ InterruptedException -> 0x0325, ExecutionException -> 0x0323 }
            if (r6 != 0) goto L_0x030c
            goto L_0x0327
        L_0x0323:
            r13 = move-exception
            goto L_0x0332
        L_0x0325:
            r13 = move-exception
            goto L_0x0332
        L_0x0327:
            b3.M1 r6 = new b3.M1     // Catch:{ InterruptedException -> 0x0325, ExecutionException -> 0x0323 }
            r6.<init>(r5)     // Catch:{ InterruptedException -> 0x0325, ExecutionException -> 0x0323 }
            r0.add(r6)     // Catch:{ InterruptedException -> 0x0325, ExecutionException -> 0x0323 }
            goto L_0x030c
        L_0x0330:
            r2 = r0
            goto L_0x0341
        L_0x0332:
            b3.Y r0 = r1.a()
            b3.X r12 = b3.Y.u(r12)
            java.lang.String r1 = "Failed to get user properties. appId"
            b3.W r0 = r0.f8421g
            r0.c(r12, r13, r1)
        L_0x0341:
            r14.writeNoException()
            r14.writeTypedList(r2)
            goto L_0x03c7
        L_0x0349:
            android.os.Parcelable$Creator<b3.R1> r12 = b3.R1.CREATOR
            android.os.Parcelable r12 = com.google.android.gms.internal.measurement.C0636y.a(r13, r12)
            b3.R1 r12 = (b3.R1) r12
            com.google.android.gms.internal.measurement.C0636y.d(r13)
            r11.v(r12)
            r14.writeNoException()
            goto L_0x03c7
        L_0x035b:
            android.os.Parcelable$Creator<b3.w> r12 = b3.C0397w.CREATOR
            android.os.Parcelable r12 = com.google.android.gms.internal.measurement.C0636y.a(r13, r12)
            b3.w r12 = (b3.C0397w) r12
            java.lang.String r0 = r13.readString()
            r13.readString()
            com.google.android.gms.internal.measurement.C0636y.d(r13)
            I2.D.g(r12)
            I2.D.d(r0)
            r11.O(r0, r4)
            E2.j r13 = new E2.j
            r13.<init>((b3.C0402y0) r11, (b3.C0397w) r12, (java.lang.String) r0)
            r11.P(r13)
            r14.writeNoException()
            goto L_0x03c7
        L_0x0382:
            android.os.Parcelable$Creator<b3.R1> r12 = b3.R1.CREATOR
            android.os.Parcelable r12 = com.google.android.gms.internal.measurement.C0636y.a(r13, r12)
            b3.R1 r12 = (b3.R1) r12
            com.google.android.gms.internal.measurement.C0636y.d(r13)
            r11.J(r12)
            r14.writeNoException()
            goto L_0x03c7
        L_0x0394:
            android.os.Parcelable$Creator<b3.M1> r12 = b3.M1.CREATOR
            android.os.Parcelable r12 = com.google.android.gms.internal.measurement.C0636y.a(r13, r12)
            b3.M1 r12 = (b3.M1) r12
            android.os.Parcelable$Creator<b3.R1> r0 = b3.R1.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.measurement.C0636y.a(r13, r0)
            b3.R1 r0 = (b3.R1) r0
            com.google.android.gms.internal.measurement.C0636y.d(r13)
            r11.L(r12, r0)
            r14.writeNoException()
            goto L_0x03c7
        L_0x03ae:
            android.os.Parcelable$Creator<b3.w> r12 = b3.C0397w.CREATOR
            android.os.Parcelable r12 = com.google.android.gms.internal.measurement.C0636y.a(r13, r12)
            b3.w r12 = (b3.C0397w) r12
            android.os.Parcelable$Creator<b3.R1> r0 = b3.R1.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.measurement.C0636y.a(r13, r0)
            b3.R1 r0 = (b3.R1) r0
            com.google.android.gms.internal.measurement.C0636y.d(r13)
            r11.M(r12, r0)
            r14.writeNoException()
        L_0x03c7:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.C0402y0.d(int, android.os.Parcel, android.os.Parcel):boolean");
    }

    public final void e(Runnable runnable) {
        K1 k12 = this.f8814g;
        if (k12.c().s()) {
            runnable.run();
        } else {
            k12.c().x(runnable);
        }
    }

    public final void g(R1 r12) {
        D.g(r12);
        String str = r12.f8352a;
        D.d(str);
        O(str, false);
        this.f8814g.j0().q(r12.f8353b);
    }

    public final void i(R1 r12, D1 d12, O o5) {
        g(r12);
        String str = r12.f8352a;
        D.g(str);
        this.f8814g.c().v(new N((Object) this, (Object) str, (Object) d12, (Object) o5, 4));
    }

    public final List j(String str, String str2, String str3, boolean z9) {
        O(str, true);
        K1 k12 = this.f8814g;
        try {
            List<N1> list = (List) k12.c().t(new C0398w0(this, str, str2, str3, 1)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (N1 n1 : list) {
                if (!z9) {
                    if (!P1.L(n1.f8292c)) {
                    }
                }
                arrayList.add(new M1(n1));
            }
            return arrayList;
        } catch (InterruptedException e9) {
            e = e9;
            Y a3 = k12.a();
            a3.f8421g.c(Y.u(str), e, "Failed to get user properties as. appId");
            return Collections.emptyList();
        } catch (ExecutionException e10) {
            e = e10;
            Y a32 = k12.a();
            a32.f8421g.c(Y.u(str), e, "Failed to get user properties as. appId");
            return Collections.emptyList();
        }
    }

    public final void k(Bundle bundle, R1 r12) {
        g(r12);
        String str = r12.f8352a;
        D.g(str);
        P(new N((Object) this, (Object) bundle, (Object) str, (Object) r12, 6));
    }

    public final void l(String str, long j, String str2, String str3) {
        P(new C0396v0(this, str2, str3, str, j));
    }

    public final C0359i n(R1 r12) {
        g(r12);
        String str = r12.f8352a;
        D.d(str);
        K1 k12 = this.f8814g;
        try {
            return (C0359i) k12.c().u(new C0392t0(this, r12)).get(10000, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e9) {
            Y a3 = k12.a();
            a3.f8421g.c(Y.u(str), e9, "Failed to get consent. appId");
            return new C0359i((Bundle) null);
        }
    }

    public final void q(R1 r12, C0344d dVar) {
        g(r12);
        P(new j(this, r12, dVar, 6));
    }

    public final void v(R1 r12) {
        g(r12);
        P(new C0394u0(this, r12, 2));
    }

    public final void w(R1 r12) {
        D.d(r12.f8352a);
        D.g(r12.f8369s);
        e(new C0394u0(this, r12, 4));
    }

    public final byte[] x(C0397w wVar, String str) {
        D.d(str);
        D.g(wVar);
        O(str, true);
        K1 k12 = this.f8814g;
        Y a3 = k12.a();
        C0389s0 s0Var = k12.f8246l;
        T t2 = s0Var.j;
        String str2 = wVar.f8794a;
        a3.f8427n.b(t2.a(str2), "Log and bundle. event");
        k12.e().getClass();
        long nanoTime = System.nanoTime() / 1000000;
        try {
            byte[] bArr = (byte[]) k12.c().u(new a(this, wVar, str)).get();
            if (bArr == null) {
                k12.a().f8421g.b(Y.u(str), "Log and bundle returned null. appId");
                bArr = new byte[0];
            }
            k12.e().getClass();
            k12.a().f8427n.d("Log and bundle processed. event, size, time_ms", s0Var.j.a(str2), Integer.valueOf(bArr.length), Long.valueOf((System.nanoTime() / 1000000) - nanoTime));
            return bArr;
        } catch (InterruptedException e9) {
            e = e9;
            Y a7 = k12.a();
            a7.f8421g.d("Failed to log and bundle. appId, event, error", Y.u(str), s0Var.j.a(str2), e);
            return null;
        } catch (ExecutionException e10) {
            e = e10;
            Y a72 = k12.a();
            a72.f8421g.d("Failed to log and bundle. appId, event, error", Y.u(str), s0Var.j.a(str2), e);
            return null;
        }
    }

    public final List y(String str, String str2, R1 r12) {
        g(r12);
        String str3 = r12.f8352a;
        D.g(str3);
        K1 k12 = this.f8814g;
        try {
            return (List) k12.c().t(new C0398w0(this, str3, str, str2, 2)).get();
        } catch (InterruptedException | ExecutionException e9) {
            k12.a().f8421g.b(e9, "Failed to get conditional user properties");
            return Collections.emptyList();
        }
    }

    public final List z(String str, String str2, String str3) {
        O(str, true);
        K1 k12 = this.f8814g;
        try {
            return (List) k12.c().t(new C0398w0(this, str, str2, str3, 3)).get();
        } catch (InterruptedException | ExecutionException e9) {
            k12.a().f8421g.b(e9, "Failed to get conditional user properties as");
            return Collections.emptyList();
        }
    }
}
