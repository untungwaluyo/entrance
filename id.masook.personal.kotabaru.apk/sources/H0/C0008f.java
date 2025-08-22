package H0;

import L8.h;
import io.sentry.internal.debugmeta.c;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: H0.f  reason: case insensitive filesystem */
public final class C0008f {

    /* renamed from: h  reason: collision with root package name */
    public static final C0007e f1650h = new C0007e(0);

    /* renamed from: a  reason: collision with root package name */
    public final h f1651a;

    /* renamed from: b  reason: collision with root package name */
    public final c f1652b;

    /* renamed from: c  reason: collision with root package name */
    public final C0007e f1653c;

    /* renamed from: d  reason: collision with root package name */
    public final CopyOnWriteArrayList f1654d = new CopyOnWriteArrayList();

    /* renamed from: e  reason: collision with root package name */
    public List f1655e;

    /* renamed from: f  reason: collision with root package name */
    public List f1656f = Collections.emptyList();

    /* renamed from: g  reason: collision with root package name */
    public int f1657g;

    public C0008f(h hVar, c cVar) {
        this.f1651a = hVar;
        this.f1652b = cVar;
        this.f1653c = f1650h;
    }

    public final void a() {
        Iterator it = this.f1654d.iterator();
        while (it.hasNext()) {
            ((G) it.next()).f1567a.getClass();
        }
    }
}
