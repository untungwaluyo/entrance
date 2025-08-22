package q8;

import I8.o;
import I8.v;
import I8.y;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import kotlin.jvm.internal.k;
import s8.g;
import t8.C1745c;
import z4.d;

/* renamed from: q8.f  reason: case insensitive filesystem */
public final class C1640f implements Closeable, Flushable {

    /* renamed from: a  reason: collision with root package name */
    public final g f22538a;

    public C1640f(File file) {
        v vVar = o.f2904a;
        String str = y.f2924b;
        y h5 = d.h(file);
        k.f(vVar, "fileSystem");
        C1745c cVar = C1745c.f23373l;
        k.f(cVar, "taskRunner");
        this.f22538a = new g(vVar, h5, cVar);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(q8.C1621E r6) {
        /*
            r5 = this;
            java.lang.String r0 = "request"
            kotlin.jvm.internal.k.f(r6, r0)
            s8.g r0 = r5.f22538a
            q8.v r6 = r6.f22450a
            java.lang.String r6 = androidx.datastore.preferences.protobuf.i0.p(r6)
            monitor-enter(r0)
            java.lang.String r1 = "key"
            kotlin.jvm.internal.k.f(r6, r1)     // Catch:{ all -> 0x0037 }
            r0.n()     // Catch:{ all -> 0x0037 }
            r0.b()     // Catch:{ all -> 0x0037 }
            s8.g.p0(r6)     // Catch:{ all -> 0x0037 }
            java.util.LinkedHashMap r1 = r0.f23310i     // Catch:{ all -> 0x0037 }
            java.lang.Object r6 = r1.get(r6)     // Catch:{ all -> 0x0037 }
            s8.c r6 = (s8.c) r6     // Catch:{ all -> 0x0037 }
            if (r6 != 0) goto L_0x0028
            monitor-exit(r0)
            goto L_0x003a
        L_0x0028:
            r0.y(r6)     // Catch:{ all -> 0x0037 }
            long r1 = r0.f23308g     // Catch:{ all -> 0x0037 }
            long r3 = r0.f23304c     // Catch:{ all -> 0x0037 }
            int r6 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r6 > 0) goto L_0x0039
            r6 = 0
            r0.f23315o = r6     // Catch:{ all -> 0x0037 }
            goto L_0x0039
        L_0x0037:
            r6 = move-exception
            goto L_0x003b
        L_0x0039:
            monitor-exit(r0)
        L_0x003a:
            return
        L_0x003b:
            monitor-exit(r0)     // Catch:{ all -> 0x0037 }
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: q8.C1640f.a(q8.E):void");
    }

    public final synchronized void b() {
    }

    public final void close() {
        this.f22538a.close();
    }

    public final void flush() {
        this.f22538a.flush();
    }
}
