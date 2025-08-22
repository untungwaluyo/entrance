package io.sentry.protocol;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;
import java.util.HashMap;
import java.util.List;

public final class G implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public String f19105a;

    /* renamed from: b  reason: collision with root package name */
    public String f19106b;

    /* renamed from: c  reason: collision with root package name */
    public String f19107c;

    /* renamed from: d  reason: collision with root package name */
    public String f19108d;

    /* renamed from: e  reason: collision with root package name */
    public Double f19109e;

    /* renamed from: f  reason: collision with root package name */
    public Double f19110f;

    /* renamed from: g  reason: collision with root package name */
    public Double f19111g;

    /* renamed from: h  reason: collision with root package name */
    public Double f19112h;

    /* renamed from: i  reason: collision with root package name */
    public String f19113i;
    public Double j;

    /* renamed from: k  reason: collision with root package name */
    public List f19114k;

    /* renamed from: l  reason: collision with root package name */
    public HashMap f19115l;

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        if (this.f19105a != null) {
            nVar.p("rendering_system");
            nVar.H(this.f19105a);
        }
        if (this.f19106b != null) {
            nVar.p("type");
            nVar.H(this.f19106b);
        }
        if (this.f19107c != null) {
            nVar.p("identifier");
            nVar.H(this.f19107c);
        }
        if (this.f19108d != null) {
            nVar.p("tag");
            nVar.H(this.f19108d);
        }
        if (this.f19109e != null) {
            nVar.p("width");
            nVar.G(this.f19109e);
        }
        if (this.f19110f != null) {
            nVar.p("height");
            nVar.G(this.f19110f);
        }
        if (this.f19111g != null) {
            nVar.p("x");
            nVar.G(this.f19111g);
        }
        if (this.f19112h != null) {
            nVar.p("y");
            nVar.G(this.f19112h);
        }
        if (this.f19113i != null) {
            nVar.p("visibility");
            nVar.H(this.f19113i);
        }
        if (this.j != null) {
            nVar.p("alpha");
            nVar.G(this.j);
        }
        List list = this.f19114k;
        if (list != null && !list.isEmpty()) {
            nVar.p("children");
            nVar.E(iLogger, this.f19114k);
        }
        HashMap hashMap = this.f19115l;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                h.x(this.f19115l, str, nVar, str, iLogger);
            }
        }
        nVar.f();
    }
}
