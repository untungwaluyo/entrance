package C;

import B.e;
import B1.j;
import H0.C0010h;
import H0.o0;
import I2.C0082n;
import I2.C0086s;
import I2.r;
import I4.w;
import J1.z;
import L8.h;
import N6.l;
import N6.m;
import O3.f;
import O3.i;
import Q1.C0152d;
import Q1.y;
import S4.n;
import U.d;
import V1.a;
import X.g;
import android.app.Activity;
import android.content.ClipDescription;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.C0315n;
import androidx.lifecycle.C0324x;
import androidx.lifecycle.LifecycleService;
import androidx.lifecycle.W;
import androidx.recyclerview.widget.RecyclerView;
import b3.C0336a0;
import b3.C0389s0;
import b3.K1;
import b3.L1;
import b3.T0;
import com.google.android.gms.internal.measurement.C0522b;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.protobuf.C0652a;
import d0.C0829c;
import d2.C0840a;
import d2.b;
import e2.C0863a;
import e2.C0864b;
import e2.C0865c;
import f3.C0927d;
import f3.C0934k;
import f3.C0939p;
import g6.C1009z;
import id.masook.masookpersonal.data.remote.api.APIServices;
import id.masook.personal.kotabaru.R;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.k;
import q8.C1618B;
import q8.C1619C;

public final class c implements C0927d, P3.c, a, g, T0, C0336a0 {

    /* renamed from: e  reason: collision with root package name */
    public static c f461e;

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f462a;

    /* renamed from: b  reason: collision with root package name */
    public Object f463b;

    /* renamed from: c  reason: collision with root package name */
    public Object f464c;

    /* renamed from: d  reason: collision with root package name */
    public Object f465d;

    public /* synthetic */ c(int i6, boolean z9) {
        this.f462a = i6;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0075 A[Catch:{ Exception -> 0x002c }] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00cd A[Catch:{ Exception -> 0x002c }] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object i(C.c r9, N7.c r10) {
        /*
            boolean r0 = r10 instanceof O5.c
            if (r0 == 0) goto L_0x0014
            r0 = r10
            O5.c r0 = (O5.c) r0
            int r1 = r0.f4512g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0014
            int r1 = r1 - r2
            r0.f4512g = r1
        L_0x0012:
            r6 = r0
            goto L_0x001a
        L_0x0014:
            O5.c r0 = new O5.c
            r0.<init>(r9, r10)
            goto L_0x0012
        L_0x001a:
            java.lang.Object r10 = r6.f4510e
            M7.a r0 = M7.a.f4149a
            int r1 = r6.f4512g
            r7 = 0
            r8 = 1
            if (r1 == 0) goto L_0x0037
            if (r1 != r8) goto L_0x002f
            C.c r9 = r6.f4509d
            com.bumptech.glide.c.p(r10)     // Catch:{ Exception -> 0x002c }
            goto L_0x0069
        L_0x002c:
            r9 = move-exception
            goto L_0x00df
        L_0x002f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x0037:
            com.bumptech.glide.c.p(r10)
            java.lang.Object r10 = r9.f465d     // Catch:{ Exception -> 0x002c }
            r1 = r10
            id.masook.masookpersonal.data.remote.api.APIServices r1 = (id.masook.masookpersonal.data.remote.api.APIServices) r1     // Catch:{ Exception -> 0x002c }
            java.lang.String r2 = "refresh_token"
            java.lang.Object r10 = r9.f463b     // Catch:{ Exception -> 0x002c }
            M5.c r10 = (M5.c) r10     // Catch:{ Exception -> 0x002c }
            java.lang.String r3 = "refresh_token"
            java.lang.String r4 = ""
            android.content.SharedPreferences r10 = r10.f4133a     // Catch:{ Exception -> 0x002c }
            java.lang.String r10 = r10.getString(r3, r4)     // Catch:{ Exception -> 0x002c }
            java.lang.String r3 = java.lang.String.valueOf(r10)     // Catch:{ Exception -> 0x002c }
            id.masook.masookpersonal.util.security.Security r10 = id.masook.masookpersonal.util.security.Security.f17954a     // Catch:{ Exception -> 0x002c }
            java.lang.String r4 = r10.getClientIdNative()     // Catch:{ Exception -> 0x002c }
            java.lang.String r5 = r10.getClientSecretNative()     // Catch:{ Exception -> 0x002c }
            r6.f4509d = r9     // Catch:{ Exception -> 0x002c }
            r6.f4512g = r8     // Catch:{ Exception -> 0x002c }
            java.lang.Object r10 = r1.L(r2, r3, r4, r5, r6)     // Catch:{ Exception -> 0x002c }
            if (r10 != r0) goto L_0x0069
            goto L_0x00e6
        L_0x0069:
            R8.P r10 = (R8.P) r10     // Catch:{ Exception -> 0x002c }
            q8.L r0 = r10.f5164a     // Catch:{ Exception -> 0x002c }
            java.lang.Object r10 = r10.f5165b
            int r0 = r0.f22481d     // Catch:{ Exception -> 0x002c }
            r1 = 200(0xc8, float:2.8E-43)
            if (r0 != r1) goto L_0x00cd
            java.lang.Object r0 = r9.f463b     // Catch:{ Exception -> 0x002c }
            M5.c r0 = (M5.c) r0     // Catch:{ Exception -> 0x002c }
            kotlin.jvm.internal.k.c(r10)     // Catch:{ Exception -> 0x002c }
            r1 = r10
            id.masook.masookpersonal.data.remote.responses.LoginResponse r1 = (id.masook.masookpersonal.data.remote.responses.LoginResponse) r1     // Catch:{ Exception -> 0x002c }
            id.masook.masookpersonal.data.remote.models.Token r1 = r1.getToken()     // Catch:{ Exception -> 0x002c }
            kotlin.jvm.internal.k.c(r1)     // Catch:{ Exception -> 0x002c }
            java.lang.String r1 = r1.getTokenType()     // Catch:{ Exception -> 0x002c }
            r2 = r10
            id.masook.masookpersonal.data.remote.responses.LoginResponse r2 = (id.masook.masookpersonal.data.remote.responses.LoginResponse) r2     // Catch:{ Exception -> 0x002c }
            id.masook.masookpersonal.data.remote.models.Token r2 = r2.getToken()     // Catch:{ Exception -> 0x002c }
            kotlin.jvm.internal.k.c(r2)     // Catch:{ Exception -> 0x002c }
            java.lang.Long r2 = r2.getExpiresIn()     // Catch:{ Exception -> 0x002c }
            java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch:{ Exception -> 0x002c }
            r3 = r10
            id.masook.masookpersonal.data.remote.responses.LoginResponse r3 = (id.masook.masookpersonal.data.remote.responses.LoginResponse) r3     // Catch:{ Exception -> 0x002c }
            id.masook.masookpersonal.data.remote.models.Token r3 = r3.getToken()     // Catch:{ Exception -> 0x002c }
            kotlin.jvm.internal.k.c(r3)     // Catch:{ Exception -> 0x002c }
            java.lang.String r3 = r3.getAccessToken()     // Catch:{ Exception -> 0x002c }
            id.masook.masookpersonal.data.remote.responses.LoginResponse r10 = (id.masook.masookpersonal.data.remote.responses.LoginResponse) r10     // Catch:{ Exception -> 0x002c }
            id.masook.masookpersonal.data.remote.models.Token r10 = r10.getToken()     // Catch:{ Exception -> 0x002c }
            kotlin.jvm.internal.k.c(r10)     // Catch:{ Exception -> 0x002c }
            java.lang.String r10 = r10.getRefreshToken()     // Catch:{ Exception -> 0x002c }
            r0.b(r1, r2, r3, r10)     // Catch:{ Exception -> 0x002c }
            y1.e r10 = U8.a.f5785a     // Catch:{ Exception -> 0x002c }
            java.lang.Object r9 = r9.f463b     // Catch:{ Exception -> 0x002c }
            M5.c r9 = (M5.c) r9     // Catch:{ Exception -> 0x002c }
            r9.a()     // Catch:{ Exception -> 0x002c }
            java.lang.Object[] r9 = new java.lang.Object[r7]     // Catch:{ Exception -> 0x002c }
            r10.getClass()     // Catch:{ Exception -> 0x002c }
            y1.C1868e.g(r9)     // Catch:{ Exception -> 0x002c }
            r7 = 1
            goto L_0x00e2
        L_0x00cd:
            java.lang.Object r10 = r9.f464c     // Catch:{ Exception -> 0x002c }
            M5.b r10 = (M5.b) r10     // Catch:{ Exception -> 0x002c }
            boolean r10 = r10.l()     // Catch:{ Exception -> 0x002c }
            if (r10 == 0) goto L_0x00e2
            java.lang.Object r9 = r9.f464c     // Catch:{ Exception -> 0x002c }
            M5.b r9 = (M5.b) r9     // Catch:{ Exception -> 0x002c }
            r9.m()     // Catch:{ Exception -> 0x002c }
            goto L_0x00e2
        L_0x00df:
            r9.printStackTrace()
        L_0x00e2:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r7)
        L_0x00e6:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: C.c.i(C.c, N7.c):java.lang.Object");
    }

    public boolean A(Object obj) {
        if (obj instanceof C0864b) {
            ((C0864b) obj).b().f15849a = true;
        }
        ((C0865c) this.f464c).e(obj);
        return ((d) this.f465d).c(obj);
    }

    public void B(e eVar, int i6, int i9, int i10) {
        eVar.getClass();
        int i11 = eVar.f218b0;
        int i12 = eVar.f220c0;
        eVar.f218b0 = 0;
        eVar.f220c0 = 0;
        eVar.O(i9);
        eVar.L(i10);
        if (i11 < 0) {
            eVar.f218b0 = 0;
        } else {
            eVar.f218b0 = i11;
        }
        if (i12 < 0) {
            eVar.f220c0 = 0;
        } else {
            eVar.f220c0 = i12;
        }
        e eVar2 = (e) this.f465d;
        eVar2.f268t0 = i6;
        eVar2.U();
    }

    public void E(View view) {
        if (((ArrayList) this.f463b).remove(view)) {
            h hVar = (h) this.f464c;
            o0 L9 = RecyclerView.L(view);
            if (L9 != null) {
                int i6 = L9.f1751p;
                RecyclerView recyclerView = (RecyclerView) hVar.f3856b;
                if (recyclerView.O()) {
                    L9.f1752q = i6;
                    recyclerView.f7737I0.add(L9);
                } else {
                    ViewCompat.j0(L9.f1737a, i6);
                }
                L9.f1751p = 0;
            }
        }
    }

    public void F(e eVar) {
        ArrayList arrayList = (ArrayList) this.f463b;
        arrayList.clear();
        int size = eVar.f265q0.size();
        for (int i6 = 0; i6 < size; i6++) {
            B.d dVar = (B.d) eVar.f265q0.get(i6);
            int[] iArr = dVar.f243p0;
            if (iArr[0] == 3 || iArr[1] == 3) {
                arrayList.add(dVar);
            }
        }
        eVar.f267s0.f469b = true;
    }

    public synchronized void G(int i6, int i9, long j, long j5) {
        synchronized (this) {
            ((C0389s0) this.f463b).f8741k.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            AtomicLong atomicLong = (AtomicLong) this.f465d;
            if (atomicLong.get() != -1) {
                if (elapsedRealtime - atomicLong.get() <= 1800000) {
                    return;
                }
            }
            C0939p d9 = ((K2.c) this.f464c).d(new r(0, Arrays.asList(new C0082n[]{new C0082n(36301, i6, 0, j, j5, (String) null, (String) null, 0, i9)})));
            C0010h hVar = new C0010h(this, elapsedRealtime);
            d9.getClass();
            d9.c(C0934k.f16152a, hVar);
        }
    }

    public Object a() {
        Object a3 = ((P3.c) this.f463b).a();
        O3.c cVar = (O3.c) ((P3.c) this.f464c).a();
        return new O3.e((i) a3, ((f) ((h) this.f465d).f3856b).f4490a);
    }

    public ClipDescription b() {
        return (ClipDescription) this.f464c;
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public void c(int r12, java.io.IOException r13, byte[] r14) {
        /*
            r11 = this;
            java.lang.Object r14 = r11.f463b
            b3.R0 r14 = (b3.R0) r14
            r14.m()
            java.lang.Object r0 = r11.f465d
            b3.C1 r0 = (b3.C1) r0
            r1 = 200(0xc8, float:2.8E-43)
            if (r12 == r1) goto L_0x0019
            r1 = 204(0xcc, float:2.86E-43)
            if (r12 == r1) goto L_0x0019
            r1 = 304(0x130, float:4.26E-43)
            if (r12 != r1) goto L_0x0034
            r12 = 304(0x130, float:4.26E-43)
        L_0x0019:
            if (r13 != 0) goto L_0x0034
            java.lang.Object r12 = r14.f2148b
            b3.s0 r12 = (b3.C0389s0) r12
            b3.Y r12 = r12.f8737f
            b3.C0389s0.l(r12)
            b3.W r12 = r12.f8428o
            long r1 = r0.f8054a
            java.lang.Long r13 = java.lang.Long.valueOf(r1)
            java.lang.String r1 = "[sgtm] Upload succeeded for row_id"
            r12.b(r13, r1)
            b3.W0 r12 = b3.W0.f8404c
            goto L_0x0070
        L_0x0034:
            java.lang.Object r1 = r14.f2148b
            b3.s0 r1 = (b3.C0389s0) r1
            b3.Y r1 = r1.f8737f
            b3.C0389s0.l(r1)
            b3.W r1 = r1.j
            long r2 = r0.f8054a
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r12)
            java.lang.String r4 = "[sgtm] Upload failed for row_id. response, exception"
            r1.d(r4, r2, r3, r13)
            b3.G r13 = b3.H.f8196u
            r1 = 0
            java.lang.Object r13 = r13.a(r1)
            java.lang.String r13 = (java.lang.String) r13
            java.lang.String r1 = ","
            java.lang.String[] r13 = r13.split(r1)
            java.util.List r13 = java.util.Arrays.asList(r13)
            java.lang.String r12 = java.lang.String.valueOf(r12)
            boolean r12 = r13.contains(r12)
            if (r12 == 0) goto L_0x006e
            b3.W0 r12 = b3.W0.f8406e
            goto L_0x0070
        L_0x006e:
            b3.W0 r12 = b3.W0.f8405d
        L_0x0070:
            java.lang.Object r13 = r11.f464c
            java.util.concurrent.atomic.AtomicReference r13 = (java.util.concurrent.atomic.AtomicReference) r13
            java.lang.Object r1 = r14.f2148b
            b3.s0 r1 = (b3.C0389s0) r1
            b3.n1 r1 = r1.o()
            b3.d r8 = new b3.d
            long r9 = r0.f8054a
            int r3 = r12.f8408a
            long r6 = r0.f8059f
            r2 = r8
            r4 = r9
            r2.<init>(r3, r4, r6)
            r1.m()
            r1.n()
            r0 = 1
            b3.R1 r0 = r1.C(r0)
            E2.j r2 = new E2.j
            r3 = 9
            r2.<init>(r1, r0, r8, r3)
            r1.A(r2)
            java.lang.Object r14 = r14.f2148b
            b3.s0 r14 = (b3.C0389s0) r14
            b3.Y r14 = r14.f8737f
            b3.C0389s0.l(r14)
            b3.W r14 = r14.f8428o
            java.lang.Long r0 = java.lang.Long.valueOf(r9)
            java.lang.String r1 = "[sgtm] Updated status for row_id"
            r14.c(r0, r12, r1)
            monitor-enter(r13)
            r13.set(r12)     // Catch:{ all -> 0x00bb }
            r13.notifyAll()     // Catch:{ all -> 0x00bb }
            monitor-exit(r13)     // Catch:{ all -> 0x00bb }
            return
        L_0x00bb:
            r12 = move-exception
            monitor-exit(r13)     // Catch:{ all -> 0x00bb }
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: C.c.c(int, java.io.IOException, byte[]):void");
    }

    public /* bridge */ /* synthetic */ Object clone() {
        switch (this.f462a) {
            case 24:
                c cVar = new c(((C0522b) this.f464c).clone());
                Iterator it = ((ArrayList) this.f463b).iterator();
                while (it.hasNext()) {
                    ((ArrayList) cVar.f463b).add(((C0522b) it.next()).clone());
                }
                return cVar;
            default:
                return super.clone();
        }
    }

    public Object d() {
        return null;
    }

    public Uri e() {
        return (Uri) this.f463b;
    }

    /* JADX WARNING: type inference failed for: r11v4, types: [java.lang.String] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x008e A[Catch:{ all -> 0x0019 }] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void f(java.lang.String r8, int r9, java.io.IOException r10, byte[] r11, java.util.Map r12) {
        /*
            r7 = this;
            int r8 = r7.f462a
            switch(r8) {
                case 22: goto L_0x00ad;
                default: goto L_0x0005;
            }
        L_0x0005:
            java.lang.Object r8 = r7.f465d
            b3.K1 r8 = (b3.K1) r8
            b3.p0 r12 = r8.c()
            r12.m()
            r8.k0()
            r12 = 0
            if (r11 != 0) goto L_0x001c
            byte[] r11 = new byte[r12]     // Catch:{ all -> 0x0019 }
            goto L_0x001c
        L_0x0019:
            r9 = move-exception
            goto L_0x00a7
        L_0x001c:
            java.lang.Object r0 = r7.f464c
            b3.L1 r0 = (b3.L1) r0
            r1 = 200(0xc8, float:2.8E-43)
            long r2 = r0.f8268a
            java.lang.Object r0 = r7.f463b
            java.lang.String r0 = (java.lang.String) r0
            if (r9 == r1) goto L_0x0030
            r1 = 204(0xcc, float:2.86E-43)
            if (r9 != r1) goto L_0x006b
            r9 = 204(0xcc, float:2.86E-43)
        L_0x0030:
            if (r10 != 0) goto L_0x006b
            b3.o r10 = r8.f8238c     // Catch:{ all -> 0x0019 }
            b3.K1.S(r10)     // Catch:{ all -> 0x0019 }
            java.lang.Long r11 = java.lang.Long.valueOf(r2)     // Catch:{ all -> 0x0019 }
            r10.t(r11)     // Catch:{ all -> 0x0019 }
            b3.Y r10 = r8.a()     // Catch:{ all -> 0x0019 }
            b3.W r10 = r10.f8428o     // Catch:{ all -> 0x0019 }
            java.lang.String r11 = "Successfully uploaded batch from upload queue. appId, status"
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x0019 }
            r10.c(r0, r9, r11)     // Catch:{ all -> 0x0019 }
            b3.c0 r9 = r8.f8237b     // Catch:{ all -> 0x0019 }
            b3.K1.S(r9)     // Catch:{ all -> 0x0019 }
            boolean r9 = r9.G()     // Catch:{ all -> 0x0019 }
            if (r9 == 0) goto L_0x0067
            b3.o r9 = r8.f8238c     // Catch:{ all -> 0x0019 }
            b3.K1.S(r9)     // Catch:{ all -> 0x0019 }
            boolean r9 = r9.s(r0)     // Catch:{ all -> 0x0019 }
            if (r9 == 0) goto L_0x0067
            r8.t(r0)     // Catch:{ all -> 0x0019 }
            goto L_0x00a1
        L_0x0067:
            r8.L()     // Catch:{ all -> 0x0019 }
            goto L_0x00a1
        L_0x006b:
            java.lang.String r1 = new java.lang.String     // Catch:{ all -> 0x0019 }
            java.nio.charset.Charset r4 = java.nio.charset.StandardCharsets.UTF_8     // Catch:{ all -> 0x0019 }
            r1.<init>(r11, r4)     // Catch:{ all -> 0x0019 }
            int r11 = r1.length()     // Catch:{ all -> 0x0019 }
            r4 = 32
            int r11 = java.lang.Math.min(r4, r11)     // Catch:{ all -> 0x0019 }
            java.lang.String r11 = r1.substring(r12, r11)     // Catch:{ all -> 0x0019 }
            b3.Y r1 = r8.a()     // Catch:{ all -> 0x0019 }
            b3.W r1 = r1.f8425l     // Catch:{ all -> 0x0019 }
            java.lang.String r4 = "Network upload failed. Will retry later. appId, status, error"
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x0019 }
            if (r10 != 0) goto L_0x008f
            r10 = r11
        L_0x008f:
            r1.d(r4, r0, r9, r10)     // Catch:{ all -> 0x0019 }
            b3.o r9 = r8.f8238c     // Catch:{ all -> 0x0019 }
            b3.K1.S(r9)     // Catch:{ all -> 0x0019 }
            java.lang.Long r10 = java.lang.Long.valueOf(r2)     // Catch:{ all -> 0x0019 }
            r9.y(r10)     // Catch:{ all -> 0x0019 }
            r8.L()     // Catch:{ all -> 0x0019 }
        L_0x00a1:
            r8.f8255u = r12
            r8.M()
            return
        L_0x00a7:
            r8.f8255u = r12
            r8.M()
            throw r9
        L_0x00ad:
            java.lang.Object r8 = r7.f463b
            r6 = r8
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            java.lang.Object r8 = r7.f465d
            r0 = r8
            b3.K1 r0 = (b3.K1) r0
            r1 = 1
            java.lang.Object r8 = r7.f464c
            r5 = r8
            java.lang.String r5 = (java.lang.String) r5
            r2 = r9
            r3 = r10
            r4 = r11
            r0.x(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: C.c.f(java.lang.String, int, java.io.IOException, byte[], java.util.Map):void");
    }

    public Uri h() {
        return (Uri) this.f465d;
    }

    public Object j() {
        Object a3 = ((d) this.f465d).a();
        if (a3 == null) {
            a3 = ((C0863a) this.f463b).create();
            if (Log.isLoggable("FactoryPools", 2)) {
                a3.getClass().toString();
            }
        }
        if (a3 instanceof C0864b) {
            ((C0864b) a3).b().f15849a = false;
        }
        return a3;
    }

    public void k(View view, int i6, boolean z9) {
        int i9;
        RecyclerView recyclerView = (RecyclerView) ((h) this.f464c).f3856b;
        if (i6 < 0) {
            i9 = recyclerView.getChildCount();
        } else {
            i9 = s(i6);
        }
        ((C0010h) this.f465d).e(i9, z9);
        if (z9) {
            x(view);
        }
        recyclerView.addView(view, i9);
        RecyclerView.L(view);
    }

    public void l(View view, int i6, ViewGroup.LayoutParams layoutParams, boolean z9) {
        int i9;
        RecyclerView recyclerView = (RecyclerView) ((h) this.f464c).f3856b;
        if (i6 < 0) {
            i9 = recyclerView.getChildCount();
        } else {
            i9 = s(i6);
        }
        ((C0010h) this.f465d).e(i9, z9);
        if (z9) {
            x(view);
        }
        o0 L9 = RecyclerView.L(view);
        if (L9 != null) {
            if (L9.k() || L9.p()) {
                if (RecyclerView.f7711P0) {
                    L9.toString();
                }
                L9.j &= -257;
            } else {
                StringBuilder sb = new StringBuilder("Called attach on a child which is not detached: ");
                sb.append(L9);
                throw new IllegalArgumentException(A1.c.i(recyclerView, sb));
            }
        } else if (RecyclerView.f7710O0) {
            StringBuilder sb2 = new StringBuilder("No ViewHolder found for child: ");
            sb2.append(view);
            sb2.append(", index: ");
            sb2.append(i9);
            throw new IllegalArgumentException(A1.c.i(recyclerView, sb2));
        }
        recyclerView.attachViewToParent(view, i9, layoutParams);
    }

    public Bitmap m(BitmapFactory.Options options) {
        switch (this.f462a) {
            case 11:
                return BitmapFactory.decodeStream(new C0840a(b.c((ByteBuffer) this.f464c)), (Rect) null, options);
            case 12:
                y yVar = (y) ((com.bumptech.glide.load.data.h) this.f464c).f9285b;
                yVar.reset();
                return BitmapFactory.decodeStream(yVar, (Rect) null, options);
            default:
                return BitmapFactory.decodeFileDescriptor(((com.bumptech.glide.load.data.h) this.f465d).e().getFileDescriptor(), (Rect) null, options);
        }
    }

    public z n(z zVar, H1.h hVar) {
        Drawable drawable = (Drawable) zVar.get();
        if (drawable instanceof BitmapDrawable) {
            return ((j) this.f464c).n(C0152d.b((K1.a) this.f463b, ((BitmapDrawable) drawable).getBitmap()), hVar);
        } else if (drawable instanceof U1.c) {
            return ((V1.d) this.f465d).n(zVar, hVar);
        } else {
            return null;
        }
    }

    public void o(int i6) {
        int s3 = s(i6);
        ((C0010h) this.f465d).f(s3);
        RecyclerView recyclerView = (RecyclerView) ((h) this.f464c).f3856b;
        View childAt = recyclerView.getChildAt(s3);
        if (childAt != null) {
            o0 L9 = RecyclerView.L(childAt);
            if (L9 != null) {
                if (!L9.k() || L9.p()) {
                    if (RecyclerView.f7711P0) {
                        L9.toString();
                    }
                    L9.a(256);
                } else {
                    StringBuilder sb = new StringBuilder("called detach on an already detached child ");
                    sb.append(L9);
                    throw new IllegalArgumentException(A1.c.i(recyclerView, sb));
                }
            }
        } else if (RecyclerView.f7710O0) {
            StringBuilder sb2 = new StringBuilder("No view at offset ");
            sb2.append(s3);
            throw new IllegalArgumentException(A1.c.i(recyclerView, sb2));
        }
        recyclerView.detachViewFromParent(s3);
    }

    public View p(int i6) {
        return ((RecyclerView) ((h) this.f464c).f3856b).getChildAt(s(i6));
    }

    public int q() {
        return ((RecyclerView) ((h) this.f464c).f3856b).getChildCount() - ((ArrayList) this.f463b).size();
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0049  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.bumptech.glide.load.ImageHeaderParser$ImageType r() {
        /*
            r10 = this;
            int r0 = r10.f462a
            switch(r0) {
                case 11: goto L_0x006b;
                case 12: goto L_0x0053;
                default: goto L_0x0005;
            }
        L_0x0005:
            java.lang.Object r0 = r10.f465d
            com.bumptech.glide.load.data.h r0 = (com.bumptech.glide.load.data.h) r0
            java.lang.Object r1 = r10.f464c
            K1.f r1 = (K1.f) r1
            java.lang.Object r2 = r10.f463b
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            int r3 = r2.size()
            r4 = 0
        L_0x0016:
            if (r4 >= r3) goto L_0x0050
            java.lang.Object r5 = r2.get(r4)
            H1.d r5 = (H1.d) r5
            r6 = 0
            Q1.y r7 = new Q1.y     // Catch:{ all -> 0x0046 }
            java.io.FileInputStream r8 = new java.io.FileInputStream     // Catch:{ all -> 0x0046 }
            android.os.ParcelFileDescriptor r9 = r0.e()     // Catch:{ all -> 0x0046 }
            java.io.FileDescriptor r9 = r9.getFileDescriptor()     // Catch:{ all -> 0x0046 }
            r8.<init>(r9)     // Catch:{ all -> 0x0046 }
            r7.<init>(r8, r1)     // Catch:{ all -> 0x0046 }
            com.bumptech.glide.load.ImageHeaderParser$ImageType r5 = r5.c(r7)     // Catch:{ all -> 0x0043 }
            r7.b()
            r0.e()
            com.bumptech.glide.load.ImageHeaderParser$ImageType r6 = com.bumptech.glide.load.ImageHeaderParser$ImageType.UNKNOWN
            if (r5 == r6) goto L_0x0040
            goto L_0x0052
        L_0x0040:
            int r4 = r4 + 1
            goto L_0x0016
        L_0x0043:
            r1 = move-exception
            r6 = r7
            goto L_0x0047
        L_0x0046:
            r1 = move-exception
        L_0x0047:
            if (r6 == 0) goto L_0x004c
            r6.b()
        L_0x004c:
            r0.e()
            throw r1
        L_0x0050:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r5 = com.bumptech.glide.load.ImageHeaderParser$ImageType.UNKNOWN
        L_0x0052:
            return r5
        L_0x0053:
            java.lang.Object r0 = r10.f464c
            com.bumptech.glide.load.data.h r0 = (com.bumptech.glide.load.data.h) r0
            java.lang.Object r0 = r0.f9285b
            Q1.y r0 = (Q1.y) r0
            r0.reset()
            java.lang.Object r1 = r10.f463b
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            java.lang.Object r2 = r10.f465d
            K1.f r2 = (K1.f) r2
            com.bumptech.glide.load.ImageHeaderParser$ImageType r0 = V3.b.w(r1, r0, r2)
            return r0
        L_0x006b:
            java.lang.Object r0 = r10.f464c
            java.nio.ByteBuffer r0 = (java.nio.ByteBuffer) r0
            java.nio.ByteBuffer r0 = d2.b.c(r0)
            java.lang.Object r1 = r10.f463b
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            com.bumptech.glide.load.ImageHeaderParser$ImageType r0 = V3.b.x(r1, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: C.c.r():com.bumptech.glide.load.ImageHeaderParser$ImageType");
    }

    public int s(int i6) {
        if (i6 < 0) {
            return -1;
        }
        int childCount = ((RecyclerView) ((h) this.f464c).f3856b).getChildCount();
        int i9 = i6;
        while (i9 < childCount) {
            C0010h hVar = (C0010h) this.f465d;
            int b9 = i6 - (i9 - hVar.b(i9));
            if (b9 == 0) {
                while (hVar.d(i9)) {
                    i9++;
                }
                return i9;
            }
            i9 += b9;
        }
        return -1;
    }

    public View t(int i6) {
        return ((RecyclerView) ((h) this.f464c).f3856b).getChildAt(i6);
    }

    public String toString() {
        switch (this.f462a) {
            case 2:
                return ((C0010h) this.f465d).toString() + ", hidden list:" + ((ArrayList) this.f463b).size();
            case 14:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.f463b);
                sb.append('{');
                K5.h hVar = (K5.h) ((K5.h) this.f464c).f3556c;
                String str = "";
                while (hVar != null) {
                    Object obj = hVar.f3555b;
                    sb.append(str);
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        String deepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append(deepToString, 1, deepToString.length() - 1);
                    }
                    hVar = (K5.h) hVar.f3556c;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public void u(C0939p pVar) {
        E2.b bVar = (E2.b) this.f463b;
        String str = (String) this.f464c;
        ScheduledFuture scheduledFuture = (ScheduledFuture) this.f465d;
        synchronized (bVar.f940a) {
            bVar.f940a.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    public int v() {
        return ((RecyclerView) ((h) this.f464c).f3856b).getChildCount();
    }

    /* JADX WARNING: type inference failed for: r3v7, types: [I.u, I.y] */
    /* JADX WARNING: type inference failed for: r8v26, types: [I.v, I.y] */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00ab, code lost:
        if (r0 != null) goto L_0x00ad;
     */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x022e  */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x023c  */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x0276  */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x0278  */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x02e5  */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x02e7  */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x031e  */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x032e A[SYNTHETIC, Splitter:B:146:0x032e] */
    /* JADX WARNING: Removed duplicated region for block: B:151:0x0340 A[SYNTHETIC, Splitter:B:151:0x0340] */
    /* JADX WARNING: Removed duplicated region for block: B:156:0x034d  */
    /* JADX WARNING: Removed duplicated region for block: B:159:0x036d  */
    /* JADX WARNING: Removed duplicated region for block: B:168:0x0390  */
    /* JADX WARNING: Removed duplicated region for block: B:177:0x03b0  */
    /* JADX WARNING: Removed duplicated region for block: B:184:0x03c9  */
    /* JADX WARNING: Removed duplicated region for block: B:187:0x03db A[SYNTHETIC, Splitter:B:187:0x03db] */
    /* JADX WARNING: Removed duplicated region for block: B:193:0x03ea  */
    /* JADX WARNING: Removed duplicated region for block: B:196:0x03fa  */
    /* JADX WARNING: Removed duplicated region for block: B:199:0x0404  */
    /* JADX WARNING: Removed duplicated region for block: B:207:0x042e  */
    /* JADX WARNING: Removed duplicated region for block: B:210:0x0438  */
    /* JADX WARNING: Removed duplicated region for block: B:211:0x043b  */
    /* JADX WARNING: Removed duplicated region for block: B:214:0x0443  */
    /* JADX WARNING: Removed duplicated region for block: B:218:0x0456  */
    /* JADX WARNING: Removed duplicated region for block: B:220:0x046c A[SYNTHETIC, Splitter:B:220:0x046c] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00a9 A[Catch:{ NameNotFoundException -> 0x00af }] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00c4 A[SYNTHETIC, Splitter:B:36:0x00c4] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0143  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0155  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x01ca  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x01d6  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x01d8  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x020a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean w() {
        /*
            r19 = this;
            r1 = r19
            r2 = 4
            r3 = 2
            r4 = 5
            r5 = 0
            java.lang.Object r0 = r1.f465d
            K4.c r0 = (K4.c) r0
            java.lang.String r6 = "gcm.n.noui"
            boolean r0 = r0.w(r6)
            r6 = 1
            if (r0 == 0) goto L_0x0014
            return r6
        L_0x0014:
            java.lang.Object r0 = r1.f464c
            com.google.firebase.messaging.FirebaseMessagingService r0 = (com.google.firebase.messaging.FirebaseMessagingService) r0
            java.lang.String r7 = "keyguard"
            java.lang.Object r7 = r0.getSystemService(r7)
            android.app.KeyguardManager r7 = (android.app.KeyguardManager) r7
            boolean r7 = r7.inKeyguardRestrictedInputMode()
            if (r7 == 0) goto L_0x0027
            goto L_0x0054
        L_0x0027:
            int r7 = android.os.Process.myPid()
            java.lang.String r8 = "activity"
            java.lang.Object r0 = r0.getSystemService(r8)
            android.app.ActivityManager r0 = (android.app.ActivityManager) r0
            java.util.List r0 = r0.getRunningAppProcesses()
            if (r0 == 0) goto L_0x0054
            java.util.Iterator r0 = r0.iterator()
        L_0x003d:
            boolean r8 = r0.hasNext()
            if (r8 == 0) goto L_0x0054
            java.lang.Object r8 = r0.next()
            android.app.ActivityManager$RunningAppProcessInfo r8 = (android.app.ActivityManager.RunningAppProcessInfo) r8
            int r9 = r8.pid
            if (r9 != r7) goto L_0x003d
            int r0 = r8.importance
            r7 = 100
            if (r0 != r7) goto L_0x0054
            return r5
        L_0x0054:
            java.lang.Object r0 = r1.f465d
            K4.c r0 = (K4.c) r0
            java.lang.String r7 = "gcm.n.image"
            java.lang.String r0 = r0.E(r7)
            boolean r7 = android.text.TextUtils.isEmpty(r0)
            if (r7 == 0) goto L_0x0066
        L_0x0064:
            r7 = 0
            goto L_0x0073
        L_0x0066:
            I4.r r7 = new I4.r     // Catch:{ MalformedURLException -> 0x0071 }
            java.net.URL r9 = new java.net.URL     // Catch:{ MalformedURLException -> 0x0071 }
            r9.<init>(r0)     // Catch:{ MalformedURLException -> 0x0071 }
            r7.<init>(r9)     // Catch:{ MalformedURLException -> 0x0071 }
            goto L_0x0073
        L_0x0071:
            goto L_0x0064
        L_0x0073:
            if (r7 == 0) goto L_0x008d
            java.lang.Object r0 = r1.f463b
            java.util.concurrent.ExecutorService r0 = (java.util.concurrent.ExecutorService) r0
            f3.j r9 = new f3.j
            r9.<init>()
            B5.d r10 = new B5.d
            r10.<init>((java.lang.Object) r7, (java.lang.Object) r9, (int) r4)
            java.util.concurrent.Future r0 = r0.submit(r10)
            r7.f2670b = r0
            f3.p r0 = r9.f16151a
            r7.f2671c = r0
        L_0x008d:
            java.lang.Object r0 = r1.f464c
            r9 = r0
            com.google.firebase.messaging.FirebaseMessagingService r9 = (com.google.firebase.messaging.FirebaseMessagingService) r9
            java.lang.Object r0 = r1.f465d
            r10 = r0
            K4.c r10 = (K4.c) r10
            java.util.concurrent.atomic.AtomicInteger r0 = I4.C0091e.f2637a
            android.content.pm.PackageManager r0 = r9.getPackageManager()
            java.lang.String r11 = r9.getPackageName()
            r12 = 128(0x80, float:1.794E-43)
            android.content.pm.ApplicationInfo r0 = r0.getApplicationInfo(r11, r12)     // Catch:{ NameNotFoundException -> 0x00af }
            if (r0 == 0) goto L_0x00b3
            android.os.Bundle r0 = r0.metaData     // Catch:{ NameNotFoundException -> 0x00af }
            if (r0 == 0) goto L_0x00b3
        L_0x00ad:
            r11 = r0
            goto L_0x00b6
        L_0x00af:
            r0 = move-exception
            r0.toString()
        L_0x00b3:
            android.os.Bundle r0 = android.os.Bundle.EMPTY
            goto L_0x00ad
        L_0x00b6:
            java.lang.String r0 = "gcm.n.android_channel_id"
            java.lang.String r0 = r10.E(r0)
            int r12 = android.os.Build.VERSION.SDK_INT
            r13 = 26
            if (r12 >= r13) goto L_0x00c4
        L_0x00c2:
            r0 = 0
            goto L_0x0126
        L_0x00c4:
            android.content.pm.PackageManager r12 = r9.getPackageManager()     // Catch:{ NameNotFoundException -> 0x0124 }
            java.lang.String r14 = r9.getPackageName()     // Catch:{ NameNotFoundException -> 0x0124 }
            android.content.pm.ApplicationInfo r12 = r12.getApplicationInfo(r14, r5)     // Catch:{ NameNotFoundException -> 0x0124 }
            int r12 = r12.targetSdkVersion     // Catch:{ NameNotFoundException -> 0x0124 }
            if (r12 >= r13) goto L_0x00d5
            goto L_0x00c2
        L_0x00d5:
            java.lang.Object r12 = r9.getSystemService(android.app.NotificationManager.class)
            android.app.NotificationManager r12 = (android.app.NotificationManager) r12
            boolean r13 = android.text.TextUtils.isEmpty(r0)
            if (r13 != 0) goto L_0x00e8
            android.app.NotificationChannel r13 = r12.getNotificationChannel(r0)
            if (r13 == 0) goto L_0x00e8
            goto L_0x0126
        L_0x00e8:
            java.lang.String r0 = "com.google.firebase.messaging.default_notification_channel_id"
            java.lang.String r0 = r11.getString(r0)
            boolean r13 = android.text.TextUtils.isEmpty(r0)
            if (r13 != 0) goto L_0x00fb
            android.app.NotificationChannel r13 = r12.getNotificationChannel(r0)
            if (r13 == 0) goto L_0x00fb
            goto L_0x0126
        L_0x00fb:
            android.app.NotificationChannel r0 = r12.getNotificationChannel("fcm_fallback_notification_channel")
            if (r0 != 0) goto L_0x0121
            android.content.res.Resources r0 = r9.getResources()
            java.lang.String r13 = r9.getPackageName()
            java.lang.String r14 = "fcm_fallback_notification_channel_label"
            java.lang.String r15 = "string"
            int r0 = r0.getIdentifier(r14, r15, r13)
            if (r0 != 0) goto L_0x0116
            java.lang.String r0 = "Misc"
            goto L_0x011a
        L_0x0116:
            java.lang.String r0 = r9.getString(r0)
        L_0x011a:
            android.app.NotificationChannel r0 = A3.d.w(r0)
            r12.createNotificationChannel(r0)
        L_0x0121:
            java.lang.String r0 = "fcm_fallback_notification_channel"
            goto L_0x0126
        L_0x0124:
            goto L_0x00c2
        L_0x0126:
            java.lang.String r12 = r9.getPackageName()
            android.content.res.Resources r13 = r9.getResources()
            android.content.pm.PackageManager r14 = r9.getPackageManager()
            I.x r15 = new I.x
            r15.<init>(r9, r0)
            java.lang.String r0 = "gcm.n.title"
            java.lang.String r0 = r10.C(r13, r12, r0)
            boolean r16 = android.text.TextUtils.isEmpty(r0)
            if (r16 != 0) goto L_0x0149
            java.lang.CharSequence r0 = I.x.b(r0)
            r15.f2132e = r0
        L_0x0149:
            java.lang.String r0 = "gcm.n.body"
            java.lang.String r0 = r10.C(r13, r12, r0)
            boolean r16 = android.text.TextUtils.isEmpty(r0)
            if (r16 != 0) goto L_0x0169
            java.lang.CharSequence r8 = I.x.b(r0)
            r15.f2133f = r8
            I.v r8 = new I.v
            r8.<init>((int) r5)
            java.lang.CharSequence r0 = I.x.b(r0)
            r8.f2127c = r0
            r15.e(r8)
        L_0x0169:
            java.lang.String r0 = "gcm.n.icon"
            java.lang.String r0 = r10.E(r0)
            boolean r8 = android.text.TextUtils.isEmpty(r0)
            if (r8 != 0) goto L_0x0193
            java.lang.String r8 = "drawable"
            int r8 = r13.getIdentifier(r0, r8, r12)
            if (r8 == 0) goto L_0x0184
            boolean r17 = I4.C0091e.a(r13, r8)
            if (r17 == 0) goto L_0x0184
            goto L_0x01ba
        L_0x0184:
            java.lang.String r8 = "mipmap"
            int r8 = r13.getIdentifier(r0, r8, r12)
            if (r8 == 0) goto L_0x0193
            boolean r0 = I4.C0091e.a(r13, r8)
            if (r0 == 0) goto L_0x0193
            goto L_0x01ba
        L_0x0193:
            java.lang.String r0 = "com.google.firebase.messaging.default_notification_icon"
            int r8 = r11.getInt(r0, r5)
            if (r8 == 0) goto L_0x01a1
            boolean r0 = I4.C0091e.a(r13, r8)
            if (r0 != 0) goto L_0x01ac
        L_0x01a1:
            android.content.pm.ApplicationInfo r0 = r14.getApplicationInfo(r12, r5)     // Catch:{ NameNotFoundException -> 0x01a8 }
            int r8 = r0.icon     // Catch:{ NameNotFoundException -> 0x01a8 }
            goto L_0x01ac
        L_0x01a8:
            r0 = move-exception
            r0.toString()
        L_0x01ac:
            if (r8 == 0) goto L_0x01b4
            boolean r0 = I4.C0091e.a(r13, r8)
            if (r0 != 0) goto L_0x01ba
        L_0x01b4:
            r0 = 17301651(0x1080093, float:2.4979667E-38)
            r8 = 17301651(0x1080093, float:2.4979667E-38)
        L_0x01ba:
            android.app.Notification r0 = r15.f2145s
            r0.icon = r8
            java.lang.String r0 = "gcm.n.sound2"
            java.lang.String r0 = r10.E(r0)
            boolean r8 = android.text.TextUtils.isEmpty(r0)
            if (r8 == 0) goto L_0x01d0
            java.lang.String r0 = "gcm.n.sound"
            java.lang.String r0 = r10.E(r0)
        L_0x01d0:
            boolean r8 = android.text.TextUtils.isEmpty(r0)
            if (r8 == 0) goto L_0x01d8
            r0 = 0
            goto L_0x0207
        L_0x01d8:
            java.lang.String r8 = "default"
            boolean r8 = r8.equals(r0)
            if (r8 != 0) goto L_0x0203
            java.lang.String r8 = "raw"
            int r8 = r13.getIdentifier(r0, r8, r12)
            if (r8 == 0) goto L_0x0203
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r13 = "android.resource://"
            r8.<init>(r13)
            r8.append(r12)
            java.lang.String r13 = "/raw/"
            r8.append(r13)
            r8.append(r0)
            java.lang.String r0 = r8.toString()
            android.net.Uri r0 = android.net.Uri.parse(r0)
            goto L_0x0207
        L_0x0203:
            android.net.Uri r0 = android.media.RingtoneManager.getDefaultUri(r3)
        L_0x0207:
            r8 = -1
            if (r0 == 0) goto L_0x0222
            android.app.Notification r13 = r15.f2145s
            r13.sound = r0
            r13.audioStreamType = r8
            android.media.AudioAttributes$Builder r0 = I.w.b()
            android.media.AudioAttributes$Builder r0 = I.w.c(r0, r2)
            android.media.AudioAttributes$Builder r0 = I.w.d(r0, r4)
            android.media.AudioAttributes r0 = I.w.a(r0)
            r13.audioAttributes = r0
        L_0x0222:
            java.lang.String r0 = "gcm.n.click_action"
            java.lang.String r0 = r10.E(r0)
            boolean r4 = android.text.TextUtils.isEmpty(r0)
            if (r4 != 0) goto L_0x023c
            android.content.Intent r4 = new android.content.Intent
            r4.<init>(r0)
            r4.setPackage(r12)
            r0 = 268435456(0x10000000, float:2.5243549E-29)
            r4.setFlags(r0)
            goto L_0x026e
        L_0x023c:
            java.lang.String r0 = "gcm.n.link_android"
            java.lang.String r0 = r10.E(r0)
            boolean r4 = android.text.TextUtils.isEmpty(r0)
            if (r4 == 0) goto L_0x024e
            java.lang.String r0 = "gcm.n.link"
            java.lang.String r0 = r10.E(r0)
        L_0x024e:
            boolean r4 = android.text.TextUtils.isEmpty(r0)
            if (r4 != 0) goto L_0x0259
            android.net.Uri r0 = android.net.Uri.parse(r0)
            goto L_0x025a
        L_0x0259:
            r0 = 0
        L_0x025a:
            if (r0 == 0) goto L_0x026a
            android.content.Intent r4 = new android.content.Intent
            java.lang.String r13 = "android.intent.action.VIEW"
            r4.<init>(r13)
            r4.setPackage(r12)
            r4.setData(r0)
            goto L_0x026e
        L_0x026a:
            android.content.Intent r4 = r14.getLaunchIntentForPackage(r12)
        L_0x026e:
            java.util.concurrent.atomic.AtomicInteger r0 = I4.C0091e.f2637a
            r14 = 23
            java.lang.String r12 = "google.c.a.e"
            if (r4 != 0) goto L_0x0278
            r2 = 0
            goto L_0x02dd
        L_0x0278:
            r13 = 67108864(0x4000000, float:1.5046328E-36)
            r4.addFlags(r13)
            android.os.Bundle r13 = new android.os.Bundle
            java.lang.Object r2 = r10.f3545b
            android.os.Bundle r2 = (android.os.Bundle) r2
            r13.<init>(r2)
            java.util.Set r2 = r2.keySet()
            java.util.Iterator r2 = r2.iterator()
        L_0x028e:
            boolean r18 = r2.hasNext()
            if (r18 == 0) goto L_0x02ba
            java.lang.Object r18 = r2.next()
            r8 = r18
            java.lang.String r8 = (java.lang.String) r8
            java.lang.String r3 = "google.c."
            boolean r3 = r8.startsWith(r3)
            if (r3 != 0) goto L_0x02b4
            java.lang.String r3 = "gcm.n."
            boolean r3 = r8.startsWith(r3)
            if (r3 != 0) goto L_0x02b4
            java.lang.String r3 = "gcm.notification."
            boolean r3 = r8.startsWith(r3)
            if (r3 == 0) goto L_0x02b7
        L_0x02b4:
            r13.remove(r8)
        L_0x02b7:
            r3 = 2
            r8 = -1
            goto L_0x028e
        L_0x02ba:
            r4.putExtras(r13)
            boolean r2 = r10.w(r12)
            if (r2 == 0) goto L_0x02cc
            android.os.Bundle r2 = r10.J()
            java.lang.String r3 = "gcm.n.analytics_data"
            r4.putExtra(r3, r2)
        L_0x02cc:
            int r2 = r0.incrementAndGet()
            int r3 = android.os.Build.VERSION.SDK_INT
            if (r3 < r14) goto L_0x02d7
            r3 = 1140850688(0x44000000, float:512.0)
            goto L_0x02d9
        L_0x02d7:
            r3 = 1073741824(0x40000000, float:2.0)
        L_0x02d9:
            android.app.PendingIntent r2 = android.app.PendingIntent.getActivity(r9, r2, r4, r3)
        L_0x02dd:
            r15.f2134g = r2
            boolean r2 = r10.w(r12)
            if (r2 != 0) goto L_0x02e7
            r0 = 0
            goto L_0x031c
        L_0x02e7:
            android.content.Intent r2 = new android.content.Intent
            java.lang.String r3 = "com.google.firebase.messaging.NOTIFICATION_DISMISS"
            r2.<init>(r3)
            android.os.Bundle r3 = r10.J()
            android.content.Intent r2 = r2.putExtras(r3)
            int r0 = r0.incrementAndGet()
            android.content.Intent r3 = new android.content.Intent
            java.lang.String r4 = "com.google.android.c2dm.intent.RECEIVE"
            r3.<init>(r4)
            java.lang.String r4 = r9.getPackageName()
            android.content.Intent r3 = r3.setPackage(r4)
            java.lang.String r4 = "wrapped_intent"
            android.content.Intent r2 = r3.putExtra(r4, r2)
            int r3 = android.os.Build.VERSION.SDK_INT
            if (r3 < r14) goto L_0x0316
            r12 = 1140850688(0x44000000, float:512.0)
            goto L_0x0318
        L_0x0316:
            r12 = 1073741824(0x40000000, float:2.0)
        L_0x0318:
            android.app.PendingIntent r0 = android.app.PendingIntent.getBroadcast(r9, r0, r2, r12)
        L_0x031c:
            if (r0 == 0) goto L_0x0322
            android.app.Notification r2 = r15.f2145s
            r2.deleteIntent = r0
        L_0x0322:
            java.lang.String r0 = "gcm.n.color"
            java.lang.String r0 = r10.E(r0)
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto L_0x0338
            int r0 = android.graphics.Color.parseColor(r0)     // Catch:{ IllegalArgumentException -> 0x0337 }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ IllegalArgumentException -> 0x0337 }
            goto L_0x034b
        L_0x0337:
        L_0x0338:
            java.lang.String r0 = "com.google.firebase.messaging.default_notification_color"
            int r0 = r11.getInt(r0, r5)
            if (r0 == 0) goto L_0x034a
            int r0 = K.e.c(r9, r0)     // Catch:{ NotFoundException -> 0x0349 }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ NotFoundException -> 0x0349 }
            goto L_0x034b
        L_0x0349:
        L_0x034a:
            r0 = 0
        L_0x034b:
            if (r0 == 0) goto L_0x0353
            int r0 = r0.intValue()
            r15.f2141o = r0
        L_0x0353:
            java.lang.String r0 = "gcm.n.sticky"
            boolean r0 = r10.w(r0)
            r0 = r0 ^ r6
            r15.c(r0)
            java.lang.String r0 = "gcm.n.local_only"
            boolean r0 = r10.w(r0)
            r15.f2139m = r0
            java.lang.String r0 = "gcm.n.ticker"
            java.lang.String r0 = r10.E(r0)
            if (r0 == 0) goto L_0x0375
            android.app.Notification r2 = r15.f2145s
            java.lang.CharSequence r0 = I.x.b(r0)
            r2.tickerText = r0
        L_0x0375:
            java.lang.String r0 = "gcm.n.notification_priority"
            java.lang.Integer r0 = r10.x(r0)
            r2 = -2
            if (r0 != 0) goto L_0x0380
        L_0x037e:
            r0 = 0
            goto L_0x038e
        L_0x0380:
            int r3 = r0.intValue()
            if (r3 < r2) goto L_0x037e
            int r3 = r0.intValue()
            r4 = 2
            if (r3 <= r4) goto L_0x038e
            goto L_0x037e
        L_0x038e:
            if (r0 == 0) goto L_0x0396
            int r0 = r0.intValue()
            r15.j = r0
        L_0x0396:
            java.lang.String r0 = "gcm.n.visibility"
            java.lang.Integer r0 = r10.x(r0)
            if (r0 != 0) goto L_0x03a0
        L_0x039e:
            r0 = 0
            goto L_0x03ae
        L_0x03a0:
            int r3 = r0.intValue()
            r4 = -1
            if (r3 < r4) goto L_0x039e
            int r3 = r0.intValue()
            if (r3 <= r6) goto L_0x03ae
            goto L_0x039e
        L_0x03ae:
            if (r0 == 0) goto L_0x03b6
            int r0 = r0.intValue()
            r15.f2142p = r0
        L_0x03b6:
            java.lang.String r0 = "gcm.n.notification_count"
            java.lang.Integer r0 = r10.x(r0)
            if (r0 != 0) goto L_0x03c0
        L_0x03be:
            r0 = 0
            goto L_0x03c7
        L_0x03c0:
            int r3 = r0.intValue()
            if (r3 >= 0) goto L_0x03c7
            goto L_0x03be
        L_0x03c7:
            if (r0 == 0) goto L_0x03cf
            int r0 = r0.intValue()
            r15.f2136i = r0
        L_0x03cf:
            java.lang.String r0 = "gcm.n.event_time"
            java.lang.String r3 = r10.E(r0)
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            if (r4 != 0) goto L_0x03e7
            long r3 = java.lang.Long.parseLong(r3)     // Catch:{ NumberFormatException -> 0x03e4 }
            java.lang.Long r0 = java.lang.Long.valueOf(r3)     // Catch:{ NumberFormatException -> 0x03e4 }
            goto L_0x03e8
        L_0x03e4:
            K4.c.N(r0)
        L_0x03e7:
            r0 = 0
        L_0x03e8:
            if (r0 == 0) goto L_0x03f4
            r15.f2137k = r6
            long r3 = r0.longValue()
            android.app.Notification r0 = r15.f2145s
            r0.when = r3
        L_0x03f4:
            long[] r0 = r10.F()
            if (r0 == 0) goto L_0x03fe
            android.app.Notification r3 = r15.f2145s
            r3.vibrate = r0
        L_0x03fe:
            int[] r0 = r10.z()
            if (r0 == 0) goto L_0x0420
            r3 = r0[r5]
            r4 = r0[r6]
            r8 = 2
            r0 = r0[r8]
            android.app.Notification r8 = r15.f2145s
            r8.ledARGB = r3
            r8.ledOnMS = r4
            r8.ledOffMS = r0
            if (r4 == 0) goto L_0x0419
            if (r0 == 0) goto L_0x0419
            r0 = 1
            goto L_0x041a
        L_0x0419:
            r0 = 0
        L_0x041a:
            int r3 = r8.flags
            r2 = r2 & r3
            r0 = r0 | r2
            r8.flags = r0
        L_0x0420:
            java.lang.String r0 = "gcm.n.default_sound"
            boolean r0 = r10.w(r0)
            java.lang.String r2 = "gcm.n.default_vibrate_timings"
            boolean r2 = r10.w(r2)
            if (r2 == 0) goto L_0x0430
            r2 = 2
            r0 = r0 | r2
        L_0x0430:
            java.lang.String r2 = "gcm.n.default_light_settings"
            boolean r2 = r10.w(r2)
            if (r2 == 0) goto L_0x043b
            r2 = 4
            r0 = r0 | r2
            goto L_0x043c
        L_0x043b:
            r2 = 4
        L_0x043c:
            android.app.Notification r3 = r15.f2145s
            r3.defaults = r0
            r0 = r0 & r2
            if (r0 == 0) goto L_0x0448
            int r0 = r3.flags
            r0 = r0 | r6
            r3.flags = r0
        L_0x0448:
            java.lang.String r0 = "gcm.n.tag"
            java.lang.String r0 = r10.E(r0)
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto L_0x0456
        L_0x0454:
            r2 = r0
            goto L_0x0469
        L_0x0456:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "FCM-Notification:"
            r0.<init>(r2)
            long r2 = android.os.SystemClock.uptimeMillis()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            goto L_0x0454
        L_0x0469:
            if (r7 != 0) goto L_0x046c
            goto L_0x04b1
        L_0x046c:
            f3.p r0 = r7.f2671c     // Catch:{ ExecutionException -> 0x0499, InterruptedException -> 0x049f, TimeoutException -> 0x049b }
            I2.D.g(r0)     // Catch:{ ExecutionException -> 0x0499, InterruptedException -> 0x049f, TimeoutException -> 0x049b }
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ ExecutionException -> 0x0499, InterruptedException -> 0x049f, TimeoutException -> 0x049b }
            r8 = 5
            java.lang.Object r0 = a.C0252a.f(r0, r8, r3)     // Catch:{ ExecutionException -> 0x0499, InterruptedException -> 0x049f, TimeoutException -> 0x049b }
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0     // Catch:{ ExecutionException -> 0x0499, InterruptedException -> 0x049f, TimeoutException -> 0x049b }
            r15.d(r0)     // Catch:{ ExecutionException -> 0x0499, InterruptedException -> 0x049f, TimeoutException -> 0x049b }
            I.u r3 = new I.u     // Catch:{ ExecutionException -> 0x0499, InterruptedException -> 0x049f, TimeoutException -> 0x049b }
            r3.<init>((int) r5)     // Catch:{ ExecutionException -> 0x0499, InterruptedException -> 0x049f, TimeoutException -> 0x049b }
            if (r0 != 0) goto L_0x0487
            r4 = 0
            goto L_0x048e
        L_0x0487:
            androidx.core.graphics.drawable.IconCompat r4 = new androidx.core.graphics.drawable.IconCompat     // Catch:{ ExecutionException -> 0x0499, InterruptedException -> 0x049f, TimeoutException -> 0x049b }
            r4.<init>(r6)     // Catch:{ ExecutionException -> 0x0499, InterruptedException -> 0x049f, TimeoutException -> 0x049b }
            r4.f7222b = r0     // Catch:{ ExecutionException -> 0x0499, InterruptedException -> 0x049f, TimeoutException -> 0x049b }
        L_0x048e:
            r3.f2124c = r4     // Catch:{ ExecutionException -> 0x0499, InterruptedException -> 0x049f, TimeoutException -> 0x049b }
            r4 = 0
            r3.f2125d = r4     // Catch:{ ExecutionException -> 0x0499, InterruptedException -> 0x049f, TimeoutException -> 0x049b }
            r3.f2126e = r6     // Catch:{ ExecutionException -> 0x0499, InterruptedException -> 0x049f, TimeoutException -> 0x049b }
            r15.e(r3)     // Catch:{ ExecutionException -> 0x0499, InterruptedException -> 0x049f, TimeoutException -> 0x049b }
            goto L_0x04b1
        L_0x0499:
            r0 = move-exception
            goto L_0x04aa
        L_0x049b:
            r7.close()
            goto L_0x04b1
        L_0x049f:
            r7.close()
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
            goto L_0x04b1
        L_0x04aa:
            java.lang.Throwable r0 = r0.getCause()
            java.util.Objects.toString(r0)
        L_0x04b1:
            java.lang.String r0 = "FirebaseMessaging"
            r3 = 3
            android.util.Log.isLoggable(r0, r3)
            java.lang.Object r0 = r1.f464c
            com.google.firebase.messaging.FirebaseMessagingService r0 = (com.google.firebase.messaging.FirebaseMessagingService) r0
            java.lang.String r3 = "notification"
            java.lang.Object r0 = r0.getSystemService(r3)
            android.app.NotificationManager r0 = (android.app.NotificationManager) r0
            android.app.Notification r3 = r15.a()
            r0.notify(r2, r5, r3)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: C.c.w():boolean");
    }

    public void x(View view) {
        ((ArrayList) this.f463b).add(view);
        h hVar = (h) this.f464c;
        o0 L9 = RecyclerView.L(view);
        if (L9 != null) {
            int i6 = L9.f1752q;
            View view2 = L9.f1737a;
            if (i6 != -1) {
                L9.f1751p = i6;
            } else {
                L9.f1751p = ViewCompat.q(view2);
            }
            RecyclerView recyclerView = (RecyclerView) hVar.f3856b;
            if (recyclerView.O()) {
                L9.f1752q = 4;
                recyclerView.f7737I0.add(L9);
                return;
            }
            ViewCompat.j0(view2, 4);
        }
    }

    public boolean y(int i6, B.d dVar, E.f fVar) {
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        int[] iArr = dVar.f243p0;
        int i9 = iArr[0];
        b bVar = (b) this.f464c;
        bVar.f452a = i9;
        bVar.f453b = iArr[1];
        bVar.f454c = dVar.q();
        bVar.f455d = dVar.k();
        bVar.f460i = false;
        bVar.j = i6;
        if (bVar.f452a == 3) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (bVar.f453b == 3) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z9 || dVar.f211W <= 0.0f) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (!z10 || dVar.f211W <= 0.0f) {
            z12 = false;
        } else {
            z12 = true;
        }
        int[] iArr2 = dVar.f247t;
        if (z11 && iArr2[0] == 4) {
            bVar.f452a = 1;
        }
        if (z12 && iArr2[1] == 4) {
            bVar.f453b = 1;
        }
        fVar.b(dVar, bVar);
        dVar.O(bVar.f456e);
        dVar.L(bVar.f457f);
        dVar.f194E = bVar.f459h;
        dVar.I(bVar.f458g);
        bVar.j = 0;
        return bVar.f460i;
    }

    public void z(C0315n nVar) {
        W w7 = (W) this.f465d;
        if (w7 != null) {
            w7.run();
        }
        W w9 = new W((C0324x) this.f463b, nVar);
        this.f465d = w9;
        ((Handler) this.f464c).postAtFrontOfQueue(w9);
    }

    public /* synthetic */ c(Object obj, Object obj2, Object obj3, int i6) {
        this.f462a = i6;
        this.f463b = obj;
        this.f464c = obj2;
        this.f465d = obj3;
    }

    public c(int i6) {
        this.f462a = i6;
        switch (i6) {
            case 26:
                this.f463b = new String[26][];
                this.f464c = new int[26][];
                this.f465d = new int[26][];
                return;
            default:
                this.f464c = new C0522b("", 0, (HashMap) null);
                this.f465d = new C0522b("", 0, (HashMap) null);
                this.f463b = new ArrayList();
                return;
        }
    }

    public c(Context context, C0389s0 s0Var) {
        this.f462a = 20;
        this.f465d = new AtomicLong(-1);
        Context context2 = context;
        this.f464c = new G2.f(context2, (Activity) null, K2.c.f3411i, new C0086s("measurement:api"), G2.e.f1396b);
        this.f463b = s0Var;
    }

    public c(K1 k12, String str, L1 l12) {
        this.f462a = 23;
        this.f463b = str;
        this.f464c = l12;
        Objects.requireNonNull(k12);
        this.f465d = k12;
    }

    public c(K1 k12, String str, ArrayList arrayList) {
        this.f462a = 22;
        this.f464c = str;
        this.f463b = arrayList;
        Objects.requireNonNull(k12);
        this.f465d = k12;
    }

    public c(C0522b bVar) {
        this.f462a = 24;
        this.f464c = bVar;
        this.f465d = bVar.clone();
        this.f463b = new ArrayList();
    }

    public c(m mVar, View view) {
        this.f462a = 8;
        k.f(view, "view");
        this.f463b = view;
        int i6 = C1009z.f16790u;
        TextView textView = ((C1009z) C0829c.f15534a.b(view, R.layout.calendar_day_layout)).f16791t;
        k.e(textView, "calendarDayText");
        this.f465d = textView;
        view.setOnClickListener(new l(this, mVar, 0));
    }

    private final void C() {
    }

    private final void D() {
    }

    public void g() {
    }

    public c(M5.c cVar, M5.b bVar) {
        this.f462a = 10;
        this.f463b = cVar;
        this.f464c = bVar;
        G8.c cVar2 = new G8.c();
        C1618B b9 = new C1618B();
        b9.f22398i = true;
        b9.j = true;
        b9.f22395f = true;
        b9.f22400l = null;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        b9.a(timeUnit);
        b9.c(timeUnit);
        b9.b(timeUnit);
        b9.f22392c.add(cVar2);
        w wVar = new w(7);
        wVar.c();
        ((ArrayList) wVar.f2685d).add(new S8.a(new n()));
        wVar.f2683b = new C1619C(b9);
        this.f465d = (APIServices) wVar.d().i();
    }

    public c(LifecycleService lifecycleService) {
        this.f462a = 18;
        this.f463b = new C0324x(lifecycleService);
        this.f464c = new Handler();
    }

    public c(h hVar) {
        this.f462a = 2;
        this.f464c = hVar;
        this.f465d = new C0010h();
        this.f463b = new ArrayList();
    }

    public c(FirebaseMessagingService firebaseMessagingService, K4.c cVar, ExecutorService executorService) {
        this.f462a = 4;
        this.f463b = executorService;
        this.f464c = firebaseMessagingService;
        this.f465d = cVar;
    }

    public c(Runnable runnable) {
        this.f462a = 15;
        this.f464c = new CopyOnWriteArrayList();
        this.f465d = new HashMap();
        this.f463b = runnable;
    }

    public c(e eVar) {
        this.f462a = 0;
        this.f463b = new ArrayList();
        this.f464c = new Object();
        this.f465d = eVar;
    }

    public c(ByteBuffer byteBuffer, ArrayList arrayList, K1.f fVar) {
        this.f462a = 11;
        this.f464c = byteBuffer;
        this.f463b = arrayList;
        this.f465d = fVar;
    }

    public c(d dVar, C0863a aVar, C0865c cVar) {
        this.f462a = 27;
        this.f465d = dVar;
        this.f463b = aVar;
        this.f464c = cVar;
    }

    public c(String str) {
        this.f462a = 14;
        K5.h hVar = new K5.h(25, false);
        this.f464c = hVar;
        this.f465d = hVar;
        this.f463b = str;
    }

    public c(C0652a aVar, ArrayList arrayList, K1.f fVar) {
        this.f462a = 12;
        d2.f.c(fVar, "Argument must not be null");
        this.f465d = fVar;
        d2.f.c(arrayList, "Argument must not be null");
        this.f463b = arrayList;
        this.f464c = new com.bumptech.glide.load.data.h(aVar, fVar);
    }

    public c(ParcelFileDescriptor parcelFileDescriptor, ArrayList arrayList, K1.f fVar) {
        this.f462a = 13;
        d2.f.c(fVar, "Argument must not be null");
        this.f464c = fVar;
        d2.f.c(arrayList, "Argument must not be null");
        this.f463b = arrayList;
        this.f465d = new com.bumptech.glide.load.data.h(parcelFileDescriptor);
    }

    public c(J1.n nVar, Z1.g gVar, J1.r rVar) {
        this.f462a = 7;
        this.f465d = nVar;
        this.f464c = gVar;
        this.f463b = rVar;
    }
}
