package io.sentry.protocol;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.T1;
import io.sentry.V0;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public final class x implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public List f19270a;

    /* renamed from: b  reason: collision with root package name */
    public List f19271b;

    /* renamed from: c  reason: collision with root package name */
    public String f19272c;

    /* renamed from: d  reason: collision with root package name */
    public String f19273d;

    /* renamed from: e  reason: collision with root package name */
    public String f19274e;

    /* renamed from: f  reason: collision with root package name */
    public Integer f19275f;

    /* renamed from: g  reason: collision with root package name */
    public Integer f19276g;

    /* renamed from: h  reason: collision with root package name */
    public String f19277h;

    /* renamed from: i  reason: collision with root package name */
    public String f19278i;
    public Boolean j;

    /* renamed from: k  reason: collision with root package name */
    public String f19279k;

    /* renamed from: l  reason: collision with root package name */
    public Boolean f19280l;

    /* renamed from: m  reason: collision with root package name */
    public String f19281m;

    /* renamed from: n  reason: collision with root package name */
    public String f19282n;

    /* renamed from: o  reason: collision with root package name */
    public String f19283o;

    /* renamed from: p  reason: collision with root package name */
    public String f19284p;

    /* renamed from: q  reason: collision with root package name */
    public String f19285q;

    /* renamed from: r  reason: collision with root package name */
    public String f19286r;

    /* renamed from: s  reason: collision with root package name */
    public ConcurrentHashMap f19287s;

    /* renamed from: t  reason: collision with root package name */
    public String f19288t;

    /* renamed from: u  reason: collision with root package name */
    public T1 f19289u;

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        if (this.f19272c != null) {
            nVar.p("filename");
            nVar.H(this.f19272c);
        }
        if (this.f19273d != null) {
            nVar.p("function");
            nVar.H(this.f19273d);
        }
        if (this.f19274e != null) {
            nVar.p("module");
            nVar.H(this.f19274e);
        }
        if (this.f19275f != null) {
            nVar.p("lineno");
            nVar.G(this.f19275f);
        }
        if (this.f19276g != null) {
            nVar.p("colno");
            nVar.G(this.f19276g);
        }
        if (this.f19277h != null) {
            nVar.p("abs_path");
            nVar.H(this.f19277h);
        }
        if (this.f19278i != null) {
            nVar.p("context_line");
            nVar.H(this.f19278i);
        }
        if (this.j != null) {
            nVar.p("in_app");
            nVar.F(this.j);
        }
        if (this.f19279k != null) {
            nVar.p("package");
            nVar.H(this.f19279k);
        }
        if (this.f19280l != null) {
            nVar.p("native");
            nVar.F(this.f19280l);
        }
        if (this.f19281m != null) {
            nVar.p("platform");
            nVar.H(this.f19281m);
        }
        if (this.f19282n != null) {
            nVar.p("image_addr");
            nVar.H(this.f19282n);
        }
        if (this.f19283o != null) {
            nVar.p("symbol_addr");
            nVar.H(this.f19283o);
        }
        if (this.f19284p != null) {
            nVar.p("instruction_addr");
            nVar.H(this.f19284p);
        }
        if (this.f19285q != null) {
            nVar.p("addr_mode");
            nVar.H(this.f19285q);
        }
        if (this.f19288t != null) {
            nVar.p("raw_function");
            nVar.H(this.f19288t);
        }
        if (this.f19286r != null) {
            nVar.p("symbol");
            nVar.H(this.f19286r);
        }
        if (this.f19289u != null) {
            nVar.p("lock");
            nVar.E(iLogger, this.f19289u);
        }
        List list = this.f19270a;
        if (list != null && !list.isEmpty()) {
            nVar.p("pre_context");
            nVar.E(iLogger, this.f19270a);
        }
        List list2 = this.f19271b;
        if (list2 != null && !list2.isEmpty()) {
            nVar.p("post_context");
            nVar.E(iLogger, this.f19271b);
        }
        ConcurrentHashMap concurrentHashMap = this.f19287s;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                h.y(this.f19287s, str, nVar, str, iLogger);
            }
        }
        nVar.f();
    }
}
