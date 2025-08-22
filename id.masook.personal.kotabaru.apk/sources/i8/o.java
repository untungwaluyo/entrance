package I8;

import C.f;
import I7.j;
import java.io.Closeable;
import java.io.FileNotFoundException;
import java.util.Iterator;
import kotlin.jvm.internal.k;

public abstract class o implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public static final v f2904a;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: I8.v} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v8, resolved type: I8.v} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v9, resolved type: I8.v} */
    /* JADX WARNING: Multi-variable type inference failed */
    static {
        /*
            java.lang.String r0 = "java.nio.file.Files"
            java.lang.Class.forName(r0)     // Catch:{ ClassNotFoundException -> 0x000b }
            I8.w r0 = new I8.w     // Catch:{ ClassNotFoundException -> 0x000b }
            r0.<init>()     // Catch:{ ClassNotFoundException -> 0x000b }
            goto L_0x0010
        L_0x000b:
            I8.v r0 = new I8.v
            r0.<init>()
        L_0x0010:
            f2904a = r0
            java.lang.String r0 = I8.y.f2924b
            java.lang.String r0 = "java.io.tmpdir"
            java.lang.String r0 = java.lang.System.getProperty(r0)
            java.lang.String r1 = "getProperty(...)"
            kotlin.jvm.internal.k.e(r0, r1)
            r1 = 0
            z4.d.g(r0, r1)
            J8.d r0 = new J8.d
            java.lang.Class<J8.d> r1 = J8.d.class
            java.lang.ClassLoader r1 = r1.getClassLoader()
            java.lang.String r2 = "getClassLoader(...)"
            kotlin.jvm.internal.k.e(r1, r2)
            r0.<init>(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: I8.o.<clinit>():void");
    }

    public final void a(y yVar) {
        j jVar = new j();
        while (yVar != null && !d(yVar)) {
            jVar.addFirst(yVar);
            yVar = yVar.c();
        }
        Iterator it = jVar.iterator();
        while (it.hasNext()) {
            b((y) it.next());
        }
    }

    public abstract void b(y yVar);

    public abstract void c(y yVar);

    public final boolean d(y yVar) {
        k.f(yVar, "path");
        if (n(yVar) != null) {
            return true;
        }
        return false;
    }

    public final f e(y yVar) {
        k.f(yVar, "path");
        f n5 = n(yVar);
        if (n5 != null) {
            return n5;
        }
        throw new FileNotFoundException("no such file: " + yVar);
    }

    public abstract f n(y yVar);

    public abstract u o(y yVar);

    public void close() {
    }
}
