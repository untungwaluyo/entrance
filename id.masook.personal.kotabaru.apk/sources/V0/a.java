package V0;

import B8.g;
import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import id.masook.personal.kotabaru.R;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

public final class a {

    /* renamed from: d  reason: collision with root package name */
    public static volatile a f5892d;

    /* renamed from: e  reason: collision with root package name */
    public static final Object f5893e = new Object();

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f5894a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final HashSet f5895b = new HashSet();

    /* renamed from: c  reason: collision with root package name */
    public final Context f5896c;

    public a(Context context) {
        this.f5896c = context.getApplicationContext();
    }

    public static a c(Context context) {
        if (f5892d == null) {
            synchronized (f5893e) {
                try {
                    if (f5892d == null) {
                        f5892d = new a(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f5892d;
    }

    public final void a(Bundle bundle) {
        HashSet hashSet;
        String string = this.f5896c.getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    hashSet = this.f5895b;
                    if (!hasNext) {
                        break;
                    }
                    String next = it.next();
                    if (string.equals(bundle.getString(next, (String) null))) {
                        Class<?> cls = Class.forName(next);
                        if (b.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    b((Class) it2.next(), hashSet2);
                }
            } catch (ClassNotFoundException e9) {
                throw new RuntimeException(e9);
            }
        }
    }

    public final Object b(Class cls, HashSet hashSet) {
        Object obj;
        if (g.k()) {
            try {
                Trace.beginSection(g.y(cls.getSimpleName()));
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (!hashSet.contains(cls)) {
            HashMap hashMap = this.f5894a;
            if (!hashMap.containsKey(cls)) {
                hashSet.add(cls);
                b bVar = (b) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                List<Class> a3 = bVar.a();
                if (!a3.isEmpty()) {
                    for (Class cls2 : a3) {
                        if (!hashMap.containsKey(cls2)) {
                            b(cls2, hashSet);
                        }
                    }
                }
                obj = bVar.b(this.f5896c);
                hashSet.remove(cls);
                hashMap.put(cls, obj);
            } else {
                obj = hashMap.get(cls);
            }
            Trace.endSection();
            return obj;
        }
        String name = cls.getName();
        throw new IllegalStateException("Cannot initialize " + name + ". Cycle detected.");
    }
}
