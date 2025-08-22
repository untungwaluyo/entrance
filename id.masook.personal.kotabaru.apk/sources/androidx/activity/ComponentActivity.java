package androidx.activity;

import A6.f;
import C.c;
import H7.j;
import I.J;
import I.K;
import I.L;
import I.q;
import K.g;
import P0.b;
import P0.e;
import Q0.a;
import V.C0200j;
import android.app.Application;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.C0311j;
import androidx.lifecycle.C0316o;
import androidx.lifecycle.C0324x;
import androidx.lifecycle.M;
import androidx.lifecycle.Q;
import androidx.lifecycle.Y;
import androidx.lifecycle.a0;
import androidx.lifecycle.b0;
import d.d;
import d.i;
import d.k;
import d.m;
import d.r;
import d.y;
import d.z;
import e.C0859a;
import f.h;
import g.C0970a;
import id.masook.personal.kotabaru.R;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;

public class ComponentActivity extends androidx.core.app.ComponentActivity implements b0, C0311j, e, z, h, g, K.h, J, K, C0200j {

    /* renamed from: s  reason: collision with root package name */
    public static final /* synthetic */ int f6824s = 0;

    /* renamed from: b  reason: collision with root package name */
    public final F2.h f6825b = new F2.h();

    /* renamed from: c  reason: collision with root package name */
    public final c f6826c = new c((Runnable) new d.c(this, 0));

    /* renamed from: d  reason: collision with root package name */
    public final K5.h f6827d;

    /* renamed from: e  reason: collision with root package name */
    public a0 f6828e;

    /* renamed from: f  reason: collision with root package name */
    public final i f6829f;

    /* renamed from: g  reason: collision with root package name */
    public final j f6830g;

    /* renamed from: h  reason: collision with root package name */
    public final AtomicInteger f6831h;

    /* renamed from: i  reason: collision with root package name */
    public final d.j f6832i;
    public final CopyOnWriteArrayList j;

    /* renamed from: k  reason: collision with root package name */
    public final CopyOnWriteArrayList f6833k;

    /* renamed from: l  reason: collision with root package name */
    public final CopyOnWriteArrayList f6834l;

    /* renamed from: m  reason: collision with root package name */
    public final CopyOnWriteArrayList f6835m;

    /* renamed from: n  reason: collision with root package name */
    public final CopyOnWriteArrayList f6836n;

    /* renamed from: o  reason: collision with root package name */
    public final CopyOnWriteArrayList f6837o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f6838p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f6839q;

    /* renamed from: r  reason: collision with root package name */
    public final j f6840r;

    public ComponentActivity() {
        a aVar = new a(this, new f(this, 12));
        K5.h hVar = new K5.h(aVar, 15);
        this.f6827d = hVar;
        this.f6829f = new i(this);
        this.f6830g = new j(new k(this, 2));
        this.f6831h = new AtomicInteger();
        this.f6832i = new d.j(this);
        this.j = new CopyOnWriteArrayList();
        this.f6833k = new CopyOnWriteArrayList();
        this.f6834l = new CopyOnWriteArrayList();
        this.f6835m = new CopyOnWriteArrayList();
        this.f6836n = new CopyOnWriteArrayList();
        this.f6837o = new CopyOnWriteArrayList();
        C0324x xVar = this.f7199a;
        if (xVar != null) {
            xVar.a(new d(this, 0));
            this.f7199a.a(new d(this, 1));
            this.f7199a.a(new b(this, 3));
            aVar.a();
            Q.d(this);
            if (Build.VERSION.SDK_INT <= 23) {
                this.f7199a.a(new r(this));
            }
            ((K5.h) hVar.f3556c).F("android:support:activity-result", new d.e(this, 0));
            j(new d.f(this, 0));
            new j(new k(this, 0));
            this.f6840r = new j(new k(this, 3));
            return;
        }
        throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
    }

    public final K5.h a() {
        return (K5.h) this.f6827d.f3556c;
    }

    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        l();
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.k.e(decorView, "window.decorView");
        this.f6829f.a(decorView);
        super.addContentView(view, layoutParams);
    }

    public final w0.c e() {
        Bundle bundle;
        w0.c cVar = new w0.c(0);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = cVar.f23803a;
        if (application != null) {
            io.sentry.hints.i iVar = Y.f7611e;
            Application application2 = getApplication();
            kotlin.jvm.internal.k.e(application2, "application");
            linkedHashMap.put(iVar, application2);
        }
        linkedHashMap.put(Q.f7589a, this);
        linkedHashMap.put(Q.f7590b, this);
        Intent intent = getIntent();
        if (intent != null) {
            bundle = intent.getExtras();
        } else {
            bundle = null;
        }
        if (bundle != null) {
            linkedHashMap.put(Q.f7591c, bundle);
        }
        return cVar;
    }

    public final a0 f() {
        if (getApplication() != null) {
            if (this.f6828e == null) {
                d.h hVar = (d.h) getLastNonConfigurationInstance();
                if (hVar != null) {
                    this.f6828e = hVar.f15482a;
                }
                if (this.f6828e == null) {
                    this.f6828e = new a0();
                }
            }
            a0 a0Var = this.f6828e;
            kotlin.jvm.internal.k.c(a0Var);
            return a0Var;
        }
        throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
    }

    public final C0324x h() {
        return this.f7199a;
    }

    public final void i(U.a aVar) {
        kotlin.jvm.internal.k.f(aVar, "listener");
        this.j.add(aVar);
    }

    public final void j(C0859a aVar) {
        F2.h hVar = this.f6825b;
        hVar.getClass();
        ComponentActivity componentActivity = (ComponentActivity) hVar.f1152b;
        if (componentActivity != null) {
            aVar.a(componentActivity);
        }
        ((CopyOnWriteArraySet) hVar.f1151a).add(aVar);
    }

    public final y k() {
        return (y) this.f6840r.getValue();
    }

    public final void l() {
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.k.e(decorView, "window.decorView");
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        kotlin.jvm.internal.k.e(decorView2, "window.decorView");
        decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        kotlin.jvm.internal.k.e(decorView3, "window.decorView");
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        kotlin.jvm.internal.k.e(decorView4, "window.decorView");
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        kotlin.jvm.internal.k.e(decorView5, "window.decorView");
        decorView5.setTag(R.id.report_drawn, this);
    }

    public final f.g m(C0970a aVar, f.b bVar) {
        d.j jVar = this.f6832i;
        kotlin.jvm.internal.k.f(jVar, "registry");
        String str = "activity_rq#" + this.f6831h.getAndIncrement();
        kotlin.jvm.internal.k.f(str, "key");
        C0324x xVar = this.f7199a;
        if (xVar.f7642d.compareTo(C0316o.f7629d) < 0) {
            jVar.d(str);
            LinkedHashMap linkedHashMap = jVar.f15489c;
            f.e eVar = (f.e) linkedHashMap.get(str);
            if (eVar == null) {
                eVar = new f.e(xVar);
            }
            f.c cVar = new f.c(jVar, str, bVar, aVar);
            eVar.f15922a.a(cVar);
            eVar.f15923b.add(cVar);
            linkedHashMap.put(str, eVar);
            return new f.g(jVar, str, aVar, 0);
        }
        throw new IllegalStateException(("LifecycleOwner " + this + " is attempting to register while current state is " + xVar.f7642d + ". LifecycleOwners must call register before they are STARTED.").toString());
    }

    public void onActivityResult(int i6, int i9, Intent intent) {
        if (!this.f6832i.a(i6, i9, intent)) {
            super.onActivityResult(i6, i9, intent);
        }
    }

    public void onBackPressed() {
        k().c();
    }

    public void onConfigurationChanged(Configuration configuration) {
        kotlin.jvm.internal.k.f(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        Iterator it = this.j.iterator();
        while (it.hasNext()) {
            ((U.a) it.next()).a(configuration);
        }
    }

    public void onCreate(Bundle bundle) {
        this.f6827d.A(bundle);
        F2.h hVar = this.f6825b;
        hVar.getClass();
        hVar.f1152b = this;
        Iterator it = ((CopyOnWriteArraySet) hVar.f1151a).iterator();
        while (it.hasNext()) {
            ((C0859a) it.next()).a(this);
        }
        super.onCreate(bundle);
        int i6 = M.f7572b;
        androidx.lifecycle.K.b(this);
    }

    public final boolean onCreatePanelMenu(int i6, Menu menu) {
        kotlin.jvm.internal.k.f(menu, "menu");
        if (i6 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i6, menu);
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.f6826c.f464c).iterator();
        while (it.hasNext()) {
            ((s0.y) it.next()).f23130a.j();
        }
        return true;
    }

    public boolean onMenuItemSelected(int i6, MenuItem menuItem) {
        kotlin.jvm.internal.k.f(menuItem, "item");
        boolean z9 = true;
        if (super.onMenuItemSelected(i6, menuItem)) {
            return true;
        }
        if (i6 != 0) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) this.f6826c.f464c).iterator();
        while (true) {
            if (it.hasNext()) {
                if (((s0.y) it.next()).f23130a.o()) {
                    break;
                }
            } else {
                z9 = false;
                break;
            }
        }
        return z9;
    }

    public final void onMultiWindowModeChanged(boolean z9) {
        if (!this.f6838p) {
            Iterator it = this.f6835m.iterator();
            while (it.hasNext()) {
                ((U.a) it.next()).a(new q(z9));
            }
        }
    }

    public final void onNewIntent(Intent intent) {
        kotlin.jvm.internal.k.f(intent, "intent");
        super.onNewIntent(intent);
        Iterator it = this.f6834l.iterator();
        while (it.hasNext()) {
            ((U.a) it.next()).a(intent);
        }
    }

    public void onPanelClosed(int i6, Menu menu) {
        kotlin.jvm.internal.k.f(menu, "menu");
        Iterator it = ((CopyOnWriteArrayList) this.f6826c.f464c).iterator();
        while (it.hasNext()) {
            ((s0.y) it.next()).f23130a.p();
        }
        super.onPanelClosed(i6, menu);
    }

    public final void onPictureInPictureModeChanged(boolean z9) {
        if (!this.f6839q) {
            Iterator it = this.f6836n.iterator();
            while (it.hasNext()) {
                ((U.a) it.next()).a(new L(z9));
            }
        }
    }

    public final boolean onPreparePanel(int i6, View view, Menu menu) {
        kotlin.jvm.internal.k.f(menu, "menu");
        if (i6 != 0) {
            return true;
        }
        super.onPreparePanel(i6, view, menu);
        Iterator it = ((CopyOnWriteArrayList) this.f6826c.f464c).iterator();
        while (it.hasNext()) {
            ((s0.y) it.next()).f23130a.s();
        }
        return true;
    }

    public void onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        kotlin.jvm.internal.k.f(strArr, "permissions");
        kotlin.jvm.internal.k.f(iArr, "grantResults");
        if (!this.f6832i.a(i6, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr)) && Build.VERSION.SDK_INT >= 23) {
            super.onRequestPermissionsResult(i6, strArr, iArr);
        }
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, d.h] */
    public final Object onRetainNonConfigurationInstance() {
        d.h hVar;
        a0 a0Var = this.f6828e;
        if (a0Var == null && (hVar = (d.h) getLastNonConfigurationInstance()) != null) {
            a0Var = hVar.f15482a;
        }
        if (a0Var == null) {
            return null;
        }
        ? obj = new Object();
        obj.f15482a = a0Var;
        return obj;
    }

    public final void onSaveInstanceState(Bundle bundle) {
        kotlin.jvm.internal.k.f(bundle, "outState");
        C0324x xVar = this.f7199a;
        if (xVar instanceof C0324x) {
            kotlin.jvm.internal.k.d(xVar, "null cannot be cast to non-null type androidx.lifecycle.LifecycleRegistry");
            xVar.g();
        }
        super.onSaveInstanceState(bundle);
        this.f6827d.B(bundle);
    }

    public final void onTrimMemory(int i6) {
        super.onTrimMemory(i6);
        Iterator it = this.f6833k.iterator();
        while (it.hasNext()) {
            ((U.a) it.next()).a(Integer.valueOf(i6));
        }
    }

    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator it = this.f6837o.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    public final void reportFullyDrawn() {
        try {
            if (B8.g.k()) {
                Trace.beginSection(B8.g.y("reportFullyDrawn() for ComponentActivity"));
            }
            super.reportFullyDrawn();
            m mVar = (m) this.f6830g.getValue();
            synchronized (mVar.f15501b) {
                mVar.f15502c = true;
                Iterator it = mVar.f15503d.iterator();
                while (it.hasNext()) {
                    ((V7.a) it.next()).invoke();
                }
                mVar.f15503d.clear();
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public void setContentView(int i6) {
        l();
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.k.e(decorView, "window.decorView");
        this.f6829f.a(decorView);
        super.setContentView(i6);
    }

    public final void startActivityForResult(Intent intent, int i6) {
        kotlin.jvm.internal.k.f(intent, "intent");
        super.startActivityForResult(intent, i6);
    }

    public final void startIntentSenderForResult(IntentSender intentSender, int i6, Intent intent, int i9, int i10, int i11) {
        kotlin.jvm.internal.k.f(intentSender, "intent");
        super.startIntentSenderForResult(intentSender, i6, intent, i9, i10, i11);
    }

    public final void startActivityForResult(Intent intent, int i6, Bundle bundle) {
        kotlin.jvm.internal.k.f(intent, "intent");
        super.startActivityForResult(intent, i6, bundle);
    }

    public final void startIntentSenderForResult(IntentSender intentSender, int i6, Intent intent, int i9, int i10, int i11, Bundle bundle) {
        kotlin.jvm.internal.k.f(intentSender, "intent");
        super.startIntentSenderForResult(intentSender, i6, intent, i9, i10, i11, bundle);
    }

    /* JADX INFO: finally extract failed */
    public final void onMultiWindowModeChanged(boolean z9, Configuration configuration) {
        kotlin.jvm.internal.k.f(configuration, "newConfig");
        this.f6838p = true;
        try {
            super.onMultiWindowModeChanged(z9, configuration);
            this.f6838p = false;
            Iterator it = this.f6835m.iterator();
            while (it.hasNext()) {
                ((U.a) it.next()).a(new q(z9));
            }
        } catch (Throwable th) {
            this.f6838p = false;
            throw th;
        }
    }

    /* JADX INFO: finally extract failed */
    public final void onPictureInPictureModeChanged(boolean z9, Configuration configuration) {
        kotlin.jvm.internal.k.f(configuration, "newConfig");
        this.f6839q = true;
        try {
            super.onPictureInPictureModeChanged(z9, configuration);
            this.f6839q = false;
            Iterator it = this.f6836n.iterator();
            while (it.hasNext()) {
                ((U.a) it.next()).a(new L(z9));
            }
        } catch (Throwable th) {
            this.f6839q = false;
            throw th;
        }
    }

    public void setContentView(View view) {
        l();
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.k.e(decorView, "window.decorView");
        this.f6829f.a(decorView);
        super.setContentView(view);
    }

    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        l();
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.k.e(decorView, "window.decorView");
        this.f6829f.a(decorView);
        super.setContentView(view, layoutParams);
    }
}
