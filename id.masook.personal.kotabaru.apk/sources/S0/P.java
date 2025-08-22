package s0;

import R.b;
import R.c;
import android.util.Log;
import android.view.View;
import h0.C1015a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import z.e;

public final class P {

    /* renamed from: a  reason: collision with root package name */
    public int f22981a;

    /* renamed from: b  reason: collision with root package name */
    public int f22982b;

    /* renamed from: c  reason: collision with root package name */
    public final C1709q f22983c;

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f22984d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    public final HashSet f22985e = new HashSet();

    /* renamed from: f  reason: collision with root package name */
    public boolean f22986f = false;

    /* renamed from: g  reason: collision with root package name */
    public boolean f22987g = false;

    /* renamed from: h  reason: collision with root package name */
    public final K f22988h;

    public P(int i6, int i9, K k2, c cVar) {
        this.f22981a = i6;
        this.f22982b = i9;
        this.f22983c = k2.f22961c;
        cVar.a(new C1015a((Object) this));
        this.f22988h = k2;
    }

    public final void a() {
        if (!this.f22986f) {
            this.f22986f = true;
            if (this.f22985e.isEmpty()) {
                b();
                return;
            }
            Iterator it = new ArrayList(this.f22985e).iterator();
            while (it.hasNext()) {
                c cVar = (c) it.next();
                synchronized (cVar) {
                    try {
                        if (!cVar.f5006a) {
                            cVar.f5006a = true;
                            cVar.f5008c = true;
                            b bVar = cVar.f5007b;
                            if (bVar != null) {
                                try {
                                    bVar.c();
                                } catch (Throwable th) {
                                    synchronized (cVar) {
                                        cVar.f5008c = false;
                                        cVar.notifyAll();
                                        throw th;
                                    }
                                }
                            }
                            synchronized (cVar) {
                                cVar.f5008c = false;
                                cVar.notifyAll();
                            }
                        }
                    } finally {
                        while (true) {
                        }
                    }
                }
            }
        }
    }

    public final void b() {
        if (!this.f22987g) {
            if (Log.isLoggable("FragmentManager", 2)) {
                toString();
            }
            this.f22987g = true;
            Iterator it = this.f22984d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
        this.f22988h.k();
    }

    public final void c(int i6, int i9) {
        int d9 = e.d(i9);
        C1709q qVar = this.f22983c;
        if (d9 != 0) {
            if (d9 != 1) {
                if (d9 == 2) {
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Objects.toString(qVar);
                    }
                    this.f22981a = 1;
                    this.f22982b = 3;
                }
            } else if (this.f22981a == 1) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Objects.toString(qVar);
                }
                this.f22981a = 2;
                this.f22982b = 2;
            }
        } else if (this.f22981a != 1) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Objects.toString(qVar);
            }
            this.f22981a = i6;
        }
    }

    public final void d() {
        float f9;
        int i6 = this.f22982b;
        K k2 = this.f22988h;
        if (i6 == 2) {
            C1709q qVar = k2.f22961c;
            View findFocus = qVar.f23076G.findFocus();
            if (findFocus != null) {
                qVar.k().f23068k = findFocus;
                if (Log.isLoggable("FragmentManager", 2)) {
                    findFocus.toString();
                    qVar.toString();
                }
            }
            View S9 = this.f22983c.S();
            if (S9.getParent() == null) {
                k2.b();
                S9.setAlpha(0.0f);
            }
            if (S9.getAlpha() == 0.0f && S9.getVisibility() == 0) {
                S9.setVisibility(4);
            }
            C1708p pVar = qVar.f23079J;
            if (pVar == null) {
                f9 = 1.0f;
            } else {
                f9 = pVar.j;
            }
            S9.setAlpha(f9);
        } else if (i6 == 3) {
            C1709q qVar2 = k2.f22961c;
            View S10 = qVar2.S();
            if (Log.isLoggable("FragmentManager", 2)) {
                Objects.toString(S10.findFocus());
                S10.toString();
                qVar2.toString();
            }
            S10.clearFocus();
        }
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("Operation {");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} {mFinalState = ");
        int i6 = this.f22981a;
        if (i6 == 1) {
            str = "REMOVED";
        } else if (i6 == 2) {
            str = "VISIBLE";
        } else if (i6 == 3) {
            str = "GONE";
        } else if (i6 != 4) {
            str = "null";
        } else {
            str = "INVISIBLE";
        }
        sb.append(str);
        sb.append("} {mLifecycleImpact = ");
        int i9 = this.f22982b;
        if (i9 == 1) {
            str2 = "NONE";
        } else if (i9 == 2) {
            str2 = "ADDING";
        } else if (i9 != 3) {
            str2 = "null";
        } else {
            str2 = "REMOVING";
        }
        sb.append(str2);
        sb.append("} {mFragment = ");
        sb.append(this.f22983c);
        sb.append("}");
        return sb.toString();
    }
}
