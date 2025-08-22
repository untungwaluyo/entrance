package K4;

import A1.a;
import A3.q;
import H0.C0017o;
import H0.U;
import H0.Y;
import H0.Z;
import H0.o0;
import H0.y0;
import I4.w;
import L8.h;
import Q1.m;
import Q1.n;
import R8.C0168d;
import R8.C0171g;
import R8.C0172h;
import R8.C0175k;
import R8.C0181q;
import R8.P;
import S.b;
import S4.B;
import U6.g;
import V.C0193c;
import V.C0196f;
import V7.l;
import a5.C0263a;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContentInfo;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import b3.C0336a0;
import b3.C0389s0;
import b3.K1;
import b3.O1;
import b3.R0;
import com.facetec.sdk.FaceTecFaceScanResultCallback;
import com.google.android.gms.internal.measurement.A1;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import d5.e;
import d7.f;
import f8.C0952h;
import g6.C0997m;
import id.masook.masookpersonal.data.remote.api.APIServices;
import id.masook.masookpersonal.ui.MainActivity;
import id.masook.personal.kotabaru.R;
import j6.C1299d;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.MissingFormatArgumentException;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.d;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;
import n6.C1454g;
import o.i;
import org.json.JSONArray;
import org.json.JSONException;
import q8.C1621E;
import q8.C1628L;
import q8.C1632P;
import q8.C1636b;
import v6.C1802c;
import y1.C1868e;

public final class c implements i, y0, e, P3.c, C1636b, n, C0171g, b, C0175k, C0193c, O1, C0336a0, f {

    /* renamed from: c  reason: collision with root package name */
    public static volatile c f3542c;

    /* renamed from: d  reason: collision with root package name */
    public static c f3543d;

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3544a;

    /* renamed from: b  reason: collision with root package name */
    public Object f3545b;

    public /* synthetic */ c(Object obj, int i6) {
        this.f3544a = i6;
        this.f3545b = obj;
    }

    public static boolean G(Bundle bundle) {
        if ("1".equals(bundle.getString("gcm.n.e")) || "1".equals(bundle.getString("gcm.n.e".replace("gcm.n.", "gcm.notification.")))) {
            return true;
        }
        return false;
    }

    public static void N(String str) {
        if (str.startsWith("gcm.n.")) {
            str.substring(6);
        }
    }

    public Object[] A(String str) {
        JSONArray y8 = y(str.concat("_loc_args"));
        if (y8 == null) {
            return null;
        }
        int length = y8.length();
        String[] strArr = new String[length];
        for (int i6 = 0; i6 < length; i6++) {
            strArr[i6] = y8.optString(i6);
        }
        return strArr;
    }

    public String B(String str) {
        return E(str.concat("_loc_key"));
    }

    public String C(Resources resources, String str, String str2) {
        String E9 = E(str2);
        if (!TextUtils.isEmpty(E9)) {
            return E9;
        }
        String B9 = B(str2);
        if (TextUtils.isEmpty(B9)) {
            return null;
        }
        int identifier = resources.getIdentifier(B9, "string", str);
        if (identifier == 0) {
            N(str2.concat("_loc_key"));
            return null;
        }
        Object[] A9 = A(str2);
        if (A9 == null) {
            return resources.getString(identifier);
        }
        try {
            return resources.getString(identifier, A9);
        } catch (MissingFormatArgumentException unused) {
            N(str2);
            Arrays.toString(A9);
            return null;
        }
    }

    public Set D() {
        Set unmodifiableSet;
        synchronized (((HashSet) this.f3545b)) {
            unmodifiableSet = Collections.unmodifiableSet((HashSet) this.f3545b);
        }
        return unmodifiableSet;
    }

    public String E(String str) {
        String str2;
        Bundle bundle = (Bundle) this.f3545b;
        if (!bundle.containsKey(str) && str.startsWith("gcm.n.")) {
            if (!str.startsWith("gcm.n.")) {
                str2 = str;
            } else {
                str2 = str.replace("gcm.n.", "gcm.notification.");
            }
            if (bundle.containsKey(str2)) {
                str = str2;
            }
        }
        return bundle.getString(str);
    }

    public long[] F() {
        JSONArray y8 = y("gcm.n.vibrate_timings");
        if (y8 == null) {
            return null;
        }
        try {
            if (y8.length() > 1) {
                int length = y8.length();
                long[] jArr = new long[length];
                for (int i6 = 0; i6 < length; i6++) {
                    jArr[i6] = y8.optLong(i6);
                }
                return jArr;
            }
            throw new JSONException("vibrateTimings have invalid length");
        } catch (NumberFormatException | JSONException unused) {
            y8.toString();
            return null;
        }
    }

    public L1.b H() {
        L1.b bVar;
        synchronized (((ArrayDeque) this.f3545b)) {
            bVar = (L1.b) ((ArrayDeque) this.f3545b).poll();
        }
        if (bVar == null) {
            return new L1.b();
        }
        return bVar;
    }

    public void I(L1.b bVar) {
        synchronized (((ArrayDeque) this.f3545b)) {
            if (((ArrayDeque) this.f3545b).size() < 10) {
                ((ArrayDeque) this.f3545b).offer(bVar);
            }
        }
    }

    public Bundle J() {
        Bundle bundle = (Bundle) this.f3545b;
        Bundle bundle2 = new Bundle(bundle);
        for (String next : bundle.keySet()) {
            if (!next.startsWith("google.c.a.") && !next.equals("from")) {
                bundle2.remove(next);
            }
        }
        return bundle2;
    }

    public void K() {
        synchronized (this.f3545b) {
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x003c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void L(H0.o0 r9, H0.U r10, H0.U r11) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.f3545b
            androidx.recyclerview.widget.RecyclerView r0 = (androidx.recyclerview.widget.RecyclerView) r0
            r0.getClass()
            r1 = 0
            r9.o(r1)
            H0.V r1 = r0.f7742L
            r2 = r1
            H0.o r2 = (H0.C0017o) r2
            if (r10 == 0) goto L_0x002b
            r2.getClass()
            int r4 = r10.f1585a
            int r6 = r11.f1585a
            if (r4 != r6) goto L_0x0021
            int r1 = r10.f1586b
            int r3 = r11.f1586b
            if (r1 == r3) goto L_0x002b
        L_0x0021:
            int r5 = r10.f1586b
            int r7 = r11.f1586b
            r3 = r9
            boolean r9 = r2.g(r3, r4, r5, r6, r7)
            goto L_0x003a
        L_0x002b:
            r2.l(r9)
            android.view.View r10 = r9.f1737a
            r11 = 0
            r10.setAlpha(r11)
            java.util.ArrayList r10 = r2.f1727i
            r10.add(r9)
            r9 = 1
        L_0x003a:
            if (r9 == 0) goto L_0x003f
            r0.V()
        L_0x003f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: K4.c.L(H0.o0, H0.U, H0.U):void");
    }

    public void M(o0 o0Var, U u9, U u10) {
        int i6;
        int i9;
        boolean z9;
        RecyclerView recyclerView = (RecyclerView) this.f3545b;
        recyclerView.f7758c.l(o0Var);
        recyclerView.h(o0Var);
        o0Var.o(false);
        C0017o oVar = (C0017o) recyclerView.f7742L;
        oVar.getClass();
        int i10 = u9.f1585a;
        int i11 = u9.f1586b;
        View view = o0Var.f1737a;
        if (u10 == null) {
            i6 = view.getLeft();
        } else {
            i6 = u10.f1585a;
        }
        int i12 = i6;
        if (u10 == null) {
            i9 = view.getTop();
        } else {
            i9 = u10.f1586b;
        }
        int i13 = i9;
        if (o0Var.i() || (i10 == i12 && i11 == i13)) {
            oVar.l(o0Var);
            oVar.f1726h.add(o0Var);
            z9 = true;
        } else {
            view.layout(i12, i13, view.getWidth() + i12, view.getHeight() + i13);
            z9 = oVar.g(o0Var, i10, i11, i12, i13);
        }
        if (z9) {
            recyclerView.V();
        }
    }

    public Object a() {
        O3.e eVar = (O3.e) ((P3.c) this.f3545b).a();
        if (eVar != null) {
            return eVar;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }

    public void b(String str, String str2, Bundle bundle) {
        boolean isEmpty = TextUtils.isEmpty(str);
        R0 r02 = (R0) this.f3545b;
        if (isEmpty) {
            ((C0389s0) r02.f2148b).f8741k.getClass();
            r02.r("auto", "_err", bundle, true, true, System.currentTimeMillis());
            return;
        }
        r02.getClass();
        throw new IllegalStateException("Unexpected call on client side");
    }

    public C0196f build() {
        return new C0196f(new h(((ContentInfo.Builder) this.f3545b).build()));
    }

    public long c(long j) {
        if (j < 0) {
            return 0;
        }
        long j5 = j;
        while (j5 > 0) {
            InputStream inputStream = (InputStream) this.f3545b;
            long skip = inputStream.skip(j5);
            if (skip > 0) {
                j5 -= skip;
            } else if (inputStream.read() == -1) {
                break;
            } else {
                j5--;
            }
        }
        return j - j5;
    }

    public void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.f3545b;
        if (contentProviderClient != null) {
            contentProviderClient.release();
        }
    }

    public void d(long j, long j5) {
        FaceTecFaceScanResultCallback faceTecFaceScanResultCallback = (FaceTecFaceScanResultCallback) ((w) this.f3545b).f2686e;
        k.c(faceTecFaceScanResultCallback);
        faceTecFaceScanResultCallback.uploadProgress(((float) j) / ((float) j5));
    }

    public Cursor e(Uri uri, String[] strArr, String[] strArr2) {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.f3545b;
        if (contentProviderClient == null) {
            return null;
        }
        try {
            return contentProviderClient.query(uri, strArr, "query = ?", strArr2, (String) null, (CancellationSignal) null);
        } catch (RemoteException unused) {
            return null;
        }
    }

    public /* synthetic */ void f(String str, int i6, IOException iOException, byte[] bArr, Map map) {
        ((K1) this.f3545b).z(str, i6, iOException, bArr, map);
    }

    public int g() {
        Y y8 = (Y) this.f3545b;
        return y8.f1609n - y8.E();
    }

    public int h(byte[] bArr, int i6) {
        int i9 = 0;
        int i10 = 0;
        while (i9 < i6 && (i10 = ((InputStream) this.f3545b).read(bArr, i9, i6 - i9)) != -1) {
            i9 += i10;
        }
        if (i9 != 0 || i10 != -1) {
            return i9;
        }
        throw new m();
    }

    public short i() {
        int read = ((InputStream) this.f3545b).read();
        if (read != -1) {
            return (short) read;
        }
        throw new m();
    }

    public int j(View view) {
        ((Y) this.f3545b).getClass();
        return (view.getLeft() - ((Z) view.getLayoutParams()).f1612b.left) - ((Z) view.getLayoutParams()).leftMargin;
    }

    public Object k(Object obj) {
        C1632P p5 = (C1632P) obj;
        C0263a aVar = new C0263a(p5.charStream());
        aVar.C0(2);
        try {
            Object b9 = ((B) this.f3545b).b(aVar);
            if (aVar.z0() == 10) {
                return b9;
            }
            throw new RuntimeException("JSON document was not fully consumed.");
        } finally {
            p5.close();
        }
    }

    public void l(C0168d dVar, P p5) {
        switch (this.f3544a) {
            case 14:
                C1628L l5 = p5.f5164a;
                C0172h hVar = (C0172h) this.f3545b;
                if (l5.f22492p) {
                    hVar.complete(p5.f5165b);
                    return;
                } else {
                    hVar.completeExceptionally(new a(p5));
                    return;
                }
            default:
                k.f(dVar, "call");
                C1628L l7 = p5.f5164a;
                C0952h hVar2 = (C0952h) this.f3545b;
                if (l7.f22492p) {
                    Object obj = p5.f5165b;
                    if (obj == null) {
                        C1621E x = dVar.x();
                        x.getClass();
                        d a3 = u.a(C0181q.class);
                        Object cast = A1.k(a3).cast(x.f22454e.get(a3));
                        k.c(cast);
                        hVar2.h(com.bumptech.glide.c.f(new NullPointerException("Response from " + APIServices.class.getName() + '.' + ((C0181q) cast).f5199b.getName() + " was null but response body type was declared as non-null")));
                        return;
                    }
                    hVar2.h(obj);
                    return;
                }
                hVar2.h(com.bumptech.glide.c.f(new a(p5)));
                return;
        }
    }

    public int m() {
        return (i() << 8) | i();
    }

    public boolean n(o.k kVar, MenuItem menuItem) {
        int i6;
        q qVar = ((BottomNavigationView) this.f3545b).f121e;
        if (qVar == null) {
            return false;
        }
        int i9 = MainActivity.f17631U;
        k.f(menuItem, "menuItem");
        TypedValue typedValue = new TypedValue();
        MainActivity mainActivity = ((C1299d) qVar).f19708a;
        if (mainActivity.getTheme().resolveAttribute(16843499, typedValue, true)) {
            i6 = TypedValue.complexToDimensionPixelSize(typedValue.data, mainActivity.getResources().getDisplayMetrics());
        } else {
            i6 = 56;
        }
        C0997m mVar = mainActivity.f17633C;
        if (mVar != null) {
            ViewGroup.LayoutParams layoutParams = ((FrameLayout) mVar.f16652k).getLayoutParams();
            k.d(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int itemId = menuItem.getItemId();
            if (itemId == R.id.menuHome) {
                W6.a.f6250c = "0";
                C0997m mVar2 = mainActivity.f17633C;
                if (mVar2 != null) {
                    ((ImageView) mVar2.f16647e).setVisibility(0);
                    C0997m mVar3 = mainActivity.f17633C;
                    if (mVar3 != null) {
                        ((ConstraintLayout) mVar3.f16651i).setVisibility(0);
                        C0997m mVar4 = mainActivity.f17633C;
                        if (mVar4 != null) {
                            ((Toolbar) ((C1868e) mVar4.f16653l).f24377b).setVisibility(0);
                            mainActivity.v().setTextColor(K.e.c(mainActivity.v().getContext(), R.color.colorWhite));
                            marginLayoutParams.topMargin = i6;
                            mainActivity.f17642L = 0;
                            mainActivity.E();
                            mainActivity.A(new C1454g());
                            return false;
                        }
                        k.m("binding");
                        throw null;
                    }
                    k.m("binding");
                    throw null;
                }
                k.m("binding");
                throw null;
            } else if (itemId == R.id.menuCuti) {
                mainActivity.f17642L = 1;
                mainActivity.t().setVisibility(8);
                marginLayoutParams.topMargin = 0;
                C0997m mVar5 = mainActivity.f17633C;
                if (mVar5 != null) {
                    ((ImageView) mVar5.f16647e).setVisibility(8);
                    C0997m mVar6 = mainActivity.f17633C;
                    if (mVar6 != null) {
                        ((ConstraintLayout) mVar6.f16651i).setVisibility(8);
                        C0997m mVar7 = mainActivity.f17633C;
                        if (mVar7 != null) {
                            ((Toolbar) ((C1868e) mVar7.f16653l).f24377b).setVisibility(8);
                            mainActivity.v().setTextColor(K.e.c(mainActivity.v().getContext(), R.color.colorBlack));
                            mainActivity.v().setText(mainActivity.getString(R.string.cuti_karyawan));
                            mainActivity.w().setVisibility(8);
                            mainActivity.A(new C1802c());
                            return false;
                        }
                        k.m("binding");
                        throw null;
                    }
                    k.m("binding");
                    throw null;
                }
                k.m("binding");
                throw null;
            } else if (itemId == R.id.menuUpload) {
                W6.a.f6250c = "0";
                C0997m mVar8 = mainActivity.f17633C;
                if (mVar8 != null) {
                    ((ImageView) mVar8.f16647e).setVisibility(8);
                    C0997m mVar9 = mainActivity.f17633C;
                    if (mVar9 != null) {
                        ((ConstraintLayout) mVar9.f16651i).setVisibility(8);
                        C0997m mVar10 = mainActivity.f17633C;
                        if (mVar10 != null) {
                            ((Toolbar) ((C1868e) mVar10.f16653l).f24377b).setVisibility(8);
                            marginLayoutParams.topMargin = 0;
                            mainActivity.f17642L = 3;
                            mainActivity.t().setVisibility(8);
                            mainActivity.v().setText(mainActivity.getString(R.string.menu_upload_presensi));
                            mainActivity.v().setTextColor(K.e.c(mainActivity.v().getContext(), R.color.colorBlack));
                            mainActivity.w().setVisibility(8);
                            mainActivity.A(new g());
                            return false;
                        }
                        k.m("binding");
                        throw null;
                    }
                    k.m("binding");
                    throw null;
                }
                k.m("binding");
                throw null;
            } else if (itemId != R.id.menuHistory) {
                return true;
            } else {
                W6.a.f6250c = "0";
                C0997m mVar11 = mainActivity.f17633C;
                if (mVar11 != null) {
                    ((ImageView) mVar11.f16647e).setVisibility(8);
                    C0997m mVar12 = mainActivity.f17633C;
                    if (mVar12 != null) {
                        ((ConstraintLayout) mVar12.f16651i).setVisibility(8);
                        C0997m mVar13 = mainActivity.f17633C;
                        if (mVar13 != null) {
                            ((Toolbar) ((C1868e) mVar13.f16653l).f24377b).setVisibility(8);
                            marginLayoutParams.topMargin = 0;
                            mainActivity.f17642L = 4;
                            mainActivity.t().setVisibility(8);
                            mainActivity.v().setText(mainActivity.getString(R.string.menu_history_presensi));
                            mainActivity.v().setTextColor(K.e.c(mainActivity.v().getContext(), R.color.colorBlack));
                            mainActivity.w().setVisibility(8);
                            mainActivity.A(new I6.k());
                            return false;
                        }
                        k.m("binding");
                        throw null;
                    }
                    k.m("binding");
                    throw null;
                }
                k.m("binding");
                throw null;
            }
        } else {
            k.m("binding");
            throw null;
        }
    }

    public View o(int i6) {
        return ((Y) this.f3545b).u(i6);
    }

    public int p() {
        return ((Y) this.f3545b).D();
    }

    public void q(Uri uri) {
        ((ContentInfo.Builder) this.f3545b).setLinkUri(uri);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x00c5, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public q8.C1621E r(q8.C1633Q r7, q8.C1628L r8) {
        /*
            r6 = this;
            java.lang.String r7 = "Bearer "
            java.lang.String r0 = "Bearer "
            java.lang.Object r1 = r6.f3545b
            C.c r1 = (C.c) r1
            java.lang.Object r1 = r1.f463b
            M5.c r1 = (M5.c) r1
            java.lang.String r1 = r1.a()
            r2 = 0
            if (r1 != 0) goto L_0x0014
            return r2
        L_0x0014:
            monitor-enter(r6)
            java.lang.Object r3 = r6.f3545b     // Catch:{ all -> 0x0068 }
            C.c r3 = (C.c) r3     // Catch:{ all -> 0x0068 }
            java.lang.Object r3 = r3.f463b     // Catch:{ all -> 0x0068 }
            M5.c r3 = (M5.c) r3     // Catch:{ all -> 0x0068 }
            java.lang.String r3 = r3.a()     // Catch:{ all -> 0x0068 }
            q8.E r4 = r8.f22478a     // Catch:{ all -> 0x0068 }
            java.lang.String r5 = "Authorization"
            java.lang.String r4 = r4.a(r5)     // Catch:{ all -> 0x0068 }
            if (r4 == 0) goto L_0x00c4
            boolean r1 = kotlin.jvm.internal.k.a(r3, r1)     // Catch:{ all -> 0x0068 }
            if (r1 != 0) goto L_0x006a
            q8.E r7 = r8.f22478a     // Catch:{ all -> 0x0068 }
            D8.a r7 = r7.b()     // Catch:{ all -> 0x0068 }
            java.lang.String r8 = "Authorization"
            java.lang.Object r1 = r7.f672d     // Catch:{ all -> 0x0068 }
            Y1.e r1 = (Y1.e) r1     // Catch:{ all -> 0x0068 }
            r1.m(r8)     // Catch:{ all -> 0x0068 }
            java.lang.String r8 = "Accept"
            java.lang.Object r1 = r7.f672d     // Catch:{ all -> 0x0068 }
            Y1.e r1 = (Y1.e) r1     // Catch:{ all -> 0x0068 }
            r1.m(r8)     // Catch:{ all -> 0x0068 }
            java.lang.String r8 = "Authorization"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0068 }
            r1.<init>(r0)     // Catch:{ all -> 0x0068 }
            r1.append(r3)     // Catch:{ all -> 0x0068 }
            java.lang.String r0 = r1.toString()     // Catch:{ all -> 0x0068 }
            r7.g(r8, r0)     // Catch:{ all -> 0x0068 }
            java.lang.String r8 = "Accept"
            java.lang.String r0 = "application/json"
            r7.g(r8, r0)     // Catch:{ all -> 0x0068 }
            q8.E r8 = new q8.E     // Catch:{ all -> 0x0068 }
            r8.<init>(r7)     // Catch:{ all -> 0x0068 }
            monitor-exit(r6)
            return r8
        L_0x0068:
            r7 = move-exception
            goto L_0x00c6
        L_0x006a:
            java.lang.Object r0 = r6.f3545b     // Catch:{ all -> 0x0068 }
            C.c r0 = (C.c) r0     // Catch:{ all -> 0x0068 }
            O5.b r1 = new O5.b     // Catch:{ all -> 0x0068 }
            r1.<init>(r0, r2)     // Catch:{ all -> 0x0068 }
            L7.j r0 = L7.j.f3822a     // Catch:{ all -> 0x0068 }
            java.lang.Object r0 = f8.C0966w.u(r0, r1)     // Catch:{ all -> 0x0068 }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0068 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0068 }
            if (r0 == 0) goto L_0x00c4
            java.lang.Object r0 = r6.f3545b     // Catch:{ all -> 0x0068 }
            C.c r0 = (C.c) r0     // Catch:{ all -> 0x0068 }
            java.lang.Object r0 = r0.f463b     // Catch:{ all -> 0x0068 }
            M5.c r0 = (M5.c) r0     // Catch:{ all -> 0x0068 }
            java.lang.String r0 = r0.a()     // Catch:{ all -> 0x0068 }
            q8.E r8 = r8.f22478a     // Catch:{ all -> 0x0068 }
            D8.a r8 = r8.b()     // Catch:{ all -> 0x0068 }
            java.lang.String r1 = "Authorization"
            java.lang.Object r2 = r8.f672d     // Catch:{ all -> 0x0068 }
            Y1.e r2 = (Y1.e) r2     // Catch:{ all -> 0x0068 }
            r2.m(r1)     // Catch:{ all -> 0x0068 }
            java.lang.String r1 = "Accept"
            java.lang.Object r2 = r8.f672d     // Catch:{ all -> 0x0068 }
            Y1.e r2 = (Y1.e) r2     // Catch:{ all -> 0x0068 }
            r2.m(r1)     // Catch:{ all -> 0x0068 }
            java.lang.String r1 = "Authorization"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0068 }
            r2.<init>(r7)     // Catch:{ all -> 0x0068 }
            r2.append(r0)     // Catch:{ all -> 0x0068 }
            java.lang.String r7 = r2.toString()     // Catch:{ all -> 0x0068 }
            r8.g(r1, r7)     // Catch:{ all -> 0x0068 }
            java.lang.String r7 = "Accept"
            java.lang.String r0 = "application/json"
            r8.g(r7, r0)     // Catch:{ all -> 0x0068 }
            q8.E r7 = new q8.E     // Catch:{ all -> 0x0068 }
            r7.<init>(r8)     // Catch:{ all -> 0x0068 }
            monitor-exit(r6)
            return r7
        L_0x00c4:
            monitor-exit(r6)
            return r2
        L_0x00c6:
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: K4.c.r(q8.Q, q8.L):q8.E");
    }

    public int s(View view) {
        ((Y) this.f3545b).getClass();
        return view.getRight() + ((Z) view.getLayoutParams()).f1612b.right + ((Z) view.getLayoutParams()).rightMargin;
    }

    public void setExtras(Bundle bundle) {
        ((ContentInfo.Builder) this.f3545b).setExtras(bundle);
    }

    public void t(C0168d dVar, Throwable th) {
        switch (this.f3544a) {
            case 14:
                ((C0172h) this.f3545b).completeExceptionally(th);
                return;
            default:
                k.f(dVar, "call");
                ((C0952h) this.f3545b).h(com.bumptech.glide.c.f(th));
                return;
        }
    }

    public void u(int i6) {
        ((ContentInfo.Builder) this.f3545b).setFlags(i6);
    }

    public boolean w(String str) {
        String E9 = E(str);
        if ("1".equals(E9) || Boolean.parseBoolean(E9)) {
            return true;
        }
        return false;
    }

    public Integer x(String str) {
        String E9 = E(str);
        if (TextUtils.isEmpty(E9)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(E9));
        } catch (NumberFormatException unused) {
            N(str);
            return null;
        }
    }

    public JSONArray y(String str) {
        String E9 = E(str);
        if (TextUtils.isEmpty(E9)) {
            return null;
        }
        try {
            return new JSONArray(E9);
        } catch (JSONException unused) {
            N(str);
            return null;
        }
    }

    public int[] z() {
        JSONArray y8 = y("gcm.n.light_settings");
        if (y8 == null) {
            return null;
        }
        int[] iArr = new int[3];
        try {
            if (y8.length() == 3) {
                int parseColor = Color.parseColor(y8.optString(0));
                if (parseColor != -16777216) {
                    iArr[0] = parseColor;
                    iArr[1] = y8.optInt(1);
                    iArr[2] = y8.optInt(2);
                    return iArr;
                }
                throw new IllegalArgumentException("Transparent color is invalid");
            }
            throw new JSONException("lightSettings don't have all three fields");
        } catch (JSONException unused) {
            y8.toString();
            return null;
        } catch (IllegalArgumentException e9) {
            y8.toString();
            e9.getMessage();
            return null;
        }
    }

    public c(R0 r02) {
        this.f3544a = 23;
        Objects.requireNonNull(r02);
        this.f3545b = r02;
    }

    public c(S4.n nVar, B b9) {
        this.f3544a = 17;
        this.f3545b = b9;
    }

    public c(int i6) {
        Handler handler;
        Handler handler2;
        this.f3544a = i6;
        switch (i6) {
            case 6:
                this.f3545b = new Object();
                new Handler(Looper.getMainLooper(), new E2.m(this, 1));
                return;
            case 8:
                this.f3545b = new ArrayDeque();
                return;
            case 9:
                return;
            case 20:
                this.f3545b = new AtomicReference((Object) null);
                return;
            case 26:
                Looper mainLooper = Looper.getMainLooper();
                if (Build.VERSION.SDK_INT >= 28) {
                    handler = N.a.a(mainLooper);
                } else {
                    Class<Handler> cls = Handler.class;
                    try {
                        handler2 = cls.getDeclaredConstructor(new Class[]{Looper.class, Handler.Callback.class, Boolean.TYPE}).newInstance(new Object[]{mainLooper, null, Boolean.TRUE});
                    } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
                        handler2 = new Handler(mainLooper);
                    } catch (InvocationTargetException e9) {
                        Throwable cause = e9.getCause();
                        if (cause instanceof RuntimeException) {
                            throw ((RuntimeException) cause);
                        } else if (cause instanceof Error) {
                            throw ((Error) cause);
                        } else {
                            throw new RuntimeException(cause);
                        }
                    }
                    handler = handler2;
                }
                this.f3545b = handler;
                return;
            case 28:
                this.f3545b = new C1868e(23);
                return;
            default:
                this.f3545b = new HashSet();
                return;
        }
    }

    public c(l lVar) {
        this.f3544a = 29;
        this.f3545b = (kotlin.jvm.internal.l) lVar;
    }

    public void v(o.k kVar) {
    }

    public c(Bundle bundle) {
        this.f3544a = 7;
        if (bundle != null) {
            this.f3545b = new Bundle(bundle);
            return;
        }
        throw new NullPointerException("data");
    }

    public c(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f3544a = 19;
        if (Build.VERSION.SDK_INT >= 25) {
            this.f3545b = new X.f(uri, clipDescription, uri2);
        } else {
            this.f3545b = new C.c(uri, clipDescription, uri2, 17);
        }
    }

    public c(Context context, Uri uri) {
        this.f3544a = 16;
        this.f3545b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public c(ClipData clipData, int i6) {
        this.f3544a = 18;
        this.f3545b = B1.i.k(clipData, i6);
    }
}
