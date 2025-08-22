package io.sentry;

import io.sentry.util.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

public final class F {

    /* renamed from: h  reason: collision with root package name */
    public static final HashMap f18044h;

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f18045a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f18046b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public final a f18047c = new ReentrantLock();

    /* renamed from: d  reason: collision with root package name */
    public C1156a f18048d = null;

    /* renamed from: e  reason: collision with root package name */
    public C1156a f18049e = null;

    /* renamed from: f  reason: collision with root package name */
    public C1156a f18050f = null;

    /* renamed from: g  reason: collision with root package name */
    public C1216i1 f18051g = null;

    static {
        HashMap hashMap = new HashMap();
        f18044h = hashMap;
        hashMap.put("boolean", Boolean.class);
        hashMap.put("char", Character.class);
        hashMap.put("byte", Byte.class);
        hashMap.put("short", Short.class);
        hashMap.put("int", Integer.class);
        hashMap.put("long", Long.class);
        hashMap.put("float", Float.class);
        hashMap.put("double", Double.class);
    }

    public final void a() {
        C1245q a3 = this.f18047c.a();
        try {
            Iterator it = this.f18045a.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (entry.getKey() != null) {
                    if (!((String) entry.getKey()).startsWith("sentry:")) {
                    }
                }
                it.remove();
            }
            a3.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final Object b(Class cls, String str) {
        C1245q a3 = this.f18047c.a();
        try {
            Object obj = this.f18045a.get(str);
            if (cls.isInstance(obj)) {
                a3.close();
                return obj;
            }
            Class cls2 = (Class) f18044h.get(cls.getCanonicalName());
            if (obj == null || !cls.isPrimitive() || cls2 == null || !cls2.isInstance(obj)) {
                a3.close();
                return null;
            }
            a3.close();
            return obj;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void c(Object obj, String str) {
        C1245q a3 = this.f18047c.a();
        try {
            this.f18045a.put(str, obj);
            a3.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }
}
