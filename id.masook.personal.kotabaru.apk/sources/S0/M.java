package s0;

import A6.f;
import K5.h;
import P0.e;
import Q0.a;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.lifecycle.C0311j;
import androidx.lifecycle.C0315n;
import androidx.lifecycle.C0324x;
import androidx.lifecycle.Q;
import androidx.lifecycle.Y;
import androidx.lifecycle.a0;
import androidx.lifecycle.b0;
import java.util.LinkedHashMap;
import w0.c;

public final class M implements C0311j, e, b0 {

    /* renamed from: a  reason: collision with root package name */
    public final C1709q f22973a;

    /* renamed from: b  reason: collision with root package name */
    public final a0 f22974b;

    /* renamed from: c  reason: collision with root package name */
    public C0324x f22975c = null;

    /* renamed from: d  reason: collision with root package name */
    public h f22976d = null;

    public M(C1709q qVar, a0 a0Var) {
        this.f22973a = qVar;
        this.f22974b = a0Var;
    }

    public final h a() {
        c();
        return (h) this.f22976d.f3556c;
    }

    public final void b(C0315n nVar) {
        this.f22975c.d(nVar);
    }

    public final void c() {
        if (this.f22975c == null) {
            this.f22975c = new C0324x(this);
            a aVar = new a(this, new f(this, 12));
            this.f22976d = new h(aVar, 15);
            aVar.a();
            Q.d(this);
        }
    }

    public final c e() {
        Application application;
        C1709q qVar = this.f22973a;
        Context applicationContext = qVar.R().getApplicationContext();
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
        c cVar = new c(0);
        LinkedHashMap linkedHashMap = cVar.f23803a;
        if (application != null) {
            linkedHashMap.put(Y.f7611e, application);
        }
        linkedHashMap.put(Q.f7589a, this);
        linkedHashMap.put(Q.f7590b, this);
        Bundle bundle = qVar.f23095g;
        if (bundle != null) {
            linkedHashMap.put(Q.f7591c, bundle);
        }
        return cVar;
    }

    public final a0 f() {
        c();
        return this.f22974b;
    }

    public final C0324x h() {
        c();
        return this.f22975c;
    }
}
