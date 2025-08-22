package K5;

import C3.f;
import H0.C0007e;
import H1.k;
import H7.g;
import I0.N;
import I0.O;
import I0.Y;
import I4.C0094h;
import J1.z;
import L5.l;
import L8.i;
import P0.e;
import P1.b;
import P3.c;
import Q0.a;
import Q1.C;
import Q1.C0150b;
import Q1.C0152d;
import Q1.q;
import Q1.y;
import R8.C0168d;
import R8.C0170f;
import R8.C0171g;
import R8.C0176l;
import R8.C0187x;
import R8.P;
import R8.X;
import S0.d;
import V2.j;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.lifecycle.C0312k;
import androidx.lifecycle.C0316o;
import c1.K;
import com.facebook.stetho.websocket.CloseCodes;
import com.google.android.gms.internal.measurement.C0540e2;
import d2.m;
import e2.C0866d;
import f3.C0927d;
import f3.C0933j;
import f3.C0939p;
import f8.C0952h;
import f8.C0966w;
import id.masook.masookpersonal.data.local.db.MasookDB_Impl;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import k8.C1377d;
import q8.C1628L;
import q8.C1643i;
import u.C1746a;
import u.C1747b;
import u8.o;
import v7.C1806a;
import w.C1807a;

public class h implements g, n, r, t, u, x, d, c, C0927d, k, q, C0170f, C0171g, C1643i, H2.k, j {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3554a;

    /* renamed from: b  reason: collision with root package name */
    public Object f3555b;

    /* renamed from: c  reason: collision with root package name */
    public Object f3556c;

    public /* synthetic */ h(int i6, boolean z9) {
        this.f3554a = i6;
    }

    public static String H(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        int length = str.length();
        while (length > 0 && Character.isWhitespace(str.charAt(length - 1))) {
            length--;
        }
        return str.substring(0, length);
    }

    public static String r(int i6) {
        StringBuffer stringBuffer = new StringBuffer(i6);
        for (int i9 = 0; i9 < i6; i9++) {
            stringBuffer.append(' ');
        }
        return stringBuffer.toString();
    }

    public static C s(ImageDecoder.Source source, int i6, int i9, H1.h hVar) {
        Drawable j = ImageDecoder.decodeDrawable(source, new b(i6, i9, hVar));
        if (f.x(j)) {
            return new C(f.i(j), 2);
        }
        throw new IOException("Received unexpected drawable type for animated image, failing: " + j);
    }

    public static int w(String str) {
        int indexOf = str.indexOf(10, 0);
        int i6 = 74;
        if ((indexOf != -1 && indexOf <= 74) || ((indexOf = str.indexOf(9, 0)) != -1 && indexOf <= 74)) {
            return indexOf + 1;
        }
        if (74 >= str.length()) {
            return -1;
        }
        int i9 = 74;
        while (i9 >= 0 && (r6 = str.charAt(i9)) != ' ' && r6 != 10 && r6 != 13) {
            i9--;
        }
        if (i9 > 0) {
            return i9;
        }
        while (i6 <= str.length() && (r1 = str.charAt(i6)) != ' ' && r1 != 10 && r1 != 13) {
            i6++;
        }
        if (i6 == str.length()) {
            return -1;
        }
        return i6;
    }

    public void A(Bundle bundle) {
        a aVar = (a) this.f3555b;
        if (!aVar.f4670e) {
            aVar.a();
        }
        e eVar = aVar.f4666a;
        if (eVar.h().f7642d.compareTo(C0316o.f7629d) >= 0) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + eVar.h().f7642d).toString());
        } else if (!aVar.f4672g) {
            Bundle bundle2 = null;
            if (bundle != null && bundle.containsKey("androidx.lifecycle.BundlableSavedStateRegistry.key")) {
                bundle2 = O3.b.m("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle);
            }
            aVar.f4671f = bundle2;
            aVar.f4672g = true;
        } else {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
    }

    public void B(Bundle bundle) {
        a aVar = (a) this.f3555b;
        Bundle c9 = com.bumptech.glide.c.c((g[]) Arrays.copyOf(new g[0], 0));
        Bundle bundle2 = aVar.f4671f;
        if (bundle2 != null) {
            c9.putAll(bundle2);
        }
        synchronized (aVar.f4668c) {
            for (Map.Entry entry : aVar.f4669d.entrySet()) {
                String str = (String) entry.getKey();
                Bundle a3 = ((P0.d) entry.getValue()).a();
                kotlin.jvm.internal.k.f(str, "key");
                c9.putBundle(str, a3);
            }
        }
        if (!c9.isEmpty()) {
            bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", c9);
        }
    }

    public synchronized i C() {
        i iVar;
        iVar = (i) this.f3555b;
        if (iVar != null) {
            i iVar2 = iVar.f3860c;
            this.f3555b = iVar2;
            if (iVar2 == null) {
                this.f3556c = null;
            }
        }
        return iVar;
    }

    public synchronized i D() {
        try {
            if (((i) this.f3555b) == null) {
                wait((long) CloseCodes.NORMAL_CLOSURE);
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
        return C();
    }

    public void E(PrintWriter printWriter, K8.f fVar) {
        StringBuffer stringBuffer = new StringBuffer();
        String r7 = r(1);
        String r9 = r(3);
        ArrayList arrayList = new ArrayList();
        fVar.getClass();
        ArrayList arrayList2 = new ArrayList(fVar.f3620a.values());
        Collections.sort(arrayList2, (G.h) this.f3556c);
        Iterator it = arrayList2.iterator();
        int i6 = 0;
        while (it.hasNext()) {
            K8.e eVar = (K8.e) it.next();
            StringBuffer stringBuffer2 = new StringBuffer(8);
            String str = eVar.f3615a;
            String str2 = eVar.f3616b;
            if (str == null) {
                stringBuffer2.append(r7);
                stringBuffer2.append("   --");
                stringBuffer2.append(str2);
            } else {
                stringBuffer2.append(r7);
                stringBuffer2.append("-");
                stringBuffer2.append(eVar.f3615a);
                if (eVar.f3616b != null) {
                    stringBuffer2.append(',');
                    stringBuffer2.append("--");
                    stringBuffer2.append(str2);
                }
            }
            int i9 = eVar.f3618d;
            if (i9 > 0 || i9 == -2) {
                stringBuffer2.append(" <");
                stringBuffer2.append("arg");
                stringBuffer2.append(">");
            }
            arrayList.add(stringBuffer2);
            if (stringBuffer2.length() > i6) {
                i6 = stringBuffer2.length();
            }
        }
        Iterator it2 = arrayList2.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            K8.e eVar2 = (K8.e) it2.next();
            int i11 = i10 + 1;
            StringBuffer stringBuffer3 = new StringBuffer(arrayList.get(i10).toString());
            if (stringBuffer3.length() < i6) {
                stringBuffer3.append(r(i6 - stringBuffer3.length()));
            }
            stringBuffer3.append(r9);
            int i12 = i6 + 3;
            String str3 = eVar2.f3617c;
            if (str3 != null) {
                stringBuffer3.append(str3);
            }
            String stringBuffer4 = stringBuffer3.toString();
            int w7 = w(stringBuffer4);
            String str4 = (String) this.f3555b;
            if (w7 == -1) {
                stringBuffer.append(H(stringBuffer4));
            } else {
                stringBuffer.append(H(stringBuffer4.substring(0, w7)));
                stringBuffer.append(str4);
                if (i12 >= 74) {
                    i12 = 1;
                }
                String r10 = r(i12);
                while (true) {
                    StringBuffer stringBuffer5 = new StringBuffer();
                    stringBuffer5.append(r10);
                    stringBuffer5.append(stringBuffer4.substring(w7).trim());
                    stringBuffer4 = stringBuffer5.toString();
                    int w9 = w(stringBuffer4);
                    if (w9 == -1) {
                        break;
                    }
                    if (stringBuffer4.length() <= 74 || w9 != i12 - 1) {
                        w7 = w9;
                    } else {
                        w7 = 74;
                    }
                    stringBuffer.append(H(stringBuffer4.substring(0, w7)));
                    stringBuffer.append(str4);
                }
                stringBuffer.append(stringBuffer4);
            }
            if (it2.hasNext()) {
                stringBuffer.append(str4);
            }
            i10 = i11;
        }
        printWriter.println(stringBuffer.toString());
    }

    public void F(String str, P0.d dVar) {
        kotlin.jvm.internal.k.f(dVar, "provider");
        a aVar = (a) this.f3555b;
        synchronized (aVar.f4668c) {
            if (!aVar.f4669d.containsKey(str)) {
                aVar.f4669d.put(str, dVar);
            } else {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
        }
    }

    public void G(String str) {
        L1.b bVar;
        synchronized (this) {
            try {
                Object obj = ((HashMap) this.f3555b).get(str);
                d2.f.c(obj, "Argument must not be null");
                bVar = (L1.b) obj;
                int i6 = bVar.f3687b;
                if (i6 >= 1) {
                    int i9 = i6 - 1;
                    bVar.f3687b = i9;
                    if (i9 == 0) {
                        L1.b bVar2 = (L1.b) ((HashMap) this.f3555b).remove(str);
                        if (bVar2.equals(bVar)) {
                            ((K4.c) this.f3556c).I(bVar2);
                        } else {
                            throw new IllegalStateException("Removed the wrong lock, expected to remove: " + bVar + ", but actually removed: " + bVar2 + ", safeKey: " + str);
                        }
                    }
                } else {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + bVar.f3687b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        bVar.f3686a.unlock();
    }

    public void I() {
        Class<C0312k> cls = C0312k.class;
        if (((a) this.f3555b).f4673h) {
            P0.a aVar = (P0.a) this.f3556c;
            if (aVar == null) {
                aVar = new P0.a(this);
            }
            this.f3556c = aVar;
            try {
                cls.getDeclaredConstructor(new Class[0]);
                P0.a aVar2 = (P0.a) this.f3556c;
                if (aVar2 != null) {
                    ((LinkedHashSet) aVar2.f4530b).add(cls.getName());
                }
            } catch (NoSuchMethodException e9) {
                throw new IllegalArgumentException("Class " + cls.getSimpleName() + " must have default constructor in order to be automatically recreated", e9);
            }
        } else {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    public H2.i a() {
        return (H2.i) this.f3555b;
    }

    public Object addSaldoCuti(List list, L7.d dVar) {
        list.getClass();
        return C0540e2.y((MasookDB_Impl) this.f3555b, dVar, new d(this, list, 7), false, true);
    }

    public void b() {
        ((C0933j) this.f3556c).c((Object) null);
    }

    public void c(o oVar, IOException iOException) {
        try {
            ((C0171g) this.f3555b).t((C0187x) this.f3556c, iOException);
        } catch (Throwable th) {
            X.s(th);
            th.printStackTrace();
        }
    }

    public Object clear(L7.d dVar) {
        return C0540e2.y((MasookDB_Impl) this.f3555b, dVar, new s(8), false, true);
    }

    public void d(H2.i iVar) {
        throw new IllegalStateException();
    }

    public Object deleteAllPresensi(L7.d dVar) {
        return C0540e2.y((MasookDB_Impl) this.f3555b, dVar, new H6.k(22), false, true);
    }

    public Object deleteAllPresensiNonBiometrik(L7.d dVar) {
        return C0540e2.y((MasookDB_Impl) this.f3555b, dVar, new s(4), false, true);
    }

    public Object deleteAllSaldoCuti(L7.d dVar) {
        return C0540e2.y((MasookDB_Impl) this.f3555b, dVar, new s(7), false, true);
    }

    public Object deleteAllUserManual(L7.d dVar) {
        return C0540e2.y((MasookDB_Impl) this.f3555b, dVar, new s(1), false, true);
    }

    public Object deletePresensiNonBiometrik(long j, L7.d dVar) {
        return C0540e2.y((MasookDB_Impl) this.f3555b, dVar, new b(2, j), false, true);
    }

    public Object deleteRowUserManual(long j, L7.d dVar) {
        return C0540e2.y((MasookDB_Impl) this.f3555b, dVar, new b(1, j), false, true);
    }

    public void e(o oVar, C1628L l5) {
        C0171g gVar = (C0171g) this.f3555b;
        C0187x xVar = (C0187x) this.f3556c;
        try {
            try {
                gVar.l(xVar, xVar.c(l5));
            } catch (Throwable th) {
                X.s(th);
                th.printStackTrace();
            }
        } catch (Throwable th2) {
            X.s(th2);
            th2.printStackTrace();
        }
    }

    public boolean f(Object obj, File file, H1.h hVar) {
        return ((C0150b) this.f3556c).f(new C0152d((K1.a) this.f3555b, ((BitmapDrawable) ((z) obj).get()).getBitmap()), file, hVar);
    }

    public void g(K1.a aVar, Bitmap bitmap) {
        IOException iOException = ((d2.e) this.f3556c).f15659b;
        if (iOException != null) {
            if (bitmap != null) {
                aVar.h(bitmap);
            }
            throw iOException;
        }
    }

    public List getAll() {
        return (List) C0540e2.x((MasookDB_Impl) this.f3555b, true, false, new H6.k(27));
    }

    public List getAllAbsensiManual() {
        return (List) C0540e2.x((MasookDB_Impl) this.f3555b, true, false, new s(3));
    }

    public Object getAllAbsensiManualsus(L7.d dVar) {
        return C0540e2.y((MasookDB_Impl) this.f3555b, dVar, new s(2), true, false);
    }

    public Object getAllHistoryPresensi(L7.d dVar) {
        return C0540e2.y((MasookDB_Impl) this.f3555b, dVar, new H6.k(21), true, false);
    }

    public Object getAllPresensiNonBiometrik(L7.d dVar) {
        return C0540e2.y((MasookDB_Impl) this.f3555b, dVar, new s(5), true, false);
    }

    public androidx.lifecycle.C getAllSaldoCuti() {
        return ((MasookDB_Impl) this.f3555b).j().b(new String[]{"saldo_cuti"}, new s(6));
    }

    public Object getPhotoPath(int i6, L7.d dVar) {
        return C0540e2.y((MasookDB_Impl) this.f3555b, dVar, new c(i6, 2), true, false);
    }

    public Object getPresensiWithAktivitas(L7.d dVar) {
        return C0540e2.y((MasookDB_Impl) this.f3555b, dVar, new G6.c(this, 8), true, true);
    }

    public Object getRecentAbsensiManual(L7.d dVar) {
        return C0540e2.y((MasookDB_Impl) this.f3555b, dVar, new s(0), true, false);
    }

    public Object getStatPresensi(String str, String str2, String str3, L7.d dVar) {
        return C0540e2.y((MasookDB_Impl) this.f3555b, dVar, new y(str, str2, str3, 0), true, false);
    }

    public Object h(C0187x xVar) {
        Executor executor = (Executor) this.f3556c;
        if (executor == null) {
            return xVar;
        }
        return new C0176l(executor, xVar);
    }

    public int i(H1.h hVar) {
        return 2;
    }

    public Object insert(l lVar, L7.d dVar) {
        lVar.getClass();
        return C0540e2.y((MasookDB_Impl) this.f3555b, dVar, new z(this, lVar, 1), false, true);
    }

    public S0.e j(S0.c cVar) {
        return new N0.h(((d) this.f3555b).j(cVar), (N0.b) this.f3556c);
    }

    /* JADX WARNING: type inference failed for: r3v3, types: [u.i, u.e] */
    public void k(R0.a aVar, u.e eVar) {
        String str;
        ArrayList arrayList;
        Long l5;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        int i6;
        R0.a aVar2 = aVar;
        u.e eVar2 = eVar;
        C1747b bVar = (C1747b) eVar.keySet();
        u.e eVar3 = bVar.f23388a;
        if (!eVar3.isEmpty()) {
            if (eVar2.f23408c > 999) {
                ? iVar = new u.i(999);
                int i9 = eVar2.f23408c;
                int i10 = 0;
                loop0:
                while (true) {
                    i6 = 0;
                    while (i10 < i9) {
                        iVar.put(eVar2.f(i10), eVar2.j(i10));
                        i10++;
                        i6++;
                        if (i6 == 999) {
                            k(aVar2, iVar);
                            iVar.clear();
                        }
                    }
                    break loop0;
                }
                if (i6 > 0) {
                    k(aVar2, iVar);
                    return;
                }
                return;
            }
            StringBuilder b9 = z.e.b("SELECT `id`,`user_id`,`aktivitas`,`waktu`,`lokasi_presensi_id`,`presensi_id`,`presensi_manual_id`,`is_manual` FROM `aktivitas_manual` WHERE `presensi_manual_id` IN (");
            C1807a.b(eVar3.f23408c, b9);
            b9.append(")");
            R0.c C2 = aVar2.C(b9.toString());
            Iterator it = bVar.iterator();
            int i11 = 1;
            while (true) {
                C1746a aVar3 = (C1746a) it;
                if (!aVar3.hasNext()) {
                    break;
                }
                String str8 = (String) aVar3.next();
                if (str8 == null) {
                    C2.i(i11);
                } else {
                    C2.v(i11, str8);
                }
                i11++;
            }
            try {
                kotlin.jvm.internal.k.f(C2, "stmt");
                int b10 = C1806a.b(C2, "presensi_manual_id");
                if (b10 != -1) {
                    while (C2.e0()) {
                        String str9 = null;
                        if (C2.isNull(b10)) {
                            str = null;
                        } else {
                            str = C2.m(b10);
                        }
                        if (!(str == null || (arrayList = (ArrayList) eVar2.get(str)) == null)) {
                            if (C2.isNull(0)) {
                                l5 = null;
                            } else {
                                l5 = Long.valueOf(C2.getLong(0));
                            }
                            if (C2.isNull(1)) {
                                str2 = null;
                            } else {
                                str2 = C2.m(1);
                            }
                            if (C2.isNull(2)) {
                                str3 = null;
                            } else {
                                str3 = C2.m(2);
                            }
                            if (C2.isNull(3)) {
                                str4 = null;
                            } else {
                                str4 = C2.m(3);
                            }
                            if (C2.isNull(4)) {
                                str5 = null;
                            } else {
                                str5 = C2.m(4);
                            }
                            if (C2.isNull(5)) {
                                str6 = null;
                            } else {
                                str6 = C2.m(5);
                            }
                            if (C2.isNull(6)) {
                                str7 = null;
                            } else {
                                str7 = C2.m(6);
                            }
                            if (!C2.isNull(7)) {
                                str9 = C2.m(7);
                            }
                            arrayList.add(new L5.a(l5, str2, str3, str4, str5, str6, str7, str9));
                        }
                    }
                    C2.close();
                }
            } finally {
                C2.close();
            }
        }
    }

    public void l(C0168d dVar, P p5) {
        ((C0176l) this.f3556c).f5188a.execute(new C0094h(this, (C0171g) this.f3555b, p5, 1));
    }

    public Type m() {
        return (Type) this.f3555b;
    }

    public void n() {
        y yVar = (y) this.f3555b;
        synchronized (yVar) {
            yVar.f4744c = yVar.f4742a.length;
        }
    }

    public String o(H1.e eVar) {
        String str;
        L1.h hVar = (L1.h) ((C.c) this.f3556c).j();
        try {
            eVar.a(hVar.f3703a);
            byte[] digest = hVar.f3703a.digest();
            char[] cArr = m.f15673b;
            synchronized (cArr) {
                for (int i6 = 0; i6 < digest.length; i6++) {
                    byte b9 = digest[i6];
                    int i9 = i6 * 2;
                    char[] cArr2 = m.f15672a;
                    cArr[i9] = cArr2[(b9 & 255) >>> 4];
                    cArr[i9 + 1] = cArr2[b9 & 15];
                }
                str = new String(cArr);
            }
            ((C.c) this.f3556c).A(hVar);
            return str;
        } catch (Throwable th) {
            ((C.c) this.f3556c).A(hVar);
            throw th;
        }
    }

    public Bundle p(String str) {
        Bundle bundle;
        a aVar = (a) this.f3555b;
        if (aVar.f4672g) {
            Bundle bundle2 = aVar.f4671f;
            if (bundle2 == null) {
                return null;
            }
            if (bundle2.containsKey(str)) {
                bundle = O3.b.m(str, bundle2);
            } else {
                bundle = null;
            }
            bundle2.remove(str);
            if (bundle2.isEmpty()) {
                aVar.f4671f = null;
            }
            return bundle;
        }
        throw new IllegalStateException("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
    }

    /* JADX WARNING: Removed duplicated region for block: B:56:0x0163  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0185  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void q(java.lang.Object r14, java.lang.Object r15) {
        /*
            r13 = this;
            r0 = 0
            r1 = 1
            int r2 = r13.f3554a
            f3.j r15 = (f3.C0933j) r15
            V2.l r14 = (V2.l) r14
            switch(r2) {
                case 27: goto L_0x0017;
                default: goto L_0x000b;
            }
        L_0x000b:
            java.lang.Object r0 = r13.f3555b
            com.google.android.gms.internal.measurement.I1 r0 = (com.google.android.gms.internal.measurement.I1) r0
            java.lang.Object r1 = r13.f3556c
            com.google.android.gms.location.LocationRequest r1 = (com.google.android.gms.location.LocationRequest) r1
            r14.B(r0, r1, r15)
            return
        L_0x0017:
            java.lang.Object r2 = r13.f3555b
            Y2.a r2 = (Y2.a) r2
            java.lang.Object r3 = r13.f3556c
            y1.e r3 = (y1.C1868e) r3
            F2.d[] r4 = r14.h()
            java.lang.String r5 = "com.google.android.gms.common.internal.ICancelToken"
            r6 = 0
            if (r4 == 0) goto L_0x0097
            r7 = 0
        L_0x0029:
            int r8 = r4.length
            if (r7 >= r8) goto L_0x003b
            r8 = r4[r7]
            java.lang.String r9 = r8.f1138a
            java.lang.String r10 = "location_updates_with_callback"
            boolean r9 = r10.equals(r9)
            if (r9 == 0) goto L_0x0039
            goto L_0x003c
        L_0x0039:
            int r7 = r7 + r1
            goto L_0x0029
        L_0x003b:
            r8 = r6
        L_0x003c:
            if (r8 != 0) goto L_0x003f
            goto L_0x0097
        L_0x003f:
            long r7 = r8.a()
            r9 = 1
            int r4 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r4 < 0) goto L_0x0097
            android.os.IInterface r14 = r14.t()
            V2.C r14 = (V2.C) r14
            V2.f r10 = new V2.f
            r10.<init>(r1, r15)
            V2.o r15 = new V2.o
            r8 = 4
            r9 = 0
            r11 = 0
            r12 = 0
            r7 = r15
            r7.<init>(r8, r9, r10, r11, r12)
            android.os.Parcel r0 = r14.g()
            V2.C0218c.b(r0, r2)
            V2.C0218c.b(r0, r15)
            r15 = 92
            android.os.Parcel r14 = r14.O(r0, r15)
            android.os.IBinder r15 = r14.readStrongBinder()
            int r0 = I2.C0080l.f2527h
            if (r15 != 0) goto L_0x0077
            goto L_0x0088
        L_0x0077:
            android.os.IInterface r0 = r15.queryLocalInterface(r5)
            boolean r2 = r0 instanceof I2.C0081m
            if (r2 == 0) goto L_0x0083
            r6 = r0
            I2.m r6 = (I2.C0081m) r6
            goto L_0x0088
        L_0x0083:
            I2.S r6 = new I2.S
            r6.<init>(r15, r5, r1)
        L_0x0088:
            r14.recycle()
            y1.d r14 = new y1.d
            r15 = 17
            r14.<init>(r6, r15)
            r3.r(r14)
            goto L_0x0184
        L_0x0097:
            F2.d[] r4 = r14.h()
            if (r4 == 0) goto L_0x0102
            r7 = 0
        L_0x009e:
            int r8 = r4.length
            if (r7 >= r8) goto L_0x00b0
            r8 = r4[r7]
            java.lang.String r9 = r8.f1138a
            java.lang.String r10 = "get_current_location"
            boolean r9 = r10.equals(r9)
            if (r9 == 0) goto L_0x00ae
            goto L_0x00b1
        L_0x00ae:
            int r7 = r7 + r1
            goto L_0x009e
        L_0x00b0:
            r8 = r6
        L_0x00b1:
            if (r8 != 0) goto L_0x00b4
            goto L_0x0102
        L_0x00b4:
            long r7 = r8.a()
            r9 = 2
            int r4 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r4 < 0) goto L_0x0102
            android.os.IInterface r14 = r14.t()
            V2.C r14 = (V2.C) r14
            V2.f r0 = new V2.f
            r0.<init>(r1, r15)
            android.os.Parcel r15 = r14.g()
            V2.C0218c.b(r15, r2)
            r15.writeStrongBinder(r0)
            r0 = 87
            android.os.Parcel r14 = r14.O(r15, r0)
            android.os.IBinder r15 = r14.readStrongBinder()
            int r0 = I2.C0080l.f2527h
            if (r15 != 0) goto L_0x00e2
            goto L_0x00f3
        L_0x00e2:
            android.os.IInterface r0 = r15.queryLocalInterface(r5)
            boolean r2 = r0 instanceof I2.C0081m
            if (r2 == 0) goto L_0x00ee
            r6 = r0
            I2.m r6 = (I2.C0081m) r6
            goto L_0x00f3
        L_0x00ee:
            I2.S r6 = new I2.S
            r6.<init>(r15, r5, r1)
        L_0x00f3:
            r14.recycle()
            L8.h r14 = new L8.h
            r15 = 18
            r14.<init>((java.lang.Object) r6, (int) r15)
            r3.r(r14)
            goto L_0x0184
        L_0x0102:
            V2.g r4 = new V2.g
            r4.<init>((V2.l) r14, (f3.C0933j) r15)
            H2.i r5 = new H2.i
            r5.<init>((V2.g) r4)
            java.lang.Object r4 = r5.f1922b
            H2.g r4 = (H2.g) r4
            java.util.Objects.requireNonNull(r4)
            K5.h r6 = new K5.h
            r7 = 29
            r6.<init>((java.lang.Object) r5, (java.lang.Object) r15, (int) r7)
            f3.j r5 = new f3.j
            r5.<init>()
            Y2.c r7 = new Y2.c
            int r8 = r2.f6459c
            r9 = 0
            r7.<init>(r8, r9)
            r7.d(r9)
            long r11 = r2.f6460d
            int r8 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r8 <= 0) goto L_0x0133
            r8 = 1
            goto L_0x0134
        L_0x0133:
            r8 = 0
        L_0x0134:
            java.lang.String r9 = "durationMillis must be greater than 0"
            I2.D.a(r9, r8)
            r7.f6470e = r11
            int r8 = r2.f6458b
            r7.b(r8)
            long r8 = r2.f6457a
            r7.c(r8)
            boolean r8 = r2.f6461e
            r7.f6476l = r8
            int r8 = r2.f6462f
            if (r8 == 0) goto L_0x0157
            if (r8 == r1) goto L_0x0157
            r9 = 2
            if (r8 != r9) goto L_0x0154
        L_0x0152:
            r10 = 1
            goto L_0x0159
        L_0x0154:
            r9 = r8
            r10 = 0
            goto L_0x0159
        L_0x0157:
            r9 = r8
            goto L_0x0152
        L_0x0159:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            java.lang.Object[] r11 = new java.lang.Object[r1]
            r11[r0] = r9
            if (r10 == 0) goto L_0x0185
            r7.f6475k = r8
            r7.f6473h = r1
            android.os.WorkSource r1 = r2.f6463g
            r7.f6477m = r1
            com.google.android.gms.location.LocationRequest r1 = r7.a()
            r14.B(r6, r1, r5)
            f3.p r1 = r5.f16151a
            V2.b r2 = new V2.b
            r2.<init>(r15)
            r1.a(r2)
            V2.n r15 = new V2.n
            r15.<init>(r14, r4, r0)
            r3.r(r15)
        L_0x0184:
            return
        L_0x0185:
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            java.lang.String r15 = "throttle behavior %d must be a ThrottleBehavior.THROTTLE_* constant"
            java.lang.String r15 = java.lang.String.format(r15, r11)
            r14.<init>(r15)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: K5.h.q(java.lang.Object, java.lang.Object):void");
    }

    public Object replace(l lVar, L7.d dVar) {
        z zVar = new z(this, lVar, 0);
        MasookDB_Impl masookDB_Impl = (MasookDB_Impl) this.f3555b;
        if (masookDB_Impl.n()) {
            O o5 = new O(new O0.f(zVar, (L7.d) null, masookDB_Impl), (L7.d) null);
            I0.X x = (I0.X) dVar.getContext().u(I0.X.f2248c);
            L7.f fVar = x != null ? x.f2249a : null;
            if (fVar != null) {
                return C0966w.z(fVar, o5, dVar);
            }
            L7.i context = dVar.getContext();
            C0952h hVar = new C0952h(1, K.p(dVar));
            hVar.u();
            try {
                Y y8 = masookDB_Impl.f2202d;
                if (y8 != null) {
                    y8.execute(new N((Object) context, (Object) hVar, (Object) masookDB_Impl, (Object) o5, 0));
                    return hVar.t();
                }
                kotlin.jvm.internal.k.m("internalTransactionExecutor");
                throw null;
            } catch (RejectedExecutionException e9) {
                hVar.n(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", e9));
            }
        } else {
            return C0966w.z(((C1377d) masookDB_Impl.i()).f20275a, new O0.i(zVar, (L7.d) null, masookDB_Impl), dVar);
        }
    }

    public void t(C0168d dVar, Throwable th) {
        ((C0176l) this.f3556c).f5188a.execute(new C0094h(this, (C0171g) this.f3555b, th, 2));
    }

    public void u(C0939p pVar) {
        P3.o oVar = (P3.o) this.f3555b;
        C0933j jVar = (C0933j) this.f3556c;
        synchronized (oVar.f4564f) {
            oVar.f4563e.remove(jVar);
        }
    }

    public synchronized void v(i iVar) {
        try {
            i iVar2 = (i) this.f3556c;
            if (iVar2 != null) {
                iVar2.f3860c = iVar;
                this.f3556c = iVar;
            } else if (((i) this.f3555b) == null) {
                this.f3556c = iVar;
                this.f3555b = iVar;
            } else {
                throw new IllegalStateException("Head present, but no tail");
            }
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }

    public String x(H1.e eVar) {
        String str;
        synchronized (((d2.j) this.f3555b)) {
            str = (String) ((d2.j) this.f3555b).a(eVar);
        }
        if (str == null) {
            str = o(eVar);
        }
        synchronized (((d2.j) this.f3555b)) {
            ((d2.j) this.f3555b).d(eVar, str);
        }
        return str;
    }

    public P0.d y() {
        P0.d dVar;
        a aVar = (a) this.f3555b;
        synchronized (aVar.f4668c) {
            Iterator it = aVar.f4669d.entrySet().iterator();
            do {
                dVar = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                P0.d dVar2 = (P0.d) entry.getValue();
                if (kotlin.jvm.internal.k.a((String) entry.getKey(), "androidx.lifecycle.internal.SavedStateHandlesProvider")) {
                    dVar = dVar2;
                    continue;
                }
            } while (dVar == null);
        }
        return dVar;
    }

    public void z(S.h hVar) {
        int i6 = hVar.f5246b;
        C0007e eVar = (C0007e) this.f3556c;
        K4.c cVar = (K4.c) this.f3555b;
        if (i6 == 0) {
            eVar.execute(new U3.a((Object) cVar, (Object) hVar.f5245a, 16));
        } else {
            eVar.execute(new A3.f((Object) cVar, i6, 3));
        }
    }

    public /* synthetic */ h(C0168d dVar, C0171g gVar, int i6) {
        this.f3554a = i6;
        this.f3556c = dVar;
        this.f3555b = gVar;
    }

    /* renamed from: a  reason: collision with other method in class */
    public Object m0a() {
        return new O3.i(((O3.f) ((L8.h) this.f3555b).f3856b).f4490a, (O3.j) ((c) this.f3556c).a());
    }

    public void clear() {
        C0540e2.x((MasookDB_Impl) this.f3555b, false, true, new H6.k(26));
    }

    public /* synthetic */ h(Object obj, Object obj2, int i6) {
        this.f3554a = i6;
        this.f3555b = obj;
        this.f3556c = obj2;
    }

    public Object insert(L5.j jVar, L7.d dVar) {
        jVar.getClass();
        return C0540e2.y((MasookDB_Impl) this.f3555b, dVar, new d(this, jVar, 6), false, true);
    }

    public h(int i6) {
        this.f3554a = i6;
        switch (i6) {
            case 9:
                this.f3555b = new d2.j(1000);
                this.f3556c = C0866d.a(10, new z4.d(8));
                return;
            default:
                this.f3555b = new HashMap();
                this.f3556c = new K4.c(8);
                return;
        }
    }

    public void insert(List list) {
        list.getClass();
        C0540e2.x((MasookDB_Impl) this.f3555b, false, true, new o(this, list, 0));
    }

    public Object insert(ArrayList arrayList, L7.d dVar) {
        arrayList.getClass();
        return C0540e2.y((MasookDB_Impl) this.f3555b, dVar, new d(this, arrayList, 2), false, true);
    }

    public Object insert(L5.i iVar, L7.d dVar) {
        iVar.getClass();
        return C0540e2.y((MasookDB_Impl) this.f3555b, dVar, new d(this, iVar, 5), false, true);
    }

    public h(a aVar, int i6) {
        this.f3554a = i6;
        switch (i6) {
            case 15:
                this.f3555b = aVar;
                this.f3556c = new h(aVar, 14);
                return;
            default:
                this.f3555b = aVar;
                return;
        }
    }

    public h(MasookDB_Impl masookDB_Impl, int i6) {
        this.f3554a = i6;
        switch (i6) {
            case 1:
                this.f3555b = masookDB_Impl;
                this.f3556c = new e(4);
                return;
            case 2:
                this.f3555b = masookDB_Impl;
                this.f3556c = new e(6);
                return;
            case 3:
                this.f3555b = masookDB_Impl;
                this.f3556c = new e(7);
                return;
            case 4:
                this.f3555b = masookDB_Impl;
                this.f3556c = new e(8);
                return;
            case 5:
                this.f3555b = masookDB_Impl;
                this.f3556c = new e(9);
                return;
            default:
                this.f3555b = masookDB_Impl;
                this.f3556c = new e(2);
                return;
        }
    }

    public void replace(List list) {
        C0540e2.x((MasookDB_Impl) this.f3555b, false, true, new o(this, list, 1));
    }

    public h(ArrayList arrayList, ArrayList arrayList2) {
        this.f3554a = 7;
        int size = arrayList.size();
        this.f3555b = new int[size];
        this.f3556c = new float[size];
        for (int i6 = 0; i6 < size; i6++) {
            ((int[]) this.f3555b)[i6] = ((Integer) arrayList.get(i6)).intValue();
            ((float[]) this.f3556c)[i6] = ((Float) arrayList2.get(i6)).floatValue();
        }
    }

    public h(int i6, int i9) {
        this.f3554a = 7;
        this.f3555b = new int[]{i6, i9};
        this.f3556c = new float[]{0.0f, 1.0f};
    }

    public h(int i6, int i9, int i10) {
        this.f3554a = 7;
        this.f3555b = new int[]{i6, i9, i10};
        this.f3556c = new float[]{0.0f, 0.5f, 1.0f};
    }
}
