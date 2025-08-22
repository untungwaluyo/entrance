package i0;

import androidx.datastore.preferences.protobuf.C0283g;
import androidx.datastore.preferences.protobuf.C0294s;
import androidx.datastore.preferences.protobuf.C0296u;
import androidx.datastore.preferences.protobuf.P;
import androidx.datastore.preferences.protobuf.T;
import z.e;

/* renamed from: i0.g  reason: case insensitive filesystem */
public final class C1106g extends C0296u {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final C1106g DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile P PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int valueCase_ = 0;
    private Object value_;

    static {
        C1106g gVar = new C1106g();
        DEFAULT_INSTANCE = gVar;
        C0296u.l(C1106g.class, gVar);
    }

    public static C1105f F() {
        return (C1105f) ((C0294s) DEFAULT_INSTANCE.e(5));
    }

    public static void n(C1106g gVar, long j) {
        gVar.valueCase_ = 4;
        gVar.value_ = Long.valueOf(j);
    }

    public static void o(C1106g gVar, String str) {
        gVar.getClass();
        str.getClass();
        gVar.valueCase_ = 5;
        gVar.value_ = str;
    }

    public static void p(C1106g gVar, C1104e eVar) {
        gVar.getClass();
        gVar.value_ = eVar;
        gVar.valueCase_ = 6;
    }

    public static void q(C1106g gVar, double d9) {
        gVar.valueCase_ = 7;
        gVar.value_ = Double.valueOf(d9);
    }

    public static void r(C1106g gVar, C0283g gVar2) {
        gVar.getClass();
        gVar.valueCase_ = 8;
        gVar.value_ = gVar2;
    }

    public static void s(C1106g gVar, boolean z9) {
        gVar.valueCase_ = 1;
        gVar.value_ = Boolean.valueOf(z9);
    }

    public static void t(C1106g gVar, float f9) {
        gVar.valueCase_ = 2;
        gVar.value_ = Float.valueOf(f9);
    }

    public static void u(C1106g gVar, int i6) {
        gVar.valueCase_ = 3;
        gVar.value_ = Integer.valueOf(i6);
    }

    public static C1106g x() {
        return DEFAULT_INSTANCE;
    }

    public final int A() {
        if (this.valueCase_ == 3) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    public final long B() {
        if (this.valueCase_ == 4) {
            return ((Long) this.value_).longValue();
        }
        return 0;
    }

    public final String C() {
        if (this.valueCase_ == 5) {
            return (String) this.value_;
        }
        return "";
    }

    public final C1104e D() {
        if (this.valueCase_ == 6) {
            return (C1104e) this.value_;
        }
        return C1104e.o();
    }

    public final int E() {
        switch (this.valueCase_) {
            case 0:
                return 9;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            case 7:
                return 7;
            case 8:
                return 8;
            default:
                return 0;
        }
    }

    /* JADX WARNING: type inference failed for: r4v14, types: [androidx.datastore.preferences.protobuf.P, java.lang.Object] */
    public final Object e(int i6) {
        P p5;
        switch (e.d(i6)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new T(DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", C1104e.class});
            case 3:
                return new C1106g();
            case 4:
                return new C0294s(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                P p7 = PARSER;
                P p9 = p7;
                if (p7 == null) {
                    synchronized (C1106g.class) {
                        try {
                            P p10 = PARSER;
                            p5 = p10;
                            if (p10 == null) {
                                ? obj = new Object();
                                PARSER = obj;
                                p5 = obj;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    p9 = p5;
                }
                return p9;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final boolean v() {
        if (this.valueCase_ == 1) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    public final C0283g w() {
        if (this.valueCase_ == 8) {
            return (C0283g) this.value_;
        }
        return C0283g.f7426c;
    }

    public final double y() {
        if (this.valueCase_ == 7) {
            return ((Double) this.value_).doubleValue();
        }
        return 0.0d;
    }

    public final float z() {
        if (this.valueCase_ == 2) {
            return ((Float) this.value_).floatValue();
        }
        return 0.0f;
    }
}
