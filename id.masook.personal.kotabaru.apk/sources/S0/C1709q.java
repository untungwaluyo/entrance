package s0;

import A6.f;
import K5.h;
import P0.e;
import Q0.a;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.C;
import androidx.lifecycle.C0311j;
import androidx.lifecycle.C0316o;
import androidx.lifecycle.C0322v;
import androidx.lifecycle.C0324x;
import androidx.lifecycle.F;
import androidx.lifecycle.P;
import androidx.lifecycle.Q;
import androidx.lifecycle.Y;
import androidx.lifecycle.a0;
import androidx.lifecycle.b0;
import id.masook.personal.kotabaru.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.d;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;
import q4.C1613b;
import t0.C1736a;
import t0.C1738c;
import t0.C1739d;
import w0.C1808a;
import w0.c;
import y0.C1863a;

/* renamed from: s0.q  reason: case insensitive filesystem */
public abstract class C1709q implements ComponentCallbacks, View.OnCreateContextMenuListener, C0322v, b0, C0311j, e {

    /* renamed from: U  reason: collision with root package name */
    public static final Object f23069U = new Object();

    /* renamed from: A  reason: collision with root package name */
    public boolean f23070A;

    /* renamed from: B  reason: collision with root package name */
    public boolean f23071B;

    /* renamed from: C  reason: collision with root package name */
    public boolean f23072C;

    /* renamed from: D  reason: collision with root package name */
    public boolean f23073D = true;

    /* renamed from: E  reason: collision with root package name */
    public boolean f23074E;

    /* renamed from: F  reason: collision with root package name */
    public ViewGroup f23075F;

    /* renamed from: G  reason: collision with root package name */
    public View f23076G;

    /* renamed from: H  reason: collision with root package name */
    public boolean f23077H;

    /* renamed from: I  reason: collision with root package name */
    public boolean f23078I = true;

    /* renamed from: J  reason: collision with root package name */
    public C1708p f23079J;

    /* renamed from: K  reason: collision with root package name */
    public boolean f23080K;

    /* renamed from: L  reason: collision with root package name */
    public boolean f23081L;

    /* renamed from: M  reason: collision with root package name */
    public String f23082M;

    /* renamed from: N  reason: collision with root package name */
    public C0316o f23083N = C0316o.f7630e;

    /* renamed from: O  reason: collision with root package name */
    public C0324x f23084O;

    /* renamed from: P  reason: collision with root package name */
    public M f23085P;
    public final F Q = new C();

    /* renamed from: R  reason: collision with root package name */
    public h f23086R;

    /* renamed from: S  reason: collision with root package name */
    public final ArrayList f23087S;

    /* renamed from: T  reason: collision with root package name */
    public final C1706n f23088T;

    /* renamed from: a  reason: collision with root package name */
    public int f23089a = -1;

    /* renamed from: b  reason: collision with root package name */
    public Bundle f23090b;

    /* renamed from: c  reason: collision with root package name */
    public SparseArray f23091c;

    /* renamed from: d  reason: collision with root package name */
    public Bundle f23092d;

    /* renamed from: e  reason: collision with root package name */
    public Boolean f23093e;

    /* renamed from: f  reason: collision with root package name */
    public String f23094f = UUID.randomUUID().toString();

    /* renamed from: g  reason: collision with root package name */
    public Bundle f23095g;

    /* renamed from: h  reason: collision with root package name */
    public C1709q f23096h;

    /* renamed from: i  reason: collision with root package name */
    public String f23097i = null;
    public int j;

    /* renamed from: k  reason: collision with root package name */
    public Boolean f23098k = null;

    /* renamed from: l  reason: collision with root package name */
    public boolean f23099l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f23100m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f23101n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f23102o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f23103p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f23104q;

    /* renamed from: r  reason: collision with root package name */
    public int f23105r;

    /* renamed from: s  reason: collision with root package name */
    public C1689E f23106s;

    /* renamed from: t  reason: collision with root package name */
    public s f23107t;

    /* renamed from: u  reason: collision with root package name */
    public C1690F f23108u = new C1689E();

    /* renamed from: v  reason: collision with root package name */
    public C1709q f23109v;

    /* renamed from: w  reason: collision with root package name */
    public int f23110w;
    public int x;

    /* renamed from: y  reason: collision with root package name */
    public String f23111y;

    /* renamed from: z  reason: collision with root package name */
    public boolean f23112z;

    /* JADX WARNING: type inference failed for: r0v4, types: [s0.F, s0.E] */
    /* JADX WARNING: type inference failed for: r0v7, types: [androidx.lifecycle.F, androidx.lifecycle.C] */
    public C1709q() {
        new AtomicInteger();
        this.f23087S = new ArrayList();
        this.f23088T = new C1706n(this);
        t();
    }

    public void A(FragmentActivity fragmentActivity) {
        FragmentActivity fragmentActivity2;
        this.f23074E = true;
        s sVar = this.f23107t;
        if (sVar == null) {
            fragmentActivity2 = null;
        } else {
            fragmentActivity2 = sVar.f23115a;
        }
        if (fragmentActivity2 != null) {
            this.f23074E = true;
        }
    }

    public void B(Bundle bundle) {
        this.f23074E = true;
        T(bundle);
        C1690F f9 = this.f23108u;
        if (f9.f22925s < 1) {
            f9.f22899E = false;
            f9.f22900F = false;
            f9.f22906L.f22946g = false;
            f9.t(1);
        }
    }

    public View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return null;
    }

    public void D() {
        this.f23074E = true;
    }

    public void E() {
        this.f23074E = true;
    }

    public void F() {
        this.f23074E = true;
    }

    public LayoutInflater G(Bundle bundle) {
        s sVar = this.f23107t;
        if (sVar != null) {
            FragmentActivity fragmentActivity = sVar.f23119e;
            LayoutInflater cloneInContext = fragmentActivity.getLayoutInflater().cloneInContext(fragmentActivity);
            cloneInContext.setFactory2(this.f23108u.f22913f);
            return cloneInContext;
        }
        throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
    }

    public void H() {
        this.f23074E = true;
    }

    public void I() {
        this.f23074E = true;
    }

    public void K() {
        this.f23074E = true;
    }

    public void L() {
        this.f23074E = true;
    }

    public void N(Bundle bundle) {
        this.f23074E = true;
    }

    public void O(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f23108u.M();
        this.f23104q = true;
        this.f23085P = new M(this, f());
        View C2 = C(layoutInflater, viewGroup);
        this.f23076G = C2;
        if (C2 != null) {
            this.f23085P.c();
            View view = this.f23076G;
            M m4 = this.f23085P;
            k.f(view, "<this>");
            view.setTag(R.id.view_tree_lifecycle_owner, m4);
            View view2 = this.f23076G;
            M m9 = this.f23085P;
            k.f(view2, "<this>");
            view2.setTag(R.id.view_tree_view_model_store_owner, m9);
            View view3 = this.f23076G;
            M m10 = this.f23085P;
            k.f(view3, "<this>");
            view3.setTag(R.id.view_tree_saved_state_registry_owner, m10);
            this.Q.k(this.f23085P);
        } else if (this.f23085P.f22975c == null) {
            this.f23085P = null;
        } else {
            throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
        }
    }

    public final FragmentActivity P() {
        FragmentActivity l5 = l();
        if (l5 != null) {
            return l5;
        }
        throw new IllegalStateException(j.h("Fragment ", this, " not attached to an activity."));
    }

    public final Bundle Q() {
        Bundle bundle = this.f23095g;
        if (bundle != null) {
            return bundle;
        }
        throw new IllegalStateException(j.h("Fragment ", this, " does not have any arguments."));
    }

    public final Context R() {
        Context n5 = n();
        if (n5 != null) {
            return n5;
        }
        throw new IllegalStateException(j.h("Fragment ", this, " not attached to a context."));
    }

    public final View S() {
        View view = this.f23076G;
        if (view != null) {
            return view;
        }
        throw new IllegalStateException(j.h("Fragment ", this, " did not return a View from onCreateView() or this was called before onCreateView()."));
    }

    public final void T(Bundle bundle) {
        Parcelable parcelable;
        if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
            this.f23108u.S(parcelable);
            C1690F f9 = this.f23108u;
            f9.f22899E = false;
            f9.f22900F = false;
            f9.f22906L.f22946g = false;
            f9.t(1);
        }
    }

    public final void U(int i6, int i9, int i10, int i11) {
        if (this.f23079J != null || i6 != 0 || i9 != 0 || i10 != 0 || i11 != 0) {
            k().f23060b = i6;
            k().f23061c = i9;
            k().f23062d = i10;
            k().f23063e = i11;
        }
    }

    public final void V(Bundle bundle) {
        C1689E e9 = this.f23106s;
        if (e9 == null || (!e9.f22899E && !e9.f22900F)) {
            this.f23095g = bundle;
            return;
        }
        throw new IllegalStateException("Fragment already added and state has been saved");
    }

    public final void W(boolean z9) {
        if (this.f23073D != z9) {
            this.f23073D = z9;
            if (this.f23072C && v() && !w()) {
                this.f23107t.f23119e.invalidateOptionsMenu();
            }
        }
    }

    public final void X(boolean z9) {
        C1738c cVar = C1739d.f23340a;
        C1739d.b(new C1736a(this, "Attempting to set user visible hint to " + z9 + " for fragment " + this));
        C1739d.a(this).getClass();
        boolean z10 = false;
        if (!this.f23078I && z9 && this.f23089a < 5 && this.f23106s != null && v() && this.f23081L) {
            C1689E e9 = this.f23106s;
            K f9 = e9.f(this);
            C1709q qVar = f9.f22961c;
            if (qVar.f23077H) {
                if (e9.f22909b) {
                    e9.f22902H = true;
                } else {
                    qVar.f23077H = false;
                    f9.k();
                }
            }
        }
        this.f23078I = z9;
        if (this.f23089a < 5 && !z9) {
            z10 = true;
        }
        this.f23077H = z10;
        if (this.f23090b != null) {
            this.f23093e = Boolean.valueOf(z9);
        }
    }

    public final void Y(Intent intent) {
        s sVar = this.f23107t;
        if (sVar != null) {
            K.e.o(sVar.f23116b, intent, (Bundle) null);
            return;
        }
        throw new IllegalStateException(j.h("Fragment ", this, " not attached to Activity"));
    }

    public final h a() {
        return (h) this.f23086R.f3556c;
    }

    public final c e() {
        Application application;
        Context applicationContext = R().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            } else if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            } else {
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
        }
        if (application == null && Log.isLoggable("FragmentManager", 3)) {
            Objects.toString(R().getApplicationContext());
        }
        c cVar = new c(0);
        LinkedHashMap linkedHashMap = cVar.f23803a;
        if (application != null) {
            linkedHashMap.put(Y.f7611e, application);
        }
        linkedHashMap.put(Q.f7589a, this);
        linkedHashMap.put(Q.f7590b, this);
        Bundle bundle = this.f23095g;
        if (bundle != null) {
            linkedHashMap.put(Q.f7591c, bundle);
        }
        return cVar;
    }

    public final a0 f() {
        if (this.f23106s == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        } else if (o() != 1) {
            HashMap hashMap = this.f23106s.f22906L.f22943d;
            a0 a0Var = (a0) hashMap.get(this.f23094f);
            if (a0Var != null) {
                return a0Var;
            }
            a0 a0Var2 = new a0();
            hashMap.put(this.f23094f, a0Var2);
            return a0Var2;
        } else {
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
    }

    public Activity g() {
        return l();
    }

    public final C0324x h() {
        return this.f23084O;
    }

    public u i() {
        return new C1707o(this);
    }

    public void j(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        boolean z9;
        int i6;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        String str2;
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.f23110w));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.x));
        printWriter.print(" mTag=");
        printWriter.println(this.f23111y);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.f23089a);
        printWriter.print(" mWho=");
        printWriter.print(this.f23094f);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.f23105r);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.f23099l);
        printWriter.print(" mRemoving=");
        printWriter.print(this.f23100m);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.f23101n);
        printWriter.print(" mInLayout=");
        printWriter.println(this.f23102o);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.f23112z);
        printWriter.print(" mDetached=");
        printWriter.print(this.f23070A);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.f23073D);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.f23072C);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.f23071B);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.f23078I);
        if (this.f23106s != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.f23106s);
        }
        if (this.f23107t != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.f23107t);
        }
        if (this.f23109v != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.f23109v);
        }
        if (this.f23095g != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.f23095g);
        }
        if (this.f23090b != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.f23090b);
        }
        if (this.f23091c != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.f23091c);
        }
        if (this.f23092d != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.f23092d);
        }
        C1709q qVar = this.f23096h;
        if (qVar == null) {
            C1689E e9 = this.f23106s;
            if (e9 == null || (str2 = this.f23097i) == null) {
                qVar = null;
            } else {
                qVar = e9.f22910c.f(str2);
            }
        }
        if (qVar != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(qVar);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.j);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        C1708p pVar = this.f23079J;
        if (pVar == null) {
            z9 = false;
        } else {
            z9 = pVar.f23059a;
        }
        printWriter.println(z9);
        C1708p pVar2 = this.f23079J;
        if (pVar2 == null) {
            i6 = 0;
        } else {
            i6 = pVar2.f23060b;
        }
        if (i6 != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            C1708p pVar3 = this.f23079J;
            if (pVar3 == null) {
                i15 = 0;
            } else {
                i15 = pVar3.f23060b;
            }
            printWriter.println(i15);
        }
        C1708p pVar4 = this.f23079J;
        if (pVar4 == null) {
            i9 = 0;
        } else {
            i9 = pVar4.f23061c;
        }
        if (i9 != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            C1708p pVar5 = this.f23079J;
            if (pVar5 == null) {
                i14 = 0;
            } else {
                i14 = pVar5.f23061c;
            }
            printWriter.println(i14);
        }
        C1708p pVar6 = this.f23079J;
        if (pVar6 == null) {
            i10 = 0;
        } else {
            i10 = pVar6.f23062d;
        }
        if (i10 != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            C1708p pVar7 = this.f23079J;
            if (pVar7 == null) {
                i13 = 0;
            } else {
                i13 = pVar7.f23062d;
            }
            printWriter.println(i13);
        }
        C1708p pVar8 = this.f23079J;
        if (pVar8 == null) {
            i11 = 0;
        } else {
            i11 = pVar8.f23063e;
        }
        if (i11 != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            C1708p pVar9 = this.f23079J;
            if (pVar9 == null) {
                i12 = 0;
            } else {
                i12 = pVar9.f23063e;
            }
            printWriter.println(i12);
        }
        if (this.f23075F != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.f23075F);
        }
        if (this.f23076G != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.f23076G);
        }
        if (n() != null) {
            a0 f9 = f();
            P p5 = C1863a.f24366c;
            k.f(f9, "store");
            C1808a aVar = C1808a.f23802b;
            k.f(aVar, "defaultCreationExtras");
            C1613b bVar = new C1613b(f9, p5, aVar);
            d a3 = u.a(C1863a.class);
            String c9 = a3.c();
            if (c9 != null) {
                u.j jVar = ((C1863a) bVar.m(a3, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(c9))).f24367b;
                if (jVar.f23411c > 0) {
                    printWriter.print(str);
                    printWriter.println("Loaders:");
                    if (jVar.f23411c > 0) {
                        if (jVar.f23410b[0] == null) {
                            printWriter.print(str);
                            printWriter.print("  #");
                            printWriter.print(jVar.f23409a[0]);
                            printWriter.print(": ");
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
            } else {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
        }
        printWriter.print(str);
        printWriter.println("Child " + this.f23108u + ":");
        this.f23108u.v(j.f(str, "  "), fileDescriptor, printWriter, strArr);
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, s0.p] */
    public final C1708p k() {
        if (this.f23079J == null) {
            ? obj = new Object();
            Object obj2 = f23069U;
            obj.f23065g = obj2;
            obj.f23066h = obj2;
            obj.f23067i = obj2;
            obj.j = 1.0f;
            obj.f23068k = null;
            this.f23079J = obj;
        }
        return this.f23079J;
    }

    public final FragmentActivity l() {
        s sVar = this.f23107t;
        if (sVar == null) {
            return null;
        }
        return sVar.f23115a;
    }

    public final C1689E m() {
        if (this.f23107t != null) {
            return this.f23108u;
        }
        throw new IllegalStateException(j.h("Fragment ", this, " has not been attached yet."));
    }

    public final Context n() {
        s sVar = this.f23107t;
        if (sVar == null) {
            return null;
        }
        return sVar.f23116b;
    }

    public final int o() {
        C0316o oVar = this.f23083N;
        if (oVar == C0316o.f7627b || this.f23109v == null) {
            return oVar.ordinal();
        }
        return Math.min(oVar.ordinal(), this.f23109v.o());
    }

    public final void onConfigurationChanged(Configuration configuration) {
        this.f23074E = true;
    }

    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        P().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    public final void onLowMemory() {
        this.f23074E = true;
    }

    public final C1689E p() {
        C1689E e9 = this.f23106s;
        if (e9 != null) {
            return e9;
        }
        throw new IllegalStateException(j.h("Fragment ", this, " not associated with a fragment manager."));
    }

    public final Resources q() {
        return R().getResources();
    }

    public final String r(int i6) {
        return q().getString(i6);
    }

    public final M s() {
        M m4 = this.f23085P;
        if (m4 != null) {
            return m4;
        }
        throw new IllegalStateException("Can't access the Fragment View's LifecycleOwner when getView() is null i.e., before onCreateView() or after onDestroyView()");
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [s0.B, java.lang.Object] */
    public final void startActivityForResult(Intent intent, int i6) {
        if (this.f23107t != null) {
            C1689E p5 = p();
            if (p5.f22931z != null) {
                String str = this.f23094f;
                ? obj = new Object();
                obj.f22891a = str;
                obj.f22892b = i6;
                p5.f22897C.addLast(obj);
                p5.f22931z.V(intent);
                return;
            }
            s sVar = p5.f22926t;
            if (i6 == -1) {
                K.e.o(sVar.f23116b, intent, (Bundle) null);
            } else {
                sVar.getClass();
                throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
            }
        } else {
            throw new IllegalStateException(j.h("Fragment ", this, " not attached to Activity"));
        }
    }

    public final void t() {
        this.f23084O = new C0324x(this);
        this.f23086R = new h(new a(this, new f(this, 12)), 15);
        ArrayList arrayList = this.f23087S;
        C1706n nVar = this.f23088T;
        if (arrayList.contains(nVar)) {
            return;
        }
        if (this.f23089a >= 0) {
            C1709q qVar = nVar.f23057a;
            ((a) qVar.f23086R.f3555b).a();
            Q.d(qVar);
            return;
        }
        arrayList.add(nVar);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.f23094f);
        if (this.f23110w != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f23110w));
        }
        if (this.f23111y != null) {
            sb.append(" tag=");
            sb.append(this.f23111y);
        }
        sb.append(")");
        return sb.toString();
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [s0.F, s0.E] */
    public final void u() {
        t();
        this.f23082M = this.f23094f;
        this.f23094f = UUID.randomUUID().toString();
        this.f23099l = false;
        this.f23100m = false;
        this.f23101n = false;
        this.f23102o = false;
        this.f23103p = false;
        this.f23105r = 0;
        this.f23106s = null;
        this.f23108u = new C1689E();
        this.f23107t = null;
        this.f23110w = 0;
        this.x = 0;
        this.f23111y = null;
        this.f23112z = false;
        this.f23070A = false;
    }

    public final boolean v() {
        if (this.f23107t == null || !this.f23099l) {
            return false;
        }
        return true;
    }

    public final boolean w() {
        boolean z9;
        if (!this.f23112z) {
            C1689E e9 = this.f23106s;
            if (e9 == null) {
                return false;
            }
            C1709q qVar = this.f23109v;
            e9.getClass();
            if (qVar == null) {
                z9 = false;
            } else {
                z9 = qVar.w();
            }
            if (z9) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final boolean x() {
        if (this.f23105r > 0) {
            return true;
        }
        return false;
    }

    public void y() {
        this.f23074E = true;
    }

    public void z(int i6, int i9, Intent intent) {
        if (Log.isLoggable("FragmentManager", 2)) {
            toString();
            Objects.toString(intent);
        }
    }

    public void J(Bundle bundle) {
    }

    public void M(View view, Bundle bundle) {
    }
}
