package I4;

import H0.C0007e;
import I.A;
import I.B;
import I.C;
import I.C0033b;
import I.C0039h;
import I.x;
import I0.C0063u;
import I0.Q;
import I2.D;
import J1.C0112b;
import J1.C0113c;
import J1.s;
import J1.t;
import J1.z;
import K5.c;
import K5.i;
import K5.k;
import K5.l;
import K5.p;
import K5.q;
import L5.f;
import L7.d;
import M4.c0;
import R8.C0165a;
import R8.C0166b;
import R8.I;
import S0.h;
import a.C0252a;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.ActionMode;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RemoteViews;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.drawable.IconCompat;
import androidx.media.MediaBrowserServiceCompat;
import androidx.viewpager.widget.ViewPager;
import androidx.work.impl.WorkDatabase_Impl;
import b3.C0357h0;
import b3.C0389s0;
import b3.H;
import b3.Y;
import c1.C0443l;
import c1.K;
import com.facebook.stetho.server.http.HttpHeaders;
import com.facebook.stetho.server.http.HttpStatus;
import com.facetec.sdk.FaceTecFaceScanProcessor;
import com.facetec.sdk.FaceTecFaceScanResultCallback;
import com.facetec.sdk.FaceTecSDK;
import com.facetec.sdk.FaceTecSessionResult;
import com.facetec.sdk.FaceTecSessionStatus;
import com.google.android.gms.internal.measurement.C0532d;
import com.google.android.gms.internal.measurement.C0538e0;
import com.google.android.gms.internal.measurement.C0540e2;
import com.google.android.gms.internal.measurement.C0542f;
import com.google.android.gms.internal.measurement.C0547g;
import com.google.android.gms.internal.measurement.C0577m;
import com.google.android.gms.internal.measurement.C0582n;
import com.google.android.gms.internal.measurement.C0587o;
import com.google.android.gms.internal.measurement.C0611t;
import com.google.android.gms.internal.measurement.C0624v2;
import com.google.android.gms.internal.measurement.C0633x1;
import com.google.android.gms.internal.measurement.J1;
import com.google.android.gms.internal.measurement.M3;
import com.google.android.gms.internal.measurement.o4;
import com.tbuonomo.viewpagerdotsindicator.WormDotsIndicator;
import d7.C0854a;
import d7.C0856c;
import d7.e;
import f0.C0892J;
import f0.M;
import f4.a;
import f4.b;
import f8.C0962s;
import f8.C0964u;
import f8.C0965v;
import f8.C0966w;
import f8.X;
import id.masook.masookpersonal.data.local.db.MasookDB_Impl;
import id.masook.personal.kotabaru.R;
import io.sentry.android.core.C1182x;
import java.lang.ref.ReferenceQueue;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.j;
import l1.C1390c;
import l1.C1394g;
import l1.C1395h;
import l1.m;
import l1.n;
import n.C1424a;
import n.C1428e;
import n8.C1473e;
import o.r;
import o0.C1478a;
import o0.C1479b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import q8.C1619C;
import q8.C1621E;
import q8.C1625I;
import q8.C1642h;
import q8.C1655u;
import q8.C1656v;
import q8.C1659y;
import u.g;
import u8.o;
import y1.C1867d;
import y1.C1868e;

public class w implements i, p, FaceTecFaceScanProcessor, b, a, C1395h, n {

    /* renamed from: f  reason: collision with root package name */
    public static w f2681f;

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2682a;

    /* renamed from: b  reason: collision with root package name */
    public Object f2683b;

    /* renamed from: c  reason: collision with root package name */
    public Object f2684c;

    /* renamed from: d  reason: collision with root package name */
    public Object f2685d;

    /* renamed from: e  reason: collision with root package name */
    public Object f2686e;

    public /* synthetic */ w(ConstraintLayout constraintLayout, View view, View view2, View view3, View view4, int i6) {
        this.f2682a = i6;
        this.f2683b = view;
        this.f2684c = view2;
        this.f2685d = view3;
        this.f2686e = view4;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v2, resolved type: android.os.Message} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final android.os.Message a(I4.w r5, java.util.ArrayList r6, int r7) {
        /*
            r5.getClass()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r6 = r6.iterator()
        L_0x000c:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L_0x0021
            java.lang.Object r0 = r6.next()
            r1 = r0
            android.os.Message r1 = (android.os.Message) r1
            int r1 = r1.what
            if (r1 != r7) goto L_0x000c
            r5.add(r0)
            goto L_0x000c
        L_0x0021:
            java.util.Iterator r5 = r5.iterator()
            boolean r6 = r5.hasNext()
            if (r6 != 0) goto L_0x002d
            r5 = 0
            goto L_0x0058
        L_0x002d:
            java.lang.Object r6 = r5.next()
            boolean r7 = r5.hasNext()
            if (r7 != 0) goto L_0x0039
        L_0x0037:
            r5 = r6
            goto L_0x0058
        L_0x0039:
            r7 = r6
            android.os.Message r7 = (android.os.Message) r7
            long r0 = r7.getWhen()
        L_0x0040:
            java.lang.Object r7 = r5.next()
            r2 = r7
            android.os.Message r2 = (android.os.Message) r2
            long r2 = r2.getWhen()
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 >= 0) goto L_0x0051
            r6 = r7
            r0 = r2
        L_0x0051:
            boolean r7 = r5.hasNext()
            if (r7 != 0) goto L_0x0040
            goto L_0x0037
        L_0x0058:
            android.os.Message r5 = (android.os.Message) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: I4.w.a(I4.w, java.util.ArrayList, int):android.os.Message");
    }

    public static synchronized w k() {
        w wVar;
        synchronized (w.class) {
            try {
                if (f2681f == null) {
                    f2681f = new w(0);
                }
                wVar = f2681f;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return wVar;
    }

    public static w o(LayoutInflater layoutInflater) {
        View inflate = layoutInflater.inflate(R.layout.activity_on_boarding, (ViewGroup) null, false);
        int i6 = R.id.onboardingGuideContainer;
        ViewPager viewPager = (ViewPager) C0540e2.n(inflate, R.id.onboardingGuideContainer);
        if (viewPager != null) {
            i6 = R.id.tvSkipGuidance;
            TextView textView = (TextView) C0540e2.n(inflate, R.id.tvSkipGuidance);
            if (textView != null) {
                i6 = R.id.wormDotsIndicator;
                WormDotsIndicator wormDotsIndicator = (WormDotsIndicator) C0540e2.n(inflate, R.id.wormDotsIndicator);
                if (wormDotsIndicator != null) {
                    return new w((ConstraintLayout) inflate, viewPager, textView, wormDotsIndicator, 18);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i6)));
    }

    public C0582n A(C0582n nVar) {
        return ((C0611t) this.f2684c).c(this, nVar);
    }

    public C0582n B(C0532d dVar) {
        C0582n nVar = C0582n.f13587f0;
        Iterator m4 = dVar.m();
        while (m4.hasNext()) {
            nVar = ((C0611t) this.f2684c).c(this, dVar.r(((Integer) m4.next()).intValue()));
            if (nVar instanceof C0542f) {
                break;
            }
        }
        return nVar;
    }

    public void C(Bundle bundle) {
        Bundle bundle2;
        Iterator<String> it;
        Bundle bundle3 = bundle;
        if (bundle3 == null) {
            bundle2 = new Bundle();
        } else {
            bundle2 = new Bundle(bundle3);
        }
        C0357h0 h0Var = (C0357h0) this.f2686e;
        SharedPreferences q5 = h0Var.q();
        C0389s0 s0Var = (C0389s0) h0Var.f2148b;
        SharedPreferences.Editor edit = q5.edit();
        int size = bundle2.size();
        String str = (String) this.f2683b;
        if (size == 0) {
            edit.remove(str);
        } else {
            JSONArray jSONArray = new JSONArray();
            Iterator<String> it2 = bundle2.keySet().iterator();
            while (it2.hasNext()) {
                String next = it2.next();
                Object obj = bundle2.get(next);
                if (obj != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("n", next);
                        M3.a();
                        boolean w7 = s0Var.f8735d.w((String) null, H.f8132R0);
                        it = it2;
                        Y y8 = s0Var.f8737f;
                        if (w7) {
                            try {
                                if (obj instanceof String) {
                                    jSONObject.put("v", obj.toString());
                                    jSONObject.put("t", "s");
                                } else if (obj instanceof Long) {
                                    jSONObject.put("v", obj.toString());
                                    jSONObject.put("t", "l");
                                } else if (obj instanceof int[]) {
                                    jSONObject.put("v", Arrays.toString((int[]) obj));
                                    jSONObject.put("t", "ia");
                                } else if (obj instanceof long[]) {
                                    jSONObject.put("v", Arrays.toString((long[]) obj));
                                    jSONObject.put("t", "la");
                                } else if (obj instanceof Double) {
                                    jSONObject.put("v", obj.toString());
                                    jSONObject.put("t", "d");
                                } else {
                                    C0389s0.l(y8);
                                    y8.f8421g.b(obj.getClass(), "Cannot serialize bundle value to SharedPreferences. Type");
                                    it2 = it;
                                }
                            } catch (JSONException e9) {
                                e = e9;
                                Y y9 = s0Var.f8737f;
                                C0389s0.l(y9);
                                y9.f8421g.b(e, "Cannot serialize bundle value to SharedPreferences");
                                it2 = it;
                            }
                        } else {
                            jSONObject.put("v", obj.toString());
                            if (obj instanceof String) {
                                jSONObject.put("t", "s");
                            } else if (obj instanceof Long) {
                                jSONObject.put("t", "l");
                            } else if (obj instanceof Double) {
                                jSONObject.put("t", "d");
                            } else {
                                C0389s0.l(y8);
                                y8.f8421g.b(obj.getClass(), "Cannot serialize bundle value to SharedPreferences. Type");
                                it2 = it;
                            }
                        }
                        jSONArray.put(jSONObject);
                    } catch (JSONException e10) {
                        e = e10;
                        it = it2;
                        Y y92 = s0Var.f8737f;
                        C0389s0.l(y92);
                        y92.f8421g.b(e, "Cannot serialize bundle value to SharedPreferences");
                        it2 = it;
                    }
                    it2 = it;
                }
            }
            edit.putString(str, jSONArray.toString());
        }
        edit.apply();
        this.f2685d = bundle2;
    }

    public w D() {
        return new w(this, (C0611t) this.f2684c);
    }

    public boolean E(String str) {
        if (((HashMap) this.f2685d).containsKey(str)) {
            return true;
        }
        w wVar = (w) this.f2683b;
        if (wVar != null) {
            return wVar.E(str);
        }
        return false;
    }

    public void F(String str, C0582n nVar) {
        w wVar;
        HashMap hashMap = (HashMap) this.f2685d;
        if (!hashMap.containsKey(str) && (wVar = (w) this.f2683b) != null && wVar.E(str)) {
            wVar.F(str, nVar);
        } else if (!((HashMap) this.f2686e).containsKey(str)) {
            if (nVar == null) {
                hashMap.remove(str);
            } else {
                hashMap.put(str, nVar);
            }
        }
    }

    public void G(String str, C0582n nVar) {
        if (!((HashMap) this.f2686e).containsKey(str)) {
            HashMap hashMap = (HashMap) this.f2685d;
            if (nVar == null) {
                hashMap.remove(str);
            } else {
                hashMap.put(str, nVar);
            }
        }
    }

    public C0582n H(String str) {
        HashMap hashMap = (HashMap) this.f2685d;
        if (hashMap.containsKey(str)) {
            return (C0582n) hashMap.get(str);
        }
        w wVar = (w) this.f2683b;
        if (wVar != null) {
            return wVar.H(str);
        }
        throw new IllegalArgumentException(j.f(str, " is not defined"));
    }

    public synchronized void b(s sVar, t tVar) {
        C0113c cVar = (C0113c) ((HashMap) this.f2684c).put(sVar, new C0113c(sVar, tVar, (ReferenceQueue) this.f2685d));
        if (cVar != null) {
            cVar.f2970c = null;
            cVar.clear();
        }
    }

    public void c() {
        C1655u uVar = new C1655u();
        uVar.d((C1656v) null, "https://api.masook.id/");
        C1656v a3 = uVar.a();
        ArrayList arrayList = a3.f22628f;
        if ("".equals(arrayList.get(arrayList.size() - 1))) {
            this.f2684c = a3;
            return;
        }
        throw new IllegalArgumentException("baseUrl must end in /: " + a3);
    }

    public Object checkVersion(String str, d dVar) {
        return C0540e2.y((MasookDB_Impl) this.f2683b, dVar, new k(str, 0), true, false);
    }

    public D8.a d() {
        if (((C1656v) this.f2684c) != null) {
            C1619C c9 = (C1619C) this.f2683b;
            if (c9 == null) {
                c9 = new C1619C();
            }
            C1619C c10 = c9;
            C0007e eVar = I.f5113a;
            C0165a aVar = I.f5115c;
            ArrayList arrayList = new ArrayList((ArrayList) this.f2686e);
            List a3 = aVar.a(eVar);
            arrayList.addAll(a3);
            List b9 = aVar.b();
            int size = b9.size();
            ArrayList arrayList2 = (ArrayList) this.f2685d;
            ArrayList arrayList3 = new ArrayList(arrayList2.size() + 1 + size);
            arrayList3.add(new C0166b(0));
            arrayList3.addAll(arrayList2);
            arrayList3.addAll(b9);
            List unmodifiableList = Collections.unmodifiableList(arrayList3);
            List unmodifiableList2 = Collections.unmodifiableList(arrayList);
            a3.size();
            return new D8.a((C1642h) c10, (C1656v) this.f2684c, unmodifiableList, unmodifiableList2, eVar);
        }
        throw new IllegalStateException("Base URL required.");
    }

    public void delete(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f2683b;
        workDatabase_Impl.b();
        l1.i iVar = (l1.i) this.f2685d;
        h a3 = iVar.a();
        a3.g(1, str);
        try {
            workDatabase_Impl.c();
            a3.M();
            workDatabase_Impl.t();
            workDatabase_Impl.g();
            iVar.f(a3);
        } catch (Throwable th) {
            iVar.f(a3);
            throw th;
        }
    }

    public void deleteAll() {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f2683b;
        workDatabase_Impl.b();
        l1.i iVar = (l1.i) this.f2686e;
        h a3 = iVar.a();
        try {
            workDatabase_Impl.c();
            a3.M();
            workDatabase_Impl.t();
            workDatabase_Impl.g();
            iVar.f(a3);
        } catch (Throwable th) {
            iVar.f(a3);
            throw th;
        }
    }

    public Object deleteAllJadwal(d dVar) {
        return C0540e2.y((MasookDB_Impl) this.f2683b, dVar, new H6.k(24), false, true);
    }

    public Object deleteAllLokasi(d dVar) {
        return C0540e2.y((MasookDB_Impl) this.f2683b, dVar, new H6.k(29), false, true);
    }

    public void e(C0113c cVar) {
        synchronized (this) {
            ((HashMap) this.f2684c).remove(cVar.f2968a);
            if (cVar.f2969b) {
                z zVar = cVar.f2970c;
                if (zVar != null) {
                    ((J1.n) this.f2686e).e(cVar.f2968a, new t(zVar, true, false, cVar.f2968a, (J1.n) this.f2686e));
                }
            }
        }
    }

    public void f(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (!arrayList.contains(obj)) {
            if (!hashSet.contains(obj)) {
                hashSet.add(obj);
                ArrayList arrayList2 = (ArrayList) ((u.i) this.f2684c).get(obj);
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        f(arrayList2.get(i6), arrayList, hashSet);
                    }
                }
                hashSet.remove(obj);
                arrayList.add(obj);
                return;
            }
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object g(N7.c r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof f0.C0902i
            if (r0 == 0) goto L_0x0013
            r0 = r7
            f0.i r0 = (f0.C0902i) r0
            int r1 = r0.f16046g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f16046g = r1
            goto L_0x0018
        L_0x0013:
            f0.i r0 = new f0.i
            r0.<init>(r6, r7)
        L_0x0018:
            java.lang.Object r7 = r0.f16044e
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f16046g
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x003a
            if (r2 == r4) goto L_0x0034
            if (r2 != r3) goto L_0x002c
            I4.w r0 = r0.f16043d
            com.bumptech.glide.c.p(r7)
            goto L_0x0064
        L_0x002c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x0034:
            I4.w r0 = r0.f16043d
            com.bumptech.glide.c.p(r7)
            goto L_0x0074
        L_0x003a:
            com.bumptech.glide.c.p(r7)
            java.lang.Object r7 = r6.f2685d
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r2 = r6.f2686e
            f0.M r2 = (f0.M) r2
            if (r7 == 0) goto L_0x0067
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L_0x004e
            goto L_0x0067
        L_0x004e:
            f0.W r7 = r2.h()
            f0.l r4 = new f0.l
            r5 = 0
            r4.<init>(r2, r6, r5)
            r0.f16043d = r6
            r0.f16046g = r3
            java.lang.Object r7 = r7.b(r4, r0)
            if (r7 != r1) goto L_0x0063
            return r1
        L_0x0063:
            r0 = r6
        L_0x0064:
            f0.c r7 = (f0.C0896c) r7
            goto L_0x0076
        L_0x0067:
            r0.f16043d = r6
            r0.f16046g = r4
            r7 = 0
            java.lang.Object r7 = f0.M.g(r2, r7, r0)
            if (r7 != r1) goto L_0x0073
            return r1
        L_0x0073:
            r0 = r6
        L_0x0074:
            f0.c r7 = (f0.C0896c) r7
        L_0x0076:
            java.lang.Object r0 = r0.f2686e
            f0.M r0 = (f0.M) r0
            y1.e r0 = r0.f15992h
            r0.s(r7)
            H7.r r7 = H7.r.f2055a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: I4.w.g(N7.c):java.lang.Object");
    }

    public Object getAll(d dVar) {
        switch (this.f2682a) {
            case 4:
                return C0540e2.y((MasookDB_Impl) this.f2683b, dVar, new H6.k(25), true, false);
            default:
                return C0540e2.y((MasookDB_Impl) this.f2683b, dVar, new H6.k(28), true, false);
        }
    }

    public Object getJadwalReguler(d dVar) {
        return C0540e2.y((MasookDB_Impl) this.f2683b, dVar, new H6.k(23), true, false);
    }

    public Object getJadwalUser(int i6, d dVar) {
        return C0540e2.y((MasookDB_Impl) this.f2683b, dVar, new c(i6, 1), true, false);
    }

    public C0443l getProgressForWorkSpecId(String str) {
        byte[] bArr;
        Q a3 = Q.a(1, "SELECT progress FROM WorkProgress WHERE work_spec_id=?");
        a3.g(1, str);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f2683b;
        workDatabase_Impl.b();
        Cursor z9 = C0540e2.z(workDatabase_Impl, a3, false);
        try {
            C0443l lVar = null;
            if (z9.moveToFirst()) {
                if (z9.isNull(0)) {
                    bArr = null;
                } else {
                    bArr = z9.getBlob(0);
                }
                if (bArr != null) {
                    lVar = C0443l.fromByteArray(bArr);
                }
            }
            return lVar;
        } finally {
            z9.close();
            a3.b();
        }
    }

    public C1394g getSystemIdInfo(String str, int i6) {
        C1394g gVar;
        Q a3 = Q.a(2, "SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?");
        a3.g(1, str);
        a3.l(2, (long) i6);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f2683b;
        workDatabase_Impl.b();
        Cursor z9 = C0540e2.z(workDatabase_Impl, a3, false);
        try {
            int i9 = J1.i(z9, "work_spec_id");
            int i10 = J1.i(z9, "generation");
            int i11 = J1.i(z9, "system_id");
            if (z9.moveToFirst()) {
                gVar = new C1394g(z9.getString(i9), z9.getInt(i10), z9.getInt(i11));
            } else {
                gVar = null;
            }
            return gVar;
        } finally {
            z9.close();
            a3.b();
        }
    }

    public List getWorkSpecIds() {
        Q a3 = Q.a(0, "SELECT DISTINCT work_spec_id FROM SystemIdInfo");
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f2683b;
        workDatabase_Impl.b();
        Cursor z9 = C0540e2.z(workDatabase_Impl, a3, false);
        try {
            ArrayList arrayList = new ArrayList(z9.getCount());
            while (z9.moveToNext()) {
                arrayList.add(z9.getString(0));
            }
            return arrayList;
        } finally {
            z9.close();
            a3.b();
        }
    }

    public void h(Bundle bundle) {
        synchronized (this.f2685d) {
            Objects.toString(bundle);
            Log.isLoggable("FirebaseCrashlytics", 2);
            this.f2686e = new CountDownLatch(1);
            ((C1867d) this.f2683b).h(bundle);
            Log.isLoggable("FirebaseCrashlytics", 2);
            try {
                if (((CountDownLatch) this.f2686e).await((long) HttpStatus.HTTP_INTERNAL_SERVER_ERROR, (TimeUnit) this.f2684c)) {
                    Log.isLoggable("FirebaseCrashlytics", 2);
                }
            } catch (InterruptedException unused) {
            }
            this.f2686e = null;
        }
    }

    public void i(Runnable runnable) {
        ((I0.Y) this.f2683b).execute(runnable);
    }

    public void insert(m mVar) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f2683b;
        workDatabase_Impl.b();
        workDatabase_Impl.c();
        try {
            ((C1390c) this.f2684c).h((Object) null);
            workDatabase_Impl.t();
        } finally {
            workDatabase_Impl.g();
        }
    }

    public void insertSystemIdInfo(C1394g gVar) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f2683b;
        workDatabase_Impl.b();
        workDatabase_Impl.c();
        try {
            ((C1390c) this.f2684c).h(gVar);
            workDatabase_Impl.t();
        } finally {
            workDatabase_Impl.g();
        }
    }

    public C1428e j(C1424a aVar) {
        ArrayList arrayList = (ArrayList) this.f2685d;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            C1428e eVar = (C1428e) arrayList.get(i6);
            if (eVar != null && eVar.f20688b == aVar) {
                return eVar;
            }
        }
        C1428e eVar2 = new C1428e((Context) this.f2684c, aVar);
        arrayList.add(eVar2);
        return eVar2;
    }

    public C1394g l(l1.j jVar) {
        kotlin.jvm.internal.k.f(jVar, "id");
        return getSystemIdInfo(jVar.f20361a, jVar.f20362b);
    }

    public boolean m(Context context) {
        boolean z9;
        if (((Boolean) this.f2685d) == null) {
            if (context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0) {
                z9 = true;
            } else {
                z9 = false;
            }
            this.f2685d = Boolean.valueOf(z9);
        }
        if (!((Boolean) this.f2684c).booleanValue()) {
            Log.isLoggable("FirebaseMessaging", 3);
        }
        return ((Boolean) this.f2685d).booleanValue();
    }

    public boolean n(Context context) {
        boolean z9;
        if (((Boolean) this.f2684c) == null) {
            if (context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0) {
                z9 = true;
            } else {
                z9 = false;
            }
            this.f2684c = Boolean.valueOf(z9);
        }
        if (!((Boolean) this.f2684c).booleanValue()) {
            Log.isLoggable("FirebaseMessaging", 3);
        }
        return ((Boolean) this.f2684c).booleanValue();
    }

    public boolean p(C1424a aVar, MenuItem menuItem) {
        return ((ActionMode.Callback) this.f2683b).onActionItemClicked(j(aVar), new r((Context) this.f2684c, (O.a) menuItem));
    }

    public void processSessionWhileFaceTecSDKWaits(FaceTecSessionResult faceTecSessionResult, FaceTecFaceScanResultCallback faceTecFaceScanResultCallback) {
        d7.d dVar = (d7.d) this.f2684c;
        kotlin.jvm.internal.k.f(faceTecSessionResult, "zoomSessionResult");
        kotlin.jvm.internal.k.f(faceTecFaceScanResultCallback, "zoomFaceMapResultCallback");
        try {
            dVar.getClass();
            this.f2686e = faceTecFaceScanResultCallback;
            if (faceTecSessionResult.getStatus() != FaceTecSessionStatus.SESSION_COMPLETED_SUCCESSFULLY) {
                x(faceTecSessionResult);
                faceTecFaceScanResultCallback.cancel();
                this.f2686e = null;
                return;
            }
            dVar.f15762e = C0856c.TIMEOUT;
            C0854a aVar = dVar.f15761d;
            if (aVar == C0854a.f15734a) {
                u(faceTecSessionResult);
            } else if (aVar == C0854a.f15735b) {
                s(faceTecSessionResult);
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public void q() {
        androidx.media.i iVar = new androidx.media.i((MediaBrowserServiceCompat) this.f2686e, this);
        this.f2684c = iVar;
        iVar.onCreate();
    }

    public boolean r(C1424a aVar, o.k kVar) {
        C1428e j = j(aVar);
        u.i iVar = (u.i) this.f2686e;
        Menu menu = (Menu) iVar.get(kVar);
        if (menu == null) {
            menu = new o.z((Context) this.f2684c, kVar);
            iVar.put(kVar, menu);
        }
        return ((ActionMode.Callback) this.f2683b).onCreateActionMode(j, menu);
    }

    public void removeSystemIdInfo(String str, int i6) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f2683b;
        workDatabase_Impl.b();
        l1.i iVar = (l1.i) this.f2685d;
        h a3 = iVar.a();
        a3.g(1, str);
        a3.l(2, (long) i6);
        try {
            workDatabase_Impl.c();
            a3.M();
            workDatabase_Impl.t();
            workDatabase_Impl.g();
            iVar.f(a3);
        } catch (Throwable th) {
            iVar.f(a3);
            throw th;
        }
    }

    public void s(FaceTecSessionResult faceTecSessionResult) {
        String str = (String) this.f2683b;
        e eVar = new e(this, 0);
        String faceScanBase64 = faceTecSessionResult.getFaceScanBase64();
        kotlin.jvm.internal.k.c(faceScanBase64);
        int length = faceScanBase64.length();
        d7.d dVar = (d7.d) this.f2684c;
        if (length == 0) {
            C0856c cVar = C0856c.INTERNAL_UNSUCCESS;
            dVar.getClass();
            dVar.f15762e = cVar;
            FaceTecFaceScanResultCallback faceTecFaceScanResultCallback = (FaceTecFaceScanResultCallback) this.f2686e;
            kotlin.jvm.internal.k.c(faceTecFaceScanResultCallback);
            faceTecFaceScanResultCallback.cancel();
            return;
        }
        C0856c cVar2 = C0856c.TIMEOUT;
        dVar.getClass();
        dVar.f15762e = cVar2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("userId", str);
            jSONObject.put("facemap", faceScanBase64);
            jSONObject.put("sessionId", faceTecSessionResult.getSessionId());
            String[] auditTrailCompressedBase64 = faceTecSessionResult.getAuditTrailCompressedBase64();
            kotlin.jvm.internal.k.e(auditTrailCompressedBase64, "getAuditTrailCompressedBase64(...)");
            if (auditTrailCompressedBase64.length != 0) {
                jSONObject.put("auditTrailImage", faceTecSessionResult.getAuditTrailCompressedBase64()[0]);
            }
            String[] lowQualityAuditTrailCompressedBase64 = faceTecSessionResult.getLowQualityAuditTrailCompressedBase64();
            kotlin.jvm.internal.k.e(lowQualityAuditTrailCompressedBase64, "getLowQualityAuditTrailCompressedBase64(...)");
            if (lowQualityAuditTrailCompressedBase64.length != 0) {
                jSONObject.put("lowQualityAuditTrailImage", faceTecSessionResult.getLowQualityAuditTrailCompressedBase64()[0]);
            }
        } catch (JSONException e9) {
            e9.printStackTrace();
            U8.a.f5785a.getClass();
            C1868e.g(new Object[0]);
            FaceTecFaceScanResultCallback faceTecFaceScanResultCallback2 = (FaceTecFaceScanResultCallback) this.f2686e;
            kotlin.jvm.internal.k.c(faceTecFaceScanResultCallback2);
            faceTecFaceScanResultCallback2.cancel();
        }
        int i6 = C1625I.f22463a;
        String jSONObject2 = jSONObject.toString();
        kotlin.jvm.internal.k.e(jSONObject2, "toString(...)");
        d8.k kVar = C1659y.f22632e;
        d7.h hVar = new d7.h(com.bumptech.glide.c.e(jSONObject2, C0252a.v("application/json; charset=utf-8")), new C1868e(this, 21));
        D8.a aVar = new D8.a(15);
        aVar.l(HttpHeaders.CONTENT_TYPE, "application/json");
        aVar.l("X-Device-Key", dVar.f15759b);
        String createFaceTecAPIUserAgentString = FaceTecSDK.createFaceTecAPIUserAgentString(faceTecSessionResult.getSessionId());
        kotlin.jvm.internal.k.e(createFaceTecAPIUserAgentString, "createFaceTecAPIUserAgentString(...)");
        aVar.l("User-Agent", createFaceTecAPIUserAgentString);
        aVar.A(dVar.f15760c + "api/v2/authenticate");
        aVar.p("POST", hVar);
        C1621E e10 = new C1621E(aVar);
        dVar.f15763f = "";
        C1619C i9 = d7.d.f15756g.i();
        kotlin.jvm.internal.k.c(i9);
        new o(i9, e10).c(new V2.n(this, eVar, 15));
    }

    public Object searchLokasi(String str, d dVar) {
        return C0540e2.y((MasookDB_Impl) this.f2683b, dVar, new k(str, 1), true, false);
    }

    public void t(String str, Bundle bundle) {
        CountDownLatch countDownLatch = (CountDownLatch) this.f2686e;
        if (countDownLatch != null && "_ae".equals(str)) {
            countDownLatch.countDown();
        }
    }

    public void u(FaceTecSessionResult faceTecSessionResult) {
        String str = (String) this.f2683b;
        e eVar = new e(this, 1);
        String faceScanBase64 = faceTecSessionResult.getFaceScanBase64();
        kotlin.jvm.internal.k.c(faceScanBase64);
        int length = faceScanBase64.length();
        d7.d dVar = (d7.d) this.f2684c;
        if (length == 0) {
            C0856c cVar = C0856c.INTERNAL_UNSUCCESS;
            dVar.getClass();
            dVar.f15762e = cVar;
            U8.a.f5785a.getClass();
            C1868e.j(new Object[0]);
            FaceTecFaceScanResultCallback faceTecFaceScanResultCallback = (FaceTecFaceScanResultCallback) this.f2686e;
            kotlin.jvm.internal.k.c(faceTecFaceScanResultCallback);
            faceTecFaceScanResultCallback.cancel();
            return;
        }
        C0856c cVar2 = C0856c.TIMEOUT;
        dVar.getClass();
        dVar.f15762e = cVar2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("userId", str);
            jSONObject.put("facemap", faceScanBase64);
            jSONObject.put("sessionId", faceTecSessionResult.getSessionId());
            String[] auditTrailCompressedBase64 = faceTecSessionResult.getAuditTrailCompressedBase64();
            kotlin.jvm.internal.k.e(auditTrailCompressedBase64, "getAuditTrailCompressedBase64(...)");
            if (auditTrailCompressedBase64.length != 0) {
                jSONObject.put("auditTrailImage", faceTecSessionResult.getAuditTrailCompressedBase64()[0]);
            }
            String[] lowQualityAuditTrailCompressedBase64 = faceTecSessionResult.getLowQualityAuditTrailCompressedBase64();
            kotlin.jvm.internal.k.e(lowQualityAuditTrailCompressedBase64, "getLowQualityAuditTrailCompressedBase64(...)");
            if (lowQualityAuditTrailCompressedBase64.length != 0) {
                jSONObject.put("lowQualityAuditTrailImage", faceTecSessionResult.getLowQualityAuditTrailCompressedBase64()[0]);
            }
        } catch (JSONException e9) {
            e9.printStackTrace();
            U8.a.f5785a.getClass();
            C1868e.g(new Object[0]);
            FaceTecFaceScanResultCallback faceTecFaceScanResultCallback2 = (FaceTecFaceScanResultCallback) this.f2686e;
            kotlin.jvm.internal.k.c(faceTecFaceScanResultCallback2);
            faceTecFaceScanResultCallback2.cancel();
        }
        int i6 = C1625I.f22463a;
        String jSONObject2 = jSONObject.toString();
        kotlin.jvm.internal.k.e(jSONObject2, "toString(...)");
        d8.k kVar = C1659y.f22632e;
        d7.h hVar = new d7.h(com.bumptech.glide.c.e(jSONObject2, C0252a.v("application/json; charset=utf-8")), new K4.c((Object) this, 27));
        D8.a aVar = new D8.a(15);
        aVar.l(HttpHeaders.CONTENT_TYPE, "application/json");
        aVar.l("X-Device-Key", dVar.f15759b);
        String createFaceTecAPIUserAgentString = FaceTecSDK.createFaceTecAPIUserAgentString(faceTecSessionResult.getSessionId());
        kotlin.jvm.internal.k.e(createFaceTecAPIUserAgentString, "createFaceTecAPIUserAgentString(...)");
        aVar.l("User-Agent", createFaceTecAPIUserAgentString);
        aVar.A(dVar.f15760c + "api/v2/enrollment?kode_organisasi=" + ((String) this.f2685d));
        aVar.p("POST", hVar);
        C1621E e10 = new C1621E(aVar);
        dVar.f15763f = "";
        C1619C i9 = d7.d.f15756g.i();
        kotlin.jvm.internal.k.c(i9);
        new o(i9, e10).c(new V2.n(this, eVar, 16));
    }

    public Object update(L5.h hVar, d dVar) {
        hVar.getClass();
        return C0540e2.y((MasookDB_Impl) this.f2683b, dVar, new q(this, hVar, 1), false, true);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: n8.d} */
    /* JADX WARNING: type inference failed for: r2v5, types: [n8.a] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0072 A[SYNTHETIC, Splitter:B:29:0x0072] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object v(N7.c r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof f0.Q
            if (r0 == 0) goto L_0x0013
            r0 = r8
            f0.Q r0 = (f0.Q) r0
            int r1 = r0.f16006h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f16006h = r1
            goto L_0x0018
        L_0x0013:
            f0.Q r0 = new f0.Q
            r0.<init>(r7, r8)
        L_0x0018:
            java.lang.Object r8 = r0.f16004f
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f16006h
            H7.r r3 = H7.r.f2055a
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L_0x0044
            if (r2 == r5) goto L_0x003b
            if (r2 != r4) goto L_0x0033
            n8.a r1 = r0.f16003e
            I4.w r0 = r0.f16002d
            com.bumptech.glide.c.p(r8)     // Catch:{ all -> 0x0031 }
            goto L_0x0081
        L_0x0031:
            r8 = move-exception
            goto L_0x0091
        L_0x0033:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x003b:
            n8.a r2 = r0.f16003e
            I4.w r5 = r0.f16002d
            com.bumptech.glide.c.p(r8)
            r8 = r2
            goto L_0x0064
        L_0x0044:
            com.bumptech.glide.c.p(r8)
            java.lang.Object r8 = r7.f2684c
            f8.n r8 = (f8.C0958n) r8
            boolean r8 = r8.P()
            if (r8 == 0) goto L_0x0052
            return r3
        L_0x0052:
            r0.f16002d = r7
            java.lang.Object r8 = r7.f2683b
            n8.d r8 = (n8.C1472d) r8
            r0.f16003e = r8
            r0.f16006h = r5
            java.lang.Object r2 = r8.b(r0)
            if (r2 != r1) goto L_0x0063
            return r1
        L_0x0063:
            r5 = r7
        L_0x0064:
            java.lang.Object r2 = r5.f2684c     // Catch:{ all -> 0x008f }
            f8.n r2 = (f8.C0958n) r2     // Catch:{ all -> 0x008f }
            boolean r2 = r2.P()     // Catch:{ all -> 0x008f }
            if (r2 == 0) goto L_0x0072
            r8.a(r6)
            return r3
        L_0x0072:
            r0.f16002d = r5     // Catch:{ all -> 0x008f }
            r0.f16003e = r8     // Catch:{ all -> 0x008f }
            r0.f16006h = r4     // Catch:{ all -> 0x008f }
            java.lang.Object r0 = r5.g(r0)     // Catch:{ all -> 0x008f }
            if (r0 != r1) goto L_0x007f
            return r1
        L_0x007f:
            r1 = r8
            r0 = r5
        L_0x0081:
            java.lang.Object r8 = r0.f2684c     // Catch:{ all -> 0x0031 }
            f8.n r8 = (f8.C0958n) r8     // Catch:{ all -> 0x0031 }
            r8.R(r3)     // Catch:{ all -> 0x0031 }
            r1.a(r6)
            return r3
        L_0x008c:
            r1 = r8
            r8 = r0
            goto L_0x0091
        L_0x008f:
            r0 = move-exception
            goto L_0x008c
        L_0x0091:
            r1.a(r6)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: I4.w.v(N7.c):java.lang.Object");
    }

    public void w(int i6) {
        ArrayList arrayList = new ArrayList();
        ((LinkedBlockingDeque) this.f2685d).drainTo(arrayList);
        Message obtain = Message.obtain((Handler) null, i6, 0, 0);
        kotlin.jvm.internal.k.e(obtain, "obtain(null, messageCode, 0, 0)");
        arrayList.add(obtain);
        C0966w.q(C0966w.b((L7.i) this.f2683b), (L7.i) null, (C0965v) null, new c0(this, arrayList, (d) null), 3);
    }

    public void x(FaceTecSessionResult faceTecSessionResult) {
        FaceTecSessionStatus status = faceTecSessionResult.getStatus();
        FaceTecSessionStatus faceTecSessionStatus = FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR;
        d7.d dVar = (d7.d) this.f2684c;
        if (status == faceTecSessionStatus) {
            C0856c cVar = C0856c.INTERNAL_UNSUCCESS;
            dVar.getClass();
            dVar.f15762e = cVar;
        } else if (faceTecSessionResult.getStatus() == FaceTecSessionStatus.TIMEOUT) {
            C0856c cVar2 = C0856c.TIMEOUT;
            dVar.getClass();
            dVar.f15762e = cVar2;
        } else if (faceTecSessionResult.getStatus() == FaceTecSessionStatus.NON_PRODUCTION_MODE_KEY_INVALID) {
            C0856c cVar3 = C0856c.NETWORK_ERROR;
            dVar.getClass();
            dVar.f15762e = cVar3;
        } else if (faceTecSessionResult.getStatus() == FaceTecSessionStatus.LOCKED_OUT) {
            C0856c cVar4 = C0856c.LOCKED_OUT;
            dVar.getClass();
            dVar.f15762e = cVar4;
        } else if (faceTecSessionResult.getStatus() == FaceTecSessionStatus.MISSING_GUIDANCE_IMAGES) {
            C0856c cVar5 = C0856c.MISSING_GUIDANCE_IMAGES;
            dVar.getClass();
            dVar.f15762e = cVar5;
        } else if (faceTecSessionResult.getStatus() == FaceTecSessionStatus.CONTEXT_SWITCH) {
            C0856c cVar6 = C0856c.CONTEXT_SWITCH;
            dVar.getClass();
            dVar.f15762e = cVar6;
        } else if (faceTecSessionResult.getStatus() == FaceTecSessionStatus.CAMERA_INITIALIZATION_ISSUE || faceTecSessionResult.getStatus() == FaceTecSessionStatus.CAMERA_PERMISSION_DENIED) {
            C0856c cVar7 = C0856c.CAMERA_ERROR;
            dVar.getClass();
            dVar.f15762e = cVar7;
        } else if (faceTecSessionResult.getStatus() == FaceTecSessionStatus.LANDSCAPE_MODE_NOT_ALLOWED || faceTecSessionResult.getStatus() == FaceTecSessionStatus.REVERSE_PORTRAIT_NOT_ALLOWED) {
            C0856c cVar8 = C0856c.PORTRAIT_MODE_REQUIRED;
            dVar.getClass();
            dVar.f15762e = cVar8;
        } else if (faceTecSessionResult.getStatus() == FaceTecSessionStatus.USER_CANCELLED || faceTecSessionResult.getStatus() == FaceTecSessionStatus.USER_CANCELLED_VIA_HARDWARE_BUTTON) {
            C0856c cVar9 = C0856c.USER_CANCELED;
            dVar.getClass();
            dVar.f15762e = cVar9;
        } else {
            C1868e eVar = U8.a.f5785a;
            Object[] objArr = {faceTecSessionResult.getStatus().toString()};
            eVar.getClass();
            C1868e.g(objArr);
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:59|60|71) */
    /* JADX WARNING: Code restructure failed: missing block: B:60:?, code lost:
        r6 = r0.f8737f;
        b3.C0389s0.l(r6);
        r6.f8421g.a("Error reading value from SharedPreferences. Value dropped");
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:59:0x0123 */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0095  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x011b A[Catch:{ NumberFormatException | JSONException -> 0x0123 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.os.Bundle y() {
        /*
            r15 = this;
            java.lang.Object r0 = r15.f2685d
            android.os.Bundle r0 = (android.os.Bundle) r0
            if (r0 == 0) goto L_0x0008
            goto L_0x014e
        L_0x0008:
            java.lang.Object r0 = r15.f2686e
            b3.h0 r0 = (b3.C0357h0) r0
            android.content.SharedPreferences r1 = r0.q()
            java.lang.Object r0 = r0.f2148b
            b3.s0 r0 = (b3.C0389s0) r0
            java.lang.Object r2 = r15.f2683b
            java.lang.String r2 = (java.lang.String) r2
            r3 = 0
            java.lang.String r1 = r1.getString(r2, r3)
            if (r1 == 0) goto L_0x0142
            android.os.Bundle r2 = new android.os.Bundle     // Catch:{ JSONException -> 0x0136 }
            r2.<init>()     // Catch:{ JSONException -> 0x0136 }
            org.json.JSONArray r4 = new org.json.JSONArray     // Catch:{ JSONException -> 0x0136 }
            r4.<init>(r1)     // Catch:{ JSONException -> 0x0136 }
            r1 = 0
            r5 = 0
        L_0x002b:
            int r6 = r4.length()     // Catch:{ JSONException -> 0x0136 }
            if (r5 >= r6) goto L_0x0133
            org.json.JSONObject r6 = r4.getJSONObject(r5)     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            java.lang.String r7 = "n"
            java.lang.String r7 = r6.getString(r7)     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            java.lang.String r8 = "t"
            java.lang.String r8 = r6.getString(r8)     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            int r9 = r8.hashCode()     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            r10 = 1
            r11 = 100
            r12 = 2
            r13 = 3
            r14 = 4
            if (r9 == r11) goto L_0x0086
            r11 = 108(0x6c, float:1.51E-43)
            if (r9 == r11) goto L_0x007c
            r11 = 115(0x73, float:1.61E-43)
            if (r9 == r11) goto L_0x0072
            r11 = 3352(0xd18, float:4.697E-42)
            if (r9 == r11) goto L_0x0068
            r11 = 3445(0xd75, float:4.827E-42)
            if (r9 == r11) goto L_0x005e
            goto L_0x0090
        L_0x005e:
            java.lang.String r9 = "la"
            boolean r9 = r8.equals(r9)
            if (r9 == 0) goto L_0x0090
            r9 = 4
            goto L_0x0091
        L_0x0068:
            java.lang.String r9 = "ia"
            boolean r9 = r8.equals(r9)
            if (r9 == 0) goto L_0x0090
            r9 = 3
            goto L_0x0091
        L_0x0072:
            java.lang.String r9 = "s"
            boolean r9 = r8.equals(r9)
            if (r9 == 0) goto L_0x0090
            r9 = 0
            goto L_0x0091
        L_0x007c:
            java.lang.String r9 = "l"
            boolean r9 = r8.equals(r9)
            if (r9 == 0) goto L_0x0090
            r9 = 2
            goto L_0x0091
        L_0x0086:
            java.lang.String r9 = "d"
            boolean r9 = r8.equals(r9)
            if (r9 == 0) goto L_0x0090
            r9 = 1
            goto L_0x0091
        L_0x0090:
            r9 = -1
        L_0x0091:
            java.lang.String r11 = "v"
            if (r9 == 0) goto L_0x011b
            if (r9 == r10) goto L_0x010f
            if (r9 == r12) goto L_0x0103
            if (r9 == r13) goto L_0x00d7
            if (r9 == r14) goto L_0x00ab
            b3.Y r6 = r0.f8737f     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            b3.C0389s0.l(r6)     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            b3.W r6 = r6.f8421g     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            java.lang.String r7 = "Unrecognized persisted bundle type. Type"
            r6.b(r8, r7)     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            goto L_0x012f
        L_0x00ab:
            com.google.android.gms.internal.measurement.M3.a()     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            b3.g r8 = r0.f8735d     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            b3.G r9 = b3.H.f8132R0     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            boolean r8 = r8.w(r3, r9)     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            if (r8 == 0) goto L_0x012f
            org.json.JSONArray r8 = new org.json.JSONArray     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            java.lang.String r6 = r6.getString(r11)     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            r8.<init>(r6)     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            int r6 = r8.length()     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            long[] r9 = new long[r6]     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            r10 = 0
        L_0x00c8:
            if (r10 >= r6) goto L_0x00d3
            long r11 = r8.optLong(r10)     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            r9[r10] = r11     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            int r10 = r10 + 1
            goto L_0x00c8
        L_0x00d3:
            r2.putLongArray(r7, r9)     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            goto L_0x012f
        L_0x00d7:
            com.google.android.gms.internal.measurement.M3.a()     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            b3.g r8 = r0.f8735d     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            b3.G r9 = b3.H.f8132R0     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            boolean r8 = r8.w(r3, r9)     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            if (r8 == 0) goto L_0x012f
            org.json.JSONArray r8 = new org.json.JSONArray     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            java.lang.String r6 = r6.getString(r11)     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            r8.<init>(r6)     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            int r6 = r8.length()     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            int[] r9 = new int[r6]     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            r10 = 0
        L_0x00f4:
            if (r10 >= r6) goto L_0x00ff
            int r11 = r8.optInt(r10)     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            r9[r10] = r11     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            int r10 = r10 + 1
            goto L_0x00f4
        L_0x00ff:
            r2.putIntArray(r7, r9)     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            goto L_0x012f
        L_0x0103:
            java.lang.String r6 = r6.getString(r11)     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            long r8 = java.lang.Long.parseLong(r6)     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            r2.putLong(r7, r8)     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            goto L_0x012f
        L_0x010f:
            java.lang.String r6 = r6.getString(r11)     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            double r8 = java.lang.Double.parseDouble(r6)     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            r2.putDouble(r7, r8)     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            goto L_0x012f
        L_0x011b:
            java.lang.String r6 = r6.getString(r11)     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            r2.putString(r7, r6)     // Catch:{ NumberFormatException | JSONException -> 0x0123 }
            goto L_0x012f
        L_0x0123:
            b3.Y r6 = r0.f8737f     // Catch:{ JSONException -> 0x0136 }
            b3.C0389s0.l(r6)     // Catch:{ JSONException -> 0x0136 }
            b3.W r6 = r6.f8421g     // Catch:{ JSONException -> 0x0136 }
            java.lang.String r7 = "Error reading value from SharedPreferences. Value dropped"
            r6.a(r7)     // Catch:{ JSONException -> 0x0136 }
        L_0x012f:
            int r5 = r5 + 1
            goto L_0x002b
        L_0x0133:
            r15.f2685d = r2     // Catch:{ JSONException -> 0x0136 }
            goto L_0x0142
        L_0x0136:
            b3.Y r0 = r0.f8737f
            b3.C0389s0.l(r0)
            java.lang.String r1 = "Error loading bundle from SharedPreferences. Values will be lost"
            b3.W r0 = r0.f8421g
            r0.a(r1)
        L_0x0142:
            java.lang.Object r0 = r15.f2685d
            android.os.Bundle r0 = (android.os.Bundle) r0
            if (r0 != 0) goto L_0x014e
            java.lang.Object r0 = r15.f2684c
            android.os.Bundle r0 = (android.os.Bundle) r0
            r15.f2685d = r0
        L_0x014e:
            android.os.Bundle r0 = new android.os.Bundle
            java.lang.Object r1 = r15.f2685d
            android.os.Bundle r1 = (android.os.Bundle) r1
            I2.D.g(r1)
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: I4.w.y():android.os.Bundle");
    }

    public C0582n z(w wVar, C0633x1... x1VarArr) {
        C0582n nVar = C0582n.f13587f0;
        for (C0633x1 u9 : x1VarArr) {
            nVar = O3.b.u(u9);
            O2.a.y((w) this.f2685d);
            if ((nVar instanceof C0587o) || (nVar instanceof C0577m)) {
                nVar = ((C0611t) this.f2683b).c(wVar, nVar);
            }
        }
        return nVar;
    }

    public /* synthetic */ w(Object obj, Object obj2, Object obj3, Object obj4, int i6) {
        this.f2682a = i6;
        this.f2683b = obj;
        this.f2684c = obj2;
        this.f2685d = obj3;
        this.f2686e = obj4;
    }

    public w(w wVar, C0611t tVar) {
        this.f2682a = 12;
        this.f2685d = new HashMap();
        this.f2686e = new HashMap();
        this.f2683b = wVar;
        this.f2684c = tVar;
    }

    public Object update(f fVar, d dVar) {
        fVar.getClass();
        return C0540e2.y((MasookDB_Impl) this.f2683b, dVar, new K5.j(this, fVar, 1), false, true);
    }

    public w(C0357h0 h0Var, String str) {
        this.f2682a = 10;
        Objects.requireNonNull(h0Var);
        this.f2686e = h0Var;
        D.d(str);
        this.f2683b = str;
        this.f2684c = new Bundle();
    }

    public Object insert(ArrayList arrayList, d dVar) {
        switch (this.f2682a) {
            case 4:
                arrayList.getClass();
                return C0540e2.y((MasookDB_Impl) this.f2683b, dVar, new K5.d(this, arrayList, 3), false, true);
            default:
                arrayList.getClass();
                return C0540e2.y((MasookDB_Impl) this.f2683b, dVar, new K5.d(this, arrayList, 4), false, true);
        }
    }

    public w(d7.d dVar, String str, String str2) {
        this.f2682a = 13;
        kotlin.jvm.internal.k.f(dVar, "zoomManagedSession");
        this.f2684c = dVar;
        this.f2683b = str;
        this.f2685d = str2;
    }

    public w(C0964u uVar, B7.b bVar, C0892J j) {
        this.f2682a = 15;
        this.f2683b = uVar;
        this.f2684c = j;
        this.f2685d = h8.c.a(Integer.MAX_VALUE, (h8.d) null, 6);
        this.f2686e = new C1867d(24);
        X x = (X) uVar.n().u(C0962s.f16272b);
        if (x != null) {
            x.d(new C0.b((Object) bVar, (Object) this, 3));
        }
    }

    public Object delete(L5.h hVar, d dVar) {
        hVar.getClass();
        return C0540e2.y((MasookDB_Impl) this.f2683b, dVar, new q(this, hVar, 0), false, true);
    }

    public void removeSystemIdInfo(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f2683b;
        workDatabase_Impl.b();
        l1.i iVar = (l1.i) this.f2686e;
        h a3 = iVar.a();
        a3.g(1, str);
        try {
            workDatabase_Impl.c();
            a3.M();
            workDatabase_Impl.t();
            workDatabase_Impl.g();
            iVar.f(a3);
        } catch (Throwable th) {
            iVar.f(a3);
            throw th;
        }
    }

    public Object delete(f fVar, d dVar) {
        fVar.getClass();
        return C0540e2.y((MasookDB_Impl) this.f2683b, dVar, new K5.j(this, fVar, 0), false, true);
    }

    public w(WorkDatabase_Impl workDatabase_Impl, int i6) {
        this.f2682a = i6;
        switch (i6) {
            case 26:
                this.f2683b = workDatabase_Impl;
                this.f2684c = new C1390c(workDatabase_Impl, 4);
                this.f2685d = new l1.i(workDatabase_Impl, 2);
                this.f2686e = new l1.i(workDatabase_Impl, 3);
                return;
            default:
                this.f2683b = workDatabase_Impl;
                this.f2684c = new C1390c(workDatabase_Impl, 2);
                this.f2685d = new l1.i(workDatabase_Impl, 0);
                this.f2686e = new l1.i(workDatabase_Impl, 1);
                return;
        }
    }

    public w(MasookDB_Impl masookDB_Impl, int i6) {
        this.f2682a = i6;
        switch (i6) {
            case 5:
                this.f2683b = masookDB_Impl;
                this.f2684c = new K5.e(5);
                this.f2685d = new l(2);
                this.f2686e = new l(3);
                return;
            default:
                this.f2683b = masookDB_Impl;
                this.f2684c = new K5.e(3);
                this.f2685d = new l(0);
                this.f2686e = new l(1);
                return;
        }
    }

    public w(ExecutorService executorService) {
        this.f2682a = 29;
        this.f2685d = new Handler(Looper.getMainLooper());
        this.f2686e = new H2.m(this, 4);
        I0.Y y8 = new I0.Y(executorService);
        this.f2683b = y8;
        this.f2684c = C0966w.j(y8);
    }

    public w(L7.i iVar) {
        this.f2682a = 6;
        kotlin.jvm.internal.k.f(iVar, "backgroundDispatcher");
        this.f2683b = iVar;
        this.f2685d = new LinkedBlockingDeque(20);
        this.f2686e = new C0063u(this, 1);
    }

    public w(C1867d dVar, TimeUnit timeUnit) {
        this.f2682a = 16;
        this.f2685d = new Object();
        this.f2683b = dVar;
        this.f2684c = timeUnit;
    }

    public w(x xVar) {
        Bundle bundle;
        int i6;
        ArrayList arrayList;
        Notification.Action.Builder builder;
        Bundle bundle2;
        int i9;
        x xVar2 = xVar;
        this.f2682a = 2;
        new ArrayList();
        this.f2686e = new Bundle();
        this.f2685d = xVar2;
        Context context = xVar2.f2128a;
        this.f2683b = context;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 26) {
            this.f2684c = A.a(context, xVar2.f2143q);
        } else {
            this.f2684c = new Notification.Builder(xVar2.f2128a);
        }
        Notification notification = xVar2.f2145s;
        ((Notification.Builder) this.f2684c).setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, (RemoteViews) null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(xVar2.f2132e).setContentText(xVar2.f2133f).setContentInfo((CharSequence) null).setContentIntent(xVar2.f2134g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent((PendingIntent) null, (notification.flags & 128) == 0 ? false : true).setNumber(xVar2.f2136i).setProgress(0, 0, false);
        int i11 = 23;
        if (i10 < 23) {
            Notification.Builder builder2 = (Notification.Builder) this.f2684c;
            IconCompat iconCompat = xVar2.f2135h;
            builder2.setLargeIcon(iconCompat == null ? null : iconCompat.c());
        } else {
            Notification.Builder builder3 = (Notification.Builder) this.f2684c;
            IconCompat iconCompat2 = xVar2.f2135h;
            C0033b.f(builder3, iconCompat2 == null ? null : iconCompat2.g(context));
        }
        ((Notification.Builder) this.f2684c).setSubText((CharSequence) null).setUsesChronometer(false).setPriority(xVar2.j);
        Iterator it = xVar2.f2129b.iterator();
        while (it.hasNext()) {
            I.r rVar = (I.r) it.next();
            int i12 = Build.VERSION.SDK_INT;
            if (rVar.f2118b == null && (i9 = rVar.f2121e) != 0) {
                rVar.f2118b = IconCompat.b(i9);
            }
            IconCompat iconCompat3 = rVar.f2118b;
            PendingIntent pendingIntent = rVar.f2123g;
            CharSequence charSequence = rVar.f2122f;
            if (i12 >= i11) {
                builder = C0033b.a(iconCompat3 != null ? iconCompat3.g((Context) null) : null, charSequence, pendingIntent);
            } else {
                builder = new Notification.Action.Builder(iconCompat3 != null ? iconCompat3.d() : 0, charSequence, pendingIntent);
            }
            Bundle bundle3 = rVar.f2117a;
            if (bundle3 != null) {
                bundle2 = new Bundle(bundle3);
            } else {
                bundle2 = new Bundle();
            }
            boolean z9 = rVar.f2119c;
            bundle2.putBoolean("android.support.allowGeneratedReplies", z9);
            if (i12 >= 24) {
                I.z.b(builder, z9);
            }
            bundle2.putInt("android.support.action.semanticAction", 0);
            if (i12 >= 28) {
                B.a(builder);
            }
            if (i12 >= 29) {
                C0039h.e(builder);
            }
            if (i12 >= 31) {
                C.a(builder);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", rVar.f2120d);
            builder.addExtras(bundle2);
            ((Notification.Builder) this.f2684c).addAction(builder.build());
            i11 = 23;
        }
        Bundle bundle4 = xVar2.f2140n;
        if (bundle4 != null) {
            ((Bundle) this.f2686e).putAll(bundle4);
        }
        int i13 = Build.VERSION.SDK_INT;
        ((Notification.Builder) this.f2684c).setShowWhen(xVar2.f2137k);
        ((Notification.Builder) this.f2684c).setLocalOnly(xVar2.f2139m);
        ((Notification.Builder) this.f2684c).setGroup((String) null);
        ((Notification.Builder) this.f2684c).setSortKey((String) null);
        ((Notification.Builder) this.f2684c).setGroupSummary(false);
        ((Notification.Builder) this.f2684c).setCategory((String) null);
        ((Notification.Builder) this.f2684c).setColor(xVar2.f2141o);
        ((Notification.Builder) this.f2684c).setVisibility(xVar2.f2142p);
        ((Notification.Builder) this.f2684c).setPublicVersion((Notification) null);
        ((Notification.Builder) this.f2684c).setSound(notification.sound, notification.audioAttributes);
        ArrayList<String> arrayList2 = xVar2.f2146t;
        ArrayList arrayList3 = xVar2.f2130c;
        if (i13 < 28) {
            if (arrayList3 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(arrayList3.size());
                Iterator it2 = arrayList3.iterator();
                if (it2.hasNext()) {
                    throw A1.c.f(it2);
                }
            }
            if (arrayList != null) {
                if (arrayList2 == null) {
                    arrayList2 = arrayList;
                } else {
                    u.f fVar = new u.f(arrayList2.size() + arrayList.size());
                    fVar.addAll(arrayList);
                    fVar.addAll(arrayList2);
                    arrayList2 = new ArrayList<>(fVar);
                }
            }
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            for (String addPerson : arrayList2) {
                ((Notification.Builder) this.f2684c).addPerson(addPerson);
            }
        }
        ArrayList arrayList4 = xVar2.f2131d;
        if (arrayList4.size() > 0) {
            if (xVar2.f2140n == null) {
                xVar2.f2140n = new Bundle();
            }
            Bundle bundle5 = xVar2.f2140n.getBundle("android.car.EXTENSIONS");
            bundle5 = bundle5 == null ? new Bundle() : bundle5;
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            for (int i14 = 0; i14 < arrayList4.size(); i14++) {
                String num = Integer.toString(i14);
                I.r rVar2 = (I.r) arrayList4.get(i14);
                Bundle bundle8 = new Bundle();
                if (rVar2.f2118b == null && (i6 = rVar2.f2121e) != 0) {
                    rVar2.f2118b = IconCompat.b(i6);
                }
                IconCompat iconCompat4 = rVar2.f2118b;
                bundle8.putInt("icon", iconCompat4 != null ? iconCompat4.d() : 0);
                bundle8.putCharSequence("title", rVar2.f2122f);
                bundle8.putParcelable("actionIntent", rVar2.f2123g);
                Bundle bundle9 = rVar2.f2117a;
                if (bundle9 != null) {
                    bundle = new Bundle(bundle9);
                } else {
                    bundle = new Bundle();
                }
                bundle.putBoolean("android.support.allowGeneratedReplies", rVar2.f2119c);
                bundle8.putBundle("extras", bundle);
                bundle8.putParcelableArray("remoteInputs", (Parcelable[]) null);
                bundle8.putBoolean("showsUserInterface", rVar2.f2120d);
                bundle8.putInt("semanticAction", 0);
                bundle7.putBundle(num, bundle8);
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            if (xVar2.f2140n == null) {
                xVar2.f2140n = new Bundle();
            }
            xVar2.f2140n.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) this.f2686e).putBundle("android.car.EXTENSIONS", bundle6);
        }
        int i15 = Build.VERSION.SDK_INT;
        if (i15 >= 24) {
            ((Notification.Builder) this.f2684c).setExtras(xVar2.f2140n);
            I.z.c((Notification.Builder) this.f2684c);
        }
        if (i15 >= 26) {
            A.b((Notification.Builder) this.f2684c);
            A.d((Notification.Builder) this.f2684c);
            A.e((Notification.Builder) this.f2684c);
            A.f((Notification.Builder) this.f2684c);
            A.c((Notification.Builder) this.f2684c);
            if (!TextUtils.isEmpty(xVar2.f2143q)) {
                ((Notification.Builder) this.f2684c).setSound((Uri) null).setDefaults(0).setLights(0, 0, 0).setVibrate((long[]) null);
            }
        }
        if (i15 >= 28) {
            Iterator it3 = arrayList3.iterator();
            if (it3.hasNext()) {
                throw A1.c.f(it3);
            }
        }
        if (i15 >= 29) {
            C0039h.c((Notification.Builder) this.f2684c, xVar2.f2144r);
            C0039h.d((Notification.Builder) this.f2684c);
        }
    }

    public w(Typeface typeface, C1479b bVar) {
        int i6;
        int i9;
        this.f2682a = 28;
        this.f2686e = typeface;
        this.f2683b = bVar;
        this.f2685d = new n0.p(1024);
        int a3 = bVar.a(6);
        if (a3 != 0) {
            int i10 = a3 + bVar.f3200a;
            i6 = ((ByteBuffer) bVar.f3203d).getInt(((ByteBuffer) bVar.f3203d).getInt(i10) + i10);
        } else {
            i6 = 0;
        }
        this.f2684c = new char[(i6 * 2)];
        int a7 = bVar.a(6);
        if (a7 != 0) {
            int i11 = a7 + bVar.f3200a;
            i9 = ((ByteBuffer) bVar.f3203d).getInt(((ByteBuffer) bVar.f3203d).getInt(i11) + i11);
        } else {
            i9 = 0;
        }
        for (int i12 = 0; i12 < i9; i12++) {
            n0.s sVar = new n0.s(this, i12);
            C1478a c9 = sVar.c();
            int a9 = c9.a(4);
            Character.toChars(a9 != 0 ? ((ByteBuffer) c9.f3203d).getInt(a9 + c9.f3200a) : 0, (char[]) this.f2684c, i12 * 2);
            K.b("invalid metadata codepoint length", sVar.b() > 0);
            ((n0.p) this.f2685d).a(sVar, 0, sVar.b() - 1);
        }
    }

    public w(int i6) {
        this.f2682a = i6;
        switch (i6) {
            case 1:
                this.f2683b = new U.c(10);
                this.f2684c = new u.i(0);
                this.f2685d = new ArrayList();
                this.f2686e = new HashSet();
                return;
            case 3:
                ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new C0112b(0));
                this.f2684c = new HashMap();
                this.f2685d = new ReferenceQueue();
                this.f2683b = newSingleThreadExecutor;
                newSingleThreadExecutor.execute(new E2.e((Object) this, 7));
                return;
            case 7:
                this.f2685d = new ArrayList();
                this.f2686e = new ArrayList();
                return;
            case 8:
                this.f2683b = new u.i(0);
                this.f2684c = new SparseArray();
                this.f2685d = new g();
                this.f2686e = new u.i(0);
                return;
            case 11:
                C0611t tVar = new C0611t(0);
                this.f2683b = tVar;
                w wVar = new w((w) null, tVar);
                this.f2685d = wVar;
                this.f2684c = wVar.D();
                C0624v2 v2Var = new C0624v2(1);
                this.f2686e = v2Var;
                wVar.F("require", new o4(v2Var));
                ((HashMap) v2Var.f13659a).put("internal.platform", C0538e0.f13516a);
                wVar.F("runtime.counter", new C0547g(Double.valueOf(0.0d)));
                return;
            default:
                this.f2683b = null;
                this.f2684c = null;
                this.f2685d = null;
                this.f2686e = new ArrayDeque();
                return;
        }
    }

    public w(Context context, ActionMode.Callback callback) {
        this.f2682a = 27;
        this.f2684c = context;
        this.f2683b = callback;
        this.f2685d = new ArrayList();
        this.f2686e = new u.i(0);
    }

    public w(MediaBrowserServiceCompat mediaBrowserServiceCompat) {
        this.f2682a = 9;
        this.f2686e = mediaBrowserServiceCompat;
        this.f2683b = new ArrayList();
    }

    public w(C1182x xVar) {
        this.f2682a = 24;
        this.f2683b = xVar;
        this.f2684c = null;
        this.f2685d = null;
        this.f2686e = null;
    }

    public w(C1182x xVar, byte[] bArr) {
        this.f2682a = 24;
        this.f2683b = xVar;
        this.f2684c = bArr;
        this.f2685d = null;
        this.f2686e = null;
    }

    public w(M m4, List list) {
        this.f2682a = 14;
        this.f2686e = m4;
        this.f2683b = C1473e.a();
        this.f2684c = C0966w.a();
        this.f2685d = I7.n.p0(list);
    }
}
