package android.support.v4.media.session;

import A1.c;
import I4.w;
import O2.a;
import V2.n;
import androidx.lifecycle.X;
import androidx.lifecycle.Z;
import com.google.android.gms.internal.measurement.A1;
import com.google.android.gms.internal.measurement.C0552h;
import com.google.android.gms.internal.measurement.C0562j;
import com.google.android.gms.internal.measurement.C0582n;
import com.google.android.gms.internal.measurement.C0585n2;
import com.google.android.gms.internal.measurement.C0597q;
import com.google.android.gms.internal.measurement.C0611t;
import com.google.android.gms.internal.measurement.H2;
import com.google.android.gms.internal.measurement.Z1;
import io.sentry.ILogger;
import io.sentry.S1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.d;
import kotlin.jvm.internal.j;

public abstract /* synthetic */ class h {
    public static /* synthetic */ String A(int i6) {
        switch (i6) {
            case 1:
                return "CLIENT_UPLOAD_ELIGIBILITY_UNKNOWN";
            case 2:
                return "CLIENT_UPLOAD_ELIGIBLE";
            case 3:
                return "MEASUREMENT_SERVICE_NOT_ENABLED";
            case 4:
                return "ANDROID_TOO_OLD";
            case 5:
                return "NON_PLAY_MODE";
            case 6:
                return "SDK_TOO_OLD";
            case 7:
                return "MISSING_JOB_SCHEDULER";
            case 8:
                return "NOT_ENABLED_IN_MANIFEST";
            case 9:
                return "CLIENT_FLAG_OFF";
            case 10:
                return "SERVICE_FLAG_OFF";
            case 11:
                return "PINNED_TO_SERVICE_UPLOAD";
            case 12:
                return "MISSING_SGTM_SERVER_URL";
            default:
                throw null;
        }
    }

    public static C0582n B(C0562j jVar, C0597q qVar, w wVar, ArrayList arrayList) {
        String str = qVar.f13609a;
        if (jVar.h(str)) {
            C0582n g5 = jVar.g(str);
            if (g5 instanceof C0552h) {
                return ((C0552h) g5).d(wVar, arrayList);
            }
            throw new IllegalArgumentException(j.f(str, " is not a function"));
        } else if ("hasOwnProperty".equals(str)) {
            a.o("hasOwnProperty", 1, arrayList);
            if (jVar.h(((C0611t) wVar.f2684c).c(wVar, (C0582n) arrayList.get(0)).b())) {
                return C0582n.f13591k0;
            }
            return C0582n.f13592l0;
        } else {
            throw new IllegalArgumentException(c.j("Object has no function ", str));
        }
    }

    public static X a(Z z9, d dVar, w0.c cVar) {
        return z9.c(A1.k(dVar), cVar);
    }

    public static List b(io.sentry.config.c cVar, String str) {
        String a3 = cVar.a(str);
        if (a3 != null) {
            return Arrays.asList(a3.split(","));
        }
        return Collections.emptyList();
    }

    public static boolean c(String str, ILogger iLogger) {
        if (str != null && !str.isEmpty()) {
            return true;
        }
        iLogger.h(S1.INFO, "No cached dir path is defined in options.", new Object[0]);
        return false;
    }

    public static int d(int i6) {
        switch (i6) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
                return 7;
            case 7:
                return 8;
            case 8:
                return 9;
            default:
                switch (i6) {
                    case 20:
                        return 10;
                    case 21:
                        return 11;
                    case 22:
                        return 12;
                    default:
                        return 0;
                }
        }
    }

    public static /* synthetic */ int e(int i6) {
        int i9 = 1;
        if (i6 != 1) {
            i9 = 2;
            if (i6 != 2) {
                i9 = 3;
                if (i6 != 3) {
                    if (i6 == 4) {
                        return 4;
                    }
                    throw null;
                }
            }
        }
        return i9;
    }

    public static /* synthetic */ int f(int i6) {
        switch (i6) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            case 7:
                return 6;
            case 8:
                return 7;
            case 9:
                return 8;
            case 10:
                return 20;
            case 11:
                return 21;
            case 12:
                return 22;
            default:
                throw null;
        }
    }

    public static float g(float f9, float f10, float f11, float f12) {
        return ((f9 - f10) * f11) + f12;
    }

    public static int h() {
        return new Random().nextInt();
    }

    public static int i(int i6) {
        return new Random().nextInt(i6);
    }

    public static int j(int i6, int i9, int i10) {
        return Z1.e0(i6) + i9 + i10;
    }

    public static int k(int i6, int i9, int i10, int i11) {
        return (i6 * i9) + i10 + i11;
    }

    public static Object l(Object obj, String str, String str2) {
        return Class.forName(str).getField(str2).get(obj);
    }

    public static String m(int i6, int i9, String str, String str2) {
        return str + i6 + str2 + i9;
    }

    public static String n(Object obj, String str) {
        return str + obj;
    }

    public static String o(StringBuilder sb, int i6, char c9) {
        sb.append(i6);
        sb.append(c9);
        return sb.toString();
    }

    public static String p(StringBuilder sb, long j, String str) {
        sb.append(j);
        sb.append(str);
        return sb.toString();
    }

    public static String q(StringBuilder sb, String str) {
        return str + sb;
    }

    public static StringBuilder r(int i6, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i6);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder s(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    public static void t(int i6, HashMap hashMap, String str, int i9, String str2) {
        hashMap.put(str, Integer.valueOf(i6));
        hashMap.put(str2, Integer.valueOf(i9));
    }

    public static /* synthetic */ void u(C0585n2 n2Var) {
        if (n2Var != null) {
            throw new ClassCastException();
        }
    }

    public static /* synthetic */ void v(H2 h22) {
        if (h22 != null) {
            throw new ClassCastException();
        }
    }

    public static /* synthetic */ void w(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    public static void x(HashMap hashMap, String str, n nVar, String str2, ILogger iLogger) {
        Object obj = hashMap.get(str);
        nVar.p(str2);
        nVar.E(iLogger, obj);
    }

    public static void y(ConcurrentHashMap concurrentHashMap, String str, n nVar, String str2, ILogger iLogger) {
        Object obj = concurrentHashMap.get(str);
        nVar.p(str2);
        nVar.E(iLogger, obj);
    }

    public static int z(int i6, int i9, int i10, int i11) {
        return ((i6 * i9) + i10) - i11;
    }
}
