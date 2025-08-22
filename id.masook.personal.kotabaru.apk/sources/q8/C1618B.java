package q8;

import E8.c;
import io.sentry.C1261v1;
import java.util.ArrayList;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.k;
import l1.C1393f;
import l4.C1398a;
import q4.C1613b;
import r8.C1683e;

/* renamed from: q8.B  reason: case insensitive filesystem */
public final class C1618B {

    /* renamed from: a  reason: collision with root package name */
    public final C1613b f22390a = new C1613b(1);

    /* renamed from: b  reason: collision with root package name */
    public C1261v1 f22391b;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f22392c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f22393d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    public final C1398a f22394e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f22395f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f22396g;

    /* renamed from: h  reason: collision with root package name */
    public C1636b f22397h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f22398i;
    public boolean j;

    /* renamed from: k  reason: collision with root package name */
    public final C1651q f22399k;

    /* renamed from: l  reason: collision with root package name */
    public C1640f f22400l;

    /* renamed from: m  reason: collision with root package name */
    public final C1651q f22401m;

    /* renamed from: n  reason: collision with root package name */
    public final C1651q f22402n;

    /* renamed from: o  reason: collision with root package name */
    public final SocketFactory f22403o;

    /* renamed from: p  reason: collision with root package name */
    public SSLSocketFactory f22404p;

    /* renamed from: q  reason: collision with root package name */
    public X509TrustManager f22405q;

    /* renamed from: r  reason: collision with root package name */
    public List f22406r;

    /* renamed from: s  reason: collision with root package name */
    public final List f22407s;

    /* renamed from: t  reason: collision with root package name */
    public final c f22408t;

    /* renamed from: u  reason: collision with root package name */
    public final C1644j f22409u;

    /* renamed from: v  reason: collision with root package name */
    public C1393f f22410v;

    /* renamed from: w  reason: collision with root package name */
    public int f22411w;
    public int x;

    /* renamed from: y  reason: collision with root package name */
    public int f22412y;

    public C1618B() {
        TimeZone timeZone = C1683e.f22887a;
        this.f22394e = new C1398a(5);
        this.f22395f = true;
        this.f22396g = true;
        C1651q qVar = C1636b.f22520o0;
        this.f22397h = qVar;
        this.f22398i = true;
        this.j = true;
        this.f22399k = C1651q.f22604a;
        this.f22401m = C1651q.f22605b;
        this.f22402n = qVar;
        SocketFactory socketFactory = SocketFactory.getDefault();
        k.e(socketFactory, "getDefault(...)");
        this.f22403o = socketFactory;
        this.f22406r = C1619C.f22414D;
        this.f22407s = C1619C.f22413C;
        this.f22408t = c.f1038a;
        this.f22409u = C1644j.f22552c;
        this.f22411w = 10000;
        this.x = 10000;
        this.f22412y = 10000;
    }

    public final void a(TimeUnit timeUnit) {
        k.f(timeUnit, "unit");
        this.f22411w = C1683e.b(timeUnit);
    }

    public final void b(TimeUnit timeUnit) {
        k.f(timeUnit, "unit");
        this.x = C1683e.b(timeUnit);
    }

    public final void c(TimeUnit timeUnit) {
        k.f(timeUnit, "unit");
        this.f22412y = C1683e.b(timeUnit);
    }
}
