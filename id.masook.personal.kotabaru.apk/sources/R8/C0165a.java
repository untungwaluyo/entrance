package R8;

import H0.C0007e;
import H7.r;
import I8.k;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;
import q8.C1625I;
import q8.C1632P;

/* renamed from: R8.a  reason: case insensitive filesystem */
public class C0165a implements C0175k {

    /* renamed from: b  reason: collision with root package name */
    public static final C0165a f5179b = new C0165a(0);

    /* renamed from: c  reason: collision with root package name */
    public static final C0165a f5180c = new C0165a(1);

    /* renamed from: d  reason: collision with root package name */
    public static final C0165a f5181d = new C0165a(2);

    /* renamed from: e  reason: collision with root package name */
    public static final C0165a f5182e = new C0165a(3);

    /* renamed from: f  reason: collision with root package name */
    public static final C0165a f5183f = new C0165a(4);

    /* renamed from: g  reason: collision with root package name */
    public static final C0165a f5184g = new C0165a(5);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5185a;

    public /* synthetic */ C0165a(int i6) {
        this.f5185a = i6;
    }

    public List a(C0007e eVar) {
        return Collections.singletonList(new C0177m(eVar));
    }

    public List b() {
        return Collections.emptyList();
    }

    public String c(Method method, int i6) {
        return "parameter #" + (i6 + 1);
    }

    public Object d(Method method, Object obj, Object[] objArr) {
        throw new AssertionError();
    }

    public boolean e(Method method) {
        return false;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [I8.i, java.lang.Object, I8.k] */
    public Object k(Object obj) {
        switch (this.f5185a) {
            case 0:
                return obj.toString();
            case 1:
                C1632P p5 = (C1632P) obj;
                try {
                    ? obj2 = new Object();
                    p5.source().R(obj2);
                    return C1632P.create(p5.contentType(), p5.contentLength(), (k) obj2);
                } finally {
                    p5.close();
                }
            case 2:
                return (C1625I) obj;
            case 3:
                return (C1632P) obj;
            case 4:
                ((C1632P) obj).close();
                return r.f2055a;
            default:
                ((C1632P) obj).close();
                return null;
        }
    }
}
