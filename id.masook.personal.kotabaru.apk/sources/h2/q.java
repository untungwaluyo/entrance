package H2;

import F2.b;
import G2.c;
import I2.C0072d;
import U3.a;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;

public final class q implements C0072d {

    /* renamed from: a  reason: collision with root package name */
    public boolean f1948a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f1949b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f1950c;

    /* renamed from: d  reason: collision with root package name */
    public Object f1951d;

    /* renamed from: e  reason: collision with root package name */
    public Object f1952e;

    /* renamed from: f  reason: collision with root package name */
    public Object f1953f;

    public q(e eVar, c cVar, C0029b bVar) {
        this.f1953f = eVar;
        this.f1951d = null;
        this.f1952e = null;
        this.f1948a = false;
        this.f1949b = cVar;
        this.f1950c = bVar;
    }

    public void a(b bVar) {
        ((e) this.f1953f).f1917n.post(new a(5, this, bVar, false));
    }

    public boolean b(Method method, Class cls) {
        StringBuilder sb = (StringBuilder) this.f1952e;
        sb.setLength(0);
        sb.append(method.getName());
        sb.append('>');
        sb.append(cls.getName());
        String sb2 = sb.toString();
        Class<?> declaringClass = method.getDeclaringClass();
        HashMap hashMap = (HashMap) this.f1951d;
        Class cls2 = (Class) hashMap.put(sb2, declaringClass);
        if (cls2 == null || cls2.isAssignableFrom(declaringClass)) {
            return true;
        }
        hashMap.put(sb2, cls2);
        return false;
    }

    public void c(b bVar) {
        o oVar = (o) ((e) this.f1953f).j.get((C0029b) this.f1950c);
        if (oVar != null) {
            oVar.p(bVar);
        }
    }

    public q() {
        this.f1949b = new ArrayList();
        this.f1950c = new HashMap();
        this.f1951d = new HashMap();
        this.f1952e = new StringBuilder(128);
    }
}
