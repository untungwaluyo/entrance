package L8;

import A3.x;
import F5.j;
import H0.H;
import H0.Z;
import H0.y0;
import H1.f;
import H2.k;
import I2.C0081m;
import I2.S;
import I2.r;
import I7.n;
import L7.d;
import P3.c;
import R8.C0170f;
import R8.C0172h;
import R8.C0187x;
import S.b;
import V.C0195e;
import V2.C;
import V2.C0218c;
import V2.l;
import W6.a;
import Y2.e;
import android.content.ClipData;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.view.ContentInfo;
import android.view.MenuItem;
import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.RecyclerView;
import b3.C0356h;
import b3.C0369l0;
import b3.C0389s0;
import b3.D0;
import b3.W;
import b3.Y;
import com.google.android.material.navigation.NavigationView;
import f3.C0927d;
import f3.C0929f;
import f3.C0930g;
import f3.C0933j;
import f3.C0939p;
import f8.C0965v;
import f8.C0966w;
import g4.C0976a;
import g6.C0997m;
import h4.p;
import h4.q;
import i8.C1127F;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import id.masook.masookpersonal.ui.MainActivity;
import id.masook.masookpersonal.ui.preferensi.PreferensiActivity;
import id.masook.personal.kotabaru.R;
import j6.C1299d;
import j8.C1305c;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import k8.u;
import n6.C1454g;
import n6.C1465r;
import o.i;
import org.json.JSONException;
import org.json.JSONObject;
import y1.C1867d;

public final class h implements i, C0927d, j, y0, k, c, f, C0170f, b, C0195e, C0930g, C0929f, f4.b, C0976a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3855a;

    /* renamed from: b  reason: collision with root package name */
    public Object f3856b;

    public /* synthetic */ h(Object obj, int i6) {
        this.f3855a = i6;
        this.f3856b = obj;
    }

    public static String E(String str, Bundle bundle) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (String next : bundle.keySet()) {
            jSONObject2.put(next, bundle.get(next));
        }
        jSONObject.put("name", str);
        jSONObject.put("parameters", jSONObject2);
        return jSONObject.toString();
    }

    public void A(int i6, int i9) {
        ((H) this.f3856b).f1582a.f(i6, i9);
    }

    public d1.i B(l1.j jVar) {
        kotlin.jvm.internal.k.f(jVar, "id");
        return (d1.i) ((LinkedHashMap) this.f3856b).remove(jVar);
    }

    public List C(String str) {
        kotlin.jvm.internal.k.f(str, "workSpecId");
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f3856b;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (kotlin.jvm.internal.k.a(((l1.j) entry.getKey()).f20361a, str)) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        for (l1.j remove : linkedHashMap2.keySet()) {
            linkedHashMap.remove(remove);
        }
        return n.p0(linkedHashMap2.values());
    }

    public void D(int i6) {
        RecyclerView recyclerView = (RecyclerView) this.f3856b;
        View childAt = recyclerView.getChildAt(i6);
        if (childAt != null) {
            RecyclerView.L(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i6);
    }

    public d1.i F(l1.j jVar) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f3856b;
        Object obj = linkedHashMap.get(jVar);
        if (obj == null) {
            obj = new d1.i(jVar);
            linkedHashMap.put(jVar, obj);
        }
        return (d1.i) obj;
    }

    public void G(int i6, String str, List list, boolean z9, boolean z10) {
        W w7;
        int i9 = i6 - 1;
        C0369l0 l0Var = (C0369l0) this.f3856b;
        if (i9 == 0) {
            Y y8 = ((C0389s0) l0Var.f2148b).f8737f;
            C0389s0.l(y8);
            w7 = y8.f8427n;
        } else if (i9 != 1) {
            if (i9 == 3) {
                Y y9 = ((C0389s0) l0Var.f2148b).f8737f;
                C0389s0.l(y9);
                w7 = y9.f8428o;
            } else if (i9 != 4) {
                Y y10 = ((C0389s0) l0Var.f2148b).f8737f;
                C0389s0.l(y10);
                w7 = y10.f8426m;
            } else if (z9) {
                Y y11 = ((C0389s0) l0Var.f2148b).f8737f;
                C0389s0.l(y11);
                w7 = y11.f8424k;
            } else if (!z10) {
                Y y12 = ((C0389s0) l0Var.f2148b).f8737f;
                C0389s0.l(y12);
                w7 = y12.f8425l;
            } else {
                Y y13 = ((C0389s0) l0Var.f2148b).f8737f;
                C0389s0.l(y13);
                w7 = y13.j;
            }
        } else if (z9) {
            Y y14 = ((C0389s0) l0Var.f2148b).f8737f;
            C0389s0.l(y14);
            w7 = y14.f8422h;
        } else if (!z10) {
            Y y15 = ((C0389s0) l0Var.f2148b).f8737f;
            C0389s0.l(y15);
            w7 = y15.f8423i;
        } else {
            Y y16 = ((C0389s0) l0Var.f2148b).f8737f;
            C0389s0.l(y16);
            w7 = y16.f8421g;
        }
        int size = list.size();
        if (size == 1) {
            w7.b(list.get(0), str);
        } else if (size == 2) {
            w7.c(list.get(0), list.get(1), str);
        } else if (size != 3) {
            w7.a(str);
        } else {
            w7.d(str, list.get(0), list.get(1), list.get(2));
        }
    }

    public void H(D0 d02, int i6) {
        C0356h hVar = C0356h.UNSET;
        if (i6 != -30) {
            if (i6 != -20) {
                if (i6 == -10) {
                    hVar = C0356h.MANIFEST;
                } else if (i6 != 0) {
                    if (i6 == 30) {
                        hVar = C0356h.INITIALIZATION;
                    }
                }
            }
            hVar = C0356h.API;
        } else {
            hVar = C0356h.TCF;
        }
        ((EnumMap) this.f3856b).put(d02, hVar);
    }

    public void I(D0 d02, C0356h hVar) {
        ((EnumMap) this.f3856b).put(d02, hVar);
    }

    public Object a() {
        return ((O3.f) this.f3856b).f4490a;
    }

    public void b() {
        Parcel g5;
        try {
            S s3 = (S) ((C0081m) this.f3856b);
            g5 = s3.g();
            s3.f5270h.transact(2, g5, (Parcel) null, 1);
            g5.recycle();
        } catch (RemoteException unused) {
        } catch (Throwable th) {
            g5.recycle();
            throw th;
        }
    }

    public ClipData c() {
        return ((ContentInfo) this.f3856b).getClip();
    }

    public void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.f3856b;
        if (contentProviderClient != null) {
            contentProviderClient.release();
        }
    }

    public void d(p pVar) {
        this.f3856b = pVar;
        Log.isLoggable("FirebaseCrashlytics", 3);
    }

    public Cursor e(Uri uri, String[] strArr, String[] strArr2) {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.f3856b;
        if (contentProviderClient == null) {
            return null;
        }
        try {
            return contentProviderClient.query(uri, strArr, "query = ?", strArr2, (String) null, (CancellationSignal) null);
        } catch (RemoteException unused) {
            return null;
        }
    }

    public void f(byte[] bArr, Object obj, MessageDigest messageDigest) {
        Long l5 = (Long) obj;
        messageDigest.update(bArr);
        synchronized (((ByteBuffer) this.f3856b)) {
            ((ByteBuffer) this.f3856b).position(0);
            messageDigest.update(((ByteBuffer) this.f3856b).putLong(l5.longValue()).array());
        }
    }

    public int g() {
        H0.Y y8 = (H0.Y) this.f3856b;
        return y8.f1610o - y8.C();
    }

    public Object h(C0187x xVar) {
        C0172h hVar = new C0172h(xVar);
        xVar.n0(new K4.c((Object) hVar, 14));
        return hVar;
    }

    public /* bridge */ /* synthetic */ void i(Object obj) {
        Void voidR = (Void) obj;
        ((C0930g) this.f3856b).b();
    }

    public int j(View view) {
        ((H0.Y) this.f3856b).getClass();
        return (view.getTop() - ((Z) view.getLayoutParams()).f1612b.top) - ((Z) view.getLayoutParams()).topMargin;
    }

    public int k() {
        return ((ContentInfo) this.f3856b).getFlags();
    }

    public ContentInfo l() {
        return (ContentInfo) this.f3856b;
    }

    public Type m() {
        return (Type) this.f3856b;
    }

    public boolean n(o.k kVar, MenuItem menuItem) {
        String str;
        x xVar = ((NavigationView) this.f3856b).j;
        if (xVar == null) {
            return false;
        }
        int i6 = MainActivity.f17631U;
        kotlin.jvm.internal.k.f(menuItem, "menuItem");
        int itemId = menuItem.getItemId();
        MainActivity mainActivity = ((C1299d) xVar).f19708a;
        if (itemId == R.id.switch_organisasi) {
            boolean z9 = mainActivity.f17638H;
            K6.f fVar = new K6.f();
            try {
                Bundle bundle = new Bundle();
                bundle.putString("intentName", "homeFragment");
                bundle.putBoolean("isInternetAvailable", z9);
                fVar.V(bundle);
            } catch (Exception e9) {
                e9.printStackTrace();
            }
            a.s(mainActivity, fVar);
        } else if (itemId == R.id.sinkron_data) {
            try {
                if (mainActivity.f17638H) {
                    C1465r s3 = mainActivity.s();
                    Organisasi h5 = mainActivity.u().h();
                    if (h5 != null) {
                        str = h5.getOrganisasiKode();
                    } else {
                        str = null;
                    }
                    s3.g(String.valueOf(str));
                    mainActivity.H();
                    C0966w.q(f8.S.f16216a, (L7.i) null, (C0965v) null, new j6.j(mainActivity, (d) null), 3);
                    mainActivity.A(new C1454g());
                } else {
                    String string = mainActivity.getString(R.string.noInternetServices);
                    kotlin.jvm.internal.k.e(string, "getString(...)");
                    a.g(mainActivity, string);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        } else if (itemId == R.id.btn_show_guide) {
            android.support.v4.media.session.i.e(mainActivity, "https://bantuan.masook.id/");
        } else if (itemId == R.id.btn_prefrensi) {
            try {
                mainActivity.startActivity(new Intent(mainActivity, PreferensiActivity.class));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        } else if (itemId == R.id.btnGrupTelegram) {
            try {
                android.support.v4.media.session.i.e(mainActivity, "https://t.me/tanyajawabmasook001");
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
        C0997m mVar = mainActivity.f17633C;
        if (mVar != null) {
            ((DrawerLayout) mVar.f16646d).d(false);
            return true;
        }
        kotlin.jvm.internal.k.m("binding");
        throw null;
    }

    public View o(int i6) {
        return ((H0.Y) this.f3856b).u(i6);
    }

    public int p() {
        return ((H0.Y) this.f3856b).F();
    }

    /* JADX INFO: finally extract failed */
    public void q(Object obj, Object obj2) {
        switch (this.f3855a) {
            case 9:
                C0933j jVar = (C0933j) obj2;
                K2.a aVar = (K2.a) ((K2.d) obj).t();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(aVar.f5271i);
                int i6 = S2.b.f5272a;
                r rVar = (r) this.f3856b;
                if (rVar == null) {
                    obtain.writeInt(0);
                } else {
                    obtain.writeInt(1);
                    rVar.writeToParcel(obtain, 0);
                }
                try {
                    aVar.f5270h.transact(1, obtain, (Parcel) null, 1);
                    obtain.recycle();
                    jVar.a((Object) null);
                    return;
                } catch (Throwable th) {
                    obtain.recycle();
                    throw th;
                }
            default:
                C c9 = (C) ((l) obj).t();
                V2.f fVar = new V2.f(0, (C0933j) obj2);
                Parcel g5 = c9.g();
                C0218c.b(g5, (e) this.f3856b);
                g5.writeStrongBinder(fVar);
                g5.writeString((String) null);
                c9.P(g5, 63);
                return;
        }
    }

    public int r() {
        return ((ContentInfo) this.f3856b).getSource();
    }

    public int s(View view) {
        ((H0.Y) this.f3856b).getClass();
        return view.getBottom() + ((Z) view.getLayoutParams()).f1612b.bottom + ((Z) view.getLayoutParams()).bottomMargin;
    }

    public void t(String str, Bundle bundle) {
        p pVar = (p) this.f3856b;
        if (pVar != null) {
            try {
                h4.r rVar = pVar.f16985a;
                rVar.getClass();
                rVar.f17003o.f17438a.a(new q(rVar, System.currentTimeMillis() - rVar.f16993d, "$A$:" + E(str, bundle), 0));
            } catch (JSONException unused) {
            }
        }
    }

    public String toString() {
        switch (this.f3855a) {
            case 16:
                return "ContentInfoCompat{" + ((ContentInfo) this.f3856b) + "}";
            case 22:
                StringBuilder sb = new StringBuilder("1");
                for (D0 d02 : D0.values()) {
                    C0356h hVar = (C0356h) ((EnumMap) this.f3856b).get(d02);
                    if (hVar == null) {
                        hVar = C0356h.UNSET;
                    }
                    sb.append(hVar.f8582a);
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public void u(C0939p pVar) {
        ((CountDownLatch) this.f3856b).countDown();
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x001f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void w(I0.f0 r5, N7.c r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof I0.C0068z
            if (r0 == 0) goto L_0x0013
            r0 = r6
            I0.z r0 = (I0.C0068z) r0
            int r1 = r0.f2422f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f2422f = r1
            goto L_0x0018
        L_0x0013:
            I0.z r0 = new I0.z
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.f2420d
            int r1 = r0.f2422f
            r2 = 1
            if (r1 == 0) goto L_0x0032
            if (r1 == r2) goto L_0x0029
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0029:
            com.bumptech.glide.c.p(r6)
            A1.a r5 = new A1.a
            r5.<init>()
            throw r5
        L_0x0032:
            com.bumptech.glide.c.p(r6)
            r0.f2422f = r2
            java.lang.Object r6 = r4.f3856b
            i8.F r6 = (i8.C1127F) r6
            r6.b(r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: L8.h.w(I0.f0, N7.c):void");
    }

    public synchronized void x() {
        ((SharedPreferences) this.f3856b).edit().clear().commit();
    }

    public void y(Set set) {
        C1127F f9;
        Object h5;
        int[] iArr;
        int i6;
        kotlin.jvm.internal.k.f(set, "tableIds");
        if (!set.isEmpty()) {
            do {
                f9 = (C1127F) this.f3856b;
                h5 = f9.h();
                int[] iArr2 = (int[]) h5;
                int length = iArr2.length;
                iArr = new int[length];
                for (int i9 = 0; i9 < length; i9++) {
                    if (set.contains(Integer.valueOf(i9))) {
                        i6 = iArr2[i9] + 1;
                    } else {
                        i6 = iArr2[i9];
                    }
                    iArr[i9] = i6;
                }
                u uVar = C1305c.f19737b;
                if (h5 == null) {
                    h5 = uVar;
                }
            } while (!f9.i(h5, iArr));
        }
    }

    public void z(int i6, int i9) {
        ((H) this.f3856b).f1582a.e(i6, i9);
    }

    public h(C0369l0 l0Var) {
        this.f3855a = 23;
        Objects.requireNonNull(l0Var);
        this.f3856b = l0Var;
    }

    public h(C1867d dVar, V2.n nVar) {
        this.f3855a = 20;
        this.f3856b = nVar;
        dVar.E(new Y3.b(this));
    }

    public h(EnumMap enumMap) {
        this.f3855a = 22;
        EnumMap enumMap2 = new EnumMap(D0.class);
        this.f3856b = enumMap2;
        enumMap2.putAll(enumMap);
    }

    public h(byte b9, int i6) {
        this.f3855a = i6;
        switch (i6) {
            case 12:
                this.f3856b = ByteBuffer.allocate(8);
                return;
            case 15:
                this.f3856b = null;
                return;
            case 22:
                this.f3856b = new EnumMap(D0.class);
                return;
            case 25:
                this.f3856b = new HashMap();
                return;
            case 26:
                this.f3856b = new LinkedHashMap();
                return;
            case 29:
                return;
            default:
                this.f3856b = new d2.j(500);
                return;
        }
    }

    public h(Context context) {
        boolean isEmpty;
        this.f3855a = 8;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
        this.f3856b = sharedPreferences;
        File file = new File(K.e.h(context), "com.google.android.gms.appid-no-backup");
        if (!file.exists()) {
            try {
                if (file.createNewFile()) {
                    synchronized (this) {
                        isEmpty = sharedPreferences.getAll().isEmpty();
                    }
                    if (!isEmpty) {
                        x();
                    }
                }
            } catch (IOException e9) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    e9.getMessage();
                }
            }
        }
    }

    public void v(o.k kVar) {
    }

    public h(Context context, Uri uri) {
        this.f3855a = 14;
        this.f3856b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public h(ContentInfo contentInfo) {
        this.f3855a = 16;
        contentInfo.getClass();
        this.f3856b = B1.i.m(contentInfo);
    }

    public h(int i6) {
        this.f3855a = 7;
        this.f3856b = new C1127F(new int[i6]);
    }
}
