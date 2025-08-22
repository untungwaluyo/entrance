package b3;

import I2.D;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.media.session.h;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C0519a1;
import com.google.android.gms.internal.measurement.C0520a2;
import com.google.android.gms.internal.measurement.C0522b;
import com.google.android.gms.internal.measurement.C0524b1;
import com.google.android.gms.internal.measurement.C0529c1;
import com.google.android.gms.internal.measurement.C0539e1;
import com.google.android.gms.internal.measurement.C0540e2;
import com.google.android.gms.internal.measurement.C0544f1;
import com.google.android.gms.internal.measurement.C0550g2;
import com.google.android.gms.internal.measurement.C0559i1;
import com.google.android.gms.internal.measurement.C0564j1;
import com.google.android.gms.internal.measurement.C0569k1;
import com.google.android.gms.internal.measurement.C0580m2;
import com.google.android.gms.internal.measurement.C0584n1;
import com.google.android.gms.internal.measurement.C0585n2;
import com.google.android.gms.internal.measurement.C0594p1;
import com.google.android.gms.internal.measurement.C0602r0;
import com.google.android.gms.internal.measurement.C0603r1;
import com.google.android.gms.internal.measurement.C0608s1;
import com.google.android.gms.internal.measurement.C0613t1;
import com.google.android.gms.internal.measurement.C0614t2;
import com.google.android.gms.internal.measurement.C0617u0;
import com.google.android.gms.internal.measurement.C0627w0;
import com.google.android.gms.internal.measurement.C0632x0;
import com.google.android.gms.internal.measurement.F2;
import com.google.android.gms.internal.measurement.M3;
import com.google.android.gms.internal.measurement.P0;
import com.google.android.gms.internal.measurement.S0;
import com.google.android.gms.internal.measurement.U0;
import com.google.android.gms.internal.measurement.V3;
import com.google.android.gms.internal.measurement.W3;
import com.google.android.gms.internal.measurement.X0;
import com.google.android.gms.internal.measurement.Y0;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.zip.GZIPOutputStream;
import z.e;

/* renamed from: b3.c0  reason: case insensitive filesystem */
public final class C0342c0 extends F1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f8476e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0342c0(K1 k12, int i6) {
        super(k12);
        this.f8476e = i6;
    }

    public static final String A(boolean z9, boolean z10, boolean z11) {
        StringBuilder sb = new StringBuilder();
        if (z9) {
            sb.append("Dynamic ");
        }
        if (z10) {
            sb.append("Sequence ");
        }
        if (z11) {
            sb.append("Session-Scoped ");
        }
        return sb.toString();
    }

    /* JADX WARNING: type inference failed for: r2v4, types: [android.os.Bundle[], java.io.Serializable] */
    public static final Serializable B(C0544f1 f1Var) {
        if (f1Var.r()) {
            return f1Var.s();
        }
        if (f1Var.t()) {
            return Long.valueOf(f1Var.u());
        }
        if (f1Var.x()) {
            return Double.valueOf(f1Var.y());
        }
        if (f1Var.A() > 0) {
            return b0((C0585n2) f1Var.z());
        }
        return null;
    }

    public static final void C(Uri.Builder builder, String[] strArr, Bundle bundle, Set set) {
        for (String split : strArr) {
            String[] split2 = split.split(",");
            String str = split2[0];
            String str2 = split2[split2.length - 1];
            String string = bundle.getString(str);
            if (string != null) {
                z(builder, str2, string, set);
            }
        }
    }

    public static final void D(StringBuilder sb, String str, C0584n1 n1Var) {
        Integer num;
        Integer num2;
        Long l5;
        if (n1Var != null) {
            y(3, sb);
            sb.append(str);
            sb.append(" {\n");
            if (n1Var.s() != 0) {
                y(4, sb);
                sb.append("results: ");
                int i6 = 0;
                for (Long l7 : n1Var.r()) {
                    int i9 = i6 + 1;
                    if (i6 != 0) {
                        sb.append(", ");
                    }
                    sb.append(l7);
                    i6 = i9;
                }
                sb.append(10);
            }
            if (n1Var.q() != 0) {
                y(4, sb);
                sb.append("status: ");
                int i10 = 0;
                for (Long l8 : n1Var.p()) {
                    int i11 = i10 + 1;
                    if (i10 != 0) {
                        sb.append(", ");
                    }
                    sb.append(l8);
                    i10 = i11;
                }
                sb.append(10);
            }
            if (n1Var.u() != 0) {
                y(4, sb);
                sb.append("dynamic_filter_timestamps: {");
                int i12 = 0;
                for (C0519a1 a1Var : n1Var.t()) {
                    int i13 = i12 + 1;
                    if (i12 != 0) {
                        sb.append(", ");
                    }
                    if (a1Var.p()) {
                        num2 = Integer.valueOf(a1Var.q());
                    } else {
                        num2 = null;
                    }
                    sb.append(num2);
                    sb.append(":");
                    if (a1Var.r()) {
                        l5 = Long.valueOf(a1Var.s());
                    } else {
                        l5 = null;
                    }
                    sb.append(l5);
                    i12 = i13;
                }
                sb.append("}\n");
            }
            if (n1Var.w() != 0) {
                y(4, sb);
                sb.append("sequence_filter_timestamps: {");
                int i14 = 0;
                for (C0594p1 p1Var : n1Var.v()) {
                    int i15 = i14 + 1;
                    if (i14 != 0) {
                        sb.append(", ");
                    }
                    if (p1Var.p()) {
                        num = Integer.valueOf(p1Var.q());
                    } else {
                        num = null;
                    }
                    sb.append(num);
                    sb.append(": [");
                    int i16 = 0;
                    for (Long longValue : p1Var.r()) {
                        long longValue2 = longValue.longValue();
                        int i17 = i16 + 1;
                        if (i16 != 0) {
                            sb.append(", ");
                        }
                        sb.append(longValue2);
                        i16 = i17;
                    }
                    sb.append("]");
                    i14 = i15;
                }
                sb.append("}\n");
            }
            y(3, sb);
            sb.append("}\n");
        }
    }

    public static final void E(StringBuilder sb, int i6, String str, Object obj) {
        if (obj != null) {
            y(i6 + 1, sb);
            sb.append(str);
            sb.append(": ");
            sb.append(obj);
            sb.append(10);
        }
    }

    public static final void F(StringBuilder sb, int i6, String str, C0617u0 u0Var) {
        String str2;
        if (u0Var != null) {
            y(i6, sb);
            sb.append(str);
            sb.append(" {\n");
            if (u0Var.p()) {
                int z9 = u0Var.z();
                if (z9 == 1) {
                    str2 = "UNKNOWN_COMPARISON_TYPE";
                } else if (z9 == 2) {
                    str2 = "LESS_THAN";
                } else if (z9 == 3) {
                    str2 = "GREATER_THAN";
                } else if (z9 != 4) {
                    str2 = "BETWEEN";
                } else {
                    str2 = "EQUAL";
                }
                E(sb, i6, "comparison_type", str2);
            }
            if (u0Var.q()) {
                E(sb, i6, "match_as_float", Boolean.valueOf(u0Var.r()));
            }
            if (u0Var.s()) {
                E(sb, i6, "comparison_value", u0Var.t());
            }
            if (u0Var.u()) {
                E(sb, i6, "min_comparison_value", u0Var.v());
            }
            if (u0Var.w()) {
                E(sb, i6, "max_comparison_value", u0Var.x());
            }
            y(i6, sb);
            sb.append("}\n");
        }
    }

    public static boolean S(String str) {
        if (str == null || !str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") || str.length() > 310) {
            return false;
        }
        return true;
    }

    public static boolean T(C0580m2 m2Var, int i6) {
        if (i6 >= ((C0614t2) m2Var).f13646c * 64) {
            return false;
        }
        if (((1 << (i6 % 64)) & ((Long) ((C0614t2) m2Var).get(i6 / 64)).longValue()) != 0) {
            return true;
        }
        return false;
    }

    public static ArrayList U(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i6 = 0; i6 < length; i6++) {
            long j = 0;
            for (int i9 = 0; i9 < 64; i9++) {
                int i10 = (i6 * 64) + i9;
                if (i10 >= bitSet.length()) {
                    break;
                }
                if (bitSet.get(i10)) {
                    j |= 1 << i9;
                }
            }
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    public static C0550g2 Z(C0550g2 g2Var, byte[] bArr) {
        C0520a2 a2Var;
        C0520a2 a2Var2 = C0520a2.f13413a;
        if (a2Var2 == null) {
            synchronized (C0520a2.class) {
                try {
                    a2Var = C0520a2.f13413a;
                    if (a2Var == null) {
                        F2 f22 = F2.f13236c;
                        a2Var = C0540e2.J();
                        C0520a2.f13413a = a2Var;
                    }
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
            a2Var2 = a2Var;
        }
        if (a2Var2 != null) {
            g2Var.getClass();
            g2Var.g(bArr, bArr.length, a2Var2);
            return g2Var;
        }
        g2Var.getClass();
        int length = bArr.length;
        C0520a2 a2Var3 = C0520a2.f13413a;
        F2 f23 = F2.f13236c;
        g2Var.g(bArr, length, C0520a2.f13414b);
        return g2Var;
    }

    public static int a0(C0564j1 j1Var, String str) {
        for (int i6 = 0; i6 < ((C0569k1) j1Var.f13543b).V1(); i6++) {
            if (str.equals(((C0569k1) j1Var.f13543b).W1(i6).r())) {
                return i6;
            }
        }
        return -1;
    }

    public static Bundle[] b0(C0585n2 n2Var) {
        ArrayList arrayList = new ArrayList();
        Iterator it = n2Var.iterator();
        while (it.hasNext()) {
            C0544f1 f1Var = (C0544f1) it.next();
            if (f1Var != null) {
                Bundle bundle = new Bundle();
                for (C0544f1 f1Var2 : f1Var.z()) {
                    if (f1Var2.r()) {
                        bundle.putString(f1Var2.q(), f1Var2.s());
                    } else if (f1Var2.t()) {
                        bundle.putLong(f1Var2.q(), f1Var2.u());
                    } else if (f1Var2.x()) {
                        bundle.putDouble(f1Var2.q(), f1Var2.y());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public static HashMap c0(Bundle bundle, boolean z9) {
        HashMap hashMap = new HashMap();
        for (String next : bundle.keySet()) {
            Object obj = bundle.get(next);
            boolean z10 = obj instanceof Parcelable[];
            if (z10 || (obj instanceof ArrayList) || (obj instanceof Bundle)) {
                if (z9) {
                    ArrayList arrayList = new ArrayList();
                    if (z10) {
                        for (Parcelable parcelable : (Parcelable[]) obj) {
                            if (parcelable instanceof Bundle) {
                                arrayList.add(c0((Bundle) parcelable, false));
                            }
                        }
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList2 = (ArrayList) obj;
                        int size = arrayList2.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            Object obj2 = arrayList2.get(i6);
                            if (obj2 instanceof Bundle) {
                                arrayList.add(c0((Bundle) obj2, false));
                            }
                        }
                    } else if (obj instanceof Bundle) {
                        arrayList.add(c0((Bundle) obj, false));
                    }
                    hashMap.put(next, arrayList);
                }
            } else if (obj != null) {
                hashMap.put(next, obj);
            }
        }
        return hashMap;
    }

    public static C0397w q(C0522b bVar) {
        String str;
        Object obj;
        Bundle r7 = r(bVar.f13419c, true);
        if (!r7.containsKey("_o") || (obj = r7.get("_o")) == null) {
            str = "app";
        } else {
            str = obj.toString();
        }
        String str2 = str;
        String g5 = F0.g(bVar.f13417a, F0.f8077a, F0.f8079c);
        if (g5 == null) {
            g5 = bVar.f13417a;
        }
        return new C0397w(g5, new C0395v(r7), str2, bVar.f13418b);
    }

    public static Bundle r(Map map, boolean z9) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                bundle.putString(str, (String) null);
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (!(obj instanceof ArrayList)) {
                bundle.putString(str, obj.toString());
            } else if (z9) {
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                for (int i6 = 0; i6 < size; i6++) {
                    arrayList2.add(r((Map) arrayList.get(i6), false));
                }
                bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
            }
        }
        return bundle;
    }

    public static final void s(C0524b1 b1Var, String str, Long l5) {
        List h5 = b1Var.h();
        int i6 = 0;
        while (true) {
            if (i6 >= h5.size()) {
                i6 = -1;
                break;
            } else if (str.equals(((C0544f1) h5.get(i6)).q())) {
                break;
            } else {
                i6++;
            }
        }
        C0539e1 B9 = C0544f1.B();
        B9.h(str);
        B9.j(l5.longValue());
        if (i6 >= 0) {
            b1Var.b();
            ((C0529c1) b1Var.f13543b).A(i6, (C0544f1) B9.e());
            return;
        }
        b1Var.k(B9);
    }

    public static final Bundle t(List list) {
        Bundle bundle = new Bundle();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0544f1 f1Var = (C0544f1) it.next();
            String q5 = f1Var.q();
            if (f1Var.x()) {
                bundle.putDouble(q5, f1Var.y());
            } else if (f1Var.v()) {
                bundle.putFloat(q5, f1Var.w());
            } else if (f1Var.r()) {
                bundle.putString(q5, f1Var.s());
            } else if (f1Var.t()) {
                bundle.putLong(q5, f1Var.u());
            }
        }
        return bundle;
    }

    public static final C0544f1 u(C0529c1 c1Var, String str) {
        for (C0544f1 f1Var : c1Var.p()) {
            if (f1Var.q().equals(str)) {
                return f1Var;
            }
        }
        return null;
    }

    public static final Serializable v(C0529c1 c1Var, String str) {
        C0544f1 u9 = u(c1Var, str);
        if (u9 == null) {
            return null;
        }
        return B(u9);
    }

    public static final void y(int i6, StringBuilder sb) {
        for (int i9 = 0; i9 < i6; i9++) {
            sb.append("  ");
        }
    }

    public static final void z(Uri.Builder builder, String str, String str2, Set set) {
        if (!set.contains(str) && !TextUtils.isEmpty(str2)) {
            builder.appendQueryParameter(str, str2);
        }
    }

    public boolean G() {
        n();
        ConnectivityManager connectivityManager = (ConnectivityManager) ((C0389s0) this.f2148b).f8732a.getSystemService("connectivity");
        NetworkInfo networkInfo = null;
        if (connectivityManager != null) {
            try {
                networkInfo = connectivityManager.getActiveNetworkInfo();
            } catch (SecurityException unused) {
            }
        }
        if (networkInfo == null || !networkInfo.isConnected()) {
            return false;
        }
        return true;
    }

    public void K(C0608s1 s1Var, Object obj) {
        D.g(obj);
        s1Var.b();
        ((C0613t1) s1Var.f13543b).E();
        s1Var.b();
        ((C0613t1) s1Var.f13543b).G();
        s1Var.b();
        ((C0613t1) s1Var.f13543b).I();
        if (obj instanceof String) {
            s1Var.b();
            ((C0613t1) s1Var.f13543b).D((String) obj);
        } else if (obj instanceof Long) {
            long longValue = ((Long) obj).longValue();
            s1Var.b();
            ((C0613t1) s1Var.f13543b).F(longValue);
        } else if (obj instanceof Double) {
            double doubleValue = ((Double) obj).doubleValue();
            s1Var.b();
            ((C0613t1) s1Var.f13543b).H(doubleValue);
        } else {
            Y y8 = ((C0389s0) this.f2148b).f8737f;
            C0389s0.l(y8);
            y8.f8421g.b(obj, "Ignoring invalid (type) user attribute value");
        }
    }

    public void L(String str, G1 g12, C0559i1 i1Var, C0336a0 a0Var) {
        String str2 = g12.f8094a;
        C0389s0 s0Var = (C0389s0) this.f2148b;
        m();
        n();
        try {
            URL url = new URI(str2).toURL();
            this.f8030c.i0();
            byte[] a3 = i1Var.a();
            C0381p0 p0Var = s0Var.f8738g;
            C0389s0.l(p0Var);
            Map map = g12.f8095b;
            if (map == null) {
                map = Collections.emptyMap();
            }
            p0Var.y(new C0339b0(this, str, url, a3, map, a0Var));
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused) {
            Y y8 = s0Var.f8737f;
            C0389s0.l(y8);
            y8.f8421g.c(Y.u(str), str2, "Failed to parse URL. Not uploading MeasurementBatch. appId");
        }
    }

    public void M(C0539e1 e1Var, Object obj) {
        e1Var.b();
        ((C0544f1) e1Var.f13543b).E();
        e1Var.b();
        ((C0544f1) e1Var.f13543b).G();
        e1Var.b();
        ((C0544f1) e1Var.f13543b).I();
        e1Var.b();
        ((C0544f1) e1Var.f13543b).L();
        if (obj instanceof String) {
            e1Var.i((String) obj);
        } else if (obj instanceof Long) {
            e1Var.j(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            double doubleValue = ((Double) obj).doubleValue();
            e1Var.b();
            ((C0544f1) e1Var.f13543b).H(doubleValue);
        } else if (obj instanceof Bundle[]) {
            ArrayList arrayList = new ArrayList();
            for (Bundle bundle : (Bundle[]) obj) {
                if (bundle != null) {
                    C0539e1 B9 = C0544f1.B();
                    for (String next : bundle.keySet()) {
                        C0539e1 B10 = C0544f1.B();
                        B10.h(next);
                        Object obj2 = bundle.get(next);
                        if (obj2 instanceof Long) {
                            B10.j(((Long) obj2).longValue());
                        } else if (obj2 instanceof String) {
                            B10.i((String) obj2);
                        } else if (obj2 instanceof Double) {
                            double doubleValue2 = ((Double) obj2).doubleValue();
                            B10.b();
                            ((C0544f1) B10.f13543b).H(doubleValue2);
                        }
                        B9.b();
                        ((C0544f1) B9.f13543b).J((C0544f1) B10.e());
                    }
                    if (((C0544f1) B9.f13543b).A() > 0) {
                        arrayList.add((C0544f1) B9.e());
                    }
                }
            }
            e1Var.b();
            ((C0544f1) e1Var.f13543b).K(arrayList);
        } else {
            Y y8 = ((C0389s0) this.f2148b).f8737f;
            C0389s0.l(y8);
            y8.f8421g.b(obj, "Ignoring invalid (type) event param value");
        }
    }

    public z1 N(String str, C0564j1 j1Var, C0524b1 b1Var, String str2) {
        int indexOf;
        String str3 = str;
        C0564j1 j1Var2 = j1Var;
        M3.a();
        C0389s0 s0Var = (C0389s0) this.f2148b;
        if (!s0Var.f8735d.w(str3, H.f8130Q0)) {
            return null;
        }
        s0Var.f8741k.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        G g5 = H.v0;
        C0353g gVar = s0Var.f8735d;
        String[] split = gVar.s(str3, g5).split(",");
        HashSet hashSet = new HashSet(split.length);
        int length = split.length;
        int i6 = 0;
        while (i6 < length) {
            String str4 = split[i6];
            Objects.requireNonNull(str4);
            if (hashSet.add(str4)) {
                i6++;
            } else {
                throw new IllegalArgumentException("duplicate element: " + str4);
            }
        }
        Set unmodifiableSet = Collections.unmodifiableSet(hashSet);
        K1 k12 = this.f8030c;
        H1 h12 = k12.j;
        C0369l0 l0Var = h12.f8030c.f8236a;
        K1.S(l0Var);
        String z9 = l0Var.z(str3);
        Uri.Builder builder = new Uri.Builder();
        C0389s0 s0Var2 = (C0389s0) h12.f2148b;
        builder.scheme(s0Var2.f8735d.s(str3, H.f8185o0));
        boolean isEmpty = TextUtils.isEmpty(z9);
        C0353g gVar2 = s0Var2.f8735d;
        if (!isEmpty) {
            String s3 = gVar2.s(str3, H.f8187p0);
            StringBuilder sb = new StringBuilder(String.valueOf(z9).length() + 1 + String.valueOf(s3).length());
            sb.append(z9);
            sb.append(".");
            sb.append(s3);
            builder.authority(sb.toString());
        } else {
            builder.authority(gVar2.s(str3, H.f8187p0));
        }
        builder.path(gVar2.s(str3, H.f8189q0));
        z(builder, "gmp_app_id", ((C0569k1) j1Var2.f13543b).E(), unmodifiableSet);
        gVar.r();
        z(builder, "gmp_version", String.valueOf(130000), unmodifiableSet);
        String y8 = ((C0569k1) j1Var2.f13543b).y();
        G g9 = H.f8136T0;
        boolean w7 = gVar.w(str3, g9);
        C0369l0 l0Var2 = k12.f8236a;
        if (w7) {
            K1.S(l0Var2);
            if (l0Var2.F(str3)) {
                y8 = "";
            }
        }
        z(builder, "app_instance_id", y8, unmodifiableSet);
        z(builder, "rdid", ((C0569k1) j1Var2.f13543b).v(), unmodifiableSet);
        z(builder, "bundle_id", j1Var.o(), unmodifiableSet);
        String l5 = b1Var.l();
        String g10 = F0.g(l5, F0.f8079c, F0.f8077a);
        if (true != TextUtils.isEmpty(g10)) {
            l5 = g10;
        }
        z(builder, "app_event_name", l5, unmodifiableSet);
        z(builder, "app_version", String.valueOf(((C0569k1) j1Var2.f13543b).K()), unmodifiableSet);
        String i22 = ((C0569k1) j1Var2.f13543b).i2();
        if (gVar.w(str3, g9)) {
            K1.S(l0Var2);
            if (l0Var2.E(str3) && !TextUtils.isEmpty(i22) && (indexOf = i22.indexOf(".")) != -1) {
                i22 = i22.substring(0, indexOf);
            }
        }
        z(builder, "os_version", i22, unmodifiableSet);
        z(builder, "timestamp", String.valueOf(b1Var.m()), unmodifiableSet);
        String str5 = "1";
        if (((C0569k1) j1Var2.f13543b).x()) {
            z(builder, "lat", str5, unmodifiableSet);
        }
        z(builder, "privacy_sandbox_version", String.valueOf(((C0569k1) j1Var2.f13543b).G0()), unmodifiableSet);
        z(builder, "trigger_uri_source", str5, unmodifiableSet);
        z(builder, "trigger_uri_timestamp", String.valueOf(currentTimeMillis), unmodifiableSet);
        z(builder, "request_uuid", str2, unmodifiableSet);
        List<C0544f1> h5 = b1Var.h();
        Bundle bundle = new Bundle();
        for (C0544f1 f1Var : h5) {
            String q5 = f1Var.q();
            if (f1Var.x()) {
                bundle.putString(q5, String.valueOf(f1Var.y()));
            } else if (f1Var.v()) {
                bundle.putString(q5, String.valueOf(f1Var.w()));
            } else if (f1Var.r()) {
                bundle.putString(q5, f1Var.s());
            } else if (f1Var.t()) {
                bundle.putString(q5, String.valueOf(f1Var.u()));
            }
        }
        C(builder, gVar.s(str3, H.f8197u0).split("\\|"), bundle, unmodifiableSet);
        List<C0613t1> unmodifiableList = Collections.unmodifiableList(((C0569k1) j1Var2.f13543b).U1());
        Bundle bundle2 = new Bundle();
        for (C0613t1 t1Var : unmodifiableList) {
            String r7 = t1Var.r();
            if (t1Var.y()) {
                bundle2.putString(r7, String.valueOf(t1Var.z()));
            } else if (t1Var.w()) {
                bundle2.putString(r7, String.valueOf(t1Var.x()));
            } else if (t1Var.s()) {
                bundle2.putString(r7, t1Var.t());
            } else if (t1Var.u()) {
                bundle2.putString(r7, String.valueOf(t1Var.v()));
            }
        }
        C(builder, gVar.s(str3, H.f8195t0).split("\\|"), bundle2, unmodifiableSet);
        if (true != ((C0569k1) j1Var2.f13543b).D0()) {
            str5 = "0";
        }
        z(builder, "dma", str5, unmodifiableSet);
        if (!((C0569k1) j1Var2.f13543b).F0().isEmpty()) {
            z(builder, "dma_cps", ((C0569k1) j1Var2.f13543b).F0(), unmodifiableSet);
        }
        if (((C0569k1) j1Var2.f13543b).L0()) {
            P0 M02 = ((C0569k1) j1Var2.f13543b).M0();
            if (!M02.z().isEmpty()) {
                z(builder, "dl_gclid", M02.z(), unmodifiableSet);
            }
            if (!M02.B().isEmpty()) {
                z(builder, "dl_gbraid", M02.B(), unmodifiableSet);
            }
            if (!M02.D().isEmpty()) {
                z(builder, "dl_gs", M02.D(), unmodifiableSet);
            }
            if (M02.F() > 0) {
                z(builder, "dl_ss_ts", String.valueOf(M02.F()), unmodifiableSet);
            }
            if (!M02.H().isEmpty()) {
                z(builder, "mr_gclid", M02.H(), unmodifiableSet);
            }
            if (!M02.J().isEmpty()) {
                z(builder, "mr_gbraid", M02.J(), unmodifiableSet);
            }
            if (!M02.L().isEmpty()) {
                z(builder, "mr_gs", M02.L(), unmodifiableSet);
            }
            if (M02.N() > 0) {
                z(builder, "mr_click_ts", String.valueOf(M02.N()), unmodifiableSet);
            }
        }
        return new z1(1, currentTimeMillis, builder.build().toString());
    }

    public C0529c1 O(C0388s sVar) {
        C0524b1 z9 = C0529c1.z();
        z9.b();
        ((C0529c1) z9.f13543b).H(sVar.f8722c);
        C0395v vVar = (C0395v) sVar.f8726g;
        Objects.requireNonNull(vVar);
        Bundle bundle = vVar.f8782a;
        for (String next : bundle.keySet()) {
            C0539e1 B9 = C0544f1.B();
            B9.h(next);
            Object obj = bundle.get(next);
            D.g(obj);
            M(B9, obj);
            z9.k(B9);
        }
        String str = (String) sVar.f8725f;
        if (!TextUtils.isEmpty(str) && bundle.get("_o") == null) {
            C0539e1 B10 = C0544f1.B();
            B10.h("_o");
            B10.i(str);
            z9.j((C0544f1) B10.e());
        }
        return (C0529c1) z9.e();
    }

    public String P(C0559i1 i1Var) {
        Long l5;
        Long l7;
        String str;
        String str2;
        String str3;
        String str4;
        S0 I02;
        StringBuilder b9 = e.b("\nbatch {\n");
        if (i1Var.u()) {
            E(b9, 0, "upload_subdomain", i1Var.v());
        }
        if (i1Var.s()) {
            E(b9, 0, "sgtm_join_id", i1Var.t());
        }
        for (C0569k1 k1Var : i1Var.p()) {
            if (k1Var != null) {
                y(1, b9);
                b9.append("bundle {\n");
                if (k1Var.P()) {
                    E(b9, 1, "protocol_version", Integer.valueOf(k1Var.P0()));
                }
                W3 w32 = (W3) V3.f13372b.f13373a.f5284a;
                C0389s0 s0Var = (C0389s0) this.f2148b;
                if (s0Var.f8735d.w(k1Var.p(), H.f8125N0) && k1Var.v0()) {
                    E(b9, 1, "session_stitching_token", k1Var.w0());
                }
                E(b9, 1, "platform", k1Var.h2());
                if (k1Var.r()) {
                    E(b9, 1, "gmp_version", Long.valueOf(k1Var.s()));
                }
                if (k1Var.t()) {
                    E(b9, 1, "uploading_gmp_version", Long.valueOf(k1Var.u()));
                }
                if (k1Var.r0()) {
                    E(b9, 1, "dynamite_version", Long.valueOf(k1Var.s0()));
                }
                if (k1Var.L()) {
                    E(b9, 1, "config_version", Long.valueOf(k1Var.M()));
                }
                E(b9, 1, "gmp_app_id", k1Var.E());
                E(b9, 1, "app_id", k1Var.p());
                E(b9, 1, "app_version", k1Var.q());
                if (k1Var.J()) {
                    E(b9, 1, "app_version_major", Integer.valueOf(k1Var.K()));
                }
                E(b9, 1, "firebase_instance_id", k1Var.I());
                if (k1Var.z()) {
                    E(b9, 1, "dev_cert_hash", Long.valueOf(k1Var.A()));
                }
                E(b9, 1, "app_store", k1Var.n2());
                if (k1Var.X1()) {
                    E(b9, 1, "upload_timestamp_millis", Long.valueOf(k1Var.Y1()));
                }
                if (k1Var.Z1()) {
                    E(b9, 1, "start_timestamp_millis", Long.valueOf(k1Var.a2()));
                }
                if (k1Var.b2()) {
                    E(b9, 1, "end_timestamp_millis", Long.valueOf(k1Var.c2()));
                }
                if (k1Var.d2()) {
                    E(b9, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(k1Var.e2()));
                }
                if (k1Var.f2()) {
                    E(b9, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(k1Var.g2()));
                }
                E(b9, 1, "app_instance_id", k1Var.y());
                E(b9, 1, "resettable_device_id", k1Var.v());
                E(b9, 1, "ds_id", k1Var.O());
                if (k1Var.w()) {
                    E(b9, 1, "limited_ad_tracking", Boolean.valueOf(k1Var.x()));
                }
                E(b9, 1, "os_version", k1Var.i2());
                E(b9, 1, "device_model", k1Var.j2());
                E(b9, 1, "user_default_language", k1Var.k2());
                if (k1Var.l2()) {
                    E(b9, 1, "time_zone_offset_minutes", Integer.valueOf(k1Var.m2()));
                }
                if (k1Var.B()) {
                    E(b9, 1, "bundle_sequential_index", Integer.valueOf(k1Var.C()));
                }
                if (k1Var.J0()) {
                    E(b9, 1, "delivery_index", Integer.valueOf(k1Var.K0()));
                }
                if (k1Var.F()) {
                    E(b9, 1, "service_upload", Boolean.valueOf(k1Var.G()));
                }
                E(b9, 1, "health_monitor", k1Var.D());
                if (k1Var.p0()) {
                    E(b9, 1, "retry_counter", Integer.valueOf(k1Var.q0()));
                }
                if (k1Var.t0()) {
                    E(b9, 1, "consent_signals", k1Var.u0());
                }
                if (k1Var.C0()) {
                    E(b9, 1, "is_dma_region", Boolean.valueOf(k1Var.D0()));
                }
                if (k1Var.E0()) {
                    E(b9, 1, "core_platform_services", k1Var.F0());
                }
                if (k1Var.A0()) {
                    E(b9, 1, "consent_diagnostics", k1Var.B0());
                }
                if (k1Var.x0()) {
                    E(b9, 1, "target_os_version", Long.valueOf(k1Var.y0()));
                }
                M3.a();
                if (s0Var.f8735d.w(k1Var.p(), H.f8130Q0)) {
                    E(b9, 1, "ad_services_version", Integer.valueOf(k1Var.G0()));
                    if (k1Var.H0() && (I02 = k1Var.I0()) != null) {
                        y(2, b9);
                        b9.append("attribution_eligibility_status {\n");
                        E(b9, 2, "eligible", Boolean.valueOf(I02.p()));
                        E(b9, 2, "no_access_adservices_attribution_permission", Boolean.valueOf(I02.q()));
                        E(b9, 2, "pre_r", Boolean.valueOf(I02.r()));
                        E(b9, 2, "r_extensions_too_old", Boolean.valueOf(I02.s()));
                        E(b9, 2, "adservices_extension_too_old", Boolean.valueOf(I02.t()));
                        E(b9, 2, "ad_storage_not_allowed", Boolean.valueOf(I02.u()));
                        E(b9, 2, "measurement_manager_disabled", Boolean.valueOf(I02.v()));
                        y(2, b9);
                        b9.append("}\n");
                    }
                }
                if (k1Var.L0()) {
                    P0 M02 = k1Var.M0();
                    y(2, b9);
                    b9.append("ad_campaign_info {\n");
                    if (M02.y()) {
                        E(b9, 2, "deep_link_gclid", M02.z());
                    }
                    if (M02.A()) {
                        E(b9, 2, "deep_link_gbraid", M02.B());
                    }
                    if (M02.C()) {
                        E(b9, 2, "deep_link_gad_source", M02.D());
                    }
                    if (M02.E()) {
                        E(b9, 2, "deep_link_session_millis", Long.valueOf(M02.F()));
                    }
                    if (M02.G()) {
                        E(b9, 2, "market_referrer_gclid", M02.H());
                    }
                    if (M02.I()) {
                        E(b9, 2, "market_referrer_gbraid", M02.J());
                    }
                    if (M02.K()) {
                        E(b9, 2, "market_referrer_gad_source", M02.L());
                    }
                    if (M02.M()) {
                        E(b9, 2, "market_referrer_click_millis", Long.valueOf(M02.N()));
                    }
                    y(2, b9);
                    b9.append("}\n");
                }
                if (k1Var.Q()) {
                    E(b9, 1, "batching_timestamp_millis", Long.valueOf(k1Var.R()));
                }
                if (k1Var.N0()) {
                    C0603r1 O02 = k1Var.O0();
                    y(2, b9);
                    b9.append("sgtm_diagnostics {\n");
                    int t2 = O02.t();
                    if (t2 == 1) {
                        str3 = "UPLOAD_TYPE_UNKNOWN";
                    } else if (t2 == 2) {
                        str3 = "GA_UPLOAD";
                    } else if (t2 == 3) {
                        str3 = "SDK_CLIENT_UPLOAD";
                    } else if (t2 != 4) {
                        str3 = "SDK_SERVICE_UPLOAD";
                    } else {
                        str3 = "PACKAGE_SERVICE_UPLOAD";
                    }
                    E(b9, 2, "upload_type", str3);
                    E(b9, 2, "client_upload_eligibility", h.A(O02.p()));
                    int u9 = O02.u();
                    if (u9 == 1) {
                        str4 = "SERVICE_UPLOAD_ELIGIBILITY_UNKNOWN";
                    } else if (u9 == 2) {
                        str4 = "SERVICE_UPLOAD_ELIGIBLE";
                    } else if (u9 == 3) {
                        str4 = "NOT_IN_ROLLOUT";
                    } else if (u9 == 4) {
                        str4 = "MISSING_SGTM_SETTINGS";
                    } else if (u9 != 5) {
                        str4 = "NON_PLAY_MISSING_SGTM_SERVER_URL";
                    } else {
                        str4 = "MISSING_SGTM_PROXY_INFO";
                    }
                    E(b9, 2, "service_upload_eligibility", str4);
                    y(2, b9);
                    b9.append("}\n");
                }
                if (k1Var.S()) {
                    Y0 T7 = k1Var.T();
                    y(2, b9);
                    b9.append("consent_info_extra {\n");
                    for (X0 x02 : T7.p()) {
                        y(3, b9);
                        b9.append("limited_data_modes {\n");
                        int q5 = x02.q();
                        if (q5 == 1) {
                            str = "CONSENT_TYPE_UNSPECIFIED";
                        } else if (q5 == 2) {
                            str = "AD_STORAGE";
                        } else if (q5 == 3) {
                            str = "ANALYTICS_STORAGE";
                        } else if (q5 != 4) {
                            str = "AD_PERSONALIZATION";
                        } else {
                            str = "AD_USER_DATA";
                        }
                        E(b9, 3, "type", str);
                        int r7 = x02.r();
                        if (r7 == 1) {
                            str2 = "NOT_LIMITED";
                        } else if (r7 != 2) {
                            str2 = "NO_DATA_MODE";
                        } else {
                            str2 = "LIMITED_MODE";
                        }
                        E(b9, 3, "mode", str2);
                        y(3, b9);
                        b9.append("}\n");
                    }
                    y(2, b9);
                    b9.append("}\n");
                }
                C0585n2<C0613t1> U12 = k1Var.U1();
                T t4 = s0Var.j;
                if (U12 != null) {
                    for (C0613t1 t1Var : U12) {
                        if (t1Var != null) {
                            y(2, b9);
                            b9.append("user_property {\n");
                            Double d9 = null;
                            if (t1Var.p()) {
                                l5 = Long.valueOf(t1Var.q());
                            } else {
                                l5 = null;
                            }
                            E(b9, 2, "set_timestamp_millis", l5);
                            E(b9, 2, "name", t4.c(t1Var.r()));
                            E(b9, 2, "string_value", t1Var.t());
                            if (t1Var.u()) {
                                l7 = Long.valueOf(t1Var.v());
                            } else {
                                l7 = null;
                            }
                            E(b9, 2, "int_value", l7);
                            if (t1Var.y()) {
                                d9 = Double.valueOf(t1Var.z());
                            }
                            E(b9, 2, "double_value", d9);
                            y(2, b9);
                            b9.append("}\n");
                        }
                    }
                }
                C0585n2<U0> H8 = k1Var.H();
                if (H8 != null) {
                    for (U0 u02 : H8) {
                        if (u02 != null) {
                            y(2, b9);
                            b9.append("audience_membership {\n");
                            if (u02.p()) {
                                E(b9, 2, "audience_id", Integer.valueOf(u02.q()));
                            }
                            if (u02.u()) {
                                E(b9, 2, "new_audience", Boolean.valueOf(u02.v()));
                            }
                            D(b9, "current_data", u02.r());
                            if (u02.s()) {
                                D(b9, "previous_data", u02.t());
                            }
                            y(2, b9);
                            b9.append("}\n");
                        }
                    }
                }
                List<C0529c1> P12 = k1Var.P1();
                if (P12 != null) {
                    for (C0529c1 c1Var : P12) {
                        if (c1Var != null) {
                            y(2, b9);
                            b9.append("event {\n");
                            E(b9, 2, "name", t4.a(c1Var.s()));
                            if (c1Var.t()) {
                                E(b9, 2, "timestamp_millis", Long.valueOf(c1Var.u()));
                            }
                            if (c1Var.v()) {
                                E(b9, 2, "previous_timestamp_millis", Long.valueOf(c1Var.w()));
                            }
                            if (c1Var.x()) {
                                E(b9, 2, "count", Integer.valueOf(c1Var.y()));
                            }
                            if (c1Var.q() != 0) {
                                w(b9, 2, (C0585n2) c1Var.p());
                            }
                            y(2, b9);
                            b9.append("}\n");
                        }
                    }
                }
                y(1, b9);
                b9.append("}\n");
            }
        }
        b9.append("} // End-of-batch\n");
        return b9.toString();
    }

    public String Q(C0627w0 w0Var) {
        StringBuilder b9 = e.b("\nproperty_filter {\n");
        if (w0Var.p()) {
            E(b9, 0, "filter_id", Integer.valueOf(w0Var.q()));
        }
        E(b9, 0, "property_name", ((C0389s0) this.f2148b).j.c(w0Var.r()));
        String A9 = A(w0Var.t(), w0Var.u(), w0Var.w());
        if (!A9.isEmpty()) {
            E(b9, 0, "filter_type", A9);
        }
        x(b9, 1, w0Var.s());
        b9.append("}\n");
        return b9.toString();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002e, code lost:
        r1.recycle();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0031, code lost:
        throw r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0018, code lost:
        r5 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:?, code lost:
        r5 = ((b3.C0389s0) r4.f2148b).f8737f;
        b3.C0389s0.l(r5);
        r5.f8421g.a("Failed to load parcelable from buffer");
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:8:0x001a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.os.Parcelable R(byte[] r5, android.os.Parcelable.Creator r6) {
        /*
            r4 = this;
            r0 = 0
            if (r5 != 0) goto L_0x0004
            return r0
        L_0x0004:
            android.os.Parcel r1 = android.os.Parcel.obtain()
            int r2 = r5.length     // Catch:{ b -> 0x001a }
            r3 = 0
            r1.unmarshall(r5, r3, r2)     // Catch:{ b -> 0x001a }
            r1.setDataPosition(r3)     // Catch:{ b -> 0x001a }
            java.lang.Object r5 = r6.createFromParcel(r1)     // Catch:{ b -> 0x001a }
            android.os.Parcelable r5 = (android.os.Parcelable) r5     // Catch:{ b -> 0x001a }
            r0 = r5
            goto L_0x002a
        L_0x0018:
            r5 = move-exception
            goto L_0x002e
        L_0x001a:
            java.lang.Object r5 = r4.f2148b     // Catch:{ all -> 0x0018 }
            b3.s0 r5 = (b3.C0389s0) r5     // Catch:{ all -> 0x0018 }
            b3.Y r5 = r5.f8737f     // Catch:{ all -> 0x0018 }
            b3.C0389s0.l(r5)     // Catch:{ all -> 0x0018 }
            b3.W r5 = r5.f8421g     // Catch:{ all -> 0x0018 }
            java.lang.String r6 = "Failed to load parcelable from buffer"
            r5.a(r6)     // Catch:{ all -> 0x0018 }
        L_0x002a:
            r1.recycle()
            return r0
        L_0x002e:
            r1.recycle()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.C0342c0.R(byte[], android.os.Parcelable$Creator):android.os.Parcelable");
    }

    public List V(C0580m2 m2Var, List list) {
        int i6;
        ArrayList arrayList = new ArrayList(m2Var);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            int intValue = num.intValue();
            C0389s0 s0Var = (C0389s0) this.f2148b;
            if (intValue < 0) {
                Y y8 = s0Var.f8737f;
                C0389s0.l(y8);
                y8.j.b(num, "Ignoring negative bit index to be cleared");
            } else {
                int intValue2 = num.intValue() / 64;
                if (intValue2 >= arrayList.size()) {
                    Y y9 = s0Var.f8737f;
                    C0389s0.l(y9);
                    y9.j.c(num, Integer.valueOf(arrayList.size()), "Ignoring bit index greater than bitSet size");
                } else {
                    arrayList.set(intValue2, Long.valueOf(((Long) arrayList.get(intValue2)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i9 = size2;
            i6 = size;
            size = i9;
            if (size >= 0 && ((Long) arrayList.get(size)).longValue() == 0) {
                size2 = size - 1;
            }
        }
        return arrayList.subList(0, i6);
    }

    public boolean W(long j, long j5) {
        if (j == 0 || j5 <= 0) {
            return true;
        }
        ((C0389s0) this.f2148b).f8741k.getClass();
        if (Math.abs(System.currentTimeMillis() - j) > j5) {
            return true;
        }
        return false;
    }

    public long X(byte[] bArr) {
        D.g(bArr);
        C0389s0 s0Var = (C0389s0) this.f2148b;
        P1 p12 = s0Var.f8740i;
        C0389s0.j(p12);
        p12.m();
        MessageDigest D9 = P1.D();
        if (D9 != null) {
            return P1.E(D9.digest(bArr));
        }
        Y y8 = s0Var.f8737f;
        C0389s0.l(y8);
        y8.f8421g.a("Failed to get MD5");
        return 0;
    }

    public byte[] Y(byte[] bArr) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e9) {
            Y y8 = ((C0389s0) this.f2148b).f8737f;
            C0389s0.l(y8);
            y8.f8421g.b(e9, "Failed to gzip content");
            throw e9;
        }
    }

    public final void p() {
        int i6 = this.f8476e;
    }

    public void w(StringBuilder sb, int i6, C0585n2 n2Var) {
        String str;
        String str2;
        Long l5;
        if (n2Var != null) {
            int i9 = i6 + 1;
            Iterator it = n2Var.iterator();
            while (it.hasNext()) {
                C0544f1 f1Var = (C0544f1) it.next();
                if (f1Var != null) {
                    y(i9, sb);
                    sb.append("param {\n");
                    Double d9 = null;
                    if (f1Var.p()) {
                        str = ((C0389s0) this.f2148b).j.b(f1Var.q());
                    } else {
                        str = null;
                    }
                    E(sb, i9, "name", str);
                    if (f1Var.r()) {
                        str2 = f1Var.s();
                    } else {
                        str2 = null;
                    }
                    E(sb, i9, "string_value", str2);
                    if (f1Var.t()) {
                        l5 = Long.valueOf(f1Var.u());
                    } else {
                        l5 = null;
                    }
                    E(sb, i9, "int_value", l5);
                    if (f1Var.x()) {
                        d9 = Double.valueOf(f1Var.y());
                    }
                    E(sb, i9, "double_value", d9);
                    if (f1Var.A() > 0) {
                        w(sb, i9, (C0585n2) f1Var.z());
                    }
                    y(i9, sb);
                    sb.append("}\n");
                }
            }
        }
    }

    public void x(StringBuilder sb, int i6, C0602r0 r0Var) {
        String str;
        if (r0Var != null) {
            y(i6, sb);
            sb.append("filter {\n");
            if (r0Var.t()) {
                E(sb, i6, "complement", Boolean.valueOf(r0Var.u()));
            }
            if (r0Var.v()) {
                E(sb, i6, "param_name", ((C0389s0) this.f2148b).j.b(r0Var.w()));
            }
            if (r0Var.p()) {
                int i9 = i6 + 1;
                C0632x0 q5 = r0Var.q();
                if (q5 != null) {
                    y(i9, sb);
                    sb.append("string_filter {\n");
                    if (q5.p()) {
                        switch (q5.x()) {
                            case 1:
                                str = "UNKNOWN_MATCH_TYPE";
                                break;
                            case 2:
                                str = "REGEXP";
                                break;
                            case 3:
                                str = "BEGINS_WITH";
                                break;
                            case 4:
                                str = "ENDS_WITH";
                                break;
                            case 5:
                                str = "PARTIAL";
                                break;
                            case 6:
                                str = "EXACT";
                                break;
                            default:
                                str = "IN_LIST";
                                break;
                        }
                        E(sb, i9, "match_type", str);
                    }
                    if (q5.q()) {
                        E(sb, i9, "expression", q5.r());
                    }
                    if (q5.s()) {
                        E(sb, i9, "case_sensitive", Boolean.valueOf(q5.t()));
                    }
                    if (q5.v() > 0) {
                        y(i6 + 2, sb);
                        sb.append("expression_list {\n");
                        for (String append : q5.u()) {
                            y(i6 + 3, sb);
                            sb.append(append);
                            sb.append("\n");
                        }
                        sb.append("}\n");
                    }
                    y(i9, sb);
                    sb.append("}\n");
                }
            }
            if (r0Var.r()) {
                F(sb, i6 + 1, "number_filter", r0Var.s());
            }
            y(i6, sb);
            sb.append("}\n");
        }
    }

    private final void H() {
    }

    private final void I() {
    }

    private final void J() {
    }
}
