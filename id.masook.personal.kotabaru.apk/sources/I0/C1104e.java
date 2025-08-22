package i0;

import androidx.datastore.preferences.protobuf.C0278b;
import androidx.datastore.preferences.protobuf.C0294s;
import androidx.datastore.preferences.protobuf.C0296u;
import androidx.datastore.preferences.protobuf.C0297v;
import androidx.datastore.preferences.protobuf.C0298w;
import androidx.datastore.preferences.protobuf.P;
import androidx.datastore.preferences.protobuf.S;
import androidx.datastore.preferences.protobuf.T;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;
import z.e;

/* renamed from: i0.e  reason: case insensitive filesystem */
public final class C1104e extends C0296u {
    private static final C1104e DEFAULT_INSTANCE;
    private static volatile P PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private C0297v strings_ = S.f7383d;

    static {
        C1104e eVar = new C1104e();
        DEFAULT_INSTANCE = eVar;
        C0296u.l(C1104e.class, eVar);
    }

    public static void n(C1104e eVar, Set set) {
        int i6;
        C0297v vVar = eVar.strings_;
        if (!((C0278b) vVar).f7409a) {
            S s3 = (S) vVar;
            int i9 = s3.f7385c;
            if (i9 == 0) {
                i6 = 10;
            } else {
                i6 = i9 * 2;
            }
            eVar.strings_ = s3.c(i6);
        }
        C0297v vVar2 = eVar.strings_;
        Charset charset = C0298w.f7495a;
        set.getClass();
        if (vVar2 instanceof ArrayList) {
            ((ArrayList) vVar2).ensureCapacity(set.size() + ((S) vVar2).f7385c);
        }
        S s9 = (S) vVar2;
        int i10 = s9.f7385c;
        for (Object next : set) {
            if (next == null) {
                String str = "Element at index " + (s9.f7385c - i10) + " is null.";
                for (int i11 = s9.f7385c - 1; i11 >= i10; i11--) {
                    s9.remove(i11);
                }
                throw new NullPointerException(str);
            }
            s9.add(next);
        }
    }

    public static C1104e o() {
        return DEFAULT_INSTANCE;
    }

    public static C1103d q() {
        return (C1103d) ((C0294s) DEFAULT_INSTANCE.e(5));
    }

    /* JADX WARNING: type inference failed for: r4v13, types: [androidx.datastore.preferences.protobuf.P, java.lang.Object] */
    public final Object e(int i6) {
        P p5;
        switch (e.d(i6)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new T(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new C1104e();
            case 4:
                return new C0294s(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                P p7 = PARSER;
                P p9 = p7;
                if (p7 == null) {
                    synchronized (C1104e.class) {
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

    public final C0297v p() {
        return this.strings_;
    }
}
