package I2;

import B2.a;
import E2.e;
import F2.b;
import F2.d;
import F2.f;
import H2.o;
import V2.l;
import android.accounts.Account;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import y1.C1867d;

/* renamed from: I2.e  reason: case insensitive filesystem */
public abstract class C0073e {
    public static final d[] x = new d[0];

    /* renamed from: a  reason: collision with root package name */
    public volatile String f2475a = null;

    /* renamed from: b  reason: collision with root package name */
    public a f2476b;

    /* renamed from: c  reason: collision with root package name */
    public final Context f2477c;

    /* renamed from: d  reason: collision with root package name */
    public final O f2478d;

    /* renamed from: e  reason: collision with root package name */
    public final f f2479e;

    /* renamed from: f  reason: collision with root package name */
    public final F f2480f;

    /* renamed from: g  reason: collision with root package name */
    public final Object f2481g = new Object();

    /* renamed from: h  reason: collision with root package name */
    public final Object f2482h = new Object();

    /* renamed from: i  reason: collision with root package name */
    public z f2483i;
    public C0072d j;

    /* renamed from: k  reason: collision with root package name */
    public IInterface f2484k;

    /* renamed from: l  reason: collision with root package name */
    public final ArrayList f2485l = new ArrayList();

    /* renamed from: m  reason: collision with root package name */
    public H f2486m;

    /* renamed from: n  reason: collision with root package name */
    public int f2487n = 1;

    /* renamed from: o  reason: collision with root package name */
    public final C0070b f2488o;

    /* renamed from: p  reason: collision with root package name */
    public final C0071c f2489p;

    /* renamed from: q  reason: collision with root package name */
    public final int f2490q;

    /* renamed from: r  reason: collision with root package name */
    public final String f2491r;

    /* renamed from: s  reason: collision with root package name */
    public volatile String f2492s;

    /* renamed from: t  reason: collision with root package name */
    public b f2493t = null;

    /* renamed from: u  reason: collision with root package name */
    public boolean f2494u = false;

    /* renamed from: v  reason: collision with root package name */
    public volatile K f2495v = null;

    /* renamed from: w  reason: collision with root package name */
    public final AtomicInteger f2496w = new AtomicInteger(0);

    public C0073e(Context context, Looper looper, O o5, f fVar, int i6, C0070b bVar, C0071c cVar, String str) {
        D.h(context, "Context must not be null");
        this.f2477c = context;
        D.h(looper, "Looper must not be null");
        D.h(o5, "Supervisor must not be null");
        this.f2478d = o5;
        D.h(fVar, "API availability must not be null");
        this.f2479e = fVar;
        this.f2480f = new F(this, looper);
        this.f2490q = i6;
        this.f2488o = bVar;
        this.f2489p = cVar;
        this.f2491r = str;
    }

    public static /* bridge */ /* synthetic */ void y(C0073e eVar) {
        int i6;
        int i9;
        synchronized (eVar.f2481g) {
            i6 = eVar.f2487n;
        }
        if (i6 == 3) {
            eVar.f2494u = true;
            i9 = 5;
        } else {
            i9 = 4;
        }
        F f9 = eVar.f2480f;
        f9.sendMessage(f9.obtainMessage(i9, eVar.f2496w.get(), 16));
    }

    public static /* bridge */ /* synthetic */ boolean z(C0073e eVar, int i6, int i9, IInterface iInterface) {
        synchronized (eVar.f2481g) {
            try {
                if (eVar.f2487n != i6) {
                    return false;
                }
                eVar.A(i9, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void A(int i6, IInterface iInterface) {
        boolean z9;
        boolean z10;
        boolean z11;
        a aVar;
        boolean z12 = false;
        if (i6 != 4) {
            z9 = false;
        } else {
            z9 = true;
        }
        if (iInterface == null) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z9 == z10) {
            z11 = true;
        } else {
            z11 = false;
        }
        D.b(z11);
        synchronized (this.f2481g) {
            try {
                this.f2487n = i6;
                this.f2484k = iInterface;
                Bundle bundle = null;
                if (i6 == 1) {
                    H h5 = this.f2486m;
                    if (h5 != null) {
                        O o5 = this.f2478d;
                        String str = this.f2476b.f396c;
                        D.g(str);
                        this.f2476b.getClass();
                        if (this.f2491r == null) {
                            this.f2477c.getClass();
                        }
                        o5.d(str, h5, this.f2476b.f395b);
                        this.f2486m = null;
                    }
                } else if (i6 == 2 || i6 == 3) {
                    H h9 = this.f2486m;
                    if (!(h9 == null || (aVar = this.f2476b) == null)) {
                        String str2 = aVar.f396c;
                        O o9 = this.f2478d;
                        D.g(str2);
                        this.f2476b.getClass();
                        if (this.f2491r == null) {
                            this.f2477c.getClass();
                        }
                        o9.d(str2, h9, this.f2476b.f395b);
                        this.f2496w.incrementAndGet();
                    }
                    H h10 = new H(this, this.f2496w.get());
                    this.f2486m = h10;
                    String v9 = v();
                    boolean w7 = w();
                    this.f2476b = new a(v9, w7, 3);
                    if (w7) {
                        if (f() < 17895000) {
                            throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.f2476b.f396c)));
                        }
                    }
                    O o10 = this.f2478d;
                    String str3 = this.f2476b.f396c;
                    D.g(str3);
                    this.f2476b.getClass();
                    String str4 = this.f2491r;
                    if (str4 == null) {
                        str4 = this.f2477c.getClass().getName();
                    }
                    b c9 = o10.c(new L(str3, this.f2476b.f395b), h10, str4, (Executor) null);
                    int i9 = c9.f1132b;
                    if (i9 == 0) {
                        z12 = true;
                    }
                    if (!z12) {
                        String str5 = this.f2476b.f396c;
                        if (i9 == -1) {
                            i9 = 16;
                        }
                        if (c9.f1133c != null) {
                            bundle = new Bundle();
                            bundle.putParcelable("pendingIntent", c9.f1133c);
                        }
                        int i10 = this.f2496w.get();
                        J j5 = new J(this, i9, bundle);
                        F f9 = this.f2480f;
                        f9.sendMessage(f9.obtainMessage(7, i10, -1, j5));
                    }
                } else if (i6 == 4) {
                    D.g(iInterface);
                    IInterface iInterface2 = iInterface;
                    System.currentTimeMillis();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean a() {
        boolean z9;
        synchronized (this.f2481g) {
            if (this.f2487n == 4) {
                z9 = true;
            } else {
                z9 = false;
            }
        }
        return z9;
    }

    public final void b(C1867d dVar) {
        ((o) dVar.f24375b).f1945s.f1917n.post(new e((Object) dVar, 5));
    }

    public final void d(String str) {
        this.f2475a = str;
        k();
    }

    public final void e(C0079k kVar, Set set) {
        String str;
        Set set2 = set;
        Bundle r7 = r();
        if (Build.VERSION.SDK_INT < 31) {
            str = this.f2492s;
        } else {
            str = this.f2492s;
        }
        String str2 = str;
        int i6 = this.f2490q;
        int i9 = f.f1143a;
        Scope[] scopeArr = C0077i.f2511o;
        Bundle bundle = new Bundle();
        d[] dVarArr = C0077i.f2512p;
        C0077i iVar = r3;
        C0077i iVar2 = new C0077i(6, i6, i9, (String) null, (IBinder) null, scopeArr, bundle, (Account) null, dVarArr, dVarArr, true, 0, false, str2);
        C0077i iVar3 = iVar;
        iVar3.f2516d = this.f2477c.getPackageName();
        iVar3.f2519g = r7;
        if (set2 != null) {
            iVar3.f2518f = (Scope[]) set2.toArray(new Scope[0]);
        }
        if (m()) {
            Account p5 = p();
            if (p5 == null) {
                p5 = new Account("<<default account>>", "com.google");
            }
            iVar3.f2520h = p5;
            if (kVar != null) {
                iVar3.f2517e = kVar.asBinder();
            }
        }
        iVar3.f2521i = x;
        iVar3.j = q();
        if (this instanceof l) {
            iVar3.f2524m = true;
        }
        try {
            synchronized (this.f2482h) {
                z zVar = this.f2483i;
                if (zVar != null) {
                    zVar.d(new G(this, this.f2496w.get()), iVar3);
                }
            }
        } catch (DeadObjectException unused) {
            int i10 = this.f2496w.get();
            F f9 = this.f2480f;
            f9.sendMessage(f9.obtainMessage(6, i10, 3));
        } catch (SecurityException e9) {
            throw e9;
        } catch (RemoteException | RuntimeException unused2) {
            int i11 = this.f2496w.get();
            I i12 = new I(this, 8, (IBinder) null, (Bundle) null);
            F f10 = this.f2480f;
            f10.sendMessage(f10.obtainMessage(1, i11, -1, i12));
        } catch (Throwable th) {
            throw th;
        }
    }

    public abstract int f();

    public final boolean g() {
        boolean z9;
        synchronized (this.f2481g) {
            int i6 = this.f2487n;
            z9 = true;
            if (i6 != 2) {
                if (i6 != 3) {
                    z9 = false;
                }
            }
        }
        return z9;
    }

    public final d[] h() {
        K k2 = this.f2495v;
        if (k2 == null) {
            return null;
        }
        return k2.f2449b;
    }

    public final void i() {
        if (!a() || this.f2476b == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
    }

    public final String j() {
        return this.f2475a;
    }

    public final void k() {
        this.f2496w.incrementAndGet();
        synchronized (this.f2485l) {
            try {
                int size = this.f2485l.size();
                for (int i6 = 0; i6 < size; i6++) {
                    ((x) this.f2485l.get(i6)).c();
                }
                this.f2485l.clear();
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        synchronized (this.f2482h) {
            this.f2483i = null;
        }
        A(1, (IInterface) null);
    }

    public final void l(C0072d dVar) {
        this.j = dVar;
        A(2, (IInterface) null);
    }

    public boolean m() {
        return false;
    }

    public final void n() {
        int b9 = this.f2479e.b(this.f2477c, f());
        if (b9 != 0) {
            A(1, (IInterface) null);
            this.j = new C0084p(this);
            int i6 = this.f2496w.get();
            F f9 = this.f2480f;
            f9.sendMessage(f9.obtainMessage(3, i6, b9, (Object) null));
            return;
        }
        l(new C0084p(this));
    }

    public abstract IInterface o(IBinder iBinder);

    public Account p() {
        return null;
    }

    public d[] q() {
        return x;
    }

    public Bundle r() {
        return new Bundle();
    }

    public Set s() {
        return Collections.emptySet();
    }

    public final IInterface t() {
        IInterface iInterface;
        synchronized (this.f2481g) {
            try {
                if (this.f2487n == 5) {
                    throw new DeadObjectException();
                } else if (a()) {
                    IInterface iInterface2 = this.f2484k;
                    D.h(iInterface2, "Client is connected but service is null");
                    iInterface = iInterface2;
                } else {
                    throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    public abstract String u();

    public abstract String v();

    public boolean w() {
        if (f() >= 211700000) {
            return true;
        }
        return false;
    }

    public void x() {
        System.currentTimeMillis();
    }
}
