package D8;

import A3.u;
import A8.h;
import B4.b;
import H0.C0007e;
import I7.t;
import I8.C0104d;
import R8.C0169e;
import R8.C0170f;
import R8.C0174j;
import R8.C0175k;
import R8.Q;
import V3.g;
import Y1.e;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.AssetManager;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import b4.C0406b;
import b4.c;
import b4.n;
import b4.p;
import com.bumptech.glide.d;
import com.github.leandroborgesferreira.loadingbutton.customViews.CircularProgressButton;
import com.google.android.gms.internal.measurement.C0540e2;
import com.google.android.gms.internal.measurement.J1;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import d8.s;
import e4.C0871c;
import i8.C1127F;
import i8.C1154y;
import id.masook.masookpersonal.data.remote.api.APIServices;
import id.masook.personal.kotabaru.R;
import j1.C1275a;
import j1.C1282h;
import j1.C1283i;
import j1.C1284j;
import j8.C1305c;
import java.io.IOException;
import java.io.InputStream;
import java.lang.annotation.Annotation;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.w;
import m2.C1406a;
import m2.C1407b;
import m2.C1408c;
import m2.C1410e;
import p2.i;
import q8.C1625I;
import q8.C1642h;
import q8.C1655u;
import q8.C1656v;
import u2.C1759a;
import y4.C1883b;

public final class a implements c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f669a;

    /* renamed from: b  reason: collision with root package name */
    public Object f670b;

    /* renamed from: c  reason: collision with root package name */
    public Object f671c;

    /* renamed from: d  reason: collision with root package name */
    public Object f672d;

    /* renamed from: e  reason: collision with root package name */
    public Object f673e;

    /* renamed from: f  reason: collision with root package name */
    public Object f674f;

    public /* synthetic */ a(ConstraintLayout constraintLayout, View view, TextView textView, TextView textView2, TextView textView3, TextView textView4, int i6) {
        this.f669a = i6;
        this.f671c = view;
        this.f672d = textView;
        this.f673e = textView2;
        this.f674f = textView3;
        this.f670b = textView4;
    }

    public static a j(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        a aVar = new a(sharedPreferences, scheduledThreadPoolExecutor);
        synchronized (((ArrayDeque) aVar.f673e)) {
            try {
                ((ArrayDeque) aVar.f673e).clear();
                String string = ((SharedPreferences) aVar.f671c).getString((String) aVar.f670b, "");
                if (!TextUtils.isEmpty(string)) {
                    if (string.contains((String) aVar.f672d)) {
                        String[] split = string.split((String) aVar.f672d, -1);
                        int length = split.length;
                        for (String str : split) {
                            if (!TextUtils.isEmpty(str)) {
                                ((ArrayDeque) aVar.f673e).add(str);
                            }
                        }
                    }
                }
            } finally {
            }
        }
        return aVar;
    }

    public static a m(LayoutInflater layoutInflater) {
        View inflate = layoutInflater.inflate(R.layout.activity_aktivasi_token, (ViewGroup) null, false);
        int i6 = R.id.btnAktivasi;
        CircularProgressButton circularProgressButton = (CircularProgressButton) C0540e2.n(inflate, R.id.btnAktivasi);
        if (circularProgressButton != null) {
            i6 = R.id.clContainer;
            if (((ConstraintLayout) C0540e2.n(inflate, R.id.clContainer)) != null) {
                i6 = R.id.etAktivasiToken;
                TextInputEditText textInputEditText = (TextInputEditText) C0540e2.n(inflate, R.id.etAktivasiToken);
                if (textInputEditText != null) {
                    i6 = R.id.ivIkonAktivasi1;
                    if (((ImageView) C0540e2.n(inflate, R.id.ivIkonAktivasi1)) != null) {
                        i6 = R.id.ivLogo;
                        if (((ImageView) C0540e2.n(inflate, R.id.ivLogo)) != null) {
                            i6 = R.id.tiAktivasiToken;
                            if (((TextInputLayout) C0540e2.n(inflate, R.id.tiAktivasiToken)) != null) {
                                i6 = R.id.tvAktivasiTokenDesc;
                                TextView textView = (TextView) C0540e2.n(inflate, R.id.tvAktivasiTokenDesc);
                                if (textView != null) {
                                    i6 = R.id.tvAktivasiTokenTitle;
                                    if (((TextView) C0540e2.n(inflate, R.id.tvAktivasiTokenTitle)) != null) {
                                        i6 = R.id.tvBackToLoginLink;
                                        TextView textView2 = (TextView) C0540e2.n(inflate, R.id.tvBackToLoginLink);
                                        if (textView2 != null) {
                                            return new a((ScrollView) inflate, circularProgressButton, textInputEditText, textView, textView2, 5);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i6)));
    }

    public void A(String str) {
        k.f(str, "url");
        if (s.A(str, "ws:", true)) {
            String substring = str.substring(3);
            k.e(substring, "substring(...)");
            str = "http:".concat(substring);
        } else if (s.A(str, "wss:", true)) {
            String substring2 = str.substring(4);
            k.e(substring2, "substring(...)");
            str = "https:".concat(substring2);
        }
        k.f(str, "<this>");
        C1655u uVar = new C1655u();
        uVar.d((C1656v) null, str);
        this.f671c = uVar.a();
    }

    public Object a(Class cls) {
        if (((Set) this.f671c).contains(p.a(cls))) {
            Object a3 = ((c) this.f670b).a(cls);
            if (!cls.equals(C1883b.class)) {
                return a3;
            }
            C1883b bVar = (C1883b) a3;
            return new Object();
        }
        throw new RuntimeException("Attempting to request an undeclared dependency " + cls + ".");
    }

    public n b(p pVar) {
        if (((Set) this.f673e).contains(pVar)) {
            return ((c) this.f670b).b(pVar);
        }
        throw new RuntimeException("Attempting to request an undeclared dependency Deferred<" + pVar + ">.");
    }

    public b c(Class cls) {
        return f(p.a(cls));
    }

    public Set d(p pVar) {
        if (((Set) this.f674f).contains(pVar)) {
            return ((c) this.f670b).d(pVar);
        }
        throw new RuntimeException("Attempting to request an undeclared dependency Set<" + pVar + ">.");
    }

    public Object e(p pVar) {
        if (((Set) this.f671c).contains(pVar)) {
            return ((c) this.f670b).e(pVar);
        }
        throw new RuntimeException("Attempting to request an undeclared dependency " + pVar + ".");
    }

    public b f(p pVar) {
        if (((Set) this.f672d).contains(pVar)) {
            return ((c) this.f670b).f(pVar);
        }
        throw new RuntimeException("Attempting to request an undeclared dependency Provider<" + pVar + ">.");
    }

    public void g(String str, String str2) {
        k.f(str, "name");
        k.f(str2, "value");
        ((e) this.f672d).a(str, str2);
    }

    public C0170f h(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "returnType == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        List list = (List) this.f670b;
        int indexOf = list.indexOf((Object) null) + 1;
        int size = list.size();
        for (int i6 = indexOf; i6 < size; i6++) {
            C0170f a3 = ((C0169e) list.get(i6)).a(type, annotationArr);
            if (a3 != null) {
                return a3;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate call adapter for ");
        sb.append(type);
        sb.append(".\n  Tried:");
        int size2 = list.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(((C0169e) list.get(indexOf)).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public Object i() {
        Class<APIServices> cls = APIServices.class;
        if (cls.isInterface()) {
            ArrayDeque arrayDeque = new ArrayDeque(1);
            arrayDeque.add(cls);
            while (!arrayDeque.isEmpty()) {
                Class<APIServices> cls2 = (Class) arrayDeque.removeFirst();
                if (cls2.getTypeParameters().length != 0) {
                    StringBuilder sb = new StringBuilder("Type parameters are unsupported on ");
                    sb.append(cls2.getName());
                    if (cls2 != cls) {
                        sb.append(" which is an interface of ");
                        sb.append(cls.getName());
                    }
                    throw new IllegalArgumentException(sb.toString());
                }
                Collections.addAll(arrayDeque, cls2.getInterfaces());
            }
            return Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new Q(this));
        }
        throw new IllegalArgumentException("API declarations must be interfaces.");
    }

    public n k(Class cls) {
        return b(p.a(cls));
    }

    public void l(String str, String str2) {
        k.f(str2, "value");
        e eVar = (e) this.f672d;
        eVar.getClass();
        J1.j(str);
        J1.k(str2, str);
        eVar.m(str);
        J1.b(eVar, str, str2);
    }

    public synchronized boolean n() {
        boolean z9;
        Boolean bool = (Boolean) this.f674f;
        if (bool != null) {
            z9 = bool.booleanValue();
        } else {
            try {
                z9 = ((g) this.f671c).h();
            } catch (IllegalStateException unused) {
                z9 = false;
            }
        }
        Log.isLoggable("FirebaseCrashlytics", 3);
        return z9;
    }

    public C0104d o() {
        A8.g gVar;
        AssetManager assets;
        h hVar = h.f160a;
        h hVar2 = h.f160a;
        Context context = null;
        if (hVar2 instanceof A8.g) {
            gVar = (A8.g) hVar2;
        } else {
            gVar = null;
        }
        if (gVar != null) {
            context = gVar.b();
        }
        if (context == null || (assets = context.getAssets()) == null) {
            throw new IOException("Platform applicationContext not initialized");
        }
        InputStream open = assets.open((String) this.f670b);
        k.e(open, "open(...)");
        return d.E(open);
    }

    public void p(String str, C1625I i6) {
        k.f(str, "method");
        if (str.length() > 0) {
            if (i6 == null) {
                if (str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT")) {
                    throw new IllegalArgumentException(A1.c.k("method ", str, " must have a request body.").toString());
                }
            } else if (!O3.b.q(str)) {
                throw new IllegalArgumentException(A1.c.k("method ", str, " must not have a request body.").toString());
            }
            this.f670b = str;
            this.f673e = i6;
            return;
        }
        throw new IllegalArgumentException("method.isEmpty() == true");
    }

    public String q() {
        String str;
        synchronized (((ArrayDeque) this.f673e)) {
            str = (String) ((ArrayDeque) this.f673e).peek();
        }
        return str;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0039, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        w.C1807a.d(r0, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x003d, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void r() {
        /*
            r4 = this;
            I8.d r0 = r4.o()     // Catch:{ all -> 0x0032 }
            I8.B r0 = com.bumptech.glide.d.b(r0)     // Catch:{ all -> 0x0032 }
            int r1 = r0.p()     // Catch:{ all -> 0x0037 }
            long r1 = (long) r1     // Catch:{ all -> 0x0037 }
            I8.l r1 = r0.n(r1)     // Catch:{ all -> 0x0037 }
            int r2 = r0.p()     // Catch:{ all -> 0x0037 }
            long r2 = (long) r2     // Catch:{ all -> 0x0037 }
            I8.l r2 = r0.n(r2)     // Catch:{ all -> 0x0037 }
            r3 = 0
            w.C1807a.d(r0, r3)     // Catch:{ all -> 0x0032 }
            monitor-enter(r4)     // Catch:{ all -> 0x0032 }
            kotlin.jvm.internal.k.c(r1)     // Catch:{ all -> 0x0034 }
            r4.f673e = r1     // Catch:{ all -> 0x0034 }
            kotlin.jvm.internal.k.c(r2)     // Catch:{ all -> 0x0034 }
            r4.f674f = r2     // Catch:{ all -> 0x0034 }
            monitor-exit(r4)     // Catch:{ all -> 0x0032 }
            java.lang.Object r0 = r4.f672d
            java.util.concurrent.CountDownLatch r0 = (java.util.concurrent.CountDownLatch) r0
            r0.countDown()
            return
        L_0x0032:
            r0 = move-exception
            goto L_0x003e
        L_0x0034:
            r0 = move-exception
            monitor-exit(r4)     // Catch:{ all -> 0x0032 }
            throw r0     // Catch:{ all -> 0x0032 }
        L_0x0037:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x0039 }
        L_0x0039:
            r2 = move-exception
            w.C1807a.d(r0, r1)     // Catch:{ all -> 0x0032 }
            throw r2     // Catch:{ all -> 0x0032 }
        L_0x003e:
            java.lang.Object r1 = r4.f672d
            java.util.concurrent.CountDownLatch r1 = (java.util.concurrent.CountDownLatch) r1
            r1.countDown()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: D8.a.r():void");
    }

    public boolean s(Object obj) {
        boolean remove;
        synchronized (((ArrayDeque) this.f673e)) {
            remove = ((ArrayDeque) this.f673e).remove(obj);
            if (remove) {
                ((ScheduledThreadPoolExecutor) this.f674f).execute(new u((Object) this, 4));
            }
        }
        return remove;
    }

    public C0175k t(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr2, "methodAnnotations == null");
        List list = (List) this.f674f;
        int indexOf = list.indexOf((Object) null) + 1;
        int size = list.size();
        for (int i6 = indexOf; i6 < size; i6++) {
            C0175k a3 = ((C0174j) list.get(i6)).a(type);
            if (a3 != null) {
                return a3;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate RequestBody converter for ");
        sb.append(type);
        sb.append(".\n  Tried:");
        int size2 = list.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(((C0174j) list.get(indexOf)).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public String toString() {
        switch (this.f669a) {
            case 2:
                StringBuilder sb = new StringBuilder("ConverterManager[");
                sb.append(((P8.e) this.f671c).f4659a.length);
                sb.append(" instant,");
                sb.append(((P8.e) this.f672d).f4659a.length);
                sb.append(" partial,");
                sb.append(((P8.e) this.f673e).f4659a.length);
                sb.append(" duration,");
                sb.append(((P8.e) this.f674f).f4659a.length);
                sb.append(" period,");
                return A1.c.l(sb, ((P8.e) this.f670b).f4659a.length, " interval]");
            default:
                return super.toString();
        }
    }

    public C0175k u(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        List list = (List) this.f674f;
        int indexOf = list.indexOf((Object) null) + 1;
        int size = list.size();
        for (int i6 = indexOf; i6 < size; i6++) {
            C0175k b9 = ((C0174j) list.get(i6)).b(type, annotationArr, this);
            if (b9 != null) {
                return b9;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate ResponseBody converter for ");
        sb.append(type);
        sb.append(".\n  Tried:");
        int size2 = list.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(((C0174j) list.get(indexOf)).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, g6.a] */
    public void v(C1406a aVar, m2.g gVar) {
        i iVar = (i) this.f671c;
        String str = (String) this.f670b;
        C1410e eVar = (C1410e) this.f673e;
        if (eVar != null) {
            p2.p pVar = (p2.p) this.f674f;
            i b9 = iVar.b(aVar.f20546b);
            ? obj = new Object();
            obj.f16521i = new HashMap();
            obj.f16519g = Long.valueOf(pVar.f22177a.b());
            obj.f16520h = Long.valueOf(pVar.f22178b.b());
            obj.f16517e = str;
            obj.f16514b = new p2.k((C1408c) this.f672d, (byte[]) eVar.apply(aVar.f20545a));
            obj.f16518f = null;
            C1407b bVar = aVar.f20547c;
            if (bVar != null) {
                obj.j = bVar.f20548a;
            }
            p2.h b10 = obj.b();
            C1759a aVar2 = (C1759a) pVar.f22179c;
            aVar2.getClass();
            aVar2.f23451b.execute(new d1.g(aVar2, b9, gVar, b10, 4));
            return;
        }
        throw new NullPointerException("Null transformer");
    }

    public void w(Object obj, String str) {
        k8.u uVar;
        k.f(str, "key");
        ((LinkedHashMap) this.f671c).put(str, obj);
        C1154y yVar = (C1154y) ((LinkedHashMap) this.f673e).get(str);
        k8.u uVar2 = C1305c.f19737b;
        if (yVar != null) {
            C1127F f9 = (C1127F) yVar;
            if (obj == null) {
                uVar = uVar2;
            } else {
                uVar = obj;
            }
            f9.i((Object) null, uVar);
        }
        C1154y yVar2 = (C1154y) ((LinkedHashMap) this.f674f).get(str);
        if (yVar2 != null) {
            C1127F f10 = (C1127F) yVar2;
            if (obj == null) {
                obj = uVar2;
            }
            f10.i((Object) null, obj);
        }
    }

    public Set x(Class cls) {
        return d(p.a(cls));
    }

    public void y(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        List list = (List) this.f674f;
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((C0174j) list.get(i6)).getClass();
        }
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [java.util.Map, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r3v2, types: [java.util.Map, java.lang.Object] */
    public void z(Object obj, Class cls) {
        Map map;
        k.f(cls, "type");
        kotlin.jvm.internal.d a3 = kotlin.jvm.internal.u.a(cls);
        if (obj != null) {
            if (this.f674f.isEmpty()) {
                map = new LinkedHashMap();
                this.f674f = map;
            } else {
                Object obj2 = this.f674f;
                k.d(obj2, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.reflect.KClass<*>, kotlin.Any>");
                map = w.a(obj2);
            }
            if (a3.e(obj)) {
                map.put(a3, obj);
                return;
            }
            throw new ClassCastException("Value cannot be cast to " + a3.c());
        } else if (!this.f674f.isEmpty()) {
            Object obj3 = this.f674f;
            k.d(obj3, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.reflect.KClass<*>, kotlin.Any>");
            w.a(obj3).remove(a3);
        }
    }

    public /* synthetic */ a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i6) {
        this.f669a = i6;
        this.f671c = obj;
        this.f672d = obj2;
        this.f673e = obj3;
        this.f674f = obj4;
        this.f670b = obj5;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public a(Boolean bool, Double d9) {
        this(bool, d9, (Double) null, Boolean.FALSE, (Double) null);
        this.f669a = 12;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public a(int i6) {
        this(0, false);
        this.f669a = i6;
        switch (i6) {
            case 2:
                return;
            case 15:
                this.f674f = t.f2837a;
                this.f670b = "GET";
                this.f672d = new e(2);
                return;
            default:
                this.f670b = "PublicSuffixDatabase.list";
                return;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public a(Boolean bool, Double d9, Double d10) {
        this(bool, d9, d10, Boolean.FALSE, (Double) null);
        this.f669a = 12;
    }

    public a(int i6, boolean z9) {
        this.f669a = i6;
        switch (i6) {
            case 15:
                return;
            default:
                this.f671c = new AtomicBoolean(false);
                this.f672d = new CountDownLatch(1);
                return;
        }
    }

    public a(Map map) {
        this.f669a = 17;
        k.f(map, "initialState");
        this.f671c = I7.w.N(map);
        this.f672d = new LinkedHashMap();
        this.f673e = new LinkedHashMap();
        this.f674f = new LinkedHashMap();
        this.f670b = new d.e(this, 3);
    }

    public a(Context context, I4.w wVar) {
        Object obj;
        this.f669a = 13;
        Context applicationContext = context.getApplicationContext();
        k.e(applicationContext, "context.applicationContext");
        C1275a aVar = new C1275a(applicationContext, wVar, 0);
        Context applicationContext2 = context.getApplicationContext();
        k.e(applicationContext2, "context.applicationContext");
        C1275a aVar2 = new C1275a(applicationContext2, wVar, 1);
        Context applicationContext3 = context.getApplicationContext();
        k.e(applicationContext3, "context.applicationContext");
        int i6 = C1283i.f19603a;
        if (Build.VERSION.SDK_INT >= 24) {
            obj = new C1282h(applicationContext3, wVar);
        } else {
            obj = new C1284j(applicationContext3, wVar);
        }
        Context applicationContext4 = context.getApplicationContext();
        k.e(applicationContext4, "context.applicationContext");
        C1275a aVar3 = new C1275a(applicationContext4, wVar, 2);
        this.f671c = context;
        this.f672d = aVar;
        this.f673e = aVar2;
        this.f674f = obj;
        this.f670b = aVar3;
    }

    public a(Drawable.Callback callback) {
        this.f669a = 16;
        this.f671c = new C0871c();
        this.f672d = new HashMap();
        this.f673e = new HashMap();
        this.f670b = ".ttf";
        if (!(callback instanceof View)) {
            B1.c.b("LottieDrawable must be inside of a view for images to work.");
            this.f674f = null;
            return;
        }
        this.f674f = ((View) callback).getContext().getAssets();
    }

    public a(i iVar, String str, C1408c cVar, C1410e eVar, p2.p pVar) {
        this.f669a = 14;
        this.f671c = iVar;
        this.f670b = str;
        this.f672d = cVar;
        this.f673e = eVar;
        this.f674f = pVar;
    }

    public a(C0406b bVar, c cVar) {
        this.f669a = 4;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (b4.h hVar : bVar.f8851c) {
            int i6 = hVar.f8871c;
            boolean z9 = i6 == 0;
            int i9 = hVar.f8870b;
            p pVar = hVar.f8869a;
            if (z9) {
                if (i9 == 2) {
                    hashSet4.add(pVar);
                } else {
                    hashSet.add(pVar);
                }
            } else if (i6 == 2) {
                hashSet3.add(pVar);
            } else if (i9 == 2) {
                hashSet5.add(pVar);
            } else {
                hashSet2.add(pVar);
            }
        }
        if (!bVar.f8855g.isEmpty()) {
            hashSet.add(p.a(C1883b.class));
        }
        this.f671c = Collections.unmodifiableSet(hashSet);
        this.f672d = Collections.unmodifiableSet(hashSet2);
        this.f673e = Collections.unmodifiableSet(hashSet3);
        this.f674f = Collections.unmodifiableSet(hashSet4);
        Collections.unmodifiableSet(hashSet5);
        this.f670b = cVar;
    }

    public a(Boolean bool, Double d9, Double d10, Boolean bool2, Double d11) {
        this.f669a = 12;
        this.f671c = bool;
        this.f672d = d9;
        this.f673e = d10;
        this.f674f = Boolean.valueOf(bool.booleanValue() && bool2.booleanValue());
        this.f670b = d11;
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x006f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public a(V3.g r5) {
        /*
            r4 = this;
            r0 = 11
            r4.f669a = r0
            r4.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r4.f672d = r0
            f3.j r0 = new f3.j
            r0.<init>()
            r4.f673e = r0
            f3.j r0 = new f3.j
            r0.<init>()
            r4.f670b = r0
            r5.a()
            android.content.Context r0 = r5.f5977a
            r4.f671c = r5
            java.lang.String r5 = "com.google.firebase.crashlytics"
            r1 = 0
            android.content.SharedPreferences r5 = r0.getSharedPreferences(r5, r1)
            java.lang.String r1 = "firebase_crashlytics_collection_enabled"
            boolean r2 = r5.contains(r1)
            r3 = 0
            if (r2 == 0) goto L_0x003d
            r2 = 1
            boolean r5 = r5.getBoolean(r1, r2)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            goto L_0x003e
        L_0x003d:
            r5 = r3
        L_0x003e:
            if (r5 != 0) goto L_0x0079
            java.lang.String r5 = "firebase_crashlytics_collection_enabled"
            android.content.pm.PackageManager r1 = r0.getPackageManager()     // Catch:{ NameNotFoundException -> 0x0069 }
            if (r1 == 0) goto L_0x006a
            java.lang.String r0 = r0.getPackageName()     // Catch:{ NameNotFoundException -> 0x0069 }
            r2 = 128(0x80, float:1.794E-43)
            android.content.pm.ApplicationInfo r0 = r1.getApplicationInfo(r0, r2)     // Catch:{ NameNotFoundException -> 0x0069 }
            if (r0 == 0) goto L_0x006a
            android.os.Bundle r1 = r0.metaData     // Catch:{ NameNotFoundException -> 0x0069 }
            if (r1 == 0) goto L_0x006a
            boolean r1 = r1.containsKey(r5)     // Catch:{ NameNotFoundException -> 0x0069 }
            if (r1 == 0) goto L_0x006a
            android.os.Bundle r0 = r0.metaData     // Catch:{ NameNotFoundException -> 0x0069 }
            boolean r5 = r0.getBoolean(r5)     // Catch:{ NameNotFoundException -> 0x0069 }
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)     // Catch:{ NameNotFoundException -> 0x0069 }
            goto L_0x006b
        L_0x0069:
        L_0x006a:
            r5 = r3
        L_0x006b:
            if (r5 != 0) goto L_0x006f
            r5 = r3
            goto L_0x0079
        L_0x006f:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r5 = r0.equals(r5)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
        L_0x0079:
            r4.f674f = r5
            java.lang.Object r5 = r4.f672d
            monitor-enter(r5)
            boolean r0 = r4.n()     // Catch:{ all -> 0x008c }
            if (r0 == 0) goto L_0x008e
            java.lang.Object r0 = r4.f673e     // Catch:{ all -> 0x008c }
            f3.j r0 = (f3.C0933j) r0     // Catch:{ all -> 0x008c }
            r0.c(r3)     // Catch:{ all -> 0x008c }
            goto L_0x008e
        L_0x008c:
            r0 = move-exception
            goto L_0x0090
        L_0x008e:
            monitor-exit(r5)     // Catch:{ all -> 0x008c }
            return
        L_0x0090:
            monitor-exit(r5)     // Catch:{ all -> 0x008c }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: D8.a.<init>(V3.g):void");
    }

    public a(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.f669a = 1;
        this.f673e = new ArrayDeque();
        this.f671c = sharedPreferences;
        this.f670b = "topic_operation_queue";
        this.f672d = ",";
        this.f674f = scheduledThreadPoolExecutor;
    }

    public a(C1642h hVar, C1656v vVar, List list, List list2, C0007e eVar) {
        this.f669a = 3;
        this.f671c = new ConcurrentHashMap();
        this.f672d = hVar;
        this.f673e = vVar;
        this.f674f = list;
        this.f670b = list2;
    }
}
