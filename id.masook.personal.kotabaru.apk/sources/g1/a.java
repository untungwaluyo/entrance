package G1;

import A1.b;
import N1.h;
import android.util.Log;
import com.bumptech.glide.g;
import com.bumptech.glide.load.data.e;
import d2.d;
import d2.f;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import q8.C1619C;
import q8.C1621E;
import q8.C1628L;
import q8.C1632P;
import q8.C1643i;
import u8.o;

public final class a implements e, C1643i {

    /* renamed from: a  reason: collision with root package name */
    public final C1619C f1383a;

    /* renamed from: b  reason: collision with root package name */
    public final h f1384b;

    /* renamed from: c  reason: collision with root package name */
    public d f1385c;

    /* renamed from: d  reason: collision with root package name */
    public C1632P f1386d;

    /* renamed from: e  reason: collision with root package name */
    public com.bumptech.glide.load.data.d f1387e;

    /* renamed from: f  reason: collision with root package name */
    public volatile o f1388f;

    public a(C1619C c9, h hVar) {
        this.f1383a = c9;
        this.f1384b = hVar;
    }

    public final Class a() {
        return InputStream.class;
    }

    public final void b() {
        try {
            d dVar = this.f1385c;
            if (dVar != null) {
                dVar.close();
            }
        } catch (IOException unused) {
        }
        C1632P p5 = this.f1386d;
        if (p5 != null) {
            p5.close();
        }
        this.f1387e = null;
    }

    public final void c(o oVar, IOException iOException) {
        Log.isLoggable("OkHttpFetcher", 3);
        this.f1387e.c(iOException);
    }

    public final void cancel() {
        o oVar = this.f1388f;
        if (oVar != null) {
            oVar.cancel();
        }
    }

    public final void e(o oVar, C1628L l5) {
        C1632P p5 = l5.f22484g;
        this.f1386d = p5;
        if (l5.f22492p) {
            f.c(p5, "Argument must not be null");
            d dVar = new d(this.f1386d.byteStream(), p5.contentLength());
            this.f1385c = dVar;
            this.f1387e.d(dVar);
            return;
        }
        this.f1387e.c(new b(l5.f22480c, l5.f22481d, (IOException) null));
    }

    public final int f() {
        return 2;
    }

    public final void g(g gVar, com.bumptech.glide.load.data.d dVar) {
        D8.a aVar = new D8.a(15);
        aVar.A(this.f1384b.d());
        for (Map.Entry entry : this.f1384b.f4215b.b().entrySet()) {
            aVar.g((String) entry.getKey(), (String) entry.getValue());
        }
        C1621E e9 = new C1621E(aVar);
        this.f1387e = dVar;
        C1619C c9 = this.f1383a;
        c9.getClass();
        this.f1388f = new o(c9, e9);
        this.f1388f.c(this);
    }
}
