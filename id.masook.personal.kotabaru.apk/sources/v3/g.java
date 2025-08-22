package V3;

import B4.b;
import G4.a;
import H2.C0031d;
import I2.C0083o;
import I2.D;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.Trace;
import android.util.Base64;
import b4.C0406b;
import b4.l;
import c4.C0458k;
import com.bumptech.glide.d;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.provider.FirebaseInitProvider;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import u.e;
import u.i;
import z4.c;

public final class g {

    /* renamed from: k  reason: collision with root package name */
    public static final Object f5975k = new Object();

    /* renamed from: l  reason: collision with root package name */
    public static final e f5976l = new i(0);

    /* renamed from: a  reason: collision with root package name */
    public final Context f5977a;

    /* renamed from: b  reason: collision with root package name */
    public final String f5978b;

    /* renamed from: c  reason: collision with root package name */
    public final i f5979c;

    /* renamed from: d  reason: collision with root package name */
    public final b4.e f5980d;

    /* renamed from: e  reason: collision with root package name */
    public final AtomicBoolean f5981e = new AtomicBoolean(false);

    /* renamed from: f  reason: collision with root package name */
    public final AtomicBoolean f5982f = new AtomicBoolean();

    /* renamed from: g  reason: collision with root package name */
    public final l f5983g;

    /* renamed from: h  reason: collision with root package name */
    public final b f5984h;

    /* renamed from: i  reason: collision with root package name */
    public final CopyOnWriteArrayList f5985i = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList j = new CopyOnWriteArrayList();

    public g(Context context, String str, i iVar) {
        List<String> list;
        this.f5977a = context;
        D.d(str);
        this.f5978b = str;
        this.f5979c = iVar;
        a aVar = FirebaseInitProvider.f14339a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        Class<ComponentDiscoveryService> cls = ComponentDiscoveryService.class;
        ArrayList arrayList = new ArrayList();
        Bundle bundle = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, cls), 128);
                if (serviceInfo == null) {
                    Objects.toString(cls);
                } else {
                    bundle = serviceInfo.metaData;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (bundle == null) {
            list = Collections.emptyList();
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (String next : bundle.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(next)) && next.startsWith("com.google.firebase.components:")) {
                    arrayList2.add(next.substring(31));
                }
            }
            list = arrayList2;
        }
        for (String bVar : list) {
            arrayList.add(new C4.b(bVar, 1));
        }
        Trace.endSection();
        Trace.beginSection("Runtime");
        C0458k kVar = C0458k.f9105a;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        arrayList3.addAll(arrayList);
        arrayList3.add(new C4.b(new FirebaseCommonRegistrar(), 2));
        arrayList3.add(new C4.b(new ExecutorsRegistrar(), 2));
        arrayList4.add(C0406b.c(context, Context.class, new Class[0]));
        arrayList4.add(C0406b.c(this, g.class, new Class[0]));
        arrayList4.add(C0406b.c(iVar, i.class, new Class[0]));
        io.sentry.hints.i iVar2 = new io.sentry.hints.i(12);
        if (d.t(context) && FirebaseInitProvider.f14340b.get()) {
            arrayList4.add(C0406b.c(aVar, a.class, new Class[0]));
        }
        b4.e eVar = new b4.e(arrayList3, arrayList4, iVar2);
        this.f5980d = eVar;
        Trace.endSection();
        this.f5983g = new l(new c(this, context, 0));
        this.f5984h = eVar.c(c.class);
        d dVar = new d(this);
        a();
        if (this.f5981e.get()) {
            C0031d.f1896e.f1897a.get();
        }
        this.f5985i.add(dVar);
        Trace.endSection();
    }

    public static g c() {
        g gVar;
        synchronized (f5975k) {
            try {
                gVar = (g) f5976l.get("[DEFAULT]");
                if (gVar != null) {
                    ((c) gVar.f5984h.get()).c();
                } else {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + M2.b.a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVar;
    }

    /* JADX WARNING: type inference failed for: r3v5, types: [java.lang.Object, H2.c] */
    public static g f(Context context, i iVar) {
        g gVar;
        AtomicReference atomicReference = e.f5972a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = e.f5972a;
            if (atomicReference2.get() == null) {
                ? obj = new Object();
                while (true) {
                    if (!atomicReference2.compareAndSet((Object) null, obj)) {
                        if (atomicReference2.get() != null) {
                            break;
                        }
                    } else {
                        C0031d.b(application);
                        C0031d.f1896e.a(obj);
                        break;
                    }
                }
            }
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f5975k) {
            e eVar = f5976l;
            D.i("FirebaseApp name " + "[DEFAULT]" + " already exists!", !eVar.containsKey("[DEFAULT]"));
            D.h(context, "Application context cannot be null.");
            gVar = new g(context, "[DEFAULT]", iVar);
            eVar.put("[DEFAULT]", gVar);
        }
        gVar.e();
        return gVar;
    }

    public static void g(Context context) {
        synchronized (f5975k) {
            try {
                if (f5976l.containsKey("[DEFAULT]")) {
                    c();
                    return;
                }
                i a3 = i.a(context);
                if (a3 != null) {
                    f(context, a3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a() {
        D.i("FirebaseApp was deleted", !this.f5982f.get());
    }

    public final Object b(Class cls) {
        a();
        return this.f5980d.a(cls);
    }

    public final String d() {
        String str;
        StringBuilder sb = new StringBuilder();
        a();
        byte[] bytes = this.f5978b.getBytes(Charset.defaultCharset());
        String str2 = null;
        if (bytes == null) {
            str = null;
        } else {
            str = Base64.encodeToString(bytes, 11);
        }
        sb.append(str);
        sb.append("+");
        a();
        byte[] bytes2 = this.f5979c.f5992b.getBytes(Charset.defaultCharset());
        if (bytes2 != null) {
            str2 = Base64.encodeToString(bytes2, 11);
        }
        sb.append(str2);
        return sb.toString();
    }

    public final void e() {
        HashMap hashMap;
        if (!d.t(this.f5977a)) {
            a();
            Context context = this.f5977a;
            AtomicReference atomicReference = f.f5973b;
            if (atomicReference.get() == null) {
                f fVar = new f(context);
                while (!atomicReference.compareAndSet((Object) null, fVar)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                context.registerReceiver(fVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                return;
            }
            return;
        }
        a();
        b4.e eVar = this.f5980d;
        a();
        boolean equals = "[DEFAULT]".equals(this.f5978b);
        AtomicReference atomicReference2 = eVar.f8862f;
        Boolean valueOf = Boolean.valueOf(equals);
        while (true) {
            if (!atomicReference2.compareAndSet((Object) null, valueOf)) {
                if (atomicReference2.get() != null) {
                    break;
                }
            } else {
                synchronized (eVar) {
                    hashMap = new HashMap(eVar.f8857a);
                }
                eVar.g(hashMap, equals);
                break;
            }
        }
        ((c) this.f5984h.get()).c();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        gVar.a();
        return this.f5978b.equals(gVar.f5978b);
    }

    public final boolean h() {
        boolean z9;
        a();
        a aVar = (a) this.f5983g.get();
        synchronized (aVar) {
            z9 = aVar.f1428a;
        }
        return z9;
    }

    public final int hashCode() {
        return this.f5978b.hashCode();
    }

    public final String toString() {
        C0083o oVar = new C0083o(this);
        oVar.a(this.f5978b, "name");
        oVar.a(this.f5979c, "options");
        return oVar.toString();
    }
}
