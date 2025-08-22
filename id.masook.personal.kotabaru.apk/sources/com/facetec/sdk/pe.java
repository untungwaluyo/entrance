package com.facetec.sdk;

import android.os.Process;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class pe {

    /* renamed from: f  reason: collision with root package name */
    public static int f12456f;

    /* renamed from: i  reason: collision with root package name */
    public static int f12457i;

    /* renamed from: a  reason: collision with root package name */
    List<Proxy> f12458a = Collections.emptyList();

    /* renamed from: b  reason: collision with root package name */
    final nm f12459b;

    /* renamed from: c  reason: collision with root package name */
    final nz f12460c;

    /* renamed from: d  reason: collision with root package name */
    final no f12461d;

    /* renamed from: e  reason: collision with root package name */
    final pd f12462e;

    /* renamed from: g  reason: collision with root package name */
    int f12463g;

    /* renamed from: h  reason: collision with root package name */
    final List<ol> f12464h = new ArrayList();
    List<InetSocketAddress> j = Collections.emptyList();

    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public static int f12465a;

        /* renamed from: b  reason: collision with root package name */
        public static int f12466b;

        /* renamed from: c  reason: collision with root package name */
        final List<ol> f12467c;

        /* renamed from: d  reason: collision with root package name */
        int f12468d = 0;

        public c(List<ol> list) {
            this.f12467c = list;
        }

        public static int a() {
            int i6 = f12465a;
            int i9 = i6 % 5169715;
            f12465a = i6 + 1;
            if (i9 != 0) {
                return f12466b;
            }
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            f12466b = elapsedCpuTime;
            return elapsedCpuTime;
        }

        public final boolean d() {
            if (this.f12468d < this.f12467c.size()) {
                return true;
            }
            return false;
        }
    }

    public pe(nm nmVar, pd pdVar, no noVar, nz nzVar) {
        List<Proxy> list;
        this.f12459b = nmVar;
        this.f12462e = pdVar;
        this.f12461d = noVar;
        this.f12460c = nzVar;
        oc d9 = nmVar.d();
        Proxy proxy = nmVar.f11995b;
        if (proxy != null) {
            list = Collections.singletonList(proxy);
        } else {
            List<Proxy> select = nmVar.b().select(d9.d());
            if (select == null || select.isEmpty()) {
                list = or.e((T[]) new Proxy[]{Proxy.NO_PROXY});
            } else {
                list = or.e(select);
            }
        }
        this.f12458a = list;
        this.f12463g = 0;
    }

    public static int e() {
        int i6 = f12457i;
        int i9 = i6 % 7827415;
        f12457i = i6 + 1;
        if (i9 != 0) {
            return f12456f;
        }
        int myPid = Process.myPid();
        f12456f = myPid;
        return myPid;
    }

    public final boolean c() {
        if (d() || !this.f12464h.isEmpty()) {
            return true;
        }
        return false;
    }

    public final boolean d() {
        if (this.f12463g < this.f12458a.size()) {
            return true;
        }
        return false;
    }
}
