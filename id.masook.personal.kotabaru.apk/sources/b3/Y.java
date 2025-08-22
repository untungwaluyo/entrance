package b3;

import I2.D;
import android.text.TextUtils;
import android.util.Log;

public final class Y extends C0404z0 {

    /* renamed from: d  reason: collision with root package name */
    public char f8418d = 0;

    /* renamed from: e  reason: collision with root package name */
    public long f8419e = -1;

    /* renamed from: f  reason: collision with root package name */
    public String f8420f;

    /* renamed from: g  reason: collision with root package name */
    public final W f8421g = new W(this, 6, false, false);

    /* renamed from: h  reason: collision with root package name */
    public final W f8422h = new W(this, 6, true, false);

    /* renamed from: i  reason: collision with root package name */
    public final W f8423i = new W(this, 6, false, true);
    public final W j = new W(this, 5, false, false);

    /* renamed from: k  reason: collision with root package name */
    public final W f8424k = new W(this, 5, true, false);

    /* renamed from: l  reason: collision with root package name */
    public final W f8425l = new W(this, 5, false, true);

    /* renamed from: m  reason: collision with root package name */
    public final W f8426m = new W(this, 4, false, false);

    /* renamed from: n  reason: collision with root package name */
    public final W f8427n = new W(this, 3, false, false);

    /* renamed from: o  reason: collision with root package name */
    public final W f8428o = new W(this, 2, false, false);

    public Y(C0389s0 s0Var) {
        super(s0Var);
    }

    public static X u(String str) {
        if (str == null) {
            return null;
        }
        return new X(str);
    }

    public static String x(boolean z9, String str, Object obj, Object obj2, Object obj3) {
        String y8 = y(obj, z9);
        String y9 = y(obj2, z9);
        String y10 = y(obj3, z9);
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        if (str == null) {
            str = str2;
        }
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(y8)) {
            sb.append(str2);
            sb.append(y8);
            str2 = str3;
        }
        if (!TextUtils.isEmpty(y9)) {
            sb.append(str2);
            sb.append(y9);
        } else {
            str3 = str2;
        }
        if (!TextUtils.isEmpty(y10)) {
            sb.append(str3);
            sb.append(y10);
        }
        return sb.toString();
    }

    public static String y(Object obj, boolean z9) {
        String str;
        String str2;
        String className;
        String str3;
        int lastIndexOf;
        int lastIndexOf2;
        String str4 = "";
        if (obj == null) {
            return str4;
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf((long) ((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            if (!z9) {
                return obj.toString();
            }
            Long l5 = (Long) obj;
            if (Math.abs(l5.longValue()) < 100) {
                return obj.toString();
            }
            char charAt = obj.toString().charAt(0);
            String valueOf = String.valueOf(Math.abs(l5.longValue()));
            long round = Math.round(Math.pow(10.0d, (double) (valueOf.length() - 1)));
            long round2 = Math.round(Math.pow(10.0d, (double) valueOf.length()) - 4.0d);
            int length = String.valueOf(round).length();
            if (charAt == '-') {
                str4 = "-";
            }
            int length2 = str4.length() + length;
            StringBuilder sb = new StringBuilder(str4.length() + length2 + 3 + String.valueOf(round2).length());
            sb.append(str4);
            sb.append(round);
            sb.append("...");
            sb.append(str4);
            sb.append(round2);
            return sb.toString();
        } else if (obj instanceof Boolean) {
            return obj.toString();
        } else {
            if (obj instanceof Throwable) {
                Throwable th = (Throwable) obj;
                if (z9) {
                    str = th.getClass().getName();
                } else {
                    str = th.toString();
                }
                StringBuilder sb2 = new StringBuilder(str);
                String canonicalName = C0389s0.class.getCanonicalName();
                if (!TextUtils.isEmpty(canonicalName) && (lastIndexOf2 = canonicalName.lastIndexOf(46)) != -1) {
                    str2 = canonicalName.substring(0, lastIndexOf2);
                } else {
                    str2 = str4;
                }
                StackTraceElement[] stackTrace = th.getStackTrace();
                int length3 = stackTrace.length;
                int i6 = 0;
                while (true) {
                    if (i6 >= length3) {
                        break;
                    }
                    StackTraceElement stackTraceElement = stackTrace[i6];
                    if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null) {
                        if (!TextUtils.isEmpty(className) && (lastIndexOf = className.lastIndexOf(46)) != -1) {
                            str3 = className.substring(0, lastIndexOf);
                        } else {
                            str3 = str4;
                        }
                        if (str3.equals(str2)) {
                            sb2.append(": ");
                            sb2.append(stackTraceElement);
                            break;
                        }
                    }
                    i6++;
                }
                return sb2.toString();
            } else if (obj instanceof X) {
                return ((X) obj).f8409a;
            } else {
                if (z9) {
                    return "-";
                }
                return obj.toString();
            }
        }
    }

    public final boolean n() {
        return false;
    }

    public final W q() {
        return this.f8421g;
    }

    public final W r() {
        return this.j;
    }

    public final W s() {
        return this.f8427n;
    }

    public final W t() {
        return this.f8428o;
    }

    public final void v(int i6, boolean z9, boolean z10, String str, Object obj, Object obj2, Object obj3) {
        int i9;
        if (!z9 && Log.isLoggable(w(), i6)) {
            Log.println(i6, w(), x(false, str, obj, obj2, obj3));
        }
        if (!z10 && i6 >= 5) {
            D.g(str);
            C0381p0 p0Var = ((C0389s0) this.f2148b).f8738g;
            if (p0Var == null) {
                Log.println(6, w(), "Scheduler not set. Not logging error/warn");
            } else if (!p0Var.f8838c) {
                Log.println(6, w(), "Scheduler not initialized. Not logging error/warn");
            } else {
                if (i6 >= 9) {
                    i9 = 8;
                } else {
                    i9 = i6;
                }
                p0Var.v(new V(this, i9, str, obj, obj2, obj3));
            }
        }
    }

    public final String w() {
        String str;
        synchronized (this) {
            try {
                if (this.f8420f == null) {
                    ((C0389s0) ((C0389s0) this.f2148b).f8735d.f2148b).getClass();
                    this.f8420f = "FA";
                }
                D.g(this.f8420f);
                str = this.f8420f;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
