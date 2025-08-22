package s8;

import I7.q;
import I8.C0103c;
import I8.F;
import I8.G;
import I8.I;
import I8.o;
import I8.u;
import I8.v;
import I8.y;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.k;

public final class f extends o {

    /* renamed from: b  reason: collision with root package name */
    public final v f23297b;

    public f(v vVar) {
        k.f(vVar, "delegate");
        this.f23297b = vVar;
    }

    public final void b(y yVar) {
        k.f(yVar, "dir");
        this.f23297b.b(yVar);
    }

    public final void c(y yVar) {
        k.f(yVar, "path");
        this.f23297b.c(yVar);
    }

    public final void close() {
        this.f23297b.getClass();
    }

    public final C.f n(y yVar) {
        k.f(yVar, "path");
        C.f n5 = this.f23297b.n(yVar);
        if (n5 == null) {
            return null;
        }
        y yVar2 = (y) n5.f471d;
        if (yVar2 == null) {
            return n5;
        }
        Map map = (Map) n5.f476i;
        k.f(map, "extras");
        return new C.f(n5.f469b, n5.f470c, yVar2, (Long) n5.f472e, (Long) n5.f473f, (Long) n5.f474g, (Long) n5.f475h, map);
    }

    public final u o(y yVar) {
        return this.f23297b.o(yVar);
    }

    public final void p(y yVar, y yVar2) {
        k.f(yVar, "source");
        k.f(yVar2, "target");
        this.f23297b.p(yVar, yVar2);
    }

    public final List r(y yVar) {
        this.f23297b.getClass();
        File f9 = yVar.f();
        String[] list = f9.list();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                k.c(str);
                arrayList.add(yVar.e(str));
            }
            q.N(arrayList);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                y yVar2 = (y) it.next();
                k.f(yVar2, "path");
                arrayList2.add(yVar2);
            }
            q.N(arrayList2);
            return arrayList2;
        } else if (!f9.exists()) {
            throw new FileNotFoundException("no such file: " + yVar);
        } else {
            throw new IOException("failed to list " + yVar);
        }
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [I8.I, java.lang.Object] */
    public final F t(y yVar) {
        k.f(yVar, "file");
        y c9 = yVar.c();
        if (c9 != null) {
            a(c9);
        }
        this.f23297b.getClass();
        k.f(yVar, "file");
        return new C0103c((OutputStream) new FileOutputStream(yVar.f(), false), (I) new Object());
    }

    public final String toString() {
        return kotlin.jvm.internal.u.a(f.class).d() + '(' + this.f23297b + ')';
    }

    public final G u(y yVar) {
        k.f(yVar, "file");
        return this.f23297b.r(yVar);
    }
}
