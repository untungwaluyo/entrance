package b3;

import C.c;
import I4.w;
import M5.b;
import O5.a;
import S4.n;
import S4.o;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.cardview.widget.CardView;
import com.google.android.gms.internal.measurement.A1;
import com.google.android.gms.internal.measurement.C0526b3;
import com.google.android.gms.internal.measurement.C0561i3;
import com.google.android.gms.internal.measurement.C0566j3;
import com.google.android.gms.internal.measurement.C0571k3;
import com.google.android.gms.internal.measurement.C0591o3;
import com.google.android.gms.internal.measurement.C0596p3;
import com.google.android.gms.internal.measurement.C0601q3;
import com.google.android.gms.internal.measurement.C0605r3;
import com.google.android.gms.internal.measurement.C0610s3;
import com.google.android.gms.internal.measurement.C0615t3;
import com.google.android.gms.internal.measurement.G3;
import com.google.android.gms.internal.measurement.H3;
import com.google.android.gms.internal.measurement.I3;
import com.google.android.gms.internal.measurement.J3;
import com.google.android.gms.internal.measurement.L3;
import com.google.android.gms.internal.measurement.M3;
import com.google.android.gms.internal.measurement.O3;
import com.google.android.gms.internal.measurement.Y3;
import com.google.android.gms.internal.measurement.Z2;
import com.google.android.gms.internal.measurement.Z3;
import com.google.android.gms.internal.measurement.a4;
import e2.C0865c;
import h6.C1059n;
import id.masook.masookpersonal.data.remote.api.APIServices;
import io.sentry.C1219j1;
import io.sentry.ILogger;
import io.sentry.S1;
import io.sentry.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.k;
import q4.C1612a;
import q8.C1618B;
import q8.C1619C;
import t.C1734a;
import t.C1735b;

/* renamed from: b3.z  reason: case insensitive filesystem */
public /* synthetic */ class C0403z implements C0399x, C0865c, C1612a {

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ C0403z f8818b = new C0403z(0);

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ C0403z f8819c = new C0403z(1);

    /* renamed from: d  reason: collision with root package name */
    public static final /* synthetic */ C0403z f8820d = new C0403z(2);

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ C0403z f8821e = new C0403z(3);

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ C0403z f8822f = new C0403z(4);

    /* renamed from: g  reason: collision with root package name */
    public static final /* synthetic */ C0403z f8823g = new C0403z(5);

    /* renamed from: h  reason: collision with root package name */
    public static final /* synthetic */ C0403z f8824h = new C0403z(6);

    /* renamed from: i  reason: collision with root package name */
    public static final /* synthetic */ C0403z f8825i = new C0403z(7);
    public static final /* synthetic */ C0403z j = new C0403z(8);

    /* renamed from: k  reason: collision with root package name */
    public static final /* synthetic */ C0403z f8826k = new C0403z(9);

    /* renamed from: l  reason: collision with root package name */
    public static final /* synthetic */ C0403z f8827l = new C0403z(10);

    /* renamed from: m  reason: collision with root package name */
    public static final /* synthetic */ C0403z f8828m = new C0403z(11);

    /* renamed from: n  reason: collision with root package name */
    public static final /* synthetic */ C0403z f8829n = new C0403z(12);

    /* renamed from: o  reason: collision with root package name */
    public static final /* synthetic */ C0403z f8830o = new C0403z(13);

    /* renamed from: p  reason: collision with root package name */
    public static final /* synthetic */ C0403z f8831p = new C0403z(14);

    /* renamed from: q  reason: collision with root package name */
    public static final /* synthetic */ C0403z f8832q = new C0403z(15);

    /* renamed from: r  reason: collision with root package name */
    public static final /* synthetic */ C0403z f8833r = new C0403z(16);

    /* renamed from: s  reason: collision with root package name */
    public static final /* synthetic */ C0403z f8834s = new C0403z(17);

    /* renamed from: t  reason: collision with root package name */
    public static final /* synthetic */ C0403z f8835t = new C0403z(18);

    /* renamed from: u  reason: collision with root package name */
    public static final /* synthetic */ C0403z f8836u = new C0403z(19);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8837a;

    public /* synthetic */ C0403z(int i6) {
        this.f8837a = i6;
    }

    public static APIServices b(Context context) {
        k.f(context, "context");
        C1618B b9 = new C1618B();
        c cVar = new c(new M5.c(context), new b(context, new M5.c(context)));
        b9.f22392c.add(new a(cVar, 0));
        b9.f22397h = new K4.c((Object) cVar, 12);
        b9.f22398i = true;
        b9.j = true;
        b9.f22395f = true;
        b9.f22400l = null;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        b9.a(timeUnit);
        b9.c(timeUnit);
        b9.b(timeUnit);
        A1.g(context, b9);
        C1619C c9 = new C1619C(b9);
        o oVar = new o();
        oVar.b(new C1059n());
        n a3 = oVar.a();
        w wVar = new w(7);
        wVar.c();
        ((ArrayList) wVar.f2685d).add(new S8.a(a3));
        wVar.f2683b = c9;
        return (APIServices) wVar.d().i();
    }

    public static boolean d(m2 m2Var, String str) {
        ILogger iLogger;
        if (m2Var != null) {
            iLogger = m2Var.getLogger();
        } else {
            iLogger = null;
        }
        return g(str, iLogger);
    }

    public static boolean g(String str, ILogger iLogger) {
        if (h(str, iLogger) != null) {
            return true;
        }
        return false;
    }

    public static Class h(String str, ILogger iLogger) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            if (iLogger == null) {
                return null;
            }
            iLogger.h(S1.INFO, "Class not available: ".concat(str), new Object[0]);
            return null;
        } catch (UnsatisfiedLinkError e9) {
            if (iLogger == null) {
                return null;
            }
            iLogger.q(S1.ERROR, "Failed to load (UnsatisfiedLinkError) ".concat(str), e9);
            return null;
        } catch (Throwable th) {
            if (iLogger == null) {
                return null;
            }
            iLogger.q(S1.ERROR, "Failed to initialize ".concat(str), th);
            return null;
        }
    }

    public Object a() {
        switch (this.f8837a) {
            case 0:
                List list = H.f8148a;
                Z2.f13404b.get();
                Long l5 = (Long) C0526b3.f13464i.b();
                l5.getClass();
                return l5;
            case 1:
                List list2 = H.f8148a;
                Z2.f13404b.get();
                Long l7 = (Long) C0526b3.f13430F.b();
                l7.getClass();
                return l7;
            case 2:
                List list3 = H.f8148a;
                Z2.f13404b.get();
                return Integer.valueOf((int) ((Long) C0526b3.f13484s0.b()).longValue());
            case 3:
                List list4 = H.f8148a;
                Z2.f13404b.get();
                return Integer.valueOf((int) ((Long) C0526b3.f13485t.b()).longValue());
            case 4:
                List list5 = H.f8148a;
                J3.f13264b.get();
                return (String) L3.f13284f.b();
            case 5:
                List list6 = H.f8148a;
                J3.f13264b.get();
                return Integer.valueOf((int) ((Long) L3.f13282d.b()).longValue());
            case 6:
                List list7 = H.f8148a;
                Z2.f13404b.get();
                return Integer.valueOf((int) ((Long) C0526b3.f13479q.b()).longValue());
            case 7:
                List list8 = H.f8148a;
                Z2.f13404b.get();
                return Integer.valueOf((int) ((Long) C0526b3.f13466j0.b()).longValue());
            case 8:
                List list9 = H.f8148a;
                Z2.f13404b.get();
                return (String) C0526b3.f13448Y.b();
            case 9:
                List list10 = H.f8148a;
                Z2.f13404b.get();
                return (String) C0526b3.f13491w0.b();
            case 10:
                List list11 = H.f8148a;
                Z2.f13404b.get();
                Long l8 = (Long) C0526b3.f13449Z.b();
                l8.getClass();
                return l8;
            case 11:
                List list12 = H.f8148a;
                Z2.f13404b.get();
                return Integer.valueOf((int) ((Long) C0526b3.f13489v.b()).longValue());
            case 12:
                List list13 = H.f8148a;
                C0610s3 s3Var = (C0610s3) C0605r3.f13622b.f13623a.f5284a;
                Boolean bool = (Boolean) C0615t3.f13648b.b();
                bool.getClass();
                return bool;
            case 13:
                List list14 = H.f8148a;
                H3 h32 = (H3) G3.f13247b.f13248a.f5284a;
                Boolean bool2 = (Boolean) I3.f13257a.b();
                bool2.getClass();
                return bool2;
            case 14:
                List list15 = H.f8148a;
                C0596p3 p3Var = (C0596p3) C0591o3.f13602b.f13603a.f5284a;
                Boolean bool3 = (Boolean) C0601q3.f13610a.b();
                bool3.getClass();
                return bool3;
            case 15:
                List list16 = H.f8148a;
                M3.f13292b.get();
                Boolean bool4 = (Boolean) O3.f13311f.b();
                bool4.getClass();
                return bool4;
            case 16:
                List list17 = H.f8148a;
                M3.f13292b.get();
                Boolean bool5 = (Boolean) O3.f13312g.b();
                bool5.getClass();
                return bool5;
            case 17:
                List list18 = H.f8148a;
                C0566j3 j3Var = (C0566j3) C0561i3.f13562b.f13563a.f5284a;
                Boolean bool6 = (Boolean) C0571k3.f13570a.b();
                bool6.getClass();
                return bool6;
            case 18:
                List list19 = H.f8148a;
                Z2.f13404b.get();
                return Integer.valueOf((int) ((Long) C0526b3.f13474n0.b()).longValue());
            default:
                Z3 z32 = (Z3) Y3.f13392b.f13393a.f5284a;
                return new Boolean(((Boolean) a4.f13415a.b()).booleanValue());
        }
    }

    public Signature[] c(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    public StackTraceElement[] f(StackTraceElement[] stackTraceElementArr) {
        int i6;
        HashMap hashMap = new HashMap();
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[stackTraceElementArr.length];
        int i9 = 0;
        int i10 = 0;
        int i11 = 1;
        while (i9 < stackTraceElementArr.length) {
            StackTraceElement stackTraceElement = stackTraceElementArr[i9];
            Integer num = (Integer) hashMap.get(stackTraceElement);
            if (num != null) {
                int intValue = num.intValue();
                int i12 = i9 - intValue;
                if (i9 + i12 <= stackTraceElementArr.length) {
                    int i13 = 0;
                    while (true) {
                        if (i13 >= i12) {
                            int intValue2 = i9 - num.intValue();
                            if (i11 < 10) {
                                System.arraycopy(stackTraceElementArr, i9, stackTraceElementArr2, i10, intValue2);
                                i10 += intValue2;
                                i11++;
                            }
                            i6 = (intValue2 - 1) + i9;
                        } else if (!stackTraceElementArr[intValue + i13].equals(stackTraceElementArr[i9 + i13])) {
                            break;
                        } else {
                            i13++;
                        }
                    }
                    hashMap.put(stackTraceElement, Integer.valueOf(i9));
                    i9 = i6 + 1;
                }
            }
            stackTraceElementArr2[i10] = stackTraceElementArr[i9];
            i10++;
            i6 = i9;
            i11 = 1;
            hashMap.put(stackTraceElement, Integer.valueOf(i9));
            i9 = i6 + 1;
        }
        StackTraceElement[] stackTraceElementArr3 = new StackTraceElement[i10];
        System.arraycopy(stackTraceElementArr2, 0, stackTraceElementArr3, 0, i10);
        if (i10 < stackTraceElementArr.length) {
            return stackTraceElementArr3;
        }
        return stackTraceElementArr;
    }

    public void i(C1219j1 j1Var, float f9) {
        C1734a aVar = (C1734a) ((Drawable) j1Var.f19015b);
        CardView cardView = (CardView) j1Var.f19016c;
        boolean useCompatPadding = cardView.getUseCompatPadding();
        boolean preventCornerOverlap = cardView.getPreventCornerOverlap();
        if (!(f9 == aVar.f23326e && aVar.f23327f == useCompatPadding && aVar.f23328g == preventCornerOverlap)) {
            aVar.f23326e = f9;
            aVar.f23327f = useCompatPadding;
            aVar.f23328g = preventCornerOverlap;
            aVar.b((Rect) null);
            aVar.invalidateSelf();
        }
        if (!cardView.getUseCompatPadding()) {
            j1Var.K(0, 0, 0, 0);
            return;
        }
        C1734a aVar2 = (C1734a) ((Drawable) j1Var.f19015b);
        float f10 = aVar2.f23326e;
        float f11 = aVar2.f23322a;
        int ceil = (int) Math.ceil((double) C1735b.a(f10, f11, cardView.getPreventCornerOverlap()));
        int ceil2 = (int) Math.ceil((double) C1735b.b(f10, f11, cardView.getPreventCornerOverlap()));
        j1Var.K(ceil, ceil2, ceil, ceil2);
    }

    public void e(Object obj) {
    }
}
