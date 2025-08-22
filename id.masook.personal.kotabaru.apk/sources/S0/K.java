package s0;

import K3.n;
import P0.b;
import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.AndroidRuntimeException;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentContainerView;
import androidx.lifecycle.C0315n;
import androidx.lifecycle.C0316o;
import androidx.lifecycle.C0324x;
import androidx.lifecycle.P;
import androidx.lifecycle.a0;
import androidx.lifecycle.b0;
import id.masook.personal.kotabaru.R;
import io.sentry.C1219j1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import kotlin.jvm.internal.d;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;
import q4.C1613b;
import t0.C1736a;
import t0.C1738c;
import t0.C1739d;
import w0.C1808a;
import y0.C1863a;

public final class K {

    /* renamed from: a  reason: collision with root package name */
    public final C1219j1 f22959a;

    /* renamed from: b  reason: collision with root package name */
    public final C1613b f22960b;

    /* renamed from: c  reason: collision with root package name */
    public final C1709q f22961c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f22962d = false;

    /* renamed from: e  reason: collision with root package name */
    public int f22963e = -1;

    public K(C1219j1 j1Var, C1613b bVar, C1709q qVar) {
        this.f22959a = j1Var;
        this.f22960b = bVar;
        this.f22961c = qVar;
    }

    public final void a() {
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        C1709q qVar = this.f22961c;
        if (isLoggable) {
            Objects.toString(qVar);
        }
        Bundle bundle = qVar.f23090b;
        qVar.f23108u.M();
        qVar.f23089a = 3;
        qVar.f23074E = false;
        qVar.y();
        if (qVar.f23074E) {
            if (Log.isLoggable("FragmentManager", 3)) {
                qVar.toString();
            }
            View view = qVar.f23076G;
            if (view != null) {
                Bundle bundle2 = qVar.f23090b;
                SparseArray sparseArray = qVar.f23091c;
                if (sparseArray != null) {
                    view.restoreHierarchyState(sparseArray);
                    qVar.f23091c = null;
                }
                if (qVar.f23076G != null) {
                    M m4 = qVar.f23085P;
                    m4.f22976d.A(qVar.f23092d);
                    qVar.f23092d = null;
                }
                qVar.f23074E = false;
                qVar.N(bundle2);
                if (!qVar.f23074E) {
                    throw new AndroidRuntimeException(j.h("Fragment ", qVar, " did not call through to super.onViewStateRestored()"));
                } else if (qVar.f23076G != null) {
                    qVar.f23085P.b(C0315n.ON_CREATE);
                }
            }
            qVar.f23090b = null;
            C1690F f9 = qVar.f23108u;
            f9.f22899E = false;
            f9.f22900F = false;
            f9.f22906L.f22946g = false;
            f9.t(4);
            this.f22959a.n(false);
            return;
        }
        throw new AndroidRuntimeException(j.h("Fragment ", qVar, " did not call through to super.onActivityCreated()"));
    }

    public final void b() {
        View view;
        View view2;
        C1613b bVar = this.f22960b;
        bVar.getClass();
        C1709q qVar = this.f22961c;
        ViewGroup viewGroup = qVar.f23075F;
        int i6 = -1;
        if (viewGroup != null) {
            ArrayList arrayList = (ArrayList) bVar.f22361a;
            int indexOf = arrayList.indexOf(qVar);
            int i9 = indexOf - 1;
            while (true) {
                if (i9 < 0) {
                    while (true) {
                        indexOf++;
                        if (indexOf >= arrayList.size()) {
                            break;
                        }
                        C1709q qVar2 = (C1709q) arrayList.get(indexOf);
                        if (qVar2.f23075F == viewGroup && (view = qVar2.f23076G) != null) {
                            i6 = viewGroup.indexOfChild(view);
                            break;
                        }
                    }
                } else {
                    C1709q qVar3 = (C1709q) arrayList.get(i9);
                    if (qVar3.f23075F == viewGroup && (view2 = qVar3.f23076G) != null) {
                        i6 = viewGroup.indexOfChild(view2) + 1;
                        break;
                    }
                    i9--;
                }
            }
        }
        qVar.f23075F.addView(qVar.f23076G, i6);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v8, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v7, resolved type: s0.K} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c() {
        /*
            r8 = this;
            java.lang.String r0 = "FragmentManager"
            r1 = 3
            boolean r0 = android.util.Log.isLoggable(r0, r1)
            s0.q r1 = r8.f22961c
            if (r0 == 0) goto L_0x000e
            java.util.Objects.toString(r1)
        L_0x000e:
            s0.q r0 = r1.f23096h
            r2 = 0
            java.lang.String r3 = " that does not belong to this FragmentManager!"
            java.lang.String r4 = " declared target fragment "
            q4.b r5 = r8.f22960b
            java.lang.String r6 = "Fragment "
            if (r0 == 0) goto L_0x0050
            java.lang.String r0 = r0.f23094f
            java.lang.Object r5 = r5.f22362b
            java.util.HashMap r5 = (java.util.HashMap) r5
            java.lang.Object r0 = r5.get(r0)
            s0.K r0 = (s0.K) r0
            if (r0 == 0) goto L_0x0033
            s0.q r3 = r1.f23096h
            java.lang.String r3 = r3.f23094f
            r1.f23097i = r3
            r1.f23096h = r2
            r2 = r0
            goto L_0x0079
        L_0x0033:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r6)
            r2.append(r1)
            r2.append(r4)
            s0.q r1 = r1.f23096h
            r2.append(r1)
            r2.append(r3)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
        L_0x0050:
            java.lang.String r0 = r1.f23097i
            if (r0 == 0) goto L_0x0079
            java.lang.Object r2 = r5.f22362b
            java.util.HashMap r2 = (java.util.HashMap) r2
            java.lang.Object r0 = r2.get(r0)
            r2 = r0
            s0.K r2 = (s0.K) r2
            if (r2 == 0) goto L_0x0062
            goto L_0x0079
        L_0x0062:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r6)
            r2.append(r1)
            r2.append(r4)
            java.lang.String r1 = r1.f23097i
            java.lang.String r1 = A1.c.n(r2, r1, r3)
            r0.<init>(r1)
            throw r0
        L_0x0079:
            if (r2 == 0) goto L_0x007e
            r2.k()
        L_0x007e:
            s0.E r0 = r1.f23106s
            s0.s r2 = r0.f22926t
            r1.f23107t = r2
            s0.q r0 = r0.f22928v
            r1.f23109v = r0
            io.sentry.j1 r0 = r8.f22959a
            r2 = 0
            r0.v(r2)
            java.util.ArrayList r3 = r1.f23087S
            java.util.Iterator r4 = r3.iterator()
        L_0x0094:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x00af
            java.lang.Object r5 = r4.next()
            s0.n r5 = (s0.C1706n) r5
            s0.q r5 = r5.f23057a
            K5.h r7 = r5.f23086R
            java.lang.Object r7 = r7.f3555b
            Q0.a r7 = (Q0.a) r7
            r7.a()
            androidx.lifecycle.Q.d(r5)
            goto L_0x0094
        L_0x00af:
            r3.clear()
            s0.F r3 = r1.f23108u
            s0.s r4 = r1.f23107t
            s0.u r5 = r1.i()
            r3.b(r4, r5, r1)
            r1.f23089a = r2
            r1.f23074E = r2
            s0.s r3 = r1.f23107t
            androidx.fragment.app.FragmentActivity r3 = r3.f23116b
            r1.A(r3)
            boolean r3 = r1.f23074E
            if (r3 == 0) goto L_0x00f5
            s0.E r3 = r1.f23106s
            java.util.concurrent.CopyOnWriteArrayList r3 = r3.f22919m
            java.util.Iterator r3 = r3.iterator()
        L_0x00d4:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x00e4
            java.lang.Object r4 = r3.next()
            s0.I r4 = (s0.I) r4
            r4.b()
            goto L_0x00d4
        L_0x00e4:
            s0.F r1 = r1.f23108u
            r1.f22899E = r2
            r1.f22900F = r2
            s0.H r3 = r1.f22906L
            r3.f22946g = r2
            r1.t(r2)
            r0.q(r2)
            return
        L_0x00f5:
            s0.Q r0 = new s0.Q
            java.lang.String r2 = " did not call through to super.onAttach()"
            java.lang.String r1 = kotlin.jvm.internal.j.h(r6, r1, r2)
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.K.c():void");
    }

    public final int d() {
        P p5;
        C1709q qVar = this.f22961c;
        if (qVar.f23106s == null) {
            return qVar.f23089a;
        }
        int i6 = this.f22963e;
        int ordinal = qVar.f23083N.ordinal();
        int i9 = 0;
        if (ordinal == 1) {
            i6 = Math.min(i6, 0);
        } else if (ordinal == 2) {
            i6 = Math.min(i6, 1);
        } else if (ordinal == 3) {
            i6 = Math.min(i6, 5);
        } else if (ordinal != 4) {
            i6 = Math.min(i6, -1);
        }
        if (qVar.f23101n) {
            if (qVar.f23102o) {
                i6 = Math.max(this.f22963e, 2);
                View view = qVar.f23076G;
                if (view != null && view.getParent() == null) {
                    i6 = Math.min(i6, 2);
                }
            } else {
                i6 = this.f22963e < 4 ? Math.min(i6, qVar.f23089a) : Math.min(i6, 1);
            }
        }
        if (!qVar.f23099l) {
            i6 = Math.min(i6, 1);
        }
        ViewGroup viewGroup = qVar.f23075F;
        if (viewGroup != null) {
            C1700h f9 = C1700h.f(viewGroup, qVar.p().F());
            f9.getClass();
            P d9 = f9.d(qVar);
            if (d9 != null) {
                i9 = d9.f22982b;
            }
            Iterator it = f9.f23035c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    p5 = null;
                    break;
                }
                p5 = (P) it.next();
                if (p5.f22983c.equals(qVar) && !p5.f22986f) {
                    break;
                }
            }
            if (p5 != null && (i9 == 0 || i9 == 1)) {
                i9 = p5.f22982b;
            }
        }
        if (i9 == 2) {
            i6 = Math.min(i6, 6);
        } else if (i9 == 3) {
            i6 = Math.max(i6, 3);
        } else if (qVar.f23100m) {
            if (qVar.x()) {
                i6 = Math.min(i6, 1);
            } else {
                i6 = Math.min(i6, -1);
            }
        }
        if (qVar.f23077H && qVar.f23089a < 5) {
            i6 = Math.min(i6, 4);
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Objects.toString(qVar);
        }
        return i6;
    }

    public final void e() {
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        C1709q qVar = this.f22961c;
        if (isLoggable) {
            Objects.toString(qVar);
        }
        if (!qVar.f23081L) {
            C1219j1 j1Var = this.f22959a;
            j1Var.w(false);
            Bundle bundle = qVar.f23090b;
            qVar.f23108u.M();
            qVar.f23089a = 1;
            qVar.f23074E = false;
            qVar.f23084O.a(new b(qVar, 4));
            qVar.f23086R.A(bundle);
            qVar.B(bundle);
            qVar.f23081L = true;
            if (qVar.f23074E) {
                qVar.f23084O.d(C0315n.ON_CREATE);
                j1Var.r(false);
                return;
            }
            throw new AndroidRuntimeException(j.h("Fragment ", qVar, " did not call through to super.onCreate()"));
        }
        qVar.T(qVar.f23090b);
        qVar.f23089a = 1;
    }

    public final void f() {
        String str;
        C1709q qVar = this.f22961c;
        if (!qVar.f23101n) {
            if (Log.isLoggable("FragmentManager", 3)) {
                Objects.toString(qVar);
            }
            LayoutInflater G9 = qVar.G(qVar.f23090b);
            ViewGroup viewGroup = qVar.f23075F;
            if (viewGroup == null) {
                int i6 = qVar.x;
                if (i6 == 0) {
                    viewGroup = null;
                } else if (i6 != -1) {
                    viewGroup = (ViewGroup) qVar.f23106s.f22927u.c(i6);
                    if (viewGroup == null) {
                        if (!qVar.f23103p) {
                            try {
                                str = qVar.q().getResourceName(qVar.x);
                            } catch (Resources.NotFoundException unused) {
                                str = "unknown";
                            }
                            throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(qVar.x) + " (" + str + ") for fragment " + qVar);
                        }
                    } else if (!(viewGroup instanceof FragmentContainerView)) {
                        C1738c cVar = C1739d.f23340a;
                        C1739d.b(new C1736a(qVar, "Attempting to add fragment " + qVar + " to container " + viewGroup + " which is not a FragmentContainerView"));
                        C1739d.a(qVar).getClass();
                    }
                } else {
                    throw new IllegalArgumentException(j.h("Cannot create fragment ", qVar, " for a container view with no id"));
                }
            }
            qVar.f23075F = viewGroup;
            qVar.O(G9, viewGroup, qVar.f23090b);
            View view = qVar.f23076G;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                qVar.f23076G.setTag(R.id.fragment_container_view_tag, qVar);
                if (viewGroup != null) {
                    b();
                }
                if (qVar.f23112z) {
                    qVar.f23076G.setVisibility(8);
                }
                if (ViewCompat.H(qVar.f23076G)) {
                    ViewCompat.Z(qVar.f23076G);
                } else {
                    View view2 = qVar.f23076G;
                    view2.addOnAttachStateChangeListener(new n(view2, 4));
                }
                qVar.M(qVar.f23076G, qVar.f23090b);
                qVar.f23108u.t(2);
                this.f22959a.B(false);
                int visibility = qVar.f23076G.getVisibility();
                qVar.k().j = qVar.f23076G.getAlpha();
                if (qVar.f23075F != null && visibility == 0) {
                    View findFocus = qVar.f23076G.findFocus();
                    if (findFocus != null) {
                        qVar.k().f23068k = findFocus;
                        if (Log.isLoggable("FragmentManager", 2)) {
                            findFocus.toString();
                            Objects.toString(qVar);
                        }
                    }
                    qVar.f23076G.setAlpha(0.0f);
                }
            }
            qVar.f23089a = 2;
        }
    }

    public final void g() {
        boolean z9;
        boolean z10;
        C1709q f9;
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        C1709q qVar = this.f22961c;
        if (isLoggable) {
            Objects.toString(qVar);
        }
        boolean z11 = true;
        if (!qVar.f23100m || qVar.x()) {
            z9 = false;
        } else {
            z9 = true;
        }
        C1613b bVar = this.f22960b;
        if (z9) {
            J j = (J) ((HashMap) bVar.f22363c).remove(qVar.f23094f);
        }
        if (!z9) {
            C1692H h5 = (C1692H) bVar.f22364d;
            if (h5.f22941b.containsKey(qVar.f23094f) && h5.f22944e) {
                z10 = h5.f22945f;
            } else {
                z10 = true;
            }
            if (!z10) {
                String str = qVar.f23097i;
                if (!(str == null || (f9 = bVar.f(str)) == null || !f9.f23071B)) {
                    qVar.f23096h = f9;
                }
                qVar.f23089a = 0;
                return;
            }
        }
        s sVar = qVar.f23107t;
        if (sVar instanceof b0) {
            z11 = ((C1692H) bVar.f22364d).f22945f;
        } else {
            FragmentActivity fragmentActivity = sVar.f23116b;
            if (fragmentActivity instanceof Activity) {
                z11 = true ^ fragmentActivity.isChangingConfigurations();
            }
        }
        if (z9 || z11) {
            C1692H h9 = (C1692H) bVar.f22364d;
            h9.getClass();
            if (Log.isLoggable("FragmentManager", 3)) {
                Objects.toString(qVar);
            }
            h9.e(qVar.f23094f);
        }
        qVar.f23108u.k();
        qVar.f23084O.d(C0315n.ON_DESTROY);
        qVar.f23089a = 0;
        qVar.f23074E = false;
        qVar.f23081L = false;
        qVar.D();
        if (qVar.f23074E) {
            this.f22959a.s(false);
            Iterator it = bVar.j().iterator();
            while (it.hasNext()) {
                K k2 = (K) it.next();
                if (k2 != null) {
                    String str2 = qVar.f23094f;
                    C1709q qVar2 = k2.f22961c;
                    if (str2.equals(qVar2.f23097i)) {
                        qVar2.f23096h = qVar;
                        qVar2.f23097i = null;
                    }
                }
            }
            String str3 = qVar.f23097i;
            if (str3 != null) {
                qVar.f23096h = bVar.f(str3);
            }
            bVar.o(this);
            return;
        }
        throw new AndroidRuntimeException(j.h("Fragment ", qVar, " did not call through to super.onDestroy()"));
    }

    public final void h() {
        View view;
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        C1709q qVar = this.f22961c;
        if (isLoggable) {
            Objects.toString(qVar);
        }
        ViewGroup viewGroup = qVar.f23075F;
        if (!(viewGroup == null || (view = qVar.f23076G) == null)) {
            viewGroup.removeView(view);
        }
        qVar.f23108u.t(1);
        if (qVar.f23076G != null) {
            M m4 = qVar.f23085P;
            m4.c();
            if (m4.f22975c.f7642d.compareTo(C0316o.f7628c) >= 0) {
                qVar.f23085P.b(C0315n.ON_DESTROY);
            }
        }
        qVar.f23089a = 1;
        qVar.f23074E = false;
        qVar.E();
        if (qVar.f23074E) {
            a0 f9 = qVar.f();
            P p5 = C1863a.f24366c;
            k.f(f9, "store");
            C1808a aVar = C1808a.f23802b;
            k.f(aVar, "defaultCreationExtras");
            C1613b bVar = new C1613b(f9, p5, aVar);
            d a3 = u.a(C1863a.class);
            String c9 = a3.c();
            if (c9 != null) {
                u.j jVar = ((C1863a) bVar.m(a3, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(c9))).f24367b;
                if (jVar.f23411c <= 0) {
                    qVar.f23104q = false;
                    this.f22959a.C(false);
                    qVar.f23075F = null;
                    qVar.f23076G = null;
                    qVar.f23085P = null;
                    qVar.Q.k((Object) null);
                    qVar.f23102o = false;
                    return;
                }
                throw j.d(jVar.f23410b[0]);
            }
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        throw new AndroidRuntimeException(j.h("Fragment ", qVar, " did not call through to super.onDestroyView()"));
    }

    /* JADX WARNING: type inference failed for: r5v7, types: [s0.F, s0.E] */
    public final void i() {
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        C1709q qVar = this.f22961c;
        if (isLoggable) {
            Objects.toString(qVar);
        }
        qVar.f23089a = -1;
        qVar.f23074E = false;
        qVar.F();
        if (qVar.f23074E) {
            C1690F f9 = qVar.f23108u;
            if (!f9.f22901G) {
                f9.k();
                qVar.f23108u = new C1689E();
            }
            this.f22959a.t(false);
            qVar.f23089a = -1;
            qVar.f23107t = null;
            qVar.f23109v = null;
            qVar.f23106s = null;
            if (!qVar.f23100m || qVar.x()) {
                C1692H h5 = (C1692H) this.f22960b.f22364d;
                boolean z9 = true;
                if (h5.f22941b.containsKey(qVar.f23094f) && h5.f22944e) {
                    z9 = h5.f22945f;
                }
                if (!z9) {
                    return;
                }
            }
            if (Log.isLoggable("FragmentManager", 3)) {
                Objects.toString(qVar);
            }
            qVar.u();
            return;
        }
        throw new AndroidRuntimeException(j.h("Fragment ", qVar, " did not call through to super.onDetach()"));
    }

    public final void j() {
        C1709q qVar = this.f22961c;
        if (qVar.f23101n && qVar.f23102o && !qVar.f23104q) {
            if (Log.isLoggable("FragmentManager", 3)) {
                Objects.toString(qVar);
            }
            qVar.O(qVar.G(qVar.f23090b), (ViewGroup) null, qVar.f23090b);
            View view = qVar.f23076G;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                qVar.f23076G.setTag(R.id.fragment_container_view_tag, qVar);
                if (qVar.f23112z) {
                    qVar.f23076G.setVisibility(8);
                }
                qVar.M(qVar.f23076G, qVar.f23090b);
                qVar.f23108u.t(2);
                this.f22959a.B(false);
                qVar.f23089a = 2;
            }
        }
    }

    public final void k() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        C1613b bVar = this.f22960b;
        boolean z9 = this.f22962d;
        C1709q qVar = this.f22961c;
        if (!z9) {
            try {
                this.f22962d = true;
                boolean z10 = false;
                while (true) {
                    int d9 = d();
                    int i6 = qVar.f23089a;
                    if (d9 != i6) {
                        if (d9 <= i6) {
                            switch (i6 - 1) {
                                case -1:
                                    i();
                                    break;
                                case 0:
                                    g();
                                    break;
                                case 1:
                                    h();
                                    qVar.f23089a = 1;
                                    break;
                                case 2:
                                    qVar.f23102o = false;
                                    qVar.f23089a = 2;
                                    break;
                                case 3:
                                    if (Log.isLoggable("FragmentManager", 3)) {
                                        Objects.toString(qVar);
                                    }
                                    if (qVar.f23076G != null && qVar.f23091c == null) {
                                        o();
                                    }
                                    if (!(qVar.f23076G == null || (viewGroup2 = qVar.f23075F) == null)) {
                                        C1700h f9 = C1700h.f(viewGroup2, qVar.p().F());
                                        f9.getClass();
                                        if (Log.isLoggable("FragmentManager", 2)) {
                                            Objects.toString(qVar);
                                        }
                                        f9.a(1, 3, this);
                                    }
                                    qVar.f23089a = 3;
                                    break;
                                case 4:
                                    q();
                                    break;
                                case 5:
                                    qVar.f23089a = 5;
                                    break;
                                case 6:
                                    l();
                                    break;
                            }
                        } else {
                            switch (i6 + 1) {
                                case 0:
                                    c();
                                    break;
                                case 1:
                                    e();
                                    break;
                                case 2:
                                    j();
                                    f();
                                    break;
                                case 3:
                                    a();
                                    break;
                                case 4:
                                    if (!(qVar.f23076G == null || (viewGroup3 = qVar.f23075F) == null)) {
                                        C1700h f10 = C1700h.f(viewGroup3, qVar.p().F());
                                        int b9 = j.b(qVar.f23076G.getVisibility());
                                        f10.getClass();
                                        if (Log.isLoggable("FragmentManager", 2)) {
                                            Objects.toString(qVar);
                                        }
                                        f10.a(b9, 2, this);
                                    }
                                    qVar.f23089a = 4;
                                    break;
                                case 5:
                                    p();
                                    break;
                                case 6:
                                    qVar.f23089a = 6;
                                    break;
                                case 7:
                                    n();
                                    break;
                            }
                        }
                        z10 = true;
                    } else {
                        if (!z10 && i6 == -1 && qVar.f23100m && !qVar.x()) {
                            if (Log.isLoggable("FragmentManager", 3)) {
                                Objects.toString(qVar);
                            }
                            C1692H h5 = (C1692H) bVar.f22364d;
                            h5.getClass();
                            if (Log.isLoggable("FragmentManager", 3)) {
                                Objects.toString(qVar);
                            }
                            h5.e(qVar.f23094f);
                            bVar.o(this);
                            if (Log.isLoggable("FragmentManager", 3)) {
                                Objects.toString(qVar);
                            }
                            qVar.u();
                        }
                        if (qVar.f23080K) {
                            if (!(qVar.f23076G == null || (viewGroup = qVar.f23075F) == null)) {
                                C1700h f11 = C1700h.f(viewGroup, qVar.p().F());
                                if (qVar.f23112z) {
                                    f11.getClass();
                                    if (Log.isLoggable("FragmentManager", 2)) {
                                        Objects.toString(qVar);
                                    }
                                    f11.a(3, 1, this);
                                } else {
                                    f11.getClass();
                                    if (Log.isLoggable("FragmentManager", 2)) {
                                        Objects.toString(qVar);
                                    }
                                    f11.a(2, 1, this);
                                }
                            }
                            C1689E e9 = qVar.f23106s;
                            if (e9 != null && qVar.f23099l && C1689E.H(qVar)) {
                                e9.f22898D = true;
                            }
                            qVar.f23080K = false;
                            qVar.f23108u.n();
                        }
                        this.f22962d = false;
                        return;
                    }
                }
            } catch (Throwable th) {
                this.f22962d = false;
                throw th;
            }
        } else if (Log.isLoggable("FragmentManager", 2)) {
            Objects.toString(qVar);
        }
    }

    public final void l() {
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        C1709q qVar = this.f22961c;
        if (isLoggable) {
            Objects.toString(qVar);
        }
        qVar.f23108u.t(5);
        if (qVar.f23076G != null) {
            qVar.f23085P.b(C0315n.ON_PAUSE);
        }
        qVar.f23084O.d(C0315n.ON_PAUSE);
        qVar.f23089a = 6;
        qVar.f23074E = false;
        qVar.H();
        if (qVar.f23074E) {
            this.f22959a.u(false);
            return;
        }
        throw new AndroidRuntimeException(j.h("Fragment ", qVar, " did not call through to super.onPause()"));
    }

    public final void m(ClassLoader classLoader) {
        C1709q qVar = this.f22961c;
        Bundle bundle = qVar.f23090b;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            qVar.f23091c = qVar.f23090b.getSparseParcelableArray("android:view_state");
            qVar.f23092d = qVar.f23090b.getBundle("android:view_registry_state");
            qVar.f23097i = qVar.f23090b.getString("android:target_state");
            if (qVar.f23097i != null) {
                qVar.j = qVar.f23090b.getInt("android:target_req_state", 0);
            }
            Boolean bool = qVar.f23093e;
            if (bool != null) {
                qVar.f23078I = bool.booleanValue();
                qVar.f23093e = null;
            } else {
                qVar.f23078I = qVar.f23090b.getBoolean("android:user_visible_hint", true);
            }
            if (!qVar.f23078I) {
                qVar.f23077H = true;
            }
        }
    }

    public final void n() {
        View view;
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        C1709q qVar = this.f22961c;
        if (isLoggable) {
            Objects.toString(qVar);
        }
        C1708p pVar = qVar.f23079J;
        if (pVar == null) {
            view = null;
        } else {
            view = pVar.f23068k;
        }
        if (view != null) {
            if (view != qVar.f23076G) {
                ViewParent parent = view.getParent();
                while (true) {
                    if (parent == null) {
                        break;
                    } else if (parent == qVar.f23076G) {
                        break;
                    } else {
                        parent = parent.getParent();
                    }
                }
            }
            view.requestFocus();
            if (Log.isLoggable("FragmentManager", 2)) {
                view.toString();
                Objects.toString(qVar);
                Objects.toString(qVar.f23076G.findFocus());
            }
        }
        qVar.k().f23068k = null;
        qVar.f23108u.M();
        qVar.f23108u.y(true);
        qVar.f23089a = 7;
        qVar.f23074E = false;
        qVar.I();
        if (qVar.f23074E) {
            C0324x xVar = qVar.f23084O;
            C0315n nVar = C0315n.ON_RESUME;
            xVar.d(nVar);
            if (qVar.f23076G != null) {
                qVar.f23085P.f22975c.d(nVar);
            }
            C1690F f9 = qVar.f23108u;
            f9.f22899E = false;
            f9.f22900F = false;
            f9.f22906L.f22946g = false;
            f9.t(7);
            this.f22959a.x(false);
            qVar.f23090b = null;
            qVar.f23091c = null;
            qVar.f23092d = null;
            return;
        }
        throw new AndroidRuntimeException(j.h("Fragment ", qVar, " did not call through to super.onResume()"));
    }

    public final void o() {
        C1709q qVar = this.f22961c;
        if (qVar.f23076G != null) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Objects.toString(qVar);
                Objects.toString(qVar.f23076G);
            }
            SparseArray sparseArray = new SparseArray();
            qVar.f23076G.saveHierarchyState(sparseArray);
            if (sparseArray.size() > 0) {
                qVar.f23091c = sparseArray;
            }
            Bundle bundle = new Bundle();
            qVar.f23085P.f22976d.B(bundle);
            if (!bundle.isEmpty()) {
                qVar.f23092d = bundle;
            }
        }
    }

    public final void p() {
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        C1709q qVar = this.f22961c;
        if (isLoggable) {
            Objects.toString(qVar);
        }
        qVar.f23108u.M();
        qVar.f23108u.y(true);
        qVar.f23089a = 5;
        qVar.f23074E = false;
        qVar.K();
        if (qVar.f23074E) {
            C0324x xVar = qVar.f23084O;
            C0315n nVar = C0315n.ON_START;
            xVar.d(nVar);
            if (qVar.f23076G != null) {
                qVar.f23085P.f22975c.d(nVar);
            }
            C1690F f9 = qVar.f23108u;
            f9.f22899E = false;
            f9.f22900F = false;
            f9.f22906L.f22946g = false;
            f9.t(5);
            this.f22959a.z(false);
            return;
        }
        throw new AndroidRuntimeException(j.h("Fragment ", qVar, " did not call through to super.onStart()"));
    }

    public final void q() {
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        C1709q qVar = this.f22961c;
        if (isLoggable) {
            Objects.toString(qVar);
        }
        C1690F f9 = qVar.f23108u;
        f9.f22900F = true;
        f9.f22906L.f22946g = true;
        f9.t(4);
        if (qVar.f23076G != null) {
            qVar.f23085P.b(C0315n.ON_STOP);
        }
        qVar.f23084O.d(C0315n.ON_STOP);
        qVar.f23089a = 4;
        qVar.f23074E = false;
        qVar.L();
        if (qVar.f23074E) {
            this.f22959a.A(false);
            return;
        }
        throw new AndroidRuntimeException(j.h("Fragment ", qVar, " did not call through to super.onStop()"));
    }

    public K(C1219j1 j1Var, C1613b bVar, ClassLoader classLoader, z zVar, J j) {
        this.f22959a = j1Var;
        this.f22960b = bVar;
        C1709q a3 = zVar.a(j.f22947a);
        Bundle bundle = j.j;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        a3.V(bundle);
        a3.f23094f = j.f22948b;
        a3.f23101n = j.f22949c;
        a3.f23103p = true;
        a3.f23110w = j.f22950d;
        a3.x = j.f22951e;
        a3.f23111y = j.f22952f;
        a3.f23071B = j.f22953g;
        a3.f23100m = j.f22954h;
        a3.f23070A = j.f22955i;
        a3.f23112z = j.f22956k;
        a3.f23083N = C0316o.values()[j.f22957l];
        Bundle bundle2 = j.f22958m;
        if (bundle2 != null) {
            a3.f23090b = bundle2;
        } else {
            a3.f23090b = new Bundle();
        }
        this.f22961c = a3;
        if (Log.isLoggable("FragmentManager", 2)) {
            Objects.toString(a3);
        }
    }

    public K(C1219j1 j1Var, C1613b bVar, C1709q qVar, J j) {
        this.f22959a = j1Var;
        this.f22960b = bVar;
        this.f22961c = qVar;
        qVar.f23091c = null;
        qVar.f23092d = null;
        qVar.f23105r = 0;
        qVar.f23102o = false;
        qVar.f23099l = false;
        C1709q qVar2 = qVar.f23096h;
        qVar.f23097i = qVar2 != null ? qVar2.f23094f : null;
        qVar.f23096h = null;
        Bundle bundle = j.f22958m;
        if (bundle != null) {
            qVar.f23090b = bundle;
        } else {
            qVar.f23090b = new Bundle();
        }
    }
}
