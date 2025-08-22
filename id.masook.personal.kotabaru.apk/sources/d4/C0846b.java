package d4;

import F0.d;
import F3.e;
import I7.o;
import I8.C0102b;
import I8.C0105e;
import K1.a;
import L1.g;
import Q1.G;
import Q1.q;
import Q2.b;
import Q2.c;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.SparseIntArray;
import android.view.View;
import b3.C0350f;
import b3.C0399x;
import b3.H;
import com.google.android.gms.internal.measurement.C0526b3;
import com.google.android.gms.internal.measurement.C0620u3;
import com.google.android.gms.internal.measurement.C0625v3;
import com.google.android.gms.internal.measurement.C0630w3;
import com.google.android.gms.internal.measurement.Z2;
import com.google.android.gms.internal.measurement.e4;
import com.google.android.gms.internal.measurement.f4;
import com.google.android.gms.internal.measurement.g4;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.k;
import q8.C1620D;
import y4.C1882a;

/* renamed from: d4.b  reason: case insensitive filesystem */
public class C0846b implements d, q, G, c, C1882a, C0350f, C0399x {

    /* renamed from: b  reason: collision with root package name */
    public static C0846b f15688b;

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ C0846b f15689c = new C0846b(17);

    /* renamed from: d  reason: collision with root package name */
    public static final /* synthetic */ C0846b f15690d = new C0846b(20);

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ C0846b f15691e = new C0846b(21);

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ C0846b f15692f = new C0846b(22);

    /* renamed from: g  reason: collision with root package name */
    public static final /* synthetic */ C0846b f15693g = new C0846b(23);

    /* renamed from: h  reason: collision with root package name */
    public static final /* synthetic */ C0846b f15694h = new C0846b(24);

    /* renamed from: i  reason: collision with root package name */
    public static final /* synthetic */ C0846b f15695i = new C0846b(25);
    public static final /* synthetic */ C0846b j = new C0846b(26);

    /* renamed from: k  reason: collision with root package name */
    public static final /* synthetic */ C0846b f15696k = new C0846b(27);

    /* renamed from: l  reason: collision with root package name */
    public static final /* synthetic */ C0846b f15697l = new C0846b(28);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f15698a;

    public /* synthetic */ C0846b(int i6) {
        this.f15698a = i6;
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [I8.e, java.lang.Object] */
    public static final void c(C0105e eVar, long j5, boolean z9) {
        C0105e eVar2;
        ReentrantLock reentrantLock = C0105e.f2881h;
        if (C0105e.f2884l == null) {
            C0105e.f2884l = new Object();
            C0102b bVar = new C0102b("Okio Watchdog");
            bVar.setDaemon(true);
            bVar.start();
        }
        long nanoTime = System.nanoTime();
        int i6 = (j5 > 0 ? 1 : (j5 == 0 ? 0 : -1));
        if (i6 != 0 && z9) {
            eVar.f2887g = Math.min(j5, eVar.c() - nanoTime) + nanoTime;
        } else if (i6 != 0) {
            eVar.f2887g = j5 + nanoTime;
        } else if (z9) {
            eVar.f2887g = eVar.c();
        } else {
            throw new AssertionError();
        }
        long j9 = eVar.f2887g - nanoTime;
        C0105e eVar3 = C0105e.f2884l;
        k.c(eVar3);
        while (true) {
            eVar2 = eVar3.f2886f;
            if (eVar2 == null || j9 < eVar2.f2887g - nanoTime) {
                eVar.f2886f = eVar2;
                eVar3.f2886f = eVar;
            } else {
                k.c(eVar2);
                eVar3 = eVar2;
            }
        }
        eVar.f2886f = eVar2;
        eVar3.f2886f = eVar;
        if (eVar3 == C0105e.f2884l) {
            C0105e.f2882i.signal();
        }
    }

    public static ArrayList h(List list) {
        k.f(list, "protocols");
        ArrayList arrayList = new ArrayList();
        for (Object next : list) {
            if (((C1620D) next) != C1620D.HTTP_1_0) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(o.L(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C1620D) it.next()).f22449a);
        }
        return arrayList2;
    }

    public static C0105e i() {
        C0105e eVar = C0105e.f2884l;
        k.c(eVar);
        C0105e eVar2 = eVar.f2886f;
        if (eVar2 == null) {
            long nanoTime = System.nanoTime();
            C0105e.f2882i.await(C0105e.j, TimeUnit.MILLISECONDS);
            C0105e eVar3 = C0105e.f2884l;
            k.c(eVar3);
            if (eVar3.f2886f != null || System.nanoTime() - nanoTime < C0105e.f2883k) {
                return null;
            }
            return C0105e.f2884l;
        }
        long nanoTime2 = eVar2.f2887g - System.nanoTime();
        if (nanoTime2 > 0) {
            C0105e.f2882i.await(nanoTime2, TimeUnit.NANOSECONDS);
            return null;
        }
        C0105e eVar4 = C0105e.f2884l;
        k.c(eVar4);
        eVar4.f2886f = eVar2.f2886f;
        eVar2.f2886f = null;
        eVar2.f2885e = 2;
        return eVar2;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [I8.i, java.lang.Object] */
    public static byte[] j(List list) {
        k.f(list, "protocols");
        ? obj = new Object();
        Iterator it = h(list).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            obj.H0(str.length());
            obj.L0(str);
        }
        return obj.s0(obj.f2893b);
    }

    public Object a() {
        switch (this.f15698a) {
            case 21:
                C0625v3 v3Var = (C0625v3) C0620u3.f13653b.f13654a.f5284a;
                return new Boolean(((Boolean) C0630w3.f13721a.b()).booleanValue());
            case 22:
                List list = H.f8148a;
                f4 f4Var = (f4) e4.f13527b.f13528a.f5284a;
                Boolean bool = (Boolean) g4.f13544a.b();
                bool.getClass();
                return bool;
            case 23:
                List list2 = H.f8148a;
                Z2.f13404b.get();
                return (String) C0526b3.f13469l.b();
            case 24:
                List list3 = H.f8148a;
                Z2.f13404b.get();
                return Integer.valueOf((int) ((Long) C0526b3.f13480q0.b()).longValue());
            case 25:
                List list4 = H.f8148a;
                Z2.f13404b.get();
                return (String) C0526b3.f13437M.b();
            case 26:
                List list5 = H.f8148a;
                Z2.f13404b.get();
                Long l5 = (Long) C0526b3.f13444U.b();
                l5.getClass();
                return l5;
            case 27:
                List list6 = H.f8148a;
                Z2.f13404b.get();
                return Integer.valueOf((int) ((Long) C0526b3.f13440P.b()).longValue());
            default:
                List list7 = H.f8148a;
                Z2.f13404b.get();
                Long l7 = (Long) C0526b3.Q.b();
                l7.getClass();
                return l7;
        }
    }

    public /* synthetic */ String b(String str, String str2) {
        return null;
    }

    public g e(Context context, String str, b bVar) {
        int i6;
        g gVar = new g();
        int g5 = bVar.g(context, str);
        gVar.f3700a = g5;
        int i9 = 1;
        int i10 = 0;
        if (g5 != 0) {
            i6 = bVar.l(context, false, str);
            gVar.f3701b = i6;
        } else {
            i6 = bVar.l(context, true, str);
            gVar.f3701b = i6;
        }
        int i11 = gVar.f3700a;
        if (i11 != 0) {
            i10 = i11;
        } else if (i6 == 0) {
            i9 = 0;
            gVar.f3702c = i9;
            return gVar;
        }
        if (i10 >= i6) {
            i9 = -1;
        }
        gVar.f3702c = i9;
        return gVar;
    }

    public void k(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        mediaMetadataRetriever.setDataSource(((ParcelFileDescriptor) obj).getFileDescriptor());
    }

    public SparseIntArray[] l() {
        return null;
    }

    public SparseIntArray[] m(Activity activity) {
        return null;
    }

    public void o(MediaExtractor mediaExtractor, Object obj) {
        mediaExtractor.setDataSource(((ParcelFileDescriptor) obj).getFileDescriptor());
    }

    public SparseIntArray[] p() {
        return null;
    }

    public SparseIntArray[] q() {
        return null;
    }

    public C0846b(View view) {
        this.f15698a = 14;
        if (Build.VERSION.SDK_INT >= 30) {
            new e(view);
        } else {
            new e(view);
        }
    }

    public void n() {
    }

    public void f(Activity activity) {
    }

    public void d(int i6, Serializable serializable) {
    }

    public void g(a aVar, Bitmap bitmap) {
    }
}
