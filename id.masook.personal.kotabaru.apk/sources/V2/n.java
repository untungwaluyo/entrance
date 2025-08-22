package V2;

import B7.b;
import H2.g;
import I4.w;
import L8.h;
import U8.a;
import V.C0204n;
import a.C0252a;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import android.view.ActionMode;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager.widget.ViewPager;
import b3.C0357h0;
import b3.C0369l0;
import b3.C0389s0;
import b3.H;
import b3.J0;
import b3.R0;
import b3.Y;
import b3.v1;
import b3.z1;
import com.facetec.sdk.FaceTecFaceScanResultCallback;
import com.google.android.gms.internal.measurement.C0540e2;
import com.google.android.gms.internal.measurement.Q;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import d1.C0836c;
import d1.i;
import d4.C0846b;
import d7.C0856c;
import d7.d;
import d7.e;
import f3.C0930g;
import f3.C0932i;
import f3.C0933j;
import f3.C0939p;
import g6.C1006w;
import h0.C1015a;
import h4.m;
import i.C1087n;
import i.C1097x;
import i7.C1121a;
import id.masook.personal.kotabaru.R;
import io.sentry.ILogger;
import io.sentry.S1;
import io.sentry.V0;
import io.sentry.m2;
import io.sentry.vendor.gson.stream.c;
import java.io.File;
import java.io.IOException;
import java.io.Writer;
import java.net.MalformedURLException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import k4.u0;
import kotlin.jvm.internal.k;
import l1.j;
import l3.f;
import n.C1424a;
import n.C1428e;
import n4.C1443a;
import n4.C1444b;
import o.z;
import org.json.JSONException;
import org.json.JSONObject;
import q8.C1628L;
import q8.C1632P;
import q8.C1643i;
import u8.o;
import y1.C1867d;
import y1.C1868e;

public final /* synthetic */ class n implements C0930g, C0204n, C1643i, C0932i, ILogger, V0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5929a;

    /* renamed from: b  reason: collision with root package name */
    public Object f5930b;

    /* renamed from: c  reason: collision with root package name */
    public Object f5931c;

    public /* synthetic */ n(int i6, Object obj, Object obj2, boolean z9) {
        this.f5929a = i6;
        this.f5931c = obj;
        this.f5930b = obj2;
    }

    public static n n(LayoutInflater layoutInflater) {
        View inflate = layoutInflater.inflate(R.layout.activity_splash_screen, (ViewGroup) null, false);
        int i6 = R.id.logoImage;
        if (((ImageView) C0540e2.n(inflate, R.id.logoImage)) != null) {
            i6 = R.id.logoWrapper;
            if (((ConstraintLayout) C0540e2.n(inflate, R.id.logoWrapper)) != null) {
                i6 = R.id.pbSplashscreen;
                if (((ProgressBar) C0540e2.n(inflate, R.id.pbSplashscreen)) != null) {
                    i6 = R.id.versionName;
                    TextView textView = (TextView) C0540e2.n(inflate, R.id.versionName);
                    if (textView != null) {
                        return new n((ConstraintLayout) inflate, textView, 19);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i6)));
    }

    public void A(i iVar, int i6) {
        k.f(iVar, "workSpecId");
        ((w) this.f5931c).i(new f((C0836c) this.f5930b, iVar, false, i6));
    }

    public i B(j jVar) {
        i F4;
        synchronized (this.f5931c) {
            F4 = ((h) this.f5930b).F(jVar);
        }
        return F4;
    }

    public n C(double d9) {
        c cVar = (c) this.f5930b;
        cVar.t();
        if (cVar.f19514f || (!Double.isNaN(d9) && !Double.isInfinite(d9))) {
            cVar.b();
            cVar.f19509a.append(Double.toString(d9));
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + d9);
    }

    public n D(long j) {
        c cVar = (c) this.f5930b;
        cVar.t();
        cVar.b();
        cVar.f19509a.write(Long.toString(j));
        return this;
    }

    public n E(ILogger iLogger, Object obj) {
        ((C1006w) this.f5931c).n(this, iLogger, obj);
        return this;
    }

    public n F(Boolean bool) {
        String str;
        c cVar = (c) this.f5930b;
        if (bool == null) {
            cVar.n();
        } else {
            cVar.t();
            cVar.b();
            if (bool.booleanValue()) {
                str = "true";
            } else {
                str = "false";
            }
            cVar.f19509a.write(str);
        }
        return this;
    }

    public n G(Number number) {
        c cVar = (c) this.f5930b;
        if (number == null) {
            cVar.n();
        } else {
            cVar.t();
            String obj = number.toString();
            if (cVar.f19514f || (!obj.equals("-Infinity") && !obj.equals("Infinity") && !obj.equals("NaN"))) {
                cVar.b();
                cVar.f19509a.append(obj);
            } else {
                throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
            }
        }
        return this;
    }

    public n H(String str) {
        c cVar = (c) this.f5930b;
        if (str == null) {
            cVar.n();
        } else {
            cVar.t();
            cVar.b();
            cVar.r(str);
        }
        return this;
    }

    public n I(boolean z9) {
        String str;
        c cVar = (c) this.f5930b;
        cVar.t();
        cVar.b();
        if (z9) {
            str = "true";
        } else {
            str = "false";
        }
        cVar.f19509a.write(str);
        return this;
    }

    public void J() {
        C0389s0 s0Var = (C0389s0) ((R0) this.f5931c).f2148b;
        C0357h0 h0Var = s0Var.f8736e;
        C0389s0.j(h0Var);
        SparseArray s3 = h0Var.s();
        z1 z1Var = (z1) this.f5930b;
        s3.put(z1Var.f8841c, Long.valueOf(z1Var.f8840b));
        C0357h0 h0Var2 = s0Var.f8736e;
        C0389s0.j(h0Var2);
        int[] iArr = new int[s3.size()];
        long[] jArr = new long[s3.size()];
        for (int i6 = 0; i6 < s3.size(); i6++) {
            iArr[i6] = s3.keyAt(i6);
            jArr[i6] = ((Long) s3.valueAt(i6)).longValue();
        }
        Bundle bundle = new Bundle();
        bundle.putIntArray("uriSources", iArr);
        bundle.putLongArray("uriTimestamps", jArr);
        h0Var2.f8594o.C(bundle);
    }

    public n a() {
        c cVar = (c) this.f5930b;
        cVar.t();
        cVar.b();
        int i6 = cVar.f19511c;
        int[] iArr = cVar.f19510b;
        if (i6 == iArr.length) {
            cVar.f19510b = Arrays.copyOf(iArr, i6 * 2);
        }
        int[] iArr2 = cVar.f19510b;
        int i9 = cVar.f19511c;
        cVar.f19511c = i9 + 1;
        iArr2[i9] = 3;
        cVar.f19509a.write(123);
        return this;
    }

    public /* synthetic */ void b() {
        try {
            ((l) this.f5930b).C((g) this.f5931c, true, new C0933j());
        } catch (RemoteException unused) {
        }
    }

    public void c(o oVar, IOException iOException) {
        switch (this.f5929a) {
            case 15:
                k.f(oVar, "call");
                iOException.printStackTrace();
                a.f5785a.getClass();
                C1868e.g(new Object[0]);
                w wVar = (w) this.f5930b;
                d dVar = (d) wVar.f2684c;
                C0856c cVar = C0856c.NETWORK_ERROR;
                dVar.getClass();
                dVar.f15762e = cVar;
                FaceTecFaceScanResultCallback faceTecFaceScanResultCallback = (FaceTecFaceScanResultCallback) wVar.f2686e;
                k.c(faceTecFaceScanResultCallback);
                faceTecFaceScanResultCallback.cancel();
                return;
            default:
                k.f(oVar, "call");
                iOException.printStackTrace();
                a.f5785a.getClass();
                C1868e.g(new Object[0]);
                w wVar2 = (w) this.f5930b;
                d dVar2 = (d) wVar2.f2684c;
                C0856c cVar2 = C0856c.NETWORK_ERROR;
                dVar2.getClass();
                dVar2.f15762e = cVar2;
                FaceTecFaceScanResultCallback faceTecFaceScanResultCallback2 = (FaceTecFaceScanResultCallback) wVar2.f2686e;
                k.c(faceTecFaceScanResultCallback2);
                faceTecFaceScanResultCallback2.cancel();
                return;
        }
    }

    public boolean d(j jVar) {
        boolean containsKey;
        synchronized (this.f5931c) {
            containsKey = ((LinkedHashMap) ((h) this.f5930b).f3856b).containsKey(jVar);
        }
        return containsKey;
    }

    public void e(o oVar, C1628L l5) {
        switch (this.f5929a) {
            case 15:
                k.f(oVar, "call");
                C1632P p5 = l5.f22484g;
                k.c(p5);
                String string = p5.string();
                p5.close();
                try {
                    ((e) this.f5931c).B(new JSONObject(string));
                    return;
                } catch (JSONException e9) {
                    e9.printStackTrace();
                    a.f5785a.getClass();
                    C1868e.g(new Object[0]);
                    FaceTecFaceScanResultCallback faceTecFaceScanResultCallback = (FaceTecFaceScanResultCallback) ((w) this.f5930b).f2686e;
                    k.c(faceTecFaceScanResultCallback);
                    faceTecFaceScanResultCallback.cancel();
                    return;
                }
            default:
                k.f(oVar, "call");
                C1632P p7 = l5.f22484g;
                String string2 = p7.string();
                p7.close();
                try {
                    ((e) this.f5931c).B(new JSONObject(string2));
                    return;
                } catch (JSONException e10) {
                    e10.printStackTrace();
                    a.f5785a.getClass();
                    C1868e.g(new Object[0]);
                    FaceTecFaceScanResultCallback faceTecFaceScanResultCallback2 = (FaceTecFaceScanResultCallback) ((w) this.f5930b).f2686e;
                    k.c(faceTecFaceScanResultCallback2);
                    faceTecFaceScanResultCallback2.cancel();
                    return;
                }
        }
    }

    public n f() {
        ((c) this.f5930b).c(3, 5, '}');
        return this;
    }

    public Future g(C1121a aVar) {
        Future submit = ((ExecutorService) this.f5931c).submit(new E1.a(aVar, 3));
        LinkedList linkedList = (LinkedList) this.f5930b;
        if (aVar.f17450a) {
            linkedList.add(submit);
        }
        I7.n.i0(linkedList, new b(this, 5));
        k.b(submit, "future");
        return submit;
    }

    public void h(S1 s12, String str, Object... objArr) {
        ILogger iLogger = (ILogger) this.f5931c;
        if (iLogger != null && k(s12)) {
            iLogger.h(s12, str, objArr);
        }
    }

    public synchronized List i(String str) {
        List list;
        if (!((ArrayList) this.f5930b).contains(str)) {
            ((ArrayList) this.f5930b).add(str);
        }
        list = (List) ((HashMap) this.f5931c).get(str);
        if (list == null) {
            list = new ArrayList();
            ((HashMap) this.f5931c).put(str, list);
        }
        return list;
    }

    public synchronized ArrayList j(Class cls, Class cls2) {
        ArrayList arrayList;
        boolean z9;
        arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.f5930b).iterator();
        while (it.hasNext()) {
            List<Y1.c> list = (List) ((HashMap) this.f5931c).get((String) it.next());
            if (list != null) {
                for (Y1.c cVar : list) {
                    if (!cVar.f6451a.isAssignableFrom(cls) || !cls2.isAssignableFrom(cVar.f6452b)) {
                        z9 = false;
                    } else {
                        z9 = true;
                    }
                    if (z9 && !arrayList.contains(cVar.f6452b)) {
                        arrayList.add(cVar.f6452b);
                    }
                }
            }
        }
        return arrayList;
    }

    public boolean k(S1 s12) {
        m2 m2Var = (m2) this.f5930b;
        S1 diagnosticLevel = m2Var.getDiagnosticLevel();
        if (s12 != null && m2Var.isDebug() && s12.ordinal() >= diagnosticLevel.ordinal()) {
            return true;
        }
        return false;
    }

    public WindowInsetsCompat l(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat P9 = ViewCompat.P(view, windowInsetsCompat);
        if (P9.o()) {
            return P9;
        }
        int i6 = P9.i();
        Rect rect = (Rect) this.f5930b;
        rect.left = i6;
        rect.top = P9.k();
        rect.right = P9.j();
        rect.bottom = P9.h();
        ViewPager viewPager = (ViewPager) this.f5931c;
        int childCount = viewPager.getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            WindowInsetsCompat d9 = ViewCompat.d(viewPager.getChildAt(i9), P9);
            rect.left = Math.min(d9.i(), rect.left);
            rect.top = Math.min(d9.k(), rect.top);
            rect.right = Math.min(d9.j(), rect.right);
            rect.bottom = Math.min(d9.h(), rect.bottom);
        }
        return P9.p(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void m(S1 s12, Throwable th, String str, Object... objArr) {
        ILogger iLogger = (ILogger) this.f5931c;
        if (iLogger != null && k(s12)) {
            iLogger.m(s12, th, str, objArr);
        }
    }

    public C0939p o(Object obj) {
        Boolean bool = (Boolean) obj;
        boolean booleanValue = bool.booleanValue();
        m mVar = (m) this.f5931c;
        if (!booleanValue) {
            Log.isLoggable("FirebaseCrashlytics", 2);
            for (File delete : C1444b.e(((File) mVar.f16970g.f20837c).listFiles(m.f16962r))) {
                delete.delete();
            }
            C1444b bVar = ((C1443a) mVar.f16975m.f2500b).f20832b;
            C1443a.a(C1444b.e(((File) bVar.f20839e).listFiles()));
            C1443a.a(C1444b.e(((File) bVar.f20840f).listFiles()));
            C1443a.a(C1444b.e(((File) bVar.f20841g).listFiles()));
            mVar.f16979q.c((Object) null);
            return C0252a.q((Object) null);
        }
        Log.isLoggable("FirebaseCrashlytics", 3);
        boolean booleanValue2 = bool.booleanValue();
        D8.a aVar = mVar.f16965b;
        if (booleanValue2) {
            ((C0933j) aVar.f670b).c((Object) null);
            return ((C0939p) this.f5930b).k(mVar.f16968e.f17438a, new C1015a((Object) this));
        }
        aVar.getClass();
        throw new IllegalStateException("An invalid data collection token was used.");
    }

    public n p(String str) {
        c cVar = (c) this.f5930b;
        if (str == null) {
            cVar.getClass();
            throw new NullPointerException("name == null");
        } else if (cVar.f19515g != null) {
            throw new IllegalStateException();
        } else if (cVar.f19511c != 0) {
            cVar.f19515g = str;
            return this;
        } else {
            throw new IllegalStateException("JsonWriter is closed.");
        }
    }

    public void q(S1 s12, String str, Throwable th) {
        ILogger iLogger = (ILogger) this.f5931c;
        if (iLogger != null && k(s12)) {
            iLogger.q(s12, str, th);
        }
    }

    public void r(C1424a aVar) {
        w wVar = (w) this.f5930b;
        ((ActionMode.Callback) wVar.f2683b).onDestroyActionMode(wVar.j(aVar));
        C1097x xVar = (C1097x) this.f5931c;
        if (xVar.f17406w != null) {
            xVar.f17389l.getDecorView().removeCallbacks(xVar.x);
        }
        if (xVar.f17405v != null) {
            ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = xVar.f17407y;
            if (viewPropertyAnimatorCompat != null) {
                viewPropertyAnimatorCompat.b();
            }
            ViewPropertyAnimatorCompat a3 = ViewCompat.b(xVar.f17405v).a(0.0f);
            xVar.f17407y = a3;
            a3.f(new C1087n(this, 2));
        }
        xVar.f17403u = null;
        ViewCompat.Z(xVar.f17363A);
        xVar.I();
    }

    public void s(Throwable th) {
        R0 r02 = (R0) this.f5931c;
        r02.m();
        r02.j = false;
        C0389s0 s0Var = (C0389s0) r02.f2148b;
        int i6 = 2;
        if (s0Var.f8735d.w((String) null, H.f8138U0)) {
            String message = th.getMessage();
            r02.f8338o = false;
            if (message != null) {
                if ((th instanceof IllegalStateException) || message.contains("garbage collected") || th.getClass().getSimpleName().equals("ServiceUnavailableException")) {
                    if (message.contains("Background")) {
                        r02.f8338o = true;
                    }
                    i6 = 1;
                } else if ((th instanceof SecurityException) && !message.endsWith("READ_DEVICE_CONFIG")) {
                    i6 = 3;
                }
            }
        }
        int i9 = i6 - 1;
        z1 z1Var = (z1) this.f5930b;
        Y y8 = s0Var.f8737f;
        if (i9 == 0) {
            C0389s0.l(y8);
            y8.j.c(Y.u(s0Var.q().s()), Y.u(th.toString()), "registerTriggerAsync failed with retriable error. Will try later. App ID, throwable");
            r02.f8334k = 1;
            r02.J().add(z1Var);
        } else if (i9 != 1) {
            C0389s0.l(y8);
            y8.f8421g.c(Y.u(s0Var.q().s()), th, "registerTriggerAsync failed. Dropping URI. App ID, Throwable");
            J();
            r02.f8334k = 1;
            r02.K();
        } else {
            r02.J().add(z1Var);
            if (r02.f8334k > ((Integer) H.f8201x0.a((Object) null)).intValue()) {
                r02.f8334k = 1;
                C0389s0.l(y8);
                y8.j.c(Y.u(s0Var.q().s()), Y.u(th.toString()), "registerTriggerAsync failed. May try later. App ID, throwable");
                return;
            }
            C0389s0.l(y8);
            y8.j.d("registerTriggerAsync failed. App ID, delay in seconds, throwable", Y.u(s0Var.q().s()), Y.u(String.valueOf(r02.f8334k)), Y.u(th.toString()));
            int i10 = r02.f8334k;
            if (r02.f8335l == null) {
                r02.f8335l = new J0(r02, s0Var, 1);
            }
            r02.f8335l.b(((long) i10) * 1000);
            int i11 = r02.f8334k;
            r02.f8334k = i11 + i11;
        }
    }

    public void t(Bundle bundle) {
        f4.b bVar;
        Locale locale = Locale.US;
        Objects.toString(bundle);
        Log.isLoggable("FirebaseCrashlytics", 2);
        String string = bundle.getString("name");
        if (string != null) {
            Bundle bundle2 = bundle.getBundle("params");
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            if ("clx".equals(bundle2.getString("_o"))) {
                bVar = (w) this.f5930b;
            } else {
                bVar = (h) this.f5931c;
            }
            if (bVar != null) {
                bVar.t(string, bundle2);
            }
        }
    }

    public boolean u(C1424a aVar, o.k kVar) {
        ViewCompat.Z(((C1097x) this.f5931c).f17363A);
        w wVar = (w) this.f5930b;
        C1428e j = wVar.j(aVar);
        u.i iVar = (u.i) wVar.f2686e;
        Menu menu = (Menu) iVar.get(kVar);
        if (menu == null) {
            menu = new z((Context) wVar.f2684c, kVar);
            iVar.put(kVar, menu);
        }
        return ((ActionMode.Callback) wVar.f2683b).onPrepareActionMode(j, menu);
    }

    public void v(Class cls, Class cls2, Class cls3, List list) {
        synchronized (((u.e) this.f5931c)) {
            ((u.e) this.f5931c).put(new d2.k(cls, cls2, cls3), list);
        }
    }

    public i w(j jVar) {
        i B9;
        k.f(jVar, "id");
        synchronized (this.f5931c) {
            B9 = ((h) this.f5930b).B(jVar);
        }
        return B9;
    }

    public List x(String str) {
        List C2;
        k.f(str, "workSpecId");
        synchronized (this.f5931c) {
            C2 = ((h) this.f5930b).C(str);
        }
        return C2;
    }

    public void y(int i6, Bundle bundle, Messenger messenger) {
        Message obtain = Message.obtain();
        obtain.what = i6;
        obtain.arg1 = 1;
        obtain.setData(bundle);
        obtain.replyTo = messenger;
        ((Messenger) this.f5930b).send(obtain);
    }

    public void z(String str) {
        c cVar = (c) this.f5930b;
        if (str != null) {
            cVar.getClass();
            if (str.length() != 0) {
                cVar.f19512d = str;
                cVar.f19513e = ": ";
                return;
            }
        }
        cVar.f19512d = null;
        cVar.f19513e = ":";
    }

    public /* synthetic */ n(int i6, boolean z9) {
        this.f5929a = i6;
    }

    public /* synthetic */ n(ViewGroup viewGroup, View view, View view2, int i6) {
        this.f5929a = i6;
        this.f5930b = view;
        this.f5931c = view2;
    }

    public /* synthetic */ n(Object obj, Object obj2, int i6) {
        this.f5929a = i6;
        this.f5930b = obj;
        this.f5931c = obj2;
    }

    public n(C0369l0 l0Var, String str) {
        this.f5929a = 7;
        this.f5930b = str;
        Objects.requireNonNull(l0Var);
        this.f5931c = l0Var;
    }

    public n(R0 r02, z1 z1Var) {
        this.f5929a = 8;
        this.f5930b = z1Var;
        Objects.requireNonNull(r02);
        this.f5931c = r02;
    }

    public n(v1 v1Var) {
        this.f5929a = 9;
        Objects.requireNonNull(v1Var);
        this.f5931c = v1Var;
    }

    public n(AppMeasurementDynamiteService appMeasurementDynamiteService, Q q5) {
        this.f5929a = 10;
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f5931c = appMeasurementDynamiteService;
        this.f5930b = q5;
    }

    public n(C1867d dVar, n nVar) {
        this.f5929a = 4;
        this.f5931c = nVar;
        dVar.E(new Y3.b(this));
        this.f5930b = new HashSet();
    }

    public n(int i6) {
        this.f5929a = i6;
        switch (i6) {
            case 3:
                this.f5930b = new ArrayList();
                this.f5931c = new HashMap();
                return;
            case 11:
                this.f5930b = Collections.emptyList();
                this.f5931c = Collections.emptyList();
                return;
            case 24:
                this.f5930b = new AtomicInteger();
                this.f5931c = new AtomicInteger();
                return;
            case 26:
                ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
                k.b(newSingleThreadExecutor, "Executors.newSingleThreadExecutor()");
                this.f5931c = newSingleThreadExecutor;
                this.f5930b = new LinkedList();
                return;
            default:
                this.f5930b = new AtomicReference();
                this.f5931c = new u.i(0);
                return;
        }
    }

    public n(Writer writer, int i6) {
        this.f5929a = 28;
        this.f5930b = new c(writer);
        this.f5931c = new C1006w(i6);
    }

    public n(String str, HashMap hashMap) {
        this.f5929a = 29;
        u0.y(str, "url is required");
        try {
            this.f5930b = URI.create(str).toURL();
            this.f5931c = hashMap;
        } catch (MalformedURLException e9) {
            throw new IllegalArgumentException("Failed to compose the Sentry's server URL.", e9);
        }
    }

    public n(C0846b bVar) {
        this.f5929a = 1;
        this.f5930b = new HashMap();
        this.f5931c = bVar;
    }

    public n(Context context) {
        this.f5929a = 17;
        this.f5930b = context;
        this.f5931c = null;
    }

    public n(C0836c cVar, w wVar) {
        this.f5929a = 13;
        k.f(cVar, "processor");
        k.f(wVar, "workTaskExecutor");
        this.f5930b = cVar;
        this.f5931c = wVar;
    }

    public n(h hVar) {
        this.f5929a = 12;
        this.f5930b = hVar;
        this.f5931c = new Object();
    }

    public n(ViewPager viewPager) {
        this.f5929a = 5;
        this.f5931c = viewPager;
        this.f5930b = new Rect();
    }
}
