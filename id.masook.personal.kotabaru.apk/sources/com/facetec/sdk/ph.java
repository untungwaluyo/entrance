package com.facetec.sdk;

import com.facebook.stetho.server.http.HttpHeaders;
import com.facetec.sdk.ob;
import com.facetec.sdk.on;
import com.facetec.sdk.oo;
import java.util.List;

public final class ph implements ob {

    /* renamed from: c  reason: collision with root package name */
    public static int f12474c;

    /* renamed from: e  reason: collision with root package name */
    public static int f12475e;

    /* renamed from: a  reason: collision with root package name */
    private final nv f12476a;

    public ph(nv nvVar) {
        this.f12476a = nvVar;
    }

    public final oo b(ob.b bVar) {
        boolean z9;
        on c9 = bVar.c();
        on.c c10 = c9.c();
        om b9 = c9.b();
        if (b9 != null) {
            og a3 = b9.a();
            if (a3 != null) {
                c10.a(HttpHeaders.CONTENT_TYPE, a3.toString());
            }
            long b10 = b9.b();
            if (b10 != -1) {
                c10.a(HttpHeaders.CONTENT_LENGTH, Long.toString(b10));
                c10.d("Transfer-Encoding");
            } else {
                c10.a("Transfer-Encoding", "chunked");
                c10.d(HttpHeaders.CONTENT_LENGTH);
            }
        }
        if (c9.e("Host") == null) {
            c10.a("Host", or.c(c9.e(), false));
        }
        if (c9.e("Connection") == null) {
            c10.a("Connection", "Keep-Alive");
        }
        if (c9.e("Accept-Encoding") == null && c9.e("Range") == null) {
            c10.a("Accept-Encoding", "gzip");
            z9 = true;
        } else {
            z9 = false;
        }
        nv nvVar = this.f12476a;
        c9.e();
        List<nw> b11 = nvVar.b();
        if (!b11.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            int size = b11.size();
            for (int i6 = 0; i6 < size; i6++) {
                if (i6 > 0) {
                    sb.append("; ");
                }
                nw nwVar = b11.get(i6);
                sb.append(nwVar.f12091d);
                sb.append('=');
                sb.append(nwVar.f12090c);
            }
            c10.a("Cookie", sb.toString());
        }
        if (c9.e("User-Agent") == null) {
            c10.a("User-Agent", os.b());
        }
        oo c11 = bVar.c(c10.a());
        pm.c(this.f12476a, c9.e(), c11.e());
        oo.e d9 = c11.j().d(c9);
        if (z9 && "gzip".equalsIgnoreCase(c11.e("Content-Encoding")) && pm.a(c11)) {
            rg rgVar = new rg(c11.c().a());
            d9.d(c11.e().d().d("Content-Encoding").d(HttpHeaders.CONTENT_LENGTH).c());
            d9.a((ok) new pl(c11.e(HttpHeaders.CONTENT_TYPE), -1, rl.c((rq) rgVar)));
        }
        return d9.c();
    }

    public static int b() {
        int i6 = f12475e;
        int i9 = i6 % 9178455;
        f12475e = i6 + 1;
        if (i9 != 0) {
            return f12474c;
        }
        int freeMemory = (int) Runtime.getRuntime().freeMemory();
        f12474c = freeMemory;
        return freeMemory;
    }
}
