package b3;

import B0.a;
import B0.b;
import D0.d;
import E0.f;
import F2.g;
import I2.D;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import com.facebook.stetho.server.http.HttpStatus;
import com.facebook.stetho.websocket.CloseCodes;
import com.google.android.gms.internal.measurement.L;
import java.io.ByteArrayInputStream;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Random;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;
import kotlin.jvm.internal.k;

public final class P1 extends C0404z0 {
    public static final String[] j = {"firebase_", "google_", "ga_"};

    /* renamed from: k  reason: collision with root package name */
    public static final String[] f8315k = {"_err"};

    /* renamed from: d  reason: collision with root package name */
    public SecureRandom f8316d;

    /* renamed from: e  reason: collision with root package name */
    public final AtomicLong f8317e = new AtomicLong(0);

    /* renamed from: f  reason: collision with root package name */
    public int f8318f;

    /* renamed from: g  reason: collision with root package name */
    public d f8319g;

    /* renamed from: h  reason: collision with root package name */
    public Boolean f8320h;

    /* renamed from: i  reason: collision with root package name */
    public Integer f8321i = null;

    public P1(C0389s0 s0Var) {
        super(s0Var);
    }

    public static void C(O1 o12, String str, int i6, String str2, String str3, int i9) {
        Bundle bundle = new Bundle();
        g0(i6, bundle);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i6 == 6 || i6 == 7 || i6 == 2) {
            bundle.putLong("_el", (long) i9);
        }
        o12.b(str, "_err", bundle);
    }

    public static MessageDigest D() {
        int i6 = 0;
        while (i6 < 2) {
            try {
                MessageDigest instance = MessageDigest.getInstance("MD5");
                if (instance != null) {
                    return instance;
                }
                i6++;
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        return null;
    }

    public static long E(byte[] bArr) {
        D.g(bArr);
        int length = bArr.length;
        if (length > 0) {
            int i6 = length - 1;
            int i9 = 0;
            long j5 = 0;
            while (i6 >= 0 && i6 >= bArr.length - 8) {
                j5 += (((long) bArr[i6]) & 255) << i9;
                i9 += 8;
                i6--;
            }
            return j5;
        }
        throw new IllegalStateException();
    }

    public static boolean F(Context context) {
        D.g(context);
        if (Build.VERSION.SDK_INT >= 24) {
            return G(context, "com.google.android.gms.measurement.AppMeasurementJobService");
        }
        return G(context, "com.google.android.gms.measurement.AppMeasurementService");
    }

    public static boolean G(Context context, String str) {
        ServiceInfo serviceInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, str), 0)) == null || !serviceInfo.enabled) {
                return false;
            }
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static boolean J(String str) {
        String str2 = (String) H.f8193s0.a((Object) null);
        if (str2.equals("*") || Arrays.asList(str2.split(",")).contains(str)) {
            return true;
        }
        return false;
    }

    public static boolean L(String str) {
        if (TextUtils.isEmpty(str) || !str.startsWith("_")) {
            return false;
        }
        return true;
    }

    public static boolean M(String str, String[] strArr) {
        D.g(strArr);
        for (String equals : strArr) {
            if (Objects.equals(str, equals)) {
                return true;
            }
        }
        return false;
    }

    public static byte[] R(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(obtain, 0);
            return obtain.marshall();
        } finally {
            obtain.recycle();
        }
    }

    public static ArrayList c0(List list) {
        if (list == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0347e eVar = (C0347e) it.next();
            Bundle bundle = new Bundle();
            bundle.putString("app_id", eVar.f8538a);
            bundle.putString("origin", eVar.f8539b);
            bundle.putLong("creation_timestamp", eVar.f8541d);
            bundle.putString("name", eVar.f8540c.f8281b);
            Object a3 = eVar.f8540c.a();
            D.g(a3);
            F0.c(bundle, a3);
            bundle.putBoolean("active", eVar.f8542e);
            String str = eVar.f8543f;
            if (str != null) {
                bundle.putString("trigger_event_name", str);
            }
            C0397w wVar = eVar.f8544g;
            if (wVar != null) {
                bundle.putString("timed_out_event_name", wVar.f8794a);
                C0395v vVar = wVar.f8795b;
                if (vVar != null) {
                    bundle.putBundle("timed_out_event_params", vVar.f());
                }
            }
            bundle.putLong("trigger_timeout", eVar.f8545h);
            C0397w wVar2 = eVar.f8546i;
            if (wVar2 != null) {
                bundle.putString("triggered_event_name", wVar2.f8794a);
                C0395v vVar2 = wVar2.f8795b;
                if (vVar2 != null) {
                    bundle.putBundle("triggered_event_params", vVar2.f());
                }
            }
            bundle.putLong("triggered_timestamp", eVar.f8540c.f8282c);
            bundle.putLong("time_to_live", eVar.j);
            C0397w wVar3 = eVar.f8547k;
            if (wVar3 != null) {
                bundle.putString("expired_event_name", wVar3.f8794a);
                C0395v vVar3 = wVar3.f8795b;
                if (vVar3 != null) {
                    bundle.putBundle("expired_event_params", vVar3.f());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    public static boolean d0(Context context) {
        ActivityInfo receiverInfo;
        D.g(context);
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (receiverInfo = packageManager.getReceiverInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0)) == null || !receiverInfo.enabled) {
                return false;
            }
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static void e0(Y0 y02, Bundle bundle, boolean z9) {
        if (!(bundle == null || y02 == null)) {
            if (!bundle.containsKey("_sc") || z9) {
                String str = y02.f8429a;
                if (str != null) {
                    bundle.putString("_sn", str);
                } else {
                    bundle.remove("_sn");
                }
                String str2 = y02.f8430b;
                if (str2 != null) {
                    bundle.putString("_sc", str2);
                } else {
                    bundle.remove("_sc");
                }
                bundle.putLong("_si", y02.f8431c);
                return;
            }
            z9 = false;
        }
        if (bundle != null && y02 == null && z9) {
            bundle.remove("_sn");
            bundle.remove("_sc");
            bundle.remove("_si");
        }
    }

    public static final boolean g0(int i6, Bundle bundle) {
        if (bundle == null || bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", (long) i6);
        return true;
    }

    public static boolean l0(String str) {
        D.d(str);
        if (str.charAt(0) != '_' || str.equals("_ep")) {
            return true;
        }
        return false;
    }

    public static String r(String str, boolean z9, int i6) {
        if (str == null) {
            return null;
        }
        if (str.codePointCount(0, str.length()) <= i6) {
            return str;
        }
        if (z9) {
            return String.valueOf(str.substring(0, str.offsetByCodePoints(0, i6))).concat("...");
        }
        return null;
    }

    public static boolean v0(Object obj) {
        if ((obj instanceof Parcelable[]) || (obj instanceof ArrayList) || (obj instanceof Bundle)) {
            return true;
        }
        return false;
    }

    public final Object A(Object obj, String str) {
        if ("_ldl".equals(str)) {
            return h0(i0(str), obj, true, false);
        }
        return h0(i0(str), obj, false, false);
    }

    public final void B(Bundle bundle, String str, Object obj) {
        String str2;
        if (bundle != null) {
            if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof String) {
                bundle.putString(str, String.valueOf(obj));
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (obj instanceof Bundle[]) {
                bundle.putParcelableArray(str, (Bundle[]) obj);
            } else if (str != null) {
                if (obj != null) {
                    str2 = obj.getClass().getSimpleName();
                } else {
                    str2 = null;
                }
                C0389s0 s0Var = (C0389s0) this.f2148b;
                Y y8 = s0Var.f8737f;
                C0389s0.l(y8);
                y8.f8425l.c(s0Var.j.b(str), str2, "Not putting event parameter. Invalid value type. name, type");
            }
        }
    }

    public final d H() {
        int i6;
        f fVar;
        Object obj;
        if (this.f8319g == null) {
            Context context = ((C0389s0) this.f2148b).f8732a;
            k.f(context, "context");
            int i9 = Build.VERSION.SDK_INT;
            b bVar = b.f332a;
            if (i9 >= 33) {
                bVar.a();
            }
            int i10 = 0;
            if (i9 >= 33) {
                i6 = bVar.a();
            } else {
                i6 = 0;
            }
            d dVar = null;
            if (i6 >= 5) {
                Object h5 = context.getSystemService(E0.b.h());
                k.e(h5, "context.getSystemService…ementManager::class.java)");
                fVar = new f(E0.b.c(h5));
            } else {
                a aVar = a.f331a;
                if (i9 == 31 || i9 == 32) {
                    i10 = aVar.a();
                }
                if (i10 >= 9) {
                    try {
                        obj = new B7.b(context, 2).invoke(context);
                    } catch (NoClassDefFoundError unused) {
                        int i11 = Build.VERSION.SDK_INT;
                        if (i11 == 31 || i11 == 32) {
                            aVar.a();
                        }
                        obj = null;
                    }
                    fVar = (f) obj;
                } else {
                    fVar = null;
                }
            }
            if (fVar != null) {
                dVar = new d(fVar);
            }
            this.f8319g = dVar;
        }
        return this.f8319g;
    }

    /* JADX WARNING: Removed duplicated region for block: B:51:0x00be  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00c4 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00c7 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long I() {
        /*
            r11 = this;
            r11.m()
            java.lang.Object r0 = r11.f2148b
            b3.s0 r0 = (b3.C0389s0) r0
            b3.P r1 = r0.q()
            b3.Y r0 = r0.f8737f
            java.lang.String r1 = r1.s()
            boolean r1 = J(r1)
            r2 = 0
            if (r1 != 0) goto L_0x001a
            return r2
        L_0x001a:
            int r1 = android.os.Build.VERSION.SDK_INT
            r4 = 0
            r5 = 30
            r6 = 0
            if (r1 >= r5) goto L_0x0025
            r7 = 4
            goto L_0x0050
        L_0x0025:
            int r7 = android.os.ext.SdkExtensions.getExtensionVersion(30)
            r8 = 4
            if (r7 >= r8) goto L_0x002f
            r7 = 8
            goto L_0x0050
        L_0x002f:
            if (r1 < r5) goto L_0x003d
            int r1 = android.os.ext.SdkExtensions.getExtensionVersion(30)
            r5 = 3
            if (r1 <= r5) goto L_0x003d
            int r1 = android.os.ext.SdkExtensions.getExtensionVersion(1000000)
            goto L_0x003e
        L_0x003d:
            r1 = 0
        L_0x003e:
            b3.G r5 = b3.H.f8181m0
            java.lang.Object r5 = r5.a(r6)
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            if (r1 >= r5) goto L_0x004f
            r7 = 16
            goto L_0x0050
        L_0x004f:
            r7 = r2
        L_0x0050:
            java.lang.String r1 = "android.permission.ACCESS_ADSERVICES_ATTRIBUTION"
            boolean r1 = r11.K(r1)
            if (r1 != 0) goto L_0x005b
            r9 = 2
            long r7 = r7 | r9
        L_0x005b:
            int r1 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r1 != 0) goto L_0x00c0
            java.lang.Boolean r1 = r11.f8320h
            if (r1 != 0) goto L_0x00b6
            D0.d r1 = r11.H()
            if (r1 != 0) goto L_0x006a
            goto L_0x00bc
        L_0x006a:
            U3.b r1 = r1.b()
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ CancellationException -> 0x009b, ExecutionException -> 0x0099, InterruptedException -> 0x0097, TimeoutException -> 0x0094 }
            r9 = 10000(0x2710, double:4.9407E-320)
            java.lang.Object r1 = r1.get(r9, r5)     // Catch:{ CancellationException -> 0x009b, ExecutionException -> 0x0099, InterruptedException -> 0x0097, TimeoutException -> 0x0094 }
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ CancellationException -> 0x009b, ExecutionException -> 0x0099, InterruptedException -> 0x0097, TimeoutException -> 0x0094 }
            if (r1 == 0) goto L_0x008b
            int r5 = r1.intValue()     // Catch:{ CancellationException -> 0x0089, ExecutionException -> 0x0087, InterruptedException -> 0x0085, TimeoutException -> 0x0083 }
            r6 = 1
            if (r5 != r6) goto L_0x008b
            r4 = 1
            goto L_0x008b
        L_0x0083:
            r4 = move-exception
            goto L_0x0092
        L_0x0085:
            r4 = move-exception
            goto L_0x0092
        L_0x0087:
            r4 = move-exception
            goto L_0x0092
        L_0x0089:
            r4 = move-exception
            goto L_0x0092
        L_0x008b:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)     // Catch:{ CancellationException -> 0x0089, ExecutionException -> 0x0087, InterruptedException -> 0x0085, TimeoutException -> 0x0083 }
            r11.f8320h = r4     // Catch:{ CancellationException -> 0x0089, ExecutionException -> 0x0087, InterruptedException -> 0x0085, TimeoutException -> 0x0083 }
            goto L_0x00ac
        L_0x0092:
            r6 = r1
            goto L_0x009d
        L_0x0094:
            r1 = move-exception
        L_0x0095:
            r4 = r1
            goto L_0x009d
        L_0x0097:
            r1 = move-exception
            goto L_0x0095
        L_0x0099:
            r1 = move-exception
            goto L_0x0095
        L_0x009b:
            r1 = move-exception
            goto L_0x0095
        L_0x009d:
            b3.C0389s0.l(r0)
            java.lang.String r1 = "Measurement manager api exception"
            b3.W r5 = r0.j
            r5.b(r4, r1)
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r11.f8320h = r1
            r1 = r6
        L_0x00ac:
            b3.C0389s0.l(r0)
            java.lang.String r4 = "Measurement manager api status result"
            b3.W r0 = r0.f8428o
            r0.b(r1, r4)
        L_0x00b6:
            java.lang.Boolean r0 = r11.f8320h
            boolean r4 = r0.booleanValue()
        L_0x00bc:
            if (r4 != 0) goto L_0x00c0
            r7 = 64
        L_0x00c0:
            int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r0 != 0) goto L_0x00c7
            r0 = 1
            return r0
        L_0x00c7:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.P1.I():long");
    }

    public final boolean K(String str) {
        m();
        C0389s0 s0Var = (C0389s0) this.f2148b;
        if (O2.b.a(s0Var.f8732a).f3693a.checkCallingOrSelfPermission(str) == 0) {
            return true;
        }
        Y y8 = s0Var.f8737f;
        C0389s0.l(y8);
        y8.f8427n.b(str, "Permission not granted");
        return false;
    }

    public final boolean N(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return ((C0389s0) this.f2148b).f8735d.q("debug.firebase.analytics.app").equals(str);
    }

    public final Bundle O(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String next : bundle.keySet()) {
                Object t2 = t(bundle.get(next), next);
                if (t2 == null) {
                    C0389s0 s0Var = (C0389s0) this.f2148b;
                    Y y8 = s0Var.f8737f;
                    C0389s0.l(y8);
                    y8.f8425l.b(s0Var.j.b(next), "Param value can't be null");
                } else {
                    B(bundle2, next, t2);
                }
            }
        }
        return bundle2;
    }

    public final C0397w P(String str, Bundle bundle, String str2, long j5, boolean z9) {
        Bundle bundle2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (r0(str) == 0) {
            if (bundle != null) {
                bundle2 = new Bundle(bundle);
            } else {
                bundle2 = new Bundle();
            }
            bundle2.putString("_o", str2);
            Bundle u9 = u(str, bundle2, Collections.singletonList("_o"), true);
            if (z9) {
                u9 = O(u9);
            }
            D.g(u9);
            return new C0397w(str, new C0395v(u9), str2, j5);
        }
        C0389s0 s0Var = (C0389s0) this.f2148b;
        Y y8 = s0Var.f8737f;
        C0389s0.l(y8);
        y8.f8421g.b(s0Var.j.c(str), "Invalid conditional property event name");
        throw new IllegalArgumentException();
    }

    public final boolean Q(Context context, String str) {
        Signature[] signatureArr;
        C0389s0 s0Var = (C0389s0) this.f2148b;
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo b9 = O2.b.a(context).b(64, str);
            if (b9 == null || (signatureArr = b9.signatures) == null || signatureArr.length <= 0) {
                return true;
            }
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (CertificateException e9) {
            Y y8 = s0Var.f8737f;
            C0389s0.l(y8);
            y8.f8421g.b(e9, "Error obtaining certificate");
            return true;
        } catch (PackageManager.NameNotFoundException e10) {
            Y y9 = s0Var.f8737f;
            C0389s0.l(y9);
            y9.f8421g.b(e10, "Package name not found");
            return true;
        }
    }

    public final boolean S(int i6) {
        Boolean bool = ((C0389s0) this.f2148b).o().f8663f;
        if (T() >= i6 / CloseCodes.NORMAL_CLOSURE) {
            return true;
        }
        if (bool == null || bool.booleanValue()) {
            return false;
        }
        return true;
    }

    public final int T() {
        if (this.f8321i == null) {
            F2.f fVar = F2.f.f1144b;
            Context context = ((C0389s0) this.f2148b).f8732a;
            fVar.getClass();
            AtomicBoolean atomicBoolean = g.f1145a;
            int i6 = 0;
            try {
                i6 = context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
            } catch (PackageManager.NameNotFoundException unused) {
            }
            this.f8321i = Integer.valueOf(i6 / CloseCodes.NORMAL_CLOSURE);
        }
        return this.f8321i.intValue();
    }

    public final void U(Bundle bundle, long j5) {
        long j9 = bundle.getLong("_et");
        if (j9 != 0) {
            Y y8 = ((C0389s0) this.f2148b).f8737f;
            C0389s0.l(y8);
            y8.j.b(Long.valueOf(j9), "Params already contained engagement");
        } else {
            j9 = 0;
        }
        bundle.putLong("_et", j5 + j9);
    }

    public final void V(String str, L l5) {
        Bundle bundle = new Bundle();
        bundle.putString("r", str);
        try {
            l5.p(bundle);
        } catch (RemoteException e9) {
            Y y8 = ((C0389s0) this.f2148b).f8737f;
            C0389s0.l(y8);
            y8.j.b(e9, "Error returning string value to wrapper");
        }
    }

    public final void W(L l5, long j5) {
        Bundle bundle = new Bundle();
        bundle.putLong("r", j5);
        try {
            l5.p(bundle);
        } catch (RemoteException e9) {
            Y y8 = ((C0389s0) this.f2148b).f8737f;
            C0389s0.l(y8);
            y8.j.b(e9, "Error returning long value to wrapper");
        }
    }

    public final void X(L l5, int i6) {
        Bundle bundle = new Bundle();
        bundle.putInt("r", i6);
        try {
            l5.p(bundle);
        } catch (RemoteException e9) {
            Y y8 = ((C0389s0) this.f2148b).f8737f;
            C0389s0.l(y8);
            y8.j.b(e9, "Error returning int value to wrapper");
        }
    }

    public final void Y(L l5, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("r", bArr);
        try {
            l5.p(bundle);
        } catch (RemoteException e9) {
            Y y8 = ((C0389s0) this.f2148b).f8737f;
            C0389s0.l(y8);
            y8.j.b(e9, "Error returning byte array to wrapper");
        }
    }

    public final void Z(L l5, boolean z9) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("r", z9);
        try {
            l5.p(bundle);
        } catch (RemoteException e9) {
            Y y8 = ((C0389s0) this.f2148b).f8737f;
            C0389s0.l(y8);
            y8.j.b(e9, "Error returning boolean value to wrapper");
        }
    }

    public final void a0(L l5, Bundle bundle) {
        try {
            l5.p(bundle);
        } catch (RemoteException e9) {
            Y y8 = ((C0389s0) this.f2148b).f8737f;
            C0389s0.l(y8);
            y8.j.b(e9, "Error returning bundle value to wrapper");
        }
    }

    public final void b0(L l5, ArrayList arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            l5.p(bundle);
        } catch (RemoteException e9) {
            Y y8 = ((C0389s0) this.f2148b).f8737f;
            C0389s0.l(y8);
            y8.j.b(e9, "Error returning bundle list to wrapper");
        }
    }

    public final String f0() {
        byte[] bArr = new byte[16];
        k0().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new Object[]{new BigInteger(1, bArr)});
    }

    public final Object h0(int i6, Object obj, boolean z9, boolean z10) {
        long j5;
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Long) || (obj instanceof Double)) {
            return obj;
        }
        if (obj instanceof Integer) {
            return Long.valueOf((long) ((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return Long.valueOf((long) ((Byte) obj).byteValue());
        }
        if (obj instanceof Short) {
            return Long.valueOf((long) ((Short) obj).shortValue());
        }
        if (obj instanceof Boolean) {
            if (true != ((Boolean) obj).booleanValue()) {
                j5 = 0;
            } else {
                j5 = 1;
            }
            return Long.valueOf(j5);
        } else if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        } else {
            if ((obj instanceof String) || (obj instanceof Character) || (obj instanceof CharSequence)) {
                return r(obj.toString(), z9, i6);
            }
            if (!z10 || (!(obj instanceof Bundle[]) && !(obj instanceof Parcelable[]))) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Parcelable parcelable : (Parcelable[]) obj) {
                if (parcelable instanceof Bundle) {
                    Bundle O9 = O((Bundle) parcelable);
                    if (!O9.isEmpty()) {
                        arrayList.add(O9);
                    }
                }
            }
            return arrayList.toArray(new Bundle[arrayList.size()]);
        }
    }

    public final int i0(String str) {
        boolean equals = "_ldl".equals(str);
        C0389s0 s0Var = (C0389s0) this.f2148b;
        if (equals) {
            s0Var.getClass();
            return 2048;
        } else if ("_id".equals(str)) {
            s0Var.getClass();
            return 256;
        } else if ("_lgclid".equals(str)) {
            s0Var.getClass();
            return 100;
        } else {
            s0Var.getClass();
            return 36;
        }
    }

    public final long j0() {
        long andIncrement;
        long j5;
        AtomicLong atomicLong = this.f8317e;
        if (atomicLong.get() == 0) {
            synchronized (atomicLong) {
                long nanoTime = System.nanoTime();
                ((C0389s0) this.f2148b).f8741k.getClass();
                long nextLong = new Random(nanoTime ^ System.currentTimeMillis()).nextLong();
                int i6 = this.f8318f + 1;
                this.f8318f = i6;
                j5 = nextLong + ((long) i6);
            }
            return j5;
        }
        AtomicLong atomicLong2 = this.f8317e;
        synchronized (atomicLong2) {
            atomicLong2.compareAndSet(-1, 1);
            andIncrement = atomicLong2.getAndIncrement();
        }
        return andIncrement;
    }

    public final SecureRandom k0() {
        m();
        if (this.f8316d == null) {
            this.f8316d = new SecureRandom();
        }
        return this.f8316d;
    }

    public final Bundle m0(Uri uri) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        Uri uri2 = uri;
        if (uri2 != null) {
            try {
                if (uri.isHierarchical()) {
                    str9 = uri2.getQueryParameter("utm_campaign");
                    str8 = uri2.getQueryParameter("utm_source");
                    str7 = uri2.getQueryParameter("utm_medium");
                    str6 = uri2.getQueryParameter("gclid");
                    str5 = uri2.getQueryParameter("gbraid");
                    str4 = uri2.getQueryParameter("utm_id");
                    str3 = uri2.getQueryParameter("dclid");
                    str2 = uri2.getQueryParameter("srsltid");
                    str = uri2.getQueryParameter("sfmc_id");
                } else {
                    str9 = null;
                    str8 = null;
                    str7 = null;
                    str6 = null;
                    str5 = null;
                    str4 = null;
                    str3 = null;
                    str2 = null;
                    str = null;
                }
                if (TextUtils.isEmpty(str9) && TextUtils.isEmpty(str8) && TextUtils.isEmpty(str7) && TextUtils.isEmpty(str6) && TextUtils.isEmpty(str5) && TextUtils.isEmpty(str4) && TextUtils.isEmpty(str3) && TextUtils.isEmpty(str2) && TextUtils.isEmpty(str)) {
                    return null;
                }
                Bundle bundle = new Bundle();
                if (!TextUtils.isEmpty(str9)) {
                    str10 = "sfmc_id";
                    bundle.putString("campaign", str9);
                } else {
                    str10 = "sfmc_id";
                }
                if (!TextUtils.isEmpty(str8)) {
                    bundle.putString("source", str8);
                }
                if (!TextUtils.isEmpty(str7)) {
                    bundle.putString("medium", str7);
                }
                if (!TextUtils.isEmpty(str6)) {
                    bundle.putString("gclid", str6);
                }
                if (!TextUtils.isEmpty(str5)) {
                    bundle.putString("gbraid", str5);
                }
                String queryParameter = uri2.getQueryParameter("gad_source");
                if (!TextUtils.isEmpty(queryParameter)) {
                    bundle.putString("gad_source", queryParameter);
                }
                String queryParameter2 = uri2.getQueryParameter("utm_term");
                if (!TextUtils.isEmpty(queryParameter2)) {
                    bundle.putString("term", queryParameter2);
                }
                String queryParameter3 = uri2.getQueryParameter("utm_content");
                if (!TextUtils.isEmpty(queryParameter3)) {
                    bundle.putString("content", queryParameter3);
                }
                String queryParameter4 = uri2.getQueryParameter("aclid");
                if (!TextUtils.isEmpty(queryParameter4)) {
                    bundle.putString("aclid", queryParameter4);
                }
                String queryParameter5 = uri2.getQueryParameter("cp1");
                if (!TextUtils.isEmpty(queryParameter5)) {
                    bundle.putString("cp1", queryParameter5);
                }
                String queryParameter6 = uri2.getQueryParameter("anid");
                if (!TextUtils.isEmpty(queryParameter6)) {
                    bundle.putString("anid", queryParameter6);
                }
                if (!TextUtils.isEmpty(str4)) {
                    bundle.putString("campaign_id", str4);
                }
                if (!TextUtils.isEmpty(str3)) {
                    bundle.putString("dclid", str3);
                }
                String queryParameter7 = uri2.getQueryParameter("utm_source_platform");
                if (!TextUtils.isEmpty(queryParameter7)) {
                    bundle.putString("source_platform", queryParameter7);
                }
                String queryParameter8 = uri2.getQueryParameter("utm_creative_format");
                if (!TextUtils.isEmpty(queryParameter8)) {
                    bundle.putString("creative_format", queryParameter8);
                }
                String queryParameter9 = uri2.getQueryParameter("utm_marketing_tactic");
                if (!TextUtils.isEmpty(queryParameter9)) {
                    bundle.putString("marketing_tactic", queryParameter9);
                }
                if (!TextUtils.isEmpty(str2)) {
                    bundle.putString("srsltid", str2);
                }
                if (!TextUtils.isEmpty(str)) {
                    bundle.putString(str10, str);
                }
                for (String next : uri.getQueryParameterNames()) {
                    if (next.startsWith("gad_")) {
                        String queryParameter10 = uri2.getQueryParameter(next);
                        if (!TextUtils.isEmpty(queryParameter10)) {
                            bundle.putString(next, queryParameter10);
                        }
                    }
                }
                return bundle;
            } catch (UnsupportedOperationException e9) {
                Y y8 = ((C0389s0) this.f2148b).f8737f;
                C0389s0.l(y8);
                y8.j.b(e9, "Install referrer url isn't a hierarchical URI");
                return null;
            }
        } else {
            return null;
        }
    }

    public final boolean n() {
        return true;
    }

    public final boolean n0(String str, String str2) {
        C0389s0 s0Var = (C0389s0) this.f2148b;
        if (str2 == null) {
            Y y8 = s0Var.f8737f;
            C0389s0.l(y8);
            y8.f8423i.b(str, "Name is required and can't be null. Type");
            return false;
        } else if (str2.length() == 0) {
            Y y9 = s0Var.f8737f;
            C0389s0.l(y9);
            y9.f8423i.b(str, "Name is required and can't be empty. Type");
            return false;
        } else {
            int codePointAt = str2.codePointAt(0);
            if (!Character.isLetter(codePointAt)) {
                Y y10 = s0Var.f8737f;
                C0389s0.l(y10);
                y10.f8423i.c(str, str2, "Name must start with a letter. Type, name");
                return false;
            }
            int length = str2.length();
            int charCount = Character.charCount(codePointAt);
            while (charCount < length) {
                int codePointAt2 = str2.codePointAt(charCount);
                if (codePointAt2 == 95 || Character.isLetterOrDigit(codePointAt2)) {
                    charCount += Character.charCount(codePointAt2);
                } else {
                    Y y11 = s0Var.f8737f;
                    C0389s0.l(y11);
                    y11.f8423i.c(str, str2, "Name must consist of letters, digits or _ (underscores). Type, name");
                    return false;
                }
            }
            return true;
        }
    }

    public final boolean o0(String str, String str2) {
        C0389s0 s0Var = (C0389s0) this.f2148b;
        if (str2 == null) {
            Y y8 = s0Var.f8737f;
            C0389s0.l(y8);
            y8.f8423i.b(str, "Name is required and can't be null. Type");
            return false;
        } else if (str2.length() == 0) {
            Y y9 = s0Var.f8737f;
            C0389s0.l(y9);
            y9.f8423i.b(str, "Name is required and can't be empty. Type");
            return false;
        } else {
            int codePointAt = str2.codePointAt(0);
            if (!Character.isLetter(codePointAt)) {
                if (codePointAt == 95) {
                    codePointAt = 95;
                } else {
                    Y y10 = s0Var.f8737f;
                    C0389s0.l(y10);
                    y10.f8423i.c(str, str2, "Name must start with a letter or _ (underscore). Type, name");
                    return false;
                }
            }
            int length = str2.length();
            int charCount = Character.charCount(codePointAt);
            while (charCount < length) {
                int codePointAt2 = str2.codePointAt(charCount);
                if (codePointAt2 == 95 || Character.isLetterOrDigit(codePointAt2)) {
                    charCount += Character.charCount(codePointAt2);
                } else {
                    Y y11 = s0Var.f8737f;
                    C0389s0.l(y11);
                    y11.f8423i.c(str, str2, "Name must consist of letters, digits or _ (underscores). Type, name");
                    return false;
                }
            }
            return true;
        }
    }

    public final boolean p0(String str, String[] strArr, String[] strArr2, String str2) {
        C0389s0 s0Var = (C0389s0) this.f2148b;
        if (str2 == null) {
            Y y8 = s0Var.f8737f;
            C0389s0.l(y8);
            y8.f8423i.b(str, "Name is required and can't be null. Type");
            return false;
        }
        String[] strArr3 = j;
        for (int i6 = 0; i6 < 3; i6++) {
            if (str2.startsWith(strArr3[i6])) {
                Y y9 = s0Var.f8737f;
                C0389s0.l(y9);
                y9.f8423i.c(str, str2, "Name starts with reserved prefix. Type, name");
                return false;
            }
        }
        if (strArr == null || !M(str2, strArr)) {
            return true;
        }
        if (strArr2 != null && M(str2, strArr2)) {
            return true;
        }
        Y y10 = s0Var.f8737f;
        C0389s0.l(y10);
        y10.f8423i.c(str, str2, "Name is reserved. Type, name");
        return false;
    }

    public final boolean q(String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        C0389s0 s0Var = (C0389s0) this.f2148b;
        if (!isEmpty) {
            D.g(str);
            if (str.matches("^1:\\d+:android:[a-f0-9]+$")) {
                return true;
            }
            Y y8 = s0Var.f8737f;
            C0389s0.l(y8);
            y8.f8423i.b(Y.u(str), "Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id");
            return false;
        }
        Y y9 = s0Var.f8737f;
        C0389s0.l(y9);
        y9.f8423i.a("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
        return false;
    }

    public final boolean q0(int i6, String str, String str2) {
        C0389s0 s0Var = (C0389s0) this.f2148b;
        if (str2 == null) {
            Y y8 = s0Var.f8737f;
            C0389s0.l(y8);
            y8.f8423i.b(str, "Name is required and can't be null. Type");
            return false;
        } else if (str2.codePointCount(0, str2.length()) <= i6) {
            return true;
        } else {
            Y y9 = s0Var.f8737f;
            C0389s0.l(y9);
            y9.f8423i.d("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i6), str2);
            return false;
        }
    }

    public final int r0(String str) {
        if (!o0("event", str)) {
            return 2;
        }
        if (!p0("event", F0.f8077a, F0.f8078b, str)) {
            return 13;
        }
        ((C0389s0) this.f2148b).getClass();
        if (!q0(40, "event", str)) {
            return 2;
        }
        return 0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:36:0x00b6  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00bc  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00cd A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00ce  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int s(java.lang.String r14, java.lang.String r15, java.lang.Object r16, android.os.Bundle r17, java.util.List r18, boolean r19, boolean r20) {
        /*
            r13 = this;
            r6 = r13
            r7 = r15
            r0 = r16
            r1 = r17
            r13.m()
            boolean r2 = v0(r16)
            java.lang.String r3 = "param"
            java.lang.Object r4 = r6.f2148b
            r8 = r4
            b3.s0 r8 = (b3.C0389s0) r8
            r4 = 0
            if (r2 == 0) goto L_0x00a2
            if (r20 == 0) goto L_0x00a4
            java.lang.String[] r2 = b3.F0.f8083g
            boolean r2 = M(r15, r2)
            if (r2 != 0) goto L_0x0024
            r0 = 20
            return r0
        L_0x0024:
            b3.n1 r2 = r8.o()
            r2.m()
            r2.n()
            boolean r5 = r2.t()
            if (r5 != 0) goto L_0x0035
            goto L_0x004a
        L_0x0035:
            java.lang.Object r2 = r2.f2148b
            b3.s0 r2 = (b3.C0389s0) r2
            b3.P1 r2 = r2.f8740i
            b3.C0389s0.j(r2)
            int r2 = r2.T()
            r5 = 200900(0x310c4, float:2.81521E-40)
            if (r2 >= r5) goto L_0x004a
            r0 = 25
            return r0
        L_0x004a:
            boolean r2 = r0 instanceof android.os.Parcelable[]
            if (r2 == 0) goto L_0x0053
            r5 = r0
            android.os.Parcelable[] r5 = (android.os.Parcelable[]) r5
            int r5 = r5.length
            goto L_0x005e
        L_0x0053:
            boolean r5 = r0 instanceof java.util.ArrayList
            if (r5 == 0) goto L_0x00a2
            r5 = r0
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            int r5 = r5.size()
        L_0x005e:
            r9 = 200(0xc8, float:2.8E-43)
            if (r5 <= r9) goto L_0x00a2
            b3.Y r10 = r8.f8737f
            b3.C0389s0.l(r10)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.String r11 = "Parameter array is too long; discarded. Value kind, name, array length"
            b3.W r10 = r10.f8425l
            r10.d(r11, r3, r15, r5)
            r5 = 17
            if (r2 == 0) goto L_0x0088
            r2 = r0
            android.os.Parcelable[] r2 = (android.os.Parcelable[]) r2
            int r10 = r2.length
            if (r10 <= r9) goto L_0x0085
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r9)
            android.os.Parcelable[] r2 = (android.os.Parcelable[]) r2
            r1.putParcelableArray(r15, r2)
        L_0x0085:
            r9 = 17
            goto L_0x00a7
        L_0x0088:
            boolean r2 = r0 instanceof java.util.ArrayList
            if (r2 == 0) goto L_0x0085
            r2 = r0
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            int r10 = r2.size()
            if (r10 <= r9) goto L_0x0085
            java.util.ArrayList r10 = new java.util.ArrayList
            java.util.List r2 = r2.subList(r4, r9)
            r10.<init>(r2)
            r1.putParcelableArrayList(r15, r10)
            goto L_0x0085
        L_0x00a2:
            r9 = 0
            goto L_0x00a7
        L_0x00a4:
            r0 = 21
            return r0
        L_0x00a7:
            boolean r1 = L(r14)
            r2 = 500(0x1f4, float:7.0E-43)
            if (r1 != 0) goto L_0x00bc
            boolean r1 = L(r15)
            if (r1 == 0) goto L_0x00b6
            goto L_0x00bc
        L_0x00b6:
            b3.g r1 = r8.f8735d
            r1.getClass()
            goto L_0x00c7
        L_0x00bc:
            b3.g r1 = r8.f8735d
            r1.getClass()
            r1 = 256(0x100, float:3.59E-43)
            int r2 = java.lang.Math.max(r2, r1)
        L_0x00c7:
            boolean r1 = r13.w0(r3, r15, r2, r0)
            if (r1 == 0) goto L_0x00ce
            return r9
        L_0x00ce:
            if (r20 == 0) goto L_0x0152
            boolean r1 = r0 instanceof android.os.Bundle
            if (r1 == 0) goto L_0x00e3
            r3 = r0
            android.os.Bundle r3 = (android.os.Bundle) r3
            r0 = r13
            r1 = r14
            r2 = r15
            r4 = r18
            r5 = r19
            r0.x0(r1, r2, r3, r4, r5)
            goto L_0x0151
        L_0x00e3:
            boolean r1 = r0 instanceof android.os.Parcelable[]
            if (r1 == 0) goto L_0x0115
            r10 = r0
            android.os.Parcelable[] r10 = (android.os.Parcelable[]) r10
            int r11 = r10.length
            r12 = 0
        L_0x00ec:
            if (r12 >= r11) goto L_0x0151
            r0 = r10[r12]
            boolean r1 = r0 instanceof android.os.Bundle
            if (r1 != 0) goto L_0x0105
            b3.Y r1 = r8.f8737f
            b3.C0389s0.l(r1)
            java.lang.Class r0 = r0.getClass()
            java.lang.String r2 = "All Parcelable[] elements must be of type Bundle. Value type, name"
            b3.W r1 = r1.f8425l
            r1.c(r0, r15, r2)
            goto L_0x0152
        L_0x0105:
            r3 = r0
            android.os.Bundle r3 = (android.os.Bundle) r3
            r0 = r13
            r1 = r14
            r2 = r15
            r4 = r18
            r5 = r19
            r0.x0(r1, r2, r3, r4, r5)
            int r12 = r12 + 1
            goto L_0x00ec
        L_0x0115:
            boolean r1 = r0 instanceof java.util.ArrayList
            if (r1 == 0) goto L_0x0152
            r10 = r0
            java.util.ArrayList r10 = (java.util.ArrayList) r10
            int r11 = r10.size()
            r12 = 0
        L_0x0121:
            if (r12 >= r11) goto L_0x0151
            java.lang.Object r0 = r10.get(r12)
            boolean r1 = r0 instanceof android.os.Bundle
            if (r1 != 0) goto L_0x0141
            b3.Y r1 = r8.f8737f
            b3.C0389s0.l(r1)
            if (r0 == 0) goto L_0x0137
            java.lang.Class r0 = r0.getClass()
            goto L_0x0139
        L_0x0137:
            java.lang.String r0 = "null"
        L_0x0139:
            java.lang.String r2 = "All ArrayList elements must be of type Bundle. Value type, name"
            b3.W r1 = r1.f8425l
            r1.c(r0, r15, r2)
            goto L_0x0152
        L_0x0141:
            r3 = r0
            android.os.Bundle r3 = (android.os.Bundle) r3
            r0 = r13
            r1 = r14
            r2 = r15
            r4 = r18
            r5 = r19
            r0.x0(r1, r2, r3, r4, r5)
            int r12 = r12 + 1
            goto L_0x0121
        L_0x0151:
            return r9
        L_0x0152:
            r0 = 4
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.P1.s(java.lang.String, java.lang.String, java.lang.Object, android.os.Bundle, java.util.List, boolean, boolean):int");
    }

    public final int s0(String str) {
        if (!o0("user property", str)) {
            return 6;
        }
        if (!p0("user property", F0.f8085i, (String[]) null, str)) {
            return 15;
        }
        ((C0389s0) this.f2148b).getClass();
        if (!q0(24, "user property", str)) {
            return 6;
        }
        return 0;
    }

    public final Object t(Object obj, String str) {
        boolean equals = "_ev".equals(str);
        int i6 = HttpStatus.HTTP_INTERNAL_SERVER_ERROR;
        C0389s0 s0Var = (C0389s0) this.f2148b;
        if (equals) {
            s0Var.f8735d.getClass();
            return h0(Math.max(HttpStatus.HTTP_INTERNAL_SERVER_ERROR, 256), obj, true, true);
        }
        if (L(str)) {
            s0Var.f8735d.getClass();
            i6 = Math.max(HttpStatus.HTTP_INTERNAL_SERVER_ERROR, 256);
        } else {
            s0Var.f8735d.getClass();
        }
        return h0(i6, obj, false, true);
    }

    public final int t0(String str) {
        if (!n0("event param", str)) {
            return 3;
        }
        if (!p0("event param", (String[]) null, (String[]) null, str)) {
            return 14;
        }
        ((C0389s0) this.f2148b).getClass();
        if (!q0(40, "event param", str)) {
            return 3;
        }
        return 0;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v9, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v0, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.os.Bundle u(java.lang.String r21, android.os.Bundle r22, java.util.List r23, boolean r24) {
        /*
            r20 = this;
            r8 = r20
            r9 = r21
            r10 = r22
            r11 = r23
            java.lang.String[] r0 = b3.F0.f8080d
            boolean r12 = M(r9, r0)
            if (r10 == 0) goto L_0x011a
            android.os.Bundle r14 = new android.os.Bundle
            r14.<init>(r10)
            java.lang.Object r0 = r8.f2148b
            r15 = r0
            b3.s0 r15 = (b3.C0389s0) r15
            b3.g r0 = r15.f8735d
            java.lang.Object r0 = r0.f2148b
            b3.s0 r0 = (b3.C0389s0) r0
            b3.P1 r0 = r0.f8740i
            b3.C0389s0.j(r0)
            r1 = 201500000(0xc02a560, float:1.0064601E-31)
            boolean r0 = r0.S(r1)
            if (r0 == 0) goto L_0x0033
            r0 = 100
            r7 = 100
            goto L_0x0037
        L_0x0033:
            r0 = 25
            r7 = 25
        L_0x0037:
            java.util.TreeSet r0 = new java.util.TreeSet
            java.util.Set r1 = r22.keySet()
            r0.<init>(r1)
            java.util.Iterator r16 = r0.iterator()
            r17 = 0
            r18 = 0
            r19 = 0
        L_0x004a:
            boolean r0 = r16.hasNext()
            if (r0 == 0) goto L_0x0118
            java.lang.Object r0 = r16.next()
            r6 = r0
            java.lang.String r6 = (java.lang.String) r6
            if (r11 == 0) goto L_0x0062
            boolean r0 = r11.contains(r6)
            if (r0 != 0) goto L_0x0060
            goto L_0x0062
        L_0x0060:
            r0 = 0
            goto L_0x0070
        L_0x0062:
            if (r24 != 0) goto L_0x0069
            int r0 = r8.t0(r6)
            goto L_0x006a
        L_0x0069:
            r0 = 0
        L_0x006a:
            if (r0 != 0) goto L_0x0070
            int r0 = r8.u0(r6)
        L_0x0070:
            if (r0 == 0) goto L_0x0082
            r1 = 3
            if (r0 != r1) goto L_0x0077
            r1 = r6
            goto L_0x0078
        L_0x0077:
            r1 = 0
        L_0x0078:
            r8.y(r14, r0, r6, r1)
            r14.remove(r6)
            r11 = r7
        L_0x007f:
            r3 = 0
            goto L_0x0113
        L_0x0082:
            java.lang.Object r3 = r10.get(r6)
            r0 = r20
            r1 = r21
            r2 = r6
            r4 = r14
            r5 = r23
            r13 = r6
            r6 = r24
            r11 = r7
            r7 = r12
            int r0 = r0.s(r1, r2, r3, r4, r5, r6, r7)
            r1 = 17
            if (r0 != r1) goto L_0x00a1
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r8.y(r14, r1, r13, r0)
            goto L_0x00bd
        L_0x00a1:
            if (r0 == 0) goto L_0x00bd
            java.lang.String r1 = "_ev"
            boolean r1 = r1.equals(r13)
            if (r1 != 0) goto L_0x00bd
            r1 = 21
            if (r0 != r1) goto L_0x00b1
            r6 = r9
            goto L_0x00b2
        L_0x00b1:
            r6 = r13
        L_0x00b2:
            java.lang.Object r1 = r10.get(r13)
            r8.y(r14, r0, r6, r1)
            r14.remove(r13)
            goto L_0x007f
        L_0x00bd:
            boolean r0 = l0(r13)
            if (r0 == 0) goto L_0x007f
            int r0 = r18 + 1
            if (r0 <= r11) goto L_0x0111
            b3.G r1 = b3.H.f8166g1
            b3.g r2 = r15.f8735d
            r3 = 0
            boolean r1 = r2.w(r3, r1)
            if (r1 == 0) goto L_0x00d4
            if (r19 != 0) goto L_0x0108
        L_0x00d4:
            java.lang.String r1 = java.lang.String.valueOf(r11)
            int r1 = r1.length()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            int r1 = r1 + 37
            r2.<init>(r1)
            java.lang.String r1 = "Event can't contain more than "
            r2.append(r1)
            r2.append(r11)
            java.lang.String r1 = " params"
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            b3.Y r2 = r15.f8737f
            b3.C0389s0.l(r2)
            b3.T r4 = r15.j
            java.lang.String r5 = r4.a(r9)
            java.lang.String r4 = r4.e(r10)
            b3.W r2 = r2.f8423i
            r2.c(r5, r4, r1)
        L_0x0108:
            r1 = 5
            g0(r1, r14)
            r14.remove(r13)
            r19 = 1
        L_0x0111:
            r18 = r0
        L_0x0113:
            r7 = r11
            r11 = r23
            goto L_0x004a
        L_0x0118:
            r13 = r14
            goto L_0x011c
        L_0x011a:
            r3 = 0
            r13 = r3
        L_0x011c:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.P1.u(java.lang.String, android.os.Bundle, java.util.List, boolean):android.os.Bundle");
    }

    public final int u0(String str) {
        if (!o0("event param", str)) {
            return 3;
        }
        if (!p0("event param", (String[]) null, (String[]) null, str)) {
            return 14;
        }
        ((C0389s0) this.f2148b).getClass();
        if (!q0(40, "event param", str)) {
            return 3;
        }
        return 0;
    }

    public final void v(Z z9, int i6) {
        Bundle bundle = (Bundle) z9.f8439e;
        Iterator it = new TreeSet(bundle.keySet()).iterator();
        int i9 = 0;
        boolean z10 = false;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (l0(str) && (i9 = i9 + 1) > i6) {
                C0389s0 s0Var = (C0389s0) this.f2148b;
                if (!s0Var.f8735d.w((String) null, H.f8166g1) || !z10) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i6).length() + 37);
                    sb.append("Event can't contain more than ");
                    sb.append(i6);
                    sb.append(" params");
                    String sb2 = sb.toString();
                    Y y8 = s0Var.f8737f;
                    C0389s0.l(y8);
                    T t2 = s0Var.j;
                    y8.f8423i.c(t2.a((String) z9.f8437c), t2.e(bundle), sb2);
                    g0(5, bundle);
                }
                bundle.remove(str);
                z10 = true;
            }
        }
    }

    public final void w(Parcelable[] parcelableArr, int i6) {
        D.g(parcelableArr);
        for (Bundle bundle : parcelableArr) {
            Iterator it = new TreeSet(bundle.keySet()).iterator();
            int i9 = 0;
            boolean z9 = false;
            while (it.hasNext()) {
                String str = (String) it.next();
                if (l0(str) && !M(str, F0.f8084h) && (i9 = i9 + 1) > i6) {
                    C0389s0 s0Var = (C0389s0) this.f2148b;
                    if (!s0Var.f8735d.w((String) null, H.f8166g1) || !z9) {
                        Y y8 = s0Var.f8737f;
                        C0389s0.l(y8);
                        StringBuilder sb = new StringBuilder(String.valueOf(i6).length() + 60);
                        sb.append("Param can't contain more than ");
                        sb.append(i6);
                        sb.append(" item-scoped custom parameters");
                        String sb2 = sb.toString();
                        T t2 = s0Var.j;
                        y8.f8423i.c(t2.b(str), t2.e(bundle), sb2);
                    }
                    g0(28, bundle);
                    bundle.remove(str);
                    z9 = true;
                }
            }
        }
    }

    public final boolean w0(String str, String str2, int i6, Object obj) {
        if (obj != null && !(obj instanceof Long) && !(obj instanceof Float) && !(obj instanceof Integer) && !(obj instanceof Byte) && !(obj instanceof Short) && !(obj instanceof Boolean) && !(obj instanceof Double)) {
            if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
                return false;
            }
            String obj2 = obj.toString();
            if (obj2.codePointCount(0, obj2.length()) > i6) {
                Y y8 = ((C0389s0) this.f2148b).f8737f;
                C0389s0.l(y8);
                y8.f8425l.d("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(obj2.length()));
                return false;
            }
        }
        return true;
    }

    public final void x(Bundle bundle, Bundle bundle2) {
        if (bundle2 != null) {
            for (String next : bundle2.keySet()) {
                if (!bundle.containsKey(next)) {
                    P1 p12 = ((C0389s0) this.f2148b).f8740i;
                    C0389s0.j(p12);
                    p12.B(bundle, next, bundle2.get(next));
                }
            }
        }
    }

    public final void x0(String str, String str2, Bundle bundle, List list, boolean z9) {
        int i6;
        int i9;
        int i10;
        int i11;
        Y y8;
        String str3;
        int i12;
        String str4 = str;
        Bundle bundle2 = bundle;
        List list2 = list;
        if (bundle2 != null) {
            C0389s0 s0Var = (C0389s0) this.f2148b;
            P1 p12 = ((C0389s0) s0Var.f8735d.f2148b).f8740i;
            C0389s0.j(p12);
            if (true != p12.S(231100000)) {
                i6 = 0;
            } else {
                i6 = 35;
            }
            Iterator it = new TreeSet(bundle.keySet()).iterator();
            int i13 = 0;
            boolean z10 = false;
            while (it.hasNext()) {
                String str5 = (String) it.next();
                if (list2 == null || !list2.contains(str5)) {
                    if (!z9) {
                        i9 = t0(str5);
                    } else {
                        i9 = 0;
                    }
                    if (i9 == 0) {
                        i9 = u0(str5);
                    }
                } else {
                    i9 = 0;
                }
                String str6 = null;
                if (i9 != 0) {
                    if (i9 == 3) {
                        str6 = str5;
                    }
                    y(bundle2, i9, str5, str6);
                    bundle2.remove(str5);
                    i10 = i6;
                } else {
                    boolean v0 = v0(bundle2.get(str5));
                    Y y9 = s0Var.f8737f;
                    if (v0) {
                        C0389s0.l(y9);
                        y9.f8425l.d("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", str4, str2, str5);
                        i12 = 22;
                        y8 = y9;
                        str3 = str5;
                        i10 = i6;
                    } else {
                        String str7 = str2;
                        y8 = y9;
                        str3 = str5;
                        i10 = i6;
                        i12 = s(str, str5, bundle2.get(str5), bundle, list, z9, false);
                    }
                    if (i12 != 0 && !"_ev".equals(str3)) {
                        y(bundle2, i12, str3, bundle2.get(str3));
                        bundle2.remove(str3);
                    } else if (l0(str3) && !M(str3, F0.f8084h)) {
                        int i14 = i13 + 1;
                        boolean S9 = S(231100000);
                        T t2 = s0Var.j;
                        if (!S9) {
                            C0389s0.l(y8);
                            y8.f8423i.c(t2.a(str4), t2.e(bundle2), "Item array not supported on client's version of Google Play Services (Android Only)");
                            g0(23, bundle2);
                            bundle2.remove(str3);
                        } else {
                            Y y10 = y8;
                            if (i14 > i10) {
                                if (!s0Var.f8735d.w((String) null, H.f8166g1) || !z10) {
                                    C0389s0.l(y10);
                                    StringBuilder sb = new StringBuilder(String.valueOf(i10).length() + 55);
                                    sb.append("Item can't contain more than ");
                                    sb.append(i10);
                                    sb.append(" item-scoped custom params");
                                    String sb2 = sb.toString();
                                    y10.f8423i.c(t2.a(str4), t2.e(bundle2), sb2);
                                }
                                g0(28, bundle2);
                                bundle2.remove(str3);
                                i13 = i14;
                                i11 = i10;
                                z10 = true;
                            }
                        }
                        i13 = i14;
                    }
                }
                i11 = i10;
            }
        }
    }

    public final void y(Bundle bundle, int i6, String str, Object obj) {
        if (g0(i6, bundle)) {
            ((C0389s0) this.f2148b).getClass();
            bundle.putString("_ev", r(str, true, 40));
            if (obj == null) {
                return;
            }
            if ((obj instanceof String) || (obj instanceof CharSequence)) {
                bundle.putLong("_el", (long) obj.toString().length());
            }
        }
    }

    public final int z(Object obj, String str) {
        boolean z9;
        if ("_ldl".equals(str)) {
            z9 = w0("user property referrer", str, i0(str), obj);
        } else {
            z9 = w0("user property", str, i0(str), obj);
        }
        if (z9) {
            return 0;
        }
        return 7;
    }
}
