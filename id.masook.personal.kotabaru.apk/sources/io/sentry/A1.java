package io.sentry;

import io.sentry.exception.a;
import io.sentry.protocol.C1240c;
import io.sentry.protocol.C1241d;
import io.sentry.protocol.E;
import io.sentry.protocol.n;
import io.sentry.protocol.r;
import io.sentry.protocol.t;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.List;

public abstract class A1 {

    /* renamed from: a  reason: collision with root package name */
    public t f17963a;

    /* renamed from: b  reason: collision with root package name */
    public final C1240c f17964b;

    /* renamed from: c  reason: collision with root package name */
    public r f17965c;

    /* renamed from: d  reason: collision with root package name */
    public n f17966d;

    /* renamed from: e  reason: collision with root package name */
    public AbstractMap f17967e;

    /* renamed from: f  reason: collision with root package name */
    public String f17968f;

    /* renamed from: g  reason: collision with root package name */
    public String f17969g;

    /* renamed from: h  reason: collision with root package name */
    public String f17970h;

    /* renamed from: i  reason: collision with root package name */
    public E f17971i;
    public transient a j;

    /* renamed from: k  reason: collision with root package name */
    public String f17972k;

    /* renamed from: l  reason: collision with root package name */
    public String f17973l;

    /* renamed from: m  reason: collision with root package name */
    public List f17974m;

    /* renamed from: n  reason: collision with root package name */
    public C1241d f17975n;

    /* renamed from: o  reason: collision with root package name */
    public AbstractMap f17976o;

    public A1(t tVar) {
        this.f17964b = new C1240c();
        this.f17963a = tVar;
    }

    public final Throwable a() {
        a aVar = this.j;
        if (aVar instanceof a) {
            return aVar.f18946b;
        }
        return aVar;
    }

    public final void b(String str, String str2) {
        if (this.f17967e == null) {
            this.f17967e = new HashMap();
        }
        if (str != null) {
            if (str2 == null) {
                AbstractMap abstractMap = this.f17967e;
                if (abstractMap != null) {
                    abstractMap.remove(str);
                    return;
                }
                return;
            }
            this.f17967e.put(str, str2);
        }
    }

    public A1() {
        this(new t());
    }
}
