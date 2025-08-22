package q8;

import I8.k;
import I8.l;
import d8.C0857a;
import java.io.Closeable;
import java.io.InputStream;
import java.io.Reader;
import java.nio.charset.Charset;
import r8.C1681c;

/* renamed from: q8.P  reason: case insensitive filesystem */
public abstract class C1632P implements Closeable {
    public static final C1631O Companion = new Object();
    public static final C1632P EMPTY = C1631O.b(l.f2894d, (C1659y) null);
    private Reader reader;

    public static final C1632P create(k kVar, C1659y yVar, long j) {
        Companion.getClass();
        return C1631O.a(kVar, yVar, j);
    }

    public final InputStream byteStream() {
        return source().m0();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v8, resolved type: java.lang.Throwable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v9, resolved type: java.lang.Throwable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v10, resolved type: java.lang.Throwable} */
    /* JADX WARNING: type inference failed for: r4v1, types: [java.lang.Throwable] */
    /* JADX WARNING: type inference failed for: r4v7 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final I8.l byteString() {
        /*
            r8 = this;
            long r0 = r8.contentLength()
            r2 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 > 0) goto L_0x005d
            I8.k r2 = r8.source()
            r3 = 0
            I8.l r4 = r2.J()     // Catch:{ all -> 0x001d }
            r2.close()     // Catch:{ all -> 0x0018 }
            goto L_0x0019
        L_0x0018:
            r3 = move-exception
        L_0x0019:
            r7 = r4
            r4 = r3
            r3 = r7
            goto L_0x0028
        L_0x001d:
            r4 = move-exception
            if (r2 == 0) goto L_0x0028
            r2.close()     // Catch:{ all -> 0x0024 }
            goto L_0x0028
        L_0x0024:
            r2 = move-exception
            android.support.v4.media.session.i.a(r4, r2)
        L_0x0028:
            if (r4 != 0) goto L_0x005c
            int r2 = r3.d()
            r4 = -1
            int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r6 == 0) goto L_0x005b
            long r4 = (long) r2
            int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r6 != 0) goto L_0x003a
            goto L_0x005b
        L_0x003a:
            java.io.IOException r3 = new java.io.IOException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Content-Length ("
            r4.<init>(r5)
            r4.append(r0)
            java.lang.String r0 = ") and stream length ("
            r4.append(r0)
            r4.append(r2)
            java.lang.String r0 = ") disagree"
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            r3.<init>(r0)
            throw r3
        L_0x005b:
            return r3
        L_0x005c:
            throw r4
        L_0x005d:
            java.io.IOException r2 = new java.io.IOException
            java.lang.String r3 = "Cannot buffer entire body for content length: "
            java.lang.String r0 = A1.c.h(r0, r3)
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: q8.C1632P.byteString():I8.l");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v8, resolved type: java.lang.Throwable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v9, resolved type: java.lang.Throwable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v10, resolved type: java.lang.Throwable} */
    /* JADX WARNING: type inference failed for: r4v1, types: [java.lang.Throwable] */
    /* JADX WARNING: type inference failed for: r4v7 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final byte[] bytes() {
        /*
            r8 = this;
            long r0 = r8.contentLength()
            r2 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 > 0) goto L_0x005a
            I8.k r2 = r8.source()
            r3 = 0
            byte[] r4 = r2.P()     // Catch:{ all -> 0x001d }
            r2.close()     // Catch:{ all -> 0x0018 }
            goto L_0x0019
        L_0x0018:
            r3 = move-exception
        L_0x0019:
            r7 = r4
            r4 = r3
            r3 = r7
            goto L_0x0028
        L_0x001d:
            r4 = move-exception
            if (r2 == 0) goto L_0x0028
            r2.close()     // Catch:{ all -> 0x0024 }
            goto L_0x0028
        L_0x0024:
            r2 = move-exception
            android.support.v4.media.session.i.a(r4, r2)
        L_0x0028:
            if (r4 != 0) goto L_0x0059
            int r2 = r3.length
            r4 = -1
            int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r6 == 0) goto L_0x0058
            long r4 = (long) r2
            int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r6 != 0) goto L_0x0037
            goto L_0x0058
        L_0x0037:
            java.io.IOException r3 = new java.io.IOException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Content-Length ("
            r4.<init>(r5)
            r4.append(r0)
            java.lang.String r0 = ") and stream length ("
            r4.append(r0)
            r4.append(r2)
            java.lang.String r0 = ") disagree"
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            r3.<init>(r0)
            throw r3
        L_0x0058:
            return r3
        L_0x0059:
            throw r4
        L_0x005a:
            java.io.IOException r2 = new java.io.IOException
            java.lang.String r3 = "Cannot buffer entire body for content length: "
            java.lang.String r0 = A1.c.h(r0, r3)
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: q8.C1632P.bytes():byte[]");
    }

    public final Reader charStream() {
        Charset charset;
        Reader reader2 = this.reader;
        if (reader2 == null) {
            k source = source();
            C1659y contentType = contentType();
            if (contentType == null || (charset = C1659y.a(contentType)) == null) {
                charset = C0857a.f15772a;
            }
            reader2 = new C1629M(source, charset);
            this.reader = reader2;
        }
        return reader2;
    }

    public void close() {
        C1681c.b(source());
    }

    public abstract long contentLength();

    public abstract C1659y contentType();

    public abstract k source();

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v9, resolved type: java.lang.Throwable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v10, resolved type: java.lang.Throwable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v11, resolved type: java.lang.Throwable} */
    /* JADX WARNING: type inference failed for: r2v0, types: [java.lang.Throwable] */
    /* JADX WARNING: type inference failed for: r2v6 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String string() {
        /*
            r4 = this;
            I8.k r0 = r4.source()
            r1 = 0
            q8.y r2 = r4.contentType()     // Catch:{ all -> 0x0024 }
            if (r2 == 0) goto L_0x0011
            java.nio.charset.Charset r2 = q8.C1659y.a(r2)     // Catch:{ all -> 0x0024 }
            if (r2 != 0) goto L_0x0013
        L_0x0011:
            java.nio.charset.Charset r2 = d8.C0857a.f15772a     // Catch:{ all -> 0x0024 }
        L_0x0013:
            java.nio.charset.Charset r2 = r8.C1683e.g(r0, r2)     // Catch:{ all -> 0x0024 }
            java.lang.String r2 = r0.l0(r2)     // Catch:{ all -> 0x0024 }
            r0.close()     // Catch:{ all -> 0x001f }
            goto L_0x0020
        L_0x001f:
            r1 = move-exception
        L_0x0020:
            r3 = r2
            r2 = r1
            r1 = r3
            goto L_0x002f
        L_0x0024:
            r2 = move-exception
            if (r0 == 0) goto L_0x002f
            r0.close()     // Catch:{ all -> 0x002b }
            goto L_0x002f
        L_0x002b:
            r0 = move-exception
            android.support.v4.media.session.i.a(r2, r0)
        L_0x002f:
            if (r2 != 0) goto L_0x0032
            return r1
        L_0x0032:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: q8.C1632P.string():java.lang.String");
    }

    public static final C1632P create(l lVar, C1659y yVar) {
        Companion.getClass();
        return C1631O.b(lVar, yVar);
    }

    public static final C1632P create(String str, C1659y yVar) {
        Companion.getClass();
        return C1631O.c(str, yVar);
    }

    public static final C1632P create(C1659y yVar, long j, k kVar) {
        Companion.getClass();
        kotlin.jvm.internal.k.f(kVar, "content");
        return C1631O.a(kVar, yVar, j);
    }

    public static final C1632P create(C1659y yVar, l lVar) {
        Companion.getClass();
        kotlin.jvm.internal.k.f(lVar, "content");
        return C1631O.b(lVar, yVar);
    }

    public static final C1632P create(C1659y yVar, String str) {
        Companion.getClass();
        kotlin.jvm.internal.k.f(str, "content");
        return C1631O.c(str, yVar);
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [I8.i, java.lang.Object, I8.k] */
    public static final C1632P create(C1659y yVar, byte[] bArr) {
        Companion.getClass();
        kotlin.jvm.internal.k.f(bArr, "content");
        ? obj = new Object();
        obj.G0(bArr, 0, bArr.length);
        return C1631O.a(obj, yVar, (long) bArr.length);
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [I8.i, java.lang.Object, I8.k] */
    public static final C1632P create(byte[] bArr, C1659y yVar) {
        Companion.getClass();
        kotlin.jvm.internal.k.f(bArr, "<this>");
        ? obj = new Object();
        obj.G0(bArr, 0, bArr.length);
        return C1631O.a(obj, yVar, (long) bArr.length);
    }
}
