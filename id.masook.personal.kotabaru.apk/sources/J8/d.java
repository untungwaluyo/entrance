package J8;

import A6.f;
import H7.g;
import H7.j;
import I8.o;
import I8.u;
import I8.v;
import I8.y;
import io.sentry.hints.i;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import kotlin.jvm.internal.k;

public final class d extends o {

    /* renamed from: e  reason: collision with root package name */
    public static final y f3230e = z4.d.g("/", false);

    /* renamed from: b  reason: collision with root package name */
    public final ClassLoader f3231b;

    /* renamed from: c  reason: collision with root package name */
    public final o f3232c;

    /* renamed from: d  reason: collision with root package name */
    public final j f3233d = new j(new f(this, 9));

    static {
        String str = y.f2924b;
    }

    public d(ClassLoader classLoader) {
        v vVar = o.f2904a;
        k.f(vVar, "systemFileSystem");
        this.f3231b = classLoader;
        this.f3232c = vVar;
    }

    public final void b(y yVar) {
        k.f(yVar, "dir");
        throw new IOException(this + " is read-only");
    }

    public final void c(y yVar) {
        k.f(yVar, "path");
        throw new IOException(this + " is read-only");
    }

    public final C.f n(y yVar) {
        k.f(yVar, "path");
        if (!i.r(yVar)) {
            return null;
        }
        y yVar2 = f3230e;
        yVar2.getClass();
        String r7 = c.b(yVar2, yVar, true).d(yVar2).f2925a.r();
        for (g gVar : (List) this.f3233d.getValue()) {
            C.f n5 = ((o) gVar.f2047a).n(((y) gVar.f2048b).e(r7));
            if (n5 != null) {
                return n5;
            }
        }
        return null;
    }

    public final u o(y yVar) {
        if (i.r(yVar)) {
            y yVar2 = f3230e;
            yVar2.getClass();
            String r7 = c.b(yVar2, yVar, true).d(yVar2).f2925a.r();
            for (g gVar : (List) this.f3233d.getValue()) {
                try {
                    return ((o) gVar.f2047a).o(((y) gVar.f2048b).e(r7));
                } catch (FileNotFoundException unused) {
                }
            }
            throw new FileNotFoundException("file not found: " + yVar);
        }
        throw new FileNotFoundException("file not found: " + yVar);
    }
}
