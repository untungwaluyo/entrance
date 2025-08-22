package b3;

import A1.c;
import I2.D;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import z.e;

public final class T {

    /* renamed from: b  reason: collision with root package name */
    public static final AtomicReference f8387b = new AtomicReference();

    /* renamed from: c  reason: collision with root package name */
    public static final AtomicReference f8388c = new AtomicReference();

    /* renamed from: d  reason: collision with root package name */
    public static final AtomicReference f8389d = new AtomicReference();

    /* renamed from: a  reason: collision with root package name */
    public final C0360i0 f8390a;

    public T(C0360i0 i0Var) {
        this.f8390a = i0Var;
    }

    public static final String g(String str, String[] strArr, String[] strArr2, AtomicReference atomicReference) {
        boolean z9;
        String str2;
        D.g(atomicReference);
        if (strArr.length == strArr2.length) {
            z9 = true;
        } else {
            z9 = false;
        }
        D.b(z9);
        for (int i6 = 0; i6 < strArr.length; i6++) {
            if (Objects.equals(str, strArr[i6])) {
                synchronized (atomicReference) {
                    try {
                        String[] strArr3 = (String[]) atomicReference.get();
                        if (strArr3 == null) {
                            strArr3 = new String[strArr2.length];
                            atomicReference.set(strArr3);
                        }
                        str2 = strArr3[i6];
                        if (str2 == null) {
                            str2 = strArr2[i6] + "(" + strArr[i6] + ")";
                            strArr3[i6] = str2;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str2;
            }
        }
        return str;
    }

    public final String a(String str) {
        if (str == null) {
            return null;
        }
        if (!this.f8390a.a()) {
            return str;
        }
        return g(str, F0.f8079c, F0.f8077a, f8387b);
    }

    public final String b(String str) {
        if (str == null) {
            return null;
        }
        if (!this.f8390a.a()) {
            return str;
        }
        return g(str, F0.f8082f, F0.f8081e, f8388c);
    }

    public final String c(String str) {
        if (str == null) {
            return null;
        }
        if (!this.f8390a.a()) {
            return str;
        }
        if (str.startsWith("_exp_")) {
            return c.k("experiment_id(", str, ")");
        }
        return g(str, F0.j, F0.f8085i, f8389d);
    }

    public final String d(C0397w wVar) {
        String str;
        C0360i0 i0Var = this.f8390a;
        if (!i0Var.a()) {
            return wVar.toString();
        }
        StringBuilder sb = new StringBuilder("origin=");
        sb.append(wVar.f8796c);
        sb.append(",name=");
        sb.append(a(wVar.f8794a));
        sb.append(",params=");
        C0395v vVar = wVar.f8795b;
        if (vVar == null) {
            str = null;
        } else if (!i0Var.a()) {
            str = vVar.f8782a.toString();
        } else {
            str = e(vVar.f());
        }
        sb.append(str);
        return sb.toString();
    }

    public final String e(Bundle bundle) {
        String str;
        if (bundle == null) {
            return null;
        }
        if (!this.f8390a.a()) {
            return bundle.toString();
        }
        StringBuilder b9 = e.b("Bundle[{");
        for (String next : bundle.keySet()) {
            if (b9.length() != 8) {
                b9.append(", ");
            }
            b9.append(b(next));
            b9.append("=");
            Object obj = bundle.get(next);
            if (obj instanceof Bundle) {
                str = f(new Object[]{obj});
            } else if (obj instanceof Object[]) {
                str = f((Object[]) obj);
            } else if (obj instanceof ArrayList) {
                str = f(((ArrayList) obj).toArray());
            } else {
                str = String.valueOf(obj);
            }
            b9.append(str);
        }
        b9.append("}]");
        return b9.toString();
    }

    public final String f(Object[] objArr) {
        String str;
        if (objArr == null) {
            return "[]";
        }
        StringBuilder b9 = e.b("[");
        for (Bundle bundle : objArr) {
            if (bundle instanceof Bundle) {
                str = e(bundle);
            } else {
                str = String.valueOf(bundle);
            }
            if (str != null) {
                if (b9.length() != 1) {
                    b9.append(", ");
                }
                b9.append(str);
            }
        }
        b9.append("]");
        return b9.toString();
    }
}
