package G8;

import I7.u;
import I8.C0109i;
import I8.s;
import android.support.v4.media.session.h;
import com.facebook.stetho.server.http.HttpHeaders;
import com.google.android.gms.internal.measurement.A1;
import d8.C0857a;
import java.nio.charset.Charset;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.k;
import q8.C1621E;
import q8.C1625I;
import q8.C1628L;
import q8.C1632P;
import q8.C1654t;
import q8.C1656v;
import q8.C1657w;
import q8.C1658x;
import q8.C1659y;
import u8.p;
import v8.f;
import w.C1807a;
import z.e;

public final class c implements C1658x {

    /* renamed from: a  reason: collision with root package name */
    public final b f1514a = b.f1513a;

    /* renamed from: b  reason: collision with root package name */
    public volatile a f1515b = a.f1509a;

    public final void a(C1654t tVar, int i6) {
        u.f2838a.contains(tVar.b(i6));
        String f9 = tVar.f(i6);
        b bVar = this.f1514a;
        bVar.a(tVar.b(i6) + ": " + f9);
    }

    /* JADX WARNING: type inference failed for: r4v17, types: [I8.i, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r5v15, types: [I8.i, I8.j, java.lang.Object, I8.k] */
    /* JADX WARNING: type inference failed for: r5v20, types: [I8.i, java.lang.Object] */
    public final C1628L intercept(C1657w wVar) {
        boolean z9;
        p pVar;
        String str;
        f fVar;
        String str2;
        String str3;
        boolean z10;
        String str4;
        String str5;
        Long l5;
        C0109i iVar;
        Charset charset;
        Throwable th;
        Long l7;
        C0109i iVar2;
        Charset charset2;
        Throwable th2;
        a aVar = this.f1515b;
        f fVar2 = (f) wVar;
        C1621E e9 = fVar2.f23794e;
        if (aVar == a.f1509a) {
            return fVar2.b(e9);
        }
        boolean z11 = true;
        if (aVar == a.f1511c) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (!z9 && aVar != a.f1510b) {
            z11 = false;
        }
        C1625I i6 = e9.f22453d;
        E1.c cVar = fVar2.f23793d;
        if (cVar != null) {
            pVar = cVar.g();
        } else {
            pVar = null;
        }
        StringBuilder sb = new StringBuilder("--> ");
        sb.append(e9.f22451b);
        sb.append(' ');
        C1656v vVar = e9.f22450a;
        k.f(vVar, "url");
        sb.append(vVar.f22631i);
        if (pVar != null) {
            str = " " + pVar.f23567h;
        } else {
            str = "";
        }
        sb.append(str);
        String sb2 = sb.toString();
        if (!z11 && i6 != null) {
            StringBuilder c9 = e.c(sb2, " (");
            c9.append(i6.a());
            c9.append("-byte body)");
            sb2 = c9.toString();
        }
        this.f1514a.a(sb2);
        if (z11) {
            C1654t tVar = e9.f22452c;
            if (i6 != null) {
                z10 = z11;
                C1659y b9 = i6.b();
                if (b9 != null) {
                    str3 = "url";
                    if (tVar.a(HttpHeaders.CONTENT_TYPE) == null) {
                        str2 = " ";
                        fVar = fVar2;
                        this.f1514a.a("Content-Type: " + b9);
                    } else {
                        fVar = fVar2;
                        str2 = " ";
                    }
                } else {
                    fVar = fVar2;
                    str2 = " ";
                    str3 = "url";
                }
                if (i6.a() != -1 && tVar.a(HttpHeaders.CONTENT_LENGTH) == null) {
                    this.f1514a.a("Content-Length: " + i6.a());
                }
            } else {
                fVar = fVar2;
                z10 = z11;
                str2 = " ";
                str3 = "url";
            }
            int size = tVar.size();
            for (int i9 = 0; i9 < size; i9++) {
                a(tVar, i9);
            }
            if (!z9 || i6 == null) {
                this.f1514a.a("--> END " + e9.f22451b);
            } else {
                String a3 = e9.f22452c.a("Content-Encoding");
                if (a3 != null && !a3.equalsIgnoreCase("identity") && !a3.equalsIgnoreCase("gzip")) {
                    this.f1514a.a(A1.c.n(new StringBuilder("--> END "), e9.f22451b, " (encoded body omitted)"));
                } else if (i6.c()) {
                    this.f1514a.a(A1.c.n(new StringBuilder("--> END "), e9.f22451b, " (one-shot body omitted)"));
                } else {
                    ? obj = new Object();
                    i6.d(obj);
                    if ("gzip".equalsIgnoreCase(tVar.a("Content-Encoding"))) {
                        l7 = Long.valueOf(obj.f2893b);
                        s sVar = new s(obj);
                        try {
                            ? obj2 = new Object();
                            obj2.O(sVar);
                            C1807a.d(sVar, (Throwable) null);
                            iVar2 = obj2;
                        } catch (Throwable th3) {
                            Throwable th4 = th3;
                            C1807a.d(sVar, th2);
                            throw th4;
                        }
                    } else {
                        l7 = null;
                        iVar2 = obj;
                    }
                    C1659y b10 = i6.b();
                    if (b10 == null || (charset2 = C1659y.a(b10)) == null) {
                        charset2 = C0857a.f15772a;
                    }
                    this.f1514a.a("");
                    if (!A1.r(iVar2)) {
                        this.f1514a.a("--> END " + e9.f22451b + " (binary " + i6.a() + "-byte body omitted)");
                    } else if (l7 != null) {
                        this.f1514a.a("--> END " + e9.f22451b + " (" + iVar2.f2893b + "-byte, " + l7 + "-gzipped-byte body)");
                    } else {
                        this.f1514a.a(iVar2.l0(charset2));
                        this.f1514a.a("--> END " + e9.f22451b + " (" + i6.a() + "-byte body)");
                    }
                }
            }
        } else {
            fVar = fVar2;
            z10 = z11;
            str2 = " ";
            str3 = "url";
        }
        long nanoTime = System.nanoTime();
        try {
            C1628L b11 = fVar.b(e9);
            long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - nanoTime);
            C1632P p5 = b11.f22484g;
            k.c(p5);
            long contentLength = p5.contentLength();
            String str6 = "-byte body omitted)";
            String str7 = "";
            if (contentLength != -1) {
                str4 = contentLength + "-byte";
            } else {
                str4 = "unknown-length";
            }
            String str8 = "-byte";
            b bVar = this.f1514a;
            long j = contentLength;
            StringBuilder sb3 = new StringBuilder();
            long j5 = nanoTime;
            sb3.append("<-- " + b11.f22481d);
            if (b11.f22480c.length() > 0) {
                str5 = str2;
                sb3.append(str5 + b11.f22480c);
            } else {
                str5 = str2;
            }
            StringBuilder sb4 = new StringBuilder(str5);
            C1656v vVar2 = b11.f22478a.f22450a;
            k.f(vVar2, str3);
            sb4.append(vVar2.f22631i);
            sb4.append(" (");
            sb4.append(millis);
            sb4.append("ms");
            sb3.append(sb4.toString());
            if (!z10) {
                sb3.append(", " + str4 + " body");
            }
            sb3.append(")");
            bVar.a(sb3.toString());
            if (z10) {
                C1654t tVar2 = b11.f22483f;
                int size2 = tVar2.size();
                for (int i10 = 0; i10 < size2; i10++) {
                    a(tVar2, i10);
                }
                if (!z9 || !v8.e.a(b11)) {
                    this.f1514a.a("<-- END HTTP");
                } else {
                    String a7 = b11.f22483f.a("Content-Encoding");
                    if (a7 != null && !a7.equalsIgnoreCase("identity") && !a7.equalsIgnoreCase("gzip")) {
                        this.f1514a.a("<-- END HTTP (encoded body omitted)");
                    } else {
                        C1659y contentType = b11.f22484g.contentType();
                        if (contentType == null || !contentType.f22635b.equals("text") || !contentType.f22636c.equals("event-stream")) {
                            I8.k source = p5.source();
                            source.L(Long.MAX_VALUE);
                            long millis2 = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - j5);
                            C0109i F4 = source.F();
                            if ("gzip".equalsIgnoreCase(tVar2.a("Content-Encoding"))) {
                                Long valueOf = Long.valueOf(F4.f2893b);
                                s sVar2 = new s(F4.clone());
                                try {
                                    ? obj3 = new Object();
                                    obj3.O(sVar2);
                                    C1807a.d(sVar2, (Throwable) null);
                                    l5 = valueOf;
                                    iVar = obj3;
                                } catch (Throwable th5) {
                                    Throwable th6 = th5;
                                    C1807a.d(sVar2, th);
                                    throw th6;
                                }
                            } else {
                                l5 = null;
                                iVar = F4;
                            }
                            C1659y contentType2 = p5.contentType();
                            if (contentType2 == null || (charset = C1659y.a(contentType2)) == null) {
                                charset = C0857a.f15772a;
                            }
                            if (!A1.r(iVar)) {
                                this.f1514a.a(str7);
                                b bVar2 = this.f1514a;
                                StringBuilder sb5 = new StringBuilder("<-- END HTTP (");
                                sb5.append(millis2);
                                sb5.append("ms, binary ");
                                bVar2.a(h.p(sb5, iVar.f2893b, str6));
                                return b11;
                            }
                            String str9 = str7;
                            if (j != 0) {
                                this.f1514a.a(str9);
                                this.f1514a.a(iVar.clone().l0(charset));
                            }
                            b bVar3 = this.f1514a;
                            StringBuilder sb6 = new StringBuilder();
                            sb6.append("<-- END HTTP (" + millis2 + "ms, " + iVar.f2893b + str8);
                            if (l5 != null) {
                                sb6.append(", " + l5 + "-gzipped-byte");
                            }
                            sb6.append(" body)");
                            bVar3.a(sb6.toString());
                        } else {
                            this.f1514a.a("<-- END HTTP (streaming)");
                        }
                    }
                }
            }
            return b11;
        } catch (Exception e10) {
            Exception exc = e10;
            this.f1514a.a("<-- HTTP FAILED: " + exc);
            throw exc;
        }
    }
}
