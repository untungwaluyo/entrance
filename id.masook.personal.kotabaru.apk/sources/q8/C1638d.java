package q8;

import A6.f;
import A8.h;
import E1.c;
import E4.b;
import I7.s;
import I8.A;
import I8.B;
import I8.C0107g;
import I8.G;
import I8.l;
import Y1.e;
import androidx.datastore.preferences.protobuf.i0;
import com.bumptech.glide.d;
import io.sentry.hints.i;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.k;
import r8.C1683e;
import w.C1807a;

/* renamed from: q8.d  reason: case insensitive filesystem */
public final class C1638d {

    /* renamed from: k  reason: collision with root package name */
    public static final String f22525k = "OkHttp-Sent-Millis";

    /* renamed from: l  reason: collision with root package name */
    public static final String f22526l = "OkHttp-Received-Millis";

    /* renamed from: a  reason: collision with root package name */
    public final C1656v f22527a;

    /* renamed from: b  reason: collision with root package name */
    public final C1654t f22528b;

    /* renamed from: c  reason: collision with root package name */
    public final String f22529c;

    /* renamed from: d  reason: collision with root package name */
    public final C1620D f22530d;

    /* renamed from: e  reason: collision with root package name */
    public final int f22531e;

    /* renamed from: f  reason: collision with root package name */
    public final String f22532f;

    /* renamed from: g  reason: collision with root package name */
    public final C1654t f22533g;

    /* renamed from: h  reason: collision with root package name */
    public final C1653s f22534h;

    /* renamed from: i  reason: collision with root package name */
    public final long f22535i;
    public final long j;

    static {
        h hVar = h.f160a;
        h.f160a.getClass();
        h.f160a.getClass();
    }

    public C1638d(G g5) {
        C1656v vVar;
        C1634S s3;
        k.f(g5, "rawSource");
        try {
            B b9 = d.b(g5);
            String y8 = b9.y(Long.MAX_VALUE);
            try {
                C1655u uVar = new C1655u();
                uVar.d((C1656v) null, y8);
                vVar = uVar.a();
            } catch (IllegalArgumentException unused) {
                vVar = null;
            }
            if (vVar != null) {
                this.f22527a = vVar;
                this.f22529c = b9.y(Long.MAX_VALUE);
                e eVar = new e(2);
                int r7 = i0.r(b9);
                for (int i6 = 0; i6 < r7; i6++) {
                    eVar.b(b9.y(Long.MAX_VALUE));
                }
                this.f22528b = eVar.e();
                b u9 = Q2.e.u(b9.y(Long.MAX_VALUE));
                this.f22530d = (C1620D) u9.f1011d;
                this.f22531e = u9.f1009b;
                this.f22532f = (String) u9.f1010c;
                e eVar2 = new e(2);
                int r9 = i0.r(b9);
                for (int i9 = 0; i9 < r9; i9++) {
                    eVar2.b(b9.y(Long.MAX_VALUE));
                }
                String str = f22525k;
                String g9 = eVar2.g(str);
                String str2 = f22526l;
                String g10 = eVar2.g(str2);
                eVar2.m(str);
                eVar2.m(str2);
                long j5 = 0;
                this.f22535i = g9 != null ? Long.parseLong(g9) : 0;
                this.j = g10 != null ? Long.parseLong(g10) : j5;
                this.f22533g = eVar2.e();
                if (this.f22527a.f()) {
                    String y9 = b9.y(Long.MAX_VALUE);
                    if (y9.length() <= 0) {
                        C1646l c9 = C1646l.f22555b.c(b9.y(Long.MAX_VALUE));
                        List a3 = a(b9);
                        List a7 = a(b9);
                        if (!b9.b()) {
                            C1651q qVar = C1634S.f22503b;
                            String y10 = b9.y(Long.MAX_VALUE);
                            qVar.getClass();
                            s3 = C1651q.d(y10);
                        } else {
                            s3 = C1634S.SSL_3_0;
                        }
                        this.f22534h = new C1653s(s3, c9, C1683e.k(a7), new f(C1683e.k(a3), 23));
                    } else {
                        throw new IOException("expected \"\" but was \"" + y9 + '\"');
                    }
                } else {
                    this.f22534h = null;
                }
                C1807a.d(g5, (Throwable) null);
                return;
            }
            IOException iOException = new IOException("Cache corruption for ".concat(y8));
            h hVar = h.f160a;
            h.f160a.j(5, "cache corruption", iOException);
            throw iOException;
        } catch (Throwable th) {
            C1807a.d(g5, th);
            throw th;
        }
    }

    /* JADX WARNING: type inference failed for: r6v0, types: [I8.i, java.lang.Object, I8.k] */
    public static List a(B b9) {
        int r7 = i0.r(b9);
        if (r7 == -1) {
            return s.f2836a;
        }
        try {
            CertificateFactory instance = CertificateFactory.getInstance("X.509");
            ArrayList arrayList = new ArrayList(r7);
            int i6 = 0;
            while (i6 < r7) {
                String y8 = b9.y(Long.MAX_VALUE);
                ? obj = new Object();
                l lVar = l.f2894d;
                l s3 = i.s(y8);
                if (s3 != null) {
                    obj.F0(s3);
                    arrayList.add(instance.generateCertificate(new C0107g(obj, 0)));
                    i6++;
                } else {
                    throw new IOException("Corrupt certificate in cache entry");
                }
            }
            return arrayList;
        } catch (CertificateException e9) {
            throw new IOException(e9.getMessage());
        }
    }

    public static void b(A a3, List list) {
        try {
            a3.h0((long) list.size());
            a3.S(10);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                byte[] encoded = ((Certificate) it.next()).getEncoded();
                l lVar = l.f2894d;
                k.c(encoded);
                a3.f0(i.x(encoded).a());
                a3.S(10);
            }
        } catch (CertificateEncodingException e9) {
            throw new IOException(e9.getMessage());
        }
    }

    public final void c(c cVar) {
        C1656v vVar = this.f22527a;
        C1653s sVar = this.f22534h;
        C1654t tVar = this.f22533g;
        C1654t tVar2 = this.f22528b;
        A a3 = d.a(cVar.k(0));
        try {
            a3.f0(vVar.f22631i);
            a3.S(10);
            a3.f0(this.f22529c);
            a3.S(10);
            a3.h0((long) tVar2.size());
            a3.S(10);
            int size = tVar2.size();
            for (int i6 = 0; i6 < size; i6++) {
                a3.f0(tVar2.b(i6));
                a3.f0(": ");
                a3.f0(tVar2.f(i6));
                a3.S(10);
            }
            C1620D d9 = this.f22530d;
            int i9 = this.f22531e;
            String str = this.f22532f;
            k.f(d9, "protocol");
            k.f(str, "message");
            StringBuilder sb = new StringBuilder();
            if (d9 == C1620D.HTTP_1_0) {
                sb.append("HTTP/1.0");
            } else {
                sb.append("HTTP/1.1");
            }
            sb.append(' ');
            sb.append(i9);
            sb.append(' ');
            sb.append(str);
            a3.f0(sb.toString());
            a3.S(10);
            a3.h0((long) (tVar.size() + 2));
            a3.S(10);
            int size2 = tVar.size();
            for (int i10 = 0; i10 < size2; i10++) {
                a3.f0(tVar.b(i10));
                a3.f0(": ");
                a3.f0(tVar.f(i10));
                a3.S(10);
            }
            a3.f0(f22525k);
            a3.f0(": ");
            a3.h0(this.f22535i);
            a3.S(10);
            a3.f0(f22526l);
            a3.f0(": ");
            a3.h0(this.j);
            a3.S(10);
            if (vVar.f()) {
                a3.S(10);
                k.c(sVar);
                a3.f0(sVar.f22610b.f22573a);
                a3.S(10);
                b(a3, sVar.a());
                b(a3, sVar.f22611c);
                a3.f0(sVar.f22609a.f22510a);
                a3.S(10);
            }
            C1807a.d(a3, (Throwable) null);
        } catch (Throwable th) {
            C1807a.d(a3, th);
            throw th;
        }
    }

    public C1638d(C1628L l5) {
        C1654t tVar;
        C1621E e9 = l5.f22478a;
        this.f22527a = e9.f22450a;
        C1628L l7 = l5.f22485h;
        k.c(l7);
        C1654t tVar2 = l7.f22478a.f22452c;
        C1654t tVar3 = l5.f22483f;
        Set z9 = i0.z(tVar3);
        if (z9.isEmpty()) {
            tVar = C1654t.f22613b;
        } else {
            e eVar = new e(2);
            int size = tVar2.size();
            for (int i6 = 0; i6 < size; i6++) {
                String b9 = tVar2.b(i6);
                if (z9.contains(b9)) {
                    eVar.a(b9, tVar2.f(i6));
                }
            }
            tVar = eVar.e();
        }
        this.f22528b = tVar;
        this.f22529c = e9.f22451b;
        this.f22530d = l5.f22479b;
        this.f22531e = l5.f22481d;
        this.f22532f = l5.f22480c;
        this.f22533g = tVar3;
        this.f22534h = l5.f22482e;
        this.f22535i = l5.f22487k;
        this.j = l5.f22488l;
    }
}
