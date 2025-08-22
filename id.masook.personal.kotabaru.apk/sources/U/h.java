package u;

import java.util.ConcurrentModificationException;
import kotlin.jvm.internal.k;
import v.C1781a;

public abstract class h {

    /* renamed from: a  reason: collision with root package name */
    public static final Object f23404a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final Object f23405b = new Object();

    public static final void a(f fVar, int i6) {
        k.f(fVar, "<this>");
        fVar.f23397a = new int[i6];
        fVar.f23398b = new Object[i6];
    }

    public static final int b(f fVar, Object obj, int i6) {
        k.f(fVar, "<this>");
        int i9 = fVar.f23399c;
        if (i9 == 0) {
            return -1;
        }
        try {
            int a3 = C1781a.a(fVar.f23399c, i6, fVar.f23397a);
            if (a3 < 0 || k.a(obj, fVar.f23398b[a3])) {
                return a3;
            }
            int i10 = a3 + 1;
            while (i10 < i9 && fVar.f23397a[i10] == i6) {
                if (k.a(obj, fVar.f23398b[i10])) {
                    return i10;
                }
                i10++;
            }
            int i11 = a3 - 1;
            while (i11 >= 0 && fVar.f23397a[i11] == i6) {
                if (k.a(obj, fVar.f23398b[i11])) {
                    return i11;
                }
                i11--;
            }
            return ~i10;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }
}
